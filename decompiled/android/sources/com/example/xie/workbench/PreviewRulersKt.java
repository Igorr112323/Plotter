package com.example.xie.workbench;

import android.graphics.Canvas;
import android.graphics.Paint;
import androidx.compose.p000ui.graphics.AndroidCanvas_androidKt;
import androidx.compose.p000ui.graphics.ColorKt;
import androidx.compose.p000ui.graphics.drawscope.DrawScope;
import androidx.window.reflection.WindowExtensionsConstants;
import com.example.xie.p003ui.theme.CloudColors;
import com.tom_roush.pdfbox.contentstream.operator.OperatorName;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: PreviewRulers.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000>\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001aJ\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0000\u001a&\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0003H\u0000\u001a\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0003H\u0000\u001a\u0018\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0003H\u0000\u001a&\u0010\u0017\u001a\u00020\u0018*\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00012\u0006\u0010\u001b\u001a\u00020\u001c2\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0000¨\u0006\u001d"}, m444d2 = {"previewPaperLayout", "Lcom/example/xie/workbench/PreviewPaperLayout;", "viewportWidth", "", "viewportHeight", "paperWidthMm", "paperHeightMm", "density", "fontScale", "showRulers", "", "showCoordinates", "previewRulerTicks", "", "Lcom/example/xie/workbench/PreviewRulerTick;", "lengthMm", "pixelsPerMm", "rulerCentimetres", "", "mm", "previewRulerDescription", "widthMm", "heightMm", "drawPreviewRulers", "", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", WindowExtensionsConstants.LAYOUT_PACKAGE, "paint", "Landroid/graphics/Paint;", "app"}, m445k = 2, m446mv = {2, 2, 0}, m448xi = 48)
public final class PreviewRulersKt {
    public static final PreviewPaperLayout previewPaperLayout(float f, float f2, float f3, float f4, float f5, float f6, boolean z, boolean z2) {
        float f7 = 10.0f * f5 * f6;
        if (!z) {
            float fMin = Math.min(f / f3, f2 / f4) * 0.94f;
            return new PreviewPaperLayout((f - (f3 * fMin)) / 2.0f, (f2 - (f4 * fMin)) / 2.0f, f3, f4, fMin, f7);
        }
        float f8 = 8.0f * f5;
        float f9 = z2 ? 52.0f * f5 : 0.0f;
        float f10 = 3.5f * f7;
        float fMax = Math.max((14.0f * f5) + f10, f9);
        float fMax2 = Math.max((12.0f * f5) + f7, f9);
        float fMax3 = Math.max((4.0f * f5) + f10, f9);
        float fMax4 = Math.max((f5 * 6.0f) + f7, f9);
        float f11 = f8 * 2.0f;
        float fCoerceAtLeast = RangesKt.coerceAtLeast(((f - f11) - fMax) - fMax3, 1.0f);
        float fCoerceAtLeast2 = RangesKt.coerceAtLeast(((f2 - f11) - fMax2) - fMax4, 1.0f);
        float fMin2 = Math.min(fCoerceAtLeast / f3, fCoerceAtLeast2 / f4);
        return new PreviewPaperLayout(fMax + f8 + ((fCoerceAtLeast - (f3 * fMin2)) / 2.0f), f8 + fMax2 + ((fCoerceAtLeast2 - (f4 * fMin2)) / 2.0f), f3, f4, fMin2, f7);
    }

    public static final List<PreviewRulerTick> previewRulerTicks(float f, float f2, float f3) {
        int i;
        float f4 = f2 / f3;
        if (f4 >= 3.0f) {
            i = 1;
        } else {
            i = f4 >= 1.5f ? 5 : 10;
        }
        IntRange intRange = new IntRange(0, (int) (f / i));
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRange, 10));
        Iterator<Integer> it = intRange.iterator();
        while (true) {
            float f5 = 8.0f;
            if (!it.hasNext()) {
                break;
            }
            float fNextInt = ((IntIterator) it).nextInt() * i;
            int i2 = (int) fNextInt;
            boolean z = i2 % 10 == 0;
            if (!z) {
                f5 = i2 % 5 == 0 ? 5.0f : 3.0f;
            }
            arrayList.add(new PreviewRulerTick(fNextInt, f5, z, Math.abs(fNextInt - f) < 0.001f));
        }
        List<PreviewRulerTick> mutableList = CollectionsKt.toMutableList((Collection) arrayList);
        if (!((PreviewRulerTick) CollectionsKt.last((List) mutableList)).getEndpoint()) {
            mutableList.add(new PreviewRulerTick(f, 8.0f, false, true));
        }
        return mutableList;
    }

    public static final String rulerCentimetres(float f) {
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Float.valueOf(f / 10.0f)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return StringsKt.trimEnd(StringsKt.trimEnd(str, '0'), '.');
    }

    public static final String previewRulerDescription(float f, float f2) {
        return "顶部刻度尺 0 至 " + rulerCentimetres(f) + " 厘米，左侧刻度尺 0 至 " + rulerCentimetres(f2) + " 厘米；原点为纸张左上角，刻度随纸张比例显示。";
    }

    public static /* synthetic */ void drawPreviewRulers$default(DrawScope drawScope, PreviewPaperLayout previewPaperLayout, Paint paint, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        drawPreviewRulers(drawScope, previewPaperLayout, paint, z);
    }

    public static final void drawPreviewRulers(DrawScope drawScope, PreviewPaperLayout layout, Paint paint, boolean z) {
        Intrinsics.checkNotNullParameter(drawScope, "<this>");
        Intrinsics.checkNotNullParameter(layout, "layout");
        Intrinsics.checkNotNullParameter(paint, "paint");
        Canvas nativeCanvas = AndroidCanvas_androidKt.getNativeCanvas(drawScope.getDrawContext().getCanvas());
        float density = drawScope.getDensity();
        float f = density * 8.0f;
        float f2 = 3.0f * density;
        paint.reset();
        paint.setAntiAlias(true);
        paint.setTypeface(OpenFonts.INSTANCE.getUi());
        paint.setTextSize(layout.getLabelSize());
        paint.setStrokeWidth(0.8f * density);
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(ColorKt.m5420toArgb8_81llA(CloudColors.INSTANCE.m8558getLine0d7_KjU()));
        nativeCanvas.drawRect(layout.getLeft(), layout.getTop(), layout.getRight(), layout.getBottom(), paint);
        paint.setColor(ColorKt.m5420toArgb8_81llA(CloudColors.INSTANCE.m8559getMuted0d7_KjU()));
        nativeCanvas.drawLine(layout.getLeft(), layout.getTop(), layout.getRight(), layout.getTop(), paint);
        paint.setStyle(Paint.Style.FILL);
        float top = (((layout.getTop() - f) - f2) - paint.descent()) - (z ? 14.0f * density : 0.0f);
        float f3 = (-(paint.ascent() + paint.descent())) / 2.0f;
        paint.setTextAlign(Paint.Align.RIGHT);
        nativeCanvas.drawText(OperatorName.CONCAT, (layout.getLeft() - f) - f2, top, paint);
        drawPreviewRulers$axis(paint, density, layout, nativeCanvas, z, f2, top, f3, f, layout.getWidthMm(), true);
        drawPreviewRulers$axis(paint, density, layout, nativeCanvas, z, f2, top, f3, f, layout.getHeightMm(), false);
    }

    private static final void drawPreviewRulers$axis(Paint paint, float f, PreviewPaperLayout previewPaperLayout, Canvas canvas, boolean z, float f2, float f3, float f4, float f5, float f6, boolean z2) {
        float fontSpacing;
        float f7;
        Canvas canvas2;
        float fMeasureText;
        float left;
        Paint paint2 = paint;
        String strRulerCentimetres = rulerCentimetres(f6);
        float f8 = f6 / 10.0f;
        boolean z3 = Math.abs(f8 - ((float) Math.rint((double) f8))) < 1.0E-4f;
        if (z2) {
            fontSpacing = paint2.measureText(String.valueOf((int) f8));
            f7 = 5.0f;
        } else {
            fontSpacing = paint2.getFontSpacing();
            f7 = 3.0f;
        }
        int iCoerceAtLeast = RangesKt.coerceAtLeast((int) Math.ceil((fontSpacing + (f7 * f)) / (previewPaperLayout.getScale() * 10.0f)), 1);
        for (PreviewRulerTick previewRulerTick : previewRulerTicks(f6, previewPaperLayout.getScale(), f)) {
            float mm = (previewRulerTick.getMm() * previewPaperLayout.getScale()) + (z2 ? previewPaperLayout.getLeft() : previewPaperLayout.getTop());
            float lengthDp = previewRulerTick.getLengthDp() * f;
            paint2.setColor(ColorKt.m5420toArgb8_81llA(CloudColors.INSTANCE.m8559getMuted0d7_KjU()));
            if (z2) {
                canvas2 = canvas;
                canvas2.drawLine(mm, previewPaperLayout.getTop() - lengthDp, mm, previewPaperLayout.getTop(), paint2);
                paint2 = paint;
            } else {
                paint2 = paint;
                canvas2 = canvas;
                canvas2.drawLine(previewPaperLayout.getLeft() - lengthDp, mm, previewPaperLayout.getLeft(), mm, paint2);
                mm = mm;
            }
            String strRulerCentimetres2 = previewRulerTick.getEndpoint() ? strRulerCentimetres : rulerCentimetres(previewRulerTick.getMm());
            float f9 = 0.0f;
            if (previewRulerTick.getEndpoint()) {
                if (z2) {
                    paint2.setTextAlign(z3 ? Paint.Align.CENTER : Paint.Align.LEFT);
                    if (!z3) {
                        f9 = f2;
                    } else if (z) {
                        f9 = f * (-6.0f);
                    }
                    canvas2.drawText(strRulerCentimetres2, mm + f9, (z3 || z) ? f3 : (previewPaperLayout.getTop() - (lengthDp / 2.0f)) + f4, paint2);
                } else {
                    paint2.setTextAlign(Paint.Align.RIGHT);
                    canvas2.drawText(strRulerCentimetres2, (previewPaperLayout.getLeft() - f5) - f2, (mm + f2) - paint2.ascent(), paint2);
                }
            } else if (previewRulerTick.getMajor() && (((int) previewRulerTick.getMm()) / 10) % iCoerceAtLeast == 0) {
                float mm2 = (f6 - previewRulerTick.getMm()) * previewPaperLayout.getScale();
                if (z2 && z3) {
                    fMeasureText = ((paint2.measureText(strRulerCentimetres2) + paint2.measureText(strRulerCentimetres)) / 2.0f) + f2 + (z ? f * 6.0f : 0.0f);
                } else {
                    fMeasureText = (z2 ? paint2.measureText(strRulerCentimetres2) : paint2.getFontSpacing()) / 2.0f;
                }
                if (previewRulerTick.getMm() == 0.0f || mm2 >= fMeasureText) {
                    paint2.setTextAlign(z2 ? Paint.Align.CENTER : Paint.Align.RIGHT);
                    if (z2) {
                        if (z && previewRulerTick.getMm() == 0.0f) {
                            f9 = f * 6.0f;
                        }
                        left = mm + f9;
                    } else {
                        left = (previewPaperLayout.getLeft() - f5) - f2;
                    }
                    canvas2.drawText(strRulerCentimetres2, left, z2 ? f3 : mm + f4, paint2);
                }
            }
        }
    }
}
