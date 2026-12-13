package com.example.xie.workbench.writing;

import com.tom_roush.pdfbox.contentstream.operator.OperatorName;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;

/* compiled from: GridBreakRules.kt */
@Metadata(m443d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\f\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\r\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\fH\u0002J\u0016\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\fJ\u0016\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\fJ\u0010\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\fH\u0002J\u0016\u0010\u0013\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\fJ\u0018\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\fH\u0002J\u0018\u0010\u0016\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\fH\u0002J\u0016\u0010\u0017\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\fR\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0018"}, m444d2 = {"Lcom/example/xie/workbench/writing/GridBreakRules;", "", "<init>", "()V", "zeroWidth", "", OperatorName.CURVE_TO, "", "noStart", "", "noEnd", "category", "", "mark", "opening", OperatorName.CLOSE_AND_STROKE, OperatorName.SET_FLATNESS, "closing", "hangul", "element", "start", "word", "core", "unit", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class GridBreakRules {
    public static final int $stable = 0;
    public static final GridBreakRules INSTANCE = new GridBreakRules();
    private static final String noEnd = "《〈【〔（(［[｛{〖〘〚“‘「『«‹\"'༁༂༃༄༆༇༉༊࿐࿑࿓";
    private static final String noStart = "，。、；：？！,.;:!?％%‰‱°℃…‥—～~》〉】〕）)］]｝}〗〙〛”’」』»›\"'、｡､！？，．：；‼⁇⁈⁉・･ーｰ々〻ゝゞヽヾぁぃぅぇぉっゃゅょゎゕゖァィゥェォッャュョヮヵヶㇰㇱㇲㇳㇴㇵㇶㇷㇸㇹㇺㇻㇼㇽㇾㇿｧｨｩｪｫｯｬｭｮ،؛؟٪٫٬۔་།༎༏༐༑༒༔༴ཿ྅";

    private GridBreakRules() {
    }

    public final boolean zeroWidth(char c) {
        return StringsKt.contains$default((CharSequence) "͏\u200c\u200d\u2060\ufeff", c, false, 2, (Object) null);
    }

    private final int category(char c) {
        return Character.getType(c);
    }

    private final boolean mark(int c) {
        return CollectionsKt.listOf((Object[]) new Integer[]{6, 8, 7}).contains(Integer.valueOf(c));
    }

    public final boolean opening(String s, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(s, "s");
        char charAt = s.charAt(i);
        if (!StringsKt.contains$default((CharSequence) "\"'", charAt, false, 2, (Object) null)) {
            return StringsKt.contains$default((CharSequence) noEnd, charAt, false, 2, (Object) null) || CollectionsKt.listOf((Object[]) new Integer[]{21, 29}).contains(Integer.valueOf(category(charAt)));
        }
        int i3 = 0;
        for (int i4 = i - 1; i4 >= 0 && s.charAt(i4) != '\n' && s.charAt(i4) != '\r'; i4--) {
            if (s.charAt(i4) == charAt && (charAt != '\'' || i4 <= 0 || (i2 = i4 + 1) >= s.length() || !word(s, i4 - 1) || !word(s, i2))) {
                i3++;
            }
        }
        return i3 % 2 == 0 && i + 1 < s.length();
    }

    public final boolean closing(String s, int i) {
        Intrinsics.checkNotNullParameter(s, "s");
        return !opening(s, i) && (StringsKt.contains$default((CharSequence) noStart, s.charAt(i), false, 2, (Object) null) || CollectionsKt.listOf((Object[]) new Integer[]{22, 30}).contains(Integer.valueOf(category(s.charAt(i)))) || mark(category(s.charAt(i))));
    }

    private final int hangul(int c) {
        if (4352 <= c && c < 4448) {
            return 1;
        }
        if (43360 <= c && c < 43389) {
            return 1;
        }
        if (4448 <= c && c < 4520) {
            return 2;
        }
        if (55216 <= c && c < 55239) {
            return 2;
        }
        if (4520 <= c && c < 4608) {
            return 3;
        }
        if (55243 <= c && c < 55292) {
            return 3;
        }
        if (44032 > c || c >= 55204) {
            return 0;
        }
        return (c - 44032) % 28 == 0 ? 4 : 5;
    }

    public final int element(String s, int start) {
        int i;
        int codePointAt;
        Intrinsics.checkNotNullParameter(s, "s");
        int charCount = Character.charCount(s.codePointAt(start)) + start;
        int codePointAt2 = s.codePointAt(start);
        if (127462 <= codePointAt2 && codePointAt2 < 127488 && charCount < s.length() && 127462 <= (codePointAt = s.codePointAt(charCount)) && codePointAt < 127488) {
            charCount += Character.charCount(s.codePointAt(charCount));
        }
        int hangul = hangul(codePointAt2);
        while (charCount < s.length()) {
            int codePointAt3 = s.codePointAt(charCount);
            int hangul2 = hangul(codePointAt3);
            if ((hangul != 1 || !CollectionsKt.listOf((Object[]) new Integer[]{1, 2, 4, 5}).contains(Integer.valueOf(hangul2))) && ((!CollectionsKt.listOf((Object[]) new Integer[]{2, 4}).contains(Integer.valueOf(hangul)) || !CollectionsKt.listOf((Object[]) new Integer[]{2, 3}).contains(Integer.valueOf(hangul2))) && (!CollectionsKt.listOf((Object[]) new Integer[]{3, 5}).contains(Integer.valueOf(hangul)) || hangul2 != 3))) {
                if (mark(Character.getType(codePointAt3)) || ((127995 <= codePointAt3 && codePointAt3 < 128000) || ((917536 <= codePointAt3 && codePointAt3 < 917632) || CollectionsKt.listOf((Object[]) new Integer[]{65438, 65439}).contains(Integer.valueOf(codePointAt3))))) {
                    charCount += Character.charCount(codePointAt3);
                    hangul = 0;
                } else {
                    if (codePointAt3 != 8205 || (i = charCount + 1) >= s.length() || CharsKt.isWhitespace(s.charAt(i))) {
                        break;
                    }
                    charCount += Character.charCount(s.codePointAt(i)) + 1;
                }
            } else {
                charCount += Character.charCount(codePointAt3);
                hangul = hangul2;
            }
        }
        return charCount - start;
    }

    private final boolean word(String s, int i) {
        int codePointAt = s.codePointAt(i);
        if ((11904 > codePointAt || codePointAt >= 12544) && ((12784 > codePointAt || codePointAt >= 12800) && ((13312 > codePointAt || codePointAt >= 40960) && ((63744 > codePointAt || codePointAt >= 64256) && ((65382 > codePointAt || codePointAt >= 65440) && ((131072 > codePointAt || codePointAt >= 205744) && (3840 > codePointAt || codePointAt >= 4096))))))) {
            return CollectionsKt.listOf((Object[]) new Integer[]{1, 2, 3, 4, 5, 9, 10}).contains(Integer.valueOf(Character.getType(codePointAt)));
        }
        return false;
    }

    private final int core(String s, int start) {
        boolean word;
        int i;
        int element;
        int i2;
        int i3;
        int i4 = start;
        while (i4 < s.length() && StringsKt.contains$default((CharSequence) " \t", s.charAt(i4), false, 2, (Object) null)) {
            i4++;
        }
        while (i4 < s.length() && opening(s, i4)) {
            i4 += element(s, i4);
            while (i4 < s.length() && StringsKt.contains$default((CharSequence) " \t", s.charAt(i4), false, 2, (Object) null)) {
                i4++;
            }
        }
        if (i4 >= s.length() || StringsKt.contains$default((CharSequence) "\r\n", s.charAt(i4), false, 2, (Object) null)) {
            return Math.max(start + 1, i4);
        }
        int element2 = element(s, i4) + i4;
        char charAt = s.charAt(i4);
        boolean z = 3840 <= charAt && charAt < 4096 && Character.isLetter(s.charAt(i4));
        if (!z && !word(s, i4)) {
            return element2;
        }
        while (element2 < s.length()) {
            if (z) {
                char charAt2 = s.charAt(element2);
                word = 3840 <= charAt2 && charAt2 < 4096 && Character.isLetter(s.charAt(element2));
            } else {
                word = word(s, element2);
            }
            if (word) {
                i2 = element(s, element2);
            } else {
                if (!z && (i3 = element2 + 1) < s.length() && word(s, i3) && StringsKt.contains$default((CharSequence) "'’-‐‑_\u200c", s.charAt(element2), false, 2, (Object) null)) {
                    element = element(s, i3);
                } else {
                    if (z || !StringsKt.contains$default((CharSequence) ".,٫٬", s.charAt(element2), false, 2, (Object) null) || !Character.isDigit(s.charAt(element2 - 1)) || (i = element2 + 1) >= s.length() || !Character.isDigit(s.charAt(i))) {
                        break;
                    }
                    element = element(s, i);
                }
                i2 = element + 1;
            }
            element2 += i2;
        }
        return element2;
    }

    public final int unit(String s, int start) {
        Intrinsics.checkNotNullParameter(s, "s");
        int core = core(s, start);
        while (core < s.length() && !StringsKt.contains$default((CharSequence) "\r\n", s.charAt(core), false, 2, (Object) null)) {
            if (!StringsKt.contains$default((CharSequence) "  \u2060\ufeff༌‑", s.charAt(core), false, 2, (Object) null)) {
                while (core < s.length() && StringsKt.contains$default((CharSequence) " \t", s.charAt(core), false, 2, (Object) null)) {
                    core++;
                }
                if (core >= s.length() || !closing(s, core)) {
                    break;
                }
                core += element(s, core);
            } else {
                core++;
                if (core < s.length() && !StringsKt.contains$default((CharSequence) "\r\n", s.charAt(core), false, 2, (Object) null)) {
                    core = core(s, core);
                }
            }
        }
        return core - start;
    }
}
