package com.example.xie.workbench;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: WorkbenchState.kt */
@Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.WorkbenchState", m455f = "WorkbenchState.kt", m456i = {0}, m457l = {179}, m458m = "editPreview", m459n = {"draft"}, m460s = {"L$0"})
/* loaded from: classes2.dex */
final class WorkbenchState$editPreview$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ WorkbenchState this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WorkbenchState$editPreview$1(WorkbenchState workbenchState, Continuation<? super WorkbenchState$editPreview$1> continuation) {
        super(continuation);
        this.this$0 = workbenchState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.editPreview(null, this);
    }
}
