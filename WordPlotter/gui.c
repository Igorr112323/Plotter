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
#include "font_cyr_simplex.h"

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

static HWND hMain, hText, hPort, hLog;
static HWND bPrint;
static HFONT hFont, hTitle;

static HANDLE g_thread = NULL;
static volatile LONG g_stop = 0;
static HANDLE g_port = INVALID_HANDLE_VALUE;
static wchar_t g_ini[MAX_PATH];

typedef struct {
    char  port[32];
    char  text[4096];
    double size, lift, press, zfeed, zfeed_down, feed, x0, y0;
    int    pen_mode;      /* 0 = Z-ось, 1 = M3 вниз / M5 вверх, 2 = наоборот */
    double spin;          /* S для M3/M4 */
    double settle;        /* пауза после подъёма/опускания пера, с */
    int    spring;        /* (оставлено для совместимости ini) */
    int    invert;        /* 1 = направление хода Z поменять местами */
    int    spring_mode;   /* 1 = пружинный возврат: вверх = отпустить моторы + G92 Z0 */
    int    force_release; /* 1 = гасить моторы через M18 при подъёме (если $1=255) */
    double home;          /* мм «доводки» до упора при поиске нуля Z; 0 = не искать */
    double extra;         /* запас хода вверх сверх прижима — гарантия верхнего упора */
    int    setidle;       /* 1 = на время работы включить $1=255 (моторы держат всегда) */
    int    holdmotors;    /* 1 = ставить $1=255 в режиме 3 (моторы держат каретку) */
} Job;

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

/* Журнал пишется и в файл WordPlotter2.log рядом с программой — его можно
 * просто переслать, если что-то не работает. */
static void log_to_file(const wchar_t *s)
{
    static FILE *f = NULL;
    static int tried = 0;
    if (!tried) {
        tried = 1;
        wchar_t path[MAX_PATH];
        wcscpy(path, g_ini);
        wchar_t *dot = wcsrchr(path, L'.');
        if (dot) wcscpy(dot, L".log");
        else wcscat(path, L".log");
        f = _wfopen(path, L"ab");
    }
    if (!f) return;
    {
        char buf[2048];
        int n = WideCharToMultiByte(CP_UTF8, 0, s, -1, buf, sizeof buf, NULL, NULL);
        if (n > 1) fwrite(buf, 1, (size_t)(n - 1), f);
        fflush(f);
    }
}

static void log_append_w(const wchar_t *s)
{
    log_to_file(s);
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

/* Печатает в журнал всё, что ответила плата на $$, и разбирает главное */
static double setting_value(const char *key)
{
    const char *p = strstr(g_last, key);
    if (!p) return -1;
    p += strlen(key);
    return atof(p);
}

static double g_idle_ms = -1;   /* $1 из $$: через сколько мс плата отпускает моторы */

static void log_settings_from_last(void)
{
    logmsg(L"Настройки платы (ответ на $$):");
    char *line = g_last;
    while (line && *line) {
        char *nl = strchr(line, '\n');
        if (nl) *nl = 0;
        if (line[0] == '$' && strchr(line, '='))
            logmsg_u8(L"  ", line);
        if (!nl) break;
        line = nl + 1;
    }

    {
        double z_steps = setting_value("$102=");
        double z_rate  = setting_value("$112=");
        double idle    = setting_value("$1=");
        if (z_steps == 0)
            logmsg(L"ВЫВОД: $102=0 — шагов на мм по Z ноль, ось Z на плате не настроена, "
                   L"команды Z перо не двигают.");
        if (z_rate == 0)
            logmsg(L"ВЫВОД: $112=0 — максимальная скорость по Z ноль, Z не поедет.");
        if (idle >= 0) g_idle_ms = idle;
        if (idle == 255)
            logmsg(L"ВЫВОД: $1=255 — плата не отпускает моторы, пружинный подъём пера не сработает.");
        if (z_steps > 0 && z_rate > 0 && idle >= 0 && idle != 255)
            logmsg(L"Ось Z на плате настроена ($102=%.2f, $112=%.0f), значит дело в значениях "
                   L"высоты пера или в механике.", z_steps, z_rate);
    }
}

static int emit_line(const char *line)
{
    char buf[300];
    DWORD wrote = 0;
    int r;

    if (g_stop) return -1;
    logmsg_u8(L"  ", line);
    snprintf(buf, sizeof buf, "%s\n", line);
    if (!WriteFile(g_port, buf, (DWORD)strlen(buf), &wrote, NULL))
        return 0;
    r = port_wait_reply(8000);
    if (r == 0)
        logmsg_u8(L"     ^ плата ответила ошибкой на ", line);
    else if (r == -1)
        logmsg_u8(L"     ^ плата молчит на ", line);
    return r;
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

/* Юникод кириллицы -> индекс глифа в однолинейном шрифте; -1 = нет глифа */
static int cyr_glyph(unsigned cp)
{
    if (cp < CYR_FIRST || cp > CYR_LAST) return -1;
    return CYR_WIDTHS[cp - CYR_FIRST] ? (int)(cp - CYR_FIRST) : -1;
}

/* ------------------------------------------------------------------ рисование */

static double g_px, g_py;
static int g_pen_down;

/* Ход по Z делаем ОТНОСИТЕЛЬНЫМ: сколько мм вверх — столько же вниз.
 * Так не важно, в какой абсолютной координате стоит станок: перо каждый раз
 * возвращается ровно в ту точку, где его поставил пользователь.
 * invert=1 меняет направление местами (если «вверх» у станка — это минус). */
static double pen_dir(void) { return J.invert ? -1.0 : 1.0; }

/* Команды пера, найденные калибровкой: хранятся строками G-кода в ini.
 * В строке может быть несколько команд через ';'. */
static char g_penup[96], g_pendown[96];

static void emit_cmds(const char *src)
{
    char buf[160];
    char *p;
    snprintf(buf, sizeof buf, "%s", src);
    p = buf;
    while (p && *p) {
        char *semi = strchr(p, ';');
        if (semi) *semi = 0;
        while (*p == ' ') p++;
        if (*p) emit_line(p);
        if (!semi) break;
        p = semi + 1;
    }
}

static void pen_cmd(int up)
{
    /* ── Пружинный возврат (так устроены BtWriter / Scribbler и подобные) ──────
     * Перо поднимает РЕССОРА: она тянет каретку вверх, а Z-мотор её прижимает.
     * Значит:
     *   вниз — G1 Z<press>: мотор прожимает перо к бумаге;
     *   вверх — НЕ двигать Z (мотор порвёт зубья), а дать моторам обесточиться
     *           ($1 мс, у GRBL по умолчанию 25), рессора сама поднимет перо,
     *           после чего объявить G92 Z0 — «перо снова наверху».
     * Так же делает вендорская программа (у неё в строках: «弹簧回笔» и отказ
     * работать при $1=255, потому что тогда моторы не отпускаются). */
    /* ── Пружинный возврат: рессора тянет каретку ВВЕРХ, Z-мотор её ПРИЖИМАЕТ ──
     * Режим 1 (по умолчанию) — «держать у упора»: главное здесь не команда Z,
     * а то, что положение шагов и физическое положение должны совпадать.
     * Поэтому в начале работы каретка выставляется в верхний упор (рессора +
     * короткая доводка мотором) и это объявляется G92 Z0. Дальше перо считается
     * обычной осью: Z0 = верх (перо поднято), Z<press> = прижим к бумаге.
     * Любая «пауза с отпусканием моторов» сбивает это соответствие — мотор потом
     * тянет каретку назад, к своему счётчику шагов, и перо опускается, оставляя
     * линию между буквами. Именно это и было в 4.0–4.2.
     *
     * Режим 2 — «отпускать»: вверх = отойти на press и дать плате обесточить
     * моторы, рессора домчит до упора, затем G92 Z0. Работает, но положение
     * шагов остаётся произвольным, поэтому подходит только если $1=255. */
    if (J.spring_mode == 1) {
        /* Привод с язычком: вниз — прижать, вверх — поднять С ЗАПАСОМ до упора.
         * Ход только относительный, без G92 и без пауз:
         *   - пауза = моторы обесточились ($1) = язычок упал, перо не держится;
         *   - относительный ход вверх перебирает запас и каждый раз упирается
         *     в верхний упор, поэтому ошибка не накапливается: физическое
         *     положение пера снова «пришпилено» к упору перед каждой буквой.
         * invert=1 → вниз это +Z (проверено на станке), 0 — наоборот. */
        double sgn = J.invert ? 1.0 : -1.0;             /* знак «вниз» */
        double p = fabs(J.press) > 0.01 ? fabs(J.press) : 5.0;
        double x = J.extra > 0.0 ? J.extra : 1.5;
        emit_line("G91");
        if (up) emitf("G1 Z%.3f F%.0f", -sgn * (p + x), J.zfeed);
        else    emitf("G1 Z%.3f F%.0f",  sgn * p,        J.zfeed_down);
        emit_line("G90");
        return;
    }
    if (J.spring_mode == 3 || J.spring_mode == 4) {
        /* Держать моторы + верхний упор как ноль.
         * $1=255 → моторы не отпускают каретку ни в одной паузе, значит язычок
         * остаётся там, куда его поставили: перо не падает и не «уползает».
         * Ноль найден один раз в начале (упор), дальше всё абсолютное:
         *   Z0    — перо свободно (верхний упор);
         *   Z+press — прижим к бумаге.
         * Никаких перебегов в упор на каждой букве — значит мотор не теряет шаги
         * и глубина прижима не меняется от буквы к букве. */
        double sgn = J.invert ? 1.0 : -1.0;             /* знак «вниз» */
        double p = fabs(J.press) > 0.01 ? fabs(J.press) : 5.0;
        if (up) emitf("G1 Z0 F%.0f", J.zfeed);
        else    emitf("G1 Z%.3f F%.0f", sgn * p, J.zfeed_down);
        return;
    }

    if (J.spring_mode == 2) {
        if (up) {
            double p = fabs(J.press) > 0.01 ? fabs(J.press) : 5.0;
            double sec = J.settle > 0.05 ? J.settle : 0.25;
            emit_line("G91");
            emitf("G1 Z%.3f F%.0f", -pen_dir() * p, J.zfeed);  /* отойти в сторону верха */
            emit_line("G90");
            if (J.force_release) {
                emit_line("M18");
                Sleep((DWORD)(1000.0 * sec));
                emit_line("M17");
                Sleep(150);
            } else {
                Sleep((DWORD)(1000.0 * sec));
            }
            emit_line("G92 Z0");
            Sleep(60);
        } else {
            double p = fabs(J.press) > 0.01 ? fabs(J.press) : 5.0;
            emitf("G1 Z%.3f F%.0f", pen_dir() * p, J.zfeed_down);
        }
        return;
    }

    if (g_penup[0] && g_pendown[0]) {      /* калибровка уже пройдена */
        emit_cmds(up ? g_penup : g_pendown);
        return;
    }
    if (J.pen_mode == 0) {
        double L = fabs(J.lift);                 /* значение из ini может быть с любым знаком */
        double d = up ? L : -(L + J.press);
        emit_line("G91");
        emitf("G1 Z%.3f F%.0f", d * pen_dir(), up ? J.zfeed : J.zfeed_down);
        emit_line("G90");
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

/* Пауза после команды пера: плата отвечает «ok» сразу, а перо (мотор/пружина)
 * поднимается дольше. Без паузы каретка уезжает с ещё опущенным пером и все
 * буквы соединяются в одну черту — именно так было в 2.1–2.4. */
static void pen_settle(double sec)
{
    if (sec > 0.0) emitf("G4 P%.2f", sec);
}

static void pen_up(void)
{
    if (!g_pen_down) return;
    pen_cmd(1);
    /* В пружинном режиме паузы НЕТ: любая пауза при $1<255 обесточивает моторы,
     * язычок отпускает каретку, и перо падает обратно на бумагу. Вместо паузы
     * сразу начинается переезд — моторы продолжают работать, язычок держится. */
    pen_settle(J.spring_mode ? 0.0 : J.settle);
    g_pen_down = 0;
}

static void pen_down(void)
{
    if (g_pen_down) return;
    pen_cmd(0);
    pen_settle(J.spring_mode ? 0.0 : J.settle * 0.6);
    g_pen_down = 1;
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
                         const signed char *data, int first, int code, double x, double y)
{
    int idx = code - first;                  /* оба шрифта: 32..126 */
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
    if (g >= 0) return CYR_WIDTHS[g] * unit + gap;
    return 0;
}

/* Рисует один символ; возвращает сдвиг по X в мм */
static double draw_cp(unsigned cp, double x, double y)
{
    double gap = 0.12 * J.size;

    if (cp >= FONT_FIRST && cp <= FONT_LAST)
        return draw_glyph(FONT_WIDTHS, FONT_OFFSETS, FONT_DATA, FONT_FIRST, (int)cp, x, y) + gap;

    int g = cyr_glyph(cp);
    if (g < 0) return 0;
    double w = draw_glyph(CYR_WIDTHS, CYR_OFFSETS, CYR_DATA, 0, g, x, y);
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

/* ------------------------------------------------------------------ калибровка пера */

typedef struct { const char *up; const char *down; const char *what; } PenCand;

/* Порядок: сначала ось Z в обе стороны с разным ходом, потом шпиндель/соленоид. */
static const PenCand g_cand[] = {
    { "G4 P0.35;G92 Z0", "G1 Z5 F1000", "пружинный возврат: пауза (моторы отпускают) + G92 Z0, вниз G1 Z5" },
    { "G91;G1 Z-5 F3000;G90",  "G91;G1 Z5 F1000;G90",  "ось Z: минус 5 мм" },
    { "G91;G1 Z5 F3000;G90",   "G91;G1 Z-5 F1000;G90", "ось Z: плюс 5 мм"  },
    { "G91;G1 Z-15 F3000;G90", "G91;G1 Z15 F1000;G90", "ось Z: минус 15 мм" },
    { "G91;G1 Z15 F3000;G90",  "G91;G1 Z-15 F1000;G90","ось Z: плюс 15 мм"  },
    { "M3 S1000", "M5",        "M3 S1000 (вверх) / M5 (вниз)" },
    { "M5", "M3 S1000",        "M5 (вверх) / M3 S1000 (вниз)" },
    { "M4 S1000", "M5",        "M4 S1000 (вверх) / M5 (вниз)" },
    { "M5", "M4 S1000",        "M5 (вверх) / M4 S1000 (вниз)" },
    { "M3 S500", "M3 S0",      "M3 S500 (вверх) / M3 S0 (вниз)" },
    { "M3 S0", "M3 S500",      "M3 S0 (вверх) / M3 S500 (вниз)" },
    { "M17", "M18",            "M17 (вверх) / M18 (вниз)" },
    { "M18", "M17",            "M18 (вверх) / M17 (вниз)" },
};

/* Возвращает 1 — способ найден и записан в ini, 0 — отменено/не нашли. */
static int calibrate_pen(void)
{
    int n = (int)(sizeof g_cand / sizeof g_cand[0]);

    logmsg(L"=== Калибровка пера: %d вариантов, на каждый — вопрос. Можно отменить.", n);
    for (int i = 0; i < n && !g_stop; i++) {
        wchar_t wup[160], wdown[160], wwhat[160], q[900];
        int r;

        u8_to_w((char *)g_cand[i].up, wup, 160);
        u8_to_w((char *)g_cand[i].down, wdown, 160);
        u8_to_w((char *)g_cand[i].what, wwhat, 160);

        logmsg(L"Вариант %d из %d: %ls", i + 1, n, wwhat);
        emit_cmds(g_cand[i].up);
        Sleep(800);

        swprintf(q, 900,
                 L"Вариант %d из %d\n\nОтправлено: %ls\n\n"
                 L"ПЕРО ПОДНЯЛОСЬ над бумагой?\n\n"
                 L"«Да» — запомнить этот способ и больше не спрашивать.\n"
                 L"«Нет» — попробовать следующий вариант.\n"
                 L"«Отмена» — выйти из калибровки.",
                 i + 1, n, wwhat);
        r = MessageBoxW(hMain, q, L"WordPlotter — калибровка пера",
                        MB_YESNOCANCEL | MB_ICONQUESTION | MB_TOPMOST | MB_SETFOREGROUND);

        if (r == IDYES) {
            snprintf(g_penup, sizeof g_penup, "%s", g_cand[i].up);
            snprintf(g_pendown, sizeof g_pendown, "%s", g_cand[i].down);
            WritePrivateProfileStringW(L"plotter2", L"penup", wup, g_ini);
            WritePrivateProfileStringW(L"plotter2", L"pendown", wdown, g_ini);
            logmsg(L"Найдено: %ls. Вверх — «%ls», вниз — «%ls». Записано в ini.",
                   wwhat, wup, wdown);
            emit_cmds(g_cand[i].down);          /* вернуть перо на бумагу */
            Sleep(600);
            return 1;
        }
        if (r == IDCANCEL) {
            emit_cmds(g_cand[i].down);
            logmsg(L"Калибровка отменена.");
            return 0;
        }
        emit_cmds(g_cand[i].down);              /* «нет» — вернуть как было */
        Sleep(600);
    }
    logmsg(L"Калибровка не нашла способа. Напишите, что происходило с пером "
           L"(журнал сохранён в WordPlotter2.log).");
    return 0;
}

/* ------------------------------------------------------------------ рабочий поток */

/* Мастер калибровки: сам находит верхнее положение (упор), потом шагами ищет
 * глубину прижима, спрашивая пользователя, и проверяет повторяемость. */
static void calibrate_press(void)
{
    double sgn = J.invert ? 1.0 : -1.0;     /* знак «вниз» */
    double total = 0.0;
    int found = 0, i;
    wchar_t q[512];

    /* 1. Верхнее положение даёт сама машина: медленно вводим каретку в упор. */
    logmsg(L"Калибровка. Ввожу каретку в верхний упор (медленно, F180) — короткий стук нормален.");
    emit_line("G91");
    emitf("G1 Z%.3f F180", -sgn * 2.0);
    emit_line("G90");
    emit_line("G92 Z0");
    Sleep(300);

    if (MessageBoxW(hMain,
            L"Сейчас каретка подведена к верхнему упору — это Z0.\n\n"
            L"ПЕРО ПОДНЯТО (не касается бумаги)?\n\n"
            L"«Да» — продолжаем искать глубину прижима.\n"
            L"«Нет» — значит направление перевёрнуто: поставьте invert=0 в "
            L"WordPlotter2.ini и запустите калибровку снова.",
            L"WordPlotter — калибровка", MB_YESNO | MB_ICONQUESTION | MB_TOPMOST | MB_SETFOREGROUND) != IDYES) {
        logmsg(L"Калибровка остановлена: у верхнего упора перо не поднято. Проверьте invert.");
        return;
    }

    /* 2. Шагами вниз ищем касание бумаги. */
    for (i = 1; i <= 24 && !g_stop; i++) {
        emit_line("G91");
        emitf("G1 Z%.3f F%.0f", sgn * 0.5, J.zfeed_down);
        emit_line("G90");
        total += 0.5;
        swprintf(q, 512,
                 L"Опустил перо на %.1f мм от верхнего упора.\n\n"
                 L"ПЕРО КОСНУЛОСЬ БУМАГИ?\n\n"
                 L"«Да» — записать press=%.1f.\n"
                 L"«Нет» — опустить ещё на 0.5 мм.",
                 total, total);
        if (MessageBoxW(hMain, q, L"WordPlotter — калибровка",
                        MB_YESNO | MB_ICONQUESTION | MB_TOPMOST | MB_SETFOREGROUND) == IDYES) {
            found = 1;
            break;
        }
    }

    if (!found || g_stop) {
        logmsg(L"Калибровка прервана, press не изменён.");
        return;
    }

    {
        wchar_t v[32];
        swprintf(v, 32, L"%.1f", total);
        WritePrivateProfileStringW(L"plotter2", L"press", v, g_ini);
        J.press = total;
        logmsg(L"Найдено: press=%.1f мм от верхнего упора. Записано в ini.", total);
    }

    /* 3. Проверка повторяемости: три полных цикла вверх-вниз. */
    MessageBoxW(hMain,
        L"Проверка: три раза подниму и опущу перо тем способом, которым печатаю.\n\n"
        L"Смотрите: каждый раз перо ОТРЫВАЕТСЯ от бумаги (вверх) и КАСАЕТСЯ её (вниз)?",
        L"WordPlotter", MB_OK | MB_ICONINFORMATION | MB_TOPMOST | MB_SETFOREGROUND);

    for (i = 0; i < 3 && !g_stop; i++) {
        emit_line("G1 Z0 F3000");                              /* вверх, верхний упор */
        Sleep(400);
        emitf("G1 Z%.3f F%.0f", sgn * total, J.zfeed_down);     /* вниз, прижим */
        Sleep(400);
        logmsg(L"цикл %d из 3: вверх Z0, вниз Z%.2f", i + 1, sgn * total);
    }

    if (!g_stop) {
        int ok = MessageBoxW(hMain,
            L"Все три цикла прошли правильно?\n\n"
            L"«Да» — настройка готова, можно печатать обычный текст.\n"
            L"«Нет» — напишите, на каком цикле и что именно случилось "
            L"(в журнале есть номера циклов).",
            L"WordPlotter", MB_YESNO | MB_ICONQUESTION | MB_TOPMOST | MB_SETFOREGROUND) == IDYES;
        logmsg(ok ? L"Повторяемость подтверждена: 3 из 3 циклов."
                  : L"Повторяемости НЕТ: при повторных циклах перо ведёт себя иначе.");
    }
}

/* Шаг 0.5 мм в относительных координатах: так неважно, где стоит Z сейчас. */
static void z_step(double d)
{
    emit_line("G91");
    emitf("G1 Z%.3f F300", d);
    emit_line("G90");
    emit_line("G4 P0.7");
}

/* Диагностика привода пера: медленно водим Z туда-обратно и пишем в журнал
 * каждый шаг. Нужно, чтобы глазами увидеть поведение язычка-рычага. */
static void sweep_z(void)
{
    char buf[160];
    int ph, i;

    logmsg(L"=== Диагностика привода Z (язычок) ===");
    logmsg(L"Четыре прохода по 10 шагов по 1 мм: +, -, +, -. Между ними пауза.");
    logmsg(L"В журнале номер шага и накопленное смещение. Смотрите на язычок и перо:");
    logmsg(L"  - двигается ли язычок каждый шаг или «прыгает» через несколько;");
    logmsg(L"  - идёт ли он в обратную сторону или встаёт посередине;");
    logmsg(L"  - на каком шаге перо отрывается от бумаги / касается её.");

    for (ph = 0; ph < 4; ph++) {
        double d = (ph % 2 == 0) ? 1.0 : -1.0;
        if (ph) emit_line("G4 P1.0");
        for (i = 1; i <= 10; i++) {
            if (g_stop) return;
            z_step(d);
            snprintf(buf, sizeof buf, "проход %d (%s), шаг %2d: Z %+.1f мм, всего %+.1f мм",
                     ph + 1, d > 0 ? "+" : "-", i, d, i * d);
            logmsg_u8(L"  ", buf);
        }
    }
    logmsg(L"=== Диагностика закончена, Z вернулся в исходную точку ===");
}

static int is_sweep_word(const char *t)
{
    while (*t == ' ') t++;
    return !strcmp(t, "тест") || !strcmp(t, "test") || !strcmp(t, "z") ||
           !strcmp(t, "zz") || !strcmp(t, "язычок");
}

static DWORD WINAPI worker(LPVOID param)
{
    int mode = (int)(INT_PTR)param;   /* всегда 0 = печать */
    char port[32];
    (void)mode;

    snprintf(port, sizeof port, "%s", J.port);
    if (!port[0]) {
        logmsg(L"Не выбран COM-порт. Подключите плоттер USB и перезапустите программу.");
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

    /* $$ — только чтение. $1 (step idle delay) решает, отпускает ли плата моторы:
     * при 255 перо держится током и пружина его не поднимет. */
    if (emit_capture("$$") >= 0)
        log_settings_from_last();
    logmsg(L"Подсказка: если в списке выше $1=255 — плата не отпускает моторы, "
           L"пружинный подъём пера не сработает.");

    if (J.setidle && g_idle_ms >= 0 && g_idle_ms < 255) {
        logmsg(L"setidle=1: ставлю $1=255 — моторы будут держать каретку всё время "
               L"печати, язычок не отпустит перо. Настройка остаётся в плате; "
               L"вернуть как было: $1=%.0f (setidle=0 и перезапуск ничего не меняет).",
               g_idle_ms);
        emitf("$1=255");
    }

    if (J.pen_mode == 0)
        if (J.spring_mode)
            logmsg(L"Перо: язычок, режим «вниз-вверх с запасом». Вниз на %.1f мм (F%.0f), "
                   L"вверх на %.1f мм (F%.0f) и это положение снова объявляется нулём",
                   fabs(J.press) > 0.01 ? fabs(J.press) : 5.0, J.zfeed_down,
                   (fabs(J.press) > 0.01 ? fabs(J.press) : 5.0) + (J.extra > 0 ? J.extra : 1.5),
                   J.zfeed);
        else
            logmsg(L"Перо: относительный ход. Вверх %.1f мм по %ls (F%.0f), вниз %.1f мм (F%.0f), пауза %.2f с",
                   fabs(J.lift), pen_dir() > 0 ? L"плюсу" : L"минусу", J.zfeed,
                   fabs(J.lift) + J.press, J.zfeed_down, J.settle);
    else
        logmsg(L"Перо: соленоид, S%.0f, %ls", J.spin,
               J.pen_mode == 1 ? L"вниз M3 / вверх M5" : L"вниз M5 / вверх M3");


    if (mode == 7) {            /* текст «калибровка» = найти глубину прижима */
        emit_line("$X");
        emit_line("G21");
        emit_line("G90");
        if (J.holdmotors && g_idle_ms >= 0 && g_idle_ms != 255)
            emitf("$1=255");
        calibrate_press();
        goto finish;
    }

    if (mode == 6) {            /* текст «тест» = диагностика привода Z */
        emit_line("$X");
        emit_line("G21");
        emit_line("G90");
        sweep_z();
        goto finish;
    }

    if (mode == 5) {            /* пустое поле + «Печать» = калибровка пера */
        emit_line("$X");
        emit_line("G21");
        emit_line("G90");
        calibrate_pen();
        goto finish;
    }

    emit_line("$X");            /* снять блокировку после сброса */
    if (g_stop) goto finish;
    emit_line("G21");           /* миллиметры */
    if (g_stop) goto finish;
    emit_line("G90");           /* абсолютные координаты */
    if (g_stop) goto finish;
    emit_line("G92 X0 Y0");     /* текущая точка = ноль программы */
    if (g_stop) goto finish;

    if (J.spring_mode == 4) {
        double sgn = J.invert ? 1.0 : -1.0;
        logmsg(L"Режим 4: моторы держат каретку, Z0 = положение пера при запуске "
               L"(перо должно быть ПОДНЯТО). Вниз = Z%+.0f, вверх = Z0.", sgn);
        if (J.holdmotors && g_idle_ms >= 0 && g_idle_ms != 255) {
            logmsg(L"Ставлю $1=255, чтобы плата не обесточивала моторы в паузах.");
            emitf("$1=255");
        } else if (g_idle_ms == 255) {
            logmsg(L"$1 уже 255 — моторы держат постоянно.");
        }
        emit_line("G92 Z0");
        if (g_stop) goto finish;
    } else if (J.spring_mode == 3) {
        double sgn = J.invert ? 1.0 : -1.0;
        double hz = J.home > 0.2 ? J.home : 2.0;
        logmsg(L"Режим 3: моторы держат каретку, Z0 = верхний упор. Вниз = Z%+.0f, вверх = Z0.",
               sgn);
        if (J.holdmotors && g_idle_ms >= 0 && g_idle_ms != 255) {
            logmsg(L"Ставлю $1=255: без этого плата обесточивает моторы в паузах и "
                   L"язычок отпускает перо (было $1=%.0f). Отключается: holdmotors=0.", g_idle_ms);
            emitf("$1=255");
        } else if (g_idle_ms == 255) {
            logmsg(L"$1 уже 255 — моторы держат постоянно, это то, что нужно.");
        }
        logmsg(L"Медленно подвожу каретку к верхнему упору и объявляю это Z0 "
               L"(короткий стук в упоре — норма)");
        emit_line("G91");
        emitf("G1 Z%.3f F180", -sgn * hz);
        emit_line("G90");
        emit_line("G92 Z0");
        if (g_stop) goto finish;
    } else if (J.spring_mode == 1 && J.home > 0.2) {
        /* Ищем верхний упор: отпускаем моторы (рессора ставит каретку наверх),
         * затем медленно доводим мотором до упора и объявляем это Z=0.
         * Совпадение «шаги = физика» — то, без чего перо не держится наверху. */
        logmsg(L"Ноль Z: отпускаю моторы, рессора ставит каретку наверх, затем медленно довожу до упора. "
               L"В этот момент перо должно ПОДНИМАТЬСЯ; если оно прижимается к бумаге — "
               L"поставьте invert=0 в ini.");
        Sleep((DWORD)(1000.0 * (J.settle > 0.05 ? J.settle : 0.30)));
        emit_line("G91");
        emitf("G1 Z%.3f F120", -pen_dir() * (J.home > 0.2 ? J.home : 2.0));  /* + = к упору */
        emit_line("G90");
        emit_line("G92 Z0");
        if (g_idle_ms >= 0 && g_idle_ms < 255)
            logmsg(L"ВНИМАНИЕ: $1=%.0f — плата отпускает моторы в паузах, рессора будет "
                   L"поддёргивать перо. Для стабильного подъёма выставьте в плате $1=255 "
                   L"(или springmode=2).", g_idle_ms);
        if (g_stop) goto finish;
    } else if (J.spring_mode == 1) {
        /* Без поиска упора: Z0 — то положение, в котором перо было в момент запуска.
         * Так программа не трогает язычок до первой буквы. */
        logmsg(L"Ноль Z = текущее положение (поиск упора выключен, zhome=0). "
               L"Перед запуском перо должно быть ПОДНЯТО.");
        emit_line("G92 Z0");
        if (g_stop) goto finish;
    } else if (J.spring_mode == 2) {
        logmsg(L"Синхронизация: отпускаю моторы, рессора ставит перо в верхний упор, это Z0");
        Sleep((DWORD)(1000.0 * (J.settle > 0.05 ? J.settle : 0.30)));
        emit_line("G92 Z0");
        if (g_stop) goto finish;
    }
    if (!J.spring_mode && (!g_penup[0] || !g_pendown[0])) {
        logmsg(L"Способ подъёма пера ещё не выбран — сначала калибровка.");
        if (!calibrate_pen()) goto finish;
    }

    /* поднять перо тем способом, который выбран, и дать ему реально подняться */
    g_px = J.x0;
    g_py = J.y0;
    if (J.spring_mode == 1 || J.spring_mode == 3 || J.spring_mode == 4) {
        /* После поиска упора перо уже наверху — ничего не двигаем. */
        g_pen_down = 0;
    } else {
        g_pen_down = 1;      /* «перо опущено» — чтобы pen_up() отправил подъём */
        pen_up();
    }
    if (g_stop) goto finish;
    emitf("G0 X%.3f Y%.3f F4000", J.x0, J.y0);
    if (g_stop) goto finish;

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

static void ini_ensure(const wchar_t *key, const wchar_t *val)
{
    wchar_t buf[64];
    GetPrivateProfileStringW(L"plotter2", key, L"\x01", buf, 64, g_ini);
    if (!wcscmp(buf, L"\x01"))                       /* ключа ещё нет — записываем */
        WritePrivateProfileStringW(L"plotter2", key, val, g_ini);
}

static void load_settings(void)
{
    wchar_t buf[64];

    ini_get(L"port", L"", buf, 64);
    w_to_u8(buf, J.port, sizeof J.port);

    ini_get(L"penup", L"", buf, 64);
    w_to_u8(buf, g_penup, sizeof g_penup);
    ini_get(L"pendown", L"", buf, 64);
    w_to_u8(buf, g_pendown, sizeof g_pendown);

    J.size = ini_get_double(L"size", L"11.5");   /* 10 мм + 15% */
    J.lift = ini_get_double(L"lift", L"15");        /* на сколько мм уводим перо вверх */
    J.press = ini_get_double(L"press", L"5");       /* на сколько мм прижимаем вниз от верха */
    J.invert = (int)ini_get_double(L"invert", L"1");/* 1 = «вверх» по минусу (как просили) */
    /* 3 = держать моторы + верхний упор как ноль (по умолчанию);
     * 1 = относительный ход с запасом; 2 = «отпускать» моторы; 0 = без режима. */
    J.spring_mode = (int)ini_get_double(L"drive", L"3");
    J.force_release = (int)ini_get_double(L"release", L"0");  /* 1 = M18/M17 при подъёме */
    J.zfeed = ini_get_double(L"zfeedup", L"3000");  /* подача вверх, мм/мин */
    J.zfeed_down = ini_get_double(L"zfeeddown", L"1000"); /* подача вниз */
    J.feed = ini_get_double(L"feed", L"1500");
    J.x0 = ini_get_double(L"x0", L"10");
    J.y0 = ini_get_double(L"y0", L"10");
    J.pen_mode = (int)ini_get_double(L"penmode", L"0");
    J.spin = ini_get_double(L"spin", L"1000");
    J.settle = ini_get_double(L"settle", L"0.40");
    J.home = ini_get_double(L"zhome", L"0");         /* 0 = не искать упор в начале */
    J.extra = ini_get_double(L"extra", L"1.5");      /* запас хода вверх сверх прижима */
    J.setidle = (int)ini_get_double(L"setidle", L"0"); /* 1 = на время печати $1=255 */
    J.holdmotors = (int)ini_get_double(L"holdmotors", L"1"); /* режим 3: держать моторы */
    J.spring = (int)ini_get_double(L"spring", L"1");
    if (J.settle < 0 || J.settle > 5) J.settle = 0.35;
    if (J.zfeed <= 0) J.zfeed = 3000;
    if (J.zfeed_down <= 0) J.zfeed_down = 1000;

    /* показать в ini то, чем можно подкрутить перо, не пересобирая программу */
    ini_ensure(L"lift", L"15");
    ini_ensure(L"press", L"5");
    ini_ensure(L"zhome", L"0");
    ini_ensure(L"extra", L"1.5");
    ini_ensure(L"drive", L"3");
    ini_ensure(L"holdmotors", L"1");
    ini_ensure(L"setidle", L"0");
    ini_ensure(L"invert", L"1");
    ini_ensure(L"springmode", L"1");
    ini_ensure(L"release", L"0");
    ini_ensure(L"zfeedup", L"3000");
    ini_ensure(L"zfeeddown", L"1000");
    ini_ensure(L"settle", L"0.35");
    ini_ensure(L"spring", L"1");
    ini_ensure(L"penmode", L"0");
    ini_ensure(L"size", L"11.5");
    ini_ensure(L"feed", L"1500");
    if (J.pen_mode < 0 || J.pen_mode > 2) J.pen_mode = 0;
    if (J.spin <= 0) J.spin = 1000;

    if (J.size <= 0) J.size = 10;
    if (J.feed <= 0) J.feed = 1500;
}

static void save_settings(void)
{
    char port[32];
    wchar_t wport[64];

    port_name_from_ui(port, sizeof port);
    u8_to_w(port, wport, 64);
    WritePrivateProfileStringW(L"plotter2", L"port", wport, g_ini);
}

/* ------------------------------------------------------------------ запуск задания */

static void start_job(int mode)
{
    (void)mode;
    if (g_thread) {                       /* уже печатаем — это «Стоп» */
        InterlockedExchange(&g_stop, 1);
        logmsg(L"Стоп… (текущая строка доедет)");
        return;
    }

    {
        int len = GetWindowTextLengthW(hText);
        wchar_t *w = malloc((size_t)(len + 1) * sizeof(wchar_t));
        if (!w) return;
        GetWindowTextW(hText, w, len + 1);
        w_to_u8(w, J.text, sizeof J.text);
        free(w);
    }
    {
        char t[32];
        size_t k = 0;
        while (J.text[k] && k + 1 < sizeof t) { t[k] = J.text[k]; k++; }
        t[k] = 0;
        if (!strcmp(t, "калибровка") || !strcmp(t, "калибровка прижима") || !strcmp(t, "cal")) {
            port_name_from_ui(J.port, sizeof J.port);
            if (!J.port[0]) { MessageBoxW(hMain, L"Не видно ни одного COM-порта.", L"WordPlotter", MB_OK|MB_ICONWARNING); return; }
            save_settings();
            g_stop = 0;
            SetWindowTextW(bPrint, L"Стоп");
            EnableWindow(hText, FALSE);
            EnableWindow(hPort, FALSE);
            log_append_w(L"\r\n");
            g_thread = CreateThread(NULL, 0, worker, (LPVOID)(INT_PTR)7, 0, NULL);
            if (!g_thread) { SetWindowTextW(bPrint, L"Печать"); EnableWindow(hText, TRUE); EnableWindow(hPort, TRUE); }
            return;
        }
        if (is_sweep_word(t)) {
            port_name_from_ui(J.port, sizeof J.port);
            if (!J.port[0]) { MessageBoxW(hMain, L"Не видно ни одного COM-порта.", L"WordPlotter", MB_OK|MB_ICONWARNING); return; }
            save_settings();
            g_stop = 0;
            SetWindowTextW(bPrint, L"Стоп");
            EnableWindow(hText, FALSE);
            EnableWindow(hPort, FALSE);
            log_append_w(L"\r\n");
            g_thread = CreateThread(NULL, 0, worker, (LPVOID)(INT_PTR)6, 0, NULL);
            if (!g_thread) { SetWindowTextW(bPrint, L"Печать"); EnableWindow(hText, TRUE); EnableWindow(hPort, TRUE); }
            return;
        }
    }

    if (!J.text[0]) {
        port_name_from_ui(J.port, sizeof J.port);
        if (!J.port[0]) {
            MessageBoxW(hMain, L"Не видно ни одного COM-порта. Подключите плоттер и перезапустите.",
                        L"WordPlotter", MB_OK | MB_ICONWARNING);
            return;
        }
        if (MessageBoxW(hMain, L"Текст пустой.\n\nЗапустить калибровку пера? Программа будет "
                        L"отправлять разные команды подъёма и спрашивать: «перо поднялось?». "
                        L"Найденный способ запомнится и будет использоваться при печати.",
                        L"WordPlotter", MB_YESNO | MB_ICONQUESTION) != IDYES) {
            SetFocus(hText);
            return;
        }
        g_stop = 0;
        SetWindowTextW(bPrint, L"Стоп");
        EnableWindow(hText, FALSE);
        EnableWindow(hPort, FALSE);
        log_append_w(L"\r\n");
        g_thread = CreateThread(NULL, 0, worker, (LPVOID)(INT_PTR)5, 0, NULL);
        if (!g_thread) {
            SetWindowTextW(bPrint, L"Печать");
            EnableWindow(hText, TRUE);
            EnableWindow(hPort, TRUE);
        }
        return;
    }

    port_name_from_ui(J.port, sizeof J.port);
    if (!J.port[0]) {
        MessageBoxW(hMain, L"Не выбран COM-порт. Подключите плоттер и перезапустите программу.",
                    L"WordPlotter", MB_OK | MB_ICONWARNING);
        return;
    }

    save_settings();

    g_stop = 0;
    SetWindowTextW(bPrint, L"Стоп");
    EnableWindow(hText, FALSE);
    EnableWindow(hPort, FALSE);
    log_append_w(L"\r\n");
    g_thread = CreateThread(NULL, 0, worker, (LPVOID)(INT_PTR)mode, 0, NULL);
    if (!g_thread) {
        logmsg(L"Не удалось создать рабочий поток.");
        SetWindowTextW(bPrint, L"Печать");
        EnableWindow(hText, TRUE);
        EnableWindow(hPort, TRUE);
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

    HWND t = mk_label(L"WordPlotter 6.2 — введите текст и нажмите «Печать»", 16, 12, 580);
    SendMessageW(t, WM_SETFONT, (WPARAM)hTitle, TRUE);

    mk_label(L"Текст (русский и латиница — настоящими буквами):", 16, 50, 580);
    hText = mk(L"EDIT", L"", WS_BORDER | ES_MULTILINE | ES_AUTOVSCROLL | WS_VSCROLL | ES_WANTRETURN,
               16, 72, 588, 88, ID_TEXT, WS_EX_CLIENTEDGE);

    mk_label(L"Порт:", 16, 178, 44);
    hPort = mk(L"COMBOBOX", L"", CBS_DROPDOWNLIST | WS_VSCROLL, 64, 174, 140, 320, ID_PORT, 0);

    bPrint = mk(L"BUTTON", L"Печать", BS_DEFPUSHBUTTON, 300, 170, 304, 48, ID_PRINT, 0);

    mk_label(L"Журнал:", 16, 232, 90);
    hLog = mk(L"EDIT", L"", WS_BORDER | ES_MULTILINE | ES_AUTOVSCROLL | WS_VSCROLL | ES_READONLY,
              16, 254, 588, 340, ID_LOG, WS_EX_CLIENTEDGE);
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
        refresh_ports();
        if ((int)SendMessageW(hPort, CB_GETCOUNT, 0, 0) == 0)
            logmsg(L"Портов не видно. Подключите плоттер USB и запустите программу заново.");
        else
            logmsg(L"Порт выбран автоматически — если плоттер на другом, поменяйте в списке.");
        logmsg(L"WordPlotter 6.2. Перо: пружинный возврат (вниз G1 Z5; вверх — G1 Z0, отпустить моторы, G92 Z0). Кириллица — теми же однолинейными штрихами, что и латиница.");
        if (J.spring_mode)
            logmsg(L"Перо: вниз G1 Z%.1f F%.0f; вверх — G1 Z0, пауза %.2f с, G92 Z0. "
                   L"Если перо поднимается не полностью — увеличьте settle (0.6) и проверьте, "
                   L"что $1 на плате меньше 255 (обычно 25).",
                   fabs(J.press) > 0.01 ? fabs(J.press) : 5.0, J.zfeed_down, J.settle);
        else
            logmsg(L"Перо: вверх G91 + G1 Z%.1f (F%.0f), вниз G1 Z%.1f (F%.0f), пауза %.2f с",
                   fabs(J.lift) * pen_dir(), J.zfeed, -(fabs(J.lift) + J.press) * pen_dir(),
                   J.zfeed_down, J.settle);
        logmsg(L"Если перо не поднимается — оставьте поле текста пустым и нажмите «Печать»: программа сама подберёт способ подъёма (спросит «перо поднялось?» на каждом варианте).");
        return 0;

    case WM_COMMAND:
        switch (LOWORD(wParam)) {
        case ID_PRINT:   start_job(0); return 0;
        }
        return 0;

    case WM_APP_DONE:
        if (g_thread) {
            WaitForSingleObject(g_thread, 2000);
            CloseHandle(g_thread);
            g_thread = NULL;
        }
        SetWindowTextW(bPrint, L"Печать");
        EnableWindow(hText, TRUE);
        EnableWindow(hPort, TRUE);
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

    hMain = CreateWindowExW(0, L"WordPlotterWnd", L"WordPlotter 6.2 — плоттер пишет текст",
                            WS_OVERLAPPED | WS_CAPTION | WS_SYSMENU | WS_MINIMIZEBOX,
                            CW_USEDEFAULT, CW_USEDEFAULT, 636, 690,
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
