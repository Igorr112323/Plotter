package com.example.xie.workbench.machine;

import com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.PDLayoutAttributeObject;
import com.tom_roush.pdfbox.pdmodel.interactive.annotation.PDAnnotationText;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.Typography;
import org.bouncycastle.jcajce.util.AnnotatedPrivateKey;

/* compiled from: GrblProtocol.kt */
@Metadata(m443d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b'\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 62\u00020\u0001:\u00016Bi\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010'\u001a\u00020\u0003HÆ\u0003J\u0011\u0010(\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u0011\u0010)\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u0011\u0010*\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\u0010\u0010-\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010\u0019J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jz\u0010/\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u00100J\u0013\u00101\u001a\u00020\f2\b\u00102\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00103\u001a\u000204HÖ\u0001J\t\u00105\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0011R\u0011\u0010\u001c\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0011R\u0013\u0010\u001e\u001a\u0004\u0018\u00010\u00038F¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u0011R\u0011\u0010 \u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b!\u0010\"R\u0013\u0010#\u001a\u0004\u0018\u00010\u00038F¢\u0006\u0006\u001a\u0004\b$\u0010\u0011R\u0011\u0010%\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b&\u0010\u0011¨\u00067"}, m444d2 = {"Lcom/example/xie/workbench/machine/GrblStatus;", "", "state", "", "machinePosition", "", "", "workPosition", "workOffset", "raw", "inputPins", "hardLimitsEnabled", "", "recoveryBlockReason", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;)V", "getState", "()Ljava/lang/String;", "getMachinePosition", "()Ljava/util/List;", "getWorkPosition", "getWorkOffset", "getRaw", "getInputPins", "getHardLimitsEnabled", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getRecoveryBlockReason", "activeLimitAxes", "getActiveLimitAxes", "inputBlockReason", "getInputBlockReason", "feedIsZeroOrAbsent", "getFeedIsZeroOrAbsent", "()Z", "idleBlockReason", "getIdleBlockReason", AnnotatedPrivateKey.LABEL, "getLabel", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;)Lcom/example/xie/workbench/machine/GrblStatus;", "equals", "other", "hashCode", "", "toString", "Companion", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class GrblStatus {
    private final Boolean hardLimitsEnabled;
    private final String inputPins;
    private final List<Double> machinePosition;
    private final String raw;
    private final String recoveryBlockReason;
    private final String state;
    private final List<Double> workOffset;
    private final List<Double> workPosition;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public static /* synthetic */ GrblStatus copy$default(GrblStatus grblStatus, String str, List list, List list2, List list3, String str2, String str3, Boolean bool, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = grblStatus.state;
        }
        if ((i & 2) != 0) {
            list = grblStatus.machinePosition;
        }
        if ((i & 4) != 0) {
            list2 = grblStatus.workPosition;
        }
        if ((i & 8) != 0) {
            list3 = grblStatus.workOffset;
        }
        if ((i & 16) != 0) {
            str2 = grblStatus.raw;
        }
        if ((i & 32) != 0) {
            str3 = grblStatus.inputPins;
        }
        if ((i & 64) != 0) {
            bool = grblStatus.hardLimitsEnabled;
        }
        if ((i & 128) != 0) {
            str4 = grblStatus.recoveryBlockReason;
        }
        Boolean bool2 = bool;
        String str5 = str4;
        String str6 = str2;
        String str7 = str3;
        return grblStatus.copy(str, list, list2, list3, str6, str7, bool2, str5);
    }

    /* renamed from: component1, reason: from getter */
    public final String getState() {
        return this.state;
    }

    public final List<Double> component2() {
        return this.machinePosition;
    }

    public final List<Double> component3() {
        return this.workPosition;
    }

    public final List<Double> component4() {
        return this.workOffset;
    }

    /* renamed from: component5, reason: from getter */
    public final String getRaw() {
        return this.raw;
    }

    /* renamed from: component6, reason: from getter */
    public final String getInputPins() {
        return this.inputPins;
    }

    /* renamed from: component7, reason: from getter */
    public final Boolean getHardLimitsEnabled() {
        return this.hardLimitsEnabled;
    }

    /* renamed from: component8, reason: from getter */
    public final String getRecoveryBlockReason() {
        return this.recoveryBlockReason;
    }

    public final GrblStatus copy(String state, List<Double> machinePosition, List<Double> workPosition, List<Double> workOffset, String raw, String inputPins, Boolean hardLimitsEnabled, String recoveryBlockReason) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(raw, "raw");
        Intrinsics.checkNotNullParameter(inputPins, "inputPins");
        return new GrblStatus(state, machinePosition, workPosition, workOffset, raw, inputPins, hardLimitsEnabled, recoveryBlockReason);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GrblStatus)) {
            return false;
        }
        GrblStatus grblStatus = (GrblStatus) other;
        return Intrinsics.areEqual(this.state, grblStatus.state) && Intrinsics.areEqual(this.machinePosition, grblStatus.machinePosition) && Intrinsics.areEqual(this.workPosition, grblStatus.workPosition) && Intrinsics.areEqual(this.workOffset, grblStatus.workOffset) && Intrinsics.areEqual(this.raw, grblStatus.raw) && Intrinsics.areEqual(this.inputPins, grblStatus.inputPins) && Intrinsics.areEqual(this.hardLimitsEnabled, grblStatus.hardLimitsEnabled) && Intrinsics.areEqual(this.recoveryBlockReason, grblStatus.recoveryBlockReason);
    }

    public int hashCode() {
        int hashCode = this.state.hashCode() * 31;
        List<Double> list = this.machinePosition;
        int hashCode2 = (hashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<Double> list2 = this.workPosition;
        int hashCode3 = (hashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<Double> list3 = this.workOffset;
        int hashCode4 = (((((hashCode3 + (list3 == null ? 0 : list3.hashCode())) * 31) + this.raw.hashCode()) * 31) + this.inputPins.hashCode()) * 31;
        Boolean bool = this.hardLimitsEnabled;
        int hashCode5 = (hashCode4 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str = this.recoveryBlockReason;
        return hashCode5 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "GrblStatus(state=" + this.state + ", machinePosition=" + this.machinePosition + ", workPosition=" + this.workPosition + ", workOffset=" + this.workOffset + ", raw=" + this.raw + ", inputPins=" + this.inputPins + ", hardLimitsEnabled=" + this.hardLimitsEnabled + ", recoveryBlockReason=" + this.recoveryBlockReason + ")";
    }

    public GrblStatus(String state, List<Double> list, List<Double> list2, List<Double> list3, String raw, String inputPins, Boolean bool, String str) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(raw, "raw");
        Intrinsics.checkNotNullParameter(inputPins, "inputPins");
        this.state = state;
        this.machinePosition = list;
        this.workPosition = list2;
        this.workOffset = list3;
        this.raw = raw;
        this.inputPins = inputPins;
        this.hardLimitsEnabled = bool;
        this.recoveryBlockReason = str;
    }

    public final List<Double> getMachinePosition() {
        return this.machinePosition;
    }

    public final String getState() {
        return this.state;
    }

    public final String getRaw() {
        return this.raw;
    }

    public final List<Double> getWorkOffset() {
        return this.workOffset;
    }

    public final List<Double> getWorkPosition() {
        return this.workPosition;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public /* synthetic */ GrblStatus(java.lang.String r12, java.util.List r13, java.util.List r14, java.util.List r15, java.lang.String r16, java.lang.String r17, java.lang.Boolean r18, java.lang.String r19, int r20, kotlin.jvm.internal.DefaultConstructorMarker r21) {
        /*
            r11 = this;
            r0 = r20
            r1 = r0 & 32
            if (r1 == 0) goto La
            java.lang.String r1 = ""
            r8 = r1
            goto Lc
        La:
            r8 = r17
        Lc:
            r1 = r0 & 64
            r2 = 0
            if (r1 == 0) goto L13
            r9 = r2
            goto L15
        L13:
            r9 = r18
        L15:
            r0 = r0 & 128(0x80, float:1.8E-43)
            if (r0 == 0) goto L22
            r10 = r2
            r3 = r12
            r4 = r13
            r5 = r14
            r6 = r15
            r7 = r16
            r2 = r11
            goto L2b
        L22:
            r10 = r19
            r2 = r11
            r3 = r12
            r4 = r13
            r5 = r14
            r6 = r15
            r7 = r16
        L2b:
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.GrblStatus.<init>(java.lang.String, java.util.List, java.util.List, java.util.List, java.lang.String, java.lang.String, java.lang.Boolean, java.lang.String, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }

    public final Boolean getHardLimitsEnabled() {
        return this.hardLimitsEnabled;
    }

    public final String getInputPins() {
        return this.inputPins;
    }

    public final String getRecoveryBlockReason() {
        return this.recoveryBlockReason;
    }

    public final String getActiveLimitAxes() {
        StringBuilder sb = new StringBuilder();
        int length = r0.length();
        for (int i = 0; i < length; i++) {
            char charAt = r0.charAt(i);
            if (StringsKt.contains$default((CharSequence) this.inputPins, charAt, false, 2, (Object) null)) {
                sb.append(charAt);
            }
        }
        return sb.toString();
    }

    public final String getInputBlockReason() {
        String str = this.recoveryBlockReason;
        if (str != null) {
            return str;
        }
        if (StringsKt.contains$default((CharSequence) this.inputPins, 'D', false, 2, (Object) null)) {
            return "安全门信号触发，请检查安全门";
        }
        if (StringsKt.contains$default((CharSequence) this.inputPins, 'R', false, 2, (Object) null)) {
            return "复位/急停信号触发，请检查急停开关";
        }
        if (StringsKt.contains$default((CharSequence) this.inputPins, 'H', false, 2, (Object) null)) {
            return "外部暂停信号触发，请检查暂停开关";
        }
        if (getActiveLimitAxes().length() <= 0 || Intrinsics.areEqual((Object) this.hardLimitsEnabled, (Object) false)) {
            return null;
        }
        return CollectionsKt.joinToString$default(StringsKt.toList(getActiveLimitAxes()), "、", null, null, 0, null, null, 62, null) + " 限位信号触发，请检查限位开关和接线";
    }

    public final boolean getFeedIsZeroOrAbsent() {
        Object obj;
        Iterator it = StringsKt.split$default((CharSequence) StringsKt.removeSuffix(this.raw, (CharSequence) ">"), new char[]{'|'}, false, 0, 6, (Object) null).iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            String str = (String) obj;
            if (StringsKt.startsWith$default(str, "FS:", false, 2, (Object) null) || StringsKt.startsWith$default(str, "F:", false, 2, (Object) null)) {
                break;
            }
        }
        String str2 = (String) obj;
        return str2 == null || Intrinsics.areEqual(StringsKt.toDoubleOrNull(StringsKt.substringBefore$default(StringsKt.substringAfter$default(str2, ':', (String) null, 2, (Object) null), ',', (String) null, 2, (Object) null)), 0.0d);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final String getIdleBlockReason() {
        if (Intrinsics.areEqual(this.state, "Sleep")) {
            return "设备已休眠，请重新上电并设置起点";
        }
        String inputBlockReason = getInputBlockReason();
        if (inputBlockReason != null) {
            return inputBlockReason;
        }
        String str = this.state;
        switch (str.hashCode()) {
            case -2127842219:
                if (str.equals("Hold:0")) {
                    return "设备已暂停，请先结束当前任务";
                }
                break;
            case -2127842218:
                if (str.equals("Hold:1")) {
                    return "设备已暂停，请先结束当前任务";
                }
                break;
            case 2136014:
                if (str.equals("Door")) {
                    return "安全门未就绪，请检查安全门";
                }
                break;
            case 2255071:
                if (str.equals("Hold")) {
                    return "设备已暂停，请先结束当前任务";
                }
                break;
            case 2274292:
                if (str.equals("Idle")) {
                    return null;
                }
                break;
            case 63343153:
                if (str.equals("Alarm")) {
                    return "设备报警，需排除故障并解除报警后再书写";
                }
                break;
            case 2052711300:
                if (str.equals("Door:0")) {
                    return "安全门未就绪，请检查安全门";
                }
                break;
            case 2052711301:
                if (str.equals("Door:1")) {
                    return "安全门未就绪，请检查安全门";
                }
                break;
            case 2052711302:
                if (str.equals("Door:2")) {
                    return "安全门未就绪，请检查安全门";
                }
                break;
            case 2052711303:
                if (str.equals("Door:3")) {
                    return "安全门未就绪，请检查安全门";
                }
                break;
        }
        return "设备尚未就绪：" + getLabel() + "（" + this.state + "）";
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    public final String getLabel() {
        String substringBefore$default = StringsKt.substringBefore$default(this.state, ':', (String) null, 2, (Object) null);
        switch (substringBefore$default.hashCode()) {
            case 74658:
                if (substringBefore$default.equals("Jog")) {
                    return "点动中";
                }
                break;
            case 82539:
                if (substringBefore$default.equals("Run")) {
                    return "运行中";
                }
                break;
            case 2136014:
                if (substringBefore$default.equals("Door")) {
                    return "安全门";
                }
                break;
            case 2255071:
                if (substringBefore$default.equals("Hold")) {
                    return "保持/暂停";
                }
                break;
            case 2255103:
                if (substringBefore$default.equals("Home")) {
                    return "归位中";
                }
                break;
            case 2274292:
                if (substringBefore$default.equals("Idle")) {
                    return "空闲";
                }
                break;
            case 63343153:
                if (substringBefore$default.equals("Alarm")) {
                    return "报警";
                }
                break;
            case 65074408:
                if (substringBefore$default.equals(PDAnnotationText.NAME_CHECK)) {
                    return "校验模式";
                }
                break;
            case 79969975:
                if (substringBefore$default.equals("Sleep")) {
                    return "休眠";
                }
                break;
        }
        return this.state;
    }

    /* compiled from: GrblProtocol.kt */
    @Metadata(m443d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0002\u0010\r¨\u0006\u000e"}, m444d2 = {"Lcom/example/xie/workbench/machine/GrblStatus$Companion;", "", "<init>", "()V", "parse", "Lcom/example/xie/workbench/machine/GrblStatus;", "line", "", "coordinateScale", "", "assumeMachineIsWork", "", "hardLimitsEnabled", "(Ljava/lang/String;DZLjava/lang/Boolean;)Lcom/example/xie/workbench/machine/GrblStatus;", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public static /* synthetic */ GrblStatus parse$default(Companion companion, String str, double d, boolean z, Boolean bool, int i, Object obj) {
            if ((i & 2) != 0) {
                d = 1.0d;
            }
            double d2 = d;
            if ((i & 4) != 0) {
                z = false;
            }
            boolean z2 = z;
            if ((i & 8) != 0) {
                bool = null;
            }
            return companion.parse(str, d2, z2, bool);
        }

        public final GrblStatus parse(String line, double coordinateScale, boolean assumeMachineIsWork, Boolean hardLimitsEnabled) {
            double d;
            String str;
            Intrinsics.checkNotNullParameter(line, "line");
            String str2 = null;
            if (Math.abs(coordinateScale) <= Double.MAX_VALUE) {
                double d2 = 0.0d;
                if (coordinateScale > 0.0d) {
                    String str3 = line;
                    if (StringsKt.startsWith$default((CharSequence) str3, Typography.less, false, 2, (Object) null) && StringsKt.endsWith$default((CharSequence) str3, Typography.greater, false, 2, (Object) null) && line.length() <= 1024) {
                        String substring = line.substring(1, StringsKt.getLastIndex(str3));
                        Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
                        List split$default = StringsKt.split$default((CharSequence) substring, new char[]{'|'}, false, 0, 6, (Object) null);
                        String str4 = (String) CollectionsKt.first(split$default);
                        if (!new Regex("(?:Idle|Run|Hold|Jog|Alarm|Door|Home|Check|Sleep)(?::[0-9]+)?").matches(str4)) {
                            return null;
                        }
                        List list = split$default;
                        List drop = CollectionsKt.drop(list, 1);
                        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(drop, 10)), 16));
                        Iterator it = drop.iterator();
                        while (true) {
                            d = d2;
                            if (!it.hasNext()) {
                                break;
                            }
                            String str5 = (String) it.next();
                            Pair m451to = TuplesKt.m451to(StringsKt.substringBefore$default(str5, ':', (String) null, 2, (Object) null), StringsKt.substringAfter(str5, ':', ""));
                            linkedHashMap.put(m451to.getFirst(), m451to.getSecond());
                            d2 = d;
                        }
                        List drop2 = CollectionsKt.drop(list, 1);
                        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(drop2, 10));
                        Iterator it2 = drop2.iterator();
                        while (it2.hasNext()) {
                            arrayList.add(StringsKt.substringBefore$default((String) it2.next(), ':', (String) null, 2, (Object) null));
                        }
                        if (CollectionsKt.distinct(arrayList).size() != split$default.size() - 1) {
                            return null;
                        }
                        String str6 = (String) linkedHashMap.get("Pn");
                        String str7 = str6 != null ? str6 : "";
                        if (!new Regex("[A-Z]*").matches(str7)) {
                            return null;
                        }
                        List<Double> parse$coordinates = parse$coordinates(linkedHashMap, coordinateScale, "MPos");
                        ArrayList parse$coordinates2 = parse$coordinates(linkedHashMap, coordinateScale, "WPos");
                        ArrayList parse$coordinates3 = parse$coordinates(linkedHashMap, coordinateScale, "WCO");
                        if ((linkedHashMap.containsKey("MPos") && parse$coordinates == null) || ((linkedHashMap.containsKey("WPos") && parse$coordinates2 == null) || (linkedHashMap.containsKey("WCO") && parse$coordinates3 == null))) {
                            return null;
                        }
                        if (parse$coordinates3 == null) {
                            if (assumeMachineIsWork && parse$coordinates != null && parse$coordinates2 == null) {
                                int size = parse$coordinates.size();
                                ArrayList arrayList2 = new ArrayList(size);
                                for (int i = 0; i < size; i++) {
                                    arrayList2.add(Double.valueOf(d));
                                }
                                parse$coordinates3 = arrayList2;
                            } else {
                                parse$coordinates3 = null;
                            }
                        }
                        if (parse$coordinates2 == null) {
                            if (parse$coordinates == null || parse$coordinates3 == null || parse$coordinates.size() != parse$coordinates3.size()) {
                                parse$coordinates2 = (!assumeMachineIsWork || parse$coordinates == null) ? null : parse$coordinates;
                            } else {
                                List<Double> list2 = parse$coordinates;
                                List<Double> list3 = parse$coordinates3;
                                Iterator<T> it3 = list2.iterator();
                                Iterator<T> it4 = list3.iterator();
                                ArrayList arrayList3 = new ArrayList(Math.min(CollectionsKt.collectionSizeOrDefault(list2, 10), CollectionsKt.collectionSizeOrDefault(list3, 10)));
                                while (it3.hasNext() && it4.hasNext()) {
                                    arrayList3.add(Double.valueOf(((Number) it3.next()).doubleValue() - ((Number) it4.next()).doubleValue()));
                                }
                                parse$coordinates2 = arrayList3;
                            }
                        }
                        if (((String) linkedHashMap.get("StopLock")) == null || !(!Intrinsics.areEqual(r1, PDLayoutAttributeObject.GLYPH_ORIENTATION_VERTICAL_ZERO_DEGREES))) {
                            if (((String) linkedHashMap.get("RXFault")) == null || !(!Intrinsics.areEqual(r1, PDLayoutAttributeObject.GLYPH_ORIENTATION_VERTICAL_ZERO_DEGREES))) {
                                if ((((String) linkedHashMap.get("SleepWake")) != null && (!Intrinsics.areEqual(r1, PDLayoutAttributeObject.GLYPH_ORIENTATION_VERTICAL_ZERO_DEGREES))) || ((str = (String) linkedHashMap.get("PositionTrusted")) != null && (!Intrinsics.areEqual(str, "1")))) {
                                    str2 = "设备位置未确认，请重新设置起点";
                                }
                            } else {
                                str2 = "设备通信故障锁定，请重新上电并设置起点";
                            }
                        } else {
                            str2 = "设备急停锁定，请重新上电并设置起点";
                        }
                        return new GrblStatus(str4, parse$coordinates, parse$coordinates2, parse$coordinates3, line, str7, hardLimitsEnabled, str2);
                    }
                }
            }
            return null;
        }

        private static final List<Double> parse$coordinates(Map<String, String> map, double d, String str) {
            String str2 = map.get(str);
            if (str2 == null) {
                return null;
            }
            List split$default = StringsKt.split$default((CharSequence) str2, new char[]{','}, false, 0, 6, (Object) null);
            if (split$default.size() >= 3 && split$default.size() <= 6) {
                List list = split$default;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    Double doubleOrNull = StringsKt.toDoubleOrNull((String) it.next());
                    if (doubleOrNull == null) {
                        return null;
                    }
                    arrayList.add(Double.valueOf(doubleOrNull.doubleValue()));
                }
                ArrayList arrayList2 = arrayList;
                ArrayList arrayList3 = arrayList2;
                if (!(arrayList3 instanceof Collection) || !arrayList3.isEmpty()) {
                    Iterator it2 = arrayList3.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        if (Math.abs(((Number) it2.next()).doubleValue()) > Double.MAX_VALUE) {
                            arrayList2 = null;
                            break;
                        }
                    }
                }
                if (arrayList2 != null) {
                    ArrayList arrayList4 = arrayList2;
                    ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList4, 10));
                    Iterator it3 = arrayList4.iterator();
                    while (it3.hasNext()) {
                        arrayList5.add(Double.valueOf(((Number) it3.next()).doubleValue() * d));
                    }
                    return arrayList5;
                }
            }
            return null;
        }
    }
}
