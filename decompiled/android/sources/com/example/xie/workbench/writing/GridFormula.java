package com.example.xie.workbench.writing;

import androidx.window.reflection.WindowExtensionsConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.bouncycastle.i18n.TextBundle;

/* compiled from: GridFormula.kt */
@Metadata(m443d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\bÁ\u0002\u0018\u00002\u00020\u0001:\u0005!\"#$%B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J \u0010\u000b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r0\f2\u0006\u0010\u0006\u001a\u00020\u0007J\u001a\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0\u00112\u0006\u0010\u0006\u001a\u00020\u0007J\u0092\u0001\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00192\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00150\u001b2\u001e\u0010\u001c\u001a\u001a\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00150\u001d2\u0018\u0010\u001e\u001a\u0014\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00150\u001f2\u0014\b\u0002\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00150\u001bR\u000e\u0010\b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006&"}, m444d2 = {"Lcom/example/xie/workbench/writing/GridFormula;", "", "<init>", "()V", "contains", "", TextBundle.TEXT_ENTRY, "", "superscript", "subscript", "normal", "characters", "", "Lkotlin/Pair;", "", "", "scriptKinds", "", WindowExtensionsConstants.LAYOUT_PACKAGE, "Lcom/example/xie/workbench/writing/GridFormula$Result;", "width", "", "height", "defaultSize", "alignment", "Lcom/example/xie/workbench/writing/GridAlignment;", "scale", "Lkotlin/Function1;", "advance", "Lkotlin/Function3;", "baselineOffset", "Lkotlin/Function2;", "letterSpacing", "Box", "Glyph", "Result", "Node", "Parser", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class GridFormula {
    public static final int $stable = 0;
    public static final GridFormula INSTANCE = new GridFormula();
    private static final String normal = "0123456789+-=()";
    private static final String subscript = "₀₁₂₃₄₅₆₇₈₉₊₋₌₍₎";
    private static final String superscript = "⁰¹²³⁴⁵⁶⁷⁸⁹⁺⁻⁼⁽⁾";

    /* compiled from: GridFormula.kt */
    @Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[GridAlignment.values().length];
            try {
                iArr[GridAlignment.Center.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[GridAlignment.Right.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    static final float layout$lambda$2(int i) {
        return 0.0f;
    }

    private GridFormula() {
    }

    /* compiled from: GridFormula.kt */
    @Metadata(m443d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, m444d2 = {"Lcom/example/xie/workbench/writing/GridFormula$Box;", "", "width", "", "ascent", "descent", "<init>", "(FFF)V", "getWidth", "()F", "getAscent", "getDescent", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    public static final /* data */ class Box {
        public static final int $stable = 0;
        private final float ascent;
        private final float descent;
        private final float width;

        public Box() {
            this(0.0f, 0.0f, 0.0f, 7, null);
        }

        public static /* synthetic */ Box copy$default(Box box, float f, float f2, float f3, int i, Object obj) {
            if ((i & 1) != 0) {
                f = box.width;
            }
            if ((i & 2) != 0) {
                f2 = box.ascent;
            }
            if ((i & 4) != 0) {
                f3 = box.descent;
            }
            return box.copy(f, f2, f3);
        }

        /* renamed from: component1, reason: from getter */
        public final float getWidth() {
            return this.width;
        }

        /* renamed from: component2, reason: from getter */
        public final float getAscent() {
            return this.ascent;
        }

        /* renamed from: component3, reason: from getter */
        public final float getDescent() {
            return this.descent;
        }

        public final Box copy(float width, float ascent, float descent) {
            return new Box(width, ascent, descent);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Box)) {
                return false;
            }
            Box box = (Box) other;
            return Float.compare(this.width, box.width) == 0 && Float.compare(this.ascent, box.ascent) == 0 && Float.compare(this.descent, box.descent) == 0;
        }

        public int hashCode() {
            return (((Float.hashCode(this.width) * 31) + Float.hashCode(this.ascent)) * 31) + Float.hashCode(this.descent);
        }

        public String toString() {
            return "Box(width=" + this.width + ", ascent=" + this.ascent + ", descent=" + this.descent + ")";
        }

        public Box(float f, float f2, float f3) {
            this.width = f;
            this.ascent = f2;
            this.descent = f3;
        }

        public /* synthetic */ Box(float f, float f2, float f3, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? 0.0f : f, (i & 2) != 0 ? 0.0f : f2, (i & 4) != 0 ? 0.0f : f3);
        }

        public final float getAscent() {
            return this.ascent;
        }

        public final float getDescent() {
            return this.descent;
        }

        public final float getWidth() {
            return this.width;
        }
    }

    public final boolean contains(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        return new Regex("\\\\[A-Za-z]+|[\\^_]\\{").containsMatchIn(text);
    }

    /* compiled from: GridFormula.kt */
    @Metadata(m443d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\f\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0007HÆ\u0003JE\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020\u0005HÖ\u0001J\t\u0010!\u001a\u00020\"HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012¨\u0006#"}, m444d2 = {"Lcom/example/xie/workbench/writing/GridFormula$Glyph;", "", "character", "", "source", "", "size", "", "x", "baseline", "width", "<init>", "(CIFFFF)V", "getCharacter", "()C", "getSource", "()I", "getSize", "()F", "getX", "getBaseline", "getWidth", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    public static final /* data */ class Glyph {
        public static final int $stable = 0;
        private final float baseline;
        private final char character;
        private final float size;
        private final int source;
        private final float width;
        private final float x;

        public static /* synthetic */ Glyph copy$default(Glyph glyph, char c, int i, float f, float f2, float f3, float f4, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                c = glyph.character;
            }
            if ((i2 & 2) != 0) {
                i = glyph.source;
            }
            if ((i2 & 4) != 0) {
                f = glyph.size;
            }
            if ((i2 & 8) != 0) {
                f2 = glyph.x;
            }
            if ((i2 & 16) != 0) {
                f3 = glyph.baseline;
            }
            if ((i2 & 32) != 0) {
                f4 = glyph.width;
            }
            float f5 = f3;
            float f6 = f4;
            return glyph.copy(c, i, f, f2, f5, f6);
        }

        /* renamed from: component1, reason: from getter */
        public final char getCharacter() {
            return this.character;
        }

        /* renamed from: component2, reason: from getter */
        public final int getSource() {
            return this.source;
        }

        /* renamed from: component3, reason: from getter */
        public final float getSize() {
            return this.size;
        }

        /* renamed from: component4, reason: from getter */
        public final float getX() {
            return this.x;
        }

        /* renamed from: component5, reason: from getter */
        public final float getBaseline() {
            return this.baseline;
        }

        /* renamed from: component6, reason: from getter */
        public final float getWidth() {
            return this.width;
        }

        public final Glyph copy(char character, int source, float size, float x, float baseline, float width) {
            return new Glyph(character, source, size, x, baseline, width);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Glyph)) {
                return false;
            }
            Glyph glyph = (Glyph) other;
            return this.character == glyph.character && this.source == glyph.source && Float.compare(this.size, glyph.size) == 0 && Float.compare(this.x, glyph.x) == 0 && Float.compare(this.baseline, glyph.baseline) == 0 && Float.compare(this.width, glyph.width) == 0;
        }

        public int hashCode() {
            return (((((((((Character.hashCode(this.character) * 31) + Integer.hashCode(this.source)) * 31) + Float.hashCode(this.size)) * 31) + Float.hashCode(this.x)) * 31) + Float.hashCode(this.baseline)) * 31) + Float.hashCode(this.width);
        }

        public String toString() {
            return "Glyph(character=" + this.character + ", source=" + this.source + ", size=" + this.size + ", x=" + this.x + ", baseline=" + this.baseline + ", width=" + this.width + ")";
        }

        public Glyph(char c, int i, float f, float f2, float f3, float f4) {
            this.character = c;
            this.source = i;
            this.size = f;
            this.x = f2;
            this.baseline = f3;
            this.width = f4;
        }

        public final float getBaseline() {
            return this.baseline;
        }

        public final char getCharacter() {
            return this.character;
        }

        public final float getSize() {
            return this.size;
        }

        public final int getSource() {
            return this.source;
        }

        public final float getWidth() {
            return this.width;
        }

        public final float getX() {
            return this.x;
        }
    }

    /* compiled from: GridFormula.kt */
    @Metadata(m443d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BK\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\u0018\u0010\u0007\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b0\u0003\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0003¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0003J\u001b\u0010\u0015\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b0\u0003HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\n0\u0003HÆ\u0003JU\u0010\u0017\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\u001a\b\u0002\u0010\u0007\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b0\u00032\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\t2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\nHÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR#\u0010\u0007\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b0\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000f¨\u0006\u001d"}, m444d2 = {"Lcom/example/xie/workbench/writing/GridFormula$Result;", "", "glyphs", "", "Lcom/example/xie/workbench/writing/GridFormula$Glyph;", "strokes", "Lcom/example/xie/workbench/writing/PenStroke;", "order", "Lkotlin/Pair;", "", "", "strokeSources", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getGlyphs", "()Ljava/util/List;", "getStrokes", "getOrder", "getStrokeSources", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "toString", "", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    public static final /* data */ class Result {
        public static final int $stable = 8;
        private final List<Glyph> glyphs;
        private final List<Pair<Boolean, Integer>> order;
        private final List<Integer> strokeSources;
        private final List<PenStroke> strokes;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Result copy$default(Result result, List list, List list2, List list3, List list4, int i, Object obj) {
            if ((i & 1) != 0) {
                list = result.glyphs;
            }
            if ((i & 2) != 0) {
                list2 = result.strokes;
            }
            if ((i & 4) != 0) {
                list3 = result.order;
            }
            if ((i & 8) != 0) {
                list4 = result.strokeSources;
            }
            return result.copy(list, list2, list3, list4);
        }

        public final List<Glyph> component1() {
            return this.glyphs;
        }

        public final List<PenStroke> component2() {
            return this.strokes;
        }

        public final List<Pair<Boolean, Integer>> component3() {
            return this.order;
        }

        public final List<Integer> component4() {
            return this.strokeSources;
        }

        public final Result copy(List<Glyph> glyphs, List<PenStroke> strokes, List<Pair<Boolean, Integer>> order, List<Integer> strokeSources) {
            Intrinsics.checkNotNullParameter(glyphs, "glyphs");
            Intrinsics.checkNotNullParameter(strokes, "strokes");
            Intrinsics.checkNotNullParameter(order, "order");
            Intrinsics.checkNotNullParameter(strokeSources, "strokeSources");
            return new Result(glyphs, strokes, order, strokeSources);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Result)) {
                return false;
            }
            Result result = (Result) other;
            return Intrinsics.areEqual(this.glyphs, result.glyphs) && Intrinsics.areEqual(this.strokes, result.strokes) && Intrinsics.areEqual(this.order, result.order) && Intrinsics.areEqual(this.strokeSources, result.strokeSources);
        }

        public int hashCode() {
            return (((((this.glyphs.hashCode() * 31) + this.strokes.hashCode()) * 31) + this.order.hashCode()) * 31) + this.strokeSources.hashCode();
        }

        public String toString() {
            return "Result(glyphs=" + this.glyphs + ", strokes=" + this.strokes + ", order=" + this.order + ", strokeSources=" + this.strokeSources + ")";
        }

        public Result(List<Glyph> glyphs, List<PenStroke> strokes, List<Pair<Boolean, Integer>> order, List<Integer> strokeSources) {
            Intrinsics.checkNotNullParameter(glyphs, "glyphs");
            Intrinsics.checkNotNullParameter(strokes, "strokes");
            Intrinsics.checkNotNullParameter(order, "order");
            Intrinsics.checkNotNullParameter(strokeSources, "strokeSources");
            this.glyphs = glyphs;
            this.strokes = strokes;
            this.order = order;
            this.strokeSources = strokeSources;
        }

        public final List<Glyph> getGlyphs() {
            return this.glyphs;
        }

        public final List<Pair<Boolean, Integer>> getOrder() {
            return this.order;
        }

        public final List<Integer> getStrokeSources() {
            return this.strokeSources;
        }

        public final List<PenStroke> getStrokes() {
            return this.strokes;
        }
    }

    /* compiled from: GridFormula.kt */
    @Metadata(m443d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\f\n\u0000\n\u0002\u0010 \n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00000\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00000\bHÆ\u0003J7\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00000\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00000\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001d"}, m444d2 = {"Lcom/example/xie/workbench/writing/GridFormula$Node;", "", "kind", "", "source", "character", "", "children", "", "<init>", "(IICLjava/util/List;)V", "getKind", "()I", "getSource", "getCharacter", "()C", "getChildren", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    private static final /* data */ class Node {
        private final char character;
        private final List<Node> children;
        private final int kind;
        private final int source;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Node copy$default(Node node, int i, int i2, char c, List list, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i = node.kind;
            }
            if ((i3 & 2) != 0) {
                i2 = node.source;
            }
            if ((i3 & 4) != 0) {
                c = node.character;
            }
            if ((i3 & 8) != 0) {
                list = node.children;
            }
            return node.copy(i, i2, c, list);
        }

        /* renamed from: component1, reason: from getter */
        public final int getKind() {
            return this.kind;
        }

        /* renamed from: component2, reason: from getter */
        public final int getSource() {
            return this.source;
        }

        /* renamed from: component3, reason: from getter */
        public final char getCharacter() {
            return this.character;
        }

        public final List<Node> component4() {
            return this.children;
        }

        public final Node copy(int kind, int source, char character, List<Node> children) {
            Intrinsics.checkNotNullParameter(children, "children");
            return new Node(kind, source, character, children);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Node)) {
                return false;
            }
            Node node = (Node) other;
            return this.kind == node.kind && this.source == node.source && this.character == node.character && Intrinsics.areEqual(this.children, node.children);
        }

        public int hashCode() {
            return (((((Integer.hashCode(this.kind) * 31) + Integer.hashCode(this.source)) * 31) + Character.hashCode(this.character)) * 31) + this.children.hashCode();
        }

        public String toString() {
            return "Node(kind=" + this.kind + ", source=" + this.source + ", character=" + this.character + ", children=" + this.children + ")";
        }

        public Node(int i, int i2, char c, List<Node> children) {
            Intrinsics.checkNotNullParameter(children, "children");
            this.kind = i;
            this.source = i2;
            this.character = c;
            this.children = children;
        }

        public /* synthetic */ Node(int i, int i2, char c, List list, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(i, i2, (i3 & 4) != 0 ? ' ' : c, (i3 & 8) != 0 ? CollectionsKt.emptyList() : list);
        }

        public final char getCharacter() {
            return this.character;
        }

        public final List<Node> getChildren() {
            return this.children;
        }

        public final int getKind() {
            return this.kind;
        }

        public final int getSource() {
            return this.source;
        }
    }

    /* compiled from: GridFormula.kt */
    @Metadata(m443d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\f\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\u000e\u001a\u00020\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u0012\u001a\u00020\t¢\u0006\u0002\u0010\u0013J\u000e\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u0015"}, m444d2 = {"Lcom/example/xie/workbench/writing/GridFormula$Parser;", "", TextBundle.TEXT_ENTRY, "", "<init>", "(Ljava/lang/String;)V", "getText", "()Ljava/lang/String;", "index", "", "getIndex", "()I", "setIndex", "(I)V", "row", "Lcom/example/xie/workbench/writing/GridFormula$Node;", "terminator", "", "depth", "(Ljava/lang/Character;I)Lcom/example/xie/workbench/writing/GridFormula$Node;", "group", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    private static final class Parser {
        private int index;
        private final String text;

        public Parser(String text) {
            Intrinsics.checkNotNullParameter(text, "text");
            this.text = text;
        }

        public final String getText() {
            return this.text;
        }

        public final int getIndex() {
            return this.index;
        }

        public final void setIndex(int i) {
            this.index = i;
        }

        public static /* synthetic */ Node row$default(Parser parser, Character ch, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                ch = null;
            }
            if ((i2 & 2) != 0) {
                i = 0;
            }
            return parser.row(ch, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r16v1 */
        /* JADX WARN: Type inference failed for: r16v3 */
        /* JADX WARN: Type inference failed for: r16v4 */
        /* JADX WARN: Type inference failed for: r16v5 */
        /* JADX WARN: Type inference failed for: r16v6 */
        /* JADX WARN: Type inference failed for: r16v7 */
        public final Node row(Character terminator, int depth) {
            int i;
            boolean z;
            Node node;
            Node node2;
            ?? r16;
            if (depth >= 40) {
                throw new IllegalArgumentException("公式嵌套过深".toString());
            }
            int i2 = this.index;
            ArrayList arrayList = new ArrayList();
            while (this.index < this.text.length()) {
                char charAt = this.text.charAt(this.index);
                if (terminator != null && charAt == terminator.charValue()) {
                    this.index++;
                    return new Node(0, i2, (char) 0, arrayList, 4, null);
                }
                boolean invisible = NotePagination.INSTANCE.invisible(this.text.charAt(this.index));
                int i3 = this.index;
                if (invisible) {
                    this.index = i3 + 1;
                } else {
                    char c = '{';
                    Object obj = null;
                    if (StringsKt.startsWith$default(this.text, "\\reaction", i3, false, 4, (Object) null)) {
                        this.index += 9;
                        i = 2;
                        z = false;
                        r16 = 1;
                        node = new Node(5, i3, (char) 0, CollectionsKt.listOf(group(depth)), 4, null);
                    } else {
                        i = 2;
                        z = false;
                        if (StringsKt.startsWith$default(this.text, "\\frac", this.index, false, 4, (Object) null)) {
                            this.index += 5;
                            node = new Node(2, i3, (char) 0, CollectionsKt.listOf((Object[]) new Node[]{group(depth), group(depth)}), 4, null);
                            r16 = true;
                        } else if (StringsKt.startsWith$default(this.text, "\\sqrt", this.index, false, 4, (Object) null)) {
                            int i4 = this.index + 5;
                            this.index = i4;
                            if (i4 >= this.text.length() || this.text.charAt(this.index) != '[') {
                                node2 = new Node(0, this.index, (char) 0, null, 12, null);
                            } else {
                                this.index++;
                                node2 = row(']', depth + 1);
                            }
                            node = new Node(3, i3, (char) 0, CollectionsKt.listOf((Object[]) new Node[]{group(depth), node2}), 4, null);
                            r16 = true;
                        } else if (this.text.charAt(this.index) == '{') {
                            this.index++;
                            node = row('}', depth + 1);
                            r16 = true;
                        } else {
                            if (this.text.charAt(this.index) == '\\') {
                                throw new IllegalStateException("公式仅支持 \\frac、\\sqrt 和上下标".toString());
                            }
                            if (StringsKt.contains$default((CharSequence) "}]", this.text.charAt(this.index), false, 2, (Object) null)) {
                                throw new IllegalStateException("公式括号不匹配".toString());
                            }
                            int i5 = this.index;
                            String str = this.text;
                            this.index = i5 + 1;
                            node = new Node(1, i5, str.charAt(i5), null, 8, null);
                            r16 = true;
                        }
                    }
                    Node node3 = new Node(0, this.index, (char) 0, null, 12, null);
                    Node node4 = new Node(0, this.index, (char) 0, null, 12, null);
                    boolean z2 = z;
                    while (this.index < this.text.length()) {
                        char charAt2 = this.text.charAt(this.index);
                        if (StringsKt.contains$default("^_", charAt2, z, i, obj) && this.index + 1 < this.text.length() && this.text.charAt(this.index + 1) == c) {
                            this.index++;
                            Node group = group(depth);
                            if (charAt2 == '^') {
                                node3 = group;
                            } else {
                                node4 = group;
                            }
                            z2 = r16;
                        } else {
                            String str2 = GridFormula.superscript;
                            if (!StringsKt.contains$default(GridFormula.superscript, charAt2, z, i, obj) && !StringsKt.contains$default(GridFormula.subscript, charAt2, z, i, obj)) {
                                break;
                            }
                            boolean contains$default = StringsKt.contains$default(GridFormula.superscript, charAt2, z, i, obj);
                            if (!contains$default) {
                                str2 = GridFormula.subscript;
                            }
                            ArrayList arrayList2 = new ArrayList();
                            while (this.index < this.text.length()) {
                                String str3 = str2;
                                if (!StringsKt.contains$default(str3, this.text.charAt(this.index), z, i, obj)) {
                                    break;
                                }
                                int i6 = this.index;
                                boolean z3 = z;
                                String str4 = this.text;
                                int i7 = i;
                                int i8 = this.index;
                                this.index = i8 + 1;
                                arrayList2.add(new Node(1, i6, GridFormula.normal.charAt(StringsKt.indexOf$default((CharSequence) str3, str4.charAt(i8), 0, false, 6, (Object) null)), null, 8, null));
                                z = z3;
                                i = i7;
                                obj = null;
                            }
                            boolean z4 = z;
                            int i9 = i;
                            if (contains$default) {
                                node3 = new Node(0, this.index, (char) 0, arrayList2, 4, null);
                            } else {
                                node4 = new Node(0, this.index, (char) 0, arrayList2, 4, null);
                            }
                            z2 = r16;
                            z = z4;
                            i = i9;
                            c = '{';
                            obj = null;
                        }
                    }
                    boolean z5 = z;
                    int i10 = i;
                    Node node5 = node;
                    if (z2) {
                        Node[] nodeArr = new Node[3];
                        nodeArr[z5 ? 1 : 0] = node5;
                        nodeArr[r16] = node3;
                        nodeArr[i10] = node4;
                        node = new Node(4, i3, (char) 0, CollectionsKt.listOf((Object[]) nodeArr), 4, null);
                    }
                    arrayList.add(node);
                }
            }
            if (terminator != null) {
                throw new IllegalArgumentException(("公式缺少 " + terminator).toString());
            }
            return new Node(0, i2, (char) 0, arrayList, 4, null);
        }

        public final Node group(int depth) {
            while (this.index < this.text.length() && CharsKt.isWhitespace(this.text.charAt(this.index))) {
                this.index++;
            }
            if (this.index >= this.text.length() || this.text.charAt(this.index) != '{') {
                throw new IllegalArgumentException("公式内容需要花括号".toString());
            }
            this.index++;
            return row('}', depth + 1);
        }
    }

    public final List<Pair<Character, Integer>> characters(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        ArrayList arrayList = new ArrayList();
        characters$visit(arrayList, Parser.row$default(new Parser(text), null, 0, 3, null));
        return arrayList;
    }

    private static final void characters$visit(List<Pair<Character, Integer>> list, Node node) {
        if (node.getKind() == 1) {
            list.add(TuplesKt.m451to(Character.valueOf(node.getCharacter()), Integer.valueOf(node.getSource())));
        }
        Iterator<T> it = node.getChildren().iterator();
        while (it.hasNext()) {
            characters$visit(list, (Node) it.next());
        }
    }

    public final Map<Integer, Integer> scriptKinds(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        scriptKinds$visit$1(linkedHashMap, Parser.row$default(new Parser(text), null, 0, 3, null), 0);
        return linkedHashMap;
    }

    private static final void scriptKinds$visit$1(Map<Integer, Integer> map, Node node, int i) {
        if (node.getKind() == 1) {
            map.put(Integer.valueOf(node.getSource()), Integer.valueOf(i));
        }
        if (node.getKind() == 4) {
            scriptKinds$visit$1(map, node.getChildren().get(0), i);
            scriptKinds$visit$1(map, node.getChildren().get(1), 1);
            scriptKinds$visit$1(map, node.getChildren().get(2), -1);
        } else {
            Iterator<T> it = node.getChildren().iterator();
            while (it.hasNext()) {
                scriptKinds$visit$1(map, (Node) it.next(), i);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01bc A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.example.xie.workbench.writing.GridFormula.Result layout(java.lang.String r22, float r23, float r24, float r25, com.example.xie.workbench.writing.GridAlignment r26, kotlin.jvm.functions.Function1<? super java.lang.Integer, java.lang.Float> r27, kotlin.jvm.functions.Function3<? super java.lang.Character, ? super java.lang.Integer, ? super java.lang.Float, java.lang.Float> r28, kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super java.lang.Float, java.lang.Float> r29, kotlin.jvm.functions.Function1<? super java.lang.Integer, java.lang.Float> r30) {
        /*
            Method dump skipped, instructions count: 649
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.writing.GridFormula.layout(java.lang.String, float, float, float, com.example.xie.workbench.writing.GridAlignment, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function1):com.example.xie.workbench.writing.GridFormula$Result");
    }

    private static final float layout$spacing(Function1<? super Integer, Float> function1, float f, int i) {
        return Math.max(-Math.max(0.0f, f - 0.05f), function1.invoke(Integer.valueOf(i)).floatValue() - 1.0f);
    }

    private static final Box layout$measure(Function1<? super Integer, Float> function1, Function3<? super Character, ? super Integer, ? super Float, Float> function3, Function1<? super Integer, Float> function12, Node node, float f) {
        Float valueOf;
        int kind = node.getKind();
        if (kind == 1) {
            float floatValue = f * function1.invoke(Integer.valueOf(node.getSource())).floatValue();
            return new Box(function3.invoke(Character.valueOf(node.getCharacter()), Integer.valueOf(node.getSource()), Float.valueOf(floatValue)).floatValue(), CharsKt.isWhitespace(node.getCharacter()) ? 0.0f : 0.78f * floatValue, CharsKt.isWhitespace(node.getCharacter()) ? 0.0f : floatValue * 0.12f);
        }
        int i = 0;
        if (kind == 2) {
            float f2 = 0.66f * f;
            Box layout$measure = layout$measure(function1, function3, function12, node.getChildren().get(0), f2);
            Box layout$measure2 = layout$measure(function1, function3, function12, node.getChildren().get(1), f2);
            float max = Math.max(layout$measure.getWidth(), layout$measure2.getWidth()) + (0.32f * f);
            float f3 = f * 0.18f;
            return new Box(max, layout$measure.getAscent() + layout$measure.getDescent() + f3, layout$measure2.getAscent() + layout$measure2.getDescent() + f3);
        }
        if (kind == 3) {
            Box layout$measure3 = layout$measure(function1, function3, function12, node.getChildren().get(0), 0.88f * f);
            return new Box((0.58f * f) + layout$measure3.getWidth() + Math.max(0.0f, layout$measure(function1, function3, function12, node.getChildren().get(1), 0.42f * f).getWidth() - (0.18f * f)), Math.max(layout$measure3.getAscent() + (0.14f * f), 0.86f * f), Math.max(layout$measure3.getDescent(), f * 0.08f));
        }
        if (kind == 4) {
            Box layout$measure4 = layout$measure(function1, function3, function12, node.getChildren().get(0), f);
            float f4 = 0.62f * f;
            Box layout$measure5 = layout$measure(function1, function3, function12, node.getChildren().get(1), f4);
            Box layout$measure6 = layout$measure(function1, function3, function12, node.getChildren().get(2), f4);
            return new Box(layout$measure4.getWidth() + (Math.max(layout$measure5.getWidth(), layout$measure6.getWidth()) * 0.92f), Math.max(layout$measure4.getAscent(), node.getChildren().get(1).getChildren().isEmpty() ? 0.0f : (layout$measure4.getAscent() * 0.55f) + layout$measure5.getAscent()), Math.max(layout$measure4.getDescent(), node.getChildren().get(2).getChildren().isEmpty() ? 0.0f : (f * 0.22f) + layout$measure6.getAscent() + layout$measure6.getDescent()));
        }
        if (kind == 5) {
            Box layout$measure7 = layout$measure(function1, function3, function12, node.getChildren().get(0), 0.48f * f);
            return new Box(Math.max(1.5f * f, layout$measure7.getWidth() + (0.3f * f)), Math.max(0.78f * f, layout$measure7.getAscent() + layout$measure7.getDescent() + (0.45f * f)), f * 0.12f);
        }
        List<Node> children = node.getChildren();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(children, 10));
        Iterator<T> it = children.iterator();
        while (it.hasNext()) {
            arrayList.add(layout$measure(function1, function3, function12, (Node) it.next(), f));
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = arrayList2;
        double d = 0.0d;
        while (arrayList3.iterator().hasNext()) {
            d += ((Box) r11.next()).getWidth();
        }
        float f5 = (float) d;
        List dropLast = CollectionsKt.dropLast(arrayList2, 1);
        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(dropLast, 10));
        for (Object obj : dropLast) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            arrayList4.add(Double.valueOf(layout$spacing(function12, ((Box) obj).getWidth(), node.getChildren().get(i).getSource())));
            i = i2;
        }
        float sumOfDouble = f5 + ((float) CollectionsKt.sumOfDouble(arrayList4));
        Iterator it2 = arrayList3.iterator();
        Float f6 = null;
        if (it2.hasNext()) {
            float ascent = ((Box) it2.next()).getAscent();
            while (it2.hasNext()) {
                ascent = Math.max(ascent, ((Box) it2.next()).getAscent());
            }
            valueOf = Float.valueOf(ascent);
        } else {
            valueOf = null;
        }
        float floatValue2 = valueOf != null ? valueOf.floatValue() : 0.0f;
        Iterator it3 = arrayList3.iterator();
        if (it3.hasNext()) {
            float descent = ((Box) it3.next()).getDescent();
            while (it3.hasNext()) {
                descent = Math.max(descent, ((Box) it3.next()).getDescent());
            }
            f6 = Float.valueOf(descent);
        }
        return new Box(sumOfDouble, floatValue2, f6 != null ? f6.floatValue() : 0.0f);
    }

    private static final void layout$line(List<Pair<Boolean, Integer>> list, List<PenStroke> list2, List<Integer> list3, int i, PenPoint... penPointArr) {
        list.add(TuplesKt.m451to(false, Integer.valueOf(list2.size())));
        list3.add(Integer.valueOf(i));
        list2.add(new PenStroke(ArraysKt.toList(penPointArr), null, null, 0, 14, null));
    }

    private static final void layout$render(List<Pair<Boolean, Integer>> list, List<Glyph> list2, Function1<? super Integer, Float> function1, Function2<? super Integer, ? super Float, Float> function2, float f, Function3<? super Character, ? super Integer, ? super Float, Float> function3, Function1<? super Integer, Float> function12, List<PenStroke> list3, List<Integer> list4, Node node, float f2, float f3, float f4) {
        int i;
        float f5 = f4;
        Box layout$measure = layout$measure(function1, function3, function12, node, f5);
        int kind = node.getKind();
        if (kind == 1) {
            list.add(TuplesKt.m451to(true, Integer.valueOf(list2.size())));
            list2.add(new Glyph(node.getCharacter(), node.getSource(), function1.invoke(Integer.valueOf(node.getSource())).floatValue() * f4, f2, f3 + function2.invoke(Integer.valueOf(node.getSource()), Float.valueOf(f)).floatValue(), layout$measure.getWidth()));
            return;
        }
        if (kind == 2) {
            float f6 = f4 * 0.66f;
            Box layout$measure2 = layout$measure(function1, function3, function12, node.getChildren().get(0), f6);
            Box layout$measure3 = layout$measure(function1, function3, function12, node.getChildren().get(1), f6);
            float f7 = f3 - (0.02f * f4);
            float f8 = f4 * 0.13f;
            layout$render(list, list2, function1, function2, f, function3, function12, list3, list4, node.getChildren().get(0), f2 + ((layout$measure.getWidth() - layout$measure2.getWidth()) * 0.5f), (f7 - f8) - layout$measure2.getDescent(), f6);
            layout$render(list, list2, function1, function2, f, function3, function12, list3, list4, node.getChildren().get(1), f2 + ((layout$measure.getWidth() - layout$measure3.getWidth()) * 0.5f), f7 + f8 + layout$measure3.getAscent(), f6);
            float f9 = f4 * 0.05f;
            float floatValue = f7 + function2.invoke(Integer.valueOf(node.getSource()), Float.valueOf(f)).floatValue();
            layout$line(list, list3, list4, node.getSource(), new PenPoint(f2 + f9, floatValue), new PenPoint((f2 + layout$measure.getWidth()) - f9, floatValue));
            return;
        }
        if (kind == 3) {
            float f10 = f4 * 0.88f;
            Box layout$measure4 = layout$measure(function1, function3, function12, node.getChildren().get(0), f10);
            boolean isEmpty = node.getChildren().get(1).getChildren().isEmpty();
            float f11 = f2 + (!isEmpty ? f4 * 0.1f : 0.0f);
            float f12 = f11 + (0.53f * f4);
            float f13 = 0.1f * f4;
            float ascent = (f3 - layout$measure4.getAscent()) - f13;
            float floatValue2 = function2.invoke(Integer.valueOf(node.getSource()), Float.valueOf(f4)).floatValue();
            float f14 = 0.28f * f4;
            float f15 = ascent + (0.04f * f4) + floatValue2;
            layout$line(list, list3, list4, node.getSource(), new PenPoint(f11, (f3 - f14) + floatValue2), new PenPoint((0.14f * f4) + f11, (f3 - f13) + floatValue2), new PenPoint(f11 + f14, f15), new PenPoint(f12 + layout$measure4.getWidth(), f15));
            if (isEmpty) {
                i = 0;
            } else {
                i = 0;
                layout$render(list, list2, function1, function2, f, function3, function12, list3, list4, node.getChildren().get(1), f2, ascent + (0.08f * f4), f4 * 0.42f);
            }
            layout$render(list, list2, function1, function2, f, function3, function12, list3, list4, node.getChildren().get(i), f12, f3, f10);
            return;
        }
        if (kind == 4) {
            Box layout$measure5 = layout$measure(function1, function3, function12, node.getChildren().get(0), f5);
            layout$render(list, list2, function1, function2, f, function3, function12, list3, list4, node.getChildren().get(0), f2, f3, f5);
            float max = f2 + Math.max(0.25f * f4, layout$measure5.getWidth() - (f4 * 0.05f));
            float f16 = f4 * 0.62f;
            layout$render(list, list2, function1, function2, f, function3, function12, list3, list4, node.getChildren().get(1), max, f3 - (layout$measure5.getAscent() * 0.55f), f16);
            layout$render(list, list2, function1, function2, f, function3, function12, list3, list4, node.getChildren().get(2), max, f3 + (f4 * 0.3f), f16);
            return;
        }
        if (kind == 5) {
            float f17 = f5 * 0.48f;
            Box layout$measure6 = layout$measure(function1, function3, function12, node.getChildren().get(0), f17);
            float floatValue3 = function2.invoke(Integer.valueOf(node.getSource()), Float.valueOf(f5)).floatValue();
            float f18 = f3 - (f5 * 0.3f);
            layout$render(list, list2, function1, function2, f, function3, function12, list3, list4, node.getChildren().get(0), ((layout$measure.getWidth() - layout$measure6.getWidth()) * 0.5f) + f2, (f18 - (0.18f * f5)) - layout$measure6.getDescent(), f17);
            float f19 = f18 + floatValue3;
            layout$line(list, list3, list4, node.getSource(), new PenPoint(f2, f19), new PenPoint(layout$measure.getWidth() + f2, f19));
            float f20 = f18 + (0.15f * f5) + floatValue3;
            layout$line(list, list3, list4, node.getSource(), new PenPoint(f2, f20), new PenPoint(layout$measure.getWidth() + f2, f20));
            return;
        }
        float f21 = f2;
        int i2 = 0;
        for (Object obj : node.getChildren()) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Node node2 = (Node) obj;
            layout$render(list, list2, function1, function2, f, function3, function12, list3, list4, node2, f21, f3, f5);
            float f22 = f5;
            float width = layout$measure(function1, function3, function12, node2, f22).getWidth();
            f21 += width;
            if (i2 < CollectionsKt.getLastIndex(node.getChildren())) {
                f21 += layout$spacing(function12, width, node2.getSource());
            }
            f5 = f22;
            i2 = i3;
        }
    }

    private static final float layout$clamp(float f, Box box, float f2) {
        float f3 = 0.04f * f;
        return Math.max(box.getAscent() + f3, Math.min(f2, (f - box.getDescent()) - f3));
    }
}
