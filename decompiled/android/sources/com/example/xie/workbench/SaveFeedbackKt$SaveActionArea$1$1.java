package com.example.xie.workbench;

import androidx.compose.p000ui.platform.AccessibilityManager;
import androidx.compose.runtime.MutableState;
import com.example.xie.workbench.SaveFeedbackState;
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

/* compiled from: SaveFeedback.kt */
@Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.SaveFeedbackKt$SaveActionArea$1$1", m455f = "SaveFeedback.kt", m456i = {0}, m457l = {51}, m458m = "invokeSuspend", m459n = {"duration"}, m460s = {"J$0"})
/* loaded from: classes2.dex */
final class SaveFeedbackKt$SaveActionArea$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ AccessibilityManager $accessibility;
    final /* synthetic */ SaveFeedbackState.Notice $notice;
    final /* synthetic */ MutableState<SaveFeedbackState.Notice> $shown$delegate;
    final /* synthetic */ MutableState<Boolean> $visible$delegate;
    long J$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SaveFeedbackKt$SaveActionArea$1$1(SaveFeedbackState.Notice notice, AccessibilityManager accessibilityManager, MutableState<Boolean> mutableState, MutableState<SaveFeedbackState.Notice> mutableState2, Continuation<? super SaveFeedbackKt$SaveActionArea$1$1> continuation) {
        super(2, continuation);
        this.$notice = notice;
        this.$accessibility = accessibilityManager;
        this.$visible$delegate = mutableState;
        this.$shown$delegate = mutableState2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SaveFeedbackKt$SaveActionArea$1$1(this.$notice, this.$accessibility, this.$visible$delegate, this.$shown$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SaveFeedbackKt$SaveActionArea$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            SaveFeedbackKt.SaveActionArea$lambda$5(this.$visible$delegate, this.$notice != null);
            SaveFeedbackState.Notice notice = this.$notice;
            if (notice != null) {
                this.$shown$delegate.setValue(notice);
                long j = this.$notice.getSaved() ? 1800L : 2600L;
                AccessibilityManager accessibilityManager = this.$accessibility;
                long calculateRecommendedTimeoutMillis$default = accessibilityManager != null ? AccessibilityManager.calculateRecommendedTimeoutMillis$default(accessibilityManager, j, false, true, false, 10, null) : j;
                this.J$0 = j;
                this.label = 1;
                if (DelayKt.delay(calculateRecommendedTimeoutMillis$default, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        SaveFeedbackKt.SaveActionArea$lambda$5(this.$visible$delegate, false);
        return Unit.INSTANCE;
    }
}
