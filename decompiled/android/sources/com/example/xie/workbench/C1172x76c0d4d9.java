package com.example.xie.workbench;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: LazyDsl.kt */
@Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
/* renamed from: com.example.xie.workbench.CustomerSupportScreenKt$CustomerSupportScreen$lambda$31$lambda$21$lambda$20$$inlined$itemsIndexed$default$1 */
/* loaded from: classes2.dex */
public final class C1172x76c0d4d9 implements Function1<Integer, Object> {
    final /* synthetic */ List $items;
    final /* synthetic */ Function2 $key;

    public C1172x76c0d4d9(Function2 function2, List list) {
        this.$key = function2;
        this.$items = list;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Integer num) {
        return invoke(num.intValue());
    }

    public final Object invoke(int i) {
        return this.$key.invoke(Integer.valueOf(i), this.$items.get(i));
    }
}
