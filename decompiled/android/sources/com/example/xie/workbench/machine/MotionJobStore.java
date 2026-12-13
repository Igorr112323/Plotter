package com.example.xie.workbench.machine;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MotionJobStore.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b`\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J(\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\tH&J \u0010\r\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\tH\u0016J\u000e\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H&J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\u0010\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0018\u001a\u00020\tH\u0016J\u0010\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0013H\u0016¨\u0006\u001aÀ\u0006\u0003"}, m444d2 = {"Lcom/example/xie/workbench/machine/MotionJobStore;", "", "prepare", "", "plan", "Lcom/example/xie/workbench/machine/MotionPlan;", "verify", "record", "phase", "", "acknowledged", "", "note", "recordDiagnostic", "detail", "history", "", "Lcom/example/xie/workbench/machine/MotionRecord;", "recoveryRecord", "Lcom/example/xie/workbench/machine/InterruptedPageRecord;", "page", "Lcom/example/xie/workbench/machine/PendingPage;", "takeoverRecord", "pendingRecovery", "connection", "finishRecovery", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public interface MotionJobStore {
    List<MotionRecord> history();

    default InterruptedPageRecord pendingRecovery(String connection) {
        Intrinsics.checkNotNullParameter(connection, "connection");
        return null;
    }

    void prepare(MotionPlan plan);

    void record(MotionPlan plan, String phase, int acknowledged, String note);

    default void recordDiagnostic(MotionPlan plan, int acknowledged, String detail) {
        Intrinsics.checkNotNullParameter(plan, "plan");
        Intrinsics.checkNotNullParameter(detail, "detail");
    }

    void verify(MotionPlan plan);

    /* JADX INFO: compiled from: MotionJobStore.kt */
    @Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static void recordDiagnostic(MotionJobStore motionJobStore, MotionPlan plan, int i, String detail) {
            Intrinsics.checkNotNullParameter(plan, "plan");
            Intrinsics.checkNotNullParameter(detail, "detail");
            MotionJobStore.super.recordDiagnostic(plan, i, detail);
        }

        @Deprecated
        public static InterruptedPageRecord recoveryRecord(MotionJobStore motionJobStore, PendingPage page) {
            Intrinsics.checkNotNullParameter(page, "page");
            return MotionJobStore.super.recoveryRecord(page);
        }

        @Deprecated
        public static InterruptedPageRecord takeoverRecord(MotionJobStore motionJobStore, PendingPage page) {
            Intrinsics.checkNotNullParameter(page, "page");
            return MotionJobStore.super.takeoverRecord(page);
        }

        @Deprecated
        public static InterruptedPageRecord pendingRecovery(MotionJobStore motionJobStore, String connection) {
            Intrinsics.checkNotNullParameter(connection, "connection");
            return MotionJobStore.super.pendingRecovery(connection);
        }

        @Deprecated
        public static void finishRecovery(MotionJobStore motionJobStore, InterruptedPageRecord record) {
            Intrinsics.checkNotNullParameter(record, "record");
            MotionJobStore.super.finishRecovery(record);
        }
    }

    default InterruptedPageRecord recoveryRecord(PendingPage page) {
        Intrinsics.checkNotNullParameter(page, "page");
        throw new IllegalStateException("本机缺少原任务记录，不能结束未知任务".toString());
    }

    default InterruptedPageRecord takeoverRecord(PendingPage page) {
        Intrinsics.checkNotNullParameter(page, "page");
        return recoveryRecord(page);
    }

    default void finishRecovery(InterruptedPageRecord record) {
        Intrinsics.checkNotNullParameter(record, "record");
        throw new IllegalStateException("无法保存本机任务结束状态".toString());
    }
}
