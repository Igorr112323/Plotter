package com.example.xie.workbench;

import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.bouncycastle.i18n.MessageBundle;

/* JADX INFO: compiled from: WorkbenchState.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b,\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010/\u001a\u0002008F¢\u0006\u0006\u001a\u0004\b/\u00101R\u0011\u00102\u001a\u0002008F¢\u0006\u0006\u001a\u0004\b2\u00101R\u0011\u00103\u001a\u0002008F¢\u0006\u0006\u001a\u0004\b3\u00101j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.¨\u00064"}, m444d2 = {"Lcom/example/xie/workbench/Route;", "", MessageBundle.TITLE_ENTRY, "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "HOME", "MACHINE", "TASKS", "DEVICES", "ACCOUNT", "NOTE", "GRID", "LESSON", "TABLE", "FONDANT", "DEVICE_DETAIL", "SOFTWARE", "SPEED", "BOARD", "MODE", "COORDINATES", "CHARACTER", "FONTS", "RUN", "COMPLETE", "MEMBERSHIP", "LOGIN", "LANGUAGE", "LOGS", "SESSION_LOG", "HELP", "SUPPORT", "NOTE_DEMO", "GRID_DEMO", "LESSON_DEMO", "TABLE_DEMO", "FONDANT_DEMO", "SOFTWARE_DEMO", "SPEED_DEMO", "CHARACTER_DEMO", "MODE_DEMO", "FONT_MANAGER_DEMO", "COORDINATE_DEMO", "MACHINE_DEMO", "isRoot", "", "()Z", "isEditor", "isOperationDemo", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public enum Route {
    HOME("创作"),
    MACHINE("机器"),
    TASKS("任务记录"),
    DEVICES("设置"),
    ACCOUNT("我的"),
    NOTE("笔记"),
    GRID("格子"),
    LESSON("教案"),
    TABLE("表格"),
    FONDANT("翻糖雕刻"),
    DEVICE_DETAIL("连接设备"),
    SOFTWARE("软件设置"),
    SPEED("速度设置"),
    BOARD("主板参数设置"),
    MODE("模式设置"),
    COORDINATES("坐标系"),
    CHARACTER("字符设置"),
    FONTS("字体管理"),
    RUN("正在书写"),
    COMPLETE("任务完成"),
    MEMBERSHIP("会员中心"),
    LOGIN("登录与注册"),
    LANGUAGE("语言"),
    LOGS("任务详情与日志"),
    SESSION_LOG("日志"),
    HELP("操作演示"),
    SUPPORT("AI 客服"),
    NOTE_DEMO("笔记操作演示"),
    GRID_DEMO("格子操作演示"),
    LESSON_DEMO("教案操作演示"),
    TABLE_DEMO("表格操作演示"),
    FONDANT_DEMO("翻糖操作演示"),
    SOFTWARE_DEMO("软件设置操作演示"),
    SPEED_DEMO("速度设置操作演示"),
    CHARACTER_DEMO("字符设置操作演示"),
    MODE_DEMO("模式设置操作演示"),
    FONT_MANAGER_DEMO("字体管理操作演示"),
    COORDINATE_DEMO("坐标系操作演示"),
    MACHINE_DEMO("机器页面操作演示");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String title;

    /* JADX INFO: compiled from: WorkbenchState.kt */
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

    public static EnumEntries<Route> getEntries() {
        return $ENTRIES;
    }

    Route(String str) {
        this.title = str;
    }

    public final String getTitle() {
        return this.title;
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
