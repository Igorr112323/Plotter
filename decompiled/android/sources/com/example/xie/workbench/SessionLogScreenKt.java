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
import androidx.compose.p000ui.unit.C0747Dp;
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

/* compiled from: SessionLogScreen.kt */
@Metadata(m443d1 = {"\u0000\"\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0015\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0007¢\u0006\u0002\u0010\u0004¨\u0006\u0005²\u0006\n\u0010\u0006\u001a\u00020\u0007X\u008a\u008e\u0002²\u0006\n\u0010\b\u001a\u00020\tX\u008a\u008e\u0002²\u0006\n\u0010\n\u001a\u00020\u000bX\u008a\u008e\u0002²\u0006\f\u0010\f\u001a\u0004\u0018\u00010\tX\u008a\u008e\u0002"}, m444d2 = {"SessionLogScreen", "", "state", "Lcom/example/xie/workbench/WorkbenchState;", "(Lcom/example/xie/workbench/WorkbenchState;Landroidx/compose/runtime/Composer;I)V", "app", "showDetails", "", "selected", "", "snapshot", "Lcom/example/xie/workbench/SessionLogSnapshot;", "feedback"}, m445k = 2, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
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
        SessionLog sessionLog;
        Context context;
        Continuation continuation;
        SessionLog sessionLog2;
        final MutableState mutableState2;
        WorkbenchState workbenchState2;
        final SessionLogChannel sessionLogChannel;
        SessionLogScreenKt$SessionLogScreen$1$1 sessionLogScreenKt$SessionLogScreen$1$1;
        ColumnScopeInstance columnScopeInstance;
        String str;
        MutableState mutableState3;
        String str2;
        String str3;
        String str4;
        Context context2;
        int i3;
        final Context context3;
        final MutableState mutableState4;
        SessionLogChannel sessionLogChannel2;
        float f;
        MutableState mutableState5;
        String str5;
        String str6;
        String str7;
        String str8;
        Composer composer3;
        SessionLog sessionLog3;
        MutableState mutableState6;
        MutableState mutableState7;
        Intrinsics.checkNotNullParameter(state, "state");
        Composer startRestartGroup = composer.startRestartGroup(-1275265412);
        ComposerKt.sourceInformation(startRestartGroup, "C(SessionLogScreen)N(state)28@1099L7,29@1136L7,31@1198L71,32@1307L53,32@1290L70,34@1486L90,35@1597L51,36@1695L428,36@1653L470,47@2153L58,47@2128L83,48@2216L2410:SessionLogScreen.kt#o00eoc");
        if ((i & 6) == 0) {
            i2 = i | (startRestartGroup.changedInstance(state) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1275265412, i2, -1, "com.example.xie.workbench.SessionLogScreen (SessionLogScreen.kt:27)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            Context context4 = (Context) consume;
            ProvidableCompositionLocal<View> localView = AndroidCompositionLocals_androidKt.getLocalView();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume2 = startRestartGroup.consume(localView);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            View view = (View) consume2;
            SessionLog sessionLog4 = state.getSessionLog();
            String str9 = "CC(remember):SessionLogScreen.kt#9igjgp";
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1464375485, "CC(remember):SessionLogScreen.kt#9igjgp");
            boolean changed = startRestartGroup.changed(sessionLog4);
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(sessionLog4.activeDiagnosticSession$app() != null), null, 2, null);
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            MutableState mutableState8 = (MutableState) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            Object[] objArr = new Object[0];
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1464372015, "CC(remember):SessionLogScreen.kt#9igjgp");
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.example.xie.workbench.SessionLogScreenKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        MutableState mutableStateOf$default;
                        mutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("OPERATIONS", null, 2, null);
                        return mutableStateOf$default;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final MutableState mutableState9 = (MutableState) RememberSaveableKt.rememberSaveable(objArr, (Function0) rememberedValue2, startRestartGroup, 48);
            SessionLogChannel valueOf = SessionLogScreen$lambda$1(mutableState8) ? SessionLogChannel.valueOf(SessionLogScreen$lambda$5(mutableState9)) : SessionLogChannel.OPERATIONS;
            SessionLog sessionLog5 = state.getSessionLog();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1464366250, "CC(remember):SessionLogScreen.kt#9igjgp");
            SessionLogChannel sessionLogChannel3 = valueOf;
            boolean changed2 = startRestartGroup.changed(sessionLog5) | startRestartGroup.changed(sessionLogChannel3.ordinal());
            Object rememberedValue3 = startRestartGroup.rememberedValue();
            if (changed2 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(state.getSessionLog().snapshot(valueOf), null, 2, null);
                startRestartGroup.updateRememberedValue(rememberedValue3);
            }
            MutableState mutableState10 = (MutableState) rememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1464362737, "CC(remember):SessionLogScreen.kt#9igjgp");
            boolean changed3 = startRestartGroup.changed(sessionLogChannel3.ordinal());
            Object rememberedValue4 = startRestartGroup.rememberedValue();
            if (changed3 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                startRestartGroup.updateRememberedValue(rememberedValue4);
            }
            MutableState mutableState11 = (MutableState) rememberedValue4;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            SessionLog sessionLog6 = state.getSessionLog();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1464359224, "CC(remember):SessionLogScreen.kt#9igjgp");
            boolean changed4 = startRestartGroup.changed(mutableState8) | startRestartGroup.changedInstance(sessionLog4) | startRestartGroup.changed(mutableState9) | startRestartGroup.changedInstance(view) | startRestartGroup.changedInstance(state) | startRestartGroup.changed(sessionLogChannel3.ordinal()) | startRestartGroup.changed(mutableState10);
            Object rememberedValue5 = startRestartGroup.rememberedValue();
            if (changed4 || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                mutableState = mutableState8;
                SessionLogChannel sessionLogChannel4 = valueOf;
                sessionLog = sessionLog6;
                context = context4;
                continuation = null;
                SessionLogScreenKt$SessionLogScreen$1$1 sessionLogScreenKt$SessionLogScreen$1$12 = new SessionLogScreenKt$SessionLogScreen$1$1(sessionLog4, view, state, sessionLogChannel4, mutableState, mutableState9, mutableState10, null);
                sessionLog2 = sessionLog4;
                mutableState2 = mutableState10;
                workbenchState2 = state;
                sessionLogChannel = sessionLogChannel4;
                sessionLogScreenKt$SessionLogScreen$1$1 = sessionLogScreenKt$SessionLogScreen$1$12;
                startRestartGroup.updateRememberedValue(sessionLogScreenKt$SessionLogScreen$1$1);
            } else {
                sessionLog2 = sessionLog4;
                mutableState2 = mutableState10;
                mutableState = mutableState8;
                sessionLogScreenKt$SessionLogScreen$1$1 = rememberedValue5;
                context = context4;
                continuation = null;
                sessionLog = sessionLog6;
                sessionLogChannel = valueOf;
                workbenchState2 = state;
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            EffectsKt.LaunchedEffect(sessionLog, sessionLogChannel, (Function2) sessionLogScreenKt$SessionLogScreen$1$1, startRestartGroup, 0);
            String SessionLogScreen$lambda$11 = SessionLogScreen$lambda$11(mutableState11);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1464344938, "CC(remember):SessionLogScreen.kt#9igjgp");
            boolean changed5 = startRestartGroup.changed(mutableState11);
            SessionLogScreenKt$SessionLogScreen$2$1 rememberedValue6 = startRestartGroup.rememberedValue();
            if (changed5 || rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                rememberedValue6 = new SessionLogScreenKt$SessionLogScreen$2$1(mutableState11, continuation);
                startRestartGroup.updateRememberedValue(rememberedValue6);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            EffectsKt.LaunchedEffect(SessionLogScreen$lambda$11, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue6, startRestartGroup, 0);
            Modifier m1451paddingqDBjuR0$default = PaddingKt.m1451paddingqDBjuR0$default(PaddingKt.m1449paddingVpY3zN4$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, continuation), C0747Dp.m8149constructorimpl(18.0f), 0.0f, 2, continuation), 0.0f, C0747Dp.m8149constructorimpl(8.0f), 0.0f, C0747Dp.m8149constructorimpl(12.0f), 5, null);
            Arrangement.HorizontalOrVertical m1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C0747Dp.m8149constructorimpl(8.0f));
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(m1317spacedBy0680j_4, Alignment.INSTANCE.getStart(), startRestartGroup, 6);
            MutableState mutableState12 = mutableState;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, m1451paddingqDBjuR0$default);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            String str10 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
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
            Updater.m4644setimpl(m4636constructorimpl, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(m4636constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(m4636constructorimpl, Integer.valueOf(hashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(m4636constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(m4636constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1991601808, "C56@2879L10,56@2837L80,57@2944L21,59@3007L387,68@3533L1087:SessionLogScreen.kt#o00eoc");
            String str11 = "C101@5233L9:Row.kt#2w3rfo";
            if (SessionLogScreen$lambda$1(mutableState12)) {
                startRestartGroup.startReplaceGroup(-1449719806);
                ComposerKt.sourceInformation(startRestartGroup, "50@2441L21,50@2396L432");
                columnScopeInstance = columnScopeInstance2;
                MutableState mutableState13 = mutableState11;
                Modifier horizontalScroll$default = ScrollKt.horizontalScroll$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), ScrollKt.rememberScrollState(0, startRestartGroup, 0, 1), false, null, false, 14, null);
                Arrangement.HorizontalOrVertical m1317spacedBy0680j_42 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C0747Dp.m8149constructorimpl(8.0f));
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(m1317spacedBy0680j_42, Alignment.INSTANCE.getTop(), startRestartGroup, 6);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap2 = startRestartGroup.getCurrentCompositionLocalMap();
                Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(startRestartGroup, horizontalScroll$default);
                Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                String str12 = "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo";
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(startRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                startRestartGroup.startReusableNode();
                if (startRestartGroup.getInserting()) {
                    startRestartGroup.createNode(constructor2);
                } else {
                    startRestartGroup.useNode();
                }
                Composer m4636constructorimpl2 = Updater.m4636constructorimpl(startRestartGroup);
                Updater.m4644setimpl(m4636constructorimpl2, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4644setimpl(m4636constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4640initimpl(m4636constructorimpl2, Integer.valueOf(hashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4642reconcileimpl(m4636constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4644setimpl(m4636constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                char c = 55029;
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1156016755, "C:SessionLogScreen.kt#o00eoc");
                startRestartGroup.startReplaceGroup(1145670326);
                ComposerKt.sourceInformation(startRestartGroup, "*52@2644L26,53@2700L22,52@2593L211");
                Iterator it = SessionLogChannel.getEntries().iterator();
                while (it.hasNext()) {
                    final SessionLogChannel sessionLogChannel5 = (SessionLogChannel) it.next();
                    boolean z = sessionLogChannel == sessionLogChannel5;
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -639964951, str9);
                    boolean changed6 = startRestartGroup.changed(sessionLogChannel5.ordinal()) | startRestartGroup.changed(mutableState9);
                    Object rememberedValue7 = startRestartGroup.rememberedValue();
                    if (changed6 || rememberedValue7 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue7 = new Function0() { // from class: com.example.xie.workbench.SessionLogScreenKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return SessionLogScreenKt.m211x5a323ff0(SessionLogChannel.this, mutableState9);
                            }
                        };
                        startRestartGroup.updateRememberedValue(rememberedValue7);
                    }
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    Composer composer4 = startRestartGroup;
                    ChipKt.FilterChip(z, (Function0) rememberedValue7, ComposableLambdaKt.rememberComposableLambda(-1710938910, true, new Function2() { // from class: com.example.xie.workbench.SessionLogScreenKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return SessionLogScreenKt.SessionLogScreen$lambda$34$lambda$19$lambda$18$lambda$17(SessionLogChannel.this, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, startRestartGroup, 54), TestTagKt.testTag(SizeKt.m1481heightInVpY3zN4$default(Modifier.INSTANCE, C0747Dp.m8149constructorimpl(48.0f), 0.0f, 2, null), "log_channel_" + sessionLogChannel5.name()), false, null, null, null, null, null, null, null, composer4, KyberEngine.KyberPolyBytes, 0, 4080);
                    mutableState13 = mutableState13;
                    context = context;
                    c = 55029;
                    str12 = str12;
                    str10 = str10;
                    startRestartGroup = composer4;
                    it = it;
                    mutableState9 = mutableState9;
                    str11 = str11;
                    str9 = str9;
                }
                str = str11;
                str3 = str10;
                str4 = str9;
                context2 = context;
                str2 = str12;
                mutableState3 = mutableState13;
                i3 = 0;
                startRestartGroup.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                startRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            } else {
                columnScopeInstance = columnScopeInstance2;
                str = "C101@5233L9:Row.kt#2w3rfo";
                mutableState3 = mutableState11;
                str2 = "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo";
                str3 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                str4 = "CC(remember):SessionLogScreen.kt#9igjgp";
                context2 = context;
                i3 = 0;
                startRestartGroup.startReplaceGroup(-1994032240);
            }
            startRestartGroup.endReplaceGroup();
            Composer composer5 = startRestartGroup;
            LocalizedUiKt.m8673UiTextIbK3jfQ("仅本次运行，重启后清空", null, CloudColors.INSTANCE.m8559getMuted0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(startRestartGroup, MaterialTheme.$stable).getBodySmall(), false, composer5, 390, 0, 196602);
            final String uiText = LocalizedUiKt.uiText(sessionLogChannel.getLabel(), composer5, i3);
            final int m5420toArgb8_81llA = ColorKt.m5420toArgb8_81llA(CloudColors.INSTANCE.m8557getInk0d7_KjU());
            Modifier testTag = TestTagKt.testTag(SizeKt.fillMaxWidth$default(ColumnScope.weight$default(columnScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, 1, null), "session_log_list");
            ComposerKt.sourceInformationMarkerStart(composer5, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composer5, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer5, 0));
            CompositionLocalMap currentCompositionLocalMap3 = composer5.getCurrentCompositionLocalMap();
            Modifier materializeModifier3 = ComposedModifierKt.materializeModifier(composer5, testTag);
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            Context context5 = context2;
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
            Composer m4636constructorimpl3 = Updater.m4636constructorimpl(composer5);
            Updater.m4644setimpl(m4636constructorimpl3, maybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(m4636constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(m4636constructorimpl3, Integer.valueOf(hashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(m4636constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(m4636constructorimpl3, materializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer5, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer5, -375196156, "C60@3111L19,61@3220L163,60@3089L295:SessionLogScreen.kt#o00eoc");
            String str13 = str4;
            ComposerKt.sourceInformationMarkerStart(composer5, 957728651, str13);
            Object rememberedValue8 = composer5.rememberedValue();
            if (rememberedValue8 == Composer.INSTANCE.getEmpty()) {
                rememberedValue8 = new Function1() { // from class: com.example.xie.workbench.SessionLogScreenKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SessionLogScreenKt.SessionLogScreen$lambda$34$lambda$24$lambda$21$lambda$20((Context) obj);
                    }
                };
                composer5.updateRememberedValue(rememberedValue8);
            }
            Function1 function1 = (Function1) rememberedValue8;
            ComposerKt.sourceInformationMarkerEnd(composer5);
            Modifier testTag2 = TestTagKt.testTag(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), "session_log_text");
            ComposerKt.sourceInformationMarkerStart(composer5, 957732283, str13);
            boolean changed7 = composer5.changed(uiText) | composer5.changed(sessionLogChannel3.ordinal()) | composer5.changed(mutableState2);
            Object rememberedValue9 = composer5.rememberedValue();
            if (changed7 || rememberedValue9 == Composer.INSTANCE.getEmpty()) {
                rememberedValue9 = new Function1() { // from class: com.example.xie.workbench.SessionLogScreenKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SessionLogScreenKt.SessionLogScreen$lambda$34$lambda$24$lambda$23$lambda$22(m5420toArgb8_81llA, uiText, sessionLogChannel, mutableState2, (LogTextView) obj);
                    }
                };
                composer5.updateRememberedValue(rememberedValue9);
            }
            ComposerKt.sourceInformationMarkerEnd(composer5);
            String str14 = str3;
            MutableState mutableState14 = mutableState3;
            String str15 = str2;
            MutableState mutableState15 = mutableState2;
            AndroidView_androidKt.AndroidView(function1, testTag2, (Function1) rememberedValue9, composer5, 54, 0);
            ComposerKt.sourceInformationMarkerEnd(composer5);
            ComposerKt.sourceInformationMarkerEnd(composer5);
            composer5.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer5);
            ComposerKt.sourceInformationMarkerEnd(composer5);
            ComposerKt.sourceInformationMarkerEnd(composer5);
            String SessionLogScreen$lambda$112 = SessionLogScreen$lambda$11(mutableState14);
            if (SessionLogScreen$lambda$112 == null) {
                composer5.startReplaceGroup(-1990642112);
                composer5.endReplaceGroup();
                sessionLogChannel2 = sessionLogChannel;
                f = 0.0f;
                mutableState5 = mutableState15;
                composer3 = composer5;
                str7 = str14;
                str5 = "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh";
                context3 = context5;
                mutableState4 = mutableState14;
                str8 = str15;
                str6 = str;
            } else {
                composer5.startReplaceGroup(-1990642111);
                ComposerKt.sourceInformation(composer5, "*67@3484L10,67@3419L103");
                context3 = context5;
                mutableState4 = mutableState14;
                sessionLogChannel2 = sessionLogChannel;
                f = 0.0f;
                mutableState5 = mutableState15;
                str5 = "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh";
                str6 = str;
                str7 = str14;
                str8 = str15;
                LocalizedUiKt.m8673UiTextIbK3jfQ(SessionLogScreen$lambda$112, TestTagKt.testTag(Modifier.INSTANCE, "log_feedback"), CloudColors.INSTANCE.m8559getMuted0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer5, MaterialTheme.$stable).getBodySmall(), false, composer5, Videoio.CAP_PROP_XI_DECIMATION_VERTICAL, 0, 196600);
                composer3 = composer5;
                Unit unit = Unit.INSTANCE;
                composer3.endReplaceGroup();
                Unit unit2 = Unit.INSTANCE;
            }
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, f, 1, null);
            Arrangement.HorizontalOrVertical m1317spacedBy0680j_43 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C0747Dp.m8149constructorimpl(10.0f));
            ComposerKt.sourceInformationMarkerStart(composer3, 844473419, str8);
            MeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(m1317spacedBy0680j_43, Alignment.INSTANCE.getTop(), composer3, 6);
            ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, str5);
            int hashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
            CompositionLocalMap currentCompositionLocalMap4 = composer3.getCurrentCompositionLocalMap();
            Modifier materializeModifier4 = ComposedModifierKt.materializeModifier(composer3, fillMaxWidth$default);
            Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer3, -553112988, str7);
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
            Updater.m4644setimpl(m4636constructorimpl4, rowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(m4636constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(m4636constructorimpl4, Integer.valueOf(hashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(m4636constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(m4636constructorimpl4, materializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer3, 1456264949, str6);
            final RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer3, -2079286664, "C69@3698L534,69@3629L603,77@4317L293,77@4245L365:SessionLogScreen.kt#o00eoc");
            Modifier testTag3 = TestTagKt.testTag(RowScope.weight$default(rowScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null), "copy_session_log");
            ComposerKt.sourceInformationMarkerStart(composer3, -1729639988, str13);
            boolean changedInstance = composer3.changedInstance(sessionLog2) | composer3.changed(sessionLogChannel3.ordinal()) | composer3.changedInstance(workbenchState2) | composer3.changed(mutableState4) | composer3.changedInstance(context3);
            Object rememberedValue10 = composer3.rememberedValue();
            if (changedInstance || rememberedValue10 == Composer.INSTANCE.getEmpty()) {
                final SessionLog sessionLog7 = sessionLog2;
                final SessionLogChannel sessionLogChannel6 = sessionLogChannel2;
                Function0 function0 = new Function0() { // from class: com.example.xie.workbench.SessionLogScreenKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SessionLogScreenKt.SessionLogScreen$lambda$34$lambda$33$lambda$30$lambda$29(SessionLog.this, sessionLogChannel6, state, rowScopeInstance2, context3, mutableState4);
                    }
                };
                sessionLog3 = sessionLog7;
                mutableState6 = mutableState4;
                mutableState7 = mutableState5;
                rowScopeInstance2 = rowScopeInstance2;
                composer3.updateRememberedValue(function0);
                rememberedValue10 = function0;
            } else {
                mutableState7 = mutableState5;
                mutableState6 = mutableState4;
                sessionLog3 = sessionLog2;
            }
            ComposerKt.sourceInformationMarkerEnd(composer3);
            Composer composer6 = composer3;
            ComponentsKt.PrimaryButton("复制", testTag3, false, null, (Function0) rememberedValue10, composer6, 6, 12);
            final MutableState mutableState16 = mutableState7;
            final SessionLog sessionLog8 = sessionLog3;
            final MutableState mutableState17 = mutableState6;
            Modifier testTag4 = TestTagKt.testTag(RowScope.weight$default(rowScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null), "clear_session_log");
            ComposerKt.sourceInformationMarkerStart(composer6, -1729620421, str13);
            boolean changedInstance2 = composer6.changedInstance(sessionLog8) | composer6.changed(sessionLogChannel3.ordinal()) | composer6.changedInstance(state) | composer6.changed(mutableState16) | composer6.changed(mutableState17);
            Object rememberedValue11 = composer6.rememberedValue();
            if (changedInstance2 || rememberedValue11 == Composer.INSTANCE.getEmpty()) {
                final SessionLogChannel sessionLogChannel7 = sessionLogChannel2;
                Function0 function02 = new Function0() { // from class: com.example.xie.workbench.SessionLogScreenKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SessionLogScreenKt.SessionLogScreen$lambda$34$lambda$33$lambda$32$lambda$31(SessionLog.this, sessionLogChannel7, state, mutableState16, mutableState17);
                    }
                };
                workbenchState = state;
                composer6.updateRememberedValue(function02);
                rememberedValue11 = function02;
            } else {
                workbenchState = state;
            }
            ComposerKt.sourceInformationMarkerEnd(composer6);
            ComponentsKt.SecondaryButton("清除", testTag4, false, false, (Function0) rememberedValue11, composer6, 6, 12);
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
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.SessionLogScreenKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SessionLogScreenKt.SessionLogScreen$lambda$35(WorkbenchState.this, i, (Composer) obj, ((Integer) obj2).intValue());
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

    /* renamed from: SessionLogScreen$lambda$34$lambda$19$lambda$18$lambda$16$lambda$15 */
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
        Object m8696constructorimpl;
        String str;
        if (sessionLog.activeDiagnosticSession$app() == null) {
            sessionLogChannel = SessionLogChannel.OPERATIONS;
        }
        String exportSessionLog = workbenchState.exportSessionLog(sessionLogChannel);
        if (exportSessionLog.length() == 0) {
            str = "暂无日志可复制";
        } else {
            try {
                Result.Companion companion = Result.INSTANCE;
                Object systemService = context.getSystemService("clipboard");
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
                ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText(sessionLogChannel.getLabel(), exportSessionLog));
                m8696constructorimpl = Result.m8696constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                m8696constructorimpl = Result.m8696constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m8699exceptionOrNullimpl(m8696constructorimpl) == null) {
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
