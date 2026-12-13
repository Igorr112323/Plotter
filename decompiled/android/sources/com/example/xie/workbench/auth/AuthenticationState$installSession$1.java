package com.example.xie.workbench.auth;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.opencv.imgproc.Imgproc;

/* compiled from: AuthenticationState.kt */
@Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.auth.AuthenticationState$installSession$1", m455f = "AuthenticationState.kt", m456i = {0, 1, 1}, m457l = {Imgproc.COLOR_RGBA2YUV_YVYU, Imgproc.COLOR_BGRA2YUV_YVYU}, m458m = "invokeSuspend", m459n = {"$this$launch", "$this$launch", "previous"}, m460s = {"L$0", "L$0", "L$1"})
/* loaded from: classes2.dex */
final class AuthenticationState$installSession$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ AuthorizationClient $api;
    final /* synthetic */ int $epoch;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ AuthenticationState this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AuthenticationState$installSession$1(int i, AuthenticationState authenticationState, AuthorizationClient authorizationClient, Continuation<? super AuthenticationState$installSession$1> continuation) {
        super(2, continuation);
        this.$epoch = i;
        this.this$0 = authenticationState;
        this.$api = authorizationClient;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AuthenticationState$installSession$1 authenticationState$installSession$1 = new AuthenticationState$installSession$1(this.$epoch, this.this$0, this.$api, continuation);
        authenticationState$installSession$1.L$0 = obj;
        return authenticationState$installSession$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((AuthenticationState$installSession$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x004c, code lost:
    
        if (kotlinx.coroutines.DelayKt.delay(25000, r8) == r1) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0079, code lost:
    
        if (r9 == r1) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x007b, code lost:
    
        return r1;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0033  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0079 -> B:8:0x007c). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            Method dump skipped, instructions count: 239
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.auth.AuthenticationState$installSession$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
