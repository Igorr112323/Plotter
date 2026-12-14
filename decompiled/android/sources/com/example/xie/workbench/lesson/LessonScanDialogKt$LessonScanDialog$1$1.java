package com.example.xie.workbench.lesson;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: LessonScanDialog.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.lesson.LessonScanDialogKt$LessonScanDialog$1$1", m455f = "LessonScanDialog.kt", m456i = {0}, m457l = {64}, m458m = "invokeSuspend", m459n = {"needsCorners"}, m460s = {"I$0"})
final class LessonScanDialogKt$LessonScanDialog$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Boolean> $adjusting$delegate;
    final /* synthetic */ Context $context;
    final /* synthetic */ MutableState<float[]> $corners$delegate;
    final /* synthetic */ MutableState<Boolean> $loadError$delegate;
    final /* synthetic */ MutableState<Bitmap> $original$delegate;
    final /* synthetic */ MutableIntState $rotation$delegate;
    final /* synthetic */ Uri $source;
    int I$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LessonScanDialogKt$LessonScanDialog$1$1(MutableState<float[]> mutableState, Context context, Uri uri, MutableIntState mutableIntState, MutableState<Boolean> mutableState2, MutableState<Bitmap> mutableState3, MutableState<Boolean> mutableState4, Continuation<? super LessonScanDialogKt$LessonScanDialog$1$1> continuation) {
        super(2, continuation);
        this.$corners$delegate = mutableState;
        this.$context = context;
        this.$source = uri;
        this.$rotation$delegate = mutableIntState;
        this.$adjusting$delegate = mutableState2;
        this.$original$delegate = mutableState3;
        this.$loadError$delegate = mutableState4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LessonScanDialogKt$LessonScanDialog$1$1(this.$corners$delegate, this.$context, this.$source, this.$rotation$delegate, this.$adjusting$delegate, this.$original$delegate, this.$loadError$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((LessonScanDialogKt$LessonScanDialog$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r7v2 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ?? r0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ?? r7 = LessonScanDialogKt.LessonScanDialog$lambda$2(this.$corners$delegate) == null ? 1 : 0;
                this.I$0 = r7;
                this.label = 1;
                obj = BuildersKt.withContext(Dispatchers.getIO(), new C20851(this.$context, this.$source, r7, this.$rotation$delegate, null), this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                r0 = r7;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int i2 = this.I$0;
                ResultKt.throwOnFailure(obj);
                r0 = i2;
            }
            Pair pair = (Pair) obj;
            Bitmap bitmap = (Bitmap) pair.component1();
            float[] fArr = (float[]) pair.component2();
            if (r0 != 0) {
                this.$corners$delegate.setValue(fArr == null ? LessonPaperScan.INSTANCE.fullPhoto() : fArr);
                LessonScanDialogKt.LessonScanDialog$lambda$11(this.$adjusting$delegate, fArr == null);
            }
            this.$original$delegate.setValue(bitmap);
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
            LessonScanDialogKt.LessonScanDialog$lambda$17(this.$loadError$delegate, true);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.example.xie.workbench.lesson.LessonScanDialogKt$LessonScanDialog$1$1$1 */
    /* JADX INFO: compiled from: LessonScanDialog.kt */
    @Metadata(m443d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0014\n\u0002\u0018\u0002\u0010\u0000\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001*\u00020\u0004H\n"}, m444d2 = {"<anonymous>", "Lkotlin/Pair;", "Landroid/graphics/Bitmap;", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.lesson.LessonScanDialogKt$LessonScanDialog$1$1$1", m455f = "LessonScanDialog.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
    static final class C20851 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Pair<? extends Bitmap, ? extends float[]>>, Object> {
        final /* synthetic */ Context $context;
        final /* synthetic */ boolean $needsCorners;
        final /* synthetic */ MutableIntState $rotation$delegate;
        final /* synthetic */ Uri $source;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C20851(Context context, Uri uri, boolean z, MutableIntState mutableIntState, Continuation<? super C20851> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$source = uri;
            this.$needsCorners = z;
            this.$rotation$delegate = mutableIntState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C20851(this.$context, this.$source, this.$needsCorners, this.$rotation$delegate, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Pair<? extends Bitmap, ? extends float[]>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super Pair<Bitmap, float[]>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Pair<Bitmap, float[]>> continuation) {
            return ((C20851) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Exception {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                Bitmap bitmapDecode = LessonPaperScan.INSTANCE.decode(this.$context, this.$source, 1200, LessonScanDialogKt.LessonScanDialog$lambda$6(this.$rotation$delegate));
                try {
                    return TuplesKt.m451to(bitmapDecode, this.$needsCorners ? LessonPaperScan.INSTANCE.findPaper(bitmapDecode) : null);
                } catch (Exception e) {
                    bitmapDecode.recycle();
                    throw e;
                }
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
