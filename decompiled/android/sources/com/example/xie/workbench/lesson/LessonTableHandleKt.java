package com.example.xie.workbench.lesson;

import androidx.compose.foundation.layout.BoxWithConstraintsKt;
import androidx.compose.foundation.layout.BoxWithConstraintsScope;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.p000ui.Modifier;
import androidx.compose.p000ui.geometry.Offset;
import androidx.compose.p000ui.platform.CompositionLocalsKt;
import androidx.compose.p000ui.platform.TestTagKt;
import androidx.compose.p000ui.unit.C1364Dp;
import androidx.compose.p000ui.unit.Constraints;
import androidx.compose.p000ui.unit.Density;
import androidx.compose.p000ui.unit.IntOffset;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.example.xie.C1825R;
import com.example.xie.workbench.CreationMode;
import com.example.xie.workbench.EditorDraft;
import com.example.xie.workbench.NoteDemoControlsKt;
import com.example.xie.workbench.PreviewPaperLayout;
import com.example.xie.workbench.PreviewRulersKt;
import com.example.xie.workbench.PreviewViewportState;
import com.example.xie.workbench.WorkbenchState;
import com.example.xie.workbench.machine.MachineConnectionState;
import com.example.xie.workbench.machine.MotionController;
import com.example.xie.workbench.writing.InkBounds;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import org.bouncycastle.asn1.cmc.BodyPartID;
import org.bouncycastle.pqc.crypto.crystals.kyber.KyberEngine;

/* JADX INFO: compiled from: LessonTableHandle.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u00002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0000\u001a\u0016\u0010\u0005\u001a\u00020\u0006*\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\bH\u0000\u001a\u001b\u0010\t\u001a\u00020\n*\u00020\u000b2\u0006\u0010\f\u001a\u00020\nH\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a+\u0010\u000f\u001a\u00020\u0006*\u00020\u00022\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\nH\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a-\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0017H\u0001¢\u0006\u0002\u0010\u0018¨\u0006\u0019"}, m444d2 = {"isWholeTableSelected", "", "Lcom/example/xie/workbench/WorkbenchState;", "draft", "Lcom/example/xie/workbench/EditorDraft;", "selectWholeLessonTable", "", "mode", "Lcom/example/xie/workbench/CreationMode;", "tableDelta", "Landroidx/compose/ui/geometry/Offset;", "Lcom/example/xie/workbench/lesson/LessonPage;", "requested", "tableDelta-Uv8p0NA", "(Lcom/example/xie/workbench/lesson/LessonPage;J)J", "commitLessonTableDrag", "original", "delta", "commitLessonTableDrag-moWRBKg", "(Lcom/example/xie/workbench/WorkbenchState;Lcom/example/xie/workbench/CreationMode;Lcom/example/xie/workbench/lesson/LessonPage;J)V", "LessonTableHandle", "state", "preview", "Landroidx/compose/runtime/MutableState;", "(Lcom/example/xie/workbench/WorkbenchState;Lcom/example/xie/workbench/EditorDraft;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/Composer;I)V", "app"}, m445k = 2, m446mv = {2, 2, 0}, m448xi = 48)
public final class LessonTableHandleKt {
    static final Unit LessonTableHandle$lambda$17(WorkbenchState workbenchState, EditorDraft editorDraft, MutableState mutableState, int i, Composer composer, int i2) {
        LessonTableHandle(workbenchState, editorDraft, mutableState, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit LessonTableHandle$lambda$6(WorkbenchState workbenchState, EditorDraft editorDraft, MutableState mutableState, int i, Composer composer, int i2) {
        LessonTableHandle(workbenchState, editorDraft, mutableState, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit LessonTableHandle$lambda$7(WorkbenchState workbenchState, EditorDraft editorDraft, MutableState mutableState, int i, Composer composer, int i2) {
        LessonTableHandle(workbenchState, editorDraft, mutableState, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final boolean isWholeTableSelected(WorkbenchState workbenchState, EditorDraft draft) {
        LessonCellSelection lessonCellSelection;
        Intrinsics.checkNotNullParameter(workbenchState, "<this>");
        Intrinsics.checkNotNullParameter(draft, "draft");
        return draft.getMode().isPageEditor() && (lessonCellSelection = workbenchState.getLessonCellSelection()) != null && lessonCellSelection.getWholeTable() && lessonCellSelection.getMode() == draft.getMode() && Intrinsics.areEqual(lessonCellSelection.getPageId(), draft.getLesson().page(draft.getPage()).getId());
    }

    public static /* synthetic */ void selectWholeLessonTable$default(WorkbenchState workbenchState, CreationMode creationMode, int i, Object obj) {
        if ((i & 1) != 0) {
            creationMode = workbenchState.currentMode();
        }
        selectWholeLessonTable(workbenchState, creationMode);
    }

    public static final void selectWholeLessonTable(WorkbenchState workbenchState, CreationMode mode) {
        Intrinsics.checkNotNullParameter(workbenchState, "<this>");
        Intrinsics.checkNotNullParameter(mode, "mode");
        if (workbenchState.currentMode() == mode && mode.isPageEditor()) {
            EditorDraft editorDraft = (EditorDraft) MapsKt.getValue(workbenchState.getDrafts(), mode);
            LessonPage lessonPagePage = editorDraft.getLesson().page(editorDraft.getPage());
            List<LessonElement> elements = lessonPagePage.getElements();
            ArrayList arrayList = new ArrayList();
            for (Object obj : elements) {
                if (((LessonElement) obj).isCell()) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = arrayList;
            if (arrayList2.isEmpty()) {
                return;
            }
            workbenchState.getDrafts().put(mode, LessonDocumentKt.lessonTarget$default(editorDraft, null, 0, null, 3, null));
            workbenchState.selectText(mode, CollectionsKt.emptyList());
            String id = lessonPagePage.getId();
            ArrayList arrayList3 = arrayList2;
            ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
            Iterator it = arrayList3.iterator();
            while (it.hasNext()) {
                arrayList4.add(((LessonElement) it.next()).getId());
            }
            workbenchState.setLessonCellSelection(new LessonCellSelection(mode, id, CollectionsKt.toSet(arrayList4), true));
        }
    }

    /* JADX INFO: renamed from: commitLessonTableDrag-moWRBKg, reason: not valid java name */
    public static final void m8671commitLessonTableDragmoWRBKg(WorkbenchState commitLessonTableDrag, CreationMode mode, LessonPage original, long j) {
        Intrinsics.checkNotNullParameter(commitLessonTableDrag, "$this$commitLessonTableDrag");
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(original, "original");
        if (commitLessonTableDrag.currentMode() == mode && mode.isPageEditor()) {
            EditorDraft editorDraft = (EditorDraft) MapsKt.getValue(commitLessonTableDrag.getDrafts(), mode);
            if (Intrinsics.areEqual(editorDraft.getLesson().page(editorDraft.getPage()), original)) {
                final long jM8672tableDeltaUv8p0NA = m8672tableDeltaUv8p0NA(original, j);
                if (Offset.m5118equalsimpl0(jM8672tableDeltaUv8p0NA, Offset.INSTANCE.m5137getZeroF1C5BW0())) {
                    return;
                }
                commitLessonTableDrag.updateDraft(mode, new Function1() { // from class: com.example.xie.workbench.lesson.LessonTableHandleKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return LessonTableHandleKt.commitLessonTableDrag_moWRBKg$lambda$5(jM8672tableDeltaUv8p0NA, (EditorDraft) obj);
                    }
                });
            }
        }
    }

    static final EditorDraft commitLessonTableDrag_moWRBKg$lambda$5(final long j, EditorDraft it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return LessonDocumentKt.lessonTarget$default(it, it.getLesson().replacePage(it.getPage(), new Function1() { // from class: com.example.xie.workbench.lesson.LessonTableHandleKt$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LessonTableHandleKt.commitLessonTableDrag_moWRBKg$lambda$5$lambda$4(j, (LessonPage) obj);
            }
        }), 0, null, 2, null);
    }

    static final LessonPage commitLessonTableDrag_moWRBKg$lambda$5$lambda$4(long j, LessonPage page) {
        Intrinsics.checkNotNullParameter(page, "page");
        List<LessonElement> elements = page.getElements();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(elements, 10));
        for (LessonElement lessonElementCopy$default : elements) {
            if (lessonElementCopy$default.isCell()) {
                lessonElementCopy$default = LessonElement.copy$default(lessonElementCopy$default, null, lessonElementCopy$default.getX() + Float.intBitsToFloat((int) (j >> 32)), lessonElementCopy$default.getY() + Float.intBitsToFloat((int) (j & BodyPartID.bodyIdMax)), 0.0f, 0.0f, 0, 0, 0, 0, 0, 0.0f, false, null, null, null, null, null, 0, 262137, null);
            }
            arrayList.add(lessonElementCopy$default);
        }
        return LessonPage.copy$default(page, null, null, 0.0f, 0.0f, null, 0.0f, arrayList, false, null, 0, 959, null);
    }

    public static final void LessonTableHandle(final WorkbenchState state, final EditorDraft draft, final MutableState<Offset> preview, Composer composer, final int i) {
        int i2;
        Composer composer2;
        MachineConnectionState machine;
        LessonCellSelection lessonCellSelection;
        MotionController motion;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(draft, "draft");
        Intrinsics.checkNotNullParameter(preview, "preview");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1376062699);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(LessonTableHandle)N(state,draft,preview)50@2543L7,51@2598L1681,51@2555L1724:LessonTableHandle.kt#l1jo0e");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(state) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(draft) ? 32 : 16;
        }
        if ((i & KyberEngine.KyberPolyBytes) == 0) {
            i2 |= composerStartRestartGroup.changed(preview) ? 256 : 128;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1376062699, i2, -1, "com.example.xie.workbench.lesson.LessonTableHandle (LessonTableHandle.kt:45)");
            }
            final LessonPage lessonPagePage = draft.getLesson().page(draft.getPage());
            final InkBounds inkBoundsTableBounds = LessonDocumentKt.tableBounds(lessonPagePage);
            if (inkBoundsTableBounds != null) {
                LessonElement lessonElementActive = draft.getLesson().active(draft.getPage());
                if ((lessonElementActive != null && !lessonElementActive.isCell()) || state.getSheet() != null || (((machine = state.getMachine()) != null && (motion = machine.getMotion()) != null && motion.getBusy()) || ((lessonCellSelection = state.getLessonCellSelection()) != null && !lessonCellSelection.getWholeTable()))) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.lesson.LessonTableHandleKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return LessonTableHandleKt.LessonTableHandle$lambda$7(state, draft, preview, i, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                final PreviewViewportState previewViewportState = (PreviewViewportState) MapsKt.getValue(state.getPreviewViewports$app(), draft.getMode());
                ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume = composerStartRestartGroup.consume(localDensity);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                final Density density = (Density) objConsume;
                Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-462900117, true, new Function3() { // from class: com.example.xie.workbench.lesson.LessonTableHandleKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return LessonTableHandleKt.LessonTableHandle$lambda$16(lessonPagePage, density, preview, inkBoundsTableBounds, previewViewportState, draft, state, (BoxWithConstraintsScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerStartRestartGroup, 54);
                composer2 = composerStartRestartGroup;
                BoxWithConstraintsKt.BoxWithConstraints(modifierFillMaxSize$default, null, false, composableLambdaRememberComposableLambda, composer2, 3078, 6);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup2 != null) {
                    scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.example.xie.workbench.lesson.LessonTableHandleKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return LessonTableHandleKt.LessonTableHandle$lambda$6(state, draft, preview, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup3 = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup3 != null) {
            scopeUpdateScopeEndRestartGroup3.updateScope(new Function2() { // from class: com.example.xie.workbench.lesson.LessonTableHandleKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return LessonTableHandleKt.LessonTableHandle$lambda$17(state, draft, preview, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit LessonTableHandle$lambda$16(final LessonPage lessonPage, Density density, final MutableState mutableState, InkBounds inkBounds, final PreviewViewportState previewViewportState, final EditorDraft editorDraft, final WorkbenchState workbenchState, BoxWithConstraintsScope BoxWithConstraints, Composer composer, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
        ComposerKt.sourceInformation(composer, "C58@3181L175,60@3435L27,61@3563L42,61@3607L666,58@3148L1125:LessonTableHandle.kt#l1jo0e");
        if ((i & 6) == 0) {
            i2 = i | (composer.changed(BoxWithConstraints) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (composer.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-462900117, i2, -1, "com.example.xie.workbench.lesson.LessonTableHandle.<anonymous> (LessonTableHandle.kt:52)");
            }
            final float fM8102getMaxWidthimpl = Constraints.m8102getMaxWidthimpl(BoxWithConstraints.mo1341getConstraintsmsEJaDk());
            final float fM8101getMaxHeightimpl = Constraints.m8101getMaxHeightimpl(BoxWithConstraints.mo1341getConstraintsmsEJaDk());
            final PreviewPaperLayout previewPaperLayout = PreviewRulersKt.previewPaperLayout(fM8102getMaxWidthimpl, fM8101getMaxHeightimpl, lessonPage.getWidth(), lessonPage.getHeight(), density.getDensity(), density.getFontScale(), true, true);
            Offset offset = (Offset) mutableState.getValue();
            long jM5131unboximpl = offset != null ? offset.m5131unboximpl() : Offset.INSTANCE.m5137getZeroF1C5BW0();
            long jM5113constructorimpl = Offset.m5113constructorimpl((((long) Float.floatToRawIntBits(previewPaperLayout.getLeft() + ((inkBounds.getLeft() + Float.intBitsToFloat((int) (jM5131unboximpl >> 32))) * previewPaperLayout.getScale()))) << 32) | (((long) Float.floatToRawIntBits(previewPaperLayout.getTop() + ((inkBounds.getTop() + Float.intBitsToFloat((int) (jM5131unboximpl & BodyPartID.bodyIdMax))) * previewPaperLayout.getScale()))) & BodyPartID.bodyIdMax));
            long jM5113constructorimpl2 = Offset.m5113constructorimpl((((long) Float.floatToRawIntBits(fM8102getMaxWidthimpl / 2.0f)) << 32) | (((long) Float.floatToRawIntBits(fM8101getMaxHeightimpl / 2.0f)) & BodyPartID.bodyIdMax));
            final float fMo1034toPx0680j_4 = density.mo1034toPx0680j_4(C1364Dp.m8149constructorimpl(48.0f));
            final long jM5125minusMKHz9U = Offset.m5125minusMKHz9U(Offset.m5126plusMKHz9U(Offset.m5126plusMKHz9U(jM5113constructorimpl2, Offset.m5128timestuRUvjQ(Offset.m5125minusMKHz9U(jM5113constructorimpl, jM5113constructorimpl2), previewViewportState.getZoom())), previewViewportState.m8621getPanF1C5BW0()), Offset.m5113constructorimpl((((long) Float.floatToRawIntBits(density.mo1034toPx0680j_4(C1364Dp.m8149constructorimpl(20.0f)))) << 32) | (((long) Float.floatToRawIntBits(density.mo1034toPx0680j_4(C1364Dp.m8149constructorimpl(20.0f)))) & BodyPartID.bodyIdMax)));
            Modifier.Companion companion = Modifier.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 1829605178, "CC(remember):LessonTableHandle.kt#9igjgp");
            boolean zChanged = composer.changed(jM5125minusMKHz9U) | composer.changed(fMo1034toPx0680j_4) | composer.changed(fM8102getMaxWidthimpl) | composer.changed(fM8101getMaxHeightimpl);
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                Object obj = new Function1() { // from class: com.example.xie.workbench.lesson.LessonTableHandleKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return LessonTableHandleKt.LessonTableHandle$lambda$16$lambda$11$lambda$10(jM5125minusMKHz9U, fMo1034toPx0680j_4, fM8102getMaxWidthimpl, fM8101getMaxHeightimpl, (Density) obj2);
                    }
                };
                composer.updateRememberedValue(obj);
                objRememberedValue = obj;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            Modifier modifierM1493size3ABfNKs = SizeKt.m1493size3ABfNKs(OffsetKt.offset(companion, (Function1) objRememberedValue), C1364Dp.m8149constructorimpl(48.0f));
            String lowerCase = editorDraft.getMode().name().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            Modifier modifierNoteDemoTarget = NoteDemoControlsKt.noteDemoTarget(TestTagKt.testTag(modifierM1493size3ABfNKs, lowerCase + "_table_move"), "选中并拖动整个表格", composer, 48);
            int i3 = C1825R.drawable.textbox_move;
            boolean zIsWholeTableSelected = isWholeTableSelected(workbenchState, editorDraft);
            ComposerKt.sourceInformationMarkerStart(composer, 1829617269, "CC(remember):LessonTableHandle.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(workbenchState) | composer.changedInstance(editorDraft);
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.example.xie.workbench.lesson.LessonTableHandleKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LessonTableHandleKt.LessonTableHandle$lambda$16$lambda$13$lambda$12(workbenchState, editorDraft);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            Function0 function0 = (Function0) objRememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 1829619301, "CC(remember):LessonTableHandle.kt#9igjgp");
            boolean zChangedInstance2 = composer.changedInstance(workbenchState) | composer.changedInstance(editorDraft) | composer.changedInstance(lessonPage) | composer.changed(previewPaperLayout) | composer.changed(previewViewportState) | composer.changed(mutableState);
            Object objRememberedValue3 = composer.rememberedValue();
            if (zChangedInstance2 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                Object obj2 = new Function0() { // from class: com.example.xie.workbench.lesson.LessonTableHandleKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LessonTableHandleKt.LessonTableHandle$lambda$16$lambda$15$lambda$14(workbenchState, editorDraft, lessonPage, previewPaperLayout, previewViewportState, mutableState);
                    }
                };
                composer.updateRememberedValue(obj2);
                objRememberedValue3 = obj2;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            LessonTextBoxHandlesKt.LessonDragHandle(modifierNoteDemoTarget, "选中并拖动整个表格", i3, zIsWholeTableSelected, function0, null, (Function0) objRememberedValue3, composer, 48, 32);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit LessonTableHandle$lambda$16$lambda$13$lambda$12(WorkbenchState workbenchState, EditorDraft editorDraft) {
        selectWholeLessonTable(workbenchState, editorDraft.getMode());
        return Unit.INSTANCE;
    }

    static final LessonHandleDrag LessonTableHandle$lambda$16$lambda$15$lambda$14(final WorkbenchState workbenchState, final EditorDraft editorDraft, final LessonPage lessonPage, PreviewPaperLayout previewPaperLayout, PreviewViewportState previewViewportState, final MutableState mutableState) {
        selectWholeLessonTable(workbenchState, editorDraft.getMode());
        final float scale = previewPaperLayout.getScale() * previewViewportState.getZoom();
        final Ref.LongRef longRef = new Ref.LongRef();
        longRef.element = Offset.INSTANCE.m5137getZeroF1C5BW0();
        final Ref.LongRef longRef2 = new Ref.LongRef();
        longRef2.element = Offset.INSTANCE.m5137getZeroF1C5BW0();
        return new LessonHandleDrag() { // from class: com.example.xie.workbench.lesson.LessonTableHandleKt$LessonTableHandle$2$3$1$1
            @Override // com.example.xie.workbench.lesson.LessonHandleDrag
            /* JADX INFO: renamed from: preview-k-4lQ0M */
            public void mo8669previewk4lQ0M(long delta) {
                longRef2.element = Offset.m5116divtuRUvjQ(delta, scale);
                longRef.element = LessonTableHandleKt.m8672tableDeltaUv8p0NA(lessonPage, longRef2.element);
                mutableState.setValue(Offset.m5110boximpl(longRef.element));
            }

            @Override // com.example.xie.workbench.lesson.LessonHandleDrag
            public void finish() {
                LessonTableHandleKt.m8671commitLessonTableDragmoWRBKg(workbenchState, editorDraft.getMode(), lessonPage, longRef.element);
                if (!Offset.m5118equalsimpl0(longRef.element, Offset.INSTANCE.m5137getZeroF1C5BW0()) || Offset.m5119getDistanceimpl(longRef2.element) <= 0.0f) {
                    return;
                }
                workbenchState.setSnackbar("表格已到纸张边界，请先留出移动空间");
            }

            @Override // com.example.xie.workbench.lesson.LessonHandleDrag
            public void cancel() {
                mutableState.setValue(null);
            }
        };
    }

    /* JADX INFO: renamed from: tableDelta-Uv8p0NA, reason: not valid java name */
    public static final long m8672tableDeltaUv8p0NA(LessonPage tableDelta, long j) {
        Intrinsics.checkNotNullParameter(tableDelta, "$this$tableDelta");
        int i = (int) (j >> 32);
        if (Math.abs(Float.intBitsToFloat(i)) <= Float.MAX_VALUE) {
            int i2 = (int) (j & BodyPartID.bodyIdMax);
            if (Math.abs(Float.intBitsToFloat(i2)) <= Float.MAX_VALUE) {
                InkBounds inkBoundsTableBounds = LessonDocumentKt.tableBounds(tableDelta);
                if (inkBoundsTableBounds == null) {
                    return Offset.INSTANCE.m5137getZeroF1C5BW0();
                }
                float left = inkBoundsTableBounds.getLeft();
                float top = inkBoundsTableBounds.getTop();
                float right = inkBoundsTableBounds.getRight();
                float bottom = inkBoundsTableBounds.getBottom();
                float f = -left;
                float fCoerceIn = RangesKt.coerceIn(Float.intBitsToFloat(i), f, RangesKt.coerceAtLeast(tableDelta.getWidth() - right, f));
                float f2 = -top;
                float fCoerceIn2 = RangesKt.coerceIn(Float.intBitsToFloat(i2), f2, RangesKt.coerceAtLeast(tableDelta.getHeight() - bottom, f2));
                return Offset.m5113constructorimpl((((long) Float.floatToRawIntBits(fCoerceIn)) << 32) | (((long) Float.floatToRawIntBits(fCoerceIn2)) & BodyPartID.bodyIdMax));
            }
        }
        return Offset.INSTANCE.m5137getZeroF1C5BW0();
    }

    static final IntOffset LessonTableHandle$lambda$16$lambda$11$lambda$10(long j, float f, float f2, float f3, Density offset) {
        Intrinsics.checkNotNullParameter(offset, "$this$offset");
        float f4 = f / 2.0f;
        return IntOffset.m8268boximpl(IntOffset.m8271constructorimpl((((long) MathKt.roundToInt(RangesKt.coerceIn(Float.intBitsToFloat((int) (j >> 32)) - f4, 0.0f, RangesKt.coerceAtLeast(f2 - f, 0.0f)))) << 32) | (((long) MathKt.roundToInt(RangesKt.coerceIn(Float.intBitsToFloat((int) (j & BodyPartID.bodyIdMax)) - f4, 0.0f, RangesKt.coerceAtLeast(f3 - f, 0.0f)))) & BodyPartID.bodyIdMax)));
    }
}
