package com.example.xie.p003ui.theme;

import androidx.compose.material3.Typography;
import androidx.compose.p000ui.graphics.Shadow;
import androidx.compose.p000ui.graphics.drawscope.DrawStyle;
import androidx.compose.p000ui.text.PlatformTextStyle;
import androidx.compose.p000ui.text.TextStyle;
import androidx.compose.p000ui.text.font.FontFamily;
import androidx.compose.p000ui.text.font.FontFamilyKt;
import androidx.compose.p000ui.text.font.FontKt;
import androidx.compose.p000ui.text.font.FontStyle;
import androidx.compose.p000ui.text.font.FontSynthesis;
import androidx.compose.p000ui.text.font.FontWeight;
import androidx.compose.p000ui.text.intl.LocaleList;
import androidx.compose.p000ui.text.style.BaselineShift;
import androidx.compose.p000ui.text.style.LineHeightStyle;
import androidx.compose.p000ui.text.style.TextDecoration;
import androidx.compose.p000ui.text.style.TextGeometricTransform;
import androidx.compose.p000ui.text.style.TextIndent;
import androidx.compose.p000ui.text.style.TextMotion;
import androidx.compose.p000ui.unit.TextUnitKt;
import com.example.xie.C1825R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Type.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000&\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\"\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\nH\u0002\"\u0011\u0010\u0000\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003\"\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m444d2 = {"UiFontFamily", "Landroidx/compose/ui/text/font/FontFamily;", "getUiFontFamily", "()Landroidx/compose/ui/text/font/FontFamily;", "textStyle", "Landroidx/compose/ui/text/TextStyle;", "size", "", "height", "weight", "Landroidx/compose/ui/text/font/FontWeight;", "Typography", "Landroidx/compose/material3/Typography;", "getTypography", "()Landroidx/compose/material3/Typography;", "app"}, m445k = 2, m446mv = {2, 2, 0}, m448xi = 48)
public final class TypeKt {
    private static final FontFamily UiFontFamily = FontFamilyKt.FontFamily(FontKt.m7690FontYpTlLL0$default(C1825R.font.noto_sans_sc_regular, FontWeight.INSTANCE.getNormal(), 0, 0, 12, null), FontKt.m7690FontYpTlLL0$default(C1825R.font.noto_sans_sc_bold, FontWeight.INSTANCE.getBold(), 0, 0, 12, null));
    private static final Typography Typography = new Typography(textStyle$default(57, 64, null, 4, null), textStyle$default(45, 52, null, 4, null), textStyle$default(36, 44, null, 4, null), textStyle(30, 38, FontWeight.INSTANCE.getBold()), textStyle(24, 32, FontWeight.INSTANCE.getBold()), textStyle$default(24, 32, null, 4, null), textStyle(20, 28, FontWeight.INSTANCE.getBold()), textStyle(16, 24, FontWeight.INSTANCE.getSemiBold()), textStyle(14, 21, FontWeight.INSTANCE.getSemiBold()), textStyle$default(16, 25, null, 4, null), textStyle$default(14, 22, null, 4, null), textStyle$default(12, 18, null, 4, null), textStyle(15, 22, FontWeight.INSTANCE.getSemiBold()), textStyle(13, 19, FontWeight.INSTANCE.getMedium()), textStyle(12, 18, FontWeight.INSTANCE.getMedium()));

    public static final FontFamily getUiFontFamily() {
        return UiFontFamily;
    }

    static /* synthetic */ TextStyle textStyle$default(int i, int i2, FontWeight fontWeight, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            fontWeight = FontWeight.INSTANCE.getNormal();
        }
        return textStyle(i, i2, fontWeight);
    }

    private static final TextStyle textStyle(int i, int i2, FontWeight fontWeight) {
        return new TextStyle(0L, TextUnitKt.getSp(i), fontWeight, (FontStyle) null, (FontSynthesis) null, UiFontFamily, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, TextUnitKt.getSp(i2), (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16646105, (DefaultConstructorMarker) null);
    }

    public static final Typography getTypography() {
        return Typography;
    }
}
