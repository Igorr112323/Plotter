package com.example.xie.workbench;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import com.example.xie.C1825R;
import com.example.xie.workbench.writing.StrokeConnectionRule;
import com.example.xie.workbench.writing.StrokeConnections;
import com.example.xie.workbench.writing.TextGlyphPathMode;
import com.example.xie.workbench.writing.WritingEffects;
import com.tom_roush.pdfbox.pdmodel.interactive.action.PDWindowsLaunchParams;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.i18n.MessageBundle;

/* JADX INFO: compiled from: CharacterOperationDemo.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000D\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aY\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\b\b\u0001\u0010\u0006\u001a\u00020\u00072\u0012\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\t\"\u00020\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000b\u001a\u00020\fH\u0002¢\u0006\u0002\u0010\r\u001a\u001b\u0010\u0014\u001a\u00020\u00152\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0017H\u0001¢\u0006\u0002\u0010\u0018\u001a\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0001H\u0002\"\u000e\u0010\u000e\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000f\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000\"\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00010\u0011X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001c"}, m444d2 = {"characterStep", "Lcom/example/xie/workbench/NoteDemoStep;", "id", "", MessageBundle.TITLE_ENTRY, "caption", "voice", "", "targets", "", "sheet", "scene", "Lcom/example/xie/workbench/NoteDemoScene;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I[Ljava/lang/String;Ljava/lang/String;Lcom/example/xie/workbench/NoteDemoScene;)Lcom/example/xie/workbench/NoteDemoStep;", "ConfirmCharacterEdits", "CancelCharacterEdits", "characterDemoSteps", "", "getCharacterDemoSteps", "()Ljava/util/List;", "CharacterOperationDemo", "", "onFinish", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "characterDemoExample", "Lcom/example/xie/workbench/writing/WritingEffects;", "step", "app"}, m445k = 2, m446mv = {2, 2, 0}, m448xi = 48)
public final class CharacterOperationDemoKt {
    private static final String CancelCharacterEdits = "点「取消」丢弃本页修改。";
    private static final String ConfirmCharacterEdits = "点「确定」返回。\n回到字符设置后点「保存」生效。";
    private static final List<NoteDemoStep> characterDemoSteps = CollectionsKt.listOf((Object[]) new NoteDemoStep[]{characterStep$default("overview", Route.CHARACTER_DEMO.getTitle(), "设置字符留白、浮动、连笔和变形。", C1825R.raw.character_demo_voice_overview, new String[]{NoteOperationDemoKt.SettingsDemoOverview}, null, null, 96, null), characterStep$default(PDWindowsLaunchParams.OPERATION_OPEN, "打开字符设置", "在「设置」页面点「字符设置」。", C1825R.raw.character_demo_voice_open, new String[]{"字符设置", "设置"}, null, NoteDemoScene.SETTINGS, 32, null), characterStep$default("select", "设置字符", "选择要增加两侧留白的字符。", C1825R.raw.character_demo_voice_select, new String[]{"设置字符"}, null, null, 96, null), characterStep$default("input", "输入字符", "可输入标点、字母或汉字。\n输入后点「确认字符」。", C1825R.raw.character_demo_voice_input, new String[]{"需要调整的字符", "确认字符"}, "characters", null, 64, null), characterStep$default("width", "设置字符两侧留白", "左侧增加 1 毫米，右侧增加 2 毫米。\n0 表示不增加。", C1825R.raw.character_demo_voice_width, new String[]{"字符两侧留白"}, null, null, 96, null), characterStep$default("spacing", "设置随机留白", "行首和行尾在 0 到所设毫米数之间随机留白。\n0 表示关闭。", C1825R.raw.character_demo_voice_spacing, new String[]{"随机留白"}, null, null, 96, null), characterStep$default("jitter", "设置上下浮动", "拖动滑块调整强度。\n0 表示关闭。", C1825R.raw.character_demo_voice_jitter, new String[]{"上下浮动"}, null, null, 96, null), characterStep$default("cursive_open", "字与字连笔", "设置相邻字符之间的连接。", C1825R.raw.character_demo_voice_cursive_open, new String[]{"字与字连笔"}, null, null, 96, null), characterStep$default("cursive_frequency", "设置各语言连笔", "开启对应语言后调整频率。\n0 不连笔，100 尝试连接所有符合规则的相邻字符。", C1825R.raw.character_demo_voice_cursive_frequency, new String[]{"中文连笔", "连笔频率_simplifiedChinese"}, "joining", null, 64, null), characterStep$default("cursive_style", "选择中文笔势", "开启中文连笔后选择笔势。\n这里以「短接」为例。", C1825R.raw.character_demo_voice_cursive_style, new String[]{"笔势"}, "joining", null, 64, null), characterStep$default("cursive_off", "关闭各语言连笔", "点「全部关闭」。\n重新开启时会保留原来的频率。", C1825R.raw.character_demo_voice_cursive_off, new String[]{"全部关闭"}, "joining", null, 64, null), characterStep$default("cursive_save", "确认字与字连笔", "点「确定」返回。\n回到字符设置后点「保存」生效。\n点左上角关闭可放弃本页修改。", C1825R.raw.character_demo_voice_cursive_save, new String[]{"确定"}, "joining", null, 64, null), characterStep$default("connections_open", "笔画连笔", "设置同一个汉字内部的笔画连接。", C1825R.raw.character_demo_voice_connections_open, new String[]{"笔画连笔"}, null, null, 96, null), characterStep$default("connections_frequency", "启用字内连笔", "开启后调整连笔频率。\n0 不连笔，100 尝试连接所有符合方案的相邻笔画。", C1825R.raw.character_demo_voice_connections_frequency, new String[]{"启用字内连笔", "字内连笔频率"}, "strokeConnections", null, 64, null), characterStep$default("connections_rules", "选择笔画连笔方案", "按需选择三点水、两点水、撇接捺等方案。", C1825R.raw.character_demo_voice_connections_rules, new String[]{"笔画连笔方案"}, "strokeConnections", null, 64, null), characterStep$default("connections_all", "全选笔画连笔方案", "点「全选」开启字内连笔并选中全部方案。", C1825R.raw.character_demo_voice_connections_all, new String[]{"全选"}, "strokeConnections", null, 64, null), characterStep$default("connections_save", "确认笔画连笔", "点「确定」返回。\n回到字符设置后点「保存」生效。\n点「取消」丢弃本页修改。", C1825R.raw.character_demo_voice_connections_save, new String[]{"确定", "取消"}, "strokeConnections", null, 64, null), characterStep$default("font_open", "字体变形", "随机调整字符大小、间距、拉伸和角度。", C1825R.raw.character_demo_voice_font_open, new String[]{"字体变形"}, null, null, 96, null), characterStep$default("font_size", "设置随机大小", "设置大小范围。\n这里以 95% 到 105% 为例。", C1825R.raw.character_demo_voice_font_size, new String[]{"随机大小"}, "fontDeformation", null, 64, null), characterStep$default("font_spacing", "设置随机间距", "字间距在最小值和最大值之间变化。\n100% 为原字间距。", C1825R.raw.character_demo_voice_font_spacing, new String[]{"随机间距"}, "fontDeformation", null, 64, null), characterStep$default("font_stretch", "设置随机拉伸", "水平拉伸调整宽度。\n垂直拉伸调整高度。", C1825R.raw.character_demo_voice_font_stretch, new String[]{"随机拉伸"}, "fontDeformation", null, 64, null), characterStep$default("font_angle", "设置随机倾斜", "设置旋转角度范围。\n两项都填 0 时保持原角度。", C1825R.raw.character_demo_voice_font_angle, new String[]{"随机倾斜"}, "fontDeformation", null, 64, null), characterStep$default("font_save", "确认字体变形", "点「确定」返回。\n回到字符设置后点「保存」生效。\n点「取消」丢弃本页修改。", C1825R.raw.character_demo_voice_font_save, new String[]{"确定", "取消"}, "fontDeformation", null, 64, null), characterStep$default("stroke_open", "笔画变形", "调整笔画的自然变化。", C1825R.raw.character_demo_voice_stroke_open, new String[]{"笔画变形"}, null, null, 96, null), characterStep$default("stroke_naturalness", "调整笔画自然度", "0 保持原样，越大变化越明显。\n这里以 30% 为例。", C1825R.raw.character_demo_voice_stroke_naturalness, new String[]{"笔画自然度"}, "strokeDeformation", null, 64, null), characterStep$default("stroke_save", "确认笔画变形", "点「确定」返回。\n回到字符设置后点「保存」生效。\n点「取消」丢弃本页修改。", C1825R.raw.character_demo_voice_stroke_save, new String[]{"确定", "取消"}, "strokeDeformation", null, 64, null), characterStep$default("mode_daily", "日常书写", "在「字形路径」中选择。\n日常书写按常用笔法生成路径。", C1825R.raw.character_demo_voice_mode_daily, new String[]{"字形路径"}, null, null, 96, null), characterStep$default("mode_cursive", "行草书写", "保留原字体的连笔。", C1825R.raw.character_demo_voice_mode_cursive, new String[]{"字形路径"}, null, null, 96, null), characterStep$default("mode_outline", "轮廓描边", "沿轮廓字体的笔画边缘描画。", C1825R.raw.character_demo_voice_mode_outline, new String[]{"字形路径"}, null, null, 96, null), characterStep$default("save", "保存或取消", "点「保存」应用字符设置。\n点「取消」放弃修改。", C1825R.raw.character_demo_voice_save, new String[]{"保存", "取消"}, null, null, 96, null), characterStep$default("preview_update", "更新书写预览", "设置随机参数后，点「更新」可生成另一种效果。", C1825R.raw.character_demo_voice_preview_update, new String[]{"更新", "preview"}, null, NoteDemoScene.EDITOR, 32, null), CollectionsKt.last((List) NoteDemoStepsKt.getNoteDemoSteps())});

    /* JADX INFO: compiled from: CharacterOperationDemo.kt */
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
                iArr[NoteDemoScene.CHARACTER_SETTINGS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[NoteDemoScene.CHARACTER_SHEET.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    static final Unit CharacterOperationDemo$lambda$5(Function0 function0, int i, Composer composer, int i2) {
        CharacterOperationDemo(function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static /* synthetic */ NoteDemoStep characterStep$default(String str, String str2, String str3, int i, String[] strArr, String str4, NoteDemoScene noteDemoScene, int i2, Object obj) {
        if ((i2 & 32) != 0) {
            str4 = null;
        }
        String str5 = str4;
        if ((i2 & 64) != 0) {
            noteDemoScene = str5 == null ? NoteDemoScene.CHARACTER_SETTINGS : NoteDemoScene.CHARACTER_SHEET;
        }
        return characterStep(str, str2, str3, i, strArr, str5, noteDemoScene);
    }

    private static final NoteDemoStep characterStep(String str, String str2, String str3, int i, String[] strArr, String str4, NoteDemoScene noteDemoScene) {
        return new NoteDemoStep(str2, str3, "character_" + str, noteDemoScene, i, ArraysKt.toList(strArr), str4);
    }

    public static final List<NoteDemoStep> getCharacterDemoSteps() {
        return characterDemoSteps;
    }

    public static final void CharacterOperationDemo(Function0<Unit> onFinish, Composer composer, final int i) {
        int i2;
        final Function0<Unit> function0;
        Intrinsics.checkNotNullParameter(onFinish, "onFinish");
        Composer composerStartRestartGroup = composer.startRestartGroup(744239394);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(CharacterOperationDemo)N(onFinish)92@5716L8,92@5726L674,92@5615L785:CharacterOperationDemo.kt#o00eoc");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(onFinish) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(744239394, i2, -1, "com.example.xie.workbench.CharacterOperationDemo (CharacterOperationDemo.kt:90)");
            }
            final CreationMode creationMode = CreationMode.NOTE;
            List<NoteDemoStep> list = characterDemoSteps;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2045474070, "CC(remember):CharacterOperationDemo.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.example.xie.workbench.CharacterOperationDemoKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CharacterOperationDemoKt.CharacterOperationDemo$lambda$1$lambda$0((NoteDemoStep) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            Function1 function1 = (Function1) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2045473084, "CC(remember):CharacterOperationDemo.kt#9igjgp");
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function2() { // from class: com.example.xie.workbench.CharacterOperationDemoKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return CharacterOperationDemoKt.CharacterOperationDemo$lambda$4$lambda$3(creationMode, (WorkbenchState) obj, (NoteDemoStep) obj2);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            function0 = onFinish;
            NoteOperationDemoKt.OperationDemo(list, creationMode, "character_operation_demo", function0, function1, null, (Function2) objRememberedValue2, composerStartRestartGroup, ((i2 << 9) & 7168) | 1597872, 32);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            function0 = onFinish;
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.CharacterOperationDemoKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CharacterOperationDemoKt.CharacterOperationDemo$lambda$5(function0, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Float CharacterOperationDemo$lambda$1$lambda$0(NoteDemoStep it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Float.valueOf(0.54f);
    }

    static final Unit CharacterOperationDemo$lambda$4$lambda$3(CreationMode creationMode, WorkbenchState OperationDemo, final NoteDemoStep step) {
        Intrinsics.checkNotNullParameter(OperationDemo, "$this$OperationDemo");
        Intrinsics.checkNotNullParameter(step, "step");
        int i = WhenMappings.$EnumSwitchMapping$0[step.getScene().ordinal()];
        if (i == 1) {
            OperationDemo.navigate(Route.DEVICES);
        } else if (i == 2 || i == 3) {
            OperationDemo.navigate(Route.CHARACTER);
            OperationDemo.updateCharacterEffects(new Function1() { // from class: com.example.xie.workbench.CharacterOperationDemoKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return CharacterOperationDemoKt.CharacterOperationDemo$lambda$4$lambda$3$lambda$2(step, (WritingEffects) obj);
                }
            });
            OperationDemo.setSheet(step.getSheet());
        } else {
            OperationDemo.navigate(Route.HOME);
            NoteOperationDemoKt.prepareTextDemo(OperationDemo, creationMode, step);
            if (Intrinsics.areEqual(step.getId(), "character_preview_update")) {
                WorkbenchState.applySharedCharacterEffects$default(OperationDemo, characterDemoExample(step), null, 2, null);
                OperationDemo.rerollCharacterEffects();
            }
        }
        return Unit.INSTANCE;
    }

    static final WritingEffects CharacterOperationDemo$lambda$4$lambda$3$lambda$2(NoteDemoStep noteDemoStep, WritingEffects it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return characterDemoExample(noteDemoStep);
    }

    private static final WritingEffects characterDemoExample(NoteDemoStep noteDemoStep) {
        TextGlyphPathMode textGlyphPathMode;
        StrokeConnections strokeConnections = new StrokeConnections(true, 70, SetsKt.setOf((Object[]) new StrokeConnectionRule[]{StrokeConnectionRule.ThreeDotWater, StrokeConnectionRule.TwoDotWater, StrokeConnectionRule.LeftToRight}));
        String id = noteDemoStep.getId();
        if (Intrinsics.areEqual(id, "character_mode_cursive")) {
            textGlyphPathMode = TextGlyphPathMode.CursiveCenterline;
        } else {
            textGlyphPathMode = Intrinsics.areEqual(id, "character_mode_outline") ? TextGlyphPathMode.Outline : TextGlyphPathMode.Auto;
        }
        return new WritingEffects(0, 0, 20, 2.0f, 3.0f, 95, 105, 95, 105, 95, 105, 95, 105, -5, 5, 30, ",.。", 1.0f, 2.0f, 0, false, 0, true, 0, null, false, 0, false, 0, false, 0, false, 0, false, 0, textGlyphPathMode, strokeConnections, -4718589, 7, null);
    }
}
