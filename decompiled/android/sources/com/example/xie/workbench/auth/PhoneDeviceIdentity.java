package com.example.xie.workbench.auth;

import android.content.Context;
import android.security.keystore.KeyGenParameterSpec;
import android.util.AtomicFile;
import androidx.autofill.HintConstants;
import java.io.File;
import java.io.FileOutputStream;
import java.security.InvalidKeyException;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECGenParameterSpec;
import java.util.Base64;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: PhoneDeviceIdentity.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0001\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J(\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u000fH\u0016J\u0010\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u000fH\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\b\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\u000e\u001a\n \u0010*\u0004\u0018\u00010\u000f0\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0012¨\u0006\u001d"}, m444d2 = {"Lcom/example/xie/workbench/auth/PhoneDeviceIdentity;", "Lcom/example/xie/workbench/auth/DeviceProof;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "marker", "Landroid/util/AtomicFile;", "entry", "Ljava/security/KeyStore$PrivateKeyEntry;", "getEntry", "()Ljava/security/KeyStore$PrivateKeyEntry;", "entry$delegate", "Lkotlin/Lazy;", "publicKeyBase64", "", "kotlin.jvm.PlatformType", "getPublicKeyBase64", "()Ljava/lang/String;", "deviceId", "getDeviceId", "sign", "challengeId", "nonce", HintConstants.AUTOFILL_HINT_USERNAME, "appVersion", "signRequest", "canonical", "Companion", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final class PhoneDeviceIdentity implements DeviceProof {
    private static final String ALIAS = "jinggan-phone-device-p256-v1";

    /* JADX INFO: renamed from: entry$delegate, reason: from kotlin metadata */
    private final Lazy entry;
    private final AtomicFile marker;
    public static final int $stable = 8;
    private static final Object keyLock = new Object();

    public PhoneDeviceIdentity(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.marker = new AtomicFile(new File(context.getNoBackupFilesDir(), "phone-device-public-id.txt"));
        this.entry = LazyKt.lazy(new Function0() { // from class: com.example.xie.workbench.auth.PhoneDeviceIdentity$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PhoneDeviceIdentity.entry_delegate$lambda$5(this.f$0);
            }
        });
    }

    static final KeyStore.PrivateKeyEntry entry_delegate$lambda$5(PhoneDeviceIdentity phoneDeviceIdentity) {
        KeyStore.PrivateKeyEntry privateKeyEntry;
        synchronized (keyLock) {
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);
            if (!keyStore.containsAlias(ALIAS)) {
                if (phoneDeviceIdentity.marker.getBaseFile().exists()) {
                    throw new IllegalStateException("手机设备密钥丢失，不能自动替换授权身份，请联系管理员".toString());
                }
                KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("EC", "AndroidKeyStore");
                keyPairGenerator.initialize(new KeyGenParameterSpec.Builder(ALIAS, 12).setAlgorithmParameterSpec(new ECGenParameterSpec("secp256r1")).setDigests("SHA-256").build());
                keyPairGenerator.generateKeyPair();
            }
            KeyStore.Entry entry = keyStore.getEntry(ALIAS, null);
            Intrinsics.checkNotNull(entry, "null cannot be cast to non-null type java.security.KeyStore.PrivateKeyEntry");
            privateKeyEntry = (KeyStore.PrivateKeyEntry) entry;
            DeviceProofEncoding deviceProofEncoding = DeviceProofEncoding.INSTANCE;
            DeviceProofEncoding deviceProofEncoding2 = DeviceProofEncoding.INSTANCE;
            PublicKey publicKey = privateKeyEntry.getCertificate().getPublicKey();
            Intrinsics.checkNotNull(publicKey, "null cannot be cast to non-null type java.security.interfaces.ECPublicKey");
            String strHash = deviceProofEncoding.hash(deviceProofEncoding2.publicBytes((ECPublicKey) publicKey));
            if (phoneDeviceIdentity.marker.getBaseFile().exists()) {
                byte[] fully = phoneDeviceIdentity.marker.readFully();
                Intrinsics.checkNotNullExpressionValue(fully, "readFully(...)");
                if (!Intrinsics.areEqual(new String(fully, Charsets.US_ASCII), strHash)) {
                    throw new IllegalStateException("手机设备公钥与已登记身份不一致".toString());
                }
            } else {
                FileOutputStream fileOutputStreamStartWrite = phoneDeviceIdentity.marker.startWrite();
                try {
                    byte[] bytes = strHash.getBytes(Charsets.US_ASCII);
                    Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                    fileOutputStreamStartWrite.write(bytes);
                    fileOutputStreamStartWrite.getFD().sync();
                    phoneDeviceIdentity.marker.finishWrite(fileOutputStreamStartWrite);
                } catch (Exception e) {
                    phoneDeviceIdentity.marker.failWrite(fileOutputStreamStartWrite);
                    throw e;
                }
            }
        }
        return privateKeyEntry;
    }

    private final KeyStore.PrivateKeyEntry getEntry() {
        return (KeyStore.PrivateKeyEntry) this.entry.getValue();
    }

    @Override // com.example.xie.workbench.auth.DeviceProof
    public String getPublicKeyBase64() {
        Base64.Encoder encoder = Base64.getEncoder();
        DeviceProofEncoding deviceProofEncoding = DeviceProofEncoding.INSTANCE;
        PublicKey publicKey = getEntry().getCertificate().getPublicKey();
        Intrinsics.checkNotNull(publicKey, "null cannot be cast to non-null type java.security.interfaces.ECPublicKey");
        return encoder.encodeToString(deviceProofEncoding.publicBytes((ECPublicKey) publicKey));
    }

    @Override // com.example.xie.workbench.auth.DeviceProof
    public String getDeviceId() {
        DeviceProofEncoding deviceProofEncoding = DeviceProofEncoding.INSTANCE;
        byte[] bArrDecode = Base64.getDecoder().decode(getPublicKeyBase64());
        Intrinsics.checkNotNullExpressionValue(bArrDecode, "decode(...)");
        String strHash = deviceProofEncoding.hash(bArrDecode);
        Locale ROOT = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
        String lowerCase = strHash.toLowerCase(ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    @Override // com.example.xie.workbench.auth.DeviceProof
    public String sign(String challengeId, String nonce, String username, String appVersion) throws NoSuchAlgorithmException, SignatureException, InvalidKeyException {
        Intrinsics.checkNotNullParameter(challengeId, "challengeId");
        Intrinsics.checkNotNullParameter(nonce, "nonce");
        Intrinsics.checkNotNullParameter(username, "username");
        Intrinsics.checkNotNullParameter(appVersion, "appVersion");
        Signature signature = Signature.getInstance("SHA256withECDSA");
        signature.initSign(getEntry().getPrivateKey());
        signature.update(DeviceProofEncoding.INSTANCE.canonical(challengeId, nonce, username, getDeviceId(), appVersion));
        byte[] bArrSign = signature.sign();
        Base64.Encoder encoder = Base64.getEncoder();
        DeviceProofEncoding deviceProofEncoding = DeviceProofEncoding.INSTANCE;
        Intrinsics.checkNotNull(bArrSign);
        String strEncodeToString = encoder.encodeToString(deviceProofEncoding.derToP1363(bArrSign));
        Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(...)");
        return strEncodeToString;
    }

    @Override // com.example.xie.workbench.auth.DeviceProof
    public String signRequest(String canonical) throws NoSuchAlgorithmException, SignatureException, InvalidKeyException {
        Intrinsics.checkNotNullParameter(canonical, "canonical");
        Signature signature = Signature.getInstance("SHA256withECDSA");
        signature.initSign(getEntry().getPrivateKey());
        byte[] bytes = canonical.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        signature.update(bytes);
        byte[] bArrSign = signature.sign();
        Base64.Encoder encoder = Base64.getEncoder();
        DeviceProofEncoding deviceProofEncoding = DeviceProofEncoding.INSTANCE;
        Intrinsics.checkNotNull(bArrSign);
        String strEncodeToString = encoder.encodeToString(deviceProofEncoding.derToP1363(bArrSign));
        Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(...)");
        return strEncodeToString;
    }
}
