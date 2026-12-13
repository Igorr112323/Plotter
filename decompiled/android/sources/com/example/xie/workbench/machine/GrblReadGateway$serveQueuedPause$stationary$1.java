package com.example.xie.workbench.machine;

import androidx.core.app.NotificationCompat;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: GrblProtocol.kt */
@Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.machine.GrblReadGateway", m455f = "GrblProtocol.kt", m456i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4}, m457l = {1121, 1128, 1130, 1132, 1157}, m458m = "serveQueuedPause$stationary$196", m459n = {"this$0", "$stopReturn", "active", "target", "latest", "generation", "allowReturn", "deadline", "stable", "this$0", "$stopReturn", "active", "target", "latest", NotificationCompat.CATEGORY_STATUS, "planned", "frame", "generation", "allowReturn", "deadline", "stable", "this$0", "$stopReturn", "active", "target", "latest", NotificationCompat.CATEGORY_STATUS, "planned", "frame", "recovery", "generation", "allowReturn", "deadline", "stable", "this$0", "$stopReturn", "active", "target", "latest", NotificationCompat.CATEGORY_STATUS, "planned", "frame", "recovery", "modal", "generation", "allowReturn", "deadline", "stable", "this$0", "$stopReturn", "active", "target", "latest", NotificationCompat.CATEGORY_STATUS, "frame", "generation", "allowReturn", "deadline", "stable"}, m460s = {"L$0", "L$1", "L$2", "L$3", "L$4", "J$0", "Z$0", "J$1", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "J$0", "Z$0", "J$1", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "J$0", "Z$0", "J$1", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "J$0", "Z$0", "J$1", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "J$0", "Z$0", "J$1", "I$0"})
/* loaded from: classes2.dex */
final class GrblReadGateway$serveQueuedPause$stationary$1 extends ContinuationImpl {
    int I$0;
    long J$0;
    long J$1;
    Object L$0;
    Object L$1;
    Object L$10;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;

    GrblReadGateway$serveQueuedPause$stationary$1(Continuation<? super GrblReadGateway$serveQueuedPause$stationary$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object serveQueuedPause$stationary$196;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        serveQueuedPause$stationary$196 = GrblReadGateway.serveQueuedPause$stationary$196(null, null, null, 0L, null, false, this);
        return serveQueuedPause$stationary$196;
    }
}
