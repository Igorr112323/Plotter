package com.example.xie.workbench;

import androidx.autofill.HintConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LoginPreferences.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0010\b\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0006\u0010\u0012\u001a\u00020\u0000J\b\u0010\u0013\u001a\u00020\u0003H\u0016J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÆ\u0003J;\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u00062\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000f¨\u0006\u001e"}, m444d2 = {"Lcom/example/xie/workbench/RememberedLogin;", "", HintConstants.AUTOFILL_HINT_USERNAME, "", HintConstants.AUTOFILL_HINT_PASSWORD, "rememberUsername", "", "rememberPassword", "autoLogin", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZZZ)V", "getUsername", "()Ljava/lang/String;", "getPassword", "getRememberUsername", "()Z", "getRememberPassword", "getAutoLogin", "sanitized", "toString", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final /* data */ class RememberedLogin {
    public static final int $stable = 0;
    private final boolean autoLogin;
    private final String password;
    private final boolean rememberPassword;
    private final boolean rememberUsername;
    private final String username;

    public RememberedLogin() {
        this(null, null, false, false, false, 31, null);
    }

    public static /* synthetic */ RememberedLogin copy$default(RememberedLogin rememberedLogin, String str, String str2, boolean z, boolean z2, boolean z3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = rememberedLogin.username;
        }
        if ((i & 2) != 0) {
            str2 = rememberedLogin.password;
        }
        if ((i & 4) != 0) {
            z = rememberedLogin.rememberUsername;
        }
        if ((i & 8) != 0) {
            z2 = rememberedLogin.rememberPassword;
        }
        if ((i & 16) != 0) {
            z3 = rememberedLogin.autoLogin;
        }
        boolean z4 = z3;
        boolean z5 = z;
        return rememberedLogin.copy(str, str2, z5, z2, z4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUsername() {
        return this.username;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPassword() {
        return this.password;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getRememberUsername() {
        return this.rememberUsername;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getRememberPassword() {
        return this.rememberPassword;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getAutoLogin() {
        return this.autoLogin;
    }

    public final RememberedLogin copy(String username, String password, boolean rememberUsername, boolean rememberPassword, boolean autoLogin) {
        Intrinsics.checkNotNullParameter(username, "username");
        Intrinsics.checkNotNullParameter(password, "password");
        return new RememberedLogin(username, password, rememberUsername, rememberPassword, autoLogin);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RememberedLogin)) {
            return false;
        }
        RememberedLogin rememberedLogin = (RememberedLogin) other;
        return Intrinsics.areEqual(this.username, rememberedLogin.username) && Intrinsics.areEqual(this.password, rememberedLogin.password) && this.rememberUsername == rememberedLogin.rememberUsername && this.rememberPassword == rememberedLogin.rememberPassword && this.autoLogin == rememberedLogin.autoLogin;
    }

    public int hashCode() {
        return (((((((this.username.hashCode() * 31) + this.password.hashCode()) * 31) + Boolean.hashCode(this.rememberUsername)) * 31) + Boolean.hashCode(this.rememberPassword)) * 31) + Boolean.hashCode(this.autoLogin);
    }

    public RememberedLogin(String username, String password, boolean z, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(username, "username");
        Intrinsics.checkNotNullParameter(password, "password");
        this.username = username;
        this.password = password;
        this.rememberUsername = z;
        this.rememberPassword = z2;
        this.autoLogin = z3;
    }

    public /* synthetic */ RememberedLogin(String str, String str2, boolean z, boolean z2, boolean z3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? false : z, (i & 8) != 0 ? false : z2, (i & 16) != 0 ? false : z3);
    }

    public final String getUsername() {
        return this.username;
    }

    public final String getPassword() {
        return this.password;
    }

    public final boolean getRememberUsername() {
        return this.rememberUsername;
    }

    public final boolean getRememberPassword() {
        return this.rememberPassword;
    }

    public final boolean getAutoLogin() {
        return this.autoLogin;
    }

    public final RememberedLogin sanitized() {
        boolean z = this.rememberUsername;
        String str = "";
        String str2 = z ? this.username : "";
        if (z && this.rememberPassword) {
            str = this.password;
        }
        return copy$default(this, str2, str, false, z && this.rememberPassword, z && this.rememberPassword && this.autoLogin, 4, null);
    }

    public String toString() {
        return "RememberedLogin(rememberUsername=" + this.rememberUsername + ", rememberPassword=" + this.rememberPassword + ", autoLogin=" + this.autoLogin + ", credentials=REDACTED)";
    }
}
