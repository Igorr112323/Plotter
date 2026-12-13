# Итог по PC-версии

# PC-установщик: что внутри

- Файл: `金干书写-1.0.0.5-基础安装包.exe`, 118.5 МБ
- `file`: PE32 executable for MS Windows 6.01 (GUI), Intel i386, 11 sections
- md5: `9872977b6082ae5813ffb68a963e875e`

## Упаковщик

- **Inno Setup**: Inno Setup, JR.Inno.Setup
- **Delphi/Borland**: Delphi, Embarcadero

## Импорты PE

```
advapi32.dll
comctl32.dll
kernel32.dll
oleaut32.dll
user32.dll
```

## Inno Setup

```
Done with 1 error and 2 warnings.

Warning: Unexpected setup loader revision: 2
Warning: Setup loader checksum mismatch!
Could not determine setup data version!
If you are sure the setup file is not corrupted, consider 
filing a bug report at https://innoextract.constexpr.org/issues

Warning: Unexpected setup loader revision: 2
Warning: Setup loader checksum mismatch!
Could not determine setup data version!
If you are sure the setup file is not corrupted, consider 
filing a bug report at https://innoextract.constexpr.org/issues
Done with 1 error and 2 warnings.

```

## 7z

```

7-Zip 26.00 (x64) : Copyright (c) 1999-2026 Igor Pavlov : 2026-02-12
 64-bit locale=C.UTF-8 Threads:4 OPEN_MAX:65536, ASM

Scanning the drive for archives:
1 file, 124208580 bytes (119 MiB)

Extracting archive: work/pe/写字机教程/pc/金干书写-1.0.0.5-基础安装包.exe

WARNINGS:
There are data after the end of archive

--
Path = work/pe/写字机教程/pc/金干书写-1.0.0.5-基础安装包.exe
Type = bzip2
WARNINGS:
There are data after the end of archive
Offset = 2107770
Physical Size = 59691
Tail Size = 122041119
Streams = 1
Blocks = 1


Sub items Errors: 1

Archives with Errors: 1

Warnings: 1

Sub items Errors: 1
ERROR: CRC Failed : 金干书写-1.0.0.5-基础安装包

```


### Крупнейшие файлы

```
      114247 金干书写-1.0.0.5-基础安装包
```

## Состав после распаковки

```
     1  .5-基础安装包
```

# PC-декомпиляция

## Инструменты

```
ilspycmd: False
monodis: /usr/bin/monodis
innoextract: /usr/bin/innoextract
binwalk: /usr/bin/binwalk
7z: /usr/bin/7z
strings: /usr/bin/strings
java: /usr/bin/java
```

## .NET сборки

не найдено

## Исходники, скопированные как есть

- файлов: 0, объём: 0.0 МБ

## Electron asar

не найдено

## Строки бинарников

```
```
