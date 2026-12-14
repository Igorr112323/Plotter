"""Дизассемблер IL для WindowsFormsApp1.exe (.NET), без внешних декомпиляторов.

Зачем: в песочнице нет .NET SDK и ILSpy (релизные ассеты github недоступны), поэтому
читаем метаданные и тела методов напрямую: тип → метод → IL с разрешёнными именами
(вызовы, поля, строковые литералы ldstr). Это не C#, а полный IL-листинг.

Запуск: python3 il_dump.py <exe> <outdir> [имя_типа_фильтр]
"""
import struct
import sys
from pathlib import Path

import dnfile

ONE = {
    0x00: ("nop", 0), 0x01: ("break", 0), 0x02: ("ldarg.0", 0), 0x03: ("ldarg.1", 0),
    0x04: ("ldarg.2", 0), 0x05: ("ldarg.3", 0), 0x06: ("ldloc.0", 0), 0x07: ("ldloc.1", 0),
    0x08: ("ldloc.2", 0), 0x09: ("ldloc.3", 0), 0x0A: ("stloc.0", 0), 0x0B: ("stloc.1", 0),
    0x0C: ("stloc.2", 0), 0x0D: ("stloc.3", 0), 0x0E: ("ldarg.s", 1), 0x0F: ("ldarga.s", 1),
    0x10: ("starg.s", 1), 0x11: ("ldloc.s", 1), 0x12: ("ldloca.s", 1), 0x13: ("stloc.s", 1),
    0x14: ("ldnull", 0), 0x15: ("ldc.i4.m1", 0), 0x16: ("ldc.i4.0", 0), 0x17: ("ldc.i4.1", 0),
    0x18: ("ldc.i4.2", 0), 0x19: ("ldc.i4.3", 0), 0x1A: ("ldc.i4.4", 0), 0x1B: ("ldc.i4.5", 0),
    0x1C: ("ldc.i4.6", 0), 0x1D: ("ldc.i4.7", 0), 0x1E: ("ldc.i4.8", 0), 0x1F: ("ldc.i4.s", 1),
    0x20: ("ldc.i4", 4), 0x21: ("ldc.i8", 8), 0x22: ("ldc.r4", 4), 0x23: ("ldc.r8", 8),
    0x25: ("dup", 0), 0x26: ("pop", 0), 0x27: ("jmp", "T"), 0x28: ("call", "T"),
    0x29: ("calli", "T"), 0x2A: ("ret", 0),
    0x2B: ("br.s", "B1"), 0x2C: ("brfalse.s", "B1"), 0x2D: ("brtrue.s", "B1"), 0x2E: ("beq.s", "B1"),
    0x2F: ("bge.s", "B1"), 0x30: ("bgt.s", "B1"), 0x31: ("ble.s", "B1"), 0x32: ("blt.s", "B1"),
    0x33: ("bne.un.s", "B1"), 0x34: ("bge.un.s", "B1"), 0x35: ("bgt.un.s", "B1"),
    0x36: ("ble.un.s", "B1"), 0x37: ("blt.un.s", "B1"),
    0x38: ("br", "B4"), 0x39: ("brfalse", "B4"), 0x3A: ("brtrue", "B4"), 0x3B: ("beq", "B4"),
    0x3C: ("bge", "B4"), 0x3D: ("bgt", "B4"), 0x3E: ("ble", "B4"), 0x3F: ("blt", "B4"),
    0x40: ("bne.un", "B4"), 0x41: ("bge.un", "B4"), 0x42: ("bgt.un", "B4"), 0x43: ("ble.un", "B4"),
    0x44: ("blt.un", "B4"), 0x45: ("switch", "SW"),
    0x46: ("ldind.i1", 0), 0x47: ("ldind.u1", 0), 0x48: ("ldind.i2", 0), 0x49: ("ldind.u2", 0),
    0x4A: ("ldind.i4", 0), 0x4B: ("ldind.u4", 0), 0x4C: ("ldind.i8", 0), 0x4D: ("ldind.i", 0),
    0x4E: ("ldind.r4", 0), 0x4F: ("ldind.r8", 0), 0x50: ("ldind.ref", 0),
    0x51: ("stind.ref", 0), 0x52: ("stind.i1", 0), 0x53: ("stind.i2", 0), 0x54: ("stind.i4", 0),
    0x55: ("stind.i8", 0), 0x56: ("stind.r4", 0), 0x57: ("stind.r8", 0),
    0x58: ("add", 0), 0x59: ("sub", 0), 0x5A: ("mul", 0), 0x5B: ("div", 0), 0x5C: ("div.un", 0),
    0x5D: ("rem", 0), 0x5E: ("rem.un", 0), 0x5F: ("and", 0), 0x60: ("or", 0), 0x61: ("xor", 0),
    0x62: ("shl", 0), 0x63: ("shr", 0), 0x64: ("shr.un", 0), 0x65: ("neg", 0), 0x66: ("not", 0),
    0x67: ("conv.i1", 0), 0x68: ("conv.i2", 0), 0x69: ("conv.i4", 0), 0x6A: ("conv.i8", 0),
    0x6B: ("conv.r4", 0), 0x6C: ("conv.r8", 0), 0x6D: ("conv.u4", 0), 0x6E: ("conv.u8", 0),
    0x6F: ("callvirt", "T"), 0x70: ("cpobj", "T"), 0x71: ("ldobj", "T"), 0x72: ("ldstr", "T"),
    0x73: ("newobj", "T"), 0x74: ("castclass", "T"), 0x75: ("isinst", "T"), 0x76: ("conv.r.un", 0),
    0x79: ("unbox", "T"), 0x7A: ("throw", 0), 0x7B: ("ldfld", "T"), 0x7C: ("ldflda", "T"),
    0x7D: ("stfld", "T"), 0x7E: ("ldsfld", "T"), 0x7F: ("ldsflda", "T"), 0x80: ("stsfld", "T"),
    0x81: ("stobj", "T"), 0x82: ("conv.ovf.i1.un", 0), 0x83: ("conv.ovf.i2.un", 0),
    0x84: ("conv.ovf.i4.un", 0), 0x85: ("conv.ovf.i8.un", 0), 0x86: ("conv.ovf.u1.un", 0),
    0x87: ("conv.ovf.u2.un", 0), 0x88: ("conv.ovf.u4.un", 0), 0x89: ("conv.ovf.u8.un", 0),
    0x8A: ("conv.ovf.i.un", 0), 0x8B: ("conv.ovf.u.un", 0), 0x8C: ("box", "T"),
    0x8D: ("newarr", "T"), 0x8E: ("ldlen", 0), 0x8F: ("ldelema", "T"), 0x90: ("ldelem.i1", 0),
    0x91: ("ldelem.u1", 0), 0x92: ("ldelem.i2", 0), 0x93: ("ldelem.u2", 0), 0x94: ("ldelem.i4", 0),
    0x95: ("ldelem.u4", 0), 0x96: ("ldelem.i8", 0), 0x97: ("ldelem.i", 0), 0x98: ("ldelem.r4", 0),
    0x99: ("ldelem.r8", 0), 0x9A: ("ldelem.ref", 0), 0x9B: ("stelem.i", 0), 0x9C: ("stelem.i1", 0),
    0x9D: ("stelem.i2", 0), 0x9E: ("stelem.i4", 0), 0x9F: ("stelem.i8", 0), 0xA0: ("stelem.r4", 0),
    0xA1: ("stelem.r8", 0), 0xA2: ("stelem.ref", 0), 0xA3: ("ldelem", "T"), 0xA4: ("stelem", "T"),
    0xA5: ("unbox.any", "T"), 0xB3: ("conv.ovf.i1", 0), 0xB4: ("conv.ovf.u1", 0),
    0xB5: ("conv.ovf.i2", 0), 0xB6: ("conv.ovf.u2", 0), 0xB7: ("conv.ovf.i4", 0),
    0xB8: ("conv.ovf.u4", 0), 0xB9: ("conv.ovf.i8", 0), 0xBA: ("conv.ovf.u8", 0),
    0xC2: ("refanyval", "T"), 0xC3: ("ckfinite", 0), 0xC6: ("mkrefany", "T"), 0xD0: ("ldtoken", "T"),
    0xD1: ("conv.u2", 0), 0xD2: ("conv.u1", 0), 0xD3: ("conv.i", 0), 0xD4: ("conv.ovf.i", 0),
    0xD5: ("conv.ovf.u", 0), 0xD6: ("add.ovf", 0), 0xD7: ("add.ovf.un", 0), 0xD8: ("mul.ovf", 0),
    0xD9: ("mul.ovf.un", 0), 0xDA: ("sub.ovf", 0), 0xDB: ("sub.ovf.un", 0), 0xDC: ("endfinally", 0),
    0xDD: ("leave", "B4"), 0xDE: ("leave.s", "B1"), 0xDF: ("stind.i", 0), 0xE0: ("conv.u", 0),
}
TWO = {
    0x00: ("arglist", 0), 0x01: ("ceq", 0), 0x02: ("cgt", 0), 0x03: ("cgt.un", 0), 0x04: ("clt", 0),
    0x05: ("clt.un", 0), 0x06: ("ldftn", "T"), 0x07: ("ldvirtftn", "T"), 0x09: ("ldarg", 2),
    0x0A: ("ldarga", 2), 0x0B: ("starg", 2), 0x0C: ("ldloc", 2), 0x0D: ("ldloca", 2),
    0x0E: ("stloc", 2), 0x0F: ("localloc", 0), 0x11: ("endfilter", 0), 0x12: ("unaligned.", 1),
    0x13: ("volatile.", 0), 0x14: ("tail.", 0), 0x15: ("initobj", "T"), 0x16: ("constrained.", "T"),
    0x17: ("cpblk", 0), 0x18: ("initblk", 0), 0x19: ("no.", 1), 0x1A: ("rethrow", 0),
    0x1C: ("sizeof", "T"), 0x1D: ("refanytype", 0), 0x1E: ("readonly.", 0),
}

def re_ldc():
    import re
    return re.compile(r"ldc\.i4(?:\.s| )?\s*(-?\d+)|ldc\.i4\.(m1|\d)")


TABLE_NAMES = {0x01: "TypeRef", 0x02: "TypeDef", 0x04: "Field", 0x06: "MethodDef",
               0x0A: "MemberRef", 0x70: "#US", 0x2B: "MethodSpec", 0x1B: "TypeSpec"}


class Asm:
    def __init__(self, path):
        self.pe = dnfile.dnPE(path)
        self.md = self.pe.net.mdtables
        self.us = self.pe.net.user_strings
        self.method_owner = {}
        self.string_getters = {}   # индекс MethodDef -> декодированная строка
        self._index_owners()
        self._resolve_strings()

    def _raw_il(self, idx):
        body = self.body_il(self.md.MethodDef.rows[idx])
        return body[0] if body else b""

    def _resolve_strings(self):
        """Строки обфускатора: геттер BIx кэширует результат BuiltinWritingFont.6(cache, off, len),
        а тот декодирует UTF-8 из статического блоба поля (FieldRVA). Восстанавливаем строку статически."""
        decoder = None
        for idx, owner in self.method_owner.items():
            if owner.endswith("BuiltinWritingFont") and self.md.MethodDef.rows[idx].Name == "6":
                decoder = idx
                break
        if decoder is None:
            return
        code = self._raw_il(decoder)
        blob_field = None
        for i in range(len(code) - 4):
            if code[i] == 0x7E:
                tok = struct.unpack_from("<I", code, i + 1)[0]
                if (tok >> 24) == 0x04:
                    blob_field = (tok & 0xFFFFFF) - 1
                    break
        if blob_field is None:
            return
        blob_rva = None
        for fr in self.md.FieldRva.rows:
            if fr.Field.row_index == blob_field:
                blob_rva = fr.Rva
                break
        if blob_rva is None:
            return
        blob_off = self.pe.get_offset_from_rva(blob_rva)
        data = self.pe.__data__
        ldc = re_ldc()
        for idx in range(len(self.md.MethodDef.rows)):
            if idx == decoder:
                continue
            code = self._raw_il(idx)
            if not code or b"\x28" not in code:
                continue
            lines = self.disasm(code)
            for k, line in enumerate(lines):
                if " call WindowsFormsApp1.Services.BuiltinWritingFont::6" in line:
                    vals = []
                    for prev in lines[max(0, k - 6):k]:
                        m = ldc.search(prev)
                        if m:
                            vals.append(int(m.group(1)) if m.group(1) is not None else (-1 if m.group(2) == 'm1' else int(m.group(2))))
                    if len(vals) >= 3:
                        off, length = vals[-2], vals[-1]
                        start = blob_off + off
                        raw = data[start:start + length]
                        text = raw.decode("utf-8", "replace")
                        self.string_getters[idx] = (
                            text.replace("\\", "\\\\").replace('"', '\\"')
                            .replace("\n", "\\n").replace("\r", "\\r"))
                    break

    def _index_owners(self):
        """Владелец метода: TypeDef.MethodList — список (0-based) индексов строк MethodDef."""
        rows = self.md.TypeDef.rows
        n_methods = len(self.md.MethodDef.rows)
        starts = []
        for t in rows:
            ml = t.MethodList
            starts.append(ml[0].row_index if ml else None)
        for i, t in enumerate(rows):
            lo = starts[i]
            if lo is None:
                continue
            hi = next((s for s in starts[i + 1:] if s is not None), n_methods)
            name = f"{t.TypeNamespace}.{t.TypeName}".strip(".")
            for idx in range(lo, hi):
                self.method_owner[idx] = name

    def name_of_token(self, tok):
        table = tok >> 24
        rid = tok & 0xFFFFFF
        try:
            if table == 0x06:
                m = self.md.MethodDef.rows[rid - 1]
                return f"{self.method_owner.get(rid - 1, '?')}::{m.Name}"
            if table == 0x0A:
                r = self.md.MemberRef.rows[rid - 1]
                cls = r.Class.row if hasattr(r.Class, "row") else None
                cname = ""
                if cls is not None:
                    cname = str(getattr(cls, "TypeName", "")) or ""
                    ns = str(getattr(cls, "TypeNamespace", "") or "")
                    if ns:
                        cname = f"{ns}.{cname}"
                return f"{cname}::{r.Name}" if cname else str(r.Name)
            if table == 0x04:
                f = self.md.Field.rows[rid - 1]
                return f"field:{f.Name}"
            if table == 0x01:
                t = self.md.TypeRef.rows[rid - 1]
                return f"{t.TypeNamespace}.{t.TypeName}".strip(".")
            if table == 0x02:
                t = self.md.TypeDef.rows[rid - 1]
                return f"{t.TypeNamespace}.{t.TypeName}".strip(".")
            if table == 0x2B:
                return f"MethodSpec#{rid}"
            if table == 0x1B:
                return f"TypeSpec#{rid}"
        except Exception as e:  # noqa: BLE001
            return f"tok{tok:08X}?"
        return f"tok{tok:08X}"

    def ldstr(self, tok):
        idx = tok & 0xFFFFFF
        try:
            s = self.us.get(idx)
            text = str(getattr(s, "value", s))
        except Exception:  # noqa: BLE001
            text = f"#US{idx}"
        return '"' + text.replace("\\", "\\\\").replace("\n", "\\n").replace("\r", "\\r") + '"'

    def body_il(self, row):
        rva = row.Rva
        if not rva:
            return None
        off = self.pe.get_offset_from_rva(rva)
        data = self.pe.__data__
        b0 = data[off]
        if b0 & 3 == 2:
            size = b0 >> 2
            return data[off + 1: off + 1 + size], size, 0
        if b0 & 3 == 3:
            hdr_words = data[off + 1] >> 4
            hdr_size = hdr_words * 4
            code_size = struct.unpack_from("<I", data, off + 4)[0]
            local_sig = struct.unpack_from("<I", data, off + 8)[0]
            return data[off + hdr_size: off + hdr_size + code_size], code_size, local_sig
        return None

    def disasm(self, code):
        out = []
        i = 0
        n = len(code)
        while i < n:
            pos = i
            op = code[i]
            i += 1
            if op == 0xFE:
                op2 = code[i]
                i += 1
                name, kind = TWO.get(op2, (f"?fe{op2:02x}", 0))
            else:
                name, kind = ONE.get(op, (f"?{op:02x}", 0))
            arg = ""
            if kind == "T":
                tok = struct.unpack_from("<I", code, i)[0]
                i += 4
                if (tok >> 24) == 0x70:
                    arg = self.ldstr(tok)
                elif name in ("call", "callvirt") and (tok >> 24) == 0x06 \
                        and (tok & 0xFFFFFF) - 1 in self.string_getters:
                    name, arg = "ldstr", '"' + self.string_getters[(tok & 0xFFFFFF) - 1] + '"'
                else:
                    arg = self.name_of_token(tok)
            elif kind == "B1":
                d = struct.unpack_from("<b", code, i)[0]
                i += 1
                arg = f"IL_{i + d:04X}"
            elif kind == "B4":
                d = struct.unpack_from("<i", code, i)[0]
                i += 4
                arg = f"IL_{i + d:04X}"
            elif kind == "SW":
                cnt = struct.unpack_from("<I", code, i)[0]
                i += 4
                base = i + 4 * cnt
                targets = []
                for k in range(cnt):
                    d = struct.unpack_from("<i", code, i)[0]
                    i += 4
                    targets.append(f"IL_{base + d:04X}")
                arg = "(" + ", ".join(targets) + ")"
            elif isinstance(kind, int) and kind:
                fmt = {1: "<b", 2: "<H", 4: "<i", 8: "<q"}[kind] if kind in (1, 2, 4, 8) else None
                if op == 0x1F or (op == 0xFE and False):
                    arg = str(struct.unpack_from("<b", code, i)[0])
                elif name in ("ldarg.s", "ldarga.s", "starg.s", "ldloc.s", "ldloca.s", "stloc.s"):
                    arg = str(code[i])
                elif op == 0xFE and name in ("ldarg", "ldarga", "starg", "ldloc", "ldloca", "stloc"):
                    arg = str(struct.unpack_from("<H", code, i)[0])
                elif fmt:
                    arg = str(struct.unpack_from(fmt, code, i)[0])
                i += kind
            out.append(f"    IL_{pos:04X}: {name}{(' ' + arg) if arg else ''}")
        return out

    def dump_type_methods(self, type_index):
        t = self.md.TypeDef.rows[type_index]
        full = f"{t.TypeNamespace}.{t.TypeName}".strip(".")
        lines = [f"// {full}"]
        for idx, owner in sorted(self.method_owner.items()):
            if owner != full:
                continue
            m = self.md.MethodDef.rows[idx]
            lines.append("")
            lines.append(f"  // {m.Name}  (rva 0x{m.Rva:X})")
            body = self.body_il(m)
            if body is None:
                lines.append("  //   (нет тела: abstract/extern/interface)")
                continue
            code, size, _ = body
            lines.append(f"  // IL size {size}")
            lines.extend(self.disasm(code))
        return lines


def main():
    exe, outdir = sys.argv[1], Path(sys.argv[2])
    only = sys.argv[3] if len(sys.argv) > 3 else None
    asm = Asm(exe)
    outdir.mkdir(parents=True, exist_ok=True)
    count = 0
    for i, t in enumerate(asm.md.TypeDef.rows):
        full = f"{t.TypeNamespace}.{t.TypeName}".strip(".")
        if only and only not in full:
            continue
        lines = asm.dump_type_methods(i)
        if len(lines) <= 1:
            continue
        safe = full.replace("<", "_").replace(">", "_").replace("`", "_")
        (outdir / f"{safe}.il.txt").write_text("\n".join(lines) + "\n", encoding="utf-8")
        count += 1
    print("types written:", count)


if __name__ == "__main__":
    main()
