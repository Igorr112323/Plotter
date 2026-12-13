package com.example.xie.workbench.storage;

import com.example.xie.workbench.CreationMode;
import com.example.xie.workbench.DemoTask;
import com.example.xie.workbench.EditorDraft;
import com.example.xie.workbench.TaskStatus;
import com.example.xie.workbench.writing.WritingEffects;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkbenchSnapshot.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\bB\b\u0087\b\u0018\u00002\u00020\u0001B\u0095\u0002\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u0003\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00070\u0003\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\t\u0012\u0006\u0010\u000e\u001a\u00020\u0004\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u0011\u001a\u00020\f\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\t\u0012\u0006\u0010\u0013\u001a\u00020\u0007\u0012\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00150\u0003\u0012\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0003\u0012\u0006\u0010\u0017\u001a\u00020\u0015\u0012\u0006\u0010\u0018\u001a\u00020\u0007\u0012\u0006\u0010\u0019\u001a\u00020\u001a\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001c\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001a\u0012\u0006\u0010\u001e\u001a\u00020\u0007\u0012\u0006\u0010\u001f\u001a\u00020\u0015\u0012\u0006\u0010 \u001a\u00020\f\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\"¢\u0006\u0004\b#\u0010$J\u0006\u0010F\u001a\u00020\u0000J\u0015\u0010G\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u0015\u0010H\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u0003HÆ\u0003J\u000f\u0010I\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J\u0015\u0010J\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00070\u0003HÆ\u0003J\u000f\u0010K\u001a\b\u0012\u0004\u0012\u00020\f0\tHÆ\u0003J\t\u0010L\u001a\u00020\u0004HÆ\u0003J\u0010\u0010M\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010/J\u0010\u0010N\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010/J\t\u0010O\u001a\u00020\fHÆ\u0003J\u000f\u0010P\u001a\b\u0012\u0004\u0012\u00020\u00070\tHÆ\u0003J\t\u0010Q\u001a\u00020\u0007HÆ\u0003J\u0015\u0010R\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00150\u0003HÆ\u0003J\u0015\u0010S\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0003HÆ\u0003J\t\u0010T\u001a\u00020\u0015HÆ\u0003J\t\u0010U\u001a\u00020\u0007HÆ\u0003J\t\u0010V\u001a\u00020\u001aHÆ\u0003J\t\u0010W\u001a\u00020\u001aHÆ\u0003J\t\u0010X\u001a\u00020\u001aHÆ\u0003J\t\u0010Y\u001a\u00020\u001aHÆ\u0003J\t\u0010Z\u001a\u00020\u0007HÆ\u0003J\t\u0010[\u001a\u00020\u0015HÆ\u0003J\t\u0010\\\u001a\u00020\fHÆ\u0003J\u000b\u0010]\u001a\u0004\u0018\u00010\"HÆ\u0003JÈ\u0002\u0010^\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u00032\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00070\u00032\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\t2\b\b\u0002\u0010\u000e\u001a\u00020\u00042\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u0011\u001a\u00020\f2\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\t2\b\b\u0002\u0010\u0013\u001a\u00020\u00072\u0014\b\u0002\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00150\u00032\u0014\b\u0002\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00032\b\b\u0002\u0010\u0017\u001a\u00020\u00152\b\b\u0002\u0010\u0018\u001a\u00020\u00072\b\b\u0002\u0010\u0019\u001a\u00020\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u001a2\b\b\u0002\u0010\u001c\u001a\u00020\u001a2\b\b\u0002\u0010\u001d\u001a\u00020\u001a2\b\b\u0002\u0010\u001e\u001a\u00020\u00072\b\b\u0002\u0010\u001f\u001a\u00020\u00152\b\b\u0002\u0010 \u001a\u00020\f2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\"HÆ\u0001¢\u0006\u0002\u0010_J\u0013\u0010`\u001a\u00020\u00152\b\u0010a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010b\u001a\u00020\fHÖ\u0001J\t\u0010c\u001a\u00020\u0007HÖ\u0001R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010&R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u001d\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00070\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010&R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\t¢\u0006\b\n\u0000\u001a\u0004\b+\u0010)R\u0011\u0010\u000e\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0015\u0010\u000f\u001a\u0004\u0018\u00010\f¢\u0006\n\n\u0002\u00100\u001a\u0004\b.\u0010/R\u0015\u0010\u0010\u001a\u0004\u0018\u00010\f¢\u0006\n\n\u0002\u00100\u001a\u0004\b1\u0010/R\u0011\u0010\u0011\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\t¢\u0006\b\n\u0000\u001a\u0004\b4\u0010)R\u0011\u0010\u0013\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b5\u00106R\u001d\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00150\u0003¢\u0006\b\n\u0000\u001a\u0004\b7\u0010&R\u001d\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0003¢\u0006\b\n\u0000\u001a\u0004\b8\u0010&R\u0011\u0010\u0017\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b9\u0010:R\u0011\u0010\u0018\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b;\u00106R\u0011\u0010\u0019\u001a\u00020\u001a¢\u0006\b\n\u0000\u001a\u0004\b<\u0010=R\u0011\u0010\u001b\u001a\u00020\u001a¢\u0006\b\n\u0000\u001a\u0004\b>\u0010=R\u0011\u0010\u001c\u001a\u00020\u001a¢\u0006\b\n\u0000\u001a\u0004\b?\u0010=R\u0011\u0010\u001d\u001a\u00020\u001a¢\u0006\b\n\u0000\u001a\u0004\b@\u0010=R\u0011\u0010\u001e\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\bA\u00106R\u0011\u0010\u001f\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\bB\u0010:R\u0011\u0010 \u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\bC\u00103R\u0013\u0010!\u001a\u0004\u0018\u00010\"¢\u0006\b\n\u0000\u001a\u0004\bD\u0010E¨\u0006d"}, m444d2 = {"Lcom/example/xie/workbench/storage/WorkbenchSnapshot;", "", "drafts", "", "Lcom/example/xie/workbench/CreationMode;", "Lcom/example/xie/workbench/EditorDraft;", "pendingText", "", "tasks", "", "Lcom/example/xie/workbench/DemoTask;", "templateNames", "", "templateIds", "selectedMode", "editingTaskId", "selectedTaskId", "nextTaskId", "installedFonts", "selectedFont", "toggles", "", "values", "laserMode", "speedPreset", "baseline", "", "floating", "fontDeformation", "strokeDeformation", "characterSelection", "keepAwake", "jogDistanceMm", "characterEffects", "Lcom/example/xie/workbench/writing/WritingEffects;", "<init>", "(Ljava/util/Map;Ljava/util/Map;Ljava/util/List;Ljava/util/Map;Ljava/util/List;Lcom/example/xie/workbench/CreationMode;Ljava/lang/Integer;Ljava/lang/Integer;ILjava/util/List;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;ZLjava/lang/String;FFFFLjava/lang/String;ZILcom/example/xie/workbench/writing/WritingEffects;)V", "getDrafts", "()Ljava/util/Map;", "getPendingText", "getTasks", "()Ljava/util/List;", "getTemplateNames", "getTemplateIds", "getSelectedMode", "()Lcom/example/xie/workbench/CreationMode;", "getEditingTaskId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getSelectedTaskId", "getNextTaskId", "()I", "getInstalledFonts", "getSelectedFont", "()Ljava/lang/String;", "getToggles", "getValues", "getLaserMode", "()Z", "getSpeedPreset", "getBaseline", "()F", "getFloating", "getFontDeformation", "getStrokeDeformation", "getCharacterSelection", "getKeepAwake", "getJogDistanceMm", "getCharacterEffects", "()Lcom/example/xie/workbench/writing/WritingEffects;", "safeAfterRestart", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "copy", "(Ljava/util/Map;Ljava/util/Map;Ljava/util/List;Ljava/util/Map;Ljava/util/List;Lcom/example/xie/workbench/CreationMode;Ljava/lang/Integer;Ljava/lang/Integer;ILjava/util/List;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;ZLjava/lang/String;FFFFLjava/lang/String;ZILcom/example/xie/workbench/writing/WritingEffects;)Lcom/example/xie/workbench/storage/WorkbenchSnapshot;", "equals", "other", "hashCode", "toString", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final /* data */ class WorkbenchSnapshot {
    public static final int $stable = 8;
    private final float baseline;
    private final WritingEffects characterEffects;
    private final String characterSelection;
    private final Map<CreationMode, EditorDraft> drafts;
    private final Integer editingTaskId;
    private final float floating;
    private final float fontDeformation;
    private final List<String> installedFonts;
    private final int jogDistanceMm;
    private final boolean keepAwake;
    private final boolean laserMode;
    private final int nextTaskId;
    private final Map<CreationMode, String> pendingText;
    private final String selectedFont;
    private final CreationMode selectedMode;
    private final Integer selectedTaskId;
    private final String speedPreset;
    private final float strokeDeformation;
    private final List<DemoTask> tasks;
    private final List<Integer> templateIds;
    private final Map<Integer, String> templateNames;
    private final Map<String, Boolean> toggles;
    private final Map<String, String> values;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ WorkbenchSnapshot copy$default(WorkbenchSnapshot workbenchSnapshot, Map map, Map map2, List list, Map map3, List list2, CreationMode creationMode, Integer num, Integer num2, int i, List list3, String str, Map map4, Map map5, boolean z, String str2, float f, float f2, float f3, float f4, String str3, boolean z2, int i2, WritingEffects writingEffects, int i3, Object obj) {
        WritingEffects writingEffects2;
        int i4;
        Map map6 = (i3 & 1) != 0 ? workbenchSnapshot.drafts : map;
        Map map7 = (i3 & 2) != 0 ? workbenchSnapshot.pendingText : map2;
        List list4 = (i3 & 4) != 0 ? workbenchSnapshot.tasks : list;
        Map map8 = (i3 & 8) != 0 ? workbenchSnapshot.templateNames : map3;
        List list5 = (i3 & 16) != 0 ? workbenchSnapshot.templateIds : list2;
        CreationMode creationMode2 = (i3 & 32) != 0 ? workbenchSnapshot.selectedMode : creationMode;
        Integer num3 = (i3 & 64) != 0 ? workbenchSnapshot.editingTaskId : num;
        Integer num4 = (i3 & 128) != 0 ? workbenchSnapshot.selectedTaskId : num2;
        int i5 = (i3 & 256) != 0 ? workbenchSnapshot.nextTaskId : i;
        List list6 = (i3 & 512) != 0 ? workbenchSnapshot.installedFonts : list3;
        String str4 = (i3 & 1024) != 0 ? workbenchSnapshot.selectedFont : str;
        Map map9 = (i3 & 2048) != 0 ? workbenchSnapshot.toggles : map4;
        Map map10 = (i3 & 4096) != 0 ? workbenchSnapshot.values : map5;
        boolean z3 = (i3 & 8192) != 0 ? workbenchSnapshot.laserMode : z;
        Map map11 = map6;
        String str5 = (i3 & 16384) != 0 ? workbenchSnapshot.speedPreset : str2;
        float f5 = (i3 & 32768) != 0 ? workbenchSnapshot.baseline : f;
        float f6 = (i3 & 65536) != 0 ? workbenchSnapshot.floating : f2;
        float f7 = (i3 & 131072) != 0 ? workbenchSnapshot.fontDeformation : f3;
        float f8 = (i3 & 262144) != 0 ? workbenchSnapshot.strokeDeformation : f4;
        String str6 = (i3 & 524288) != 0 ? workbenchSnapshot.characterSelection : str3;
        boolean z4 = (i3 & 1048576) != 0 ? workbenchSnapshot.keepAwake : z2;
        int i6 = (i3 & 2097152) != 0 ? workbenchSnapshot.jogDistanceMm : i2;
        if ((i3 & 4194304) != 0) {
            i4 = i6;
            writingEffects2 = workbenchSnapshot.characterEffects;
        } else {
            writingEffects2 = writingEffects;
            i4 = i6;
        }
        return workbenchSnapshot.copy(map11, map7, list4, map8, list5, creationMode2, num3, num4, i5, list6, str4, map9, map10, z3, str5, f5, f6, f7, f8, str6, z4, i4, writingEffects2);
    }

    public final Map<CreationMode, EditorDraft> component1() {
        return this.drafts;
    }

    public final List<String> component10() {
        return this.installedFonts;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getSelectedFont() {
        return this.selectedFont;
    }

    public final Map<String, Boolean> component12() {
        return this.toggles;
    }

    public final Map<String, String> component13() {
        return this.values;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final boolean getLaserMode() {
        return this.laserMode;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getSpeedPreset() {
        return this.speedPreset;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final float getBaseline() {
        return this.baseline;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final float getFloating() {
        return this.floating;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final float getFontDeformation() {
        return this.fontDeformation;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final float getStrokeDeformation() {
        return this.strokeDeformation;
    }

    public final Map<CreationMode, String> component2() {
        return this.pendingText;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final String getCharacterSelection() {
        return this.characterSelection;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final boolean getKeepAwake() {
        return this.keepAwake;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final int getJogDistanceMm() {
        return this.jogDistanceMm;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final WritingEffects getCharacterEffects() {
        return this.characterEffects;
    }

    public final List<DemoTask> component3() {
        return this.tasks;
    }

    public final Map<Integer, String> component4() {
        return this.templateNames;
    }

    public final List<Integer> component5() {
        return this.templateIds;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final CreationMode getSelectedMode() {
        return this.selectedMode;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Integer getEditingTaskId() {
        return this.editingTaskId;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Integer getSelectedTaskId() {
        return this.selectedTaskId;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final int getNextTaskId() {
        return this.nextTaskId;
    }

    public final WorkbenchSnapshot copy(Map<CreationMode, EditorDraft> drafts, Map<CreationMode, String> pendingText, List<DemoTask> tasks, Map<Integer, String> templateNames, List<Integer> templateIds, CreationMode selectedMode, Integer editingTaskId, Integer selectedTaskId, int nextTaskId, List<String> installedFonts, String selectedFont, Map<String, Boolean> toggles, Map<String, String> values, boolean laserMode, String speedPreset, float baseline, float floating, float fontDeformation, float strokeDeformation, String characterSelection, boolean keepAwake, int jogDistanceMm, WritingEffects characterEffects) {
        Intrinsics.checkNotNullParameter(drafts, "drafts");
        Intrinsics.checkNotNullParameter(pendingText, "pendingText");
        Intrinsics.checkNotNullParameter(tasks, "tasks");
        Intrinsics.checkNotNullParameter(templateNames, "templateNames");
        Intrinsics.checkNotNullParameter(templateIds, "templateIds");
        Intrinsics.checkNotNullParameter(selectedMode, "selectedMode");
        Intrinsics.checkNotNullParameter(installedFonts, "installedFonts");
        Intrinsics.checkNotNullParameter(selectedFont, "selectedFont");
        Intrinsics.checkNotNullParameter(toggles, "toggles");
        Intrinsics.checkNotNullParameter(values, "values");
        Intrinsics.checkNotNullParameter(speedPreset, "speedPreset");
        Intrinsics.checkNotNullParameter(characterSelection, "characterSelection");
        return new WorkbenchSnapshot(drafts, pendingText, tasks, templateNames, templateIds, selectedMode, editingTaskId, selectedTaskId, nextTaskId, installedFonts, selectedFont, toggles, values, laserMode, speedPreset, baseline, floating, fontDeformation, strokeDeformation, characterSelection, keepAwake, jogDistanceMm, characterEffects);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WorkbenchSnapshot)) {
            return false;
        }
        WorkbenchSnapshot workbenchSnapshot = (WorkbenchSnapshot) other;
        return Intrinsics.areEqual(this.drafts, workbenchSnapshot.drafts) && Intrinsics.areEqual(this.pendingText, workbenchSnapshot.pendingText) && Intrinsics.areEqual(this.tasks, workbenchSnapshot.tasks) && Intrinsics.areEqual(this.templateNames, workbenchSnapshot.templateNames) && Intrinsics.areEqual(this.templateIds, workbenchSnapshot.templateIds) && this.selectedMode == workbenchSnapshot.selectedMode && Intrinsics.areEqual(this.editingTaskId, workbenchSnapshot.editingTaskId) && Intrinsics.areEqual(this.selectedTaskId, workbenchSnapshot.selectedTaskId) && this.nextTaskId == workbenchSnapshot.nextTaskId && Intrinsics.areEqual(this.installedFonts, workbenchSnapshot.installedFonts) && Intrinsics.areEqual(this.selectedFont, workbenchSnapshot.selectedFont) && Intrinsics.areEqual(this.toggles, workbenchSnapshot.toggles) && Intrinsics.areEqual(this.values, workbenchSnapshot.values) && this.laserMode == workbenchSnapshot.laserMode && Intrinsics.areEqual(this.speedPreset, workbenchSnapshot.speedPreset) && Float.compare(this.baseline, workbenchSnapshot.baseline) == 0 && Float.compare(this.floating, workbenchSnapshot.floating) == 0 && Float.compare(this.fontDeformation, workbenchSnapshot.fontDeformation) == 0 && Float.compare(this.strokeDeformation, workbenchSnapshot.strokeDeformation) == 0 && Intrinsics.areEqual(this.characterSelection, workbenchSnapshot.characterSelection) && this.keepAwake == workbenchSnapshot.keepAwake && this.jogDistanceMm == workbenchSnapshot.jogDistanceMm && Intrinsics.areEqual(this.characterEffects, workbenchSnapshot.characterEffects);
    }

    public int hashCode() {
        int iHashCode = ((((((((((this.drafts.hashCode() * 31) + this.pendingText.hashCode()) * 31) + this.tasks.hashCode()) * 31) + this.templateNames.hashCode()) * 31) + this.templateIds.hashCode()) * 31) + this.selectedMode.hashCode()) * 31;
        Integer num = this.editingTaskId;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.selectedTaskId;
        int iHashCode3 = (((((((((((((((((((((((((((((iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31) + Integer.hashCode(this.nextTaskId)) * 31) + this.installedFonts.hashCode()) * 31) + this.selectedFont.hashCode()) * 31) + this.toggles.hashCode()) * 31) + this.values.hashCode()) * 31) + Boolean.hashCode(this.laserMode)) * 31) + this.speedPreset.hashCode()) * 31) + Float.hashCode(this.baseline)) * 31) + Float.hashCode(this.floating)) * 31) + Float.hashCode(this.fontDeformation)) * 31) + Float.hashCode(this.strokeDeformation)) * 31) + this.characterSelection.hashCode()) * 31) + Boolean.hashCode(this.keepAwake)) * 31) + Integer.hashCode(this.jogDistanceMm)) * 31;
        WritingEffects writingEffects = this.characterEffects;
        return iHashCode3 + (writingEffects != null ? writingEffects.hashCode() : 0);
    }

    public String toString() {
        return "WorkbenchSnapshot(drafts=" + this.drafts + ", pendingText=" + this.pendingText + ", tasks=" + this.tasks + ", templateNames=" + this.templateNames + ", templateIds=" + this.templateIds + ", selectedMode=" + this.selectedMode + ", editingTaskId=" + this.editingTaskId + ", selectedTaskId=" + this.selectedTaskId + ", nextTaskId=" + this.nextTaskId + ", installedFonts=" + this.installedFonts + ", selectedFont=" + this.selectedFont + ", toggles=" + this.toggles + ", values=" + this.values + ", laserMode=" + this.laserMode + ", speedPreset=" + this.speedPreset + ", baseline=" + this.baseline + ", floating=" + this.floating + ", fontDeformation=" + this.fontDeformation + ", strokeDeformation=" + this.strokeDeformation + ", characterSelection=" + this.characterSelection + ", keepAwake=" + this.keepAwake + ", jogDistanceMm=" + this.jogDistanceMm + ", characterEffects=" + this.characterEffects + ")";
    }

    public WorkbenchSnapshot(Map<CreationMode, EditorDraft> drafts, Map<CreationMode, String> pendingText, List<DemoTask> tasks, Map<Integer, String> templateNames, List<Integer> templateIds, CreationMode selectedMode, Integer num, Integer num2, int i, List<String> installedFonts, String selectedFont, Map<String, Boolean> toggles, Map<String, String> values, boolean z, String speedPreset, float f, float f2, float f3, float f4, String characterSelection, boolean z2, int i2, WritingEffects writingEffects) {
        Intrinsics.checkNotNullParameter(drafts, "drafts");
        Intrinsics.checkNotNullParameter(pendingText, "pendingText");
        Intrinsics.checkNotNullParameter(tasks, "tasks");
        Intrinsics.checkNotNullParameter(templateNames, "templateNames");
        Intrinsics.checkNotNullParameter(templateIds, "templateIds");
        Intrinsics.checkNotNullParameter(selectedMode, "selectedMode");
        Intrinsics.checkNotNullParameter(installedFonts, "installedFonts");
        Intrinsics.checkNotNullParameter(selectedFont, "selectedFont");
        Intrinsics.checkNotNullParameter(toggles, "toggles");
        Intrinsics.checkNotNullParameter(values, "values");
        Intrinsics.checkNotNullParameter(speedPreset, "speedPreset");
        Intrinsics.checkNotNullParameter(characterSelection, "characterSelection");
        this.drafts = drafts;
        this.pendingText = pendingText;
        this.tasks = tasks;
        this.templateNames = templateNames;
        this.templateIds = templateIds;
        this.selectedMode = selectedMode;
        this.editingTaskId = num;
        this.selectedTaskId = num2;
        this.nextTaskId = i;
        this.installedFonts = installedFonts;
        this.selectedFont = selectedFont;
        this.toggles = toggles;
        this.values = values;
        this.laserMode = z;
        this.speedPreset = speedPreset;
        this.baseline = f;
        this.floating = f2;
        this.fontDeformation = f3;
        this.strokeDeformation = f4;
        this.characterSelection = characterSelection;
        this.keepAwake = z2;
        this.jogDistanceMm = i2;
        this.characterEffects = writingEffects;
    }

    public /* synthetic */ WorkbenchSnapshot(Map map, Map map2, List list, Map map3, List list2, CreationMode creationMode, Integer num, Integer num2, int i, List list3, String str, Map map4, Map map5, boolean z, String str2, float f, float f2, float f3, float f4, String str3, boolean z2, int i2, WritingEffects writingEffects, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(map, map2, list, map3, list2, creationMode, num, num2, i, list3, str, map4, map5, z, str2, f, f2, f3, f4, str3, z2, i2, (i3 & 4194304) != 0 ? null : writingEffects);
    }

    public final Map<CreationMode, EditorDraft> getDrafts() {
        return this.drafts;
    }

    public final Map<CreationMode, String> getPendingText() {
        return this.pendingText;
    }

    public final List<DemoTask> getTasks() {
        return this.tasks;
    }

    public final Map<Integer, String> getTemplateNames() {
        return this.templateNames;
    }

    public final List<Integer> getTemplateIds() {
        return this.templateIds;
    }

    public final CreationMode getSelectedMode() {
        return this.selectedMode;
    }

    public final Integer getEditingTaskId() {
        return this.editingTaskId;
    }

    public final Integer getSelectedTaskId() {
        return this.selectedTaskId;
    }

    public final int getNextTaskId() {
        return this.nextTaskId;
    }

    public final List<String> getInstalledFonts() {
        return this.installedFonts;
    }

    public final String getSelectedFont() {
        return this.selectedFont;
    }

    public final Map<String, Boolean> getToggles() {
        return this.toggles;
    }

    public final Map<String, String> getValues() {
        return this.values;
    }

    public final boolean getLaserMode() {
        return this.laserMode;
    }

    public final String getSpeedPreset() {
        return this.speedPreset;
    }

    public final float getBaseline() {
        return this.baseline;
    }

    public final float getFloating() {
        return this.floating;
    }

    public final float getFontDeformation() {
        return this.fontDeformation;
    }

    public final float getStrokeDeformation() {
        return this.strokeDeformation;
    }

    public final String getCharacterSelection() {
        return this.characterSelection;
    }

    public final boolean getKeepAwake() {
        return this.keepAwake;
    }

    public final int getJogDistanceMm() {
        return this.jogDistanceMm;
    }

    public final WritingEffects getCharacterEffects() {
        return this.characterEffects;
    }

    public final WorkbenchSnapshot safeAfterRestart() {
        List<DemoTask> list = this.tasks;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (DemoTask demoTaskCopy$default : list) {
            if (CollectionsKt.listOf((Object[]) new TaskStatus[]{TaskStatus.RUNNING, TaskStatus.PAUSED}).contains(demoTaskCopy$default.getStatus())) {
                demoTaskCopy$default = DemoTask.copy$default(demoTaskCopy$default, 0, null, null, TaskStatus.INTERRUPTED, 0, null, CollectionsKt.plus((Collection<? extends String>) demoTaskCopy$default.getLogs(), "应用已重新启动：原任务标记中断，保留进度，未自动恢复书写"), 0L, System.currentTimeMillis(), 183, null);
            }
            arrayList.add(demoTaskCopy$default);
        }
        return copy$default(this, null, null, arrayList, null, null, null, null, null, 0, null, null, null, null, false, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, 0, null, 8388603, null);
    }
}
