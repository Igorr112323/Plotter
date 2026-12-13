package com.example.xie.workbench.machine;

import androidx.compose.p000ui.platform.AndroidComposeViewAccessibilityDelegateCompat;
import com.example.xie.workbench.SessionLogBuffer;
import com.example.xie.workbench.WorkbenchStateKt;
import com.example.xie.workbench.writing.PathDocument;
import com.example.xie.workbench.writing.PenPoint;
import com.example.xie.workbench.writing.PenStroke;
import com.example.xie.workbench.writing.TrialWritePolicy;
import com.tom_roush.pdfbox.contentstream.operator.OperatorName;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.bouncycastle.i18n.MessageBundle;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.opencv.imgcodecs.Imgcodecs;

/* JADX INFO: compiled from: MotionPlan.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u0000 =2\u00020\u0001:\u0001=B½\u0001\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\f\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u0003\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\f\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0019\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u001b\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u0013¢\u0006\u0004\b\u001d\u0010\u001eJ\u000e\u0010:\u001a\n <*\u0004\u0018\u00010;0;R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010 R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010 R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010 R\u0011\u0010\u000f\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010 R\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010 R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010,R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010 R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\f¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u001a\u001a\u00020\u001b¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0011\u0010\u001c\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b2\u0010,R\u0011\u00103\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b3\u0010,R\u0011\u00104\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b4\u0010,R\u0011\u00105\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b5\u0010,R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\f¢\u0006\b\n\u0000\u001a\u0004\b6\u0010/R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\f¢\u0006\b\n\u0000\u001a\u0004\b7\u0010/R\u0011\u00108\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b9\u0010 ¨\u0006>"}, m444d2 = {"Lcom/example/xie/workbench/machine/MotionPlan;", "", "id", "", MessageBundle.TITLE_ENTRY, "source", "frame", "Lcom/example/xie/workbench/machine/MachineFrame;", "safety", "Lcom/example/xie/workbench/machine/MachineSafety;", "connectionKey", "lines", "", "finalWork", "", "estimatedSeconds", "pathHash", "sourceTextSha256", "isTrialWrite", "", "manualReference", "recoveryFor", "colorStops", "Lcom/example/xie/workbench/machine/PenColorStop;", "localControlKind", "Lcom/example/xie/workbench/machine/MotionRequest$Kind;", "svipFeatures", "", "returnedAfterCompletion", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/xie/workbench/machine/MachineFrame;Lcom/example/xie/workbench/machine/MachineSafety;Ljava/lang/String;Ljava/util/List;Ljava/util/List;DLjava/lang/String;Ljava/lang/String;ZLcom/example/xie/workbench/machine/MachineFrame;Ljava/lang/String;Ljava/util/List;Lcom/example/xie/workbench/machine/MotionRequest$Kind;IZ)V", "getId", "()Ljava/lang/String;", "getTitle", "getSource", "getFrame", "()Lcom/example/xie/workbench/machine/MachineFrame;", "getSafety", "()Lcom/example/xie/workbench/machine/MachineSafety;", "getConnectionKey", "getEstimatedSeconds", "()D", "getPathHash", "getSourceTextSha256", "()Z", "getRecoveryFor", "getColorStops", "()Ljava/util/List;", "getSvipFeatures", "()I", "getReturnedAfterCompletion", "isLocalControl", "isPageWrite", "isDirectControl", "getLines", "getFinalWork", "hash", "getHash", "json", "Lorg/json/JSONObject;", "kotlin.jvm.PlatformType", "Companion", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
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

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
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
        List<String> listUnmodifiableList = Collections.unmodifiableList(new ArrayList(list));
        Intrinsics.checkNotNullExpressionValue(listUnmodifiableList, "unmodifiableList(...)");
        this.lines = listUnmodifiableList;
        List<Double> listUnmodifiableList2 = Collections.unmodifiableList(new ArrayList(list2));
        Intrinsics.checkNotNullExpressionValue(listUnmodifiableList2, "unmodifiableList(...)");
        this.finalWork = listUnmodifiableList2;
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

    /* JADX INFO: renamed from: isTrialWrite, reason: from getter */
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

    public final JSONObject json() throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("version", 1).put("id", this.id).put(MessageBundle.TITLE_ENTRY, this.title).put("source", this.source).put("connection", this.connectionKey).put("programSha256", this.hash).put("lines", new JSONArray((Collection) this.lines)).put("initialMachine", new JSONArray((Collection) this.frame.getMachine())).put("initialWork", new JSONArray((Collection) this.frame.getWork())).put("offset", new JSONArray((Collection) this.frame.getOffset())).put("finalWork", new JSONArray((Collection) this.finalWork)).put("safety", this.safety.json()).put("pathHash", this.pathHash).put("sourceTextSha256", this.sourceTextSha256).put("isTrialWrite", this.isTrialWrite);
        String str = this.recoveryFor;
        if (str != null) {
            jSONObjectPut.put("recoveryFor", str);
        }
        if (!this.colorStops.isEmpty()) {
            List<PenColorStop> list = this.colorStops;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (PenColorStop penColorStop : list) {
                arrayList.add(new JSONObject().put("line", penColorStop.getLine()).put("color", penColorStop.getColor().name()).put("work", new JSONArray((Collection) penColorStop.getWork())));
            }
            jSONObjectPut.put("colorStops", new JSONArray((Collection) arrayList));
        }
        MachineFrame machineFrame = this.manualReference;
        if (machineFrame != null) {
            jSONObjectPut.put("controlMode", "LOCAL_MANUAL_WINDOW");
            jSONObjectPut.put("manualReferenceMachine", new JSONArray((Collection) machineFrame.getMachine()));
            jSONObjectPut.put("manualReferenceWork", new JSONArray((Collection) machineFrame.getWork()));
        }
        return jSONObjectPut;
    }

    /* JADX INFO: compiled from: MotionPlan.kt */
    @Metadata(m443d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0000¢\u0006\u0002\b\tJ-\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0000¢\u0006\u0002\b\u0011J&\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u0010J\u000e\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0017¨\u0006\u0018"}, m444d2 = {"Lcom/example/xie/workbench/machine/MotionPlan$Companion;", "", "<init>", "()V", "stopRecovery", "Lcom/example/xie/workbench/machine/MotionPlan;", "parent", "frame", "Lcom/example/xie/workbench/machine/MachineFrame;", "stopRecovery$app", "buildManual", "request", "Lcom/example/xie/workbench/machine/MotionRequest;", "session", "Lcom/example/xie/workbench/machine/ManualMotionSession;", "connection", "", "buildManual$app", "build", "safety", "Lcom/example/xie/workbench/machine/MachineSafety;", "format", OperatorName.CURVE_TO_REPLICATE_INITIAL_POINT, "", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    public static final class Companion {

        /* JADX INFO: compiled from: MotionPlan.kt */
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
            List<Pair> listZip = CollectionsKt.zip(frame.getOffset(), parent.getFrame().getOffset());
            if (!(listZip instanceof Collection) || !listZip.isEmpty()) {
                for (Pair pair : listZip) {
                    if (Math.abs(((Number) pair.getFirst()).doubleValue() - ((Number) pair.getSecond()).doubleValue()) > 0.01d) {
                        throw new IllegalArgumentException("停止后工作坐标偏移改变，不能回起点".toString());
                    }
                }
            }
            if (!parent.getSafety().contains(frame.getMachine())) {
                throw new IllegalArgumentException("停止位置超出任务范围".toString());
            }
            List listMutableListOf = CollectionsKt.mutableListOf("G90");
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = frame.getWork();
            Ref.DoubleRef doubleRef = new Ref.DoubleRef();
            stopRecovery$move(parent, frame, objectRef, listMutableListOf, doubleRef, CollectionsKt.listOf((Object[]) new Double[]{((List) objectRef.element).get(0), ((List) objectRef.element).get(1), Double.valueOf(parent.getSafety().getPenUp())}), parent.getSafety().getZFeed(), true);
            if (parent.getSafety().getReturnHome()) {
                double returnLift = parent.getSafety().getReturnLift();
                double penUp = parent.getSafety().getPenUp() + (parent.getSafety().getPenUp() < parent.getSafety().getPenDown() ? -returnLift : returnLift);
                double zFeed = parent.getSafety().getZFeed();
                if (returnLift > 0.0d) {
                    stopRecovery$move(parent, frame, objectRef, listMutableListOf, doubleRef, CollectionsKt.listOf((Object[]) new Double[]{((List) objectRef.element).get(0), ((List) objectRef.element).get(1), Double.valueOf(penUp)}), zFeed, true);
                    d = zFeed;
                } else {
                    d = zFeed;
                }
                stopRecovery$move(parent, frame, objectRef, listMutableListOf, doubleRef, CollectionsKt.listOf((Object[]) new Double[]{Double.valueOf(parent.getSafety().getWritingOriginX()), Double.valueOf(parent.getSafety().getWritingOriginY()), ((List) objectRef.element).get(2)}), parent.getSafety().getTravelFeed(), false);
                if (returnLift > 0.0d) {
                    stopRecovery$move(parent, frame, objectRef, listMutableListOf, doubleRef, CollectionsKt.listOf((Object[]) new Double[]{((List) objectRef.element).get(0), ((List) objectRef.element).get(1), Double.valueOf(parent.getSafety().getPenUp())}), d, true);
                }
            }
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return new MotionPlan(StringsKt.replace$default(string, "-", "", false, 4, (Object) null), "停止后抬笔".concat(parent.getSafety().getReturnHome() ? "回起点" : ""), "MobileStop", frame, parent.getSafety(), parent.getConnectionKey(), listMutableListOf, (List) objectRef.element, doubleRef.element, parent.getPathHash(), parent.getSourceTextSha256(), parent.getIsTrialWrite(), null, parent.getId(), null, null, 0, false, 249856, null);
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
                double dDoubleValue = ((Number) pair.component1()).doubleValue() - ((Number) pair.component2()).doubleValue();
                d3 += dDoubleValue * dDoubleValue;
            }
            double dSqrt = Math.sqrt(d3);
            int iCoerceAtLeast = RangesKt.coerceAtLeast((int) Math.ceil(dSqrt / Math.min(50.0d, d / 30.0d)), 1);
            if (iCoerceAtLeast > 5000) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            if (1 <= iCoerceAtLeast) {
                int i = 1;
                while (true) {
                    Iterator<T> it3 = list4.iterator();
                    Iterator<T> it4 = list3.iterator();
                    List<Double> list5 = list4;
                    ArrayList arrayList2 = new ArrayList(Math.min(CollectionsKt.collectionSizeOrDefault(list4, 10), CollectionsKt.collectionSizeOrDefault(list3, 10)));
                    while (it3.hasNext() && it4.hasNext()) {
                        Object next = it3.next();
                        double dDoubleValue2 = ((Number) it4.next()).doubleValue();
                        double dDoubleValue3 = ((Number) next).doubleValue();
                        arrayList2.add(Double.valueOf(Double.parseDouble(MotionPlan.INSTANCE.format(dDoubleValue3 + (((dDoubleValue2 - dDoubleValue3) * ((double) i)) / ((double) iCoerceAtLeast))))));
                        list3 = list3;
                        dSqrt = dSqrt;
                    }
                    List<Double> list6 = list3;
                    d2 = dSqrt;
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
                    if (i != iCoerceAtLeast) {
                        i++;
                        list3 = list6;
                        list4 = list5;
                        dSqrt = d2;
                    }
                }
            } else {
                d2 = dSqrt;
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
            MotionPlan motionPlanBuild = build(request, frame, session.getLimits(), connection);
            return new MotionPlan(motionPlanBuild.getId(), motionPlanBuild.getTitle(), motionPlanBuild.getSource(), motionPlanBuild.getFrame(), motionPlanBuild.getSafety(), motionPlanBuild.getConnectionKey(), motionPlanBuild.getLines(), motionPlanBuild.getFinalWork(), motionPlanBuild.getEstimatedSeconds(), motionPlanBuild.getPathHash(), motionPlanBuild.getSourceTextSha256(), motionPlanBuild.getIsTrialWrite(), session.getReference(), null, null, request.getKind(), 0, false, 221184, null);
        }

        /* JADX WARN: Code duplicated, block: B:317:0x0b8c  */
        /* JADX WARN: Code duplicated, block: B:328:0x0bb5  */
        /* JADX WARN: Code duplicated, block: B:329:0x0bef  */
        /* JADX WARN: Code duplicated, block: B:332:0x0bf4  */
        /* JADX WARN: Code duplicated, block: B:333:0x0bf6  */
        /* JADX WARN: Code duplicated, block: B:335:0x0bf9  */
        /* JADX WARN: Code duplicated, block: B:336:0x0bfe  */
        /* JADX WARN: Code duplicated, block: B:338:0x0c01  */
        /* JADX WARN: Code duplicated, block: B:339:0x0c03  */
        /* JADX WARN: Code duplicated, block: B:342:0x0c82  */
        /* JADX WARN: Code duplicated, block: B:343:0x0c84  */
        /* JADX WARN: Code duplicated, block: B:346:0x0cb8  */
        /* JADX WARN: Code duplicated, block: B:347:0x0cbb  */
        /* JADX WARN: Code duplicated, block: B:350:0x0cc7  */
        /* JADX WARN: Code duplicated, block: B:353:0x0cd0  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r14v2, types: [T, java.util.List] */
        public final MotionPlan build(MotionRequest request, final MachineFrame frame, MachineSafety safety, String connection) {
            PathDocument document;
            Ref.ObjectRef objectRef;
            char c;
            PathDocument pathDocument;
            Ref.DoubleRef doubleRef;
            List list;
            ArrayList arrayList;
            boolean z;
            ArrayList arrayListListOf;
            PathDocument pathDocument2;
            String strHash;
            String str;
            String sourceTextSha256;
            String str2;
            boolean z2;
            MotionRequest.Kind kind;
            MotionRequest.Kind[] kindArr;
            MotionRequest.Kind kind2;
            boolean z3;
            Object[] objArr;
            int i;
            List list2;
            int i2;
            Ref.DoubleRef doubleRef2;
            boolean z4;
            Ref.ObjectRef objectRef2;
            MotionRequest request2 = request;
            MachineFrame frame2 = frame;
            Intrinsics.checkNotNullParameter(request2, "request");
            Intrinsics.checkNotNullParameter(frame2, "frame");
            Intrinsics.checkNotNullParameter(safety, "safety");
            Intrinsics.checkNotNullParameter(connection, "connection");
            if (!StringsKt.isBlank(connection)) {
                int length = request2.getSource().length();
                char c2 = 2;
                if (2 <= length && length < 41) {
                    Object[] objArr2 = request2.getKind() == MotionRequest.Kind.TRIAL_WRITING;
                    if (safety.getMode().getLaser() && (objArr2 == true || !CollectionsKt.listOf((Object[]) new MotionRequest.Kind[]{MotionRequest.Kind.WRITING, MotionRequest.Kind.BOUNDARY, MotionRequest.Kind.RETURN_ORIGIN}).contains(request2.getKind()))) {
                        throw new IllegalArgumentException("激光模式不支持试写或笔头测试".toString());
                    }
                    boolean zContains = CollectionsKt.listOf((Object[]) new MotionRequest.Kind[]{MotionRequest.Kind.RETURN_ORIGIN, MotionRequest.Kind.BOUNDARY}).contains(request2.getKind());
                    if (safety.getPresetWriting() && !zContains && !CollectionsKt.listOf((Object[]) new MotionRequest.Kind[]{MotionRequest.Kind.WRITING, MotionRequest.Kind.TRIAL_WRITING}).contains(request2.getKind())) {
                        throw new IllegalArgumentException("Failed requirement.".toString());
                    }
                    if (safety.getDirectManual() && !CollectionsKt.listOf((Object[]) new MotionRequest.Kind[]{MotionRequest.Kind.JOG, MotionRequest.Kind.PEN_UP, MotionRequest.Kind.PEN_DOWN}).contains(request2.getKind())) {
                        throw new IllegalArgumentException("Failed requirement.".toString());
                    }
                    boolean z5 = objArr2 == true || safety.getPresetWriting() || zContains;
                    int i3 = safety.getPresetWriting() ? SessionLogBuffer.MAXIMUM_CHARACTERS : (objArr2 == true || zContains) ? Imgcodecs.IMWRITE_TIFF_COMPRESSION_ZSTD : 5000;
                    if (objArr2 != false) {
                        TrialWritePolicy.Prepared trial = request2.getTrial();
                        if (trial == null) {
                            throw new IllegalArgumentException("试写必须从固定内容重新生成轨迹，不能复用草稿路径".toString());
                        }
                        if (request2.getDocument() != null || request2.getPage() != 0 || request2.getLogicalPaperWidth() != null || request2.getLogicalPaperHeight() != null) {
                            throw new IllegalArgumentException("试写不能替换轨迹或页码".toString());
                        }
                        if (!Intrinsics.areEqual(request2.getSource(), "MobileTrial" + trial.getDraft().getMode().name())) {
                            throw new IllegalArgumentException("试写来源与排版模式不符".toString());
                        }
                        document = trial.getDocument();
                        TrialWritePolicy.INSTANCE.validate(document);
                    } else {
                        if (request2.getTrial() != null) {
                            throw new IllegalArgumentException("正式任务不能使用试写通道".toString());
                        }
                        document = request2.getDocument();
                    }
                    safety.validate();
                    if (!safety.contains(frame2.getMachine())) {
                        throw new IllegalArgumentException("当前机器坐标不在已确认安全范围内".toString());
                    }
                    if (frame2.getMachine().size() != 3 || frame2.getWork().size() != 3 || frame2.getOffset().size() != 3) {
                        throw new IllegalArgumentException("Failed requirement.".toString());
                    }
                    List listMutableListOf = CollectionsKt.mutableListOf("G90");
                    Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
                    objectRef3.element = CollectionsKt.toList(frame2.getWork());
                    Object[] objArr3 = true;
                    Ref.DoubleRef doubleRef3 = new Ref.DoubleRef();
                    ArrayList arrayList2 = new ArrayList();
                    boolean z6 = z5;
                    switch (WhenMappings.$EnumSwitchMapping$0[request2.getKind().ordinal()]) {
                        case 1:
                            objectRef = objectRef3;
                            c = 2;
                            pathDocument = document;
                            doubleRef = doubleRef3;
                            int i4 = i3;
                            list = listMutableListOf;
                            arrayList = arrayList2;
                            z = z6;
                            if (!safety.getDirectManual()) {
                                arrayListListOf = CollectionsKt.listOf((Object[]) new Double[]{Double.valueOf(1.0d), Double.valueOf(5.0d)});
                            } else {
                                List<Integer> jogDistancesMm = WorkbenchStateKt.getJogDistancesMm();
                                ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(jogDistancesMm, 10));
                                Iterator<T> it = jogDistancesMm.iterator();
                                while (it.hasNext()) {
                                    arrayList3.add(Double.valueOf(((Number) it.next()).intValue()));
                                }
                                arrayListListOf = arrayList3;
                            }
                            if (!arrayListListOf.contains(Double.valueOf(Math.abs(request.getDx()) + Math.abs(request.getDy()))) || (request.getDx() != 0.0d && request.getDy() != 0.0d)) {
                                throw new IllegalArgumentException("点动距离无效".toString());
                            }
                            if (!safety.getDirectManual() && Math.abs(frame.getWork().get(2).doubleValue() - safety.getPenUp()) > 0.05d) {
                                throw new IllegalArgumentException("点动前先确认抬笔位置".toString());
                            }
                            build$move$26$default(safety, objectRef, frame, z, list, i4, doubleRef, Double.valueOf(frame.getWork().get(0).doubleValue() + request.getDx()), Double.valueOf(frame.getWork().get(1).doubleValue() + request.getDy()), null, safety.getTravelFeed(), false, 2560, null);
                            Unit unit = Unit.INSTANCE;
                            if (z && !safety.getDirectManual() && (list.size() > 5000 || doubleRef.element > 60.0d)) {
                                throw new IllegalArgumentException("首次联调预计运动超过60秒，请缩短文本/路径后重试".toString());
                            }
                            pathDocument2 = pathDocument;
                            if (pathDocument2 != null) {
                                String strJoinToString$default = CollectionsKt.joinToString$default(pathDocument2.outputPage(request.getPage()), "|", null, null, 0, null, new Function1() { // from class: com.example.xie.workbench.machine.MotionPlan$Companion$$ExternalSyntheticLambda2
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return MotionPlan.Companion.build$lambda$61$lambda$60((PenStroke) obj);
                                    }
                                }, 30, null);
                                WritePermitVerifier.Companion companion = WritePermitVerifier.INSTANCE;
                                byte[] bytes = strJoinToString$default.getBytes(Charsets.UTF_8);
                                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                                strHash = companion.hash(bytes);
                            } else {
                                strHash = null;
                            }
                            if (strHash == null) {
                                str = "";
                            } else {
                                str = strHash;
                            }
                            if (pathDocument2 != null) {
                                sourceTextSha256 = pathDocument2.getSourceTextSha256();
                            } else {
                                sourceTextSha256 = null;
                            }
                            if (sourceTextSha256 == null) {
                                str2 = "";
                            } else {
                                str2 = sourceTextSha256;
                            }
                            List list3 = list;
                            List listUnmodifiableList = Collections.unmodifiableList(new ArrayList(frame.getMachine()));
                            Intrinsics.checkNotNullExpressionValue(listUnmodifiableList, "unmodifiableList(...)");
                            List listUnmodifiableList2 = Collections.unmodifiableList(new ArrayList(frame.getWork()));
                            Intrinsics.checkNotNullExpressionValue(listUnmodifiableList2, "unmodifiableList(...)");
                            List listUnmodifiableList3 = Collections.unmodifiableList(new ArrayList(frame.getOffset()));
                            Intrinsics.checkNotNullExpressionValue(listUnmodifiableList3, "unmodifiableList(...)");
                            MachineFrame machineFrame = new MachineFrame(listUnmodifiableList, listUnmodifiableList2, listUnmodifiableList3, frame.getCoordinateReportInches());
                            String string = UUID.randomUUID().toString();
                            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                            String strReplace$default = StringsKt.replace$default(string, "-", "", false, 4, (Object) null);
                            String title = request.getTitle();
                            String source = request.getSource();
                            List list4 = (List) objectRef.element;
                            double d = doubleRef.element;
                            if (request.getKind() == MotionRequest.Kind.TRIAL_WRITING) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            List listUnmodifiableList4 = Collections.unmodifiableList(new ArrayList(arrayList));
                            Intrinsics.checkNotNullExpressionValue(listUnmodifiableList4, "unmodifiableList(...)");
                            kind = request.getKind();
                            kindArr = new MotionRequest.Kind[3];
                            kindArr[0] = MotionRequest.Kind.JOG;
                            kindArr[1] = MotionRequest.Kind.PEN_UP;
                            kindArr[c] = MotionRequest.Kind.PEN_DOWN;
                            if (CollectionsKt.listOf((Object[]) kindArr).contains(kind)) {
                                kind2 = kind;
                            } else {
                                kind2 = null;
                            }
                            int svipFeatures = request.getSvipFeatures();
                            if (safety.getReturnHome() || !request.getReturnAfterCompletion()) {
                                z3 = false;
                            } else {
                                z3 = true;
                            }
                            return new MotionPlan(strReplace$default, title, source, machineFrame, safety, connection, list3, list4, d, str, str2, z2, null, null, listUnmodifiableList4, kind2, svipFeatures, z3, 12288, null);
                        case 2:
                            objectRef = objectRef3;
                            c = 2;
                            pathDocument = document;
                            doubleRef = doubleRef3;
                            list = listMutableListOf;
                            arrayList = arrayList2;
                            z = z6;
                            build$move$26$default(safety, objectRef, frame, z, list, i3, doubleRef, null, null, Double.valueOf(safety.getPenUp()), safety.getZFeed(), false, 2432, null);
                            Unit unit2 = Unit.INSTANCE;
                            if (z) {
                                break;
                            }
                            pathDocument2 = pathDocument;
                            if (pathDocument2 != null) {
                                String strJoinToString$default2 = CollectionsKt.joinToString$default(pathDocument2.outputPage(request.getPage()), "|", null, null, 0, null, new Function1() { // from class: com.example.xie.workbench.machine.MotionPlan$Companion$$ExternalSyntheticLambda2
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return MotionPlan.Companion.build$lambda$61$lambda$60((PenStroke) obj);
                                    }
                                }, 30, null);
                                WritePermitVerifier.Companion companion2 = WritePermitVerifier.INSTANCE;
                                byte[] bytes2 = strJoinToString$default2.getBytes(Charsets.UTF_8);
                                Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
                                strHash = companion2.hash(bytes2);
                            } else {
                                strHash = null;
                            }
                            if (strHash == null) {
                                str = "";
                            } else {
                                str = strHash;
                            }
                            if (pathDocument2 != null) {
                                sourceTextSha256 = pathDocument2.getSourceTextSha256();
                            } else {
                                sourceTextSha256 = null;
                            }
                            if (sourceTextSha256 == null) {
                                str2 = "";
                            } else {
                                str2 = sourceTextSha256;
                            }
                            List list5 = list;
                            List listUnmodifiableList5 = Collections.unmodifiableList(new ArrayList(frame.getMachine()));
                            Intrinsics.checkNotNullExpressionValue(listUnmodifiableList5, "unmodifiableList(...)");
                            List listUnmodifiableList6 = Collections.unmodifiableList(new ArrayList(frame.getWork()));
                            Intrinsics.checkNotNullExpressionValue(listUnmodifiableList6, "unmodifiableList(...)");
                            List listUnmodifiableList7 = Collections.unmodifiableList(new ArrayList(frame.getOffset()));
                            Intrinsics.checkNotNullExpressionValue(listUnmodifiableList7, "unmodifiableList(...)");
                            MachineFrame machineFrame2 = new MachineFrame(listUnmodifiableList5, listUnmodifiableList6, listUnmodifiableList7, frame.getCoordinateReportInches());
                            String string2 = UUID.randomUUID().toString();
                            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                            String strReplace$default2 = StringsKt.replace$default(string2, "-", "", false, 4, (Object) null);
                            String title2 = request.getTitle();
                            String source2 = request.getSource();
                            List list6 = (List) objectRef.element;
                            double d2 = doubleRef.element;
                            if (request.getKind() == MotionRequest.Kind.TRIAL_WRITING) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            List listUnmodifiableList8 = Collections.unmodifiableList(new ArrayList(arrayList));
                            Intrinsics.checkNotNullExpressionValue(listUnmodifiableList8, "unmodifiableList(...)");
                            kind = request.getKind();
                            kindArr = new MotionRequest.Kind[3];
                            kindArr[0] = MotionRequest.Kind.JOG;
                            kindArr[1] = MotionRequest.Kind.PEN_UP;
                            kindArr[c] = MotionRequest.Kind.PEN_DOWN;
                            if (CollectionsKt.listOf((Object[]) kindArr).contains(kind)) {
                                kind2 = kind;
                            } else {
                                kind2 = null;
                            }
                            int svipFeatures2 = request.getSvipFeatures();
                            if (safety.getReturnHome()) {
                                z3 = false;
                            } else {
                                z3 = false;
                            }
                            return new MotionPlan(strReplace$default2, title2, source2, machineFrame2, safety, connection, list5, list6, d2, str, str2, z2, null, null, listUnmodifiableList8, kind2, svipFeatures2, z3, 12288, null);
                        case 3:
                            objectRef = objectRef3;
                            pathDocument = document;
                            list = listMutableListOf;
                            arrayList = arrayList2;
                            z = z6;
                            doubleRef = doubleRef3;
                            c = 2;
                            build$move$26$default(safety, objectRef, frame, z, list, i3, doubleRef, null, null, Double.valueOf(safety.getPenDown()), safety.getZFeed(), false, 2432, null);
                            Unit unit3 = Unit.INSTANCE;
                            if (z) {
                                break;
                            }
                            pathDocument2 = pathDocument;
                            if (pathDocument2 != null) {
                                String strJoinToString$default3 = CollectionsKt.joinToString$default(pathDocument2.outputPage(request.getPage()), "|", null, null, 0, null, new Function1() { // from class: com.example.xie.workbench.machine.MotionPlan$Companion$$ExternalSyntheticLambda2
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return MotionPlan.Companion.build$lambda$61$lambda$60((PenStroke) obj);
                                    }
                                }, 30, null);
                                WritePermitVerifier.Companion companion3 = WritePermitVerifier.INSTANCE;
                                byte[] bytes3 = strJoinToString$default3.getBytes(Charsets.UTF_8);
                                Intrinsics.checkNotNullExpressionValue(bytes3, "getBytes(...)");
                                strHash = companion3.hash(bytes3);
                            } else {
                                strHash = null;
                            }
                            if (strHash == null) {
                                str = "";
                            } else {
                                str = strHash;
                            }
                            if (pathDocument2 != null) {
                                sourceTextSha256 = pathDocument2.getSourceTextSha256();
                            } else {
                                sourceTextSha256 = null;
                            }
                            if (sourceTextSha256 == null) {
                                str2 = "";
                            } else {
                                str2 = sourceTextSha256;
                            }
                            List list7 = list;
                            List listUnmodifiableList9 = Collections.unmodifiableList(new ArrayList(frame.getMachine()));
                            Intrinsics.checkNotNullExpressionValue(listUnmodifiableList9, "unmodifiableList(...)");
                            List listUnmodifiableList10 = Collections.unmodifiableList(new ArrayList(frame.getWork()));
                            Intrinsics.checkNotNullExpressionValue(listUnmodifiableList10, "unmodifiableList(...)");
                            List listUnmodifiableList11 = Collections.unmodifiableList(new ArrayList(frame.getOffset()));
                            Intrinsics.checkNotNullExpressionValue(listUnmodifiableList11, "unmodifiableList(...)");
                            MachineFrame machineFrame3 = new MachineFrame(listUnmodifiableList9, listUnmodifiableList10, listUnmodifiableList11, frame.getCoordinateReportInches());
                            String string3 = UUID.randomUUID().toString();
                            Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
                            String strReplace$default3 = StringsKt.replace$default(string3, "-", "", false, 4, (Object) null);
                            String title3 = request.getTitle();
                            String source3 = request.getSource();
                            List list8 = (List) objectRef.element;
                            double d3 = doubleRef.element;
                            if (request.getKind() == MotionRequest.Kind.TRIAL_WRITING) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            List listUnmodifiableList12 = Collections.unmodifiableList(new ArrayList(arrayList));
                            Intrinsics.checkNotNullExpressionValue(listUnmodifiableList12, "unmodifiableList(...)");
                            kind = request.getKind();
                            kindArr = new MotionRequest.Kind[3];
                            kindArr[0] = MotionRequest.Kind.JOG;
                            kindArr[1] = MotionRequest.Kind.PEN_UP;
                            kindArr[c] = MotionRequest.Kind.PEN_DOWN;
                            if (CollectionsKt.listOf((Object[]) kindArr).contains(kind)) {
                                kind2 = kind;
                            } else {
                                kind2 = null;
                            }
                            int svipFeatures3 = request.getSvipFeatures();
                            if (safety.getReturnHome()) {
                                z3 = false;
                            } else {
                                z3 = false;
                            }
                            return new MotionPlan(strReplace$default3, title3, source3, machineFrame3, safety, connection, list7, list8, d3, str, str2, z2, null, null, listUnmodifiableList12, kind2, svipFeatures3, z3, 12288, null);
                        case 4:
                            pathDocument = document;
                            int i5 = i3;
                            build$move$26$default(safety, objectRef3, frame, z6, listMutableListOf, i5, doubleRef3, null, null, Double.valueOf(safety.getPenUp()), safety.getZFeed(), false, 2432, null);
                            build$drawStroke(safety, listMutableListOf, request, arrayList2, objectRef3, frame, z6, i5, doubleRef3, new PenStroke(CollectionsKt.listOf((Object[]) new PenPoint[]{new PenPoint(0.0f, 0.0f), new PenPoint(2.0f, 0.0f)}), null, null, 0, 14, null), new Function2() { // from class: com.example.xie.workbench.machine.MotionPlan$Companion$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    MachineFrame machineFrame4 = frame;
                                    return TuplesKt.m451to(Double.valueOf(machineFrame4.getWork().get(0).doubleValue() + ((Double) obj).doubleValue()), Double.valueOf(machineFrame4.getWork().get(1).doubleValue() + ((Double) obj2).doubleValue()));
                                }
                            }, false);
                            list = listMutableListOf;
                            objectRef = objectRef3;
                            arrayList = arrayList2;
                            z = z6;
                            doubleRef = doubleRef3;
                            Unit unit4 = Unit.INSTANCE;
                            c = 2;
                            if (z) {
                                break;
                            }
                            pathDocument2 = pathDocument;
                            if (pathDocument2 != null) {
                                String strJoinToString$default4 = CollectionsKt.joinToString$default(pathDocument2.outputPage(request.getPage()), "|", null, null, 0, null, new Function1() { // from class: com.example.xie.workbench.machine.MotionPlan$Companion$$ExternalSyntheticLambda2
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return MotionPlan.Companion.build$lambda$61$lambda$60((PenStroke) obj);
                                    }
                                }, 30, null);
                                WritePermitVerifier.Companion companion4 = WritePermitVerifier.INSTANCE;
                                byte[] bytes4 = strJoinToString$default4.getBytes(Charsets.UTF_8);
                                Intrinsics.checkNotNullExpressionValue(bytes4, "getBytes(...)");
                                strHash = companion4.hash(bytes4);
                            } else {
                                strHash = null;
                            }
                            if (strHash == null) {
                                str = "";
                            } else {
                                str = strHash;
                            }
                            if (pathDocument2 != null) {
                                sourceTextSha256 = pathDocument2.getSourceTextSha256();
                            } else {
                                sourceTextSha256 = null;
                            }
                            if (sourceTextSha256 == null) {
                                str2 = "";
                            } else {
                                str2 = sourceTextSha256;
                            }
                            List list9 = list;
                            List listUnmodifiableList13 = Collections.unmodifiableList(new ArrayList(frame.getMachine()));
                            Intrinsics.checkNotNullExpressionValue(listUnmodifiableList13, "unmodifiableList(...)");
                            List listUnmodifiableList14 = Collections.unmodifiableList(new ArrayList(frame.getWork()));
                            Intrinsics.checkNotNullExpressionValue(listUnmodifiableList14, "unmodifiableList(...)");
                            List listUnmodifiableList15 = Collections.unmodifiableList(new ArrayList(frame.getOffset()));
                            Intrinsics.checkNotNullExpressionValue(listUnmodifiableList15, "unmodifiableList(...)");
                            MachineFrame machineFrame4 = new MachineFrame(listUnmodifiableList13, listUnmodifiableList14, listUnmodifiableList15, frame.getCoordinateReportInches());
                            String string4 = UUID.randomUUID().toString();
                            Intrinsics.checkNotNullExpressionValue(string4, "toString(...)");
                            String strReplace$default4 = StringsKt.replace$default(string4, "-", "", false, 4, (Object) null);
                            String title4 = request.getTitle();
                            String source4 = request.getSource();
                            List list10 = (List) objectRef.element;
                            double d4 = doubleRef.element;
                            if (request.getKind() == MotionRequest.Kind.TRIAL_WRITING) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            List listUnmodifiableList16 = Collections.unmodifiableList(new ArrayList(arrayList));
                            Intrinsics.checkNotNullExpressionValue(listUnmodifiableList16, "unmodifiableList(...)");
                            kind = request.getKind();
                            kindArr = new MotionRequest.Kind[3];
                            kindArr[0] = MotionRequest.Kind.JOG;
                            kindArr[1] = MotionRequest.Kind.PEN_UP;
                            kindArr[c] = MotionRequest.Kind.PEN_DOWN;
                            if (CollectionsKt.listOf((Object[]) kindArr).contains(kind)) {
                                kind2 = kind;
                            } else {
                                kind2 = null;
                            }
                            int svipFeatures4 = request.getSvipFeatures();
                            if (safety.getReturnHome()) {
                                z3 = false;
                            } else {
                                z3 = false;
                            }
                            return new MotionPlan(strReplace$default4, title4, source4, machineFrame4, safety, connection, list9, list10, d4, str, str2, z2, null, null, listUnmodifiableList16, kind2, svipFeatures4, z3, 12288, null);
                        case 5:
                            pathDocument = document;
                            int i6 = i3;
                            arrayList = arrayList2;
                            list = listMutableListOf;
                            if (safety.getMode().getLaser()) {
                                Boolean.valueOf(list.add("M5 S0"));
                                z = z6;
                                doubleRef = doubleRef3;
                                objectRef = objectRef3;
                            } else {
                                objectRef = objectRef3;
                                z = z6;
                                doubleRef = doubleRef3;
                                build$move$26$default(safety, objectRef, frame, z, list, i6, doubleRef, null, null, Double.valueOf(safety.getPenUp()), safety.getZFeed(), false, 2432, null);
                                Unit unit5 = Unit.INSTANCE;
                            }
                            build$move$26$default(safety, objectRef, frame, z, list, i6, doubleRef, Double.valueOf(safety.getWritingOriginX()), Double.valueOf(safety.getWritingOriginY()), null, safety.getTravelFeed(), safety.getMode().getLaser(), 512, null);
                            Unit unit6 = Unit.INSTANCE;
                            c = 2;
                            if (z) {
                                break;
                            }
                            pathDocument2 = pathDocument;
                            if (pathDocument2 != null) {
                                String strJoinToString$default5 = CollectionsKt.joinToString$default(pathDocument2.outputPage(request.getPage()), "|", null, null, 0, null, new Function1() { // from class: com.example.xie.workbench.machine.MotionPlan$Companion$$ExternalSyntheticLambda2
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return MotionPlan.Companion.build$lambda$61$lambda$60((PenStroke) obj);
                                    }
                                }, 30, null);
                                WritePermitVerifier.Companion companion5 = WritePermitVerifier.INSTANCE;
                                byte[] bytes5 = strJoinToString$default5.getBytes(Charsets.UTF_8);
                                Intrinsics.checkNotNullExpressionValue(bytes5, "getBytes(...)");
                                strHash = companion5.hash(bytes5);
                            } else {
                                strHash = null;
                            }
                            if (strHash == null) {
                                str = "";
                            } else {
                                str = strHash;
                            }
                            if (pathDocument2 != null) {
                                sourceTextSha256 = pathDocument2.getSourceTextSha256();
                            } else {
                                sourceTextSha256 = null;
                            }
                            if (sourceTextSha256 == null) {
                                str2 = "";
                            } else {
                                str2 = sourceTextSha256;
                            }
                            List list11 = list;
                            List listUnmodifiableList17 = Collections.unmodifiableList(new ArrayList(frame.getMachine()));
                            Intrinsics.checkNotNullExpressionValue(listUnmodifiableList17, "unmodifiableList(...)");
                            List listUnmodifiableList18 = Collections.unmodifiableList(new ArrayList(frame.getWork()));
                            Intrinsics.checkNotNullExpressionValue(listUnmodifiableList18, "unmodifiableList(...)");
                            List listUnmodifiableList19 = Collections.unmodifiableList(new ArrayList(frame.getOffset()));
                            Intrinsics.checkNotNullExpressionValue(listUnmodifiableList19, "unmodifiableList(...)");
                            MachineFrame machineFrame5 = new MachineFrame(listUnmodifiableList17, listUnmodifiableList18, listUnmodifiableList19, frame.getCoordinateReportInches());
                            String string5 = UUID.randomUUID().toString();
                            Intrinsics.checkNotNullExpressionValue(string5, "toString(...)");
                            String strReplace$default5 = StringsKt.replace$default(string5, "-", "", false, 4, (Object) null);
                            String title5 = request.getTitle();
                            String source5 = request.getSource();
                            List list12 = (List) objectRef.element;
                            double d5 = doubleRef.element;
                            if (request.getKind() == MotionRequest.Kind.TRIAL_WRITING) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            List listUnmodifiableList110 = Collections.unmodifiableList(new ArrayList(arrayList));
                            Intrinsics.checkNotNullExpressionValue(listUnmodifiableList110, "unmodifiableList(...)");
                            kind = request.getKind();
                            kindArr = new MotionRequest.Kind[3];
                            kindArr[0] = MotionRequest.Kind.JOG;
                            kindArr[1] = MotionRequest.Kind.PEN_UP;
                            kindArr[c] = MotionRequest.Kind.PEN_DOWN;
                            if (CollectionsKt.listOf((Object[]) kindArr).contains(kind)) {
                                kind2 = kind;
                            } else {
                                kind2 = null;
                            }
                            int svipFeatures5 = request.getSvipFeatures();
                            if (safety.getReturnHome()) {
                                z3 = false;
                            } else {
                                z3 = false;
                            }
                            return new MotionPlan(strReplace$default5, title5, source5, machineFrame5, safety, connection, list11, list12, d5, str, str2, z2, null, null, listUnmodifiableList110, kind2, svipFeatures5, z3, 12288, null);
                        case 6:
                        case 7:
                        case 8:
                            if (document != null) {
                                List<PenStroke> listOutputPage = document.outputPage(request2.getPage());
                                if (Math.abs(document.getPaperWidthMm()) > Float.MAX_VALUE || Math.abs(document.getPaperHeightMm()) > Float.MAX_VALUE || document.getPaperWidthMm() <= 0.0f || document.getPaperHeightMm() <= 0.0f) {
                                    throw new IllegalArgumentException("Failed requirement.".toString());
                                }
                                if (listOutputPage.isEmpty()) {
                                    throw new IllegalArgumentException("没有可输出的书写轨迹".toString());
                                }
                                List<PenStroke> list13 = listOutputPage;
                                if (!(list13 instanceof Collection) || !list13.isEmpty()) {
                                    Iterator<T> it2 = list13.iterator();
                                    while (it2.hasNext()) {
                                        if (((PenStroke) it2.next()).getPoints().size() < 2) {
                                            throw new IllegalArgumentException("笔画轨迹不完整，请重新生成预览".toString());
                                        }
                                    }
                                }
                                ArrayList arrayList4 = new ArrayList();
                                Iterator<T> it3 = list13.iterator();
                                while (it3.hasNext()) {
                                    CollectionsKt.addAll(arrayList4, ((PenStroke) it3.next()).getPoints());
                                    c2 = c2;
                                }
                                char c3 = c2;
                                ArrayList<PenPoint> arrayList5 = arrayList4;
                                if (!(arrayList5 instanceof Collection) || !arrayList5.isEmpty()) {
                                    for (PenPoint penPoint : arrayList5) {
                                        if (Math.abs(penPoint.getX()) > Float.MAX_VALUE || Math.abs(penPoint.getY()) > Float.MAX_VALUE) {
                                            throw new IllegalArgumentException("笔画坐标无效，请重新生成预览".toString());
                                        }
                                    }
                                }
                                Pair[] pairArr = new Pair[4];
                                float viewportLeftMm = document.getViewportLeftMm();
                                Iterator it4 = arrayList5.iterator();
                                if (!it4.hasNext()) {
                                    throw new NoSuchElementException();
                                }
                                float x = ((PenPoint) it4.next()).getX();
                                while (it4.hasNext()) {
                                    x = Math.min(x, ((PenPoint) it4.next()).getX());
                                    objArr3 = objArr3;
                                }
                                Object[] objArr4 = objArr3;
                                pairArr[r8] = TuplesKt.m451to("左", Float.valueOf(viewportLeftMm - x));
                                Iterator it5 = arrayList5.iterator();
                                if (!it5.hasNext()) {
                                    throw new NoSuchElementException();
                                }
                                float x2 = ((PenPoint) it5.next()).getX();
                                while (it5.hasNext()) {
                                    x2 = Math.max(x2, ((PenPoint) it5.next()).getX());
                                }
                                pairArr[objArr4 == true ? 1 : 0] = TuplesKt.m451to("右", Float.valueOf(x2 - (document.getViewportLeftMm() + document.getPaperWidthMm())));
                                float viewportTopMm = document.getViewportTopMm();
                                Iterator it6 = arrayList5.iterator();
                                if (!it6.hasNext()) {
                                    throw new NoSuchElementException();
                                }
                                float y = ((PenPoint) it6.next()).getY();
                                while (it6.hasNext()) {
                                    y = Math.min(y, ((PenPoint) it6.next()).getY());
                                    viewportTopMm = viewportTopMm;
                                }
                                pairArr[c3] = TuplesKt.m451to("上", Float.valueOf(viewportTopMm - y));
                                Iterator it7 = arrayList5.iterator();
                                if (!it7.hasNext()) {
                                    throw new NoSuchElementException();
                                }
                                float y2 = ((PenPoint) it7.next()).getY();
                                while (it7.hasNext()) {
                                    y2 = Math.max(y2, ((PenPoint) it7.next()).getY());
                                }
                                pairArr[3] = TuplesKt.m451to("下", Float.valueOf(y2 - (document.getViewportTopMm() + document.getPaperHeightMm())));
                                Iterator it8 = CollectionsKt.listOf((Object[]) pairArr).iterator();
                                if (!it8.hasNext()) {
                                    throw new NoSuchElementException();
                                }
                                Object next = it8.next();
                                if (it8.hasNext()) {
                                    float fFloatValue = ((Number) ((Pair) next).getSecond()).floatValue();
                                    while (true) {
                                        Object next2 = it8.next();
                                        Iterator it9 = it8;
                                        float fFloatValue2 = ((Number) ((Pair) next2).getSecond()).floatValue();
                                        if (Float.compare(fFloatValue, fFloatValue2) < 0) {
                                            fFloatValue = fFloatValue2;
                                            next = next2;
                                        }
                                        if (it9.hasNext()) {
                                            request2 = request;
                                            frame2 = frame;
                                            it8 = it9;
                                        }
                                    }
                                }
                                Pair pair = (Pair) next;
                                if (((Number) pair.getSecond()).floatValue() > 0.001f) {
                                    throw new IllegalArgumentException(("第" + (request.getPage() + 1) + "页笔画超出纸张" + pair.getFirst() + "边界 " + MotionPlan.INSTANCE.format(((Number) pair.getSecond()).floatValue()) + " mm，请调整字号、缩进或页面参数").toString());
                                }
                                if (objArr2 == false && !zContains) {
                                    long size = 0;
                                    for (Iterator it10 = list13.iterator(); it10.hasNext(); it10 = it10) {
                                        size += (long) ((PenStroke) it10.next()).getPoints().size();
                                    }
                                    if (size > (safety.getPresetWriting() ? AndroidComposeViewAccessibilityDelegateCompat.ParcelSafeTextLength : 4000)) {
                                        throw new IllegalArgumentException("本页路径点过多，请减少单页文字".toString());
                                    }
                                }
                                if (!document.getWarnings().isEmpty()) {
                                    throw new IllegalArgumentException("预览存在未处理警告".toString());
                                }
                                Pair<Double, Double> pairPaperSize = WritingProfileKt.paperSize(request2, document);
                                PathDocument pathDocument3 = document;
                                Function2<Double, Double, Pair<Double, Double>> function2OutputTransform$app = safety.getCoordinates().outputTransform$app(pathDocument3, request2.getPage(), pairPaperSize.component1().doubleValue(), pairPaperSize.component2().doubleValue());
                                if (safety.getMode().getLaser()) {
                                    Boolean.valueOf(listMutableListOf.add("M5 S0"));
                                    list2 = listMutableListOf;
                                    objArr = "M5 S0";
                                    i = 10;
                                } else {
                                    int i7 = i3;
                                    objArr = "M5 S0";
                                    i = 10;
                                    build$move$26$default(safety, objectRef3, frame2, z6, listMutableListOf, i7, doubleRef3, null, null, Double.valueOf(safety.getPenUp()), safety.getZFeed(), false, 2432, null);
                                    i3 = i7;
                                    list2 = listMutableListOf;
                                    Unit unit7 = Unit.INSTANCE;
                                }
                                if (request.getKind() != MotionRequest.Kind.BOUNDARY) {
                                    MachineSafety machineSafety = safety;
                                    list = list2;
                                    i2 = i3;
                                    doubleRef2 = doubleRef3;
                                    z4 = z6;
                                    if (request.getKind() == MotionRequest.Kind.WRITING && !machineSafety.getMode().getLaser()) {
                                        listOutputPage = CollectionsKt.sortedWith(list13, new Comparator() { // from class: com.example.xie.workbench.machine.MotionPlan$Companion$build$$inlined$sortedBy$1
                                            /* JADX WARN: Multi-variable type inference failed */
                                            @Override // java.util.Comparator
                                            public final int compare(T t, T t2) {
                                                return ComparisonsKt.compareValues(Integer.valueOf(((PenStroke) t).getColor().ordinal()), Integer.valueOf(((PenStroke) t2).getColor().ordinal()));
                                            }
                                        });
                                    }
                                    Iterator<T> it11 = listOutputPage.iterator();
                                    while (it11.hasNext()) {
                                        Ref.ObjectRef objectRef4 = objectRef3;
                                        List list14 = list;
                                        int i8 = i2;
                                        Ref.DoubleRef doubleRef4 = doubleRef2;
                                        boolean z7 = z4;
                                        ArrayList arrayList6 = arrayList2;
                                        build$drawStroke$default(machineSafety, list14, request, arrayList6, objectRef4, frame, z7, i8, doubleRef4, (PenStroke) it11.next(), new MotionPlan$Companion$build$17$1(function2OutputTransform$app, machineSafety), false, 2048, null);
                                        list = list14;
                                        z4 = z7;
                                        machineSafety = safety;
                                        objectRef3 = objectRef4;
                                        i2 = i8;
                                        doubleRef2 = doubleRef4;
                                        arrayList2 = arrayList6;
                                    }
                                    objectRef2 = objectRef3;
                                } else {
                                    ArrayList arrayList7 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList5, i));
                                    for (PenPoint penPoint2 : arrayList5) {
                                        Function2<Double, Double, Pair<Double, Double>> function2 = function2OutputTransform$app;
                                        arrayList7.add(build$target(function2, safety, penPoint2.getX(), penPoint2.getY()));
                                        function2OutputTransform$app = function2;
                                    }
                                    ArrayList arrayList8 = arrayList7;
                                    Iterator it12 = arrayList8.iterator();
                                    if (!it12.hasNext()) {
                                        throw new NoSuchElementException();
                                    }
                                    double dDoubleValue = ((Number) ((Pair) it12.next()).getFirst()).doubleValue();
                                    while (it12.hasNext()) {
                                        dDoubleValue = Math.min(dDoubleValue, ((Number) ((Pair) it12.next()).getFirst()).doubleValue());
                                    }
                                    Iterator it13 = arrayList8.iterator();
                                    if (!it13.hasNext()) {
                                        throw new NoSuchElementException();
                                    }
                                    double dDoubleValue2 = ((Number) ((Pair) it13.next()).getFirst()).doubleValue();
                                    while (it13.hasNext()) {
                                        dDoubleValue2 = Math.max(dDoubleValue2, ((Number) ((Pair) it13.next()).getFirst()).doubleValue());
                                    }
                                    Iterator it14 = arrayList8.iterator();
                                    if (!it14.hasNext()) {
                                        throw new NoSuchElementException();
                                    }
                                    double dDoubleValue3 = ((Number) ((Pair) it14.next()).getSecond()).doubleValue();
                                    while (it14.hasNext()) {
                                        dDoubleValue3 = Math.min(dDoubleValue3, ((Number) ((Pair) it14.next()).getSecond()).doubleValue());
                                    }
                                    Iterator it15 = arrayList8.iterator();
                                    if (!it15.hasNext()) {
                                        throw new NoSuchElementException();
                                    }
                                    double dDoubleValue4 = ((Number) ((Pair) it15.next()).getSecond()).doubleValue();
                                    while (it15.hasNext()) {
                                        dDoubleValue4 = Math.max(dDoubleValue4, ((Number) ((Pair) it15.next()).getSecond()).doubleValue());
                                        it15 = it15;
                                    }
                                    int i9 = i3;
                                    double d6 = dDoubleValue4;
                                    double d7 = dDoubleValue3;
                                    List list15 = list2;
                                    double d8 = dDoubleValue2;
                                    double d9 = dDoubleValue;
                                    build$move$26$default(safety, objectRef3, frame, z6, list15, i9, doubleRef3, Double.valueOf(dDoubleValue), Double.valueOf(dDoubleValue3), null, safety.getTravelFeed(), safety.getMode().getLaser(), 512, null);
                                    Ref.ObjectRef objectRef5 = objectRef3;
                                    boolean z8 = z6;
                                    List list16 = list15;
                                    int i10 = i9;
                                    Ref.DoubleRef doubleRef5 = doubleRef3;
                                    if (safety.getMode().getLaser()) {
                                        list16.add("M4 S" + safety.getMode().getBoundaryPower());
                                    }
                                    boolean z9 = true;
                                    for (Pair pair2 : CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.m451to(Double.valueOf(d8), Double.valueOf(d7)), TuplesKt.m451to(Double.valueOf(d8), Double.valueOf(d6)), TuplesKt.m451to(Double.valueOf(d9), Double.valueOf(d6)), TuplesKt.m451to(Double.valueOf(d9), Double.valueOf(d7))})) {
                                        List list17 = list16;
                                        int i11 = i10;
                                        Ref.DoubleRef doubleRef6 = doubleRef5;
                                        Ref.ObjectRef objectRef6 = objectRef5;
                                        boolean z10 = z8;
                                        build$move$26$default(safety, objectRef6, frame, z10, list17, i11, doubleRef6, (Double) pair2.getFirst(), (Double) pair2.getSecond(), null, safety.getTravelFeed(), false, 2560, null);
                                        z8 = z10;
                                        objectRef5 = objectRef6;
                                        list16 = list17;
                                        i10 = i11;
                                        doubleRef5 = doubleRef6;
                                        z9 = z9;
                                    }
                                    objectRef2 = objectRef5;
                                    if (safety.getMode().getLaser()) {
                                        list16.add(objArr);
                                    }
                                    List list18 = list16;
                                    int i12 = i10;
                                    Ref.DoubleRef doubleRef7 = doubleRef5;
                                    boolean z11 = z8;
                                    build$move$26$default(safety, objectRef2, frame, z11, list18, i12, doubleRef7, Double.valueOf(safety.getWritingOriginX()), Double.valueOf(safety.getWritingOriginY()), null, safety.getTravelFeed(), safety.getMode().getLaser(), 512, null);
                                    z4 = z11;
                                    list = list18;
                                    i2 = i12;
                                    doubleRef2 = doubleRef7;
                                }
                                pathDocument = pathDocument3;
                                arrayList = arrayList2;
                                if (safety.getReturnHome() && request.getReturnAfterCompletion() && !zContains) {
                                    if (safety.getMode().getLaser()) {
                                        build$move$26$default(safety, objectRef2, frame, z4, list, i2, doubleRef2, Double.valueOf(safety.getWritingOriginX()), Double.valueOf(safety.getWritingOriginY()), null, safety.getTravelFeed(), true, 512, null);
                                    } else {
                                        double penUp = safety.getPenUp();
                                        double penUp2 = safety.getPenUp();
                                        double penDown = safety.getPenDown();
                                        double returnLift = safety.getReturnLift();
                                        if (penUp2 < penDown) {
                                            returnLift = -returnLift;
                                        }
                                        double d10 = penUp + returnLift;
                                        double zFeed = safety.getZFeed();
                                        if (safety.getReturnLift() > 0.0d) {
                                            build$move$26$default(safety, objectRef2, frame, z4, list, i2, doubleRef2, null, null, Double.valueOf(d10), zFeed, false, 2432, null);
                                        }
                                        build$move$26$default(safety, objectRef2, frame, z4, list, i2, doubleRef2, Double.valueOf(safety.getWritingOriginX()), Double.valueOf(safety.getWritingOriginY()), null, safety.getTravelFeed(), false, 2560, null);
                                        if (safety.getReturnLift() > 0.0d) {
                                            build$move$26$default(safety, objectRef2, frame, z4, list, i2, doubleRef2, null, null, Double.valueOf(safety.getPenUp()), zFeed, false, 2432, null);
                                        }
                                    }
                                }
                                Unit unit8 = Unit.INSTANCE;
                                z = z4;
                                doubleRef = doubleRef2;
                                objectRef = objectRef2;
                                c = 2;
                                if (z) {
                                    break;
                                }
                                pathDocument2 = pathDocument;
                                if (pathDocument2 != null) {
                                    String strJoinToString$default6 = CollectionsKt.joinToString$default(pathDocument2.outputPage(request.getPage()), "|", null, null, 0, null, new Function1() { // from class: com.example.xie.workbench.machine.MotionPlan$Companion$$ExternalSyntheticLambda2
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return MotionPlan.Companion.build$lambda$61$lambda$60((PenStroke) obj);
                                        }
                                    }, 30, null);
                                    WritePermitVerifier.Companion companion6 = WritePermitVerifier.INSTANCE;
                                    byte[] bytes6 = strJoinToString$default6.getBytes(Charsets.UTF_8);
                                    Intrinsics.checkNotNullExpressionValue(bytes6, "getBytes(...)");
                                    strHash = companion6.hash(bytes6);
                                } else {
                                    strHash = null;
                                }
                                if (strHash == null) {
                                    str = "";
                                } else {
                                    str = strHash;
                                }
                                if (pathDocument2 != null) {
                                    sourceTextSha256 = pathDocument2.getSourceTextSha256();
                                } else {
                                    sourceTextSha256 = null;
                                }
                                if (sourceTextSha256 == null) {
                                    str2 = "";
                                } else {
                                    str2 = sourceTextSha256;
                                }
                                List list19 = list;
                                List listUnmodifiableList111 = Collections.unmodifiableList(new ArrayList(frame.getMachine()));
                                Intrinsics.checkNotNullExpressionValue(listUnmodifiableList111, "unmodifiableList(...)");
                                List listUnmodifiableList112 = Collections.unmodifiableList(new ArrayList(frame.getWork()));
                                Intrinsics.checkNotNullExpressionValue(listUnmodifiableList112, "unmodifiableList(...)");
                                List listUnmodifiableList113 = Collections.unmodifiableList(new ArrayList(frame.getOffset()));
                                Intrinsics.checkNotNullExpressionValue(listUnmodifiableList113, "unmodifiableList(...)");
                                MachineFrame machineFrame6 = new MachineFrame(listUnmodifiableList111, listUnmodifiableList112, listUnmodifiableList113, frame.getCoordinateReportInches());
                                String string6 = UUID.randomUUID().toString();
                                Intrinsics.checkNotNullExpressionValue(string6, "toString(...)");
                                String strReplace$default6 = StringsKt.replace$default(string6, "-", "", false, 4, (Object) null);
                                String title6 = request.getTitle();
                                String source6 = request.getSource();
                                List list110 = (List) objectRef.element;
                                double d11 = doubleRef.element;
                                if (request.getKind() == MotionRequest.Kind.TRIAL_WRITING) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                List listUnmodifiableList114 = Collections.unmodifiableList(new ArrayList(arrayList));
                                Intrinsics.checkNotNullExpressionValue(listUnmodifiableList114, "unmodifiableList(...)");
                                kind = request.getKind();
                                kindArr = new MotionRequest.Kind[3];
                                kindArr[0] = MotionRequest.Kind.JOG;
                                kindArr[1] = MotionRequest.Kind.PEN_UP;
                                kindArr[c] = MotionRequest.Kind.PEN_DOWN;
                                if (CollectionsKt.listOf((Object[]) kindArr).contains(kind)) {
                                    kind2 = kind;
                                } else {
                                    kind2 = null;
                                }
                                int svipFeatures6 = request.getSvipFeatures();
                                if (safety.getReturnHome()) {
                                    z3 = false;
                                } else {
                                    z3 = false;
                                }
                                return new MotionPlan(strReplace$default6, title6, source6, machineFrame6, safety, connection, list19, list110, d11, str, str2, z2, null, null, listUnmodifiableList114, kind2, svipFeatures6, z3, 12288, null);
                            }
                            throw new IllegalStateException("没有真实预览路径".toString());
                        default:
                            throw new NoWhenBranchMatchedException();
                    }
                }
            }
            throw new IllegalArgumentException("Failed requirement.".toString());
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

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r12v10 */
        /* JADX WARN: Type inference failed for: r7v11, types: [T, java.util.List] */
        /* JADX WARN: Type inference failed for: r7v15 */
        /* JADX WARN: Type inference failed for: r7v16 */
        private static final void build$move$26(MachineSafety machineSafety, Ref.ObjectRef<List<Double>> objectRef, MachineFrame machineFrame, boolean z, List<String> list, int i, Ref.DoubleRef doubleRef, Double d, Double d2, Double d3, double d4, boolean z2) {
            List list2;
            List list3;
            ?? r7;
            if (machineSafety.getMode().getLaser() && d3 != null) {
                throw new IllegalArgumentException("激光任务不能移动Z轴".toString());
            }
            Double[] dArr = new Double[3];
            dArr[0] = Double.valueOf(build$move$26$rounded(d != null ? d.doubleValue() : objectRef.element.get(0).doubleValue()));
            dArr[1] = Double.valueOf(build$move$26$rounded(d2 != null ? d2.doubleValue() : objectRef.element.get(1).doubleValue()));
            dArr[2] = Double.valueOf(build$move$26$rounded(d3 != null ? d3.doubleValue() : objectRef.element.get(2).doubleValue()));
            List listListOf = CollectionsKt.listOf((Object[]) dArr);
            List list4 = listListOf;
            List<Double> offset = machineFrame.getOffset();
            Iterator it = list4.iterator();
            Iterator it2 = offset.iterator();
            int i2 = 10;
            ArrayList arrayList = new ArrayList(Math.min(CollectionsKt.collectionSizeOrDefault(list4, 10), CollectionsKt.collectionSizeOrDefault(offset, 10)));
            while (it.hasNext() && it2.hasNext()) {
                arrayList.add(Double.valueOf(((Number) it.next()).doubleValue() + ((Number) it2.next()).doubleValue()));
            }
            if (!machineSafety.contains(arrayList)) {
                throw new IllegalArgumentException("路径超出安全行程，已拒绝生成任务".toString());
            }
            double d5 = 0.0d;
            for (Pair pair : CollectionsKt.zip(list4, objectRef.element)) {
                double dDoubleValue = ((Number) pair.component1()).doubleValue() - ((Number) pair.component2()).doubleValue();
                d5 += dDoubleValue * dDoubleValue;
            }
            double dSqrt = Math.sqrt(d5);
            if (!z && !machineSafety.getDirectManual() && dSqrt > 50.0d) {
                throw new IllegalArgumentException("单次位移超过50mm，请先将笔安全移到纸张起点附近".toString());
            }
            int iCoerceAtLeast = (z || machineSafety.getDirectManual()) ? RangesKt.coerceAtLeast((int) Math.ceil(dSqrt / Math.min(50.0d, d4 / 30.0d)), 1) : 1;
            Object obj = "路径超出安全行程，已拒绝生成任务";
            if (((long) list.size()) + ((long) iCoerceAtLeast) > i) {
                throw new IllegalArgumentException("任务指令过多，请检查字体轨迹和机器速度".toString());
            }
            List<Double> list5 = objectRef.element;
            if (1 > iCoerceAtLeast) {
                return;
            }
            int i3 = 1;
            List list6 = listListOf;
            while (true) {
                if (i3 == iCoerceAtLeast) {
                    List list7 = list6;
                    list2 = list7;
                    list3 = list4;
                    r7 = list7;
                } else {
                    List<Double> list8 = list5;
                    Iterator it3 = list8.iterator();
                    list2 = list6;
                    list3 = list4;
                    ArrayList arrayList2 = new ArrayList(Math.min(CollectionsKt.collectionSizeOrDefault(list8, i2), CollectionsKt.collectionSizeOrDefault(list3, i2)));
                    for (Iterator it4 = list4.iterator(); it3.hasNext() && it4.hasNext(); it4 = it4) {
                        Object next = it3.next();
                        double dDoubleValue2 = ((Number) it4.next()).doubleValue();
                        double dDoubleValue3 = ((Number) next).doubleValue();
                        arrayList2.add(Double.valueOf(build$move$26$rounded(dDoubleValue3 + (((dDoubleValue2 - dDoubleValue3) * ((double) i3)) / ((double) iCoerceAtLeast)))));
                    }
                    r7 = arrayList2;
                }
                Iterable iterable = (Iterable) r7;
                List<Double> offset2 = machineFrame.getOffset();
                Iterator it5 = iterable.iterator();
                Iterator it6 = offset2.iterator();
                list4 = list3;
                Object obj2 = obj;
                ArrayList arrayList3 = new ArrayList(Math.min(CollectionsKt.collectionSizeOrDefault(iterable, 10), CollectionsKt.collectionSizeOrDefault(offset2, 10)));
                while (it5.hasNext() && it6.hasNext()) {
                    arrayList3.add(Double.valueOf(((Number) it5.next()).doubleValue() + ((Number) it6.next()).doubleValue()));
                }
                if (!machineSafety.contains(arrayList3)) {
                    throw new IllegalArgumentException(obj2.toString());
                }
                StringBuilder sb = new StringBuilder(z2 ? "G0" : "G1");
                if (d != null) {
                    sb.append(" X" + MotionPlan.INSTANCE.format(((Number) r7.get(0)).doubleValue()));
                }
                if (d2 != null) {
                    sb.append(" Y" + MotionPlan.INSTANCE.format(((Number) r7.get(1)).doubleValue()));
                }
                if (d3 != null) {
                    sb.append(" Z" + MotionPlan.INSTANCE.format(((Number) r7.get(2)).doubleValue()));
                }
                sb.append(" F" + MotionPlan.INSTANCE.format(d4));
                list.add(sb.toString());
                double d6 = doubleRef.element;
                double d7 = 0.0d;
                for (Pair pair2 : CollectionsKt.zip(iterable, objectRef.element)) {
                    double dDoubleValue4 = ((Number) pair2.component1()).doubleValue() - ((Number) pair2.component2()).doubleValue();
                    d7 += dDoubleValue4 * dDoubleValue4;
                }
                doubleRef.element = d6 + ((Math.sqrt(d7) / d4) * 60.0d);
                objectRef.element = r7;
                if (i3 == iCoerceAtLeast) {
                    return;
                }
                i3++;
                i2 = 10;
                list6 = list2;
                obj = obj2;
            }
        }

        private static final double build$move$26$rounded(double d) {
            return Double.parseDouble(MotionPlan.INSTANCE.format(d));
        }

        static /* synthetic */ void build$drawStroke$default(MachineSafety machineSafety, List list, MotionRequest motionRequest, List list2, Ref.ObjectRef objectRef, MachineFrame machineFrame, boolean z, int i, Ref.DoubleRef doubleRef, PenStroke penStroke, Function2 function2, boolean z2, int i2, Object obj) {
            build$drawStroke(machineSafety, list, motionRequest, list2, objectRef, machineFrame, z, i, doubleRef, penStroke, function2, (i2 & 2048) != 0 ? true : z2);
        }

        /* JADX WARN: Failed to calculate best type for var: r0v10 ??
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v10 ??, new type: java.util.List
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
        Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
        	... 7 more
         */
        /* JADX WARN: Failed to calculate best type for var: r0v11 ??
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v11 ??, new type: java.util.List
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
        Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
        	... 7 more
         */
        /* JADX WARN: Failed to calculate best type for var: r0v12 ??
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v12 ??, new type: java.util.List
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
        Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
        	... 7 more
         */
        /* JADX WARN: Failed to calculate best type for var: r0v27 ??
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v27 ??, new type: java.util.List
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
        Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
        	... 7 more
         */
        /* JADX WARN: Failed to calculate best type for var: r0v28 ??
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v28 ??, new type: java.util.List
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
        Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
        	... 7 more
         */
        /* JADX WARN: Failed to calculate best type for var: r0v9 ??
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v9 ??, new type: java.util.List
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
        Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
        	... 7 more
         */
        /* JADX WARN: Failed to calculate best type for var: r18v2 ??
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r18v2 ??, new type: int
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
        Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
        	... 7 more
         */
        /* JADX WARN: Failed to calculate best type for var: r5v13 ??
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v13 ??, new type: int
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
        Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
        	... 7 more
         */
        /* JADX WARN: Failed to calculate best type for var: r5v4 ??
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v4 ??, new type: int
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
        Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
        	... 7 more
         */
        /* JADX WARN: Failed to calculate best type for var: r5v5 ??
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v5 ??, new type: int
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
        Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
        	... 7 more
         */
        /*  JADX ERROR: Types fix failed
            jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r23v0 ??, new type: boolean
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
            	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
            	... 5 more
            */
        private static final void build$drawStroke(com.example.xie.workbench.machine.MachineSafety r39, java.util.List<java.lang.String> r40, com.example.xie.workbench.machine.MotionRequest r41, java.util.List<com.example.xie.workbench.machine.PenColorStop> r42, kotlin.jvm.internal.Ref.ObjectRef<java.util.List<java.lang.Double>> r43, com.example.xie.workbench.machine.MachineFrame r44, boolean r45, int r46, kotlin.jvm.internal.Ref.DoubleRef r47, com.example.xie.workbench.writing.PenStroke r48, kotlin.jvm.functions.Function2<? super java.lang.Double, ? super java.lang.Double, kotlin.Pair<java.lang.Double, java.lang.Double>> r49, boolean r50) {
            /*
                Method dump skipped, instruction units count: 1113
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.MotionPlan.Companion.build$drawStroke(com.example.xie.workbench.machine.MachineSafety, java.util.List, com.example.xie.workbench.machine.MotionRequest, java.util.List, kotlin.jvm.internal.Ref$ObjectRef, com.example.xie.workbench.machine.MachineFrame, boolean, int, kotlin.jvm.internal.Ref$DoubleRef, com.example.xie.workbench.writing.PenStroke, kotlin.jvm.functions.Function2, boolean):void");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Pair<Double, Double> build$target(Function2<? super Double, ? super Double, Pair<Double, Double>> function2, MachineSafety machineSafety, double d, double d2) {
            Pair<Double, Double> pairInvoke = function2.invoke(Double.valueOf(d), Double.valueOf(d2));
            return TuplesKt.m451to(Double.valueOf(pairInvoke.getFirst().doubleValue() + machineSafety.getWritingOriginX()), Double.valueOf(pairInvoke.getSecond().doubleValue() + machineSafety.getWritingOriginY()));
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
