package com.example.xie.workbench.table;

import android.graphics.Bitmap;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import com.example.xie.workbench.WorkbenchState;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: TableOpenSheet.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.table.TableOpenSheetKt$TableOpenSheet$preview$1", m455f = "TableOpenSheet.kt", m456i = {0}, m457l = {97}, m458m = "invokeSuspend", m459n = {"pending"}, m460s = {"L$0"})
final class TableOpenSheetKt$TableOpenSheet$preview$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Bitmap> $bitmap$delegate;
    final /* synthetic */ MutableState<Boolean> $busy$delegate;
    final /* synthetic */ TablePdfSource $current;
    final /* synthetic */ int $index;
    final /* synthetic */ MutableIntState $page$delegate;
    final /* synthetic */ WorkbenchState $state;
    final /* synthetic */ MutableState<String> $status$delegate;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TableOpenSheetKt$TableOpenSheet$preview$1(int i, TablePdfSource tablePdfSource, MutableState<Bitmap> mutableState, MutableIntState mutableIntState, WorkbenchState workbenchState, MutableState<String> mutableState2, MutableState<Boolean> mutableState3, Continuation<? super TableOpenSheetKt$TableOpenSheet$preview$1> continuation) {
        super(2, continuation);
        this.$index = i;
        this.$current = tablePdfSource;
        this.$bitmap$delegate = mutableState;
        this.$page$delegate = mutableIntState;
        this.$state = workbenchState;
        this.$status$delegate = mutableState2;
        this.$busy$delegate = mutableState3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TableOpenSheetKt$TableOpenSheet$preview$1(this.$index, this.$current, this.$bitmap$delegate, this.$page$delegate, this.$state, this.$status$delegate, this.$busy$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TableOpenSheetKt$TableOpenSheet$preview$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x007e  */
    /* JADX WARN: Code duplicated, block: B:35:0x008a A[PHI: r10
      0x008a: PHI (r10v15 android.graphics.Bitmap) = (r10v11 android.graphics.Bitmap), (r10v20 android.graphics.Bitmap) binds: [B:34:0x0088, B:23:0x0068] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v5 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Ref.ObjectRef objectRef;
        Exception e;
        String message;
        Bitmap bitmap;
        Ref.ObjectRef coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                try {
                    this.L$0 = objectRef2;
                    this.label = 1;
                    if (BuildersKt.withContext(Dispatchers.getIO(), new C21961(objectRef2, this.$current, this.$index, null), this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    objectRef = objectRef2;
                } catch (CancellationException e2) {
                    throw e2;
                } catch (Exception e3) {
                    objectRef = objectRef2;
                    e = e3;
                    WorkbenchState workbenchState = this.$state;
                    MutableState<String> mutableState = this.$status$delegate;
                    message = e.getMessage();
                    if (message == null) {
                        message = "预览失败，请重新选择";
                    }
                    TableOpenSheetKt.TableOpenSheet$showError(workbenchState, mutableState, message);
                    bitmap = (Bitmap) objectRef.element;
                    if (bitmap != null) {
                        bitmap.recycle();
                    }
                } catch (Throwable th) {
                    coroutine_suspended = objectRef2;
                    th = th;
                    Bitmap bitmap2 = (Bitmap) coroutine_suspended.element;
                    if (bitmap2 != null) {
                        bitmap2.recycle();
                    }
                    TableOpenSheetKt.TableOpenSheet$lambda$69(this.$busy$delegate, false);
                    throw th;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                objectRef = (Ref.ObjectRef) this.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                } catch (CancellationException e4) {
                    throw e4;
                } catch (Exception e5) {
                    e = e5;
                    WorkbenchState workbenchState2 = this.$state;
                    MutableState<String> mutableState2 = this.$status$delegate;
                    message = e.getMessage();
                    if (message == null) {
                        message = "预览失败，请重新选择";
                    }
                    TableOpenSheetKt.TableOpenSheet$showError(workbenchState2, mutableState2, message);
                    bitmap = (Bitmap) objectRef.element;
                    if (bitmap != null) {
                        bitmap.recycle();
                    }
                }
            }
            TableOpenSheetKt.TableOpenSheet$clearPreview(this.$bitmap$delegate);
            this.$bitmap$delegate.setValue((Bitmap) objectRef.element);
            objectRef.element = null;
            this.$page$delegate.setIntValue(this.$index);
            bitmap = (Bitmap) objectRef.element;
            if (bitmap != null) {
                bitmap.recycle();
            }
            TableOpenSheetKt.TableOpenSheet$lambda$69(this.$busy$delegate, false);
            return Unit.INSTANCE;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: renamed from: com.example.xie.workbench.table.TableOpenSheetKt$TableOpenSheet$preview$1$1 */
    /* JADX INFO: compiled from: TableOpenSheet.kt */
    @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.table.TableOpenSheetKt$TableOpenSheet$preview$1$1", m455f = "TableOpenSheet.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
    static final class C21961 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ TablePdfSource $current;
        final /* synthetic */ int $index;
        final /* synthetic */ Ref.ObjectRef<Bitmap> $pending;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C21961(Ref.ObjectRef<Bitmap> objectRef, TablePdfSource tablePdfSource, int i, Continuation<? super C21961> continuation) {
            super(2, continuation);
            this.$pending = objectRef;
            this.$current = tablePdfSource;
            this.$index = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C21961(this.$pending, this.$current, this.$index, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C21961) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Type inference failed for: r1v3, types: [T, android.graphics.Bitmap] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.$pending.element = this.$current.render(this.$index);
            return Unit.INSTANCE;
        }
    }
}
