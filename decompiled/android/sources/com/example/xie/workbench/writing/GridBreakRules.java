package com.example.xie.workbench.writing;

import com.tom_roush.pdfbox.contentstream.operator.OperatorName;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: GridBreakRules.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\f\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\r\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\fH\u0002J\u0016\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\fJ\u0016\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\fJ\u0010\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\fH\u0002J\u0016\u0010\u0013\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\fJ\u0018\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\fH\u0002J\u0018\u0010\u0016\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\fH\u0002J\u0016\u0010\u0017\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\fR\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0018"}, m444d2 = {"Lcom/example/xie/workbench/writing/GridBreakRules;", "", "<init>", "()V", "zeroWidth", "", OperatorName.CURVE_TO, "", "noStart", "", "noEnd", "category", "", "mark", "opening", OperatorName.CLOSE_AND_STROKE, OperatorName.SET_FLATNESS, "closing", "hangul", "element", "start", "word", "core", "unit", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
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
        char cCharAt = s.charAt(i);
        if (!StringsKt.contains$default((CharSequence) "\"'", cCharAt, false, 2, (Object) null)) {
            return StringsKt.contains$default((CharSequence) noEnd, cCharAt, false, 2, (Object) null) || CollectionsKt.listOf((Object[]) new Integer[]{21, 29}).contains(Integer.valueOf(category(cCharAt)));
        }
        int i3 = 0;
        for (int i4 = i - 1; i4 >= 0 && s.charAt(i4) != '\n' && s.charAt(i4) != '\r'; i4--) {
            if (s.charAt(i4) == cCharAt && (cCharAt != '\'' || i4 <= 0 || (i2 = i4 + 1) >= s.length() || !word(s, i4 - 1) || !word(s, i2))) {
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
        int iCodePointAt;
        Intrinsics.checkNotNullParameter(s, "s");
        int iCharCount = Character.charCount(s.codePointAt(start)) + start;
        int iCodePointAt2 = s.codePointAt(start);
        if (127462 <= iCodePointAt2 && iCodePointAt2 < 127488 && iCharCount < s.length() && 127462 <= (iCodePointAt = s.codePointAt(iCharCount)) && iCodePointAt < 127488) {
            iCharCount += Character.charCount(s.codePointAt(iCharCount));
        }
        int iHangul = hangul(iCodePointAt2);
        while (iCharCount < s.length()) {
            int iCodePointAt3 = s.codePointAt(iCharCount);
            int iHangul2 = hangul(iCodePointAt3);
            if ((iHangul == 1 && CollectionsKt.listOf((Object[]) new Integer[]{1, 2, 4, 5}).contains(Integer.valueOf(iHangul2))) || ((CollectionsKt.listOf((Object[]) new Integer[]{2, 4}).contains(Integer.valueOf(iHangul)) && CollectionsKt.listOf((Object[]) new Integer[]{2, 3}).contains(Integer.valueOf(iHangul2))) || (CollectionsKt.listOf((Object[]) new Integer[]{3, 5}).contains(Integer.valueOf(iHangul)) && iHangul2 == 3))) {
                iCharCount += Character.charCount(iCodePointAt3);
                iHangul = iHangul2;
            } else if (mark(Character.getType(iCodePointAt3)) || ((127995 <= iCodePointAt3 && iCodePointAt3 < 128000) || ((917536 <= iCodePointAt3 && iCodePointAt3 < 917632) || CollectionsKt.listOf((Object[]) new Integer[]{65438, 65439}).contains(Integer.valueOf(iCodePointAt3))))) {
                iCharCount += Character.charCount(iCodePointAt3);
                iHangul = 0;
            } else {
                if (iCodePointAt3 != 8205 || (i = iCharCount + 1) >= s.length() || CharsKt.isWhitespace(s.charAt(i))) {
                    break;
                }
                iCharCount += Character.charCount(s.codePointAt(i)) + 1;
            }
        }
        return iCharCount - start;
    }

    private final boolean word(String s, int i) {
        int iCodePointAt = s.codePointAt(i);
        if ((11904 > iCodePointAt || iCodePointAt >= 12544) && ((12784 > iCodePointAt || iCodePointAt >= 12800) && ((13312 > iCodePointAt || iCodePointAt >= 40960) && ((63744 > iCodePointAt || iCodePointAt >= 64256) && ((65382 > iCodePointAt || iCodePointAt >= 65440) && ((131072 > iCodePointAt || iCodePointAt >= 205744) && (3840 > iCodePointAt || iCodePointAt >= 4096))))))) {
            return CollectionsKt.listOf((Object[]) new Integer[]{1, 2, 3, 4, 5, 9, 10}).contains(Integer.valueOf(Character.getType(iCodePointAt)));
        }
        return false;
    }

    private final int core(String s, int start) {
        boolean zWord;
        int i;
        int iElement;
        int iElement2;
        int i2;
        int iElement3 = start;
        while (iElement3 < s.length() && StringsKt.contains$default((CharSequence) " \t", s.charAt(iElement3), false, 2, (Object) null)) {
            iElement3++;
        }
        while (iElement3 < s.length() && opening(s, iElement3)) {
            iElement3 += element(s, iElement3);
            while (iElement3 < s.length() && StringsKt.contains$default((CharSequence) " \t", s.charAt(iElement3), false, 2, (Object) null)) {
                iElement3++;
            }
        }
        if (iElement3 >= s.length() || StringsKt.contains$default((CharSequence) "\r\n", s.charAt(iElement3), false, 2, (Object) null)) {
            return Math.max(start + 1, iElement3);
        }
        int iElement4 = element(s, iElement3) + iElement3;
        char cCharAt = s.charAt(iElement3);
        boolean z = 3840 <= cCharAt && cCharAt < 4096 && Character.isLetter(s.charAt(iElement3));
        if (!z && !word(s, iElement3)) {
            return iElement4;
        }
        while (iElement4 < s.length()) {
            if (z) {
                char cCharAt2 = s.charAt(iElement4);
                zWord = 3840 <= cCharAt2 && cCharAt2 < 4096 && Character.isLetter(s.charAt(iElement4));
            } else {
                zWord = word(s, iElement4);
            }
            if (zWord) {
                iElement2 = element(s, iElement4);
            } else {
                if (!z && (i2 = iElement4 + 1) < s.length() && word(s, i2) && StringsKt.contains$default((CharSequence) "'’-‐‑_\u200c", s.charAt(iElement4), false, 2, (Object) null)) {
                    iElement = element(s, i2);
                } else {
                    if (z || !StringsKt.contains$default((CharSequence) ".,٫٬", s.charAt(iElement4), false, 2, (Object) null) || !Character.isDigit(s.charAt(iElement4 - 1)) || (i = iElement4 + 1) >= s.length() || !Character.isDigit(s.charAt(i))) {
                        break;
                    }
                    iElement = element(s, i);
                }
                iElement2 = iElement + 1;
            }
            iElement4 += iElement2;
        }
        return iElement4;
    }

    public final int unit(String s, int start) {
        Intrinsics.checkNotNullParameter(s, "s");
        int iCore = core(s, start);
        while (iCore < s.length() && !StringsKt.contains$default((CharSequence) "\r\n", s.charAt(iCore), false, 2, (Object) null)) {
            if (StringsKt.contains$default((CharSequence) "  \u2060\ufeff༌‑", s.charAt(iCore), false, 2, (Object) null)) {
                iCore++;
                if (iCore < s.length() && !StringsKt.contains$default((CharSequence) "\r\n", s.charAt(iCore), false, 2, (Object) null)) {
                    iCore = core(s, iCore);
                }
            } else {
                while (iCore < s.length() && StringsKt.contains$default((CharSequence) " \t", s.charAt(iCore), false, 2, (Object) null)) {
                    iCore++;
                }
                if (iCore >= s.length() || !closing(s, iCore)) {
                    break;
                }
                iCore += element(s, iCore);
            }
        }
        return iCore - start;
    }
}
