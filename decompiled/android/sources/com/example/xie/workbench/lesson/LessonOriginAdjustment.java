package com.example.xie.workbench.lesson;

import com.example.xie.workbench.writing.PenPoint;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LessonDocument.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m444d2 = {"Lcom/example/xie/workbench/lesson/LessonOriginAdjustment;", "", "corner", "", "offset", "Lcom/example/xie/workbench/writing/PenPoint;", "<init>", "(Ljava/lang/String;Lcom/example/xie/workbench/writing/PenPoint;)V", "getCorner", "()Ljava/lang/String;", "getOffset", "()Lcom/example/xie/workbench/writing/PenPoint;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final /* data */ class LessonOriginAdjustment {
    public static final int $stable = 0;
    private final String corner;
    private final PenPoint offset;

    public static /* synthetic */ LessonOriginAdjustment copy$default(LessonOriginAdjustment lessonOriginAdjustment, String str, PenPoint penPoint, int i, Object obj) {
        if ((i & 1) != 0) {
            str = lessonOriginAdjustment.corner;
        }
        if ((i & 2) != 0) {
            penPoint = lessonOriginAdjustment.offset;
        }
        return lessonOriginAdjustment.copy(str, penPoint);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCorner() {
        return this.corner;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final PenPoint getOffset() {
        return this.offset;
    }

    public final LessonOriginAdjustment copy(String corner, PenPoint offset) {
        Intrinsics.checkNotNullParameter(corner, "corner");
        Intrinsics.checkNotNullParameter(offset, "offset");
        return new LessonOriginAdjustment(corner, offset);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LessonOriginAdjustment)) {
            return false;
        }
        LessonOriginAdjustment lessonOriginAdjustment = (LessonOriginAdjustment) other;
        return Intrinsics.areEqual(this.corner, lessonOriginAdjustment.corner) && Intrinsics.areEqual(this.offset, lessonOriginAdjustment.offset);
    }

    public int hashCode() {
        return (this.corner.hashCode() * 31) + this.offset.hashCode();
    }

    public String toString() {
        return "LessonOriginAdjustment(corner=" + this.corner + ", offset=" + this.offset + ")";
    }

    public LessonOriginAdjustment(String corner, PenPoint offset) {
        Intrinsics.checkNotNullParameter(corner, "corner");
        Intrinsics.checkNotNullParameter(offset, "offset");
        this.corner = corner;
        this.offset = offset;
    }

    public final String getCorner() {
        return this.corner;
    }

    public final PenPoint getOffset() {
        return this.offset;
    }
}
