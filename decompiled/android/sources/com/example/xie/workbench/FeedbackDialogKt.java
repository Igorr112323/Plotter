package com.example.xie.workbench;

import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxWithConstraintsKt;
import androidx.compose.foundation.layout.BoxWithConstraintsScope;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.layout.WindowInsetsPadding_androidKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.KeyboardActionScope;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.OutlinedTextFieldKt;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TextFieldColors;
import androidx.compose.p000ui.Alignment;
import androidx.compose.p000ui.ComposedModifierKt;
import androidx.compose.p000ui.Modifier;
import androidx.compose.p000ui.focus.FocusManager;
import androidx.compose.p000ui.graphics.Shape;
import androidx.compose.p000ui.layout.MeasurePolicy;
import androidx.compose.p000ui.node.ComposeUiNode;
import androidx.compose.p000ui.platform.CompositionLocalsKt;
import androidx.compose.p000ui.platform.TestTagKt;
import androidx.compose.p000ui.semantics.LiveRegionMode;
import androidx.compose.p000ui.semantics.SemanticsModifierKt;
import androidx.compose.p000ui.semantics.SemanticsPropertiesKt;
import androidx.compose.p000ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.p000ui.text.TextStyle;
import androidx.compose.p000ui.text.input.ImeAction;
import androidx.compose.p000ui.text.input.PlatformImeOptions;
import androidx.compose.p000ui.text.input.VisualTransformation;
import androidx.compose.p000ui.text.intl.LocaleList;
import androidx.compose.p000ui.unit.C1364Dp;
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
import androidx.compose.runtime.saveable.RememberSaveableKt;
import com.example.xie.p003ui.theme.CloudColors;
import com.example.xie.workbench.localization.LocalizedUiKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.bouncycastle.pqc.crypto.crystals.kyber.KyberEngine;

/* JADX INFO: compiled from: FeedbackDialog.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000&\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\u001aS\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032(\u0010\u0004\u001a$\b\u0001\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003H\u0001¢\u0006\u0002\u0010\n¨\u0006\u000b²\u0006\n\u0010\f\u001a\u00020\u0006X\u008a\u008e\u0002²\u0006\n\u0010\r\u001a\u00020\u0006X\u008a\u008e\u0002²\u0006\f\u0010\u000e\u001a\u0004\u0018\u00010\u0006X\u008a\u008e\u0002²\u0006\n\u0010\u000f\u001a\u00020\u0010X\u008a\u008e\u0002"}, m444d2 = {"FeedbackDialog", "", "onDismiss", "Lkotlin/Function0;", "submit", "Lkotlin/Function3;", "", "Lkotlin/coroutines/Continuation;", "", "onSubmitted", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "app", "description", "contact", "message", "busy", ""}, m445k = 2, m446mv = {2, 2, 0}, m448xi = 48)
public final class FeedbackDialogKt {
    static final Unit FeedbackDialog$lambda$39(Function0 function0, Function3 function3, Function0 function1, int i, Composer composer, int i2) {
        FeedbackDialog(function0, function3, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void FeedbackDialog(final Function0<Unit> onDismiss, final Function3<? super String, ? super String, ? super Continuation<? super Unit>, ? extends Object> submit, final Function0<Unit> onSubmitted, Composer composer, int i) {
        int i2;
        final Function0<Unit> function0;
        final int i3;
        Composer composer2;
        final Function0<Unit> function1;
        Object obj;
        final MutableState mutableState;
        final MutableState mutableState2;
        final MutableState mutableState3;
        boolean z;
        final FocusManager focusManager;
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Intrinsics.checkNotNullParameter(submit, "submit");
        Intrinsics.checkNotNullParameter(onSubmitted, "onSubmitted");
        Composer composerStartRestartGroup = composer.startRestartGroup(1627097666);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(FeedbackDialog)N(onDismiss,submit,onSubmitted)33@1550L22,33@1533L39,34@1609L22,34@1592L39,35@1651L42,36@1710L34,37@1759L24,38@1816L7,39@1849L14,40@1885L17,41@1916L791,61@2745L22,63@2865L2789,60@2712L2942:FeedbackDialog.kt#o00eoc");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(onDismiss) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(submit) ? 32 : 16;
        }
        if ((i & KyberEngine.KyberPolyBytes) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onSubmitted) ? 256 : 128;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            function0 = onSubmitted;
            i3 = i;
            composer2 = composerStartRestartGroup;
            function1 = onDismiss;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1627097666, i2, -1, "com.example.xie.workbench.FeedbackDialog (FeedbackDialog.kt:32)");
            }
            Object[] objArr = new Object[0];
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 272766424, "CC(remember):FeedbackDialog.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.example.xie.workbench.FeedbackDialogKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            MutableState mutableState4 = (MutableState) RememberSaveableKt.rememberSaveable(objArr, (Function0) objRememberedValue, composerStartRestartGroup, 48);
            Object[] objArr2 = new Object[0];
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 272768312, "CC(remember):FeedbackDialog.kt#9igjgp");
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.example.xie.workbench.FeedbackDialogKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            MutableState mutableState5 = (MutableState) RememberSaveableKt.rememberSaveable(objArr2, (Function0) objRememberedValue2, composerStartRestartGroup, 48);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 272769676, "CC(remember):FeedbackDialog.kt#9igjgp");
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            MutableState mutableState6 = (MutableState) objRememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 272771556, "CC(remember):FeedbackDialog.kt#9igjgp");
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            final MutableState mutableState7 = (MutableState) objRememberedValue4;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)600@27430L68:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            final CoroutineScope coroutineScope = (CoroutineScope) objRememberedValue5;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ProvidableCompositionLocal<FocusManager> localFocusManager = CompositionLocalsKt.getLocalFocusManager();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localFocusManager);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final FocusManager focusManager2 = (FocusManager) objConsume;
            final String strUiText = LocalizedUiKt.uiText("反馈内容", composerStartRestartGroup, 6);
            final String strUiText2 = LocalizedUiKt.uiText("选填联系方式：", composerStartRestartGroup, 6);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 272778905, "CC(remember):FeedbackDialog.kt#9igjgp");
            boolean zChanged = ((i2 & 896) == 256) | composerStartRestartGroup.changed(mutableState4) | composerStartRestartGroup.changedInstance(focusManager2) | composerStartRestartGroup.changedInstance(coroutineScope) | composerStartRestartGroup.changedInstance(submit) | composerStartRestartGroup.changed(mutableState5);
            Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                mutableState = mutableState4;
                mutableState2 = mutableState5;
                mutableState3 = mutableState6;
                z = true;
                obj = new Function0() { // from class: com.example.xie.workbench.FeedbackDialogKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FeedbackDialogKt.FeedbackDialog$lambda$15$lambda$14(focusManager2, coroutineScope, mutableState7, mutableState, mutableState3, submit, onSubmitted, mutableState2);
                    }
                };
                focusManager = focusManager2;
                function0 = onSubmitted;
                composerStartRestartGroup.updateRememberedValue(obj);
            } else {
                focusManager = focusManager2;
                mutableState2 = mutableState5;
                mutableState3 = mutableState6;
                obj = objRememberedValue6;
                z = true;
                mutableState = mutableState4;
                function0 = onSubmitted;
            }
            final Function0 function2 = (Function0) obj;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 272804664, "CC(remember):FeedbackDialog.kt#9igjgp");
            boolean z2 = (i2 & 14) == 4 ? z : false;
            Object objRememberedValue7 = composerStartRestartGroup.rememberedValue();
            if (z2 || objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue7 = new Function0() { // from class: com.example.xie.workbench.FeedbackDialogKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FeedbackDialogKt.FeedbackDialog$lambda$17$lambda$16(onDismiss, mutableState7);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
            }
            Function0 function3 = (Function0) objRememberedValue7;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            DialogProperties dialogProperties = new DialogProperties(!FeedbackDialog$lambda$12(mutableState7), !FeedbackDialog$lambda$12(mutableState7), false, 4, (DefaultConstructorMarker) null);
            final MutableState mutableState8 = mutableState;
            final MutableState mutableState9 = mutableState3;
            final MutableState mutableState10 = mutableState2;
            composer2 = composerStartRestartGroup;
            i3 = i;
            function1 = onDismiss;
            AndroidDialog_androidKt.Dialog(function3, dialogProperties, ComposableLambdaKt.rememberComposableLambda(-1595733159, z, new Function2() { // from class: com.example.xie.workbench.FeedbackDialogKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return FeedbackDialogKt.FeedbackDialog$lambda$38(strUiText, mutableState8, mutableState7, mutableState9, strUiText2, focusManager, mutableState10, onDismiss, function2, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer2, 54), composer2, KyberEngine.KyberPolyBytes, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.FeedbackDialogKt$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return FeedbackDialogKt.FeedbackDialog$lambda$39(function1, submit, function0, i3, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String FeedbackDialog$lambda$2(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String FeedbackDialog$lambda$6(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final String FeedbackDialog$lambda$9(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final boolean FeedbackDialog$lambda$12(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void FeedbackDialog$lambda$13(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    static final Unit FeedbackDialog$lambda$15$lambda$14(FocusManager focusManager, CoroutineScope coroutineScope, MutableState mutableState, MutableState mutableState2, MutableState mutableState3, Function3 function3, Function0 function0, MutableState mutableState4) {
        if (!FeedbackDialog$lambda$12(mutableState)) {
            if (!StringsKt.isBlank(FeedbackDialog$lambda$2(mutableState2))) {
                FocusManager.clearFocus$default(focusManager, false, 1, null);
                FeedbackDialog$lambda$13(mutableState, true);
                mutableState3.setValue(null);
                BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new FeedbackDialogKt$FeedbackDialog$send$1$1$1(function3, function0, mutableState2, mutableState4, mutableState3, mutableState, null), 3, null);
            } else {
                mutableState3.setValue("请填写反馈内容");
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit FeedbackDialog$lambda$17$lambda$16(Function0 function0, MutableState mutableState) {
        if (!FeedbackDialog$lambda$12(mutableState)) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    static final Unit FeedbackDialog$lambda$38(final String str, final MutableState mutableState, final MutableState mutableState2, final MutableState mutableState3, final String str2, final FocusManager focusManager, final MutableState mutableState4, final Function0 function0, final Function0 function1, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C64@2917L2731,64@2875L2773:FeedbackDialog.kt#o00eoc");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1595733159, i, -1, "com.example.xie.workbench.FeedbackDialog.<anonymous> (FeedbackDialog.kt:64)");
            }
            BoxWithConstraintsKt.BoxWithConstraints(WindowInsetsPadding_androidKt.imePadding(Modifier.INSTANCE), null, false, ComposableLambdaKt.rememberComposableLambda(1922542255, true, new Function3() { // from class: com.example.xie.workbench.FeedbackDialogKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return FeedbackDialogKt.FeedbackDialog$lambda$38$lambda$37(str, mutableState, mutableState2, mutableState3, str2, focusManager, mutableState4, function0, function1, (BoxWithConstraintsScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer, 54), composer, 3072, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit FeedbackDialog$lambda$38$lambda$37(final String str, final MutableState mutableState, final MutableState mutableState2, final MutableState mutableState3, final String str2, final FocusManager focusManager, final MutableState mutableState4, final Function0 function0, final Function0 function1, BoxWithConstraintsScope BoxWithConstraints, Composer composer, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
        ComposerKt.sourceInformation(composer, "C67@3113L2525,66@2964L2674:FeedbackDialog.kt#o00eoc");
        if ((i & 6) == 0) {
            i2 = i | (composer.changed(BoxWithConstraints) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (!composer.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1922542255, i2, -1, "com.example.xie.workbench.FeedbackDialog.<anonymous>.<anonymous> (FeedbackDialog.kt:65)");
            }
            final boolean z = C1364Dp.m8148compareTo0680j_4(BoxWithConstraints.mo1342getMaxHeightD9Ej5fM(), C1364Dp.m8149constructorimpl(320.0f)) < 0;
            SurfaceKt.m3198SurfaceT9BRK9s(TestTagKt.testTag(SizeKt.fillMaxWidth$default(SizeKt.m1500widthInVpY3zN4$default(Modifier.INSTANCE, 0.0f, C1364Dp.m8149constructorimpl(560.0f), 1, null), 0.0f, 1, null), "problem_feedback_dialog"), RoundedCornerShapeKt.m1755RoundedCornerShape0680j_4(C1364Dp.m8149constructorimpl(28.0f)), CloudColors.INSTANCE.m8567getSurface0d7_KjU(), 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-130616502, true, new Function2() { // from class: com.example.xie.workbench.FeedbackDialogKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FeedbackDialogKt.FeedbackDialog$lambda$38$lambda$37$lambda$36(z, str, mutableState, mutableState2, mutableState3, str2, focusManager, mutableState4, function0, function1, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), composer, 12583302, 120);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit FeedbackDialog$lambda$38$lambda$37$lambda$36(boolean z, final String str, final MutableState mutableState, final MutableState mutableState2, MutableState mutableState3, final String str2, final FocusManager focusManager, final MutableState mutableState4, Function0 function0, Function0 function1, Composer composer, int i) {
        Modifier.Companion companionVerticalScroll$default;
        int i2;
        Modifier modifierVerticalScroll$default;
        final MutableState mutableState5;
        ComposerKt.sourceInformation(composer, "C68@3127L2501:FeedbackDialog.kt#o00eoc");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-130616502, i, -1, "com.example.xie.workbench.FeedbackDialog.<anonymous>.<anonymous>.<anonymous> (FeedbackDialog.kt:68)");
            }
            if (z) {
                composer.startReplaceGroup(-968405457);
                ComposerKt.sourceInformation(composer, "68@3170L21");
                companionVerticalScroll$default = ScrollKt.verticalScroll$default(Modifier.INSTANCE, ScrollKt.rememberScrollState(0, composer, 0, 1), false, null, false, 14, null);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-968404142);
                composer.endReplaceGroup();
                companionVerticalScroll$default = Modifier.INSTANCE;
            }
            Modifier modifierM1447padding3ABfNKs = PaddingKt.m1447padding3ABfNKs(companionVerticalScroll$default, z ? C1364Dp.m8149constructorimpl(16.0f) : C1364Dp.m8149constructorimpl(24.0f));
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(16.0f));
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
            ComposerKt.sourceInformationMarkerStart(composer, 162560641, "C70@3360L10,70@3328L57,71@3402L1607,86@5026L588:FeedbackDialog.kt#o00eoc");
            LocalizedUiKt.m8673UiTextIbK3jfQ("反馈问题", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getHeadlineSmall(), false, composer, 6, 0, 196606);
            if (z) {
                composer.startReplaceGroup(-1657323428);
                composer.endReplaceGroup();
                modifierVerticalScroll$default = Modifier.INSTANCE;
                i2 = 1;
            } else {
                composer.startReplaceGroup(-1657321959);
                ComposerKt.sourceInformation(composer, "71@3480L21");
                i2 = 1;
                modifierVerticalScroll$default = ScrollKt.verticalScroll$default(columnScopeInstance.weight(Modifier.INSTANCE, 1.0f, false), ScrollKt.rememberScrollState(0, composer, 0, 1), false, null, false, 14, null);
                composer.endReplaceGroup();
            }
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_5 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(14.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_5, Alignment.INSTANCE.getStart(), composer, 6);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, modifierVerticalScroll$default);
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
            Updater.m4644setimpl(composerM4636constructorimpl2, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(composerM4636constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(composerM4636constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(composerM4636constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(composerM4636constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -904806084, "C73@3809L39,72@3604L104,72@3574L593,78@4188L622:FeedbackDialog.kt#o00eoc");
            String strFeedbackDialog$lambda$2 = FeedbackDialog$lambda$2(mutableState);
            Modifier modifierM1480heightInVpY3zN4 = SizeKt.m1480heightInVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, i2, null), C1364Dp.m8149constructorimpl(168.0f), C1364Dp.m8149constructorimpl(280.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 109366181, "CC(remember):FeedbackDialog.kt#9igjgp");
            boolean zChanged = composer.changed(str);
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.example.xie.workbench.FeedbackDialogKt$$ExternalSyntheticLambda13
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FeedbackDialogKt.m134xc483d778(str, (SemanticsPropertyReceiver) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            Modifier modifierTestTag = TestTagKt.testTag(SemanticsModifierKt.semantics$default(modifierM1480heightInVpY3zN4, false, (Function1) objRememberedValue, i2, null), "feedback_description");
            boolean z2 = !FeedbackDialog$lambda$12(mutableState2);
            boolean zAreEqual = Intrinsics.areEqual(FeedbackDialog$lambda$9(mutableState3), "请填写反馈内容");
            KeyboardOptions keyboardOptions = new KeyboardOptions(0, (Boolean) null, 0, ImeAction.INSTANCE.m7778getDefaulteUduSuo(), (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 119, (DefaultConstructorMarker) null);
            ComposerKt.sourceInformationMarkerStart(composer, 109359686, "CC(remember):FeedbackDialog.kt#9igjgp");
            boolean zChanged2 = composer.changed(mutableState);
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                mutableState5 = mutableState3;
                objRememberedValue2 = new Function1() { // from class: com.example.xie.workbench.FeedbackDialogKt$$ExternalSyntheticLambda14
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FeedbackDialogKt.m135x250fe6e6(mutableState, mutableState5, (String) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            } else {
                mutableState5 = mutableState3;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            final MutableState mutableState6 = mutableState5;
            OutlinedTextFieldKt.OutlinedTextField(strFeedbackDialog$lambda$2, (Function1<? super String, Unit>) objRememberedValue2, modifierTestTag, z2, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$FeedbackDialogKt.INSTANCE.m8589getLambda$1345398459$app(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, zAreEqual, (VisualTransformation) null, keyboardOptions, (KeyboardActions) null, false, 8, 5, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, composer, 12582912, 906166272, 0, 7561072);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_6 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(8.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_6, Alignment.INSTANCE.getStart(), composer, 6);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer, companion);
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
            Updater.m4644setimpl(composerM4636constructorimpl3, measurePolicyColumnMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(composerM4636constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(composerM4636constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(composerM4636constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(composerM4636constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -1812933260, "C79@4304L10,79@4269L57,81@4546L35,82@4766L20,80@4377L96,80@4351L437:FeedbackDialog.kt#o00eoc");
            LocalizedUiKt.m8673UiTextIbK3jfQ("选填联系方式：", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodyMedium(), false, composer, 6, 0, 196606);
            String strFeedbackDialog$lambda$6 = FeedbackDialog$lambda$6(mutableState4);
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composer, 1188452651, "CC(remember):FeedbackDialog.kt#9igjgp");
            boolean zChanged3 = composer.changed(str2);
            Object objRememberedValue3 = composer.rememberedValue();
            if (zChanged3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function1() { // from class: com.example.xie.workbench.FeedbackDialogKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FeedbackDialogKt.m136x29b286c9(str2, (SemanticsPropertyReceiver) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            Modifier modifierTestTag2 = TestTagKt.testTag(SemanticsModifierKt.semantics$default(modifierFillMaxWidth$default, false, (Function1) objRememberedValue3, 1, null), "feedback_contact");
            boolean z3 = !FeedbackDialog$lambda$12(mutableState2);
            KeyboardOptions keyboardOptions2 = new KeyboardOptions(0, (Boolean) null, 0, ImeAction.INSTANCE.m7779getDoneeUduSuo(), (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 119, (DefaultConstructorMarker) null);
            ComposerKt.sourceInformationMarkerStart(composer, 1188459676, "CC(remember):FeedbackDialog.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(focusManager);
            Object objRememberedValue4 = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = new Function1() { // from class: com.example.xie.workbench.FeedbackDialogKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FeedbackDialogKt.m137x537bec4d(focusManager, (KeyboardActionScope) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue4);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            KeyboardActions keyboardActions = new KeyboardActions((Function1) objRememberedValue4, null, null, null, null, null, 62, null);
            ComposerKt.sourceInformationMarkerStart(composer, 1188447304, "CC(remember):FeedbackDialog.kt#9igjgp");
            boolean zChanged4 = composer.changed(mutableState4);
            Object objRememberedValue5 = composer.rememberedValue();
            if (zChanged4 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = new Function1() { // from class: com.example.xie.workbench.FeedbackDialogKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FeedbackDialogKt.m138x7d4551d1(mutableState4, mutableState6, (String) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue5);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            OutlinedTextFieldKt.OutlinedTextField(strFeedbackDialog$lambda$6, (Function1<? super String, Unit>) objRememberedValue5, modifierTestTag2, z3, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, keyboardOptions2, keyboardActions, true, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, composer, 0, 12779520, 0, 8159216);
            Composer composer2 = composer;
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            String strFeedbackDialog$lambda$9 = FeedbackDialog$lambda$9(mutableState3);
            if (strFeedbackDialog$lambda$9 == null) {
                composer2.startReplaceGroup(-903589460);
                composer2.endReplaceGroup();
            } else {
                composer2.startReplaceGroup(-903589459);
                ComposerKt.sourceInformation(composer2, "*84@4899L36,84@4968L10,84@4846L143");
                Modifier modifierTestTag3 = TestTagKt.testTag(Modifier.INSTANCE, "feedback_error");
                ComposerKt.sourceInformationMarkerStart(composer2, 1556214560, "CC(remember):FeedbackDialog.kt#9igjgp");
                Object objRememberedValue6 = composer2.rememberedValue();
                if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue6 = new Function1() { // from class: com.example.xie.workbench.FeedbackDialogKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return FeedbackDialogKt.m139xa10d1804((SemanticsPropertyReceiver) obj);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue6);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                LocalizedUiKt.m8673UiTextIbK3jfQ(strFeedbackDialog$lambda$9, SemanticsModifierKt.semantics$default(modifierTestTag3, false, (Function1) objRememberedValue6, 1, null), CloudColors.INSTANCE.m8565getRed0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodySmall(), false, composer, KyberEngine.KyberPolyBytes, 0, 196600);
                composer2 = composer;
                Unit unit = Unit.INSTANCE;
                composer2.endReplaceGroup();
                Unit unit2 = Unit.INSTANCE;
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Arrangement.Horizontal horizontalM1318spacedByD5KLDUw = Arrangement.INSTANCE.m1318spacedByD5KLDUw(C1364Dp.m8149constructorimpl(8.0f), Alignment.INSTANCE.getEnd());
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalM1318spacedByD5KLDUw, centerVertically, composer2, 54);
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap4 = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composer2, modifierFillMaxWidth$default2);
            Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer2.startReusableNode();
            if (composer2.getInserting()) {
                composer2.createNode(constructor4);
            } else {
                composer2.useNode();
            }
            Composer composerM4636constructorimpl4 = Updater.m4636constructorimpl(composer2);
            Updater.m4644setimpl(composerM4636constructorimpl4, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(composerM4636constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(composerM4636constructorimpl4, Integer.valueOf(iHashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(composerM4636constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(composerM4636constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer2, 723143000, "C87@5185L103,88@5392L204,88@5309L287:FeedbackDialog.kt#o00eoc");
            ButtonKt.TextButton(function0, TestTagKt.testTag(SizeKt.m1481heightInVpY3zN4$default(Modifier.INSTANCE, C1364Dp.m8149constructorimpl(48.0f), 0.0f, 2, null), "cancel_feedback"), !FeedbackDialog$lambda$12(mutableState2), null, null, null, null, null, null, ComposableSingletons$FeedbackDialogKt.INSTANCE.m8590getLambda$277719981$app(), composer2, 805306416, 504);
            ButtonKt.Button(function1, TestTagKt.testTag(SizeKt.m1481heightInVpY3zN4$default(Modifier.INSTANCE, C1364Dp.m8149constructorimpl(48.0f), 0.0f, 2, null), "submit_feedback"), !FeedbackDialog$lambda$12(mutableState2), null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1173001792, true, new Function3() { // from class: com.example.xie.workbench.FeedbackDialogKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return FeedbackDialogKt.m140x226c5ab2(mutableState2, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer2, 54), composer2, 805306416, 504);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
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

    /* JADX INFO: renamed from: FeedbackDialog$lambda$38$lambda$37$lambda$36$lambda$35$lambda$32$lambda$21$lambda$20 */
    static final Unit m135x250fe6e6(MutableState mutableState, MutableState mutableState2, String it) {
        String str;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.length() <= 7800) {
            mutableState.setValue(it);
            str = null;
        } else {
            str = "输入内容过长，请精简后填写";
        }
        mutableState2.setValue(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: FeedbackDialog$lambda$38$lambda$37$lambda$36$lambda$35$lambda$32$lambda$19$lambda$18 */
    static final Unit m134xc483d778(String str, SemanticsPropertyReceiver semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        SemanticsPropertiesKt.setContentDescription(semantics, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: FeedbackDialog$lambda$38$lambda$37$lambda$36$lambda$35$lambda$32$lambda$28$lambda$27$lambda$26 */
    static final Unit m138x7d4551d1(MutableState mutableState, MutableState mutableState2, String it) {
        String str;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.length() <= 160) {
            mutableState.setValue(it);
            str = null;
        } else {
            str = "输入内容过长，请精简后填写";
        }
        mutableState2.setValue(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: FeedbackDialog$lambda$38$lambda$37$lambda$36$lambda$35$lambda$32$lambda$28$lambda$23$lambda$22 */
    static final Unit m136x29b286c9(String str, SemanticsPropertyReceiver semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        SemanticsPropertiesKt.setContentDescription(semantics, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: FeedbackDialog$lambda$38$lambda$37$lambda$36$lambda$35$lambda$32$lambda$28$lambda$25$lambda$24 */
    static final Unit m137x537bec4d(FocusManager focusManager, KeyboardActionScope KeyboardActions) {
        Intrinsics.checkNotNullParameter(KeyboardActions, "$this$KeyboardActions");
        FocusManager.clearFocus$default(focusManager, false, 1, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: FeedbackDialog$lambda$38$lambda$37$lambda$36$lambda$35$lambda$32$lambda$31$lambda$30$lambda$29 */
    static final Unit m139xa10d1804(SemanticsPropertyReceiver semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        SemanticsPropertiesKt.m7386setLiveRegionhR3wRGc(semantics, LiveRegionMode.INSTANCE.m7360getPolite0phEisY());
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: FeedbackDialog$lambda$38$lambda$37$lambda$36$lambda$35$lambda$34$lambda$33 */
    static final Unit m140x226c5ab2(MutableState mutableState, RowScope Button, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(Button, "$this$Button");
        ComposerKt.sourceInformation(composer, "C90@5546L28:FeedbackDialog.kt#o00eoc");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1173001792, i, -1, "com.example.xie.workbench.FeedbackDialog.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (FeedbackDialog.kt:89)");
            }
            if (FeedbackDialog$lambda$12(mutableState)) {
                composer.startReplaceGroup(-1042428541);
                ComposerKt.sourceInformation(composer, "89@5427L64,89@5492L28");
                ProgressIndicatorKt.m2996CircularProgressIndicator4lLiAd8(SizeKt.m1493size3ABfNKs(Modifier.INSTANCE, C1364Dp.m8149constructorimpl(16.0f)), 0L, C1364Dp.m8149constructorimpl(2.0f), 0L, 0, 0.0f, composer, 390, 58);
                SpacerKt.Spacer(SizeKt.m1498width3ABfNKs(Modifier.INSTANCE, C1364Dp.m8149constructorimpl(8.0f)), composer, 6);
            } else {
                composer.startReplaceGroup(-1047815070);
            }
            composer.endReplaceGroup();
            LocalizedUiKt.m8673UiTextIbK3jfQ(FeedbackDialog$lambda$12(mutableState) ? "提交中…" : "提交", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
