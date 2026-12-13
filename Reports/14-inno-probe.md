# Установщик: разбор разметки вручную

- файл: `金干书写-1.0.0.5-基础安装包.exe`, 118.5 МБ

## PE-секции

```
.text      raw=0x00000400 size=0x000af400 va=0x00401000
.itext     raw=0x000af800 size=0x00001a00 va=0x004b1000
.data      raw=0x000b1200 size=0x00004000 va=0x004b3000
.bss       raw=0x00000000 size=0x00000000 va=0x004b7000
.idata     raw=0x000b5200 size=0x00001200 va=0x004bf000
.didata    raw=0x000b6400 size=0x00000200 va=0x004c1000
.edata     raw=0x000b6600 size=0x00000200 va=0x004c2000
.tls       raw=0x00000000 size=0x00000000 va=0x004c3000
.rdata     raw=0x000b6800 size=0x00000200 va=0x004c4000
.reloc     raw=0x000b6a00 size=0x00011a00 va=0x004c5000
.rsrc      raw=0x000c8400 size=0x00048200 va=0x004d7000
```

## Где лежит таблица загрузчика

```
magic: offset=740624 (0xb4d10) — generic
magic: offset=122834423 (0x7524df7) — generic
ptr .data+0x28 -> 831 (0x33f) bytes=005d00000000400c000002000000680b00000000000000000000000000400000
ptr .data+0x2c -> 8064 (0x1f80) bytes=756e7402009c1040000400000002084c6f77426f756e64020002000000000000
```

Таблица не разобрана — нужен другой путь.
