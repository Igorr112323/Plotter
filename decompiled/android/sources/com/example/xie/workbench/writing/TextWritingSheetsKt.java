package com.example.xie.workbench.writing;

import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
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
import com.example.xie.workbench.ComponentsKt;
import com.example.xie.workbench.CreationMode;
import com.example.xie.workbench.EditorDraft;
import com.example.xie.workbench.EditorSheetsKt;
import com.example.xie.workbench.NoteDemoControlsKt;
import com.example.xie.workbench.NoteDemoStep;
import com.example.xie.workbench.WorkbenchState;
import com.example.xie.workbench.localization.LocalizedUiKt;
import java.util.ArrayList;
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

/* compiled from: TextWritingSheets.kt */
@Metadata(m443d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\u001a\u001d\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0007¢\u0006\u0002\u0010\u0006\u001a\u001d\u0010\u0007\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0007¢\u0006\u0002\u0010\u0006¨\u0006\b²\u0006\n\u0010\t\u001a\u00020\nX\u008a\u008e\u0002"}, m444d2 = {"TextPageSheet", "", "state", "Lcom/example/xie/workbench/WorkbenchState;", "mode", "Lcom/example/xie/workbench/CreationMode;", "(Lcom/example/xie/workbench/WorkbenchState;Lcom/example/xie/workbench/CreationMode;Landroidx/compose/runtime/Composer;I)V", "TextWritingCheckSheet", "app", "value", ""}, m445k = 2, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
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
        Composer startRestartGroup = composer.startRestartGroup(160195116);
        ComposerKt.sourceInformation(startRestartGroup, "C(TextPageSheet)N(state,mode)14@584L51,15@658L18,15@684L174,15@859L152,15@640L371:TextWritingSheets.kt#ccbhr6");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(state) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changed(mode.ordinal()) ? 32 : 16;
        }
        if (!startRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(160195116, i2, -1, "com.example.xie.workbench.writing.TextPageSheet (TextWritingSheets.kt:12)");
            }
            EditorDraft editorDraft = (EditorDraft) MapsKt.getValue(state.getDrafts(), mode);
            final int pageCount = state.pageCount(editorDraft);
            final String lowerCase = mode.name().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -671309825, "CC(remember):TextWritingSheets.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(String.valueOf(editorDraft.getPage() + 1), null, 2, null);
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            final MutableState mutableState = (MutableState) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -671307490, "CC(remember):TextWritingSheets.kt#9igjgp");
            boolean changedInstance = startRestartGroup.changedInstance(state);
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (changedInstance || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.example.xie.workbench.writing.TextWritingSheetsKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TextWritingSheetsKt.TextPageSheet$lambda$4$lambda$3(WorkbenchState.this);
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            EditorSheetsKt.SheetFrame("跳转页面", (Function0) rememberedValue2, ComposableLambdaKt.rememberComposableLambda(476843823, true, new Function2() { // from class: com.example.xie.workbench.writing.TextWritingSheetsKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TextWritingSheetsKt.TextPageSheet$lambda$8(lowerCase, pageCount, state, mode, mutableState, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, startRestartGroup, 54), false, ComposableLambdaKt.rememberComposableLambda(634965597, true, new Function3() { // from class: com.example.xie.workbench.writing.TextWritingSheetsKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return TextWritingSheetsKt.TextPageSheet$lambda$12(lowerCase, mutableState, pageCount, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, startRestartGroup, 54), startRestartGroup, 24966, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.writing.TextWritingSheetsKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TextWritingSheetsKt.TextPageSheet$lambda$13(WorkbenchState.this, mode, i, (Composer) obj, ((Integer) obj2).intValue());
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
            Modifier testTag = TestTagKt.testTag(Modifier.INSTANCE, "jump_" + str + "_page");
            IntRange intRange = new IntRange(1, i);
            Integer intOrNull = StringsKt.toIntOrNull(TextPageSheet$lambda$1(mutableState));
            if (intOrNull != null && intRange.contains(intOrNull.intValue())) {
                z = true;
            }
            ComposerKt.sourceInformationMarkerStart(composer, -1314583496, "CC(remember):TextWritingSheets.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(workbenchState) | composer.changed(creationMode.ordinal());
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.example.xie.workbench.writing.TextWritingSheetsKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TextWritingSheetsKt.TextPageSheet$lambda$8$lambda$7$lambda$6(WorkbenchState.this, creationMode, mutableState);
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.PrimaryButton("跳转", testTag, z, null, (Function0) rememberedValue, composer, 6, 8);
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
                return TextWritingSheetsKt.TextPageSheet$lambda$8$lambda$7$lambda$6$lambda$5(MutableState.this, (EditorDraft) obj);
            }
        });
        workbenchState.setSheet(null);
        return Unit.INSTANCE;
    }

    static final EditorDraft TextPageSheet$lambda$8$lambda$7$lambda$6$lambda$5(MutableState mutableState, EditorDraft it) {
        EditorDraft copy;
        Intrinsics.checkNotNullParameter(it, "it");
        copy = it.copy((r29 & 1) != 0 ? it.mode : null, (r29 & 2) != 0 ? it.text : null, (r29 & 4) != 0 ? it.parameters : null, (r29 & 8) != 0 ? it.page : Integer.parseInt(TextPageSheet$lambda$1(mutableState)) - 1, (r29 & 16) != 0 ? it.asset : null, (r29 & 32) != 0 ? it.fontChoices : null, (r29 & 64) != 0 ? it.saved : false, (r29 & 128) != 0 ? it.desktopExtensions : null, (r29 & 256) != 0 ? it.writingEffects : null, (r29 & 512) != 0 ? it.baselineOverrides : null, (r29 & 1024) != 0 ? it.fondant : null, (r29 & 2048) != 0 ? it.grid : null, (r29 & 4096) != 0 ? it.note : null, (r29 & 8192) != 0 ? it.lesson : null);
        return copy;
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
            String TextPageSheet$lambda$1 = TextPageSheet$lambda$1(mutableState);
            ComposerKt.sourceInformationMarkerStart(composer, 316583783, "CC(remember):TextWritingSheets.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.example.xie.workbench.writing.TextWritingSheetsKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return TextWritingSheetsKt.TextPageSheet$lambda$12$lambda$10$lambda$9(MutableState.this, (String) obj);
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            OutlinedTextFieldKt.OutlinedTextField(TextPageSheet$lambda$1, (Function1<? super String, Unit>) rememberedValue, TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), str + "_page_number"), false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(-706962557, true, new Function2() { // from class: com.example.xie.workbench.writing.TextWritingSheetsKt$$ExternalSyntheticLambda7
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
        Composer startRestartGroup = composer.startRestartGroup(-657773463);
        ComposerKt.sourceInformation(startRestartGroup, "C(TextWritingCheckSheet)N(state,mode)25@1355L18,25@1381L222,25@1604L1149,25@1336L1417:TextWritingSheets.kt#ccbhr6");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(state) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changed(mode.ordinal()) ? 32 : 16;
        }
        if (!startRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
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
            final List sortedWith = CollectionsKt.sortedWith(CollectionsKt.distinct(arrayList), new Comparator() { // from class: com.example.xie.workbench.writing.TextWritingSheetsKt$TextWritingCheckSheet$$inlined$sortedBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(Integer.valueOf(((NotePenColor) t).ordinal()), Integer.valueOf(((NotePenColor) t2).ordinal()));
                }
            });
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -760094533, "CC(remember):TextWritingSheets.kt#9igjgp");
            boolean changedInstance = startRestartGroup.changedInstance(state);
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.example.xie.workbench.writing.TextWritingSheetsKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TextWritingSheetsKt.TextWritingCheckSheet$lambda$17$lambda$16(WorkbenchState.this);
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            EditorSheetsKt.SheetFrame("书写前检查", (Function0) rememberedValue, ComposableLambdaKt.rememberComposableLambda(-1736759700, true, new Function2() { // from class: com.example.xie.workbench.writing.TextWritingSheetsKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TextWritingSheetsKt.TextWritingCheckSheet$lambda$20(WorkbenchState.this, mode, writingPage, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, startRestartGroup, 54), false, ComposableLambdaKt.rememberComposableLambda(688183194, true, new Function3() { // from class: com.example.xie.workbench.writing.TextWritingSheetsKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return TextWritingSheetsKt.TextWritingCheckSheet$lambda$25(EditorDraft.this, state, sortedWith, writingResult, writingPage, mode, document, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, startRestartGroup, 54), startRestartGroup, 24966, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.writing.TextWritingSheetsKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TextWritingSheetsKt.TextWritingCheckSheet$lambda$26(WorkbenchState.this, mode, i, (Composer) obj, ((Integer) obj2).intValue());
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
                Object consume = composer.consume(localNoteDemo);
                ComposerKt.sourceInformationMarkerEnd(composer);
                z = consume == null;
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
            Modifier testTag = TestTagKt.testTag(companion, "confirm_" + lowerCase + "_check");
            boolean z2 = writingPage != null && workbenchState.canConfirmPath(creationMode);
            ComposerKt.sourceInformationMarkerStart(composer, 1716212741, "CC(remember):TextWritingSheets.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(workbenchState);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.example.xie.workbench.writing.TextWritingSheetsKt$$ExternalSyntheticLambda13
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TextWritingSheetsKt.TextWritingCheckSheet$lambda$20$lambda$19$lambda$18(WorkbenchState.this);
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.PrimaryButton(str, testTag, z2, null, (Function0) rememberedValue, composer, 0, 8);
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

    /* JADX WARN: Removed duplicated region for block: B:16:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x02f3  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x03cc  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x041f  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x04b5  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x03c1  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x02e4  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0259  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static final kotlin.Unit TextWritingCheckSheet$lambda$25(com.example.xie.workbench.EditorDraft r31, com.example.xie.workbench.WorkbenchState r32, java.util.List r33, com.example.xie.workbench.WorkbenchState.WritingResult r34, com.example.xie.workbench.writing.WritingPage r35, com.example.xie.workbench.CreationMode r36, com.example.xie.workbench.writing.PathDocument r37, androidx.compose.foundation.layout.ColumnScope r38, androidx.compose.runtime.Composer r39, int r40) {
        /*
            Method dump skipped, instructions count: 1215
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.writing.TextWritingSheetsKt.TextWritingCheckSheet$lambda$25(com.example.xie.workbench.EditorDraft, com.example.xie.workbench.WorkbenchState, java.util.List, com.example.xie.workbench.WorkbenchState$WritingResult, com.example.xie.workbench.writing.WritingPage, com.example.xie.workbench.CreationMode, com.example.xie.workbench.writing.PathDocument, androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    static final CharSequence TextWritingCheckSheet$lambda$25$lambda$23$lambda$22(NotePenColor it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getLabel();
    }
}
