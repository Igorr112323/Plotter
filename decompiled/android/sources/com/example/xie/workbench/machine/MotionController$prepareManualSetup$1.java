package com.example.xie.workbench.machine;

import com.tom_roush.pdfbox.pdmodel.common.PDPageLabelRange;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: MotionController.kt */
@Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.machine.MotionController$prepareManualSetup$1", m455f = "MotionController.kt", m456i = {0, 1, 1}, m457l = {199, 200}, m458m = "invokeSuspend", m459n = {"$this$launch", "$this$launch", PDPageLabelRange.STYLE_ROMAN_LOWER}, m460s = {"L$0", "L$0", "L$1"})
/* loaded from: classes2.dex */
final class MotionController$prepareManualSetup$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $connection;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ MotionController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MotionController$prepareManualSetup$1(MotionController motionController, String str, Continuation<? super MotionController$prepareManualSetup$1> continuation) {
        super(2, continuation);
        this.this$0 = motionController;
        this.$connection = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MotionController$prepareManualSetup$1 motionController$prepareManualSetup$1 = new MotionController$prepareManualSetup$1(this.this$0, this.$connection, continuation);
        motionController$prepareManualSetup$1.L$0 = obj;
        return motionController$prepareManualSetup$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MotionController$prepareManualSetup$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x006c, code lost:
    
        if (r3 == r2) goto L21;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r24) {
        /*
            Method dump skipped, instructions count: 260
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.MotionController$prepareManualSetup$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
