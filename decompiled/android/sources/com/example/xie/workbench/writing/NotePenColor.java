package com.example.xie.workbench.writing;

import androidx.core.internal.view.SupportMenu;
import androidx.core.view.InputDeviceCompat;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.bouncycastle.jcajce.util.AnnotatedPrivateKey;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: NoteFormatting.kt */
@Metadata(m443d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, m444d2 = {"Lcom/example/xie/workbench/writing/NotePenColor;", "", AnnotatedPrivateKey.LABEL, "", "argb", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;I)V", "getLabel", "()Ljava/lang/String;", "getArgb", "()I", "Black", "Red", "Green", "Blue", "Yellow", "Purple", "Cyan", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class NotePenColor {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ NotePenColor[] $VALUES;
    private final int argb;
    private final String label;
    public static final NotePenColor Black = new NotePenColor("Black", 0, "黑色", -14670804);
    public static final NotePenColor Red = new NotePenColor("Red", 1, "红色", SupportMenu.CATEGORY_MASK);
    public static final NotePenColor Green = new NotePenColor("Green", 2, "绿色", -16744448);
    public static final NotePenColor Blue = new NotePenColor("Blue", 3, "蓝色", -16776961);
    public static final NotePenColor Yellow = new NotePenColor("Yellow", 4, "黄色", InputDeviceCompat.SOURCE_ANY);
    public static final NotePenColor Purple = new NotePenColor("Purple", 5, "紫色", -8388480);
    public static final NotePenColor Cyan = new NotePenColor("Cyan", 6, "青色", -16711681);

    private static final /* synthetic */ NotePenColor[] $values() {
        return new NotePenColor[]{Black, Red, Green, Blue, Yellow, Purple, Cyan};
    }

    public static EnumEntries<NotePenColor> getEntries() {
        return $ENTRIES;
    }

    public static NotePenColor valueOf(String str) {
        return (NotePenColor) Enum.valueOf(NotePenColor.class, str);
    }

    public static NotePenColor[] values() {
        return (NotePenColor[]) $VALUES.clone();
    }

    private NotePenColor(String str, int i, String str2, int i2) {
        this.label = str2;
        this.argb = i2;
    }

    public final int getArgb() {
        return this.argb;
    }

    public final String getLabel() {
        return this.label;
    }

    static {
        NotePenColor[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
