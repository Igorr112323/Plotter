package com.example.xie.workbench.writing;

import com.example.xie.workbench.FontChoice;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WritingEngine.kt */
@Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
final /* synthetic */ class WritingEngine$layoutResolved$pages$estimate$choice$1 extends FunctionReferenceImpl implements Function2<Character, Integer, FontChoice> {
    final /* synthetic */ List<FontChoice> $pool;
    final /* synthetic */ WritingEngine this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WritingEngine$layoutResolved$pages$estimate$choice$1(List<FontChoice> list, WritingEngine writingEngine) {
        super(2, Intrinsics.Kotlin.class, "choose", "layoutResolved$choose(Ljava/util/List;Lcom/example/xie/workbench/writing/WritingEngine;CI)Lcom/example/xie/workbench/FontChoice;", 0);
        this.$pool = list;
        this.this$0 = writingEngine;
    }

    public final FontChoice invoke(char c, int i) {
        FontChoice layoutResolved$choose;
        layoutResolved$choose = WritingEngine.layoutResolved$choose(this.$pool, this.this$0, c, i);
        return layoutResolved$choose;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ FontChoice invoke(Character ch, Integer num) {
        return invoke(ch.charValue(), num.intValue());
    }
}
