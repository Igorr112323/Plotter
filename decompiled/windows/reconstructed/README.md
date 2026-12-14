# Реконструкция кода WindowsFormsApp1.exe

Это **не оригинальные исходники**: имена в сборке обфусцированы (`a.aq`, `A`, `Avoid`…),
поэтому классы переписаны вручную по IL — с осмысленными именами и комментариями,
откуда взято каждое утверждение. Точный IL — в `../il/`, строки — в `../strings.txt.gz`.

Файлы не входят ни в один проект и не предназначены для сборки: это справочный
материал (как `decompiled/android/sources` для APK).

| Файл здесь | Оригинал | Роль |
|---|---|---|
| `GrblTransport.cs` | `a.aq` | SerialPort 115200 8N1: строки + realtime, классификация ответов, аварийный стоп |
| `GrblSettingsWriter.cs` | `a.ar` | запись `$N=…` с проверкой `ok`, режим лазера `$32`, откат `$30/$31` |
| `GrblStatusWatchdog.cs` | `a.aR` | разбор кадра статуса `<State\|MPos:…\|FS:…>` + сторож движения |
| `PreviewGate.cs` | `a.aO` | предохранитель: `Idle`/`Alarm`/`Hold`/`Door`/сон/блокировки |
| `OriginSyncRunner.cs` | `a.ao` | «возврат пера в ноль»: проверки + последовательная отправка |
| `BoundaryPreviewSession.cs` | `a.aQ` + `a.ap` | превью рамки: преобразование осей, накопление достигнутых точек |
| `SerialCommandGateway.cs` | `WindowsFormsApp1.Communication.SerialCommandGateway` | фасад: валидация команд, `$$`, `$X` с повторами, отправка строк задания, превью |
| `GCodeGenerator.cs` | `WindowsFormsApp1.GCode.GCodeGenerator` | что именно уходит на станок: `G0/G1`, перо по Z или `M4/M5` |
| `MachineSettings.cs` | `WindowsFormsApp1.Models.MachineSettings` | конфиг станка: лист, оси, скорости, перо, лазер |
| `Ch340PortFinder.cs` | `WindowsFormsApp1.Communication.Ch340PortFinder` | автопоиск COM-порта CH340 через WMI |

Общая картина и разбор протокола — в `docs/PLOTTER-WINDOWS/README.md`,
[`01-protocol.md`](../../../docs/PLOTTER-WINDOWS/01-protocol.md),
[`02-motion.md`](../../../docs/PLOTTER-WINDOWS/02-motion.md),
[`03-method.md`](../../../docs/PLOTTER-WINDOWS/03-method.md).

## Чего здесь нет

* Форм WinForms (`ControlPanelForm` 44 метода, `CommandForm` 46, `SpeedSettingsForm` 20 …) —
  их IL лежит в `../il/ControlPanelForm.txt`, реконструировать весь UI смысла нет:
  управление станком всё равно идёт через фасад.
* Зашифрованных строк-геттеров (21 432 метода) — вместо них таблица
  `../strings.txt.gz` (`[rid] Owner.Getter = 'литерал'`).
* Async-тел state machine (`a.aq.a…G`, `a.aQ.A…`) — их логика описана по строкам
  лога и вызовам; см. раздел «Что именно восстановлено точно» в `03-method.md`.
