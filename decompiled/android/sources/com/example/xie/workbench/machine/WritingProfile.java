package com.example.xie.workbench.machine;

import com.example.xie.workbench.ModePreferences;
import com.example.xie.workbench.SoftwarePreferences;
import com.example.xie.workbench.WorkbenchStateKt;
import com.example.xie.workbench.machine.MotionRequest;
import com.example.xie.workbench.writing.PathDocument;
import com.example.xie.workbench.writing.TrialWritePolicy;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WritingProfile.kt */
@Metadata(m443d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u0003\b\u0081\b\u0018\u0000 K2\u00020\u0001:\u0001KB\u008d\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\n\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\n\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017J.\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020/2\u0006\u00100\u001a\u0002012\u0016\b\u0002\u00102\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u000103J$\u00104\u001a\u00020-2\u0006\u00100\u001a\u0002012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000303H\u0002J\u0018\u00105\u001a\u00020-2\u0006\u0010.\u001a\u00020/2\u0006\u00100\u001a\u000201H\u0002J\t\u00106\u001a\u00020\u0003HÆ\u0003J\t\u00107\u001a\u00020\u0003HÆ\u0003J\t\u00108\u001a\u00020\u0003HÆ\u0003J\t\u00109\u001a\u00020\u0003HÆ\u0003J\t\u0010:\u001a\u00020\bHÆ\u0003J\t\u0010;\u001a\u00020\nHÆ\u0003J\t\u0010<\u001a\u00020\nHÆ\u0003J\t\u0010=\u001a\u00020\nHÆ\u0003J\t\u0010>\u001a\u00020\nHÆ\u0003J\t\u0010?\u001a\u00020\u0003HÆ\u0003J\t\u0010@\u001a\u00020\nHÆ\u0003J\t\u0010A\u001a\u00020\u0003HÆ\u0003J\t\u0010B\u001a\u00020\u0003HÆ\u0003J\t\u0010C\u001a\u00020\u0013HÆ\u0003J\t\u0010D\u001a\u00020\u0015HÆ\u0003J\u009f\u0001\u0010E\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\n2\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\n2\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u0015HÆ\u0001J\u0013\u0010F\u001a\u00020\n2\b\u0010G\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010H\u001a\u00020IHÖ\u0001J\t\u0010J\u001a\u00020\bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0019R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0019R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u000b\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b!\u0010 R\u0011\u0010\f\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010 R\u0011\u0010\r\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b#\u0010 R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0019R\u0011\u0010\u000f\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b%\u0010 R\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0019R\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0019R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0011\u0010\u0014\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+¨\u0006L"}, m444d2 = {"Lcom/example/xie/workbench/machine/WritingProfile;", "", "travelFeed", "", "writeFeed", "zFeed", "penDown", "origin", "", "invertX", "", "invertY", "swapXY", "returnHome", "returnLift", "penDownVariation", "penDownStart", "penDownEnd", "dynamics", "Lcom/example/xie/workbench/machine/StrokeDynamics;", "mode", "Lcom/example/xie/workbench/ModePreferences;", "<init>", "(DDDDLjava/lang/String;ZZZZDZDDLcom/example/xie/workbench/machine/StrokeDynamics;Lcom/example/xie/workbench/ModePreferences;)V", "getTravelFeed", "()D", "getWriteFeed", "getZFeed", "getPenDown", "getOrigin", "()Ljava/lang/String;", "getInvertX", "()Z", "getInvertY", "getSwapXY", "getReturnHome", "getReturnLift", "getPenDownVariation", "getPenDownStart", "getPenDownEnd", "getDynamics", "()Lcom/example/xie/workbench/machine/StrokeDynamics;", "getMode", "()Lcom/example/xie/workbench/ModePreferences;", "limits", "Lcom/example/xie/workbench/machine/MachineSafety;", "request", "Lcom/example/xie/workbench/machine/MotionRequest;", "frame", "Lcom/example/xie/workbench/machine/MachineFrame;", "writingOrigin", "Lkotlin/Pair;", "originLimits", "manualLimits", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "copy", "equals", "other", "hashCode", "", "toString", "Companion", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class WritingProfile {
    public static final int $stable = 0;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String DEFAULT_PRESET = "标准";
    private final StrokeDynamics dynamics;
    private final boolean invertX;
    private final boolean invertY;
    private final ModePreferences mode;
    private final String origin;
    private final double penDown;
    private final double penDownEnd;
    private final double penDownStart;
    private final boolean penDownVariation;
    private final boolean returnHome;
    private final double returnLift;
    private final boolean swapXY;
    private final double travelFeed;
    private final double writeFeed;
    private final double zFeed;

    /* compiled from: WritingProfile.kt */
    @Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MotionRequest.Kind.values().length];
            try {
                iArr[MotionRequest.Kind.JOG.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MotionRequest.Kind.PEN_UP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[MotionRequest.Kind.PEN_DOWN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static /* synthetic */ WritingProfile copy$default(WritingProfile writingProfile, double d, double d2, double d3, double d4, String str, boolean z, boolean z2, boolean z3, boolean z4, double d5, boolean z5, double d6, double d7, StrokeDynamics strokeDynamics, ModePreferences modePreferences, int i, Object obj) {
        double d8;
        double d9;
        double d10 = (i & 1) != 0 ? writingProfile.travelFeed : d;
        double d11 = (i & 2) != 0 ? writingProfile.writeFeed : d2;
        double d12 = (i & 4) != 0 ? writingProfile.zFeed : d3;
        double d13 = (i & 8) != 0 ? writingProfile.penDown : d4;
        String str2 = (i & 16) != 0 ? writingProfile.origin : str;
        boolean z6 = (i & 32) != 0 ? writingProfile.invertX : z;
        boolean z7 = (i & 64) != 0 ? writingProfile.invertY : z2;
        boolean z8 = (i & 128) != 0 ? writingProfile.swapXY : z3;
        boolean z9 = (i & 256) != 0 ? writingProfile.returnHome : z4;
        if ((i & 512) != 0) {
            d8 = d10;
            d9 = writingProfile.returnLift;
        } else {
            d8 = d10;
            d9 = d5;
        }
        return writingProfile.copy(d8, d11, d12, d13, str2, z6, z7, z8, z9, d9, (i & 1024) != 0 ? writingProfile.penDownVariation : z5, (i & 2048) != 0 ? writingProfile.penDownStart : d6, (i & 4096) != 0 ? writingProfile.penDownEnd : d7, (i & 8192) != 0 ? writingProfile.dynamics : strokeDynamics, (i & 16384) != 0 ? writingProfile.mode : modePreferences);
    }

    /* renamed from: component1, reason: from getter */
    public final double getTravelFeed() {
        return this.travelFeed;
    }

    /* renamed from: component10, reason: from getter */
    public final double getReturnLift() {
        return this.returnLift;
    }

    /* renamed from: component11, reason: from getter */
    public final boolean getPenDownVariation() {
        return this.penDownVariation;
    }

    /* renamed from: component12, reason: from getter */
    public final double getPenDownStart() {
        return this.penDownStart;
    }

    /* renamed from: component13, reason: from getter */
    public final double getPenDownEnd() {
        return this.penDownEnd;
    }

    /* renamed from: component14, reason: from getter */
    public final StrokeDynamics getDynamics() {
        return this.dynamics;
    }

    /* renamed from: component15, reason: from getter */
    public final ModePreferences getMode() {
        return this.mode;
    }

    /* renamed from: component2, reason: from getter */
    public final double getWriteFeed() {
        return this.writeFeed;
    }

    /* renamed from: component3, reason: from getter */
    public final double getZFeed() {
        return this.zFeed;
    }

    /* renamed from: component4, reason: from getter */
    public final double getPenDown() {
        return this.penDown;
    }

    /* renamed from: component5, reason: from getter */
    public final String getOrigin() {
        return this.origin;
    }

    /* renamed from: component6, reason: from getter */
    public final boolean getInvertX() {
        return this.invertX;
    }

    /* renamed from: component7, reason: from getter */
    public final boolean getInvertY() {
        return this.invertY;
    }

    /* renamed from: component8, reason: from getter */
    public final boolean getSwapXY() {
        return this.swapXY;
    }

    /* renamed from: component9, reason: from getter */
    public final boolean getReturnHome() {
        return this.returnHome;
    }

    public final WritingProfile copy(double travelFeed, double writeFeed, double zFeed, double penDown, String origin, boolean invertX, boolean invertY, boolean swapXY, boolean returnHome, double returnLift, boolean penDownVariation, double penDownStart, double penDownEnd, StrokeDynamics dynamics, ModePreferences mode) {
        Intrinsics.checkNotNullParameter(origin, "origin");
        Intrinsics.checkNotNullParameter(dynamics, "dynamics");
        Intrinsics.checkNotNullParameter(mode, "mode");
        return new WritingProfile(travelFeed, writeFeed, zFeed, penDown, origin, invertX, invertY, swapXY, returnHome, returnLift, penDownVariation, penDownStart, penDownEnd, dynamics, mode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WritingProfile)) {
            return false;
        }
        WritingProfile writingProfile = (WritingProfile) other;
        return Double.compare(this.travelFeed, writingProfile.travelFeed) == 0 && Double.compare(this.writeFeed, writingProfile.writeFeed) == 0 && Double.compare(this.zFeed, writingProfile.zFeed) == 0 && Double.compare(this.penDown, writingProfile.penDown) == 0 && Intrinsics.areEqual(this.origin, writingProfile.origin) && this.invertX == writingProfile.invertX && this.invertY == writingProfile.invertY && this.swapXY == writingProfile.swapXY && this.returnHome == writingProfile.returnHome && Double.compare(this.returnLift, writingProfile.returnLift) == 0 && this.penDownVariation == writingProfile.penDownVariation && Double.compare(this.penDownStart, writingProfile.penDownStart) == 0 && Double.compare(this.penDownEnd, writingProfile.penDownEnd) == 0 && Intrinsics.areEqual(this.dynamics, writingProfile.dynamics) && Intrinsics.areEqual(this.mode, writingProfile.mode);
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((Double.hashCode(this.travelFeed) * 31) + Double.hashCode(this.writeFeed)) * 31) + Double.hashCode(this.zFeed)) * 31) + Double.hashCode(this.penDown)) * 31) + this.origin.hashCode()) * 31) + Boolean.hashCode(this.invertX)) * 31) + Boolean.hashCode(this.invertY)) * 31) + Boolean.hashCode(this.swapXY)) * 31) + Boolean.hashCode(this.returnHome)) * 31) + Double.hashCode(this.returnLift)) * 31) + Boolean.hashCode(this.penDownVariation)) * 31) + Double.hashCode(this.penDownStart)) * 31) + Double.hashCode(this.penDownEnd)) * 31) + this.dynamics.hashCode()) * 31) + this.mode.hashCode();
    }

    public String toString() {
        return "WritingProfile(travelFeed=" + this.travelFeed + ", writeFeed=" + this.writeFeed + ", zFeed=" + this.zFeed + ", penDown=" + this.penDown + ", origin=" + this.origin + ", invertX=" + this.invertX + ", invertY=" + this.invertY + ", swapXY=" + this.swapXY + ", returnHome=" + this.returnHome + ", returnLift=" + this.returnLift + ", penDownVariation=" + this.penDownVariation + ", penDownStart=" + this.penDownStart + ", penDownEnd=" + this.penDownEnd + ", dynamics=" + this.dynamics + ", mode=" + this.mode + ")";
    }

    public WritingProfile(double d, double d2, double d3, double d4, String origin, boolean z, boolean z2, boolean z3, boolean z4, double d5, boolean z5, double d6, double d7, StrokeDynamics dynamics, ModePreferences mode) {
        Intrinsics.checkNotNullParameter(origin, "origin");
        Intrinsics.checkNotNullParameter(dynamics, "dynamics");
        Intrinsics.checkNotNullParameter(mode, "mode");
        this.travelFeed = d;
        this.writeFeed = d2;
        this.zFeed = d3;
        this.penDown = d4;
        this.origin = origin;
        this.invertX = z;
        this.invertY = z2;
        this.swapXY = z3;
        this.returnHome = z4;
        this.returnLift = d5;
        this.penDownVariation = z5;
        this.penDownStart = d6;
        this.penDownEnd = d7;
        this.dynamics = dynamics;
        this.mode = mode;
    }

    public final double getPenDown() {
        return this.penDown;
    }

    public final double getTravelFeed() {
        return this.travelFeed;
    }

    public final double getWriteFeed() {
        return this.writeFeed;
    }

    public final double getZFeed() {
        return this.zFeed;
    }

    public final boolean getInvertX() {
        return this.invertX;
    }

    public final boolean getInvertY() {
        return this.invertY;
    }

    public final String getOrigin() {
        return this.origin;
    }

    public final boolean getSwapXY() {
        return this.swapXY;
    }

    public final boolean getReturnHome() {
        return this.returnHome;
    }

    public final double getReturnLift() {
        return this.returnLift;
    }

    public final double getPenDownEnd() {
        return this.penDownEnd;
    }

    public final double getPenDownStart() {
        return this.penDownStart;
    }

    public final boolean getPenDownVariation() {
        return this.penDownVariation;
    }

    public /* synthetic */ WritingProfile(double d, double d2, double d3, double d4, String str, boolean z, boolean z2, boolean z3, boolean z4, double d5, boolean z5, double d6, double d7, StrokeDynamics strokeDynamics, ModePreferences modePreferences, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(d, d2, d3, d4, str, z, z2, z3, (i & 256) != 0 ? false : z4, (i & 512) != 0 ? 0.0d : d5, (i & 1024) != 0 ? false : z5, (i & 2048) != 0 ? 3.0d : d6, (i & 4096) != 0 ? 4.0d : d7, (i & 8192) != 0 ? new StrokeDynamics(false, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 511, null) : strokeDynamics, (i & 16384) != 0 ? new ModePreferences(false, 0, 0, 7, null) : modePreferences);
    }

    public final StrokeDynamics getDynamics() {
        return this.dynamics;
    }

    public final ModePreferences getMode() {
        return this.mode;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MachineSafety limits$default(WritingProfile writingProfile, MotionRequest motionRequest, MachineFrame machineFrame, Pair pair, int i, Object obj) {
        if ((i & 4) != 0) {
            pair = null;
        }
        return writingProfile.limits(motionRequest, machineFrame, pair);
    }

    public final MachineSafety limits(MotionRequest request, MachineFrame frame, Pair<Double, Double> writingOrigin) {
        Pair<Double, Double> pair;
        PathDocument document;
        double d;
        List listOf;
        List plus;
        Double valueOf;
        Double valueOf2;
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(frame, "frame");
        int i = 2;
        if (CollectionsKt.listOf((Object[]) new MotionRequest.Kind[]{MotionRequest.Kind.JOG, MotionRequest.Kind.PEN_UP, MotionRequest.Kind.PEN_DOWN}).contains(request.getKind())) {
            return manualLimits(request, frame);
        }
        if (request.getKind() == MotionRequest.Kind.RETURN_ORIGIN) {
            return originLimits(frame, writingOrigin == null ? TuplesKt.m451to(Double.valueOf(0.0d), Double.valueOf(0.0d)) : writingOrigin);
        }
        if (!CollectionsKt.listOf((Object[]) new MotionRequest.Kind[]{MotionRequest.Kind.WRITING, MotionRequest.Kind.TRIAL_WRITING, MotionRequest.Kind.BOUNDARY}).contains(request.getKind())) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        boolean z = this.returnHome || request.getKind() == MotionRequest.Kind.BOUNDARY;
        if (writingOrigin == null) {
            if (this.returnHome || !CollectionsKt.listOf((Object[]) new MotionRequest.Kind[]{MotionRequest.Kind.WRITING, MotionRequest.Kind.TRIAL_WRITING}).contains(request.getKind())) {
                valueOf = Double.valueOf(0.0d);
                valueOf2 = Double.valueOf(0.0d);
            } else {
                valueOf = frame.getWork().get(0);
                valueOf2 = frame.getWork().get(1);
            }
            pair = TuplesKt.m451to(valueOf, valueOf2);
        } else {
            pair = writingOrigin;
        }
        TrialWritePolicy.Prepared trial = request.getTrial();
        if ((trial == null || (document = trial.getDocument()) == null) && (document = request.getDocument()) == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        PathDocument pathDocument = document;
        Pair<Double, Double> paperSize = WritingProfileKt.paperSize(request, pathDocument);
        double doubleValue = paperSize.component1().doubleValue();
        double doubleValue2 = paperSize.component2().doubleValue();
        List listOf2 = CollectionsKt.listOf((Object[]) new Double[]{Double.valueOf(this.travelFeed), Double.valueOf(this.writeFeed), Double.valueOf(this.zFeed)});
        if (!(listOf2 instanceof Collection) || !listOf2.isEmpty()) {
            Iterator it = listOf2.iterator();
            while (it.hasNext()) {
                double doubleValue3 = ((Number) it.next()).doubleValue();
                if (Math.abs(doubleValue3) > Double.MAX_VALUE || 1.0d > doubleValue3 || doubleValue3 > 10000.0d) {
                    throw new IllegalArgumentException("请检查速度设置，速度需为1–10000 mm/min".toString());
                }
            }
        }
        if (Math.abs(this.penDown) <= Double.MAX_VALUE) {
            double d2 = this.penDown;
            if (0.05d <= d2 && d2 <= 10.0d) {
                if (this.penDownVariation) {
                    d = Double.MAX_VALUE;
                    List listOf3 = CollectionsKt.listOf((Object[]) new Double[]{Double.valueOf(this.penDownStart), Double.valueOf(this.penDownEnd)});
                    if (!(listOf3 instanceof Collection) || !listOf3.isEmpty()) {
                        Iterator it2 = listOf3.iterator();
                        while (it2.hasNext()) {
                            double doubleValue4 = ((Number) it2.next()).doubleValue();
                            if (Math.abs(doubleValue4) > Double.MAX_VALUE || 0.05d > doubleValue4 || doubleValue4 > 10.0d) {
                                throw new IllegalArgumentException("起笔、收笔力度需为0.05–10 mm".toString());
                            }
                        }
                    }
                } else {
                    d = Double.MAX_VALUE;
                }
                if (Math.abs(this.returnLift) <= d) {
                    double d3 = this.returnLift;
                    if (0.0d <= d3 && d3 <= 3.0d) {
                        if (Math.abs(pathDocument.getPaperWidthMm()) > Float.MAX_VALUE || Math.abs(pathDocument.getPaperHeightMm()) > Float.MAX_VALUE || pathDocument.getPaperWidthMm() <= 0.0f || pathDocument.getPaperHeightMm() <= 0.0f) {
                            throw new IllegalArgumentException("Failed requirement.".toString());
                        }
                        Function2<Double, Double, Pair<Double, Double>> outputTransform$app = new CoordinateConfig(this.origin, this.invertX, this.invertY, this.swapXY).outputTransform$app(pathDocument, request.getPage(), doubleValue, doubleValue2);
                        List<Pair> listOf4 = CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.m451to(Double.valueOf(0.0d), Double.valueOf(0.0d)), TuplesKt.m451to(Double.valueOf(pathDocument.getPaperWidthMm()), Double.valueOf(0.0d)), TuplesKt.m451to(Double.valueOf(0.0d), Double.valueOf(pathDocument.getPaperHeightMm())), TuplesKt.m451to(Double.valueOf(pathDocument.getPaperWidthMm()), Double.valueOf(pathDocument.getPaperHeightMm()))});
                        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listOf4, 10));
                        for (Pair pair2 : listOf4) {
                            arrayList.add(outputTransform$app.invoke(Double.valueOf(((Number) pair2.component1()).doubleValue() + pathDocument.getViewportLeftMm()), Double.valueOf(((Number) pair2.component2()).doubleValue() + pathDocument.getViewportTopMm())));
                            i = i;
                            z = z;
                        }
                        boolean z2 = z;
                        int i2 = i;
                        ArrayList arrayList2 = arrayList;
                        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
                        Iterator it3 = arrayList2.iterator();
                        while (it3.hasNext()) {
                            arrayList3.add(Double.valueOf(((Number) ((Pair) it3.next()).getFirst()).doubleValue() + pair.getFirst().doubleValue() + frame.getOffset().get(0).doubleValue()));
                        }
                        List plus2 = CollectionsKt.plus((Collection) CollectionsKt.plus((Collection<? extends Double>) arrayList3, frame.getMachine().get(0)), (Iterable) (z2 ? CollectionsKt.listOf(Double.valueOf(pair.getFirst().doubleValue() + frame.getOffset().get(0).doubleValue())) : CollectionsKt.emptyList()));
                        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
                        Iterator it4 = arrayList2.iterator();
                        while (it4.hasNext()) {
                            arrayList4.add(Double.valueOf(((Number) ((Pair) it4.next()).getSecond()).doubleValue() + pair.getSecond().doubleValue() + frame.getOffset().get(1).doubleValue()));
                        }
                        List plus3 = CollectionsKt.plus((Collection) CollectionsKt.plus((Collection<? extends Double>) arrayList4, frame.getMachine().get(1)), (Iterable) (z2 ? CollectionsKt.listOf(Double.valueOf(pair.getSecond().doubleValue() + frame.getOffset().get(1).doubleValue())) : CollectionsKt.emptyList()));
                        this.dynamics.validate();
                        if (this.dynamics.getEnabled()) {
                            Double[] dArr = new Double[3];
                            dArr[0] = Double.valueOf(this.dynamics.getStartDepth());
                            dArr[1] = Double.valueOf(this.dynamics.getBodyDepth());
                            dArr[i2] = Double.valueOf(this.dynamics.getEndDepth());
                            listOf = CollectionsKt.listOf((Object[]) dArr);
                        } else if (this.penDownVariation) {
                            Double[] dArr2 = new Double[i2];
                            dArr2[0] = Double.valueOf(this.penDownStart);
                            dArr2[1] = Double.valueOf(this.penDownEnd);
                            listOf = CollectionsKt.listOf((Object[]) dArr2);
                        } else {
                            listOf = CollectionsKt.listOf(Double.valueOf(this.penDown));
                        }
                        if (this.mode.getLaser()) {
                            plus = CollectionsKt.listOf(frame.getMachine().get(2));
                        } else {
                            List listOf5 = CollectionsKt.listOf((Object[]) new Double[]{frame.getMachine().get(2), frame.getOffset().get(2)});
                            List list = listOf;
                            ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                            Iterator it5 = list.iterator();
                            while (it5.hasNext()) {
                                arrayList5.add(Double.valueOf(((Number) it5.next()).doubleValue() + frame.getOffset().get(2).doubleValue()));
                            }
                            plus = CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) listOf5, (Iterable) arrayList5), (Iterable) (this.returnHome ? CollectionsKt.listOf(Double.valueOf(frame.getOffset().get(2).doubleValue() - this.returnLift)) : CollectionsKt.emptyList()));
                        }
                        double d4 = frame.getCoordinateReportInches() ? 0.03d : 0.001d;
                        List list2 = plus2;
                        List list3 = plus3;
                        List list4 = plus;
                        return new MachineSafety(CollectionsKt.minOrThrow((Iterable<Double>) list2) - d4, CollectionsKt.maxOrThrow((Iterable<Double>) list2) + d4, CollectionsKt.minOrThrow((Iterable<Double>) list3) - d4, CollectionsKt.maxOrThrow((Iterable<Double>) list3) + d4, CollectionsKt.minOrThrow((Iterable<Double>) list4) - d4, CollectionsKt.maxOrThrow((Iterable<Double>) list4) + d4, 0.0d, this.penDown, this.travelFeed, this.writeFeed, this.zFeed, this.origin, this.invertX, this.invertY, this.swapXY, true, false, this.returnHome, this.returnLift, !this.mode.getLaser() && this.penDownVariation, this.penDownStart, this.penDownEnd, pair.getFirst().doubleValue(), pair.getSecond().doubleValue(), this.mode.getLaser() ? new StrokeDynamics(false, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 511, null) : this.dynamics, this.mode, 65536, null).validate();
                    }
                }
                throw new IllegalArgumentException("回起点抬笔高度需为0–3 mm".toString());
            }
        }
        throw new IllegalArgumentException("请检查落笔高度，范围为0.05–10 mm".toString());
    }

    private final MachineSafety originLimits(MachineFrame frame, Pair<Double, Double> origin) {
        Double[] dArr = new Double[3];
        dArr[0] = Double.valueOf(frame.getOffset().get(0).doubleValue() + origin.getFirst().doubleValue());
        dArr[1] = Double.valueOf(frame.getOffset().get(1).doubleValue() + origin.getSecond().doubleValue());
        dArr[2] = Double.valueOf((this.mode.getLaser() ? frame.getMachine() : frame.getOffset()).get(2).doubleValue());
        List listOf = CollectionsKt.listOf((Object[]) dArr);
        double d = frame.getCoordinateReportInches() ? 0.03d : 0.001d;
        double d2 = d;
        return new MachineSafety(Math.min(frame.getMachine().get(0).doubleValue(), ((Number) listOf.get(0)).doubleValue()) - d, Math.max(frame.getMachine().get(0).doubleValue(), ((Number) listOf.get(0)).doubleValue()) + d, Math.min(frame.getMachine().get(1).doubleValue(), ((Number) listOf.get(1)).doubleValue()) - d, Math.max(frame.getMachine().get(1).doubleValue(), ((Number) listOf.get(1)).doubleValue()) + d2, Math.min(frame.getMachine().get(2).doubleValue(), ((Number) listOf.get(2)).doubleValue()) - d2, Math.max(frame.getMachine().get(2).doubleValue(), ((Number) listOf.get(2)).doubleValue()) + d2, 0.0d, this.penDown, this.travelFeed, this.writeFeed, this.zFeed, this.origin, this.invertX, this.invertY, this.swapXY, true, false, false, 0.0d, false, 0.0d, 0.0d, origin.getFirst().doubleValue(), origin.getSecond().doubleValue(), null, this.mode, 20905984, null).validate();
    }

    private final MachineSafety manualLimits(MotionRequest request, MachineFrame frame) {
        List listOf;
        if (this.mode.getLaser()) {
            throw new IllegalArgumentException("请切换为书写模式".toString());
        }
        List listOf2 = CollectionsKt.listOf((Object[]) new Double[]{Double.valueOf(this.travelFeed), Double.valueOf(this.zFeed)});
        if (!(listOf2 instanceof Collection) || !listOf2.isEmpty()) {
            Iterator it = listOf2.iterator();
            while (it.hasNext()) {
                double doubleValue = ((Number) it.next()).doubleValue();
                if (Math.abs(doubleValue) > Double.MAX_VALUE || 1.0d > doubleValue || doubleValue > 10000.0d) {
                    throw new IllegalArgumentException("请检查速度设置".toString());
                }
            }
        }
        if (Math.abs(this.penDown) <= Double.MAX_VALUE) {
            double d = this.penDown;
            if (0.05d <= d && d <= 10.0d) {
                if (request.getDocument() != null || request.getTrial() != null) {
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
                int i = WhenMappings.$EnumSwitchMapping$0[request.getKind().ordinal()];
                if (i == 1) {
                    List<Integer> jogDistancesMm = WorkbenchStateKt.getJogDistancesMm();
                    ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(jogDistancesMm, 10));
                    Iterator<T> it2 = jogDistancesMm.iterator();
                    while (it2.hasNext()) {
                        arrayList.add(Double.valueOf(((Number) it2.next()).intValue()));
                    }
                    if (!arrayList.contains(Double.valueOf(Math.abs(request.getDx()) + Math.abs(request.getDy()))) || (request.getDx() != 0.0d && request.getDy() != 0.0d)) {
                        throw new IllegalArgumentException("点动距离无效".toString());
                    }
                    listOf = CollectionsKt.listOf((Object[]) new Double[]{Double.valueOf(frame.getWork().get(0).doubleValue() + request.getDx()), Double.valueOf(frame.getWork().get(1).doubleValue() + request.getDy()), frame.getWork().get(2)});
                } else if (i == 2) {
                    listOf = CollectionsKt.listOf((Object[]) new Double[]{frame.getWork().get(0), frame.getWork().get(1), Double.valueOf(0.0d)});
                } else {
                    if (i != 3) {
                        throw new IllegalStateException("不支持的手动操作".toString());
                    }
                    listOf = CollectionsKt.listOf((Object[]) new Double[]{frame.getWork().get(0), frame.getWork().get(1), Double.valueOf(this.penDown)});
                }
                List list = listOf;
                List<Double> offset = frame.getOffset();
                Iterator it3 = list.iterator();
                Iterator<T> it4 = offset.iterator();
                ArrayList arrayList2 = new ArrayList(Math.min(CollectionsKt.collectionSizeOrDefault(list, 10), CollectionsKt.collectionSizeOrDefault(offset, 10)));
                while (it3.hasNext() && it4.hasNext()) {
                    arrayList2.add(Double.valueOf(((Number) it3.next()).doubleValue() + ((Number) it4.next()).doubleValue()));
                }
                ArrayList arrayList3 = arrayList2;
                return new MachineSafety(Math.min(frame.getMachine().get(0).doubleValue(), ((Number) arrayList3.get(0)).doubleValue()) - 0.03d, Math.max(frame.getMachine().get(0).doubleValue(), ((Number) arrayList3.get(0)).doubleValue()) + 0.03d, Math.min(frame.getMachine().get(1).doubleValue(), ((Number) arrayList3.get(1)).doubleValue()) - 0.03d, Math.max(frame.getMachine().get(1).doubleValue(), ((Number) arrayList3.get(1)).doubleValue()) + 0.03d, Math.min(frame.getMachine().get(2).doubleValue(), ((Number) arrayList3.get(2)).doubleValue()) - 0.03d, Math.max(frame.getMachine().get(2).doubleValue(), ((Number) arrayList3.get(2)).doubleValue()) + 0.03d, 0.0d, this.penDown, this.travelFeed, this.writeFeed, this.zFeed, null, false, false, false, false, true, false, 0.0d, false, 0.0d, 0.0d, 0.0d, 0.0d, null, null, 67041280, null).validate();
            }
        }
        throw new IllegalArgumentException("请检查落笔高度，范围为0.05–10 mm".toString());
    }

    /* compiled from: WritingProfile.kt */
    @Metadata(m443d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\u0005J.\u0010\t\u001a\u00020\n2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00072\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\r0\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m444d2 = {"Lcom/example/xie/workbench/machine/WritingProfile$Companion;", "", "<init>", "()V", "DEFAULT_PRESET", "", "presetValues", "", "name", "fromSettings", "Lcom/example/xie/workbench/machine/WritingProfile;", "values", "toggles", "", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Map<String, String> presetValues(String name) {
            List listOf;
            Intrinsics.checkNotNullParameter(name, "name");
            int hashCode = name.hashCode();
            if (hashCode != 798100) {
                if (hashCode != 846495) {
                    if (hashCode != 1022408 || !name.equals("精细")) {
                        return null;
                    }
                    listOf = CollectionsKt.listOf((Object[]) new String[]{"1000", "1000", "1000"});
                } else {
                    if (!name.equals(WritingProfile.DEFAULT_PRESET)) {
                        return null;
                    }
                    listOf = CollectionsKt.listOf((Object[]) new String[]{"5000", "5000", "8000"});
                }
            } else {
                if (!name.equals("快速")) {
                    return null;
                }
                listOf = CollectionsKt.listOf((Object[]) new String[]{"8000", "8000", "10000"});
            }
            return MapsKt.toMap(CollectionsKt.zip(CollectionsKt.listOf((Object[]) new String[]{"travelSpeed", "writeSpeed", "dropSpeed"}), listOf));
        }

        public final WritingProfile fromSettings(Map<String, String> values, Map<String, Boolean> toggles) {
            Intrinsics.checkNotNullParameter(values, "values");
            Intrinsics.checkNotNullParameter(toggles, "toggles");
            MotionSettings from = MotionSettings.INSTANCE.from(values, toggles);
            SoftwarePreferences read = SoftwarePreferences.INSTANCE.read(values, toggles);
            double travelFeed = from.getTravelFeed();
            double writeFeed = from.getWriteFeed();
            double zFeed = from.getZFeed();
            double penDown = from.getPenDown();
            String str = values.get("origin");
            if (str == null) {
                str = "左上";
            }
            String str2 = str;
            boolean areEqual = Intrinsics.areEqual((Object) toggles.get("reverseX"), (Object) true);
            boolean areEqual2 = Intrinsics.areEqual((Object) toggles.get("reverseY"), (Object) true);
            boolean areEqual3 = Intrinsics.areEqual((Object) toggles.get("swapXY"), (Object) true);
            boolean returnHome = read.getReturnHome();
            Double lift = read.getLift();
            if (lift != null) {
                return new WritingProfile(travelFeed, writeFeed, zFeed, penDown, str2, areEqual, areEqual2, areEqual3, returnHome, lift.doubleValue(), from.getVariationEnabled(), from.getStartZ(), from.getEndZ(), from.getDynamics(), null, 16384, null);
            }
            throw new IllegalArgumentException("Required value was null.".toString());
        }
    }
}
