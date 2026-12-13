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
import java.time.Instant;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.json.JSONObject;

/* compiled from: PdfPickerSessionStore.kt */
@Metadata(m443d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007B\u0011\b\u0016\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\u0006\u0010\nJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011J\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0013\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0013\u001a\u00020\rJ\n\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, m444d2 = {"Lcom/example/xie/workbench/auth/PdfPickerSessionStore;", "", "file", "Ljava/io/File;", "cipher", "Lcom/example/xie/workbench/LoginSecretCipher;", "<init>", "(Ljava/io/File;Lcom/example/xie/workbench/LoginSecretCipher;)V", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "Landroid/util/AtomicFile;", "save", "", Scopes.PROFILE, "Lcom/example/xie/workbench/auth/ServerProfile;", "session", "Lcom/example/xie/workbench/auth/AuthSession;", "load", "reference", "discard", "", "read", "Lorg/json/JSONObject;", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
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
        String uuid;
        Intrinsics.checkNotNullParameter(profile, "profile");
        Intrinsics.checkNotNullParameter(session, "session");
        uuid = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(uuid, "toString(...)");
        String jSONObject = new JSONObject().put("reference", uuid).put("server", profile.getUrl()).put("pin", profile.getTlsCertificateSha256()).put(HintConstants.AUTOFILL_HINT_USERNAME, session.getUsername()).put("name", session.getDisplayName()).put("token", session.getToken()).put("expires", session.getExpires().toString()).toString();
        Intrinsics.checkNotNullExpressionValue(jSONObject, "toString(...)");
        byte[] bytes = jSONObject.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        try {
            String encrypt = this.cipher.encrypt(bytes);
            ArraysKt.fill$default(bytes, (byte) 0, 0, 0, 6, (Object) null);
            String jSONObject2 = new JSONObject().put("reference", uuid).put("encrypted", encrypt).toString();
            Intrinsics.checkNotNullExpressionValue(jSONObject2, "toString(...)");
            byte[] bytes2 = jSONObject2.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
            FileOutputStream startWrite = this.file.startWrite();
            try {
                startWrite.write(bytes2);
                this.file.finishWrite(startWrite);
            } catch (Exception e) {
                this.file.failWrite(startWrite);
                throw e;
            }
        } catch (Throwable th) {
            ArraysKt.fill$default(bytes, (byte) 0, 0, 0, 6, (Object) null);
            throw th;
        }
        return uuid;
    }

    public final synchronized AuthSession load(String reference, ServerProfile profile) {
        Intrinsics.checkNotNullParameter(reference, "reference");
        Intrinsics.checkNotNullParameter(profile, "profile");
        JSONObject read = read();
        if (read == null) {
            return null;
        }
        if (!Intrinsics.areEqual(read.optString("reference"), reference)) {
            return null;
        }
        LoginSecretCipher loginSecretCipher = this.cipher;
        String string = read.getString("encrypted");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        byte[] decrypt = loginSecretCipher.decrypt(string);
        try {
            JSONObject jSONObject = new JSONObject(new String(decrypt, Charsets.UTF_8));
            if (Intrinsics.areEqual(jSONObject.getString("reference"), reference) && Intrinsics.areEqual(jSONObject.getString("server"), profile.getUrl()) && Intrinsics.areEqual(jSONObject.getString("pin"), profile.getTlsCertificateSha256())) {
                Instant parse = Instant.parse(jSONObject.getString("expires"));
                if (parse.compareTo(Instant.now()) <= 0) {
                    return null;
                }
                String string2 = jSONObject.getString(HintConstants.AUTOFILL_HINT_USERNAME);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                String string3 = jSONObject.getString("name");
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                String string4 = jSONObject.getString("token");
                Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                Intrinsics.checkNotNull(parse);
                AuthSession authSession = new AuthSession(string2, string3, string4, parse, false, "", false, null, null, false, 960, null);
                ArraysKt.fill$default(decrypt, (byte) 0, 0, 0, 6, (Object) null);
                return authSession;
            }
            ArraysKt.fill$default(decrypt, (byte) 0, 0, 0, 6, (Object) null);
            return null;
        } finally {
            ArraysKt.fill$default(decrypt, (byte) 0, 0, 0, 6, (Object) null);
        }
    }

    public final synchronized void discard(String reference) {
        Intrinsics.checkNotNullParameter(reference, "reference");
        JSONObject read = read();
        if (Intrinsics.areEqual(read != null ? read.optString("reference") : null, reference)) {
            this.file.delete();
        }
    }

    private final JSONObject read() {
        try {
            byte[] readFully = this.file.readFully();
            Intrinsics.checkNotNullExpressionValue(readFully, "readFully(...)");
            return new JSONObject(new String(readFully, Charsets.UTF_8));
        } catch (FileNotFoundException unused) {
            return null;
        }
    }
}
