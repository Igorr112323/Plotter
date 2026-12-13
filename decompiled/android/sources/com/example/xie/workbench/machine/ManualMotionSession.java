package com.example.xie.workbench.machine;

import com.example.xie.workbench.machine.MotionRequest;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: ManualMotionSession.kt */
@Metadata(m443d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0001\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB)\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u0005J\u001e\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u0005J\u000e\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u0017J\u000e\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u001dR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001f"}, m444d2 = {"Lcom/example/xie/workbench/machine/ManualMotionSession;", "", "reference", "Lcom/example/xie/workbench/machine/MachineFrame;", "connectionKey", "", "limits", "Lcom/example/xie/workbench/machine/MachineSafety;", "expected", "<init>", "(Lcom/example/xie/workbench/machine/MachineFrame;Ljava/lang/String;Lcom/example/xie/workbench/machine/MachineSafety;Lcom/example/xie/workbench/machine/MachineFrame;)V", "getReference", "()Lcom/example/xie/workbench/machine/MachineFrame;", "getConnectionKey", "()Ljava/lang/String;", "getLimits", "()Lcom/example/xie/workbench/machine/MachineSafety;", "getExpected", "checkFrame", "", "frame", "connection", "plan", "Lcom/example/xie/workbench/machine/MotionPlan;", "request", "Lcom/example/xie/workbench/machine/MotionRequest;", "completed", "withSettings", "settings", "Lcom/example/xie/workbench/machine/MotionSettings;", "Companion", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class ManualMotionSession {
    private final String connectionKey;
    private final MachineFrame expected;
    private final MachineSafety limits;
    private final MachineFrame reference;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public /* synthetic */ ManualMotionSession(MachineFrame machineFrame, String str, MachineSafety machineSafety, MachineFrame machineFrame2, DefaultConstructorMarker defaultConstructorMarker) {
        this(machineFrame, str, machineSafety, machineFrame2);
    }

    private ManualMotionSession(MachineFrame machineFrame, String str, MachineSafety machineSafety, MachineFrame machineFrame2) {
        this.reference = machineFrame;
        this.connectionKey = str;
        this.limits = machineSafety;
        this.expected = machineFrame2;
    }

    public final MachineFrame getReference() {
        return this.reference;
    }

    public final String getConnectionKey() {
        return this.connectionKey;
    }

    public final MachineSafety getLimits() {
        return this.limits;
    }

    public final MachineFrame getExpected() {
        return this.expected;
    }

    public final void checkFrame(MachineFrame frame, String connection) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        Intrinsics.checkNotNullParameter(connection, "connection");
        if (!Intrinsics.areEqual(connection, this.connectionKey) || !MachineFrame.unchanged$default(this.expected, frame, 0.0d, 2, null)) {
            throw new IllegalArgumentException("位置或坐标偏移已改变，请重新启用小步手动并确认现场空间".toString());
        }
        if (!this.limits.contains(frame.getMachine())) {
            throw new IllegalArgumentException("已离开本次确认的小步活动范围".toString());
        }
    }

    public final MotionPlan plan(MotionRequest request, MachineFrame frame, String connection) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(frame, "frame");
        Intrinsics.checkNotNullParameter(connection, "connection");
        checkFrame(frame, connection);
        if (!CollectionsKt.listOf((Object[]) new MotionRequest.Kind[]{MotionRequest.Kind.JOG, MotionRequest.Kind.PEN_UP, MotionRequest.Kind.PEN_DOWN}).contains(request.getKind())) {
            throw new IllegalArgumentException("小步手动不能用于短线或自动书写，请单独设置自动书写参数".toString());
        }
        if (request.getKind() == MotionRequest.Kind.JOG) {
            if (Math.abs(request.getDx()) + Math.abs(request.getDy()) != 1.0d || (request.getDx() != 0.0d && request.getDy() != 0.0d)) {
                throw new IllegalArgumentException("小步手动每次只允许单轴1mm".toString());
            }
            List<Double> machine = frame.getMachine();
            List listOf = CollectionsKt.listOf((Object[]) new Double[]{Double.valueOf(request.getDx()), Double.valueOf(request.getDy()), Double.valueOf(0.0d)});
            Iterator<T> it = machine.iterator();
            Iterator it2 = listOf.iterator();
            ArrayList arrayList = new ArrayList(Math.min(CollectionsKt.collectionSizeOrDefault(machine, 10), CollectionsKt.collectionSizeOrDefault(listOf, 10)));
            while (it.hasNext() && it2.hasNext()) {
                arrayList.add(Double.valueOf(((Number) it.next()).doubleValue() + ((Number) it2.next()).doubleValue()));
            }
            if (!this.limits.contains(arrayList)) {
                throw new IllegalArgumentException("已到本次确认范围边缘（起点前后左右各5mm），请反向点动；需要换位置时先结束并重新确认空间".toString());
            }
        }
        return MotionPlan.INSTANCE.buildManual$app(request, frame, this, connection);
    }

    public final ManualMotionSession completed(MotionPlan plan) {
        Intrinsics.checkNotNullParameter(plan, "plan");
        if (!Intrinsics.areEqual(plan.getSafety(), this.limits) || !Intrinsics.areEqual(plan.getConnectionKey(), this.connectionKey)) {
            throw new IllegalStateException("Check failed.");
        }
        List<Double> finalWork = plan.getFinalWork();
        List<Double> offset = this.reference.getOffset();
        Iterator<T> it = finalWork.iterator();
        Iterator<T> it2 = offset.iterator();
        ArrayList arrayList = new ArrayList(Math.min(CollectionsKt.collectionSizeOrDefault(finalWork, 10), CollectionsKt.collectionSizeOrDefault(offset, 10)));
        while (it.hasNext() && it2.hasNext()) {
            Object next = it.next();
            arrayList.add(Double.valueOf(((Number) next).doubleValue() + ((Number) it2.next()).doubleValue()));
        }
        return new ManualMotionSession(this.reference, this.connectionKey, this.limits, new MachineFrame(arrayList, plan.getFinalWork(), this.reference.getOffset(), this.reference.getCoordinateReportInches()));
    }

    public final ManualMotionSession withSettings(MotionSettings settings) {
        Intrinsics.checkNotNullParameter(settings, "settings");
        settings.validate();
        if (settings.getPenDown() != this.limits.getPenDown()) {
            throw new IllegalArgumentException("落笔高度已改变，请先抬笔并重新启用手动控制".toString());
        }
        return new ManualMotionSession(this.reference, this.connectionKey, MachineSafety.copy$default(this.limits, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, settings.getTravelFeed(), settings.getWriteFeed(), settings.getZFeed(), null, false, false, false, false, false, false, 0.0d, false, 0.0d, 0.0d, 0.0d, 0.0d, null, null, 67107071, null).validate(), this.expected);
    }

    /* compiled from: ManualMotionSession.kt */
    @Metadata(m443d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b¨\u0006\f"}, m444d2 = {"Lcom/example/xie/workbench/machine/ManualMotionSession$Companion;", "", "<init>", "()V", "fromConfirmedReference", "Lcom/example/xie/workbench/machine/ManualMotionSession;", "frame", "Lcom/example/xie/workbench/machine/MachineFrame;", "connection", "", "settings", "Lcom/example/xie/workbench/machine/MotionSettings;", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public static /* synthetic */ ManualMotionSession fromConfirmedReference$default(Companion companion, MachineFrame machineFrame, String str, MotionSettings motionSettings, int i, Object obj) {
            MotionSettings motionSettings2;
            if ((i & 4) != 0) {
                motionSettings2 = new MotionSettings(0.0d, 0.0d, 0.0d, 0.0d, false, 0.0d, 0.0d, null, 255, null);
            } else {
                motionSettings2 = motionSettings;
            }
            return companion.fromConfirmedReference(machineFrame, str, motionSettings2);
        }

        public final ManualMotionSession fromConfirmedReference(MachineFrame frame, String connection, MotionSettings settings) {
            Intrinsics.checkNotNullParameter(frame, "frame");
            Intrinsics.checkNotNullParameter(connection, "connection");
            Intrinsics.checkNotNullParameter(settings, "settings");
            if (StringsKt.isBlank(connection)) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            settings.validate();
            double parseDouble = Double.parseDouble(MotionPlan.INSTANCE.format(frame.getWork().get(2).doubleValue())) + frame.getOffset().get(2).doubleValue();
            double parseDouble2 = Double.parseDouble(MotionPlan.INSTANCE.format(settings.getPenDown())) + frame.getOffset().get(2).doubleValue();
            return new ManualMotionSession(frame, connection, new MachineSafety(frame.getMachine().get(0).doubleValue() - 5.0d, frame.getMachine().get(0).doubleValue() + 5.0d, frame.getMachine().get(1).doubleValue() - 5.0d, frame.getMachine().get(1).doubleValue() + 5.0d, Math.min(frame.getMachine().get(2).doubleValue(), Math.min(parseDouble, parseDouble2)), Math.max(frame.getMachine().get(2).doubleValue(), Math.max(parseDouble, parseDouble2)), frame.getWork().get(2).doubleValue(), settings.getPenDown(), settings.getTravelFeed(), settings.getWriteFeed(), settings.getZFeed(), null, false, false, false, false, false, false, 0.0d, false, 0.0d, 0.0d, 0.0d, 0.0d, null, null, 67106816, null).validate(), frame, null);
        }
    }
}
