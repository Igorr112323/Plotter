package com.example.xie.workbench;

import androidx.compose.runtime.MutableState;
import com.example.xie.workbench.writing.TextGlyphPathMode;
import com.example.xie.workbench.writing.WritingEffects;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: DeviceSettingsScreens.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.DeviceSettingsScreensKt$CharacterSettings$5$4$1", m455f = "DeviceSettingsScreens.kt", m456i = {0}, m457l = {223}, m458m = "invokeSuspend", m459n = {"outlineDraft"}, m460s = {"L$0"})
final class DeviceSettingsScreensKt$CharacterSettings$5$4$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ EditorDraft $draft;
    final /* synthetic */ MutableState<String> $pathError$delegate;
    final /* synthetic */ WorkbenchState $state;
    Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DeviceSettingsScreensKt$CharacterSettings$5$4$1(EditorDraft editorDraft, WorkbenchState workbenchState, MutableState<String> mutableState, Continuation<? super DeviceSettingsScreensKt$CharacterSettings$5$4$1> continuation) {
        super(2, continuation);
        this.$draft = editorDraft;
        this.$state = workbenchState;
        this.$pathError$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DeviceSettingsScreensKt$CharacterSettings$5$4$1(this.$draft, this.$state, this.$pathError$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((DeviceSettingsScreensKt$CharacterSettings$5$4$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objEditPreviewResult;
        MutableState<String> mutableState;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            EditorDraft editorDraft = this.$draft;
            EditorDraft editorDraftCopy = editorDraft.copy((12287 & 1) != 0 ? editorDraft.mode : null, (12287 & 2) != 0 ? editorDraft.text : null, (12287 & 4) != 0 ? editorDraft.parameters : null, (12287 & 8) != 0 ? editorDraft.page : 0, (12287 & 16) != 0 ? editorDraft.asset : null, (12287 & 32) != 0 ? editorDraft.fontChoices : null, (12287 & 64) != 0 ? editorDraft.saved : false, (12287 & 128) != 0 ? editorDraft.desktopExtensions : null, (12287 & 256) != 0 ? editorDraft.writingEffects : WritingEffects.copy$default(editorDraft.getWritingEffects(), 0, 0, 0, 0.0f, 0.0f, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, null, 0.0f, 0.0f, 0, false, 0, false, 0, null, false, 0, false, 0, false, 0, false, 0, false, 0, TextGlyphPathMode.Outline, null, -1, 23, null), (12287 & 512) != 0 ? editorDraft.baselineOverrides : null, (12287 & 1024) != 0 ? editorDraft.fondant : null, (12287 & 2048) != 0 ? editorDraft.grid : null, (12287 & 4096) != 0 ? editorDraft.note : null, (12287 & 8192) != 0 ? editorDraft.lesson : null);
            MutableState<String> mutableState2 = this.$pathError$delegate;
            this.L$0 = SpillingKt.nullOutSpilledVariable(editorDraftCopy);
            this.L$1 = mutableState2;
            this.label = 1;
            objEditPreviewResult = this.$state.editPreviewResult(editorDraftCopy, this);
            if (objEditPreviewResult == coroutine_suspended) {
                return coroutine_suspended;
            }
            mutableState = mutableState2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mutableState = (MutableState) this.L$1;
            ResultKt.throwOnFailure(obj);
            objEditPreviewResult = obj;
        }
        mutableState.setValue(((WorkbenchState.WritingResult) objEditPreviewResult).getError());
        return Unit.INSTANCE;
    }
}
