package com.example.xie.workbench.auth;

import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: PageCompletionStore.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0004H&J\u0010\u0010\b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0004H&¨\u0006\tÀ\u0006\u0003"}, m444d2 = {"Lcom/example/xie/workbench/auth/PageCompletionStore;", "", "list", "", "Lcom/example/xie/workbench/auth/PageCompletion;", "add", "", "value", "remove", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public interface PageCompletionStore {
    void add(PageCompletion value);

    List<PageCompletion> list();

    void remove(PageCompletion value);
}
