package com.example.xie.workbench;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.RectF;
import android.graphics.Typeface;
import com.example.xie.workbench.writing.GfontData;
import com.example.xie.workbench.writing.GfontGlyph;
import com.example.xie.workbench.writing.PenPoint;
import com.example.xie.workbench.writing.PenStroke;
import com.example.xie.workbench.writing.SfntFontInfo;
import com.example.xie.workbench.writing.TextGlyphPathMode;
import com.tom_roush.pdfbox.contentstream.operator.OperatorName;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: AndroidTypefaceFont.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\f\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\b\u0001\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0006\u0010\u0018\u001a\u00020\u0019J\u0010\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u0018\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u0016\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020 0\u00142\u0006\u0010!\u001a\u00020\"H\u0002J\u001e\u0010#\u001a\b\u0012\u0004\u0012\u00020 0\u00142\u0006\u0010!\u001a\u00020\"2\u0006\u0010$\u001a\u00020%H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000e\u001a\n \u0010*\u0004\u0018\u00010\u000f0\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0017X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006&"}, m444d2 = {"Lcom/example/xie/workbench/AndroidTypefaceFont;", "", "name", "", "file", "Ljava/io/File;", "faceIndex", "", "hash", "skeletonResolution", "<init>", "(Ljava/lang/String;Ljava/io/File;ILjava/lang/String;I)V", "info", "Lcom/example/xie/workbench/writing/SfntFontInfo;", "typeface", "Landroid/graphics/Typeface;", "kotlin.jvm.PlatformType", "paint", "Landroid/graphics/Paint;", "chars", "", "", "coverage", "", "data", "Lcom/example/xie/workbench/writing/GfontData;", "mode", "Lcom/example/xie/workbench/writing/TextGlyphPathMode;", "glyph", "Lcom/example/xie/workbench/writing/GfontGlyph;", OperatorName.CURVE_TO, "outline", "Lcom/example/xie/workbench/writing/PenStroke;", "path", "Landroid/graphics/Path;", "centreline", "cursive", "", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final class AndroidTypefaceFont {
    public static final int $stable = 8;
    private final List<Character> chars;
    private final Set<Character> coverage;
    private final String hash;
    private final SfntFontInfo info;
    private final String name;
    private final Paint paint;
    private final int skeletonResolution;
    private final Typeface typeface;

    public AndroidTypefaceFont(String name, File file, int i, String hash, int i2) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(hash, "hash");
        this.name = name;
        this.hash = hash;
        this.skeletonResolution = i2;
        SfntFontInfo sfntFontInfo = new SfntFontInfo(file, i);
        this.info = sfntFontInfo;
        Typeface typefaceBuild = new Typeface.Builder(file).setTtcIndex(i).build();
        this.typeface = typefaceBuild;
        Paint paint = new Paint(1);
        paint.setTypeface(typefaceBuild);
        paint.setTextSize(512.0f);
        this.paint = paint;
        List<Character> listCharacters = sfntFontInfo.characters();
        this.chars = listCharacters;
        this.coverage = CollectionsKt.toSet(listCharacters);
    }

    public /* synthetic */ AndroidTypefaceFont(String str, File file, int i, String str2, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, file, i, str2, (i3 & 16) != 0 ? 512 : i2);
    }

    public final GfontData data() {
        GfontData gfontDataMode = mode(TextGlyphPathMode.Auto);
        List listListOf = CollectionsKt.listOf((Object[]) new TextGlyphPathMode[]{TextGlyphPathMode.Outline, TextGlyphPathMode.Centerline, TextGlyphPathMode.CursiveCenterline});
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(listListOf, 10)), 16));
        for (Object obj : listListOf) {
            final TextGlyphPathMode textGlyphPathMode = (TextGlyphPathMode) obj;
            linkedHashMap.put(obj, new Function0() { // from class: com.example.xie.workbench.AndroidTypefaceFont$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return this.f$0.mode(textGlyphPathMode);
                }
            });
        }
        return GfontData.copy$default(gfontDataMode, null, null, 0.0f, 0.0f, null, null, null, false, null, linkedHashMap, 511, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final GfontData mode(TextGlyphPathMode mode) {
        return new GfontData(this.name, "", 512.0f, 512.0f, new AndroidTypefaceFont$mode$glyphs$1(this, mode), this.hash + ":" + mode, null, false, null, null, 832, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final synchronized GfontGlyph glyph(char c, TextGlyphPathMode mode) {
        ArrayList arrayList;
        ArrayList arrayList2;
        Path path = new Path();
        this.paint.getTextPath(String.valueOf(c), 0, 1, 0.0f, -this.paint.getFontMetrics().ascent, path);
        List<PenStroke> listOutline = mode == TextGlyphPathMode.Outline ? outline(path) : centreline(path, mode == TextGlyphPathMode.CursiveCenterline);
        arrayList = new ArrayList();
        arrayList2 = new ArrayList();
        Iterator<T> it = listOutline.iterator();
        while (it.hasNext()) {
            int i = 0;
            for (Object obj : ((PenStroke) it.next()).getPoints()) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                arrayList.add((PenPoint) obj);
                arrayList2.add(Integer.valueOf(i == 0 ? 0 : 1));
                i = i2;
            }
        }
        return new GfontGlyph(arrayList, arrayList2, null, null, 12, null);
    }

    private final List<PenStroke> outline(Path path) {
        ArrayList arrayList = new ArrayList();
        PathMeasure pathMeasure = new PathMeasure(path, false);
        do {
            float length = pathMeasure.getLength();
            if (length > 0.0f) {
                int iCoerceAtLeast = RangesKt.coerceAtLeast((int) Math.ceil(length / 1.2f), 1);
                float[] fArr = new float[2];
                ArrayList arrayList2 = arrayList;
                IntRange intRange = new IntRange(0, iCoerceAtLeast);
                ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRange, 10));
                Iterator<Integer> it = intRange.iterator();
                while (it.hasNext()) {
                    if (!pathMeasure.getPosTan((((IntIterator) it).nextInt() * length) / iCoerceAtLeast, fArr, null)) {
                        throw new IllegalStateException("Check failed.");
                    }
                    arrayList3.add(new PenPoint(fArr[0], fArr[1]));
                }
                arrayList2.add(new PenStroke(arrayList3, null, null, 0, 14, null));
            }
        } while (pathMeasure.nextContour());
        return arrayList;
    }

    private final List<PenStroke> centreline(Path path, boolean cursive) {
        RectF rectF = new RectF();
        path.computeBounds(rectF, true);
        if (rectF.isEmpty()) {
            return CollectionsKt.emptyList();
        }
        float fMin = Math.min(1.0f, this.skeletonResolution / Math.max(rectF.width(), rectF.height()));
        int iCeil = ((int) Math.ceil(rectF.width() * fMin)) + 36;
        int iCeil2 = ((int) Math.ceil(rectF.height() * fMin)) + 36;
        int i = iCeil * iCeil2;
        if (i >= 4000000) {
            throw new IllegalArgumentException("字形尺寸异常".toString());
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iCeil, iCeil2, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        int[] iArr = new int[i];
        try {
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            canvas.drawColor(-1);
            canvas.translate(18.0f - (rectF.left * fMin), 18.0f - (rectF.top * fMin));
            canvas.scale(fMin, fMin);
            Paint paint = new Paint(1);
            paint.setColor(-16777216);
            Unit unit = Unit.INSTANCE;
            canvas.drawPath(path, paint);
            bitmapCreateBitmap.getPixels(iArr, 0, iCeil, 0, 0, iCeil, iCeil2);
            bitmapCreateBitmap.recycle();
            boolean[] zArr = new boolean[i];
            for (int i2 = 0; i2 < i; i2++) {
                zArr[i2] = (iArr[i2] & 255) < 224;
            }
            List<PenStroke> listTrace = SkeletonPaths.INSTANCE.trace(zArr, iCeil, iCeil2, cursive);
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listTrace, 10));
            for (PenStroke penStroke : listTrace) {
                List<PenPoint> points = penStroke.getPoints();
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(points, 10));
                for (PenPoint penPoint : points) {
                    arrayList2.add(new PenPoint(((penPoint.getX() - 18.0f) / fMin) + rectF.left, ((penPoint.getY() - 18.0f) / fMin) + rectF.top));
                }
                arrayList.add(PenStroke.copy$default(penStroke, arrayList2, null, null, 0, 14, null));
            }
            return arrayList;
        } catch (Throwable th) {
            bitmapCreateBitmap.recycle();
            throw th;
        }
    }
}
