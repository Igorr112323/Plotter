package com.example.xie.workbench.writing;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: WritingEffectsJson.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0005¨\u0006\n"}, m444d2 = {"Lcom/example/xie/workbench/writing/WritingEffectsJson;", "", "<init>", "()V", "encode", "Lorg/json/JSONObject;", "e", "Lcom/example/xie/workbench/writing/WritingEffects;", "decode", "o", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final class WritingEffectsJson {
    public static final int $stable = 0;
    public static final WritingEffectsJson INSTANCE = new WritingEffectsJson();

    private WritingEffectsJson() {
    }

    public final JSONObject encode(WritingEffects e) throws JSONException {
        Intrinsics.checkNotNullParameter(e, "e");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("seed", e.getSeed());
        jSONObject.put("baseline", e.getBaseline());
        jSONObject.put("jitter", e.getJitter());
        jSONObject.put("lineStart", Float.valueOf(e.getLineStart()));
        jSONObject.put("lineEnd", Float.valueOf(e.getLineEnd()));
        jSONObject.put("sizeMin", e.getSizeMin());
        jSONObject.put("sizeMax", e.getSizeMax());
        jSONObject.put("spacingMin", e.getSpacingMin());
        jSONObject.put("spacingMax", e.getSpacingMax());
        jSONObject.put("horizontalMin", e.getHorizontalMin());
        jSONObject.put("horizontalMax", e.getHorizontalMax());
        jSONObject.put("verticalMin", e.getVerticalMin());
        jSONObject.put("verticalMax", e.getVerticalMax());
        jSONObject.put("rotationMin", e.getRotationMin());
        jSONObject.put("rotationMax", e.getRotationMax());
        jSONObject.put("naturalness", e.getNaturalness());
        jSONObject.put("widthCharacters", e.getWidthCharacters());
        jSONObject.put("leftIncrease", Float.valueOf(e.getLeftIncrease()));
        jSONObject.put("rightIncrease", Float.valueOf(e.getRightIncrease()));
        jSONObject.put("fontSeed", e.getFontSeed());
        jSONObject.put("pathMode", e.getPathMode().name());
        jSONObject.put("chineseCursiveStyle", e.getChineseCursiveStyle().name());
        JSONObject jSONObjectPut = new JSONObject().put("enabled", e.getStrokeConnections().getEnabled()).put("frequency", e.getStrokeConnections().getFrequency());
        EnumEntries<StrokeConnectionRule> entries = StrokeConnectionRule.getEntries();
        ArrayList arrayList = new ArrayList();
        for (StrokeConnectionRule strokeConnectionRule : entries) {
            if (e.getStrokeConnections().getRules().contains(strokeConnectionRule)) {
                arrayList.add(strokeConnectionRule);
            }
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(((StrokeConnectionRule) it.next()).name());
        }
        jSONObject.put("strokeConnections", jSONObjectPut.put("rules", new JSONArray((Collection) arrayList3)));
        for (CursiveLanguage cursiveLanguage : CursiveLanguage.getEntries()) {
            CursiveSetting cursiveSetting = cursiveLanguage.setting(e);
            jSONObject.put(cursiveLanguage.getKey() + "CursiveEnabled", cursiveSetting.getEnabled());
            jSONObject.put(cursiveLanguage.getKey() + "CursiveFrequency", cursiveSetting.getFrequency());
        }
        return jSONObject;
    }

    private static final int decode$int(JSONObject jSONObject, String str, int i, int i2) throws JSONException {
        double d = jSONObject.getDouble(str);
        if (Math.abs(d) > Double.MAX_VALUE || d % 1.0d != 0.0d || d < i || d > i2) {
            throw new IllegalArgumentException((str + " 无效").toString());
        }
        return (int) d;
    }

    private static final float decode$float(JSONObject jSONObject, String str, float f, float f2) {
        float f3 = (float) jSONObject.getDouble(str);
        if (Math.abs(f3) > Float.MAX_VALUE || f > f3 || f3 > f2) {
            throw new IllegalArgumentException((str + " 无效").toString());
        }
        return f3;
    }

    public final WritingEffects decode(JSONObject o) throws JSONException {
        String str;
        TextGlyphPathMode textGlyphPathModeValueOf;
        ChineseCursiveConnectionStyle chineseCursiveConnectionStyleValueOf;
        StrokeConnections strokeConnections;
        Intrinsics.checkNotNullParameter(o, "o");
        int iDecode$int = decode$int(o, "seed", Integer.MIN_VALUE, Integer.MAX_VALUE);
        int iDecode$int2 = decode$int(o, "baseline", 0, 200);
        int iDecode$int3 = decode$int(o, "jitter", 0, 100);
        float fDecode$float = decode$float(o, "lineStart", 0.0f, 1000.0f);
        float fDecode$float2 = decode$float(o, "lineEnd", 0.0f, 1000.0f);
        int iDecode$int4 = decode$int(o, "sizeMin", 0, 500);
        int iDecode$int5 = decode$int(o, "sizeMax", 0, 500);
        int iDecode$int6 = decode$int(o, "spacingMin", 0, 500);
        int iDecode$int7 = decode$int(o, "spacingMax", 0, 500);
        int iDecode$int8 = decode$int(o, "horizontalMin", 0, 500);
        int iDecode$int9 = decode$int(o, "horizontalMax", 0, 500);
        int iDecode$int10 = decode$int(o, "verticalMin", 0, 500);
        int iDecode$int11 = decode$int(o, "verticalMax", 0, 500);
        int iDecode$int12 = decode$int(o, "rotationMin", -180, 180);
        int iDecode$int13 = decode$int(o, "rotationMax", -180, 180);
        int iDecode$int14 = decode$int(o, "naturalness", 0, 100);
        String string = o.getString("widthCharacters");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        WritingEffects writingEffects = new WritingEffects(iDecode$int, iDecode$int2, iDecode$int3, fDecode$float, fDecode$float2, iDecode$int4, iDecode$int5, iDecode$int6, iDecode$int7, iDecode$int8, iDecode$int9, iDecode$int10, iDecode$int11, iDecode$int12, iDecode$int13, iDecode$int14, string, decode$float(o, "leftIncrease", -50.0f, 100.0f), decode$float(o, "rightIncrease", -50.0f, 100.0f), o.has("fontSeed") ? decode$int(o, "fontSeed", Integer.MIN_VALUE, Integer.MAX_VALUE) : 20260910, false, 0, false, 0, null, false, 0, false, 0, false, 0, false, 0, false, 0, null, null, -1048576, 31, null);
        for (CursiveLanguage cursiveLanguage : CursiveLanguage.getEntries()) {
            String str2 = cursiveLanguage.getKey() + "CursiveEnabled";
            String str3 = cursiveLanguage.getKey() + "CursiveFrequency";
            writingEffects = cursiveLanguage.update(writingEffects, new CursiveSetting(o.has(str2) ? o.getBoolean(str2) : false, o.has(str3) ? decode$int(o, str3, 0, 100) : 70));
        }
        if (o.has("pathMode")) {
            String string2 = o.getString("pathMode");
            str = "getString(...)";
            Intrinsics.checkNotNullExpressionValue(string2, str);
            textGlyphPathModeValueOf = TextGlyphPathMode.valueOf(string2);
        } else {
            str = "getString(...)";
            textGlyphPathModeValueOf = TextGlyphPathMode.Auto;
        }
        TextGlyphPathMode textGlyphPathMode = textGlyphPathModeValueOf;
        if (o.has("chineseCursiveStyle")) {
            String string3 = o.getString("chineseCursiveStyle");
            Intrinsics.checkNotNullExpressionValue(string3, str);
            chineseCursiveConnectionStyleValueOf = ChineseCursiveConnectionStyle.valueOf(string3);
        } else {
            chineseCursiveConnectionStyleValueOf = ChineseCursiveConnectionStyle.ShortLink;
        }
        ChineseCursiveConnectionStyle chineseCursiveConnectionStyle = chineseCursiveConnectionStyleValueOf;
        if (o.has("strokeConnections")) {
            JSONObject jSONObject = o.getJSONObject("strokeConnections");
            int i = jSONObject.getInt("frequency");
            if (jSONObject.getDouble("frequency") != i) {
                throw new IllegalArgumentException("连笔频率需要整数".toString());
            }
            JSONArray jSONArray = jSONObject.getJSONArray("rules");
            boolean z = jSONObject.getBoolean("enabled");
            IntRange intRangeUntil = RangesKt.until(0, jSONArray.length());
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil, 10));
            Iterator<Integer> it = intRangeUntil.iterator();
            while (it.hasNext()) {
                String string4 = jSONArray.getString(((IntIterator) it).nextInt());
                Intrinsics.checkNotNullExpressionValue(string4, str);
                arrayList.add(StrokeConnectionRule.valueOf(string4));
            }
            strokeConnections = new StrokeConnections(z, i, CollectionsKt.toSet(arrayList));
        } else {
            strokeConnections = new StrokeConnections(false, 0, null, 7, null);
        }
        return WritingEffects.copy$default(writingEffects, 0, 0, 0, 0.0f, 0.0f, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, null, 0.0f, 0.0f, 0, false, 0, false, 0, chineseCursiveConnectionStyle, false, 0, false, 0, false, 0, false, 0, false, 0, textGlyphPathMode, strokeConnections, -16777217, 7, null);
    }
}
