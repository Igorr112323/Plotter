# Тихо ставим Inno-установщик на настоящей Windows и забираем файлы.
# Обходит проблему нестандартного контейнера (Setup Data 7.1.1, revision 2),
# который innoextract не понимает.

$ErrorActionPreference = 'Stop'
$ProgressPreference = 'SilentlyContinue'

$installer = Get-ChildItem work -Recurse -Filter *.exe |
  Where-Object { $_.Length -gt 5MB } |
  Sort-Object Length -Descending |
  Select-Object -First 1

if (-not $installer) { throw "установщик не найден" }
Write-Host "Установщик: $($installer.FullName) ($([math]::Round($installer.Length/1MB,1)) МБ)"

New-Item -ItemType Directory -Force pc\installed | Out-Null
New-Item -ItemType Directory -Force Reports | Out-Null

# снимок «до»: что уже есть в Program Files и в профиле
$watchDirs = @(
  "$env:ProgramFiles", "${env:ProgramFiles(x86)}",
  "$env:LOCALAPPDATA", "$env:APPDATA", "$env:USERPROFILE\Desktop"
) | Where-Object { $_ -and (Test-Path $_) }

$before = @{}
foreach ($d in $watchDirs) {
  Get-ChildItem $d -Directory -ErrorAction SilentlyContinue | ForEach-Object {
    $before[$_.FullName] = $_.CreationTime
  }
}

$log = Join-Path $env:TEMP 'inno-install.log'
$args = @('/VERYSILENT', '/SUPPRESSMSGBOXES', '/NORESTART', '/SP-', '/NOICONS', "/LOG=$log")

Write-Host "Запуск: $($installer.FullName) $($args -join ' ')"
$proc = Start-Process -FilePath $installer.FullName -ArgumentList $args -PassThru -Wait -ErrorAction SilentlyContinue
if ($proc) { Write-Host "Код возврата: $($proc.ExitCode)" }

# иногда тихая установка сразу не проходит — пробуем ещё раз без /VERYSILENT
if (-not $proc -or $proc.ExitCode -ne 0) {
  Write-Host "Повтор без /VERYSILENT"
  $proc = Start-Process -FilePath $installer.FullName -ArgumentList @('/SUPPRESSMSGBOXES','/NORESTART','/SP-') -PassThru -Wait -ErrorAction SilentlyContinue
  if ($proc) { Write-Host "Код возврата: $($proc.ExitCode)" }
}

Start-Sleep -Seconds 10

# всё новое, что появилось после установки
$newDirs = @()
foreach ($d in $watchDirs) {
  Get-ChildItem $d -Directory -ErrorAction SilentlyContinue | ForEach-Object {
    if (-not $before.ContainsKey($_.FullName)) {
      $newDirs += $_.FullName
      Write-Host "НОВЫЙ КАТАЛОГ: $($_.FullName)"
    }
  }
}

# плюс всё, что похоже на приложение, по имени из установщика
$hintDirs = Get-ChildItem "$env:ProgramFiles", "${env:ProgramFiles(x86)}", "$env:LOCALAPPDATA" -Directory -ErrorAction SilentlyContinue |
  Where-Object { $_.Name -match '书写|写字|jgxz|xie|金干' }

$all = @($newDirs) + @($hintDirs.FullName) | Sort-Object -Unique

foreach ($d in $all) {
  if (-not $d -or -not (Test-Path $d)) { continue }
  $exe = Get-ChildItem $d -Recurse -Include *.exe -ErrorAction SilentlyContinue | Select-Object -First 1
  if (-not $exe) { continue }
  $safe = ($d -replace '[^A-Za-z0-9_.-]', '_').TrimStart('_')
  $dest = Join-Path 'pc\installed' $safe
  Write-Host "Копирую: $d -> $dest"
  robocopy $d $dest /E /NFL /NDL /NJH /NJS /NP | Out-Null
}

if (Test-Path $log) { Copy-Item $log 'Reports\installer-inno.log' -Force }

$files = Get-ChildItem pc\installed -Recurse -File -ErrorAction SilentlyContinue
Write-Host "Скопировано файлов: $($files.Count), объём: $([math]::Round(($files | Measure-Object Length -Sum).Sum / 1MB, 1)) МБ"
$files | Sort-Object Length -Descending | Select-Object -First 40 |
  ForEach-Object { Write-Host ("{0,12} {1}" -f $_.Length, $_.Name) }

# заодно снимем строки с главного exe: регистрация/COM/протокол
$mainExe = $files | Where-Object { $_.Extension -eq '.exe' } | Sort-Object Length -Descending | Select-Object -First 3
New-Item -ItemType Directory -Force pc\strings | Out-Null
foreach ($e in $mainExe) {
  $outFile = "pc\strings\$($e.BaseName).strings.txt"
  & strings.exe -n 5 -e l $e.FullName 2>$null | Out-File -Encoding UTF8 $outFile
  & strings.exe -n 5 $e.FullName 2>$null | Out-File -Encoding UTF8 -Append $outFile
  Write-Host "строки: $outFile ($((Get-Item $outFile).Length) байт)"
}
Write-Host "готово"
