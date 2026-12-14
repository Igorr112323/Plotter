/* WordPlotter — «ввёл слово, плоттер написал».
 *
 * Мини-программа без интерфейса и без интернета: шрифт Hershey (одинарные линии)
 * превращается в G-код и отправляется в GRBL по COM-порту.
 *
 * Ничего не пишет в $настройки платы ($1, $32 и т.д.) — только читает ответы.
 *
 * Сборка (Linux, кросс-компиляция под Windows):
 *     python3 -m ziglang cc -target x86_64-windows-gnu -O2 -o WordPlotter.exe plotter.c
 * Сборка проверочной версии под Linux (только --gcode):
 *     cc -O2 -DNO_SERIAL -o wp-linux plotter.c
 *
 * Шрифт: Hershey Simplex. The Hershey Fonts were originally created by Dr. A. V.
 * Hershey while working at the U. S. National Bureau of Standards. The format of
 * the font data was originally created by James Hurt, Cognition, Inc.
 */
#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <stdarg.h>
#include <math.h>

#include "font_futural.h"
#include "font_cyr_simplex.h"

#ifdef _WIN32
#include <windows.h>
#endif

/* ------------------------------------------------------------------ параметры */

typedef struct {
    const char *port;   /* "COM3" или NULL = автопоиск */
    double size;        /* высота заглавной буквы, мм */
    double x0, y0;      /* начало, мм */
    double feed;        /* подача при письме, мм/мин */
    double tfeed;       /* подача при перемещении без письма */
    double z_up, z_down;/* Z пера */
    double zfeed;       /* подача по Z */
    double settle;      /* пауза после подъёма/опускания пера, с */
    int    spring;      /* 1 = синхронизировать G92 Z после подъёма (пружина) */
    double width;       /* ширина строки до переноса, мм */
    int    gcode;       /* только печатать G-код */
    int    verbose;
} Options;

static Options opt = { NULL, 10.0, 10.0, 10.0, 1500.0, 4000.0, 0.0, 5.0, 1000.0, 0.35, 1, 180.0, 0, 1 };

/* ------------------------------------------------------------------ порт */

static int g_serial = 0;

#ifdef _WIN32
static HANDLE g_port = INVALID_HANDLE_VALUE;

static void port_close(void)
{
    if (g_port != INVALID_HANDLE_VALUE) {
        CloseHandle(g_port);
        g_port = INVALID_HANDLE_VALUE;
    }
}

static void port_drain(void)
{
    char buf[512];
    DWORD got = 0;
    while (ReadFile(g_port, buf, sizeof buf, &got, NULL) && got > 0)
        ;
}

static int port_open(const char *name)
{
    char path[64];
    DCB dcb;
    COMMTIMEOUTS to;

    snprintf(path, sizeof path, "\\\\.\\%s", name);
    g_port = CreateFileA(path, GENERIC_READ | GENERIC_WRITE, 0, NULL,
                         OPEN_EXISTING, 0, NULL);
    if (g_port == INVALID_HANDLE_VALUE)
        return 0;

    memset(&dcb, 0, sizeof dcb);
    dcb.DCBlength = sizeof dcb;
    if (!GetCommState(g_port, &dcb)) { port_close(); return 0; }
    dcb.BaudRate = 115200;
    dcb.ByteSize = 8;
    dcb.Parity = NOPARITY;
    dcb.StopBits = ONESTOPBIT;
    dcb.fBinary = TRUE;
    dcb.fParity = FALSE;
    dcb.fOutxCtsFlow = FALSE;
    dcb.fOutxDsrFlow = FALSE;
    dcb.fDtrControl = DTR_CONTROL_ENABLE;
    dcb.fDsrSensitivity = FALSE;
    dcb.fOutX = FALSE;
    dcb.fInX = FALSE;
    dcb.fRtsControl = RTS_CONTROL_ENABLE;
    if (!SetCommState(g_port, &dcb)) { port_close(); return 0; }

    to.ReadIntervalTimeout = 50;
    to.ReadTotalTimeoutMultiplier = 0;
    to.ReadTotalTimeoutConstant = 200;
    to.WriteTotalTimeoutMultiplier = 0;
    to.WriteTotalTimeoutConstant = 2000;
    SetCommTimeouts(g_port, &to);
    SetupComm(g_port, 4096, 4096);
    PurgeComm(g_port, PURGE_RXCLEAR | PURGE_TXCLEAR);

    g_serial = 1;
    return 1;
}

static void port_write(const char *s, size_t n)
{
    DWORD wrote = 0;
    WriteFile(g_port, s, (DWORD)n, &wrote, NULL);
}

/* Ждём "ok" / "error" / "ALARM", попутно разбирая статусные строки <...>. */
static int port_wait_reply(int timeout_ms)
{
    char acc[1024];
    size_t len = 0;
    DWORD start = GetTickCount(), got = 0;
    int verdict = 1;

    acc[0] = 0;
    while (GetTickCount() - start < (DWORD)timeout_ms) {
        char buf[256];
        if (!ReadFile(g_port, buf, sizeof buf, &got, NULL) || got == 0)
            continue;
        for (DWORD i = 0; i < got; i++) {
            char c = buf[i];
            if (len + 1 < sizeof acc) { acc[len++] = c; acc[len] = 0; }
            if (c == '\n') {
                if (strstr(acc, "ok")) return 1;
                if (strstr(acc, "error") || strstr(acc, "ALARM")) {
                    if (opt.verbose) fprintf(stderr, "  плата: %s", acc);
                    verdict = 0;
                    return 0;
                }
                len = 0;
                acc[0] = 0;
            }
        }
    }
    if (opt.verbose && len) fprintf(stderr, "  таймаут, буфер: %s\n", acc);
    return verdict;
}

static const char *auto_port(char *buf, size_t n)
{
    for (int i = 1; i <= 32; i++) {
        snprintf(buf, n, "COM%d", i);
        if (port_open(buf)) return buf;
    }
    return NULL;
}
#endif /* _WIN32 */

/* ------------------------------------------------------------------ вывод строк */

static void emit(const char *line)
{
    if (!g_serial) {
        fputs(line, stdout);
        fputc('\n', stdout);
        return;
    }
#ifdef _WIN32
    {
        char buf[256];
        int n = snprintf(buf, sizeof buf, "%s\n", line);
        port_write(buf, (size_t)n);
        port_wait_reply(20000);
    }
#endif
}

static void emitf(const char *fmt, ...)
{
    char buf[256];
    va_list ap;
    va_start(ap, fmt);
    vsnprintf(buf, sizeof buf, fmt, ap);
    va_end(ap);
    emit(buf);
}

/* ------------------------------------------------------------------ кириллица -> латиница */

static int utf8_next(const unsigned char *s, unsigned *cp)
{
    if (s[0] < 0x80) { *cp = s[0]; return 1; }
    if ((s[0] & 0xE0) == 0xC0 && (s[1] & 0xC0) == 0x80) {
        *cp = ((unsigned)(s[0] & 0x1F) << 6) | (s[1] & 0x3F);
        return 2;
    }
    if ((s[0] & 0xF0) == 0xE0 && (s[1] & 0xC0) == 0x80 && (s[2] & 0xC0) == 0x80) {
        *cp = ((unsigned)(s[0] & 0x0F) << 12) | ((unsigned)(s[1] & 0x3F) << 6) | (s[2] & 0x3F);
        return 3;
    }
    return 0;
}

/* Windows-1251 -> Unicode (только то, что нам нужно). */
static unsigned cp1251_to_uni(unsigned char b)
{
    if (b == 0xA8) return 0x401;   /* Ё */
    if (b == 0xB8) return 0x451;   /* ё */
    if (b >= 0xC0) return 0x410 + (b - 0xC0); /* А..я */
    return b;
}

/* Юникод кириллицы -> индекс глифа в однолинейном шрифте; -1 = нет глифа */
static int cyr_glyph(unsigned cp)
{
    if (cp < CYR_FIRST || cp > CYR_LAST) return -1;
    return CYR_WIDTHS[cp - CYR_FIRST] ? (int)(cp - CYR_FIRST) : -1;
}

/* ------------------------------------------------------------------ рисование */

static double g_pen_x, g_pen_y;
static int g_pen_down = 0;

/* Подъём пера — как в вендорской программе:
 *   G0 Z<вверх>            отвести Z (ход на подъём)
 *   G4 P<пауза>            дать механике/пружине реально поднять перо
 *   G92 Z<вверх>           объявить положение (пружина вернула перо в упор)
 * Без паузы каретка уезжает раньше, чем перо оторвалось от бумаги, и все
 * буквы соединяются в одну линию. */
static void pen_up(void)
{
    if (g_pen_down) {
        emitf("G1 Z%.3f F%.0f", opt.z_up, opt.zfeed);
        if (opt.settle > 0) emitf("G4 P%.2f", opt.settle);
        if (opt.spring)     emitf("G92 Z%.3f", opt.z_up);
        g_pen_down = 0;
    }
}

static void pen_down(void)
{
    if (!g_pen_down) {
        emitf("G1 Z%.3f F%.0f", opt.z_down, opt.zfeed);
        if (opt.settle > 0) emitf("G4 P%.2f", opt.settle * 0.6);
        g_pen_down = 1;
    }
}

static void travel(double x, double y)
{
    pen_up();
    if (fabs(x - g_pen_x) < 0.002 && fabs(y - g_pen_y) < 0.002) return;
    emitf("G0 X%.3f Y%.3f F%.0f", x, y, opt.tfeed);
    g_pen_x = x; g_pen_y = y;
}

static void draw_to(double x, double y)
{
    pen_down();
    if (fabs(x - g_pen_x) < 0.002 && fabs(y - g_pen_y) < 0.002) return;
    emitf("G1 X%.3f Y%.3f F%.0f", x, y, opt.feed);
    g_pen_x = x; g_pen_y = y;
}

static double draw_glyph(const signed char *widths, const unsigned short *offsets,
                         const signed char *data, int first, int code, double x, double y)
{
    int idx = code - first;
    double scale = opt.size / (double)FONT_CAP;
    int off = offsets[idx];
    int npaths = data[off];
    int p = off + 1;

    for (int k = 0; k < npaths; k++) {
        int n = data[p++];
        if (n <= 0) continue;
        double px = x + data[p] * scale;
        double py = y + (data[p + 1] - FONT_BASE) * scale;
        p += 2;
        travel(px, py);
        for (int v = 1; v < n; v++) {
            double qx = x + data[p] * scale;
            double qy = y + (data[p + 1] - FONT_BASE) * scale;
            p += 2;
            draw_to(qx, qy);
        }
    }
    return widths[idx] * scale;
}

static double adv_cp(unsigned cp, double unit, double gap)
{
    if (cp == ' ') return 16.0 * unit + gap;
    if (cp >= FONT_FIRST && cp <= FONT_LAST)
        return FONT_WIDTHS[cp - FONT_FIRST] * unit + gap;
    int g = cyr_glyph(cp);
    if (g >= 0) return CYR_WIDTHS[g] * unit + gap;
    return 0;
}

static double draw_cp(unsigned cp, double x, double y)
{
    double gap = 0.12 * opt.size;

    if (cp >= FONT_FIRST && cp <= FONT_LAST)
        return draw_glyph(FONT_WIDTHS, FONT_OFFSETS, FONT_DATA, FONT_FIRST, (int)cp, x, y) + gap;

    int g = cyr_glyph(cp);
    if (g < 0) return 0;
    double w = draw_glyph(CYR_WIDTHS, CYR_OFFSETS, CYR_DATA, 0, g, x, y);
    return w + gap;
}

static void plot_text(const char *utf8)
{
    double unit = opt.size / (double)FONT_CAP;
    double gap = 0.12 * opt.size;
    double space_w = 16.0 * unit + gap;
    double x = opt.x0, y = opt.y0, line_h = opt.size * 1.9;
    int line_started = 0;
    const unsigned char *s = (const unsigned char *)utf8;

    while (*s) {
        if (*s == '\n' || *s == '\r') {
            while (*s == '\n' || *s == '\r') s++;
            x = opt.x0; y += line_h; line_started = 0;
            continue;
        }
        if (*s == ' ') { s++; continue; }

        const unsigned char *w = s;
        double wmm = 0;
        while (*w && *w != ' ' && *w != '\n' && *w != '\r') {
            unsigned cp; int n = utf8_next(w, &cp);
            if (n == 0) { cp = cp1251_to_uni(*w); n = 1; }
            wmm += adv_cp(cp, unit, gap);
            w += n;
        }
        if (line_started) {
            if (x + space_w + wmm > opt.x0 + opt.width) { x = opt.x0; y += line_h; }
            else x += space_w;
        }
        while (s < w) {
            unsigned cp; int n = utf8_next(s, &cp);
            if (n == 0) { cp = cp1251_to_uni(*s); n = 1; }
            s += n;
            x += draw_cp(cp, x, y);
        }
        line_started = 1;
    }
}

/* ------------------------------------------------------------------ справка */

static void usage(void)
{
    printf(
        "WordPlotter — вводишь слово, плоттер пишет.\n"
        "\n"
        "  WordPlotter.exe [параметры] \"текст\"\n"
        "  WordPlotter.exe            (спросит текст с клавиатуры)\n"
        "\n"
        "  -p COM3    порт (по умолчанию — первый найденный COM1..COM32)\n"
        "  -s 10      высота заглавной буквы, мм (по умолчанию 10)\n"
        "  -x 10      начало по X, мм (по умолчанию 10)\n"
        "  -y 10      начало по Y, мм (по умолчанию 10)\n"
        "  -f 1500    подача при письме, мм/мин\n"
        "  -t 4000    подача при перемещении пера\n"
        "  -u 0       Z поднятого пера (0)\n"
        "  -d 5       Z опущенного пера (+5 прижимает вниз)\n"
        "  -z 1000    подача по Z\n"
        "  -s 0.35    пауза после подъёма/опускания пера, с (0 = без паузы)\n"
        "  -w 180     ширина строки до переноса, мм\n"
        "  --gcode    только напечатать G-код, порт не трогать\n"
        "  -q         тихий режим (без подсказок)\n"
        "\n"
        "Кириллица и латиница пишутся настоящими буквами, одним штрихом.\n"
        "Программа ничего не пишет в $настройки платы.\n");
}

/* ------------------------------------------------------------------ main */

int main(int argc, char **argv)
{
    char text[2048] = { 0 };
    int have_text = 0;

#ifdef _WIN32
    SetConsoleCP(65001);
    SetConsoleOutputCP(65001);
#endif

    for (int i = 1; i < argc; i++) {
        const char *a = argv[i];
        if (!strcmp(a, "-h") || !strcmp(a, "--help")) { usage(); return 0; }
        else if (!strcmp(a, "--gcode")) opt.gcode = 1;
        else if (!strcmp(a, "-q")) opt.verbose = 0;
        else if (!strcmp(a, "-p") && i + 1 < argc) opt.port = argv[++i];
        else if (!strcmp(a, "-s") && i + 1 < argc) opt.size = atof(argv[++i]);
        else if (!strcmp(a, "-x") && i + 1 < argc) opt.x0 = atof(argv[++i]);
        else if (!strcmp(a, "-y") && i + 1 < argc) opt.y0 = atof(argv[++i]);
        else if (!strcmp(a, "-f") && i + 1 < argc) opt.feed = atof(argv[++i]);
        else if (!strcmp(a, "-t") && i + 1 < argc) opt.tfeed = atof(argv[++i]);
        else if (!strcmp(a, "-u") && i + 1 < argc) opt.z_up = atof(argv[++i]);
        else if (!strcmp(a, "-d") && i + 1 < argc) opt.z_down = atof(argv[++i]);
        else if (!strcmp(a, "-z") && i + 1 < argc) opt.zfeed = atof(argv[++i]);
        else if (!strcmp(a, "-w") && i + 1 < argc) opt.width = atof(argv[++i]);
        else { strncat(text, a, sizeof text - strlen(text) - 2);
               strncat(text, " ", sizeof text - strlen(text) - 2); have_text = 1; }
    }

    if (!have_text) {
        if (opt.verbose) printf("Введите текст и нажмите Enter: ");
        if (!fgets(text, sizeof text, stdin)) return 1;
        size_t n = strlen(text);
        while (n && (text[n - 1] == '\n' || text[n - 1] == '\r')) text[--n] = 0;
    }
    if (!text[0]) { fprintf(stderr, "пусто\n"); return 1; }

    if (opt.verbose) printf("Текст: %s\n", text);

#ifdef _WIN32
    if (!opt.gcode) {
        char buf[32];
        const char *p = opt.port;
        if (p) {
            if (!port_open(p)) {
                fprintf(stderr, "Не удалось открыть %s\n", p);
                return 2;
            }
        } else {
            p = auto_port(buf, sizeof buf);
            if (!p) {
                fprintf(stderr, "Не найден ни один COM-порт. Подключите плоттер "
                                "(USB CH340) и проверьте диспетчер устройств.\n");
                return 2;
            }
        }
        if (opt.verbose) printf("Порт %s, 115200 8N1\n", p);
        Sleep(2000);            /* Arduino на плате перезагружается при открытии */
        port_drain();
        emitf("$X");            /* снять блокировку после сброса */
        emitf("G21");           /* миллиметры */
        emitf("G90");           /* абсолютные координаты */
        emitf("G92 X0 Y0");     /* текущая точка = 0,0 */
    }
#else
    if (!opt.gcode) {
        fprintf(stderr, "Эта сборка собрана без поддержки COM-порта "
                        "(нужна Windows-сборка). Используйте --gcode.\n");
        return 2;
    }
#endif

    g_pen_x = opt.x0;
    g_pen_y = opt.y0;

    emit("G21");
    emit("G90");
    emitf("G92 X0 Y0");
    emitf("G1 Z%.3f F%.0f", opt.z_up, opt.zfeed);
    if (opt.settle > 0) emitf("G4 P%.2f", opt.settle);
    if (opt.spring)     emitf("G92 Z%.3f", opt.z_up);
    g_pen_down = 0;
    emitf("G0 X%.3f Y%.3f F%.0f", opt.x0, opt.y0, opt.tfeed);

    plot_text(text);

    pen_up();
    emitf("G0 X%.3f Y%.3f F%.0f", opt.x0, opt.y0, opt.tfeed);

#ifdef _WIN32
    if (!opt.gcode) {
        if (opt.verbose) printf("Готово.\n");
        port_close();
    }
#endif
    if (!have_text) {
        printf("Нажмите Enter, чтобы закрыть окно...");
        fflush(stdout);
        getchar();
    }
    return 0;
}
