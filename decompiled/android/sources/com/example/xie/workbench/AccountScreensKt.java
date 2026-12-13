package com.example.xie.workbench;

import androidx.autofill.HintConstants;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.p000ui.Alignment;
import androidx.compose.p000ui.ComposedModifierKt;
import androidx.compose.p000ui.Modifier;
import androidx.compose.p000ui.layout.MeasurePolicy;
import androidx.compose.p000ui.node.ComposeUiNode;
import androidx.compose.p000ui.platform.TestTagKt;
import androidx.compose.p000ui.text.TextStyle;
import androidx.compose.p000ui.unit.C0747Dp;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.core.app.NotificationCompat;
import com.example.xie.p003ui.theme.CloudColors;
import com.example.xie.workbench.auth.AccountStatus;
import com.example.xie.workbench.auth.AuthenticationState;
import com.example.xie.workbench.auth.MembershipClient;
import com.example.xie.workbench.auth.MembershipState;
import com.example.xie.workbench.localization.LocalizedUiKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import org.bouncycastle.jcajce.util.AnnotatedPrivateKey;
import org.bouncycastle.pqc.crypto.crystals.kyber.KyberEngine;
import org.opencv.videoio.Videoio;

/* compiled from: AccountScreens.kt */
@Metadata(m443d1 = {"\u0000<\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\u001a\u0083\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u001c\u0010\u0006\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00072\u001c\u0010\u000b\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\b\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00072\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00010\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00010\u000e2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00010\u000eH\u0001¢\u0006\u0002\u0010\u0011\u001a%\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u0003H\u0003¢\u0006\u0002\u0010\u0016\u001a\u0015\u0010\u0017\u001a\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u0019H\u0007¢\u0006\u0002\u0010\u001a\u001a\u0015\u0010\u001b\u001a\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u0019H\u0007¢\u0006\u0002\u0010\u001a¨\u0006\u001c²\u0006\f\u0010\u001d\u001a\u0004\u0018\u00010\tX\u008a\u008e\u0002²\u0006\n\u0010\u001e\u001a\u00020\u0003X\u008a\u008e\u0002²\u0006\n\u0010\u001f\u001a\u00020\u0005X\u008a\u008e\u0002²\u0006\n\u0010 \u001a\u00020\u0005X\u008a\u008e\u0002²\u0006\n\u0010!\u001a\u00020\fX\u008a\u008e\u0002"}, m444d2 = {"AccountDetailsDialog", "", HintConstants.AUTOFILL_HINT_USERNAME, "", "canWrite", "", "loadStatus", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "Lcom/example/xie/workbench/auth/AccountStatus;", "", "loadRemaining", "", "onDismiss", "Lkotlin/Function0;", "onRenew", "onLogout", "(Ljava/lang/String;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "AccountDetail", AnnotatedPrivateKey.LABEL, "value", "tag", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "MembershipScreen", "state", "Lcom/example/xie/workbench/WorkbenchState;", "(Lcom/example/xie/workbench/WorkbenchState;Landroidx/compose/runtime/Composer;I)V", "OperationDemoScreen", "app", NotificationCompat.CATEGORY_STATUS, "remaining", "statusError", "quotaError", "refresh"}, m445k = 2, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class AccountScreensKt {
    static final Unit AccountDetail$lambda$25(String str, String str2, String str3, int i, Composer composer, int i2) {
        AccountDetail(str, str2, str3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit AccountDetailsDialog$lambda$23(String str, boolean z, Function1 function1, Function1 function12, Function0 function0, Function0 function02, Function0 function03, int i, Composer composer, int i2) {
        AccountDetailsDialog(str, z, function1, function12, function0, function02, function03, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit MembershipScreen$lambda$33(WorkbenchState workbenchState, int i, Composer composer, int i2) {
        MembershipScreen(workbenchState, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit OperationDemoScreen$lambda$60(WorkbenchState workbenchState, int i, Composer composer, int i2) {
        OperationDemoScreen(workbenchState, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void AccountDetailsDialog(final String username, final boolean z, final Function1<? super Continuation<? super AccountStatus>, ? extends Object> loadStatus, final Function1<? super Continuation<? super Integer>, ? extends Object> loadRemaining, final Function0<Unit> onDismiss, final Function0<Unit> onRenew, final Function0<Unit> onLogout, Composer composer, final int i) {
        int i2;
        Composer composer2;
        int i3;
        final MutableState mutableState;
        MutableState mutableState2;
        final MutableState mutableState3;
        MutableIntState mutableIntState;
        Integer num;
        boolean z2;
        AccountScreensKt$AccountDetailsDialog$1$1 accountScreensKt$AccountDetailsDialog$1$1;
        Intrinsics.checkNotNullParameter(username, "username");
        Intrinsics.checkNotNullParameter(loadStatus, "loadStatus");
        Intrinsics.checkNotNullParameter(loadRemaining, "loadRemaining");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Intrinsics.checkNotNullParameter(onRenew, "onRenew");
        Intrinsics.checkNotNullParameter(onLogout, "onLogout");
        Composer startRestartGroup = composer.startRestartGroup(-1956566280);
        ComposerKt.sourceInformation(startRestartGroup, "C(AccountDetailsDialog)N(username,canWrite,loadStatus,loadRemaining,onDismiss,onRenew,onLogout)19@828L56,20@906L42,21@972L41,22@1036L41,23@1097L30,24@1165L431,24@1132L464,35@1637L518,44@2157L1086,35@1601L1642:AccountScreens.kt#o00eoc");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(username) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changed(z) ? 32 : 16;
        }
        if ((i & KyberEngine.KyberPolyBytes) == 0) {
            i2 |= startRestartGroup.changedInstance(loadStatus) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= startRestartGroup.changedInstance(loadRemaining) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= startRestartGroup.changedInstance(onDismiss) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= startRestartGroup.changedInstance(onRenew) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= startRestartGroup.changedInstance(onLogout) ? 1048576 : 524288;
        }
        if (!startRestartGroup.shouldExecute((599187 & i2) != 599186, i2 & 1)) {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1956566280, i2, -1, "com.example.xie.workbench.AccountDetailsDialog (AccountScreens.kt:18)");
            }
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 935487856, "CC(remember):AccountScreens.kt#9igjgp");
            int i4 = i2 & 14;
            boolean z3 = i4 == 4;
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (z3 || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            MutableState mutableState4 = (MutableState) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 935490338, "CC(remember):AccountScreens.kt#9igjgp");
            boolean z4 = i4 == 4;
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (z4 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("加载中…", null, 2, null);
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            MutableState mutableState5 = (MutableState) rememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 935492449, "CC(remember):AccountScreens.kt#9igjgp");
            boolean z5 = i4 == 4;
            Object rememberedValue3 = startRestartGroup.rememberedValue();
            if (z5 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                i3 = i2;
                rememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                startRestartGroup.updateRememberedValue(rememberedValue3);
            } else {
                i3 = i2;
            }
            MutableState mutableState6 = (MutableState) rememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 935494497, "CC(remember):AccountScreens.kt#9igjgp");
            boolean z6 = i4 == 4;
            Object rememberedValue4 = startRestartGroup.rememberedValue();
            if (z6 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                startRestartGroup.updateRememberedValue(rememberedValue4);
            }
            final MutableState mutableState7 = (MutableState) rememberedValue4;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 935496438, "CC(remember):AccountScreens.kt#9igjgp");
            Object rememberedValue5 = startRestartGroup.rememberedValue();
            if (rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                rememberedValue5 = SnapshotIntStateKt.mutableIntStateOf(0);
                startRestartGroup.updateRememberedValue(rememberedValue5);
            }
            MutableIntState mutableIntState2 = (MutableIntState) rememberedValue5;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            Integer valueOf = Integer.valueOf(AccountDetailsDialog$lambda$13(mutableIntState2));
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 935499015, "CC(remember):AccountScreens.kt#9igjgp");
            boolean changed = startRestartGroup.changed(mutableState4) | startRestartGroup.changed(mutableState5) | startRestartGroup.changed(mutableState6) | startRestartGroup.changed(mutableState7) | startRestartGroup.changedInstance(loadStatus) | startRestartGroup.changedInstance(loadRemaining);
            Object rememberedValue6 = startRestartGroup.rememberedValue();
            if (changed || rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                mutableState = mutableState6;
                mutableState2 = mutableState5;
                mutableState3 = mutableState4;
                mutableIntState = mutableIntState2;
                num = valueOf;
                z2 = true;
                accountScreensKt$AccountDetailsDialog$1$1 = new AccountScreensKt$AccountDetailsDialog$1$1(mutableState3, mutableState2, mutableState, mutableState7, loadStatus, loadRemaining, null);
                startRestartGroup.updateRememberedValue(accountScreensKt$AccountDetailsDialog$1$1);
            } else {
                accountScreensKt$AccountDetailsDialog$1$1 = rememberedValue6;
                mutableIntState = mutableIntState2;
                num = valueOf;
                z2 = true;
                mutableState = mutableState6;
                mutableState2 = mutableState5;
                mutableState3 = mutableState4;
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            EffectsKt.LaunchedEffect(username, num, (Function2) accountScreensKt$AccountDetailsDialog$1$1, startRestartGroup, i4);
            final MutableState mutableState8 = mutableState2;
            final MutableState mutableState9 = mutableState3;
            final MutableIntState mutableIntState3 = mutableIntState;
            composer2 = startRestartGroup;
            EditorSheetsKt.SheetFrame("账号与授权", onDismiss, ComposableLambdaKt.rememberComposableLambda(-681196651, z2, new Function2() { // from class: com.example.xie.workbench.AccountScreensKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AccountScreensKt.AccountDetailsDialog$lambda$17(Function0.this, onLogout, mutableState3, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, startRestartGroup, 54), false, ComposableLambdaKt.rememberComposableLambda(-1985463641, z2, new Function3() { // from class: com.example.xie.workbench.AccountScreensKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return AccountScreensKt.AccountDetailsDialog$lambda$22(username, z, mutableState8, mutableState9, mutableState, mutableState7, mutableIntState3, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, startRestartGroup, 54), composer2, ((i3 >> 9) & 112) | 24966, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.AccountScreensKt$$ExternalSyntheticLambda15
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AccountScreensKt.AccountDetailsDialog$lambda$23(username, z, loadStatus, loadRemaining, onDismiss, onRenew, onLogout, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final AccountStatus AccountDetailsDialog$lambda$1(MutableState<AccountStatus> mutableState) {
        return mutableState.getValue();
    }

    private static final String AccountDetailsDialog$lambda$4(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final boolean AccountDetailsDialog$lambda$7(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AccountDetailsDialog$lambda$8(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean AccountDetailsDialog$lambda$10(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AccountDetailsDialog$lambda$11(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final int AccountDetailsDialog$lambda$13(MutableIntState mutableIntState) {
        return mutableIntState.getIntValue();
    }

    static final Unit AccountDetailsDialog$lambda$17(Function0 function0, Function0 function02, MutableState mutableState, Composer composer, int i) {
        String str;
        ComposerKt.sourceInformation(composer, "C36@1647L502:AccountScreens.kt#o00eoc");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-681196651, i, -1, "com.example.xie.workbench.AccountDetailsDialog.<anonymous> (AccountScreens.kt:36)");
            }
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Arrangement.HorizontalOrVertical m1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C0747Dp.m8149constructorimpl(10.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(m1317spacedBy0680j_4, Alignment.INSTANCE.getTop(), composer, 6);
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
            ComposerKt.sourceInformationMarkerStart(composer, 1699870203, "C37@1740L288,42@2041L98:AccountScreens.kt#o00eoc");
            List listOf = CollectionsKt.listOf((Object[]) new String[]{"MEMBERSHIP_EXPIRED", "RENEWAL_PENDING"});
            AccountStatus AccountDetailsDialog$lambda$1 = AccountDetailsDialog$lambda$1(mutableState);
            if (CollectionsKt.contains(listOf, AccountDetailsDialog$lambda$1 != null ? AccountDetailsDialog$lambda$1.getAuthorizationCode() : null)) {
                str = "会员续费";
            } else {
                AccountStatus AccountDetailsDialog$lambda$12 = AccountDetailsDialog$lambda$1(mutableState);
                str = (AccountDetailsDialog$lambda$12 == null || !AccountDetailsDialog$lambda$12.getHasSvip()) ? "升级 SVIP" : "续费 SVIP";
            }
            ComponentsKt.PrimaryButton(str, TestTagKt.testTag(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), "account_renew_membership"), false, null, function0, composer, 0, 12);
            ComponentsKt.SecondaryButton("退出账号", TestTagKt.testTag(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), "account_logout"), true, false, function02, composer, 390, 8);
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

    static final Unit AccountDetailsDialog$lambda$22(String str, boolean z, MutableState mutableState, MutableState mutableState2, MutableState mutableState3, MutableState mutableState4, final MutableIntState mutableIntState, ColumnScope SheetFrame, Composer composer, int i) {
        String str2;
        String str3;
        String svipExpiryText$default;
        Intrinsics.checkNotNullParameter(SheetFrame, "$this$SheetFrame");
        ComposerKt.sourceInformation(composer, "C45@2167L1070:AccountScreens.kt#o00eoc");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1985463641, i, -1, "com.example.xie.workbench.AccountDetailsDialog.<anonymous> (AccountScreens.kt:45)");
            }
            Modifier testTag = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "account_details");
            Arrangement.HorizontalOrVertical m1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C0747Dp.m8149constructorimpl(16.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(m1317spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer, 6);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, testTag);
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
            ComposerKt.sourceInformationMarkerStart(composer, 125498043, "C46@2288L299,50@2600L13,51@2725L10,51@2626L121,52@2760L105,53@2878L92,54@2983L106:AccountScreens.kt#o00eoc");
            Arrangement.HorizontalOrVertical m1317spacedBy0680j_42 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C0747Dp.m8149constructorimpl(5.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(m1317spacedBy0680j_42, Alignment.INSTANCE.getStart(), composer, 6);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer, companion);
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
            Updater.m4644setimpl(m4636constructorimpl2, columnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(m4636constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(m4636constructorimpl2, Integer.valueOf(hashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(m4636constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(m4636constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -563440644, "C47@2395L10,47@2361L73,48@2512L10,48@2451L122:AccountScreens.kt#o00eoc");
            LocalizedUiKt.m8673UiTextIbK3jfQ(str, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getTitleMedium(), false, composer, 0, 12582912, 65534);
            String str4 = z ? "已登录 · 可书写" : "书写权限受限";
            TextStyle bodySmall = MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodySmall();
            CloudColors cloudColors = CloudColors.INSTANCE;
            LocalizedUiKt.m8673UiTextIbK3jfQ(str4, null, z ? cloudColors.m8555getGreenInk0d7_KjU() : cloudColors.m8565getRed0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, bodySmall, false, composer, 0, 0, 196602);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.FineDivider(composer, 0);
            LocalizedUiKt.m8673UiTextIbK3jfQ("剩余AI生成字体次数：" + AccountDetailsDialog$lambda$4(mutableState), TestTagKt.testTag(Modifier.INSTANCE, "account_remaining_generations"), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodyMedium(), false, composer, 48, 0, 196604);
            AccountStatus AccountDetailsDialog$lambda$1 = AccountDetailsDialog$lambda$1(mutableState2);
            String str5 = "获取失败";
            if (AccountDetailsDialog$lambda$1 == null || (str2 = AccountDetailsDialog$lambda$1.getRemainingDaysText()) == null) {
                str2 = AccountDetailsDialog$lambda$7(mutableState3) ? "获取失败" : "加载中…";
            }
            AccountDetail("剩余天数", str2, "account_remaining_days", composer, 390);
            AccountStatus AccountDetailsDialog$lambda$12 = AccountDetailsDialog$lambda$1(mutableState2);
            if (AccountDetailsDialog$lambda$12 == null || (str3 = AccountStatus.expiryText$default(AccountDetailsDialog$lambda$12, null, 1, null)) == null) {
                str3 = AccountDetailsDialog$lambda$7(mutableState3) ? "获取失败" : "加载中…";
            }
            AccountDetail("到期时间", str3, "account_expiry", composer, 390);
            AccountStatus AccountDetailsDialog$lambda$13 = AccountDetailsDialog$lambda$1(mutableState2);
            if (AccountDetailsDialog$lambda$13 != null && (svipExpiryText$default = AccountStatus.svipExpiryText$default(AccountDetailsDialog$lambda$13, null, 1, null)) != null) {
                str5 = svipExpiryText$default;
            } else if (!AccountDetailsDialog$lambda$7(mutableState3)) {
                str5 = "加载中…";
            }
            AccountDetail("SVIP 到期时间", str5, "account_svip_expiry", composer, 390);
            if (AccountDetailsDialog$lambda$7(mutableState3) || AccountDetailsDialog$lambda$10(mutableState4)) {
                composer.startReplaceGroup(142621727);
                ComposerKt.sourceInformation(composer, "55@3140L11,55@3129L98");
                ComposerKt.sourceInformationMarkerStart(composer, 142621992, "CC(remember):AccountScreens.kt#9igjgp");
                Object rememberedValue = composer.rememberedValue();
                if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function0() { // from class: com.example.xie.workbench.AccountScreensKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return AccountScreensKt.AccountDetailsDialog$lambda$22$lambda$21$lambda$20$lambda$19(MutableIntState.this);
                        }
                    };
                    composer.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                ButtonKt.TextButton((Function0) rememberedValue, TestTagKt.testTag(columnScopeInstance.align(Modifier.INSTANCE, Alignment.INSTANCE.getEnd()), "retry_account_details"), false, null, null, null, null, null, null, ComposableSingletons$AccountScreensKt.INSTANCE.getLambda$483782005$app(), composer, 805306374, Videoio.CAP_PROP_XI_DEBOUNCE_T0);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(123198245);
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
        }
        return Unit.INSTANCE;
    }

    static final Unit AccountDetailsDialog$lambda$22$lambda$21$lambda$20$lambda$19(MutableIntState mutableIntState) {
        mutableIntState.setIntValue(AccountDetailsDialog$lambda$13(mutableIntState) + 1);
        return Unit.INSTANCE;
    }

    private static final void AccountDetail(final String str, String str2, final String str3, Composer composer, final int i) {
        int i2;
        final String str4;
        Composer composer2;
        Composer startRestartGroup = composer.startRestartGroup(1354990323);
        ComposerKt.sourceInformation(startRestartGroup, "C(AccountDetail)N(label,value,tag)62@3329L298:AccountScreens.kt#o00eoc");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changed(str2) ? 32 : 16;
        }
        if ((i & KyberEngine.KyberPolyBytes) == 0) {
            i2 |= startRestartGroup.changed(str3) ? 256 : 128;
        }
        if (!startRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            str4 = str2;
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1354990323, i2, -1, "com.example.xie.workbench.AccountDetail (AccountScreens.kt:61)");
            }
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Arrangement.HorizontalOrVertical m1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C0747Dp.m8149constructorimpl(16.0f));
            Alignment.Vertical top = Alignment.INSTANCE.getTop();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(m1317spacedBy0680j_4, top, startRestartGroup, 54);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, fillMaxWidth$default);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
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
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1974061833, "C63@3501L10,63@3450L87,64@3599L10,64@3546L75:AccountScreens.kt#o00eoc");
            composer2 = startRestartGroup;
            LocalizedUiKt.m8673UiTextIbK3jfQ(str, RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), CloudColors.INSTANCE.m8559getMuted0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(startRestartGroup, MaterialTheme.$stable).getBodyMedium(), false, composer2, (i2 & 14) | KyberEngine.KyberPolyBytes, 0, 196600);
            str4 = str2;
            LocalizedUiKt.m8673UiTextIbK3jfQ(str4, TestTagKt.testTag(Modifier.INSTANCE, str3), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodyMedium(), false, composer2, (i2 >> 3) & 14, 0, 196604);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.AccountScreensKt$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AccountScreensKt.AccountDetail$lambda$25(str, str4, str3, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void MembershipScreen(final WorkbenchState state, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(state, "state");
        Composer startRestartGroup = composer.startRestartGroup(500174452);
        ComposerKt.sourceInformation(startRestartGroup, "C(MembershipScreen)N(state)71@3704L24,73@3778L156,74@3981L55,74@3939L97,75@4065L27,75@4041L51,76@4097L25:AccountScreens.kt#o00eoc");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(state) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(500174452, i2, -1, "com.example.xie.workbench.MembershipScreen (AccountScreens.kt:70)");
            }
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)600@27430L68:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, startRestartGroup);
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            CoroutineScope coroutineScope = (CoroutineScope) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final AuthenticationState authentication = state.getAuthentication();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -368683952, "CC(remember):AccountScreens.kt#9igjgp");
            boolean changed = startRestartGroup.changed(authentication);
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (changed || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new MembershipState(coroutineScope, new Function0() { // from class: com.example.xie.workbench.AccountScreensKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return AccountScreensKt.MembershipScreen$lambda$28$lambda$27(AuthenticationState.this);
                    }
                }, new AccountScreensKt$MembershipScreen$member$1$2(authentication, null));
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            final MembershipState membershipState = (MembershipState) rememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            String username = authentication != null ? authentication.getUsername() : null;
            Boolean valueOf = authentication != null ? Boolean.valueOf(authentication.getReady()) : null;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -368677557, "CC(remember):AccountScreens.kt#9igjgp");
            boolean changedInstance = startRestartGroup.changedInstance(authentication) | startRestartGroup.changedInstance(membershipState);
            AccountScreensKt$MembershipScreen$1$1 rememberedValue3 = startRestartGroup.rememberedValue();
            if (changedInstance || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new AccountScreensKt$MembershipScreen$1$1(authentication, membershipState, null);
                startRestartGroup.updateRememberedValue(rememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            EffectsKt.LaunchedEffect(username, valueOf, (Function2) rememberedValue3, startRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -368674897, "CC(remember):AccountScreens.kt#9igjgp");
            boolean changedInstance2 = startRestartGroup.changedInstance(membershipState);
            Object rememberedValue4 = startRestartGroup.rememberedValue();
            if (changedInstance2 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = new Function1() { // from class: com.example.xie.workbench.AccountScreensKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return AccountScreensKt.MembershipScreen$lambda$32$lambda$31(MembershipState.this, (DisposableEffectScope) obj);
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue4);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            EffectsKt.DisposableEffect(membershipState, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) rememberedValue4, startRestartGroup, 0);
            MembershipContentKt.MembershipContent(membershipState, startRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.AccountScreensKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AccountScreensKt.MembershipScreen$lambda$33(WorkbenchState.this, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final MembershipClient MembershipScreen$lambda$28$lambda$27(AuthenticationState authenticationState) {
        if (authenticationState != null) {
            return authenticationState.membershipClient$app();
        }
        throw new IllegalArgumentException("服务器配置异常，请更新应用".toString());
    }

    public static final void OperationDemoScreen(final WorkbenchState state, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(state, "state");
        Composer startRestartGroup = composer.startRestartGroup(2106084476);
        ComposerKt.sourceInformation(startRestartGroup, "C(OperationDemoScreen)N(state)81@4202L2100,81@4191L2111:AccountScreens.kt#o00eoc");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(state) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2106084476, i2, -1, "com.example.xie.workbench.OperationDemoScreen (AccountScreens.kt:80)");
            }
            ComponentsKt.m8571ScrollPageuFdPcIQ(null, 0.0f, ComposableLambdaKt.rememberComposableLambda(-1184258879, true, new Function3() { // from class: com.example.xie.workbench.AccountScreensKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return AccountScreensKt.OperationDemoScreen$lambda$59(WorkbenchState.this, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, startRestartGroup, 54), startRestartGroup, KyberEngine.KyberPolyBytes, 3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.AccountScreensKt$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AccountScreensKt.OperationDemoScreen$lambda$60(WorkbenchState.this, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit OperationDemoScreen$lambda$59$lambda$58(final WorkbenchState workbenchState, ColumnScope CloudCard, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(CloudCard, "$this$CloudCard");
        ComposerKt.sourceInformation(composer, "C83@4332L63,83@4269L126,86@4408L13,87@4497L63,87@4434L126,90@4573L13,91@4664L65,91@4599L130,94@4742L13,95@4832L64,95@4768L128,98@4909L13,99@5001L66,99@4935L132,102@5080L13,103@5177L67,103@5106L138,106@5257L13,107@5348L64,107@5283L129,110@5425L13,111@5519L68,111@5451L136,114@5600L13,115@5692L63,115@5626L129,118@5768L13,119@5863L69,119@5794L138,122@5945L13,123@6042L71,123@5971L142,126@6126L13,127@6220L66,127@6152L134:AccountScreens.kt#o00eoc");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(626362075, i, -1, "com.example.xie.workbench.OperationDemoScreen.<anonymous>.<anonymous> (AccountScreens.kt:83)");
            }
            Glyph glyph = Glyph.NOTE;
            String title = Route.NOTE_DEMO.getTitle();
            ComposerKt.sourceInformationMarkerStart(composer, 638535162, "CC(remember):AccountScreens.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(workbenchState);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.example.xie.workbench.AccountScreensKt$$ExternalSyntheticLambda16
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return AccountScreensKt.OperationDemoScreen$lambda$59$lambda$58$lambda$35$lambda$34(WorkbenchState.this);
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.SettingLink(glyph, title, null, null, true, false, (Function0) rememberedValue, composer, 24630, 44);
            ComponentsKt.FineDivider(composer, 0);
            Glyph glyph2 = Glyph.GRID;
            String title2 = Route.GRID_DEMO.getTitle();
            ComposerKt.sourceInformationMarkerStart(composer, 638540442, "CC(remember):AccountScreens.kt#9igjgp");
            boolean changedInstance2 = composer.changedInstance(workbenchState);
            Object rememberedValue2 = composer.rememberedValue();
            if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.example.xie.workbench.AccountScreensKt$$ExternalSyntheticLambda19
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return AccountScreensKt.OperationDemoScreen$lambda$59$lambda$58$lambda$37$lambda$36(WorkbenchState.this);
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.SettingLink(glyph2, title2, null, null, true, false, (Function0) rememberedValue2, composer, 24630, 44);
            ComponentsKt.FineDivider(composer, 0);
            Glyph glyph3 = Glyph.NOTE;
            String title3 = Route.LESSON_DEMO.getTitle();
            ComposerKt.sourceInformationMarkerStart(composer, 638545788, "CC(remember):AccountScreens.kt#9igjgp");
            boolean changedInstance3 = composer.changedInstance(workbenchState);
            Object rememberedValue3 = composer.rememberedValue();
            if (changedInstance3 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function0() { // from class: com.example.xie.workbench.AccountScreensKt$$ExternalSyntheticLambda20
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return AccountScreensKt.OperationDemoScreen$lambda$59$lambda$58$lambda$39$lambda$38(WorkbenchState.this);
                    }
                };
                composer.updateRememberedValue(rememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.SettingLink(glyph3, title3, null, null, true, false, (Function0) rememberedValue3, composer, 24630, 44);
            ComponentsKt.FineDivider(composer, 0);
            Glyph glyph4 = Glyph.GRID;
            String title4 = Route.TABLE_DEMO.getTitle();
            ComposerKt.sourceInformationMarkerStart(composer, 638551163, "CC(remember):AccountScreens.kt#9igjgp");
            boolean changedInstance4 = composer.changedInstance(workbenchState);
            Object rememberedValue4 = composer.rememberedValue();
            if (changedInstance4 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = new Function0() { // from class: com.example.xie.workbench.AccountScreensKt$$ExternalSyntheticLambda21
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return AccountScreensKt.OperationDemoScreen$lambda$59$lambda$58$lambda$41$lambda$40(WorkbenchState.this);
                    }
                };
                composer.updateRememberedValue(rememberedValue4);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.SettingLink(glyph4, title4, null, null, true, false, (Function0) rememberedValue4, composer, 24630, 44);
            ComponentsKt.FineDivider(composer, 0);
            Glyph glyph5 = Glyph.CAKE;
            String title5 = Route.FONDANT_DEMO.getTitle();
            ComposerKt.sourceInformationMarkerStart(composer, 638556573, "CC(remember):AccountScreens.kt#9igjgp");
            boolean changedInstance5 = composer.changedInstance(workbenchState);
            Object rememberedValue5 = composer.rememberedValue();
            if (changedInstance5 || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                rememberedValue5 = new Function0() { // from class: com.example.xie.workbench.AccountScreensKt$$ExternalSyntheticLambda22
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return AccountScreensKt.OperationDemoScreen$lambda$59$lambda$58$lambda$43$lambda$42(WorkbenchState.this);
                    }
                };
                composer.updateRememberedValue(rememberedValue5);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.SettingLink(glyph5, title5, null, null, true, false, (Function0) rememberedValue5, composer, 24630, 44);
            ComponentsKt.FineDivider(composer, 0);
            Glyph glyph6 = Glyph.SETTINGS;
            String title6 = Route.SOFTWARE_DEMO.getTitle();
            ComposerKt.sourceInformationMarkerStart(composer, 638562206, "CC(remember):AccountScreens.kt#9igjgp");
            boolean changedInstance6 = composer.changedInstance(workbenchState);
            Object rememberedValue6 = composer.rememberedValue();
            if (changedInstance6 || rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                rememberedValue6 = new Function0() { // from class: com.example.xie.workbench.AccountScreensKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return AccountScreensKt.OperationDemoScreen$lambda$59$lambda$58$lambda$45$lambda$44(WorkbenchState.this);
                    }
                };
                composer.updateRememberedValue(rememberedValue6);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.SettingLink(glyph6, title6, null, null, true, false, (Function0) rememberedValue6, composer, 24630, 44);
            ComponentsKt.FineDivider(composer, 0);
            Glyph glyph7 = Glyph.GAUGE;
            String title7 = Route.SPEED_DEMO.getTitle();
            ComposerKt.sourceInformationMarkerStart(composer, 638567675, "CC(remember):AccountScreens.kt#9igjgp");
            boolean changedInstance7 = composer.changedInstance(workbenchState);
            Object rememberedValue7 = composer.rememberedValue();
            if (changedInstance7 || rememberedValue7 == Composer.INSTANCE.getEmpty()) {
                rememberedValue7 = new Function0() { // from class: com.example.xie.workbench.AccountScreensKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return AccountScreensKt.OperationDemoScreen$lambda$59$lambda$58$lambda$47$lambda$46(WorkbenchState.this);
                    }
                };
                composer.updateRememberedValue(rememberedValue7);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.SettingLink(glyph7, title7, null, null, true, false, (Function0) rememberedValue7, composer, 24630, 44);
            ComponentsKt.FineDivider(composer, 0);
            Glyph glyph8 = Glyph.TYPE;
            String title8 = Route.CHARACTER_DEMO.getTitle();
            ComposerKt.sourceInformationMarkerStart(composer, 638573151, "CC(remember):AccountScreens.kt#9igjgp");
            boolean changedInstance8 = composer.changedInstance(workbenchState);
            Object rememberedValue8 = composer.rememberedValue();
            if (changedInstance8 || rememberedValue8 == Composer.INSTANCE.getEmpty()) {
                rememberedValue8 = new Function0() { // from class: com.example.xie.workbench.AccountScreensKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return AccountScreensKt.OperationDemoScreen$lambda$59$lambda$58$lambda$49$lambda$48(WorkbenchState.this);
                    }
                };
                composer.updateRememberedValue(rememberedValue8);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.SettingLink(glyph8, title8, null, null, true, false, (Function0) rememberedValue8, composer, 24630, 44);
            ComponentsKt.FineDivider(composer, 0);
            Glyph glyph9 = Glyph.SLIDERS;
            String title9 = Route.MODE_DEMO.getTitle();
            ComposerKt.sourceInformationMarkerStart(composer, 638578682, "CC(remember):AccountScreens.kt#9igjgp");
            boolean changedInstance9 = composer.changedInstance(workbenchState);
            Object rememberedValue9 = composer.rememberedValue();
            if (changedInstance9 || rememberedValue9 == Composer.INSTANCE.getEmpty()) {
                rememberedValue9 = new Function0() { // from class: com.example.xie.workbench.AccountScreensKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return AccountScreensKt.OperationDemoScreen$lambda$59$lambda$58$lambda$51$lambda$50(WorkbenchState.this);
                    }
                };
                composer.updateRememberedValue(rememberedValue9);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.SettingLink(glyph9, title9, null, null, true, false, (Function0) rememberedValue9, composer, 24630, 44);
            ComponentsKt.FineDivider(composer, 0);
            Glyph glyph10 = Glyph.AXES;
            String title10 = Route.COORDINATE_DEMO.getTitle();
            ComposerKt.sourceInformationMarkerStart(composer, 638584160, "CC(remember):AccountScreens.kt#9igjgp");
            boolean changedInstance10 = composer.changedInstance(workbenchState);
            Object rememberedValue10 = composer.rememberedValue();
            if (changedInstance10 || rememberedValue10 == Composer.INSTANCE.getEmpty()) {
                rememberedValue10 = new Function0() { // from class: com.example.xie.workbench.AccountScreensKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return AccountScreensKt.OperationDemoScreen$lambda$59$lambda$58$lambda$53$lambda$52(WorkbenchState.this);
                    }
                };
                composer.updateRememberedValue(rememberedValue10);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.SettingLink(glyph10, title10, null, null, true, false, (Function0) rememberedValue10, composer, 24630, 44);
            ComponentsKt.FineDivider(composer, 0);
            Glyph glyph11 = Glyph.FONT;
            String title11 = Route.FONT_MANAGER_DEMO.getTitle();
            ComposerKt.sourceInformationMarkerStart(composer, 638589890, "CC(remember):AccountScreens.kt#9igjgp");
            boolean changedInstance11 = composer.changedInstance(workbenchState);
            Object rememberedValue11 = composer.rememberedValue();
            if (changedInstance11 || rememberedValue11 == Composer.INSTANCE.getEmpty()) {
                rememberedValue11 = new Function0() { // from class: com.example.xie.workbench.AccountScreensKt$$ExternalSyntheticLambda17
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return AccountScreensKt.OperationDemoScreen$lambda$59$lambda$58$lambda$55$lambda$54(WorkbenchState.this);
                    }
                };
                composer.updateRememberedValue(rememberedValue11);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.SettingLink(glyph11, title11, null, null, true, false, (Function0) rememberedValue11, composer, 24630, 44);
            ComponentsKt.FineDivider(composer, 0);
            Glyph glyph12 = Glyph.DEVICE;
            String title12 = Route.MACHINE_DEMO.getTitle();
            ComposerKt.sourceInformationMarkerStart(composer, 638595581, "CC(remember):AccountScreens.kt#9igjgp");
            boolean changedInstance12 = composer.changedInstance(workbenchState);
            Object rememberedValue12 = composer.rememberedValue();
            if (changedInstance12 || rememberedValue12 == Composer.INSTANCE.getEmpty()) {
                rememberedValue12 = new Function0() { // from class: com.example.xie.workbench.AccountScreensKt$$ExternalSyntheticLambda18
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return AccountScreensKt.OperationDemoScreen$lambda$59$lambda$58$lambda$57$lambda$56(WorkbenchState.this);
                    }
                };
                composer.updateRememberedValue(rememberedValue12);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.SettingLink(glyph12, title12, null, null, true, false, (Function0) rememberedValue12, composer, 24630, 44);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit OperationDemoScreen$lambda$59$lambda$58$lambda$35$lambda$34(WorkbenchState workbenchState) {
        workbenchState.navigate(Route.NOTE_DEMO);
        return Unit.INSTANCE;
    }

    static final Unit OperationDemoScreen$lambda$59$lambda$58$lambda$37$lambda$36(WorkbenchState workbenchState) {
        workbenchState.navigate(Route.GRID_DEMO);
        return Unit.INSTANCE;
    }

    static final Unit OperationDemoScreen$lambda$59$lambda$58$lambda$39$lambda$38(WorkbenchState workbenchState) {
        workbenchState.navigate(Route.LESSON_DEMO);
        return Unit.INSTANCE;
    }

    static final Unit OperationDemoScreen$lambda$59$lambda$58$lambda$41$lambda$40(WorkbenchState workbenchState) {
        workbenchState.navigate(Route.TABLE_DEMO);
        return Unit.INSTANCE;
    }

    static final Unit OperationDemoScreen$lambda$59$lambda$58$lambda$43$lambda$42(WorkbenchState workbenchState) {
        workbenchState.navigate(Route.FONDANT_DEMO);
        return Unit.INSTANCE;
    }

    static final Unit OperationDemoScreen$lambda$59$lambda$58$lambda$45$lambda$44(WorkbenchState workbenchState) {
        workbenchState.navigate(Route.SOFTWARE_DEMO);
        return Unit.INSTANCE;
    }

    static final Unit OperationDemoScreen$lambda$59$lambda$58$lambda$47$lambda$46(WorkbenchState workbenchState) {
        workbenchState.navigate(Route.SPEED_DEMO);
        return Unit.INSTANCE;
    }

    static final Unit OperationDemoScreen$lambda$59$lambda$58$lambda$49$lambda$48(WorkbenchState workbenchState) {
        workbenchState.navigate(Route.CHARACTER_DEMO);
        return Unit.INSTANCE;
    }

    static final Unit OperationDemoScreen$lambda$59$lambda$58$lambda$51$lambda$50(WorkbenchState workbenchState) {
        workbenchState.navigate(Route.MODE_DEMO);
        return Unit.INSTANCE;
    }

    static final Unit OperationDemoScreen$lambda$59$lambda$58$lambda$53$lambda$52(WorkbenchState workbenchState) {
        workbenchState.navigate(Route.COORDINATE_DEMO);
        return Unit.INSTANCE;
    }

    static final Unit OperationDemoScreen$lambda$59$lambda$58$lambda$55$lambda$54(WorkbenchState workbenchState) {
        workbenchState.navigate(Route.FONT_MANAGER_DEMO);
        return Unit.INSTANCE;
    }

    static final Unit OperationDemoScreen$lambda$59$lambda$58$lambda$57$lambda$56(WorkbenchState workbenchState) {
        workbenchState.navigate(Route.MACHINE_DEMO);
        return Unit.INSTANCE;
    }

    static final DisposableEffectResult MembershipScreen$lambda$32$lambda$31(final MembershipState membershipState, DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        return new DisposableEffectResult() { // from class: com.example.xie.workbench.AccountScreensKt$MembershipScreen$lambda$32$lambda$31$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
                MembershipState.this.close();
            }
        };
    }

    static final Unit OperationDemoScreen$lambda$59(final WorkbenchState workbenchState, ColumnScope ScrollPage, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(ScrollPage, "$this$ScrollPage");
        ComposerKt.sourceInformation(composer, "C82@4255L2041,82@4212L2084:AccountScreens.kt#o00eoc");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1184258879, i, -1, "com.example.xie.workbench.OperationDemoScreen.<anonymous> (AccountScreens.kt:82)");
            }
            ComponentsKt.m8569CloudCard3Q90X8A(null, 0L, C0747Dp.m8149constructorimpl(0.0f), C0747Dp.m8149constructorimpl(12.0f), ComposableLambdaKt.rememberComposableLambda(626362075, true, new Function3() { // from class: com.example.xie.workbench.AccountScreensKt$$ExternalSyntheticLambda14
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return AccountScreensKt.OperationDemoScreen$lambda$59$lambda$58(WorkbenchState.this, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer, 54), composer, 28032, 3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
