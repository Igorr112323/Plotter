package com.example.xie;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkbenchApplication.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\t\u001a\u00020\u0005J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0005J\u000e\u0010\r\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0005R\"\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u000e"}, m444d2 = {"Lcom/example/xie/WorkbenchSessions;", "", "<init>", "()V", "value", "Lcom/example/xie/WorkbenchSession;", "current", "getCurrent", "()Lcom/example/xie/WorkbenchSession;", "acquireUi", "releaseUi", "", "session", "releaseIfUnused", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final class WorkbenchSessions {
    public static final int $stable = 8;
    private WorkbenchSession current;

    public final WorkbenchSession getCurrent() {
        return this.current;
    }

    public final WorkbenchSession acquireUi() {
        WorkbenchSession workbenchSession = this.current;
        if (workbenchSession == null) {
            workbenchSession = new WorkbenchSession(this);
            this.current = workbenchSession;
        }
        workbenchSession.setUiOwners(workbenchSession.getUiOwners() + 1);
        return workbenchSession;
    }

    public final void releaseUi(WorkbenchSession session) {
        Intrinsics.checkNotNullParameter(session, "session");
        if (session.getUiOwners() <= 0) {
            throw new IllegalStateException("Check failed.");
        }
        session.setUiOwners(session.getUiOwners() - 1);
        releaseIfUnused(session);
    }

    public final void releaseIfUnused(WorkbenchSession session) {
        Intrinsics.checkNotNullParameter(session, "session");
        if (this.current != session || session.getUiOwners() != 0 || session.getServiceActive() || session.getBluetoothServiceActive()) {
            return;
        }
        this.current = null;
        session.getViewModelStore().clear();
    }
}
