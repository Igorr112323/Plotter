package com.example.xie.workbench;

import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.bouncycastle.i18n.MessageBundle;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: WorkbenchState.kt */
@Metadata(m443d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b,\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010/\u001a\u0002008F¢\u0006\u0006\u001a\u0004\b/\u00101R\u0011\u00102\u001a\u0002008F¢\u0006\u0006\u001a\u0004\b2\u00101R\u0011\u00103\u001a\u0002008F¢\u0006\u0006\u001a\u0004\b3\u00101j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.¨\u00064"}, m444d2 = {"Lcom/example/xie/workbench/Route;", "", MessageBundle.TITLE_ENTRY, "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "HOME", "MACHINE", "TASKS", "DEVICES", "ACCOUNT", "NOTE", "GRID", "LESSON", "TABLE", "FONDANT", "DEVICE_DETAIL", "SOFTWARE", "SPEED", "BOARD", "MODE", "COORDINATES", "CHARACTER", "FONTS", "RUN", "COMPLETE", "MEMBERSHIP", "LOGIN", "LANGUAGE", "LOGS", "SESSION_LOG", "HELP", "SUPPORT", "NOTE_DEMO", "GRID_DEMO", "LESSON_DEMO", "TABLE_DEMO", "FONDANT_DEMO", "SOFTWARE_DEMO", "SPEED_DEMO", "CHARACTER_DEMO", "MODE_DEMO", "FONT_MANAGER_DEMO", "COORDINATE_DEMO", "MACHINE_DEMO", "isRoot", "", "()Z", "isEditor", "isOperationDemo", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class Route {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ Route[] $VALUES;
    private final String title;
    public static final Route HOME = new Route("HOME", 0, "创作");
    public static final Route MACHINE = new Route("MACHINE", 1, "机器");
    public static final Route TASKS = new Route("TASKS", 2, "任务记录");
    public static final Route DEVICES = new Route("DEVICES", 3, "设置");
    public static final Route ACCOUNT = new Route("ACCOUNT", 4, "我的");
    public static final Route NOTE = new Route("NOTE", 5, "笔记");
    public static final Route GRID = new Route("GRID", 6, "格子");
    public static final Route LESSON = new Route("LESSON", 7, "教案");
    public static final Route TABLE = new Route("TABLE", 8, "表格");
    public static final Route FONDANT = new Route("FONDANT", 9, "翻糖雕刻");
    public static final Route DEVICE_DETAIL = new Route("DEVICE_DETAIL", 10, "连接设备");
    public static final Route SOFTWARE = new Route("SOFTWARE", 11, "软件设置");
    public static final Route SPEED = new Route("SPEED", 12, "速度设置");
    public static final Route BOARD = new Route("BOARD", 13, "主板参数设置");
    public static final Route MODE = new Route("MODE", 14, "模式设置");
    public static final Route COORDINATES = new Route("COORDINATES", 15, "坐标系");
    public static final Route CHARACTER = new Route("CHARACTER", 16, "字符设置");
    public static final Route FONTS = new Route("FONTS", 17, "字体管理");
    public static final Route RUN = new Route("RUN", 18, "正在书写");
    public static final Route COMPLETE = new Route("COMPLETE", 19, "任务完成");
    public static final Route MEMBERSHIP = new Route("MEMBERSHIP", 20, "会员中心");
    public static final Route LOGIN = new Route("LOGIN", 21, "登录与注册");
    public static final Route LANGUAGE = new Route("LANGUAGE", 22, "语言");
    public static final Route LOGS = new Route("LOGS", 23, "任务详情与日志");
    public static final Route SESSION_LOG = new Route("SESSION_LOG", 24, "日志");
    public static final Route HELP = new Route("HELP", 25, "操作演示");
    public static final Route SUPPORT = new Route("SUPPORT", 26, "AI 客服");
    public static final Route NOTE_DEMO = new Route("NOTE_DEMO", 27, "笔记操作演示");
    public static final Route GRID_DEMO = new Route("GRID_DEMO", 28, "格子操作演示");
    public static final Route LESSON_DEMO = new Route("LESSON_DEMO", 29, "教案操作演示");
    public static final Route TABLE_DEMO = new Route("TABLE_DEMO", 30, "表格操作演示");
    public static final Route FONDANT_DEMO = new Route("FONDANT_DEMO", 31, "翻糖操作演示");
    public static final Route SOFTWARE_DEMO = new Route("SOFTWARE_DEMO", 32, "软件设置操作演示");
    public static final Route SPEED_DEMO = new Route("SPEED_DEMO", 33, "速度设置操作演示");
    public static final Route CHARACTER_DEMO = new Route("CHARACTER_DEMO", 34, "字符设置操作演示");
    public static final Route MODE_DEMO = new Route("MODE_DEMO", 35, "模式设置操作演示");
    public static final Route FONT_MANAGER_DEMO = new Route("FONT_MANAGER_DEMO", 36, "字体管理操作演示");
    public static final Route COORDINATE_DEMO = new Route("COORDINATE_DEMO", 37, "坐标系操作演示");
    public static final Route MACHINE_DEMO = new Route("MACHINE_DEMO", 38, "机器页面操作演示");

    /* compiled from: WorkbenchState.kt */
    @Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Route.values().length];
            try {
                iArr[Route.NOTE_DEMO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Route.GRID_DEMO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Route.LESSON_DEMO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Route.TABLE_DEMO.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Route.FONDANT_DEMO.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[Route.SOFTWARE_DEMO.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[Route.SPEED_DEMO.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[Route.CHARACTER_DEMO.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[Route.MODE_DEMO.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[Route.FONT_MANAGER_DEMO.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[Route.COORDINATE_DEMO.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[Route.MACHINE_DEMO.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private static final /* synthetic */ Route[] $values() {
        return new Route[]{HOME, MACHINE, TASKS, DEVICES, ACCOUNT, NOTE, GRID, LESSON, TABLE, FONDANT, DEVICE_DETAIL, SOFTWARE, SPEED, BOARD, MODE, COORDINATES, CHARACTER, FONTS, RUN, COMPLETE, MEMBERSHIP, LOGIN, LANGUAGE, LOGS, SESSION_LOG, HELP, SUPPORT, NOTE_DEMO, GRID_DEMO, LESSON_DEMO, TABLE_DEMO, FONDANT_DEMO, SOFTWARE_DEMO, SPEED_DEMO, CHARACTER_DEMO, MODE_DEMO, FONT_MANAGER_DEMO, COORDINATE_DEMO, MACHINE_DEMO};
    }

    public static EnumEntries<Route> getEntries() {
        return $ENTRIES;
    }

    public static Route valueOf(String str) {
        return (Route) Enum.valueOf(Route.class, str);
    }

    public static Route[] values() {
        return (Route[]) $VALUES.clone();
    }

    private Route(String str, int i, String str2) {
        this.title = str2;
    }

    public final String getTitle() {
        return this.title;
    }

    static {
        Route[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    public final boolean isRoot() {
        return CollectionsKt.listOf((Object[]) new Route[]{HOME, MACHINE, DEVICES, ACCOUNT}).contains(this);
    }

    public final boolean isEditor() {
        return CollectionsKt.listOf((Object[]) new Route[]{NOTE, GRID, LESSON, TABLE, FONDANT}).contains(this);
    }

    public final boolean isOperationDemo() {
        switch (WhenMappings.$EnumSwitchMapping$0[ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
                return true;
            default:
                return false;
        }
    }
}
