package com.example.xie.workbench;

import androidx.compose.p000ui.platform.AccessibilityManager;
import com.example.xie.workbench.machine.MotionController;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import org.opencv.imgproc.Imgproc;

/* JADX INFO: compiled from: WorkbenchApp.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.WorkbenchAppKt$WorkbenchContent$1$1", m455f = "WorkbenchApp.kt", m456i = {}, m457l = {Imgproc.COLOR_YUV2BGR}, m458m = "invokeSuspend", m459n = {}, m460s = {})
final class WorkbenchAppKt$WorkbenchContent$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ AccessibilityManager $accessibilityManager;
    final /* synthetic */ MotionController $activeMotion;
    final /* synthetic */ MotionController.ResultNotice $result;
    final /* synthetic */ String $stopMessage;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WorkbenchAppKt$WorkbenchContent$1$1(String str, AccessibilityManager accessibilityManager, MotionController motionController, MotionController.ResultNotice resultNotice, Continuation<? super WorkbenchAppKt$WorkbenchContent$1$1> continuation) {
        super(2, continuation);
        this.$stopMessage = str;
        this.$accessibilityManager = accessibilityManager;
        this.$activeMotion = motionController;
        this.$result = resultNotice;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WorkbenchAppKt$WorkbenchContent$1$1(this.$stopMessage, this.$accessibilityManager, this.$activeMotion, this.$result, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((WorkbenchAppKt$WorkbenchContent$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MotionController motionController;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.$stopMessage != null) {
                AccessibilityManager accessibilityManager = this.$accessibilityManager;
                long jCalculateRecommendedTimeoutMillis = accessibilityManager != null ? accessibilityManager.calculateRecommendedTimeoutMillis(4000L, false, true, false) : 4000L;
                this.label = 1;
                if (DelayKt.delay(jCalculateRecommendedTimeoutMillis, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        MotionController motionController2 = this.$activeMotion;
        if ((motionController2 != null ? motionController2.getResultNotice() : null) == this.$result && (motionController = this.$activeMotion) != null) {
            motionController.dismissResultNotice();
        }
        return Unit.INSTANCE;
    }
}
