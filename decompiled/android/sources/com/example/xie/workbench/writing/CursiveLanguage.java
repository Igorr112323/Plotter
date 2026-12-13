package com.example.xie.workbench.writing;

import com.tom_roush.pdfbox.contentstream.operator.OperatorName;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.jcajce.util.AnnotatedPrivateKey;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: CursiveSettings.kt */
@Metadata(m443d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B!\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018J\u0016\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014¨\u0006\u001b"}, m444d2 = {"Lcom/example/xie/workbench/writing/CursiveLanguage;", "", "key", "", AnnotatedPrivateKey.LABEL, "salt", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;I)V", "getKey", "()Ljava/lang/String;", "getLabel", "getSalt", "()I", "English", "Chinese", "Japanese", "Korean", "Russian", "Tibetan", "Uyghur", "setting", "Lcom/example/xie/workbench/writing/CursiveSetting;", "e", "Lcom/example/xie/workbench/writing/WritingEffects;", "update", OperatorName.CLOSE_AND_STROKE, "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class CursiveLanguage {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ CursiveLanguage[] $VALUES;
    private final String key;
    private final String label;
    private final int salt;
    public static final CursiveLanguage English = new CursiveLanguage("English", 0, "english", "英文", 1162757888);
    public static final CursiveLanguage Chinese = new CursiveLanguage("Chinese", 1, "simplifiedChinese", "中文", 1129206528);
    public static final CursiveLanguage Japanese = new CursiveLanguage("Japanese", 2, "japanese", "日文", 1246776832);
    public static final CursiveLanguage Korean = new CursiveLanguage("Korean", 3, "korean", "韩文", 1263489536);
    public static final CursiveLanguage Russian = new CursiveLanguage("Russian", 4, "russian", "俄文", 1381323520);
    public static final CursiveLanguage Tibetan = new CursiveLanguage("Tibetan", 5, "tibetan", "藏文", 1414087168);
    public static final CursiveLanguage Uyghur = new CursiveLanguage("Uyghur", 6, "uyghur", "维吾尔文", 1431914240);

    /* compiled from: CursiveSettings.kt */
    @Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CursiveLanguage.values().length];
            try {
                iArr[CursiveLanguage.English.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CursiveLanguage.Chinese.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CursiveLanguage.Japanese.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[CursiveLanguage.Korean.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[CursiveLanguage.Russian.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[CursiveLanguage.Tibetan.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[CursiveLanguage.Uyghur.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private static final /* synthetic */ CursiveLanguage[] $values() {
        return new CursiveLanguage[]{English, Chinese, Japanese, Korean, Russian, Tibetan, Uyghur};
    }

    public static EnumEntries<CursiveLanguage> getEntries() {
        return $ENTRIES;
    }

    public static CursiveLanguage valueOf(String str) {
        return (CursiveLanguage) Enum.valueOf(CursiveLanguage.class, str);
    }

    public static CursiveLanguage[] values() {
        return (CursiveLanguage[]) $VALUES.clone();
    }

    private CursiveLanguage(String str, int i, String str2, String str3, int i2) {
        this.key = str2;
        this.label = str3;
        this.salt = i2;
    }

    public final String getKey() {
        return this.key;
    }

    public final String getLabel() {
        return this.label;
    }

    public final int getSalt() {
        return this.salt;
    }

    static {
        CursiveLanguage[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    public final CursiveSetting setting(WritingEffects e) {
        Intrinsics.checkNotNullParameter(e, "e");
        switch (WhenMappings.$EnumSwitchMapping$0[ordinal()]) {
            case 1:
                return new CursiveSetting(e.getEnglishCursiveEnabled(), e.getEnglishCursiveFrequency());
            case 2:
                return new CursiveSetting(e.getSimplifiedChineseCursiveEnabled(), e.getSimplifiedChineseCursiveFrequency());
            case 3:
                return new CursiveSetting(e.getJapaneseCursiveEnabled(), e.getJapaneseCursiveFrequency());
            case 4:
                return new CursiveSetting(e.getKoreanCursiveEnabled(), e.getKoreanCursiveFrequency());
            case 5:
                return new CursiveSetting(e.getRussianCursiveEnabled(), e.getRussianCursiveFrequency());
            case 6:
                return new CursiveSetting(e.getTibetanCursiveEnabled(), e.getTibetanCursiveFrequency());
            case 7:
                return new CursiveSetting(e.getUyghurCursiveEnabled(), e.getUyghurCursiveFrequency());
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final WritingEffects update(WritingEffects e, CursiveSetting s) {
        Intrinsics.checkNotNullParameter(e, "e");
        Intrinsics.checkNotNullParameter(s, "s");
        int frequency = s.getFrequency();
        if (frequency < 0 || frequency >= 101) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        switch (WhenMappings.$EnumSwitchMapping$0[ordinal()]) {
            case 1:
                return WritingEffects.copy$default(e, 0, 0, 0, 0.0f, 0.0f, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, null, 0.0f, 0.0f, 0, s.getEnabled(), s.getFrequency(), false, 0, null, false, 0, false, 0, false, 0, false, 0, false, 0, null, null, -3145729, 31, null);
            case 2:
                return WritingEffects.copy$default(e, 0, 0, 0, 0.0f, 0.0f, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, null, 0.0f, 0.0f, 0, false, 0, s.getEnabled(), s.getFrequency(), null, false, 0, false, 0, false, 0, false, 0, false, 0, null, null, -12582913, 31, null);
            case 3:
                return WritingEffects.copy$default(e, 0, 0, 0, 0.0f, 0.0f, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, null, 0.0f, 0.0f, 0, false, 0, false, 0, null, s.getEnabled(), s.getFrequency(), false, 0, false, 0, false, 0, false, 0, null, null, -100663297, 31, null);
            case 4:
                return WritingEffects.copy$default(e, 0, 0, 0, 0.0f, 0.0f, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, null, 0.0f, 0.0f, 0, false, 0, false, 0, null, false, 0, s.getEnabled(), s.getFrequency(), false, 0, false, 0, false, 0, null, null, -402653185, 31, null);
            case 5:
                return WritingEffects.copy$default(e, 0, 0, 0, 0.0f, 0.0f, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, null, 0.0f, 0.0f, 0, false, 0, false, 0, null, false, 0, false, 0, s.getEnabled(), s.getFrequency(), false, 0, false, 0, null, null, -1610612737, 31, null);
            case 6:
                return WritingEffects.copy$default(e, 0, 0, 0, 0.0f, 0.0f, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, null, 0.0f, 0.0f, 0, false, 0, false, 0, null, false, 0, false, 0, false, 0, s.getEnabled(), s.getFrequency(), false, 0, null, null, Integer.MAX_VALUE, 30, null);
            case 7:
                return WritingEffects.copy$default(e, 0, 0, 0, 0.0f, 0.0f, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, null, 0.0f, 0.0f, 0, false, 0, false, 0, null, false, 0, false, 0, false, 0, false, 0, s.getEnabled(), s.getFrequency(), null, null, -1, 25, null);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
