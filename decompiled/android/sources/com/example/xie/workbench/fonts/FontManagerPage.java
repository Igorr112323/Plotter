package com.example.xie.workbench.fonts;

import com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.StandardStructureTypes;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.bouncycastle.jcajce.util.AnnotatedPrivateKey;

/* JADX INFO: compiled from: FontWorkspace.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m444d2 = {"Lcom/example/xie/workbench/fonts/FontManagerPage;", "", AnnotatedPrivateKey.LABEL, "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getLabel", "()Ljava/lang/String;", "Preview", "Ai", "Recording", StandardStructureTypes.FORMULA, "Download", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public enum FontManagerPage {
    Preview("字体预览"),
    Ai("AI造字"),
    Recording("字体录入"),
    Formula("公式录入"),
    Download("字体下载");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String label;

    public static EnumEntries<FontManagerPage> getEntries() {
        return $ENTRIES;
    }

    FontManagerPage(String str) {
        this.label = str;
    }

    public final String getLabel() {
        return this.label;
    }
}
