package com.example.xie.workbench;

import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.i18n.TextBundle;

/* JADX INFO: compiled from: SessionLogBuffer.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J7\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0012HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u001b\u0010\u0011\u001a\u00020\u00128FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0013\u0010\u0014¨\u0006\""}, m444d2 = {"Lcom/example/xie/workbench/SessionLogSnapshot;", "", "revision", "", "entries", "", "Lcom/example/xie/workbench/SessionLogEntry;", "removedCharacters", "generation", "<init>", "(JLjava/util/List;JJ)V", "getRevision", "()J", "getEntries", "()Ljava/util/List;", "getRemovedCharacters", "getGeneration", TextBundle.TEXT_ENTRY, "", "getText", "()Ljava/lang/String;", "text$delegate", "Lkotlin/Lazy;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final /* data */ class SessionLogSnapshot {
    public static final int $stable = 8;
    private final List<SessionLogEntry> entries;
    private final long generation;
    private final long removedCharacters;
    private final long revision;

    /* JADX INFO: renamed from: text$delegate, reason: from kotlin metadata */
    private final Lazy text;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SessionLogSnapshot copy$default(SessionLogSnapshot sessionLogSnapshot, long j, List list, long j2, long j3, int i, Object obj) {
        if ((i & 1) != 0) {
            j = sessionLogSnapshot.revision;
        }
        long j4 = j;
        if ((i & 2) != 0) {
            list = sessionLogSnapshot.entries;
        }
        List list2 = list;
        if ((i & 4) != 0) {
            j2 = sessionLogSnapshot.removedCharacters;
        }
        long j5 = j2;
        if ((i & 8) != 0) {
            j3 = sessionLogSnapshot.generation;
        }
        return sessionLogSnapshot.copy(j4, list2, j5, j3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getRevision() {
        return this.revision;
    }

    public final List<SessionLogEntry> component2() {
        return this.entries;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getRemovedCharacters() {
        return this.removedCharacters;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getGeneration() {
        return this.generation;
    }

    public final SessionLogSnapshot copy(long revision, List<SessionLogEntry> entries, long removedCharacters, long generation) {
        Intrinsics.checkNotNullParameter(entries, "entries");
        return new SessionLogSnapshot(revision, entries, removedCharacters, generation);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SessionLogSnapshot)) {
            return false;
        }
        SessionLogSnapshot sessionLogSnapshot = (SessionLogSnapshot) other;
        return this.revision == sessionLogSnapshot.revision && Intrinsics.areEqual(this.entries, sessionLogSnapshot.entries) && this.removedCharacters == sessionLogSnapshot.removedCharacters && this.generation == sessionLogSnapshot.generation;
    }

    public int hashCode() {
        return (((((Long.hashCode(this.revision) * 31) + this.entries.hashCode()) * 31) + Long.hashCode(this.removedCharacters)) * 31) + Long.hashCode(this.generation);
    }

    public String toString() {
        return "SessionLogSnapshot(revision=" + this.revision + ", entries=" + this.entries + ", removedCharacters=" + this.removedCharacters + ", generation=" + this.generation + ")";
    }

    public SessionLogSnapshot(long j, List<SessionLogEntry> entries, long j2, long j3) {
        Intrinsics.checkNotNullParameter(entries, "entries");
        this.revision = j;
        this.entries = entries;
        this.removedCharacters = j2;
        this.generation = j3;
        this.text = LazyKt.lazy(new Function0() { // from class: com.example.xie.workbench.SessionLogSnapshot$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CollectionsKt.joinToString$default(this.f$0.entries, "\r\n", null, null, 0, null, new Function1() { // from class: com.example.xie.workbench.SessionLogSnapshot$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SessionLogSnapshot.text_delegate$lambda$1$lambda$0((SessionLogEntry) obj);
                    }
                }, 30, null);
            }
        });
    }

    public final long getRevision() {
        return this.revision;
    }

    public final List<SessionLogEntry> getEntries() {
        return this.entries;
    }

    public final long getRemovedCharacters() {
        return this.removedCharacters;
    }

    public final long getGeneration() {
        return this.generation;
    }

    static final CharSequence text_delegate$lambda$1$lambda$0(SessionLogEntry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.line();
    }

    public final String getText() {
        return (String) this.text.getValue();
    }
}
