package com.example.xie.workbench.writing;

import androidx.core.internal.view.SupportMenu;
import androidx.core.view.InputDeviceCompat;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.bouncycastle.jcajce.util.AnnotatedPrivateKey;

/* JADX INFO: compiled from: NoteFormatting.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, m444d2 = {"Lcom/example/xie/workbench/writing/NotePenColor;", "", AnnotatedPrivateKey.LABEL, "", "argb", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;I)V", "getLabel", "()Ljava/lang/String;", "getArgb", "()I", "Black", "Red", "Green", "Blue", "Yellow", "Purple", "Cyan", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public enum NotePenColor {
    Black("黑色", -14670804),
    Red("红色", SupportMenu.CATEGORY_MASK),
    Green("绿色", -16744448),
    Blue("蓝色", -16776961),
    Yellow("黄色", InputDeviceCompat.SOURCE_ANY),
    Purple("紫色", -8388480),
    Cyan("青色", -16711681);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final int argb;
    private final String label;

    public static EnumEntries<NotePenColor> getEntries() {
        return $ENTRIES;
    }

    NotePenColor(String str, int i) {
        this.label = str;
        this.argb = i;
    }

    public final int getArgb() {
        return this.argb;
    }

    public final String getLabel() {
        return this.label;
    }
}
