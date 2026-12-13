package com.example.xie.workbench.writing;

import com.tom_roush.pdfbox.contentstream.operator.OperatorName;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.UByte;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.p010io.FilesKt;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.sequences.SequencesKt;
import kotlin.text.CharsKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.bouncycastle.i18n.TextBundle;
import org.opencv.imgcodecs.Imgcodecs;

/* JADX INFO: compiled from: SfntFontInfo.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010$\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007B\u001b\b\u0016\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\nJ\u0010\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0005H\u0002J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\u0005H\u0002J\u0010\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0010H\u0002J\b\u0010\u001d\u001a\u00020\u001aH\u0002J\u000e\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u0005J\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\"0\u0018J\u0014\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00050\u00182\u0006\u0010$\u001a\u00020\u001aJ\u0018\u0010%\u001a\u00020\u001f2\u0006\u0010&\u001a\u00020\u00052\u0006\u0010'\u001a\u00020\u0005H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0013\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\fR\u001a\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00050\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00050\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0019\u001a\u00020\u001a¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001c¨\u0006("}, m444d2 = {"Lcom/example/xie/workbench/writing/SfntFontInfo;", "", "data", "", "faceIndex", "", "<init>", "([BI)V", "file", "Ljava/io/File;", "(Ljava/io/File;I)V", "getFaceIndex", "()I", "u16", "p", "u32", "", "address", OperatorName.ENDPATH, "faceCount", "getFaceCount", "tables", "", "cmaps", "", "familyName", "", "getFamilyName", "()Ljava/lang/String;", "readFamilyName", "contains", "", "code", "characters", "", "missing", TextBundle.TEXT_ENTRY, "hasGlyph", "t", OperatorName.CURVE_TO, "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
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

    /* JADX WARN: Code duplicated, block: B:48:0x01a6  */
    public SfntFontInfo(byte[] data, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(data, "data");
        this.data = data;
        this.faceIndex = i;
        int i3 = 1;
        boolean z = u32(0) == 1953784678;
        String str = "Failed requirement.";
        int i4 = 8;
        if (z) {
            long jU32 = u32(8);
            if (1 > jU32 || jU32 >= 257) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            i2 = (int) jU32;
        } else {
            i2 = 1;
        }
        this.faceCount = i2;
        if (i < 0 || i >= i2) {
            throw new IllegalArgumentException("字体集合索引无效".toString());
        }
        int i5 = 12;
        int i6 = 4;
        int iAddress = z ? address(u32((i * 4) + 12)) : 0;
        if (!CollectionsKt.listOf((Object[]) new Long[]{65536L, 1330926671L, 1953658213L}).contains(Long.valueOf(u32(iAddress)))) {
            throw new IllegalArgumentException("不是 TTF、OTF 或 TTC 字体".toString());
        }
        int iU16 = u16(iAddress + 4);
        if (1 > iU16 || iU16 >= 257) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        IntRange intRangeUntil = RangesKt.until(0, iU16);
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(intRangeUntil, 10)), 16));
        Iterator<Integer> it = intRangeUntil.iterator();
        while (it.hasNext()) {
            int iNextInt = iAddress + 12 + (((IntIterator) it).nextInt() * 16);
            int i7 = i3;
            String str2 = str;
            int iAddress2 = address(u32(iNextInt + 8));
            int i8 = i4;
            int i9 = i5;
            int i10 = i6;
            Iterator<Integer> it2 = it;
            if (u32(iNextInt + 12) > ((long) this.data.length) - ((long) iAddress2)) {
                throw new IllegalArgumentException(str2.toString());
            }
            Pair pairM451to = TuplesKt.m451to(Long.valueOf(u32(iNextInt)), Integer.valueOf(iAddress2));
            linkedHashMap.put(pairM451to.getFirst(), pairM451to.getSecond());
            i3 = i7;
            it = it2;
            i6 = i10;
            i4 = i8;
            str = str2;
            i5 = i9;
        }
        int i11 = i3;
        int i12 = i4;
        int i13 = i5;
        int i14 = i6;
        this.tables = linkedHashMap;
        Integer num = (Integer) linkedHashMap.get(1668112752L);
        if (num == null) {
            throw new IllegalStateException("字体没有字符映射表".toString());
        }
        int iIntValue = num.intValue();
        IntRange intRangeUntil2 = RangesKt.until(0, u16(iIntValue + 2));
        ArrayList arrayList = new ArrayList();
        Iterator<Integer> it3 = intRangeUntil2.iterator();
        while (it3.hasNext()) {
            int iNextInt2 = iIntValue + 4 + (((IntIterator) it3).nextInt() * i12);
            int iAddress3 = address(((long) iIntValue) + u32(iNextInt2 + 4));
            Integer numValueOf = Integer.valueOf(iAddress3);
            numValueOf.intValue();
            if (u16(iNextInt2) == 0) {
                Integer[] numArr = new Integer[3];
                numArr[0] = 0;
                numArr[i11] = Integer.valueOf(i14);
                numArr[2] = Integer.valueOf(i13);
                numValueOf = CollectionsKt.listOf((Object[]) numArr).contains(Integer.valueOf(u16(iAddress3))) ? numValueOf : null;
            } else {
                if (u16(iNextInt2) == 3) {
                    Integer[] numArr2 = new Integer[2];
                    numArr2[0] = Integer.valueOf(i11);
                    numArr2[i11] = 10;
                    if (CollectionsKt.listOf((Object[]) numArr2).contains(Integer.valueOf(u16(iNextInt2 + 2)))) {
                        Integer[] numArr3 = new Integer[3];
                        numArr3[0] = 0;
                        numArr3[i11] = Integer.valueOf(i14);
                        numArr3[2] = Integer.valueOf(i13);
                        if (CollectionsKt.listOf((Object[]) numArr3).contains(Integer.valueOf(u16(iAddress3)))) {
                        }
                    }
                }
            }
            if (numValueOf != null) {
                arrayList.add(numValueOf);
            }
        }
        List<Integer> listDistinct = CollectionsKt.distinct(arrayList);
        this.cmaps = listDistinct;
        if (listDistinct.isEmpty()) {
            throw new IllegalArgumentException("字体没有 Unicode 字符映射表".toString());
        }
        this.familyName = readFamilyName();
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
        return (((long) u16(p)) << 16) + ((long) u16(p + 2));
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

    /* JADX WARN: Code duplicated, block: B:33:0x0119  */
    /* JADX WARN: Code duplicated, block: B:49:0x011c A[SYNTHETIC] */
    private final String readFamilyName() {
        int i;
        Triple triple;
        Integer num = this.tables.get(1851878757L);
        if (num == null) {
            return "";
        }
        int iIntValue = num.intValue();
        int iU16 = u16(iIntValue + 4) + iIntValue;
        int i2 = 0;
        IntRange intRangeUntil = RangesKt.until(0, u16(iIntValue + 2));
        ArrayList arrayList = new ArrayList();
        Iterator<Integer> it = intRangeUntil.iterator();
        while (it.hasNext()) {
            int iNextInt = iIntValue + 6 + (((IntIterator) it).nextInt() * 12);
            int iU17 = u16(iNextInt + 6);
            int i3 = 2;
            Integer[] numArr = new Integer[2];
            numArr[i2] = 1;
            numArr[1] = 16;
            if (CollectionsKt.listOf((Object[]) numArr).contains(Integer.valueOf(iU17))) {
                int iU18 = u16(iNextInt);
                int iU19 = u16(iNextInt + 4);
                int iU110 = u16(iNextInt + 8);
                int iU111 = u16(iNextInt + 10) + iU16;
                if (iU111 >= 0) {
                    i = i2;
                    if (iU110 <= this.data.length - iU111) {
                        Integer[] numArr2 = new Integer[2];
                        numArr2[i] = Integer.valueOf(i);
                        numArr2[1] = 3;
                        String strTrim = StringsKt.trim(new String(ArraysKt.copyOfRange(this.data, iU111, iU110 + iU111), CollectionsKt.listOf((Object[]) numArr2).contains(Integer.valueOf(iU18)) ? Charsets.UTF_16BE : Charsets.ISO_8859_1), 0, ' ');
                        if (!StringsKt.isBlank(strTrim)) {
                            Integer[] numArr3 = new Integer[2];
                            numArr3[i] = 2052;
                            numArr3[1] = Integer.valueOf(Imgcodecs.IMWRITE_GIF_TRANSPARENCY);
                            if (CollectionsKt.listOf((Object[]) numArr3).contains(Integer.valueOf(iU19))) {
                                i3 = i;
                            } else if (iU18 == 3) {
                                i3 = 1;
                            }
                            triple = new Triple(strTrim, Integer.valueOf(i3), Integer.valueOf(iU17 == 16 ? i : 1));
                        }
                        if (triple != null) {
                            arrayList.add(triple);
                        }
                        i2 = i;
                    }
                }
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            i = i2;
            triple = null;
            if (triple != null) {
                arrayList.add(triple);
            }
            i2 = i;
        }
        final Comparator comparator = new Comparator() { // from class: com.example.xie.workbench.writing.SfntFontInfo$readFamilyName$$inlined$compareBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues((Comparable) ((Triple) t).getSecond(), (Comparable) ((Triple) t2).getSecond());
            }
        };
        Triple triple2 = (Triple) CollectionsKt.firstOrNull(CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: com.example.xie.workbench.writing.SfntFontInfo$readFamilyName$$inlined$thenBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                int iCompare = comparator.compare(t, t2);
                return iCompare != 0 ? iCompare : ComparisonsKt.compareValues((Comparable) ((Triple) t).getThird(), (Comparable) ((Triple) t2).getThird());
            }
        }));
        String str = triple2 != null ? (String) triple2.getFirst() : null;
        return str == null ? "" : str;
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
                return Boolean.valueOf(SfntFontInfo.characters$lambda$13(this.f$0, ((Integer) obj).intValue()));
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
        List<Integer> listDistinct = ArraysKt.distinct(array);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listDistinct) {
            int iIntValue = ((Number) obj).intValue();
            if (!Character.isWhitespace(iIntValue) && !Character.isISOControl(iIntValue) && (8204 > iIntValue || iIntValue >= 8206)) {
                if (65024 > iIntValue || iIntValue >= 65040) {
                    if (917760 > iIntValue || iIntValue >= 918000) {
                        if (!contains(iIntValue)) {
                            arrayList.add(obj);
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    private final boolean hasGlyph(int t, int c) {
        int iU16 = u16(t);
        if (iU16 == 0) {
            if (c < 256) {
                Byte orNull = ArraysKt.getOrNull(this.data, t + 6 + c);
                if ((orNull != null ? orNull.byteValue() & UByte.MAX_VALUE : 0) != 0) {
                    return true;
                }
            }
            return false;
        }
        if (iU16 != 4) {
            if (iU16 != 12) {
                return false;
            }
            long jU32 = u32(t + 12);
            if (jU32 > this.data.length / 12) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            int i = ((int) jU32) - 1;
            int i2 = 0;
            while (i2 <= i) {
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
        int iU17 = u16(t + 6) / 2;
        int i5 = t + 14;
        int i6 = iU17 * 2;
        int i7 = i5 + i6 + 2;
        int i8 = i7 + i6;
        int i9 = i6 + i8;
        int i10 = iU17 - 1;
        int i11 = 0;
        while (i11 <= i10) {
            int i12 = (i11 + i10) >>> 1;
            if (c > u16((i12 * 2) + i5)) {
                i11 = i12 + 1;
            } else {
                i10 = i12 - 1;
            }
        }
        if (i11 < iU17) {
            int i13 = i11 * 2;
            int i14 = i7 + i13;
            if (c >= u16(i14)) {
                int iU18 = u16(i8 + i13);
                int i15 = i9 + i13;
                int iU19 = u16(i15);
                if (iU19 == 0) {
                    return ((c + iU18) & 65535) != 0;
                }
                int iU110 = u16(i15 + iU19 + ((c - u16(i14)) * 2));
                if (iU110 != 0 && ((iU110 + iU18) & 65535) != 0) {
                    return true;
                }
            }
        }
        return false;
    }
}
