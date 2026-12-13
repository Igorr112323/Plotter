package com.example.xie;

import android.app.Application;
import com.example.xie.workbench.OpenFonts;
import kotlin.Metadata;

/* JADX INFO: compiled from: WorkbenchApplication.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016R\u0014\u0010\u0006\u001a\u00020\u0007X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m444d2 = {"Lcom/example/xie/WorkbenchApplication;", "Landroid/app/Application;", "<init>", "()V", "onCreate", "", "sessions", "Lcom/example/xie/WorkbenchSessions;", "getSessions$app", "()Lcom/example/xie/WorkbenchSessions;", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public class WorkbenchApplication extends Application {
    public static final int $stable = 8;
    private final WorkbenchSessions sessions = new WorkbenchSessions();

    @Override // android.app.Application
    public void onCreate() {
        super.onCreate();
        OpenFonts.INSTANCE.initialize(this);
    }

    /* JADX INFO: renamed from: getSessions$app, reason: from getter */
    public final WorkbenchSessions getSessions() {
        return this.sessions;
    }
}
