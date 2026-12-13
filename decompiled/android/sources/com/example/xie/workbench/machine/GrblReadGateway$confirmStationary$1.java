package com.example.xie.workbench.machine;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.opencv.videoio.Videoio;

/* compiled from: GrblProtocol.kt */
@Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.machine.GrblReadGateway", m455f = "GrblProtocol.kt", m456i = {0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5}, m457l = {1468, Videoio.CAP_PROP_XI_HDR_T1, Videoio.CAP_PROP_XI_HDR_T2, Videoio.CAP_PROP_XI_KNEEPOINT1, 568, 569}, m458m = "confirmStationary", m459n = {"stillCurrent", "$this$withLock_u24default$iv", "$i$f$withLock", "stillCurrent", "$this$withLock_u24default$iv", "$i$f$withLock", "$i$a$-withLock$default-GrblReadGateway$confirmStationary$2", "generation", "stillCurrent", "$this$withLock_u24default$iv", "$i$f$withLock", "$i$a$-withLock$default-GrblReadGateway$confirmStationary$2", "generation", "stillCurrent", "$this$withLock_u24default$iv", "firmware", "$i$f$withLock", "$i$a$-withLock$default-GrblReadGateway$confirmStationary$2", "generation", "stillCurrent", "$this$withLock_u24default$iv", "firmware", "settings", "reference", "latest", "$i$f$withLock", "$i$a$-withLock$default-GrblReadGateway$confirmStationary$2", "generation", "index", "$i$a$-repeat-GrblReadGateway$confirmStationary$2$2", "stillCurrent", "$this$withLock_u24default$iv", "firmware", "settings", "reference", "latest", "$i$f$withLock", "$i$a$-withLock$default-GrblReadGateway$confirmStationary$2", "generation", "index", "$i$a$-repeat-GrblReadGateway$confirmStationary$2$2"}, m460s = {"L$0", "L$1", "I$0", "L$0", "L$1", "I$0", "I$1", "J$0", "L$0", "L$1", "I$0", "I$1", "J$0", "L$0", "L$1", "L$2", "I$0", "I$1", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "I$1", "J$0", "I$4", "I$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "I$1", "J$0", "I$4", "I$5"})
/* loaded from: classes2.dex */
final class GrblReadGateway$confirmStationary$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    int I$4;
    int I$5;
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ GrblReadGateway this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    GrblReadGateway$confirmStationary$1(GrblReadGateway grblReadGateway, Continuation<? super GrblReadGateway$confirmStationary$1> continuation) {
        super(continuation);
        this.this$0 = grblReadGateway;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.confirmStationary(null, this);
    }
}
