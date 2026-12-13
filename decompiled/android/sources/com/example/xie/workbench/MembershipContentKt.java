package com.example.xie.workbench;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.net.Uri;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.FlowLayoutKt;
import androidx.compose.foundation.layout.FlowRowScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.selection.SelectableGroupKt;
import androidx.compose.foundation.selection.SelectableKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.foundation.text.selection.SelectionContainerKt;
import androidx.compose.material3.AndroidAlertDialog_androidKt;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.ChipKt;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.OutlinedTextFieldKt;
import androidx.compose.material3.RadioButtonKt;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TabKt;
import androidx.compose.material3.TabRowKt;
import androidx.compose.material3.TextFieldColors;
import androidx.compose.p000ui.Alignment;
import androidx.compose.p000ui.ComposedModifierKt;
import androidx.compose.p000ui.Modifier;
import androidx.compose.p000ui.graphics.AndroidImageBitmap_androidKt;
import androidx.compose.p000ui.graphics.Color;
import androidx.compose.p000ui.graphics.Shape;
import androidx.compose.p000ui.layout.MeasurePolicy;
import androidx.compose.p000ui.node.ComposeUiNode;
import androidx.compose.p000ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p000ui.platform.TestTagKt;
import androidx.compose.p000ui.semantics.Role;
import androidx.compose.p000ui.semantics.SemanticsModifierKt;
import androidx.compose.p000ui.semantics.SemanticsPropertiesKt;
import androidx.compose.p000ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.p000ui.text.TextStyle;
import androidx.compose.p000ui.text.font.FontWeight;
import androidx.compose.p000ui.text.input.VisualTransformation;
import androidx.compose.p000ui.text.style.TextDecoration;
import androidx.compose.p000ui.unit.C1364Dp;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.profileinstaller.ProfileVerifier;
import com.example.xie.p003ui.theme.CloudColors;
import com.example.xie.workbench.auth.MemberOffers;
import com.example.xie.workbench.auth.MemberOrder;
import com.example.xie.workbench.auth.MemberPaymentStatus;
import com.example.xie.workbench.auth.MemberPlan;
import com.example.xie.workbench.auth.MemberTerms;
import com.example.xie.workbench.auth.MembershipClient;
import com.example.xie.workbench.auth.MembershipState;
import com.example.xie.workbench.auth.WeChatAppPayment;
import com.example.xie.workbench.auth.WeChatPayLauncher;
import com.example.xie.workbench.localization.LocalizedUiKt;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;
import com.tom_roush.pdfbox.pdmodel.interactive.annotation.PDAnnotationText;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.p010io.CloseableKt;
import kotlin.p010io.TextStreamsKt;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.bouncycastle.pqc.crypto.crystals.kyber.KyberEngine;
import org.json.JSONObject;
import org.opencv.imgcodecs.Imgcodecs;
import org.opencv.imgproc.Imgproc;
import org.opencv.videoio.Videoio;

/* JADX INFO: compiled from: MembershipContent.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a\u0015\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0001¢\u0006\u0002\u0010\u0004\u001a\u001d\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0003¢\u0006\u0002\u0010\t¨\u0006\n²\u0006\f\u0010\u000b\u001a\u0004\u0018\u00010\u0007X\u008a\u008e\u0002"}, m444d2 = {"MembershipContent", "", "member", "Lcom/example/xie/workbench/auth/MembershipState;", "(Lcom/example/xie/workbench/auth/MembershipState;Landroidx/compose/runtime/Composer;I)V", "PaymentQr", "content", "", "instruction", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "app", "agreement"}, m445k = 2, m446mv = {2, 2, 0}, m448xi = 48)
public final class MembershipContentKt {
    static final Unit MembershipContent$lambda$93(MembershipState membershipState, int i, Composer composer, int i2) {
        MembershipContent(membershipState, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit PaymentQr$lambda$101(String str, String str2, int i, Composer composer, int i2) {
        PaymentQr(str, str2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit PaymentQr$lambda$96(String str, String str2, int i, Composer composer, int i2) {
        PaymentQr(str, str2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:104:0x0397  */
    /* JADX WARN: Code duplicated, block: B:105:0x0399 A[PHI: r10
      0x0399: PHI (r10v22 java.lang.String) = (r10v20 java.lang.String), (r10v24 java.lang.String) binds: [B:103:0x0395, B:98:0x0389] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:110:0x03b2  */
    public static final void MembershipContent(final MembershipState member, Composer composer, final int i) {
        int i2;
        final MembershipState membershipState;
        Object objM8696constructorimpl;
        Composer composer2;
        String str;
        int i3;
        String str2;
        boolean z;
        final String str3;
        String payment;
        final String strText;
        String strConcat;
        boolean zChanged;
        Object objRememberedValue;
        MemberTerms terms;
        Intrinsics.checkNotNullParameter(member, "member");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1340563073);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(MembershipContent)N(member)31@1338L7,32@1367L76,33@1460L324,50@2316L12028:MembershipContent.kt#o00eoc");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(member) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1340563073, i2, -1, "com.example.xie.workbench.MembershipContent (MembershipContent.kt:30)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final Context context = (Context) objConsume;
            String username = member.getUsername();
            boolean automatic = member.getAutomatic();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 209080971, "CC(remember):MembershipContent.kt#9igjgp");
            boolean zChanged2 = composerStartRestartGroup.changed(username) | composerStartRestartGroup.changed(automatic);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            final MutableState mutableState = (MutableState) objRememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 209084195, "CC(remember):MembershipContent.kt#9igjgp");
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    InputStream inputStreamOpen = context.getAssets().open("membership/agreements.json");
                    Intrinsics.checkNotNullExpressionValue(inputStreamOpen, "open(...)");
                    Reader inputStreamReader = new InputStreamReader(inputStreamOpen, Charsets.UTF_8);
                    BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
                    try {
                        String text = TextStreamsKt.readText(bufferedReader);
                        CloseableKt.closeFinally(bufferedReader, null);
                        JSONObject jSONObject = new JSONObject(text);
                        String string = jSONObject.getString("agreementVersion");
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        String string2 = jSONObject.getString("membershipAgreement");
                        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                        String string3 = jSONObject.getString("paymentAgreement");
                        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                        objM8696constructorimpl = Result.m8696constructorimpl(new MemberTerms(string, string2, string3));
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            CloseableKt.closeFinally(bufferedReader, th);
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM8696constructorimpl = Result.m8696constructorimpl(ResultKt.createFailure(th3));
                }
                if (Result.m8702isFailureimpl(objM8696constructorimpl)) {
                    objM8696constructorimpl = null;
                }
                objRememberedValue3 = (MemberTerms) objM8696constructorimpl;
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            MemberTerms memberTerms = (MemberTerms) objRememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final MemberOffers display = member.getDisplay();
            if (display != null && (terms = display.getTerms()) != null) {
                memberTerms = terms;
            }
            final MemberPlan plan = member.getPlan();
            MemberPaymentStatus result = member.getResult();
            final boolean z2 = result != null && result.getPaid();
            final MemberOrder order = member.getOrder();
            Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxSize$default);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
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
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -593210323, "C:MembershipContent.kt#o00eoc");
            final List listListOf = member.getCheckout().getAutomaticRenewalFirst() ? CollectionsKt.listOf((Object[]) new Boolean[]{true, false}) : CollectionsKt.listOf((Object[]) new Boolean[]{false, true});
            if (member.getSvip()) {
                composer2 = composerStartRestartGroup;
                str = "CC(remember):MembershipContent.kt#9igjgp";
                i3 = 54;
                str2 = null;
                z = true;
                composer2.startReplaceGroup(-595920871);
            } else {
                composerStartRestartGroup.startReplaceGroup(-1127522139);
                ComposerKt.sourceInformation(composerStartRestartGroup, "52@2594L390,52@2476L508");
                int iIndexOf = listListOf.indexOf(Boolean.valueOf(member.getAutomatic()));
                Modifier modifierM1449paddingVpY3zN4$default = PaddingKt.m1449paddingVpY3zN4$default(Modifier.INSTANCE, C1364Dp.m8149constructorimpl(18.0f), 0.0f, 2, null);
                float fM8149constructorimpl = C1364Dp.m8149constructorimpl(0.0f);
                ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-676457228, true, new Function2() { // from class: com.example.xie.workbench.MembershipContentKt$$ExternalSyntheticLambda28
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return MembershipContentKt.MembershipContent$lambda$82$lambda$12(listListOf, member, z2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54);
                i3 = 54;
                str2 = null;
                str = "CC(remember):MembershipContent.kt#9igjgp";
                z = true;
                TabRowKt.m3243PrimaryScrollableTabRowcx2KkNY(iIndexOf, modifierM1449paddingVpY3zN4$default, null, 0L, 0L, fM8149constructorimpl, null, null, 0.0f, composableLambdaRememberComposableLambda, composerStartRestartGroup, 805503024, Videoio.CAP_PROP_XI_GAMMAY);
                composer2 = composerStartRestartGroup;
            }
            composer2.endReplaceGroup();
            composer2.startMovableGroup(-1127494758, Boolean.valueOf(member.getAutomatic()));
            ComposerKt.sourceInformation(composer2, "60@3057L11271,60@3025L11303");
            Modifier modifierWeight$default = ColumnScope.weight$default(columnScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
            String str4 = str;
            boolean z3 = z;
            int i4 = i3;
            final MemberTerms memberTerms2 = memberTerms;
            Function3 function3 = new Function3() { // from class: com.example.xie.workbench.MembershipContentKt$$ExternalSyntheticLambda29
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return MembershipContentKt.MembershipContent$lambda$82$lambda$81(display, member, z2, plan, mutableState, order, context, memberTerms2, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            };
            membershipState = member;
            composerStartRestartGroup = composer2;
            ComponentsKt.m8571ScrollPageuFdPcIQ(modifierWeight$default, 0.0f, ComposableLambdaKt.rememberComposableLambda(-1307422319, z3, function3, composer2, i4), composerStartRestartGroup, KyberEngine.KyberPolyBytes, 2);
            composerStartRestartGroup.endMovableGroup();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (MembershipContent$lambda$1(mutableState) != null) {
                composerStartRestartGroup.startReplaceGroup(-2095499628);
                ComposerKt.sourceInformation(composerStartRestartGroup, "198@14766L16,202@15222L83,198@14789L29,198@14824L383,198@14737L569");
                String strMembershipContent$lambda$1 = MembershipContent$lambda$1(mutableState);
                if (Intrinsics.areEqual(strMembershipContent$lambda$1, "membership")) {
                    str3 = "Membership";
                } else {
                    str3 = Intrinsics.areEqual(strMembershipContent$lambda$1, "payment") ? "Payment" : PDAnnotationText.NAME_HELP;
                }
                final String strText2 = membershipState.text(Intrinsics.areEqual(str3, PDAnnotationText.NAME_HELP) ? "HelpTitle" : str3.concat("Link"));
                if (Intrinsics.areEqual(str3, PDAnnotationText.NAME_HELP)) {
                    strConcat = "HelpText";
                } else {
                    if (membershipState.getAutomatic()) {
                        strConcat = str3.concat("Agreement");
                    } else if (Intrinsics.areEqual(str3, "Membership")) {
                        payment = memberTerms != 0 ? memberTerms.getMembership() : str2;
                        if (payment == null) {
                            strText = "";
                        } else {
                            strText = payment;
                        }
                    } else {
                        payment = memberTerms != 0 ? memberTerms.getPayment() : str2;
                        if (payment == null) {
                            strText = "";
                        } else {
                            strText = payment;
                        }
                    }
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 209509679, str4);
                    zChanged = composerStartRestartGroup.changed(mutableState);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function0() { // from class: com.example.xie.workbench.MembershipContentKt$$ExternalSyntheticLambda30
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return MembershipContentKt.MembershipContent$lambda$84$lambda$83(mutableState);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    AndroidAlertDialog_androidKt.m2334AlertDialogOix01E0((Function0) objRememberedValue, ComposableLambdaKt.rememberComposableLambda(619028812, z3, new Function2() { // from class: com.example.xie.workbench.MembershipContentKt$$ExternalSyntheticLambda31
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return MembershipContentKt.MembershipContent$lambda$88(mutableState, membershipState, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, i4), null, null, null, ComposableLambdaKt.rememberComposableLambda(-249982384, z3, new Function2() { // from class: com.example.xie.workbench.MembershipContentKt$$ExternalSyntheticLambda32
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return MembershipContentKt.MembershipContent$lambda$89(strText2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, i4), ComposableLambdaKt.rememberComposableLambda(1680248465, z3, new Function2() { // from class: com.example.xie.workbench.MembershipContentKt$$ExternalSyntheticLambda34
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return MembershipContentKt.MembershipContent$lambda$92(str3, strText, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, i4), null, 0L, 0L, 0L, 0L, 0.0f, null, composerStartRestartGroup, 1769520, 0, 16284);
                }
                strText = membershipState.text(strConcat);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 209509679, str4);
                zChanged = composerStartRestartGroup.changed(mutableState);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChanged) {
                    objRememberedValue = new Function0() { // from class: com.example.xie.workbench.MembershipContentKt$$ExternalSyntheticLambda30
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MembershipContentKt.MembershipContent$lambda$84$lambda$83(mutableState);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = new Function0() { // from class: com.example.xie.workbench.MembershipContentKt$$ExternalSyntheticLambda30
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MembershipContentKt.MembershipContent$lambda$84$lambda$83(mutableState);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                AndroidAlertDialog_androidKt.m2334AlertDialogOix01E0((Function0) objRememberedValue, ComposableLambdaKt.rememberComposableLambda(619028812, z3, new Function2() { // from class: com.example.xie.workbench.MembershipContentKt$$ExternalSyntheticLambda31
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return MembershipContentKt.MembershipContent$lambda$88(mutableState, membershipState, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, i4), null, null, null, ComposableLambdaKt.rememberComposableLambda(-249982384, z3, new Function2() { // from class: com.example.xie.workbench.MembershipContentKt$$ExternalSyntheticLambda32
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return MembershipContentKt.MembershipContent$lambda$89(strText2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, i4), ComposableLambdaKt.rememberComposableLambda(1680248465, z3, new Function2() { // from class: com.example.xie.workbench.MembershipContentKt$$ExternalSyntheticLambda34
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return MembershipContentKt.MembershipContent$lambda$92(str3, strText, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, i4), null, 0L, 0L, 0L, 0L, 0.0f, null, composerStartRestartGroup, 1769520, 0, 16284);
            } else {
                composerStartRestartGroup.startReplaceGroup(-2109783901);
            }
            composerStartRestartGroup.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            membershipState = member;
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.MembershipContentKt$$ExternalSyntheticLambda35
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MembershipContentKt.MembershipContent$lambda$93(membershipState, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final String MembershipContent$lambda$1(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    static /* synthetic */ void MembershipContent$openAccount$default(MembershipState membershipState, Context context, String str, String str2, int i, Object obj) {
        if ((i & 8) != 0) {
            str2 = "";
        }
        MembershipContent$openAccount(membershipState, context, str, str2);
    }

    private static final void MembershipContent$openAccount(MembershipState membershipState, Context context, String str, String str2) {
        Object objM8696constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            String strAccountUrl = membershipState.accountUrl(str, str2);
            if (strAccountUrl == null) {
                throw new IllegalStateException("账号页面暂不可用，请稍后重试".toString());
            }
            context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(strAccountUrl)));
            objM8696constructorimpl = Result.m8696constructorimpl(Unit.INSTANCE);
            Throwable thM8699exceptionOrNullimpl = Result.m8699exceptionOrNullimpl(objM8696constructorimpl);
            if (thM8699exceptionOrNullimpl != null) {
                String message = thM8699exceptionOrNullimpl.getMessage();
                if (message == null) {
                    message = "无法打开浏览器，请稍后重试";
                }
                membershipState.messageForUi(message);
            }
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM8696constructorimpl = Result.m8696constructorimpl(ResultKt.createFailure(th));
        }
    }

    static final Unit MembershipContent$lambda$82$lambda$12(List list, final MembershipState membershipState, boolean z, Composer composer, int i) {
        Composer composer2 = composer;
        ComposerKt.sourceInformation(composer2, "C*54@2702L24,56@2898L61,54@2653L307:MembershipContent.kt#o00eoc");
        boolean z2 = true;
        if (composer2.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-676457228, i, -1, "com.example.xie.workbench.MembershipContent.<anonymous>.<anonymous> (MembershipContent.kt:53)");
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                final boolean zBooleanValue = ((Boolean) it.next()).booleanValue();
                boolean z3 = membershipState.getAutomatic() == zBooleanValue ? z2 : false;
                boolean z4 = (membershipState.getBusy() || z) ? false : z2;
                Modifier modifierTestTag = TestTagKt.testTag(Modifier.INSTANCE, zBooleanValue ? "membership_mode_auto" : "membership_mode_single");
                ComposerKt.sourceInformationMarkerStart(composer2, -203253155, "CC(remember):MembershipContent.kt#9igjgp");
                boolean zChangedInstance = composer2.changedInstance(membershipState) | composer2.changed(zBooleanValue);
                Object objRememberedValue = composer2.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.example.xie.workbench.MembershipContentKt$$ExternalSyntheticLambda26
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MembershipContentKt.m182x2a9a7a68(membershipState, zBooleanValue);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                TabKt.m3232TabwqdebIU(z3, (Function0) objRememberedValue, modifierTestTag, z4, ComposableLambdaKt.rememberComposableLambda(-1640945429, z2, new Function2() { // from class: com.example.xie.workbench.MembershipContentKt$$ExternalSyntheticLambda27
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return MembershipContentKt.MembershipContent$lambda$82$lambda$12$lambda$11$lambda$10(membershipState, zBooleanValue, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composer2, 54), null, 0L, 0L, null, composer2, 24576, 480);
                composer2 = composer;
                z2 = z2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: MembershipContent$lambda$82$lambda$12$lambda$11$lambda$9$lambda$8 */
    static final Unit m182x2a9a7a68(MembershipState membershipState, boolean z) {
        membershipState.mode(z);
        return Unit.INSTANCE;
    }

    static final Unit MembershipContent$lambda$82$lambda$12$lambda$11$lambda$10(MembershipState membershipState, boolean z, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C56@2899L59:MembershipContent.kt#o00eoc");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1640945429, i, -1, "com.example.xie.workbench.MembershipContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MembershipContent.kt:56)");
            }
            LocalizedUiKt.m8673UiTextIbK3jfQ(membershipState.getCheckout().text(z, "Tab"), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composer, 0, 12582912, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit MembershipContent$lambda$82$lambda$81$lambda$19(MembershipState membershipState, boolean z, ColumnScope CloudCard, Composer composer, int i) {
        Composer composer2;
        final MembershipState membershipState2 = membershipState;
        Intrinsics.checkNotNullParameter(CloudCard, "$this$CloudCard");
        ComposerKt.sourceInformation(composer, "C62@3239L10,62@3105L172:MembershipContent.kt#o00eoc");
        boolean z2 = false;
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-138166473, i, -1, "com.example.xie.workbench.MembershipContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MembershipContent.kt:62)");
            }
            LocalizedUiKt.m8673UiTextIbK3jfQ(membershipState2.text(membershipState2.getUsername() == null ? "PurchaseTitle" : "RenewalTitle"), TestTagKt.testTag(Modifier.INSTANCE, "membership_title"), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getTitleLarge(), false, composer, 48, 12582912, 65532);
            if (membershipState2.getUsername() != null) {
                composer.startReplaceGroup(366012896);
                ComposerKt.sourceInformation(composer, "63@3316L73");
                LocalizedUiKt.m8673UiTextIbK3jfQ(membershipState2.text("AccountLabel") + "：" + membershipState2.getUsername(), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composer, 0, 12582912, 131070);
                composer2 = composer;
                composer2.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-1538399066);
                ComposerKt.sourceInformation(composer, "65@3456L29,65@3577L49,65@3425L218,66@3691L29,66@3812L49,66@3660L218");
                String phone = membershipState2.getPhone();
                ComposerKt.sourceInformationMarkerStart(composer, 366017332, "CC(remember):MembershipContent.kt#9igjgp");
                boolean zChangedInstance = composer.changedInstance(membershipState2);
                Object objRememberedValue = composer.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function1() { // from class: com.example.xie.workbench.MembershipContentKt$$ExternalSyntheticLambda46
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return MembershipContentKt.m183x164f9500(membershipState2, (String) obj);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                Function1 function1 = (Function1) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composer);
                OutlinedTextFieldKt.OutlinedTextField(phone, (Function1<? super String, Unit>) function1, TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "membership_phone"), (membershipState2.getBusy() || z) ? false : true, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(1393725497, true, new Function2() { // from class: com.example.xie.workbench.MembershipContentKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return MembershipContentKt.MembershipContent$lambda$82$lambda$81$lambda$19$lambda$15(membershipState2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composer, 54), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, composer, 1573248, 12582912, 0, 8257456);
                String email = membershipState.getEmail();
                ComposerKt.sourceInformationMarkerStart(composer, 366024852, "CC(remember):MembershipContent.kt#9igjgp");
                membershipState2 = membershipState;
                boolean zChangedInstance2 = composer.changedInstance(membershipState2);
                Object objRememberedValue2 = composer.rememberedValue();
                if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function1() { // from class: com.example.xie.workbench.MembershipContentKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return MembershipContentKt.m184xd4fdad46(membershipState2, (String) obj);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue2);
                }
                Function1 function2 = (Function1) objRememberedValue2;
                ComposerKt.sourceInformationMarkerEnd(composer);
                Modifier modifierTestTag = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "membership_email");
                if (!membershipState2.getBusy() && !z) {
                    z2 = true;
                }
                OutlinedTextFieldKt.OutlinedTextField(email, (Function1<? super String, Unit>) function2, modifierTestTag, z2, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(1900274146, true, new Function2() { // from class: com.example.xie.workbench.MembershipContentKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return MembershipContentKt.MembershipContent$lambda$82$lambda$81$lambda$19$lambda$18(membershipState2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composer, 54), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, composer, 1573248, 12582912, 0, 8257456);
                composer2 = composer;
                composer2.endReplaceGroup();
            }
            String strText = membershipState2.text(membershipState2.getUsername() == null ? "GuestHint" : "RenewalHint");
            if (StringsKt.isBlank(strText)) {
                composer2.startReplaceGroup(-1541794837);
            } else {
                composer2.startReplaceGroup(-1537808454);
                ComposerKt.sourceInformation(composer2, "69@4045L10,69@4015L81");
                LocalizedUiKt.m8673UiTextIbK3jfQ(strText, null, CloudColors.INSTANCE.m8559getMuted0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodySmall(), false, composer, KyberEngine.KyberPolyBytes, 12582912, 65530);
                composer2 = composer;
            }
            composer2.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: MembershipContent$lambda$82$lambda$81$lambda$19$lambda$14$lambda$13 */
    static final Unit m183x164f9500(MembershipState membershipState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        MembershipState.contact$default(membershipState, it, null, 2, null);
        return Unit.INSTANCE;
    }

    static final Unit MembershipContent$lambda$82$lambda$81$lambda$19$lambda$15(MembershipState membershipState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C65@3578L47:MembershipContent.kt#o00eoc");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1393725497, i, -1, "com.example.xie.workbench.MembershipContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MembershipContent.kt:65)");
            }
            LocalizedUiKt.m8673UiTextIbK3jfQ(membershipState.text("PhoneLabel"), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composer, 0, 12582912, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: MembershipContent$lambda$82$lambda$81$lambda$19$lambda$17$lambda$16 */
    static final Unit m184xd4fdad46(MembershipState membershipState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        MembershipState.contact$default(membershipState, null, it, 1, null);
        return Unit.INSTANCE;
    }

    static final Unit MembershipContent$lambda$82$lambda$81$lambda$19$lambda$18(MembershipState membershipState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C66@3813L47:MembershipContent.kt#o00eoc");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1900274146, i, -1, "com.example.xie.workbench.MembershipContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MembershipContent.kt:66)");
            }
            LocalizedUiKt.m8673UiTextIbK3jfQ(membershipState.text("EmailLabel"), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composer, 0, 12582912, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: MembershipContent$lambda$82$lambda$81$lambda$28$lambda$27$lambda$26 */
    static final Unit m185x569c17e2(final MemberPlan memberPlan, boolean z, final MembershipState membershipState, boolean z2, Composer composer, int i) {
        final boolean z3;
        ComposerKt.sourceInformation(composer, "C79@4861L28,77@4654L2219:MembershipContent.kt#o00eoc");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-606337975, i, -1, "com.example.xie.workbench.MembershipContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MembershipContent.kt:77)");
            }
            Modifier modifierTestTag = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "membership_plan_" + memberPlan.getCode());
            boolean z4 = (membershipState.getBusy() || z2) ? false : true;
            Role roleM7361boximpl = Role.m7361boximpl(Role.INSTANCE.m7373getRadioButtono7Vup1c());
            ComposerKt.sourceInformationMarkerStart(composer, 1424765765, "CC(remember):MembershipContent.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(membershipState) | composer.changedInstance(memberPlan);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.example.xie.workbench.MembershipContentKt$$ExternalSyntheticLambda44
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MembershipContentKt.m186x1e0e611(membershipState, memberPlan);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            Modifier modifierM1448paddingVpY3zN4 = PaddingKt.m1448paddingVpY3zN4(SelectableKt.m1722selectableoSLSa3U$default(modifierTestTag, z, z4, roleM7361boximpl, null, (Function0) objRememberedValue, 8, null), C1364Dp.m8149constructorimpl(12.0f), C1364Dp.m8149constructorimpl(8.0f));
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(10.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_4, centerVertically, composer, 54);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierM1448paddingVpY3zN4);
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
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -860764978, "C83@5143L59,84@5262L7,86@5556L1291,85@5359L1488:MembershipContent.kt#o00eoc");
            RadioButtonKt.RadioButton(z, null, null, (membershipState.getBusy() || z2) ? false : true, null, null, composer, 48, 52);
            ProvidableCompositionLocal<Configuration> localConfiguration = AndroidCompositionLocals_androidKt.getLocalConfiguration();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composer.consume(localConfiguration);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (((Configuration) objConsume).screenWidthDp < 360) {
                composer.startReplaceGroup(-860716010);
                composer.endReplaceGroup();
                z3 = true;
            } else {
                composer.startReplaceGroup(1357709718);
                ComposerKt.sourceInformation(composer, "84@5308L7");
                ProvidableCompositionLocal<Configuration> localConfiguration2 = AndroidCompositionLocals_androidKt.getLocalConfiguration();
                ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume2 = composer.consume(localConfiguration2);
                ComposerKt.sourceInformationMarkerEnd(composer);
                z3 = ((Configuration) objConsume2).fontScale > 1.2f;
                composer.endReplaceGroup();
            }
            FlowLayoutKt.FlowRow(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(10.0f)), Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(4.0f)), null, z3 ? 1 : 2, 0, ComposableLambdaKt.rememberComposableLambda(361702226, true, new Function3() { // from class: com.example.xie.workbench.MembershipContentKt$$ExternalSyntheticLambda45
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return MembershipContentKt.m187x5573b119(z3, membershipState, memberPlan, (FlowRowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer, 54), composer, 1573296, 40);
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

    /* JADX INFO: renamed from: MembershipContent$lambda$82$lambda$81$lambda$28$lambda$27$lambda$26$lambda$21$lambda$20 */
    static final Unit m186x1e0e611(MembershipState membershipState, MemberPlan memberPlan) {
        membershipState.select(memberPlan.getCode());
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: MembershipContent$lambda$82$lambda$81$lambda$28$lambda$27$lambda$26$lambda$25$lambda$24 */
    static final Unit m187x5573b119(boolean z, MembershipState membershipState, MemberPlan memberPlan, FlowRowScope FlowRow, Composer composer, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(FlowRow, "$this$FlowRow");
        ComposerKt.sourceInformation(composer, "C87@5586L403,92@6018L799:MembershipContent.kt#o00eoc");
        if ((i & 6) == 0) {
            i2 = i | (composer.changed(FlowRow) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (!composer.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(361702226, i2, -1, "com.example.xie.workbench.MembershipContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MembershipContent.kt:87)");
            }
            FlowRowScope flowRowScope = FlowRow;
            Modifier modifierWeight$default = RowScope.weight$default(flowRowScope, Modifier.INSTANCE, 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierWeight$default);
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
            ComposerKt.sourceInformationMarkerStart(composer, 1662667172, "C88@5704L10,88@5648L95:MembershipContent.kt#o00eoc");
            LocalizedUiKt.m8673UiTextIbK3jfQ(membershipState.planText(memberPlan, "Name"), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getTitleMedium(), false, composer, 0, 12582912, 65534);
            Composer composer2 = composer;
            String strPlanText = membershipState.planText(memberPlan, "Detail");
            if (StringsKt.isBlank(strPlanText)) {
                composer2.startReplaceGroup(1657053722);
            } else {
                composer2.startReplaceGroup(1662886279);
                ComposerKt.sourceInformation(composer2, "90@5908L10,90@5876L83");
                LocalizedUiKt.m8673UiTextIbK3jfQ(strPlanText, null, CloudColors.INSTANCE.m8559getMuted0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodySmall(), false, composer, KyberEngine.KyberPolyBytes, 12582912, 65530);
                composer2 = composer;
            }
            composer2.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            Modifier modifierWeight$default2 = RowScope.weight$default(flowRowScope, Modifier.INSTANCE, 1.0f, false, 2, null);
            Alignment.Companion companion = Alignment.INSTANCE;
            Alignment.Horizontal start = z ? companion.getStart() : companion.getEnd();
            ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), start, composer2, 0);
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer2, modifierWeight$default2);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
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
            Updater.m4644setimpl(composerM4636constructorimpl2, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(composerM4636constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(composerM4636constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(composerM4636constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(composerM4636constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer2, 1117613059, "C94@6309L10,93@6146L201:MembershipContent.kt#o00eoc");
            LocalizedUiKt.m8673UiTextIbK3jfQ(membershipState.format(membershipState.text("PriceFormat"), memberPlan), TestTagKt.testTag(Modifier.INSTANCE, "membership_price_" + memberPlan.getCode()), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getTitleLarge(), false, composer, 0, 12582912, 65532);
            Composer composer3 = composer;
            if (membershipState.getAutomatic() || membershipState.getSvip()) {
                composer3.startReplaceGroup(1111495363);
            } else {
                composer3.startReplaceGroup(1117872528);
                ComposerKt.sourceInformation(composer3, "96@6580L10,95@6416L371");
                LocalizedUiKt.m8673UiTextIbK3jfQ("原价:" + MembershipClient.INSTANCE.yuan(memberPlan.getRegular()) + "元", TestTagKt.testTag(Modifier.INSTANCE, "membership_original_" + memberPlan.getCode()), CloudColors.INSTANCE.m8559getMuted0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, TextStyle.m7610copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer3, MaterialTheme.$stable).getBodySmall(), 0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, membershipState.getCheckout().getStrikeThroughOriginalPrice() ? TextDecoration.INSTANCE.getLineThrough() : TextDecoration.INSTANCE.getNone(), null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16773119, null), false, composer, KyberEngine.KyberPolyBytes, 12582912, 65528);
                composer3 = composer;
            }
            composer3.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: MembershipContent$lambda$82$lambda$81$lambda$34$lambda$31$lambda$30 */
    static final Unit m188x3513716f(MutableState mutableState) {
        mutableState.setValue("help");
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: MembershipContent$lambda$82$lambda$81$lambda$34$lambda$33$lambda$32 */
    static final Unit m189x5edcd6f3(MembershipState membershipState, SemanticsPropertyReceiver semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        SemanticsPropertiesKt.setContentDescription(semantics, membershipState.text("HelpTitle"));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:92:0x0714  */
    /* JADX WARN: Code duplicated, block: B:93:0x0764  */
    static final Unit MembershipContent$lambda$82$lambda$81$lambda$80(MemberPlan memberPlan, final MembershipState membershipState, final MemberOrder memberOrder, final boolean z, final Context context, MemberOffers memberOffers, final MemberTerms memberTerms, final MutableState mutableState, final ColumnScope CloudCard, Composer composer, int i) {
        int i2;
        int i3;
        Object obj;
        byte b;
        String str;
        String str2;
        String str3;
        boolean z2;
        int i4;
        int i5;
        WeChatAppPayment weChatApp;
        boolean z3;
        String strText;
        String strText2;
        boolean z4;
        Composer composer2 = composer;
        Intrinsics.checkNotNullParameter(CloudCard, "$this$CloudCard");
        ComposerKt.sourceInformation(composer2, "C130@9335L10,130@9275L95,161@12012L580,161@11954L638:MembershipContent.kt#o00eoc");
        if ((i & 6) == 0) {
            i2 = i | (composer2.changed(CloudCard) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (!composer2.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1943271506, i2, -1, "com.example.xie.workbench.MembershipContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MembershipContent.kt:113)");
            }
            if (memberPlan == null) {
                i3 = i2;
                obj = "WeChat";
                b = -144711308;
                composer2.startReplaceGroup(-144711308);
            } else {
                composer2.startReplaceGroup(-137170527);
                ComposerKt.sourceInformation(composer2, "114@7565L808,123@8503L493,123@8390L606");
                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(8.0f));
                ComposerKt.sourceInformationMarkerStart(composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_4, centerVertically, composer2, 54);
                ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer2, modifierFillMaxWidth$default);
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
                Updater.m4644setimpl(composerM4636constructorimpl, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4644setimpl(composerM4636constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4640initimpl(composerM4636constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4642reconcileimpl(composerM4636constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4644setimpl(composerM4636constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer2, -2078136849, "C115@7710L423,121@8313L10,120@8154L201:MembershipContent.kt#o00eoc");
                Modifier modifierWeight$default = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
                Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_5 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(4.0f));
                ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_5, Alignment.INSTANCE.getStart(), composer2, 6);
                ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer2, modifierWeight$default);
                Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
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
                Updater.m4644setimpl(composerM4636constructorimpl2, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4644setimpl(composerM4636constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4640initimpl(composerM4636constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4642reconcileimpl(composerM4636constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4644setimpl(composerM4636constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer2, -872149346, "C116@7864L10,116@7811L92:MembershipContent.kt#o00eoc");
                i3 = i2;
                LocalizedUiKt.m8673UiTextIbK3jfQ(membershipState.text("PaymentTitle"), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getTitleMedium(), false, composer, 0, 12582912, 65534);
                Composer composer3 = composer;
                String str4 = MembershipState.format$default(membershipState, membershipState.text("Summary"), null, 2, null);
                if (StringsKt.isBlank(str4)) {
                    composer3.startReplaceGroup(-879908151);
                } else {
                    composer3.startReplaceGroup(-871941771);
                    ComposerKt.sourceInformation(composer3, "118@8060L10,118@8027L84");
                    LocalizedUiKt.m8673UiTextIbK3jfQ(str4, null, CloudColors.INSTANCE.m8559getMuted0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer3, MaterialTheme.$stable).getBodySmall(), false, composer, KyberEngine.KyberPolyBytes, 12582912, 65530);
                    composer3 = composer;
                }
                composer3.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                LocalizedUiKt.m8673UiTextIbK3jfQ(MembershipState.format$default(membershipState, membershipState.text("PriceFormat"), null, 2, null), TestTagKt.testTag(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), "membership_total"), CloudColors.INSTANCE.m8552getBlueStrong0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer3, MaterialTheme.$stable).getHeadlineMedium(), false, composer, KyberEngine.KyberPolyBytes, 12582912, 65528);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                FlowLayoutKt.FlowRow(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Arrangement.INSTANCE.m1318spacedByD5KLDUw(C1364Dp.m8149constructorimpl(12.0f), Alignment.INSTANCE.getCenterHorizontally()), null, null, 0, 0, ComposableLambdaKt.rememberComposableLambda(709191982, true, new Function3() { // from class: com.example.xie.workbench.MembershipContentKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj2, Object obj3, Object obj4) {
                        return MembershipContentKt.MembershipContent$lambda$82$lambda$81$lambda$80$lambda$43(membershipState, z, (FlowRowScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                    }
                }, composer, 54), composer, 1572918, 60);
                composer2 = composer;
                String str5 = MembershipState.format$default(membershipState, membershipState.text(Intrinsics.areEqual(membershipState.getProvider(), "WeChat") ? "WeChatHint" : "AlipayHint"), null, 2, null);
                if (StringsKt.isBlank(str5)) {
                    obj = "WeChat";
                    b = -144711308;
                    composer2.startReplaceGroup(-144711308);
                    composer2.endReplaceGroup();
                } else {
                    composer2.startReplaceGroup(-135620868);
                    ComposerKt.sourceInformation(composer2, "128@9197L10,128@9160L88");
                    obj = "WeChat";
                    LocalizedUiKt.m8673UiTextIbK3jfQ(str5, null, CloudColors.INSTANCE.m8559getMuted0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodySmall(), false, composer, KyberEngine.KyberPolyBytes, 12582912, 65530);
                    composer2 = composer;
                    composer2.endReplaceGroup();
                    b = -144711308;
                }
            }
            composer2.endReplaceGroup();
            LocalizedUiKt.m8673UiTextIbK3jfQ("收款主体：金华市临丰智能设备有限公司", null, CloudColors.INSTANCE.m8559getMuted0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodySmall(), false, composer, KyberEngine.KyberPolyBytes, 0, 196602);
            Composer composer4 = composer;
            if (membershipState.getAutomatic()) {
                composer4.startReplaceGroup(826916979);
                ComposerKt.sourceInformation(composer4, "131@9499L10,131@9404L133");
                str = "";
                LocalizedUiKt.m8673UiTextIbK3jfQ(membershipState.text("Unavailable"), TestTagKt.testTag(Modifier.INSTANCE, "membership_unavailable"), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer4, MaterialTheme.$stable).getBodyMedium(), false, composer, 48, 12582912, 65532);
                composer4 = composer;
                composer4.endReplaceGroup();
            } else {
                str = "";
                if (memberOrder != null || membershipState.getBusy() || z || memberPlan == null) {
                    composer4.startReplaceGroup(-144711308);
                } else {
                    composer4.startReplaceGroup(-135171740);
                    ComposerKt.sourceInformation(composer4, str);
                    String strText3 = membershipState.text("Placeholder");
                    if (StringsKt.isBlank(strText3)) {
                        composer4.startReplaceGroup(-144711308);
                        composer4.endReplaceGroup();
                    } else {
                        composer4.startReplaceGroup(-135070308);
                        ComposerKt.sourceInformation(composer4, "134@9752L10,134@9715L88");
                        LocalizedUiKt.m8673UiTextIbK3jfQ(strText3, null, CloudColors.INSTANCE.m8559getMuted0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer4, MaterialTheme.$stable).getBodySmall(), false, composer, KyberEngine.KyberPolyBytes, 12582912, 65530);
                        composer4 = composer;
                        composer4.endReplaceGroup();
                    }
                }
                composer4.endReplaceGroup();
            }
            if (memberOrder == null || membershipState.getBusy()) {
                str2 = str;
                str3 = "CC(remember):MembershipContent.kt#9igjgp";
                z2 = false;
                composer4.startReplaceGroup(-144711308);
            } else {
                composer4.startReplaceGroup(-134886695);
                ComposerKt.sourceInformation(composer4, "148@10940L10,148@10813L178");
                if (memberOrder.getWeChatApp() != null) {
                    composer4.startReplaceGroup(-134879937);
                    ComposerKt.sourceInformation(composer4, "138@9970L10,138@9928L77");
                    str2 = str;
                    str3 = "CC(remember):MembershipContent.kt#9igjgp";
                    LocalizedUiKt.m8673UiTextIbK3jfQ("点击下方按钮，前往微信付款。", null, CloudColors.INSTANCE.m8559getMuted0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer4, MaterialTheme.$stable).getBodySmall(), false, composer, 390, 0, 196602);
                    composer4 = composer;
                    composer4.endReplaceGroup();
                } else {
                    str2 = str;
                    str3 = "CC(remember):MembershipContent.kt#9igjgp";
                    if (MembershipClient.INSTANCE.isAlipayCashier(memberOrder.getQr())) {
                        composer4.startReplaceGroup(-134702152);
                        ComposerKt.sourceInformation(composer4, "140@10164L223,140@10098L289,143@10449L10,143@10408L62");
                        Modifier modifierTestTag = TestTagKt.testTag(Modifier.INSTANCE, "membership_cashier");
                        ComposerKt.sourceInformationMarkerStart(composer4, 826941389, str3);
                        boolean zChangedInstance = composer4.changedInstance(context) | ((i3 & 14) == 4) | composer4.changedInstance(memberOrder) | composer4.changedInstance(membershipState);
                        Object objRememberedValue = composer4.rememberedValue();
                        if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = new Function0() { // from class: com.example.xie.workbench.MembershipContentKt$$ExternalSyntheticLambda14
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return MembershipContentKt.m194x285a1690(CloudCard, context, memberOrder, membershipState);
                                }
                            };
                            composer4.updateRememberedValue(objRememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        ComponentsKt.SecondaryButton("打开支付宝收银台", modifierTestTag, false, false, (Function0) objRememberedValue, composer4, 54, 12);
                        LocalizedUiKt.m8673UiTextIbK3jfQ("付款后请返回此页确认结果。", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer4, MaterialTheme.$stable).getBodySmall(), false, composer, 6, 0, 196606);
                        composer4 = composer;
                        composer4.endReplaceGroup();
                    } else {
                        composer4.startReplaceGroup(-134295773);
                        ComposerKt.sourceInformation(composer4, "145@10516L105");
                        z4 = false;
                        PaymentQr(memberOrder.getQr(), MembershipState.format$default(membershipState, membershipState.text(Intrinsics.areEqual(membershipState.getProvider(), obj) ? "WeChatHint" : "AlipayHint"), null, 2, null), composer4, 0);
                        composer4.endReplaceGroup();
                    }
                    String str6 = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm").withZone(ZoneId.systemDefault()).format(memberOrder.getExpires());
                    String str7 = MembershipState.format$default(membershipState, membershipState.text("ExpiryHint"), null, 2, null);
                    Intrinsics.checkNotNull(str6);
                    z2 = z4;
                    LocalizedUiKt.m8673UiTextIbK3jfQ(StringsKt.replace$default(str7, "{时间}", str6, false, 4, (Object) null), TestTagKt.testTag(Modifier.INSTANCE, "membership_expiry"), CloudColors.INSTANCE.m8559getMuted0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer4, MaterialTheme.$stable).getBodySmall(), false, composer, Videoio.CAP_PROP_XI_DECIMATION_VERTICAL, 12582912, 65528);
                    composer4 = composer;
                    if (StringsKt.isBlank(membershipState.text("RefreshHint"))) {
                        composer4.startReplaceGroup(-144711308);
                        composer4.endReplaceGroup();
                    } else {
                        composer4.startReplaceGroup(-133743539);
                        ComposerKt.sourceInformation(composer4, "149@11104L10,149@11052L103");
                        LocalizedUiKt.m8673UiTextIbK3jfQ(membershipState.text("RefreshHint"), null, CloudColors.INSTANCE.m8559getMuted0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer4, MaterialTheme.$stable).getBodySmall(), false, composer, KyberEngine.KyberPolyBytes, 12582912, 65530);
                        composer4 = composer;
                        composer4.endReplaceGroup();
                    }
                }
                z4 = false;
                String str8 = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm").withZone(ZoneId.systemDefault()).format(memberOrder.getExpires());
                String str9 = MembershipState.format$default(membershipState, membershipState.text("ExpiryHint"), null, 2, null);
                Intrinsics.checkNotNull(str8);
                z2 = z4;
                LocalizedUiKt.m8673UiTextIbK3jfQ(StringsKt.replace$default(str9, "{时间}", str8, false, 4, (Object) null), TestTagKt.testTag(Modifier.INSTANCE, "membership_expiry"), CloudColors.INSTANCE.m8559getMuted0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer4, MaterialTheme.$stable).getBodySmall(), false, composer, Videoio.CAP_PROP_XI_DECIMATION_VERTICAL, 12582912, 65528);
                composer4 = composer;
                if (StringsKt.isBlank(membershipState.text("RefreshHint"))) {
                    composer4.startReplaceGroup(-133743539);
                    ComposerKt.sourceInformation(composer4, "149@11104L10,149@11052L103");
                    LocalizedUiKt.m8673UiTextIbK3jfQ(membershipState.text("RefreshHint"), null, CloudColors.INSTANCE.m8559getMuted0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer4, MaterialTheme.$stable).getBodySmall(), false, composer, KyberEngine.KyberPolyBytes, 12582912, 65530);
                    composer4 = composer;
                    composer4.endReplaceGroup();
                } else {
                    composer4.startReplaceGroup(-144711308);
                    composer4.endReplaceGroup();
                }
            }
            composer4.endReplaceGroup();
            if (membershipState.getAutomatic() || StringsKt.isBlank(membershipState.getMessage())) {
                i4 = -144711308;
                composer4.startReplaceGroup(-144711308);
                composer4.endReplaceGroup();
            } else {
                composer4.startReplaceGroup(-133562592);
                ComposerKt.sourceInformation(composer4, "152@11329L10,152@11251L116");
                LocalizedUiKt.m8673UiTextIbK3jfQ(membershipState.getMessage(), TestTagKt.testTag(Modifier.INSTANCE, "membership_status"), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer4, MaterialTheme.$stable).getBodyMedium(), false, composer, 48, 12582912, 65532);
                composer4 = composer;
                composer4.endReplaceGroup();
                i4 = -144711308;
            }
            MemberPaymentStatus result = membershipState.getResult();
            final MemberPaymentStatus memberPaymentStatus = (result == null || !result.getPaid() || membershipState.getRenewal()) ? null : result;
            if (memberPaymentStatus == null) {
                composer4.startReplaceGroup(-133343423);
                composer4.endReplaceGroup();
                i5 = 54;
                z3 = true;
                weChatApp = null;
            } else {
                composer4.startReplaceGroup(-133343422);
                ComposerKt.sourceInformation(composer4, "*155@11537L135,155@11518L154,158@11738L10,158@11689L70,159@11787L48,159@11876L51,159@11776L151");
                SelectionContainerKt.SelectionContainer(null, ComposableLambdaKt.rememberComposableLambda(-1782851374, true, new Function2() { // from class: com.example.xie.workbench.MembershipContentKt$$ExternalSyntheticLambda15
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return MembershipContentKt.m195x715da3c5(memberPaymentStatus, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composer4, 54), composer4, 48, 1);
                final MemberPaymentStatus memberPaymentStatus2 = memberPaymentStatus;
                i5 = 54;
                weChatApp = null;
                LocalizedUiKt.m8673UiTextIbK3jfQ("会员从付款成功起计时，请在7天内完成注册。", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer4, MaterialTheme.$stable).getBodySmall(), false, composer, 6, 0, 196606);
                ComposerKt.sourceInformationMarkerStart(composer, -1191829883, str3);
                boolean zChangedInstance2 = composer.changedInstance(membershipState) | composer.changedInstance(context) | composer.changed(memberPaymentStatus2);
                Object objRememberedValue2 = composer.rememberedValue();
                if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function0() { // from class: com.example.xie.workbench.MembershipContentKt$$ExternalSyntheticLambda16
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MembershipContentKt.m196xf3298ffc(memberPaymentStatus2, membershipState, context);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                z3 = true;
                ButtonKt.TextButton((Function0) objRememberedValue2, TestTagKt.testTag(Modifier.INSTANCE, "membership_register"), false, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(1843537528, true, new Function3() { // from class: com.example.xie.workbench.MembershipContentKt$$ExternalSyntheticLambda17
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj2, Object obj3, Object obj4) {
                        return MembershipContentKt.m197x715da3c8(membershipState, (RowScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                    }
                }, composer, 54), composer, 805306416, Videoio.CAP_PROP_XI_DEBOUNCE_T0);
                composer4 = composer;
                Unit unit = Unit.INSTANCE;
                composer4.endReplaceGroup();
                Unit unit2 = Unit.INSTANCE;
            }
            FlowLayoutKt.FlowRow(null, Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(8.0f)), null, null, 0, 0, ComposableLambdaKt.rememberComposableLambda(1652548009, z3, new Function3() { // from class: com.example.xie.workbench.MembershipContentKt$$ExternalSyntheticLambda18
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                    return MembershipContentKt.MembershipContent$lambda$82$lambda$81$lambda$80$lambda$64(membershipState, memberTerms, mutableState, context, (FlowRowScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                }
            }, composer4, i5), composer, 1572912, 61);
            if (membershipState.getAutomatic()) {
                composer.startReplaceGroup(-132176613);
                ComposerKt.sourceInformation(composer, "167@12740L2,167@12644L98");
                String strText4 = membershipState.text("UnavailableButton");
                Modifier modifierTestTag2 = TestTagKt.testTag(Modifier.INSTANCE, "membership_pay");
                ComposerKt.sourceInformationMarkerStart(composer, 827023600, str3);
                Object objRememberedValue3 = composer.rememberedValue();
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new Function0() { // from class: com.example.xie.workbench.MembershipContentKt$$ExternalSyntheticLambda19
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue3);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                String str10 = str3;
                int i6 = i4;
                ComponentsKt.PrimaryButton(strText4, modifierTestTag2, false, null, (Function0) objRememberedValue3, composer, 25008, 8);
                if (memberOffers == null) {
                    composer.startReplaceGroup(827024867);
                    ComposerKt.sourceInformation(composer, "168@12857L36,168@12776L117");
                    Modifier modifierTestTag3 = TestTagKt.testTag(Modifier.INSTANCE, "membership_quote");
                    boolean z5 = !membershipState.getBusy();
                    ComposerKt.sourceInformationMarkerStart(composer, 827027378, str10);
                    boolean zChangedInstance3 = composer.changedInstance(membershipState);
                    Object objRememberedValue4 = composer.rememberedValue();
                    if (zChangedInstance3 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue4 = new Function0() { // from class: com.example.xie.workbench.MembershipContentKt$$ExternalSyntheticLambda20
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return MembershipContentKt.m205xcca2144e(membershipState);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue4);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComponentsKt.SecondaryButton("重新加载", modifierTestTag3, false, z5, (Function0) objRememberedValue4, composer, 54, 4);
                } else {
                    composer.startReplaceGroup(i6);
                }
                composer.endReplaceGroup();
                composer.endReplaceGroup();
            } else {
                boolean z6 = z3;
                String str11 = str3;
                int i7 = i4;
                if (membershipState.getOffers() == null) {
                    composer.startReplaceGroup(-131869775);
                    ComposerKt.sourceInformation(composer, "171@13134L16,170@12955L195");
                    if (membershipState.getBusy()) {
                        strText2 = membershipState.text("Loading");
                    } else {
                        strText2 = membershipState.getUsername() == null ? "查看本次价格" : "重新加载";
                    }
                    Modifier modifierTestTag4 = TestTagKt.testTag(Modifier.INSTANCE, "membership_quote");
                    boolean z7 = !membershipState.getBusy();
                    ComposerKt.sourceInformationMarkerStart(composer, 827036222, str11);
                    boolean zChangedInstance4 = composer.changedInstance(membershipState);
                    Object objRememberedValue5 = composer.rememberedValue();
                    if (zChangedInstance4 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue5 = new Function0() { // from class: com.example.xie.workbench.MembershipContentKt$$ExternalSyntheticLambda21
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return MembershipContentKt.m206x2d2e23a7(membershipState);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue5);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComponentsKt.PrimaryButton(strText2, modifierTestTag4, z7, null, (Function0) objRememberedValue5, composer, 48, 8);
                    composer.endReplaceGroup();
                } else {
                    composer.startReplaceGroup(-131610398);
                    ComposerKt.sourceInformation(composer, str2);
                    if (membershipState.getBusy()) {
                        strText = membershipState.text("Creating");
                    } else if (z) {
                        strText = "支付成功";
                    } else if (membershipState.getCanRefresh()) {
                        strText = ((memberOrder != null ? memberOrder.getWeChatApp() : weChatApp) == null || !Intrinsics.areEqual(membershipState.text("RefreshButton"), "刷新付款码")) ? membershipState.text("RefreshButton") : "刷新订单";
                    } else {
                        strText = membershipState.text("PayButton");
                    }
                    if (memberOrder != null) {
                        weChatApp = memberOrder.getWeChatApp();
                    }
                    if (weChatApp != null) {
                        composer.startReplaceGroup(-131249341);
                        ComposerKt.sourceInformation(composer, "180@13678L14,180@13587L105");
                        Modifier modifierTestTag5 = TestTagKt.testTag(Modifier.INSTANCE, "membership_pay");
                        boolean z8 = (membershipState.getBusy() || z) ? z2 : z6;
                        ComposerKt.sourceInformationMarkerStart(composer, 827053628, str11);
                        boolean zChangedInstance5 = composer.changedInstance(membershipState);
                        Object objRememberedValue6 = composer.rememberedValue();
                        if (zChangedInstance5 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue6 = new Function0() { // from class: com.example.xie.workbench.MembershipContentKt$$ExternalSyntheticLambda23
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return MembershipContentKt.m207x56f78940(membershipState);
                                }
                            };
                            composer.updateRememberedValue(objRememberedValue6);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer);
                        ComponentsKt.SecondaryButton(strText, modifierTestTag5, false, z8, (Function0) objRememberedValue6, composer, 48, 4);
                        composer.endReplaceGroup();
                    } else {
                        composer.startReplaceGroup(827054901);
                        ComposerKt.sourceInformation(composer, "181@13804L14,181@13715L103");
                        Modifier modifierTestTag6 = TestTagKt.testTag(Modifier.INSTANCE, "membership_pay");
                        boolean z9 = (membershipState.getBusy() || z) ? z2 : z6;
                        ComposerKt.sourceInformationMarkerStart(composer, 827057660, str11);
                        boolean zChangedInstance6 = composer.changedInstance(membershipState);
                        Object objRememberedValue7 = composer.rememberedValue();
                        if (zChangedInstance6 || objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue7 = new Function0() { // from class: com.example.xie.workbench.MembershipContentKt$$ExternalSyntheticLambda12
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return MembershipContentKt.m208x80c0eec4(membershipState);
                                }
                            };
                            composer.updateRememberedValue(objRememberedValue7);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer);
                        ComponentsKt.PrimaryButton(strText, modifierTestTag6, z9, null, (Function0) objRememberedValue7, composer, 48, 8);
                        composer.endReplaceGroup();
                    }
                    if (!Intrinsics.areEqual(membershipState.getProvider(), obj) || memberOrder == null || z) {
                        composer.startReplaceGroup(i7);
                    } else {
                        composer.startReplaceGroup(-130915068);
                        ComposerKt.sourceInformation(composer, "183@14002L274,183@13916L360");
                        Modifier modifierTestTag7 = TestTagKt.testTag(Modifier.INSTANCE, "membership_wechat_app");
                        boolean z10 = !membershipState.getBusy();
                        ComposerKt.sourceInformationMarkerStart(composer, 827064256, str11);
                        boolean zChangedInstance7 = composer.changedInstance(context) | ((i3 & 14) == 4 ? z6 : z2) | composer.changedInstance(memberOrder) | composer.changedInstance(membershipState);
                        Object objRememberedValue8 = composer.rememberedValue();
                        if (zChangedInstance7 || objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue8 = new Function0() { // from class: com.example.xie.workbench.MembershipContentKt$$ExternalSyntheticLambda13
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return MembershipContentKt.m209x69386c8e(CloudCard, context, memberOrder, membershipState);
                                }
                            };
                            composer.updateRememberedValue(objRememberedValue8);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer);
                        ComponentsKt.PrimaryButton("微信一键支付", modifierTestTag7, z10, null, (Function0) objRememberedValue8, composer, 54, 8);
                    }
                    composer.endReplaceGroup();
                    composer.endReplaceGroup();
                }
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit MembershipContent$lambda$82$lambda$81$lambda$80$lambda$43(final MembershipState membershipState, boolean z, FlowRowScope FlowRow, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(FlowRow, "$this$FlowRow");
        ComposerKt.sourceInformation(composer, "C124@8562L27,124@8596L45,124@8525L216,125@8799L27,125@8833L45,125@8762L216:MembershipContent.kt#o00eoc");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(709191982, i, -1, "com.example.xie.workbench.MembershipContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MembershipContent.kt:124)");
            }
            boolean zAreEqual = Intrinsics.areEqual(membershipState.getProvider(), "Alipay");
            boolean z2 = (membershipState.getAutomatic() || membershipState.getBusy() || z) ? false : true;
            Modifier modifierTestTag = TestTagKt.testTag(Modifier.INSTANCE, "membership_alipay");
            ComposerKt.sourceInformationMarkerStart(composer, -1366303447, "CC(remember):MembershipContent.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(membershipState);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.example.xie.workbench.MembershipContentKt$$ExternalSyntheticLambda33
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MembershipContentKt.m190xce03c56c(membershipState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ChipKt.FilterChip(zAreEqual, (Function0) objRememberedValue, ComposableLambdaKt.rememberComposableLambda(485255067, true, new Function2() { // from class: com.example.xie.workbench.MembershipContentKt$$ExternalSyntheticLambda41
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MembershipContentKt.m191xd4c74b70(membershipState, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), modifierTestTag, z2, null, null, null, null, null, null, null, composer, 3456, 0, 4064);
            boolean zAreEqual2 = Intrinsics.areEqual(membershipState.getProvider(), "WeChat");
            boolean z3 = (membershipState.getAutomatic() || membershipState.getBusy() || z) ? false : true;
            Modifier modifierTestTag2 = TestTagKt.testTag(Modifier.INSTANCE, "membership_wechat");
            ComposerKt.sourceInformationMarkerStart(composer, -1366295863, "CC(remember):MembershipContent.kt#9igjgp");
            boolean zChangedInstance2 = composer.changedInstance(membershipState);
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.example.xie.workbench.MembershipContentKt$$ExternalSyntheticLambda42
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MembershipContentKt.m192xc374879c(membershipState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ChipKt.FilterChip(zAreEqual2, (Function0) objRememberedValue2, ComposableLambdaKt.rememberComposableLambda(651759172, true, new Function2() { // from class: com.example.xie.workbench.MembershipContentKt$$ExternalSyntheticLambda43
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MembershipContentKt.m193xd4c74b88(membershipState, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), modifierTestTag2, z3, null, null, null, null, null, null, null, composer, 3456, 0, 4064);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: MembershipContent$lambda$82$lambda$81$lambda$80$lambda$43$lambda$38$lambda$37 */
    static final Unit m190xce03c56c(MembershipState membershipState) {
        membershipState.provider("Alipay");
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: MembershipContent$lambda$82$lambda$81$lambda$80$lambda$43$lambda$39 */
    static final Unit m191xd4c74b70(MembershipState membershipState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C124@8597L43:MembershipContent.kt#o00eoc");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(485255067, i, -1, "com.example.xie.workbench.MembershipContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MembershipContent.kt:124)");
            }
            LocalizedUiKt.m8673UiTextIbK3jfQ(membershipState.text("Alipay"), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composer, 0, 12582912, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: MembershipContent$lambda$82$lambda$81$lambda$80$lambda$43$lambda$41$lambda$40 */
    static final Unit m192xc374879c(MembershipState membershipState) {
        membershipState.provider("WeChat");
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: MembershipContent$lambda$82$lambda$81$lambda$80$lambda$43$lambda$42 */
    static final Unit m193xd4c74b88(MembershipState membershipState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C125@8834L43:MembershipContent.kt#o00eoc");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(651759172, i, -1, "com.example.xie.workbench.MembershipContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MembershipContent.kt:125)");
            }
            LocalizedUiKt.m8673UiTextIbK3jfQ(membershipState.text("WeChat"), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composer, 0, 12582912, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: MembershipContent$lambda$82$lambda$81$lambda$80$lambda$47$lambda$46 */
    static final Unit m194x285a1690(ColumnScope columnScope, Context context, MemberOrder memberOrder, MembershipState membershipState) {
        Object objM8696constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(memberOrder.getQr())));
            objM8696constructorimpl = Result.m8696constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM8696constructorimpl = Result.m8696constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m8699exceptionOrNullimpl(objM8696constructorimpl) != null) {
            membershipState.messageForUi("无法打开浏览器，请稍后重试");
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: MembershipContent$lambda$82$lambda$81$lambda$80$lambda$54$lambda$50 */
    static final Unit m195x715da3c5(MemberPaymentStatus memberPaymentStatus, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C156@11559L95:MembershipContent.kt#o00eoc");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1782851374, i, -1, "com.example.xie.workbench.MembershipContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MembershipContent.kt:156)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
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
            ComposerKt.sourceInformationMarkerStart(composer, -1572322127, "C156@11567L41,156@11609L44:MembershipContent.kt#o00eoc");
            LocalizedUiKt.m8673UiTextIbK3jfQ("VIP注册码：" + memberPaymentStatus.getRegistrationCode(), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composer, 0, 0, 262142);
            LocalizedUiKt.m8673UiTextIbK3jfQ(memberPaymentStatus.getRegistrationUrl(), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composer, 0, 12582912, 131070);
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

    /* JADX INFO: renamed from: MembershipContent$lambda$82$lambda$81$lambda$80$lambda$54$lambda$52$lambda$51 */
    static final Unit m196xf3298ffc(MemberPaymentStatus memberPaymentStatus, MembershipState membershipState, Context context) {
        MembershipContent$openAccount(membershipState, context, "Register", memberPaymentStatus.getRegistrationUrl());
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: MembershipContent$lambda$82$lambda$81$lambda$80$lambda$54$lambda$53 */
    static final Unit m197x715da3c8(MembershipState membershipState, RowScope TextButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
        ComposerKt.sourceInformation(composer, "C159@11877L49:MembershipContent.kt#o00eoc");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1843537528, i, -1, "com.example.xie.workbench.MembershipContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MembershipContent.kt:159)");
            }
            LocalizedUiKt.m8673UiTextIbK3jfQ(membershipState.text("RegisterLink"), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composer, 0, 12582912, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit MembershipContent$lambda$82$lambda$81$lambda$80$lambda$64(final MembershipState membershipState, MemberTerms memberTerms, final MutableState mutableState, final Context context, FlowRowScope FlowRow, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(FlowRow, "$this$FlowRow");
        ComposerKt.sourceInformation(composer, "C162@12041L24,162@12159L53,162@12030L182,163@12240L21,163@12353L50,163@12229L174:MembershipContent.kt#o00eoc");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1652548009, i, -1, "com.example.xie.workbench.MembershipContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MembershipContent.kt:162)");
            }
            boolean z = membershipState.getAutomatic() || memberTerms != null;
            Modifier modifierTestTag = TestTagKt.testTag(Modifier.INSTANCE, "membership_agreement_link");
            ComposerKt.sourceInformationMarkerStart(composer, -1039261919, "CC(remember):MembershipContent.kt#9igjgp");
            boolean zChanged = composer.changed(mutableState);
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.example.xie.workbench.MembershipContentKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MembershipContentKt.m198xcd4215a3(mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonKt.TextButton((Function0) objRememberedValue, modifierTestTag, z, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(690741132, true, new Function3() { // from class: com.example.xie.workbench.MembershipContentKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return MembershipContentKt.m199x790f492b(membershipState, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer, 54), composer, 805306416, 504);
            boolean z2 = membershipState.getAutomatic() || memberTerms != null;
            Modifier modifierTestTag2 = TestTagKt.testTag(Modifier.INSTANCE, "membership_payment_link");
            ComposerKt.sourceInformationMarkerStart(composer, -1039255554, "CC(remember):MembershipContent.kt#9igjgp");
            boolean zChanged2 = composer.changed(mutableState);
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.example.xie.workbench.MembershipContentKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MembershipContentKt.m200x8bf02de9(mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonKt.TextButton((Function0) objRememberedValue2, modifierTestTag2, z2, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(1900683253, true, new Function3() { // from class: com.example.xie.workbench.MembershipContentKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return MembershipContentKt.m201x790f4943(membershipState, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer, 54), composer, 805306416, 504);
            if (membershipState.getUsername() == null) {
                composer.startReplaceGroup(-1039248851);
                ComposerKt.sourceInformation(composer, "164@12457L31,164@12528L50,164@12446L132");
                ComposerKt.sourceInformationMarkerStart(composer, -1039248600, "CC(remember):MembershipContent.kt#9igjgp");
                boolean zChangedInstance = composer.changedInstance(membershipState) | composer.changedInstance(context);
                Object objRememberedValue3 = composer.rememberedValue();
                if (zChangedInstance || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new Function0() { // from class: com.example.xie.workbench.MembershipContentKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MembershipContentKt.m202x8160f019(membershipState, context);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue3);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                ButtonKt.TextButton((Function0) objRememberedValue3, TestTagKt.testTag(Modifier.INSTANCE, "membership_recover"), false, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-454500527, true, new Function3() { // from class: com.example.xie.workbench.MembershipContentKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return MembershipContentKt.m203x790f4946(membershipState, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composer, 54), composer, 805306416, Videoio.CAP_PROP_XI_DEBOUNCE_T0);
            } else {
                composer.startReplaceGroup(2130672473);
            }
            composer.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: MembershipContent$lambda$82$lambda$81$lambda$80$lambda$64$lambda$56$lambda$55 */
    static final Unit m198xcd4215a3(MutableState mutableState) {
        mutableState.setValue("membership");
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: MembershipContent$lambda$82$lambda$81$lambda$80$lambda$64$lambda$57 */
    static final Unit m199x790f492b(MembershipState membershipState, RowScope TextButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
        ComposerKt.sourceInformation(composer, "C162@12160L51:MembershipContent.kt#o00eoc");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(690741132, i, -1, "com.example.xie.workbench.MembershipContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MembershipContent.kt:162)");
            }
            LocalizedUiKt.m8673UiTextIbK3jfQ(membershipState.text("MembershipLink"), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composer, 0, 12582912, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: MembershipContent$lambda$82$lambda$81$lambda$80$lambda$64$lambda$59$lambda$58 */
    static final Unit m200x8bf02de9(MutableState mutableState) {
        mutableState.setValue("payment");
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: MembershipContent$lambda$82$lambda$81$lambda$80$lambda$64$lambda$60 */
    static final Unit m201x790f4943(MembershipState membershipState, RowScope TextButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
        ComposerKt.sourceInformation(composer, "C163@12354L48:MembershipContent.kt#o00eoc");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1900683253, i, -1, "com.example.xie.workbench.MembershipContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MembershipContent.kt:163)");
            }
            LocalizedUiKt.m8673UiTextIbK3jfQ(membershipState.text("PaymentLink"), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composer, 0, 12582912, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: MembershipContent$lambda$82$lambda$81$lambda$80$lambda$64$lambda$62$lambda$61 */
    static final Unit m202x8160f019(MembershipState membershipState, Context context) {
        MembershipContent$openAccount$default(membershipState, context, "RecoverVipCode", null, 8, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: MembershipContent$lambda$82$lambda$81$lambda$80$lambda$64$lambda$63 */
    static final Unit m203x790f4946(MembershipState membershipState, RowScope TextButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
        ComposerKt.sourceInformation(composer, "C164@12529L48:MembershipContent.kt#o00eoc");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-454500527, i, -1, "com.example.xie.workbench.MembershipContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MembershipContent.kt:164)");
            }
            LocalizedUiKt.m8673UiTextIbK3jfQ(membershipState.text("RecoverLink"), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composer, 0, 12582912, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: MembershipContent$lambda$82$lambda$81$lambda$80$lambda$68$lambda$67 */
    static final Unit m205xcca2144e(MembershipState membershipState) {
        membershipState.initialize(membershipState.getUsername());
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: MembershipContent$lambda$82$lambda$81$lambda$80$lambda$70$lambda$69 */
    static final Unit m206x2d2e23a7(MembershipState membershipState) {
        membershipState.quote();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: MembershipContent$lambda$82$lambda$81$lambda$80$lambda$72$lambda$71 */
    static final Unit m207x56f78940(MembershipState membershipState) {
        membershipState.pay();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: MembershipContent$lambda$82$lambda$81$lambda$80$lambda$74$lambda$73 */
    static final Unit m208x80c0eec4(MembershipState membershipState) {
        membershipState.pay();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: MembershipContent$lambda$82$lambda$81$lambda$80$lambda$79$lambda$78 */
    static final Unit m209x69386c8e(ColumnScope columnScope, Context context, MemberOrder memberOrder, MembershipState membershipState) {
        Object objM8696constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            WeChatPayLauncher.INSTANCE.launch(context, memberOrder);
            objM8696constructorimpl = Result.m8696constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM8696constructorimpl = Result.m8696constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m8703isSuccessimpl(objM8696constructorimpl)) {
            membershipState.messageForUi("付款后请返回此页确认结果。");
        }
        Throwable thM8699exceptionOrNullimpl = Result.m8699exceptionOrNullimpl(objM8696constructorimpl);
        if (thM8699exceptionOrNullimpl != null) {
            String message = thM8699exceptionOrNullimpl.getMessage();
            if (message == null) {
                message = "无法打开微信支付，请重试";
            }
            membershipState.messageForUi(message);
        }
        return Unit.INSTANCE;
    }

    static final Unit MembershipContent$lambda$84$lambda$83(MutableState mutableState) {
        mutableState.setValue(null);
        return Unit.INSTANCE;
    }

    static final Unit MembershipContent$lambda$89(String str, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C198@14790L27:MembershipContent.kt#o00eoc");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-249982384, i, -1, "com.example.xie.workbench.MembershipContent.<anonymous> (MembershipContent.kt:198)");
            }
            LocalizedUiKt.m8673UiTextIbK3jfQ(str, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composer, 0, 12582912, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit MembershipContent$lambda$92(String str, String str2, Composer composer, int i) {
        Composer composer2 = composer;
        ComposerKt.sourceInformation(composer2, "C199@14890L21,199@14838L359:MembershipContent.kt#o00eoc");
        boolean z = false;
        int i2 = 2;
        if (!composer2.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1680248465, i, -1, "com.example.xie.workbench.MembershipContent.<anonymous> (MembershipContent.kt:199)");
            }
            Object obj = null;
            Modifier modifierTestTag = TestTagKt.testTag(ScrollKt.verticalScroll$default(SizeKt.m1481heightInVpY3zN4$default(Modifier.INSTANCE, 0.0f, C1364Dp.m8149constructorimpl(440.0f), 1, null), ScrollKt.rememberScrollState(0, composer2, 0, 1), false, null, false, 14, null), Intrinsics.areEqual(str, PDAnnotationText.NAME_HELP) ? "membership_help_body" : "membership_agreement");
            ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer2, 0);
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
            ComposerKt.sourceInformationMarkerStart(composer2, 933044714, "C:MembershipContent.kt#o00eoc");
            composer2.startReplaceGroup(584287948);
            ComposerKt.sourceInformation(composer2, "*200@15066L10,200@15036L145");
            for (String str3 : StringsKt.lines(str2)) {
                LocalizedUiKt.m8673UiTextIbK3jfQ(str3, null, 0L, 0L, null, StringsKt.startsWith$default(str3, "【重要】", z, i2, obj) ? FontWeight.INSTANCE.getBold() : FontWeight.INSTANCE.getNormal(), null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodyMedium(), false, composer, 0, 12582912, 65502);
                composer2 = composer;
                obj = obj;
                z = z;
                i2 = i2;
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
        }
        return Unit.INSTANCE;
    }

    static final Unit MembershipContent$lambda$88(final MutableState mutableState, final MembershipState membershipState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C202@15234L16,202@15251L53,202@15223L81:MembershipContent.kt#o00eoc");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(619028812, i, -1, "com.example.xie.workbench.MembershipContent.<anonymous> (MembershipContent.kt:202)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, -2113765412, "CC(remember):MembershipContent.kt#9igjgp");
            boolean zChanged = composer.changed(mutableState);
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.example.xie.workbench.MembershipContentKt$$ExternalSyntheticLambda24
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MembershipContentKt.MembershipContent$lambda$88$lambda$86$lambda$85(mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(599662601, true, new Function3() { // from class: com.example.xie.workbench.MembershipContentKt$$ExternalSyntheticLambda25
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return MembershipContentKt.MembershipContent$lambda$88$lambda$87(membershipState, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer, 54), composer, 805306368, Videoio.CAP_PROP_XI_DEBOUNCE_POL);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit MembershipContent$lambda$88$lambda$86$lambda$85(MutableState mutableState) {
        mutableState.setValue(null);
        return Unit.INSTANCE;
    }

    static final Unit MembershipContent$lambda$88$lambda$87(MembershipState membershipState, RowScope TextButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
        ComposerKt.sourceInformation(composer, "C202@15252L51:MembershipContent.kt#o00eoc");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(599662601, i, -1, "com.example.xie.workbench.MembershipContent.<anonymous>.<anonymous> (MembershipContent.kt:202)");
            }
            LocalizedUiKt.m8673UiTextIbK3jfQ(membershipState.text("AgreementClose"), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composer, 0, 12582912, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:54:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:58:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:60:0x0122  */
    /* JADX WARN: Code duplicated, block: B:63:0x012b  */
    /* JADX WARN: Code duplicated, block: B:64:0x0132  */
    /* JADX WARN: Code duplicated, block: B:68:0x0153  */
    /* JADX WARN: Code duplicated, block: B:71:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:74:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:75:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:78:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:82:0x02dd  */
    /* JADX WARN: Code duplicated, block: B:92:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:? A[RETURN, SYNTHETIC] */
    private static final void PaymentQr(final String str, String str2, Composer composer, final int i) {
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Function2<? super Composer, ? super Integer, Unit> function2;
        Object objM8696constructorimpl;
        final Bitmap bitmap;
        boolean zChangedInstance;
        Object objRememberedValue;
        Function0<ComposeUiNode> constructor;
        final String str3 = str2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1297059978);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(PaymentQr)N(content,instruction)208@15403L446,218@15993L29,218@15969L53,219@16066L7,220@16119L351:MembershipContent.kt#o00eoc");
        int i2 = (i & 6) == 0 ? (composerStartRestartGroup.changed(str) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(str3) ? 32 : 16;
        }
        int i3 = i2;
        if (composerStartRestartGroup.shouldExecute((i3 & 19) != 18, i3 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1297059978, i3, -1, "com.example.xie.workbench.PaymentQr (MembershipContent.kt:207)");
            }
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 934126248, "CC(remember):MembershipContent.kt#9igjgp");
            boolean z = (i3 & 14) == 4;
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (z || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    BitMatrix bitMatrixEncode = new QRCodeWriter().encode(str, BarcodeFormat.QR_CODE, 512, 512);
                    int[] iArr = new int[262144];
                    int i4 = 0;
                    for (int i5 = 262144; i4 < i5; i5 = 262144) {
                        try {
                            iArr[i4] = bitMatrixEncode.get(i4 % 512, i4 / 512) ? -16777216 : -1;
                            i4++;
                        } catch (Throwable th) {
                            th = th;
                            Result.Companion companion2 = Result.INSTANCE;
                            objM8696constructorimpl = Result.m8696constructorimpl(ResultKt.createFailure(th));
                            if (Result.m8702isFailureimpl(objM8696constructorimpl)) {
                                objM8696constructorimpl = null;
                            }
                            objRememberedValue2 = (Bitmap) objM8696constructorimpl;
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            bitmap = (Bitmap) objRememberedValue2;
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            if (bitmap == null) {
                                composerStartRestartGroup.startReplaceGroup(-1106404069);
                                ComposerKt.sourceInformation(composerStartRestartGroup, "215@15922L10,215@15881L62");
                                LocalizedUiKt.m8673UiTextIbK3jfQ("付款码暂时无法显示，请刷新", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, MaterialTheme.$stable).getBodySmall(), false, composerStartRestartGroup, 6, 0, 196606);
                                composerStartRestartGroup.endReplaceGroup();
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                                if (scopeUpdateScopeEndRestartGroup != null) {
                                    return;
                                } else {
                                    function2 = new Function2() { // from class: com.example.xie.workbench.MembershipContentKt$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj, Object obj2) {
                                            return MembershipContentKt.PaymentQr$lambda$96(str, str3, i, (Composer) obj, ((Integer) obj2).intValue());
                                        }
                                    };
                                }
                            } else {
                                composerStartRestartGroup.startReplaceGroup(-1122151976);
                                composerStartRestartGroup.endReplaceGroup();
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 934144711, "CC(remember):MembershipContent.kt#9igjgp");
                                zChangedInstance = composerStartRestartGroup.changedInstance(bitmap);
                                objRememberedValue = composerStartRestartGroup.rememberedValue();
                                if (zChangedInstance) {
                                    objRememberedValue = new Function1() { // from class: com.example.xie.workbench.MembershipContentKt$$ExternalSyntheticLambda11
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return MembershipContentKt.PaymentQr$lambda$99$lambda$98(bitmap, (DisposableEffectScope) obj);
                                        }
                                    };
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                } else {
                                    objRememberedValue = new Function1() { // from class: com.example.xie.workbench.MembershipContentKt$$ExternalSyntheticLambda11
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return MembershipContentKt.PaymentQr$lambda$99$lambda$98(bitmap, (DisposableEffectScope) obj);
                                        }
                                    };
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                }
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                EffectsKt.DisposableEffect(bitmap, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) objRememberedValue, composerStartRestartGroup, 0);
                                ProvidableCompositionLocal<Configuration> localConfiguration = AndroidCompositionLocals_androidKt.getLocalConfiguration();
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                                Object objConsume = composerStartRestartGroup.consume(localConfiguration);
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                float fM8149constructorimpl = C1364Dp.m8149constructorimpl(Math.min(230, RangesKt.coerceAtLeast(((Configuration) objConsume).screenHeightDp / 2, 120)));
                                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                                Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
                                Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(8.0f));
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_4, centerHorizontally, composerStartRestartGroup, 54);
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                                int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxWidth$default);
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
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -4821248, "C221@16257L110,222@16413L10,222@16376L88:MembershipContent.kt#o00eoc");
                                ImageKt.m950Image5hnEew(AndroidImageBitmap_androidKt.asImageBitmap(bitmap), str3, TestTagKt.testTag(BackgroundKt.m893backgroundbw27NRU$default(SizeKt.m1493size3ABfNKs(Modifier.INSTANCE, fM8149constructorimpl), Color.INSTANCE.m5403getWhite0d7_KjU(), null, 2, null), "membership_qr"), null, null, 0.0f, null, 0, composerStartRestartGroup, i3 & 112, Imgcodecs.IMWRITE_PNG_ALL_FILTERS);
                                str3 = str2;
                                LocalizedUiKt.m8673UiTextIbK3jfQ(str3, null, CloudColors.INSTANCE.m8559getMuted0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, MaterialTheme.$stable).getBodySmall(), false, composerStartRestartGroup, ((i3 >> 3) & 14) | KyberEngine.KyberPolyBytes, 12582912, 65530);
                                composerStartRestartGroup = composerStartRestartGroup;
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                composerStartRestartGroup.endNode();
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                                if (scopeUpdateScopeEndRestartGroup != null) {
                                    function2 = new Function2() { // from class: com.example.xie.workbench.MembershipContentKt$$ExternalSyntheticLambda22
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj, Object obj2) {
                                            return MembershipContentKt.PaymentQr$lambda$101(str, str3, i, (Composer) obj, ((Integer) obj2).intValue());
                                        }
                                    };
                                }
                            }
                            scopeUpdateScopeEndRestartGroup.updateScope(function2);
                        }
                    }
                    objM8696constructorimpl = Result.m8696constructorimpl(Bitmap.createBitmap(iArr, 512, 512, Bitmap.Config.ARGB_8888));
                } catch (Throwable th2) {
                    th = th2;
                }
                if (Result.m8702isFailureimpl(objM8696constructorimpl)) {
                    objM8696constructorimpl = null;
                }
                objRememberedValue2 = (Bitmap) objM8696constructorimpl;
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            bitmap = (Bitmap) objRememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (bitmap == null) {
                composerStartRestartGroup.startReplaceGroup(-1106404069);
                ComposerKt.sourceInformation(composerStartRestartGroup, "215@15922L10,215@15881L62");
                LocalizedUiKt.m8673UiTextIbK3jfQ("付款码暂时无法显示，请刷新", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, MaterialTheme.$stable).getBodySmall(), false, composerStartRestartGroup, 6, 0, 196606);
                composerStartRestartGroup.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    return;
                } else {
                    function2 = new Function2() { // from class: com.example.xie.workbench.MembershipContentKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return MembershipContentKt.PaymentQr$lambda$96(str, str3, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    };
                }
            } else {
                composerStartRestartGroup.startReplaceGroup(-1122151976);
                composerStartRestartGroup.endReplaceGroup();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 934144711, "CC(remember):MembershipContent.kt#9igjgp");
                zChangedInstance = composerStartRestartGroup.changedInstance(bitmap);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function1() { // from class: com.example.xie.workbench.MembershipContentKt$$ExternalSyntheticLambda11
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return MembershipContentKt.PaymentQr$lambda$99$lambda$98(bitmap, (DisposableEffectScope) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                EffectsKt.DisposableEffect(bitmap, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) objRememberedValue, composerStartRestartGroup, 0);
                ProvidableCompositionLocal<Configuration> localConfiguration2 = AndroidCompositionLocals_androidKt.getLocalConfiguration();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume2 = composerStartRestartGroup.consume(localConfiguration2);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                float fM8149constructorimpl2 = C1364Dp.m8149constructorimpl(Math.min(230, RangesKt.coerceAtLeast(((Configuration) objConsume2).screenHeightDp / 2, 120)));
                Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                Alignment.Horizontal centerHorizontally2 = Alignment.INSTANCE.getCenterHorizontally();
                Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_5 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(8.0f));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_5, centerHorizontally2, composerStartRestartGroup, 54);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxWidth$default2);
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
                Composer composerM4636constructorimpl2 = Updater.m4636constructorimpl(composerStartRestartGroup);
                Updater.m4644setimpl(composerM4636constructorimpl2, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4644setimpl(composerM4636constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4640initimpl(composerM4636constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4642reconcileimpl(composerM4636constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4644setimpl(composerM4636constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -4821248, "C221@16257L110,222@16413L10,222@16376L88:MembershipContent.kt#o00eoc");
                ImageKt.m950Image5hnEew(AndroidImageBitmap_androidKt.asImageBitmap(bitmap), str3, TestTagKt.testTag(BackgroundKt.m893backgroundbw27NRU$default(SizeKt.m1493size3ABfNKs(Modifier.INSTANCE, fM8149constructorimpl2), Color.INSTANCE.m5403getWhite0d7_KjU(), null, 2, null), "membership_qr"), null, null, 0.0f, null, 0, composerStartRestartGroup, i3 & 112, Imgcodecs.IMWRITE_PNG_ALL_FILTERS);
                str3 = str2;
                LocalizedUiKt.m8673UiTextIbK3jfQ(str3, null, CloudColors.INSTANCE.m8559getMuted0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, MaterialTheme.$stable).getBodySmall(), false, composerStartRestartGroup, ((i3 >> 3) & 14) | KyberEngine.KyberPolyBytes, 12582912, 65530);
                composerStartRestartGroup = composerStartRestartGroup;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            scopeUpdateScopeEndRestartGroup.updateScope(function2);
        }
        composerStartRestartGroup.skipToGroupEnd();
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            function2 = new Function2() { // from class: com.example.xie.workbench.MembershipContentKt$$ExternalSyntheticLambda22
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MembershipContentKt.PaymentQr$lambda$101(str, str3, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            };
            scopeUpdateScopeEndRestartGroup.updateScope(function2);
        }
    }

    static final Unit MembershipContent$lambda$82$lambda$81(final MemberOffers memberOffers, final MembershipState membershipState, final boolean z, final MemberPlan memberPlan, final MutableState mutableState, final MemberOrder memberOrder, final Context context, final MemberTerms memberTerms, ColumnScope ScrollPage, Composer composer, int i) {
        int i2;
        String str;
        int i3;
        boolean z2;
        int i4;
        Composer composer2 = composer;
        Intrinsics.checkNotNullParameter(ScrollPage, "$this$ScrollPage");
        ComposerKt.sourceInformation(composer2, "C61@3091L1015,61@3067L1039,105@6946L553,112@7518L6800,112@7508L6810:MembershipContent.kt#o00eoc");
        if (composer2.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1307422319, i, -1, "com.example.xie.workbench.MembershipContent.<anonymous>.<anonymous>.<anonymous> (MembershipContent.kt:61)");
            }
            ComponentsKt.m8569CloudCard3Q90X8A(null, 0L, C1364Dp.m8149constructorimpl(8.0f), 0.0f, ComposableLambdaKt.rememberComposableLambda(-138166473, true, new Function3() { // from class: com.example.xie.workbench.MembershipContentKt$$ExternalSyntheticLambda36
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return MembershipContentKt.MembershipContent$lambda$82$lambda$81$lambda$19(membershipState, z, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer2, 54), composer2, 24960, 11);
            if (memberOffers != null) {
                composer2.startReplaceGroup(1641255452);
                ComposerKt.sourceInformation(composer2, "73@4316L2611");
                if (StringsKt.isBlank(membershipState.text("PlanTitle"))) {
                    i4 = -553112988;
                    str = "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh";
                    i3 = -1159599143;
                    composer2.startReplaceGroup(1637068561);
                } else {
                    composer2.startReplaceGroup(1641227614);
                    ComposerKt.sourceInformation(composer2, "72@4238L10,72@4188L115");
                    i4 = -553112988;
                    i3 = -1159599143;
                    str = "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh";
                    LocalizedUiKt.m8673UiTextIbK3jfQ(membershipState.text("PlanTitle"), null, 0L, 0L, null, FontWeight.INSTANCE.getBold(), null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getTitleSmall(), false, composer, ProfileVerifier.CompilationStatus.f218xf2722a21, 12582912, 65502);
                    composer2 = composer;
                }
                composer2.endReplaceGroup();
                Modifier modifierSelectableGroup = SelectableGroupKt.selectableGroup(Modifier.INSTANCE);
                Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(8.0f));
                ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer2, 6);
                ComposerKt.sourceInformationMarkerStart(composer2, i3, str);
                int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer2, modifierSelectableGroup);
                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer2, i4, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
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
                ComposerKt.sourceInformationMarkerStart(composer2, -1083816512, "C:MembershipContent.kt#o00eoc");
                composer2.startReplaceGroup(-2113171092);
                ComposerKt.sourceInformation(composer2, "*76@4613L6,76@4628L2267,76@4541L2354");
                List<MemberPlan> plans = membershipState.getPlans();
                if (plans == null) {
                    plans = CollectionsKt.emptyList();
                }
                for (final MemberPlan memberPlan2 : plans) {
                    final boolean zAreEqual = Intrinsics.areEqual(membershipState.getSelected(), memberPlan2.getCode());
                    CloudColors cloudColors = CloudColors.INSTANCE;
                    SurfaceKt.m3198SurfaceT9BRK9s(null, MaterialTheme.INSTANCE.getShapes(composer2, MaterialTheme.$stable).getMedium(), zAreEqual ? cloudColors.m8551getBlueSoft0d7_KjU() : cloudColors.m8567getSurface0d7_KjU(), 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-606337975, true, new Function2() { // from class: com.example.xie.workbench.MembershipContentKt$$ExternalSyntheticLambda37
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return MembershipContentKt.m185x569c17e2(memberPlan2, zAreEqual, membershipState, z, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composer2, 54), composer, 12582912, Imgproc.COLOR_YUV2RGBA_YVYU);
                    composer2 = composer;
                }
                i2 = 54;
                composer2.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
            } else {
                i2 = 54;
                str = "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh";
                i3 = -1159599143;
                composer2.startReplaceGroup(1637068561);
            }
            composer2.endReplaceGroup();
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Alignment.Vertical top = Alignment.INSTANCE.getTop();
            ComposerKt.sourceInformationMarkerStart(composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), top, composer2, 48);
            ComposerKt.sourceInformationMarkerStart(composer2, i3, str);
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer2, modifierFillMaxWidth$default);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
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
            ComposerKt.sourceInformationMarkerStart(composer2, 1211804122, "C107@7194L10,107@7105L140:MembershipContent.kt#o00eoc");
            String strPlanText = memberPlan != null ? membershipState.planText(memberPlan, "Disclosure") : null;
            if (strPlanText == null) {
                strPlanText = "";
            }
            LocalizedUiKt.m8673UiTextIbK3jfQ(strPlanText, TestTagKt.testTag(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), "membership_disclosure"), CloudColors.INSTANCE.m8559getMuted0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodySmall(), false, composer, KyberEngine.KyberPolyBytes, 12582912, 65528);
            Composer composer3 = composer;
            if (StringsKt.isBlank(membershipState.text("HelpText"))) {
                z2 = true;
                composer3.startReplaceGroup(1204823789);
            } else {
                composer3.startReplaceGroup(1701667059);
                ComposerKt.sourceInformation(composer3, "108@7310L18,108@7374L45,108@7299L190");
                ComposerKt.sourceInformationMarkerStart(composer3, 1701667239, "CC(remember):MembershipContent.kt#9igjgp");
                boolean zChanged = composer3.changed(mutableState);
                Object objRememberedValue = composer3.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.example.xie.workbench.MembershipContentKt$$ExternalSyntheticLambda38
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MembershipContentKt.m188x3513716f(mutableState);
                        }
                    };
                    composer3.updateRememberedValue(objRememberedValue);
                }
                Function0 function0 = (Function0) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composer3);
                Modifier modifierTestTag = TestTagKt.testTag(Modifier.INSTANCE, "membership_help");
                ComposerKt.sourceInformationMarkerStart(composer3, 1701669314, "CC(remember):MembershipContent.kt#9igjgp");
                boolean zChangedInstance = composer3.changedInstance(membershipState);
                Object objRememberedValue2 = composer3.rememberedValue();
                if (zChangedInstance || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function1() { // from class: com.example.xie.workbench.MembershipContentKt$$ExternalSyntheticLambda39
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return MembershipContentKt.m189x5edcd6f3(membershipState, (SemanticsPropertyReceiver) obj);
                        }
                    };
                    composer3.updateRememberedValue(objRememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composer3);
                z2 = true;
                IconButtonKt.IconButton(function0, SemanticsModifierKt.semantics$default(modifierTestTag, false, (Function1) objRememberedValue2, 1, null), false, null, null, null, ComposableSingletons$MembershipContentKt.INSTANCE.m8597getLambda$2056516242$app(), composer3, 1572864, 60);
                composer3 = composer3;
            }
            composer3.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComponentsKt.m8569CloudCard3Q90X8A(null, 0L, 0.0f, 0.0f, ComposableLambdaKt.rememberComposableLambda(-1943271506, z2, new Function3() { // from class: com.example.xie.workbench.MembershipContentKt$$ExternalSyntheticLambda40
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return MembershipContentKt.MembershipContent$lambda$82$lambda$81$lambda$80(memberPlan, membershipState, memberOrder, z, context, memberOffers, memberTerms, mutableState, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer3, i2), composer3, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final DisposableEffectResult PaymentQr$lambda$99$lambda$98(final Bitmap bitmap, DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        return new DisposableEffectResult() { // from class: com.example.xie.workbench.MembershipContentKt$PaymentQr$lambda$99$lambda$98$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
                bitmap.recycle();
            }
        };
    }
}
