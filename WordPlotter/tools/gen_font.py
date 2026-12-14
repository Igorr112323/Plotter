#!/usr/bin/env python3
"""Конвертер шрифта Hershey .jhf -> C-заголовок (одинарные линии, идеально для плоттера).

Формат JHF: 0:5 номер глифа, 5:8 число вершин (включая пару left/right),
8 left, 9 right, с 10 — пары координат относительно 'R'; " R" = поднять перо.
Строки идут подряд, начиная с ASCII 32.
"""
import sys

JHF = sys.argv[1] if len(sys.argv) > 1 else 'hershey-fonts/hershey-fonts/futural.jhf'
OUT = sys.argv[2] if len(sys.argv) > 2 else 'WordPlotter/font_futural.h'
PREFIX = sys.argv[3] if len(sys.argv) > 3 else 'FONT'

lines = [l.rstrip('\n') for l in open(JHF, encoding='latin-1') if l.strip()]
glyphs = []
for ln in lines:
    nverts = int(ln[5:8])
    left = ord(ln[8]) - ord('R')
    right = ord(ln[9]) - ord('R')
    data = ln[10:]
    paths, cur = [], []
    for i in range(nverts - 1):
        pair = data[i * 2:i * 2 + 2]
        if pair == ' R':
            if cur:
                paths.append(cur)
            cur = []
            continue
        x, y = ord(pair[0]) - ord('R'), ord(pair[1]) - ord('R')
        cur.append((x, y))
    if cur:
        paths.append(cur)
    glyphs.append({'left': left, 'right': right, 'paths': paths})

assert len(glyphs) >= 95, f'мало глифов: {len(glyphs)}'

allx = [p[0] for g in glyphs[32:] for path in g['paths'] for p in path]
ally = [p[1] for g in glyphs[32:] for path in g['paths'] for p in path]
print(f'глифов: {len(glyphs)}, x {min(allx)}..{max(allx)}, y {min(ally)}..{max(ally)}')

def enc(v, lo, hi):
    v = int(round(v))
    return max(lo, min(hi, v))

blob, offsets, widths = [], [], []
for code in range(32, 127):
    g = glyphs[code - 32]
    widths.append(g['right'] - g['left'])
    offsets.append(len(blob))
    blob.append(min(255, len(g['paths'])))
    for path in g['paths']:
        blob.append(min(255, len(path)))
        for x, y in path:
            blob.append(enc(x, -128, 127) & 0xFF)
            blob.append(enc(y, -128, 127) & 0xFF)    # JHF: y вниз, базовая линия = 9

def carr(vals, fmt='{}', per=16):
    out = []
    for i in range(0, len(vals), per):
        out.append('    ' + ', '.join(fmt.format(v) for v in vals[i:i + per]) + ',')
    return '\n'.join(out)

with open(OUT, 'w', encoding='utf-8') as f:
    f.write('/* Шрифт Hershey Simplex (futural.jhf).\n'
            ' * The Hershey Fonts were originally created by Dr. A. V. Hershey while\n'
            ' * working at the U. S. National Bureau of Standards. The format of the\n'
            ' * font data was originally created by James Hurt, Cognition, Inc.\n'
            ' * Сгенерировано tools/gen_font.py — руками не править. */\n\n')
    f.write('#define %s_FIRST 32\n#define %s_LAST 126\n'
            '#define %s_BASE 9      /* базовая линия в единицах шрифта */\n'
            '#define %s_CAP 21      /* высота заглавной буквы в единицах */\n\n'
            % (PREFIX, PREFIX, PREFIX, PREFIX))
    f.write('static const signed char %s_WIDTHS[%d] = {\n%s\n};\n\n'
            % (PREFIX, len(widths), carr(widths)))
    f.write('static const unsigned short %s_OFFSETS[%d] = {\n%s\n};\n\n'
            % (PREFIX, len(offsets), carr(offsets)))
    f.write('/* потоки: npaths, затем на каждый путь nverts и пары (x, y) */\n')
    f.write('static const signed char %s_DATA[%d] = {\n%s\n};\n'
            % (PREFIX, len(blob), carr([v - 256 if v > 127 else v for v in blob])))
print('записано', OUT, len(blob), 'байт данных глифов')
