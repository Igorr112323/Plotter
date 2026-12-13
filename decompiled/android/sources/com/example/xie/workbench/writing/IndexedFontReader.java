package com.example.xie.workbench.writing;

import android.content.res.AssetManager;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.p010io.CloseableKt;
import kotlin.text.CharsKt;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: IndexedFontReader.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0010\u0012\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bJ(\u0010\r\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0018\u0010\u000e\u001a\u0014\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00110\u000fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, m444d2 = {"Lcom/example/xie/workbench/writing/IndexedFontReader;", "", "<init>", "()V", "HEADER_SIZE", "", "asset", "Lcom/example/xie/workbench/writing/GfontData;", "assets", "Landroid/content/res/AssetManager;", "path", "", "name", "read", "readAt", "Lkotlin/Function2;", "", "", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final class IndexedFontReader {
    public static final int $stable = 0;
    public static final int HEADER_SIZE = 52;
    public static final IndexedFontReader INSTANCE = new IndexedFontReader();

    private IndexedFontReader() {
    }

    public final GfontData asset(final AssetManager assets, final String path, final String name) {
        Intrinsics.checkNotNullParameter(assets, "assets");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(name, "name");
        return read(name, new Function2() { // from class: com.example.xie.workbench.writing.IndexedFontReader$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return IndexedFontReader.asset$lambda$3(assets, path, name, ((Long) obj).longValue(), ((Integer) obj2).intValue());
            }
        });
    }

    static final byte[] asset$lambda$3(AssetManager assetManager, String str, String str2, long j, int i) throws IOException {
        InputStream inputStreamOpen = assetManager.open(str, 1);
        try {
            InputStream inputStream = inputStreamOpen;
            FontWorkCancellationKt.checkFontWorkCancellation();
            while (j > 0) {
                FontWorkCancellationKt.checkFontWorkCancellation();
                long jSkip = inputStream.skip(j);
                if (jSkip <= 0) {
                    throw new IllegalStateException(("字体数据不完整：" + str2).toString());
                }
                j -= jSkip;
            }
            byte[] bArr = new byte[i];
            new DataInputStream(inputStream).readFully(bArr);
            CloseableKt.closeFinally(inputStreamOpen, null);
            return bArr;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(inputStreamOpen, th);
                throw th2;
            }
        }
    }

    public final GfontData read(String name, Function2<? super Long, ? super Integer, byte[]> readAt) {
        int i;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(readAt, "readAt");
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(readAt.invoke(0L, 52));
        byte[] bArr = new byte[8];
        byteBufferWrap.get(bArr);
        if (!Intrinsics.areEqual(new String(bArr, Charsets.US_ASCII), "BTWPATH1")) {
            throw new IllegalArgumentException(("字体格式无效：" + name).toString());
        }
        float f = byteBufferWrap.getFloat();
        float f2 = byteBufferWrap.getFloat();
        int i2 = byteBufferWrap.getInt();
        if (Math.abs(f) > Float.MAX_VALUE || f <= 0.0f || Math.abs(f2) > Float.MAX_VALUE || f2 <= 0.0f || 1 > i2 || i2 >= 65537) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        byte[] bArr2 = new byte[32];
        byteBufferWrap.get(bArr2);
        String strJoinToString$default = ArraysKt.joinToString$default(bArr2, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.example.xie.workbench.writing.IndexedFontReader$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return IndexedFontReader.read$lambda$6(((Byte) obj).byteValue());
            }
        }, 30, (Object) null);
        int i3 = i2 * 10;
        ByteBuffer byteBufferWrap2 = ByteBuffer.wrap(readAt.invoke(52L, Integer.valueOf(i3)));
        char[] cArr = new char[i2];
        int[] iArr = new int[i2];
        int[] iArr2 = new int[i2];
        int iAddExact = i3 + 52;
        for (int i4 = 0; i4 < i2; i4++) {
            cArr[i4] = byteBufferWrap2.getChar();
            iArr[i4] = byteBufferWrap2.getInt();
            iArr2[i4] = byteBufferWrap2.getInt();
            if (CharsKt.isSurrogate(cArr[i4]) || (i4 != 0 && Intrinsics.compare((int) cArr[i4], (int) cArr[i4 - 1]) <= 0)) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            if (iArr[i4] != iAddExact || 1 > (i = iArr2[i4]) || i >= 2000001) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            iAddExact = Math.addExact(iAddExact, i);
        }
        return new GfontData(name, "", f, f2, new IndexedFontReader$read$glyphs$1(i2, cArr, strJoinToString$default, readAt, iArr, iArr2, name), strJoinToString$default, null, false, null, null, 960, null);
    }

    static final CharSequence read$lambda$6(byte b) {
        String str = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }
}
