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
    double width;       /* ширина строки до переноса, мм */
    int    gcode;       /* только печатать G-код */
    int    verbose;
} Options;

static Options opt = { NULL, 10.0, 10.0, 10.0, 1500.0, 4000.0, 0.0, 5.0, 3000.0, 180.0, 0, 1 };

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

static const struct { unsigned cp; const char *lat; } TRANSLIT[] = {
    {0x410,"A"},{0x411,"B"},{0x412,"V"},{0x413,"G"},{0x414,"D"},{0x415,"E"},
    {0x416,"Zh"},{0x417,"Z"},{0x418,"I"},{0x419,"J"},{0x41A,"K"},{0x41B,"L"},
    {0x41C,"M"},{0x41D,"N"},{0x41E,"O"},{0x41F,"P"},{0x420,"R"},{0x421,"S"},
    {0x422,"T"},{0x423,"U"},{0x424,"F"},{0x425,"Kh"},{0x426,"Ts"},{0x427,"Ch"},
    {0x428,"Sh"},{0x429,"Shch"},{0x42A,""},{0x42B,"Y"},{0x42C,""},{0x42D,"E"},
    {0x42E,"Iu"},{0x42F,"Ia"},
    {0x401,"E"},{0x430,"a"},{0x431,"b"},{0x432,"v"},{0x433,"g"},{0x434,"d"},
    {0x435,"e"},{0x436,"zh"},{0x437,"z"},{0x438,"i"},{0x439,"j"},{0x43A,"k"},
    {0x43B,"l"},{0x43C,"m"},{0x43D,"n"},{0x43E,"o"},{0x43F,"p"},{0x440,"r"},
    {0x441,"s"},{0x442,"t"},{0x443,"u"},{0x444,"f"},{0x445,"kh"},{0x446,"ts"},
    {0x447,"ch"},{0x448,"sh"},{0x449,"shch"},{0x44A,""},{0x44B,"y"},{0x44C,""},
    {0x44D,"e"},{0x44E,"iu"},{0x44F,"ia"},{0x451,"e"},
};

/* Декодирует один символ. Возвращает число байт; 0 = не UTF-8 (тогда байт
 * трактуется как Windows-1251 — так приходит текст в аргументах командной строки). */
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

/* UTF-8 -> строка ASCII (латиница без изменений, кириллица транслитерируется). */
static void to_latin(const char *in, char *out, size_t outsz)
{
    const unsigned char *s = (const unsigned char *)in;
    size_t o = 0;
    while (*s && o + 8 < outsz) {
        unsigned cp;
        int n = utf8_next(s, &cp);
        if (n == 0) { cp = cp1251_to_uni(*s); n = 1; }
        s += n;
        if (cp < 0x80) { out[o++] = (char)cp; continue; }
        const char *rep = "?";
        for (size_t i = 0; i < sizeof TRANSLIT / sizeof TRANSLIT[0]; i++)
            if (TRANSLIT[i].cp == cp) { rep = TRANSLIT[i].lat; break; }
        if (cp == 0x2018 || cp == 0x2019) rep = "'";
        if (cp == 0x201C || cp == 0x201D) rep = "\"";
        if (cp == 0x2013 || cp == 0x2014) rep = "-";
        if (cp == 0xAB || cp == 0xBB) rep = "\"";
        size_t rl = strlen(rep);
        if (o + rl < outsz) { memcpy(out + o, rep, rl); o += rl; }
    }
    out[o] = 0;
}

/* ------------------------------------------------------------------ рисование */

static double g_pen_x, g_pen_y;
static int g_pen_down = 0;

static void pen_up(void)
{
    if (g_pen_down) {
        emitf("G1 Z%.3f F%.0f", opt.z_up, opt.zfeed);
        g_pen_down = 0;
    }
}

static void pen_down(void)
{
    if (!g_pen_down) {
        emitf("G1 Z%.3f F%.0f", opt.z_down, opt.zfeed);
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

/* Возвращает ширину нарисованного глифа в мм. */
static double draw_char(int code, double x, double y)
{
    if (code < FONT_FIRST || code > FONT_LAST) return 0;
    int idx = code - FONT_FIRST;
    double scale = opt.size / (double)FONT_CAP;
    int off = FONT_OFFSETS[idx];
    int npaths = FONT_DATA[off];
    int p = off + 1;

    for (int k = 0; k < npaths; k++) {
        int n = FONT_DATA[p++];
        if (n <= 0) continue;
        double px = x + FONT_DATA[p] * scale;
        double py = y + (FONT_DATA[p + 1] - FONT_BASE) * scale;
        p += 2;
        travel(px, py);
        for (int v = 1; v < n; v++) {
            double qx = x + FONT_DATA[p] * scale;
            double qy = y + (FONT_DATA[p + 1] - FONT_BASE) * scale;
            p += 2;
            draw_to(qx, qy);
        }
    }
    return FONT_WIDTHS[idx] * scale;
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
        "  -u 0       Z поднятого пера\n"
        "  -d 5       Z опущенного пера\n"
        "  -z 3000    подача по Z\n"
        "  -w 180     ширина строки до переноса, мм\n"
        "  --gcode    только напечатать G-код, порт не трогать\n"
        "  -q         тихий режим (без подсказок)\n"
        "\n"
        "Кириллица автоматически транслитерируется (Privet), шрифт — латиница.\n"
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

    char latin[4096];
    to_latin(text, latin, sizeof latin);
    if (opt.verbose) printf("Текст: %s\n", latin);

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
    emitf("G0 Z%.3f F%.0f", opt.z_up, opt.zfeed);
    emitf("G0 X%.3f Y%.3f F%.0f", opt.x0, opt.y0, opt.tfeed);

    double x = opt.x0, y = opt.y0;
    double line_h = opt.size * 1.9;
    double unit = opt.size / (double)FONT_CAP;
    double gap = 0.12 * opt.size;                     /* межбуквенный просвет */
    double space_w = 16.0 * unit + gap;               /* ширина пробела */
    int line_started = 0;

    for (const char *s = latin; *s; ) {
        if (*s == '\n') { x = opt.x0; y += line_h; line_started = 0; s++; continue; }
        if (*s == ' ')  { s++; continue; }

        /* слово целиком: чтобы перенос был по словам, а не по буквам */
        const char *q = s;
        double wmm = 0;
        while (*q && *q != ' ' && *q != '\n') {
            int code = (unsigned char)*q++;
            if (code >= FONT_FIRST && code <= FONT_LAST)
                wmm += FONT_WIDTHS[code - FONT_FIRST] * unit + gap;
        }
        if (!line_started) {
            /* слово в начале строки — ставим как есть */
        } else if (x + space_w + wmm > opt.x0 + opt.width) {
            x = opt.x0; y += line_h;
        } else {
            x += space_w;
        }
        for (const char *c = s; c < q; c++) {
            int code = (unsigned char)*c;
            if (code >= FONT_FIRST && code <= FONT_LAST)
                x += draw_char(code, x, y) + gap;
        }
        line_started = 1;
        s = q;
    }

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
