package com.example.xie.workbench.writing;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PathDocument.kt */
@Metadata(m443d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m444d2 = {"Lcom/example/xie/workbench/writing/TextGlyphPathMode;", "", "<init>", "(Ljava/lang/String;I)V", "Auto", "Centerline", "Outline", "NativeSingleLine", "CursiveCenterline", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class TextGlyphPathMode {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TextGlyphPathMode[] $VALUES;
    public static final TextGlyphPathMode Auto = new TextGlyphPathMode("Auto", 0);
    public static final TextGlyphPathMode Centerline = new TextGlyphPathMode("Centerline", 1);
    public static final TextGlyphPathMode Outline = new TextGlyphPathMode("Outline", 2);
    public static final TextGlyphPathMode NativeSingleLine = new TextGlyphPathMode("NativeSingleLine", 3);
    public static final TextGlyphPathMode CursiveCenterline = new TextGlyphPathMode("CursiveCenterline", 4);

    private static final /* synthetic */ TextGlyphPathMode[] $values() {
        return new TextGlyphPathMode[]{Auto, Centerline, Outline, NativeSingleLine, CursiveCenterline};
    }

    public static EnumEntries<TextGlyphPathMode> getEntries() {
        return $ENTRIES;
    }

    public static TextGlyphPathMode valueOf(String str) {
        return (TextGlyphPathMode) Enum.valueOf(TextGlyphPathMode.class, str);
    }

    public static TextGlyphPathMode[] values() {
        return (TextGlyphPathMode[]) $VALUES.clone();
    }

    static {
        TextGlyphPathMode[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private TextGlyphPathMode(String str, int i) {
    }
}
