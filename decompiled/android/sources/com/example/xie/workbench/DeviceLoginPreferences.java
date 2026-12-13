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

/* JADX INFO: compiled from: LoginPreferences.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007B\u0011\b\u0016\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\u0006\u0010\nJ\b\u0010\u000b\u001a\u00020\fH\u0016J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\fH\u0016J\u0010\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, m444d2 = {"Lcom/example/xie/workbench/DeviceLoginPreferences;", "Lcom/example/xie/workbench/LoginPreferencesRepository;", "file", "Ljava/io/File;", "cipher", "Lcom/example/xie/workbench/LoginSecretCipher;", "<init>", "(Ljava/io/File;Lcom/example/xie/workbench/LoginSecretCipher;)V", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "load", "Lcom/example/xie/workbench/RememberedLogin;", "save", "", "value", "writeAtomic", "json", "Lorg/json/JSONObject;", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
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
    /* JADX INFO: renamed from: load */
    public synchronized RememberedLogin getValue() {
        JSONObject jSONObject;
        boolean zOptBoolean;
        boolean zOptBoolean2;
        String strOptString;
        String str;
        try {
            try {
                byte[] fully = new AtomicFile(this.file).readFully();
                if (fully.length > 32768) {
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
                Intrinsics.checkNotNull(fully);
                jSONObject = new JSONObject(new String(fully, Charsets.UTF_8));
                if (jSONObject.getInt("version") != 1) {
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
                zOptBoolean = jSONObject.optBoolean("rememberUsername");
                zOptBoolean2 = jSONObject.optBoolean("rememberPassword");
                String strOptString2 = jSONObject.optString("credentials");
                strOptString = "";
                str = "";
                Intrinsics.checkNotNull(strOptString2);
                if (strOptString2.length() > 0 && zOptBoolean) {
                    byte[] bArrDecrypt = this.cipher.decrypt(strOptString2);
                    try {
                        JSONObject jSONObject2 = new JSONObject(new String(bArrDecrypt, Charsets.UTF_8));
                        strOptString = jSONObject2.optString(HintConstants.AUTOFILL_HINT_USERNAME);
                        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                        if (zOptBoolean2) {
                            String strOptString3 = jSONObject2.optString(HintConstants.AUTOFILL_HINT_PASSWORD);
                            Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                            str = strOptString3;
                        }
                        ArraysKt.fill$default(bArrDecrypt, (byte) 0, 0, 0, 6, (Object) null);
                    } catch (Throwable th) {
                        ArraysKt.fill$default(bArrDecrypt, (byte) 0, 0, 0, 6, (Object) null);
                        throw th;
                    }
                }
            } catch (FileNotFoundException unused) {
                return new RememberedLogin(null, null, false, false, false, 31, null);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return new RememberedLogin(strOptString, str, zOptBoolean, zOptBoolean2, jSONObject.optBoolean("autoLogin")).sanitized();
    }

    @Override // com.example.xie.workbench.LoginPreferencesRepository
    public synchronized void save(RememberedLogin value) {
        Intrinsics.checkNotNullParameter(value, "value");
        RememberedLogin rememberedLoginSanitized = value.sanitized();
        JSONObject jSONObjectPut = new JSONObject().put("version", 1).put("rememberUsername", rememberedLoginSanitized.getRememberUsername()).put("rememberPassword", rememberedLoginSanitized.getRememberPassword()).put("autoLogin", rememberedLoginSanitized.getAutoLogin());
        if (rememberedLoginSanitized.getUsername().length() > 0 || rememberedLoginSanitized.getPassword().length() > 0) {
            String string = new JSONObject().put(HintConstants.AUTOFILL_HINT_USERNAME, rememberedLoginSanitized.getUsername()).put(HintConstants.AUTOFILL_HINT_PASSWORD, rememberedLoginSanitized.getPassword()).toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            byte[] bytes = string.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            try {
                try {
                    jSONObjectPut.put("credentials", this.cipher.encrypt(bytes));
                    ArraysKt.fill$default(bytes, (byte) 0, 0, 0, 6, (Object) null);
                } catch (Exception e) {
                    if (!rememberedLoginSanitized.getRememberPassword()) {
                        Intrinsics.checkNotNull(jSONObjectPut);
                        writeAtomic(jSONObjectPut);
                    }
                    throw e;
                }
            } catch (Throwable th) {
                ArraysKt.fill$default(bytes, (byte) 0, 0, 0, 6, (Object) null);
                throw th;
            }
        }
        Intrinsics.checkNotNull(jSONObjectPut);
        writeAtomic(jSONObjectPut);
    }

    private final void writeAtomic(JSONObject json) throws Exception {
        File parentFile = this.file.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        AtomicFile atomicFile = new AtomicFile(this.file);
        FileOutputStream fileOutputStreamStartWrite = atomicFile.startWrite();
        try {
            String string = json.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            byte[] bytes = string.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            fileOutputStreamStartWrite.write(bytes);
            atomicFile.finishWrite(fileOutputStreamStartWrite);
        } catch (Exception e) {
            atomicFile.failWrite(fileOutputStreamStartWrite);
            throw e;
        }
    }
}
