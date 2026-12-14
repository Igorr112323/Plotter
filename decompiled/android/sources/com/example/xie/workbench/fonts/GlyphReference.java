package com.example.xie.workbench.fonts;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import com.example.xie.workbench.OpenFonts;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: GlyphReference.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\f\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J.\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\t¨\u0006\u000e"}, m444d2 = {"Lcom/example/xie/workbench/fonts/GlyphReference;", "", "<init>", "()V", "render", "Landroid/graphics/Bitmap;", "character", "", "width", "", "height", "minimumTextSize", "", "color", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final class GlyphReference {
    public static final int $stable = 0;
    public static final GlyphReference INSTANCE = new GlyphReference();

    private GlyphReference() {
    }

    public final Bitmap render(char character, int width, int height, float minimumTextSize, int color) {
        if (width <= 0 || height <= 0) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        float f = height;
        float fMax = Math.max(minimumTextSize, 0.58f * f);
        float fMin = Math.min(1.0f, 256.0f / fMax);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(RangesKt.coerceAtLeast((int) Math.ceil(width * fMin), 1), RangesKt.coerceAtLeast((int) Math.ceil(f * fMin), 1), Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        Paint paint = new Paint(1);
        paint.setTypeface(OpenFonts.INSTANCE.getUi());
        paint.setTextAlign(Paint.Align.CENTER);
        paint.setTextSize(fMax * fMin);
        paint.setColor(color);
        if (character != 0 && paint.hasGlyph(String.valueOf(character))) {
            Paint.FontMetrics fontMetrics = paint.getFontMetrics();
            new Canvas(bitmapCreateBitmap).drawText(String.valueOf(character), bitmapCreateBitmap.getWidth() / 2.0f, ((bitmapCreateBitmap.getHeight() - fontMetrics.ascent) - fontMetrics.descent) / 2.0f, paint);
        }
        return bitmapCreateBitmap;
    }
}
