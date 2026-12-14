package com.example.xie.workbench.writing;

import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.BoxWithConstraintsKt;
import androidx.compose.foundation.layout.BoxWithConstraintsScope;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.AndroidMenu_androidKt;
import androidx.compose.p000ui.Alignment;
import androidx.compose.p000ui.ComposedModifierKt;
import androidx.compose.p000ui.Modifier;
import androidx.compose.p000ui.geometry.Offset;
import androidx.compose.p000ui.geometry.Rect;
import androidx.compose.p000ui.geometry.Size;
import androidx.compose.p000ui.graphics.Color;
import androidx.compose.p000ui.graphics.ColorKt;
import androidx.compose.p000ui.graphics.drawscope.DrawScope;
import androidx.compose.p000ui.graphics.drawscope.Stroke;
import androidx.compose.p000ui.input.pointer.PointerInputEventHandler;
import androidx.compose.p000ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.p000ui.layout.MeasurePolicy;
import androidx.compose.p000ui.node.ComposeUiNode;
import androidx.compose.p000ui.platform.CompositionLocalsKt;
import androidx.compose.p000ui.platform.TestTagKt;
import androidx.compose.p000ui.semantics.CustomAccessibilityAction;
import androidx.compose.p000ui.semantics.SemanticsModifierKt;
import androidx.compose.p000ui.semantics.SemanticsPropertiesKt;
import androidx.compose.p000ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.p000ui.unit.C1364Dp;
import androidx.compose.p000ui.unit.Density;
import androidx.compose.p000ui.unit.IntOffset;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.example.xie.p003ui.theme.CloudColors;
import com.example.xie.workbench.CreationMode;
import com.example.xie.workbench.EditorDraft;
import com.example.xie.workbench.EditorScreensKt;
import com.example.xie.workbench.NoteDemoControlsKt;
import com.example.xie.workbench.NoteDemoScene;
import com.example.xie.workbench.NoteDemoStep;
import com.example.xie.workbench.PreviewPaperLayout;
import com.example.xie.workbench.PreviewRulersKt;
import com.example.xie.workbench.WorkbenchState;
import com.example.xie.workbench.lesson.LessonElement;
import com.example.xie.workbench.localization.LocalizedUiKt;
import com.example.xie.workbench.localization.UiRuntime;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.bouncycastle.asn1.cmc.BodyPartID;
import org.bouncycastle.pqc.crypto.crystals.kyber.KyberEngine;
import org.opencv.videoio.Videoio;

/* JADX INFO: compiled from: NoteEditor.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000^\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a'\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¢\u0006\u0004\b\b\u0010\t\u001a/\u0010\n\u001a\u00020\u0001*\u00020\u000b2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\rH\u0001¢\u0006\u0002\u0010\u000e\u001a)\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\u0010\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0012\u0010\u0013\u001a1\u0010\u0014\u001a\u00020\u0001*\u00020\u000b2\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00112\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\rH\u0001¢\u0006\u0002\u0010\u0015\u001a'\u0010\u0016\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0001¢\u0006\u0002\u0010\u0019\u001a$\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001b2\u0006\u0010\u001f\u001a\u00020 H\u0000¨\u0006!²\u0006\n\u0010\"\u001a\u00020#X\u008a\u008e\u0002²\u0006\n\u0010\"\u001a\u00020#X\u008a\u008e\u0002²\u0006\f\u0010$\u001a\u0004\u0018\u00010%X\u008a\u008e\u0002²\u0006\f\u0010&\u001a\u0004\u0018\u00010%X\u008a\u008e\u0002"}, m444d2 = {"TextLayoutButton", "", "state", "Lcom/example/xie/workbench/WorkbenchState;", "draft", "Lcom/example/xie/workbench/EditorDraft;", "minimumWidth", "Landroidx/compose/ui/unit/Dp;", "TextLayoutButton-TDGSqEk", "(Lcom/example/xie/workbench/WorkbenchState;Lcom/example/xie/workbench/EditorDraft;FLandroidx/compose/runtime/Composer;I)V", "TextLayoutOptions", "Landroidx/compose/foundation/layout/ColumnScope;", "onDone", "Lkotlin/Function0;", "(Landroidx/compose/foundation/layout/ColumnScope;Lcom/example/xie/workbench/WorkbenchState;Lcom/example/xie/workbench/EditorDraft;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "NoteColorButton", "mode", "Lcom/example/xie/workbench/CreationMode;", "NoteColorButton-uFdPcIQ", "(Lcom/example/xie/workbench/WorkbenchState;FLcom/example/xie/workbench/CreationMode;Landroidx/compose/runtime/Composer;II)V", "NoteColorOptions", "(Landroidx/compose/foundation/layout/ColumnScope;Lcom/example/xie/workbench/WorkbenchState;Lcom/example/xie/workbench/CreationMode;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "TextPreviewSelection", "document", "Lcom/example/xie/workbench/writing/PathDocument;", "(Lcom/example/xie/workbench/WorkbenchState;Lcom/example/xie/workbench/EditorDraft;Lcom/example/xie/workbench/writing/PathDocument;Landroidx/compose/runtime/Composer;I)V", "noteGlyphRanges", "", "Lkotlin/ranges/IntRange;", "glyphs", "Lcom/example/xie/workbench/writing/GlyphPlacement;", "length", "", "app", "expanded", "", "origin", "Landroidx/compose/ui/geometry/Offset;", "cursor"}, m445k = 2, m446mv = {2, 2, 0}, m448xi = 48)
public final class NoteEditorKt {
    static final Unit NoteColorButton_uFdPcIQ$lambda$30(WorkbenchState workbenchState, float f, CreationMode creationMode, int i, int i2, Composer composer, int i3) {
        m8684NoteColorButtonuFdPcIQ(workbenchState, f, creationMode, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit NoteColorOptions$lambda$38(ColumnScope columnScope, WorkbenchState workbenchState, CreationMode creationMode, Function0 function0, int i, int i2, Composer composer, int i3) {
        NoteColorOptions(columnScope, workbenchState, creationMode, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit TextLayoutButton_TDGSqEk$lambda$11(WorkbenchState workbenchState, EditorDraft editorDraft, float f, int i, Composer composer, int i2) {
        m8685TextLayoutButtonTDGSqEk(workbenchState, editorDraft, f, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit TextLayoutOptions$lambda$18(ColumnScope columnScope, WorkbenchState workbenchState, EditorDraft editorDraft, Function0 function0, int i, Composer composer, int i2) {
        TextLayoutOptions(columnScope, workbenchState, editorDraft, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit TextPreviewSelection$lambda$39(WorkbenchState workbenchState, EditorDraft editorDraft, PathDocument pathDocument, int i, Composer composer, int i2) {
        TextPreviewSelection(workbenchState, editorDraft, pathDocument, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit TextPreviewSelection$lambda$40(WorkbenchState workbenchState, EditorDraft editorDraft, PathDocument pathDocument, int i, Composer composer, int i2) {
        TextPreviewSelection(workbenchState, editorDraft, pathDocument, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit TextPreviewSelection$lambda$81(WorkbenchState workbenchState, EditorDraft editorDraft, PathDocument pathDocument, int i, Composer composer, int i2) {
        TextPreviewSelection(workbenchState, editorDraft, pathDocument, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: TextLayoutButton-TDGSqEk, reason: not valid java name */
    public static final void m8685TextLayoutButtonTDGSqEk(final WorkbenchState state, final EditorDraft draft, final float f, Composer composer, final int i) {
        int i2;
        LessonElement lessonElementActive;
        List<PenStroke> vector;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(draft, "draft");
        Composer composerStartRestartGroup = composer.startRestartGroup(-557071164);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(TextLayoutButton)N(state,draft,minimumWidth:c#ui.unit.Dp)26@1136L46,28@1232L418:NoteEditor.kt#ccbhr6");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(state) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(draft) ? 32 : 16;
        }
        if ((i & KyberEngine.KyberPolyBytes) == 0) {
            i2 |= composerStartRestartGroup.changed(f) ? 256 : 128;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-557071164, i2, -1, "com.example.xie.workbench.writing.TextLayoutButton (NoteEditor.kt:25)");
            }
            CreationMode mode = draft.getMode();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1525527442, "CC(remember):NoteEditor.kt#9igjgp");
            boolean zChanged = composerStartRestartGroup.changed(mode.ordinal());
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final MutableState mutableState = (MutableState) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            String lowerCase = draft.getMode().name().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM4636constructorimpl = Updater.m4636constructorimpl(composerStartRestartGroup);
            Updater.m4644setimpl(composerM4636constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(composerM4636constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(composerM4636constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(composerM4636constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(composerM4636constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1757007159, "C30@1445L20,30@1515L19,30@1385L149,31@1566L20,31@1588L56,31@1543L101:NoteEditor.kt#ccbhr6");
            boolean z = !draft.getMode().isPageEditor() ? StringsKt.isBlank(draft.getText()) : (lessonElementActive = draft.getLesson().active(draft.getPage())) == null || (vector = lessonElementActive.getVector()) == null || !vector.isEmpty();
            Modifier modifierNoteDemoTarget = NoteDemoControlsKt.noteDemoTarget(TestTagKt.testTag(Modifier.INSTANCE, lowerCase + "_layout"), "排版", composerStartRestartGroup, 48);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1996348529, "CC(remember):NoteEditor.kt#9igjgp");
            boolean zChanged2 = composerStartRestartGroup.changed(mutableState);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.example.xie.workbench.writing.NoteEditorKt$$ExternalSyntheticLambda13
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return NoteEditorKt.TextLayoutButton_TDGSqEk$lambda$10$lambda$4$lambda$3(mutableState);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            EditorScreensKt.m8610EditorMenuButtonhGBTI10("排版", modifierNoteDemoTarget, z, f, (Function0) objRememberedValue2, composerStartRestartGroup, ((i2 << 3) & 7168) | 6, 0);
            boolean zTextLayoutButton_TDGSqEk$lambda$1 = TextLayoutButton_TDGSqEk$lambda$1(mutableState);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1996350162, "CC(remember):NoteEditor.kt#9igjgp");
            boolean zChanged3 = composerStartRestartGroup.changed(mutableState);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChanged3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function0() { // from class: com.example.xie.workbench.writing.NoteEditorKt$$ExternalSyntheticLambda14
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return NoteEditorKt.TextLayoutButton_TDGSqEk$lambda$10$lambda$6$lambda$5(mutableState);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            AndroidMenu_androidKt.m2337DropdownMenuIlH_yew(zTextLayoutButton_TDGSqEk$lambda$1, (Function0) objRememberedValue3, null, 0L, null, null, null, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-286947079, true, new Function3() { // from class: com.example.xie.workbench.writing.NoteEditorKt$$ExternalSyntheticLambda15
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return NoteEditorKt.TextLayoutButton_TDGSqEk$lambda$10$lambda$9(state, draft, mutableState, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 0, 48, 2044);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.writing.NoteEditorKt$$ExternalSyntheticLambda16
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return NoteEditorKt.TextLayoutButton_TDGSqEk$lambda$11(state, draft, f, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean TextLayoutButton_TDGSqEk$lambda$1(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void TextLayoutButton_TDGSqEk$lambda$2(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    static final Unit TextLayoutButton_TDGSqEk$lambda$10$lambda$4$lambda$3(MutableState mutableState) {
        TextLayoutButton_TDGSqEk$lambda$2(mutableState, true);
        return Unit.INSTANCE;
    }

    static final Unit TextLayoutButton_TDGSqEk$lambda$10$lambda$6$lambda$5(MutableState mutableState) {
        TextLayoutButton_TDGSqEk$lambda$2(mutableState, false);
        return Unit.INSTANCE;
    }

    static final Unit TextLayoutButton_TDGSqEk$lambda$10$lambda$9(WorkbenchState workbenchState, EditorDraft editorDraft, final MutableState mutableState, ColumnScope DropdownMenu, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(DropdownMenu, "$this$DropdownMenu");
        ComposerKt.sourceInformation(composer, "C31@1622L20,31@1590L52:NoteEditor.kt#ccbhr6");
        if ((i & 6) == 0) {
            i |= composer.changed(DropdownMenu) ? 4 : 2;
        }
        if (composer.shouldExecute((i & 19) != 18, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-286947079, i, -1, "com.example.xie.workbench.writing.TextLayoutButton.<anonymous>.<anonymous> (NoteEditor.kt:31)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, -878234867, "CC(remember):NoteEditor.kt#9igjgp");
            boolean zChanged = composer.changed(mutableState);
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.example.xie.workbench.writing.NoteEditorKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return NoteEditorKt.TextLayoutButton_TDGSqEk$lambda$10$lambda$9$lambda$8$lambda$7(mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            TextLayoutOptions(DropdownMenu, workbenchState, editorDraft, (Function0) objRememberedValue, composer, i & 14);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit TextLayoutButton_TDGSqEk$lambda$10$lambda$9$lambda$8$lambda$7(MutableState mutableState) {
        TextLayoutButton_TDGSqEk$lambda$2(mutableState, false);
        return Unit.INSTANCE;
    }

    public static final void TextLayoutOptions(final ColumnScope columnScope, final WorkbenchState state, final EditorDraft draft, final Function0<Unit> onDone, Composer composer, final int i) {
        Intrinsics.checkNotNullParameter(columnScope, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(draft, "draft");
        Intrinsics.checkNotNullParameter(onDone, "onDone");
        Composer composerStartRestartGroup = composer.startRestartGroup(164741020);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(TextLayoutOptions)N(state,draft,onDone)46@2240L41,46@2190L149:NoteEditor.kt#ccbhr6");
        int i2 = (i & 48) == 0 ? (composerStartRestartGroup.changedInstance(state) ? 32 : 16) | i : i;
        if ((i & KyberEngine.KyberPolyBytes) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(draft) ? 256 : 128;
        }
        int i3 = 2048;
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onDone) ? 2048 : 1024;
        }
        boolean z = true;
        if (composerStartRestartGroup.shouldExecute((i2 & 1169) != 1168, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(164741020, i2, -1, "com.example.xie.workbench.writing.TextLayoutOptions (NoteEditor.kt:36)");
            }
            String lowerCase = draft.getMode().name().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            composerStartRestartGroup.startReplaceGroup(-597658847);
            ComposerKt.sourceInformation(composerStartRestartGroup, "*43@2043L25,43@2080L20,43@2019L160");
            for (final GridAlignment gridAlignment : GridAlignment.getEntries()) {
                ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(820405094, z, new Function2() { // from class: com.example.xie.workbench.writing.NoteEditorKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return NoteEditorKt.TextLayoutOptions$lambda$15$lambda$12(gridAlignment, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1382055498, "CC(remember):NoteEditor.kt#9igjgp");
                boolean zChangedInstance = composerStartRestartGroup.changedInstance(state) | composerStartRestartGroup.changedInstance(draft) | ((i2 & 7168) == i3 ? z : false) | composerStartRestartGroup.changed(gridAlignment.ordinal());
                Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.example.xie.workbench.writing.NoteEditorKt$$ExternalSyntheticLambda9
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return NoteEditorKt.TextLayoutOptions$lambda$15$lambda$14$lambda$13(gridAlignment, state, draft, onDone);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                AndroidMenu_androidKt.DropdownMenuItem(composableLambdaRememberComposableLambda, (Function0) objRememberedValue, TestTagKt.testTag(Modifier.INSTANCE, lowerCase + "_align_" + gridAlignment.name()), null, null, false, null, null, null, composerStartRestartGroup, 6, 504);
                i2 = i2;
                i3 = i3;
                z = z;
            }
            int i4 = i2;
            int i5 = i3;
            boolean z2 = z;
            composerStartRestartGroup.endReplaceGroup();
            Function2<Composer, Integer, Unit> lambda$1100791244$app = ComposableSingletons$NoteEditorKt.INSTANCE.getLambda$1100791244$app();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -597650939, "CC(remember):NoteEditor.kt#9igjgp");
            boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(state) | composerStartRestartGroup.changedInstance(draft) | ((i4 & 7168) == i5 ? z2 : false);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.example.xie.workbench.writing.NoteEditorKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return NoteEditorKt.TextLayoutOptions$lambda$17$lambda$16(state, draft, onDone);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            AndroidMenu_androidKt.DropdownMenuItem(lambda$1100791244$app, (Function0) objRememberedValue2, TestTagKt.testTag(Modifier.INSTANCE, lowerCase + "_indent"), null, null, false, null, null, null, composerStartRestartGroup, 6, 504);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.writing.NoteEditorKt$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return NoteEditorKt.TextLayoutOptions$lambda$18(columnScope, state, draft, onDone, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static /* synthetic */ void TextLayoutOptions$apply$default(WorkbenchState workbenchState, EditorDraft editorDraft, Function0 function0, GridAlignment gridAlignment, int i, int i2, Object obj) {
        if ((i2 & 16) != 0) {
            i = 0;
        }
        TextLayoutOptions$apply(workbenchState, editorDraft, function0, gridAlignment, i);
    }

    private static final void TextLayoutOptions$apply(WorkbenchState workbenchState, EditorDraft editorDraft, Function0<Unit> function0, GridAlignment gridAlignment, int i) {
        NoteFormattingKt.applyTextLayout(workbenchState, editorDraft.getMode(), gridAlignment, i);
        function0.invoke();
    }

    static final Unit TextLayoutOptions$lambda$15$lambda$12(GridAlignment gridAlignment, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C43@2045L21:NoteEditor.kt#ccbhr6");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(820405094, i, -1, "com.example.xie.workbench.writing.TextLayoutOptions.<anonymous>.<anonymous> (NoteEditor.kt:43)");
            }
            LocalizedUiKt.m8673UiTextIbK3jfQ(gridAlignment.getLabel(), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit TextLayoutOptions$lambda$15$lambda$14$lambda$13(GridAlignment gridAlignment, WorkbenchState workbenchState, EditorDraft editorDraft, Function0 function0) {
        TextLayoutOptions$apply$default(workbenchState, editorDraft, function0, gridAlignment, 0, 16, null);
        return Unit.INSTANCE;
    }

    static final Unit TextLayoutOptions$lambda$17$lambda$16(WorkbenchState workbenchState, EditorDraft editorDraft, Function0 function0) {
        TextLayoutOptions$apply(workbenchState, editorDraft, function0, GridAlignment.Left, 2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: NoteColorButton-uFdPcIQ, reason: not valid java name */
    public static final void m8684NoteColorButtonuFdPcIQ(final WorkbenchState state, final float f, CreationMode creationMode, Composer composer, final int i, final int i2) {
        int i3;
        final CreationMode creationMode2;
        Intrinsics.checkNotNullParameter(state, "state");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1078000686);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(NoteColorButton)N(state,minimumWidth:c#ui.unit.Dp,mode)52@2487L34,53@2526L342:NoteEditor.kt#ccbhr6");
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(state) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(f) ? 32 : 16;
        }
        int i4 = i2 & 4;
        if (i4 != 0) {
            i3 |= KyberEngine.KyberPolyBytes;
        } else if ((i & KyberEngine.KyberPolyBytes) == 0) {
            i3 |= composerStartRestartGroup.changed(creationMode == null ? -1 : creationMode.ordinal()) ? 256 : 128;
        }
        if (!composerStartRestartGroup.shouldExecute((i3 & 147) != 146, i3 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
            creationMode2 = creationMode;
        } else {
            final CreationMode creationMode3 = i4 != 0 ? CreationMode.NOTE : creationMode;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1078000686, i3, -1, "com.example.xie.workbench.writing.NoteColorButton (NoteEditor.kt:51)");
            }
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -871536268, "CC(remember):NoteEditor.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final MutableState mutableState = (MutableState) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM4636constructorimpl = Updater.m4636constructorimpl(composerStartRestartGroup);
            Updater.m4644setimpl(composerM4636constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(composerM4636constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(composerM4636constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(composerM4636constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(composerM4636constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 462455349, "C54@2615L20,55@2735L19,54@2540L214,56@2786L20,56@2808L54,56@2763L99:NoteEditor.kt#ccbhr6");
            Modifier.Companion companion2 = Modifier.INSTANCE;
            String lowerCase = creationMode3.name().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            Modifier modifierNoteDemoTarget = NoteDemoControlsKt.noteDemoTarget(TestTagKt.testTag(companion2, lowerCase + "_colors"), "多色", composerStartRestartGroup, 48);
            boolean z = !StringsKt.isBlank(((EditorDraft) MapsKt.getValue(state.getDrafts(), creationMode3)).getText());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -400718145, "CC(remember):NoteEditor.kt#9igjgp");
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.example.xie.workbench.writing.NoteEditorKt$$ExternalSyntheticLambda21
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return NoteEditorKt.NoteColorButton_uFdPcIQ$lambda$29$lambda$23$lambda$22(mutableState);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            EditorScreensKt.m8610EditorMenuButtonhGBTI10("多色", modifierNoteDemoTarget, z, f, (Function0) objRememberedValue2, composerStartRestartGroup, ((i3 << 6) & 7168) | 24582, 0);
            boolean zNoteColorButton_uFdPcIQ$lambda$20 = NoteColorButton_uFdPcIQ$lambda$20(mutableState);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -400716512, "CC(remember):NoteEditor.kt#9igjgp");
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function0() { // from class: com.example.xie.workbench.writing.NoteEditorKt$$ExternalSyntheticLambda22
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return NoteEditorKt.NoteColorButton_uFdPcIQ$lambda$29$lambda$25$lambda$24(mutableState);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-807876601, true, new Function3() { // from class: com.example.xie.workbench.writing.NoteEditorKt$$ExternalSyntheticLambda23
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return NoteEditorKt.NoteColorButton_uFdPcIQ$lambda$29$lambda$28(state, creationMode3, mutableState, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54);
            CreationMode creationMode4 = creationMode3;
            AndroidMenu_androidKt.m2337DropdownMenuIlH_yew(zNoteColorButton_uFdPcIQ$lambda$20, (Function0) objRememberedValue3, null, 0L, null, null, null, 0L, 0.0f, 0.0f, null, composableLambdaRememberComposableLambda, composerStartRestartGroup, 48, 48, 2044);
            composerStartRestartGroup = composerStartRestartGroup;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            creationMode2 = creationMode4;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.writing.NoteEditorKt$$ExternalSyntheticLambda24
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return NoteEditorKt.NoteColorButton_uFdPcIQ$lambda$30(state, f, creationMode2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean NoteColorButton_uFdPcIQ$lambda$20(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void NoteColorButton_uFdPcIQ$lambda$21(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    static final Unit NoteColorButton_uFdPcIQ$lambda$29$lambda$23$lambda$22(MutableState mutableState) {
        NoteColorButton_uFdPcIQ$lambda$21(mutableState, true);
        return Unit.INSTANCE;
    }

    static final Unit NoteColorButton_uFdPcIQ$lambda$29$lambda$25$lambda$24(MutableState mutableState) {
        NoteColorButton_uFdPcIQ$lambda$21(mutableState, false);
        return Unit.INSTANCE;
    }

    static final Unit NoteColorButton_uFdPcIQ$lambda$29$lambda$28(WorkbenchState workbenchState, CreationMode creationMode, final MutableState mutableState, ColumnScope DropdownMenu, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(DropdownMenu, "$this$DropdownMenu");
        ComposerKt.sourceInformation(composer, "C56@2840L20,56@2810L50:NoteEditor.kt#ccbhr6");
        if ((i & 6) == 0) {
            i |= composer.changed(DropdownMenu) ? 4 : 2;
        }
        if (composer.shouldExecute((i & 19) != 18, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-807876601, i, -1, "com.example.xie.workbench.writing.NoteColorButton.<anonymous>.<anonymous> (NoteEditor.kt:56)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, 1019668059, "CC(remember):NoteEditor.kt#9igjgp");
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.example.xie.workbench.writing.NoteEditorKt$$ExternalSyntheticLambda19
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return NoteEditorKt.NoteColorButton_uFdPcIQ$lambda$29$lambda$28$lambda$27$lambda$26(mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            NoteColorOptions(DropdownMenu, workbenchState, creationMode, (Function0) objRememberedValue, composer, (i & 14) | 3072, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit NoteColorButton_uFdPcIQ$lambda$29$lambda$28$lambda$27$lambda$26(MutableState mutableState) {
        NoteColorButton_uFdPcIQ$lambda$21(mutableState, false);
        return Unit.INSTANCE;
    }

    public static final void NoteColorOptions(final ColumnScope columnScope, final WorkbenchState state, CreationMode creationMode, final Function0<Unit> onDone, Composer composer, final int i, final int i2) {
        final CreationMode creationMode2;
        Intrinsics.checkNotNullParameter(columnScope, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(onDone, "onDone");
        Composer composerStartRestartGroup = composer.startRestartGroup(387111618);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(NoteColorOptions)N(state,mode,onDone)*63@3087L21,68@3315L47,63@3124L179,63@3063L377:NoteEditor.kt#ccbhr6");
        int i3 = (i & 48) == 0 ? (composerStartRestartGroup.changedInstance(state) ? 32 : 16) | i : i;
        int i4 = i2 & 2;
        int i5 = 256;
        if (i4 != 0) {
            i3 |= KyberEngine.KyberPolyBytes;
        } else if ((i & KyberEngine.KyberPolyBytes) == 0) {
            i3 |= composerStartRestartGroup.changed(creationMode == null ? -1 : creationMode.ordinal()) ? 256 : 128;
        }
        int i6 = 2048;
        if ((i & 3072) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onDone) ? 2048 : 1024;
        }
        boolean z = true;
        if (composerStartRestartGroup.shouldExecute((i3 & 1169) != 1168, i3 & 1)) {
            final CreationMode creationMode3 = i4 != 0 ? CreationMode.NOTE : creationMode;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(387111618, i3, -1, "com.example.xie.workbench.writing.NoteColorOptions (NoteEditor.kt:61)");
            }
            for (final NotePenColor notePenColor : NotePenColor.getEntries()) {
                Modifier.Companion companion = Modifier.INSTANCE;
                String lowerCase = creationMode3.name().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                Modifier modifierTestTag = TestTagKt.testTag(companion, lowerCase + "_color_" + notePenColor.name());
                ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(563026071, z, new Function2() { // from class: com.example.xie.workbench.writing.NoteEditorKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return NoteEditorKt.NoteColorOptions$lambda$37$lambda$31(notePenColor, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1932745450, "CC(remember):NoteEditor.kt#9igjgp");
                boolean zChangedInstance = composerStartRestartGroup.changedInstance(state) | composerStartRestartGroup.changed(notePenColor.ordinal()) | ((i3 & 896) == i5) | ((i3 & 7168) == i6);
                Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.example.xie.workbench.writing.NoteEditorKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return NoteEditorKt.NoteColorOptions$lambda$37$lambda$33$lambda$32(state, notePenColor, creationMode3, onDone);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                AndroidMenu_androidKt.DropdownMenuItem(composableLambdaRememberComposableLambda, (Function0) objRememberedValue, modifierTestTag, ComposableLambdaKt.rememberComposableLambda(739764890, true, new Function2() { // from class: com.example.xie.workbench.writing.NoteEditorKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return NoteEditorKt.NoteColorOptions$lambda$37$lambda$36(notePenColor, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), null, false, null, null, null, composerStartRestartGroup, 3078, 496);
                creationMode3 = creationMode3;
                i5 = 256;
                z = true;
                i6 = i6;
            }
            CreationMode creationMode4 = creationMode3;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            creationMode2 = creationMode4;
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            creationMode2 = creationMode;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.writing.NoteEditorKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return NoteEditorKt.NoteColorOptions$lambda$38(columnScope, state, creationMode2, onDone, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit NoteColorOptions$lambda$37$lambda$31(NotePenColor notePenColor, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C63@3089L17:NoteEditor.kt#ccbhr6");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(563026071, i, -1, "com.example.xie.workbench.writing.NoteColorOptions.<anonymous>.<anonymous> (NoteEditor.kt:63)");
            }
            LocalizedUiKt.m8673UiTextIbK3jfQ(notePenColor.getLabel(), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit NoteColorOptions$lambda$37$lambda$36(final NotePenColor notePenColor, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C64@3167L126,64@3138L155:NoteEditor.kt#ccbhr6");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(739764890, i, -1, "com.example.xie.workbench.writing.NoteColorOptions.<anonymous>.<anonymous> (NoteEditor.kt:64)");
            }
            Modifier modifierM1493size3ABfNKs = SizeKt.m1493size3ABfNKs(Modifier.INSTANCE, C1364Dp.m8149constructorimpl(18.0f));
            ComposerKt.sourceInformationMarkerStart(composer, -2050510344, "CC(remember):NoteEditor.kt#9igjgp");
            boolean zChanged = composer.changed(notePenColor.ordinal());
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.example.xie.workbench.writing.NoteEditorKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return NoteEditorKt.NoteColorOptions$lambda$37$lambda$36$lambda$35$lambda$34(notePenColor, (DrawScope) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            CanvasKt.Canvas(modifierM1493size3ABfNKs, (Function1) objRememberedValue, composer, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit NoteColorOptions$lambda$37$lambda$36$lambda$35$lambda$34(NotePenColor notePenColor, DrawScope Canvas) {
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        DrawScope.m5921drawCircleVaOC9Bg$default(Canvas, ColorKt.Color(notePenColor.getArgb()), 0.0f, 0L, 0.0f, null, null, 0, 126, null);
        DrawScope.m5921drawCircleVaOC9Bg$default(Canvas, CloudColors.INSTANCE.m8559getMuted0d7_KjU(), 0.0f, 0L, 0.0f, new Stroke(Canvas.mo1034toPx0680j_4(C1364Dp.m8149constructorimpl(1.0f)), 0.0f, 0, 0, null, 30, null), null, 0, Videoio.CAP_PROP_OPENNI2_SYNC, null);
        return Unit.INSTANCE;
    }

    static final Unit NoteColorOptions$lambda$37$lambda$33$lambda$32(WorkbenchState workbenchState, NotePenColor notePenColor, CreationMode creationMode, Function0 function0) {
        NoteFormattingKt.applyNoteColor(workbenchState, notePenColor, creationMode);
        function0.invoke();
        return Unit.INSTANCE;
    }

    public static final void TextPreviewSelection(final WorkbenchState state, final EditorDraft draft, final PathDocument pathDocument, Composer composer, final int i) {
        final WorkbenchState workbenchState;
        final EditorDraft editorDraft;
        final PathDocument pathDocument2;
        Composer composer2;
        List<WritingPage> pages;
        WritingPage writingPage;
        Object obj;
        Object objMutableStateOf$default;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(draft, "draft");
        Composer composerStartRestartGroup = composer.startRestartGroup(1576548480);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(TextPreviewSelection)N(state,draft,document)79@3859L7,80@3887L273,85@4179L60,86@4258L60,102@5400L4252,102@5357L4295:NoteEditor.kt#ccbhr6");
        int i2 = (i & 6) == 0 ? (composerStartRestartGroup.changedInstance(state) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(draft) ? 32 : 16;
        }
        if ((i & KyberEngine.KyberPolyBytes) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(pathDocument) ? 256 : 128;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1576548480, i2, -1, "com.example.xie.workbench.writing.TextPreviewSelection (NoteEditor.kt:74)");
            }
            if (pathDocument == null || (pages = pathDocument.getPages()) == null || (writingPage = (WritingPage) CollectionsKt.getOrNull(pages, draft.getPage())) == null) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.writing.NoteEditorKt$$ExternalSyntheticLambda25
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return NoteEditorKt.TextPreviewSelection$lambda$39(state, draft, pathDocument, i, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            if (writingPage.getValidationError() != null) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup2 != null) {
                    scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.example.xie.workbench.writing.NoteEditorKt$$ExternalSyntheticLambda26
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return NoteEditorKt.TextPreviewSelection$lambda$40(state, draft, pathDocument, i, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            final CreationMode mode = draft.getMode();
            final String lowerCase = mode.name().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localDensity);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final Density density = (Density) objConsume;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1060355119, "CC(remember):NoteEditor.kt#9igjgp");
            boolean zChanged = composerStartRestartGroup.changed(writingPage);
            ArrayList arrayListRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || arrayListRememberedValue == Composer.INSTANCE.getEmpty()) {
                List<GlyphPlacement> glyphs = writingPage.getGlyphs();
                ArrayList<GlyphPlacement> arrayList = new ArrayList();
                for (Object obj2 : glyphs) {
                    if (((GlyphPlacement) obj2).getSourceOffset() >= 0) {
                        arrayList.add(obj2);
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                for (GlyphPlacement glyphPlacement : arrayList) {
                    InkBounds inkBoundsBounds = GlyphGeometryKt.bounds(writingPage.getStrokes().subList(glyphPlacement.getFirstStroke(), glyphPlacement.getFirstStroke() + glyphPlacement.getStrokeCount()));
                    Pair pairM451to = inkBoundsBounds != null ? TuplesKt.m451to(glyphPlacement, new Rect(inkBoundsBounds.getLeft(), inkBoundsBounds.getTop(), inkBoundsBounds.getRight(), inkBoundsBounds.getBottom())) : null;
                    if (pairM451to != null) {
                        arrayList2.add(pairM451to);
                    }
                    writingPage = writingPage;
                }
                arrayListRememberedValue = arrayList2;
                composerStartRestartGroup.updateRememberedValue(arrayListRememberedValue);
            }
            final List list = (List) arrayListRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            int page = draft.getPage();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1060345988, "CC(remember):NoteEditor.kt#9igjgp");
            boolean zChanged2 = composerStartRestartGroup.changed(page) | composerStartRestartGroup.changed(pathDocument);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged2 || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                MutableState mutableStateMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default);
                objRememberedValue = mutableStateMutableStateOf$default;
            }
            final MutableState mutableState = (MutableState) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            int page2 = draft.getPage();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1060343460, "CC(remember):NoteEditor.kt#9igjgp");
            boolean zChanged3 = composerStartRestartGroup.changed(page2) | composerStartRestartGroup.changed(pathDocument);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChanged3 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                obj = null;
                objMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objMutableStateOf$default);
            } else {
                objMutableStateOf$default = objRememberedValue2;
                obj = null;
            }
            final MutableState mutableState2 = (MutableState) objMutableStateOf$default;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final List<IntRange> listTextSelection = state.textSelection(mode);
            Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, obj);
            Function3 function3 = new Function3() { // from class: com.example.xie.workbench.writing.NoteEditorKt$$ExternalSyntheticLambda27
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj3, Object obj4, Object obj5) {
                    return NoteEditorKt.TextPreviewSelection$lambda$80(lowerCase, state, mode, draft, list, pathDocument, density, mutableState, mutableState2, listTextSelection, (BoxWithConstraintsScope) obj3, (Composer) obj4, ((Integer) obj5).intValue());
                }
            };
            workbenchState = state;
            editorDraft = draft;
            pathDocument2 = pathDocument;
            composer2 = composerStartRestartGroup;
            BoxWithConstraintsKt.BoxWithConstraints(modifierFillMaxSize$default, null, false, ComposableLambdaKt.rememberComposableLambda(1358161642, true, function3, composerStartRestartGroup, 54), composer2, 3078, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            workbenchState = state;
            editorDraft = draft;
            pathDocument2 = pathDocument;
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup3 = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup3 != null) {
            scopeUpdateScopeEndRestartGroup3.updateScope(new Function2() { // from class: com.example.xie.workbench.writing.NoteEditorKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    return NoteEditorKt.TextPreviewSelection$lambda$81(workbenchState, editorDraft, pathDocument2, i, (Composer) obj3, ((Integer) obj4).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Offset TextPreviewSelection$lambda$46(MutableState<Offset> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Offset TextPreviewSelection$lambda$49(MutableState<Offset> mutableState) {
        return mutableState.getValue();
    }

    private static final Rect TextPreviewSelection$demoRegion(EditorDraft editorDraft, List<Pair<GlyphPlacement, Rect>> list, PathDocument pathDocument, Density density, List<IntRange> list2, long j, boolean z) {
        Integer numValueOf = Integer.valueOf(StringsKt.indexOf$default((CharSequence) editorDraft.getText(), '\n', 0, false, 6, (Object) null));
        if (numValueOf.intValue() < 0) {
            numValueOf = null;
        }
        int iIntValue = numValueOf != null ? numValueOf.intValue() : editorDraft.getText().length();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            GlyphPlacement glyphPlacement = (GlyphPlacement) ((Pair) obj).component1();
            if (z) {
                if (glyphPlacement.getSourceOffset() < iIntValue) {
                    arrayList.add(obj);
                    break;
                }
            } else {
                List<IntRange> list3 = list2;
                if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                    for (IntRange intRange : list3) {
                        int first = intRange.getFirst();
                        int last = intRange.getLast();
                        int sourceOffset = glyphPlacement.getSourceOffset();
                        if (first <= sourceOffset && sourceOffset <= last) {
                            arrayList.add(obj);
                            break;
                            break;
                        }
                    }
                }
            }
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add((Rect) ((Pair) it.next()).getSecond());
        }
        ArrayList arrayList4 = arrayList3;
        if (arrayList4.isEmpty()) {
            return Rect.INSTANCE.getZero();
        }
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & BodyPartID.bodyIdMax));
        Intrinsics.checkNotNull(pathDocument);
        PreviewPaperLayout previewPaperLayout = PreviewRulersKt.previewPaperLayout(fIntBitsToFloat, fIntBitsToFloat2, pathDocument.getPaperWidthMm(), pathDocument.getPaperHeightMm(), density.getDensity(), density.getFontScale(), true, true);
        float left = previewPaperLayout.getLeft();
        ArrayList arrayList5 = arrayList4;
        Iterator it2 = arrayList5.iterator();
        if (!it2.hasNext()) {
            throw new NoSuchElementException();
        }
        float left2 = ((Rect) it2.next()).getLeft();
        while (it2.hasNext()) {
            left2 = Math.min(left2, ((Rect) it2.next()).getLeft());
        }
        float viewportLeftMm = left + ((left2 - pathDocument.getViewportLeftMm()) * previewPaperLayout.getScale());
        float top = previewPaperLayout.getTop();
        Iterator it3 = arrayList5.iterator();
        if (!it3.hasNext()) {
            throw new NoSuchElementException();
        }
        float top2 = ((Rect) it3.next()).getTop();
        while (it3.hasNext()) {
            top2 = Math.min(top2, ((Rect) it3.next()).getTop());
        }
        float viewportTopMm = top + ((top2 - pathDocument.getViewportTopMm()) * previewPaperLayout.getScale());
        float left3 = previewPaperLayout.getLeft();
        Iterator it4 = arrayList5.iterator();
        if (!it4.hasNext()) {
            throw new NoSuchElementException();
        }
        float right = ((Rect) it4.next()).getRight();
        while (it4.hasNext()) {
            right = Math.max(right, ((Rect) it4.next()).getRight());
        }
        float viewportLeftMm2 = left3 + ((right - pathDocument.getViewportLeftMm()) * previewPaperLayout.getScale());
        float top3 = previewPaperLayout.getTop();
        Iterator it5 = arrayList5.iterator();
        if (it5.hasNext()) {
            float bottom = ((Rect) it5.next()).getBottom();
            while (it5.hasNext()) {
                bottom = Math.max(bottom, ((Rect) it5.next()).getBottom());
            }
            return new Rect(viewportLeftMm, viewportTopMm, viewportLeftMm2, top3 + ((bottom - pathDocument.getViewportTopMm()) * previewPaperLayout.getScale()));
        }
        throw new NoSuchElementException();
    }

    static final Unit TextPreviewSelection$lambda$80(String str, WorkbenchState workbenchState, final CreationMode creationMode, final EditorDraft editorDraft, List list, final PathDocument pathDocument, Density density, MutableState mutableState, MutableState mutableState2, List list2, BoxWithConstraintsScope BoxWithConstraints, Composer composer, int i) {
        final WorkbenchState workbenchState2 = workbenchState;
        final List list3 = list;
        final Density density2 = density;
        final MutableState mutableState3 = mutableState;
        final MutableState mutableState4 = mutableState2;
        Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
        ComposerKt.sourceInformation(composer, "C104@5501L815,117@6368L158,120@6587L1116,134@7705L1264,103@5410L3559,152@8996L7:NoteEditor.kt#ccbhr6");
        int i2 = (i & 6) == 0 ? i | (composer.changed(BoxWithConstraints) ? 4 : 2) : i;
        if (composer.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1358161642, i2, -1, "com.example.xie.workbench.writing.TextPreviewSelection.<anonymous> (NoteEditor.kt:103)");
            }
            Modifier modifierTestTag = TestTagKt.testTag(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), str + "_selection_canvas");
            ComposerKt.sourceInformationMarkerStart(composer, -476715975, "CC(remember):NoteEditor.kt#9igjgp");
            CreationMode creationMode2 = creationMode;
            boolean zChangedInstance = composer.changedInstance(workbenchState2) | composer.changed(creationMode2.ordinal()) | composer.changedInstance(editorDraft) | composer.changedInstance(list3);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.example.xie.workbench.writing.NoteEditorKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return NoteEditorKt.TextPreviewSelection$lambda$80$lambda$65$lambda$64(workbenchState2, creationMode, editorDraft, list3, (SemanticsPropertyReceiver) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            Modifier modifierSemantics$default = SemanticsModifierKt.semantics$default(modifierTestTag, false, (Function1) objRememberedValue, 1, null);
            Object[] objArr = {creationMode, pathDocument, Integer.valueOf(editorDraft.getPage())};
            ComposerKt.sourceInformationMarkerStart(composer, -476688888, "CC(remember):NoteEditor.kt#9igjgp");
            boolean zChangedInstance2 = composer.changedInstance(workbenchState2) | composer.changed(creationMode2.ordinal());
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = (PointerInputEventHandler) new NoteEditorKt$TextPreviewSelection$2$2$1(workbenchState2, creationMode);
                composer.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            Modifier modifierPointerInput = SuspendingPointerInputFilterKt.pointerInput(modifierSemantics$default, objArr, (PointerInputEventHandler) objRememberedValue2);
            Object[] objArr2 = {creationMode, pathDocument, Integer.valueOf(editorDraft.getPage()), density2};
            ComposerKt.sourceInformationMarkerStart(composer, -476680922, "CC(remember):NoteEditor.kt#9igjgp");
            boolean zChangedInstance3 = composer.changedInstance(pathDocument) | composer.changed(density2) | composer.changed(mutableState3) | composer.changed(mutableState4) | composer.changedInstance(workbenchState2) | composer.changed(creationMode2.ordinal()) | composer.changedInstance(list3) | composer.changedInstance(editorDraft);
            Object objRememberedValue3 = composer.rememberedValue();
            if (zChangedInstance3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                Object noteEditorKt$TextPreviewSelection$2$3$1 = new NoteEditorKt$TextPreviewSelection$2$3$1(pathDocument, density2, mutableState3, mutableState4, workbenchState2, creationMode, list3, editorDraft);
                mutableState3 = mutableState3;
                workbenchState2 = workbenchState2;
                list3 = list3;
                mutableState4 = mutableState4;
                objRememberedValue3 = (PointerInputEventHandler) noteEditorKt$TextPreviewSelection$2$3$1;
                composer.updateRememberedValue(objRememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            Modifier modifierPointerInput2 = SuspendingPointerInputFilterKt.pointerInput(modifierPointerInput, objArr2, (PointerInputEventHandler) objRememberedValue3);
            ComposerKt.sourceInformationMarkerStart(composer, -476644998, "CC(remember):NoteEditor.kt#9igjgp");
            boolean zChangedInstance4 = composer.changedInstance(pathDocument) | composer.changed(density2) | composer.changedInstance(workbenchState2) | composer.changed(creationMode2.ordinal()) | composer.changedInstance(list3) | composer.changed(mutableState3) | composer.changed(mutableState4);
            Object objRememberedValue4 = composer.rememberedValue();
            if (zChangedInstance4 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                Object obj = new Function1() { // from class: com.example.xie.workbench.writing.NoteEditorKt$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return NoteEditorKt.TextPreviewSelection$lambda$80$lambda$72$lambda$71(pathDocument, density2, workbenchState2, creationMode, list3, mutableState3, mutableState4, (DrawScope) obj2);
                    }
                };
                composer.updateRememberedValue(obj);
                objRememberedValue4 = obj;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            CanvasKt.Canvas(modifierPointerInput2, (Function1) objRememberedValue4, composer, 0);
            ProvidableCompositionLocal<NoteDemoStep> localNoteDemo = NoteDemoControlsKt.getLocalNoteDemo();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composer.consume(localNoteDemo);
            ComposerKt.sourceInformationMarkerEnd(composer);
            NoteDemoStep noteDemoStep = (NoteDemoStep) objConsume;
            if ((noteDemoStep != null ? noteDemoStep.getScene() : null) == NoteDemoScene.LAYOUT) {
                composer.startReplaceGroup(-1889792970);
                ComposerKt.sourceInformation(composer, "");
                long jM5181constructorimpl = Size.m5181constructorimpl((((long) Float.floatToRawIntBits(density2.mo1034toPx0680j_4(BoxWithConstraints.mo1342getMaxHeightD9Ej5fM()))) & BodyPartID.bodyIdMax) | (((long) Float.floatToRawIntBits(density2.mo1034toPx0680j_4(BoxWithConstraints.mo1343getMaxWidthD9Ej5fM()))) << 32));
                for (Pair pair : CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.m451to("排版选区", false), TuplesKt.m451to("首行内容", true)})) {
                    String str2 = (String) pair.component1();
                    Density density3 = density2;
                    density2 = density3;
                    final Rect rectInflate = TextPreviewSelection$demoRegion(editorDraft, list, pathDocument, density3, list2, jM5181constructorimpl, ((Boolean) pair.component2()).booleanValue()).inflate(Float.valueOf(density2.mo1034toPx0680j_4(C1364Dp.m8149constructorimpl(2.0f))).floatValue());
                    if (rectInflate.isEmpty()) {
                        composer.startReplaceGroup(-74725588);
                    } else {
                        composer.startReplaceGroup(967720698);
                        ComposerKt.sourceInformation(composer, "156@9382L115,159@9603L18,156@9362L260");
                        Modifier.Companion companion = Modifier.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer, 967721193, "CC(remember):NoteEditor.kt#9igjgp");
                        boolean zChanged = composer.changed(rectInflate);
                        Object objRememberedValue5 = composer.rememberedValue();
                        if (zChanged || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue5 = new Function1() { // from class: com.example.xie.workbench.writing.NoteEditorKt$$ExternalSyntheticLambda20
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return NoteEditorKt.TextPreviewSelection$lambda$80$lambda$79$lambda$76$lambda$75(rectInflate, (Density) obj2);
                                }
                            };
                            composer.updateRememberedValue(objRememberedValue5);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer);
                        BoxKt.Box(NoteDemoControlsKt.noteDemoTarget(SizeKt.m1495sizeVpY3zN4(OffsetKt.offset(companion, (Function1) objRememberedValue5), C1364Dp.m8147boximpl(density2.mo1030toDpu2uoSUM(rectInflate.getRight() - rectInflate.getLeft())).m8163unboximpl(), density2.mo1030toDpu2uoSUM(rectInflate.getBottom() - rectInflate.getTop())), str2, composer, 0), composer, 0);
                    }
                    composer.endReplaceGroup();
                }
            } else {
                composer.startReplaceGroup(-1898776584);
            }
            composer.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit TextPreviewSelection$lambda$80$lambda$65$lambda$64(final WorkbenchState workbenchState, final CreationMode creationMode, final EditorDraft editorDraft, final List list, SemanticsPropertyReceiver semantics) {
        String str;
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        List<IntRange> listTextSelection = workbenchState.textSelection(creationMode);
        SemanticsPropertiesKt.setContentDescription(semantics, UiRuntime.INSTANCE.text(creationMode.getLabel() + "书写选区"));
        UiRuntime uiRuntime = UiRuntime.INSTANCE;
        if (listTextSelection.isEmpty()) {
            str = "长按拖选内容";
        } else {
            Iterator<T> it = listTextSelection.iterator();
            int iCount = 0;
            while (it.hasNext()) {
                iCount += CollectionsKt.count((IntRange) it.next());
            }
            str = "已选 " + iCount + " 字";
        }
        SemanticsPropertiesKt.setStateDescription(semantics, uiRuntime.text(str));
        SemanticsPropertiesKt.setCustomActions(semantics, CollectionsKt.listOf((Object[]) new CustomAccessibilityAction[]{new CustomAccessibilityAction(UiRuntime.INSTANCE.text("全选"), new Function0() { // from class: com.example.xie.workbench.writing.NoteEditorKt$$ExternalSyntheticLambda17
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(NoteEditorKt.TextPreviewSelection$lambda$80$lambda$65$lambda$64$lambda$62(creationMode, editorDraft, list, workbenchState));
            }
        }), new CustomAccessibilityAction(UiRuntime.INSTANCE.text("取消选择"), new Function0() { // from class: com.example.xie.workbench.writing.NoteEditorKt$$ExternalSyntheticLambda18
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(NoteEditorKt.TextPreviewSelection$lambda$80$lambda$65$lambda$64$lambda$63(workbenchState, creationMode));
            }
        })}));
        return Unit.INSTANCE;
    }

    static final boolean TextPreviewSelection$lambda$80$lambda$65$lambda$64$lambda$62(CreationMode creationMode, EditorDraft editorDraft, List list, WorkbenchState workbenchState) {
        ArrayList arrayListNoteGlyphRanges;
        if (creationMode != CreationMode.NOTE) {
            List list2 = list;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add((GlyphPlacement) ((Pair) it.next()).getFirst());
            }
            arrayListNoteGlyphRanges = noteGlyphRanges(arrayList, editorDraft.getText().length());
        } else {
            List listListOf = CollectionsKt.listOf(StringsKt.getIndices(editorDraft.getText()));
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : listListOf) {
                if (!((IntRange) obj).isEmpty()) {
                    arrayList2.add(obj);
                }
            }
            arrayListNoteGlyphRanges = arrayList2;
        }
        workbenchState.selectText(creationMode, arrayListNoteGlyphRanges);
        return true;
    }

    static final boolean TextPreviewSelection$lambda$80$lambda$65$lambda$64$lambda$63(WorkbenchState workbenchState, CreationMode creationMode) {
        workbenchState.selectText(creationMode, CollectionsKt.emptyList());
        return true;
    }

    static final Unit TextPreviewSelection$lambda$80$lambda$72$lambda$71(PathDocument pathDocument, Density density, WorkbenchState workbenchState, CreationMode creationMode, List list, MutableState mutableState, MutableState mutableState2, DrawScope drawScope) {
        DrawScope Canvas = drawScope;
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        char c = ' ';
        PreviewPaperLayout previewPaperLayout = PreviewRulersKt.previewPaperLayout(Float.intBitsToFloat((int) (Canvas.mo5940getSizeNHjbRc() >> 32)), Float.intBitsToFloat((int) (Canvas.mo5940getSizeNHjbRc() & BodyPartID.bodyIdMax)), pathDocument.getPaperWidthMm(), pathDocument.getPaperHeightMm(), density.getDensity(), density.getFontScale(), true, true);
        List<IntRange> listTextSelection = workbenchState.textSelection(creationMode);
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            GlyphPlacement glyphPlacement = (GlyphPlacement) ((Pair) obj).component1();
            List<IntRange> list2 = listTextSelection;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                for (IntRange intRange : list2) {
                    int first = intRange.getFirst();
                    int last = intRange.getLast();
                    int sourceOffset = glyphPlacement.getSourceOffset();
                    if (first <= sourceOffset && sourceOffset <= last) {
                        arrayList.add(obj);
                        break;
                    }
                }
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Rect rectInflate = TextPreviewSelection$lambda$80$lambda$72$lambda$71$screen(previewPaperLayout, pathDocument, (Rect) ((Pair) it.next()).component2()).inflate(Canvas.mo1034toPx0680j_4(C1364Dp.m8149constructorimpl(2.0f)));
            DrawScope.m5934drawRectnJ9OG0$default(Canvas, Color.m5365copywmQWz5c$default(CloudColors.INSTANCE.m8550getBlue0d7_KjU(), 0.18f, 0.0f, 0.0f, 0.0f, 14, null), rectInflate.m5156getTopLeftF1C5BW0(), rectInflate.m5154getSizeNHjbRc(), 0.0f, null, null, 0, 120, null);
            DrawScope.m5934drawRectnJ9OG0$default(Canvas, Color.m5365copywmQWz5c$default(CloudColors.INSTANCE.m8550getBlue0d7_KjU(), 0.65f, 0.0f, 0.0f, 0.0f, 14, null), rectInflate.m5156getTopLeftF1C5BW0(), rectInflate.m5154getSizeNHjbRc(), 0.0f, new Stroke(Canvas.mo1034toPx0680j_4(C1364Dp.m8149constructorimpl(1.0f)), 0.0f, 0, 0, null, 30, null), null, 0, 104, null);
            Canvas = drawScope;
            previewPaperLayout = previewPaperLayout;
            c = c;
        }
        char c2 = c;
        PreviewPaperLayout previewPaperLayout2 = previewPaperLayout;
        Offset offsetTextPreviewSelection$lambda$46 = TextPreviewSelection$lambda$46(mutableState);
        Offset offsetTextPreviewSelection$lambda$49 = TextPreviewSelection$lambda$49(mutableState2);
        if (offsetTextPreviewSelection$lambda$46 != null && offsetTextPreviewSelection$lambda$49 != null) {
            Rect rectTextPreviewSelection$lambda$80$lambda$72$lambda$71$screen = TextPreviewSelection$lambda$80$lambda$72$lambda$71$screen(previewPaperLayout2, pathDocument, new Rect(Math.min(Float.intBitsToFloat((int) (offsetTextPreviewSelection$lambda$46.m5131unboximpl() >> c2)), Float.intBitsToFloat((int) (offsetTextPreviewSelection$lambda$49.m5131unboximpl() >> c2))), Math.min(Float.intBitsToFloat((int) (offsetTextPreviewSelection$lambda$46.m5131unboximpl() & BodyPartID.bodyIdMax)), Float.intBitsToFloat((int) (offsetTextPreviewSelection$lambda$49.m5131unboximpl() & BodyPartID.bodyIdMax))), Math.max(Float.intBitsToFloat((int) (offsetTextPreviewSelection$lambda$46.m5131unboximpl() >> c2)), Float.intBitsToFloat((int) (offsetTextPreviewSelection$lambda$49.m5131unboximpl() >> c2))), Math.max(Float.intBitsToFloat((int) (offsetTextPreviewSelection$lambda$46.m5131unboximpl() & BodyPartID.bodyIdMax)), Float.intBitsToFloat((int) (offsetTextPreviewSelection$lambda$49.m5131unboximpl() & BodyPartID.bodyIdMax)))));
            DrawScope.m5934drawRectnJ9OG0$default(drawScope, Color.m5365copywmQWz5c$default(CloudColors.INSTANCE.m8550getBlue0d7_KjU(), 0.06f, 0.0f, 0.0f, 0.0f, 14, null), rectTextPreviewSelection$lambda$80$lambda$72$lambda$71$screen.m5156getTopLeftF1C5BW0(), rectTextPreviewSelection$lambda$80$lambda$72$lambda$71$screen.m5154getSizeNHjbRc(), 0.0f, null, null, 0, 120, null);
            DrawScope.m5934drawRectnJ9OG0$default(drawScope, CloudColors.INSTANCE.m8550getBlue0d7_KjU(), rectTextPreviewSelection$lambda$80$lambda$72$lambda$71$screen.m5156getTopLeftF1C5BW0(), rectTextPreviewSelection$lambda$80$lambda$72$lambda$71$screen.m5154getSizeNHjbRc(), 0.0f, new Stroke(drawScope.mo1034toPx0680j_4(C1364Dp.m8149constructorimpl(1.0f)), 0.0f, 0, 0, null, 30, null), null, 0, 104, null);
        }
        return Unit.INSTANCE;
    }

    private static final Rect TextPreviewSelection$lambda$80$lambda$72$lambda$71$screen(PreviewPaperLayout previewPaperLayout, PathDocument pathDocument, Rect rect) {
        return new Rect(previewPaperLayout.getLeft() + ((rect.getLeft() - pathDocument.getViewportLeftMm()) * previewPaperLayout.getScale()), previewPaperLayout.getTop() + ((rect.getTop() - pathDocument.getViewportTopMm()) * previewPaperLayout.getScale()), previewPaperLayout.getLeft() + ((rect.getRight() - pathDocument.getViewportLeftMm()) * previewPaperLayout.getScale()), previewPaperLayout.getTop() + ((rect.getBottom() - pathDocument.getViewportTopMm()) * previewPaperLayout.getScale()));
    }

    static final IntOffset TextPreviewSelection$lambda$80$lambda$79$lambda$76$lambda$75(Rect rect, Density offset) {
        Intrinsics.checkNotNullParameter(offset, "$this$offset");
        int left = (int) rect.getLeft();
        return IntOffset.m8268boximpl(IntOffset.m8271constructorimpl((((long) ((int) rect.getTop())) & BodyPartID.bodyIdMax) | (((long) left) << 32)));
    }

    public static final List<IntRange> noteGlyphRanges(List<GlyphPlacement> glyphs, int i) {
        Intrinsics.checkNotNullParameter(glyphs, "glyphs");
        ArrayList arrayList = new ArrayList();
        for (GlyphPlacement glyphPlacement : glyphs) {
            CollectionsKt.addAll(arrayList, CollectionsKt.toList(RangesKt.until(glyphPlacement.getSourceOffset(), RangesKt.coerceAtMost(glyphPlacement.getSourceOffset() + glyphPlacement.getText().length(), i))));
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            int iIntValue = ((Number) obj).intValue();
            if (iIntValue >= 0 && iIntValue < i) {
                arrayList2.add(obj);
            }
        }
        List listSorted = CollectionsKt.sorted(CollectionsKt.distinct(arrayList2));
        ArrayList arrayList3 = new ArrayList();
        Iterator it = listSorted.iterator();
        while (it.hasNext()) {
            int iIntValue2 = ((Number) it.next()).intValue();
            IntRange intRange = (IntRange) CollectionsKt.lastOrNull((List) arrayList3);
            if (intRange == null || intRange.getLast() + 1 != iIntValue2) {
                arrayList3.add(new IntRange(iIntValue2, iIntValue2));
            } else {
                arrayList3.set(CollectionsKt.getLastIndex(arrayList3), new IntRange(intRange.getFirst(), iIntValue2));
            }
        }
        return arrayList3;
    }
}
