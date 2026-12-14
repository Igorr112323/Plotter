#!/bin/sh
# Пересборка WordPlotter.
#
# Нужен компилятор, умеющий собрать Windows-EXE. Здесь используется zig,
# который ставится одним пакетом Python:
#     pip install --break-system-packages ziglang
set -e
cd "$(dirname "$0")"

ZIG=${ZIG:-python3 -m ziglang}

# Шрифт пересобирается только если задан путь к .jhf
if [ -n "$JHF" ]; then
    python3 tools/gen_font.py "$JHF" font_futural.h
fi

# 1. Главное: оконная версия (WordPlotter.exe)
$ZIG cc -target x86_64-windows-gnu -O2 -Wl,--subsystem,windows -Wall -Wextra \
    -o WordPlotter2.exe gui.c -luser32 -lgdi32 -ladvapi32
echo "готово: WordPlotter2.exe (окно)"

# 2. Консольная версия для проверки G-кода (не обязательна)
$ZIG cc -target x86_64-windows-gnu -O2 -Wall -Wextra \
    -o WordPlotter-cli.exe plotter.c
echo "готово: WordPlotter-cli.exe (консоль, --gcode)"

# 3. Linux-сборка для тестов без плоттера
if command -v cc >/dev/null 2>&1; then
    cc -O2 -Wall -Wextra -o /tmp/wordplotter-linux plotter.c
    echo "проверка: /tmp/wordplotter-linux --gcode \"Hello\""
fi
