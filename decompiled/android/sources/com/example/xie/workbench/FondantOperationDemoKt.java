package com.example.xie.workbench;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.p000ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.example.xie.C1825R;
import com.example.xie.workbench.fondant.FondantGeometry;
import com.example.xie.workbench.fondant.FondantRecognition;
import com.example.xie.workbench.fondant.FondantWorkspace;
import com.example.xie.workbench.localization.LocalizedUiKt;
import com.example.xie.workbench.machine.MotionUiKt;
import com.example.xie.workbench.writing.PenPoint;
import com.example.xie.workbench.writing.PenStroke;
import com.tom_roush.pdfbox.pdmodel.interactive.action.PDWindowsLaunchParams;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import org.bouncycastle.i18n.MessageBundle;
import org.bouncycastle.i18n.TextBundle;

/* JADX INFO: compiled from: FondantOperationDemo.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000Z\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001aY\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\b\b\u0001\u0010\u0006\u001a\u00020\u00072\u0012\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\t\"\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003H\u0002¢\u0006\u0002\u0010\r\u001a\u001b\u0010\u0014\u001a\u00020\u00152\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0017H\u0001¢\u0006\u0002\u0010\u0018\u001a\u001d\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0001¢\u0006\u0002\u0010\u001e\u001a\u0014\u0010\u001f\u001a\u00020\u0015*\u00020\u001b2\u0006\u0010 \u001a\u00020\u0001H\u0002\u001a\u0014\u0010!\u001a\u00020\"*\u00020\u001b2\u0006\u0010#\u001a\u00020$H\u0002\"\u001a\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u000fX\u0082\u0004¢\u0006\u0002\n\u0000\"\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00010\u0011X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006%"}, m444d2 = {"fondantStep", "Lcom/example/xie/workbench/NoteDemoStep;", "id", "", MessageBundle.TITLE_ENTRY, "caption", "voice", "", "targets", "", "scene", "Lcom/example/xie/workbench/NoteDemoScene;", "sheet", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I[Ljava/lang/String;Lcom/example/xie/workbench/NoteDemoScene;Ljava/lang/String;)Lcom/example/xie/workbench/NoteDemoStep;", "sharedNoteSteps", "", "fondantDemoSteps", "", "getFondantDemoSteps", "()Ljava/util/List;", "FondantOperationDemo", "", "onFinish", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "FondantDemoMotionCheck", "state", "Lcom/example/xie/workbench/WorkbenchState;", "boundary", "", "(Lcom/example/xie/workbench/WorkbenchState;ZLandroidx/compose/runtime/Composer;I)V", "prepareFondantDemo", "step", "fondantExampleOutlines", "Lcom/example/xie/workbench/fondant/FondantRecognition;", "draft", "Lcom/example/xie/workbench/EditorDraft;", "app"}, m445k = 2, m446mv = {2, 2, 0}, m448xi = 48)
public final class FondantOperationDemoKt {
    private static final List<NoteDemoStep> fondantDemoSteps;
    private static final Map<String, NoteDemoStep> sharedNoteSteps;

    static final Unit FondantDemoMotionCheck$lambda$13(WorkbenchState workbenchState, boolean z, int i, Composer composer, int i2) {
        FondantDemoMotionCheck(workbenchState, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit FondantOperationDemo$lambda$7(Function0 function0, int i, Composer composer, int i2) {
        FondantOperationDemo(function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static /* synthetic */ NoteDemoStep fondantStep$default(String str, String str2, String str3, int i, String[] strArr, NoteDemoScene noteDemoScene, String str4, int i2, Object obj) {
        if ((i2 & 32) != 0) {
            noteDemoScene = NoteDemoScene.EDITOR;
        }
        NoteDemoScene noteDemoScene2 = noteDemoScene;
        if ((i2 & 64) != 0) {
            str4 = null;
        }
        return fondantStep(str, str2, str3, i, strArr, noteDemoScene2, str4);
    }

    private static final NoteDemoStep fondantStep(String str, String str2, String str3, int i, String[] strArr, NoteDemoScene noteDemoScene, String str4) {
        return new NoteDemoStep(str2, str3, "fondant_" + str, noteDemoScene, i, ArraysKt.toList(strArr), str4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        List<NoteDemoStep> noteDemoSteps = NoteDemoStepsKt.getNoteDemoSteps();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(noteDemoSteps, 10)), 16));
        for (Object obj : noteDemoSteps) {
            linkedHashMap.put(((NoteDemoStep) obj).getId(), obj);
        }
        sharedNoteSteps = linkedHashMap;
        fondantDemoSteps = CollectionsKt.listOf((Object[]) new NoteDemoStep[]{fondantStep$default("overview", "翻糖操作演示", "", C1825R.raw.fondant_demo_voice_overview, new String[]{"preview"}, null, null, 96, null), fondantStep$default("tab", "打开翻糖", "在「创作」顶部点「翻糖」。", C1825R.raw.fondant_demo_voice_tab, new String[]{"翻糖", "创作"}, null, null, 96, null), fondantStep$default(PDWindowsLaunchParams.OPERATION_OPEN, "打开素材", "点工具栏的「打开」。", C1825R.raw.fondant_demo_voice_open, new String[]{"打开"}, null, null, 96, null), fondantStep("source", "选择雕刻素材", "点「导入图片 / PDF」选择文件。\n要雕刻文字时，点「创建文字」。", C1825R.raw.fondant_demo_voice_source, new String[]{"导入图片 / PDF", "创建文字"}, NoteDemoScene.FONDANT_SHEET, "asset"), fondantStep(TextBundle.TEXT_ENTRY, "输入示例文字", "在「文字」框输入内容，例如 123。", C1825R.raw.fondant_demo_voice_text, new String[]{"文字"}, NoteDemoScene.FONDANT_SHEET, "fondantText"), fondantStep("font", "选择轮廓字体", "点「选择字体」下方的按钮更换字体。\n也可以在字号一行左右滑动，找到「导入 TTF」。", C1825R.raw.fondant_demo_voice_font, new String[]{"翻糖字体按钮"}, NoteDemoScene.FONDANT_SHEET, "fondantText"), fondantStep("style", "调整文字大小与间距", "用「字号」调整文字大小。\n有多行文字时，可以调整「行间隔」。", C1825R.raw.fondant_demo_voice_style, new String[]{"字号", "行间隔"}, NoteDemoScene.FONDANT_SHEET, "fondantText"), fondantStep("generate", "生成文字轮廓", "检查「预览框」里的文字效果。\n确认后点「生成轮廓」。", C1825R.raw.fondant_demo_voice_generate, new String[]{"翻糖文字预览", "生成轮廓"}, NoteDemoScene.FONDANT_SHEET, "fondantText"), fondantStep$default("parameters", "打开页面参数", "点工具栏的「参数」。", C1825R.raw.fondant_demo_voice_parameters, new String[]{"参数"}, null, null, 96, null), fondantStep$default("size", "设置输出尺寸", "按实际加工区域填写宽和高，单位是毫米。\n开启「锁定比例」可联动宽高。\n填好后点「保存」。", C1825R.raw.fondant_demo_voice_size, new String[]{"宽", "高", "锁定比例", "保存"}, NoteDemoScene.PARAMETERS, null, 64, null), fondantStep$default("recognition", "打开翻糖识别", "导入图片后，点「识别」调整轮廓。", C1825R.raw.fondant_demo_voice_recognition, new String[]{"识别"}, null, null, 96, null), fondantStep("threshold", "调整识别阈值", "拖动「阈值」滑块可手动调整识别。\n图案是浅色、背景是深色时，可以试试「反色」。", C1825R.raw.fondant_demo_voice_threshold, new String[]{"翻糖阈值", "反色"}, NoteDemoScene.FONDANT_SHEET, "fondantRecognition"), fondantStep("recognition_modes", "选择识别模式", "一般选「标准」。\n细线小字试试「保留细节」，杂点多可选「平滑去噪」。\n选好后点「保存并更新」。", C1825R.raw.fondant_demo_voice_recognition_modes, new String[]{"识别模式", "保存并更新"}, NoteDemoScene.FONDANT_SHEET, "fondantRecognition"), MapsKt.getValue(linkedHashMap, "note_history"), fondantStep$default("update", "更新雕刻预览", "改好素材或参数后，点「更新」。", C1825R.raw.fondant_demo_voice_update, new String[]{"更新"}, null, null, 96, null), fondantStep$default("preview", "检查雕刻预览", "核对预览里的轮廓、位置和尺寸。", C1825R.raw.fondant_demo_voice_preview, new String[]{"preview"}, null, null, 96, null), fondantStep$default("select", "打开框选", "只雕刻一部分时，点预览下方的「框选」。", C1825R.raw.fondant_demo_voice_select, new String[]{"框选"}, null, null, 96, null), fondantStep$default("selection", "选中雕刻范围", "在预览里拖出选框，例如圈住数字 1。\n雕刻时只处理选中的轮廓。\n点「取消框选」可恢复整页。", C1825R.raw.fondant_demo_voice_selection, new String[]{"preview", "框选"}, null, null, 96, null), MapsKt.getValue(linkedHashMap, "connect_image_0_216"), fondantStep$default("origin", "对准笔尖起点", "把笔尖对准预览中笔尖标记对应的位置。\n机器停稳且允许手动移动时再调整。\n请勿强推。", C1825R.raw.fondant_demo_voice_origin, new String[]{"翻糖笔尖起点"}, null, null, 96, null), MapsKt.getValue(linkedHashMap, "note_open_machine"), MapsKt.getValue(linkedHashMap, "note_connect_0_157"), MapsKt.getValue(linkedHashMap, "note_connected"), fondantStep$default("boundary", "打开边界预览", "连接后回到「翻糖」，点「边界预览」。", C1825R.raw.fondant_demo_voice_boundary, new String[]{"边界预览"}, null, null, 96, null), fondantStep$default("boundary_check", "检查加工范围", "核对笔位、材料和周围空间。\n勾选确认后点「开始」，机器会沿加工范围走一圈。", C1825R.raw.fondant_demo_voice_boundary_check, new String[]{"笔位、纸张、周围空间和急停已确认", "开始"}, NoteDemoScene.CHECK, null, 64, null), fondantStep$default("carve", "开始雕刻", "边界合适后，点「雕刻」。", C1825R.raw.fondant_demo_voice_carve, new String[]{"雕刻"}, null, null, 96, null), fondantStep$default("carve_check", "雕刻前确认", "核对当前页和加工范围。\n勾选确认后点「开始」。", C1825R.raw.fondant_demo_voice_carve_check, new String[]{"笔位、纸张、周围空间和急停已确认", "开始"}, NoteDemoScene.CHECK, null, 64, null), fondantStep$default("pages", "切换 PDF 页面", "导入多页 PDF 后，用「上一页」或「下一页」切换。\n每次只加工当前预览页。", C1825R.raw.fondant_demo_voice_pages, new String[]{"PDF 上一页", "PDF 页码", "PDF 下一页"}, null, null, 96, null), fondantStep$default("rotation", "调整页面方向", "在「参数」中找到「页面旋转」。\n选好角度并保存，再检查预览和笔尖起点。", C1825R.raw.fondant_demo_voice_rotation, new String[]{"页面旋转", "保存"}, NoteDemoScene.PARAMETERS, null, 64, null), fondantStep$default("template", "保存模版", "点「模版」，再点「新建」。\n输入名称后点「确定」。", C1825R.raw.fondant_demo_voice_template, new String[]{"模版", "新建"}, NoteDemoScene.TEMPLATE, null, 64, null), fondantStep$default("template_use", "使用已有模版", "选择已有模版后点「确认」。\n素材、页面参数和处理设置会一起恢复。", C1825R.raw.fondant_demo_voice_template_use, new String[]{"已有模版", "确认"}, NoteDemoScene.TEMPLATE, null, 64, null), fondantStep("clear", "清空当前素材", "点「打开」里的「清空」，再确认。\n页面参数和模版会保留。", C1825R.raw.fondant_demo_voice_clear, new String[]{"清空"}, NoteDemoScene.FONDANT_SHEET, "asset"), MapsKt.getValue(linkedHashMap, "note_finish_0_105")});
    }

    public static final List<NoteDemoStep> getFondantDemoSteps() {
        return fondantDemoSteps;
    }

    public static final void FondantOperationDemo(Function0<Unit> onFinish, Composer composer, final int i) {
        int i2;
        final Function0<Unit> function0;
        Intrinsics.checkNotNullParameter(onFinish, "onFinish");
        Composer composerStartRestartGroup = composer.startRestartGroup(1973253826);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(FondantOperationDemo)N(onFinish)91@5611L7,93@5763L8,93@5793L65,94@5878L36,92@5642L273:FondantOperationDemo.kt#o00eoc");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(onFinish) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1973253826, i2, -1, "com.example.xie.workbench.FondantOperationDemo (FondantOperationDemo.kt:90)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final Context applicationContext = ((Context) objConsume).getApplicationContext();
            List<NoteDemoStep> list = fondantDemoSteps;
            CreationMode creationMode = CreationMode.FONDANT;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2078609942, "CC(remember):FondantOperationDemo.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.example.xie.workbench.FondantOperationDemoKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FondantOperationDemoKt.FondantOperationDemo$lambda$2$lambda$1((NoteDemoStep) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            Function1 function1 = (Function1) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2078608925, "CC(remember):FondantOperationDemo.kt#9igjgp");
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(applicationContext);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.example.xie.workbench.FondantOperationDemoKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FondantOperationDemoKt.FondantOperationDemo$lambda$4$lambda$3(applicationContext, (WorkbenchState) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            Function1 function2 = (Function1) objRememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2078606234, "CC(remember):FondantOperationDemo.kt#9igjgp");
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function2() { // from class: com.example.xie.workbench.FondantOperationDemoKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return FondantOperationDemoKt.FondantOperationDemo$lambda$6$lambda$5((WorkbenchState) obj, (NoteDemoStep) obj2);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            function0 = onFinish;
            NoteOperationDemoKt.OperationDemo(list, creationMode, "fondant_operation_demo", function0, function1, function2, (Function2) objRememberedValue3, composerStartRestartGroup, ((i2 << 9) & 7168) | 1597872, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            function0 = onFinish;
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.FondantOperationDemoKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FondantOperationDemoKt.FondantOperationDemo$lambda$7(function0, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Float FondantOperationDemo$lambda$2$lambda$1(NoteDemoStep it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Float.valueOf(0.54f);
    }

    static final Unit FondantOperationDemo$lambda$4$lambda$3(Context context, WorkbenchState OperationDemo) {
        Intrinsics.checkNotNullParameter(OperationDemo, "$this$OperationDemo");
        OperationDemo.initializeFondantDemo$app(new File(context.getCacheDir(), "fondant-demo"));
        return Unit.INSTANCE;
    }

    static final Unit FondantOperationDemo$lambda$6$lambda$5(WorkbenchState OperationDemo, NoteDemoStep step) {
        Intrinsics.checkNotNullParameter(OperationDemo, "$this$OperationDemo");
        Intrinsics.checkNotNullParameter(step, "step");
        prepareFondantDemo(OperationDemo, step);
        return Unit.INSTANCE;
    }

    public static final void FondantDemoMotionCheck(final WorkbenchState state, final boolean z, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(state, "state");
        Composer composerStartRestartGroup = composer.startRestartGroup(54259139);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(FondantDemoMotionCheck)N(state,boundary)99@6102L2,99@6116L2,99@6120L216,99@6015L321:FondantOperationDemo.kt#o00eoc");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(state) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? 32 : 16;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(54259139, i2, -1, "com.example.xie.workbench.FondantDemoMotionCheck (FondantOperationDemo.kt:98)");
            }
            boolean z2 = !z;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 603430885, "CC(remember):FondantOperationDemo.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.example.xie.workbench.FondantOperationDemoKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            Function0 function0 = (Function0) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 603431333, "CC(remember):FondantOperationDemo.kt#9igjgp");
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.example.xie.workbench.FondantOperationDemoKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            MotionUiKt.MotionConfirmationSheet(false, z2, false, function0, (Function0) objRememberedValue2, ComposableLambdaKt.rememberComposableLambda(1518080199, true, new Function2() { // from class: com.example.xie.workbench.FondantOperationDemoKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FondantOperationDemoKt.FondantDemoMotionCheck$lambda$12(z, state, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 224646);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.FondantOperationDemoKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FondantOperationDemoKt.FondantDemoMotionCheck$lambda$13(state, z, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit FondantDemoMotionCheck$lambda$12(boolean z, WorkbenchState workbenchState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C101@6215L10,100@6130L107,102@6309L10,102@6246L84:FondantOperationDemo.kt#o00eoc");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1518080199, i, -1, "com.example.xie.workbench.FondantDemoMotionCheck.<anonymous> (FondantOperationDemo.kt:100)");
            }
            LocalizedUiKt.m8673UiTextIbK3jfQ(z ? "翻糖雕刻第1页抬笔边界预览" : "翻糖雕刻第1页", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getTitleLarge(), false, composer, 0, 0, 196606);
            LocalizedUiKt.m8673UiTextIbK3jfQ(workbenchState.getCoordinateConfig().getDescription(), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodySmall(), false, composer, 0, 0, 196606);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    private static final void prepareFondantDemo(WorkbenchState workbenchState, NoteDemoStep noteDemoStep) {
        Object obj;
        CreationMode creationMode = CreationMode.FONDANT;
        workbenchState.openEditor(creationMode);
        if (workbenchState.getFondantSelecting()) {
            workbenchState.cancelFondantSelection();
        }
        boolean zContains = CollectionsKt.listOf((Object[]) new String[]{"note_connected", "fondant_boundary", "fondant_boundary_check", "fondant_carve", "fondant_carve_check"}).contains(noteDemoStep.getId());
        if (workbenchState.getConnected() != zContains) {
            workbenchState.setConnection(zContains);
        }
        FondantWorkspace fondantWorkspace = new FondantWorkspace(null, null, false, 0, 0, false, null, null, 250.0f, 0.0f, false, null, 0, 0, 0.0f, 0.0f, 0.0f, false, false, null, null, 0.0f, 0.0f, false, 0.0f, 33292031, null);
        PageParameters pageParameters = new PageParameters(90.0f, 55.0f, 0, 0, 0, 0.0f, 0.0f, 0.0f, 0.0f, null, null, 0, Intrinsics.areEqual(noteDemoStep.getId(), "fondant_rotation") ? 90 : 0, true, false, false, false, false, 0.0f, false, 0, 0, 4182012, null);
        boolean zAreEqual = Intrinsics.areEqual(noteDemoStep.getId(), "fondant_pages");
        String str = zAreEqual ? "123.pdf" : "文字轮廓";
        if (zAreEqual) {
            fondantWorkspace = FondantWorkspace.copy$default(fondantWorkspace, null, "123.pdf", true, 0, 2, false, null, null, 0.0f, 0.0f, false, null, 0, 0, 0.0f, 0.0f, 0.0f, false, false, null, null, 0.0f, 0.0f, false, 0.0f, 33554409, null);
        }
        final EditorDraft editorDraft = new EditorDraft(creationMode, "123", pageParameters, 0, str, null, false, null, null, null, fondantWorkspace, null, null, null, 15336, null);
        if (Intrinsics.areEqual(noteDemoStep.getId(), "note_history")) {
            workbenchState.updateDraft(creationMode, new Function1() { // from class: com.example.xie.workbench.FondantOperationDemoKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return FondantOperationDemoKt.prepareFondantDemo$lambda$14(editorDraft, (EditorDraft) obj2);
                }
            });
        }
        FondantRecognition fondantRecognitionFondantExampleOutlines = fondantExampleOutlines(workbenchState, editorDraft);
        workbenchState.showFondantDemoDraft$app(editorDraft, fondantRecognitionFondantExampleOutlines);
        if (Intrinsics.areEqual(noteDemoStep.getId(), "fondant_selection")) {
            List<PenStroke> strokes = fondantRecognitionFondantExampleOutlines.getStrokes();
            Iterator<T> it = strokes.iterator();
            if (it.hasNext()) {
                Object next = it.next();
                if (it.hasNext()) {
                    Iterator<T> it2 = ((PenStroke) next).getPoints().iterator();
                    if (!it2.hasNext()) {
                        throw new NoSuchElementException();
                    }
                    float x = ((PenPoint) it2.next()).getX();
                    while (it2.hasNext()) {
                        x = Math.min(x, ((PenPoint) it2.next()).getX());
                    }
                    do {
                        Object next2 = it.next();
                        Iterator<T> it3 = ((PenStroke) next2).getPoints().iterator();
                        if (!it3.hasNext()) {
                            throw new NoSuchElementException();
                        }
                        float x2 = ((PenPoint) it3.next()).getX();
                        while (it3.hasNext()) {
                            x2 = Math.min(x2, ((PenPoint) it3.next()).getX());
                        }
                        if (Float.compare(x, x2) > 0) {
                            next = next2;
                            x = x2;
                        }
                    } while (it.hasNext());
                }
                obj = next;
            } else {
                obj = null;
            }
            PenStroke penStroke = (PenStroke) obj;
            if (penStroke != null) {
                workbenchState.startFondantSelection();
                Iterator<T> it4 = penStroke.getPoints().iterator();
                if (!it4.hasNext()) {
                    throw new NoSuchElementException();
                }
                float x3 = ((PenPoint) it4.next()).getX();
                while (it4.hasNext()) {
                    x3 = Math.max(x3, ((PenPoint) it4.next()).getX());
                }
                IntRange indices = CollectionsKt.getIndices(strokes);
                ArrayList arrayList = new ArrayList();
                for (Integer num : indices) {
                    List<PenPoint> points = strokes.get(num.intValue()).getPoints();
                    if (!(points instanceof Collection) || !points.isEmpty()) {
                        Iterator<T> it5 = points.iterator();
                        do {
                            if (it5.hasNext()) {
                            }
                        } while (((PenPoint) it5.next()).getX() <= x3);
                    }
                    arrayList.add(num);
                }
                workbenchState.selectFondant(arrayList);
            }
        }
        if (noteDemoStep.getScene() != NoteDemoScene.TEMPLATE) {
            workbenchState.setSheet(noteDemoStep.getSheet());
            return;
        }
        if (workbenchState.templateOptions(creationMode).isEmpty()) {
            workbenchState.saveCreationTemplate(creationMode, "123");
        }
        workbenchState.openTemplateManager(creationMode);
    }

    static final EditorDraft prepareFondantDemo$lambda$14(EditorDraft editorDraft, EditorDraft it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return editorDraft.copy((12287 & 1) != 0 ? editorDraft.mode : null, (12287 & 2) != 0 ? editorDraft.text : "12", (12287 & 4) != 0 ? editorDraft.parameters : null, (12287 & 8) != 0 ? editorDraft.page : 0, (12287 & 16) != 0 ? editorDraft.asset : null, (12287 & 32) != 0 ? editorDraft.fontChoices : null, (12287 & 64) != 0 ? editorDraft.saved : false, (12287 & 128) != 0 ? editorDraft.desktopExtensions : null, (12287 & 256) != 0 ? editorDraft.writingEffects : null, (12287 & 512) != 0 ? editorDraft.baselineOverrides : null, (12287 & 1024) != 0 ? editorDraft.fondant : null, (12287 & 2048) != 0 ? editorDraft.grid : null, (12287 & 4096) != 0 ? editorDraft.note : null, (12287 & 8192) != 0 ? editorDraft.lesson : null);
    }

    private static final FondantRecognition fondantExampleOutlines(WorkbenchState workbenchState, EditorDraft editorDraft) {
        Paint paint = new Paint(1);
        paint.setTypeface(workbenchState.fondantTypeface(editorDraft.getFondant().getFont()));
        paint.setTextSize(editorDraft.getFondant().getFontSize() / 10.0f);
        Path path = new Path();
        paint.getTextPath(editorDraft.getText(), 0, editorDraft.getText().length(), 0.0f, 0.0f, path);
        PathMeasure pathMeasure = new PathMeasure(path, true);
        float[] fArr = new float[2];
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        do {
            float length = pathMeasure.getLength();
            if (length > 0.0f) {
                int iCeil = (int) Math.ceil(2.0f * length);
                int i = iCeil + 1;
                ArrayList arrayList = new ArrayList(i);
                for (int i2 = 0; i2 < i; i2++) {
                    pathMeasure.getPosTan((i2 * length) / iCeil, fArr, null);
                    arrayList.add(new PenPoint(fArr[0], fArr[1]));
                }
                listCreateListBuilder.add(new PenStroke(arrayList, null, null, 0, 14, null));
            }
        } while (pathMeasure.nextContour());
        List<PenStroke> listMoveToOrigin = FondantGeometry.INSTANCE.moveToOrigin(CollectionsKt.build(listCreateListBuilder));
        return new FondantRecognition(listMoveToOrigin, editorDraft.getParameters().getWidth(), editorDraft.getParameters().getHeight(), editorDraft.getFondant().getThreshold(), FondantGeometry.INSTANCE.hash(listMoveToOrigin));
    }
}
