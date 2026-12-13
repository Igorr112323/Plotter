package com.example.xie.workbench.lesson;

import android.content.Context;
import androidx.compose.runtime.MutableState;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.opencv.imgproc.Imgproc;

/* JADX INFO: compiled from: LessonSheets.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, m444d2 = {"<anonymous>", "", "Lcom/example/xie/workbench/lesson/LessonPage;", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.lesson.LessonSheetsKt$LessonAddSheet$addPages$1$pages$1", m455f = "LessonSheets.kt", m456i = {}, m457l = {Imgproc.COLOR_YUV2BGRA_NV12, 97}, m458m = "invokeSuspend", m459n = {}, m460s = {})
final class LessonSheetsKt$LessonAddSheet$addPages$1$pages$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends LessonPage>>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ float[] $crop;
    final /* synthetic */ boolean $recognize;
    final /* synthetic */ int $requestFirst;
    final /* synthetic */ Float $requestHeight;
    final /* synthetic */ int $requestLast;
    final /* synthetic */ int $requestRotation;
    final /* synthetic */ Float $requestWidth;
    final /* synthetic */ CoroutineScope $scope;
    final /* synthetic */ String $source;
    final /* synthetic */ MutableState<String> $status$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LessonSheetsKt$LessonAddSheet$addPages$1$pages$1(float[] fArr, Context context, String str, Float f, Float f2, int i, boolean z, int i2, int i3, CoroutineScope coroutineScope, MutableState<String> mutableState, Continuation<? super LessonSheetsKt$LessonAddSheet$addPages$1$pages$1> continuation) {
        super(2, continuation);
        this.$crop = fArr;
        this.$context = context;
        this.$source = str;
        this.$requestWidth = f;
        this.$requestHeight = f2;
        this.$requestRotation = i;
        this.$recognize = z;
        this.$requestFirst = i2;
        this.$requestLast = i3;
        this.$scope = coroutineScope;
        this.$status$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LessonSheetsKt$LessonAddSheet$addPages$1$pages$1(this.$crop, this.$context, this.$source, this.$requestWidth, this.$requestHeight, this.$requestRotation, this.$recognize, this.$requestFirst, this.$requestLast, this.$scope, this.$status$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends LessonPage>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super List<LessonPage>>) continuation);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<LessonPage>> continuation) {
        return ((LessonSheetsKt$LessonAddSheet$addPages$1$pages$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0050, code lost:
    
        if (r14 == r0) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x008e, code lost:
    
        if (r14 == r0) goto L19;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) throws java.lang.Throwable {
        /*
            r13 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r13.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1f
            if (r1 == r3) goto L1b
            if (r1 != r2) goto L13
            kotlin.ResultKt.throwOnFailure(r14)
            goto L91
        L13:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L1b:
            kotlin.ResultKt.throwOnFailure(r14)
            goto L53
        L1f:
            kotlin.ResultKt.throwOnFailure(r14)
            float[] r14 = r13.$crop
            java.lang.String r1 = "parse(...)"
            if (r14 == 0) goto L56
            com.example.xie.workbench.lesson.LessonImageImport r4 = com.example.xie.workbench.lesson.LessonImageImport.INSTANCE
            android.content.Context r5 = r13.$context
            java.lang.String r14 = r13.$source
            android.net.Uri r6 = android.net.Uri.parse(r14)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r1)
            java.lang.Float r14 = r13.$requestWidth
            float r7 = r14.floatValue()
            java.lang.Float r14 = r13.$requestHeight
            float r8 = r14.floatValue()
            int r9 = r13.$requestRotation
            float[] r10 = r13.$crop
            boolean r11 = r13.$recognize
            r12 = r13
            kotlin.coroutines.Continuation r12 = (kotlin.coroutines.Continuation) r12
            r13.label = r3
            java.lang.Object r14 = r4.readCamera$app(r5, r6, r7, r8, r9, r10, r11, r12)
            if (r14 != r0) goto L53
            goto L90
        L53:
            java.util.List r14 = (java.util.List) r14
            return r14
        L56:
            r14 = r1
            com.example.xie.workbench.lesson.LessonImageImport r1 = com.example.xie.workbench.lesson.LessonImageImport.INSTANCE
            r3 = r2
            android.content.Context r2 = r13.$context
            java.lang.String r4 = r13.$source
            android.net.Uri r4 = android.net.Uri.parse(r4)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r14)
            java.lang.Float r14 = r13.$requestWidth
            float r14 = r14.floatValue()
            java.lang.Float r5 = r13.$requestHeight
            float r5 = r5.floatValue()
            int r6 = r13.$requestRotation
            boolean r7 = r13.$recognize
            int r8 = r13.$requestFirst
            int r9 = r13.$requestLast
            kotlinx.coroutines.CoroutineScope r10 = r13.$scope
            androidx.compose.runtime.MutableState<java.lang.String> r11 = r13.$status$delegate
            r12 = r10
            com.example.xie.workbench.lesson.LessonSheetsKt$LessonAddSheet$addPages$1$pages$1$$ExternalSyntheticLambda0 r10 = new com.example.xie.workbench.lesson.LessonSheetsKt$LessonAddSheet$addPages$1$pages$1$$ExternalSyntheticLambda0
            r10.<init>()
            r11 = r13
            kotlin.coroutines.Continuation r11 = (kotlin.coroutines.Continuation) r11
            r13.label = r3
            r3 = r4
            r4 = r14
            java.lang.Object r14 = r1.read(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            if (r14 != r0) goto L91
        L90:
            return r0
        L91:
            java.util.List r14 = (java.util.List) r14
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.lesson.LessonSheetsKt$LessonAddSheet$addPages$1$pages$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    static final Unit invokeSuspend$lambda$0(CoroutineScope coroutineScope, MutableState mutableState, String str) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new LessonSheetsKt$LessonAddSheet$addPages$1$pages$1$1$1(str, mutableState, null), 3, null);
        return Unit.INSTANCE;
    }
}
