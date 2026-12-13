package com.example.xie.workbench;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.net.Uri;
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
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.ChipKt;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.OutlinedTextFieldKt;
import androidx.compose.material3.RadioButtonKt;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TabKt;
import androidx.compose.material3.TextFieldColors;
import androidx.compose.p000ui.Alignment;
import androidx.compose.p000ui.ComposedModifierKt;
import androidx.compose.p000ui.Modifier;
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
import androidx.compose.p000ui.unit.C0747Dp;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.Updater;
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
import com.example.xie.workbench.auth.WeChatPayLauncher;
import com.example.xie.workbench.localization.LocalizedUiKt;
import com.tom_roush.pdfbox.pdmodel.interactive.annotation.PDAnnotationText;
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
import kotlin.text.StringsKt;
import org.bouncycastle.pqc.crypto.crystals.kyber.KyberEngine;
import org.opencv.imgproc.Imgproc;
import org.opencv.videoio.Videoio;

/* compiled from: MembershipContent.kt */
@Metadata(m443d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a\u0015\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0001¢\u0006\u0002\u0010\u0004\u001a\u001d\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0003¢\u0006\u0002\u0010\t¨\u0006\n²\u0006\f\u0010\u000b\u001a\u0004\u0018\u00010\u0007X\u008a\u008e\u0002"}, m444d2 = {"MembershipContent", "", "member", "Lcom/example/xie/workbench/auth/MembershipState;", "(Lcom/example/xie/workbench/auth/MembershipState;Landroidx/compose/runtime/Composer;I)V", "PaymentQr", "content", "", "instruction", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "app", "agreement"}, m445k = 2, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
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

    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r10v24 java.lang.String, still in use, count: 2, list:
          (r10v24 java.lang.String) from 0x0389: IF  (r10v24 java.lang.String) == (null java.lang.String)  -> B:79:0x0397 A[HIDDEN]
          (r10v24 java.lang.String) from 0x0399: PHI (r10v22 java.lang.String) = (r10v20 java.lang.String), (r10v24 java.lang.String) binds: [B:83:0x0395, B:77:0x0389] A[DONT_GENERATE, DONT_INLINE]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:114)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:62)
        	at jadx.core.dex.visitors.regions.TernaryMod.visitRegion(TernaryMod.java:53)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
        */
    public static final void MembershipContent(final com.example.xie.workbench.auth.MembershipState r33, androidx.compose.runtime.Composer r34, final int r35) {
        /*
            Method dump skipped, instructions count: 1074
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.MembershipContentKt.MembershipContent(com.example.xie.workbench.auth.MembershipState, androidx.compose.runtime.Composer, int):void");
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
        Object m8696constructorimpl;
        String accountUrl;
        try {
            Result.Companion companion = Result.INSTANCE;
            accountUrl = membershipState.accountUrl(str, str2);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            m8696constructorimpl = Result.m8696constructorimpl(ResultKt.createFailure(th));
        }
        if (accountUrl == null) {
            throw new IllegalStateException("账号页面暂不可用，请稍后重试".toString());
        }
        context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(accountUrl)));
        m8696constructorimpl = Result.m8696constructorimpl(Unit.INSTANCE);
        Throwable m8699exceptionOrNullimpl = Result.m8699exceptionOrNullimpl(m8696constructorimpl);
        if (m8699exceptionOrNullimpl != null) {
            String message = m8699exceptionOrNullimpl.getMessage();
            if (message == null) {
                message = "无法打开浏览器，请稍后重试";
            }
            membershipState.messageForUi(message);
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
                final boolean booleanValue = ((Boolean) it.next()).booleanValue();
                boolean z3 = membershipState.getAutomatic() == booleanValue ? z2 : false;
                boolean z4 = (membershipState.getBusy() || z) ? false : z2;
                Modifier testTag = TestTagKt.testTag(Modifier.INSTANCE, booleanValue ? "membership_mode_auto" : "membership_mode_single");
                ComposerKt.sourceInformationMarkerStart(composer2, -203253155, "CC(remember):MembershipContent.kt#9igjgp");
                boolean changedInstance = composer2.changedInstance(membershipState) | composer2.changed(booleanValue);
                Object rememberedValue = composer2.rememberedValue();
                if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function0() { // from class: com.example.xie.workbench.MembershipContentKt$$ExternalSyntheticLambda26
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MembershipContentKt.m182x2a9a7a68(MembershipState.this, booleanValue);
                        }
                    };
                    composer2.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                TabKt.m3232TabwqdebIU(z3, (Function0) rememberedValue, testTag, z4, ComposableLambdaKt.rememberComposableLambda(-1640945429, z2, new Function2() { // from class: com.example.xie.workbench.MembershipContentKt$$ExternalSyntheticLambda27
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return MembershipContentKt.MembershipContent$lambda$82$lambda$12$lambda$11$lambda$10(MembershipState.this, booleanValue, (Composer) obj, ((Integer) obj2).intValue());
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

    /* renamed from: MembershipContent$lambda$82$lambda$12$lambda$11$lambda$9$lambda$8 */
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
        String str;
        boolean z2;
        Composer composer2;
        final MembershipState membershipState2 = membershipState;
        Intrinsics.checkNotNullParameter(CloudCard, "$this$CloudCard");
        ComposerKt.sourceInformation(composer, "C62@3239L10,62@3105L172:MembershipContent.kt#o00eoc");
        boolean z3 = false;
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
                boolean changedInstance = composer.changedInstance(membershipState2);
                Object rememberedValue = composer.rememberedValue();
                if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function1() { // from class: com.example.xie.workbench.MembershipContentKt$$ExternalSyntheticLambda46
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return MembershipContentKt.m183x164f9500(MembershipState.this, (String) obj);
                        }
                    };
                    composer.updateRememberedValue(rememberedValue);
                }
                Function1 function1 = (Function1) rememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composer);
                Modifier testTag = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "membership_phone");
                if (membershipState2.getBusy() || z) {
                    str = "CC(remember):MembershipContent.kt#9igjgp";
                    z2 = false;
                } else {
                    str = "CC(remember):MembershipContent.kt#9igjgp";
                    z2 = true;
                }
                OutlinedTextFieldKt.OutlinedTextField(phone, (Function1<? super String, Unit>) function1, testTag, z2, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(1393725497, true, new Function2() { // from class: com.example.xie.workbench.MembershipContentKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return MembershipContentKt.MembershipContent$lambda$82$lambda$81$lambda$19$lambda$15(MembershipState.this, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composer, 54), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, composer, 1573248, 12582912, 0, 8257456);
                String email = membershipState.getEmail();
                ComposerKt.sourceInformationMarkerStart(composer, 366024852, str);
                membershipState2 = membershipState;
                boolean changedInstance2 = composer.changedInstance(membershipState2);
                Object rememberedValue2 = composer.rememberedValue();
                if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue2 = new Function1() { // from class: com.example.xie.workbench.MembershipContentKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return MembershipContentKt.m184xd4fdad46(MembershipState.this, (String) obj);
                        }
                    };
                    composer.updateRememberedValue(rememberedValue2);
                }
                Function1 function12 = (Function1) rememberedValue2;
                ComposerKt.sourceInformationMarkerEnd(composer);
                Modifier testTag2 = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "membership_email");
                if (!membershipState2.getBusy() && !z) {
                    z3 = true;
                }
                OutlinedTextFieldKt.OutlinedTextField(email, (Function1<? super String, Unit>) function12, testTag2, z3, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(1900274146, true, new Function2() { // from class: com.example.xie.workbench.MembershipContentKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return MembershipContentKt.MembershipContent$lambda$82$lambda$81$lambda$19$lambda$18(MembershipState.this, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composer, 54), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, composer, 1573248, 12582912, 0, 8257456);
                composer2 = composer;
                composer2.endReplaceGroup();
            }
            String text = membershipState2.text(membershipState2.getUsername() == null ? "GuestHint" : "RenewalHint");
            if (StringsKt.isBlank(text)) {
                composer2.startReplaceGroup(-1541794837);
            } else {
                composer2.startReplaceGroup(-1537808454);
                ComposerKt.sourceInformation(composer2, "69@4045L10,69@4015L81");
                LocalizedUiKt.m8673UiTextIbK3jfQ(text, null, CloudColors.INSTANCE.m8559getMuted0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodySmall(), false, composer, KyberEngine.KyberPolyBytes, 12582912, 65530);
                composer2 = composer;
            }
            composer2.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* renamed from: MembershipContent$lambda$82$lambda$81$lambda$19$lambda$14$lambda$13 */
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

    /* renamed from: MembershipContent$lambda$82$lambda$81$lambda$19$lambda$17$lambda$16 */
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

    /* renamed from: MembershipContent$lambda$82$lambda$81$lambda$28$lambda$27$lambda$26 */
    static final Unit m185x569c17e2(final MemberPlan memberPlan, boolean z, final MembershipState membershipState, boolean z2, Composer composer, int i) {
        final boolean z3;
        ComposerKt.sourceInformation(composer, "C79@4861L28,77@4654L2219:MembershipContent.kt#o00eoc");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-606337975, i, -1, "com.example.xie.workbench.MembershipContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MembershipContent.kt:77)");
            }
            Modifier testTag = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "membership_plan_" + memberPlan.getCode());
            boolean z4 = (membershipState.getBusy() || z2) ? false : true;
            Role m7361boximpl = Role.m7361boximpl(Role.INSTANCE.m7373getRadioButtono7Vup1c());
            ComposerKt.sourceInformationMarkerStart(composer, 1424765765, "CC(remember):MembershipContent.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(membershipState) | composer.changedInstance(memberPlan);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.example.xie.workbench.MembershipContentKt$$ExternalSyntheticLambda44
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MembershipContentKt.m186x1e0e611(MembershipState.this, memberPlan);
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            Modifier m1448paddingVpY3zN4 = PaddingKt.m1448paddingVpY3zN4(SelectableKt.m1722selectableoSLSa3U$default(testTag, z, z4, m7361boximpl, null, (Function0) rememberedValue, 8, null), C0747Dp.m8149constructorimpl(12.0f), C0747Dp.m8149constructorimpl(8.0f));
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical m1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C0747Dp.m8149constructorimpl(10.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(m1317spacedBy0680j_4, centerVertically, composer, 54);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, m1448paddingVpY3zN4);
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
            ComposerKt.sourceInformationMarkerStart(composer, -860764978, "C83@5143L59,84@5262L7,86@5556L1291,85@5359L1488:MembershipContent.kt#o00eoc");
            RadioButtonKt.RadioButton(z, null, null, (membershipState.getBusy() || z2) ? false : true, null, null, composer, 48, 52);
            ProvidableCompositionLocal<Configuration> localConfiguration = AndroidCompositionLocals_androidKt.getLocalConfiguration();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = composer.consume(localConfiguration);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (((Configuration) consume).screenWidthDp < 360) {
                composer.startReplaceGroup(-860716010);
                composer.endReplaceGroup();
                z3 = true;
            } else {
                composer.startReplaceGroup(1357709718);
                ComposerKt.sourceInformation(composer, "84@5308L7");
                ProvidableCompositionLocal<Configuration> localConfiguration2 = AndroidCompositionLocals_androidKt.getLocalConfiguration();
                ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object consume2 = composer.consume(localConfiguration2);
                ComposerKt.sourceInformationMarkerEnd(composer);
                z3 = ((Configuration) consume2).fontScale > 1.2f;
                composer.endReplaceGroup();
            }
            FlowLayoutKt.FlowRow(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), Arrangement.INSTANCE.m1317spacedBy0680j_4(C0747Dp.m8149constructorimpl(10.0f)), Arrangement.INSTANCE.m1317spacedBy0680j_4(C0747Dp.m8149constructorimpl(4.0f)), null, z3 ? 1 : 2, 0, ComposableLambdaKt.rememberComposableLambda(361702226, true, new Function3() { // from class: com.example.xie.workbench.MembershipContentKt$$ExternalSyntheticLambda45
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

    /* renamed from: MembershipContent$lambda$82$lambda$81$lambda$28$lambda$27$lambda$26$lambda$21$lambda$20 */
    static final Unit m186x1e0e611(MembershipState membershipState, MemberPlan memberPlan) {
        membershipState.select(memberPlan.getCode());
        return Unit.INSTANCE;
    }

    /* renamed from: MembershipContent$lambda$82$lambda$81$lambda$28$lambda$27$lambda$26$lambda$25$lambda$24 */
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
            Modifier weight$default = RowScope.weight$default(flowRowScope, Modifier.INSTANCE, 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, weight$default);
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
            ComposerKt.sourceInformationMarkerStart(composer, 1662667172, "C88@5704L10,88@5648L95:MembershipContent.kt#o00eoc");
            LocalizedUiKt.m8673UiTextIbK3jfQ(membershipState.planText(memberPlan, "Name"), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getTitleMedium(), false, composer, 0, 12582912, 65534);
            Composer composer2 = composer;
            String planText = membershipState.planText(memberPlan, "Detail");
            if (StringsKt.isBlank(planText)) {
                composer2.startReplaceGroup(1657053722);
            } else {
                composer2.startReplaceGroup(1662886279);
                ComposerKt.sourceInformation(composer2, "90@5908L10,90@5876L83");
                LocalizedUiKt.m8673UiTextIbK3jfQ(planText, null, CloudColors.INSTANCE.m8559getMuted0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodySmall(), false, composer, KyberEngine.KyberPolyBytes, 12582912, 65530);
                composer2 = composer;
            }
            composer2.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            Modifier weight$default2 = RowScope.weight$default(flowRowScope, Modifier.INSTANCE, 1.0f, false, 2, null);
            Alignment.Companion companion = Alignment.INSTANCE;
            Alignment.Horizontal start = z ? companion.getStart() : companion.getEnd();
            ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), start, composer2, 0);
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer2, weight$default2);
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
            Composer m4636constructorimpl2 = Updater.m4636constructorimpl(composer2);
            Updater.m4644setimpl(m4636constructorimpl2, columnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(m4636constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(m4636constructorimpl2, Integer.valueOf(hashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(m4636constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(m4636constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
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

    /* renamed from: MembershipContent$lambda$82$lambda$81$lambda$34$lambda$31$lambda$30 */
    static final Unit m188x3513716f(MutableState mutableState) {
        mutableState.setValue("help");
        return Unit.INSTANCE;
    }

    /* renamed from: MembershipContent$lambda$82$lambda$81$lambda$34$lambda$33$lambda$32 */
    static final Unit m189x5edcd6f3(MembershipState membershipState, SemanticsPropertyReceiver semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        SemanticsPropertiesKt.setContentDescription(semantics, membershipState.text("HelpTitle"));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:167:0x0764  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0714  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static final kotlin.Unit MembershipContent$lambda$82$lambda$81$lambda$80(com.example.xie.workbench.auth.MemberPlan r46, final com.example.xie.workbench.auth.MembershipState r47, final com.example.xie.workbench.auth.MemberOrder r48, final boolean r49, final android.content.Context r50, com.example.xie.workbench.auth.MemberOffers r51, final com.example.xie.workbench.auth.MemberTerms r52, final androidx.compose.runtime.MutableState r53, final androidx.compose.foundation.layout.ColumnScope r54, androidx.compose.runtime.Composer r55, int r56) {
        /*
            Method dump skipped, instructions count: 3068
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.MembershipContentKt.MembershipContent$lambda$82$lambda$81$lambda$80(com.example.xie.workbench.auth.MemberPlan, com.example.xie.workbench.auth.MembershipState, com.example.xie.workbench.auth.MemberOrder, boolean, android.content.Context, com.example.xie.workbench.auth.MemberOffers, com.example.xie.workbench.auth.MemberTerms, androidx.compose.runtime.MutableState, androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, int):kotlin.Unit");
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
            boolean areEqual = Intrinsics.areEqual(membershipState.getProvider(), "Alipay");
            boolean z2 = (membershipState.getAutomatic() || membershipState.getBusy() || z) ? false : true;
            Modifier testTag = TestTagKt.testTag(Modifier.INSTANCE, "membership_alipay");
            ComposerKt.sourceInformationMarkerStart(composer, -1366303447, "CC(remember):MembershipContent.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(membershipState);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.example.xie.workbench.MembershipContentKt$$ExternalSyntheticLambda33
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MembershipContentKt.m190xce03c56c(MembershipState.this);
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ChipKt.FilterChip(areEqual, (Function0) rememberedValue, ComposableLambdaKt.rememberComposableLambda(485255067, true, new Function2() { // from class: com.example.xie.workbench.MembershipContentKt$$ExternalSyntheticLambda41
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MembershipContentKt.m191xd4c74b70(MembershipState.this, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), testTag, z2, null, null, null, null, null, null, null, composer, 3456, 0, 4064);
            boolean areEqual2 = Intrinsics.areEqual(membershipState.getProvider(), "WeChat");
            boolean z3 = (membershipState.getAutomatic() || membershipState.getBusy() || z) ? false : true;
            Modifier testTag2 = TestTagKt.testTag(Modifier.INSTANCE, "membership_wechat");
            ComposerKt.sourceInformationMarkerStart(composer, -1366295863, "CC(remember):MembershipContent.kt#9igjgp");
            boolean changedInstance2 = composer.changedInstance(membershipState);
            Object rememberedValue2 = composer.rememberedValue();
            if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.example.xie.workbench.MembershipContentKt$$ExternalSyntheticLambda42
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MembershipContentKt.m192xc374879c(MembershipState.this);
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ChipKt.FilterChip(areEqual2, (Function0) rememberedValue2, ComposableLambdaKt.rememberComposableLambda(651759172, true, new Function2() { // from class: com.example.xie.workbench.MembershipContentKt$$ExternalSyntheticLambda43
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MembershipContentKt.m193xd4c74b88(MembershipState.this, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), testTag2, z3, null, null, null, null, null, null, null, composer, 3456, 0, 4064);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* renamed from: MembershipContent$lambda$82$lambda$81$lambda$80$lambda$43$lambda$38$lambda$37 */
    static final Unit m190xce03c56c(MembershipState membershipState) {
        membershipState.provider("Alipay");
        return Unit.INSTANCE;
    }

    /* renamed from: MembershipContent$lambda$82$lambda$81$lambda$80$lambda$43$lambda$39 */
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

    /* renamed from: MembershipContent$lambda$82$lambda$81$lambda$80$lambda$43$lambda$41$lambda$40 */
    static final Unit m192xc374879c(MembershipState membershipState) {
        membershipState.provider("WeChat");
        return Unit.INSTANCE;
    }

    /* renamed from: MembershipContent$lambda$82$lambda$81$lambda$80$lambda$43$lambda$42 */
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

    /* renamed from: MembershipContent$lambda$82$lambda$81$lambda$80$lambda$47$lambda$46 */
    static final Unit m194x285a1690(ColumnScope columnScope, Context context, MemberOrder memberOrder, MembershipState membershipState) {
        Object m8696constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(memberOrder.getQr())));
            m8696constructorimpl = Result.m8696constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            m8696constructorimpl = Result.m8696constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m8699exceptionOrNullimpl(m8696constructorimpl) != null) {
            membershipState.messageForUi("无法打开浏览器，请稍后重试");
        }
        return Unit.INSTANCE;
    }

    /* renamed from: MembershipContent$lambda$82$lambda$81$lambda$80$lambda$54$lambda$50 */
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
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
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

    /* renamed from: MembershipContent$lambda$82$lambda$81$lambda$80$lambda$54$lambda$52$lambda$51 */
    static final Unit m196xf3298ffc(MemberPaymentStatus memberPaymentStatus, MembershipState membershipState, Context context) {
        MembershipContent$openAccount(membershipState, context, "Register", memberPaymentStatus.getRegistrationUrl());
        return Unit.INSTANCE;
    }

    /* renamed from: MembershipContent$lambda$82$lambda$81$lambda$80$lambda$54$lambda$53 */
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
            Modifier testTag = TestTagKt.testTag(Modifier.INSTANCE, "membership_agreement_link");
            ComposerKt.sourceInformationMarkerStart(composer, -1039261919, "CC(remember):MembershipContent.kt#9igjgp");
            boolean changed = composer.changed(mutableState);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.example.xie.workbench.MembershipContentKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MembershipContentKt.m198xcd4215a3(MutableState.this);
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonKt.TextButton((Function0) rememberedValue, testTag, z, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(690741132, true, new Function3() { // from class: com.example.xie.workbench.MembershipContentKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return MembershipContentKt.m199x790f492b(MembershipState.this, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer, 54), composer, 805306416, 504);
            boolean z2 = membershipState.getAutomatic() || memberTerms != null;
            Modifier testTag2 = TestTagKt.testTag(Modifier.INSTANCE, "membership_payment_link");
            ComposerKt.sourceInformationMarkerStart(composer, -1039255554, "CC(remember):MembershipContent.kt#9igjgp");
            boolean changed2 = composer.changed(mutableState);
            Object rememberedValue2 = composer.rememberedValue();
            if (changed2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.example.xie.workbench.MembershipContentKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MembershipContentKt.m200x8bf02de9(MutableState.this);
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonKt.TextButton((Function0) rememberedValue2, testTag2, z2, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(1900683253, true, new Function3() { // from class: com.example.xie.workbench.MembershipContentKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return MembershipContentKt.m201x790f4943(MembershipState.this, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer, 54), composer, 805306416, 504);
            if (membershipState.getUsername() == null) {
                composer.startReplaceGroup(-1039248851);
                ComposerKt.sourceInformation(composer, "164@12457L31,164@12528L50,164@12446L132");
                ComposerKt.sourceInformationMarkerStart(composer, -1039248600, "CC(remember):MembershipContent.kt#9igjgp");
                boolean changedInstance = composer.changedInstance(membershipState) | composer.changedInstance(context);
                Object rememberedValue3 = composer.rememberedValue();
                if (changedInstance || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue3 = new Function0() { // from class: com.example.xie.workbench.MembershipContentKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MembershipContentKt.m202x8160f019(MembershipState.this, context);
                        }
                    };
                    composer.updateRememberedValue(rememberedValue3);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                ButtonKt.TextButton((Function0) rememberedValue3, TestTagKt.testTag(Modifier.INSTANCE, "membership_recover"), false, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-454500527, true, new Function3() { // from class: com.example.xie.workbench.MembershipContentKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return MembershipContentKt.m203x790f4946(MembershipState.this, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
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

    /* renamed from: MembershipContent$lambda$82$lambda$81$lambda$80$lambda$64$lambda$56$lambda$55 */
    static final Unit m198xcd4215a3(MutableState mutableState) {
        mutableState.setValue("membership");
        return Unit.INSTANCE;
    }

    /* renamed from: MembershipContent$lambda$82$lambda$81$lambda$80$lambda$64$lambda$57 */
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

    /* renamed from: MembershipContent$lambda$82$lambda$81$lambda$80$lambda$64$lambda$59$lambda$58 */
    static final Unit m200x8bf02de9(MutableState mutableState) {
        mutableState.setValue("payment");
        return Unit.INSTANCE;
    }

    /* renamed from: MembershipContent$lambda$82$lambda$81$lambda$80$lambda$64$lambda$60 */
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

    /* renamed from: MembershipContent$lambda$82$lambda$81$lambda$80$lambda$64$lambda$62$lambda$61 */
    static final Unit m202x8160f019(MembershipState membershipState, Context context) {
        MembershipContent$openAccount$default(membershipState, context, "RecoverVipCode", null, 8, null);
        return Unit.INSTANCE;
    }

    /* renamed from: MembershipContent$lambda$82$lambda$81$lambda$80$lambda$64$lambda$63 */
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

    /* renamed from: MembershipContent$lambda$82$lambda$81$lambda$80$lambda$68$lambda$67 */
    static final Unit m205xcca2144e(MembershipState membershipState) {
        membershipState.initialize(membershipState.getUsername());
        return Unit.INSTANCE;
    }

    /* renamed from: MembershipContent$lambda$82$lambda$81$lambda$80$lambda$70$lambda$69 */
    static final Unit m206x2d2e23a7(MembershipState membershipState) {
        membershipState.quote();
        return Unit.INSTANCE;
    }

    /* renamed from: MembershipContent$lambda$82$lambda$81$lambda$80$lambda$72$lambda$71 */
    static final Unit m207x56f78940(MembershipState membershipState) {
        membershipState.pay();
        return Unit.INSTANCE;
    }

    /* renamed from: MembershipContent$lambda$82$lambda$81$lambda$80$lambda$74$lambda$73 */
    static final Unit m208x80c0eec4(MembershipState membershipState) {
        membershipState.pay();
        return Unit.INSTANCE;
    }

    /* renamed from: MembershipContent$lambda$82$lambda$81$lambda$80$lambda$79$lambda$78 */
    static final Unit m209x69386c8e(ColumnScope columnScope, Context context, MemberOrder memberOrder, MembershipState membershipState) {
        Object m8696constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            WeChatPayLauncher.INSTANCE.launch(context, memberOrder);
            m8696constructorimpl = Result.m8696constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            m8696constructorimpl = Result.m8696constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m8703isSuccessimpl(m8696constructorimpl)) {
            membershipState.messageForUi("付款后请返回此页确认结果。");
        }
        Throwable m8699exceptionOrNullimpl = Result.m8699exceptionOrNullimpl(m8696constructorimpl);
        if (m8699exceptionOrNullimpl != null) {
            String message = m8699exceptionOrNullimpl.getMessage();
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
            Modifier testTag = TestTagKt.testTag(ScrollKt.verticalScroll$default(SizeKt.m1481heightInVpY3zN4$default(Modifier.INSTANCE, 0.0f, C0747Dp.m8149constructorimpl(440.0f), 1, null), ScrollKt.rememberScrollState(0, composer2, 0, 1), false, null, false, 14, null), Intrinsics.areEqual(str, PDAnnotationText.NAME_HELP) ? "membership_help_body" : "membership_agreement");
            ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer2, 0);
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
            boolean changed = composer.changed(mutableState);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.example.xie.workbench.MembershipContentKt$$ExternalSyntheticLambda24
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MembershipContentKt.MembershipContent$lambda$88$lambda$86$lambda$85(MutableState.this);
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonKt.TextButton((Function0) rememberedValue, null, false, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(599662601, true, new Function3() { // from class: com.example.xie.workbench.MembershipContentKt$$ExternalSyntheticLambda25
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return MembershipContentKt.MembershipContent$lambda$88$lambda$87(MembershipState.this, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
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

    /* JADX WARN: Removed duplicated region for block: B:32:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00c6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final void PaymentQr(final java.lang.String r41, java.lang.String r42, androidx.compose.runtime.Composer r43, final int r44) {
        /*
            Method dump skipped, instructions count: 744
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.MembershipContentKt.PaymentQr(java.lang.String, java.lang.String, androidx.compose.runtime.Composer, int):void");
    }

    static final Unit MembershipContent$lambda$82$lambda$81(final MemberOffers memberOffers, final MembershipState membershipState, final boolean z, final MemberPlan memberPlan, final MutableState mutableState, final MemberOrder memberOrder, final Context context, final MemberTerms memberTerms, ColumnScope ScrollPage, Composer composer, int i) {
        int i2;
        String str;
        int i3;
        boolean z2;
        float f;
        int i4;
        Composer composer2 = composer;
        Intrinsics.checkNotNullParameter(ScrollPage, "$this$ScrollPage");
        ComposerKt.sourceInformation(composer2, "C61@3091L1015,61@3067L1039,105@6946L553,112@7518L6800,112@7508L6810:MembershipContent.kt#o00eoc");
        if (composer2.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1307422319, i, -1, "com.example.xie.workbench.MembershipContent.<anonymous>.<anonymous>.<anonymous> (MembershipContent.kt:61)");
            }
            ComponentsKt.m8569CloudCard3Q90X8A(null, 0L, C0747Dp.m8149constructorimpl(8.0f), 0.0f, ComposableLambdaKt.rememberComposableLambda(-138166473, true, new Function3() { // from class: com.example.xie.workbench.MembershipContentKt$$ExternalSyntheticLambda36
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return MembershipContentKt.MembershipContent$lambda$82$lambda$81$lambda$19(MembershipState.this, z, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer2, 54), composer2, 24960, 11);
            if (memberOffers != null) {
                composer2.startReplaceGroup(1641255452);
                ComposerKt.sourceInformation(composer2, "73@4316L2611");
                if (StringsKt.isBlank(membershipState.text("PlanTitle"))) {
                    f = 8.0f;
                    i4 = -553112988;
                    str = "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh";
                    i3 = -1159599143;
                    composer2.startReplaceGroup(1637068561);
                } else {
                    composer2.startReplaceGroup(1641227614);
                    ComposerKt.sourceInformation(composer2, "72@4238L10,72@4188L115");
                    f = 8.0f;
                    i4 = -553112988;
                    i3 = -1159599143;
                    str = "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh";
                    LocalizedUiKt.m8673UiTextIbK3jfQ(membershipState.text("PlanTitle"), null, 0L, 0L, null, FontWeight.INSTANCE.getBold(), null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getTitleSmall(), false, composer, ProfileVerifier.CompilationStatus.f218xf2722a21, 12582912, 65502);
                    composer2 = composer;
                }
                composer2.endReplaceGroup();
                Modifier selectableGroup = SelectableGroupKt.selectableGroup(Modifier.INSTANCE);
                Arrangement.HorizontalOrVertical m1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C0747Dp.m8149constructorimpl(f));
                ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(m1317spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer2, 6);
                ComposerKt.sourceInformationMarkerStart(composer2, i3, str);
                int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer2, selectableGroup);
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
                Composer m4636constructorimpl = Updater.m4636constructorimpl(composer2);
                Updater.m4644setimpl(m4636constructorimpl, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4644setimpl(m4636constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4640initimpl(m4636constructorimpl, Integer.valueOf(hashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4642reconcileimpl(m4636constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4644setimpl(m4636constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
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
                    final boolean areEqual = Intrinsics.areEqual(membershipState.getSelected(), memberPlan2.getCode());
                    CloudColors cloudColors = CloudColors.INSTANCE;
                    SurfaceKt.m3198SurfaceT9BRK9s(null, MaterialTheme.INSTANCE.getShapes(composer2, MaterialTheme.$stable).getMedium(), areEqual ? cloudColors.m8551getBlueSoft0d7_KjU() : cloudColors.m8567getSurface0d7_KjU(), 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-606337975, true, new Function2() { // from class: com.example.xie.workbench.MembershipContentKt$$ExternalSyntheticLambda37
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return MembershipContentKt.m185x569c17e2(MemberPlan.this, areEqual, membershipState, z, (Composer) obj, ((Integer) obj2).intValue());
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
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Alignment.Vertical top = Alignment.INSTANCE.getTop();
            ComposerKt.sourceInformationMarkerStart(composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), top, composer2, 48);
            ComposerKt.sourceInformationMarkerStart(composer2, i3, str);
            int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer2, fillMaxWidth$default);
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
            Composer m4636constructorimpl2 = Updater.m4636constructorimpl(composer2);
            Updater.m4644setimpl(m4636constructorimpl2, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(m4636constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(m4636constructorimpl2, Integer.valueOf(hashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(m4636constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(m4636constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer2, 1211804122, "C107@7194L10,107@7105L140:MembershipContent.kt#o00eoc");
            String planText = memberPlan != null ? membershipState.planText(memberPlan, "Disclosure") : null;
            if (planText == null) {
                planText = "";
            }
            LocalizedUiKt.m8673UiTextIbK3jfQ(planText, TestTagKt.testTag(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), "membership_disclosure"), CloudColors.INSTANCE.m8559getMuted0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodySmall(), false, composer, KyberEngine.KyberPolyBytes, 12582912, 65528);
            Composer composer3 = composer;
            if (StringsKt.isBlank(membershipState.text("HelpText"))) {
                z2 = true;
                composer3.startReplaceGroup(1204823789);
            } else {
                composer3.startReplaceGroup(1701667059);
                ComposerKt.sourceInformation(composer3, "108@7310L18,108@7374L45,108@7299L190");
                ComposerKt.sourceInformationMarkerStart(composer3, 1701667239, "CC(remember):MembershipContent.kt#9igjgp");
                boolean changed = composer3.changed(mutableState);
                Object rememberedValue = composer3.rememberedValue();
                if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function0() { // from class: com.example.xie.workbench.MembershipContentKt$$ExternalSyntheticLambda38
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MembershipContentKt.m188x3513716f(MutableState.this);
                        }
                    };
                    composer3.updateRememberedValue(rememberedValue);
                }
                Function0 function0 = (Function0) rememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composer3);
                Modifier testTag = TestTagKt.testTag(Modifier.INSTANCE, "membership_help");
                ComposerKt.sourceInformationMarkerStart(composer3, 1701669314, "CC(remember):MembershipContent.kt#9igjgp");
                boolean changedInstance = composer3.changedInstance(membershipState);
                Object rememberedValue2 = composer3.rememberedValue();
                if (changedInstance || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue2 = new Function1() { // from class: com.example.xie.workbench.MembershipContentKt$$ExternalSyntheticLambda39
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return MembershipContentKt.m189x5edcd6f3(MembershipState.this, (SemanticsPropertyReceiver) obj);
                        }
                    };
                    composer3.updateRememberedValue(rememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composer3);
                z2 = true;
                IconButtonKt.IconButton(function0, SemanticsModifierKt.semantics$default(testTag, false, (Function1) rememberedValue2, 1, null), false, null, null, null, ComposableSingletons$MembershipContentKt.INSTANCE.m8597getLambda$2056516242$app(), composer3, 1572864, 60);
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
                    return MembershipContentKt.MembershipContent$lambda$82$lambda$81$lambda$80(MemberPlan.this, membershipState, memberOrder, z, context, memberOffers, memberTerms, mutableState, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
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
