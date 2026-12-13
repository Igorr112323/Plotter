package com.example.xie.workbench;

import com.example.xie.C1825R;
import com.example.xie.workbench.lesson.LessonDocument;
import com.example.xie.workbench.lesson.LessonDocumentKt;
import com.example.xie.workbench.lesson.LessonElement;
import com.example.xie.workbench.lesson.LessonPage;
import com.example.xie.workbench.lesson.LessonTableHandleKt;
import com.example.xie.workbench.table.TableRotationKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: LessonDemoSteps.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000$\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0014\u0010\b\u001a\u00020\t*\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0003H\u0000\"\u001a\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\f"}, m444d2 = {"noteSteps", "", "", "Lcom/example/xie/workbench/NoteDemoStep;", "lessonDemoSteps", "", "getLessonDemoSteps", "()Ljava/util/List;", "prepareLessonDemo", "", "Lcom/example/xie/workbench/WorkbenchState;", "step", "app"}, m445k = 2, m446mv = {2, 2, 0}, m448xi = 48)
public final class LessonDemoStepsKt {
    private static final List<NoteDemoStep> lessonDemoSteps;
    private static final Map<String, NoteDemoStep> noteSteps;

    /* JADX WARN: Multi-variable type inference failed */
    static {
        List<NoteDemoStep> noteDemoSteps = NoteDemoStepsKt.getNoteDemoSteps();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(noteDemoSteps, 10)), 16));
        for (Object obj : noteDemoSteps) {
            linkedHashMap.put(((NoteDemoStep) obj).getId(), obj);
        }
        noteSteps = linkedHashMap;
        lessonDemoSteps = CollectionsKt.listOf((Object[]) new NoteDemoStep[]{new NoteDemoStep("教案操作演示", "", "lesson_result", NoteDemoScene.EDITOR, C1825R.raw.lesson_demo_voice_result, CollectionsKt.listOf("preview"), null, 64, null), new NoteDemoStep("打开教案", "在「创作」顶部点「教案」。", "lesson_tab", NoteDemoScene.EDITOR, C1825R.raw.lesson_demo_voice_tab, CollectionsKt.listOf((Object[]) new String[]{"教案", "创作"}), null, 64, null), new NoteDemoStep("导入书写页面", "点工具栏的「添加」。", "lesson_add", NoteDemoScene.EDITOR, C1825R.raw.lesson_demo_voice_add, CollectionsKt.listOf("添加"), null, 64, null), new NoteDemoStep("填写尺寸并选择来源", "只测量格子区域的宽和高，不含白边。\n填好尺寸后，选「选择图片 / PDF」或「拍照」。", "lesson_source", NoteDemoScene.LESSON_SHEET, C1825R.raw.lesson_demo_voice_source, CollectionsKt.listOf((Object[]) new String[]{"宽", "高", "选择图片 / PDF", "拍照"}), "lessonAdd"), new NoteDemoStep("导入方式", "「新建」会替换当前教案的全部页面。\n「追加页面」会保留原有页面，把新页面加到末尾。", "lesson_import_mode", NoteDemoScene.LESSON_SHEET, C1825R.raw.lesson_demo_voice_import_mode, CollectionsKt.listOf("导入方式"), "lessonAdd"), new NoteDemoStep("添加表格和背景", "选好来源后，点「添加表格+背景」。\n只需用原图对位时，点「仅添加背景」。", "lesson_apply_import", NoteDemoScene.LESSON_SHEET, C1825R.raw.lesson_demo_voice_apply_import, CollectionsKt.listOf((Object[]) new String[]{"添加表格+背景", "仅添加背景"}), "lessonAdd"), new NoteDemoStep("编辑格子", "单击格子可以选中。\n双击格子，打开「输入内容」。", "lesson_cell", NoteDemoScene.EDITOR, C1825R.raw.lesson_demo_voice_cell, CollectionsKt.listOf("教案选中格子"), null, 64, null), new NoteDemoStep("输入内容", "可以直接输入、粘贴，或用上方的导入按钮。\n需要限制行数时，勾选「固定行数」并填写。\n填好后点「确定」。", "lesson_input", NoteDemoScene.INPUT, C1825R.raw.lesson_demo_voice_input, CollectionsKt.listOf((Object[]) new String[]{"固定行数", "教案行数", "教案正文", "确定"}), null, 64, null), new NoteDemoStep("选择多个格子", "点预览上方的「多选」。\n选中的格子组成完整矩形后，可以合并。", "lesson_multiselect", NoteDemoScene.EDITOR, C1825R.raw.lesson_demo_voice_multiselect, CollectionsKt.listOf("多选"), null, 64, null), new NoteDemoStep("合并格子", "点选相邻、能组成完整矩形的格子。\n点「合并」。", "lesson_merge", NoteDemoScene.EDITOR, C1825R.raw.lesson_demo_voice_merge, CollectionsKt.listOf((Object[]) new String[]{"教案选中格子", "教案相邻格子", "合并格子"}), null, 64, null), new NoteDemoStep("选中整个表格", "点表格左上角的十字箭头，选中整个表格。", "lesson_whole_table", NoteDemoScene.EDITOR, C1825R.raw.lesson_demo_voice_whole_table, CollectionsKt.listOf("选中并拖动整个表格"), null, 64, null), new NoteDemoStep("打开字体", "选中格子或文字框后，点工具栏的「字体」。", "lesson_font", NoteDemoScene.EDITOR, C1825R.raw.lesson_demo_voice_font, CollectionsKt.listOf("选择字体"), null, 64, null), MapsKt.getValue(linkedHashMap, "note_font_demo"), MapsKt.getValue(linkedHashMap, "note_history"), MapsKt.getValue(linkedHashMap, "update"), MapsKt.getValue(linkedHashMap, "note_preview_0_313"), MapsKt.getValue(linkedHashMap, "connect_image_0_216"), new NoteDemoStep("对准笔尖起点", "以左上角为例，把笔尖对准表格左上角。\n机器停稳且允许手动移动时再调整。\n请勿强推。", "lesson_origin", NoteDemoScene.EDITOR, C1825R.raw.lesson_demo_voice_origin, CollectionsKt.listOf("教案笔尖起点"), null, 64, null), MapsKt.getValue(linkedHashMap, "note_open_machine"), MapsKt.getValue(linkedHashMap, "note_connect_0_157"), MapsKt.getValue(linkedHashMap, "note_connected"), new NoteDemoStep("开始书写", "跳转到创作页面后，切回「教案」。\n点「书写」。", "lesson_write", NoteDemoScene.EDITOR, C1825R.raw.lesson_demo_voice_write, CollectionsKt.listOf((Object[]) new String[]{"书写", "教案"}), null, 64, null), new NoteDemoStep("书写前检查", "核对页码、尺寸和预览。\n确认无误后，点「确认书写」。", "lesson_check", NoteDemoScene.CHECK, C1825R.raw.lesson_demo_voice_check, CollectionsKt.listOf("确认书写"), null, 64, null), MapsKt.getValue(linkedHashMap, "grid_pages"), new NoteDemoStep("页面旋转", "点预览下方的「旋转」。\n选择 0°、90° 或 180°，调整当前页的方向。\n图中是旋转 90° 后的效果。", "lesson_rotation", NoteDemoScene.EDITOR, C1825R.raw.lesson_demo_voice_rotation, CollectionsKt.listOf("旋转"), null, 64, null), new NoteDemoStep("保存模版", "点「模版」，再点「新建」。\n输入模版名称后点「确定」。", "lesson_template", NoteDemoScene.TEMPLATE, C1825R.raw.lesson_demo_voice_template, CollectionsKt.listOf((Object[]) new String[]{"模版", "新建"}), null, 64, null), new NoteDemoStep("模版使用", "选中已有模版后点「确认」。\n教案内容、背景和排版会一起恢复。", "lesson_template_use", NoteDemoScene.TEMPLATE, C1825R.raw.lesson_demo_voice_template_use, CollectionsKt.listOf((Object[]) new String[]{"已有模版", "确认"}), null, 64, null), new NoteDemoStep("添加文字框", "点工具栏的「文字框」。", "lesson_textbox", NoteDemoScene.EDITOR, C1825R.raw.lesson_demo_voice_textbox, CollectionsKt.listOf("文字框"), null, 64, null), new NoteDemoStep("移动和缩放文字框", "拖动左上角手柄移动，拖动右下角手柄缩放。\n双击文字框输入内容。", "lesson_handles", NoteDemoScene.EDITOR, C1825R.raw.lesson_demo_voice_handles, CollectionsKt.listOf((Object[]) new String[]{"拖动文字框", "调整文字框大小"}), null, 64, null), new NoteDemoStep("调整排版和缩进", "选中格子或文字框，再点「排版」。\n可以设置对齐或缩进。", "lesson_layout", NoteDemoScene.EDITOR, C1825R.raw.lesson_demo_voice_layout, CollectionsKt.listOf((Object[]) new String[]{"排版", "教案选中格子"}), null, 64, null), new NoteDemoStep("格子设置", "长按格子，或选中后点「设置」。\n可调整内容自适应、字间隔和行间隔。", "lesson_settings", NoteDemoScene.LESSON_SHEET, C1825R.raw.lesson_demo_voice_settings, CollectionsKt.listOf((Object[]) new String[]{"内容自适应", "字间隔", "行间隔", "确定"}), "lessonElement"), new NoteDemoStep("输出边框", "点页码，再点「页面参数」。\n开启「输出边框」会绘制格线，使用印好的表格时可关闭。", "lesson_border", NoteDemoScene.LESSON_SHEET, C1825R.raw.lesson_demo_voice_border, CollectionsKt.listOf((Object[]) new String[]{"输出边框", "保存"}), "parameters"), new NoteDemoStep("设置多色书写", "选中格子后点「多色」，选择颜色。\n机器停稳提示换笔后，换好笔再继续。", "lesson_color", NoteDemoScene.EDITOR, C1825R.raw.lesson_demo_voice_color, CollectionsKt.listOf((Object[]) new String[]{"多色", "教案选中格子"}), null, 64, null), MapsKt.getValue(linkedHashMap, "note_finish_0_105")});
    }

    public static final List<NoteDemoStep> getLessonDemoSteps() {
        return lessonDemoSteps;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:59:0x025a  */
    /* JADX WARN: Code duplicated, block: B:60:0x0271  */
    public static final void prepareLessonDemo(WorkbenchState workbenchState, NoteDemoStep noteDemoStep) {
        final String id;
        List listListOf;
        Intrinsics.checkNotNullParameter(workbenchState, "<this>");
        NoteDemoStep step = noteDemoStep;
        Intrinsics.checkNotNullParameter(step, "step");
        CreationMode creationMode = CreationMode.LESSON;
        workbenchState.openEditor(creationMode);
        workbenchState.setLessonCellSelection(null);
        int i = 0;
        final List listListOf2 = CollectionsKt.listOf(new FontChoice("blood8-2（blood8）", 0, 0, 6, null));
        int i2 = 2;
        ArrayList arrayList = new ArrayList(2);
        int i3 = 0;
        while (true) {
            String str = "lesson_input";
            if (i3 >= i2) {
                break;
            }
            int i4 = 1;
            if (i3 == 0) {
                String[] strArr = new String[6];
                strArr[i] = "课题";
                strArr[1] = "观察春天";
                strArr[i2] = "目标";
                strArr[3] = "记录植物变化";
                strArr[4] = "活动";
                strArr[5] = "交流观察结果";
                listListOf = CollectionsKt.listOf((Object[]) strArr);
            } else {
                String[] strArr2 = new String[6];
                strArr2[i] = "课题";
                strArr2[1] = "整理记录";
                strArr2[i2] = "目标";
                strArr2[3] = "比较不同植物";
                strArr2[4] = "活动";
                strArr2[5] = "分享学习收获";
                listListOf = CollectionsKt.listOf((Object[]) strArr2);
            }
            List list = listListOf;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            int i5 = i;
            while (it.hasNext()) {
                Object next = it.next();
                int i6 = i5 + 1;
                if (i5 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                int i7 = i5 / 2;
                int i8 = i5 % 2;
                Iterator it2 = it;
                ArrayList arrayList3 = arrayList2;
                arrayList3.add(new LessonElement("lesson-" + i3 + "-" + i5, i8 == 0 ? 10.0f : 50.0f, (i7 * 25.0f) + 12.0f, i8 == 0 ? 40.0f : 80.0f, 25.0f, i7, i8, 0, 0, (Intrinsics.areEqual(step.getId(), str) && i7 == i4 && i8 == i4) ? 2 : 0, 0.0f, false, new EditorDraft(CreationMode.NOTE, (String) next, new PageParameters(0.0f, 0.0f, 0, 0, 0, 0.0f, 0.0f, 0.0f, 0.0f, null, null, 0, 0, false, false, false, false, false, 0.0f, false, 0, 0, 4192191, null), 0, null, listListOf2, false, null, null, null, null, null, null, null, 16344, null), null, null, null, null, 0, 257408, null));
                str = str;
                i = 0;
                i3 = i3;
                arrayList2 = arrayList3;
                i5 = i6;
                it = it2;
                i4 = i4;
                creationMode = creationMode;
                step = noteDemoStep;
            }
            CreationMode creationMode2 = creationMode;
            int i9 = i;
            int i10 = i3;
            i3 = i10 + 1;
            LessonPage lessonPage = new LessonPage("lesson-page-" + i10, "第 " + i3 + " 页", 140.0f, 124.0f, null, 0.0f, arrayList2, Intrinsics.areEqual(noteDemoStep.getId(), "lesson_border"), null, 0, 816, null);
            if (Intrinsics.areEqual(noteDemoStep.getId(), "lesson_rotation") && i10 == 0) {
                lessonPage = TableRotationKt.rotatedTableTo(lessonPage, 90);
            }
            arrayList.add(lessonPage);
            step = noteDemoStep;
            i = i9;
            creationMode = creationMode2;
            i2 = 2;
        }
        final CreationMode creationMode3 = creationMode;
        int i11 = i;
        final ArrayList arrayList4 = arrayList;
        switch (noteDemoStep.getId()) {
            case "lesson_settings":
            case "lesson_layout":
            case "lesson_color":
            case "lesson_input":
            case "note_font_demo":
            case "lesson_cell":
            case "lesson_font":
                id = ((LessonPage) arrayList4.get(i11)).getElements().get(3).getId();
                break;
            default:
                id = null;
                break;
        }
        workbenchState.updateDraft(creationMode3, new Function1() { // from class: com.example.xie.workbench.LessonDemoStepsKt$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LessonDemoStepsKt.prepareLessonDemo$lambda$3(creationMode3, listListOf2, arrayList4, id, (EditorDraft) obj);
            }
        });
        if (Intrinsics.areEqual(noteDemoStep.getId(), "lesson_merge")) {
            LessonDocumentKt.startLessonCellSelection(workbenchState);
            Iterator it3 = CollectionsKt.take(((LessonPage) arrayList4.get(i11)).getElements(), 2).iterator();
            while (it3.hasNext()) {
                LessonDocumentKt.toggleLessonCellSelection(workbenchState, ((LessonElement) it3.next()).getId());
            }
        }
        if (Intrinsics.areEqual(noteDemoStep.getId(), "lesson_whole_table")) {
            LessonTableHandleKt.selectWholeLessonTable(workbenchState, creationMode3);
        }
        if (Intrinsics.areEqual(noteDemoStep.getId(), "lesson_handles")) {
            final LessonElement lessonElement = new LessonElement("lesson-sample-box", 24.0f, 94.0f, 90.0f, 22.0f, 0, 0, 0, 0, 0, 0.0f, false, new EditorDraft(CreationMode.NOTE, "课后小结", new PageParameters(0.0f, 0.0f, 0, 0, 0, 0.0f, 0.0f, 0.0f, 0.0f, null, null, 0, 0, false, false, false, false, false, 0.0f, false, 0, 0, 4192191, null), 0, null, listListOf2, false, null, null, null, null, null, null, null, 16344, null), null, null, null, null, 0, 258016, null);
            workbenchState.updateDraft(creationMode3, new Function1() { // from class: com.example.xie.workbench.LessonDemoStepsKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return LessonDemoStepsKt.prepareLessonDemo$lambda$6(lessonElement, (EditorDraft) obj);
                }
            });
        }
        if (noteDemoStep.getScene() == NoteDemoScene.TEMPLATE) {
            if (workbenchState.templateOptions(creationMode3).isEmpty()) {
                workbenchState.saveCreationTemplate(creationMode3, "观察春天");
            }
            workbenchState.openTemplateManager(creationMode3);
            return;
        }
        workbenchState.setSheet(noteDemoStep.getSheet());
    }

    static final EditorDraft prepareLessonDemo$lambda$3(CreationMode creationMode, List list, List list2, String str, EditorDraft it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return LessonDocumentKt.lessonTarget$default(new EditorDraft(creationMode, "", new PageParameters(0.0f, 0.0f, 0, 0, 0, 0.0f, 0.0f, 0.0f, 0.0f, null, null, 0, 0, false, false, false, false, false, 0.0f, false, 0, 0, 4192191, null), 0, null, list, false, null, null, null, null, null, null, null, 16344, null), new LessonDocument(list2, null, null, null, null, 30, null), 0, str, 2, null);
    }

    static final EditorDraft prepareLessonDemo$lambda$6(final LessonElement lessonElement, EditorDraft it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return LessonDocumentKt.lessonTarget$default(it, it.getLesson().replacePage(0, new Function1() { // from class: com.example.xie.workbench.LessonDemoStepsKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LessonDemoStepsKt.prepareLessonDemo$lambda$6$lambda$5(lessonElement, (LessonPage) obj);
            }
        }), 0, lessonElement.getId(), 2, null);
    }

    static final LessonPage prepareLessonDemo$lambda$6$lambda$5(LessonElement lessonElement, LessonPage page) {
        Intrinsics.checkNotNullParameter(page, "page");
        return LessonPage.copy$default(page, null, null, 0.0f, 0.0f, null, 0.0f, CollectionsKt.plus((Collection<? extends LessonElement>) page.getElements(), lessonElement), false, null, 0, 959, null);
    }
}
