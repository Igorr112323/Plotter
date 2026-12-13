package com.example.xie.workbench.table;

import android.graphics.Color;
import com.tom_roush.pdfbox.contentstream.operator.OperatorName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.i18n.TextBundle;

/* JADX INFO: compiled from: TablePdfImport.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0081\b\u0018\u00002\u00020\u0001BU\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\f\u001a\u00020\u0005\u0012\b\b\u0002\u0010\r\u001a\u00020\u0005¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\u0005HÆ\u0003J\t\u0010#\u001a\u00020\u0005HÆ\u0003J\t\u0010$\u001a\u00020\u0005HÆ\u0003J\t\u0010%\u001a\u00020\nHÆ\u0003J\t\u0010&\u001a\u00020\u0005HÆ\u0003J\t\u0010'\u001a\u00020\u0005HÆ\u0003J\t\u0010(\u001a\u00020\u0005HÆ\u0003Jc\u0010)\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\u0005HÆ\u0001J\u0013\u0010*\u001a\u00020\u001d2\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010,\u001a\u00020\nHÖ\u0001J\t\u0010-\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013R\u0011\u0010\f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0013R\u0011\u0010\r\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0013R\u0011\u0010\u001c\u001a\u00020\u001d8F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f¨\u0006."}, m444d2 = {"Lcom/example/xie/workbench/table/PdfCharacter;", "", TextBundle.TEXT_ENTRY, "", "x", "", OperatorName.CURVE_TO_REPLICATE_FINAL_POINT, "width", "height", "rgb", "", "readingX", "readingY", "advance", "<init>", "(Ljava/lang/String;FFFFIFFF)V", "getText", "()Ljava/lang/String;", "getX", "()F", "getY", "getWidth", "getHeight", "getRgb", "()I", "getReadingX", "getReadingY", "getAdvance", "red", "", "getRed", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final /* data */ class PdfCharacter {
    public static final int $stable = 0;
    private final float advance;
    private final float height;
    private final float readingX;
    private final float readingY;
    private final int rgb;
    private final String text;
    private final float width;
    private final float x;
    private final float y;

    public static /* synthetic */ PdfCharacter copy$default(PdfCharacter pdfCharacter, String str, float f, float f2, float f3, float f4, int i, float f5, float f6, float f7, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = pdfCharacter.text;
        }
        if ((i2 & 2) != 0) {
            f = pdfCharacter.x;
        }
        if ((i2 & 4) != 0) {
            f2 = pdfCharacter.y;
        }
        if ((i2 & 8) != 0) {
            f3 = pdfCharacter.width;
        }
        if ((i2 & 16) != 0) {
            f4 = pdfCharacter.height;
        }
        if ((i2 & 32) != 0) {
            i = pdfCharacter.rgb;
        }
        if ((i2 & 64) != 0) {
            f5 = pdfCharacter.readingX;
        }
        if ((i2 & 128) != 0) {
            f6 = pdfCharacter.readingY;
        }
        if ((i2 & 256) != 0) {
            f7 = pdfCharacter.advance;
        }
        float f8 = f6;
        float f9 = f7;
        int i3 = i;
        float f10 = f5;
        float f11 = f4;
        float f12 = f2;
        return pdfCharacter.copy(str, f, f12, f3, f11, i3, f10, f8, f9);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final float getX() {
        return this.x;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final float getY() {
        return this.y;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final float getWidth() {
        return this.width;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final float getHeight() {
        return this.height;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getRgb() {
        return this.rgb;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final float getReadingX() {
        return this.readingX;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final float getReadingY() {
        return this.readingY;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final float getAdvance() {
        return this.advance;
    }

    public final PdfCharacter copy(String text, float x, float y, float width, float height, int rgb, float readingX, float readingY, float advance) {
        Intrinsics.checkNotNullParameter(text, "text");
        return new PdfCharacter(text, x, y, width, height, rgb, readingX, readingY, advance);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PdfCharacter)) {
            return false;
        }
        PdfCharacter pdfCharacter = (PdfCharacter) other;
        return Intrinsics.areEqual(this.text, pdfCharacter.text) && Float.compare(this.x, pdfCharacter.x) == 0 && Float.compare(this.y, pdfCharacter.y) == 0 && Float.compare(this.width, pdfCharacter.width) == 0 && Float.compare(this.height, pdfCharacter.height) == 0 && this.rgb == pdfCharacter.rgb && Float.compare(this.readingX, pdfCharacter.readingX) == 0 && Float.compare(this.readingY, pdfCharacter.readingY) == 0 && Float.compare(this.advance, pdfCharacter.advance) == 0;
    }

    public int hashCode() {
        return (((((((((((((((this.text.hashCode() * 31) + Float.hashCode(this.x)) * 31) + Float.hashCode(this.y)) * 31) + Float.hashCode(this.width)) * 31) + Float.hashCode(this.height)) * 31) + Integer.hashCode(this.rgb)) * 31) + Float.hashCode(this.readingX)) * 31) + Float.hashCode(this.readingY)) * 31) + Float.hashCode(this.advance);
    }

    public String toString() {
        return "PdfCharacter(text=" + this.text + ", x=" + this.x + ", y=" + this.y + ", width=" + this.width + ", height=" + this.height + ", rgb=" + this.rgb + ", readingX=" + this.readingX + ", readingY=" + this.readingY + ", advance=" + this.advance + ")";
    }

    public PdfCharacter(String text, float f, float f2, float f3, float f4, int i, float f5, float f6, float f7) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.text = text;
        this.x = f;
        this.y = f2;
        this.width = f3;
        this.height = f4;
        this.rgb = i;
        this.readingX = f5;
        this.readingY = f6;
        this.advance = f7;
    }

    public /* synthetic */ PdfCharacter(String str, float f, float f2, float f3, float f4, int i, float f5, float f6, float f7, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, f, f2, f3, f4, i, (i2 & 64) != 0 ? f : f5, (i2 & 128) != 0 ? f2 : f6, (i2 & 256) != 0 ? f3 : f7);
    }

    public final float getHeight() {
        return this.height;
    }

    public final int getRgb() {
        return this.rgb;
    }

    public final String getText() {
        return this.text;
    }

    public final float getWidth() {
        return this.width;
    }

    public final float getX() {
        return this.x;
    }

    public final float getY() {
        return this.y;
    }

    public final float getAdvance() {
        return this.advance;
    }

    public final float getReadingX() {
        return this.readingX;
    }

    public final float getReadingY() {
        return this.readingY;
    }

    public final boolean getRed() {
        return Color.red(this.rgb) > 100 && ((double) Color.red(this.rgb)) > ((double) Color.green(this.rgb)) * 1.35d && ((double) Color.red(this.rgb)) > ((double) Color.blue(this.rgb)) * 1.35d;
    }
}
