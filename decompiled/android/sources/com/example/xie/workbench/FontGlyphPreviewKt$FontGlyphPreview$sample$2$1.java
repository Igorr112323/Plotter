package com.example.xie.workbench;

import android.content.res.AssetManager;
import androidx.compose.runtime.ProduceStateScope;
import com.example.xie.workbench.writing.BundledFonts;
import com.example.xie.workbench.writing.GfontData;
import com.example.xie.workbench.writing.GfontGlyph;
import com.example.xie.workbench.writing.GlyphGeometry;
import com.example.xie.workbench.writing.PenStroke;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: FontGlyphPreview.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u0016\u0012\u0012\u0012\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0018\u00010\u00030\u0002H\n"}, m444d2 = {"<anonymous>", "", "Landroidx/compose/runtime/ProduceStateScope;", "Lkotlin/Result;", "", "Lcom/example/xie/workbench/writing/PenStroke;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.FontGlyphPreviewKt$FontGlyphPreview$sample$2$1", m455f = "FontGlyphPreview.kt", m456i = {0}, m457l = {33}, m458m = "invokeSuspend", m459n = {"$this$produceState"}, m460s = {"L$0"})
final class FontGlyphPreviewKt$FontGlyphPreview$sample$2$1 extends SuspendLambda implements Function2<ProduceStateScope<Result<? extends List<? extends PenStroke>>>, Continuation<? super Unit>, Object> {
    final /* synthetic */ AssetManager $assets;
    final /* synthetic */ BundledFont $font;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FontGlyphPreviewKt$FontGlyphPreview$sample$2$1(AssetManager assetManager, BundledFont bundledFont, Continuation<? super FontGlyphPreviewKt$FontGlyphPreview$sample$2$1> continuation) {
        super(2, continuation);
        this.$assets = assetManager;
        this.$font = bundledFont;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        FontGlyphPreviewKt$FontGlyphPreview$sample$2$1 fontGlyphPreviewKt$FontGlyphPreview$sample$2$1 = new FontGlyphPreviewKt$FontGlyphPreview$sample$2$1(this.$assets, this.$font, continuation);
        fontGlyphPreviewKt$FontGlyphPreview$sample$2$1.L$0 = obj;
        return fontGlyphPreviewKt$FontGlyphPreview$sample$2$1;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(ProduceStateScope<Result<List<PenStroke>>> produceStateScope, Continuation<? super Unit> continuation) {
        return ((FontGlyphPreviewKt$FontGlyphPreview$sample$2$1) create(produceStateScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(ProduceStateScope<Result<? extends List<? extends PenStroke>>> produceStateScope, Continuation<? super Unit> continuation) {
        return invoke2((ProduceStateScope<Result<List<PenStroke>>>) produceStateScope, continuation);
    }

    /* JADX INFO: renamed from: com.example.xie.workbench.FontGlyphPreviewKt$FontGlyphPreview$sample$2$1$1 */
    /* JADX INFO: compiled from: FontGlyphPreview.kt */
    @Metadata(m443d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001*\u00020\u0004H\n"}, m444d2 = {"<anonymous>", "Lkotlin/Result;", "", "Lcom/example/xie/workbench/writing/PenStroke;", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.FontGlyphPreviewKt$FontGlyphPreview$sample$2$1$1", m455f = "FontGlyphPreview.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
    static final class C18751 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends List<? extends PenStroke>>>, Object> {
        final /* synthetic */ AssetManager $assets;
        final /* synthetic */ BundledFont $font;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C18751(AssetManager assetManager, BundledFont bundledFont, Continuation<? super C18751> continuation) {
            super(2, continuation);
            this.$assets = assetManager;
            this.$font = bundledFont;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C18751 c18751 = new C18751(this.$assets, this.$font, continuation);
            c18751.L$0 = obj;
            return c18751;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<? extends List<? extends PenStroke>>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super Result<? extends List<PenStroke>>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Result<? extends List<PenStroke>>> continuation) {
            return ((C18751) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM8696constructorimpl;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            AssetManager assetManager = this.$assets;
            BundledFont bundledFont = this.$font;
            try {
                Result.Companion companion = Result.INSTANCE;
                Intrinsics.checkNotNull(assetManager);
                GfontData gfontDataFont = new BundledFonts(assetManager).font(bundledFont.getName());
                GfontGlyph gfontGlyph = gfontDataFont.getGlyphs().get(Boxing.boxChar(StringsKt.first(bundledFont.getSample())));
                if (gfontGlyph == null && (gfontGlyph = gfontDataFont.getGlyphs().get(Boxing.boxChar('A'))) == null && (gfontGlyph = gfontDataFont.getGlyphs().get(Boxing.boxChar('1'))) == null) {
                    Map.Entry entry = (Map.Entry) CollectionsKt.firstOrNull(gfontDataFont.getGlyphs().entrySet());
                    gfontGlyph = entry != null ? (GfontGlyph) entry.getValue() : null;
                }
                GfontGlyph gfontGlyph2 = gfontGlyph;
                if (gfontGlyph2 != null) {
                    objM8696constructorimpl = Result.m8696constructorimpl(GlyphGeometry.INSTANCE.build(gfontGlyph2, 0.0f, gfontDataFont.getSourceSize(), gfontDataFont.getSourceSize(), gfontDataFont.getSourceSize(), (192 & 32) != 0 ? true : gfontDataFont.getNative(), (192 & 64) != 0 ? null : null, (192 & 128) != 0 ? null : null));
                    return Result.m8695boximpl(objM8696constructorimpl);
                }
                throw new IllegalArgumentException("没有可预览字形".toString());
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM8696constructorimpl = Result.m8696constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProduceStateScope produceStateScope = (ProduceStateScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.L$0 = SpillingKt.nullOutSpilledVariable(produceStateScope);
            this.L$1 = produceStateScope;
            this.label = 1;
            obj = BuildersKt.withContext(Dispatchers.getIO(), new C18751(this.$assets, this.$font, null), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            produceStateScope = (ProduceStateScope) this.L$1;
            ResultKt.throwOnFailure(obj);
        }
        produceStateScope.setValue(obj);
        return Unit.INSTANCE;
    }
}
