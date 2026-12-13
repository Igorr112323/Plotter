package com.example.xie.workbench.writing;

import java.util.concurrent.CancellationException;
import kotlin.Metadata;

/* compiled from: FontWorkCancellation.kt */
@Metadata(m443d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u001a\b\u0010\u0000\u001a\u00020\u0001H\u0000¨\u0006\u0002"}, m444d2 = {"checkFontWorkCancellation", "", "app"}, m445k = 2, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class FontWorkCancellationKt {
    public static final void checkFontWorkCancellation() {
        if (Thread.currentThread().isInterrupted()) {
            throw new CancellationException("已取消生成");
        }
    }
}
