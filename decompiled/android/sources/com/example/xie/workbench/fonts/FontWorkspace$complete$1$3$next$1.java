package com.example.xie.workbench.fonts;

import com.example.xie.workbench.FontManager;
import com.example.xie.workbench.fonts.FontProjectStore;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: FontWorkspace.kt */
@Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "Lcom/example/xie/workbench/fonts/GlyphProject;", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.fonts.FontWorkspace$complete$1$3$next$1", m455f = "FontWorkspace.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
/* loaded from: classes2.dex */
final class FontWorkspace$complete$1$3$next$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super GlyphProject>, Object> {
    final /* synthetic */ String $active;
    final /* synthetic */ List<GlyphProject> $current;
    final /* synthetic */ GlyphProject $draft;
    final /* synthetic */ boolean $formula;

    /* renamed from: $p */
    final /* synthetic */ GlyphProject f266$p;
    int label;
    final /* synthetic */ FontWorkspace this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FontWorkspace$complete$1$3$next$1(boolean z, GlyphProject glyphProject, FontWorkspace fontWorkspace, List<GlyphProject> list, String str, GlyphProject glyphProject2, Continuation<? super FontWorkspace$complete$1$3$next$1> continuation) {
        super(2, continuation);
        this.$formula = z;
        this.$draft = glyphProject;
        this.this$0 = fontWorkspace;
        this.$current = list;
        this.$active = str;
        this.f266$p = glyphProject2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FontWorkspace$complete$1$3$next$1(this.$formula, this.$draft, this.this$0, this.$current, this.$active, this.f266$p, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super GlyphProject> continuation) {
        return ((FontWorkspace$complete$1$3$next$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FontProjectStore fontProjectStore;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        GlyphProject copy$default = this.$formula ? this.$draft : GlyphProject.copy$default(this.$draft, null, null, false, null, null, FontManager.saveRecorded$default(FontManager.INSTANCE, this.$draft.getName(), this.$draft.getAuthor(), this.$draft.getGlyphs(), this.$draft.getLibraryName(), null, 16, null).getName(), null, null, null, null, null, SetsKt.emptySet(), null, null, null, false, 63455, null);
        fontProjectStore = this.this$0.store;
        List<GlyphProject> list = this.$current;
        GlyphProject glyphProject = this.f266$p;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (GlyphProject glyphProject2 : list) {
            if (Intrinsics.areEqual(glyphProject2.getId(), glyphProject.getId())) {
                glyphProject2 = copy$default;
            }
            arrayList.add(glyphProject2);
        }
        fontProjectStore.save(new FontProjectStore.Saved(arrayList, this.$active));
        return copy$default;
    }
}
