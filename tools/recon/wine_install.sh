#!/usr/bin/env bash
# Ставим Inno-инсталлятор под Wine в тихом режиме и забираем установленные файлы.
# Это обходит необходимость разбирать модифицированный контейнер Inno Setup.
set -uo pipefail

LOG="Reports/16-wine-install.log"
mkdir -p Reports pc
exec > >(tee "$LOG") 2>&1

EXE_PATH_FILE="work/exe-path.txt"
[ -f "$EXE_PATH_FILE" ] || { echo "нет $EXE_PATH_FILE — сначала pc_exe.py"; exit 1; }
EXE=$(cat "$EXE_PATH_FILE")
echo "установщик: $EXE"
[ -f "$EXE" ] || { echo "файл установщика не найден"; exit 1; }

export WINEPREFIX="$PWD/work/wineprefix"
export WINEDEBUG=-all
export WINEDLLOVERRIDES="mscoree,mshtml="

echo "=== установка wine ==="
sudo dpkg --add-architecture i386 >/dev/null 2>&1
sudo apt-get update -qq || true
sudo apt-get install -y -qq wine64 wine32:i386 xvfb cabextract || \
  sudo apt-get install -y -qq wine xvfb || true
which wine wine64 xvfb-run || true
wine --version || true

# локальную копию переименовываем в ASCII-имя: wine плохо ест CJK-пути
mkdir -p work/wine-in
cp -f "$EXE" work/wine-in/setup.exe
chmod +x work/wine-in/setup.exe

mkdir -p "$WINEPREFIX"
echo "=== wineboot ==="
xvfb-run -a wineboot -u 2>&1 | tail -5
sleep 5

run_install() {
  local args="$1"
  echo "=== попытка: setup.exe $args ==="
  xvfb-run -a wine work/wine-in/setup.exe $args 2>&1 | tail -40
  echo "код возврата: $?"
}

# Inno Setup: /VERYSILENT /SUPPRESSMSGBOXES /NORESTART /SP-
run_install "/VERYSILENT /SUPPRESSMSGBOXES /NORESTART /SP- /LOG=C:\\install.log"
sleep 20

find_installed() {
  find "$WINEPREFIX/drive_c" -maxdepth 6 -type d \
    \( -path '*/Program Files*' -o -path '*/users/*/AppData/Local*' -o -path '*/users/*/AppData/Roaming*' \) \
    -newermt '-2 hours' 2>/dev/null | grep -viE 'wine|windows|Common Files|Internet Explorer' | head -40
}

echo "=== где появились файлы ==="
find_installed

# копируем всё, что похоже на приложение
mkdir -p pc/installed
for d in $(find_installed); do
  n=$(find "$d" -maxdepth 2 -type f \( -iname '*.exe' -o -iname '*.dll' -o -iname '*.asar' -o -iname '*.pak' \) | head -1)
  [ -n "$n" ] || continue
  name=$(basename "$d" | tr -c 'A-Za-z0-9_.-' '_')
  echo "копирую: $d -> pc/installed/$name"
  cp -r "$d" "pc/installed/$name" 2>/dev/null || true
done

if [ -f "$WINEPREFIX/drive_c/install.log" ]; then
  cp "$WINEPREFIX/drive_c/install.log" Reports/installer-inno.log
fi

echo "=== что установилось ==="
find pc/installed -type f | head -60
du -sh pc/installed 2>/dev/null || true
