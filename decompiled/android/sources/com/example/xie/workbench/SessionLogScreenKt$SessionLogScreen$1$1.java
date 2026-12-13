package com.example.xie.workbench;

import android.view.View;
import androidx.compose.runtime.MutableState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;

/* compiled from: SessionLogScreen.kt */
@Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.SessionLogScreenKt$SessionLogScreen$1$1", m455f = "SessionLogScreen.kt", m456i = {0}, m457l = {45}, m458m = "invokeSuspend", m459n = {"$this$LaunchedEffect"}, m460s = {"L$0"})
/* loaded from: classes2.dex */
final class SessionLogScreenKt$SessionLogScreen$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ SessionLogChannel $channel;
    final /* synthetic */ View $hostView;
    final /* synthetic */ SessionLog $log;
    final /* synthetic */ MutableState<String> $selected$delegate;
    final /* synthetic */ MutableState<Boolean> $showDetails$delegate;
    final /* synthetic */ MutableState<SessionLogSnapshot> $snapshot$delegate;
    final /* synthetic */ WorkbenchState $state;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SessionLogScreenKt$SessionLogScreen$1$1(SessionLog sessionLog, View view, WorkbenchState workbenchState, SessionLogChannel sessionLogChannel, MutableState<Boolean> mutableState, MutableState<String> mutableState2, MutableState<SessionLogSnapshot> mutableState3, Continuation<? super SessionLogScreenKt$SessionLogScreen$1$1> continuation) {
        super(2, continuation);
        this.$log = sessionLog;
        this.$hostView = view;
        this.$state = workbenchState;
        this.$channel = sessionLogChannel;
        this.$showDetails$delegate = mutableState;
        this.$selected$delegate = mutableState2;
        this.$snapshot$delegate = mutableState3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SessionLogScreenKt$SessionLogScreen$1$1 sessionLogScreenKt$SessionLogScreen$1$1 = new SessionLogScreenKt$SessionLogScreen$1$1(this.$log, this.$hostView, this.$state, this.$channel, this.$showDetails$delegate, this.$selected$delegate, this.$snapshot$delegate, continuation);
        sessionLogScreenKt$SessionLogScreen$1$1.L$0 = obj;
        return sessionLogScreenKt$SessionLogScreen$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SessionLogScreenKt$SessionLogScreen$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean SessionLogScreen$lambda$1;
        SessionLogSnapshot SessionLogScreen$lambda$8;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0 && i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        while (CoroutineScopeKt.isActive(coroutineScope)) {
            SessionLogScreenKt.SessionLogScreen$lambda$2(this.$showDetails$delegate, this.$log.activeDiagnosticSession$app() != null);
            SessionLogScreen$lambda$1 = SessionLogScreenKt.SessionLogScreen$lambda$1(this.$showDetails$delegate);
            if (!SessionLogScreen$lambda$1) {
                this.$selected$delegate.setValue("OPERATIONS");
            }
            if (this.$hostView.getWindowVisibility() == 0) {
                SessionLogSnapshot snapshot = this.$state.getSessionLog().snapshot(this.$channel);
                long revision = snapshot.getRevision();
                SessionLogScreen$lambda$8 = SessionLogScreenKt.SessionLogScreen$lambda$8(this.$snapshot$delegate);
                if (revision != SessionLogScreen$lambda$8.getRevision()) {
                    this.$snapshot$delegate.setValue(snapshot);
                }
            }
            this.L$0 = coroutineScope;
            this.label = 1;
            if (DelayKt.delay(150L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
