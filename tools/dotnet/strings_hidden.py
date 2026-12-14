#!/usr/bin/env python3
"""
Восстановление строк, спрятанных обфускатором (Obfuscar-подобная схема).

Как это устроено в WindowsFormsApp1.exe:

* в `<PrivateImplementationDetails>` лежит большой `byte[]` (поле `3`),
  содержимое которого инициализируется из RVA-блока (FieldRva) — это сырые
  UTF-8 байты всех строковых литералов, склеенные подряд;
* каждый литерал заменён на вызов статического метода-геттера без аргументов,
  который выглядит так:

      if (cache[i] == null) cache[i] = Decrypt(i, offset, length);
      return cache[i];

* `Decrypt` (method rid задаётся в DECRYPTOR_RID) делает
  `Encoding.UTF8.GetString(blob, offset, length)` и кладёт результат в кэш.

То есть строки не шифруются, а просто унесены из #US-кучи в отдельный blob.
Скрипт проходит по всем методам, вытаскивает тройки (index, offset, length)
и печатает готовую таблицу `rid -> строка`.

    python3 tools/dotnet/strings_hidden.py WindowsFormsApp1.exe out_dir
"""

from __future__ import annotations

import json
import os
import sys

sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))

from dump_il import Assembly  # noqa: E402

DECRYPTOR_RID = 15619  # <PrivateImplementationDetails>…::6(int index, int offset, int length)


def field_rva_map(a: Assembly):
    """имя поля -> (rva,) для FieldRva-полей."""
    out = {}
    for row in a.t.FieldRva.rows:
        f = row.Field.row
        out[str(f.Name)] = row.Rva
    return out


XOR_KEY = 170  # из .cctor: data[i] = (byte)(raw[i] ^ i ^ 170)


def locate_blob(a: Assembly) -> bytes:
    """Находим byte[] с литералами: поле `3` (см. docstring) и снимаем XOR."""
    rva = field_rva_map(a).get("3")
    if rva is None:
        raise SystemExit("не найдено поле с литералами")
    # размер берём из ClassLayout типа этого поля: ищем тип с большим ClassSize
    size = max(int(c.ClassSize) for c in a.t.ClassLayout.rows)
    raw = a.pe.get_data(rva, size)
    return bytes(((b ^ i ^ XOR_KEY) & 0xFF) for i, b in enumerate(raw)), size


def const_from_instruction(ins):
    name = ins.opcode.name
    if name.startswith("ldc.i4.s") or name == "ldc.i4":
        return int(ins.operand)
    if name == "ldc.i4.m1":
        return -1
    if name.startswith("ldc.i4."):
        return int(name.split(".")[-1])
    return None


def collect(a: Assembly, blob: bytes) -> dict:
    table = {}
    for rid, row in a.method_by_rid.items():
        if not row.Rva:
            continue
        body = a.disassemble(rid)
        if body is None or isinstance(body, str):
            continue
        consts = []
        use = False
        for ins in body.instructions:
            if ins.opcode.name in ("call", "callvirt") and getattr(ins.operand, "table", None) == 0x06:
                if ins.operand.rid == DECRYPTOR_RID:
                    use = True
                    break
            c = const_from_instruction(ins)
            if c is not None:
                consts.append(c)
        if not use or len(consts) < 3:
            continue
        idx, off, ln = consts[-3], consts[-2], consts[-1]
        raw = blob[off : off + ln]
        try:
            s = raw.decode("utf-8")
        except UnicodeDecodeError:
            s = raw.decode("utf-8", "replace")
        table[rid] = s
    return table


def main():
    if len(sys.argv) < 3:
        raise SystemExit(__doc__)
    path, out_dir = sys.argv[1], sys.argv[2]
    os.makedirs(out_dir, exist_ok=True)
    a = Assembly(path)
    blob, size = locate_blob(a)
    print(f"blob: {size} байт")
    table = collect(a, blob)
    print(f"строк восстановлено: {len(table)}")
    with open(os.path.join(out_dir, "strings.json"), "w", encoding="utf-8") as fh:
        json.dump({str(k): v for k, v in sorted(table.items())}, fh, ensure_ascii=False, indent=0)
    # читаемый список: метод + его владелец
    owners = {}
    for trid, rids in a.methods_by_type.items():
        for mrid in rids:
            owners[mrid] = a.full_type_name(trid)
    with open(os.path.join(out_dir, "strings.txt"), "w", encoding="utf-8") as fh:
        for rid in sorted(table):
            fh.write(f"[{rid}] {owners.get(rid, '?')} = {table[rid]!r}\n")


if __name__ == "__main__":
    main()
