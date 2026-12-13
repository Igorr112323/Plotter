package com.example.xie.workbench.auth;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.opencv.videoio.Videoio;

/* compiled from: AuthenticationState.kt */
@Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.auth.AuthenticationState$restorePdfPickerSession$1", m455f = "AuthenticationState.kt", m456i = {1, 1, 2, 2, 2, 3, 3, 3, 3}, m457l = {99, 102, 105, Videoio.CAP_PROP_OPENNI2_SYNC}, m458m = "invokeSuspend", m459n = {"server", "api", "server", "api", "saved", "server", "api", "saved", "error"}, m460s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3"})
/* loaded from: classes2.dex */
final class AuthenticationState$restorePdfPickerSession$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $epoch;
    final /* synthetic */ String $reference;
    final /* synthetic */ PdfPickerSessionStore $store;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ AuthenticationState this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AuthenticationState$restorePdfPickerSession$1(AuthenticationState authenticationState, int i, String str, PdfPickerSessionStore pdfPickerSessionStore, Continuation<? super AuthenticationState$restorePdfPickerSession$1> continuation) {
        super(2, continuation);
        this.this$0 = authenticationState;
        this.$epoch = i;
        this.$reference = str;
        this.$store = pdfPickerSessionStore;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AuthenticationState$restorePdfPickerSession$1(this.this$0, this.$epoch, this.$reference, this.$store, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((AuthenticationState$restorePdfPickerSession$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:61:0x0141, code lost:
    
        if (kotlinx.coroutines.DelayKt.delay(25000, r11) == r0) goto L61;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x010a A[Catch: IOException -> 0x0043, Exception -> 0x0145, CancellationException -> 0x015a, TryCatch #0 {IOException -> 0x0043, blocks: (B:14:0x00d9, B:19:0x00fe, B:21:0x010a, B:23:0x0118, B:24:0x011f, B:32:0x003e), top: B:2:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00bb A[Catch: Exception -> 0x0145, CancellationException -> 0x015a, TryCatch #3 {CancellationException -> 0x015a, Exception -> 0x0145, blocks: (B:9:0x0025, B:10:0x00c1, B:12:0x00cb, B:14:0x00d9, B:19:0x00fe, B:21:0x010a, B:23:0x0118, B:24:0x011f, B:32:0x003e, B:58:0x0122, B:60:0x0126, B:62:0x0144, B:34:0x004e, B:35:0x00b7, B:37:0x00bb, B:40:0x0052, B:41:0x0078, B:43:0x0080, B:45:0x0083, B:47:0x008b, B:49:0x008e, B:54:0x0059), top: B:2:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00be  */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v2, types: [com.example.xie.workbench.auth.AuthorizationClient] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:61:0x0141 -> B:10:0x00c1). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            Method dump skipped, instructions count: 348
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.auth.AuthenticationState$restorePdfPickerSession$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* compiled from: AuthenticationState.kt */
    @Metadata(m443d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, m444d2 = {"<anonymous>", "", "it"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.auth.AuthenticationState$restorePdfPickerSession$1$2", m455f = "AuthenticationState.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
    /* renamed from: com.example.xie.workbench.auth.AuthenticationState$restorePdfPickerSession$1$2 */
    static final class C12342 extends SuspendLambda implements Function2<Boolean, Continuation<? super Boolean>, Object> {
        /* synthetic */ boolean Z$0;
        int label;

        C12342(Continuation<? super C12342> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C12342 c12342 = new C12342(continuation);
            c12342.Z$0 = ((Boolean) obj).booleanValue();
            return c12342;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Continuation<? super Boolean> continuation) {
            return invoke(bool.booleanValue(), continuation);
        }

        public final Object invoke(boolean z, Continuation<? super Boolean> continuation) {
            return ((C12342) create(Boolean.valueOf(z), continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Boxing.boxBoolean(z);
        }
    }
}
