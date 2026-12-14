/* WordPlotter GUI — окно, поле «Текст», кнопка «Печать».
 *
 * Одна кнопка: текст -> шрифт Hershey -> G-код -> COM-порт GRBL.
 * Только Unicode-API (W-функции): русский текст одинаково выглядит при любой
 * системной кодовой странице.
 *
 * Ничего не пишет в $настройки платы.
 *
 * Шрифт: The Hershey Fonts, Dr. A. V. Hershey (NBS); формат данных — James Hurt,
 * Cognition, Inc. См. tools/gen_font.py.
 */
#define WIN32_LEAN_AND_MEAN
#define UNICODE
#define _UNICODE
#include <windows.h>
#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <stdarg.h>
#include <wchar.h>
#include <math.h>

#include "font_futural.h"
#include "font_cyrillic.h"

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
#define ID_ZU        1014
#define ID_SWAPZ     1015
#define ID_TESTUP    1016
#define ID_TESTDOWN  1017
#define ID_PENMODE   1018
#define ID_SPIN      1019
#define ID_PENUP     1020
#define ID_PENDOWN   1021
#define ID_RAW1      1022
#define ID_RAW2      1023
#define ID_RAW3      1024
#define ID_RAW4      1025
#define ID_RAW5      1026
#define ID_LOG       1012

#define WM_APP_DONE  (WM_APP + 1)

/* ------------------------------------------------------------------ состояние */

static HWND hMain, hText, hPort, hSize, hZu, hZd, hFeed, hX0, hY0, hLog;
static HWND bPrint, bTest, bRefresh, bStop, bSwapZ, bTestUp, bTestDown;
static HWND hPenMode, hSpin;
static HWND bRaw[5];
static HFONT hFont, hTitle;

static HANDLE g_thread = NULL;
static volatile LONG g_stop = 0;
static HANDLE g_port = INVALID_HANDLE_VALUE;
static wchar_t g_ini[MAX_PATH];

typedef struct {
    char  port[32];
    char  text[4096];
    double size, z_down, z_up, feed, x0, y0;
    int    pen_mode;      /* 0 = Z-ось, 1 = M3 вниз / M5 вверх, 2 = наоборот */
    double spin;          /* S для M3/M4 */
} Job;

/* произвольная команда для диагностики (режим 4) */
static char g_raw[64];

static Job J;

/* ------------------------------------------------------------------ utf-8 <-> wide */

static void u8_to_w(const char *s, wchar_t *out, int n)
{
    if (n <= 0) return;
    int w = MultiByteToWideChar(CP_UTF8, 0, s, -1, out, n);
    if (w <= 0) { out[0] = 0; }
    out[n - 1] = 0;
}

static void w_to_u8(const wchar_t *w, char *out, int n)
{
    if (n <= 0) return;
    int r = WideCharToMultiByte(CP_UTF8, 0, w, -1, out, n, NULL, NULL);
    if (r <= 0) out[0] = 0;
    out[n - 1] = 0;
}

/* ------------------------------------------------------------------ лог */

static void log_append_w(const wchar_t *s)
{
    int len = GetWindowTextLengthW(hLog);
    SendMessageW(hLog, EM_SETREADONLY, FALSE, 0);
    if (len > 200000) {
        SendMessageW(hLog, EM_SETSEL, 0, len / 2);
        SendMessageW(hLog, EM_REPLACESEL, FALSE, (LPARAM)L"");
    }
    len = GetWindowTextLengthW(hLog);
    SendMessageW(hLog, EM_SETSEL, len, len);
    SendMessageW(hLog, EM_REPLACESEL, FALSE, (LPARAM)s);
    SendMessageW(hLog, EM_SCROLLCARET, 0, 0);
    SendMessageW(hLog, EM_SETREADONLY, TRUE, 0);
}

/* Строка журнала: формат — wide, аргументы %s — тоже wide. */
static void logmsg(const wchar_t *fmt, ...)
{
    wchar_t buf[2048];
    va_list ap;
    va_start(ap, fmt);
    vswprintf(buf, 2048, fmt, ap);
    va_end(ap);
    log_append_w(buf);
    log_append_w(L"\r\n");
}

/* То же, но с ASCII/UTF-8 аргументом (номера строк G-кода, имена портов). */
static void logmsg_u8(const wchar_t *prefix, const char *u8)
{
    wchar_t w[512];
    u8_to_w(u8, w, 512);
    logmsg(L"%ls%ls", prefix, w);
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
            char *p = strstr(acc, "ok") + 2;
            while (*p == '\r' || *p == '\n' || *p == ' ') p++;
            memmove(acc, p, strlen(p) + 1);
            len = strlen(acc);
            return 1;
        }
        if (strstr(acc, "error") || strstr(acc, "ALARM")) {
            char *nl = strpbrk(acc, "\r\n");
            if (nl) *nl = 0;
            logmsg_u8(L"плата: ", acc);
            len = 0;
            acc[0] = 0;
            return 0;
        }
        if (len > sizeof acc - 2) { len = 0; acc[0] = 0; }
    }
    return -1;
}

static char g_last[8192];

static int emit_capture(const char *cmd)
{
    char buf[300];
    DWORD wrote = 0, got = 0;
    size_t len = 0;
    DWORD start;

    if (g_stop) return -1;
    logmsg_u8(L"  ", cmd);
    snprintf(buf, sizeof buf, "%s\n", cmd);
    if (!WriteFile(g_port, buf, (DWORD)strlen(buf), &wrote, NULL)) return 0;
    g_last[0] = 0;
    start = GetTickCount();
    while (GetTickCount() - start < 5000) {
        if (g_stop) return -1;
        if (!ReadFile(g_port, g_last + len, (DWORD)(sizeof g_last - len - 1), &got, NULL) || got == 0)
            continue;
        len += got;
        g_last[len] = 0;
        if (strstr(g_last, "ok")) return 1;
        if (strstr(g_last, "error")) return 0;
    }
    return -1;
}

/* Печатает в журнал интересные параметры из $$ */
static void log_settings_from_last(void)
{
    const char *keys[] = { "$1=", "$3=", "$32=", "$30=", "$31=", "$110=", "$111=", "$112=" };
    char *line = g_last;
    while (line && *line) {
        char *nl = strchr(line, '\n');
        if (nl) *nl = 0;
        for (size_t i = 0; i < sizeof keys / sizeof keys[0]; i++) {
            if (!strncmp(line, keys[i], strlen(keys[i]))) {
                logmsg_u8(L"  настройка: ", line);
                break;
            }
        }
        if (!nl) break;
        line = nl + 1;
    }
}

static int emit_line(const char *line)
{
    char buf[300];
    DWORD wrote = 0;

    if (g_stop) return -1;
    logmsg_u8(L"  ", line);
    snprintf(buf, sizeof buf, "%s\n", line);
    if (!WriteFile(g_port, buf, (DWORD)strlen(buf), &wrote, NULL))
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
    if (RegOpenKeyExW(HKEY_LOCAL_MACHINE, L"HARDWARE\\DEVICEMAP\\SERIALCOMM",
                      0, KEY_READ, &key) != ERROR_SUCCESS)
        return 0;
    for (DWORD i = 0; n < maxn; i++) {
        wchar_t value[256];
        BYTE data[64];
        DWORD vlen = 256, dlen = sizeof data, type = 0;
        if (RegEnumValueW(key, i, value, &vlen, NULL, &type, data, &dlen) != ERROR_SUCCESS)
            break;
        if (type == REG_SZ && dlen > 1)
            w_to_u8((const wchar_t *)data, names[n++], 32);
    }
    RegCloseKey(key);
    return n;
}

static void port_name_from_ui(char *buf, int n)
{
    int sel = (int)SendMessageW(hPort, CB_GETCURSEL, 0, 0);
    buf[0] = 0;
    if (sel < 0) return;
    wchar_t w[64];
    SendMessageW(hPort, CB_GETLBTEXT, sel, (LPARAM)w);
    w_to_u8(w, buf, n);
}

static void refresh_ports(void)
{
    char names[32][32];
    int n = collect_ports(names, 32);
    char keep[32] = { 0 };

    port_name_from_ui(keep, sizeof keep);
    SendMessageW(hPort, CB_RESETCONTENT, 0, 0);

    for (int i = 0; i < n; i++) {
        wchar_t w[64];
        u8_to_w(names[i], w, 64);
        SendMessageW(hPort, CB_ADDSTRING, 0, (LPARAM)w);
    }
    if (n == 0) {
        for (int i = 1; i <= 8; i++) {
            wchar_t w[16];
            swprintf(w, 16, L"COM%d", i);
            SendMessageW(hPort, CB_ADDSTRING, 0, (LPARAM)w);
        }
    }

    int idx = -1;
    int cnt = (int)SendMessageW(hPort, CB_GETCOUNT, 0, 0);
    for (int i = 0; i < cnt && keep[0]; i++) {
        char tmp[32];
        wchar_t w[64];
        SendMessageW(hPort, CB_GETLBTEXT, i, (LPARAM)w);
        w_to_u8(w, tmp, sizeof tmp);
        if (!strcmp(tmp, keep)) { idx = i; break; }
    }
    if (idx < 0 && cnt > 0)
        idx = cnt - 1;               /* CH340 обычно получает старший номер */
    if (idx >= 0)
        SendMessageW(hPort, CB_SETCURSEL, idx, 0);
}

/* ------------------------------------------------------------------ кириллица */

/* Декодирует один UTF-8 символ. 0 = не UTF-8 (тогда байт трактуется как Windows-1251). */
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

/* Юникод кириллицы -> код глифа в кириллическом шрифте Hershey; -1 = нет глифа */
static int cyr_glyph(unsigned cp)
{
    static const signed char map[64] = {
        65, 66, 86, 71, 68, 91, 72, 90, 69, 73, 75, 76, 77, 78, 79, 80,   /* А..П */
        82, 83, 84, 89, 70, 88, 37, 74, 81, 87, 93, 36, 95, 67, 85, 94,   /* Р..Я */
        97, 98, 118, 103, 100, 123, 104, 122, 105, 101, 107, 108, 109, 110, 111, 112, /* а..п */
        114, 115, 116, 121, 102, 120, 96, 106, 113, 119, 124, 38, 126, 99, 117, 125  /* р..я */
    };
    if (cp >= 0x410 && cp <= 0x44F) return map[cp - 0x410];
    if (cp == 0x401) return 91;    /* Ё — как Е, точки дорисуем */
    if (cp == 0x451) return 123;   /* ё — как е */
    return -1;
}

/* ------------------------------------------------------------------ рисование */

static double g_px, g_py;
static int g_pen_down;

static void pen_cmd(int up)
{
    if (J.pen_mode == 0) {
        emitf("G1 Z%.3f F%.0f", up ? J.z_up : J.z_down, 3000.0);
        return;
    }
    if (J.pen_mode == 1) {                 /* вниз: M3 S.., вверх: M5 */
        if (up) emit_line("M5");
        else    emitf("M3 S%.0f", J.spin);
        return;
    }
    /* pen_mode == 2: наоборот — вниз M5, вверх M3 S.. */
    if (up) emitf("M3 S%.0f", J.spin);
    else    emit_line("M5");
}

static void pen_up(void)
{
    if (g_pen_down) { pen_cmd(1); g_pen_down = 0; }
}

static void pen_down(void)
{
    if (!g_pen_down) { pen_cmd(0); g_pen_down = 1; }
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

static double draw_glyph(const signed char *widths, const unsigned short *offsets,
                         const signed char *data, int code, double x, double y)
{
    int idx = code - FONT_FIRST;                  /* оба шрифта: 32..126 */
    double scale = J.size / (double)FONT_CAP;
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

/* Ширина символа в мм (с просветом) — нужна для переносов строк */
static double adv_cp(unsigned cp, double unit, double gap)
{
    if (cp == ' ') return 16.0 * unit + gap;
    if (cp >= FONT_FIRST && cp <= FONT_LAST)
        return FONT_WIDTHS[cp - FONT_FIRST] * unit + gap;
    int g = cyr_glyph(cp);
    if (g >= 0) return CYR_WIDTHS[g - FONT_FIRST] * unit + gap;
    return 0;
}

/* Рисует один символ; возвращает сдвиг по X в мм */
static double draw_cp(unsigned cp, double x, double y)
{
    double gap = 0.12 * J.size;

    if (cp >= FONT_FIRST && cp <= FONT_LAST)
        return draw_glyph(FONT_WIDTHS, FONT_OFFSETS, FONT_DATA, (int)cp, x, y) + gap;

    int g = cyr_glyph(cp);
    if (g < 0) return 0;
    double w = draw_glyph(CYR_WIDTHS, CYR_OFFSETS, CYR_DATA, g, x, y);

    if (cp == 0x401 || cp == 0x451) {          /* точки над Ё/ё */
        double scale = J.size / (double)FONT_CAP;
        double top = y + (0 - FONT_BASE) * scale;   /* выше заглавной */
        double yy = top - 0.35 * J.size;
        double x1 = x + w * 0.3, x2 = x + w * 0.65;
        double d = 0.06 * J.size + 0.15;
        travel(x1 - d, yy); draw_to(x1 + d, yy);
        travel(x2 - d, yy); draw_to(x2 + d, yy);
    }
    return w + gap;
}

static void plot_text(const char *utf8)
{
    double unit = J.size / (double)FONT_CAP;
    double gap = 0.12 * J.size;
    double space_w = 16.0 * unit + gap;
    double width = 180.0;
    double x = J.x0, y = J.y0, line_h = J.size * 1.9;
    int line_started = 0;
    const unsigned char *s = (const unsigned char *)utf8;

    while (*s && !g_stop) {
        if (*s == '\n' || *s == '\r') {
            while (*s == '\n' || *s == '\r') s++;
            x = J.x0; y += line_h; line_started = 0;
            continue;
        }
        if (*s == ' ') { s++; continue; }

        /* границы слова и его ширина */
        const unsigned char *w = s;
        double wmm = 0;
        while (*w && *w != ' ' && *w != '\n' && *w != '\r') {
            unsigned cp; int n = utf8_next(w, &cp);
            if (n == 0) { cp = cp1251_to_uni(*w); n = 1; }
            wmm += adv_cp(cp, unit, gap);
            w += n;
        }

        if (line_started) {
            if (x + space_w + wmm > J.x0 + width) { x = J.x0; y += line_h; }
            else x += space_w;
        }

        while (s < w && !g_stop) {
            unsigned cp; int n = utf8_next(s, &cp);
            if (n == 0) { cp = cp1251_to_uni(*s); n = 1; }
            s += n;
            x += draw_cp(cp, x, y);
        }
        line_started = 1;
    }
}

/* ------------------------------------------------------------------ рабочий поток */

static DWORD WINAPI worker(LPVOID param)
{
    int mode = (int)(INT_PTR)param;   /* 0 = печать, 1 = проверка связи, 2 = перо вверх, 3 = перо вниз */
    char port[32];

    snprintf(port, sizeof port, "%s", J.port);
    if (!port[0]) {
        logmsg(L"Не выбран COM-порт. Подключите плоттер и нажмите «Обновить».");
        PostMessageW(hMain, WM_APP_DONE, 0, 0);
        return 0;
    }

    {
        wchar_t wport[64];
        u8_to_w(port, wport, 64);
        logmsg(L"=== %ls, 115200 8N1", wport);
    }
    if (!port_open(port)) {
        {
            wchar_t wport[64];
            u8_to_w(port, wport, 64);
            logmsg(L"Не удалось открыть %ls. Порт занят другой программой?", wport);
        }
        PostMessageW(hMain, WM_APP_DONE, 0, 0);
        return 0;
    }

    Sleep(2000);              /* Arduino на плате перезагружается при открытии порта */
    port_drain();

    /* Проверка связи: $I — только чтение, плату не меняет. */
    {
        int r = emit_line("$I");
        if (r == -1) {
            logmsg(L"Плата молчит. Это точно тот порт? Проверьте кабель, номер COM-порта "
                   L"и что порт не занят другой программой.");
            port_close();
            PostMessageW(hMain, WM_APP_DONE, 0, 0);
            return 0;
        }
        if (r == 0)
            logmsg(L"Порт открыт, но на $I плата ответила ошибкой "
                   L"(возможно, старый GRBL 0.9). Продолжаем.");
        else
            logmsg(L"Плата ответила.");
    }

    if (mode == 1) {
        logmsg(L"Проверка связи пройдена. Читаю настройки платы ($$, только чтение):");
        if (emit_capture("$$") >= 0)
            log_settings_from_last();
        logmsg(L"Подсказка: перо на соленоиде требует $32=0 (режим шпинделя). "
               L"Если перо не двигается от Z — выберите режим соленоида и проверьте M3/M5.");
        port_close();
        PostMessageW(hMain, WM_APP_DONE, 0, 0);
        return 0;
    }
    if (mode == 2 || mode == 3) {
        int up = (mode == 2);
        emit_line("G21");
        emit_line("G90");
        if (J.pen_mode == 0)
            logmsg(L"Перо %ls: G1 Z%.2f", up ? L"вверх" : L"вниз", up ? J.z_up : J.z_down);
        else if (J.pen_mode == 1)
            logmsg(L"Перо %ls: %ls", up ? L"вверх" : L"вниз", up ? L"M5" : L"M3 S..");
        else
            logmsg(L"Перо %ls: %ls", up ? L"вверх" : L"вниз", up ? L"M3 S.." : L"M5");
        pen_cmd(up);
        port_close();
        PostMessageW(hMain, WM_APP_DONE, 0, 0);
        return 0;
    }
    if (mode == 4) {
        emit_line("G21");
        emit_line("G90");
        {
            wchar_t wraw[64];
            u8_to_w(g_raw, wraw, 64);
            logmsg(L"Диагностика: отправляю «%ls»", wraw);
        }
        emit_line(g_raw);
        logmsg(L"Отправлено. Посмотрите, что сделало перо.");
        port_close();
        PostMessageW(hMain, WM_APP_DONE, 0, 0);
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
    /* поднять перо тем способом, который выбран */
    if (J.pen_mode == 0) {
        if (emitf("G0 Z%.3f F3000", J.z_up) != 1)
            logmsg(L"Внимание: подъём пера (Z %.2f) не подтверждён платой — "
                   L"перо может чертить между буквами.", J.z_up);
    } else if (J.pen_mode == 1) {
        emit_line("M5");
    } else {
        emitf("M3 S%.0f", J.spin);
    }
    if (g_stop) goto finish;
    emitf("G0 X%.3f Y%.3f F4000", J.x0, J.y0);
    if (g_stop) goto finish;

    g_px = J.x0;
    g_py = J.y0;
    g_pen_down = 0;

    {
        wchar_t wtext[4096];
        u8_to_w(J.text, wtext, 4096);
        logmsg(L"Пишем: %ls", wtext);
        plot_text(J.text);
    }

    pen_up();
    emitf("G0 X%.3f Y%.3f F4000", J.x0, J.y0);

finish:
    port_close();
    if (g_stop)
        logmsg(L"Остановлено пользователем.");
    else
        logmsg(L"Готово.");
    PostMessageW(hMain, WM_APP_DONE, 0, 0);
    return 0;
}

/* ------------------------------------------------------------------ настройки */

static double get_double(HWND h, double def)
{
    wchar_t buf[64];
    GetWindowTextW(h, buf, 64);
    wchar_t *end = NULL;
    double v = wcstod(buf, &end);
    if (end == buf) return def;
    return v;
}

static void ini_get(const wchar_t *key, const wchar_t *def, wchar_t *out, DWORD n)
{
    GetPrivateProfileStringW(L"plotter2", key, def, out, n, g_ini);
}

static double ini_get_double(const wchar_t *key, const wchar_t *def)
{
    wchar_t buf[64];
    ini_get(key, def, buf, 64);
    return _wtof(buf);
}

static void load_settings(void)
{
    wchar_t buf[64];

    ini_get(L"port", L"", buf, 64);
    w_to_u8(buf, J.port, sizeof J.port);

    J.size = ini_get_double(L"size", L"11.5");   /* 10 мм + 15% */
    J.z_down = ini_get_double(L"zd", L"0");     /* перо опущено (касается бумаги) */
    J.z_up = ini_get_double(L"zu", L"-5");      /* перо поднято: в минус! */
    J.feed = ini_get_double(L"feed", L"1500");
    J.x0 = ini_get_double(L"x0", L"10");
    J.y0 = ini_get_double(L"y0", L"10");
    J.pen_mode = (int)ini_get_double(L"penmode", L"0");
    J.spin = ini_get_double(L"spin", L"1000");
    if (J.pen_mode < 0 || J.pen_mode > 2) J.pen_mode = 0;
    if (J.spin <= 0) J.spin = 1000;

    if (J.size <= 0) J.size = 10;
    if (J.feed <= 0) J.feed = 1500;
}

static void ini_put_double(const wchar_t *key, double v)
{
    wchar_t buf[64];
    swprintf(buf, 64, L"%.2f", v);
    WritePrivateProfileStringW(L"plotter2", key, buf, g_ini);
}

static void save_settings(void)
{
    char port[32];
    wchar_t wport[64];

    port_name_from_ui(port, sizeof port);
    u8_to_w(port, wport, 64);
    WritePrivateProfileStringW(L"plotter2", L"port", wport, g_ini);
    ini_put_double(L"size", get_double(hSize, 11.5));
    ini_put_double(L"zd", get_double(hZd, 0));
    ini_put_double(L"zu", get_double(hZu, -5));
    ini_put_double(L"feed", get_double(hFeed, 1500));
    ini_put_double(L"x0", get_double(hX0, 10));
    ini_put_double(L"penmode", (double)SendMessageW(hPenMode, CB_GETCURSEL, 0, 0));
    ini_put_double(L"spin", get_double(hSpin, 1000));
    ini_put_double(L"y0", get_double(hY0, 10));
}

/* ------------------------------------------------------------------ запуск задания */

static void start_job(int mode)
{
    if (g_thread) return;

    {
        int len = GetWindowTextLengthW(hText);
        wchar_t *w = malloc((size_t)(len + 1) * sizeof(wchar_t));
        if (!w) return;
        GetWindowTextW(hText, w, len + 1);
        w_to_u8(w, J.text, sizeof J.text);
        free(w);
    }
    if (mode == 0 && !J.text[0]) {
        MessageBoxW(hMain, L"Сначала введите текст.", L"WordPlotter",
                    MB_OK | MB_ICONINFORMATION);
        SetFocus(hText);
        return;
    }

    port_name_from_ui(J.port, sizeof J.port);
    J.size = get_double(hSize, 11.5);
    J.z_up = get_double(hZu, -5);
    J.z_down = get_double(hZd, 0);
    J.feed = get_double(hFeed, 1500);
    J.x0 = get_double(hX0, 10);
    J.y0 = get_double(hY0, 10);
    {
        int sel = (int)SendMessageW(hPenMode, CB_GETCURSEL, 0, 0);
        if (sel >= 0) J.pen_mode = sel;
    }
    J.spin = get_double(hSpin, 1000);
    if (J.size <= 0 || J.feed <= 0) {
        MessageBoxW(hMain, L"Проверьте «Высота» и «Подача» — числа должны быть больше нуля.",
                    L"WordPlotter", MB_OK | MB_ICONWARNING);
        return;
    }
    if (!J.port[0]) {
        MessageBoxW(hMain, L"Не выбран COM-порт. Подключите плоттер и нажмите «Обновить».",
                    L"WordPlotter", MB_OK | MB_ICONWARNING);
        return;
    }

    save_settings();

    g_stop = 0;
    EnableWindow(bPrint, FALSE);
    EnableWindow(bTest, FALSE);
    EnableWindow(bRefresh, FALSE);
    EnableWindow(bTestUp, FALSE);
    EnableWindow(bTestDown, FALSE);
    EnableWindow(hPenMode, FALSE);
    for (int i = 0; i < 5; i++) EnableWindow(bRaw[i], FALSE);
    EnableWindow(bStop, TRUE);
    log_append_w(L"\r\n");
    g_thread = CreateThread(NULL, 0, worker, (LPVOID)(INT_PTR)mode, 0, NULL);
    if (!g_thread) {
        logmsg(L"Не удалось создать рабочий поток.");
        EnableWindow(bPrint, TRUE);
        EnableWindow(bTest, TRUE);
        EnableWindow(bRefresh, TRUE);
        EnableWindow(bTestUp, TRUE);
        EnableWindow(bTestDown, TRUE);
        EnableWindow(hPenMode, TRUE);
        for (int i = 0; i < 5; i++) EnableWindow(bRaw[i], TRUE);
        EnableWindow(bStop, FALSE);
    }
}

/* ------------------------------------------------------------------ интерфейс */

static HWND mk(const wchar_t *cls, const wchar_t *txt, DWORD style, int x, int y,
               int w, int h, int id, DWORD exstyle)
{
    HWND hWnd = CreateWindowExW(exstyle, cls, txt, WS_CHILD | WS_VISIBLE | style,
                                x, y, w, h, hMain, (HMENU)(INT_PTR)id,
                                GetModuleHandleW(NULL), NULL);
    SendMessageW(hWnd, WM_SETFONT, (WPARAM)hFont, TRUE);
    return hWnd;
}

static HWND mk_label(const wchar_t *txt, int x, int y, int w)
{
    return mk(L"STATIC", txt, SS_LEFT, x, y, w, 18, 0, 0);
}

static void build_ui(void)
{
    hFont = CreateFontW(-17, 0, 0, 0, FW_NORMAL, 0, 0, 0, DEFAULT_CHARSET,
                        OUT_DEFAULT_PRECIS, CLIP_DEFAULT_PRECIS, CLEARTYPE_QUALITY,
                        DEFAULT_PITCH | FF_SWISS, L"Segoe UI");
    hTitle = CreateFontW(-25, 0, 0, 0, FW_SEMIBOLD, 0, 0, 0, DEFAULT_CHARSET,
                         OUT_DEFAULT_PRECIS, CLIP_DEFAULT_PRECIS, CLEARTYPE_QUALITY,
                         DEFAULT_PITCH | FF_SWISS, L"Segoe UI");

    HWND t = mk_label(L"WordPlotter 2.4 — введите текст и нажмите «Печать»", 16, 12, 560);
    SendMessageW(t, WM_SETFONT, (WPARAM)hTitle, TRUE);

    mk_label(L"Текст (русский и латиница — настоящими буквами):", 16, 50, 600);
    hText = mk(L"EDIT", L"", WS_BORDER | ES_MULTILINE | ES_AUTOVSCROLL | WS_VSCROLL | ES_WANTRETURN,
               16, 74, 660, 84, ID_TEXT, WS_EX_CLIENTEDGE);

    /* --- порт и кнопки --- */
    mk_label(L"Порт:", 16, 176, 48);
    hPort = mk(L"COMBOBOX", L"", CBS_DROPDOWNLIST | WS_VSCROLL, 70, 172, 150, 240, ID_PORT, 0);
    bRefresh = mk(L"BUTTON", L"Обновить", BS_PUSHBUTTON, 232, 171, 96, 30, ID_REFRESH, 0);
    bTest = mk(L"BUTTON", L"Проверить связь", BS_PUSHBUTTON, 336, 171, 142, 30, ID_TEST, 0);
    bPrint = mk(L"BUTTON", L"Печать", BS_DEFPUSHBUTTON, 490, 171, 186, 44, ID_PRINT, 0);
    bStop = mk(L"BUTTON", L"Стоп", BS_PUSHBUTTON, 490, 221, 186, 28, ID_STOP, 0);

    /* --- высоты пера --- */
    mk_label(L"Высота, мм:", 16, 226, 100);
    hSize = mk(L"EDIT", L"11", WS_BORDER | ES_RIGHT, 120, 223, 62, 28, ID_SIZE, WS_EX_CLIENTEDGE);
    mk_label(L"Перо вверх:", 196, 226, 96);
    hZu = mk(L"EDIT", L"-5", WS_BORDER | ES_RIGHT, 296, 223, 56, 28, ID_ZU, WS_EX_CLIENTEDGE);
    mk_label(L"Перо вниз:", 364, 226, 90);
    hZd = mk(L"EDIT", L"0", WS_BORDER | ES_RIGHT, 458, 223, 56, 28, ID_ZD, WS_EX_CLIENTEDGE);
    bSwapZ = mk(L"BUTTON", L"Z ↑↓", BS_PUSHBUTTON, 522, 223, 60, 28, ID_SWAPZ, 0);

    /* --- чем управляется перо --- */
    mk_label(L"Перо управляется:", 16, 262, 130);
    hPenMode = mk(L"COMBOBOX", L"", CBS_DROPDOWNLIST | WS_VSCROLL, 152, 258, 380, 240, ID_PENMODE, 0);
    SendMessageW(hPenMode, CB_ADDSTRING, 0, (LPARAM)L"осью Z — G0/G1 Z (как в оригинале)");
    SendMessageW(hPenMode, CB_ADDSTRING, 0, (LPARAM)L"соленоид: вниз M3 S…, вверх M5");
    SendMessageW(hPenMode, CB_ADDSTRING, 0, (LPARAM)L"соленоид наоборот: вниз M5, вверх M3 S…");
    mk_label(L"S:", 542, 262, 24);
    hSpin = mk(L"EDIT", L"1000", WS_BORDER | ES_RIGHT, 566, 258, 110, 28, ID_SPIN, WS_EX_CLIENTEDGE);

    /* --- проверка пера --- */
    bTestUp = mk(L"BUTTON", L"▲ Перо вверх (проверить)", BS_PUSHBUTTON, 16, 294, 216, 32, ID_TESTUP, 0);
    bTestDown = mk(L"BUTTON", L"▼ Перо вниз (проверить)", BS_PUSHBUTTON, 240, 294, 216, 32, ID_TESTDOWN, 0);
    mk_label(L"нажмите по очереди — перо должно подняться и опуститься", 16, 330, 480);

    /* --- подача и начало --- */
    mk_label(L"Подача:", 16, 362, 70);
    hFeed = mk(L"EDIT", L"1500", WS_BORDER | ES_RIGHT, 92, 359, 70, 28, ID_FEED, WS_EX_CLIENTEDGE);
    mk_label(L"Начало X:", 180, 362, 84);
    hX0 = mk(L"EDIT", L"10", WS_BORDER | ES_RIGHT, 268, 359, 70, 28, ID_X0, WS_EX_CLIENTEDGE);
    mk_label(L"Начало Y:", 352, 362, 84);
    hY0 = mk(L"EDIT", L"10", WS_BORDER | ES_RIGHT, 440, 359, 70, 28, ID_Y0, WS_EX_CLIENTEDGE);

    /* --- диагностика: одиночные команды --- */
    mk_label(L"Диагностика пера — нажмите по одной и смотрите на перо:", 16, 396, 520);
    bRaw[0] = mk(L"BUTTON", L"M3 S1000", BS_PUSHBUTTON, 16, 420, 120, 30, ID_RAW1, 0);
    bRaw[1] = mk(L"BUTTON", L"M5", BS_PUSHBUTTON, 144, 420, 80, 30, ID_RAW2, 0);
    bRaw[2] = mk(L"BUTTON", L"M4 S1000", BS_PUSHBUTTON, 232, 420, 120, 30, ID_RAW3, 0);
    bRaw[3] = mk(L"BUTTON", L"G0 Z-5", BS_PUSHBUTTON, 360, 420, 110, 30, ID_RAW4, 0);
    bRaw[4] = mk(L"BUTTON", L"G0 Z0", BS_PUSHBUTTON, 478, 420, 110, 30, ID_RAW5, 0);

    /* --- журнал --- */
    mk_label(L"Журнал:", 16, 458, 90);
    hLog = mk(L"EDIT", L"", WS_BORDER | ES_MULTILINE | ES_AUTOVSCROLL | WS_VSCROLL | ES_READONLY,
              16, 482, 660, 250, ID_LOG, WS_EX_CLIENTEDGE);

    EnableWindow(bStop, FALSE);
}

static void set_initial_values(void)
{
    wchar_t tmp[64];
    swprintf(tmp, 64, L"%.2f", J.size);
    SetWindowTextW(hSize, tmp);
    swprintf(tmp, 64, L"%.2f", J.z_up);
    SetWindowTextW(hZu, tmp);
    swprintf(tmp, 64, L"%.2f", J.z_down);
    SetWindowTextW(hZd, tmp);
    swprintf(tmp, 64, L"%.0f", J.feed);
    SetWindowTextW(hFeed, tmp);
    swprintf(tmp, 64, L"%.2f", J.x0);
    SetWindowTextW(hX0, tmp);
    swprintf(tmp, 64, L"%.2f", J.y0);
    SetWindowTextW(hY0, tmp);
    swprintf(tmp, 64, L"%.0f", J.spin);
    SetWindowTextW(hSpin, tmp);
    SendMessageW(hPenMode, CB_SETCURSEL, J.pen_mode, 0);
}

static LRESULT CALLBACK WndProc(HWND hWnd, UINT msg, WPARAM wParam, LPARAM lParam)
{
    switch (msg) {
    case WM_CREATE:
        hMain = hWnd;
        {
            wchar_t exe[MAX_PATH];
            GetModuleFileNameW(NULL, exe, MAX_PATH);
            wchar_t *dot = wcsrchr(exe, L'.');
            if (dot) *dot = 0;
            swprintf(g_ini, MAX_PATH, L"%ls.ini", exe);
        }
        load_settings();
        build_ui();
        set_initial_values();
        refresh_ports();
        if ((int)SendMessageW(hPort, CB_GETCOUNT, 0, 0) == 0)
            logmsg(L"Портов не видно. Подключите плоттер USB и нажмите «Обновить».");
        else
            logmsg(L"Порты найдены. Выберите нужный (обычно CH340 — старший COM) "
                   L"и нажмите «Проверить связь».");
        logmsg(L"WordPlotter 2.4 (Unicode). Русский и латинский текст пишутся настоящими буквами. "
                   L"Если перо не отрывается от бумаги — переключите «Перо управляется» "
                   L"на соленоид (M3/M5) и проверьте кнопками.");
        return 0;

    case WM_COMMAND:
        switch (LOWORD(wParam)) {
        case ID_PRINT:   start_job(0); return 0;
        case ID_TEST:    start_job(1); return 0;
        case ID_TESTUP:  start_job(2); return 0;
        case ID_TESTDOWN:start_job(3); return 0;
        case ID_RAW1: snprintf(g_raw, sizeof g_raw, "M3 S%.0f", get_double(hSpin, 1000)); start_job(4); return 0;
        case ID_RAW2: snprintf(g_raw, sizeof g_raw, "M5"); start_job(4); return 0;
        case ID_RAW3: snprintf(g_raw, sizeof g_raw, "M4 S%.0f", get_double(hSpin, 1000)); start_job(4); return 0;
        case ID_RAW4: snprintf(g_raw, sizeof g_raw, "G0 Z%.2f", J.z_up); start_job(4); return 0;
        case ID_RAW5: snprintf(g_raw, sizeof g_raw, "G0 Z%.2f", J.z_down); start_job(4); return 0;
        case ID_STOP:
            if (g_thread) {
                InterlockedExchange(&g_stop, 1);
                logmsg(L"Стоп… (текущая строка доедет)");
            }
            return 0;
        case ID_REFRESH: refresh_ports(); return 0;
        case ID_SWAPZ: {
            wchar_t zu[32], zd[32];
            GetWindowTextW(hZu, zu, 32);
            GetWindowTextW(hZd, zd, 32);
            SetWindowTextW(hZu, zd);
            SetWindowTextW(hZd, zu);
            return 0;
        }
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
        EnableWindow(bTestUp, TRUE);
        EnableWindow(bTestDown, TRUE);
        EnableWindow(hPenMode, TRUE);
        for (int i = 0; i < 5; i++) EnableWindow(bRaw[i], TRUE);
        EnableWindow(bStop, FALSE);
        return 0;

    case WM_CLOSE:
        if (g_thread) {
            int r = MessageBoxW(hWnd, L"Печать ещё идёт. Остановить и закрыть?",
                                L"WordPlotter", MB_YESNO | MB_ICONQUESTION);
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
    return DefWindowProcW(hWnd, msg, wParam, lParam);
}

int WINAPI WinMain(HINSTANCE hInst, HINSTANCE hPrev, LPSTR cmd, int show)
{
    WNDCLASSW wc;
    MSG msg;
    (void)hPrev; (void)cmd;

    SetProcessDPIAware();

    memset(&wc, 0, sizeof wc);
    wc.lpfnWndProc = WndProc;
    wc.hInstance = hInst;
    wc.hCursor = LoadCursorW(NULL, IDC_ARROW);
    wc.hbrBackground = (HBRUSH)(COLOR_BTNFACE + 1);
    wc.lpszClassName = L"WordPlotterWnd";
    wc.hIcon = LoadIconW(NULL, (LPCWSTR)IDI_APPLICATION);
    RegisterClassW(&wc);

    hMain = CreateWindowExW(0, L"WordPlotterWnd", L"WordPlotter 2.4 — плоттер пишет текст",
                            WS_OVERLAPPED | WS_CAPTION | WS_SYSMENU | WS_MINIMIZEBOX,
                            CW_USEDEFAULT, CW_USEDEFAULT, 720, 800,
                            NULL, NULL, hInst, NULL);
    if (!hMain) return 1;

    ShowWindow(hMain, show);
    UpdateWindow(hMain);

    while (GetMessageW(&msg, NULL, 0, 0) > 0) {
        TranslateMessage(&msg);
        DispatchMessageW(&msg);
    }
    return 0;
}
