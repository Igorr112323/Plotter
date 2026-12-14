package com.example.xie.workbench;

import android.os.SystemClock;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.AndroidAlertDialog_androidKt;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.p000ui.Alignment;
import androidx.compose.p000ui.ComposedModifierKt;
import androidx.compose.p000ui.Modifier;
import androidx.compose.p000ui.layout.MeasurePolicy;
import androidx.compose.p000ui.node.ComposeUiNode;
import androidx.compose.p000ui.platform.TestTagKt;
import androidx.compose.p000ui.text.style.TextAlign;
import androidx.compose.p000ui.unit.C1364Dp;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableLongState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotLongStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.example.xie.p003ui.theme.CloudColors;
import com.example.xie.workbench.auth.AppUpdate;
import com.example.xie.workbench.localization.LocalizedUiKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.bouncycastle.jcajce.util.AnnotatedPrivateKey;
import org.bouncycastle.pqc.crypto.crystals.kyber.KyberEngine;

/* JADX INFO: compiled from: VersionDialog.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000H\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\u001a\u0099\u0001\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\u001e\u0010\u0004\u001a\u001a\b\u0001\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00052\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\u000528\b\u0002\u0010\u000b\u001a2\b\u0001\u0012\u0004\u0012\u00020\u0007\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\f2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003H\u0001¢\u0006\u0002\u0010\u000e\u001a?\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\n2\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00152\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003H\u0003¢\u0006\u0002\u0010\u0017¨\u0006\u0018²\u0006\n\u0010\u0019\u001a\u00020\u0015X\u008a\u008e\u0002²\u0006\f\u0010\u001a\u001a\u0004\u0018\u00010\u0007X\u008a\u008e\u0002²\u0006\f\u0010\u001b\u001a\u0004\u0018\u00010\nX\u008a\u008e\u0002²\u0006\n\u0010\u001c\u001a\u00020\u0015X\u008a\u008e\u0002²\u0006\n\u0010\u001d\u001a\u00020\u001eX\u008a\u008e\u0002²\u0006\n\u0010\u001f\u001a\u00020 X\u008a\u008e\u0002²\u0006\n\u0010!\u001a\u00020\u0015X\u008a\u008e\u0002"}, m444d2 = {"VersionDialog", "", "onDismiss", "Lkotlin/Function0;", "check", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "Lcom/example/xie/workbench/auth/AppUpdate;", "", "onUpgrade", "", "prepare", "Lkotlin/Function3;", "onDiagnostics", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "VersionAction", AnnotatedPrivateKey.LABEL, "tag", "modifier", "Landroidx/compose/ui/Modifier;", "enabled", "", "onClick", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "app", "busy", "update", "message", "failed", "versionClicks", "", "lastVersionClick", "", "diagnosticsMessage"}, m445k = 2, m446mv = {2, 2, 0}, m448xi = 48)
public final class VersionDialogKt {
    static final Unit VersionAction$lambda$38(String str, String str2, Modifier modifier, boolean z, Function0 function0, int i, int i2, Composer composer, int i3) {
        VersionAction(str, str2, modifier, z, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit VersionDialog$lambda$36(Function0 function0, Function1 function1, Function1 function2, Function3 function3, Function0 function4, int i, int i2, Composer composer, int i3) {
        VersionDialog(function0, function1, function2, function3, function4, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0076  */
    /* JADX WARN: Code duplicated, block: B:38:0x0079  */
    /* JADX WARN: Code duplicated, block: B:40:0x007d  */
    /* JADX WARN: Code duplicated, block: B:42:0x0085  */
    /* JADX WARN: Code duplicated, block: B:43:0x0088  */
    /* JADX WARN: Code duplicated, block: B:48:0x0097  */
    /* JADX WARN: Code duplicated, block: B:49:0x0099  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:57:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:59:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:61:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:64:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:67:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:70:0x011b  */
    /* JADX WARN: Code duplicated, block: B:73:0x013d  */
    /* JADX WARN: Code duplicated, block: B:76:0x015d  */
    /* JADX WARN: Code duplicated, block: B:79:0x017d  */
    /* JADX WARN: Code duplicated, block: B:82:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:85:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:88:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:91:0x0270  */
    /* JADX WARN: Code duplicated, block: B:93:0x0278  */
    /* JADX WARN: Code duplicated, block: B:96:0x0285  */
    /* JADX WARN: Code duplicated, block: B:98:? A[RETURN, SYNTHETIC] */
    public static final void VersionDialog(final Function0<Unit> onDismiss, final Function1<? super Continuation<? super AppUpdate>, ? extends Object> check, final Function1<? super String, Unit> onUpgrade, Function3<? super AppUpdate, ? super Function1<? super String, Unit>, ? super Continuation<? super Unit>, ? extends Object> function3, Function0<Unit> function0, Composer composer, final int i, final int i2) {
        int i3;
        Function3<? super AppUpdate, ? super Function1<? super String, Unit>, ? super Continuation<? super Unit>, ? extends Object> function4;
        int i4;
        Function0<Unit> function1;
        int i5;
        int i6;
        boolean z;
        Composer composer2;
        final Function3<? super AppUpdate, ? super Function1<? super String, Unit>, ? super Continuation<? super Unit>, ? extends Object> function5;
        final Function0<Unit> function2;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        final Function0<Unit> function6;
        Object objRememberedValue;
        Object objRememberedValue2;
        Object objRememberedValue3;
        Object objRememberedValue4;
        Object objRememberedValue5;
        Object objRememberedValue6;
        Object objRememberedValue7;
        Object objRememberedValue8;
        Object objRememberedValue9;
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Intrinsics.checkNotNullParameter(check, "check");
        Intrinsics.checkNotNullParameter(onUpgrade, "onUpgrade");
        Composer composerStartRestartGroup = composer.startRestartGroup(-595741977);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(VersionDialog)N(onDismiss,check,onUpgrade,prepare,onDiagnostics)26@1160L2,27@1180L24,28@1221L34,29@1274L45,30@1339L42,31@1400L34,32@1460L33,33@1522L35,34@1588L34,61@3161L2477,38@1743L41,39@1799L1338,35@1627L4051:VersionDialog.kt#o00eoc");
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(onDismiss) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(check) ? 32 : 16;
        }
        if ((i & KyberEngine.KyberPolyBytes) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onUpgrade) ? 256 : 128;
        }
        int i7 = i2 & 8;
        if (i7 == 0) {
            if ((i & 3072) == 0) {
                function4 = function3;
                i3 |= composerStartRestartGroup.changedInstance(function4) ? 2048 : 1024;
            }
            i4 = i2 & 16;
            if (i4 != 0) {
                if ((i & 24576) == 0) {
                    function1 = function0;
                    if (composerStartRestartGroup.changedInstance(function1)) {
                        i5 = 16384;
                    } else {
                        i5 = 8192;
                    }
                    i3 |= i5;
                }
                i6 = i3;
                if ((i6 & 9363) != 9362) {
                    z = true;
                } else {
                    z = false;
                }
                if (composerStartRestartGroup.shouldExecute(z, i6 & 1)) {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    function5 = function4;
                    function2 = function1;
                } else {
                    if (i7 != 0) {
                        function4 = null;
                    }
                    if (i4 != 0) {
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1277383223, "CC(remember):VersionDialog.kt#9igjgp");
                        objRememberedValue9 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue9 = new Function0() { // from class: com.example.xie.workbench.VersionDialogKt$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        function6 = (Function0) objRememberedValue9;
                    } else {
                        function6 = function1;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-595741977, i6, -1, "com.example.xie.workbench.VersionDialog (VersionDialog.kt:26)");
                    }
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)600@27430L68:Effects.kt#9igjgp");
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    final CoroutineScope coroutineScope = (CoroutineScope) objRememberedValue;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1277381239, "CC(remember):VersionDialog.kt#9igjgp");
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    final MutableState mutableState = (MutableState) objRememberedValue2;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1277379532, "CC(remember):VersionDialog.kt#9igjgp");
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    final MutableState mutableState2 = (MutableState) objRememberedValue3;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1277377455, "CC(remember):VersionDialog.kt#9igjgp");
                    objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                    }
                    final MutableState mutableState3 = (MutableState) objRememberedValue4;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1277375511, "CC(remember):VersionDialog.kt#9igjgp");
                    objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                    }
                    final MutableState mutableState4 = (MutableState) objRememberedValue5;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1277373592, "CC(remember):VersionDialog.kt#9igjgp");
                    objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue6 = SnapshotIntStateKt.mutableIntStateOf(0);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                    }
                    final MutableIntState mutableIntState = (MutableIntState) objRememberedValue6;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1277371606, "CC(remember):VersionDialog.kt#9igjgp");
                    objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue7 = SnapshotLongStateKt.mutableLongStateOf(0L);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                    }
                    final MutableLongState mutableLongState = (MutableLongState) objRememberedValue7;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1277369495, "CC(remember):VersionDialog.kt#9igjgp");
                    objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue8 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                    }
                    final MutableState mutableState5 = (MutableState) objRememberedValue8;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    final Function3<? super AppUpdate, ? super Function1<? super String, Unit>, ? super Continuation<? super Unit>, ? extends Object> function7 = function4;
                    Function0<Unit> function8 = function6;
                    composer2 = composerStartRestartGroup;
                    AndroidAlertDialog_androidKt.m2334AlertDialogOix01E0(onDismiss, ComposableLambdaKt.rememberComposableLambda(-819616465, true, new Function2() { // from class: com.example.xie.workbench.VersionDialogKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return VersionDialogKt.VersionDialog$lambda$28(function7, onUpgrade, coroutineScope, check, onDismiss, mutableState2, mutableState, mutableState4, mutableState3, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), TestTagKt.testTag(Modifier.INSTANCE, "version_dialog"), null, null, ComposableLambdaKt.rememberComposableLambda(-129960141, true, new Function2() { // from class: com.example.xie.workbench.VersionDialogKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return VersionDialogKt.VersionDialog$lambda$29(mutableState2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(42453940, true, new Function2() { // from class: com.example.xie.workbench.VersionDialogKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return VersionDialogKt.VersionDialog$lambda$35(function6, mutableLongState, mutableIntState, mutableState5, mutableState2, mutableState3, mutableState4, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), null, CloudColors.INSTANCE.m8567getSurface0d7_KjU(), 0L, 0L, 0L, 0.0f, null, composer2, (i6 & 14) | 102433200, 0, 16024);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function2 = function8;
                    function5 = function7;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.VersionDialogKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return VersionDialogKt.VersionDialog$lambda$36(onDismiss, check, onUpgrade, function5, function2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 24576;
            function1 = function0;
            i6 = i3;
            if ((i6 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i6 & 1)) {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                function5 = function4;
                function2 = function1;
            } else {
                if (i7 != 0) {
                    function4 = null;
                }
                if (i4 != 0) {
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1277383223, "CC(remember):VersionDialog.kt#9igjgp");
                    objRememberedValue9 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue9 = new Function0() { // from class: com.example.xie.workbench.VersionDialogKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    function6 = (Function0) objRememberedValue9;
                } else {
                    function6 = function1;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-595741977, i6, -1, "com.example.xie.workbench.VersionDialog (VersionDialog.kt:26)");
                }
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)600@27430L68:Effects.kt#9igjgp");
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                final CoroutineScope coroutineScope2 = (CoroutineScope) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1277381239, "CC(remember):VersionDialog.kt#9igjgp");
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                final MutableState mutableState6 = (MutableState) objRememberedValue2;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1277379532, "CC(remember):VersionDialog.kt#9igjgp");
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                final MutableState mutableState7 = (MutableState) objRememberedValue3;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1277377455, "CC(remember):VersionDialog.kt#9igjgp");
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                final MutableState mutableState8 = (MutableState) objRememberedValue4;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1277375511, "CC(remember):VersionDialog.kt#9igjgp");
                objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                }
                final MutableState mutableState9 = (MutableState) objRememberedValue5;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1277373592, "CC(remember):VersionDialog.kt#9igjgp");
                objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue6 = SnapshotIntStateKt.mutableIntStateOf(0);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                }
                final MutableIntState mutableIntState2 = (MutableIntState) objRememberedValue6;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1277371606, "CC(remember):VersionDialog.kt#9igjgp");
                objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue7 = SnapshotLongStateKt.mutableLongStateOf(0L);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                }
                final MutableLongState mutableLongState2 = (MutableLongState) objRememberedValue7;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1277369495, "CC(remember):VersionDialog.kt#9igjgp");
                objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue8 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                }
                final MutableState mutableState10 = (MutableState) objRememberedValue8;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                final Function3 function9 = function4;
                Function0<Unit> function10 = function6;
                composer2 = composerStartRestartGroup;
                AndroidAlertDialog_androidKt.m2334AlertDialogOix01E0(onDismiss, ComposableLambdaKt.rememberComposableLambda(-819616465, true, new Function2() { // from class: com.example.xie.workbench.VersionDialogKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return VersionDialogKt.VersionDialog$lambda$28(function9, onUpgrade, coroutineScope2, check, onDismiss, mutableState7, mutableState6, mutableState9, mutableState8, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), TestTagKt.testTag(Modifier.INSTANCE, "version_dialog"), null, null, ComposableLambdaKt.rememberComposableLambda(-129960141, true, new Function2() { // from class: com.example.xie.workbench.VersionDialogKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return VersionDialogKt.VersionDialog$lambda$29(mutableState7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(42453940, true, new Function2() { // from class: com.example.xie.workbench.VersionDialogKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return VersionDialogKt.VersionDialog$lambda$35(function6, mutableLongState2, mutableIntState2, mutableState10, mutableState7, mutableState8, mutableState9, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), null, CloudColors.INSTANCE.m8567getSurface0d7_KjU(), 0L, 0L, 0L, 0.0f, null, composer2, (i6 & 14) | 102433200, 0, 16024);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function2 = function10;
                function5 = function9;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.VersionDialogKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return VersionDialogKt.VersionDialog$lambda$36(onDismiss, check, onUpgrade, function5, function2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        function4 = function3;
        i4 = i2 & 16;
        if (i4 != 0) {
            if ((i & 24576) == 0) {
                function1 = function0;
                if (composerStartRestartGroup.changedInstance(function1)) {
                    i5 = 16384;
                } else {
                    i5 = 8192;
                }
                i3 |= i5;
            }
            i6 = i3;
            if ((i6 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i6 & 1)) {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                function5 = function4;
                function2 = function1;
            } else {
                if (i7 != 0) {
                    function4 = null;
                }
                if (i4 != 0) {
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1277383223, "CC(remember):VersionDialog.kt#9igjgp");
                    objRememberedValue9 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue9 = new Function0() { // from class: com.example.xie.workbench.VersionDialogKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    function6 = (Function0) objRememberedValue9;
                } else {
                    function6 = function1;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-595741977, i6, -1, "com.example.xie.workbench.VersionDialog (VersionDialog.kt:26)");
                }
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)600@27430L68:Effects.kt#9igjgp");
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                final CoroutineScope coroutineScope3 = (CoroutineScope) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1277381239, "CC(remember):VersionDialog.kt#9igjgp");
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                final MutableState mutableState11 = (MutableState) objRememberedValue2;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1277379532, "CC(remember):VersionDialog.kt#9igjgp");
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                final MutableState mutableState12 = (MutableState) objRememberedValue3;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1277377455, "CC(remember):VersionDialog.kt#9igjgp");
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                final MutableState mutableState13 = (MutableState) objRememberedValue4;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1277375511, "CC(remember):VersionDialog.kt#9igjgp");
                objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                }
                final MutableState mutableState14 = (MutableState) objRememberedValue5;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1277373592, "CC(remember):VersionDialog.kt#9igjgp");
                objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue6 = SnapshotIntStateKt.mutableIntStateOf(0);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                }
                final MutableIntState mutableIntState3 = (MutableIntState) objRememberedValue6;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1277371606, "CC(remember):VersionDialog.kt#9igjgp");
                objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue7 = SnapshotLongStateKt.mutableLongStateOf(0L);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                }
                final MutableLongState mutableLongState3 = (MutableLongState) objRememberedValue7;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1277369495, "CC(remember):VersionDialog.kt#9igjgp");
                objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue8 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                }
                final MutableState mutableState15 = (MutableState) objRememberedValue8;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                final Function3 function11 = function4;
                Function0<Unit> function12 = function6;
                composer2 = composerStartRestartGroup;
                AndroidAlertDialog_androidKt.m2334AlertDialogOix01E0(onDismiss, ComposableLambdaKt.rememberComposableLambda(-819616465, true, new Function2() { // from class: com.example.xie.workbench.VersionDialogKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return VersionDialogKt.VersionDialog$lambda$28(function11, onUpgrade, coroutineScope3, check, onDismiss, mutableState12, mutableState11, mutableState14, mutableState13, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), TestTagKt.testTag(Modifier.INSTANCE, "version_dialog"), null, null, ComposableLambdaKt.rememberComposableLambda(-129960141, true, new Function2() { // from class: com.example.xie.workbench.VersionDialogKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return VersionDialogKt.VersionDialog$lambda$29(mutableState12, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(42453940, true, new Function2() { // from class: com.example.xie.workbench.VersionDialogKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return VersionDialogKt.VersionDialog$lambda$35(function6, mutableLongState3, mutableIntState3, mutableState15, mutableState12, mutableState13, mutableState14, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), null, CloudColors.INSTANCE.m8567getSurface0d7_KjU(), 0L, 0L, 0L, 0.0f, null, composer2, (i6 & 14) | 102433200, 0, 16024);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function2 = function12;
                function5 = function11;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.VersionDialogKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return VersionDialogKt.VersionDialog$lambda$36(onDismiss, check, onUpgrade, function5, function2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 24576;
        function1 = function0;
        i6 = i3;
        if ((i6 & 9363) != 9362) {
            z = true;
        } else {
            z = false;
        }
        if (composerStartRestartGroup.shouldExecute(z, i6 & 1)) {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
            function5 = function4;
            function2 = function1;
        } else {
            if (i7 != 0) {
                function4 = null;
            }
            if (i4 != 0) {
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1277383223, "CC(remember):VersionDialog.kt#9igjgp");
                objRememberedValue9 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue9 = new Function0() { // from class: com.example.xie.workbench.VersionDialogKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                function6 = (Function0) objRememberedValue9;
            } else {
                function6 = function1;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-595741977, i6, -1, "com.example.xie.workbench.VersionDialog (VersionDialog.kt:26)");
            }
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)600@27430L68:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final CoroutineScope coroutineScope4 = (CoroutineScope) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1277381239, "CC(remember):VersionDialog.kt#9igjgp");
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            final MutableState mutableState16 = (MutableState) objRememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1277379532, "CC(remember):VersionDialog.kt#9igjgp");
            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            final MutableState mutableState17 = (MutableState) objRememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1277377455, "CC(remember):VersionDialog.kt#9igjgp");
            objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            final MutableState mutableState18 = (MutableState) objRememberedValue4;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1277375511, "CC(remember):VersionDialog.kt#9igjgp");
            objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            final MutableState mutableState19 = (MutableState) objRememberedValue5;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1277373592, "CC(remember):VersionDialog.kt#9igjgp");
            objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue6 = SnapshotIntStateKt.mutableIntStateOf(0);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
            }
            final MutableIntState mutableIntState4 = (MutableIntState) objRememberedValue6;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1277371606, "CC(remember):VersionDialog.kt#9igjgp");
            objRememberedValue7 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue7 = SnapshotLongStateKt.mutableLongStateOf(0L);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
            }
            final MutableLongState mutableLongState4 = (MutableLongState) objRememberedValue7;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1277369495, "CC(remember):VersionDialog.kt#9igjgp");
            objRememberedValue8 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue8 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
            }
            final MutableState mutableState110 = (MutableState) objRememberedValue8;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final Function3 function13 = function4;
            Function0<Unit> function14 = function6;
            composer2 = composerStartRestartGroup;
            AndroidAlertDialog_androidKt.m2334AlertDialogOix01E0(onDismiss, ComposableLambdaKt.rememberComposableLambda(-819616465, true, new Function2() { // from class: com.example.xie.workbench.VersionDialogKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return VersionDialogKt.VersionDialog$lambda$28(function13, onUpgrade, coroutineScope4, check, onDismiss, mutableState17, mutableState16, mutableState19, mutableState18, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), TestTagKt.testTag(Modifier.INSTANCE, "version_dialog"), null, null, ComposableLambdaKt.rememberComposableLambda(-129960141, true, new Function2() { // from class: com.example.xie.workbench.VersionDialogKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return VersionDialogKt.VersionDialog$lambda$29(mutableState17, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(42453940, true, new Function2() { // from class: com.example.xie.workbench.VersionDialogKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return VersionDialogKt.VersionDialog$lambda$35(function6, mutableLongState4, mutableIntState4, mutableState110, mutableState17, mutableState18, mutableState19, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), null, CloudColors.INSTANCE.m8567getSurface0d7_KjU(), 0L, 0L, 0L, 0.0f, null, composer2, (i6 & 14) | 102433200, 0, 16024);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            function2 = function14;
            function5 = function13;
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.VersionDialogKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return VersionDialogKt.VersionDialog$lambda$36(onDismiss, check, onUpgrade, function5, function2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean VersionDialog$lambda$3(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void VersionDialog$lambda$4(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AppUpdate VersionDialog$lambda$6(MutableState<AppUpdate> mutableState) {
        return mutableState.getValue();
    }

    private static final String VersionDialog$lambda$9(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final boolean VersionDialog$lambda$12(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void VersionDialog$lambda$13(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final int VersionDialog$lambda$15(MutableIntState mutableIntState) {
        return mutableIntState.getIntValue();
    }

    private static final long VersionDialog$lambda$18(MutableLongState mutableLongState) {
        return mutableLongState.getLongValue();
    }

    private static final boolean VersionDialog$lambda$21(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void VersionDialog$lambda$22(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    static final Unit VersionDialog$lambda$29(MutableState mutableState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C38@1744L39:VersionDialog.kt#o00eoc");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-129960141, i, -1, "com.example.xie.workbench.VersionDialog.<anonymous> (VersionDialog.kt:38)");
            }
            LocalizedUiKt.m8673UiTextIbK3jfQ(VersionDialog$lambda$6(mutableState) == null ? "金干书写" : "发现新版本", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit VersionDialog$lambda$35(final Function0 function0, final MutableLongState mutableLongState, final MutableIntState mutableIntState, final MutableState mutableState, MutableState mutableState2, MutableState mutableState3, MutableState mutableState4, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C40@1865L21,40@1813L1314:VersionDialog.kt#o00eoc");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(42453940, i, -1, "com.example.xie.workbench.VersionDialog.<anonymous> (VersionDialog.kt:40)");
            }
            Modifier modifierVerticalScroll$default = ScrollKt.verticalScroll$default(SizeKt.m1481heightInVpY3zN4$default(Modifier.INSTANCE, 0.0f, C1364Dp.m8149constructorimpl(300.0f), 1, null), ScrollKt.rememberScrollState(0, composer, 0, 1), false, null, false, 14, null);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(12.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer, 6);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierVerticalScroll$default);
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
            ComposerKt.sourceInformationMarkerStart(composer, -1964005613, "C42@2068L10,41@1955L150,43@2208L414,43@2122L515:VersionDialog.kt#o00eoc");
            LocalizedUiKt.m8673UiTextIbK3jfQ("ICP备案号：浙ICP备2025217758号-3A", SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), CloudColors.INSTANCE.m8559getMuted0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodySmall(), false, composer, 438, 12582912, 65528);
            Modifier modifierTestTag = TestTagKt.testTag(Modifier.INSTANCE, "current_version");
            ComposerKt.sourceInformationMarkerStart(composer, -201895000, "CC(remember):VersionDialog.kt#9igjgp");
            boolean zChanged = composer.changed(function0);
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.example.xie.workbench.VersionDialogKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return VersionDialogKt.VersionDialog$lambda$35$lambda$34$lambda$31$lambda$30(function0, mutableLongState, mutableIntState, mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            LocalizedUiKt.m8673UiTextIbK3jfQ("当前版本 1.0.34", ClickableKt.m928clickableoSLSa3U$default(modifierTestTag, false, null, null, null, (Function0) objRememberedValue, 15, null), CloudColors.INSTANCE.m8559getMuted0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composer, KyberEngine.KyberPolyBytes, 0, 262136);
            Composer composer2 = composer;
            if (VersionDialog$lambda$21(mutableState)) {
                composer2.startReplaceGroup(-201880357);
                ComposerKt.sourceInformation(composer2, "53@2676L81");
                LocalizedUiKt.m8673UiTextIbK3jfQ("详细日志已开启（10 分钟）", TestTagKt.testTag(Modifier.INSTANCE, "diagnostics_enabled"), CloudColors.INSTANCE.m8552getBlueStrong0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composer, 438, 0, 262136);
                composer2 = composer;
            } else {
                composer2.startReplaceGroup(-1965981864);
            }
            composer2.endReplaceGroup();
            AppUpdate appUpdateVersionDialog$lambda$6 = VersionDialog$lambda$6(mutableState2);
            if (appUpdateVersionDialog$lambda$6 == null) {
                composer2.startReplaceGroup(-1963214495);
            } else {
                composer2.startReplaceGroup(-1963214494);
                ComposerKt.sourceInformation(composer2, "*55@2870L10,55@2819L73");
                LocalizedUiKt.m8673UiTextIbK3jfQ("最新版本 " + appUpdateVersionDialog$lambda$6.getVersion(), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getTitleSmall(), false, composer, 0, 0, 196606);
                composer2 = composer;
                if (StringsKt.isBlank(appUpdateVersionDialog$lambda$6.getNotes())) {
                    composer2.startReplaceGroup(-820764365);
                } else {
                    composer2.startReplaceGroup(943449298);
                    ComposerKt.sourceInformation(composer2, "56@2943L35");
                    LocalizedUiKt.m8673UiTextIbK3jfQ(appUpdateVersionDialog$lambda$6.getNotes(), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composer, 0, 12582912, 131070);
                    composer2 = composer;
                }
                composer2.endReplaceGroup();
            }
            composer2.endReplaceGroup();
            String strVersionDialog$lambda$9 = VersionDialog$lambda$9(mutableState3);
            if (strVersionDialog$lambda$9 == null) {
                composer2.startReplaceGroup(-1962980228);
                composer2.endReplaceGroup();
            } else {
                composer2.startReplaceGroup(-1962980227);
                ComposerKt.sourceInformation(composer2, "*58@3028L83");
                LocalizedUiKt.m8673UiTextIbK3jfQ(strVersionDialog$lambda$9, TestTagKt.testTag(Modifier.INSTANCE, "update_message"), VersionDialog$lambda$12(mutableState4) ? CloudColors.INSTANCE.m8565getRed0d7_KjU() : CloudColors.INSTANCE.m8552getBlueStrong0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composer, 48, 0, 262136);
                composer.endReplaceGroup();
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
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit VersionDialog$lambda$35$lambda$34$lambda$31$lambda$30(Function0 function0, MutableLongState mutableLongState, MutableIntState mutableIntState, MutableState mutableState) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long jVersionDialog$lambda$18 = jElapsedRealtime - VersionDialog$lambda$18(mutableLongState);
        mutableIntState.setIntValue((0 > jVersionDialog$lambda$18 || jVersionDialog$lambda$18 >= 1501) ? 1 : VersionDialog$lambda$15(mutableIntState) + 1);
        mutableLongState.setLongValue(jElapsedRealtime);
        if (VersionDialog$lambda$15(mutableIntState) == 5) {
            mutableIntState.setIntValue(0);
            function0.invoke();
            VersionDialog$lambda$22(mutableState, true);
        }
        return Unit.INSTANCE;
    }

    static final Unit VersionDialog$lambda$28(final Function3 function3, final Function1 function1, final CoroutineScope coroutineScope, final Function1 function2, Function0 function0, final MutableState mutableState, final MutableState mutableState2, final MutableState mutableState3, final MutableState mutableState4, Composer composer, int i) {
        RowScopeInstance rowScopeInstance;
        String str;
        ComposerKt.sourceInformation(composer, "C62@3175L2453:VersionDialog.kt#o00eoc");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-819616465, i, -1, "com.example.xie.workbench.VersionDialog.<anonymous> (VersionDialog.kt:62)");
            }
            Modifier modifierTestTag = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "version_actions");
            Arrangement.Horizontal horizontalM1318spacedByD5KLDUw = Arrangement.INSTANCE.m1318spacedByD5KLDUw(C1364Dp.m8149constructorimpl(8.0f), Alignment.INSTANCE.getEnd());
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalM1318spacedByD5KLDUw, centerVertically, composer, 54);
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
            Updater.m4644setimpl(composerM4636constructorimpl, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(composerM4636constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(composerM4636constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(composerM4636constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(composerM4636constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 1519627537, "C97@5492L118:VersionDialog.kt#o00eoc");
            if (VersionDialog$lambda$6(mutableState) != null) {
                composer.startReplaceGroup(-1059359156);
                ComposerKt.sourceInformation(composer, "65@3499L873,65@3419L953");
                String str2 = VersionDialog$lambda$3(mutableState2) ? "正在更新…" : "立即升级";
                rowScopeInstance = rowScopeInstance2;
                Modifier modifierWeight$default = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
                boolean z = !VersionDialog$lambda$3(mutableState2);
                ComposerKt.sourceInformationMarkerStart(composer, -1059356676, "CC(remember):VersionDialog.kt#9igjgp");
                boolean zChangedInstance = composer.changedInstance(function3) | composer.changed(function1) | composer.changedInstance(coroutineScope);
                Object objRememberedValue = composer.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    Function0 function4 = new Function0() { // from class: com.example.xie.workbench.VersionDialogKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return VersionDialogKt.VersionDialog$lambda$28$lambda$27$lambda$24$lambda$23(function3, function1, coroutineScope, mutableState2, mutableState, mutableState3, mutableState4);
                        }
                    };
                    composer.updateRememberedValue(function4);
                    objRememberedValue = function4;
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                VersionAction(str2, "update_now", modifierWeight$default, z, (Function0) objRememberedValue, composer, 48, 0);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-1059327708);
                ComposerKt.sourceInformation(composer, "80@4486L985,80@4398L1073");
                String str3 = VersionDialog$lambda$3(mutableState2) ? "检测中…" : "检测新版本";
                Modifier modifierWeight$default2 = RowScope.weight$default(rowScopeInstance2, Modifier.INSTANCE, 1.8f, false, 2, null);
                rowScopeInstance = rowScopeInstance2;
                boolean z2 = !VersionDialog$lambda$3(mutableState2);
                ComposerKt.sourceInformationMarkerStart(composer, -1059324980, "CC(remember):VersionDialog.kt#9igjgp");
                boolean zChangedInstance2 = composer.changedInstance(coroutineScope) | composer.changedInstance(function2);
                Object objRememberedValue2 = composer.rememberedValue();
                if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    Function0 function5 = new Function0() { // from class: com.example.xie.workbench.VersionDialogKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return VersionDialogKt.VersionDialog$lambda$28$lambda$27$lambda$26$lambda$25(coroutineScope, mutableState2, mutableState4, mutableState3, function2, mutableState);
                        }
                    };
                    composer.updateRememberedValue(function5);
                    objRememberedValue2 = function5;
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                VersionAction(str3, "check_app_update", modifierWeight$default2, z2, (Function0) objRememberedValue2, composer, 48, 0);
                composer.endReplaceGroup();
            }
            if (VersionDialog$lambda$3(mutableState2)) {
                str = "取消更新";
            } else {
                str = VersionDialog$lambda$6(mutableState) == null ? "关闭" : "暂不升级";
            }
            VersionAction(str, "close_version", RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), false, function0, composer, 48, 8);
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

    static final Unit VersionDialog$lambda$28$lambda$27$lambda$24$lambda$23(Function3 function3, Function1 function1, CoroutineScope coroutineScope, MutableState mutableState, MutableState mutableState2, MutableState mutableState3, MutableState mutableState4) {
        if (!VersionDialog$lambda$3(mutableState)) {
            if (function3 == null) {
                try {
                    AppUpdate appUpdateVersionDialog$lambda$6 = VersionDialog$lambda$6(mutableState2);
                    Intrinsics.checkNotNull(appUpdateVersionDialog$lambda$6);
                    function1.invoke(appUpdateVersionDialog$lambda$6.getDownloadUrl());
                } catch (Exception unused) {
                    VersionDialog$lambda$13(mutableState3, true);
                    mutableState4.setValue("无法打开下载地址，请稍后重试");
                }
            } else {
                VersionDialog$lambda$4(mutableState, true);
                VersionDialog$lambda$13(mutableState3, false);
                mutableState4.setValue("正在准备更新…");
                BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new VersionDialogKt$VersionDialog$2$1$1$1$1(function3, mutableState2, mutableState4, mutableState3, mutableState, null), 3, null);
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit VersionDialog$lambda$28$lambda$27$lambda$26$lambda$25(CoroutineScope coroutineScope, MutableState mutableState, MutableState mutableState2, MutableState mutableState3, Function1 function1, MutableState mutableState4) {
        if (!VersionDialog$lambda$3(mutableState)) {
            VersionDialog$lambda$4(mutableState, true);
            mutableState2.setValue(null);
            VersionDialog$lambda$13(mutableState3, false);
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new VersionDialogKt$VersionDialog$2$1$2$1$1(function1, mutableState4, mutableState2, mutableState3, mutableState, null), 3, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0055  */
    /* JADX WARN: Code duplicated, block: B:31:0x0058  */
    /* JADX WARN: Code duplicated, block: B:33:0x005c  */
    /* JADX WARN: Code duplicated, block: B:35:0x0064  */
    /* JADX WARN: Code duplicated, block: B:36:0x0067  */
    /* JADX WARN: Code duplicated, block: B:41:0x0071  */
    /* JADX WARN: Code duplicated, block: B:43:0x0079  */
    /* JADX WARN: Code duplicated, block: B:44:0x007c  */
    /* JADX WARN: Code duplicated, block: B:46:0x0080  */
    /* JADX WARN: Code duplicated, block: B:49:0x0089  */
    /* JADX WARN: Code duplicated, block: B:50:0x008b  */
    /* JADX WARN: Code duplicated, block: B:53:0x0094 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x0096  */
    /* JADX WARN: Code duplicated, block: B:55:0x009b  */
    /* JADX WARN: Code duplicated, block: B:57:0x009e  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:64:0x0102  */
    /* JADX WARN: Code duplicated, block: B:66:0x0108  */
    /* JADX WARN: Code duplicated, block: B:69:0x0115  */
    /* JADX WARN: Code duplicated, block: B:71:? A[RETURN, SYNTHETIC] */
    private static final void VersionAction(final String str, final String str2, Modifier modifier, boolean z, final Function0<Unit> function0, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        int i4;
        boolean z2;
        int i5;
        boolean z3;
        Composer composer2;
        final Modifier modifier3;
        final boolean z4;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Modifier.Companion companion;
        boolean z5;
        int i6;
        Composer composerStartRestartGroup = composer.startRestartGroup(1662112387);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(VersionAction)N(label,tag,modifier,enabled,onClick)107@5963L54,106@5816L201:VersionDialog.kt#o00eoc");
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(str2) ? 32 : 16;
        }
        int i7 = i2 & 4;
        if (i7 == 0) {
            if ((i & KyberEngine.KyberPolyBytes) == 0) {
                modifier2 = modifier;
                i3 |= composerStartRestartGroup.changed(modifier2) ? 256 : 128;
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
                if ((i & 24576) != 0) {
                    if (composerStartRestartGroup.changedInstance(function0)) {
                        i6 = 16384;
                    } else {
                        i6 = 8192;
                    }
                    i3 |= i6;
                }
                if ((i3 & 9363) != 9362) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (composerStartRestartGroup.shouldExecute(z3, i3 & 1)) {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    modifier3 = modifier2;
                    z4 = z2;
                } else {
                    if (i7 != 0) {
                        companion = Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i4 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1662112387, i3, -1, "com.example.xie.workbench.VersionAction (VersionDialog.kt:105)");
                    }
                    composer2 = composerStartRestartGroup;
                    Modifier modifier4 = companion;
                    ButtonKt.TextButton(function0, TestTagKt.testTag(SizeKt.m1481heightInVpY3zN4$default(companion, C1364Dp.m8149constructorimpl(48.0f), 0.0f, 2, null), str2), z5, null, null, null, null, PaddingKt.m1441PaddingValuesYgX7TsA(C1364Dp.m8149constructorimpl(2.0f), C1364Dp.m8149constructorimpl(8.0f)), null, ComposableLambdaKt.rememberComposableLambda(1017419520, true, new Function3() { // from class: com.example.xie.workbench.VersionDialogKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return VersionDialogKt.VersionAction$lambda$37(str, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, composerStartRestartGroup, 54), composer2, ((i3 >> 12) & 14) | 817889280 | ((i3 >> 3) & 896), 376);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    modifier3 = modifier4;
                    z4 = z5;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.VersionDialogKt$$ExternalSyntheticLambda9
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return VersionDialogKt.VersionAction$lambda$38(str, str2, modifier3, z4, function0, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 3072;
            z2 = z;
            if ((i & 24576) != 0) {
                if (composerStartRestartGroup.changedInstance(function0)) {
                    i6 = 16384;
                } else {
                    i6 = 8192;
                }
                i3 |= i6;
            }
            if ((i3 & 9363) != 9362) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (composerStartRestartGroup.shouldExecute(z3, i3 & 1)) {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                modifier3 = modifier2;
                z4 = z2;
            } else {
                if (i7 != 0) {
                    companion = Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if (i4 != 0) {
                    z5 = true;
                } else {
                    z5 = z2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1662112387, i3, -1, "com.example.xie.workbench.VersionAction (VersionDialog.kt:105)");
                }
                composer2 = composerStartRestartGroup;
                Modifier modifier5 = companion;
                ButtonKt.TextButton(function0, TestTagKt.testTag(SizeKt.m1481heightInVpY3zN4$default(companion, C1364Dp.m8149constructorimpl(48.0f), 0.0f, 2, null), str2), z5, null, null, null, null, PaddingKt.m1441PaddingValuesYgX7TsA(C1364Dp.m8149constructorimpl(2.0f), C1364Dp.m8149constructorimpl(8.0f)), null, ComposableLambdaKt.rememberComposableLambda(1017419520, true, new Function3() { // from class: com.example.xie.workbench.VersionDialogKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return VersionDialogKt.VersionAction$lambda$37(str, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerStartRestartGroup, 54), composer2, ((i3 >> 12) & 14) | 817889280 | ((i3 >> 3) & 896), 376);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier3 = modifier5;
                z4 = z5;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.VersionDialogKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return VersionDialogKt.VersionAction$lambda$38(str, str2, modifier3, z4, function0, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= KyberEngine.KyberPolyBytes;
        modifier2 = modifier;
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
            if ((i & 24576) != 0) {
                if (composerStartRestartGroup.changedInstance(function0)) {
                    i6 = 16384;
                } else {
                    i6 = 8192;
                }
                i3 |= i6;
            }
            if ((i3 & 9363) != 9362) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (composerStartRestartGroup.shouldExecute(z3, i3 & 1)) {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                modifier3 = modifier2;
                z4 = z2;
            } else {
                if (i7 != 0) {
                    companion = Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if (i4 != 0) {
                    z5 = true;
                } else {
                    z5 = z2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1662112387, i3, -1, "com.example.xie.workbench.VersionAction (VersionDialog.kt:105)");
                }
                composer2 = composerStartRestartGroup;
                Modifier modifier6 = companion;
                ButtonKt.TextButton(function0, TestTagKt.testTag(SizeKt.m1481heightInVpY3zN4$default(companion, C1364Dp.m8149constructorimpl(48.0f), 0.0f, 2, null), str2), z5, null, null, null, null, PaddingKt.m1441PaddingValuesYgX7TsA(C1364Dp.m8149constructorimpl(2.0f), C1364Dp.m8149constructorimpl(8.0f)), null, ComposableLambdaKt.rememberComposableLambda(1017419520, true, new Function3() { // from class: com.example.xie.workbench.VersionDialogKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return VersionDialogKt.VersionAction$lambda$37(str, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerStartRestartGroup, 54), composer2, ((i3 >> 12) & 14) | 817889280 | ((i3 >> 3) & 896), 376);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier3 = modifier6;
                z4 = z5;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.VersionDialogKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return VersionDialogKt.VersionAction$lambda$38(str, str2, modifier3, z4, function0, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        z2 = z;
        if ((i & 24576) != 0) {
            if (composerStartRestartGroup.changedInstance(function0)) {
                i6 = 16384;
            } else {
                i6 = 8192;
            }
            i3 |= i6;
        }
        if ((i3 & 9363) != 9362) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (composerStartRestartGroup.shouldExecute(z3, i3 & 1)) {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
            modifier3 = modifier2;
            z4 = z2;
        } else {
            if (i7 != 0) {
                companion = Modifier.INSTANCE;
            } else {
                companion = modifier2;
            }
            if (i4 != 0) {
                z5 = true;
            } else {
                z5 = z2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1662112387, i3, -1, "com.example.xie.workbench.VersionAction (VersionDialog.kt:105)");
            }
            composer2 = composerStartRestartGroup;
            Modifier modifier7 = companion;
            ButtonKt.TextButton(function0, TestTagKt.testTag(SizeKt.m1481heightInVpY3zN4$default(companion, C1364Dp.m8149constructorimpl(48.0f), 0.0f, 2, null), str2), z5, null, null, null, null, PaddingKt.m1441PaddingValuesYgX7TsA(C1364Dp.m8149constructorimpl(2.0f), C1364Dp.m8149constructorimpl(8.0f)), null, ComposableLambdaKt.rememberComposableLambda(1017419520, true, new Function3() { // from class: com.example.xie.workbench.VersionDialogKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return VersionDialogKt.VersionAction$lambda$37(str, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composer2, ((i3 >> 12) & 14) | 817889280 | ((i3 >> 3) & 896), 376);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier3 = modifier7;
            z4 = z5;
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.VersionDialogKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return VersionDialogKt.VersionAction$lambda$38(str, str2, modifier3, z4, function0, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit VersionAction$lambda$37(String str, RowScope TextButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
        ComposerKt.sourceInformation(composer, "C108@5973L38:VersionDialog.kt#o00eoc");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1017419520, i, -1, "com.example.xie.workbench.VersionAction.<anonymous> (VersionDialog.kt:108)");
            }
            LocalizedUiKt.m8673UiTextIbK3jfQ(str, null, 0L, 0L, null, null, null, 0L, null, TextAlign.m8020boximpl(TextAlign.INSTANCE.m8027getCentere0LSkKk()), 0L, 0, false, 0, 0, null, null, false, composer, 0, 0, 261630);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
