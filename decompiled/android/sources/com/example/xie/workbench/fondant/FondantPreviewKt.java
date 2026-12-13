package com.example.xie.workbench.fondant;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.gestures.ForEachGestureKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.ChipKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.p000ui.Alignment;
import androidx.compose.p000ui.ComposedModifierKt;
import androidx.compose.p000ui.Modifier;
import androidx.compose.p000ui.geometry.Offset;
import androidx.compose.p000ui.geometry.Rect;
import androidx.compose.p000ui.graphics.AndroidCanvas_androidKt;
import androidx.compose.p000ui.graphics.Color;
import androidx.compose.p000ui.graphics.ColorKt;
import androidx.compose.p000ui.graphics.drawscope.DrawScope;
import androidx.compose.p000ui.graphics.drawscope.Stroke;
import androidx.compose.p000ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.p000ui.input.pointer.PointerInputEventHandler;
import androidx.compose.p000ui.input.pointer.PointerInputScope;
import androidx.compose.p000ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.p000ui.layout.MeasurePolicy;
import androidx.compose.p000ui.node.ComposeUiNode;
import androidx.compose.p000ui.platform.CompositionLocalsKt;
import androidx.compose.p000ui.platform.TestTagKt;
import androidx.compose.p000ui.semantics.SemanticsModifierKt;
import androidx.compose.p000ui.semantics.SemanticsPropertiesKt;
import androidx.compose.p000ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.p000ui.text.TextStyle;
import androidx.compose.p000ui.text.style.TextOverflow;
import androidx.compose.p000ui.unit.C1364Dp;
import androidx.compose.p000ui.unit.Density;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.profileinstaller.ProfileVerifier;
import androidx.window.reflection.WindowExtensionsConstants;
import com.example.xie.p003ui.theme.CloudColors;
import com.example.xie.workbench.CreationMode;
import com.example.xie.workbench.EditorDraft;
import com.example.xie.workbench.NoteDemoControlsKt;
import com.example.xie.workbench.PageParameters;
import com.example.xie.workbench.PreviewCoordinatesKt;
import com.example.xie.workbench.PreviewPaperLayout;
import com.example.xie.workbench.PreviewRulersKt;
import com.example.xie.workbench.PreviewViewportState;
import com.example.xie.workbench.WorkbenchState;
import com.example.xie.workbench.localization.LocalizedUiKt;
import com.example.xie.workbench.localization.UiRuntime;
import com.example.xie.workbench.machine.MachineConnectionState;
import com.example.xie.workbench.machine.MotionController;
import com.example.xie.workbench.writing.InkBounds;
import com.example.xie.workbench.writing.PathDocument;
import com.example.xie.workbench.writing.PathPreviewKt;
import com.example.xie.workbench.writing.PenPoint;
import com.example.xie.workbench.writing.PenStroke;
import com.example.xie.workbench.writing.WritingPage;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import org.bouncycastle.asn1.cmc.BodyPartID;
import org.bouncycastle.pqc.crypto.crystals.kyber.KyberEngine;

/* JADX INFO: compiled from: FondantPreview.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000<\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u001a\u0015\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0007¢\u0006\u0002\u0010\u0004\u001a;\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\rH\u0007¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010²\u0006\f\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u008a\u008e\u0002²\u0006\f\u0010\u0013\u001a\u0004\u0018\u00010\u0012X\u008a\u008e\u0002²\u0006\f\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u008a\u008e\u0002²\u0006\f\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u008a\u008e\u0002"}, m444d2 = {"FondantSelectionButton", "", "state", "Lcom/example/xie/workbench/WorkbenchState;", "(Lcom/example/xie/workbench/WorkbenchState;Landroidx/compose/runtime/Composer;I)V", "FondantPreview", "draft", "Lcom/example/xie/workbench/EditorDraft;", "document", "Lcom/example/xie/workbench/writing/PathDocument;", "error", "", "statusEndPadding", "Landroidx/compose/ui/unit/Dp;", "FondantPreview-3xixttE", "(Lcom/example/xie/workbench/WorkbenchState;Lcom/example/xie/workbench/EditorDraft;Lcom/example/xie/workbench/writing/PathDocument;Ljava/lang/String;FLandroidx/compose/runtime/Composer;I)V", "app", "start", "Landroidx/compose/ui/geometry/Offset;", "end", WindowExtensionsConstants.LAYOUT_PACKAGE, "Lcom/example/xie/workbench/PreviewPaperLayout;", "selectionJob", "Lkotlinx/coroutines/Job;"}, m445k = 2, m446mv = {2, 2, 0}, m448xi = 48)
public final class FondantPreviewKt {
    static final Unit FondantPreview_3xixttE$lambda$32(WorkbenchState workbenchState, EditorDraft editorDraft, PathDocument pathDocument, String str, float f, int i, Composer composer, int i2) {
        m8629FondantPreview3xixttE(workbenchState, editorDraft, pathDocument, str, f, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit FondantSelectionButton$lambda$3(WorkbenchState workbenchState, int i, Composer composer, int i2) {
        FondantSelectionButton(workbenchState, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x0098  */
    public static final void FondantSelectionButton(final WorkbenchState state, Composer composer, final int i) {
        int i2;
        MotionController motion;
        Intrinsics.checkNotNullParameter(state, "state");
        Composer composerStartRestartGroup = composer.startRestartGroup(-619438656);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(FondantSelectionButton)N(state)41@1981L20,41@1707L85,41@1799L41,41@1663L339:FondantPreview.kt#pfrg1e");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(state) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        boolean z = false;
        if (composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-619438656, i2, -1, "com.example.xie.workbench.fondant.FondantSelectionButton (FondantPreview.kt:37)");
            }
            EditorDraft editorDraft = (EditorDraft) MapsKt.getValue(state.getDrafts(), CreationMode.FONDANT);
            MachineConnectionState machine = state.getMachine();
            boolean z2 = (machine == null || (motion = machine.getMotion()) == null || !motion.getBusy()) && !state.getFondantImportBusy();
            final boolean z3 = state.getFondantSelecting() || editorDraft.getFondant().getSelected() != null;
            if (z2) {
                if (z3) {
                    z = true;
                } else {
                    WorkbenchState.FondantResult fondantResult = state.getFondantResult();
                    if ((fondantResult != null ? fondantResult.getRecognition() : null) != null) {
                        z = true;
                    }
                }
            }
            Modifier modifierNoteDemoTarget = NoteDemoControlsKt.noteDemoTarget(TestTagKt.testTag(SizeKt.m1481heightInVpY3zN4$default(Modifier.INSTANCE, C1364Dp.m8149constructorimpl(48.0f), 0.0f, 2, null), "fondant_select"), "框选", composerStartRestartGroup, 54);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1719916149, "CC(remember):FondantPreview.kt#9igjgp");
            boolean zChanged = composerStartRestartGroup.changed(z3) | composerStartRestartGroup.changedInstance(state);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.example.xie.workbench.fondant.FondantPreviewKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FondantPreviewKt.FondantSelectionButton$lambda$1$lambda$0(z3, state);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ChipKt.FilterChip(z3, (Function0) objRememberedValue, ComposableLambdaKt.rememberComposableLambda(-1309573709, true, new Function2() { // from class: com.example.xie.workbench.fondant.FondantPreviewKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FondantPreviewKt.FondantSelectionButton$lambda$2(z3, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), modifierNoteDemoTarget, z, null, null, null, null, null, null, null, composerStartRestartGroup, KyberEngine.KyberPolyBytes, 0, 4064);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.fondant.FondantPreviewKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FondantPreviewKt.FondantSelectionButton$lambda$3(state, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit FondantSelectionButton$lambda$1$lambda$0(boolean z, WorkbenchState workbenchState) {
        if (z) {
            workbenchState.cancelFondantSelection();
        } else {
            workbenchState.startFondantSelection();
        }
        return Unit.INSTANCE;
    }

    static final Unit FondantSelectionButton$lambda$2(boolean z, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C41@1800L39:FondantPreview.kt#pfrg1e");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1309573709, i, -1, "com.example.xie.workbench.fondant.FondantSelectionButton.<anonymous> (FondantPreview.kt:41)");
            }
            LocalizedUiKt.m8673UiTextIbK3jfQ(z ? "取消框选" : "框选", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: FondantPreview-3xixttE, reason: not valid java name */
    public static final void m8629FondantPreview3xixttE(final WorkbenchState state, final EditorDraft draft, final PathDocument pathDocument, final String str, final float f, Composer composer, final int i) {
        int i2;
        Composer composer2;
        FondantRecognition fondantRecognition;
        Composer composer3;
        int i3;
        PreviewViewportState previewViewportState;
        List<PenStroke> list;
        InkBounds inkBounds;
        String str2;
        PathDocument pathDocument2;
        final float f2;
        final InkBounds inkBounds2;
        Integer num;
        Composer composer4;
        String str3;
        StringBuilder sbAppend;
        String string;
        List<WritingPage> pages;
        WritingPage writingPage;
        List<PenStroke> strokes;
        final MutableState mutableState;
        final MutableState mutableState2;
        final MutableState mutableState3;
        PointerInputEventHandler pointerInputEventHandler;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(draft, "draft");
        Composer composerStartRestartGroup = composer.startRestartGroup(1238586717);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(FondantPreview)N(state,draft,document,error,statusEndPadding:c#ui.unit.Dp)49@2342L137,50@2504L97,57@3155L39,57@3206L39,58@3304L7,59@3330L51,60@3398L24,61@3447L39,62@3523L69,62@3491L101,63@3597L6323:FondantPreview.kt#pfrg1e");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(state) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(draft) ? 32 : 16;
        }
        if ((i & KyberEngine.KyberPolyBytes) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(pathDocument) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changed(str) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerStartRestartGroup.changed(f) ? 16384 : 8192;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 9363) != 9362, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1238586717, i2, -1, "com.example.xie.workbench.fondant.FondantPreview (FondantPreview.kt:46)");
            }
            WorkbenchState.FondantResult fondantResult = state.getFondantResult();
            FondantRecognition recognition = fondantResult != null ? fondantResult.getRecognition() : null;
            boolean z = state.getFondantSelecting() && recognition != null;
            int rotation = draft.getParameters().getRotation();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 575902342, "CC(remember):FondantPreview.kt#9igjgp");
            boolean zChanged = composerStartRestartGroup.changed(rotation) | composerStartRestartGroup.changed(recognition);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                List<PenStroke> listPreviewStrokes = recognition != null ? FondantGeometry.INSTANCE.previewStrokes(recognition, draft.getParameters().getRotation()) : null;
                if (listPreviewStrokes == null) {
                    listPreviewStrokes = CollectionsKt.emptyList();
                }
                objRememberedValue = listPreviewStrokes;
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            List<PenStroke> list2 = (List) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            List<Integer> selected = draft.getFondant().getSelected();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 575907486, "CC(remember):FondantPreview.kt#9igjgp");
            boolean zChanged2 = composerStartRestartGroup.changed(list2) | composerStartRestartGroup.changed(selected);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = FondantGeometry.INSTANCE.selectionBounds$app(list2, draft.getFondant().getSelected());
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            InkBounds inkBounds3 = (InkBounds) objRememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            PreviewViewportState previewViewportState2 = (PreviewViewportState) MapsKt.getValue(state.getPreviewViewports$app(), CreationMode.FONDANT);
            boolean zContains = CollectionsKt.listOf((Object[]) new Integer[]{90, 270}).contains(Integer.valueOf(draft.getParameters().getRotation()));
            PageParameters parameters = draft.getParameters();
            float height = zContains ? parameters.getHeight() : parameters.getWidth();
            float width = zContains ? draft.getParameters().getWidth() : draft.getParameters().getHeight();
            if (z) {
                if (pathDocument != null) {
                    fondantRecognition = recognition;
                    i3 = i2;
                    previewViewportState = previewViewportState2;
                    list = list2;
                    str2 = "CC(remember):FondantPreview.kt#9igjgp";
                    composer3 = composerStartRestartGroup;
                    inkBounds = inkBounds3;
                    PathDocument pathDocumentCopy$default = PathDocument.copy$default(pathDocument, CollectionsKt.listOf(new WritingPage(CollectionsKt.emptyList(), CollectionsKt.emptyList(), CollectionsKt.emptyList(), null, null, null, null, 0, null, 504, null)), null, null, 0, null, 0.0f, 0.0f, 0.0f, 0.0f, null, null, 2046, null);
                    if (pathDocumentCopy$default != null) {
                        pathDocument2 = pathDocumentCopy$default;
                    }
                } else {
                    fondantRecognition = recognition;
                    composer3 = composerStartRestartGroup;
                    i3 = i2;
                    previewViewportState = previewViewportState2;
                    list = list2;
                    inkBounds = inkBounds3;
                    str2 = "CC(remember):FondantPreview.kt#9igjgp";
                }
                pathDocument2 = new PathDocument(CollectionsKt.listOf(new WritingPage(CollectionsKt.emptyList(), CollectionsKt.emptyList(), CollectionsKt.emptyList(), null, null, null, null, 0, null, 504, null)), "", "", 0, null, height, width, 0.0f, 0.0f, null, null, 1936, null);
            } else {
                fondantRecognition = recognition;
                composer3 = composerStartRestartGroup;
                i3 = i2;
                previewViewportState = previewViewportState2;
                list = list2;
                inkBounds = inkBounds3;
                str2 = "CC(remember):FondantPreview.kt#9igjgp";
                pathDocument2 = pathDocument;
            }
            ComposerKt.sourceInformationMarkerStart(composer3, 575928260, str2);
            Object objRememberedValue3 = composer3.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composer3.updateRememberedValue(objRememberedValue3);
            }
            final MutableState mutableState4 = (MutableState) objRememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerStart(composer3, 575929892, str2);
            Object objRememberedValue4 = composer3.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composer3.updateRememberedValue(objRememberedValue4);
            }
            MutableState mutableState5 = (MutableState) objRememberedValue4;
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
            ComposerKt.sourceInformationMarkerStart(composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composer3.consume(localDensity);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            final Density density = (Density) objConsume;
            ComposerKt.sourceInformationMarkerStart(composer3, 575933872, str2);
            Object objRememberedValue5 = composer3.rememberedValue();
            if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composer3.updateRememberedValue(objRememberedValue5);
            }
            MutableState mutableState6 = (MutableState) objRememberedValue5;
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerStart(composer3, 773894976, "CC(rememberCoroutineScope)N(getContext)600@27430L68:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart(composer3, 683736516, "CC(remember):Effects.kt#9igjgp");
            Object objRememberedValue6 = composer3.rememberedValue();
            if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue6 = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composer3);
                composer3.updateRememberedValue(objRememberedValue6);
            }
            final CoroutineScope coroutineScope = (CoroutineScope) objRememberedValue6;
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerStart(composer3, 575937604, str2);
            Object objRememberedValue7 = composer3.rememberedValue();
            if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue7 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composer3.updateRememberedValue(objRememberedValue7);
            }
            final MutableState mutableState7 = (MutableState) objRememberedValue7;
            ComposerKt.sourceInformationMarkerEnd(composer3);
            Boolean boolValueOf = Boolean.valueOf(z);
            ComposerKt.sourceInformationMarkerStart(composer3, 575940066, str2);
            boolean zChangedInstance = composer3.changedInstance(state);
            Object objRememberedValue8 = composer3.rememberedValue();
            if (zChangedInstance || objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue8 = new Function1() { // from class: com.example.xie.workbench.fondant.FondantPreviewKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FondantPreviewKt.FondantPreview_3xixttE$lambda$21$lambda$20(state, mutableState7, (DisposableEffectScope) obj);
                    }
                };
                composer3.updateRememberedValue(objRememberedValue8);
            }
            ComposerKt.sourceInformationMarkerEnd(composer3);
            List<PenStroke> list3 = list;
            EffectsKt.DisposableEffect(boolValueOf, list3, (Function1) objRememberedValue8, composer3, 0);
            Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
            CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, modifierFillMaxSize$default);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            String str4 = str2;
            ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer3.startReusableNode();
            if (composer3.getInserting()) {
                composer3.createNode(constructor);
            } else {
                composer3.useNode();
            }
            Composer composerM4636constructorimpl = Updater.m4636constructorimpl(composer3);
            Updater.m4644setimpl(composerM4636constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(composerM4636constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(composerM4636constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(composerM4636constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(composerM4636constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer3, -1276638811, "C64@3635L109,149@9805L10,148@9622L292:FondantPreview.kt#pfrg1e");
            int i4 = i3 >> 3;
            final float f3 = width;
            Composer composer5 = composer3;
            final List<PenStroke> list4 = list3;
            PathPreviewKt.RealPathPreview(draft, pathDocument2, str, SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), true, true, false, null, 0.0f, composer5, (i4 & 14) | 1797120 | (i4 & 896), KyberEngine.KyberPolyBytes);
            if (z) {
                composer5.startReplaceGroup(-872462599);
                ComposerKt.sourceInformation(composer5, "66@3854L86,67@3978L3687,127@7667L1477,65@3766L5378");
                Modifier modifierTestTag = TestTagKt.testTag(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), "fondant_selection_canvas");
                ComposerKt.sourceInformationMarkerStart(composer5, -872465075, str4);
                Object objRememberedValue9 = composer5.rememberedValue();
                if (objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue9 = new Function1() { // from class: com.example.xie.workbench.fondant.FondantPreviewKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return FondantPreviewKt.FondantPreview_3xixttE$lambda$31$lambda$23$lambda$22((SemanticsPropertyReceiver) obj);
                        }
                    };
                    composer5.updateRememberedValue(objRememberedValue9);
                }
                ComposerKt.sourceInformationMarkerEnd(composer5);
                num = null;
                Modifier modifierSemantics$default = SemanticsModifierKt.semantics$default(modifierTestTag, false, (Function1) objRememberedValue9, 1, null);
                PreviewPaperLayout previewPaperLayoutFondantPreview_3xixttE$lambda$14 = FondantPreview_3xixttE$lambda$14(mutableState6);
                ComposerKt.sourceInformationMarkerStart(composer5, -872457506, str4);
                final PreviewViewportState previewViewportState3 = previewViewportState;
                final FondantRecognition fondantRecognition2 = fondantRecognition;
                boolean zChangedInstance2 = composer5.changedInstance(state) | composer5.changed(previewViewportState3) | composer5.changedInstance(list4) | composer5.changedInstance(coroutineScope) | composer5.changedInstance(fondantRecognition2);
                Object objRememberedValue10 = composer5.rememberedValue();
                if (zChangedInstance2 || objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                    mutableState = mutableState5;
                    mutableState2 = mutableState6;
                    PointerInputEventHandler pointerInputEventHandler2 = new PointerInputEventHandler() { // from class: com.example.xie.workbench.fondant.FondantPreviewKt$FondantPreview$2$2$1

                        /* JADX INFO: renamed from: com.example.xie.workbench.fondant.FondantPreviewKt$FondantPreview$2$2$1$1 */
                        /* JADX INFO: compiled from: FondantPreview.kt */
                        @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
                        @DebugMetadata(m454c = "com.example.xie.workbench.fondant.FondantPreviewKt$FondantPreview$2$2$1$1", m455f = "FondantPreview.kt", m456i = {0, 0, 1, 1, 1, 1, 1, 1}, m457l = {71, 81}, m458m = "invokeSuspend", m459n = {"$this$awaitEachGesture", "transform", "$this$awaitEachGesture", "transform", "down", "position", "dragging", "cancelled"}, m460s = {"L$0", "L$1", "L$0", "L$1", "L$2", "J$0", "I$0", "I$1"})
                        static final class C19611 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object> {
                            final /* synthetic */ List<PenStroke> $all;
                            final /* synthetic */ MutableState<Offset> $end$delegate;
                            final /* synthetic */ MutableState<PreviewPaperLayout> $layout$delegate;
                            final /* synthetic */ FondantRecognition $recognition;
                            final /* synthetic */ CoroutineScope $scope;
                            final /* synthetic */ MutableState<Job> $selectionJob$delegate;
                            final /* synthetic */ MutableState<Offset> $start$delegate;
                            final /* synthetic */ WorkbenchState $state;
                            final /* synthetic */ PreviewViewportState $viewport;
                            int I$0;
                            int I$1;
                            long J$0;
                            private /* synthetic */ Object L$0;
                            Object L$1;
                            Object L$2;
                            int label;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            C19611(WorkbenchState workbenchState, PreviewViewportState previewViewportState, List<PenStroke> list, CoroutineScope coroutineScope, MutableState<PreviewPaperLayout> mutableState, MutableState<Job> mutableState2, MutableState<Offset> mutableState3, MutableState<Offset> mutableState4, FondantRecognition fondantRecognition, Continuation<? super C19611> continuation) {
                                super(2, continuation);
                                this.$state = workbenchState;
                                this.$viewport = previewViewportState;
                                this.$all = list;
                                this.$scope = coroutineScope;
                                this.$layout$delegate = mutableState;
                                this.$selectionJob$delegate = mutableState2;
                                this.$start$delegate = mutableState3;
                                this.$end$delegate = mutableState4;
                                this.$recognition = fondantRecognition;
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                                C19611 c19611 = new C19611(this.$state, this.$viewport, this.$all, this.$scope, this.$layout$delegate, this.$selectionJob$delegate, this.$start$delegate, this.$end$delegate, this.$recognition, continuation);
                                c19611.L$0 = obj;
                                return c19611;
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(AwaitPointerEventScope awaitPointerEventScope, Continuation<? super Unit> continuation) {
                                return ((C19611) create(awaitPointerEventScope, continuation)).invokeSuspend(Unit.INSTANCE);
                            }

                            /* JADX WARN: Code duplicated, block: B:108:0x019e A[SYNTHETIC] */
                            /* JADX WARN: Code duplicated, block: B:109:0x0199 A[SYNTHETIC] */
                            /* JADX WARN: Code duplicated, block: B:110:? A[LOOP:1: B:71:0x0187->B:110:?, LOOP_END, SYNTHETIC] */
                            /* JADX WARN: Code duplicated, block: B:73:0x018d A[Catch: all -> 0x002c, TryCatch #0 {all -> 0x002c, blocks: (B:7:0x0025, B:28:0x009e, B:30:0x00aa, B:42:0x00d6, B:44:0x00e0, B:53:0x0102, B:54:0x010c, B:56:0x0112, B:58:0x0127, B:60:0x012f, B:62:0x014e, B:64:0x0163, B:65:0x016c, B:67:0x0179, B:82:0x01af, B:84:0x01ea, B:86:0x029a, B:87:0x02a2, B:89:0x02e4, B:70:0x0183, B:71:0x0187, B:73:0x018d, B:25:0x0086, B:78:0x01a4, B:79:0x01ab, B:47:0x00ea, B:48:0x00ee, B:50:0x00f4, B:33:0x00b5, B:34:0x00ba, B:36:0x00c0, B:38:0x00cc, B:40:0x00d0), top: B:105:0x0025 }] */
                            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x009b -> B:28:0x009e). Please report as a decompilation issue!!! */
                            /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                                jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
                                	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                                	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                                	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                                */
                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final java.lang.Object invokeSuspend(java.lang.Object r31) {
                                /*
                                    Method dump skipped, instruction units count: 815
                                    To view this dump add '--comments-level debug' option
                                */
                                throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.fondant.FondantPreviewKt$FondantPreview$2$2$1.C19611.invokeSuspend(java.lang.Object):java.lang.Object");
                            }

                            /* JADX INFO: renamed from: com.example.xie.workbench.fondant.FondantPreviewKt$FondantPreview$2$2$1$1$4, reason: invalid class name */
                            /* JADX INFO: compiled from: FondantPreview.kt */
                            @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
                            @DebugMetadata(m454c = "com.example.xie.workbench.fondant.FondantPreviewKt$FondantPreview$2$2$1$1$4", m455f = "FondantPreview.kt", m456i = {0}, m457l = {107}, m458m = "invokeSuspend", m459n = {"$this$launch"}, m460s = {"L$0"})
                            static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                                final /* synthetic */ List<PenStroke> $all;
                                final /* synthetic */ List<Integer> $hits;
                                final /* synthetic */ FondantRecognition $recognition;
                                final /* synthetic */ MutableState<Job> $selectionJob$delegate;
                                final /* synthetic */ WorkbenchState $state;
                                private /* synthetic */ Object L$0;
                                int label;

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                AnonymousClass4(WorkbenchState workbenchState, FondantRecognition fondantRecognition, List<PenStroke> list, List<Integer> list2, MutableState<Job> mutableState, Continuation<? super AnonymousClass4> continuation) {
                                    super(2, continuation);
                                    this.$state = workbenchState;
                                    this.$recognition = fondantRecognition;
                                    this.$all = list;
                                    this.$hits = list2;
                                    this.$selectionJob$delegate = mutableState;
                                }

                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                                    AnonymousClass4 anonymousClass4 = new AnonymousClass4(this.$state, this.$recognition, this.$all, this.$hits, this.$selectionJob$delegate, continuation);
                                    anonymousClass4.L$0 = obj;
                                    return anonymousClass4;
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                                    return ((AnonymousClass4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                                }

                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Object invokeSuspend(Object obj) {
                                    FondantRecognition recognition;
                                    CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                    int i = this.label;
                                    try {
                                        if (i == 0) {
                                            ResultKt.throwOnFailure(obj);
                                            this.$state.dragFondantSelection(true);
                                            this.L$0 = coroutineScope;
                                            this.label = 1;
                                            obj = BuildersKt.withContext(Dispatchers.getDefault(), new FondantPreviewKt$FondantPreview$2$2$1$1$4$connected$1(this.$all, this.$hits, null), this);
                                            if (obj == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                        } else {
                                            if (i != 1) {
                                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                            }
                                            ResultKt.throwOnFailure(obj);
                                        }
                                        List<Integer> list = (List) obj;
                                        if (this.$state.getFondantSelecting()) {
                                            WorkbenchState.FondantResult fondantResult = this.$state.getFondantResult();
                                            String geometryHash = (fondantResult == null || (recognition = fondantResult.getRecognition()) == null) ? null : recognition.getGeometryHash();
                                            FondantRecognition fondantRecognition = this.$recognition;
                                            if (Intrinsics.areEqual(geometryHash, fondantRecognition != null ? fondantRecognition.getGeometryHash() : null)) {
                                                this.$state.selectFondant(list);
                                            }
                                        }
                                        if (FondantPreviewKt.FondantPreview_3xixttE$lambda$17(this.$selectionJob$delegate) == coroutineScope.getCoroutineContext().get(Job.INSTANCE)) {
                                            this.$state.dragFondantSelection(false);
                                        }
                                        return Unit.INSTANCE;
                                    } catch (Throwable th) {
                                        if (FondantPreviewKt.FondantPreview_3xixttE$lambda$17(this.$selectionJob$delegate) == coroutineScope.getCoroutineContext().get(Job.INSTANCE)) {
                                            this.$state.dragFondantSelection(false);
                                        }
                                        throw th;
                                    }
                                }
                            }
                        }

                        @Override // androidx.compose.p000ui.input.pointer.PointerInputEventHandler
                        public final Object invoke(PointerInputScope pointerInputScope, Continuation<? super Unit> continuation) {
                            Object objAwaitEachGesture = ForEachGestureKt.awaitEachGesture(pointerInputScope, new C19611(state, previewViewportState3, list4, coroutineScope, mutableState2, mutableState7, mutableState4, mutableState, fondantRecognition2, null), continuation);
                            return objAwaitEachGesture == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAwaitEachGesture : Unit.INSTANCE;
                        }
                    };
                    list4 = list4;
                    mutableState3 = mutableState4;
                    previewViewportState3 = previewViewportState3;
                    pointerInputEventHandler = pointerInputEventHandler2;
                    composer5.updateRememberedValue(pointerInputEventHandler);
                } else {
                    pointerInputEventHandler = objRememberedValue10;
                    mutableState3 = mutableState4;
                    mutableState = mutableState5;
                    mutableState2 = mutableState6;
                }
                ComposerKt.sourceInformationMarkerEnd(composer5);
                Modifier modifierPointerInput = SuspendingPointerInputFilterKt.pointerInput(modifierSemantics$default, list4, previewPaperLayoutFondantPreview_3xixttE$lambda$14, (PointerInputEventHandler) pointerInputEventHandler);
                ComposerKt.sourceInformationMarkerStart(composer5, -872341668, str4);
                f2 = height;
                inkBounds2 = inkBounds;
                boolean zChanged3 = composer5.changed(f2) | composer5.changed(f3) | composer5.changed(density) | composer5.changedInstance(draft) | composer5.changedInstance(list4) | composer5.changed(inkBounds2) | composer5.changed(previewViewportState3);
                Object objRememberedValue11 = composer5.rememberedValue();
                if (zChanged3 || objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                    final List<PenStroke> list5 = list4;
                    final MutableState mutableState8 = mutableState;
                    final MutableState mutableState9 = mutableState2;
                    Function1 function1 = new Function1() { // from class: com.example.xie.workbench.fondant.FondantPreviewKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return FondantPreviewKt.FondantPreview_3xixttE$lambda$31$lambda$29$lambda$28(f2, f3, density, draft, list5, inkBounds2, previewViewportState3, mutableState9, mutableState3, mutableState8, (DrawScope) obj);
                        }
                    };
                    f3 = f3;
                    composer5.updateRememberedValue(function1);
                    objRememberedValue11 = function1;
                } else {
                    f3 = f3;
                }
                ComposerKt.sourceInformationMarkerEnd(composer5);
                CanvasKt.Canvas(modifierPointerInput, (Function1) objRememberedValue11, composer5, 0);
            } else {
                f2 = height;
                inkBounds2 = inkBounds;
                num = null;
                composer5.startReplaceGroup(-1280440373);
            }
            composer5.endReplaceGroup();
            if (!z || inkBounds2 == null) {
                composer4 = composer5;
                composer4.startReplaceGroup(-1280440373);
            } else {
                composer5.startReplaceGroup(-872294308);
                ComposerKt.sourceInformation(composer5, "144@9189L133");
                PreviewCoordinatesKt.m8615PreviewCoordinateControlIh1dARg(state, f2, f3, null, new PenPoint(inkBounds2.getLeft(), inkBounds2.getTop()), false, false, false, null, 0L, null, null, composer5, (i3 & 14) | ProfileVerifier.CompilationStatus.f218xf2722a21, 0, 4040);
                composer4 = composer5;
            }
            composer4.endReplaceGroup();
            Integer numValueOf = (pathDocument == null || (pages = pathDocument.getPages()) == null || (writingPage = (WritingPage) CollectionsKt.firstOrNull((List) pages)) == null || (strokes = writingPage.getStrokes()) == null) ? num : Integer.valueOf(strokes.size());
            if (str == null) {
                if (pathDocument == null) {
                    string = "识别中…";
                } else if (!state.hasContent(draft)) {
                    string = "打开图片 / PDF，或创建文字";
                } else if (numValueOf != null && numValueOf.intValue() == 0) {
                    string = "没有可加工路径";
                } else {
                    if (z) {
                        sbAppend = new StringBuilder("拖动框选 · 已选 ");
                    } else {
                        String sourceName = draft.getFondant().getSourceName();
                        if (StringsKt.isBlank(sourceName)) {
                            sourceName = "文字轮廓";
                        }
                        sbAppend = new StringBuilder().append((Object) sourceName).append(" · ");
                    }
                    string = sbAppend.append(numValueOf).append(" 条").toString();
                }
                str3 = string;
            } else {
                str3 = str;
            }
            Modifier modifierTestTag2 = TestTagKt.testTag(PaddingKt.m1451paddingqDBjuR0$default(boxScopeInstance.align(Modifier.INSTANCE, Alignment.INSTANCE.getBottomStart()), C1364Dp.m8149constructorimpl(8.0f), 0.0f, f, C1364Dp.m8149constructorimpl(8.0f), 2, null), "fondant_status");
            TextStyle bodySmall = MaterialTheme.INSTANCE.getTypography(composer4, MaterialTheme.$stable).getBodySmall();
            CloudColors cloudColors = CloudColors.INSTANCE;
            composer2 = composer4;
            LocalizedUiKt.m8673UiTextIbK3jfQ(str3, modifierTestTag2, str == null ? cloudColors.m8559getMuted0d7_KjU() : cloudColors.m8561getOrangeInk0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, TextOverflow.INSTANCE.m8085getEllipsisgIe3tQ8(), false, 1, 0, null, bodySmall, false, composer2, 0, 3120, 186360);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.fondant.FondantPreviewKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FondantPreviewKt.FondantPreview_3xixttE$lambda$32(state, draft, pathDocument, str, f, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final Offset FondantPreview_3xixttE$lambda$11(MutableState<Offset> mutableState) {
        return mutableState.getValue();
    }

    private static final Offset FondantPreview_3xixttE$lambda$8(MutableState<Offset> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PreviewPaperLayout FondantPreview_3xixttE$lambda$14(MutableState<PreviewPaperLayout> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Job FondantPreview_3xixttE$lambda$17(MutableState<Job> mutableState) {
        return mutableState.getValue();
    }

    static final Unit FondantPreview_3xixttE$lambda$31$lambda$23$lambda$22(SemanticsPropertyReceiver semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        SemanticsPropertiesKt.setContentDescription(semantics, UiRuntime.INSTANCE.text("拖动框选雕刻路径"));
        return Unit.INSTANCE;
    }

    static final Unit FondantPreview_3xixttE$lambda$31$lambda$29$lambda$28(float f, float f2, Density density, EditorDraft editorDraft, List list, InkBounds inkBounds, PreviewViewportState previewViewportState, MutableState mutableState, MutableState mutableState2, MutableState mutableState3, DrawScope Canvas) {
        Canvas canvas;
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        PreviewPaperLayout previewPaperLayout = PreviewRulersKt.previewPaperLayout(Float.intBitsToFloat((int) (Canvas.mo5940getSizeNHjbRc() >> 32)), Float.intBitsToFloat((int) (Canvas.mo5940getSizeNHjbRc() & BodyPartID.bodyIdMax)), f, f2, density.getDensity(), density.getFontScale(), true, true);
        if (!Intrinsics.areEqual(FondantPreview_3xixttE$lambda$14(mutableState), previewPaperLayout)) {
            mutableState.setValue(previewPaperLayout);
        }
        Canvas nativeCanvas = AndroidCanvas_androidKt.getNativeCanvas(Canvas.getDrawContext().getCanvas());
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(Math.max(0.2f, 1.0f / previewPaperLayout.getScale()));
        nativeCanvas.save();
        nativeCanvas.translate(previewPaperLayout.getLeft(), previewPaperLayout.getTop());
        nativeCanvas.scale(previewPaperLayout.getScale(), previewPaperLayout.getScale());
        List<Integer> selected = editorDraft.getFondant().getSelected();
        Set set = selected != null ? CollectionsKt.toSet(selected) : null;
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            PenStroke penStroke = (PenStroke) obj;
            paint.setColor(ColorKt.m5420toArgb8_81llA((set == null || set.contains(Integer.valueOf(i))) ? CloudColors.INSTANCE.m8552getBlueStrong0d7_KjU() : Color.m5365copywmQWz5c$default(CloudColors.INSTANCE.m8559getMuted0d7_KjU(), 0.35f, 0.0f, 0.0f, 0.0f, 14, null)));
            Path path = new Path();
            int i3 = 0;
            for (Object obj2 : penStroke.getPoints()) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                PenPoint penPoint = (PenPoint) obj2;
                if (i3 == 0) {
                    path.moveTo(penPoint.getX(), penPoint.getY());
                } else {
                    path.lineTo(penPoint.getX(), penPoint.getY());
                }
                i3 = i4;
            }
            nativeCanvas.drawPath(path, paint);
            i = i2;
        }
        if (set == null || inkBounds == null) {
            canvas = nativeCanvas;
        } else {
            paint.setColor(ColorKt.m5420toArgb8_81llA(CloudColors.INSTANCE.m8565getRed0d7_KjU()));
            paint.setStrokeWidth((Canvas.mo1034toPx0680j_4(C1364Dp.m8149constructorimpl(0.7f)) / previewViewportState.getZoom()) / previewPaperLayout.getScale());
            nativeCanvas.drawRect(inkBounds.getLeft(), inkBounds.getTop(), inkBounds.getRight(), inkBounds.getBottom(), paint);
            canvas = nativeCanvas;
        }
        canvas.restore();
        Offset offsetFondantPreview_3xixttE$lambda$8 = FondantPreview_3xixttE$lambda$8(mutableState2);
        Offset offsetFondantPreview_3xixttE$lambda$11 = FondantPreview_3xixttE$lambda$11(mutableState3);
        if (offsetFondantPreview_3xixttE$lambda$8 != null && offsetFondantPreview_3xixttE$lambda$11 != null) {
            Rect rect = new Rect(Math.min(Float.intBitsToFloat((int) (offsetFondantPreview_3xixttE$lambda$8.m5131unboximpl() >> 32)), Float.intBitsToFloat((int) (offsetFondantPreview_3xixttE$lambda$11.m5131unboximpl() >> 32))), Math.min(Float.intBitsToFloat((int) (offsetFondantPreview_3xixttE$lambda$8.m5131unboximpl() & BodyPartID.bodyIdMax)), Float.intBitsToFloat((int) (offsetFondantPreview_3xixttE$lambda$11.m5131unboximpl() & BodyPartID.bodyIdMax))), Math.max(Float.intBitsToFloat((int) (offsetFondantPreview_3xixttE$lambda$8.m5131unboximpl() >> 32)), Float.intBitsToFloat((int) (offsetFondantPreview_3xixttE$lambda$11.m5131unboximpl() >> 32))), Math.max(Float.intBitsToFloat((int) (offsetFondantPreview_3xixttE$lambda$8.m5131unboximpl() & BodyPartID.bodyIdMax)), Float.intBitsToFloat((int) (offsetFondantPreview_3xixttE$lambda$11.m5131unboximpl() & BodyPartID.bodyIdMax))));
            DrawScope.m5934drawRectnJ9OG0$default(Canvas, Color.m5365copywmQWz5c$default(CloudColors.INSTANCE.m8565getRed0d7_KjU(), 0.04f, 0.0f, 0.0f, 0.0f, 14, null), rect.m5156getTopLeftF1C5BW0(), rect.m5154getSizeNHjbRc(), 0.0f, null, null, 0, 120, null);
            DrawScope.m5934drawRectnJ9OG0$default(Canvas, CloudColors.INSTANCE.m8565getRed0d7_KjU(), rect.m5156getTopLeftF1C5BW0(), rect.m5154getSizeNHjbRc(), 0.0f, new Stroke(Canvas.mo1034toPx0680j_4(C1364Dp.m8149constructorimpl(0.7f)) / previewViewportState.getZoom(), 0.0f, 0, 0, null, 30, null), null, 0, 104, null);
        }
        return Unit.INSTANCE;
    }

    static final DisposableEffectResult FondantPreview_3xixttE$lambda$21$lambda$20(final WorkbenchState workbenchState, final MutableState mutableState, DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        return new DisposableEffectResult() { // from class: com.example.xie.workbench.fondant.FondantPreviewKt$FondantPreview_3xixttE$lambda$21$lambda$20$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
                Job jobFondantPreview_3xixttE$lambda$17 = FondantPreviewKt.FondantPreview_3xixttE$lambda$17(mutableState);
                if (jobFondantPreview_3xixttE$lambda$17 != null) {
                    Job.DefaultImpls.cancel$default(jobFondantPreview_3xixttE$lambda$17, (CancellationException) null, 1, (Object) null);
                }
                workbenchState.dragFondantSelection(false);
            }
        };
    }
}
