#!/usr/bin/env bash
# Декомпиляция того, что найдено после распаковки:
#   APK -> dex -> jar -> java (jadx, cfr)
#   .NET -> C# (ilspycmd)
#   Electron/asar, Python/PyInstaller, plain JS
#   Нативные бинарники -> строки для реверса протокола
set -uo pipefail

EXPANDED="${1:-work/expanded}"
OUT="${2:-work/decompiled}"
TOOLS="${HOME}/tools"
mkdir -p "$OUT" "$TOOLS"

log() { echo "== $*" | tee -a "$OUT/decompile.log"; }

# --- jadx: лучший инструмент для APK/DEX -------------------------------------
install_jadx() {
  [ -x "$TOOLS/jadx/bin/jadx" ] && return 0
  local ver
  ver=$(curl -sS --max-time 60 https://api.github.com/repos/skylot/jadx/releases/latest \
        | grep -m1 '"tag_name"' | sed -E 's/.*"v?([0-9.]+)".*/\1/')
  [ -z "$ver" ] && ver=1.5.1
  log "jadx $ver"
  curl -sSL --max-time 600 -o "$TOOLS/jadx.zip" \
    "https://github.com/skylot/jadx/releases/download/v${ver}/jadx-${ver}.zip" || return 1
  unzip -q -o "$TOOLS/jadx.zip" -d "$TOOLS/jadx" && chmod +x "$TOOLS/jadx/bin/jadx"
}

# --- cfr: иногда даёт более читаемый Java, чем jadx --------------------------
install_cfr() {
  [ -f "$TOOLS/cfr.jar" ] && return 0
  curl -sSL --max-time 300 -o "$TOOLS/cfr.jar" \
    https://github.com/leibnitz27/cfr/releases/download/0.152/cfr-0.152.jar
}

install_jadx || log "jadx установить не удалось"

APKS=$(find "$EXPANDED" -type f \( -iname '*.apk' -o -iname '*.apk.*' -o -iname '*.xapk' \) \
        -printf '%s %p\n' | sort -rn | awk '{print $2}')
for apk in $APKS; do
  name=$(basename "$apk")
  log "APK: $apk"
  # .apk.1 — просто переименованный zip; jadx читает по сигнатуре, но дадим понятное имя
  case "$apk" in
    *.apk) src="$apk" ;;
    *) src="$OUT/$name.apk"; cp -f "$apk" "$src" ;;
  esac
  timeout 3000 "$TOOLS/jadx/bin/jadx" -d "$OUT/apk-$name" --deobf --no-res \
      --threads-count 4 "$src" >> "$OUT/decompile.log" 2>&1 \
    || timeout 3000 "$TOOLS/jadx/bin/jadx" -d "$OUT/apk-$name" "$src" >> "$OUT/decompile.log" 2>&1 \
    || log "jadx не осилил $name"
  # ресурсы (strings.xml, AndroidManifest) полезны для понимания UI и прав
  timeout 1800 "$TOOLS/jadx/bin/jadx" -d "$OUT/apk-res-$name" --no-src "$src" \
      >> "$OUT/decompile.log" 2>&1 || true
done

# --- .NET --------------------------------------------------------------------
DOTNET_FILES=$(find "$EXPANDED" -type f \( -iname '*.dll' -o -iname '*.exe' \) \
               -size -80M | head -300 | while read -r f; do
                 file -b "$f" | grep -qi '\.Net assembly' && echo "$f"
               done)
if [ -n "$DOTNET_FILES" ]; then
  dotnet tool install -g ilspycmd >> "$OUT/decompile.log" 2>&1 || true
  export PATH="$PATH:$HOME/.dotnet/tools"
  echo "$DOTNET_FILES" | while read -r f; do
    target="$OUT/dotnet-$(basename "${f%.*}")"
    log ".NET: $f"
    timeout 900 ilspycmd -p -o "$target" "$f" >> "$OUT/decompile.log" 2>&1 || true
  done
fi

# --- Python / PyInstaller ----------------------------------------------------
find "$EXPANDED" -type f -iname '*.exe' -size -400M | while read -r e; do
  strings -n 6 "$e" 2>/dev/null | grep -qi 'pyinstaller\|_MEIPASS' || continue
  log "PyInstaller: $e"
  pip install --quiet --break-system-packages pyinstxtractor-ng >> "$OUT/decompile.log" 2>&1 || true
  ( cd "$OUT" && python3 -m pyinstxtractor_ng "$e" >> "$OUT/decompile.log" 2>&1 ) \
    || ( cd "$OUT" && python3 -m pyinstxtractor "$e" >> "$OUT/decompile.log" 2>&1 ) || true
done

# --- Electron / asar / голый JS ---------------------------------------------
find "$EXPANDED" -name 'app.asar' | while read -r a; do
  log "asar: $a"
  npx --yes @electron/asar extract "$a" "$OUT/asar-$(basename "$(dirname "$a")")" \
    >> "$OUT/decompile.log" 2>&1 || true
done

# --- Нативные бинарники: строки для реверса протокола ------------------------
find "$EXPANDED" -type f \( -iname '*.exe' -o -iname '*.dll' -o -iname '*.so' \) \
     -size -200M | head -60 | while read -r b; do
  key=$(md5sum "$b" | cut -c1-8)
  [ -s "$OUT/strings-$key.txt" ] && continue
  log "strings: $b"
  { strings -n 6 -e l "$b" 2>/dev/null; strings -n 6 "$b" 2>/dev/null; } > "$OUT/strings-$key.txt"
  echo "$b" > "$OUT/strings-$key.path"
done

log "декомпиляция завершена"
du -sh "$OUT" 2>/dev/null
