package com.example.xie.workbench;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.bouncycastle.jcajce.util.AnnotatedPrivateKey;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: WorkbenchState.kt */
@Metadata(m443d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B!\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, m444d2 = {"Lcom/example/xie/workbench/JogDirection;", "", AnnotatedPrivateKey.LABEL, "", "dx", "", "dy", "<init>", "(Ljava/lang/String;ILjava/lang/String;II)V", "getLabel", "()Ljava/lang/String;", "getDx", "()I", "getDy", "UP", "DOWN", "LEFT", "RIGHT", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class JogDirection {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ JogDirection[] $VALUES;
    private final int dx;
    private final int dy;
    private final String label;

    /* renamed from: UP */
    public static final JogDirection f231UP = new JogDirection("UP", 0, "上", 0, -1);
    public static final JogDirection DOWN = new JogDirection("DOWN", 1, "下", 0, 1);
    public static final JogDirection LEFT = new JogDirection("LEFT", 2, "左", -1, 0);
    public static final JogDirection RIGHT = new JogDirection("RIGHT", 3, "右", 1, 0);

    private static final /* synthetic */ JogDirection[] $values() {
        return new JogDirection[]{f231UP, DOWN, LEFT, RIGHT};
    }

    public static EnumEntries<JogDirection> getEntries() {
        return $ENTRIES;
    }

    public static JogDirection valueOf(String str) {
        return (JogDirection) Enum.valueOf(JogDirection.class, str);
    }

    public static JogDirection[] values() {
        return (JogDirection[]) $VALUES.clone();
    }

    private JogDirection(String str, int i, String str2, int i2, int i3) {
        this.label = str2;
        this.dx = i2;
        this.dy = i3;
    }

    public final int getDx() {
        return this.dx;
    }

    public final int getDy() {
        return this.dy;
    }

    public final String getLabel() {
        return this.label;
    }

    static {
        JogDirection[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
