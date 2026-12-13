package com.example.xie.workbench.writing;

import android.content.Context;
import android.net.Uri;
import androidx.compose.runtime.MutableState;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.p010io.CloseableKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: TextImportActions.kt */
@Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "Lcom/example/xie/workbench/writing/TextImportResult;", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.writing.TextImportActionsKt$TextImportActions$launch$1$result$1", m455f = "TextImportActions.kt", m456i = {}, m457l = {44}, m458m = "invokeSuspend", m459n = {}, m460s = {})
/* loaded from: classes2.dex */
final class TextImportActionsKt$TextImportActions$launch$1$result$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super TextImportResult>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ MutableState<FormulaImportKind> $formula$delegate;
    final /* synthetic */ boolean $ocr;
    final /* synthetic */ CoroutineScope $scope;
    final /* synthetic */ MutableState<String> $status$delegate;
    final /* synthetic */ Uri $uri;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TextImportActionsKt$TextImportActions$launch$1$result$1(boolean z, Context context, Uri uri, CoroutineScope coroutineScope, MutableState<String> mutableState, MutableState<FormulaImportKind> mutableState2, Continuation<? super TextImportActionsKt$TextImportActions$launch$1$result$1> continuation) {
        super(2, continuation);
        this.$ocr = z;
        this.$context = context;
        this.$uri = uri;
        this.$scope = coroutineScope;
        this.$status$delegate = mutableState;
        this.$formula$delegate = mutableState2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TextImportActionsKt$TextImportActions$launch$1$result$1(this.$ocr, this.$context, this.$uri, this.$scope, this.$status$delegate, this.$formula$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super TextImportResult> continuation) {
        return ((TextImportActionsKt$TextImportActions$launch$1$result$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FormulaImportKind TextImportActions$lambda$1;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            boolean z = this.$ocr;
            Context context = this.$context;
            if (z) {
                Uri uri = this.$uri;
                final CoroutineScope coroutineScope = this.$scope;
                final MutableState<String> mutableState = this.$status$delegate;
                this.label = 1;
                obj = TextImportActionsKt.recognizeDocument(context, uri, new Function1() { // from class: com.example.xie.workbench.writing.TextImportActionsKt$TextImportActions$launch$1$result$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return TextImportActionsKt$TextImportActions$launch$1$result$1.invokeSuspend$lambda$0(CoroutineScope.this, mutableState, (String) obj2);
                    }
                }, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                InputStream openInputStream = context.getContentResolver().openInputStream(this.$uri);
                if (openInputStream != null) {
                    InputStream inputStream = openInputStream;
                    MutableState<FormulaImportKind> mutableState2 = this.$formula$delegate;
                    try {
                        TextDocumentReader textDocumentReader = TextDocumentReader.INSTANCE;
                        byte[] boundedBytes = TextImportActionsKt.boundedBytes(inputStream);
                        TextImportActions$lambda$1 = TextImportActionsKt.TextImportActions$lambda$1(mutableState2);
                        TextImportResult readResult = textDocumentReader.readResult(boundedBytes, TextImportActions$lambda$1);
                        CloseableKt.closeFinally(inputStream, null);
                        if (readResult != null) {
                            return readResult;
                        }
                    } finally {
                    }
                }
                throw new IllegalStateException("无法打开文件".toString());
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return new TextImportResult((String) obj, null, 2, null);
    }

    static final Unit invokeSuspend$lambda$0(CoroutineScope coroutineScope, MutableState mutableState, String str) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new TextImportActionsKt$TextImportActions$launch$1$result$1$1$1(str, mutableState, null), 3, null);
        return Unit.INSTANCE;
    }
}
