package com.example.xie.workbench.writing;

import com.tom_roush.pdfbox.contentstream.operator.OperatorName;
import com.tom_roush.pdfbox.pdmodel.common.PDPageLabelRange;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: UserCursiveProfile.kt */
@Metadata(m443d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\n\b\u0007\u0018\u0000 \u001e2\u00020\u0001:\u0002\u001e\u001fB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ6\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00102\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\r\u001a\u00020\u000eJ\u0018\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u0011H\u0002J\u0016\u0010\u001a\u001a\u00020\u00162\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0002J$\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u001d\u001a\u00020\u000eH\u0002R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, m444d2 = {"Lcom/example/xie/workbench/writing/UserCursiveProfile;", "", "samples", "Lorg/json/JSONArray;", "<init>", "(Lorg/json/JSONArray;)V", "links", "", "Lcom/example/xie/workbench/writing/UserCursiveProfile$Link;", "shouldConnect", "", "pair", "", "seed", "", "adapt", "", "Lcom/example/xie/workbench/writing/PenPoint;", "previous", "Lcom/example/xie/workbench/writing/PenStroke;", "current", "size", "", "angle", PDPageLabelRange.STYLE_LETTERS_LOWER, OperatorName.CLOSE_FILL_NON_ZERO_AND_STROKE, "length", "points", "resample", "count", "Companion", "Link", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class UserCursiveProfile {
    private final List<Link> links;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final List<String> phrases = CollectionsKt.listOf((Object[]) new String[]{"今天的天气很好", "我们一起练习", "书写自然流畅", "生活充满希望", "山水之间有清风", "把日子写成诗", "今天的天气很好", "书写自然流畅"});

    /* compiled from: UserCursiveProfile.kt */
    @Metadata(m443d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, m444d2 = {"Lcom/example/xie/workbench/writing/UserCursiveProfile$Companion;", "", "<init>", "()V", "phrases", "", "", "getPhrases", "()Ljava/util/List;", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final List<String> getPhrases() {
            return UserCursiveProfile.phrases;
        }
    }

    public UserCursiveProfile(JSONArray jSONArray) {
        int length;
        int i;
        int i2;
        String str;
        float f;
        int i3;
        JSONArray samples = jSONArray;
        Intrinsics.checkNotNullParameter(samples, "samples");
        this.links = new ArrayList();
        if (samples.length() > 64) {
            throw new IllegalArgumentException("每款字体最多64句连笔样本".toString());
        }
        int length2 = samples.length();
        int i4 = 0;
        int i5 = 0;
        while (i5 < length2) {
            JSONObject jSONObject = samples.getJSONObject(i5);
            String string = jSONObject.getString("Text");
            float f2 = (float) jSONObject.getDouble("AspectRatio");
            UUID.fromString(jSONObject.getString("Id"));
            int i6 = jSONObject.getInt("PhraseIndex");
            if (i6 >= 0) {
                List<String> list = phrases;
                if (i6 < list.size() && Intrinsics.areEqual(string, list.get(i6))) {
                    String[] strArr = new String[3];
                    strArr[i4] = "pen";
                    strArr[1] = "touch";
                    int i7 = 2;
                    strArr[2] = "mouse";
                    if (!CollectionsKt.listOf((Object[]) strArr).contains(jSONObject.getString("PointerType"))) {
                        throw new IllegalArgumentException("Failed requirement.".toString());
                    }
                    if (Math.abs(f2) > Float.MAX_VALUE || 2.0f > f2 || f2 > 8.0f || 2 > (length = string.length()) || length >= 101) {
                        throw new IllegalArgumentException("Failed requirement.".toString());
                    }
                    JSONArray jSONArray2 = jSONObject.getJSONArray("Strokes");
                    JSONArray jSONArray3 = jSONObject.getJSONArray("Boundaries");
                    int length3 = jSONArray2.length();
                    if (1 > length3 || length3 >= 97 || jSONArray3.length() != string.length() - 1) {
                        throw new IllegalArgumentException("Failed requirement.".toString());
                    }
                    IntRange until = RangesKt.until(i4, jSONArray2.length());
                    ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(until, 10));
                    Iterator<Integer> it = until.iterator();
                    double d = -1.0d;
                    int i8 = i4;
                    while (it.hasNext()) {
                        JSONArray jSONArray4 = jSONArray2.getJSONArray(((IntIterator) it).nextInt());
                        int length4 = jSONArray4.length();
                        if (i7 > length4 || length4 >= 2001) {
                            throw new IllegalArgumentException("Failed requirement.".toString());
                        }
                        i8 += jSONArray4.length();
                        if (i8 > 6000) {
                            throw new IllegalArgumentException("Failed requirement.".toString());
                        }
                        IntRange until2 = RangesKt.until(0, jSONArray4.length());
                        int i9 = length2;
                        Iterator<Integer> it2 = it;
                        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(until2, 10));
                        Iterator<Integer> it3 = until2.iterator();
                        while (it3.hasNext()) {
                            JSONObject jSONObject2 = jSONArray4.getJSONObject(((IntIterator) it3).nextInt());
                            JSONArray jSONArray5 = jSONArray4;
                            float f3 = (float) jSONObject2.getDouble("X");
                            float f4 = (float) jSONObject2.getDouble("Y");
                            double d2 = jSONObject2.getDouble("T");
                            if (Math.abs(f3) > Float.MAX_VALUE || Math.abs(f4) > Float.MAX_VALUE || 0.0f > f3 || f3 > 1.0f || 0.0f > f4 || f4 > 1.0f || Math.abs(d2) > Double.MAX_VALUE || d2 < d || 0.0d > d2 || d2 > 900000.0d) {
                                throw new IllegalArgumentException("Failed requirement.".toString());
                            }
                            if (jSONObject2.has("Pressure") && !jSONObject2.isNull("Pressure")) {
                                double d3 = jSONObject2.getDouble("Pressure");
                                if (Math.abs(d3) > Double.MAX_VALUE || 0.0d > d3 || d3 > 1.0d) {
                                    throw new IllegalArgumentException("Failed requirement.".toString());
                                }
                            }
                            arrayList2.add(new PenPoint(f3 * f2, f4));
                            jSONArray4 = jSONArray5;
                            d = d2;
                        }
                        arrayList.add(arrayList2);
                        length2 = i9;
                        it = it2;
                        i7 = 2;
                    }
                    int i10 = length2;
                    ArrayList arrayList3 = arrayList;
                    int length5 = jSONArray3.length();
                    int i11 = 0;
                    while (i11 < length5) {
                        JSONObject jSONObject3 = jSONArray3.getJSONObject(i11);
                        if (jSONObject3.getInt("LeftCharacterIndex") != i11 || !jSONObject3.getBoolean("Confirmed")) {
                            throw new IllegalArgumentException("Failed requirement.".toString());
                        }
                        if (!jSONObject3.optBoolean("Excluded")) {
                            String substring = string.substring(i11, i11 + 2);
                            Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
                            i = length5;
                            i2 = i5;
                            if (jSONObject3.getBoolean("Connected")) {
                                int i12 = jSONObject3.getInt("StrokeIndex");
                                if (i12 >= 0) {
                                    str = string;
                                    if (i12 < arrayList3.size()) {
                                        int i13 = jSONObject3.getInt("StartPointIndex");
                                        int i14 = jSONObject3.getInt("EndPointIndex");
                                        if (i13 < 0 || i14 <= i13 || i14 >= ((List) arrayList3.get(i12)).size()) {
                                            throw new IllegalArgumentException("Failed requirement.".toString());
                                        }
                                        JSONArray jSONArray6 = jSONArray2.getJSONArray(i12);
                                        f = f2;
                                        if (jSONArray6.getJSONObject(i14).getDouble("T") <= jSONArray6.getJSONObject(i13).getDouble("T") || jSONArray6.getJSONObject(i14).getDouble("X") <= jSONArray6.getJSONObject(i13).getDouble("X")) {
                                            throw new IllegalArgumentException("Failed requirement.".toString());
                                        }
                                        int i15 = 0;
                                        while (i15 < i11) {
                                            JSONObject jSONObject4 = jSONArray3.getJSONObject(i15);
                                            if (jSONObject4.getBoolean("Connected")) {
                                                i3 = i14;
                                                if (jSONObject4.getInt("StrokeIndex") == i12 && i13 <= jSONObject4.getInt("EndPointIndex")) {
                                                    throw new IllegalArgumentException("Failed requirement.".toString());
                                                }
                                            } else {
                                                i3 = i14;
                                            }
                                            i15++;
                                            i14 = i3;
                                        }
                                        List subList = ((List) arrayList3.get(i12)).subList(i13, i14 + 1);
                                        PenPoint penPoint = (PenPoint) CollectionsKt.first(subList);
                                        PenPoint penPoint2 = (PenPoint) CollectionsKt.last(subList);
                                        float x = penPoint2.getX() - penPoint.getX();
                                        float y = penPoint2.getY() - penPoint.getY();
                                        float hypot = (float) Math.hypot(x, y);
                                        if (hypot >= 0.008f && subList.size() >= 3) {
                                            List list2 = subList;
                                            ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                                            for (Iterator it4 = list2.iterator(); it4.hasNext(); it4 = it4) {
                                                PenPoint penPoint3 = (PenPoint) it4.next();
                                                float f5 = hypot * hypot;
                                                arrayList4.add(new PenPoint((((penPoint3.getX() - penPoint.getX()) * x) + ((penPoint3.getY() - penPoint.getY()) * y)) / f5, (((penPoint3.getX() - penPoint.getX()) * (-y)) + ((penPoint3.getY() - penPoint.getY()) * x)) / f5));
                                                hypot = hypot;
                                            }
                                            float f6 = hypot;
                                            ArrayList arrayList5 = arrayList4;
                                            ArrayList<PenPoint> arrayList6 = arrayList5;
                                            if (!(arrayList6 instanceof Collection) || !arrayList6.isEmpty()) {
                                                for (PenPoint penPoint4 : arrayList6) {
                                                    if (penPoint4.getX() < -0.15f || penPoint4.getX() > 1.15f || Math.abs(penPoint4.getY()) > 0.6f) {
                                                        break;
                                                    }
                                                }
                                            }
                                            if (length(arrayList5) <= 1.8f) {
                                                List<PenPoint> resample = resample(arrayList5, 65);
                                                this.links.add(new Link(substring, true, resample, angle(resample.get(0), resample.get(2)), angle(resample.get(62), resample.get(64)), f6 / (f / str.length())));
                                                i11++;
                                                length5 = i;
                                                i5 = i2;
                                                f2 = f;
                                                string = str;
                                            }
                                        }
                                        i11++;
                                        length5 = i;
                                        i5 = i2;
                                        f2 = f;
                                        string = str;
                                    }
                                }
                                throw new IllegalArgumentException("Failed requirement.".toString());
                            }
                            if (jSONObject3.optInt("StrokeIndex", -1) != -1 || jSONObject3.optInt("StartPointIndex", -1) != -1 || jSONObject3.optInt("EndPointIndex", -1) != -1) {
                                throw new IllegalArgumentException("Failed requirement.".toString());
                            }
                            this.links.add(new Link(substring, false, null, 0.0f, 0.0f, 0.0f, 56, null));
                        } else {
                            if (jSONObject3.getBoolean("Connected")) {
                                throw new IllegalArgumentException("Failed requirement.".toString());
                            }
                            i = length5;
                            i2 = i5;
                        }
                        str = string;
                        f = f2;
                        i11++;
                        length5 = i;
                        i5 = i2;
                        f2 = f;
                        string = str;
                    }
                    i5++;
                    samples = jSONArray;
                    i4 = 0;
                    length2 = i10;
                }
            }
            throw new IllegalArgumentException("短句与 Windows 采集任务不一致".toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: UserCursiveProfile.kt */
    @Metadata(m443d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0018\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\f\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\u0011\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003J\t\u0010\u001c\u001a\u00020\nHÆ\u0003J\t\u0010\u001d\u001a\u00020\nHÆ\u0003J\t\u0010\u001e\u001a\u00020\nHÆ\u0003JM\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\nHÆ\u0001J\u0013\u0010 \u001a\u00020\u00052\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u000b\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0011\u0010\f\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016¨\u0006%"}, m444d2 = {"Lcom/example/xie/workbench/writing/UserCursiveProfile$Link;", "", "pair", "", "connected", "", "shape", "", "Lcom/example/xie/workbench/writing/PenPoint;", "entry", "", "exit", "gap", "<init>", "(Ljava/lang/String;ZLjava/util/List;FFF)V", "getPair", "()Ljava/lang/String;", "getConnected", "()Z", "getShape", "()Ljava/util/List;", "getEntry", "()F", "getExit", "getGap", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toString", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    static final /* data */ class Link {
        private final boolean connected;
        private final float entry;
        private final float exit;
        private final float gap;
        private final String pair;
        private final List<PenPoint> shape;

        public static /* synthetic */ Link copy$default(Link link, String str, boolean z, List list, float f, float f2, float f3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = link.pair;
            }
            if ((i & 2) != 0) {
                z = link.connected;
            }
            if ((i & 4) != 0) {
                list = link.shape;
            }
            if ((i & 8) != 0) {
                f = link.entry;
            }
            if ((i & 16) != 0) {
                f2 = link.exit;
            }
            if ((i & 32) != 0) {
                f3 = link.gap;
            }
            float f4 = f2;
            float f5 = f3;
            return link.copy(str, z, list, f, f4, f5);
        }

        /* renamed from: component1, reason: from getter */
        public final String getPair() {
            return this.pair;
        }

        /* renamed from: component2, reason: from getter */
        public final boolean getConnected() {
            return this.connected;
        }

        public final List<PenPoint> component3() {
            return this.shape;
        }

        /* renamed from: component4, reason: from getter */
        public final float getEntry() {
            return this.entry;
        }

        /* renamed from: component5, reason: from getter */
        public final float getExit() {
            return this.exit;
        }

        /* renamed from: component6, reason: from getter */
        public final float getGap() {
            return this.gap;
        }

        public final Link copy(String pair, boolean connected, List<PenPoint> shape, float entry, float exit, float gap) {
            Intrinsics.checkNotNullParameter(pair, "pair");
            return new Link(pair, connected, shape, entry, exit, gap);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Link)) {
                return false;
            }
            Link link = (Link) other;
            return Intrinsics.areEqual(this.pair, link.pair) && this.connected == link.connected && Intrinsics.areEqual(this.shape, link.shape) && Float.compare(this.entry, link.entry) == 0 && Float.compare(this.exit, link.exit) == 0 && Float.compare(this.gap, link.gap) == 0;
        }

        public int hashCode() {
            int hashCode = ((this.pair.hashCode() * 31) + Boolean.hashCode(this.connected)) * 31;
            List<PenPoint> list = this.shape;
            return ((((((hashCode + (list == null ? 0 : list.hashCode())) * 31) + Float.hashCode(this.entry)) * 31) + Float.hashCode(this.exit)) * 31) + Float.hashCode(this.gap);
        }

        public String toString() {
            return "Link(pair=" + this.pair + ", connected=" + this.connected + ", shape=" + this.shape + ", entry=" + this.entry + ", exit=" + this.exit + ", gap=" + this.gap + ")";
        }

        public Link(String pair, boolean z, List<PenPoint> list, float f, float f2, float f3) {
            Intrinsics.checkNotNullParameter(pair, "pair");
            this.pair = pair;
            this.connected = z;
            this.shape = list;
            this.entry = f;
            this.exit = f2;
            this.gap = f3;
        }

        public /* synthetic */ Link(String str, boolean z, List list, float f, float f2, float f3, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, z, list, (i & 8) != 0 ? 0.0f : f, (i & 16) != 0 ? 0.0f : f2, (i & 32) != 0 ? 0.0f : f3);
        }

        public final boolean getConnected() {
            return this.connected;
        }

        public final float getEntry() {
            return this.entry;
        }

        public final float getExit() {
            return this.exit;
        }

        public final float getGap() {
            return this.gap;
        }

        public final String getPair() {
            return this.pair;
        }

        public final List<PenPoint> getShape() {
            return this.shape;
        }
    }

    public final boolean shouldConnect(String pair, int seed) {
        Intrinsics.checkNotNullParameter(pair, "pair");
        List<Link> list = this.links;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (Intrinsics.areEqual(((Link) obj).getPair(), pair)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        if (arrayList2.isEmpty()) {
            arrayList2 = this.links.size() >= 5 ? this.links : CollectionsKt.emptyList();
        }
        return arrayList2.isEmpty() || ((Link) arrayList2.get((Integer.MAX_VALUE & seed) % arrayList2.size())).getConnected();
    }

    public final List<PenPoint> adapt(String pair, PenStroke previous, PenStroke current, float size, final int seed) {
        Intrinsics.checkNotNullParameter(pair, "pair");
        Intrinsics.checkNotNullParameter(previous, "previous");
        Intrinsics.checkNotNullParameter(current, "current");
        PenPoint penPoint = (PenPoint) CollectionsKt.last((List) previous.getPoints());
        PenPoint penPoint2 = (PenPoint) CollectionsKt.first((List) current.getPoints());
        float x = penPoint2.getX() - penPoint.getX();
        float y = penPoint2.getY() - penPoint.getY();
        double d = x;
        double d2 = y;
        float hypot = (float) Math.hypot(d, d2);
        if (hypot < 0.02f) {
            return null;
        }
        float f = 2.0f;
        if (hypot > size * 2.0f) {
            return null;
        }
        float atan2 = (float) Math.atan2(d2, d);
        float angle = angle(previous.getPoints().get(CollectionsKt.getLastIndex(previous.getPoints()) - 1), penPoint);
        float angle2 = angle(penPoint2, current.getPoints().get(1));
        List<Link> list = this.links;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((Link) obj).getShape() != null) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        int i = 0;
        for (Object obj2 : arrayList2) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            float f2 = f;
            Link link = (Link) obj2;
            float f3 = x;
            arrayList3.add(new Triple(link, Integer.valueOf(i), Float.valueOf(adapt$difference(link.getEntry(), angle - atan2) + adapt$difference(link.getExit(), angle2 - atan2) + (Math.abs(link.getGap() - (hypot / size)) * 0.3f) + (Intrinsics.areEqual(link.getPair(), pair) ? 0.0f : 1.8f))));
            i = i2;
            f = f2;
            x = f3;
        }
        float f4 = x;
        float f5 = f;
        ArrayList arrayList4 = new ArrayList();
        for (Object obj3 : arrayList3) {
            Triple triple = (Triple) obj3;
            if (((Number) triple.getThird()).floatValue() < (Intrinsics.areEqual(((Link) triple.getFirst()).getPair(), pair) ? 4.2f : 2.4f)) {
                arrayList4.add(obj3);
            }
        }
        final Comparator comparator = new Comparator() { // from class: com.example.xie.workbench.writing.UserCursiveProfile$adapt$$inlined$compareBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues((Comparable) ((Triple) t).getThird(), (Comparable) ((Triple) t2).getThird());
            }
        };
        Triple triple2 = (Triple) CollectionsKt.firstOrNull(CollectionsKt.sortedWith(arrayList4, new Comparator() { // from class: com.example.xie.workbench.writing.UserCursiveProfile$adapt$$inlined$thenBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                List list2;
                List list3;
                int compare = comparator.compare(t, t2);
                if (compare != 0) {
                    return compare;
                }
                int intValue = ((Number) ((Triple) t).getSecond()).intValue() + (seed & 65535);
                list2 = this.links;
                Integer valueOf = Integer.valueOf(intValue % Math.max(1, list2.size()));
                int intValue2 = ((Number) ((Triple) t2).getSecond()).intValue() + (seed & 65535);
                list3 = this.links;
                return ComparisonsKt.compareValues(valueOf, Integer.valueOf(intValue2 % Math.max(1, list3.size())));
            }
        }));
        if (triple2 == null) {
            return null;
        }
        List<PenPoint> shape = ((Link) triple2.getFirst()).getShape();
        Intrinsics.checkNotNull(shape);
        float min = Math.min(0.23f * hypot, 0.15f * size);
        double d3 = angle;
        PenPoint penPoint3 = new PenPoint(penPoint.getX() + (((float) Math.cos(d3)) * min), penPoint.getY() + (((float) Math.sin(d3)) * min));
        double d4 = angle2;
        PenPoint penPoint4 = new PenPoint(penPoint2.getX() - (((float) Math.cos(d4)) * min), penPoint2.getY() - (((float) Math.sin(d4)) * min));
        List<PenPoint> list2 = shape;
        ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        int i3 = 0;
        for (Object obj4 : list2) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            PenPoint penPoint5 = (PenPoint) obj4;
            float size2 = i3 / (shape.size() - 1);
            float f6 = 1.0f - size2;
            float f7 = f6 * f6 * f6;
            float f8 = 3.0f * f6;
            float f9 = f8 * f6 * size2;
            float f10 = f8 * size2 * size2;
            float f11 = size2 * size2 * size2;
            float x2 = (penPoint.getX() * f7) + (penPoint3.getX() * f9) + (penPoint4.getX() * f10) + (penPoint2.getX() * f11);
            float y2 = (f7 * penPoint.getY()) + (f9 * penPoint3.getY()) + (f10 * penPoint4.getY()) + (f11 * penPoint2.getY());
            float min2 = Math.min(1.0f, Math.min(size2, f6) / 0.2f);
            float f12 = min2 * min2 * (3.0f - (min2 * f5));
            arrayList5.add(new PenPoint(x2 + ((((penPoint.getX() + (penPoint5.getX() * f4)) - (penPoint5.getY() * y)) - x2) * f12), y2 + ((((penPoint.getY() + (penPoint5.getX() * y)) + (penPoint5.getY() * f4)) - y2) * f12)));
            i3 = i4;
        }
        List<PenPoint> mutableList = CollectionsKt.toMutableList((Collection) arrayList5);
        mutableList.set(0, penPoint);
        mutableList.set(CollectionsKt.getLastIndex(mutableList), penPoint2);
        if (length(mutableList) <= hypot * 1.5f) {
            List<PenPoint> list3 = mutableList;
            if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                for (PenPoint penPoint6 : list3) {
                    if (Math.abs(penPoint6.getX()) <= Float.MAX_VALUE && Math.abs(penPoint6.getY()) <= Float.MAX_VALUE) {
                    }
                }
            }
            return mutableList;
        }
        return null;
    }

    private static final float adapt$difference(float f, float f2) {
        double d = f - f2;
        return Math.abs((float) Math.atan2((float) Math.sin(d), (float) Math.cos(d)));
    }

    private final float angle(PenPoint a, PenPoint b) {
        return (float) Math.atan2(b.getY() - a.getY(), b.getX() - a.getX());
    }

    private final float length(List<PenPoint> points) {
        int size = points.size();
        float f = 0.0f;
        for (int i = 1; i < size; i++) {
            int i2 = i - 1;
            f += (float) Math.hypot(points.get(i).getX() - points.get(i2).getX(), points.get(i).getY() - points.get(i2).getY());
        }
        return f;
    }

    private final List<PenPoint> resample(List<PenPoint> points, int count) {
        float[] fArr = new float[points.size()];
        int size = points.size();
        int i = 1;
        for (int i2 = 1; i2 < size; i2++) {
            fArr[i2] = fArr[i2 - 1] + ((float) Math.hypot(points.get(i2).getX() - points.get(r3).getX(), points.get(i2).getY() - points.get(r3).getY()));
        }
        ArrayList arrayList = new ArrayList(count);
        for (int i3 = 0; i3 < count; i3++) {
            float last = (ArraysKt.last(fArr) * i3) / (count - 1.0f);
            while (i < CollectionsKt.getLastIndex(points) && fArr[i] < last) {
                i++;
            }
            float f = fArr[i];
            int i4 = i - 1;
            float f2 = fArr[i4];
            float f3 = f - f2;
            float f4 = f3 <= 1.0E-6f ? 0.0f : (last - f2) / f3;
            arrayList.add(new PenPoint(points.get(i4).getX() + ((points.get(i).getX() - points.get(i4).getX()) * f4), points.get(i4).getY() + ((points.get(i).getY() - points.get(i4).getY()) * f4)));
        }
        return arrayList;
    }
}
