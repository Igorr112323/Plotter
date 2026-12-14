# Тихо ставим Inno-установщик на настоящей Windows и забираем файлы.
# Обходит проблему нестандартного контейнера (Setup Data 7.1.1, revision 2),
# который innoextract не понимает.
#
# Важно: установщик может ждать диалог или висеть, поэтому запускаем без
# ожидания, ждём появления файлов и убиваем процесс по таймауту.

$ErrorActionPreference = 'Continue'
$ProgressPreference = 'SilentlyContinue'

$installer = Get-ChildItem work -Recurse -Filter *.exe |
  Where-Object { $_.Length -gt 5MB } |
  Sort-Object Length -Descending |
  Select-Object -First 1

if (-not $installer) { throw "установщик не найден" }
Write-Host "Установщик: $($installer.FullName) ($([math]::Round($installer.Length/1MB,1)) МБ)"

New-Item -ItemType Directory -Force pc\installed, pc\strings, Reports | Out-Null

$watchDirs = @(
  "$env:ProgramFiles", "${env:ProgramFiles(x86)}",
  "$env:LOCALAPPDATA", "$env:APPDATA", "$env:ProgramData"
) | Where-Object { $_ -and (Test-Path $_) }

$before = @{}
foreach ($d in $watchDirs) {
  Get-ChildItem $d -Directory -ErrorAction SilentlyContinue | ForEach-Object {
    $before[$_.FullName] = $true
  }
}

$log = Join-Path $env:TEMP 'inno-install.log'
$argSets = @(
  @('/VERYSILENT', '/SUPPRESSMSGBOXES', '/NORESTART', '/SP-', '/NOICONS', "/LOG=$log"),
  @('/SILENT', '/SUPPRESSMSGBOXES', '/NORESTART', '/LOG=' + $log),
  @('/SUPPRESSMSGBOXES', '/NORESTART')
)

foreach ($args in $argSets) {
  Write-Host "=== запуск: $($args -join ' ') ==="
  $p = Start-Process -FilePath $installer.FullName -ArgumentList $args -PassThru -ErrorAction SilentlyContinue
  if (-not $p) { Write-Host "не удалось запустить"; continue }

  # ждём до 8 минут, следя за появлением новых каталогов
  $deadline = (Get-Date).AddMinutes(8)
  $found = $false
  while ((Get-Date) -lt $deadline) {
    Start-Sleep -Seconds 20
    if ($p.HasExited) {
      Write-Host "процесс завершился, код: $($p.ExitCode)"
      break
    }
    foreach ($d in $watchDirs) {
      Get-ChildItem $d -Directory -ErrorAction SilentlyContinue | Where-Object {
        -not $before.ContainsKey($_.FullName) -and
        (Get-ChildItem $_.FullName -Recurse -Include *.exe,*.dll -ErrorAction SilentlyContinue | Select-Object -First 1)
      } | ForEach-Object {
        Write-Host "появились файлы: $($_.FullName)"
        $found = $true
      }
    }
    if ($found) { Start-Sleep -Seconds 30; break }
  }

  if (-not $p.HasExited) {
    Write-Host "таймаут — завершаем процесс $($p.Id)"
    try { $p.Kill($true) } catch { Stop-Process -Id $p.Id -Force -ErrorAction SilentlyContinue }
    Start-Sleep -Seconds 10
  }
  if ($found) { break }
}

# всё новое + кандидаты по имени
$newDirs = @()
foreach ($d in $watchDirs) {
  Get-ChildItem $d -Directory -ErrorAction SilentlyContinue | Where-Object { -not $before.ContainsKey($_.FullName) } |
    ForEach-Object { $newDirs += $_.FullName }
}

$hintDirs = @()
foreach ($root in @("$env:ProgramFiles", "${env:ProgramFiles(x86)}", "$env:LOCALAPPDATA", "$env:APPDATA")) {
  if (-not $root -or -not (Test-Path $root)) { continue }
  Get-ChildItem $root -Directory -ErrorAction SilentlyContinue | Where-Object {
    $_.Name -match '书写|写字|jgxz|金干|xie' -or
    (Get-ChildItem $_.FullName -Recurse -Include *.exe -ErrorAction SilentlyContinue | Select-Object -First 1)
  } | ForEach-Object { $hintDirs += $_.FullName }
}

$all = @($newDirs) + @($hintDirs) | Sort-Object -Unique
Write-Host "Кандидатов на копирование: $($all.Count)"

foreach ($d in $all) {
  if (-not $d -or -not (Test-Path $d)) { continue }
  $exe = Get-ChildItem $d -Recurse -Include *.exe -ErrorAction SilentlyContinue | Select-Object -First 1
  if (-not $exe) { continue }
  $safe = ($d -replace '[^A-Za-z0-9_.-]', '_').TrimStart('_')
  if ($safe.Length -gt 60) { $safe = $safe.Substring($safe.Length - 60) }
  $dest = Join-Path 'pc\installed' $safe
  Write-Host "копирую: $d -> $dest"
  robocopy $d $dest /E /NFL /NDL /NJH /NJS /NP /R:1 /W:1 | Out-Null
}

if (Test-Path $log) { Copy-Item $log 'Reports\installer-inno.log' -Force }

$files = Get-ChildItem pc\installed -Recurse -File -ErrorAction SilentlyContinue
$sum = if ($files) { [math]::Round(($files | Measure-Object Length -Sum).Sum / 1MB, 1) } else { 0 }
Write-Host "Скопировано файлов: $($files.Count), объём: $sum МБ"
$files | Sort-Object Length -Descending | Select-Object -First 40 |
  ForEach-Object { Write-Host ("{0,12} {1}" -f $_.Length, $_.Name) }

# строки с главных бинарников: регистрация, COM-порт, протокол
$mainExe = $files | Where-Object { $_.Extension -eq '.exe' -or $_.Extension -eq '.dll' } |
  Sort-Object Length -Descending | Select-Object -First 3
$stringsExe = Get-Command strings.exe -ErrorAction SilentlyContinue
if ($stringsExe) {
  foreach ($e in $mainExe) {
    $outFile = "pc\strings\$($e.BaseName).strings.txt"
    & strings.exe -n 5 -e l $e.FullName 2>$null | Out-File -Encoding UTF8 $outFile
    & strings.exe -n 5 $e.FullName 2>$null | Out-File -Encoding UTF8 -Append $outFile
    Write-Host "строки: $outFile"
  }
} else {
  Write-Host "strings.exe нет — пропускаю"
}
Write-Host "готово"
