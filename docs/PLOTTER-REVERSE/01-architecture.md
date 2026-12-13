# Архитектура приложения

Пакет `com.example.xie`, Compose UI, Kotlin. Названия классов восстановлены jadx
по метаданным Kotlin, поэтому читаются почти как исходники.

## Слои

```
MainActivity (Compose)
└── WorkbenchApp → экраны: Login, Main, Editor, Machine, SpeedSettings, Account…
    └── WorkbenchState           — единое состояние: текст, шрифт, страницы, задачи
        ├── writing/             — каллиграфия: превращает текст в штрихи (векторы)
        ├── fonts/               — шрифты, глифы, «свои» шрифты из фото (OCR, OpenCV, MLKit)
        ├── machine/             — станок: транспорт, GRBL, планы движения, безопасность
        └── auth/                — сервер: вход, членство (VIP/SVIP), лицензия на запись
```

## Станок (`workbench/machine/`)

| Класс | Роль |
|---|---|
| `AndroidUsbBackend`, `AndroidBluetoothBackend` | транспорт: USB-serial / BLE-serial |
| `DeviceTransport`, `SerialBytes` | абстракция канала |
| `GrblReadGateway` (12 500 строк) | весь GRBL-протокол: `?`, `$$`, `$G`, `$#`, `!`, `~`, `Ctrl-X`, парсинг статуса, пауза/продолжение, восстановление после сбоя |
| `GrblMotionModal`, `GrblStatus`, `ControllerDialect` | модальные состояния GRBL и парсинг `status` |
| `MotionPlan` | компилятор штрихов в G-code: `G90`, `G0/G1 X.. Y.. Z.. F..`, `M5 S0` |
| `MachineSafety` | рабочая область, высоты пера, скорости, инверсии осей |
| `MotionController` | оркестратор: проверка лицензии → подготовка → построчная отправка с подтверждениями |
| `MotionAuthority`, `WritePermitVerifier` | «право писать»: лицензия + подпись сервера |
| `BoardParameter` | параметры прошивки GRBL `$0…$N` с человеческими названиями |

## Что важно для нас

* Прошивка станка — **стандартный GRBL** (`ControllerDialect.GRBL`), есть
  второй диалект `BTWRITER` (упрощённый Bluetooth-писатель без realtime-команд).
* Обмен — ASCII G-code + realtime-байты, **без криптографии**.
* USB: `usbserial` (prober по VID/PID), параметры порта **115200 8N1**.
* Bluetooth: BLE-сервис с записью/чтением характеристик (`BluetoothConnectionService`).

## Где живёт «каллиграфия»

`writing/` строит контуры букв из шрифта и раскладывает их в «штрихи»;
`MotionPlan` добавляет к ним подъёмы/опускания пера по Z и подачи (F).
Это ровно та же задача, которую решает наш `HandwritingGenerator` — только у
нас она уже открыта на C#.
