package com.example.xie.workbench.fonts;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.pdf.PdfRenderer;
import android.os.ParcelFileDescriptor;
import androidx.compose.runtime.ProduceStateScope;
import java.io.File;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: PhotoPanels.kt */
@Metadata(m443d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H\n"}, m444d2 = {"<anonymous>", "", "Landroidx/compose/runtime/ProduceStateScope;", "Landroid/graphics/Bitmap;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.fonts.PhotoPanelsKt$PaperTemplatePanel$preview$2$1", m455f = "PhotoPanels.kt", m456i = {0, 0, 0, 1, 1, 1}, m457l = {177, 179}, m458m = "invokeSuspend", m459n = {"$this$produceState", "bitmap", "displayed", "$this$produceState", "bitmap", "displayed"}, m460s = {"L$0", "L$1", "I$0", "L$0", "L$1", "I$0"})
/* loaded from: classes2.dex */
final class PhotoPanelsKt$PaperTemplatePanel$preview$2$1 extends SuspendLambda implements Function2<ProduceStateScope<Bitmap>, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ int $page;

    /* renamed from: $w */
    final /* synthetic */ FontWorkspace f303$w;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PhotoPanelsKt$PaperTemplatePanel$preview$2$1(FontWorkspace fontWorkspace, Context context, int i, Continuation<? super PhotoPanelsKt$PaperTemplatePanel$preview$2$1> continuation) {
        super(2, continuation);
        this.f303$w = fontWorkspace;
        this.$context = context;
        this.$page = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PhotoPanelsKt$PaperTemplatePanel$preview$2$1 photoPanelsKt$PaperTemplatePanel$preview$2$1 = new PhotoPanelsKt$PaperTemplatePanel$preview$2$1(this.f303$w, this.$context, this.$page, continuation);
        photoPanelsKt$PaperTemplatePanel$preview$2$1.L$0 = obj;
        return photoPanelsKt$PaperTemplatePanel$preview$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ProduceStateScope<Bitmap> produceStateScope, Continuation<? super Unit> continuation) {
        return ((PhotoPanelsKt$PaperTemplatePanel$preview$2$1) create(produceStateScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00a2 A[Catch: all -> 0x0025, TRY_LEAVE, TryCatch #3 {all -> 0x0025, blocks: (B:11:0x0021, B:12:0x0087, B:13:0x008c, B:16:0x009e, B:18:0x00a2, B:26:0x00bb), top: B:2:0x000d }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00bb A[Catch: all -> 0x0025, TRY_ENTER, TRY_LEAVE, TryCatch #3 {all -> 0x0025, blocks: (B:11:0x0021, B:12:0x0087, B:13:0x008c, B:16:0x009e, B:18:0x00a2, B:26:0x00bb), top: B:2:0x000d }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00c1  */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v5 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            Method dump skipped, instructions count: 203
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.fonts.PhotoPanelsKt$PaperTemplatePanel$preview$2$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* compiled from: PhotoPanels.kt */
    @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.fonts.PhotoPanelsKt$PaperTemplatePanel$preview$2$1$1", m455f = "PhotoPanels.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
    /* renamed from: com.example.xie.workbench.fonts.PhotoPanelsKt$PaperTemplatePanel$preview$2$1$1 */
    static final class C13311 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Ref.ObjectRef<Bitmap> $bitmap;
        final /* synthetic */ Context $context;
        final /* synthetic */ int $page;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C13311(Context context, int i, Ref.ObjectRef<Bitmap> objectRef, Continuation<? super C13311> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$page = i;
            this.$bitmap = objectRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C13311(this.$context, this.$page, this.$bitmap, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C13311) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v5, types: [T, android.graphics.Bitmap] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            File templateFile;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            templateFile = PhotoPanelsKt.templateFile(this.$context);
            PdfRenderer.Page pdfRenderer = new PdfRenderer(ParcelFileDescriptor.open(templateFile, 268435456));
            int i = this.$page;
            Ref.ObjectRef<Bitmap> objectRef = this.$bitmap;
            try {
                pdfRenderer = pdfRenderer.openPage(i);
                try {
                    ?? createBitmap = Bitmap.createBitmap(1000, (int) ((r1.getHeight() * 1000.0f) / r1.getWidth()), Bitmap.Config.ARGB_8888);
                    createBitmap.eraseColor(-1);
                    pdfRenderer.render(createBitmap, null, null, 1);
                    objectRef.element = createBitmap;
                    Unit unit = Unit.INSTANCE;
                    AutoCloseableKt.closeFinally(pdfRenderer, null);
                    Unit unit2 = Unit.INSTANCE;
                    AutoCloseableKt.closeFinally(pdfRenderer, null);
                    return Unit.INSTANCE;
                } finally {
                }
            } finally {
            }
        }
    }
}
