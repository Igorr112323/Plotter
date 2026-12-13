package com.example.xie.workbench;

import android.security.keystore.KeyGenParameterSpec;
import java.security.Key;
import java.security.KeyStore;
import java.util.Base64;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: LoginPreferences.kt */
@Metadata(m443d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0002J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0010\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0003H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, m444d2 = {"Lcom/example/xie/workbench/KeystoreLoginCipher;", "Lcom/example/xie/workbench/LoginSecretCipher;", "alias", "", "<init>", "(Ljava/lang/String;)V", "key", "Ljavax/crypto/SecretKey;", "create", "", "encrypt", "plainText", "", "decrypt", "encoded", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class KeystoreLoginCipher implements LoginSecretCipher {
    public static final int $stable = 0;
    private final String alias;

    /* JADX WARN: Multi-variable type inference failed */
    public KeystoreLoginCipher() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public KeystoreLoginCipher(String alias) {
        Intrinsics.checkNotNullParameter(alias, "alias");
        this.alias = alias;
    }

    public /* synthetic */ KeystoreLoginCipher(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "jinggan.remembered-login.v1" : str);
    }

    private final SecretKey key(boolean create) {
        KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
        keyStore.load(null);
        Key key = keyStore.getKey(this.alias, null);
        SecretKey secretKey = key instanceof SecretKey ? (SecretKey) key : null;
        if (secretKey != null) {
            return secretKey;
        }
        if (create) {
            KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", "AndroidKeyStore");
            keyGenerator.init(new KeyGenParameterSpec.Builder(this.alias, 3).setKeySize(256).setBlockModes("GCM").setEncryptionPaddings("NoPadding").setRandomizedEncryptionRequired(true).build());
            SecretKey generateKey = keyGenerator.generateKey();
            Intrinsics.checkNotNullExpressionValue(generateKey, "generateKey(...)");
            return generateKey;
        }
        throw new IllegalStateException("Remembered login key is unavailable".toString());
    }

    @Override // com.example.xie.workbench.LoginSecretCipher
    public String encrypt(byte[] plainText) {
        Intrinsics.checkNotNullParameter(plainText, "plainText");
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(1, key(true));
        byte[] doFinal = cipher.doFinal(plainText);
        return Base64.getEncoder().encodeToString(cipher.getIV()) + "." + Base64.getEncoder().encodeToString(doFinal);
    }

    @Override // com.example.xie.workbench.LoginSecretCipher
    public byte[] decrypt(String encoded) {
        Intrinsics.checkNotNullParameter(encoded, "encoded");
        List split$default = StringsKt.split$default((CharSequence) encoded, new char[]{'.'}, false, 0, 6, (Object) null);
        if (split$default.size() != 2) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        byte[] decode = Base64.getDecoder().decode((String) split$default.get(0));
        if (decode.length != 12) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(2, key(false), new GCMParameterSpec(128, decode));
        byte[] doFinal = cipher.doFinal(Base64.getDecoder().decode((String) split$default.get(1)));
        Intrinsics.checkNotNullExpressionValue(doFinal, "doFinal(...)");
        return doFinal;
    }
}
