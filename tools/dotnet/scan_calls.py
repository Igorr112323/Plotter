#!/usr/bin/env python3
"""Обратный поиск по вызовам и строкам в .NET-сборке (dnfile + dncil).

Зачем: чтобы утверждения в отчётах можно было перепроверять не «на глаз»,
а одной командой. Скрипт один раз проходит все тела методов и строит две карты:
  * кто вызывает MethodDef/MemberRef  (для поиска «где отправляется ! / 0x18 / …»)
  * кто ссылается на обфусцированный литерал (литерал в IL — это вызов геттера)

Примеры:
  python3 tools/dotnet/scan_calls.py WindowsFormsApp1.exe --strings /tmp/wf/strings.json \
      --literal 'G91'
  python3 tools/dotnet/scan_calls.py ... --calls 'aq::Cvoid'
  python3 tools/dotnet/scan_calls.py ... --calls 'SerialCommandGateway::' --limit 40
"""
from __future__ import annotations

import argparse
import json
import re
import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).parent))
from dump_il import Assembly  # noqa: E402

CALL_OPS = ("call", "callvirt", "ldftn", "newobj", "jmp")


def build_maps(asm: Assembly, strings: dict[str, str]):
    """callers[callee] = {(caller_type, caller_method)}; literal_owners[text] = {...}"""
    callers: dict[str, set[tuple[str, str]]] = {}
    literal_owners: dict[str, set[tuple[str, str]]] = {}
    token_cache: dict[int, str] = {}

    for rid in list(asm.method_by_rid):
        body = asm.disassemble(rid)
        if body is None or isinstance(body, str):
            continue
        type_rid = asm.type_of_method.get(rid)
        caller_type = asm.short_type_name(type_rid) if type_rid else "?"
        caller_name = str(asm.method_by_rid[rid].Name)

        try:
            instructions = list(body.instructions)
        except Exception:  # noqa: BLE001
            continue

        for ins in instructions:
            op = ins.opcode.name
            if not any(op.startswith(c) for c in CALL_OPS):
                continue
            token = getattr(ins.operand, "value", None)
            if not isinstance(token, int):
                continue

            table = token >> 24

            # Литерал в этой сборке — не ldstr, а вызов метода-геттера:
            # проверяем ДО кэша, иначе второй и последующие вызовы того же
            # литерала терялись бы.
            if table == 0x06:
                text = strings.get(str(token & 0xFFFFFF))
                if text is not None:
                    literal_owners.setdefault(text, set()).add((caller_type, caller_name))
                    continue

            callee = token_cache.get(token)
            if callee is None:
                callee = asm.resolve_token(token)
                token_cache[token] = callee

            callers.setdefault(callee, set()).add((caller_type, caller_name))

    return callers, literal_owners


def main(argv: list[str] | None = None) -> int:
    ap = argparse.ArgumentParser()
    ap.add_argument("assembly")
    ap.add_argument("--strings", default=None, help="strings.json от strings_hidden.py")
    ap.add_argument("--literal", default=None, help="точный текст литерала")
    ap.add_argument("--literal-re", default=None, help="regex по тексту литерала")
    ap.add_argument("--calls", default=None, help="regex по «Тип::Метод» вызываемого")
    ap.add_argument("--limit", type=int, default=30)
    args = ap.parse_args(argv)

    strings = {}
    if args.strings:
        strings = json.loads(Path(args.strings).read_text(encoding="utf-8"))

    asm = Assembly(args.assembly, strings=strings)
    callers, literal_owners = build_maps(asm, strings)

    if args.literal or args.literal_re:
        pattern = re.compile(args.literal_re) if args.literal_re else None
        shown = 0
        for text, owners in sorted(literal_owners.items(), key=lambda kv: kv[0]):
            hit = (text == args.literal) if pattern is None else bool(pattern.search(text))
            if not hit:
                continue
            print(f"литерал {text!r}:")
            for owner in sorted(owners):
                print(f"    {owner[0]}::{owner[1]}")
                shown += 1
            print()
            if shown >= args.limit:
                break

    if args.calls:
        pattern = re.compile(args.calls)
        shown = 0
        for callee, owners in sorted(callers.items()):
            if not pattern.search(callee):
                continue
            print(f"{callee}:")
            for owner in sorted(owners):
                print(f"    {owner[0]}::{owner[1]}")
                shown += 1
            print()
            if shown >= args.limit:
                break

    return 0


if __name__ == "__main__":
    raise SystemExit(main())
