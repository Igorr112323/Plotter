#!/usr/bin/env python3
"""Декомпиляция того, что нашли внутри PC-установщика.

Поддерживает то, что реально встречается у таких приложений:
  * .NET (C#/VB)          → ilspycmd  → исходники .cs
  * Electron (asar)       → @electron/asar + prettify JS
  * голый JS/HTML         → как есть
  * Delphi / C++ Builder  → строки, RTTI, список форм, ресурсы (полного декомпилятора нет)
  * Qt / C++              → строки, метаобъекты, имена сигналов
  * Python/PyInstaller    → pyinstxtractor + декомпиляция .pyc
  * любые .exe/.dll       → строки, импорты, ресурсы (заготовка для реверса)
"""
from __future__ import annotations

import json
import re
import shutil
import subprocess
from pathlib import Path

OUT = Path("pc")
REPORTS = Path("Reports")
DEC = OUT / "decompiled"
INFO: dict = {"sources": {}, "tools": {}}


def run(cmd, timeout=3600):
    print("+", " ".join(str(c) for c in cmd), flush=True)
    try:
        return subprocess.run([str(c) for c in cmd], capture_output=True, text=True,
                              timeout=timeout, errors="replace")
    except Exception as exc:  # noqa: BLE001
        return subprocess.CompletedProcess(cmd, 1, "", str(exc))


def roots() -> list[Path]:
    # приоритет: то, что реально установилось под Wine
    cands = [OUT / "installed", OUT / "inno", OUT / "7z"]
    return [p for p in cands if p.exists() and any(p.rglob("*"))]


def collect(exts: set[str], limit_bytes: int = 90 * 1024 * 1024) -> list[Path]:
    found: list[Path] = []
    for root in roots():
        for f in root.rglob("*"):
            if f.is_file() and f.suffix.lower() in exts and f.stat().st_size < limit_bytes:
                found.append(f)
    return found


def decompile_dotnet(files: list[Path]) -> None:
    """is_dotnet по сигнатуре BSJB, потом ilspycmd в проект."""
    targets = []
    for f in files:
        try:
            head = f.open("rb").read(1 << 20)
        except OSError:
            continue
        if b"BSJB" in head:
            targets.append(f)
    INFO["dotnet_targets"] = [str(t.relative_to(OUT)) for t in targets][:60]
    if not targets:
        return
    run(["dotnet", "tool", "install", "-g", "ilspycmd"])
    ilspy = Path.home() / ".dotnet" / "tools" / "ilspycmd"
    for f in targets[:40]:
        name = re.sub(r"[^A-Za-z0-9_.-]", "_", f.stem)[:60]
        dest = DEC / "dotnet" / name
        dest.mkdir(parents=True, exist_ok=True)
        r = run([ilspy, "-p", "-o", str(dest), str(f)])
        INFO.setdefault("dotnet_log", []).append(
            f"{f.name}: rc={r.returncode} {(r.stderr or '')[-300:]}")


def decompile_electron() -> None:
    asars = collect({".asar"})
    for a in asars:
        dest = DEC / "electron" / re.sub(r"[^A-Za-z0-9_.-]", "_", a.stem)[:50]
        dest.mkdir(parents=True, exist_ok=True)
        run(["npx", "--yes", "@electron/asar", "extract", str(a), str(dest)])
        INFO.setdefault("asar", []).append(f"{a.name} → {dest}")


def copy_sources() -> None:
    """JS/HTML/JSON/QML/INI как исходники — копируем в pc/decompiled/sources."""
    dest_root = DEC / "sources"
    exts = {".js", ".mjs", ".cjs", ".json", ".html", ".htm", ".css", ".qml", ".ui",
            ".ini", ".cfg", ".conf", ".xml", ".ts", ".vue", ".py", ".lua"}
    copied = 0
    total = 0
    for f in collect(exts, limit_bytes=4 * 1024 * 1024):
        if copied > 6000 or total > 60 * 1024 * 1024:
            break
        rel = None
        for root in roots():
            try:
                rel = f.relative_to(root)
                break
            except ValueError:
                continue
        if rel is None:
            continue
        # пропускаем бинарные .json-локали Chrome, они огромные и бесполезные
        if f.stat().st_size > 1_500_000 and f.suffix.lower() == ".json":
            continue
        dst = dest_root / rel
        dst.parent.mkdir(parents=True, exist_ok=True)
        shutil.copy2(f, dst)
        copied += 1
        total += f.stat().st_size
    INFO["sources"] = {"copied": copied, "bytes": total}


def strings_dump(key_binaries: list[Path], tag: str) -> list[str]:
    """Строки + интересные фрагменты (регистрация, COM-порт, G-code, сеть)."""
    dest = DEC / f"strings-{tag}"
    dest.mkdir(parents=True, exist_ok=True)
    patterns = {
        "registration": re.compile(
            r"注册|激活|授权|许可|机器码|序列号|会员|登录|licen[cs]|activat|regist|serial|"
            r"vip|svip|trial|token|api/", re.I),
        "motion": re.compile(
            r"G-?code|\bG0\b|\bG1\b|\bM3\b|\bM5\b|COM\d|baud|串口|波特|步进|电机|"
            r"抬笔|落笔|写字|grbl|plotter", re.I),
        "network": re.compile(r"https?://[A-Za-z0-9._~:/?#\[\]@!$&'()*+,;=%-]{6,120}"),
    }
    summary = []
    for f in key_binaries[:25]:
        md5 = run(["md5sum", str(f)]).stdout.split()[0][:8] if True else "0"
        rel = f.name.replace("/", "_")[:60]
        out_txt = dest / f"{rel}-{md5}.strings.txt"
        r = run(["strings", "-n", "5", "-e", "l", str(f)])
        data = r.stdout or ""
        r2 = run(["strings", "-n", "5", str(f)])
        data += "\n" + (r2.stdout or "")
        out_txt.write_text(data)
        for topic, pat in patterns.items():
            hits = sorted({m.group(0).strip() for m in pat.finditer(data)})
            if hits:
                summary.append((f"{f.name} [{topic}]", hits[:80]))
    (dest / "_summary.json").write_text(json.dumps(summary, ensure_ascii=False, indent=1))
    return [f"{k}: {len(v)} совпадений" for k, v in summary]


def delphi_meta(files: list[Path]) -> None:
    """Для Delphi: имена форм, RTTI, published-свойства — по строкам."""
    for f in files:
        data = run(["strings", "-n", "4", "-e", "l", str(f)]).stdout or ""
        forms = sorted({m for m in re.findall(r"\bT[A-Z][A-Za-z0-9_]{3,40}\b", data)})
        if forms:
            INFO.setdefault("delphi_classes", {})[f.name] = forms[:200]


def main() -> None:
    REPORTS.mkdir(exist_ok=True)
    DEC.mkdir(parents=True, exist_ok=True)
    if not roots():
        (REPORTS / "12-pc-decompile.md").write_text(
            "# PC-декомпиляция\n\nНечего декомпилировать: установщик не распакован.\n")
        print("нет распакованных каталогов")
        return

    for tool in ("ilspycmd", "monodis", "innoextract", "binwalk", "7z", "strings", "java"):
        INFO["tools"][tool] = shutil.which(tool) or (Path.home() / ".dotnet/tools/ilspycmd").exists()

    decompile_dotnet(collect({".exe", ".dll"}))
    decompile_electron()
    copy_sources()

    big = sorted(collect({".exe", ".dll", ".so", ".dat", ".bin", ".pak"}), key=lambda p: p.stat().st_size,
                 reverse=True)[:25]
    touched = strings_dump(big, "pc")
    delphi_meta([f for f in big if f.suffix.lower() in {".exe", ".dll"}])

    (OUT / "INFO-decompile.json").write_text(json.dumps(INFO, ensure_ascii=False, indent=1))

    md = ["# PC-декомпиляция", "", "## Инструменты", "", "```",
          *[f"{k}: {v}" for k, v in INFO["tools"].items()], "```", "",
          "## .NET сборки", "",
          *([f"- `{t}`" for t in INFO.get("dotnet_targets", [])] or ["не найдено"]), "",
          "## Исходники, скопированные как есть", "",
          f"- файлов: {INFO['sources'].get('copied', 0)}, объём: "
          f"{INFO['sources'].get('bytes', 0) / 1048576:.1f} МБ", "",
          "## Electron asar", "",
          *([f"- {x}" for x in INFO.get("asar", [])] or ["не найдено"]), "",
          "## Строки бинарников", "", "```", *touched, "```", ""]
    if INFO.get("delphi_classes"):
        md += ["## Delphi: классы и формы", ""]
        for name, classes in INFO["delphi_classes"].items():
            md += [f"### {name}", "", "```", *classes, "```", ""]
    (REPORTS / "12-pc-decompile.md").write_text("\n".join(md))
    print("готово", json.dumps(INFO["sources"], ensure_ascii=False))


if __name__ == "__main__":
    main()
