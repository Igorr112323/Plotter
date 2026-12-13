package com.example.xie.workbench.writing;

import com.tom_roush.pdfbox.contentstream.operator.OperatorName;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: NoteFormattingJson.kt */
@Metadata(m443d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u00052\u0006\u0010\u0007\u001a\u00020\bJ\u0016\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\f¨\u0006\r"}, m444d2 = {"Lcom/example/xie/workbench/writing/NoteFormattingJson;", "", "<init>", "()V", "encode", "Lorg/json/JSONObject;", "kotlin.jvm.PlatformType", OperatorName.ENDPATH, "Lcom/example/xie/workbench/writing/NoteFormatting;", "decode", "o", "length", "", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class NoteFormattingJson {
    public static final int $stable = 0;
    public static final NoteFormattingJson INSTANCE = new NoteFormattingJson();

    private NoteFormattingJson() {
    }

    public final JSONObject encode(NoteFormatting n) {
        Object obj;
        Intrinsics.checkNotNullParameter(n, "n");
        JSONObject put = new JSONObject().put("formulaMode", n.getFormulaMode().name());
        Map<Character, List<PenStroke>> glyphs = n.getGlyphs();
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(glyphs.size()));
        Iterator<T> it = glyphs.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            linkedHashMap.put(String.valueOf(((Character) entry.getKey()).charValue()), entry.getValue());
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt.mapCapacity(linkedHashMap.size()));
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            Object key = entry2.getKey();
            List list = (List) entry2.getValue();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                List<PenPoint> points = ((PenStroke) it2.next()).getPoints();
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(points, 10));
                for (PenPoint penPoint : points) {
                    arrayList2.add(new JSONArray((Collection) CollectionsKt.listOf((Object[]) new Float[]{Float.valueOf(penPoint.getX()), Float.valueOf(penPoint.getY())})));
                }
                arrayList.add(new JSONArray((Collection) arrayList2));
            }
            linkedHashMap2.put(key, new JSONArray((Collection) arrayList));
        }
        JSONObject put2 = put.put("glyphs", new JSONObject(linkedHashMap2)).put("normalOffset", Float.valueOf(n.getNormalOffset())).put("superscriptOffset", Float.valueOf(n.getSuperscriptOffset())).put("subscriptOffset", Float.valueOf(n.getSubscriptOffset()));
        List<GridAlignment> alignments = n.getAlignments();
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(alignments, 10));
        for (GridAlignment gridAlignment : alignments) {
            if (gridAlignment == null || (obj = gridAlignment.name()) == null) {
                obj = JSONObject.NULL;
            }
            arrayList3.add(obj);
        }
        JSONObject put3 = put2.put("alignments", new JSONArray((Collection) arrayList3));
        List<NoteTextStyle> spans = n.getSpans();
        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(spans, 10));
        for (NoteTextStyle noteTextStyle : spans) {
            JSONObject put4 = new JSONObject().put("start", noteTextStyle.getStart()).put("end", noteTextStyle.getEnd());
            List<String> fonts = noteTextStyle.getFonts();
            if (fonts != null) {
                put4.put("fonts", new JSONArray((Collection) fonts));
            }
            Integer size = noteTextStyle.getSize();
            if (size != null) {
                put4.put("size", size.intValue());
            }
            Float spacing = noteTextStyle.getSpacing();
            if (spacing != null) {
                put4.put("spacing", Float.valueOf(spacing.floatValue()));
            }
            Integer baseline = noteTextStyle.getBaseline();
            if (baseline != null) {
                put4.put("baseline", baseline.intValue());
            }
            NotePenColor color = noteTextStyle.getColor();
            if (color != null) {
                put4.put("color", color.name());
            }
            Integer inkArgb = noteTextStyle.getInkArgb();
            if (inkArgb != null) {
                put4.put("inkArgb", inkArgb.intValue());
            }
            GridAlignment alignment = noteTextStyle.getAlignment();
            if (alignment != null) {
                put4.put("alignment", alignment.name());
            }
            Integer indent = noteTextStyle.getIndent();
            if (indent != null) {
                put4.put("indent", indent.intValue());
            }
            if (noteTextStyle.getLineLayout()) {
                put4.put("lineLayout", true);
            }
            arrayList4.add(put4);
        }
        return put3.put("spans", new JSONArray((Collection) arrayList4));
    }

    public final NoteFormatting decode(JSONObject o, int length) {
        LinkedHashMap linkedHashMap;
        GridAlignment valueOf;
        ArrayList arrayList;
        Integer num;
        Float f;
        Integer num2;
        Integer num3;
        Intrinsics.checkNotNullParameter(o, "o");
        JSONArray optJSONArray = o.optJSONArray("alignments");
        if (optJSONArray == null) {
            optJSONArray = new JSONArray();
        }
        JSONArray optJSONArray2 = o.optJSONArray("spans");
        if (optJSONArray2 == null) {
            optJSONArray2 = new JSONArray();
        }
        JSONObject optJSONObject = o.optJSONObject("glyphs");
        int i = 10;
        int i2 = 0;
        String str = "Failed requirement.";
        if (optJSONObject == null) {
            linkedHashMap = null;
        } else {
            if (optJSONObject.length() > 256) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            Iterator<String> keys = optJSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(keys, "keys(...)");
            Sequence asSequence = SequencesKt.asSequence(keys);
            linkedHashMap = new LinkedHashMap();
            Iterator it = asSequence.iterator();
            while (it.hasNext()) {
                String str2 = (String) it.next();
                if (str2.length() != 1 || CharsKt.isWhitespace(str2.charAt(i2)) || NotePagination.INSTANCE.invisible(str2.charAt(i2))) {
                    throw new IllegalArgumentException(str.toString());
                }
                JSONArray jSONArray = optJSONObject.getJSONArray(str2);
                int length2 = jSONArray.length();
                if (1 > length2 || length2 >= 129) {
                    throw new IllegalArgumentException(str.toString());
                }
                Intrinsics.checkNotNull(str2);
                Character valueOf2 = Character.valueOf(StringsKt.single(str2));
                IntRange until = RangesKt.until(i2, jSONArray.length());
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(until, i));
                Iterator<Integer> it2 = until.iterator();
                while (it2.hasNext()) {
                    JSONArray jSONArray2 = jSONArray.getJSONArray(((IntIterator) it2).nextInt());
                    int length3 = jSONArray2.length();
                    if (2 > length3 || length3 >= 4097) {
                        throw new IllegalArgumentException(str.toString());
                    }
                    IntRange until2 = RangesKt.until(i2, jSONArray2.length());
                    ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(until2, i));
                    Iterator<Integer> it3 = until2.iterator();
                    while (it3.hasNext()) {
                        JSONArray jSONArray3 = jSONArray2.getJSONArray(((IntIterator) it3).nextInt());
                        JSONObject jSONObject = optJSONObject;
                        if (jSONArray3.length() != 2) {
                            throw new IllegalArgumentException(str.toString());
                        }
                        String str3 = str;
                        Iterator it4 = it;
                        Iterator<Integer> it5 = it3;
                        PenPoint penPoint = new PenPoint((float) jSONArray3.getDouble(0), (float) jSONArray3.getDouble(1));
                        if (Math.abs(penPoint.getX()) <= Float.MAX_VALUE && Math.abs(penPoint.getY()) <= Float.MAX_VALUE) {
                            float x = penPoint.getX();
                            if (0.0f <= x && x <= 1.0f) {
                                float y = penPoint.getY();
                                if (0.0f <= y && y <= 1.0f) {
                                    arrayList3.add(penPoint);
                                    it3 = it5;
                                    optJSONObject = jSONObject;
                                    str = str3;
                                    it = it4;
                                }
                            }
                        }
                        throw new IllegalArgumentException(str3.toString());
                    }
                    arrayList2.add(new PenStroke(arrayList3, null, null, 0, 14, null));
                    optJSONObject = optJSONObject;
                    str = str;
                    i = 10;
                    i2 = 0;
                }
                JSONObject jSONObject2 = optJSONObject;
                Pair m451to = TuplesKt.m451to(valueOf2, arrayList2);
                linkedHashMap.put(m451to.getFirst(), m451to.getSecond());
                optJSONObject = jSONObject2;
                i = 10;
                i2 = 0;
            }
        }
        String str4 = str;
        if (linkedHashMap == null) {
            linkedHashMap = MapsKt.emptyMap();
        }
        Map map = linkedHashMap;
        IntRange until3 = RangesKt.until(0, optJSONArray2.length());
        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(until3, 10));
        Iterator<Integer> it6 = until3.iterator();
        while (it6.hasNext()) {
            JSONObject jSONObject3 = optJSONArray2.getJSONObject(((IntIterator) it6).nextInt());
            int i3 = jSONObject3.getInt("start");
            int i4 = jSONObject3.getInt("end");
            JSONArray optJSONArray3 = jSONObject3.optJSONArray("fonts");
            if (optJSONArray3 != null) {
                IntRange until4 = RangesKt.until(0, optJSONArray3.length());
                ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(until4, 10));
                Iterator<Integer> it7 = until4.iterator();
                while (it7.hasNext()) {
                    String string = optJSONArray3.getString(((IntIterator) it7).nextInt());
                    Intrinsics.checkNotNull(string);
                    if (StringsKt.isBlank(string)) {
                        throw new IllegalArgumentException(str4.toString());
                    }
                    arrayList5.add(string);
                }
                ArrayList arrayList6 = arrayList5;
                if (arrayList6.isEmpty() || CollectionsKt.distinct(arrayList6).size() != arrayList6.size()) {
                    throw new IllegalArgumentException(str4.toString());
                }
                arrayList = arrayList6;
            } else {
                arrayList = null;
            }
            if (jSONObject3.has("size")) {
                Integer valueOf3 = Integer.valueOf(jSONObject3.getInt("size"));
                int intValue = valueOf3.intValue();
                if (10 > intValue || intValue >= 501) {
                    throw new IllegalArgumentException(str4.toString());
                }
                Unit unit = Unit.INSTANCE;
                num = valueOf3;
            } else {
                num = null;
            }
            if (jSONObject3.has("spacing")) {
                Float valueOf4 = Float.valueOf((float) jSONObject3.getDouble("spacing"));
                float floatValue = valueOf4.floatValue();
                if (Math.abs(floatValue) > Float.MAX_VALUE || -20.0f > floatValue || floatValue > 50.0f) {
                    throw new IllegalArgumentException(str4.toString());
                }
                Unit unit2 = Unit.INSTANCE;
                f = valueOf4;
            } else {
                f = null;
            }
            if (jSONObject3.has("baseline")) {
                Integer valueOf5 = Integer.valueOf(jSONObject3.getInt("baseline"));
                int intValue2 = valueOf5.intValue();
                if (intValue2 < 0 || intValue2 >= 201) {
                    throw new IllegalArgumentException(str4.toString());
                }
                Unit unit3 = Unit.INSTANCE;
                num2 = valueOf5;
            } else {
                num2 = null;
            }
            String optString = jSONObject3.optString("color");
            Intrinsics.checkNotNull(optString);
            if (optString.length() <= 0) {
                optString = null;
            }
            NotePenColor valueOf6 = optString != null ? NotePenColor.valueOf(optString) : null;
            String optString2 = jSONObject3.optString("alignment");
            Intrinsics.checkNotNull(optString2);
            if (optString2.length() <= 0) {
                optString2 = null;
            }
            GridAlignment valueOf7 = optString2 != null ? GridAlignment.valueOf(optString2) : null;
            if (jSONObject3.has("indent")) {
                Integer valueOf8 = Integer.valueOf(jSONObject3.getInt("indent"));
                int intValue3 = valueOf8.intValue();
                if (intValue3 < 0 || intValue3 >= 6) {
                    throw new IllegalArgumentException(str4.toString());
                }
                Unit unit4 = Unit.INSTANCE;
                num3 = valueOf8;
            } else {
                num3 = null;
            }
            NoteTextStyle noteTextStyle = new NoteTextStyle(i3, i4, arrayList, num, f, num2, valueOf6, valueOf7, num3, jSONObject3.optBoolean("lineLayout"), jSONObject3.has("inkArgb") ? Integer.valueOf(jSONObject3.getInt("inkArgb")) : null);
            if (noteTextStyle.getStart() < 0 || noteTextStyle.getEnd() <= noteTextStyle.getStart() || noteTextStyle.getEnd() > length) {
                throw new IllegalArgumentException(str4.toString());
            }
            if (noteTextStyle.getInkArgb() != null && (noteTextStyle.getColor() == null || (noteTextStyle.getInkArgb().intValue() >>> 24) != 255)) {
                throw new IllegalArgumentException(str4.toString());
            }
            arrayList4.add(noteTextStyle);
        }
        ArrayList arrayList7 = arrayList4;
        IntRange until5 = RangesKt.until(0, optJSONArray.length());
        ArrayList arrayList8 = new ArrayList(CollectionsKt.collectionSizeOrDefault(until5, 10));
        Iterator<Integer> it8 = until5.iterator();
        while (it8.hasNext()) {
            int nextInt = ((IntIterator) it8).nextInt();
            if (optJSONArray.isNull(nextInt)) {
                valueOf = null;
            } else {
                String string2 = optJSONArray.getString(nextInt);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                valueOf = GridAlignment.valueOf(string2);
            }
            arrayList8.add(valueOf);
        }
        String optString3 = o.optString("formulaMode", "Plain");
        Intrinsics.checkNotNullExpressionValue(optString3, "optString(...)");
        return new NoteFormatting(arrayList7, arrayList8, NoteFormulaMode.valueOf(optString3), decode$offset(o, "normalOffset"), decode$offset(o, "superscriptOffset"), decode$offset(o, "subscriptOffset"), map);
    }

    private static final float decode$offset(JSONObject jSONObject, String str) {
        float optDouble = (float) jSONObject.optDouble(str, 0.0d);
        if (Math.abs(optDouble) > Float.MAX_VALUE || -50.0f > optDouble || optDouble > 50.0f) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        return optDouble;
    }
}
