package com.example.xie.workbench.auth;

import androidx.autofill.HintConstants;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.interfaces.ECPublicKey;
import java.util.Arrays;
import java.util.Base64;
import java.util.Locale;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.UByte;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ByteCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: PhoneDeviceIdentity.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH\u0002J.\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\rJ\u000e\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0005J\u000e\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u0005¨\u0006\u0016"}, m444d2 = {"Lcom/example/xie/workbench/auth/DeviceProofEncoding;", "", "<init>", "()V", "publicBytes", "", "key", "Ljava/security/interfaces/ECPublicKey;", "coordinate", "value", "Ljava/math/BigInteger;", "canonical", "challengeId", "", "nonce", HintConstants.AUTOFILL_HINT_USERNAME, "deviceId", "version", "derToP1363", "der", "hash", "bytes", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final class DeviceProofEncoding {
    public static final int $stable = 0;
    public static final DeviceProofEncoding INSTANCE = new DeviceProofEncoding();

    private DeviceProofEncoding() {
    }

    public final byte[] publicBytes(ECPublicKey key) {
        Intrinsics.checkNotNullParameter(key, "key");
        BigInteger affineX = key.getW().getAffineX();
        Intrinsics.checkNotNullExpressionValue(affineX, "getAffineX(...)");
        byte[] bArrPlus = ArraysKt.plus(new byte[]{4}, coordinate(affineX));
        BigInteger affineY = key.getW().getAffineY();
        Intrinsics.checkNotNullExpressionValue(affineY, "getAffineY(...)");
        return ArraysKt.plus(bArrPlus, coordinate(affineY));
    }

    private final byte[] coordinate(BigInteger value) {
        if (value.signum() < 0 || value.bitLength() > 256) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        byte[] byteArray = value.toByteArray();
        if (byteArray.length == 33 && byteArray[0] == 0) {
            Intrinsics.checkNotNull(byteArray);
            byteArray = ArraysKt.copyOfRange(byteArray, 1, 33);
        }
        byte[] bArr = new byte[32 - byteArray.length];
        Intrinsics.checkNotNull(byteArray);
        return ArraysKt.plus(bArr, byteArray);
    }

    public final byte[] canonical(String challengeId, String nonce, String username, String deviceId, String version) {
        Intrinsics.checkNotNullParameter(challengeId, "challengeId");
        Intrinsics.checkNotNullParameter(nonce, "nonce");
        Intrinsics.checkNotNullParameter(username, "username");
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        Intrinsics.checkNotNullParameter(version, "version");
        if (!new Regex("[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}").matches(challengeId)) {
            throw new IllegalArgumentException("设备挑战编号无效".toString());
        }
        if (Base64.getDecoder().decode(nonce).length == 32) {
            String str = username;
            if (!StringsKt.contains$default((CharSequence) str, '\n', false, 2, (Object) null) && !StringsKt.contains$default((CharSequence) str, '\r', false, 2, (Object) null)) {
                String string = UUID.fromString(challengeId).toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                String strReplace$default = StringsKt.replace$default(string, "-", "", false, 4, (Object) null);
                String string2 = StringsKt.trim((CharSequence) username).toString();
                Locale ROOT = Locale.ROOT;
                Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
                String upperCase = string2.toUpperCase(ROOT);
                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                Locale ROOT2 = Locale.ROOT;
                Intrinsics.checkNotNullExpressionValue(ROOT2, "ROOT");
                String upperCase2 = deviceId.toUpperCase(ROOT2);
                Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
                byte[] bytes = ("BtWriter.DeviceProof.v1\n" + strReplace$default + "\n" + nonce + "\n" + upperCase + "\n" + upperCase2 + "\n" + StringsKt.trim((CharSequence) version).toString()).getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                return bytes;
            }
        }
        throw new IllegalArgumentException("Failed requirement.".toString());
    }

    public final byte[] derToP1363(byte[] der) {
        Intrinsics.checkNotNullParameter(der, "der");
        Ref.IntRef intRef = new Ref.IntRef();
        if (derToP1363$byte(intRef, der) != 48) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (derToP1363$byte(intRef, der) != der.length - 2) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        byte[] bArrDerToP1363$integer = derToP1363$integer(intRef, der);
        byte[] bArrDerToP1363$integer2 = derToP1363$integer(intRef, der);
        if (intRef.element == der.length) {
            return ArraysKt.plus(bArrDerToP1363$integer, bArrDerToP1363$integer2);
        }
        throw new IllegalArgumentException("Failed requirement.".toString());
    }

    private static final int derToP1363$byte(Ref.IntRef intRef, byte[] bArr) {
        if (intRef.element >= bArr.length) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        int i = intRef.element;
        intRef.element = i + 1;
        return bArr[i] & UByte.MAX_VALUE;
    }

    private static final byte[] derToP1363$integer(Ref.IntRef intRef, byte[] bArr) {
        if (derToP1363$byte(intRef, bArr) != 2) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        int iDerToP1363$byte = derToP1363$byte(intRef, bArr);
        if (1 > iDerToP1363$byte || iDerToP1363$byte >= 34 || intRef.element + iDerToP1363$byte > bArr.length) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        byte[] bArrCopyOfRange = ArraysKt.copyOfRange(bArr, intRef.element, intRef.element + iDerToP1363$byte);
        intRef.element += iDerToP1363$byte;
        byte b = bArrCopyOfRange[0];
        if ((b & ByteCompanionObject.MIN_VALUE) != 0) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (bArrCopyOfRange.length > 1 && b == 0) {
            bArrCopyOfRange = ArraysKt.copyOfRange(bArrCopyOfRange, 1, bArrCopyOfRange.length);
        }
        if (bArrCopyOfRange.length <= 32) {
            return ArraysKt.plus(new byte[32 - bArrCopyOfRange.length], bArrCopyOfRange);
        }
        throw new IllegalArgumentException("Failed requirement.".toString());
    }

    static final CharSequence hash$lambda$2(byte b) {
        String str = String.format("%02X", Arrays.copyOf(new Object[]{Byte.valueOf(b)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public final String hash(byte[] bytes) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(bytes);
        Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
        return ArraysKt.joinToString$default(bArrDigest, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.example.xie.workbench.auth.DeviceProofEncoding$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DeviceProofEncoding.hash$lambda$2(((Byte) obj).byteValue());
            }
        }, 30, (Object) null);
    }
}
