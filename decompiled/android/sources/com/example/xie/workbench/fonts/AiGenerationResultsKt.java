package com.example.xie.workbench.fonts;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsetsPadding_androidKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.LazyListStateKt;
import androidx.compose.foundation.selection.ToggleableKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.AndroidAlertDialog_androidKt;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.DividerKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.SwitchKt;
import androidx.compose.p000ui.Alignment;
import androidx.compose.p000ui.ComposedModifierKt;
import androidx.compose.p000ui.Modifier;
import androidx.compose.p000ui.layout.MeasurePolicy;
import androidx.compose.p000ui.node.ComposeUiNode;
import androidx.compose.p000ui.platform.CompositionLocalsKt;
import androidx.compose.p000ui.platform.TestTagKt;
import androidx.compose.p000ui.platform.WindowInfo;
import androidx.compose.p000ui.semantics.Role;
import androidx.compose.p000ui.text.style.TextOverflow;
import androidx.compose.p000ui.unit.C1364Dp;
import androidx.compose.p000ui.unit.Density;
import androidx.compose.p000ui.window.AndroidDialog_androidKt;
import androidx.compose.p000ui.window.DialogProperties;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.example.xie.p003ui.theme.CloudColors;
import com.example.xie.workbench.ComponentsKt;
import com.example.xie.workbench.EditorSheetsKt;
import com.example.xie.workbench.FontGlyphPreviewKt;
import com.example.xie.workbench.FontManager;
import com.example.xie.workbench.SaveFeedbackKt;
import com.example.xie.workbench.SaveFeedbackState;
import com.example.xie.workbench.localization.LocalizedUiKt;
import com.example.xie.workbench.writing.GfontData;
import com.tom_roush.pdfbox.contentstream.operator.OperatorName;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KFunction;
import org.bouncycastle.asn1.cmc.BodyPartID;
import org.bouncycastle.pqc.crypto.crystals.kyber.KyberEngine;
import org.opencv.videoio.Videoio;

/* JADX INFO: compiled from: AiGenerationResults.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\u001a\u001d\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0001¢\u0006\u0002\u0010\u0006¨\u0006\u0007²\u0006\f\u0010\b\u001a\u0004\u0018\u00010\tX\u008a\u008e\u0002"}, m444d2 = {"AiGenerationResults", "", OperatorName.SET_LINE_WIDTH, "Lcom/example/xie/workbench/fonts/FontWorkspace;", "editable", "", "(Lcom/example/xie/workbench/fonts/FontWorkspace;ZLandroidx/compose/runtime/Composer;I)V", "app", "deleting", ""}, m445k = 2, m446mv = {2, 2, 0}, m448xi = 48)
public final class AiGenerationResultsKt {
    static final Unit AiGenerationResults$lambda$0(FontWorkspace fontWorkspace, boolean z, int i, Composer composer, int i2) {
        AiGenerationResults(fontWorkspace, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit AiGenerationResults$lambda$1(FontWorkspace fontWorkspace, boolean z, int i, Composer composer, int i2) {
        AiGenerationResults(fontWorkspace, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit AiGenerationResults$lambda$60(FontWorkspace fontWorkspace, boolean z, int i, Composer composer, int i2) {
        AiGenerationResults(fontWorkspace, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void AiGenerationResults(final FontWorkspace w, final boolean z, Composer composer, final int i) {
        int i2;
        final FontWorkspace fontWorkspace;
        Composer composer2;
        boolean z2;
        final boolean z3 = z;
        Intrinsics.checkNotNullParameter(w, "w");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1958250744);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(AiGenerationResults)N(w,editable)44@1970L57,45@2048L39,46@2106L23,47@2174L27,47@2134L67,48@2221L66,50@2352L67,51@2456L7,52@2533L25,53@2683L4604,52@2526L4761:AiGenerationResults.kt#z4vgs6");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(w) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(z3) ? 32 : 16;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1958250744, i2, -1, "com.example.xie.workbench.fonts.AiGenerationResults (AiGenerationResults.kt:37)");
            }
            if (!w.getGenerationResultsOpen() || w.getGenerating()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.fonts.AiGenerationResultsKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return AiGenerationResultsKt.AiGenerationResults$lambda$0(w, z, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            final List<IndexedValue<FontWorkspace.GeneratedStyle>> visibleGenerationResults$app = w.getVisibleGenerationResults$app();
            if (visibleGenerationResults$app.isEmpty()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup2 != null) {
                    scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.example.xie.workbench.fonts.AiGenerationResultsKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return AiGenerationResultsKt.AiGenerationResults$lambda$1(w, z3, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            final boolean z4 = z3 && !w.getBusy();
            final AiCaptureMethod resultHistoryMethod$app = w.getResultHistoryMethod$app();
            final List<AiCaptureMethod> projectGenerationMethods$app = resultHistoryMethod$app != null ? w.getProjectGenerationMethods$app() : CollectionsKt.emptyList();
            String selectedProject = w.getSelectedProject();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -683277215, "CC(remember):AiGenerationResults.kt#9igjgp");
            boolean zChanged = composerStartRestartGroup.changed(resultHistoryMethod$app != null ? resultHistoryMethod$app.ordinal() : -1) | composerStartRestartGroup.changed(selectedProject) | composerStartRestartGroup.changed(w);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new SaveFeedbackState();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final SaveFeedbackState saveFeedbackState = (SaveFeedbackState) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -683274737, "CC(remember):AiGenerationResults.kt#9igjgp");
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            final MutableState mutableState = (MutableState) objRememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final LazyListState lazyListStateRememberLazyListState = LazyListStateKt.rememberLazyListState(0, 0, composerStartRestartGroup, 0, 3);
            String selectedProject2 = w.getSelectedProject();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -683270717, "CC(remember):AiGenerationResults.kt#9igjgp");
            boolean zChanged2 = composerStartRestartGroup.changed(lazyListStateRememberLazyListState);
            AiGenerationResultsKt$AiGenerationResults$3$1 aiGenerationResultsKt$AiGenerationResults$3$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged2 || aiGenerationResultsKt$AiGenerationResults$3$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                aiGenerationResultsKt$AiGenerationResults$3$1RememberedValue = new AiGenerationResultsKt$AiGenerationResults$3$1(lazyListStateRememberLazyListState, null);
                composerStartRestartGroup.updateRememberedValue(aiGenerationResultsKt$AiGenerationResults$3$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            EffectsKt.LaunchedEffect(selectedProject2, resultHistoryMethod$app, (Function2) aiGenerationResultsKt$AiGenerationResults$3$1RememberedValue, composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -683269174, "CC(remember):AiGenerationResults.kt#9igjgp");
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.getDefault());
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            final SimpleDateFormat simpleDateFormat = (SimpleDateFormat) objRememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            int revision = FontManager.INSTANCE.getRevision();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -683264981, "CC(remember):AiGenerationResults.kt#9igjgp");
            boolean zChanged3 = composerStartRestartGroup.changed(revision);
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (zChanged3 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                List<FontManager.ImportedFont> listEntries = FontManager.INSTANCE.entries();
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listEntries, 10));
                Iterator<T> it = listEntries.iterator();
                while (it.hasNext()) {
                    arrayList.add(((FontManager.ImportedFont) it.next()).getId());
                }
                objRememberedValue4 = CollectionsKt.toSet(arrayList);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            final Set set = (Set) objRememberedValue4;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.startReplaceGroup(-683262213);
            ComposerKt.sourceInformation(composerStartRestartGroup, "*51@2481L7");
            ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localDensity);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ProvidableCompositionLocal<WindowInfo> localWindowInfo = CompositionLocalsKt.getLocalWindowInfo();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = composerStartRestartGroup.consume(localWindowInfo);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final float fM8149constructorimpl = C1364Dp.m8149constructorimpl(((Density) objConsume).mo1031toDpu2uoSUM((int) (((WindowInfo) objConsume2).mo7315getContainerSizeYbymL2g() & BodyPartID.bodyIdMax)) * 0.9f);
            composerStartRestartGroup.endReplaceGroup();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -683259231, "CC(remember):AiGenerationResults.kt#9igjgp");
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(w);
            AiGenerationResultsKt$AiGenerationResults$4$1 aiGenerationResultsKt$AiGenerationResults$4$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || aiGenerationResultsKt$AiGenerationResults$4$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                aiGenerationResultsKt$AiGenerationResults$4$1RememberedValue = new AiGenerationResultsKt$AiGenerationResults$4$1(w);
                composerStartRestartGroup.updateRememberedValue(aiGenerationResultsKt$AiGenerationResults$4$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Function0 function0 = (Function0) ((KFunction) aiGenerationResultsKt$AiGenerationResults$4$1RememberedValue);
            DialogProperties dialogProperties = new DialogProperties(!w.getBusy(), false, false);
            Function2 function2 = new Function2() { // from class: com.example.xie.workbench.fonts.AiGenerationResultsKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AiGenerationResultsKt.AiGenerationResults$lambda$42(fM8149constructorimpl, w, resultHistoryMethod$app, projectGenerationMethods$app, lazyListStateRememberLazyListState, visibleGenerationResults$app, set, z4, simpleDateFormat, saveFeedbackState, mutableState, (Composer) obj, ((Integer) obj2).intValue());
                }
            };
            fontWorkspace = w;
            composer2 = composerStartRestartGroup;
            AndroidDialog_androidKt.Dialog(function0, dialogProperties, ComposableLambdaKt.rememberComposableLambda(1213208785, true, function2, composerStartRestartGroup, 54), composer2, KyberEngine.KyberPolyBytes, 0);
            final String strAiGenerationResults$lambda$4 = AiGenerationResults$lambda$4(mutableState);
            if (strAiGenerationResults$lambda$4 == null) {
                composer2.startReplaceGroup(298541429);
                composer2.endReplaceGroup();
                z2 = true;
            } else {
                composer2.startReplaceGroup(298541430);
                ComposerKt.sourceInformation(composer2, "*115@7348L15,117@7455L127,118@7610L41,115@7319L333");
                ComposerKt.sourceInformationMarkerStart(composer2, -1748964811, "CC(remember):AiGenerationResults.kt#9igjgp");
                Object objRememberedValue5 = composer2.rememberedValue();
                if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue5 = new Function0() { // from class: com.example.xie.workbench.fonts.AiGenerationResultsKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return AiGenerationResultsKt.AiGenerationResults$lambda$51$lambda$44$lambda$43(mutableState);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue5);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                z2 = true;
                AndroidAlertDialog_androidKt.m2334AlertDialogOix01E0((Function0) objRememberedValue5, ComposableLambdaKt.rememberComposableLambda(1336209662, true, new Function2() { // from class: com.example.xie.workbench.fonts.AiGenerationResultsKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return AiGenerationResultsKt.AiGenerationResults$lambda$51$lambda$47(fontWorkspace, strAiGenerationResults$lambda$4, mutableState, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composer2, 54), null, ComposableLambdaKt.rememberComposableLambda(1088241468, true, new Function2() { // from class: com.example.xie.workbench.fonts.AiGenerationResultsKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return AiGenerationResultsKt.AiGenerationResults$lambda$51$lambda$50(mutableState, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composer2, 54), null, ComposableSingletons$AiGenerationResultsKt.INSTANCE.getLambda$840273274$app(), ComposableSingletons$AiGenerationResultsKt.INSTANCE.m8635getLambda$1431194471$app(), null, 0L, 0L, 0L, 0L, 0.0f, null, composer2, 1772598, 0, 16276);
                composer2.endReplaceGroup();
            }
            Integer stylePreviewIndex = fontWorkspace.getStylePreviewIndex();
            if (stylePreviewIndex == null) {
                composer2.startReplaceGroup(298938911);
            } else {
                composer2.startReplaceGroup(298938912);
                ComposerKt.sourceInformation(composer2, "");
                final int iIntValue = stylePreviewIndex.intValue();
                final FontWorkspace.GeneratedStyle generatedStyle = (FontWorkspace.GeneratedStyle) CollectionsKt.getOrNull(fontWorkspace.getGeneratedStyles(), iIntValue);
                if (generatedStyle == null) {
                    composer2.startReplaceGroup(1672232624);
                    composer2.endReplaceGroup();
                } else {
                    composer2.startReplaceGroup(1672232625);
                    ComposerKt.sourceInformation(composer2, "*121@7769L20,121@7791L840,121@7751L880");
                    ComposerKt.sourceInformationMarkerStart(composer2, 861460520, "CC(remember):AiGenerationResults.kt#9igjgp");
                    boolean zChangedInstance2 = composer2.changedInstance(fontWorkspace);
                    AiGenerationResultsKt$AiGenerationResults$7$1$1$1 aiGenerationResultsKt$AiGenerationResults$7$1$1$1RememberedValue = composer2.rememberedValue();
                    if (zChangedInstance2 || aiGenerationResultsKt$AiGenerationResults$7$1$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                        aiGenerationResultsKt$AiGenerationResults$7$1$1$1RememberedValue = new AiGenerationResultsKt$AiGenerationResults$7$1$1$1(fontWorkspace);
                        composer2.updateRememberedValue(aiGenerationResultsKt$AiGenerationResults$7$1$1$1RememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    EditorSheetsKt.SheetFrame("字体预览", (Function0) ((KFunction) aiGenerationResultsKt$AiGenerationResults$7$1$1$1RememberedValue), null, false, ComposableLambdaKt.rememberComposableLambda(-752019293, z2, new Function3() { // from class: com.example.xie.workbench.fonts.AiGenerationResultsKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return AiGenerationResultsKt.AiGenerationResults$lambda$59$lambda$58$lambda$57(generatedStyle, fontWorkspace, iIntValue, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, composer2, 54), composer2, 24582, 12);
                    composer2 = composer2;
                    composer2.endReplaceGroup();
                    Unit unit = Unit.INSTANCE;
                }
            }
            composer2.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            z3 = z;
        } else {
            fontWorkspace = w;
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup3 = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup3 != null) {
            scopeUpdateScopeEndRestartGroup3.updateScope(new Function2() { // from class: com.example.xie.workbench.fonts.AiGenerationResultsKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AiGenerationResultsKt.AiGenerationResults$lambda$60(fontWorkspace, z3, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final String AiGenerationResults$lambda$4(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    static final Unit AiGenerationResults$lambda$42(float f, final FontWorkspace fontWorkspace, final AiCaptureMethod aiCaptureMethod, final List list, final LazyListState lazyListState, final List list2, final Set set, final boolean z, final SimpleDateFormat simpleDateFormat, final SaveFeedbackState saveFeedbackState, final MutableState mutableState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C55@2881L4400,54@2693L4588:AiGenerationResults.kt#z4vgs6");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1213208785, i, -1, "com.example.xie.workbench.fonts.AiGenerationResults.<anonymous> (AiGenerationResults.kt:54)");
            }
            SurfaceKt.m3198SurfaceT9BRK9s(TestTagKt.testTag(WindowInsetsPadding_androidKt.imePadding(SizeKt.m1481heightInVpY3zN4$default(SizeKt.fillMaxWidth(SizeKt.m1500widthInVpY3zN4$default(Modifier.INSTANCE, 0.0f, C1364Dp.m8149constructorimpl(720.0f), 1, null), 0.94f), 0.0f, f, 1, null)), "ai_generation_results"), RoundedCornerShapeKt.m1755RoundedCornerShape0680j_4(C1364Dp.m8149constructorimpl(24.0f)), CloudColors.INSTANCE.m8567getSurface0d7_KjU(), 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-1392719082, true, new Function2() { // from class: com.example.xie.workbench.fonts.AiGenerationResultsKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AiGenerationResultsKt.AiGenerationResults$lambda$42$lambda$41(fontWorkspace, aiCaptureMethod, list, lazyListState, list2, set, z, simpleDateFormat, saveFeedbackState, mutableState, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), composer, 12583296, 120);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static final Unit AiGenerationResults$lambda$42$lambda$41(final FontWorkspace fontWorkspace, AiCaptureMethod aiCaptureMethod, final List list, LazyListState lazyListState, final List list2, final Set set, final boolean z, final SimpleDateFormat simpleDateFormat, final SaveFeedbackState saveFeedbackState, final MutableState mutableState, Composer composer, int i) {
        Composer composer2;
        Object[] objArr;
        Object obj;
        boolean z2;
        final FontWorkspace fontWorkspace2;
        final boolean z3;
        ComposerKt.sourceInformation(composer, "C56@2895L4376:AiGenerationResults.kt#z4vgs6");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1392719082, i, -1, "com.example.xie.workbench.fonts.AiGenerationResults.<anonymous>.<anonymous> (AiGenerationResults.kt:56)");
            }
            Modifier modifierM1447padding3ABfNKs = PaddingKt.m1447padding3ABfNKs(Modifier.INSTANCE, C1364Dp.m8149constructorimpl(16.0f));
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(12.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer, 6);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierM1447padding3ABfNKs);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor);
            } else {
                composer.useNode();
            }
            Composer composerM4636constructorimpl = Updater.m4636constructorimpl(composer);
            Updater.m4644setimpl(composerM4636constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(composerM4636constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(composerM4636constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(composerM4636constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(composerM4636constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -749163121, "C57@2993L331,67@3885L2561,66@3728L2718,101@6668L589,101@6619L638:AiGenerationResults.kt#z4vgs6");
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer, 48);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, modifierFillMaxWidth$default);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor2);
            } else {
                composer.useNode();
            }
            Composer composerM4636constructorimpl2 = Updater.m4636constructorimpl(composer);
            Updater.m4644setimpl(composerM4636constructorimpl2, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(composerM4636constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(composerM4636constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(composerM4636constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(composerM4636constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 1634248474, "C58@3141L10,58@3089L74,59@3195L25,59@3184L122:AiGenerationResults.kt#z4vgs6");
            LocalizedUiKt.m8673UiTextIbK3jfQ("生成结果", RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getTitleLarge(), false, composer, 6, 0, 196604);
            ComposerKt.sourceInformationMarkerStart(composer, 468362889, "CC(remember):AiGenerationResults.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(fontWorkspace);
            AiGenerationResultsKt$AiGenerationResults$5$1$1$1$1$1 aiGenerationResultsKt$AiGenerationResults$5$1$1$1$1$1RememberedValue = composer.rememberedValue();
            if (zChangedInstance || aiGenerationResultsKt$AiGenerationResults$5$1$1$1$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                aiGenerationResultsKt$AiGenerationResults$5$1$1$1$1$1RememberedValue = new AiGenerationResultsKt$AiGenerationResults$5$1$1$1$1$1(fontWorkspace);
                composer.updateRememberedValue(aiGenerationResultsKt$AiGenerationResults$5$1$1$1$1$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonKt.TextButton((Function0) ((KFunction) aiGenerationResultsKt$AiGenerationResults$5$1$1$1$1$1RememberedValue), TestTagKt.testTag(SizeKt.m1481heightInVpY3zN4$default(Modifier.INSTANCE, C1364Dp.m8149constructorimpl(48.0f), 0.0f, 2, null), "close_ai_results"), !fontWorkspace.getBusy(), null, null, null, null, null, null, ComposableSingletons$AiGenerationResultsKt.INSTANCE.getLambda$1494478253$app(), composer, 805306416, 504);
            Composer composer3 = composer;
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            if (fontWorkspace.getBusy()) {
                composer3.startReplaceGroup(391482711);
                ComposerKt.sourceInformation(composer3, "61@3351L75");
                ProgressIndicatorKt.m3009LinearProgressIndicatorrIrjwxo(TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "ai_results_busy"), 0L, 0L, 0, 0.0f, composer, 6, 30);
                composer3 = composer;
            } else {
                composer3.startReplaceGroup(-752265354);
            }
            composer3.endReplaceGroup();
            if (aiCaptureMethod == null || list.size() <= 1) {
                composer2 = composer3;
                objArr = -752265354;
                composer2.startReplaceGroup(-752265354);
            } else {
                composer3.startReplaceGroup(391486840);
                ComposerKt.sourceInformation(composer3, "63@3609L102,62@3475L236");
                String label = aiCaptureMethod.getLabel();
                List list3 = list;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
                Iterator it = list3.iterator();
                while (it.hasNext()) {
                    arrayList.add(((AiCaptureMethod) it.next()).getLabel());
                }
                ArrayList arrayList2 = arrayList;
                boolean z4 = !fontWorkspace.getBusy();
                Modifier modifierTestTag = TestTagKt.testTag(Modifier.INSTANCE, "ai_results_method");
                ComposerKt.sourceInformationMarkerStart(composer3, 391490994, "CC(remember):AiGenerationResults.kt#9igjgp");
                boolean zChangedInstance2 = composer3.changedInstance(fontWorkspace) | composer3.changedInstance(list);
                Object objRememberedValue = composer3.rememberedValue();
                if (zChangedInstance2 || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function1() { // from class: com.example.xie.workbench.fonts.AiGenerationResultsKt$$ExternalSyntheticLambda15
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return AiGenerationResultsKt.m253x177c1d95(fontWorkspace, list, (String) obj2);
                        }
                    };
                    composer3.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer3);
                objArr = -752265354;
                ComponentsKt.m8573ValuePickernXUVpJQ("", label, arrayList2, null, z4, modifierTestTag, false, false, null, 0, null, false, (Function1) objRememberedValue, composer, 196614, 0, 4040);
                composer2 = composer;
            }
            composer2.endReplaceGroup();
            Modifier modifierTestTag2 = TestTagKt.testTag(columnScopeInstance.weight(Modifier.INSTANCE, 1.0f, false), "ai_results_content");
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_5 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(8.0f));
            ComposerKt.sourceInformationMarkerStart(composer2, 391502285, "CC(remember):AiGenerationResults.kt#9igjgp");
            boolean zChangedInstance3 = composer2.changedInstance(fontWorkspace) | composer2.changedInstance(list2) | composer2.changedInstance(set) | composer2.changed(z) | composer2.changedInstance(simpleDateFormat);
            Object objRememberedValue2 = composer2.rememberedValue();
            if (zChangedInstance3 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                z2 = true;
                obj = new Function1() { // from class: com.example.xie.workbench.fonts.AiGenerationResultsKt$$ExternalSyntheticLambda16
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return AiGenerationResultsKt.m254x149e852e(fontWorkspace, list2, set, z, simpleDateFormat, mutableState, (LazyListScope) obj2);
                    }
                };
                composer2.updateRememberedValue(obj);
            } else {
                obj = objRememberedValue2;
                z2 = true;
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            boolean z5 = z2;
            LazyDslKt.LazyColumn(modifierTestTag2, lazyListState, null, false, horizontalOrVerticalM1317spacedBy0680j_5, null, null, false, null, (Function1) obj, composer2, 24576, Videoio.CAP_PROP_XI_CC_MATRIX_31);
            Composer composer4 = composer2;
            if (fontWorkspace.getHasPendingCommit()) {
                composer4.startReplaceGroup(391583041);
                ComposerKt.sourceInformation(composer4, "100@6585L17,100@6485L117");
                Modifier modifierTestTag3 = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, z5 ? 1 : 0, 0), "ai_results_retry_commit");
                ComposerKt.sourceInformationMarkerStart(composer4, 391586141, "CC(remember):AiGenerationResults.kt#9igjgp");
                fontWorkspace2 = fontWorkspace;
                boolean zChangedInstance4 = composer4.changedInstance(fontWorkspace2);
                Object objRememberedValue3 = composer4.rememberedValue();
                if (zChangedInstance4 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new Function0() { // from class: com.example.xie.workbench.fonts.AiGenerationResultsKt$$ExternalSyntheticLambda17
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return AiGenerationResultsKt.m258x3e67eac7(fontWorkspace2);
                        }
                    };
                    composer4.updateRememberedValue(objRememberedValue3);
                }
                ComposerKt.sourceInformationMarkerEnd(composer4);
                ComponentsKt.SecondaryButton("重试额度确认", modifierTestTag3, false, z, (Function0) objRememberedValue3, composer4, 54, 4);
                z3 = z;
            } else {
                fontWorkspace2 = fontWorkspace;
                z3 = z;
                composer4.startReplaceGroup(-752265354);
            }
            composer4.endReplaceGroup();
            SaveFeedbackKt.SaveActionArea(saveFeedbackState, "已保存成功", ComposableLambdaKt.rememberComposableLambda(1457090267, z5, new Function2() { // from class: com.example.xie.workbench.fonts.AiGenerationResultsKt$$ExternalSyntheticLambda18
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return AiGenerationResultsKt.AiGenerationResults$lambda$42$lambda$41$lambda$40$lambda$39(list2, z3, fontWorkspace2, saveFeedbackState, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer4, 54), composer4, Videoio.CAP_PROP_XI_DECIMATION_VERTICAL, 0);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: AiGenerationResults$lambda$42$lambda$41$lambda$40$lambda$17$lambda$16 */
    static final Unit m253x177c1d95(FontWorkspace fontWorkspace, List list, String label) {
        Intrinsics.checkNotNullParameter(label, "label");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AiCaptureMethod aiCaptureMethod = (AiCaptureMethod) it.next();
            if (Intrinsics.areEqual(aiCaptureMethod.getLabel(), label)) {
                fontWorkspace.openGenerationResults(aiCaptureMethod);
                return Unit.INSTANCE;
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    /* JADX INFO: renamed from: AiGenerationResults$lambda$42$lambda$41$lambda$40$lambda$30$lambda$29 */
    static final Unit m254x149e852e(final FontWorkspace fontWorkspace, final List list, final Set set, final boolean z, final SimpleDateFormat simpleDateFormat, final MutableState mutableState, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        final String error = fontWorkspace.getError();
        if (error != null) {
            LazyListScope.item$default(LazyColumn, "error", null, ComposableLambdaKt.composableLambdaInstance(-1130719103, true, new Function3() { // from class: com.example.xie.workbench.fonts.AiGenerationResultsKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return AiGenerationResultsKt.m255x2847a5ef(error, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }), 2, null);
        }
        LazyListScope.item$default(LazyColumn, "project", null, ComposableLambdaKt.composableLambdaInstance(-310784607, true, new Function3() { // from class: com.example.xie.workbench.fonts.AiGenerationResultsKt$$ExternalSyntheticLambda13
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return AiGenerationResultsKt.m256x6f891c45(list, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 2, null);
        final Function1 function1 = new Function1() { // from class: com.example.xie.workbench.fonts.AiGenerationResultsKt$$ExternalSyntheticLambda14
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AiGenerationResultsKt.m257x6f891c46((IndexedValue) obj);
            }
        };
        final C1966x8e916be8 c1966x8e916be8 = new Function1() { // from class: com.example.xie.workbench.fonts.AiGenerationResultsKt$AiGenerationResults$lambda$42$lambda$41$lambda$40$lambda$30$lambda$29$$inlined$items$default$1
            @Override // kotlin.jvm.functions.Function1
            public final Void invoke(IndexedValue<? extends FontWorkspace.GeneratedStyle> indexedValue) {
                return null;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke((IndexedValue<? extends FontWorkspace.GeneratedStyle>) obj);
            }
        };
        LazyColumn.items(list.size(), new Function1<Integer, Object>() { // from class: com.example.xie.workbench.fonts.AiGenerationResultsKt$AiGenerationResults$lambda$42$lambda$41$lambda$40$lambda$30$lambda$29$$inlined$items$default$2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i) {
                return function1.invoke(list.get(i));
            }
        }, new Function1<Integer, Object>() { // from class: com.example.xie.workbench.fonts.AiGenerationResultsKt$AiGenerationResults$lambda$42$lambda$41$lambda$40$lambda$30$lambda$29$$inlined$items$default$3
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i) {
                return c1966x8e916be8.invoke(list.get(i));
            }
        }, ComposableLambdaKt.composableLambdaInstance(802480018, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.example.xie.workbench.fonts.AiGenerationResultsKt$AiGenerationResults$lambda$42$lambda$41$lambda$40$lambda$30$lambda$29$$inlined$items$default$4
            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Integer num, Composer composer, Integer num2) {
                invoke(lazyItemScope, num.intValue(), composer, num2.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(LazyItemScope lazyItemScope, int i, Composer composer, int i2) {
                int i3;
                String str;
                Modifier.Companion companionM1729toggleableoSLSa3U$default;
                ComposerKt.sourceInformation(composer, "CN(it)178@8834L22:LazyDsl.kt#428nma");
                if ((i2 & 6) == 0) {
                    i3 = i2 | (composer.changed(lazyItemScope) ? 4 : 2);
                } else {
                    i3 = i2;
                }
                if ((i2 & 48) == 0) {
                    i3 |= composer.changed(i) ? 32 : 16;
                }
                if (!composer.shouldExecute((i3 & 147) != 146, i3 & 1)) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(802480018, i3, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:178)");
                }
                IndexedValue indexedValue = (IndexedValue) list.get(i);
                composer.startReplaceGroup(-1988593478);
                ComposerKt.sourceInformation(composer, "C*80@4671L1735:AiGenerationResults.kt#z4vgs6");
                final int index = indexedValue.getIndex();
                final FontWorkspace.GeneratedStyle generatedStyle = (FontWorkspace.GeneratedStyle) indexedValue.component2();
                boolean saved = generatedStyle.getSaved();
                if (!saved || set.contains(generatedStyle.getSavedFontId())) {
                    str = saved ? "已保存" : "未保存";
                } else {
                    str = "字体已删除";
                }
                Modifier modifierTestTag = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "ai_result_" + index);
                if (saved) {
                    composer.startReplaceGroup(1875523355);
                    composer.endReplaceGroup();
                    companionM1729toggleableoSLSa3U$default = Modifier.INSTANCE;
                } else {
                    composer.startReplaceGroup(1875524328);
                    ComposerKt.sourceInformation(composer, "81@4878L129");
                    Modifier.Companion companion = Modifier.INSTANCE;
                    boolean zContains = fontWorkspace.getSelectedStyles().contains(Integer.valueOf(index));
                    boolean z2 = z;
                    Role roleM7361boximpl = Role.m7361boximpl(Role.INSTANCE.m7374getSwitcho7Vup1c());
                    ComposerKt.sourceInformationMarkerStart(composer, 1875527892, "CC(remember):AiGenerationResults.kt#9igjgp");
                    boolean zChangedInstance = composer.changedInstance(fontWorkspace) | composer.changed(index);
                    Object objRememberedValue = composer.rememberedValue();
                    if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        final FontWorkspace fontWorkspace2 = fontWorkspace;
                        objRememberedValue = (Function1) new Function1<Boolean, Unit>() { // from class: com.example.xie.workbench.fonts.AiGenerationResultsKt$AiGenerationResults$5$1$1$4$1$4$1$1
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                                invoke(bool.booleanValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(boolean z3) {
                                FontWorkspace fontWorkspace3 = fontWorkspace2;
                                fontWorkspace3.setSelectedStyles(z3 ? SetsKt.plus(fontWorkspace3.getSelectedStyles(), Integer.valueOf(index)) : SetsKt.minus(fontWorkspace3.getSelectedStyles(), Integer.valueOf(index)));
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    companionM1729toggleableoSLSa3U$default = ToggleableKt.m1729toggleableoSLSa3U$default(companion, zContains, z2, roleM7361boximpl, null, (Function1) objRememberedValue, 8, null);
                    composer.endReplaceGroup();
                }
                Modifier modifierThen = modifierTestTag.then(companionM1729toggleableoSLSa3U$default);
                ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
                ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
                CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierThen);
                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer.startReusableNode();
                if (composer.getInserting()) {
                    composer.createNode(constructor);
                } else {
                    composer.useNode();
                }
                Composer composerM4636constructorimpl = Updater.m4636constructorimpl(composer);
                Updater.m4644setimpl(composerM4636constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4644setimpl(composerM4636constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4640initimpl(composerM4636constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4642reconcileimpl(composerM4636constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4644setimpl(composerM4636constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer, 1837541707, "C84@5041L500,89@5578L26,89@5656L13,90@5765L10,89@5570L246,91@5845L475,96@6349L31:AiGenerationResults.kt#z4vgs6");
                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(8.0f));
                ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Modifier.Companion companion2 = Modifier.INSTANCE;
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_4, centerVertically, composer, 54);
                ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
                CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, companion2);
                Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer.startReusableNode();
                if (composer.getInserting()) {
                    composer.createNode(constructor2);
                } else {
                    composer.useNode();
                }
                Composer composerM4636constructorimpl2 = Updater.m4636constructorimpl(composer);
                Updater.m4644setimpl(composerM4636constructorimpl2, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4644setimpl(composerM4636constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4640initimpl(composerM4636constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4642reconcileimpl(composerM4636constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4644setimpl(composerM4636constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer, 1075929049, "C85@5259L10,85@5174L220:AiGenerationResults.kt#z4vgs6");
                String str2 = str;
                LocalizedUiKt.m8673UiTextIbK3jfQ(generatedStyle.getName(), TestTagKt.testTag(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), "ai_result_name_" + index), CloudColors.INSTANCE.m8557getInk0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, TextOverflow.INSTANCE.m8086getMiddleEllipsisgIe3tQ8(), false, 1, 0, null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getTitleSmall(), false, composer, KyberEngine.KyberPolyBytes, 12586032, 55288);
                if (saved) {
                    composer.startReplaceGroup(1070785001);
                } else {
                    composer.startReplaceGroup(1558736195);
                    ComposerKt.sourceInformation(composer, "87@5437L74");
                    SwitchKt.Switch(fontWorkspace.getSelectedStyles().contains(Integer.valueOf(index)), null, null, null, z, null, null, composer, 48, 108);
                }
                composer.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                LocalizedUiKt.m8673UiTextIbK3jfQ(LocalizedUiKt.uiText(generatedStyle.getMethod().getLabel(), composer, 0) + " · " + simpleDateFormat.format(new Date(generatedStyle.getCreatedAt())) + " · " + LocalizedUiKt.uiText(str2, composer, 0), TestTagKt.testTag(Modifier.INSTANCE, "ai_result_status_" + index), CloudColors.INSTANCE.m8559getMuted0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodySmall(), false, composer, KyberEngine.KyberPolyBytes, 12582912, 65528);
                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                Arrangement.Horizontal end = Arrangement.INSTANCE.getEnd();
                ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(end, Alignment.INSTANCE.getTop(), composer, 6);
                ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
                CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer, modifierFillMaxWidth$default);
                Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer.startReusableNode();
                if (composer.getInserting()) {
                    composer.createNode(constructor3);
                } else {
                    composer.useNode();
                }
                Composer composerM4636constructorimpl3 = Updater.m4636constructorimpl(composer);
                Updater.m4644setimpl(composerM4636constructorimpl3, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4644setimpl(composerM4636constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4640initimpl(composerM4636constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4642reconcileimpl(composerM4636constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4644setimpl(composerM4636constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer, 1001849449, "C92@5957L19,92@5946L120,93@6110L19,93@6099L191:AiGenerationResults.kt#z4vgs6");
                ComposerKt.sourceInformationMarkerStart(composer, 2110527733, "CC(remember):AiGenerationResults.kt#9igjgp");
                boolean zChangedInstance2 = composer.changedInstance(fontWorkspace) | composer.changed(index);
                Object objRememberedValue2 = composer.rememberedValue();
                if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    final FontWorkspace fontWorkspace3 = fontWorkspace;
                    objRememberedValue2 = (Function0) new Function0<Unit>() { // from class: com.example.xie.workbench.fonts.AiGenerationResultsKt$AiGenerationResults$5$1$1$4$1$4$2$2$1$1
                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            fontWorkspace3.previewStyle(index);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                ButtonKt.TextButton((Function0) objRememberedValue2, TestTagKt.testTag(SizeKt.m1481heightInVpY3zN4$default(Modifier.INSTANCE, C1364Dp.m8149constructorimpl(48.0f), 0.0f, 2, null), "preview_ai_result_" + index), !fontWorkspace.getBusy(), null, null, null, null, null, null, ComposableSingletons$AiGenerationResultsKt.INSTANCE.m8636getLambda$512080347$app(), composer, 805306368, 504);
                ComposerKt.sourceInformationMarkerStart(composer, 2110532629, "CC(remember):AiGenerationResults.kt#9igjgp");
                boolean zChangedInstance3 = composer.changedInstance(generatedStyle);
                Object objRememberedValue3 = composer.rememberedValue();
                if (zChangedInstance3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    final MutableState mutableState2 = mutableState;
                    objRememberedValue3 = (Function0) new Function0<Unit>() { // from class: com.example.xie.workbench.fonts.AiGenerationResultsKt$AiGenerationResults$5$1$1$4$1$4$2$2$2$1
                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            mutableState2.setValue(generatedStyle.getId());
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue3);
                }
                Function0 function0 = (Function0) objRememberedValue3;
                ComposerKt.sourceInformationMarkerEnd(composer);
                ButtonKt.TextButton(function0, TestTagKt.testTag(SizeKt.m1481heightInVpY3zN4$default(Modifier.INSTANCE, C1364Dp.m8149constructorimpl(48.0f), 0.0f, 2, null), "delete_ai_result_" + index), z && !fontWorkspace.getHasPendingCommit(), null, null, null, null, null, null, ComposableSingletons$AiGenerationResultsKt.INSTANCE.getLambda$73894926$app(), composer, 805306368, 504);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                DividerKt.m2668HorizontalDivider9IZ8Weo(null, 0.0f, CloudColors.INSTANCE.m8558getLine0d7_KjU(), composer, KyberEngine.KyberPolyBytes, 3);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }));
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: AiGenerationResults$lambda$42$lambda$41$lambda$40$lambda$30$lambda$29$lambda$19$lambda$18 */
    static final Unit m255x2847a5ef(String str, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C68@4029L10,68@3947L103:AiGenerationResults.kt#z4vgs6");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1130719103, i, -1, "com.example.xie.workbench.fonts.AiGenerationResults.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AiGenerationResults.kt:68)");
            }
            LocalizedUiKt.m8673UiTextIbK3jfQ(str, TestTagKt.testTag(Modifier.INSTANCE, "ai_results_error"), CloudColors.INSTANCE.m8565getRed0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodySmall(), false, composer, Videoio.CAP_PROP_XI_DECIMATION_VERTICAL, 0, 196600);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: AiGenerationResults$lambda$42$lambda$41$lambda$40$lambda$30$lambda$29$lambda$20 */
    static final Unit m256x6f891c45(List list, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C71@4249L10,70@4119L169:AiGenerationResults.kt#z4vgs6");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-310784607, i, -1, "com.example.xie.workbench.fonts.AiGenerationResults.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AiGenerationResults.kt:70)");
            }
            LocalizedUiKt.m8673UiTextIbK3jfQ(((FontWorkspace.GeneratedStyle) ((IndexedValue) CollectionsKt.first(list)).getValue()).getProjectName(), PaddingKt.m1451paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, C1364Dp.m8149constructorimpl(8.0f), 0.0f, 0.0f, 13, null), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getTitleMedium(), false, composer, 48, 12582912, 65532);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: AiGenerationResults$lambda$42$lambda$41$lambda$40$lambda$30$lambda$29$lambda$21 */
    static final Object m257x6f891c46(IndexedValue it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return ((FontWorkspace.GeneratedStyle) it.getValue()).getId();
    }

    /* JADX INFO: renamed from: AiGenerationResults$lambda$42$lambda$41$lambda$40$lambda$32$lambda$31 */
    static final Unit m258x3e67eac7(FontWorkspace fontWorkspace) {
        fontWorkspace.retryCommit();
        return Unit.INSTANCE;
    }

    static final Unit AiGenerationResults$lambda$42$lambda$41$lambda$40$lambda$39(List list, boolean z, final FontWorkspace fontWorkspace, final SaveFeedbackState saveFeedbackState, Composer composer, int i) {
        Composer composer2 = composer;
        ComposerKt.sourceInformation(composer2, "C:AiGenerationResults.kt#z4vgs6");
        boolean z2 = false;
        if (composer2.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1457090267, i, -1, "com.example.xie.workbench.fonts.AiGenerationResults.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AiGenerationResults.kt:102)");
            }
            List<IndexedValue> list2 = list;
            boolean z3 = list2 instanceof Collection;
            if (!z3 || !list2.isEmpty()) {
                Iterator it = list2.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        composer2.startReplaceGroup(-1064932121);
                        break;
                    }
                    if (!((FontWorkspace.GeneratedStyle) ((IndexedValue) it.next()).getValue()).getSaved()) {
                        composer2.startReplaceGroup(104410336);
                        ComposerKt.sourceInformation(composer2, "102@6722L517");
                        Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(12.0f));
                        ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        Modifier.Companion companion = Modifier.INSTANCE;
                        MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer2, 6);
                        ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                        CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer2, companion);
                        Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!(composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer2.startReusableNode();
                        if (composer2.getInserting()) {
                            composer2.createNode(constructor);
                        } else {
                            composer2.useNode();
                        }
                        Composer composerM4636constructorimpl = Updater.m4636constructorimpl(composer2);
                        Updater.m4644setimpl(composerM4636constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4644setimpl(composerM4636constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m4640initimpl(composerM4636constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m4642reconcileimpl(composerM4636constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m4644setimpl(composerM4636constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer2, -1446488742, "C103@6804L31,105@7061L156,104@6860L357:AiGenerationResults.kt#z4vgs6");
                        DividerKt.m2668HorizontalDivider9IZ8Weo(null, 0.0f, CloudColors.INSTANCE.m8558getLine0d7_KjU(), composer, KyberEngine.KyberPolyBytes, 3);
                        composer2 = composer;
                        Modifier modifierTestTag = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "save_ai_results");
                        if (z && (!z3 || !list2.isEmpty())) {
                            for (IndexedValue indexedValue : list2) {
                                int index = indexedValue.getIndex();
                                FontWorkspace.GeneratedStyle generatedStyle = (FontWorkspace.GeneratedStyle) indexedValue.component2();
                                if (fontWorkspace.getSelectedStyles().contains(Integer.valueOf(index)) && !generatedStyle.getSaved()) {
                                    if (!fontWorkspace.getHasPendingCommit()) {
                                        z2 = true;
                                        break;
                                    }
                                    break;
                                }
                            }
                        }
                        ComposerKt.sourceInformationMarkerStart(composer2, 230441704, "CC(remember):AiGenerationResults.kt#9igjgp");
                        boolean zChanged = composer2.changed(saveFeedbackState) | composer2.changedInstance(fontWorkspace);
                        Object objRememberedValue = composer2.rememberedValue();
                        if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = new Function0() { // from class: com.example.xie.workbench.fonts.AiGenerationResultsKt$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return AiGenerationResultsKt.m259x43fd5ace(saveFeedbackState, fontWorkspace);
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComponentsKt.PrimaryButton("保存所选字体", modifierTestTag, z2, null, (Function0) objRememberedValue, composer2, 54, 8);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        break;
                    }
                }
            } else {
                composer2.startReplaceGroup(-1064932121);
                break;
            }
            composer2.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer2.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: AiGenerationResults$lambda$42$lambda$41$lambda$40$lambda$39$lambda$38$lambda$37$lambda$36 */
    static final Unit m259x43fd5ace(SaveFeedbackState saveFeedbackState, FontWorkspace fontWorkspace) {
        final Function1<Boolean, Unit> function1Begin = saveFeedbackState.begin();
        fontWorkspace.saveSelectedStyles(new Function0() { // from class: com.example.xie.workbench.fonts.AiGenerationResultsKt$$ExternalSyntheticLambda19
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AiGenerationResultsKt.m260xd9116a09(function1Begin);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: AiGenerationResults$lambda$42$lambda$41$lambda$40$lambda$39$lambda$38$lambda$37$lambda$36$lambda$35 */
    static final Unit m260xd9116a09(Function1 function1) {
        function1.invoke(true);
        return Unit.INSTANCE;
    }

    static final Unit AiGenerationResults$lambda$51$lambda$44$lambda$43(MutableState mutableState) {
        mutableState.setValue(null);
        return Unit.INSTANCE;
    }

    static final Unit AiGenerationResults$lambda$51$lambda$47(final FontWorkspace fontWorkspace, final String str, final MutableState mutableState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C117@7467L44,117@7456L125:AiGenerationResults.kt#z4vgs6");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1336209662, i, -1, "com.example.xie.workbench.fonts.AiGenerationResults.<anonymous>.<anonymous> (AiGenerationResults.kt:117)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, -97735894, "CC(remember):AiGenerationResults.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(fontWorkspace) | composer.changed(str);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.example.xie.workbench.fonts.AiGenerationResultsKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return AiGenerationResultsKt.AiGenerationResults$lambda$51$lambda$47$lambda$46$lambda$45(fontWorkspace, str, mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonKt.TextButton((Function0) objRememberedValue, TestTagKt.testTag(Modifier.INSTANCE, "confirm_delete_ai_result"), false, null, null, null, null, null, null, ComposableSingletons$AiGenerationResultsKt.INSTANCE.getLambda$2024986657$app(), composer, 805306416, Videoio.CAP_PROP_XI_DEBOUNCE_T0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit AiGenerationResults$lambda$51$lambda$47$lambda$46$lambda$45(FontWorkspace fontWorkspace, String str, MutableState mutableState) {
        fontWorkspace.deleteGenerationResult(str);
        mutableState.setValue(null);
        return Unit.INSTANCE;
    }

    static final Unit AiGenerationResults$lambda$51$lambda$50(final MutableState mutableState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C118@7622L15,118@7611L39:AiGenerationResults.kt#z4vgs6");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1088241468, i, -1, "com.example.xie.workbench.fonts.AiGenerationResults.<anonymous>.<anonymous> (AiGenerationResults.kt:118)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, 2122998219, "CC(remember):AiGenerationResults.kt#9igjgp");
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.example.xie.workbench.fonts.AiGenerationResultsKt$$ExternalSyntheticLambda12
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return AiGenerationResultsKt.AiGenerationResults$lambda$51$lambda$50$lambda$49$lambda$48(mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$AiGenerationResultsKt.INSTANCE.getLambda$1777018463$app(), composer, 805306374, Videoio.CAP_PROP_XI_DEBOUNCE_POL);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit AiGenerationResults$lambda$51$lambda$50$lambda$49$lambda$48(MutableState mutableState) {
        mutableState.setValue(null);
        return Unit.INSTANCE;
    }

    static final Unit AiGenerationResults$lambda$59$lambda$58$lambda$57(FontWorkspace.GeneratedStyle generatedStyle, final FontWorkspace fontWorkspace, final int i, ColumnScope SheetFrame, Composer composer, int i2) {
        Unit unit;
        Intrinsics.checkNotNullParameter(SheetFrame, "$this$SheetFrame");
        ComposerKt.sourceInformation(composer, "C122@7805L816:AiGenerationResults.kt#z4vgs6");
        if (!composer.shouldExecute((i2 & 17) != 16, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-752019293, i2, -1, "com.example.xie.workbench.fonts.AiGenerationResults.<anonymous>.<anonymous>.<anonymous> (AiGenerationResults.kt:122)");
            }
            Modifier modifierTestTag = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "ai_style_preview");
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(10.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer, 6);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierTestTag);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor);
            } else {
                composer.useNode();
            }
            Composer composerM4636constructorimpl = Updater.m4636constructorimpl(composer);
            Updater.m4644setimpl(composerM4636constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(composerM4636constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(composerM4636constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(composerM4636constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(composerM4636constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -261318554, "C123@8009L10,123@7931L117:AiGenerationResults.kt#z4vgs6");
            LocalizedUiKt.m8673UiTextIbK3jfQ(generatedStyle.getName(), TestTagKt.testTag(Modifier.INSTANCE, "ai_style_preview_name"), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getTitleMedium(), false, composer, 48, 12582912, 65532);
            Composer composer2 = composer;
            GfontData stylePreview = fontWorkspace.getStylePreview();
            if (stylePreview == null) {
                composer2.startReplaceGroup(-261185163);
                composer2.endReplaceGroup();
                unit = null;
            } else {
                composer2.startReplaceGroup(-261185162);
                ComposerKt.sourceInformation(composer2, "*125@8149L10,125@8112L88,126@8221L21");
                LocalizedUiKt.m8673UiTextIbK3jfQ(stylePreview.getAuthor(), null, CloudColors.INSTANCE.m8559getMuted0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodySmall(), false, composer, KyberEngine.KyberPolyBytes, 12582912, 65530);
                composer2 = composer;
                FontGlyphPreviewKt.FontSamplePanel(stylePreview, composer2, 0);
                composer2.endReplaceGroup();
                unit = Unit.INSTANCE;
            }
            if (unit == null) {
                if (fontWorkspace.getStylePreviewError() != null) {
                    composer2.startReplaceGroup(-260974951);
                    ComposerKt.sourceInformation(composer2, "128@8313L90,129@8490L23,129@8424L89");
                    String stylePreviewError = fontWorkspace.getStylePreviewError();
                    if (stylePreviewError == null) {
                        stylePreviewError = "";
                    }
                    Composer composer3 = composer2;
                    LocalizedUiKt.m8673UiTextIbK3jfQ(stylePreviewError, TestTagKt.testTag(Modifier.INSTANCE, "ai_style_preview_error"), CloudColors.INSTANCE.m8565getRed0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composer3, Videoio.CAP_PROP_XI_DECIMATION_VERTICAL, 0, 262136);
                    Modifier modifierTestTag2 = TestTagKt.testTag(Modifier.INSTANCE, "ai_style_preview_retry");
                    ComposerKt.sourceInformationMarkerStart(composer3, -146959728, "CC(remember):AiGenerationResults.kt#9igjgp");
                    boolean zChangedInstance = composer3.changedInstance(fontWorkspace) | composer3.changed(i);
                    Object objRememberedValue = composer3.rememberedValue();
                    if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function0() { // from class: com.example.xie.workbench.fonts.AiGenerationResultsKt$$ExternalSyntheticLambda20
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return AiGenerationResultsKt.m261x8ca6fe75(fontWorkspace, i);
                            }
                        };
                        composer3.updateRememberedValue(objRememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComponentsKt.SecondaryButton("重新加载", modifierTestTag2, false, false, (Function0) objRememberedValue, composer3, 54, 12);
                    composer3.endReplaceGroup();
                } else {
                    composer2.startReplaceGroup(-146958208);
                    ComposerKt.sourceInformation(composer2, "130@8536L71");
                    ProgressIndicatorKt.m2996CircularProgressIndicator4lLiAd8(TestTagKt.testTag(Modifier.INSTANCE, "ai_style_preview_loading"), 0L, 0.0f, 0L, 0, 0.0f, composer, 6, 62);
                    composer.endReplaceGroup();
                }
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: AiGenerationResults$lambda$59$lambda$58$lambda$57$lambda$56$lambda$55$lambda$54 */
    static final Unit m261x8ca6fe75(FontWorkspace fontWorkspace, int i) {
        fontWorkspace.previewStyle(i);
        return Unit.INSTANCE;
    }
}
