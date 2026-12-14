package com.example.xie.workbench.auth;

import androidx.autofill.HintConstants;
import java.time.Instant;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AuthorizationClient.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0016\b\u0001\u0018\u00002\u00020\u0001Ba\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\u0010J\b\u0010\u001e\u001a\u00020\u0003H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012R\u0011\u0010\u000b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0018R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0016R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0012R\u0011\u0010\u000e\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0018¨\u0006\u001f"}, m444d2 = {"Lcom/example/xie/workbench/auth/AuthSession;", "", HintConstants.AUTOFILL_HINT_USERNAME, "", "displayName", "token", "expires", "Ljava/time/Instant;", "canWrite", "", "message", "hasSvip", "svipExpiresAt", "authorizationCode", "requiresSvipForWriting", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/time/Instant;ZLjava/lang/String;ZLjava/time/Instant;Ljava/lang/String;Z)V", "getUsername", "()Ljava/lang/String;", "getDisplayName", "getToken", "getExpires", "()Ljava/time/Instant;", "getCanWrite", "()Z", "getMessage", "getHasSvip", "getSvipExpiresAt", "getAuthorizationCode", "getRequiresSvipForWriting", "toString", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final class AuthSession {
    public static final int $stable = 8;
    private final String authorizationCode;
    private final boolean canWrite;
    private final String displayName;
    private final Instant expires;
    private final boolean hasSvip;
    private final String message;
    private final boolean requiresSvipForWriting;
    private final Instant svipExpiresAt;
    private final String token;
    private final String username;

    public AuthSession(String username, String displayName, String token, Instant expires, boolean z, String message, boolean z2, Instant instant, String authorizationCode, boolean z3) {
        Intrinsics.checkNotNullParameter(username, "username");
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(expires, "expires");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(authorizationCode, "authorizationCode");
        this.username = username;
        this.displayName = displayName;
        this.token = token;
        this.expires = expires;
        this.canWrite = z;
        this.message = message;
        this.hasSvip = z2;
        this.svipExpiresAt = instant;
        this.authorizationCode = authorizationCode;
        this.requiresSvipForWriting = z3;
    }

    public final boolean getCanWrite() {
        return this.canWrite;
    }

    public final String getDisplayName() {
        return this.displayName;
    }

    public final Instant getExpires() {
        return this.expires;
    }

    public final String getMessage() {
        return this.message;
    }

    public final String getToken() {
        return this.token;
    }

    public final String getUsername() {
        return this.username;
    }

    public /* synthetic */ AuthSession(String str, String str2, String str3, Instant instant, boolean z, String str4, boolean z2, Instant instant2, String str5, boolean z3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, instant, z, str4, (i & 64) != 0 ? z : z2, (i & 128) != 0 ? null : instant2, (i & 256) != 0 ? "" : str5, (i & 512) != 0 ? false : z3);
    }

    public final String getAuthorizationCode() {
        return this.authorizationCode;
    }

    public final boolean getHasSvip() {
        return this.hasSvip;
    }

    public final boolean getRequiresSvipForWriting() {
        return this.requiresSvipForWriting;
    }

    public final Instant getSvipExpiresAt() {
        return this.svipExpiresAt;
    }

    public String toString() {
        return "AuthSession(credentials=REDACTED)";
    }
}
