/* WordPlotter GUI — окно, поле «Текст», кнопка «Печать».
 *
 * Одна кнопка: текст -> шрифт Hershey -> G-код -> COM-порт GRBL.
 * Ничего не пишет в $настройки платы.
 *
 * Шрифт: The Hershey Fonts, Dr. A. V. Hershey (NBS); формат данных — James Hurt,
 * Cognition, Inc. См. tools/gen_font.py.
 */
#define WIN32_LEAN_AND_MEAN
#include <windows.h>
#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <stdarg.h>
#include <math.h>

#include "font_futural.h"

/* ------------------------------------------------------------------ id контролов */

#define ID_TEXT      1001
#define ID_PORT      1002
#define ID_REFRESH   1003
#define ID_SIZE      1004
#define ID_ZD        1005
#define ID_FEED      1006
#define ID_X0        1007
#define ID_Y0        1008
#define ID_PRINT     1009
#define ID_TEST      1010
#define ID_STOP      1011
#define ID_LOG       1012
#define ID_INFOPORT  1013

#define WM_APP_DONE  (WM_APP + 1)

/* ------------------------------------------------------------------ состояние */

static HWND hMain, hText, hPort, hSize, hZd, hFeed, hX0, hY0, hLog;
static HWND bPrint, bTest, bRefresh, bStop;
static HFONT hFont, hTitle;

static HANDLE g_thread = NULL;
static volatile LONG g_stop = 0;
static HANDLE g_port = INVALID_HANDLE_VALUE;
static char g_ini[MAX_PATH];

typedef struct {
    char  port[32];
    char  text[4096];
    double size, z_down, z_up, feed, x0, y0;
} Job;

/* ------------------------------------------------------------------ лог */

static void log_append(const char *s)
{
    int len = GetWindowTextLengthA(hLog);
    SendMessageA(hLog, EM_SETREADONLY, FALSE, 0);
    if (len > 400000) {                       /* не растим бесконечно */
        SendMessageA(hLog, EM_SETSEL, 0, len / 2);
        SendMessageA(hLog, EM_REPLACESEL, FALSE, (LPARAM)"");
    }
    len = GetWindowTextLengthA(hLog);
    SendMessageA(hLog, EM_SETSEL, len, len);
    SendMessageA(hLog, EM_REPLACESEL, FALSE, (LPARAM)s);
    SendMessageA(hLog, EM_SCROLLCARET, 0, 0);
    SendMessageA(hLog, EM_SETREADONLY, TRUE, 0);
}

static void logmsg(const char *fmt, ...)
{
    char buf[2048];
    va_list ap;
    va_start(ap, fmt);
    vsnprintf(buf, sizeof buf, fmt, ap);
    va_end(ap);
    log_append(buf);
    log_append("\r\n");
}

/* ------------------------------------------------------------------ порт */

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
    if (!GetCommState(g_port, &dcb)) { CloseHandle(g_port); g_port = INVALID_HANDLE_VALUE; return 0; }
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
    if (!SetCommState(g_port, &dcb)) { CloseHandle(g_port); g_port = INVALID_HANDLE_VALUE; return 0; }

    to.ReadIntervalTimeout = 50;
    to.ReadTotalTimeoutMultiplier = 0;
    to.ReadTotalTimeoutConstant = 200;
    to.WriteTotalTimeoutMultiplier = 0;
    to.WriteTotalTimeoutConstant = 2000;
    SetCommTimeouts(g_port, &to);
    SetupComm(g_port, 4096, 4096);
    PurgeComm(g_port, PURGE_RXCLEAR | PURGE_TXCLEAR);
    return 1;
}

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

/* 1 = ok, 0 = error/ALARM, -1 = таймаут или «Стоп» */
static int port_wait_reply(int timeout_ms)
{
    char acc[1024];
    size_t len = 0;
    DWORD start = GetTickCount(), got = 0;

    acc[0] = 0;
    while (GetTickCount() - start < (DWORD)timeout_ms) {
        if (g_stop) return -1;
        if (!ReadFile(g_port, acc + len, (DWORD)(sizeof acc - len - 1), &got, NULL) || got == 0)
            continue;
        len += got;
        acc[len] = 0;
        if (strstr(acc, "ok")) {
            /* выбрасываем накопленное до ok, чтобы не путать следующую строку */
            char *p = strstr(acc, "ok") + 2;
            while (*p == '\r' || *p == '\n' || *p == ' ') p++;
            memmove(acc, p, strlen(p) + 1);
            len = strlen(acc);
            return 1;
        }
        if (strstr(acc, "error") || strstr(acc, "ALARM")) {
            char *nl = strpbrk(acc, "\r\n");
            if (nl) *nl = 0;
            logmsg("плата: %s", acc);
            len = 0;
            acc[0] = 0;
            return 0;
        }
        if (len > sizeof acc - 2) { len = 0; acc[0] = 0; }
    }
    return -1;
}

static int emit_line(const char *line)
{
    char buf[300];
    int n;
    DWORD wrote = 0;

    if (g_stop) return -1;
    log_append("  ");
    log_append(line);
    log_append("\r\n");
    n = snprintf(buf, sizeof buf, "%s\n", line);
    if (!WriteFile(g_port, buf, (DWORD)n, &wrote, NULL))
        return 0;
    return port_wait_reply(8000);
}

static int emitf(const char *fmt, ...)
{
    char buf[256];
    va_list ap;
    va_start(ap, fmt);
    vsnprintf(buf, sizeof buf, fmt, ap);
    va_end(ap);
    return emit_line(buf);
}

/* ------------------------------------------------------------------ список портов */

static int collect_ports(char names[][32], int maxn)
{
    HKEY key;
    int n = 0;
    if (RegOpenKeyExA(HKEY_LOCAL_MACHINE, "HARDWARE\\DEVICEMAP\\SERIALCOMM",
                      0, KEY_READ, &key) != ERROR_SUCCESS)
        return 0;
    for (DWORD i = 0; n < maxn; i++) {
        char value[256];
        BYTE data[64];
        DWORD vlen = sizeof value, dlen = sizeof data, type = 0;
        if (RegEnumValueA(key, i, value, &vlen, NULL, &type, data, &dlen) != ERROR_SUCCESS)
            break;
        if (type == REG_SZ && dlen > 1) {
            snprintf(names[n], 32, "%s", (char *)data);
            n++;
        }
    }
    RegCloseKey(key);
    return n;
}

static void refresh_ports(void)
{
    char names[32][32];
    int n = collect_ports(names, 32);
    int sel = (int)SendMessageA(hPort, CB_GETCURSEL, 0, 0);
    char keep[32] = { 0 };
    if (sel >= 0)
        SendMessageA(hPort, CB_GETLBTEXT, sel, (LPARAM)keep);

    SendMessageA(hPort, CB_RESETCONTENT, 0, 0);
    for (int i = 0; i < n; i++)
        SendMessageA(hPort, CB_ADDSTRING, 0, (LPARAM)names[i]);

    if (n == 0) {
        /* портов нет в реестре — дадим хотя бы COM1..COM8, вдруг это USB-переходник */
        for (int i = 1; i <= 8; i++) {
            char nm[16];
            snprintf(nm, sizeof nm, "COM%d", i);
            SendMessageA(hPort, CB_ADDSTRING, 0, (LPARAM)nm);
        }
    }
    /* выбираем тот же порт, если он ещё есть; иначе последний в списке
       (CH340 обычно получает старший номер) */
    int idx = -1;
    if (keep[0]) {
        int cnt = (int)SendMessageA(hPort, CB_GETCOUNT, 0, 0);
        for (int i = 0; i < cnt; i++) {
            char tmp[32];
            SendMessageA(hPort, CB_GETLBTEXT, i, (LPARAM)tmp);
            if (!strcmp(tmp, keep)) { idx = i; break; }
        }
    }
    if (idx < 0) {
        int cnt = (int)SendMessageA(hPort, CB_GETCOUNT, 0, 0);
        idx = cnt > 0 ? cnt - 1 : -1;
    }
    if (idx >= 0)
        SendMessageA(hPort, CB_SETCURSEL, idx, 0);
}

/* ------------------------------------------------------------------ кириллица */

static const struct { unsigned cp; const char *lat; } TRANSLIT[] = {
    {0x410,"A"},{0x411,"B"},{0x412,"V"},{0x413,"G"},{0x414,"D"},{0x415,"E"},
    {0x416,"Zh"},{0x417,"Z"},{0x418,"I"},{0x419,"J"},{0x41A,"K"},{0x41B,"L"},
    {0x41C,"M"},{0x41D,"N"},{0x41E,"O"},{0x41F,"P"},{0x420,"R"},{0x421,"S"},
    {0x422,"T"},{0x423,"U"},{0x424,"F"},{0x425,"Kh"},{0x426,"Ts"},{0x427,"Ch"},
    {0x428,"Sh"},{0x429,"Shch"},{0x42A,""},{0x42B,"Y"},{0x42C,""},{0x42D,"E"},
    {0x42E,"Iu"},{0x42F,"Ia"},{0x401,"E"},{0x430,"a"},{0x431,"b"},{0x432,"v"},
    {0x433,"g"},{0x434,"d"},{0x435,"e"},{0x436,"zh"},{0x437,"z"},{0x438,"i"},
    {0x439,"j"},{0x43A,"k"},{0x43B,"l"},{0x43C,"m"},{0x43D,"n"},{0x43E,"o"},
    {0x43F,"p"},{0x440,"r"},{0x441,"s"},{0x442,"t"},{0x443,"u"},{0x444,"f"},
    {0x445,"kh"},{0x446,"ts"},{0x447,"ch"},{0x448,"sh"},{0x449,"shch"},{0x44A,""},
    {0x44B,"y"},{0x44C,""},{0x44D,"e"},{0x44E,"iu"},{0x44F,"ia"},{0x451,"e"},
};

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

static unsigned cp1251_to_uni(unsigned char b)
{
    if (b == 0xA8) return 0x401;
    if (b == 0xB8) return 0x451;
    if (b >= 0xC0) return 0x410 + (b - 0xC0);
    return b;
}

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

static Job J;
static double g_px, g_py;
static int g_pen_down;

static void pen_up(void)
{
    if (g_pen_down) { emitf("G1 Z%.3f F%.0f", J.z_up, 3000.0); g_pen_down = 0; }
}

static void pen_down(void)
{
    if (!g_pen_down) { emitf("G1 Z%.3f F%.0f", J.z_down, 3000.0); g_pen_down = 1; }
}

static void travel(double x, double y)
{
    pen_up();
    if (fabs(x - g_px) < 0.002 && fabs(y - g_py) < 0.002) return;
    emitf("G0 X%.3f Y%.3f F4000", x, y);
    g_px = x; g_py = y;
}

static void draw_to(double x, double y)
{
    pen_down();
    if (fabs(x - g_px) < 0.002 && fabs(y - g_py) < 0.002) return;
    emitf("G1 X%.3f Y%.3f F%.0f", x, y, J.feed);
    g_px = x; g_py = y;
}

static double draw_char(int code, double x, double y)
{
    if (code < FONT_FIRST || code > FONT_LAST) return 0;
    int idx = code - FONT_FIRST;
    double scale = J.size / (double)FONT_CAP;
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

static void plot_text(const char *latin)
{
    double unit = J.size / (double)FONT_CAP;
    double gap = 0.12 * J.size;
    double space_w = 16.0 * unit + gap;
    double width = 180.0;
    double x = J.x0, y = J.y0, line_h = J.size * 1.9;
    int line_started = 0;

    for (const char *s = latin; *s && !g_stop; ) {
        if (*s == '\n') { x = J.x0; y += line_h; line_started = 0; s++; continue; }
        if (*s == ' ' || *s == '\r') { s++; continue; }

        const char *q = s;
        double wmm = 0;
        while (*q && *q != ' ' && *q != '\n' && *q != '\r') {
            int code = (unsigned char)*q++;
            if (code >= FONT_FIRST && code <= FONT_LAST)
                wmm += FONT_WIDTHS[code - FONT_FIRST] * unit + gap;
        }
        if (line_started) {
            if (x + space_w + wmm > J.x0 + width) { x = J.x0; y += line_h; }
            else x += space_w;
        }
        for (const char *c = s; c < q && !g_stop; c++) {
            int code = (unsigned char)*c;
            if (code >= FONT_FIRST && code <= FONT_LAST)
                x += draw_char(code, x, y) + gap;
        }
        line_started = 1;
        s = q;
    }
}

/* ------------------------------------------------------------------ рабочий поток */

static const char *port_name_from_ui(char *buf, size_t n)
{
    int sel = (int)SendMessageA(hPort, CB_GETCURSEL, 0, 0);
    if (sel < 0) { buf[0] = 0; return buf; }
    SendMessageA(hPort, CB_GETLBTEXT, sel, (LPARAM)buf);
    (void)n;
    return buf;
}

static DWORD WINAPI worker(LPVOID param)
{
    int test_only = (int)(INT_PTR)param;
    char port[32];
    snprintf(port, sizeof port, "%s", J.port);

    if (!port[0]) {
        logmsg("Не выбран COM-порт. Подключите плоттер и нажмите «Обновить».");
        PostMessageA(hMain, WM_APP_DONE, 0, 0);
        return 0;
    }

    logmsg("=== %s, 115200 8N1", port);
    if (!port_open(port)) {
        logmsg("Не удалось открыть %s. Порт занят другой программой?", port);
        PostMessageA(hMain, WM_APP_DONE, 0, 0);
        return 0;
    }

    Sleep(2000);          /* Arduino на плате перезагружается при открытии порта */
    port_drain();

    /* Проверка связи: $I — только чтение, плату не меняет. */
    {
        int r = emit_line("$I");
        if (r == -1) {
            logmsg("Плата молчит. Это точно тот порт? Проверьте кабель, номер COM-порта "
                 "и что порт не занят другой программой.");
            port_close();
            PostMessageA(hMain, WM_APP_DONE, 0, 0);
            return 0;
        }
        if (r == 0)
            logmsg("Порт открыт, но на $I плата ответила ошибкой "
                 "(возможно, старый GRBL 0.9). Продолжаем.");
        else
            logmsg("Плата ответила.");
    }

    if (test_only) {
        logmsg("Проверка связи пройдена.");
        port_close();
        PostMessageA(hMain, WM_APP_DONE, 0, 0);
        return 0;
    }

    emit_line("$X");            /* снять блокировку после сброса */
    if (g_stop) goto finish;
    emit_line("G21");           /* миллиметры */
    if (g_stop) goto finish;
    emit_line("G90");           /* абсолютные координаты */
    if (g_stop) goto finish;
    emit_line("G92 X0 Y0");     /* текущая точка = ноль программы */
    if (g_stop) goto finish;
    emitf("G0 Z%.3f F3000", J.z_up);
    if (g_stop) goto finish;
    emitf("G0 X%.3f Y%.3f F4000", J.x0, J.y0);
    if (g_stop) goto finish;

    g_px = J.x0;
    g_py = J.y0;
    g_pen_down = 0;

    {
        char latin[4096];
        to_latin(J.text, latin, sizeof latin);
        logmsg("Пишем: %s", latin);
        plot_text(latin);
    }

    pen_up();
    emitf("G0 X%.3f Y%.3f F4000", J.x0, J.y0);

finish:
    port_close();
    if (g_stop)
        logmsg("Остановлено пользователем.");
    else
        logmsg("Готово.");
    PostMessageA(hMain, WM_APP_DONE, 0, 0);
    return 0;
}

/* ------------------------------------------------------------------ настройки */

static double get_double(HWND h, double def)
{
    char buf[64];
    GetWindowTextA(h, buf, sizeof buf);
    char *end = NULL;
    double v = strtod(buf, &end);
    if (end == buf) return def;
    return v;
}

static void load_settings(void)
{
    char tmp[64];

    GetPrivateProfileStringA("plotter", "port", "", J.port, sizeof J.port, g_ini);
    GetPrivateProfileStringA("plotter", "size", "10", tmp, sizeof tmp, g_ini);
    J.size = atof(tmp);
    GetPrivateProfileStringA("plotter", "zd", "5", tmp, sizeof tmp, g_ini);
    J.z_down = atof(tmp);
    GetPrivateProfileStringA("plotter", "feed", "1500", tmp, sizeof tmp, g_ini);
    J.feed = atof(tmp);
    GetPrivateProfileStringA("plotter", "zu", "0", tmp, sizeof tmp, g_ini);
    J.z_up = atof(tmp);
    GetPrivateProfileStringA("plotter", "x0", "10", tmp, sizeof tmp, g_ini);
    J.x0 = atof(tmp);
    GetPrivateProfileStringA("plotter", "y0", "10", tmp, sizeof tmp, g_ini);
    J.y0 = atof(tmp);

    if (J.size <= 0) J.size = 10;
    if (J.z_down == 0) J.z_down = 5;
    if (J.feed <= 0) J.feed = 1500;
}

static void save_settings(void)
{
    char tmp[64];
    char port[32] = { 0 };
    port_name_from_ui(port, sizeof port);

    WritePrivateProfileStringA("plotter", "port", port, g_ini);
    snprintf(tmp, sizeof tmp, "%.2f", get_double(hSize, 10));
    WritePrivateProfileStringA("plotter", "size", tmp, g_ini);
    snprintf(tmp, sizeof tmp, "%.2f", get_double(hZd, 5));
    WritePrivateProfileStringA("plotter", "zd", tmp, g_ini);
    snprintf(tmp, sizeof tmp, "%.0f", get_double(hFeed, 1500));
    WritePrivateProfileStringA("plotter", "feed", tmp, g_ini);
    snprintf(tmp, sizeof tmp, "%.2f", get_double(hX0, 10));
    WritePrivateProfileStringA("plotter", "x0", tmp, g_ini);
    snprintf(tmp, sizeof tmp, "%.2f", get_double(hY0, 10));
    WritePrivateProfileStringA("plotter", "y0", tmp, g_ini);

}

/* ------------------------------------------------------------------ запуск задания */

static void start_job(int test_only)
{
    if (g_thread) return;

    GetWindowTextA(hText, J.text, sizeof J.text);
    if (!J.text[0]) {
        MessageBoxA(hMain, "Сначала введите текст.", "WordPlotter",
                    MB_OK | MB_ICONINFORMATION);
        SetFocus(hText);
        return;
    }
    port_name_from_ui(J.port, sizeof J.port);
    J.size = get_double(hSize, 10);
    J.z_down = get_double(hZd, 5);
    J.feed = get_double(hFeed, 1500);
    J.x0 = get_double(hX0, 10);
    J.y0 = get_double(hY0, 10);
    if (J.size <= 0 || J.feed <= 0) {
        MessageBoxA(hMain, "Проверьте «Высота» и «Подача» — числа должны быть больше нуля.",
                    "WordPlotter", MB_OK | MB_ICONWARNING);
        return;
    }

    save_settings();

    g_stop = 0;
    EnableWindow(bPrint, FALSE);
    EnableWindow(bTest, FALSE);
    EnableWindow(bRefresh, FALSE);
    EnableWindow(bStop, TRUE);
    log_append("\r\n");
    g_thread = CreateThread(NULL, 0, worker, (LPVOID)(INT_PTR)test_only, 0, NULL);
    if (!g_thread) {
        logmsg("Не удалось создать рабочий поток.");
        EnableWindow(bPrint, TRUE);
        EnableWindow(bTest, TRUE);
        EnableWindow(bRefresh, TRUE);
        EnableWindow(bStop, FALSE);
    }
}

/* ------------------------------------------------------------------ интерфейс */

static HWND mk(const char *cls, const char *txt, DWORD style, int x, int y, int w, int h,
               int id, DWORD exstyle)
{
    HWND hWnd = CreateWindowExA(exstyle, cls, txt, WS_CHILD | WS_VISIBLE | style,
                                x, y, w, h, hMain, (HMENU)(INT_PTR)id, GetModuleHandleA(NULL), NULL);
    SendMessageA(hWnd, WM_SETFONT, (WPARAM)hFont, TRUE);
    return hWnd;
}

static HWND mk_label(const char *txt, int x, int y, int w)
{
    return mk("STATIC", txt, SS_LEFT, x, y, w, 18, 0, 0);
}

static void build_ui(void)
{
    hFont = CreateFontA(-15, 0, 0, 0, FW_NORMAL, 0, 0, 0, DEFAULT_CHARSET,
                        OUT_DEFAULT_PRECIS, CLIP_DEFAULT_PRECIS, CLEARTYPE_QUALITY,
                        DEFAULT_PITCH | FF_SWISS, "Segoe UI");
    hTitle = CreateFontA(-22, 0, 0, 0, FW_SEMIBOLD, 0, 0, 0, DEFAULT_CHARSET,
                         OUT_DEFAULT_PRECIS, CLIP_DEFAULT_PRECIS, CLEARTYPE_QUALITY,
                         DEFAULT_PITCH | FF_SWISS, "Segoe UI");

    HWND t = mk_label("WordPlotter — введите текст и нажмите «Печать»", 16, 12, 500);
    SendMessageA(t, WM_SETFONT, (WPARAM)hTitle, TRUE);

    mk_label("Текст (русские буквы транслитерируются: Привет -> Privet):", 16, 46, 520);
    hText = mk("EDIT", J.text, WS_BORDER | ES_MULTILINE | ES_AUTOVSCROLL | WS_VSCROLL | ES_WANTRETURN,
               16, 66, 560, 74, ID_TEXT, WS_EX_CLIENTEDGE);

    mk_label("Порт:", 16, 156, 40);
    hPort = mk("COMBOBOX", "", CBS_DROPDOWNLIST | WS_VSCROLL, 58, 152, 150, 200, ID_PORT, 0);
    bRefresh = mk("BUTTON", "Обновить", BS_PUSHBUTTON, 216, 151, 86, 26, ID_REFRESH, 0);
    bTest = mk("BUTTON", "Проверить связь", BS_PUSHBUTTON, 310, 151, 120, 26, ID_TEST, 0);
    bPrint = mk("BUTTON", "Печать", BS_DEFPUSHBUTTON, 438, 151, 138, 26, ID_PRINT, 0);
    bStop = mk("BUTTON", "Стоп", BS_PUSHBUTTON, 438, 181, 138, 24, ID_STOP, 0);

    mk_label("Высота, мм:", 16, 190, 90);
    hSize = mk("EDIT", "10", WS_BORDER | ES_RIGHT, 108, 187, 60, 24, ID_SIZE, WS_EX_CLIENTEDGE);
    mk_label("Перо вниз, Z:", 184, 190, 96);
    hZd = mk("EDIT", "5", WS_BORDER | ES_RIGHT, 284, 187, 50, 24, ID_ZD, WS_EX_CLIENTEDGE);
    mk_label("Подача:", 344, 190, 56);
    hFeed = mk("EDIT", "1500", WS_BORDER | ES_RIGHT, 400, 187, 60, 24, ID_FEED, WS_EX_CLIENTEDGE);

    mk_label("Начало X:", 16, 222, 70);
    hX0 = mk("EDIT", "10", WS_BORDER | ES_RIGHT, 90, 219, 60, 24, ID_X0, WS_EX_CLIENTEDGE);
    mk_label("Начало Y:", 164, 222, 70);
    hY0 = mk("EDIT", "10", WS_BORDER | ES_RIGHT, 238, 219, 60, 24, ID_Y0, WS_EX_CLIENTEDGE);
    mk_label("мм; ноль — текущее положение каретки", 310, 222, 280);

    mk_label("Журнал:", 16, 254, 80);
    hLog = mk("EDIT", "", WS_BORDER | ES_MULTILINE | ES_AUTOVSCROLL | WS_VSCROLL | ES_READONLY,
              16, 274, 560, 250, ID_LOG, WS_EX_CLIENTEDGE);

    EnableWindow(bStop, FALSE);
}

static void set_initial_values(void)
{
    char tmp[64];
    snprintf(tmp, sizeof tmp, "%.2f", J.size);
    SetWindowTextA(hSize, tmp);
    snprintf(tmp, sizeof tmp, "%.2f", J.z_down);
    SetWindowTextA(hZd, tmp);
    snprintf(tmp, sizeof tmp, "%.0f", J.feed);
    SetWindowTextA(hFeed, tmp);
    snprintf(tmp, sizeof tmp, "%.2f", J.x0);
    SetWindowTextA(hX0, tmp);
    snprintf(tmp, sizeof tmp, "%.2f", J.y0);
    SetWindowTextA(hY0, tmp);
    SetWindowTextA(hText, J.text);
}

static LRESULT CALLBACK WndProc(HWND hWnd, UINT msg, WPARAM wParam, LPARAM lParam)
{
    switch (msg) {
    case WM_CREATE:
        hMain = hWnd;
        {
            char exe[MAX_PATH];
            GetModuleFileNameA(NULL, exe, sizeof exe);
            char *dot = strrchr(exe, '.');
            if (dot) *dot = 0;
            snprintf(g_ini, sizeof g_ini, "%s.ini", exe);
        }
        load_settings();
        build_ui();
        set_initial_values();
        refresh_ports();
        {
            int cnt = (int)SendMessageA(hPort, CB_GETCOUNT, 0, 0);
            if (cnt == 0)
                logmsg("Портов не видно. Подключите плоттер USB и нажмите «Обновить».");
            else
                logmsg("Порты найдены. Выберите нужный (обычно CH340 — старший COM) "
                     "и нажмите «Проверить связь».");
        }
        return 0;

    case WM_COMMAND:
        switch (LOWORD(wParam)) {
        case ID_PRINT:   start_job(0); return 0;
        case ID_TEST:    start_job(1); return 0;
        case ID_STOP:
            if (g_thread) {
                InterlockedExchange(&g_stop, 1);
                logmsg("Стоп… (текущая строка доедет)");
            }
            return 0;
        case ID_REFRESH: refresh_ports(); return 0;
        }
        return 0;

    case WM_APP_DONE:
        if (g_thread) {
            WaitForSingleObject(g_thread, 2000);
            CloseHandle(g_thread);
            g_thread = NULL;
        }
        EnableWindow(bPrint, TRUE);
        EnableWindow(bTest, TRUE);
        EnableWindow(bRefresh, TRUE);
        EnableWindow(bStop, FALSE);
        return 0;

    case WM_CLOSE:
        if (g_thread) {
            int r = MessageBoxA(hWnd, "Печать ещё идёт. Остановить и закрыть?",
                                "WordPlotter", MB_YESNO | MB_ICONQUESTION);
            if (r != IDYES) return 0;
            InterlockedExchange(&g_stop, 1);
            WaitForSingleObject(g_thread, 3000);
        }
        save_settings();
        DestroyWindow(hWnd);
        return 0;

    case WM_DESTROY:
        port_close();
        PostQuitMessage(0);
        return 0;
    }
    return DefWindowProcA(hWnd, msg, wParam, lParam);
}

int WINAPI WinMain(HINSTANCE hInst, HINSTANCE hPrev, LPSTR cmd, int show)
{
    WNDCLASSA wc;
    MSG msg;
    (void)hPrev; (void)cmd;

    SetProcessDPIAware();

    memset(&wc, 0, sizeof wc);
    wc.lpfnWndProc = WndProc;
    wc.hInstance = hInst;
    wc.hCursor = LoadCursorA(NULL, IDC_ARROW);
    wc.hbrBackground = (HBRUSH)(COLOR_BTNFACE + 1);
    wc.lpszClassName = "WordPlotterWnd";
    wc.hIcon = LoadIconA(NULL, IDI_APPLICATION);
    RegisterClassA(&wc);

    hMain = CreateWindowExA(0, "WordPlotterWnd", "WordPlotter — плоттер пишет текст",
                            WS_OVERLAPPED | WS_CAPTION | WS_SYSMENU | WS_MINIMIZEBOX,
                            CW_USEDEFAULT, CW_USEDEFAULT, 620, 580,
                            NULL, NULL, hInst, NULL);
    if (!hMain) return 1;

    ShowWindow(hMain, show);
    UpdateWindow(hMain);

    while (GetMessageA(&msg, NULL, 0, 0) > 0) {
        TranslateMessage(&msg);
        DispatchMessageA(&msg);
    }
    return 0;
}
