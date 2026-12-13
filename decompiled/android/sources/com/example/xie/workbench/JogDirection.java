package com.example.xie.workbench;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.bouncycastle.jcajce.util.AnnotatedPrivateKey;

/* JADX INFO: compiled from: WorkbenchState.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B!\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, m444d2 = {"Lcom/example/xie/workbench/JogDirection;", "", AnnotatedPrivateKey.LABEL, "", "dx", "", "dy", "<init>", "(Ljava/lang/String;ILjava/lang/String;II)V", "getLabel", "()Ljava/lang/String;", "getDx", "()I", "getDy", "UP", "DOWN", "LEFT", "RIGHT", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public enum JogDirection {
    UP("上", 0, -1),
    DOWN("下", 0, 1),
    LEFT("左", -1, 0),
    RIGHT("右", 1, 0);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final int dx;
    private final int dy;
    private final String label;

    public static EnumEntries<JogDirection> getEntries() {
        return $ENTRIES;
    }

    JogDirection(String str, int i, int i2) {
        this.label = str;
        this.dx = i;
        this.dy = i2;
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
}
