package com.example.xie.workbench.fonts;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.pdf.PdfRenderer;
import android.os.ParcelFileDescriptor;
import androidx.compose.runtime.ProduceStateScope;
import java.util.concurrent.CancellationException;
import kotlin.KotlinNothingValueException;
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
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: PhotoPanels.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H\n"}, m444d2 = {"<anonymous>", "", "Landroidx/compose/runtime/ProduceStateScope;", "Landroid/graphics/Bitmap;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.fonts.PhotoPanelsKt$PaperTemplatePanel$preview$2$1", m455f = "PhotoPanels.kt", m456i = {0, 0, 0, 1, 1, 1}, m457l = {177, 179}, m458m = "invokeSuspend", m459n = {"$this$produceState", "bitmap", "displayed", "$this$produceState", "bitmap", "displayed"}, m460s = {"L$0", "L$1", "I$0", "L$0", "L$1", "I$0"})
final class PhotoPanelsKt$PaperTemplatePanel$preview$2$1 extends SuspendLambda implements Function2<ProduceStateScope<Bitmap>, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ int $page;

    /* JADX INFO: renamed from: $w */
    final /* synthetic */ FontWorkspace f305$w;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PhotoPanelsKt$PaperTemplatePanel$preview$2$1(FontWorkspace fontWorkspace, Context context, int i, Continuation<? super PhotoPanelsKt$PaperTemplatePanel$preview$2$1> continuation) {
        super(2, continuation);
        this.f305$w = fontWorkspace;
        this.$context = context;
        this.$page = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PhotoPanelsKt$PaperTemplatePanel$preview$2$1 photoPanelsKt$PaperTemplatePanel$preview$2$1 = new PhotoPanelsKt$PaperTemplatePanel$preview$2$1(this.f305$w, this.$context, this.$page, continuation);
        photoPanelsKt$PaperTemplatePanel$preview$2$1.L$0 = obj;
        return photoPanelsKt$PaperTemplatePanel$preview$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ProduceStateScope<Bitmap> produceStateScope, Continuation<? super Unit> continuation) {
        return ((PhotoPanelsKt$PaperTemplatePanel$preview$2$1) create(produceStateScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00a2 A[Catch: all -> 0x0025, TRY_LEAVE, TryCatch #3 {all -> 0x0025, blocks: (B:9:0x0021, B:31:0x0087, B:32:0x008c, B:41:0x009e, B:43:0x00a2, B:51:0x00bb), top: B:58:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00af  */
    /* JADX WARN: Code duplicated, block: B:51:0x00bb A[Catch: all -> 0x0025, TRY_ENTER, TRY_LEAVE, TryCatch #3 {all -> 0x0025, blocks: (B:9:0x0021, B:31:0x0087, B:32:0x008c, B:41:0x009e, B:43:0x00a2, B:51:0x00bb), top: B:58:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:54:0x00c1  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v5 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Bitmap bitmap;
        Ref.ObjectRef objectRef;
        int i;
        Ref.ObjectRef objectRef2;
        Exception e;
        Bitmap bitmap2;
        ProduceStateScope produceStateScope = (ProduceStateScope) this.L$0;
        Ref.ObjectRef coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        int i3 = 1;
        try {
            try {
                if (i2 == 0) {
                    ResultKt.throwOnFailure(obj);
                    objectRef = new Ref.ObjectRef();
                    i = 0;
                    try {
                        produceStateScope.setValue(null);
                        this.L$0 = produceStateScope;
                        this.L$1 = objectRef;
                        this.I$0 = 0;
                        this.label = 1;
                        if (BuildersKt.withContext(Dispatchers.getIO(), new C20641(this.$context, this.$page, objectRef, null), this) == coroutine_suspended) {
                        }
                        return coroutine_suspended;
                    } catch (Exception e2) {
                        objectRef2 = objectRef;
                        e = e2;
                        i3 = i;
                        if (!(e instanceof CancellationException)) {
                            throw e;
                        }
                        this.f305$w.fail("模板预览失败，请重新打开");
                        produceStateScope.setValue(null);
                        if (i3 == 0) {
                            bitmap2.recycle();
                        }
                        return Unit.INSTANCE;
                    } catch (Throwable th) {
                        th = th;
                        coroutine_suspended = objectRef;
                        i3 = i;
                        produceStateScope.setValue(null);
                        if (i3 == 0) {
                            bitmap.recycle();
                        }
                        throw th;
                    }
                }
                if (i2 != 1) {
                    if (i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i3 = this.I$0;
                    objectRef2 = (Ref.ObjectRef) this.L$1;
                    try {
                        ResultKt.throwOnFailure(obj);
                        throw new KotlinNothingValueException();
                    } catch (Exception e3) {
                        e = e3;
                        if (!(e instanceof CancellationException)) {
                            throw e;
                        }
                        this.f305$w.fail("模板预览失败，请重新打开");
                        produceStateScope.setValue(null);
                        if (i3 == 0 && (bitmap2 = (Bitmap) objectRef2.element) != null) {
                            bitmap2.recycle();
                        }
                        return Unit.INSTANCE;
                    }
                }
                i = this.I$0;
                Ref.ObjectRef objectRef3 = (Ref.ObjectRef) this.L$1;
                try {
                    ResultKt.throwOnFailure(obj);
                    objectRef = objectRef3;
                } catch (Exception e4) {
                    e = e4;
                    i3 = i;
                    objectRef2 = objectRef3;
                    if (!(e instanceof CancellationException)) {
                        throw e;
                    }
                    this.f305$w.fail("模板预览失败，请重新打开");
                    produceStateScope.setValue(null);
                    if (i3 == 0) {
                        bitmap2.recycle();
                    }
                    return Unit.INSTANCE;
                } catch (Throwable th2) {
                    th = th2;
                    i3 = i;
                    coroutine_suspended = objectRef3;
                    produceStateScope.setValue(null);
                    if (i3 == 0) {
                        bitmap.recycle();
                    }
                    throw th;
                }
                this.L$0 = produceStateScope;
                this.L$1 = objectRef;
                this.I$0 = 1;
                this.label = 2;
                if (DelayKt.awaitCancellation(this) != coroutine_suspended) {
                    objectRef2 = objectRef;
                    throw new KotlinNothingValueException();
                }
                return coroutine_suspended;
            } catch (Exception e5) {
                objectRef2 = objectRef;
                e = e5;
                if (!(e instanceof CancellationException)) {
                    throw e;
                }
                this.f305$w.fail("模板预览失败，请重新打开");
                produceStateScope.setValue(null);
                if (i3 == 0) {
                    bitmap2.recycle();
                }
                return Unit.INSTANCE;
            } catch (Throwable th3) {
                th = th3;
                coroutine_suspended = objectRef;
                produceStateScope.setValue(null);
                if (i3 == 0 && (bitmap = (Bitmap) coroutine_suspended.element) != null) {
                    bitmap.recycle();
                }
                throw th;
            }
            produceStateScope.setValue(objectRef.element);
        } catch (Throwable th4) {
            th = th4;
        }
    }

    /* JADX INFO: renamed from: com.example.xie.workbench.fonts.PhotoPanelsKt$PaperTemplatePanel$preview$2$1$1 */
    /* JADX INFO: compiled from: PhotoPanels.kt */
    @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.fonts.PhotoPanelsKt$PaperTemplatePanel$preview$2$1$1", m455f = "PhotoPanels.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
    static final class C20641 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Ref.ObjectRef<Bitmap> $bitmap;
        final /* synthetic */ Context $context;
        final /* synthetic */ int $page;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C20641(Context context, int i, Ref.ObjectRef<Bitmap> objectRef, Continuation<? super C20641> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$page = i;
            this.$bitmap = objectRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C20641(this.$context, this.$page, this.$bitmap, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C20641) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v5, types: [T, android.graphics.Bitmap] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Exception {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            PdfRenderer pdfRenderer = new PdfRenderer(ParcelFileDescriptor.open(PhotoPanelsKt.templateFile(this.$context), 268435456));
            int i = this.$page;
            Ref.ObjectRef<Bitmap> objectRef = this.$bitmap;
            try {
                PdfRenderer.Page pageOpenPage = pdfRenderer.openPage(i);
                try {
                    PdfRenderer.Page page = pageOpenPage;
                    ?? CreateBitmap = Bitmap.createBitmap(1000, (int) ((page.getHeight() * 1000.0f) / page.getWidth()), Bitmap.Config.ARGB_8888);
                    CreateBitmap.eraseColor(-1);
                    page.render(CreateBitmap, null, null, 1);
                    objectRef.element = CreateBitmap;
                    Unit unit = Unit.INSTANCE;
                    AutoCloseableKt.closeFinally(pageOpenPage, null);
                    Unit unit2 = Unit.INSTANCE;
                    AutoCloseableKt.closeFinally(pdfRenderer, null);
                    return Unit.INSTANCE;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        AutoCloseableKt.closeFinally(pageOpenPage, th);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    AutoCloseableKt.closeFinally(pdfRenderer, th3);
                    throw th4;
                }
            }
        }
    }
}
