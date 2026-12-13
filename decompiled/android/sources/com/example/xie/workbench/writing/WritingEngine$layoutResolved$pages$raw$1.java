package com.example.xie.workbench.writing;

import com.example.xie.workbench.EditorDraft;
import com.example.xie.workbench.FontChoice;
import com.example.xie.workbench.PageParameters;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WritingEngine.kt */
@Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
final /* synthetic */ class WritingEngine$layoutResolved$pages$raw$1 extends FunctionReferenceImpl implements Function4<Character, Integer, Integer, Integer, Float> {
    final /* synthetic */ EditorDraft $draft;
    final /* synthetic */ WritingEffects $effects;

    /* renamed from: $p */
    final /* synthetic */ PageParameters f368$p;
    final /* synthetic */ PageParameters $pagination;
    final /* synthetic */ List<FontChoice> $pool;
    final /* synthetic */ WritingEngine this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WritingEngine$layoutResolved$pages$raw$1(EditorDraft editorDraft, WritingEngine writingEngine, PageParameters pageParameters, PageParameters pageParameters2, WritingEffects writingEffects, List<FontChoice> list) {
        super(4, Intrinsics.Kotlin.class, "estimate", "layoutResolved$estimate(Lcom/example/xie/workbench/EditorDraft;Lcom/example/xie/workbench/writing/WritingEngine;Lcom/example/xie/workbench/PageParameters;Lcom/example/xie/workbench/PageParameters;Lcom/example/xie/workbench/writing/WritingEffects;Ljava/util/List;CIII)F", 0);
        this.$draft = editorDraft;
        this.this$0 = writingEngine;
        this.$pagination = pageParameters;
        this.f368$p = pageParameters2;
        this.$effects = writingEffects;
        this.$pool = list;
    }

    public final Float invoke(char c, int i, int i2, int i3) {
        float layoutResolved$estimate;
        layoutResolved$estimate = WritingEngine.layoutResolved$estimate(this.$draft, this.this$0, this.$pagination, this.f368$p, this.$effects, this.$pool, c, i, i2, i3);
        return Float.valueOf(layoutResolved$estimate);
    }

    @Override // kotlin.jvm.functions.Function4
    public /* bridge */ /* synthetic */ Float invoke(Character ch, Integer num, Integer num2, Integer num3) {
        return invoke(ch.charValue(), num.intValue(), num2.intValue(), num3.intValue());
    }
}
