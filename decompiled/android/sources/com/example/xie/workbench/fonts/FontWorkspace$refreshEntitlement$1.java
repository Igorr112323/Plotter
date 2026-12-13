package com.example.xie.workbench.fonts;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: FontWorkspace.kt */
@Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.fonts.FontWorkspace", m455f = "FontWorkspace.kt", m456i = {0, 0}, m457l = {815}, m458m = "refreshEntitlement", m459n = {"api", "revision"}, m460s = {"L$0", "I$0"})
/* loaded from: classes2.dex */
final class FontWorkspace$refreshEntitlement$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ FontWorkspace this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FontWorkspace$refreshEntitlement$1(FontWorkspace fontWorkspace, Continuation<? super FontWorkspace$refreshEntitlement$1> continuation) {
        super(continuation);
        this.this$0 = fontWorkspace;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.refreshEntitlement(this);
    }
}
