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

sudo apt-get install -y -qq cmake g++ make pkg-config \
  liblzma-dev libbz2-dev zlib1g-dev libiconv-hook-dev || true
# Boost 1.90 (Ubuntu 25.10) не отдаёт boost_system, а CMake-конфиг ломается.
# Ставим заголовочный Boost и линкуем статические .a вручную.
sudo apt-get install -y -qq libboost-dev libboost-filesystem-dev \
  libboost-program-options-dev libboost-iostreams-dev \
  libboost-date-time-dev libboost-system-dev || true
sudo apt-get install -y -qq libboost1.83-dev libboost-filesystem1.83-dev \
  libboost-program-options1.83-dev libboost-iostreams1.83-dev \
  libboost-date-time1.83-dev libboost-system1.83-dev || true
cmake --version | head -1
g++ --version | head -1
dpkg -l | grep -c 'libboost'

rm -rf "$SRC"
git clone --depth 1 https://github.com/dscharrer/innoextract.git "$SRC" || exit 1
cat "$SRC/VERSION" | head -1

# Boost >= 1.69 сделал boost_system header-only, но CMake-конфиг требует
# отдельный пакет boost_system, которого в Ubuntu нет. Убираем компонент.
python3 - "$SRC/CMakeLists.txt" <<'PATCH'
import re, sys
f = sys.argv[1]
t = open(f).read()
t2 = re.sub(r"(find_package\(Boost REQUIRED COMPONENTS\s*\n)" +
            r"((?:\s*[a-z_]+\s*\n)+?)(\s*\))",
            lambda m: m.group(1) + "\n".join(
                line for line in m.group(2).splitlines()
                if line.strip() != "system") + m.group(3),
            t)
open(f, "w").write(t2)
print("boost_system убран:", t != t2)
PATCH
grep -A8 "find_package(Boost REQUIRED COMPONENTS" "$SRC/CMakeLists.txt" | head -12

echo "=== cmake configure ==="
BOOST_ROOT_GUESS=$(ls -d /usr/include/boost 2>/dev/null | xargs -r dirname)
cmake -S "$SRC" -B "$BUILD" -DCMAKE_BUILD_TYPE=Release \
      -DCMAKE_INSTALL_PREFIX="$PWD/$PREFIX" \
      -DBoost_NO_BOOST_CMAKE=ON -DBoost_NO_SYSTEM_PATHS=OFF \
      -DUSE_STATIC_LIBS=OFF -DBUILD_TESTS=OFF 2>&1 | tail -40
CONF_RC=${PIPESTATUS[0]}
echo "configure rc=$CONF_RC"
if [ "$CONF_RC" -ne 0 ]; then
  echo "--- повтор с отключёнными опциями ---"
  rm -rf "$BUILD"
  cmake -S "$SRC" -B "$BUILD" -DCMAKE_BUILD_TYPE=Release \
        -DUSE_STATIC_LIBS=OFF -DBUILD_TESTS=OFF -DWITH_ICONV=OFF \
        -DBoost_NO_BOOST_CMAKE=ON \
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
