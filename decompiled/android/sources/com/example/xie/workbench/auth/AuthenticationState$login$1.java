package com.example.xie.workbench.auth;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: AuthenticationState.kt */
@Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.auth.AuthenticationState$login$1", m455f = "AuthenticationState.kt", m456i = {0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4}, m457l = {135, 143, 143, 143, 143}, m458m = "invokeSuspend", m459n = {"$this$launch", "received", "installed", "$this$launch", "received", "orphan", "installed", "$i$a$-let-AuthenticationState$login$1$1", "$this$launch", "received", "orphan", "installed", "$i$a$-let-AuthenticationState$login$1$1", "$this$launch", "received", "orphan", "installed", "$i$a$-let-AuthenticationState$login$1$1", "$this$launch", "received", "orphan", "installed", "$i$a$-let-AuthenticationState$login$1$1"}, m460s = {"L$0", "L$1", "I$0", "L$0", "L$1", "L$4", "I$0", "I$1", "L$0", "L$1", "L$2", "I$0", "I$1", "L$0", "L$1", "L$2", "I$0", "I$1", "L$0", "L$1", "L$3", "I$0", "I$1"})
/* loaded from: classes2.dex */
final class AuthenticationState$login$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ AuthorizationClient $api;
    final /* synthetic */ int $current;
    final /* synthetic */ Function0<Unit> $onSuccess;
    final /* synthetic */ String $password;
    final /* synthetic */ boolean $replaceOtherSessions;
    final /* synthetic */ String $username;
    int I$0;
    int I$1;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    final /* synthetic */ AuthenticationState this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AuthenticationState$login$1(int i, AuthenticationState authenticationState, AuthorizationClient authorizationClient, Function0<Unit> function0, String str, String str2, boolean z, Continuation<? super AuthenticationState$login$1> continuation) {
        super(2, continuation);
        this.$current = i;
        this.this$0 = authenticationState;
        this.$api = authorizationClient;
        this.$onSuccess = function0;
        this.$username = str;
        this.$password = str2;
        this.$replaceOtherSessions = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AuthenticationState$login$1 authenticationState$login$1 = new AuthenticationState$login$1(this.$current, this.this$0, this.$api, this.$onSuccess, this.$username, this.$password, this.$replaceOtherSessions, continuation);
        authenticationState$login$1.L$0 = obj;
        return authenticationState$login$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((AuthenticationState$login$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x01eb, code lost:
    
        if (r0 != r2) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x01f1, code lost:
    
        return kotlin.Unit.INSTANCE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0148, code lost:
    
        r19.this$0.setBusy(false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0146, code lost:
    
        if (r0 != r2) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0113, code lost:
    
        if (r0 == r3) goto L92;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x01d7, code lost:
    
        if (r0 == r3) goto L92;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x022e, code lost:
    
        if (r2 != r3) goto L93;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 10, insn: 0x0084: MOVE (r8 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r10 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]), block:B:97:0x0084 */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0167 A[Catch: all -> 0x0083, TryCatch #1 {all -> 0x0083, blocks: (B:37:0x007d, B:39:0x00c1, B:41:0x00d0, B:48:0x0130, B:54:0x0163, B:56:0x0167, B:58:0x0171, B:60:0x0181, B:63:0x0192, B:70:0x01f2), top: B:2:0x0013 }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01f2 A[Catch: all -> 0x0083, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0083, blocks: (B:37:0x007d, B:39:0x00c1, B:41:0x00d0, B:48:0x0130, B:54:0x0163, B:56:0x0167, B:58:0x0171, B:60:0x0181, B:63:0x0192, B:70:0x01f2), top: B:2:0x0013 }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r20) {
        /*
            Method dump skipped, instructions count: 586
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.auth.AuthenticationState$login$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
