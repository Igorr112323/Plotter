# Разбор архива 写字机 (xieziji-v1.0)

Полный итог: **[docs/PLOTTER-REVERSE/](docs/PLOTTER-REVERSE/)** — что внутри,
как устроена регистрация, какой протокол у станка, что делать дальше.

## Коротко

* `1.zip` (346 МБ) — матрёшка: внутри `Учебные материалы…zip` → APK (160 МБ),
  PC-инсталлятор (118 МБ) и видео.
* APK декомпилирован целиком: **18 664** java-файла, из них **685** — код самого
  приложения `com.example.xie` (лежит в `decompiled/android/`).
* Станок — **обычный GRBL**: USB-serial 115200 8N1 / BLE, ASCII G-code,
  realtime `? ! ~ 0x18`, настройки `$0…$132`.
* «Регистрация» — **серверная лицензия**: перед каждой страницей запрос
  `api/license/write-permit` к `write.jgxzj.com` с подписью, привязкой к
  устройству и хешем G-code. Локально её вырезать нельзя.
* Управлять плоттером можно **без этого приложения**: нашим
  `HandwritingGenerator` → G-code → COM-порт.

## Отчёты прогонов

| Файл | О чём |
|---|---|
| `Reports/01-inventory.md` | что лежит в архиве |
| `Reports/02-binaries.md` | тип PC-инсталлятора |
| `Reports/03-topic-*.md` | поиск регистрации, станка, сети, крипто |
| `Reports/04-endpoints.md` | сетевые адреса |
| `Reports/06-decompiled.md` | что удалось декомпилировать |
| `Reports/07-registration.md` | классы и строки про лицензию |
| `Reports/08-motion.md` | классы и строки про движение |
| `Reports/10-app-map.*` | карта приложения (APK/PC) |
| `Reports/00-*.log` | логи распаковки и установки инструментов |

## Воспроизведение

`.github/workflows/app-android.yml` (`workflow_dispatch`): качает релиз
`xieziji-v1.0`, декомпилирует APK через jadx, коммитит `decompiled/` и `Reports/`.
Скрипты — `tools/recon/`.
