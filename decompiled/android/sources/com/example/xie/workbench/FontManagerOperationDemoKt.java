package com.example.xie.workbench;

import android.content.Context;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.p000ui.Alignment;
import androidx.compose.p000ui.ComposedModifierKt;
import androidx.compose.p000ui.Modifier;
import androidx.compose.p000ui.layout.MeasurePolicy;
import androidx.compose.p000ui.node.ComposeUiNode;
import androidx.compose.p000ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import com.example.xie.C1825R;
import com.example.xie.workbench.fonts.AiCaptureDialogsKt;
import com.example.xie.workbench.fonts.FontManagerPage;
import com.example.xie.workbench.fonts.FontManagerScreenKt;
import com.example.xie.workbench.fonts.FontWorkspace;
import com.tom_roush.pdfbox.pdmodel.interactive.action.PDWindowsLaunchParams;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import org.bouncycastle.i18n.MessageBundle;
import org.bouncycastle.pqc.crypto.crystals.kyber.KyberEngine;
import org.json.JSONException;

/* JADX INFO: compiled from: FontManagerOperationDemo.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000H\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aY\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\b\b\u0001\u0010\u0006\u001a\u00020\u00072\u0012\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\t\"\u00020\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\f\u001a\u00020\rH\u0002¢\u0006\u0002\u0010\u000e\u001a\u001b\u0010\u0013\u001a\u00020\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0016H\u0001¢\u0006\u0002\u0010\u0017\u001a\u001d\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u001c\"\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00010\u0010X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001d"}, m444d2 = {"fontStep", "Lcom/example/xie/workbench/NoteDemoStep;", "id", "", MessageBundle.TITLE_ENTRY, "caption", "voice", "", "targets", "", "page", "Lcom/example/xie/workbench/fonts/FontManagerPage;", "scene", "Lcom/example/xie/workbench/NoteDemoScene;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I[Ljava/lang/String;Lcom/example/xie/workbench/fonts/FontManagerPage;Lcom/example/xie/workbench/NoteDemoScene;)Lcom/example/xie/workbench/NoteDemoStep;", "fontManagerDemoSteps", "", "getFontManagerDemoSteps", "()Ljava/util/List;", "FontManagerOperationDemo", "", "onFinish", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "FontManagerDemoPage", "state", "Lcom/example/xie/workbench/WorkbenchState;", "step", "(Lcom/example/xie/workbench/WorkbenchState;Lcom/example/xie/workbench/NoteDemoStep;Landroidx/compose/runtime/Composer;I)V", "app"}, m445k = 2, m446mv = {2, 2, 0}, m448xi = 48)
public final class FontManagerOperationDemoKt {
    private static final List<NoteDemoStep> fontManagerDemoSteps = CollectionsKt.listOf((Object[]) new NoteDemoStep[]{fontStep$default("overview", Route.FONT_MANAGER_DEMO.getTitle(), "预览、导入和下载字体。\n也可录入字形或用 AI 生成字体。", C1825R.raw.font_demo_voice_overview, new String[]{NoteOperationDemoKt.SettingsDemoOverview}, FontManagerPage.Preview, null, 64, null), fontStep$default(PDWindowsLaunchParams.OPERATION_OPEN, "打开字体管理", "在「设置」页面点「字体管理」。", C1825R.raw.font_demo_voice_open, new String[]{"字体管理", "设置"}, null, NoteDemoScene.SETTINGS, 32, null), fontStep$default("login", "登录软件账号", "未登录时，点「前往登录」。\n登录后即可使用字体管理。", C1825R.raw.font_demo_voice_login, new String[]{"前往登录"}, null, null, 96, null), fontStep$default("preview_tab", "打开字体预览", "点「字体预览」，查看本机字体库。", C1825R.raw.font_demo_voice_preview_tab, new String[]{"font_page_Preview"}, FontManagerPage.Preview, null, 64, null), fontStep$default("preview_search", "搜索本机字体", "输入名称或其中几个字。\n清空搜索框可恢复列表。", C1825R.raw.font_demo_voice_preview_search, new String[]{"font_manager_search"}, FontManagerPage.Preview, null, 64, null), fontStep$default("preview_open", "选择要预览的字体", "点字体旁的「预览」，查看笔画效果。\n预览时，创作页保留原来的字体。", C1825R.raw.font_demo_voice_preview_open, new String[]{"font_preview_action"}, FontManagerPage.Preview, null, 64, null), fontStep$default("preview_info", "查看字体信息", "这里显示字体名称、已录入字数和来源。", C1825R.raw.font_demo_voice_preview_info, new String[]{"font_preview_info"}, FontManagerPage.Preview, null, 64, null), fontStep$default("preview_samples", "查看字形和字号", "向下滑动，可看中英文字形、数字和不同字号的效果。", C1825R.raw.font_demo_voice_preview_samples, new String[]{"font_preview_sizes"}, FontManagerPage.Preview, null, 64, null), fontStep$default("import", "导入字体", "点「导入字体」，选择手机里的字体文件。\n支持 TTF、OTF、TTC 和 GFONT。", C1825R.raw.font_demo_voice_import, new String[]{"font_manager_import"}, FontManagerPage.Preview, null, 64, null), fontStep$default("download_tab", "打开字体下载", "点「字体下载」，查找在线字体。", C1825R.raw.font_demo_voice_download_tab, new String[]{"font_page_Download"}, FontManagerPage.Download, null, 64, null), fontStep$default("download_search", "搜索在线字体", "输入字体名称，再点「搜索」。\n点「清空」恢复列表。", C1825R.raw.font_demo_voice_download_search, new String[]{"font_download_search_actions"}, FontManagerPage.Download, null, 64, null), fontStep$default("download_sort", "选择排序方式", "「热门」按下载热度排列。\n「最新」优先显示新发布的字体。", C1825R.raw.font_demo_voice_download_sort, new String[]{"download_sort"}, FontManagerPage.Download, null, 64, null), fontStep$default("download_actions", "预览和下载", "点「预览」查看效果。\n点「下载」加入本机字体库。\n加密字体需要输入下载密码。", C1825R.raw.font_demo_voice_download_actions, new String[]{"font_download_row"}, FontManagerPage.Download, null, 64, null), fontStep$default("record_tab", "打开字体录入", "点「字体录入」，把自己的字迹录成字体。", C1825R.raw.font_demo_voice_record_tab, new String[]{"font_page_Recording"}, FontManagerPage.Recording, null, 64, null), fontStep$default("record_setup", "填写字体信息", "选择字库，填写字体名称和作者。\n下载密码选填，填写时须为 6 位。", C1825R.raw.font_demo_voice_record_setup, new String[]{"font_record_fields"}, FontManagerPage.Recording, null, 64, null), fontStep$default("record_confirm", "确认录入信息", "点「确认」后开始录入。\n也可选已建字体继续补字。", C1825R.raw.font_demo_voice_record_confirm, new String[]{"确认"}, FontManagerPage.Recording, null, 64, null), fontStep$default("record_character", "选择字根", "从未录入列表选字。\n也可在「选择字符」输入单字后点「选择」。", C1825R.raw.font_demo_voice_record_character, new String[]{"font_character_picker"}, FontManagerPage.Recording, null, 64, null), fontStep$default("record_canvas", "在字格里逐笔写", "用手指或触控笔写字。\n抬起时结束一笔。", C1825R.raw.font_demo_voice_record_canvas, new String[]{"font_glyph_canvas"}, FontManagerPage.Recording, null, 64, null), fontStep$default("record_tools", "选择录入方式", "可切换手写或钢笔。\n也可扫码录入，或加背景图描摹。", C1825R.raw.font_demo_voice_record_tools, new String[]{"font_record_tools"}, FontManagerPage.Recording, null, 64, null), fontStep$default("record_advance", "保存当前字形", "点「继续」，保存当前字形并切换到下一个字根。", C1825R.raw.font_demo_voice_record_advance, new String[]{"继续"}, FontManagerPage.Recording, null, 64, null), fontStep$default("record_save", "保存整套字体", "点「保存」生成本机字体，并发布到字体下载页。", C1825R.raw.font_demo_voice_record_save, new String[]{"保存"}, FontManagerPage.Recording, null, 64, null), fontStep$default("record_local", "仅保存到本机", "只想留在手机上，点「保存到本机」。", C1825R.raw.font_demo_voice_record_local, new String[]{"font_save_local"}, FontManagerPage.Recording, null, 64, null), fontStep$default("formula_tab", "打开公式录入", "点「公式录入」，录入数学、化学或物理符号。", C1825R.raw.font_demo_voice_formula_tab, new String[]{"font_page_Formula"}, FontManagerPage.Formula, null, 64, null), fontStep$default("formula_setup", "新建或选择公式字体", "选择公式类型。\n新建或选择已有的字形方案。", C1825R.raw.font_demo_voice_formula_setup, new String[]{"font_formula_setup"}, FontManagerPage.Formula, null, 64, null), fontStep$default("formula_save", "录入并保存公式", "选中符号后在字格里书写。\n点「继续」保存当前符号。\n点「保存」生成公式字体。", C1825R.raw.font_demo_voice_formula_save, new String[]{"font_record_save_actions"}, FontManagerPage.Formula, null, 64, null), fontStep$default("ai_tab", "打开 AI 造字", "点「AI造字」。\n填写字体信息后点「确认」。", C1825R.raw.font_demo_voice_ai_tab, new String[]{"font_page_Ai"}, FontManagerPage.Ai, null, 64, null), fontStep$default("ai_methods", "采集手写样本", "可扫码书写、上传模版或文章照片。\n也可用「笔划生成」录入字根。", C1825R.raw.font_demo_voice_ai_methods, new String[]{"font_ai_methods"}, FontManagerPage.Ai, null, 64, null), fontStep$default("ai_generate", "生成并保留字体", "样本足够后，可生成 1 种或 5 种风格。\n在「查看生成结果」中对比并保留喜欢的字体。", C1825R.raw.font_demo_voice_ai_generate, new String[]{"font_ai_generation_actions"}, FontManagerPage.Ai, null, 64, null), fontStep$default("use", "在创作中使用字体", "回到创作页，点「选择字体」。\n选好后点「确定」，再点「更新」查看效果。", C1825R.raw.font_demo_voice_use, new String[]{"选择字体"}, null, NoteDemoScene.EDITOR, 32, null), NoteDemoStep.copy$default((NoteDemoStep) CollectionsKt.last((List) NoteDemoStepsKt.getNoteDemoSteps()), null, null, null, null, C1825R.raw.font_demo_voice_finish, null, null, 111, null)});

    /* JADX INFO: compiled from: FontManagerOperationDemo.kt */
    @Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[NoteDemoScene.values().length];
            try {
                iArr[NoteDemoScene.SETTINGS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[NoteDemoScene.FONT_MANAGER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    static final Unit FontManagerDemoPage$lambda$12(WorkbenchState workbenchState, NoteDemoStep noteDemoStep, int i, Composer composer, int i2) throws JSONException {
        FontManagerDemoPage(workbenchState, noteDemoStep, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit FontManagerOperationDemo$lambda$4(Function0 function0, int i, Composer composer, int i2) {
        FontManagerOperationDemo(function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static /* synthetic */ NoteDemoStep fontStep$default(String str, String str2, String str3, int i, String[] strArr, FontManagerPage fontManagerPage, NoteDemoScene noteDemoScene, int i2, Object obj) {
        if ((i2 & 32) != 0) {
            fontManagerPage = null;
        }
        FontManagerPage fontManagerPage2 = fontManagerPage;
        if ((i2 & 64) != 0) {
            noteDemoScene = NoteDemoScene.FONT_MANAGER;
        }
        return fontStep(str, str2, str3, i, strArr, fontManagerPage2, noteDemoScene);
    }

    private static final NoteDemoStep fontStep(String str, String str2, String str3, int i, String[] strArr, FontManagerPage fontManagerPage, NoteDemoScene noteDemoScene) {
        return new NoteDemoStep(str2, str3, "font_" + str, noteDemoScene, i, ArraysKt.toList(strArr), fontManagerPage != null ? fontManagerPage.name() : null);
    }

    public static final List<NoteDemoStep> getFontManagerDemoSteps() {
        return fontManagerDemoSteps;
    }

    public static final void FontManagerOperationDemo(Function0<Unit> onFinish, Composer composer, final int i) {
        int i2;
        final Function0<Unit> function0;
        Intrinsics.checkNotNullParameter(onFinish, "onFinish");
        Composer composerStartRestartGroup = composer.startRestartGroup(-850643070);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(FontManagerOperationDemo)N(onFinish)93@6174L8,93@6184L411,93@6068L527:FontManagerOperationDemo.kt#o00eoc");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(onFinish) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-850643070, i2, -1, "com.example.xie.workbench.FontManagerOperationDemo (FontManagerOperationDemo.kt:91)");
            }
            final CreationMode creationMode = CreationMode.NOTE;
            List<NoteDemoStep> list = fontManagerDemoSteps;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1424197078, "CC(remember):FontManagerOperationDemo.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.example.xie.workbench.FontManagerOperationDemoKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FontManagerOperationDemoKt.FontManagerOperationDemo$lambda$1$lambda$0((NoteDemoStep) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            Function1 function1 = (Function1) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1424196355, "CC(remember):FontManagerOperationDemo.kt#9igjgp");
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function2() { // from class: com.example.xie.workbench.FontManagerOperationDemoKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return FontManagerOperationDemoKt.FontManagerOperationDemo$lambda$3$lambda$2(creationMode, (WorkbenchState) obj, (NoteDemoStep) obj2);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            function0 = onFinish;
            NoteOperationDemoKt.OperationDemo(list, creationMode, "font_manager_operation_demo", function0, function1, null, (Function2) objRememberedValue2, composerStartRestartGroup, ((i2 << 9) & 7168) | 1597872, 32);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            function0 = onFinish;
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.FontManagerOperationDemoKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FontManagerOperationDemoKt.FontManagerOperationDemo$lambda$4(function0, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Float FontManagerOperationDemo$lambda$1$lambda$0(NoteDemoStep it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Float.valueOf(0.54f);
    }

    static final Unit FontManagerOperationDemo$lambda$3$lambda$2(CreationMode creationMode, WorkbenchState OperationDemo, NoteDemoStep step) {
        Intrinsics.checkNotNullParameter(OperationDemo, "$this$OperationDemo");
        Intrinsics.checkNotNullParameter(step, "step");
        int i = WhenMappings.$EnumSwitchMapping$0[step.getScene().ordinal()];
        if (i == 1) {
            OperationDemo.navigate(Route.DEVICES);
        } else if (i == 2) {
            OperationDemo.navigate(Route.FONTS);
            OperationDemo.setFontQuery(Intrinsics.areEqual(step.getId(), "font_preview_search") ? "blood8" : "");
        } else {
            OperationDemo.navigate(Route.HOME);
            NoteOperationDemoKt.prepareTextDemo(OperationDemo, creationMode, step);
        }
        return Unit.INSTANCE;
    }

    public static final void FontManagerDemoPage(final WorkbenchState state, final NoteDemoStep step, Composer composer, final int i) throws JSONException {
        int i2;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(step, "step");
        Composer composerStartRestartGroup = composer.startRestartGroup(222519373);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(FontManagerDemoPage)N(state,step)110@6723L36,110@6693L731:FontManagerOperationDemo.kt#o00eoc");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(state) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(step) ? 32 : 16;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(222519373, i2, -1, "com.example.xie.workbench.FontManagerDemoPage (FontManagerOperationDemo.kt:109)");
            }
            Modifier modifierNoteDemoTarget = NoteDemoControlsKt.noteDemoTarget(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), NoteOperationDemoKt.SettingsDemoOverview, composerStartRestartGroup, 54);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierNoteDemoTarget);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM4636constructorimpl = Updater.m4636constructorimpl(composerStartRestartGroup);
            Updater.m4644setimpl(composerM4636constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(composerM4636constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(composerM4636constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(composerM4636constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(composerM4636constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1427107079, "C111@6771L22:FontManagerOperationDemo.kt#o00eoc");
            int i3 = i2 & 14;
            WorkbenchAppKt.WorkbenchTopBar(state, composerStartRestartGroup, i3);
            if (Intrinsics.areEqual(step.getId(), "font_login")) {
                composerStartRestartGroup.startReplaceGroup(-1427066284);
                ComposerKt.sourceInformation(composerStartRestartGroup, "113@6862L2,113@6845L19");
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1847148763, "CC(remember):FontManagerOperationDemo.kt#9igjgp");
                Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.example.xie.workbench.FontManagerOperationDemoKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                FontManagerScreenKt.FontManagerLogin((Function0) objRememberedValue, composerStartRestartGroup, 6);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(-1427002331);
                ComposerKt.sourceInformation(composerStartRestartGroup, "115@6921L7,116@6972L24,117@7025L147,120@7185L223");
                ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume = composerStartRestartGroup.consume(localContext);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                Context applicationContext = ((Context) objConsume).getApplicationContext();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)600@27430L68:Effects.kt#9igjgp");
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
                Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                CoroutineScope coroutineScope = (CoroutineScope) objRememberedValue2;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                String id = step.getId();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1847143402, "CC(remember):FontManagerOperationDemo.kt#9igjgp");
                boolean zChanged = composerStartRestartGroup.changed(id);
                Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (zChanged || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    FontWorkspace.Companion companion = FontWorkspace.INSTANCE;
                    Intrinsics.checkNotNull(applicationContext);
                    String sheet = step.getSheet();
                    if (sheet == null) {
                        throw new IllegalStateException("Required value was null.".toString());
                    }
                    objRememberedValue3 = companion.forDemo$app(applicationContext, coroutineScope, FontManagerPage.valueOf(sheet), step.getId());
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                FontWorkspace fontWorkspace = (FontWorkspace) objRememberedValue3;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                Modifier modifierWeight$default = ColumnScope.weight$default(columnScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierWeight$default);
                Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor2);
                } else {
                    composerStartRestartGroup.useNode();
                }
                Composer composerM4636constructorimpl2 = Updater.m4636constructorimpl(composerStartRestartGroup);
                Updater.m4644setimpl(composerM4636constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4644setimpl(composerM4636constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4640initimpl(composerM4636constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4642reconcileimpl(composerM4636constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4644setimpl(composerM4636constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -705090480, "C121@7265L2,121@7228L39:FontManagerOperationDemo.kt#o00eoc");
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1362729487, "CC(remember):FontManagerOperationDemo.kt#9igjgp");
                Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = new Function0() { // from class: com.example.xie.workbench.FontManagerOperationDemoKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                FontManagerScreenKt.FontManagerContent(state, fontWorkspace, (Function0) objRememberedValue4, composerStartRestartGroup, i3 | KyberEngine.KyberPolyBytes);
                if (!Intrinsics.areEqual(step.getId(), "font_ai_generate")) {
                    composerStartRestartGroup.startReplaceGroup(-712266795);
                } else {
                    composerStartRestartGroup.startReplaceGroup(-705003030);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "123@7341L35");
                    AiCaptureDialogsKt.FontDemoGenerationDialog(fontWorkspace, composerStartRestartGroup, 0);
                }
                composerStartRestartGroup.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endReplaceGroup();
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.FontManagerOperationDemoKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FontManagerOperationDemoKt.FontManagerDemoPage$lambda$12(state, step, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
