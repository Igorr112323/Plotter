package com.example.xie.workbench;

import java.time.Clock;
import java.time.Instant;
import java.time.format.DateTimeFormatter;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.bouncycastle.i18n.TextBundle;
import org.bouncycastle.jcajce.util.AnnotatedPrivateKey;

/* compiled from: SessionLog.kt */
@Metadata(m443d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u0000 >2\u00020\u0001:\u0003<=>B!\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\u001d\u001a\u0004\u0018\u00010\u0006H\u0000¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010 \u001a\u00020!H\u0000¢\u0006\u0002\b\"J\r\u0010#\u001a\u00020!H\u0000¢\u0006\u0002\b$J\u0016\u0010%\u001a\u00020!2\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020'J#\u0010)\u001a\u00020!2\u0006\u0010&\u001a\u00020'2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020'0\u0005H\u0000¢\u0006\u0002\b*J*\u0010+\u001a\u00020!2\u0006\u0010&\u001a\u00020'2\u0006\u0010,\u001a\u00020'2\b\u0010-\u001a\u0004\u0018\u00010\u00012\b\u0010.\u001a\u0004\u0018\u00010\u0001J\"\u0010/\u001a\u00020'2\u001a\b\u0002\u00100\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020'010\u0011J\u000e\u00100\u001a\u0002022\u0006\u00103\u001a\u00020\u000bJ\u000e\u00104\u001a\u00020'2\u0006\u00103\u001a\u00020\u000bJ\u000e\u00105\u001a\u00020!2\u0006\u00103\u001a\u00020\u000bJ\u001e\u00106\u001a\u00020!2\u0006\u00107\u001a\u0002082\u0006\u00109\u001a\u00020'2\u0006\u0010:\u001a\u00020'J\u0010\u0010;\u001a\u00020'2\u0006\u0010.\u001a\u00020'H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\u00020\f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0015\u001a\n \u0017*\u0004\u0018\u00010\u00160\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006?"}, m444d2 = {"Lcom/example/xie/workbench/SessionLog;", "", "clock", "Ljava/time/Clock;", "nanoTime", "Lkotlin/Function0;", "", "<init>", "(Ljava/time/Clock;Lkotlin/jvm/functions/Function0;)V", "buffers", "", "Lcom/example/xie/workbench/SessionLogChannel;", "Lcom/example/xie/workbench/SessionLogBuffer;", "operations", "getOperations", "()Lcom/example/xie/workbench/SessionLogBuffer;", "entries", "", "Lcom/example/xie/workbench/SessionLogEntry;", "getEntries", "()Ljava/util/List;", "format", "Ljava/time/format/DateTimeFormatter;", "kotlin.jvm.PlatformType", "pendingChange", "Lcom/example/xie/workbench/SessionLog$PendingChange;", "capture", "Lcom/example/xie/workbench/SessionLog$Capture;", "captureCount", "activeDiagnosticSession", "activeDiagnosticSession$app", "()Ljava/lang/Long;", "startDiagnostics", "", "startDiagnostics$app", "stopDiagnostics", "stopDiagnostics$app", "record", "category", "", "detail", "recordDiagnostic", "recordDiagnostic$app", "recordChange", AnnotatedPrivateKey.LABEL, "old", "value", "export", "snapshot", "Lkotlin/Pair;", "Lcom/example/xie/workbench/SessionLogSnapshot;", "channel", TextBundle.TEXT_ENTRY, "clear", "recordWire", "outgoing", "", "message", "source", "clean", "PendingChange", "Capture", "Companion", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class SessionLog {
    private final Map<SessionLogChannel, SessionLogBuffer> buffers;
    private volatile Capture capture;
    private long captureCount;
    private final Clock clock;
    private final DateTimeFormatter format;
    private final Function0<Long> nanoTime;
    private PendingChange pendingChange;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final Regex bearer = new Regex("(?i)Bearer\\s+[^\\s,;\\\"']+");
    private static final Regex webAddress = new Regex("(?i)https?://[^\\s，；。)）<>\\\"']+");
    private static final Regex networkAddress = new Regex("(?i)(?<![\\w.])(?:[0-9a-f]{2}:){5}[0-9a-f]{2}(?![\\w:])|(?<![\\w.])(?:\\d{1,3}\\.){3}\\d{1,3}(?::\\d{1,5})?(?![\\w.])");
    private static final Regex credentials = new Regex("(?i)(password|passwd|token|authorization|密码|授权密钥)([\\\"']?\\s*[:=：]\\s*[\\\"']?)([^\\s,;，；\\\"']+)");

    /* JADX WARN: Multi-variable type inference failed */
    public SessionLog() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public SessionLog(Clock clock, Function0<Long> nanoTime) {
        Intrinsics.checkNotNullParameter(clock, "clock");
        Intrinsics.checkNotNullParameter(nanoTime, "nanoTime");
        this.clock = clock;
        this.nanoTime = nanoTime;
        EnumEntries<SessionLogChannel> entries = SessionLogChannel.getEntries();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(entries, 10)), 16));
        for (Object obj : entries) {
            linkedHashMap.put(obj, new SessionLogBuffer());
        }
        this.buffers = linkedHashMap;
        this.format = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss.SSS").withZone(this.clock.getZone());
        record("软件", "打开软件，开始本次日志");
    }

    /* compiled from: SessionLog.kt */
    @Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    /* renamed from: com.example.xie.workbench.SessionLog$1 */
    static final /* synthetic */ class C12201 extends FunctionReferenceImpl implements Function0<Long> {
        public static final C12201 INSTANCE = new C12201();

        C12201() {
            super(0, System.class, "nanoTime", "nanoTime()J", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Long invoke() {
            return Long.valueOf(System.nanoTime());
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public /* synthetic */ SessionLog(java.time.Clock r1, com.example.xie.workbench.SessionLog.C12201 r2, int r3, kotlin.jvm.internal.DefaultConstructorMarker r4) {
        /*
            r0 = this;
            r4 = r3 & 1
            if (r4 == 0) goto Le
            java.time.Clock r1 = java.time.Clock.systemDefaultZone()
            java.lang.String r4 = "systemDefaultZone(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r4)
        Le:
            r3 = r3 & 2
            if (r3 == 0) goto L16
            com.example.xie.workbench.SessionLog$1 r2 = com.example.xie.workbench.SessionLog.C12201.INSTANCE
            kotlin.jvm.functions.Function0 r2 = (kotlin.jvm.functions.Function0) r2
        L16:
            r0.<init>(r1, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.SessionLog.<init>(java.time.Clock, kotlin.jvm.functions.Function0, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }

    private final SessionLogBuffer getOperations() {
        return (SessionLogBuffer) MapsKt.getValue(this.buffers, SessionLogChannel.OPERATIONS);
    }

    public final List<SessionLogEntry> getEntries() {
        return getOperations().snapshot().getEntries();
    }

    /* compiled from: SessionLog.kt */
    @Metadata(m443d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0007HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, m444d2 = {"Lcom/example/xie/workbench/SessionLog$PendingChange;", "", "category", "", AnnotatedPrivateKey.LABEL, "original", "time", "Ljava/time/Instant;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/time/Instant;)V", "getCategory", "()Ljava/lang/String;", "getLabel", "getOriginal", "getTime", "()Ljava/time/Instant;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    private static final /* data */ class PendingChange {
        private final String category;
        private final String label;
        private final String original;
        private final Instant time;

        public static /* synthetic */ PendingChange copy$default(PendingChange pendingChange, String str, String str2, String str3, Instant instant, int i, Object obj) {
            if ((i & 1) != 0) {
                str = pendingChange.category;
            }
            if ((i & 2) != 0) {
                str2 = pendingChange.label;
            }
            if ((i & 4) != 0) {
                str3 = pendingChange.original;
            }
            if ((i & 8) != 0) {
                instant = pendingChange.time;
            }
            return pendingChange.copy(str, str2, str3, instant);
        }

        /* renamed from: component1, reason: from getter */
        public final String getCategory() {
            return this.category;
        }

        /* renamed from: component2, reason: from getter */
        public final String getLabel() {
            return this.label;
        }

        /* renamed from: component3, reason: from getter */
        public final String getOriginal() {
            return this.original;
        }

        /* renamed from: component4, reason: from getter */
        public final Instant getTime() {
            return this.time;
        }

        public final PendingChange copy(String category, String label, String original, Instant time) {
            Intrinsics.checkNotNullParameter(category, "category");
            Intrinsics.checkNotNullParameter(label, "label");
            Intrinsics.checkNotNullParameter(original, "original");
            Intrinsics.checkNotNullParameter(time, "time");
            return new PendingChange(category, label, original, time);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PendingChange)) {
                return false;
            }
            PendingChange pendingChange = (PendingChange) other;
            return Intrinsics.areEqual(this.category, pendingChange.category) && Intrinsics.areEqual(this.label, pendingChange.label) && Intrinsics.areEqual(this.original, pendingChange.original) && Intrinsics.areEqual(this.time, pendingChange.time);
        }

        public int hashCode() {
            return (((((this.category.hashCode() * 31) + this.label.hashCode()) * 31) + this.original.hashCode()) * 31) + this.time.hashCode();
        }

        public String toString() {
            return "PendingChange(category=" + this.category + ", label=" + this.label + ", original=" + this.original + ", time=" + this.time + ")";
        }

        public PendingChange(String category, String label, String original, Instant time) {
            Intrinsics.checkNotNullParameter(category, "category");
            Intrinsics.checkNotNullParameter(label, "label");
            Intrinsics.checkNotNullParameter(original, "original");
            Intrinsics.checkNotNullParameter(time, "time");
            this.category = category;
            this.label = label;
            this.original = original;
            this.time = time;
        }

        public final String getCategory() {
            return this.category;
        }

        public final String getLabel() {
            return this.label;
        }

        public final String getOriginal() {
            return this.original;
        }

        public final Instant getTime() {
            return this.time;
        }
    }

    /* compiled from: SessionLog.kt */
    @Metadata(m443d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, m444d2 = {"Lcom/example/xie/workbench/SessionLog$Capture;", "", "id", "", "deadline", "<init>", "(JJ)V", "getId", "()J", "getDeadline", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    private static final /* data */ class Capture {
        private final long deadline;
        private final long id;

        public static /* synthetic */ Capture copy$default(Capture capture, long j, long j2, int i, Object obj) {
            if ((i & 1) != 0) {
                j = capture.id;
            }
            if ((i & 2) != 0) {
                j2 = capture.deadline;
            }
            return capture.copy(j, j2);
        }

        /* renamed from: component1, reason: from getter */
        public final long getId() {
            return this.id;
        }

        /* renamed from: component2, reason: from getter */
        public final long getDeadline() {
            return this.deadline;
        }

        public final Capture copy(long id, long deadline) {
            return new Capture(id, deadline);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Capture)) {
                return false;
            }
            Capture capture = (Capture) other;
            return this.id == capture.id && this.deadline == capture.deadline;
        }

        public int hashCode() {
            return (Long.hashCode(this.id) * 31) + Long.hashCode(this.deadline);
        }

        public String toString() {
            return "Capture(id=" + this.id + ", deadline=" + this.deadline + ")";
        }

        public Capture(long j, long j2) {
            this.id = j;
            this.deadline = j2;
        }

        public final long getDeadline() {
            return this.deadline;
        }

        public final long getId() {
            return this.id;
        }
    }

    public final Long activeDiagnosticSession$app() {
        Capture capture = this.capture;
        if (capture != null && capture.getDeadline() - this.nanoTime.invoke().longValue() > 0) {
            return Long.valueOf(capture.getId());
        }
        return null;
    }

    public final synchronized void startDiagnostics$app() {
        clear(SessionLogChannel.WRITING);
        clear(SessionLogChannel.EXCEPTIONS);
        long j = this.captureCount + 1;
        this.captureCount = j;
        this.capture = new Capture(j, this.nanoTime.invoke().longValue() + TimeUnit.MINUTES.toNanos(10L));
    }

    public final synchronized void stopDiagnostics$app() {
        this.capture = null;
    }

    public final synchronized void record(String category, String detail) {
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(detail, "detail");
        this.pendingChange = null;
        String format = this.format.format(Instant.now(this.clock));
        String clean = clean(category);
        String clean2 = clean(detail);
        SessionLogBuffer operations = getOperations();
        Intrinsics.checkNotNull(format);
        operations.append(format, clean, clean2);
    }

    public final synchronized void recordDiagnostic$app(String category, Function0<String> detail) {
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(detail, "detail");
        if (activeDiagnosticSession$app() == null) {
            return;
        }
        SessionLogBuffer sessionLogBuffer = (SessionLogBuffer) MapsKt.getValue(this.buffers, SessionLogChannel.EXCEPTIONS);
        String format = this.format.format(Instant.now(this.clock));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        sessionLogBuffer.append(format, clean(category), clean(detail.invoke()));
    }

    public final synchronized void recordChange(String category, String label, Object old, Object value) {
        String valueOf;
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(label, "label");
        if (Intrinsics.areEqual(old, value)) {
            return;
        }
        Instant now = Instant.now(this.clock);
        PendingChange pendingChange = this.pendingChange;
        boolean z = pendingChange != null && Intrinsics.areEqual(pendingChange.getCategory(), category) && Intrinsics.areEqual(pendingChange.getLabel(), label) && !now.isBefore(pendingChange.getTime()) && now.toEpochMilli() - pendingChange.getTime().toEpochMilli() <= 1500;
        if (z) {
            Intrinsics.checkNotNull(pendingChange);
            valueOf = pendingChange.getOriginal();
        } else {
            valueOf = String.valueOf(old);
        }
        String clean = clean(label + "：" + valueOf + " → " + value);
        if (z) {
            SessionLogBuffer operations = getOperations();
            String format = this.format.format(now);
            Intrinsics.checkNotNullExpressionValue(format, "format(...)");
            operations.replaceLast(format, clean);
        } else {
            record(category, clean);
        }
        Intrinsics.checkNotNull(now);
        this.pendingChange = new PendingChange(category, label, valueOf, now);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ String export$default(SessionLog sessionLog, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = CollectionsKt.emptyList();
        }
        return sessionLog.export(list);
    }

    public final synchronized String export(List<Pair<String, String>> snapshot) {
        StringBuilder sb;
        Intrinsics.checkNotNullParameter(snapshot, "snapshot");
        sb = new StringBuilder();
        sb.append("金干书写 · 本次运行日志").append('\n');
        List<SessionLogEntry> entries = getEntries();
        sb.append("时区：" + this.clock.getZone() + "；共 " + entries.size() + " 条；时间为手机本地时间").append('\n');
        for (SessionLogEntry sessionLogEntry : entries) {
            sb.append("#" + sessionLogEntry.getNumber() + " " + sessionLogEntry.line()).append('\n');
        }
        Iterator<T> it = snapshot.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            String str = (String) pair.component1();
            String str2 = (String) pair.component2();
            sb.append("[" + clean(str) + "] " + clean(str2)).append('\n');
        }
        return sb.toString();
    }

    public final SessionLogSnapshot snapshot(SessionLogChannel channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        return ((SessionLogBuffer) MapsKt.getValue(this.buffers, channel)).snapshot();
    }

    public final String text(SessionLogChannel channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        return snapshot(channel).getText();
    }

    public final synchronized void clear(SessionLogChannel channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        if (channel == SessionLogChannel.OPERATIONS) {
            this.pendingChange = null;
        }
        ((SessionLogBuffer) MapsKt.getValue(this.buffers, channel)).clear();
    }

    public final synchronized void recordWire(boolean outgoing, String message, String source) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(source, "source");
        if (activeDiagnosticSession$app() == null) {
            return;
        }
        String str = (outgoing ? ">> " : "<< ") + message;
        SessionLogBuffer sessionLogBuffer = (SessionLogBuffer) MapsKt.getValue(this.buffers, MachineLogClassifier.INSTANCE.isException(str) ? SessionLogChannel.EXCEPTIONS : SessionLogChannel.WRITING);
        String format = this.format.format(Instant.now(this.clock));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        sessionLogBuffer.append(format, clean(source), clean(str));
    }

    private final String clean(String value) {
        return StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(INSTANCE.redact$app(value), "\r", "\\r", false, 4, (Object) null), "\n", "\\n", false, 4, (Object) null), "\t", " ", false, 4, (Object) null);
    }

    /* compiled from: SessionLog.kt */
    @Metadata(m443d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0002\b\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, m444d2 = {"Lcom/example/xie/workbench/SessionLog$Companion;", "", "<init>", "()V", "redact", "", "value", "redact$app", "bearer", "Lkotlin/text/Regex;", "webAddress", "networkAddress", "credentials", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final String redact$app(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            return SessionLog.networkAddress.replace(SessionLog.webAddress.replace(SessionLog.credentials.replace(SessionLog.bearer.replace(value, "Bearer [已隐藏]"), "$1$2[已隐藏]"), "[地址已隐藏]"), "[地址已隐藏]");
        }
    }
}
