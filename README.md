# Plotter

Репозиторий-песочница для сборки и обзора плоттерных/рукописных проектов.

## Содержимое

| Папка | Проект | Лицензия | Статус сборки |
|---|---|---|---|
| [`Scribbler/`](Scribbler/) | [aizenbit/Scribbler](https://github.com/aizenbit/Scribbler) — печатный текст → рукописные листы, C++/Qt 5 | MIT | ⚠️ исходники добавлены; **Windows `.exe` не собран** — в среде сборки нет Qt 5 (см. [`Scribbler/SOURCE.md`](Scribbler/SOURCE.md)) |

Провенанс каждого проекта — в файле `SOURCE.md` внутри его папки
(репозиторий-источник, ветка, коммит, версия, лицензия, требования к сборке).

## Сборка Scribbler под Windows x64

Требуется Qt 5.15.2 MinGW x64. Пошагово, включая `windeployqt` и обязательные
файлы рядом с `.exe` — в [`Scribbler/SOURCE.md`](Scribbler/SOURCE.md).

Готовый официальный бинарник (32-bit, 2018):
`https://github.com/aizenbit/Scribbler/releases/download/1.1.1/Scribbler_v1.1.1_Windows_x86.zip`
