package com.example.xie.workbench.table;

import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import com.example.xie.workbench.CreationMode;
import com.example.xie.workbench.EditorDraft;
import com.example.xie.workbench.WorkbenchState;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* compiled from: TableOpenSheet.kt */
@Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.table.TableOpenSheetKt$TableOpenSheet$5$1$1$1", m455f = "TableOpenSheet.kt", m456i = {}, m457l = {171}, m458m = "invokeSuspend", m459n = {}, m460s = {})
/* loaded from: classes2.dex */
final class TableOpenSheetKt$TableOpenSheet$5$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableIntState $action$delegate;
    final /* synthetic */ MutableState<Boolean> $busy$delegate;
    final /* synthetic */ boolean $contentOnly;
    final /* synthetic */ TablePdfSource $current;
    final /* synthetic */ PdfImportOptions $options;
    final /* synthetic */ EditorDraft $originalDraft;
    final /* synthetic */ MutableState<String> $range$delegate;
    final /* synthetic */ State<Function2<String, String, Unit>> $rememberRecovery$delegate;
    final /* synthetic */ CoroutineScope $scope;
    final /* synthetic */ WorkbenchState $state;
    final /* synthetic */ MutableState<String> $status$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    TableOpenSheetKt$TableOpenSheet$5$1$1$1(WorkbenchState workbenchState, MutableState<Boolean> mutableState, MutableState<String> mutableState2, TablePdfSource tablePdfSource, boolean z, EditorDraft editorDraft, PdfImportOptions pdfImportOptions, MutableState<String> mutableState3, CoroutineScope coroutineScope, MutableIntState mutableIntState, State<? extends Function2<? super String, ? super String, Unit>> state, Continuation<? super TableOpenSheetKt$TableOpenSheet$5$1$1$1> continuation) {
        super(2, continuation);
        this.$state = workbenchState;
        this.$busy$delegate = mutableState;
        this.$status$delegate = mutableState2;
        this.$current = tablePdfSource;
        this.$contentOnly = z;
        this.$originalDraft = editorDraft;
        this.$options = pdfImportOptions;
        this.$range$delegate = mutableState3;
        this.$scope = coroutineScope;
        this.$action$delegate = mutableIntState;
        this.$rememberRecovery$delegate = state;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TableOpenSheetKt$TableOpenSheet$5$1$1$1(this.$state, this.$busy$delegate, this.$status$delegate, this.$current, this.$contentOnly, this.$originalDraft, this.$options, this.$range$delegate, this.$scope, this.$action$delegate, this.$rememberRecovery$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TableOpenSheetKt$TableOpenSheet$5$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Function2 TableOpenSheet$lambda$15;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            try {
                try {
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        TableOpenSheetKt.TableOpenSheet$lambda$69(this.$busy$delegate, true);
                        this.$status$delegate.setValue(null);
                        this.label = 1;
                        obj = BuildersKt.withContext(Dispatchers.getIO(), new TableOpenSheetKt$TableOpenSheet$5$1$1$1$pages$1(this.$current, this.$contentOnly, this.$originalDraft, this.$options, this.$range$delegate, this.$scope, this.$status$delegate, null), this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    final List list = (List) obj;
                    WorkbenchState workbenchState = this.$state;
                    CreationMode creationMode = CreationMode.TABLE;
                    final boolean z = this.$contentOnly;
                    final EditorDraft editorDraft = this.$originalDraft;
                    final MutableIntState mutableIntState = this.$action$delegate;
                    workbenchState.updateDraft(creationMode, new Function1() { // from class: com.example.xie.workbench.table.TableOpenSheetKt$TableOpenSheet$5$1$1$1$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return TableOpenSheetKt$TableOpenSheet$5$1$1$1.invokeSuspend$lambda$1(z, editorDraft, list, mutableIntState, (EditorDraft) obj2);
                        }
                    });
                    TableOpenSheet$lambda$15 = TableOpenSheetKt.TableOpenSheet$lambda$15(this.$rememberRecovery$delegate);
                    TableOpenSheet$lambda$15.invoke(null, null);
                    this.$state.setSheet(null);
                } catch (CancellationException e) {
                    throw e;
                }
            } catch (Exception e2) {
                WorkbenchState workbenchState2 = this.$state;
                MutableState<String> mutableState = this.$status$delegate;
                String message = e2.getMessage();
                if (message == null) {
                    message = "导入失败，请检查PDF";
                }
                TableOpenSheetKt.TableOpenSheet$showError(workbenchState2, mutableState, message);
            }
            TableOpenSheetKt.TableOpenSheet$lambda$69(this.$busy$delegate, false);
            return Unit.INSTANCE;
        } catch (Throwable th) {
            TableOpenSheetKt.TableOpenSheet$lambda$69(this.$busy$delegate, false);
            throw th;
        }
    }

    static final EditorDraft invokeSuspend$lambda$1(boolean z, EditorDraft editorDraft, List list, MutableIntState mutableIntState, EditorDraft editorDraft2) {
        int TableOpenSheet$lambda$62;
        if (z && (!Intrinsics.areEqual(editorDraft2.getLesson(), editorDraft.getLesson()) || editorDraft2.getPage() != editorDraft.getPage())) {
            throw new IllegalArgumentException("目标表格已变化，请重新导入".toString());
        }
        TableOpenSheet$lambda$62 = TableOpenSheetKt.TableOpenSheet$lambda$62(mutableIntState);
        return TablePdfImportKt.importTablePages(editorDraft2, list, TableOpenSheet$lambda$62);
    }
}
