package com.example.xie.workbench.writing;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: OutlineFontProvider.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000e"}, m444d2 = {"Lcom/example/xie/workbench/writing/RealFontNames;", "", "<init>", "()V", "SANS", "", "SERIF", "system", "", "getSystem", "()Ljava/util/List;", "contains", "", "name", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final class RealFontNames {
    public static final RealFontNames INSTANCE = new RealFontNames();
    public static final String SANS = "系统黑体（真实字形）";
    public static final String SERIF = "系统衬线（真实字形）";
    private static final List<String> system = CollectionsKt.listOf((Object[]) new String[]{SANS, SERIF});
    public static final int $stable = 8;

    private RealFontNames() {
    }

    public final List<String> getSystem() {
        return system;
    }

    public final boolean contains(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return Intrinsics.areEqual(name, "blood8-2（blood8）") || system.contains(name) || StringsKt.startsWith$default(name, "import:", false, 2, (Object) null);
    }
}
