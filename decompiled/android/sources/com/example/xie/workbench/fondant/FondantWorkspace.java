package com.example.xie.workbench.fondant;

import com.example.xie.workbench.OpenFonts;
import com.example.xie.workbench.auth.FeedbackClient;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: FondantWorkspace.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\b)\n\u0002\u0018\u0002\n\u0002\b \b\u0087\b\u0018\u0000 d2\u00020\u0001:\u0001dB\u0089\u0002\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0013\u001a\u00020\b\u0012\b\b\u0002\u0010\u0014\u001a\u00020\b\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0006\u0012\u0010\b\u0002\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u001b\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u0006\u0012\b\b\u0002\u0010 \u001a\u00020\u000e¢\u0006\u0004\b!\u0010\"J\u0006\u0010B\u001a\u00020\u0000J\u0006\u0010C\u001a\u00020\u0000J\u0006\u0010D\u001a\u00020EJ\t\u0010F\u001a\u00020\u0003HÆ\u0003J\t\u0010G\u001a\u00020\u0003HÆ\u0003J\t\u0010H\u001a\u00020\u0006HÆ\u0003J\t\u0010I\u001a\u00020\bHÆ\u0003J\t\u0010J\u001a\u00020\bHÆ\u0003J\t\u0010K\u001a\u00020\u0006HÆ\u0003J\t\u0010L\u001a\u00020\u0003HÆ\u0003J\t\u0010M\u001a\u00020\u0003HÆ\u0003J\t\u0010N\u001a\u00020\u000eHÆ\u0003J\t\u0010O\u001a\u00020\u000eHÆ\u0003J\t\u0010P\u001a\u00020\u0006HÆ\u0003J\t\u0010Q\u001a\u00020\u0012HÆ\u0003J\t\u0010R\u001a\u00020\bHÆ\u0003J\t\u0010S\u001a\u00020\bHÆ\u0003J\t\u0010T\u001a\u00020\u000eHÆ\u0003J\t\u0010U\u001a\u00020\u000eHÆ\u0003J\t\u0010V\u001a\u00020\u000eHÆ\u0003J\t\u0010W\u001a\u00020\u0006HÆ\u0003J\t\u0010X\u001a\u00020\u0006HÆ\u0003J\u0011\u0010Y\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u001bHÆ\u0003J\t\u0010Z\u001a\u00020\u0003HÆ\u0003J\t\u0010[\u001a\u00020\u000eHÆ\u0003J\t\u0010\\\u001a\u00020\u000eHÆ\u0003J\t\u0010]\u001a\u00020\u0006HÆ\u0003J\t\u0010^\u001a\u00020\u000eHÆ\u0003J\u008b\u0002\u0010_\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u00062\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\b2\b\b\u0002\u0010\u0014\u001a\u00020\b2\b\b\u0002\u0010\u0015\u001a\u00020\u000e2\b\b\u0002\u0010\u0016\u001a\u00020\u000e2\b\b\u0002\u0010\u0017\u001a\u00020\u000e2\b\b\u0002\u0010\u0018\u001a\u00020\u00062\b\b\u0002\u0010\u0019\u001a\u00020\u00062\u0010\b\u0002\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u001b2\b\b\u0002\u0010\u001c\u001a\u00020\u00032\b\b\u0002\u0010\u001d\u001a\u00020\u000e2\b\b\u0002\u0010\u001e\u001a\u00020\u000e2\b\b\u0002\u0010\u001f\u001a\u00020\u00062\b\b\u0002\u0010 \u001a\u00020\u000eHÆ\u0001J\u0013\u0010`\u001a\u00020\u00062\b\u0010a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010b\u001a\u00020\bHÖ\u0001J\t\u0010c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010$R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b*\u0010)R\u0011\u0010\n\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b+\u0010'R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010$R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010$R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0011\u0010\u000f\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b0\u0010/R\u0011\u0010\u0010\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b1\u0010'R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u0011\u0010\u0013\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b4\u0010)R\u0011\u0010\u0014\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b5\u0010)R\u0011\u0010\u0015\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b6\u0010/R\u0011\u0010\u0016\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b7\u0010/R\u0011\u0010\u0017\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b8\u0010/R\u0011\u0010\u0018\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b9\u0010'R\u0011\u0010\u0019\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b:\u0010'R\u0019\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u001b¢\u0006\b\n\u0000\u001a\u0004\b;\u0010<R\u0011\u0010\u001c\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b=\u0010$R\u0011\u0010\u001d\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b>\u0010/R\u0011\u0010\u001e\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b?\u0010/R\u0011\u0010\u001f\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b@\u0010'R\u0011\u0010 \u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\bA\u0010/¨\u0006e"}, m444d2 = {"Lcom/example/xie/workbench/fondant/FondantWorkspace;", "", "source", "", "sourceName", "pdf", "", "sourcePage", "", "pageCount", "empty", "font", "fontName", "fontSize", "", "lineSpacing", "italic", "method", "Lcom/example/xie/workbench/fondant/ThresholdMethod;", "threshold", "smoothing", "minimum", "tolerance", "join", "invert", "estimate", "selected", "", "selectionHash", "originX", "originY", "bold", "boldAmount", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZIIZLjava/lang/String;Ljava/lang/String;FFZLcom/example/xie/workbench/fondant/ThresholdMethod;IIFFFZZLjava/util/List;Ljava/lang/String;FFZF)V", "getSource", "()Ljava/lang/String;", "getSourceName", "getPdf", "()Z", "getSourcePage", "()I", "getPageCount", "getEmpty", "getFont", "getFontName", "getFontSize", "()F", "getLineSpacing", "getItalic", "getMethod", "()Lcom/example/xie/workbench/fondant/ThresholdMethod;", "getThreshold", "getSmoothing", "getMinimum", "getTolerance", "getJoin", "getInvert", "getEstimate", "getSelected", "()Ljava/util/List;", "getSelectionHash", "getOriginX", "getOriginY", "getBold", "getBoldAmount", "validate", "recognitionInput", "json", "Lorg/json/JSONObject;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "copy", "equals", "other", "hashCode", "toString", "Companion", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final /* data */ class FondantWorkspace {
    private final boolean bold;
    private final float boldAmount;
    private final boolean empty;
    private final boolean estimate;
    private final String font;
    private final String fontName;
    private final float fontSize;
    private final boolean invert;
    private final boolean italic;
    private final float join;
    private final float lineSpacing;
    private final ThresholdMethod method;
    private final float minimum;
    private final float originX;
    private final float originY;
    private final int pageCount;
    private final boolean pdf;
    private final List<Integer> selected;
    private final String selectionHash;
    private final int smoothing;
    private final String source;
    private final String sourceName;
    private final int sourcePage;
    private final int threshold;
    private final float tolerance;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public FondantWorkspace() {
        this(null, null, false, 0, 0, false, null, null, 0.0f, 0.0f, false, null, 0, 0, 0.0f, 0.0f, 0.0f, false, false, null, null, 0.0f, 0.0f, false, 0.0f, 33554431, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FondantWorkspace copy$default(FondantWorkspace fondantWorkspace, String str, String str2, boolean z, int i, int i2, boolean z2, String str3, String str4, float f, float f2, boolean z3, ThresholdMethod thresholdMethod, int i3, int i4, float f3, float f4, float f5, boolean z4, boolean z5, List list, String str5, float f6, float f7, boolean z6, float f8, int i5, Object obj) {
        float f9;
        boolean z7;
        String str6 = (i5 & 1) != 0 ? fondantWorkspace.source : str;
        String str7 = (i5 & 2) != 0 ? fondantWorkspace.sourceName : str2;
        boolean z8 = (i5 & 4) != 0 ? fondantWorkspace.pdf : z;
        int i6 = (i5 & 8) != 0 ? fondantWorkspace.sourcePage : i;
        int i7 = (i5 & 16) != 0 ? fondantWorkspace.pageCount : i2;
        boolean z9 = (i5 & 32) != 0 ? fondantWorkspace.empty : z2;
        String str8 = (i5 & 64) != 0 ? fondantWorkspace.font : str3;
        String str9 = (i5 & 128) != 0 ? fondantWorkspace.fontName : str4;
        float f10 = (i5 & 256) != 0 ? fondantWorkspace.fontSize : f;
        float f11 = (i5 & 512) != 0 ? fondantWorkspace.lineSpacing : f2;
        boolean z10 = (i5 & 1024) != 0 ? fondantWorkspace.italic : z3;
        ThresholdMethod thresholdMethod2 = (i5 & 2048) != 0 ? fondantWorkspace.method : thresholdMethod;
        int i8 = (i5 & 4096) != 0 ? fondantWorkspace.threshold : i3;
        int i9 = (i5 & 8192) != 0 ? fondantWorkspace.smoothing : i4;
        String str10 = str6;
        float f12 = (i5 & 16384) != 0 ? fondantWorkspace.minimum : f3;
        float f13 = (i5 & 32768) != 0 ? fondantWorkspace.tolerance : f4;
        float f14 = (i5 & 65536) != 0 ? fondantWorkspace.join : f5;
        boolean z11 = (i5 & 131072) != 0 ? fondantWorkspace.invert : z4;
        boolean z12 = (i5 & 262144) != 0 ? fondantWorkspace.estimate : z5;
        List list2 = (i5 & 524288) != 0 ? fondantWorkspace.selected : list;
        String str11 = (i5 & 1048576) != 0 ? fondantWorkspace.selectionHash : str5;
        float f15 = (i5 & 2097152) != 0 ? fondantWorkspace.originX : f6;
        float f16 = (i5 & 4194304) != 0 ? fondantWorkspace.originY : f7;
        boolean z13 = (i5 & 8388608) != 0 ? fondantWorkspace.bold : z6;
        if ((i5 & 16777216) != 0) {
            z7 = z13;
            f9 = fondantWorkspace.boldAmount;
        } else {
            f9 = f8;
            z7 = z13;
        }
        return fondantWorkspace.copy(str10, str7, z8, i6, i7, z9, str8, str9, f10, f11, z10, thresholdMethod2, i8, i9, f12, f13, f14, z11, z12, list2, str11, f15, f16, z7, f9);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSource() {
        return this.source;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final float getLineSpacing() {
        return this.lineSpacing;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final boolean getItalic() {
        return this.italic;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final ThresholdMethod getMethod() {
        return this.method;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final int getThreshold() {
        return this.threshold;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final int getSmoothing() {
        return this.smoothing;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final float getMinimum() {
        return this.minimum;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final float getTolerance() {
        return this.tolerance;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final float getJoin() {
        return this.join;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final boolean getInvert() {
        return this.invert;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final boolean getEstimate() {
        return this.estimate;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSourceName() {
        return this.sourceName;
    }

    public final List<Integer> component20() {
        return this.selected;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final String getSelectionHash() {
        return this.selectionHash;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final float getOriginX() {
        return this.originX;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final float getOriginY() {
        return this.originY;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final boolean getBold() {
        return this.bold;
    }

    /* JADX INFO: renamed from: component25, reason: from getter */
    public final float getBoldAmount() {
        return this.boldAmount;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getPdf() {
        return this.pdf;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getSourcePage() {
        return this.sourcePage;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getPageCount() {
        return this.pageCount;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getEmpty() {
        return this.empty;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getFont() {
        return this.font;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getFontName() {
        return this.fontName;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final float getFontSize() {
        return this.fontSize;
    }

    public final FondantWorkspace copy(String source, String sourceName, boolean pdf, int sourcePage, int pageCount, boolean empty, String font, String fontName, float fontSize, float lineSpacing, boolean italic, ThresholdMethod method, int threshold, int smoothing, float minimum, float tolerance, float join, boolean invert, boolean estimate, List<Integer> selected, String selectionHash, float originX, float originY, boolean bold, float boldAmount) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(sourceName, "sourceName");
        Intrinsics.checkNotNullParameter(font, "font");
        Intrinsics.checkNotNullParameter(fontName, "fontName");
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(selectionHash, "selectionHash");
        return new FondantWorkspace(source, sourceName, pdf, sourcePage, pageCount, empty, font, fontName, fontSize, lineSpacing, italic, method, threshold, smoothing, minimum, tolerance, join, invert, estimate, selected, selectionHash, originX, originY, bold, boldAmount);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FondantWorkspace)) {
            return false;
        }
        FondantWorkspace fondantWorkspace = (FondantWorkspace) other;
        return Intrinsics.areEqual(this.source, fondantWorkspace.source) && Intrinsics.areEqual(this.sourceName, fondantWorkspace.sourceName) && this.pdf == fondantWorkspace.pdf && this.sourcePage == fondantWorkspace.sourcePage && this.pageCount == fondantWorkspace.pageCount && this.empty == fondantWorkspace.empty && Intrinsics.areEqual(this.font, fondantWorkspace.font) && Intrinsics.areEqual(this.fontName, fondantWorkspace.fontName) && Float.compare(this.fontSize, fondantWorkspace.fontSize) == 0 && Float.compare(this.lineSpacing, fondantWorkspace.lineSpacing) == 0 && this.italic == fondantWorkspace.italic && this.method == fondantWorkspace.method && this.threshold == fondantWorkspace.threshold && this.smoothing == fondantWorkspace.smoothing && Float.compare(this.minimum, fondantWorkspace.minimum) == 0 && Float.compare(this.tolerance, fondantWorkspace.tolerance) == 0 && Float.compare(this.join, fondantWorkspace.join) == 0 && this.invert == fondantWorkspace.invert && this.estimate == fondantWorkspace.estimate && Intrinsics.areEqual(this.selected, fondantWorkspace.selected) && Intrinsics.areEqual(this.selectionHash, fondantWorkspace.selectionHash) && Float.compare(this.originX, fondantWorkspace.originX) == 0 && Float.compare(this.originY, fondantWorkspace.originY) == 0 && this.bold == fondantWorkspace.bold && Float.compare(this.boldAmount, fondantWorkspace.boldAmount) == 0;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((((((((((((((((((((((this.source.hashCode() * 31) + this.sourceName.hashCode()) * 31) + Boolean.hashCode(this.pdf)) * 31) + Integer.hashCode(this.sourcePage)) * 31) + Integer.hashCode(this.pageCount)) * 31) + Boolean.hashCode(this.empty)) * 31) + this.font.hashCode()) * 31) + this.fontName.hashCode()) * 31) + Float.hashCode(this.fontSize)) * 31) + Float.hashCode(this.lineSpacing)) * 31) + Boolean.hashCode(this.italic)) * 31) + this.method.hashCode()) * 31) + Integer.hashCode(this.threshold)) * 31) + Integer.hashCode(this.smoothing)) * 31) + Float.hashCode(this.minimum)) * 31) + Float.hashCode(this.tolerance)) * 31) + Float.hashCode(this.join)) * 31) + Boolean.hashCode(this.invert)) * 31) + Boolean.hashCode(this.estimate)) * 31;
        List<Integer> list = this.selected;
        return ((((((((((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + this.selectionHash.hashCode()) * 31) + Float.hashCode(this.originX)) * 31) + Float.hashCode(this.originY)) * 31) + Boolean.hashCode(this.bold)) * 31) + Float.hashCode(this.boldAmount);
    }

    public String toString() {
        return "FondantWorkspace(source=" + this.source + ", sourceName=" + this.sourceName + ", pdf=" + this.pdf + ", sourcePage=" + this.sourcePage + ", pageCount=" + this.pageCount + ", empty=" + this.empty + ", font=" + this.font + ", fontName=" + this.fontName + ", fontSize=" + this.fontSize + ", lineSpacing=" + this.lineSpacing + ", italic=" + this.italic + ", method=" + this.method + ", threshold=" + this.threshold + ", smoothing=" + this.smoothing + ", minimum=" + this.minimum + ", tolerance=" + this.tolerance + ", join=" + this.join + ", invert=" + this.invert + ", estimate=" + this.estimate + ", selected=" + this.selected + ", selectionHash=" + this.selectionHash + ", originX=" + this.originX + ", originY=" + this.originY + ", bold=" + this.bold + ", boldAmount=" + this.boldAmount + ")";
    }

    public FondantWorkspace(String source, String sourceName, boolean z, int i, int i2, boolean z2, String font, String fontName, float f, float f2, boolean z3, ThresholdMethod method, int i3, int i4, float f3, float f4, float f5, boolean z4, boolean z5, List<Integer> list, String selectionHash, float f6, float f7, boolean z6, float f8) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(sourceName, "sourceName");
        Intrinsics.checkNotNullParameter(font, "font");
        Intrinsics.checkNotNullParameter(fontName, "fontName");
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(selectionHash, "selectionHash");
        this.source = source;
        this.sourceName = sourceName;
        this.pdf = z;
        this.sourcePage = i;
        this.pageCount = i2;
        this.empty = z2;
        this.font = font;
        this.fontName = fontName;
        this.fontSize = f;
        this.lineSpacing = f2;
        this.italic = z3;
        this.method = method;
        this.threshold = i3;
        this.smoothing = i4;
        this.minimum = f3;
        this.tolerance = f4;
        this.join = f5;
        this.invert = z4;
        this.estimate = z5;
        this.selected = list;
        this.selectionHash = selectionHash;
        this.originX = f6;
        this.originY = f7;
        this.bold = z6;
        this.boldAmount = f8;
    }

    public /* synthetic */ FondantWorkspace(String str, String str2, boolean z, int i, int i2, boolean z2, String str3, String str4, float f, float f2, boolean z3, ThresholdMethod thresholdMethod, int i3, int i4, float f3, float f4, float f5, boolean z4, boolean z5, List list, String str5, float f6, float f7, boolean z6, float f8, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this((i5 & 1) != 0 ? "" : str, (i5 & 2) != 0 ? "" : str2, (i5 & 4) != 0 ? false : z, (i5 & 8) != 0 ? 0 : i, (i5 & 16) != 0 ? 1 : i2, (i5 & 32) != 0 ? false : z2, (i5 & 64) != 0 ? "open:noto_sans_sc" : str3, (i5 & 128) != 0 ? OpenFonts.SANS_NAME : str4, (i5 & 256) != 0 ? 100.0f : f, (i5 & 512) != 0 ? 2.0f : f2, (i5 & 1024) != 0 ? false : z3, (i5 & 2048) != 0 ? ThresholdMethod.MANUAL : thresholdMethod, (i5 & 4096) != 0 ? FeedbackClient.MAX_CONTACT : i3, (i5 & 8192) != 0 ? FondantRecognitionMode.STANDARD.getSmoothing() : i4, (i5 & 16384) != 0 ? FondantRecognitionMode.STANDARD.getMinimum() : f3, (i5 & 32768) != 0 ? FondantRecognitionMode.STANDARD.getTolerance() : f4, (i5 & 65536) != 0 ? FondantRecognitionMode.STANDARD.getJoin() : f5, (i5 & 131072) != 0 ? false : z4, (i5 & 262144) != 0 ? true : z5, (i5 & 524288) != 0 ? null : list, (i5 & 1048576) == 0 ? str5 : "", (i5 & 2097152) != 0 ? 0.0f : f6, (i5 & 4194304) == 0 ? f7 : 0.0f, (i5 & 8388608) != 0 ? false : z6, (i5 & 16777216) != 0 ? 0.3f : f8);
    }

    public final boolean getPdf() {
        return this.pdf;
    }

    public final String getSource() {
        return this.source;
    }

    public final String getSourceName() {
        return this.sourceName;
    }

    public final boolean getEmpty() {
        return this.empty;
    }

    public final int getPageCount() {
        return this.pageCount;
    }

    public final int getSourcePage() {
        return this.sourcePage;
    }

    public final String getFont() {
        return this.font;
    }

    public final String getFontName() {
        return this.fontName;
    }

    public final float getFontSize() {
        return this.fontSize;
    }

    public final boolean getItalic() {
        return this.italic;
    }

    public final float getLineSpacing() {
        return this.lineSpacing;
    }

    public final ThresholdMethod getMethod() {
        return this.method;
    }

    public final int getThreshold() {
        return this.threshold;
    }

    public final int getSmoothing() {
        return this.smoothing;
    }

    public final float getMinimum() {
        return this.minimum;
    }

    public final float getTolerance() {
        return this.tolerance;
    }

    public final float getJoin() {
        return this.join;
    }

    public final boolean getEstimate() {
        return this.estimate;
    }

    public final boolean getInvert() {
        return this.invert;
    }

    public final List<Integer> getSelected() {
        return this.selected;
    }

    public final String getSelectionHash() {
        return this.selectionHash;
    }

    public final float getOriginX() {
        return this.originX;
    }

    public final float getOriginY() {
        return this.originY;
    }

    public final boolean getBold() {
        return this.bold;
    }

    public final float getBoldAmount() {
        return this.boldAmount;
    }

    /* JADX WARN: Code restructure failed: missing block: B:107:0x01da, code lost:
    
        if (kotlin.collections.CollectionsKt.distinct(r7.selected).size() == r7.selected.size()) goto L111;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.example.xie.workbench.fondant.FondantWorkspace validate() {
        /*
            Method dump skipped, instruction units count: 564
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.fondant.FondantWorkspace.validate():com.example.xie.workbench.fondant.FondantWorkspace");
    }

    public final FondantWorkspace recognitionInput() {
        return copy$default(this, null, null, false, 0, 0, false, null, null, 0.0f, 0.0f, false, null, 0, 0, 0.0f, 0.0f, 0.0f, false, false, null, "", 0.0f, 0.0f, false, 0.0f, 25690111, null);
    }

    public final JSONObject json() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("source", this.source);
        jSONObject.put("sourceName", this.sourceName);
        jSONObject.put("pdf", this.pdf);
        jSONObject.put("sourcePage", this.sourcePage);
        jSONObject.put("pageCount", this.pageCount);
        jSONObject.put("empty", this.empty);
        jSONObject.put("font", this.font);
        jSONObject.put("fontName", this.fontName);
        jSONObject.put("fontSize", Float.valueOf(this.fontSize));
        jSONObject.put("lineSpacing", Float.valueOf(this.lineSpacing));
        jSONObject.put("italic", this.italic);
        jSONObject.put("method", this.method.name());
        jSONObject.put("threshold", this.threshold);
        jSONObject.put("smoothing", this.smoothing);
        jSONObject.put("minimum", Float.valueOf(this.minimum));
        jSONObject.put("tolerance", Float.valueOf(this.tolerance));
        jSONObject.put("join", Float.valueOf(this.join));
        jSONObject.put("invert", this.invert);
        jSONObject.put("estimate", this.estimate);
        List<Integer> list = this.selected;
        jSONObject.put("selected", list != null ? new JSONArray((Collection) list) : JSONObject.NULL);
        jSONObject.put("selectionHash", this.selectionHash);
        jSONObject.put("originX", Float.valueOf(this.originX));
        jSONObject.put("originY", Float.valueOf(this.originY));
        jSONObject.put("bold", this.bold);
        jSONObject.put("boldAmount", Float.valueOf(this.boldAmount));
        return jSONObject;
    }

    /* JADX INFO: compiled from: FondantWorkspace.kt */
    @Metadata(m443d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, m444d2 = {"Lcom/example/xie/workbench/fondant/FondantWorkspace$Companion;", "", "<init>", "()V", "read", "Lcom/example/xie/workbench/fondant/FondantWorkspace;", "o", "Lorg/json/JSONObject;", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final FondantWorkspace read(JSONObject o) throws JSONException {
            ArrayList arrayList;
            Intrinsics.checkNotNullParameter(o, "o");
            String string = o.getString("source");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String string2 = o.getString("sourceName");
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            boolean z = o.getBoolean("pdf");
            int i = o.getInt("sourcePage");
            int i2 = o.getInt("pageCount");
            boolean z2 = o.getBoolean("empty");
            String string3 = o.getString("font");
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            String string4 = o.getString("fontName");
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            float f = (float) o.getDouble("fontSize");
            float f2 = (float) o.getDouble("lineSpacing");
            boolean z3 = o.getBoolean("italic");
            String string5 = o.getString("method");
            Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
            ThresholdMethod thresholdMethodValueOf = ThresholdMethod.valueOf(string5);
            int i3 = o.getInt("threshold");
            int i4 = o.getInt("smoothing");
            float f3 = (float) o.getDouble("minimum");
            float f4 = (float) o.getDouble("tolerance");
            float f5 = (float) o.getDouble("join");
            boolean z4 = o.getBoolean("invert");
            boolean z5 = o.getBoolean("estimate");
            JSONArray jSONArrayOptJSONArray = o.optJSONArray("selected");
            if (jSONArrayOptJSONArray != null) {
                IntRange intRangeUntil = RangesKt.until(0, jSONArrayOptJSONArray.length());
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil, 10));
                Iterator<Integer> it = intRangeUntil.iterator();
                while (it.hasNext()) {
                    arrayList2.add(Integer.valueOf(jSONArrayOptJSONArray.getInt(((IntIterator) it).nextInt())));
                }
                arrayList = arrayList2;
            } else {
                arrayList = null;
            }
            String string6 = o.getString("selectionHash");
            Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
            return new FondantWorkspace(string, string2, z, i, i2, z2, string3, string4, f, f2, z3, thresholdMethodValueOf, i3, i4, f3, f4, f5, z4, z5, arrayList, string6, (float) o.getDouble("originX"), (float) o.getDouble("originY"), o.optBoolean("bold", false), (float) o.optDouble("boldAmount", 0.3d)).validate();
        }
    }
}
