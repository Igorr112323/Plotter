package com.example.xie.workbench;

import androidx.compose.runtime.ProduceStateScope;
import com.example.xie.workbench.writing.GfontData;
import com.example.xie.workbench.writing.GlyphGeometry;
import com.example.xie.workbench.writing.PenStroke;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.opencv.imgproc.Imgproc;

/* JADX INFO: compiled from: FontGlyphPreview.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u0016\u0012\u0012\u0012\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0018\u00010\u00030\u0002H\n"}, m444d2 = {"<anonymous>", "", "Landroidx/compose/runtime/ProduceStateScope;", "", "Lcom/example/xie/workbench/writing/PenStroke;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.FontGlyphPreviewKt$FontSampleLine$samples$2$1", m455f = "FontGlyphPreview.kt", m456i = {0}, m457l = {Imgproc.COLOR_YUV2BGRA_NV12}, m458m = "invokeSuspend", m459n = {"$this$produceState"}, m460s = {"L$0"})
final class FontGlyphPreviewKt$FontSampleLine$samples$2$1 extends SuspendLambda implements Function2<ProduceStateScope<List<? extends List<? extends PenStroke>>>, Continuation<? super Unit>, Object> {
    final /* synthetic */ GfontData $data;
    final /* synthetic */ String $text;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FontGlyphPreviewKt$FontSampleLine$samples$2$1(String str, GfontData gfontData, Continuation<? super FontGlyphPreviewKt$FontSampleLine$samples$2$1> continuation) {
        super(2, continuation);
        this.$text = str;
        this.$data = gfontData;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        FontGlyphPreviewKt$FontSampleLine$samples$2$1 fontGlyphPreviewKt$FontSampleLine$samples$2$1 = new FontGlyphPreviewKt$FontSampleLine$samples$2$1(this.$text, this.$data, continuation);
        fontGlyphPreviewKt$FontSampleLine$samples$2$1.L$0 = obj;
        return fontGlyphPreviewKt$FontSampleLine$samples$2$1;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(ProduceStateScope<List<List<PenStroke>>> produceStateScope, Continuation<? super Unit> continuation) {
        return ((FontGlyphPreviewKt$FontSampleLine$samples$2$1) create(produceStateScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(ProduceStateScope<List<? extends List<? extends PenStroke>>> produceStateScope, Continuation<? super Unit> continuation) {
        return invoke2((ProduceStateScope<List<List<PenStroke>>>) produceStateScope, continuation);
    }

    /* JADX INFO: renamed from: com.example.xie.workbench.FontGlyphPreviewKt$FontSampleLine$samples$2$1$1 */
    /* JADX INFO: compiled from: FontGlyphPreview.kt */
    @Metadata(m443d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0001*\u00020\u0003H\n"}, m444d2 = {"<anonymous>", "", "Lcom/example/xie/workbench/writing/PenStroke;", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.FontGlyphPreviewKt$FontSampleLine$samples$2$1$1", m455f = "FontGlyphPreview.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
    static final class C18771 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends List<? extends PenStroke>>>, Object> {
        final /* synthetic */ GfontData $data;
        final /* synthetic */ String $text;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C18771(String str, GfontData gfontData, Continuation<? super C18771> continuation) {
            super(2, continuation);
            this.$text = str;
            this.$data = gfontData;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C18771(this.$text, this.$data, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends List<? extends PenStroke>>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super List<? extends List<PenStroke>>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<? extends List<PenStroke>>> continuation) {
            return ((C18771) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            String str = this.$text;
            GfontData gfontData = this.$data;
            ArrayList arrayList = new ArrayList(str.length());
            for (int i = 0; i < str.length(); i++) {
                arrayList.add(GlyphGeometry.INSTANCE.build(gfontData.getGlyphs().get(Boxing.boxChar(str.charAt(i))), 0.0f, 1.0f, 1.0f, gfontData.getSourceSize(), (192 & 32) != 0 ? true : gfontData.getNative(), (192 & 64) != 0 ? null : null, (192 & 128) != 0 ? null : null));
            }
            return arrayList;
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
            obj = BuildersKt.withContext(Dispatchers.getDefault(), new C18771(this.$text, this.$data, null), this);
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
