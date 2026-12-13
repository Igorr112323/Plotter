package com.example.xie.workbench;

import com.example.xie.workbench.LoginState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: LoginState.kt */
@Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.LoginState$initialize$1", m455f = "LoginState.kt", m456i = {2}, m457l = {47, 52, 54}, m458m = "invokeSuspend", m459n = {"request"}, m460s = {"L$1"})
/* loaded from: classes2.dex */
final class LoginState$initialize$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ LoginPreferencesRepository $repository;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ LoginState this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LoginState$initialize$1(LoginState loginState, LoginPreferencesRepository loginPreferencesRepository, Continuation<? super LoginState$initialize$1> continuation) {
        super(2, continuation);
        this.this$0 = loginState;
        this.$repository = loginPreferencesRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LoginState$initialize$1(this.this$0, this.$repository, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((LoginState$initialize$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x00ec A[Catch: all -> 0x0022, CancellationException -> 0x0025, Exception -> 0x011d, TryCatch #1 {all -> 0x0022, blocks: (B:9:0x001d, B:10:0x00e4, B:12:0x00ec, B:14:0x0101, B:35:0x014f, B:37:0x011d, B:39:0x0125, B:41:0x0131), top: B:2:0x000d }] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0112 A[Catch: all -> 0x0041, TRY_LEAVE, TryCatch #0 {all -> 0x0041, blocks: (B:15:0x0106, B:17:0x0112, B:18:0x0147, B:20:0x00a2, B:25:0x00b2, B:27:0x00ba, B:47:0x0150, B:49:0x015c, B:50:0x0161, B:42:0x0139, B:44:0x0145, B:60:0x0034, B:62:0x003b, B:64:0x0066, B:66:0x0070, B:68:0x008b, B:70:0x0093, B:71:0x0098, B:84:0x0180, B:80:0x007b, B:82:0x0083, B:73:0x004a), top: B:2:0x000d, inners: #3, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00ba A[Catch: all -> 0x0041, TRY_LEAVE, TryCatch #0 {all -> 0x0041, blocks: (B:15:0x0106, B:17:0x0112, B:18:0x0147, B:20:0x00a2, B:25:0x00b2, B:27:0x00ba, B:47:0x0150, B:49:0x015c, B:50:0x0161, B:42:0x0139, B:44:0x0145, B:60:0x0034, B:62:0x003b, B:64:0x0066, B:66:0x0070, B:68:0x008b, B:70:0x0093, B:71:0x0098, B:84:0x0180, B:80:0x007b, B:82:0x0083, B:73:0x004a), top: B:2:0x000d, inners: #3, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0125 A[Catch: all -> 0x0022, TryCatch #1 {all -> 0x0022, blocks: (B:9:0x001d, B:10:0x00e4, B:12:0x00ec, B:14:0x0101, B:35:0x014f, B:37:0x011d, B:39:0x0125, B:41:0x0131), top: B:2:0x000d }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0145 A[Catch: all -> 0x0041, TryCatch #0 {all -> 0x0041, blocks: (B:15:0x0106, B:17:0x0112, B:18:0x0147, B:20:0x00a2, B:25:0x00b2, B:27:0x00ba, B:47:0x0150, B:49:0x015c, B:50:0x0161, B:42:0x0139, B:44:0x0145, B:60:0x0034, B:62:0x003b, B:64:0x0066, B:66:0x0070, B:68:0x008b, B:70:0x0093, B:71:0x0098, B:84:0x0180, B:80:0x007b, B:82:0x0083, B:73:0x004a), top: B:2:0x000d, inners: #3, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x015c A[Catch: all -> 0x0041, TryCatch #0 {all -> 0x0041, blocks: (B:15:0x0106, B:17:0x0112, B:18:0x0147, B:20:0x00a2, B:25:0x00b2, B:27:0x00ba, B:47:0x0150, B:49:0x015c, B:50:0x0161, B:42:0x0139, B:44:0x0145, B:60:0x0034, B:62:0x003b, B:64:0x0066, B:66:0x0070, B:68:0x008b, B:70:0x0093, B:71:0x0098, B:84:0x0180, B:80:0x007b, B:82:0x0083, B:73:0x004a), top: B:2:0x000d, inners: #3, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0162  */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x00df -> B:10:0x00e4). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:43:0x0143 -> B:19:0x014a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x0145 -> B:18:0x0147). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            Method dump skipped, instructions count: 413
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.LoginState$initialize$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* compiled from: LoginState.kt */
    @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.LoginState$initialize$1$2", m455f = "LoginState.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
    /* renamed from: com.example.xie.workbench.LoginState$initialize$1$2 */
    static final class C12012 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ LoginPreferencesRepository $repository;
        final /* synthetic */ LoginState.SaveRequest $request;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C12012(LoginPreferencesRepository loginPreferencesRepository, LoginState.SaveRequest saveRequest, Continuation<? super C12012> continuation) {
            super(2, continuation);
            this.$repository = loginPreferencesRepository;
            this.$request = saveRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C12012(this.$repository, this.$request, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C12012) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.$repository.save(this.$request.getValue());
            return Unit.INSTANCE;
        }
    }
}
