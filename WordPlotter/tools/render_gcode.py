#!/usr/bin/env python3
"""Проверка: рисует G-код (как из plotter.exe --gcode) в PNG. Только для тестов."""
import re, sys
from PIL import Image, ImageDraw

gcode, out = sys.argv[1], sys.argv[2]
ZDOWN = float(sys.argv[3]) if len(sys.argv) > 3 else 5.0
SCALE = 6.0
segs = []
px = py = 0.0
pen = False

for line in open(gcode):
    line = line.strip()
    m = re.match(r'G(\d+)\s*(.*)$', line)
    if not m:
        continue
    code, rest = m.group(1), m.group(2)
    if code in ('4', '92'):
        continue
    vals = {k: float(v) for k, v in re.findall(r'([XYZ])(-?\d+(?:\.\d+)?)', rest)}
    if 'Z' in vals:
        pen = vals['Z'] >= ZDOWN - 0.001
    nx = vals.get('X', px)
    ny = vals.get('Y', py)
    if pen:
        segs.append((px, py, nx, ny))
    px, py = nx, ny

xs = [s[0] for s in segs] + [s[2] for s in segs]
ys = [s[1] for s in segs] + [s[3] for s in segs]
minx, miny, maxx, maxy = min(xs) - 5, min(ys) - 5, max(xs) + 5, max(ys) + 5
W, H = int((maxx - minx) * SCALE), int((maxy - miny) * SCALE)
img = Image.new('RGB', (W, H), 'white')
d = ImageDraw.Draw(img)
for x1, y1, x2, y2 in segs:
    d.line([((x1 - minx) * SCALE, (y1 - miny) * SCALE),
            ((x2 - minx) * SCALE, (y2 - miny) * SCALE)], fill='black', width=2)
img.save(out)
print(f'{len(segs)} отрезков -> {out} ({W}x{H})')
