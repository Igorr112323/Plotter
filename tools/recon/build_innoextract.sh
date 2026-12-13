#!/usr/bin/env bash
# Собираем innoextract 1.10 из исходников: версия из Ubuntu (1.9) не умеет
# модифицированный вариант Inno Setup 5.3.10, которым собран наш установщик.
set -uo pipefail

LOG="Reports/15-innoextract-build.log"
mkdir -p Reports work
exec > >(tee "$LOG") 2>&1

SRC="work/innoextract-src"
BUILD="$SRC/build"
PREFIX="work/innoextract"

if [ -x "$PREFIX/innoextract" ]; then
  echo "уже собран: $("$PREFIX/innoextract" --version | head -2)"
  exit 0
fi

sudo apt-get install -y -qq cmake g++ make libboost-all-dev zlib1g-dev \
  liblzma-dev libbz2-dev libiconv-hook-dev pkg-config || true
cmake --version | head -1
g++ --version | head -1
dpkg -l | grep -c 'libboost'

rm -rf "$SRC"
git clone --depth 1 https://github.com/dscharrer/innoextract.git "$SRC" || exit 1
cat "$SRC/VERSION" | head -1

echo "=== cmake configure ==="
cmake -S "$SRC" -B "$BUILD" -DCMAKE_BUILD_TYPE=Release \
      -DCMAKE_INSTALL_PREFIX="$PWD/$PREFIX" 2>&1 | tail -40
CONF_RC=${PIPESTATUS[0]}
echo "configure rc=$CONF_RC"
if [ "$CONF_RC" -ne 0 ]; then
  echo "--- повтор с отключёнными опциями ---"
  rm -rf "$BUILD"
  cmake -S "$SRC" -B "$BUILD" -DCMAKE_BUILD_TYPE=Release \
        -DUSE_STATIC_LIBS=OFF -DBUILD_TESTS=OFF -DWITH_ICONV=OFF \
        -DCMAKE_INSTALL_PREFIX="$PWD/$PREFIX" 2>&1 | tail -40
  CONF_RC=${PIPESTATUS[0]}
  echo "configure(retry) rc=$CONF_RC"
fi

if [ "$CONF_RC" -ne 0 ]; then
  echo "конфигурация не удалась — innoextract не собран"
  exit 1
fi

echo "=== build ==="
cmake --build "$BUILD" -j"$(nproc)" 2>&1 | tail -30
BUILD_RC=${PIPESTATUS[0]}
echo "build rc=$BUILD_RC"

if [ "$BUILD_RC" -ne 0 ]; then
  echo "сборка не удалась"
  exit 1
fi

cmake --install "$BUILD" 2>&1 | tail -10
"$PREFIX/bin/innoextract" --version | head -3 || true
ls -la "$PREFIX/bin" || true
# кладём ожидаемый путь, который ищет pc_exe.py
mkdir -p "$PREFIX"
if [ -x "$PREFIX/bin/innoextract" ]; then
  cp -f "$PREFIX/bin/innoextract" "$PREFIX/innoextract"
fi
echo "готово"
