package com.example.xie.workbench;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import com.tom_roush.fontbox.afm.AFMParser;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: SaveFeedback.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0001\u0018\u00002\u00020\u0001:\u0001\u0013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u0010R/\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u00058@@BX\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0014"}, m444d2 = {"Lcom/example/xie/workbench/SaveFeedbackState;", "", "<init>", "()V", "<set-?>", "Lcom/example/xie/workbench/SaveFeedbackState$Notice;", "notice", "getNotice$app", "()Lcom/example/xie/workbench/SaveFeedbackState$Notice;", "setNotice", "(Lcom/example/xie/workbench/SaveFeedbackState$Notice;)V", "notice$delegate", "Landroidx/compose/runtime/MutableState;", "request", "", "begin", "Lkotlin/Function1;", "", "", AFMParser.NOTICE, "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final class SaveFeedbackState {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: notice$delegate, reason: from kotlin metadata */
    private final MutableState notice = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
    private int request;

    /* JADX INFO: compiled from: SaveFeedback.kt */
    @Metadata(m443d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, m444d2 = {"Lcom/example/xie/workbench/SaveFeedbackState$Notice;", "", "request", "", "saved", "", "<init>", "(IZ)V", "getRequest", "()I", "getSaved", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "toString", "", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    public static final /* data */ class Notice {
        public static final int $stable = 0;
        private final int request;
        private final boolean saved;

        public static /* synthetic */ Notice copy$default(Notice notice, int i, boolean z, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = notice.request;
            }
            if ((i2 & 2) != 0) {
                z = notice.saved;
            }
            return notice.copy(i, z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getRequest() {
            return this.request;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getSaved() {
            return this.saved;
        }

        public final Notice copy(int request, boolean saved) {
            return new Notice(request, saved);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Notice)) {
                return false;
            }
            Notice notice = (Notice) other;
            return this.request == notice.request && this.saved == notice.saved;
        }

        public int hashCode() {
            return (Integer.hashCode(this.request) * 31) + Boolean.hashCode(this.saved);
        }

        public String toString() {
            return "Notice(request=" + this.request + ", saved=" + this.saved + ")";
        }

        public Notice(int i, boolean z) {
            this.request = i;
            this.saved = z;
        }

        public final int getRequest() {
            return this.request;
        }

        public final boolean getSaved() {
            return this.saved;
        }
    }

    private final void setNotice(Notice notice) {
        this.notice.setValue(notice);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Notice getNotice$app() {
        return (Notice) this.notice.getValue();
    }

    public final Function1<Boolean, Unit> begin() {
        final int i = this.request + 1;
        this.request = i;
        setNotice(null);
        return new Function1() { // from class: com.example.xie.workbench.SaveFeedbackState$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SaveFeedbackState.begin$lambda$0(i, this, ((Boolean) obj).booleanValue());
            }
        };
    }

    static final Unit begin$lambda$0(int i, SaveFeedbackState saveFeedbackState, boolean z) {
        if (i == saveFeedbackState.request) {
            saveFeedbackState.setNotice(new Notice(i, z));
        }
        return Unit.INSTANCE;
    }
}
