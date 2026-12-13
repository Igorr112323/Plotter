package com.example.xie.workbench;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LoginPreferences.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u0005H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\t"}, m444d2 = {"Lcom/example/xie/workbench/MemoryLoginPreferences;", "Lcom/example/xie/workbench/LoginPreferencesRepository;", "<init>", "()V", "value", "Lcom/example/xie/workbench/RememberedLogin;", "load", "save", "", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final class MemoryLoginPreferences implements LoginPreferencesRepository {
    public static final int $stable = 8;
    private RememberedLogin value = new RememberedLogin(null, null, false, false, false, 31, null);

    @Override // com.example.xie.workbench.LoginPreferencesRepository
    /* JADX INFO: renamed from: load, reason: from getter */
    public RememberedLogin getValue() {
        return this.value;
    }

    @Override // com.example.xie.workbench.LoginPreferencesRepository
    public void save(RememberedLogin value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.value = value.sanitized();
    }
}
