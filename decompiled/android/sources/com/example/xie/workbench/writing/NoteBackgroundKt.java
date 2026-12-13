package com.example.xie.workbench.writing;

import android.content.Context;
import android.net.Uri;
import androidx.activity.compose.ActivityResultRegistryKt;
import androidx.activity.compose.ManagedActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.SliderKt;
import androidx.compose.p000ui.Alignment;
import androidx.compose.p000ui.ComposedModifierKt;
import androidx.compose.p000ui.Modifier;
import androidx.compose.p000ui.layout.MeasurePolicy;
import androidx.compose.p000ui.node.ComposeUiNode;
import androidx.compose.p000ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p000ui.platform.TestTagKt;
import androidx.compose.p000ui.semantics.SemanticsModifierKt;
import androidx.compose.p000ui.semantics.SemanticsPropertiesKt;
import androidx.compose.p000ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.p000ui.unit.C0747Dp;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.example.xie.workbench.CreationMode;
import com.example.xie.workbench.EditorDraft;
import com.example.xie.workbench.NoteDemoControlsKt;
import com.example.xie.workbench.WorkbenchState;
import com.example.xie.workbench.localization.LocalizedUiKt;
import com.example.xie.workbench.localization.UiRuntime;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* compiled from: NoteBackground.kt */
@Metadata(m443d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0015\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0007¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, m444d2 = {"NoteBackgroundActions", "", "state", "Lcom/example/xie/workbench/WorkbenchState;", "(Lcom/example/xie/workbench/WorkbenchState;Landroidx/compose/runtime/Composer;I)V", "app"}, m445k = 2, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class NoteBackgroundKt {
    static final Unit NoteBackgroundActions$lambda$13(WorkbenchState workbenchState, int i, Composer composer, int i2) {
        NoteBackgroundActions(workbenchState, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void NoteBackgroundActions(final WorkbenchState state, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(state, "state");
        Composer startRestartGroup = composer.startRestartGroup(56355617);
        ComposerKt.sourceInformation(startRestartGroup, "C(NoteBackgroundActions)N(state)57@3034L7,58@3130L59,58@3057L132,59@3225L28,59@3194L1405:NoteBackground.kt#ccbhr6");
        if ((i & 6) == 0) {
            i2 = i | (startRestartGroup.changedInstance(state) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(56355617, i2, -1, "com.example.xie.workbench.writing.NoteBackgroundActions (NoteBackground.kt:56)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final Context context = (Context) consume;
            ActivityResultContracts.OpenDocument openDocument = new ActivityResultContracts.OpenDocument();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1676820868, "CC(remember):NoteBackground.kt#9igjgp");
            boolean changedInstance = startRestartGroup.changedInstance(state) | startRestartGroup.changedInstance(context);
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.example.xie.workbench.writing.NoteBackgroundKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return NoteBackgroundKt.NoteBackgroundActions$lambda$1$lambda$0(WorkbenchState.this, context, (Uri) obj);
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final ManagedActivityResultLauncher rememberLauncherForActivityResult = ActivityResultRegistryKt.rememberLauncherForActivityResult(openDocument, (Function1) rememberedValue, startRestartGroup, 0);
            Modifier noteDemoTarget = NoteDemoControlsKt.noteDemoTarget(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "background", startRestartGroup, 54);
            Arrangement.HorizontalOrVertical m1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C0747Dp.m8149constructorimpl(4.0f));
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(m1317spacedBy0680j_4, Alignment.INSTANCE.getStart(), startRestartGroup, 6);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, noteDemoTarget);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(startRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            startRestartGroup.startReusableNode();
            if (startRestartGroup.getInserting()) {
                startRestartGroup.createNode(constructor);
            } else {
                startRestartGroup.useNode();
            }
            Composer m4636constructorimpl = Updater.m4636constructorimpl(startRestartGroup);
            Updater.m4644setimpl(m4636constructorimpl, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(m4636constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(m4636constructorimpl, Integer.valueOf(hashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(m4636constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(m4636constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 502802839, "C60@3312L880:NoteBackground.kt#ccbhr6");
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical m1317spacedBy0680j_42 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C0747Dp.m8149constructorimpl(8.0f));
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(m1317spacedBy0680j_42, centerVertically, startRestartGroup, 54);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap2 = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(startRestartGroup, fillMaxWidth$default);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(startRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            startRestartGroup.startReusableNode();
            if (startRestartGroup.getInserting()) {
                startRestartGroup.createNode(constructor2);
            } else {
                startRestartGroup.useNode();
            }
            Composer m4636constructorimpl2 = Updater.m4636constructorimpl(startRestartGroup);
            Updater.m4644setimpl(m4636constructorimpl2, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(m4636constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(m4636constructorimpl2, Integer.valueOf(hashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(m4636constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(m4636constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -214942945, "C61@3460L53,61@3600L53,61@3449L204,62@3702L33,63@3818L83,62@3666L289:NoteBackground.kt#ccbhr6");
            boolean z = !state.getNoteBackgroundBusy();
            Modifier testTag = TestTagKt.testTag(Modifier.INSTANCE, "note_background_import");
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -561123300, "CC(remember):NoteBackground.kt#9igjgp");
            boolean changedInstance2 = startRestartGroup.changedInstance(rememberLauncherForActivityResult);
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.example.xie.workbench.writing.NoteBackgroundKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return NoteBackgroundKt.NoteBackgroundActions$lambda$12$lambda$11$lambda$3$lambda$2(ManagedActivityResultLauncher.this);
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ButtonKt.TextButton((Function0) rememberedValue2, testTag, z, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1947390806, true, new Function3() { // from class: com.example.xie.workbench.writing.NoteBackgroundKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return NoteBackgroundKt.NoteBackgroundActions$lambda$12$lambda$11$lambda$4(WorkbenchState.this, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, startRestartGroup, 54), startRestartGroup, 805306416, 504);
            startRestartGroup = startRestartGroup;
            float noteBackgroundDarkness = state.getNoteBackgroundDarkness();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -561115576, "CC(remember):NoteBackground.kt#9igjgp");
            boolean changedInstance3 = startRestartGroup.changedInstance(state);
            Object rememberedValue3 = startRestartGroup.rememberedValue();
            if (changedInstance3 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function1() { // from class: com.example.xie.workbench.writing.NoteBackgroundKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return NoteBackgroundKt.NoteBackgroundActions$lambda$12$lambda$11$lambda$6$lambda$5(WorkbenchState.this, ((Float) obj).floatValue());
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue3);
            }
            Function1 function1 = (Function1) rememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            Modifier testTag2 = TestTagKt.testTag(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), "note_background_darkness");
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -561111814, "CC(remember):NoteBackground.kt#9igjgp");
            Object rememberedValue4 = startRestartGroup.rememberedValue();
            if (rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = new Function1() { // from class: com.example.xie.workbench.writing.NoteBackgroundKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return NoteBackgroundKt.NoteBackgroundActions$lambda$12$lambda$11$lambda$8$lambda$7((SemanticsPropertyReceiver) obj);
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue4);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            SliderKt.Slider(noteBackgroundDarkness, function1, SemanticsModifierKt.semantics$default(testTag2, false, (Function1) rememberedValue4, 1, null), state.getNoteBackground() != null, RangesKt.rangeTo(0.0f, 1.0f), 0, null, null, null, startRestartGroup, 0, 480);
            if (state.getNoteBackground() != null) {
                startRestartGroup.startReplaceGroup(-561105953);
                ComposerKt.sourceInformation(startRestartGroup, "64@4009L59,64@3998L184");
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -561105726, "CC(remember):NoteBackground.kt#9igjgp");
                boolean changedInstance4 = startRestartGroup.changedInstance(state);
                Object rememberedValue5 = startRestartGroup.rememberedValue();
                if (changedInstance4 || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue5 = new Function0() { // from class: com.example.xie.workbench.writing.NoteBackgroundKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return NoteBackgroundKt.NoteBackgroundActions$lambda$12$lambda$11$lambda$10$lambda$9(WorkbenchState.this);
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue5);
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                IconButtonKt.IconButton((Function0) rememberedValue5, TestTagKt.testTag(Modifier.INSTANCE, "note_background_clear"), false, null, null, null, ComposableSingletons$NoteBackgroundKt.INSTANCE.m8679getLambda$521582482$app(), startRestartGroup, 1572912, 60);
                startRestartGroup = startRestartGroup;
            } else {
                startRestartGroup.startReplaceGroup(-218388069);
            }
            startRestartGroup.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            startRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            if (state.getNoteBackground() != null) {
                startRestartGroup.startReplaceGroup(503686958);
                ComposerKt.sourceInformation(startRestartGroup, "71@4359L224");
                EditorDraft editorDraft = (EditorDraft) MapsKt.getValue(state.getDrafts(), CreationMode.NOTE);
                WorkbenchState.WritingResult writingResult = state.writingResult(editorDraft);
                PathPreviewKt.RealPathPreview(editorDraft, writingResult != null ? writingResult.getDocument() : null, writingResult != null ? writingResult.getError() : null, TestTagKt.testTag(SizeKt.m1479height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), C0747Dp.m8149constructorimpl(160.0f)), "note_background_preview"), false, false, false, state.getNoteBackground(), state.getNoteBackgroundDarkness(), startRestartGroup, 3072, 112);
            } else {
                startRestartGroup.startReplaceGroup(499476631);
            }
            startRestartGroup.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            startRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.writing.NoteBackgroundKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return NoteBackgroundKt.NoteBackgroundActions$lambda$13(WorkbenchState.this, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit NoteBackgroundActions$lambda$1$lambda$0(WorkbenchState workbenchState, Context context, Uri uri) {
        if (uri != null) {
            workbenchState.importNoteBackground(context, uri);
        }
        return Unit.INSTANCE;
    }

    static final Unit NoteBackgroundActions$lambda$12$lambda$11$lambda$3$lambda$2(ManagedActivityResultLauncher managedActivityResultLauncher) {
        managedActivityResultLauncher.launch(new String[]{"image/*", "application/pdf"});
        return Unit.INSTANCE;
    }

    static final Unit NoteBackgroundActions$lambda$12$lambda$11$lambda$4(WorkbenchState workbenchState, RowScope TextButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
        ComposerKt.sourceInformation(composer, "C61@3601L51:NoteBackground.kt#ccbhr6");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1947390806, i, -1, "com.example.xie.workbench.writing.NoteBackgroundActions.<anonymous>.<anonymous>.<anonymous> (NoteBackground.kt:61)");
            }
            LocalizedUiKt.m8673UiTextIbK3jfQ(workbenchState.getNoteBackgroundBusy() ? "导入中…" : "导入背景", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit NoteBackgroundActions$lambda$12$lambda$11$lambda$6$lambda$5(WorkbenchState workbenchState, float f) {
        workbenchState.setNoteBackgroundDarkness(f);
        return Unit.INSTANCE;
    }

    static final Unit NoteBackgroundActions$lambda$12$lambda$11$lambda$8$lambda$7(SemanticsPropertyReceiver semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        SemanticsPropertiesKt.setContentDescription(semantics, UiRuntime.INSTANCE.text("背景明暗度"));
        return Unit.INSTANCE;
    }

    static final Unit NoteBackgroundActions$lambda$12$lambda$11$lambda$10$lambda$9(WorkbenchState workbenchState) {
        workbenchState.setNoteBackground(null);
        workbenchState.setNoteBackgroundDarkness(0.0f);
        return Unit.INSTANCE;
    }
}
