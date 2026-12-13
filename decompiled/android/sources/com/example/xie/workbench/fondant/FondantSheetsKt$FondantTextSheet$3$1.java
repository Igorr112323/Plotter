package com.example.xie.workbench.fondant;

import android.graphics.Bitmap;
import androidx.compose.runtime.MutableState;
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
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: FondantSheets.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.fondant.FondantSheetsKt$FondantTextSheet$3$1", m455f = "FondantSheets.kt", m456i = {0, 0, 0, 1, 1, 1}, m457l = {81, 82}, m458m = "invokeSuspend", m459n = {"$this$LaunchedEffect", "input", "rendered", "$this$LaunchedEffect", "input", "rendered"}, m460s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2"})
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

    /* JADX WARN: Code duplicated, block: B:36:0x00b0 A[Catch: all -> 0x0021, TryCatch #0 {all -> 0x0021, blocks: (B:7:0x001c, B:34:0x00a2, B:36:0x00b0, B:37:0x00b3, B:41:0x00be, B:43:0x00d0, B:44:0x00d4), top: B:64:0x001c }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:40:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:43:0x00d0 A[Catch: all -> 0x0021, TryCatch #0 {all -> 0x0021, blocks: (B:7:0x001c, B:34:0x00a2, B:36:0x00b0, B:37:0x00b3, B:41:0x00be, B:43:0x00d0, B:44:0x00d4), top: B:64:0x001c }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2, types: [kotlin.jvm.internal.Ref$ObjectRef] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5, types: [kotlin.jvm.internal.Ref$ObjectRef] */
    /* JADX WARN: Type inference failed for: r1v7, types: [kotlin.jvm.internal.Ref$ObjectRef] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.lang.Object, kotlin.jvm.internal.Ref$ObjectRef] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        ?? r1;
        Bitmap bitmap;
        EditorDraft editorDraft;
        EditorDraft editorDraft2;
        Object value;
        Bitmap bitmapFondantTextSheet$lambda$67;
        Object obj2;
        Bitmap bitmap2;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ?? r2 = this.label;
        try {
            if (r2 == 0) {
                ResultKt.throwOnFailure(obj);
                FondantSheetsKt.FondantTextSheet$lambda$77(this.$busy$delegate, false);
                this.$error$delegate.setValue(null);
                editorDraft = this.$candidate;
                if (editorDraft != null) {
                    if (StringsKt.isBlank(editorDraft.getText())) {
                        editorDraft = null;
                    }
                    if (editorDraft != null) {
                        FondantSheetsKt.FondantTextSheet$lambda$77(this.$busy$delegate, true);
                        Ref.ObjectRef objectRef = new Ref.ObjectRef();
                        this.L$0 = coroutineScope;
                        this.L$1 = editorDraft;
                        this.L$2 = objectRef;
                        this.label = 1;
                        r2 = objectRef;
                        if (DelayKt.delay(250L, this) == coroutine_suspended) {
                        }
                        return coroutine_suspended;
                    }
                }
                MutableState<Bitmap> mutableState = this.$preview$delegate;
                MutableState<EditorDraft> mutableState2 = this.$previewed$delegate;
                Bitmap bitmapFondantTextSheet$lambda$68 = FondantSheetsKt.FondantTextSheet$lambda$67(mutableState);
                if (bitmapFondantTextSheet$lambda$68 != null) {
                    bitmapFondantTextSheet$lambda$68.recycle();
                }
                mutableState.setValue(null);
                mutableState2.setValue(null);
                return Unit.INSTANCE;
            }
            if (r2 != 1) {
                if (r2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r1 = (Ref.ObjectRef) this.L$2;
                editorDraft2 = (EditorDraft) this.L$1;
                try {
                    ResultKt.throwOnFailure(obj);
                    r1 = r1;
                    value = ((Result) obj).getValue();
                    bitmapFondantTextSheet$lambda$67 = FondantSheetsKt.FondantTextSheet$lambda$67(this.$preview$delegate);
                    if (bitmapFondantTextSheet$lambda$67 != null) {
                        bitmapFondantTextSheet$lambda$67.recycle();
                    }
                    MutableState<Bitmap> mutableState3 = this.$preview$delegate;
                    if (Result.m8702isFailureimpl(value)) {
                        obj2 = null;
                    } else {
                        obj2 = value;
                    }
                    mutableState3.setValue((Bitmap) obj2);
                    this.$previewed$delegate.setValue(editorDraft2);
                    MutableState<String> mutableState4 = this.$error$delegate;
                    Throwable thM8699exceptionOrNullimpl = Result.m8699exceptionOrNullimpl(value);
                    mutableState4.setValue(thM8699exceptionOrNullimpl != null ? thM8699exceptionOrNullimpl.getMessage() : null);
                    if (!CoroutineScopeKt.isActive(coroutineScope) && (bitmap2 = (Bitmap) r1.element) != null) {
                        bitmap2.recycle();
                    }
                    FondantSheetsKt.FondantTextSheet$lambda$77(this.$busy$delegate, false);
                    return Unit.INSTANCE;
                } catch (Throwable th) {
                    th = th;
                    if (!CoroutineScopeKt.isActive(coroutineScope) && (bitmap = (Bitmap) r1.element) != null) {
                        bitmap.recycle();
                    }
                    FondantSheetsKt.FondantTextSheet$lambda$77(this.$busy$delegate, false);
                    throw th;
                }
            }
            Ref.ObjectRef objectRef2 = (Ref.ObjectRef) this.L$2;
            EditorDraft editorDraft3 = (EditorDraft) this.L$1;
            ResultKt.throwOnFailure(obj);
            editorDraft = editorDraft3;
            r2 = objectRef2;
            this.L$0 = coroutineScope;
            this.L$1 = editorDraft;
            this.L$2 = r2;
            this.label = 2;
            Object objWithContext = BuildersKt.withContext(Dispatchers.getDefault(), new FondantSheetsKt$FondantTextSheet$3$1$result$1(this.$state, editorDraft, r2, null), this);
            if (objWithContext != coroutine_suspended) {
                r1 = r2;
                editorDraft2 = editorDraft;
                obj = objWithContext;
                value = ((Result) obj).getValue();
                bitmapFondantTextSheet$lambda$67 = FondantSheetsKt.FondantTextSheet$lambda$67(this.$preview$delegate);
                if (bitmapFondantTextSheet$lambda$67 != null) {
                    bitmapFondantTextSheet$lambda$67.recycle();
                }
                MutableState<Bitmap> mutableState5 = this.$preview$delegate;
                if (Result.m8702isFailureimpl(value)) {
                    obj2 = null;
                } else {
                    obj2 = value;
                }
                mutableState5.setValue((Bitmap) obj2);
                this.$previewed$delegate.setValue(editorDraft2);
                MutableState<String> mutableState6 = this.$error$delegate;
                Throwable thM8699exceptionOrNullimpl2 = Result.m8699exceptionOrNullimpl(value);
                mutableState6.setValue(thM8699exceptionOrNullimpl2 != null ? thM8699exceptionOrNullimpl2.getMessage() : null);
                if (!CoroutineScopeKt.isActive(coroutineScope)) {
                    bitmap2.recycle();
                }
                FondantSheetsKt.FondantTextSheet$lambda$77(this.$busy$delegate, false);
                return Unit.INSTANCE;
            }
            return coroutine_suspended;
        } catch (Throwable th2) {
            th = th2;
            r1 = r2;
        }
    }
}
