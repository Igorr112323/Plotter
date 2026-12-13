package com.example.xie.workbench.lesson;

import com.example.xie.workbench.CreationMode;
import com.example.xie.workbench.EditorDraft;
import com.example.xie.workbench.machine.CoordinateConfig;
import com.example.xie.workbench.storage.WorkbenchJson;
import com.example.xie.workbench.writing.GridAlignment;
import com.example.xie.workbench.writing.NoteFormatting;
import com.example.xie.workbench.writing.NoteFormattingJson;
import com.example.xie.workbench.writing.PenPoint;
import com.example.xie.workbench.writing.PenStroke;
import com.tom_roush.pdfbox.contentstream.operator.OperatorName;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: LessonJson.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0005J&\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002¨\u0006\u0011"}, m444d2 = {"Lcom/example/xie/workbench/lesson/LessonJson;", "", "<init>", "()V", "encode", "Lorg/json/JSONObject;", "book", "Lcom/example/xie/workbench/lesson/LessonDocument;", "decode", "o", "cuts", "", "", "key", "", "span", "", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final class LessonJson {
    public static final int $stable = 0;
    public static final LessonJson INSTANCE = new LessonJson();

    private LessonJson() {
    }

    public final JSONObject encode(LessonDocument book) throws JSONException {
        Intrinsics.checkNotNullParameter(book, "book");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("activeId", book.getActiveId());
        jSONObject.put("content", book.getContent());
        jSONObject.put("flowIds", new JSONArray((Collection) book.getFlowIds()));
        jSONObject.put("formatting", NoteFormattingJson.INSTANCE.encode(book.getFormatting()));
        List<LessonPage> pages = book.getPages();
        int i = 10;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(pages, 10));
        Iterator it = pages.iterator();
        while (it.hasNext()) {
            LessonPage lessonPage = (LessonPage) it.next();
            JSONObject jSONObject2 = new JSONObject();
            String str = "id";
            jSONObject2.put("id", lessonPage.getId());
            jSONObject2.put("name", lessonPage.getName());
            jSONObject2.put("width", Float.valueOf(lessonPage.getWidth()));
            jSONObject2.put("height", Float.valueOf(lessonPage.getHeight()));
            jSONObject2.put("background", lessonPage.getBackground());
            jSONObject2.put("opacity", Float.valueOf(lessonPage.getBackgroundOpacity()));
            jSONObject2.put("outputBorders", lessonPage.getOutputBorders());
            jSONObject2.put("rotation", lessonPage.getRotation());
            LessonOriginAdjustment originAdjustment = lessonPage.getOriginAdjustment();
            if (originAdjustment != null) {
                jSONObject2.put("originAdjustment", new JSONObject().put("corner", originAdjustment.getCorner()).put("x", Float.valueOf(originAdjustment.getOffset().getX())).put(OperatorName.CURVE_TO_REPLICATE_FINAL_POINT, Float.valueOf(originAdjustment.getOffset().getY())));
            }
            List<LessonElement> elements = lessonPage.getElements();
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(elements, i));
            Iterator it2 = elements.iterator();
            while (it2.hasNext()) {
                LessonElement lessonElement = (LessonElement) it2.next();
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put(str, lessonElement.getId());
                jSONObject3.put("x", Float.valueOf(lessonElement.getX()));
                jSONObject3.put(OperatorName.CURVE_TO_REPLICATE_FINAL_POINT, Float.valueOf(lessonElement.getY()));
                jSONObject3.put("width", Float.valueOf(lessonElement.getWidth()));
                jSONObject3.put("height", Float.valueOf(lessonElement.getHeight()));
                jSONObject3.put("row", lessonElement.getRow());
                jSONObject3.put("column", lessonElement.getColumn());
                jSONObject3.put("rowSpan", lessonElement.getRowSpan());
                jSONObject3.put("columnSpan", lessonElement.getColumnSpan());
                jSONObject3.put("lines", lessonElement.getLines());
                jSONObject3.put("padding", Float.valueOf(lessonElement.getPadding()));
                jSONObject3.put("autoFit", lessonElement.getAutoFit());
                jSONObject3.put("draft", WorkbenchJson.INSTANCE.draftJson$app(lessonElement.getDraft()));
                List<PenStroke> vector = lessonElement.getVector();
                Iterator it3 = it;
                Iterator it4 = it2;
                ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(vector, 10));
                Iterator it5 = vector.iterator();
                while (it5.hasNext()) {
                    List<PenPoint> points = ((PenStroke) it5.next()).getPoints();
                    Iterator it6 = it5;
                    String str2 = str;
                    ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(points, 10));
                    for (Iterator it7 = points.iterator(); it7.hasNext(); it7 = it7) {
                        PenPoint penPoint = (PenPoint) it7.next();
                        arrayList4.add(new JSONArray((Collection) CollectionsKt.listOf((Object[]) new Float[]{Float.valueOf(penPoint.getX()), Float.valueOf(penPoint.getY())})));
                    }
                    arrayList3.add(new JSONArray((Collection) arrayList4));
                    str = str2;
                    it5 = it6;
                }
                jSONObject3.put("vector", new JSONArray((Collection) arrayList3));
                jSONObject3.put("columnCuts", new JSONArray((Collection) lessonElement.getColumnCuts()));
                jSONObject3.put("rowCuts", new JSONArray((Collection) lessonElement.getRowCuts()));
                jSONObject3.put("alignment", lessonElement.getAlignment().name());
                jSONObject3.put("rotation", lessonElement.getRotation());
                arrayList2.add(jSONObject3);
                it = it3;
                it2 = it4;
            }
            jSONObject2.put("elements", new JSONArray((Collection) arrayList2));
            arrayList.add(jSONObject2);
            it = it;
            i = 10;
        }
        jSONObject.put("pages", new JSONArray((Collection) arrayList));
        return jSONObject;
    }

    public final LessonDocument decode(JSONObject o) throws JSONException {
        String str;
        LessonOriginAdjustment lessonOriginAdjustment;
        String str2;
        String str3;
        ArrayList arrayList;
        ArrayList arrayListEmptyList;
        Intrinsics.checkNotNullParameter(o, "o");
        JSONArray jSONArray = o.getJSONArray("pages");
        int length = jSONArray.length();
        if (1 > length || length >= 101) {
            throw new IllegalArgumentException("教案页数需在1–100之间".toString());
        }
        IntRange intRangeUntil = RangesKt.until(0, jSONArray.length());
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil, 10));
        Iterator<Integer> it = intRangeUntil.iterator();
        while (true) {
            String str4 = "getString(...)";
            String str5 = "Failed requirement.";
            if (!it.hasNext()) {
                ArrayList arrayList3 = arrayList2;
                String strOptString = o.optString("activeId");
                Intrinsics.checkNotNull(strOptString);
                String str6 = strOptString.length() > 0 ? strOptString : null;
                String string = o.getString("content");
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                NoteFormattingJson noteFormattingJson = NoteFormattingJson.INSTANCE;
                JSONObject jSONObject = o.getJSONObject("formatting");
                Intrinsics.checkNotNullExpressionValue(jSONObject, "getJSONObject(...)");
                NoteFormatting noteFormattingDecode = noteFormattingJson.decode(jSONObject, o.getString("content").length());
                JSONArray jSONArray2 = o.getJSONArray("flowIds");
                IntRange intRangeUntil2 = RangesKt.until(0, jSONArray2.length());
                ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil2, 10));
                Iterator<Integer> it2 = intRangeUntil2.iterator();
                while (it2.hasNext()) {
                    arrayList4.add(jSONArray2.getString(((IntIterator) it2).nextInt()));
                }
                LessonDocument lessonDocument = new LessonDocument(arrayList3, str6, arrayList4, string, noteFormattingDecode);
                List<LessonPage> pages = lessonDocument.getPages();
                ArrayList arrayList5 = new ArrayList();
                Iterator<T> it3 = pages.iterator();
                while (it3.hasNext()) {
                    CollectionsKt.addAll(arrayList5, ((LessonPage) it3.next()).getElements());
                }
                ArrayList arrayList6 = arrayList5;
                ArrayList arrayList7 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList6, 10));
                Iterator it4 = arrayList6.iterator();
                while (it4.hasNext()) {
                    arrayList7.add(((LessonElement) it4.next()).getId());
                }
                ArrayList arrayList8 = arrayList7;
                if (CollectionsKt.distinct(arrayList8).size() == arrayList8.size()) {
                    List<LessonPage> pages2 = lessonDocument.getPages();
                    ArrayList arrayList9 = new ArrayList(CollectionsKt.collectionSizeOrDefault(pages2, 10));
                    Iterator<T> it5 = pages2.iterator();
                    while (it5.hasNext()) {
                        arrayList9.add(((LessonPage) it5.next()).getId());
                    }
                    if (CollectionsKt.distinct(arrayList9).size() == lessonDocument.getPages().size()) {
                        if (CollectionsKt.distinct(lessonDocument.getFlowIds()).size() == lessonDocument.getFlowIds().size()) {
                            List<String> flowIds = lessonDocument.getFlowIds();
                            if (!(flowIds instanceof Collection) || !flowIds.isEmpty()) {
                                Iterator<T> it6 = flowIds.iterator();
                                while (it6.hasNext()) {
                                    if (arrayList8.contains((String) it6.next())) {
                                    }
                                }
                            }
                            if (lessonDocument.getActiveId() == null || arrayList8.contains(lessonDocument.getActiveId())) {
                                return lessonDocument;
                            }
                            throw new IllegalArgumentException("Failed requirement.".toString());
                        }
                        throw new IllegalArgumentException("Failed requirement.".toString());
                    }
                }
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            JSONObject jSONObject2 = jSONArray.getJSONObject(((IntIterator) it).nextInt());
            JSONArray jSONArray3 = jSONObject2.getJSONArray("elements");
            if (jSONArray3.length() > 3000) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            String str7 = "id";
            String string2 = jSONObject2.getString("id");
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            String string3 = jSONObject2.getString("name");
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            Intrinsics.checkNotNull(jSONObject2);
            String str8 = "width";
            float fDecode$number = decode$number(jSONObject2, "width", 1.0f, 1000.0f);
            String str9 = "height";
            float fDecode$number2 = decode$number(jSONObject2, "height", 1.0f, 1000.0f);
            String string4 = jSONObject2.getString("background");
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            JSONArray jSONArray4 = jSONArray;
            Iterator<Integer> it7 = it;
            float fDecode$number3 = decode$number(jSONObject2, "opacity", 0.0f, 1.0f);
            IntRange intRangeUntil3 = RangesKt.until(0, jSONArray3.length());
            ArrayList arrayList10 = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil3, 10));
            Iterator<Integer> it8 = intRangeUntil3.iterator();
            while (true) {
                Iterator<Integer> it9 = it8;
                str = string3;
                if (it8.hasNext()) {
                    JSONObject jSONObject3 = jSONArray3.getJSONObject(((IntIterator) it9).nextInt());
                    String str10 = str5;
                    WorkbenchJson workbenchJson = WorkbenchJson.INSTANCE;
                    JSONArray jSONArray5 = jSONArray3;
                    JSONObject jSONObject4 = jSONObject3.getJSONObject("draft");
                    Intrinsics.checkNotNullExpressionValue(jSONObject4, "getJSONObject(...)");
                    EditorDraft draft$app = workbenchJson.readDraft$app(jSONObject4);
                    if (draft$app.getMode() != CreationMode.NOTE) {
                        throw new IllegalArgumentException(str10.toString());
                    }
                    String string5 = jSONObject3.getString(str7);
                    Intrinsics.checkNotNullExpressionValue(string5, str4);
                    Intrinsics.checkNotNull(jSONObject3);
                    float fDecode$number4 = decode$number(jSONObject3, "x", 0.0f, 1000.0f);
                    float fDecode$number5 = decode$number(jSONObject3, OperatorName.CURVE_TO_REPLICATE_FINAL_POINT, 0.0f, 1000.0f);
                    float fDecode$number6 = decode$number(jSONObject3, str8, 0.1f, 1000.0f);
                    float fDecode$number7 = decode$number(jSONObject3, str9, 0.1f, 1000.0f);
                    int i = jSONObject3.getInt("row");
                    int i2 = jSONObject3.getInt("column");
                    int i3 = jSONObject3.getInt("rowSpan");
                    int i4 = jSONObject3.getInt("columnSpan");
                    int i5 = jSONObject3.getInt("lines");
                    if (i5 < 0 || i5 >= 101) {
                        throw new IllegalArgumentException(str10.toString());
                    }
                    Unit unit = Unit.INSTANCE;
                    String str11 = str8;
                    String str12 = str9;
                    float fDecode$number8 = decode$number(jSONObject3, "padding", 0.0f, 20.0f);
                    boolean z = jSONObject3.getBoolean("autoFit");
                    JSONArray jSONArrayOptJSONArray = jSONObject3.optJSONArray("vector");
                    if (jSONArrayOptJSONArray == null) {
                        str2 = str4;
                        str3 = string2;
                        arrayList = arrayList2;
                        arrayListEmptyList = null;
                    } else {
                        if (jSONArrayOptJSONArray.length() > 10000) {
                            throw new IllegalArgumentException(str10.toString());
                        }
                        IntRange intRangeUntil4 = RangesKt.until(0, jSONArrayOptJSONArray.length());
                        ArrayList arrayList11 = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil4, 10));
                        Iterator<Integer> it10 = intRangeUntil4.iterator();
                        while (it10.hasNext()) {
                            JSONArray jSONArray6 = jSONArrayOptJSONArray.getJSONArray(((IntIterator) it10).nextInt());
                            int length2 = jSONArray6.length();
                            JSONArray jSONArray7 = jSONArrayOptJSONArray;
                            if (2 > length2 || length2 >= 10002) {
                                throw new IllegalArgumentException(str10.toString());
                            }
                            IntRange intRangeUntil5 = RangesKt.until(0, jSONArray6.length());
                            Iterator<Integer> it11 = it10;
                            String str13 = string2;
                            ArrayList arrayList12 = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil5, 10));
                            Iterator<Integer> it12 = intRangeUntil5.iterator();
                            while (it12.hasNext()) {
                                JSONArray jSONArray8 = jSONArray6.getJSONArray(((IntIterator) it12).nextInt());
                                Iterator<Integer> it13 = it12;
                                String str14 = str4;
                                JSONArray jSONArray9 = jSONArray6;
                                ArrayList arrayList13 = arrayList2;
                                PenPoint penPoint = new PenPoint((float) jSONArray8.getDouble(0), (float) jSONArray8.getDouble(1));
                                if (Math.abs(penPoint.getX()) <= Float.MAX_VALUE && Math.abs(penPoint.getY()) <= Float.MAX_VALUE) {
                                    float x = penPoint.getX();
                                    if (0.0f <= x && x <= 1.0f) {
                                        float y = penPoint.getY();
                                        if (0.0f <= y && y <= 1.0f) {
                                            arrayList12.add(penPoint);
                                            arrayList2 = arrayList13;
                                            it12 = it13;
                                            jSONArray6 = jSONArray9;
                                            str4 = str14;
                                        }
                                    }
                                }
                                throw new IllegalArgumentException(str10.toString());
                            }
                            arrayList11.add(new PenStroke(arrayList12, null, null, 0, 14, null));
                            jSONArrayOptJSONArray = jSONArray7;
                            it10 = it11;
                            string2 = str13;
                        }
                        arrayList = arrayList2;
                        str2 = str4;
                        str3 = string2;
                        arrayListEmptyList = arrayList11;
                    }
                    if (arrayListEmptyList == null) {
                        arrayListEmptyList = CollectionsKt.emptyList();
                    }
                    List list = arrayListEmptyList;
                    LessonJson lessonJson = INSTANCE;
                    List<Float> listCuts = lessonJson.cuts(jSONObject3, "columnCuts", jSONObject3.getInt("columnSpan"));
                    List<Float> listCuts2 = lessonJson.cuts(jSONObject3, "rowCuts", jSONObject3.getInt("rowSpan"));
                    String strOptString2 = jSONObject3.optString("alignment", "Left");
                    Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                    GridAlignment gridAlignmentValueOf = GridAlignment.valueOf(strOptString2);
                    int iOptInt = jSONObject3.optInt("rotation", 0);
                    if (!CollectionsKt.listOf((Object[]) new Integer[]{0, 90, 180, 270}).contains(Integer.valueOf(iOptInt))) {
                        throw new IllegalArgumentException("区域旋转角度无效".toString());
                    }
                    Unit unit2 = Unit.INSTANCE;
                    arrayList10.add(new LessonElement(string5, fDecode$number4, fDecode$number5, fDecode$number6, fDecode$number7, i, i2, i3, i4, i5, fDecode$number8, z, draft$app, list, listCuts, listCuts2, gridAlignmentValueOf, iOptInt));
                    arrayList2 = arrayList;
                    it8 = it9;
                    str5 = str10;
                    string3 = str;
                    jSONArray3 = jSONArray5;
                    str8 = str11;
                    str9 = str12;
                    str7 = str7;
                    string2 = str3;
                    str4 = str2;
                }
            }
            String str15 = str5;
            String str16 = string2;
            ArrayList arrayList14 = arrayList2;
            ArrayList arrayList15 = arrayList10;
            boolean zOptBoolean = jSONObject2.optBoolean("outputBorders");
            JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("originAdjustment");
            if (jSONObjectOptJSONObject != null) {
                String string6 = jSONObjectOptJSONObject.getString("corner");
                if (!CoordinateConfig.INSTANCE.getOrigins().contains(string6)) {
                    throw new IllegalArgumentException(str15.toString());
                }
                Intrinsics.checkNotNull(string6);
                lessonOriginAdjustment = new LessonOriginAdjustment(string6, new PenPoint(decode$number(jSONObjectOptJSONObject, "x", -1000.0f, 1000.0f), decode$number(jSONObjectOptJSONObject, OperatorName.CURVE_TO_REPLICATE_FINAL_POINT, -1000.0f, 1000.0f)));
            } else {
                lessonOriginAdjustment = null;
            }
            int iOptInt2 = jSONObject2.optInt("rotation", 0);
            if (!CollectionsKt.listOf((Object[]) new Integer[]{0, 90, 180}).contains(Integer.valueOf(iOptInt2))) {
                throw new IllegalArgumentException("页面旋转角度无效".toString());
            }
            Unit unit3 = Unit.INSTANCE;
            arrayList14.add(new LessonPage(str16, str, fDecode$number, fDecode$number2, string4, fDecode$number3, arrayList15, zOptBoolean, lessonOriginAdjustment, iOptInt2));
            arrayList2 = arrayList14;
            jSONArray = jSONArray4;
            it = it7;
        }
    }

    private static final float decode$number(JSONObject jSONObject, String str, float f, float f2) {
        float f3 = (float) jSONObject.getDouble(str);
        if (Math.abs(f3) > Float.MAX_VALUE || f > f3 || f3 > f2) {
            throw new IllegalArgumentException(("教案" + str + " 无效").toString());
        }
        return f3;
    }

    private final List<Float> cuts(JSONObject o, String key, int span) {
        if (1 > span || span >= 301) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        JSONArray jSONArrayOptJSONArray = o.optJSONArray(key);
        if (jSONArrayOptJSONArray == null) {
            return CollectionsKt.emptyList();
        }
        IntRange intRangeUntil = RangesKt.until(0, jSONArrayOptJSONArray.length());
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil, 10));
        Iterator<Integer> it = intRangeUntil.iterator();
        while (it.hasNext()) {
            float f = (float) jSONArrayOptJSONArray.getDouble(((IntIterator) it).nextInt());
            if (Math.abs(f) > Float.MAX_VALUE || 0.0f > f || f > 1.0f) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            arrayList.add(Float.valueOf(f));
        }
        ArrayList arrayList2 = arrayList;
        if (!arrayList2.isEmpty()) {
            if (arrayList2.size() == span + 1 && ((Number) CollectionsKt.first((List) arrayList2)).floatValue() == 0.0f && ((Number) CollectionsKt.last((List) arrayList2)).floatValue() == 1.0f) {
                List<Pair> listZipWithNext = CollectionsKt.zipWithNext(arrayList2);
                if (!(listZipWithNext instanceof Collection) || !listZipWithNext.isEmpty()) {
                    for (Pair pair : listZipWithNext) {
                        if (((Number) pair.getFirst()).floatValue() < ((Number) pair.getSecond()).floatValue()) {
                        }
                    }
                }
            }
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        return arrayList2;
    }
}
