package com.example.xie.workbench;

import com.example.xie.C1129R;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: Components.kt */
@Metadata(m443d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b/\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0013\b\u0002\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/j\u0002\b0j\u0002\b1¨\u00062"}, m444d2 = {"Lcom/example/xie/workbench/Glyph;", "", "resource", "", "<init>", "(Ljava/lang/String;II)V", "getResource", "()I", "ARROW_UP", "ARROW_DOWN", "ARROW_LEFT", "ARROW_RIGHT", "PEN", "PEN_TIP", "NOTE", "GRID", "CAKE", "TASKS", "DEVICE", "USER", "SETTINGS", "GAUGE", "AXES", "TYPE", "FONT", "BACK", "CHEVRON", "CHEVRON_DOWN", "SAVE", "UNDO", "REDO", "CLOSE", "INFO", "CHECK", "PLAY", "VOLUME", "VOLUME_OFF", "PAUSE", "STOP", "HOME", "SHIELD", "LOGS", "CROWN", "SEARCH", "EYE", "EYE_OFF", "HELP", "GLOBE", "MORE", "SLIDERS", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class Glyph {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ Glyph[] $VALUES;
    private final int resource;
    public static final Glyph ARROW_UP = new Glyph("ARROW_UP", 0, C1129R.drawable.lucide_arrow_up);
    public static final Glyph ARROW_DOWN = new Glyph("ARROW_DOWN", 1, C1129R.drawable.lucide_arrow_down);
    public static final Glyph ARROW_LEFT = new Glyph("ARROW_LEFT", 2, C1129R.drawable.lucide_arrow_left);
    public static final Glyph ARROW_RIGHT = new Glyph("ARROW_RIGHT", 3, C1129R.drawable.lucide_arrow_right);
    public static final Glyph PEN = new Glyph("PEN", 4, C1129R.drawable.lucide_pen_line);
    public static final Glyph PEN_TIP = new Glyph("PEN_TIP", 5, C1129R.drawable.lucide_pencil);
    public static final Glyph NOTE = new Glyph("NOTE", 6, C1129R.drawable.lucide_notebook_pen);
    public static final Glyph GRID = new Glyph("GRID", 7, C1129R.drawable.lucide_table_2);
    public static final Glyph CAKE = new Glyph("CAKE", 8, C1129R.drawable.lucide_cake_slice);
    public static final Glyph TASKS = new Glyph("TASKS", 9, C1129R.drawable.lucide_clipboard_list);
    public static final Glyph DEVICE = new Glyph("DEVICE", 10, C1129R.drawable.lucide_printer);
    public static final Glyph USER = new Glyph("USER", 11, C1129R.drawable.lucide_user_round);
    public static final Glyph SETTINGS = new Glyph("SETTINGS", 12, C1129R.drawable.lucide_settings);
    public static final Glyph GAUGE = new Glyph("GAUGE", 13, C1129R.drawable.lucide_gauge);
    public static final Glyph AXES = new Glyph("AXES", 14, C1129R.drawable.lucide_axis_3d);
    public static final Glyph TYPE = new Glyph("TYPE", 15, C1129R.drawable.lucide_type);
    public static final Glyph FONT = new Glyph("FONT", 16, C1129R.drawable.lucide_case_sensitive);
    public static final Glyph BACK = new Glyph("BACK", 17, C1129R.drawable.lucide_chevron_left);
    public static final Glyph CHEVRON = new Glyph("CHEVRON", 18, C1129R.drawable.lucide_chevron_right);
    public static final Glyph CHEVRON_DOWN = new Glyph("CHEVRON_DOWN", 19, C1129R.drawable.lucide_chevron_down);
    public static final Glyph SAVE = new Glyph("SAVE", 20, C1129R.drawable.lucide_save);
    public static final Glyph UNDO = new Glyph("UNDO", 21, C1129R.drawable.lucide_undo_2);
    public static final Glyph REDO = new Glyph("REDO", 22, C1129R.drawable.lucide_redo_2);
    public static final Glyph CLOSE = new Glyph("CLOSE", 23, C1129R.drawable.lucide_x);
    public static final Glyph INFO = new Glyph("INFO", 24, C1129R.drawable.lucide_info);
    public static final Glyph CHECK = new Glyph("CHECK", 25, C1129R.drawable.lucide_check);
    public static final Glyph PLAY = new Glyph("PLAY", 26, C1129R.drawable.lucide_play);
    public static final Glyph VOLUME = new Glyph("VOLUME", 27, C1129R.drawable.lucide_volume_2);
    public static final Glyph VOLUME_OFF = new Glyph("VOLUME_OFF", 28, C1129R.drawable.lucide_volume_x);
    public static final Glyph PAUSE = new Glyph("PAUSE", 29, C1129R.drawable.lucide_pause);
    public static final Glyph STOP = new Glyph("STOP", 30, C1129R.drawable.lucide_square);
    public static final Glyph HOME = new Glyph("HOME", 31, C1129R.drawable.lucide_house);
    public static final Glyph SHIELD = new Glyph("SHIELD", 32, C1129R.drawable.lucide_shield_check);
    public static final Glyph LOGS = new Glyph("LOGS", 33, C1129R.drawable.lucide_logs);
    public static final Glyph CROWN = new Glyph("CROWN", 34, C1129R.drawable.lucide_crown);
    public static final Glyph SEARCH = new Glyph("SEARCH", 35, C1129R.drawable.lucide_search);
    public static final Glyph EYE = new Glyph("EYE", 36, C1129R.drawable.lucide_eye);
    public static final Glyph EYE_OFF = new Glyph("EYE_OFF", 37, C1129R.drawable.lucide_eye_off);
    public static final Glyph HELP = new Glyph("HELP", 38, C1129R.drawable.lucide_circle_question_mark);
    public static final Glyph GLOBE = new Glyph("GLOBE", 39, C1129R.drawable.lucide_globe);
    public static final Glyph MORE = new Glyph("MORE", 40, C1129R.drawable.lucide_ellipsis_vertical);
    public static final Glyph SLIDERS = new Glyph("SLIDERS", 41, C1129R.drawable.lucide_sliders_horizontal);

    private static final /* synthetic */ Glyph[] $values() {
        return new Glyph[]{ARROW_UP, ARROW_DOWN, ARROW_LEFT, ARROW_RIGHT, PEN, PEN_TIP, NOTE, GRID, CAKE, TASKS, DEVICE, USER, SETTINGS, GAUGE, AXES, TYPE, FONT, BACK, CHEVRON, CHEVRON_DOWN, SAVE, UNDO, REDO, CLOSE, INFO, CHECK, PLAY, VOLUME, VOLUME_OFF, PAUSE, STOP, HOME, SHIELD, LOGS, CROWN, SEARCH, EYE, EYE_OFF, HELP, GLOBE, MORE, SLIDERS};
    }

    public static EnumEntries<Glyph> getEntries() {
        return $ENTRIES;
    }

    public static Glyph valueOf(String str) {
        return (Glyph) Enum.valueOf(Glyph.class, str);
    }

    public static Glyph[] values() {
        return (Glyph[]) $VALUES.clone();
    }

    private Glyph(String str, int i, int i2) {
        this.resource = i2;
    }

    public final int getResource() {
        return this.resource;
    }

    static {
        Glyph[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
