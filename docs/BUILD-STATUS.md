# Статус сборки Scribbler под Windows x64

## Коротко

| Вопрос | Ответ |
|---|---|
| Исходники в репозитории? | ✅ ветка `scribbler`, папка `Scribbler/`, 35 файлов, **побайтово равны** апстриму |
| Windows `.exe` собран? | ❌ **Нет.** В среде нет Qt 5 — подробности ниже |
| Есть готовый официальный `.exe`? | ✅ да, но 32-bit и 2018 г. (ссылка ниже) |
| Как получить `.exe`, собранный из этих исходников? | workflow `.github/workflows/build-scribbler.yml` — Actions → Run workflow |

## Почему здесь нельзя собрать

Scribbler — C++11 + Qt 5 (`QT += core gui svg printsupport xml`), собирается
через `qmake`. Среда Arena — Linux-контейнер. Проверено по каждому пути:

| Путь | Результат проверки |
|---|---|
| Qt в образе | `qmake`, `moc`, `uic`, `rcc`, `lrelease` — **отсутствуют** |
| Qt через apt | `apt-get download qtbase5-dev` → `Unable to locate package`; apt заблокирован (`Permission denied` на `/var/lib/apt/lists`) |
| Qt из pip (`PyQt5` 5.15.11, `PySide6`) | колесо скачалось, но содержит **только runtime** (`.so`): заголовков `0`, `qmake`/`moc`/`rcc` нет → C++ не собрать |
| download.qt.io и зеркала | `000` (недоступны) |
| mingw-w64, cmake, ninja | отсутствуют → кросс-сборка под Windows невозможна |
| Wine (запустить ISCC/сборщик) | отсутствует |
| GitHub Actions (собрать удалённо) | API → `403 Resource not accessible by integration` |
| Скачать **готовый** официальный zip внутрь | `release-assets.githubusercontent.com` → TLS-обрыв |

Следствие: собрать `.exe` **и** приложить файл к ответу невозможно — это
ограничение среды, а не проекта.

## Вариант 1. Готовый официальный бинарник (сразу, без сборки)

```
https://github.com/aizenbit/Scribbler/releases/download/1.1.1/Scribbler_v1.1.1_Windows_x86.zip
```

| | |
|---|---|
| Версия | 1.1.1 (совпадает с исходниками в репозитории) |
| Размер | 10 124 209 байт |
| Архитектура | **Windows x86 (32-bit)** — на x64 работает |
| Дата | 2018-09-23 |
| SHA-256 | нет (GitHub не хранит для старых файлов) |
| Тип | ZIP с готовой папкой, **не установщик** |

Страница релиза: https://github.com/aizenbit/Scribbler/releases/tag/1.1.1

## Вариант 2. Собрать из этих исходников через Actions (~5 минут)

1. Открыть https://github.com/Igorr112323/Plotter/actions
2. Слева **Build Scribbler (Windows x64)** → справа **Run workflow** →
   ветка **`scribbler`** или `main` (workflow уже в обеих) → **Run workflow**
3. Дождаться зелёной галочки (~5 мин)
4. Внизу страницы запуска — артефакт **`Scribbler-1.1.1-windows-x64`**
   (внутри `Scribbler-1.1.1-windows-x64.zip`)

Workflow делает: Qt 5.15.2 MinGW x64 → `qmake` → `mingw32-make` →
`windeployqt` (кладет `Qt5*.dll` + `platforms\qwindows.dll`) →
`hyphenationRules.ini` → `lrelease` для русского интерфейса → проверка
наличия exe/`qwindows.dll`/ini → ZIP → артефакт.

> ⚠️ Артефакты Actions в **публичном** репозитории доступны любому
> авторизованному пользователю GitHub. Если это нежелательно — сделайте
> репозиторий приватным (Settings → General → Danger Zone → Change visibility).

## Вариант 3. Локальная сборка на Windows

```powershell
# Qt 5.15.2: компоненты "Qt 5.15.2 -> MinGW 8.1 64-bit"
git clone https://github.com/Igorr112323/Plotter.git
cd Plotter\Scribbler
qmake Scribbler.pro ; mingw32-make -j4

# обязательные файлы рядом с exe
cd release
windeployqt --release Scribbler.exe
copy ..\hyphenationRules.ini .
mkdir translations
lrelease ..\Scribbler-ru_RU.ts -qm translations\Scribbler-ru_RU.qm
```

**Нельзя распространять один `Scribbler.exe`** — нужны Qt-DLL и папка
`platforms\qwindows.dll`, иначе программа падает с
«no Qt platform plugin could be initialized». Распространяется вся папка.

## Что НЕ подтверждено

- `.exe` **не собран**, программа **не запускалась** — Qt нет.
- Проверка синтаксиса workflow выполнена (YAML валиден, 9 шагов), но
  **сам workflow ни разу не запускался** — Actions API недоступен.
- Совместимость с Qt 5.15.2 MinGW 8.1 подтверждена только анализом кода
  (используется Qt 5 API, не Qt 6), фактической компиляцией — нет.
