package com.example.xie.workbench;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: WorkbenchState.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0003\"\u0017\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m444d2 = {"JogDistancesMm", "", "", "getJogDistancesMm", "()Ljava/util/List;", "app"}, m445k = 2, m446mv = {2, 2, 0}, m448xi = 48)
public final class WorkbenchStateKt {
    private static final List<Integer> JogDistancesMm = CollectionsKt.listOf((Object[]) new Integer[]{1, 5, 10, 20, 50, 100});

    public static final List<Integer> getJogDistancesMm() {
        return JogDistancesMm;
    }
}
