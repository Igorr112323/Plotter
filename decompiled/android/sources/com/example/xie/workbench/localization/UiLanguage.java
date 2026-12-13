package com.example.xie.workbench.localization;

import java.util.Locale;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: UiLanguage.kt */
@Metadata(m443d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u0000 \u00162\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0016B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\u0012\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015j\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0017"}, m444d2 = {"Lcom/example/xie/workbench/localization/UiLanguage;", "", "code", "", "nativeName", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getCode", "()Ljava/lang/String;", "getNativeName", "SimplifiedChinese", "TraditionalChinese", "English", "Japanese", "German", "French", "Russian", "Italian", "locale", "Ljava/util/Locale;", "getLocale", "()Ljava/util/Locale;", "Companion", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class UiLanguage {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ UiLanguage[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private final String code;
    private final String nativeName;
    public static final UiLanguage SimplifiedChinese = new UiLanguage("SimplifiedChinese", 0, "zh-CN", "简体中文");
    public static final UiLanguage TraditionalChinese = new UiLanguage("TraditionalChinese", 1, "zh-TW", "繁體中文");
    public static final UiLanguage English = new UiLanguage("English", 2, "en-US", "English");
    public static final UiLanguage Japanese = new UiLanguage("Japanese", 3, "ja-JP", "日本語");
    public static final UiLanguage German = new UiLanguage("German", 4, "de-DE", "Deutsch");
    public static final UiLanguage French = new UiLanguage("French", 5, "fr-FR", "Français");
    public static final UiLanguage Russian = new UiLanguage("Russian", 6, "ru-RU", "Русский");
    public static final UiLanguage Italian = new UiLanguage("Italian", 7, "it-IT", "Italiano");

    private static final /* synthetic */ UiLanguage[] $values() {
        return new UiLanguage[]{SimplifiedChinese, TraditionalChinese, English, Japanese, German, French, Russian, Italian};
    }

    public static EnumEntries<UiLanguage> getEntries() {
        return $ENTRIES;
    }

    public static UiLanguage valueOf(String str) {
        return (UiLanguage) Enum.valueOf(UiLanguage.class, str);
    }

    public static UiLanguage[] values() {
        return (UiLanguage[]) $VALUES.clone();
    }

    private UiLanguage(String str, int i, String str2, String str3) {
        this.code = str2;
        this.nativeName = str3;
    }

    public final String getCode() {
        return this.code;
    }

    public final String getNativeName() {
        return this.nativeName;
    }

    static {
        UiLanguage[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
        INSTANCE = new Companion(null);
    }

    /* compiled from: UiLanguage.kt */
    @Metadata(m443d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, m444d2 = {"Lcom/example/xie/workbench/localization/UiLanguage$Companion;", "", "<init>", "()V", "parse", "Lcom/example/xie/workbench/localization/UiLanguage;", "value", "", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code restructure failed: missing block: B:11:0x0043, code lost:
        
            if (r6.equals("russian") == false) goto L84;
         */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x00b3, code lost:
        
            return com.example.xie.workbench.localization.UiLanguage.Russian;
         */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x004e, code lost:
        
            if (r6.equals("traditionalchinese") == false) goto L84;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x006a, code lost:
        
            return com.example.xie.workbench.localization.UiLanguage.TraditionalChinese;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x0059, code lost:
        
            if (r6.equals("zh-tw") == false) goto L84;
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x0064, code lost:
        
            if (r6.equals("zh-hk") == false) goto L84;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x0071, code lost:
        
            if (r6.equals("ru-ru") == false) goto L84;
         */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x007b, code lost:
        
            if (r6.equals("ja-jp") == false) goto L84;
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x00ef, code lost:
        
            return com.example.xie.workbench.localization.UiLanguage.Japanese;
         */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x0085, code lost:
        
            if (r6.equals("it-it") == false) goto L84;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x008f, code lost:
        
            if (r6.equals("fr-fr") == false) goto L84;
         */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x0107, code lost:
        
            return com.example.xie.workbench.localization.UiLanguage.French;
         */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x0099, code lost:
        
            if (r6.equals("en-us") == false) goto L84;
         */
        /* JADX WARN: Code restructure failed: missing block: B:37:0x0113, code lost:
        
            return com.example.xie.workbench.localization.UiLanguage.English;
         */
        /* JADX WARN: Code restructure failed: missing block: B:39:0x00a3, code lost:
        
            if (r6.equals("de-de") == false) goto L84;
         */
        /* JADX WARN: Code restructure failed: missing block: B:41:0x00fb, code lost:
        
            return com.example.xie.workbench.localization.UiLanguage.German;
         */
        /* JADX WARN: Code restructure failed: missing block: B:43:0x00ad, code lost:
        
            if (r6.equals("ru") == false) goto L84;
         */
        /* JADX WARN: Code restructure failed: missing block: B:45:0x00ba, code lost:
        
            if (r6.equals("ja") == false) goto L84;
         */
        /* JADX WARN: Code restructure failed: missing block: B:47:0x00c3, code lost:
        
            if (r6.equals("it") == false) goto L84;
         */
        /* JADX WARN: Code restructure failed: missing block: B:49:0x00cf, code lost:
        
            if (r6.equals("fr") == false) goto L84;
         */
        /* JADX WARN: Code restructure failed: missing block: B:51:0x00d8, code lost:
        
            if (r6.equals("en") == false) goto L84;
         */
        /* JADX WARN: Code restructure failed: missing block: B:53:0x00e1, code lost:
        
            if (r6.equals("de") == false) goto L84;
         */
        /* JADX WARN: Code restructure failed: missing block: B:55:0x00ea, code lost:
        
            if (r6.equals("japanese") == false) goto L84;
         */
        /* JADX WARN: Code restructure failed: missing block: B:57:0x00f6, code lost:
        
            if (r6.equals("german") == false) goto L84;
         */
        /* JADX WARN: Code restructure failed: missing block: B:59:0x0102, code lost:
        
            if (r6.equals("french") == false) goto L84;
         */
        /* JADX WARN: Code restructure failed: missing block: B:61:0x010e, code lost:
        
            if (r6.equals("english") == false) goto L84;
         */
        /* JADX WARN: Code restructure failed: missing block: B:6:0x0039, code lost:
        
            if (r6.equals("italian") == false) goto L84;
         */
        /* JADX WARN: Code restructure failed: missing block: B:8:0x00c8, code lost:
        
            return com.example.xie.workbench.localization.UiLanguage.Italian;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final com.example.xie.workbench.localization.UiLanguage parse(java.lang.String r7) {
            /*
                Method dump skipped, instructions count: 366
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.localization.UiLanguage.Companion.parse(java.lang.String):com.example.xie.workbench.localization.UiLanguage");
        }
    }

    public final Locale getLocale() {
        Locale forLanguageTag = Locale.forLanguageTag(this.code);
        Intrinsics.checkNotNullExpressionValue(forLanguageTag, "forLanguageTag(...)");
        return forLanguageTag;
    }
}
