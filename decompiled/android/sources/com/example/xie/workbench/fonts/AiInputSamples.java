package com.example.xie.workbench.fonts;

import com.example.xie.workbench.writing.PenStroke;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FontProjects.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001Bk\u0012\u001a\b\u0002\u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0003\u0012\u001a\b\u0002\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0003\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\t\u0012\u001a\b\u0002\u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\u0013\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0003HÆ\u0003J\u001b\u0010\u0014\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0003HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\tHÆ\u0003J\u001b\u0010\u0016\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0003HÆ\u0003Jm\u0010\u0017\u001a\u00020\u00002\u001a\b\u0002\u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00032\u001a\b\u0002\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00032\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\t2\u001a\b\u0002\u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001R#\u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR#\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\t¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R#\u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000e¨\u0006\u001f"}, m444d2 = {"Lcom/example/xie/workbench/fonts/AiInputSamples;", "", "scan", "", "", "", "Lcom/example/xie/workbench/writing/PenStroke;", "template", "templateReview", "", "legacy", "<init>", "(Ljava/util/Map;Ljava/util/Map;Ljava/util/Set;Ljava/util/Map;)V", "getScan", "()Ljava/util/Map;", "getTemplate", "getTemplateReview", "()Ljava/util/Set;", "getLegacy", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final /* data */ class AiInputSamples {
    public static final int $stable = 8;
    private final Map<Character, List<PenStroke>> legacy;
    private final Map<Character, List<PenStroke>> scan;
    private final Map<Character, List<PenStroke>> template;
    private final Set<Character> templateReview;

    public AiInputSamples() {
        this(null, null, null, null, 15, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AiInputSamples copy$default(AiInputSamples aiInputSamples, Map map, Map map2, Set set, Map map3, int i, Object obj) {
        if ((i & 1) != 0) {
            map = aiInputSamples.scan;
        }
        if ((i & 2) != 0) {
            map2 = aiInputSamples.template;
        }
        if ((i & 4) != 0) {
            set = aiInputSamples.templateReview;
        }
        if ((i & 8) != 0) {
            map3 = aiInputSamples.legacy;
        }
        return aiInputSamples.copy(map, map2, set, map3);
    }

    public final Map<Character, List<PenStroke>> component1() {
        return this.scan;
    }

    public final Map<Character, List<PenStroke>> component2() {
        return this.template;
    }

    public final Set<Character> component3() {
        return this.templateReview;
    }

    public final Map<Character, List<PenStroke>> component4() {
        return this.legacy;
    }

    public final AiInputSamples copy(Map<Character, ? extends List<PenStroke>> scan, Map<Character, ? extends List<PenStroke>> template, Set<Character> templateReview, Map<Character, ? extends List<PenStroke>> legacy) {
        Intrinsics.checkNotNullParameter(scan, "scan");
        Intrinsics.checkNotNullParameter(template, "template");
        Intrinsics.checkNotNullParameter(templateReview, "templateReview");
        Intrinsics.checkNotNullParameter(legacy, "legacy");
        return new AiInputSamples(scan, template, templateReview, legacy);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AiInputSamples)) {
            return false;
        }
        AiInputSamples aiInputSamples = (AiInputSamples) other;
        return Intrinsics.areEqual(this.scan, aiInputSamples.scan) && Intrinsics.areEqual(this.template, aiInputSamples.template) && Intrinsics.areEqual(this.templateReview, aiInputSamples.templateReview) && Intrinsics.areEqual(this.legacy, aiInputSamples.legacy);
    }

    public int hashCode() {
        return (((((this.scan.hashCode() * 31) + this.template.hashCode()) * 31) + this.templateReview.hashCode()) * 31) + this.legacy.hashCode();
    }

    public String toString() {
        return "AiInputSamples(scan=" + this.scan + ", template=" + this.template + ", templateReview=" + this.templateReview + ", legacy=" + this.legacy + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AiInputSamples(Map<Character, ? extends List<PenStroke>> scan, Map<Character, ? extends List<PenStroke>> template, Set<Character> templateReview, Map<Character, ? extends List<PenStroke>> legacy) {
        Intrinsics.checkNotNullParameter(scan, "scan");
        Intrinsics.checkNotNullParameter(template, "template");
        Intrinsics.checkNotNullParameter(templateReview, "templateReview");
        Intrinsics.checkNotNullParameter(legacy, "legacy");
        this.scan = scan;
        this.template = template;
        this.templateReview = templateReview;
        this.legacy = legacy;
    }

    public /* synthetic */ AiInputSamples(Map map, Map map2, Set set, Map map3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? MapsKt.emptyMap() : map, (i & 2) != 0 ? MapsKt.emptyMap() : map2, (i & 4) != 0 ? SetsKt.emptySet() : set, (i & 8) != 0 ? MapsKt.emptyMap() : map3);
    }

    public final Map<Character, List<PenStroke>> getScan() {
        return this.scan;
    }

    public final Map<Character, List<PenStroke>> getTemplate() {
        return this.template;
    }

    public final Map<Character, List<PenStroke>> getLegacy() {
        return this.legacy;
    }

    public final Set<Character> getTemplateReview() {
        return this.templateReview;
    }
}
