package com.example.xie.workbench;

import androidx.compose.runtime.MutableState;
import com.example.xie.workbench.auth.AccountStatus;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: AccountScreens.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.AccountScreensKt$AccountDetailsDialog$1$1", m455f = "AccountScreens.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
final class AccountScreensKt$AccountDetailsDialog$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<Continuation<? super Integer>, Object> $loadRemaining;
    final /* synthetic */ Function1<Continuation<? super AccountStatus>, Object> $loadStatus;
    final /* synthetic */ MutableState<Boolean> $quotaError$delegate;
    final /* synthetic */ MutableState<String> $remaining$delegate;
    final /* synthetic */ MutableState<AccountStatus> $status$delegate;
    final /* synthetic */ MutableState<Boolean> $statusError$delegate;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    AccountScreensKt$AccountDetailsDialog$1$1(MutableState<AccountStatus> mutableState, MutableState<String> mutableState2, MutableState<Boolean> mutableState3, MutableState<Boolean> mutableState4, Function1<? super Continuation<? super AccountStatus>, ? extends Object> function1, Function1<? super Continuation<? super Integer>, ? extends Object> function2, Continuation<? super AccountScreensKt$AccountDetailsDialog$1$1> continuation) {
        super(2, continuation);
        this.$status$delegate = mutableState;
        this.$remaining$delegate = mutableState2;
        this.$statusError$delegate = mutableState3;
        this.$quotaError$delegate = mutableState4;
        this.$loadStatus = function1;
        this.$loadRemaining = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AccountScreensKt$AccountDetailsDialog$1$1 accountScreensKt$AccountDetailsDialog$1$1 = new AccountScreensKt$AccountDetailsDialog$1$1(this.$status$delegate, this.$remaining$delegate, this.$statusError$delegate, this.$quotaError$delegate, this.$loadStatus, this.$loadRemaining, continuation);
        accountScreensKt$AccountDetailsDialog$1$1.L$0 = obj;
        return accountScreensKt$AccountDetailsDialog$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((AccountScreensKt$AccountDetailsDialog$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        this.$status$delegate.setValue(null);
        this.$remaining$delegate.setValue("加载中…");
        AccountScreensKt.AccountDetailsDialog$lambda$8(this.$statusError$delegate, false);
        AccountScreensKt.AccountDetailsDialog$lambda$11(this.$quotaError$delegate, false);
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new C18271(this.$loadStatus, this.$status$delegate, this.$statusError$delegate, null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new C18282(this.$loadRemaining, this.$remaining$delegate, this.$quotaError$delegate, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.example.xie.workbench.AccountScreensKt$AccountDetailsDialog$1$1$1 */
    /* JADX INFO: compiled from: AccountScreens.kt */
    @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.AccountScreensKt$AccountDetailsDialog$1$1$1", m455f = "AccountScreens.kt", m456i = {}, m457l = {28}, m458m = "invokeSuspend", m459n = {}, m460s = {})
    static final class C18271 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<Continuation<? super AccountStatus>, Object> $loadStatus;
        final /* synthetic */ MutableState<AccountStatus> $status$delegate;
        final /* synthetic */ MutableState<Boolean> $statusError$delegate;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C18271(Function1<? super Continuation<? super AccountStatus>, ? extends Object> function1, MutableState<AccountStatus> mutableState, MutableState<Boolean> mutableState2, Continuation<? super C18271> continuation) {
            super(2, continuation);
            this.$loadStatus = function1;
            this.$status$delegate = mutableState;
            this.$statusError$delegate = mutableState2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C18271(this.$loadStatus, this.$status$delegate, this.$statusError$delegate, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C18271) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Exception {
            MutableState<AccountStatus> mutableState;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    MutableState<AccountStatus> mutableState2 = this.$status$delegate;
                    Function1<Continuation<? super AccountStatus>, Object> function1 = this.$loadStatus;
                    this.L$0 = mutableState2;
                    this.label = 1;
                    Object objInvoke = function1.invoke(this);
                    if (objInvoke == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    mutableState = mutableState2;
                    obj = objInvoke;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    mutableState = (MutableState) this.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                mutableState.setValue((AccountStatus) obj);
            } catch (Exception e) {
                if (!(e instanceof CancellationException)) {
                    AccountScreensKt.AccountDetailsDialog$lambda$8(this.$statusError$delegate, true);
                } else {
                    throw e;
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.example.xie.workbench.AccountScreensKt$AccountDetailsDialog$1$1$2 */
    /* JADX INFO: compiled from: AccountScreens.kt */
    @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.AccountScreensKt$AccountDetailsDialog$1$1$2", m455f = "AccountScreens.kt", m456i = {}, m457l = {32}, m458m = "invokeSuspend", m459n = {}, m460s = {})
    static final class C18282 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<Continuation<? super Integer>, Object> $loadRemaining;
        final /* synthetic */ MutableState<Boolean> $quotaError$delegate;
        final /* synthetic */ MutableState<String> $remaining$delegate;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C18282(Function1<? super Continuation<? super Integer>, ? extends Object> function1, MutableState<String> mutableState, MutableState<Boolean> mutableState2, Continuation<? super C18282> continuation) {
            super(2, continuation);
            this.$loadRemaining = function1;
            this.$remaining$delegate = mutableState;
            this.$quotaError$delegate = mutableState2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C18282(this.$loadRemaining, this.$remaining$delegate, this.$quotaError$delegate, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C18282) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Exception {
            MutableState<String> mutableState;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    MutableState<String> mutableState2 = this.$remaining$delegate;
                    Function1<Continuation<? super Integer>, Object> function1 = this.$loadRemaining;
                    this.L$0 = mutableState2;
                    this.label = 1;
                    Object objInvoke = function1.invoke(this);
                    if (objInvoke == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    mutableState = mutableState2;
                    obj = objInvoke;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    mutableState = (MutableState) this.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                mutableState.setValue(String.valueOf(RangesKt.coerceAtLeast(((Number) obj).intValue(), 0)));
            } catch (Exception e) {
                if (e instanceof CancellationException) {
                    throw e;
                }
                this.$remaining$delegate.setValue("获取失败");
                AccountScreensKt.AccountDetailsDialog$lambda$11(this.$quotaError$delegate, true);
            }
            return Unit.INSTANCE;
        }
    }
}
