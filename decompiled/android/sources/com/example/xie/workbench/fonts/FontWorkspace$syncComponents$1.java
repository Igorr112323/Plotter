package com.example.xie.workbench.fonts;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: FontWorkspace.kt */
@Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.fonts.FontWorkspace", m455f = "FontWorkspace.kt", m456i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3}, m457l = {1109, 773, 783, 787}, m458m = "syncComponents", m459n = {"p", "id", "api", "$this$withLock_u24default$iv", "$i$f$withLock", "p", "id", "api", "$this$withLock_u24default$iv", "previous", "$i$f$withLock", "$i$a$-withLock$default-FontWorkspace$syncComponents$2", "revision", "p", "id", "api", "$this$withLock_u24default$iv", "previous", "result", "old", "merged", "additions", "ids", "next", "ink", "$i$f$withLock", "$i$a$-withLock$default-FontWorkspace$syncComponents$2", "revision", "nextRevision", "p", "id", "api", "$this$withLock_u24default$iv", "previous", "result", "old", "merged", "additions", "ids", "next", "ink", "$i$f$withLock", "$i$a$-withLock$default-FontWorkspace$syncComponents$2", "revision", "nextRevision"}, m460s = {"L$0", "L$1", "L$2", "L$3", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "I$1", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "I$0", "I$1", "J$0", "J$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "I$0", "I$1", "J$0", "J$1"})
/* loaded from: classes2.dex */
final class FontWorkspace$syncComponents$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    long J$0;
    long J$1;
    Object L$0;
    Object L$1;
    Object L$10;
    Object L$11;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ FontWorkspace this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FontWorkspace$syncComponents$1(FontWorkspace fontWorkspace, Continuation<? super FontWorkspace$syncComponents$1> continuation) {
        super(continuation);
        this.this$0 = fontWorkspace;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object syncComponents;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        syncComponents = this.this$0.syncComponents(null, null, null, this);
        return syncComponents;
    }
}
