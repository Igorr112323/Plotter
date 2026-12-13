package com.example.xie.workbench;

import com.example.xie.C1129R;
import com.example.xie.workbench.lesson.LessonDocument;
import com.example.xie.workbench.lesson.LessonDocumentKt;
import com.example.xie.workbench.lesson.LessonElement;
import com.example.xie.workbench.lesson.LessonPage;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* compiled from: LessonDemoSteps.kt */
@Metadata(m443d1 = {"\u0000$\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0014\u0010\b\u001a\u00020\t*\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0003H\u0000\"\u001a\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\f"}, m444d2 = {"noteSteps", "", "", "Lcom/example/xie/workbench/NoteDemoStep;", "lessonDemoSteps", "", "getLessonDemoSteps", "()Ljava/util/List;", "prepareLessonDemo", "", "Lcom/example/xie/workbench/WorkbenchState;", "step", "app"}, m445k = 2, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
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
        lessonDemoSteps = CollectionsKt.listOf((Object[]) new NoteDemoStep[]{new NoteDemoStep("教案操作演示", "", "lesson_result", NoteDemoScene.EDITOR, C1129R.raw.lesson_demo_voice_result, CollectionsKt.listOf("preview"), null, 64, null), new NoteDemoStep("打开教案", "在「创作」顶部点「教案」。", "lesson_tab", NoteDemoScene.EDITOR, C1129R.raw.lesson_demo_voice_tab, CollectionsKt.listOf((Object[]) new String[]{"教案", "创作"}), null, 64, null), new NoteDemoStep("导入书写页面", "点工具栏的「添加」。", "lesson_add", NoteDemoScene.EDITOR, C1129R.raw.lesson_demo_voice_add, CollectionsKt.listOf("添加"), null, 64, null), new NoteDemoStep("填写尺寸并选择来源", "只测量格子区域的宽和高，不含白边。\n填好尺寸后，选「选择图片 / PDF」或「拍照」。", "lesson_source", NoteDemoScene.LESSON_SHEET, C1129R.raw.lesson_demo_voice_source, CollectionsKt.listOf((Object[]) new String[]{"宽", "高", "选择图片 / PDF", "拍照"}), "lessonAdd"), new NoteDemoStep("导入方式", "「新建」会替换当前教案的全部页面。\n「追加页面」会保留原有页面，把新页面加到末尾。", "lesson_import_mode", NoteDemoScene.LESSON_SHEET, C1129R.raw.lesson_demo_voice_import_mode, CollectionsKt.listOf("导入方式"), "lessonAdd"), new NoteDemoStep("添加表格和背景", "选好来源后，点「添加表格+背景」。\n只需用原图对位时，点「仅添加背景」。", "lesson_apply_import", NoteDemoScene.LESSON_SHEET, C1129R.raw.lesson_demo_voice_apply_import, CollectionsKt.listOf((Object[]) new String[]{"添加表格+背景", "仅添加背景"}), "lessonAdd"), new NoteDemoStep("编辑格子", "单击格子可以选中。\n双击格子，打开「输入内容」。", "lesson_cell", NoteDemoScene.EDITOR, C1129R.raw.lesson_demo_voice_cell, CollectionsKt.listOf("教案选中格子"), null, 64, null), new NoteDemoStep("输入内容", "可以直接输入、粘贴，或用上方的导入按钮。\n需要限制行数时，勾选「固定行数」并填写。\n填好后点「确定」。", "lesson_input", NoteDemoScene.INPUT, C1129R.raw.lesson_demo_voice_input, CollectionsKt.listOf((Object[]) new String[]{"固定行数", "教案行数", "教案正文", "确定"}), null, 64, null), new NoteDemoStep("选择多个格子", "点预览上方的「多选」。\n选中的格子组成完整矩形后，可以合并。", "lesson_multiselect", NoteDemoScene.EDITOR, C1129R.raw.lesson_demo_voice_multiselect, CollectionsKt.listOf("多选"), null, 64, null), new NoteDemoStep("合并格子", "点选相邻、能组成完整矩形的格子。\n点「合并」。", "lesson_merge", NoteDemoScene.EDITOR, C1129R.raw.lesson_demo_voice_merge, CollectionsKt.listOf((Object[]) new String[]{"教案选中格子", "教案相邻格子", "合并格子"}), null, 64, null), new NoteDemoStep("选中整个表格", "点表格左上角的十字箭头，选中整个表格。", "lesson_whole_table", NoteDemoScene.EDITOR, C1129R.raw.lesson_demo_voice_whole_table, CollectionsKt.listOf("选中并拖动整个表格"), null, 64, null), new NoteDemoStep("打开字体", "选中格子或文字框后，点工具栏的「字体」。", "lesson_font", NoteDemoScene.EDITOR, C1129R.raw.lesson_demo_voice_font, CollectionsKt.listOf("选择字体"), null, 64, null), MapsKt.getValue(linkedHashMap, "note_font_demo"), MapsKt.getValue(linkedHashMap, "note_history"), MapsKt.getValue(linkedHashMap, "update"), MapsKt.getValue(linkedHashMap, "note_preview_0_313"), MapsKt.getValue(linkedHashMap, "connect_image_0_216"), new NoteDemoStep("对准笔尖起点", "以左上角为例，把笔尖对准表格左上角。\n机器停稳且允许手动移动时再调整。\n请勿强推。", "lesson_origin", NoteDemoScene.EDITOR, C1129R.raw.lesson_demo_voice_origin, CollectionsKt.listOf("教案笔尖起点"), null, 64, null), MapsKt.getValue(linkedHashMap, "note_open_machine"), MapsKt.getValue(linkedHashMap, "note_connect_0_157"), MapsKt.getValue(linkedHashMap, "note_connected"), new NoteDemoStep("开始书写", "跳转到创作页面后，切回「教案」。\n点「书写」。", "lesson_write", NoteDemoScene.EDITOR, C1129R.raw.lesson_demo_voice_write, CollectionsKt.listOf((Object[]) new String[]{"书写", "教案"}), null, 64, null), new NoteDemoStep("书写前检查", "核对页码、尺寸和预览。\n确认无误后，点「确认书写」。", "lesson_check", NoteDemoScene.CHECK, C1129R.raw.lesson_demo_voice_check, CollectionsKt.listOf("确认书写"), null, 64, null), MapsKt.getValue(linkedHashMap, "grid_pages"), new NoteDemoStep("页面旋转", "点预览下方的「旋转」。\n选择 0°、90° 或 180°，调整当前页的方向。\n图中是旋转 90° 后的效果。", "lesson_rotation", NoteDemoScene.EDITOR, C1129R.raw.lesson_demo_voice_rotation, CollectionsKt.listOf("旋转"), null, 64, null), new NoteDemoStep("保存模版", "点「模版」，再点「新建」。\n输入模版名称后点「确定」。", "lesson_template", NoteDemoScene.TEMPLATE, C1129R.raw.lesson_demo_voice_template, CollectionsKt.listOf((Object[]) new String[]{"模版", "新建"}), null, 64, null), new NoteDemoStep("模版使用", "选中已有模版后点「确认」。\n教案内容、背景和排版会一起恢复。", "lesson_template_use", NoteDemoScene.TEMPLATE, C1129R.raw.lesson_demo_voice_template_use, CollectionsKt.listOf((Object[]) new String[]{"已有模版", "确认"}), null, 64, null), new NoteDemoStep("添加文字框", "点工具栏的「文字框」。", "lesson_textbox", NoteDemoScene.EDITOR, C1129R.raw.lesson_demo_voice_textbox, CollectionsKt.listOf("文字框"), null, 64, null), new NoteDemoStep("移动和缩放文字框", "拖动左上角手柄移动，拖动右下角手柄缩放。\n双击文字框输入内容。", "lesson_handles", NoteDemoScene.EDITOR, C1129R.raw.lesson_demo_voice_handles, CollectionsKt.listOf((Object[]) new String[]{"拖动文字框", "调整文字框大小"}), null, 64, null), new NoteDemoStep("调整排版和缩进", "选中格子或文字框，再点「排版」。\n可以设置对齐或缩进。", "lesson_layout", NoteDemoScene.EDITOR, C1129R.raw.lesson_demo_voice_layout, CollectionsKt.listOf((Object[]) new String[]{"排版", "教案选中格子"}), null, 64, null), new NoteDemoStep("格子设置", "长按格子，或选中后点「设置」。\n可调整内容自适应、字间隔和行间隔。", "lesson_settings", NoteDemoScene.LESSON_SHEET, C1129R.raw.lesson_demo_voice_settings, CollectionsKt.listOf((Object[]) new String[]{"内容自适应", "字间隔", "行间隔", "确定"}), "lessonElement"), new NoteDemoStep("输出边框", "点页码，再点「页面参数」。\n开启「输出边框」会绘制格线，使用印好的表格时可关闭。", "lesson_border", NoteDemoScene.LESSON_SHEET, C1129R.raw.lesson_demo_voice_border, CollectionsKt.listOf((Object[]) new String[]{"输出边框", "保存"}), "parameters"), new NoteDemoStep("设置多色书写", "选中格子后点「多色」，选择颜色。\n机器停稳提示换笔后，换好笔再继续。", "lesson_color", NoteDemoScene.EDITOR, C1129R.raw.lesson_demo_voice_color, CollectionsKt.listOf((Object[]) new String[]{"多色", "教案选中格子"}), null, 64, null), MapsKt.getValue(linkedHashMap, "note_finish_0_105")});
    }

    public static final List<NoteDemoStep> getLessonDemoSteps() {
        return lessonDemoSteps;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0223, code lost:
    
        if (r2.equals("lesson_font") == false) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x025a, code lost:
    
        r3 = ((com.example.xie.workbench.lesson.LessonPage) r4.get(r1)).getElements().get(3).getId();
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x022c, code lost:
    
        if (r2.equals("lesson_cell") == false) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0235, code lost:
    
        if (r2.equals("note_font_demo") == false) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x023c, code lost:
    
        if (r2.equals("lesson_input") == false) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0245, code lost:
    
        if (r2.equals("lesson_color") == false) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x024e, code lost:
    
        if (r2.equals("lesson_layout") != false) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0257, code lost:
    
        if (r2.equals("lesson_settings") == false) goto L60;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void prepareLessonDemo(com.example.xie.workbench.WorkbenchState r60, com.example.xie.workbench.NoteDemoStep r61) {
        /*
            Method dump skipped, instructions count: 920
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.LessonDemoStepsKt.prepareLessonDemo(com.example.xie.workbench.WorkbenchState, com.example.xie.workbench.NoteDemoStep):void");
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
                return LessonDemoStepsKt.prepareLessonDemo$lambda$6$lambda$5(LessonElement.this, (LessonPage) obj);
            }
        }), 0, lessonElement.getId(), 2, null);
    }

    static final LessonPage prepareLessonDemo$lambda$6$lambda$5(LessonElement lessonElement, LessonPage page) {
        Intrinsics.checkNotNullParameter(page, "page");
        return LessonPage.copy$default(page, null, null, 0.0f, 0.0f, null, 0.0f, CollectionsKt.plus((Collection<? extends LessonElement>) page.getElements(), lessonElement), false, null, 0, 959, null);
    }
}
