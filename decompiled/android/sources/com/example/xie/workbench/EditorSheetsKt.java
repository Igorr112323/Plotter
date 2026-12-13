package com.example.xie.workbench;

import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.gestures.BringIntoViewSpec;
import androidx.compose.foundation.gestures.BringIntoViewSpec_androidKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsetsPadding_androidKt;
import androidx.compose.foundation.layout.WindowInsets_androidKt;
import androidx.compose.foundation.selection.ToggleableKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material3.AndroidAlertDialog_androidKt;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.CheckboxKt;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.OutlinedTextFieldKt;
import androidx.compose.material3.TextFieldColors;
import androidx.compose.p000ui.Alignment;
import androidx.compose.p000ui.ComposedModifierKt;
import androidx.compose.p000ui.Modifier;
import androidx.compose.p000ui.focus.FocusRequester;
import androidx.compose.p000ui.focus.FocusRequesterModifierKt;
import androidx.compose.p000ui.graphics.Shape;
import androidx.compose.p000ui.layout.MeasurePolicy;
import androidx.compose.p000ui.node.ComposeUiNode;
import androidx.compose.p000ui.platform.CompositionLocalsKt;
import androidx.compose.p000ui.platform.TestTagKt;
import androidx.compose.p000ui.platform.WindowInfo;
import androidx.compose.p000ui.semantics.Role;
import androidx.compose.p000ui.semantics.SemanticsModifierKt;
import androidx.compose.p000ui.semantics.SemanticsPropertiesKt;
import androidx.compose.p000ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.p000ui.text.TextStyle;
import androidx.compose.p000ui.text.input.KeyboardType;
import androidx.compose.p000ui.text.input.PlatformImeOptions;
import androidx.compose.p000ui.text.input.VisualTransformation;
import androidx.compose.p000ui.text.intl.LocaleList;
import androidx.compose.p000ui.unit.C0747Dp;
import androidx.compose.p000ui.unit.Density;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.example.xie.p003ui.theme.CloudColors;
import com.example.xie.workbench.WorkbenchState;
import com.example.xie.workbench.lesson.LessonDocumentKt;
import com.example.xie.workbench.lesson.LessonElement;
import com.example.xie.workbench.localization.LocalizedUiKt;
import com.example.xie.workbench.localization.UiRuntime;
import com.example.xie.workbench.machine.MachineConnectionState;
import com.example.xie.workbench.machine.MotionController;
import com.example.xie.workbench.writing.GridFormattingKt;
import com.example.xie.workbench.writing.NoteBackgroundKt;
import com.example.xie.workbench.writing.NoteFormatting;
import com.example.xie.workbench.writing.NoteFormulaMode;
import com.example.xie.workbench.writing.NoteTextStyle;
import com.example.xie.workbench.writing.PathDocument;
import com.example.xie.workbench.writing.PathPreviewKt;
import com.example.xie.workbench.writing.TextImportActionsKt;
import com.example.xie.workbench.writing.TrialWritePolicy;
import com.example.xie.workbench.writing.WritingEffects;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.IntRange;
import kotlin.reflect.KFunction;
import kotlin.text.StringsKt;
import org.bouncycastle.asn1.cmc.BodyPartID;
import org.bouncycastle.i18n.MessageBundle;
import org.bouncycastle.i18n.TextBundle;
import org.bouncycastle.pqc.crypto.crystals.kyber.KyberEngine;
import org.opencv.videoio.Videoio;

/* compiled from: EditorSheets.kt */
@Metadata(m443d1 = {"\u0000t\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u001ab\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u0015\b\u0002\u0010\u0006\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0005¢\u0006\u0002\b\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\u001c\u0010\n\u001a\u0018\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00010\u000b¢\u0006\u0002\b\u0007¢\u0006\u0002\b\rH\u0007¢\u0006\u0002\u0010\u000e\u001a%\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u00112\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007¢\u0006\u0002\u0010\u0013\u001a\u001d\u0010\u0014\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0016H\u0001¢\u0006\u0002\u0010\u0017\u001ay\u0010\u0018\u001a\u00020\u00012\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010\u001c\u001a\u00020\u001d2\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u001f2\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u001f2\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\"0\u001f2\u0018\u0010#\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010$H\u0003¢\u0006\u0002\u0010%\u001a\u001d\u0010&\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0016H\u0001¢\u0006\u0002\u0010\u0017\u001a)\u0010'\u001a\u00020\u00012\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0003¢\u0006\u0002\u0010*\u001a\u0015\u0010+\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u0011H\u0003¢\u0006\u0002\u0010,\u001a\u0015\u0010-\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u0011H\u0003¢\u0006\u0002\u0010,\u001a\u0015\u0010.\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u0011H\u0003¢\u0006\u0002\u0010,\u001a\u0015\u0010/\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u0011H\u0003¢\u0006\u0002\u0010,¨\u00060²\u0006\u0016\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u001fX\u008a\u008e\u0002²\u0006\n\u00101\u001a\u00020\tX\u008a\u008e\u0002²\u0006\n\u00102\u001a\u00020\tX\u008a\u008e\u0002²\u0006\n\u00103\u001a\u000204X\u008a\u008e\u0002²\u0006\n\u00105\u001a\u00020\tX\u008a\u008e\u0002²\u0006\n\u00106\u001a\u00020\u0003X\u008a\u008e\u0002²\u0006\n\u00107\u001a\u00020\u0003X\u008a\u008e\u0002²\u0006\n\u00102\u001a\u00020\tX\u008a\u008e\u0002²\u0006\n\u00108\u001a\u000209X\u008a\u008e\u0002²\u0006\n\u0010:\u001a\u00020\u0003X\u008a\u008e\u0002"}, m444d2 = {"SheetFrame", "", MessageBundle.TITLE_ENTRY, "", "onDismiss", "Lkotlin/Function0;", "footer", "Landroidx/compose/runtime/Composable;", "keepFooterFixed", "", "content", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/ColumnScope;", "Lkotlin/ExtensionFunctionType;", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;ZLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "WorkbenchSheets", "state", "Lcom/example/xie/workbench/WorkbenchState;", "onImportFont", "(Lcom/example/xie/workbench/WorkbenchState;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "ParameterSheet", "mode", "Lcom/example/xie/workbench/CreationMode;", "(Lcom/example/xie/workbench/WorkbenchState;Lcom/example/xie/workbench/CreationMode;Landroidx/compose/runtime/Composer;I)V", "ParameterFieldRows", "fields", "", "Lcom/example/xie/workbench/ParameterField;", "columns", "", "entries", "", "errors", "focus", "Landroidx/compose/ui/focus/FocusRequester;", "onChange", "Lkotlin/Function2;", "(Ljava/util/List;ILjava/util/Map;Ljava/util/Map;Ljava/util/Map;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "TextInputSheet", "DiscardDialog", "onCancel", "onDiscard", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "WritingSetupSheet", "(Lcom/example/xie/workbench/WorkbenchState;Landroidx/compose/runtime/Composer;I)V", "ConfirmationSheet", "TrialConfirmationSheet", "CharacterSelectionSheet", "app", "submitted", "discard", "ratio", "", "fixedLines", "lineInput", TextBundle.TEXT_ENTRY, "formulaMode", "Lcom/example/xie/workbench/writing/NoteFormulaMode;", "value"}, m445k = 2, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class EditorSheetsKt {
    static final Unit CharacterSelectionSheet$lambda$205(WorkbenchState workbenchState, int i, Composer composer, int i2) {
        CharacterSelectionSheet(workbenchState, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit ConfirmationSheet$lambda$179(WorkbenchState workbenchState, int i, Composer composer, int i2) {
        ConfirmationSheet(workbenchState, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit DiscardDialog$lambda$159(Function0 function0, Function0 function02, int i, Composer composer, int i2) {
        DiscardDialog(function0, function02, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit ParameterFieldRows$lambda$100(List list, int i, Map map, Map map2, Map map3, Function2 function2, int i2, Composer composer, int i3) {
        ParameterFieldRows(list, i, map, map2, map3, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    static final Unit ParameterSheet$lambda$94(WorkbenchState workbenchState, CreationMode creationMode, int i, Composer composer, int i2) {
        ParameterSheet(workbenchState, creationMode, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit SheetFrame$lambda$10(String str, Function0 function0, Function2 function2, boolean z, Function3 function3, int i, int i2, Composer composer, int i3) {
        SheetFrame(str, function0, function2, z, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit TextInputSheet$lambda$156(WorkbenchState workbenchState, CreationMode creationMode, int i, Composer composer, int i2) {
        TextInputSheet(workbenchState, creationMode, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit TrialConfirmationSheet$lambda$191(WorkbenchState workbenchState, int i, Composer composer, int i2) {
        TrialConfirmationSheet(workbenchState, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit WorkbenchSheets$lambda$13(WorkbenchState workbenchState, Function0 function0, int i, int i2, Composer composer, int i3) {
        WorkbenchSheets(workbenchState, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit WritingSetupSheet$lambda$160(WorkbenchState workbenchState, int i, Composer composer, int i2) {
        WritingSetupSheet(workbenchState, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit WritingSetupSheet$lambda$167(WorkbenchState workbenchState, int i, Composer composer, int i2) {
        WritingSetupSheet(workbenchState, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:49:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void SheetFrame(final java.lang.String r14, final kotlin.jvm.functions.Function0<kotlin.Unit> r15, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r16, boolean r17, final kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.ColumnScope, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r18, androidx.compose.runtime.Composer r19, final int r20, final int r21) {
        /*
            Method dump skipped, instructions count: 250
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.EditorSheetsKt.SheetFrame(java.lang.String, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function2, boolean, kotlin.jvm.functions.Function3, androidx.compose.runtime.Composer, int, int):void");
    }

    static final Unit SheetFrame$lambda$9(boolean z, final Function2 function2, Function0 function0, final String str, final Function3 function3, ColumnScope WorkbenchModalSheet, Composer composer, int i) {
        boolean z2;
        EditorSheetsKt$SheetFrame$1$bringIntoViewSpec$1$1 editorSheetsKt$SheetFrame$1$bringIntoViewSpec$1$1;
        Intrinsics.checkNotNullParameter(WorkbenchModalSheet, "$this$WorkbenchModalSheet");
        ComposerKt.sourceInformation(composer, "C105@7059L7,106@7102L7,122@8209L1413:EditorSheets.kt#o00eoc");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-165894981, i, -1, "com.example.xie.workbench.SheetFrame.<anonymous> (EditorSheets.kt:105)");
            }
            ProvidableCompositionLocal<NoteDemoStep> localNoteDemo = NoteDemoControlsKt.getLocalNoteDemo();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = composer.consume(localNoteDemo);
            ComposerKt.sourceInformationMarkerEnd(composer);
            NoteDemoStep noteDemoStep = (NoteDemoStep) consume;
            ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume2 = composer.consume(localDensity);
            ComposerKt.sourceInformationMarkerEnd(composer);
            Density density = (Density) consume2;
            composer.startReplaceGroup(-511283104);
            ComposerKt.sourceInformation(composer, "*107@7169L7");
            ProvidableCompositionLocal<WindowInfo> localWindowInfo = CompositionLocalsKt.getLocalWindowInfo();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume3 = composer.consume(localWindowInfo);
            ComposerKt.sourceInformationMarkerEnd(composer);
            final float mo1031toDpu2uoSUM = density.mo1031toDpu2uoSUM((int) (((WindowInfo) consume3).mo7315getContainerSizeYbymL2g() & BodyPartID.bodyIdMax));
            composer.endReplaceGroup();
            float m8149constructorimpl = C0747Dp.m8149constructorimpl(0.84f * mo1031toDpu2uoSUM);
            boolean z3 = (noteDemoStep != null ? noteDemoStep.getScene() : null) == NoteDemoScene.INPUT;
            if (z || z3) {
                composer.startReplaceGroup(1330497321);
                composer.endReplaceGroup();
                z2 = false;
            } else {
                composer.startReplaceGroup(-511270100);
                ComposerKt.sourceInformation(composer, "*113@7587L3");
                boolean z4 = C0747Dp.m8148compareTo0680j_4(C0747Dp.m8149constructorimpl(mo1031toDpu2uoSUM - density.mo1031toDpu2uoSUM(WindowInsets_androidKt.getIme(WindowInsets.INSTANCE, composer, 6).getBottom(density))), C0747Dp.m8149constructorimpl(320.0f)) < 0;
                composer.endReplaceGroup();
                z2 = z4;
            }
            Modifier m1481heightInVpY3zN4$default = (noteDemoStep == null || noteDemoStep.getScene() == NoteDemoScene.CHECK) ? SizeKt.m1481heightInVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, m8149constructorimpl, 1, null) : SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            final boolean contains = CollectionsKt.contains(CollectionsKt.listOf((Object[]) new String[]{"note_advanced_pages_0_173", "grid_spacing"}), noteDemoStep != null ? noteDemoStep.getId() : null);
            if (contains) {
                composer.startReplaceGroup(1330929900);
                ComposerKt.sourceInformation(composer, "117@7977L187");
                ComposerKt.sourceInformationMarkerStart(composer, -511256106, "CC(remember):EditorSheets.kt#9igjgp");
                Object rememberedValue = composer.rememberedValue();
                if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new BringIntoViewSpec() { // from class: com.example.xie.workbench.EditorSheetsKt$SheetFrame$1$bringIntoViewSpec$1$1
                        @Override // androidx.compose.foundation.gestures.BringIntoViewSpec
                        public float calculateScrollDistance(float offset, float size, float containerSize) {
                            return offset;
                        }

                        @Override // androidx.compose.foundation.gestures.BringIntoViewSpec
                        @Deprecated(message = "Animation spec customization is no longer supported.")
                        public AnimationSpec<Float> getScrollAnimationSpec() {
                            return super.getScrollAnimationSpec();
                        }
                    };
                    composer.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endReplaceGroup();
                editorSheetsKt$SheetFrame$1$bringIntoViewSpec$1$1 = (EditorSheetsKt$SheetFrame$1$bringIntoViewSpec$1$1) rememberedValue;
            } else {
                composer.startReplaceGroup(-511249374);
                ComposerKt.sourceInformation(composer, "121@8193L7");
                ProvidableCompositionLocal<BringIntoViewSpec> localBringIntoViewSpec = BringIntoViewSpec_androidKt.getLocalBringIntoViewSpec();
                ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object consume4 = composer.consume(localBringIntoViewSpec);
                ComposerKt.sourceInformationMarkerEnd(composer);
                editorSheetsKt$SheetFrame$1$bringIntoViewSpec$1$1 = (BringIntoViewSpec) consume4;
                composer.endReplaceGroup();
            }
            BringIntoViewSpec bringIntoViewSpec = editorSheetsKt$SheetFrame$1$bringIntoViewSpec$1$1;
            Modifier imePadding = WindowInsetsPadding_androidKt.imePadding(m1481heightInVpY3zN4$default);
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, imePadding);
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
            Composer m4636constructorimpl = Updater.m4636constructorimpl(composer);
            Updater.m4644setimpl(m4636constructorimpl, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(m4636constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(m4636constructorimpl, Integer.valueOf(hashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(m4636constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(m4636constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            final ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -461043696, "C123@8254L389,129@8732L740,129@8656L816:EditorSheets.kt#o00eoc");
            Modifier m1449paddingVpY3zN4$default = PaddingKt.m1449paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), C0747Dp.m8149constructorimpl(12.0f), 0.0f, 2, null);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer, 48);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer, m1449paddingVpY3zN4$default);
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
            Composer m4636constructorimpl2 = Updater.m4636constructorimpl(composer);
            Updater.m4644setimpl(m4636constructorimpl2, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(m4636constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(m4636constructorimpl2, Integer.valueOf(hashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(m4636constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(m4636constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 1816063750, "C124@8408L26,124@8436L99,124@8377L158,127@8607L10,127@8552L77:EditorSheets.kt#o00eoc");
            IconButtonKt.IconButton(function0, NoteDemoControlsKt.noteDemoTarget(Modifier.INSTANCE, "关闭" + str, composer, 6), false, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1713101501, true, new Function2() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda45
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return EditorSheetsKt.SheetFrame$lambda$9$lambda$8$lambda$4$lambda$3(str, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), composer, 1572864, 60);
            LocalizedUiKt.m8673UiTextIbK3jfQ(str, RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getTitleLarge(), false, composer, 0, 0, 196604);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            final boolean z5 = z3;
            final boolean z6 = z2;
            CompositionLocalKt.CompositionLocalProvider(BringIntoViewSpec_androidKt.getLocalBringIntoViewSpec().provides(bringIntoViewSpec), ComposableLambdaKt.rememberComposableLambda(-214885435, true, new Function2() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda46
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return EditorSheetsKt.SheetFrame$lambda$9$lambda$8$lambda$6(contains, columnScopeInstance, z6, z5, function3, function2, mo1031toDpu2uoSUM, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), composer, ProvidedValue.$stable | 48);
            if (function2 == null || z6) {
                composer.startReplaceGroup(-469274755);
            } else {
                composer.startReplaceGroup(400809020);
                ComposerKt.sourceInformation(composer, "140@9525L87");
                Modifier m1448paddingVpY3zN4 = PaddingKt.m1448paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), C0747Dp.m8149constructorimpl(18.0f), C0747Dp.m8149constructorimpl(12.0f));
                ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int hashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
                CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
                Modifier materializeModifier3 = ComposedModifierKt.materializeModifier(composer, m1448paddingVpY3zN4);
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
                Composer m4636constructorimpl3 = Updater.m4636constructorimpl(composer);
                Updater.m4644setimpl(m4636constructorimpl3, maybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4644setimpl(m4636constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4640initimpl(m4636constructorimpl3, Integer.valueOf(hashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4642reconcileimpl(m4636constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4644setimpl(m4636constructorimpl3, materializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer, -248288841, "C140@9602L8:EditorSheets.kt#o00eoc");
                function2.invoke(composer, 0);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
            }
            composer.endReplaceGroup();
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

    static final Unit SheetFrame$lambda$9$lambda$8$lambda$4$lambda$3(String str, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C125@8458L59:EditorSheets.kt#o00eoc");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1713101501, i, -1, "com.example.xie.workbench.SheetFrame.<anonymous>.<anonymous>.<anonymous>.<anonymous> (EditorSheets.kt:125)");
            }
            ComponentsKt.m8572Symbolcf5BqRc(Glyph.CLOSE, null, CloudColors.INSTANCE.m8557getInk0d7_KjU(), "关闭" + str, composer, 390, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit SheetFrame$lambda$9$lambda$8$lambda$6(boolean z, ColumnScope columnScope, boolean z2, boolean z3, Function3 function3, Function2 function2, float f, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C131@8947L21,131@8873L585:EditorSheets.kt#o00eoc");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-214885435, i, -1, "com.example.xie.workbench.SheetFrame.<anonymous>.<anonymous>.<anonymous> (EditorSheets.kt:130)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            if (z) {
                companion = TestTagKt.testTag(companion, "note_demo_parameter_viewport");
            }
            Modifier m1448paddingVpY3zN4 = PaddingKt.m1448paddingVpY3zN4(ScrollKt.verticalScroll$default(columnScope.weight(Modifier.INSTANCE, 1.0f, false).then(companion), ScrollKt.rememberScrollState(0, composer, 0, 1), false, null, false, 14, null), C0747Dp.m8149constructorimpl(18.0f), C0747Dp.m8149constructorimpl((z2 || z3) ? 8.0f : 18.0f));
            Arrangement.HorizontalOrVertical m1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C0747Dp.m8149constructorimpl(14.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(m1317spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer, 6);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, m1448paddingVpY3zN4);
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
            Composer m4636constructorimpl = Updater.m4636constructorimpl(composer);
            Updater.m4644setimpl(m4636constructorimpl, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(m4636constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(m4636constructorimpl, Integer.valueOf(hashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(m4636constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(m4636constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -185259797, "C134@9175L9:EditorSheets.kt#o00eoc");
            function3.invoke(columnScopeInstance, composer, 6);
            if (z2) {
                composer.startReplaceGroup(-1529995145);
                ComposerKt.sourceInformation(composer, "");
                if (function2 == null) {
                    composer.startReplaceGroup(-185209238);
                } else {
                    composer.startReplaceGroup(-1529995145);
                    ComposerKt.sourceInformation(composer, "135@9234L8");
                    function2.invoke(composer, 0);
                }
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-194370605);
            }
            composer.endReplaceGroup();
            if (z) {
                composer.startReplaceGroup(-1529989708);
                ComposerKt.sourceInformation(composer, "137@9403L37");
                SpacerKt.Spacer(SizeKt.m1479height3ABfNKs(Modifier.INSTANCE, f), composer, 0);
            } else {
                composer.startReplaceGroup(-194370605);
            }
            composer.endReplaceGroup();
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

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x031b, code lost:
    
        if (r9.equals("lessonAdd") == false) goto L169;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x046e, code lost:
    
        r4.startReplaceGroup(-1244390328);
        androidx.compose.runtime.ComposerKt.sourceInformation(r4, "151@10050L68");
        com.example.xie.workbench.lesson.LessonSheetsKt.LessonAddSheet(r8, kotlin.jvm.internal.Intrinsics.areEqual(r8.getSheet(), "lessonAppend"), r4, r10 & 14, 0);
        r4.endReplaceGroup();
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x046b, code lost:
    
        if (r9.equals("lessonAppend") == false) goto L169;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:32:0x04b7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void WorkbenchSheets(final com.example.xie.workbench.WorkbenchState r8, final kotlin.jvm.functions.Function0<kotlin.Unit> r9, androidx.compose.runtime.Composer r10, final int r11, final int r12) {
        /*
            Method dump skipped, instructions count: 1344
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.EditorSheetsKt.WorkbenchSheets(com.example.xie.workbench.WorkbenchState, kotlin.jvm.functions.Function0, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:69:0x01f6, code lost:
    
        if (r2 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) goto L79;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void ParameterSheet(final com.example.xie.workbench.WorkbenchState r24, final com.example.xie.workbench.CreationMode r25, androidx.compose.runtime.Composer r26, final int r27) {
        /*
            Method dump skipped, instructions count: 869
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.EditorSheetsKt.ParameterSheet(com.example.xie.workbench.WorkbenchState, com.example.xie.workbench.CreationMode, androidx.compose.runtime.Composer, int):void");
    }

    private static final Map<String, String> ParameterSheet$lambda$17(MutableState<Map<String, String>> mutableState) {
        return mutableState.getValue();
    }

    private static final boolean ParameterSheet$lambda$21(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void ParameterSheet$lambda$22(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean ParameterSheet$lambda$25(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void ParameterSheet$lambda$26(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final float ParameterSheet$lambda$29(MutableFloatState mutableFloatState) {
        return mutableFloatState.getFloatValue();
    }

    private static final void ParameterSheet$save(final CreationMode creationMode, WorkbenchState workbenchState, Map<String, FocusRequester> map, MutableState<Boolean> mutableState, final MutableState<Map<String, String>> mutableState2, final PageParameters pageParameters, List<ParameterField> list) {
        Object obj;
        String str;
        ParameterSheet$lambda$22(mutableState, true);
        Map<String, String> errors = ParameterForm.INSTANCE.errors(ParameterSheet$lambda$17(mutableState2), creationMode);
        workbenchState.getSessionLog().record("操作", creationMode.getLabel() + "：保存页面参数");
        if (errors.isEmpty()) {
            workbenchState.updateDraft(creationMode, new Function1() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda87
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return EditorSheetsKt.ParameterSheet$save$lambda$35(PageParameters.this, creationMode, mutableState2, (EditorDraft) obj2);
                }
            });
            workbenchState.finishEditorSheet$app(creationMode);
            if (creationMode == CreationMode.FONDANT) {
                WorkbenchState.persistChanges$default(workbenchState, "参数已保存", null, 2, null);
                return;
            }
            return;
        }
        SessionLog sessionLog = workbenchState.getSessionLog();
        ArrayList arrayList = new ArrayList(errors.size());
        for (Map.Entry<String, String> entry : errors.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            Iterator<T> it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    obj = it.next();
                    if (Intrinsics.areEqual(((ParameterField) obj).getKey(), key)) {
                        break;
                    }
                } else {
                    obj = null;
                    break;
                }
            }
            ParameterField parameterField = (ParameterField) obj;
            if (parameterField == null || (str = parameterField.getLabel()) == null) {
                str = key;
            }
            arrayList.add(str + "=" + ((Object) ParameterSheet$lambda$17(mutableState2).get(key)) + "（" + value + "）");
        }
        sessionLog.record("参数校验", "保存未通过：" + CollectionsKt.joinToString$default(arrayList, "；", null, null, 0, null, null, 62, null));
        FocusRequester focusRequester = map.get(CollectionsKt.first(errors.keySet()));
        if (focusRequester != null) {
            FocusRequester.m5026requestFocus3ESFkO8$default(focusRequester, 0, 1, null);
        }
    }

    static final EditorDraft ParameterSheet$save$lambda$35(PageParameters pageParameters, CreationMode creationMode, MutableState mutableState, EditorDraft draft) {
        EditorDraft copy;
        Intrinsics.checkNotNullParameter(draft, "draft");
        copy = draft.copy((r29 & 1) != 0 ? draft.mode : null, (r29 & 2) != 0 ? draft.text : null, (r29 & 4) != 0 ? draft.parameters : ParameterForm.INSTANCE.apply(pageParameters, ParameterSheet$lambda$17(mutableState), creationMode), (r29 & 8) != 0 ? draft.page : CollectionsKt.listOf((Object[]) new CreationMode[]{CreationMode.GRID, CreationMode.LESSON, CreationMode.TABLE}).contains(creationMode) ? draft.getPage() : 0, (r29 & 16) != 0 ? draft.asset : null, (r29 & 32) != 0 ? draft.fontChoices : null, (r29 & 64) != 0 ? draft.saved : false, (r29 & 128) != 0 ? draft.desktopExtensions : null, (r29 & 256) != 0 ? draft.writingEffects : null, (r29 & 512) != 0 ? draft.baselineOverrides : null, (r29 & 1024) != 0 ? draft.fondant : null, (r29 & 2048) != 0 ? draft.grid : null, (r29 & 4096) != 0 ? draft.note : (creationMode != CreationMode.NOTE || pageParameters.getLetterSpacing() == Float.parseFloat((String) MapsKt.getValue(ParameterSheet$lambda$17(mutableState), "letterSpacing"))) ? draft.getNote() : draft.getNote().clearFields(new NoteTextStyle(0, 0, null, null, Float.valueOf(0.0f), null, null, null, null, false, null, 2028, null)), (r29 & 8192) != 0 ? draft.lesson : null);
        return copy;
    }

    static final Unit ParameterSheet$lambda$39$lambda$38(Map map, WorkbenchState workbenchState, MutableState mutableState, MutableState mutableState2) {
        if (Intrinsics.areEqual(ParameterSheet$lambda$17(mutableState), map)) {
            workbenchState.setSheet(null);
        } else {
            ParameterSheet$lambda$26(mutableState2, true);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ParameterSheet$change(CreationMode creationMode, MutableState<Map<String, String>> mutableState, MutableFloatState mutableFloatState, String str, String str2) {
        Float floatOrNull;
        HashMap hashMap = new HashMap(ParameterSheet$lambda$17(mutableState));
        hashMap.put(str, str2);
        if (creationMode == CreationMode.FONDANT && Intrinsics.areEqual(ParameterSheet$lambda$17(mutableState).get("lockRatio"), "true")) {
            if (CollectionsKt.listOf((Object[]) new String[]{"width", "height"}).contains(str) && (floatOrNull = StringsKt.toFloatOrNull(str2)) != null) {
                float floatValue = floatOrNull.floatValue();
                if (Math.abs(floatValue) > Float.MAX_VALUE || floatValue <= 0.0f) {
                    floatOrNull = null;
                }
                if (floatOrNull != null) {
                    float floatValue2 = floatOrNull.floatValue();
                    boolean areEqual = Intrinsics.areEqual(str, "width");
                    float ParameterSheet$lambda$29 = ParameterSheet$lambda$29(mutableFloatState);
                    float f = areEqual ? floatValue2 / ParameterSheet$lambda$29 : floatValue2 * ParameterSheet$lambda$29;
                    HashMap hashMap2 = hashMap;
                    String str3 = Intrinsics.areEqual(str, "width") ? "height" : "width";
                    StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                    String format = String.format(Locale.US, "%.1f", Arrays.copyOf(new Object[]{Float.valueOf(f)}, 1));
                    Intrinsics.checkNotNullExpressionValue(format, "format(...)");
                    hashMap2.put(str3, format);
                }
            }
        }
        mutableState.setValue(hashMap);
    }

    static final Unit ParameterSheet$lambda$45(final MutableState mutableState, final MutableState mutableState2, final CreationMode creationMode, final WorkbenchState workbenchState, final PageParameters pageParameters, final List list, final Map map, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C219@14585L30,219@14528L87:EditorSheets.kt#o00eoc");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1920093982, i, -1, "com.example.xie.workbench.ParameterSheet.<anonymous> (EditorSheets.kt:219)");
            }
            Modifier testTag = TestTagKt.testTag(Modifier.INSTANCE, "save_parameters");
            ComposerKt.sourceInformationMarkerStart(composer, -1625618404, "CC(remember):EditorSheets.kt#9igjgp");
            boolean changed = composer.changed(mutableState) | composer.changed(mutableState2) | composer.changed(creationMode.ordinal()) | composer.changedInstance(workbenchState) | composer.changed(pageParameters) | composer.changedInstance(list) | composer.changedInstance(map);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                Function0 function0 = new Function0() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda49
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return EditorSheetsKt.ParameterSheet$lambda$45$lambda$44$lambda$43(CreationMode.this, workbenchState, map, mutableState, mutableState2, pageParameters, list);
                    }
                };
                composer.updateRememberedValue(function0);
                rememberedValue = function0;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.PrimaryButton("保存", testTag, false, null, (Function0) rememberedValue, composer, 54, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit ParameterSheet$lambda$45$lambda$44$lambda$43(CreationMode creationMode, WorkbenchState workbenchState, Map map, MutableState mutableState, MutableState mutableState2, PageParameters pageParameters, List list) {
        ParameterSheet$save(creationMode, workbenchState, map, mutableState, mutableState2, pageParameters, list);
        return Unit.INSTANCE;
    }

    static final Unit ParameterSheet$lambda$89(Map map, List list, Map map2, final MutableState mutableState, final CreationMode creationMode, final MutableFloatState mutableFloatState, WorkbenchState workbenchState, List list2, ColumnScope SheetFrame, Composer composer, int i) {
        Object obj;
        String str;
        String str2;
        String str3;
        Object obj2;
        int i2;
        Composer composer2;
        String str4;
        int i3;
        Composer composer3;
        String str5;
        String str6;
        int i4;
        int i5;
        int i6;
        String str7;
        int i7;
        char c;
        int i8;
        ComposableLambda composableLambda;
        String str8;
        Object obj3;
        String str9;
        int i9;
        int i10;
        ComposableLambda composableLambda2;
        int i11;
        String str10;
        String str11;
        Composer composer4;
        String str12;
        String str13;
        String str14;
        String str15;
        List listOf;
        Intrinsics.checkNotNullParameter(SheetFrame, "$this$SheetFrame");
        ComposerKt.sourceInformation(composer, "C224@14742L21,225@14803L7,227@15035L8,227@14919L125,296@20226L22,296@20165L376:EditorSheets.kt#o00eoc");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-686693556, i, -1, "com.example.xie.workbench.ParameterSheet.<anonymous> (EditorSheets.kt:223)");
            }
            if (map.isEmpty()) {
                composer.startReplaceGroup(-373002954);
            } else {
                composer.startReplaceGroup(1512457463);
                ComposerKt.sourceInformation(composer, "223@14711L10,223@14658L75");
                LocalizedUiKt.m8673UiTextIbK3jfQ("请修改标红参数", null, CloudColors.INSTANCE.m8565getRed0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodyMedium(), false, composer, 390, 0, 196602);
            }
            composer.endReplaceGroup();
            ComponentsKt.SectionTitle("页面与排版", null, composer, 6, 2);
            ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = composer.consume(localDensity);
            ComposerKt.sourceInformationMarkerEnd(composer);
            int i12 = ((Density) consume).getFontScale() > 1.3f ? 1 : 2;
            Set of = SetsKt.setOf((Object[]) new String[]{"pageGap", "leftPageRows", "rightPageRows"});
            List list3 = list;
            ArrayList arrayList = new ArrayList();
            for (Object obj4 : list3) {
                ParameterField parameterField = (ParameterField) obj4;
                if (!list2.contains(parameterField) && !of.contains(parameterField.getKey())) {
                    arrayList.add(obj4);
                }
            }
            ArrayList arrayList2 = arrayList;
            Map<String, String> ParameterSheet$lambda$17 = ParameterSheet$lambda$17(mutableState);
            ComposerKt.sourceInformationMarkerStart(composer, 1512469460, "CC(remember):EditorSheets.kt#9igjgp");
            CreationMode creationMode2 = creationMode;
            boolean changed = composer.changed(mutableState) | composer.changed(creationMode2.ordinal()) | composer.changed(mutableFloatState);
            EditorSheetsKt$ParameterSheet$2$2$1 rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new EditorSheetsKt$ParameterSheet$2$2$1(creationMode, mutableState, mutableFloatState);
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ParameterFieldRows(arrayList2, i12, ParameterSheet$lambda$17, map, map2, (Function2) ((KFunction) rememberedValue), composer, 0);
            int i13 = i12;
            String str16 = "C89@4557L9:Column.kt#2w3rfo";
            if (creationMode == CreationMode.FONDANT) {
                composer.startReplaceGroup(-358022762);
                ComposerKt.sourceInformation(composer, "229@15165L328,229@15101L392");
                boolean areEqual = Intrinsics.areEqual(ParameterSheet$lambda$17(mutableState).get("lockRatio"), "true");
                ComposerKt.sourceInformationMarkerStart(composer, 1512473940, "CC(remember):EditorSheets.kt#9igjgp");
                boolean changed2 = composer.changed(mutableState) | composer.changed(mutableFloatState) | composer.changed(creationMode2.ordinal());
                Object rememberedValue2 = composer.rememberedValue();
                if (changed2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue2 = new Function1() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj5) {
                            return EditorSheetsKt.ParameterSheet$lambda$89$lambda$49$lambda$48(MutableState.this, mutableFloatState, creationMode, ((Boolean) obj5).booleanValue());
                        }
                    };
                    composer.updateRememberedValue(rememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComponentsKt.ToggleSetting("锁定比例", null, areEqual, false, false, false, (Function1) rememberedValue2, composer, 6, 58);
                composer.endReplaceGroup();
                str7 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                str6 = "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo";
                str5 = "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh";
                composer3 = composer;
                str4 = "CC(remember):EditorSheets.kt#9igjgp";
                i4 = -373002954;
                i7 = 1;
                i3 = 1341605231;
                i5 = 0;
                i6 = -553112988;
            } else {
                composer.startReplaceGroup(-357484447);
                ComposerKt.sourceInformation(composer, "");
                if (creationMode == CreationMode.GRID) {
                    composer.startReplaceGroup(-357525925);
                    ComposerKt.sourceInformation(composer, "238@15572L1128,249@16812L87,249@16717L182,252@17000L39,252@16916L123");
                    Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                    Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                    Arrangement.HorizontalOrVertical m1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C0747Dp.m8149constructorimpl(12.0f));
                    ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(m1317spacedBy0680j_4, centerVertically, composer, 54);
                    ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
                    CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
                    Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, fillMaxWidth$default);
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
                    Composer m4636constructorimpl = Updater.m4636constructorimpl(composer);
                    Updater.m4644setimpl(m4636constructorimpl, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4644setimpl(m4636constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m4640initimpl(m4636constructorimpl, Integer.valueOf(hashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m4642reconcileimpl(m4636constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m4644setimpl(m4636constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer, -1084763565, "C239@15819L10,239@15724L132,242@16085L22,242@16118L86,240@15923L24,240@15877L805:EditorSheets.kt#o00eoc");
                    str3 = "C89@4557L9:Column.kt#2w3rfo";
                    obj = "pageGap";
                    LocalizedUiKt.m8673UiTextIbK3jfQ("自动段落", TestTagKt.testTag(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), "automatic_paragraph_heading"), CloudColors.INSTANCE.m8557getInk0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getTitleSmall(), false, composer, 390, 0, 196600);
                    String str17 = (String) MapsKt.getValue(ParameterSheet$lambda$17(mutableState), "indent");
                    Modifier noteDemoTarget = NoteDemoControlsKt.noteDemoTarget(TestTagKt.testTag(FocusRequesterModifierKt.focusRequester(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), (FocusRequester) MapsKt.getValue(map2, "indent")), "field_段落缩进"), "段落缩进", composer, 48);
                    ComposerKt.sourceInformationMarkerStart(composer, 1211945352, "CC(remember):EditorSheets.kt#9igjgp");
                    Object rememberedValue3 = composer.rememberedValue();
                    if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue3 = new Function1() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda14
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj5) {
                                return EditorSheetsKt.ParameterSheet$lambda$89$lambda$56$lambda$51$lambda$50((SemanticsPropertyReceiver) obj5);
                            }
                        };
                        composer.updateRememberedValue(rememberedValue3);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    Modifier semantics$default = SemanticsModifierKt.semantics$default(noteDemoTarget, false, (Function1) rememberedValue3, 1, null);
                    RoundedCornerShape m1755RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m1755RoundedCornerShape0680j_4(C0747Dp.m8149constructorimpl(12.0f));
                    KeyboardOptions keyboardOptions = new KeyboardOptions(0, (Boolean) null, KeyboardType.INSTANCE.m7835getNumberPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null);
                    boolean z = map.get("indent") != null;
                    final String str18 = (String) map.get("indent");
                    if (str18 == null) {
                        composer.startReplaceGroup(-1083878517);
                        composer.endReplaceGroup();
                        composableLambda2 = null;
                    } else {
                        composer.startReplaceGroup(-1083878516);
                        ComposerKt.sourceInformation(composer, "*247@16662L17");
                        ComposableLambda rememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-2055539112, true, new Function2() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda15
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj5, Object obj6) {
                                return EditorSheetsKt.ParameterSheet$lambda$89$lambda$56$lambda$53$lambda$52(str18, (Composer) obj5, ((Integer) obj6).intValue());
                            }
                        }, composer, 54);
                        composer.endReplaceGroup();
                        composableLambda2 = rememberComposableLambda;
                    }
                    ComposerKt.sourceInformationMarkerStart(composer, 1211939050, "CC(remember):EditorSheets.kt#9igjgp");
                    boolean changed3 = composer.changed(mutableState) | composer.changed(creationMode2.ordinal()) | composer.changed(mutableFloatState);
                    Object rememberedValue4 = composer.rememberedValue();
                    if (changed3 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue4 = new Function1() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda16
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj5) {
                                return EditorSheetsKt.ParameterSheet$lambda$89$lambda$56$lambda$55$lambda$54(CreationMode.this, mutableState, mutableFloatState, (String) obj5);
                            }
                        };
                        composer.updateRememberedValue(rememberedValue4);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    RoundedCornerShape roundedCornerShape = m1755RoundedCornerShape0680j_4;
                    str = "CC(remember):EditorSheets.kt#9igjgp";
                    OutlinedTextFieldKt.OutlinedTextField(str17, (Function1<? super String, Unit>) rememberedValue4, semantics$default, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$EditorSheetsKt.INSTANCE.getLambda$590620842$app(), (Function2<? super Composer, ? super Integer, Unit>) composableLambda2, z, (VisualTransformation) null, keyboardOptions, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) roundedCornerShape, (TextFieldColors) null, composer, 0, 12779568, 0, 6113272);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    boolean areEqual2 = Intrinsics.areEqual(ParameterSheet$lambda$17(mutableState).get("keepDigitRunsInOneCell"), "true");
                    ComposerKt.sourceInformationMarkerStart(composer, 1512526403, str);
                    boolean changed4 = composer.changed(mutableState) | composer.changed(creationMode2.ordinal()) | composer.changed(mutableFloatState);
                    Object rememberedValue5 = composer.rememberedValue();
                    if (changed4 || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue5 = new Function1() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda17
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj5) {
                                return EditorSheetsKt.ParameterSheet$lambda$89$lambda$58$lambda$57(CreationMode.this, mutableState, mutableFloatState, ((Boolean) obj5).booleanValue());
                            }
                        };
                        composer.updateRememberedValue(rememberedValue5);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComponentsKt.ToggleSetting("连续数字同格", null, areEqual2, false, true, false, (Function1) rememberedValue5, composer, 24582, 42);
                    boolean areEqual3 = Intrinsics.areEqual(ParameterSheet$lambda$17(mutableState).get("outputBorders"), "true");
                    ComposerKt.sourceInformationMarkerStart(composer, 1512532371, str);
                    boolean changed5 = composer.changed(mutableState) | composer.changed(creationMode2.ordinal()) | composer.changed(mutableFloatState);
                    Object rememberedValue6 = composer.rememberedValue();
                    if (changed5 || rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue6 = new Function1() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda18
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj5) {
                                return EditorSheetsKt.ParameterSheet$lambda$89$lambda$60$lambda$59(CreationMode.this, mutableState, mutableFloatState, ((Boolean) obj5).booleanValue());
                            }
                        };
                        composer.updateRememberedValue(rememberedValue6);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComponentsKt.ToggleSetting("输出边框", null, areEqual3, false, true, false, (Function1) rememberedValue6, composer, 24582, 42);
                    composer.endReplaceGroup();
                    str2 = "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo";
                    obj2 = "true";
                    composer2 = composer;
                    i2 = 1341605231;
                } else {
                    obj = "pageGap";
                    str = "CC(remember):EditorSheets.kt#9igjgp";
                    composer.startReplaceGroup(-356063190);
                    ComposerKt.sourceInformation(composer, "254@17077L492");
                    Modifier fillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                    Arrangement.HorizontalOrVertical m1317spacedBy0680j_42 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C0747Dp.m8149constructorimpl(4.0f));
                    ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(m1317spacedBy0680j_42, Alignment.INSTANCE.getStart(), composer, 6);
                    ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
                    CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
                    Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer, fillMaxWidth$default2);
                    Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    str2 = "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo";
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
                    Composer m4636constructorimpl2 = Updater.m4636constructorimpl(composer);
                    Updater.m4644setimpl(m4636constructorimpl2, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4644setimpl(m4636constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m4640initimpl(m4636constructorimpl2, Integer.valueOf(hashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m4642reconcileimpl(m4636constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m4644setimpl(m4636constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer, 717575738, "C255@17252L13,255@17289L10,255@17181L145,257@17489L22,257@17530L21,256@17347L204:EditorSheets.kt#o00eoc");
                    Modifier testTag = TestTagKt.testTag(Modifier.INSTANCE, "automatic_paragraph_heading");
                    ComposerKt.sourceInformationMarkerStart(composer, 715886180, str);
                    Object rememberedValue7 = composer.rememberedValue();
                    if (rememberedValue7 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue7 = new Function1() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda19
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj5) {
                                return EditorSheetsKt.ParameterSheet$lambda$89$lambda$65$lambda$62$lambda$61((SemanticsPropertyReceiver) obj5);
                            }
                        };
                        composer.updateRememberedValue(rememberedValue7);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    str3 = "C89@4557L9:Column.kt#2w3rfo";
                    obj2 = "true";
                    i2 = 1341605231;
                    LocalizedUiKt.m8673UiTextIbK3jfQ("自动段落", SemanticsModifierKt.semantics$default(testTag, false, (Function1) rememberedValue7, 1, null), CloudColors.INSTANCE.m8557getInk0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getTitleSmall(), false, composer, 390, 0, 196600);
                    String str19 = (String) MapsKt.getValue(ParameterSheet$lambda$17(mutableState), "indent");
                    IntRange intRange = new IntRange(0, 5);
                    ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRange, 10));
                    Iterator<Integer> it = intRange.iterator();
                    while (it.hasNext()) {
                        arrayList3.add(String.valueOf(((IntIterator) it).nextInt()));
                    }
                    ArrayList arrayList4 = arrayList3;
                    Modifier noteDemoTarget2 = NoteDemoControlsKt.noteDemoTarget(TestTagKt.testTag(Modifier.INSTANCE, "field_段落缩进"), "段落缩进", composer, 54);
                    ComposerKt.sourceInformationMarkerStart(composer, 715895084, str);
                    boolean changed6 = composer.changed(mutableState) | composer.changed(creationMode2.ordinal()) | composer.changed(mutableFloatState);
                    Object rememberedValue8 = composer.rememberedValue();
                    if (changed6 || rememberedValue8 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue8 = new Function1() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda20
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj5) {
                                return EditorSheetsKt.ParameterSheet$lambda$89$lambda$65$lambda$64$lambda$63(CreationMode.this, mutableState, mutableFloatState, (String) obj5);
                            }
                        };
                        composer.updateRememberedValue(rememberedValue8);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComponentsKt.m8573ValuePickernXUVpJQ("段落缩进", str19, arrayList4, "字符", false, noteDemoTarget2, true, false, null, 0, null, false, (Function1) rememberedValue8, composer, 1575942, 0, 3984);
                    composer2 = composer;
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endReplaceGroup();
                }
                if (creationMode == CreationMode.NOTE) {
                    composer2.startReplaceGroup(-355449359);
                    ComposerKt.sourceInformation(composer2, "261@17645L1166,273@18891L75,273@18828L138,286@19678L39,286@19616L101,287@19734L28");
                    Modifier testTag2 = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "parameter_double_line");
                    Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
                    Arrangement.HorizontalOrVertical m1317spacedBy0680j_43 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C0747Dp.m8149constructorimpl(12.0f));
                    ComposerKt.sourceInformationMarkerStart(composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    MeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(m1317spacedBy0680j_43, centerVertically2, composer2, 54);
                    ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int hashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                    CompositionLocalMap currentCompositionLocalMap3 = composer2.getCurrentCompositionLocalMap();
                    Modifier materializeModifier3 = ComposedModifierKt.materializeModifier(composer2, testTag2);
                    Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!(composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer2.startReusableNode();
                    if (composer2.getInserting()) {
                        composer2.createNode(constructor3);
                    } else {
                        composer2.useNode();
                    }
                    Composer m4636constructorimpl3 = Updater.m4636constructorimpl(composer2);
                    Updater.m4644setimpl(m4636constructorimpl3, rowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4644setimpl(m4636constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m4640initimpl(m4636constructorimpl3, Integer.valueOf(hashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m4642reconcileimpl(m4636constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m4644setimpl(m4636constructorimpl3, materializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer2, 1300031060, "C263@17898L10,263@17845L87,266@18170L23,266@18203L83,267@18372L10,264@18002L25,264@17953L840:EditorSheets.kt#o00eoc");
                    LocalizedUiKt.m8673UiTextIbK3jfQ("双横线间隔", RowScope.weight$default(rowScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null), CloudColors.INSTANCE.m8557getInk0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getTitleSmall(), false, composer2, 390, 0, 196600);
                    String str20 = (String) MapsKt.getValue(ParameterSheet$lambda$17(mutableState), "doubleLine");
                    Modifier noteDemoTarget3 = NoteDemoControlsKt.noteDemoTarget(TestTagKt.testTag(FocusRequesterModifierKt.focusRequester(RowScope.weight$default(rowScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null), (FocusRequester) MapsKt.getValue(map2, "doubleLine")), "field_双横线间隔"), "双横线间隔", composer2, 48);
                    ComposerKt.sourceInformationMarkerStart(composer2, 1427420398, str);
                    Object rememberedValue9 = composer2.rememberedValue();
                    if (rememberedValue9 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue9 = new Function1() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda21
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj5) {
                                return EditorSheetsKt.ParameterSheet$lambda$89$lambda$72$lambda$67$lambda$66((SemanticsPropertyReceiver) obj5);
                            }
                        };
                        composer2.updateRememberedValue(rememberedValue9);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    Modifier semantics$default2 = SemanticsModifierKt.semantics$default(noteDemoTarget3, false, (Function1) rememberedValue9, 1, null);
                    TextStyle bodyMedium = MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodyMedium();
                    RoundedCornerShape m1755RoundedCornerShape0680j_42 = RoundedCornerShapeKt.m1755RoundedCornerShape0680j_4(C0747Dp.m8149constructorimpl(12.0f));
                    KeyboardOptions keyboardOptions2 = new KeyboardOptions(0, (Boolean) null, KeyboardType.INSTANCE.m7833getDecimalPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null);
                    boolean z2 = map.get("doubleLine") != null;
                    final String str21 = (String) map.get("doubleLine");
                    if (str21 == null) {
                        composer2.startReplaceGroup(1300913225);
                        composer2.endReplaceGroup();
                        composableLambda = null;
                        c = '6';
                        i8 = 1;
                    } else {
                        composer2.startReplaceGroup(1300913226);
                        ComposerKt.sourceInformation(composer2, "*271@18776L15");
                        c = '6';
                        i8 = 1;
                        ComposableLambda rememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(1119724941, true, new Function2() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda23
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj5, Object obj6) {
                                return EditorSheetsKt.ParameterSheet$lambda$89$lambda$72$lambda$69$lambda$68(str21, (Composer) obj5, ((Integer) obj6).intValue());
                            }
                        }, composer2, 54);
                        composer2.endReplaceGroup();
                        composableLambda = rememberComposableLambda2;
                    }
                    ComposerKt.sourceInformationMarkerStart(composer2, 1427413908, str);
                    boolean changed7 = composer2.changed(mutableState) | composer2.changed(creationMode2.ordinal()) | composer2.changed(mutableFloatState);
                    Object rememberedValue10 = composer2.rememberedValue();
                    if (changed7 || rememberedValue10 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue10 = new Function1() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda7
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj5) {
                                return EditorSheetsKt.ParameterSheet$lambda$89$lambda$72$lambda$71$lambda$70(CreationMode.this, mutableState, mutableFloatState, (String) obj5);
                            }
                        };
                        composer2.updateRememberedValue(rememberedValue10);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    int i14 = i8;
                    OutlinedTextFieldKt.OutlinedTextField(str20, (Function1<? super String, Unit>) rememberedValue10, semantics$default2, false, false, bodyMedium, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$EditorSheetsKt.INSTANCE.m8587getLambda$1784080173$app(), (Function2<? super Composer, ? super Integer, Unit>) composableLambda, z2, (VisualTransformation) null, keyboardOptions2, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) m1755RoundedCornerShape0680j_42, (TextFieldColors) null, composer2, 0, 12779568, 0, 6113240);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    boolean areEqual4 = Intrinsics.areEqual(ParameterSheet$lambda$17(mutableState).get("doublePage"), obj2);
                    ComposerKt.sourceInformationMarkerStart(composer2, 1512592919, str);
                    boolean changed8 = composer2.changed(mutableState) | composer2.changed(creationMode2.ordinal()) | composer2.changed(mutableFloatState);
                    Object rememberedValue11 = composer2.rememberedValue();
                    if (changed8 || rememberedValue11 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue11 = new Function1() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda8
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj5) {
                                return EditorSheetsKt.ParameterSheet$lambda$89$lambda$74$lambda$73(CreationMode.this, mutableState, mutableFloatState, ((Boolean) obj5).booleanValue());
                            }
                        };
                        composer2.updateRememberedValue(rememberedValue11);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComponentsKt.ToggleSetting("双页", null, areEqual4, false, false, false, (Function1) rememberedValue11, composer2, 6, 58);
                    if (Intrinsics.areEqual(ParameterSheet$lambda$17(mutableState).get("doublePage"), obj2)) {
                        composer2.startReplaceGroup(-354116173);
                        ComposerKt.sourceInformation(composer2, "277@19127L8,277@19042L94,278@19228L86,278@19157L157");
                        ArrayList arrayList5 = new ArrayList();
                        for (Object obj5 : list3) {
                            Object obj6 = obj;
                            if (Intrinsics.areEqual(((ParameterField) obj5).getKey(), obj6)) {
                                arrayList5.add(obj5);
                            }
                            obj = obj6;
                        }
                        ArrayList arrayList6 = arrayList5;
                        Map<String, String> ParameterSheet$lambda$172 = ParameterSheet$lambda$17(mutableState);
                        ComposerKt.sourceInformationMarkerStart(composer2, 1512600404, str);
                        boolean changed9 = composer2.changed(mutableState) | composer2.changed(creationMode2.ordinal()) | composer2.changed(mutableFloatState);
                        EditorSheetsKt$ParameterSheet$2$11$1 rememberedValue12 = composer2.rememberedValue();
                        if (changed9 || rememberedValue12 == Composer.INSTANCE.getEmpty()) {
                            rememberedValue12 = new EditorSheetsKt$ParameterSheet$2$11$1(creationMode, mutableState, mutableFloatState);
                            composer2.updateRememberedValue(rememberedValue12);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        String str22 = str;
                        Object obj7 = obj2;
                        ParameterFieldRows(arrayList6, 1, ParameterSheet$lambda$172, map, map2, (Function2) ((KFunction) rememberedValue12), composer2, 48);
                        boolean areEqual5 = Intrinsics.areEqual(ParameterSheet$lambda$17(mutableState).get("mixedPageRows"), obj7);
                        ComposerKt.sourceInformationMarkerStart(composer2, 1512603714, str22);
                        boolean changed10 = composer2.changed(mutableState) | composer2.changed(creationMode2.ordinal()) | composer2.changed(mutableFloatState);
                        Object rememberedValue13 = composer2.rememberedValue();
                        if (changed10 || rememberedValue13 == Composer.INSTANCE.getEmpty()) {
                            rememberedValue13 = new Function1() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda9
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj8) {
                                    return EditorSheetsKt.ParameterSheet$lambda$89$lambda$78$lambda$77(CreationMode.this, mutableState, mutableFloatState, ((Boolean) obj8).booleanValue());
                                }
                            };
                            composer2.updateRememberedValue(rememberedValue13);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComponentsKt.ToggleSetting("左右页不同行数", null, areEqual5, false, false, false, (Function1) rememberedValue13, composer2, 6, 58);
                        if (Intrinsics.areEqual(ParameterSheet$lambda$17(mutableState).get("mixedPageRows"), obj7)) {
                            composer2.startReplaceGroup(-353775576);
                            ComposerKt.sourceInformation(composer2, "283@19550L8,282@19401L158");
                            ArrayList arrayList7 = new ArrayList();
                            for (Object obj8 : list3) {
                                if (CollectionsKt.listOf((Object[]) new String[]{"leftPageRows", "rightPageRows"}).contains(((ParameterField) obj8).getKey())) {
                                    arrayList7.add(obj8);
                                }
                            }
                            i9 = 1;
                            ArrayList arrayList8 = arrayList7;
                            Map<String, String> ParameterSheet$lambda$173 = ParameterSheet$lambda$17(mutableState);
                            ComposerKt.sourceInformationMarkerStart(composer2, 1512613940, str22);
                            boolean changed11 = composer2.changed(mutableState) | composer2.changed(creationMode2.ordinal()) | composer2.changed(mutableFloatState);
                            EditorSheetsKt$ParameterSheet$2$14$1 rememberedValue14 = composer2.rememberedValue();
                            if (changed11 || rememberedValue14 == Composer.INSTANCE.getEmpty()) {
                                rememberedValue14 = new EditorSheetsKt$ParameterSheet$2$14$1(creationMode, mutableState, mutableFloatState);
                                composer2.updateRememberedValue(rememberedValue14);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            Function2 function2 = (Function2) ((KFunction) rememberedValue14);
                            i10 = -553112988;
                            str9 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                            obj3 = obj7;
                            str5 = "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh";
                            str8 = str22;
                            ParameterFieldRows(arrayList8, i13, ParameterSheet$lambda$173, map, map2, function2, composer2, 0);
                            composer2.endReplaceGroup();
                            i4 = -373002954;
                        } else {
                            str9 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                            obj3 = obj7;
                            str8 = str22;
                            i10 = -553112988;
                            str5 = "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh";
                            i4 = -373002954;
                            i9 = 1;
                            composer2.startReplaceGroup(-373002954);
                            composer2.endReplaceGroup();
                        }
                    } else {
                        str8 = str;
                        obj3 = obj2;
                        str9 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                        str5 = "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh";
                        i9 = i14;
                        i4 = -373002954;
                        i10 = -553112988;
                        composer2.startReplaceGroup(-373002954);
                    }
                    composer2.endReplaceGroup();
                    boolean areEqual6 = Intrinsics.areEqual(ParameterSheet$lambda$17(mutableState).get("outputBorders"), obj3);
                    ComposerKt.sourceInformationMarkerStart(composer2, 1512618067, str8);
                    boolean changed12 = composer2.changed(mutableState) | composer2.changed(creationMode2.ordinal()) | composer2.changed(mutableFloatState);
                    Object rememberedValue15 = composer2.rememberedValue();
                    if (changed12 || rememberedValue15 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue15 = new Function1() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda10
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj9) {
                                return EditorSheetsKt.ParameterSheet$lambda$89$lambda$82$lambda$81(CreationMode.this, mutableState, mutableFloatState, ((Boolean) obj9).booleanValue());
                            }
                        };
                        composer2.updateRememberedValue(rememberedValue15);
                    }
                    Function1 function1 = (Function1) rememberedValue15;
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    i6 = i10;
                    Composer composer5 = composer2;
                    str7 = str9;
                    str4 = str8;
                    i7 = i9;
                    str6 = str2;
                    i3 = 1341605231;
                    i5 = 0;
                    str16 = str3;
                    ComponentsKt.ToggleSetting("输出边框", null, areEqual6, false, false, false, function1, composer5, 6, 58);
                    composer3 = composer5;
                    NoteBackgroundKt.NoteBackgroundActions(workbenchState, composer3, 0);
                } else {
                    str4 = str;
                    i3 = i2;
                    composer3 = composer2;
                    str5 = "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh";
                    str16 = str3;
                    str6 = str2;
                    i4 = -373002954;
                    i5 = 0;
                    i6 = -553112988;
                    str7 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                    i7 = 1;
                    composer3.startReplaceGroup(-373002954);
                }
                composer3.endReplaceGroup();
                composer3.endReplaceGroup();
            }
            if (creationMode == CreationMode.NOTE) {
                composer3.startReplaceGroup(-353327223);
                ComposerKt.sourceInformation(composer3, "291@19899L22,291@19837L309");
                str14 = null;
                Modifier noteDemoTarget4 = NoteDemoControlsKt.noteDemoTarget(TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, i7, null), "parameter_direction"), "文字方向", composer3, 54);
                int i15 = i7;
                Arrangement.HorizontalOrVertical m1317spacedBy0680j_44 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C0747Dp.m8149constructorimpl(14.0f));
                ComposerKt.sourceInformationMarkerStart(composer3, i3, str6);
                MeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(m1317spacedBy0680j_44, Alignment.INSTANCE.getStart(), composer3, 6);
                str12 = str5;
                ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, str12);
                int hashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, i5));
                CompositionLocalMap currentCompositionLocalMap4 = composer3.getCurrentCompositionLocalMap();
                Modifier materializeModifier4 = ComposedModifierKt.materializeModifier(composer3, noteDemoTarget4);
                int i16 = i5;
                Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer3, i6, str7);
                if (!(composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer3.startReusableNode();
                if (composer3.getInserting()) {
                    composer3.createNode(constructor4);
                } else {
                    composer3.useNode();
                }
                Composer m4636constructorimpl4 = Updater.m4636constructorimpl(composer3);
                Updater.m4644setimpl(m4636constructorimpl4, columnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4644setimpl(m4636constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4640initimpl(m4636constructorimpl4, Integer.valueOf(hashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4642reconcileimpl(m4636constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4644setimpl(m4636constructorimpl4, materializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer3, 2093002350, str16);
                ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer3, -1958331148, "C292@19992L20,293@20104L27,293@20029L103:EditorSheets.kt#o00eoc");
                ComponentsKt.SectionTitle("文字方向", null, composer3, 6, 2);
                String[] strArr = new String[3];
                strArr[i16] = "横向";
                strArr[i15] = "竖向右向左";
                strArr[2] = "竖向左向右";
                List listOf2 = CollectionsKt.listOf((Object[]) strArr);
                String str23 = (String) MapsKt.getValue(ParameterSheet$lambda$17(mutableState), "direction");
                str13 = str4;
                ComposerKt.sourceInformationMarkerStart(composer3, -478810498, str13);
                boolean changed13 = composer3.changed(creationMode2.ordinal()) | composer3.changed(mutableState) | composer3.changed(mutableFloatState);
                Object rememberedValue16 = composer3.rememberedValue();
                if (changed13 || rememberedValue16 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue16 = new Function1() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda12
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj9) {
                            return EditorSheetsKt.ParameterSheet$lambda$89$lambda$85$lambda$84$lambda$83(CreationMode.this, mutableState, mutableFloatState, (String) obj9);
                        }
                    };
                    composer3.updateRememberedValue(rememberedValue16);
                }
                ComposerKt.sourceInformationMarkerEnd(composer3);
                Composer composer6 = composer3;
                i11 = i15;
                str11 = str7;
                str15 = str16;
                str10 = str6;
                ComponentsKt.ChoiceChips(listOf2, str23, (Function1) rememberedValue16, null, false, composer6, 6, 24);
                composer4 = composer6;
                ComposerKt.sourceInformationMarkerEnd(composer4);
                ComposerKt.sourceInformationMarkerEnd(composer4);
                composer4.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer4);
                ComposerKt.sourceInformationMarkerEnd(composer4);
                ComposerKt.sourceInformationMarkerEnd(composer4);
            } else {
                i11 = i7;
                str10 = str6;
                str11 = str7;
                composer4 = composer3;
                str12 = str5;
                str13 = str4;
                str14 = null;
                str15 = str16;
                composer4.startReplaceGroup(i4);
            }
            composer4.endReplaceGroup();
            Modifier noteDemoTarget5 = NoteDemoControlsKt.noteDemoTarget(TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, i11, str14), "parameter_rotation"), "页面旋转", composer4, 54);
            Arrangement.HorizontalOrVertical m1317spacedBy0680j_45 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C0747Dp.m8149constructorimpl(14.0f));
            ComposerKt.sourceInformationMarkerStart(composer4, 1341605231, str10);
            MeasurePolicy columnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(m1317spacedBy0680j_45, Alignment.INSTANCE.getStart(), composer4, 6);
            ComposerKt.sourceInformationMarkerStart(composer4, -1159599143, str12);
            int hashCode5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer4, 0));
            CompositionLocalMap currentCompositionLocalMap5 = composer4.getCurrentCompositionLocalMap();
            Modifier materializeModifier5 = ComposedModifierKt.materializeModifier(composer4, noteDemoTarget5);
            Function0<ComposeUiNode> constructor5 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer4, -553112988, str11);
            if (!(composer4.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer4.startReusableNode();
            if (composer4.getInserting()) {
                composer4.createNode(constructor5);
            } else {
                composer4.useNode();
            }
            Composer m4636constructorimpl5 = Updater.m4636constructorimpl(composer4);
            Updater.m4644setimpl(m4636constructorimpl5, columnMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(m4636constructorimpl5, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(m4636constructorimpl5, Integer.valueOf(hashCode5), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(m4636constructorimpl5, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(m4636constructorimpl5, materializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer4, 2093002350, str15);
            ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer4, 715857173, "C297@20315L20,298@20486L44,298@20348L183:EditorSheets.kt#o00eoc");
            ComponentsKt.SectionTitle("页面旋转", str14, composer4, 6, 2);
            if (creationMode == CreationMode.FONDANT) {
                String[] strArr2 = new String[4];
                strArr2[0] = "0°";
                strArr2[i11] = "90°";
                strArr2[2] = "180°";
                strArr2[3] = "270°";
                listOf = CollectionsKt.listOf((Object[]) strArr2);
            } else {
                String[] strArr3 = new String[3];
                strArr3[0] = "0°";
                strArr3[i11] = "90°";
                strArr3[2] = "180°";
                listOf = CollectionsKt.listOf((Object[]) strArr3);
            }
            String str24 = ((Object) ParameterSheet$lambda$17(mutableState).get("rotation")) + "°";
            ComposerKt.sourceInformationMarkerStart(composer4, -808186526, str13);
            boolean changed14 = composer4.changed(mutableState) | composer4.changed(creationMode2.ordinal()) | composer4.changed(mutableFloatState);
            Object rememberedValue17 = composer4.rememberedValue();
            if (changed14 || rememberedValue17 == Composer.INSTANCE.getEmpty()) {
                rememberedValue17 = new Function1() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda13
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj9) {
                        return EditorSheetsKt.ParameterSheet$lambda$89$lambda$88$lambda$87$lambda$86(CreationMode.this, mutableState, mutableFloatState, (String) obj9);
                    }
                };
                composer4.updateRememberedValue(rememberedValue17);
            }
            ComposerKt.sourceInformationMarkerEnd(composer4);
            ComponentsKt.ChoiceChips(listOf, str24, (Function1) rememberedValue17, null, false, composer4, 0, 24);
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

    static final Unit ParameterSheet$lambda$89$lambda$49$lambda$48(MutableState mutableState, MutableFloatState mutableFloatState, CreationMode creationMode, boolean z) {
        if (z) {
            String str = ParameterSheet$lambda$17(mutableState).get("width");
            Float floatOrNull = str != null ? StringsKt.toFloatOrNull(str) : null;
            String str2 = ParameterSheet$lambda$17(mutableState).get("height");
            Float floatOrNull2 = str2 != null ? StringsKt.toFloatOrNull(str2) : null;
            if (floatOrNull != null && floatOrNull2 != null && Math.abs(floatOrNull.floatValue()) <= Float.MAX_VALUE && Math.abs(floatOrNull2.floatValue()) <= Float.MAX_VALUE && floatOrNull.floatValue() > 0.0f && floatOrNull2.floatValue() > 0.0f) {
                mutableFloatState.setFloatValue(floatOrNull.floatValue() / floatOrNull2.floatValue());
            }
        }
        ParameterSheet$change(creationMode, mutableState, mutableFloatState, "lockRatio", String.valueOf(z));
        return Unit.INSTANCE;
    }

    static final Unit ParameterSheet$lambda$89$lambda$56$lambda$55$lambda$54(CreationMode creationMode, MutableState mutableState, MutableFloatState mutableFloatState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ParameterSheet$change(creationMode, mutableState, mutableFloatState, "indent", it);
        return Unit.INSTANCE;
    }

    static final Unit ParameterSheet$lambda$89$lambda$56$lambda$51$lambda$50(SemanticsPropertyReceiver semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        SemanticsPropertiesKt.setContentDescription(semantics, UiRuntime.INSTANCE.text("段落缩进"));
        return Unit.INSTANCE;
    }

    static final Unit ParameterSheet$lambda$89$lambda$56$lambda$53$lambda$52(String str, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C247@16664L13:EditorSheets.kt#o00eoc");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2055539112, i, -1, "com.example.xie.workbench.ParameterSheet.<anonymous>.<anonymous>.<anonymous>.<anonymous> (EditorSheets.kt:247)");
            }
            LocalizedUiKt.m8673UiTextIbK3jfQ(str, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit ParameterSheet$lambda$89$lambda$58$lambda$57(CreationMode creationMode, MutableState mutableState, MutableFloatState mutableFloatState, boolean z) {
        ParameterSheet$change(creationMode, mutableState, mutableFloatState, "keepDigitRunsInOneCell", String.valueOf(z));
        return Unit.INSTANCE;
    }

    static final Unit ParameterSheet$lambda$89$lambda$60$lambda$59(CreationMode creationMode, MutableState mutableState, MutableFloatState mutableFloatState, boolean z) {
        ParameterSheet$change(creationMode, mutableState, mutableFloatState, "outputBorders", String.valueOf(z));
        return Unit.INSTANCE;
    }

    static final Unit ParameterSheet$lambda$89$lambda$65$lambda$62$lambda$61(SemanticsPropertyReceiver semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        SemanticsPropertiesKt.heading(semantics);
        return Unit.INSTANCE;
    }

    static final Unit ParameterSheet$lambda$89$lambda$65$lambda$64$lambda$63(CreationMode creationMode, MutableState mutableState, MutableFloatState mutableFloatState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ParameterSheet$change(creationMode, mutableState, mutableFloatState, "indent", it);
        return Unit.INSTANCE;
    }

    static final Unit ParameterSheet$lambda$89$lambda$72$lambda$71$lambda$70(CreationMode creationMode, MutableState mutableState, MutableFloatState mutableFloatState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ParameterSheet$change(creationMode, mutableState, mutableFloatState, "doubleLine", it);
        return Unit.INSTANCE;
    }

    static final Unit ParameterSheet$lambda$89$lambda$72$lambda$67$lambda$66(SemanticsPropertyReceiver semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        SemanticsPropertiesKt.setContentDescription(semantics, UiRuntime.INSTANCE.text("双横线间隔"));
        return Unit.INSTANCE;
    }

    static final Unit ParameterSheet$lambda$89$lambda$72$lambda$69$lambda$68(String str, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C271@18777L13:EditorSheets.kt#o00eoc");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1119724941, i, -1, "com.example.xie.workbench.ParameterSheet.<anonymous>.<anonymous>.<anonymous>.<anonymous> (EditorSheets.kt:271)");
            }
            LocalizedUiKt.m8673UiTextIbK3jfQ(str, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit ParameterSheet$lambda$89$lambda$74$lambda$73(CreationMode creationMode, MutableState mutableState, MutableFloatState mutableFloatState, boolean z) {
        ParameterSheet$change(creationMode, mutableState, mutableFloatState, "doublePage", String.valueOf(z));
        return Unit.INSTANCE;
    }

    static final Unit ParameterSheet$lambda$89$lambda$78$lambda$77(CreationMode creationMode, MutableState mutableState, MutableFloatState mutableFloatState, boolean z) {
        ParameterSheet$change(creationMode, mutableState, mutableFloatState, "mixedPageRows", String.valueOf(z));
        return Unit.INSTANCE;
    }

    static final Unit ParameterSheet$lambda$89$lambda$82$lambda$81(CreationMode creationMode, MutableState mutableState, MutableFloatState mutableFloatState, boolean z) {
        ParameterSheet$change(creationMode, mutableState, mutableFloatState, "outputBorders", String.valueOf(z));
        return Unit.INSTANCE;
    }

    static final Unit ParameterSheet$lambda$89$lambda$85$lambda$84$lambda$83(CreationMode creationMode, MutableState mutableState, MutableFloatState mutableFloatState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ParameterSheet$change(creationMode, mutableState, mutableFloatState, "direction", it);
        return Unit.INSTANCE;
    }

    static final Unit ParameterSheet$lambda$89$lambda$88$lambda$87$lambda$86(CreationMode creationMode, MutableState mutableState, MutableFloatState mutableFloatState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ParameterSheet$change(creationMode, mutableState, mutableFloatState, "rotation", StringsKt.removeSuffix(it, (CharSequence) "°"));
        return Unit.INSTANCE;
    }

    static final Unit ParameterSheet$lambda$91$lambda$90(MutableState mutableState) {
        ParameterSheet$lambda$26(mutableState, false);
        return Unit.INSTANCE;
    }

    static final Unit ParameterSheet$lambda$93$lambda$92(WorkbenchState workbenchState, MutableState mutableState) {
        ParameterSheet$lambda$26(mutableState, false);
        workbenchState.setSheet(null);
        return Unit.INSTANCE;
    }

    private static final void ParameterFieldRows(final List<ParameterField> list, final int i, final Map<String, String> map, final Map<String, String> map2, final Map<String, FocusRequester> map3, final Function2<? super String, ? super String, Unit> function2, Composer composer, final int i2) {
        int i3;
        Composer startRestartGroup = composer.startRestartGroup(1995366386);
        ComposerKt.sourceInformation(startRestartGroup, "C(ParameterFieldRows)N(fields,columns,entries,errors,focus,onChange)*314@20946L398:EditorSheets.kt#o00eoc");
        if ((i2 & 6) == 0) {
            i3 = (startRestartGroup.changedInstance(list) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= startRestartGroup.changed(i) ? 32 : 16;
        }
        if ((i2 & KyberEngine.KyberPolyBytes) == 0) {
            i3 |= startRestartGroup.changedInstance(map) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= startRestartGroup.changedInstance(map2) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= startRestartGroup.changedInstance(map3) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= startRestartGroup.changedInstance(function2) ? 131072 : 65536;
        }
        int i4 = 0;
        if (startRestartGroup.shouldExecute((74899 & i3) != 74898, i3 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1995366386, i3, -1, "com.example.xie.workbench.ParameterFieldRows (EditorSheets.kt:312)");
            }
            Iterator it = CollectionsKt.chunked(list, i).iterator();
            while (it.hasNext()) {
                List list2 = (List) it.next();
                Arrangement.HorizontalOrVertical m1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C0747Dp.m8149constructorimpl(12.0f));
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Modifier.Companion companion = Modifier.INSTANCE;
                MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(m1317spacedBy0680j_4, Alignment.INSTANCE.getTop(), startRestartGroup, 6);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, i4));
                CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
                Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, companion);
                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                Iterator it2 = it;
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
                Updater.m4644setimpl(m4636constructorimpl, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4644setimpl(m4636constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4640initimpl(m4636constructorimpl, Integer.valueOf(hashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4642reconcileimpl(m4636constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4644setimpl(m4636constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 606527195, "C:EditorSheets.kt#o00eoc");
                startRestartGroup.startReplaceGroup(-1365907808);
                ComposerKt.sourceInformation(startRestartGroup, "*316@21112L27,316@21058L196");
                Iterator it3 = list2.iterator();
                while (it3.hasNext()) {
                    final ParameterField parameterField = (ParameterField) it3.next();
                    int i5 = i3;
                    String label = parameterField.getLabel();
                    String str = (String) MapsKt.getValue(map, parameterField.getKey());
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1240001366, "CC(remember):EditorSheets.kt#9igjgp");
                    boolean changed = ((i5 & 458752) == 131072) | startRestartGroup.changed(parameterField);
                    Object rememberedValue = startRestartGroup.rememberedValue();
                    if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                        rememberedValue = new Function1() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return EditorSheetsKt.m130x9f5ce53d(Function2.this, parameterField, (String) obj);
                            }
                        };
                        startRestartGroup.updateRememberedValue(rememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComponentsKt.NumberField(label, str, (Function1) rememberedValue, FocusRequesterModifierKt.focusRequester(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), (FocusRequester) MapsKt.getValue(map3, parameterField.getKey())), parameterField.getUnit(), map2.get(parameterField.getKey()), false, startRestartGroup, 0, 64);
                    it3 = it3;
                    i3 = i5;
                    rowScopeInstance = rowScopeInstance;
                }
                int i6 = i3;
                RowScopeInstance rowScopeInstance2 = rowScopeInstance;
                startRestartGroup.endReplaceGroup();
                if (list2.size() < i) {
                    startRestartGroup.startReplaceGroup(-1365898938);
                    ComposerKt.sourceInformation(startRestartGroup, "319@21307L27");
                    SpacerKt.Spacer(RowScope.weight$default(rowScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null), startRestartGroup, 0);
                } else {
                    startRestartGroup.startReplaceGroup(585667511);
                }
                startRestartGroup.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                startRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                i4 = 0;
                it = it2;
                i3 = i6;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return EditorSheetsKt.ParameterFieldRows$lambda$100(list, i, map, map2, map3, function2, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: ParameterFieldRows$lambda$99$lambda$98$lambda$97$lambda$96$lambda$95 */
    static final Unit m130x9f5ce53d(Function2 function2, ParameterField parameterField, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function2.invoke(parameterField.getKey(), it);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:72:0x01f1, code lost:
    
        if (r5 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) goto L94;
     */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0334  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0325  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x02be  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void TextInputSheet(final com.example.xie.workbench.WorkbenchState r23, final com.example.xie.workbench.CreationMode r24, androidx.compose.runtime.Composer r25, final int r26) {
        /*
            Method dump skipped, instructions count: 847
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.EditorSheetsKt.TextInputSheet(com.example.xie.workbench.WorkbenchState, com.example.xie.workbench.CreationMode, androidx.compose.runtime.Composer, int):void");
    }

    private static final boolean TextInputSheet$lambda$104(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void TextInputSheet$lambda$105(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final String TextInputSheet$lambda$108(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    static final MutableState TextInputSheet$lambda$112$lambda$111(WorkbenchState workbenchState, CreationMode creationMode, String str) {
        String str2 = workbenchState.getPendingText().get(creationMode);
        if (str2 != null) {
            str = str2;
        }
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(str, null, 2, null);
    }

    private static final String TextInputSheet$lambda$113(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final boolean TextInputSheet$lambda$117(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void TextInputSheet$lambda$118(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final NoteFormulaMode TextInputSheet$lambda$121(MutableState<NoteFormulaMode> mutableState) {
        return mutableState.getValue();
    }

    static final Unit TextInputSheet$lambda$124$lambda$123(boolean z, WorkbenchState workbenchState, MutableState mutableState) {
        if (z) {
            TextInputSheet$lambda$118(mutableState, true);
        } else {
            workbenchState.setSheet(null);
        }
        return Unit.INSTANCE;
    }

    static final Unit TextInputSheet$lambda$130(final Integer num, final CreationMode creationMode, final WorkbenchState workbenchState, final MutableState mutableState, final MutableState mutableState2, final LessonElement lessonElement, final int i, Composer composer, int i2) {
        ComposerKt.sourceInformation(composer, "C341@22731L1009,341@22584L1156:EditorSheets.kt#o00eoc");
        if (!composer.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1077724842, i2, -1, "com.example.xie.workbench.TextInputSheet.<anonymous> (EditorSheets.kt:341)");
            }
            boolean z = (num == null || (creationMode == CreationMode.FONDANT && StringsKt.isBlank(TextInputSheet$lambda$113(mutableState)))) ? false : true;
            Modifier testTag = TestTagKt.testTag(Modifier.INSTANCE, "apply_text");
            ComposerKt.sourceInformationMarkerStart(composer, 606460859, "CC(remember):EditorSheets.kt#9igjgp");
            boolean changed = composer.changed(num) | composer.changedInstance(workbenchState) | composer.changed(creationMode.ordinal()) | composer.changed(mutableState) | composer.changed(mutableState2) | composer.changedInstance(lessonElement) | composer.changed(i);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                Function0 function0 = new Function0() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda51
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return EditorSheetsKt.TextInputSheet$lambda$130$lambda$129$lambda$128(num, workbenchState, creationMode, lessonElement, i, mutableState, mutableState2);
                    }
                };
                composer.updateRememberedValue(function0);
                rememberedValue = function0;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.PrimaryButton("确定", testTag, z, null, (Function0) rememberedValue, composer, 54, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit TextInputSheet$lambda$130$lambda$129$lambda$128(Integer num, WorkbenchState workbenchState, final CreationMode creationMode, final LessonElement lessonElement, final int i, final MutableState mutableState, final MutableState mutableState2) {
        if (num != null) {
            final int intValue = num.intValue();
            workbenchState.updateDraft(creationMode, new Function1() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda52
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return EditorSheetsKt.TextInputSheet$lambda$130$lambda$129$lambda$128$lambda$127(LessonElement.this, intValue, i, mutableState, creationMode, mutableState2, (EditorDraft) obj);
                }
            });
            workbenchState.discardPendingText(creationMode);
            workbenchState.finishEditorSheet$app(creationMode);
            if (creationMode == CreationMode.FONDANT) {
                WorkbenchState.persistChanges$default(workbenchState, "内容已保存", null, 2, null);
            }
            return Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }

    static final EditorDraft TextInputSheet$lambda$130$lambda$129$lambda$128$lambda$127(LessonElement lessonElement, final int i, int i2, MutableState mutableState, CreationMode creationMode, MutableState mutableState2, EditorDraft current) {
        EditorDraft copy;
        Intrinsics.checkNotNullParameter(current, "current");
        EditorDraft withEditedText = GridFormattingKt.withEditedText(current, TextInputSheet$lambda$113(mutableState));
        copy = withEditedText.copy((r29 & 1) != 0 ? withEditedText.mode : null, (r29 & 2) != 0 ? withEditedText.text : null, (r29 & 4) != 0 ? withEditedText.parameters : null, (r29 & 8) != 0 ? withEditedText.page : creationMode.isPageEditor() ? withEditedText.getPage() : 0, (r29 & 16) != 0 ? withEditedText.asset : creationMode == CreationMode.FONDANT ? "文字轮廓" : withEditedText.getAsset(), (r29 & 32) != 0 ? withEditedText.fontChoices : null, (r29 & 64) != 0 ? withEditedText.saved : false, (r29 & 128) != 0 ? withEditedText.desktopExtensions : null, (r29 & 256) != 0 ? withEditedText.writingEffects : null, (r29 & 512) != 0 ? withEditedText.baselineOverrides : null, (r29 & 1024) != 0 ? withEditedText.fondant : null, (r29 & 2048) != 0 ? withEditedText.grid : null, (r29 & 4096) != 0 ? withEditedText.note : NoteFormatting.copy$default(withEditedText.getNote(), null, null, TextInputSheet$lambda$121(mutableState2), 0.0f, 0.0f, 0.0f, null, 123, null), (r29 & 8192) != 0 ? withEditedText.lesson : null);
        if (lessonElement == null || i == i2) {
            return copy;
        }
        EditorDraft commitLessonEdit = LessonDocumentKt.commitLessonEdit(copy, current);
        return LessonDocumentKt.lessonTarget$default(commitLessonEdit, commitLessonEdit.getLesson().replaceElement(lessonElement.getId(), new Function1() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda48
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return EditorSheetsKt.m131xfc3451b1(i, (LessonElement) obj);
            }
        }), 0, null, 6, null);
    }

    /* renamed from: TextInputSheet$lambda$130$lambda$129$lambda$128$lambda$127$lambda$126 */
    static final LessonElement m131xfc3451b1(int i, LessonElement it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return LessonElement.copy$default(it, null, 0.0f, 0.0f, 0.0f, 0.0f, 0, 0, 0, 0, i, 0.0f, false, null, null, null, null, null, 0, 261631, null);
    }

    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v4 */
    static final Unit TextInputSheet$lambda$151(final CreationMode creationMode, final MutableState mutableState, final MutableState mutableState2, final WorkbenchState workbenchState, LessonElement lessonElement, boolean z, final MutableState mutableState3, Integer num, final MutableState mutableState4, ColumnScope SheetFrame, Composer composer, int i) {
        int i2;
        String str;
        String str2;
        Object obj;
        int i3;
        String str3;
        ?? r2;
        Composer composer2 = composer;
        Intrinsics.checkNotNullParameter(SheetFrame, "$this$SheetFrame");
        ComposerKt.sourceInformation(composer2, "C361@23789L23,361@23758L3208:EditorSheets.kt#o00eoc");
        if (composer2.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1529062696, i, -1, "com.example.xie.workbench.TextInputSheet.<anonymous> (EditorSheets.kt:361)");
            }
            Modifier noteDemoTarget = NoteDemoControlsKt.noteDemoTarget(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "输入与导入", composer2, 54);
            Arrangement.HorizontalOrVertical m1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C0747Dp.m8149constructorimpl(14.0f));
            ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(m1317spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer2, 6);
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer2, noteDemoTarget);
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
            Composer m4636constructorimpl = Updater.m4636constructorimpl(composer2);
            Updater.m4644setimpl(m4636constructorimpl, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(m4636constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(m4636constructorimpl, Integer.valueOf(hashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(m4636constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(m4636constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer2, 1190806280, "C388@26072L22,386@25874L60,391@26311L644,386@25850L1106:EditorSheets.kt#o00eoc");
            if (creationMode != CreationMode.FONDANT) {
                composer2.startReplaceGroup(1190750541);
                ComposerKt.sourceInformation(composer2, "367@24143L26,363@23974L161,367@24170L58,363@23921L307");
                boolean z2 = TextInputSheet$lambda$113(mutableState2).length() > 0;
                ComposerKt.sourceInformationMarkerStart(composer2, 1423891452, "CC(remember):EditorSheets.kt#9igjgp");
                boolean changed = composer2.changed(mutableState);
                Object rememberedValue = composer2.rememberedValue();
                if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function1() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda64
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return EditorSheetsKt.TextInputSheet$lambda$151$lambda$150$lambda$132$lambda$131(MutableState.this, (NoteFormulaMode) obj2);
                        }
                    };
                    composer2.updateRememberedValue(rememberedValue);
                }
                Function1 function1 = (Function1) rememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerStart(composer2, 1423886179, "CC(remember):EditorSheets.kt#9igjgp");
                CreationMode creationMode2 = creationMode;
                boolean changed2 = composer2.changed(mutableState2) | composer2.changedInstance(workbenchState) | composer2.changed(creationMode2.ordinal());
                Object rememberedValue2 = composer2.rememberedValue();
                if (changed2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue2 = new Function0() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda65
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return EditorSheetsKt.TextInputSheet$lambda$151$lambda$150$lambda$134$lambda$133(WorkbenchState.this, creationMode, mutableState2);
                        }
                    };
                    composer2.updateRememberedValue(rememberedValue2);
                }
                Function0 function0 = (Function0) rememberedValue2;
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerStart(composer2, 1423892348, "CC(remember):EditorSheets.kt#9igjgp");
                boolean changed3 = composer2.changed(mutableState2) | composer2.changedInstance(workbenchState) | composer2.changed(creationMode2.ordinal());
                Object rememberedValue3 = composer2.rememberedValue();
                if (changed3 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue3 = new Function1() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda67
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return EditorSheetsKt.TextInputSheet$lambda$151$lambda$150$lambda$136$lambda$135(WorkbenchState.this, creationMode, mutableState2, (String) obj2);
                        }
                    };
                    composer2.updateRememberedValue(rememberedValue3);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                str = "CC(remember):EditorSheets.kt#9igjgp";
                str2 = "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh";
                obj = null;
                i2 = 1167010400;
                TextImportActionsKt.TextImportActions(function1, z2, function0, (Function1) rememberedValue3, composer2, 0, 0);
            } else {
                i2 = 1167010400;
                str = "CC(remember):EditorSheets.kt#9igjgp";
                str2 = "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh";
                obj = null;
                composer2.startReplaceGroup(1167010400);
            }
            composer2.endReplaceGroup();
            if (lessonElement != null) {
                composer2.startReplaceGroup(1191119968);
                ComposerKt.sourceInformation(composer2, "368@24262L1312");
                Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, obj);
                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                Arrangement.HorizontalOrVertical m1317spacedBy0680j_42 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C0747Dp.m8149constructorimpl(12.0f));
                ComposerKt.sourceInformationMarkerStart(composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(m1317spacedBy0680j_42, centerVertically, composer2, 54);
                String str4 = str2;
                ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, str4);
                int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer2, fillMaxWidth$default);
                Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer2.startReusableNode();
                if (composer2.getInserting()) {
                    composer2.createNode(constructor2);
                } else {
                    composer2.useNode();
                }
                Composer m4636constructorimpl2 = Updater.m4636constructorimpl(composer2);
                Updater.m4644setimpl(m4636constructorimpl2, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4644setimpl(m4636constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4640initimpl(m4636constructorimpl2, Integer.valueOf(hashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4642reconcileimpl(m4636constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4644setimpl(m4636constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer2, 2114458345, "C370@24502L22,371@24607L19,370@24426L495,377@25133L22,376@24967L73,376@24938L622:EditorSheets.kt#o00eoc");
                Modifier noteDemoTarget2 = NoteDemoControlsKt.noteDemoTarget(TestTagKt.testTag(SizeKt.m1481heightInVpY3zN4$default(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), C0747Dp.m8149constructorimpl(48.0f), 0.0f, 2, null), "fixed_lines_toggle"), "固定行数", composer2, 48);
                boolean TextInputSheet$lambda$104 = TextInputSheet$lambda$104(mutableState3);
                Role m7361boximpl = Role.m7361boximpl(Role.INSTANCE.m7370getCheckboxo7Vup1c());
                String str5 = str;
                ComposerKt.sourceInformationMarkerStart(composer2, 483855007, str5);
                boolean changed4 = composer2.changed(mutableState3);
                Object rememberedValue4 = composer2.rememberedValue();
                if (changed4 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue4 = new Function1() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda68
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return EditorSheetsKt.m132x93705515(MutableState.this, ((Boolean) obj2).booleanValue());
                        }
                    };
                    composer2.updateRememberedValue(rememberedValue4);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                Modifier m1729toggleableoSLSa3U$default = ToggleableKt.m1729toggleableoSLSa3U$default(noteDemoTarget2, TextInputSheet$lambda$104, false, m7361boximpl, null, (Function1) rememberedValue4, 10, null);
                Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
                Arrangement.HorizontalOrVertical m1317spacedBy0680j_43 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C0747Dp.m8149constructorimpl(8.0f));
                ComposerKt.sourceInformationMarkerStart(composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(m1317spacedBy0680j_43, centerVertically2, composer2, 54);
                ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, str4);
                int hashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                CompositionLocalMap currentCompositionLocalMap3 = composer2.getCurrentCompositionLocalMap();
                Modifier materializeModifier3 = ComposedModifierKt.materializeModifier(composer2, m1729toggleableoSLSa3U$default);
                Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer2.startReusableNode();
                if (composer2.getInserting()) {
                    composer2.createNode(constructor3);
                } else {
                    composer2.useNode();
                }
                Composer m4636constructorimpl3 = Updater.m4636constructorimpl(composer2);
                Updater.m4644setimpl(m4636constructorimpl3, rowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4644setimpl(m4636constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4640initimpl(m4636constructorimpl3, Integer.valueOf(hashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4642reconcileimpl(m4636constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4644setimpl(m4636constructorimpl3, materializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer2, -1983725961, "C373@24771L54,374@24881L10,374@24846L57:EditorSheets.kt#o00eoc");
                CheckboxKt.Checkbox(TextInputSheet$lambda$104(mutableState3), null, null, false, null, null, composer, 48, 60);
                r2 = 1;
                LocalizedUiKt.m8673UiTextIbK3jfQ("固定行数", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getTitleSmall(), false, composer, 6, 0, 196606);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                String TextInputSheet$lambda$108 = TextInputSheet$lambda$108(mutableState4);
                Modifier noteDemoTarget3 = NoteDemoControlsKt.noteDemoTarget(TestTagKt.testTag(RowScope.weight$default(rowScopeInstance, SizeKt.m1500widthInVpY3zN4$default(Modifier.INSTANCE, 0.0f, C0747Dp.m8149constructorimpl(120.0f), 1, null), 1.0f, false, 2, null), "fixed_lines_count"), "教案行数", composer, 48);
                boolean TextInputSheet$lambda$1042 = TextInputSheet$lambda$104(mutableState3);
                boolean z3 = num == null;
                Function2<Composer, Integer, Unit> lambda$1496819882$app = num == null ? ComposableSingletons$EditorSheetsKt.INSTANCE.getLambda$1496819882$app() : null;
                KeyboardOptions keyboardOptions = new KeyboardOptions(0, (Boolean) null, KeyboardType.INSTANCE.m7835getNumberPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null);
                RoundedCornerShape m1755RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m1755RoundedCornerShape0680j_4(C0747Dp.m8149constructorimpl(12.0f));
                ComposerKt.sourceInformationMarkerStart(composer, 483866581, str5);
                boolean changed5 = composer.changed(mutableState4);
                Object rememberedValue5 = composer.rememberedValue();
                if (changed5 || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue5 = new Function1() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda69
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return EditorSheetsKt.m133x53c97b75(MutableState.this, (String) obj2);
                        }
                    };
                    composer.updateRememberedValue(rememberedValue5);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                str3 = str5;
                OutlinedTextFieldKt.OutlinedTextField(TextInputSheet$lambda$108, (Function1<? super String, Unit>) rememberedValue5, noteDemoTarget3, TextInputSheet$lambda$1042, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$EditorSheetsKt.INSTANCE.m8588getLambda$460570542$app(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) lambda$1496819882$app, z3, (VisualTransformation) null, keyboardOptions, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) m1755RoundedCornerShape0680j_4, (TextFieldColors) null, composer, 1572864, 12779520, 0, 6115248);
                composer2 = composer;
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endReplaceGroup();
                i3 = 1167010400;
            } else {
                i3 = i2;
                str3 = str;
                r2 = 1;
                composer2.startReplaceGroup(i3);
                composer2.endReplaceGroup();
            }
            if (workbenchState.getStorageError() != null) {
                composer2.startReplaceGroup(1192430090);
                ComposerKt.sourceInformation(composer2, "383@25630L26,383@25619L150");
                boolean z4 = !workbenchState.getStorageBusy();
                Modifier testTag = TestTagKt.testTag(Modifier.INSTANCE, "retry_input_save");
                ComposerKt.sourceInformationMarkerStart(composer2, 1423939036, str3);
                boolean changedInstance = composer2.changedInstance(workbenchState);
                Object rememberedValue6 = composer2.rememberedValue();
                if (changedInstance || rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue6 = new Function0() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda70
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return EditorSheetsKt.TextInputSheet$lambda$151$lambda$150$lambda$145$lambda$144(WorkbenchState.this);
                        }
                    };
                    composer2.updateRememberedValue(rememberedValue6);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ButtonKt.TextButton((Function0) rememberedValue6, testTag, z4, null, null, null, null, null, null, ComposableSingletons$EditorSheetsKt.INSTANCE.getLambda$1485151314$app(), composer, 805306416, 504);
                composer2 = composer;
            } else {
                composer2.startReplaceGroup(i3);
            }
            composer2.endReplaceGroup();
            final int i4 = creationMode != CreationMode.FONDANT ? AccessibilityNodeInfoCompat.EXTRA_DATA_TEXT_CHARACTER_LOCATION_ARG_MAX_LENGTH : Videoio.CAP_IMAGES;
            String TextInputSheet$lambda$113 = TextInputSheet$lambda$113(mutableState2);
            Modifier noteDemoTarget4 = NoteDemoControlsKt.noteDemoTarget(TestTagKt.testTag(SizeKt.m1481heightInVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, r2, null), z ? C0747Dp.m8149constructorimpl(0.0f) : C0747Dp.m8149constructorimpl(220.0f), 0.0f, 2, null), "editor_text"), "教案正文", composer2, 48);
            int i5 = z ? 2 : 7;
            RoundedCornerShape m1755RoundedCornerShape0680j_42 = RoundedCornerShapeKt.m1755RoundedCornerShape0680j_4(C0747Dp.m8149constructorimpl(14.0f));
            ComposerKt.sourceInformationMarkerStart(composer2, 1423946878, str3);
            boolean changed6 = composer2.changed(mutableState2) | composer2.changed(i4) | composer2.changedInstance(workbenchState) | composer2.changed(creationMode.ordinal());
            Object rememberedValue7 = composer2.rememberedValue();
            if (changed6 || rememberedValue7 == Composer.INSTANCE.getEmpty()) {
                rememberedValue7 = new Function1() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda71
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return EditorSheetsKt.TextInputSheet$lambda$151$lambda$150$lambda$147$lambda$146(i4, workbenchState, creationMode, mutableState2, (String) obj2);
                    }
                };
                composer2.updateRememberedValue(rememberedValue7);
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            OutlinedTextFieldKt.OutlinedTextField(TextInputSheet$lambda$113, (Function1<? super String, Unit>) rememberedValue7, noteDemoTarget4, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$EditorSheetsKt.INSTANCE.getLambda$812264008$app(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(-958412069, r2, new Function2() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda72
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return EditorSheetsKt.TextInputSheet$lambda$151$lambda$150$lambda$149(i4, workbenchState, mutableState2, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer2, 54), false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, false, 12, i5, (MutableInteractionSource) null, (Shape) m1755RoundedCornerShape0680j_42, (TextFieldColors) null, composer, 1572864, 100663680, 0, 5500856);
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

    static final Unit TextInputSheet$lambda$151$lambda$150$lambda$134$lambda$133(WorkbenchState workbenchState, CreationMode creationMode, MutableState mutableState) {
        mutableState.setValue("");
        workbenchState.editPendingText(creationMode, TextInputSheet$lambda$113(mutableState));
        workbenchState.getSessionLog().record("编辑", creationMode.getLabel() + "：清除输入内容");
        return Unit.INSTANCE;
    }

    static final Unit TextInputSheet$lambda$151$lambda$150$lambda$132$lambda$131(MutableState mutableState, NoteFormulaMode value) {
        Intrinsics.checkNotNullParameter(value, "value");
        mutableState.setValue(value);
        return Unit.INSTANCE;
    }

    static final Unit TextInputSheet$lambda$151$lambda$150$lambda$136$lambda$135(WorkbenchState workbenchState, CreationMode creationMode, MutableState mutableState, String imported) {
        Intrinsics.checkNotNullParameter(imported, "imported");
        mutableState.setValue(imported);
        workbenchState.editPendingText(creationMode, TextInputSheet$lambda$113(mutableState));
        return Unit.INSTANCE;
    }

    /* renamed from: TextInputSheet$lambda$151$lambda$150$lambda$143$lambda$138$lambda$137 */
    static final Unit m132x93705515(MutableState mutableState, boolean z) {
        TextInputSheet$lambda$105(mutableState, z);
        return Unit.INSTANCE;
    }

    /* renamed from: TextInputSheet$lambda$151$lambda$150$lambda$143$lambda$142$lambda$141 */
    static final Unit m133x53c97b75(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.length() <= 3) {
            String str = it;
            int i = 0;
            while (true) {
                if (i >= str.length()) {
                    mutableState.setValue(it);
                    break;
                }
                char charAt = str.charAt(i);
                if ('0' > charAt || charAt >= ':') {
                    break;
                }
                i++;
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit TextInputSheet$lambda$151$lambda$150$lambda$145$lambda$144(WorkbenchState workbenchState) {
        workbenchState.retryLocalSave();
        return Unit.INSTANCE;
    }

    static final Unit TextInputSheet$lambda$151$lambda$150$lambda$147$lambda$146(int i, WorkbenchState workbenchState, CreationMode creationMode, MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(StringsKt.take(it, i));
        workbenchState.editPendingText(creationMode, TextInputSheet$lambda$113(mutableState));
        return Unit.INSTANCE;
    }

    static final Unit TextInputSheet$lambda$151$lambda$150$lambda$149(int i, WorkbenchState workbenchState, MutableState mutableState, Composer composer, int i2) {
        String str;
        ComposerKt.sourceInformation(composer, "C393@26438L499:EditorSheets.kt#o00eoc");
        if (!composer.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-958412069, i2, -1, "com.example.xie.workbench.TextInputSheet.<anonymous>.<anonymous>.<anonymous> (EditorSheets.kt:393)");
            }
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Arrangement.HorizontalOrVertical m1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C0747Dp.m8149constructorimpl(8.0f));
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(m1317spacedBy0680j_4, centerVertically, composer, 54);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, fillMaxWidth$default);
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
            Composer m4636constructorimpl = Updater.m4636constructorimpl(composer);
            Updater.m4644setimpl(m4636constructorimpl, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(m4636constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(m4636constructorimpl, Integer.valueOf(hashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(m4636constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(m4636constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 444071786, "C394@26593L66,395@26684L231:EditorSheets.kt#o00eoc");
            LocalizedUiKt.m8673UiTextIbK3jfQ(TextInputSheet$lambda$113(mutableState).length() + " / " + i, RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, null, false, composer, 0, 3072, 253948);
            if (workbenchState.getStorageError() != null) {
                str = "草稿保存失败";
            } else {
                str = workbenchState.getStorageBusy() ? "保存中…" : "";
            }
            LocalizedUiKt.m8673UiTextIbK3jfQ(str, null, CloudColors.INSTANCE.m8559getMuted0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, null, false, composer, KyberEngine.KyberPolyBytes, 3072, 253946);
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

    static final Unit TextInputSheet$lambda$153$lambda$152(MutableState mutableState) {
        TextInputSheet$lambda$118(mutableState, false);
        return Unit.INSTANCE;
    }

    static final Unit TextInputSheet$lambda$155$lambda$154(WorkbenchState workbenchState, CreationMode creationMode, MutableState mutableState) {
        TextInputSheet$lambda$118(mutableState, false);
        workbenchState.discardPendingText(creationMode);
        workbenchState.setSheet(null);
        return Unit.INSTANCE;
    }

    private static final void DiscardDialog(final Function0<Unit> function0, final Function0<Unit> function02, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Composer startRestartGroup = composer.startRestartGroup(-306078441);
        ComposerKt.sourceInformation(startRestartGroup, "C(DiscardDialog)N(onCancel,onDiscard)410@27286L57,410@27361L41,409@27190L213:EditorSheets.kt#o00eoc");
        if ((i & 6) == 0) {
            i2 = i | (startRestartGroup.changedInstance(function0) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changedInstance(function02) ? 32 : 16;
        }
        if (!startRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-306078441, i2, -1, "com.example.xie.workbench.DiscardDialog (EditorSheets.kt:408)");
            }
            composer2 = startRestartGroup;
            AndroidAlertDialog_androidKt.m2334AlertDialogOix01E0(function0, ComposableLambdaKt.rememberComposableLambda(1728476623, true, new Function2() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda22
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return EditorSheetsKt.DiscardDialog$lambda$157(Function0.this, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, startRestartGroup, 54), null, ComposableLambdaKt.rememberComposableLambda(-2095134323, true, new Function2() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda33
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return EditorSheetsKt.DiscardDialog$lambda$158(Function0.this, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, startRestartGroup, 54), null, ComposableSingletons$EditorSheetsKt.INSTANCE.m8586getLambda$1623777973$app(), null, null, 0L, 0L, 0L, 0L, 0.0f, null, composer2, (i2 & 14) | 199728, 0, 16340);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda44
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return EditorSheetsKt.DiscardDialog$lambda$159(Function0.this, function02, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit DiscardDialog$lambda$157(Function0 function0, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C410@27288L53:EditorSheets.kt#o00eoc");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1728476623, i, -1, "com.example.xie.workbench.DiscardDialog.<anonymous> (EditorSheets.kt:410)");
            }
            ButtonKt.TextButton(function0, null, false, null, null, null, null, null, null, ComposableSingletons$EditorSheetsKt.INSTANCE.getLambda$660206770$app(), composer, 805306368, Videoio.CAP_PROP_XI_DEBOUNCE_POL);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit DiscardDialog$lambda$158(Function0 function0, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C410@27363L37:EditorSheets.kt#o00eoc");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2095134323, i, -1, "com.example.xie.workbench.DiscardDialog.<anonymous> (EditorSheets.kt:410)");
            }
            ButtonKt.TextButton(function0, null, false, null, null, null, null, null, null, ComposableSingletons$EditorSheetsKt.INSTANCE.getLambda$1131563120$app(), composer, 805306368, Videoio.CAP_PROP_XI_DEBOUNCE_POL);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    private static final void WritingSetupSheet(final WorkbenchState workbenchState, Composer composer, final int i) {
        int i2;
        ScopeUpdateScope scopeUpdateScope;
        Function2<? super Composer, ? super Integer, Unit> function2;
        MotionController motion;
        final MotionController.WritingStep writingStep;
        Composer startRestartGroup = composer.startRestartGroup(1279022925);
        ComposerKt.sourceInformation(startRestartGroup, "C(WritingSetupSheet)N(state)416@27551L18,416@27578L114,418@27694L149,416@27534L309:EditorSheets.kt#o00eoc");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(workbenchState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1279022925, i2, -1, "com.example.xie.workbench.WritingSetupSheet (EditorSheets.kt:414)");
            }
            MachineConnectionState machine = workbenchState.getMachine();
            if (machine == null || (motion = machine.getMotion()) == null || (writingStep = motion.getWritingStep()) == null) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                scopeUpdateScope = startRestartGroup.endRestartGroup();
                if (scopeUpdateScope != null) {
                    function2 = new Function2() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda66
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return EditorSheetsKt.WritingSetupSheet$lambda$160(WorkbenchState.this, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    };
                    scopeUpdateScope.updateScope(function2);
                }
                return;
            }
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 780388895, "CC(remember):EditorSheets.kt#9igjgp");
            boolean changedInstance = startRestartGroup.changedInstance(workbenchState);
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda77
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return EditorSheetsKt.WritingSetupSheet$lambda$162$lambda$161(WorkbenchState.this);
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            SheetFrame("书写", (Function0) rememberedValue, ComposableLambdaKt.rememberComposableLambda(165914768, true, new Function2() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda88
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return EditorSheetsKt.WritingSetupSheet$lambda$165(MotionController.WritingStep.this, workbenchState, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, startRestartGroup, 54), false, ComposableLambdaKt.rememberComposableLambda(-994574786, true, new Function3() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda89
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return EditorSheetsKt.WritingSetupSheet$lambda$166(WorkbenchState.this, writingStep, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, startRestartGroup, 54), startRestartGroup, 24966, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        scopeUpdateScope = startRestartGroup.endRestartGroup();
        if (scopeUpdateScope != null) {
            function2 = new Function2() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return EditorSheetsKt.WritingSetupSheet$lambda$167(WorkbenchState.this, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            };
            scopeUpdateScope.updateScope(function2);
        }
    }

    static final Unit WritingSetupSheet$lambda$162$lambda$161(WorkbenchState workbenchState) {
        workbenchState.setSheet(null);
        return Unit.INSTANCE;
    }

    static final Unit WritingSetupSheet$lambda$165(MotionController.WritingStep writingStep, final WorkbenchState workbenchState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C417@27660L26,417@27588L98:EditorSheets.kt#o00eoc");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(165914768, i, -1, "com.example.xie.workbench.WritingSetupSheet.<anonymous> (EditorSheets.kt:417)");
            }
            String actionLabel = writingStep.getActionLabel();
            Modifier testTag = TestTagKt.testTag(Modifier.INSTANCE, "writing_setup_action");
            ComposerKt.sourceInformationMarkerStart(composer, 530304746, "CC(remember):EditorSheets.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(workbenchState);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda50
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return EditorSheetsKt.WritingSetupSheet$lambda$165$lambda$164$lambda$163(WorkbenchState.this);
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.PrimaryButton(actionLabel, testTag, false, null, (Function0) rememberedValue, composer, 48, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit WritingSetupSheet$lambda$165$lambda$164$lambda$163(WorkbenchState workbenchState) {
        workbenchState.openWritingSetup();
        return Unit.INSTANCE;
    }

    static final Unit WritingSetupSheet$lambda$166(WorkbenchState workbenchState, MotionController.WritingStep writingStep, ColumnScope SheetFrame, Composer composer, int i) {
        String hint;
        MotionController motion;
        Intrinsics.checkNotNullParameter(SheetFrame, "$this$SheetFrame");
        ComposerKt.sourceInformation(composer, "C419@27816L10,419@27704L133:EditorSheets.kt#o00eoc");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-994574786, i, -1, "com.example.xie.workbench.WritingSetupSheet.<anonymous> (EditorSheets.kt:419)");
            }
            MachineConnectionState machine = workbenchState.getMachine();
            if (machine == null || (motion = machine.getMotion()) == null || (hint = motion.getWritingHint()) == null) {
                hint = writingStep.getHint();
            }
            LocalizedUiKt.m8673UiTextIbK3jfQ(hint, TestTagKt.testTag(Modifier.INSTANCE, "writing_setup_reason"), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodyLarge(), false, composer, 48, 0, 196604);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    private static final void ConfirmationSheet(final WorkbenchState workbenchState, Composer composer, final int i) {
        int i2;
        Composer startRestartGroup = composer.startRestartGroup(-1235707263);
        ComposerKt.sourceInformation(startRestartGroup, "C(ConfirmationSheet)N(state)427@28018L22,427@28051L241,429@28294L776,427@27997L1073:EditorSheets.kt#o00eoc");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(workbenchState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1235707263, i2, -1, "com.example.xie.workbench.ConfirmationSheet (EditorSheets.kt:424)");
            }
            final CreationMode currentMode = workbenchState.currentMode();
            final EditorDraft editorDraft = (EditorDraft) MapsKt.getValue(workbenchState.getDrafts(), currentMode);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -2103700553, "CC(remember):EditorSheets.kt#9igjgp");
            boolean changedInstance = startRestartGroup.changedInstance(workbenchState);
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return EditorSheetsKt.ConfirmationSheet$lambda$169$lambda$168(WorkbenchState.this);
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            SheetFrame("确认演示任务", (Function0) rememberedValue, ComposableLambdaKt.rememberComposableLambda(1946151876, true, new Function2() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return EditorSheetsKt.ConfirmationSheet$lambda$172(WorkbenchState.this, editorDraft, currentMode, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, startRestartGroup, 54), false, ComposableLambdaKt.rememberComposableLambda(785662322, true, new Function3() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return EditorSheetsKt.ConfirmationSheet$lambda$178(WorkbenchState.this, currentMode, editorDraft, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, startRestartGroup, 54), startRestartGroup, 24966, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return EditorSheetsKt.ConfirmationSheet$lambda$179(WorkbenchState.this, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit ConfirmationSheet$lambda$169$lambda$168(WorkbenchState workbenchState) {
        workbenchState.setSheet(null);
        return Unit.INSTANCE;
    }

    static final Unit ConfirmationSheet$lambda$172(final WorkbenchState workbenchState, EditorDraft editorDraft, final CreationMode creationMode, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C428@28261L25,428@28061L225:EditorSheets.kt#o00eoc");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1946151876, i, -1, "com.example.xie.workbench.ConfirmationSheet.<anonymous> (EditorSheets.kt:428)");
            }
            boolean z = workbenchState.getMachine() == null && workbenchState.getConnected() && workbenchState.getActiveTask() == null && workbenchState.hasContent(editorDraft) && workbenchState.canConfirmPath(creationMode);
            Modifier testTag = TestTagKt.testTag(Modifier.INSTANCE, "start_demo");
            ComposerKt.sourceInformationMarkerStart(composer, 1941185821, "CC(remember):EditorSheets.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(workbenchState) | composer.changed(creationMode.ordinal());
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda26
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return EditorSheetsKt.ConfirmationSheet$lambda$172$lambda$171$lambda$170(WorkbenchState.this, creationMode);
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.PrimaryButton("开始演示", testTag, z, null, (Function0) rememberedValue, composer, 54, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit ConfirmationSheet$lambda$172$lambda$171$lambda$170(WorkbenchState workbenchState, CreationMode creationMode) {
        workbenchState.startDemo(creationMode);
        return Unit.INSTANCE;
    }

    static final Unit ConfirmationSheet$lambda$178(final WorkbenchState workbenchState, final CreationMode creationMode, final EditorDraft editorDraft, ColumnScope SheetFrame, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(SheetFrame, "$this$SheetFrame");
        ComposerKt.sourceInformation(composer, "C430@28314L344,430@28304L354,435@28705L10,435@28667L73:EditorSheets.kt#o00eoc");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(785662322, i, -1, "com.example.xie.workbench.ConfirmationSheet.<anonymous> (EditorSheets.kt:430)");
            }
            ComponentsKt.m8569CloudCard3Q90X8A(null, 0L, 0.0f, 0.0f, ComposableLambdaKt.rememberComposableLambda(971587724, true, new Function3() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda34
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return EditorSheetsKt.ConfirmationSheet$lambda$178$lambda$173(CreationMode.this, editorDraft, workbenchState, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer, 54), composer, 24576, 15);
            LocalizedUiKt.m8673UiTextIbK3jfQ("仅演示，不控制机器", null, CloudColors.INSTANCE.m8559getMuted0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodySmall(), false, composer, 390, 0, 196602);
            Composer composer2 = composer;
            if (workbenchState.getConnected()) {
                composer2.startReplaceGroup(-1933597136);
            } else {
                composer2.startReplaceGroup(-892737289);
                ComposerKt.sourceInformation(composer2, "436@28833L39,436@28771L101");
                String str = workbenchState.getMachine() != null ? "连接设备" : "连接演示设备";
                ComposerKt.sourceInformationMarkerStart(composer2, -892735367, "CC(remember):EditorSheets.kt#9igjgp");
                boolean changedInstance = composer2.changedInstance(workbenchState);
                Object rememberedValue = composer2.rememberedValue();
                if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function0() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda35
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return EditorSheetsKt.ConfirmationSheet$lambda$178$lambda$175$lambda$174(WorkbenchState.this);
                        }
                    };
                    composer2.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComponentsKt.SecondaryButton(str, null, false, false, (Function0) rememberedValue, composer, 0, 14);
                composer2 = composer;
            }
            composer2.endReplaceGroup();
            if (workbenchState.getActiveTask() == null) {
                composer2.startReplaceGroup(-1933597136);
            } else {
                composer2.startReplaceGroup(-1904911689);
                ComposerKt.sourceInformation(composer2, "438@28925L18,439@28982L72,439@28956L98");
                ComponentsKt.Notice("请先结束当前任务", null, false, composer2, 6, 6);
                ComposerKt.sourceInformationMarkerStart(composer2, -892730566, "CC(remember):EditorSheets.kt#9igjgp");
                boolean changedInstance2 = composer2.changedInstance(workbenchState);
                Object rememberedValue2 = composer2.rememberedValue();
                if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue2 = new Function0() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda36
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return EditorSheetsKt.ConfirmationSheet$lambda$178$lambda$177$lambda$176(WorkbenchState.this);
                        }
                    };
                    composer2.updateRememberedValue(rememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComponentsKt.SecondaryButton("查看当前任务", null, false, false, (Function0) rememberedValue2, composer, 6, 14);
                composer2 = composer;
            }
            composer2.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit ConfirmationSheet$lambda$178$lambda$173(CreationMode creationMode, EditorDraft editorDraft, WorkbenchState workbenchState, ColumnScope CloudCard, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(CloudCard, "$this$CloudCard");
        ComposerKt.sourceInformation(composer, "C431@28374L10,431@28328L69,432@28410L140,433@28610L10,433@28563L85:EditorSheets.kt#o00eoc");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(971587724, i, -1, "com.example.xie.workbench.ConfirmationSheet.<anonymous>.<anonymous> (EditorSheets.kt:431)");
            }
            LocalizedUiKt.m8673UiTextIbK3jfQ(creationMode.getLabel() + "创作", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getTitleMedium(), false, composer, 0, 0, 196606);
            LocalizedUiKt.m8673UiTextIbK3jfQ(EditorScreensKt.measureLabel(editorDraft.getParameters().getWidth()) + " × " + EditorScreensKt.measureLabel(editorDraft.getParameters().getHeight()) + " mm · " + workbenchState.pageCount(editorDraft) + " 页", null, CloudColors.INSTANCE.m8559getMuted0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composer, KyberEngine.KyberPolyBytes, 0, 262138);
            LocalizedUiKt.m8673UiTextIbK3jfQ("字体：" + editorDraft.getFont(), null, CloudColors.INSTANCE.m8559getMuted0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodySmall(), false, composer, KyberEngine.KyberPolyBytes, 0, 196602);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit ConfirmationSheet$lambda$178$lambda$175$lambda$174(WorkbenchState workbenchState) {
        workbenchState.navigate(Route.DEVICE_DETAIL);
        return Unit.INSTANCE;
    }

    static final Unit ConfirmationSheet$lambda$178$lambda$177$lambda$176(WorkbenchState workbenchState) {
        workbenchState.setSelectedTaskId(workbenchState.getActiveTaskId());
        workbenchState.navigate(Route.RUN);
        return Unit.INSTANCE;
    }

    private static final void TrialConfirmationSheet(final WorkbenchState workbenchState, Composer composer, final int i) {
        int i2;
        final WorkbenchState workbenchState2;
        Composer startRestartGroup = composer.startRestartGroup(-1319543013);
        ComposerKt.sourceInformation(startRestartGroup, "C(TrialConfirmationSheet)N(state)451@29408L18,451@29434L207,453@29643L1000,451@29390L1253:EditorSheets.kt#o00eoc");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(workbenchState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1319543013, i2, -1, "com.example.xie.workbench.TrialConfirmationSheet (EditorSheets.kt:445)");
            }
            final CreationMode currentMode = workbenchState.currentMode();
            final EditorDraft editorDraft = (EditorDraft) MapsKt.getValue(workbenchState.getDrafts(), currentMode);
            WorkbenchState.WritingResult trialWritingResult = currentMode == CreationMode.FONDANT ? null : workbenchState.trialWritingResult(editorDraft);
            final PathDocument document = trialWritingResult != null ? trialWritingResult.getDocument() : null;
            final String trialPathMessage = workbenchState.trialPathMessage(currentMode);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1065472467, "CC(remember):EditorSheets.kt#9igjgp");
            boolean changedInstance = startRestartGroup.changedInstance(workbenchState);
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda27
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return EditorSheetsKt.TrialConfirmationSheet$lambda$181$lambda$180(WorkbenchState.this);
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            workbenchState2 = workbenchState;
            SheetFrame("试写确认", (Function0) rememberedValue, ComposableLambdaKt.rememberComposableLambda(250699704, true, new Function2() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda28
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return EditorSheetsKt.TrialConfirmationSheet$lambda$184(WorkbenchState.this, currentMode, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, startRestartGroup, 54), false, ComposableLambdaKt.rememberComposableLambda(762668746, true, new Function3() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda29
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return EditorSheetsKt.TrialConfirmationSheet$lambda$190(PathDocument.this, trialPathMessage, editorDraft, workbenchState2, currentMode, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, startRestartGroup, 54), startRestartGroup, 24966, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            workbenchState2 = workbenchState;
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda30
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return EditorSheetsKt.TrialConfirmationSheet$lambda$191(WorkbenchState.this, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit TrialConfirmationSheet$lambda$181$lambda$180(WorkbenchState workbenchState) {
        workbenchState.setSheet(null);
        return Unit.INSTANCE;
    }

    static final Unit TrialConfirmationSheet$lambda$184(final WorkbenchState workbenchState, CreationMode creationMode, Composer composer, int i) {
        MotionController motion;
        ComposerKt.sourceInformation(composer, "C452@29606L29,452@29444L191:EditorSheets.kt#o00eoc");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(250699704, i, -1, "com.example.xie.workbench.TrialConfirmationSheet.<anonymous> (EditorSheets.kt:452)");
            }
            Modifier testTag = TestTagKt.testTag(Modifier.INSTANCE, "start_trial_write");
            MachineConnectionState machine = workbenchState.getMachine();
            boolean z = (machine == null || (motion = machine.getMotion()) == null || !motion.getCanStartTrialWrite() || !workbenchState.canConfirmTrial(creationMode) || workbenchState.getLaserMode()) ? false : true;
            ComposerKt.sourceInformationMarkerStart(composer, 404252501, "CC(remember):EditorSheets.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(workbenchState);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda24
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return EditorSheetsKt.TrialConfirmationSheet$lambda$184$lambda$183$lambda$182(WorkbenchState.this);
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.PrimaryButton("确认试写", testTag, z, null, (Function0) rememberedValue, composer, 54, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit TrialConfirmationSheet$lambda$184$lambda$183$lambda$182(WorkbenchState workbenchState) {
        workbenchState.prepareTrialWriting();
        return Unit.INSTANCE;
    }

    static final Unit TrialConfirmationSheet$lambda$190(PathDocument pathDocument, String str, EditorDraft editorDraft, final WorkbenchState workbenchState, final CreationMode creationMode, ColumnScope SheetFrame, Composer composer, int i) {
        int i2;
        int i3;
        Intrinsics.checkNotNullParameter(SheetFrame, "$this$SheetFrame");
        ComposerKt.sourceInformation(composer, "C454@29653L167,457@29871L10,457@29829L77:EditorSheets.kt#o00eoc");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(762668746, i, -1, "com.example.xie.workbench.TrialConfirmationSheet.<anonymous> (EditorSheets.kt:454)");
            }
            ComponentsKt.m8569CloudCard3Q90X8A(TestTagKt.testTag(Modifier.INSTANCE, "trial_fixed_text"), 0L, 0.0f, 0.0f, ComposableSingletons$EditorSheetsKt.INSTANCE.getLambda$1057343472$app(), composer, 24582, 14);
            LocalizedUiKt.m8673UiTextIbK3jfQ("使用当前字体和排版，原文不变", null, CloudColors.INSTANCE.m8559getMuted0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodySmall(), false, composer, 390, 0, 196602);
            Composer composer2 = composer;
            if (pathDocument == null || str != null) {
                i2 = 258209400;
                composer2.startReplaceGroup(258209400);
            } else {
                composer2.startReplaceGroup(-1514732821);
                ComposerKt.sourceInformation(composer2, "458@29948L129");
                i2 = 258209400;
                PathPreviewKt.RealPathPreview(TrialWritePolicy.INSTANCE.draft(editorDraft), pathDocument, null, TestTagKt.testTag(SizeKt.m1479height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), C0747Dp.m8149constructorimpl(220.0f)), "trial_path_preview"), false, false, false, null, 0.0f, composer, 3456, 496);
                composer2 = composer;
            }
            composer2.endReplaceGroup();
            if (str == null) {
                composer2.startReplaceGroup(288065530);
            } else {
                composer2.startReplaceGroup(288065531);
                ComposerKt.sourceInformation(composer2, "*459@30100L23");
                ComponentsKt.Notice(str, null, true, composer, KyberEngine.KyberPolyBytes, 2);
                composer2 = composer;
            }
            composer2.endReplaceGroup();
            if (workbenchState.usesRealPath(editorDraft) || creationMode == CreationMode.FONDANT) {
                i3 = i2;
                composer2.startReplaceGroup(i3);
            } else {
                composer2.startReplaceGroup(-1514725121);
                ComposerKt.sourceInformation(composer2, "460@30216L28,460@30191L53");
                ComposerKt.sourceInformationMarkerStart(composer2, -1514724346, "CC(remember):EditorSheets.kt#9igjgp");
                boolean changedInstance = composer2.changedInstance(workbenchState) | composer2.changed(creationMode.ordinal());
                Object rememberedValue = composer2.rememberedValue();
                if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function0() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda42
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return EditorSheetsKt.TrialConfirmationSheet$lambda$190$lambda$187$lambda$186(WorkbenchState.this, creationMode);
                        }
                    };
                    composer2.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                i3 = i2;
                ComponentsKt.SecondaryButton("使用内置字体", null, false, false, (Function0) rememberedValue, composer, 6, 14);
                composer2 = composer;
            }
            composer2.endReplaceGroup();
            if (workbenchState.getLaserMode()) {
                composer2.startReplaceGroup(-1514722551);
                ComposerKt.sourceInformation(composer2, "461@30272L31");
                ComponentsKt.Notice("请切换为书写模式", null, true, composer2, 390, 2);
            } else {
                composer2.startReplaceGroup(i3);
            }
            composer2.endReplaceGroup();
            MachineConnectionState machine = workbenchState.getMachine();
            MotionController motion = machine != null ? machine.getMotion() : null;
            if (workbenchState.getMachine() == null) {
                composer2.startReplaceGroup(-1514718679);
                ComposerKt.sourceInformation(composer2, "464@30393L31");
                ComponentsKt.Notice("演示设备不能试写", null, true, composer2, 390, 2);
                composer2.endReplaceGroup();
            } else if (!workbenchState.getConnected()) {
                composer2.startReplaceGroup(-1514716666);
                ComposerKt.sourceInformation(composer2, "465@30478L37,465@30455L60");
                ComposerKt.sourceInformationMarkerStart(composer2, -1514715953, "CC(remember):EditorSheets.kt#9igjgp");
                boolean changedInstance2 = composer2.changedInstance(workbenchState);
                Object rememberedValue2 = composer2.rememberedValue();
                if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue2 = new Function0() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda43
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return EditorSheetsKt.TrialConfirmationSheet$lambda$190$lambda$189$lambda$188(WorkbenchState.this);
                        }
                    };
                    composer2.updateRememberedValue(rememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComponentsKt.SecondaryButton("连接设备", null, false, false, (Function0) rememberedValue2, composer2, 6, 14);
                composer2.endReplaceGroup();
            } else if (motion == null) {
                composer2.startReplaceGroup(-1514713914);
                ComposerKt.sourceInformation(composer2, "466@30542L28");
                ComponentsKt.Notice("机器未就绪", null, true, composer2, 390, 2);
                composer2.endReplaceGroup();
            } else {
                if (motion.getBusy()) {
                    composer2.startReplaceGroup(-1514712183);
                    ComposerKt.sourceInformation(composer2, "467@30596L31");
                    ComponentsKt.Notice("请先结束当前任务", null, true, composer2, 390, 2);
                } else {
                    composer2.startReplaceGroup(i3);
                }
                composer2.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit TrialConfirmationSheet$lambda$190$lambda$187$lambda$186(WorkbenchState workbenchState, CreationMode creationMode) {
        workbenchState.useBundledFont(creationMode);
        return Unit.INSTANCE;
    }

    static final Unit TrialConfirmationSheet$lambda$190$lambda$189$lambda$188(WorkbenchState workbenchState) {
        workbenchState.navigate(Route.DEVICE_DETAIL);
        return Unit.INSTANCE;
    }

    private static final void CharacterSelectionSheet(final WorkbenchState workbenchState, Composer composer, final int i) {
        int i2;
        Composer startRestartGroup = composer.startRestartGroup(1304453935);
        ComposerKt.sourceInformation(startRestartGroup, "C(CharacterSelectionSheet)N(state)474@30754L60,474@30737L77,475@30840L22,475@30873L153,475@31028L197,475@30819L406:EditorSheets.kt#o00eoc");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(workbenchState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1304453935, i2, -1, "com.example.xie.workbench.CharacterSelectionSheet (EditorSheets.kt:473)");
            }
            Object[] objArr = new Object[0];
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -550215413, "CC(remember):EditorSheets.kt#9igjgp");
            boolean changedInstance = startRestartGroup.changedInstance(workbenchState);
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda37
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        MutableState mutableStateOf$default;
                        mutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(WorkbenchState.this.characterEffects().getWidthCharacters(), null, 2, null);
                        return mutableStateOf$default;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final MutableState mutableState = (MutableState) RememberSaveableKt.rememberSaveable(objArr, (Function0) rememberedValue, startRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -550212699, "CC(remember):EditorSheets.kt#9igjgp");
            boolean changedInstance2 = startRestartGroup.changedInstance(workbenchState);
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda38
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return EditorSheetsKt.CharacterSelectionSheet$lambda$197$lambda$196(WorkbenchState.this);
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            SheetFrame("选择普通字符", (Function0) rememberedValue2, ComposableLambdaKt.rememberComposableLambda(-1557629390, true, new Function2() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda39
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return EditorSheetsKt.CharacterSelectionSheet$lambda$201(WorkbenchState.this, mutableState, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, startRestartGroup, 54), false, ComposableLambdaKt.rememberComposableLambda(1428509024, true, new Function3() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda40
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return EditorSheetsKt.CharacterSelectionSheet$lambda$204(MutableState.this, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, startRestartGroup, 54), startRestartGroup, 24966, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda41
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return EditorSheetsKt.CharacterSelectionSheet$lambda$205(WorkbenchState.this, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final String CharacterSelectionSheet$lambda$194(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    static final Unit CharacterSelectionSheet$lambda$197$lambda$196(WorkbenchState workbenchState) {
        workbenchState.setSheet(null);
        return Unit.INSTANCE;
    }

    static final Unit CharacterSelectionSheet$lambda$201(final WorkbenchState workbenchState, final MutableState mutableState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C475@30939L85,475@30875L149:EditorSheets.kt#o00eoc");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1557629390, i, -1, "com.example.xie.workbench.CharacterSelectionSheet.<anonymous> (EditorSheets.kt:475)");
            }
            Modifier testTag = TestTagKt.testTag(Modifier.INSTANCE, "save_width_characters");
            ComposerKt.sourceInformationMarkerStart(composer, 2061744711, "CC(remember):EditorSheets.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(workbenchState) | composer.changed(mutableState);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda47
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return EditorSheetsKt.CharacterSelectionSheet$lambda$201$lambda$200$lambda$199(WorkbenchState.this, mutableState);
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.PrimaryButton("确认字符", testTag, false, null, (Function0) rememberedValue, composer, 54, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit CharacterSelectionSheet$lambda$201$lambda$200$lambda$199(WorkbenchState workbenchState, final MutableState mutableState) {
        workbenchState.updateCharacterEffects(new Function1() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda25
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return EditorSheetsKt.m129x9bdc8c1a(MutableState.this, (WritingEffects) obj);
            }
        });
        workbenchState.setSheet(null);
        return Unit.INSTANCE;
    }

    /* renamed from: CharacterSelectionSheet$lambda$201$lambda$200$lambda$199$lambda$198 */
    static final WritingEffects m129x9bdc8c1a(MutableState mutableState, WritingEffects it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return WritingEffects.copy$default(it, 0, 0, 0, 0.0f, 0.0f, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, CharacterSelectionSheet$lambda$194(mutableState), 0.0f, 0.0f, 0, false, 0, false, 0, null, false, 0, false, 0, false, 0, false, 0, false, 0, null, null, -65537, 31, null);
    }

    static final Unit CharacterSelectionSheet$lambda$204(final MutableState mutableState, ColumnScope SheetFrame, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(SheetFrame, "$this$SheetFrame");
        ComposerKt.sourceInformation(composer, "C476@31062L10,476@31125L25,476@31038L181:EditorSheets.kt#o00eoc");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1428509024, i, -1, "com.example.xie.workbench.CharacterSelectionSheet.<anonymous> (EditorSheets.kt:476)");
            }
            String CharacterSelectionSheet$lambda$194 = CharacterSelectionSheet$lambda$194(mutableState);
            ComposerKt.sourceInformationMarkerStart(composer, -1592361558, "CC(remember):EditorSheets.kt#9igjgp");
            boolean changed = composer.changed(mutableState);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda55
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return EditorSheetsKt.CharacterSelectionSheet$lambda$204$lambda$203$lambda$202(MutableState.this, (String) obj);
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            OutlinedTextFieldKt.OutlinedTextField(CharacterSelectionSheet$lambda$194, (Function1<? super String, Unit>) rememberedValue, NoteDemoControlsKt.noteDemoTarget(TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "width_characters"), "需要调整的字符", composer, 54), false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$EditorSheetsKt.INSTANCE.getLambda$180628102$app(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$EditorSheetsKt.INSTANCE.getLambda$1444651033$app(), false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, false, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, composer, 1572864, KyberEngine.KyberPolyBytes, 0, 8384440);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit CharacterSelectionSheet$lambda$204$lambda$203$lambda$202(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }
}
