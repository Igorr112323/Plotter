# Сборка Handwrite-plot для Windows x64

Итог проверки возможностей изолированного окружения Arena (Debian 12, x86_64, 19 ГБ свободно).
Всё ниже — **фактически проверено**, а не предположения.

## 1. Версия и лицензия (проверено на клоне тега)

| Параметр | Значение |
|---|---|
| Тег | `v1.0.1` |
| Коммит | `74305a8dc2d9635a8a57f4143301f22ad67bdc57` (2026-12-08) |
| Версия приложения | `1.0.1` (`electron/package.json`, `packaging/installer.iss`) |
| Лицензия | **AGPL-3.0** (`LICENSE`) |
| Тесты | ✅ **36/36 OK** (Python 3.11, `python-docx 1.2.0`, `PyMuPDF 2.1`, `lxml`, `pyphen`) |
| Smoke-тест движка | ✅ `samples/demo.docx` → 2 листа, SVG 362 447 Б, G-code 641 555 Б |

Исходники **не изменялись**.

## 2. Почему собрать установщик здесь невозможно

`build.ps1` (официальная инструкция) состоит из 4 шагов. Проверка каждого:

| Шаг `build.ps1` | Что нужно | Факт в окружении |
|---|---|---|
| 1. Python sidecar | **Windows**-Python 3.12 x64 + `PyInstaller` | ❌ Только Python **3.11 Linux**. `python.org`, `python-build-standalone` (через `uv`) недоступны. PyInstaller **не умеет кросс-компиляцию**: он упаковывает бинарник *текущей* ОС. Контрольный опыт: PyInstaller 6.22.3 здесь не смог собрать даже Linux-бинарник — `ERROR: Python shared library ('libpython3.11.so.1.0') was not found`, а `apt install libpython3.11` запрещён (`Permission denied` на `/var/lib/apt/lists`). |
| 2. Electron shell | `npm install electron@33.4.11` (скачивает `electron-v33.4.11-win32-x64.zip` с GitHub) | ❌ npm-реестр доступен, но postinstall Electron падает: `RequestError: unable to verify the first certificate` (TLS-прокси песочницы), т.к. архив лежит на `objects.githubusercontent.com`. |
| 3. Portable ZIP | `tar.exe` / `Compress-Archive` (PowerShell) | ⚠️ технически возможно, но упаковывать нечего (шаги 1–2 не прошли) |
| 4. Установщик | **Inno Setup** `ISCC.exe` | ❌ Только Windows. `jrsoftware.org` недоступен. Wine отсутствует, `apt` заблокирован → запустить `ISCC.exe` нечем. |

Дополнительно: любой release-ассет GitHub отдаётся через
`objects.githubusercontent.com` / `release-assets.githubusercontent.com`, а этот
хост в песочнице **блокируется на TLS** (проверено и через `browser_download_url`,
и через `api.github.com/repos/.../releases/assets/<id>` с токеном).
То есть скачать даже **готовый** официальный установщик внутрь песочницы нельзя.

Права GitHub-токена: `push`/`admin` в `Igorr112323/Plotter` есть, но
`createRepository` → `403`, Actions API → `403/404`, релизы через API недоступны.
Поэтому и «собрать в Actions и забрать артефакт» я запустить не могу.

**Вывод: 229 МБ установщик в этом окружении не может быть создан и не может быть
скачан.** Это ограничение среды, а не проекта.

## 3. Ближайший рабочий вариант: официальный установщик

Это **тот же коммит `74305a8`, что я протестировал**, собранный мейнтейнером
(`Teker325`) под Windows x64. Данные взяты из GitHub API, не из текста README.

### Установщик (то, что нужно)

```
https://github.com/Teker325/Handwrite-plot/releases/download/v1.0.1/Handwrite-plot-1.0.1-setup.exe
```

| | |
|---|---|
| Размер | **229 191 848 байт** (218,6 МиБ) |
| SHA-256 | `c59d145eadda0b9d8ac053771cbfbd04dd4ab3dfc438f084b16fb0fb06f8b304` |
| Опубликован | 2026-12-06 |
| Подпись кода | отсутствует (при установке SmartScreen может предупредить) |

### Портативная сборка (без установки)

```
https://github.com/Teker325/Handwrite-plot/releases/download/v1.0.1/Handwrite-plot-1.0.1-portable.zip
```

| | |
|---|---|
| Размер | **231 277 605 байт** (220,6 МиБ) |
| SHA-256 | `9a02fe80eb118777d01c84fc6ae852611709eca341838d3c2a7f4ba5d97ce68c` |

### Исходники (ровно тот коммит, что проверен)

```
https://github.com/Teker325/Handwrite-plot/releases/download/v1.0.1/Handwrite-plot-1.0.1-source.zip
```
Размер **2 717 690 байт**, SHA-256 `ee83f29c24113c2f09854e4c87545ffc8bbfb6baf8e739ec617c9d2a4dd78344`.

### Как проверить скачанный файл (PowerShell)

```powershell
Get-FileHash .\Handwrite-plot-1.0.1-setup.exe -Algorithm SHA256
# должно быть: C59D145EADDA0B9D8AC053771CBFBD04DD4AB3DFC438F084B16FB0FB06F8B304
```

## 4. Установка и запуск

**Установщик:** запустить `Handwrite-plot-1.0.1-setup.exe` → ставится в
`%LOCALAPPDATA%\Programs\Handwrite-plot` (права администратора **не** нужны) →
ярлык в меню «Пуск». Данные (документы, шрифты, готовые листы) —
в `resources\Handwrite-server\data` рядом с программой.

**Портативная сборка:** распаковать ZIP в любую папку, запустить
`Handwrite-plot.exe`. Установка не требуется.

Работает на **Windows 11 x64** (заявлено автором) и, как правило, на Windows 10 x64.
Требований к Python/Node на целевой машине **нет** — всё внутри.

## 5. Собрать самому — два способа

### Способ А. GitHub Actions (без своего ПК, ~6 минут)

Файл `handwrite-plot-windows.yml` в этой папке — готовый workflow. Он:

1. берёт **чужой** репозиторий `Teker325/Handwrite-plot` на тег `v1.0.1`;
2. ставит Python 3.12 x64 и Node 20 на `windows-latest`;
3. прогоняет `python -m unittest discover -s tests -v`;
4. ставит Inno Setup через Chocolatey и запускает `build.ps1`;
5. выкладывает `.exe` и `.zip` в Artifacts.

**Порядок действий:**

1. Создайте **приватный** репозиторий (или используйте существующий приватный).
2. Положите файл в `.github/workflows/handwrite-plot-windows.yml`.
3. Вкладка **Actions** → **Build Handwrite-plot (Windows x64)** → **Run workflow**.
4. Через ~6 минут скачайте артефакт `Handwrite-plot-1.0.1-windows-x64`
   (внутри `Handwrite-plot-1.0.1-setup.exe` и `-portable.zip`).

> Артефакты Actions в **публичном** репозитории доступны всем, у кого есть
> аккаунт GitHub. Если нужна приватность — делайте репозиторий приватным.
> Именно поэтому я не стал пушить workflow в ваш публичный `Plotter` без спроса.

### Способ Б. Локально на Windows 11 x64

Предварительно: **Python 3.12 x64** (python.org, галочка «Add to PATH»),
**Node.js 20+**, **Inno Setup 6** (jrsoftware.org).

```powershell
git clone --branch v1.0.1 https://github.com/Teker325/Handwrite-plot.git
cd Handwrite-plot
py -3.12 -m venv .venv
.\.venv\Scripts\Activate.ps1
pip install -r requirements.txt -r requirements-build.txt
npm.cmd --prefix electron install
.\build.ps1
```

Результат:
- `installer\Handwrite-plot-1.0.1-setup.exe` — установщик;
- `Handwrite-plot-1.0.1-portable.zip` — портативная сборка.

Если Inno Setup не найден, `build.ps1` соберёт только портативный ZIP и напишет
`Inno Setup not found; installer skipped` — это ожидаемое поведение.

## 6. Лицензия при распространении

Проект — **AGPL-3.0**. Для личного использования ограничений нет. Если вы
передаёте собранный `.exe` другим людям, нужно вместе с бинарником предоставить
исходники (тот же тег `v1.0.1`) и файл `LICENSE`; изменённые версии — тоже под
AGPL-3.0. `THIRD_PARTY.md` перечисляет зависимости (PyMuPDF — AGPL-3.0 или
коммерческая лицензия Artifex, python-docx — MIT, lxml — BSD-3-Clause,
pyphen — GPL/LGPL/MPL).
