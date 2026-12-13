package com.example.xie.workbench.auth;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PageCompletionStore.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\bH\u0016J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0006H\u0016J\u0010\u0010\f\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0006H\u0016R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, m444d2 = {"Lcom/example/xie/workbench/auth/MemoryPageCompletionStore;", "Lcom/example/xie/workbench/auth/PageCompletionStore;", "<init>", "()V", "items", "", "Lcom/example/xie/workbench/auth/PageCompletion;", "list", "", "add", "", "value", "remove", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final class MemoryPageCompletionStore implements PageCompletionStore {
    public static final int $stable = 8;
    private final List<PageCompletion> items = new ArrayList();

    @Override // com.example.xie.workbench.auth.PageCompletionStore
    public synchronized List<PageCompletion> list() {
        return CollectionsKt.toList(this.items);
    }

    @Override // com.example.xie.workbench.auth.PageCompletionStore
    public synchronized void add(PageCompletion value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (!this.items.contains(value)) {
            this.items.add(value);
        }
    }

    @Override // com.example.xie.workbench.auth.PageCompletionStore
    public synchronized void remove(PageCompletion value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.items.remove(value);
    }
}
