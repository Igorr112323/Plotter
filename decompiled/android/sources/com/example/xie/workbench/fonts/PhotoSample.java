package com.example.xie.workbench.fonts;

import android.graphics.Bitmap;
import com.example.xie.workbench.writing.PenStroke;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PhotoSampler.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\f\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\bHÆ\u0003J\t\u0010 \u001a\u00020\nHÆ\u0003J\t\u0010!\u001a\u00020\fHÆ\u0003J\t\u0010\"\u001a\u00020\fHÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003JU\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\u0003HÆ\u0001J\u0013\u0010%\u001a\u00020\f2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020(HÖ\u0001J\t\u0010)\u001a\u00020*HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\r\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0012¨\u0006+"}, m444d2 = {"Lcom/example/xie/workbench/fonts/PhotoSample;", "", "character", "", "strokes", "", "Lcom/example/xie/workbench/writing/PenStroke;", "confidence", "", "image", "Landroid/graphics/Bitmap;", "matchingOnly", "", "selected", "originalCharacter", "<init>", "(CLjava/util/List;FLandroid/graphics/Bitmap;ZZC)V", "getCharacter", "()C", "getStrokes", "()Ljava/util/List;", "getConfidence", "()F", "getImage", "()Landroid/graphics/Bitmap;", "getMatchingOnly", "()Z", "getSelected", "getOriginalCharacter", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "", "toString", "", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final /* data */ class PhotoSample {
    public static final int $stable = 8;
    private final char character;
    private final float confidence;
    private final Bitmap image;
    private final boolean matchingOnly;
    private final char originalCharacter;
    private final boolean selected;
    private final List<PenStroke> strokes;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PhotoSample copy$default(PhotoSample photoSample, char c, List list, float f, Bitmap bitmap, boolean z, boolean z2, char c2, int i, Object obj) {
        if ((i & 1) != 0) {
            c = photoSample.character;
        }
        if ((i & 2) != 0) {
            list = photoSample.strokes;
        }
        if ((i & 4) != 0) {
            f = photoSample.confidence;
        }
        if ((i & 8) != 0) {
            bitmap = photoSample.image;
        }
        if ((i & 16) != 0) {
            z = photoSample.matchingOnly;
        }
        if ((i & 32) != 0) {
            z2 = photoSample.selected;
        }
        if ((i & 64) != 0) {
            c2 = photoSample.originalCharacter;
        }
        boolean z3 = z2;
        char c3 = c2;
        boolean z4 = z;
        float f2 = f;
        return photoSample.copy(c, list, f2, bitmap, z4, z3, c3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final char getCharacter() {
        return this.character;
    }

    public final List<PenStroke> component2() {
        return this.strokes;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final float getConfidence() {
        return this.confidence;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Bitmap getImage() {
        return this.image;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getMatchingOnly() {
        return this.matchingOnly;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getSelected() {
        return this.selected;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final char getOriginalCharacter() {
        return this.originalCharacter;
    }

    public final PhotoSample copy(char character, List<PenStroke> strokes, float confidence, Bitmap image, boolean matchingOnly, boolean selected, char originalCharacter) {
        Intrinsics.checkNotNullParameter(strokes, "strokes");
        Intrinsics.checkNotNullParameter(image, "image");
        return new PhotoSample(character, strokes, confidence, image, matchingOnly, selected, originalCharacter);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PhotoSample)) {
            return false;
        }
        PhotoSample photoSample = (PhotoSample) other;
        return this.character == photoSample.character && Intrinsics.areEqual(this.strokes, photoSample.strokes) && Float.compare(this.confidence, photoSample.confidence) == 0 && Intrinsics.areEqual(this.image, photoSample.image) && this.matchingOnly == photoSample.matchingOnly && this.selected == photoSample.selected && this.originalCharacter == photoSample.originalCharacter;
    }

    public int hashCode() {
        return (((((((((((Character.hashCode(this.character) * 31) + this.strokes.hashCode()) * 31) + Float.hashCode(this.confidence)) * 31) + this.image.hashCode()) * 31) + Boolean.hashCode(this.matchingOnly)) * 31) + Boolean.hashCode(this.selected)) * 31) + Character.hashCode(this.originalCharacter);
    }

    public String toString() {
        return "PhotoSample(character=" + this.character + ", strokes=" + this.strokes + ", confidence=" + this.confidence + ", image=" + this.image + ", matchingOnly=" + this.matchingOnly + ", selected=" + this.selected + ", originalCharacter=" + this.originalCharacter + ")";
    }

    public PhotoSample(char c, List<PenStroke> strokes, float f, Bitmap image, boolean z, boolean z2, char c2) {
        Intrinsics.checkNotNullParameter(strokes, "strokes");
        Intrinsics.checkNotNullParameter(image, "image");
        this.character = c;
        this.strokes = strokes;
        this.confidence = f;
        this.image = image;
        this.matchingOnly = z;
        this.selected = z2;
        this.originalCharacter = c2;
    }

    public /* synthetic */ PhotoSample(char c, List list, float f, Bitmap bitmap, boolean z, boolean z2, char c2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(c, list, f, bitmap, z, (i & 32) != 0 ? false : z2, (i & 64) != 0 ? c : c2);
    }

    public final char getCharacter() {
        return this.character;
    }

    public final float getConfidence() {
        return this.confidence;
    }

    public final Bitmap getImage() {
        return this.image;
    }

    public final boolean getMatchingOnly() {
        return this.matchingOnly;
    }

    public final char getOriginalCharacter() {
        return this.originalCharacter;
    }

    public final boolean getSelected() {
        return this.selected;
    }

    public final List<PenStroke> getStrokes() {
        return this.strokes;
    }
}
