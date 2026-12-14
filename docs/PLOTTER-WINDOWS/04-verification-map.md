# Карта сверки: утверждение → место в IL

Всё, что заявлено в документах и реконструкциях, с адресом, по которому это можно
проверить **до переноса**. RID — номер строки таблицы MethodDef; найти тело:

```bash
python3 - <<'EOF'
import sys; sys.path.insert(0,'tools/dotnet')
from dump_il import Assembly
a = Assembly('WindowsFormsApp1.exe', strings='/tmp/wf/strings.json')
print(a.format_body(5643))   # ← подставить нужный RID
EOF
```

Либо грепом по уже готовым дампам в `il/`.

## Транспорт и протокол

| Утверждение | Где смотреть |
|---|---|
| 115200 8N1, `NewLine="\n"`, таймауты 1000, семафор 2000 мс | `a.aq::.ctor` (5717), `a.aq::Avoid(string)` = Open (5723), `a.aq::Bvoid()` = Close (5724) |
| `>> команда`, `Connected to …`, `Disconnected` | там же |
| realtime `'!'` / `'~'` / `'?'` / `0x18` | `a.aq::Cvoid` (5727), `a.aq::cvoid` (5728), `a.aq::evoid` (5742), `a.aq::dvoid` (5738), `a.aq::Evoid` (5739) |
| после Ctrl-X всегда исключение «设备已立即停止…» | `a.aq::Evoid` (5739) |
| классификация «ok / error: / alarm: / баннер Grbl» | `a.aq::bstring` (5744) |
| `$32=0` / `M5 S0`,`$32=1`,`$Laser/FullPower=1000`; откат `$30/$31` | `a.ar::A(bool)` (5800), `get_ScaleFallbackCommands` (5801), `a.ar::A(bool, Func…)` (5802) |
| «主板未接受 …» при ответе ≠ ok | `a.ar::Avoid(string,string)` (5804) |
| регулярки `^G[01]…`, `^\$N=…`, `^M4 S…`, `^G1 F…` | `SerialCommandGateway::.cctor` (5587) |
| лимит 256 символов на команду | `SerialCommandGateway::astring` (5583) |

## Движение и G-code

| Утверждение | Где смотреть |
|---|---|
| заголовок `$X`, `G21`, `G90`; `G92 X0 Y0` / `G91 … G90` | `GCodeGenerator::Generate` (4104–4106), литерал `G92 X0 Y0` = 18441 |
| подъём `G0 Z<PenUpZ> F…`, опускание `G1 Z<PenDownZ> F…` | `GCodeGenerator::Generate`, литералы `G0`/`G1` + `get_PenUpZ`/`get_PenDownZ` |
| лазер `M5 S0` / `M4 S<power>` | там же, литералы `M5 S0`, `M4 S` |
| формат чисел `0.###`, Invariant | литерал 16178 `0.###`, сборка строки `" X"`/`" Y"`/`" Z"`/`" F"` |
| вариация глубины пера `PenDownStartZ…PenDownEndZ` | `GCodeGenerator::Generate`, `get_PenDownVariationEnabled`, `get_PenDownStartZ`, `get_PenDownEndZ` |
| `StrokeDynamicsProfile.Plan` модулирует подачу/Z | `StrokeDynamicsProfile::Plan` (вызов из `GCodeGenerator::Generate`) |
| возврат в ноль с лишним подъёмом 0…3 мм | `GCodeGenerator::Generate`, ветка `returnToOrigin` |
| после возврата перо опускается обратно | `Form1::Ca::MoveNext` (2011), `Form1::CA::MoveNext` (2009) — порядок `PenUpZ → TravelFeedRate → PenUpZ → PenDownZ` |
| `G4 P` есть, но только в «программируемых действиях» | литерал 18999, владелец `ProgrammingCompiler::A` |
| `G92 Z` (объявить Z как «перо поднято») | `a.ao.b::MoveNext` (5643), литерал 36605 |

## Безопасность перед работой

| Утверждение | Где смотреть |
|---|---|
| `$1 ≥ 255` ⇒ отказ; `$32 ≠ 0` ⇒ отказ; параметры **не** меняются | `a.ao.b::MoveNext` (5643), `a.ao::Aint32(List<string>,string)` (5634), тексты 36602, 36603, 36605… |
| «软件未修改参数» — дословно | литерал 36602 |
| отказ при неизвестном `$1` | литерал у `Aint32` («无法确认主板参数 $1…») |
| допустимое состояние только `Idle` | `a.aO::Avoid(string,bool)` (5615) |
| `StopLock`/`RXFault`/`Sleep`/`SleepWake` — свои маркеры | `a.aO` (5615), `a.aO::Abool(string[],string)` (5616) |
| проверка «можно вернуть перо» + смена состояния во время ожидания | `a.ao::Abool(List<string>)` (5633), текст 36604 |

## Сторож зависания

| Утверждение | Где смотреть |
|---|---|
| пороги по **времени** (3 с / 15 с), 6 опросов | `a.aR::Abool(string,double,bool)` (5797) |
| аргумент — `Stopwatch.Elapsed.TotalSeconds` | `a.aq.D::MoveNext` (5779), вызов `a.aR::Abool` |
| на паузе (`oE`) не срабатывает | третий аргумент того же вызова — флаг feed hold |

## Остановка

| Действие | Подтверждение |
|---|---|
| «Пауза»: остановить **отправку** следующих строк, текущая доходит до `ok` | литералы 15906 «发送已暂停，当前指令完成后停止发送后续指令», 15932 «已请求停止，当前指令完成后» |
| при паузе перо поднимается, при продолжении восстанавливается высота | литералы 36377, 36459 |
| «Стоп» = мгновенный `0x18`, после него позиция недостоверна | литералы 33999, 19142 («正在停止…»), `a.aq::Evoid` (5739) |
| feed hold `!` существует как отдельное действие | `a.aq::Cvoid` (5727), флаг `oE` |

## Чего в сборке НЕТ (проверено сканом всех 37 052 тел)

| Утверждение | Как проверено |
|---|---|
| гейта `$13=0` перед калибровкой нет | литерал `$13` = 17249, единственный владелец — `BoardSettingsForm::A` (2894), это подпись «报告英寸» в таблице параметров; никаких сравнений с ним в других методах |
| `$J=` нет | литерал отсутствует в таблице всех 21 432 строк |
| `$G`, `$I` не запрашиваются | литералы отсутствуют |
| `G53`, `G2`, `G3` нет | литералы отсутствуют |

## Как это проверялось технически

```bash
python3 tools/dotnet/strings_hidden.py WindowsFormsApp1.exe -o /tmp/wf   # 21 432 литерала
python3 tools/dotnet/dump_il.py WindowsFormsApp1.exe type '^a\.ao$' -s --il --strings /tmp/wf/strings.json
```

Поиск владельца литерала — скан всех тел на `call MethodDef(<rid геттера>)`:
литерал в IL выглядит не как `ldstr`, а как вызов метода-геттера из
`<PrivateImplementationDetails>` (см. `03-method.md`).
