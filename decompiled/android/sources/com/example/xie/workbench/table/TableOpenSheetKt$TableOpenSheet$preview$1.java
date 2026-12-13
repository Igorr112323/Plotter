package com.example.xie.workbench.table;

import android.graphics.Bitmap;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import com.example.xie.workbench.WorkbenchState;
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

/* compiled from: TableOpenSheet.kt */
@Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.table.TableOpenSheetKt$TableOpenSheet$preview$1", m455f = "TableOpenSheet.kt", m456i = {0}, m457l = {97}, m458m = "invokeSuspend", m459n = {"pending"}, m460s = {"L$0"})
/* loaded from: classes2.dex */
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

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0068, code lost:
    
        if (r10 != null) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x008d, code lost:
    
        com.example.xie.workbench.table.TableOpenSheetKt.TableOpenSheet$lambda$69(r9.$busy$delegate, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0094, code lost:
    
        return kotlin.Unit.INSTANCE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x008a, code lost:
    
        r10.recycle();
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0088, code lost:
    
        if (r10 != null) goto L35;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x007e  */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v5 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r9.label
            r2 = 0
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L25
            if (r1 != r3) goto L1d
            java.lang.Object r0 = r9.L$0
            kotlin.jvm.internal.Ref$ObjectRef r0 = (kotlin.jvm.internal.Ref.ObjectRef) r0
            kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Throwable -> L15 java.lang.Exception -> L18 java.util.concurrent.CancellationException -> L1a
            goto L4d
        L15:
            r10 = move-exception
            goto L9a
        L18:
            r10 = move-exception
            goto L74
        L1a:
            r10 = move-exception
            goto L99
        L1d:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L25:
            kotlin.ResultKt.throwOnFailure(r10)
            kotlin.jvm.internal.Ref$ObjectRef r10 = new kotlin.jvm.internal.Ref$ObjectRef
            r10.<init>()
            kotlinx.coroutines.CoroutineDispatcher r1 = kotlinx.coroutines.Dispatchers.getIO()     // Catch: java.lang.Throwable -> L6b java.lang.Exception -> L70 java.util.concurrent.CancellationException -> L95
            kotlin.coroutines.CoroutineContext r1 = (kotlin.coroutines.CoroutineContext) r1     // Catch: java.lang.Throwable -> L6b java.lang.Exception -> L70 java.util.concurrent.CancellationException -> L95
            com.example.xie.workbench.table.TableOpenSheetKt$TableOpenSheet$preview$1$1 r5 = new com.example.xie.workbench.table.TableOpenSheetKt$TableOpenSheet$preview$1$1     // Catch: java.lang.Throwable -> L6b java.lang.Exception -> L70 java.util.concurrent.CancellationException -> L95
            com.example.xie.workbench.table.TablePdfSource r6 = r9.$current     // Catch: java.lang.Throwable -> L6b java.lang.Exception -> L70 java.util.concurrent.CancellationException -> L95
            int r7 = r9.$index     // Catch: java.lang.Throwable -> L6b java.lang.Exception -> L70 java.util.concurrent.CancellationException -> L95
            r5.<init>(r10, r6, r7, r2)     // Catch: java.lang.Throwable -> L6b java.lang.Exception -> L70 java.util.concurrent.CancellationException -> L95
            kotlin.jvm.functions.Function2 r5 = (kotlin.jvm.functions.Function2) r5     // Catch: java.lang.Throwable -> L6b java.lang.Exception -> L70 java.util.concurrent.CancellationException -> L95
            r6 = r9
            kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6     // Catch: java.lang.Throwable -> L6b java.lang.Exception -> L70 java.util.concurrent.CancellationException -> L95
            r9.L$0 = r10     // Catch: java.lang.Throwable -> L6b java.lang.Exception -> L70 java.util.concurrent.CancellationException -> L95
            r9.label = r3     // Catch: java.lang.Throwable -> L6b java.lang.Exception -> L70 java.util.concurrent.CancellationException -> L95
            java.lang.Object r1 = kotlinx.coroutines.BuildersKt.withContext(r1, r5, r6)     // Catch: java.lang.Throwable -> L6b java.lang.Exception -> L70 java.util.concurrent.CancellationException -> L95
            if (r1 != r0) goto L4c
            return r0
        L4c:
            r0 = r10
        L4d:
            androidx.compose.runtime.MutableState<android.graphics.Bitmap> r10 = r9.$bitmap$delegate     // Catch: java.lang.Throwable -> L15 java.lang.Exception -> L18 java.util.concurrent.CancellationException -> L1a
            com.example.xie.workbench.table.TableOpenSheetKt.access$TableOpenSheet$clearPreview(r10)     // Catch: java.lang.Throwable -> L15 java.lang.Exception -> L18 java.util.concurrent.CancellationException -> L1a
            androidx.compose.runtime.MutableState<android.graphics.Bitmap> r10 = r9.$bitmap$delegate     // Catch: java.lang.Throwable -> L15 java.lang.Exception -> L18 java.util.concurrent.CancellationException -> L1a
            T r1 = r0.element     // Catch: java.lang.Throwable -> L15 java.lang.Exception -> L18 java.util.concurrent.CancellationException -> L1a
            android.graphics.Bitmap r1 = (android.graphics.Bitmap) r1     // Catch: java.lang.Throwable -> L15 java.lang.Exception -> L18 java.util.concurrent.CancellationException -> L1a
            com.example.xie.workbench.table.TableOpenSheetKt.access$TableOpenSheet$lambda$14(r10, r1)     // Catch: java.lang.Throwable -> L15 java.lang.Exception -> L18 java.util.concurrent.CancellationException -> L1a
            r0.element = r2     // Catch: java.lang.Throwable -> L15 java.lang.Exception -> L18 java.util.concurrent.CancellationException -> L1a
            androidx.compose.runtime.MutableIntState r10 = r9.$page$delegate     // Catch: java.lang.Throwable -> L15 java.lang.Exception -> L18 java.util.concurrent.CancellationException -> L1a
            int r1 = r9.$index     // Catch: java.lang.Throwable -> L15 java.lang.Exception -> L18 java.util.concurrent.CancellationException -> L1a
            com.example.xie.workbench.table.TableOpenSheetKt.access$TableOpenSheet$lambda$19(r10, r1)     // Catch: java.lang.Throwable -> L15 java.lang.Exception -> L18 java.util.concurrent.CancellationException -> L1a
            T r10 = r0.element
            android.graphics.Bitmap r10 = (android.graphics.Bitmap) r10
            if (r10 == 0) goto L8d
            goto L8a
        L6b:
            r0 = move-exception
            r8 = r0
            r0 = r10
            r10 = r8
            goto L9a
        L70:
            r0 = move-exception
            r8 = r0
            r0 = r10
            r10 = r8
        L74:
            com.example.xie.workbench.WorkbenchState r1 = r9.$state     // Catch: java.lang.Throwable -> L15
            androidx.compose.runtime.MutableState<java.lang.String> r2 = r9.$status$delegate     // Catch: java.lang.Throwable -> L15
            java.lang.String r10 = r10.getMessage()     // Catch: java.lang.Throwable -> L15
            if (r10 != 0) goto L81
            java.lang.String r10 = "预览失败，请重新选择"
        L81:
            com.example.xie.workbench.table.TableOpenSheetKt.access$TableOpenSheet$showError(r1, r2, r10)     // Catch: java.lang.Throwable -> L15
            T r10 = r0.element
            android.graphics.Bitmap r10 = (android.graphics.Bitmap) r10
            if (r10 == 0) goto L8d
        L8a:
            r10.recycle()
        L8d:
            androidx.compose.runtime.MutableState<java.lang.Boolean> r9 = r9.$busy$delegate
            com.example.xie.workbench.table.TableOpenSheetKt.access$TableOpenSheet$lambda$69(r9, r4)
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        L95:
            r0 = move-exception
            r8 = r0
            r0 = r10
            r10 = r8
        L99:
            throw r10     // Catch: java.lang.Throwable -> L15
        L9a:
            T r0 = r0.element
            android.graphics.Bitmap r0 = (android.graphics.Bitmap) r0
            if (r0 == 0) goto La3
            r0.recycle()
        La3:
            androidx.compose.runtime.MutableState<java.lang.Boolean> r9 = r9.$busy$delegate
            com.example.xie.workbench.table.TableOpenSheetKt.access$TableOpenSheet$lambda$69(r9, r4)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.table.TableOpenSheetKt$TableOpenSheet$preview$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* compiled from: TableOpenSheet.kt */
    @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.table.TableOpenSheetKt$TableOpenSheet$preview$1$1", m455f = "TableOpenSheet.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
    /* renamed from: com.example.xie.workbench.table.TableOpenSheetKt$TableOpenSheet$preview$1$1 */
    static final class C14191 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ TablePdfSource $current;
        final /* synthetic */ int $index;
        final /* synthetic */ Ref.ObjectRef<Bitmap> $pending;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C14191(Ref.ObjectRef<Bitmap> objectRef, TablePdfSource tablePdfSource, int i, Continuation<? super C14191> continuation) {
            super(2, continuation);
            this.$pending = objectRef;
            this.$current = tablePdfSource;
            this.$index = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C14191(this.$pending, this.$current, this.$index, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C14191) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
