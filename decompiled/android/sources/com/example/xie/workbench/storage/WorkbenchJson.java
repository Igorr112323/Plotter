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
import org.json.JSONObject;

/* compiled from: WorkbenchJson.kt */
@Metadata(m443d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\bJ\u0015\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0000¢\u0006\u0002\b\u0013J\u0015\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0010H\u0000¢\u0006\u0002\b\u0016J\u001a\u0010\u0017\u001a\u0010\u0012\f\u0012\n \u0019*\u0004\u0018\u00010\u00100\u00100\u0018*\u00020\u001aH\u0002J\u001a\u0010\u001b\u001a\u0010\u0012\f\u0012\n \u0019*\u0004\u0018\u00010\b0\b0\u0018*\u00020\u001aH\u0002J\u0018\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007*\u00020\u0010H\u0002J\u0018\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u001e0\u0007*\u00020\u0010H\u0002J$\u0010\u001f\u001a\u00020 *\u00020\u00102\u0006\u0010!\u001a\u00020\b2\u0006\u0010\"\u001a\u00020 2\u0006\u0010#\u001a\u00020 H\u0002J\u001c\u0010$\u001a\u00020\u0005*\u00020\u00102\u0006\u0010!\u001a\u00020\b2\u0006\u0010%\u001a\u00020&H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006'"}, m444d2 = {"Lcom/example/xie/workbench/storage/WorkbenchJson;", "", "<init>", "()V", "VERSION", "", "directions", "", "", "alignments", "encode", "state", "Lcom/example/xie/workbench/storage/WorkbenchSnapshot;", "decode", TextBundle.TEXT_ENTRY, "draftJson", "Lorg/json/JSONObject;", "draft", "Lcom/example/xie/workbench/EditorDraft;", "draftJson$app", "readDraft", "o", "readDraft$app", "objects", "", "kotlin.jvm.PlatformType", "Lorg/json/JSONArray;", "strings", "stringMap", "booleanMap", "", "float", "", "key", "min", "max", "integer", "range", "Lkotlin/ranges/IntRange;", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class WorkbenchJson {
    public static final int VERSION = 5;
    public static final WorkbenchJson INSTANCE = new WorkbenchJson();
    private static final Map<String, String> directions = MapsKt.mapOf(TuplesKt.m451to("横向", "Horizontal"), TuplesKt.m451to("竖向右向左", "VerticalRightToLeft"), TuplesKt.m451to("竖向左向右", "VerticalLeftToRight"));
    private static final Map<String, String> alignments = MapsKt.mapOf(TuplesKt.m451to("首行左对齐", "LeftAlign"), TuplesKt.m451to("首行右对齐", "RightAlign"), TuplesKt.m451to("首行居中", "Center"), TuplesKt.m451to("首行缩进", "Indent"));
    public static final int $stable = 8;

    private WorkbenchJson() {
    }

    public final String encode(WorkbenchSnapshot state) {
        Intrinsics.checkNotNullParameter(state, "state");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("schemaVersion", 5);
        WritingEffects characterEffects = state.getCharacterEffects();
        if (characterEffects != null) {
            jSONObject.put("characterEffects", WritingEffectsJson.INSTANCE.encode(characterEffects));
        }
        Collection<EditorDraft> values = state.getDrafts().values();
        WorkbenchJson workbenchJson = INSTANCE;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(values, 10));
        Iterator<T> it = values.iterator();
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
        String jSONObject4 = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(jSONObject4, "toString(...)");
        return jSONObject4;
    }

    public final WorkbenchSnapshot decode(String text) {
        LinkedHashMap linkedHashMap;
        Integer valueOf;
        Map<String, String> stringMap;
        Intrinsics.checkNotNullParameter(text, "text");
        JSONObject jSONObject = new JSONObject(StringsKt.removePrefix(text, (CharSequence) "\ufeff"));
        int i = jSONObject.getInt("schemaVersion");
        if (i > 5) {
            throw new UnsupportedStoreVersion(i);
        }
        if (1 > i || i >= 6) {
            throw new IllegalArgumentException("不支持的数据版本".toString());
        }
        JSONArray jSONArray = jSONObject.getJSONArray("drafts");
        Intrinsics.checkNotNullExpressionValue(jSONArray, "getJSONArray(...)");
        List<JSONObject> objects = objects(jSONArray);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(objects, 10));
        Iterator<T> it = objects.iterator();
        while (it.hasNext()) {
            arrayList.add(readDraft$app((JSONObject) it.next()));
        }
        ArrayList arrayList2 = arrayList;
        if (i < 4) {
            ArrayList arrayList3 = arrayList2;
            if (!(arrayList3 instanceof Collection) || !arrayList3.isEmpty()) {
                Iterator it2 = arrayList3.iterator();
                while (it2.hasNext()) {
                    if (((EditorDraft) it2.next()).getMode() == CreationMode.LESSON) {
                        break;
                    }
                }
            }
            arrayList2 = CollectionsKt.plus((Collection<? extends EditorDraft>) arrayList2, new EditorDraft(CreationMode.LESSON, "", new PageParameters(0.0f, 0.0f, 0, 0, 0, 0.0f, 0.0f, 0.0f, 0.0f, null, null, 0, 0, false, false, false, false, false, 0.0f, false, 0, 0, 4192191, null), 0, null, null, false, null, null, null, null, null, null, null, 16376, null));
        }
        if (i < 5) {
            List list = arrayList2;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it3 = list.iterator();
                while (it3.hasNext()) {
                    if (((EditorDraft) it3.next()).getMode() == CreationMode.TABLE) {
                        break;
                    }
                }
            }
            arrayList2 = CollectionsKt.plus((Collection<? extends EditorDraft>) arrayList2, new EditorDraft(CreationMode.TABLE, "", new PageParameters(0.0f, 0.0f, 0, 0, 0, 0.0f, 0.0f, 0.0f, 0.0f, null, null, 0, 0, false, false, false, false, false, 0.0f, false, 0, 0, 4192191, null), 0, null, null, false, null, null, null, null, null, null, null, 16376, null));
        }
        List list2 = arrayList2;
        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator it4 = list2.iterator();
        while (it4.hasNext()) {
            arrayList4.add(((EditorDraft) it4.next()).getMode());
        }
        if (!Intrinsics.areEqual(CollectionsKt.toSet(arrayList4), CollectionsKt.toSet(CreationMode.getEntries())) || arrayList2.size() != CreationMode.getEntries().size()) {
            throw new IllegalArgumentException("创作数据不完整".toString());
        }
        JSONArray jSONArray2 = jSONObject.getJSONArray("tasks");
        Intrinsics.checkNotNullExpressionValue(jSONArray2, "getJSONArray(...)");
        List<JSONObject> objects2 = objects(jSONArray2);
        ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(objects2, 10));
        for (JSONObject jSONObject2 : objects2) {
            int i2 = jSONObject2.getInt("id");
            if (i2 <= 0) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            String string = jSONObject2.getString(MessageBundle.TITLE_ENTRY);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            WorkbenchJson workbenchJson = INSTANCE;
            JSONObject jSONObject3 = jSONObject2.getJSONObject("draft");
            Intrinsics.checkNotNullExpressionValue(jSONObject3, "getJSONObject(...)");
            EditorDraft readDraft$app = workbenchJson.readDraft$app(jSONObject3);
            String string2 = jSONObject2.getString(NotificationCompat.CATEGORY_STATUS);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            TaskStatus valueOf2 = TaskStatus.valueOf(string2);
            int i3 = jSONObject2.getInt(NotificationCompat.CATEGORY_PROGRESS);
            if (i3 < 0 || i3 >= 101) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            Unit unit = Unit.INSTANCE;
            String string3 = jSONObject2.getString("time");
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            JSONArray jSONArray3 = jSONObject2.getJSONArray("logs");
            Intrinsics.checkNotNullExpressionValue(jSONArray3, "getJSONArray(...)");
            arrayList5.add(new DemoTask(i2, string, readDraft$app, valueOf2, i3, string3, workbenchJson.strings(jSONArray3), jSONObject2.optLong("createdAtEpochMs", 0L), jSONObject2.optLong("updatedAtEpochMs", 0L)));
        }
        ArrayList arrayList6 = arrayList5;
        ArrayList arrayList7 = arrayList6;
        ArrayList arrayList8 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList7, 10));
        Iterator it5 = arrayList7.iterator();
        while (it5.hasNext()) {
            arrayList8.add(Integer.valueOf(((DemoTask) it5.next()).getId()));
        }
        if (CollectionsKt.distinct(arrayList8).size() != arrayList6.size()) {
            throw new IllegalArgumentException("任务编号重复".toString());
        }
        JSONArray jSONArray4 = jSONObject.getJSONArray("templateIds");
        IntRange until = RangesKt.until(0, jSONArray4.length());
        ArrayList arrayList9 = new ArrayList(CollectionsKt.collectionSizeOrDefault(until, 10));
        Iterator<Integer> it6 = until.iterator();
        while (it6.hasNext()) {
            arrayList9.add(Integer.valueOf(jSONArray4.getInt(((IntIterator) it6).nextInt())));
        }
        ArrayList arrayList10 = arrayList9;
        JSONObject jSONObject4 = jSONObject.getJSONObject("templateNames");
        Intrinsics.checkNotNullExpressionValue(jSONObject4, "getJSONObject(...)");
        Map<String, String> stringMap2 = stringMap(jSONObject4);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt.mapCapacity(stringMap2.size()));
        Iterator<T> it7 = stringMap2.entrySet().iterator();
        while (it7.hasNext()) {
            Map.Entry entry = (Map.Entry) it7.next();
            linkedHashMap2.put(Integer.valueOf(Integer.parseInt((String) entry.getKey())), entry.getValue());
        }
        ArrayList arrayList11 = arrayList10;
        if (CollectionsKt.distinct(arrayList11).size() == arrayList10.size()) {
            if (!(arrayList11 instanceof Collection) || !arrayList11.isEmpty()) {
                Iterator it8 = arrayList11.iterator();
                loop11: while (it8.hasNext()) {
                    int intValue = ((Number) it8.next()).intValue();
                    if (!(arrayList7 instanceof Collection) || !arrayList7.isEmpty()) {
                        Iterator it9 = arrayList7.iterator();
                        while (it9.hasNext()) {
                            if (((DemoTask) it9.next()).getId() == intValue) {
                                break;
                            }
                        }
                        break loop11;
                    }
                    break;
                }
            }
            if (Intrinsics.areEqual(CollectionsKt.toSet(linkedHashMap2.keySet()), CollectionsKt.toSet(arrayList11))) {
                JSONObject optJSONObject = jSONObject.optJSONObject("pendingText");
                if (optJSONObject == null || (stringMap = stringMap(optJSONObject)) == null) {
                    linkedHashMap = null;
                } else {
                    linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(stringMap.size()));
                    Iterator<T> it10 = stringMap.entrySet().iterator();
                    while (it10.hasNext()) {
                        Map.Entry entry2 = (Map.Entry) it10.next();
                        linkedHashMap.put(CreationMode.valueOf((String) entry2.getKey()), entry2.getValue());
                    }
                }
                if (linkedHashMap == null) {
                    linkedHashMap = MapsKt.emptyMap();
                }
                JSONObject jSONObject5 = jSONObject.getJSONObject("preferences");
                int i4 = jSONObject.getInt("nextTaskId");
                Iterator it11 = arrayList7.iterator();
                if (it11.hasNext()) {
                    valueOf = Integer.valueOf(((DemoTask) it11.next()).getId());
                    while (it11.hasNext()) {
                        Integer valueOf3 = Integer.valueOf(((DemoTask) it11.next()).getId());
                        if (valueOf.compareTo(valueOf3) < 0) {
                            valueOf = valueOf3;
                        }
                    }
                } else {
                    valueOf = null;
                }
                Integer num = valueOf;
                if (i4 <= (num != null ? num.intValue() : 0)) {
                    throw new IllegalArgumentException("任务计数器无效".toString());
                }
                LinkedHashMap linkedHashMap3 = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list2, 10)), 16));
                for (Object obj : list2) {
                    linkedHashMap3.put(((EditorDraft) obj).getMode(), obj);
                }
                String string4 = jSONObject.getString("selectedMode");
                Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                CreationMode valueOf4 = CreationMode.valueOf(string4);
                Integer decode$reference = decode$reference(jSONObject, arrayList6, "editingTaskId");
                Integer decode$reference2 = decode$reference(jSONObject, arrayList6, "selectedTaskId");
                JSONArray jSONArray5 = jSONObject.getJSONArray("installedFonts");
                Intrinsics.checkNotNullExpressionValue(jSONArray5, "getJSONArray(...)");
                List<String> strings = strings(jSONArray5);
                String string5 = jSONObject.getString("selectedFont");
                Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                JSONObject jSONObject6 = jSONObject.getJSONObject("toggles");
                Intrinsics.checkNotNullExpressionValue(jSONObject6, "getJSONObject(...)");
                Map<String, Boolean> booleanMap = booleanMap(jSONObject6);
                JSONObject jSONObject7 = jSONObject.getJSONObject("values");
                Intrinsics.checkNotNullExpressionValue(jSONObject7, "getJSONObject(...)");
                Map<String, String> stringMap3 = stringMap(jSONObject7);
                boolean z = jSONObject5.getBoolean("laserMode");
                String string6 = jSONObject5.getString("speedPreset");
                Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
                Intrinsics.checkNotNull(jSONObject5);
                float m8675float = m8675float(jSONObject5, "baseline", -10.0f, 10.0f);
                float m8675float2 = m8675float(jSONObject5, "floating", 0.0f, 100.0f);
                float m8675float3 = m8675float(jSONObject5, "fontDeformation", 0.0f, 100.0f);
                float m8675float4 = m8675float(jSONObject5, "strokeDeformation", 0.0f, 100.0f);
                String string7 = jSONObject5.getString("characterSelection");
                Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
                boolean z2 = jSONObject5.getBoolean("keepAwake");
                int i5 = jSONObject5.getInt("jogDistanceMm");
                if (!WorkbenchStateKt.getJogDistancesMm().contains(Integer.valueOf(i5))) {
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
                Unit unit2 = Unit.INSTANCE;
                JSONObject optJSONObject2 = jSONObject.optJSONObject("characterEffects");
                return new WorkbenchSnapshot(linkedHashMap3, linkedHashMap, arrayList6, linkedHashMap2, arrayList10, valueOf4, decode$reference, decode$reference2, i4, strings, string5, booleanMap, stringMap3, z, string6, m8675float, m8675float2, m8675float3, m8675float4, string7, z2, i5, optJSONObject2 != null ? WritingEffectsJson.INSTANCE.decode(optJSONObject2) : null);
            }
        }
        throw new IllegalArgumentException("模版关联不完整".toString());
    }

    private static final Integer decode$reference(JSONObject jSONObject, List<DemoTask> list, String str) {
        if (jSONObject.isNull(str)) {
            return null;
        }
        Integer valueOf = Integer.valueOf(jSONObject.getInt(str));
        int intValue = valueOf.intValue();
        List<DemoTask> list2 = list;
        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                if (((DemoTask) it.next()).getId() == intValue) {
                    return valueOf;
                }
            }
        }
        throw new IllegalArgumentException("Failed requirement.".toString());
    }

    public final JSONObject draftJson$app(EditorDraft draft) {
        Object obj;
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
        JSONObject put = jSONObject3.put("textSizes", new JSONArray((Collection) arrayList3));
        List<GridAlignment> alignments2 = draft.getGrid().getAlignments();
        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(alignments2, 10));
        for (GridAlignment gridAlignment : alignments2) {
            if (gridAlignment == null || (obj = gridAlignment.name()) == null) {
                obj = JSONObject.NULL;
            }
            arrayList4.add(obj);
        }
        JSONObject put2 = put.put("alignments", new JSONArray((Collection) arrayList4));
        GridAlignment defaultAlignment = draft.getGrid().getDefaultAlignment();
        jSONObject.put("gridFormatting", put2.put("defaultAlignment", defaultAlignment != null ? defaultAlignment.name() : null));
        return jSONObject;
    }

    public final EditorDraft readDraft$app(JSONObject o) {
        GridAlignment gridAlignment;
        int i;
        Object obj;
        String str;
        String str2;
        float f;
        Object obj2;
        String str3;
        boolean z;
        int i2;
        float f2;
        float f3;
        boolean z2;
        float f4;
        int i3;
        int i4;
        int i5;
        WritingEffects writingEffects;
        String str4;
        PageParameters pageParameters;
        int i6;
        String str5;
        ArrayList arrayList;
        FondantWorkspace fondantWorkspace;
        ArrayList arrayList2;
        ArrayList arrayList3;
        String str6;
        GridAlignment valueOf;
        EditorDraft copy;
        String optString;
        NoteFormatting decode;
        LessonDocument decode2;
        JSONArray optJSONArray;
        List<JSONObject> objects;
        int percent;
        List<JSONObject> objects2;
        int value;
        Intrinsics.checkNotNullParameter(o, "o");
        String string = o.getString("mode");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        CreationMode valueOf2 = CreationMode.valueOf(string);
        JSONObject jSONObject = o.getJSONObject("parameters");
        Intrinsics.checkNotNull(jSONObject);
        float m8675float = m8675float(jSONObject, "widthMm", 1.0f, 1000.0f);
        float m8675float2 = m8675float(jSONObject, "heightMm", 1.0f, 1000.0f);
        int integer = integer(jSONObject, "rows", new IntRange(1, 100));
        int integer2 = integer(jSONObject, "columns", new IntRange(1, 100));
        int integer3 = integer(jSONObject, "textSizePercent", new IntRange(10, 500));
        float m8675float3 = m8675float(jSONObject, "letterSpacingMm", -50.0f, 50.0f);
        float m8675float4 = m8675float(jSONObject, "rowSpacingMm", 0.0f, 50.0f);
        float m8675float5 = m8675float(jSONObject, "columnSpacingMm", 0.0f, 50.0f);
        float m8675float6 = m8675float(jSONObject, "doubleLineSpacingMm", 0.0f, 50.0f);
        Iterator<T> it = directions.entrySet().iterator();
        while (true) {
            gridAlignment = null;
            if (!it.hasNext()) {
                i = integer3;
                obj = null;
                break;
            }
            obj = it.next();
            i = integer3;
            if (Intrinsics.areEqual(((Map.Entry) obj).getValue(), jSONObject.getString("textDirection"))) {
                break;
            }
            integer3 = i;
        }
        Map.Entry entry = (Map.Entry) obj;
        if (entry == null || (str = (String) entry.getKey()) == null) {
            throw new IOException("文字方向无效");
        }
        Iterator<T> it2 = alignments.entrySet().iterator();
        while (true) {
            if (!it2.hasNext()) {
                str2 = str;
                f = m8675float6;
                obj2 = null;
                break;
            }
            obj2 = it2.next();
            str2 = str;
            f = m8675float6;
            if (Intrinsics.areEqual(((Map.Entry) obj2).getValue(), jSONObject.getString("firstLineFormat"))) {
                break;
            }
            m8675float6 = f;
            str = str2;
        }
        Map.Entry entry2 = (Map.Entry) obj2;
        if (entry2 == null || (str3 = (String) entry2.getKey()) == null) {
            throw new IOException("首行格式无效");
        }
        int integer4 = integer(jSONObject, "paragraphIndent", new IntRange(0, valueOf2 == CreationMode.GRID ? 20 : 5));
        int i7 = jSONObject.getInt("rotationDegrees");
        if (!CollectionsKt.listOf((Object[]) new Integer[]{0, 90, 180, 270}).contains(Integer.valueOf(i7))) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        Unit unit = Unit.INSTANCE;
        boolean z3 = jSONObject.getBoolean("preserveAspectRatio");
        boolean z4 = jSONObject.has("keepDigitRunsInOneCell") ? jSONObject.getBoolean("keepDigitRunsInOneCell") : false;
        boolean optBoolean = jSONObject.optBoolean("outputBorders", false);
        boolean optBoolean2 = jSONObject.optBoolean("paragraphIndentEnabled", true);
        boolean optBoolean3 = jSONObject.optBoolean("doublePage", false);
        if (jSONObject.has("pageGapMm")) {
            z = optBoolean3;
            i2 = integer4;
            f2 = m8675float(jSONObject, "pageGapMm", 0.0f, 200.0f);
        } else {
            z = optBoolean3;
            i2 = integer4;
            f2 = 0.0f;
        }
        boolean optBoolean4 = jSONObject.optBoolean("mixedPageRows", false);
        if (jSONObject.has("leftPageRows")) {
            f3 = f2;
            z2 = optBoolean4;
            f4 = m8675float5;
            i3 = 1;
            i4 = 100;
            i5 = integer(jSONObject, "leftPageRows", new IntRange(1, 100));
        } else {
            f3 = f2;
            z2 = optBoolean4;
            f4 = m8675float5;
            i3 = 1;
            i4 = 100;
            i5 = 15;
        }
        PageParameters pageParameters2 = new PageParameters(m8675float, m8675float2, integer, integer2, i, m8675float3, m8675float4, f4, f, str2, str3, i2, i7, z3, z4, optBoolean, optBoolean2, z, f3, z2, i5, jSONObject.has("rightPageRows") ? integer(jSONObject, "rightPageRows", new IntRange(i3, i4)) : 15);
        JSONArray jSONArray = o.getJSONArray("fontChoices");
        Intrinsics.checkNotNullExpressionValue(jSONArray, "getJSONArray(...)");
        List<JSONObject> objects3 = objects(jSONArray);
        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(objects3, 10));
        for (JSONObject jSONObject2 : objects3) {
            String string2 = jSONObject2.getString("name");
            Intrinsics.checkNotNull(string2);
            if (StringsKt.isBlank(string2)) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            Intrinsics.checkNotNullExpressionValue(string2, "also(...)");
            WorkbenchJson workbenchJson = INSTANCE;
            Intrinsics.checkNotNull(jSONObject2);
            arrayList4.add(new FontChoice(string2, workbenchJson.integer(jSONObject2, "priority", new IntRange(0, 100)), workbenchJson.integer(jSONObject2, "sizePercent", new IntRange(10, 500))));
        }
        ArrayList arrayList5 = arrayList4;
        if (!arrayList5.isEmpty()) {
            ArrayList arrayList6 = arrayList5;
            ArrayList arrayList7 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList6, 10));
            Iterator it3 = arrayList6.iterator();
            while (it3.hasNext()) {
                arrayList7.add(((FontChoice) it3.next()).getName());
            }
            if (CollectionsKt.distinct(arrayList7).size() == arrayList5.size()) {
                String string3 = o.getString(TextBundle.TEXT_ENTRY);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                int i8 = o.getInt("page");
                String string4 = o.getString("asset");
                Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                boolean z5 = o.getBoolean("saved");
                JSONObject optJSONObject = o.optJSONObject("desktopExtensions");
                Map<String, String> stringMap = optJSONObject != null ? stringMap(optJSONObject) : null;
                if (stringMap == null) {
                    stringMap = MapsKt.emptyMap();
                }
                JSONObject optJSONObject2 = o.optJSONObject("writingEffects");
                if (optJSONObject2 == null || (writingEffects = WritingEffectsJson.INSTANCE.decode(optJSONObject2)) == null) {
                    writingEffects = new WritingEffects(0, 0, 0, 0.0f, 0.0f, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, null, 0.0f, 0.0f, 0, false, 0, false, 0, null, false, 0, false, 0, false, 0, false, 0, false, 0, null, null, -1, 31, null);
                }
                JSONArray optJSONArray2 = o.optJSONArray("baselineOverrides");
                if (optJSONArray2 == null || (objects2 = objects(optJSONArray2)) == null) {
                    str4 = string3;
                    pageParameters = pageParameters2;
                    i6 = i8;
                    str5 = string4;
                    arrayList = null;
                } else {
                    List<JSONObject> list = objects2;
                    str4 = string3;
                    pageParameters = pageParameters2;
                    ArrayList arrayList8 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                    Iterator it4 = list.iterator();
                    while (it4.hasNext()) {
                        JSONObject jSONObject3 = (JSONObject) it4.next();
                        Iterator it5 = it4;
                        int i9 = i8;
                        String str7 = string4;
                        BaselineOverride baselineOverride = new BaselineOverride(jSONObject3.getInt("start"), jSONObject3.getInt("end"), jSONObject3.getInt("value"));
                        if (baselineOverride.getStart() < 0 || baselineOverride.getEnd() <= baselineOverride.getStart() || baselineOverride.getEnd() > o.getString(TextBundle.TEXT_ENTRY).length() || (value = baselineOverride.getValue()) < 0 || value >= 201) {
                            throw new IllegalArgumentException("Failed requirement.".toString());
                        }
                        arrayList8.add(baselineOverride);
                        it4 = it5;
                        i8 = i9;
                        string4 = str7;
                    }
                    i6 = i8;
                    str5 = string4;
                    arrayList = arrayList8;
                }
                if (arrayList == null) {
                    arrayList = CollectionsKt.emptyList();
                }
                List list2 = arrayList;
                JSONObject optJSONObject3 = o.optJSONObject("fondant");
                if (optJSONObject3 == null || (fondantWorkspace = FondantWorkspace.INSTANCE.read(optJSONObject3)) == null) {
                    fondantWorkspace = new FondantWorkspace(null, null, false, 0, 0, false, null, null, 0.0f, 0.0f, false, null, 0, 0, 0.0f, 0.0f, 0.0f, false, false, null, null, 0.0f, 0.0f, false, 0.0f, 33554431, null);
                }
                String str8 = "getString(...)";
                String str9 = str5;
                String str10 = "end";
                EditorDraft editorDraft = new EditorDraft(valueOf2, str4, pageParameters, i6, str9, arrayList5, z5, stringMap, writingEffects, list2, fondantWorkspace, null, null, null, 14336, null);
                if (editorDraft.getPage() < 0) {
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
                JSONObject optJSONObject4 = o.optJSONObject("gridFormatting");
                if (optJSONObject4 == null || (optJSONArray = optJSONObject4.optJSONArray("textSizes")) == null || (objects = objects(optJSONArray)) == null) {
                    arrayList2 = null;
                } else {
                    List<JSONObject> list3 = objects;
                    ArrayList arrayList9 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
                    for (JSONObject jSONObject4 : list3) {
                        String str11 = str10;
                        TextSizeOverride textSizeOverride = new TextSizeOverride(jSONObject4.getInt("start"), jSONObject4.getInt(str11), jSONObject4.getInt("percent"));
                        if (textSizeOverride.getStart() < 0 || textSizeOverride.getEnd() <= textSizeOverride.getStart() || textSizeOverride.getEnd() > editorDraft.getText().length() || 10 > (percent = textSizeOverride.getPercent()) || percent >= 501) {
                            throw new IllegalArgumentException("Failed requirement.".toString());
                        }
                        arrayList9.add(textSizeOverride);
                        str10 = str11;
                    }
                    arrayList2 = arrayList9;
                }
                if (arrayList2 == null) {
                    arrayList2 = CollectionsKt.emptyList();
                }
                JSONArray optJSONArray3 = optJSONObject4 != null ? optJSONObject4.optJSONArray("alignments") : null;
                JSONObject optJSONObject5 = o.optJSONObject("lesson");
                LessonDocument lessonDocument = (optJSONObject5 == null || (decode2 = LessonJson.INSTANCE.decode(optJSONObject5)) == null) ? new LessonDocument(null, null, null, null, null, 31, null) : decode2;
                JSONObject optJSONObject6 = o.optJSONObject("noteFormatting");
                NoteFormatting noteFormatting = (optJSONObject6 == null || (decode = NoteFormattingJson.INSTANCE.decode(optJSONObject6, editorDraft.getText().length())) == null) ? new NoteFormatting(null, null, null, 0.0f, 0.0f, 0.0f, null, 127, null) : decode;
                if (optJSONArray3 == null) {
                    arrayList3 = CollectionsKt.emptyList();
                } else {
                    IntRange until = RangesKt.until(0, optJSONArray3.length());
                    ArrayList arrayList10 = new ArrayList(CollectionsKt.collectionSizeOrDefault(until, 10));
                    Iterator<Integer> it6 = until.iterator();
                    while (it6.hasNext()) {
                        int nextInt = ((IntIterator) it6).nextInt();
                        if (optJSONArray3.isNull(nextInt)) {
                            str6 = str8;
                            valueOf = null;
                        } else {
                            String string5 = optJSONArray3.getString(nextInt);
                            str6 = str8;
                            Intrinsics.checkNotNullExpressionValue(string5, str6);
                            valueOf = GridAlignment.valueOf(string5);
                        }
                        arrayList10.add(valueOf);
                        str8 = str6;
                    }
                    arrayList3 = arrayList10;
                }
                if (optJSONObject4 != null && (optString = optJSONObject4.optString("defaultAlignment")) != null) {
                    if (optString.length() <= 0) {
                        optString = null;
                    }
                    if (optString != null) {
                        gridAlignment = GridAlignment.valueOf(optString);
                    }
                }
                copy = editorDraft.copy((r29 & 1) != 0 ? editorDraft.mode : null, (r29 & 2) != 0 ? editorDraft.text : null, (r29 & 4) != 0 ? editorDraft.parameters : null, (r29 & 8) != 0 ? editorDraft.page : 0, (r29 & 16) != 0 ? editorDraft.asset : null, (r29 & 32) != 0 ? editorDraft.fontChoices : null, (r29 & 64) != 0 ? editorDraft.saved : false, (r29 & 128) != 0 ? editorDraft.desktopExtensions : null, (r29 & 256) != 0 ? editorDraft.writingEffects : null, (r29 & 512) != 0 ? editorDraft.baselineOverrides : null, (r29 & 1024) != 0 ? editorDraft.fondant : null, (r29 & 2048) != 0 ? editorDraft.grid : new GridFormatting(arrayList2, arrayList3, gridAlignment), (r29 & 4096) != 0 ? editorDraft.note : noteFormatting, (r29 & 8192) != 0 ? editorDraft.lesson : lessonDocument);
                return copy;
            }
        }
        throw new IllegalArgumentException("Failed requirement.".toString());
    }

    private final List<JSONObject> objects(JSONArray jSONArray) {
        IntRange until = RangesKt.until(0, jSONArray.length());
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(until, 10));
        Iterator<Integer> it = until.iterator();
        while (it.hasNext()) {
            arrayList.add(jSONArray.getJSONObject(((IntIterator) it).nextInt()));
        }
        return arrayList;
    }

    private final List<String> strings(JSONArray jSONArray) {
        IntRange until = RangesKt.until(0, jSONArray.length());
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(until, 10));
        Iterator<Integer> it = until.iterator();
        while (it.hasNext()) {
            arrayList.add(jSONArray.getString(((IntIterator) it).nextInt()));
        }
        return arrayList;
    }

    private final Map<String, String> stringMap(JSONObject jSONObject) {
        Iterator<String> keys = jSONObject.keys();
        Intrinsics.checkNotNullExpressionValue(keys, "keys(...)");
        Sequence asSequence = SequencesKt.asSequence(keys);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : asSequence) {
            linkedHashMap.put(obj, jSONObject.getString((String) obj));
        }
        return linkedHashMap;
    }

    private final Map<String, Boolean> booleanMap(JSONObject jSONObject) {
        Iterator<String> keys = jSONObject.keys();
        Intrinsics.checkNotNullExpressionValue(keys, "keys(...)");
        Sequence asSequence = SequencesKt.asSequence(keys);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : asSequence) {
            linkedHashMap.put(obj, Boolean.valueOf(jSONObject.getBoolean((String) obj)));
        }
        return linkedHashMap;
    }

    /* renamed from: float, reason: not valid java name */
    private final float m8675float(JSONObject jSONObject, String str, float f, float f2) {
        float f3 = (float) jSONObject.getDouble(str);
        if (Math.abs(f3) > Float.MAX_VALUE || f > f3 || f3 > f2) {
            throw new IllegalArgumentException((str + " 无效").toString());
        }
        return f3;
    }

    private final int integer(JSONObject jSONObject, String str, IntRange intRange) {
        double d = jSONObject.getDouble(str);
        if (Math.abs(d) > Double.MAX_VALUE || d % 1.0d != 0.0d || d < intRange.getFirst() || d > intRange.getLast()) {
            throw new IllegalArgumentException((str + " 无效").toString());
        }
        return (int) d;
    }
}
