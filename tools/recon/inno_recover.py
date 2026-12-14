#!/usr/bin/env python3
"""Восстановление данных из «битого» Inno Setup-контейнера.

Что известно по факту прогонов:
  * в ресурсе лежит таблица загрузчика, но с revision=2 и неверной CRC;
  * все смещения по ней нефизичны (data_offset = 3.9 ГБ при файле 118 МБ);
  * настоящий заголовок начинается с ASCII "Inno Setup ..." по смещению 740624;
  * в .data есть указатель 0x33F на таблицу ресурсов.

Поэтому работаем не «по таблице», а перебором: ищем сигнатуры потоков
Inno Setup (bzip2/zlib/lzma) по всему файлу, режем и пытаемся распаковать.
Всё, что распаковалось в PE/ZIP/TAR-подобное — сохраняем и смотрим.
"""
from __future__ import annotations

import bz2
import json
import lzma
import re
import struct
import subprocess
import zlib
from pathlib import Path

WORK = Path("work")
OUT = Path("pc")
REC = OUT / "recovered"
REPORTS = Path("Reports")
INFO: dict = {"streams": [], "hits": []}


def run(cmd, timeout=600):
    try:
        return subprocess.run([str(c) for c in cmd], capture_output=True, text=True,
                              timeout=timeout, errors="replace")
    except Exception as exc:  # noqa: BLE001
        return subprocess.CompletedProcess(cmd, 1, "", str(exc))


def find_streams(buf: bytes) -> list[dict]:
    """Ищем начала потоков по сигнатурам сжатия."""
    hits = []
    patterns = {
        "bzip2": b"BZh",
        "zlib": b"\x78\x9c",
        "zlib-max": b"\x78\xda",
        "gzip": b"\x1f\x8b",
        "xz": b"\xfd7zXZ",
        "7z": b"7z\xbc\xaf\x27\x1c",
        "zip": b"PK\x03\x04",
        "rar": b"Rar!",
    }
    for name, sig in patterns.items():
        start = 0
        while True:
            i = buf.find(sig, start)
            if i < 0:
                break
            hits.append({"algo": name, "offset": i})
            start = i + 1
            if len(hits) > 4000:
                break
    hits.sort(key=lambda h: h["offset"])
    return hits


def try_decompress(buf: bytes, hit: dict) -> dict:
    """Пробуем распаковать поток с этого смещения и записать результат."""
    algo, off = hit["algo"], hit["offset"]
    blob = buf[off: off + 80 * 1024 * 1024]
    data = None
    try:
        if algo == "bzip2":
            data = bz2.BZ2Decompressor().decompress(blob)
        elif algo.startswith("zlib"):
            data = zlib.decompressobj().decompress(blob)
        elif algo == "gzip":
            data = zlib.decompressobj(16 + zlib.MAX_WBITS).decompress(blob)
        elif algo == "xz":
            data = lzma.LZMADecompressor().decompress(blob)
        elif algo in {"zip", "7z", "rar"}:
            data = None  # их отдадим внешним утилитам
    except Exception:  # noqa: BLE001
        data = None
    info = {"algo": algo, "offset": off, "size": len(data) if data else 0}
    if data and len(data) > 32:
        REC.mkdir(parents=True, exist_ok=True)
        name = f"{algo}-{off}"
        f = REC / f"{name}.bin"
        f.write_bytes(data)
        info["file"] = str(f)
        info["head_hex"] = data[:32].hex()
        info["is_pe"] = data[:2] == b"MZ"
        info["looks_text"] = all(31 < b < 127 or b in (9, 10, 13) for b in data[:2048])
    return info


def carve_containers(buf: bytes, hits: list[dict]) -> None:
    """zip/7z/rar: отдаём 7z напрямую по смещению."""
    for hit in [h for h in hits if h["algo"] in {"zip", "7z", "rar"}][:40]:
        off = hit["offset"]
        name = f"{hit['algo']}-{off}"
        REC.mkdir(parents=True, exist_ok=True)
        f = REC / f"{name}.bin"
        f.write_bytes(buf[off:])
        dest = REC / name
        r = run(["7z", "x", "-y", f"-o{dest}", "-bd", str(f)])
        n = len([p for p in dest.rglob("*") if p.is_file()])
        INFO["hits"].append({"algo": hit["algo"], "offset": off, "files": n,
                             "rc": r.returncode,
                             "sample": [str(p.relative_to(dest)) for p in dest.rglob("*")
                                        if p.is_file()][:20]})


def scan_headers(buf: bytes) -> None:
    """Таблицы заголовков Inno Setup: 'Inno Setup Setup Data' + разбор чисел."""
    for m in re.finditer(rb"Inno Setup Setup Data[^\x00]{0,64}", buf):
        off = m.start()
        raw = m.group(0)[:64].decode("latin-1")
        INFO["hits"].append({"kind": "header", "offset": off, "text": raw})
        # пробуем прочитать числа сразу после строки, с разным выравниванием
        for pad in range(0, 8):
            base = off + len(m.group(0)) + pad
            vals = struct.unpack_from("<8I", buf, base) if base + 32 <= len(buf) else None
            if not vals:
                continue
            plausible = sum(1 for v in vals if 0 < v < len(buf))
            INFO["hits"].append({"kind": f"ints@{pad}", "offset": off, "values": list(vals),
                                 "plausible": f"{plausible}/8"})


def scan_pe_and_archives() -> None:
    """Смотрим, что дали распакованные потоки."""
    found = []
    for f in REC.glob("*.bin"):
        try:
            head = f.open("rb").read(4096)
        except OSError:
            continue
        if head[:2] == b"MZ":
            found.append({"file": f.name, "type": "PE"})
            r = run(["objdump", "-p", str(f)])
            imps = sorted(set(re.findall(r"DLL Name:\s*(\S+)", r.stdout or "")))
            found[-1]["imports"] = imps
        elif head[:4] == b"PK\x03\x04":
            found.append({"file": f.name, "type": "ZIP"})
        elif re.match(rb"[\x20-\x7e\t\r\n]{64,}", head):
            found.append({"file": f.name, "type": "text/ascii"})
    INFO["recovered_files"] = found


def main() -> None:
    REPORTS.mkdir(exist_ok=True)
    exe = Path((WORK / "exe-path.txt").read_text().strip())
    buf = exe.read_bytes()
    INFO["installer"] = str(exe)
    INFO["size"] = len(buf)

    hits = find_streams(buf)
    INFO["stream_count"] = len(hits)
    INFO["stream_offsets"] = {a: [h["offset"] for h in hits if h["algo"] == a][:20]
                              for a in {h["algo"] for h in hits}}

    scan_headers(buf)
    for hit in hits:
        if hit["algo"] in {"bzip2", "zlib", "zlib-max", "xz", "gzip"}:
            info = try_decompress(buf, hit)
            if info.get("size", 0) > 4096:
                INFO["streams"].append(info)
    carve_containers(buf, hits)
    scan_pe_and_archives()

    (OUT / "inno-recover.json").write_text(json.dumps(INFO, ensure_ascii=False, indent=1))
    md = ["# Восстановление данных из контейнера", "",
          f"- файл: `{exe.name}`, {len(buf) / 1048576:.1f} МБ", "",
          "## Сигнатуры потоков", "", "```",
          *[f"{a}: {', '.join(str(x) for x in offs)}" for a, offs in INFO["stream_offsets"].items()],
          "```", "", "## Заголовки Inno Setup", "", "```"]
    for h in INFO["hits"]:
        if h.get("kind") in {"header"} or str(h.get("kind", "")).startswith("ints"):
            md.append(json.dumps(h, ensure_ascii=False))
    md += ["```", "", "## Распакованные потоки", "", "```"]
    for s in INFO["streams"]:
        md.append(json.dumps({k: v for k, v in s.items() if k != "head_hex"}, ensure_ascii=False))
    md += ["```", "", "## Контейнеры внутри файла", "", "```",
           *[json.dumps(h, ensure_ascii=False) for h in INFO["hits"] if h.get("algo")], "```", "",
           "## Что нашли в распакованном", "", "```",
           *[json.dumps(f, ensure_ascii=False) for f in INFO.get("recovered_files", [])], "```"]
    (REPORTS / "18-inno-recover.md").write_text("\n".join(md))
    print(json.dumps({"streams": len(INFO["streams"]), "containers": len(
        [h for h in INFO["hits"] if h.get("algo")]),
        "recovered": len(INFO.get("recovered_files", []))}, ensure_ascii=False))


if __name__ == "__main__":
    main()
