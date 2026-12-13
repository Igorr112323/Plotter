package com.example.xie.workbench.writing;

import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.OutlinedTextFieldKt;
import androidx.compose.material3.TextFieldColors;
import androidx.compose.p000ui.Modifier;
import androidx.compose.p000ui.graphics.Shape;
import androidx.compose.p000ui.platform.TestTagKt;
import androidx.compose.p000ui.text.TextStyle;
import androidx.compose.p000ui.text.input.VisualTransformation;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.example.xie.p003ui.theme.CloudColors;
import com.example.xie.workbench.ComponentsKt;
import com.example.xie.workbench.CreationMode;
import com.example.xie.workbench.EditorDraft;
import com.example.xie.workbench.EditorScreensKt;
import com.example.xie.workbench.EditorSheetsKt;
import com.example.xie.workbench.NoteDemoControlsKt;
import com.example.xie.workbench.NoteDemoStep;
import com.example.xie.workbench.WorkbenchState;
import com.example.xie.workbench.localization.LocalizedUiKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: TextWritingSheets.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\u001a\u001d\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0007¢\u0006\u0002\u0010\u0006\u001a\u001d\u0010\u0007\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0007¢\u0006\u0002\u0010\u0006¨\u0006\b²\u0006\n\u0010\t\u001a\u00020\nX\u008a\u008e\u0002"}, m444d2 = {"TextPageSheet", "", "state", "Lcom/example/xie/workbench/WorkbenchState;", "mode", "Lcom/example/xie/workbench/CreationMode;", "(Lcom/example/xie/workbench/WorkbenchState;Lcom/example/xie/workbench/CreationMode;Landroidx/compose/runtime/Composer;I)V", "TextWritingCheckSheet", "app", "value", ""}, m445k = 2, m446mv = {2, 2, 0}, m448xi = 48)
public final class TextWritingSheetsKt {
    static final Unit TextPageSheet$lambda$13(WorkbenchState workbenchState, CreationMode creationMode, int i, Composer composer, int i2) {
        TextPageSheet(workbenchState, creationMode, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit TextWritingCheckSheet$lambda$26(WorkbenchState workbenchState, CreationMode creationMode, int i, Composer composer, int i2) {
        TextWritingCheckSheet(workbenchState, creationMode, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void TextPageSheet(final WorkbenchState state, final CreationMode mode, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(mode, "mode");
        Composer composerStartRestartGroup = composer.startRestartGroup(160195116);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(TextPageSheet)N(state,mode)14@584L51,15@658L18,15@684L174,15@859L152,15@640L371:TextWritingSheets.kt#ccbhr6");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(state) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(mode.ordinal()) ? 32 : 16;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(160195116, i2, -1, "com.example.xie.workbench.writing.TextPageSheet (TextWritingSheets.kt:12)");
            }
            EditorDraft editorDraft = (EditorDraft) MapsKt.getValue(state.getDrafts(), mode);
            final int iPageCount = state.pageCount(editorDraft);
            final String lowerCase = mode.name().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -671309825, "CC(remember):TextWritingSheets.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(String.valueOf(editorDraft.getPage() + 1), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final MutableState mutableState = (MutableState) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -671307490, "CC(remember):TextWritingSheets.kt#9igjgp");
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(state);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.example.xie.workbench.writing.TextWritingSheetsKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TextWritingSheetsKt.TextPageSheet$lambda$4$lambda$3(state);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            EditorSheetsKt.SheetFrame("跳转页面", (Function0) objRememberedValue2, ComposableLambdaKt.rememberComposableLambda(476843823, true, new Function2() { // from class: com.example.xie.workbench.writing.TextWritingSheetsKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TextWritingSheetsKt.TextPageSheet$lambda$8(lowerCase, iPageCount, state, mode, mutableState, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), false, ComposableLambdaKt.rememberComposableLambda(634965597, true, new Function3() { // from class: com.example.xie.workbench.writing.TextWritingSheetsKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return TextWritingSheetsKt.TextPageSheet$lambda$12(lowerCase, mutableState, iPageCount, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 24966, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.writing.TextWritingSheetsKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TextWritingSheetsKt.TextPageSheet$lambda$13(state, mode, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final String TextPageSheet$lambda$1(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    static final Unit TextPageSheet$lambda$4$lambda$3(WorkbenchState workbenchState) {
        workbenchState.setSheet(null);
        return Unit.INSTANCE;
    }

    static final Unit TextPageSheet$lambda$8(String str, int i, final WorkbenchState workbenchState, final CreationMode creationMode, final MutableState mutableState, Composer composer, int i2) {
        ComposerKt.sourceInformation(composer, "C15@784L73,15@685L172:TextWritingSheets.kt#ccbhr6");
        boolean z = false;
        if (composer.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(476843823, i2, -1, "com.example.xie.workbench.writing.TextPageSheet.<anonymous> (TextWritingSheets.kt:15)");
            }
            Modifier modifierTestTag = TestTagKt.testTag(Modifier.INSTANCE, "jump_" + str + "_page");
            IntRange intRange = new IntRange(1, i);
            Integer intOrNull = StringsKt.toIntOrNull(TextPageSheet$lambda$1(mutableState));
            if (intOrNull != null && intRange.contains(intOrNull.intValue())) {
                z = true;
            }
            ComposerKt.sourceInformationMarkerStart(composer, -1314583496, "CC(remember):TextWritingSheets.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(workbenchState) | composer.changed(creationMode.ordinal());
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.example.xie.workbench.writing.TextWritingSheetsKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TextWritingSheetsKt.TextPageSheet$lambda$8$lambda$7$lambda$6(workbenchState, creationMode, mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.PrimaryButton("跳转", modifierTestTag, z, null, (Function0) objRememberedValue, composer, 6, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit TextPageSheet$lambda$8$lambda$7$lambda$6(WorkbenchState workbenchState, CreationMode creationMode, final MutableState mutableState) {
        workbenchState.updateDraft(creationMode, new Function1() { // from class: com.example.xie.workbench.writing.TextWritingSheetsKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TextWritingSheetsKt.TextPageSheet$lambda$8$lambda$7$lambda$6$lambda$5(mutableState, (EditorDraft) obj);
            }
        });
        workbenchState.setSheet(null);
        return Unit.INSTANCE;
    }

    static final EditorDraft TextPageSheet$lambda$8$lambda$7$lambda$6$lambda$5(MutableState mutableState, EditorDraft it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.copy((12287 & 1) != 0 ? it.mode : null, (12287 & 2) != 0 ? it.text : null, (12287 & 4) != 0 ? it.parameters : null, (12287 & 8) != 0 ? it.page : Integer.parseInt(TextPageSheet$lambda$1(mutableState)) - 1, (12287 & 16) != 0 ? it.asset : null, (12287 & 32) != 0 ? it.fontChoices : null, (12287 & 64) != 0 ? it.saved : false, (12287 & 128) != 0 ? it.desktopExtensions : null, (12287 & 256) != 0 ? it.writingEffects : null, (12287 & 512) != 0 ? it.baselineOverrides : null, (12287 & 1024) != 0 ? it.fondant : null, (12287 & 2048) != 0 ? it.grid : null, (12287 & 4096) != 0 ? it.note : null, (12287 & 8192) != 0 ? it.lesson : null);
    }

    static final Unit TextPageSheet$lambda$12(String str, final MutableState mutableState, final int i, ColumnScope SheetFrame, Composer composer, int i2) {
        Intrinsics.checkNotNullParameter(SheetFrame, "$this$SheetFrame");
        ComposerKt.sourceInformation(composer, "C16@893L10,16@967L21,16@869L136:TextWritingSheets.kt#ccbhr6");
        if (!composer.shouldExecute((i2 & 17) != 16, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(634965597, i2, -1, "com.example.xie.workbench.writing.TextPageSheet.<anonymous> (TextWritingSheets.kt:16)");
            }
            String strTextPageSheet$lambda$1 = TextPageSheet$lambda$1(mutableState);
            ComposerKt.sourceInformationMarkerStart(composer, 316583783, "CC(remember):TextWritingSheets.kt#9igjgp");
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.example.xie.workbench.writing.TextWritingSheetsKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return TextWritingSheetsKt.TextPageSheet$lambda$12$lambda$10$lambda$9(mutableState, (String) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            OutlinedTextFieldKt.OutlinedTextField(strTextPageSheet$lambda$1, (Function1<? super String, Unit>) objRememberedValue, TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), str + "_page_number"), false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(-706962557, true, new Function2() { // from class: com.example.xie.workbench.writing.TextWritingSheetsKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TextWritingSheetsKt.TextPageSheet$lambda$12$lambda$11(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, composer, 1572912, 12582912, 0, 8257464);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit TextPageSheet$lambda$12$lambda$10$lambda$9(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    static final Unit TextPageSheet$lambda$12$lambda$11(int i, Composer composer, int i2) {
        ComposerKt.sourceInformation(composer, "C16@968L19:TextWritingSheets.kt#ccbhr6");
        if (composer.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-706962557, i2, -1, "com.example.xie.workbench.writing.TextPageSheet.<anonymous>.<anonymous> (TextWritingSheets.kt:16)");
            }
            LocalizedUiKt.m8673UiTextIbK3jfQ("页码 1–" + i, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    public static final void TextWritingCheckSheet(final WorkbenchState state, final CreationMode mode, Composer composer, final int i) {
        int i2;
        List<WritingPage> pages;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(mode, "mode");
        Composer composerStartRestartGroup = composer.startRestartGroup(-657773463);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(TextWritingCheckSheet)N(state,mode)25@1355L18,25@1381L222,25@1604L1149,25@1336L1417:TextWritingSheets.kt#ccbhr6");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(state) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(mode.ordinal()) ? 32 : 16;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-657773463, i2, -1, "com.example.xie.workbench.writing.TextWritingCheckSheet (TextWritingSheets.kt:21)");
            }
            final EditorDraft editorDraft = (EditorDraft) MapsKt.getValue(state.getDrafts(), mode);
            final WorkbenchState.WritingResult writingResult = state.writingResult(editorDraft);
            final PathDocument document = writingResult != null ? writingResult.getDocument() : null;
            final WritingPage writingPage = (document == null || (pages = document.getPages()) == null) ? null : (WritingPage) CollectionsKt.getOrNull(pages, editorDraft.getPage());
            List<PenStroke> strokes = writingPage != null ? writingPage.getStrokes() : null;
            if (strokes == null) {
                strokes = CollectionsKt.emptyList();
            }
            List<PenStroke> list = strokes;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((PenStroke) it.next()).getColor());
            }
            final List listSortedWith = CollectionsKt.sortedWith(CollectionsKt.distinct(arrayList), new Comparator() { // from class: com.example.xie.workbench.writing.TextWritingSheetsKt$TextWritingCheckSheet$$inlined$sortedBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(Integer.valueOf(((NotePenColor) t).ordinal()), Integer.valueOf(((NotePenColor) t2).ordinal()));
                }
            });
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -760094533, "CC(remember):TextWritingSheets.kt#9igjgp");
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(state);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.example.xie.workbench.writing.TextWritingSheetsKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TextWritingSheetsKt.TextWritingCheckSheet$lambda$17$lambda$16(state);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            EditorSheetsKt.SheetFrame("书写前检查", (Function0) objRememberedValue, ComposableLambdaKt.rememberComposableLambda(-1736759700, true, new Function2() { // from class: com.example.xie.workbench.writing.TextWritingSheetsKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TextWritingSheetsKt.TextWritingCheckSheet$lambda$20(state, mode, writingPage, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), false, ComposableLambdaKt.rememberComposableLambda(688183194, true, new Function3() { // from class: com.example.xie.workbench.writing.TextWritingSheetsKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return TextWritingSheetsKt.TextWritingCheckSheet$lambda$25(editorDraft, state, listSortedWith, writingResult, writingPage, mode, document, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 24966, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.writing.TextWritingSheetsKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TextWritingSheetsKt.TextWritingCheckSheet$lambda$26(state, mode, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit TextWritingCheckSheet$lambda$17$lambda$16(WorkbenchState workbenchState) {
        workbenchState.setSheet(null);
        return Unit.INSTANCE;
    }

    static final Unit TextWritingCheckSheet$lambda$20(final WorkbenchState workbenchState, CreationMode creationMode, WritingPage writingPage, Composer composer, int i) {
        boolean z;
        ComposerKt.sourceInformation(composer, "C25@1577L25,25@1382L220:TextWritingSheets.kt#ccbhr6");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1736759700, i, -1, "com.example.xie.workbench.writing.TextWritingCheckSheet.<anonymous> (TextWritingSheets.kt:25)");
            }
            if (workbenchState.getMachine() == null) {
                composer.startReplaceGroup(1716207785);
                ComposerKt.sourceInformation(composer, "25@1436L7");
                ProvidableCompositionLocal<NoteDemoStep> localNoteDemo = NoteDemoControlsKt.getLocalNoteDemo();
                ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume = composer.consume(localNoteDemo);
                ComposerKt.sourceInformationMarkerEnd(composer);
                z = objConsume == null;
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(1662835020);
                composer.endReplaceGroup();
                z = false;
            }
            String str = z ? "继续演示" : "确认书写";
            Modifier.Companion companion = Modifier.INSTANCE;
            String lowerCase = creationMode.name().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            Modifier modifierTestTag = TestTagKt.testTag(companion, "confirm_" + lowerCase + "_check");
            boolean z2 = writingPage != null && workbenchState.canConfirmPath(creationMode);
            ComposerKt.sourceInformationMarkerStart(composer, 1716212741, "CC(remember):TextWritingSheets.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(workbenchState);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.example.xie.workbench.writing.TextWritingSheetsKt$$ExternalSyntheticLambda13
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TextWritingSheetsKt.TextWritingCheckSheet$lambda$20$lambda$19$lambda$18(workbenchState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.PrimaryButton(str, modifierTestTag, z2, null, (Function0) objRememberedValue, composer, 0, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit TextWritingCheckSheet$lambda$20$lambda$19$lambda$18(WorkbenchState workbenchState) {
        workbenchState.continueWriting();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:69:0x040c  */
    static final Unit TextWritingCheckSheet$lambda$25(EditorDraft editorDraft, WorkbenchState workbenchState, List list, WorkbenchState.WritingResult writingResult, WritingPage writingPage, CreationMode creationMode, PathDocument pathDocument, ColumnScope SheetFrame, Composer composer, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(SheetFrame, "$this$SheetFrame");
        ComposerKt.sourceInformation(composer, "C26@1614L55,27@1686L14,27@1678L55,28@1750L11,28@1811L11,28@1871L12,28@1742L185:TextWritingSheets.kt#ccbhr6");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(688183194, i, -1, "com.example.xie.workbench.writing.TextWritingCheckSheet.<anonymous> (TextWritingSheets.kt:26)");
            }
            LocalizedUiKt.m8673UiTextIbK3jfQ("第 " + (editorDraft.getPage() + 1) + " / " + workbenchState.pageCount(editorDraft) + " 页", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composer, 0, 0, 262142);
            LocalizedUiKt.m8673UiTextIbK3jfQ(LocalizedUiKt.uiText("选择字体", composer, 6) + "：" + editorDraft.getFont(), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composer, 0, 12582912, 131070);
            LocalizedUiKt.m8673UiTextIbK3jfQ(LocalizedUiKt.uiText("高", composer, 6) + "：" + EditorScreensKt.measureLabel(editorDraft.getParameters().getHeight()) + " mm · " + LocalizedUiKt.uiText("宽", composer, 6) + "：" + EditorScreensKt.measureLabel(editorDraft.getParameters().getWidth()) + " mm · " + LocalizedUiKt.uiText("行数", composer, 6) + "：" + editorDraft.getParameters().getRows(), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composer, 0, 12582912, 131070);
            Composer composer2 = composer;
            List list2 = list;
            if ((list2 instanceof Collection) && list2.isEmpty()) {
                composer2.startReplaceGroup(1785036488);
                break;
            }
            Iterator it = list2.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (((NotePenColor) it.next()) != NotePenColor.Black) {
                        composer2.startReplaceGroup(1787002229);
                        ComposerKt.sourceInformation(composer2, "30@2028L10,30@1989L52,31@2123L10,31@2054L90");
                        ComposerKt.sourceInformationMarkerStart(composer2, -80900572, "CC(remember):TextWritingSheets.kt#9igjgp");
                        Object objRememberedValue = composer2.rememberedValue();
                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = new Function1() { // from class: com.example.xie.workbench.writing.TextWritingSheetsKt$$ExternalSyntheticLambda12
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return TextWritingSheetsKt.TextWritingCheckSheet$lambda$25$lambda$23$lambda$22((NotePenColor) obj);
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        LocalizedUiKt.m8673UiTextIbK3jfQ("用笔顺序：" + CollectionsKt.joinToString$default(list2, str, null, null, 0, null, (Function1) objRememberedValue, 30, null), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composer, 0, 0, 262142);
                        LocalizedUiKt.m8673UiTextIbK3jfQ("先装" + ((NotePenColor) CollectionsKt.first(list)).getLabel() + "笔。换色时自动停稳，换笔后继续。", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodySmall(), false, composer, 0, 0, 196606);
                        composer2 = composer;
                        break;
                    }
                } else {
                    composer2.startReplaceGroup(1785036488);
                    break;
                }
            }
            composer2.endReplaceGroup();
            if ((writingResult != null ? writingResult.getError() : null) != null) {
                composer2.startReplaceGroup(-80895508);
                ComposerKt.sourceInformation(composer2, "33@2186L18");
                LocalizedUiKt.m8673UiTextIbK3jfQ(writingResult.getError(), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composer, 0, 0, 262142);
                composer2 = composer;
            } else {
                composer2.startReplaceGroup(1785036488);
            }
            composer2.endReplaceGroup();
            if ((writingPage != null ? writingPage.getValidationError() : null) != null) {
                composer2.startReplaceGroup(-80893644);
                ComposerKt.sourceInformation(composer2, "34@2244L26");
                LocalizedUiKt.m8673UiTextIbK3jfQ(writingPage.getValidationError(), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composer, 0, 0, 262142);
                composer2 = composer;
            } else {
                composer2.startReplaceGroup(1785036488);
            }
            composer2.endReplaceGroup();
            if (creationMode.isPageEditor()) {
                composer2.startReplaceGroup(-80891394);
                ComposerKt.sourceInformation(composer2, "");
                List<WritingPage> pages = pathDocument != null ? pathDocument.getPages() : null;
                if (pages == null) {
                    composer2.startReplaceGroup(1787334083);
                } else {
                    composer2.startReplaceGroup(1787334084);
                    ComposerKt.sourceInformation(composer2, "");
                    int i3 = 0;
                    for (Object obj : pages) {
                        int i4 = i3 + 1;
                        if (i3 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        WritingPage writingPage2 = (WritingPage) obj;
                        if (i3 == editorDraft.getPage() || writingPage2.getValidationError() == null) {
                            i2 = i4;
                            composer2.startReplaceGroup(1300697465);
                        } else {
                            composer2.startReplaceGroup(-1759081298);
                            ComposerKt.sourceInformation(composer2, "35@2374L37");
                            i2 = i4;
                            LocalizedUiKt.m8673UiTextIbK3jfQ("第" + i4 + "页：" + writingPage2.getValidationError(), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composer, 0, 0, 262142);
                            composer2 = composer;
                        }
                        composer2.endReplaceGroup();
                        i3 = i2;
                    }
                }
                composer2.endReplaceGroup();
            } else {
                composer2.startReplaceGroup(1785036488);
            }
            composer2.endReplaceGroup();
            if (pathDocument != null) {
                composer2.startReplaceGroup(1785036488);
            } else if ((writingResult != null ? writingResult.getError() : null) == null) {
                composer2.startReplaceGroup(-80886903);
                ComposerKt.sourceInformation(composer2, "36@2455L15");
                LocalizedUiKt.m8673UiTextIbK3jfQ("正在生成路径…", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composer, 6, 0, 262142);
                composer2 = composer;
            } else {
                composer2.startReplaceGroup(1785036488);
            }
            composer2.endReplaceGroup();
            if (editorDraft.getParameters().getOutputBorders() && CollectionsKt.listOf((Object[]) new CreationMode[]{CreationMode.NOTE, CreationMode.GRID, CreationMode.LESSON, CreationMode.TABLE}).contains(creationMode)) {
                composer2.startReplaceGroup(-80881573);
                ComposerKt.sourceInformation(composer2, "38@2618L129");
                Modifier.Companion companion = Modifier.INSTANCE;
                String lowerCase = creationMode.name().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                LocalizedUiKt.m8673UiTextIbK3jfQ("注意：本次书写将同时绘制格线", TestTagKt.testTag(companion, lowerCase + "_border_warning"), CloudColors.INSTANCE.m8565getRed0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composer, 390, 0, 262136);
                composer2 = composer;
            } else {
                composer2.startReplaceGroup(1785036488);
            }
            composer2.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final CharSequence TextWritingCheckSheet$lambda$25$lambda$23$lambda$22(NotePenColor it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getLabel();
    }
}
