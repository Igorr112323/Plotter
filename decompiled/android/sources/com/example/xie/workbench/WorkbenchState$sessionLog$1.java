package com.example.xie.workbench;

import android.os.SystemClock;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: WorkbenchState.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
final /* synthetic */ class WorkbenchState$sessionLog$1 extends FunctionReferenceImpl implements Function0<Long> {
    public static final WorkbenchState$sessionLog$1 INSTANCE = new WorkbenchState$sessionLog$1();

    WorkbenchState$sessionLog$1() {
        super(0, SystemClock.class, "elapsedRealtimeNanos", "elapsedRealtimeNanos()J", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final Long invoke() {
        return Long.valueOf(SystemClock.elapsedRealtimeNanos());
    }
}
