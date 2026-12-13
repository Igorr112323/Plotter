#!/usr/bin/env bash
# Сборка innoextract с диагностическим патчем под наш установщик.
#
# Наблюдения: таблица загрузчика найдена, но revision = 2 (в оригинале 1),
# контрольная сумма не сходится, данные не опознаются. Значит формат
# модифицирован. Патч не «взламывает» его, а заставляет innoextract печатать
# всё, что он разобрал, — по этим числам видно, где искать настоящий заголовок.
set -uo pipefail

LOG="Reports/17-innoextract-patched.log"
mkdir -p Reports work
exec > >(tee "$LOG") 2>&1

SRC="work/innoextract-src"
BUILD="$SRC/build"
PREFIX="work/innoextract-patched"

if [ -x "$PREFIX/innoextract" ]; then
  echo "уже собран: $PREFIX/innoextract"
else
  if [ ! -d "$SRC/.git" ]; then
    sudo apt-get install -y -qq cmake g++ make pkg-config liblzma-dev libbz2-dev \
      zlib1g-dev libboost-dev libboost-filesystem-dev libboost-program-options-dev \
      libboost-iostreams-dev libboost-date-time-dev libboost-system-dev || true
    rm -rf "$SRC"
    git clone --depth 1 https://github.com/dscharrer/innoextract.git "$SRC" || exit 1
  fi

  python3 - "$SRC" <<'PATCH'
import re
import sys
from pathlib import Path

src = Path(sys.argv[1])

# --- Boost 1.90: boost_system стал header-only -------------------------------
cm = src / "CMakeLists.txt"
t = cm.read_text()
t = re.sub(r"(find_package\(Boost REQUIRED COMPONENTS\s*\n)((?:\s*[a-z_]+\s*\n)+?)(\s*\))",
           lambda m: m.group(1) + "\n".join(
               l for l in m.group(2).splitlines() if l.strip() != "system") + m.group(3), t)
cm.write_text(t)

# --- offsets.cpp: печатаем всё, что разобрали --------------------------------
off = src / "src/loader/offsets.cpp"
t = off.read_text()

t = t.replace(
    '} else if(revision != 1) {\n\t\t\tlog_warning << "Unexpected setup loader revision: " << revision;',
    '} else if(revision != 1) {\n\t\t\tlog_warning << "DIAG loader revision: " << revision;')

t = t.replace(
    '''	if(is.fail()) {
		is.clear();
		debug("could not read loader header");
		return false;
	}
	
	if(version >= INNO_VERSION(4, 0, 10)) {''',
    '''	if(is.fail()) {
		is.clear();
		debug("could not read loader header");
		return false;
	}
	
	log_warning << "DIAG offsets: exe_offset=" << exe_offset
	            << " exe_size=" << exe_uncompressed_size
	            << " header_offset=" << header_offset
	            << " data_offset=" << data_offset;
	
	if(version >= INNO_VERSION(4, 0, 10)) {''')
off.write_text(t)

# --- version.cpp: показать считанную строку версии ---------------------------
ver = src / "src/setup/version.cpp"
t = ver.read_text()
t = t.replace(
    '''	debug("unknown version: \\"" << version_str << \'"\');
	if(!boost::contains(version_str, "Inno Setup")) {
		throw version_error();
	}''',
    '''	debug("unknown version: \\"" << version_str << \'"\');
	log_warning << "DIAG version string: [" << version_str << "]";
	if(!boost::contains(version_str, "Inno Setup")) {
		log_warning << "DIAG строка версии не содержит 'Inno Setup' — формат нестандартный";
		throw version_error();
	}''')
ver.write_text(t)

print("патчи применены")
PATCH

  grep -c "DIAG" "$SRC/src/loader/offsets.cpp" "$SRC/src/setup/version.cpp" || true

  cmake -S "$SRC" -B "$BUILD" -DCMAKE_BUILD_TYPE=Release \
        -DCMAKE_INSTALL_PREFIX="$PWD/$PREFIX" \
        -DUSE_STATIC_LIBS=OFF -DBUILD_TESTS=OFF \
        -DBoost_NO_BOOST_CMAKE=ON 2>&1 | tail -20
  [ "${PIPESTATUS[0]}" -eq 0 ] || { echo "configure failed"; exit 1; }

  cmake --build "$BUILD" -j"$(nproc)" 2>&1 | tail -15
  [ "${PIPESTATUS[0]}" -eq 0 ] || { echo "build failed"; exit 1; }

  cmake --install "$BUILD" 2>&1 | tail -3
  cp -f "$PREFIX/bin/innoextract" "$PREFIX/innoextract" 2>/dev/null || true
fi

"$PREFIX/innoextract" --version | head -2

# --- прогон диагностики ------------------------------------------------------
EXE=$(cat work/exe-path.txt)
if [ -f "$EXE" ]; then
  mkdir -p work/diag
  cp -f "$EXE" work/diag/setup.exe
  echo "=== innoextract -l с диагностикой ==="
  "$PREFIX/innoextract" -l work/diag/setup.exe 2>&1 | grep -E "DIAG|Warning|error|Error" | head -40
  echo "=== полный вывод ==="
  "$PREFIX/innoextract" -l work/diag/setup.exe 2>&1 | head -60
  echo "=== попытка распаковки ==="
  "$PREFIX/innoextract" -s -d work/diag/out work/diag/setup.exe 2>&1 | tail -25
  find work/diag/out -type f 2>/dev/null | head -40
  du -sh work/diag/out 2>/dev/null || true
fi
echo "готово"
