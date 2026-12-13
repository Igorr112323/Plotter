package com.example.xie.workbench;

import com.example.xie.C1129R;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import org.bouncycastle.i18n.MessageBundle;

/* compiled from: GridDemoSteps.kt */
@Metadata(m443d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\u001a:\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\bH\u0002\"\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, m444d2 = {"forGrid", "Lcom/example/xie/workbench/NoteDemoStep;", MessageBundle.TITLE_ENTRY, "", "caption", "voice", "", "targets", "", "gridDemoSteps", "getGridDemoSteps", "()Ljava/util/List;", "app"}, m445k = 2, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class GridDemoStepsKt {
    private static final List<NoteDemoStep> gridDemoSteps;

    static /* synthetic */ NoteDemoStep forGrid$default(NoteDemoStep noteDemoStep, String str, String str2, int i, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = noteDemoStep.getTitle();
        }
        if ((i2 & 2) != 0) {
            str2 = noteDemoStep.getCaption();
        }
        if ((i2 & 8) != 0) {
            list = noteDemoStep.getTargets();
        }
        return forGrid(noteDemoStep, str, str2, i, list);
    }

    private static final NoteDemoStep forGrid(NoteDemoStep noteDemoStep, String str, String str2, int i, List<String> list) {
        return NoteDemoStep.copy$default(noteDemoStep, str, str2, null, null, i, list, null, 76, null);
    }

    static {
        List createListBuilder = CollectionsKt.createListBuilder();
        for (NoteDemoStep noteDemoStep : NoteDemoStepsKt.getNoteDemoSteps()) {
            String id = noteDemoStep.getId();
            switch (id.hashCode()) {
                case -1930099441:
                    if (id.equals("note_advanced_direction")) {
                        break;
                    } else {
                        createListBuilder.add(noteDemoStep);
                        break;
                    }
                case -1721897061:
                    if (id.equals("note_background")) {
                        break;
                    } else {
                        createListBuilder.add(noteDemoStep);
                        break;
                    }
                case -723562615:
                    if (id.equals("note_template_295_398")) {
                        createListBuilder.add(forGrid$default(noteDemoStep, null, "点「新建」，输入模版名称后点「确定」。\n下次使用该模版时，可以恢复正文、页面、字体和排版。", C1129R.raw.grid_demo_voice_template_create, null, 9, null));
                        break;
                    } else {
                        createListBuilder.add(noteDemoStep);
                        break;
                    }
                case -639892266:
                    if (id.equals("note_color")) {
                        break;
                    } else {
                        createListBuilder.add(noteDemoStep);
                        break;
                    }
                case -101108139:
                    if (id.equals("area_demo")) {
                        createListBuilder.add(forGrid$default(noteDemoStep, null, "填入实测宽、高、行数和列数。\n填写后点「保存」。", C1129R.raw.grid_demo_voice_area, CollectionsKt.listOf((Object[]) new String[]{"宽", "高", "行数", "列数", "保存"}), 1, null));
                        createListBuilder.add(new NoteDemoStep("设置格子间距", "按实测填写行间距和列间距。\n相邻格子没有空隙时填 0。", "grid_spacing", NoteDemoScene.PARAMETERS, C1129R.raw.grid_demo_voice_spacing, CollectionsKt.listOf((Object[]) new String[]{"行间距", "列间距", "保存"}), null, 64, null));
                        break;
                    } else {
                        createListBuilder.add(noteDemoStep);
                        break;
                    }
                case 92903173:
                    if (id.equals("align")) {
                        createListBuilder.add(forGrid$default(noteDemoStep, null, "以左上角为例，把笔尖对准第一个格子的左上角。\n机器停稳且允许手动移动时再调整。\n请勿强推。", C1129R.raw.grid_demo_voice_align, null, 9, null));
                        break;
                    } else {
                        createListBuilder.add(noteDemoStep);
                        break;
                    }
                case 113399775:
                    if (id.equals("write")) {
                        createListBuilder.add(forGrid$default(noteDemoStep, null, "跳转到创作页面后，切回「格子」。\n点「书写」。", C1129R.raw.grid_demo_voice_write, CollectionsKt.listOf((Object[]) new String[]{"书写", "格子"}), 1, null));
                        break;
                    } else {
                        createListBuilder.add(noteDemoStep);
                        break;
                    }
                case 548858738:
                    if (id.equals("note_direction")) {
                        break;
                    } else {
                        createListBuilder.add(noteDemoStep);
                        break;
                    }
                case 771711460:
                    if (id.equals("note_template_0_270")) {
                        createListBuilder.add(forGrid$default(noteDemoStep, null, "顶部工具栏提供「排版」和「模版」。\n显示不全时，可左右滑动查看。", C1129R.raw.grid_demo_voice_toolbar, null, 9, null));
                        break;
                    } else {
                        createListBuilder.add(noteDemoStep);
                        break;
                    }
                case 833425089:
                    if (id.equals("note_border_0_105")) {
                        createListBuilder.add(forGrid$default(noteDemoStep, null, "在「参数」页面开启「输出边框」。\n书写时也会绘制格线。", C1129R.raw.grid_demo_voice_border, null, 9, null));
                        createListBuilder.add(new NoteDemoStep("连续数字同格", "在「参数」页面开启「连续数字同格」。\n例如 2026 会写在同一格。\n关闭时，每个数字各占一格。", "grid_digit_runs", NoteDemoScene.PARAMETERS, C1129R.raw.grid_demo_voice_digits, CollectionsKt.listOf((Object[]) new String[]{"连续数字同格", "保存"}), null, 64, null));
                        break;
                    } else {
                        createListBuilder.add(noteDemoStep);
                        break;
                    }
                case 938321246:
                    if (id.equals("measure")) {
                        createListBuilder.add(forGrid$default(noteDemoStep, "测量格子区域", "量红框内格子区域的宽和高，单位是毫米。\n数清行数和每行的格子数，也就是列数。", C1129R.raw.grid_demo_voice_measure, null, 8, null));
                        break;
                    } else {
                        createListBuilder.add(noteDemoStep);
                        break;
                    }
                case 1151770515:
                    if (id.equals("note_advanced_pages_0_173")) {
                        break;
                    } else {
                        createListBuilder.add(noteDemoStep);
                        break;
                    }
                case 1581471176:
                    if (id.equals("note_tab")) {
                        createListBuilder.add(forGrid(noteDemoStep, "打开格子", "在「创作」顶部点「格子」。", C1129R.raw.grid_demo_voice_tab, CollectionsKt.listOf((Object[]) new String[]{"格子", "创作"})));
                        break;
                    } else {
                        createListBuilder.add(noteDemoStep);
                        break;
                    }
                case 1808779673:
                    if (id.equals("note_indent")) {
                        createListBuilder.add(forGrid$default(noteDemoStep, null, "在「参数」页面找到「自动段落」。\n填 0，不缩进。\n填 2，段首就空两格。", C1129R.raw.grid_demo_voice_indent, CollectionsKt.listOf((Object[]) new String[]{"段落缩进", "保存"}), 1, null));
                        break;
                    } else {
                        createListBuilder.add(noteDemoStep);
                        break;
                    }
                case 2058592522:
                    if (id.equals("note_result")) {
                        createListBuilder.add(forGrid$default(noteDemoStep, "写作文格操作演示", null, C1129R.raw.grid_demo_voice_result, null, 10, null));
                        break;
                    } else {
                        createListBuilder.add(noteDemoStep);
                        break;
                    }
                case 2066434393:
                    if (id.equals("note_color_0_276")) {
                        break;
                    } else {
                        createListBuilder.add(noteDemoStep);
                        break;
                    }
                default:
                    createListBuilder.add(noteDemoStep);
                    break;
            }
        }
        gridDemoSteps = CollectionsKt.build(createListBuilder);
    }

    public static final List<NoteDemoStep> getGridDemoSteps() {
        return gridDemoSteps;
    }
}
