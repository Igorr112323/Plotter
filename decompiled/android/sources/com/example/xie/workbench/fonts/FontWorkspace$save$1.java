package com.example.xie.workbench.fonts;

import com.example.xie.workbench.FontManager;
import com.example.xie.workbench.auth.FontCloudClient;
import com.example.xie.workbench.fonts.FontProjectStore;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONObject;
import org.opencv.videoio.Videoio;

/* compiled from: FontWorkspace.kt */
@Metadata(m443d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m444d2 = {"<anonymous>", ""}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.fonts.FontWorkspace$save$1", m455f = "FontWorkspace.kt", m456i = {0, 0, 1, 2, 2, 2, 2}, m457l = {Videoio.CAP_PROP_XI_IMAGE_IS_COLOR, Videoio.CAP_PROP_XI_CC_MATRIX_03, Videoio.CAP_PROP_XI_CC_MATRIX_11}, m458m = "invokeSuspend", m459n = {"next", "updated", "next", "next", "font", "updated", "api"}, m460s = {"L$0", "L$1", "L$0", "L$0", "L$1", "L$2", "L$3"})
/* loaded from: classes2.dex */
final class FontWorkspace$save$1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $formula;
    final /* synthetic */ Function1<Boolean, Unit> $onSaved;

    /* renamed from: $p */
    final /* synthetic */ GlyphProject f278$p;
    final /* synthetic */ boolean $publish;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ FontWorkspace this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    FontWorkspace$save$1(FontWorkspace fontWorkspace, GlyphProject glyphProject, boolean z, boolean z2, Function1<? super Boolean, Unit> function1, Continuation<? super FontWorkspace$save$1> continuation) {
        super(1, continuation);
        this.this$0 = fontWorkspace;
        this.f278$p = glyphProject;
        this.$formula = z;
        this.$publish = z2;
        this.$onSaved = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new FontWorkspace$save$1(this.this$0, this.f278$p, this.$formula, this.$publish, this.$onSaved, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((FontWorkspace$save$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x01d3, code lost:
    
        if (r2 == r1) goto L47;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0261 A[LOOP:1: B:24:0x025b->B:26:0x0261, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0194 A[Catch: Exception -> 0x01e1, TRY_ENTER, TryCatch #0 {Exception -> 0x01e1, blocks: (B:8:0x0026, B:10:0x01d6, B:50:0x0194), top: B:2:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01e7  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r29) {
        /*
            Method dump skipped, instructions count: 642
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.fonts.FontWorkspace$save$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* compiled from: FontWorkspace.kt */
    @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "Lcom/example/xie/workbench/FontManager$ImportedFont;", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.fonts.FontWorkspace$save$1$1", m455f = "FontWorkspace.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
    /* renamed from: com.example.xie.workbench.fonts.FontWorkspace$save$1$1 */
    static final class C13251 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super FontManager.ImportedFont>, Object> {
        final /* synthetic */ GlyphProject $next;

        /* renamed from: $p */
        final /* synthetic */ GlyphProject f279$p;
        final /* synthetic */ List<GlyphProject> $updated;
        int label;
        final /* synthetic */ FontWorkspace this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C13251(FontWorkspace fontWorkspace, List<GlyphProject> list, GlyphProject glyphProject, GlyphProject glyphProject2, Continuation<? super C13251> continuation) {
            super(2, continuation);
            this.this$0 = fontWorkspace;
            this.$updated = list;
            this.f279$p = glyphProject;
            this.$next = glyphProject2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C13251(this.this$0, this.$updated, this.f279$p, this.$next, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super FontManager.ImportedFont> continuation) {
            return ((C13251) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            FontProjectStore fontProjectStore;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                fontProjectStore = this.this$0.store;
                fontProjectStore.save(new FontProjectStore.Saved(this.$updated, this.this$0.getActiveFormula()));
                return FontManager.INSTANCE.saveFormula$app(this.f279$p.getId(), this.f279$p.getName(), this.$next.getGlyphs());
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* compiled from: FontWorkspace.kt */
    @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "Lorg/json/JSONObject;", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.fonts.FontWorkspace$save$1$3", m455f = "FontWorkspace.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
    /* renamed from: com.example.xie.workbench.fonts.FontWorkspace$save$1$3 */
    static final class C13263 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super JSONObject>, Object> {
        final /* synthetic */ FontCloudClient $api;
        final /* synthetic */ FontManager.ImportedFont $font;
        final /* synthetic */ GlyphProject $updated;
        int label;
        final /* synthetic */ FontWorkspace this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C13263(FontCloudClient fontCloudClient, GlyphProject glyphProject, FontManager.ImportedFont importedFont, FontWorkspace fontWorkspace, Continuation<? super C13263> continuation) {
            super(2, continuation);
            this.$api = fontCloudClient;
            this.$updated = glyphProject;
            this.$font = importedFont;
            this.this$0 = fontWorkspace;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C13263(this.$api, this.$updated, this.$font, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super JSONObject> continuation) {
            return ((C13263) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return FontCloudClient.publish$default(this.$api, this.$updated.getName(), this.$updated.getAuthor(), FontManager.INSTANCE.file(this.$font), this.this$0.getPasswordInput(), null, 16, null);
        }
    }
}
