package com.example.xie.workbench.fondant;

import android.graphics.Bitmap;
import com.example.xie.workbench.EditorDraft;
import com.example.xie.workbench.WorkbenchState;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: FondantSheets.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, m444d2 = {"<anonymous>", "Lkotlin/Result;", "Landroid/graphics/Bitmap;", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.fondant.FondantSheetsKt$FondantTextSheet$3$1$result$1", m455f = "FondantSheets.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
final class FondantSheetsKt$FondantTextSheet$3$1$result$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends Bitmap>>, Object> {
    final /* synthetic */ EditorDraft $input;
    final /* synthetic */ Ref.ObjectRef<Bitmap> $rendered;
    final /* synthetic */ WorkbenchState $state;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FondantSheetsKt$FondantTextSheet$3$1$result$1(WorkbenchState workbenchState, EditorDraft editorDraft, Ref.ObjectRef<Bitmap> objectRef, Continuation<? super FondantSheetsKt$FondantTextSheet$3$1$result$1> continuation) {
        super(2, continuation);
        this.$state = workbenchState;
        this.$input = editorDraft;
        this.$rendered = objectRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        FondantSheetsKt$FondantTextSheet$3$1$result$1 fondantSheetsKt$FondantTextSheet$3$1$result$1 = new FondantSheetsKt$FondantTextSheet$3$1$result$1(this.$state, this.$input, this.$rendered, continuation);
        fondantSheetsKt$FondantTextSheet$3$1$result$1.L$0 = obj;
        return fondantSheetsKt$FondantTextSheet$3$1$result$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<? extends Bitmap>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Result<Bitmap>>) continuation);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Result<Bitmap>> continuation) {
        return ((FondantSheetsKt$FondantTextSheet$3$1$result$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Type inference failed for: r3v4, types: [T, android.graphics.Bitmap, java.lang.Object] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM8696constructorimpl;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        WorkbenchState workbenchState = this.$state;
        EditorDraft editorDraft = this.$input;
        Ref.ObjectRef<Bitmap> objectRef = this.$rendered;
        try {
            Result.Companion companion = Result.INSTANCE;
            ?? RenderFondantText = workbenchState.renderFondantText(editorDraft);
            objectRef.element = RenderFondantText;
            objM8696constructorimpl = Result.m8696constructorimpl(RenderFondantText);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM8696constructorimpl = Result.m8696constructorimpl(ResultKt.createFailure(th));
        }
        return Result.m8695boximpl(objM8696constructorimpl);
    }
}
