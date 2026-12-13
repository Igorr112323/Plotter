package com.example.xie.workbench;

import android.os.SystemClock;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.p000ui.Alignment;
import androidx.compose.p000ui.ComposedModifierKt;
import androidx.compose.p000ui.Modifier;
import androidx.compose.p000ui.layout.MeasurePolicy;
import androidx.compose.p000ui.node.ComposeUiNode;
import androidx.compose.p000ui.platform.TestTagKt;
import androidx.compose.p000ui.text.style.TextAlign;
import androidx.compose.p000ui.unit.C0747Dp;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableLongState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.Updater;
import com.example.xie.p003ui.theme.CloudColors;
import com.example.xie.workbench.auth.AppUpdate;
import com.example.xie.workbench.localization.LocalizedUiKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.bouncycastle.jcajce.util.AnnotatedPrivateKey;
import org.bouncycastle.pqc.crypto.crystals.kyber.KyberEngine;

/* compiled from: VersionDialog.kt */
@Metadata(m443d1 = {"\u0000H\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\u001a\u0099\u0001\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\u001e\u0010\u0004\u001a\u001a\b\u0001\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00052\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\u000528\b\u0002\u0010\u000b\u001a2\b\u0001\u0012\u0004\u0012\u00020\u0007\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\f2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003H\u0001¢\u0006\u0002\u0010\u000e\u001a?\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\n2\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00152\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003H\u0003¢\u0006\u0002\u0010\u0017¨\u0006\u0018²\u0006\n\u0010\u0019\u001a\u00020\u0015X\u008a\u008e\u0002²\u0006\f\u0010\u001a\u001a\u0004\u0018\u00010\u0007X\u008a\u008e\u0002²\u0006\f\u0010\u001b\u001a\u0004\u0018\u00010\nX\u008a\u008e\u0002²\u0006\n\u0010\u001c\u001a\u00020\u0015X\u008a\u008e\u0002²\u0006\n\u0010\u001d\u001a\u00020\u001eX\u008a\u008e\u0002²\u0006\n\u0010\u001f\u001a\u00020 X\u008a\u008e\u0002²\u0006\n\u0010!\u001a\u00020\u0015X\u008a\u008e\u0002"}, m444d2 = {"VersionDialog", "", "onDismiss", "Lkotlin/Function0;", "check", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "Lcom/example/xie/workbench/auth/AppUpdate;", "", "onUpgrade", "", "prepare", "Lkotlin/Function3;", "onDiagnostics", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "VersionAction", AnnotatedPrivateKey.LABEL, "tag", "modifier", "Landroidx/compose/ui/Modifier;", "enabled", "", "onClick", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "app", "busy", "update", "message", "failed", "versionClicks", "", "lastVersionClick", "", "diagnosticsMessage"}, m445k = 2, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class VersionDialogKt {
    static final Unit VersionAction$lambda$38(String str, String str2, Modifier modifier, boolean z, Function0 function0, int i, int i2, Composer composer, int i3) {
        VersionAction(str, str2, modifier, z, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit VersionDialog$lambda$36(Function0 function0, Function1 function1, Function1 function12, Function3 function3, Function0 function02, int i, int i2, Composer composer, int i3) {
        VersionDialog(function0, function1, function12, function3, function02, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:79:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void VersionDialog(final kotlin.jvm.functions.Function0<kotlin.Unit> r27, final kotlin.jvm.functions.Function1<? super kotlin.coroutines.Continuation<? super com.example.xie.workbench.auth.AppUpdate>, ? extends java.lang.Object> r28, final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r29, kotlin.jvm.functions.Function3<? super com.example.xie.workbench.auth.AppUpdate, ? super kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit>, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r30, kotlin.jvm.functions.Function0<kotlin.Unit> r31, androidx.compose.runtime.Composer r32, final int r33, final int r34) {
        /*
            Method dump skipped, instructions count: 664
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.VersionDialogKt.VersionDialog(kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function0, androidx.compose.runtime.Composer, int, int):void");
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
            Modifier verticalScroll$default = ScrollKt.verticalScroll$default(SizeKt.m1481heightInVpY3zN4$default(Modifier.INSTANCE, 0.0f, C0747Dp.m8149constructorimpl(300.0f), 1, null), ScrollKt.rememberScrollState(0, composer, 0, 1), false, null, false, 14, null);
            Arrangement.HorizontalOrVertical m1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C0747Dp.m8149constructorimpl(12.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(m1317spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer, 6);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, verticalScroll$default);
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
            ComposerKt.sourceInformationMarkerStart(composer, -1964005613, "C42@2068L10,41@1955L150,43@2208L414,43@2122L515:VersionDialog.kt#o00eoc");
            LocalizedUiKt.m8673UiTextIbK3jfQ("ICP备案号：浙ICP备2025217758号-3A", SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), CloudColors.INSTANCE.m8559getMuted0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodySmall(), false, composer, 438, 12582912, 65528);
            Modifier testTag = TestTagKt.testTag(Modifier.INSTANCE, "current_version");
            ComposerKt.sourceInformationMarkerStart(composer, -201895000, "CC(remember):VersionDialog.kt#9igjgp");
            boolean changed = composer.changed(function0);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.example.xie.workbench.VersionDialogKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return VersionDialogKt.VersionDialog$lambda$35$lambda$34$lambda$31$lambda$30(Function0.this, mutableLongState, mutableIntState, mutableState);
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            LocalizedUiKt.m8673UiTextIbK3jfQ("当前版本 1.0.34", ClickableKt.m928clickableoSLSa3U$default(testTag, false, null, null, null, (Function0) rememberedValue, 15, null), CloudColors.INSTANCE.m8559getMuted0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composer, KyberEngine.KyberPolyBytes, 0, 262136);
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
            AppUpdate VersionDialog$lambda$6 = VersionDialog$lambda$6(mutableState2);
            if (VersionDialog$lambda$6 == null) {
                composer2.startReplaceGroup(-1963214495);
            } else {
                composer2.startReplaceGroup(-1963214494);
                ComposerKt.sourceInformation(composer2, "*55@2870L10,55@2819L73");
                LocalizedUiKt.m8673UiTextIbK3jfQ("最新版本 " + VersionDialog$lambda$6.getVersion(), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getTitleSmall(), false, composer, 0, 0, 196606);
                composer2 = composer;
                if (StringsKt.isBlank(VersionDialog$lambda$6.getNotes())) {
                    composer2.startReplaceGroup(-820764365);
                } else {
                    composer2.startReplaceGroup(943449298);
                    ComposerKt.sourceInformation(composer2, "56@2943L35");
                    LocalizedUiKt.m8673UiTextIbK3jfQ(VersionDialog$lambda$6.getNotes(), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composer, 0, 12582912, 131070);
                    composer2 = composer;
                }
                composer2.endReplaceGroup();
            }
            composer2.endReplaceGroup();
            String VersionDialog$lambda$9 = VersionDialog$lambda$9(mutableState3);
            if (VersionDialog$lambda$9 == null) {
                composer2.startReplaceGroup(-1962980228);
                composer2.endReplaceGroup();
            } else {
                composer2.startReplaceGroup(-1962980227);
                ComposerKt.sourceInformation(composer2, "*58@3028L83");
                LocalizedUiKt.m8673UiTextIbK3jfQ(VersionDialog$lambda$9, TestTagKt.testTag(Modifier.INSTANCE, "update_message"), VersionDialog$lambda$12(mutableState4) ? CloudColors.INSTANCE.m8565getRed0d7_KjU() : CloudColors.INSTANCE.m8552getBlueStrong0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composer, 48, 0, 262136);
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
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long VersionDialog$lambda$18 = elapsedRealtime - VersionDialog$lambda$18(mutableLongState);
        mutableIntState.setIntValue((0 > VersionDialog$lambda$18 || VersionDialog$lambda$18 >= 1501) ? 1 : VersionDialog$lambda$15(mutableIntState) + 1);
        mutableLongState.setLongValue(elapsedRealtime);
        if (VersionDialog$lambda$15(mutableIntState) == 5) {
            mutableIntState.setIntValue(0);
            function0.invoke();
            VersionDialog$lambda$22(mutableState, true);
        }
        return Unit.INSTANCE;
    }

    static final Unit VersionDialog$lambda$28(final Function3 function3, final Function1 function1, final CoroutineScope coroutineScope, final Function1 function12, Function0 function0, final MutableState mutableState, final MutableState mutableState2, final MutableState mutableState3, final MutableState mutableState4, Composer composer, int i) {
        RowScopeInstance rowScopeInstance;
        ComposerKt.sourceInformation(composer, "C62@3175L2453:VersionDialog.kt#o00eoc");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-819616465, i, -1, "com.example.xie.workbench.VersionDialog.<anonymous> (VersionDialog.kt:62)");
            }
            Modifier testTag = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "version_actions");
            Arrangement.Horizontal m1318spacedByD5KLDUw = Arrangement.INSTANCE.m1318spacedByD5KLDUw(C0747Dp.m8149constructorimpl(8.0f), Alignment.INSTANCE.getEnd());
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(m1318spacedByD5KLDUw, centerVertically, composer, 54);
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
            Updater.m4644setimpl(m4636constructorimpl, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(m4636constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(m4636constructorimpl, Integer.valueOf(hashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(m4636constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(m4636constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 1519627537, "C97@5492L118:VersionDialog.kt#o00eoc");
            if (VersionDialog$lambda$6(mutableState) != null) {
                composer.startReplaceGroup(-1059359156);
                ComposerKt.sourceInformation(composer, "65@3499L873,65@3419L953");
                String str = VersionDialog$lambda$3(mutableState2) ? "正在更新…" : "立即升级";
                rowScopeInstance = rowScopeInstance2;
                Modifier weight$default = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
                boolean z = !VersionDialog$lambda$3(mutableState2);
                ComposerKt.sourceInformationMarkerStart(composer, -1059356676, "CC(remember):VersionDialog.kt#9igjgp");
                boolean changedInstance = composer.changedInstance(function3) | composer.changed(function1) | composer.changedInstance(coroutineScope);
                Object rememberedValue = composer.rememberedValue();
                if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    Function0 function02 = new Function0() { // from class: com.example.xie.workbench.VersionDialogKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return VersionDialogKt.VersionDialog$lambda$28$lambda$27$lambda$24$lambda$23(Function3.this, function1, coroutineScope, mutableState2, mutableState, mutableState3, mutableState4);
                        }
                    };
                    composer.updateRememberedValue(function02);
                    rememberedValue = function02;
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                VersionAction(str, "update_now", weight$default, z, (Function0) rememberedValue, composer, 48, 0);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-1059327708);
                ComposerKt.sourceInformation(composer, "80@4486L985,80@4398L1073");
                String str2 = VersionDialog$lambda$3(mutableState2) ? "检测中…" : "检测新版本";
                Modifier weight$default2 = RowScope.weight$default(rowScopeInstance2, Modifier.INSTANCE, 1.8f, false, 2, null);
                rowScopeInstance = rowScopeInstance2;
                boolean z2 = !VersionDialog$lambda$3(mutableState2);
                ComposerKt.sourceInformationMarkerStart(composer, -1059324980, "CC(remember):VersionDialog.kt#9igjgp");
                boolean changedInstance2 = composer.changedInstance(coroutineScope) | composer.changedInstance(function12);
                Object rememberedValue2 = composer.rememberedValue();
                if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    Function0 function03 = new Function0() { // from class: com.example.xie.workbench.VersionDialogKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return VersionDialogKt.VersionDialog$lambda$28$lambda$27$lambda$26$lambda$25(CoroutineScope.this, mutableState2, mutableState4, mutableState3, function12, mutableState);
                        }
                    };
                    composer.updateRememberedValue(function03);
                    rememberedValue2 = function03;
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                VersionAction(str2, "check_app_update", weight$default2, z2, (Function0) rememberedValue2, composer, 48, 0);
                composer.endReplaceGroup();
            }
            VersionAction(VersionDialog$lambda$3(mutableState2) ? "取消更新" : VersionDialog$lambda$6(mutableState) == null ? "关闭" : "暂不升级", "close_version", RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), false, function0, composer, 48, 8);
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
                    AppUpdate VersionDialog$lambda$6 = VersionDialog$lambda$6(mutableState2);
                    Intrinsics.checkNotNull(VersionDialog$lambda$6);
                    function1.invoke(VersionDialog$lambda$6.getDownloadUrl());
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

    /* JADX WARN: Removed duplicated region for block: B:20:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:49:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0058  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final void VersionAction(final java.lang.String r20, final java.lang.String r21, androidx.compose.p000ui.Modifier r22, boolean r23, final kotlin.jvm.functions.Function0<kotlin.Unit> r24, androidx.compose.runtime.Composer r25, final int r26, final int r27) {
        /*
            Method dump skipped, instructions count: 290
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.VersionDialogKt.VersionAction(java.lang.String, java.lang.String, androidx.compose.ui.Modifier, boolean, kotlin.jvm.functions.Function0, androidx.compose.runtime.Composer, int, int):void");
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
