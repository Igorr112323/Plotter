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
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: NoteFormattingJson.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u00052\u0006\u0010\u0007\u001a\u00020\bJ\u0016\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\f¨\u0006\r"}, m444d2 = {"Lcom/example/xie/workbench/writing/NoteFormattingJson;", "", "<init>", "()V", "encode", "Lorg/json/JSONObject;", "kotlin.jvm.PlatformType", OperatorName.ENDPATH, "Lcom/example/xie/workbench/writing/NoteFormatting;", "decode", "o", "length", "", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final class NoteFormattingJson {
    public static final int $stable = 0;
    public static final NoteFormattingJson INSTANCE = new NoteFormattingJson();

    private NoteFormattingJson() {
    }

    public final JSONObject encode(NoteFormatting n) throws JSONException {
        Object objName;
        Intrinsics.checkNotNullParameter(n, "n");
        JSONObject jSONObjectPut = new JSONObject().put("formulaMode", n.getFormulaMode().name());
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
        JSONObject jSONObjectPut2 = jSONObjectPut.put("glyphs", new JSONObject(linkedHashMap2)).put("normalOffset", Float.valueOf(n.getNormalOffset())).put("superscriptOffset", Float.valueOf(n.getSuperscriptOffset())).put("subscriptOffset", Float.valueOf(n.getSubscriptOffset()));
        List<GridAlignment> alignments = n.getAlignments();
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(alignments, 10));
        for (GridAlignment gridAlignment : alignments) {
            if (gridAlignment == null || (objName = gridAlignment.name()) == null) {
                objName = JSONObject.NULL;
            }
            arrayList3.add(objName);
        }
        JSONObject jSONObjectPut3 = jSONObjectPut2.put("alignments", new JSONArray((Collection) arrayList3));
        List<NoteTextStyle> spans = n.getSpans();
        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(spans, 10));
        for (NoteTextStyle noteTextStyle : spans) {
            JSONObject jSONObjectPut4 = new JSONObject().put("start", noteTextStyle.getStart()).put("end", noteTextStyle.getEnd());
            List<String> fonts = noteTextStyle.getFonts();
            if (fonts != null) {
                jSONObjectPut4.put("fonts", new JSONArray((Collection) fonts));
            }
            Integer size = noteTextStyle.getSize();
            if (size != null) {
                jSONObjectPut4.put("size", size.intValue());
            }
            Float spacing = noteTextStyle.getSpacing();
            if (spacing != null) {
                jSONObjectPut4.put("spacing", Float.valueOf(spacing.floatValue()));
            }
            Integer baseline = noteTextStyle.getBaseline();
            if (baseline != null) {
                jSONObjectPut4.put("baseline", baseline.intValue());
            }
            NotePenColor color = noteTextStyle.getColor();
            if (color != null) {
                jSONObjectPut4.put("color", color.name());
            }
            Integer inkArgb = noteTextStyle.getInkArgb();
            if (inkArgb != null) {
                jSONObjectPut4.put("inkArgb", inkArgb.intValue());
            }
            GridAlignment alignment = noteTextStyle.getAlignment();
            if (alignment != null) {
                jSONObjectPut4.put("alignment", alignment.name());
            }
            Integer indent = noteTextStyle.getIndent();
            if (indent != null) {
                jSONObjectPut4.put("indent", indent.intValue());
            }
            if (noteTextStyle.getLineLayout()) {
                jSONObjectPut4.put("lineLayout", true);
            }
            arrayList4.add(jSONObjectPut4);
        }
        return jSONObjectPut3.put("spans", new JSONArray((Collection) arrayList4));
    }

    public final NoteFormatting decode(JSONObject o, int length) {
        LinkedHashMap linkedHashMapEmptyMap;
        GridAlignment gridAlignmentValueOf;
        ArrayList arrayList;
        Integer num;
        Float f;
        Integer num2;
        Integer num3;
        Intrinsics.checkNotNullParameter(o, "o");
        JSONArray jSONArrayOptJSONArray = o.optJSONArray("alignments");
        if (jSONArrayOptJSONArray == null) {
            jSONArrayOptJSONArray = new JSONArray();
        }
        JSONArray jSONArrayOptJSONArray2 = o.optJSONArray("spans");
        if (jSONArrayOptJSONArray2 == null) {
            jSONArrayOptJSONArray2 = new JSONArray();
        }
        JSONObject jSONObjectOptJSONObject = o.optJSONObject("glyphs");
        int i = 10;
        int i2 = 0;
        String str = "Failed requirement.";
        if (jSONObjectOptJSONObject == null) {
            linkedHashMapEmptyMap = null;
        } else {
            if (jSONObjectOptJSONObject.length() > 256) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            Sequence sequenceAsSequence = SequencesKt.asSequence(itKeys);
            linkedHashMapEmptyMap = new LinkedHashMap();
            Iterator it = sequenceAsSequence.iterator();
            while (it.hasNext()) {
                String str2 = (String) it.next();
                if (str2.length() != 1 || CharsKt.isWhitespace(str2.charAt(i2)) || NotePagination.INSTANCE.invisible(str2.charAt(i2))) {
                    throw new IllegalArgumentException(str.toString());
                }
                JSONArray jSONArray = jSONObjectOptJSONObject.getJSONArray(str2);
                int length2 = jSONArray.length();
                if (1 > length2 || length2 >= 129) {
                    throw new IllegalArgumentException(str.toString());
                }
                Intrinsics.checkNotNull(str2);
                Character chValueOf = Character.valueOf(StringsKt.single(str2));
                IntRange intRangeUntil = RangesKt.until(i2, jSONArray.length());
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil, i));
                Iterator<Integer> it2 = intRangeUntil.iterator();
                while (it2.hasNext()) {
                    JSONArray jSONArray2 = jSONArray.getJSONArray(((IntIterator) it2).nextInt());
                    int length3 = jSONArray2.length();
                    if (2 > length3 || length3 >= 4097) {
                        throw new IllegalArgumentException(str.toString());
                    }
                    IntRange intRangeUntil2 = RangesKt.until(i2, jSONArray2.length());
                    ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil2, i));
                    Iterator<Integer> it3 = intRangeUntil2.iterator();
                    while (it3.hasNext()) {
                        JSONArray jSONArray3 = jSONArray2.getJSONArray(((IntIterator) it3).nextInt());
                        JSONObject jSONObject = jSONObjectOptJSONObject;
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
                                    jSONObjectOptJSONObject = jSONObject;
                                    str = str3;
                                    it = it4;
                                }
                            }
                        }
                        throw new IllegalArgumentException(str3.toString());
                    }
                    arrayList2.add(new PenStroke(arrayList3, null, null, 0, 14, null));
                    jSONObjectOptJSONObject = jSONObjectOptJSONObject;
                    str = str;
                    i = 10;
                    i2 = 0;
                }
                JSONObject jSONObject2 = jSONObjectOptJSONObject;
                Pair pairM451to = TuplesKt.m451to(chValueOf, arrayList2);
                linkedHashMapEmptyMap.put(pairM451to.getFirst(), pairM451to.getSecond());
                jSONObjectOptJSONObject = jSONObject2;
                i = 10;
                i2 = 0;
            }
        }
        String str4 = str;
        if (linkedHashMapEmptyMap == null) {
            linkedHashMapEmptyMap = MapsKt.emptyMap();
        }
        Map map = linkedHashMapEmptyMap;
        IntRange intRangeUntil3 = RangesKt.until(0, jSONArrayOptJSONArray2.length());
        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil3, 10));
        Iterator<Integer> it6 = intRangeUntil3.iterator();
        while (it6.hasNext()) {
            JSONObject jSONObject3 = jSONArrayOptJSONArray2.getJSONObject(((IntIterator) it6).nextInt());
            int i3 = jSONObject3.getInt("start");
            int i4 = jSONObject3.getInt("end");
            JSONArray jSONArrayOptJSONArray3 = jSONObject3.optJSONArray("fonts");
            if (jSONArrayOptJSONArray3 != null) {
                IntRange intRangeUntil4 = RangesKt.until(0, jSONArrayOptJSONArray3.length());
                ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil4, 10));
                Iterator<Integer> it7 = intRangeUntil4.iterator();
                while (it7.hasNext()) {
                    String string = jSONArrayOptJSONArray3.getString(((IntIterator) it7).nextInt());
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
                Integer numValueOf = Integer.valueOf(jSONObject3.getInt("size"));
                int iIntValue = numValueOf.intValue();
                if (10 > iIntValue || iIntValue >= 501) {
                    throw new IllegalArgumentException(str4.toString());
                }
                Unit unit = Unit.INSTANCE;
                num = numValueOf;
            } else {
                num = null;
            }
            if (jSONObject3.has("spacing")) {
                Float fValueOf = Float.valueOf((float) jSONObject3.getDouble("spacing"));
                float fFloatValue = fValueOf.floatValue();
                if (Math.abs(fFloatValue) > Float.MAX_VALUE || -20.0f > fFloatValue || fFloatValue > 50.0f) {
                    throw new IllegalArgumentException(str4.toString());
                }
                Unit unit2 = Unit.INSTANCE;
                f = fValueOf;
            } else {
                f = null;
            }
            if (jSONObject3.has("baseline")) {
                Integer numValueOf2 = Integer.valueOf(jSONObject3.getInt("baseline"));
                int iIntValue2 = numValueOf2.intValue();
                if (iIntValue2 < 0 || iIntValue2 >= 201) {
                    throw new IllegalArgumentException(str4.toString());
                }
                Unit unit3 = Unit.INSTANCE;
                num2 = numValueOf2;
            } else {
                num2 = null;
            }
            String strOptString = jSONObject3.optString("color");
            Intrinsics.checkNotNull(strOptString);
            if (strOptString.length() <= 0) {
                strOptString = null;
            }
            NotePenColor notePenColorValueOf = strOptString != null ? NotePenColor.valueOf(strOptString) : null;
            String strOptString2 = jSONObject3.optString("alignment");
            Intrinsics.checkNotNull(strOptString2);
            if (strOptString2.length() <= 0) {
                strOptString2 = null;
            }
            GridAlignment gridAlignmentValueOf2 = strOptString2 != null ? GridAlignment.valueOf(strOptString2) : null;
            if (jSONObject3.has("indent")) {
                Integer numValueOf3 = Integer.valueOf(jSONObject3.getInt("indent"));
                int iIntValue3 = numValueOf3.intValue();
                if (iIntValue3 < 0 || iIntValue3 >= 6) {
                    throw new IllegalArgumentException(str4.toString());
                }
                Unit unit4 = Unit.INSTANCE;
                num3 = numValueOf3;
            } else {
                num3 = null;
            }
            NoteTextStyle noteTextStyle = new NoteTextStyle(i3, i4, arrayList, num, f, num2, notePenColorValueOf, gridAlignmentValueOf2, num3, jSONObject3.optBoolean("lineLayout"), jSONObject3.has("inkArgb") ? Integer.valueOf(jSONObject3.getInt("inkArgb")) : null);
            if (noteTextStyle.getStart() < 0 || noteTextStyle.getEnd() <= noteTextStyle.getStart() || noteTextStyle.getEnd() > length) {
                throw new IllegalArgumentException(str4.toString());
            }
            if (noteTextStyle.getInkArgb() != null && (noteTextStyle.getColor() == null || (noteTextStyle.getInkArgb().intValue() >>> 24) != 255)) {
                throw new IllegalArgumentException(str4.toString());
            }
            arrayList4.add(noteTextStyle);
        }
        ArrayList arrayList7 = arrayList4;
        IntRange intRangeUntil5 = RangesKt.until(0, jSONArrayOptJSONArray.length());
        ArrayList arrayList8 = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil5, 10));
        Iterator<Integer> it8 = intRangeUntil5.iterator();
        while (it8.hasNext()) {
            int iNextInt = ((IntIterator) it8).nextInt();
            if (jSONArrayOptJSONArray.isNull(iNextInt)) {
                gridAlignmentValueOf = null;
            } else {
                String string2 = jSONArrayOptJSONArray.getString(iNextInt);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                gridAlignmentValueOf = GridAlignment.valueOf(string2);
            }
            arrayList8.add(gridAlignmentValueOf);
        }
        String strOptString3 = o.optString("formulaMode", "Plain");
        Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
        return new NoteFormatting(arrayList7, arrayList8, NoteFormulaMode.valueOf(strOptString3), decode$offset(o, "normalOffset"), decode$offset(o, "superscriptOffset"), decode$offset(o, "subscriptOffset"), map);
    }

    private static final float decode$offset(JSONObject jSONObject, String str) {
        float fOptDouble = (float) jSONObject.optDouble(str, 0.0d);
        if (Math.abs(fOptDouble) > Float.MAX_VALUE || -50.0f > fOptDouble || fOptDouble > 50.0f) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        return fOptDouble;
    }
}
