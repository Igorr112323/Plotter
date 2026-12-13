package com.example.xie.workbench;

import android.content.Context;
import android.net.Uri;
import com.example.xie.workbench.fondant.FondantFiles;
import com.example.xie.workbench.fondant.FondantWorkspace;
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
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* compiled from: WorkbenchState.kt */
@Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.WorkbenchState$importFondant$1", m455f = "WorkbenchState.kt", m456i = {0}, m457l = {318}, m458m = "invokeSuspend", m459n = {"font"}, m460s = {"I$0"})
/* loaded from: classes2.dex */
final class WorkbenchState$importFondant$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ FondantFiles $files;
    final /* synthetic */ Function1<FondantFiles.Imported, Unit> $onFontImported;
    final /* synthetic */ Uri $uri;
    int I$0;
    int label;
    final /* synthetic */ WorkbenchState this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    WorkbenchState$importFondant$1(Function1<? super FondantFiles.Imported, Unit> function1, WorkbenchState workbenchState, FondantFiles fondantFiles, Context context, Uri uri, Continuation<? super WorkbenchState$importFondant$1> continuation) {
        super(2, continuation);
        this.$onFontImported = function1;
        this.this$0 = workbenchState;
        this.$files = fondantFiles;
        this.$context = context;
        this.$uri = uri;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WorkbenchState$importFondant$1(this.$onFontImported, this.this$0, this.$files, this.$context, this.$uri, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((WorkbenchState$importFondant$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v2 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        try {
            try {
                if (i2 == 0) {
                    ResultKt.throwOnFailure(obj);
                    ?? r8 = this.$onFontImported != null ? 1 : 0;
                    this.I$0 = r8;
                    this.label = 1;
                    obj = BuildersKt.withContext(Dispatchers.getIO(), new WorkbenchState$importFondant$1$imported$1(this.$files, this.$context, this.$uri, r8, null), this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    i = r8;
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i = this.I$0;
                    ResultKt.throwOnFailure(obj);
                }
                final FondantFiles.Imported imported = (FondantFiles.Imported) obj;
                Function1<FondantFiles.Imported, Unit> function1 = this.$onFontImported;
                if (function1 != null) {
                    function1.invoke(imported);
                } else {
                    this.this$0.updateDraft(CreationMode.FONDANT, new Function1() { // from class: com.example.xie.workbench.WorkbenchState$importFondant$1$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return WorkbenchState$importFondant$1.invokeSuspend$lambda$0(FondantFiles.Imported.this, (EditorDraft) obj2);
                        }
                    });
                }
                if (i == 0) {
                    this.this$0.setSheet(null);
                }
                this.this$0.getSessionLog().record("翻糖", i != 0 ? "字体已导入" : "素材已导入");
            } catch (Exception e) {
                if (e instanceof CancellationException) {
                    throw e;
                }
                WorkbenchState workbenchState = this.this$0;
                String message = e.getMessage();
                if (message == null) {
                    message = "导入失败，请重新选择";
                }
                workbenchState.setSnackbar(message);
            }
            this.this$0.setFondantImportBusy(false);
            return Unit.INSTANCE;
        } catch (Throwable th) {
            this.this$0.setFondantImportBusy(false);
            throw th;
        }
    }

    static final EditorDraft invokeSuspend$lambda$0(FondantFiles.Imported imported, EditorDraft editorDraft) {
        EditorDraft copy;
        copy = editorDraft.copy((r29 & 1) != 0 ? editorDraft.mode : null, (r29 & 2) != 0 ? editorDraft.text : "", (r29 & 4) != 0 ? editorDraft.parameters : null, (r29 & 8) != 0 ? editorDraft.page : 0, (r29 & 16) != 0 ? editorDraft.asset : imported.getName(), (r29 & 32) != 0 ? editorDraft.fontChoices : null, (r29 & 64) != 0 ? editorDraft.saved : false, (r29 & 128) != 0 ? editorDraft.desktopExtensions : null, (r29 & 256) != 0 ? editorDraft.writingEffects : null, (r29 & 512) != 0 ? editorDraft.baselineOverrides : null, (r29 & 1024) != 0 ? editorDraft.fondant : FondantWorkspace.copy$default(editorDraft.getFondant(), imported.getReference(), imported.getName(), imported.getPdf(), 0, imported.getPages(), false, null, null, 0.0f, 0.0f, false, null, 0, 0, 0.0f, 0.0f, 0.0f, false, true, null, "", 0.0f, 0.0f, false, 0.0f, 25427904, null), (r29 & 2048) != 0 ? editorDraft.grid : null, (r29 & 4096) != 0 ? editorDraft.note : null, (r29 & 8192) != 0 ? editorDraft.lesson : null);
        return copy;
    }
}
