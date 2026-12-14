package com.example.xie.workbench.writing;

import androidx.core.text.util.LocalePreferences;
import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import com.tom_roush.pdfbox.contentstream.operator.OperatorName;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.bouncycastle.i18n.TextBundle;

/* JADX INFO: compiled from: CursiveConnector.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\f\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u000e\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\f\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\r\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0016\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0007J \u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0005R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0018"}, m444d2 = {"Lcom/example/xie/workbench/writing/CursiveRules;", "", "<init>", "()V", ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "", OperatorName.CURVE_TO, "", "letter", "", LocalePreferences.CalendarType.CHINESE, "kana", "hangul", "russian", "tibetan", "uyghur", "", "markOf", "base", "language", "Lcom/example/xie/workbench/writing/CursiveLanguage;", TextBundle.TEXT_ENTRY, "previous", "current", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final class CursiveRules {
    public static final int $stable = 0;
    public static final CursiveRules INSTANCE = new CursiveRules();
    private static final String uyghur = "ئاەبپتجچخدرزژسشغفقكگڭلمنھۋوۇۆۈېىي";

    private static final boolean language$english(char c) {
        if ('a' > c || c >= '{') {
            return 'A' <= c && c < '[';
        }
        return true;
    }

    private final boolean russian(char c) {
        return (1040 <= c && c < 1104) || c == 1025 || c == 1105;
    }

    public final boolean chinese(char c) {
        if (13312 <= c && c < 19904) {
            return true;
        }
        if (19968 > c || c >= 40960) {
            return 63744 <= c && c < 64256;
        }
        return true;
    }

    private CursiveRules() {
    }

    private final int type(char c) {
        return Character.getType(c);
    }

    private final boolean letter(char c) {
        return CollectionsKt.listOf((Object[]) new Integer[]{5, 4}).contains(Integer.valueOf(type(c)));
    }

    public final boolean kana(char c) {
        return ((12352 <= c && c < 12544) || ((12784 <= c && c < 12800) || (65382 <= c && c < 65440))) && letter(c);
    }

    private final boolean hangul(char c) {
        return ((4352 <= c && c < 4608) || ((12592 <= c && c < 12688) || ((43360 <= c && c < 43392) || ((44032 <= c && c < 55296) || (65440 <= c && c < 65501))))) && letter(c);
    }

    private final boolean tibetan(char c) {
        return 3840 <= c && c < 4096 && type(c) == 5;
    }

    public final boolean markOf(char base, char c) {
        return CollectionsKt.listOf((Object[]) new Integer[]{6, 8, 7}).contains(Integer.valueOf(type(c))) && ((tibetan(base) && 3840 <= c && c < 4096) || (StringsKt.contains$default((CharSequence) uyghur, base, false, 2, (Object) null) && ((1536 <= c && c < 1792) || ((1872 <= c && c < 1920) || (2208 <= c && c < 2304)))));
    }

    public final CursiveLanguage language(String text, int previous, int current) {
        Intrinsics.checkNotNullParameter(text, "text");
        if (previous < 0 || previous >= text.length() || current < 0 || current >= text.length() || current <= previous) {
            return null;
        }
        char cCharAt = text.charAt(previous);
        char cCharAt2 = text.charAt(current);
        Iterable iterableUntil = RangesKt.until(previous + 1, current);
        if (!(iterableUntil instanceof Collection) || !((Collection) iterableUntil).isEmpty()) {
            Iterator it = iterableUntil.iterator();
            while (it.hasNext()) {
                if (!INSTANCE.markOf(cCharAt, text.charAt(((IntIterator) it).nextInt()))) {
                    return null;
                }
            }
        }
        if (language$english(cCharAt) && language$english(cCharAt2)) {
            return CursiveLanguage.English;
        }
        if (russian(cCharAt) && russian(cCharAt2)) {
            return CursiveLanguage.Russian;
        }
        if (tibetan(cCharAt) && tibetan(cCharAt2)) {
            return CursiveLanguage.Tibetan;
        }
        if (StringsKt.contains$default((CharSequence) uyghur, cCharAt, false, 2, (Object) null) && StringsKt.contains$default((CharSequence) uyghur, cCharAt2, false, 2, (Object) null) && !StringsKt.contains$default((CharSequence) "اەدرزژوۇۆۈۋ", cCharAt, false, 2, (Object) null)) {
            return CursiveLanguage.Uyghur;
        }
        if (hangul(cCharAt) && hangul(cCharAt2)) {
            return CursiveLanguage.Korean;
        }
        if ((!chinese(cCharAt) && !kana(cCharAt)) || (!chinese(cCharAt2) && !kana(cCharAt2))) {
            return null;
        }
        while (previous > 0) {
            int i = previous - 1;
            if (!chinese(text.charAt(i)) && !kana(text.charAt(i))) {
                break;
            }
            previous--;
        }
        while (current < StringsKt.getLastIndex(text)) {
            int i2 = current + 1;
            if (!chinese(text.charAt(i2)) && !kana(text.charAt(i2))) {
                break;
            }
            current = i2;
        }
        Iterable intRange = new IntRange(previous, current);
        if (!(intRange instanceof Collection) || !((Collection) intRange).isEmpty()) {
            Iterator it2 = intRange.iterator();
            while (it2.hasNext()) {
                if (INSTANCE.kana(text.charAt(((IntIterator) it2).nextInt()))) {
                    return CursiveLanguage.Japanese;
                }
            }
        }
        return CursiveLanguage.Chinese;
    }
}
