package com.example.xie.workbench.fonts;

import androidx.compose.runtime.MutableLongState;
import androidx.compose.runtime.SnapshotLongStateKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: AiGenerationVisuals.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0001\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0005J\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014J\u000e\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014R+\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00058B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u0017"}, m444d2 = {"Lcom/example/xie/workbench/fonts/AiGenerationVisualState;", "", "<init>", "()V", "<set-?>", "", "elapsedNanos", "getElapsedNanos", "()J", "setElapsedNanos", "(J)V", "elapsedNanos$delegate", "Landroidx/compose/runtime/MutableLongState;", "reset", "", "advance", "nanos", "phase", "", "styleCount", "", "fill", "Companion", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final class AiGenerationVisualState {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: elapsedNanos$delegate, reason: from kotlin metadata */
    private final MutableLongState elapsedNanos = SnapshotLongStateKt.mutableLongStateOf(0);

    private final long getElapsedNanos() {
        return this.elapsedNanos.getLongValue();
    }

    private final void setElapsedNanos(long j) {
        this.elapsedNanos.setLongValue(j);
    }

    public final void reset() {
        setElapsedNanos(0L);
    }

    public final void advance(long nanos) {
        if (nanos > 0) {
            setElapsedNanos(getElapsedNanos() + nanos);
        }
    }

    public final float phase(int styleCount) {
        double elapsedNanos = getElapsedNanos() / 1000000.0d;
        Companion companion = INSTANCE;
        return (float) ((elapsedNanos % ((double) companion.cycleMillis(styleCount))) / ((double) companion.cycleMillis(styleCount)));
    }

    public final float fill(int styleCount) {
        float fPhase = phase(styleCount);
        Companion companion = INSTANCE;
        return Math.min(1.0f, (fPhase * companion.cycleMillis(styleCount)) / (companion.cycleMillis(styleCount) - 50.0f));
    }

    /* JADX INFO: compiled from: AiGenerationVisuals.kt */
    @Metadata(m443d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005¨\u0006\u0007"}, m444d2 = {"Lcom/example/xie/workbench/fonts/AiGenerationVisualState$Companion;", "", "<init>", "()V", "cycleMillis", "", "styleCount", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final int cycleMillis(int styleCount) {
            if (styleCount == 1) {
                return 15000;
            }
            if (styleCount == 5) {
                return 40000;
            }
            throw new IllegalStateException("Unsupported generation style count".toString());
        }
    }
}
