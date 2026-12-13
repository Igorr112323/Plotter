package com.example.xie.workbench.writing;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.UByte;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.internal.ProgressionUtilKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.p010io.CloseableKt;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: GfontReader.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00052\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fJ\u0010\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\tH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, m444d2 = {"Lcom/example/xie/workbench/writing/GfontReader;", "", "<init>", "()V", "BUNDLED_NAME", "", "read", "Lcom/example/xie/workbench/writing/GfontData;", "bytes", "", "fallbackName", "cancelCheck", "Lkotlin/Function0;", "", "decrypt", "encrypted", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final class GfontReader {
    public static final int $stable = 0;
    public static final String BUNDLED_NAME = "blood8-2（blood8）";
    public static final GfontReader INSTANCE = new GfontReader();

    private GfontReader() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: com.example.xie.workbench.writing.GfontReader$read$1 */
    /* JADX INFO: compiled from: GfontReader.kt */
    @Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    public static final /* synthetic */ class C22101 extends FunctionReferenceImpl implements Function0<Unit> {
        public static final C22101 INSTANCE = new C22101();

        C22101() {
            super(0, FontWorkCancellationKt.class, "checkFontWorkCancellation", "checkFontWorkCancellation()V", 1);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FontWorkCancellationKt.checkFontWorkCancellation();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GfontData read$default(GfontReader gfontReader, byte[] bArr, String str, Function0 function0, int i, Object obj) {
        if ((i & 2) != 0) {
            str = "blood8-2（blood8）";
        }
        if ((i & 4) != 0) {
            function0 = C22101.INSTANCE;
        }
        return gfontReader.read(bArr, str, function0);
    }

    /* JADX WARN: Code duplicated, block: B:173:0x0510 A[PHI: r13
      0x0510: PHI (r13v42 long) = (r13v17 long), (r13v17 long), (r13v44 long), (r13v44 long), (r13v44 long), (r13v44 long), (r13v17 long) binds: [B:119:0x03a2, B:121:0x03b5, B:136:0x0415, B:138:0x0428, B:140:0x042c, B:143:0x0435, B:124:0x03cc] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v48, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r12v49, types: [T, java.lang.String] */
    public final GfontData read(byte[] bytes, String fallbackName, Function0<Unit> cancelCheck) throws IOException {
        Throwable th;
        Integer next;
        int i;
        int i2;
        Object objM451to;
        String str;
        ZipInputStream zipInputStream;
        byte[] bytes2 = bytes;
        Intrinsics.checkNotNullParameter(bytes2, "bytes");
        Intrinsics.checkNotNullParameter(fallbackName, "fallbackName");
        Intrinsics.checkNotNullParameter(cancelCheck, "cancelCheck");
        cancelCheck.invoke();
        if (bytes2.length > 33554432) {
            throw new IllegalArgumentException("字体文件过大".toString());
        }
        int i3 = 4;
        Iterator<Integer> it = new IntRange(0, bytes2.length - 4).iterator();
        while (true) {
            th = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            int iIntValue = next.intValue();
            if (bytes2[iIntValue] == 80 && bytes2[iIntValue + 1] == 75 && bytes2[iIntValue + 2] == 3 && bytes2[iIntValue + 3] == 4) {
                break;
            }
        }
        Integer num = next;
        if (num == null) {
            throw new IllegalStateException("GFONT没有ZIP字形数据".toString());
        }
        int iIntValue2 = num.intValue();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = fallbackName;
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        String str2 = "";
        objectRef2.element = "";
        Ref.FloatRef floatRef = new Ref.FloatRef();
        floatRef.element = 800.0f;
        String str3 = new String(CollectionsKt.toByteArray(ArraysKt.take(bytes2, 9)), Charsets.US_ASCII);
        if (Intrinsics.areEqual(str3, "BTWGFONT3")) {
            DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(bytes2, 9, iIntValue2 - 9));
            objectRef.element = read$readString(dataInputStream);
            objectRef2.element = read$readString(dataInputStream);
            floatRef.element = dataInputStream.readInt();
        } else if (Intrinsics.areEqual(str3, "BTWGFONT1") || Intrinsics.areEqual(str3, "BTWGFONT2")) {
            read$metadata(objectRef, objectRef2, floatRef, new DataInputStream(new ByteArrayInputStream(bytes2, 9, iIntValue2 - 9)), true, Intrinsics.areEqual(str3, "BTWGFONT2"));
        } else if (iIntValue2 >= 8 && (i = ByteBuffer.wrap(bytes2, 4, 4).getInt()) > 0 && i <= iIntValue2 - 8 && i % 8 == 0) {
            read$metadata$default(objectRef, objectRef2, floatRef, new DataInputStream(new ByteArrayInputStream(decrypt(ArraysKt.copyOfRange(bytes2, 8, i + 8)))), false, false, 32, null);
        }
        float f = Float.MAX_VALUE;
        float f2 = 0.0f;
        if (Math.abs(floatRef.element) > Float.MAX_VALUE || floatRef.element <= 0.0f) {
            floatRef.element = 800.0f;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ZipInputStream zipInputStream2 = new ZipInputStream(new ByteArrayInputStream(bytes2, iIntValue2, bytes2.length - iIntValue2));
        try {
            ZipInputStream zipInputStream3 = zipInputStream2;
            long j = 0;
            loop1: while (true) {
                cancelCheck.invoke();
                ZipEntry nextEntry = zipInputStream3.getNextEntry();
                float f3 = f;
                char c = '\n';
                float f4 = f2;
                int i4 = 2;
                if (nextEntry != null) {
                    String name = nextEntry.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    int i5 = i3;
                    Integer intOrNull = StringsKt.toIntOrNull(StringsKt.substringAfterLast$default(name, '/', (String) null, 2, (Object) null));
                    if (intOrNull != null && new IntRange(0, 65535).contains(intOrNull.intValue()) && !new IntRange(55296, 57343).contains(intOrNull.intValue())) {
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        byte[] bArr = new byte[8192];
                        while (true) {
                            cancelCheck.invoke();
                            int i6 = zipInputStream3.read(bArr);
                            if (i6 >= 0) {
                                char c2 = c;
                                byte[] bArr2 = bArr;
                                j += (long) i6;
                                if (byteArrayOutputStream.size() + i6 > 4194304 || j > 134217728) {
                                    break loop1;
                                }
                                byteArrayOutputStream.write(bArr2, 0, i6);
                                bArr = bArr2;
                                c = c2;
                            } else {
                                byte[] byteArray = byteArrayOutputStream.toByteArray();
                                if (byteArray.length < 14) {
                                    str = str2;
                                    zipInputStream = zipInputStream3;
                                    break;
                                    break;
                                }
                                ByteBuffer byteBufferOrder = ByteBuffer.wrap(byteArray).order(ByteOrder.BIG_ENDIAN);
                                byteBufferOrder.getShort();
                                int i7 = byteBufferOrder.getInt();
                                if (i7 >= 0 && i7 % 2 == 0 && i7 <= (byteArray.length - 10) / 4) {
                                    int i8 = i7 / 2;
                                    ArrayList arrayList = new ArrayList(i8);
                                    int i9 = 0;
                                    while (i9 < i8) {
                                        if (i9 % 256 == 0) {
                                            cancelCheck.invoke();
                                        }
                                        arrayList.add(new PenPoint(byteBufferOrder.getFloat(), byteBufferOrder.getFloat()));
                                        i9++;
                                        str2 = str2;
                                        zipInputStream3 = zipInputStream3;
                                    }
                                    str = str2;
                                    zipInputStream = zipInputStream3;
                                    ArrayList arrayList2 = arrayList;
                                    ArrayList<PenPoint> arrayList3 = arrayList2;
                                    if (!(arrayList3 instanceof Collection) || !arrayList3.isEmpty()) {
                                        for (PenPoint penPoint : arrayList3) {
                                            if (Math.abs(penPoint.getX()) > f3 || Math.abs(penPoint.getY()) > f3) {
                                                throw new IllegalArgumentException("GFONT包含无效坐标".toString());
                                            }
                                        }
                                    }
                                    int iMin = Math.min(arrayList2.size(), Math.min(RangesKt.coerceAtLeast(byteBufferOrder.getInt(), 0), byteBufferOrder.remaining()));
                                    int size = arrayList2.size();
                                    ArrayList arrayList4 = new ArrayList(size);
                                    int i10 = 0;
                                    while (i10 < size) {
                                        arrayList4.add(Integer.valueOf(i10 < iMin ? byteBufferOrder.get() & UByte.MAX_VALUE : 1));
                                        i10++;
                                    }
                                    linkedHashMap.put(Character.valueOf((char) intOrNull.intValue()), new GfontGlyph(arrayList2, arrayList4, null, null, 12, null));
                                    break;
                                }
                                str = str2;
                                zipInputStream = zipInputStream3;
                                break;
                                break;
                            }
                        }
                    } else {
                        str = str2;
                        zipInputStream = zipInputStream3;
                        break;
                    }
                    f = f3;
                    bytes2 = bytes;
                    f2 = f4;
                    i3 = i5;
                    str2 = str;
                    zipInputStream3 = zipInputStream;
                    th = null;
                } else {
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(zipInputStream2, th);
                    LinkedHashMap linkedHashMap2 = linkedHashMap;
                    if (linkedHashMap2.isEmpty()) {
                        throw new IllegalArgumentException("GFONT没有可用字形".toString());
                    }
                    ArrayList arrayList5 = new ArrayList();
                    Throwable th2 = th;
                    for (Map.Entry entry : linkedHashMap2.entrySet()) {
                        char cCharValue = ((Character) entry.getKey()).charValue();
                        GfontGlyph gfontGlyph = (GfontGlyph) entry.getValue();
                        cancelCheck.invoke();
                        if (gfontGlyph.getPoints().size() < i4) {
                            i2 = i4;
                            objM451to = th2;
                        } else {
                            Iterator<T> it2 = gfontGlyph.getPoints().iterator();
                            if (!it2.hasNext()) {
                                throw new NoSuchElementException();
                            }
                            float y = ((PenPoint) it2.next()).getY();
                            while (it2.hasNext()) {
                                y = Math.max(y, ((PenPoint) it2.next()).getY());
                                i4 = i4;
                            }
                            i2 = i4;
                            Iterator<T> it3 = gfontGlyph.getPoints().iterator();
                            if (!it3.hasNext()) {
                                throw new NoSuchElementException();
                            }
                            float y2 = ((PenPoint) it3.next()).getY();
                            while (it3.hasNext()) {
                                y2 = Math.min(y2, ((PenPoint) it3.next()).getY());
                            }
                            Float fValueOf = Float.valueOf(y - y2);
                            if (fValueOf.floatValue() <= f4) {
                                fValueOf = null;
                            }
                            objM451to = fValueOf != null ? TuplesKt.m451to(Character.valueOf(cCharValue), Float.valueOf(fValueOf.floatValue())) : null;
                        }
                        if (objM451to != null) {
                            arrayList5.add(objM451to);
                        }
                        i4 = i2;
                        th2 = null;
                    }
                    ArrayList arrayList6 = arrayList5;
                    ArrayList arrayList7 = arrayList6;
                    ArrayList arrayList8 = new ArrayList();
                    for (Object obj : arrayList7) {
                        char cCharValue2 = ((Character) ((Pair) obj).getFirst()).charValue();
                        if (13312 <= cCharValue2 && cCharValue2 < 40960) {
                            arrayList8.add(obj);
                        }
                    }
                    ArrayList arrayList9 = arrayList8;
                    ArrayList arrayList10 = new ArrayList();
                    for (Object obj2 : arrayList7) {
                        if (Character.isLetter(((Character) ((Pair) obj2).getFirst()).charValue())) {
                            arrayList10.add(obj2);
                        }
                    }
                    ArrayList arrayList11 = arrayList10;
                    if (arrayList9.size() >= 16) {
                        arrayList6 = arrayList9;
                    } else if (arrayList11.size() >= i3) {
                        arrayList6 = arrayList11;
                    }
                    ArrayList arrayList12 = arrayList6;
                    ArrayList arrayList13 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList12, 10));
                    Iterator it4 = arrayList12.iterator();
                    while (it4.hasNext()) {
                        arrayList13.add(Float.valueOf(((Number) ((Pair) it4.next()).getSecond()).floatValue()));
                    }
                    List listSorted = CollectionsKt.sorted(arrayList13);
                    int size2 = listSorted.size() / 2;
                    float fFloatValue = listSorted.isEmpty() ? floatRef.element : listSorted.size() % 2 == 0 ? 0.5f * (((Number) listSorted.get(size2 - 1)).floatValue() + ((Number) listSorted.get(size2)).floatValue()) : ((Number) listSorted.get(size2)).floatValue();
                    String str4 = (String) objectRef.element;
                    String str5 = (String) objectRef2.element;
                    float f5 = floatRef.element;
                    Map map = MapsKt.toMap(linkedHashMap2);
                    byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(bytes2);
                    Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
                    return new GfontData(str4, str5, f5, fFloatValue, map, ArraysKt.joinToString$default(bArrDigest, (CharSequence) str2, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.example.xie.workbench.writing.GfontReader$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj3) {
                            return GfontReader.read$lambda$18(((Byte) obj3).byteValue());
                        }
                    }, 30, (Object) null), null, false, null, null, 960, null);
                }
            }
            throw new IllegalArgumentException("GFONT展开数据超限".toString());
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                CloseableKt.closeFinally(zipInputStream2, th3);
                throw th4;
            }
        }
    }

    static /* synthetic */ void read$metadata$default(Ref.ObjectRef objectRef, Ref.ObjectRef objectRef2, Ref.FloatRef floatRef, DataInputStream dataInputStream, boolean z, boolean z2, int i, Object obj) throws IOException {
        if ((i & 32) != 0) {
            z2 = false;
        }
        read$metadata(objectRef, objectRef2, floatRef, dataInputStream, z, z2);
    }

    /* JADX WARN: Type inference failed for: r1v12, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v4, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v1, types: [T, java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v5, types: [T, java.lang.String] */
    private static final void read$metadata(Ref.ObjectRef<String> objectRef, Ref.ObjectRef<String> objectRef2, Ref.FloatRef floatRef, DataInputStream dataInputStream, boolean z, boolean z2) throws IOException {
        if (z) {
            String utf = dataInputStream.readUTF();
            Intrinsics.checkNotNullExpressionValue(utf, "readUTF(...)");
            objectRef.element = StringsKt.trim((CharSequence) utf).toString();
            if (z2) {
                String utf2 = dataInputStream.readUTF();
                Intrinsics.checkNotNullExpressionValue(utf2, "readUTF(...)");
                objectRef2.element = StringsKt.trim((CharSequence) utf2).toString();
            }
            floatRef.element = dataInputStream.readInt();
            return;
        }
        dataInputStream.readUTF();
        dataInputStream.readInt();
        ?? utf3 = dataInputStream.readUTF();
        Intrinsics.checkNotNullExpressionValue(utf3, "readUTF(...)");
        objectRef.element = utf3;
        String utf4 = dataInputStream.readUTF();
        Intrinsics.checkNotNullExpressionValue(utf4, "readUTF(...)");
        objectRef2.element = StringsKt.trim((CharSequence) utf4).toString();
        dataInputStream.readUTF();
        floatRef.element = dataInputStream.readInt();
    }

    private static final String read$readString(DataInputStream dataInputStream) throws IOException {
        int i = dataInputStream.readInt();
        if (i < 0 || i > dataInputStream.available()) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        byte[] bArr = new byte[i];
        dataInputStream.readFully(bArr);
        return new String(bArr, Charsets.UTF_8);
    }

    static final CharSequence read$lambda$18(byte b) {
        String str = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    private final byte[] decrypt(byte[] encrypted) {
        int length = encrypted.length;
        byte[] bArr = new byte[length];
        byte[] bArrArray = new byte[8];
        byte[] bArr2 = new byte[8];
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[]{1, 9, 8, 9, 0, 8, 2, 6, 1, 9, 9, 2, 0, 8, 2, 8});
        int[] iArr = new int[4];
        for (int i = 0; i < 4; i++) {
            iArr[i] = byteBufferWrap.getInt();
        }
        int progressionLastElement = ProgressionUtilKt.getProgressionLastElement(0, encrypted.length - 1, 8);
        if (progressionLastElement >= 0) {
            int i2 = 0;
            while (true) {
                byte[] bArr3 = new byte[8];
                for (int i3 = 0; i3 < 8; i3++) {
                    bArr3[i3] = (byte) (encrypted[i2 + i3] ^ bArrArray[i3]);
                }
                ByteBuffer byteBufferWrap2 = ByteBuffer.wrap(bArr3);
                int i4 = byteBufferWrap2.getInt();
                int i5 = byteBufferWrap2.getInt();
                int i6 = -478700656;
                for (int i7 = 0; i7 < 16; i7++) {
                    i5 -= (((i4 << 4) + iArr[2]) ^ (i4 + i6)) ^ ((i4 >>> 5) + iArr[3]);
                    i4 -= (((i5 << 4) + iArr[0]) ^ (i5 + i6)) ^ ((i5 >>> 5) + iArr[1]);
                    i6 -= -1640531527;
                }
                bArrArray = ByteBuffer.allocate(8).putInt(i4).putInt(i5).array();
                for (int i8 = 0; i8 < 8; i8++) {
                    bArr[i2 + i8] = (byte) (bArrArray[i8] ^ bArr2[i8]);
                }
                Intrinsics.checkNotNull(bArrArray);
                int i9 = i2 + 8;
                byte[] bArrCopyOfRange = ArraysKt.copyOfRange(encrypted, i2, i9);
                if (i2 == progressionLastElement) {
                    break;
                }
                i2 = i9;
                bArr2 = bArrCopyOfRange;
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
