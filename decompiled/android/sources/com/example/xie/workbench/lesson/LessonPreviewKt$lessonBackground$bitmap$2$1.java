package com.example.xie.workbench.lesson;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.Base64;
import androidx.compose.runtime.ProduceStateScope;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: LessonPreview.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H\n"}, m444d2 = {"<anonymous>", "", "Landroidx/compose/runtime/ProduceStateScope;", "Landroid/graphics/Bitmap;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.lesson.LessonPreviewKt$lessonBackground$bitmap$2$1", m455f = "LessonPreview.kt", m456i = {0}, m457l = {35}, m458m = "invokeSuspend", m459n = {"$this$produceState"}, m460s = {"L$0"})
final class LessonPreviewKt$lessonBackground$bitmap$2$1 extends SuspendLambda implements Function2<ProduceStateScope<Bitmap>, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $encoded;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LessonPreviewKt$lessonBackground$bitmap$2$1(String str, Continuation<? super LessonPreviewKt$lessonBackground$bitmap$2$1> continuation) {
        super(2, continuation);
        this.$encoded = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        LessonPreviewKt$lessonBackground$bitmap$2$1 lessonPreviewKt$lessonBackground$bitmap$2$1 = new LessonPreviewKt$lessonBackground$bitmap$2$1(this.$encoded, continuation);
        lessonPreviewKt$lessonBackground$bitmap$2$1.L$0 = obj;
        return lessonPreviewKt$lessonBackground$bitmap$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ProduceStateScope<Bitmap> produceStateScope, Continuation<? super Unit> continuation) {
        return ((LessonPreviewKt$lessonBackground$bitmap$2$1) create(produceStateScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: renamed from: com.example.xie.workbench.lesson.LessonPreviewKt$lessonBackground$bitmap$2$1$1 */
    /* JADX INFO: compiled from: LessonPreview.kt */
    @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "Landroid/graphics/Bitmap;", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.lesson.LessonPreviewKt$lessonBackground$bitmap$2$1$1", m455f = "LessonPreview.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
    static final class C20831 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Bitmap>, Object> {
        final /* synthetic */ String $encoded;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C20831(String str, Continuation<? super C20831> continuation) {
            super(2, continuation);
            this.$encoded = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C20831 c20831 = new C20831(this.$encoded, continuation);
            c20831.L$0 = obj;
            return c20831;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Bitmap> continuation) {
            return ((C20831) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM8696constructorimpl;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            String str = this.$encoded;
            try {
                Result.Companion companion = Result.INSTANCE;
                byte[] bArrDecode = Base64.decode(str, 2);
                objM8696constructorimpl = Result.m8696constructorimpl(BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM8696constructorimpl = Result.m8696constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m8702isFailureimpl(objM8696constructorimpl)) {
                return null;
            }
            return objM8696constructorimpl;
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Bitmap bitmap;
        ProduceStateScope produceStateScope = (ProduceStateScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            bitmap = null;
            if (this.$encoded.length() != 0) {
                this.L$0 = SpillingKt.nullOutSpilledVariable(produceStateScope);
                this.L$1 = produceStateScope;
                this.label = 1;
                obj = BuildersKt.withContext(Dispatchers.getDefault(), new C20831(this.$encoded, null), this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            produceStateScope.setValue(bitmap);
            return Unit.INSTANCE;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ProduceStateScope produceStateScope2 = (ProduceStateScope) this.L$1;
        ResultKt.throwOnFailure(obj);
        produceStateScope = produceStateScope2;
        bitmap = (Bitmap) obj;
        produceStateScope.setValue(bitmap);
        return Unit.INSTANCE;
    }
}
