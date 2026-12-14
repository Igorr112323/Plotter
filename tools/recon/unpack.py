#!/usr/bin/env python3
"""Рекурсивная распаковка архива пишущей машинки.

Разбирает zip / 7z / rar / apk / msi / cab / nsis / inno-setup инсталляторы
и складывает всё в один каталог, сохраняя карту «что откуда взялось».
"""
import json
import os
import shutil
import subprocess
import sys
import zipfile
from pathlib import Path

ROOT = Path(sys.argv[1] if len(sys.argv) > 1 else "work/app").resolve()
OUT = Path(sys.argv[2] if len(sys.argv) > 2 else "work/expanded").resolve()
MAP = Path(sys.argv[3] if len(sys.argv) > 3 else "work/expansion-map.json")
MAX_DEPTH = 6
ARCHIVE_EXT = {".zip", ".7z", ".rar", ".apk", ".jar", ".msi", ".cab", ".tar", ".gz",
               ".xz", ".tgz", ".iso", ".whl", ".nupkg", ".xapk", ".apks", ".aab"}
INSTALLER_EXT = {".exe", ".msi"}

record = []


def run(cmd, **kw):
    try:
        return subprocess.run(cmd, capture_output=True, text=True, timeout=1800, **kw)
    except Exception as exc:  # noqa: BLE001
        return subprocess.CompletedProcess(cmd, 1, "", str(exc))


def is_archive(path: Path) -> str | None:
    """Возвращает предполагаемый тип, если файл похож на контейнер."""
    name = path.name.lower()
    ext = path.suffix.lower()
    if ext in ARCHIVE_EXT:
        return ext
    try:
        head = path.open("rb").read(8)
    except OSError:
        return None
    if head.startswith(b"PK\x03\x04"):
        return ".zip"
    if head.startswith(b"7z\xbc\xaf"):
        return ".7z"
    if head.startswith(b"Rar!"):
        return ".rar"
    if head.startswith(b"MSCF"):
        return ".cab"
    return None


def looks_like_installer(path: Path) -> bool:
    ext = path.suffix.lower()
    if ext == ".msi":
        return True
    if ext != ".exe":
        return False
    try:
        blob = path.open("rb").read(4 * 1024 * 1024)
    except OSError:
        return False
    markers = (b"Inno Setup", b"Nullsoft", b"NSIS", b"SFX", b"7-Zip", b"INSTALLSHIELD",
               b"Wise Installation", b"Setup Factory")
    return any(m in blob for m in markers)


def extract(path: Path, dest: Path) -> bool:
    dest.mkdir(parents=True, exist_ok=True)
    kind = is_archive(path)
    if kind in {".zip", ".apk", ".jar", ".nupkg", ".xapk", ".apks", ".aab", ".whl"}:
        try:
            with zipfile.ZipFile(path) as zf:
                for info in zf.infolist():
                    # защита от path traversal и от «бомб»
                    target = (dest / info.filename).resolve()
                    if not str(target).startswith(str(dest)):
                        continue
                    if info.is_dir():
                        target.mkdir(parents=True, exist_ok=True)
                        continue
                    target.parent.mkdir(parents=True, exist_ok=True)
                    with zf.open(info) as src, target.open("wb") as dst:
                        shutil.copyfileobj(src, dst)
            return True
        except Exception:  # noqa: BLE001
            pass

    # inno setup
    if shutil.which("innoextract") and looks_like_installer(path):
        r = run(["innoextract", "-s", "-d", str(dest), "-e", str(path)])
        if r.returncode == 0 and any(dest.iterdir()):
            return True
    # всё остальное — 7z, он умеет exe-самораспаковщики, NSIS, msi, cab, rar
    if shutil.which("7z"):
        r = run(["7z", "x", "-y", f"-o{dest}", "-bd", str(path)])
        if r.returncode == 0 and any(dest.iterdir()):
            return True
    return False


def walk(path: Path, depth: int, origin: list[str]) -> None:
    try:
        entries = sorted(path.iterdir(), key=lambda p: p.name.lower())
    except OSError:
        return
    for entry in entries:
        if entry.is_symlink():
            continue
        if entry.is_dir():
            # обычные каталоги просто обходим, архивы внутри обрабатываем отдельно
            walk(entry, depth, origin + [entry.name])
            continue
        if not entry.is_file():
            continue
        try:
            size = entry.stat().st_size
        except OSError:
            continue
        origin_chain = origin + [entry.name]
        try:
            rel = str(entry.relative_to(ROOT))
        except ValueError:
            rel = str(entry)
        record.append({"path": rel, "size": size,
                       "origin": origin_chain, "depth": depth})
        if depth >= MAX_DEPTH or size < 1024:
            continue
        container = is_archive(entry) is not None
        installer = looks_like_installer(entry)
        # apk.1 / exe.1 — переименованные контейнеры, проверяем по сигнатуре
        if not container and not installer:
            continue
        if entry.stat().st_size > 900 * 1024 * 1024:
            continue
        stage = OUT / f"d{depth}" / entry.stem.replace(" ", "_")[:80]
        if stage.exists():
            shutil.rmtree(stage, ignore_errors=True)
        label = "installer" if installer else "archive"
        print(f"[d{depth}] {label}: {entry} -> {stage}", flush=True)
        if extract(entry, stage):
            record.append({"path": rel, "size": size,
                           "origin": origin_chain, "kind": "expanded_to",
                           "target": str(stage)})
            walk(stage, depth + 1, origin_chain)
        else:
            record.append({"path": rel, "size": size,
                           "origin": origin_chain, "kind": "extract_failed"})


def main() -> None:
    OUT.mkdir(parents=True, exist_ok=True)
    walk(ROOT, 0, [])
    MAP.write_text(json.dumps(record, ensure_ascii=False, indent=1))
    files = [r for r in record if r.get("kind") is None]
    print(f"файлов записано: {len(files)}, всего записей: {len(record)}")


if __name__ == "__main__":
    main()
