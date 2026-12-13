#!/usr/bin/env python3
"""Разбор PC-инсталлятора: что за упаковщик, что внутри, где настоящий код.

Задача — снять «скорлупу» установщика (Inno Setup / NSIS / 7z SFX / CEF-bootstrap)
и добраться до файлов приложения, которые уже потом декомпилируются
(ilspycmd для .NET, jadx/asar для Electron, strings+дизассемблер для нативного).
"""
from __future__ import annotations

import json
import re
import shutil
import subprocess
import sys
from pathlib import Path

WORK = Path("work")
OUT = Path("pc")
REPORTS = Path("Reports")
INFO: dict = {}


def run(cmd, timeout=3600):
    print("+", " ".join(str(c) for c in cmd), flush=True)
    try:
        return subprocess.run([str(c) for c in cmd], capture_output=True, text=True,
                              timeout=timeout, errors="replace")
    except Exception as exc:  # noqa: BLE001
        return subprocess.CompletedProcess(cmd, 1, "", str(exc))


def find_installer() -> Path | None:
    """Достаём установщик из архива релиза (матрёшка zip-в-zip)."""
    cached = WORK / "exe-path.txt"
    if cached.exists():
        p = Path(cached.read_text().strip())
        if p.exists():
            return p
    zip_path = WORK / "1.zip"
    if not zip_path.exists():
        WORK.mkdir(exist_ok=True)
        run(["gh", "release", "download", "xieziji-v1.0", "--pattern", "1.zip", "--dir", str(WORK)])
    staging = WORK / "pe"
    if not any(staging.rglob("*.exe")) if staging.exists() else True:
        staging.mkdir(parents=True, exist_ok=True)
        layer1 = WORK / "pe-l1"
        if not any(layer1.rglob("*")) if layer1.exists() else True:
            run(["7z", "x", "-y", f"-o{layer1}", "-bd", str(zip_path)])
        for inner in layer1.rglob("*.zip"):
            run(["7z", "x", "-y", f"-o{staging}", "-bd", str(inner)])
    exes = sorted((p for p in staging.rglob("*.exe") if p.stat().st_size > 5_000_000),
                  key=lambda p: p.stat().st_size, reverse=True)
    if not exes:
        return None
    cached.write_text(str(exes[0]))
    return exes[0]



def build_innoextract() -> Path | None:
    """Свежий innoextract из исходников: версия из Ubuntu не знает новые Inno Setup."""
    local = WORK / "innoextract" / "innoextract"
    if local.exists():
        return local
    src = WORK / "innoextract-src"
    if (src / ".git").exists():
        shutil.rmtree(src, ignore_errors=True)
    src.parent.mkdir(parents=True, exist_ok=True)
    r = run(["git", "clone", "--depth", "1",
             "https://github.com/dscharrer/innoextract.git", str(src)], timeout=900)
    if r.returncode != 0:
        INFO["innoextract_build"] = ["clone failed", (r.stderr or "")[-1000:]]
        return None
    build = src / "build"
    run(["apt-get", "install", "-y", "-qq", "cmake", "g++", "libboost-all-dev",
         "libboost-program-options-dev", "libboost-iostreams-dev", "zlib1g-dev",
         "liblzma-dev", "libbz2-dev", "libiconv-hook-dev"], timeout=1800)
    conf = run(["cmake", "-S", str(src), "-B", str(build), "-DCMAKE_BUILD_TYPE=Release",
                "-DBoost_USE_STATIC_LIBS=OFF"], timeout=900)
    if conf.returncode != 0:
        INFO["innoextract_build"] = ["cmake configure failed", (conf.stderr or "")[-4000:]]
        return None
    r = run(["cmake", "--build", str(build), "-j", "4"], timeout=3000)
    INFO["innoextract_build"] = [f"build rc={r.returncode}", (r.stderr or "")[-1500:]]
    found = list(build.rglob("innoextract"))
    for f in found:
        if f.is_file():
            f.chmod(0o755)
            return f
    return None


def sniff(path: Path) -> None:
    """Определяем упаковщик по сигнатурам и строкам."""
    head = path.open("rb").read(2 * 1024 * 1024)
    INFO["size"] = path.stat().st_size
    INFO["file"] = run(["file", "-b", str(path)]).stdout.strip()
    INFO["md5"] = run(["md5sum", str(path)]).stdout.split()[0]
    INFO["pe_imports"] = sorted(set(re.findall(r"DLL Name:\s*(\S+)",
                                               run(["objdump", "-p", str(path)]).stdout or "")))
    INFO["pe_sections"] = [l.strip() for l in (run(["objdump", "-h", str(path)]).stdout or "").splitlines()
                           if re.match(r"^\s*\d+\s", l)][:20]

    markers = {
        "Inno Setup": [b"Inno Setup", b"JR.Inno.Setup", b"INNO"],
        "NSIS": [b"Nullsoft", b"NSIS", b"NSIS Error"],
        "7z SFX": [b"7-Zip", b"SFX"],
        "InstallShield": [b"InstallShield", b"InstallShield Software"],
        "Wise": [b"Wise Installation"],
        "Delphi/Borland": [b"Borland", b"Delphi", b"Embarcadero"],
        "CEF/Chromium": [b"CefSharp", b"libcef", b"Chromium", b"chrome_elf"],
        "Electron": [b"electron.asar", b"app.asar", b"Electron"],
        "UPX": [b"UPX!"],
        "VMProtect/Themida": [b"VMProtect", b"Themida", b".themida"],
        "C#/.NET": [b"mscoree.dll", b"BSJB", b"_CorExeMain"],
        "Qt": [b"Qt5Core", b"Qt6Core", b"QtCore"],
        "Python": [b"python3", b"_MEIPASS", b"PyInstaller"],
        "Nullsoft-install": [b"nsis"],
    }
    found = {}
    for name, sigs in markers.items():
        hits = [s.decode("latin-1", "ignore") for s in sigs if s in head]
        if hits:
            found[name] = hits
    INFO["markers"] = found

    # версия установщика из ресурса, если есть
    ver = run(["7z", "l", "-slt", str(path)])
    INFO["7z_list_head"] = (ver.stdout or "")[:1500]


def try_inno(path: Path) -> dict:
    dest = OUT / "inno"
    res: dict = {"tool": "innoextract"}
    exe = build_innoextract() or shutil.which("innoextract")
    if not exe:
        res["error"] = "innoextract не установлен"
        return res
    res["binary"] = str(exe)
    r = run([exe, "-l", "-i", str(path)])
    if r.returncode != 0:
        # некоторые сборки понимают длинные опции иначе
        r = run([exe, "--list", "--include", str(path)])
    res["list"] = (r.stdout or "")[:8000]
    res["list_err"] = (r.stderr or "")[:4000]
    dest.mkdir(parents=True, exist_ok=True)
    r2 = run([exe, "-s", "-d", str(dest), "-e", str(path)])
    res["extract_rc"] = r2.returncode
    res["extract_out"] = ((r2.stdout or "") + (r2.stderr or ""))[-6000:]
    res["files"] = len([p for p in dest.rglob("*") if p.is_file()])
    return res


def try_7z(path: Path) -> dict:
    dest = OUT / "7z"
    dest.mkdir(parents=True, exist_ok=True)
    r = run(["7z", "x", "-y", f"-o{dest}", "-bd", str(path)])
    files = [p for p in dest.rglob("*") if p.is_file()]
    return {"tool": "7z", "rc": r.returncode, "files": len(files),
            "out": ((r.stdout or "") + (r.stderr or ""))[-6000:],
            "list": [f"{p.stat().st_size:>12} {p.relative_to(dest)}"
                     for p in sorted(files, key=lambda x: x.stat().st_size, reverse=True)[:80]]}


def try_7z_nested(root: Path, depth: int = 0) -> list[str]:
    """Внутри установщика часто ещё один архив (или каталог app/)."""
    log = []
    if depth > 2:
        return log
    for f in list(root.rglob("*")):
        if not f.is_file():
            continue
        low = f.name.lower()
        if low.endswith((".zip", ".7z", ".cab", ".msi", ".tar", ".gz")) or low.endswith(".exe"):
            if f.stat().st_size < 1024:
                continue
            dest = f.parent / (f.name + f"_x")
            dest.mkdir(exist_ok=True)
            r = run(["7z", "x", "-y", f"-o{dest}", "-bd", str(f)])
            got = len([p for p in dest.rglob("*") if p.is_file()])
            log.append(f"{f.name}: rc={r.returncode}, файлов={got}")
            if got:
                log.extend(try_7z_nested(dest, depth + 1))
    return log


def classify_tree(root: Path) -> None:
    """Что за код внутри: .NET, Electron/asar, JS, Delphi, Qt, Python, нативное."""
    files = [p for p in root.rglob("*") if p.is_file()]
    by_ext: dict[str, int] = {}
    for f in files:
        e = f.suffix.lower() or "(none)"
        by_ext[e] = by_ext.get(e, 0) + 1
    INFO["ext_counts"] = dict(sorted(by_ext.items(), key=lambda kv: -kv[1])[:40])
    INFO["total_files"] = len(files)

    dotnet, electron_asar, js, python, qt, delphi = [], [], [], [], [], []
    for f in files:
        low = f.name.lower()
        if low.endswith((".dll", ".exe")):
            sig = f.open("rb").read(4096)
            if b"BSJB" in sig or b"mscoree" in sig:
                dotnet.append(str(f.relative_to(root)))
            if b"Borland" in sig or b"Embarcadero" in sig:
                delphi.append(str(f.relative_to(root)))
            if b"Qt5Core" in sig or b"Qt6Core" in sig:
                qt.append(str(f.relative_to(root)))
        if low.endswith(".asar") or low == "app.asar":
            electron_asar.append(str(f.relative_to(root)))
        elif low.endswith((".js", ".mjs", ".ts")) and f.stat().st_size < 6_000_000:
            js.append(str(f.relative_to(root)))
        elif low.endswith(".pyc") or low == "python.exe" or low.startswith("python3"):
            python.append(str(f.relative_to(root)))
    INFO["dotnet"] = dotnet[:100]
    INFO["asar"] = electron_asar
    INFO["js_sample"] = js[:60]
    INFO["python"] = python[:40]
    INFO["qt"] = qt[:20]
    INFO["delphi"] = delphi[:20]


def export_sources(root: Path) -> dict:
    """Копируем в репозиторий то, что можно читать как код или близко к нему."""
    result = {"copied": []}
    target = OUT / "extracted"
    target.mkdir(parents=True, exist_ok=True)

    # 1) JS/JSON/HTML/CSS/QML/CONFIG — исходники как есть
    keep_ext = {".js", ".mjs", ".cjs", ".json", ".html", ".htm", ".css", ".qml", ".ui",
                ".ini", ".cfg", ".conf", ".xml", ".yaml", ".yml", ".txt", ".sql", ".lua",
                ".py", ".ts", ".map"}
    for f in root.rglob("*"):
        if not f.is_file() or f.suffix.lower() not in keep_ext:
            continue
        if f.stat().st_size > 3_000_000:
            continue
        rel = f.relative_to(root)
        if any(part.lower() in {"locales", "chrome_100_percent.pak"} for part in rel.parts):
            continue
        dst = target / rel
        dst.parent.mkdir(parents=True, exist_ok=True)
        shutil.copy2(f, dst)
        result["copied"].append(str(rel))

    # всего копируем не больше ~30 МБ, чтобы не раздувать репозиторий
    return result


def main() -> None:
    REPORTS.mkdir(exist_ok=True)
    OUT.mkdir(exist_ok=True)
    installer = find_installer()
    if not installer:
        Path("pc/INFO.json").write_text(json.dumps({"error": "установщик не найден"}, ensure_ascii=False, indent=1))
        print("установщик не найден")
        return
    INFO["installer"] = str(installer)
    sniff(installer)

    INFO["inno"] = try_inno(installer)
    if not INFO["inno"].get("files"):
        INFO["seven"] = try_7z(installer)
        base = OUT / "7z"
    else:
        base = OUT / "inno"

    if base.exists():
        INFO["nested"] = try_7z_nested(base)
        classify_tree(base)
        INFO["export"] = {"copied_count": len(export_sources(base)["copied"])}

    (OUT / "INFO.json").write_text(json.dumps(INFO, ensure_ascii=False, indent=1))

    md = ["# PC-установщик: что внутри", "",
          f"- Файл: `{Path(installer).name}`, {INFO['size'] / 1048576:.1f} МБ",
          f"- `file`: {INFO['file']}",
          f"- md5: `{INFO['md5']}`", "",
          "## Упаковщик", ""]
    for k, v in INFO.get("markers", {}).items():
        md.append(f"- **{k}**: {', '.join(v)}")
    md += ["", "## Импорты PE", "", "```", *INFO.get("pe_imports", [])[:60], "```", "",
           "## Inno Setup", ""]
    md += ["```", INFO["inno"].get("list", "")[:3000],
           INFO["inno"].get("list_err", "")[:1500],
           INFO["inno"].get("extract_out", "")[:2500], "```"]
    if "seven" in INFO:
        md += ["", "## 7z", "", "```", INFO["seven"].get("out", "")[:3000], "```", ""]
        md += ["", "### Крупнейшие файлы", "", "```", *INFO["seven"].get("list", []), "```"]
    md += ["", "## Состав после распаковки", "", "```"]
    md += [f"{n:>6}  {e}" for e, n in INFO.get("ext_counts", {}).items()]
    md += ["```", ""]
    for key, title in (("dotnet", ".NET сборки"), ("delphi", "Delphi/Borland"),
                       ("asar", "Electron asar"), ("python", "Python")):
        if INFO.get(key):
            md += [f"### {title}", "", "```", *INFO[key], "```", ""]
    (REPORTS / "11-pc-installer.md").write_text("\n".join(md))
    print(json.dumps({k: INFO[k] for k in ("size", "markers", "ext_counts", "total_files")
                      if k in INFO}, ensure_ascii=False)[:1500])


if __name__ == "__main__":
    main()
