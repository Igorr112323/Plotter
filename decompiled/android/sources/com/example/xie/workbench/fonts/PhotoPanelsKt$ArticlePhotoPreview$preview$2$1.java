package com.example.xie.workbench.fonts;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.compose.runtime.ProduceStateScope;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;
import org.opencv.videoio.Videoio;

/* compiled from: PhotoPanels.kt */
@Metadata(m443d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H\n"}, m444d2 = {"<anonymous>", "", "Landroidx/compose/runtime/ProduceStateScope;", "Landroid/graphics/Bitmap;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.fonts.PhotoPanelsKt$ArticlePhotoPreview$preview$2$1", m455f = "PhotoPanels.kt", m456i = {0, 0, 0, 1, 1, 1}, m457l = {77, 78}, m458m = "invokeSuspend", m459n = {"$this$produceState", "bitmap", "displayed", "$this$produceState", "bitmap", "displayed"}, m460s = {"L$0", "L$1", "I$0", "L$0", "L$1", "I$0"})
/* loaded from: classes2.dex */
final class PhotoPanelsKt$ArticlePhotoPreview$preview$2$1 extends SuspendLambda implements Function2<ProduceStateScope<Bitmap>, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ PhotoSource $source;

    /* renamed from: $w */
    final /* synthetic */ FontWorkspace f301$w;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PhotoPanelsKt$ArticlePhotoPreview$preview$2$1(FontWorkspace fontWorkspace, Context context, PhotoSource photoSource, Continuation<? super PhotoPanelsKt$ArticlePhotoPreview$preview$2$1> continuation) {
        super(2, continuation);
        this.f301$w = fontWorkspace;
        this.$context = context;
        this.$source = photoSource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PhotoPanelsKt$ArticlePhotoPreview$preview$2$1 photoPanelsKt$ArticlePhotoPreview$preview$2$1 = new PhotoPanelsKt$ArticlePhotoPreview$preview$2$1(this.f301$w, this.$context, this.$source, continuation);
        photoPanelsKt$ArticlePhotoPreview$preview$2$1.L$0 = obj;
        return photoPanelsKt$ArticlePhotoPreview$preview$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ProduceStateScope<Bitmap> produceStateScope, Continuation<? super Unit> continuation) {
        return ((PhotoPanelsKt$ArticlePhotoPreview$preview$2$1) create(produceStateScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.fonts.PhotoPanelsKt$ArticlePhotoPreview$preview$2$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* compiled from: PhotoPanels.kt */
    @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.fonts.PhotoPanelsKt$ArticlePhotoPreview$preview$2$1$1", m455f = "PhotoPanels.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
    /* renamed from: com.example.xie.workbench.fonts.PhotoPanelsKt$ArticlePhotoPreview$preview$2$1$1 */
    static final class C13301 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Ref.ObjectRef<Bitmap> $bitmap;
        final /* synthetic */ Context $context;
        final /* synthetic */ PhotoSource $source;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C13301(Ref.ObjectRef<Bitmap> objectRef, Context context, PhotoSource photoSource, Continuation<? super C13301> continuation) {
            super(2, continuation);
            this.$bitmap = objectRef;
            this.$context = context;
            this.$source = photoSource;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C13301(this.$bitmap, this.$context, this.$source, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C13301) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Type inference failed for: r2v3, types: [T, android.graphics.Bitmap] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.$bitmap.element = PhotoImagesKt.loadPhoto(this.$context, this.$source, Videoio.CAP_XIAPI);
            return Unit.INSTANCE;
        }
    }
}
