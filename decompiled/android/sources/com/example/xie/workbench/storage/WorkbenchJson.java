package com.example.xie.workbench.storage;

import androidx.core.app.NotificationCompat;
import com.example.xie.workbench.CreationMode;
import com.example.xie.workbench.DemoTask;
import com.example.xie.workbench.EditorDraft;
import com.example.xie.workbench.FontChoice;
import com.example.xie.workbench.PageParameters;
import com.example.xie.workbench.TaskStatus;
import com.example.xie.workbench.WorkbenchStateKt;
import com.example.xie.workbench.fondant.FondantWorkspace;
import com.example.xie.workbench.lesson.LessonDocument;
import com.example.xie.workbench.lesson.LessonJson;
import com.example.xie.workbench.writing.BaselineOverride;
import com.example.xie.workbench.writing.GridAlignment;
import com.example.xie.workbench.writing.GridFormatting;
import com.example.xie.workbench.writing.NoteFormatting;
import com.example.xie.workbench.writing.NoteFormattingJson;
import com.example.xie.workbench.writing.TextSizeOverride;
import com.example.xie.workbench.writing.WritingEffects;
import com.example.xie.workbench.writing.WritingEffectsJson;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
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
import kotlin.text.StringsKt;
import org.bouncycastle.i18n.MessageBundle;
import org.bouncycastle.i18n.TextBundle;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: WorkbenchJson.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\bJ\u0015\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0000¢\u0006\u0002\b\u0013J\u0015\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0010H\u0000¢\u0006\u0002\b\u0016J\u001a\u0010\u0017\u001a\u0010\u0012\f\u0012\n \u0019*\u0004\u0018\u00010\u00100\u00100\u0018*\u00020\u001aH\u0002J\u001a\u0010\u001b\u001a\u0010\u0012\f\u0012\n \u0019*\u0004\u0018\u00010\b0\b0\u0018*\u00020\u001aH\u0002J\u0018\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007*\u00020\u0010H\u0002J\u0018\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u001e0\u0007*\u00020\u0010H\u0002J$\u0010\u001f\u001a\u00020 *\u00020\u00102\u0006\u0010!\u001a\u00020\b2\u0006\u0010\"\u001a\u00020 2\u0006\u0010#\u001a\u00020 H\u0002J\u001c\u0010$\u001a\u00020\u0005*\u00020\u00102\u0006\u0010!\u001a\u00020\b2\u0006\u0010%\u001a\u00020&H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006'"}, m444d2 = {"Lcom/example/xie/workbench/storage/WorkbenchJson;", "", "<init>", "()V", "VERSION", "", "directions", "", "", "alignments", "encode", "state", "Lcom/example/xie/workbench/storage/WorkbenchSnapshot;", "decode", TextBundle.TEXT_ENTRY, "draftJson", "Lorg/json/JSONObject;", "draft", "Lcom/example/xie/workbench/EditorDraft;", "draftJson$app", "readDraft", "o", "readDraft$app", "objects", "", "kotlin.jvm.PlatformType", "Lorg/json/JSONArray;", "strings", "stringMap", "booleanMap", "", "float", "", "key", "min", "max", "integer", "range", "Lkotlin/ranges/IntRange;", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final class WorkbenchJson {
    public static final int VERSION = 5;
    public static final WorkbenchJson INSTANCE = new WorkbenchJson();
    private static final Map<String, String> directions = MapsKt.mapOf(TuplesKt.m451to("横向", "Horizontal"), TuplesKt.m451to("竖向右向左", "VerticalRightToLeft"), TuplesKt.m451to("竖向左向右", "VerticalLeftToRight"));
    private static final Map<String, String> alignments = MapsKt.mapOf(TuplesKt.m451to("首行左对齐", "LeftAlign"), TuplesKt.m451to("首行右对齐", "RightAlign"), TuplesKt.m451to("首行居中", "Center"), TuplesKt.m451to("首行缩进", "Indent"));
    public static final int $stable = 8;

    private WorkbenchJson() {
    }

    public final String encode(WorkbenchSnapshot state) throws JSONException {
        Intrinsics.checkNotNullParameter(state, "state");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("schemaVersion", 5);
        WritingEffects characterEffects = state.getCharacterEffects();
        if (characterEffects != null) {
            jSONObject.put("characterEffects", WritingEffectsJson.INSTANCE.encode(characterEffects));
        }
        Collection<EditorDraft> collectionValues = state.getDrafts().values();
        WorkbenchJson workbenchJson = INSTANCE;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(collectionValues, 10));
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            arrayList.add(workbenchJson.draftJson$app((EditorDraft) it.next()));
        }
        jSONObject.put("drafts", new JSONArray((Collection) arrayList));
        Map<CreationMode, String> pendingText = state.getPendingText();
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(pendingText.size()));
        Iterator<T> it2 = pendingText.entrySet().iterator();
        while (it2.hasNext()) {
            Map.Entry entry = (Map.Entry) it2.next();
            linkedHashMap.put(((CreationMode) entry.getKey()).name(), entry.getValue());
        }
        jSONObject.put("pendingText", new JSONObject(linkedHashMap));
        List<DemoTask> tasks = state.getTasks();
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(tasks, 10));
        for (DemoTask demoTask : tasks) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("id", demoTask.getId());
            jSONObject2.put(MessageBundle.TITLE_ENTRY, demoTask.getTitle());
            jSONObject2.put("draft", INSTANCE.draftJson$app(demoTask.getDraft()));
            jSONObject2.put(NotificationCompat.CATEGORY_STATUS, demoTask.getStatus().name());
            jSONObject2.put(NotificationCompat.CATEGORY_PROGRESS, demoTask.getProgress());
            jSONObject2.put("time", demoTask.getTime());
            jSONObject2.put("logs", new JSONArray((Collection) demoTask.getLogs()));
            jSONObject2.put("createdAtEpochMs", demoTask.getCreatedAtEpochMs());
            jSONObject2.put("updatedAtEpochMs", demoTask.getUpdatedAtEpochMs());
            arrayList2.add(jSONObject2);
        }
        jSONObject.put("tasks", new JSONArray((Collection) arrayList2));
        Map<Integer, String> templateNames = state.getTemplateNames();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt.mapCapacity(templateNames.size()));
        Iterator<T> it3 = templateNames.entrySet().iterator();
        while (it3.hasNext()) {
            Map.Entry entry2 = (Map.Entry) it3.next();
            linkedHashMap2.put(String.valueOf(((Number) entry2.getKey()).intValue()), entry2.getValue());
        }
        jSONObject.put("templateNames", new JSONObject(linkedHashMap2));
        jSONObject.put("templateIds", new JSONArray((Collection) state.getTemplateIds()));
        jSONObject.put("selectedMode", state.getSelectedMode().name());
        Object editingTaskId = state.getEditingTaskId();
        if (editingTaskId == null) {
            editingTaskId = JSONObject.NULL;
        }
        jSONObject.put("editingTaskId", editingTaskId);
        Object selectedTaskId = state.getSelectedTaskId();
        if (selectedTaskId == null) {
            selectedTaskId = JSONObject.NULL;
        }
        jSONObject.put("selectedTaskId", selectedTaskId);
        jSONObject.put("nextTaskId", state.getNextTaskId());
        jSONObject.put("installedFonts", new JSONArray((Collection) state.getInstalledFonts()));
        jSONObject.put("selectedFont", state.getSelectedFont());
        jSONObject.put("toggles", new JSONObject(state.getToggles()));
        jSONObject.put("values", new JSONObject(state.getValues()));
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("laserMode", state.getLaserMode());
        jSONObject3.put("speedPreset", state.getSpeedPreset());
        jSONObject3.put("baseline", Float.valueOf(state.getBaseline()));
        jSONObject3.put("floating", Float.valueOf(state.getFloating()));
        jSONObject3.put("fontDeformation", Float.valueOf(state.getFontDeformation()));
        jSONObject3.put("strokeDeformation", Float.valueOf(state.getStrokeDeformation()));
        jSONObject3.put("characterSelection", state.getCharacterSelection());
        jSONObject3.put("keepAwake", state.getKeepAwake());
        jSONObject3.put("jogDistanceMm", state.getJogDistanceMm());
        Unit unit = Unit.INSTANCE;
        jSONObject.put("preferences", jSONObject3);
        String string = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* JADX WARN: Code duplicated, block: B:106:0x03d5  */
    /* JADX WARN: Code duplicated, block: B:108:0x03d8  */
    /* JADX WARN: Code duplicated, block: B:111:0x03f2  */
    /* JADX WARN: Code duplicated, block: B:112:0x03f4  */
    /* JADX WARN: Code duplicated, block: B:115:0x040a  */
    /* JADX WARN: Code duplicated, block: B:120:0x0428  */
    /* JADX WARN: Code duplicated, block: B:121:0x042d  */
    /* JADX WARN: Code duplicated, block: B:123:0x0430  */
    /* JADX WARN: Code duplicated, block: B:126:0x0452 A[LOOP:9: B:124:0x044c->B:126:0x0452, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:129:0x0515  */
    /* JADX WARN: Code duplicated, block: B:131:0x051f  */
    /* JADX WARN: Code duplicated, block: B:132:0x0528  */
    /* JADX WARN: Code duplicated, block: B:135:0x0557  */
    /* JADX WARN: Code duplicated, block: B:137:0x0561  */
    /* JADX WARN: Code duplicated, block: B:167:0x0422 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:169:0x0404 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:0x0390  */
    public final WorkbenchSnapshot decode(String text) throws UnsupportedStoreVersion, JSONException {
        JSONObject jSONObjectOptJSONObject;
        LinkedHashMap linkedHashMapEmptyMap;
        JSONObject jSONObject;
        int i;
        Iterator it;
        Integer numValueOf;
        Integer numValueOf2;
        Integer num;
        int iIntValue;
        LinkedHashMap linkedHashMap;
        CreationMode creationModeValueOf;
        Integer numDecode$reference;
        Integer numDecode$reference2;
        List<String> listStrings;
        String string;
        Map<String, Boolean> mapBooleanMap;
        Map<String, String> mapStringMap;
        boolean z;
        String string2;
        float fM8675float;
        float fM8675float2;
        float fM8675float3;
        float fM8675float4;
        String string3;
        boolean z2;
        int i2;
        JSONObject jSONObjectOptJSONObject2;
        WritingEffects writingEffectsDecode;
        Map<String, String> mapStringMap2;
        Intrinsics.checkNotNullParameter(text, "text");
        JSONObject jSONObject2 = new JSONObject(StringsKt.removePrefix(text, (CharSequence) "\ufeff"));
        int i3 = jSONObject2.getInt("schemaVersion");
        if (i3 > 5) {
            throw new UnsupportedStoreVersion(i3);
        }
        if (1 > i3 || i3 >= 6) {
            throw new IllegalArgumentException("不支持的数据版本".toString());
        }
        JSONArray jSONArray = jSONObject2.getJSONArray("drafts");
        Intrinsics.checkNotNullExpressionValue(jSONArray, "getJSONArray(...)");
        List<JSONObject> listObjects = objects(jSONArray);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listObjects, 10));
        Iterator<T> it2 = listObjects.iterator();
        while (it2.hasNext()) {
            arrayList.add(readDraft$app((JSONObject) it2.next()));
        }
        ArrayList arrayListPlus = arrayList;
        if (i3 < 4) {
            ArrayList arrayList2 = arrayListPlus;
            if (!(arrayList2 instanceof Collection) || !arrayList2.isEmpty()) {
                Iterator it3 = arrayList2.iterator();
                do {
                    if (!it3.hasNext()) {
                        arrayListPlus = CollectionsKt.plus((Collection<? extends EditorDraft>) arrayListPlus, new EditorDraft(CreationMode.LESSON, "", new PageParameters(0.0f, 0.0f, 0, 0, 0, 0.0f, 0.0f, 0.0f, 0.0f, null, null, 0, 0, false, false, false, false, false, 0.0f, false, 0, 0, 4192191, null), 0, null, null, false, null, null, null, null, null, null, null, 16376, null));
                        break;
                    }
                } while (((EditorDraft) it3.next()).getMode() != CreationMode.LESSON);
            } else {
                arrayListPlus = CollectionsKt.plus((Collection<? extends EditorDraft>) arrayListPlus, new EditorDraft(CreationMode.LESSON, "", new PageParameters(0.0f, 0.0f, 0, 0, 0, 0.0f, 0.0f, 0.0f, 0.0f, null, null, 0, 0, false, false, false, false, false, 0.0f, false, 0, 0, 4192191, null), 0, null, null, false, null, null, null, null, null, null, null, 16376, null));
                break;
            }
        }
        if (i3 < 5) {
            List list = arrayListPlus;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it4 = list.iterator();
                do {
                    if (!it4.hasNext()) {
                        arrayListPlus = CollectionsKt.plus((Collection<? extends EditorDraft>) arrayListPlus, new EditorDraft(CreationMode.TABLE, "", new PageParameters(0.0f, 0.0f, 0, 0, 0, 0.0f, 0.0f, 0.0f, 0.0f, null, null, 0, 0, false, false, false, false, false, 0.0f, false, 0, 0, 4192191, null), 0, null, null, false, null, null, null, null, null, null, null, 16376, null));
                        break;
                    }
                } while (((EditorDraft) it4.next()).getMode() != CreationMode.TABLE);
            } else {
                arrayListPlus = CollectionsKt.plus((Collection<? extends EditorDraft>) arrayListPlus, new EditorDraft(CreationMode.TABLE, "", new PageParameters(0.0f, 0.0f, 0, 0, 0, 0.0f, 0.0f, 0.0f, 0.0f, null, null, 0, 0, false, false, false, false, false, 0.0f, false, 0, 0, 4192191, null), 0, null, null, false, null, null, null, null, null, null, null, 16376, null));
                break;
            }
        }
        List list2 = arrayListPlus;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator it5 = list2.iterator();
        while (it5.hasNext()) {
            arrayList3.add(((EditorDraft) it5.next()).getMode());
        }
        if (!Intrinsics.areEqual(CollectionsKt.toSet(arrayList3), CollectionsKt.toSet(CreationMode.getEntries())) || arrayListPlus.size() != CreationMode.getEntries().size()) {
            throw new IllegalArgumentException("创作数据不完整".toString());
        }
        JSONArray jSONArray2 = jSONObject2.getJSONArray("tasks");
        Intrinsics.checkNotNullExpressionValue(jSONArray2, "getJSONArray(...)");
        List<JSONObject> listObjects2 = objects(jSONArray2);
        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listObjects2, 10));
        for (JSONObject jSONObject3 : listObjects2) {
            int i4 = jSONObject3.getInt("id");
            if (i4 <= 0) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            String string4 = jSONObject3.getString(MessageBundle.TITLE_ENTRY);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            WorkbenchJson workbenchJson = INSTANCE;
            JSONObject jSONObject4 = jSONObject3.getJSONObject("draft");
            Intrinsics.checkNotNullExpressionValue(jSONObject4, "getJSONObject(...)");
            EditorDraft draft$app = workbenchJson.readDraft$app(jSONObject4);
            String string5 = jSONObject3.getString(NotificationCompat.CATEGORY_STATUS);
            Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
            TaskStatus taskStatusValueOf = TaskStatus.valueOf(string5);
            int i5 = jSONObject3.getInt(NotificationCompat.CATEGORY_PROGRESS);
            if (i5 < 0 || i5 >= 101) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            Unit unit = Unit.INSTANCE;
            String string6 = jSONObject3.getString("time");
            Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
            JSONArray jSONArray3 = jSONObject3.getJSONArray("logs");
            Intrinsics.checkNotNullExpressionValue(jSONArray3, "getJSONArray(...)");
            arrayList4.add(new DemoTask(i4, string4, draft$app, taskStatusValueOf, i5, string6, workbenchJson.strings(jSONArray3), jSONObject3.optLong("createdAtEpochMs", 0L), jSONObject3.optLong("updatedAtEpochMs", 0L)));
        }
        ArrayList arrayList5 = arrayList4;
        ArrayList arrayList6 = arrayList5;
        ArrayList arrayList7 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList6, 10));
        Iterator it6 = arrayList6.iterator();
        while (it6.hasNext()) {
            arrayList7.add(Integer.valueOf(((DemoTask) it6.next()).getId()));
        }
        if (CollectionsKt.distinct(arrayList7).size() != arrayList5.size()) {
            throw new IllegalArgumentException("任务编号重复".toString());
        }
        JSONArray jSONArray4 = jSONObject2.getJSONArray("templateIds");
        IntRange intRangeUntil = RangesKt.until(0, jSONArray4.length());
        ArrayList arrayList8 = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil, 10));
        Iterator<Integer> it7 = intRangeUntil.iterator();
        while (it7.hasNext()) {
            arrayList8.add(Integer.valueOf(jSONArray4.getInt(((IntIterator) it7).nextInt())));
        }
        ArrayList arrayList9 = arrayList8;
        JSONObject jSONObject5 = jSONObject2.getJSONObject("templateNames");
        Intrinsics.checkNotNullExpressionValue(jSONObject5, "getJSONObject(...)");
        Map<String, String> mapStringMap3 = stringMap(jSONObject5);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt.mapCapacity(mapStringMap3.size()));
        Iterator<T> it8 = mapStringMap3.entrySet().iterator();
        while (it8.hasNext()) {
            Map.Entry entry = (Map.Entry) it8.next();
            linkedHashMap2.put(Integer.valueOf(Integer.parseInt((String) entry.getKey())), entry.getValue());
        }
        ArrayList arrayList10 = arrayList9;
        if (CollectionsKt.distinct(arrayList10).size() == arrayList9.size()) {
            if (!(arrayList10 instanceof Collection) || !arrayList10.isEmpty()) {
                Iterator it9 = arrayList10.iterator();
                while (it9.hasNext()) {
                    int iIntValue2 = ((Number) it9.next()).intValue();
                    if (!(arrayList6 instanceof Collection) || !arrayList6.isEmpty()) {
                        Iterator it10 = arrayList6.iterator();
                        do {
                            if (it10.hasNext()) {
                            }
                        } while (((DemoTask) it10.next()).getId() != iIntValue2);
                    }
                }
                if (Intrinsics.areEqual(CollectionsKt.toSet(linkedHashMap2.keySet()), CollectionsKt.toSet(arrayList10))) {
                    jSONObjectOptJSONObject = jSONObject2.optJSONObject("pendingText");
                    if (jSONObjectOptJSONObject != null || (mapStringMap2 = stringMap(jSONObjectOptJSONObject)) == null) {
                        linkedHashMapEmptyMap = null;
                    } else {
                        linkedHashMapEmptyMap = new LinkedHashMap(MapsKt.mapCapacity(mapStringMap2.size()));
                        Iterator<T> it11 = mapStringMap2.entrySet().iterator();
                        while (it11.hasNext()) {
                            Map.Entry entry2 = (Map.Entry) it11.next();
                            linkedHashMapEmptyMap.put(CreationMode.valueOf((String) entry2.getKey()), entry2.getValue());
                        }
                    }
                    if (linkedHashMapEmptyMap == null) {
                        linkedHashMapEmptyMap = MapsKt.emptyMap();
                    }
                    jSONObject = jSONObject2.getJSONObject("preferences");
                    i = jSONObject2.getInt("nextTaskId");
                    it = arrayList6.iterator();
                    if (it.hasNext()) {
                        numValueOf = Integer.valueOf(((DemoTask) it.next()).getId());
                        while (it.hasNext()) {
                            numValueOf2 = Integer.valueOf(((DemoTask) it.next()).getId());
                            if (numValueOf.compareTo(numValueOf2) < 0) {
                                numValueOf = numValueOf2;
                            }
                        }
                    } else {
                        numValueOf = null;
                    }
                    num = numValueOf;
                    if (num != null) {
                        iIntValue = num.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    if (i > iIntValue) {
                        throw new IllegalArgumentException("任务计数器无效".toString());
                    }
                    linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list2, 10)), 16));
                    for (Object obj : list2) {
                        linkedHashMap.put(((EditorDraft) obj).getMode(), obj);
                    }
                    String string7 = jSONObject2.getString("selectedMode");
                    Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
                    creationModeValueOf = CreationMode.valueOf(string7);
                    numDecode$reference = decode$reference(jSONObject2, arrayList5, "editingTaskId");
                    numDecode$reference2 = decode$reference(jSONObject2, arrayList5, "selectedTaskId");
                    JSONArray jSONArray5 = jSONObject2.getJSONArray("installedFonts");
                    Intrinsics.checkNotNullExpressionValue(jSONArray5, "getJSONArray(...)");
                    listStrings = strings(jSONArray5);
                    string = jSONObject2.getString("selectedFont");
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    JSONObject jSONObject6 = jSONObject2.getJSONObject("toggles");
                    Intrinsics.checkNotNullExpressionValue(jSONObject6, "getJSONObject(...)");
                    mapBooleanMap = booleanMap(jSONObject6);
                    JSONObject jSONObject7 = jSONObject2.getJSONObject("values");
                    Intrinsics.checkNotNullExpressionValue(jSONObject7, "getJSONObject(...)");
                    mapStringMap = stringMap(jSONObject7);
                    z = jSONObject.getBoolean("laserMode");
                    string2 = jSONObject.getString("speedPreset");
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    Intrinsics.checkNotNull(jSONObject);
                    fM8675float = m8675float(jSONObject, "baseline", -10.0f, 10.0f);
                    fM8675float2 = m8675float(jSONObject, "floating", 0.0f, 100.0f);
                    fM8675float3 = m8675float(jSONObject, "fontDeformation", 0.0f, 100.0f);
                    fM8675float4 = m8675float(jSONObject, "strokeDeformation", 0.0f, 100.0f);
                    string3 = jSONObject.getString("characterSelection");
                    Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                    z2 = jSONObject.getBoolean("keepAwake");
                    i2 = jSONObject.getInt("jogDistanceMm");
                    if (WorkbenchStateKt.getJogDistancesMm().contains(Integer.valueOf(i2))) {
                        throw new IllegalArgumentException("Failed requirement.".toString());
                    }
                    Unit unit2 = Unit.INSTANCE;
                    jSONObjectOptJSONObject2 = jSONObject2.optJSONObject("characterEffects");
                    if (jSONObjectOptJSONObject2 != null) {
                        writingEffectsDecode = WritingEffectsJson.INSTANCE.decode(jSONObjectOptJSONObject2);
                    } else {
                        writingEffectsDecode = null;
                    }
                    return new WorkbenchSnapshot(linkedHashMap, linkedHashMapEmptyMap, arrayList5, linkedHashMap2, arrayList9, creationModeValueOf, numDecode$reference, numDecode$reference2, i, listStrings, string, mapBooleanMap, mapStringMap, z, string2, fM8675float, fM8675float2, fM8675float3, fM8675float4, string3, z2, i2, writingEffectsDecode);
                }
            } else if (Intrinsics.areEqual(CollectionsKt.toSet(linkedHashMap2.keySet()), CollectionsKt.toSet(arrayList10))) {
                jSONObjectOptJSONObject = jSONObject2.optJSONObject("pendingText");
                if (jSONObjectOptJSONObject != null) {
                    linkedHashMapEmptyMap = null;
                } else {
                    linkedHashMapEmptyMap = null;
                }
                if (linkedHashMapEmptyMap == null) {
                    linkedHashMapEmptyMap = MapsKt.emptyMap();
                }
                jSONObject = jSONObject2.getJSONObject("preferences");
                i = jSONObject2.getInt("nextTaskId");
                it = arrayList6.iterator();
                if (it.hasNext()) {
                    numValueOf = null;
                } else {
                    numValueOf = Integer.valueOf(((DemoTask) it.next()).getId());
                    while (it.hasNext()) {
                        numValueOf2 = Integer.valueOf(((DemoTask) it.next()).getId());
                        if (numValueOf.compareTo(numValueOf2) < 0) {
                            numValueOf = numValueOf2;
                        }
                    }
                }
                num = numValueOf;
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = 0;
                }
                if (i > iIntValue) {
                    throw new IllegalArgumentException("任务计数器无效".toString());
                }
                linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list2, 10)), 16));
                while (r1.hasNext()) {
                    linkedHashMap.put(((EditorDraft) obj).getMode(), obj);
                }
                String string8 = jSONObject2.getString("selectedMode");
                Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
                creationModeValueOf = CreationMode.valueOf(string8);
                numDecode$reference = decode$reference(jSONObject2, arrayList5, "editingTaskId");
                numDecode$reference2 = decode$reference(jSONObject2, arrayList5, "selectedTaskId");
                JSONArray jSONArray6 = jSONObject2.getJSONArray("installedFonts");
                Intrinsics.checkNotNullExpressionValue(jSONArray6, "getJSONArray(...)");
                listStrings = strings(jSONArray6);
                string = jSONObject2.getString("selectedFont");
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                JSONObject jSONObject8 = jSONObject2.getJSONObject("toggles");
                Intrinsics.checkNotNullExpressionValue(jSONObject8, "getJSONObject(...)");
                mapBooleanMap = booleanMap(jSONObject8);
                JSONObject jSONObject9 = jSONObject2.getJSONObject("values");
                Intrinsics.checkNotNullExpressionValue(jSONObject9, "getJSONObject(...)");
                mapStringMap = stringMap(jSONObject9);
                z = jSONObject.getBoolean("laserMode");
                string2 = jSONObject.getString("speedPreset");
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                Intrinsics.checkNotNull(jSONObject);
                fM8675float = m8675float(jSONObject, "baseline", -10.0f, 10.0f);
                fM8675float2 = m8675float(jSONObject, "floating", 0.0f, 100.0f);
                fM8675float3 = m8675float(jSONObject, "fontDeformation", 0.0f, 100.0f);
                fM8675float4 = m8675float(jSONObject, "strokeDeformation", 0.0f, 100.0f);
                string3 = jSONObject.getString("characterSelection");
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                z2 = jSONObject.getBoolean("keepAwake");
                i2 = jSONObject.getInt("jogDistanceMm");
                if (WorkbenchStateKt.getJogDistancesMm().contains(Integer.valueOf(i2))) {
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
                Unit unit3 = Unit.INSTANCE;
                jSONObjectOptJSONObject2 = jSONObject2.optJSONObject("characterEffects");
                if (jSONObjectOptJSONObject2 != null) {
                    writingEffectsDecode = WritingEffectsJson.INSTANCE.decode(jSONObjectOptJSONObject2);
                } else {
                    writingEffectsDecode = null;
                }
                return new WorkbenchSnapshot(linkedHashMap, linkedHashMapEmptyMap, arrayList5, linkedHashMap2, arrayList9, creationModeValueOf, numDecode$reference, numDecode$reference2, i, listStrings, string, mapBooleanMap, mapStringMap, z, string2, fM8675float, fM8675float2, fM8675float3, fM8675float4, string3, z2, i2, writingEffectsDecode);
            }
        }
        throw new IllegalArgumentException("模版关联不完整".toString());
    }

    private static final Integer decode$reference(JSONObject jSONObject, List<DemoTask> list, String str) {
        if (jSONObject.isNull(str)) {
            return null;
        }
        Integer numValueOf = Integer.valueOf(jSONObject.getInt(str));
        int iIntValue = numValueOf.intValue();
        List<DemoTask> list2 = list;
        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                if (((DemoTask) it.next()).getId() == iIntValue) {
                    return numValueOf;
                }
            }
        }
        throw new IllegalArgumentException("Failed requirement.".toString());
    }

    public final JSONObject draftJson$app(EditorDraft draft) throws JSONException {
        Object objName;
        Intrinsics.checkNotNullParameter(draft, "draft");
        JSONObject jSONObject = new JSONObject();
        if (draft.getMode().isPageEditor()) {
            jSONObject.put("lesson", LessonJson.INSTANCE.encode(draft.getLesson()));
        }
        jSONObject.put("mode", draft.getMode().name());
        jSONObject.put(TextBundle.TEXT_ENTRY, draft.getText());
        jSONObject.put("page", draft.getPage());
        jSONObject.put("asset", draft.getAsset());
        jSONObject.put("saved", draft.getSaved());
        List<FontChoice> fontChoices = draft.getFontChoices();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(fontChoices, 10));
        for (FontChoice fontChoice : fontChoices) {
            arrayList.add(new JSONObject().put("name", fontChoice.getName()).put("priority", fontChoice.getPriority()).put("sizePercent", fontChoice.getSizePercent()));
        }
        jSONObject.put("fontChoices", new JSONArray((Collection) arrayList));
        JSONObject jSONObject2 = new JSONObject();
        PageParameters parameters = draft.getParameters();
        jSONObject2.put("widthMm", Float.valueOf(parameters.getWidth()));
        jSONObject2.put("heightMm", Float.valueOf(parameters.getHeight()));
        jSONObject2.put("rows", parameters.getRows());
        jSONObject2.put("columns", parameters.getColumns());
        jSONObject2.put("textSizePercent", parameters.getFontScale());
        jSONObject2.put("letterSpacingMm", Float.valueOf(parameters.getLetterSpacing()));
        jSONObject2.put("rowSpacingMm", Float.valueOf(parameters.getRowSpacing()));
        jSONObject2.put("columnSpacingMm", Float.valueOf(parameters.getColumnSpacing()));
        jSONObject2.put("doubleLineSpacingMm", Float.valueOf(parameters.getDoubleLine()));
        jSONObject2.put("textDirection", MapsKt.getValue(directions, parameters.getDirection()));
        jSONObject2.put("firstLineFormat", MapsKt.getValue(alignments, parameters.getFirstLine()));
        jSONObject2.put("paragraphIndent", parameters.getIndent());
        jSONObject2.put("rotationDegrees", parameters.getRotation());
        jSONObject2.put("preserveAspectRatio", parameters.getLockRatio());
        jSONObject2.put("keepDigitRunsInOneCell", parameters.getKeepDigitRunsInOneCell());
        jSONObject2.put("outputBorders", parameters.getOutputBorders());
        jSONObject2.put("paragraphIndentEnabled", parameters.getParagraphIndentEnabled());
        jSONObject2.put("doublePage", parameters.getDoublePage());
        jSONObject2.put("pageGapMm", Float.valueOf(parameters.getPageGap()));
        jSONObject2.put("mixedPageRows", parameters.getMixedPageRows());
        jSONObject2.put("leftPageRows", parameters.getLeftPageRows());
        jSONObject2.put("rightPageRows", parameters.getRightPageRows());
        Unit unit = Unit.INSTANCE;
        jSONObject.put("parameters", jSONObject2);
        jSONObject.put("desktopExtensions", new JSONObject(draft.getDesktopExtensions()));
        jSONObject.put("writingEffects", WritingEffectsJson.INSTANCE.encode(draft.getWritingEffects()));
        jSONObject.put("fondant", draft.getFondant().json());
        jSONObject.put("noteFormatting", NoteFormattingJson.INSTANCE.encode(draft.getNote()));
        List<BaselineOverride> baselineOverrides = draft.getBaselineOverrides();
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(baselineOverrides, 10));
        for (BaselineOverride baselineOverride : baselineOverrides) {
            arrayList2.add(new JSONObject().put("start", baselineOverride.getStart()).put("end", baselineOverride.getEnd()).put("value", baselineOverride.getValue()));
        }
        jSONObject.put("baselineOverrides", new JSONArray((Collection) arrayList2));
        JSONObject jSONObject3 = new JSONObject();
        List<TextSizeOverride> textSizes = draft.getGrid().getTextSizes();
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(textSizes, 10));
        for (TextSizeOverride textSizeOverride : textSizes) {
            arrayList3.add(new JSONObject().put("start", textSizeOverride.getStart()).put("end", textSizeOverride.getEnd()).put("percent", textSizeOverride.getPercent()));
        }
        JSONObject jSONObjectPut = jSONObject3.put("textSizes", new JSONArray((Collection) arrayList3));
        List<GridAlignment> alignments2 = draft.getGrid().getAlignments();
        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(alignments2, 10));
        for (GridAlignment gridAlignment : alignments2) {
            if (gridAlignment == null || (objName = gridAlignment.name()) == null) {
                objName = JSONObject.NULL;
            }
            arrayList4.add(objName);
        }
        JSONObject jSONObjectPut2 = jSONObjectPut.put("alignments", new JSONArray((Collection) arrayList4));
        GridAlignment defaultAlignment = draft.getGrid().getDefaultAlignment();
        jSONObject.put("gridFormatting", jSONObjectPut2.put("defaultAlignment", defaultAlignment != null ? defaultAlignment.name() : null));
        return jSONObject;
    }

    public final EditorDraft readDraft$app(JSONObject o) {
        GridAlignment gridAlignmentValueOf;
        int i;
        Object next;
        String str;
        String str2;
        float f;
        Object next2;
        String str3;
        int i2;
        int i3;
        int iInteger;
        WritingEffects writingEffects;
        int i4;
        String str4;
        ArrayList arrayListEmptyList;
        FondantWorkspace fondantWorkspace;
        ArrayList arrayListEmptyList2;
        ArrayList arrayListEmptyList3;
        String str5;
        GridAlignment gridAlignmentValueOf2;
        String strOptString;
        NoteFormatting noteFormattingDecode;
        LessonDocument lessonDocumentDecode;
        JSONArray jSONArrayOptJSONArray;
        List<JSONObject> listObjects;
        int percent;
        List<JSONObject> listObjects2;
        int value;
        Intrinsics.checkNotNullParameter(o, "o");
        String string = o.getString("mode");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        CreationMode creationModeValueOf = CreationMode.valueOf(string);
        JSONObject jSONObject = o.getJSONObject("parameters");
        Intrinsics.checkNotNull(jSONObject);
        float fM8675float = m8675float(jSONObject, "widthMm", 1.0f, 1000.0f);
        float fM8675float2 = m8675float(jSONObject, "heightMm", 1.0f, 1000.0f);
        int iInteger2 = integer(jSONObject, "rows", new IntRange(1, 100));
        int iInteger3 = integer(jSONObject, "columns", new IntRange(1, 100));
        int iInteger4 = integer(jSONObject, "textSizePercent", new IntRange(10, 500));
        float fM8675float3 = m8675float(jSONObject, "letterSpacingMm", -50.0f, 50.0f);
        float fM8675float4 = m8675float(jSONObject, "rowSpacingMm", 0.0f, 50.0f);
        float fM8675float5 = m8675float(jSONObject, "columnSpacingMm", 0.0f, 50.0f);
        float fM8675float6 = m8675float(jSONObject, "doubleLineSpacingMm", 0.0f, 50.0f);
        Iterator<T> it = directions.entrySet().iterator();
        while (true) {
            gridAlignmentValueOf = null;
            if (!it.hasNext()) {
                i = iInteger4;
                next = null;
                break;
            }
            next = it.next();
            i = iInteger4;
            if (Intrinsics.areEqual(((Map.Entry) next).getValue(), jSONObject.getString("textDirection"))) {
                break;
            }
            iInteger4 = i;
        }
        Map.Entry entry = (Map.Entry) next;
        if (entry == null || (str = (String) entry.getKey()) == null) {
            throw new IOException("文字方向无效");
        }
        Iterator<T> it2 = alignments.entrySet().iterator();
        while (true) {
            if (!it2.hasNext()) {
                str2 = str;
                f = fM8675float6;
                next2 = null;
                break;
            }
            next2 = it2.next();
            str2 = str;
            f = fM8675float6;
            if (Intrinsics.areEqual(((Map.Entry) next2).getValue(), jSONObject.getString("firstLineFormat"))) {
                break;
            }
            fM8675float6 = f;
            str = str2;
        }
        Map.Entry entry2 = (Map.Entry) next2;
        if (entry2 == null || (str3 = (String) entry2.getKey()) == null) {
            throw new IOException("首行格式无效");
        }
        int iInteger5 = integer(jSONObject, "paragraphIndent", new IntRange(0, creationModeValueOf == CreationMode.GRID ? 20 : 5));
        int i5 = jSONObject.getInt("rotationDegrees");
        if (!CollectionsKt.listOf((Object[]) new Integer[]{0, 90, 180, 270}).contains(Integer.valueOf(i5))) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        Unit unit = Unit.INSTANCE;
        boolean z = jSONObject.getBoolean("preserveAspectRatio");
        boolean z2 = jSONObject.has("keepDigitRunsInOneCell") ? jSONObject.getBoolean("keepDigitRunsInOneCell") : false;
        boolean zOptBoolean = jSONObject.optBoolean("outputBorders", false);
        boolean zOptBoolean2 = jSONObject.optBoolean("paragraphIndentEnabled", true);
        boolean zOptBoolean3 = jSONObject.optBoolean("doublePage", false);
        float fM8675float7 = jSONObject.has("pageGapMm") ? m8675float(jSONObject, "pageGapMm", 0.0f, 200.0f) : 0.0f;
        boolean zOptBoolean4 = jSONObject.optBoolean("mixedPageRows", false);
        if (jSONObject.has("leftPageRows")) {
            i2 = 1;
            i3 = 100;
            iInteger = integer(jSONObject, "leftPageRows", new IntRange(1, 100));
        } else {
            i2 = 1;
            i3 = 100;
            iInteger = 15;
        }
        PageParameters pageParameters = new PageParameters(fM8675float, fM8675float2, iInteger2, iInteger3, i, fM8675float3, fM8675float4, fM8675float5, f, str2, str3, iInteger5, i5, z, z2, zOptBoolean, zOptBoolean2, zOptBoolean3, fM8675float7, zOptBoolean4, iInteger, jSONObject.has("rightPageRows") ? integer(jSONObject, "rightPageRows", new IntRange(i2, i3)) : 15);
        JSONArray jSONArray = o.getJSONArray("fontChoices");
        Intrinsics.checkNotNullExpressionValue(jSONArray, "getJSONArray(...)");
        List<JSONObject> listObjects3 = objects(jSONArray);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listObjects3, 10));
        for (JSONObject jSONObject2 : listObjects3) {
            String string2 = jSONObject2.getString("name");
            Intrinsics.checkNotNull(string2);
            if (StringsKt.isBlank(string2)) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            Intrinsics.checkNotNullExpressionValue(string2, "also(...)");
            WorkbenchJson workbenchJson = INSTANCE;
            Intrinsics.checkNotNull(jSONObject2);
            arrayList.add(new FontChoice(string2, workbenchJson.integer(jSONObject2, "priority", new IntRange(0, 100)), workbenchJson.integer(jSONObject2, "sizePercent", new IntRange(10, 500))));
        }
        ArrayList arrayList2 = arrayList;
        if (!arrayList2.isEmpty()) {
            ArrayList arrayList3 = arrayList2;
            ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
            Iterator it3 = arrayList3.iterator();
            while (it3.hasNext()) {
                arrayList4.add(((FontChoice) it3.next()).getName());
            }
            if (CollectionsKt.distinct(arrayList4).size() == arrayList2.size()) {
                String string3 = o.getString(TextBundle.TEXT_ENTRY);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                int i6 = o.getInt("page");
                String string4 = o.getString("asset");
                Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                boolean z3 = o.getBoolean("saved");
                JSONObject jSONObjectOptJSONObject = o.optJSONObject("desktopExtensions");
                Map<String, String> mapStringMap = jSONObjectOptJSONObject != null ? stringMap(jSONObjectOptJSONObject) : null;
                if (mapStringMap == null) {
                    mapStringMap = MapsKt.emptyMap();
                }
                JSONObject jSONObjectOptJSONObject2 = o.optJSONObject("writingEffects");
                if (jSONObjectOptJSONObject2 == null || (writingEffects = WritingEffectsJson.INSTANCE.decode(jSONObjectOptJSONObject2)) == null) {
                    writingEffects = new WritingEffects(0, 0, 0, 0.0f, 0.0f, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, null, 0.0f, 0.0f, 0, false, 0, false, 0, null, false, 0, false, 0, false, 0, false, 0, false, 0, null, null, -1, 31, null);
                }
                JSONArray jSONArrayOptJSONArray2 = o.optJSONArray("baselineOverrides");
                if (jSONArrayOptJSONArray2 == null || (listObjects2 = objects(jSONArrayOptJSONArray2)) == null) {
                    i4 = i6;
                    str4 = string4;
                    arrayListEmptyList = null;
                } else {
                    List<JSONObject> list = listObjects2;
                    ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                    Iterator it4 = list.iterator();
                    while (it4.hasNext()) {
                        JSONObject jSONObject3 = (JSONObject) it4.next();
                        Iterator it5 = it4;
                        int i7 = i6;
                        String str6 = string4;
                        BaselineOverride baselineOverride = new BaselineOverride(jSONObject3.getInt("start"), jSONObject3.getInt("end"), jSONObject3.getInt("value"));
                        if (baselineOverride.getStart() < 0 || baselineOverride.getEnd() <= baselineOverride.getStart() || baselineOverride.getEnd() > o.getString(TextBundle.TEXT_ENTRY).length() || (value = baselineOverride.getValue()) < 0 || value >= 201) {
                            throw new IllegalArgumentException("Failed requirement.".toString());
                        }
                        arrayList5.add(baselineOverride);
                        it4 = it5;
                        i6 = i7;
                        string4 = str6;
                    }
                    i4 = i6;
                    str4 = string4;
                    arrayListEmptyList = arrayList5;
                }
                if (arrayListEmptyList == null) {
                    arrayListEmptyList = CollectionsKt.emptyList();
                }
                List list2 = arrayListEmptyList;
                JSONObject jSONObjectOptJSONObject3 = o.optJSONObject("fondant");
                if (jSONObjectOptJSONObject3 == null || (fondantWorkspace = FondantWorkspace.INSTANCE.read(jSONObjectOptJSONObject3)) == null) {
                    fondantWorkspace = new FondantWorkspace(null, null, false, 0, 0, false, null, null, 0.0f, 0.0f, false, null, 0, 0, 0.0f, 0.0f, 0.0f, false, false, null, null, 0.0f, 0.0f, false, 0.0f, 33554431, null);
                }
                String str7 = "getString(...)";
                String str8 = str4;
                String str9 = "end";
                EditorDraft editorDraft = new EditorDraft(creationModeValueOf, string3, pageParameters, i4, str8, arrayList2, z3, mapStringMap, writingEffects, list2, fondantWorkspace, null, null, null, 14336, null);
                if (editorDraft.getPage() < 0) {
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
                JSONObject jSONObjectOptJSONObject4 = o.optJSONObject("gridFormatting");
                if (jSONObjectOptJSONObject4 == null || (jSONArrayOptJSONArray = jSONObjectOptJSONObject4.optJSONArray("textSizes")) == null || (listObjects = objects(jSONArrayOptJSONArray)) == null) {
                    arrayListEmptyList2 = null;
                } else {
                    List<JSONObject> list3 = listObjects;
                    ArrayList arrayList6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
                    for (JSONObject jSONObject4 : list3) {
                        String str10 = str9;
                        TextSizeOverride textSizeOverride = new TextSizeOverride(jSONObject4.getInt("start"), jSONObject4.getInt(str10), jSONObject4.getInt("percent"));
                        if (textSizeOverride.getStart() < 0 || textSizeOverride.getEnd() <= textSizeOverride.getStart() || textSizeOverride.getEnd() > editorDraft.getText().length() || 10 > (percent = textSizeOverride.getPercent()) || percent >= 501) {
                            throw new IllegalArgumentException("Failed requirement.".toString());
                        }
                        arrayList6.add(textSizeOverride);
                        str9 = str10;
                    }
                    arrayListEmptyList2 = arrayList6;
                }
                if (arrayListEmptyList2 == null) {
                    arrayListEmptyList2 = CollectionsKt.emptyList();
                }
                JSONArray jSONArrayOptJSONArray3 = jSONObjectOptJSONObject4 != null ? jSONObjectOptJSONObject4.optJSONArray("alignments") : null;
                JSONObject jSONObjectOptJSONObject5 = o.optJSONObject("lesson");
                LessonDocument lessonDocument = (jSONObjectOptJSONObject5 == null || (lessonDocumentDecode = LessonJson.INSTANCE.decode(jSONObjectOptJSONObject5)) == null) ? new LessonDocument(null, null, null, null, null, 31, null) : lessonDocumentDecode;
                JSONObject jSONObjectOptJSONObject6 = o.optJSONObject("noteFormatting");
                NoteFormatting noteFormatting = (jSONObjectOptJSONObject6 == null || (noteFormattingDecode = NoteFormattingJson.INSTANCE.decode(jSONObjectOptJSONObject6, editorDraft.getText().length())) == null) ? new NoteFormatting(null, null, null, 0.0f, 0.0f, 0.0f, null, 127, null) : noteFormattingDecode;
                if (jSONArrayOptJSONArray3 == null) {
                    arrayListEmptyList3 = CollectionsKt.emptyList();
                } else {
                    IntRange intRangeUntil = RangesKt.until(0, jSONArrayOptJSONArray3.length());
                    ArrayList arrayList7 = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil, 10));
                    Iterator<Integer> it6 = intRangeUntil.iterator();
                    while (it6.hasNext()) {
                        int iNextInt = ((IntIterator) it6).nextInt();
                        if (jSONArrayOptJSONArray3.isNull(iNextInt)) {
                            str5 = str7;
                            gridAlignmentValueOf2 = null;
                        } else {
                            String string5 = jSONArrayOptJSONArray3.getString(iNextInt);
                            str5 = str7;
                            Intrinsics.checkNotNullExpressionValue(string5, str5);
                            gridAlignmentValueOf2 = GridAlignment.valueOf(string5);
                        }
                        arrayList7.add(gridAlignmentValueOf2);
                        str7 = str5;
                    }
                    arrayListEmptyList3 = arrayList7;
                }
                if (jSONObjectOptJSONObject4 != null && (strOptString = jSONObjectOptJSONObject4.optString("defaultAlignment")) != null) {
                    if (strOptString.length() <= 0) {
                        strOptString = null;
                    }
                    if (strOptString != null) {
                        gridAlignmentValueOf = GridAlignment.valueOf(strOptString);
                    }
                }
                return editorDraft.copy((12287 & 1) != 0 ? editorDraft.mode : null, (12287 & 2) != 0 ? editorDraft.text : null, (12287 & 4) != 0 ? editorDraft.parameters : null, (12287 & 8) != 0 ? editorDraft.page : 0, (12287 & 16) != 0 ? editorDraft.asset : null, (12287 & 32) != 0 ? editorDraft.fontChoices : null, (12287 & 64) != 0 ? editorDraft.saved : false, (12287 & 128) != 0 ? editorDraft.desktopExtensions : null, (12287 & 256) != 0 ? editorDraft.writingEffects : null, (12287 & 512) != 0 ? editorDraft.baselineOverrides : null, (12287 & 1024) != 0 ? editorDraft.fondant : null, (12287 & 2048) != 0 ? editorDraft.grid : new GridFormatting(arrayListEmptyList2, arrayListEmptyList3, gridAlignmentValueOf), (12287 & 4096) != 0 ? editorDraft.note : noteFormatting, (12287 & 8192) != 0 ? editorDraft.lesson : lessonDocument);
            }
        }
        throw new IllegalArgumentException("Failed requirement.".toString());
    }

    private final List<JSONObject> objects(JSONArray jSONArray) {
        IntRange intRangeUntil = RangesKt.until(0, jSONArray.length());
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil, 10));
        Iterator<Integer> it = intRangeUntil.iterator();
        while (it.hasNext()) {
            arrayList.add(jSONArray.getJSONObject(((IntIterator) it).nextInt()));
        }
        return arrayList;
    }

    private final List<String> strings(JSONArray jSONArray) {
        IntRange intRangeUntil = RangesKt.until(0, jSONArray.length());
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil, 10));
        Iterator<Integer> it = intRangeUntil.iterator();
        while (it.hasNext()) {
            arrayList.add(jSONArray.getString(((IntIterator) it).nextInt()));
        }
        return arrayList;
    }

    private final Map<String, String> stringMap(JSONObject jSONObject) {
        Iterator<String> itKeys = jSONObject.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        Sequence sequenceAsSequence = SequencesKt.asSequence(itKeys);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : sequenceAsSequence) {
            linkedHashMap.put(obj, jSONObject.getString((String) obj));
        }
        return linkedHashMap;
    }

    private final Map<String, Boolean> booleanMap(JSONObject jSONObject) {
        Iterator<String> itKeys = jSONObject.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        Sequence sequenceAsSequence = SequencesKt.asSequence(itKeys);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : sequenceAsSequence) {
            linkedHashMap.put(obj, Boolean.valueOf(jSONObject.getBoolean((String) obj)));
        }
        return linkedHashMap;
    }

    /* JADX INFO: renamed from: float, reason: not valid java name */
    private final float m8675float(JSONObject jSONObject, String str, float f, float f2) {
        float f3 = (float) jSONObject.getDouble(str);
        if (Math.abs(f3) > Float.MAX_VALUE || f > f3 || f3 > f2) {
            throw new IllegalArgumentException((str + " 无效").toString());
        }
        return f3;
    }

    private final int integer(JSONObject jSONObject, String str, IntRange intRange) throws JSONException {
        double d = jSONObject.getDouble(str);
        if (Math.abs(d) > Double.MAX_VALUE || d % 1.0d != 0.0d || d < intRange.getFirst() || d > intRange.getLast()) {
            throw new IllegalArgumentException((str + " 无效").toString());
        }
        return (int) d;
    }
}
