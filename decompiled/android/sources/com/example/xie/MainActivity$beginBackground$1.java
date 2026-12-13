package com.example.xie;

import android.widget.Toast;
import com.example.xie.workbench.localization.UiRuntime;
import com.example.xie.workbench.machine.MachineConnectionState;
import com.example.xie.workbench.machine.MotionController;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: MainActivity.kt */
@Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.MainActivity$beginBackground$1", m455f = "MainActivity.kt", m456i = {0}, m457l = {60}, m458m = "invokeSuspend", m459n = {"session"}, m460s = {"L$0"})
/* loaded from: classes2.dex */
final class MainActivity$beginBackground$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ MainActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MainActivity$beginBackground$1(MainActivity mainActivity, Continuation<? super MainActivity$beginBackground$1> continuation) {
        super(2, continuation);
        this.this$0 = mainActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MainActivity$beginBackground$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MainActivity$beginBackground$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        String str2;
        WorkbenchSession workbenchSession;
        MotionController motion;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                WorkbenchSession workbenchSession$app = this.this$0.getWorkbenchSession$app();
                str = this.this$0.requestedJobId;
                if (str != null) {
                    str2 = this.this$0.requestedJobId;
                    MachineConnectionState machine = workbenchSession$app.getState().getMachine();
                    if (Intrinsics.areEqual(str2, (machine == null || (motion = machine.getMotion()) == null) ? null : motion.getActiveJobId$app())) {
                        this.L$0 = workbenchSession$app;
                        this.label = 1;
                        Object startBackground = workbenchSession$app.startBackground(this.this$0, this);
                        if (startBackground == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        workbenchSession = workbenchSession$app;
                        obj = startBackground;
                    }
                }
                return Unit.INSTANCE;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            workbenchSession = (WorkbenchSession) this.L$0;
            ResultKt.throwOnFailure(obj);
            boolean booleanValue = ((Boolean) obj).booleanValue();
            MainActivity mainActivity = this.this$0;
            if (booleanValue) {
                Boxing.boxBoolean(mainActivity.moveWritingToBackground());
            } else {
                MainActivity mainActivity2 = mainActivity;
                UiRuntime uiRuntime = UiRuntime.INSTANCE;
                String backgroundError = workbenchSession.getBackgroundError();
                if (backgroundError == null) {
                    backgroundError = "当前任务不能转入后台";
                }
                Toast.makeText(mainActivity2, uiRuntime.text(backgroundError), 0).show();
            }
            this.this$0.setRequestingBackground(false);
            this.this$0.requestedJobId = null;
            return Unit.INSTANCE;
        } finally {
            this.this$0.setRequestingBackground(false);
            this.this$0.requestedJobId = null;
        }
    }
}
