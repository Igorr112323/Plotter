#!/usr/bin/env python3
"""Если innoextract не берёт установщик — разбираем разметку вручную.

Схема Inno Setup (см. src/loader/offsets.cpp в innoextract):

  PE-секция .data
    +0x30 ... указатель (u32) на таблицу смещений загрузчика
  таблица смещений (loader header):
    u32 magic ("Inno Setup Setup Data") + u32 revision
    u32 checksum
    u32 exe_offset            — смещение сжатого setup.exe внутри файла
    u32 exe_uncompressed_size
    u32 exe_checksum (CRC32)
    u32 header_offset         — смещение «setup header»
    u32 data_offset           — смещение блока данных
    u32 checksum загрузчика

Скрипт находит таблицу, читает offsets и, если размеры выглядят разумно,
режет файл на части и пробует их распаковать (7z / zlib / bzip2 / LZMA).
"""
from __future__ import annotations

import bz2
import json
import re
import struct
import subprocess
import zlib
from pathlib import Path

WORK = Path("work")
OUT = Path("pc")
REPORTS = Path("Reports")
INFO: dict = {}

MAGICS = {
    "InnoSetup 5.1.5+": b"Inno Setup Setup Data (5.1.5)",
    "generic": b"Inno Setup Setup Data",
}


def read_u32(buf: bytes, off: int) -> int | None:
    if off < 0 or off + 4 > len(buf):
        return None
    return struct.unpack_from("<I", buf, off)[0]


def pe_sections(buf: bytes) -> list[dict]:
    """Минимальный разбор PE: нужны смещение и размер секций."""
    if buf[:2] != b"MZ":
        return []
    e_lfanew = read_u32(buf, 0x3C)
    if not e_lfanew or buf[e_lfanew:e_lfanew + 4] != b"PE\0\0":
        return []
    coff = e_lfanew + 4
    nsections = struct.unpack_from("<H", buf, coff + 2)[0]
    opt_size = struct.unpack_from("<H", buf, coff + 16)[0]
    opt = coff + 20
    image_base = read_u32(buf, opt + 28) or 0
    sec = opt + opt_size
    out = []
    for i in range(nsections):
        base = sec + i * 40
        name = buf[base:base + 8].rstrip(b"\0").decode("latin-1", "ignore")
        vsize, vaddr, rawsize, rawptr = struct.unpack_from("<IIII", buf, base + 8)
        out.append({"name": name, "vsize": vsize, "vaddr": vaddr,
                    "raw_size": rawsize, "raw_ptr": rawptr,
                    "va": image_base + vaddr})
    return out


def find_loader_table(buf: bytes, sections: list[dict]) -> dict:
    """Перебираем кандидатов: указатель из .data и прямой поиск magic."""
    result: dict = {}
    # 1) прямой поиск magic по всему файлу — самый надёжный способ
    positions = []
    for tag, magic in MAGICS.items():
        start = 0
        while True:
            i = buf.find(magic, start)
            if i < 0:
                break
            positions.append((i, tag))
            start = i + 1
    # отбрасываем совпадения внутри больших блоков данных: берём первые 20
    result["magic_hits"] = [{"offset": p, "kind": t} for p, t in positions[:20]]

    # 2) указатель в .data (+0x30) — путь, который использует innoextract
    data_secs = [s for s in sections if s["name"] in (".data", "DATA", ".rdata")]
    ptrs = []
    for s in data_secs:
        base = s["raw_ptr"]
        for rel in (0x30, 0x34, 0x38, 0x3C, 0x28, 0x2C):
            val = read_u32(buf, base + rel)
            if val and 0 < val < len(buf) - 64:
                ptrs.append({"section": s["name"], "rel": hex(rel),
                             "value": val, "hex_at_value": buf[val:val + 32].hex()})
    result["data_pointers"] = ptrs

    best = None
    for p, tag in positions:
        cand = parse_table(buf, p)
        if cand and cand.get("plausible"):
            best = cand
            best["kind"] = tag
            break
    result["table"] = best
    return result


def parse_table(buf: bytes, pos: int) -> dict | None:
    magic = buf[pos:pos + 64]
    m = re.match(rb"Inno Setup Setup Data \(([0-9.]+)\)", magic)
    version = m.group(1).decode() if m else "?"
    cur = pos + ((len(m.group(0)) if m else 22))  # сразу после magic-строки
    # выравниваем на 4 байта
    while cur % 4:
        cur += 1
    fields = ["revision", "checksum", "exe_offset", "exe_uncompressed_size",
              "exe_checksum", "header_offset", "data_offset", "table_checksum"]
    values = {}
    off = cur
    for name in fields:
        v = read_u32(buf, off)
        if v is None:
            return None
        values[name] = v
        off += 4
    size = len(buf)
    plausible = (0 < values["header_offset"] < size and
                 0 < values["data_offset"] <= size and
                 values["header_offset"] < values["data_offset"] and
                 0 < values["exe_offset"] < size)
    return {"offset": pos, "version": version, "fields": values,
            "plausible": plausible, "raw_hex": buf[pos:pos + 96].hex()}


def carve(path: Path, table: dict) -> list[dict]:
    """Режем файл по найденным смещениям и пробуем распаковать."""
    buf = path.read_bytes()
    made = []
    t = table["fields"]
    plan = {
        "setup_header": (t["header_offset"], t["data_offset"]),
        "data_block": (t["data_offset"], len(buf)),
        "embedded_exe": (t["exe_offset"], min(len(buf), t["exe_offset"] + 40 * 1024 * 1024)),
    }
    dest = OUT / "carved"
    dest.mkdir(parents=True, exist_ok=True)
    for name, (start, end) in plan.items():
        if not (0 <= start < end <= len(buf)):
            continue
        blob = buf[start:end]
        f = dest / f"{name}.bin"
        f.write_bytes(blob)
        entry = {"part": name, "start": start, "size": len(blob),
                 "head_hex": blob[:24].hex()}
        # пробуем стандартные компрессоры Inno Setup: zlib / bzip2 / LZMA / none
        for algo, fn in (("zlib", lambda b: zlib.decompress(b)),
                         ("bzip2", lambda b: bz2.decompress(b)),
                         ("raw-deflate", lambda b: zlib.decompress(b, -15)),
                         ("lzma", None)):
            try:
                if algo == "lzma":
                    import lzma
                    data = lzma.decompress(blob)
                else:
                    data = fn(blob)
            except Exception:  # noqa: BLE001
                continue
            (dest / f"{name}.{algo}.out").write_bytes(data[:200 * 1024 * 1024])
            entry[f"decompressed_{algo}"] = len(data)
            break
        made.append(entry)
    # 7z по вырезанным частям на случай, если это простой контейнер
    for f in dest.glob("*.bin"):
        d = dest / (f.name + "_7z")
        r = subprocess.run(["7z", "x", "-y", f"-o{d}", "-bd", str(f)],
                           capture_output=True, text=True, errors="replace")
        n = len([p for p in d.rglob("*") if p.is_file()])
        for e in made:
            if e["part"] + ".bin" == f.name:
                e["seven_zip"] = {"rc": r.returncode, "files": n}
    return made


def main() -> None:
    REPORTS.mkdir(exist_ok=True)
    OUT.mkdir(exist_ok=True)
    cached = WORK / "exe-path.txt"
    path = Path(cached.read_text().strip())
    buf = path.read_bytes()
    sections = pe_sections(buf)
    INFO["file"] = str(path)
    INFO["sections"] = sections
    probe = find_loader_table(buf, sections)
    INFO["loader"] = probe
    if probe.get("table"):
        INFO["carved"] = carve(path, probe["table"])
    (OUT / "inno-probe.json").write_text(json.dumps(INFO, ensure_ascii=False, indent=1))

    md = ["# Установщик: разбор разметки вручную", "",
          f"- файл: `{path.name}`, {len(buf) / 1048576:.1f} МБ", "",
          "## PE-секции", "", "```"]
    md += [f"{s['name']:<10} raw={s['raw_ptr']:#010x} size={s['raw_size']:#010x} va={s['va']:#010x}"
           for s in sections]
    md += ["```", "", "## Где лежит таблица загрузчика", "", "```"]
    for hit in probe.get("magic_hits", []):
        md.append(f"magic: offset={hit['offset']} ({hit['offset']:#x}) — {hit['kind']}")
    for p in probe.get("data_pointers", []):
        md.append(f"ptr {p['section']}+{p['rel']} -> {p['value']} ({p['value']:#x}) "
                  f"bytes={p['hex_at_value']}")
    md += ["```", ""]
    t = probe.get("table")
    if t:
        md += ["## Таблица найдена", "",
               f"- версия: {t['version']}, смещение {t['offset']}", "",
               "```", *[f"{k} = {v} ({v:#x})" if v else f"{k} = {v}"
                        for k, v in t["fields"].items()], "```", "",
               "## Вырезанные части", "", "```"]
        md += [json.dumps(e, ensure_ascii=False) for e in INFO.get("carved", [])]
        md += ["```", ""]
    else:
        md += ["Таблица не разобрана — нужен другой путь.", ""]
    (REPORTS / "14-inno-probe.md").write_text("\n".join(md))
    print(json.dumps(INFO.get("loader", {}).get("table") or {"status": "не найдено"},
                     ensure_ascii=False)[:1200])


if __name__ == "__main__":
    main()
