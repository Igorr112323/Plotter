package com.example.xie.workbench.writing;

import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.p010io.CloseableKt;
import kotlin.ranges.RangesKt;
import kotlin.text.CharsKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: GfontWriter.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J@\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0018\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\n2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f¨\u0006\u0011"}, m444d2 = {"Lcom/example/xie/workbench/writing/GfontWriter;", "", "<init>", "()V", "encode", "", "name", "", "author", "glyphs", "", "", "", "Lcom/example/xie/workbench/writing/PenStroke;", "cancelCheck", "Lkotlin/Function0;", "", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final class GfontWriter {
    public static final int $stable = 0;
    public static final GfontWriter INSTANCE = new GfontWriter();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: com.example.xie.workbench.writing.GfontWriter$encode$1 */
    /* JADX INFO: compiled from: GfontWriter.kt */
    @Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    public static final /* synthetic */ class C22111 extends FunctionReferenceImpl implements Function0<Unit> {
        public static final C22111 INSTANCE = new C22111();

        C22111() {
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

    private GfontWriter() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ byte[] encode$default(GfontWriter gfontWriter, String str, String str2, Map map, Function0 function0, int i, Object obj) {
        if ((i & 8) != 0) {
            function0 = C22111.INSTANCE;
        }
        return gfontWriter.encode(str, str2, map, function0);
    }

    public final byte[] encode(String name, String author, Map<Character, ? extends List<PenStroke>> glyphs, Function0<Unit> cancelCheck) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(author, "author");
        Intrinsics.checkNotNullParameter(glyphs, "glyphs");
        Intrinsics.checkNotNullParameter(cancelCheck, "cancelCheck");
        cancelCheck.invoke();
        if (StringsKt.isBlank(name) || StringsKt.isBlank(author)) {
            throw new IllegalArgumentException("请填写字体名称和作者".toString());
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<Character, ? extends List<PenStroke>> entry : glyphs.entrySet()) {
            char cCharValue = entry.getKey().charValue();
            if (cCharValue != 0 && !CharsKt.isSurrogate(cCharValue)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        LinkedHashMap linkedHashMap2 = linkedHashMap;
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(MapsKt.mapCapacity(linkedHashMap2.size()));
        for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
            Object key = entry2.getKey();
            List list = (List) entry2.getValue();
            cancelCheck.invoke();
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((PenStroke) obj).getPoints().size() >= 2) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = arrayList;
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                List<PenPoint> points = ((PenStroke) it.next()).getPoints();
                if (!(points instanceof Collection) || !points.isEmpty()) {
                    for (PenPoint penPoint : points) {
                        if (Math.abs(penPoint.getX()) > Float.MAX_VALUE || Math.abs(penPoint.getY()) > Float.MAX_VALUE) {
                            throw new IllegalArgumentException("笔画坐标无效".toString());
                        }
                    }
                }
            }
            linkedHashMap3.put(key, arrayList2);
        }
        LinkedHashMap linkedHashMap4 = new LinkedHashMap();
        for (Map.Entry entry3 : linkedHashMap3.entrySet()) {
            if (!((List) entry3.getValue()).isEmpty()) {
                linkedHashMap4.put(entry3.getKey(), entry3.getValue());
            }
        }
        LinkedHashMap linkedHashMap5 = linkedHashMap4;
        if (linkedHashMap5.isEmpty()) {
            throw new IllegalArgumentException("请先录入字符".toString());
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ZipOutputStream zipOutputStream = new ZipOutputStream(byteArrayOutputStream);
        try {
            ZipOutputStream zipOutputStream2 = zipOutputStream;
            DataOutputStream dataOutputStream = new DataOutputStream(new BufferedOutputStream(zipOutputStream2, 65536));
            for (Map.Entry entry4 : MapsKt.toSortedMap(linkedHashMap5).entrySet()) {
                Character ch = (Character) entry4.getKey();
                List<PenStroke> list2 = (List) entry4.getValue();
                cancelCheck.invoke();
                Intrinsics.checkNotNull(ch);
                ZipEntry zipEntry = new ZipEntry(String.valueOf((int) ch.charValue()));
                zipEntry.setTime(0L);
                zipOutputStream2.putNextEntry(zipEntry);
                Intrinsics.checkNotNull(list2);
                Iterator it2 = list2.iterator();
                int size = 0;
                while (it2.hasNext()) {
                    size += ((PenStroke) it2.next()).getPoints().size();
                }
                dataOutputStream.writeChar(ch.charValue());
                dataOutputStream.writeInt(size * 2);
                for (PenStroke penStroke : list2) {
                    cancelCheck.invoke();
                    int i = 0;
                    for (Object obj2 : penStroke.getPoints()) {
                        int i2 = i + 1;
                        if (i < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        PenPoint penPoint2 = (PenPoint) obj2;
                        if (i % 256 == 0) {
                            cancelCheck.invoke();
                        }
                        dataOutputStream.writeFloat(RangesKt.coerceIn(penPoint2.getX(), 0.0f, 1.0f) * 800.0f);
                        dataOutputStream.writeFloat(RangesKt.coerceIn(penPoint2.getY(), 0.0f, 1.0f) * 800.0f);
                        i = i2;
                    }
                }
                dataOutputStream.writeInt(size);
                Iterator it3 = list2.iterator();
                while (it3.hasNext()) {
                    Iterator<Integer> it4 = CollectionsKt.getIndices(((PenStroke) it3.next()).getPoints()).iterator();
                    while (it4.hasNext()) {
                        dataOutputStream.writeByte(((IntIterator) it4).nextInt() == 0 ? 0 : 1);
                    }
                }
                dataOutputStream.flush();
                zipOutputStream2.closeEntry();
            }
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(zipOutputStream, null);
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream2 = new DataOutputStream(byteArrayOutputStream2);
            try {
                DataOutputStream dataOutputStream3 = dataOutputStream2;
                dataOutputStream3.writeBytes("BTWGFONT2");
                Iterator it5 = CollectionsKt.listOf((Object[]) new String[]{StringsKt.trim((CharSequence) name).toString(), StringsKt.trim((CharSequence) author).toString()}).iterator();
                while (it5.hasNext()) {
                    byte[] bytes = ((String) it5.next()).getBytes(Charsets.UTF_8);
                    Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                    if (bytes.length > 65535) {
                        throw new IllegalArgumentException("Failed requirement.".toString());
                    }
                    dataOutputStream3.writeShort(bytes.length);
                    dataOutputStream3.write(bytes);
                }
                dataOutputStream3.writeInt(800);
                dataOutputStream3.writeInt(linkedHashMap5.size());
                dataOutputStream3.write(byteArrayOutputStream.toByteArray());
                Unit unit2 = Unit.INSTANCE;
                CloseableKt.closeFinally(dataOutputStream2, null);
                byte[] byteArray = byteArrayOutputStream2.toByteArray();
                Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
                return byteArray;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(dataOutputStream2, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                CloseableKt.closeFinally(zipOutputStream, th3);
                throw th4;
            }
        }
    }
}
