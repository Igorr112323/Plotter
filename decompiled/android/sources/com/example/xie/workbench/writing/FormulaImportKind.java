package com.example.xie.workbench.writing;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: FormulaImport.kt */
@Metadata(m443d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m444d2 = {"Lcom/example/xie/workbench/writing/FormulaImportKind;", "", "<init>", "(Ljava/lang/String;I)V", "MATH", "PHYSICS", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class FormulaImportKind {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ FormulaImportKind[] $VALUES;
    public static final FormulaImportKind MATH = new FormulaImportKind("MATH", 0);
    public static final FormulaImportKind PHYSICS = new FormulaImportKind("PHYSICS", 1);

    private static final /* synthetic */ FormulaImportKind[] $values() {
        return new FormulaImportKind[]{MATH, PHYSICS};
    }

    public static EnumEntries<FormulaImportKind> getEntries() {
        return $ENTRIES;
    }

    public static FormulaImportKind valueOf(String str) {
        return (FormulaImportKind) Enum.valueOf(FormulaImportKind.class, str);
    }

    public static FormulaImportKind[] values() {
        return (FormulaImportKind[]) $VALUES.clone();
    }

    static {
        FormulaImportKind[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private FormulaImportKind(String str, int i) {
    }
}
