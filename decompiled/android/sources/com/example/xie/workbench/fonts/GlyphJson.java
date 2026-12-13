package com.example.xie.workbench.fonts;

import com.example.xie.workbench.writing.PenPoint;
import com.example.xie.workbench.writing.PenStroke;
import com.tom_roush.pdfbox.pdmodel.common.PDPageLabelRange;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.CharsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: FontProjects.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0004\u001a\u00020\u00052\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\u0007J\"\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005J\u0014\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\tJ\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0010\u001a\u00020\r¨\u0006\u0011"}, m444d2 = {"Lcom/example/xie/workbench/fonts/GlyphJson;", "", "<init>", "()V", "encodeMap", "Lorg/json/JSONObject;", "glyphs", "", "", "", "Lcom/example/xie/workbench/writing/PenStroke;", "decodeMap", "encode", "Lorg/json/JSONArray;", "strokes", "decode", PDPageLabelRange.STYLE_LETTERS_LOWER, "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final class GlyphJson {
    public static final int $stable = 0;
    public static final GlyphJson INSTANCE = new GlyphJson();

    private GlyphJson() {
    }

    public final JSONObject encodeMap(Map<Character, ? extends List<PenStroke>> glyphs) throws JSONException {
        Intrinsics.checkNotNullParameter(glyphs, "glyphs");
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry<Character, ? extends List<PenStroke>> entry : glyphs.entrySet()) {
            jSONObject.put(String.valueOf(entry.getKey().charValue()), INSTANCE.encode(entry.getValue()));
        }
        return jSONObject;
    }

    public final Map<Character, List<PenStroke>> decodeMap(JSONObject glyphs) throws JSONException {
        LinkedHashMap linkedHashMap;
        if (glyphs != null) {
            Iterator<String> itKeys = glyphs.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            Sequence<String> sequenceAsSequence = SequencesKt.asSequence(itKeys);
            linkedHashMap = new LinkedHashMap();
            for (String str : sequenceAsSequence) {
                if (str.length() != 1 || CharsKt.isSurrogate(str.charAt(0))) {
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
                Character chValueOf = Character.valueOf(str.charAt(0));
                GlyphJson glyphJson = INSTANCE;
                JSONArray jSONArray = glyphs.getJSONArray(str);
                Intrinsics.checkNotNullExpressionValue(jSONArray, "getJSONArray(...)");
                Pair pairM451to = TuplesKt.m451to(chValueOf, glyphJson.decode(jSONArray));
                linkedHashMap.put(pairM451to.getFirst(), pairM451to.getSecond());
            }
        } else {
            linkedHashMap = null;
        }
        return linkedHashMap == null ? MapsKt.emptyMap() : linkedHashMap;
    }

    public final JSONArray encode(List<PenStroke> strokes) {
        Intrinsics.checkNotNullParameter(strokes, "strokes");
        JSONArray jSONArray = new JSONArray();
        for (PenStroke penStroke : strokes) {
            JSONArray jSONArray2 = new JSONArray();
            for (PenPoint penPoint : penStroke.getPoints()) {
                jSONArray2.put(new JSONArray().put(Float.valueOf(penPoint.getX())).put(Float.valueOf(penPoint.getY())));
            }
            jSONArray.put(jSONArray2);
        }
        return jSONArray;
    }

    public final List<PenStroke> decode(JSONArray a) throws JSONException {
        Intrinsics.checkNotNullParameter(a, "a");
        if (a.length() > 512) {
            throw new IllegalArgumentException("笔画过多".toString());
        }
        IntRange intRangeUntil = RangesKt.until(0, a.length());
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil, 10));
        Iterator<Integer> it = intRangeUntil.iterator();
        while (it.hasNext()) {
            JSONArray jSONArray = a.getJSONArray(((IntIterator) it).nextInt());
            int length = jSONArray.length();
            if (2 > length || length >= 10001) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            IntRange intRangeUntil2 = RangesKt.until(0, jSONArray.length());
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil2, 10));
            Iterator<Integer> it2 = intRangeUntil2.iterator();
            while (it2.hasNext()) {
                JSONArray jSONArray2 = jSONArray.getJSONArray(((IntIterator) it2).nextInt());
                float f = (float) jSONArray2.getDouble(0);
                float f2 = (float) jSONArray2.getDouble(1);
                if (Math.abs(f) > Float.MAX_VALUE || Math.abs(f2) > Float.MAX_VALUE || 0.0f > f || f > 1.0f || 0.0f > f2 || f2 > 1.0f) {
                    throw new IllegalArgumentException("笔画坐标超出字格".toString());
                }
                arrayList2.add(new PenPoint(f, f2));
            }
            arrayList.add(new PenStroke(arrayList2, null, null, 0, 14, null));
        }
        return arrayList;
    }
}
