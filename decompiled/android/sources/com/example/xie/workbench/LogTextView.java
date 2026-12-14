package com.example.xie.workbench;

import android.content.Context;
import android.widget.EditText;
import androidx.collection.SieveCacheKt;
import com.tom_roush.pdfbox.contentstream.operator.OperatorName;
import com.tom_roush.pdfbox.pdmodel.interactive.measurement.PDViewportDictionary;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: LogTextView.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001:\u0001\u0011B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\fR\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, m444d2 = {"Lcom/example/xie/workbench/LogTextView;", "Landroid/widget/EditText;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "positions", "", "Lcom/example/xie/workbench/SessionLogChannel;", "Lcom/example/xie/workbench/LogTextView$Viewport;", "channel", "snapshot", "Lcom/example/xie/workbench/SessionLogSnapshot;", "show", "", "nextChannel", "next", PDViewportDictionary.TYPE, "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final class LogTextView extends EditText {
    public static final int $stable = 8;
    private SessionLogChannel channel;
    private final Map<SessionLogChannel, Viewport> positions;
    private SessionLogSnapshot snapshot;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: LogTextView.kt */
    @Metadata(m443d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\bHÆ\u0003J\t\u0010\u0019\u001a\u00020\bHÆ\u0003JE\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001f\u001a\u00020 HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012¨\u0006!"}, m444d2 = {"Lcom/example/xie/workbench/LogTextView$Viewport;", "", "start", "", "end", "x", OperatorName.CURVE_TO_REPLICATE_FINAL_POINT, "removedCharacters", "", "generation", "<init>", "(IIIIJJ)V", "getStart", "()I", "getEnd", "getX", "getY", "getRemovedCharacters", "()J", "getGeneration", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    static final /* data */ class Viewport {
        private final int end;
        private final long generation;
        private final long removedCharacters;
        private final int start;
        private final int x;
        private final int y;

        public static /* synthetic */ Viewport copy$default(Viewport viewport, int i, int i2, int i3, int i4, long j, long j2, int i5, Object obj) {
            if ((i5 & 1) != 0) {
                i = viewport.start;
            }
            if ((i5 & 2) != 0) {
                i2 = viewport.end;
            }
            if ((i5 & 4) != 0) {
                i3 = viewport.x;
            }
            if ((i5 & 8) != 0) {
                i4 = viewport.y;
            }
            if ((i5 & 16) != 0) {
                j = viewport.removedCharacters;
            }
            if ((i5 & 32) != 0) {
                j2 = viewport.generation;
            }
            long j3 = j2;
            long j4 = j;
            return viewport.copy(i, i2, i3, i4, j4, j3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getStart() {
            return this.start;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getEnd() {
            return this.end;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getX() {
            return this.x;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getY() {
            return this.y;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final long getRemovedCharacters() {
            return this.removedCharacters;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final long getGeneration() {
            return this.generation;
        }

        public final Viewport copy(int start, int end, int x, int y, long removedCharacters, long generation) {
            return new Viewport(start, end, x, y, removedCharacters, generation);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Viewport)) {
                return false;
            }
            Viewport viewport = (Viewport) other;
            return this.start == viewport.start && this.end == viewport.end && this.x == viewport.x && this.y == viewport.y && this.removedCharacters == viewport.removedCharacters && this.generation == viewport.generation;
        }

        public int hashCode() {
            return (((((((((Integer.hashCode(this.start) * 31) + Integer.hashCode(this.end)) * 31) + Integer.hashCode(this.x)) * 31) + Integer.hashCode(this.y)) * 31) + Long.hashCode(this.removedCharacters)) * 31) + Long.hashCode(this.generation);
        }

        public String toString() {
            return "Viewport(start=" + this.start + ", end=" + this.end + ", x=" + this.x + ", y=" + this.y + ", removedCharacters=" + this.removedCharacters + ", generation=" + this.generation + ")";
        }

        public Viewport(int i, int i2, int i3, int i4, long j, long j2) {
            this.start = i;
            this.end = i2;
            this.x = i3;
            this.y = i4;
            this.removedCharacters = j;
            this.generation = j2;
        }

        public final int getEnd() {
            return this.end;
        }

        public final int getStart() {
            return this.start;
        }

        public final int getX() {
            return this.x;
        }

        public final int getY() {
            return this.y;
        }

        public final long getGeneration() {
            return this.generation;
        }

        public final long getRemovedCharacters() {
            return this.removedCharacters;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LogTextView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.positions = new LinkedHashMap();
        setBackground(null);
        int i = (int) (8.0f * getResources().getDisplayMetrics().density);
        setPadding(i, i, i, i);
        setTextSize(2, 12.0f);
        setTextIsSelectable(true);
        setKeyListener(null);
        setShowSoftInputOnFocus(false);
        setCursorVisible(false);
        setSaveEnabled(false);
        setHorizontallyScrolling(true);
        setHorizontalScrollBarEnabled(true);
        setVerticalScrollBarEnabled(true);
        setGravity(8388659);
    }

    public final void show(SessionLogChannel nextChannel, SessionLogSnapshot next) {
        int iCoerceIn;
        SessionLogChannel sessionLogChannel;
        Intrinsics.checkNotNullParameter(nextChannel, "nextChannel");
        Intrinsics.checkNotNullParameter(next, "next");
        boolean z = true;
        boolean z2 = this.channel != nextChannel;
        SessionLogSnapshot sessionLogSnapshot = this.snapshot;
        if (z2 || sessionLogSnapshot == null || sessionLogSnapshot.getRevision() != next.getRevision()) {
            final Viewport viewport = new Viewport(getSelectionStart(), getSelectionEnd(), getScrollX(), getScrollY(), sessionLogSnapshot != null ? sessionLogSnapshot.getRemovedCharacters() : 0L, sessionLogSnapshot != null ? sessionLogSnapshot.getGeneration() : 0L);
            if (z2 && (sessionLogChannel = this.channel) != null) {
                this.positions.put(sessionLogChannel, viewport);
            }
            if (z2) {
                viewport = this.positions.get(nextChannel);
            }
            boolean z3 = (viewport == null || viewport.getGeneration() == next.getGeneration()) ? false : true;
            boolean z4 = (z3 || viewport == null || viewport.getStart() == viewport.getEnd()) ? false : true;
            if (z4 || (!z2 && canScrollVertically(1))) {
                z = false;
            }
            if (z3) {
                iCoerceIn = 0;
            } else {
                iCoerceIn = (int) RangesKt.coerceIn(next.getRemovedCharacters() - (viewport != null ? viewport.getRemovedCharacters() : 0L), 0L, SieveCacheKt.NodeLinkMask);
            }
            String text = next.getText();
            setTypeface(nextChannel == SessionLogChannel.OPERATIONS ? OpenFonts.INSTANCE.getUi() : OpenFonts.INSTANCE.getMono());
            if (z2 || z3 || !StringsKt.startsWith$default(text, getText().toString(), false, 2, (Object) null)) {
                setText(text);
            } else {
                String strSubstring = text.substring(length());
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                append(strSubstring);
            }
            if (z4) {
                Intrinsics.checkNotNull(viewport);
                setSelection(RangesKt.coerceAtMost(Math.max(0, viewport.getStart() - iCoerceIn), length()), RangesKt.coerceAtMost(Math.max(0, viewport.getEnd() - iCoerceIn), length()));
                post(new Runnable() { // from class: com.example.xie.workbench.LogTextView$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        LogTextView logTextView = this.f$0;
                        LogTextView.Viewport viewport2 = viewport;
                        logTextView.scrollTo(viewport2.getX(), viewport2.getY());
                    }
                });
            } else if (z && text.length() > 0) {
                setSelection(length());
                final int x = viewport != null ? viewport.getX() : 0;
                post(new Runnable() { // from class: com.example.xie.workbench.LogTextView$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        LogTextView.show$lambda$2(this.f$0, x);
                    }
                });
            } else if (z3) {
                setSelection(0);
                scrollTo(0, 0);
            }
            this.channel = nextChannel;
            this.snapshot = next;
        }
    }

    static final void show$lambda$2(LogTextView logTextView, int i) {
        logTextView.bringPointIntoView(logTextView.length());
        logTextView.scrollTo(i, logTextView.getScrollY());
    }
}
