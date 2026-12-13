#!/usr/bin/env python3
"""Вытаскивает исходники самого приложения (Android + PC) в репозиторий.

Внутри релизного архива лежит учебный пакет: APK (Android) и установщик (PC).
Скрипт добирается до них, декомпилирует APK через jadx и складывает в
`decompiled/android/` только код приложения (com.example.xie) плюс ресурсы,
в PC-части — распакованный установщик и значимые строки.

Запускается в CI:  python3 tools/recon/extract_app.py
"""
from __future__ import annotations

import json
import os
import re
import shutil
import subprocess
import sys
from pathlib import Path

WORK = Path("work")
APP_ZIP = WORK / "1.zip"
TAG = os.environ.get("RELEASE_TAG", "xieziji-v1.0")
ASSET = os.environ.get("ASSET_NAME", "1.zip")
OUT = Path("decompiled")
ANDROID_OUT = OUT / "android"
PC_OUT = OUT / "pc"
REPORTS = Path("Reports")
KEEP_PACKAGE = "com/example/xie"

SIGNAL = re.compile(
    r"grbl|serial|usb|bluetooth|mqtt|http|https|regist|login|token|licen|vip|会员|注册|登录|"
    r"激活|机器码|串口|波特|写字|笔", re.I)


def run(cmd: list[str], **kw) -> subprocess.CompletedProcess:
    print("+", " ".join(str(c) for c in cmd), flush=True)
    return subprocess.run([str(c) for c in cmd], capture_output=True, text=True, **kw)


def ensure_zip() -> None:
    if APP_ZIP.exists() and APP_ZIP.stat().st_size > 300_000_000:
        return
    WORK.mkdir(exist_ok=True)
    run(["gh", "release", "download", TAG, "--pattern", ASSET, "--dir", str(WORK)], check=False)
    if not APP_ZIP.exists():
        sys.exit("не удалось скачать архив релиза")


def seven_zip(src: Path, dest: Path) -> bool:
    dest.mkdir(parents=True, exist_ok=True)
    tool = shutil.which("7z") or shutil.which("7zz") or shutil.which("7za")
    if tool:
        r = run([tool, "x", "-y", f"-o{dest}", "-bd", str(src)])
        if r.returncode == 0:
            return True
    try:
        import zipfile
        with zipfile.ZipFile(src) as zf:
            zf.extractall(dest)
        return True
    except Exception:  # noqa: BLE001
        return False


def find_all(root: Path, patterns: tuple[str, ...]) -> list[Path]:
    found = []
    for p in root.rglob("*"):
        if not p.is_file():
            continue
        name = p.name.lower()
        if any(re.search(pat, name) for pat in patterns):
            found.append(p)
    return sorted(found, key=lambda p: p.stat().st_size, reverse=True)


def install_jadx() -> Path | None:
    base = WORK / "jadx"
    if (base / "bin" / "jadx").exists():
        return base / "bin" / "jadx"
    ver = "1.5.1"
    r = run(["curl", "-sS", "--max-time", "60",
             "https://api.github.com/repos/skylot/jadx/releases/latest"])
    m = re.search(r'"tag_name"\s*:\s*"v?([0-9.]+)"', r.stdout or "")
    if m:
        ver = m.group(1)
    arch = WORK / "jadx.zip"
    run(["curl", "-sSL", "--max-time", "600", "-o", str(arch),
         f"https://github.com/skylot/jadx/releases/download/v{ver}/jadx-{ver}.zip"])
    base.mkdir(parents=True, exist_ok=True)
    run(["unzip", "-q", "-o", str(arch), "-d", str(base)])
    exe = base / "bin" / "jadx"
    if exe.exists():
        exe.chmod(0o755)
        return exe
    return None


def strip_prefix(root: Path) -> Path:
    """jadx создаёт sources/ и resources/ — работаем от их родителя."""
    return root


def do_android(apk: Path) -> dict:
    info: dict = {"apk": str(apk), "size": apk.stat().st_size}
    jadx = install_jadx()
    raw = WORK / "jadx-out"
    if not (raw / "sources" / KEEP_PACKAGE).exists():
        if raw.exists():
            shutil.rmtree(raw, ignore_errors=True)
        if jadx:
            r = run([jadx, "-d", raw, "--deobf", "--threads-count", "4", str(apk)], timeout=None)
            (REPORTS / "10-jadx.log").write_text((r.stdout or "")[-40000:] + (r.stderr or "")[-40000:])
        else:
            # без jadx — хотя бы распакуем dex и ресурсы
            seven_zip(apk, raw)
    src = raw / "sources" / KEEP_PACKAGE
    dst = ANDROID_OUT / "sources" / KEEP_PACKAGE
    if src.exists():
        if dst.exists():
            shutil.rmtree(dst, ignore_errors=True)
        shutil.copytree(src, dst)
        info["app_files"] = sum(1 for _ in dst.rglob("*.java"))
        info["app_bytes"] = sum(p.stat().st_size for p in dst.rglob("*.java"))

    res = raw / "resources"
    if res.exists():
        man = res / "AndroidManifest.xml"
        if man.exists():
            ANDROID_OUT.mkdir(parents=True, exist_ok=True)
            shutil.copy2(man, ANDROID_OUT / "AndroidManifest.xml")
        loc = res / "assets" / "localization"
        if loc.exists():
            keep = ANDROID_OUT / "localization"
            keep.mkdir(parents=True, exist_ok=True)
            for f in loc.iterdir():
                if f.is_file() and f.stat().st_size < 3_000_000 and re.search(
                        r"(^|[-_])(ru|en|zh)", f.name, re.I):
                    shutil.copy2(f, keep / f.name)
        # строки интерфейса
        vals = res / "res" / "values"
        if vals.exists():
            keep = ANDROID_OUT / "values"
            keep.mkdir(parents=True, exist_ok=True)
            for name in ("strings.xml", "arrays.xml"):
                f = vals / name
                if f.exists():
                    shutil.copy2(f, keep / name)

    # нативные библиотеки и dex — только список, содержимое не нужно
    if raw.exists():
        info["dex"] = [str(p.relative_to(raw)) for p in raw.glob("*.dex")]
        info["native_libs"] = sorted({p.name for p in raw.rglob("lib*.so")})
        assets = raw / "resources" / "assets"
        if assets.exists():
            info["assets_top"] = sorted({p.name for p in assets.iterdir()})[:80]
    return info


def do_pc(exe: Path) -> dict:
    info: dict = {"installer": str(exe), "size": exe.stat().st_size}
    info["file"] = run(["file", "-b", str(exe)]).stdout.strip()
    extracted = WORK / "pc"
    if extracted.exists():
        shutil.rmtree(extracted, ignore_errors=True)
    ok = False
    if shutil.which("innoextract"):
        r = run(["innoextract", "-s", "-d", str(extracted), "-e", str(exe)])
        ok = r.returncode == 0 and any(extracted.iterdir())
        info["inno"] = (r.stdout or "")[-4000:] + (r.stderr or "")[-4000:]
    if not ok:
        ok = seven_zip(exe, extracted)
        info["seven"] = ok
    if not ok:
        info["extract"] = "не удалось распаковать установщик"
        return info

    files = sorted((p for p in extracted.rglob("*") if p.is_file()),
                   key=lambda p: p.stat().st_size, reverse=True)
    info["files"] = [f"{p.stat().st_size:>10} {p.relative_to(extracted)}" for p in files[:120]]
    PC_OUT.mkdir(parents=True, exist_ok=True)

    # значимые строки: лицензия/сеть/станок — читаемая выжимка
    lines: list[str] = []
    for f in files:
        if f.suffix.lower() not in {".exe", ".dll", ".js", ".json", ".ini", ".xml", ".txt",
                                    ".py", ".lua", ".html", ".cfg", ".db"}:
            continue
        if f.stat().st_size > 150 * 1024 * 1024:
            continue
        if f.suffix.lower() in {".js", ".json", ".ini", ".xml", ".txt", ".py", ".lua", ".html",
                                ".cfg"} and f.stat().st_size < 5_000_000:
            text = f.read_text(errors="ignore")
        else:
            r = run(["strings", "-n", "5", str(f)])
            text = r.stdout or ""
        hits = sorted({ln.strip() for ln in text.splitlines()
                       if SIGNAL.search(ln) and 5 < len(ln.strip()) < 300})
        if hits:
            lines.append(f"### {f.relative_to(extracted)}")
            lines.extend(hits[:400])
            lines.append("")
    (PC_OUT / "разбор-строк.md").write_text(
        "# Установщик для PC: значимые строки\n\n" + "\n".join(lines))

    # импорты главного бинарника — понять, с чем программа работает
    dumps = []
    for f in files[:5]:
        if f.suffix.lower() in {".exe", ".dll"}:
            r = run(["objdump", "-p", str(f)])
            imports = re.findall(r"DLL Name:\s*(\S+)", r.stdout or "")
            dumps.append({"file": str(f.relative_to(extracted)), "imports": sorted(set(imports))})
    (PC_OUT / "imports.json").write_text(json.dumps(dumps, ensure_ascii=False, indent=1))
    return info


def main() -> None:
    REPORTS.mkdir(exist_ok=True)
    ensure_zip()

    app_dir = WORK / "app"
    if not app_dir.exists() or not any(app_dir.iterdir()):
        seven_zip(APP_ZIP, app_dir)
    # внутри zip может быть ещё zip
    for inner in find_all(app_dir, (r"\.zip$",)):
        if inner.stat().st_size > 1000:
            seven_zip(inner, WORK / "inner")
    roots = [app_dir, WORK / "inner"]
    roots = [r for r in roots if r.exists()]

    info: dict = {}
    apks = [p for r in roots for p in find_all(r, (r"\.apk(\.\d+)?$",))]
    if apks:
        info["android"] = do_android(apks[0])
    exes = [p for r in roots for p in find_all(r, (r"\.exe$", r"\.msi$"))]
    exes = [e for e in exes if e.stat().st_size > 5_000_000]
    if exes:
        info["pc"] = do_pc(exes[0])

    (REPORTS / "10-app-map.json").write_text(json.dumps(info, ensure_ascii=False, indent=1))

    lines = ["# Карта приложения", ""]
    a = info.get("android")
    if a:
        lines += ["## Android (APK)", "",
                  f"- Файл: `{Path(a['apk']).name}`, {a['size'] / 1048576:.1f} МБ",
                  f"- Код приложения `com.example.xie`: {a.get('app_files', 0)} файлов, "
                  f"{a.get('app_bytes', 0) / 1048576:.1f} МБ",
                  f"- dex: {', '.join(a.get('dex', [])) or '—'}",
                  f"- нативные библиотеки: {', '.join(a.get('native_libs', [])) or '—'}", ""]
        if a.get("assets_top"):
            lines += ["Ассеты: " + ", ".join(f"`{x}`" for x in a["assets_top"]), ""]
    p = info.get("pc")
    if p:
        lines += ["## PC (установщик)", "",
                  f"- Файл: `{Path(p['installer']).name}`, {p['size'] / 1048576:.1f} МБ",
                  f"- тип: {p.get('file', '—')}",
                  f"- распаковано: {'да' if p.get('files') else 'нет'}", "",
                  "```", *p.get("files", [])[:60], "```", ""]
    (REPORTS / "10-app-map.md").write_text("\n".join(lines))
    print(json.dumps(info, ensure_ascii=False)[:2000])


if __name__ == "__main__":
    main()
