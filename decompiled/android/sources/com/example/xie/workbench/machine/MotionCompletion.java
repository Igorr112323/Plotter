package com.example.xie.workbench.machine;

import androidx.core.app.NotificationCompat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: MotionCompletion.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0006\u0010\u0012\u001a\u00020\tJ\u000e\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0015R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, m444d2 = {"Lcom/example/xie/workbench/machine/MotionCompletion;", "", "plan", "Lcom/example/xie/workbench/machine/MotionPlan;", "singleIdleSample", "", "reportMismatch", "Lkotlin/Function1;", "", "", "<init>", "(Lcom/example/xie/workbench/machine/MotionPlan;ZLkotlin/jvm/functions/Function1;)V", "confirmedOffset", "idleSamples", "", "expectedMachine", "", "", "reset", "observe", NotificationCompat.CATEGORY_STATUS, "Lcom/example/xie/workbench/machine/GrblStatus;", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final class MotionCompletion {
    public static final int $stable = 8;
    private boolean confirmedOffset;
    private final List<Double> expectedMachine;
    private int idleSamples;
    private final MotionPlan plan;
    private final Function1<String, Unit> reportMismatch;
    private final boolean singleIdleSample;

    /* JADX WARN: Multi-variable type inference failed */
    public MotionCompletion(MotionPlan plan, boolean z, Function1<? super String, Unit> reportMismatch) {
        Intrinsics.checkNotNullParameter(plan, "plan");
        Intrinsics.checkNotNullParameter(reportMismatch, "reportMismatch");
        this.plan = plan;
        this.singleIdleSample = z;
        this.reportMismatch = reportMismatch;
        if (z && !plan.isDirectControl()) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        List<Double> finalWork = plan.getFinalWork();
        List<Double> offset = plan.getFrame().getOffset();
        Iterator<T> it = finalWork.iterator();
        Iterator<T> it2 = offset.iterator();
        ArrayList arrayList = new ArrayList(Math.min(CollectionsKt.collectionSizeOrDefault(finalWork, 10), CollectionsKt.collectionSizeOrDefault(offset, 10)));
        while (it.hasNext() && it2.hasNext()) {
            Object next = it.next();
            arrayList.add(Double.valueOf(((Number) next).doubleValue() + ((Number) it2.next()).doubleValue()));
        }
        this.expectedMachine = arrayList;
    }

    public /* synthetic */ MotionCompletion(MotionPlan motionPlan, boolean z, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(motionPlan, (i & 2) != 0 ? false : z, (i & 4) != 0 ? new Function1() { // from class: com.example.xie.workbench.machine.MotionCompletion$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MotionCompletion._init_$lambda$0((String) obj);
            }
        } : function1);
    }

    static final Unit _init_$lambda$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public final void reset() {
        this.confirmedOffset = false;
        this.idleSamples = 0;
    }

    public final boolean observe(GrblStatus status) {
        List<Double> workOffset;
        Intrinsics.checkNotNullParameter(status, "status");
        if (status.getInputBlockReason() != null) {
            String inputBlockReason = status.getInputBlockReason();
            Intrinsics.checkNotNull(inputBlockReason);
            throw new IllegalStateException(inputBlockReason.toString());
        }
        if (!CollectionsKt.listOf((Object[]) new String[]{"Idle", "Run", "Hold"}).contains(StringsKt.substringBefore$default(status.getState(), ':', (String) null, 2, (Object) null))) {
            String idleBlockReason = status.getIdleBlockReason();
            if (idleBlockReason == null) {
                idleBlockReason = "控制器异常状态：" + status.getState();
            }
            throw new IllegalStateException(idleBlockReason.toString());
        }
        if (!Intrinsics.areEqual(status.getState(), "Idle")) {
            reset();
            return false;
        }
        MachineFrame machineFrameFromCompleteOrNull = MachineFrame.INSTANCE.fromCompleteOrNull(status, this.plan.getFrame().getCoordinateReportInches());
        if (machineFrameFromCompleteOrNull == null || (workOffset = machineFrameFromCompleteOrNull.getOffset()) == null) {
            workOffset = status.getWorkOffset();
        }
        if (workOffset != null) {
            if (workOffset.size() == 3) {
                List<Pair> listZip = CollectionsKt.zip(workOffset, this.plan.getFrame().getOffset());
                if (!(listZip instanceof Collection) || !listZip.isEmpty()) {
                    for (Pair pair : listZip) {
                        if (Math.abs(((Number) pair.getFirst()).doubleValue() - ((Number) pair.getSecond()).doubleValue()) <= 0.01d) {
                        }
                    }
                }
            }
            throw new IllegalStateException("发送期间坐标偏移改变".toString());
        }
        observe$checkPosition(this, status, status.getWorkPosition(), this.plan.getFinalWork());
        observe$checkPosition(this, status, status.getMachinePosition(), this.expectedMachine);
        if (machineFrameFromCompleteOrNull != null) {
            this.confirmedOffset = true;
        }
        if (this.singleIdleSample && status.getMachinePosition() != null && status.getWorkPosition() == null && status.getWorkOffset() == null && !StringsKt.contains$default((CharSequence) status.getRaw(), (CharSequence) "|WCO:", false, 2, (Object) null) && !StringsKt.contains$default((CharSequence) status.getRaw(), (CharSequence) "|WPos:", false, 2, (Object) null)) {
            this.confirmedOffset = true;
        }
        if (!this.confirmedOffset || (status.getMachinePosition() == null && status.getWorkPosition() == null)) {
            this.idleSamples = 0;
            return false;
        }
        int i = this.idleSamples + 1;
        this.idleSamples = i;
        return i >= (this.singleIdleSample ? 1 : 2);
    }

    private static final void observe$checkPosition(MotionCompletion motionCompletion, GrblStatus grblStatus, List<Double> list, List<Double> list2) {
        if (list != null) {
            if (list.size() == 3) {
                List<Pair> listZip = CollectionsKt.zip(list, list2);
                if ((listZip instanceof Collection) && listZip.isEmpty()) {
                    return;
                }
                for (Pair pair : listZip) {
                    if (Math.abs(((Number) pair.getFirst()).doubleValue() - ((Number) pair.getSecond()).doubleValue()) > 0.06d) {
                    }
                }
                return;
            }
            List<Double> list3 = list;
            List<Double> list4 = list2;
            Iterator<T> it = list3.iterator();
            Iterator<T> it2 = list4.iterator();
            ArrayList arrayList = new ArrayList(Math.min(CollectionsKt.collectionSizeOrDefault(list3, 10), CollectionsKt.collectionSizeOrDefault(list4, 10)));
            while (it.hasNext() && it2.hasNext()) {
                Object next = it.next();
                arrayList.add(MotionPlan.INSTANCE.format(((Number) next).doubleValue() - ((Number) it2.next()).doubleValue()));
            }
            motionCompletion.reportMismatch.invoke("预期XYZ=" + list2 + "，实际XYZ=" + list + "，误差mm=" + arrayList + "；原始=" + grblStatus.getRaw());
            throw new IllegalStateException("控制器最终位置与任务不符，请复制日志检查".toString());
        }
    }
}
