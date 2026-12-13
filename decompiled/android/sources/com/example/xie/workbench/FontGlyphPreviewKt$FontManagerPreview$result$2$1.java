package com.example.xie.workbench;

import android.content.res.AssetManager;
import androidx.compose.runtime.ProduceStateScope;
import com.example.xie.workbench.writing.BundledFonts;
import com.example.xie.workbench.writing.GfontData;
import com.example.xie.workbench.writing.TextGlyphPathMode;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: FontGlyphPreview.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0002H\n"}, m444d2 = {"<anonymous>", "", "Landroidx/compose/runtime/ProduceStateScope;", "Lkotlin/Result;", "Lcom/example/xie/workbench/writing/GfontData;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.FontGlyphPreviewKt$FontManagerPreview$result$2$1", m455f = "FontGlyphPreview.kt", m456i = {0}, m457l = {55}, m458m = "invokeSuspend", m459n = {"$this$produceState"}, m460s = {"L$0"})
final class FontGlyphPreviewKt$FontManagerPreview$result$2$1 extends SuspendLambda implements Function2<ProduceStateScope<Result<? extends GfontData>>, Continuation<? super Unit>, Object> {
    final /* synthetic */ AssetManager $assets;
    final /* synthetic */ boolean $demo;
    final /* synthetic */ BundledFont $font;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FontGlyphPreviewKt$FontManagerPreview$result$2$1(AssetManager assetManager, boolean z, BundledFont bundledFont, Continuation<? super FontGlyphPreviewKt$FontManagerPreview$result$2$1> continuation) {
        super(2, continuation);
        this.$assets = assetManager;
        this.$demo = z;
        this.$font = bundledFont;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        FontGlyphPreviewKt$FontManagerPreview$result$2$1 fontGlyphPreviewKt$FontManagerPreview$result$2$1 = new FontGlyphPreviewKt$FontManagerPreview$result$2$1(this.$assets, this.$demo, this.$font, continuation);
        fontGlyphPreviewKt$FontManagerPreview$result$2$1.L$0 = obj;
        return fontGlyphPreviewKt$FontManagerPreview$result$2$1;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(ProduceStateScope<Result<GfontData>> produceStateScope, Continuation<? super Unit> continuation) {
        return ((FontGlyphPreviewKt$FontManagerPreview$result$2$1) create(produceStateScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(ProduceStateScope<Result<? extends GfontData>> produceStateScope, Continuation<? super Unit> continuation) {
        return invoke2((ProduceStateScope<Result<GfontData>>) produceStateScope, continuation);
    }

    /* JADX INFO: renamed from: com.example.xie.workbench.FontGlyphPreviewKt$FontManagerPreview$result$2$1$1 */
    /* JADX INFO: compiled from: FontGlyphPreview.kt */
    @Metadata(m443d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, m444d2 = {"<anonymous>", "Lkotlin/Result;", "Lcom/example/xie/workbench/writing/GfontData;", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.FontGlyphPreviewKt$FontManagerPreview$result$2$1$1", m455f = "FontGlyphPreview.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
    static final class C18761 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends GfontData>>, Object> {
        final /* synthetic */ AssetManager $assets;
        final /* synthetic */ boolean $demo;
        final /* synthetic */ BundledFont $font;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C18761(AssetManager assetManager, boolean z, BundledFont bundledFont, Continuation<? super C18761> continuation) {
            super(2, continuation);
            this.$assets = assetManager;
            this.$demo = z;
            this.$font = bundledFont;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C18761 c18761 = new C18761(this.$assets, this.$demo, this.$font, continuation);
            c18761.L$0 = obj;
            return c18761;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<? extends GfontData>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super Result<GfontData>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Result<GfontData>> continuation) {
            return ((C18761) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM8696constructorimpl;
            GfontData gfontDataInvoke;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            AssetManager assetManager = this.$assets;
            boolean z = this.$demo;
            BundledFont bundledFont = this.$font;
            try {
                Result.Companion companion = Result.INSTANCE;
                Intrinsics.checkNotNull(assetManager);
                BundledFonts bundledFonts = new BundledFonts(assetManager);
                GfontData gfontDataPackagedFont$app = z ? bundledFonts.packagedFont$app(bundledFont.getName()) : bundledFonts.font(bundledFont.getName());
                Function0<GfontData> function0 = gfontDataPackagedFont$app.getModeVariants().get(TextGlyphPathMode.Outline);
                if (function0 != null && (gfontDataInvoke = function0.invoke()) != null) {
                    gfontDataPackagedFont$app = gfontDataInvoke;
                }
                objM8696constructorimpl = Result.m8696constructorimpl(gfontDataPackagedFont$app);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM8696constructorimpl = Result.m8696constructorimpl(ResultKt.createFailure(th));
            }
            return Result.m8695boximpl(objM8696constructorimpl);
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
            obj = BuildersKt.withContext(Dispatchers.getIO(), new C18761(this.$assets, this.$demo, this.$font, null), this);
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
