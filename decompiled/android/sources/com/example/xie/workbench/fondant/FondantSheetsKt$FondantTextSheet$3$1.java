package com.example.xie.workbench.fondant;

import android.graphics.Bitmap;
import androidx.compose.runtime.MutableState;
import com.example.xie.workbench.EditorDraft;
import com.example.xie.workbench.WorkbenchState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: FondantSheets.kt */
@Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.fondant.FondantSheetsKt$FondantTextSheet$3$1", m455f = "FondantSheets.kt", m456i = {0, 0, 0, 1, 1, 1}, m457l = {81, 82}, m458m = "invokeSuspend", m459n = {"$this$LaunchedEffect", "input", "rendered", "$this$LaunchedEffect", "input", "rendered"}, m460s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2"})
/* loaded from: classes2.dex */
final class FondantSheetsKt$FondantTextSheet$3$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Boolean> $busy$delegate;
    final /* synthetic */ EditorDraft $candidate;
    final /* synthetic */ MutableState<String> $error$delegate;
    final /* synthetic */ MutableState<Bitmap> $preview$delegate;
    final /* synthetic */ MutableState<EditorDraft> $previewed$delegate;
    final /* synthetic */ WorkbenchState $state;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FondantSheetsKt$FondantTextSheet$3$1(EditorDraft editorDraft, MutableState<Boolean> mutableState, MutableState<String> mutableState2, MutableState<Bitmap> mutableState3, MutableState<EditorDraft> mutableState4, WorkbenchState workbenchState, Continuation<? super FondantSheetsKt$FondantTextSheet$3$1> continuation) {
        super(2, continuation);
        this.$candidate = editorDraft;
        this.$busy$delegate = mutableState;
        this.$error$delegate = mutableState2;
        this.$preview$delegate = mutableState3;
        this.$previewed$delegate = mutableState4;
        this.$state = workbenchState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        FondantSheetsKt$FondantTextSheet$3$1 fondantSheetsKt$FondantTextSheet$3$1 = new FondantSheetsKt$FondantTextSheet$3$1(this.$candidate, this.$busy$delegate, this.$error$delegate, this.$preview$delegate, this.$previewed$delegate, this.$state, continuation);
        fondantSheetsKt$FondantTextSheet$3$1.L$0 = obj;
        return fondantSheetsKt$FondantTextSheet$3$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((FondantSheetsKt$FondantTextSheet$3$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x00b0 A[Catch: all -> 0x0021, TryCatch #0 {all -> 0x0021, blocks: (B:8:0x001c, B:9:0x00a2, B:11:0x00b0, B:12:0x00b3, B:15:0x00be, B:17:0x00d0, B:18:0x00d4), top: B:7:0x001c }] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00d0 A[Catch: all -> 0x0021, TryCatch #0 {all -> 0x0021, blocks: (B:8:0x001c, B:9:0x00a2, B:11:0x00b0, B:12:0x00b3, B:15:0x00be, B:17:0x00d0, B:18:0x00d4), top: B:7:0x001c }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00bd  */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.lang.Object, kotlin.jvm.internal.Ref$ObjectRef] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            Method dump skipped, instructions count: 281
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.fondant.FondantSheetsKt$FondantTextSheet$3$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
