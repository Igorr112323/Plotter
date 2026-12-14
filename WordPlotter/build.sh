#!/bin/sh
# Пересборка WordPlotter.
#
# Нужен компилятор, умеющий собрать Windows-EXE. Здесь используется zig,
# который ставится одним пакетом Python:
#     pip install --break-system-packages ziglang
#
# Проверочная Linux-сборка (только --gcode) — обычным cc.
set -e
cd "$(dirname "$0")"

ZIG=${ZIG:-python3 -m ziglang}

# 1. Шрифт (нужен только если пересобираем из .jhf)
if [ -n "$JHF" ]; then
    python3 tools/gen_font.py "$JHF" font_futural.h
fi

# 2. Windows-EXE
$ZIG cc -target x86_64-windows-gnu -O2 -Wall -Wextra -o WordPlotter.exe plotter.c
echo "готово: WordPlotter.exe"

# 3. Linux-сборка для проверки G-кода (не обязательна)
if command -v cc >/dev/null 2>&1; then
    cc -O2 -Wall -Wextra -o /tmp/wordplotter-linux plotter.c
    echo "проверка: /tmp/wordplotter-linux --gcode \"Hello\""
fi
