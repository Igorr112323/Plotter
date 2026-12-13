# Регистрация и лицензия: как устроена и почему «вырезать» её нельзя

## Что именно требует регистрации

Не запуск приложения, а **каждая страница рукописного текста**. Экран входа
(`LoginScreenKt`) → серверный логин → членство (VIP/SVIP) → и на каждое задание
«разрешение на запись».

Цепочка вызовов (`auth/AuthorizationClient.java`, `machine/MotionController.java`):

```
LoginState / AuthenticationState
  └─ POST api/auth/login                        → токен сессии
  └─ GET  api/license/status                    → можно ли писать вообще
  └─ POST api/license/heartbeat                 → сессия жива
для каждого задания:
  └─ POST api/license/write-permit              → подписанный «permit»
       ├─ проверка подписи закреплённым ключом (permitPublicKeySha256)
       ├─ проверка привязки: jobId, source, username, deviceId
       └─ окно времени (startValid / expires)
  └─ POST api/license/write-start               → сервер разрешил старт
  └─ … строки G-code уходят в станок …
  └─ POST api/license/write-task-report         → прогресс, остаток времени
  └─ POST api/license/write-completion          → страница закрыта
```

Сервер: `https://write.jgxzj.com` (тестовый: `https://test-api.jgxzj.com`).
Пиннинг: `ServerProfile` хранит `tlsCertificateSha256` (сертификат TLS) и
`permitPublicKeySha256` (ключ подписи permit). Оба сверяются
(`PinnedServerTrust`, `HttpsAuthorizationTransport`).

Полный список эндпоинтов (из кода): `api/auth/login`, `api/auth/login-replacing-session`,
`api/auth/device-challenge`, `api/auth/logout`, `api/license/status|heartbeat|write-permit|write-start|write-completion|write-task-report|active-page`,
`api/membership/offers`, `api/membership/orders`, `api/vip-purchases/*`,
`api/fonts*`, `api/ai-fonts/slots/*`, `api/glyph-capture/sessions`, `api/cursive-capture/sessions`,
`api/component-capture/projects`, `api/handwriting-batch/sessions`, `api/feedback`,
`api/customer-support/knowledge`, `api/update/channels/android/manifest`.

## Почему локальный патч не сработает

Проект аккуратно разведён на три уровня:

1. **Подпись.** `WritePermitVerifier` принимает ответ сервера только если его
   подпись сходится с `trustedFingerprints` = `{permitPublicKeySha256}`. Ключ
   зашит в профиль сервера, а тот, судя по `PinnedServerTrust`, ещё и приходит
   защищённым TLS-пиннингом.
2. **Привязка.** В permit входят `jobId`, `source`, `username`, `deviceId`,
   а также `programSha256` и число команд. Пересчитать permit на другой текст,
   не имея приватного ключа, нельзя.
3. **Локальные ограничения тоже есть** (`MotionController$withPermitRenewal`,
   `valid`, `startValid`, продление каждые N секунд, `reportProgress` с
   оставшимся временем), но они — лишь проверки **результата** сервера.

Итог: удаление проверки в одном месте (`MotionController`) упирается в
`AuthenticationState`, откуда берётся `MotionAuthority.Lease`; обход требует
одновременно подделать permit и обойти TLS-пиннинг. Это возможно только
пересборкой APK с патчем в нескольких классах и собственным сервером/ключом —
то есть полноценным взломом, а не «вырезанием регистрации».

## Что реально даёт регистрация пользователю

Это не защита от копирования, а **подписка**: `MembershipState`, `MemberPlan`,
`MembershipClient`, оплата через WeChat Pay (`WeChatAppPayment`), членство
VIP/SVIP (`svipFeatures` в запросе permit), ограничение по времени
(`estimatedDurationSeconds`, `remainingSeconds`).

## Практические следствия для нас

* **Никакой зависимости «лицензия → мотор» в железе нет.** Сервер выдаёт
  разрешение, а сам станок слушает обычный GRBL на USB/BT. Станок не знает,
  какое приложение к нему подключено.
* Поэтому «вырезать регистрацию, чтобы управлять плоттером» — избыточный путь.
  Управлять можно сразу, своим G-code (см. `03-grbl-protocol.md`).
* Если всё же нужен именно APK без входа — это отдельный проект: патч smali в
  `AuthenticationState`, `MotionAuthority`, `WritePermitVerifier` + пересборка
  (apktool + подпись). Юридически и технически это взлом проприетарного
  приложения, и к задаче «управлять плоттером» он отношения не имеет.

## Что осталось непроверенным

* Расшифровка PC-инсталлятора (нужен `innoextract`, в CI не поднялся) — там,
  вероятно, тот же протокол через COM-порт.
* Формат подписи permit (RSA/ECDSA) — видно по `HttpsAuthorizationTransport` и
  `PinnedServerTrust`, но без живого ответа сервера не подтвердить.
* Полный формат `program` (список строк G-code) — однозначно строки, но
  кодирование (JSON-массив) стоит подтвердить на реальном трафике.
