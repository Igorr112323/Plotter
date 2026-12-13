package com.example.xie.workbench.machine;

import com.example.xie.workbench.writing.PathDocument;
import com.example.xie.workbench.writing.TrialWritePolicy;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.i18n.MessageBundle;

/* compiled from: MotionPlan.kt */
@Metadata(m443d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b+\b\u0081\b\u0018\u00002\u00020\u0001:\u0001>B\u0081\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\b\b\u0002\u0010\u0012\u001a\u00020\r\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0006HÆ\u0003J\t\u0010/\u001a\u00020\bHÆ\u0003J\t\u00100\u001a\u00020\bHÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\t\u00102\u001a\u00020\rHÆ\u0003J\u0010\u00103\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010$J\u0010\u00104\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010$J\u000b\u00105\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\t\u00106\u001a\u00020\rHÆ\u0003J\t\u00107\u001a\u00020\u0014HÆ\u0003J\u008e\u0001\u00108\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u0012\u001a\u00020\r2\b\b\u0002\u0010\u0013\u001a\u00020\u0014HÆ\u0001¢\u0006\u0002\u00109J\u0013\u0010:\u001a\u00020\u00142\b\u0010;\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010<\u001a\u00020\rHÖ\u0001J\t\u0010=\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001dR\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0015\u0010\u000e\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010%\u001a\u0004\b#\u0010$R\u0015\u0010\u000f\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010%\u001a\u0004\b&\u0010$R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0011\u0010\u0012\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\"R\u0011\u0010\u0013\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+¨\u0006?"}, m444d2 = {"Lcom/example/xie/workbench/machine/MotionRequest;", "", MessageBundle.TITLE_ENTRY, "", "source", "kind", "Lcom/example/xie/workbench/machine/MotionRequest$Kind;", "dx", "", "dy", "document", "Lcom/example/xie/workbench/writing/PathDocument;", "page", "", "logicalPaperWidth", "logicalPaperHeight", "trial", "Lcom/example/xie/workbench/writing/TrialWritePolicy$Prepared;", "svipFeatures", "returnAfterCompletion", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/example/xie/workbench/machine/MotionRequest$Kind;DDLcom/example/xie/workbench/writing/PathDocument;ILjava/lang/Double;Ljava/lang/Double;Lcom/example/xie/workbench/writing/TrialWritePolicy$Prepared;IZ)V", "getTitle", "()Ljava/lang/String;", "getSource", "getKind", "()Lcom/example/xie/workbench/machine/MotionRequest$Kind;", "getDx", "()D", "getDy", "getDocument", "()Lcom/example/xie/workbench/writing/PathDocument;", "getPage", "()I", "getLogicalPaperWidth", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getLogicalPaperHeight", "getTrial", "()Lcom/example/xie/workbench/writing/TrialWritePolicy$Prepared;", "getSvipFeatures", "getReturnAfterCompletion", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "(Ljava/lang/String;Ljava/lang/String;Lcom/example/xie/workbench/machine/MotionRequest$Kind;DDLcom/example/xie/workbench/writing/PathDocument;ILjava/lang/Double;Ljava/lang/Double;Lcom/example/xie/workbench/writing/TrialWritePolicy$Prepared;IZ)Lcom/example/xie/workbench/machine/MotionRequest;", "equals", "other", "hashCode", "toString", "Kind", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class MotionRequest {
    public static final int $stable = 8;
    private final PathDocument document;
    private final double dx;
    private final double dy;
    private final Kind kind;
    private final Double logicalPaperHeight;
    private final Double logicalPaperWidth;
    private final int page;
    private final boolean returnAfterCompletion;
    private final String source;
    private final int svipFeatures;
    private final String title;
    private final TrialWritePolicy.Prepared trial;

    /* renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: component10, reason: from getter */
    public final TrialWritePolicy.Prepared getTrial() {
        return this.trial;
    }

    /* renamed from: component11, reason: from getter */
    public final int getSvipFeatures() {
        return this.svipFeatures;
    }

    /* renamed from: component12, reason: from getter */
    public final boolean getReturnAfterCompletion() {
        return this.returnAfterCompletion;
    }

    /* renamed from: component2, reason: from getter */
    public final String getSource() {
        return this.source;
    }

    /* renamed from: component3, reason: from getter */
    public final Kind getKind() {
        return this.kind;
    }

    /* renamed from: component4, reason: from getter */
    public final double getDx() {
        return this.dx;
    }

    /* renamed from: component5, reason: from getter */
    public final double getDy() {
        return this.dy;
    }

    /* renamed from: component6, reason: from getter */
    public final PathDocument getDocument() {
        return this.document;
    }

    /* renamed from: component7, reason: from getter */
    public final int getPage() {
        return this.page;
    }

    /* renamed from: component8, reason: from getter */
    public final Double getLogicalPaperWidth() {
        return this.logicalPaperWidth;
    }

    /* renamed from: component9, reason: from getter */
    public final Double getLogicalPaperHeight() {
        return this.logicalPaperHeight;
    }

    public final MotionRequest copy(String title, String source, Kind kind, double dx, double dy, PathDocument document, int page, Double logicalPaperWidth, Double logicalPaperHeight, TrialWritePolicy.Prepared trial, int svipFeatures, boolean returnAfterCompletion) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(kind, "kind");
        return new MotionRequest(title, source, kind, dx, dy, document, page, logicalPaperWidth, logicalPaperHeight, trial, svipFeatures, returnAfterCompletion);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MotionRequest)) {
            return false;
        }
        MotionRequest motionRequest = (MotionRequest) other;
        return Intrinsics.areEqual(this.title, motionRequest.title) && Intrinsics.areEqual(this.source, motionRequest.source) && this.kind == motionRequest.kind && Double.compare(this.dx, motionRequest.dx) == 0 && Double.compare(this.dy, motionRequest.dy) == 0 && Intrinsics.areEqual(this.document, motionRequest.document) && this.page == motionRequest.page && Intrinsics.areEqual((Object) this.logicalPaperWidth, (Object) motionRequest.logicalPaperWidth) && Intrinsics.areEqual((Object) this.logicalPaperHeight, (Object) motionRequest.logicalPaperHeight) && Intrinsics.areEqual(this.trial, motionRequest.trial) && this.svipFeatures == motionRequest.svipFeatures && this.returnAfterCompletion == motionRequest.returnAfterCompletion;
    }

    public int hashCode() {
        int hashCode = ((((((((this.title.hashCode() * 31) + this.source.hashCode()) * 31) + this.kind.hashCode()) * 31) + Double.hashCode(this.dx)) * 31) + Double.hashCode(this.dy)) * 31;
        PathDocument pathDocument = this.document;
        int hashCode2 = (((hashCode + (pathDocument == null ? 0 : pathDocument.hashCode())) * 31) + Integer.hashCode(this.page)) * 31;
        Double d = this.logicalPaperWidth;
        int hashCode3 = (hashCode2 + (d == null ? 0 : d.hashCode())) * 31;
        Double d2 = this.logicalPaperHeight;
        int hashCode4 = (hashCode3 + (d2 == null ? 0 : d2.hashCode())) * 31;
        TrialWritePolicy.Prepared prepared = this.trial;
        return ((((hashCode4 + (prepared != null ? prepared.hashCode() : 0)) * 31) + Integer.hashCode(this.svipFeatures)) * 31) + Boolean.hashCode(this.returnAfterCompletion);
    }

    public String toString() {
        return "MotionRequest(title=" + this.title + ", source=" + this.source + ", kind=" + this.kind + ", dx=" + this.dx + ", dy=" + this.dy + ", document=" + this.document + ", page=" + this.page + ", logicalPaperWidth=" + this.logicalPaperWidth + ", logicalPaperHeight=" + this.logicalPaperHeight + ", trial=" + this.trial + ", svipFeatures=" + this.svipFeatures + ", returnAfterCompletion=" + this.returnAfterCompletion + ")";
    }

    public MotionRequest(String title, String source, Kind kind, double d, double d2, PathDocument pathDocument, int i, Double d3, Double d4, TrialWritePolicy.Prepared prepared, int i2, boolean z) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(kind, "kind");
        this.title = title;
        this.source = source;
        this.kind = kind;
        this.dx = d;
        this.dy = d2;
        this.document = pathDocument;
        this.page = i;
        this.logicalPaperWidth = d3;
        this.logicalPaperHeight = d4;
        this.trial = prepared;
        this.svipFeatures = i2;
        this.returnAfterCompletion = z;
    }

    public /* synthetic */ MotionRequest(String str, String str2, Kind kind, double d, double d2, PathDocument pathDocument, int i, Double d3, Double d4, TrialWritePolicy.Prepared prepared, int i2, boolean z, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, kind, (i3 & 8) != 0 ? 0.0d : d, (i3 & 16) != 0 ? 0.0d : d2, (i3 & 32) != 0 ? null : pathDocument, (i3 & 64) != 0 ? 0 : i, (i3 & 128) != 0 ? null : d3, (i3 & 256) != 0 ? null : d4, (i3 & 512) != 0 ? null : prepared, (i3 & 1024) != 0 ? 0 : i2, (i3 & 2048) != 0 ? true : z);
    }

    public final double getDx() {
        return this.dx;
    }

    public final double getDy() {
        return this.dy;
    }

    public final Kind getKind() {
        return this.kind;
    }

    public final String getSource() {
        return this.source;
    }

    public final String getTitle() {
        return this.title;
    }

    public final PathDocument getDocument() {
        return this.document;
    }

    public final Double getLogicalPaperHeight() {
        return this.logicalPaperHeight;
    }

    public final Double getLogicalPaperWidth() {
        return this.logicalPaperWidth;
    }

    public final int getPage() {
        return this.page;
    }

    public final TrialWritePolicy.Prepared getTrial() {
        return this.trial;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: MotionPlan.kt */
    @Metadata(m443d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, m444d2 = {"Lcom/example/xie/workbench/machine/MotionRequest$Kind;", "", "<init>", "(Ljava/lang/String;I)V", "JOG", "PEN_UP", "PEN_DOWN", "SMALL_PATH", "WRITING", "TRIAL_WRITING", "RETURN_ORIGIN", "BOUNDARY", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    public static final class Kind {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Kind[] $VALUES;
        public static final Kind JOG = new Kind("JOG", 0);
        public static final Kind PEN_UP = new Kind("PEN_UP", 1);
        public static final Kind PEN_DOWN = new Kind("PEN_DOWN", 2);
        public static final Kind SMALL_PATH = new Kind("SMALL_PATH", 3);
        public static final Kind WRITING = new Kind("WRITING", 4);
        public static final Kind TRIAL_WRITING = new Kind("TRIAL_WRITING", 5);
        public static final Kind RETURN_ORIGIN = new Kind("RETURN_ORIGIN", 6);
        public static final Kind BOUNDARY = new Kind("BOUNDARY", 7);

        private static final /* synthetic */ Kind[] $values() {
            return new Kind[]{JOG, PEN_UP, PEN_DOWN, SMALL_PATH, WRITING, TRIAL_WRITING, RETURN_ORIGIN, BOUNDARY};
        }

        public static EnumEntries<Kind> getEntries() {
            return $ENTRIES;
        }

        public static Kind valueOf(String str) {
            return (Kind) Enum.valueOf(Kind.class, str);
        }

        public static Kind[] values() {
            return (Kind[]) $VALUES.clone();
        }

        static {
            Kind[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private Kind(String str, int i) {
        }
    }

    public final boolean getReturnAfterCompletion() {
        return this.returnAfterCompletion;
    }

    public final int getSvipFeatures() {
        return this.svipFeatures;
    }
}
