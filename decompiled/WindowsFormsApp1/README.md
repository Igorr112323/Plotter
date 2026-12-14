# WindowsFormsApp1.exe — результат анализа (итерация 5)

Эталон: `WindowsFormsApp1.exe` из `origin/main` (23 051 264 байт, x64 .NET).

## Что получено и что НЕ получено

- **C# декомпиляция НЕ получена.** Доступные инструменты в песочнице (ILSpy, dotnet SDK,
  ilspycmd) недоступны: сеть ограничена GitHub/npm/PyPI, `apt` и mono отсутствуют.
- Получен **IL-дамп** через `tools/il_dump.py` (на `dnfile`): 1818 типов, 771 файл.
  Архив: `il-listing.tar.gz` (распаковать: `tar -xzf il-listing.tar.gz`).
- **Строковые литералы в exe зашифрованы** (`<PrivateImplementationDetails>`, `ldstr` даёт
  нечитаемые байты). Одиночный XOR не подошёл. Поэтому текст команд G-code из IL не извлечён.

## Что видно в IL

- `WindowsFormsApp1.GCode.GCodeGenerator` — генерация G-code; `MachineSettings` — конструктор
  с числовыми полями (значения ниже — из IL, не проверены на железе).
- `WindowsFormsApp1.Communication.SerialCommandGateway` — отправка команд, `WaitForIdleAsync`,
  `Task.Delay` (значения задержек в IL как константы не извлечены).
- `MachineSettings` геттеры: `PenUpZ`, `PenDownZ`, `PenDownStartZ`, `PenDownEndZ`,
  `TravelFeedRate`, `WriteFeedRate`, `ZFeedRate`, `SpeedMode`, `EngravingPower`.
- Числа из конструктора `MachineSettings` (IL): float 210, 297, 20, 8, 5, 3, 4, 5000, 5000, 8000,
  0.4; int 1000, 100, 15, 15, 1. Точное соответствие полей — не сопоставлено.
- Перо в `GenerateWritingReturnToOrigin` поднимается `PenUpZ` с `ZFeedRate`.
- В генераторе **нет** вызовов `Thread.Sleep`/`Task.Delay`.

## Таблица «команда → что делает → задержки»

Точные команды пера из эталона **не извлечены** (строки зашифрованы). Таблица не заполнена,
чтобы не выдавать значения, которых нет в декомпиляции. Для проверки нужен либо C#-декомпилятор
(ILSpy/dnSpy) на Windows, либо расшифровка строк.

## Инструмент

`tools/il_dump.py` — `python il_dump.py <exe> <outdir> [фильтр]`, требует `pip install dnfile`.
