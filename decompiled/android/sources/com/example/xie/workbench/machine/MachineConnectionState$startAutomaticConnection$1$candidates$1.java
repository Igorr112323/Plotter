package com.example.xie.workbench.machine;

import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: MachineConnectionState.kt */
@Metadata(m443d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, m444d2 = {"<anonymous>", "", "Lcom/example/xie/workbench/machine/UsbPortInfo;", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.machine.MachineConnectionState$startAutomaticConnection$1$candidates$1", m455f = "MachineConnectionState.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
/* loaded from: classes2.dex */
final class MachineConnectionState$startAutomaticConnection$1$candidates$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends UsbPortInfo>>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ MachineConnectionState this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MachineConnectionState$startAutomaticConnection$1$candidates$1(MachineConnectionState machineConnectionState, Continuation<? super MachineConnectionState$startAutomaticConnection$1$candidates$1> continuation) {
        super(2, continuation);
        this.this$0 = machineConnectionState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MachineConnectionState$startAutomaticConnection$1$candidates$1 machineConnectionState$startAutomaticConnection$1$candidates$1 = new MachineConnectionState$startAutomaticConnection$1$candidates$1(this.this$0, continuation);
        machineConnectionState$startAutomaticConnection$1$candidates$1.L$0 = obj;
        return machineConnectionState$startAutomaticConnection$1$candidates$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends UsbPortInfo>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super List<UsbPortInfo>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<UsbPortInfo>> continuation) {
        return ((MachineConnectionState$startAutomaticConnection$1$candidates$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object m8696constructorimpl;
        UsbBackend usbBackend;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        MachineConnectionState machineConnectionState = this.this$0;
        try {
            Result.Companion companion = Result.INSTANCE;
            usbBackend = machineConnectionState.backend;
            m8696constructorimpl = Result.m8696constructorimpl(usbBackend.automaticPorts());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            m8696constructorimpl = Result.m8696constructorimpl(ResultKt.createFailure(th));
        }
        return Result.m8702isFailureimpl(m8696constructorimpl) ? CollectionsKt.emptyList() : m8696constructorimpl;
    }
}
