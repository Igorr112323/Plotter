package com.example.xie.workbench.writing;

import com.tom_roush.pdfbox.contentstream.operator.OperatorName;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.UByte;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.p010io.FilesKt;
import kotlin.ranges.IntRange;
import kotlin.sequences.SequencesKt;
import kotlin.text.CharsKt;
import org.bouncycastle.i18n.TextBundle;

/* compiled from: SfntFontInfo.kt */
@Metadata(m443d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010$\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007B\u001b\b\u0016\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\nJ\u0010\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0005H\u0002J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\u0005H\u0002J\u0010\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0010H\u0002J\b\u0010\u001d\u001a\u00020\u001aH\u0002J\u000e\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u0005J\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\"0\u0018J\u0014\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00050\u00182\u0006\u0010$\u001a\u00020\u001aJ\u0018\u0010%\u001a\u00020\u001f2\u0006\u0010&\u001a\u00020\u00052\u0006\u0010'\u001a\u00020\u0005H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0013\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\fR\u001a\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00050\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00050\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0019\u001a\u00020\u001a¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001c¨\u0006("}, m444d2 = {"Lcom/example/xie/workbench/writing/SfntFontInfo;", "", "data", "", "faceIndex", "", "<init>", "([BI)V", "file", "Ljava/io/File;", "(Ljava/io/File;I)V", "getFaceIndex", "()I", "u16", "p", "u32", "", "address", OperatorName.ENDPATH, "faceCount", "getFaceCount", "tables", "", "cmaps", "", "familyName", "", "getFamilyName", "()Ljava/lang/String;", "readFamilyName", "contains", "", "code", "characters", "", "missing", TextBundle.TEXT_ENTRY, "hasGlyph", "t", OperatorName.CURVE_TO, "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class SfntFontInfo {
    public static final int $stable = 8;
    private final List<Integer> cmaps;
    private final byte[] data;
    private final int faceCount;
    private final int faceIndex;
    private final String familyName;
    private final Map<Long, Integer> tables;

    static final char characters$lambda$14(int i) {
        return (char) i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x01a4, code lost:
    
        if (kotlin.collections.CollectionsKt.listOf((java.lang.Object[]) r13).contains(java.lang.Integer.valueOf(u16(r8 + 2))) != false) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x01ca, code lost:
    
        if (kotlin.collections.CollectionsKt.listOf((java.lang.Object[]) r8).contains(java.lang.Integer.valueOf(u16(r7))) != false) goto L52;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public SfntFontInfo(byte[] r21, int r22) {
        /*
            Method dump skipped, instructions count: 558
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.writing.SfntFontInfo.<init>(byte[], int):void");
    }

    public /* synthetic */ SfntFontInfo(byte[] bArr, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(bArr, (i2 & 2) != 0 ? 0 : i);
    }

    public final int getFaceIndex() {
        return this.faceIndex;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SfntFontInfo(File file, int i) {
        this(FilesKt.readBytes(file), i);
        Intrinsics.checkNotNullParameter(file, "file");
    }

    public /* synthetic */ SfntFontInfo(File file, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(file, (i2 & 2) != 0 ? 0 : i);
    }

    private final int u16(int p) {
        if (p >= 0) {
            byte[] bArr = this.data;
            if (p <= bArr.length - 2) {
                return ((bArr[p] & UByte.MAX_VALUE) << 8) + (bArr[p + 1] & UByte.MAX_VALUE);
            }
        }
        throw new IllegalArgumentException("字体表损坏".toString());
    }

    private final long u32(int p) {
        return (u16(p) << 16) + u16(p + 2);
    }

    private final int address(long n) {
        if (0 > n || n > this.data.length - 2) {
            throw new IllegalArgumentException("字体表超出文件边界".toString());
        }
        return (int) n;
    }

    public final int getFaceCount() {
        return this.faceCount;
    }

    public final String getFamilyName() {
        return this.familyName;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x011c A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.String readFamilyName() {
        /*
            Method dump skipped, instructions count: 350
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.writing.SfntFontInfo.readFamilyName():java.lang.String");
    }

    public final boolean contains(int code) {
        if (code < 0 || code >= 1114112) {
            return false;
        }
        if (55296 <= code && code < 57344) {
            return false;
        }
        List<Integer> list = this.cmaps;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (hasGlyph(((Number) it.next()).intValue(), code)) {
                return true;
            }
        }
        return false;
    }

    static final boolean characters$lambda$13(SfntFontInfo sfntFontInfo, int i) {
        if (!sfntFontInfo.contains(i)) {
            return false;
        }
        char c = (char) i;
        return (Character.isISOControl(c) || CharsKt.isWhitespace(c)) ? false : true;
    }

    public final List<Character> characters() {
        return SequencesKt.toList(SequencesKt.map(SequencesKt.filter(CollectionsKt.asSequence(new IntRange(1, 65535)), new Function1() { // from class: com.example.xie.workbench.writing.SfntFontInfo$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(SfntFontInfo.characters$lambda$13(SfntFontInfo.this, ((Integer) obj).intValue()));
            }
        }), new Function1() { // from class: com.example.xie.workbench.writing.SfntFontInfo$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Character.valueOf(SfntFontInfo.characters$lambda$14(((Integer) obj).intValue()));
            }
        }));
    }

    public final List<Integer> missing(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        int[] array = text.codePoints().toArray();
        Intrinsics.checkNotNullExpressionValue(array, "toArray(...)");
        List<Integer> distinct = ArraysKt.distinct(array);
        ArrayList arrayList = new ArrayList();
        for (Object obj : distinct) {
            int intValue = ((Number) obj).intValue();
            if (!Character.isWhitespace(intValue) && !Character.isISOControl(intValue) && (8204 > intValue || intValue >= 8206)) {
                if (65024 > intValue || intValue >= 65040) {
                    if (917760 > intValue || intValue >= 918000) {
                        if (!contains(intValue)) {
                            arrayList.add(obj);
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    private final boolean hasGlyph(int t, int c) {
        int u16 = u16(t);
        if (u16 == 0) {
            if (c < 256) {
                Byte orNull = ArraysKt.getOrNull(this.data, t + 6 + c);
                if ((orNull != null ? orNull.byteValue() & UByte.MAX_VALUE : 0) != 0) {
                    return true;
                }
            }
            return false;
        }
        if (u16 != 4) {
            if (u16 != 12) {
                return false;
            }
            long u32 = u32(t + 12);
            if (u32 > this.data.length / 12) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            int i = ((int) u32) - 1;
            int i2 = 0;
            while (true) {
                if (i2 > i) {
                    break;
                }
                int i3 = (i2 + i) >>> 1;
                int i4 = t + 16 + (i3 * 12);
                long j = c;
                if (j < u32(i4)) {
                    i = i3 - 1;
                } else if (j > u32(i4 + 4)) {
                    i2 = i3 + 1;
                } else if ((u32(i4 + 8) + j) - u32(i4) != 0) {
                    return true;
                }
            }
            return false;
        }
        if (c > 65535) {
            return false;
        }
        int u162 = u16(t + 6) / 2;
        int i5 = t + 14;
        int i6 = u162 * 2;
        int i7 = i5 + i6 + 2;
        int i8 = i7 + i6;
        int i9 = i6 + i8;
        int i10 = u162 - 1;
        int i11 = 0;
        while (i11 <= i10) {
            int i12 = (i11 + i10) >>> 1;
            if (c > u16((i12 * 2) + i5)) {
                i11 = i12 + 1;
            } else {
                i10 = i12 - 1;
            }
        }
        if (i11 < u162) {
            int i13 = i11 * 2;
            int i14 = i7 + i13;
            if (c >= u16(i14)) {
                int u163 = u16(i8 + i13);
                int i15 = i9 + i13;
                int u164 = u16(i15);
                if (u164 == 0) {
                    return ((c + u163) & 65535) != 0;
                }
                int u165 = u16(i15 + u164 + ((c - u16(i14)) * 2));
                if (u165 != 0 && ((u165 + u163) & 65535) != 0) {
                    return true;
                }
            }
        }
        return false;
    }
}
