package com.example.xie.workbench.fonts;

import com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.StandardStructureTypes;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.bouncycastle.jcajce.util.AnnotatedPrivateKey;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: FontWorkspace.kt */
@Metadata(m443d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m444d2 = {"Lcom/example/xie/workbench/fonts/FontManagerPage;", "", AnnotatedPrivateKey.LABEL, "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getLabel", "()Ljava/lang/String;", "Preview", "Ai", "Recording", StandardStructureTypes.FORMULA, "Download", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class FontManagerPage {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ FontManagerPage[] $VALUES;
    private final String label;
    public static final FontManagerPage Preview = new FontManagerPage("Preview", 0, "字体预览");

    /* renamed from: Ai */
    public static final FontManagerPage f251Ai = new FontManagerPage("Ai", 1, "AI造字");
    public static final FontManagerPage Recording = new FontManagerPage("Recording", 2, "字体录入");
    public static final FontManagerPage Formula = new FontManagerPage(StandardStructureTypes.FORMULA, 3, "公式录入");
    public static final FontManagerPage Download = new FontManagerPage("Download", 4, "字体下载");

    private static final /* synthetic */ FontManagerPage[] $values() {
        return new FontManagerPage[]{Preview, f251Ai, Recording, Formula, Download};
    }

    public static EnumEntries<FontManagerPage> getEntries() {
        return $ENTRIES;
    }

    public static FontManagerPage valueOf(String str) {
        return (FontManagerPage) Enum.valueOf(FontManagerPage.class, str);
    }

    public static FontManagerPage[] values() {
        return (FontManagerPage[]) $VALUES.clone();
    }

    static {
        FontManagerPage[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private FontManagerPage(String str, int i, String str2) {
        this.label = str2;
    }

    public final String getLabel() {
        return this.label;
    }
}
