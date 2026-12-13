package com.example.xie.workbench;

import androidx.compose.runtime.MutableState;
import com.example.xie.workbench.auth.AppUpdate;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: VersionDialog.kt */
@Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.VersionDialogKt$VersionDialog$2$1$1$1$1", m455f = "VersionDialog.kt", m456i = {}, m457l = {74}, m458m = "invokeSuspend", m459n = {}, m460s = {})
/* loaded from: classes2.dex */
final class VersionDialogKt$VersionDialog$2$1$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Boolean> $busy$delegate;
    final /* synthetic */ MutableState<Boolean> $failed$delegate;
    final /* synthetic */ MutableState<String> $message$delegate;
    final /* synthetic */ Function3<AppUpdate, Function1<? super String, Unit>, Continuation<? super Unit>, Object> $prepare;
    final /* synthetic */ MutableState<AppUpdate> $update$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    VersionDialogKt$VersionDialog$2$1$1$1$1(Function3<? super AppUpdate, ? super Function1<? super String, Unit>, ? super Continuation<? super Unit>, ? extends Object> function3, MutableState<AppUpdate> mutableState, MutableState<String> mutableState2, MutableState<Boolean> mutableState3, MutableState<Boolean> mutableState4, Continuation<? super VersionDialogKt$VersionDialog$2$1$1$1$1> continuation) {
        super(2, continuation);
        this.$prepare = function3;
        this.$update$delegate = mutableState;
        this.$message$delegate = mutableState2;
        this.$failed$delegate = mutableState3;
        this.$busy$delegate = mutableState4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VersionDialogKt$VersionDialog$2$1$1$1$1(this.$prepare, this.$update$delegate, this.$message$delegate, this.$failed$delegate, this.$busy$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((VersionDialogKt$VersionDialog$2$1$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x007f, code lost:
    
        if (r7 != null) goto L37;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r6.label
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L1d
            if (r1 != r3) goto L15
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Throwable -> L10 java.lang.Exception -> L13
            goto L3b
        L10:
            r7 = move-exception
            goto L8c
        L13:
            r7 = move-exception
            goto L49
        L15:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L1d:
            kotlin.ResultKt.throwOnFailure(r7)
            kotlin.jvm.functions.Function3<com.example.xie.workbench.auth.AppUpdate, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r7 = r6.$prepare     // Catch: java.lang.Throwable -> L10 java.lang.Exception -> L13
            androidx.compose.runtime.MutableState<com.example.xie.workbench.auth.AppUpdate> r1 = r6.$update$delegate     // Catch: java.lang.Throwable -> L10 java.lang.Exception -> L13
            com.example.xie.workbench.auth.AppUpdate r1 = com.example.xie.workbench.VersionDialogKt.access$VersionDialog$lambda$6(r1)     // Catch: java.lang.Throwable -> L10 java.lang.Exception -> L13
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)     // Catch: java.lang.Throwable -> L10 java.lang.Exception -> L13
            androidx.compose.runtime.MutableState<java.lang.String> r4 = r6.$message$delegate     // Catch: java.lang.Throwable -> L10 java.lang.Exception -> L13
            com.example.xie.workbench.VersionDialogKt$VersionDialog$2$1$1$1$1$$ExternalSyntheticLambda0 r5 = new com.example.xie.workbench.VersionDialogKt$VersionDialog$2$1$1$1$1$$ExternalSyntheticLambda0     // Catch: java.lang.Throwable -> L10 java.lang.Exception -> L13
            r5.<init>()     // Catch: java.lang.Throwable -> L10 java.lang.Exception -> L13
            r6.label = r3     // Catch: java.lang.Throwable -> L10 java.lang.Exception -> L13
            java.lang.Object r7 = r7.invoke(r1, r5, r6)     // Catch: java.lang.Throwable -> L10 java.lang.Exception -> L13
            if (r7 != r0) goto L3b
            return r0
        L3b:
            androidx.compose.runtime.MutableState<java.lang.String> r7 = r6.$message$delegate     // Catch: java.lang.Throwable -> L10 java.lang.Exception -> L13
            java.lang.String r0 = "请在系统窗口确认安装"
            com.example.xie.workbench.VersionDialogKt.access$VersionDialog$lambda$10(r7, r0)     // Catch: java.lang.Throwable -> L10 java.lang.Exception -> L13
        L43:
            androidx.compose.runtime.MutableState<java.lang.Boolean> r6 = r6.$busy$delegate
            com.example.xie.workbench.VersionDialogKt.access$VersionDialog$lambda$4(r6, r2)
            goto L88
        L49:
            boolean r0 = r7 instanceof java.util.concurrent.CancellationException     // Catch: java.lang.Throwable -> L10
            if (r0 != 0) goto L8b
            androidx.compose.runtime.MutableState<java.lang.Boolean> r0 = r6.$failed$delegate     // Catch: java.lang.Throwable -> L10
            com.example.xie.workbench.VersionDialogKt.access$VersionDialog$lambda$13(r0, r3)     // Catch: java.lang.Throwable -> L10
            androidx.compose.runtime.MutableState<java.lang.String> r0 = r6.$message$delegate     // Catch: java.lang.Throwable -> L10
            java.lang.String r7 = r7.getMessage()     // Catch: java.lang.Throwable -> L10
            if (r7 == 0) goto L81
            r1 = r7
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1     // Catch: java.lang.Throwable -> L10
            r3 = r2
        L5e:
            int r4 = r1.length()     // Catch: java.lang.Throwable -> L10
            if (r3 >= r4) goto L76
            char r4 = r1.charAt(r3)     // Catch: java.lang.Throwable -> L10
            char r4 = (char) r4     // Catch: java.lang.Throwable -> L10
            r5 = 19968(0x4e00, float:2.7981E-41)
            if (r5 > r4) goto L73
            r5 = 40960(0xa000, float:5.7397E-41)
            if (r4 >= r5) goto L73
            goto L77
        L73:
            int r3 = r3 + 1
            goto L5e
        L76:
            r7 = 0
        L77:
            if (r7 == 0) goto L81
            r1 = 180(0xb4, float:2.52E-43)
            java.lang.String r7 = kotlin.text.StringsKt.take(r7, r1)     // Catch: java.lang.Throwable -> L10
            if (r7 != 0) goto L84
        L81:
            java.lang.String r7 = "更新失败，请重试"
        L84:
            com.example.xie.workbench.VersionDialogKt.access$VersionDialog$lambda$10(r0, r7)     // Catch: java.lang.Throwable -> L10
            goto L43
        L88:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        L8b:
            throw r7     // Catch: java.lang.Throwable -> L10
        L8c:
            androidx.compose.runtime.MutableState<java.lang.Boolean> r6 = r6.$busy$delegate
            com.example.xie.workbench.VersionDialogKt.access$VersionDialog$lambda$4(r6, r2)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.VersionDialogKt$VersionDialog$2$1$1$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    static final Unit invokeSuspend$lambda$0(MutableState mutableState, String str) {
        mutableState.setValue(str);
        return Unit.INSTANCE;
    }
}
