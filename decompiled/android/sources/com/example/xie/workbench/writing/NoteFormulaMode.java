package com.example.xie.workbench.writing;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.bouncycastle.jcajce.util.AnnotatedPrivateKey;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: NoteFormatting.kt */
@Metadata(m443d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, m444d2 = {"Lcom/example/xie/workbench/writing/NoteFormulaMode;", "", AnnotatedPrivateKey.LABEL, "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getLabel", "()Ljava/lang/String;", "Plain", "Math", "Physics", "Chemistry", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class NoteFormulaMode {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ NoteFormulaMode[] $VALUES;
    private final String label;
    public static final NoteFormulaMode Plain = new NoteFormulaMode("Plain", 0, "普通文字");
    public static final NoteFormulaMode Math = new NoteFormulaMode("Math", 1, "数学公式");
    public static final NoteFormulaMode Physics = new NoteFormulaMode("Physics", 2, "物理公式");
    public static final NoteFormulaMode Chemistry = new NoteFormulaMode("Chemistry", 3, "化学公式");

    private static final /* synthetic */ NoteFormulaMode[] $values() {
        return new NoteFormulaMode[]{Plain, Math, Physics, Chemistry};
    }

    public static EnumEntries<NoteFormulaMode> getEntries() {
        return $ENTRIES;
    }

    public static NoteFormulaMode valueOf(String str) {
        return (NoteFormulaMode) Enum.valueOf(NoteFormulaMode.class, str);
    }

    public static NoteFormulaMode[] values() {
        return (NoteFormulaMode[]) $VALUES.clone();
    }

    static {
        NoteFormulaMode[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private NoteFormulaMode(String str, int i, String str2) {
        this.label = str2;
    }

    public final String getLabel() {
        return this.label;
    }
}
