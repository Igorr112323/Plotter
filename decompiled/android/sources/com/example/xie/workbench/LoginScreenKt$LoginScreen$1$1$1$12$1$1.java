package com.example.xie.workbench;

import androidx.compose.p000ui.platform.SoftwareKeyboardController;
import com.example.xie.workbench.auth.AuthenticationState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LoginScreen.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
final /* synthetic */ class LoginScreenKt$LoginScreen$1$1$1$12$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    final /* synthetic */ AuthenticationState $auth;
    final /* synthetic */ SoftwareKeyboardController $keyboard;
    final /* synthetic */ LoginState $login;
    final /* synthetic */ WorkbenchState $state;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LoginScreenKt$LoginScreen$1$1$1$12$1$1(SoftwareKeyboardController softwareKeyboardController, LoginState loginState, AuthenticationState authenticationState, WorkbenchState workbenchState) {
        super(0, Intrinsics.Kotlin.class, "trial", "LoginScreen$trial(Landroidx/compose/ui/platform/SoftwareKeyboardController;Lcom/example/xie/workbench/LoginState;Lcom/example/xie/workbench/auth/AuthenticationState;Lcom/example/xie/workbench/WorkbenchState;)V", 0);
        this.$keyboard = softwareKeyboardController;
        this.$login = loginState;
        this.$auth = authenticationState;
        this.$state = workbenchState;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        LoginScreenKt.LoginScreen$trial(this.$keyboard, this.$login, this.$auth, this.$state);
    }
}
