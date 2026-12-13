package com.example.xie.workbench.writing;

import com.example.xie.workbench.EditorDraft;
import com.example.xie.workbench.FontChoice;
import com.example.xie.workbench.PageParameters;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WritingEngine.kt */
@Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
final /* synthetic */ class WritingEngine$gridPage$1$formula$1 extends FunctionReferenceImpl implements Function1<Integer, Float> {
    final /* synthetic */ GridCell $cell;
    final /* synthetic */ Function2<Character, Integer, FontChoice> $choose;
    final /* synthetic */ EditorDraft $draft;

    /* renamed from: $p */
    final /* synthetic */ PageParameters f367$p;
    final /* synthetic */ WritingEngine this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    WritingEngine$gridPage$1$formula$1(EditorDraft editorDraft, PageParameters pageParameters, GridCell gridCell, WritingEngine writingEngine, Function2<? super Character, ? super Integer, FontChoice> function2) {
        super(1, Intrinsics.Kotlin.class, "scale", "gridPage$lambda$142$scale(Lcom/example/xie/workbench/EditorDraft;Lcom/example/xie/workbench/PageParameters;Lcom/example/xie/workbench/writing/GridCell;Lcom/example/xie/workbench/writing/WritingEngine;Lkotlin/jvm/functions/Function2;I)F", 0);
        this.$draft = editorDraft;
        this.f367$p = pageParameters;
        this.$cell = gridCell;
        this.this$0 = writingEngine;
        this.$choose = function2;
    }

    public final Float invoke(int i) {
        float gridPage$lambda$142$scale;
        gridPage$lambda$142$scale = WritingEngine.gridPage$lambda$142$scale(this.$draft, this.f367$p, this.$cell, this.this$0, this.$choose, i);
        return Float.valueOf(gridPage$lambda$142$scale);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Float invoke(Integer num) {
        return invoke(num.intValue());
    }
}
