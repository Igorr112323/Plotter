#!/usr/bin/env bash
# Сборка exe для Windows. Запускается в CI на windows-latest,
# но script полезен и локально.
set -euo pipefail
dotnet --info | head -5
dotnet restore GrblPilot/GrblPilot.csproj
dotnet publish GrblPilot/GrblPilot.csproj \
  -c Release \
  -r win-x64 \
  --self-contained true \
  -p:PublishSingleFile=true \
  -p:IncludeNativeLibrariesForSelfExtract=true \
  -o dist
ls -la dist
