package com.example.xie.workbench.writing;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.bouncycastle.jcajce.util.AnnotatedPrivateKey;

/* JADX INFO: compiled from: NoteFormatting.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, m444d2 = {"Lcom/example/xie/workbench/writing/NoteFormulaMode;", "", AnnotatedPrivateKey.LABEL, "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getLabel", "()Ljava/lang/String;", "Plain", "Math", "Physics", "Chemistry", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public enum NoteFormulaMode {
    Plain("普通文字"),
    Math("数学公式"),
    Physics("物理公式"),
    Chemistry("化学公式");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String label;

    public static EnumEntries<NoteFormulaMode> getEntries() {
        return $ENTRIES;
    }

    NoteFormulaMode(String str) {
        this.label = str;
    }

    public final String getLabel() {
        return this.label;
    }
}
