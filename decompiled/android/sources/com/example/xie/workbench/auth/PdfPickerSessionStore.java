package com.example.xie.workbench.auth;

import android.content.Context;
import android.util.AtomicFile;
import androidx.autofill.HintConstants;
import com.example.xie.workbench.KeystoreLoginCipher;
import com.example.xie.workbench.LoginSecretCipher;
import com.google.android.gms.common.Scopes;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.time.Instant;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.json.JSONObject;

/* JADX INFO: compiled from: PdfPickerSessionStore.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007B\u0011\b\u0016\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\u0006\u0010\nJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011J\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0013\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0013\u001a\u00020\rJ\n\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, m444d2 = {"Lcom/example/xie/workbench/auth/PdfPickerSessionStore;", "", "file", "Ljava/io/File;", "cipher", "Lcom/example/xie/workbench/LoginSecretCipher;", "<init>", "(Ljava/io/File;Lcom/example/xie/workbench/LoginSecretCipher;)V", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "Landroid/util/AtomicFile;", "save", "", Scopes.PROFILE, "Lcom/example/xie/workbench/auth/ServerProfile;", "session", "Lcom/example/xie/workbench/auth/AuthSession;", "load", "reference", "discard", "", "read", "Lorg/json/JSONObject;", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final class PdfPickerSessionStore {
    public static final int $stable = 8;
    private final LoginSecretCipher cipher;
    private final AtomicFile file;

    public PdfPickerSessionStore(File file, LoginSecretCipher cipher) {
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(cipher, "cipher");
        this.cipher = cipher;
        this.file = new AtomicFile(file);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PdfPickerSessionStore(Context context) {
        this(new File(context.getNoBackupFilesDir(), "pdf-picker-session-v1.json"), new KeystoreLoginCipher("jinggan.pdf-picker-session.v1"));
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final synchronized String save(ServerProfile profile, AuthSession session) {
        String string;
        Intrinsics.checkNotNullParameter(profile, "profile");
        Intrinsics.checkNotNullParameter(session, "session");
        string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String string2 = new JSONObject().put("reference", string).put("server", profile.getUrl()).put("pin", profile.getTlsCertificateSha256()).put(HintConstants.AUTOFILL_HINT_USERNAME, session.getUsername()).put("name", session.getDisplayName()).put("token", session.getToken()).put("expires", session.getExpires().toString()).toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        byte[] bytes = string2.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        try {
            String strEncrypt = this.cipher.encrypt(bytes);
            ArraysKt.fill$default(bytes, (byte) 0, 0, 0, 6, (Object) null);
            String string3 = new JSONObject().put("reference", string).put("encrypted", strEncrypt).toString();
            Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
            byte[] bytes2 = string3.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
            FileOutputStream fileOutputStreamStartWrite = this.file.startWrite();
            try {
                fileOutputStreamStartWrite.write(bytes2);
                this.file.finishWrite(fileOutputStreamStartWrite);
            } catch (Exception e) {
                this.file.failWrite(fileOutputStreamStartWrite);
                throw e;
            }
        } catch (Throwable th) {
            ArraysKt.fill$default(bytes, (byte) 0, 0, 0, 6, (Object) null);
            throw th;
        }
        return string;
    }

    public final synchronized AuthSession load(String reference, ServerProfile profile) {
        Intrinsics.checkNotNullParameter(reference, "reference");
        Intrinsics.checkNotNullParameter(profile, "profile");
        JSONObject jSONObject = read();
        if (jSONObject == null) {
            return null;
        }
        if (!Intrinsics.areEqual(jSONObject.optString("reference"), reference)) {
            return null;
        }
        LoginSecretCipher loginSecretCipher = this.cipher;
        String string = jSONObject.getString("encrypted");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        byte[] bArrDecrypt = loginSecretCipher.decrypt(string);
        try {
            JSONObject jSONObject2 = new JSONObject(new String(bArrDecrypt, Charsets.UTF_8));
            if (Intrinsics.areEqual(jSONObject2.getString("reference"), reference) && Intrinsics.areEqual(jSONObject2.getString("server"), profile.getUrl()) && Intrinsics.areEqual(jSONObject2.getString("pin"), profile.getTlsCertificateSha256())) {
                Instant instant = Instant.parse(jSONObject2.getString("expires"));
                if (instant.compareTo(Instant.now()) > 0) {
                    String string2 = jSONObject2.getString(HintConstants.AUTOFILL_HINT_USERNAME);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    String string3 = jSONObject2.getString("name");
                    Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                    String string4 = jSONObject2.getString("token");
                    Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                    Intrinsics.checkNotNull(instant);
                    AuthSession authSession = new AuthSession(string2, string3, string4, instant, false, "", false, null, null, false, 960, null);
                    ArraysKt.fill$default(bArrDecrypt, (byte) 0, 0, 0, 6, (Object) null);
                    return authSession;
                }
                ArraysKt.fill$default(bArrDecrypt, (byte) 0, 0, 0, 6, (Object) null);
                return null;
            }
            ArraysKt.fill$default(bArrDecrypt, (byte) 0, 0, 0, 6, (Object) null);
            return null;
        } catch (Throwable th) {
            ArraysKt.fill$default(bArrDecrypt, (byte) 0, 0, 0, 6, (Object) null);
            throw th;
        }
    }

    public final synchronized void discard(String reference) {
        Intrinsics.checkNotNullParameter(reference, "reference");
        JSONObject jSONObject = read();
        if (Intrinsics.areEqual(jSONObject != null ? jSONObject.optString("reference") : null, reference)) {
            this.file.delete();
        }
    }

    private final JSONObject read() throws IOException {
        try {
            byte[] fully = this.file.readFully();
            Intrinsics.checkNotNullExpressionValue(fully, "readFully(...)");
            return new JSONObject(new String(fully, Charsets.UTF_8));
        } catch (FileNotFoundException unused) {
            return null;
        }
    }
}
