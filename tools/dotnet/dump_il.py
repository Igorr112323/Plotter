#!/usr/bin/env python3
"""
Мини-дизассемблер .NET-сборок: метаданные (dnfile) + тела методов (dncil).

Зачем: в песочнице нет `dotnet`/`ilspycmd`/`monodis`, а nuget.org закрыт, поэтому
читаем IL напрямую. Скрипт умеет:

* печатать IL с раскрытыми токенами: имена методов/полей/типов;
* разворачивать сигнатуры (типы полей, параметры и возвращаемые типы вызовов);
* подставлять строковые литералы, вытащенные из обфускатора
  (`strings_hidden.py`, файл `strings.json`).

Команды:
    python3 tools/dotnet/dump_il.py WindowsFormsApp1.exe info
    python3 tools/dotnet/dump_il.py WindowsFormsApp1.exe types Serial
    python3 tools/dotnet/dump_il.py WindowsFormsApp1.exe type '^WindowsFormsApp1.Communication.SerialCommandGateway$'
    python3 tools/dotnet/dump_il.py WindowsFormsApp1.exe method 'GCodeGenerator::Generate'
    ... --il --strings /tmp/wf/strings.json
"""

from __future__ import annotations

import argparse
import json
import os
import re
import sys

import dnfile
from dncil.cil.body import CilMethodBody
from dncil.cil.body.reader import CilMethodBodyReaderBase
from dncil.clr.token import StringToken

# --------------------------------------------------------------- сигнатуры

PRIMITIVES = {
    0x01: "void", 0x02: "bool", 0x03: "char", 0x04: "int8", 0x05: "uint8",
    0x06: "int16", 0x07: "uint16", 0x08: "int32", 0x09: "uint32",
    0x0A: "int64", 0x0B: "uint64", 0x0C: "float32", 0x0D: "float64",
    0x0E: "string", 0x16: "TypedReference", 0x18: "IntPtr", 0x19: "UIntPtr",
    0x1C: "object",
}


def strip_blob_len(data: bytes) -> bytes:
    """Убрать префикс длины блоба из #Blob, если dnfile его вернул."""
    if not data:
        return data
    b = data[0]
    if (b & 0x80) == 0:
        if b == len(data) - 1:
            return data[1:]
    elif (b & 0xC0) == 0x80 and len(data) > 1:
        n = ((b & 0x3F) << 8) | data[1]
        if n == len(data) - 2:
            return data[2:]
    return data


class SigParser:
    """Очень упрощённый разбор ECMA-335 сигнатур: нужны только имена типов."""

    def __init__(self, data: bytes, asm: "Assembly"):
        self.d = data
        self.i = 0
        self.asm = asm

    def byte(self) -> int:
        v = self.d[self.i]
        self.i += 1
        return v

    def compressed(self) -> int:
        b = self.byte()
        if (b & 0x80) == 0:
            return b
        if (b & 0xC0) == 0x80:
            return ((b & 0x3F) << 8) | self.byte()
        return ((b & 0x1F) << 24) | (self.byte() << 16) | (self.byte() << 8) | self.byte()

    def type(self) -> str:
        if self.i >= len(self.d):
            return "?"
        e = self.byte()
        if e in PRIMITIVES:
            return PRIMITIVES[e]
        if e == 0x0F:  # PTR
            return self.type() + "*"
        if e == 0x10:  # BYREF
            return "ref " + self.type()
        if e == 0x11:  # VALUETYPE
            return self.asm.type_from_coded(self.compressed())
        if e == 0x12:  # CLASS
            return self.asm.type_from_coded(self.compressed())
        if e == 0x13:  # VAR
            return "T%d" % self.compressed()
        if e == 0x1E:  # MVAR
            return "M%d" % self.compressed()
        if e == 0x1D:  # SZARRAY
            return self.type() + "[]"
        if e == 0x14:  # ARRAY
            t = self.type()
            rank = self.compressed()
            n = self.compressed()
            for _ in range(n):
                self.compressed()
            for _ in range(n):
                self.compressed()
            return f"{t}[{',' * (rank - 1)}]"
        if e == 0x15:  # GENERICINST
            self.byte()  # 0x11 VALUETYPE / 0x12 CLASS
            base = self.asm.type_from_coded(self.compressed())
            n = self.compressed()
            args = [self.type() for _ in range(n)]
            return f"{base}<{', '.join(args)}>"
        if e == 0x1F:  # CMOD_REQD
            self.compressed()
            return self.type()
        if e == 0x20:  # CMOD_OPT
            self.compressed()
            return self.type()
        if e == 0x45:  # PINNED
            return self.type()
        return f"<0x{e:02X}>"

    def field(self) -> str:
        self.byte()  # 0x06
        return self.type()

    def method(self):
        cc = self.byte()
        if cc & 0x10:
            self.compressed()  # generic param count
        n = self.compressed()
        ret = self.type()
        params = []
        for _ in range(n):
            params.append(self.type())
        return ret, params

    def locals(self) -> str:
        self.byte()  # 0x07
        n = self.compressed()
        return ", ".join(self.type() for _ in range(n))


# --------------------------------------------------------------- PE обёртка


class DnfileMethodBodyReader(CilMethodBodyReaderBase):
    def __init__(self, pe: dnfile.dnPE, rva: int):
        self.pe = pe
        self.offset = pe.get_offset_from_rva(rva)

    def read(self, n: int) -> bytes:
        data = self.pe.get_data(self.pe.get_rva_from_offset(self.offset), n)
        self.offset += len(data)
        return data

    def seek(self, offset: int) -> int:
        self.offset = offset
        return self.offset

    def tell(self) -> int:
        return self.offset


class Assembly:
    def __init__(self, path: str, strings: dict | None = None, case_sensitive: bool = False):
        self.pe = dnfile.dnPE(path)
        self.t = self.pe.net.mdtables
        self.typedefs = list(self.t.TypeDef.rows)
        self.methods = list(self.t.MethodDef.rows)
        self.fields = list(self.t.Field.rows)
        self.memberrefs = list(self.t.MemberRef.rows)
        self.typerefs = list(self.t.TypeRef.rows)
        self.methodspecs = list(self.t.MethodSpec.rows)
        self.strings = strings or {}
        self.case_sensitive = case_sensitive
        self._sig_cache = {}

        self.typedef_by_rid = {i + 1: r for i, r in enumerate(self.typedefs)}
        self.method_by_rid = {i + 1: r for i, r in enumerate(self.methods)}
        self.field_by_rid = {i + 1: r for i, r in enumerate(self.fields)}
        self.memberref_by_rid = {i + 1: r for i, r in enumerate(self.memberrefs)}
        self.typeref_by_rid = {i + 1: r for i, r in enumerate(self.typerefs)}
        self.methodspec_by_rid = {i + 1: r for i, r in enumerate(self.methodspecs)}

        self.nested = {}
        for row in self.t.NestedClass.rows:
            self.nested[row.NestedClass.row_index] = row.EnclosingClass.row_index

        # Границы списков берём из сырых значений TypeDef.FieldList/MethodList
        # (dnfile отдаёт их же готовыми списками, но границы надёжнее считать самим).
        self.methods_by_type = {}
        self.fields_by_type = {}
        order = sorted(self.typedef_by_rid)
        for pos, rid in enumerate(order):
            td = self.typedef_by_rid[rid]
            mstart = td.struct.MethodList_Index
            fstart = td.struct.FieldList_Index
            if pos + 1 < len(order):
                nxt = self.typedef_by_rid[order[pos + 1]]
                mend, fend = nxt.struct.MethodList_Index, nxt.struct.FieldList_Index
            else:
                mend, fend = len(self.methods) + 1, len(self.fields) + 1
            self.methods_by_type[rid] = [m for m in range(mstart, max(mstart, mend)) if m in self.method_by_rid]
            self.fields_by_type[rid] = [f for f in range(fstart, max(fstart, fend)) if f in self.field_by_rid]

        self.type_of_method = {}
        for rid, rids in self.methods_by_type.items():
            for m in rids:
                self.type_of_method[m] = rid

    @staticmethod
    def _rid_list(x):
        if x is None:
            return []
        if isinstance(x, list):
            return [getattr(i, "row_index", i) for i in x]
        return [getattr(x, "row_index", x)]

    # -- имена -----------------------------------------------------------
    def full_type_name(self, rid: int) -> str:
        parts = []
        cur, guard = rid, 0
        while cur in self.typedef_by_rid and guard < 32:
            td = self.typedef_by_rid[cur]
            parts.append(str(td.TypeName))
            if cur not in self.nested:
                ns = str(td.TypeNamespace)
                if ns:
                    parts.append(ns)
                break
            cur = self.nested[cur]
            guard += 1
        return ".".join(reversed(parts))

    def type_from_coded(self, coded: int) -> str:
        """TypeDefOrRefEncoded: 2 младших бита — тип таблицы, остальное — rid."""
        tag, rid = coded & 3, coded >> 2
        if tag == 0:
            return self.full_type_name(rid)
        if tag == 1:
            r = self.typeref_by_rid.get(rid)
            if r is None:
                return f"TypeRef[{rid}]"
            ns = str(r.TypeNamespace)
            return (ns + "." if ns else "") + str(r.TypeName)
        return f"TypeSpec[{rid}]"

    def short_type_name(self, rid: int) -> str:
        return str(self.typedef_by_rid[rid].TypeName) if rid in self.typedef_by_rid else "?"

    # -- сигнатуры -------------------------------------------------------
    def _try(self, data: bytes, kind: str):
        data = strip_blob_len(data)
        p = SigParser(data, self)
        try:
            if kind == "field":
                if p.d[:1] != b"\x06":
                    return None
                t = p.field()
                return t if p.i == len(p.d) else None
            cc = p.byte()
            if (cc & 0x0F) not in (0x00, 0x01, 0x02, 0x03, 0x04, 0x05):
                return None
            p.i = 0
            ret, params = p.method()
            return (ret, params) if p.i == len(p.d) else None
        except Exception:  # noqa: BLE001
            return None

    def field_type(self, rid: int) -> str:
        if rid in self._sig_cache:
            return self._sig_cache[rid]
        row = self.field_by_rid.get(rid)
        if row is None:
            return "?"
        t = self._try(row.Signature.__data__ or b"", "field") or "?"
        self._sig_cache[rid] = t
        return t

    def method_params(self, rid: int):
        if rid in self._sig_cache:
            return self._sig_cache[rid]
        row = self.method_by_rid.get(rid)
        if row is None:
            return ("?", [])
        res = self._try(row.Signature.__data__ or b"", "method") or ("?", [])
        self._sig_cache[rid] = res
        return res

    def param_names(self, rid: int):
        row = self.method_by_rid.get(rid)
        if row is None:
            return []
        out = []
        for prid in self._rid_list(row.ParamList):
            try:
                out.append(str(self.t.Param.rows[prid - 1].Name))
            except Exception:  # noqa: BLE001
                out.append("")
        # Param #0 — это возвращаемое значение, его в списке аргументов быть не должно
        if out and self.t.Param.rows[self._rid_list(row.ParamList)[0] - 1].Sequence == 0:
            out = out[1:]
        return out

    def format_method_sig(self, rid: int) -> str:
        ret, params = self.method_params(rid)
        names = self.param_names(rid)
        args = []
        for i, p in enumerate(params):
            nm = names[i] if i < len(names) else f"a{i}"
            args.append(f"{p} {nm}")
        return f"{ret} ({', '.join(args)})"

    # -- токены ----------------------------------------------------------
    def resolve_type_token(self, token: int) -> str:
        table, rid = token >> 24, token & 0xFFFFFF
        if table == 0x01:
            r = self.typeref_by_rid.get(rid)
            if r is None:
                return f"TypeRef[{rid}]"
            ns = str(r.TypeNamespace)
            return (ns + "." if ns else "") + str(r.TypeName)
        if table == 0x02:
            return self.full_type_name(rid)
        if table == 0x1B:
            return f"TypeSpec[{rid}]"
        return f"Type(0x{token:08X})"

    def resolve_token(self, token: int) -> str:
        table, rid = token >> 24, token & 0xFFFFFF
        if table == 0x70:
            try:
                return repr(str(self.pe.net.user_strings.get(rid)))
            except Exception:  # noqa: BLE001
                return f"ldstr[{rid}]"
        if table == 0x06:
            name = self.method_by_rid.get(rid)
            if name is None:
                return f"MethodDef[{rid}]"
            owner_rid = self.type_of_method.get(rid)
            owner = self.short_type_name(owner_rid) if owner_rid else "?"
            if str(rid) in self.strings:  # литерал, спрятанный обфускатором
                return f"ldstr {self.strings[str(rid)]!r}   /* {owner}::{name.Name} */"
            return f"{owner}::{name.Name}{self.format_method_sig(rid)}"
        if table == 0x0A:
            r = self.memberref_by_rid.get(rid)
            if r is None:
                return f"MemberRef[{rid}]"
            return f"{self.memberref_parent(r)}::{r.Name}"
        if table == 0x04:
            r = self.field_by_rid.get(rid)
            if r is None:
                return f"Field[{rid}]"
            return f"{r.Name} : {self.field_type(rid)}"
        if table in (0x01, 0x02, 0x1B):
            return self.resolve_type_token(token)
        if table == 0x2B:
            r = self.methodspec_by_rid.get(rid)
            if r is not None:
                try:
                    inner = r.Method.value if hasattr(r.Method, "value") else None
                except Exception:  # noqa: BLE001
                    inner = None
                if inner:
                    return self.resolve_token(inner) + " (generic)"
            return f"MethodSpec[{rid}]"
        if table == 0x11:
            return f"sig[{rid}]"
        return f"token(0x{token:08X})"

    def memberref_parent(self, row) -> str:
        idx = getattr(row, "Class", None)
        try:
            parent = idx.row
        except Exception:  # noqa: BLE001
            return "?"
        if parent is None:
            return "?"
        tname = type(parent).__name__
        if tname.startswith("TypeRef"):
            ns = str(parent.TypeNamespace)
            return (ns + "." if ns else "") + str(parent.TypeName)
        if tname.startswith("TypeDef"):
            return self.full_type_name(getattr(idx, "row_index", 0))
        if tname.startswith("TypeSpec"):
            return f"TypeSpec[{getattr(idx, 'row_index', 0)}]"
        if tname.startswith("ModuleRef"):
            return f"[module {parent.Name}]"
        return tname

    # -- IL --------------------------------------------------------------
    def disassemble(self, rid: int):
        row = self.method_by_rid[rid]
        if not row.Rva:
            return None
        try:
            return CilMethodBody(DnfileMethodBodyReader(self.pe, row.Rva))
        except Exception as exc:  # noqa: BLE001
            return f"<parse error: {exc}>"

    def format_body(self, rid: int, indent: str = "    ") -> str:
        body = self.disassemble(rid)
        if body is None:
            return f"{indent}<нет тела: abstract / extern>"
        if isinstance(body, str):
            return indent + body
        lines = []
        if body.local_var_sig_tok:
            tok = getattr(body.local_var_sig_tok, "value", body.local_var_sig_tok)
            sig = self.pe.net.mdtables.StandAloneSig.rows[(tok & 0xFFFFFF) - 1]
            try:
                locals_txt = SigParser(sig.Signature.__data__ or b"", self).locals()
            except Exception:  # noqa: BLE001
                locals_txt = "?"
            lines.append(f"{indent}.locals ({locals_txt})")
        for ins in body.instructions:
            op = ins.opcode.name
            operand = ins.operand
            if isinstance(operand, StringToken):
                text = self.resolve_token(0x70000000 | operand.value)
            elif hasattr(operand, "value") and hasattr(operand, "table"):
                text = self.resolve_token(operand.value)
            elif isinstance(operand, list):  # switch
                text = "(" + ", ".join(str(x) for x in operand) + ")"
            else:
                text = "" if operand is None else str(operand)
            lines.append(f"{indent}IL_{ins.offset:06X}: {op:<12} {text}")
        return "\n".join(lines)

    # -- запросы ---------------------------------------------------------
    def find_types(self, pattern: str):
        rx = re.compile(pattern, 0 if self.case_sensitive else re.IGNORECASE)
        return [(rid, self.full_type_name(rid)) for rid in self.typedef_by_rid if rx.search(self.full_type_name(rid))]

    def methods_of(self, rid: int):
        return [(m, self.method_by_rid[m]) for m in self.methods_by_type.get(rid, []) if m in self.method_by_rid]

    def fields_of(self, rid: int):
        return [(f, self.field_by_rid[f]) for f in self.fields_by_type.get(rid, []) if f in self.field_by_rid]

    def find_methods(self, pattern: str):
        if "::" in pattern:
            tpat, mpat = pattern.split("::", 1)
            flags = 0 if self.case_sensitive else re.IGNORECASE
            trx, mrx = re.compile(tpat, flags), re.compile(mpat, flags)
            out = []
            for rid in self.typedef_by_rid:
                if not trx.search(self.full_type_name(rid)):
                    continue
                out.extend((rid, m, row) for m, row in self.methods_of(rid) if mrx.search(str(row.Name)))
            return out
        mrx = re.compile(pattern, 0 if self.case_sensitive else re.IGNORECASE)
        out = []
        for rid in self.typedef_by_rid:
            out.extend((rid, m, row) for m, row in self.methods_of(rid) if mrx.search(str(row.Name)))
        return out


# --------------------------------------------------------------- команды


def cmd_types(a: Assembly, pattern: str, limit: int):
    rows = sorted(a.find_types(pattern), key=lambda x: x[1].lower())
    for rid, name in rows[:limit]:
        print(f"{name}  ({len(a.methods_of(rid))} методов, {len(a.fields_of(rid))} полей)")
    print(f"# всего: {len(rows)}")


def cmd_type(a: Assembly, pattern: str, with_il: bool):
    for rid, name in a.find_types(pattern):
        print(f"=== {name}")
        for f, row in a.fields_of(rid):
            print(f"  field [{f}] {row.Name} : {a.field_type(f)}")
        for m, row in a.methods_of(rid):
            print(f"  [{m}] {row.Name}{a.format_method_sig(m)}")
            if with_il:
                print(a.format_body(m))


def cmd_method(a: Assembly, pattern: str):
    hits = a.find_methods(pattern)
    if not hits:
        print("не найдено")
        return
    for rid, mrid, row in hits:
        print(f"=== {a.full_type_name(rid)}::{row.Name}{a.format_method_sig(mrid)}  [rid {mrid}]")
        print(a.format_body(mrid))
        print()


def main(argv=None):
    ap = argparse.ArgumentParser(description=__doc__, formatter_class=argparse.RawDescriptionHelpFormatter)
    ap.add_argument("assembly")
    ap.add_argument("command", choices=["info", "types", "type", "method"])
    ap.add_argument("pattern", nargs="?", default="")
    ap.add_argument("--il", action="store_true")
    ap.add_argument("--strings", default="", help="strings.json из strings_hidden.py")
    ap.add_argument("--limit", type=int, default=400)
    ap.add_argument("-s", "--case-sensitive", action="store_true")
    args = ap.parse_args(argv)

    strings = {}
    if args.strings and os.path.exists(args.strings):
        strings = json.load(open(args.strings, encoding="utf-8"))

    a = Assembly(args.assembly, strings, case_sensitive=args.case_sensitive)
    if args.command == "info":
        print("Assembly:", [str(r.Name) for r in a.t.Assembly.rows])
        print("Module:", a.t.Module.rows[0].Name)
        print("Refs:", [str(r.Name) for r in a.t.AssemblyRef.rows])
        print("TypeDefs:", len(a.typedefs), "MethodDefs:", len(a.methods), "Fields:", len(a.fields))
        print("EntryPoint token:", hex(a.pe.net.struct.EntryPointTokenOrRva.Value))
    elif args.command == "types":
        cmd_types(a, args.pattern, args.limit)
    elif args.command == "type":
        cmd_type(a, args.pattern, args.il)
    elif args.command == "method":
        cmd_method(a, args.pattern)


if __name__ == "__main__":
    sys.exit(main())
