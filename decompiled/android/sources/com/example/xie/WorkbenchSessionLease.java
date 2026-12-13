package com.example.xie;

import androidx.lifecycle.ViewModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkbenchApplication.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020\tH\u0014R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\n"}, m444d2 = {"Lcom/example/xie/WorkbenchSessionLease;", "Landroidx/lifecycle/ViewModel;", "session", "Lcom/example/xie/WorkbenchSession;", "<init>", "(Lcom/example/xie/WorkbenchSession;)V", "getSession", "()Lcom/example/xie/WorkbenchSession;", "onCleared", "", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final class WorkbenchSessionLease extends ViewModel {
    public static final int $stable = 8;
    private final WorkbenchSession session;

    public WorkbenchSessionLease(WorkbenchSession session) {
        Intrinsics.checkNotNullParameter(session, "session");
        this.session = session;
    }

    public final WorkbenchSession getSession() {
        return this.session;
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        this.session.releaseUi();
    }
}
