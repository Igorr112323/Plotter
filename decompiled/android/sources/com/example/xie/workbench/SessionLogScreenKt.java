package com.example.xie.workbench;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.view.View;
import androidx.compose.foundation.ScrollKt;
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
import androidx.compose.material3.ChipKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.p000ui.Alignment;
import androidx.compose.p000ui.ComposedModifierKt;
import androidx.compose.p000ui.Modifier;
import androidx.compose.p000ui.graphics.ColorKt;
import androidx.compose.p000ui.layout.MeasurePolicy;
import androidx.compose.p000ui.node.ComposeUiNode;
import androidx.compose.p000ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p000ui.platform.TestTagKt;
import androidx.compose.p000ui.unit.C1364Dp;
import androidx.compose.p000ui.viewinterop.AndroidView_androidKt;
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
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import org.bouncycastle.pqc.crypto.crystals.kyber.KyberEngine;
import org.opencv.videoio.Videoio;

/* JADX INFO: compiled from: SessionLogScreen.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\"\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0015\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0007¢\u0006\u0002\u0010\u0004¨\u0006\u0005²\u0006\n\u0010\u0006\u001a\u00020\u0007X\u008a\u008e\u0002²\u0006\n\u0010\b\u001a\u00020\tX\u008a\u008e\u0002²\u0006\n\u0010\n\u001a\u00020\u000bX\u008a\u008e\u0002²\u0006\f\u0010\f\u001a\u0004\u0018\u00010\tX\u008a\u008e\u0002"}, m444d2 = {"SessionLogScreen", "", "state", "Lcom/example/xie/workbench/WorkbenchState;", "(Lcom/example/xie/workbench/WorkbenchState;Landroidx/compose/runtime/Composer;I)V", "app", "showDetails", "", "selected", "", "snapshot", "Lcom/example/xie/workbench/SessionLogSnapshot;", "feedback"}, m445k = 2, m446mv = {2, 2, 0}, m448xi = 48)
public final class SessionLogScreenKt {
    static final Unit SessionLogScreen$lambda$35(WorkbenchState workbenchState, int i, Composer composer, int i2) {
        SessionLogScreen(workbenchState, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void SessionLogScreen(final WorkbenchState state, Composer composer, final int i) {
        int i2;
        final WorkbenchState workbenchState;
        Composer composer2;
        MutableState mutableState;
        Continuation continuation;
        final MutableState mutableState2;
        final SessionLogChannel sessionLogChannel;
        SessionLogScreenKt$SessionLogScreen$1$1 sessionLogScreenKt$SessionLogScreen$1$1;
        String str;
        MutableState mutableState3;
        String str2;
        String str3;
        String str4;
        Context context;
        int i3;
        final MutableState mutableState4;
        float f;
        String str5;
        String str6;
        Composer composer3;
        SessionLog sessionLog;
        MutableState mutableState5;
        Intrinsics.checkNotNullParameter(state, "state");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1275265412);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(SessionLogScreen)N(state)28@1099L7,29@1136L7,31@1198L71,32@1307L53,32@1290L70,34@1486L90,35@1597L51,36@1695L428,36@1653L470,47@2153L58,47@2128L83,48@2216L2410:SessionLogScreen.kt#o00eoc");
        if ((i & 6) == 0) {
            i2 = i | (composerStartRestartGroup.changedInstance(state) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1275265412, i2, -1, "com.example.xie.workbench.SessionLogScreen (SessionLogScreen.kt:27)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Context context2 = (Context) objConsume;
            ProvidableCompositionLocal<View> localView = AndroidCompositionLocals_androidKt.getLocalView();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = composerStartRestartGroup.consume(localView);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            View view = (View) objConsume2;
            final SessionLog sessionLog2 = state.getSessionLog();
            String str7 = "CC(remember):SessionLogScreen.kt#9igjgp";
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1464375485, "CC(remember):SessionLogScreen.kt#9igjgp");
            boolean zChanged = composerStartRestartGroup.changed(sessionLog2);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(sessionLog2.activeDiagnosticSession$app() != null), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            MutableState mutableState6 = (MutableState) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Object[] objArr = new Object[0];
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1464372015, "CC(remember):SessionLogScreen.kt#9igjgp");
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.example.xie.workbench.SessionLogScreenKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("OPERATIONS", null, 2, null);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final MutableState mutableState7 = (MutableState) RememberSaveableKt.rememberSaveable(objArr, (Function0) objRememberedValue2, composerStartRestartGroup, 48);
            SessionLogChannel sessionLogChannelValueOf = SessionLogScreen$lambda$1(mutableState6) ? SessionLogChannel.valueOf(SessionLogScreen$lambda$5(mutableState7)) : SessionLogChannel.OPERATIONS;
            SessionLog sessionLog3 = state.getSessionLog();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1464366250, "CC(remember):SessionLogScreen.kt#9igjgp");
            SessionLogChannel sessionLogChannel2 = sessionLogChannelValueOf;
            boolean zChanged2 = composerStartRestartGroup.changed(sessionLog3) | composerStartRestartGroup.changed(sessionLogChannel2.ordinal());
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChanged2 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(state.getSessionLog().snapshot(sessionLogChannelValueOf), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            MutableState mutableState8 = (MutableState) objRememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1464362737, "CC(remember):SessionLogScreen.kt#9igjgp");
            boolean zChanged3 = composerStartRestartGroup.changed(sessionLogChannel2.ordinal());
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (zChanged3 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            MutableState mutableState9 = (MutableState) objRememberedValue4;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            SessionLog sessionLog4 = state.getSessionLog();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1464359224, "CC(remember):SessionLogScreen.kt#9igjgp");
            boolean zChanged4 = composerStartRestartGroup.changed(mutableState6) | composerStartRestartGroup.changedInstance(sessionLog2) | composerStartRestartGroup.changed(mutableState7) | composerStartRestartGroup.changedInstance(view) | composerStartRestartGroup.changedInstance(state) | composerStartRestartGroup.changed(sessionLogChannel2.ordinal()) | composerStartRestartGroup.changed(mutableState8);
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (zChanged4 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                mutableState = mutableState6;
                SessionLogChannel sessionLogChannel3 = sessionLogChannelValueOf;
                continuation = null;
                SessionLogScreenKt$SessionLogScreen$1$1 sessionLogScreenKt$SessionLogScreen$1$2 = new SessionLogScreenKt$SessionLogScreen$1$1(sessionLog2, view, state, sessionLogChannel3, mutableState, mutableState7, mutableState8, null);
                mutableState2 = mutableState8;
                sessionLogChannel = sessionLogChannel3;
                sessionLogScreenKt$SessionLogScreen$1$1 = sessionLogScreenKt$SessionLogScreen$1$2;
                composerStartRestartGroup.updateRememberedValue(sessionLogScreenKt$SessionLogScreen$1$1);
            } else {
                mutableState2 = mutableState8;
                mutableState = mutableState6;
                sessionLogScreenKt$SessionLogScreen$1$1 = objRememberedValue5;
                continuation = null;
                sessionLogChannel = sessionLogChannelValueOf;
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            EffectsKt.LaunchedEffect(sessionLog4, sessionLogChannel, (Function2) sessionLogScreenKt$SessionLogScreen$1$1, composerStartRestartGroup, 0);
            String strSessionLogScreen$lambda$11 = SessionLogScreen$lambda$11(mutableState9);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1464344938, "CC(remember):SessionLogScreen.kt#9igjgp");
            boolean zChanged5 = composerStartRestartGroup.changed(mutableState9);
            SessionLogScreenKt$SessionLogScreen$2$1 sessionLogScreenKt$SessionLogScreen$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged5 || sessionLogScreenKt$SessionLogScreen$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                sessionLogScreenKt$SessionLogScreen$2$1RememberedValue = new SessionLogScreenKt$SessionLogScreen$2$1(mutableState9, continuation);
                composerStartRestartGroup.updateRememberedValue(sessionLogScreenKt$SessionLogScreen$2$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            EffectsKt.LaunchedEffect(strSessionLogScreen$lambda$11, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) sessionLogScreenKt$SessionLogScreen$2$1RememberedValue, composerStartRestartGroup, 0);
            Modifier modifierM1451paddingqDBjuR0$default = PaddingKt.m1451paddingqDBjuR0$default(PaddingKt.m1449paddingVpY3zN4$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, continuation), C1364Dp.m8149constructorimpl(18.0f), 0.0f, 2, continuation), 0.0f, C1364Dp.m8149constructorimpl(8.0f), 0.0f, C1364Dp.m8149constructorimpl(12.0f), 5, null);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(8.0f));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_4, Alignment.INSTANCE.getStart(), composerStartRestartGroup, 6);
            MutableState mutableState10 = mutableState;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1451paddingqDBjuR0$default);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            String str8 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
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
            Updater.m4644setimpl(composerM4636constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(composerM4636constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(composerM4636constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(composerM4636constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(composerM4636constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1991601808, "C56@2879L10,56@2837L80,57@2944L21,59@3007L387,68@3533L1087:SessionLogScreen.kt#o00eoc");
            String str9 = "C101@5233L9:Row.kt#2w3rfo";
            if (SessionLogScreen$lambda$1(mutableState10)) {
                composerStartRestartGroup.startReplaceGroup(-1449719806);
                ComposerKt.sourceInformation(composerStartRestartGroup, "50@2441L21,50@2396L432");
                MutableState mutableState11 = mutableState9;
                Modifier modifierHorizontalScroll$default = ScrollKt.horizontalScroll$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1), false, null, false, 14, null);
                Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_5 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(8.0f));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_5, Alignment.INSTANCE.getTop(), composerStartRestartGroup, 6);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierHorizontalScroll$default);
                Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                String str10 = "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo";
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor2);
                } else {
                    composerStartRestartGroup.useNode();
                }
                Composer composerM4636constructorimpl2 = Updater.m4636constructorimpl(composerStartRestartGroup);
                Updater.m4644setimpl(composerM4636constructorimpl2, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4644setimpl(composerM4636constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4640initimpl(composerM4636constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4642reconcileimpl(composerM4636constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4644setimpl(composerM4636constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                char c = 55029;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1156016755, "C:SessionLogScreen.kt#o00eoc");
                composerStartRestartGroup.startReplaceGroup(1145670326);
                ComposerKt.sourceInformation(composerStartRestartGroup, "*52@2644L26,53@2700L22,52@2593L211");
                Iterator<SessionLogChannel> it = SessionLogChannel.getEntries().iterator();
                while (it.hasNext()) {
                    final SessionLogChannel next = it.next();
                    boolean z = sessionLogChannel == next;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -639964951, str7);
                    boolean zChanged6 = composerStartRestartGroup.changed(next.ordinal()) | composerStartRestartGroup.changed(mutableState7);
                    Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                    if (zChanged6 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue6 = new Function0() { // from class: com.example.xie.workbench.SessionLogScreenKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return SessionLogScreenKt.m211x5a323ff0(next, mutableState7);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    Composer composer4 = composerStartRestartGroup;
                    ChipKt.FilterChip(z, (Function0) objRememberedValue6, ComposableLambdaKt.rememberComposableLambda(-1710938910, true, new Function2() { // from class: com.example.xie.workbench.SessionLogScreenKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return SessionLogScreenKt.SessionLogScreen$lambda$34$lambda$19$lambda$18$lambda$17(next, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), TestTagKt.testTag(SizeKt.m1481heightInVpY3zN4$default(Modifier.INSTANCE, C1364Dp.m8149constructorimpl(48.0f), 0.0f, 2, null), "log_channel_" + next.name()), false, null, null, null, null, null, null, null, composer4, KyberEngine.KyberPolyBytes, 0, 4080);
                    mutableState11 = mutableState11;
                    context2 = context2;
                    c = 55029;
                    str10 = str10;
                    str8 = str8;
                    composerStartRestartGroup = composer4;
                    it = it;
                    mutableState7 = mutableState7;
                    str9 = str9;
                    str7 = str7;
                }
                str = str9;
                str3 = str8;
                str4 = str7;
                context = context2;
                str2 = str10;
                mutableState3 = mutableState11;
                i3 = 0;
                composerStartRestartGroup.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            } else {
                str = "C101@5233L9:Row.kt#2w3rfo";
                mutableState3 = mutableState9;
                str2 = "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo";
                str3 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                str4 = "CC(remember):SessionLogScreen.kt#9igjgp";
                context = context2;
                i3 = 0;
                composerStartRestartGroup.startReplaceGroup(-1994032240);
            }
            composerStartRestartGroup.endReplaceGroup();
            Composer composer5 = composerStartRestartGroup;
            LocalizedUiKt.m8673UiTextIbK3jfQ("仅本次运行，重启后清空", null, CloudColors.INSTANCE.m8559getMuted0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, MaterialTheme.$stable).getBodySmall(), false, composer5, 390, 0, 196602);
            final String strUiText = LocalizedUiKt.uiText(sessionLogChannel.getLabel(), composer5, i3);
            final int iM5420toArgb8_81llA = ColorKt.m5420toArgb8_81llA(CloudColors.INSTANCE.m8557getInk0d7_KjU());
            Modifier modifierTestTag = TestTagKt.testTag(SizeKt.fillMaxWidth$default(ColumnScope.weight$default(columnScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, 1, null), "session_log_list");
            ComposerKt.sourceInformationMarkerStart(composer5, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composer5, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer5, 0));
            CompositionLocalMap currentCompositionLocalMap3 = composer5.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer5, modifierTestTag);
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            final Context context3 = context;
            ComposerKt.sourceInformationMarkerStart(composer5, -553112988, str3);
            if (!(composer5.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer5.startReusableNode();
            if (composer5.getInserting()) {
                composer5.createNode(constructor3);
            } else {
                composer5.useNode();
            }
            Composer composerM4636constructorimpl3 = Updater.m4636constructorimpl(composer5);
            Updater.m4644setimpl(composerM4636constructorimpl3, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(composerM4636constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(composerM4636constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(composerM4636constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(composerM4636constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer5, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer5, -375196156, "C60@3111L19,61@3220L163,60@3089L295:SessionLogScreen.kt#o00eoc");
            String str11 = str4;
            ComposerKt.sourceInformationMarkerStart(composer5, 957728651, str11);
            Object objRememberedValue7 = composer5.rememberedValue();
            if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue7 = new Function1() { // from class: com.example.xie.workbench.SessionLogScreenKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SessionLogScreenKt.SessionLogScreen$lambda$34$lambda$24$lambda$21$lambda$20((Context) obj);
                    }
                };
                composer5.updateRememberedValue(objRememberedValue7);
            }
            Function1 function1 = (Function1) objRememberedValue7;
            ComposerKt.sourceInformationMarkerEnd(composer5);
            Modifier modifierTestTag2 = TestTagKt.testTag(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), "session_log_text");
            ComposerKt.sourceInformationMarkerStart(composer5, 957732283, str11);
            boolean zChanged7 = composer5.changed(strUiText) | composer5.changed(sessionLogChannel2.ordinal()) | composer5.changed(mutableState2);
            Object objRememberedValue8 = composer5.rememberedValue();
            if (zChanged7 || objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue8 = new Function1() { // from class: com.example.xie.workbench.SessionLogScreenKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SessionLogScreenKt.SessionLogScreen$lambda$34$lambda$24$lambda$23$lambda$22(iM5420toArgb8_81llA, strUiText, sessionLogChannel, mutableState2, (LogTextView) obj);
                    }
                };
                composer5.updateRememberedValue(objRememberedValue8);
            }
            ComposerKt.sourceInformationMarkerEnd(composer5);
            String str12 = str3;
            MutableState mutableState12 = mutableState3;
            String str13 = str2;
            MutableState mutableState13 = mutableState2;
            AndroidView_androidKt.AndroidView(function1, modifierTestTag2, (Function1) objRememberedValue8, composer5, 54, 0);
            ComposerKt.sourceInformationMarkerEnd(composer5);
            ComposerKt.sourceInformationMarkerEnd(composer5);
            composer5.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer5);
            ComposerKt.sourceInformationMarkerEnd(composer5);
            ComposerKt.sourceInformationMarkerEnd(composer5);
            String strSessionLogScreen$lambda$12 = SessionLogScreen$lambda$11(mutableState12);
            if (strSessionLogScreen$lambda$12 == null) {
                composer5.startReplaceGroup(-1990642112);
                composer5.endReplaceGroup();
                f = 0.0f;
                composer3 = composer5;
                str5 = str12;
                mutableState4 = mutableState12;
                str6 = str13;
            } else {
                composer5.startReplaceGroup(-1990642111);
                ComposerKt.sourceInformation(composer5, "*67@3484L10,67@3419L103");
                mutableState4 = mutableState12;
                f = 0.0f;
                str5 = str12;
                str6 = str13;
                LocalizedUiKt.m8673UiTextIbK3jfQ(strSessionLogScreen$lambda$12, TestTagKt.testTag(Modifier.INSTANCE, "log_feedback"), CloudColors.INSTANCE.m8559getMuted0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer5, MaterialTheme.$stable).getBodySmall(), false, composer5, Videoio.CAP_PROP_XI_DECIMATION_VERTICAL, 0, 196600);
                composer3 = composer5;
                Unit unit = Unit.INSTANCE;
                composer3.endReplaceGroup();
                Unit unit2 = Unit.INSTANCE;
            }
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, f, 1, null);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_6 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(10.0f));
            ComposerKt.sourceInformationMarkerStart(composer3, 844473419, str6);
            MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_6, Alignment.INSTANCE.getTop(), composer3, 6);
            ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
            CompositionLocalMap currentCompositionLocalMap4 = composer3.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composer3, modifierFillMaxWidth$default);
            Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer3, -553112988, str5);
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
            Updater.m4644setimpl(composerM4636constructorimpl4, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(composerM4636constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(composerM4636constructorimpl4, Integer.valueOf(iHashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(composerM4636constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(composerM4636constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer3, 1456264949, str);
            final RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer3, -2079286664, "C69@3698L534,69@3629L603,77@4317L293,77@4245L365:SessionLogScreen.kt#o00eoc");
            Modifier modifierTestTag3 = TestTagKt.testTag(RowScope.weight$default(rowScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null), "copy_session_log");
            ComposerKt.sourceInformationMarkerStart(composer3, -1729639988, str11);
            boolean zChangedInstance = composer3.changedInstance(sessionLog2) | composer3.changed(sessionLogChannel2.ordinal()) | composer3.changedInstance(state) | composer3.changed(mutableState4) | composer3.changedInstance(context3);
            Object objRememberedValue9 = composer3.rememberedValue();
            if (zChangedInstance || objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                final SessionLogChannel sessionLogChannel4 = sessionLogChannel;
                Function0 function0 = new Function0() { // from class: com.example.xie.workbench.SessionLogScreenKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SessionLogScreenKt.SessionLogScreen$lambda$34$lambda$33$lambda$30$lambda$29(sessionLog2, sessionLogChannel4, state, rowScopeInstance2, context3, mutableState4);
                    }
                };
                sessionLog = sessionLog2;
                mutableState5 = r1;
                rowScopeInstance2 = rowScopeInstance2;
                composer3.updateRememberedValue(function0);
                objRememberedValue9 = function0;
            } else {
                mutableState5 = mutableState13;
                sessionLog = sessionLog2;
            }
            ComposerKt.sourceInformationMarkerEnd(composer3);
            Composer composer6 = composer3;
            ComponentsKt.PrimaryButton("复制", modifierTestTag3, false, null, (Function0) objRememberedValue9, composer6, 6, 12);
            final MutableState mutableState14 = mutableState5;
            workbenchState = state;
            final SessionLog sessionLog5 = sessionLog;
            final MutableState mutableState15 = mutableState4;
            Modifier modifierTestTag4 = TestTagKt.testTag(RowScope.weight$default(rowScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null), "clear_session_log");
            ComposerKt.sourceInformationMarkerStart(composer6, -1729620421, str11);
            boolean zChangedInstance2 = composer6.changedInstance(sessionLog5) | composer6.changed(sessionLogChannel2.ordinal()) | composer6.changedInstance(workbenchState) | composer6.changed(mutableState14) | composer6.changed(mutableState15);
            Object objRememberedValue10 = composer6.rememberedValue();
            if (zChangedInstance2 || objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                final SessionLogChannel sessionLogChannel5 = sessionLogChannel;
                Function0 function2 = new Function0() { // from class: com.example.xie.workbench.SessionLogScreenKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SessionLogScreenKt.SessionLogScreen$lambda$34$lambda$33$lambda$32$lambda$31(sessionLog5, sessionLogChannel5, workbenchState, mutableState14, mutableState15);
                    }
                };
                composer6.updateRememberedValue(function2);
                objRememberedValue10 = function2;
            }
            ComposerKt.sourceInformationMarkerEnd(composer6);
            ComponentsKt.SecondaryButton("清除", modifierTestTag4, false, false, (Function0) objRememberedValue10, composer6, 6, 12);
            composer2 = composer6;
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            workbenchState = state;
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.SessionLogScreenKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SessionLogScreenKt.SessionLogScreen$lambda$35(workbenchState, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean SessionLogScreen$lambda$1(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SessionLogScreen$lambda$2(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final String SessionLogScreen$lambda$5(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SessionLogSnapshot SessionLogScreen$lambda$8(MutableState<SessionLogSnapshot> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String SessionLogScreen$lambda$11(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: renamed from: SessionLogScreen$lambda$34$lambda$19$lambda$18$lambda$16$lambda$15 */
    static final Unit m211x5a323ff0(SessionLogChannel sessionLogChannel, MutableState mutableState) {
        mutableState.setValue(sessionLogChannel.name());
        return Unit.INSTANCE;
    }

    static final Unit SessionLogScreen$lambda$34$lambda$19$lambda$18$lambda$17(SessionLogChannel sessionLogChannel, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C53@2702L18:SessionLogScreen.kt#o00eoc");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1710938910, i, -1, "com.example.xie.workbench.SessionLogScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SessionLogScreen.kt:53)");
            }
            LocalizedUiKt.m8673UiTextIbK3jfQ(sessionLogChannel.getLabel(), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final LogTextView SessionLogScreen$lambda$34$lambda$24$lambda$21$lambda$20(Context it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new LogTextView(it);
    }

    static final Unit SessionLogScreen$lambda$34$lambda$24$lambda$23$lambda$22(int i, String str, SessionLogChannel sessionLogChannel, MutableState mutableState, LogTextView view) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setTextColor(i);
        view.setHint(str);
        view.show(sessionLogChannel, SessionLogScreen$lambda$8(mutableState));
        return Unit.INSTANCE;
    }

    static final Unit SessionLogScreen$lambda$34$lambda$33$lambda$30$lambda$29(SessionLog sessionLog, SessionLogChannel sessionLogChannel, WorkbenchState workbenchState, RowScope rowScope, Context context, MutableState mutableState) {
        Object objM8696constructorimpl;
        String str;
        if (sessionLog.activeDiagnosticSession$app() == null) {
            sessionLogChannel = SessionLogChannel.OPERATIONS;
        }
        String strExportSessionLog = workbenchState.exportSessionLog(sessionLogChannel);
        if (strExportSessionLog.length() == 0) {
            str = "暂无日志可复制";
        } else {
            try {
                Result.Companion companion = Result.INSTANCE;
                Object systemService = context.getSystemService("clipboard");
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
                ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText(sessionLogChannel.getLabel(), strExportSessionLog));
                objM8696constructorimpl = Result.m8696constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM8696constructorimpl = Result.m8696constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m8699exceptionOrNullimpl(objM8696constructorimpl) == null) {
                str = "复制成功";
            } else {
                str = "复制失败，请重试";
            }
        }
        mutableState.setValue(str);
        return Unit.INSTANCE;
    }

    static final Unit SessionLogScreen$lambda$34$lambda$33$lambda$32$lambda$31(SessionLog sessionLog, SessionLogChannel sessionLogChannel, WorkbenchState workbenchState, MutableState mutableState, MutableState mutableState2) {
        if (sessionLog.activeDiagnosticSession$app() == null) {
            sessionLogChannel = SessionLogChannel.OPERATIONS;
        }
        workbenchState.getSessionLog().clear(sessionLogChannel);
        mutableState.setValue(workbenchState.getSessionLog().snapshot(sessionLogChannel));
        mutableState2.setValue(null);
        return Unit.INSTANCE;
    }
}
