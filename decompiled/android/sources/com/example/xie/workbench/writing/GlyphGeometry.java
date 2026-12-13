package com.example.xie.workbench.writing;

import com.tom_roush.pdfbox.contentstream.operator.OperatorName;
import com.tom_roush.pdfbox.pdmodel.common.PDPageLabelRange;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlin.text.CharCategory;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;

/* compiled from: GlyphGeometry.kt */
@Metadata(m443d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001:\u00010B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J]\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u000f2\b\b\u0002\u0010\u0013\u001a\u00020\u00052\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u000f¢\u0006\u0002\u0010\u0016JB\u0010\u0017\u001a\u00020\u000f2\b\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u001b2\b\b\u0002\u0010\u0013\u001a\u00020\u0005J\u0016\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u001bJ\u0010\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J\u0016\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u001fJ:\u0010 \u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\"\u001a\u00020\u001f2\u0006\u0010#\u001a\u00020\u000f2\u0006\u0010$\u001a\u00020\u000fJ\"\u0010%\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010&\u001a\u00020\u000fJ\u001a\u0010'\u001a\u0004\u0018\u00010(2\b\u0010)\u001a\u0004\u0018\u00010(2\u0006\u0010*\u001a\u00020+J\u0016\u0010,\u001a\u00020+2\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010-\u001a\u00020.J\"\u0010/\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010*\u001a\u00020+¨\u00061"}, m444d2 = {"Lcom/example/xie/workbench/writing/GlyphGeometry;", "", "<init>", "()V", "cellCentered", "", OperatorName.CURVE_TO, "", "punctuation", "build", "", "Lcom/example/xie/workbench/writing/PenStroke;", "glyph", "Lcom/example/xie/workbench/writing/GfontGlyph;", "x", "", "bottom", "size", "source", "native", "character", "textCenterY", "(Lcom/example/xie/workbench/writing/GfontGlyph;FFFFZLjava/lang/Character;Ljava/lang/Float;)Ljava/util/List;", "advance", "char", "spacing", "e", "Lcom/example/xie/workbench/writing/WritingEffects;", "estimated", "inset", "baseline", "", "correctUpward", "strokes", OperatorName.CLOSE_FILL_NON_ZERO_AND_STROKE, "rowTop", "placementY", "keepWithinPaperY", "height", "tangent", "Lcom/example/xie/workbench/writing/PenPoint;", "point", OperatorName.SET_LINE_DASHPATTERN, "Lcom/example/xie/workbench/writing/GlyphGeometry$Deformation;", "pick", PDPageLabelRange.STYLE_ROMAN_LOWER, "Lcom/example/xie/workbench/writing/DesktopRandom;", "deform", "Deformation", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class GlyphGeometry {
    public static final int $stable = 0;
    public static final GlyphGeometry INSTANCE = new GlyphGeometry();

    /* compiled from: GlyphGeometry.kt */
    @Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    /* loaded from: classes3.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CharCategory.values().length];
            try {
                iArr[CharCategory.CONNECTOR_PUNCTUATION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CharCategory.DASH_PUNCTUATION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CharCategory.START_PUNCTUATION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[CharCategory.END_PUNCTUATION.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[CharCategory.INITIAL_QUOTE_PUNCTUATION.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[CharCategory.FINAL_QUOTE_PUNCTUATION.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[CharCategory.OTHER_PUNCTUATION.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private final float inset(int baseline) {
        if (baseline <= 80 || baseline >= 120) {
            return 0.0f;
        }
        return ((baseline <= 100 ? baseline - 80 : 120 - baseline) * 0.05f) / 20.0f;
    }

    private GlyphGeometry() {
    }

    private final boolean cellCentered(char c) {
        if (CursiveRules.INSTANCE.chinese(c)) {
            return true;
        }
        if ('0' <= c && c < ':') {
            return true;
        }
        if ('A' <= c && c < '[') {
            return true;
        }
        if ('a' <= c && c < '{') {
            return true;
        }
        if (65296 <= c && c < 65306) {
            return true;
        }
        if (65313 > c || c >= 65339) {
            return 65345 <= c && c < 65371;
        }
        return true;
    }

    private final boolean punctuation(char c) {
        switch (WhenMappings.$EnumSwitchMapping$0[CharsKt.getCategory(c).ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
                return true;
            default:
                return false;
        }
    }

    public static /* synthetic */ List build$default(GlyphGeometry glyphGeometry, GfontGlyph gfontGlyph, float f, float f2, float f3, float f4, boolean z, Character ch, Float f5, int i, Object obj) {
        Float f6;
        GlyphGeometry glyphGeometry2;
        GfontGlyph gfontGlyph2;
        float f7;
        float f8;
        float f9;
        float f10;
        boolean z2 = (i & 32) != 0 ? true : z;
        Character ch2 = (i & 64) != 0 ? null : ch;
        if ((i & 128) != 0) {
            f6 = null;
            gfontGlyph2 = gfontGlyph;
            f7 = f;
            f8 = f2;
            f9 = f3;
            f10 = f4;
            glyphGeometry2 = glyphGeometry;
        } else {
            f6 = f5;
            glyphGeometry2 = glyphGeometry;
            gfontGlyph2 = gfontGlyph;
            f7 = f;
            f8 = f2;
            f9 = f3;
            f10 = f4;
        }
        return glyphGeometry2.build(gfontGlyph2, f7, f8, f9, f10, z2, ch2, f6);
    }

    /* JADX WARN: Type inference failed for: r2v35, types: [T, java.util.List] */
    /* JADX WARN: Type inference failed for: r2v4, types: [T, java.util.List] */
    /* JADX WARN: Type inference failed for: r4v20, types: [T, java.util.List] */
    public final List<PenStroke> build(GfontGlyph glyph, float x, float bottom, float size, float source, boolean r25, Character character, Float textCenterY) {
        float floatValue;
        float f;
        int i;
        if (glyph == null || glyph.getPoints().size() < 2) {
            return CollectionsKt.emptyList();
        }
        float f2 = size / source;
        Iterator<T> it = glyph.getPoints().iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        float x2 = ((PenPoint) it.next()).getX();
        while (it.hasNext()) {
            x2 = Math.min(x2, ((PenPoint) it.next()).getX());
        }
        Iterator<T> it2 = glyph.getPoints().iterator();
        if (!it2.hasNext()) {
            throw new NoSuchElementException();
        }
        float x3 = ((PenPoint) it2.next()).getX();
        while (it2.hasNext()) {
            x3 = Math.max(x3, ((PenPoint) it2.next()).getX());
        }
        Iterator<T> it3 = glyph.getPoints().iterator();
        if (!it3.hasNext()) {
            throw new NoSuchElementException();
        }
        float y = ((PenPoint) it3.next()).getY();
        while (it3.hasNext()) {
            y = Math.max(y, ((PenPoint) it3.next()).getY());
        }
        float f3 = (x3 - x2) * f2;
        float f4 = 0.0f;
        float max = (!r25 || f3 <= 0.001f) ? 0.0f : Math.max(0.0f, (size - f3) * 0.5f);
        int i2 = 0;
        if (r25 && character != null && (cellCentered(character.charValue()) || StringsKt.contains$default((CharSequence) "—–…·", character.charValue(), false, 2, (Object) null))) {
            Iterator<T> it4 = glyph.getPoints().iterator();
            if (!it4.hasNext()) {
                throw new NoSuchElementException();
            }
            float y2 = ((PenPoint) it4.next()).getY();
            while (it4.hasNext()) {
                y2 = Math.min(y2, ((PenPoint) it4.next()).getY());
            }
            f4 = Math.max(0.0f, (size - ((y - y2) * f2)) * 0.5f);
        }
        if (r25) {
            floatValue = (character == null || StringsKt.contains$default((CharSequence) "—–…·", character.charValue(), false, 2, (Object) null) || !punctuation(character.charValue()) || textCenterY == null) ? (bottom - (y * f2)) - f4 : (bottom - (size * 0.5f)) - (textCenterY.floatValue() * f2);
        } else {
            floatValue = bottom - size;
        }
        float f5 = floatValue;
        ArrayList arrayList = new ArrayList();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new ArrayList();
        while (i2 < glyph.getPoints().size()) {
            List<Integer> types = glyph.getTypes();
            int intValue = ((i2 < 0 || i2 >= types.size()) ? 1 : types.get(i2)).intValue();
            PenPoint penPoint = glyph.getPoints().get(i2);
            int i3 = intValue & 7;
            if (i3 == 0) {
                if (((List) objectRef.element).size() > 1) {
                    arrayList.add(new PenStroke(CollectionsKt.toList((Iterable) objectRef.element), null, null, 0, 14, null));
                }
                objectRef.element = new ArrayList();
            }
            if (i3 == 3) {
                if (((Collection) objectRef.element).isEmpty() || (i = i2 + 2) >= glyph.getPoints().size() || (glyph.getTypes().get(i2 + 1).intValue() & 7) != 3 || (glyph.getTypes().get(i).intValue() & 7) != 3) {
                    throw new IllegalArgumentException("GFONT 曲线数据不完整".toString());
                }
                PenPoint penPoint2 = (PenPoint) CollectionsKt.last((List) objectRef.element);
                float f6 = max;
                PenPoint build$convert = build$convert(x, f6, r25, x2, f2, f5, penPoint);
                PenPoint build$convert2 = build$convert(x, f6, r25, x2, f2, f5, glyph.getPoints().get(i2 + 1));
                i2 += 2;
                float f7 = f2;
                build$curve(f7, objectRef, penPoint2, build$convert, build$convert2, build$convert(x, f6, r25, x2, f2, f5, glyph.getPoints().get(i2)), 0);
                f2 = f7;
                x2 = x2;
                f = f6;
                f5 = f5;
            } else {
                f = max;
                ((List) objectRef.element).add(build$convert(x, f, r25, x2, f2, f5, penPoint));
            }
            List<Integer> types2 = glyph.getTypes();
            if ((((i2 < 0 || i2 >= types2.size()) ? 1 : types2.get(i2)).intValue() & 128) != 0 && ((List) objectRef.element).size() > 1) {
                if (!Intrinsics.areEqual(CollectionsKt.last((List) objectRef.element), CollectionsKt.first((List) objectRef.element))) {
                    ((Collection) objectRef.element).add(CollectionsKt.first((List) objectRef.element));
                }
                arrayList.add(new PenStroke(CollectionsKt.toList((Iterable) objectRef.element), null, null, 0, 14, null));
                objectRef.element = new ArrayList();
            }
            i2++;
            max = f;
        }
        if (((List) objectRef.element).size() > 1) {
            arrayList.add(new PenStroke(CollectionsKt.toList((Iterable) objectRef.element), null, null, 0, 14, null));
        }
        return arrayList;
    }

    private static final PenPoint build$convert(float f, float f2, boolean z, float f3, float f4, float f5, PenPoint penPoint) {
        float f6 = f + f2;
        float x = penPoint.getX();
        if (!z) {
            f3 = 0.0f;
        }
        return new PenPoint(f6 + ((x - f3) * f4), f5 + (penPoint.getY() * f4));
    }

    private static final float build$curve$deviation(PenPoint penPoint, PenPoint penPoint2, PenPoint penPoint3) {
        float x = penPoint.getX() - penPoint2.getX();
        float y = penPoint.getY() - penPoint2.getY();
        float hypot = (float) Math.hypot(x, y);
        return hypot < 1.0E-6f ? (float) Math.hypot(penPoint3.getX() - penPoint2.getX(), penPoint3.getY() - penPoint2.getY()) : Math.abs((((y * penPoint3.getX()) - (x * penPoint3.getY())) + (penPoint.getX() * penPoint2.getY())) - (penPoint.getY() * penPoint2.getX())) / hypot;
    }

    private static final void build$curve(float f, Ref.ObjectRef<List<PenPoint>> objectRef, PenPoint penPoint, PenPoint penPoint2, PenPoint penPoint3, PenPoint penPoint4, int i) {
        if (i >= 12 || Math.max(build$curve$deviation(penPoint4, penPoint, penPoint2), build$curve$deviation(penPoint4, penPoint, penPoint3)) <= Math.max(1.0E-6f, Math.abs(f) * 0.45f)) {
            objectRef.element.add(penPoint4);
            return;
        }
        PenPoint build$curve$mid = build$curve$mid(penPoint, penPoint2);
        PenPoint build$curve$mid2 = build$curve$mid(penPoint2, penPoint3);
        PenPoint build$curve$mid3 = build$curve$mid(penPoint3, penPoint4);
        PenPoint build$curve$mid4 = build$curve$mid(build$curve$mid, build$curve$mid2);
        PenPoint build$curve$mid5 = build$curve$mid(build$curve$mid2, build$curve$mid3);
        PenPoint build$curve$mid6 = build$curve$mid(build$curve$mid4, build$curve$mid5);
        int i2 = i + 1;
        build$curve(f, objectRef, penPoint, build$curve$mid, build$curve$mid4, build$curve$mid6, i2);
        build$curve(f, objectRef, build$curve$mid6, build$curve$mid5, build$curve$mid3, penPoint4, i2);
    }

    private static final PenPoint build$curve$mid(PenPoint penPoint, PenPoint penPoint2) {
        return new PenPoint((penPoint.getX() + penPoint2.getX()) * 0.5f, (penPoint.getY() + penPoint2.getY()) * 0.5f);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00c6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final float advance(com.example.xie.workbench.writing.GfontGlyph r7, char r8, float r9, float r10, float r11, com.example.xie.workbench.writing.WritingEffects r12, boolean r13) {
        /*
            r6 = this;
            java.lang.String r6 = "e"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r6)
            r6 = 0
            r0 = 0
            r1 = 1065353216(0x3f800000, float:1.0)
            r2 = 2
            r3 = 0
            if (r13 != 0) goto L21
            float r9 = r9 + r11
            float r9 = r9 - r1
            java.lang.String r7 = r12.getWidthCharacters()
            java.lang.CharSequence r7 = (java.lang.CharSequence) r7
            boolean r6 = kotlin.text.StringsKt.contains$default(r7, r8, r0, r2, r6)
            if (r6 == 0) goto L1f
            float r3 = r12.getRightIncrease()
        L1f:
            float r9 = r9 + r3
            return r9
        L21:
            if (r7 == 0) goto L9b
            java.util.List r13 = r7.getPoints()
            int r13 = r13.size()
            if (r13 < r2) goto L9b
            java.util.List r13 = r7.getPoints()
            java.lang.Iterable r13 = (java.lang.Iterable) r13
            java.util.Iterator r13 = r13.iterator()
            boolean r4 = r13.hasNext()
            if (r4 == 0) goto L95
            java.lang.Object r4 = r13.next()
            com.example.xie.workbench.writing.PenPoint r4 = (com.example.xie.workbench.writing.PenPoint) r4
            float r4 = r4.getX()
        L47:
            boolean r5 = r13.hasNext()
            if (r5 == 0) goto L5c
            java.lang.Object r5 = r13.next()
            com.example.xie.workbench.writing.PenPoint r5 = (com.example.xie.workbench.writing.PenPoint) r5
            float r5 = r5.getX()
            float r4 = java.lang.Math.max(r4, r5)
            goto L47
        L5c:
            java.util.List r7 = r7.getPoints()
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            java.util.Iterator r7 = r7.iterator()
            boolean r13 = r7.hasNext()
            if (r13 == 0) goto L8f
            java.lang.Object r13 = r7.next()
            com.example.xie.workbench.writing.PenPoint r13 = (com.example.xie.workbench.writing.PenPoint) r13
            float r13 = r13.getX()
        L76:
            boolean r5 = r7.hasNext()
            if (r5 == 0) goto L8b
            java.lang.Object r5 = r7.next()
            com.example.xie.workbench.writing.PenPoint r5 = (com.example.xie.workbench.writing.PenPoint) r5
            float r5 = r5.getX()
            float r13 = java.lang.Math.min(r13, r5)
            goto L76
        L8b:
            float r4 = r4 - r13
            float r4 = r4 * r9
            float r4 = r4 / r10
            goto L9c
        L8f:
            java.util.NoSuchElementException r6 = new java.util.NoSuchElementException
            r6.<init>()
            throw r6
        L95:
            java.util.NoSuchElementException r6 = new java.util.NoSuchElementException
            r6.<init>()
            throw r6
        L9b:
            r4 = r3
        L9c:
            float r11 = r11 - r1
            r7 = 981668463(0x3a83126f, float:0.001)
            int r7 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
            if (r7 > 0) goto La6
        La4:
            float r9 = r9 + r11
            goto Lba
        La6:
            r7 = 1045220557(0x3e4ccccd, float:0.2)
            float r7 = r7 + r4
            float r10 = r7 + r11
            float r9 = r9 - r4
            r13 = 1056964608(0x3f000000, float:0.5)
            float r9 = r9 * r13
            float r9 = java.lang.Math.max(r3, r9)
            float r9 = r9 + r7
            int r7 = (r10 > r9 ? 1 : (r10 == r9 ? 0 : -1))
            if (r7 < 0) goto La4
            r9 = r10
        Lba:
            java.lang.String r7 = r12.getWidthCharacters()
            java.lang.CharSequence r7 = (java.lang.CharSequence) r7
            boolean r6 = kotlin.text.StringsKt.contains$default(r7, r8, r0, r2, r6)
            if (r6 == 0) goto Lca
            float r3 = r12.getRightIncrease()
        Lca:
            float r9 = r9 + r3
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.writing.GlyphGeometry.advance(com.example.xie.workbench.writing.GfontGlyph, char, float, float, float, com.example.xie.workbench.writing.WritingEffects, boolean):float");
    }

    public final float estimated(float advance, WritingEffects e) {
        Intrinsics.checkNotNullParameter(e, "e");
        return Math.max(0.0f, advance * Math.max(1.0f, Math.max(0.0f, (Math.max(e.getSizeMin(), e.getSizeMax()) / 100.0f) * (Math.max(e.getHorizontalMin(), e.getHorizontalMax()) / 100.0f))) * Math.max(0.0f, Math.max(e.getSpacingMin(), e.getSpacingMax()) / 100.0f));
    }

    public final float baseline(float size, int baseline) {
        int coerceIn = RangesKt.coerceIn(baseline, 0, 200);
        float f = (coerceIn - 100) / 100.0f;
        float f2 = 0.25f;
        if (f < 0.0f) {
            float f3 = -f;
            f2 = 0.25f + (0.79999995f * f3 * f3);
        }
        return ((-size) * inset(coerceIn)) + (f * size * f2);
    }

    public final List<PenStroke> correctUpward(List<PenStroke> strokes, float size, int b, float rowTop, float placementY) {
        Intrinsics.checkNotNullParameter(strokes, "strokes");
        InkBounds bounds = GlyphGeometryKt.bounds(strokes);
        if (bounds != null && b < 100) {
            float coerceAtLeast = (100 - RangesKt.coerceAtLeast(b, 0)) / 100.0f;
            float bottom = (rowTop - (0.03f * size)) - (bounds.getBottom() - placementY);
            float inset = (-size) * inset(b);
            final float baseline = ((inset - ((coerceAtLeast * size) * 0.25f)) + ((((bottom - (inset - (0.25f * size))) * coerceAtLeast) * coerceAtLeast) * coerceAtLeast)) - baseline(size, b);
            if (Math.abs(baseline) >= 1.0E-4f) {
                return GlyphGeometryKt.transform(strokes, new Function1() { // from class: com.example.xie.workbench.writing.GlyphGeometry$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return GlyphGeometry.correctUpward$lambda$9(baseline, (PenPoint) obj);
                    }
                });
            }
        }
        return strokes;
    }

    static final PenPoint correctUpward$lambda$9(float f, PenPoint it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new PenPoint(it.getX(), it.getY() + f);
    }

    public final List<PenStroke> keepWithinPaperY(List<PenStroke> strokes, float height) {
        Intrinsics.checkNotNullParameter(strokes, "strokes");
        InkBounds bounds = GlyphGeometryKt.bounds(strokes);
        if (bounds == null || height <= 0.0f || bounds.getBottom() - bounds.getTop() > height || (bounds.getTop() >= 0.0f && bounds.getBottom() <= height)) {
            return strokes;
        }
        final float bottom = bounds.getTop() < 0.0f ? -bounds.getTop() : height - bounds.getBottom();
        return GlyphGeometryKt.transform(strokes, new Function1() { // from class: com.example.xie.workbench.writing.GlyphGeometry$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GlyphGeometry.keepWithinPaperY$lambda$10(bottom, (PenPoint) obj);
            }
        });
    }

    static final PenPoint keepWithinPaperY$lambda$10(float f, PenPoint it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new PenPoint(it.getX(), it.getY() + f);
    }

    /* compiled from: GlyphGeometry.kt */
    @Metadata(m443d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J;\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001d"}, m444d2 = {"Lcom/example/xie/workbench/writing/GlyphGeometry$Deformation;", "", "size", "", "spacing", "horizontal", "vertical", "rotation", "<init>", "(FFFFF)V", "getSize", "()F", "getSpacing", "getHorizontal", "getVertical", "getRotation", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    public static final /* data */ class Deformation {
        public static final int $stable = 0;
        private final float horizontal;
        private final float rotation;
        private final float size;
        private final float spacing;
        private final float vertical;

        public static /* synthetic */ Deformation copy$default(Deformation deformation, float f, float f2, float f3, float f4, float f5, int i, Object obj) {
            if ((i & 1) != 0) {
                f = deformation.size;
            }
            if ((i & 2) != 0) {
                f2 = deformation.spacing;
            }
            if ((i & 4) != 0) {
                f3 = deformation.horizontal;
            }
            if ((i & 8) != 0) {
                f4 = deformation.vertical;
            }
            if ((i & 16) != 0) {
                f5 = deformation.rotation;
            }
            float f6 = f5;
            float f7 = f3;
            return deformation.copy(f, f2, f7, f4, f6);
        }

        /* renamed from: component1, reason: from getter */
        public final float getSize() {
            return this.size;
        }

        /* renamed from: component2, reason: from getter */
        public final float getSpacing() {
            return this.spacing;
        }

        /* renamed from: component3, reason: from getter */
        public final float getHorizontal() {
            return this.horizontal;
        }

        /* renamed from: component4, reason: from getter */
        public final float getVertical() {
            return this.vertical;
        }

        /* renamed from: component5, reason: from getter */
        public final float getRotation() {
            return this.rotation;
        }

        public final Deformation copy(float size, float spacing, float horizontal, float vertical, float rotation) {
            return new Deformation(size, spacing, horizontal, vertical, rotation);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Deformation)) {
                return false;
            }
            Deformation deformation = (Deformation) other;
            return Float.compare(this.size, deformation.size) == 0 && Float.compare(this.spacing, deformation.spacing) == 0 && Float.compare(this.horizontal, deformation.horizontal) == 0 && Float.compare(this.vertical, deformation.vertical) == 0 && Float.compare(this.rotation, deformation.rotation) == 0;
        }

        public int hashCode() {
            return (((((((Float.hashCode(this.size) * 31) + Float.hashCode(this.spacing)) * 31) + Float.hashCode(this.horizontal)) * 31) + Float.hashCode(this.vertical)) * 31) + Float.hashCode(this.rotation);
        }

        public String toString() {
            return "Deformation(size=" + this.size + ", spacing=" + this.spacing + ", horizontal=" + this.horizontal + ", vertical=" + this.vertical + ", rotation=" + this.rotation + ")";
        }

        public Deformation(float f, float f2, float f3, float f4, float f5) {
            this.size = f;
            this.spacing = f2;
            this.horizontal = f3;
            this.vertical = f4;
            this.rotation = f5;
        }

        public final float getHorizontal() {
            return this.horizontal;
        }

        public final float getRotation() {
            return this.rotation;
        }

        public final float getSize() {
            return this.size;
        }

        public final float getSpacing() {
            return this.spacing;
        }

        public final float getVertical() {
            return this.vertical;
        }
    }

    public final PenPoint tangent(PenPoint point, Deformation d) {
        Intrinsics.checkNotNullParameter(d, "d");
        if (point == null) {
            return null;
        }
        float x = point.getX() * d.getHorizontal();
        float y = point.getY() * d.getVertical();
        double rotation = (d.getRotation() * 3.141592653589793d) / 180.0d;
        float cos = (((float) Math.cos(rotation)) * x) - (((float) Math.sin(rotation)) * y);
        float sin = (x * ((float) Math.sin(rotation))) + (y * ((float) Math.cos(rotation)));
        float hypot = (float) Math.hypot(cos, sin);
        if (hypot < 1.0E-4f) {
            return null;
        }
        return new PenPoint(cos / hypot, sin / hypot);
    }

    public final Deformation pick(WritingEffects e, DesktopRandom r) {
        Intrinsics.checkNotNullParameter(e, "e");
        Intrinsics.checkNotNullParameter(r, "r");
        return new Deformation(r.percent(e.getSizeMin(), e.getSizeMax()) / 100.0f, r.percent(e.getSpacingMin(), e.getSpacingMax()) / 100.0f, r.percent(e.getHorizontalMin(), e.getHorizontalMax()) / 100.0f, r.percent(e.getVerticalMin(), e.getVerticalMax()) / 100.0f, r.percent(e.getRotationMin(), e.getRotationMax()));
    }

    public final List<PenStroke> deform(List<PenStroke> strokes, Deformation d) {
        InkBounds bounds;
        Intrinsics.checkNotNullParameter(strokes, "strokes");
        Intrinsics.checkNotNullParameter(d, "d");
        final float size = d.getSize() * d.getHorizontal();
        final float size2 = d.getSize() * d.getVertical();
        if ((Math.abs(size - 1.0f) < 1.0E-4f && Math.abs(size2 - 1.0f) < 1.0E-4f && Math.abs(d.getRotation()) < 1.0E-4f) || (bounds = GlyphGeometryKt.bounds(strokes)) == null) {
            return strokes;
        }
        final float left = (bounds.getLeft() + bounds.getRight()) * 0.5f;
        final float top = (bounds.getTop() + bounds.getBottom()) * 0.5f;
        double rotation = (d.getRotation() * 3.141592653589793d) / 180.0d;
        final float cos = (float) Math.cos(rotation);
        final float sin = (float) Math.sin(rotation);
        return GlyphGeometryKt.transform(strokes, new Function1() { // from class: com.example.xie.workbench.writing.GlyphGeometry$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GlyphGeometry.deform$lambda$11(left, size, top, size2, cos, sin, (PenPoint) obj);
            }
        });
    }

    static final PenPoint deform$lambda$11(float f, float f2, float f3, float f4, float f5, float f6, PenPoint it) {
        Intrinsics.checkNotNullParameter(it, "it");
        float x = (it.getX() - f) * f2;
        float y = (it.getY() - f3) * f4;
        return new PenPoint((f + (x * f5)) - (y * f6), f3 + (x * f6) + (y * f5));
    }
}
