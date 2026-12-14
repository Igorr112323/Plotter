package com.example.xie.workbench;

import android.content.Context;
import android.os.Build;
import androidx.activity.compose.ActivityResultRegistryKt;
import androidx.activity.compose.ManagedActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxWithConstraintsKt;
import androidx.compose.foundation.layout.BoxWithConstraintsScope;
import androidx.compose.foundation.layout.FlowRowScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.selection.ToggleableKt;
import androidx.compose.foundation.text.KeyboardActionScope;
import androidx.compose.material3.CheckboxKt;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.OutlinedTextFieldDefaults;
import androidx.compose.material3.TextFieldColors;
import androidx.compose.p000ui.Alignment;
import androidx.compose.p000ui.ComposedModifierKt;
import androidx.compose.p000ui.Modifier;
import androidx.compose.p000ui.autofill.ContentType;
import androidx.compose.p000ui.focus.FocusRequester;
import androidx.compose.p000ui.layout.MeasurePolicy;
import androidx.compose.p000ui.node.ComposeUiNode;
import androidx.compose.p000ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p000ui.platform.CompositionLocalsKt;
import androidx.compose.p000ui.platform.SoftwareKeyboardController;
import androidx.compose.p000ui.platform.TestTagKt;
import androidx.compose.p000ui.semantics.LiveRegionMode;
import androidx.compose.p000ui.semantics.Role;
import androidx.compose.p000ui.semantics.SemanticsModifierKt;
import androidx.compose.p000ui.semantics.SemanticsPropertiesKt;
import androidx.compose.p000ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.p000ui.text.TextStyle;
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
import com.example.xie.workbench.auth.AuthenticationState;
import com.example.xie.workbench.localization.LocalizedUiKt;
import com.example.xie.workbench.localization.UiRuntime;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.jcajce.util.AnnotatedPrivateKey;
import org.bouncycastle.pqc.crypto.crystals.kyber.KyberEngine;
import org.opencv.videoio.Videoio;

/* JADX INFO: compiled from: LoginScreen.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u00004\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u001d\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0007¢\u0006\u0002\u0010\u0006\u001a\r\u0010\u0007\u001a\u00020\bH\u0003¢\u0006\u0002\u0010\t\u001aA\u0010\n\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000e2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00010\u0012H\u0003¢\u0006\u0002\u0010\u0013\u001a\u001d\u0010\u0014\u001a\u00020\u00012\u0006\u0010\u0015\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\fH\u0003¢\u0006\u0002\u0010\u0016¨\u0006\u0017²\u0006\n\u0010\u0018\u001a\u00020\u000eX\u008a\u008e\u0002²\u0006\f\u0010\u0019\u001a\u0004\u0018\u00010\fX\u008a\u008e\u0002"}, m444d2 = {"LoginScreen", "", "state", "Lcom/example/xie/workbench/WorkbenchState;", "login", "Lcom/example/xie/workbench/LoginState;", "(Lcom/example/xie/workbench/WorkbenchState;Lcom/example/xie/workbench/LoginState;Landroidx/compose/runtime/Composer;I)V", "loginFieldColors", "Landroidx/compose/material3/TextFieldColors;", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/TextFieldColors;", "LoginCheck", AnnotatedPrivateKey.LABEL, "", "checked", "", "tag", "enabled", "onChange", "Lkotlin/Function1;", "(Ljava/lang/String;ZLjava/lang/String;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "LoginFeedback", "message", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "app", "passwordVisible", "networkMessage"}, m445k = 2, m446mv = {2, 2, 0}, m448xi = 48)
public final class LoginScreenKt {
    static final Unit LoginCheck$lambda$66(String str, boolean z, String str2, boolean z2, Function1 function1, int i, Composer composer, int i2) {
        LoginCheck(str, z, str2, z2, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit LoginFeedback$lambda$69(String str, String str2, int i, Composer composer, int i2) {
        LoginFeedback(str, str2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit LoginScreen$lambda$64(WorkbenchState workbenchState, LoginState loginState, int i, Composer composer, int i2) {
        LoginScreen(workbenchState, loginState, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void LoginScreen(final WorkbenchState state, final LoginState login, Composer composer, final int i) {
        int i2;
        final LoginState loginState;
        final WorkbenchState workbenchState;
        Composer composer2;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(login, "login");
        Composer composerStartRestartGroup = composer.startRestartGroup(-750643596);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(LoginScreen)N(state,login)41@1841L25,41@1824L42,42@1891L29,43@1945L29,44@2026L7,46@2097L7,47@2131L40,48@2276L105,48@2198L183,74@3488L5901,74@3445L5944:LoginScreen.kt#o00eoc");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(state) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(login) ? 32 : 16;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            loginState = login;
            workbenchState = state;
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-750643596, i2, -1, "com.example.xie.workbench.LoginScreen (LoginScreen.kt:40)");
            }
            Object[] objArr = new Object[0];
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 186014893, "CC(remember):LoginScreen.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.example.xie.workbench.LoginScreenKt$$ExternalSyntheticLambda12
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final MutableState mutableState = (MutableState) RememberSaveableKt.rememberSaveable(objArr, (Function0) objRememberedValue, composerStartRestartGroup, 48);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 186016497, "CC(remember):LoginScreen.kt#9igjgp");
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new FocusRequester();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            final FocusRequester focusRequester = (FocusRequester) objRememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 186018225, "CC(remember):LoginScreen.kt#9igjgp");
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new FocusRequester();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            final FocusRequester focusRequester2 = (FocusRequester) objRememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ProvidableCompositionLocal<SoftwareKeyboardController> localSoftwareKeyboardController = CompositionLocalsKt.getLocalSoftwareKeyboardController();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localSoftwareKeyboardController);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final SoftwareKeyboardController softwareKeyboardController = (SoftwareKeyboardController) objConsume;
            final AuthenticationState authentication = state.getAuthentication();
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = composerStartRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final Context context = (Context) objConsume2;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 186024188, "CC(remember):LoginScreen.kt#9igjgp");
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            final MutableState mutableState2 = (MutableState) objRememberedValue4;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ActivityResultContracts.RequestPermission requestPermission = new ActivityResultContracts.RequestPermission();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 186028893, "CC(remember):LoginScreen.kt#9igjgp");
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = new Function1() { // from class: com.example.xie.workbench.LoginScreenKt$$ExternalSyntheticLambda13
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return LoginScreenKt.LoginScreen$lambda$10$lambda$9(mutableState2, ((Boolean) obj).booleanValue());
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final ManagedActivityResultLauncher managedActivityResultLauncherRememberLauncherForActivityResult = ActivityResultRegistryKt.rememberLauncherForActivityResult(requestPermission, (Function1) objRememberedValue5, composerStartRestartGroup, 48);
            final boolean z = login.getReady() && !login.getSaving() && (authentication == null || (authentication.getReady() && !authentication.getBusy()));
            Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            Function3 function3 = new Function3() { // from class: com.example.xie.workbench.LoginScreenKt$$ExternalSyntheticLambda14
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return LoginScreenKt.LoginScreen$lambda$63(login, authentication, z, softwareKeyboardController, context, managedActivityResultLauncherRememberLauncherForActivityResult, state, focusRequester, focusRequester2, mutableState2, mutableState, (BoxWithConstraintsScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            };
            loginState = login;
            workbenchState = state;
            composer2 = composerStartRestartGroup;
            BoxWithConstraintsKt.BoxWithConstraints(modifierFillMaxSize$default, null, false, ComposableLambdaKt.rememberComposableLambda(-282723746, true, function3, composerStartRestartGroup, 54), composer2, 3078, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.LoginScreenKt$$ExternalSyntheticLambda15
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return LoginScreenKt.LoginScreen$lambda$64(workbenchState, loginState, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean LoginScreen$lambda$2(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void LoginScreen$lambda$3(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final String LoginScreen$lambda$7(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    static final Unit LoginScreen$lambda$10$lambda$9(MutableState mutableState, boolean z) {
        mutableState.setValue(z ? "已允许局域网访问，请再次点击登录" : "未允许局域网访问，未发送登录信息。请在系统设置中允许后重试。");
        return Unit.INSTANCE;
    }

    static /* synthetic */ void LoginScreen$submit$default(boolean z, LoginState loginState, FocusRequester focusRequester, FocusRequester focusRequester2, SoftwareKeyboardController softwareKeyboardController, AuthenticationState authenticationState, Context context, ManagedActivityResultLauncher managedActivityResultLauncher, MutableState mutableState, WorkbenchState workbenchState, boolean z2, int i, Object obj) {
        LoginScreen$submit(z, loginState, focusRequester, focusRequester2, softwareKeyboardController, authenticationState, context, managedActivityResultLauncher, mutableState, workbenchState, (i & 1024) != 0 ? false : z2);
    }

    private static final void LoginScreen$submit(boolean z, final LoginState loginState, FocusRequester focusRequester, FocusRequester focusRequester2, SoftwareKeyboardController softwareKeyboardController, AuthenticationState authenticationState, Context context, ManagedActivityResultLauncher<String, Boolean> managedActivityResultLauncher, MutableState<String> mutableState, final WorkbenchState workbenchState, boolean z2) {
        if (z) {
            loginState.submit();
            if (loginState.getUsernameError() != null) {
                FocusRequester.m5026requestFocus3ESFkO8$default(focusRequester, 0, 1, null);
                return;
            }
            if (loginState.getPasswordError() != null) {
                FocusRequester.m5026requestFocus3ESFkO8$default(focusRequester2, 0, 1, null);
                return;
            }
            if (softwareKeyboardController != null) {
                softwareKeyboardController.hide();
            }
            if ((authenticationState != null ? authenticationState.getProfile() : null) != null && Build.VERSION.SDK_INT >= 37 && context.checkSelfPermission("android.permission.ACCESS_LOCAL_NETWORK") != 0) {
                managedActivityResultLauncher.launch("android.permission.ACCESS_LOCAL_NETWORK");
                return;
            }
            mutableState.setValue(null);
            if (authenticationState != null) {
                authenticationState.login(loginState.getForm().getUsername(), loginState.getForm().getPassword(), z2, new Function0() { // from class: com.example.xie.workbench.LoginScreenKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LoginScreenKt.LoginScreen$submit$lambda$11(loginState, workbenchState);
                    }
                });
            }
        }
    }

    static final Unit LoginScreen$submit$lambda$11(LoginState loginState, WorkbenchState workbenchState) {
        loginState.leaveLogin();
        workbenchState.leaveTrial();
        workbenchState.finishAccountLogin$app();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void LoginScreen$trial(SoftwareKeyboardController softwareKeyboardController, LoginState loginState, AuthenticationState authenticationState, WorkbenchState workbenchState) {
        if (softwareKeyboardController != null) {
            softwareKeyboardController.hide();
        }
        loginState.leaveLogin();
        if (authenticationState != null) {
            authenticationState.logout();
        }
        workbenchState.enterTrial();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v47, types: [kotlin.jvm.functions.Function2] */
    /* JADX WARN: Type inference failed for: r13v59 */
    /* JADX WARN: Type inference failed for: r13v60, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v61, types: [boolean] */
    /* JADX WARN: Type inference failed for: r13v70 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v45 */
    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r5v9 androidx.compose.ui.platform.SoftwareKeyboardController
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.dex.visitors.ModVisitor.anonymousCallArgMod(ModVisitor.java:535)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.ModVisitor.processAnonymousConstructor(ModVisitor.java:528)
        	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:111)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
        */
    static final kotlin.Unit LoginScreen$lambda$63(com.example.xie.workbench.LoginState r51, com.example.xie.workbench.auth.AuthenticationState r52, final boolean r53, androidx.compose.p000ui.platform.SoftwareKeyboardController r54, android.content.Context r55, androidx.activity.compose.ManagedActivityResultLauncher r56, final com.example.xie.workbench.WorkbenchState r57, final androidx.compose.p000ui.focus.FocusRequester r58, final androidx.compose.p000ui.focus.FocusRequester r59, androidx.compose.runtime.MutableState r60, final androidx.compose.runtime.MutableState r61, androidx.compose.foundation.layout.BoxWithConstraintsScope r62, androidx.compose.runtime.Composer r63, int r64) {
        /*
            Method dump skipped, instruction units count: 3530
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.LoginScreenKt.LoginScreen$lambda$63(com.example.xie.workbench.LoginState, com.example.xie.workbench.auth.AuthenticationState, boolean, androidx.compose.ui.platform.SoftwareKeyboardController, android.content.Context, androidx.activity.compose.ManagedActivityResultLauncher, com.example.xie.workbench.WorkbenchState, androidx.compose.ui.focus.FocusRequester, androidx.compose.ui.focus.FocusRequester, androidx.compose.runtime.MutableState, androidx.compose.runtime.MutableState, androidx.compose.foundation.layout.BoxWithConstraintsScope, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    /* JADX INFO: renamed from: LoginScreen$lambda$63$lambda$62$lambda$61$lambda$20$lambda$19$lambda$18 */
    static final Unit m165xb879ec2c(LoginState loginState, AuthenticationState authenticationState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        loginState.updateUsername(it);
        if (authenticationState != null) {
            authenticationState.dismissLoginConflict();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: LoginScreen$lambda$63$lambda$62$lambda$61$lambda$20$lambda$13$lambda$12 */
    static final Unit m162x3b1dbba0(SemanticsPropertyReceiver semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        SemanticsPropertiesKt.setContentType(semantics, ContentType.INSTANCE.getUsername());
        SemanticsPropertiesKt.setContentDescription(semantics, UiRuntime.INSTANCE.text("用户名"));
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: LoginScreen$lambda$63$lambda$62$lambda$61$lambda$20$lambda$15$lambda$14 */
    static final Unit m163x64e72124(FocusRequester focusRequester, KeyboardActionScope KeyboardActions) {
        Intrinsics.checkNotNullParameter(KeyboardActions, "$this$KeyboardActions");
        FocusRequester.m5026requestFocus3ESFkO8$default(focusRequester, 0, 1, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: LoginScreen$lambda$63$lambda$62$lambda$61$lambda$20$lambda$17$lambda$16 */
    static final Unit m164x8eb086a8(String str, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C88@5128L11:LoginScreen.kt#o00eoc");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1981813346, i, -1, "com.example.xie.workbench.LoginScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (LoginScreen.kt:88)");
            }
            LocalizedUiKt.m8673UiTextIbK3jfQ(str, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: LoginScreen$lambda$63$lambda$62$lambda$61$lambda$33$lambda$28$lambda$27 */
    static final Unit m169xd7977a0a(LoginState loginState, AuthenticationState authenticationState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        loginState.updatePassword(it);
        if (authenticationState != null) {
            authenticationState.dismissLoginConflict();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: LoginScreen$lambda$63$lambda$62$lambda$61$lambda$33$lambda$22$lambda$21 */
    static final Unit m166x5a3b497e(SemanticsPropertyReceiver semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        SemanticsPropertiesKt.setContentType(semantics, ContentType.INSTANCE.getPassword());
        SemanticsPropertiesKt.setContentDescription(semantics, UiRuntime.INSTANCE.text("密码"));
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: LoginScreen$lambda$63$lambda$62$lambda$61$lambda$33$lambda$24$lambda$23 */
    static final Unit m167x8404af02(boolean z, LoginState loginState, FocusRequester focusRequester, FocusRequester focusRequester2, SoftwareKeyboardController softwareKeyboardController, AuthenticationState authenticationState, Context context, ManagedActivityResultLauncher managedActivityResultLauncher, MutableState mutableState, WorkbenchState workbenchState, KeyboardActionScope KeyboardActions) {
        Intrinsics.checkNotNullParameter(KeyboardActions, "$this$KeyboardActions");
        if (z) {
            LoginScreen$submit$default(z, loginState, focusRequester, focusRequester2, softwareKeyboardController, authenticationState, context, managedActivityResultLauncher, mutableState, workbenchState, false, 1024, null);
        }
        return Unit.INSTANCE;
    }

    static final Unit LoginScreen$lambda$63$lambda$62$lambda$61$lambda$33$lambda$32(final MutableState mutableState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C99@6304L38,99@6344L184,99@6293L235:LoginScreen.kt#o00eoc");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-361791858, i, -1, "com.example.xie.workbench.LoginScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (LoginScreen.kt:99)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, 210375892, "CC(remember):LoginScreen.kt#9igjgp");
            boolean zChanged = composer.changed(mutableState);
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.example.xie.workbench.LoginScreenKt$$ExternalSyntheticLambda19
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LoginScreenKt.m170xfbcb69db(mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            IconButtonKt.IconButton((Function0) objRememberedValue, null, false, null, null, null, ComposableLambdaKt.rememberComposableLambda(1533228972, true, new Function2() { // from class: com.example.xie.workbench.LoginScreenKt$$ExternalSyntheticLambda20
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return LoginScreenKt.m171x61eceefc(mutableState, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), composer, 1572864, 62);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: LoginScreen$lambda$63$lambda$62$lambda$61$lambda$33$lambda$32$lambda$30$lambda$29 */
    static final Unit m170xfbcb69db(MutableState mutableState) {
        LoginScreen$lambda$3(mutableState, !LoginScreen$lambda$2(mutableState));
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: LoginScreen$lambda$63$lambda$62$lambda$61$lambda$33$lambda$32$lambda$31 */
    static final Unit m171x61eceefc(MutableState mutableState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C100@6374L128:LoginScreen.kt#o00eoc");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1533228972, i, -1, "com.example.xie.workbench.LoginScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (LoginScreen.kt:100)");
            }
            ComponentsKt.m8572Symbolcf5BqRc(LoginScreen$lambda$2(mutableState) ? Glyph.EYE_OFF : Glyph.EYE, null, CloudColors.INSTANCE.m8559getMuted0d7_KjU(), LoginScreen$lambda$2(mutableState) ? "隐藏密码" : "显示密码", composer, KyberEngine.KyberPolyBytes, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: LoginScreen$lambda$63$lambda$62$lambda$61$lambda$33$lambda$26$lambda$25 */
    static final Unit m168xadce1486(String str, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C102@6650L11:LoginScreen.kt#o00eoc");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1871366504, i, -1, "com.example.xie.workbench.LoginScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (LoginScreen.kt:102)");
            }
            LocalizedUiKt.m8673UiTextIbK3jfQ(str, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit LoginScreen$lambda$63$lambda$62$lambda$61$lambda$40(final LoginState loginState, FlowRowScope FlowRow, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(FlowRow, "$this$FlowRow");
        ComposerKt.sourceInformation(composer, "C106@7005L30,106@6922L113,107@7138L30,107@7056L112,108@7257L23,108@7189L91:LoginScreen.kt#o00eoc");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2026901997, i, -1, "com.example.xie.workbench.LoginScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (LoginScreen.kt:106)");
            }
            boolean rememberUsername = loginState.getForm().getRememberUsername();
            boolean ready = loginState.getReady();
            ComposerKt.sourceInformationMarkerStart(composer, -2062329877, "CC(remember):LoginScreen.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(loginState);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.example.xie.workbench.LoginScreenKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return LoginScreenKt.m172x8155e15e(loginState, ((Boolean) obj).booleanValue());
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            LoginCheck("记住用户名", rememberUsername, "remember_username", ready, (Function1) objRememberedValue, composer, 390);
            boolean rememberPassword = loginState.getForm().getRememberPassword();
            boolean ready2 = loginState.getReady();
            ComposerKt.sourceInformationMarkerStart(composer, -2062325621, "CC(remember):LoginScreen.kt#9igjgp");
            boolean zChangedInstance2 = composer.changedInstance(loginState);
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.example.xie.workbench.LoginScreenKt$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return LoginScreenKt.m173xab1f46e2(loginState, ((Boolean) obj).booleanValue());
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            LoginCheck("记住密码", rememberPassword, "remember_password", ready2, (Function1) objRememberedValue2, composer, 390);
            boolean autoLogin = loginState.getForm().getAutoLogin();
            boolean ready3 = loginState.getReady();
            ComposerKt.sourceInformationMarkerStart(composer, -2062321820, "CC(remember):LoginScreen.kt#9igjgp");
            boolean zChangedInstance3 = composer.changedInstance(loginState);
            Object objRememberedValue3 = composer.rememberedValue();
            if (zChangedInstance3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function1() { // from class: com.example.xie.workbench.LoginScreenKt$$ExternalSyntheticLambda21
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return LoginScreenKt.m174xd4e8ac66(loginState, ((Boolean) obj).booleanValue());
                    }
                };
                composer.updateRememberedValue(objRememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            LoginCheck("自动登录", autoLogin, "auto_login", ready3, (Function1) objRememberedValue3, composer, 390);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: LoginScreen$lambda$63$lambda$62$lambda$61$lambda$40$lambda$35$lambda$34 */
    static final Unit m172x8155e15e(LoginState loginState, boolean z) {
        loginState.rememberUsername(z);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: LoginScreen$lambda$63$lambda$62$lambda$61$lambda$40$lambda$37$lambda$36 */
    static final Unit m173xab1f46e2(LoginState loginState, boolean z) {
        loginState.rememberPassword(z);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: LoginScreen$lambda$63$lambda$62$lambda$61$lambda$40$lambda$39$lambda$38 */
    static final Unit m174xd4e8ac66(LoginState loginState, boolean z) {
        loginState.autoLogin(z);
        return Unit.INSTANCE;
    }

    static final Unit LoginScreen$lambda$63$lambda$62$lambda$61$lambda$46$lambda$45(boolean z, LoginState loginState, FocusRequester focusRequester, FocusRequester focusRequester2, SoftwareKeyboardController softwareKeyboardController, AuthenticationState authenticationState, Context context, ManagedActivityResultLauncher managedActivityResultLauncher, MutableState mutableState, WorkbenchState workbenchState) {
        LoginScreen$submit$default(z, loginState, focusRequester, focusRequester2, softwareKeyboardController, authenticationState, context, managedActivityResultLauncher, mutableState, workbenchState, false, 1024, null);
        return Unit.INSTANCE;
    }

    static final Unit LoginScreen$lambda$63$lambda$62$lambda$61$lambda$48$lambda$47(boolean z, LoginState loginState, FocusRequester focusRequester, FocusRequester focusRequester2, SoftwareKeyboardController softwareKeyboardController, AuthenticationState authenticationState, Context context, ManagedActivityResultLauncher managedActivityResultLauncher, MutableState mutableState, WorkbenchState workbenchState) {
        LoginScreen$submit(z, loginState, focusRequester, focusRequester2, softwareKeyboardController, authenticationState, context, managedActivityResultLauncher, mutableState, workbenchState, true);
        return Unit.INSTANCE;
    }

    static final Unit LoginScreen$lambda$63$lambda$62$lambda$61$lambda$51$lambda$50(SoftwareKeyboardController softwareKeyboardController, WorkbenchState workbenchState) {
        if (softwareKeyboardController != null) {
            softwareKeyboardController.hide();
        }
        workbenchState.navigate(Route.MEMBERSHIP);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: LoginScreen$lambda$63$lambda$62$lambda$61$lambda$55$lambda$54$lambda$53 */
    static final Unit m175xc156ffbc(SoftwareKeyboardController softwareKeyboardController, WorkbenchState workbenchState) {
        if (softwareKeyboardController != null) {
            softwareKeyboardController.hide();
        }
        workbenchState.navigate(Route.MEMBERSHIP);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: LoginScreen$lambda$63$lambda$62$lambda$61$lambda$60$lambda$57$lambda$56 */
    static final Unit m176xc78e071c(SoftwareKeyboardController softwareKeyboardController, WorkbenchState workbenchState) {
        if (softwareKeyboardController != null) {
            softwareKeyboardController.hide();
        }
        workbenchState.showInfo("注册", "注册暂未开放，可先试写。");
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: LoginScreen$lambda$63$lambda$62$lambda$61$lambda$60$lambda$59$lambda$58 */
    static final Unit m177xf1576ca0(SoftwareKeyboardController softwareKeyboardController, WorkbenchState workbenchState) {
        if (softwareKeyboardController != null) {
            softwareKeyboardController.hide();
        }
        workbenchState.showInfo("忘记密码", "手机端暂不支持找回密码。");
        return Unit.INSTANCE;
    }

    private static final TextFieldColors loginFieldColors(Composer composer, int i) {
        ComposerKt.sourceInformationMarkerStart(composer, 1327249013, "C(loginFieldColors)141@9464L149:LoginScreen.kt#o00eoc");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1327249013, i, -1, "com.example.xie.workbench.loginFieldColors (LoginScreen.kt:141)");
        }
        OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.INSTANCE;
        long jM8567getSurface0d7_KjU = CloudColors.INSTANCE.m8567getSurface0d7_KjU();
        TextFieldColors textFieldColorsM2977colors0hiis_0 = outlinedTextFieldDefaults.m2977colors0hiis_0(0L, 0L, 0L, 0L, CloudColors.INSTANCE.m8567getSurface0d7_KjU(), jM8567getSurface0d7_KjU, 0L, 0L, 0L, 0L, null, CloudColors.INSTANCE.m8550getBlue0d7_KjU(), CloudColors.INSTANCE.m8558getLine0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer, 221184, Videoio.CAP_PROP_XI_DECIMATION_VERTICAL, 0, 0, 3072, 2147477455, 4095);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        return textFieldColorsM2977colors0hiis_0;
    }

    private static final void LoginCheck(final String str, final boolean z, final String str2, final boolean z2, final Function1<? super Boolean, Unit> function1, Composer composer, final int i) {
        String str3;
        int i2;
        Function1<? super Boolean, Unit> function2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-412642057);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(LoginCheck)N(label,checked,tag,enabled,onChange)148@9749L442:LoginScreen.kt#o00eoc");
        if ((i & 6) == 0) {
            str3 = str;
            i2 = (composerStartRestartGroup.changed(str3) ? 4 : 2) | i;
        } else {
            str3 = str;
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? 32 : 16;
        }
        if ((i & KyberEngine.KyberPolyBytes) == 0) {
            i2 |= composerStartRestartGroup.changed(str2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changed(z2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            function2 = function1;
            i2 |= composerStartRestartGroup.changedInstance(function2) ? 16384 : 8192;
        } else {
            function2 = function1;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 9363) != 9362, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-412642057, i2, -1, "com.example.xie.workbench.LoginCheck (LoginScreen.kt:147)");
            }
            Modifier modifierM1449paddingVpY3zN4$default = PaddingKt.m1449paddingVpY3zN4$default(TestTagKt.testTag(ToggleableKt.m1729toggleableoSLSa3U$default(SizeKt.m1481heightInVpY3zN4$default(Modifier.INSTANCE, C1364Dp.m8149constructorimpl(48.0f), 0.0f, 2, null), z, z2, Role.m7361boximpl(Role.INSTANCE.m7370getCheckboxo7Vup1c()), null, function2, 8, null), str2), 0.0f, C1364Dp.m8149constructorimpl(8.0f), 1, null);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(5.0f));
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_4, centerVertically, composerStartRestartGroup, 54);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1449paddingVpY3zN4$default);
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
            Updater.m4644setimpl(composerM4636constructorimpl, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(composerM4636constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(composerM4636constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(composerM4636constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(composerM4636constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 661206155, "C150@10028L93,151@10164L10,151@10130L55:LoginScreen.kt#o00eoc");
            CheckboxKt.Checkbox(z, null, SizeKt.m1493size3ABfNKs(Modifier.INSTANCE, C1364Dp.m8149constructorimpl(18.0f)), z2, null, null, composerStartRestartGroup, ((i2 >> 3) & 14) | Videoio.CAP_PROP_XI_DECIMATION_VERTICAL | (i2 & 7168), 48);
            LocalizedUiKt.m8673UiTextIbK3jfQ(str3, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, MaterialTheme.$stable).getBodySmall(), false, composerStartRestartGroup, i2 & 14, 0, 196606);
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
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.LoginScreenKt$$ExternalSyntheticLambda18
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return LoginScreenKt.LoginCheck$lambda$66(str, z, str2, z2, function1, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void LoginFeedback(final String str, final String str2, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1259799439);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(LoginFeedback)N(message,tag)157@10305L10,158@10408L38,157@10269L178:LoginScreen.kt#o00eoc");
        if ((i & 6) == 0) {
            i2 = i | (composerStartRestartGroup.changed(str) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(str2) ? 32 : 16;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1259799439, i2, -1, "com.example.xie.workbench.LoginFeedback (LoginScreen.kt:156)");
            }
            TextStyle bodySmall = MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, MaterialTheme.$stable).getBodySmall();
            long jM8565getRed0d7_KjU = CloudColors.INSTANCE.m8565getRed0d7_KjU();
            Modifier modifierTestTag = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), str2);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 513523447, "CC(remember):LoginScreen.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.example.xie.workbench.LoginScreenKt$$ExternalSyntheticLambda16
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return LoginScreenKt.LoginFeedback$lambda$68$lambda$67((SemanticsPropertyReceiver) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composer2 = composerStartRestartGroup;
            LocalizedUiKt.m8673UiTextIbK3jfQ(str, SemanticsModifierKt.semantics$default(modifierTestTag, false, (Function1) objRememberedValue, 1, null), jM8565getRed0d7_KjU, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, bodySmall, false, composer2, (i2 & 14) | KyberEngine.KyberPolyBytes, 0, 196600);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.LoginScreenKt$$ExternalSyntheticLambda17
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return LoginScreenKt.LoginFeedback$lambda$69(str, str2, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit LoginFeedback$lambda$68$lambda$67(SemanticsPropertyReceiver semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        SemanticsPropertiesKt.m7386setLiveRegionhR3wRGc(semantics, LiveRegionMode.INSTANCE.m7360getPolite0phEisY());
        return Unit.INSTANCE;
    }
}
