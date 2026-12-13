package com.example.xie.workbench.storage;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.channels.ChannelResult;

/* JADX INFO: compiled from: WorkbenchStorageIo.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\r0\f0\u000b\"\u0004\b\u0000\u0010\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u0002H\r0\u0006R\u001a\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, m444d2 = {"Lcom/example/xie/workbench/storage/WorkbenchStorageIo;", "", "<init>", "()V", "operations", "Lkotlinx/coroutines/channels/Channel;", "Lkotlin/Function0;", "", "scope", "Lkotlinx/coroutines/CoroutineScope;", "submit", "Lkotlinx/coroutines/Deferred;", "Lkotlin/Result;", "T", "operation", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final class WorkbenchStorageIo {
    public static final int $stable;
    public static final WorkbenchStorageIo INSTANCE = new WorkbenchStorageIo();
    private static final Channel<Function0<Unit>> operations = ChannelKt.Channel$default(Integer.MAX_VALUE, null, null, 6, null);
    private static final CoroutineScope scope;

    private WorkbenchStorageIo() {
    }

    static {
        CoroutineScope CoroutineScope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getIO()));
        scope = CoroutineScope;
        BuildersKt__Builders_commonKt.launch$default(CoroutineScope, null, null, new C21881(null), 3, null);
        $stable = 8;
    }

    /* JADX INFO: renamed from: com.example.xie.workbench.storage.WorkbenchStorageIo$1 */
    /* JADX INFO: compiled from: WorkbenchStorageIo.kt */
    @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.storage.WorkbenchStorageIo$1", m455f = "WorkbenchStorageIo.kt", m456i = {}, m457l = {21}, m458m = "invokeSuspend", m459n = {}, m460s = {})
    static final class C21881 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        C21881(Continuation<? super C21881> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C21881(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C21881) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0034 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:14:0x003d  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0032 -> B:12:0x0035). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            /*
                r3 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r3.label
                r2 = 1
                if (r1 == 0) goto L1b
                if (r1 != r2) goto L13
                java.lang.Object r1 = r3.L$0
                kotlinx.coroutines.channels.ChannelIterator r1 = (kotlinx.coroutines.channels.ChannelIterator) r1
                kotlin.ResultKt.throwOnFailure(r4)
                goto L35
            L13:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L1b:
                kotlin.ResultKt.throwOnFailure(r4)
                kotlinx.coroutines.channels.Channel r4 = com.example.xie.workbench.storage.WorkbenchStorageIo.access$getOperations$p()
                kotlinx.coroutines.channels.ChannelIterator r4 = r4.iterator()
                r1 = r4
            L27:
                r4 = r3
                kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
                r3.L$0 = r1
                r3.label = r2
                java.lang.Object r4 = r1.hasNext(r4)
                if (r4 != r0) goto L35
                return r0
            L35:
                java.lang.Boolean r4 = (java.lang.Boolean) r4
                boolean r4 = r4.booleanValue()
                if (r4 == 0) goto L47
                java.lang.Object r4 = r1.next()
                kotlin.jvm.functions.Function0 r4 = (kotlin.jvm.functions.Function0) r4
                r4.invoke()
                goto L27
            L47:
                kotlin.Unit r3 = kotlin.Unit.INSTANCE
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.storage.WorkbenchStorageIo.C21881.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public final <T> Deferred<Result<T>> submit(final Function0<? extends T> operation) {
        Intrinsics.checkNotNullParameter(operation, "operation");
        final CompletableDeferred completableDeferredCompletableDeferred$default = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
        if (ChannelResult.m10209isFailureimpl(operations.mo10186trySendJP2dKIU(new Function0() { // from class: com.example.xie.workbench.storage.WorkbenchStorageIo$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return WorkbenchStorageIo.submit$lambda$0(completableDeferredCompletableDeferred$default, operation);
            }
        }))) {
            Result.Companion companion = Result.INSTANCE;
            completableDeferredCompletableDeferred$default.complete(Result.m8695boximpl(Result.m8696constructorimpl(ResultKt.createFailure(new IllegalStateException("本地保存队列不可用")))));
        }
        return completableDeferredCompletableDeferred$default;
    }

    static final Unit submit$lambda$0(CompletableDeferred completableDeferred, Function0 function0) {
        Object objM8696constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM8696constructorimpl = Result.m8696constructorimpl(function0.invoke());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM8696constructorimpl = Result.m8696constructorimpl(ResultKt.createFailure(th));
        }
        completableDeferred.complete(Result.m8695boximpl(objM8696constructorimpl));
        return Unit.INSTANCE;
    }
}
