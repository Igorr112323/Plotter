package com.example.xie.workbench.lesson;

import android.graphics.Bitmap;
import androidx.compose.runtime.MutableState;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.opencv.imgproc.Imgproc;

/* compiled from: LessonScanDialog.kt */
@Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.lesson.LessonScanDialogKt$LessonScanDialog$2$1", m455f = "LessonScanDialog.kt", m456i = {}, m457l = {Imgproc.COLOR_RGB2YUV}, m458m = "invokeSuspend", m459n = {}, m460s = {})
/* loaded from: classes2.dex */
final class LessonScanDialogKt$LessonScanDialog$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Boolean> $adjusting$delegate;
    final /* synthetic */ float[] $crop;
    final /* synthetic */ MutableState<Bitmap> $finished$delegate;
    final /* synthetic */ Bitmap $photo;
    final /* synthetic */ MutableState<Boolean> $renderError$delegate;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LessonScanDialogKt$LessonScanDialog$2$1(Bitmap bitmap, float[] fArr, MutableState<Boolean> mutableState, MutableState<Bitmap> mutableState2, MutableState<Boolean> mutableState3, Continuation<? super LessonScanDialogKt$LessonScanDialog$2$1> continuation) {
        super(2, continuation);
        this.$photo = bitmap;
        this.$crop = fArr;
        this.$adjusting$delegate = mutableState;
        this.$finished$delegate = mutableState2;
        this.$renderError$delegate = mutableState3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LessonScanDialogKt$LessonScanDialog$2$1(this.$photo, this.$crop, this.$adjusting$delegate, this.$finished$delegate, this.$renderError$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((LessonScanDialogKt$LessonScanDialog$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean LessonScanDialog$lambda$10;
        MutableState<Bitmap> mutableState;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (this.$photo != null && this.$crop != null) {
                    LessonScanDialog$lambda$10 = LessonScanDialogKt.LessonScanDialog$lambda$10(this.$adjusting$delegate);
                    if (!LessonScanDialog$lambda$10) {
                        MutableState<Bitmap> mutableState2 = this.$finished$delegate;
                        this.L$0 = mutableState2;
                        this.label = 1;
                        Object withContext = BuildersKt.withContext(Dispatchers.getDefault(), new C13501(this.$photo, this.$crop, null), this);
                        if (withContext == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        mutableState = mutableState2;
                        obj = withContext;
                    }
                }
                return Unit.INSTANCE;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mutableState = (MutableState) this.L$0;
            ResultKt.throwOnFailure(obj);
            mutableState.setValue((Bitmap) obj);
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
            LessonScanDialogKt.LessonScanDialog$lambda$24(this.$renderError$delegate, true);
        }
        return Unit.INSTANCE;
    }

    /* compiled from: LessonScanDialog.kt */
    @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "Landroid/graphics/Bitmap;", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.lesson.LessonScanDialogKt$LessonScanDialog$2$1$1", m455f = "LessonScanDialog.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
    /* renamed from: com.example.xie.workbench.lesson.LessonScanDialogKt$LessonScanDialog$2$1$1 */
    static final class C13501 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Bitmap>, Object> {
        final /* synthetic */ float[] $crop;
        final /* synthetic */ Bitmap $photo;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C13501(Bitmap bitmap, float[] fArr, Continuation<? super C13501> continuation) {
            super(2, continuation);
            this.$photo = bitmap;
            this.$crop = fArr;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C13501(this.$photo, this.$crop, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Bitmap> continuation) {
            return ((C13501) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return LessonPaperScan.INSTANCE.render(this.$photo, this.$crop);
        }
    }
}
