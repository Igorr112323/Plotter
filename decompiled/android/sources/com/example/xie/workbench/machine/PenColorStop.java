package com.example.xie.workbench.machine;

import com.example.xie.workbench.writing.NotePenColor;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MotionPlan.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0006\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J-\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, m444d2 = {"Lcom/example/xie/workbench/machine/PenColorStop;", "", "line", "", "color", "Lcom/example/xie/workbench/writing/NotePenColor;", "work", "", "", "<init>", "(ILcom/example/xie/workbench/writing/NotePenColor;Ljava/util/List;)V", "getLine", "()I", "getColor", "()Lcom/example/xie/workbench/writing/NotePenColor;", "getWork", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final /* data */ class PenColorStop {
    public static final int $stable = 8;
    private final NotePenColor color;
    private final int line;
    private final List<Double> work;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PenColorStop copy$default(PenColorStop penColorStop, int i, NotePenColor notePenColor, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = penColorStop.line;
        }
        if ((i2 & 2) != 0) {
            notePenColor = penColorStop.color;
        }
        if ((i2 & 4) != 0) {
            list = penColorStop.work;
        }
        return penColorStop.copy(i, notePenColor, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getLine() {
        return this.line;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final NotePenColor getColor() {
        return this.color;
    }

    public final List<Double> component3() {
        return this.work;
    }

    public final PenColorStop copy(int line, NotePenColor color, List<Double> work) {
        Intrinsics.checkNotNullParameter(color, "color");
        Intrinsics.checkNotNullParameter(work, "work");
        return new PenColorStop(line, color, work);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PenColorStop)) {
            return false;
        }
        PenColorStop penColorStop = (PenColorStop) other;
        return this.line == penColorStop.line && this.color == penColorStop.color && Intrinsics.areEqual(this.work, penColorStop.work);
    }

    public int hashCode() {
        return (((Integer.hashCode(this.line) * 31) + this.color.hashCode()) * 31) + this.work.hashCode();
    }

    public String toString() {
        return "PenColorStop(line=" + this.line + ", color=" + this.color + ", work=" + this.work + ")";
    }

    public PenColorStop(int i, NotePenColor color, List<Double> work) {
        Intrinsics.checkNotNullParameter(color, "color");
        Intrinsics.checkNotNullParameter(work, "work");
        this.line = i;
        this.color = color;
        this.work = work;
    }

    public final NotePenColor getColor() {
        return this.color;
    }

    public final int getLine() {
        return this.line;
    }

    public final List<Double> getWork() {
        return this.work;
    }
}
