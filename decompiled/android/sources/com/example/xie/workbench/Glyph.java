package com.example.xie.workbench;

import com.example.xie.C1825R;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: Components.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b/\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0013\b\u0002\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/j\u0002\b0j\u0002\b1¨\u00062"}, m444d2 = {"Lcom/example/xie/workbench/Glyph;", "", "resource", "", "<init>", "(Ljava/lang/String;II)V", "getResource", "()I", "ARROW_UP", "ARROW_DOWN", "ARROW_LEFT", "ARROW_RIGHT", "PEN", "PEN_TIP", "NOTE", "GRID", "CAKE", "TASKS", "DEVICE", "USER", "SETTINGS", "GAUGE", "AXES", "TYPE", "FONT", "BACK", "CHEVRON", "CHEVRON_DOWN", "SAVE", "UNDO", "REDO", "CLOSE", "INFO", "CHECK", "PLAY", "VOLUME", "VOLUME_OFF", "PAUSE", "STOP", "HOME", "SHIELD", "LOGS", "CROWN", "SEARCH", "EYE", "EYE_OFF", "HELP", "GLOBE", "MORE", "SLIDERS", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public enum Glyph {
    ARROW_UP(C1825R.drawable.lucide_arrow_up),
    ARROW_DOWN(C1825R.drawable.lucide_arrow_down),
    ARROW_LEFT(C1825R.drawable.lucide_arrow_left),
    ARROW_RIGHT(C1825R.drawable.lucide_arrow_right),
    PEN(C1825R.drawable.lucide_pen_line),
    PEN_TIP(C1825R.drawable.lucide_pencil),
    NOTE(C1825R.drawable.lucide_notebook_pen),
    GRID(C1825R.drawable.lucide_table_2),
    CAKE(C1825R.drawable.lucide_cake_slice),
    TASKS(C1825R.drawable.lucide_clipboard_list),
    DEVICE(C1825R.drawable.lucide_printer),
    USER(C1825R.drawable.lucide_user_round),
    SETTINGS(C1825R.drawable.lucide_settings),
    GAUGE(C1825R.drawable.lucide_gauge),
    AXES(C1825R.drawable.lucide_axis_3d),
    TYPE(C1825R.drawable.lucide_type),
    FONT(C1825R.drawable.lucide_case_sensitive),
    BACK(C1825R.drawable.lucide_chevron_left),
    CHEVRON(C1825R.drawable.lucide_chevron_right),
    CHEVRON_DOWN(C1825R.drawable.lucide_chevron_down),
    SAVE(C1825R.drawable.lucide_save),
    UNDO(C1825R.drawable.lucide_undo_2),
    REDO(C1825R.drawable.lucide_redo_2),
    CLOSE(C1825R.drawable.lucide_x),
    INFO(C1825R.drawable.lucide_info),
    CHECK(C1825R.drawable.lucide_check),
    PLAY(C1825R.drawable.lucide_play),
    VOLUME(C1825R.drawable.lucide_volume_2),
    VOLUME_OFF(C1825R.drawable.lucide_volume_x),
    PAUSE(C1825R.drawable.lucide_pause),
    STOP(C1825R.drawable.lucide_square),
    HOME(C1825R.drawable.lucide_house),
    SHIELD(C1825R.drawable.lucide_shield_check),
    LOGS(C1825R.drawable.lucide_logs),
    CROWN(C1825R.drawable.lucide_crown),
    SEARCH(C1825R.drawable.lucide_search),
    EYE(C1825R.drawable.lucide_eye),
    EYE_OFF(C1825R.drawable.lucide_eye_off),
    HELP(C1825R.drawable.lucide_circle_question_mark),
    GLOBE(C1825R.drawable.lucide_globe),
    MORE(C1825R.drawable.lucide_ellipsis_vertical),
    SLIDERS(C1825R.drawable.lucide_sliders_horizontal);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final int resource;

    public static EnumEntries<Glyph> getEntries() {
        return $ENTRIES;
    }

    Glyph(int i) {
        this.resource = i;
    }

    public final int getResource() {
        return this.resource;
    }
}
