#!/usr/bin/env python3
"""Трассировка одного/нескольких методов: строковые литералы (в защищённой сборке
они подставляются геттерами `call 0x06xxxxxx`) и интересные вызовы в порядке IL.

Примеры:
    python3 tools/dotnet/trace_method.py --rid 2031
    python3 tools/dotnet/trace_method.py --type 'a\\.aq$' --method '^(C|c|d|e)$'
    python3 tools/dotnet/trace_method.py --rid 2009 --calls-only
"""
import argparse
import json
import re

from dump_il import Assembly

INTERESTING = (
    'MachineSettings::get_', 'AppPreferences::get_', 'String::Concat', 'String::Format',
    'String::Join', 'ToString', 'Convert::To', 'Math::', 'SerialCommandGateway::',
    'GCodeGenerator::', 'aq::', 'Regex', 'Pen', 'Jog', 'Move',
)


def main():
    ap = argparse.ArgumentParser()
    ap.add_argument('exe', nargs='?', default='WindowsFormsApp1.exe')
    ap.add_argument('--strings', default='/tmp/wf/strings.json')
    ap.add_argument('--rid', type=int, action='append', default=[])
    ap.add_argument('--type', action='append', default=[])
    ap.add_argument('--method', default=r'.')
    ap.add_argument('--limit', type=int, default=400)
    ap.add_argument('--raw', action='store_true', help='печатать все вызовы, не только интересные')
    args = ap.parse_args()

    strings = json.load(open(args.strings))
    asm = Assembly(args.exe, strings=strings)

    rids = list(args.rid)
    if args.type:
        pats = [re.compile(p) for p in args.type]
        mpat = re.compile(args.method)
        for rid, decl in asm.method_by_rid.items():
            tr = asm.type_of_method.get(rid)
            if not tr:
                continue
            full = asm.full_type_name(tr)
            if any(p.search(full) for p in pats) and mpat.search(str(decl.Name)):
                rids.append(rid)
    if not rids:
        print('ничего не найдено')
        return

    for rid in sorted(set(rids)):
        tr = asm.type_of_method.get(rid)
        tname = asm.full_type_name(tr) if tr else '?'
        decl = asm.method_by_rid[rid]
        print(f"\n=== {tname}::{decl.Name} [rid {rid}] {asm.format_method_sig(rid)}")
        body = asm.disassemble(rid)
        if body is None or isinstance(body, str):
            print('    <нет тела>')
            continue
        shown = 0
        for ins in body.instructions:
            op = ins.opcode.name
            tok = getattr(ins.operand, 'value', None)
            if not isinstance(tok, int):
                continue
            if op.startswith('call') or op == 'ldftn':
                lit = strings.get(str(tok & 0xFFFFFF))
                if lit is not None and (tok >> 24) == 0x06:
                    print(f"    LIT {lit!r}")
                    shown += 1
                    continue
                if (tok >> 24) in (0x06, 0x0A):
                    name = asm.resolve_token(tok)
                    if args.raw or any(k in name for k in INTERESTING):
                        print(f"    .  {name}")
                        shown += 1
            if shown >= args.limit:
                print('    … (обрезано)')
                break


if __name__ == '__main__':
    main()
