package com.example.xie.workbench;

import android.content.Context;
import android.content.res.AssetManager;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxWithConstraintsKt;
import androidx.compose.foundation.layout.BoxWithConstraintsScope;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.LazyListStateKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.foundation.text.selection.SelectionContainerKt;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.OutlinedTextFieldKt;
import androidx.compose.material3.TextFieldColors;
import androidx.compose.p000ui.Alignment;
import androidx.compose.p000ui.ComposedModifierKt;
import androidx.compose.p000ui.Modifier;
import androidx.compose.p000ui.graphics.Shape;
import androidx.compose.p000ui.input.key.Key;
import androidx.compose.p000ui.input.key.KeyEvent;
import androidx.compose.p000ui.input.key.KeyEventType;
import androidx.compose.p000ui.input.key.KeyEvent_androidKt;
import androidx.compose.p000ui.input.key.KeyInputModifierKt;
import androidx.compose.p000ui.layout.MeasurePolicy;
import androidx.compose.p000ui.node.ComposeUiNode;
import androidx.compose.p000ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p000ui.platform.TestTagKt;
import androidx.compose.p000ui.semantics.LiveRegionMode;
import androidx.compose.p000ui.semantics.SemanticsModifierKt;
import androidx.compose.p000ui.semantics.SemanticsPropertiesKt;
import androidx.compose.p000ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.p000ui.text.TextStyle;
import androidx.compose.p000ui.text.input.VisualTransformation;
import androidx.compose.p000ui.unit.C1364Dp;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import com.example.xie.p003ui.theme.CloudColors;
import com.example.xie.workbench.auth.ServerProfile;
import com.example.xie.workbench.localization.LocalizedUiKt;
import com.example.xie.workbench.localization.UiCatalog;
import com.example.xie.workbench.localization.UiLanguage;
import com.example.xie.workbench.localization.UiRuntime;
import com.google.android.gms.common.Scopes;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.bouncycastle.pqc.crypto.crystals.kyber.KyberEngine;
import org.opencv.videoio.Videoio;

/* JADX INFO: compiled from: CustomerSupportScreen.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a!\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0001¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, m444d2 = {"CustomerSupportScreen", "", "chat", "Lcom/example/xie/workbench/CustomerSupportChat;", Scopes.PROFILE, "Lcom/example/xie/workbench/auth/ServerProfile;", "(Lcom/example/xie/workbench/CustomerSupportChat;Lcom/example/xie/workbench/auth/ServerProfile;Landroidx/compose/runtime/Composer;II)V", "app"}, m445k = 2, m446mv = {2, 2, 0}, m448xi = 48)
public final class CustomerSupportScreenKt {
    static final Unit CustomerSupportScreen$lambda$32(CustomerSupportChat customerSupportChat, ServerProfile serverProfile, int i, int i2, Composer composer, int i3) {
        CustomerSupportScreen(customerSupportChat, serverProfile, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0435  */
    /* JADX WARN: Code duplicated, block: B:106:0x0458  */
    /* JADX WARN: Code duplicated, block: B:107:0x045a  */
    /* JADX WARN: Code duplicated, block: B:114:0x0475  */
    /* JADX WARN: Code duplicated, block: B:117:0x049a  */
    /* JADX WARN: Code duplicated, block: B:118:0x049c  */
    /* JADX WARN: Code duplicated, block: B:123:0x04ab  */
    /* JADX WARN: Code duplicated, block: B:126:0x0565  */
    /* JADX WARN: Code duplicated, block: B:129:0x0571  */
    /* JADX WARN: Code duplicated, block: B:130:0x0575  */
    /* JADX WARN: Code duplicated, block: B:133:0x063d  */
    /* JADX WARN: Code duplicated, block: B:134:0x063f  */
    /* JADX WARN: Code duplicated, block: B:141:0x065a  */
    /* JADX WARN: Code duplicated, block: B:144:0x06db  */
    /* JADX WARN: Code duplicated, block: B:146:0x06e1  */
    /* JADX WARN: Code duplicated, block: B:149:0x06eb  */
    /* JADX WARN: Code duplicated, block: B:151:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x004c  */
    /* JADX WARN: Code duplicated, block: B:24:0x004e  */
    /* JADX WARN: Code duplicated, block: B:27:0x0057 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x0059  */
    /* JADX WARN: Code duplicated, block: B:29:0x005b  */
    /* JADX WARN: Code duplicated, block: B:32:0x0062  */
    /* JADX WARN: Code duplicated, block: B:37:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:41:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:46:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:49:0x010c  */
    /* JADX WARN: Code duplicated, block: B:50:0x010e  */
    /* JADX WARN: Code duplicated, block: B:53:0x0116  */
    /* JADX WARN: Code duplicated, block: B:54:0x0118  */
    /* JADX WARN: Code duplicated, block: B:59:0x0128  */
    /* JADX WARN: Code duplicated, block: B:62:0x016d  */
    /* JADX WARN: Code duplicated, block: B:63:0x016f  */
    /* JADX WARN: Code duplicated, block: B:70:0x0187  */
    /* JADX WARN: Code duplicated, block: B:73:0x0206  */
    /* JADX WARN: Code duplicated, block: B:76:0x0212  */
    /* JADX WARN: Code duplicated, block: B:77:0x0216  */
    /* JADX WARN: Code duplicated, block: B:82:0x0295  */
    /* JADX WARN: Code duplicated, block: B:85:0x02dd  */
    /* JADX WARN: Code duplicated, block: B:86:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:91:0x0306  */
    /* JADX WARN: Code duplicated, block: B:94:0x03a7  */
    /* JADX WARN: Code duplicated, block: B:97:0x03b3  */
    /* JADX WARN: Code duplicated, block: B:98:0x03b7  */
    public static final void CustomerSupportScreen(final CustomerSupportChat chat, ServerProfile serverProfile, Composer composer, final int i, final int i2) {
        int i3;
        final ServerProfile serverProfile2;
        boolean z;
        final CustomerSupportChat customerSupportChat;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        ServerProfile serverProfile3;
        LazyListState lazyListStateRememberLazyListState;
        Context context;
        final UiLanguage uiLanguage;
        boolean zChanged;
        Object objRememberedValue;
        final UiCatalog uiCatalog;
        int i4;
        boolean z2;
        boolean zChanged2;
        Object objRememberedValue2;
        final Function1 function1;
        boolean z3;
        boolean z4;
        boolean z5;
        CustomerSupportScreenKt$CustomerSupportScreen$1$1 customerSupportScreenKt$CustomerSupportScreen$1$1RememberedValue;
        final String strUiText;
        final String strUiText2;
        boolean z6;
        boolean zChanged3;
        CustomerSupportScreenKt$CustomerSupportScreen$2$1 customerSupportScreenKt$CustomerSupportScreen$2$1RememberedValue;
        Function0<ComposeUiNode> constructor;
        boolean zChanged4;
        Object objRememberedValue3;
        boolean z7;
        boolean zChanged5;
        Object objRememberedValue4;
        Function0<ComposeUiNode> constructor2;
        boolean zChanged6;
        Object objRememberedValue5;
        boolean z8;
        boolean zChanged7;
        Object objRememberedValue6;
        final CustomerSupportChat customerSupportChat2;
        boolean z9;
        Object objRememberedValue7;
        Function0<ComposeUiNode> constructor3;
        boolean z10;
        boolean zChanged8;
        Object objRememberedValue8;
        Intrinsics.checkNotNullParameter(chat, "chat");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1918987389);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(CustomerSupportScreen)N(chat,profile)27@1214L23,28@1269L7,29@1312L7,30@1338L55,31@1434L82,32@1551L223,32@1521L253,39@1803L16,40@1841L16,41@1927L96,41@1862L161,44@2028L4257:CustomerSupportScreen.kt#o00eoc");
        if ((i & 6) == 0) {
            i3 = i | (composerStartRestartGroup.changed(chat) ? 4 : 2);
        } else {
            i3 = i;
        }
        int i5 = i2 & 2;
        if (i5 == 0) {
            if ((i & 48) == 0) {
                serverProfile2 = serverProfile;
                i3 |= composerStartRestartGroup.changed(serverProfile2) ? 32 : 16;
            }
            if ((i3 & 19) != 18) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
                if (i5 != 0) {
                    serverProfile3 = null;
                } else {
                    serverProfile3 = serverProfile2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1918987389, i3, -1, "com.example.xie.workbench.CustomerSupportScreen (CustomerSupportScreen.kt:26)");
                }
                lazyListStateRememberLazyListState = LazyListStateKt.rememberLazyListState(0, 0, composerStartRestartGroup, 0, 3);
                ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume = composerStartRestartGroup.consume(localContext);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                context = (Context) objConsume;
                ProvidableCompositionLocal<UiLanguage> localUiLanguage = LocalizedUiKt.getLocalUiLanguage();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume2 = composerStartRestartGroup.consume(localUiLanguage);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                uiLanguage = (UiLanguage) objConsume2;
                AssetManager assets = context.getAssets();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1605902822, "CC(remember):CustomerSupportScreen.kt#9igjgp");
                zChanged = composerStartRestartGroup.changed(assets);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = UiRuntime.INSTANCE.catalog(context);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                uiCatalog = (UiCatalog) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1605899723, "CC(remember):CustomerSupportScreen.kt#9igjgp");
                i4 = i3 & 14;
                if (i4 == 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                UiLanguage uiLanguage2 = uiLanguage;
                zChanged2 = z2 | composerStartRestartGroup.changed(uiLanguage2.ordinal()) | composerStartRestartGroup.changedInstance(uiCatalog);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function1() { // from class: com.example.xie.workbench.CustomerSupportScreenKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return CustomerSupportScreenKt.CustomerSupportScreen$lambda$3$lambda$2(chat, uiLanguage, uiCatalog, (String) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                function1 = (Function1) objRememberedValue2;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1605895838, "CC(remember):CustomerSupportScreen.kt#9igjgp");
                if ((i3 & 112) == 32) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                boolean zChangedInstance = z3 | composerStartRestartGroup.changedInstance(context);
                if (i4 == 4) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                z5 = zChangedInstance | z4;
                customerSupportScreenKt$CustomerSupportScreen$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (z5 || customerSupportScreenKt$CustomerSupportScreen$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                    customerSupportScreenKt$CustomerSupportScreen$1$1RememberedValue = new CustomerSupportScreenKt$CustomerSupportScreen$1$1(serverProfile3, context, chat, null);
                    composerStartRestartGroup.updateRememberedValue(customerSupportScreenKt$CustomerSupportScreen$1$1RememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                EffectsKt.LaunchedEffect(chat, serverProfile3, (Function2) customerSupportScreenKt$CustomerSupportScreen$1$1RememberedValue, composerStartRestartGroup, i3 & 126);
                strUiText = LocalizedUiKt.uiText("客服聊天记录", composerStartRestartGroup, 6);
                strUiText2 = LocalizedUiKt.uiText("输入您的问题", composerStartRestartGroup, 6);
                Integer numValueOf = Integer.valueOf(chat.getExchanges().size());
                Object objLastOrNull = CollectionsKt.lastOrNull((List<? extends Object>) chat.getExchanges());
                ServerProfile serverProfile4 = serverProfile3;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1605883933, "CC(remember):CustomerSupportScreen.kt#9igjgp");
                if (i4 == 4) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                zChanged3 = z6 | composerStartRestartGroup.changed(lazyListStateRememberLazyListState);
                customerSupportScreenKt$CustomerSupportScreen$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChanged3 || customerSupportScreenKt$CustomerSupportScreen$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                    customerSupportScreenKt$CustomerSupportScreen$2$1RememberedValue = new CustomerSupportScreenKt$CustomerSupportScreen$2$1(chat, lazyListStateRememberLazyListState, null);
                    composerStartRestartGroup.updateRememberedValue(customerSupportScreenKt$CustomerSupportScreen$2$1RememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                EffectsKt.LaunchedEffect(numValueOf, objLastOrNull, (Function2) customerSupportScreenKt$CustomerSupportScreen$2$1RememberedValue, composerStartRestartGroup, 0);
                Modifier modifierTestTag = TestTagKt.testTag(PaddingKt.m1449paddingVpY3zN4$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), C1364Dp.m8149constructorimpl(18.0f), 0.0f, 2, null), "customer_support");
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierTestTag);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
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
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1084422236, "C45@2181L42,46@2396L2533,45@2125L2804,81@4938L1341:CustomerSupportScreen.kt#o00eoc");
                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(ColumnScope.weight$default(columnScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, 1, null);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 727715703, "CC(remember):CustomerSupportScreen.kt#9igjgp");
                zChanged4 = composerStartRestartGroup.changed(strUiText);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (zChanged4 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new Function1() { // from class: com.example.xie.workbench.CustomerSupportScreenKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return CustomerSupportScreenKt.CustomerSupportScreen$lambda$31$lambda$7$lambda$6(strUiText, (SemanticsPropertyReceiver) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                Modifier modifierTestTag2 = TestTagKt.testTag(SemanticsModifierKt.semantics$default(modifierFillMaxWidth$default, false, (Function1) objRememberedValue3, 1, null), "support_conversation");
                PaddingValues paddingValuesM1444PaddingValuesa9UjIt4$default = PaddingKt.m1444PaddingValuesa9UjIt4$default(0.0f, C1364Dp.m8149constructorimpl(8.0f), 0.0f, C1364Dp.m8149constructorimpl(16.0f), 5, null);
                Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(18.0f));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 727725074, "CC(remember):CustomerSupportScreen.kt#9igjgp");
                if (i4 == 4) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                zChanged5 = z7 | composerStartRestartGroup.changed(function1) | composerStartRestartGroup.changed(uiLanguage2.ordinal()) | composerStartRestartGroup.changedInstance(uiCatalog);
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (zChanged5 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = new Function1() { // from class: com.example.xie.workbench.CustomerSupportScreenKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return CustomerSupportScreenKt.CustomerSupportScreen$lambda$31$lambda$21$lambda$20(chat, function1, uiLanguage, uiCatalog, (LazyListScope) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                LazyDslKt.LazyColumn(modifierTestTag2, lazyListStateRememberLazyListState, paddingValuesM1444PaddingValuesa9UjIt4$default, false, horizontalOrVerticalM1317spacedBy0680j_4, null, null, false, null, (Function1) objRememberedValue4, composerStartRestartGroup, 24960, Videoio.CAP_PROP_XI_CC_MATRIX_21);
                Modifier modifierM1451paddingqDBjuR0$default = PaddingKt.m1451paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, 0.0f, 0.0f, C1364Dp.m8149constructorimpl(12.0f), 7, null);
                Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_5 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(6.0f));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_5, Alignment.INSTANCE.getStart(), composerStartRestartGroup, 6);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1451paddingqDBjuR0$default);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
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
                Updater.m4644setimpl(composerM4636constructorimpl2, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4644setimpl(composerM4636constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4640initimpl(composerM4636constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4642reconcileimpl(composerM4636constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4644setimpl(composerM4636constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1139214991, "C83@5245L35,84@5354L251,82@5088L82,82@5058L663,90@5734L535:CustomerSupportScreen.kt#o00eoc");
                String draft = chat.getDraft();
                Modifier modifierM1481heightInVpY3zN4$default = SizeKt.m1481heightInVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, C1364Dp.m8149constructorimpl(140.0f), 1, null);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 794539930, "CC(remember):CustomerSupportScreen.kt#9igjgp");
                zChanged6 = composerStartRestartGroup.changed(strUiText2);
                objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (zChanged6 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue5 = new Function1() { // from class: com.example.xie.workbench.CustomerSupportScreenKt$$ExternalSyntheticLambda9
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return CustomerSupportScreenKt.CustomerSupportScreen$lambda$31$lambda$30$lambda$23$lambda$22(strUiText2, (SemanticsPropertyReceiver) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                Modifier modifierTestTag3 = TestTagKt.testTag(SemanticsModifierKt.semantics$default(modifierM1481heightInVpY3zN4$default, false, (Function1) objRememberedValue5, 1, null), "support_question_input");
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 794543634, "CC(remember):CustomerSupportScreen.kt#9igjgp");
                if (i4 == 4) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                zChanged7 = z8 | composerStartRestartGroup.changed(function1);
                objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                if (!zChanged7 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    customerSupportChat2 = chat;
                    objRememberedValue6 = (Function1) new Function1<KeyEvent, Boolean>() { // from class: com.example.xie.workbench.CustomerSupportScreenKt$CustomerSupportScreen$3$3$2$1
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Boolean invoke(KeyEvent keyEvent) {
                            return m8609invokeZmokQxo(keyEvent.m6511unboximpl());
                        }

                        /* JADX INFO: renamed from: invoke-ZmokQxo, reason: not valid java name */
                        public final Boolean m8609invokeZmokQxo(android.view.KeyEvent event) {
                            boolean z11;
                            Intrinsics.checkNotNullParameter(event, "event");
                            if (KeyEventType.m6515equalsimpl0(KeyEvent_androidKt.m6523getTypeZmokQxo(event), KeyEventType.INSTANCE.m6519getKeyDownCS__XNY()) && Key.m6214equalsimpl0(KeyEvent_androidKt.m6522getKeyZmokQxo(event), Key.INSTANCE.m6300getEnterEK5gGoQ()) && KeyEvent_androidKt.m6526isCtrlPressedZmokQxo(event)) {
                                CustomerSupportChat.send$default(customerSupportChat2, null, null, function1, 3, null);
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            return Boolean.valueOf(z11);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                } else {
                    customerSupportChat2 = chat;
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                Modifier modifierOnPreviewKeyEvent = KeyInputModifierKt.onPreviewKeyEvent(modifierTestTag3, (Function1) objRememberedValue6);
                RoundedCornerShape roundedCornerShapeM1755RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m1755RoundedCornerShape0680j_4(C1364Dp.m8149constructorimpl(12.0f));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 794534953, "CC(remember):CustomerSupportScreen.kt#9igjgp");
                if (i4 == 4) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                if (z9 || objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue7 = new Function1() { // from class: com.example.xie.workbench.CustomerSupportScreenKt$$ExternalSyntheticLambda10
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return CustomerSupportScreenKt.CustomerSupportScreen$lambda$31$lambda$30$lambda$26$lambda$25(customerSupportChat2, (String) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                OutlinedTextFieldKt.OutlinedTextField(draft, (Function1<? super String, Unit>) objRememberedValue7, modifierOnPreviewKeyEvent, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$CustomerSupportScreenKt.INSTANCE.m8574getLambda$2006236610$app(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, false, 4, 2, (MutableInteractionSource) null, (Shape) roundedCornerShapeM1755RoundedCornerShape0680j_4, (TextFieldColors) null, composerStartRestartGroup, 12582912, 905969664, 0, 5504888);
                Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_6 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(12.0f));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_6, centerVertically, composerStartRestartGroup, 54);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxWidth$default2);
                constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor3);
                } else {
                    composerStartRestartGroup.useNode();
                }
                Composer composerM4636constructorimpl3 = Updater.m4636constructorimpl(composerStartRestartGroup);
                Updater.m4644setimpl(composerM4636constructorimpl3, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4644setimpl(composerM4636constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4640initimpl(composerM4636constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4642reconcileimpl(composerM4636constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4644setimpl(composerM4636constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1610606811, "C91@5995L10,91@5882L170,92@6076L36,92@6069L186:CustomerSupportScreen.kt#o00eoc");
                LocalizedUiKt.m8673UiTextIbK3jfQ(chat.getDraft().length() + " / 1000", TestTagKt.testTag(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), "support_question_count"), CloudColors.INSTANCE.m8559getMuted0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, MaterialTheme.$stable).getBodySmall(), false, composerStartRestartGroup, KyberEngine.KyberPolyBytes, 12582912, 65528);
                composerStartRestartGroup = composerStartRestartGroup;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1853076247, "CC(remember):CustomerSupportScreen.kt#9igjgp");
                if (i4 == 4) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                zChanged8 = composerStartRestartGroup.changed(function1) | z10;
                objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                if (!zChanged8 || objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                    customerSupportChat = chat;
                    objRememberedValue8 = new Function0() { // from class: com.example.xie.workbench.CustomerSupportScreenKt$$ExternalSyntheticLambda11
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CustomerSupportScreenKt.m97x3c8aef87(customerSupportChat, function1);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                } else {
                    customerSupportChat = chat;
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ButtonKt.Button((Function0) objRememberedValue8, TestTagKt.testTag(SizeKt.m1481heightInVpY3zN4$default(Modifier.INSTANCE, C1364Dp.m8149constructorimpl(48.0f), 0.0f, 2, null), "support_send"), !StringsKt.isBlank(customerSupportChat.getDraft()), null, null, null, null, null, null, ComposableSingletons$CustomerSupportScreenKt.INSTANCE.getLambda$110042947$app(), composerStartRestartGroup, 805306416, 504);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                serverProfile2 = serverProfile4;
            } else {
                customerSupportChat = chat;
                composerStartRestartGroup.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.CustomerSupportScreenKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return CustomerSupportScreenKt.CustomerSupportScreen$lambda$32(customerSupportChat, serverProfile2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        serverProfile2 = serverProfile;
        if ((i3 & 19) != 18) {
            z = true;
        } else {
            z = false;
        }
        if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
            if (i5 != 0) {
                serverProfile3 = null;
            } else {
                serverProfile3 = serverProfile2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1918987389, i3, -1, "com.example.xie.workbench.CustomerSupportScreen (CustomerSupportScreen.kt:26)");
            }
            lazyListStateRememberLazyListState = LazyListStateKt.rememberLazyListState(0, 0, composerStartRestartGroup, 0, 3);
            ProvidableCompositionLocal<Context> localContext2 = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume3 = composerStartRestartGroup.consume(localContext2);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            context = (Context) objConsume3;
            ProvidableCompositionLocal<UiLanguage> localUiLanguage2 = LocalizedUiKt.getLocalUiLanguage();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume4 = composerStartRestartGroup.consume(localUiLanguage2);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            uiLanguage = (UiLanguage) objConsume4;
            AssetManager assets2 = context.getAssets();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1605902822, "CC(remember):CustomerSupportScreen.kt#9igjgp");
            zChanged = composerStartRestartGroup.changed(assets2);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged) {
                objRememberedValue = UiRuntime.INSTANCE.catalog(context);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                objRememberedValue = UiRuntime.INSTANCE.catalog(context);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            uiCatalog = (UiCatalog) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1605899723, "CC(remember):CustomerSupportScreen.kt#9igjgp");
            i4 = i3 & 14;
            if (i4 == 4) {
                z2 = true;
            } else {
                z2 = false;
            }
            UiLanguage uiLanguage3 = uiLanguage;
            zChanged2 = z2 | composerStartRestartGroup.changed(uiLanguage3.ordinal()) | composerStartRestartGroup.changedInstance(uiCatalog);
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChanged2) {
                objRememberedValue2 = new Function1() { // from class: com.example.xie.workbench.CustomerSupportScreenKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CustomerSupportScreenKt.CustomerSupportScreen$lambda$3$lambda$2(chat, uiLanguage, uiCatalog, (String) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            } else {
                objRememberedValue2 = new Function1() { // from class: com.example.xie.workbench.CustomerSupportScreenKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CustomerSupportScreenKt.CustomerSupportScreen$lambda$3$lambda$2(chat, uiLanguage, uiCatalog, (String) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            function1 = (Function1) objRememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1605895838, "CC(remember):CustomerSupportScreen.kt#9igjgp");
            if ((i3 & 112) == 32) {
                z3 = true;
            } else {
                z3 = false;
            }
            boolean zChangedInstance2 = z3 | composerStartRestartGroup.changedInstance(context);
            if (i4 == 4) {
                z4 = true;
            } else {
                z4 = false;
            }
            z5 = zChangedInstance2 | z4;
            customerSupportScreenKt$CustomerSupportScreen$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (z5) {
                customerSupportScreenKt$CustomerSupportScreen$1$1RememberedValue = new CustomerSupportScreenKt$CustomerSupportScreen$1$1(serverProfile3, context, chat, null);
                composerStartRestartGroup.updateRememberedValue(customerSupportScreenKt$CustomerSupportScreen$1$1RememberedValue);
            } else {
                customerSupportScreenKt$CustomerSupportScreen$1$1RememberedValue = new CustomerSupportScreenKt$CustomerSupportScreen$1$1(serverProfile3, context, chat, null);
                composerStartRestartGroup.updateRememberedValue(customerSupportScreenKt$CustomerSupportScreen$1$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            EffectsKt.LaunchedEffect(chat, serverProfile3, (Function2) customerSupportScreenKt$CustomerSupportScreen$1$1RememberedValue, composerStartRestartGroup, i3 & 126);
            strUiText = LocalizedUiKt.uiText("客服聊天记录", composerStartRestartGroup, 6);
            strUiText2 = LocalizedUiKt.uiText("输入您的问题", composerStartRestartGroup, 6);
            Integer numValueOf2 = Integer.valueOf(chat.getExchanges().size());
            Object objLastOrNull2 = CollectionsKt.lastOrNull((List<? extends Object>) chat.getExchanges());
            ServerProfile serverProfile5 = serverProfile3;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1605883933, "CC(remember):CustomerSupportScreen.kt#9igjgp");
            if (i4 == 4) {
                z6 = true;
            } else {
                z6 = false;
            }
            zChanged3 = z6 | composerStartRestartGroup.changed(lazyListStateRememberLazyListState);
            customerSupportScreenKt$CustomerSupportScreen$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged3) {
                customerSupportScreenKt$CustomerSupportScreen$2$1RememberedValue = new CustomerSupportScreenKt$CustomerSupportScreen$2$1(chat, lazyListStateRememberLazyListState, null);
                composerStartRestartGroup.updateRememberedValue(customerSupportScreenKt$CustomerSupportScreen$2$1RememberedValue);
            } else {
                customerSupportScreenKt$CustomerSupportScreen$2$1RememberedValue = new CustomerSupportScreenKt$CustomerSupportScreen$2$1(chat, lazyListStateRememberLazyListState, null);
                composerStartRestartGroup.updateRememberedValue(customerSupportScreenKt$CustomerSupportScreen$2$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            EffectsKt.LaunchedEffect(numValueOf2, objLastOrNull2, (Function2) customerSupportScreenKt$CustomerSupportScreen$2$1RememberedValue, composerStartRestartGroup, 0);
            Modifier modifierTestTag4 = TestTagKt.testTag(PaddingKt.m1449paddingVpY3zN4$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), C1364Dp.m8149constructorimpl(18.0f), 0.0f, 2, null), "customer_support");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierTestTag4);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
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
            Composer composerM4636constructorimpl4 = Updater.m4636constructorimpl(composerStartRestartGroup);
            Updater.m4644setimpl(composerM4636constructorimpl4, measurePolicyColumnMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(composerM4636constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(composerM4636constructorimpl4, Integer.valueOf(iHashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(composerM4636constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(composerM4636constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1084422236, "C45@2181L42,46@2396L2533,45@2125L2804,81@4938L1341:CustomerSupportScreen.kt#o00eoc");
            Modifier modifierFillMaxWidth$default3 = SizeKt.fillMaxWidth$default(ColumnScope.weight$default(columnScopeInstance3, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 727715703, "CC(remember):CustomerSupportScreen.kt#9igjgp");
            zChanged4 = composerStartRestartGroup.changed(strUiText);
            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChanged4) {
                objRememberedValue3 = new Function1() { // from class: com.example.xie.workbench.CustomerSupportScreenKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CustomerSupportScreenKt.CustomerSupportScreen$lambda$31$lambda$7$lambda$6(strUiText, (SemanticsPropertyReceiver) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            } else {
                objRememberedValue3 = new Function1() { // from class: com.example.xie.workbench.CustomerSupportScreenKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CustomerSupportScreenKt.CustomerSupportScreen$lambda$31$lambda$7$lambda$6(strUiText, (SemanticsPropertyReceiver) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Modifier modifierTestTag5 = TestTagKt.testTag(SemanticsModifierKt.semantics$default(modifierFillMaxWidth$default3, false, (Function1) objRememberedValue3, 1, null), "support_conversation");
            PaddingValues paddingValuesM1444PaddingValuesa9UjIt4$default2 = PaddingKt.m1444PaddingValuesa9UjIt4$default(0.0f, C1364Dp.m8149constructorimpl(8.0f), 0.0f, C1364Dp.m8149constructorimpl(16.0f), 5, null);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_7 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(18.0f));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 727725074, "CC(remember):CustomerSupportScreen.kt#9igjgp");
            if (i4 == 4) {
                z7 = true;
            } else {
                z7 = false;
            }
            zChanged5 = z7 | composerStartRestartGroup.changed(function1) | composerStartRestartGroup.changed(uiLanguage3.ordinal()) | composerStartRestartGroup.changedInstance(uiCatalog);
            objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (zChanged5) {
                objRememberedValue4 = new Function1() { // from class: com.example.xie.workbench.CustomerSupportScreenKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CustomerSupportScreenKt.CustomerSupportScreen$lambda$31$lambda$21$lambda$20(chat, function1, uiLanguage, uiCatalog, (LazyListScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            } else {
                objRememberedValue4 = new Function1() { // from class: com.example.xie.workbench.CustomerSupportScreenKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CustomerSupportScreenKt.CustomerSupportScreen$lambda$31$lambda$21$lambda$20(chat, function1, uiLanguage, uiCatalog, (LazyListScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            LazyDslKt.LazyColumn(modifierTestTag5, lazyListStateRememberLazyListState, paddingValuesM1444PaddingValuesa9UjIt4$default2, false, horizontalOrVerticalM1317spacedBy0680j_7, null, null, false, null, (Function1) objRememberedValue4, composerStartRestartGroup, 24960, Videoio.CAP_PROP_XI_CC_MATRIX_21);
            Modifier modifierM1451paddingqDBjuR0$default2 = PaddingKt.m1451paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, 0.0f, 0.0f, C1364Dp.m8149constructorimpl(12.0f), 7, null);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_8 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(6.0f));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy4 = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_8, Alignment.INSTANCE.getStart(), composerStartRestartGroup, 6);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap5 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1451paddingqDBjuR0$default2);
            constructor2 = ComposeUiNode.INSTANCE.getConstructor();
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
            Composer composerM4636constructorimpl5 = Updater.m4636constructorimpl(composerStartRestartGroup);
            Updater.m4644setimpl(composerM4636constructorimpl5, measurePolicyColumnMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(composerM4636constructorimpl5, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(composerM4636constructorimpl5, Integer.valueOf(iHashCode5), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(composerM4636constructorimpl5, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(composerM4636constructorimpl5, modifierMaterializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance4 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1139214991, "C83@5245L35,84@5354L251,82@5088L82,82@5058L663,90@5734L535:CustomerSupportScreen.kt#o00eoc");
            String draft2 = chat.getDraft();
            Modifier modifierM1481heightInVpY3zN4$default2 = SizeKt.m1481heightInVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, C1364Dp.m8149constructorimpl(140.0f), 1, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 794539930, "CC(remember):CustomerSupportScreen.kt#9igjgp");
            zChanged6 = composerStartRestartGroup.changed(strUiText2);
            objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (zChanged6) {
                objRememberedValue5 = new Function1() { // from class: com.example.xie.workbench.CustomerSupportScreenKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CustomerSupportScreenKt.CustomerSupportScreen$lambda$31$lambda$30$lambda$23$lambda$22(strUiText2, (SemanticsPropertyReceiver) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            } else {
                objRememberedValue5 = new Function1() { // from class: com.example.xie.workbench.CustomerSupportScreenKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CustomerSupportScreenKt.CustomerSupportScreen$lambda$31$lambda$30$lambda$23$lambda$22(strUiText2, (SemanticsPropertyReceiver) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Modifier modifierTestTag6 = TestTagKt.testTag(SemanticsModifierKt.semantics$default(modifierM1481heightInVpY3zN4$default2, false, (Function1) objRememberedValue5, 1, null), "support_question_input");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 794543634, "CC(remember):CustomerSupportScreen.kt#9igjgp");
            if (i4 == 4) {
                z8 = true;
            } else {
                z8 = false;
            }
            zChanged7 = z8 | composerStartRestartGroup.changed(function1);
            objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (zChanged7) {
                customerSupportChat2 = chat;
                objRememberedValue6 = (Function1) new Function1<KeyEvent, Boolean>() { // from class: com.example.xie.workbench.CustomerSupportScreenKt$CustomerSupportScreen$3$3$2$1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Boolean invoke(KeyEvent keyEvent) {
                        return m8609invokeZmokQxo(keyEvent.m6511unboximpl());
                    }

                    /* JADX INFO: renamed from: invoke-ZmokQxo, reason: not valid java name */
                    public final Boolean m8609invokeZmokQxo(android.view.KeyEvent event) {
                        boolean z11;
                        Intrinsics.checkNotNullParameter(event, "event");
                        if (KeyEventType.m6515equalsimpl0(KeyEvent_androidKt.m6523getTypeZmokQxo(event), KeyEventType.INSTANCE.m6519getKeyDownCS__XNY()) && Key.m6214equalsimpl0(KeyEvent_androidKt.m6522getKeyZmokQxo(event), Key.INSTANCE.m6300getEnterEK5gGoQ()) && KeyEvent_androidKt.m6526isCtrlPressedZmokQxo(event)) {
                            CustomerSupportChat.send$default(customerSupportChat2, null, null, function1, 3, null);
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        return Boolean.valueOf(z11);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
            } else {
                customerSupportChat2 = chat;
                objRememberedValue6 = (Function1) new Function1<KeyEvent, Boolean>() { // from class: com.example.xie.workbench.CustomerSupportScreenKt$CustomerSupportScreen$3$3$2$1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Boolean invoke(KeyEvent keyEvent) {
                        return m8609invokeZmokQxo(keyEvent.m6511unboximpl());
                    }

                    /* JADX INFO: renamed from: invoke-ZmokQxo, reason: not valid java name */
                    public final Boolean m8609invokeZmokQxo(android.view.KeyEvent event) {
                        boolean z11;
                        Intrinsics.checkNotNullParameter(event, "event");
                        if (KeyEventType.m6515equalsimpl0(KeyEvent_androidKt.m6523getTypeZmokQxo(event), KeyEventType.INSTANCE.m6519getKeyDownCS__XNY()) && Key.m6214equalsimpl0(KeyEvent_androidKt.m6522getKeyZmokQxo(event), Key.INSTANCE.m6300getEnterEK5gGoQ()) && KeyEvent_androidKt.m6526isCtrlPressedZmokQxo(event)) {
                            CustomerSupportChat.send$default(customerSupportChat2, null, null, function1, 3, null);
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        return Boolean.valueOf(z11);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Modifier modifierOnPreviewKeyEvent2 = KeyInputModifierKt.onPreviewKeyEvent(modifierTestTag6, (Function1) objRememberedValue6);
            RoundedCornerShape roundedCornerShapeM1755RoundedCornerShape0680j_5 = RoundedCornerShapeKt.m1755RoundedCornerShape0680j_4(C1364Dp.m8149constructorimpl(12.0f));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 794534953, "CC(remember):CustomerSupportScreen.kt#9igjgp");
            if (i4 == 4) {
                z9 = true;
            } else {
                z9 = false;
            }
            objRememberedValue7 = composerStartRestartGroup.rememberedValue();
            if (z9) {
                objRememberedValue7 = new Function1() { // from class: com.example.xie.workbench.CustomerSupportScreenKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CustomerSupportScreenKt.CustomerSupportScreen$lambda$31$lambda$30$lambda$26$lambda$25(customerSupportChat2, (String) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
            } else {
                objRememberedValue7 = new Function1() { // from class: com.example.xie.workbench.CustomerSupportScreenKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CustomerSupportScreenKt.CustomerSupportScreen$lambda$31$lambda$30$lambda$26$lambda$25(customerSupportChat2, (String) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            OutlinedTextFieldKt.OutlinedTextField(draft2, (Function1<? super String, Unit>) objRememberedValue7, modifierOnPreviewKeyEvent2, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$CustomerSupportScreenKt.INSTANCE.m8574getLambda$2006236610$app(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, false, 4, 2, (MutableInteractionSource) null, (Shape) roundedCornerShapeM1755RoundedCornerShape0680j_5, (TextFieldColors) null, composerStartRestartGroup, 12582912, 905969664, 0, 5504888);
            Modifier modifierFillMaxWidth$default4 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_9 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(12.0f));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_9, centerVertically2, composerStartRestartGroup, 54);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap6 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier6 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxWidth$default4);
            constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor3);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM4636constructorimpl6 = Updater.m4636constructorimpl(composerStartRestartGroup);
            Updater.m4644setimpl(composerM4636constructorimpl6, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(composerM4636constructorimpl6, currentCompositionLocalMap6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(composerM4636constructorimpl6, Integer.valueOf(iHashCode6), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(composerM4636constructorimpl6, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(composerM4636constructorimpl6, modifierMaterializeModifier6, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1610606811, "C91@5995L10,91@5882L170,92@6076L36,92@6069L186:CustomerSupportScreen.kt#o00eoc");
            LocalizedUiKt.m8673UiTextIbK3jfQ(chat.getDraft().length() + " / 1000", TestTagKt.testTag(RowScope.weight$default(rowScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null), "support_question_count"), CloudColors.INSTANCE.m8559getMuted0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, MaterialTheme.$stable).getBodySmall(), false, composerStartRestartGroup, KyberEngine.KyberPolyBytes, 12582912, 65528);
            composerStartRestartGroup = composerStartRestartGroup;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1853076247, "CC(remember):CustomerSupportScreen.kt#9igjgp");
            if (i4 == 4) {
                z10 = true;
            } else {
                z10 = false;
            }
            zChanged8 = composerStartRestartGroup.changed(function1) | z10;
            objRememberedValue8 = composerStartRestartGroup.rememberedValue();
            if (zChanged8) {
                customerSupportChat = chat;
                objRememberedValue8 = new Function0() { // from class: com.example.xie.workbench.CustomerSupportScreenKt$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CustomerSupportScreenKt.m97x3c8aef87(customerSupportChat, function1);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
            } else {
                customerSupportChat = chat;
                objRememberedValue8 = new Function0() { // from class: com.example.xie.workbench.CustomerSupportScreenKt$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CustomerSupportScreenKt.m97x3c8aef87(customerSupportChat, function1);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ButtonKt.Button((Function0) objRememberedValue8, TestTagKt.testTag(SizeKt.m1481heightInVpY3zN4$default(Modifier.INSTANCE, C1364Dp.m8149constructorimpl(48.0f), 0.0f, 2, null), "support_send"), !StringsKt.isBlank(customerSupportChat.getDraft()), null, null, null, null, null, null, ComposableSingletons$CustomerSupportScreenKt.INSTANCE.getLambda$110042947$app(), composerStartRestartGroup, 805306416, 504);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            serverProfile2 = serverProfile5;
        } else {
            customerSupportChat = chat;
            composerStartRestartGroup.skipToGroupEnd();
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.CustomerSupportScreenKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CustomerSupportScreenKt.CustomerSupportScreen$lambda$32(customerSupportChat, serverProfile2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final String CustomerSupportScreen$lambda$3$lambda$2(CustomerSupportChat customerSupportChat, final UiLanguage uiLanguage, final UiCatalog uiCatalog, String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        return customerSupportChat.localize(text, uiLanguage.name(), new Function1() { // from class: com.example.xie.workbench.CustomerSupportScreenKt$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CustomerSupportScreenKt.CustomerSupportScreen$lambda$3$lambda$2$lambda$1(uiCatalog, uiLanguage, (String) obj);
            }
        });
    }

    static final String CustomerSupportScreen$lambda$3$lambda$2$lambda$1(UiCatalog uiCatalog, UiLanguage uiLanguage, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return uiCatalog.translate(it, uiLanguage);
    }

    static final Unit CustomerSupportScreen$lambda$31$lambda$7$lambda$6(String str, SemanticsPropertyReceiver semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        SemanticsPropertiesKt.setContentDescription(semantics, str);
        return Unit.INSTANCE;
    }

    static final Unit CustomerSupportScreen$lambda$31$lambda$21$lambda$20(final CustomerSupportChat customerSupportChat, final Function1 function1, final UiLanguage uiLanguage, final UiCatalog uiCatalog, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(1165864792, true, new Function3() { // from class: com.example.xie.workbench.CustomerSupportScreenKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return CustomerSupportScreenKt.CustomerSupportScreen$lambda$31$lambda$21$lambda$20$lambda$17(customerSupportChat, function1, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 3, null);
        final SnapshotStateList<CustomerSupportChat.Exchange> exchanges = customerSupportChat.getExchanges();
        LazyColumn.items(exchanges.size(), null, new Function1<Integer, Object>() { // from class: com.example.xie.workbench.CustomerSupportScreenKt$CustomerSupportScreen$lambda$31$lambda$21$lambda$20$$inlined$itemsIndexed$default$2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i) {
                exchanges.get(i);
                return null;
            }
        }, ComposableLambdaKt.composableLambdaInstance(2039820996, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.example.xie.workbench.CustomerSupportScreenKt$CustomerSupportScreen$lambda$31$lambda$21$lambda$20$$inlined$itemsIndexed$default$3
            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Integer num, Composer composer, Integer num2) {
                invoke(lazyItemScope, num.intValue(), composer, num2.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(LazyItemScope lazyItemScope, final int i, Composer composer, int i2) {
                int i3;
                ComposerKt.sourceInformation(composer, "CN(it)214@10668L26:LazyDsl.kt#428nma");
                if ((i2 & 6) == 0) {
                    i3 = (composer.changed(lazyItemScope) ? 4 : 2) | i2;
                } else {
                    i3 = i2;
                }
                if ((i2 & 48) == 0) {
                    i3 |= composer.changed(i) ? 32 : 16;
                }
                if (!composer.shouldExecute((i3 & 147) != 146, i3 & 1)) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(2039820996, i3, -1, "androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:214)");
                }
                final CustomerSupportChat.Exchange exchange = (CustomerSupportChat.Exchange) exchanges.get(i);
                composer.startReplaceGroup(1571926492);
                ComposerKt.sourceInformation(composer, "CN(index,exchange)*70@3942L86,71@4064L841,71@4045L860:CustomerSupportScreen.kt#o00eoc");
                ComposerKt.sourceInformationMarkerStart(composer, 1020539087, "CC(remember):CustomerSupportScreen.kt#9igjgp");
                boolean zChangedInstance = composer.changedInstance(exchange) | composer.changed(uiLanguage.ordinal()) | composer.changedInstance(uiCatalog);
                Object objRememberedValue = composer.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    final UiLanguage uiLanguage2 = uiLanguage;
                    final UiCatalog uiCatalog2 = uiCatalog;
                    objRememberedValue = (Function1) new Function1<String, String>() { // from class: com.example.xie.workbench.CustomerSupportScreenKt$CustomerSupportScreen$3$2$1$2$translateHistory$1$1
                        @Override // kotlin.jvm.functions.Function1
                        public final String invoke(String text) {
                            Intrinsics.checkNotNullParameter(text, "text");
                            CustomerSupportChat.Exchange exchange2 = exchange;
                            String strName = uiLanguage2.name();
                            final UiCatalog uiCatalog3 = uiCatalog2;
                            final UiLanguage uiLanguage3 = uiLanguage2;
                            return exchange2.localize(text, strName, new Function1<String, String>() { // from class: com.example.xie.workbench.CustomerSupportScreenKt$CustomerSupportScreen$3$2$1$2$translateHistory$1$1.1
                                @Override // kotlin.jvm.functions.Function1
                                public final String invoke(String it) {
                                    Intrinsics.checkNotNullParameter(it, "it");
                                    return uiCatalog3.translate(it, uiLanguage3);
                                }
                            });
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                final Function1 function2 = (Function1) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composer);
                SelectionContainerKt.SelectionContainer(null, ComposableLambdaKt.rememberComposableLambda(1280091638, true, new Function2<Composer, Integer, Unit>() { // from class: com.example.xie.workbench.CustomerSupportScreenKt$CustomerSupportScreen$3$2$1$2$1
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                        invoke(composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i4) {
                        Function1<String, String> function3;
                        String question;
                        ComposerKt.sourceInformation(composer2, "C72@4086L801:CustomerSupportScreen.kt#o00eoc");
                        if (!composer2.shouldExecute((i4 & 3) != 2, i4 & 1)) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1280091638, i4, -1, "com.example.xie.workbench.CustomerSupportScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CustomerSupportScreen.kt:72)");
                        }
                        Modifier modifierTestTag = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "support_exchange_" + i);
                        Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(8.0f));
                        CustomerSupportChat.Exchange exchange2 = exchange;
                        Function1<String, String> function4 = function2;
                        int i5 = i;
                        ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer2, 6);
                        ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                        CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer2, modifierTestTag);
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
                        ComposerKt.sourceInformationMarkerStart(composer2, -485302905, "C73@4261L10,73@4229L76,74@4502L10,74@4330L213,75@4601L10,75@4568L77,76@4762L38,76@4824L10,76@4670L195:CustomerSupportScreen.kt#o00eoc");
                        LocalizedUiKt.m8673UiTextIbK3jfQ("我", null, CloudColors.INSTANCE.m8552getBlueStrong0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getLabelLarge(), false, composer2, 390, 0, 196602);
                        if (exchange2.getLocalizeQuestion()) {
                            function3 = function4;
                            question = function3.invoke(exchange2.getQuestion());
                        } else {
                            function3 = function4;
                            question = exchange2.getQuestion();
                        }
                        LocalizedUiKt.m8673UiTextIbK3jfQ(question, TestTagKt.testTag(Modifier.INSTANCE, "support_exchange_question_" + i5), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodyMedium(), false, composer2, 0, 12582912, 65532);
                        LocalizedUiKt.m8673UiTextIbK3jfQ("小金", null, CloudColors.INSTANCE.m8552getBlueStrong0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getLabelLarge(), false, composer2, 390, 0, 196602);
                        String strInvoke = function3.invoke(exchange2.getAnswer());
                        Modifier modifierTestTag2 = TestTagKt.testTag(Modifier.INSTANCE, "support_answer_" + i5);
                        ComposerKt.sourceInformationMarkerStart(composer2, 538550854, "CC(remember):CustomerSupportScreen.kt#9igjgp");
                        CustomerSupportScreenKt$CustomerSupportScreen$3$2$1$2$1$1$1$1 customerSupportScreenKt$CustomerSupportScreen$3$2$1$2$1$1$1$1RememberedValue = composer2.rememberedValue();
                        if (customerSupportScreenKt$CustomerSupportScreen$3$2$1$2$1$1$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                            customerSupportScreenKt$CustomerSupportScreen$3$2$1$2$1$1$1$1RememberedValue = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: com.example.xie.workbench.CustomerSupportScreenKt$CustomerSupportScreen$3$2$1$2$1$1$1$1
                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                    invoke2(semanticsPropertyReceiver);
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(SemanticsPropertyReceiver semantics) {
                                    Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                                    SemanticsPropertiesKt.m7386setLiveRegionhR3wRGc(semantics, LiveRegionMode.INSTANCE.m7360getPolite0phEisY());
                                }
                            };
                            composer2.updateRememberedValue(customerSupportScreenKt$CustomerSupportScreen$3$2$1$2$1$1$1$1RememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        LocalizedUiKt.m8673UiTextIbK3jfQ(strInvoke, SemanticsModifierKt.semantics$default(modifierTestTag2, false, (Function1) customerSupportScreenKt$CustomerSupportScreen$3$2$1$2$1$1$1$1RememberedValue, 1, null), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodyMedium(), false, composer2, 0, 12582912, 65532);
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
                }, composer, 54), composer, 48, 1);
                composer.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }));
        return Unit.INSTANCE;
    }

    static final Unit CustomerSupportScreen$lambda$31$lambda$21$lambda$20$lambda$17(final CustomerSupportChat customerSupportChat, final Function1 function1, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C48@2433L1373:CustomerSupportScreen.kt#o00eoc");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1165864792, i, -1, "com.example.xie.workbench.CustomerSupportScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CustomerSupportScreen.kt:48)");
            }
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(12.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer, 6);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, companion);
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
            ComposerKt.sourceInformationMarkerStart(composer, -1544256314, "C49@2555L10,49@2513L64,50@2633L10,50@2598L57,51@2695L1093,51@2676L1112:CustomerSupportScreen.kt#o00eoc");
            LocalizedUiKt.m8673UiTextIbK3jfQ("我是您的Ai客服~小金", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getTitleLarge(), false, composer, 6, 0, 196606);
            LocalizedUiKt.m8673UiTextIbK3jfQ("猜你想问", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getTitleSmall(), false, composer, 6, 0, 196606);
            BoxWithConstraintsKt.BoxWithConstraints(null, null, false, ComposableLambdaKt.rememberComposableLambda(-1164897012, true, new Function3() { // from class: com.example.xie.workbench.CustomerSupportScreenKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return CustomerSupportScreenKt.m94xaf520e9d(customerSupportChat, function1, (BoxWithConstraintsScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer, 54), composer, 3072, 7);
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

    /* JADX INFO: renamed from: CustomerSupportScreen$lambda$31$lambda$21$lambda$20$lambda$17$lambda$16$lambda$15 */
    static final Unit m94xaf520e9d(final CustomerSupportChat customerSupportChat, final Function1 function1, BoxWithConstraintsScope BoxWithConstraints, Composer composer, int i) {
        Composer composer2 = composer;
        Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
        ComposerKt.sourceInformation(composer2, "C53@2791L975:CustomerSupportScreen.kt#o00eoc");
        int i2 = (i & 6) == 0 ? i | (composer2.changed(BoxWithConstraints) ? 4 : 2) : i;
        if (composer2.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1164897012, i2, -1, "com.example.xie.workbench.CustomerSupportScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CustomerSupportScreen.kt:52)");
            }
            int i3 = C1364Dp.m8148compareTo0680j_4(BoxWithConstraints.mo1343getMaxWidthD9Ej5fM(), C1364Dp.m8149constructorimpl(300.0f)) < 0 ? 1 : 2;
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(8.0f));
            ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            int i4 = 6;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer2, 6);
            int i5 = -1159599143;
            String str = "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh";
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer2, companion);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int i6 = -553112988;
            String str2 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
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
            String str3 = "C:CustomerSupportScreen.kt#o00eoc";
            ComposerKt.sourceInformationMarkerStart(composer2, -1123065969, "C:CustomerSupportScreen.kt#o00eoc");
            composer2.startReplaceGroup(-1560247534);
            ComposerKt.sourceInformation(composer2, "*55@2961L749");
            for (List<CustomerSupportArticle> list : CollectionsKt.chunked(customerSupportChat.getSuggestions(), i3)) {
                Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_5 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(8.0f));
                ComposerKt.sourceInformationMarkerStart(composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Modifier.Companion companion2 = Modifier.INSTANCE;
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_5, Alignment.INSTANCE.getTop(), composer2, i4);
                ComposerKt.sourceInformationMarkerStart(composer2, i5, str);
                int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer2, companion2);
                Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer2, i6, str2);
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
                ComposerKt.sourceInformationMarkerStart(composer2, 864722521, str3);
                composer2.startReplaceGroup(-803389594);
                ComposerKt.sourceInformation(composer2, "*57@3135L40,59@3454L184,57@3120L518");
                for (final CustomerSupportArticle customerSupportArticle : list) {
                    ComposerKt.sourceInformationMarkerStart(composer2, -1593182135, "CC(remember):CustomerSupportScreen.kt#9igjgp");
                    boolean zChanged = composer2.changed(customerSupportChat) | composer2.changedInstance(customerSupportArticle);
                    Object objRememberedValue = composer2.rememberedValue();
                    if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function0() { // from class: com.example.xie.workbench.CustomerSupportScreenKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CustomerSupportScreenKt.m96xaf2916c6(customerSupportChat, customerSupportArticle);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ButtonKt.OutlinedButton((Function0) objRememberedValue, TestTagKt.testTag(SizeKt.m1481heightInVpY3zN4$default(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), C1364Dp.m8149constructorimpl(48.0f), 0.0f, 2, null), "support_question_" + customerSupportArticle.getId()), false, RoundedCornerShapeKt.m1755RoundedCornerShape0680j_4(C1364Dp.m8149constructorimpl(12.0f)), null, null, null, PaddingKt.m1441PaddingValuesYgX7TsA(C1364Dp.m8149constructorimpl(8.0f), C1364Dp.m8149constructorimpl(10.0f)), null, ComposableLambdaKt.rememberComposableLambda(935617327, true, new Function3() { // from class: com.example.xie.workbench.CustomerSupportScreenKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return CustomerSupportScreenKt.m95x8f39ee3f(function1, customerSupportArticle, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, composer2, 54), composer2, 817889280, 372);
                    composer2 = composer;
                    i6 = -553112988;
                    str3 = str3;
                    str = str;
                    str2 = str2;
                    i4 = 6;
                }
                composer.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer2 = composer;
                i5 = -1159599143;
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

    /* JADX INFO: renamed from: CustomerSupportScreen$lambda$31$lambda$21$lambda$20$lambda$17$lambda$16$lambda$15$lambda$14$lambda$13$lambda$12$lambda$11$lambda$9$lambda$8 */
    static final Unit m96xaf2916c6(CustomerSupportChat customerSupportChat, CustomerSupportArticle customerSupportArticle) {
        CustomerSupportChat.send$default(customerSupportChat, customerSupportArticle.getQuestion(), customerSupportArticle, null, 4, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: CustomerSupportScreen$lambda$31$lambda$21$lambda$20$lambda$17$lambda$16$lambda$15$lambda$14$lambda$13$lambda$12$lambda$11$lambda$10 */
    static final Unit m95x8f39ee3f(Function1 function1, CustomerSupportArticle customerSupportArticle, RowScope OutlinedButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(OutlinedButton, "$this$OutlinedButton");
        ComposerKt.sourceInformation(composer, "C60@3556L10,60@3500L96:CustomerSupportScreen.kt#o00eoc");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(935617327, i, -1, "com.example.xie.workbench.CustomerSupportScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CustomerSupportScreen.kt:60)");
            }
            LocalizedUiKt.m8673UiTextIbK3jfQ((String) function1.invoke(customerSupportArticle.getQuestion()), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodySmall(), false, composer, 0, 12582912, 65534);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit CustomerSupportScreen$lambda$31$lambda$30$lambda$26$lambda$25(CustomerSupportChat customerSupportChat, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.length() <= 1000) {
            customerSupportChat.setDraft(it);
        }
        return Unit.INSTANCE;
    }

    static final Unit CustomerSupportScreen$lambda$31$lambda$30$lambda$23$lambda$22(String str, SemanticsPropertyReceiver semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        SemanticsPropertiesKt.setContentDescription(semantics, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: CustomerSupportScreen$lambda$31$lambda$30$lambda$29$lambda$28$lambda$27 */
    static final Unit m97x3c8aef87(CustomerSupportChat customerSupportChat, Function1 function1) {
        CustomerSupportChat.send$default(customerSupportChat, null, null, function1, 3, null);
        return Unit.INSTANCE;
    }
}
