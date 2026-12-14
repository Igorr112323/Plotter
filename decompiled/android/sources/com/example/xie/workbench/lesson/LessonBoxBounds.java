package com.example.xie.workbench.lesson;

import com.tom_roush.pdfbox.contentstream.operator.OperatorName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: LessonTextBoxHandles.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0081\b\u0018\u0000 #2\u00020\u0001:\u0001#B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ&\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014J\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0016J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J1\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u00142\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\"HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006$"}, m444d2 = {"Lcom/example/xie/workbench/lesson/LessonBoxBounds;", "", "x", "", OperatorName.CURVE_TO_REPLICATE_FINAL_POINT, "width", "height", "<init>", "(FFFF)V", "getX", "()F", "getY", "getWidth", "getHeight", "drag", "dx", "dy", "page", "Lcom/example/xie/workbench/lesson/LessonPage;", "resize", "", "apply", "Lcom/example/xie/workbench/lesson/LessonElement;", "element", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "", "Companion", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final /* data */ class LessonBoxBounds {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final float height;
    private final float width;
    private final float x;
    private final float y;

    public static /* synthetic */ LessonBoxBounds copy$default(LessonBoxBounds lessonBoxBounds, float f, float f2, float f3, float f4, int i, Object obj) {
        if ((i & 1) != 0) {
            f = lessonBoxBounds.x;
        }
        if ((i & 2) != 0) {
            f2 = lessonBoxBounds.y;
        }
        if ((i & 4) != 0) {
            f3 = lessonBoxBounds.width;
        }
        if ((i & 8) != 0) {
            f4 = lessonBoxBounds.height;
        }
        return lessonBoxBounds.copy(f, f2, f3, f4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final float getX() {
        return this.x;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final float getY() {
        return this.y;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final float getWidth() {
        return this.width;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final float getHeight() {
        return this.height;
    }

    public final LessonBoxBounds copy(float x, float y, float width, float height) {
        return new LessonBoxBounds(x, y, width, height);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LessonBoxBounds)) {
            return false;
        }
        LessonBoxBounds lessonBoxBounds = (LessonBoxBounds) other;
        return Float.compare(this.x, lessonBoxBounds.x) == 0 && Float.compare(this.y, lessonBoxBounds.y) == 0 && Float.compare(this.width, lessonBoxBounds.width) == 0 && Float.compare(this.height, lessonBoxBounds.height) == 0;
    }

    public int hashCode() {
        return (((((Float.hashCode(this.x) * 31) + Float.hashCode(this.y)) * 31) + Float.hashCode(this.width)) * 31) + Float.hashCode(this.height);
    }

    public String toString() {
        return "LessonBoxBounds(x=" + this.x + ", y=" + this.y + ", width=" + this.width + ", height=" + this.height + ")";
    }

    public LessonBoxBounds(float f, float f2, float f3, float f4) {
        this.x = f;
        this.y = f2;
        this.width = f3;
        this.height = f4;
    }

    public final float getHeight() {
        return this.height;
    }

    public final float getWidth() {
        return this.width;
    }

    public final float getX() {
        return this.x;
    }

    public final float getY() {
        return this.y;
    }

    public final LessonBoxBounds drag(float dx, float dy, LessonPage page, boolean resize) {
        Intrinsics.checkNotNullParameter(page, "page");
        if (Math.abs(dx) <= Float.MAX_VALUE && Math.abs(dy) <= Float.MAX_VALUE) {
            if (resize) {
                float f = this.width;
                float fCoerceIn = RangesKt.coerceIn(dx + f, Math.min(5.0f, f), page.getWidth() - this.x);
                float f2 = this.height;
                return copy$default(this, 0.0f, 0.0f, fCoerceIn, RangesKt.coerceIn(dy + f2, Math.min(5.0f, f2), page.getHeight() - this.y), 3, null);
            }
            return copy$default(this, RangesKt.coerceIn(this.x + dx, 0.0f, page.getWidth() - this.width), RangesKt.coerceIn(this.y + dy, 0.0f, page.getHeight() - this.height), 0.0f, 0.0f, 12, null);
        }
        return this;
    }

    /* JADX INFO: compiled from: LessonTextBoxHandles.kt */
    @Metadata(m443d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, m444d2 = {"Lcom/example/xie/workbench/lesson/LessonBoxBounds$Companion;", "", "<init>", "()V", "of", "Lcom/example/xie/workbench/lesson/LessonBoxBounds;", "element", "Lcom/example/xie/workbench/lesson/LessonElement;", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: renamed from: of */
        public final LessonBoxBounds m288of(LessonElement element) {
            Intrinsics.checkNotNullParameter(element, "element");
            return new LessonBoxBounds(element.getX(), element.getY(), element.getWidth(), element.getHeight());
        }
    }

    public final LessonElement apply(LessonElement element) {
        Intrinsics.checkNotNullParameter(element, "element");
        return LessonElement.copy$default(element, null, this.x, this.y, this.width, this.height, 0, 0, 0, 0, 0, 0.0f, false, null, null, null, null, null, 0, 262113, null);
    }
}
