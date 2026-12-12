# Handwrite-plot 1.0.1 — сборка под Windows x64

## Коротко

| Вопрос | Ответ |
|---|---|
| Собран ли установщик здесь? | ❌ **Нет.** Среда Arena — Linux без Wine, PyInstaller не кросс-компилирует. Подробный разбор причин: [`BUILD-WINDOWS.md`](BUILD-WINDOWS.md) |
| Где взять готовый `.exe`? | Официальный релиз, тот же коммит `74305a8`: [`BUILD-WINDOWS.md`, §3](BUILD-WINDOWS.md#3-ближайший-рабочий-вариант-официальный-установщик) |
| Как собрать самому за ~6 минут? | [`handwrite-plot-windows.yml`](handwrite-plot-windows.yml) → положить в `.github/workflows/` приватного репозитория → Actions → Run workflow |
| Что проверено фактически? | Тесты **36/36 OK**, smoke-конвертация DOCX→SVG/G-code, контрольная сборка PyInstaller (не удалась — нет libpython) |

## Файлы в этой папке

| Файл | Что это |
|---|---|
| `BUILD-WINDOWS.md` | Полный отчёт: версия/лицензия, почему сборка невозможна, SHA-256 официальных файлов, инструкции по установке и сборке |
| `handwrite-plot-windows.yml` | Готовый GitHub Actions workflow для сборки `.exe` на `windows-latest` |
| `downloads/hwr-1.0.1-source.zip` | **Исходники ровно тега `v1.0.1`**, пересобранные без вложенной папки. Проверено: `diff` с чистым клоном тега совпадает, тесты 36/36 OK |
| `downloads/SHA256SUMS.txt` | Контрольная сумма архива |

## Официальные артефакты (без изменений, от мейнтейнера)

```
Установщик:  https://github.com/Teker325/Handwrite-plot/releases/download/v1.0.1/Handwrite-plot-1.0.1-setup.exe
Портативный: https://github.com/Teker325/Handwrite-plot/releases/download/v1.0.1/Handwrite-plot-1.0.1-portable.zip
Исходники:   https://github.com/Teker325/Handwrite-plot/releases/download/v1.0.1/Handwrite-plot-1.0.1-source.zip
```

| Файл | Размер, байт | SHA-256 |
|---|---|---|
| `Handwrite-plot-1.0.1-setup.exe` | 229 191 848 | `c59d145eadda0b9d8ac053771cbfbd04dd4ab3dfc438f084b16fb0fb06f8b304` |
| `Handwrite-plot-1.0.1-portable.zip` | 231 277 605 | `9a02fe80eb118777d01c84fc6ae852611709eca341838d3c2a7f4ba5d97ce68c` |
| `Handwrite-plot-1.0.1-source.zip` | 2 717 690 | `ee83f29c24113c2f09854e4c87545ffc8bbfb6baf8e739ec617c9d2a4dd78344` |

## Версия и лицензия

- Тег **`v1.0.1`**, коммит **`74305a8dc2d9635a8a57f4143301f22ad67bdc57`** (2026-12-08)
- Версия приложения **1.0.1** (`electron/package.json`, `packaging/installer.iss`)
- Лицензия **AGPL-3.0** — при передаче сборки другим нужны исходники и `LICENSE`
- Исходники **не изменялись**
