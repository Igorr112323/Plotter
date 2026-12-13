# Разбор архива 写字机 (xieziji-v1.0)

Дата прогона: 2026-12-13T13:41:55Z, коммит 206319693b71

## Отчёты

- [Reports/01-inventory.md](Reports/01-inventory.md) — 26 строк
- [Reports/02-binaries.md](Reports/02-binaries.md) — 7 строк
- [Reports/03-topic-крипто-и-ключи.md](Reports/03-topic-крипто-и-ключи.md) — 22 строк
- [Reports/03-topic-регистрация-и-лицензия.md](Reports/03-topic-регистрация-и-лицензия.md) — 32 строк
- [Reports/03-topic-сеть.md](Reports/03-topic-сеть.md) — 22 строк
- [Reports/03-topic-управление-станком.md](Reports/03-topic-управление-станком.md) — 36 строк
- [Reports/04-endpoints.md](Reports/04-endpoints.md) — 3 строк
- [Reports/06-decompiled.md](Reports/06-decompiled.md) — 194 строк
- [Reports/07-registration.md](Reports/07-registration.md) — 513 строк
- [Reports/08-motion.md](Reports/08-motion.md) — 741 строк
- [Reports/09-binstrings-motion.md](Reports/09-binstrings-motion.md) — 21 строк
- [Reports/09-binstrings-reg.md](Reports/09-binstrings-reg.md) — 12 строк

## Что нашли в архиве

# Инвентаризация распакованного дерева

Файлов: 9, суммарно: 356.7 МБ

| Расширение | Файлов | Размер, МБ |
|---|---:|---:|
| `.mp4` | 3 | 78.5 |
| `.txt` | 2 | 0.0 |
| `.ttf` | 1 | 0.0 |
| `.png` | 1 | 0.0 |
| `.exe` | 1 | 118.5 |
| `.1` | 1 | 159.7 |

## Крупнейшие файлы

```
   167458604  d0/Учебные_материалы_и_программное_обеспечение/写字机教程/app/金干书写-1.0.34-安卓基础包.apk.1
   124208580  d0/Учебные_материалы_и_программное_обеспечение/写字机教程/pc/金干书写-1.0.0.5-基础安装包.exe
    73155829  d0/Учебные_материалы_и_программное_обеспечение/写字机教程/pc/Видео о регистрации.mp4
     6908688  d0/Учебные_материалы_и_программное_обеспечение/写字机教程/pc/Установить русский язык.mp4
     2281539  d0/Учебные_материалы_и_программное_обеспечение/写字机教程/app/Установить русский язык.mp4
       23480  d0/Учебные_материалы_и_программное_обеспечение/写字机教程/pc/Страница регистрации.png
       12536  d0/Учебные_материалы_и_программное_обеспечение/写字机教程/Russian(1).ttf
         317  d0/Учебные_материалы_и_программное_обеспечение/写字机教程/pc/Ссылка для скачивания.txt
         207  d0/Учебные_материалы_и_программное_обеспечение/写字机教程/app/Ссылка для скачивания.txt
```

Логи: Reports/00-tools.log, Reports/00-unpack.log

## Регистрация (кратко)

# Регистрация, лицензия, активация

Файлы, наиболее насыщенные словами о регистрации/лицензии:

- **503** совпадений — `apk-金干书写-1.0.34-安卓基础包.apk.1/sources/com/example/xie/workbench/machine/MotionController.java`
- **465** совпадений — `apk-金干书写-1.0.34-安卓基础包.apk.1/sources/androidx/window/embedding/SafeActivityEmbeddingComponentProvider.java`
- **458** совпадений — `apk-金干书写-1.0.34-安卓基础包.apk.1/sources/com/example/xie/workbench/auth/AuthenticationState.java`
- **451** совпадений — `apk-金干书写-1.0.34-安卓基础包.apk.1/sources/androidx/activity/result/contract/ActivityResultContracts.java`
- **448** совпадений — `apk-金干书写-1.0.34-安卓基础包.apk.1/sources/kotlinx/serialization/SerializersKt__SerializersKt.java`
- **343** совпадений — `apk-金干书写-1.0.34-安卓基础包.apk.1/sources/com/example/xie/workbench/WorkbenchState.java`
- **335** совпадений — `apk-金干书写-1.0.34-安卓基础包.apk.1/resources/assets/localization/android-fr-FR.json`
- **335** совпадений — `apk-res-金干书写-1.0.34-安卓基础包.apk.1/resources/assets/localization/android-fr-FR.json`
- **327** совпадений — `apk-金干书写-1.0.34-安卓基础包.apk.1/resources/assets/localization/fr-FR.json`
- **327** совпадений — `apk-res-金干书写-1.0.34-安卓基础包.apk.1/resources/assets/localization/fr-FR.json`
- **326** совпадений — `apk-金干书写-1.0.34-安卓基础包.apk.1/sources/kotlinx/serialization/SerializersKt__SerializersJvmKt.java`
- **317** совпадений — `apk-金干书写-1.0.34-安卓基础包.apk.1/sources/com/example/xie/workbench/LoginScreenKt.java`
- **314** совпадений — `apk-金干书写-1.0.34-安卓基础包.apk.1/sources/kotlinx/serialization/builtins/BuiltinSerializersKt.java`
- **300** совпадений — `apk-金干书写-1.0.34-安卓基础包.apk.1/sources/com/example/xie/workbench/WorkbenchAppKt.java`
- **293** совпадений — `apk-金干书写-1.0.34-安卓基础包.apk.1/sources/androidx/activity/ComponentActivity.java`
- **293** совпадений — `apk-金干书写-1.0.34-安卓基础包.apk.1/resources/assets/localization/android-en-US.json`
- **293** совпадений — `apk-res-金干书写-1.0.34-安卓基础包.apk.1/resources/assets/localization/android-en-US.json`
- **242** совпадений — `apk-金干书写-1.0.34-安卓基础包.apk.1/resources/assets/localization/android-zh-CN.json`
- **242** совпадений — `apk-res-金干书写-1.0.34-安卓基础包.apk.1/resources/assets/localization/android-zh-CN.json`
- **240** совпадений — `apk-金干书写-1.0.34-安卓基础包.apk.1/sources/androidx/window/embedding/EmbeddingAdapter.java`
- **237** совпадений — `apk-金干书写-1.0.34-安卓基础包.apk.1/sources/kotlinx/serialization/descriptors/SerialDescriptorsKt.java`
- **228** совпадений — `apk-金干书写-1.0.34-安卓基础包.apk.1/sources/androidx/appcompat/widget/ActivityChooserView.java`
- **227** совпадений — `apk-金干书写-1.0.34-安卓基础包.apk.1/sources/com/example/xie/workbench/writing/TextImportActionsKt.java`
- **219** совпадений — `apk-金干书写-1.0.34-安卓基础包.apk.1/sources/com/example/xie/workbench/ComponentsKt.java`
- **217** совпадений — `apk-金干书写-1.0.34-安卓基础包.apk.1/sources/kotlinx/serialization/modules/SerializersModuleBuilder.java`
- **201** совпадений — `apk-金干书写-1.0.34-安卓基础包.apk.1/sources/androidx/compose/material3/SegmentedButtonColors.java`
- **200** совпадений — `apk-金干书写-1.0.34-安卓基础包.apk.1/sources/com/google/android/gms/internal/mlkit_vision_text_common/zzmq.java`
- **200** совпадений — `apk-金干书写-1.0.34-安卓基础包.apk.1/sources/com/google/android/gms/internal/mlkit_common/zzkr.java`
- **199** совпадений — `apk-金干书写-1.0.34-安卓基础包.apk.1/sources/kotlinx/serialization/internal/PlatformKt.java`
- **198** совпадений — `apk-金干书写-1.0.34-安卓基础包.apk.1/sources/com/example/xie/MainActivity.java`
- **194** совпадений — `apk-金干书写-1.0.34-安卓基础包.apk.1/sources/androidx/fragment/app/Fragment.java`
- **190** совпадений — `apk-金干书写-1.0.34-安卓基础包.apk.1/resources/assets/localization/it-IT.json`
- **190** совпадений — `apk-res-金干书写-1.0.34-安卓基础包.apk.1/resources/assets/localization/it-IT.json`
- **189** совпадений — `apk-金干书写-1.0.34-安卓基础包.apk.1/sources/kotlinx/serialization/internal/PluginGeneratedSerialDescriptor.java`
- **189** совпадений — `apk-金干书写-1.0.34-安卓基础包.apk.1/sources/androidx/appcompat/widget/ActivityChooserModel.java`
- **187** совпадений — `apk-金干书写-1.0.34-安卓基础包.apk.1/sources/androidx/fragment/app/FragmentManager.java`
