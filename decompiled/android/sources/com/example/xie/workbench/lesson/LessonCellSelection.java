package com.example.xie.workbench.lesson;

import com.example.xie.workbench.CreationMode;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LessonDocument.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007HÆ\u0003J\t\u0010\u0017\u001a\u00020\tHÆ\u0003J7\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\t2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001e"}, m444d2 = {"Lcom/example/xie/workbench/lesson/LessonCellSelection;", "", "mode", "Lcom/example/xie/workbench/CreationMode;", "pageId", "", "ids", "", "wholeTable", "", "<init>", "(Lcom/example/xie/workbench/CreationMode;Ljava/lang/String;Ljava/util/Set;Z)V", "getMode", "()Lcom/example/xie/workbench/CreationMode;", "getPageId", "()Ljava/lang/String;", "getIds", "()Ljava/util/Set;", "getWholeTable", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final /* data */ class LessonCellSelection {
    public static final int $stable = 8;
    private final Set<String> ids;
    private final CreationMode mode;
    private final String pageId;
    private final boolean wholeTable;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LessonCellSelection copy$default(LessonCellSelection lessonCellSelection, CreationMode creationMode, String str, Set set, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            creationMode = lessonCellSelection.mode;
        }
        if ((i & 2) != 0) {
            str = lessonCellSelection.pageId;
        }
        if ((i & 4) != 0) {
            set = lessonCellSelection.ids;
        }
        if ((i & 8) != 0) {
            z = lessonCellSelection.wholeTable;
        }
        return lessonCellSelection.copy(creationMode, str, set, z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CreationMode getMode() {
        return this.mode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPageId() {
        return this.pageId;
    }

    public final Set<String> component3() {
        return this.ids;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getWholeTable() {
        return this.wholeTable;
    }

    public final LessonCellSelection copy(CreationMode mode, String pageId, Set<String> ids, boolean wholeTable) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(pageId, "pageId");
        Intrinsics.checkNotNullParameter(ids, "ids");
        return new LessonCellSelection(mode, pageId, ids, wholeTable);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LessonCellSelection)) {
            return false;
        }
        LessonCellSelection lessonCellSelection = (LessonCellSelection) other;
        return this.mode == lessonCellSelection.mode && Intrinsics.areEqual(this.pageId, lessonCellSelection.pageId) && Intrinsics.areEqual(this.ids, lessonCellSelection.ids) && this.wholeTable == lessonCellSelection.wholeTable;
    }

    public int hashCode() {
        return (((((this.mode.hashCode() * 31) + this.pageId.hashCode()) * 31) + this.ids.hashCode()) * 31) + Boolean.hashCode(this.wholeTable);
    }

    public String toString() {
        return "LessonCellSelection(mode=" + this.mode + ", pageId=" + this.pageId + ", ids=" + this.ids + ", wholeTable=" + this.wholeTable + ")";
    }

    public LessonCellSelection(CreationMode mode, String pageId, Set<String> ids, boolean z) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(pageId, "pageId");
        Intrinsics.checkNotNullParameter(ids, "ids");
        this.mode = mode;
        this.pageId = pageId;
        this.ids = ids;
        this.wholeTable = z;
    }

    public /* synthetic */ LessonCellSelection(CreationMode creationMode, String str, Set set, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(creationMode, str, set, (i & 8) != 0 ? false : z);
    }

    public final Set<String> getIds() {
        return this.ids;
    }

    public final CreationMode getMode() {
        return this.mode;
    }

    public final String getPageId() {
        return this.pageId;
    }

    public final boolean getWholeTable() {
        return this.wholeTable;
    }
}
