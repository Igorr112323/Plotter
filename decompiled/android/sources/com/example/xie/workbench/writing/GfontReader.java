package com.example.xie.workbench.writing;

import java.io.DataInputStream;
import java.nio.ByteBuffer;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.internal.ProgressionUtilKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

/* compiled from: GfontReader.kt */
@Metadata(m443d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00052\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fJ\u0010\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\tH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, m444d2 = {"Lcom/example/xie/workbench/writing/GfontReader;", "", "<init>", "()V", "BUNDLED_NAME", "", "read", "Lcom/example/xie/workbench/writing/GfontData;", "bytes", "", "fallbackName", "cancelCheck", "Lkotlin/Function0;", "", "decrypt", "encrypted", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class GfontReader {
    public static final int $stable = 0;
    public static final String BUNDLED_NAME = "blood8-2（blood8）";
    public static final GfontReader INSTANCE = new GfontReader();

    private GfontReader() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GfontData read$default(GfontReader gfontReader, byte[] bArr, String str, Function0 function0, int i, Object obj) {
        if ((i & 2) != 0) {
            str = "blood8-2（blood8）";
        }
        if ((i & 4) != 0) {
            function0 = GfontReader$read$1.INSTANCE;
        }
        return gfontReader.read(bArr, str, function0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:99:0x04b3, code lost:
    
        throw new java.lang.IllegalArgumentException("GFONT包含无效坐标".toString());
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v48, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r12v49, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r30v0, types: [T, java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v16, types: [kotlin.Pair] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.example.xie.workbench.writing.GfontData read(byte[] r29, java.lang.String r30, kotlin.jvm.functions.Function0<kotlin.Unit> r31) {
        /*
            Method dump skipped, instructions count: 1349
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.writing.GfontReader.read(byte[], java.lang.String, kotlin.jvm.functions.Function0):com.example.xie.workbench.writing.GfontData");
    }

    static /* synthetic */ void read$metadata$default(Ref.ObjectRef objectRef, Ref.ObjectRef objectRef2, Ref.FloatRef floatRef, DataInputStream dataInputStream, boolean z, boolean z2, int i, Object obj) {
        if ((i & 32) != 0) {
            z2 = false;
        }
        read$metadata(objectRef, objectRef2, floatRef, dataInputStream, z, z2);
    }

    /* JADX WARN: Type inference failed for: r1v12, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v4, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v1, types: [T, java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v5, types: [T, java.lang.String] */
    private static final void read$metadata(Ref.ObjectRef<String> objectRef, Ref.ObjectRef<String> objectRef2, Ref.FloatRef floatRef, DataInputStream dataInputStream, boolean z, boolean z2) {
        if (z) {
            String readUTF = dataInputStream.readUTF();
            Intrinsics.checkNotNullExpressionValue(readUTF, "readUTF(...)");
            objectRef.element = StringsKt.trim((CharSequence) readUTF).toString();
            if (z2) {
                String readUTF2 = dataInputStream.readUTF();
                Intrinsics.checkNotNullExpressionValue(readUTF2, "readUTF(...)");
                objectRef2.element = StringsKt.trim((CharSequence) readUTF2).toString();
            }
            floatRef.element = dataInputStream.readInt();
            return;
        }
        dataInputStream.readUTF();
        dataInputStream.readInt();
        ?? readUTF3 = dataInputStream.readUTF();
        Intrinsics.checkNotNullExpressionValue(readUTF3, "readUTF(...)");
        objectRef.element = readUTF3;
        String readUTF4 = dataInputStream.readUTF();
        Intrinsics.checkNotNullExpressionValue(readUTF4, "readUTF(...)");
        objectRef2.element = StringsKt.trim((CharSequence) readUTF4).toString();
        dataInputStream.readUTF();
        floatRef.element = dataInputStream.readInt();
    }

    private static final String read$readString(DataInputStream dataInputStream) {
        int readInt = dataInputStream.readInt();
        if (readInt < 0 || readInt > dataInputStream.available()) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        byte[] bArr = new byte[readInt];
        dataInputStream.readFully(bArr);
        return new String(bArr, Charsets.UTF_8);
    }

    static final CharSequence read$lambda$18(byte b) {
        String format = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b)}, 1));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        return format;
    }

    private final byte[] decrypt(byte[] encrypted) {
        int length = encrypted.length;
        byte[] bArr = new byte[length];
        byte[] bArr2 = new byte[8];
        byte[] bArr3 = new byte[8];
        ByteBuffer wrap = ByteBuffer.wrap(new byte[]{1, 9, 8, 9, 0, 8, 2, 6, 1, 9, 9, 2, 0, 8, 2, 8});
        int[] iArr = new int[4];
        for (int i = 0; i < 4; i++) {
            iArr[i] = wrap.getInt();
        }
        int progressionLastElement = ProgressionUtilKt.getProgressionLastElement(0, encrypted.length - 1, 8);
        if (progressionLastElement >= 0) {
            int i2 = 0;
            while (true) {
                byte[] bArr4 = new byte[8];
                for (int i3 = 0; i3 < 8; i3++) {
                    bArr4[i3] = (byte) (encrypted[i2 + i3] ^ bArr2[i3]);
                }
                ByteBuffer wrap2 = ByteBuffer.wrap(bArr4);
                int i4 = wrap2.getInt();
                int i5 = wrap2.getInt();
                int i6 = -478700656;
                for (int i7 = 0; i7 < 16; i7++) {
                    i5 -= (((i4 << 4) + iArr[2]) ^ (i4 + i6)) ^ ((i4 >>> 5) + iArr[3]);
                    i4 -= (((i5 << 4) + iArr[0]) ^ (i5 + i6)) ^ ((i5 >>> 5) + iArr[1]);
                    i6 -= -1640531527;
                }
                bArr2 = ByteBuffer.allocate(8).putInt(i4).putInt(i5).array();
                for (int i8 = 0; i8 < 8; i8++) {
                    bArr[i2 + i8] = (byte) (bArr2[i8] ^ bArr3[i8]);
                }
                Intrinsics.checkNotNull(bArr2);
                int i9 = i2 + 8;
                byte[] copyOfRange = ArraysKt.copyOfRange(encrypted, i2, i9);
                if (i2 == progressionLastElement) {
                    break;
                }
                i2 = i9;
                bArr3 = copyOfRange;
            }
        }
        int i10 = (bArr[0] & 7) + 3;
        int i11 = length - 7;
        if (i10 > i11) {
            throw new IllegalArgumentException("GFONT元数据填充无效".toString());
        }
        return ArraysKt.copyOfRange(bArr, i10, i11);
    }
}
