package com.example.xie.workbench;

import android.content.Context;
import android.os.Build;
import androidx.activity.compose.ActivityResultRegistryKt;
import androidx.activity.compose.ManagedActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxWithConstraintsKt;
import androidx.compose.foundation.layout.BoxWithConstraintsScope;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.FlowLayoutKt;
import androidx.compose.foundation.layout.FlowRowScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.selection.ToggleableKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.KeyboardActionScope;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.CheckboxKt;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.OutlinedTextFieldDefaults;
import androidx.compose.material3.OutlinedTextFieldKt;
import androidx.compose.material3.TextFieldColors;
import androidx.compose.p000ui.Alignment;
import androidx.compose.p000ui.ComposedModifierKt;
import androidx.compose.p000ui.Modifier;
import androidx.compose.p000ui.autofill.ContentType;
import androidx.compose.p000ui.focus.FocusRequester;
import androidx.compose.p000ui.focus.FocusRequesterModifierKt;
import androidx.compose.p000ui.graphics.ColorFilter;
import androidx.compose.p000ui.graphics.Shape;
import androidx.compose.p000ui.graphics.painter.Painter;
import androidx.compose.p000ui.layout.ContentScale;
import androidx.compose.p000ui.layout.MeasurePolicy;
import androidx.compose.p000ui.node.ComposeUiNode;
import androidx.compose.p000ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p000ui.platform.CompositionLocalsKt;
import androidx.compose.p000ui.platform.SoftwareKeyboardController;
import androidx.compose.p000ui.platform.TestTagKt;
import androidx.compose.p000ui.res.PainterResources_androidKt;
import androidx.compose.p000ui.semantics.LiveRegionMode;
import androidx.compose.p000ui.semantics.Role;
import androidx.compose.p000ui.semantics.SemanticsModifierKt;
import androidx.compose.p000ui.semantics.SemanticsPropertiesKt;
import androidx.compose.p000ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.p000ui.text.TextStyle;
import androidx.compose.p000ui.text.input.ImeAction;
import androidx.compose.p000ui.text.input.KeyboardType;
import androidx.compose.p000ui.text.input.PasswordVisualTransformation;
import androidx.compose.p000ui.text.input.PlatformImeOptions;
import androidx.compose.p000ui.text.input.VisualTransformation;
import androidx.compose.p000ui.text.intl.LocaleList;
import androidx.compose.p000ui.unit.C0747Dp;
import androidx.compose.p000ui.unit.Density;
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
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import com.example.xie.C1129R;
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
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KFunction;
import org.bouncycastle.jcajce.util.AnnotatedPrivateKey;
import org.bouncycastle.pqc.crypto.crystals.kyber.KyberEngine;
import org.opencv.imgproc.Imgproc;
import org.opencv.videoio.Videoio;

/* compiled from: LoginScreen.kt */
@Metadata(m443d1 = {"\u00004\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u001d\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0007¢\u0006\u0002\u0010\u0006\u001a\r\u0010\u0007\u001a\u00020\bH\u0003¢\u0006\u0002\u0010\t\u001aA\u0010\n\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000e2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00010\u0012H\u0003¢\u0006\u0002\u0010\u0013\u001a\u001d\u0010\u0014\u001a\u00020\u00012\u0006\u0010\u0015\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\fH\u0003¢\u0006\u0002\u0010\u0016¨\u0006\u0017²\u0006\n\u0010\u0018\u001a\u00020\u000eX\u008a\u008e\u0002²\u0006\f\u0010\u0019\u001a\u0004\u0018\u00010\fX\u008a\u008e\u0002"}, m444d2 = {"LoginScreen", "", "state", "Lcom/example/xie/workbench/WorkbenchState;", "login", "Lcom/example/xie/workbench/LoginState;", "(Lcom/example/xie/workbench/WorkbenchState;Lcom/example/xie/workbench/LoginState;Landroidx/compose/runtime/Composer;I)V", "loginFieldColors", "Landroidx/compose/material3/TextFieldColors;", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/TextFieldColors;", "LoginCheck", AnnotatedPrivateKey.LABEL, "", "checked", "", "tag", "enabled", "onChange", "Lkotlin/Function1;", "(Ljava/lang/String;ZLjava/lang/String;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "LoginFeedback", "message", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "app", "passwordVisible", "networkMessage"}, m445k = 2, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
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
        Composer startRestartGroup = composer.startRestartGroup(-750643596);
        ComposerKt.sourceInformation(startRestartGroup, "C(LoginScreen)N(state,login)41@1841L25,41@1824L42,42@1891L29,43@1945L29,44@2026L7,46@2097L7,47@2131L40,48@2276L105,48@2198L183,74@3488L5901,74@3445L5944:LoginScreen.kt#o00eoc");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(state) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changedInstance(login) ? 32 : 16;
        }
        if (!startRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            loginState = login;
            workbenchState = state;
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-750643596, i2, -1, "com.example.xie.workbench.LoginScreen (LoginScreen.kt:40)");
            }
            Object[] objArr = new Object[0];
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 186014893, "CC(remember):LoginScreen.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.example.xie.workbench.LoginScreenKt$$ExternalSyntheticLambda12
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        MutableState mutableStateOf$default;
                        mutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                        return mutableStateOf$default;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final MutableState mutableState = (MutableState) RememberSaveableKt.rememberSaveable(objArr, (Function0) rememberedValue, startRestartGroup, 48);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 186016497, "CC(remember):LoginScreen.kt#9igjgp");
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new FocusRequester();
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            final FocusRequester focusRequester = (FocusRequester) rememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 186018225, "CC(remember):LoginScreen.kt#9igjgp");
            Object rememberedValue3 = startRestartGroup.rememberedValue();
            if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new FocusRequester();
                startRestartGroup.updateRememberedValue(rememberedValue3);
            }
            final FocusRequester focusRequester2 = (FocusRequester) rememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ProvidableCompositionLocal<SoftwareKeyboardController> localSoftwareKeyboardController = CompositionLocalsKt.getLocalSoftwareKeyboardController();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localSoftwareKeyboardController);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final SoftwareKeyboardController softwareKeyboardController = (SoftwareKeyboardController) consume;
            final AuthenticationState authentication = state.getAuthentication();
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume2 = startRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final Context context = (Context) consume2;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 186024188, "CC(remember):LoginScreen.kt#9igjgp");
            Object rememberedValue4 = startRestartGroup.rememberedValue();
            if (rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                startRestartGroup.updateRememberedValue(rememberedValue4);
            }
            final MutableState mutableState2 = (MutableState) rememberedValue4;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ActivityResultContracts.RequestPermission requestPermission = new ActivityResultContracts.RequestPermission();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 186028893, "CC(remember):LoginScreen.kt#9igjgp");
            Object rememberedValue5 = startRestartGroup.rememberedValue();
            if (rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                rememberedValue5 = new Function1() { // from class: com.example.xie.workbench.LoginScreenKt$$ExternalSyntheticLambda13
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return LoginScreenKt.LoginScreen$lambda$10$lambda$9(MutableState.this, ((Boolean) obj).booleanValue());
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue5);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final ManagedActivityResultLauncher rememberLauncherForActivityResult = ActivityResultRegistryKt.rememberLauncherForActivityResult(requestPermission, (Function1) rememberedValue5, startRestartGroup, 48);
            final boolean z = login.getReady() && !login.getSaving() && (authentication == null || (authentication.getReady() && !authentication.getBusy()));
            Modifier fillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            Function3 function3 = new Function3() { // from class: com.example.xie.workbench.LoginScreenKt$$ExternalSyntheticLambda14
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return LoginScreenKt.LoginScreen$lambda$63(LoginState.this, authentication, z, softwareKeyboardController, context, rememberLauncherForActivityResult, state, focusRequester, focusRequester2, mutableState2, mutableState, (BoxWithConstraintsScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            };
            loginState = login;
            workbenchState = state;
            composer2 = startRestartGroup;
            BoxWithConstraintsKt.BoxWithConstraints(fillMaxSize$default, null, false, ComposableLambdaKt.rememberComposableLambda(-282723746, true, function3, startRestartGroup, 54), composer2, 3078, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.LoginScreenKt$$ExternalSyntheticLambda15
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return LoginScreenKt.LoginScreen$lambda$64(WorkbenchState.this, loginState, i, (Composer) obj, ((Integer) obj2).intValue());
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
                        return LoginScreenKt.LoginScreen$submit$lambda$11(LoginState.this, workbenchState);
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
    static final Unit LoginScreen$lambda$63(final LoginState loginState, final AuthenticationState authenticationState, final boolean z, final SoftwareKeyboardController softwareKeyboardController, final Context context, final ManagedActivityResultLauncher managedActivityResultLauncher, final WorkbenchState workbenchState, final FocusRequester focusRequester, final FocusRequester focusRequester2, final MutableState mutableState, final MutableState mutableState2, BoxWithConstraintsScope BoxWithConstraints, Composer composer, int i) {
        int i2;
        Modifier modifier;
        char c;
        ComposableLambda composableLambda;
        Object obj;
        String str;
        String str2;
        String str3;
        String str4;
        boolean z2;
        char c2;
        ?? r13;
        DefaultConstructorMarker defaultConstructorMarker;
        final LoginState loginState2;
        final AuthenticationState authenticationState2;
        Object obj2;
        String str5;
        String str6;
        SoftwareKeyboardController softwareKeyboardController2;
        AuthenticationState authenticationState3;
        Composer composer2;
        final SoftwareKeyboardController softwareKeyboardController3;
        String str7;
        String str8;
        int i3;
        int i4;
        Composer composer3;
        Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
        ComposerKt.sourceInformation(composer, "C76@3593L7,77@3671L21,77@3626L5757:LoginScreen.kt#o00eoc");
        if ((i & 6) == 0) {
            i2 = i | (composer.changed(BoxWithConstraints) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (composer.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-282723746, i2, -1, "com.example.xie.workbench.LoginScreen.<anonymous> (LoginScreen.kt:75)");
            }
            float m8149constructorimpl = C0747Dp.m8149constructorimpl(C0747Dp.m8148compareTo0680j_4(BoxWithConstraints.mo1342getMaxHeightD9Ej5fM(), C0747Dp.m8149constructorimpl(650.0f)) < 0 ? 132.0f : 164.0f);
            ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = composer.consume(localDensity);
            ComposerKt.sourceInformationMarkerEnd(composer);
            boolean z3 = ((Density) consume).getFontScale() > 1.3f;
            Modifier m1451paddingqDBjuR0$default = PaddingKt.m1451paddingqDBjuR0$default(PaddingKt.m1449paddingVpY3zN4$default(ScrollKt.verticalScroll$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), ScrollKt.rememberScrollState(0, composer, 0, 1), false, null, false, 14, null), C0747Dp.m8149constructorimpl(24.0f), 0.0f, 2, null), 0.0f, C0747Dp.m8149constructorimpl(24.0f), 0.0f, C0747Dp.m8149constructorimpl(24.0f), 5, null);
            Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
            Arrangement.HorizontalOrVertical m1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C0747Dp.m8149constructorimpl(18.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(m1317spacedBy0680j_4, centerHorizontally, composer, 54);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, m1451paddingqDBjuR0$default);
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
            ComposerKt.sourceInformationMarkerStart(composer, -298316753, "C79@3895L46,79@3982L18,79@3889L159,80@4061L5312:LoginScreen.kt#o00eoc");
            ImageKt.Image(PainterResources_androidKt.painterResource(C1129R.drawable.jinggan_brand_mark, composer, 0), LocalizedUiKt.uiText("金干书写软件图标", composer, 6), TestTagKt.testTag(SizeKt.m1493size3ABfNKs(Modifier.INSTANCE, m8149constructorimpl), "login_logo"), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composer, Painter.$stable, 120);
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(SizeKt.m1500widthInVpY3zN4$default(Modifier.INSTANCE, 0.0f, C0747Dp.m8149constructorimpl(460.0f), 1, null), 0.0f, 1, null);
            Arrangement.HorizontalOrVertical m1317spacedBy0680j_42 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C0747Dp.m8149constructorimpl(14.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(m1317spacedBy0680j_42, Alignment.INSTANCE.getStart(), composer, 6);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer, fillMaxWidth$default);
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
            ComposerKt.sourceInformationMarkerStart(composer, 396575802, "C81@4184L1066,91@5267L1505,105@6900L398,105@6789L509,116@7922L10,115@7723L210,131@8953L406:LoginScreen.kt#o00eoc");
            Arrangement.HorizontalOrVertical m1317spacedBy0680j_43 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C0747Dp.m8149constructorimpl(7.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy columnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(m1317spacedBy0680j_43, Alignment.INSTANCE.getStart(), composer, 6);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier3 = ComposedModifierKt.materializeModifier(composer, companion);
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor3);
            } else {
                composer.useNode();
            }
            Composer m4636constructorimpl3 = Updater.m4636constructorimpl(composer);
            Updater.m4644setimpl(m4636constructorimpl3, columnMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(m4636constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(m4636constructorimpl3, Integer.valueOf(hashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(m4636constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(m4636constructorimpl3, materializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 1331082590, "C82@4297L10,82@4263L56,84@4550L121,87@4975L32,89@5213L18,83@4379L55,83@4340L892:LoginScreen.kt#o00eoc");
            LocalizedUiKt.m8673UiTextIbK3jfQ("用户名", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getTitleSmall(), false, composer, 6, 0, 196606);
            String username = loginState.getForm().getUsername();
            Modifier testTag = TestTagKt.testTag(FocusRequesterModifierKt.focusRequester(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), focusRequester), "login_username");
            ComposerKt.sourceInformationMarkerStart(composer, 1151325141, "CC(remember):LoginScreen.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.example.xie.workbench.LoginScreenKt$$ExternalSyntheticLambda22
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        return LoginScreenKt.m162x3b1dbba0((SemanticsPropertyReceiver) obj3);
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            Modifier semantics$default = SemanticsModifierKt.semantics$default(testTag, false, (Function1) rememberedValue, 1, null);
            boolean z4 = loginState.getReady() && (authenticationState == null || !authenticationState.getBusy());
            KeyboardOptions keyboardOptions = new KeyboardOptions(0, (Boolean) false, 0, ImeAction.INSTANCE.m7781getNexteUduSuo(), (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, Imgproc.COLOR_YUV2RGB_YVYU, (DefaultConstructorMarker) null);
            ComposerKt.sourceInformationMarkerStart(composer, 1151338652, "CC(remember):LoginScreen.kt#9igjgp");
            Object rememberedValue2 = composer.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function1() { // from class: com.example.xie.workbench.LoginScreenKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        return LoginScreenKt.m163x64e72124(FocusRequester.this, (KeyboardActionScope) obj3);
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            KeyboardActions keyboardActions = new KeyboardActions(null, null, (Function1) rememberedValue2, null, null, null, 59, null);
            boolean z5 = loginState.getUsernameError() != null;
            final String usernameError = loginState.getUsernameError();
            if (usernameError == null) {
                composer.startReplaceGroup(1331894757);
                composer.endReplaceGroup();
                modifier = semantics$default;
                c = '6';
                composableLambda = null;
            } else {
                composer.startReplaceGroup(1331894758);
                ComposerKt.sourceInformation(composer, "*88@5126L15");
                modifier = semantics$default;
                c = '6';
                ComposableLambda rememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(1981813346, true, new Function2() { // from class: com.example.xie.workbench.LoginScreenKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj3, Object obj4) {
                        return LoginScreenKt.m164x8eb086a8(usernameError, (Composer) obj3, ((Integer) obj4).intValue());
                    }
                }, composer, 54);
                composer.endReplaceGroup();
                composableLambda = rememberComposableLambda;
            }
            RoundedCornerShape m1755RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m1755RoundedCornerShape0680j_4(C0747Dp.m8149constructorimpl(14.0f));
            TextFieldColors loginFieldColors = loginFieldColors(composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, 1151319603, "CC(remember):LoginScreen.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(loginState) | composer.changedInstance(authenticationState);
            Object rememberedValue3 = composer.rememberedValue();
            if (changedInstance || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function1() { // from class: com.example.xie.workbench.LoginScreenKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        return LoginScreenKt.m165xb879ec2c(LoginState.this, authenticationState, (String) obj3);
                    }
                };
                composer.updateRememberedValue(rememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            OutlinedTextFieldKt.OutlinedTextField(username, (Function1<? super String, Unit>) rememberedValue3, modifier, z4, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$LoginScreenKt.INSTANCE.m8595getLambda$38984093$app(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) composableLambda, z5, (VisualTransformation) null, keyboardOptions, keyboardActions, true, 0, 0, (MutableInteractionSource) null, (Shape) m1755RoundedCornerShape0680j_4, loginFieldColors, composer, 12582912, 12582912, 0, 1855344);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            Arrangement.HorizontalOrVertical m1317spacedBy0680j_44 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C0747Dp.m8149constructorimpl(7.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier.Companion companion2 = Modifier.INSTANCE;
            MeasurePolicy columnMeasurePolicy4 = ColumnKt.columnMeasurePolicy(m1317spacedBy0680j_44, Alignment.INSTANCE.getStart(), composer, 6);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap4 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier4 = ComposedModifierKt.materializeModifier(composer, companion2);
            Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor4);
            } else {
                composer.useNode();
            }
            Composer m4636constructorimpl4 = Updater.m4636constructorimpl(composer);
            Updater.m4644setimpl(m4636constructorimpl4, columnMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(m4636constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(m4636constructorimpl4, Integer.valueOf(hashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(m4636constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(m4636constructorimpl4, materializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance4 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 178040702, "C92@5379L10,92@5346L55,94@5632L120,97@6093L25,103@6735L18,93@5461L55,99@6291L239,93@5422L1332:LoginScreen.kt#o00eoc");
            LocalizedUiKt.m8673UiTextIbK3jfQ("密码", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getTitleSmall(), false, composer, 6, 0, 196606);
            String password = loginState.getForm().getPassword();
            Modifier testTag2 = TestTagKt.testTag(FocusRequesterModifierKt.focusRequester(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), focusRequester2), "login_password");
            ComposerKt.sourceInformationMarkerStart(composer, 698487773, "CC(remember):LoginScreen.kt#9igjgp");
            Object rememberedValue4 = composer.rememberedValue();
            if (rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = new Function1() { // from class: com.example.xie.workbench.LoginScreenKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        return LoginScreenKt.m166x5a3b497e((SemanticsPropertyReceiver) obj3);
                    }
                };
                composer.updateRememberedValue(rememberedValue4);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            Modifier semantics$default2 = SemanticsModifierKt.semantics$default(testTag2, false, (Function1) rememberedValue4, 1, null);
            boolean z6 = loginState.getReady() && (authenticationState == null || !authenticationState.getBusy());
            KeyboardOptions keyboardOptions2 = new KeyboardOptions(0, (Boolean) false, KeyboardType.INSTANCE.m7837getPasswordPjHm6EE(), ImeAction.INSTANCE.m7779getDoneeUduSuo(), (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 113, (DefaultConstructorMarker) null);
            ComposerKt.sourceInformationMarkerStart(composer, 698502430, "CC(remember):LoginScreen.kt#9igjgp");
            boolean changed = composer.changed(z) | composer.changedInstance(loginState) | composer.changed(softwareKeyboardController) | composer.changedInstance(authenticationState) | composer.changedInstance(context) | composer.changedInstance(managedActivityResultLauncher) | composer.changedInstance(workbenchState);
            Object rememberedValue5 = composer.rememberedValue();
            if (changed || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                str = "CC(remember):LoginScreen.kt#9igjgp";
                str2 = "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh";
                str3 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                str4 = password;
                z2 = z6;
                c2 = 0;
                r13 = 1;
                defaultConstructorMarker = null;
                obj = new Function1() { // from class: com.example.xie.workbench.LoginScreenKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        return LoginScreenKt.m167x8404af02(z, loginState, focusRequester, focusRequester2, softwareKeyboardController, authenticationState, context, managedActivityResultLauncher, mutableState, workbenchState, (KeyboardActionScope) obj3);
                    }
                };
                loginState2 = loginState;
                authenticationState2 = authenticationState;
                composer.updateRememberedValue(obj);
            } else {
                str = "CC(remember):LoginScreen.kt#9igjgp";
                loginState2 = loginState;
                authenticationState2 = authenticationState;
                str2 = "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh";
                str4 = password;
                z2 = z6;
                obj = rememberedValue5;
                c2 = 0;
                r13 = 1;
                defaultConstructorMarker = null;
                str3 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            KeyboardActions keyboardActions2 = new KeyboardActions((Function1) obj, null, null, null, null, null, 62, null);
            PasswordVisualTransformation none = LoginScreen$lambda$2(mutableState2) ? VisualTransformation.INSTANCE.getNone() : new PasswordVisualTransformation(c2, r13, defaultConstructorMarker);
            char c3 = loginState2.getPasswordError() != null ? r13 : c2;
            final String passwordError = loginState2.getPasswordError();
            if (passwordError == null) {
                composer.startReplaceGroup(179274748);
                composer.endReplaceGroup();
                obj2 = defaultConstructorMarker;
            } else {
                composer.startReplaceGroup(179274749);
                ComposerKt.sourceInformation(composer, "*102@6648L15");
                Object rememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(-1871366504, r13, new Function2() { // from class: com.example.xie.workbench.LoginScreenKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj3, Object obj4) {
                        return LoginScreenKt.m168xadce1486(passwordError, (Composer) obj3, ((Integer) obj4).intValue());
                    }
                }, composer, 54);
                composer.endReplaceGroup();
                obj2 = rememberComposableLambda2;
            }
            RoundedCornerShape m1755RoundedCornerShape0680j_42 = RoundedCornerShapeKt.m1755RoundedCornerShape0680j_4(C0747Dp.m8149constructorimpl(14.0f));
            TextFieldColors loginFieldColors2 = loginFieldColors(composer, c2);
            String str9 = str;
            ComposerKt.sourceInformationMarkerStart(composer, 698482236, str9);
            boolean changedInstance2 = composer.changedInstance(loginState2) | composer.changedInstance(authenticationState2);
            Object rememberedValue6 = composer.rememberedValue();
            if (changedInstance2 || rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                rememberedValue6 = new Function1() { // from class: com.example.xie.workbench.LoginScreenKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        return LoginScreenKt.m169xd7977a0a(LoginState.this, authenticationState2, (String) obj3);
                    }
                };
                composer.updateRememberedValue(rememberedValue6);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            String str10 = str3;
            OutlinedTextFieldKt.OutlinedTextField(str4, (Function1<? super String, Unit>) rememberedValue6, semantics$default2, z2, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$LoginScreenKt.INSTANCE.m8594getLambda$1997582580$app(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(-361791858, r13, new Function2() { // from class: com.example.xie.workbench.LoginScreenKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    return LoginScreenKt.LoginScreen$lambda$63$lambda$62$lambda$61$lambda$33$lambda$32(MutableState.this, (Composer) obj3, ((Integer) obj4).intValue());
                }
            }, composer, 54), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) obj2, (boolean) c3, none, keyboardOptions2, keyboardActions2, true, 0, 0, (MutableInteractionSource) null, (Shape) m1755RoundedCornerShape0680j_42, loginFieldColors2, composer, 817889280, 12582912, 0, 1838448);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            final LoginState loginState3 = loginState;
            FlowLayoutKt.FlowRow(TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "login_options"), Arrangement.INSTANCE.m1317spacedBy0680j_4(C0747Dp.m8149constructorimpl(10.0f)), null, null, 0, 0, ComposableLambdaKt.rememberComposableLambda(2026901997, true, new Function3() { // from class: com.example.xie.workbench.LoginScreenKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj3, Object obj4, Object obj5) {
                    return LoginScreenKt.LoginScreen$lambda$63$lambda$62$lambda$61$lambda$40(LoginState.this, (FlowRowScope) obj3, (Composer) obj4, ((Integer) obj5).intValue());
                }
            }, composer, 54), composer, 1572918, 60);
            String storageMessage = loginState3.getStorageMessage();
            if (storageMessage == null) {
                composer.startReplaceGroup(399545135);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(399545136);
                ComposerKt.sourceInformation(composer, "*110@7354L45");
                LoginFeedback(storageMessage, "login_storage_error", composer, 48);
                Unit unit = Unit.INSTANCE;
                composer.endReplaceGroup();
                Unit unit2 = Unit.INSTANCE;
            }
            String LoginScreen$lambda$7 = LoginScreen$lambda$7(mutableState);
            if (LoginScreen$lambda$7 == null) {
                composer.startReplaceGroup(399640925);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(399640926);
                ComposerKt.sourceInformation(composer, "*111@7439L44");
                LoginFeedback(LoginScreen$lambda$7, "login_network_permission", composer, 48);
                Unit unit3 = Unit.INSTANCE;
                composer.endReplaceGroup();
                Unit unit4 = Unit.INSTANCE;
            }
            if (authenticationState != null) {
                composer.startReplaceGroup(399722859);
                ComposerKt.sourceInformation(composer, "");
                String message = authenticationState.getMessage();
                if (message == null) {
                    composer.startReplaceGroup(399756896);
                    composer.endReplaceGroup();
                } else {
                    composer.startReplaceGroup(399756897);
                    ComposerKt.sourceInformation(composer, "*113@7556L41");
                    LoginFeedback(message, "login_service_message", composer, 48);
                    Unit unit5 = Unit.INSTANCE;
                    composer.endReplaceGroup();
                    Unit unit6 = Unit.INSTANCE;
                }
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(399845774);
                ComposerKt.sourceInformation(composer, "");
                String authMessage = loginState3.getAuthMessage();
                if (authMessage == null) {
                    composer.startReplaceGroup(399845773);
                    composer.endReplaceGroup();
                } else {
                    composer.startReplaceGroup(399845774);
                    ComposerKt.sourceInformation(composer, "*114@7657L47");
                    LoginFeedback(authMessage, "login_service_message", composer, 48);
                    Unit unit7 = Unit.INSTANCE;
                    composer.endReplaceGroup();
                    Unit unit8 = Unit.INSTANCE;
                }
                composer.endReplaceGroup();
            }
            String str11 = (authenticationState == null || !authenticationState.getBusy()) ? !loginState3.getReady() ? "正在读取…" : loginState3.getSaving() ? "正在保存…" : "登录" : "正在验证…";
            Modifier testTag3 = TestTagKt.testTag(Modifier.INSTANCE, "login_submit");
            ComposerKt.sourceInformationMarkerStart(composer, 1398380540, str9);
            boolean changed2 = composer.changed(z) | composer.changedInstance(loginState3) | composer.changed(softwareKeyboardController) | composer.changedInstance(authenticationState) | composer.changedInstance(context) | composer.changedInstance(managedActivityResultLauncher) | composer.changedInstance(workbenchState);
            Object rememberedValue7 = composer.rememberedValue();
            if (changed2 || rememberedValue7 == Composer.INSTANCE.getEmpty()) {
                str5 = str11;
                str6 = str9;
                Function0 function0 = new Function0() { // from class: com.example.xie.workbench.LoginScreenKt$$ExternalSyntheticLambda23
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LoginScreenKt.LoginScreen$lambda$63$lambda$62$lambda$61$lambda$46$lambda$45(z, loginState3, focusRequester, focusRequester2, softwareKeyboardController, authenticationState, context, managedActivityResultLauncher, mutableState, workbenchState);
                    }
                };
                loginState3 = loginState3;
                softwareKeyboardController2 = softwareKeyboardController;
                authenticationState3 = authenticationState;
                composer.updateRememberedValue(function0);
                rememberedValue7 = function0;
            } else {
                softwareKeyboardController2 = softwareKeyboardController;
                authenticationState3 = authenticationState;
                str5 = str11;
                str6 = str9;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.PrimaryButton(str5, testTag3, z, null, (Function0) rememberedValue7, composer, 48, 8);
            if (authenticationState3 == null || !authenticationState3.getCanReplaceOtherSessions()) {
                composer2 = composer;
                softwareKeyboardController3 = softwareKeyboardController2;
                composer2.startReplaceGroup(392263856);
            } else {
                composer.startReplaceGroup(400196043);
                ComposerKt.sourceInformation(composer, "118@8102L35,118@8012L125");
                Modifier testTag4 = TestTagKt.testTag(Modifier.INSTANCE, "login_replace_sessions");
                ComposerKt.sourceInformationMarkerStart(composer, 1398386325, str6);
                boolean changed3 = composer.changed(z) | composer.changedInstance(loginState3) | composer.changed(softwareKeyboardController2) | composer.changedInstance(authenticationState3) | composer.changedInstance(context) | composer.changedInstance(managedActivityResultLauncher) | composer.changedInstance(workbenchState);
                Object rememberedValue8 = composer.rememberedValue();
                if (changed3 || rememberedValue8 == Composer.INSTANCE.getEmpty()) {
                    final AuthenticationState authenticationState4 = authenticationState3;
                    final SoftwareKeyboardController softwareKeyboardController4 = softwareKeyboardController2;
                    final LoginState loginState4 = loginState3;
                    composer3 = composer;
                    Function0 function02 = new Function0() { // from class: com.example.xie.workbench.LoginScreenKt$$ExternalSyntheticLambda24
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return LoginScreenKt.LoginScreen$lambda$63$lambda$62$lambda$61$lambda$48$lambda$47(z, loginState4, focusRequester, focusRequester2, softwareKeyboardController4, authenticationState4, context, managedActivityResultLauncher, mutableState, workbenchState);
                        }
                    };
                    softwareKeyboardController3 = softwareKeyboardController4;
                    authenticationState3 = authenticationState4;
                    loginState3 = loginState4;
                    composer3.updateRememberedValue(function02);
                    rememberedValue8 = function02;
                } else {
                    composer3 = composer;
                    softwareKeyboardController3 = softwareKeyboardController2;
                }
                ComposerKt.sourceInformationMarkerEnd(composer3);
                composer2 = composer3;
                ComponentsKt.SecondaryButton("退出其他设备并登录", testTag4, false, z, (Function0) rememberedValue8, composer2, 54, 4);
            }
            composer2.endReplaceGroup();
            if (z3) {
                composer2.startReplaceGroup(400396644);
                ComposerKt.sourceInformation(composer2, "121@8293L7,121@8209L92,122@8403L98,122@8322L179");
                Modifier testTag5 = TestTagKt.testTag(Modifier.INSTANCE, "login_trial");
                ComposerKt.sourceInformationMarkerStart(composer2, 1398392409, str6);
                boolean changed4 = composer2.changed(softwareKeyboardController3) | composer2.changedInstance(loginState3) | composer2.changedInstance(authenticationState3) | composer2.changedInstance(workbenchState);
                LoginScreenKt$LoginScreen$1$1$1$10$1 rememberedValue9 = composer2.rememberedValue();
                if (changed4 || rememberedValue9 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue9 = new LoginScreenKt$LoginScreen$1$1$1$10$1(softwareKeyboardController3, loginState3, authenticationState3, workbenchState);
                    composer2.updateRememberedValue(rememberedValue9);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComponentsKt.SecondaryButton("试写", testTag5, false, z, (Function0) ((KFunction) rememberedValue9), composer2, 54, 4);
                Modifier testTag6 = TestTagKt.testTag(Modifier.INSTANCE, "login_membership");
                ComposerKt.sourceInformationMarkerStart(composer2, 1398396020, str6);
                boolean changed5 = composer2.changed(softwareKeyboardController3) | composer2.changedInstance(workbenchState);
                Object rememberedValue10 = composer2.rememberedValue();
                if (changed5 || rememberedValue10 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue10 = new Function0() { // from class: com.example.xie.workbench.LoginScreenKt$$ExternalSyntheticLambda25
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return LoginScreenKt.LoginScreen$lambda$63$lambda$62$lambda$61$lambda$51$lambda$50(SoftwareKeyboardController.this, workbenchState);
                        }
                    };
                    composer2.updateRememberedValue(rememberedValue10);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComponentsKt.SecondaryButton("开通会员", testTag6, false, z, (Function0) rememberedValue10, composer2, 54, 4);
                composer2.endReplaceGroup();
                str8 = str2;
                str7 = str10;
                i4 = -1159599143;
                i3 = 6;
            } else {
                composer2.startReplaceGroup(1398400237);
                ComposerKt.sourceInformation(composer2, "125@8525L411");
                Arrangement.HorizontalOrVertical m1317spacedBy0680j_45 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C0747Dp.m8149constructorimpl(12.0f));
                ComposerKt.sourceInformationMarkerStart(composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Modifier.Companion companion3 = Modifier.INSTANCE;
                MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(m1317spacedBy0680j_45, Alignment.INSTANCE.getTop(), composer2, 6);
                String str12 = str2;
                ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, str12);
                int hashCode5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                CompositionLocalMap currentCompositionLocalMap5 = composer2.getCurrentCompositionLocalMap();
                Modifier materializeModifier5 = ComposedModifierKt.materializeModifier(composer2, companion3);
                Function0<ComposeUiNode> constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                str7 = str10;
                ComposerKt.sourceInformationMarkerStart(composer2, -553112988, str7);
                if (!(composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer2.startReusableNode();
                if (composer2.getInserting()) {
                    composer2.createNode(constructor5);
                } else {
                    composer2.useNode();
                }
                Composer m4636constructorimpl5 = Updater.m4636constructorimpl(composer2);
                Updater.m4644setimpl(m4636constructorimpl5, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4644setimpl(m4636constructorimpl5, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4640initimpl(m4636constructorimpl5, Integer.valueOf(hashCode5), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4642reconcileimpl(m4636constructorimpl5, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4644setimpl(m4636constructorimpl5, materializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer2, -1719265897, "C126@8699L7,126@8604L103,127@8820L98,127@8728L190:LoginScreen.kt#o00eoc");
                Modifier testTag7 = TestTagKt.testTag(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), "login_trial");
                ComposerKt.sourceInformationMarkerStart(composer2, -1856572775, str6);
                boolean changed6 = composer2.changed(softwareKeyboardController3) | composer2.changedInstance(loginState3) | composer2.changedInstance(authenticationState3) | composer2.changedInstance(workbenchState);
                LoginScreenKt$LoginScreen$1$1$1$12$1$1 rememberedValue11 = composer2.rememberedValue();
                if (changed6 || rememberedValue11 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue11 = new LoginScreenKt$LoginScreen$1$1$1$12$1$1(softwareKeyboardController3, loginState3, authenticationState3, workbenchState);
                    composer2.updateRememberedValue(rememberedValue11);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                str8 = str12;
                ComponentsKt.SecondaryButton("试写", testTag7, false, z, (Function0) ((KFunction) rememberedValue11), composer2, 6, 4);
                Composer composer4 = composer2;
                Modifier testTag8 = TestTagKt.testTag(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), "login_membership");
                ComposerKt.sourceInformationMarkerStart(composer4, -1856568812, str6);
                boolean changed7 = composer4.changed(softwareKeyboardController3) | composer4.changedInstance(workbenchState);
                Object rememberedValue12 = composer4.rememberedValue();
                if (changed7 || rememberedValue12 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue12 = new Function0() { // from class: com.example.xie.workbench.LoginScreenKt$$ExternalSyntheticLambda26
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return LoginScreenKt.m175xc156ffbc(SoftwareKeyboardController.this, workbenchState);
                        }
                    };
                    composer4.updateRememberedValue(rememberedValue12);
                }
                ComposerKt.sourceInformationMarkerEnd(composer4);
                composer2 = composer;
                i3 = 6;
                i4 = -1159599143;
                ComponentsKt.SecondaryButton("开通会员", testTag8, false, z, (Function0) rememberedValue12, composer2, 6, 4);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endReplaceGroup();
            }
            Modifier testTag9 = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "login_help_links");
            Arrangement.HorizontalOrVertical center = Arrangement.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(center, Alignment.INSTANCE.getTop(), composer2, i3);
            ComposerKt.sourceInformationMarkerStart(composer2, i4, str8);
            int hashCode6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap6 = composer2.getCurrentCompositionLocalMap();
            Modifier materializeModifier6 = ComposedModifierKt.materializeModifier(composer2, testTag9);
            Function0<ComposeUiNode> constructor6 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer2, -553112988, str7);
            if (!(composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer2.startReusableNode();
            if (composer2.getInserting()) {
                composer2.createNode(constructor6);
            } else {
                composer2.useNode();
            }
            Composer m4636constructorimpl6 = Updater.m4636constructorimpl(composer2);
            Updater.m4644setimpl(m4636constructorimpl6, rowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(m4636constructorimpl6, currentCompositionLocalMap6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(m4636constructorimpl6, Integer.valueOf(hashCode6), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(m4636constructorimpl6, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(m4636constructorimpl6, materializeModifier6, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer2, -1070435700, "C132@9087L58,132@9076L121,133@9229L60,133@9218L123:LoginScreen.kt#o00eoc");
            ComposerKt.sourceInformationMarkerStart(composer2, -1142908696, str6);
            boolean changed8 = composer2.changed(softwareKeyboardController3) | composer2.changedInstance(workbenchState);
            Object rememberedValue13 = composer2.rememberedValue();
            if (changed8 || rememberedValue13 == Composer.INSTANCE.getEmpty()) {
                rememberedValue13 = new Function0() { // from class: com.example.xie.workbench.LoginScreenKt$$ExternalSyntheticLambda27
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LoginScreenKt.m176xc78e071c(SoftwareKeyboardController.this, workbenchState);
                    }
                };
                composer2.updateRememberedValue(rememberedValue13);
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ButtonKt.TextButton((Function0) rememberedValue13, TestTagKt.testTag(Modifier.INSTANCE, "login_register"), false, null, null, null, null, null, null, ComposableSingletons$LoginScreenKt.INSTANCE.m8593getLambda$1271092751$app(), composer, 805306416, Videoio.CAP_PROP_XI_DEBOUNCE_T0);
            ComposerKt.sourceInformationMarkerStart(composer, -1142904150, str6);
            boolean changed9 = composer.changed(softwareKeyboardController3) | composer.changedInstance(workbenchState);
            Object rememberedValue14 = composer.rememberedValue();
            if (changed9 || rememberedValue14 == Composer.INSTANCE.getEmpty()) {
                rememberedValue14 = new Function0() { // from class: com.example.xie.workbench.LoginScreenKt$$ExternalSyntheticLambda28
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LoginScreenKt.m177xf1576ca0(SoftwareKeyboardController.this, workbenchState);
                    }
                };
                composer.updateRememberedValue(rememberedValue14);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonKt.TextButton((Function0) rememberedValue14, TestTagKt.testTag(Modifier.INSTANCE, "login_forgot"), false, null, null, null, null, null, null, ComposableSingletons$LoginScreenKt.INSTANCE.getLambda$1349439066$app(), composer, 805306416, Videoio.CAP_PROP_XI_DEBOUNCE_T0);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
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

    /* renamed from: LoginScreen$lambda$63$lambda$62$lambda$61$lambda$20$lambda$19$lambda$18 */
    static final Unit m165xb879ec2c(LoginState loginState, AuthenticationState authenticationState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        loginState.updateUsername(it);
        if (authenticationState != null) {
            authenticationState.dismissLoginConflict();
        }
        return Unit.INSTANCE;
    }

    /* renamed from: LoginScreen$lambda$63$lambda$62$lambda$61$lambda$20$lambda$13$lambda$12 */
    static final Unit m162x3b1dbba0(SemanticsPropertyReceiver semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        SemanticsPropertiesKt.setContentType(semantics, ContentType.INSTANCE.getUsername());
        SemanticsPropertiesKt.setContentDescription(semantics, UiRuntime.INSTANCE.text("用户名"));
        return Unit.INSTANCE;
    }

    /* renamed from: LoginScreen$lambda$63$lambda$62$lambda$61$lambda$20$lambda$15$lambda$14 */
    static final Unit m163x64e72124(FocusRequester focusRequester, KeyboardActionScope KeyboardActions) {
        Intrinsics.checkNotNullParameter(KeyboardActions, "$this$KeyboardActions");
        FocusRequester.m5026requestFocus3ESFkO8$default(focusRequester, 0, 1, null);
        return Unit.INSTANCE;
    }

    /* renamed from: LoginScreen$lambda$63$lambda$62$lambda$61$lambda$20$lambda$17$lambda$16 */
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

    /* renamed from: LoginScreen$lambda$63$lambda$62$lambda$61$lambda$33$lambda$28$lambda$27 */
    static final Unit m169xd7977a0a(LoginState loginState, AuthenticationState authenticationState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        loginState.updatePassword(it);
        if (authenticationState != null) {
            authenticationState.dismissLoginConflict();
        }
        return Unit.INSTANCE;
    }

    /* renamed from: LoginScreen$lambda$63$lambda$62$lambda$61$lambda$33$lambda$22$lambda$21 */
    static final Unit m166x5a3b497e(SemanticsPropertyReceiver semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        SemanticsPropertiesKt.setContentType(semantics, ContentType.INSTANCE.getPassword());
        SemanticsPropertiesKt.setContentDescription(semantics, UiRuntime.INSTANCE.text("密码"));
        return Unit.INSTANCE;
    }

    /* renamed from: LoginScreen$lambda$63$lambda$62$lambda$61$lambda$33$lambda$24$lambda$23 */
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
            boolean changed = composer.changed(mutableState);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.example.xie.workbench.LoginScreenKt$$ExternalSyntheticLambda19
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LoginScreenKt.m170xfbcb69db(MutableState.this);
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            IconButtonKt.IconButton((Function0) rememberedValue, null, false, null, null, null, ComposableLambdaKt.rememberComposableLambda(1533228972, true, new Function2() { // from class: com.example.xie.workbench.LoginScreenKt$$ExternalSyntheticLambda20
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return LoginScreenKt.m171x61eceefc(MutableState.this, (Composer) obj, ((Integer) obj2).intValue());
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

    /* renamed from: LoginScreen$lambda$63$lambda$62$lambda$61$lambda$33$lambda$32$lambda$30$lambda$29 */
    static final Unit m170xfbcb69db(MutableState mutableState) {
        LoginScreen$lambda$3(mutableState, !LoginScreen$lambda$2(mutableState));
        return Unit.INSTANCE;
    }

    /* renamed from: LoginScreen$lambda$63$lambda$62$lambda$61$lambda$33$lambda$32$lambda$31 */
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

    /* renamed from: LoginScreen$lambda$63$lambda$62$lambda$61$lambda$33$lambda$26$lambda$25 */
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
            boolean changedInstance = composer.changedInstance(loginState);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.example.xie.workbench.LoginScreenKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return LoginScreenKt.m172x8155e15e(LoginState.this, ((Boolean) obj).booleanValue());
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            LoginCheck("记住用户名", rememberUsername, "remember_username", ready, (Function1) rememberedValue, composer, 390);
            boolean rememberPassword = loginState.getForm().getRememberPassword();
            boolean ready2 = loginState.getReady();
            ComposerKt.sourceInformationMarkerStart(composer, -2062325621, "CC(remember):LoginScreen.kt#9igjgp");
            boolean changedInstance2 = composer.changedInstance(loginState);
            Object rememberedValue2 = composer.rememberedValue();
            if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function1() { // from class: com.example.xie.workbench.LoginScreenKt$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return LoginScreenKt.m173xab1f46e2(LoginState.this, ((Boolean) obj).booleanValue());
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            LoginCheck("记住密码", rememberPassword, "remember_password", ready2, (Function1) rememberedValue2, composer, 390);
            boolean autoLogin = loginState.getForm().getAutoLogin();
            boolean ready3 = loginState.getReady();
            ComposerKt.sourceInformationMarkerStart(composer, -2062321820, "CC(remember):LoginScreen.kt#9igjgp");
            boolean changedInstance3 = composer.changedInstance(loginState);
            Object rememberedValue3 = composer.rememberedValue();
            if (changedInstance3 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function1() { // from class: com.example.xie.workbench.LoginScreenKt$$ExternalSyntheticLambda21
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return LoginScreenKt.m174xd4e8ac66(LoginState.this, ((Boolean) obj).booleanValue());
                    }
                };
                composer.updateRememberedValue(rememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            LoginCheck("自动登录", autoLogin, "auto_login", ready3, (Function1) rememberedValue3, composer, 390);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* renamed from: LoginScreen$lambda$63$lambda$62$lambda$61$lambda$40$lambda$35$lambda$34 */
    static final Unit m172x8155e15e(LoginState loginState, boolean z) {
        loginState.rememberUsername(z);
        return Unit.INSTANCE;
    }

    /* renamed from: LoginScreen$lambda$63$lambda$62$lambda$61$lambda$40$lambda$37$lambda$36 */
    static final Unit m173xab1f46e2(LoginState loginState, boolean z) {
        loginState.rememberPassword(z);
        return Unit.INSTANCE;
    }

    /* renamed from: LoginScreen$lambda$63$lambda$62$lambda$61$lambda$40$lambda$39$lambda$38 */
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

    /* renamed from: LoginScreen$lambda$63$lambda$62$lambda$61$lambda$55$lambda$54$lambda$53 */
    static final Unit m175xc156ffbc(SoftwareKeyboardController softwareKeyboardController, WorkbenchState workbenchState) {
        if (softwareKeyboardController != null) {
            softwareKeyboardController.hide();
        }
        workbenchState.navigate(Route.MEMBERSHIP);
        return Unit.INSTANCE;
    }

    /* renamed from: LoginScreen$lambda$63$lambda$62$lambda$61$lambda$60$lambda$57$lambda$56 */
    static final Unit m176xc78e071c(SoftwareKeyboardController softwareKeyboardController, WorkbenchState workbenchState) {
        if (softwareKeyboardController != null) {
            softwareKeyboardController.hide();
        }
        workbenchState.showInfo("注册", "注册暂未开放，可先试写。");
        return Unit.INSTANCE;
    }

    /* renamed from: LoginScreen$lambda$63$lambda$62$lambda$61$lambda$60$lambda$59$lambda$58 */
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
        long m8567getSurface0d7_KjU = CloudColors.INSTANCE.m8567getSurface0d7_KjU();
        TextFieldColors m2977colors0hiis_0 = outlinedTextFieldDefaults.m2977colors0hiis_0(0L, 0L, 0L, 0L, CloudColors.INSTANCE.m8567getSurface0d7_KjU(), m8567getSurface0d7_KjU, 0L, 0L, 0L, 0L, null, CloudColors.INSTANCE.m8550getBlue0d7_KjU(), CloudColors.INSTANCE.m8558getLine0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer, 221184, Videoio.CAP_PROP_XI_DECIMATION_VERTICAL, 0, 0, 3072, 2147477455, 4095);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        return m2977colors0hiis_0;
    }

    private static final void LoginCheck(final String str, final boolean z, final String str2, final boolean z2, final Function1<? super Boolean, Unit> function1, Composer composer, final int i) {
        String str3;
        int i2;
        Function1<? super Boolean, Unit> function12;
        Composer startRestartGroup = composer.startRestartGroup(-412642057);
        ComposerKt.sourceInformation(startRestartGroup, "C(LoginCheck)N(label,checked,tag,enabled,onChange)148@9749L442:LoginScreen.kt#o00eoc");
        if ((i & 6) == 0) {
            str3 = str;
            i2 = (startRestartGroup.changed(str3) ? 4 : 2) | i;
        } else {
            str3 = str;
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changed(z) ? 32 : 16;
        }
        if ((i & KyberEngine.KyberPolyBytes) == 0) {
            i2 |= startRestartGroup.changed(str2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= startRestartGroup.changed(z2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            function12 = function1;
            i2 |= startRestartGroup.changedInstance(function12) ? 16384 : 8192;
        } else {
            function12 = function1;
        }
        if (startRestartGroup.shouldExecute((i2 & 9363) != 9362, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-412642057, i2, -1, "com.example.xie.workbench.LoginCheck (LoginScreen.kt:147)");
            }
            Modifier m1449paddingVpY3zN4$default = PaddingKt.m1449paddingVpY3zN4$default(TestTagKt.testTag(ToggleableKt.m1729toggleableoSLSa3U$default(SizeKt.m1481heightInVpY3zN4$default(Modifier.INSTANCE, C0747Dp.m8149constructorimpl(48.0f), 0.0f, 2, null), z, z2, Role.m7361boximpl(Role.INSTANCE.m7370getCheckboxo7Vup1c()), null, function12, 8, null), str2), 0.0f, C0747Dp.m8149constructorimpl(8.0f), 1, null);
            Arrangement.HorizontalOrVertical m1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C0747Dp.m8149constructorimpl(5.0f));
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(m1317spacedBy0680j_4, centerVertically, startRestartGroup, 54);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, m1449paddingVpY3zN4$default);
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
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 661206155, "C150@10028L93,151@10164L10,151@10130L55:LoginScreen.kt#o00eoc");
            CheckboxKt.Checkbox(z, null, SizeKt.m1493size3ABfNKs(Modifier.INSTANCE, C0747Dp.m8149constructorimpl(18.0f)), z2, null, null, startRestartGroup, ((i2 >> 3) & 14) | Videoio.CAP_PROP_XI_DECIMATION_VERTICAL | (i2 & 7168), 48);
            LocalizedUiKt.m8673UiTextIbK3jfQ(str3, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(startRestartGroup, MaterialTheme.$stable).getBodySmall(), false, startRestartGroup, i2 & 14, 0, 196606);
            startRestartGroup = startRestartGroup;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            startRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.LoginScreenKt$$ExternalSyntheticLambda18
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
        Composer startRestartGroup = composer.startRestartGroup(-1259799439);
        ComposerKt.sourceInformation(startRestartGroup, "C(LoginFeedback)N(message,tag)157@10305L10,158@10408L38,157@10269L178:LoginScreen.kt#o00eoc");
        if ((i & 6) == 0) {
            i2 = i | (startRestartGroup.changed(str) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changed(str2) ? 32 : 16;
        }
        if (!startRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1259799439, i2, -1, "com.example.xie.workbench.LoginFeedback (LoginScreen.kt:156)");
            }
            TextStyle bodySmall = MaterialTheme.INSTANCE.getTypography(startRestartGroup, MaterialTheme.$stable).getBodySmall();
            long m8565getRed0d7_KjU = CloudColors.INSTANCE.m8565getRed0d7_KjU();
            Modifier testTag = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), str2);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 513523447, "CC(remember):LoginScreen.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.example.xie.workbench.LoginScreenKt$$ExternalSyntheticLambda16
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return LoginScreenKt.LoginFeedback$lambda$68$lambda$67((SemanticsPropertyReceiver) obj);
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            composer2 = startRestartGroup;
            LocalizedUiKt.m8673UiTextIbK3jfQ(str, SemanticsModifierKt.semantics$default(testTag, false, (Function1) rememberedValue, 1, null), m8565getRed0d7_KjU, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, bodySmall, false, composer2, (i2 & 14) | KyberEngine.KyberPolyBytes, 0, 196600);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.LoginScreenKt$$ExternalSyntheticLambda17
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
