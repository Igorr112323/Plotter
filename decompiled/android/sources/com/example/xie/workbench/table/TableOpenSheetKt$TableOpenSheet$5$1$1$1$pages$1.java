package com.example.xie.workbench.table;

import androidx.compose.runtime.MutableState;
import com.example.xie.workbench.EditorDraft;
import com.example.xie.workbench.lesson.LessonPage;
import com.example.xie.workbench.table.TablePdfSource;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: TableOpenSheet.kt */
@Metadata(m443d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, m444d2 = {"<anonymous>", "", "Lcom/example/xie/workbench/lesson/LessonPage;", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.table.TableOpenSheetKt$TableOpenSheet$5$1$1$1$pages$1", m455f = "TableOpenSheet.kt", m456i = {0, 0}, m457l = {174}, m458m = "invokeSuspend", m459n = {"indices", "targets"}, m460s = {"L$0", "L$1"})
/* loaded from: classes2.dex */
final class TableOpenSheetKt$TableOpenSheet$5$1$1$1$pages$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends LessonPage>>, Object> {
    final /* synthetic */ boolean $contentOnly;
    final /* synthetic */ TablePdfSource $current;
    final /* synthetic */ PdfImportOptions $options;
    final /* synthetic */ EditorDraft $originalDraft;
    final /* synthetic */ MutableState<String> $range$delegate;
    final /* synthetic */ CoroutineScope $scope;
    final /* synthetic */ MutableState<String> $status$delegate;
    Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TableOpenSheetKt$TableOpenSheet$5$1$1$1$pages$1(TablePdfSource tablePdfSource, boolean z, EditorDraft editorDraft, PdfImportOptions pdfImportOptions, MutableState<String> mutableState, CoroutineScope coroutineScope, MutableState<String> mutableState2, Continuation<? super TableOpenSheetKt$TableOpenSheet$5$1$1$1$pages$1> continuation) {
        super(2, continuation);
        this.$current = tablePdfSource;
        this.$contentOnly = z;
        this.$originalDraft = editorDraft;
        this.$options = pdfImportOptions;
        this.$range$delegate = mutableState;
        this.$scope = coroutineScope;
        this.$status$delegate = mutableState2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TableOpenSheetKt$TableOpenSheet$5$1$1$1$pages$1(this.$current, this.$contentOnly, this.$originalDraft, this.$options, this.$range$delegate, this.$scope, this.$status$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends LessonPage>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super List<LessonPage>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<LessonPage>> continuation) {
        return ((TableOpenSheetKt$TableOpenSheet$5$1$1$1$pages$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String TableOpenSheet$lambda$38;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        TablePdfSource.Companion companion = TablePdfSource.INSTANCE;
        TableOpenSheet$lambda$38 = TableOpenSheetKt.TableOpenSheet$lambda$38(this.$range$delegate);
        List<Integer> pageRange = companion.pageRange(TableOpenSheet$lambda$38, this.$current.getPageCount());
        List<LessonPage> take = this.$contentOnly ? CollectionsKt.take(CollectionsKt.drop(this.$originalDraft.getLesson().getPages(), this.$originalDraft.getPage()), pageRange.size()) : null;
        TablePdfSource tablePdfSource = this.$current;
        PdfImportOptions pdfImportOptions = this.$options;
        final CoroutineScope coroutineScope = this.$scope;
        final MutableState<String> mutableState = this.$status$delegate;
        this.L$0 = SpillingKt.nullOutSpilledVariable(pageRange);
        this.L$1 = SpillingKt.nullOutSpilledVariable(take);
        this.label = 1;
        Object read = tablePdfSource.read(pageRange, pdfImportOptions, take, new Function1() { // from class: com.example.xie.workbench.table.TableOpenSheetKt$TableOpenSheet$5$1$1$1$pages$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return TableOpenSheetKt$TableOpenSheet$5$1$1$1$pages$1.invokeSuspend$lambda$0(CoroutineScope.this, mutableState, (String) obj2);
            }
        }, this);
        return read == coroutine_suspended ? coroutine_suspended : read;
    }

    static final Unit invokeSuspend$lambda$0(CoroutineScope coroutineScope, MutableState mutableState, String str) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new TableOpenSheetKt$TableOpenSheet$5$1$1$1$pages$1$1$1(str, mutableState, null), 3, null);
        return Unit.INSTANCE;
    }
}
