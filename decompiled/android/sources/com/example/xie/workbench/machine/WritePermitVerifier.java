package com.example.xie.workbench.machine;

import androidx.autofill.HintConstants;
import com.tom_roush.pdfbox.contentstream.operator.OperatorName;
import com.tom_roush.pdfbox.pdmodel.common.PDPageLabelRange;
import java.security.MessageDigest;
import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: WritePermitVerifier.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u0000 \u00142\u00020\u0001:\u0003\u0012\u0013\u0014B%\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tJ$\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\u000f2\u0006\u0010\u0010\u001a\u00020\u0011R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, m444d2 = {"Lcom/example/xie/workbench/machine/WritePermitVerifier;", "", "trustedFingerprints", "", "", "now", "Lkotlin/Function0;", "Ljava/time/Instant;", "<init>", "(Ljava/util/Set;Lkotlin/jvm/functions/Function0;)V", "verify", "Lcom/example/xie/workbench/machine/WritePermitVerifier$VerifiedPlan;", "response", "Lorg/json/JSONObject;", "program", "", "binding", "Lcom/example/xie/workbench/machine/WritePermitVerifier$Binding;", "Binding", "VerifiedPlan", "Companion", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final class WritePermitVerifier {
    private final Function0<Instant> now;
    private final Set<String> trustedFingerprints;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: WritePermitVerifier.kt */
    @Metadata(m443d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, m444d2 = {"Lcom/example/xie/workbench/machine/WritePermitVerifier$Binding;", "", "jobId", "", "source", HintConstants.AUTOFILL_HINT_USERNAME, "deviceKey", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getJobId", "()Ljava/lang/String;", "getSource", "getUsername", "getDeviceKey", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    public static final /* data */ class Binding {
        public static final int $stable = 0;
        private final String deviceKey;
        private final String jobId;
        private final String source;
        private final String username;

        public static /* synthetic */ Binding copy$default(Binding binding, String str, String str2, String str3, String str4, int i, Object obj) {
            if ((i & 1) != 0) {
                str = binding.jobId;
            }
            if ((i & 2) != 0) {
                str2 = binding.source;
            }
            if ((i & 4) != 0) {
                str3 = binding.username;
            }
            if ((i & 8) != 0) {
                str4 = binding.deviceKey;
            }
            return binding.copy(str, str2, str3, str4);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getJobId() {
            return this.jobId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getSource() {
            return this.source;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getUsername() {
            return this.username;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getDeviceKey() {
            return this.deviceKey;
        }

        public final Binding copy(String jobId, String source, String username, String deviceKey) {
            Intrinsics.checkNotNullParameter(jobId, "jobId");
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(username, "username");
            Intrinsics.checkNotNullParameter(deviceKey, "deviceKey");
            return new Binding(jobId, source, username, deviceKey);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Binding)) {
                return false;
            }
            Binding binding = (Binding) other;
            return Intrinsics.areEqual(this.jobId, binding.jobId) && Intrinsics.areEqual(this.source, binding.source) && Intrinsics.areEqual(this.username, binding.username) && Intrinsics.areEqual(this.deviceKey, binding.deviceKey);
        }

        public int hashCode() {
            return (((((this.jobId.hashCode() * 31) + this.source.hashCode()) * 31) + this.username.hashCode()) * 31) + this.deviceKey.hashCode();
        }

        public String toString() {
            return "Binding(jobId=" + this.jobId + ", source=" + this.source + ", username=" + this.username + ", deviceKey=" + this.deviceKey + ")";
        }

        public Binding(String jobId, String source, String username, String deviceKey) {
            Intrinsics.checkNotNullParameter(jobId, "jobId");
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(username, "username");
            Intrinsics.checkNotNullParameter(deviceKey, "deviceKey");
            this.jobId = jobId;
            this.source = source;
            this.username = username;
            this.deviceKey = deviceKey;
        }

        public final String getDeviceKey() {
            return this.deviceKey;
        }

        public final String getJobId() {
            return this.jobId;
        }

        public final String getSource() {
            return this.source;
        }

        public final String getUsername() {
            return this.username;
        }
    }

    public WritePermitVerifier(Set<String> trustedFingerprints, Function0<Instant> now) {
        Intrinsics.checkNotNullParameter(trustedFingerprints, "trustedFingerprints");
        Intrinsics.checkNotNullParameter(now, "now");
        this.trustedFingerprints = trustedFingerprints;
        this.now = now;
    }

    public /* synthetic */ WritePermitVerifier(Set set, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(set, (i & 2) != 0 ? new Function0() { // from class: com.example.xie.workbench.machine.WritePermitVerifier$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Instant.now();
            }
        } : function0);
    }

    /* JADX INFO: compiled from: WritePermitVerifier.kt */
    @Metadata(m443d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\t\n\u0002\b\n\b\u0007\u0018\u0000 -2\u00020\u0001:\u0001-Bi\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\u0006\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\b\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\b0\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u0006\u0010(\u001a\u00020\u000fJ\u0006\u0010)\u001a\u00020\u000fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\t\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\n\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0018R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\b0\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010!\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\"\u0010 R\u000e\u0010#\u001a\u00020$X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020$X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010&\u001a\u0004\u0018\u00010$X\u0082\u0004¢\u0006\u0004\n\u0002\u0010'R\u0017\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,¨\u0006."}, m444d2 = {"Lcom/example/xie/workbench/machine/WritePermitVerifier$VerifiedPlan;", "", "binding", "Lcom/example/xie/workbench/machine/WritePermitVerifier$Binding;", "program", "", "", "expiresAt", "Ljava/time/Instant;", "programSha256", "permitId", "startBefore", "taskProof", "Lcom/example/xie/workbench/machine/WriteTaskProof;", "dispatchAuthorized", "", "verifiedAt", "clock", "Lkotlin/Function0;", "<init>", "(Lcom/example/xie/workbench/machine/WritePermitVerifier$Binding;Ljava/util/List;Ljava/time/Instant;Ljava/lang/String;Ljava/lang/String;Ljava/time/Instant;Lcom/example/xie/workbench/machine/WriteTaskProof;ZLjava/time/Instant;Lkotlin/jvm/functions/Function0;)V", "getBinding", "()Lcom/example/xie/workbench/machine/WritePermitVerifier$Binding;", "getExpiresAt", "()Ljava/time/Instant;", "getProgramSha256", "()Ljava/lang/String;", "getPermitId", "getStartBefore", "getTaskProof", "()Lcom/example/xie/workbench/machine/WriteTaskProof;", "getDispatchAuthorized", "()Z", "pageScoped", "getPageScoped", "verifiedNanos", "", "remainingNanos", "startNanos", "Ljava/lang/Long;", "executionValid", "startValid", "lines", "getLines", "()Ljava/util/List;", "Companion", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    public static final class VerifiedPlan {
        private final Binding binding;
        private final Function0<Instant> clock;
        private final boolean dispatchAuthorized;
        private final Instant expiresAt;
        private final List<String> lines;
        private final String permitId;
        private final String programSha256;
        private final long remainingNanos;
        private final Instant startBefore;
        private final Long startNanos;
        private final WriteTaskProof taskProof;
        private final long verifiedNanos;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int $stable = 8;

        public /* synthetic */ VerifiedPlan(Binding binding, List list, Instant instant, String str, String str2, Instant instant2, WriteTaskProof writeTaskProof, boolean z, Instant instant3, Function0 function0, DefaultConstructorMarker defaultConstructorMarker) {
            this(binding, list, instant, str, str2, instant2, writeTaskProof, z, instant3, function0);
        }

        private VerifiedPlan(Binding binding, List<String> list, Instant instant, String str, String str2, Instant instant2, WriteTaskProof writeTaskProof, boolean z, Instant instant3, Function0<Instant> function0) {
            this.binding = binding;
            this.expiresAt = instant;
            this.programSha256 = str;
            this.permitId = str2;
            this.startBefore = instant2;
            this.taskProof = writeTaskProof;
            this.dispatchAuthorized = z;
            this.clock = function0;
            this.verifiedNanos = System.nanoTime();
            Instant instant4 = instant3;
            this.remainingNanos = RangesKt.coerceAtLeast(Duration.between(instant4, instant).toNanos(), 0L);
            this.startNanos = instant2 != null ? Long.valueOf(RangesKt.coerceAtLeast(Duration.between(instant4, instant2).toNanos(), 0L)) : null;
            List<String> listUnmodifiableList = Collections.unmodifiableList(new ArrayList(list));
            Intrinsics.checkNotNullExpressionValue(listUnmodifiableList, "unmodifiableList(...)");
            this.lines = listUnmodifiableList;
        }

        public final Binding getBinding() {
            return this.binding;
        }

        public final Instant getExpiresAt() {
            return this.expiresAt;
        }

        public final String getPermitId() {
            return this.permitId;
        }

        public final String getProgramSha256() {
            return this.programSha256;
        }

        public final Instant getStartBefore() {
            return this.startBefore;
        }

        public final boolean getDispatchAuthorized() {
            return this.dispatchAuthorized;
        }

        public final WriteTaskProof getTaskProof() {
            return this.taskProof;
        }

        public final boolean getPageScoped() {
            return this.startBefore != null;
        }

        public final boolean executionValid() {
            return this.clock.invoke().compareTo(this.expiresAt) < 0 && System.nanoTime() - this.verifiedNanos < this.remainingNanos;
        }

        public final boolean startValid() {
            if (!executionValid()) {
                return false;
            }
            if (this.startBefore == null) {
                return true;
            }
            if (this.clock.invoke().compareTo(this.startBefore) >= 0) {
                return false;
            }
            long jNanoTime = System.nanoTime() - this.verifiedNanos;
            Long l = this.startNanos;
            Intrinsics.checkNotNull(l);
            return jNanoTime < l.longValue();
        }

        /* JADX INFO: compiled from: WritePermitVerifier.kt */
        @Metadata(m443d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JO\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000b\u001a\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u0012H\u0000¢\u0006\u0002\b\u0013¨\u0006\u0014"}, m444d2 = {"Lcom/example/xie/workbench/machine/WritePermitVerifier$VerifiedPlan$Companion;", "", "<init>", "()V", "verify", "Lcom/example/xie/workbench/machine/WritePermitVerifier$VerifiedPlan;", "response", "Lorg/json/JSONObject;", "program", "", "", "binding", "Lcom/example/xie/workbench/machine/WritePermitVerifier$Binding;", "trusted", "", "now", "Ljava/time/Instant;", "clock", "Lkotlin/Function0;", "verify$app", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            /* JADX WARN: Code duplicated, block: B:111:0x0354  */
            /* JADX WARN: Code restructure failed: missing block: B:94:0x02fb, code lost:
            
                if (r6.compareTo(r9.plusSeconds(120)) <= 0) goto L106;
             */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final com.example.xie.workbench.machine.WritePermitVerifier.VerifiedPlan verify$app(org.json.JSONObject r21, java.util.List<java.lang.String> r22, com.example.xie.workbench.machine.WritePermitVerifier.Binding r23, java.util.Set<java.lang.String> r24, java.time.Instant r25, kotlin.jvm.functions.Function0<java.time.Instant> r26) throws org.json.JSONException, java.security.spec.InvalidKeySpecException, java.security.NoSuchAlgorithmException, java.security.SignatureException, java.security.InvalidKeyException {
                /*
                    Method dump skipped, instruction units count: 1106
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.WritePermitVerifier.VerifiedPlan.Companion.verify$app(org.json.JSONObject, java.util.List, com.example.xie.workbench.machine.WritePermitVerifier$Binding, java.util.Set, java.time.Instant, kotlin.jvm.functions.Function0):com.example.xie.workbench.machine.WritePermitVerifier$VerifiedPlan");
            }
        }

        public final List<String> getLines() {
            return this.lines;
        }
    }

    public final VerifiedPlan verify(JSONObject response, List<String> program, Binding binding) {
        int length;
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(program, "program");
        Intrinsics.checkNotNullParameter(binding, "binding");
        if (StringsKt.isBlank(binding.getJobId()) || 2 > (length = binding.getSource().length()) || length >= 41 || StringsKt.isBlank(binding.getUsername()) || StringsKt.isBlank(binding.getDeviceKey())) {
            throw new IllegalArgumentException("授权绑定信息不完整".toString());
        }
        return VerifiedPlan.INSTANCE.verify$app(response, CollectionsKt.toList(program), binding, this.trustedFingerprints, this.now.invoke(), this.now);
    }

    /* JADX INFO: compiled from: WritePermitVerifier.kt */
    @Metadata(m443d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\u0014\u0010\u0007\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\nJ\u000e\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\rJ\u0018\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\bH\u0002¨\u0006\u0012"}, m444d2 = {"Lcom/example/xie/workbench/machine/WritePermitVerifier$Companion;", "", "<init>", "()V", "contractFields", "Lorg/json/JSONObject;", "source", "programHash", "", "lines", "", "hash", "bytes", "", "fixedHex", "", PDPageLabelRange.STYLE_LETTERS_LOWER, OperatorName.CLOSE_FILL_NON_ZERO_AND_STROKE, "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final JSONObject contractFields(JSONObject source) throws JSONException {
            String str;
            JSONObject jSONObject = new JSONObject();
            Iterator<String> itKeys = source.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Intrinsics.checkNotNull(next);
                if (next.length() > 0) {
                    char upperCase = Character.toUpperCase(next.charAt(0));
                    String strSubstring = next.substring(1);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    str = upperCase + strSubstring;
                } else {
                    str = next;
                }
                if (jSONObject.has(str)) {
                    throw new IllegalArgumentException("许可包含冲突字段".toString());
                }
                jSONObject.put(str, source.get(next));
            }
            return jSONObject;
        }

        public final String programHash(List<String> lines) {
            Intrinsics.checkNotNullParameter(lines, "lines");
            if (!lines.isEmpty()) {
                List<String> list = lines;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        if (!StringsKt.isBlank((String) it.next())) {
                            List<String> list2 = lines;
                            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                                for (String str : list2) {
                                    if (str.length() <= 256) {
                                        String str2 = str;
                                        if (StringsKt.contains$default((CharSequence) str2, '\n', false, 2, (Object) null) || StringsKt.contains$default((CharSequence) str2, '\r', false, 2, (Object) null) || StringsKt.contains$default((CharSequence) str2, (char) 0, false, 2, (Object) null)) {
                                        }
                                    }
                                    throw new IllegalArgumentException("任务包含多行或超长指令".toString());
                                }
                            }
                            byte[] bytes = CollectionsKt.joinToString$default(list2, "\n", null, null, 0, null, null, 62, null).getBytes(Charsets.UTF_8);
                            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                            return hash(bytes);
                        }
                    }
                }
            }
            throw new IllegalArgumentException("任务没有可执行内容".toString());
        }

        static final CharSequence hash$lambda$8(byte b) {
            String str = String.format("%02X", Arrays.copyOf(new Object[]{Byte.valueOf(b)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }

        public final String hash(byte[] bytes) {
            Intrinsics.checkNotNullParameter(bytes, "bytes");
            byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(bytes);
            Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
            return ArraysKt.joinToString$default(bArrDigest, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.example.xie.workbench.machine.WritePermitVerifier$Companion$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return WritePermitVerifier.Companion.hash$lambda$8(((Byte) obj).byteValue());
                }
            }, 30, (Object) null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean fixedHex(String a, String b) {
            Regex regex = new Regex("[0-9a-fA-F]{64}");
            if (!regex.matches(a) || !regex.matches(b)) {
                return false;
            }
            String upperCase = a.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            byte[] bytes = upperCase.getBytes(Charsets.US_ASCII);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            String upperCase2 = b.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
            byte[] bytes2 = upperCase2.getBytes(Charsets.US_ASCII);
            Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
            return MessageDigest.isEqual(bytes, bytes2);
        }
    }
}
