package com.example.xie.workbench.writing;

import kotlin.Metadata;

/* JADX INFO: compiled from: WritingEngine.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0002¨\u0006\u0004"}, m444d2 = {"withTextColor", "Lcom/example/xie/workbench/writing/PenStroke;", "style", "Lcom/example/xie/workbench/writing/NoteTextStyle;", "app"}, m445k = 2, m446mv = {2, 2, 0}, m448xi = 48)
public final class WritingEngineKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final PenStroke withTextColor(PenStroke penStroke, NoteTextStyle noteTextStyle) {
        NotePenColor color = noteTextStyle.getColor();
        if (color == null) {
            color = NotePenColor.Black;
        }
        return PenStroke.copy$default(penStroke, null, color, noteTextStyle.getInkArgb(), 0, 9, null);
    }
}
