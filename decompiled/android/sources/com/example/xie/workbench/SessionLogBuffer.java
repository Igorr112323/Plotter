package com.example.xie.workbench;

import kotlin.Metadata;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: SessionLogBuffer.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0001\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0013J\u0016\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0013J\b\u0010\u0017\u001a\u00020\u0011H\u0002J\u0006\u0010\u0018\u001a\u00020\u0011J\u0006\u0010\u0019\u001a\u00020\u000fJ\b\u0010\u001a\u001a\u00020\u0011H\u0002J\u0010\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u0006H\u0002R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001e"}, m444d2 = {"Lcom/example/xie/workbench/SessionLogBuffer;", "", "<init>", "()V", "records", "Lkotlin/collections/ArrayDeque;", "Lcom/example/xie/workbench/SessionLogEntry;", "characters", "", "sequence", "revision", "", "removed", "generation", "cached", "Lcom/example/xie/workbench/SessionLogSnapshot;", "append", "", "time", "", "category", "detail", "replaceLast", "trim", "clear", "snapshot", "changed", "boundedEntry", "entry", "Companion", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final class SessionLogBuffer {
    public static final int MAXIMUM_CHARACTERS = 200000;
    private SessionLogSnapshot cached;
    private int characters;
    private long generation;
    private final ArrayDeque<SessionLogEntry> records = new ArrayDeque<>();
    private long removed;
    private long revision;
    private int sequence;
    public static final int $stable = 8;

    public final synchronized void append(String time, String category, String detail) {
        Intrinsics.checkNotNullParameter(time, "time");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(detail, "detail");
        int i = this.sequence + 1;
        this.sequence = i;
        SessionLogEntry sessionLogEntryBoundedEntry = boundedEntry(new SessionLogEntry(i, time, category, detail));
        if (!this.records.isEmpty()) {
            this.characters += 2;
        }
        this.records.addLast(sessionLogEntryBoundedEntry);
        this.characters += sessionLogEntryBoundedEntry.line().length();
        trim();
        changed();
    }

    public final synchronized void replaceLast(String time, String detail) {
        Intrinsics.checkNotNullParameter(time, "time");
        Intrinsics.checkNotNullParameter(detail, "detail");
        SessionLogEntry sessionLogEntryRemoveLastOrNull = this.records.removeLastOrNull();
        if (sessionLogEntryRemoveLastOrNull == null) {
            return;
        }
        this.characters -= sessionLogEntryRemoveLastOrNull.line().length();
        SessionLogEntry sessionLogEntryBoundedEntry = boundedEntry(SessionLogEntry.copy$default(sessionLogEntryRemoveLastOrNull, 0, time, null, detail, 5, null));
        this.records.addLast(sessionLogEntryBoundedEntry);
        this.characters += sessionLogEntryBoundedEntry.line().length();
        trim();
        changed();
    }

    private final void trim() {
        while (this.characters > 200000 && this.records.size() > 1) {
            int length = this.records.removeFirst().line().length() + 2;
            this.characters -= length;
            this.removed += (long) length;
        }
    }

    public final synchronized void clear() {
        this.records.clear();
        this.characters = 0;
        this.removed = 0L;
        this.generation++;
        changed();
    }

    public final synchronized SessionLogSnapshot snapshot() {
        SessionLogSnapshot sessionLogSnapshot;
        sessionLogSnapshot = this.cached;
        if (sessionLogSnapshot == null) {
            SessionLogSnapshot sessionLogSnapshot2 = new SessionLogSnapshot(this.revision, CollectionsKt.toList(this.records), this.removed, this.generation);
            this.cached = sessionLogSnapshot2;
            sessionLogSnapshot = sessionLogSnapshot2;
        }
        return sessionLogSnapshot;
    }

    private final void changed() {
        this.revision++;
        this.cached = null;
    }

    private final SessionLogEntry boundedEntry(SessionLogEntry entry) {
        String strTake = StringsKt.take(entry.getCategory(), 1024);
        String strTakeLast = StringsKt.takeLast(entry.getDetail(), RangesKt.coerceAtLeast(MAXIMUM_CHARACTERS - ((entry.getTime().length() + strTake.length()) + 4), 0));
        Character chFirstOrNull = StringsKt.firstOrNull(strTakeLast);
        if (chFirstOrNull != null && Character.isLowSurrogate(chFirstOrNull.charValue())) {
            strTakeLast = StringsKt.drop(strTakeLast, 1);
        }
        return SessionLogEntry.copy$default(entry, 0, null, strTake, strTakeLast, 3, null);
    }
}
