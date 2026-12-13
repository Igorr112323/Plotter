package com.example.xie.workbench.machine;

import com.tom_roush.pdfbox.contentstream.operator.OperatorName;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: GrblProtocol.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0081\b\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\rJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J#\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0018"}, m444d2 = {"Lcom/example/xie/workbench/machine/GrblMotionModal;", "", "raw", "", "words", "", "<init>", "(Ljava/lang/String;Ljava/util/Set;)V", "getRaw", "()Ljava/lang/String;", "getWords", "()Ljava/util/Set;", "setupCommands", "", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final /* data */ class GrblMotionModal {
    private final String raw;
    private final Set<String> words;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GrblMotionModal copy$default(GrblMotionModal grblMotionModal, String str, Set set, int i, Object obj) {
        if ((i & 1) != 0) {
            str = grblMotionModal.raw;
        }
        if ((i & 2) != 0) {
            set = grblMotionModal.words;
        }
        return grblMotionModal.copy(str, set);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRaw() {
        return this.raw;
    }

    public final Set<String> component2() {
        return this.words;
    }

    public final GrblMotionModal copy(String raw, Set<String> words) {
        Intrinsics.checkNotNullParameter(raw, "raw");
        Intrinsics.checkNotNullParameter(words, "words");
        return new GrblMotionModal(raw, words);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GrblMotionModal)) {
            return false;
        }
        GrblMotionModal grblMotionModal = (GrblMotionModal) other;
        return Intrinsics.areEqual(this.raw, grblMotionModal.raw) && Intrinsics.areEqual(this.words, grblMotionModal.words);
    }

    public int hashCode() {
        return (this.raw.hashCode() * 31) + this.words.hashCode();
    }

    public String toString() {
        return "GrblMotionModal(raw=" + this.raw + ", words=" + this.words + ")";
    }

    public GrblMotionModal(String raw, Set<String> words) {
        Intrinsics.checkNotNullParameter(raw, "raw");
        Intrinsics.checkNotNullParameter(words, "words");
        this.raw = raw;
        this.words = words;
    }

    public final String getRaw() {
        return this.raw;
    }

    public final Set<String> getWords() {
        return this.words;
    }

    private static final String setupCommands$selected(GrblMotionModal grblMotionModal, Set<String> set) {
        String str = (String) CollectionsKt.singleOrNull(CollectionsKt.intersect(grblMotionModal.words, set));
        if (str != null) {
            return str;
        }
        throw new IllegalArgumentException("设备坐标模式返回异常，请重新连接");
    }

    public final List<String> setupCommands() {
        if (this.words.contains("G43.1")) {
            throw new IllegalArgumentException("设备启用了刀长补偿，请先关闭后重试".toString());
        }
        String str = setupCommands$selected(this, SetsKt.setOf((Object[]) new String[]{"G20", "G21"}));
        IntRange intRange = new IntRange(54, 59);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRange, 10));
        Iterator<Integer> it = intRange.iterator();
        while (it.hasNext()) {
            arrayList.add(OperatorName.STROKING_COLOR_GRAY + ((IntIterator) it).nextInt());
        }
        String str2 = setupCommands$selected(this, CollectionsKt.toSet(arrayList));
        String str3 = setupCommands$selected(this, SetsKt.setOf((Object[]) new String[]{"G90", "G91"}));
        if (CollectionsKt.intersect(this.words, SetsKt.setOf((Object[]) new String[]{"G93", "G94"})).size() > 1) {
            throw new IllegalArgumentException("设备进给模式返回异常，请重新连接".toString());
        }
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        if (!Intrinsics.areEqual(str, "G21")) {
            listCreateListBuilder.add("G21");
        }
        if (!Intrinsics.areEqual(str2, "G54")) {
            listCreateListBuilder.add("G54");
        }
        if (!Intrinsics.areEqual(str3, "G90")) {
            listCreateListBuilder.add("G90");
        }
        if (this.words.contains("G93")) {
            listCreateListBuilder.add("G94");
        }
        return CollectionsKt.build(listCreateListBuilder);
    }

    /* JADX INFO: compiled from: GrblProtocol.kt */
    @Metadata(m443d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¨\u0006\t"}, m444d2 = {"Lcom/example/xie/workbench/machine/GrblMotionModal$Companion;", "", "<init>", "()V", "parse", "Lcom/example/xie/workbench/machine/GrblMotionModal;", "lines", "", "", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Code duplicated, block: B:25:0x00a7  */
        public final GrblMotionModal parse(List<String> lines) {
            Intrinsics.checkNotNullParameter(lines, "lines");
            ArrayList arrayList = new ArrayList();
            for (Object obj : lines) {
                if (StringsKt.startsWith$default((String) obj, "[GC:", false, 2, (Object) null)) {
                    arrayList.add(obj);
                }
            }
            String str = (String) CollectionsKt.singleOrNull((List) arrayList);
            if (str == null) {
                throw new IllegalArgumentException("无法读取设备坐标模式，请重新连接");
            }
            if (!StringsKt.endsWith$default((CharSequence) str, ']', false, 2, (Object) null)) {
                throw new IllegalArgumentException("设备坐标模式返回不完整，请重新连接".toString());
            }
            List<String> listSplit = new Regex("\\s+").split(StringsKt.trim((CharSequence) StringsKt.removeSuffix(StringsKt.removePrefix(str, (CharSequence) "[GC:"), (CharSequence) "]")).toString(), 0);
            List<String> list = listSplit;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    if (new Regex("[GMTFS][+-]?[0-9]+(?:\\.[0-9]+)?").matches((String) it.next())) {
                    }
                }
                if (CollectionsKt.distinct(list).size() == listSplit.size()) {
                    return new GrblMotionModal(str, CollectionsKt.toSet(list));
                }
            } else if (CollectionsKt.distinct(list).size() == listSplit.size()) {
                return new GrblMotionModal(str, CollectionsKt.toSet(list));
            }
            throw new IllegalArgumentException("设备坐标模式返回异常，请重新连接".toString());
        }
    }
}
