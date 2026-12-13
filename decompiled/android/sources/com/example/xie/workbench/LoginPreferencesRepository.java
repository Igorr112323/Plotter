package com.example.xie.workbench;

import kotlin.Metadata;

/* JADX INFO: compiled from: LoginPreferences.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0003H&¨\u0006\u0007À\u0006\u0003"}, m444d2 = {"Lcom/example/xie/workbench/LoginPreferencesRepository;", "", "load", "Lcom/example/xie/workbench/RememberedLogin;", "save", "", "value", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public interface LoginPreferencesRepository {
    RememberedLogin load();

    void save(RememberedLogin value);
}
