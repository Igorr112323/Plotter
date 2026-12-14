#!/usr/bin/env python3
"""Классификация распакованного дерева и поиск ключевой логики.

Ищет: регистрацию/лицензию, управление станком (COM-порт, G-code, шаговые
моторы), сетевые эндпоинты, ключи подписи/шифрования, библиотеки драйверов.
"""
import json
import re
import subprocess
import sys
from collections import Counter, defaultdict
from pathlib import Path

BASE = Path(sys.argv[1] if len(sys.argv) > 1 else "work")
REPORTS = Path("Reports")
REPORTS.mkdir(exist_ok=True)

TEXT_EXT = {".cs", ".java", ".kt", ".js", ".ts", ".py", ".xml", ".json", ".ini", ".conf",
            ".txt", ".properties", ".yml", ".yaml", ".html", ".smali", ".lua", ".cpp",
            ".c", ".h", ".hpp", ".rs", ".go", ".m", ".mm", ".qml", ".ui", ".rc"}
BIN_EXT = {".exe", ".dll", ".so", ".dylib", ".node", ".apk", ".odex", ".dex", ".bin"}

TOPICS = {
    "регистрация и лицензия": re.compile(
        r"regist|activ|licen[cs]|serial\s*number|product\s*key|trial|expire|machine\s*code|"
        r"hardware\s*id|device\s*id|verify|auth|token|signature|md5|sha1|aes|rsa|"
        r"注册|激活|授权|许可|机器码|序列号|试用|验证|加密|解密|签名", re.I),
    "управление станком": re.compile(
        r"SerialPort|serial\.|/dev/tty|COM\d|baud|stopbits|parity|"
        r"\bG-?code\b|G0\b|G1\b|G2\b|G3\b|\bM3\b|\bM5\b|\bM17\b|feed\s*rate|"
        r"stepper|motor|axis|x_step|y_step|pen\s*(up|down)|servo|pwm|"
        r"grbl|marlin|repetier|smoothie|cnc|plotter|carriage|"
        r"步进|电机|串口|波特率|抬笔|落笔|写字|绘图", re.I),
    "сеть": re.compile(r"https?://[^\s\"'<>)]{6,120}", re.I),
    "крипто и ключи": re.compile(
        r"-----BEGIN [A-Z ]+KEY-----|AES/|HmacSHA|X509|"
        r"[A-Za-z0-9+/]{32,}={0,2}", re.I),
}


def sh(cmd: list[str]) -> str:
    try:
        r = subprocess.run(cmd, capture_output=True, text=True, timeout=1800)
        return r.stdout + r.stderr
    except Exception as exc:  # noqa: BLE001
        return f"<ошибка: {exc}>"


def strings_of(path: Path) -> str:
    return sh(["strings", "-n", "6", "-e", "l", str(path)]) + \
           sh(["strings", "-n", "6", str(path)])


def iter_files(root: Path):
    for p in root.rglob("*"):
        if p.is_file() and not p.is_symlink():
            yield p


def inventory(root: Path) -> None:
    files = list(iter_files(root))
    ext_counter: Counter[str] = Counter()
    ext_bytes: defaultdict[str, int] = defaultdict(int)
    total = 0
    for f in files:
        size = f.stat().st_size if f.exists() else 0
        total += size
        ext = f.suffix.lower() or "(без расширения)"
        ext_counter[ext] += 1
        ext_bytes[ext] += size

    out = ["# Инвентаризация распакованного дерева", "",
           f"Файлов: {len(files)}, суммарно: {total / 1048576:.1f} МБ", "",
           "| Расширение | Файлов | Размер, МБ |", "|---|---:|---:|"]
    for ext, _ in ext_counter.most_common(60):
        out.append(f"| `{ext}` | {ext_counter[ext]} | {ext_bytes[ext] / 1048576:.1f} |")
    out += ["", "## Крупнейшие файлы", "", "```"]
    for f in sorted(files, key=lambda p: p.stat().st_size, reverse=True)[:50]:
        out.append(f"{f.stat().st_size:>12}  {f.relative_to(root)}")
    out += ["```", ""]
    (REPORTS / "01-inventory.md").write_text("\n".join(out))


def binaries(root: Path) -> None:
    out = ["# Бинарники: технология и зависимости", "", "```"]
    for f in iter_files(root):
        if f.suffix.lower() not in BIN_EXT or f.stat().st_size > 400 * 1024 * 1024:
            continue
        desc = sh(["file", "-b", str(f)]).strip()
        head = strings_of(f)[:400_000]
        marks = sorted({m.lower() for m in re.findall(
            r"(?i)pyinstaller|_MEIPASS|electron|nw\.js|tauri|delphi|borland|\.NET Framework|"
            r"mscoree|UnityPlayer|Qt5Core|Qt6Core|AutoIt|Inno Setup|Nullsoft|NSIS|"
            r"VMProtect|Themida|Enigma|UPX|wxWidgets|CEF|Chromium|Java|Dalvik", head)})
        out += [f"=== {f.relative_to(root)}", f"    {desc}"]
        if marks:
            out.append(f"    признаки: {', '.join(marks)}")
    out += ["```", ""]
    (REPORTS / "02-binaries.md").write_text("\n".join(out))


def topic_scan(root: Path) -> None:
    """Проходит по текстовым и бинарным файлам, собирает попадания по темам."""
    buckets: dict[str, list[tuple[str, list[str]]]] = defaultdict(list)
    for f in iter_files(root):
        ext = f.suffix.lower()
        if ext in TEXT_EXT:
            try:
                text = f.read_text(errors="ignore")
            except OSError:
                continue
        elif ext in BIN_EXT and f.stat().st_size < 120 * 1024 * 1024:
            text = strings_of(f)
        else:
            continue
        if len(text) < 20:
            continue
        for topic, pattern in TOPICS.items():
            hits = sorted({m.group(0).strip() if isinstance(m, re.Match) else m
                           for m in pattern.finditer(text)})
            if hits:
                buckets[topic].append((str(f.relative_to(root)), hits[:80]))

    for topic, items in buckets.items():
        safe = re.sub(r"[^a-zа-я0-9]+", "-", topic.lower()).strip("-")
        lines = [f"# {topic.capitalize()}", "",
                 f"Файлов с совпадениями: {len(items)}", ""]
        for path, hits in sorted(items, key=lambda x: -len(x[1]))[:120]:
            lines += [f"## `{path}`", "", "```"] + hits + ["```", ""]
        (REPORTS / f"03-topic-{safe}.md").write_text("\n".join(lines))


def endpoints(root: Path) -> None:
    urls: Counter[str] = Counter()
    where: defaultdict[str, set[str]] = defaultdict(set)
    for f in iter_files(root):
        ext = f.suffix.lower()
        if ext in TEXT_EXT:
            try:
                text = f.read_text(errors="ignore")
            except OSError:
                continue
        elif ext in BIN_EXT and f.stat().st_size < 80 * 1024 * 1024:
            text = strings_of(f)
        else:
            continue
        for url in re.findall(r"https?://[A-Za-z0-9._~:/?#\[\]@!$&'()*+,;=%-]{6,160}", text):
            url = url.rstrip('.,;)"\'')
            urls[url] += 1
            where[url].add(str(f.relative_to(root)))
    out = ["# Сетевые адреса и эндпоинты", ""]
    for url, n in urls.most_common(400):
        hosts = sorted(where[url])[:3]
        out.append(f"- `{url}` — {n}× в {', '.join(hosts)}")
    (REPORTS / "04-endpoints.md").write_text("\n".join(out))


def main() -> None:
    root = BASE / "expanded"
    if not root.exists():
        root = BASE / "app"
    print("анализ:", root)
    inventory(root)
    binaries(root)
    topic_scan(root)
    endpoints(root)
    print("готово")


if __name__ == "__main__":
    main()
