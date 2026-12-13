package com.example.xie.workbench.lesson;

import kotlin.Metadata;

/* compiled from: LessonLayout.kt */
@Metadata(m443d1 = {"\u0000%\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0013\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\u008a\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J6\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001¢\u0006\u0002\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u00032\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u001c"}, m444d2 = {"com/example/xie/workbench/lesson/LessonLayout$borders$Edge", "", "horizontal", "", "position", "", "start", "end", "<init>", "(ZFFF)V", "getHorizontal", "()Z", "getPosition", "()F", "getStart", "getEnd", "component1", "component2", "component3", "component4", "copy", "(ZFFF)Lcom/example/xie/workbench/lesson/LessonLayout$borders$Edge;", "equals", "other", "hashCode", "", "toString", "", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class LessonLayout$borders$Edge {
    private final float end;
    private final boolean horizontal;
    private final float position;
    private final float start;

    public static /* synthetic */ LessonLayout$borders$Edge copy$default(LessonLayout$borders$Edge lessonLayout$borders$Edge, boolean z, float f, float f2, float f3, int i, Object obj) {
        if ((i & 1) != 0) {
            z = lessonLayout$borders$Edge.horizontal;
        }
        if ((i & 2) != 0) {
            f = lessonLayout$borders$Edge.position;
        }
        if ((i & 4) != 0) {
            f2 = lessonLayout$borders$Edge.start;
        }
        if ((i & 8) != 0) {
            f3 = lessonLayout$borders$Edge.end;
        }
        return lessonLayout$borders$Edge.copy(z, f, f2, f3);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getHorizontal() {
        return this.horizontal;
    }

    /* renamed from: component2, reason: from getter */
    public final float getPosition() {
        return this.position;
    }

    /* renamed from: component3, reason: from getter */
    public final float getStart() {
        return this.start;
    }

    /* renamed from: component4, reason: from getter */
    public final float getEnd() {
        return this.end;
    }

    public final LessonLayout$borders$Edge copy(boolean horizontal, float position, float start, float end) {
        return new LessonLayout$borders$Edge(horizontal, position, start, end);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LessonLayout$borders$Edge)) {
            return false;
        }
        LessonLayout$borders$Edge lessonLayout$borders$Edge = (LessonLayout$borders$Edge) other;
        return this.horizontal == lessonLayout$borders$Edge.horizontal && Float.compare(this.position, lessonLayout$borders$Edge.position) == 0 && Float.compare(this.start, lessonLayout$borders$Edge.start) == 0 && Float.compare(this.end, lessonLayout$borders$Edge.end) == 0;
    }

    public int hashCode() {
        return (((((Boolean.hashCode(this.horizontal) * 31) + Float.hashCode(this.position)) * 31) + Float.hashCode(this.start)) * 31) + Float.hashCode(this.end);
    }

    public String toString() {
        return "Edge(horizontal=" + this.horizontal + ", position=" + this.position + ", start=" + this.start + ", end=" + this.end + ")";
    }

    public LessonLayout$borders$Edge(boolean z, float f, float f2, float f3) {
        this.horizontal = z;
        this.position = f;
        this.start = f2;
        this.end = f3;
    }

    public final float getEnd() {
        return this.end;
    }

    public final boolean getHorizontal() {
        return this.horizontal;
    }

    public final float getPosition() {
        return this.position;
    }

    public final float getStart() {
        return this.start;
    }
}
