package com.example.xie.workbench;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import com.example.xie.workbench.machine.MachineFrame;
import com.example.xie.workbench.machine.MotionController;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: MachineScreen.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.MachineScreenKt$WritingAreaMeasurementSheet$3$4$1$1", m455f = "MachineScreen.kt", m456i = {}, m457l = {188}, m458m = "invokeSuspend", m459n = {}, m460s = {})
final class MachineScreenKt$WritingAreaMeasurementSheet$3$4$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<String> $message$delegate;
    final /* synthetic */ MotionController $motion;
    final /* synthetic */ SnapshotStateList<Pair<String, MachineFrame>> $recorded;
    final /* synthetic */ MutableState<Boolean> $recording$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MachineScreenKt$WritingAreaMeasurementSheet$3$4$1$1(MotionController motionController, SnapshotStateList<Pair<String, MachineFrame>> snapshotStateList, MutableState<Boolean> mutableState, MutableState<String> mutableState2, Continuation<? super MachineScreenKt$WritingAreaMeasurementSheet$3$4$1$1> continuation) {
        super(2, continuation);
        this.$motion = motionController;
        this.$recorded = snapshotStateList;
        this.$recording$delegate = mutableState;
        this.$message$delegate = mutableState2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MachineScreenKt$WritingAreaMeasurementSheet$3$4$1$1(this.$motion, this.$recorded, this.$recording$delegate, this.$message$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MachineScreenKt$WritingAreaMeasurementSheet$3$4$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            try {
                try {
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        MachineScreenKt.WritingAreaMeasurementSheet$lambda$56(this.$recording$delegate, true);
                        this.label = 1;
                        obj = this.$motion.captureWritingAreaPoint$app(this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    Pair<String, MachineFrame> pair = (Pair) obj;
                    Pair pair2 = (Pair) CollectionsKt.firstOrNull((List) this.$recorded);
                    if (pair2 != null) {
                        if (Intrinsics.areEqual(pair2.getFirst(), pair.getFirst())) {
                            List listZip = CollectionsKt.zip(((MachineFrame) pair2.getSecond()).getOffset(), pair.getSecond().getOffset());
                            if (!(listZip instanceof Collection) || !listZip.isEmpty()) {
                                Iterator it = listZip.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        Pair pair3 = (Pair) it.next();
                                        if (Math.abs(((Number) pair3.component1()).doubleValue() - ((Number) pair3.component2()).doubleValue()) > 0.01d) {
                                        }
                                    }
                                }
                            }
                            this.$recorded.add(pair);
                            this.$message$delegate.setValue("");
                        }
                        this.$recorded.clear();
                        this.$message$delegate.setValue("设备连接或坐标发生变化，请重新测量。");
                    } else {
                        this.$recorded.add(pair);
                        this.$message$delegate.setValue("");
                    }
                } catch (Exception e) {
                    MutableState<String> mutableState = this.$message$delegate;
                    String message = e.getMessage();
                    if (message == null) {
                        message = "无法读取设备坐标";
                    }
                    mutableState.setValue(message);
                }
                MachineScreenKt.WritingAreaMeasurementSheet$lambda$56(this.$recording$delegate, false);
                return Unit.INSTANCE;
            } catch (CancellationException e2) {
                throw e2;
            }
        } catch (Throwable th) {
            MachineScreenKt.WritingAreaMeasurementSheet$lambda$56(this.$recording$delegate, false);
            throw th;
        }
    }
}
