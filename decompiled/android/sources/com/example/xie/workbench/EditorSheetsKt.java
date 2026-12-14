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
import androidx.compose.p000ui.unit.C1364Dp;
import androidx.compose.p000ui.unit.Density;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.PrimitiveSnapshotStateKt;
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
import com.example.xie.workbench.fondant.FondantSheetsKt;
import com.example.xie.workbench.lesson.LessonDocumentKt;
import com.example.xie.workbench.lesson.LessonElement;
import com.example.xie.workbench.lesson.LessonSheetsKt;
import com.example.xie.workbench.localization.LocalizedUiKt;
import com.example.xie.workbench.localization.UiRuntime;
import com.example.xie.workbench.machine.MachineConnectionState;
import com.example.xie.workbench.machine.MotionController;
import com.example.xie.workbench.table.TableOpenSheetKt;
import com.example.xie.workbench.writing.CursiveSettingsSheetKt;
import com.example.xie.workbench.writing.FontDeformationSheetKt;
import com.example.xie.workbench.writing.GridFormattingKt;
import com.example.xie.workbench.writing.NoteBackgroundKt;
import com.example.xie.workbench.writing.NoteFormatting;
import com.example.xie.workbench.writing.NoteFormulaMode;
import com.example.xie.workbench.writing.NoteTextStyle;
import com.example.xie.workbench.writing.PathDocument;
import com.example.xie.workbench.writing.PathPreviewKt;
import com.example.xie.workbench.writing.StrokeConnectionsSheetKt;
import com.example.xie.workbench.writing.StrokeDeformationSheetKt;
import com.example.xie.workbench.writing.TextImportActionsKt;
import com.example.xie.workbench.writing.TextWritingSheetsKt;
import com.example.xie.workbench.writing.TrialWritePolicy;
import com.example.xie.workbench.writing.WritingEffects;
import com.example.xie.workbench.writing.WritingEffectsSheetKt;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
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
import kotlin.ranges.RangesKt;
import kotlin.reflect.KFunction;
import kotlin.text.StringsKt;
import org.bouncycastle.asn1.cmc.BodyPartID;
import org.bouncycastle.i18n.MessageBundle;
import org.bouncycastle.i18n.TextBundle;
import org.bouncycastle.pqc.crypto.crystals.kyber.KyberEngine;
import org.opencv.videoio.Videoio;

/* JADX INFO: compiled from: EditorSheets.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000t\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u001ab\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u0015\b\u0002\u0010\u0006\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0005¢\u0006\u0002\b\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\u001c\u0010\n\u001a\u0018\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00010\u000b¢\u0006\u0002\b\u0007¢\u0006\u0002\b\rH\u0007¢\u0006\u0002\u0010\u000e\u001a%\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u00112\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007¢\u0006\u0002\u0010\u0013\u001a\u001d\u0010\u0014\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0016H\u0001¢\u0006\u0002\u0010\u0017\u001ay\u0010\u0018\u001a\u00020\u00012\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010\u001c\u001a\u00020\u001d2\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u001f2\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u001f2\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\"0\u001f2\u0018\u0010#\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010$H\u0003¢\u0006\u0002\u0010%\u001a\u001d\u0010&\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0016H\u0001¢\u0006\u0002\u0010\u0017\u001a)\u0010'\u001a\u00020\u00012\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0003¢\u0006\u0002\u0010*\u001a\u0015\u0010+\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u0011H\u0003¢\u0006\u0002\u0010,\u001a\u0015\u0010-\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u0011H\u0003¢\u0006\u0002\u0010,\u001a\u0015\u0010.\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u0011H\u0003¢\u0006\u0002\u0010,\u001a\u0015\u0010/\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u0011H\u0003¢\u0006\u0002\u0010,¨\u00060²\u0006\u0016\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u001fX\u008a\u008e\u0002²\u0006\n\u00101\u001a\u00020\tX\u008a\u008e\u0002²\u0006\n\u00102\u001a\u00020\tX\u008a\u008e\u0002²\u0006\n\u00103\u001a\u000204X\u008a\u008e\u0002²\u0006\n\u00105\u001a\u00020\tX\u008a\u008e\u0002²\u0006\n\u00106\u001a\u00020\u0003X\u008a\u008e\u0002²\u0006\n\u00107\u001a\u00020\u0003X\u008a\u008e\u0002²\u0006\n\u00102\u001a\u00020\tX\u008a\u008e\u0002²\u0006\n\u00108\u001a\u000209X\u008a\u008e\u0002²\u0006\n\u0010:\u001a\u00020\u0003X\u008a\u008e\u0002"}, m444d2 = {"SheetFrame", "", MessageBundle.TITLE_ENTRY, "", "onDismiss", "Lkotlin/Function0;", "footer", "Landroidx/compose/runtime/Composable;", "keepFooterFixed", "", "content", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/ColumnScope;", "Lkotlin/ExtensionFunctionType;", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;ZLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "WorkbenchSheets", "state", "Lcom/example/xie/workbench/WorkbenchState;", "onImportFont", "(Lcom/example/xie/workbench/WorkbenchState;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "ParameterSheet", "mode", "Lcom/example/xie/workbench/CreationMode;", "(Lcom/example/xie/workbench/WorkbenchState;Lcom/example/xie/workbench/CreationMode;Landroidx/compose/runtime/Composer;I)V", "ParameterFieldRows", "fields", "", "Lcom/example/xie/workbench/ParameterField;", "columns", "", "entries", "", "errors", "focus", "Landroidx/compose/ui/focus/FocusRequester;", "onChange", "Lkotlin/Function2;", "(Ljava/util/List;ILjava/util/Map;Ljava/util/Map;Ljava/util/Map;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "TextInputSheet", "DiscardDialog", "onCancel", "onDiscard", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "WritingSetupSheet", "(Lcom/example/xie/workbench/WorkbenchState;Landroidx/compose/runtime/Composer;I)V", "ConfirmationSheet", "TrialConfirmationSheet", "CharacterSelectionSheet", "app", "submitted", "discard", "ratio", "", "fixedLines", "lineInput", TextBundle.TEXT_ENTRY, "formulaMode", "Lcom/example/xie/workbench/writing/NoteFormulaMode;", "value"}, m445k = 2, m446mv = {2, 2, 0}, m448xi = 48)
public final class EditorSheetsKt {
    static final Unit CharacterSelectionSheet$lambda$205(WorkbenchState workbenchState, int i, Composer composer, int i2) {
        CharacterSelectionSheet(workbenchState, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit ConfirmationSheet$lambda$179(WorkbenchState workbenchState, int i, Composer composer, int i2) {
        ConfirmationSheet(workbenchState, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit DiscardDialog$lambda$159(Function0 function0, Function0 function1, int i, Composer composer, int i2) {
        DiscardDialog(function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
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

    /* JADX WARN: Code duplicated, block: B:30:0x0062  */
    /* JADX WARN: Code duplicated, block: B:31:0x0065  */
    /* JADX WARN: Code duplicated, block: B:33:0x0069  */
    /* JADX WARN: Code duplicated, block: B:35:0x0071  */
    /* JADX WARN: Code duplicated, block: B:36:0x0074  */
    /* JADX WARN: Code duplicated, block: B:41:0x007e  */
    /* JADX WARN: Code duplicated, block: B:43:0x0084  */
    /* JADX WARN: Code duplicated, block: B:44:0x0087  */
    /* JADX WARN: Code duplicated, block: B:48:0x0093  */
    /* JADX WARN: Code duplicated, block: B:49:0x0095  */
    /* JADX WARN: Code duplicated, block: B:52:0x009e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:53:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:62:0x00da  */
    /* JADX WARN: Code duplicated, block: B:63:0x00de  */
    /* JADX WARN: Code duplicated, block: B:66:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:68:? A[RETURN, SYNTHETIC] */
    public static final void SheetFrame(final String title, final Function0<Unit> onDismiss, Function2<? super Composer, ? super Integer, Unit> function2, boolean z, final Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> content, Composer composer, final int i, final int i2) {
        int i3;
        Function2<? super Composer, ? super Integer, Unit> function3;
        int i4;
        boolean z2;
        int i5;
        int i6;
        boolean z3;
        Composer composer2;
        Function2<? super Composer, ? super Integer, Unit> function4;
        final boolean z4;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        final Function2<? super Composer, ? super Integer, Unit> function5;
        int i7;
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Intrinsics.checkNotNullParameter(content, "content");
        Composer composerStartRestartGroup = composer.startRestartGroup(-711537817);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(SheetFrame)N(title,onDismiss,footer,keepFooterFixed,content)104@7024L2604,104@6974L2654:EditorSheets.kt#o00eoc");
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(title) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onDismiss) ? 32 : 16;
        }
        int i8 = i2 & 4;
        if (i8 == 0) {
            if ((i & KyberEngine.KyberPolyBytes) == 0) {
                function3 = function2;
                i3 |= composerStartRestartGroup.changedInstance(function3) ? 256 : 128;
            }
            i4 = i2 & 8;
            if (i4 != 0) {
                if ((i & 3072) == 0) {
                    z2 = z;
                    if (composerStartRestartGroup.changed(z2)) {
                        i5 = 2048;
                    } else {
                        i5 = 1024;
                    }
                    i3 |= i5;
                }
                if ((i & 24576) == 0) {
                    if (composerStartRestartGroup.changedInstance(content)) {
                        i7 = 16384;
                    } else {
                        i7 = 8192;
                    }
                    i3 |= i7;
                }
                i6 = i3;
                if ((i6 & 9363) != 9362) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (composerStartRestartGroup.shouldExecute(z3, i6 & 1)) {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    function4 = function3;
                } else {
                    if (i8 != 0) {
                        function5 = null;
                    } else {
                        function5 = function3;
                    }
                    if (i4 != 0) {
                        z2 = false;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-711537817, i6, -1, "com.example.xie.workbench.SheetFrame (EditorSheets.kt:101)");
                    }
                    final boolean z5 = z2;
                    function4 = function5;
                    composer2 = composerStartRestartGroup;
                    NoteDemoControlsKt.m8614WorkbenchModalSheetuFdPcIQ(onDismiss, 0.0f, ComposableLambdaKt.rememberComposableLambda(-165894981, true, new Function3() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda85
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return EditorSheetsKt.SheetFrame$lambda$9(z5, function5, onDismiss, title, content, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, composerStartRestartGroup, 54), composer2, ((i6 >> 3) & 14) | KyberEngine.KyberPolyBytes, 2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
                z4 = z2;
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final Function2<? super Composer, ? super Integer, Unit> function6 = function4;
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda86
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return EditorSheetsKt.SheetFrame$lambda$10(title, onDismiss, function6, z4, content, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 3072;
            z2 = z;
            if ((i & 24576) == 0) {
                if (composerStartRestartGroup.changedInstance(content)) {
                    i7 = 16384;
                } else {
                    i7 = 8192;
                }
                i3 |= i7;
            }
            i6 = i3;
            if ((i6 & 9363) != 9362) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (composerStartRestartGroup.shouldExecute(z3, i6 & 1)) {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                function4 = function3;
            } else {
                if (i8 != 0) {
                    function5 = null;
                } else {
                    function5 = function3;
                }
                if (i4 != 0) {
                    z2 = false;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-711537817, i6, -1, "com.example.xie.workbench.SheetFrame (EditorSheets.kt:101)");
                }
                final boolean z6 = z2;
                function4 = function5;
                composer2 = composerStartRestartGroup;
                NoteDemoControlsKt.m8614WorkbenchModalSheetuFdPcIQ(onDismiss, 0.0f, ComposableLambdaKt.rememberComposableLambda(-165894981, true, new Function3() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda85
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return EditorSheetsKt.SheetFrame$lambda$9(z6, function5, onDismiss, title, content, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerStartRestartGroup, 54), composer2, ((i6 >> 3) & 14) | KyberEngine.KyberPolyBytes, 2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            z4 = z2;
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final Function2 function7 = function4;
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda86
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return EditorSheetsKt.SheetFrame$lambda$10(title, onDismiss, function7, z4, content, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= KyberEngine.KyberPolyBytes;
        function3 = function2;
        i4 = i2 & 8;
        if (i4 != 0) {
            if ((i & 3072) == 0) {
                z2 = z;
                if (composerStartRestartGroup.changed(z2)) {
                    i5 = 2048;
                } else {
                    i5 = 1024;
                }
                i3 |= i5;
            }
            if ((i & 24576) == 0) {
                if (composerStartRestartGroup.changedInstance(content)) {
                    i7 = 16384;
                } else {
                    i7 = 8192;
                }
                i3 |= i7;
            }
            i6 = i3;
            if ((i6 & 9363) != 9362) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (composerStartRestartGroup.shouldExecute(z3, i6 & 1)) {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                function4 = function3;
            } else {
                if (i8 != 0) {
                    function5 = null;
                } else {
                    function5 = function3;
                }
                if (i4 != 0) {
                    z2 = false;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-711537817, i6, -1, "com.example.xie.workbench.SheetFrame (EditorSheets.kt:101)");
                }
                final boolean z7 = z2;
                function4 = function5;
                composer2 = composerStartRestartGroup;
                NoteDemoControlsKt.m8614WorkbenchModalSheetuFdPcIQ(onDismiss, 0.0f, ComposableLambdaKt.rememberComposableLambda(-165894981, true, new Function3() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda85
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return EditorSheetsKt.SheetFrame$lambda$9(z7, function5, onDismiss, title, content, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerStartRestartGroup, 54), composer2, ((i6 >> 3) & 14) | KyberEngine.KyberPolyBytes, 2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            z4 = z2;
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final Function2 function8 = function4;
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda86
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return EditorSheetsKt.SheetFrame$lambda$10(title, onDismiss, function8, z4, content, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        z2 = z;
        if ((i & 24576) == 0) {
            if (composerStartRestartGroup.changedInstance(content)) {
                i7 = 16384;
            } else {
                i7 = 8192;
            }
            i3 |= i7;
        }
        i6 = i3;
        if ((i6 & 9363) != 9362) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (composerStartRestartGroup.shouldExecute(z3, i6 & 1)) {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
            function4 = function3;
        } else {
            if (i8 != 0) {
                function5 = null;
            } else {
                function5 = function3;
            }
            if (i4 != 0) {
                z2 = false;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-711537817, i6, -1, "com.example.xie.workbench.SheetFrame (EditorSheets.kt:101)");
            }
            final boolean z8 = z2;
            function4 = function5;
            composer2 = composerStartRestartGroup;
            NoteDemoControlsKt.m8614WorkbenchModalSheetuFdPcIQ(onDismiss, 0.0f, ComposableLambdaKt.rememberComposableLambda(-165894981, true, new Function3() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda85
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return EditorSheetsKt.SheetFrame$lambda$9(z8, function5, onDismiss, title, content, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composer2, ((i6 >> 3) & 14) | KyberEngine.KyberPolyBytes, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        z4 = z2;
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Function2 function9 = function4;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda86
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return EditorSheetsKt.SheetFrame$lambda$10(title, onDismiss, function9, z4, content, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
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
            Object objConsume = composer.consume(localNoteDemo);
            ComposerKt.sourceInformationMarkerEnd(composer);
            NoteDemoStep noteDemoStep = (NoteDemoStep) objConsume;
            ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = composer.consume(localDensity);
            ComposerKt.sourceInformationMarkerEnd(composer);
            Density density = (Density) objConsume2;
            composer.startReplaceGroup(-511283104);
            ComposerKt.sourceInformation(composer, "*107@7169L7");
            ProvidableCompositionLocal<WindowInfo> localWindowInfo = CompositionLocalsKt.getLocalWindowInfo();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume3 = composer.consume(localWindowInfo);
            ComposerKt.sourceInformationMarkerEnd(composer);
            final float fMo1031toDpu2uoSUM = density.mo1031toDpu2uoSUM((int) (((WindowInfo) objConsume3).mo7315getContainerSizeYbymL2g() & BodyPartID.bodyIdMax));
            composer.endReplaceGroup();
            float fM8149constructorimpl = C1364Dp.m8149constructorimpl(0.84f * fMo1031toDpu2uoSUM);
            boolean z3 = (noteDemoStep != null ? noteDemoStep.getScene() : null) == NoteDemoScene.INPUT;
            if (z || z3) {
                composer.startReplaceGroup(1330497321);
                composer.endReplaceGroup();
                z2 = false;
            } else {
                composer.startReplaceGroup(-511270100);
                ComposerKt.sourceInformation(composer, "*113@7587L3");
                boolean z4 = C1364Dp.m8148compareTo0680j_4(C1364Dp.m8149constructorimpl(fMo1031toDpu2uoSUM - density.mo1031toDpu2uoSUM(WindowInsets_androidKt.getIme(WindowInsets.INSTANCE, composer, 6).getBottom(density))), C1364Dp.m8149constructorimpl(320.0f)) < 0;
                composer.endReplaceGroup();
                z2 = z4;
            }
            Modifier modifierM1481heightInVpY3zN4$default = (noteDemoStep == null || noteDemoStep.getScene() == NoteDemoScene.CHECK) ? SizeKt.m1481heightInVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, fM8149constructorimpl, 1, null) : SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            final boolean zContains = CollectionsKt.contains(CollectionsKt.listOf((Object[]) new String[]{"note_advanced_pages_0_173", "grid_spacing"}), noteDemoStep != null ? noteDemoStep.getId() : null);
            if (zContains) {
                composer.startReplaceGroup(1330929900);
                ComposerKt.sourceInformation(composer, "117@7977L187");
                ComposerKt.sourceInformationMarkerStart(composer, -511256106, "CC(remember):EditorSheets.kt#9igjgp");
                Object objRememberedValue = composer.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new BringIntoViewSpec() { // from class: com.example.xie.workbench.EditorSheetsKt$SheetFrame$1$bringIntoViewSpec$1$1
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
                    composer.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endReplaceGroup();
                editorSheetsKt$SheetFrame$1$bringIntoViewSpec$1$1 = (EditorSheetsKt$SheetFrame$1$bringIntoViewSpec$1$1) objRememberedValue;
            } else {
                composer.startReplaceGroup(-511249374);
                ComposerKt.sourceInformation(composer, "121@8193L7");
                ProvidableCompositionLocal<BringIntoViewSpec> localBringIntoViewSpec = BringIntoViewSpec_androidKt.getLocalBringIntoViewSpec();
                ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume4 = composer.consume(localBringIntoViewSpec);
                ComposerKt.sourceInformationMarkerEnd(composer);
                editorSheetsKt$SheetFrame$1$bringIntoViewSpec$1$1 = (BringIntoViewSpec) objConsume4;
                composer.endReplaceGroup();
            }
            BringIntoViewSpec bringIntoViewSpec = editorSheetsKt$SheetFrame$1$bringIntoViewSpec$1$1;
            Modifier modifierImePadding = WindowInsetsPadding_androidKt.imePadding(modifierM1481heightInVpY3zN4$default);
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierImePadding);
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
            final ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -461043696, "C123@8254L389,129@8732L740,129@8656L816:EditorSheets.kt#o00eoc");
            Modifier modifierM1449paddingVpY3zN4$default = PaddingKt.m1449paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), C1364Dp.m8149constructorimpl(12.0f), 0.0f, 2, null);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer, 48);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, modifierM1449paddingVpY3zN4$default);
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
                    return EditorSheetsKt.SheetFrame$lambda$9$lambda$8$lambda$6(zContains, columnScopeInstance, z6, z5, function3, function2, fMo1031toDpu2uoSUM, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), composer, ProvidedValue.$stable | 48);
            if (function2 == null || z6) {
                composer.startReplaceGroup(-469274755);
            } else {
                composer.startReplaceGroup(400809020);
                ComposerKt.sourceInformation(composer, "140@9525L87");
                Modifier modifierM1448paddingVpY3zN4 = PaddingKt.m1448paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), C1364Dp.m8149constructorimpl(18.0f), C1364Dp.m8149constructorimpl(12.0f));
                ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
                CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer, modifierM1448paddingVpY3zN4);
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
                Updater.m4644setimpl(composerM4636constructorimpl3, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4644setimpl(composerM4636constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4640initimpl(composerM4636constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4642reconcileimpl(composerM4636constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4644setimpl(composerM4636constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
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
            Modifier.Companion companionTestTag = Modifier.INSTANCE;
            if (z) {
                companionTestTag = TestTagKt.testTag(companionTestTag, "note_demo_parameter_viewport");
            }
            Modifier modifierM1448paddingVpY3zN4 = PaddingKt.m1448paddingVpY3zN4(ScrollKt.verticalScroll$default(columnScope.weight(Modifier.INSTANCE, 1.0f, false).then(companionTestTag), ScrollKt.rememberScrollState(0, composer, 0, 1), false, null, false, 14, null), C1364Dp.m8149constructorimpl(18.0f), C1364Dp.m8149constructorimpl((z2 || z3) ? 8.0f : 18.0f));
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(14.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer, 6);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierM1448paddingVpY3zN4);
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
    /* JADX WARN: Code duplicated, block: B:164:0x046e  */
    /* JADX WARN: Code duplicated, block: B:169:0x04a8  */
    public static final void WorkbenchSheets(final WorkbenchState state, final Function0<Unit> function0, Composer composer, final int i, final int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(state, "state");
        Composer composerStartRestartGroup = composer.startRestartGroup(-2039281468);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(WorkbenchSheets)N(state,onImportFont)146@9714L2:EditorSheets.kt#o00eoc");
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(state) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function0) ? 32 : 16;
        }
        if (composerStartRestartGroup.shouldExecute((i3 & 19) != 18, i3 & 1)) {
            if (i4 != 0) {
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1244401146, "CC(remember):EditorSheets.kt#9igjgp");
                Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda31
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                function0 = (Function0) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            }
            Function0<Unit> function1 = function0;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2039281468, i3, -1, "com.example.xie.workbench.WorkbenchSheets (EditorSheets.kt:146)");
            }
            String sheet = state.getSheet();
            if (sheet != null) {
                switch (sheet) {
                    case "tableOpen":
                        composerStartRestartGroup.startReplaceGroup(-1244396455);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "149@9860L21");
                        TableOpenSheetKt.TableOpenSheet(state, 0, composerStartRestartGroup, i3 & 14, 2);
                        composerStartRestartGroup.endReplaceGroup();
                        break;
                    case "lessonAppend":
                        composerStartRestartGroup.startReplaceGroup(-1244390328);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "151@10050L68");
                        LessonSheetsKt.LessonAddSheet(state, Intrinsics.areEqual(state.getSheet(), "lessonAppend"), composerStartRestartGroup, i3 & 14, 0);
                        composerStartRestartGroup.endReplaceGroup();
                        break;
                    case "trialConfirm":
                        composerStartRestartGroup.startReplaceGroup(-1244345919);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "167@11439L29");
                        TrialConfirmationSheet(state, composerStartRestartGroup, i3 & 14);
                        composerStartRestartGroup.endReplaceGroup();
                        break;
                    case "joining":
                        composerStartRestartGroup.startReplaceGroup(-1244338337);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "171@11676L27");
                        CursiveSettingsSheetKt.CursiveSettingsSheet(state, composerStartRestartGroup, i3 & 14);
                        composerStartRestartGroup.endReplaceGroup();
                        break;
                    case "lessonFlow":
                        composerStartRestartGroup.startReplaceGroup(-1244380966);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "154@10344L22");
                        LessonSheetsKt.LessonFlowSheet(state, composerStartRestartGroup, i3 & 14);
                        composerStartRestartGroup.endReplaceGroup();
                        break;
                    case "strokeConnections":
                        composerStartRestartGroup.startReplaceGroup(-1244331263);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "174@11897L29");
                        StrokeConnectionsSheetKt.StrokeConnectionsSheet(state, composerStartRestartGroup, i3 & 14);
                    case "tableAppend":
                        composerStartRestartGroup.startReplaceGroup(-1244393910);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "150@9939L38");
                        TableOpenSheetKt.TableOpenSheet(state, 1, composerStartRestartGroup, (i3 & 14) | 48, 0);
                        composerStartRestartGroup.endReplaceGroup();
                        break;
                    case "text":
                        composerStartRestartGroup.startReplaceGroup(-1244367465);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "");
                        if (state.currentMode() == CreationMode.FONDANT) {
                            composerStartRestartGroup.startReplaceGroup(-1244366117);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "159@10808L23");
                            FondantSheetsKt.FondantTextSheet(state, composerStartRestartGroup, i3 & 14);
                        } else {
                            composerStartRestartGroup.startReplaceGroup(-1244365202);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "159@10836L42");
                            TextInputSheet(state, state.currentMode(), composerStartRestartGroup, i3 & 14);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        composerStartRestartGroup.endReplaceGroup();
                        break;
                    case "asset":
                        composerStartRestartGroup.startReplaceGroup(-1244354276);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "164@11178L24");
                        FondantSheetsKt.FondantAssetSheet(state, composerStartRestartGroup, i3 & 14);
                        composerStartRestartGroup.endReplaceGroup();
                        break;
                    case "fontDeformation":
                        composerStartRestartGroup.startReplaceGroup(-1244336491);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "172@11733L49");
                        FontDeformationSheetKt.FontDeformationSheet(state, state.characterMode(), composerStartRestartGroup, i3 & 14);
                        composerStartRestartGroup.endReplaceGroup();
                        break;
                    case "gridPage":
                        composerStartRestartGroup.startReplaceGroup(-1244377142);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "156@10463L38");
                        TextWritingSheetsKt.TextPageSheet(state, CreationMode.GRID, composerStartRestartGroup, (i3 & 14) | 48);
                        composerStartRestartGroup.endReplaceGroup();
                        break;
                    case "lessonAdd":
                        composerStartRestartGroup.startReplaceGroup(-1244390328);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "151@10050L68");
                        LessonSheetsKt.LessonAddSheet(state, Intrinsics.areEqual(state.getSheet(), "lessonAppend"), composerStartRestartGroup, i3 & 14, 0);
                        composerStartRestartGroup.endReplaceGroup();
                        break;
                    case "fontSelection":
                        composerStartRestartGroup.startReplaceGroup(-1244359358);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "162@11018L62");
                        FontSelectionSheetKt.FontSelectionSheet(state, state.characterMode(), function1, composerStartRestartGroup, (i3 & 14) | ((i3 << 3) & 896), 0);
                        composerStartRestartGroup.endReplaceGroup();
                        break;
                    case "parameters":
                        composerStartRestartGroup.startReplaceGroup(-1244372776);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "");
                        if (state.currentMode().isPageEditor()) {
                            composerStartRestartGroup.startReplaceGroup(-1244370684);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "158@10665L32");
                            LessonSheetsKt.LessonPageParametersSheet(state, composerStartRestartGroup, i3 & 14);
                        } else {
                            composerStartRestartGroup.startReplaceGroup(-1244369490);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "158@10702L42");
                            ParameterSheet(state, state.currentMode(), composerStartRestartGroup, i3 & 14);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        composerStartRestartGroup.endReplaceGroup();
                        break;
                    case "lessonCheck":
                        composerStartRestartGroup.startReplaceGroup(-1244379404);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "155@10392L48");
                        TextWritingSheetsKt.TextWritingCheckSheet(state, state.currentMode(), composerStartRestartGroup, i3 & 14);
                        composerStartRestartGroup.endReplaceGroup();
                        break;
                    case "lessonPages":
                        composerStartRestartGroup.startReplaceGroup(-1244386309);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "152@10177L23");
                        LessonSheetsKt.LessonPagesSheet(state, composerStartRestartGroup, i3 & 14);
                        composerStartRestartGroup.endReplaceGroup();
                        break;
                    case "lessonElement":
                        composerStartRestartGroup.startReplaceGroup(-1244383619);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "153@10261L25");
                        LessonSheetsKt.LessonElementSheet(state, composerStartRestartGroup, i3 & 14);
                        composerStartRestartGroup.endReplaceGroup();
                        break;
                    case "confirm":
                        composerStartRestartGroup.startReplaceGroup(-1244352691);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "");
                        if (state.getTrialMode()) {
                            composerStartRestartGroup.startReplaceGroup(-1244352191);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "165@11243L29");
                            TrialConfirmationSheet(state, composerStartRestartGroup, i3 & 14);
                        } else {
                            MachineConnectionState machine = state.getMachine();
                            if ((machine != null ? machine.getMotion() : null) != null) {
                                composerStartRestartGroup.startReplaceGroup(-1244350116);
                                ComposerKt.sourceInformation(composerStartRestartGroup, "165@11308L24");
                                WritingSetupSheet(state, composerStartRestartGroup, i3 & 14);
                            } else {
                                composerStartRestartGroup.startReplaceGroup(-1244349188);
                                ComposerKt.sourceInformation(composerStartRestartGroup, "165@11337L24");
                                ConfirmationSheet(state, composerStartRestartGroup, i3 & 14);
                            }
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        composerStartRestartGroup.endReplaceGroup();
                        break;
                    case "characters":
                        composerStartRestartGroup.startReplaceGroup(-1244344190);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "168@11493L30");
                        CharacterSelectionSheet(state, composerStartRestartGroup, i3 & 14);
                        composerStartRestartGroup.endReplaceGroup();
                        break;
                    case "gridCheck":
                        composerStartRestartGroup.startReplaceGroup(-1244375150);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "157@10525L46");
                        TextWritingSheetsKt.TextWritingCheckSheet(state, CreationMode.GRID, composerStartRestartGroup, (i3 & 14) | 48);
                        composerStartRestartGroup.endReplaceGroup();
                        break;
                    case "writingSetup":
                        composerStartRestartGroup.startReplaceGroup(-1244347556);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "166@11388L24");
                        WritingSetupSheet(state, composerStartRestartGroup, i3 & 14);
                        composerStartRestartGroup.endReplaceGroup();
                        break;
                    case "writingArea":
                        composerStartRestartGroup.startReplaceGroup(-1244399322);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "148@9770L34");
                        MachineScreenKt.WritingAreaMeasurementSheet(state, composerStartRestartGroup, i3 & 14);
                        composerStartRestartGroup.endReplaceGroup();
                        break;
                    case "fondantText":
                        composerStartRestartGroup.startReplaceGroup(-1244363045);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "160@10904L23");
                        FondantSheetsKt.FondantTextSheet(state, composerStartRestartGroup, i3 & 14);
                        composerStartRestartGroup.endReplaceGroup();
                        break;
                    case "fondantRecognition":
                        composerStartRestartGroup.startReplaceGroup(-1244361246);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "161@10960L30");
                        FondantSheetsKt.FondantRecognitionSheet(state, composerStartRestartGroup, i3 & 14);
                        composerStartRestartGroup.endReplaceGroup();
                        break;
                    case "notePage":
                        composerStartRestartGroup.startReplaceGroup(-1244342486);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "169@11546L38");
                        TextWritingSheetsKt.TextPageSheet(state, CreationMode.NOTE, composerStartRestartGroup, (i3 & 14) | 48);
                        composerStartRestartGroup.endReplaceGroup();
                        break;
                    case "noteCheck":
                        composerStartRestartGroup.startReplaceGroup(-1244340494);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "170@11608L46");
                        TextWritingSheetsKt.TextWritingCheckSheet(state, CreationMode.NOTE, composerStartRestartGroup, (i3 & 14) | 48);
                        composerStartRestartGroup.endReplaceGroup();
                        break;
                    case "strokeDeformation":
                        composerStartRestartGroup.startReplaceGroup(-1244333897);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "173@11814L51");
                        StrokeDeformationSheetKt.StrokeDeformationSheet(state, state.characterMode(), composerStartRestartGroup, i3 & 14);
                        composerStartRestartGroup.endReplaceGroup();
                        break;
                    case "writingEffects":
                        composerStartRestartGroup.startReplaceGroup(-1244356459);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "163@11109L49");
                        WritingEffectsSheetKt.WritingEffectsSheet(state, state.characterMode(), composerStartRestartGroup, i3 & 14);
                        composerStartRestartGroup.endReplaceGroup();
                        break;
                    default:
                        composerStartRestartGroup.startReplaceGroup(68632798);
                        composerStartRestartGroup.endReplaceGroup();
                        break;
                }
            } else {
                composerStartRestartGroup.startReplaceGroup(68632798);
                composerStartRestartGroup.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            function0 = function1;
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda32
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return EditorSheetsKt.WorkbenchSheets$lambda$13(state, function0, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:79:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:82:0x0219 A[LOOP:1: B:80:0x0213->B:82:0x0219, LOOP_END] */
    public static final void ParameterSheet(final WorkbenchState state, final CreationMode mode, Composer composer, final int i) {
        final CreationMode creationMode;
        final WorkbenchState workbenchState;
        Composer composer2;
        LinkedHashMap linkedHashMap;
        Iterator it;
        Object obj;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(mode, "mode");
        Composer composerStartRestartGroup = composer.startRestartGroup(86078875);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(ParameterSheet)N(state,mode)181@12097L65,182@12199L57,182@12182L74,183@12295L25,183@12278L42,184@12357L25,184@12340L42,185@12417L57,185@12400L74,187@12576L45,189@12723L66,204@13818L86,218@14518L103,222@14623L5924,218@14468L6079:EditorSheets.kt#o00eoc");
        int i2 = (i & 6) == 0 ? (composerStartRestartGroup.changedInstance(state) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(mode.ordinal()) ? 32 : 16;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(86078875, i2, -1, "com.example.xie.workbench.ParameterSheet (EditorSheets.kt:179)");
            }
            final PageParameters parameters = ((EditorDraft) MapsKt.getValue(state.getDrafts(), mode)).getParameters();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1117425468, "CC(remember):EditorSheets.kt#9igjgp");
            int i3 = i2 & 112;
            boolean zChanged = composerStartRestartGroup.changed(parameters) | (i3 == 32);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = ParameterForm.INSTANCE.values(parameters, mode);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final Map map = (Map) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Object[] objArr = new Object[0];
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1117428724, "CC(remember):EditorSheets.kt#9igjgp");
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(map);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda53
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(new HashMap(map), null, 2, null);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final MutableState mutableState = (MutableState) RememberSaveableKt.rememberSaveable(objArr, (Function0) objRememberedValue2, composerStartRestartGroup, 0);
            Object[] objArr2 = new Object[0];
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1117431764, "CC(remember):EditorSheets.kt#9igjgp");
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function0() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda54
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final MutableState mutableState2 = (MutableState) RememberSaveableKt.rememberSaveable(objArr2, (Function0) objRememberedValue3, composerStartRestartGroup, 48);
            Object[] objArr3 = new Object[0];
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1117433748, "CC(remember):EditorSheets.kt#9igjgp");
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = new Function0() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda56
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final MutableState mutableState3 = (MutableState) RememberSaveableKt.rememberSaveable(objArr3, (Function0) objRememberedValue4, composerStartRestartGroup, 48);
            Object[] objArr4 = new Object[0];
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1117435700, "CC(remember):EditorSheets.kt#9igjgp");
            boolean zChanged2 = composerStartRestartGroup.changed(parameters);
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (zChanged2 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = new Function0() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda57
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        PageParameters pageParameters = parameters;
                        return PrimitiveSnapshotStateKt.mutableFloatStateOf(pageParameters.getWidth() / pageParameters.getHeight());
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final MutableFloatState mutableFloatState = (MutableFloatState) RememberSaveableKt.rememberSaveable(objArr4, (Function0) objRememberedValue5, composerStartRestartGroup, 0);
            final Map<String, String> mapErrors = ParameterSheet$lambda$21(mutableState2) ? ParameterForm.INSTANCE.errors(ParameterSheet$lambda$17(mutableState), mode) : MapsKt.emptyMap();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1117440776, "CC(remember):EditorSheets.kt#9igjgp");
            boolean z = i3 == 32;
            Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (z || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue6 = ParameterForm.INSTANCE.fields(mode);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
            }
            List list = (List) objRememberedValue6;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            List list2 = list;
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list2) {
                List list3 = list;
                if (CollectionsKt.listOf((Object[]) new String[]{"doubleLine", "indent"}).contains(((ParameterField) obj2).getKey())) {
                    arrayList.add(obj2);
                }
                list = list3;
            }
            final List list4 = list;
            final ArrayList arrayList2 = arrayList;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1117445501, "CC(remember):EditorSheets.kt#9igjgp");
            boolean z2 = i3 == 32;
            Object objRememberedValue7 = composerStartRestartGroup.rememberedValue();
            if (z2) {
                linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list2, 10)), 16));
                it = list2.iterator();
                while (it.hasNext()) {
                    Pair pairM451to = TuplesKt.m451to(((ParameterField) it.next()).getKey(), new FocusRequester());
                    linkedHashMap.put(pairM451to.getFirst(), pairM451to.getSecond());
                }
                composerStartRestartGroup.updateRememberedValue(linkedHashMap);
                obj = linkedHashMap;
            } else {
                obj = objRememberedValue7;
                if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                    linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list2, 10)), 16));
                    it = list2.iterator();
                    while (it.hasNext()) {
                        Pair pairM451to2 = TuplesKt.m451to(((ParameterField) it.next()).getKey(), new FocusRequester());
                        linkedHashMap.put(pairM451to2.getFirst(), pairM451to2.getSecond());
                    }
                    composerStartRestartGroup.updateRememberedValue(linkedHashMap);
                    obj = linkedHashMap;
                }
            }
            final Map map2 = (Map) obj;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1117480561, "CC(remember):EditorSheets.kt#9igjgp");
            boolean zChanged3 = composerStartRestartGroup.changed(mutableState) | composerStartRestartGroup.changedInstance(map) | composerStartRestartGroup.changedInstance(state) | composerStartRestartGroup.changed(mutableState3);
            Object objRememberedValue8 = composerStartRestartGroup.rememberedValue();
            if (zChanged3 || objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue8 = new Function0() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda58
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return EditorSheetsKt.ParameterSheet$lambda$39$lambda$38(map, state, mutableState, mutableState3);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            String str = mode.getLabel() + "页面参数";
            ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(1920093982, true, new Function2() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda59
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    return EditorSheetsKt.ParameterSheet$lambda$45(mutableState2, mutableState, mode, state, parameters, list4, map2, (Composer) obj3, ((Integer) obj4).intValue());
                }
            }, composerStartRestartGroup, 54);
            Function3 function3 = new Function3() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda60
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj3, Object obj4, Object obj5) {
                    return EditorSheetsKt.ParameterSheet$lambda$89(mapErrors, list4, map2, mutableState, mode, mutableFloatState, state, arrayList2, (ColumnScope) obj3, (Composer) obj4, ((Integer) obj5).intValue());
                }
            };
            creationMode = mode;
            workbenchState = state;
            Composer composer3 = composerStartRestartGroup;
            SheetFrame(str, (Function0) objRememberedValue8, composableLambdaRememberComposableLambda, false, ComposableLambdaKt.rememberComposableLambda(-686693556, true, function3, composerStartRestartGroup, 54), composer3, 24960, 8);
            if (ParameterSheet$lambda$25(mutableState3)) {
                composer3.startReplaceGroup(1117696454);
                ComposerKt.sourceInformation(composer3, "301@20579L19,301@20600L39,301@20565L75");
                ComposerKt.sourceInformationMarkerStart(composer3, 1117696846, "CC(remember):EditorSheets.kt#9igjgp");
                boolean zChanged4 = composer3.changed(mutableState3);
                Object objRememberedValue9 = composer3.rememberedValue();
                if (zChanged4 || objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue9 = new Function0() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda61
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return EditorSheetsKt.ParameterSheet$lambda$91$lambda$90(mutableState3);
                        }
                    };
                    composer3.updateRememberedValue(objRememberedValue9);
                }
                Function0 function0 = (Function0) objRememberedValue9;
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerStart(composer3, 1117697538, "CC(remember):EditorSheets.kt#9igjgp");
                boolean zChanged5 = composer3.changed(mutableState3) | composer3.changedInstance(workbenchState);
                Object objRememberedValue10 = composer3.rememberedValue();
                if (zChanged5 || objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue10 = new Function0() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda62
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return EditorSheetsKt.ParameterSheet$lambda$93$lambda$92(workbenchState, mutableState3);
                        }
                    };
                    composer3.updateRememberedValue(objRememberedValue10);
                }
                ComposerKt.sourceInformationMarkerEnd(composer3);
                DiscardDialog(function0, (Function0) objRememberedValue10, composer3, 0);
            } else {
                composer3.startReplaceGroup(268447911);
            }
            composer3.endReplaceGroup();
            composer2 = composer3;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
                composer2 = composer3;
            }
        } else {
            creationMode = mode;
            workbenchState = state;
            Composer composer4 = composerStartRestartGroup;
            composer4.skipToGroupEnd();
            composer2 = composer4;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda63
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    return EditorSheetsKt.ParameterSheet$lambda$94(workbenchState, creationMode, i, (Composer) obj3, ((Integer) obj4).intValue());
                }
            });
        }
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
        Object next;
        String label;
        ParameterSheet$lambda$22(mutableState, true);
        Map<String, String> mapErrors = ParameterForm.INSTANCE.errors(ParameterSheet$lambda$17(mutableState2), creationMode);
        workbenchState.getSessionLog().record("操作", creationMode.getLabel() + "：保存页面参数");
        if (mapErrors.isEmpty()) {
            workbenchState.updateDraft(creationMode, new Function1() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda87
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return EditorSheetsKt.ParameterSheet$save$lambda$35(pageParameters, creationMode, mutableState2, (EditorDraft) obj);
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
        ArrayList arrayList = new ArrayList(mapErrors.size());
        for (Map.Entry<String, String> entry : mapErrors.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            Iterator<T> it = list.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((ParameterField) next).getKey(), key));
            ParameterField parameterField = (ParameterField) next;
            if (parameterField == null || (label = parameterField.getLabel()) == null) {
                label = key;
            }
            arrayList.add(label + "=" + ((Object) ParameterSheet$lambda$17(mutableState2).get(key)) + "（" + value + "）");
        }
        sessionLog.record("参数校验", "保存未通过：" + CollectionsKt.joinToString$default(arrayList, "；", null, null, 0, null, null, 62, null));
        FocusRequester focusRequester = map.get(CollectionsKt.first(mapErrors.keySet()));
        if (focusRequester != null) {
            FocusRequester.m5026requestFocus3ESFkO8$default(focusRequester, 0, 1, null);
        }
    }

    static final EditorDraft ParameterSheet$save$lambda$35(PageParameters pageParameters, CreationMode creationMode, MutableState mutableState, EditorDraft draft) {
        Intrinsics.checkNotNullParameter(draft, "draft");
        return draft.copy((12287 & 1) != 0 ? draft.mode : null, (12287 & 2) != 0 ? draft.text : null, (12287 & 4) != 0 ? draft.parameters : ParameterForm.INSTANCE.apply(pageParameters, ParameterSheet$lambda$17(mutableState), creationMode), (12287 & 8) != 0 ? draft.page : CollectionsKt.listOf((Object[]) new CreationMode[]{CreationMode.GRID, CreationMode.LESSON, CreationMode.TABLE}).contains(creationMode) ? draft.getPage() : 0, (12287 & 16) != 0 ? draft.asset : null, (12287 & 32) != 0 ? draft.fontChoices : null, (12287 & 64) != 0 ? draft.saved : false, (12287 & 128) != 0 ? draft.desktopExtensions : null, (12287 & 256) != 0 ? draft.writingEffects : null, (12287 & 512) != 0 ? draft.baselineOverrides : null, (12287 & 1024) != 0 ? draft.fondant : null, (12287 & 2048) != 0 ? draft.grid : null, (12287 & 4096) != 0 ? draft.note : (creationMode != CreationMode.NOTE || pageParameters.getLetterSpacing() == Float.parseFloat((String) MapsKt.getValue(ParameterSheet$lambda$17(mutableState), "letterSpacing"))) ? draft.getNote() : draft.getNote().clearFields(new NoteTextStyle(0, 0, null, null, Float.valueOf(0.0f), null, null, null, null, false, null, 2028, null)), (12287 & 8192) != 0 ? draft.lesson : null);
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
        HashMap map = new HashMap(ParameterSheet$lambda$17(mutableState));
        map.put(str, str2);
        if (creationMode == CreationMode.FONDANT && Intrinsics.areEqual(ParameterSheet$lambda$17(mutableState).get("lockRatio"), "true")) {
            if (CollectionsKt.listOf((Object[]) new String[]{"width", "height"}).contains(str) && (floatOrNull = StringsKt.toFloatOrNull(str2)) != null) {
                float fFloatValue = floatOrNull.floatValue();
                if (Math.abs(fFloatValue) > Float.MAX_VALUE || fFloatValue <= 0.0f) {
                    floatOrNull = null;
                }
                if (floatOrNull != null) {
                    float fFloatValue2 = floatOrNull.floatValue();
                    boolean zAreEqual = Intrinsics.areEqual(str, "width");
                    float fParameterSheet$lambda$29 = ParameterSheet$lambda$29(mutableFloatState);
                    float f = zAreEqual ? fFloatValue2 / fParameterSheet$lambda$29 : fFloatValue2 * fParameterSheet$lambda$29;
                    HashMap map2 = map;
                    String str3 = Intrinsics.areEqual(str, "width") ? "height" : "width";
                    StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                    String str4 = String.format(Locale.US, "%.1f", Arrays.copyOf(new Object[]{Float.valueOf(f)}, 1));
                    Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
                    map2.put(str3, str4);
                }
            }
        }
        mutableState.setValue(map);
    }

    static final Unit ParameterSheet$lambda$45(final MutableState mutableState, final MutableState mutableState2, final CreationMode creationMode, final WorkbenchState workbenchState, final PageParameters pageParameters, final List list, final Map map, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C219@14585L30,219@14528L87:EditorSheets.kt#o00eoc");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1920093982, i, -1, "com.example.xie.workbench.ParameterSheet.<anonymous> (EditorSheets.kt:219)");
            }
            Modifier modifierTestTag = TestTagKt.testTag(Modifier.INSTANCE, "save_parameters");
            ComposerKt.sourceInformationMarkerStart(composer, -1625618404, "CC(remember):EditorSheets.kt#9igjgp");
            boolean zChanged = composer.changed(mutableState) | composer.changed(mutableState2) | composer.changed(creationMode.ordinal()) | composer.changedInstance(workbenchState) | composer.changed(pageParameters) | composer.changedInstance(list) | composer.changedInstance(map);
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                Function0 function0 = new Function0() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda49
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return EditorSheetsKt.ParameterSheet$lambda$45$lambda$44$lambda$43(creationMode, workbenchState, map, mutableState, mutableState2, pageParameters, list);
                    }
                };
                composer.updateRememberedValue(function0);
                objRememberedValue = function0;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.PrimaryButton("保存", modifierTestTag, false, null, (Function0) objRememberedValue, composer, 54, 12);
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
        Object obj2;
        int i2;
        Composer composer2;
        String str2;
        int i3;
        Composer composer3;
        int i4;
        int i5;
        int i6;
        String str3;
        int i7;
        char c;
        int i8;
        ComposableLambda composableLambda;
        String str4;
        Object obj3;
        String str5;
        int i9;
        int i10;
        ComposableLambda composableLambda2;
        int i11;
        String str6;
        String str7;
        Composer composer4;
        String str8;
        String str9;
        String str10;
        String str11;
        List listListOf;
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
            Object objConsume = composer.consume(localDensity);
            ComposerKt.sourceInformationMarkerEnd(composer);
            int i12 = ((Density) objConsume).getFontScale() > 1.3f ? 1 : 2;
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
            Map<String, String> mapParameterSheet$lambda$17 = ParameterSheet$lambda$17(mutableState);
            ComposerKt.sourceInformationMarkerStart(composer, 1512469460, "CC(remember):EditorSheets.kt#9igjgp");
            CreationMode creationMode2 = creationMode;
            boolean zChanged = composer.changed(mutableState) | composer.changed(creationMode2.ordinal()) | composer.changed(mutableFloatState);
            EditorSheetsKt$ParameterSheet$2$2$1 editorSheetsKt$ParameterSheet$2$2$1RememberedValue = composer.rememberedValue();
            if (zChanged || editorSheetsKt$ParameterSheet$2$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                editorSheetsKt$ParameterSheet$2$2$1RememberedValue = new EditorSheetsKt$ParameterSheet$2$2$1(creationMode, mutableState, mutableFloatState);
                composer.updateRememberedValue(editorSheetsKt$ParameterSheet$2$2$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ParameterFieldRows(arrayList2, i12, mapParameterSheet$lambda$17, map, map2, (Function2) ((KFunction) editorSheetsKt$ParameterSheet$2$2$1RememberedValue), composer, 0);
            int i13 = i12;
            String str12 = "C89@4557L9:Column.kt#2w3rfo";
            String str13 = "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo";
            String str14 = "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh";
            if (creationMode == CreationMode.FONDANT) {
                composer.startReplaceGroup(-358022762);
                ComposerKt.sourceInformation(composer, "229@15165L328,229@15101L392");
                boolean zAreEqual = Intrinsics.areEqual(ParameterSheet$lambda$17(mutableState).get("lockRatio"), "true");
                ComposerKt.sourceInformationMarkerStart(composer, 1512473940, "CC(remember):EditorSheets.kt#9igjgp");
                boolean zChanged2 = composer.changed(mutableState) | composer.changed(mutableFloatState) | composer.changed(creationMode2.ordinal());
                Object objRememberedValue = composer.rememberedValue();
                if (zChanged2 || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function1() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj5) {
                            return EditorSheetsKt.ParameterSheet$lambda$89$lambda$49$lambda$48(mutableState, mutableFloatState, creationMode, ((Boolean) obj5).booleanValue());
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComponentsKt.ToggleSetting("锁定比例", null, zAreEqual, false, false, false, (Function1) objRememberedValue, composer, 6, 58);
                composer.endReplaceGroup();
                str3 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                str13 = "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo";
                str14 = "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh";
                composer3 = composer;
                str2 = "CC(remember):EditorSheets.kt#9igjgp";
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
                    Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                    Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(12.0f));
                    ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_4, centerVertically, composer, 54);
                    ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
                    CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierFillMaxWidth$default);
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
                    Updater.m4644setimpl(composerM4636constructorimpl, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4644setimpl(composerM4636constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m4640initimpl(composerM4636constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m4642reconcileimpl(composerM4636constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m4644setimpl(composerM4636constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer, -1084763565, "C239@15819L10,239@15724L132,242@16085L22,242@16118L86,240@15923L24,240@15877L805:EditorSheets.kt#o00eoc");
                    str12 = "C89@4557L9:Column.kt#2w3rfo";
                    obj = "pageGap";
                    LocalizedUiKt.m8673UiTextIbK3jfQ("自动段落", TestTagKt.testTag(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), "automatic_paragraph_heading"), CloudColors.INSTANCE.m8557getInk0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getTitleSmall(), false, composer, 390, 0, 196600);
                    String str15 = (String) MapsKt.getValue(ParameterSheet$lambda$17(mutableState), "indent");
                    Modifier modifierNoteDemoTarget = NoteDemoControlsKt.noteDemoTarget(TestTagKt.testTag(FocusRequesterModifierKt.focusRequester(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), (FocusRequester) MapsKt.getValue(map2, "indent")), "field_段落缩进"), "段落缩进", composer, 48);
                    ComposerKt.sourceInformationMarkerStart(composer, 1211945352, "CC(remember):EditorSheets.kt#9igjgp");
                    Object objRememberedValue2 = composer.rememberedValue();
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new Function1() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda14
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj5) {
                                return EditorSheetsKt.ParameterSheet$lambda$89$lambda$56$lambda$51$lambda$50((SemanticsPropertyReceiver) obj5);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue2);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    Modifier modifierSemantics$default = SemanticsModifierKt.semantics$default(modifierNoteDemoTarget, false, (Function1) objRememberedValue2, 1, null);
                    RoundedCornerShape roundedCornerShapeM1755RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m1755RoundedCornerShape0680j_4(C1364Dp.m8149constructorimpl(12.0f));
                    KeyboardOptions keyboardOptions = new KeyboardOptions(0, (Boolean) null, KeyboardType.INSTANCE.m7835getNumberPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null);
                    boolean z = map.get("indent") != null;
                    final String str16 = (String) map.get("indent");
                    if (str16 == null) {
                        composer.startReplaceGroup(-1083878517);
                        composer.endReplaceGroup();
                        composableLambda2 = null;
                    } else {
                        composer.startReplaceGroup(-1083878516);
                        ComposerKt.sourceInformation(composer, "*247@16662L17");
                        ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-2055539112, true, new Function2() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda15
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj5, Object obj6) {
                                return EditorSheetsKt.ParameterSheet$lambda$89$lambda$56$lambda$53$lambda$52(str16, (Composer) obj5, ((Integer) obj6).intValue());
                            }
                        }, composer, 54);
                        composer.endReplaceGroup();
                        composableLambda2 = composableLambdaRememberComposableLambda;
                    }
                    ComposerKt.sourceInformationMarkerStart(composer, 1211939050, "CC(remember):EditorSheets.kt#9igjgp");
                    boolean zChanged3 = composer.changed(mutableState) | composer.changed(creationMode2.ordinal()) | composer.changed(mutableFloatState);
                    Object objRememberedValue3 = composer.rememberedValue();
                    if (zChanged3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue3 = new Function1() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda16
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj5) {
                                return EditorSheetsKt.ParameterSheet$lambda$89$lambda$56$lambda$55$lambda$54(creationMode, mutableState, mutableFloatState, (String) obj5);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue3);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    RoundedCornerShape roundedCornerShape = roundedCornerShapeM1755RoundedCornerShape0680j_4;
                    str = "CC(remember):EditorSheets.kt#9igjgp";
                    OutlinedTextFieldKt.OutlinedTextField(str15, (Function1<? super String, Unit>) objRememberedValue3, modifierSemantics$default, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$EditorSheetsKt.INSTANCE.getLambda$590620842$app(), (Function2<? super Composer, ? super Integer, Unit>) composableLambda2, z, (VisualTransformation) null, keyboardOptions, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) roundedCornerShape, (TextFieldColors) null, composer, 0, 12779568, 0, 6113272);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    boolean zAreEqual2 = Intrinsics.areEqual(ParameterSheet$lambda$17(mutableState).get("keepDigitRunsInOneCell"), "true");
                    ComposerKt.sourceInformationMarkerStart(composer, 1512526403, str);
                    boolean zChanged4 = composer.changed(mutableState) | composer.changed(creationMode2.ordinal()) | composer.changed(mutableFloatState);
                    Object objRememberedValue4 = composer.rememberedValue();
                    if (zChanged4 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue4 = new Function1() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda17
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj5) {
                                return EditorSheetsKt.ParameterSheet$lambda$89$lambda$58$lambda$57(creationMode, mutableState, mutableFloatState, ((Boolean) obj5).booleanValue());
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue4);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComponentsKt.ToggleSetting("连续数字同格", null, zAreEqual2, false, true, false, (Function1) objRememberedValue4, composer, 24582, 42);
                    boolean zAreEqual3 = Intrinsics.areEqual(ParameterSheet$lambda$17(mutableState).get("outputBorders"), "true");
                    ComposerKt.sourceInformationMarkerStart(composer, 1512532371, str);
                    boolean zChanged5 = composer.changed(mutableState) | composer.changed(creationMode2.ordinal()) | composer.changed(mutableFloatState);
                    Object objRememberedValue5 = composer.rememberedValue();
                    if (zChanged5 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue5 = new Function1() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda18
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj5) {
                                return EditorSheetsKt.ParameterSheet$lambda$89$lambda$60$lambda$59(creationMode, mutableState, mutableFloatState, ((Boolean) obj5).booleanValue());
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue5);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComponentsKt.ToggleSetting("输出边框", null, zAreEqual3, false, true, false, (Function1) objRememberedValue5, composer, 24582, 42);
                    composer.endReplaceGroup();
                    obj2 = "true";
                    composer2 = composer;
                    i2 = 1341605231;
                } else {
                    obj = "pageGap";
                    str = "CC(remember):EditorSheets.kt#9igjgp";
                    composer.startReplaceGroup(-356063190);
                    ComposerKt.sourceInformation(composer, "254@17077L492");
                    Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_5 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(4.0f));
                    ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_5, Alignment.INSTANCE.getStart(), composer, 6);
                    ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
                    CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, modifierFillMaxWidth$default2);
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
                    Updater.m4644setimpl(composerM4636constructorimpl2, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4644setimpl(composerM4636constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m4640initimpl(composerM4636constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m4642reconcileimpl(composerM4636constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m4644setimpl(composerM4636constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer, 717575738, "C255@17252L13,255@17289L10,255@17181L145,257@17489L22,257@17530L21,256@17347L204:EditorSheets.kt#o00eoc");
                    Modifier modifierTestTag = TestTagKt.testTag(Modifier.INSTANCE, "automatic_paragraph_heading");
                    ComposerKt.sourceInformationMarkerStart(composer, 715886180, str);
                    Object objRememberedValue6 = composer.rememberedValue();
                    if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue6 = new Function1() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda19
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj5) {
                                return EditorSheetsKt.ParameterSheet$lambda$89$lambda$65$lambda$62$lambda$61((SemanticsPropertyReceiver) obj5);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue6);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    str12 = "C89@4557L9:Column.kt#2w3rfo";
                    obj2 = "true";
                    i2 = 1341605231;
                    LocalizedUiKt.m8673UiTextIbK3jfQ("自动段落", SemanticsModifierKt.semantics$default(modifierTestTag, false, (Function1) objRememberedValue6, 1, null), CloudColors.INSTANCE.m8557getInk0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getTitleSmall(), false, composer, 390, 0, 196600);
                    String str17 = (String) MapsKt.getValue(ParameterSheet$lambda$17(mutableState), "indent");
                    IntRange intRange = new IntRange(0, 5);
                    ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRange, 10));
                    Iterator<Integer> it = intRange.iterator();
                    while (it.hasNext()) {
                        arrayList3.add(String.valueOf(((IntIterator) it).nextInt()));
                    }
                    ArrayList arrayList4 = arrayList3;
                    Modifier modifierNoteDemoTarget2 = NoteDemoControlsKt.noteDemoTarget(TestTagKt.testTag(Modifier.INSTANCE, "field_段落缩进"), "段落缩进", composer, 54);
                    ComposerKt.sourceInformationMarkerStart(composer, 715895084, str);
                    boolean zChanged6 = composer.changed(mutableState) | composer.changed(creationMode2.ordinal()) | composer.changed(mutableFloatState);
                    Object objRememberedValue7 = composer.rememberedValue();
                    if (zChanged6 || objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue7 = new Function1() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda20
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj5) {
                                return EditorSheetsKt.ParameterSheet$lambda$89$lambda$65$lambda$64$lambda$63(creationMode, mutableState, mutableFloatState, (String) obj5);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue7);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComponentsKt.m8573ValuePickernXUVpJQ("段落缩进", str17, arrayList4, "字符", false, modifierNoteDemoTarget2, true, false, null, 0, null, false, (Function1) objRememberedValue7, composer, 1575942, 0, 3984);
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
                    Modifier modifierTestTag2 = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "parameter_double_line");
                    Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_6 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(12.0f));
                    ComposerKt.sourceInformationMarkerStart(composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_6, centerVertically2, composer2, 54);
                    ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                    CompositionLocalMap currentCompositionLocalMap3 = composer2.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer2, modifierTestTag2);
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
                    Composer composerM4636constructorimpl3 = Updater.m4636constructorimpl(composer2);
                    Updater.m4644setimpl(composerM4636constructorimpl3, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4644setimpl(composerM4636constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m4640initimpl(composerM4636constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m4642reconcileimpl(composerM4636constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m4644setimpl(composerM4636constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer2, 1300031060, "C263@17898L10,263@17845L87,266@18170L23,266@18203L83,267@18372L10,264@18002L25,264@17953L840:EditorSheets.kt#o00eoc");
                    LocalizedUiKt.m8673UiTextIbK3jfQ("双横线间隔", RowScope.weight$default(rowScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null), CloudColors.INSTANCE.m8557getInk0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getTitleSmall(), false, composer2, 390, 0, 196600);
                    String str18 = (String) MapsKt.getValue(ParameterSheet$lambda$17(mutableState), "doubleLine");
                    Modifier modifierNoteDemoTarget3 = NoteDemoControlsKt.noteDemoTarget(TestTagKt.testTag(FocusRequesterModifierKt.focusRequester(RowScope.weight$default(rowScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null), (FocusRequester) MapsKt.getValue(map2, "doubleLine")), "field_双横线间隔"), "双横线间隔", composer2, 48);
                    ComposerKt.sourceInformationMarkerStart(composer2, 1427420398, str);
                    Object objRememberedValue8 = composer2.rememberedValue();
                    if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue8 = new Function1() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda21
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj5) {
                                return EditorSheetsKt.ParameterSheet$lambda$89$lambda$72$lambda$67$lambda$66((SemanticsPropertyReceiver) obj5);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue8);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    Modifier modifierSemantics$default2 = SemanticsModifierKt.semantics$default(modifierNoteDemoTarget3, false, (Function1) objRememberedValue8, 1, null);
                    TextStyle bodyMedium = MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodyMedium();
                    RoundedCornerShape roundedCornerShapeM1755RoundedCornerShape0680j_5 = RoundedCornerShapeKt.m1755RoundedCornerShape0680j_4(C1364Dp.m8149constructorimpl(12.0f));
                    KeyboardOptions keyboardOptions2 = new KeyboardOptions(0, (Boolean) null, KeyboardType.INSTANCE.m7833getDecimalPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null);
                    boolean z2 = map.get("doubleLine") != null;
                    final String str19 = (String) map.get("doubleLine");
                    if (str19 == null) {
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
                        ComposableLambda composableLambdaRememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(1119724941, true, new Function2() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda23
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj5, Object obj6) {
                                return EditorSheetsKt.ParameterSheet$lambda$89$lambda$72$lambda$69$lambda$68(str19, (Composer) obj5, ((Integer) obj6).intValue());
                            }
                        }, composer2, 54);
                        composer2.endReplaceGroup();
                        composableLambda = composableLambdaRememberComposableLambda2;
                    }
                    ComposerKt.sourceInformationMarkerStart(composer2, 1427413908, str);
                    boolean zChanged7 = composer2.changed(mutableState) | composer2.changed(creationMode2.ordinal()) | composer2.changed(mutableFloatState);
                    Object objRememberedValue9 = composer2.rememberedValue();
                    if (zChanged7 || objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue9 = new Function1() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda7
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj5) {
                                return EditorSheetsKt.ParameterSheet$lambda$89$lambda$72$lambda$71$lambda$70(creationMode, mutableState, mutableFloatState, (String) obj5);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue9);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    int i14 = i8;
                    OutlinedTextFieldKt.OutlinedTextField(str18, (Function1<? super String, Unit>) objRememberedValue9, modifierSemantics$default2, false, false, bodyMedium, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$EditorSheetsKt.INSTANCE.m8587getLambda$1784080173$app(), (Function2<? super Composer, ? super Integer, Unit>) composableLambda, z2, (VisualTransformation) null, keyboardOptions2, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) roundedCornerShapeM1755RoundedCornerShape0680j_5, (TextFieldColors) null, composer2, 0, 12779568, 0, 6113240);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    boolean zAreEqual4 = Intrinsics.areEqual(ParameterSheet$lambda$17(mutableState).get("doublePage"), obj2);
                    ComposerKt.sourceInformationMarkerStart(composer2, 1512592919, str);
                    boolean zChanged8 = composer2.changed(mutableState) | composer2.changed(creationMode2.ordinal()) | composer2.changed(mutableFloatState);
                    Object objRememberedValue10 = composer2.rememberedValue();
                    if (zChanged8 || objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue10 = new Function1() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda8
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj5) {
                                return EditorSheetsKt.ParameterSheet$lambda$89$lambda$74$lambda$73(creationMode, mutableState, mutableFloatState, ((Boolean) obj5).booleanValue());
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue10);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComponentsKt.ToggleSetting("双页", null, zAreEqual4, false, false, false, (Function1) objRememberedValue10, composer2, 6, 58);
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
                        Map<String, String> mapParameterSheet$lambda$18 = ParameterSheet$lambda$17(mutableState);
                        ComposerKt.sourceInformationMarkerStart(composer2, 1512600404, str);
                        boolean zChanged9 = composer2.changed(mutableState) | composer2.changed(creationMode2.ordinal()) | composer2.changed(mutableFloatState);
                        EditorSheetsKt$ParameterSheet$2$11$1 editorSheetsKt$ParameterSheet$2$11$1RememberedValue = composer2.rememberedValue();
                        if (zChanged9 || editorSheetsKt$ParameterSheet$2$11$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                            editorSheetsKt$ParameterSheet$2$11$1RememberedValue = new EditorSheetsKt$ParameterSheet$2$11$1(creationMode, mutableState, mutableFloatState);
                            composer2.updateRememberedValue(editorSheetsKt$ParameterSheet$2$11$1RememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        String str20 = str;
                        Object obj7 = obj2;
                        ParameterFieldRows(arrayList6, 1, mapParameterSheet$lambda$18, map, map2, (Function2) ((KFunction) editorSheetsKt$ParameterSheet$2$11$1RememberedValue), composer2, 48);
                        boolean zAreEqual5 = Intrinsics.areEqual(ParameterSheet$lambda$17(mutableState).get("mixedPageRows"), obj7);
                        ComposerKt.sourceInformationMarkerStart(composer2, 1512603714, str20);
                        boolean zChanged10 = composer2.changed(mutableState) | composer2.changed(creationMode2.ordinal()) | composer2.changed(mutableFloatState);
                        Object objRememberedValue11 = composer2.rememberedValue();
                        if (zChanged10 || objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue11 = new Function1() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda9
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj8) {
                                    return EditorSheetsKt.ParameterSheet$lambda$89$lambda$78$lambda$77(creationMode, mutableState, mutableFloatState, ((Boolean) obj8).booleanValue());
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue11);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComponentsKt.ToggleSetting("左右页不同行数", null, zAreEqual5, false, false, false, (Function1) objRememberedValue11, composer2, 6, 58);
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
                            Map<String, String> mapParameterSheet$lambda$19 = ParameterSheet$lambda$17(mutableState);
                            ComposerKt.sourceInformationMarkerStart(composer2, 1512613940, str20);
                            boolean zChanged11 = composer2.changed(mutableState) | composer2.changed(creationMode2.ordinal()) | composer2.changed(mutableFloatState);
                            EditorSheetsKt$ParameterSheet$2$14$1 editorSheetsKt$ParameterSheet$2$14$1RememberedValue = composer2.rememberedValue();
                            if (zChanged11 || editorSheetsKt$ParameterSheet$2$14$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                                editorSheetsKt$ParameterSheet$2$14$1RememberedValue = new EditorSheetsKt$ParameterSheet$2$14$1(creationMode, mutableState, mutableFloatState);
                                composer2.updateRememberedValue(editorSheetsKt$ParameterSheet$2$14$1RememberedValue);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            Function2 function2 = (Function2) ((KFunction) editorSheetsKt$ParameterSheet$2$14$1RememberedValue);
                            i10 = -553112988;
                            str5 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                            obj3 = obj7;
                            str4 = str20;
                            ParameterFieldRows(arrayList8, i13, mapParameterSheet$lambda$19, map, map2, function2, composer2, 0);
                            composer2.endReplaceGroup();
                            i4 = -373002954;
                        } else {
                            str5 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                            obj3 = obj7;
                            str4 = str20;
                            i10 = -553112988;
                            i4 = -373002954;
                            i9 = 1;
                            composer2.startReplaceGroup(-373002954);
                            composer2.endReplaceGroup();
                        }
                    } else {
                        str4 = str;
                        obj3 = obj2;
                        str5 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                        i9 = i14;
                        i4 = -373002954;
                        i10 = -553112988;
                        composer2.startReplaceGroup(-373002954);
                    }
                    composer2.endReplaceGroup();
                    boolean zAreEqual6 = Intrinsics.areEqual(ParameterSheet$lambda$17(mutableState).get("outputBorders"), obj3);
                    ComposerKt.sourceInformationMarkerStart(composer2, 1512618067, str4);
                    boolean zChanged12 = composer2.changed(mutableState) | composer2.changed(creationMode2.ordinal()) | composer2.changed(mutableFloatState);
                    Object objRememberedValue12 = composer2.rememberedValue();
                    if (zChanged12 || objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue12 = new Function1() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda10
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj9) {
                                return EditorSheetsKt.ParameterSheet$lambda$89$lambda$82$lambda$81(creationMode, mutableState, mutableFloatState, ((Boolean) obj9).booleanValue());
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue12);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    i6 = i10;
                    Composer composer5 = composer2;
                    str3 = str5;
                    str2 = str4;
                    i7 = i9;
                    i3 = 1341605231;
                    i5 = 0;
                    ComponentsKt.ToggleSetting("输出边框", null, zAreEqual6, false, false, false, (Function1) objRememberedValue12, composer5, 6, 58);
                    composer3 = composer5;
                    NoteBackgroundKt.NoteBackgroundActions(workbenchState, composer3, 0);
                } else {
                    str2 = str;
                    i3 = i2;
                    composer3 = composer2;
                    i4 = -373002954;
                    i5 = 0;
                    i6 = -553112988;
                    str3 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                    i7 = 1;
                    composer3.startReplaceGroup(-373002954);
                }
                composer3.endReplaceGroup();
                composer3.endReplaceGroup();
            }
            if (creationMode == CreationMode.NOTE) {
                composer3.startReplaceGroup(-353327223);
                ComposerKt.sourceInformation(composer3, "291@19899L22,291@19837L309");
                str10 = null;
                Modifier modifierNoteDemoTarget4 = NoteDemoControlsKt.noteDemoTarget(TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, i7, null), "parameter_direction"), "文字方向", composer3, 54);
                int i15 = i7;
                Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_7 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(14.0f));
                ComposerKt.sourceInformationMarkerStart(composer3, i3, str13);
                MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_7, Alignment.INSTANCE.getStart(), composer3, 6);
                str8 = str14;
                ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, str8);
                int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, i5));
                CompositionLocalMap currentCompositionLocalMap4 = composer3.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composer3, modifierNoteDemoTarget4);
                int i16 = i5;
                Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer3, i6, str3);
                if (!(composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer3.startReusableNode();
                if (composer3.getInserting()) {
                    composer3.createNode(constructor4);
                } else {
                    composer3.useNode();
                }
                Composer composerM4636constructorimpl4 = Updater.m4636constructorimpl(composer3);
                Updater.m4644setimpl(composerM4636constructorimpl4, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4644setimpl(composerM4636constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4640initimpl(composerM4636constructorimpl4, Integer.valueOf(iHashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4642reconcileimpl(composerM4636constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4644setimpl(composerM4636constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer3, 2093002350, str12);
                ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer3, -1958331148, "C292@19992L20,293@20104L27,293@20029L103:EditorSheets.kt#o00eoc");
                ComponentsKt.SectionTitle("文字方向", null, composer3, 6, 2);
                String[] strArr = new String[3];
                strArr[i16] = "横向";
                strArr[i15] = "竖向右向左";
                strArr[2] = "竖向左向右";
                List listListOf2 = CollectionsKt.listOf((Object[]) strArr);
                String str21 = (String) MapsKt.getValue(ParameterSheet$lambda$17(mutableState), "direction");
                str9 = str2;
                ComposerKt.sourceInformationMarkerStart(composer3, -478810498, str9);
                boolean zChanged13 = composer3.changed(creationMode2.ordinal()) | composer3.changed(mutableState) | composer3.changed(mutableFloatState);
                Object objRememberedValue13 = composer3.rememberedValue();
                if (zChanged13 || objRememberedValue13 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue13 = new Function1() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda12
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj9) {
                            return EditorSheetsKt.ParameterSheet$lambda$89$lambda$85$lambda$84$lambda$83(creationMode, mutableState, mutableFloatState, (String) obj9);
                        }
                    };
                    composer3.updateRememberedValue(objRememberedValue13);
                }
                ComposerKt.sourceInformationMarkerEnd(composer3);
                Composer composer6 = composer3;
                i11 = i15;
                str7 = str3;
                str11 = str12;
                str6 = str13;
                ComponentsKt.ChoiceChips(listListOf2, str21, (Function1) objRememberedValue13, null, false, composer6, 6, 24);
                composer4 = composer6;
                ComposerKt.sourceInformationMarkerEnd(composer4);
                ComposerKt.sourceInformationMarkerEnd(composer4);
                composer4.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer4);
                ComposerKt.sourceInformationMarkerEnd(composer4);
                ComposerKt.sourceInformationMarkerEnd(composer4);
            } else {
                i11 = i7;
                str6 = str13;
                str7 = str3;
                composer4 = composer3;
                str8 = str14;
                str9 = str2;
                str10 = null;
                str11 = str12;
                composer4.startReplaceGroup(i4);
            }
            composer4.endReplaceGroup();
            Modifier modifierNoteDemoTarget5 = NoteDemoControlsKt.noteDemoTarget(TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, i11, str10), "parameter_rotation"), "页面旋转", composer4, 54);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_8 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(14.0f));
            ComposerKt.sourceInformationMarkerStart(composer4, 1341605231, str6);
            MeasurePolicy measurePolicyColumnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_8, Alignment.INSTANCE.getStart(), composer4, 6);
            ComposerKt.sourceInformationMarkerStart(composer4, -1159599143, str8);
            int iHashCode5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer4, 0));
            CompositionLocalMap currentCompositionLocalMap5 = composer4.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composer4, modifierNoteDemoTarget5);
            Function0<ComposeUiNode> constructor5 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer4, -553112988, str7);
            if (!(composer4.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer4.startReusableNode();
            if (composer4.getInserting()) {
                composer4.createNode(constructor5);
            } else {
                composer4.useNode();
            }
            Composer composerM4636constructorimpl5 = Updater.m4636constructorimpl(composer4);
            Updater.m4644setimpl(composerM4636constructorimpl5, measurePolicyColumnMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(composerM4636constructorimpl5, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(composerM4636constructorimpl5, Integer.valueOf(iHashCode5), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(composerM4636constructorimpl5, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(composerM4636constructorimpl5, modifierMaterializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer4, 2093002350, str11);
            ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer4, 715857173, "C297@20315L20,298@20486L44,298@20348L183:EditorSheets.kt#o00eoc");
            ComponentsKt.SectionTitle("页面旋转", str10, composer4, 6, 2);
            if (creationMode == CreationMode.FONDANT) {
                String[] strArr2 = new String[4];
                strArr2[0] = "0°";
                strArr2[i11] = "90°";
                strArr2[2] = "180°";
                strArr2[3] = "270°";
                listListOf = CollectionsKt.listOf((Object[]) strArr2);
            } else {
                String[] strArr3 = new String[3];
                strArr3[0] = "0°";
                strArr3[i11] = "90°";
                strArr3[2] = "180°";
                listListOf = CollectionsKt.listOf((Object[]) strArr3);
            }
            String str22 = ((Object) ParameterSheet$lambda$17(mutableState).get("rotation")) + "°";
            ComposerKt.sourceInformationMarkerStart(composer4, -808186526, str9);
            boolean zChanged14 = composer4.changed(mutableState) | composer4.changed(creationMode2.ordinal()) | composer4.changed(mutableFloatState);
            Object objRememberedValue14 = composer4.rememberedValue();
            if (zChanged14 || objRememberedValue14 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue14 = new Function1() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda13
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj9) {
                        return EditorSheetsKt.ParameterSheet$lambda$89$lambda$88$lambda$87$lambda$86(creationMode, mutableState, mutableFloatState, (String) obj9);
                    }
                };
                composer4.updateRememberedValue(objRememberedValue14);
            }
            ComposerKt.sourceInformationMarkerEnd(composer4);
            ComponentsKt.ChoiceChips(listListOf, str22, (Function1) objRememberedValue14, null, false, composer4, 0, 24);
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
        Composer composerStartRestartGroup = composer.startRestartGroup(1995366386);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(ParameterFieldRows)N(fields,columns,entries,errors,focus,onChange)*314@20946L398:EditorSheets.kt#o00eoc");
        if ((i2 & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(list) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(i) ? 32 : 16;
        }
        if ((i2 & KyberEngine.KyberPolyBytes) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(map) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(map2) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(map3) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function2) ? 131072 : 65536;
        }
        int i4 = 0;
        if (composerStartRestartGroup.shouldExecute((74899 & i3) != 74898, i3 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1995366386, i3, -1, "com.example.xie.workbench.ParameterFieldRows (EditorSheets.kt:312)");
            }
            Iterator it = CollectionsKt.chunked(list, i).iterator();
            while (it.hasNext()) {
                List list2 = (List) it.next();
                Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(12.0f));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Modifier.Companion companion = Modifier.INSTANCE;
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_4, Alignment.INSTANCE.getTop(), composerStartRestartGroup, 6);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, i4));
                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                Iterator it2 = it;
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
                Updater.m4644setimpl(composerM4636constructorimpl, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4644setimpl(composerM4636constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4640initimpl(composerM4636constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4642reconcileimpl(composerM4636constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4644setimpl(composerM4636constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 606527195, "C:EditorSheets.kt#o00eoc");
                composerStartRestartGroup.startReplaceGroup(-1365907808);
                ComposerKt.sourceInformation(composerStartRestartGroup, "*316@21112L27,316@21058L196");
                Iterator it3 = list2.iterator();
                while (it3.hasNext()) {
                    final ParameterField parameterField = (ParameterField) it3.next();
                    int i5 = i3;
                    String label = parameterField.getLabel();
                    String str = (String) MapsKt.getValue(map, parameterField.getKey());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1240001366, "CC(remember):EditorSheets.kt#9igjgp");
                    boolean zChanged = ((i5 & 458752) == 131072) | composerStartRestartGroup.changed(parameterField);
                    Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function1() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return EditorSheetsKt.m130x9f5ce53d(function2, parameterField, (String) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComponentsKt.NumberField(label, str, (Function1) objRememberedValue, FocusRequesterModifierKt.focusRequester(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), (FocusRequester) MapsKt.getValue(map3, parameterField.getKey())), parameterField.getUnit(), map2.get(parameterField.getKey()), false, composerStartRestartGroup, 0, 64);
                    it3 = it3;
                    i3 = i5;
                    rowScopeInstance = rowScopeInstance;
                }
                int i6 = i3;
                RowScopeInstance rowScopeInstance2 = rowScopeInstance;
                composerStartRestartGroup.endReplaceGroup();
                if (list2.size() < i) {
                    composerStartRestartGroup.startReplaceGroup(-1365898938);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "319@21307L27");
                    SpacerKt.Spacer(RowScope.weight$default(rowScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null), composerStartRestartGroup, 0);
                } else {
                    composerStartRestartGroup.startReplaceGroup(585667511);
                }
                composerStartRestartGroup.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                i4 = 0;
                it = it2;
                i3 = i6;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return EditorSheetsKt.ParameterFieldRows$lambda$100(list, i, map, map2, map3, function2, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: ParameterFieldRows$lambda$99$lambda$98$lambda$97$lambda$96$lambda$95 */
    static final Unit m130x9f5ce53d(Function2 function2, ParameterField parameterField, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function2.invoke(parameterField.getKey(), it);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:105:0x022e  */
    /* JADX WARN: Code duplicated, block: B:108:0x0233  */
    /* JADX WARN: Code duplicated, block: B:109:0x0237  */
    /* JADX WARN: Code duplicated, block: B:112:0x0256  */
    /* JADX WARN: Code duplicated, block: B:114:0x025e  */
    /* JADX WARN: Code duplicated, block: B:117:0x02be  */
    /* JADX WARN: Code duplicated, block: B:119:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:121:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:124:0x0301  */
    /* JADX WARN: Code duplicated, block: B:125:0x0303  */
    /* JADX WARN: Code duplicated, block: B:128:0x030b  */
    /* JADX WARN: Code duplicated, block: B:130:0x0313  */
    /* JADX WARN: Code duplicated, block: B:132:0x0325  */
    /* JADX WARN: Code duplicated, block: B:135:0x0334  */
    /* JADX WARN: Code duplicated, block: B:78:0x017d  */
    /* JADX WARN: Code duplicated, block: B:79:0x017f  */
    /* JADX WARN: Code duplicated, block: B:82:0x018c  */
    /* JADX WARN: Code duplicated, block: B:84:0x0194  */
    /* JADX WARN: Code duplicated, block: B:87:0x01be  */
    /* JADX WARN: Code duplicated, block: B:90:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:93:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:97:0x0214 A[ADDED_TO_REGION] */
    public static final void TextInputSheet(final WorkbenchState state, final CreationMode mode, Composer composer, final int i) {
        int i2;
        final CreationMode creationMode;
        final WorkbenchState workbenchState;
        Composer composer2;
        LessonElement lessonElementActive;
        int i3;
        Integer intOrNull;
        int i4;
        int i5;
        boolean z;
        boolean zChanged;
        Object objRememberedValue;
        final MutableState mutableState;
        Object objRememberedValue2;
        final MutableState mutableState2;
        boolean zChangedInstance;
        Object objRememberedValue3;
        Integer num;
        final boolean z2;
        String str;
        boolean zChanged2;
        Object objRememberedValue4;
        boolean zChanged3;
        Object objRememberedValue5;
        boolean z3;
        boolean z4;
        Object objRememberedValue6;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(mode, "mode");
        Composer composerStartRestartGroup = composer.startRestartGroup(-756290265);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(TextInputSheet)N(state,mode)326@21477L7,333@21830L37,333@21794L73,334@21925L61,334@21889L97,336@22132L55,336@22115L72,337@22224L25,337@22207L42,338@22290L42,338@22273L59,340@22508L55,340@22574L1172,360@23748L3224,340@22443L4529:EditorSheets.kt#o00eoc");
        if ((i & 6) == 0) {
            i2 = i | (composerStartRestartGroup.changedInstance(state) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(mode.ordinal()) ? 32 : 16;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-756290265, i2, -1, "com.example.xie.workbench.TextInputSheet (EditorSheets.kt:325)");
            }
            ProvidableCompositionLocal<NoteDemoStep> localNoteDemo = NoteDemoControlsKt.getLocalNoteDemo();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localNoteDemo);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            boolean z5 = objConsume != null;
            final EditorDraft editorDraft = (EditorDraft) MapsKt.getValue(state.getDrafts(), mode);
            final String text = editorDraft.getText();
            if (!mode.isPageEditor() || (lessonElementActive = editorDraft.getLesson().active(editorDraft.getPage())) == null || !lessonElementActive.getVector().isEmpty() || editorDraft.getLesson().getFlowIds().contains(lessonElementActive.getId())) {
                lessonElementActive = null;
            }
            final int lines = lessonElementActive != null ? lessonElementActive.getLines() : 0;
            Object[] objArr = {mode, lessonElementActive != null ? lessonElementActive.getId() : null};
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -945456372, "CC(remember):EditorSheets.kt#9igjgp");
            boolean zChanged4 = composerStartRestartGroup.changed(lines);
            Object objRememberedValue7 = composerStartRestartGroup.rememberedValue();
            if (zChanged4 || objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue7 = new Function0() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda73
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(lines > 0), null, 2, null);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final MutableState mutableState3 = (MutableState) RememberSaveableKt.rememberSaveable(objArr, (Function0) objRememberedValue7, composerStartRestartGroup, 0);
            Object[] objArr2 = {mode, lessonElementActive != null ? lessonElementActive.getId() : null};
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -945453308, "CC(remember):EditorSheets.kt#9igjgp");
            boolean zChanged5 = composerStartRestartGroup.changed(lines);
            Object objRememberedValue8 = composerStartRestartGroup.rememberedValue();
            if (zChanged5 || objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue8 = new Function0() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda75
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(String.valueOf(RangesKt.coerceAtLeast(lines, 1)), null, 2, null);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final MutableState mutableState4 = (MutableState) RememberSaveableKt.rememberSaveable(objArr2, (Function0) objRememberedValue8, composerStartRestartGroup, 0);
            if (lessonElementActive == null || !TextInputSheet$lambda$104(mutableState3)) {
                i3 = 0;
                intOrNull = 0;
            } else {
                intOrNull = StringsKt.toIntOrNull(TextInputSheet$lambda$108(mutableState4));
                if (intOrNull != null) {
                    int iIntValue = intOrNull.intValue();
                    i3 = 0;
                    i4 = (1 > iIntValue || iIntValue >= 101) ? 0 : 0;
                    Object[] objArr3 = new Object[i4];
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -945446690, "CC(remember):EditorSheets.kt#9igjgp");
                    boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(state);
                    i5 = i2 & 112;
                    final LessonElement lessonElement = lessonElementActive;
                    if (i5 == 32) {
                        z = true;
                    } else {
                        z = false;
                    }
                    zChanged = z | zChangedInstance2 | composerStartRestartGroup.changed(text);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function0() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda76
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return EditorSheetsKt.TextInputSheet$lambda$112$lambda$111(state, mode, text);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    mutableState = (MutableState) RememberSaveableKt.rememberSaveable(objArr3, (Function0) objRememberedValue, composerStartRestartGroup, 0);
                    Object[] objArr4 = new Object[0];
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -945443776, "CC(remember):EditorSheets.kt#9igjgp");
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new Function0() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda78
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    mutableState2 = (MutableState) RememberSaveableKt.rememberSaveable(objArr4, (Function0) objRememberedValue2, composerStartRestartGroup, 48);
                    Object[] objArr5 = new Object[0];
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -945441647, "CC(remember):EditorSheets.kt#9igjgp");
                    zChangedInstance = composerStartRestartGroup.changedInstance(editorDraft);
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (zChangedInstance) {
                        num = intOrNull;
                    } else {
                        num = intOrNull;
                        if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        final MutableState mutableState5 = (MutableState) RememberSaveableKt.rememberSaveable(objArr5, (Function0) objRememberedValue3, composerStartRestartGroup, 0);
                        if (Intrinsics.areEqual(TextInputSheet$lambda$113(mutableState), text) || num == null || num.intValue() != lines || TextInputSheet$lambda$121(mutableState5) != editorDraft.getNote().getFormulaMode()) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (mode == CreationMode.FONDANT) {
                            str = "创建文字";
                        } else {
                            str = "输入内容";
                        }
                        String str2 = str;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -945434658, "CC(remember):EditorSheets.kt#9igjgp");
                        zChanged2 = composerStartRestartGroup.changed(z2) | composerStartRestartGroup.changed(mutableState2) | composerStartRestartGroup.changedInstance(state);
                        objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                        if (zChanged2 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue4 = new Function0() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda80
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return EditorSheetsKt.TextInputSheet$lambda$124$lambda$123(z2, state, mutableState2);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        final Integer num2 = num;
                        ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(1077724842, true, new Function2() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda81
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return EditorSheetsKt.TextInputSheet$lambda$130(num2, mode, state, mutableState, mutableState5, lessonElement, lines, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composerStartRestartGroup, 54);
                        final boolean z6 = z5;
                        Function3 function3 = new Function3() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda82
                            @Override // kotlin.jvm.functions.Function3
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return EditorSheetsKt.TextInputSheet$lambda$151(mode, mutableState5, mutableState, state, lessonElement, z6, mutableState3, num2, mutableState4, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                            }
                        };
                        creationMode = mode;
                        workbenchState = state;
                        composer2 = composerStartRestartGroup;
                        SheetFrame(str2, (Function0) objRememberedValue4, composableLambdaRememberComposableLambda, false, ComposableLambdaKt.rememberComposableLambda(-1529062696, true, function3, composerStartRestartGroup, 54), composer2, 24960, 8);
                        if (TextInputSheet$lambda$117(mutableState2)) {
                            composer2.startReplaceGroup(-945291182);
                            ComposerKt.sourceInformation(composer2, "404@27004L19,404@27025L71,404@26990L107");
                            ComposerKt.sourceInformationMarkerStart(composer2, -945290822, "CC(remember):EditorSheets.kt#9igjgp");
                            zChanged3 = composer2.changed(mutableState2);
                            objRememberedValue5 = composer2.rememberedValue();
                            if (zChanged3 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue5 = new Function0() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda83
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return EditorSheetsKt.TextInputSheet$lambda$153$lambda$152(mutableState2);
                                    }
                                };
                                composer2.updateRememberedValue(objRememberedValue5);
                            }
                            Function0 function0 = (Function0) objRememberedValue5;
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            ComposerKt.sourceInformationMarkerStart(composer2, -945290098, "CC(remember):EditorSheets.kt#9igjgp");
                            boolean zChanged6 = composer2.changed(mutableState2) | composer2.changedInstance(workbenchState);
                            if (i5 == 32) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            z4 = zChanged6 | z3;
                            objRememberedValue6 = composer2.rememberedValue();
                            if (z4 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue6 = new Function0() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda84
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return EditorSheetsKt.TextInputSheet$lambda$155$lambda$154(workbenchState, creationMode, mutableState2);
                                    }
                                };
                                composer2.updateRememberedValue(objRememberedValue6);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            DiscardDialog(function0, (Function0) objRememberedValue6, composer2, 0);
                        } else {
                            composer2.startReplaceGroup(733966043);
                        }
                        composer2.endReplaceGroup();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                    objRememberedValue3 = new Function0() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda79
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(editorDraft.getNote().getFormulaMode(), null, 2, null);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    final MutableState mutableState6 = (MutableState) RememberSaveableKt.rememberSaveable(objArr5, (Function0) objRememberedValue3, composerStartRestartGroup, 0);
                    if (Intrinsics.areEqual(TextInputSheet$lambda$113(mutableState), text)) {
                        z2 = true;
                    } else {
                        z2 = true;
                    }
                    if (mode == CreationMode.FONDANT) {
                        str = "创建文字";
                    } else {
                        str = "输入内容";
                    }
                    String str3 = str;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -945434658, "CC(remember):EditorSheets.kt#9igjgp");
                    zChanged2 = composerStartRestartGroup.changed(z2) | composerStartRestartGroup.changed(mutableState2) | composerStartRestartGroup.changedInstance(state);
                    objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                    if (zChanged2) {
                        objRememberedValue4 = new Function0() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda80
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return EditorSheetsKt.TextInputSheet$lambda$124$lambda$123(z2, state, mutableState2);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                    } else {
                        objRememberedValue4 = new Function0() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda80
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return EditorSheetsKt.TextInputSheet$lambda$124$lambda$123(z2, state, mutableState2);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    final Integer num3 = num;
                    ComposableLambda composableLambdaRememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(1077724842, true, new Function2() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda81
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return EditorSheetsKt.TextInputSheet$lambda$130(num3, mode, state, mutableState, mutableState6, lessonElement, lines, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54);
                    final boolean z7 = z5;
                    Function3 function4 = new Function3() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda82
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return EditorSheetsKt.TextInputSheet$lambda$151(mode, mutableState6, mutableState, state, lessonElement, z7, mutableState3, num3, mutableState4, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    };
                    creationMode = mode;
                    workbenchState = state;
                    composer2 = composerStartRestartGroup;
                    SheetFrame(str3, (Function0) objRememberedValue4, composableLambdaRememberComposableLambda2, false, ComposableLambdaKt.rememberComposableLambda(-1529062696, true, function4, composerStartRestartGroup, 54), composer2, 24960, 8);
                    if (TextInputSheet$lambda$117(mutableState2)) {
                        composer2.startReplaceGroup(-945291182);
                        ComposerKt.sourceInformation(composer2, "404@27004L19,404@27025L71,404@26990L107");
                        ComposerKt.sourceInformationMarkerStart(composer2, -945290822, "CC(remember):EditorSheets.kt#9igjgp");
                        zChanged3 = composer2.changed(mutableState2);
                        objRememberedValue5 = composer2.rememberedValue();
                        if (zChanged3) {
                            objRememberedValue5 = new Function0() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda83
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return EditorSheetsKt.TextInputSheet$lambda$153$lambda$152(mutableState2);
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue5);
                        } else {
                            objRememberedValue5 = new Function0() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda83
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return EditorSheetsKt.TextInputSheet$lambda$153$lambda$152(mutableState2);
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue5);
                        }
                        Function0 function1 = (Function0) objRememberedValue5;
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerStart(composer2, -945290098, "CC(remember):EditorSheets.kt#9igjgp");
                        boolean zChanged7 = composer2.changed(mutableState2) | composer2.changedInstance(workbenchState);
                        if (i5 == 32) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        z4 = zChanged7 | z3;
                        objRememberedValue6 = composer2.rememberedValue();
                        if (z4) {
                            objRememberedValue6 = new Function0() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda84
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return EditorSheetsKt.TextInputSheet$lambda$155$lambda$154(workbenchState, creationMode, mutableState2);
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue6);
                        } else {
                            objRememberedValue6 = new Function0() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda84
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return EditorSheetsKt.TextInputSheet$lambda$155$lambda$154(workbenchState, creationMode, mutableState2);
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue6);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        DiscardDialog(function1, (Function0) objRememberedValue6, composer2, 0);
                    } else {
                        composer2.startReplaceGroup(733966043);
                    }
                    composer2.endReplaceGroup();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
                intOrNull = null;
                Object[] objArr6 = new Object[i4];
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -945446690, "CC(remember):EditorSheets.kt#9igjgp");
                boolean zChangedInstance3 = composerStartRestartGroup.changedInstance(state);
                i5 = i2 & 112;
                final LessonElement lessonElement2 = lessonElementActive;
                if (i5 == 32) {
                    z = true;
                } else {
                    z = false;
                }
                zChanged = z | zChangedInstance3 | composerStartRestartGroup.changed(text);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChanged) {
                    objRememberedValue = new Function0() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda76
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return EditorSheetsKt.TextInputSheet$lambda$112$lambda$111(state, mode, text);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = new Function0() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda76
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return EditorSheetsKt.TextInputSheet$lambda$112$lambda$111(state, mode, text);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                mutableState = (MutableState) RememberSaveableKt.rememberSaveable(objArr6, (Function0) objRememberedValue, composerStartRestartGroup, 0);
                Object[] objArr7 = new Object[0];
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -945443776, "CC(remember):EditorSheets.kt#9igjgp");
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function0() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda78
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                mutableState2 = (MutableState) RememberSaveableKt.rememberSaveable(objArr7, (Function0) objRememberedValue2, composerStartRestartGroup, 48);
                Object[] objArr8 = new Object[0];
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -945441647, "CC(remember):EditorSheets.kt#9igjgp");
                zChangedInstance = composerStartRestartGroup.changedInstance(editorDraft);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance) {
                    num = intOrNull;
                    if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    final MutableState mutableState7 = (MutableState) RememberSaveableKt.rememberSaveable(objArr8, (Function0) objRememberedValue3, composerStartRestartGroup, 0);
                    if (Intrinsics.areEqual(TextInputSheet$lambda$113(mutableState), text)) {
                        z2 = true;
                    } else {
                        z2 = true;
                    }
                    if (mode == CreationMode.FONDANT) {
                        str = "创建文字";
                    } else {
                        str = "输入内容";
                    }
                    String str4 = str;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -945434658, "CC(remember):EditorSheets.kt#9igjgp");
                    zChanged2 = composerStartRestartGroup.changed(z2) | composerStartRestartGroup.changed(mutableState2) | composerStartRestartGroup.changedInstance(state);
                    objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                    if (zChanged2) {
                        objRememberedValue4 = new Function0() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda80
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return EditorSheetsKt.TextInputSheet$lambda$124$lambda$123(z2, state, mutableState2);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                    } else {
                        objRememberedValue4 = new Function0() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda80
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return EditorSheetsKt.TextInputSheet$lambda$124$lambda$123(z2, state, mutableState2);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    final Integer num4 = num;
                    ComposableLambda composableLambdaRememberComposableLambda3 = ComposableLambdaKt.rememberComposableLambda(1077724842, true, new Function2() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda81
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return EditorSheetsKt.TextInputSheet$lambda$130(num4, mode, state, mutableState, mutableState7, lessonElement2, lines, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54);
                    final boolean z8 = z5;
                    Function3 function5 = new Function3() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda82
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return EditorSheetsKt.TextInputSheet$lambda$151(mode, mutableState7, mutableState, state, lessonElement2, z8, mutableState3, num4, mutableState4, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    };
                    creationMode = mode;
                    workbenchState = state;
                    composer2 = composerStartRestartGroup;
                    SheetFrame(str4, (Function0) objRememberedValue4, composableLambdaRememberComposableLambda3, false, ComposableLambdaKt.rememberComposableLambda(-1529062696, true, function5, composerStartRestartGroup, 54), composer2, 24960, 8);
                    if (TextInputSheet$lambda$117(mutableState2)) {
                        composer2.startReplaceGroup(-945291182);
                        ComposerKt.sourceInformation(composer2, "404@27004L19,404@27025L71,404@26990L107");
                        ComposerKt.sourceInformationMarkerStart(composer2, -945290822, "CC(remember):EditorSheets.kt#9igjgp");
                        zChanged3 = composer2.changed(mutableState2);
                        objRememberedValue5 = composer2.rememberedValue();
                        if (zChanged3) {
                            objRememberedValue5 = new Function0() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda83
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return EditorSheetsKt.TextInputSheet$lambda$153$lambda$152(mutableState2);
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue5);
                        } else {
                            objRememberedValue5 = new Function0() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda83
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return EditorSheetsKt.TextInputSheet$lambda$153$lambda$152(mutableState2);
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue5);
                        }
                        Function0 function2 = (Function0) objRememberedValue5;
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerStart(composer2, -945290098, "CC(remember):EditorSheets.kt#9igjgp");
                        boolean zChanged8 = composer2.changed(mutableState2) | composer2.changedInstance(workbenchState);
                        if (i5 == 32) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        z4 = zChanged8 | z3;
                        objRememberedValue6 = composer2.rememberedValue();
                        if (z4) {
                            objRememberedValue6 = new Function0() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda84
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return EditorSheetsKt.TextInputSheet$lambda$155$lambda$154(workbenchState, creationMode, mutableState2);
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue6);
                        } else {
                            objRememberedValue6 = new Function0() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda84
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return EditorSheetsKt.TextInputSheet$lambda$155$lambda$154(workbenchState, creationMode, mutableState2);
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue6);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        DiscardDialog(function2, (Function0) objRememberedValue6, composer2, 0);
                    } else {
                        composer2.startReplaceGroup(733966043);
                    }
                    composer2.endReplaceGroup();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    num = intOrNull;
                }
                objRememberedValue3 = new Function0() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda79
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(editorDraft.getNote().getFormulaMode(), null, 2, null);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                final MutableState mutableState8 = (MutableState) RememberSaveableKt.rememberSaveable(objArr8, (Function0) objRememberedValue3, composerStartRestartGroup, 0);
                if (Intrinsics.areEqual(TextInputSheet$lambda$113(mutableState), text)) {
                    z2 = true;
                } else {
                    z2 = true;
                }
                if (mode == CreationMode.FONDANT) {
                    str = "创建文字";
                } else {
                    str = "输入内容";
                }
                String str5 = str;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -945434658, "CC(remember):EditorSheets.kt#9igjgp");
                zChanged2 = composerStartRestartGroup.changed(z2) | composerStartRestartGroup.changed(mutableState2) | composerStartRestartGroup.changedInstance(state);
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (zChanged2) {
                    objRememberedValue4 = new Function0() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda80
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return EditorSheetsKt.TextInputSheet$lambda$124$lambda$123(z2, state, mutableState2);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                } else {
                    objRememberedValue4 = new Function0() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda80
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return EditorSheetsKt.TextInputSheet$lambda$124$lambda$123(z2, state, mutableState2);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                final Integer num5 = num;
                ComposableLambda composableLambdaRememberComposableLambda4 = ComposableLambdaKt.rememberComposableLambda(1077724842, true, new Function2() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda81
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return EditorSheetsKt.TextInputSheet$lambda$130(num5, mode, state, mutableState, mutableState8, lessonElement2, lines, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54);
                final boolean z9 = z5;
                Function3 function6 = new Function3() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda82
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return EditorSheetsKt.TextInputSheet$lambda$151(mode, mutableState8, mutableState, state, lessonElement2, z9, mutableState3, num5, mutableState4, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                };
                creationMode = mode;
                workbenchState = state;
                composer2 = composerStartRestartGroup;
                SheetFrame(str5, (Function0) objRememberedValue4, composableLambdaRememberComposableLambda4, false, ComposableLambdaKt.rememberComposableLambda(-1529062696, true, function6, composerStartRestartGroup, 54), composer2, 24960, 8);
                if (TextInputSheet$lambda$117(mutableState2)) {
                    composer2.startReplaceGroup(-945291182);
                    ComposerKt.sourceInformation(composer2, "404@27004L19,404@27025L71,404@26990L107");
                    ComposerKt.sourceInformationMarkerStart(composer2, -945290822, "CC(remember):EditorSheets.kt#9igjgp");
                    zChanged3 = composer2.changed(mutableState2);
                    objRememberedValue5 = composer2.rememberedValue();
                    if (zChanged3) {
                        objRememberedValue5 = new Function0() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda83
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return EditorSheetsKt.TextInputSheet$lambda$153$lambda$152(mutableState2);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue5);
                    } else {
                        objRememberedValue5 = new Function0() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda83
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return EditorSheetsKt.TextInputSheet$lambda$153$lambda$152(mutableState2);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue5);
                    }
                    Function0 function7 = (Function0) objRememberedValue5;
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerStart(composer2, -945290098, "CC(remember):EditorSheets.kt#9igjgp");
                    boolean zChanged9 = composer2.changed(mutableState2) | composer2.changedInstance(workbenchState);
                    if (i5 == 32) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z4 = zChanged9 | z3;
                    objRememberedValue6 = composer2.rememberedValue();
                    if (z4) {
                        objRememberedValue6 = new Function0() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda84
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return EditorSheetsKt.TextInputSheet$lambda$155$lambda$154(workbenchState, creationMode, mutableState2);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue6);
                    } else {
                        objRememberedValue6 = new Function0() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda84
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return EditorSheetsKt.TextInputSheet$lambda$155$lambda$154(workbenchState, creationMode, mutableState2);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue6);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    DiscardDialog(function7, (Function0) objRememberedValue6, composer2, 0);
                } else {
                    composer2.startReplaceGroup(733966043);
                }
                composer2.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            i4 = i3;
            Object[] objArr9 = new Object[i4];
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -945446690, "CC(remember):EditorSheets.kt#9igjgp");
            boolean zChangedInstance4 = composerStartRestartGroup.changedInstance(state);
            i5 = i2 & 112;
            final LessonElement lessonElement3 = lessonElementActive;
            if (i5 == 32) {
                z = true;
            } else {
                z = false;
            }
            zChanged = z | zChangedInstance4 | composerStartRestartGroup.changed(text);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged) {
                objRememberedValue = new Function0() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda76
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return EditorSheetsKt.TextInputSheet$lambda$112$lambda$111(state, mode, text);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                objRememberedValue = new Function0() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda76
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return EditorSheetsKt.TextInputSheet$lambda$112$lambda$111(state, mode, text);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            mutableState = (MutableState) RememberSaveableKt.rememberSaveable(objArr9, (Function0) objRememberedValue, composerStartRestartGroup, 0);
            Object[] objArr10 = new Object[0];
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -945443776, "CC(remember):EditorSheets.kt#9igjgp");
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda78
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            mutableState2 = (MutableState) RememberSaveableKt.rememberSaveable(objArr10, (Function0) objRememberedValue2, composerStartRestartGroup, 48);
            Object[] objArr11 = new Object[0];
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -945441647, "CC(remember):EditorSheets.kt#9igjgp");
            zChangedInstance = composerStartRestartGroup.changedInstance(editorDraft);
            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance) {
                num = intOrNull;
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                final MutableState mutableState9 = (MutableState) RememberSaveableKt.rememberSaveable(objArr11, (Function0) objRememberedValue3, composerStartRestartGroup, 0);
                if (Intrinsics.areEqual(TextInputSheet$lambda$113(mutableState), text)) {
                    z2 = true;
                } else {
                    z2 = true;
                }
                if (mode == CreationMode.FONDANT) {
                    str = "创建文字";
                } else {
                    str = "输入内容";
                }
                String str6 = str;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -945434658, "CC(remember):EditorSheets.kt#9igjgp");
                zChanged2 = composerStartRestartGroup.changed(z2) | composerStartRestartGroup.changed(mutableState2) | composerStartRestartGroup.changedInstance(state);
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (zChanged2) {
                    objRememberedValue4 = new Function0() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda80
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return EditorSheetsKt.TextInputSheet$lambda$124$lambda$123(z2, state, mutableState2);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                } else {
                    objRememberedValue4 = new Function0() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda80
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return EditorSheetsKt.TextInputSheet$lambda$124$lambda$123(z2, state, mutableState2);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                final Integer num6 = num;
                ComposableLambda composableLambdaRememberComposableLambda5 = ComposableLambdaKt.rememberComposableLambda(1077724842, true, new Function2() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda81
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return EditorSheetsKt.TextInputSheet$lambda$130(num6, mode, state, mutableState, mutableState9, lessonElement3, lines, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54);
                final boolean z10 = z5;
                Function3 function8 = new Function3() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda82
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return EditorSheetsKt.TextInputSheet$lambda$151(mode, mutableState9, mutableState, state, lessonElement3, z10, mutableState3, num6, mutableState4, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                };
                creationMode = mode;
                workbenchState = state;
                composer2 = composerStartRestartGroup;
                SheetFrame(str6, (Function0) objRememberedValue4, composableLambdaRememberComposableLambda5, false, ComposableLambdaKt.rememberComposableLambda(-1529062696, true, function8, composerStartRestartGroup, 54), composer2, 24960, 8);
                if (TextInputSheet$lambda$117(mutableState2)) {
                    composer2.startReplaceGroup(-945291182);
                    ComposerKt.sourceInformation(composer2, "404@27004L19,404@27025L71,404@26990L107");
                    ComposerKt.sourceInformationMarkerStart(composer2, -945290822, "CC(remember):EditorSheets.kt#9igjgp");
                    zChanged3 = composer2.changed(mutableState2);
                    objRememberedValue5 = composer2.rememberedValue();
                    if (zChanged3) {
                        objRememberedValue5 = new Function0() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda83
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return EditorSheetsKt.TextInputSheet$lambda$153$lambda$152(mutableState2);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue5);
                    } else {
                        objRememberedValue5 = new Function0() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda83
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return EditorSheetsKt.TextInputSheet$lambda$153$lambda$152(mutableState2);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue5);
                    }
                    Function0 function9 = (Function0) objRememberedValue5;
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerStart(composer2, -945290098, "CC(remember):EditorSheets.kt#9igjgp");
                    boolean zChanged10 = composer2.changed(mutableState2) | composer2.changedInstance(workbenchState);
                    if (i5 == 32) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z4 = zChanged10 | z3;
                    objRememberedValue6 = composer2.rememberedValue();
                    if (z4) {
                        objRememberedValue6 = new Function0() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda84
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return EditorSheetsKt.TextInputSheet$lambda$155$lambda$154(workbenchState, creationMode, mutableState2);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue6);
                    } else {
                        objRememberedValue6 = new Function0() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda84
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return EditorSheetsKt.TextInputSheet$lambda$155$lambda$154(workbenchState, creationMode, mutableState2);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue6);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    DiscardDialog(function9, (Function0) objRememberedValue6, composer2, 0);
                } else {
                    composer2.startReplaceGroup(733966043);
                }
                composer2.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                num = intOrNull;
            }
            objRememberedValue3 = new Function0() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda79
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(editorDraft.getNote().getFormulaMode(), null, 2, null);
                }
            };
            composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final MutableState mutableState10 = (MutableState) RememberSaveableKt.rememberSaveable(objArr11, (Function0) objRememberedValue3, composerStartRestartGroup, 0);
            if (Intrinsics.areEqual(TextInputSheet$lambda$113(mutableState), text)) {
                z2 = true;
            } else {
                z2 = true;
            }
            if (mode == CreationMode.FONDANT) {
                str = "创建文字";
            } else {
                str = "输入内容";
            }
            String str7 = str;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -945434658, "CC(remember):EditorSheets.kt#9igjgp");
            zChanged2 = composerStartRestartGroup.changed(z2) | composerStartRestartGroup.changed(mutableState2) | composerStartRestartGroup.changedInstance(state);
            objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (zChanged2) {
                objRememberedValue4 = new Function0() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda80
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return EditorSheetsKt.TextInputSheet$lambda$124$lambda$123(z2, state, mutableState2);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            } else {
                objRememberedValue4 = new Function0() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda80
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return EditorSheetsKt.TextInputSheet$lambda$124$lambda$123(z2, state, mutableState2);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final Integer num7 = num;
            ComposableLambda composableLambdaRememberComposableLambda6 = ComposableLambdaKt.rememberComposableLambda(1077724842, true, new Function2() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda81
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return EditorSheetsKt.TextInputSheet$lambda$130(num7, mode, state, mutableState, mutableState10, lessonElement3, lines, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54);
            final boolean z11 = z5;
            Function3 function10 = new Function3() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda82
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return EditorSheetsKt.TextInputSheet$lambda$151(mode, mutableState10, mutableState, state, lessonElement3, z11, mutableState3, num7, mutableState4, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            };
            creationMode = mode;
            workbenchState = state;
            composer2 = composerStartRestartGroup;
            SheetFrame(str7, (Function0) objRememberedValue4, composableLambdaRememberComposableLambda6, false, ComposableLambdaKt.rememberComposableLambda(-1529062696, true, function10, composerStartRestartGroup, 54), composer2, 24960, 8);
            if (TextInputSheet$lambda$117(mutableState2)) {
                composer2.startReplaceGroup(-945291182);
                ComposerKt.sourceInformation(composer2, "404@27004L19,404@27025L71,404@26990L107");
                ComposerKt.sourceInformationMarkerStart(composer2, -945290822, "CC(remember):EditorSheets.kt#9igjgp");
                zChanged3 = composer2.changed(mutableState2);
                objRememberedValue5 = composer2.rememberedValue();
                if (zChanged3) {
                    objRememberedValue5 = new Function0() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda83
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return EditorSheetsKt.TextInputSheet$lambda$153$lambda$152(mutableState2);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue5);
                } else {
                    objRememberedValue5 = new Function0() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda83
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return EditorSheetsKt.TextInputSheet$lambda$153$lambda$152(mutableState2);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue5);
                }
                Function0 function11 = (Function0) objRememberedValue5;
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerStart(composer2, -945290098, "CC(remember):EditorSheets.kt#9igjgp");
                boolean zChanged11 = composer2.changed(mutableState2) | composer2.changedInstance(workbenchState);
                if (i5 == 32) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z4 = zChanged11 | z3;
                objRememberedValue6 = composer2.rememberedValue();
                if (z4) {
                    objRememberedValue6 = new Function0() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda84
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return EditorSheetsKt.TextInputSheet$lambda$155$lambda$154(workbenchState, creationMode, mutableState2);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue6);
                } else {
                    objRememberedValue6 = new Function0() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda84
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return EditorSheetsKt.TextInputSheet$lambda$155$lambda$154(workbenchState, creationMode, mutableState2);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue6);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                DiscardDialog(function11, (Function0) objRememberedValue6, composer2, 0);
            } else {
                composer2.startReplaceGroup(733966043);
            }
            composer2.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            creationMode = mode;
            workbenchState = state;
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda74
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return EditorSheetsKt.TextInputSheet$lambda$156(workbenchState, creationMode, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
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
            Modifier modifierTestTag = TestTagKt.testTag(Modifier.INSTANCE, "apply_text");
            ComposerKt.sourceInformationMarkerStart(composer, 606460859, "CC(remember):EditorSheets.kt#9igjgp");
            boolean zChanged = composer.changed(num) | composer.changedInstance(workbenchState) | composer.changed(creationMode.ordinal()) | composer.changed(mutableState) | composer.changed(mutableState2) | composer.changedInstance(lessonElement) | composer.changed(i);
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                Function0 function0 = new Function0() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda51
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return EditorSheetsKt.TextInputSheet$lambda$130$lambda$129$lambda$128(num, workbenchState, creationMode, lessonElement, i, mutableState, mutableState2);
                    }
                };
                composer.updateRememberedValue(function0);
                objRememberedValue = function0;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.PrimaryButton("确定", modifierTestTag, z, null, (Function0) objRememberedValue, composer, 54, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit TextInputSheet$lambda$130$lambda$129$lambda$128(Integer num, WorkbenchState workbenchState, final CreationMode creationMode, final LessonElement lessonElement, final int i, final MutableState mutableState, final MutableState mutableState2) {
        if (num != null) {
            final int iIntValue = num.intValue();
            workbenchState.updateDraft(creationMode, new Function1() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda52
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return EditorSheetsKt.TextInputSheet$lambda$130$lambda$129$lambda$128$lambda$127(lessonElement, iIntValue, i, mutableState, creationMode, mutableState2, (EditorDraft) obj);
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
        Intrinsics.checkNotNullParameter(current, "current");
        EditorDraft editorDraftWithEditedText = GridFormattingKt.withEditedText(current, TextInputSheet$lambda$113(mutableState));
        EditorDraft editorDraftCopy = editorDraftWithEditedText.copy((12287 & 1) != 0 ? editorDraftWithEditedText.mode : null, (12287 & 2) != 0 ? editorDraftWithEditedText.text : null, (12287 & 4) != 0 ? editorDraftWithEditedText.parameters : null, (12287 & 8) != 0 ? editorDraftWithEditedText.page : creationMode.isPageEditor() ? editorDraftWithEditedText.getPage() : 0, (12287 & 16) != 0 ? editorDraftWithEditedText.asset : creationMode == CreationMode.FONDANT ? "文字轮廓" : editorDraftWithEditedText.getAsset(), (12287 & 32) != 0 ? editorDraftWithEditedText.fontChoices : null, (12287 & 64) != 0 ? editorDraftWithEditedText.saved : false, (12287 & 128) != 0 ? editorDraftWithEditedText.desktopExtensions : null, (12287 & 256) != 0 ? editorDraftWithEditedText.writingEffects : null, (12287 & 512) != 0 ? editorDraftWithEditedText.baselineOverrides : null, (12287 & 1024) != 0 ? editorDraftWithEditedText.fondant : null, (12287 & 2048) != 0 ? editorDraftWithEditedText.grid : null, (12287 & 4096) != 0 ? editorDraftWithEditedText.note : NoteFormatting.copy$default(editorDraftWithEditedText.getNote(), null, null, TextInputSheet$lambda$121(mutableState2), 0.0f, 0.0f, 0.0f, null, 123, null), (12287 & 8192) != 0 ? editorDraftWithEditedText.lesson : null);
        if (lessonElement == null || i == i2) {
            return editorDraftCopy;
        }
        EditorDraft editorDraftCommitLessonEdit = LessonDocumentKt.commitLessonEdit(editorDraftCopy, current);
        return LessonDocumentKt.lessonTarget$default(editorDraftCommitLessonEdit, editorDraftCommitLessonEdit.getLesson().replaceElement(lessonElement.getId(), new Function1() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda48
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return EditorSheetsKt.m131xfc3451b1(i, (LessonElement) obj);
            }
        }), 0, null, 6, null);
    }

    /* JADX INFO: renamed from: TextInputSheet$lambda$130$lambda$129$lambda$128$lambda$127$lambda$126 */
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
            Modifier modifierNoteDemoTarget = NoteDemoControlsKt.noteDemoTarget(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "输入与导入", composer2, 54);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(14.0f));
            ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer2, 6);
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer2, modifierNoteDemoTarget);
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
            ComposerKt.sourceInformationMarkerStart(composer2, 1190806280, "C388@26072L22,386@25874L60,391@26311L644,386@25850L1106:EditorSheets.kt#o00eoc");
            if (creationMode != CreationMode.FONDANT) {
                composer2.startReplaceGroup(1190750541);
                ComposerKt.sourceInformation(composer2, "367@24143L26,363@23974L161,367@24170L58,363@23921L307");
                boolean z2 = TextInputSheet$lambda$113(mutableState2).length() > 0;
                ComposerKt.sourceInformationMarkerStart(composer2, 1423891452, "CC(remember):EditorSheets.kt#9igjgp");
                boolean zChanged = composer2.changed(mutableState);
                Object objRememberedValue = composer2.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function1() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda64
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return EditorSheetsKt.TextInputSheet$lambda$151$lambda$150$lambda$132$lambda$131(mutableState, (NoteFormulaMode) obj2);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue);
                }
                Function1 function1 = (Function1) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerStart(composer2, 1423886179, "CC(remember):EditorSheets.kt#9igjgp");
                CreationMode creationMode2 = creationMode;
                boolean zChanged2 = composer2.changed(mutableState2) | composer2.changedInstance(workbenchState) | composer2.changed(creationMode2.ordinal());
                Object objRememberedValue2 = composer2.rememberedValue();
                if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function0() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda65
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return EditorSheetsKt.TextInputSheet$lambda$151$lambda$150$lambda$134$lambda$133(workbenchState, creationMode, mutableState2);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue2);
                }
                Function0 function0 = (Function0) objRememberedValue2;
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerStart(composer2, 1423892348, "CC(remember):EditorSheets.kt#9igjgp");
                boolean zChanged3 = composer2.changed(mutableState2) | composer2.changedInstance(workbenchState) | composer2.changed(creationMode2.ordinal());
                Object objRememberedValue3 = composer2.rememberedValue();
                if (zChanged3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new Function1() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda67
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return EditorSheetsKt.TextInputSheet$lambda$151$lambda$150$lambda$136$lambda$135(workbenchState, creationMode, mutableState2, (String) obj2);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue3);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                str = "CC(remember):EditorSheets.kt#9igjgp";
                str2 = "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh";
                obj = null;
                i2 = 1167010400;
                TextImportActionsKt.TextImportActions(function1, z2, function0, (Function1) objRememberedValue3, composer2, 0, 0);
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
                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, obj);
                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_5 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(12.0f));
                ComposerKt.sourceInformationMarkerStart(composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_5, centerVertically, composer2, 54);
                String str4 = str2;
                ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, str4);
                int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer2, modifierFillMaxWidth$default);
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
                Composer composerM4636constructorimpl2 = Updater.m4636constructorimpl(composer2);
                Updater.m4644setimpl(composerM4636constructorimpl2, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4644setimpl(composerM4636constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4640initimpl(composerM4636constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4642reconcileimpl(composerM4636constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4644setimpl(composerM4636constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer2, 2114458345, "C370@24502L22,371@24607L19,370@24426L495,377@25133L22,376@24967L73,376@24938L622:EditorSheets.kt#o00eoc");
                Modifier modifierNoteDemoTarget2 = NoteDemoControlsKt.noteDemoTarget(TestTagKt.testTag(SizeKt.m1481heightInVpY3zN4$default(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), C1364Dp.m8149constructorimpl(48.0f), 0.0f, 2, null), "fixed_lines_toggle"), "固定行数", composer2, 48);
                boolean zTextInputSheet$lambda$104 = TextInputSheet$lambda$104(mutableState3);
                Role roleM7361boximpl = Role.m7361boximpl(Role.INSTANCE.m7370getCheckboxo7Vup1c());
                String str5 = str;
                ComposerKt.sourceInformationMarkerStart(composer2, 483855007, str5);
                boolean zChanged4 = composer2.changed(mutableState3);
                Object objRememberedValue4 = composer2.rememberedValue();
                if (zChanged4 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = new Function1() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda68
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return EditorSheetsKt.m132x93705515(mutableState3, ((Boolean) obj2).booleanValue());
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue4);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                Modifier modifierM1729toggleableoSLSa3U$default = ToggleableKt.m1729toggleableoSLSa3U$default(modifierNoteDemoTarget2, zTextInputSheet$lambda$104, false, roleM7361boximpl, null, (Function1) objRememberedValue4, 10, null);
                Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
                Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_6 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(8.0f));
                ComposerKt.sourceInformationMarkerStart(composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_6, centerVertically2, composer2, 54);
                ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, str4);
                int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                CompositionLocalMap currentCompositionLocalMap3 = composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer2, modifierM1729toggleableoSLSa3U$default);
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
                Composer composerM4636constructorimpl3 = Updater.m4636constructorimpl(composer2);
                Updater.m4644setimpl(composerM4636constructorimpl3, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4644setimpl(composerM4636constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4640initimpl(composerM4636constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4642reconcileimpl(composerM4636constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4644setimpl(composerM4636constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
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
                String strTextInputSheet$lambda$108 = TextInputSheet$lambda$108(mutableState4);
                Modifier modifierNoteDemoTarget3 = NoteDemoControlsKt.noteDemoTarget(TestTagKt.testTag(RowScope.weight$default(rowScopeInstance, SizeKt.m1500widthInVpY3zN4$default(Modifier.INSTANCE, 0.0f, C1364Dp.m8149constructorimpl(120.0f), 1, null), 1.0f, false, 2, null), "fixed_lines_count"), "教案行数", composer, 48);
                boolean zTextInputSheet$lambda$105 = TextInputSheet$lambda$104(mutableState3);
                boolean z3 = num == null;
                Function2<Composer, Integer, Unit> lambda$1496819882$app = num == null ? ComposableSingletons$EditorSheetsKt.INSTANCE.getLambda$1496819882$app() : null;
                KeyboardOptions keyboardOptions = new KeyboardOptions(0, (Boolean) null, KeyboardType.INSTANCE.m7835getNumberPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null);
                RoundedCornerShape roundedCornerShapeM1755RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m1755RoundedCornerShape0680j_4(C1364Dp.m8149constructorimpl(12.0f));
                ComposerKt.sourceInformationMarkerStart(composer, 483866581, str5);
                boolean zChanged5 = composer.changed(mutableState4);
                Object objRememberedValue5 = composer.rememberedValue();
                if (zChanged5 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue5 = new Function1() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda69
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return EditorSheetsKt.m133x53c97b75(mutableState4, (String) obj2);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue5);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                str3 = str5;
                OutlinedTextFieldKt.OutlinedTextField(strTextInputSheet$lambda$108, (Function1<? super String, Unit>) objRememberedValue5, modifierNoteDemoTarget3, zTextInputSheet$lambda$105, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$EditorSheetsKt.INSTANCE.m8588getLambda$460570542$app(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) lambda$1496819882$app, z3, (VisualTransformation) null, keyboardOptions, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) roundedCornerShapeM1755RoundedCornerShape0680j_4, (TextFieldColors) null, composer, 1572864, 12779520, 0, 6115248);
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
                Modifier modifierTestTag = TestTagKt.testTag(Modifier.INSTANCE, "retry_input_save");
                ComposerKt.sourceInformationMarkerStart(composer2, 1423939036, str3);
                boolean zChangedInstance = composer2.changedInstance(workbenchState);
                Object objRememberedValue6 = composer2.rememberedValue();
                if (zChangedInstance || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue6 = new Function0() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda70
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return EditorSheetsKt.TextInputSheet$lambda$151$lambda$150$lambda$145$lambda$144(workbenchState);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue6);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ButtonKt.TextButton((Function0) objRememberedValue6, modifierTestTag, z4, null, null, null, null, null, null, ComposableSingletons$EditorSheetsKt.INSTANCE.getLambda$1485151314$app(), composer, 805306416, 504);
                composer2 = composer;
            } else {
                composer2.startReplaceGroup(i3);
            }
            composer2.endReplaceGroup();
            final int i4 = creationMode != CreationMode.FONDANT ? AccessibilityNodeInfoCompat.EXTRA_DATA_TEXT_CHARACTER_LOCATION_ARG_MAX_LENGTH : Videoio.CAP_IMAGES;
            String strTextInputSheet$lambda$113 = TextInputSheet$lambda$113(mutableState2);
            Modifier modifierNoteDemoTarget4 = NoteDemoControlsKt.noteDemoTarget(TestTagKt.testTag(SizeKt.m1481heightInVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, r2, null), z ? C1364Dp.m8149constructorimpl(0.0f) : C1364Dp.m8149constructorimpl(220.0f), 0.0f, 2, null), "editor_text"), "教案正文", composer2, 48);
            int i5 = z ? 2 : 7;
            RoundedCornerShape roundedCornerShapeM1755RoundedCornerShape0680j_5 = RoundedCornerShapeKt.m1755RoundedCornerShape0680j_4(C1364Dp.m8149constructorimpl(14.0f));
            ComposerKt.sourceInformationMarkerStart(composer2, 1423946878, str3);
            boolean zChanged6 = composer2.changed(mutableState2) | composer2.changed(i4) | composer2.changedInstance(workbenchState) | composer2.changed(creationMode.ordinal());
            Object objRememberedValue7 = composer2.rememberedValue();
            if (zChanged6 || objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue7 = new Function1() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda71
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return EditorSheetsKt.TextInputSheet$lambda$151$lambda$150$lambda$147$lambda$146(i4, workbenchState, creationMode, mutableState2, (String) obj2);
                    }
                };
                composer2.updateRememberedValue(objRememberedValue7);
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            OutlinedTextFieldKt.OutlinedTextField(strTextInputSheet$lambda$113, (Function1<? super String, Unit>) objRememberedValue7, modifierNoteDemoTarget4, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$EditorSheetsKt.INSTANCE.getLambda$812264008$app(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(-958412069, r2, new Function2() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda72
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return EditorSheetsKt.TextInputSheet$lambda$151$lambda$150$lambda$149(i4, workbenchState, mutableState2, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer2, 54), false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, false, 12, i5, (MutableInteractionSource) null, (Shape) roundedCornerShapeM1755RoundedCornerShape0680j_5, (TextFieldColors) null, composer, 1572864, 100663680, 0, 5500856);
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

    /* JADX INFO: renamed from: TextInputSheet$lambda$151$lambda$150$lambda$143$lambda$138$lambda$137 */
    static final Unit m132x93705515(MutableState mutableState, boolean z) {
        TextInputSheet$lambda$105(mutableState, z);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: TextInputSheet$lambda$151$lambda$150$lambda$143$lambda$142$lambda$141 */
    static final Unit m133x53c97b75(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.length() <= 3) {
            String str = it;
            for (int i = 0; i < str.length(); i++) {
                char cCharAt = str.charAt(i);
                if ('0' <= cCharAt && cCharAt < ':') {
                }
            }
            mutableState.setValue(it);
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
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(8.0f));
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_4, centerVertically, composer, 54);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierFillMaxWidth$default);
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
            Updater.m4644setimpl(composerM4636constructorimpl, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(composerM4636constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(composerM4636constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(composerM4636constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(composerM4636constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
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

    private static final void DiscardDialog(final Function0<Unit> function0, final Function0<Unit> function1, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-306078441);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(DiscardDialog)N(onCancel,onDiscard)410@27286L57,410@27361L41,409@27190L213:EditorSheets.kt#o00eoc");
        if ((i & 6) == 0) {
            i2 = i | (composerStartRestartGroup.changedInstance(function0) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function1) ? 32 : 16;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-306078441, i2, -1, "com.example.xie.workbench.DiscardDialog (EditorSheets.kt:408)");
            }
            composer2 = composerStartRestartGroup;
            AndroidAlertDialog_androidKt.m2334AlertDialogOix01E0(function0, ComposableLambdaKt.rememberComposableLambda(1728476623, true, new Function2() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda22
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return EditorSheetsKt.DiscardDialog$lambda$157(function1, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), null, ComposableLambdaKt.rememberComposableLambda(-2095134323, true, new Function2() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda33
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return EditorSheetsKt.DiscardDialog$lambda$158(function0, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), null, ComposableSingletons$EditorSheetsKt.INSTANCE.m8586getLambda$1623777973$app(), null, null, 0L, 0L, 0L, 0L, 0.0f, null, composer2, (i2 & 14) | 199728, 0, 16340);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda44
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return EditorSheetsKt.DiscardDialog$lambda$159(function0, function1, i, (Composer) obj, ((Integer) obj2).intValue());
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
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Function2<? super Composer, ? super Integer, Unit> function2;
        MotionController motion;
        final MotionController.WritingStep writingStep;
        Composer composerStartRestartGroup = composer.startRestartGroup(1279022925);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(WritingSetupSheet)N(state)416@27551L18,416@27578L114,418@27694L149,416@27534L309:EditorSheets.kt#o00eoc");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(workbenchState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1279022925, i2, -1, "com.example.xie.workbench.WritingSetupSheet (EditorSheets.kt:414)");
            }
            MachineConnectionState machine = workbenchState.getMachine();
            if (machine == null || (motion = machine.getMotion()) == null || (writingStep = motion.getWritingStep()) == null) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup == null) {
                    return;
                } else {
                    function2 = new Function2() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda66
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return EditorSheetsKt.WritingSetupSheet$lambda$160(workbenchState, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    };
                }
            } else {
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 780388895, "CC(remember):EditorSheets.kt#9igjgp");
                boolean zChangedInstance = composerStartRestartGroup.changedInstance(workbenchState);
                Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda77
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return EditorSheetsKt.WritingSetupSheet$lambda$162$lambda$161(workbenchState);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                SheetFrame("书写", (Function0) objRememberedValue, ComposableLambdaKt.rememberComposableLambda(165914768, true, new Function2() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda88
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return EditorSheetsKt.WritingSetupSheet$lambda$165(writingStep, workbenchState, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), false, ComposableLambdaKt.rememberComposableLambda(-994574786, true, new Function3() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda89
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return EditorSheetsKt.WritingSetupSheet$lambda$166(workbenchState, writingStep, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, 24966, 8);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            scopeUpdateScopeEndRestartGroup.updateScope(function2);
        }
        composerStartRestartGroup.skipToGroupEnd();
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            function2 = new Function2() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return EditorSheetsKt.WritingSetupSheet$lambda$167(workbenchState, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            };
            scopeUpdateScopeEndRestartGroup.updateScope(function2);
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
            Modifier modifierTestTag = TestTagKt.testTag(Modifier.INSTANCE, "writing_setup_action");
            ComposerKt.sourceInformationMarkerStart(composer, 530304746, "CC(remember):EditorSheets.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(workbenchState);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda50
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return EditorSheetsKt.WritingSetupSheet$lambda$165$lambda$164$lambda$163(workbenchState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.PrimaryButton(actionLabel, modifierTestTag, false, null, (Function0) objRememberedValue, composer, 48, 12);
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
        Composer composerStartRestartGroup = composer.startRestartGroup(-1235707263);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(ConfirmationSheet)N(state)427@28018L22,427@28051L241,429@28294L776,427@27997L1073:EditorSheets.kt#o00eoc");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(workbenchState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1235707263, i2, -1, "com.example.xie.workbench.ConfirmationSheet (EditorSheets.kt:424)");
            }
            final CreationMode creationModeCurrentMode = workbenchState.currentMode();
            final EditorDraft editorDraft = (EditorDraft) MapsKt.getValue(workbenchState.getDrafts(), creationModeCurrentMode);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2103700553, "CC(remember):EditorSheets.kt#9igjgp");
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(workbenchState);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return EditorSheetsKt.ConfirmationSheet$lambda$169$lambda$168(workbenchState);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            SheetFrame("确认演示任务", (Function0) objRememberedValue, ComposableLambdaKt.rememberComposableLambda(1946151876, true, new Function2() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return EditorSheetsKt.ConfirmationSheet$lambda$172(workbenchState, editorDraft, creationModeCurrentMode, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), false, ComposableLambdaKt.rememberComposableLambda(785662322, true, new Function3() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return EditorSheetsKt.ConfirmationSheet$lambda$178(workbenchState, creationModeCurrentMode, editorDraft, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 24966, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return EditorSheetsKt.ConfirmationSheet$lambda$179(workbenchState, i, (Composer) obj, ((Integer) obj2).intValue());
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
            Modifier modifierTestTag = TestTagKt.testTag(Modifier.INSTANCE, "start_demo");
            ComposerKt.sourceInformationMarkerStart(composer, 1941185821, "CC(remember):EditorSheets.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(workbenchState) | composer.changed(creationMode.ordinal());
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda26
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return EditorSheetsKt.ConfirmationSheet$lambda$172$lambda$171$lambda$170(workbenchState, creationMode);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.PrimaryButton("开始演示", modifierTestTag, z, null, (Function0) objRememberedValue, composer, 54, 8);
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
                    return EditorSheetsKt.ConfirmationSheet$lambda$178$lambda$173(creationMode, editorDraft, workbenchState, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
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
                boolean zChangedInstance = composer2.changedInstance(workbenchState);
                Object objRememberedValue = composer2.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda35
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return EditorSheetsKt.ConfirmationSheet$lambda$178$lambda$175$lambda$174(workbenchState);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComponentsKt.SecondaryButton(str, null, false, false, (Function0) objRememberedValue, composer, 0, 14);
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
                boolean zChangedInstance2 = composer2.changedInstance(workbenchState);
                Object objRememberedValue2 = composer2.rememberedValue();
                if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function0() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda36
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return EditorSheetsKt.ConfirmationSheet$lambda$178$lambda$177$lambda$176(workbenchState);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComponentsKt.SecondaryButton("查看当前任务", null, false, false, (Function0) objRememberedValue2, composer, 6, 14);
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
        Composer composerStartRestartGroup = composer.startRestartGroup(-1319543013);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(TrialConfirmationSheet)N(state)451@29408L18,451@29434L207,453@29643L1000,451@29390L1253:EditorSheets.kt#o00eoc");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(workbenchState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1319543013, i2, -1, "com.example.xie.workbench.TrialConfirmationSheet (EditorSheets.kt:445)");
            }
            final CreationMode creationModeCurrentMode = workbenchState.currentMode();
            final EditorDraft editorDraft = (EditorDraft) MapsKt.getValue(workbenchState.getDrafts(), creationModeCurrentMode);
            WorkbenchState.WritingResult writingResultTrialWritingResult = creationModeCurrentMode == CreationMode.FONDANT ? null : workbenchState.trialWritingResult(editorDraft);
            final PathDocument document = writingResultTrialWritingResult != null ? writingResultTrialWritingResult.getDocument() : null;
            final String strTrialPathMessage = workbenchState.trialPathMessage(creationModeCurrentMode);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1065472467, "CC(remember):EditorSheets.kt#9igjgp");
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(workbenchState);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda27
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return EditorSheetsKt.TrialConfirmationSheet$lambda$181$lambda$180(workbenchState);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            workbenchState2 = workbenchState;
            SheetFrame("试写确认", (Function0) objRememberedValue, ComposableLambdaKt.rememberComposableLambda(250699704, true, new Function2() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda28
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return EditorSheetsKt.TrialConfirmationSheet$lambda$184(workbenchState, creationModeCurrentMode, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), false, ComposableLambdaKt.rememberComposableLambda(762668746, true, new Function3() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda29
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return EditorSheetsKt.TrialConfirmationSheet$lambda$190(document, strTrialPathMessage, editorDraft, workbenchState2, creationModeCurrentMode, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 24966, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            workbenchState2 = workbenchState;
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda30
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return EditorSheetsKt.TrialConfirmationSheet$lambda$191(workbenchState2, i, (Composer) obj, ((Integer) obj2).intValue());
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
            Modifier modifierTestTag = TestTagKt.testTag(Modifier.INSTANCE, "start_trial_write");
            MachineConnectionState machine = workbenchState.getMachine();
            boolean z = (machine == null || (motion = machine.getMotion()) == null || !motion.getCanStartTrialWrite() || !workbenchState.canConfirmTrial(creationMode) || workbenchState.getLaserMode()) ? false : true;
            ComposerKt.sourceInformationMarkerStart(composer, 404252501, "CC(remember):EditorSheets.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(workbenchState);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda24
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return EditorSheetsKt.TrialConfirmationSheet$lambda$184$lambda$183$lambda$182(workbenchState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.PrimaryButton("确认试写", modifierTestTag, z, null, (Function0) objRememberedValue, composer, 54, 8);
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
                PathPreviewKt.RealPathPreview(TrialWritePolicy.INSTANCE.draft(editorDraft), pathDocument, null, TestTagKt.testTag(SizeKt.m1479height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), C1364Dp.m8149constructorimpl(220.0f)), "trial_path_preview"), false, false, false, null, 0.0f, composer, 3456, 496);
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
                boolean zChangedInstance = composer2.changedInstance(workbenchState) | composer2.changed(creationMode.ordinal());
                Object objRememberedValue = composer2.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda42
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return EditorSheetsKt.TrialConfirmationSheet$lambda$190$lambda$187$lambda$186(workbenchState, creationMode);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                i3 = i2;
                ComponentsKt.SecondaryButton("使用内置字体", null, false, false, (Function0) objRememberedValue, composer, 6, 14);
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
                boolean zChangedInstance2 = composer2.changedInstance(workbenchState);
                Object objRememberedValue2 = composer2.rememberedValue();
                if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function0() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda43
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return EditorSheetsKt.TrialConfirmationSheet$lambda$190$lambda$189$lambda$188(workbenchState);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComponentsKt.SecondaryButton("连接设备", null, false, false, (Function0) objRememberedValue2, composer2, 6, 14);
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
        Composer composerStartRestartGroup = composer.startRestartGroup(1304453935);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(CharacterSelectionSheet)N(state)474@30754L60,474@30737L77,475@30840L22,475@30873L153,475@31028L197,475@30819L406:EditorSheets.kt#o00eoc");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(workbenchState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1304453935, i2, -1, "com.example.xie.workbench.CharacterSelectionSheet (EditorSheets.kt:473)");
            }
            Object[] objArr = new Object[0];
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -550215413, "CC(remember):EditorSheets.kt#9igjgp");
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(workbenchState);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda37
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(workbenchState.characterEffects().getWidthCharacters(), null, 2, null);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final MutableState mutableState = (MutableState) RememberSaveableKt.rememberSaveable(objArr, (Function0) objRememberedValue, composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -550212699, "CC(remember):EditorSheets.kt#9igjgp");
            boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(workbenchState);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda38
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return EditorSheetsKt.CharacterSelectionSheet$lambda$197$lambda$196(workbenchState);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            SheetFrame("选择普通字符", (Function0) objRememberedValue2, ComposableLambdaKt.rememberComposableLambda(-1557629390, true, new Function2() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda39
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return EditorSheetsKt.CharacterSelectionSheet$lambda$201(workbenchState, mutableState, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), false, ComposableLambdaKt.rememberComposableLambda(1428509024, true, new Function3() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda40
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return EditorSheetsKt.CharacterSelectionSheet$lambda$204(mutableState, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 24966, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda41
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return EditorSheetsKt.CharacterSelectionSheet$lambda$205(workbenchState, i, (Composer) obj, ((Integer) obj2).intValue());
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
            Modifier modifierTestTag = TestTagKt.testTag(Modifier.INSTANCE, "save_width_characters");
            ComposerKt.sourceInformationMarkerStart(composer, 2061744711, "CC(remember):EditorSheets.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(workbenchState) | composer.changed(mutableState);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda47
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return EditorSheetsKt.CharacterSelectionSheet$lambda$201$lambda$200$lambda$199(workbenchState, mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.PrimaryButton("确认字符", modifierTestTag, false, null, (Function0) objRememberedValue, composer, 54, 12);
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
                return EditorSheetsKt.m129x9bdc8c1a(mutableState, (WritingEffects) obj);
            }
        });
        workbenchState.setSheet(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: CharacterSelectionSheet$lambda$201$lambda$200$lambda$199$lambda$198 */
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
            String strCharacterSelectionSheet$lambda$194 = CharacterSelectionSheet$lambda$194(mutableState);
            ComposerKt.sourceInformationMarkerStart(composer, -1592361558, "CC(remember):EditorSheets.kt#9igjgp");
            boolean zChanged = composer.changed(mutableState);
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.example.xie.workbench.EditorSheetsKt$$ExternalSyntheticLambda55
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return EditorSheetsKt.CharacterSelectionSheet$lambda$204$lambda$203$lambda$202(mutableState, (String) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            OutlinedTextFieldKt.OutlinedTextField(strCharacterSelectionSheet$lambda$194, (Function1<? super String, Unit>) objRememberedValue, NoteDemoControlsKt.noteDemoTarget(TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "width_characters"), "需要调整的字符", composer, 54), false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$EditorSheetsKt.INSTANCE.getLambda$180628102$app(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$EditorSheetsKt.INSTANCE.getLambda$1444651033$app(), false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, false, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, composer, 1572864, KyberEngine.KyberPolyBytes, 0, 8384440);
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
