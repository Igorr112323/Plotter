package com.example.xie.workbench.writing;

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
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import org.bouncycastle.i18n.TextBundle;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: BundledFonts.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00052\u0006\u0010\t\u001a\u00020\n¨\u0006\u000b"}, m444d2 = {"Lcom/example/xie/workbench/writing/FormulaSymbols;", "", "<init>", "()V", "decode", "", "", "", "Lcom/example/xie/workbench/writing/PenStroke;", TextBundle.TEXT_ENTRY, "", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final class FormulaSymbols {
    public static final int $stable = 0;
    public static final FormulaSymbols INSTANCE = new FormulaSymbols();

    private FormulaSymbols() {
    }

    public final Map<Character, List<PenStroke>> decode(String text) throws JSONException {
        Intrinsics.checkNotNullParameter(text, "text");
        JSONObject jSONObject = new JSONObject(text);
        Iterator<String> itKeys = jSONObject.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        Sequence<String> sequenceAsSequence = SequencesKt.asSequence(itKeys);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (String str : sequenceAsSequence) {
            JSONArray jSONArray = jSONObject.getJSONArray(str);
            Intrinsics.checkNotNull(str);
            Character chValueOf = Character.valueOf(StringsKt.single(str));
            IntRange intRangeUntil = RangesKt.until(0, jSONArray.length());
            int i = 10;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil, 10));
            Iterator<Integer> it = intRangeUntil.iterator();
            while (it.hasNext()) {
                JSONArray jSONArray2 = jSONArray.getJSONArray(((IntIterator) it).nextInt());
                IntRange intRangeUntil2 = RangesKt.until(0, jSONArray2.length());
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil2, i));
                Iterator<Integer> it2 = intRangeUntil2.iterator();
                while (it2.hasNext()) {
                    JSONArray jSONArray3 = jSONArray2.getJSONArray(((IntIterator) it2).nextInt());
                    arrayList2.add(new PenPoint((float) jSONArray3.getDouble(0), (float) jSONArray3.getDouble(1)));
                    jSONArray2 = jSONArray2;
                }
                arrayList.add(new PenStroke(arrayList2, null, null, 0, 14, null));
                i = 10;
            }
            Pair pairM451to = TuplesKt.m451to(chValueOf, arrayList);
            linkedHashMap.put(pairM451to.getFirst(), pairM451to.getSecond());
        }
        return linkedHashMap;
    }
}
