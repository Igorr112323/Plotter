package com.example.xie.workbench;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: CustomerSupportSync.kt */
@Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.CustomerSupportSync", m455f = "CustomerSupportSync.kt", m456i = {}, m457l = {24}, m458m = "loadCache", m459n = {}, m460s = {})
/* loaded from: classes2.dex */
final class CustomerSupportSync$loadCache$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ CustomerSupportSync this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CustomerSupportSync$loadCache$1(CustomerSupportSync customerSupportSync, Continuation<? super CustomerSupportSync$loadCache$1> continuation) {
        super(continuation);
        this.this$0 = customerSupportSync;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.loadCache(this);
    }
}
