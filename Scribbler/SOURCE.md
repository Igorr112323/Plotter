# Scribbler — источник, версия, лицензия

| Параметр | Значение |
|---|---|
| Оригинал | https://github.com/aizenbit/Scribbler |
| Ветка | `master` |
| Коммит | `07e0209d824d9694c726299a612ee6c6306236d5` |
| Дата коммита | 2018-09-23 12:34:06 +0300 |
| Сообщение | `Credits and version changed; translation file added` |
| Версия приложения | **1.1.1** (`mainwindow.h`, строка 47); в `Scribbler.rc` — `1.1.0.0` |
| Лицензия | **MIT** — см. [`LICENSE`](LICENSE) |
| Автор | aizenbit, © 2016 |
| Файлов / размер | 35 файлов, ~640 КБ |
| Язык / стек | C++11 + Qt 5 (qmake) |

## Что изменено

**Ничего.** Все 35 файлов побайтово совпадают с апстримом (проверено `diff -rq`).
Сохранены `LICENSE`, `README.md`, `Scribbler-ru_RU.ts` (перевод, 137 строк).

Не скопировано: папка `.git/` (история доступна в оригинале).

Проверено отсутствие: секретов, токенов, приватных ключей, персональных данных,
собранных бинарников, папок зависимостей. Поиск по
`password|secret|api_key|token|BEGIN (RSA|OPENSSH|PRIVATE)|C:\Users` — пусто.

## Требования для сборки (из `Scribbler.pro`, `appveyor.yml`, `.travis.yml`)

```
QT += core gui svg printsupport xml
greaterThan(QT_MAJOR_VERSION, 4): QT += widgets
CONFIG += c++11
```

- **Qt 5** — модули `core`, `gui`, `widgets`, `svg`, `printsupport`, `xml`
- `qmake` + компилятор (MSVC или MinGW на Windows)
- **Qt 6 не подходит**: код использует удалённые в Qt 6 API —
  `QTextCodec`, `QTextCodec::setCodecForLocale`, `QSettings::setIniCodec`,
  `QTextStream::setCodec`, `qsrand()/qrand()`, `QWheelEvent::delta()`,
  `Qt::HighQualityAntialiasing`. Без правки кода сборка с Qt 6 не пройдёт.
- Официально проверенные версии: Qt 5.7 MinGW 32-bit (`appveyor.yml`),
  Qt 5.3.2 / 5.7.1 gcc (`travis.yml`).

## Сборка под Windows x64

```powershell
# 1. Установить Qt 5.15.2 (MinGW x64) с qt.io — компонент "MinGW 8.1 64-bit"
#    и сам Qt 5.15.2 → Qt → Qt 5.15.2 → MinGW 8.1 64-bit
git clone https://github.com/aizenbit/Scribbler.git
cd Scribbler

# 2. Собрать из "Qt 5.15.2 (MinGW 8.1 64-bit)" командной строки
qmake Scribbler.pro
mingw32-make -j4
# результат: release\Scribbler.exe
```

**Обязательно положить рядом с `Scribbler.exe`:**

| Файл | Зачем |
|---|---|
| `hyphenationRules.ini` | без него не работает перенос по слогам |
| `translations\Scribbler-ru_RU.qm` | русский интерфейс (`lrelease Scribbler-ru_RU.ts`) |
| Qt-DLL | `windeployqt release\Scribbler.exe` — соберёт `Qt5Core.dll`, `Qt5Gui.dll`, `Qt5Widgets.dll`, `Qt5Svg.dll`, `Qt5PrintSupport.dll`, `Qt5Xml.dll` + `platforms\qwindows.dll`, `imageformats\` |

```powershell
windeployqt --release --no-translations release\Scribbler.exe
copy hyphenationRules.ini release\
mkdir release\translations
lrelease Scribbler-ru_RU.ts -qm release\translations\Scribbler-ru_RU.qm
```

**Распространять нужно всю папку** `release\` (exe + DLL + `platforms\` + ini),
а не один `Scribbler.exe`: без Qt-DLL и `platforms\qwindows.dll` программа
не запустится («This application failed to start because no Qt platform plugin
could be initialized»).

## Готовый официальный бинарник (без сборки)

```
https://github.com/aizenbit/Scribbler/releases/download/1.1.1/Scribbler_v1.1.1_Windows_x86.zip
```
Размер 10 124 209 байт, 32-битная сборка, 2018 г., подписи/хеша нет.
Официальной 64-битной сборки проект **не выпускал**.

## Лицензия при распространении

MIT: можно использовать, копировать, изменять, распространять и продавать при
сохранении уведомления об авторском праве и текста лицензии (`LICENSE`).
Гарантий нет.

Отдельно: иконки — CC BY 3.0 (Flaticon: Picol, Freepik) и GPLv3 (Nuclear Hound).
При распространении сборки нужно сохранить атрибуцию — она встроена в диалог
«Помощь → Лицензии и благодарности» и продублирована в `mainwindow.cpp`.
