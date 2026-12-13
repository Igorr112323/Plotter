package com.example.xie.workbench.fonts;

import androidx.core.app.NotificationCompat;
import androidx.core.text.util.LocalePreferences;
import com.example.xie.workbench.fonts.HandwritingStyle;
import com.example.xie.workbench.writing.FontWorkCancellationKt;
import com.example.xie.workbench.writing.GfontData;
import com.example.xie.workbench.writing.GlyphGeometry;
import com.example.xie.workbench.writing.GlyphGeometryKt;
import com.example.xie.workbench.writing.InkBounds;
import com.example.xie.workbench.writing.PenPoint;
import com.example.xie.workbench.writing.PenStroke;
import com.google.android.gms.common.Scopes;
import com.tom_roush.pdfbox.contentstream.operator.OperatorName;
import com.tom_roush.pdfbox.pdmodel.common.PDPageLabelRange;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;

/* compiled from: HandwritingStyle.kt */
@Metadata(m443d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\f\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u001c\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\bÁ\u0002\u0018\u00002\u00020\u0001:\u00045678B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0016\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u000bH\u0002J\u0018\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002J\u0016\u0010\u0011\u001a\u0004\u0018\u00010\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014J:\u0010\u0016\u001a\u00020\u00172\u0018\u0010\u0018\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00140\u00192\u0018\u0010\u001a\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00140\u0019J*\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0006\u001a\u00020\u0007J\u001c\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0002J\u001e\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u001e\u0010!\u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020 2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00070#H\u0002J&\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010!\u001a\u00020\u000fH\u0002Jl\u0010%\u001a\b\u0012\u0004\u0012\u00020&0\u00142\u0018\u0010\u0018\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00140\u00192\f\u0010'\u001a\b\u0012\u0004\u0012\u00020(0\u00142\u0006\u0010)\u001a\u00020(2\u0012\u0010*\u001a\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020 0+2\u001a\b\u0002\u0010,\u001a\u0014\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020/0-JT\u00100\u001a\u0002012\u0006\u00102\u001a\u00020&2\u0006\u0010)\u001a\u00020(2\u0018\u0010\u0018\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00140\u00192\u0006\u0010\u001f\u001a\u00020 2\u001a\b\u0002\u0010,\u001a\u0014\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020/0-J \u00103\u001a\u00020(2\u0018\u00104\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00140\u0019¨\u00069"}, m444d2 = {"Lcom/example/xie/workbench/fonts/HandwritingStyle;", "", "<init>", "()V", LocalePreferences.CalendarType.CHINESE, "", OperatorName.CURVE_TO, "", "median", "", "values", "", "distance", "", PDPageLabelRange.STYLE_LETTERS_LOWER, "Lcom/example/xie/workbench/writing/PenPoint;", OperatorName.CLOSE_FILL_NON_ZERO_AND_STROKE, "metrics", "Lcom/example/xie/workbench/fonts/HandwritingStyle$Metrics;", "strokes", "", "Lcom/example/xie/workbench/writing/PenStroke;", Scopes.PROFILE, "Lcom/example/xie/workbench/fonts/HandwritingStyle$Profile;", "samples", "", "references", "apply", "source", "fit", "raw", "data", "Lcom/example/xie/workbench/writing/GfontData;", "offset", "probes", "", "converted", "rank", "Lcom/example/xie/workbench/fonts/HandwritingStyle$Match;", "names", "", "characters", "load", "Lkotlin/Function1;", NotificationCompat.CATEGORY_PROGRESS, "Lkotlin/Function2;", "", "", "generate", "Lcom/example/xie/workbench/fonts/HandwritingStyle$Result;", "match", "signature", "glyphs", "Metrics", "Profile", "Match", "Result", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class HandwritingStyle {
    public static final int $stable = 0;
    public static final HandwritingStyle INSTANCE = new HandwritingStyle();

    private final boolean chinese(char c) {
        return 13312 <= c && c < 40960;
    }

    /* compiled from: HandwritingStyle.kt */
    @Metadata(m443d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0006\n\u0002\b \n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BS\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\tHÆ\u0003J\t\u0010$\u001a\u00020\u000bHÆ\u0003J\u0010\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001bJ\u0010\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001bJl\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010(J\u0013\u0010)\u001a\u00020\t2\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010+\u001a\u00020,HÖ\u0001J\t\u0010-\u001a\u00020.HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0015\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\u001a\u0010\u001bR\u0015\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\u001d\u0010\u001b¨\u0006/"}, m444d2 = {"Lcom/example/xie/workbench/fonts/HandwritingStyle$Metrics;", "", "cx", "", "cy", "width", "height", "slant", "hasSlant", "", "length", "", "hb", "vb", "<init>", "(FFFFFZDLjava/lang/Float;Ljava/lang/Float;)V", "getCx", "()F", "getCy", "getWidth", "getHeight", "getSlant", "getHasSlant", "()Z", "getLength", "()D", "getHb", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getVb", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(FFFFFZDLjava/lang/Float;Ljava/lang/Float;)Lcom/example/xie/workbench/fonts/HandwritingStyle$Metrics;", "equals", "other", "hashCode", "", "toString", "", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    public static final /* data */ class Metrics {
        public static final int $stable = 0;
        private final float cx;
        private final float cy;
        private final boolean hasSlant;
        private final Float hb;
        private final float height;
        private final double length;
        private final float slant;
        private final Float vb;
        private final float width;

        public static /* synthetic */ Metrics copy$default(Metrics metrics, float f, float f2, float f3, float f4, float f5, boolean z, double d, Float f6, Float f7, int i, Object obj) {
            if ((i & 1) != 0) {
                f = metrics.cx;
            }
            if ((i & 2) != 0) {
                f2 = metrics.cy;
            }
            if ((i & 4) != 0) {
                f3 = metrics.width;
            }
            if ((i & 8) != 0) {
                f4 = metrics.height;
            }
            if ((i & 16) != 0) {
                f5 = metrics.slant;
            }
            if ((i & 32) != 0) {
                z = metrics.hasSlant;
            }
            if ((i & 64) != 0) {
                d = metrics.length;
            }
            if ((i & 128) != 0) {
                f6 = metrics.hb;
            }
            if ((i & 256) != 0) {
                f7 = metrics.vb;
            }
            double d2 = d;
            float f8 = f5;
            boolean z2 = z;
            float f9 = f3;
            float f10 = f4;
            return metrics.copy(f, f2, f9, f10, f8, z2, d2, f6, f7);
        }

        /* renamed from: component1, reason: from getter */
        public final float getCx() {
            return this.cx;
        }

        /* renamed from: component2, reason: from getter */
        public final float getCy() {
            return this.cy;
        }

        /* renamed from: component3, reason: from getter */
        public final float getWidth() {
            return this.width;
        }

        /* renamed from: component4, reason: from getter */
        public final float getHeight() {
            return this.height;
        }

        /* renamed from: component5, reason: from getter */
        public final float getSlant() {
            return this.slant;
        }

        /* renamed from: component6, reason: from getter */
        public final boolean getHasSlant() {
            return this.hasSlant;
        }

        /* renamed from: component7, reason: from getter */
        public final double getLength() {
            return this.length;
        }

        /* renamed from: component8, reason: from getter */
        public final Float getHb() {
            return this.hb;
        }

        /* renamed from: component9, reason: from getter */
        public final Float getVb() {
            return this.vb;
        }

        public final Metrics copy(float cx, float cy, float width, float height, float slant, boolean hasSlant, double length, Float hb, Float vb) {
            return new Metrics(cx, cy, width, height, slant, hasSlant, length, hb, vb);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Metrics)) {
                return false;
            }
            Metrics metrics = (Metrics) other;
            return Float.compare(this.cx, metrics.cx) == 0 && Float.compare(this.cy, metrics.cy) == 0 && Float.compare(this.width, metrics.width) == 0 && Float.compare(this.height, metrics.height) == 0 && Float.compare(this.slant, metrics.slant) == 0 && this.hasSlant == metrics.hasSlant && Double.compare(this.length, metrics.length) == 0 && Intrinsics.areEqual((Object) this.hb, (Object) metrics.hb) && Intrinsics.areEqual((Object) this.vb, (Object) metrics.vb);
        }

        public int hashCode() {
            int hashCode = ((((((((((((Float.hashCode(this.cx) * 31) + Float.hashCode(this.cy)) * 31) + Float.hashCode(this.width)) * 31) + Float.hashCode(this.height)) * 31) + Float.hashCode(this.slant)) * 31) + Boolean.hashCode(this.hasSlant)) * 31) + Double.hashCode(this.length)) * 31;
            Float f = this.hb;
            int hashCode2 = (hashCode + (f == null ? 0 : f.hashCode())) * 31;
            Float f2 = this.vb;
            return hashCode2 + (f2 != null ? f2.hashCode() : 0);
        }

        public String toString() {
            return "Metrics(cx=" + this.cx + ", cy=" + this.cy + ", width=" + this.width + ", height=" + this.height + ", slant=" + this.slant + ", hasSlant=" + this.hasSlant + ", length=" + this.length + ", hb=" + this.hb + ", vb=" + this.vb + ")";
        }

        public Metrics(float f, float f2, float f3, float f4, float f5, boolean z, double d, Float f6, Float f7) {
            this.cx = f;
            this.cy = f2;
            this.width = f3;
            this.height = f4;
            this.slant = f5;
            this.hasSlant = z;
            this.length = d;
            this.hb = f6;
            this.vb = f7;
        }

        public final float getCx() {
            return this.cx;
        }

        public final float getCy() {
            return this.cy;
        }

        public final boolean getHasSlant() {
            return this.hasSlant;
        }

        public final Float getHb() {
            return this.hb;
        }

        public final float getHeight() {
            return this.height;
        }

        public final double getLength() {
            return this.length;
        }

        public final float getSlant() {
            return this.slant;
        }

        public final Float getVb() {
            return this.vb;
        }

        public final float getWidth() {
            return this.width;
        }
    }

    private HandwritingStyle() {
    }

    /* compiled from: HandwritingStyle.kt */
    @Metadata(m443d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BW\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003JY\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u0005HÆ\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020\u0003HÖ\u0001J\t\u0010%\u001a\u00020&HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011¨\u0006'"}, m444d2 = {"Lcom/example/xie/workbench/fonts/HandwritingStyle$Profile;", "", "pairs", "", "sx", "", "sy", "dx", "dy", "slant", "hb", "vb", "<init>", "(IFFFFFFF)V", "getPairs", "()I", "getSx", "()F", "getSy", "getDx", "getDy", "getSlant", "getHb", "getVb", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "toString", "", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    public static final /* data */ class Profile {
        public static final int $stable = 0;
        private final float dx;
        private final float dy;
        private final float hb;
        private final int pairs;
        private final float slant;
        private final float sx;
        private final float sy;
        private final float vb;

        public Profile() {
            this(0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 255, null);
        }

        public static /* synthetic */ Profile copy$default(Profile profile, int i, float f, float f2, float f3, float f4, float f5, float f6, float f7, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = profile.pairs;
            }
            if ((i2 & 2) != 0) {
                f = profile.sx;
            }
            if ((i2 & 4) != 0) {
                f2 = profile.sy;
            }
            if ((i2 & 8) != 0) {
                f3 = profile.dx;
            }
            if ((i2 & 16) != 0) {
                f4 = profile.dy;
            }
            if ((i2 & 32) != 0) {
                f5 = profile.slant;
            }
            if ((i2 & 64) != 0) {
                f6 = profile.hb;
            }
            if ((i2 & 128) != 0) {
                f7 = profile.vb;
            }
            float f8 = f6;
            float f9 = f7;
            float f10 = f4;
            float f11 = f5;
            return profile.copy(i, f, f2, f3, f10, f11, f8, f9);
        }

        /* renamed from: component1, reason: from getter */
        public final int getPairs() {
            return this.pairs;
        }

        /* renamed from: component2, reason: from getter */
        public final float getSx() {
            return this.sx;
        }

        /* renamed from: component3, reason: from getter */
        public final float getSy() {
            return this.sy;
        }

        /* renamed from: component4, reason: from getter */
        public final float getDx() {
            return this.dx;
        }

        /* renamed from: component5, reason: from getter */
        public final float getDy() {
            return this.dy;
        }

        /* renamed from: component6, reason: from getter */
        public final float getSlant() {
            return this.slant;
        }

        /* renamed from: component7, reason: from getter */
        public final float getHb() {
            return this.hb;
        }

        /* renamed from: component8, reason: from getter */
        public final float getVb() {
            return this.vb;
        }

        public final Profile copy(int pairs, float sx, float sy, float dx, float dy, float slant, float hb, float vb) {
            return new Profile(pairs, sx, sy, dx, dy, slant, hb, vb);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Profile)) {
                return false;
            }
            Profile profile = (Profile) other;
            return this.pairs == profile.pairs && Float.compare(this.sx, profile.sx) == 0 && Float.compare(this.sy, profile.sy) == 0 && Float.compare(this.dx, profile.dx) == 0 && Float.compare(this.dy, profile.dy) == 0 && Float.compare(this.slant, profile.slant) == 0 && Float.compare(this.hb, profile.hb) == 0 && Float.compare(this.vb, profile.vb) == 0;
        }

        public int hashCode() {
            return (((((((((((((Integer.hashCode(this.pairs) * 31) + Float.hashCode(this.sx)) * 31) + Float.hashCode(this.sy)) * 31) + Float.hashCode(this.dx)) * 31) + Float.hashCode(this.dy)) * 31) + Float.hashCode(this.slant)) * 31) + Float.hashCode(this.hb)) * 31) + Float.hashCode(this.vb);
        }

        public String toString() {
            return "Profile(pairs=" + this.pairs + ", sx=" + this.sx + ", sy=" + this.sy + ", dx=" + this.dx + ", dy=" + this.dy + ", slant=" + this.slant + ", hb=" + this.hb + ", vb=" + this.vb + ")";
        }

        public Profile(int i, float f, float f2, float f3, float f4, float f5, float f6, float f7) {
            this.pairs = i;
            this.sx = f;
            this.sy = f2;
            this.dx = f3;
            this.dy = f4;
            this.slant = f5;
            this.hb = f6;
            this.vb = f7;
        }

        /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
            java.lang.NullPointerException
            */
        public /* synthetic */ Profile(int r2, float r3, float r4, float r5, float r6, float r7, float r8, float r9, int r10, kotlin.jvm.internal.DefaultConstructorMarker r11) {
            /*
                r1 = this;
                r11 = r10 & 1
                if (r11 == 0) goto L5
                r2 = 0
            L5:
                r11 = r10 & 2
                r0 = 1065353216(0x3f800000, float:1.0)
                if (r11 == 0) goto Lc
                r3 = r0
            Lc:
                r11 = r10 & 4
                if (r11 == 0) goto L11
                r4 = r0
            L11:
                r11 = r10 & 8
                r0 = 0
                if (r11 == 0) goto L17
                r5 = r0
            L17:
                r11 = r10 & 16
                if (r11 == 0) goto L1c
                r6 = r0
            L1c:
                r11 = r10 & 32
                if (r11 == 0) goto L21
                r7 = r0
            L21:
                r11 = r10 & 64
                if (r11 == 0) goto L26
                r8 = r0
            L26:
                r10 = r10 & 128(0x80, float:1.8E-43)
                if (r10 == 0) goto L34
                r11 = r0
                r9 = r7
                r10 = r8
                r7 = r5
                r8 = r6
                r5 = r3
                r6 = r4
                r3 = r1
                r4 = r2
                goto L3d
            L34:
                r11 = r9
                r10 = r8
                r8 = r6
                r9 = r7
                r6 = r4
                r7 = r5
                r4 = r2
                r5 = r3
                r3 = r1
            L3d:
                r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.fonts.HandwritingStyle.Profile.<init>(int, float, float, float, float, float, float, float, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
        }

        public final float getDx() {
            return this.dx;
        }

        public final float getDy() {
            return this.dy;
        }

        public final float getHb() {
            return this.hb;
        }

        public final int getPairs() {
            return this.pairs;
        }

        public final float getSlant() {
            return this.slant;
        }

        public final float getSx() {
            return this.sx;
        }

        public final float getSy() {
            return this.sy;
        }

        public final float getVb() {
            return this.vb;
        }
    }

    /* compiled from: HandwritingStyle.kt */
    @Metadata(m443d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0003¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0019\u001a\u00020\tHÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J;\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000e¨\u0006\""}, m444d2 = {"Lcom/example/xie/workbench/fonts/HandwritingStyle$Match;", "", "name", "", "score", "", "offset", "Lcom/example/xie/workbench/writing/PenPoint;", Scopes.PROFILE, "Lcom/example/xie/workbench/fonts/HandwritingStyle$Profile;", "signature", "<init>", "(Ljava/lang/String;DLcom/example/xie/workbench/writing/PenPoint;Lcom/example/xie/workbench/fonts/HandwritingStyle$Profile;Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "getScore", "()D", "getOffset", "()Lcom/example/xie/workbench/writing/PenPoint;", "getProfile", "()Lcom/example/xie/workbench/fonts/HandwritingStyle$Profile;", "getSignature", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    public static final /* data */ class Match {
        public static final int $stable = 0;
        private final String name;
        private final PenPoint offset;
        private final Profile profile;
        private final double score;
        private final String signature;

        public static /* synthetic */ Match copy$default(Match match, String str, double d, PenPoint penPoint, Profile profile, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = match.name;
            }
            if ((i & 2) != 0) {
                d = match.score;
            }
            if ((i & 4) != 0) {
                penPoint = match.offset;
            }
            if ((i & 8) != 0) {
                profile = match.profile;
            }
            if ((i & 16) != 0) {
                str2 = match.signature;
            }
            String str3 = str2;
            PenPoint penPoint2 = penPoint;
            return match.copy(str, d, penPoint2, profile, str3);
        }

        /* renamed from: component1, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* renamed from: component2, reason: from getter */
        public final double getScore() {
            return this.score;
        }

        /* renamed from: component3, reason: from getter */
        public final PenPoint getOffset() {
            return this.offset;
        }

        /* renamed from: component4, reason: from getter */
        public final Profile getProfile() {
            return this.profile;
        }

        /* renamed from: component5, reason: from getter */
        public final String getSignature() {
            return this.signature;
        }

        public final Match copy(String name, double score, PenPoint offset, Profile profile, String signature) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(offset, "offset");
            Intrinsics.checkNotNullParameter(profile, "profile");
            Intrinsics.checkNotNullParameter(signature, "signature");
            return new Match(name, score, offset, profile, signature);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Match)) {
                return false;
            }
            Match match = (Match) other;
            return Intrinsics.areEqual(this.name, match.name) && Double.compare(this.score, match.score) == 0 && Intrinsics.areEqual(this.offset, match.offset) && Intrinsics.areEqual(this.profile, match.profile) && Intrinsics.areEqual(this.signature, match.signature);
        }

        public int hashCode() {
            return (((((((this.name.hashCode() * 31) + Double.hashCode(this.score)) * 31) + this.offset.hashCode()) * 31) + this.profile.hashCode()) * 31) + this.signature.hashCode();
        }

        public String toString() {
            return "Match(name=" + this.name + ", score=" + this.score + ", offset=" + this.offset + ", profile=" + this.profile + ", signature=" + this.signature + ")";
        }

        public Match(String name, double d, PenPoint offset, Profile profile, String signature) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(offset, "offset");
            Intrinsics.checkNotNullParameter(profile, "profile");
            Intrinsics.checkNotNullParameter(signature, "signature");
            this.name = name;
            this.score = d;
            this.offset = offset;
            this.profile = profile;
            this.signature = signature;
        }

        public final String getName() {
            return this.name;
        }

        public final PenPoint getOffset() {
            return this.offset;
        }

        public final Profile getProfile() {
            return this.profile;
        }

        public final double getScore() {
            return this.score;
        }

        public final String getSignature() {
            return this.signature;
        }
    }

    /* compiled from: HandwritingStyle.kt */
    @Metadata(m443d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u0018\u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001b\u0010\u0011\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\bHÆ\u0003J\t\u0010\u0013\u001a\u00020\bHÆ\u0003J9\u0010\u0014\u001a\u00020\u00002\u001a\b\u0002\u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\bHÖ\u0001R#\u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000f¨\u0006\u001b"}, m444d2 = {"Lcom/example/xie/workbench/fonts/HandwritingStyle$Result;", "", "glyphs", "", "", "", "Lcom/example/xie/workbench/writing/PenStroke;", "missing", "", "source", "<init>", "(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)V", "getGlyphs", "()Ljava/util/Map;", "getMissing", "()Ljava/lang/String;", "getSource", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    public static final /* data */ class Result {
        public static final int $stable = 8;
        private final Map<Character, List<PenStroke>> glyphs;
        private final String missing;
        private final String source;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Result copy$default(Result result, Map map, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                map = result.glyphs;
            }
            if ((i & 2) != 0) {
                str = result.missing;
            }
            if ((i & 4) != 0) {
                str2 = result.source;
            }
            return result.copy(map, str, str2);
        }

        public final Map<Character, List<PenStroke>> component1() {
            return this.glyphs;
        }

        /* renamed from: component2, reason: from getter */
        public final String getMissing() {
            return this.missing;
        }

        /* renamed from: component3, reason: from getter */
        public final String getSource() {
            return this.source;
        }

        public final Result copy(Map<Character, ? extends List<PenStroke>> glyphs, String missing, String source) {
            Intrinsics.checkNotNullParameter(glyphs, "glyphs");
            Intrinsics.checkNotNullParameter(missing, "missing");
            Intrinsics.checkNotNullParameter(source, "source");
            return new Result(glyphs, missing, source);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Result)) {
                return false;
            }
            Result result = (Result) other;
            return Intrinsics.areEqual(this.glyphs, result.glyphs) && Intrinsics.areEqual(this.missing, result.missing) && Intrinsics.areEqual(this.source, result.source);
        }

        public int hashCode() {
            return (((this.glyphs.hashCode() * 31) + this.missing.hashCode()) * 31) + this.source.hashCode();
        }

        public String toString() {
            return "Result(glyphs=" + this.glyphs + ", missing=" + this.missing + ", source=" + this.source + ")";
        }

        /* JADX WARN: Multi-variable type inference failed */
        public Result(Map<Character, ? extends List<PenStroke>> glyphs, String missing, String source) {
            Intrinsics.checkNotNullParameter(glyphs, "glyphs");
            Intrinsics.checkNotNullParameter(missing, "missing");
            Intrinsics.checkNotNullParameter(source, "source");
            this.glyphs = glyphs;
            this.missing = missing;
            this.source = source;
        }

        public final Map<Character, List<PenStroke>> getGlyphs() {
            return this.glyphs;
        }

        public final String getMissing() {
            return this.missing;
        }

        public final String getSource() {
            return this.source;
        }
    }

    private final double distance(PenPoint a, PenPoint b) {
        return Math.sqrt(Math.pow(b.getX() - a.getX(), 2.0d) + Math.pow(b.getY() - a.getY(), 2.0d));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Metrics metrics(List<PenStroke> strokes) {
        Metrics metrics;
        Iterator<PenStroke> it;
        ArrayList arrayList;
        float f;
        float f2;
        float f3;
        float f4;
        double d;
        double x;
        double x2;
        float x3;
        float x4;
        float f5;
        Intrinsics.checkNotNullParameter(strokes, "strokes");
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it2 = strokes.iterator();
        while (it2.hasNext()) {
            CollectionsKt.addAll(arrayList2, ((PenStroke) it2.next()).getPoints());
        }
        ArrayList arrayList3 = arrayList2;
        Metrics metrics2 = null;
        int i = 2;
        if (arrayList3.size() < 2) {
            return null;
        }
        ArrayList arrayList4 = arrayList3;
        Iterator it3 = arrayList4.iterator();
        if (!it3.hasNext()) {
            throw new NoSuchElementException();
        }
        float x5 = ((PenPoint) it3.next()).getX();
        while (it3.hasNext()) {
            x5 = Math.min(x5, ((PenPoint) it3.next()).getX());
        }
        Iterator it4 = arrayList4.iterator();
        if (!it4.hasNext()) {
            throw new NoSuchElementException();
        }
        float x6 = ((PenPoint) it4.next()).getX();
        while (it4.hasNext()) {
            x6 = Math.max(x6, ((PenPoint) it4.next()).getX());
        }
        Iterator it5 = arrayList4.iterator();
        if (!it5.hasNext()) {
            throw new NoSuchElementException();
        }
        float y = ((PenPoint) it5.next()).getY();
        while (it5.hasNext()) {
            y = Math.min(y, ((PenPoint) it5.next()).getY());
        }
        Iterator it6 = arrayList4.iterator();
        if (!it6.hasNext()) {
            throw new NoSuchElementException();
        }
        float y2 = ((PenPoint) it6.next()).getY();
        while (it6.hasNext()) {
            y2 = Math.max(y2, ((PenPoint) it6.next()).getY());
        }
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        ArrayList arrayList7 = new ArrayList();
        Iterator<PenStroke> it7 = strokes.iterator();
        double d2 = 0.0d;
        while (true) {
            metrics = metrics2;
            if (!it7.hasNext()) {
                break;
            }
            List<PenPoint> points = it7.next().getPoints();
            if (points.size() >= i) {
                double[] dArr = new double[points.size()];
                int size = points.size();
                for (int i2 = 1; i2 < size; i2++) {
                    int i3 = i2 - 1;
                    dArr[i2] = dArr[i3] + distance(points.get(i3), points.get(i2));
                }
                double last = ArraysKt.last(dArr);
                d2 += last;
                if (last >= 0.08d) {
                    f2 = x5;
                    int coerceIn = RangesKt.coerceIn((int) Math.ceil(last / 0.03d), 2, 64);
                    int i4 = 1;
                    List mutableListOf = CollectionsKt.mutableListOf(CollectionsKt.first((List) points));
                    it = it7;
                    arrayList = arrayList5;
                    if (1 <= coerceIn) {
                        int i5 = 1;
                        while (true) {
                            double d3 = (i4 * last) / coerceIn;
                            int i6 = i5;
                            while (i6 < CollectionsKt.getLastIndex(points) && dArr[i6] < d3) {
                                i6++;
                            }
                            double d4 = dArr[i6];
                            int i7 = i6 - 1;
                            double d5 = dArr[i7];
                            double d6 = d4 - d5;
                            if (d6 <= 1.0E-10d) {
                                f3 = x6;
                                f5 = 1.0f;
                                f4 = y;
                            } else {
                                double d7 = d3 - d5;
                                f3 = x6;
                                f4 = y;
                                f5 = (float) (d7 / d6);
                            }
                            f = y2;
                            mutableListOf.add(new PenPoint(points.get(i7).getX() + ((points.get(i6).getX() - points.get(i7).getX()) * f5), points.get(i7).getY() + ((points.get(i6).getY() - points.get(i7).getY()) * f5)));
                            if (i4 == coerceIn) {
                                break;
                            }
                            i4++;
                            x6 = f3;
                            y2 = f;
                            y = f4;
                            i5 = i6;
                        }
                    } else {
                        f = y2;
                        f3 = x6;
                        f4 = y;
                    }
                    for (Pair pair : CollectionsKt.zipWithNext(mutableListOf)) {
                        PenPoint penPoint = (PenPoint) pair.component1();
                        PenPoint penPoint2 = (PenPoint) pair.component2();
                        float x7 = penPoint2.getX() - penPoint.getX();
                        float y3 = penPoint2.getY() - penPoint.getY();
                        if (Math.abs(y3) > 0.001f && Math.abs(x7) < Math.abs(y3) * 0.45f) {
                            arrayList.add(Float.valueOf(x7 / y3));
                        }
                    }
                    PenPoint penPoint3 = (PenPoint) CollectionsKt.first((List) points);
                    PenPoint penPoint4 = (PenPoint) CollectionsKt.last((List) points);
                    double distance = distance(penPoint3, penPoint4);
                    if (distance >= 0.12d && last <= 1.08d * distance) {
                        boolean z = Math.abs(penPoint4.getX() - penPoint3.getX()) > Math.abs(penPoint4.getY() - penPoint3.getY()) * 3.0f;
                        boolean z2 = Math.abs(penPoint4.getY() - penPoint3.getY()) > Math.abs(penPoint4.getX() - penPoint3.getX()) * 3.0f;
                        if (z || z2) {
                            int lastIndex = CollectionsKt.getLastIndex(mutableListOf);
                            int i8 = 1;
                            double d8 = 0.0d;
                            double d9 = 0.0d;
                            while (i8 < lastIndex) {
                                PenPoint penPoint5 = penPoint3;
                                PenPoint penPoint6 = penPoint4;
                                double lastIndex2 = i8 / CollectionsKt.getLastIndex(mutableListOf);
                                double d10 = 4.0d * lastIndex2 * (1.0d - lastIndex2);
                                if (z) {
                                    d = lastIndex2;
                                    x = ((PenPoint) mutableListOf.get(i8)).getY();
                                    x2 = penPoint5.getY();
                                    x3 = penPoint6.getY();
                                    x4 = penPoint5.getY();
                                } else {
                                    d = lastIndex2;
                                    x = ((PenPoint) mutableListOf.get(i8)).getX();
                                    x2 = penPoint5.getX();
                                    x3 = penPoint6.getX();
                                    x4 = penPoint5.getX();
                                }
                                d9 += ((x - (x2 + ((x3 - x4) * d))) * d10) / distance;
                                d8 += d10 * d10;
                                i8++;
                                penPoint3 = penPoint5;
                                penPoint4 = penPoint6;
                            }
                            (z ? arrayList6 : arrayList7).add(Float.valueOf(RangesKt.coerceIn(d8 < 1.0E-8d ? 0.0f : (float) (d9 / d8), -0.08f, 0.08f)));
                        }
                    }
                } else {
                    it = it7;
                    arrayList = arrayList5;
                    f = y2;
                    f2 = x5;
                    f3 = x6;
                    f4 = y;
                }
                x5 = f2;
                metrics2 = metrics;
                x6 = f3;
                arrayList5 = arrayList;
                it7 = it;
                y2 = f;
                y = f4;
                i = 2;
            } else {
                metrics2 = metrics;
            }
        }
        ArrayList arrayList8 = arrayList5;
        float f6 = y2;
        float f7 = x5;
        float f8 = x6;
        float f9 = y;
        if (d2 < 0.005d) {
            return metrics;
        }
        return new Metrics((f7 + f8) * 0.5f, (f9 + f6) * 0.5f, Math.max(0.001f, f8 - f7), Math.max(0.001f, f6 - f9), median(arrayList8), arrayList8.size() >= 2, d2, arrayList6.isEmpty() ? metrics : Float.valueOf(median(arrayList6)), arrayList7.isEmpty() ? metrics : Float.valueOf(median(arrayList7)));
    }

    private static final float profile$bend(List<Pair<Metrics, Metrics>> list, boolean z) {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            Metrics metrics = (Metrics) pair.component1();
            Metrics metrics2 = (Metrics) pair.component2();
            Float hb = z ? metrics.getHb() : metrics.getVb();
            Float hb2 = z ? metrics2.getHb() : metrics2.getVb();
            Float valueOf = (hb == null || hb2 == null) ? null : Float.valueOf(hb.floatValue() - hb2.floatValue());
            if (valueOf != null) {
                arrayList.add(valueOf);
            }
        }
        ArrayList arrayList2 = arrayList;
        if (arrayList2.size() < 4) {
            return 0.0f;
        }
        return RangesKt.coerceIn(INSTANCE.median(arrayList2) * 0.6f, -0.018f, 0.018f);
    }

    public final List<PenStroke> apply(List<PenStroke> source, Profile profile, char c) {
        List<PenPoint> build;
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(profile, "profile");
        Metrics metrics = metrics(source);
        if (metrics == null || profile.getPairs() < 6 || !chinese(c)) {
            return source;
        }
        int i = 1;
        boolean z = Math.abs(profile.getHb()) + Math.abs(profile.getVb()) > 1.0E-5f;
        List<PenStroke> list = source;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (PenStroke penStroke : list) {
            if (!z) {
                build = penStroke.getPoints();
            } else {
                List createListBuilder = CollectionsKt.createListBuilder();
                createListBuilder.add(CollectionsKt.first((List) penStroke.getPoints()));
                for (Pair pair : CollectionsKt.zipWithNext(penStroke.getPoints())) {
                    PenPoint penPoint = (PenPoint) pair.component1();
                    PenPoint penPoint2 = (PenPoint) pair.component2();
                    int coerceIn = RangesKt.coerceIn((int) Math.ceil(INSTANCE.distance(penPoint, penPoint2) / 0.025d), i, 64);
                    if (i <= coerceIn) {
                        int i2 = i;
                        while (true) {
                            float f = i2 / coerceIn;
                            createListBuilder.add(new PenPoint(penPoint.getX() + ((penPoint2.getX() - penPoint.getX()) * f), penPoint.getY() + ((penPoint2.getY() - penPoint.getY()) * f)));
                            if (i2 != coerceIn) {
                                i2++;
                            }
                        }
                    }
                    i = 1;
                }
                build = CollectionsKt.build(createListBuilder);
            }
            List<PenPoint> list2 = build;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            for (PenPoint penPoint3 : list2) {
                float x = penPoint3.getX() - metrics.getCx();
                float y = penPoint3.getY() - metrics.getCy();
                float sy = profile.getSy() * y;
                arrayList2.add(new PenPoint(metrics.getCx() + profile.getDx() + (x * profile.getSx()) + (profile.getSlant() * sy) + (profile.getVb() * metrics.getHeight() * Math.max(0.0f, 1.0f - (((4.0f * y) * y) / (metrics.getHeight() * metrics.getHeight())))), metrics.getCy() + profile.getDy() + sy + (profile.getHb() * metrics.getWidth() * Math.max(0.0f, 1.0f - (((4.0f * x) * x) / (metrics.getWidth() * metrics.getWidth()))))));
            }
            arrayList.add(new PenStroke(arrayList2, null, null, 0, 14, null));
            i = 1;
        }
        return fit(arrayList);
    }

    private final List<PenStroke> fit(List<PenStroke> strokes) {
        InkBounds bounds = GlyphGeometryKt.bounds(strokes);
        if (bounds == null) {
            return strokes;
        }
        float right = bounds.getRight() - bounds.getLeft();
        float bottom = bounds.getBottom() - bounds.getTop();
        final float min = Math.min(1.0f, Math.min(0.98f / Math.max(0.001f, right), 0.98f / Math.max(0.001f, bottom)));
        final float left = (bounds.getLeft() + bounds.getRight()) * 0.5f;
        final float top = (bounds.getTop() + bounds.getBottom()) * 0.5f;
        float f = right * min * 0.5f;
        final float coerceIn = RangesKt.coerceIn(left, f + 0.01f, 0.99f - f);
        float f2 = bottom * min * 0.5f;
        final float coerceIn2 = RangesKt.coerceIn(top, 0.01f + f2, 0.99f - f2);
        return GlyphGeometryKt.transform(strokes, new Function1() { // from class: com.example.xie.workbench.fonts.HandwritingStyle$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HandwritingStyle.fit$lambda$21(left, min, coerceIn, top, coerceIn2, (PenPoint) obj);
            }
        });
    }

    static final PenPoint fit$lambda$21(float f, float f2, float f3, float f4, float f5, PenPoint it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new PenPoint(RangesKt.coerceIn(((it.getX() - f) * f2) + f3, 0.0f, 1.0f), RangesKt.coerceIn(((it.getY() - f4) * f2) + f5, 0.0f, 1.0f));
    }

    private final List<PenStroke> raw(GfontData data, char c) {
        return GlyphGeometry.build$default(GlyphGeometry.INSTANCE, data.getGlyphs().get(Character.valueOf(c)), 0.0f, 1.0f, 1.0f, data.getSourceSize(), false, null, null, 192, null);
    }

    private final PenPoint offset(GfontData data, Set<Character> probes) {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = probes.iterator();
        while (it.hasNext()) {
            InkBounds bounds = GlyphGeometryKt.bounds(INSTANCE.raw(data, ((Character) it.next()).charValue()));
            if (bounds != null) {
                arrayList.add(bounds);
            }
        }
        ArrayList<InkBounds> arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        for (InkBounds inkBounds : arrayList2) {
            arrayList3.add(Float.valueOf((inkBounds.getLeft() + inkBounds.getRight()) * 0.5f));
        }
        float median = 0.5f - median(arrayList3);
        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        for (InkBounds inkBounds2 : arrayList2) {
            arrayList4.add(Float.valueOf((inkBounds2.getTop() + inkBounds2.getBottom()) * 0.5f));
        }
        return new PenPoint(median, 0.52f - median(arrayList4));
    }

    private final List<PenStroke> converted(GfontData data, char c, final PenPoint offset) {
        return fit(GlyphGeometryKt.transform(raw(data, c), new Function1() { // from class: com.example.xie.workbench.fonts.HandwritingStyle$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HandwritingStyle.converted$lambda$25(PenPoint.this, (PenPoint) obj);
            }
        }));
    }

    static final PenPoint converted$lambda$25(PenPoint penPoint, PenPoint it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new PenPoint(it.getX() + penPoint.getX(), it.getY() + penPoint.getY());
    }

    public static /* synthetic */ List rank$default(HandwritingStyle handwritingStyle, Map map, List list, String str, Function1 function1, Function2 function2, int i, Object obj) {
        if ((i & 16) != 0) {
            function2 = new Function2() { // from class: com.example.xie.workbench.fonts.HandwritingStyle$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    Unit unit;
                    ((Integer) obj2).intValue();
                    ((Integer) obj3).intValue();
                    unit = Unit.INSTANCE;
                    return unit;
                }
            };
        }
        return handwritingStyle.rank(map, list, str, function1, function2);
    }

    public static /* synthetic */ Result generate$default(HandwritingStyle handwritingStyle, Match match, String str, Map map, GfontData gfontData, Function2 function2, int i, Object obj) {
        if ((i & 16) != 0) {
            function2 = new Function2() { // from class: com.example.xie.workbench.fonts.HandwritingStyle$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    Unit unit;
                    ((Integer) obj2).intValue();
                    ((Integer) obj3).intValue();
                    unit = Unit.INSTANCE;
                    return unit;
                }
            };
        }
        return handwritingStyle.generate(match, str, map, gfontData, function2);
    }

    public final String signature(Map<Character, ? extends List<PenStroke>> glyphs) {
        Intrinsics.checkNotNullParameter(glyphs, "glyphs");
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        ByteBuffer allocate = ByteBuffer.allocate(4);
        for (Map.Entry entry : MapsKt.toSortedMap(glyphs).entrySet()) {
            Character ch = (Character) entry.getKey();
            List<PenStroke> list = (List) entry.getValue();
            FontWorkCancellationKt.checkFontWorkCancellation();
            Intrinsics.checkNotNull(ch);
            signature$number(allocate, messageDigest, ch.charValue());
            signature$number(allocate, messageDigest, list.size());
            Intrinsics.checkNotNull(list);
            for (PenStroke penStroke : list) {
                FontWorkCancellationKt.checkFontWorkCancellation();
                signature$number(allocate, messageDigest, penStroke.getPoints().size());
                for (PenPoint penPoint : penStroke.getPoints()) {
                    signature$number(allocate, messageDigest, (int) Math.rint(penPoint.getX() * 100000.0d));
                    signature$number(allocate, messageDigest, (int) Math.rint(penPoint.getY() * 100000.0d));
                }
            }
        }
        byte[] digest = messageDigest.digest();
        Intrinsics.checkNotNullExpressionValue(digest, "digest(...)");
        return ArraysKt.joinToString$default(digest, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.example.xie.workbench.fonts.HandwritingStyle$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HandwritingStyle.signature$lambda$47(((Byte) obj).byteValue());
            }
        }, 30, (Object) null);
    }

    private static final void signature$number(ByteBuffer byteBuffer, MessageDigest messageDigest, int i) {
        byteBuffer.clear();
        byteBuffer.putInt(i);
        messageDigest.update(byteBuffer.array());
    }

    static final CharSequence signature$lambda$47(byte b) {
        String format = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b)}, 1));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        return format;
    }

    private final float median(Iterable<Float> values) {
        ArrayList arrayList = new ArrayList();
        for (Float f : values) {
            if (Math.abs(f.floatValue()) <= Float.MAX_VALUE) {
                arrayList.add(f);
            }
        }
        List sorted = CollectionsKt.sorted(arrayList);
        if (sorted.isEmpty()) {
            return 0.0f;
        }
        return sorted.size() % 2 == 0 ? (((Number) sorted.get((sorted.size() / 2) - 1)).floatValue() + ((Number) sorted.get(sorted.size() / 2)).floatValue()) * 0.5f : ((Number) sorted.get(sorted.size() / 2)).floatValue();
    }

    public final Profile profile(Map<Character, ? extends List<PenStroke>> samples, Map<Character, ? extends List<PenStroke>> references) {
        float coerceIn;
        Metrics metrics;
        List<PenStroke> list;
        Metrics metrics2;
        Intrinsics.checkNotNullParameter(samples, "samples");
        Intrinsics.checkNotNullParameter(references, "references");
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<Character, ? extends List<PenStroke>> entry : samples.entrySet()) {
            char charValue = entry.getKey().charValue();
            List<PenStroke> value = entry.getValue();
            HandwritingStyle handwritingStyle = INSTANCE;
            Pair pair = null;
            if (handwritingStyle.chinese(charValue) && (metrics = handwritingStyle.metrics(value)) != null && (list = references.get(Character.valueOf(charValue))) != null && (metrics2 = handwritingStyle.metrics(list)) != null) {
                Pair m451to = TuplesKt.m451to(metrics, metrics2);
                if (metrics.getWidth() >= 0.12f && metrics.getHeight() >= 0.12f && metrics2.getWidth() >= 0.12f && metrics2.getHeight() >= 0.12f && metrics.getWidth() <= 0.97f && metrics.getHeight() <= 0.97f) {
                    pair = m451to;
                }
            }
            if (pair != null) {
                arrayList.add(pair);
            }
        }
        ArrayList arrayList2 = arrayList;
        if (arrayList2.size() < 6) {
            return new Profile(arrayList2.size(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 254, null);
        }
        ArrayList<Pair> arrayList3 = arrayList2;
        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
        for (Pair pair2 : arrayList3) {
            arrayList4.add(Float.valueOf(((Metrics) pair2.component1()).getWidth() / ((Metrics) pair2.component2()).getWidth()));
        }
        float coerceIn2 = RangesKt.coerceIn(median(arrayList4), 0.45f, 1.35f);
        ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
        for (Pair pair3 : arrayList3) {
            arrayList5.add(Float.valueOf(((Metrics) pair3.component1()).getHeight() / ((Metrics) pair3.component2()).getHeight()));
        }
        float coerceIn3 = RangesKt.coerceIn(median(arrayList5), 0.45f, 1.35f);
        ArrayList arrayList6 = new ArrayList();
        for (Object obj : arrayList3) {
            Pair pair4 = (Pair) obj;
            if (((Metrics) pair4.getFirst()).getHasSlant() && ((Metrics) pair4.getSecond()).getHasSlant()) {
                arrayList6.add(obj);
            }
        }
        ArrayList arrayList7 = arrayList6;
        int size = arrayList2.size();
        ArrayList arrayList8 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
        for (Pair pair5 : arrayList3) {
            arrayList8.add(Float.valueOf(((Metrics) pair5.getFirst()).getCx() - ((Metrics) pair5.getSecond()).getCx()));
        }
        float coerceIn4 = RangesKt.coerceIn(median(arrayList8), -0.08f, 0.08f);
        ArrayList arrayList9 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
        for (Pair pair6 : arrayList3) {
            arrayList9.add(Float.valueOf(((Metrics) pair6.getFirst()).getCy() - ((Metrics) pair6.getSecond()).getCy()));
        }
        float coerceIn5 = RangesKt.coerceIn(median(arrayList9), -0.08f, 0.08f);
        if (arrayList7.size() < 4) {
            coerceIn = 0.0f;
        } else {
            ArrayList<Pair> arrayList10 = arrayList7;
            ArrayList arrayList11 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList10, 10));
            for (Pair pair7 : arrayList10) {
                arrayList11.add(Float.valueOf(((Metrics) pair7.getFirst()).getSlant() - ((((Metrics) pair7.getSecond()).getSlant() * coerceIn2) / coerceIn3)));
            }
            coerceIn = RangesKt.coerceIn(median(arrayList11), -0.18f, 0.18f);
        }
        return new Profile(size, coerceIn2, coerceIn3, coerceIn4, coerceIn5, coerceIn, profile$bend(arrayList2, true), profile$bend(arrayList2, false));
    }

    public final List<Match> rank(Map<Character, ? extends List<PenStroke>> samples, List<String> names, String characters, Function1<? super String, GfontData> load, Function2<? super Integer, ? super Integer, Unit> progress) {
        HandwritingStyle handwritingStyle;
        List list;
        int i;
        List<PenStroke> list2;
        Iterator it;
        HandwritingStyle handwritingStyle2 = this;
        Function1<? super String, GfontData> load2 = load;
        Intrinsics.checkNotNullParameter(samples, "samples");
        Intrinsics.checkNotNullParameter(names, "names");
        Intrinsics.checkNotNullParameter(characters, "characters");
        Intrinsics.checkNotNullParameter(load2, "load");
        Intrinsics.checkNotNullParameter(progress, "progress");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<Character, ? extends List<PenStroke>> entry : samples.entrySet()) {
            HandwritingStyle handwritingStyle3 = INSTANCE;
            if (handwritingStyle3.chinese(entry.getKey().charValue()) && handwritingStyle3.metrics(entry.getValue()) != null) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        ArrayList list3 = MapsKt.toList(MapsKt.toSortedMap(linkedHashMap));
        if (list3.isEmpty()) {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Map.Entry<Character, ? extends List<PenStroke>> entry2 : samples.entrySet()) {
                if (Character.isLetterOrDigit(entry2.getKey().charValue()) && INSTANCE.metrics(entry2.getValue()) != null) {
                    linkedHashMap2.put(entry2.getKey(), entry2.getValue());
                }
            }
            list3 = MapsKt.toList(MapsKt.toSortedMap(linkedHashMap2));
        }
        int i2 = 10;
        if (list3.size() > 24) {
            IntRange until = RangesKt.until(0, 24);
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(until, 10));
            Iterator<Integer> it2 = until.iterator();
            while (it2.hasNext()) {
                arrayList.add((Pair) list3.get((((IntIterator) it2).nextInt() * (list3.size() - 1)) / 23));
            }
            list3 = arrayList;
        }
        if (list3.size() < 6) {
            throw new IllegalArgumentException("至少需要6个可靠的同类文字样本".toString());
        }
        int max = Math.max(6, (int) Math.ceil(list3.size() * 0.7d));
        Set<Character> set = StringsKt.toSet(characters);
        ArrayList arrayList2 = new ArrayList();
        int i3 = 0;
        for (String str : names) {
            int i4 = i3 + 1;
            FontWorkCancellationKt.checkFontWorkCancellation();
            try {
                GfontData invoke = load2.invoke(str);
                List list4 = list3;
                ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list4, i2));
                Iterator it3 = list4.iterator();
                while (it3.hasNext()) {
                    arrayList3.add((Character) ((Pair) it3.next()).getFirst());
                }
                PenPoint offset = handwritingStyle2.offset(invoke, CollectionsKt.toSet(arrayList3));
                ArrayList arrayList4 = new ArrayList();
                Iterator it4 = list4.iterator();
                while (it4.hasNext()) {
                    Character ch = (Character) ((Pair) it4.next()).component1();
                    HandwritingStyle handwritingStyle4 = INSTANCE;
                    Intrinsics.checkNotNull(ch);
                    List list5 = list3;
                    List<PenStroke> converted = handwritingStyle4.converted(invoke, ch.charValue(), offset);
                    if (converted.isEmpty()) {
                        converted = null;
                    }
                    Pair m451to = converted != null ? TuplesKt.m451to(ch, converted) : null;
                    if (m451to != null) {
                        arrayList4.add(m451to);
                    }
                    list3 = list5;
                }
                list = list3;
                Map<Character, ? extends List<PenStroke>> map = MapsKt.toMap(arrayList4);
                Iterator it5 = list.iterator();
                double d = 0.0d;
                int i5 = 0;
                while (it5.hasNext()) {
                    Pair pair = (Pair) it5.next();
                    GfontData gfontData = invoke;
                    Character ch2 = (Character) pair.component1();
                    List<PenStroke> list6 = (List) pair.component2();
                    FontWorkCancellationKt.checkFontWorkCancellation();
                    Intrinsics.checkNotNull(list6);
                    Metrics metrics = handwritingStyle2.metrics(list6);
                    if (metrics == null || (list2 = map.get(ch2)) == null) {
                        it = it5;
                    } else {
                        it = it5;
                        Metrics metrics2 = INSTANCE.metrics(list2);
                        if (metrics2 != null) {
                            d += (Math.abs(metrics.getWidth() - metrics2.getWidth()) * 3.0d) + (Math.abs(metrics.getHeight() - metrics2.getHeight()) * 2.0d) + Math.abs(metrics.getCx() - metrics2.getCx()) + Math.abs(metrics.getCy() - metrics2.getCy()) + (Math.abs(Math.log(((metrics.getLength() / Math.sqrt(Math.max(0.01f, metrics.getWidth() * metrics.getHeight()))) + 0.05d) / ((metrics2.getLength() / Math.sqrt(Math.max(0.01f, metrics2.getWidth() * metrics2.getHeight()))) + 0.05d))) * 0.6d);
                            i5++;
                        }
                    }
                    handwritingStyle2 = this;
                    invoke = gfontData;
                    it5 = it;
                }
                GfontData gfontData2 = invoke;
                if (i5 >= max) {
                    double d2 = i5;
                    double size = (d / d2) + ((1.0d - (d2 / list.size())) * 1.5d);
                    if (!set.isEmpty()) {
                        Set<Character> set2 = set;
                        if ((set2 instanceof Collection) && set2.isEmpty()) {
                            i = 0;
                        } else {
                            Iterator<T> it6 = set2.iterator();
                            i = 0;
                            while (it6.hasNext()) {
                                if (gfontData2.getGlyphs().containsKey(Character.valueOf(((Character) it6.next()).charValue())) && (i = i + 1) < 0) {
                                    CollectionsKt.throwCountOverflow();
                                }
                            }
                        }
                        size += (1.0d - (i / set.size())) * 0.25d;
                    }
                    handwritingStyle = this;
                    arrayList2.add(new Match(str, size, offset, handwritingStyle.profile(MapsKt.toMap(list4), map), handwritingStyle.signature(map)));
                } else {
                    handwritingStyle = this;
                }
                progress.invoke(Integer.valueOf(i4), Integer.valueOf(names.size()));
            } catch (Exception e) {
                handwritingStyle = handwritingStyle2;
                list = list3;
                if (e instanceof CancellationException) {
                    throw e;
                }
                progress.invoke(Integer.valueOf(i4), Integer.valueOf(names.size()));
            }
            handwritingStyle2 = handwritingStyle;
            i3 = i4;
            list3 = list;
            i2 = 10;
            load2 = load;
        }
        if (arrayList2.isEmpty()) {
            throw new IllegalArgumentException(("候选字库未达到至少 " + max + " 个同字样本的匹配要求").toString());
        }
        final Comparator comparator = new Comparator() { // from class: com.example.xie.workbench.fonts.HandwritingStyle$rank$$inlined$compareBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Double.valueOf(((HandwritingStyle.Match) t).getScore()), Double.valueOf(((HandwritingStyle.Match) t2).getScore()));
            }
        };
        final Comparator<String> case_insensitive_order = StringsKt.getCASE_INSENSITIVE_ORDER(StringCompanionObject.INSTANCE);
        return CollectionsKt.sortedWith(arrayList2, new Comparator() { // from class: com.example.xie.workbench.fonts.HandwritingStyle$rank$$inlined$thenBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                int compare = comparator.compare(t, t2);
                return compare != 0 ? compare : case_insensitive_order.compare(((HandwritingStyle.Match) t).getName(), ((HandwritingStyle.Match) t2).getName());
            }
        });
    }

    public final Result generate(Match match, String characters, Map<Character, ? extends List<PenStroke>> samples, GfontData data, Function2<? super Integer, ? super Integer, Unit> progress) {
        Intrinsics.checkNotNullParameter(match, "match");
        Intrinsics.checkNotNullParameter(characters, "characters");
        Intrinsics.checkNotNullParameter(samples, "samples");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(progress, "progress");
        String str = characters;
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            char charAt = str.charAt(i2);
            if (!CharsKt.isWhitespace(charAt) && !Character.isISOControl(charAt) && !CharsKt.isSurrogate(charAt)) {
                sb.append(charAt);
            }
        }
        List distinct = CollectionsKt.distinct(StringsKt.toList(sb.toString()));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        StringBuilder sb2 = new StringBuilder();
        Iterator it = distinct.iterator();
        while (it.hasNext()) {
            int i3 = i + 1;
            char charValue = ((Character) it.next()).charValue();
            FontWorkCancellationKt.checkFontWorkCancellation();
            List<PenStroke> list = samples.get(Character.valueOf(charValue));
            if (list == null) {
                List<PenStroke> converted = converted(data, charValue, match.getOffset());
                if (converted.isEmpty()) {
                    converted = null;
                }
                list = converted != null ? INSTANCE.apply(converted, match.getProfile(), charValue) : null;
            }
            if (list == null) {
                sb2.append(charValue);
            } else {
                linkedHashMap.put(Character.valueOf(charValue), list);
            }
            if (i % 25 == 0 || i == CollectionsKt.getLastIndex(distinct)) {
                progress.invoke(Integer.valueOf(i3), Integer.valueOf(distinct.size()));
            }
            i = i3;
        }
        Map plus = MapsKt.plus(linkedHashMap, samples);
        String sb3 = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(sb3, "toString(...)");
        return new Result(plus, sb3, match.getName());
    }
}
