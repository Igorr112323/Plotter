package com.example.xie.workbench.fonts;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.p000ui.Alignment;
import androidx.compose.p000ui.ComposedModifierKt;
import androidx.compose.p000ui.Modifier;
import androidx.compose.p000ui.layout.MeasurePolicy;
import androidx.compose.p000ui.node.ComposeUiNode;
import androidx.compose.p000ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p000ui.platform.TestTagKt;
import androidx.compose.p000ui.unit.C1364Dp;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import com.example.xie.p003ui.theme.CloudColors;
import com.example.xie.workbench.ComponentsKt;
import com.example.xie.workbench.EditorSheetsKt;
import com.example.xie.workbench.auth.MembershipClient;
import com.example.xie.workbench.localization.LocalizedUiKt;
import com.tencent.p005mm.opensdk.constants.ConstantsAPI;
import com.tom_roush.pdfbox.contentstream.operator.OperatorName;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.reflect.KFunction;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import org.bouncycastle.pqc.crypto.crystals.kyber.KyberEngine;
import org.json.JSONException;
import org.json.JSONObject;
import org.opencv.videoio.Videoio;

/* JADX INFO: compiled from: FontPurchaseDialog.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\u001a\u001d\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0001¢\u0006\u0002\u0010\u0006¨\u0006\u0007²\u0006\n\u0010\b\u001a\u00020\tX\u008a\u008e\u0002²\u0006\n\u0010\n\u001a\u00020\tX\u008a\u008e\u0002"}, m444d2 = {"FontPurchaseDialog", "", OperatorName.SET_LINE_WIDTH, "Lcom/example/xie/workbench/fonts/FontWorkspace;", "editable", "", "(Lcom/example/xie/workbench/fonts/FontWorkspace;ZLandroidx/compose/runtime/Composer;I)V", "app", "provider", "", "quantity"}, m445k = 2, m446mv = {2, 2, 0}, m448xi = 48)
public final class FontPurchaseDialogKt {
    static final Unit FontPurchaseDialog$lambda$0(FontWorkspace fontWorkspace, boolean z, int i, Composer composer, int i2) {
        FontPurchaseDialog(fontWorkspace, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit FontPurchaseDialog$lambda$31(FontWorkspace fontWorkspace, boolean z, int i, Composer composer, int i2) {
        FontPurchaseDialog(fontWorkspace, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void FontPurchaseDialog(final FontWorkspace w, final boolean z, Composer composer, final int i) {
        int i2;
        Function2<? super Composer, ? super Integer, Unit> function2;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(w, "w");
        Composer composerStartRestartGroup = composer.startRestartGroup(-2019797066);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(FontPurchaseDialog)N(w,editable)21@892L23,21@876L39,22@976L46,22@936L86,23@1052L7,25@1118L20,25@1140L2771,25@1098L2813:FontPurchaseDialog.kt#z4vgs6");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(w) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? 32 : 16;
        }
        boolean z2 = false;
        if (!composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2019797066, i2, -1, "com.example.xie.workbench.fonts.FontPurchaseDialog (FontPurchaseDialog.kt:19)");
            }
            if (!w.getFontPurchaseOpen() || w.getGenerating()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup == null) {
                    return;
                } else {
                    function2 = new Function2() { // from class: com.example.xie.workbench.fonts.FontPurchaseDialogKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return FontPurchaseDialogKt.FontPurchaseDialog$lambda$0(w, z, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    };
                }
            } else {
                Object[] objArr = new Object[0];
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 300242637, "CC(remember):FontPurchaseDialog.kt#9igjgp");
                Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.example.xie.workbench.fonts.FontPurchaseDialogKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("支付宝", null, 2, null);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                final MutableState mutableState = (MutableState) RememberSaveableKt.rememberSaveable(objArr, (Function0) objRememberedValue, composerStartRestartGroup, 48);
                Object[] objArr2 = {Integer.valueOf(w.getFontPurchaseQuantity())};
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 300245348, "CC(remember):FontPurchaseDialog.kt#9igjgp");
                boolean zChangedInstance = composerStartRestartGroup.changedInstance(w);
                Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function0() { // from class: com.example.xie.workbench.fonts.FontPurchaseDialogKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(w.getFontPurchaseQuantity() + "次", null, 2, null);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                final MutableState mutableState2 = (MutableState) RememberSaveableKt.rememberSaveable(objArr2, (Function0) objRememberedValue2, composerStartRestartGroup, 0);
                ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume = composerStartRestartGroup.consume(localContext);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                final Context context = (Context) objConsume;
                if (z && !w.getBusy()) {
                    z2 = true;
                }
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 300249866, "CC(remember):FontPurchaseDialog.kt#9igjgp");
                boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(w);
                FontPurchaseDialogKt$FontPurchaseDialog$2$1 fontPurchaseDialogKt$FontPurchaseDialog$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance2 || fontPurchaseDialogKt$FontPurchaseDialog$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                    fontPurchaseDialogKt$FontPurchaseDialog$2$1RememberedValue = new FontPurchaseDialogKt$FontPurchaseDialog$2$1(w);
                    composerStartRestartGroup.updateRememberedValue(fontPurchaseDialogKt$FontPurchaseDialog$2$1RememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                final boolean z3 = z2;
                EditorSheetsKt.SheetFrame("购买造字次数", (Function0) ((KFunction) fontPurchaseDialogKt$FontPurchaseDialog$2$1RememberedValue), null, false, ComposableLambdaKt.rememberComposableLambda(-3662809, true, new Function3() { // from class: com.example.xie.workbench.fonts.FontPurchaseDialogKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return FontPurchaseDialogKt.FontPurchaseDialog$lambda$30(w, z3, mutableState, mutableState2, context, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, 24582, 12);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            scopeUpdateScopeEndRestartGroup.updateScope(function2);
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            function2 = new Function2() { // from class: com.example.xie.workbench.fonts.FontPurchaseDialogKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FontPurchaseDialogKt.FontPurchaseDialog$lambda$31(w, z, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            };
            scopeUpdateScopeEndRestartGroup.updateScope(function2);
        }
    }

    private static final String FontPurchaseDialog$lambda$3(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final String FontPurchaseDialog$lambda$7(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    static final Unit FontPurchaseDialog$lambda$30(final FontWorkspace fontWorkspace, boolean z, final MutableState mutableState, final MutableState mutableState2, final Context context, ColumnScope SheetFrame, Composer composer, int i) throws JSONException {
        char c;
        int i2;
        float f;
        String str;
        ColumnScopeInstance columnScopeInstance;
        JSONObject jSONObject;
        float f2;
        boolean z2;
        Composer composer2 = composer;
        Intrinsics.checkNotNullParameter(SheetFrame, "$this$SheetFrame");
        ComposerKt.sourceInformation(composer2, "C26@1150L2755:FontPurchaseDialog.kt#z4vgs6");
        if (composer2.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-3662809, i, -1, "com.example.xie.workbench.fonts.FontPurchaseDialog.<anonymous> (FontPurchaseDialog.kt:26)");
            }
            Modifier modifierTestTag = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "font_purchase_dialog");
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(12.0f));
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
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer2, 1884371415, "C:FontPurchaseDialog.kt#z4vgs6");
            String fontPurchaseMessage = fontWorkspace.getFontPurchaseMessage();
            if (fontPurchaseMessage == null) {
                composer2.startReplaceGroup(1884316388);
                composer2.endReplaceGroup();
                f = 0.0f;
                str = null;
                c = 0;
                i2 = 1;
                columnScopeInstance = columnScopeInstance2;
            } else {
                composer2.startReplaceGroup(1884316389);
                ComposerKt.sourceInformation(composer2, "*27@1385L10,27@1303L103");
                c = 0;
                i2 = 1;
                f = 0.0f;
                str = null;
                columnScopeInstance = columnScopeInstance2;
                LocalizedUiKt.m8673UiTextIbK3jfQ(fontPurchaseMessage, TestTagKt.testTag(Modifier.INSTANCE, "font_purchase_message"), CloudColors.INSTANCE.m8565getRed0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodySmall(), false, composer, Videoio.CAP_PROP_XI_DECIMATION_VERTICAL, 0, 196600);
                composer2 = composer;
                Unit unit = Unit.INSTANCE;
                composer2.endReplaceGroup();
                Unit unit2 = Unit.INSTANCE;
            }
            String error = fontWorkspace.getError();
            String str2 = (error == null || Intrinsics.areEqual(error, fontWorkspace.getFontPurchaseMessage())) ? str : error;
            if (str2 == null) {
                composer2.startReplaceGroup(1884483974);
                composer2.endReplaceGroup();
            } else {
                composer2.startReplaceGroup(1884483975);
                ComposerKt.sourceInformation(composer2, "*28@1552L10,28@1472L101");
                LocalizedUiKt.m8673UiTextIbK3jfQ(str2, TestTagKt.testTag(Modifier.INSTANCE, "font_purchase_error"), CloudColors.INSTANCE.m8565getRed0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodySmall(), false, composer, Videoio.CAP_PROP_XI_DECIMATION_VERTICAL, 0, 196600);
                composer2 = composer;
                Unit unit3 = Unit.INSTANCE;
                composer2.endReplaceGroup();
                Unit unit4 = Unit.INSTANCE;
            }
            if (fontWorkspace.getBusy()) {
                composer2.startReplaceGroup(1584814529);
                ComposerKt.sourceInformation(composer2, "29@1597L48");
                ProgressIndicatorKt.m3009LinearProgressIndicatorrIrjwxo(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, f, i2, str), 0L, 0L, 0, 0.0f, composer, 6, 30);
                composer2 = composer;
            } else {
                composer2.startReplaceGroup(1883023441);
            }
            composer2.endReplaceGroup();
            JSONObject paymentOrder = fontWorkspace.getPaymentOrder();
            if (paymentOrder == null) {
                composer2.startReplaceGroup(1884738330);
                ComposerKt.sourceInformation(composer2, "32@1844L13,32@1729L128,33@1991L13,33@1874L130,34@2113L119,34@2021L211");
                String strFontPurchaseDialog$lambda$3 = FontPurchaseDialog$lambda$3(mutableState);
                String[] strArr = new String[2];
                strArr[c] = "支付宝";
                strArr[i2] = "微信";
                List listListOf = CollectionsKt.listOf((Object[]) strArr);
                Modifier modifierTestTag2 = TestTagKt.testTag(Modifier.INSTANCE, "font_purchase_provider");
                ComposerKt.sourceInformationMarkerStart(composer2, 1584822398, "CC(remember):FontPurchaseDialog.kt#9igjgp");
                boolean zChanged = composer2.changed(mutableState);
                Object objRememberedValue = composer2.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function1() { // from class: com.example.xie.workbench.fonts.FontPurchaseDialogKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return FontPurchaseDialogKt.FontPurchaseDialog$lambda$30$lambda$29$lambda$14$lambda$13(mutableState, (String) obj);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                int i3 = i2;
                ComponentsKt.m8573ValuePickernXUVpJQ("支付方式", strFontPurchaseDialog$lambda$3, listListOf, null, z, modifierTestTag2, false, false, null, 0, null, false, (Function1) objRememberedValue, composer, 196998, 0, 4040);
                String strFontPurchaseDialog$lambda$7 = FontPurchaseDialog$lambda$7(mutableState2);
                IntRange intRange = new IntRange(i3, 5);
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRange, 10));
                Iterator<Integer> it = intRange.iterator();
                while (it.hasNext()) {
                    arrayList.add(((IntIterator) it).nextInt() + "次");
                }
                ArrayList arrayList2 = arrayList;
                Modifier modifierTestTag3 = TestTagKt.testTag(Modifier.INSTANCE, "font_purchase_quantity");
                ComposerKt.sourceInformationMarkerStart(composer, 1584827102, "CC(remember):FontPurchaseDialog.kt#9igjgp");
                boolean zChanged2 = composer.changed(mutableState2);
                Object objRememberedValue2 = composer.rememberedValue();
                if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function1() { // from class: com.example.xie.workbench.fonts.FontPurchaseDialogKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return FontPurchaseDialogKt.FontPurchaseDialog$lambda$30$lambda$29$lambda$17$lambda$16(mutableState2, (String) obj);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComponentsKt.m8573ValuePickernXUVpJQ("购买次数", strFontPurchaseDialog$lambda$7, arrayList2, null, z, modifierTestTag3, false, false, null, 0, null, false, (Function1) objRememberedValue2, composer, 196614, 0, 4040);
                Modifier modifierTestTag4 = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, i3, null), "create_font_payment");
                ComposerKt.sourceInformationMarkerStart(composer, 1584831112, "CC(remember):FontPurchaseDialog.kt#9igjgp");
                boolean zChangedInstance = composer.changedInstance(fontWorkspace) | composer.changed(mutableState) | composer.changed(mutableState2);
                Object objRememberedValue3 = composer.rememberedValue();
                if (zChangedInstance || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new Function0() { // from class: com.example.xie.workbench.fonts.FontPurchaseDialogKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FontPurchaseDialogKt.FontPurchaseDialog$lambda$30$lambda$29$lambda$19$lambda$18(fontWorkspace, mutableState, mutableState2);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue3);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComponentsKt.PrimaryButton("确认购买", modifierTestTag4, z, null, (Function0) objRememberedValue3, composer, 54, 8);
                composer.endReplaceGroup();
            } else {
                composer2.startReplaceGroup(1885308389);
                ComposerKt.sourceInformation(composer2, "39@2525L10,39@2371L177,40@2606L10,40@2565L63,50@3514L10,50@3474L61,52@3744L18,52@3647L115,53@3790L18,53@3779L102");
                String str3 = StringsKt.equals(paymentOrder.getString("paymentProvider"), ConstantsAPI.Token.WX_TOKEN_PLATFORMID_VALUE, i2) ? "微信" : "支付宝";
                int i4 = paymentOrder.getInt("quantity");
                String string = paymentOrder.getString("amount");
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                LocalizedUiKt.m8673UiTextIbK3jfQ(i4 + "次 · ¥" + new BigDecimal(string).setScale(2), TestTagKt.testTag(Modifier.INSTANCE, "font_payment_total"), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getTitleMedium(), false, composer, 48, 0, 196604);
                LocalizedUiKt.m8673UiTextIbK3jfQ("支付方式：".concat(str3), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodyMedium(), false, composer, 0, 0, 196606);
                Composer composer3 = composer;
                final String string2 = paymentOrder.getString("paymentQrContent");
                MembershipClient.Companion companion = MembershipClient.INSTANCE;
                Intrinsics.checkNotNull(string2);
                if (companion.isAlipayCashier(string2)) {
                    composer3.startReplaceGroup(1885768925);
                    ComposerKt.sourceInformation(composer3, "43@2874L235,43@2777L332");
                    Modifier modifierTestTag5 = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "font_payment_cashier");
                    ComposerKt.sourceInformationMarkerStart(composer3, 1584855580, "CC(remember):FontPurchaseDialog.kt#9igjgp");
                    boolean zChangedInstance2 = composer3.changedInstance(context) | composer3.changed(string2) | composer3.changedInstance(fontWorkspace);
                    Object objRememberedValue4 = composer3.rememberedValue();
                    if (zChangedInstance2 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        final ColumnScopeInstance columnScopeInstance3 = columnScopeInstance;
                        objRememberedValue4 = new Function0() { // from class: com.example.xie.workbench.fonts.FontPurchaseDialogKt$$ExternalSyntheticLambda9
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return FontPurchaseDialogKt.FontPurchaseDialog$lambda$30$lambda$29$lambda$23$lambda$22(columnScopeInstance3, context, string2, fontWorkspace);
                            }
                        };
                        composer3.updateRememberedValue(objRememberedValue4);
                    }
                    Function0 function0 = (Function0) objRememberedValue4;
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    f2 = 0.0f;
                    z2 = true;
                    jSONObject = paymentOrder;
                    ComponentsKt.PrimaryButton("打开支付宝收银台", modifierTestTag5, z, null, function0, composer3, 54, 8);
                    composer3.endReplaceGroup();
                } else {
                    jSONObject = paymentOrder;
                    f2 = 0.0f;
                    z2 = true;
                    composer3.startReplaceGroup(1584863705);
                    ComposerKt.sourceInformation(composer3, "47@3132L104");
                    PhotoPanelsKt.QrPreview(string2, str3.concat("造字额度付款码"), TestTagKt.testTag(SizeKt.m1479height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), C1364Dp.m8149constructorimpl(240.0f)), "font_payment_qr"), composer, KyberEngine.KyberPolyBytes, 0);
                    composer3 = composer;
                    composer3.endReplaceGroup();
                }
                float f3 = f2;
                LocalizedUiKt.m8673UiTextIbK3jfQ("有效期至 " + DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm").withZone(ZoneId.systemDefault()).format(Instant.parse(jSONObject.getString("expiresAtUtc"))), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer3, MaterialTheme.$stable).getBodySmall(), false, composer, 0, 0, 196606);
                Composer composer4 = composer;
                String status = fontWorkspace.getStatus();
                if (status == null) {
                    composer4.startReplaceGroup(1886560044);
                    composer4.endReplaceGroup();
                } else {
                    composer4.startReplaceGroup(1886560045);
                    ComposerKt.sourceInformation(composer4, "*51@3594L10,51@3566L63");
                    LocalizedUiKt.m8673UiTextIbK3jfQ(status, null, CloudColors.INSTANCE.m8559getMuted0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer4, MaterialTheme.$stable).getBodySmall(), false, composer, KyberEngine.KyberPolyBytes, 0, 196602);
                    composer4 = composer;
                    Unit unit5 = Unit.INSTANCE;
                    composer4.endReplaceGroup();
                    Unit unit6 = Unit.INSTANCE;
                }
                Modifier modifierTestTag6 = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, f3, 1, null), "refresh_font_payment");
                ComposerKt.sourceInformationMarkerStart(composer4, 1584883203, "CC(remember):FontPurchaseDialog.kt#9igjgp");
                boolean zChangedInstance3 = composer4.changedInstance(fontWorkspace);
                Object objRememberedValue5 = composer4.rememberedValue();
                if (zChangedInstance3 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue5 = new Function0() { // from class: com.example.xie.workbench.fonts.FontPurchaseDialogKt$$ExternalSyntheticLambda10
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FontPurchaseDialogKt.FontPurchaseDialog$lambda$30$lambda$29$lambda$26$lambda$25(fontWorkspace);
                        }
                    };
                    composer4.updateRememberedValue(objRememberedValue5);
                }
                ComposerKt.sourceInformationMarkerEnd(composer4);
                ComponentsKt.SecondaryButton("查询支付结果", modifierTestTag6, false, z, (Function0) objRememberedValue5, composer4, 54, 4);
                ComposerKt.sourceInformationMarkerStart(composer4, 1584884675, "CC(remember):FontPurchaseDialog.kt#9igjgp");
                boolean zChangedInstance4 = composer4.changedInstance(fontWorkspace);
                Object objRememberedValue6 = composer4.rememberedValue();
                if (zChangedInstance4 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue6 = new Function0() { // from class: com.example.xie.workbench.fonts.FontPurchaseDialogKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FontPurchaseDialogKt.FontPurchaseDialog$lambda$30$lambda$29$lambda$28$lambda$27(fontWorkspace);
                        }
                    };
                    composer4.updateRememberedValue(objRememberedValue6);
                }
                ComposerKt.sourceInformationMarkerEnd(composer4);
                ButtonKt.TextButton((Function0) objRememberedValue6, TestTagKt.testTag(Modifier.INSTANCE, "font_payment_reselect"), z, null, null, null, null, null, null, ComposableSingletons$FontPurchaseDialogKt.INSTANCE.getLambda$1833611289$app(), composer, 805306416, 504);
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

    static final Unit FontPurchaseDialog$lambda$30$lambda$29$lambda$14$lambda$13(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    static final Unit FontPurchaseDialog$lambda$30$lambda$29$lambda$17$lambda$16(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    static final Unit FontPurchaseDialog$lambda$30$lambda$29$lambda$19$lambda$18(FontWorkspace fontWorkspace, MutableState mutableState, MutableState mutableState2) {
        fontWorkspace.createOrder(Intrinsics.areEqual(FontPurchaseDialog$lambda$3(mutableState), "支付宝") ? "alipay" : ConstantsAPI.Token.WX_TOKEN_PLATFORMID_VALUE, CharsKt.digitToInt(FontPurchaseDialog$lambda$7(mutableState2).charAt(0)));
        return Unit.INSTANCE;
    }

    static final Unit FontPurchaseDialog$lambda$30$lambda$29$lambda$23$lambda$22(ColumnScope columnScope, Context context, String str, FontWorkspace fontWorkspace) {
        Object objM8696constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
            objM8696constructorimpl = Result.m8696constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM8696constructorimpl = Result.m8696constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m8699exceptionOrNullimpl(objM8696constructorimpl) != null) {
            fontWorkspace.fail("无法打开浏览器，请重试");
        }
        return Unit.INSTANCE;
    }

    static final Unit FontPurchaseDialog$lambda$30$lambda$29$lambda$26$lambda$25(FontWorkspace fontWorkspace) {
        fontWorkspace.refreshOrder();
        return Unit.INSTANCE;
    }

    static final Unit FontPurchaseDialog$lambda$30$lambda$29$lambda$28$lambda$27(FontWorkspace fontWorkspace) {
        fontWorkspace.dismissOrder();
        return Unit.INSTANCE;
    }
}
