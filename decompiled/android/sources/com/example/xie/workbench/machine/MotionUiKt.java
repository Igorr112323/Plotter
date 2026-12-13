package com.example.xie.workbench.machine;

import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material3.AndroidAlertDialog_androidKt;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.OutlinedTextFieldKt;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.TextFieldColors;
import androidx.compose.p000ui.Alignment;
import androidx.compose.p000ui.ComposedModifierKt;
import androidx.compose.p000ui.Modifier;
import androidx.compose.p000ui.graphics.Shape;
import androidx.compose.p000ui.layout.MeasurePolicy;
import androidx.compose.p000ui.node.ComposeUiNode;
import androidx.compose.p000ui.platform.TestTagKt;
import androidx.compose.p000ui.text.TextStyle;
import androidx.compose.p000ui.text.input.KeyboardType;
import androidx.compose.p000ui.text.input.PlatformImeOptions;
import androidx.compose.p000ui.text.input.VisualTransformation;
import androidx.compose.p000ui.text.intl.LocaleList;
import androidx.compose.p000ui.unit.C0747Dp;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.core.app.NotificationCompat;
import androidx.profileinstaller.ProfileVerifier;
import com.example.xie.p003ui.theme.CloudColors;
import com.example.xie.workbench.ComponentsKt;
import com.example.xie.workbench.EditorSheetsKt;
import com.example.xie.workbench.WorkbenchState;
import com.example.xie.workbench.localization.LocalizedUiKt;
import com.example.xie.workbench.machine.MotionController;
import com.example.xie.workbench.writing.NotePenColor;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KFunction;
import kotlin.text.StringsKt;
import org.bouncycastle.i18n.ErrorBundle;
import org.bouncycastle.pqc.crypto.crystals.kyber.KyberEngine;
import org.opencv.videoio.Videoio;

/* compiled from: MotionUi.kt */
@Metadata(m443d1 = {"\u0000B\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0007\u001a\u0015\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0007¢\u0006\u0002\u0010\u0004\u001aT\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\u000b2\u0011\u0010\r\u001a\r\u0012\u0004\u0012\u00020\u00010\u000b¢\u0006\u0002\b\u000eH\u0001¢\u0006\u0002\u0010\u000f\u001a'\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0002\u001a\u00020\u0003H\u0003¢\u0006\u0002\u0010\u0015\u001a\u0015\u0010\u0016\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u0012H\u0007¢\u0006\u0002\u0010\u0017\u001a\u0015\u0010\u0018\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u0012H\u0007¢\u0006\u0002\u0010\u0017¨\u0006\u0019²\u0006\n\u0010\u001a\u001a\u00020\u0007X\u008a\u008e\u0002²\u0006\u0016\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001d0\u001cX\u008a\u008e\u0002²\u0006\n\u0010\u001e\u001a\u00020\u001dX\u008a\u008e\u0002²\u0006\n\u0010\u001f\u001a\u00020\u0007X\u008a\u008e\u0002²\u0006\n\u0010 \u001a\u00020\u0007X\u008a\u008e\u0002²\u0006\n\u0010!\u001a\u00020\u0007X\u008a\u008e\u0002²\u0006\n\u0010\"\u001a\u00020\u0007X\u008a\u008e\u0002²\u0006\f\u0010#\u001a\u0004\u0018\u00010\u001dX\u008a\u008e\u0002²\u0006\n\u0010$\u001a\u00020\u0007X\u008a\u008e\u0002"}, m444d2 = {"MotionPanels", "", "state", "Lcom/example/xie/workbench/WorkbenchState;", "(Lcom/example/xie/workbench/WorkbenchState;Landroidx/compose/runtime/Composer;I)V", "MotionConfirmationSheet", "laser", "", "writing", "trial", "onDismiss", "Lkotlin/Function0;", "onStart", ErrorBundle.DETAIL_ENTRY, "Landroidx/compose/runtime/Composable;", "(ZZZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "MachineSafetySheet", "motion", "Lcom/example/xie/workbench/machine/MotionController;", NotificationCompat.CATEGORY_STATUS, "Lcom/example/xie/workbench/machine/GrblStatus;", "(Lcom/example/xie/workbench/machine/MotionController;Lcom/example/xie/workbench/machine/GrblStatus;Lcom/example/xie/workbench/WorkbenchState;Landroidx/compose/runtime/Composer;I)V", "MotionStatusCard", "(Lcom/example/xie/workbench/machine/MotionController;Landroidx/compose/runtime/Composer;I)V", "MotionHistory", "app", "clear", "values", "", "", "origin", "reverseX", "reverseY", "swap", "confirmed", "error", "expanded"}, m445k = 2, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class MotionUiKt {

    /* compiled from: MotionUi.kt */
    @Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MotionController.Phase.values().length];
            try {
                iArr[MotionController.Phase.IDLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MotionController.Phase.PREPARING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[MotionController.Phase.READY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[MotionController.Phase.AUTHORIZING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[MotionController.Phase.SENDING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[MotionController.Phase.PAUSING.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[MotionController.Phase.PAUSED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[MotionController.Phase.RESUMING.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[MotionController.Phase.STOPPING.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[MotionController.Phase.COMPLETED.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[MotionController.Phase.INTERRUPTED.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[MotionController.Phase.DENIED.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    static final Unit MachineSafetySheet$lambda$82(MotionController motionController, GrblStatus grblStatus, WorkbenchState workbenchState, int i, Composer composer, int i2) {
        MachineSafetySheet(motionController, grblStatus, workbenchState, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit MotionConfirmationSheet$lambda$27(boolean z, boolean z2, boolean z3, Function0 function0, Function0 function02, Function2 function2, int i, Composer composer, int i2) {
        MotionConfirmationSheet(z, z2, z3, function0, function02, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit MotionHistory$lambda$96(MotionController motionController, int i, Composer composer, int i2) {
        MotionHistory(motionController, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit MotionPanels$lambda$0(WorkbenchState workbenchState, int i, Composer composer, int i2) {
        MotionPanels(workbenchState, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit MotionPanels$lambda$18(WorkbenchState workbenchState, int i, Composer composer, int i2) {
        MotionPanels(workbenchState, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit MotionStatusCard$lambda$83(MotionController motionController, int i, Composer composer, int i2) {
        MotionStatusCard(motionController, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit MotionStatusCard$lambda$87(MotionController motionController, int i, Composer composer, int i2) {
        MotionStatusCard(motionController, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void MotionPanels(final WorkbenchState state, Composer composer, final int i) {
        int i2;
        final int i3;
        Function2<? super Composer, ? super Integer, Unit> function2;
        ScopeUpdateScope scopeUpdateScope;
        final MotionController motion;
        int i4;
        String str;
        Intrinsics.checkNotNullParameter(state, "state");
        Composer startRestartGroup = composer.startRestartGroup(-546567704);
        ComposerKt.sourceInformation(startRestartGroup, "C(MotionPanels)N(state):MotionUi.kt#ip8mr");
        if ((i & 6) == 0) {
            i2 = i | (startRestartGroup.changedInstance(state) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-546567704, i2, -1, "com.example.xie.workbench.machine.MotionPanels (MotionUi.kt:17)");
            }
            MachineConnectionState machine = state.getMachine();
            if (machine == null || (motion = machine.getMotion()) == null) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                scopeUpdateScope = startRestartGroup.endRestartGroup();
                if (scopeUpdateScope != null) {
                    function2 = new Function2() { // from class: com.example.xie.workbench.machine.MotionUiKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return MotionUiKt.MotionPanels$lambda$0(WorkbenchState.this, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    };
                    scopeUpdateScope.updateScope(function2);
                }
                return;
            }
            final NotePenColor penChange = motion.getPenChange();
            if (penChange == null) {
                startRestartGroup.startReplaceGroup(-577321829);
                startRestartGroup.endReplaceGroup();
                i4 = i2;
                str = "CC(remember):MotionUi.kt#9igjgp";
            } else {
                startRestartGroup.startReplaceGroup(-577321828);
                ComposerKt.sourceInformation(startRestartGroup, "*19@744L2,20@830L82,21@936L84,19@774L32,19@715L306");
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -55591017, "CC(remember):MotionUi.kt#9igjgp");
                Object rememberedValue = startRestartGroup.rememberedValue();
                if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function0() { // from class: com.example.xie.workbench.machine.MotionUiKt$$ExternalSyntheticLambda11
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit unit;
                            unit = Unit.INSTANCE;
                            return unit;
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                i4 = i2;
                str = "CC(remember):MotionUi.kt#9igjgp";
                AndroidAlertDialog_androidKt.m2334AlertDialogOix01E0((Function0) rememberedValue, ComposableLambdaKt.rememberComposableLambda(-1526547843, true, new Function2() { // from class: com.example.xie.workbench.machine.MotionUiKt$$ExternalSyntheticLambda22
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return MotionUiKt.MotionPanels$lambda$10$lambda$5(MotionController.this, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, startRestartGroup, 54), null, ComposableLambdaKt.rememberComposableLambda(-1436487553, true, new Function2() { // from class: com.example.xie.workbench.machine.MotionUiKt$$ExternalSyntheticLambda33
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return MotionUiKt.MotionPanels$lambda$10$lambda$8(MotionController.this, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, startRestartGroup, 54), null, ComposableSingletons$MotionUiKt.INSTANCE.m8674getLambda$1346427263$app(), ComposableLambdaKt.rememberComposableLambda(846086530, true, new Function2() { // from class: com.example.xie.workbench.machine.MotionUiKt$$ExternalSyntheticLambda34
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return MotionUiKt.MotionPanels$lambda$10$lambda$9(NotePenColor.this, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, startRestartGroup, 54), null, 0L, 0L, 0L, 0L, 0.0f, null, startRestartGroup, 1772598, 0, 16276);
                startRestartGroup = startRestartGroup;
                startRestartGroup.endReplaceGroup();
            }
            if (motion.getConfiguring()) {
                startRestartGroup.startReplaceGroup(-1265538466);
                ComposerKt.sourceInformation(startRestartGroup, "22@1050L54");
                MachineConnectionState machine2 = state.getMachine();
                MachineSafetySheet(motion, machine2 != null ? machine2.getStatus() : null, state, startRestartGroup, (i4 << 6) & 896);
            } else {
                startRestartGroup.startReplaceGroup(-578031046);
            }
            startRestartGroup.endReplaceGroup();
            if (!motion.getConfirmation() || motion.getManualMode()) {
                startRestartGroup.startReplaceGroup(-578031046);
            } else {
                startRestartGroup.startReplaceGroup(-576845978);
                ComposerKt.sourceInformation(startRestartGroup, "25@1297L15,25@1324L20,25@1346L1101,24@1163L1284");
                boolean isLaserConfirmation = motion.isLaserConfirmation();
                boolean isWritingConfirmation = motion.isWritingConfirmation();
                boolean isTrialConfirmation = motion.isTrialConfirmation();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1265530601, str);
                boolean changedInstance = startRestartGroup.changedInstance(motion);
                MotionUiKt$MotionPanels$2$1 rememberedValue2 = startRestartGroup.rememberedValue();
                if (changedInstance || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue2 = new MotionUiKt$MotionPanels$2$1(motion);
                    startRestartGroup.updateRememberedValue(rememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                Function0 function0 = (Function0) ((KFunction) rememberedValue2);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1265529732, str);
                boolean changedInstance2 = startRestartGroup.changedInstance(motion);
                Object rememberedValue3 = startRestartGroup.rememberedValue();
                if (changedInstance2 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue3 = new Function0() { // from class: com.example.xie.workbench.machine.MotionUiKt$$ExternalSyntheticLambda35
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MotionUiKt.MotionPanels$lambda$13$lambda$12(MotionController.this);
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue3);
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                MotionConfirmationSheet(isLaserConfirmation, isWritingConfirmation, isTrialConfirmation, function0, (Function0) rememberedValue3, ComposableLambdaKt.rememberComposableLambda(1691279934, true, new Function2() { // from class: com.example.xie.workbench.machine.MotionUiKt$$ExternalSyntheticLambda36
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return MotionUiKt.MotionPanels$lambda$17(MotionController.this, state, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, startRestartGroup, 54), startRestartGroup, ProfileVerifier.CompilationStatus.f218xf2722a21);
            }
            startRestartGroup.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            i3 = i;
        } else {
            i3 = i;
            startRestartGroup.skipToGroupEnd();
        }
        scopeUpdateScope = startRestartGroup.endRestartGroup();
        if (scopeUpdateScope != null) {
            function2 = new Function2() { // from class: com.example.xie.workbench.machine.MotionUiKt$$ExternalSyntheticLambda37
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MotionUiKt.MotionPanels$lambda$18(WorkbenchState.this, i3, (Composer) obj, ((Integer) obj2).intValue());
                }
            };
            scopeUpdateScope.updateScope(function2);
        }
    }

    static final Unit MotionPanels$lambda$10$lambda$9(NotePenColor notePenColor, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C19@775L30:MotionUi.kt#ip8mr");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(846086530, i, -1, "com.example.xie.workbench.machine.MotionPanels.<anonymous>.<anonymous> (MotionUi.kt:19)");
            }
            LocalizedUiKt.m8673UiTextIbK3jfQ("已停稳，请换" + notePenColor.getLabel() + "笔。", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit MotionPanels$lambda$10$lambda$5(final MotionController motionController, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C20@842L17,20@831L80:MotionUi.kt#ip8mr");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1526547843, i, -1, "com.example.xie.workbench.machine.MotionPanels.<anonymous>.<anonymous> (MotionUi.kt:20)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, 1866338510, "CC(remember):MotionUi.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(motionController);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.example.xie.workbench.machine.MotionUiKt$$ExternalSyntheticLambda24
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MotionUiKt.MotionPanels$lambda$10$lambda$5$lambda$4$lambda$3(MotionController.this);
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonKt.TextButton((Function0) rememberedValue, TestTagKt.testTag(Modifier.INSTANCE, "confirm_pen_change"), false, null, null, null, null, null, null, ComposableSingletons$MotionUiKt.INSTANCE.getLambda$195853562$app(), composer, 805306416, Videoio.CAP_PROP_XI_DEBOUNCE_T0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit MotionPanels$lambda$10$lambda$5$lambda$4$lambda$3(MotionController motionController) {
        motionController.resume();
        return Unit.INSTANCE;
    }

    static final Unit MotionPanels$lambda$10$lambda$8(final MotionController motionController, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C21@948L22,21@937L82:MotionUi.kt#ip8mr");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1436487553, i, -1, "com.example.xie.workbench.machine.MotionPanels.<anonymous>.<anonymous> (MotionUi.kt:21)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, -1780036011, "CC(remember):MotionUi.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(motionController);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.example.xie.workbench.machine.MotionUiKt$$ExternalSyntheticLambda21
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MotionUiKt.MotionPanels$lambda$10$lambda$8$lambda$7$lambda$6(MotionController.this);
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonKt.TextButton((Function0) rememberedValue, TestTagKt.testTag(Modifier.INSTANCE, "stop_pen_change"), false, null, null, null, null, null, null, ComposableSingletons$MotionUiKt.INSTANCE.getLambda$285913852$app(), composer, 805306416, Videoio.CAP_PROP_XI_DEBOUNCE_T0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit MotionPanels$lambda$10$lambda$8$lambda$7$lambda$6(MotionController motionController) {
        motionController.stopWriting();
        return Unit.INSTANCE;
    }

    static final Unit MotionPanels$lambda$13$lambda$12(MotionController motionController) {
        motionController.confirm();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0311  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x02c2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static final kotlin.Unit MotionPanels$lambda$17(com.example.xie.workbench.machine.MotionController r26, com.example.xie.workbench.WorkbenchState r27, androidx.compose.runtime.Composer r28, int r29) {
        /*
            Method dump skipped, instructions count: 795
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.MotionUiKt.MotionPanels$lambda$17(com.example.xie.workbench.machine.MotionController, com.example.xie.workbench.WorkbenchState, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    static final CharSequence MotionPanels$lambda$17$lambda$16$lambda$15(NotePenColor it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getLabel();
    }

    public static final void MotionConfirmationSheet(final boolean z, final boolean z2, final boolean z3, final Function0<Unit> onDismiss, final Function0<Unit> onStart, final Function2<? super Composer, ? super Integer, Unit> details, Composer composer, final int i) {
        int i2;
        String str;
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Intrinsics.checkNotNullParameter(onStart, "onStart");
        Intrinsics.checkNotNullParameter(details, "details");
        Composer startRestartGroup = composer.startRestartGroup(1560037942);
        ComposerKt.sourceInformation(startRestartGroup, "C(MotionConfirmationSheet)N(laser,writing,trial,onDismiss,onStart,details)45@2663L34,51@2844L319,57@3165L146,51@2806L505:MotionUi.kt#ip8mr");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changed(z2) ? 32 : 16;
        }
        if ((i & KyberEngine.KyberPolyBytes) == 0) {
            i2 |= startRestartGroup.changed(z3) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= startRestartGroup.changedInstance(onDismiss) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= startRestartGroup.changedInstance(onStart) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= startRestartGroup.changedInstance(details) ? 131072 : 65536;
        }
        if (!startRestartGroup.shouldExecute((74899 & i2) != 74898, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1560037942, i2, -1, "com.example.xie.workbench.machine.MotionConfirmationSheet (MotionUi.kt:44)");
            }
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 252882584, "CC(remember):MotionUi.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            final MutableState mutableState = (MutableState) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            if (z) {
                str = "开始激光加工";
            } else if (z2) {
                str = "开始书写";
            } else {
                str = "确认操作";
            }
            EditorSheetsKt.SheetFrame(str, onDismiss, ComposableLambdaKt.rememberComposableLambda(-246639853, true, new Function2() { // from class: com.example.xie.workbench.machine.MotionUiKt$$ExternalSyntheticLambda18
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MotionUiKt.MotionConfirmationSheet$lambda$23(Function0.this, z3, onStart, mutableState, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, startRestartGroup, 54), false, ComposableLambdaKt.rememberComposableLambda(-1156360027, true, new Function3() { // from class: com.example.xie.workbench.machine.MotionUiKt$$ExternalSyntheticLambda19
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return MotionUiKt.MotionConfirmationSheet$lambda$26(Function2.this, z, mutableState, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, startRestartGroup, 54), startRestartGroup, ((i2 >> 6) & 112) | 24960, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.machine.MotionUiKt$$ExternalSyntheticLambda20
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MotionUiKt.MotionConfirmationSheet$lambda$27(z, z2, z3, onDismiss, onStart, details, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean MotionConfirmationSheet$lambda$20(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void MotionConfirmationSheet$lambda$21(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    static final Unit MotionConfirmationSheet$lambda$23(Function0 function0, boolean z, Function0 function02, MutableState mutableState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C52@2854L303:MotionUi.kt#ip8mr");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-246639853, i, -1, "com.example.xie.workbench.machine.MotionConfirmationSheet.<anonymous> (MotionUi.kt:52)");
            }
            Arrangement.HorizontalOrVertical m1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C0747Dp.m8149constructorimpl(12.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(m1317spacedBy0680j_4, Alignment.INSTANCE.getTop(), composer, 6);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, companion);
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
            ComposerKt.sourceInformationMarkerStart(composer, -1044976818, "C53@2925L63,54@3001L146:MotionUi.kt#ip8mr");
            ComponentsKt.SecondaryButton("取消", RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), false, false, function0, composer, 6, 12);
            ComponentsKt.PrimaryButton(z ? "确认试写" : "开始", TestTagKt.testTag(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), "confirm_real_motion"), MotionConfirmationSheet$lambda$20(mutableState), null, function02, composer, 0, 8);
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

    static final Unit MotionConfirmationSheet$lambda$26(Function2 function2, boolean z, final MutableState mutableState, ColumnScope SheetFrame, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(SheetFrame, "$this$SheetFrame");
        ComposerKt.sourceInformation(composer, "C58@3175L9,60@3291L14,59@3193L112:MotionUi.kt#ip8mr");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1156360027, i, -1, "com.example.xie.workbench.machine.MotionConfirmationSheet.<anonymous> (MotionUi.kt:58)");
            }
            function2.invoke(composer, 0);
            String str = z ? "防护、材料、周围空间和急停已确认" : "笔位、纸张、周围空间和急停已确认";
            boolean MotionConfirmationSheet$lambda$20 = MotionConfirmationSheet$lambda$20(mutableState);
            ComposerKt.sourceInformationMarkerStart(composer, 1134547763, "CC(remember):MotionUi.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.example.xie.workbench.machine.MotionUiKt$$ExternalSyntheticLambda17
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return MotionUiKt.MotionConfirmationSheet$lambda$26$lambda$25$lambda$24(MutableState.this, ((Boolean) obj).booleanValue());
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.ToggleSetting(str, null, MotionConfirmationSheet$lambda$20, false, false, false, (Function1) rememberedValue, composer, 1572864, 58);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit MotionConfirmationSheet$lambda$26$lambda$25$lambda$24(MutableState mutableState, boolean z) {
        MotionConfirmationSheet$lambda$21(mutableState, z);
        return Unit.INSTANCE;
    }

    private static final void MachineSafetySheet(final MotionController motionController, final GrblStatus grblStatus, final WorkbenchState workbenchState, Composer composer, final int i) {
        int i2;
        final MotionController motionController2;
        final GrblStatus grblStatus2;
        Composer composer2;
        MutableState mutableState;
        Composer startRestartGroup = composer.startRestartGroup(-45314830);
        ComposerKt.sourceInformation(startRestartGroup, "C(MachineSafetySheet)N(motion,status,state)71@3975L108,71@3958L125,72@4118L47,72@4102L63,73@4202L48,73@4186L64,74@4287L48,74@4271L64,75@4368L47,75@4352L63,76@4437L31,77@4486L39,78@4548L26,78@4582L670,86@5254L1381,78@4530L2105:MotionUi.kt#ip8mr");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(motionController) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changedInstance(grblStatus) ? 32 : 16;
        }
        if ((i & KyberEngine.KyberPolyBytes) == 0) {
            i2 |= startRestartGroup.changedInstance(workbenchState) ? 256 : 128;
        }
        if (startRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-45314830, i2, -1, "com.example.xie.workbench.machine.MachineSafetySheet (MotionUi.kt:65)");
            }
            MachineSafety safety = motionController.getSafety();
            final MotionSettings motionSettings = workbenchState.getMotionSettings();
            final List listOf = CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.m451to("minX", "X最小机器坐标"), TuplesKt.m451to("maxX", "X最大机器坐标"), TuplesKt.m451to("minY", "Y最小机器坐标"), TuplesKt.m451to("maxY", "Y最大机器坐标"), TuplesKt.m451to("minZ", "Z最小机器坐标"), TuplesKt.m451to("maxZ", "Z最大机器坐标"), TuplesKt.m451to("penUp", "抬笔Z（工作坐标）")});
            final Map mapOf = safety != null ? MapsKt.mapOf(TuplesKt.m451to("minX", Double.valueOf(safety.getMinX())), TuplesKt.m451to("maxX", Double.valueOf(safety.getMaxX())), TuplesKt.m451to("minY", Double.valueOf(safety.getMinY())), TuplesKt.m451to("maxY", Double.valueOf(safety.getMaxY())), TuplesKt.m451to("minZ", Double.valueOf(safety.getMinZ())), TuplesKt.m451to("maxZ", Double.valueOf(safety.getMaxZ())), TuplesKt.m451to("penUp", Double.valueOf(safety.getPenUp())), TuplesKt.m451to("penDown", Double.valueOf(safety.getPenDown())), TuplesKt.m451to("travelFeed", Double.valueOf(safety.getTravelFeed())), TuplesKt.m451to("writeFeed", Double.valueOf(safety.getWriteFeed())), TuplesKt.m451to("zFeed", Double.valueOf(safety.getZFeed()))) : null;
            if (mapOf == null) {
                mapOf = MapsKt.emptyMap();
            }
            Object[] objArr = new Object[0];
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -597857442, "CC(remember):MotionUi.kt#9igjgp");
            boolean changedInstance = startRestartGroup.changedInstance(mapOf);
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.example.xie.workbench.machine.MotionUiKt$$ExternalSyntheticLambda39
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MotionUiKt.MachineSafetySheet$lambda$31$lambda$30(listOf, mapOf);
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final MutableState mutableState2 = (MutableState) RememberSaveableKt.rememberSaveable(objArr, (Function0) rememberedValue, startRestartGroup, 0);
            Object[] objArr2 = new Object[0];
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -597852927, "CC(remember):MotionUi.kt#9igjgp");
            boolean changedInstance2 = startRestartGroup.changedInstance(workbenchState);
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.example.xie.workbench.machine.MotionUiKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        MutableState mutableStateOf$default;
                        mutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(WorkbenchState.this.getCoordinateConfig().getOrigin(), null, 2, null);
                        return mutableStateOf$default;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final MutableState mutableState3 = (MutableState) RememberSaveableKt.rememberSaveable(objArr2, (Function0) rememberedValue2, startRestartGroup, 0);
            Object[] objArr3 = new Object[0];
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -597850238, "CC(remember):MotionUi.kt#9igjgp");
            boolean changedInstance3 = startRestartGroup.changedInstance(workbenchState);
            Object rememberedValue3 = startRestartGroup.rememberedValue();
            if (changedInstance3 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function0() { // from class: com.example.xie.workbench.machine.MotionUiKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        MutableState mutableStateOf$default;
                        mutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(WorkbenchState.this.getCoordinateConfig().getInvertX()), null, 2, null);
                        return mutableStateOf$default;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            MutableState mutableState4 = (MutableState) RememberSaveableKt.rememberSaveable(objArr3, (Function0) rememberedValue3, startRestartGroup, 0);
            Object[] objArr4 = new Object[0];
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -597847518, "CC(remember):MotionUi.kt#9igjgp");
            boolean changedInstance4 = startRestartGroup.changedInstance(workbenchState);
            Object rememberedValue4 = startRestartGroup.rememberedValue();
            if (changedInstance4 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = new Function0() { // from class: com.example.xie.workbench.machine.MotionUiKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        MutableState mutableStateOf$default;
                        mutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(WorkbenchState.this.getCoordinateConfig().getInvertY()), null, 2, null);
                        return mutableStateOf$default;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue4);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final MutableState mutableState5 = (MutableState) RememberSaveableKt.rememberSaveable(objArr4, (Function0) rememberedValue4, startRestartGroup, 0);
            Object[] objArr5 = new Object[0];
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -597844927, "CC(remember):MotionUi.kt#9igjgp");
            boolean changedInstance5 = startRestartGroup.changedInstance(workbenchState);
            Object rememberedValue5 = startRestartGroup.rememberedValue();
            if (changedInstance5 || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                rememberedValue5 = new Function0() { // from class: com.example.xie.workbench.machine.MotionUiKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        MutableState mutableStateOf$default;
                        mutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(WorkbenchState.this.getCoordinateConfig().getSwapXY()), null, 2, null);
                        return mutableStateOf$default;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue5);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final MutableState mutableState6 = (MutableState) RememberSaveableKt.rememberSaveable(objArr5, (Function0) rememberedValue5, startRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -597842735, "CC(remember):MotionUi.kt#9igjgp");
            Object rememberedValue6 = startRestartGroup.rememberedValue();
            if (rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                Object mutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                startRestartGroup.updateRememberedValue(mutableStateOf$default);
                rememberedValue6 = mutableStateOf$default;
            }
            final MutableState mutableState7 = (MutableState) rememberedValue6;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -597841159, "CC(remember):MotionUi.kt#9igjgp");
            Object rememberedValue7 = startRestartGroup.rememberedValue();
            if (rememberedValue7 == Composer.INSTANCE.getEmpty()) {
                mutableState = mutableState4;
                rememberedValue7 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                startRestartGroup.updateRememberedValue(rememberedValue7);
            } else {
                mutableState = mutableState4;
            }
            final MutableState mutableState8 = (MutableState) rememberedValue7;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -597839188, "CC(remember):MotionUi.kt#9igjgp");
            boolean changedInstance6 = startRestartGroup.changedInstance(motionController);
            Object rememberedValue8 = startRestartGroup.rememberedValue();
            if (changedInstance6 || rememberedValue8 == Composer.INSTANCE.getEmpty()) {
                rememberedValue8 = new Function0() { // from class: com.example.xie.workbench.machine.MotionUiKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MotionUiKt.MachineSafetySheet$lambda$57$lambda$56(MotionController.this);
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue8);
            }
            Function0 function0 = (Function0) rememberedValue8;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final MutableState mutableState9 = mutableState;
            Function2 function2 = new Function2() { // from class: com.example.xie.workbench.machine.MotionUiKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MotionUiKt.MachineSafetySheet$lambda$64(MotionController.this, mutableState2, motionSettings, mutableState3, mutableState9, mutableState5, mutableState6, workbenchState, mutableState7, listOf, mutableState8, (Composer) obj, ((Integer) obj2).intValue());
                }
            };
            motionController2 = motionController;
            ComposableLambda rememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-589058033, true, function2, startRestartGroup, 54);
            grblStatus2 = grblStatus;
            ComposableLambda rememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(-465221599, true, new Function3() { // from class: com.example.xie.workbench.machine.MotionUiKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return MotionUiKt.MachineSafetySheet$lambda$81(MotionSettings.this, grblStatus, listOf, mutableState3, mutableState9, mutableState5, mutableState6, mutableState8, mutableState2, mutableState7, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, startRestartGroup, 54);
            composer2 = startRestartGroup;
            EditorSheetsKt.SheetFrame("书写设置", function0, rememberComposableLambda, false, rememberComposableLambda2, composer2, 24966, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            motionController2 = motionController;
            grblStatus2 = grblStatus;
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.machine.MotionUiKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MotionUiKt.MachineSafetySheet$lambda$82(MotionController.this, grblStatus2, workbenchState, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final MutableState MachineSafetySheet$lambda$31$lambda$30(List list, Map map) {
        String str;
        List<Pair> list2 = list;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list2, 10)), 16));
        for (Pair pair : list2) {
            Object first = pair.getFirst();
            Double d = (Double) map.get(pair.getFirst());
            if (d == null || (str = d.toString()) == null) {
                str = "";
            }
            Pair m451to = TuplesKt.m451to(first, str);
            linkedHashMap.put(m451to.getFirst(), m451to.getSecond());
        }
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(new HashMap(linkedHashMap), null, 2, null);
    }

    private static final Map<String, String> MachineSafetySheet$lambda$32(MutableState<Map<String, String>> mutableState) {
        return mutableState.getValue();
    }

    private static final String MachineSafetySheet$lambda$36(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final boolean MachineSafetySheet$lambda$40(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void MachineSafetySheet$lambda$41(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean MachineSafetySheet$lambda$44(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void MachineSafetySheet$lambda$45(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean MachineSafetySheet$lambda$48(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void MachineSafetySheet$lambda$49(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean MachineSafetySheet$lambda$51(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void MachineSafetySheet$lambda$52(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final String MachineSafetySheet$lambda$54(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    static final Unit MachineSafetySheet$lambda$57$lambda$56(MotionController motionController) {
        motionController.setConfiguring(false);
        return Unit.INSTANCE;
    }

    static final Unit MachineSafetySheet$lambda$64(final MotionController motionController, final MutableState mutableState, final MotionSettings motionSettings, final MutableState mutableState2, final MutableState mutableState3, final MutableState mutableState4, final MutableState mutableState5, final WorkbenchState workbenchState, MutableState mutableState6, final List list, final MutableState mutableState7, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C78@4674L577,78@4583L668:MotionUi.kt#ip8mr");
        boolean z = false;
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-589058033, i, -1, "com.example.xie.workbench.machine.MachineSafetySheet.<anonymous> (MotionUi.kt:78)");
            }
            Modifier testTag = TestTagKt.testTag(Modifier.INSTANCE, "save_machine_safety");
            if (MachineSafetySheet$lambda$51(mutableState6) && !motionController.getBusy()) {
                z = true;
            }
            ComposerKt.sourceInformationMarkerStart(composer, 850916880, "CC(remember):MotionUi.kt#9igjgp");
            boolean changed = composer.changed(mutableState) | composer.changed(motionSettings) | composer.changed(mutableState2) | composer.changed(mutableState3) | composer.changed(mutableState4) | composer.changed(mutableState5) | composer.changedInstance(workbenchState) | composer.changedInstance(motionController);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                Function0 function0 = new Function0() { // from class: com.example.xie.workbench.machine.MotionUiKt$$ExternalSyntheticLambda38
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MotionUiKt.MachineSafetySheet$lambda$64$lambda$63$lambda$62(MotionSettings.this, workbenchState, motionController, list, mutableState, mutableState2, mutableState3, mutableState4, mutableState5, mutableState7);
                    }
                };
                composer.updateRememberedValue(function0);
                rememberedValue = function0;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.PrimaryButton("保存", testTag, z, null, (Function0) rememberedValue, composer, 54, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit MachineSafetySheet$lambda$64$lambda$63$lambda$62(MotionSettings motionSettings, WorkbenchState workbenchState, MotionController motionController, List list, MutableState mutableState, MutableState mutableState2, MutableState mutableState3, MutableState mutableState4, MutableState mutableState5, MutableState mutableState6) {
        Object m8696constructorimpl;
        MachineSafety applyTo;
        try {
            Result.Companion companion = Result.INSTANCE;
            applyTo = motionSettings.applyTo(new MachineSafety(MachineSafetySheet$lambda$64$lambda$63$lambda$62$lambda$60$n(list, mutableState, "minX"), MachineSafetySheet$lambda$64$lambda$63$lambda$62$lambda$60$n(list, mutableState, "maxX"), MachineSafetySheet$lambda$64$lambda$63$lambda$62$lambda$60$n(list, mutableState, "minY"), MachineSafetySheet$lambda$64$lambda$63$lambda$62$lambda$60$n(list, mutableState, "maxY"), MachineSafetySheet$lambda$64$lambda$63$lambda$62$lambda$60$n(list, mutableState, "minZ"), MachineSafetySheet$lambda$64$lambda$63$lambda$62$lambda$60$n(list, mutableState, "maxZ"), MachineSafetySheet$lambda$64$lambda$63$lambda$62$lambda$60$n(list, mutableState, "penUp"), motionSettings.getPenDown(), motionSettings.getTravelFeed(), motionSettings.getWriteFeed(), motionSettings.getZFeed(), MachineSafetySheet$lambda$36(mutableState2), MachineSafetySheet$lambda$40(mutableState3), MachineSafetySheet$lambda$44(mutableState4), MachineSafetySheet$lambda$48(mutableState5), false, false, false, 0.0d, false, 0.0d, 0.0d, 0.0d, 0.0d, null, null, 67076096, null));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            m8696constructorimpl = Result.m8696constructorimpl(ResultKt.createFailure(th));
        }
        if (!workbenchState.getConnected() || motionController.getBusy()) {
            throw new IllegalStateException("连接或任务状态已改变，请重新确认".toString());
        }
        if (!WorkbenchState.updateCoordinates$default(workbenchState, applyTo.getCoordinates(), null, 2, null)) {
            throw new IllegalStateException("Check failed.");
        }
        motionController.configure(applyTo);
        m8696constructorimpl = Result.m8696constructorimpl(Unit.INSTANCE);
        Throwable m8699exceptionOrNullimpl = Result.m8699exceptionOrNullimpl(m8696constructorimpl);
        if (m8699exceptionOrNullimpl != null) {
            String message = m8699exceptionOrNullimpl.getMessage();
            if (message == null) {
                message = "请检查参数";
            }
            mutableState6.setValue(message);
        }
        return Unit.INSTANCE;
    }

    private static final double MachineSafetySheet$lambda$64$lambda$63$lambda$62$lambda$60$n(List<Pair<String, String>> list, MutableState<Map<String, String>> mutableState, String str) {
        Double doubleOrNull = StringsKt.toDoubleOrNull((String) MapsKt.getValue(MachineSafetySheet$lambda$32(mutableState), str));
        if (doubleOrNull != null) {
            return doubleOrNull.doubleValue();
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            if (Intrinsics.areEqual(pair.getFirst(), str)) {
                throw new IllegalStateException(("请填写" + pair.getSecond()).toString());
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    static final Unit MachineSafetySheet$lambda$81(MotionSettings motionSettings, GrblStatus grblStatus, List list, final MutableState mutableState, final MutableState mutableState2, final MutableState mutableState3, final MutableState mutableState4, MutableState mutableState5, final MutableState mutableState6, final MutableState mutableState7, ColumnScope SheetFrame, Composer composer, int i) {
        String str;
        List<Double> workPosition;
        String joinToString$default;
        List<Double> machinePosition;
        Intrinsics.checkNotNullParameter(SheetFrame, "$this$SheetFrame");
        ComposerKt.sourceInformation(composer, "C87@5311L10,87@5264L82,88@5560L10,88@5355L240,90@5914L10,90@5779L156,93@6360L11,93@6309L62,94@6421L13,94@6380L54,95@6484L13,95@6443L54,96@6544L9,96@6506L47,97@6615L14,97@6562L67:MotionUi.kt#ip8mr");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-465221599, i, -1, "com.example.xie.workbench.machine.MachineSafetySheet.<anonymous> (MotionUi.kt:87)");
            }
            LocalizedUiKt.m8673UiTextIbK3jfQ("仅支持 Z 轴笔 · 重连后需重新设置", null, CloudColors.INSTANCE.m8559getMuted0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodySmall(), false, composer, 390, 0, 196602);
            LocalizedUiKt.m8673UiTextIbK3jfQ("速度设置：移动" + MotionPlan.INSTANCE.format(motionSettings.getTravelFeed()) + " / 书写" + MotionPlan.INSTANCE.format(motionSettings.getWriteFeed()) + " / 抬落笔" + MotionPlan.INSTANCE.format(motionSettings.getZFeed()) + " mm/min；落笔Z=" + MotionPlan.INSTANCE.format(motionSettings.getPenDown()) + " mm。", null, CloudColors.INSTANCE.m8559getMuted0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodySmall(), false, composer, KyberEngine.KyberPolyBytes, 0, 196602);
            Composer composer2 = composer;
            if (motionSettings.getVariationEnabled()) {
                composer2.startReplaceGroup(443185717);
                ComposerKt.sourceInformation(composer2, "89@5735L10,89@5630L140");
                LocalizedUiKt.m8673UiTextIbK3jfQ("单笔渐变：" + MotionPlan.INSTANCE.format(motionSettings.getStartZ()) + " → " + MotionPlan.INSTANCE.format(motionSettings.getEndZ()) + " mm", null, CloudColors.INSTANCE.m8559getMuted0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodySmall(), false, composer, KyberEngine.KyberPolyBytes, 0, 196602);
                composer2 = composer;
            } else {
                composer2.startReplaceGroup(437595425);
            }
            composer2.endReplaceGroup();
            String str2 = "未提供";
            if (grblStatus == null || (machinePosition = grblStatus.getMachinePosition()) == null || (str = CollectionsKt.joinToString$default(machinePosition, null, null, null, 0, null, null, 63, null)) == null) {
                str = "未提供";
            }
            if (grblStatus != null && (workPosition = grblStatus.getWorkPosition()) != null && (joinToString$default = CollectionsKt.joinToString$default(workPosition, null, null, null, 0, null, null, 63, null)) != null) {
                str2 = joinToString$default;
            }
            LocalizedUiKt.m8673UiTextIbK3jfQ("机器坐标：" + str + "\n工作坐标：" + str2, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodySmall(), false, composer, 0, 0, 196606);
            Composer composer3 = composer;
            String MachineSafetySheet$lambda$54 = MachineSafetySheet$lambda$54(mutableState5);
            if (MachineSafetySheet$lambda$54 == null) {
                composer3.startReplaceGroup(443502164);
            } else {
                composer3.startReplaceGroup(443502165);
                ComposerKt.sourceInformation(composer3, "*91@5956L70");
                LocalizedUiKt.m8673UiTextIbK3jfQ(MachineSafetySheet$lambda$54, TestTagKt.testTag(Modifier.INSTANCE, "machine_safety_error"), CloudColors.INSTANCE.m8565getRed0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composer, Videoio.CAP_PROP_XI_DECIMATION_VERTICAL, 0, 262136);
                composer3 = composer;
            }
            composer3.endReplaceGroup();
            composer3.startReplaceGroup(-401332350);
            ComposerKt.sourceInformation(composer3, "*92@6103L45,92@6202L13,92@6064L235");
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                final String str3 = (String) pair.component1();
                final String str4 = (String) pair.component2();
                String str5 = (String) MapsKt.getValue(MachineSafetySheet$lambda$32(mutableState6), str3);
                Modifier testTag = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "safety_" + str3);
                KeyboardOptions keyboardOptions = new KeyboardOptions(0, (Boolean) null, KeyboardType.INSTANCE.m7833getDecimalPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null);
                ComposerKt.sourceInformationMarkerStart(composer3, -1497089401, "CC(remember):MotionUi.kt#9igjgp");
                boolean changed = composer3.changed(mutableState6) | composer3.changed(str3);
                Object rememberedValue = composer3.rememberedValue();
                if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function1() { // from class: com.example.xie.workbench.machine.MotionUiKt$$ExternalSyntheticLambda26
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return MotionUiKt.MachineSafetySheet$lambda$81$lambda$70$lambda$68$lambda$67(MutableState.this, str3, (String) obj);
                        }
                    };
                    composer3.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer3);
                OutlinedTextFieldKt.OutlinedTextField(str5, (Function1<? super String, Unit>) rememberedValue, testTag, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(1040448864, true, new Function2() { // from class: com.example.xie.workbench.machine.MotionUiKt$$ExternalSyntheticLambda27
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return MotionUiKt.MachineSafetySheet$lambda$81$lambda$70$lambda$69(str4, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composer3, 54), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, keyboardOptions, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, composer, 1572864, 12779520, 0, 8224696);
                composer3 = composer;
            }
            composer3.endReplaceGroup();
            String MachineSafetySheet$lambda$36 = MachineSafetySheet$lambda$36(mutableState);
            List<String> origins = CoordinateConfig.INSTANCE.getOrigins();
            ComposerKt.sourceInformationMarkerStart(composer3, -401322452, "CC(remember):MotionUi.kt#9igjgp");
            boolean changed2 = composer3.changed(mutableState);
            Object rememberedValue2 = composer3.rememberedValue();
            if (changed2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function1() { // from class: com.example.xie.workbench.machine.MotionUiKt$$ExternalSyntheticLambda28
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return MotionUiKt.MachineSafetySheet$lambda$81$lambda$72$lambda$71(MutableState.this, (String) obj);
                    }
                };
                composer3.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComponentsKt.m8573ValuePickernXUVpJQ("纸张原点", MachineSafetySheet$lambda$36, origins, null, false, null, false, false, null, 0, null, false, (Function1) rememberedValue2, composer, 6, 0, 4088);
            boolean MachineSafetySheet$lambda$40 = MachineSafetySheet$lambda$40(mutableState2);
            ComposerKt.sourceInformationMarkerStart(composer, -401320498, "CC(remember):MotionUi.kt#9igjgp");
            boolean changed3 = composer.changed(mutableState2);
            Object rememberedValue3 = composer.rememberedValue();
            if (changed3 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function1() { // from class: com.example.xie.workbench.machine.MotionUiKt$$ExternalSyntheticLambda29
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return MotionUiKt.MachineSafetySheet$lambda$81$lambda$74$lambda$73(MutableState.this, ((Boolean) obj).booleanValue());
                    }
                };
                composer.updateRememberedValue(rememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.ToggleSetting("书写输出反转X", null, MachineSafetySheet$lambda$40, false, false, false, (Function1) rememberedValue3, composer, 6, 58);
            boolean MachineSafetySheet$lambda$44 = MachineSafetySheet$lambda$44(mutableState3);
            ComposerKt.sourceInformationMarkerStart(composer, -401318482, "CC(remember):MotionUi.kt#9igjgp");
            boolean changed4 = composer.changed(mutableState3);
            Object rememberedValue4 = composer.rememberedValue();
            if (changed4 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = new Function1() { // from class: com.example.xie.workbench.machine.MotionUiKt$$ExternalSyntheticLambda30
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return MotionUiKt.MachineSafetySheet$lambda$81$lambda$76$lambda$75(MutableState.this, ((Boolean) obj).booleanValue());
                    }
                };
                composer.updateRememberedValue(rememberedValue4);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.ToggleSetting("书写输出反转Y", null, MachineSafetySheet$lambda$44, false, false, false, (Function1) rememberedValue4, composer, 6, 58);
            boolean MachineSafetySheet$lambda$48 = MachineSafetySheet$lambda$48(mutableState4);
            ComposerKt.sourceInformationMarkerStart(composer, -401316566, "CC(remember):MotionUi.kt#9igjgp");
            boolean changed5 = composer.changed(mutableState4);
            Object rememberedValue5 = composer.rememberedValue();
            if (changed5 || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                rememberedValue5 = new Function1() { // from class: com.example.xie.workbench.machine.MotionUiKt$$ExternalSyntheticLambda31
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return MotionUiKt.MachineSafetySheet$lambda$81$lambda$78$lambda$77(MutableState.this, ((Boolean) obj).booleanValue());
                    }
                };
                composer.updateRememberedValue(rememberedValue5);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.ToggleSetting("书写输出对调XY", null, MachineSafetySheet$lambda$48, false, false, false, (Function1) rememberedValue5, composer, 6, 58);
            boolean MachineSafetySheet$lambda$51 = MachineSafetySheet$lambda$51(mutableState7);
            ComposerKt.sourceInformationMarkerStart(composer, -401314289, "CC(remember):MotionUi.kt#9igjgp");
            Object rememberedValue6 = composer.rememberedValue();
            if (rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                rememberedValue6 = new Function1() { // from class: com.example.xie.workbench.machine.MotionUiKt$$ExternalSyntheticLambda32
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return MotionUiKt.MachineSafetySheet$lambda$81$lambda$80$lambda$79(MutableState.this, ((Boolean) obj).booleanValue());
                    }
                };
                composer.updateRememberedValue(rememberedValue6);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.ToggleSetting("Z轴笔、行程、轴向、笔高和急停已确认", null, MachineSafetySheet$lambda$51, false, false, false, (Function1) rememberedValue6, composer, 1572870, 58);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit MachineSafetySheet$lambda$81$lambda$70$lambda$68$lambda$67(MutableState mutableState, String str, String v) {
        Intrinsics.checkNotNullParameter(v, "v");
        HashMap hashMap = new HashMap(MachineSafetySheet$lambda$32(mutableState));
        hashMap.put(str, v);
        mutableState.setValue(hashMap);
        return Unit.INSTANCE;
    }

    static final Unit MachineSafetySheet$lambda$81$lambda$70$lambda$69(String str, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C92@6203L11:MotionUi.kt#ip8mr");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1040448864, i, -1, "com.example.xie.workbench.machine.MachineSafetySheet.<anonymous>.<anonymous>.<anonymous> (MotionUi.kt:92)");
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

    static final Unit MachineSafetySheet$lambda$81$lambda$72$lambda$71(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    static final Unit MachineSafetySheet$lambda$81$lambda$74$lambda$73(MutableState mutableState, boolean z) {
        MachineSafetySheet$lambda$41(mutableState, z);
        return Unit.INSTANCE;
    }

    static final Unit MachineSafetySheet$lambda$81$lambda$76$lambda$75(MutableState mutableState, boolean z) {
        MachineSafetySheet$lambda$45(mutableState, z);
        return Unit.INSTANCE;
    }

    static final Unit MachineSafetySheet$lambda$81$lambda$78$lambda$77(MutableState mutableState, boolean z) {
        MachineSafetySheet$lambda$49(mutableState, z);
        return Unit.INSTANCE;
    }

    static final Unit MachineSafetySheet$lambda$81$lambda$80$lambda$79(MutableState mutableState, boolean z) {
        MachineSafetySheet$lambda$52(mutableState, z);
        return Unit.INSTANCE;
    }

    public static final void MotionStatusCard(final MotionController motion, Composer composer, final int i) {
        int i2;
        ScopeUpdateScope scopeUpdateScope;
        Function2<? super Composer, ? super Integer, Unit> function2;
        final String str;
        Intrinsics.checkNotNullParameter(motion, "motion");
        Composer startRestartGroup = composer.startRestartGroup(-737852363);
        ComposerKt.sourceInformation(startRestartGroup, "C(MotionStatusCard)N(motion)119@7529L364,119@7443L450:MotionUi.kt#ip8mr");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(motion) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-737852363, i2, -1, "com.example.xie.workbench.machine.MotionStatusCard (MotionUi.kt:102)");
            }
            if (!motion.getExecuting$app() || motion.isManualAction()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                scopeUpdateScope = startRestartGroup.endRestartGroup();
                if (scopeUpdateScope != null) {
                    function2 = new Function2() { // from class: com.example.xie.workbench.machine.MotionUiKt$$ExternalSyntheticLambda14
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return MotionUiKt.MotionStatusCard$lambda$83(MotionController.this, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    };
                    scopeUpdateScope.updateScope(function2);
                }
                return;
            }
            switch (WhenMappings.$EnumSwitchMapping$0[motion.getPhase().ordinal()]) {
                case 1:
                    str = "";
                    break;
                case 2:
                    str = "准备中…";
                    break;
                case 3:
                    str = "等待确认";
                    break;
                case 4:
                    str = "校验中…";
                    break;
                case 5:
                    str = "运行中";
                    break;
                case 6:
                    str = "暂停中…";
                    break;
                case 7:
                    str = "已暂停";
                    break;
                case 8:
                    str = "恢复中…";
                    break;
                case 9:
                    str = "停止中…";
                    break;
                case 10:
                    str = "已完成";
                    break;
                case 11:
                    str = "已中断";
                    break;
                case 12:
                    str = "未执行";
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            ComponentsKt.m8569CloudCard3Q90X8A(TestTagKt.testTag(Modifier.INSTANCE, "real_motion_status"), 0L, C0747Dp.m8149constructorimpl(8.0f), C0747Dp.m8149constructorimpl(14.0f), ComposableLambdaKt.rememberComposableLambda(557403995, true, new Function3() { // from class: com.example.xie.workbench.machine.MotionUiKt$$ExternalSyntheticLambda15
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return MotionUiKt.MotionStatusCard$lambda$86(str, motion, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, startRestartGroup, 54), startRestartGroup, 28038, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        scopeUpdateScope = startRestartGroup.endRestartGroup();
        if (scopeUpdateScope != null) {
            function2 = new Function2() { // from class: com.example.xie.workbench.machine.MotionUiKt$$ExternalSyntheticLambda16
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MotionUiKt.MotionStatusCard$lambda$87(MotionController.this, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            };
            scopeUpdateScope.updateScope(function2);
        }
    }

    static final Unit MotionStatusCard$lambda$86(String str, final MotionController motionController, ColumnScope CloudCard, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(CloudCard, "$this$CloudCard");
        ComposerKt.sourceInformation(composer, "C120@7570L10,120@7539L53:MotionUi.kt#ip8mr");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(557403995, i, -1, "com.example.xie.workbench.machine.MotionStatusCard.<anonymous> (MotionUi.kt:120)");
            }
            LocalizedUiKt.m8673UiTextIbK3jfQ(str, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getTitleSmall(), false, composer, 0, 0, 196606);
            Composer composer2 = composer;
            if (!motionController.getBusy() || motionController.getTotal() <= 0) {
                composer2.startReplaceGroup(1271378951);
            } else {
                composer2.startReplaceGroup(1278958792);
                ComposerKt.sourceInformation(composer2, "122@7679L44,122@7646L111,123@7842L10,123@7770L107");
                ComposerKt.sourceInformationMarkerStart(composer2, -1205667961, "CC(remember):MotionUi.kt#9igjgp");
                boolean changedInstance = composer2.changedInstance(motionController);
                Object rememberedValue = composer2.rememberedValue();
                if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function0() { // from class: com.example.xie.workbench.machine.MotionUiKt$$ExternalSyntheticLambda23
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Float.valueOf(MotionUiKt.MotionStatusCard$lambda$86$lambda$85$lambda$84(MotionController.this));
                        }
                    };
                    composer2.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ProgressIndicatorKt.m3004LinearProgressIndicatorGJbTh5U((Function0) rememberedValue, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0L, 0L, 0, 0.0f, null, composer2, 48, 124);
                LocalizedUiKt.m8673UiTextIbK3jfQ("已发送 " + motionController.getAcknowledged() + " / " + motionController.getTotal(), null, CloudColors.INSTANCE.m8559getMuted0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodySmall(), false, composer, KyberEngine.KyberPolyBytes, 0, 196602);
                composer2 = composer;
            }
            composer2.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final float MotionStatusCard$lambda$86$lambda$85$lambda$84(MotionController motionController) {
        return motionController.getAcknowledged() / motionController.getTotal();
    }

    public static final void MotionHistory(final MotionController motion, Composer composer, final int i) {
        Intrinsics.checkNotNullParameter(motion, "motion");
        Composer startRestartGroup = composer.startRestartGroup(-1353078389);
        ComposerKt.sourceInformation(startRestartGroup, "C(MotionHistory)N(motion)130@7958L20,*131@8020L617,131@8010L627:MotionUi.kt#ip8mr");
        int i2 = (i & 6) == 0 ? (startRestartGroup.changedInstance(motion) ? 4 : 2) | i : i;
        if (!startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1353078389, i2, -1, "com.example.xie.workbench.machine.MotionHistory (MotionUi.kt:129)");
            }
            ComponentsKt.SectionTitle("机器任务", null, startRestartGroup, 6, 2);
            for (final MotionRecord motionRecord : motion.getHistory()) {
                ComponentsKt.m8569CloudCard3Q90X8A(null, 0L, 0.0f, 0.0f, ComposableLambdaKt.rememberComposableLambda(-155080501, true, new Function3() { // from class: com.example.xie.workbench.machine.MotionUiKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return MotionUiKt.MotionHistory$lambda$95$lambda$94(MotionRecord.this, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, startRestartGroup, 54), startRestartGroup, 24576, 15);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.machine.MotionUiKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MotionUiKt.MotionHistory$lambda$96(MotionController.this, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x020e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static final kotlin.Unit MotionHistory$lambda$95$lambda$94(com.example.xie.workbench.machine.MotionRecord r27, androidx.compose.foundation.layout.ColumnScope r28, androidx.compose.runtime.Composer r29, int r30) {
        /*
            Method dump skipped, instructions count: 551
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.MotionUiKt.MotionHistory$lambda$95$lambda$94(com.example.xie.workbench.machine.MotionRecord, androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    private static final boolean MotionHistory$lambda$95$lambda$94$lambda$89(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void MotionHistory$lambda$95$lambda$94$lambda$90(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    static final Unit MotionHistory$lambda$95$lambda$94$lambda$92$lambda$91(MutableState mutableState) {
        MotionHistory$lambda$95$lambda$94$lambda$90(mutableState, !MotionHistory$lambda$95$lambda$94$lambda$89(mutableState));
        return Unit.INSTANCE;
    }

    static final Unit MotionHistory$lambda$95$lambda$94$lambda$93(MutableState mutableState, RowScope TextButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
        ComposerKt.sourceInformation(composer, "C136@8508L34:MotionUi.kt#ip8mr");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-856911954, i, -1, "com.example.xie.workbench.machine.MotionHistory.<anonymous>.<anonymous>.<anonymous> (MotionUi.kt:136)");
            }
            LocalizedUiKt.m8673UiTextIbK3jfQ(MotionHistory$lambda$95$lambda$94$lambda$89(mutableState) ? "收起详情" : "查看详情", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
