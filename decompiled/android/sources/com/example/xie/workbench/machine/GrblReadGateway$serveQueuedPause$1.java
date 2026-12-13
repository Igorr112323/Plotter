package com.example.xie.workbench.machine;

import androidx.core.app.NotificationCompat;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: GrblProtocol.kt */
@Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.machine.GrblReadGateway", m455f = "GrblProtocol.kt", m456i = {0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6}, m457l = {1107, 1197, 1199, 1207, 1211, 1213, 1220}, m458m = "serveQueuedPause", m459n = {"onAcknowledged", "stopReturn", "active", "missingOldReplies", "expected", "acceptedThrough", "needsInputBoundary", "generation", "onAcknowledged", "stopReturn", "active", "missingOldReplies", "expected", "acceptedThrough", "needsInputBoundary", "generation", "writingZ", "onAcknowledged", "stopReturn", "active", "missingOldReplies", "expected", "lifted", "acceptedThrough", "needsInputBoundary", "generation", "writingZ", "onAcknowledged", "stopReturn", "active", "missingOldReplies", "expected", "lifted", NotificationCompat.CATEGORY_STATUS, "pausedFrame", "acceptedThrough", "needsInputBoundary", "generation", "writingZ", "onAcknowledged", "stopReturn", "active", "missingOldReplies", "expected", "lifted", NotificationCompat.CATEGORY_STATUS, "pausedFrame", "frame", "acceptedThrough", "needsInputBoundary", "generation", "writingZ", "onAcknowledged", "stopReturn", "active", "missingOldReplies", "expected", "lifted", NotificationCompat.CATEGORY_STATUS, "pausedFrame", "acceptedThrough", "needsInputBoundary", "generation", "writingZ", "onAcknowledged", "stopReturn", "active", "missingOldReplies", "expected", "lifted", NotificationCompat.CATEGORY_STATUS, "pausedFrame", "next", "acceptedThrough", "needsInputBoundary", "generation", "writingZ", "restoredPen", "needsRestore"}, m460s = {"L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "I$1", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "I$1", "J$0", "D$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "I$1", "J$0", "D$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "I$0", "I$1", "J$0", "D$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "I$0", "I$1", "J$0", "D$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "I$0", "I$1", "J$0", "D$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "I$0", "I$1", "J$0", "D$0", "I$2", "I$3"})
/* loaded from: classes2.dex */
final class GrblReadGateway$serveQueuedPause$1 extends ContinuationImpl {
    double D$0;
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ GrblReadGateway this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    GrblReadGateway$serveQueuedPause$1(GrblReadGateway grblReadGateway, Continuation<? super GrblReadGateway$serveQueuedPause$1> continuation) {
        super(continuation);
        this.this$0 = grblReadGateway;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object serveQueuedPause;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        serveQueuedPause = this.this$0.serveQueuedPause(0, null, null, this);
        return serveQueuedPause;
    }
}
