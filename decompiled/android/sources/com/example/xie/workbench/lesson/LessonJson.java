package com.example.xie.workbench.lesson;

import com.example.xie.workbench.storage.WorkbenchJson;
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
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: LessonJson.kt */
@Metadata(m443d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0005J&\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002¨\u0006\u0011"}, m444d2 = {"Lcom/example/xie/workbench/lesson/LessonJson;", "", "<init>", "()V", "encode", "Lorg/json/JSONObject;", "book", "Lcom/example/xie/workbench/lesson/LessonDocument;", "decode", "o", "cuts", "", "", "key", "", "span", "", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class LessonJson {
    public static final int $stable = 0;
    public static final LessonJson INSTANCE = new LessonJson();

    private LessonJson() {
    }

    public final JSONObject encode(LessonDocument book) {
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

    /* JADX WARN: Code restructure failed: missing block: B:59:0x025c, code lost:
    
        throw new java.lang.IllegalArgumentException(r24.toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x031c, code lost:
    
        throw new java.lang.IllegalArgumentException(r24.toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0327, code lost:
    
        r24 = r12;
        r54 = r15;
        r12 = r6;
        r4 = r4;
        r23 = r8.optBoolean("outputBorders");
        r3 = r8.optJSONObject("originAdjustment");
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x033a, code lost:
    
        if (r3 == null) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x033c, code lost:
    
        r5 = r3.getString("corner");
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x034c, code lost:
    
        if (com.example.xie.workbench.machine.CoordinateConfig.INSTANCE.getOrigins().contains(r5) == false) goto L143;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x034e, code lost:
    
        kotlin.jvm.internal.Intrinsics.checkNotNull(r5);
        r24 = new com.example.xie.workbench.lesson.LessonOriginAdjustment(r5, new com.example.xie.workbench.writing.PenPoint(decode$number(r3, "x", -1000.0f, 1000.0f), decode$number(r3, com.tom_roush.pdfbox.contentstream.operator.OperatorName.CURVE_TO_REPLICATE_FINAL_POINT, -1000.0f, 1000.0f)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0376, code lost:
    
        r1 = r8.optInt("rotation", 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x03a4, code lost:
    
        if (kotlin.collections.CollectionsKt.listOf((java.lang.Object[]) new java.lang.Integer[]{0, 90, 180}).contains(java.lang.Integer.valueOf(r1)) == false) goto L139;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x03d4, code lost:
    
        throw new java.lang.IllegalArgumentException("页面旋转角度无效".toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0373, code lost:
    
        throw new java.lang.IllegalArgumentException(r24.toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0374, code lost:
    
        r24 = null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.example.xie.workbench.lesson.LessonDocument decode(org.json.JSONObject r64) {
        /*
            Method dump skipped, instructions count: 1411
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.lesson.LessonJson.decode(org.json.JSONObject):com.example.xie.workbench.lesson.LessonDocument");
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
        JSONArray optJSONArray = o.optJSONArray(key);
        if (optJSONArray == null) {
            return CollectionsKt.emptyList();
        }
        IntRange until = RangesKt.until(0, optJSONArray.length());
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(until, 10));
        Iterator<Integer> it = until.iterator();
        while (it.hasNext()) {
            float f = (float) optJSONArray.getDouble(((IntIterator) it).nextInt());
            if (Math.abs(f) > Float.MAX_VALUE || 0.0f > f || f > 1.0f) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            arrayList.add(Float.valueOf(f));
        }
        ArrayList arrayList2 = arrayList;
        if (!arrayList2.isEmpty()) {
            if (arrayList2.size() == span + 1 && ((Number) CollectionsKt.first((List) arrayList2)).floatValue() == 0.0f && ((Number) CollectionsKt.last((List) arrayList2)).floatValue() == 1.0f) {
                List<Pair> zipWithNext = CollectionsKt.zipWithNext(arrayList2);
                if (!(zipWithNext instanceof Collection) || !zipWithNext.isEmpty()) {
                    for (Pair pair : zipWithNext) {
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
