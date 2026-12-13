package com.example.xie.workbench.machine;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: GrblProtocol.kt */
@Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.machine.GrblReadGateway", m455f = "GrblProtocol.kt", m456i = {0, 0, 0}, m457l = {727}, m458m = "boardSettingsTransaction$lambda$124$status", m459n = {"this$0", "$stillCurrent", "writing"}, m460s = {"L$0", "L$1", "Z$0"})
/* loaded from: classes2.dex */
final class GrblReadGateway$boardSettingsTransaction$2$status$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;

    GrblReadGateway$boardSettingsTransaction$2$status$1(Continuation<? super GrblReadGateway$boardSettingsTransaction$2$status$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object boardSettingsTransaction$lambda$124$status;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        boardSettingsTransaction$lambda$124$status = GrblReadGateway.boardSettingsTransaction$lambda$124$status(null, null, false, this);
        return boardSettingsTransaction$lambda$124$status;
    }
}
