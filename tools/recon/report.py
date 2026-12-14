#!/usr/bin/env python3
"""Сводит результаты декомпиляции в читаемые отчёты и находит логику регистрации.

Ищет в декомпилированном коде:
  * экраны/активности/классы регистрации и активации;
  * проверки лицензии и то, чем они ограничивают работу;
  * места, где программа общается со станком (порт, протокол, команды);
  * точки, где проще всего отключить проверку.
"""
import re
import sys
from collections import Counter, defaultdict
from pathlib import Path

BASE = Path(sys.argv[1] if len(sys.argv) > 1 else "work")
REPORTS = Path("Reports")
REPORTS.mkdir(exist_ok=True)
DECOMP = BASE / "decompiled"

SRC_EXT = {".java", ".kt", ".cs", ".js", ".ts", ".py", ".smali", ".xml", ".json", ".lua"}

REG_PAT = re.compile(
    r"regist|sign_?up|signin|login|activ|licen[cs]|serial|product_?key|trial|expire|"
    r"machine_?code|device_?id|hwid|vip|auth|verify|会员|注册|激活|授权|许可|机器码|序列号|试用|登录|验证",
    re.I)
MOTION_PAT = re.compile(
    r"serial|\bport\b|baud|\bcom\d|usb|bluetooth|ble|gatt|\bG0\b|\bG1\b|step|stepper|"
    r"motor|pen|servo|\baxis\b|draw|plot|handwrit|写字|笔|电机|串口|蓝牙", re.I)


def files(root: Path, exts: set[str]):
    if not root.exists():
        return
    for p in root.rglob("*"):
        if p.is_file() and p.suffix.lower() in exts and p.stat().st_size < 4 * 1024 * 1024:
            yield p


def score(path: Path, pattern: re.Pattern) -> int:
    try:
        text = path.read_text(errors="ignore")
    except OSError:
        return 0
    return len(pattern.findall(text))


def app_roots() -> list[Path]:
    """Ищем код самого приложения, а не библиотек AndroidX/Kotlin."""
    cands = [p for p in DECOMP.rglob("com/example/xie") if p.is_dir()]
    return cands or ([DECOMP] if DECOMP.exists() else [])


def rank(root: Path, pattern: re.Pattern, limit: int = 40) -> list[tuple[int, Path]]:
    scored = []
    for f in files(root, SRC_EXT):
        s = score(f, pattern)
        if s:
            scored.append((s, f))
    scored.sort(key=lambda x: -x[0])
    return scored[:limit]


def short(path: Path) -> str:
    parts = path.parts
    if "com" in parts:
        return "/".join(parts[parts.index("com"):])
    try:
        return str(path.relative_to(DECOMP))
    except ValueError:
        return str(path)


def sniff(path: Path, pattern: re.Pattern, limit: int = 25) -> list[str]:
    out = []
    try:
        for line in path.read_text(errors="ignore").splitlines():
            if pattern.search(line):
                line = line.strip()
                if line and line not in out:
                    out.append(line[:220])
            if len(out) >= limit:
                break
    except OSError:
        pass
    return out


def summarize() -> None:
    # какие наборы появились
    kits = sorted([p.name for p in DECOMP.glob("*") if p.is_dir()]) if DECOMP.exists() else []
    out = ["# Что удалось декомпилировать", ""]
    if not DECOMP.exists():
        out.append("Каталог декомпиляции пуст — смотрите артефакт workflow.")
    for kit in kits:
        n = sum(1 for _ in files(DECOMP / kit, SRC_EXT))
        size = sum(f.stat().st_size for f in files(DECOMP / kit, SRC_EXT))
        out.append(f"- `{kit}` — файлов исходников: {n}, объём: {size / 1048576:.1f} МБ")
    out += ["", "## Манифесты приложений", ""]
    for man in list((DECOMP).rglob("AndroidManifest.xml"))[:10]:
        out += [f"### `{man.relative_to(DECOMP)}`", "", "```xml",
                man.read_text(errors="ignore")[:4000], "```", ""]
    (REPORTS / "06-decompiled.md").write_text("\n".join(out))


def rank_apps(pattern: re.Pattern, limit: int = 60) -> list[tuple[int, Path]]:
    scored: list[tuple[int, Path]] = []
    for root in app_roots():
        scored.extend(rank(root, pattern, limit))
    scored.sort(key=lambda x: -x[0])
    return scored[:limit]


def registration() -> None:
    top = rank_apps(REG_PAT, 80)
    out = ["# Регистрация, лицензия, активация", "",
           "Файлы, наиболее насыщенные словами о регистрации/лицензии:", ""]
    for s, f in top:
        out.append(f"- **{s}** совпадений — `{short(f)}`")
    out += ["", "## Что именно проверяется", ""]
    for s, f in top[:12]:
        out += [f"### `{short(f)}`", "", "```"]
        out += sniff(f, REG_PAT, 30)
        out += ["```", ""]

    # частые константы: ключи, статусы, коды ошибок — то, что можно подменить
    constants: Counter[str] = Counter()
    for _, f in top[:25]:
        try:
            text = f.read_text(errors="ignore")
        except OSError:
            continue
        for lit in re.findall(r'"([^"\n]{3,60})"', text):
            if REG_PAT.search(lit) or re.fullmatch(r"[A-Z0-9_]{3,40}", lit):
                constants[lit] += 1
    out += ["## Частые строковые константы в коде регистрации", "", "```"]
    for lit, n in constants.most_common(80):
        out.append(f"{n:>4}× {lit}")
    out += ["```", ""]
    (REPORTS / "07-registration.md").write_text("\n".join(out))


def motion() -> None:
    top = rank_apps(MOTION_PAT, 80)
    out = ["# Управление станком: порт, протокол, команды", "",
           "Файлы, наиболее насыщенные логикой движения/связи:", ""]
    for s, f in top:
        out.append(f"- **{s}** совпадений — `{short(f)}`")
    out += ["", "## Фрагменты", ""]
    for s, f in top[:15]:
        out += [f"### `{short(f)}`", "", "```"]
        out += sniff(f, MOTION_PAT, 40)
        out += ["```", ""]
    (REPORTS / "08-motion.md").write_text("\n".join(out))


def strings_topics() -> None:
    """Анализ строковых дампов нативных бинарников."""
    buckets: dict[str, list[tuple[str, list[str]]]] = defaultdict(list)
    patterns = {
        "регистрация": re.compile(
            r"注册|激活|授权|许可|机器码|序列号|试用|验证码|licen[cs]e|activat|regist|serial|trial",
            re.I),
        "протокол станка": re.compile(
            r"\bG-?code\b|\bG0\b|\bG1\b|\bM3\b|\bM5\b|baud|波特|串口|\bCOM\d|stepper|"
            r"step\s*per|\bmm/s\b|pen", re.I),
    }
    for txt in DECOMP.glob("strings-*.txt"):
        try:
            data = txt.read_text(errors="ignore")
        except OSError:
            continue
        path_file = txt.with_suffix(".path")
        src = path_file.read_text().strip() if path_file.exists() else txt.name
        for topic, pattern in patterns.items():
            hits = sorted({m.group(0) for m in pattern.finditer(data)})
            if hits:
                buckets[topic].append((src, hits[:120]))
    for topic, items in buckets.items():
        safe = "reg" if topic == "регистрация" else "motion"
        lines = [f"# Строки в бинарниках: {topic}", ""]
        for src, hits in items[:60]:
            lines += [f"## `{src}`", "", "```"] + hits + ["```", ""]
        (REPORTS / f"09-binstrings-{safe}.md").write_text("\n".join(lines))


def main() -> None:
    summarize()
    registration()
    motion()
    strings_topics()
    print("отчёты готовы:", sorted(p.name for p in REPORTS.glob("*.md")))


if __name__ == "__main__":
    main()
