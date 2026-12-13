package com.example.xie.workbench.auth;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: AuthenticationState.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.auth.AuthenticationState$discardPdfPickerSession$1", m455f = "AuthenticationState.kt", m456i = {0}, m457l = {123}, m458m = "invokeSuspend", m459n = {"$this$launch"}, m460s = {"L$0"})
final class AuthenticationState$discardPdfPickerSession$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Job $recovery;
    final /* synthetic */ String $reference;
    final /* synthetic */ PdfPickerSessionStore $store;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AuthenticationState$discardPdfPickerSession$1(Job job, PdfPickerSessionStore pdfPickerSessionStore, String str, Continuation<? super AuthenticationState$discardPdfPickerSession$1> continuation) {
        super(2, continuation);
        this.$recovery = job;
        this.$store = pdfPickerSessionStore;
        this.$reference = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AuthenticationState$discardPdfPickerSession$1 authenticationState$discardPdfPickerSession$1 = new AuthenticationState$discardPdfPickerSession$1(this.$recovery, this.$store, this.$reference, continuation);
        authenticationState$discardPdfPickerSession$1.L$0 = obj;
        return authenticationState$discardPdfPickerSession$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((AuthenticationState$discardPdfPickerSession$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Job job = this.$recovery;
            if (job != null) {
                this.L$0 = coroutineScope;
                this.label = 1;
                if (job.join(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        PdfPickerSessionStore pdfPickerSessionStore = this.$store;
        String str = this.$reference;
        try {
            Result.Companion companion = Result.INSTANCE;
            pdfPickerSessionStore.discard(str);
            Result.m8696constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m8696constructorimpl(ResultKt.createFailure(th));
        }
        return Unit.INSTANCE;
    }
}
