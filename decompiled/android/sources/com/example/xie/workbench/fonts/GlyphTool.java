package com.example.xie.workbench.fonts;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.bouncycastle.jcajce.util.AnnotatedPrivateKey;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: FontWorkspace.kt */
@Metadata(m443d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, m444d2 = {"Lcom/example/xie/workbench/fonts/GlyphTool;", "", AnnotatedPrivateKey.LABEL, "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getLabel", "()Ljava/lang/String;", "Hand", "Pen", "Erase", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class GlyphTool {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ GlyphTool[] $VALUES;
    private final String label;
    public static final GlyphTool Hand = new GlyphTool("Hand", 0, "手写");
    public static final GlyphTool Pen = new GlyphTool("Pen", 1, "钢笔");
    public static final GlyphTool Erase = new GlyphTool("Erase", 2, "点选删线");

    private static final /* synthetic */ GlyphTool[] $values() {
        return new GlyphTool[]{Hand, Pen, Erase};
    }

    public static EnumEntries<GlyphTool> getEntries() {
        return $ENTRIES;
    }

    public static GlyphTool valueOf(String str) {
        return (GlyphTool) Enum.valueOf(GlyphTool.class, str);
    }

    public static GlyphTool[] values() {
        return (GlyphTool[]) $VALUES.clone();
    }

    static {
        GlyphTool[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private GlyphTool(String str, int i, String str2) {
        this.label = str2;
    }

    public final String getLabel() {
        return this.label;
    }
}
