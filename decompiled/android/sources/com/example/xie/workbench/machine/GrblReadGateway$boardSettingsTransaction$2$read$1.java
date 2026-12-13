package com.example.xie.workbench.machine;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: GrblProtocol.kt */
@Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.machine.GrblReadGateway", m455f = "GrblProtocol.kt", m456i = {0, 0}, m457l = {733}, m458m = "boardSettingsTransaction$lambda$124$read", m459n = {"this$0", "$stillCurrent"}, m460s = {"L$0", "L$1"})
/* loaded from: classes2.dex */
final class GrblReadGateway$boardSettingsTransaction$2$read$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;

    GrblReadGateway$boardSettingsTransaction$2$read$1(Continuation<? super GrblReadGateway$boardSettingsTransaction$2$read$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object boardSettingsTransaction$lambda$124$read;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        boardSettingsTransaction$lambda$124$read = GrblReadGateway.boardSettingsTransaction$lambda$124$read(null, null, this);
        return boardSettingsTransaction$lambda$124$read;
    }
}
