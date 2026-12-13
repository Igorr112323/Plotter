package com.example.xie.workbench;

import android.content.Context;
import android.util.AtomicFile;
import androidx.autofill.HintConstants;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.json.JSONObject;

/* compiled from: LoginPreferences.kt */
@Metadata(m443d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007B\u0011\b\u0016\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\u0006\u0010\nJ\b\u0010\u000b\u001a\u00020\fH\u0016J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\fH\u0016J\u0010\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, m444d2 = {"Lcom/example/xie/workbench/DeviceLoginPreferences;", "Lcom/example/xie/workbench/LoginPreferencesRepository;", "file", "Ljava/io/File;", "cipher", "Lcom/example/xie/workbench/LoginSecretCipher;", "<init>", "(Ljava/io/File;Lcom/example/xie/workbench/LoginSecretCipher;)V", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "load", "Lcom/example/xie/workbench/RememberedLogin;", "save", "", "value", "writeAtomic", "json", "Lorg/json/JSONObject;", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class DeviceLoginPreferences implements LoginPreferencesRepository {
    public static final int $stable = 8;
    private final LoginSecretCipher cipher;
    private final File file;

    public DeviceLoginPreferences(File file, LoginSecretCipher cipher) {
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(cipher, "cipher");
        this.file = file;
        this.cipher = cipher;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DeviceLoginPreferences(Context context) {
        this(new File(context.getNoBackupFilesDir(), "remembered-login-v1.json"), new KeystoreLoginCipher(null, 1, null));
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.example.xie.workbench.LoginPreferencesRepository
    /* renamed from: load */
    public synchronized RememberedLogin getValue() {
        JSONObject jSONObject;
        boolean optBoolean;
        boolean optBoolean2;
        String str;
        String str2;
        try {
            try {
                byte[] readFully = new AtomicFile(this.file).readFully();
                if (readFully.length > 32768) {
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
                Intrinsics.checkNotNull(readFully);
                jSONObject = new JSONObject(new String(readFully, Charsets.UTF_8));
                if (jSONObject.getInt("version") != 1) {
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
                optBoolean = jSONObject.optBoolean("rememberUsername");
                optBoolean2 = jSONObject.optBoolean("rememberPassword");
                String optString = jSONObject.optString("credentials");
                str = "";
                str2 = "";
                Intrinsics.checkNotNull(optString);
                if (optString.length() > 0 && optBoolean) {
                    byte[] decrypt = this.cipher.decrypt(optString);
                    try {
                        JSONObject jSONObject2 = new JSONObject(new String(decrypt, Charsets.UTF_8));
                        str = jSONObject2.optString(HintConstants.AUTOFILL_HINT_USERNAME);
                        Intrinsics.checkNotNullExpressionValue(str, "optString(...)");
                        if (optBoolean2) {
                            String optString2 = jSONObject2.optString(HintConstants.AUTOFILL_HINT_PASSWORD);
                            Intrinsics.checkNotNullExpressionValue(optString2, "optString(...)");
                            str2 = optString2;
                        }
                        ArraysKt.fill$default(decrypt, (byte) 0, 0, 0, 6, (Object) null);
                    } catch (Throwable th) {
                        ArraysKt.fill$default(decrypt, (byte) 0, 0, 0, 6, (Object) null);
                        throw th;
                    }
                }
            } catch (FileNotFoundException unused) {
                return new RememberedLogin(null, null, false, false, false, 31, null);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return new RememberedLogin(str, str2, optBoolean, optBoolean2, jSONObject.optBoolean("autoLogin")).sanitized();
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x004d, code lost:
    
        if (r10.getPassword().length() > 0) goto L8;
     */
    @Override // com.example.xie.workbench.LoginPreferencesRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized void save(com.example.xie.workbench.RememberedLogin r10) {
        /*
            r9 = this;
            monitor-enter(r9)
            java.lang.String r0 = "value"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)     // Catch: java.lang.Throwable -> Lb4
            com.example.xie.workbench.RememberedLogin r10 = r10.sanitized()     // Catch: java.lang.Throwable -> Lb4
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Throwable -> Lb4
            r0.<init>()     // Catch: java.lang.Throwable -> Lb4
            java.lang.String r1 = "version"
            r2 = 1
            org.json.JSONObject r0 = r0.put(r1, r2)     // Catch: java.lang.Throwable -> Lb4
            java.lang.String r1 = "rememberUsername"
            boolean r2 = r10.getRememberUsername()     // Catch: java.lang.Throwable -> Lb4
            org.json.JSONObject r0 = r0.put(r1, r2)     // Catch: java.lang.Throwable -> Lb4
            java.lang.String r1 = "rememberPassword"
            boolean r2 = r10.getRememberPassword()     // Catch: java.lang.Throwable -> Lb4
            org.json.JSONObject r0 = r0.put(r1, r2)     // Catch: java.lang.Throwable -> Lb4
            java.lang.String r1 = "autoLogin"
            boolean r2 = r10.getAutoLogin()     // Catch: java.lang.Throwable -> Lb4
            org.json.JSONObject r1 = r0.put(r1, r2)     // Catch: java.lang.Throwable -> Lb4
            java.lang.String r0 = r10.getUsername()     // Catch: java.lang.Throwable -> Lb4
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0     // Catch: java.lang.Throwable -> Lb4
            int r0 = r0.length()     // Catch: java.lang.Throwable -> Lb4
            if (r0 <= 0) goto L43
            goto L4f
        L43:
            java.lang.String r0 = r10.getPassword()     // Catch: java.lang.Throwable -> Lb4
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0     // Catch: java.lang.Throwable -> Lb4
            int r0 = r0.length()     // Catch: java.lang.Throwable -> Lb4
            if (r0 <= 0) goto Lac
        L4f:
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Throwable -> Lb4
            r0.<init>()     // Catch: java.lang.Throwable -> Lb4
            java.lang.String r2 = "username"
            java.lang.String r3 = r10.getUsername()     // Catch: java.lang.Throwable -> Lb4
            org.json.JSONObject r0 = r0.put(r2, r3)     // Catch: java.lang.Throwable -> Lb4
            java.lang.String r2 = "password"
            java.lang.String r3 = r10.getPassword()     // Catch: java.lang.Throwable -> Lb4
            org.json.JSONObject r0 = r0.put(r2, r3)     // Catch: java.lang.Throwable -> Lb4
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> Lb4
            java.lang.String r2 = "toString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)     // Catch: java.lang.Throwable -> Lb4
            java.nio.charset.Charset r2 = kotlin.text.Charsets.UTF_8     // Catch: java.lang.Throwable -> Lb4
            byte[] r3 = r0.getBytes(r2)     // Catch: java.lang.Throwable -> Lb4
            java.lang.String r0 = "getBytes(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)     // Catch: java.lang.Throwable -> Lb4
            java.lang.String r0 = "credentials"
            com.example.xie.workbench.LoginSecretCipher r2 = r9.cipher     // Catch: java.lang.Throwable -> L92 java.lang.Exception -> L95
            java.lang.String r2 = r2.encrypt(r3)     // Catch: java.lang.Throwable -> L92 java.lang.Exception -> L95
            r1.put(r0, r2)     // Catch: java.lang.Throwable -> L92 java.lang.Exception -> L95
            r7 = 6
            r8 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            kotlin.collections.ArraysKt.fill$default(r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> Lb4
            goto Lac
        L92:
            r0 = move-exception
            r10 = r0
            goto La3
        L95:
            r0 = move-exception
            boolean r10 = r10.getRememberPassword()     // Catch: java.lang.Throwable -> L92
            if (r10 != 0) goto La2
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)     // Catch: java.lang.Throwable -> L92
            r9.writeAtomic(r1)     // Catch: java.lang.Throwable -> L92
        La2:
            throw r0     // Catch: java.lang.Throwable -> L92
        La3:
            r7 = 6
            r8 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            kotlin.collections.ArraysKt.fill$default(r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> Lb4
            throw r10     // Catch: java.lang.Throwable -> Lb4
        Lac:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)     // Catch: java.lang.Throwable -> Lb4
            r9.writeAtomic(r1)     // Catch: java.lang.Throwable -> Lb4
            monitor-exit(r9)
            return
        Lb4:
            r0 = move-exception
            r10 = r0
            monitor-exit(r9)     // Catch: java.lang.Throwable -> Lb4
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.DeviceLoginPreferences.save(com.example.xie.workbench.RememberedLogin):void");
    }

    private final void writeAtomic(JSONObject json) {
        File parentFile = this.file.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        AtomicFile atomicFile = new AtomicFile(this.file);
        FileOutputStream startWrite = atomicFile.startWrite();
        try {
            String jSONObject = json.toString();
            Intrinsics.checkNotNullExpressionValue(jSONObject, "toString(...)");
            byte[] bytes = jSONObject.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            startWrite.write(bytes);
            atomicFile.finishWrite(startWrite);
        } catch (Exception e) {
            atomicFile.failWrite(startWrite);
            throw e;
        }
    }
}
