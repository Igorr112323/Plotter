package com.example.xie.workbench;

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
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.selection.SelectionContainerKt;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.p000ui.Alignment;
import androidx.compose.p000ui.ComposedModifierKt;
import androidx.compose.p000ui.Modifier;
import androidx.compose.p000ui.layout.MeasurePolicy;
import androidx.compose.p000ui.node.ComposeUiNode;
import androidx.compose.p000ui.platform.TestTagKt;
import androidx.compose.p000ui.semantics.LiveRegionMode;
import androidx.compose.p000ui.semantics.SemanticsModifierKt;
import androidx.compose.p000ui.semantics.SemanticsPropertiesKt;
import androidx.compose.p000ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.p000ui.unit.C0747Dp;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import com.example.xie.p003ui.theme.CloudColors;
import com.example.xie.workbench.CustomerSupportChat;
import com.example.xie.workbench.auth.ServerProfile;
import com.example.xie.workbench.localization.LocalizedUiKt;
import com.example.xie.workbench.localization.UiCatalog;
import com.example.xie.workbench.localization.UiLanguage;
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

/* compiled from: CustomerSupportScreen.kt */
@Metadata(m443d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a!\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0001¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, m444d2 = {"CustomerSupportScreen", "", "chat", "Lcom/example/xie/workbench/CustomerSupportChat;", Scopes.PROFILE, "Lcom/example/xie/workbench/auth/ServerProfile;", "(Lcom/example/xie/workbench/CustomerSupportChat;Lcom/example/xie/workbench/auth/ServerProfile;Landroidx/compose/runtime/Composer;II)V", "app"}, m445k = 2, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class CustomerSupportScreenKt {
    static final Unit CustomerSupportScreen$lambda$32(CustomerSupportChat customerSupportChat, ServerProfile serverProfile, int i, int i2, Composer composer, int i3) {
        CustomerSupportScreen(customerSupportChat, serverProfile, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x06eb  */
    /* JADX WARN: Removed duplicated region for block: B:115:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:138:0x06e1  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void CustomerSupportScreen(final com.example.xie.workbench.CustomerSupportChat r52, com.example.xie.workbench.auth.ServerProfile r53, androidx.compose.runtime.Composer r54, final int r55, final int r56) {
        /*
            Method dump skipped, instructions count: 1784
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.CustomerSupportScreenKt.CustomerSupportScreen(com.example.xie.workbench.CustomerSupportChat, com.example.xie.workbench.auth.ServerProfile, androidx.compose.runtime.Composer, int, int):void");
    }

    static final String CustomerSupportScreen$lambda$3$lambda$2(CustomerSupportChat customerSupportChat, final UiLanguage uiLanguage, final UiCatalog uiCatalog, String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        return customerSupportChat.localize(text, uiLanguage.name(), new Function1() { // from class: com.example.xie.workbench.CustomerSupportScreenKt$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CustomerSupportScreenKt.CustomerSupportScreen$lambda$3$lambda$2$lambda$1(UiCatalog.this, uiLanguage, (String) obj);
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
                return CustomerSupportScreenKt.CustomerSupportScreen$lambda$31$lambda$21$lambda$20$lambda$17(CustomerSupportChat.this, function1, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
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
                boolean changedInstance = composer.changedInstance(exchange) | composer.changed(uiLanguage.ordinal()) | composer.changedInstance(uiCatalog);
                Object rememberedValue = composer.rememberedValue();
                if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    final UiLanguage uiLanguage2 = uiLanguage;
                    final UiCatalog uiCatalog2 = uiCatalog;
                    rememberedValue = (Function1) new Function1<String, String>() { // from class: com.example.xie.workbench.CustomerSupportScreenKt$CustomerSupportScreen$3$2$1$2$translateHistory$1$1
                        @Override // kotlin.jvm.functions.Function1
                        public final String invoke(String text) {
                            Intrinsics.checkNotNullParameter(text, "text");
                            CustomerSupportChat.Exchange exchange2 = CustomerSupportChat.Exchange.this;
                            String name = uiLanguage2.name();
                            final UiCatalog uiCatalog3 = uiCatalog2;
                            final UiLanguage uiLanguage3 = uiLanguage2;
                            return exchange2.localize(text, name, new Function1<String, String>() { // from class: com.example.xie.workbench.CustomerSupportScreenKt$CustomerSupportScreen$3$2$1$2$translateHistory$1$1.1
                                @Override // kotlin.jvm.functions.Function1
                                public final String invoke(String it) {
                                    Intrinsics.checkNotNullParameter(it, "it");
                                    return UiCatalog.this.translate(it, uiLanguage3);
                                }
                            });
                        }
                    };
                    composer.updateRememberedValue(rememberedValue);
                }
                final Function1 function12 = (Function1) rememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composer);
                SelectionContainerKt.SelectionContainer(null, ComposableLambdaKt.rememberComposableLambda(1280091638, true, new Function2<Composer, Integer, Unit>() { // from class: com.example.xie.workbench.CustomerSupportScreenKt$CustomerSupportScreen$3$2$1$2$1
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                        invoke(composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i4) {
                        Function1<String, String> function13;
                        String question;
                        ComposerKt.sourceInformation(composer2, "C72@4086L801:CustomerSupportScreen.kt#o00eoc");
                        if (!composer2.shouldExecute((i4 & 3) != 2, i4 & 1)) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1280091638, i4, -1, "com.example.xie.workbench.CustomerSupportScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CustomerSupportScreen.kt:72)");
                        }
                        Modifier testTag = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "support_exchange_" + i);
                        Arrangement.HorizontalOrVertical m1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C0747Dp.m8149constructorimpl(8.0f));
                        CustomerSupportChat.Exchange exchange2 = exchange;
                        Function1<String, String> function14 = function12;
                        int i5 = i;
                        ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(m1317spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer2, 6);
                        ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                        CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                        Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer2, testTag);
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
                        ComposerKt.sourceInformationMarkerStart(composer2, -485302905, "C73@4261L10,73@4229L76,74@4502L10,74@4330L213,75@4601L10,75@4568L77,76@4762L38,76@4824L10,76@4670L195:CustomerSupportScreen.kt#o00eoc");
                        LocalizedUiKt.m8673UiTextIbK3jfQ("我", null, CloudColors.INSTANCE.m8552getBlueStrong0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getLabelLarge(), false, composer2, 390, 0, 196602);
                        if (exchange2.getLocalizeQuestion()) {
                            function13 = function14;
                            question = function13.invoke(exchange2.getQuestion());
                        } else {
                            function13 = function14;
                            question = exchange2.getQuestion();
                        }
                        LocalizedUiKt.m8673UiTextIbK3jfQ(question, TestTagKt.testTag(Modifier.INSTANCE, "support_exchange_question_" + i5), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodyMedium(), false, composer2, 0, 12582912, 65532);
                        LocalizedUiKt.m8673UiTextIbK3jfQ("小金", null, CloudColors.INSTANCE.m8552getBlueStrong0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getLabelLarge(), false, composer2, 390, 0, 196602);
                        String invoke = function13.invoke(exchange2.getAnswer());
                        Modifier testTag2 = TestTagKt.testTag(Modifier.INSTANCE, "support_answer_" + i5);
                        ComposerKt.sourceInformationMarkerStart(composer2, 538550854, "CC(remember):CustomerSupportScreen.kt#9igjgp");
                        CustomerSupportScreenKt$CustomerSupportScreen$3$2$1$2$1$1$1$1 rememberedValue2 = composer2.rememberedValue();
                        if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            rememberedValue2 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: com.example.xie.workbench.CustomerSupportScreenKt$CustomerSupportScreen$3$2$1$2$1$1$1$1
                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                    invoke2(semanticsPropertyReceiver);
                                    return Unit.INSTANCE;
                                }

                                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(SemanticsPropertyReceiver semantics) {
                                    Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                                    SemanticsPropertiesKt.m7386setLiveRegionhR3wRGc(semantics, LiveRegionMode.INSTANCE.m7360getPolite0phEisY());
                                }
                            };
                            composer2.updateRememberedValue(rememberedValue2);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        LocalizedUiKt.m8673UiTextIbK3jfQ(invoke, SemanticsModifierKt.semantics$default(testTag2, false, (Function1) rememberedValue2, 1, null), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodyMedium(), false, composer2, 0, 12582912, 65532);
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
            Arrangement.HorizontalOrVertical m1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C0747Dp.m8149constructorimpl(12.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(m1317spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer, 6);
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
            Updater.m4644setimpl(m4636constructorimpl, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(m4636constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(m4636constructorimpl, Integer.valueOf(hashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(m4636constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(m4636constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -1544256314, "C49@2555L10,49@2513L64,50@2633L10,50@2598L57,51@2695L1093,51@2676L1112:CustomerSupportScreen.kt#o00eoc");
            LocalizedUiKt.m8673UiTextIbK3jfQ("我是您的Ai客服~小金", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getTitleLarge(), false, composer, 6, 0, 196606);
            LocalizedUiKt.m8673UiTextIbK3jfQ("猜你想问", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getTitleSmall(), false, composer, 6, 0, 196606);
            BoxWithConstraintsKt.BoxWithConstraints(null, null, false, ComposableLambdaKt.rememberComposableLambda(-1164897012, true, new Function3() { // from class: com.example.xie.workbench.CustomerSupportScreenKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return CustomerSupportScreenKt.m94xaf520e9d(CustomerSupportChat.this, function1, (BoxWithConstraintsScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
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

    /* renamed from: CustomerSupportScreen$lambda$31$lambda$21$lambda$20$lambda$17$lambda$16$lambda$15 */
    static final Unit m94xaf520e9d(final CustomerSupportChat customerSupportChat, final Function1 function1, BoxWithConstraintsScope BoxWithConstraints, Composer composer, int i) {
        Composer composer2 = composer;
        Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
        ComposerKt.sourceInformation(composer2, "C53@2791L975:CustomerSupportScreen.kt#o00eoc");
        int i2 = (i & 6) == 0 ? i | (composer2.changed(BoxWithConstraints) ? 4 : 2) : i;
        if (composer2.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1164897012, i2, -1, "com.example.xie.workbench.CustomerSupportScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CustomerSupportScreen.kt:52)");
            }
            int i3 = C0747Dp.m8148compareTo0680j_4(BoxWithConstraints.mo1343getMaxWidthD9Ej5fM(), C0747Dp.m8149constructorimpl(300.0f)) < 0 ? 1 : 2;
            Arrangement.HorizontalOrVertical m1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C0747Dp.m8149constructorimpl(8.0f));
            ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            int i4 = 6;
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(m1317spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer2, 6);
            int i5 = -1159599143;
            String str = "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh";
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer2, companion);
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
            Composer m4636constructorimpl = Updater.m4636constructorimpl(composer2);
            Updater.m4644setimpl(m4636constructorimpl, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(m4636constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(m4636constructorimpl, Integer.valueOf(hashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(m4636constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(m4636constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            String str3 = "C:CustomerSupportScreen.kt#o00eoc";
            ComposerKt.sourceInformationMarkerStart(composer2, -1123065969, "C:CustomerSupportScreen.kt#o00eoc");
            composer2.startReplaceGroup(-1560247534);
            ComposerKt.sourceInformation(composer2, "*55@2961L749");
            for (List<CustomerSupportArticle> list : CollectionsKt.chunked(customerSupportChat.getSuggestions(), i3)) {
                Arrangement.HorizontalOrVertical m1317spacedBy0680j_42 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C0747Dp.m8149constructorimpl(8.0f));
                ComposerKt.sourceInformationMarkerStart(composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Modifier.Companion companion2 = Modifier.INSTANCE;
                MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(m1317spacedBy0680j_42, Alignment.INSTANCE.getTop(), composer2, i4);
                ComposerKt.sourceInformationMarkerStart(composer2, i5, str);
                int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer2, companion2);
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
                Composer m4636constructorimpl2 = Updater.m4636constructorimpl(composer2);
                Updater.m4644setimpl(m4636constructorimpl2, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4644setimpl(m4636constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4640initimpl(m4636constructorimpl2, Integer.valueOf(hashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4642reconcileimpl(m4636constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4644setimpl(m4636constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer2, 864722521, str3);
                composer2.startReplaceGroup(-803389594);
                ComposerKt.sourceInformation(composer2, "*57@3135L40,59@3454L184,57@3120L518");
                for (final CustomerSupportArticle customerSupportArticle : list) {
                    ComposerKt.sourceInformationMarkerStart(composer2, -1593182135, "CC(remember):CustomerSupportScreen.kt#9igjgp");
                    boolean changed = composer2.changed(customerSupportChat) | composer2.changedInstance(customerSupportArticle);
                    Object rememberedValue = composer2.rememberedValue();
                    if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                        rememberedValue = new Function0() { // from class: com.example.xie.workbench.CustomerSupportScreenKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CustomerSupportScreenKt.m96xaf2916c6(CustomerSupportChat.this, customerSupportArticle);
                            }
                        };
                        composer2.updateRememberedValue(rememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ButtonKt.OutlinedButton((Function0) rememberedValue, TestTagKt.testTag(SizeKt.m1481heightInVpY3zN4$default(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), C0747Dp.m8149constructorimpl(48.0f), 0.0f, 2, null), "support_question_" + customerSupportArticle.getId()), false, RoundedCornerShapeKt.m1755RoundedCornerShape0680j_4(C0747Dp.m8149constructorimpl(12.0f)), null, null, null, PaddingKt.m1441PaddingValuesYgX7TsA(C0747Dp.m8149constructorimpl(8.0f), C0747Dp.m8149constructorimpl(10.0f)), null, ComposableLambdaKt.rememberComposableLambda(935617327, true, new Function3() { // from class: com.example.xie.workbench.CustomerSupportScreenKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return CustomerSupportScreenKt.m95x8f39ee3f(Function1.this, customerSupportArticle, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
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

    /* renamed from: CustomerSupportScreen$lambda$31$lambda$21$lambda$20$lambda$17$lambda$16$lambda$15$lambda$14$lambda$13$lambda$12$lambda$11$lambda$9$lambda$8 */
    static final Unit m96xaf2916c6(CustomerSupportChat customerSupportChat, CustomerSupportArticle customerSupportArticle) {
        CustomerSupportChat.send$default(customerSupportChat, customerSupportArticle.getQuestion(), customerSupportArticle, null, 4, null);
        return Unit.INSTANCE;
    }

    /* renamed from: CustomerSupportScreen$lambda$31$lambda$21$lambda$20$lambda$17$lambda$16$lambda$15$lambda$14$lambda$13$lambda$12$lambda$11$lambda$10 */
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

    /* renamed from: CustomerSupportScreen$lambda$31$lambda$30$lambda$29$lambda$28$lambda$27 */
    static final Unit m97x3c8aef87(CustomerSupportChat customerSupportChat, Function1 function1) {
        CustomerSupportChat.send$default(customerSupportChat, null, null, function1, 3, null);
        return Unit.INSTANCE;
    }
}
