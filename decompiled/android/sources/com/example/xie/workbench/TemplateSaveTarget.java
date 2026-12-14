package com.example.xie.workbench;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TemplateSaveDialog.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, m444d2 = {"Lcom/example/xie/workbench/TemplateSaveTarget;", "", "Creation", "Completed", "Lcom/example/xie/workbench/TemplateSaveTarget$Completed;", "Lcom/example/xie/workbench/TemplateSaveTarget$Creation;", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public interface TemplateSaveTarget {

    /* JADX INFO: compiled from: TemplateSaveDialog.kt */
    @Metadata(m443d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, m444d2 = {"Lcom/example/xie/workbench/TemplateSaveTarget$Creation;", "Lcom/example/xie/workbench/TemplateSaveTarget;", "mode", "Lcom/example/xie/workbench/CreationMode;", "<init>", "(Lcom/example/xie/workbench/CreationMode;)V", "getMode", "()Lcom/example/xie/workbench/CreationMode;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    public static final /* data */ class Creation implements TemplateSaveTarget {
        public static final int $stable = 0;
        private final CreationMode mode;

        public static /* synthetic */ Creation copy$default(Creation creation, CreationMode creationMode, int i, Object obj) {
            if ((i & 1) != 0) {
                creationMode = creation.mode;
            }
            return creation.copy(creationMode);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final CreationMode getMode() {
            return this.mode;
        }

        public final Creation copy(CreationMode mode) {
            Intrinsics.checkNotNullParameter(mode, "mode");
            return new Creation(mode);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Creation) && this.mode == ((Creation) other).mode;
        }

        public int hashCode() {
            return this.mode.hashCode();
        }

        public String toString() {
            return "Creation(mode=" + this.mode + ")";
        }

        public Creation(CreationMode mode) {
            Intrinsics.checkNotNullParameter(mode, "mode");
            this.mode = mode;
        }

        public final CreationMode getMode() {
            return this.mode;
        }
    }

    /* JADX INFO: compiled from: TemplateSaveDialog.kt */
    @Metadata(m443d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, m444d2 = {"Lcom/example/xie/workbench/TemplateSaveTarget$Completed;", "Lcom/example/xie/workbench/TemplateSaveTarget;", "taskId", "", "<init>", "(I)V", "getTaskId", "()I", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    public static final /* data */ class Completed implements TemplateSaveTarget {
        public static final int $stable = 0;
        private final int taskId;

        public static /* synthetic */ Completed copy$default(Completed completed, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = completed.taskId;
            }
            return completed.copy(i);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getTaskId() {
            return this.taskId;
        }

        public final Completed copy(int taskId) {
            return new Completed(taskId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Completed) && this.taskId == ((Completed) other).taskId;
        }

        public int hashCode() {
            return Integer.hashCode(this.taskId);
        }

        public String toString() {
            return "Completed(taskId=" + this.taskId + ")";
        }

        public Completed(int i) {
            this.taskId = i;
        }

        public final int getTaskId() {
            return this.taskId;
        }
    }
}
