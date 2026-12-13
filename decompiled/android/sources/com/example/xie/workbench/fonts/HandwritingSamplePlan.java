package com.example.xie.workbench.fonts;

import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: HandwritingSamplePlan.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÁ\u0002\u0018\u00002\u00020\u0001:\u0001\u000fB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J,\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000b\u001a\u00020\fJ,\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000b\u001a\u00020\f¨\u0006\u0010"}, m444d2 = {"Lcom/example/xie/workbench/fonts/HandwritingSamplePlan;", "", "<init>", "()V", "build", "", ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "library", "recorded", "", "", "catalog", "Lorg/json/JSONObject;", "plan", "Lcom/example/xie/workbench/fonts/HandwritingSamplePlan$Plan;", "Plan", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final class HandwritingSamplePlan {
    public static final int $stable = 0;
    public static final HandwritingSamplePlan INSTANCE = new HandwritingSamplePlan();

    private static final boolean plan$chinese(char c) {
        if (13312 <= c && c < 19904) {
            return true;
        }
        if (19968 > c || c >= 40960) {
            return 63744 <= c && c < 64256;
        }
        return true;
    }

    /* JADX INFO: compiled from: HandwritingSamplePlan.kt */
    @Metadata(m443d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J'\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u000f2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u000e\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0012\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0011¨\u0006\u001c"}, m444d2 = {"Lcom/example/xie/workbench/fonts/HandwritingSamplePlan$Plan;", "", "characters", "", "targetCount", "", "recordedCount", "<init>", "(Ljava/lang/String;II)V", "getCharacters", "()Ljava/lang/String;", "getTargetCount", "()I", "getRecordedCount", "targetReached", "", "getTargetReached", "()Z", "canCapture", "getCanCapture", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "toString", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    public static final /* data */ class Plan {
        public static final int $stable = 0;
        private final String characters;
        private final int recordedCount;
        private final int targetCount;

        public static /* synthetic */ Plan copy$default(Plan plan, String str, int i, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                str = plan.characters;
            }
            if ((i3 & 2) != 0) {
                i = plan.targetCount;
            }
            if ((i3 & 4) != 0) {
                i2 = plan.recordedCount;
            }
            return plan.copy(str, i, i2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getCharacters() {
            return this.characters;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getTargetCount() {
            return this.targetCount;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getRecordedCount() {
            return this.recordedCount;
        }

        public final Plan copy(String characters, int targetCount, int recordedCount) {
            Intrinsics.checkNotNullParameter(characters, "characters");
            return new Plan(characters, targetCount, recordedCount);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Plan)) {
                return false;
            }
            Plan plan = (Plan) other;
            return Intrinsics.areEqual(this.characters, plan.characters) && this.targetCount == plan.targetCount && this.recordedCount == plan.recordedCount;
        }

        public int hashCode() {
            return (((this.characters.hashCode() * 31) + Integer.hashCode(this.targetCount)) * 31) + Integer.hashCode(this.recordedCount);
        }

        public String toString() {
            return "Plan(characters=" + this.characters + ", targetCount=" + this.targetCount + ", recordedCount=" + this.recordedCount + ")";
        }

        public Plan(String characters, int i, int i2) {
            Intrinsics.checkNotNullParameter(characters, "characters");
            this.characters = characters;
            this.targetCount = i;
            this.recordedCount = i2;
        }

        public final String getCharacters() {
            return this.characters;
        }

        public final int getRecordedCount() {
            return this.recordedCount;
        }

        public final int getTargetCount() {
            return this.targetCount;
        }

        public final boolean getTargetReached() {
            int i = this.targetCount;
            return i > 0 && this.recordedCount >= i;
        }

        public final boolean getCanCapture() {
            return this.characters.length() > 0 && this.targetCount >= 100;
        }
    }

    private HandwritingSamplePlan() {
    }

    public final String build(String type, String library, Set<Character> recorded, JSONObject catalog) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(library, "library");
        Intrinsics.checkNotNullParameter(recorded, "recorded");
        Intrinsics.checkNotNullParameter(catalog, "catalog");
        return plan(type, library, recorded, catalog).getCharacters();
    }

    public final Plan plan(String type, String library, Set<Character> recorded, JSONObject catalog) throws JSONException, IOException {
        int i;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(library, "library");
        Intrinsics.checkNotNullParameter(recorded, "recorded");
        Intrinsics.checkNotNullParameter(catalog, "catalog");
        String string = catalog.getString("usable");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        Set<Character> set = StringsKt.toSet(string);
        boolean zAreEqual = Intrinsics.areEqual(type, "中文繁体字库");
        boolean z = true;
        int i2 = 0;
        if (!zAreEqual && !CollectionsKt.listOf((Object[]) new String[]{"中文6900字库", "中文3600字库", "中文全字库"}).contains(type)) {
            z = false;
        }
        String str = library;
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i3 = 0; i3 < length; i3++) {
            char cCharAt = str.charAt(i3);
            if (plan$usable(set, cCharAt) && (!z || plan$chinese(cCharAt))) {
                sb.append(cCharAt);
            }
        }
        List listDistinct = CollectionsKt.distinct(StringsKt.toList(sb.toString()));
        List list = listDistinct;
        Set set2 = CollectionsKt.toSet(list);
        ArrayList arrayList = new ArrayList();
        for (Object obj : recorded) {
            if (plan$usable(set, ((Character) obj).charValue())) {
                arrayList.add(obj);
            }
        }
        Set set3 = CollectionsKt.toSet(arrayList);
        int iCoerceAtLeast = RangesKt.coerceAtLeast(Math.min(200, listDistinct.size()) - set3.size(), 0);
        if ((list instanceof Collection) && list.isEmpty()) {
            i = 0;
        } else {
            Iterator it = list.iterator();
            i = 0;
            while (it.hasNext()) {
                if (!set3.contains(Character.valueOf(((Character) it.next()).charValue())) && (i = i + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        int iMin = Math.min(iCoerceAtLeast, i);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (z) {
            JSONArray jSONArray = catalog.getJSONArray(zAreEqual ? "traditional" : "simplified");
            int length2 = jSONArray.length();
            int i4 = 0;
            while (i4 < length2) {
                String string2 = jSONArray.getString(i4);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                int length3 = string2.length();
                int i5 = i2;
                int i6 = i5;
                while (i5 < length3) {
                    char cCharAt2 = string2.charAt(i5);
                    if (!set3.contains(Character.valueOf(cCharAt2))) {
                        if (i6 >= 10 || linkedHashSet.size() >= iMin) {
                            break;
                        }
                        int size = linkedHashSet.size();
                        plan$add(linkedHashSet, iMin, set2, cCharAt2);
                        if (linkedHashSet.size() > size) {
                            i6++;
                        }
                    }
                    i5++;
                }
                i4++;
                i2 = 0;
            }
        } else {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : list) {
                if (!set3.contains(Character.valueOf(((Character) obj2).charValue()))) {
                    arrayList2.add(obj2);
                }
            }
            Iterator<T> it2 = plan$spread(arrayList2, iMin).iterator();
            while (it2.hasNext()) {
                plan$add(linkedHashSet, iMin, set2, ((Character) it2.next()).charValue());
            }
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : list) {
            char cCharValue = ((Character) obj3).charValue();
            if (!set3.contains(Character.valueOf(cCharValue)) && !linkedHashSet.contains(Character.valueOf(cCharValue))) {
                arrayList3.add(obj3);
            }
        }
        Iterator<T> it3 = plan$spread(arrayList3, iMin - linkedHashSet.size()).iterator();
        while (it3.hasNext()) {
            plan$add(linkedHashSet, iMin, set2, ((Character) it3.next()).charValue());
        }
        return new Plan(CollectionsKt.joinToString$default(linkedHashSet, "", null, null, 0, null, null, 62, null), Math.min(200, listDistinct.size()), set3.size());
    }

    private static final boolean plan$usable(Set<Character> set, char c) {
        return set.contains(Character.valueOf(c));
    }

    private static final void plan$add(LinkedHashSet<Character> linkedHashSet, int i, Set<Character> set, char c) {
        if (linkedHashSet.size() >= i || !set.contains(Character.valueOf(c))) {
            return;
        }
        linkedHashSet.add(Character.valueOf(c));
    }

    private static final List<Character> plan$spread(List<Character> list, int i) {
        int iMin = Math.min(i, list.size());
        if (iMin <= 0) {
            return CollectionsKt.emptyList();
        }
        if (iMin == 1) {
            return CollectionsKt.take(list, 1);
        }
        IntRange intRangeUntil = RangesKt.until(0, iMin);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil, 10));
        Iterator<Integer> it = intRangeUntil.iterator();
        while (it.hasNext()) {
            arrayList.add(Character.valueOf(list.get((int) ((((long) ((IntIterator) it).nextInt()) * ((long) (list.size() - 1))) / ((long) (iMin - 1)))).charValue()));
        }
        return arrayList;
    }
}
