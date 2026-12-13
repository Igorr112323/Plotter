package com.example.xie.workbench.machine;

import com.example.xie.workbench.machine.MotionPlan;
import com.example.xie.workbench.machine.MotionRequest;
import com.example.xie.workbench.machine.StrokeDynamics;
import com.example.xie.workbench.writing.NotePenColor;
import com.example.xie.workbench.writing.PenPoint;
import com.example.xie.workbench.writing.PenStroke;
import com.tom_roush.pdfbox.contentstream.operator.OperatorName;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.bouncycastle.i18n.MessageBundle;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: MotionPlan.kt */
@Metadata(m443d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u0000 =2\u00020\u0001:\u0001=B½\u0001\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\f\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u0003\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\f\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0019\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u001b\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u0013¢\u0006\u0004\b\u001d\u0010\u001eJ\u000e\u0010:\u001a\n <*\u0004\u0018\u00010;0;R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010 R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010 R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010 R\u0011\u0010\u000f\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010 R\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010 R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010,R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010 R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\f¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u001a\u001a\u00020\u001b¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0011\u0010\u001c\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b2\u0010,R\u0011\u00103\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b3\u0010,R\u0011\u00104\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b4\u0010,R\u0011\u00105\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b5\u0010,R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\f¢\u0006\b\n\u0000\u001a\u0004\b6\u0010/R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\f¢\u0006\b\n\u0000\u001a\u0004\b7\u0010/R\u0011\u00108\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b9\u0010 ¨\u0006>"}, m444d2 = {"Lcom/example/xie/workbench/machine/MotionPlan;", "", "id", "", MessageBundle.TITLE_ENTRY, "source", "frame", "Lcom/example/xie/workbench/machine/MachineFrame;", "safety", "Lcom/example/xie/workbench/machine/MachineSafety;", "connectionKey", "lines", "", "finalWork", "", "estimatedSeconds", "pathHash", "sourceTextSha256", "isTrialWrite", "", "manualReference", "recoveryFor", "colorStops", "Lcom/example/xie/workbench/machine/PenColorStop;", "localControlKind", "Lcom/example/xie/workbench/machine/MotionRequest$Kind;", "svipFeatures", "", "returnedAfterCompletion", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/xie/workbench/machine/MachineFrame;Lcom/example/xie/workbench/machine/MachineSafety;Ljava/lang/String;Ljava/util/List;Ljava/util/List;DLjava/lang/String;Ljava/lang/String;ZLcom/example/xie/workbench/machine/MachineFrame;Ljava/lang/String;Ljava/util/List;Lcom/example/xie/workbench/machine/MotionRequest$Kind;IZ)V", "getId", "()Ljava/lang/String;", "getTitle", "getSource", "getFrame", "()Lcom/example/xie/workbench/machine/MachineFrame;", "getSafety", "()Lcom/example/xie/workbench/machine/MachineSafety;", "getConnectionKey", "getEstimatedSeconds", "()D", "getPathHash", "getSourceTextSha256", "()Z", "getRecoveryFor", "getColorStops", "()Ljava/util/List;", "getSvipFeatures", "()I", "getReturnedAfterCompletion", "isLocalControl", "isPageWrite", "isDirectControl", "getLines", "getFinalWork", "hash", "getHash", "json", "Lorg/json/JSONObject;", "kotlin.jvm.PlatformType", "Companion", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class MotionPlan {
    private final List<PenColorStop> colorStops;
    private final String connectionKey;
    private final double estimatedSeconds;
    private final List<Double> finalWork;
    private final MachineFrame frame;
    private final String hash;
    private final String id;
    private final boolean isTrialWrite;
    private final List<String> lines;
    private final MotionRequest.Kind localControlKind;
    private final MachineFrame manualReference;
    private final String pathHash;
    private final String recoveryFor;
    private final boolean returnedAfterCompletion;
    private final MachineSafety safety;
    private final String source;
    private final String sourceTextSha256;
    private final int svipFeatures;
    private final String title;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    private MotionPlan(String str, String str2, String str3, MachineFrame machineFrame, MachineSafety machineSafety, String str4, List<String> list, List<Double> list2, double d, String str5, String str6, boolean z, MachineFrame machineFrame2, String str7, List<PenColorStop> list3, MotionRequest.Kind kind, int i, boolean z2) {
        this.id = str;
        this.title = str2;
        this.source = str3;
        this.frame = machineFrame;
        this.safety = machineSafety;
        this.connectionKey = str4;
        this.estimatedSeconds = d;
        this.pathHash = str5;
        this.sourceTextSha256 = str6;
        this.isTrialWrite = z;
        this.manualReference = machineFrame2;
        this.recoveryFor = str7;
        this.colorStops = list3;
        this.localControlKind = kind;
        this.svipFeatures = i;
        this.returnedAfterCompletion = z2;
        List<String> unmodifiableList = Collections.unmodifiableList(new ArrayList(list));
        Intrinsics.checkNotNullExpressionValue(unmodifiableList, "unmodifiableList(...)");
        this.lines = unmodifiableList;
        List<Double> unmodifiableList2 = Collections.unmodifiableList(new ArrayList(list2));
        Intrinsics.checkNotNullExpressionValue(unmodifiableList2, "unmodifiableList(...)");
        this.finalWork = unmodifiableList2;
        this.hash = WritePermitVerifier.INSTANCE.programHash(list);
    }

    public final MachineFrame getFrame() {
        return this.frame;
    }

    public final String getId() {
        return this.id;
    }

    public final MachineSafety getSafety() {
        return this.safety;
    }

    public final String getSource() {
        return this.source;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getConnectionKey() {
        return this.connectionKey;
    }

    public final double getEstimatedSeconds() {
        return this.estimatedSeconds;
    }

    public final String getPathHash() {
        return this.pathHash;
    }

    public final String getRecoveryFor() {
        return this.recoveryFor;
    }

    public final String getSourceTextSha256() {
        return this.sourceTextSha256;
    }

    /* renamed from: isTrialWrite, reason: from getter */
    public final boolean getIsTrialWrite() {
        return this.isTrialWrite;
    }

    /* synthetic */ MotionPlan(String str, String str2, String str3, MachineFrame machineFrame, MachineSafety machineSafety, String str4, List list, List list2, double d, String str5, String str6, boolean z, MachineFrame machineFrame2, String str7, List list3, MotionRequest.Kind kind, int i, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, machineFrame, machineSafety, str4, list, list2, d, str5, str6, z, (i2 & 4096) != 0 ? null : machineFrame2, (i2 & 8192) != 0 ? null : str7, (i2 & 16384) != 0 ? CollectionsKt.emptyList() : list3, (32768 & i2) != 0 ? null : kind, (65536 & i2) != 0 ? 0 : i, (i2 & 131072) != 0 ? machineSafety.getReturnHome() : z2);
    }

    public final List<PenColorStop> getColorStops() {
        return this.colorStops;
    }

    public final boolean getReturnedAfterCompletion() {
        return this.returnedAfterCompletion;
    }

    public final int getSvipFeatures() {
        return this.svipFeatures;
    }

    public final boolean isLocalControl() {
        return CollectionsKt.contains(CollectionsKt.listOf((Object[]) new MotionRequest.Kind[]{MotionRequest.Kind.JOG, MotionRequest.Kind.PEN_UP, MotionRequest.Kind.PEN_DOWN}), this.localControlKind) && !this.isTrialWrite && StringsKt.isBlank(this.pathHash) && this.recoveryFor == null && !this.safety.getMode().getLaser();
    }

    public final boolean isPageWrite() {
        return !this.isTrialWrite && this.recoveryFor == null && !StringsKt.isBlank(this.pathHash) && SetsKt.setOf((Object[]) new String[]{"MobileNOTE", "MobileGRID", "MobileFONDANT"}).contains(this.source);
    }

    public final boolean isDirectControl() {
        return isLocalControl() && this.safety.getDirectManual();
    }

    public final List<String> getLines() {
        return this.lines;
    }

    public final List<Double> getFinalWork() {
        return this.finalWork;
    }

    public final String getHash() {
        return this.hash;
    }

    public final JSONObject json() {
        JSONObject put = new JSONObject().put("version", 1).put("id", this.id).put(MessageBundle.TITLE_ENTRY, this.title).put("source", this.source).put("connection", this.connectionKey).put("programSha256", this.hash).put("lines", new JSONArray((Collection) this.lines)).put("initialMachine", new JSONArray((Collection) this.frame.getMachine())).put("initialWork", new JSONArray((Collection) this.frame.getWork())).put("offset", new JSONArray((Collection) this.frame.getOffset())).put("finalWork", new JSONArray((Collection) this.finalWork)).put("safety", this.safety.json()).put("pathHash", this.pathHash).put("sourceTextSha256", this.sourceTextSha256).put("isTrialWrite", this.isTrialWrite);
        String str = this.recoveryFor;
        if (str != null) {
            put.put("recoveryFor", str);
        }
        if (!this.colorStops.isEmpty()) {
            List<PenColorStop> list = this.colorStops;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (PenColorStop penColorStop : list) {
                arrayList.add(new JSONObject().put("line", penColorStop.getLine()).put("color", penColorStop.getColor().name()).put("work", new JSONArray((Collection) penColorStop.getWork())));
            }
            put.put("colorStops", new JSONArray((Collection) arrayList));
        }
        MachineFrame machineFrame = this.manualReference;
        if (machineFrame != null) {
            put.put("controlMode", "LOCAL_MANUAL_WINDOW");
            put.put("manualReferenceMachine", new JSONArray((Collection) machineFrame.getMachine()));
            put.put("manualReferenceWork", new JSONArray((Collection) machineFrame.getWork()));
        }
        return put;
    }

    /* compiled from: MotionPlan.kt */
    @Metadata(m443d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0000¢\u0006\u0002\b\tJ-\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0000¢\u0006\u0002\b\u0011J&\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u0010J\u000e\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0017¨\u0006\u0018"}, m444d2 = {"Lcom/example/xie/workbench/machine/MotionPlan$Companion;", "", "<init>", "()V", "stopRecovery", "Lcom/example/xie/workbench/machine/MotionPlan;", "parent", "frame", "Lcom/example/xie/workbench/machine/MachineFrame;", "stopRecovery$app", "buildManual", "request", "Lcom/example/xie/workbench/machine/MotionRequest;", "session", "Lcom/example/xie/workbench/machine/ManualMotionSession;", "connection", "", "buildManual$app", "build", "safety", "Lcom/example/xie/workbench/machine/MachineSafety;", "format", OperatorName.CURVE_TO_REPLICATE_INITIAL_POINT, "", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    public static final class Companion {

        /* compiled from: MotionPlan.kt */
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
                try {
                    iArr[MotionRequest.Kind.SMALL_PATH.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[MotionRequest.Kind.RETURN_ORIGIN.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[MotionRequest.Kind.WRITING.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[MotionRequest.Kind.TRIAL_WRITING.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                try {
                    iArr[MotionRequest.Kind.BOUNDARY.ordinal()] = 8;
                } catch (NoSuchFieldError unused8) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r5v1, types: [T, java.util.List] */
        public final MotionPlan stopRecovery$app(MotionPlan parent, MachineFrame frame) {
            double d;
            Intrinsics.checkNotNullParameter(parent, "parent");
            Intrinsics.checkNotNullParameter(frame, "frame");
            if (parent.getSafety().getMode().getLaser()) {
                throw new IllegalArgumentException("激光停止后需重新确认位置".toString());
            }
            if (StringsKt.isBlank(parent.getPathHash()) || parent.getRecoveryFor() != null || parent.getSafety().getDirectManual()) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            List<Pair> zip = CollectionsKt.zip(frame.getOffset(), parent.getFrame().getOffset());
            if (!(zip instanceof Collection) || !zip.isEmpty()) {
                for (Pair pair : zip) {
                    if (Math.abs(((Number) pair.getFirst()).doubleValue() - ((Number) pair.getSecond()).doubleValue()) > 0.01d) {
                        throw new IllegalArgumentException("停止后工作坐标偏移改变，不能回起点".toString());
                    }
                }
            }
            if (!parent.getSafety().contains(frame.getMachine())) {
                throw new IllegalArgumentException("停止位置超出任务范围".toString());
            }
            List mutableListOf = CollectionsKt.mutableListOf("G90");
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = frame.getWork();
            Ref.DoubleRef doubleRef = new Ref.DoubleRef();
            stopRecovery$move(parent, frame, objectRef, mutableListOf, doubleRef, CollectionsKt.listOf((Object[]) new Double[]{((List) objectRef.element).get(0), ((List) objectRef.element).get(1), Double.valueOf(parent.getSafety().getPenUp())}), parent.getSafety().getZFeed(), true);
            if (parent.getSafety().getReturnHome()) {
                double returnLift = parent.getSafety().getReturnLift();
                double penUp = parent.getSafety().getPenUp() + (parent.getSafety().getPenUp() < parent.getSafety().getPenDown() ? -returnLift : returnLift);
                double zFeed = parent.getSafety().getZFeed();
                if (returnLift > 0.0d) {
                    stopRecovery$move(parent, frame, objectRef, mutableListOf, doubleRef, CollectionsKt.listOf((Object[]) new Double[]{((List) objectRef.element).get(0), ((List) objectRef.element).get(1), Double.valueOf(penUp)}), zFeed, true);
                    d = zFeed;
                } else {
                    d = zFeed;
                }
                stopRecovery$move(parent, frame, objectRef, mutableListOf, doubleRef, CollectionsKt.listOf((Object[]) new Double[]{Double.valueOf(parent.getSafety().getWritingOriginX()), Double.valueOf(parent.getSafety().getWritingOriginY()), ((List) objectRef.element).get(2)}), parent.getSafety().getTravelFeed(), false);
                if (returnLift > 0.0d) {
                    stopRecovery$move(parent, frame, objectRef, mutableListOf, doubleRef, CollectionsKt.listOf((Object[]) new Double[]{((List) objectRef.element).get(0), ((List) objectRef.element).get(1), Double.valueOf(parent.getSafety().getPenUp())}), d, true);
                }
            }
            String uuid = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(uuid, "toString(...)");
            return new MotionPlan(StringsKt.replace$default(uuid, "-", "", false, 4, (Object) null), "停止后抬笔".concat(parent.getSafety().getReturnHome() ? "回起点" : ""), "MobileStop", frame, parent.getSafety(), parent.getConnectionKey(), mutableListOf, (List) objectRef.element, doubleRef.element, parent.getPathHash(), parent.getSourceTextSha256(), parent.getIsTrialWrite(), null, parent.getId(), null, null, 0, false, 249856, null);
        }

        /* JADX WARN: Type inference failed for: r15v1, types: [T, java.util.List] */
        private static final void stopRecovery$move(MotionPlan motionPlan, MachineFrame machineFrame, Ref.ObjectRef<List<Double>> objectRef, List<String> list, Ref.DoubleRef doubleRef, List<Double> list2, double d, boolean z) {
            double d2;
            boolean z2;
            String str;
            MachineSafety safety = motionPlan.getSafety();
            List<Double> list3 = list2;
            List<Double> offset = machineFrame.getOffset();
            Iterator<T> it = list3.iterator();
            Iterator<T> it2 = offset.iterator();
            ArrayList arrayList = new ArrayList(Math.min(CollectionsKt.collectionSizeOrDefault(list3, 10), CollectionsKt.collectionSizeOrDefault(offset, 10)));
            while (it.hasNext() && it2.hasNext()) {
                arrayList.add(Double.valueOf(((Number) it.next()).doubleValue() + ((Number) it2.next()).doubleValue()));
            }
            if (!safety.contains(arrayList)) {
                throw new IllegalArgumentException("停止后的抬笔/回起点超出任务范围".toString());
            }
            List<Double> list4 = objectRef.element;
            double d3 = 0.0d;
            for (Pair pair : CollectionsKt.zip(list3, list4)) {
                double doubleValue = ((Number) pair.component1()).doubleValue() - ((Number) pair.component2()).doubleValue();
                d3 += doubleValue * doubleValue;
            }
            double sqrt = Math.sqrt(d3);
            int coerceAtLeast = RangesKt.coerceAtLeast((int) Math.ceil(sqrt / Math.min(50.0d, d / 30.0d)), 1);
            if (coerceAtLeast > 5000) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            if (1 <= coerceAtLeast) {
                int i = 1;
                while (true) {
                    Iterator<T> it3 = list4.iterator();
                    Iterator<T> it4 = list3.iterator();
                    List<Double> list5 = list4;
                    ArrayList arrayList2 = new ArrayList(Math.min(CollectionsKt.collectionSizeOrDefault(list4, 10), CollectionsKt.collectionSizeOrDefault(list3, 10)));
                    while (it3.hasNext() && it4.hasNext()) {
                        Object next = it3.next();
                        double doubleValue2 = ((Number) it4.next()).doubleValue();
                        double doubleValue3 = ((Number) next).doubleValue();
                        arrayList2.add(Double.valueOf(Double.parseDouble(MotionPlan.INSTANCE.format(doubleValue3 + (((doubleValue2 - doubleValue3) * i) / coerceAtLeast)))));
                        list3 = list3;
                        sqrt = sqrt;
                    }
                    List<Double> list6 = list3;
                    d2 = sqrt;
                    objectRef.element = arrayList2;
                    MachineSafety safety2 = motionPlan.getSafety();
                    List<Double> list7 = objectRef.element;
                    List<Double> offset2 = machineFrame.getOffset();
                    Iterator<T> it5 = list7.iterator();
                    Iterator<T> it6 = offset2.iterator();
                    ArrayList arrayList3 = new ArrayList(Math.min(CollectionsKt.collectionSizeOrDefault(list7, 10), CollectionsKt.collectionSizeOrDefault(offset2, 10)));
                    while (it5.hasNext() && it6.hasNext()) {
                        arrayList3.add(Double.valueOf(((Number) it5.next()).doubleValue() + ((Number) it6.next()).doubleValue()));
                    }
                    if (!safety2.contains(arrayList3)) {
                        throw new IllegalArgumentException("Failed requirement.".toString());
                    }
                    Companion companion = MotionPlan.INSTANCE;
                    List<Double> list8 = objectRef.element;
                    if (z) {
                        str = "G1 Z" + companion.format(list8.get(2).doubleValue()) + " F" + MotionPlan.INSTANCE.format(d);
                        z2 = true;
                    } else {
                        z2 = true;
                        str = "G1 X" + companion.format(list8.get(0).doubleValue()) + " Y" + MotionPlan.INSTANCE.format(objectRef.element.get(1).doubleValue()) + " F" + MotionPlan.INSTANCE.format(d);
                    }
                    list.add(str);
                    if (i == coerceAtLeast) {
                        break;
                    }
                    i++;
                    list3 = list6;
                    list4 = list5;
                    sqrt = d2;
                }
            } else {
                d2 = sqrt;
            }
            doubleRef.element += (d2 / d) * 60.0d;
        }

        public final MotionPlan buildManual$app(MotionRequest request, MachineFrame frame, ManualMotionSession session, String connection) {
            Intrinsics.checkNotNullParameter(request, "request");
            Intrinsics.checkNotNullParameter(frame, "frame");
            Intrinsics.checkNotNullParameter(session, "session");
            Intrinsics.checkNotNullParameter(connection, "connection");
            if (!CollectionsKt.listOf((Object[]) new MotionRequest.Kind[]{MotionRequest.Kind.JOG, MotionRequest.Kind.PEN_UP, MotionRequest.Kind.PEN_DOWN}).contains(request.getKind()) || request.getTrial() != null) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            MotionPlan build = build(request, frame, session.getLimits(), connection);
            return new MotionPlan(build.getId(), build.getTitle(), build.getSource(), build.getFrame(), build.getSafety(), build.getConnectionKey(), build.getLines(), build.getFinalWork(), build.getEstimatedSeconds(), build.getPathHash(), build.getSourceTextSha256(), build.getIsTrialWrite(), session.getReference(), null, null, request.getKind(), 0, false, 221184, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:218:0x0b8c  */
        /* JADX WARN: Removed duplicated region for block: B:228:0x0bb5  */
        /* JADX WARN: Removed duplicated region for block: B:231:0x0bf4  */
        /* JADX WARN: Removed duplicated region for block: B:233:0x0bf9  */
        /* JADX WARN: Removed duplicated region for block: B:235:0x0c01  */
        /* JADX WARN: Removed duplicated region for block: B:238:0x0c82  */
        /* JADX WARN: Removed duplicated region for block: B:241:0x0cb8  */
        /* JADX WARN: Removed duplicated region for block: B:244:0x0cc7  */
        /* JADX WARN: Removed duplicated region for block: B:250:0x0cbb  */
        /* JADX WARN: Removed duplicated region for block: B:251:0x0c84  */
        /* JADX WARN: Removed duplicated region for block: B:252:0x0c03  */
        /* JADX WARN: Removed duplicated region for block: B:253:0x0bfe  */
        /* JADX WARN: Removed duplicated region for block: B:254:0x0bf6  */
        /* JADX WARN: Removed duplicated region for block: B:255:0x0bef  */
        /* JADX WARN: Type inference failed for: r14v2, types: [T, java.util.List] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final com.example.xie.workbench.machine.MotionPlan build(com.example.xie.workbench.machine.MotionRequest r37, final com.example.xie.workbench.machine.MachineFrame r38, com.example.xie.workbench.machine.MachineSafety r39, java.lang.String r40) {
            /*
                Method dump skipped, instructions count: 3384
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.MotionPlan.Companion.build(com.example.xie.workbench.machine.MotionRequest, com.example.xie.workbench.machine.MachineFrame, com.example.xie.workbench.machine.MachineSafety, java.lang.String):com.example.xie.workbench.machine.MotionPlan");
        }

        static /* synthetic */ void build$move$26$default(MachineSafety machineSafety, Ref.ObjectRef objectRef, MachineFrame machineFrame, boolean z, List list, int i, Ref.DoubleRef doubleRef, Double d, Double d2, Double d3, double d4, boolean z2, int i2, Object obj) {
            if ((i2 & 128) != 0) {
                d = null;
            }
            if ((i2 & 256) != 0) {
                d2 = null;
            }
            if ((i2 & 512) != 0) {
                d3 = null;
            }
            if ((i2 & 2048) != 0) {
                z2 = false;
            }
            build$move$26(machineSafety, objectRef, machineFrame, z, list, i, doubleRef, d, d2, d3, d4, z2);
        }

        /* JADX WARN: Type inference failed for: r7v11, types: [T, java.util.List] */
        /* JADX WARN: Type inference failed for: r7v15 */
        /* JADX WARN: Type inference failed for: r7v16 */
        private static final void build$move$26(MachineSafety machineSafety, Ref.ObjectRef<List<Double>> objectRef, MachineFrame machineFrame, boolean z, List<String> list, int i, Ref.DoubleRef doubleRef, Double d, Double d2, Double d3, double d4, boolean z2) {
            List list2;
            int coerceAtLeast;
            List list3;
            List list4;
            Iterable iterable;
            if (machineSafety.getMode().getLaser() && d3 != null) {
                throw new IllegalArgumentException("激光任务不能移动Z轴".toString());
            }
            Double[] dArr = new Double[3];
            dArr[0] = Double.valueOf(build$move$26$rounded(d != null ? d.doubleValue() : objectRef.element.get(0).doubleValue()));
            dArr[1] = Double.valueOf(build$move$26$rounded(d2 != null ? d2.doubleValue() : objectRef.element.get(1).doubleValue()));
            dArr[2] = Double.valueOf(build$move$26$rounded(d3 != null ? d3.doubleValue() : objectRef.element.get(2).doubleValue()));
            List listOf = CollectionsKt.listOf((Object[]) dArr);
            List list5 = listOf;
            List<Double> offset = machineFrame.getOffset();
            Iterator it = list5.iterator();
            Iterator<T> it2 = offset.iterator();
            int i2 = 10;
            ArrayList arrayList = new ArrayList(Math.min(CollectionsKt.collectionSizeOrDefault(list5, 10), CollectionsKt.collectionSizeOrDefault(offset, 10)));
            while (it.hasNext() && it2.hasNext()) {
                arrayList.add(Double.valueOf(((Number) it.next()).doubleValue() + ((Number) it2.next()).doubleValue()));
            }
            if (!machineSafety.contains(arrayList)) {
                throw new IllegalArgumentException("路径超出安全行程，已拒绝生成任务".toString());
            }
            double d5 = 0.0d;
            for (Pair pair : CollectionsKt.zip(list5, objectRef.element)) {
                double doubleValue = ((Number) pair.component1()).doubleValue() - ((Number) pair.component2()).doubleValue();
                d5 += doubleValue * doubleValue;
            }
            double sqrt = Math.sqrt(d5);
            if (!z && !machineSafety.getDirectManual() && sqrt > 50.0d) {
                throw new IllegalArgumentException("单次位移超过50mm，请先将笔安全移到纸张起点附近".toString());
            }
            if (z || machineSafety.getDirectManual()) {
                list2 = list5;
                coerceAtLeast = RangesKt.coerceAtLeast((int) Math.ceil(sqrt / Math.min(50.0d, d4 / 30.0d)), 1);
            } else {
                coerceAtLeast = 1;
                list2 = list5;
            }
            Object obj = "路径超出安全行程，已拒绝生成任务";
            if (list.size() + coerceAtLeast > i) {
                throw new IllegalArgumentException("任务指令过多，请检查字体轨迹和机器速度".toString());
            }
            List<Double> list6 = objectRef.element;
            if (1 > coerceAtLeast) {
                return;
            }
            int i3 = 1;
            while (true) {
                if (i3 == coerceAtLeast) {
                    List list7 = listOf;
                    list3 = list7;
                    list4 = list2;
                    iterable = list7;
                } else {
                    List<Double> list8 = list6;
                    Iterator<T> it3 = list8.iterator();
                    list3 = listOf;
                    list4 = list2;
                    ArrayList arrayList2 = new ArrayList(Math.min(CollectionsKt.collectionSizeOrDefault(list8, i2), CollectionsKt.collectionSizeOrDefault(list4, i2)));
                    for (Iterator it4 = list2.iterator(); it3.hasNext() && it4.hasNext(); it4 = it4) {
                        Object next = it3.next();
                        double doubleValue2 = ((Number) it4.next()).doubleValue();
                        double doubleValue3 = ((Number) next).doubleValue();
                        arrayList2.add(Double.valueOf(build$move$26$rounded(doubleValue3 + (((doubleValue2 - doubleValue3) * i3) / coerceAtLeast))));
                    }
                    iterable = arrayList2;
                }
                Iterable iterable2 = iterable;
                List<Double> offset2 = machineFrame.getOffset();
                Iterator it5 = iterable2.iterator();
                Iterator<T> it6 = offset2.iterator();
                list2 = list4;
                Object obj2 = obj;
                ArrayList arrayList3 = new ArrayList(Math.min(CollectionsKt.collectionSizeOrDefault(iterable2, 10), CollectionsKt.collectionSizeOrDefault(offset2, 10)));
                while (it5.hasNext() && it6.hasNext()) {
                    arrayList3.add(Double.valueOf(((Number) it5.next()).doubleValue() + ((Number) it6.next()).doubleValue()));
                }
                if (!machineSafety.contains(arrayList3)) {
                    throw new IllegalArgumentException(obj2.toString());
                }
                StringBuilder sb = new StringBuilder(z2 ? "G0" : "G1");
                if (d != null) {
                    sb.append(" X" + MotionPlan.INSTANCE.format(((Number) iterable.get(0)).doubleValue()));
                }
                if (d2 != null) {
                    sb.append(" Y" + MotionPlan.INSTANCE.format(((Number) iterable.get(1)).doubleValue()));
                }
                if (d3 != null) {
                    sb.append(" Z" + MotionPlan.INSTANCE.format(((Number) iterable.get(2)).doubleValue()));
                }
                sb.append(" F" + MotionPlan.INSTANCE.format(d4));
                list.add(sb.toString());
                double d6 = doubleRef.element;
                double d7 = 0.0d;
                for (Pair pair2 : CollectionsKt.zip(iterable2, objectRef.element)) {
                    double doubleValue4 = ((Number) pair2.component1()).doubleValue() - ((Number) pair2.component2()).doubleValue();
                    d7 += doubleValue4 * doubleValue4;
                }
                doubleRef.element = d6 + ((Math.sqrt(d7) / d4) * 60.0d);
                objectRef.element = iterable;
                if (i3 == coerceAtLeast) {
                    return;
                }
                i3++;
                i2 = 10;
                listOf = list3;
                obj = obj2;
            }
        }

        private static final double build$move$26$rounded(double d) {
            return Double.parseDouble(MotionPlan.INSTANCE.format(d));
        }

        static /* synthetic */ void build$drawStroke$default(MachineSafety machineSafety, List list, MotionRequest motionRequest, List list2, Ref.ObjectRef objectRef, MachineFrame machineFrame, boolean z, int i, Ref.DoubleRef doubleRef, PenStroke penStroke, Function2 function2, boolean z2, int i2, Object obj) {
            build$drawStroke(machineSafety, list, motionRequest, list2, objectRef, machineFrame, z, i, doubleRef, penStroke, function2, (i2 & 2048) != 0 ? true : z2);
        }

        private static final void build$drawStroke(MachineSafety machineSafety, List<String> list, MotionRequest motionRequest, List<PenColorStop> list2, Ref.ObjectRef<List<Double>> objectRef, MachineFrame machineFrame, boolean z, int i, Ref.DoubleRef doubleRef, PenStroke penStroke, Function2<? super Double, ? super Double, Pair<Double, Double>> function2, boolean z2) {
            int i2;
            int i3;
            List emptyList;
            Double d;
            char c;
            double doubleValue;
            List list3;
            StrokeDynamics.Point point;
            if (machineSafety.getMode().getLaser()) {
                if (penStroke.getPoints().size() < 2) {
                    return;
                }
                Pair<Double, Double> invoke = function2.invoke(Double.valueOf(((PenPoint) CollectionsKt.first((List) penStroke.getPoints())).getX()), Double.valueOf(((PenPoint) CollectionsKt.first((List) penStroke.getPoints())).getY()));
                build$move$26$default(machineSafety, objectRef, machineFrame, z, list, i, doubleRef, invoke.getFirst(), invoke.getSecond(), null, machineSafety.getTravelFeed(), true, 512, null);
                list.add("M4 S" + machineSafety.getMode().getEngravingPower());
                for (Iterator it = CollectionsKt.drop(penStroke.getPoints(), 1).iterator(); it.hasNext(); it = it) {
                    PenPoint penPoint = (PenPoint) it.next();
                    Pair<Double, Double> invoke2 = function2.invoke(Double.valueOf(penPoint.getX()), Double.valueOf(penPoint.getY()));
                    build$move$26$default(machineSafety, objectRef, machineFrame, z, list, i, doubleRef, invoke2.getFirst(), invoke2.getSecond(), null, machineSafety.getWriteFeed(), false, 2560, null);
                }
                list.add("M5 S0");
                return;
            }
            PenStroke prepare = WritingMotion.INSTANCE.prepare(penStroke);
            if (prepare.getPoints().size() < 2) {
                return;
            }
            List<StrokeDynamics.Point> plan$app = machineSafety.getDynamics().getEnabled() ? machineSafety.getDynamics().plan$app(prepare, machineSafety.getWriteFeed(), machineSafety.getZFeed()) : null;
            if (plan$app == null || plan$app.size() >= 2) {
                if (Intrinsics.areEqual(motionRequest.getSource(), "MobileNOTE")) {
                    PenColorStop penColorStop = (PenColorStop) CollectionsKt.lastOrNull((List) list2);
                    if ((penColorStop != null ? penColorStop.getColor() : null) != prepare.getColor()) {
                        int size = list2.isEmpty() ? 0 : list.size();
                        NotePenColor color = prepare.getColor();
                        List unmodifiableList = Collections.unmodifiableList(new ArrayList(objectRef.element));
                        Intrinsics.checkNotNullExpressionValue(unmodifiableList, "unmodifiableList(...)");
                        list2.add(new PenColorStop(size, color, unmodifiableList));
                    }
                }
                Pair<Double, Double> invoke3 = function2.invoke(Double.valueOf(prepare.getPoints().get(0).getX()), Double.valueOf(prepare.getPoints().get(0).getY()));
                if (z2) {
                    i2 = 1;
                    i3 = 0;
                    build$move$26$default(machineSafety, objectRef, machineFrame, z, list, i, doubleRef, invoke3.getFirst(), invoke3.getSecond(), null, machineSafety.getTravelFeed(), false, 2560, null);
                } else {
                    i2 = 1;
                    i3 = 0;
                }
                Ref.ObjectRef<List<Double>> objectRef2 = objectRef;
                build$move$26$default(machineSafety, objectRef2, machineFrame, z, list, i, doubleRef, null, null, Double.valueOf((plan$app == null || (point = (StrokeDynamics.Point) CollectionsKt.first((List) plan$app)) == null) ? machineSafety.getPenDownVariation() ? machineSafety.getPenDownStart() : machineSafety.getPenDown() : point.getDepth()), machineSafety.getZFeed(), false, 2432, null);
                int i4 = (!machineSafety.getPenDownVariation() || Math.abs(machineSafety.getPenDownEnd() - machineSafety.getPenDownStart()) <= 1.0E-4d) ? i3 : i2;
                if (i4 == 0) {
                    emptyList = CollectionsKt.emptyList();
                } else {
                    Iterator<T> it2 = prepare.getPoints().iterator();
                    if (it2.hasNext()) {
                        ArrayList arrayList = new ArrayList();
                        Object next = it2.next();
                        while (it2.hasNext()) {
                            Object next2 = it2.next();
                            PenPoint penPoint2 = (PenPoint) next2;
                            PenPoint penPoint3 = (PenPoint) next;
                            arrayList.add(Double.valueOf(Math.hypot(penPoint2.getX() - penPoint3.getX(), penPoint2.getY() - penPoint3.getY())));
                            next = next2;
                        }
                        emptyList = arrayList;
                    } else {
                        emptyList = CollectionsKt.emptyList();
                    }
                }
                double sumOfDouble = CollectionsKt.sumOfDouble(emptyList);
                int i5 = 3;
                if (plan$app != null) {
                    for (StrokeDynamics.Point point2 : CollectionsKt.drop(plan$app, i2)) {
                        Pair<Double, Double> invoke4 = function2.invoke(Double.valueOf(point2.getPosition().getX()), Double.valueOf(point2.getPosition().getY()));
                        WritingMotion writingMotion = WritingMotion.INSTANCE;
                        List<Double> list4 = objectRef2.element;
                        Double[] dArr = new Double[i5];
                        dArr[i3] = invoke4.getFirst();
                        dArr[i2] = invoke4.getSecond();
                        dArr[2] = Double.valueOf(point2.getDepth());
                        double limitFeed = writingMotion.limitFeed(list4, CollectionsKt.listOf((Object[]) dArr), point2.getFeed(), machineSafety.getZFeed());
                        if (limitFeed > 0.0d) {
                            build$move$26$default(machineSafety, objectRef2, machineFrame, z, list, i, doubleRef, invoke4.getFirst(), invoke4.getSecond(), Double.valueOf(point2.getDepth()), limitFeed, false, 2048, null);
                        }
                        i5 = 3;
                    }
                } else {
                    int i6 = i3;
                    double d2 = 0.0d;
                    for (Object obj : CollectionsKt.drop(prepare.getPoints(), i2)) {
                        int i7 = i6 + 1;
                        if (i6 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        PenPoint penPoint4 = (PenPoint) obj;
                        Pair<Double, Double> invoke5 = function2.invoke(Double.valueOf(penPoint4.getX()), Double.valueOf(penPoint4.getY()));
                        if (i4 == 0 || sumOfDouble <= 1.0E-4d) {
                            d = null;
                        } else {
                            d2 += ((Number) emptyList.get(i6)).doubleValue();
                            d = Double.valueOf(machineSafety.getPenDownStart() + ((machineSafety.getPenDownEnd() - machineSafety.getPenDownStart()) * RangesKt.coerceIn(d2 / sumOfDouble, 0.0d, 1.0d)));
                        }
                        double d3 = d2;
                        WritingMotion writingMotion2 = WritingMotion.INSTANCE;
                        List<Double> list5 = objectRef2.element;
                        Double[] dArr2 = new Double[3];
                        dArr2[i3] = invoke5.getFirst();
                        dArr2[i2] = invoke5.getSecond();
                        if (d != null) {
                            doubleValue = d.doubleValue();
                            c = 2;
                        } else {
                            c = 2;
                            doubleValue = objectRef2.element.get(2).doubleValue();
                        }
                        dArr2[c] = Double.valueOf(doubleValue);
                        double limitFeed2 = writingMotion2.limitFeed(list5, CollectionsKt.listOf((Object[]) dArr2), machineSafety.getWriteFeed(), machineSafety.getZFeed());
                        if (limitFeed2 > 0.0d) {
                            list3 = emptyList;
                            build$move$26$default(machineSafety, objectRef2, machineFrame, z, list, i, doubleRef, invoke5.getFirst(), invoke5.getSecond(), d, limitFeed2, false, 2048, null);
                        } else {
                            list3 = emptyList;
                        }
                        objectRef2 = objectRef;
                        i6 = i7;
                        emptyList = list3;
                        d2 = d3;
                    }
                }
                build$move$26$default(machineSafety, objectRef, machineFrame, z, list, i, doubleRef, null, null, Double.valueOf(machineSafety.getPenUp()), machineSafety.getZFeed(), false, 2432, null);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Pair<Double, Double> build$target(Function2<? super Double, ? super Double, Pair<Double, Double>> function2, MachineSafety machineSafety, double d, double d2) {
            Pair<Double, Double> invoke = function2.invoke(Double.valueOf(d), Double.valueOf(d2));
            return TuplesKt.m451to(Double.valueOf(invoke.getFirst().doubleValue() + machineSafety.getWritingOriginX()), Double.valueOf(invoke.getSecond().doubleValue() + machineSafety.getWritingOriginY()));
        }

        static final CharSequence build$lambda$61$lambda$60(PenStroke s) {
            String str;
            Intrinsics.checkNotNullParameter(s, "s");
            if (s.getColor().ordinal() == 0) {
                str = "";
            } else {
                str = s.getColor().name() + ":";
            }
            return str + CollectionsKt.joinToString$default(s.getPoints(), ";", null, null, 0, null, new Function1() { // from class: com.example.xie.workbench.machine.MotionPlan$Companion$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return MotionPlan.Companion.build$lambda$61$lambda$60$lambda$59((PenPoint) obj);
                }
            }, 30, null);
        }

        static final CharSequence build$lambda$61$lambda$60$lambda$59(PenPoint it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return it.getX() + "," + it.getY();
        }

        public final String format(double v) {
            if (Math.abs(v) > Double.MAX_VALUE) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            String plainString = BigDecimal.valueOf(v).setScale(3, RoundingMode.HALF_UP).stripTrailingZeros().toPlainString();
            Intrinsics.checkNotNullExpressionValue(plainString, "toPlainString(...)");
            return plainString;
        }
    }
}
