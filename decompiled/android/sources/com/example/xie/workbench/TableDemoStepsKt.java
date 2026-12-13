package com.example.xie.workbench;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import androidx.core.content.res.ResourcesCompat;
import androidx.exifinterface.media.ExifInterface;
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
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: TableDemoSteps.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000>\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0002\u001a\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0000\u001a\u0014\u0010\u0011\u001a\u00020\u0012*\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0002H\u0000\"\u001a\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004\"\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, m444d2 = {"tableDemoSteps", "", "Lcom/example/xie/workbench/NoteDemoStep;", "getTableDemoSteps", "()Ljava/util/List;", "tableDemoFonts", "Lcom/example/xie/workbench/FontChoice;", "tableDemoParameters", "Lcom/example/xie/workbench/PageParameters;", "tableDemoPage", "Lcom/example/xie/workbench/lesson/LessonPage;", "index", "", "tableDemoPdfPreview", "Landroid/graphics/Bitmap;", "context", "Landroid/content/Context;", "prepareTableDemo", "", "Lcom/example/xie/workbench/WorkbenchState;", "step", "app"}, m445k = 2, m446mv = {2, 2, 0}, m448xi = 48)
public final class TableDemoStepsKt {
    private static final List<FontChoice> tableDemoFonts;
    private static final PageParameters tableDemoParameters;
    private static final List<NoteDemoStep> tableDemoSteps;

    static {
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        List<NoteDemoStep> noteDemoSteps = NoteDemoStepsKt.getNoteDemoSteps();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(noteDemoSteps, 10)), 16));
        for (Object obj : noteDemoSteps) {
            linkedHashMap.put(((NoteDemoStep) obj).getId(), obj);
        }
        List<NoteDemoStep> lessonDemoSteps = LessonDemoStepsKt.getLessonDemoSteps();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(lessonDemoSteps, 10)), 16));
        for (Object obj2 : lessonDemoSteps) {
            linkedHashMap2.put(((NoteDemoStep) obj2).getId(), obj2);
        }
        listCreateListBuilder.add(new NoteDemoStep("表格操作演示", "", "table_result", NoteDemoScene.EDITOR, C1825R.raw.table_demo_voice_result, CollectionsKt.listOf("preview"), null, 64, null));
        listCreateListBuilder.add(new NoteDemoStep("打开表格", "在「创作」顶部点「表格」。", "table_tab", NoteDemoScene.EDITOR, C1825R.raw.table_demo_voice_tab, CollectionsKt.listOf((Object[]) new String[]{"表格", "创作"}), null, 64, null));
        listCreateListBuilder.add(new NoteDemoStep("打开 PDF 导入", "点表格工具栏的「打开」。", "table_open", NoteDemoScene.EDITOR, C1825R.raw.table_demo_voice_open, CollectionsKt.listOf("打开"), null, 64, null));
        listCreateListBuilder.add(new NoteDemoStep("选择 PDF", "点「选择PDF」，选取要导入的表格文件。", "table_pdf_pick", NoteDemoScene.LESSON_SHEET, C1825R.raw.table_demo_voice_pick, CollectionsKt.listOf("选择PDF"), "tableOpen"));
        listCreateListBuilder.add(new NoteDemoStep("预览 PDF 页", "点「上一页」或「下一页」，核对要导入的页面。", "table_pdf_preview", NoteDemoScene.LESSON_SHEET, C1825R.raw.table_demo_voice_preview, CollectionsKt.listOf((Object[]) new String[]{"PDF预览", "PDF翻页"}), "tableOpen"));
        listCreateListBuilder.add(new NoteDemoStep("填写页码范围", "只导入第 2 页就填 2。\n导入第 2 到 3 页就填 2-3。\n留空导入全部页，每次最多 50 页。", "table_pdf_range", NoteDemoScene.LESSON_SHEET, C1825R.raw.table_demo_voice_range, CollectionsKt.listOf("页码范围"), "tableOpen"));
        listCreateListBuilder.add(new NoteDemoStep("保留格线和结构", "开启「表格」，保留格线和格子。", "table_pdf_structure", NoteDemoScene.LESSON_SHEET, C1825R.raw.table_demo_voice_structure, CollectionsKt.listOf("表格"), "tableOpen"));
        listCreateListBuilder.add(new NoteDemoStep("选择要提取的文字", "按需选择「提取红色文字」或「提取全部文字」。\n这两项只能选一项。", "table_pdf_text", NoteDemoScene.LESSON_SHEET, C1825R.raw.table_demo_voice_text, CollectionsKt.listOf((Object[]) new String[]{"提取全部文字", "提取红色文字"}), "tableOpen"));
        listCreateListBuilder.add(new NoteDemoStep("框选文字范围", "在预览上拖出选框，只提取框内的文字。\n点「取消框选」可恢复整页取字。", "table_pdf_selection", NoteDemoScene.LESSON_SHEET, C1825R.raw.table_demo_voice_selection, CollectionsKt.listOf((Object[]) new String[]{"取消框选", "PDF预览"}), "tableOpen"));
        listCreateListBuilder.add(new NoteDemoStep("调整换行与自适应", "开启「保留原换行」，沿用 PDF 中的换行。\n「内容自适应」让文字适合格子大小。", "table_pdf_wrap", NoteDemoScene.LESSON_SHEET, C1825R.raw.table_demo_voice_wrap, CollectionsKt.listOf((Object[]) new String[]{"内容自适应", "保留原换行"}), "tableOpen"));
        listCreateListBuilder.add(new NoteDemoStep("新建或追加页面", "「新建」替换当前表格的全部页面。\n「追加页面」把新页加到末尾。", "table_pdf_mode", NoteDemoScene.LESSON_SHEET, C1825R.raw.table_demo_voice_mode, CollectionsKt.listOf((Object[]) new String[]{"追加页面", "新建"}), "tableOpen"));
        listCreateListBuilder.add(new NoteDemoStep("只填入文字", "已有表格时，可选「只导入全部内容」或「只导入红色内容」。\n文字填入现有格子，保留原来的排版。", "table_pdf_content", NoteDemoScene.LESSON_SHEET, C1825R.raw.table_demo_voice_content, CollectionsKt.listOf((Object[]) new String[]{"只导入红色内容", "只导入全部内容"}), "tableOpen"));
        listCreateListBuilder.add(new NoteDemoStep("确认导入", "核对页码和选项后，点「导入」。", "table_pdf_import", NoteDemoScene.LESSON_SHEET, C1825R.raw.table_demo_voice_import, CollectionsKt.listOf("导入"), "tableOpen"));
        listCreateListBuilder.add(new NoteDemoStep("查看导入进度", "进度条显示正在处理。\n需要中止时，点左上角关闭。", "table_pdf_progress", NoteDemoScene.LESSON_SHEET, C1825R.raw.table_demo_voice_progress, CollectionsKt.listOf((Object[]) new String[]{"PDF导入进度", "关闭打开PDF"}), "tableOpen"));
        listCreateListBuilder.add(new NoteDemoStep("打开页面参数", "点预览下方的页码，再点「页面参数」。", "table_page_menu", NoteDemoScene.LESSON_SHEET, C1825R.raw.table_demo_voice_page_menu, CollectionsKt.listOf("页面参数"), "lessonPages"));
        listCreateListBuilder.add(new NoteDemoStep("核对纸张尺寸", "导入后沿用 PDF 的页面尺寸。\n按实际用纸核对宽和高，修改后点「保存」。", "table_size", NoteDemoScene.LESSON_SHEET, C1825R.raw.table_demo_voice_size, CollectionsKt.listOf((Object[]) new String[]{"宽", "高", "保存"}), "parameters"));
        listCreateListBuilder.add(MapsKt.getValue(linkedHashMap2, "lesson_cell"));
        listCreateListBuilder.add(MapsKt.getValue(linkedHashMap2, "lesson_input"));
        listCreateListBuilder.add(MapsKt.getValue(linkedHashMap2, "lesson_font"));
        listCreateListBuilder.add(MapsKt.getValue(linkedHashMap, "note_font_demo"));
        listCreateListBuilder.add(MapsKt.getValue(linkedHashMap, "note_history"));
        listCreateListBuilder.add(MapsKt.getValue(linkedHashMap, "update"));
        listCreateListBuilder.add(MapsKt.getValue(linkedHashMap, "note_preview_0_313"));
        listCreateListBuilder.add(MapsKt.getValue(linkedHashMap, "connect_image_0_216"));
        listCreateListBuilder.add(new NoteDemoStep("对准表格笔尖起点", "起点默认跟随坐标系指定的表格角。\n需要微调时，拖动预览里的笔尖。\n机器停稳且允许手动移动时，再对准同一位置。", "table_origin", NoteDemoScene.EDITOR, C1825R.raw.table_demo_voice_origin, CollectionsKt.listOf("教案笔尖起点"), null, 64, null));
        listCreateListBuilder.add(MapsKt.getValue(linkedHashMap, "note_open_machine"));
        listCreateListBuilder.add(MapsKt.getValue(linkedHashMap, "note_connect_0_157"));
        listCreateListBuilder.add(MapsKt.getValue(linkedHashMap, "note_connected"));
        listCreateListBuilder.add(new NoteDemoStep("开始书写", "回到「创作」，切到「表格」，再点「书写」。", "table_write", NoteDemoScene.EDITOR, C1825R.raw.table_demo_voice_write, CollectionsKt.listOf((Object[]) new String[]{"书写", "表格"}), null, 64, null));
        listCreateListBuilder.add(MapsKt.getValue(linkedHashMap2, "lesson_check"));
        listCreateListBuilder.add(MapsKt.getValue(linkedHashMap, "grid_pages"));
        listCreateListBuilder.add(MapsKt.getValue(linkedHashMap2, "lesson_template"));
        listCreateListBuilder.add(new NoteDemoStep("模版使用", "选中已有模版，点「确认」。\n表格内容和排版会一起恢复。", "table_template_use", NoteDemoScene.TEMPLATE, C1825R.raw.table_demo_voice_template_use, CollectionsKt.listOf((Object[]) new String[]{"已有模版", "确认"}), null, 64, null));
        listCreateListBuilder.add(MapsKt.getValue(linkedHashMap2, "lesson_textbox"));
        listCreateListBuilder.add(MapsKt.getValue(linkedHashMap2, "lesson_handles"));
        listCreateListBuilder.add(MapsKt.getValue(linkedHashMap2, "lesson_multiselect"));
        listCreateListBuilder.add(MapsKt.getValue(linkedHashMap2, "lesson_merge"));
        listCreateListBuilder.add(new NoteDemoStep("选中和移动整表", "点表格左上方的十字箭头，选中整表。\n按住箭头拖动，可移动整张表格。", "table_whole", NoteDemoScene.EDITOR, C1825R.raw.table_demo_voice_whole, CollectionsKt.listOf("选中并拖动整个表格"), null, 64, null));
        listCreateListBuilder.add(MapsKt.getValue(linkedHashMap2, "lesson_layout"));
        listCreateListBuilder.add(MapsKt.getValue(linkedHashMap2, "lesson_settings"));
        listCreateListBuilder.add(MapsKt.getValue(linkedHashMap2, "lesson_rotation"));
        listCreateListBuilder.add(MapsKt.getValue(linkedHashMap2, "lesson_border"));
        listCreateListBuilder.add(MapsKt.getValue(linkedHashMap2, "lesson_color"));
        listCreateListBuilder.add(new NoteDemoStep("清除当前页", "点「清除」，清空当前页内容。\n误清除时可以撤销。", "table_clear", NoteDemoScene.EDITOR, C1825R.raw.table_demo_voice_clear, CollectionsKt.listOf("清除"), null, 64, null));
        listCreateListBuilder.add(MapsKt.getValue(linkedHashMap, "note_finish_0_105"));
        tableDemoSteps = CollectionsKt.build(listCreateListBuilder);
        tableDemoFonts = CollectionsKt.listOf(new FontChoice("blood8-2（blood8）", 0, 0, 6, null));
        tableDemoParameters = new PageParameters(0.0f, 0.0f, 0, 0, 0, 0.0f, 0.0f, 0.0f, 0.0f, null, null, 0, 0, false, false, false, false, false, 0.0f, false, 0, 0, 4192191, null);
    }

    public static final List<NoteDemoStep> getTableDemoSteps() {
        return tableDemoSteps;
    }

    private static final LessonPage tableDemoPage(int i) {
        int i2 = 0;
        String str = "table-page-" + i;
        String str2 = "第 " + (i + 2) + " 页";
        List listListOf = i == 0 ? CollectionsKt.listOf((Object[]) new String[]{"项目", "内容", "姓名", "张小明", "备注", "已核对"}) : CollectionsKt.listOf((Object[]) new String[]{"项目", "内容", "姓名", "李小雨", "备注", "待核对"});
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listListOf, 10));
        for (Object obj : listListOf) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            String str3 = (String) obj;
            int i4 = i2 / 2;
            int i5 = i2 % 2;
            arrayList.add(new LessonElement("table-" + i + "-" + i2, i5 == 0 ? 28.0f : 80.0f, (i4 * 36.0f) + 45.0f, i5 == 0 ? 52.0f : 102.0f, 36.0f, i4, i5, 0, 0, 0, 0.0f, true, new EditorDraft(CreationMode.NOTE, str3, tableDemoParameters, 0, null, tableDemoFonts, false, null, null, null, null, null, null, null, 16344, null), null, null, null, null, 0, 255872, null));
            i2 = i3;
        }
        return new LessonPage(str, str2, 210.0f, 297.0f, null, 0.0f, arrayList, false, null, 0, 944, null);
    }

    public static final Bitmap tableDemoPdfPreview(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        LessonPage lessonPageTableDemoPage = tableDemoPage(0);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap((int) (lessonPageTableDemoPage.getWidth() * 2.0f), (int) (lessonPageTableDemoPage.getHeight() * 2.0f), Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint(1);
        paint.setTypeface(ResourcesCompat.getFont(context, C1825R.font.noto_sans_sc_regular));
        paint.setTextSize(13.0f);
        paint.setStrokeWidth(0.8f);
        canvas.drawColor(-1);
        canvas.scale(2.0f, 2.0f);
        for (LessonElement lessonElement : lessonPageTableDemoPage.getElements()) {
            paint.setColor(-12303292);
            paint.setStyle(Paint.Style.STROKE);
            canvas.drawRect(lessonElement.getX(), lessonElement.getY(), lessonElement.getX() + lessonElement.getWidth(), lessonElement.getY() + lessonElement.getHeight(), paint);
            paint.setStyle(Paint.Style.FILL);
            if (lessonElement.getRow() > 0 && lessonElement.getColumn() == 1) {
                paint.setColor(-5299164);
            }
            canvas.drawText(lessonElement.getDraft().getText(), lessonElement.getX() + 6.0f, lessonElement.getY() + 21.0f, paint);
        }
        paint.setColor(-12303292);
        paint.setTextAlign(Paint.Align.CENTER);
        canvas.drawText(ExifInterface.GPS_MEASUREMENT_2D, lessonPageTableDemoPage.getWidth() / 2.0f, lessonPageTableDemoPage.getHeight() - 12.0f, paint);
        return bitmapCreateBitmap;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0074  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final void prepareTableDemo(WorkbenchState workbenchState, NoteDemoStep step) {
        LessonPage lessonPage;
        LessonPage lessonPageCopy$default;
        Intrinsics.checkNotNullParameter(workbenchState, "<this>");
        Intrinsics.checkNotNullParameter(step, "step");
        final CreationMode creationMode = CreationMode.TABLE;
        workbenchState.openEditor(creationMode);
        final String id = null;
        workbenchState.setLessonCellSelection(null);
        LessonPage lessonPageTableDemoPage = tableDemoPage(0);
        String id2 = step.getId();
        switch (id2.hashCode()) {
            case -2141544630:
                if (id2.equals("lesson_settings")) {
                    id = lessonPageTableDemoPage.getElements().get(3).getId();
                }
                break;
            case -1815118831:
                if (id2.equals("lesson_layout")) {
                    id = lessonPageTableDemoPage.getElements().get(3).getId();
                }
                break;
            case -1036290660:
                if (id2.equals("lesson_color")) {
                    id = lessonPageTableDemoPage.getElements().get(3).getId();
                }
                break;
            case -1030775293:
                if (id2.equals("lesson_input")) {
                    id = lessonPageTableDemoPage.getElements().get(3).getId();
                }
                break;
            case -28907578:
                if (id2.equals("note_font_demo")) {
                    id = lessonPageTableDemoPage.getElements().get(3).getId();
                }
                break;
            case 300348228:
                if (id2.equals("lesson_handles")) {
                    id = "table-sample-box";
                }
                break;
            case 659298313:
                if (id2.equals("lesson_cell")) {
                    id = lessonPageTableDemoPage.getElements().get(3).getId();
                }
                break;
            case 659397366:
                if (id2.equals("lesson_font")) {
                    id = lessonPageTableDemoPage.getElements().get(3).getId();
                }
                break;
        }
        switch (step.getId()) {
            case "lesson_border":
                lessonPageCopy$default = LessonPage.copy$default(lessonPageTableDemoPage, null, null, 0.0f, 0.0f, null, 0.0f, null, true, null, 0, 895, null);
                lessonPage = lessonPageCopy$default;
                break;
            case "lesson_input":
                List<LessonElement> elements = lessonPageTableDemoPage.getElements();
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(elements, 10));
                for (LessonElement lessonElementCopy$default : elements) {
                    if (Intrinsics.areEqual(lessonElementCopy$default.getId(), id)) {
                        lessonElementCopy$default = LessonElement.copy$default(lessonElementCopy$default, null, 0.0f, 0.0f, 0.0f, 0.0f, 0, 0, 0, 0, 2, 0.0f, false, null, null, null, null, null, 0, 261631, null);
                    }
                    arrayList.add(lessonElementCopy$default);
                }
                lessonPageCopy$default = LessonPage.copy$default(lessonPageTableDemoPage, null, null, 0.0f, 0.0f, null, 0.0f, arrayList, false, null, 0, 959, null);
                lessonPage = lessonPageCopy$default;
                break;
            case "lesson_handles":
                lessonPageCopy$default = LessonPage.copy$default(lessonPageTableDemoPage, null, null, 0.0f, 0.0f, null, 0.0f, CollectionsKt.plus((Collection<? extends LessonElement>) lessonPageTableDemoPage.getElements(), new LessonElement("table-sample-box", 40.0f, 182.0f, 104.0f, 28.0f, 0, 0, 0, 0, 0, 0.0f, false, new EditorDraft(CreationMode.NOTE, "补充说明", tableDemoParameters, 0, null, tableDemoFonts, false, null, null, null, null, null, null, null, 16344, null), null, null, null, null, 0, 258016, null)), false, null, 0, 959, null);
                lessonPage = lessonPageCopy$default;
                break;
            case "lesson_rotation":
                lessonPageCopy$default = TableRotationKt.rotatedTableTo(lessonPageTableDemoPage, 90);
                lessonPage = lessonPageCopy$default;
                break;
            default:
                lessonPage = lessonPageTableDemoPage;
                break;
        }
        String id3 = step.getId();
        int iHashCode = id3.hashCode();
        final List listListOf = (iHashCode == -1988193372 ? id3.equals("table_tab") : iHashCode == -1504586725 ? id3.equals("table_open") : iHashCode == -1326404449 && id3.equals("table_pdf_pick")) ? CollectionsKt.listOf(LessonPage.copy$default(lessonPageTableDemoPage, null, null, 0.0f, 0.0f, null, 0.0f, CollectionsKt.emptyList(), false, null, 0, 959, null)) : CollectionsKt.listOf((Object[]) new LessonPage[]{lessonPage, tableDemoPage(1)});
        workbenchState.updateDraft(creationMode, new Function1() { // from class: com.example.xie.workbench.TableDemoStepsKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TableDemoStepsKt.prepareTableDemo$lambda$7(creationMode, listListOf, id, (EditorDraft) obj);
            }
        });
        String id4 = step.getId();
        if (Intrinsics.areEqual(id4, "lesson_merge")) {
            LessonDocumentKt.startLessonCellSelection(workbenchState);
            Iterator it = CollectionsKt.take(lessonPage.getElements(), 2).iterator();
            while (it.hasNext()) {
                LessonDocumentKt.toggleLessonCellSelection(workbenchState, ((LessonElement) it.next()).getId());
            }
        } else if (Intrinsics.areEqual(id4, "table_whole")) {
            LessonTableHandleKt.selectWholeLessonTable(workbenchState, creationMode);
        }
        if (step.getScene() != NoteDemoScene.TEMPLATE) {
            workbenchState.setSheet(step.getSheet());
            return;
        }
        if (workbenchState.templateOptions(creationMode).isEmpty()) {
            workbenchState.saveCreationTemplate(creationMode, "登记表");
        }
        workbenchState.openTemplateManager(creationMode);
    }

    static final EditorDraft prepareTableDemo$lambda$7(CreationMode creationMode, List list, String str, EditorDraft it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return LessonDocumentKt.lessonTarget(new EditorDraft(creationMode, "", tableDemoParameters, 0, null, tableDemoFonts, false, null, null, null, null, null, null, null, 16344, null), new LessonDocument(list, null, null, null, null, 30, null), 0, str);
    }
}
