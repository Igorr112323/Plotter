package com.example.xie.workbench.writing;

import android.content.Context;
import android.net.Uri;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: TextImportActions.kt */
@Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.writing.TextImportActionsKt$TextImportActions$launch$1", m455f = "TextImportActions.kt", m456i = {0}, m457l = {43}, m458m = "invokeSuspend", m459n = {"$this$launch"}, m460s = {"L$0"})
/* loaded from: classes2.dex */
final class TextImportActionsKt$TextImportActions$launch$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Boolean> $chemistry$delegate;
    final /* synthetic */ Context $context;
    final /* synthetic */ MutableState<List<String>> $corrections$delegate;
    final /* synthetic */ MutableState<FormulaImportKind> $formula$delegate;
    final /* synthetic */ MutableState<Job> $job$delegate;
    final /* synthetic */ boolean $ocr;
    final /* synthetic */ Function1<String, Unit> $onImported;
    final /* synthetic */ Function1<NoteFormulaMode, Unit> $onMode;
    final /* synthetic */ MutableState<TextImportResult> $review$delegate;
    final /* synthetic */ MutableIntState $reviewIndex$delegate;
    final /* synthetic */ CoroutineScope $scope;
    final /* synthetic */ MutableState<String> $status$delegate;
    final /* synthetic */ Uri $uri;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    TextImportActionsKt$TextImportActions$launch$1(MutableState<String> mutableState, boolean z, Context context, Uri uri, CoroutineScope coroutineScope, MutableState<FormulaImportKind> mutableState2, Function1<? super String, Unit> function1, Function1<? super NoteFormulaMode, Unit> function12, MutableState<Boolean> mutableState3, MutableState<TextImportResult> mutableState4, MutableIntState mutableIntState, MutableState<List<String>> mutableState5, MutableState<Job> mutableState6, Continuation<? super TextImportActionsKt$TextImportActions$launch$1> continuation) {
        super(2, continuation);
        this.$status$delegate = mutableState;
        this.$ocr = z;
        this.$context = context;
        this.$uri = uri;
        this.$scope = coroutineScope;
        this.$formula$delegate = mutableState2;
        this.$onImported = function1;
        this.$onMode = function12;
        this.$chemistry$delegate = mutableState3;
        this.$review$delegate = mutableState4;
        this.$reviewIndex$delegate = mutableIntState;
        this.$corrections$delegate = mutableState5;
        this.$job$delegate = mutableState6;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        TextImportActionsKt$TextImportActions$launch$1 textImportActionsKt$TextImportActions$launch$1 = new TextImportActionsKt$TextImportActions$launch$1(this.$status$delegate, this.$ocr, this.$context, this.$uri, this.$scope, this.$formula$delegate, this.$onImported, this.$onMode, this.$chemistry$delegate, this.$review$delegate, this.$reviewIndex$delegate, this.$corrections$delegate, this.$job$delegate, continuation);
        textImportActionsKt$TextImportActions$launch$1.L$0 = obj;
        return textImportActionsKt$TextImportActions$launch$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TextImportActionsKt$TextImportActions$launch$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        TextImportResult textImportResult;
        FormulaImportKind TextImportActions$lambda$1;
        String str;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.$status$delegate.setValue("导入中…");
                    this.L$0 = coroutineScope;
                    this.label = 1;
                    obj = BuildersKt.withContext(Dispatchers.getIO(), new TextImportActionsKt$TextImportActions$launch$1$result$1(this.$ocr, this.$context, this.$uri, this.$scope, this.$status$delegate, this.$formula$delegate, null), this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                textImportResult = (TextImportResult) obj;
                CoroutineScopeKt.ensureActive(coroutineScope);
            } catch (CancellationException e) {
                this.$status$delegate.setValue("已取消");
                throw e;
            } catch (Exception e2) {
                MutableState<String> mutableState = this.$status$delegate;
                String message = e2.getMessage();
                if (message == null) {
                    message = "导入失败，请检查文件";
                }
                mutableState.setValue(message);
            }
            if (textImportResult.getText().length() <= 20000) {
                TextImportActions$lambda$1 = TextImportActionsKt.TextImportActions$lambda$1(this.$formula$delegate);
                if (TextImportActions$lambda$1 == FormulaImportKind.MATH) {
                    TextImportActionsKt.TextImportActions$applyImport(this.$onImported, this.$onMode, this.$chemistry$delegate, this.$formula$delegate, textImportResult.getText());
                    MutableState<String> mutableState2 = this.$status$delegate;
                    if (textImportResult.getReviews().isEmpty()) {
                        str = "已导入";
                    } else {
                        str = "已导入，" + textImportResult.getReviews().size() + " 项保留原文";
                    }
                    mutableState2.setValue(str);
                } else if (textImportResult.getReviews().isEmpty()) {
                    TextImportActionsKt.TextImportActions$applyImport(this.$onImported, this.$onMode, this.$chemistry$delegate, this.$formula$delegate, textImportResult.getText());
                    this.$status$delegate.setValue("已导入，请校对内容");
                } else {
                    this.$review$delegate.setValue(textImportResult);
                    this.$reviewIndex$delegate.setIntValue(0);
                    MutableState<List<String>> mutableState3 = this.$corrections$delegate;
                    List<FormulaReview> reviews = textImportResult.getReviews();
                    ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(reviews, 10));
                    Iterator<T> it = reviews.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((FormulaReview) it.next()).getRecognized());
                    }
                    mutableState3.setValue(arrayList);
                    this.$status$delegate.setValue("请校对公式");
                }
                this.$job$delegate.setValue(null);
                return Unit.INSTANCE;
            }
            throw new IllegalArgumentException("内容超过20000字，请拆分导入".toString());
        } catch (Throwable th) {
            this.$job$delegate.setValue(null);
            throw th;
        }
    }
}
