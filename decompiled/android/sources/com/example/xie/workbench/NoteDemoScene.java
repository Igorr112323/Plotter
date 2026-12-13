package com.example.xie.workbench;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: NoteOperationDemo.kt */
@Metadata(m443d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u001d\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001d¨\u0006\u001e"}, m444d2 = {"Lcom/example/xie/workbench/NoteDemoScene;", "", "<init>", "(Ljava/lang/String;I)V", "EDITOR", "INPUT", "PARAMETERS", "FONTS", "MACHINE", "MACHINE_PAGE", "CONNECTION", "CONNECTED", "CHECK", "TEMPLATE", "LAYOUT", "COLOR", "MEASURE", "CABLE", "ALIGN", "SETTINGS", "SOFTWARE_SETTINGS", "SPEED_SETTINGS", "STROKE_DYNAMICS", "CHARACTER_SETTINGS", "CHARACTER_SHEET", "COORDINATE_SETTINGS", "MODE_SETTINGS", "LESSON_SHEET", "FONDANT_SHEET", "FONT_MANAGER", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class NoteDemoScene {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ NoteDemoScene[] $VALUES;
    public static final NoteDemoScene EDITOR = new NoteDemoScene("EDITOR", 0);
    public static final NoteDemoScene INPUT = new NoteDemoScene("INPUT", 1);
    public static final NoteDemoScene PARAMETERS = new NoteDemoScene("PARAMETERS", 2);
    public static final NoteDemoScene FONTS = new NoteDemoScene("FONTS", 3);
    public static final NoteDemoScene MACHINE = new NoteDemoScene("MACHINE", 4);
    public static final NoteDemoScene MACHINE_PAGE = new NoteDemoScene("MACHINE_PAGE", 5);
    public static final NoteDemoScene CONNECTION = new NoteDemoScene("CONNECTION", 6);
    public static final NoteDemoScene CONNECTED = new NoteDemoScene("CONNECTED", 7);
    public static final NoteDemoScene CHECK = new NoteDemoScene("CHECK", 8);
    public static final NoteDemoScene TEMPLATE = new NoteDemoScene("TEMPLATE", 9);
    public static final NoteDemoScene LAYOUT = new NoteDemoScene("LAYOUT", 10);
    public static final NoteDemoScene COLOR = new NoteDemoScene("COLOR", 11);
    public static final NoteDemoScene MEASURE = new NoteDemoScene("MEASURE", 12);
    public static final NoteDemoScene CABLE = new NoteDemoScene("CABLE", 13);
    public static final NoteDemoScene ALIGN = new NoteDemoScene("ALIGN", 14);
    public static final NoteDemoScene SETTINGS = new NoteDemoScene("SETTINGS", 15);
    public static final NoteDemoScene SOFTWARE_SETTINGS = new NoteDemoScene("SOFTWARE_SETTINGS", 16);
    public static final NoteDemoScene SPEED_SETTINGS = new NoteDemoScene("SPEED_SETTINGS", 17);
    public static final NoteDemoScene STROKE_DYNAMICS = new NoteDemoScene("STROKE_DYNAMICS", 18);
    public static final NoteDemoScene CHARACTER_SETTINGS = new NoteDemoScene("CHARACTER_SETTINGS", 19);
    public static final NoteDemoScene CHARACTER_SHEET = new NoteDemoScene("CHARACTER_SHEET", 20);
    public static final NoteDemoScene COORDINATE_SETTINGS = new NoteDemoScene("COORDINATE_SETTINGS", 21);
    public static final NoteDemoScene MODE_SETTINGS = new NoteDemoScene("MODE_SETTINGS", 22);
    public static final NoteDemoScene LESSON_SHEET = new NoteDemoScene("LESSON_SHEET", 23);
    public static final NoteDemoScene FONDANT_SHEET = new NoteDemoScene("FONDANT_SHEET", 24);
    public static final NoteDemoScene FONT_MANAGER = new NoteDemoScene("FONT_MANAGER", 25);

    private static final /* synthetic */ NoteDemoScene[] $values() {
        return new NoteDemoScene[]{EDITOR, INPUT, PARAMETERS, FONTS, MACHINE, MACHINE_PAGE, CONNECTION, CONNECTED, CHECK, TEMPLATE, LAYOUT, COLOR, MEASURE, CABLE, ALIGN, SETTINGS, SOFTWARE_SETTINGS, SPEED_SETTINGS, STROKE_DYNAMICS, CHARACTER_SETTINGS, CHARACTER_SHEET, COORDINATE_SETTINGS, MODE_SETTINGS, LESSON_SHEET, FONDANT_SHEET, FONT_MANAGER};
    }

    public static EnumEntries<NoteDemoScene> getEntries() {
        return $ENTRIES;
    }

    public static NoteDemoScene valueOf(String str) {
        return (NoteDemoScene) Enum.valueOf(NoteDemoScene.class, str);
    }

    public static NoteDemoScene[] values() {
        return (NoteDemoScene[]) $VALUES.clone();
    }

    private NoteDemoScene(String str, int i) {
    }

    static {
        NoteDemoScene[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
