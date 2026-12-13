package com.example.xie.workbench.writing;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.i18n.TextBundle;

/* JADX INFO: compiled from: OutlineFontProvider.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J \u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH&J8\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000fH\u0016¨\u0006\u0012À\u0006\u0003"}, m444d2 = {"Lcom/example/xie/workbench/writing/OutlineFontProvider;", "", "supports", "", "name", "", "load", "Lcom/example/xie/workbench/writing/GfontData;", TextBundle.TEXT_ENTRY, "mode", "Lcom/example/xie/workbench/writing/TextGlyphPathMode;", "outlineLine", "", "Lcom/example/xie/workbench/writing/PenStroke;", "size", "", "x", "top", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public interface OutlineFontProvider {
    GfontData load(String name, String text, TextGlyphPathMode mode);

    default List<PenStroke> outlineLine(String name, String text, float size, float x, float top) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(text, "text");
        return null;
    }

    boolean supports(String name);

    /* JADX INFO: compiled from: OutlineFontProvider.kt */
    @Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static List<PenStroke> outlineLine(OutlineFontProvider outlineFontProvider, String name, String text, float f, float f2, float f3) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(text, "text");
            return OutlineFontProvider.super.outlineLine(name, text, f, f2, f3);
        }
    }
}
