package com.example.xie.workbench.fonts;

import com.example.xie.workbench.auth.FontCloudClient;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* compiled from: FontWorkspace.kt */
@Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.fonts.FontWorkspace$cancelCapture$1", m455f = "FontWorkspace.kt", m456i = {0, 0, 0}, m457l = {681}, m458m = "invokeSuspend", m459n = {"$this$launch", "$this$invokeSuspend_u24lambda_u240", "$i$a$-runCatching-FontWorkspace$cancelCapture$1$1"}, m460s = {"L$0", "L$1", "I$0"})
/* loaded from: classes2.dex */
final class FontWorkspace$cancelCapture$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ FontCloudClient $api;
    final /* synthetic */ boolean $cursive;
    final /* synthetic */ boolean $formula;
    final /* synthetic */ String $id;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FontWorkspace$cancelCapture$1(boolean z, FontCloudClient fontCloudClient, String str, boolean z2, Continuation<? super FontWorkspace$cancelCapture$1> continuation) {
        super(2, continuation);
        this.$cursive = z;
        this.$api = fontCloudClient;
        this.$id = str;
        this.$formula = z2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        FontWorkspace$cancelCapture$1 fontWorkspace$cancelCapture$1 = new FontWorkspace$cancelCapture$1(this.$cursive, this.$api, this.$id, this.$formula, continuation);
        fontWorkspace$cancelCapture$1.L$0 = obj;
        return fontWorkspace$cancelCapture$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((FontWorkspace$cancelCapture$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                boolean z = this.$cursive;
                FontCloudClient fontCloudClient = this.$api;
                String str = this.$id;
                boolean z2 = this.$formula;
                Result.Companion companion = Result.INSTANCE;
                CoroutineDispatcher io = Dispatchers.getIO();
                FontWorkspace$cancelCapture$1$1$1 fontWorkspace$cancelCapture$1$1$1 = new FontWorkspace$cancelCapture$1$1$1(z, fontCloudClient, str, z2, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                this.L$1 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                this.I$0 = 0;
                this.label = 1;
                if (BuildersKt.withContext(io, fontWorkspace$cancelCapture$1$1$1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            Result.m8696constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m8696constructorimpl(ResultKt.createFailure(th));
        }
        return Unit.INSTANCE;
    }
}
