package com.example.xie.workbench.machine;

import com.example.xie.workbench.ModePreferences;
import com.example.xie.workbench.storage.FileWorkbenchStore;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: MotionPlan.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bõ\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u001e\u0012\b\b\u0002\u0010\u001f\u001a\u00020 ¢\u0006\u0004\b!\u0010\"J\u0006\u0010F\u001a\u00020\u0000J\u0014\u0010G\u001a\u00020\u00112\f\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00030IJ\u000e\u0010J\u001a\n L*\u0004\u0018\u00010K0KJ\t\u0010M\u001a\u00020\u0003HÆ\u0003J\t\u0010N\u001a\u00020\u0003HÆ\u0003J\t\u0010O\u001a\u00020\u0003HÆ\u0003J\t\u0010P\u001a\u00020\u0003HÆ\u0003J\t\u0010Q\u001a\u00020\u0003HÆ\u0003J\t\u0010R\u001a\u00020\u0003HÆ\u0003J\t\u0010S\u001a\u00020\u0003HÆ\u0003J\t\u0010T\u001a\u00020\u0003HÆ\u0003J\t\u0010U\u001a\u00020\u0003HÆ\u0003J\t\u0010V\u001a\u00020\u0003HÆ\u0003J\t\u0010W\u001a\u00020\u0003HÆ\u0003J\t\u0010X\u001a\u00020\u000fHÆ\u0003J\t\u0010Y\u001a\u00020\u0011HÆ\u0003J\t\u0010Z\u001a\u00020\u0011HÆ\u0003J\t\u0010[\u001a\u00020\u0011HÆ\u0003J\t\u0010\\\u001a\u00020\u0011HÆ\u0003J\t\u0010]\u001a\u00020\u0011HÆ\u0003J\t\u0010^\u001a\u00020\u0011HÆ\u0003J\t\u0010_\u001a\u00020\u0003HÆ\u0003J\t\u0010`\u001a\u00020\u0011HÆ\u0003J\t\u0010a\u001a\u00020\u0003HÆ\u0003J\t\u0010b\u001a\u00020\u0003HÆ\u0003J\t\u0010c\u001a\u00020\u0003HÆ\u0003J\t\u0010d\u001a\u00020\u0003HÆ\u0003J\t\u0010e\u001a\u00020\u001eHÆ\u0003J\t\u0010f\u001a\u00020 HÆ\u0003J\u008d\u0002\u0010g\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u00112\b\b\u0002\u0010\u0015\u001a\u00020\u00112\b\b\u0002\u0010\u0016\u001a\u00020\u00112\b\b\u0002\u0010\u0017\u001a\u00020\u00032\b\b\u0002\u0010\u0018\u001a\u00020\u00112\b\b\u0002\u0010\u0019\u001a\u00020\u00032\b\b\u0002\u0010\u001a\u001a\u00020\u00032\b\b\u0002\u0010\u001b\u001a\u00020\u00032\b\b\u0002\u0010\u001c\u001a\u00020\u00032\b\b\u0002\u0010\u001d\u001a\u00020\u001e2\b\b\u0002\u0010\u001f\u001a\u00020 HÆ\u0001J\u0013\u0010h\u001a\u00020\u00112\b\u0010i\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010j\u001a\u00020kHÖ\u0001J\t\u0010l\u001a\u00020\u000fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010$R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010$R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010$R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010$R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010$R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010$R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010$R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010$R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010$R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b.\u0010$R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b1\u00102R\u0011\u0010\u0012\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b3\u00102R\u0011\u0010\u0013\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b4\u00102R\u0011\u0010\u0014\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b5\u00102R\u0011\u0010\u0015\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b6\u00102R\u0011\u0010\u0016\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b7\u00102R\u0011\u0010\u0017\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b8\u0010$R\u0011\u0010\u0018\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b9\u00102R\u0011\u0010\u0019\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b:\u0010$R\u0011\u0010\u001a\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b;\u0010$R\u0011\u0010\u001b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b<\u0010$R\u0011\u0010\u001c\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b=\u0010$R\u0011\u0010\u001d\u001a\u00020\u001e¢\u0006\b\n\u0000\u001a\u0004\b>\u0010?R\u0011\u0010\u001f\u001a\u00020 ¢\u0006\b\n\u0000\u001a\u0004\b@\u0010AR\u0011\u0010B\u001a\u00020C8F¢\u0006\u0006\u001a\u0004\bD\u0010E¨\u0006m"}, m444d2 = {"Lcom/example/xie/workbench/machine/MachineSafety;", "", "minX", "", "maxX", "minY", "maxY", "minZ", "maxZ", "penUp", "penDown", "travelFeed", "writeFeed", "zFeed", "origin", "", "invertX", "", "invertY", "swapXY", "presetWriting", "directManual", "returnHome", "returnLift", "penDownVariation", "penDownStart", "penDownEnd", "writingOriginX", "writingOriginY", "dynamics", "Lcom/example/xie/workbench/machine/StrokeDynamics;", "mode", "Lcom/example/xie/workbench/ModePreferences;", "<init>", "(DDDDDDDDDDDLjava/lang/String;ZZZZZZDZDDDDLcom/example/xie/workbench/machine/StrokeDynamics;Lcom/example/xie/workbench/ModePreferences;)V", "getMinX", "()D", "getMaxX", "getMinY", "getMaxY", "getMinZ", "getMaxZ", "getPenUp", "getPenDown", "getTravelFeed", "getWriteFeed", "getZFeed", "getOrigin", "()Ljava/lang/String;", "getInvertX", "()Z", "getInvertY", "getSwapXY", "getPresetWriting", "getDirectManual", "getReturnHome", "getReturnLift", "getPenDownVariation", "getPenDownStart", "getPenDownEnd", "getWritingOriginX", "getWritingOriginY", "getDynamics", "()Lcom/example/xie/workbench/machine/StrokeDynamics;", "getMode", "()Lcom/example/xie/workbench/ModePreferences;", "coordinates", "Lcom/example/xie/workbench/machine/CoordinateConfig;", "getCoordinates", "()Lcom/example/xie/workbench/machine/CoordinateConfig;", "validate", "contains", "machine", "", "json", "Lorg/json/JSONObject;", "kotlin.jvm.PlatformType", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "copy", "equals", "other", "hashCode", "", "toString", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final /* data */ class MachineSafety {
    public static final int $stable = 0;
    private final boolean directManual;
    private final StrokeDynamics dynamics;
    private final boolean invertX;
    private final boolean invertY;
    private final double maxX;
    private final double maxY;
    private final double maxZ;
    private final double minX;
    private final double minY;
    private final double minZ;
    private final ModePreferences mode;
    private final String origin;
    private final double penDown;
    private final double penDownEnd;
    private final double penDownStart;
    private final boolean penDownVariation;
    private final double penUp;
    private final boolean presetWriting;
    private final boolean returnHome;
    private final double returnLift;
    private final boolean swapXY;
    private final double travelFeed;
    private final double writeFeed;
    private final double writingOriginX;
    private final double writingOriginY;
    private final double zFeed;

    public static /* synthetic */ MachineSafety copy$default(MachineSafety machineSafety, double d, double d2, double d3, double d4, double d5, double d6, double d7, double d8, double d9, double d10, double d11, String str, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, double d12, boolean z7, double d13, double d14, double d15, double d16, StrokeDynamics strokeDynamics, ModePreferences modePreferences, int i, Object obj) {
        double d17 = (i & 1) != 0 ? machineSafety.minX : d;
        double d18 = (i & 2) != 0 ? machineSafety.maxX : d2;
        double d19 = (i & 4) != 0 ? machineSafety.minY : d3;
        double d20 = (i & 8) != 0 ? machineSafety.maxY : d4;
        double d21 = (i & 16) != 0 ? machineSafety.minZ : d5;
        double d22 = (i & 32) != 0 ? machineSafety.maxZ : d6;
        double d23 = (i & 64) != 0 ? machineSafety.penUp : d7;
        double d24 = d17;
        double d25 = (i & 128) != 0 ? machineSafety.penDown : d8;
        double d26 = (i & 256) != 0 ? machineSafety.travelFeed : d9;
        double d27 = (i & 512) != 0 ? machineSafety.writeFeed : d10;
        double d28 = (i & 1024) != 0 ? machineSafety.zFeed : d11;
        String str2 = (i & 2048) != 0 ? machineSafety.origin : str;
        return machineSafety.copy(d24, d18, d19, d20, d21, d22, d23, d25, d26, d27, d28, str2, (i & 4096) != 0 ? machineSafety.invertX : z, (i & 8192) != 0 ? machineSafety.invertY : z2, (i & 16384) != 0 ? machineSafety.swapXY : z3, (i & 32768) != 0 ? machineSafety.presetWriting : z4, (i & 65536) != 0 ? machineSafety.directManual : z5, (i & 131072) != 0 ? machineSafety.returnHome : z6, (i & 262144) != 0 ? machineSafety.returnLift : d12, (i & 524288) != 0 ? machineSafety.penDownVariation : z7, (i & 1048576) != 0 ? machineSafety.penDownStart : d13, (i & 2097152) != 0 ? machineSafety.penDownEnd : d14, (i & 4194304) != 0 ? machineSafety.writingOriginX : d15, (i & 8388608) != 0 ? machineSafety.writingOriginY : d16, (i & 16777216) != 0 ? machineSafety.dynamics : strokeDynamics, (i & FileWorkbenchStore.MAX_BYTES) != 0 ? machineSafety.mode : modePreferences);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final double getMinX() {
        return this.minX;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final double getWriteFeed() {
        return this.writeFeed;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final double getZFeed() {
        return this.zFeed;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getOrigin() {
        return this.origin;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final boolean getInvertX() {
        return this.invertX;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final boolean getInvertY() {
        return this.invertY;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final boolean getSwapXY() {
        return this.swapXY;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final boolean getPresetWriting() {
        return this.presetWriting;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final boolean getDirectManual() {
        return this.directManual;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final boolean getReturnHome() {
        return this.returnHome;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final double getReturnLift() {
        return this.returnLift;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final double getMaxX() {
        return this.maxX;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final boolean getPenDownVariation() {
        return this.penDownVariation;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final double getPenDownStart() {
        return this.penDownStart;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final double getPenDownEnd() {
        return this.penDownEnd;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final double getWritingOriginX() {
        return this.writingOriginX;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final double getWritingOriginY() {
        return this.writingOriginY;
    }

    /* JADX INFO: renamed from: component25, reason: from getter */
    public final StrokeDynamics getDynamics() {
        return this.dynamics;
    }

    /* JADX INFO: renamed from: component26, reason: from getter */
    public final ModePreferences getMode() {
        return this.mode;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final double getMinY() {
        return this.minY;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final double getMaxY() {
        return this.maxY;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final double getMinZ() {
        return this.minZ;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final double getMaxZ() {
        return this.maxZ;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final double getPenUp() {
        return this.penUp;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final double getPenDown() {
        return this.penDown;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final double getTravelFeed() {
        return this.travelFeed;
    }

    public final MachineSafety copy(double minX, double maxX, double minY, double maxY, double minZ, double maxZ, double penUp, double penDown, double travelFeed, double writeFeed, double zFeed, String origin, boolean invertX, boolean invertY, boolean swapXY, boolean presetWriting, boolean directManual, boolean returnHome, double returnLift, boolean penDownVariation, double penDownStart, double penDownEnd, double writingOriginX, double writingOriginY, StrokeDynamics dynamics, ModePreferences mode) {
        Intrinsics.checkNotNullParameter(origin, "origin");
        Intrinsics.checkNotNullParameter(dynamics, "dynamics");
        Intrinsics.checkNotNullParameter(mode, "mode");
        return new MachineSafety(minX, maxX, minY, maxY, minZ, maxZ, penUp, penDown, travelFeed, writeFeed, zFeed, origin, invertX, invertY, swapXY, presetWriting, directManual, returnHome, returnLift, penDownVariation, penDownStart, penDownEnd, writingOriginX, writingOriginY, dynamics, mode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MachineSafety)) {
            return false;
        }
        MachineSafety machineSafety = (MachineSafety) other;
        return Double.compare(this.minX, machineSafety.minX) == 0 && Double.compare(this.maxX, machineSafety.maxX) == 0 && Double.compare(this.minY, machineSafety.minY) == 0 && Double.compare(this.maxY, machineSafety.maxY) == 0 && Double.compare(this.minZ, machineSafety.minZ) == 0 && Double.compare(this.maxZ, machineSafety.maxZ) == 0 && Double.compare(this.penUp, machineSafety.penUp) == 0 && Double.compare(this.penDown, machineSafety.penDown) == 0 && Double.compare(this.travelFeed, machineSafety.travelFeed) == 0 && Double.compare(this.writeFeed, machineSafety.writeFeed) == 0 && Double.compare(this.zFeed, machineSafety.zFeed) == 0 && Intrinsics.areEqual(this.origin, machineSafety.origin) && this.invertX == machineSafety.invertX && this.invertY == machineSafety.invertY && this.swapXY == machineSafety.swapXY && this.presetWriting == machineSafety.presetWriting && this.directManual == machineSafety.directManual && this.returnHome == machineSafety.returnHome && Double.compare(this.returnLift, machineSafety.returnLift) == 0 && this.penDownVariation == machineSafety.penDownVariation && Double.compare(this.penDownStart, machineSafety.penDownStart) == 0 && Double.compare(this.penDownEnd, machineSafety.penDownEnd) == 0 && Double.compare(this.writingOriginX, machineSafety.writingOriginX) == 0 && Double.compare(this.writingOriginY, machineSafety.writingOriginY) == 0 && Intrinsics.areEqual(this.dynamics, machineSafety.dynamics) && Intrinsics.areEqual(this.mode, machineSafety.mode);
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((((((((((((((((((((Double.hashCode(this.minX) * 31) + Double.hashCode(this.maxX)) * 31) + Double.hashCode(this.minY)) * 31) + Double.hashCode(this.maxY)) * 31) + Double.hashCode(this.minZ)) * 31) + Double.hashCode(this.maxZ)) * 31) + Double.hashCode(this.penUp)) * 31) + Double.hashCode(this.penDown)) * 31) + Double.hashCode(this.travelFeed)) * 31) + Double.hashCode(this.writeFeed)) * 31) + Double.hashCode(this.zFeed)) * 31) + this.origin.hashCode()) * 31) + Boolean.hashCode(this.invertX)) * 31) + Boolean.hashCode(this.invertY)) * 31) + Boolean.hashCode(this.swapXY)) * 31) + Boolean.hashCode(this.presetWriting)) * 31) + Boolean.hashCode(this.directManual)) * 31) + Boolean.hashCode(this.returnHome)) * 31) + Double.hashCode(this.returnLift)) * 31) + Boolean.hashCode(this.penDownVariation)) * 31) + Double.hashCode(this.penDownStart)) * 31) + Double.hashCode(this.penDownEnd)) * 31) + Double.hashCode(this.writingOriginX)) * 31) + Double.hashCode(this.writingOriginY)) * 31) + this.dynamics.hashCode()) * 31) + this.mode.hashCode();
    }

    public String toString() {
        return "MachineSafety(minX=" + this.minX + ", maxX=" + this.maxX + ", minY=" + this.minY + ", maxY=" + this.maxY + ", minZ=" + this.minZ + ", maxZ=" + this.maxZ + ", penUp=" + this.penUp + ", penDown=" + this.penDown + ", travelFeed=" + this.travelFeed + ", writeFeed=" + this.writeFeed + ", zFeed=" + this.zFeed + ", origin=" + this.origin + ", invertX=" + this.invertX + ", invertY=" + this.invertY + ", swapXY=" + this.swapXY + ", presetWriting=" + this.presetWriting + ", directManual=" + this.directManual + ", returnHome=" + this.returnHome + ", returnLift=" + this.returnLift + ", penDownVariation=" + this.penDownVariation + ", penDownStart=" + this.penDownStart + ", penDownEnd=" + this.penDownEnd + ", writingOriginX=" + this.writingOriginX + ", writingOriginY=" + this.writingOriginY + ", dynamics=" + this.dynamics + ", mode=" + this.mode + ")";
    }

    public MachineSafety(double d, double d2, double d3, double d4, double d5, double d6, double d7, double d8, double d9, double d10, double d11, String origin, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, double d12, boolean z7, double d13, double d14, double d15, double d16, StrokeDynamics dynamics, ModePreferences mode) {
        Intrinsics.checkNotNullParameter(origin, "origin");
        Intrinsics.checkNotNullParameter(dynamics, "dynamics");
        Intrinsics.checkNotNullParameter(mode, "mode");
        this.minX = d;
        this.maxX = d2;
        this.minY = d3;
        this.maxY = d4;
        this.minZ = d5;
        this.maxZ = d6;
        this.penUp = d7;
        this.penDown = d8;
        this.travelFeed = d9;
        this.writeFeed = d10;
        this.zFeed = d11;
        this.origin = origin;
        this.invertX = z;
        this.invertY = z2;
        this.swapXY = z3;
        this.presetWriting = z4;
        this.directManual = z5;
        this.returnHome = z6;
        this.returnLift = d12;
        this.penDownVariation = z7;
        this.penDownStart = d13;
        this.penDownEnd = d14;
        this.writingOriginX = d15;
        this.writingOriginY = d16;
        this.dynamics = dynamics;
        this.mode = mode;
    }

    public final double getMaxX() {
        return this.maxX;
    }

    public final double getMaxY() {
        return this.maxY;
    }

    public final double getMaxZ() {
        return this.maxZ;
    }

    public final double getMinX() {
        return this.minX;
    }

    public final double getMinY() {
        return this.minY;
    }

    public final double getMinZ() {
        return this.minZ;
    }

    public final double getPenDown() {
        return this.penDown;
    }

    public final double getPenUp() {
        return this.penUp;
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

    public /* synthetic */ MachineSafety(double d, double d2, double d3, double d4, double d5, double d6, double d7, double d8, double d9, double d10, double d11, String str, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, double d12, boolean z7, double d13, double d14, double d15, double d16, StrokeDynamics strokeDynamics, ModePreferences modePreferences, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(d, d2, d3, d4, d5, d6, d7, d8, d9, d10, d11, (i & 2048) != 0 ? "左上" : str, (i & 4096) != 0 ? false : z, (i & 8192) != 0 ? false : z2, (i & 16384) != 0 ? false : z3, (32768 & i) != 0 ? false : z4, (65536 & i) != 0 ? false : z5, (131072 & i) != 0 ? false : z6, (262144 & i) != 0 ? 0.0d : d12, (524288 & i) != 0 ? false : z7, (1048576 & i) != 0 ? 3.0d : d13, (2097152 & i) != 0 ? 4.0d : d14, (4194304 & i) != 0 ? 0.0d : d15, (8388608 & i) != 0 ? 0.0d : d16, (16777216 & i) != 0 ? new StrokeDynamics(false, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 511, null) : strokeDynamics, (i & FileWorkbenchStore.MAX_BYTES) != 0 ? new ModePreferences(false, 0, 0, 7, null) : modePreferences);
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

    public final boolean getPresetWriting() {
        return this.presetWriting;
    }

    public final boolean getDirectManual() {
        return this.directManual;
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

    public final double getWritingOriginX() {
        return this.writingOriginX;
    }

    public final double getWritingOriginY() {
        return this.writingOriginY;
    }

    public final StrokeDynamics getDynamics() {
        return this.dynamics;
    }

    public final ModePreferences getMode() {
        return this.mode;
    }

    public final CoordinateConfig getCoordinates() {
        return new CoordinateConfig(this.origin, this.invertX, this.invertY, this.swapXY);
    }

    public final MachineSafety validate() {
        List listListOf = CollectionsKt.listOf((Object[]) new Double[]{Double.valueOf(this.minX), Double.valueOf(this.maxX), Double.valueOf(this.minY), Double.valueOf(this.maxY), Double.valueOf(this.minZ), Double.valueOf(this.maxZ), Double.valueOf(this.penUp), Double.valueOf(this.penDown), Double.valueOf(this.travelFeed), Double.valueOf(this.writeFeed), Double.valueOf(this.zFeed)});
        if (!(listListOf instanceof Collection) || !listListOf.isEmpty()) {
            Iterator it = listListOf.iterator();
            while (it.hasNext()) {
                double dDoubleValue = ((Number) it.next()).doubleValue();
                if (Math.abs(dDoubleValue) > Double.MAX_VALUE || Math.abs(dDoubleValue) > 10000.0d) {
                    throw new IllegalArgumentException("安全参数必须为有效数字".toString());
                }
            }
        }
        double d = this.minX;
        double d2 = this.maxX;
        if (d < d2) {
            double d3 = this.minY;
            double d4 = this.maxY;
            if (d3 < d4) {
                double d5 = this.minZ;
                double d6 = this.maxZ;
                if (d5 < d6) {
                    if (d2 - d > 1000.0d || d4 - d3 > 1000.0d || d6 - d5 > 100.0d) {
                        throw new IllegalArgumentException("首次联调安全范围过大".toString());
                    }
                    if (this.presetWriting && this.directManual) {
                        throw new IllegalArgumentException("Failed requirement.".toString());
                    }
                    if (this.mode.getLaser() && this.directManual) {
                        throw new IllegalArgumentException("激光模式不能使用笔头手动控制".toString());
                    }
                    if (Math.abs(this.returnLift) <= Double.MAX_VALUE) {
                        double d7 = this.returnLift;
                        if (0.0d <= d7 && d7 <= 3.0d) {
                            List listListOf2 = CollectionsKt.listOf((Object[]) new Double[]{Double.valueOf(this.writingOriginX), Double.valueOf(this.writingOriginY)});
                            if (!(listListOf2 instanceof Collection) || !listListOf2.isEmpty()) {
                                Iterator it2 = listListOf2.iterator();
                                while (it2.hasNext()) {
                                    double dDoubleValue2 = ((Number) it2.next()).doubleValue();
                                    if (Math.abs(dDoubleValue2) > Double.MAX_VALUE || Math.abs(dDoubleValue2) > 10000.0d) {
                                        throw new IllegalArgumentException("书写起点坐标无效".toString());
                                    }
                                }
                            }
                            List listListOf3 = CollectionsKt.listOf((Object[]) new Double[]{Double.valueOf(this.travelFeed), Double.valueOf(this.writeFeed), Double.valueOf(this.zFeed)});
                            if (!(listListOf3 instanceof Collection) || !listListOf3.isEmpty()) {
                                Iterator it3 = listListOf3.iterator();
                                while (it3.hasNext()) {
                                    double dDoubleValue3 = ((Number) it3.next()).doubleValue();
                                    if (1.0d > dDoubleValue3 || dDoubleValue3 > 10000.0d) {
                                        throw new IllegalArgumentException("速度需为1–10000 mm/min".toString());
                                    }
                                }
                            }
                            double dAbs = Math.abs(this.penUp - this.penDown);
                            if (0.05d > dAbs || dAbs > 10.0d) {
                                throw new IllegalArgumentException("抬落笔高度差需0.05–10mm，请核对实际Z轴笔机构".toString());
                            }
                            if (this.penDownVariation) {
                                if (this.directManual) {
                                    throw new IllegalArgumentException("单笔渐变仅用于书写".toString());
                                }
                                List listListOf4 = CollectionsKt.listOf((Object[]) new Double[]{Double.valueOf(this.penDownStart), Double.valueOf(this.penDownEnd)});
                                if (!(listListOf4 instanceof Collection) || !listListOf4.isEmpty()) {
                                    Iterator it4 = listListOf4.iterator();
                                    while (it4.hasNext()) {
                                        double dDoubleValue4 = ((Number) it4.next()).doubleValue();
                                        if (Math.abs(dDoubleValue4) <= Double.MAX_VALUE && 0.05d <= dDoubleValue4 && dDoubleValue4 <= 10.0d) {
                                            double dAbs2 = Math.abs(dDoubleValue4 - this.penUp);
                                            if (0.05d > dAbs2 || dAbs2 > 10.0d) {
                                            }
                                        }
                                        throw new IllegalArgumentException("起笔、收笔力度需为0.05–10 mm".toString());
                                    }
                                }
                            }
                            if (!CollectionsKt.listOf((Object[]) new String[]{"左上", "右上", "左下", "右下"}).contains(this.origin)) {
                                throw new IllegalArgumentException("Failed requirement.".toString());
                            }
                            this.dynamics.validate();
                            if (this.dynamics.getEnabled() && (this.penDownVariation || this.directManual)) {
                                throw new IllegalArgumentException("落笔模式无效".toString());
                            }
                            return this;
                        }
                    }
                    throw new IllegalArgumentException("回起点抬笔高度需为0–3 mm".toString());
                }
            }
        }
        throw new IllegalArgumentException("每个轴的安全最小值必须小于最大值".toString());
    }

    public final boolean contains(List<Double> machine) {
        double d;
        double dDoubleValue;
        double d2;
        double dDoubleValue2;
        double d3;
        double dDoubleValue3;
        Intrinsics.checkNotNullParameter(machine, "machine");
        if (machine.size() == 3) {
            List<Double> list = machine;
            if ((list instanceof Collection) && list.isEmpty()) {
                d = this.minX;
                double d4 = this.maxX;
                dDoubleValue = machine.get(0).doubleValue();
                if (d <= dDoubleValue) {
                    d2 = this.minY;
                    double d5 = this.maxY;
                    dDoubleValue2 = machine.get(1).doubleValue();
                    if (d2 <= dDoubleValue2) {
                        d3 = this.minZ;
                        double d6 = this.maxZ;
                        dDoubleValue3 = machine.get(2).doubleValue();
                        if (d3 > dDoubleValue3) {
                        }
                    }
                }
            } else {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    if (Math.abs(((Number) it.next()).doubleValue()) <= Double.MAX_VALUE) {
                    }
                }
                d = this.minX;
                double d7 = this.maxX;
                dDoubleValue = machine.get(0).doubleValue();
                if (d <= dDoubleValue && dDoubleValue <= d7) {
                    d2 = this.minY;
                    double d8 = this.maxY;
                    dDoubleValue2 = machine.get(1).doubleValue();
                    if (d2 <= dDoubleValue2 && dDoubleValue2 <= d8) {
                        d3 = this.minZ;
                        double d9 = this.maxZ;
                        dDoubleValue3 = machine.get(2).doubleValue();
                        if (d3 > dDoubleValue3 && dDoubleValue3 <= d9) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public final JSONObject json() {
        return new JSONObject().put("min", new JSONArray((Collection) CollectionsKt.listOf((Object[]) new Double[]{Double.valueOf(this.minX), Double.valueOf(this.minY), Double.valueOf(this.minZ)}))).put("max", new JSONArray((Collection) CollectionsKt.listOf((Object[]) new Double[]{Double.valueOf(this.maxX), Double.valueOf(this.maxY), Double.valueOf(this.maxZ)}))).put("penUp", this.penUp).put("penDown", this.penDown).put("travelFeed", this.travelFeed).put("writeFeed", this.writeFeed).put("zFeed", this.zFeed).put("origin", this.origin).put("invertX", this.invertX).put("invertY", this.invertY).put("swapXY", this.swapXY).put("presetWriting", this.presetWriting).put("directManual", this.directManual).put("returnHome", this.returnHome).put("returnLift", this.returnLift).put("writingOrigin", new JSONArray((Collection) CollectionsKt.listOf((Object[]) new Double[]{Double.valueOf(this.writingOriginX), Double.valueOf(this.writingOriginY)}))).put("penDownVariation", this.penDownVariation).put("penDownStart", this.penDownStart).put("penDownEnd", this.penDownEnd).put("strokeDynamics", this.dynamics.json()).put("laserMode", this.mode.getLaser()).put("engravingPower", this.mode.getEngravingPower()).put("boundaryPower", this.mode.getBoundaryPower());
    }
}
