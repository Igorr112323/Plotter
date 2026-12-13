package com.example.xie.workbench.fonts;

import android.content.res.AssetManager;
import androidx.compose.material3.internal.TextFieldImplKt;
import androidx.core.app.NotificationCompat;
import com.example.xie.workbench.auth.FeedbackClient;
import com.example.xie.workbench.writing.FontWorkCancellationKt;
import com.example.xie.workbench.writing.GfontData;
import com.example.xie.workbench.writing.GlyphGeometry;
import com.example.xie.workbench.writing.GlyphGeometryKt;
import com.example.xie.workbench.writing.IndexedFontReader;
import com.example.xie.workbench.writing.InkBounds;
import com.example.xie.workbench.writing.PenPoint;
import com.example.xie.workbench.writing.PenStroke;
import com.tom_roush.pdfbox.contentstream.operator.OperatorName;
import com.tom_roush.pdfbox.pdmodel.common.PDPageLabelRange;
import com.tom_roush.pdfbox.pdmodel.interactive.annotation.PDAnnotationMarkup;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.p010io.CloseableKt;
import kotlin.p010io.TextStreamsKt;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.CharsKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.bouncycastle.jcajce.util.AnnotatedPrivateKey;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: ComponentComposer.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\f\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001:\u0002DEB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J&\u0010!\u001a\b\u0012\u0004\u0012\u00020\t0\u000e2\u0018\u0010\"\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0\u000e0\u0015J \u0010$\u001a\u00020%2\u0018\u0010\"\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0\u000e0\u0015J2\u0010&\u001a\u0014\u0012\u0004\u0012\u00020'\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0\u000e0\u00152\u0018\u0010\"\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0\u000e0\u0015J\u0016\u0010(\u001a\b\u0012\u0004\u0012\u00020#0\u000e2\u0006\u0010)\u001a\u00020'H\u0002JL\u0010*\u001a\u00020+2\u0018\u0010\"\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0\u000e0\u00152\u0006\u0010,\u001a\u00020\t2\u0006\u0010-\u001a\u00020.2\u001a\b\u0002\u0010/\u001a\u0014\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020%00J&\u00101\u001a\b\u0012\u0004\u0012\u00020\u00160\u000e2\f\u00102\u001a\b\u0012\u0004\u0012\u00020\u00160\u000e2\b\b\u0002\u00103\u001a\u00020.H\u0002J\u0018\u00104\u001a\u0002052\u0006\u00106\u001a\u00020\u00162\u0006\u00107\u001a\u00020\u0016H\u0002J\u001c\u00108\u001a\b\u0012\u0004\u0012\u00020\u00160\u000e2\f\u00102\u001a\b\u0012\u0004\u0012\u00020\u00160\u000eH\u0002J$\u00109\u001a\u0002052\f\u00106\u001a\b\u0012\u0004\u0012\u00020\u00160\u000e2\f\u00107\u001a\b\u0012\u0004\u0012\u00020\u00160\u000eH\u0002J,\u0010:\u001a\n\u0012\u0004\u0012\u00020#\u0018\u00010\u000e2\f\u0010;\u001a\b\u0012\u0004\u0012\u00020#0\u000e2\f\u0010<\u001a\b\u0012\u0004\u0012\u00020#0\u000eH\u0002J*\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00160\u000e2\f\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00160\u000e2\f\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00160\u000eH\u0002J$\u0010?\u001a\u00020@2\f\u0010A\u001a\b\u0012\u0004\u0012\u00020\u00160\u000e2\f\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00160\u000eH\u0002J$\u0010B\u001a\b\u0012\u0004\u0012\u00020#0\u000e2\f\u0010C\u001a\b\u0012\u0004\u0012\u00020#0\u000e2\u0006\u0010-\u001a\u00020.H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\b\u001a\n \n*\u0004\u0018\u00010\t0\t¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001f\u0010\u0012\u001a\u0010\u0012\f\u0012\n \n*\u0004\u0018\u00010\t0\t0\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R(\u0010\u0014\u001a\u001c\u0012\f\u0012\n \n*\u0004\u0018\u00010\t0\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u000e0\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0017\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0018\u0010\u0019R\u001b\u0010\u001c\u001a\u00020\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010\u001b\u001a\u0004\b\u001e\u0010\u001f¨\u0006F"}, m444d2 = {"Lcom/example/xie/workbench/fonts/ComponentComposer;", "", "assets", "Landroid/content/res/AssetManager;", "<init>", "(Landroid/content/res/AssetManager;)V", "catalog", "Lorg/json/JSONObject;", "version", "", "kotlin.jvm.PlatformType", "getVersion", "()Ljava/lang/String;", "items", "", "Lcom/example/xie/workbench/fonts/ComponentComposer$Item;", "getItems", "()Ljava/util/List;", "styles", "getStyles", "prototypes", "", "Lcom/example/xie/workbench/writing/PenPoint;", "groups", "getGroups", "()Lorg/json/JSONObject;", "groups$delegate", "Lkotlin/Lazy;", "templates", "Lcom/example/xie/workbench/writing/GfontData;", "getTemplates", "()Lcom/example/xie/workbench/writing/GfontData;", "templates$delegate", "missingRequired", "samples", "Lcom/example/xie/workbench/writing/PenStroke;", "validate", "", "whole", "", "template", OperatorName.CURVE_TO, "generate", "Lcom/example/xie/workbench/fonts/ComponentComposer$Result;", "characters", "style", "", NotificationCompat.CATEGORY_PROGRESS, "Lkotlin/Function2;", "resample", "points", "count", "distance", "", PDPageLabelRange.STYLE_LETTERS_LOWER, OperatorName.CLOSE_FILL_NON_ZERO_AND_STROKE, "normalize", "shapeDistance", "placePart", "actual", "slots", "warp", "slot", "fits", "", "placed", "layoutStyle", "glyph", "Item", "Result", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final class ComponentComposer {
    public static final int $stable = 8;
    private final AssetManager assets;
    private final JSONObject catalog;

    /* JADX INFO: renamed from: groups$delegate, reason: from kotlin metadata */
    private final Lazy groups;
    private final List<Item> items;
    private final Map<String, List<PenPoint>> prototypes;
    private final List<String> styles;

    /* JADX INFO: renamed from: templates$delegate, reason: from kotlin metadata */
    private final Lazy templates;
    private final String version;

    /* JADX INFO: compiled from: ComponentComposer.kt */
    @Metadata(m443d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\tHÆ\u0003JE\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u001b\u001a\u00020\t2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006 "}, m444d2 = {"Lcom/example/xie/workbench/fonts/ComponentComposer$Item;", "", "id", "", "group", AnnotatedPrivateKey.LABEL, "display", "role", "required", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "getId", "()Ljava/lang/String;", "getGroup", "getLabel", "getDisplay", "getRole", "getRequired", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toString", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    public static final /* data */ class Item {
        public static final int $stable = 0;
        private final String display;
        private final String group;
        private final String id;
        private final String label;
        private final boolean required;
        private final String role;

        public static /* synthetic */ Item copy$default(Item item, String str, String str2, String str3, String str4, String str5, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                str = item.id;
            }
            if ((i & 2) != 0) {
                str2 = item.group;
            }
            if ((i & 4) != 0) {
                str3 = item.label;
            }
            if ((i & 8) != 0) {
                str4 = item.display;
            }
            if ((i & 16) != 0) {
                str5 = item.role;
            }
            if ((i & 32) != 0) {
                z = item.required;
            }
            String str6 = str5;
            boolean z2 = z;
            return item.copy(str, str2, str3, str4, str6, z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getGroup() {
            return this.group;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getLabel() {
            return this.label;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getDisplay() {
            return this.display;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getRole() {
            return this.role;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final boolean getRequired() {
            return this.required;
        }

        public final Item copy(String id, String group, String label, String display, String role, boolean required) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(group, "group");
            Intrinsics.checkNotNullParameter(label, "label");
            Intrinsics.checkNotNullParameter(display, "display");
            Intrinsics.checkNotNullParameter(role, "role");
            return new Item(id, group, label, display, role, required);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Item)) {
                return false;
            }
            Item item = (Item) other;
            return Intrinsics.areEqual(this.id, item.id) && Intrinsics.areEqual(this.group, item.group) && Intrinsics.areEqual(this.label, item.label) && Intrinsics.areEqual(this.display, item.display) && Intrinsics.areEqual(this.role, item.role) && this.required == item.required;
        }

        public int hashCode() {
            return (((((((((this.id.hashCode() * 31) + this.group.hashCode()) * 31) + this.label.hashCode()) * 31) + this.display.hashCode()) * 31) + this.role.hashCode()) * 31) + Boolean.hashCode(this.required);
        }

        public String toString() {
            return "Item(id=" + this.id + ", group=" + this.group + ", label=" + this.label + ", display=" + this.display + ", role=" + this.role + ", required=" + this.required + ")";
        }

        public Item(String id, String group, String label, String display, String role, boolean z) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(group, "group");
            Intrinsics.checkNotNullParameter(label, "label");
            Intrinsics.checkNotNullParameter(display, "display");
            Intrinsics.checkNotNullParameter(role, "role");
            this.id = id;
            this.group = group;
            this.label = label;
            this.display = display;
            this.role = role;
            this.required = z;
        }

        public final String getDisplay() {
            return this.display;
        }

        public final String getGroup() {
            return this.group;
        }

        public final String getId() {
            return this.id;
        }

        public final String getLabel() {
            return this.label;
        }

        public final boolean getRequired() {
            return this.required;
        }

        public final String getRole() {
            return this.role;
        }
    }

    public ComponentComposer(AssetManager assets) throws JSONException, IOException {
        Intrinsics.checkNotNullParameter(assets, "assets");
        this.assets = assets;
        InputStream inputStreamOpen = assets.open("fonts/component-catalog.json");
        Intrinsics.checkNotNullExpressionValue(inputStreamOpen, "open(...)");
        Reader inputStreamReader = new InputStreamReader(inputStreamOpen, Charsets.UTF_8);
        BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
        try {
            String text = TextStreamsKt.readText(bufferedReader);
            CloseableKt.closeFinally(bufferedReader, null);
            JSONObject jSONObject = new JSONObject(text);
            this.catalog = jSONObject;
            this.version = jSONObject.getString("version");
            JSONArray jSONArray = jSONObject.getJSONArray("items");
            IntRange intRangeUntil = RangesKt.until(0, jSONArray.length());
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil, 10));
            Iterator<Integer> it = intRangeUntil.iterator();
            while (it.hasNext()) {
                JSONObject jSONObject2 = jSONArray.getJSONObject(((IntIterator) it).nextInt());
                String string = jSONObject2.getString("Id");
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String string2 = jSONObject2.getString(PDAnnotationMarkup.RT_GROUP);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                String string3 = jSONObject2.getString(TextFieldImplKt.LabelId);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                String string4 = jSONObject2.getString("Display");
                Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                String string5 = jSONObject2.getString("Role");
                Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                arrayList.add(new Item(string, string2, string3, string4, string5, jSONObject2.getBoolean("Required")));
            }
            this.items = arrayList;
            JSONArray jSONArray2 = this.catalog.getJSONArray("styles");
            IntRange intRangeUntil2 = RangesKt.until(0, jSONArray2.length());
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil2, 10));
            Iterator<Integer> it2 = intRangeUntil2.iterator();
            while (it2.hasNext()) {
                arrayList2.add(jSONArray2.getString(((IntIterator) it2).nextInt()));
            }
            this.styles = arrayList2;
            JSONObject jSONObject3 = this.catalog.getJSONObject("prototypes");
            Iterator<String> itKeys = jSONObject3.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            Sequence<String> sequenceAsSequence = SequencesKt.asSequence(itKeys);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (String str : sequenceAsSequence) {
                JSONArray jSONArray3 = jSONObject3.getJSONArray(str);
                IntRange intRangeUntil3 = RangesKt.until(0, jSONArray3.length());
                ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil3, 10));
                Iterator<Integer> it3 = intRangeUntil3.iterator();
                while (it3.hasNext()) {
                    JSONArray jSONArray4 = jSONArray3.getJSONArray(((IntIterator) it3).nextInt());
                    arrayList3.add(new PenPoint((float) jSONArray4.getDouble(0), (float) jSONArray4.getDouble(1)));
                }
                Pair pairM451to = TuplesKt.m451to(str, arrayList3);
                linkedHashMap.put(pairM451to.getFirst(), pairM451to.getSecond());
            }
            this.prototypes = linkedHashMap;
            this.groups = LazyKt.lazy(new Function0() { // from class: com.example.xie.workbench.fonts.ComponentComposer$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ComponentComposer.groups_delegate$lambda$9(this.f$0);
                }
            });
            this.templates = LazyKt.lazy(new Function0() { // from class: com.example.xie.workbench.fonts.ComponentComposer$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return IndexedFontReader.INSTANCE.asset(this.f$0.assets, "fonts/component-templates.wfont", "部件结构模板");
                }
            });
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(bufferedReader, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: compiled from: ComponentComposer.kt */
    @Metadata(m443d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001BU\u0012\u0018\u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\n\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\u0005\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u001c\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\bHÆ\u0003J\u000f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00040\nHÆ\u0003J\u000f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\b0\u0005HÆ\u0003J\t\u0010 \u001a\u00020\rHÆ\u0003J\t\u0010!\u001a\u00020\rHÆ\u0003Jc\u0010\"\u001a\u00020\u00002\u001a\b\u0002\u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\n2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\u00052\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\rHÆ\u0001J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020\rHÖ\u0001J\t\u0010'\u001a\u00020\bHÖ\u0001R#\u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u000e\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001a¨\u0006("}, m444d2 = {"Lcom/example/xie/workbench/fonts/ComponentComposer$Result;", "", "glyphs", "", "", "", "Lcom/example/xie/workbench/writing/PenStroke;", "missing", "", "review", "", "issues", "componentCount", "", "strokeCount", "<init>", "(Ljava/util/Map;Ljava/lang/String;Ljava/util/Set;Ljava/util/List;II)V", "getGlyphs", "()Ljava/util/Map;", "getMissing", "()Ljava/lang/String;", "getReview", "()Ljava/util/Set;", "getIssues", "()Ljava/util/List;", "getComponentCount", "()I", "getStrokeCount", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    public static final /* data */ class Result {
        public static final int $stable = 8;
        private final int componentCount;
        private final Map<Character, List<PenStroke>> glyphs;
        private final List<String> issues;
        private final String missing;
        private final Set<Character> review;
        private final int strokeCount;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Result copy$default(Result result, Map map, String str, Set set, List list, int i, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                map = result.glyphs;
            }
            if ((i3 & 2) != 0) {
                str = result.missing;
            }
            if ((i3 & 4) != 0) {
                set = result.review;
            }
            if ((i3 & 8) != 0) {
                list = result.issues;
            }
            if ((i3 & 16) != 0) {
                i = result.componentCount;
            }
            if ((i3 & 32) != 0) {
                i2 = result.strokeCount;
            }
            int i4 = i;
            int i5 = i2;
            return result.copy(map, str, set, list, i4, i5);
        }

        public final Map<Character, List<PenStroke>> component1() {
            return this.glyphs;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getMissing() {
            return this.missing;
        }

        public final Set<Character> component3() {
            return this.review;
        }

        public final List<String> component4() {
            return this.issues;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final int getComponentCount() {
            return this.componentCount;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final int getStrokeCount() {
            return this.strokeCount;
        }

        public final Result copy(Map<Character, ? extends List<PenStroke>> glyphs, String missing, Set<Character> review, List<String> issues, int componentCount, int strokeCount) {
            Intrinsics.checkNotNullParameter(glyphs, "glyphs");
            Intrinsics.checkNotNullParameter(missing, "missing");
            Intrinsics.checkNotNullParameter(review, "review");
            Intrinsics.checkNotNullParameter(issues, "issues");
            return new Result(glyphs, missing, review, issues, componentCount, strokeCount);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Result)) {
                return false;
            }
            Result result = (Result) other;
            return Intrinsics.areEqual(this.glyphs, result.glyphs) && Intrinsics.areEqual(this.missing, result.missing) && Intrinsics.areEqual(this.review, result.review) && Intrinsics.areEqual(this.issues, result.issues) && this.componentCount == result.componentCount && this.strokeCount == result.strokeCount;
        }

        public int hashCode() {
            return (((((((((this.glyphs.hashCode() * 31) + this.missing.hashCode()) * 31) + this.review.hashCode()) * 31) + this.issues.hashCode()) * 31) + Integer.hashCode(this.componentCount)) * 31) + Integer.hashCode(this.strokeCount);
        }

        public String toString() {
            return "Result(glyphs=" + this.glyphs + ", missing=" + this.missing + ", review=" + this.review + ", issues=" + this.issues + ", componentCount=" + this.componentCount + ", strokeCount=" + this.strokeCount + ")";
        }

        /* JADX WARN: Multi-variable type inference failed */
        public Result(Map<Character, ? extends List<PenStroke>> glyphs, String missing, Set<Character> review, List<String> issues, int i, int i2) {
            Intrinsics.checkNotNullParameter(glyphs, "glyphs");
            Intrinsics.checkNotNullParameter(missing, "missing");
            Intrinsics.checkNotNullParameter(review, "review");
            Intrinsics.checkNotNullParameter(issues, "issues");
            this.glyphs = glyphs;
            this.missing = missing;
            this.review = review;
            this.issues = issues;
            this.componentCount = i;
            this.strokeCount = i2;
        }

        public final int getComponentCount() {
            return this.componentCount;
        }

        public final Map<Character, List<PenStroke>> getGlyphs() {
            return this.glyphs;
        }

        public final List<String> getIssues() {
            return this.issues;
        }

        public final String getMissing() {
            return this.missing;
        }

        public final Set<Character> getReview() {
            return this.review;
        }

        public final int getStrokeCount() {
            return this.strokeCount;
        }
    }

    public final String getVersion() {
        return this.version;
    }

    public final List<Item> getItems() {
        return this.items;
    }

    public final List<String> getStyles() {
        return this.styles;
    }

    private final JSONObject getGroups() {
        return (JSONObject) this.groups.getValue();
    }

    static final JSONObject groups_delegate$lambda$9(ComponentComposer componentComposer) throws IOException {
        InputStream inputStreamOpen = componentComposer.assets.open("fonts/component-groups.json");
        Intrinsics.checkNotNullExpressionValue(inputStreamOpen, "open(...)");
        Reader inputStreamReader = new InputStreamReader(inputStreamOpen, Charsets.UTF_8);
        BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
        try {
            String text = TextStreamsKt.readText(bufferedReader);
            CloseableKt.closeFinally(bufferedReader, null);
            return new JSONObject(text);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(bufferedReader, th);
                throw th2;
            }
        }
    }

    private final GfontData getTemplates() {
        return (GfontData) this.templates.getValue();
    }

    public final List<String> missingRequired(Map<String, ? extends List<PenStroke>> samples) {
        Intrinsics.checkNotNullParameter(samples, "samples");
        List<Item> list = this.items;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            Item item = (Item) obj;
            if (item.getRequired() && !samples.containsKey(item.getId())) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(((Item) it.next()).getId());
        }
        return arrayList3;
    }

    public final Map<Character, List<PenStroke>> whole(Map<String, ? extends List<PenStroke>> samples) {
        Intrinsics.checkNotNullParameter(samples, "samples");
        List<Item> list = this.items;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            Item item = (Item) obj;
            if (item.getDisplay().length() == 1 && CollectionsKt.listOf((Object[]) new String[]{"literal", "calibration", "standalone"}).contains(item.getRole()) && samples.containsKey(item.getId())) {
                arrayList.add(obj);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj2 : arrayList) {
            Character chValueOf = Character.valueOf(StringsKt.single(((Item) obj2).getDisplay()));
            Object obj3 = linkedHashMap.get(chValueOf);
            if (obj3 == null) {
                obj3 = (List) new ArrayList();
                linkedHashMap.put(chValueOf, obj3);
            }
            ((List) obj3).add(obj2);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt.mapCapacity(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Object key = entry.getKey();
            Iterator it = ((List) entry.getValue()).iterator();
            if (!it.hasNext()) {
                throw new NoSuchElementException();
            }
            Object next = it.next();
            if (it.hasNext()) {
                int i = !Intrinsics.areEqual(((Item) next).getRole(), "calibration") ? 1 : 0;
                do {
                    Object next2 = it.next();
                    int i2 = !Intrinsics.areEqual(((Item) next2).getRole(), "calibration") ? 1 : 0;
                    i = i;
                    if (i > i2) {
                        next = next2;
                        i = i2;
                    }
                } while (it.hasNext());
            }
            linkedHashMap2.put(key, (List) MapsKt.getValue(samples, ((Item) next).getId()));
        }
        return linkedHashMap2;
    }

    private final List<PenStroke> template(char c) {
        return GlyphGeometry.INSTANCE.build(getTemplates().getGlyphs().get(Character.valueOf(c)), 0.0f, 1.0f, 1.0f, 1.0f, (192 & 32) != 0, (192 & 64) != 0 ? null : null, (192 & 128) != 0 ? null : null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Result generate$default(ComponentComposer componentComposer, Map map, String str, int i, Function2 function2, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            function2 = new Function2() { // from class: com.example.xie.workbench.fonts.ComponentComposer$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    ((Integer) obj2).intValue();
                    ((Integer) obj3).intValue();
                    return Unit.INSTANCE;
                }
            };
        }
        return componentComposer.generate(map, str, i, function2);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x03a0  */
    /* JADX WARN: Code duplicated, block: B:104:0x03aa  */
    /* JADX WARN: Code duplicated, block: B:106:0x03c5  */
    /* JADX WARN: Code duplicated, block: B:112:0x03e1 A[EDGE_INSN: B:112:0x03e1->B:113:0x03eb BREAK  A[LOOP:9: B:102:0x03a4->B:111:0x03d8], PHI: r6 r7 r12
      0x03e1: PHI (r6v16 int) = (r6v6 int), (r6v30 int), (r6v6 int) binds: [B:95:0x038c, B:222:0x03e1, B:99:0x039d] A[DONT_GENERATE, DONT_INLINE]
      0x03e1: PHI (r7v15 java.util.LinkedHashMap) = (r7v8 java.util.LinkedHashMap), (r7v30 java.util.LinkedHashMap), (r7v8 java.util.LinkedHashMap) binds: [B:95:0x038c, B:222:0x03e1, B:99:0x039d] A[DONT_GENERATE, DONT_INLINE]
      0x03e1: PHI (r12v10 int) = (r12v8 int), (r12v24 int), (r12v8 int) binds: [B:95:0x038c, B:222:0x03e1, B:99:0x039d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:116:0x0402  */
    /* JADX WARN: Code duplicated, block: B:118:0x040f  */
    /* JADX WARN: Code duplicated, block: B:123:0x0427  */
    /* JADX WARN: Code duplicated, block: B:124:0x042b  */
    /* JADX WARN: Code duplicated, block: B:129:0x044b  */
    /* JADX WARN: Code duplicated, block: B:134:0x047c A[LOOP:12: B:132:0x0476->B:134:0x047c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:141:0x04a7  */
    /* JADX WARN: Code duplicated, block: B:143:0x04af  */
    /* JADX WARN: Code duplicated, block: B:222:0x03e1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:224:0x03d8 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:232:0x036b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:233:0x0465 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:234:0x0499 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:236:0x0445 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:237:0x0445 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:241:0x04b2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:96:0x038e  */
    public final Result generate(Map<String, ? extends List<PenStroke>> samples, String characters, int style, Function2<? super Integer, ? super Integer, Unit> progress) throws JSONException, IOException {
        boolean z;
        boolean z2;
        Iterator it;
        LinkedHashSet linkedHashSet;
        int i;
        int i2;
        ArrayList arrayList;
        JSONArray jSONArray;
        LinkedHashMap linkedHashMap;
        int i3;
        LinkedHashMap linkedHashMap2;
        int i4;
        final String string;
        char cFirst;
        boolean z3;
        ArrayList arrayList2;
        Iterator it2;
        List<PenStroke> list;
        ArrayList arrayList3;
        Iterator it3;
        List<PenStroke> listPlacePart;
        int i5;
        Item item;
        boolean z4;
        List<Item> list2;
        Iterator it4;
        Item item2;
        int i6 = style;
        Intrinsics.checkNotNullParameter(samples, "samples");
        Intrinsics.checkNotNullParameter(characters, "characters");
        Intrinsics.checkNotNullParameter(progress, "progress");
        if (i6 < 0 || i6 >= this.styles.size()) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        validate(samples);
        if (!missingRequired(samples).isEmpty()) {
            throw new IllegalArgumentException("请先录齐160项字根".toString());
        }
        Map<Character, List<PenStroke>> mapWhole = whole(samples);
        HandwritingStyle handwritingStyle = HandwritingStyle.INSTANCE;
        Set<Character> setKeySet = mapWhole.keySet();
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(setKeySet, 10)), 16));
        for (Object obj : setKeySet) {
            linkedHashMap3.put(obj, template(((Character) obj).charValue()));
        }
        HandwritingStyle.Profile profile = handwritingStyle.profile(mapWhole, linkedHashMap3);
        LinkedHashMap linkedHashMap4 = new LinkedHashMap();
        ArrayList arrayList4 = new ArrayList();
        List<Item> list3 = this.items;
        ArrayList arrayList5 = new ArrayList();
        for (Object obj2 : list3) {
            Item item3 = (Item) obj2;
            if (Intrinsics.areEqual(item3.getRole(), "stroke") && samples.containsKey(item3.getId())) {
                arrayList5.add(obj2);
            }
        }
        Iterator it5 = arrayList5.iterator();
        while (true) {
            z = true;
            if (!it5.hasNext()) {
                break;
            }
            Item item4 = (Item) it5.next();
            List list4 = (List) MapsKt.getValue(samples, item4.getId());
            String strRemovePrefix = StringsKt.removePrefix(item4.getId(), (CharSequence) "stroke.");
            if (list4.size() != 1 || shapeDistance(((PenStroke) list4.get(0)).getPoints(), (List) MapsKt.getValue(this.prototypes, strRemovePrefix)) > 0.3f) {
                arrayList4.add(item4.getLabel() + "：笔数或方向不匹配，未用于替换");
            } else {
                linkedHashMap4.put(strRemovePrefix, ((PenStroke) list4.get(0)).getPoints());
            }
        }
        List<Item> list5 = this.items;
        ArrayList arrayList6 = new ArrayList();
        Iterator<T> it6 = list5.iterator();
        while (true) {
            z2 = z;
            if (!it6.hasNext()) {
                break;
            }
            Object next = it6.next();
            Item item5 = (Item) next;
            if (StringsKt.startsWith$default(item5.getId(), "part.", false, 2, (Object) null) && samples.containsKey(item5.getId())) {
                arrayList6.add(next);
            }
            z = z2;
        }
        ArrayList arrayList7 = arrayList6;
        LinkedHashMap linkedHashMap5 = new LinkedHashMap();
        StringBuilder sb = new StringBuilder();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        String str = characters;
        StringBuilder sb2 = new StringBuilder();
        int length = str.length();
        int i7 = 0;
        while (i7 < length) {
            ArrayList arrayList8 = arrayList7;
            char cCharAt = str.charAt(i7);
            if (!CharsKt.isWhitespace(cCharAt) && !Character.isISOControl(cCharAt) && !CharsKt.isSurrogate(cCharAt)) {
                sb2.append(cCharAt);
            }
            i7++;
            arrayList7 = arrayList8;
        }
        ArrayList arrayList9 = arrayList7;
        List listDistinct = CollectionsKt.distinct(CollectionsKt.plus((Collection) StringsKt.toList(sb2.toString()), (Iterable) mapWhole.keySet()));
        Iterator it7 = listDistinct.iterator();
        boolean z5 = z2;
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        while (it7.hasNext()) {
            i9++;
            z5 = z5;
            char cCharValue = ((Character) it7.next()).charValue();
            FontWorkCancellationKt.checkFontWorkCancellation();
            listDistinct = listDistinct;
            if (mapWhole.containsKey(Character.valueOf(cCharValue))) {
                it = it7;
                linkedHashMap5.put(Character.valueOf(cCharValue), MapsKt.getValue(mapWhole, Character.valueOf(cCharValue)));
                linkedHashSet = linkedHashSet2;
                i = i8;
                i2 = i9;
                arrayList = arrayList4;
            } else {
                it = it7;
                List<PenStroke> listTemplate = template(cCharValue);
                if (listTemplate.isEmpty()) {
                    sb.append(cCharValue);
                    it7 = it;
                } else {
                    JSONObject jSONObjectOptJSONObject = getGroups().optJSONObject(String.valueOf(cCharValue));
                    JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optJSONArray("kinds") : null;
                    List<PenStroke> listLayoutStyle = layoutStyle(HandwritingStyle.INSTANCE.apply(listTemplate, profile, cCharValue), i6);
                    List<PenStroke> list6 = listLayoutStyle;
                    List mutableList = CollectionsKt.toMutableList((Collection) list6);
                    int size = listLayoutStyle.size();
                    boolean[] zArr = new boolean[size];
                    if (jSONObjectOptJSONObject == null || (jSONArray = jSONObjectOptJSONObject.optJSONArray("groups")) == null) {
                        jSONArray = new JSONArray();
                    }
                    linkedHashSet = linkedHashSet2;
                    IntRange intRangeUntil = RangesKt.until(0, jSONArray.length());
                    i = i8;
                    ArrayList arrayList10 = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil, 10));
                    Iterator<Integer> it8 = intRangeUntil.iterator();
                    while (it8.hasNext()) {
                        arrayList10.add(jSONArray.getJSONObject(((IntIterator) it8).nextInt()));
                    }
                    Iterator it9 = CollectionsKt.sortedWith(arrayList10, new Comparator() { // from class: com.example.xie.workbench.fonts.ComponentComposer$generate$$inlined$sortedByDescending$1
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.util.Comparator
                        public final int compare(T t, T t2) {
                            return ComparisonsKt.compareValues(Integer.valueOf(((JSONObject) t2).getJSONArray("indices").length()), Integer.valueOf(((JSONObject) t).getJSONArray("indices").length()));
                        }
                    }).iterator();
                    int size2 = 0;
                    while (it9.hasNext()) {
                        JSONObject jSONObject = (JSONObject) it9.next();
                        JSONArray jSONArray2 = jSONObject.getJSONArray("indices");
                        it9 = it9;
                        IntRange intRangeUntil2 = RangesKt.until(0, jSONArray2.length());
                        int i11 = size2;
                        ArrayList arrayList11 = arrayList4;
                        ArrayList arrayList12 = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil2, 10));
                        Iterator<Integer> it10 = intRangeUntil2.iterator();
                        while (it10.hasNext()) {
                            arrayList12.add(Integer.valueOf(jSONArray2.getInt(((IntIterator) it10).nextInt())));
                        }
                        ArrayList arrayList13 = arrayList12;
                        ArrayList arrayList14 = arrayList13;
                        if ((arrayList14 instanceof Collection) && arrayList14.isEmpty()) {
                            string = jSONObject.getString("role");
                            String string2 = jSONObject.getString("character");
                            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                            cFirst = StringsKt.first(string2);
                            if (!Intrinsics.areEqual(string, "standalone")) {
                                i3 = size;
                                linkedHashMap2 = linkedHashMap4;
                                i4 = i9;
                                z3 = false;
                                break;
                            }
                            list2 = this.items;
                            if (!(list2 instanceof Collection)) {
                                it4 = list2.iterator();
                                while (true) {
                                    if (!it4.hasNext()) {
                                        i3 = size;
                                        linkedHashMap2 = linkedHashMap4;
                                        i4 = i9;
                                        z3 = false;
                                        break;
                                    }
                                    item2 = (Item) it4.next();
                                    Iterator it11 = it4;
                                    i3 = size;
                                    linkedHashMap2 = linkedHashMap4;
                                    i4 = i9;
                                    if (!StringsKt.startsWith$default(item2.getId(), "part.", false, 2, (Object) null)) {
                                    }
                                    size = i3;
                                    linkedHashMap4 = linkedHashMap2;
                                    it4 = it11;
                                    i9 = i4;
                                }
                            } else {
                                it4 = list2.iterator();
                                while (true) {
                                    if (!it4.hasNext()) {
                                        i3 = size;
                                        linkedHashMap2 = linkedHashMap4;
                                        i4 = i9;
                                        z3 = false;
                                        break;
                                    }
                                    item2 = (Item) it4.next();
                                    Iterator it12 = it4;
                                    i3 = size;
                                    linkedHashMap2 = linkedHashMap4;
                                    i4 = i9;
                                    if (!StringsKt.startsWith$default(item2.getId(), "part.", false, 2, (Object) null)) {
                                    }
                                    size = i3;
                                    linkedHashMap4 = linkedHashMap2;
                                    it4 = it12;
                                    i9 = i4;
                                }
                            }
                            arrayList2 = new ArrayList();
                            for (Object obj3 : arrayList9) {
                                item = (Item) obj3;
                                if (generate$equivalent(cFirst, string, item)) {
                                    z4 = z3;
                                    if (!Intrinsics.areEqual(item.getRole(), string)) {
                                        arrayList2.add(obj3);
                                    } else {
                                        arrayList2.add(obj3);
                                    }
                                } else {
                                    z4 = z3;
                                }
                                z3 = z4;
                            }
                            it2 = CollectionsKt.sortedWith(arrayList2, new Comparator() { // from class: com.example.xie.workbench.fonts.ComponentComposer$generate$$inlined$sortedBy$1
                                /* JADX WARN: Multi-variable type inference failed */
                                @Override // java.util.Comparator
                                public final int compare(T t, T t2) {
                                    return ComparisonsKt.compareValues(Integer.valueOf(!Intrinsics.areEqual(((ComponentComposer.Item) t).getRole(), string) ? 1 : 0), Integer.valueOf(!Intrinsics.areEqual(((ComponentComposer.Item) t2).getRole(), string) ? 1 : 0));
                                }
                            }).iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    list = (List) MapsKt.getValue(samples, ((Item) it2.next()).getId());
                                    if (list.size() == arrayList13.size()) {
                                        arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList14, 10));
                                        it3 = arrayList14.iterator();
                                        while (it3.hasNext()) {
                                            arrayList3.add(listLayoutStyle.get(((Number) it3.next()).intValue()));
                                        }
                                        listPlacePart = placePart(list, arrayList3);
                                        if (listPlacePart == null) {
                                            i5 = 0;
                                            for (Object obj4 : listPlacePart) {
                                                int i12 = i5 + 1;
                                                if (i5 < 0) {
                                                    CollectionsKt.throwIndexOverflow();
                                                }
                                                mutableList.set(((Number) arrayList13.get(i5)).intValue(), (PenStroke) obj4);
                                                zArr[((Number) arrayList13.get(i5)).intValue()] = z5;
                                                i5 = i12;
                                            }
                                            size2 = i11 + listPlacePart.size();
                                            size = i3;
                                            linkedHashMap4 = linkedHashMap2;
                                        }
                                    }
                                } else {
                                    size = i3;
                                    linkedHashMap4 = linkedHashMap2;
                                    size2 = i11;
                                }
                            }
                        } else {
                            Iterator it13 = arrayList14.iterator();
                            while (true) {
                                if (it13.hasNext()) {
                                    int iIntValue = ((Number) it13.next()).intValue();
                                    if (iIntValue < 0 || iIntValue >= size || zArr[iIntValue]) {
                                        i3 = size;
                                        linkedHashMap2 = linkedHashMap4;
                                        i4 = i9;
                                    }
                                } else {
                                    string = jSONObject.getString("role");
                                    String string3 = jSONObject.getString("character");
                                    Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                                    cFirst = StringsKt.first(string3);
                                    if (!Intrinsics.areEqual(string, "standalone")) {
                                        i3 = size;
                                        linkedHashMap2 = linkedHashMap4;
                                        i4 = i9;
                                        z3 = false;
                                        break;
                                    }
                                    list2 = this.items;
                                    if (!(list2 instanceof Collection) && list2.isEmpty()) {
                                        i3 = size;
                                        linkedHashMap2 = linkedHashMap4;
                                        i4 = i9;
                                        z3 = false;
                                        break;
                                    }
                                    it4 = list2.iterator();
                                    while (true) {
                                        if (!it4.hasNext()) {
                                            i3 = size;
                                            linkedHashMap2 = linkedHashMap4;
                                            i4 = i9;
                                            z3 = false;
                                            break;
                                        }
                                        item2 = (Item) it4.next();
                                        Iterator it14 = it4;
                                        i3 = size;
                                        linkedHashMap2 = linkedHashMap4;
                                        i4 = i9;
                                        if (!StringsKt.startsWith$default(item2.getId(), "part.", false, 2, (Object) null) && Intrinsics.areEqual(item2.getRole(), string) && generate$equivalent(cFirst, string, item2)) {
                                            z3 = z5;
                                            break;
                                        }
                                        size = i3;
                                        linkedHashMap4 = linkedHashMap2;
                                        it4 = it14;
                                        i9 = i4;
                                    }
                                    arrayList2 = new ArrayList();
                                    while (r14.hasNext()) {
                                        item = (Item) obj3;
                                        if (generate$equivalent(cFirst, string, item)) {
                                            z4 = z3;
                                            if (!Intrinsics.areEqual(item.getRole(), string) || (Intrinsics.areEqual(item.getRole(), "standalone") && !z4)) {
                                                arrayList2.add(obj3);
                                            }
                                        } else {
                                            z4 = z3;
                                        }
                                        z3 = z4;
                                    }
                                    it2 = CollectionsKt.sortedWith(arrayList2, new Comparator() { // from class: com.example.xie.workbench.fonts.ComponentComposer$generate$$inlined$sortedBy$1
                                        /* JADX WARN: Multi-variable type inference failed */
                                        @Override // java.util.Comparator
                                        public final int compare(T t, T t2) {
                                            return ComparisonsKt.compareValues(Integer.valueOf(!Intrinsics.areEqual(((ComponentComposer.Item) t).getRole(), string) ? 1 : 0), Integer.valueOf(!Intrinsics.areEqual(((ComponentComposer.Item) t2).getRole(), string) ? 1 : 0));
                                        }
                                    }).iterator();
                                    while (true) {
                                        if (it2.hasNext()) {
                                            list = (List) MapsKt.getValue(samples, ((Item) it2.next()).getId());
                                            if (list.size() == arrayList13.size()) {
                                                arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList14, 10));
                                                it3 = arrayList14.iterator();
                                                while (it3.hasNext()) {
                                                    arrayList3.add(listLayoutStyle.get(((Number) it3.next()).intValue()));
                                                }
                                                listPlacePart = placePart(list, arrayList3);
                                                if (listPlacePart == null) {
                                                    i5 = 0;
                                                    while (r4.hasNext()) {
                                                        int i13 = i5 + 1;
                                                        if (i5 < 0) {
                                                            CollectionsKt.throwIndexOverflow();
                                                        }
                                                        mutableList.set(((Number) arrayList13.get(i5)).intValue(), (PenStroke) obj4);
                                                        zArr[((Number) arrayList13.get(i5)).intValue()] = z5;
                                                        i5 = i13;
                                                    }
                                                    size2 = i11 + listPlacePart.size();
                                                    size = i3;
                                                    linkedHashMap4 = linkedHashMap2;
                                                }
                                            }
                                        }
                                    }
                                }
                                size = i3;
                                linkedHashMap4 = linkedHashMap2;
                                size2 = i11;
                            }
                        }
                        arrayList4 = arrayList11;
                        i9 = i4;
                    }
                    int i14 = size;
                    LinkedHashMap linkedHashMap6 = linkedHashMap4;
                    int i15 = size2;
                    i2 = i9;
                    arrayList = arrayList4;
                    int size3 = list6.size();
                    int i16 = 0;
                    int i17 = 0;
                    while (i17 < size3) {
                        if (zArr[i17] || jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.isNull(i17)) {
                            linkedHashMap = linkedHashMap6;
                        } else {
                            linkedHashMap = linkedHashMap6;
                            List<PenPoint> list7 = (List) linkedHashMap.get(jSONArrayOptJSONArray.getString(i17));
                            if (list7 != null) {
                                List<PenPoint> listWarp = warp(list7, listLayoutStyle.get(i17).getPoints());
                                if (fits(listWarp, listLayoutStyle.get(i17).getPoints())) {
                                    mutableList.set(i17, new PenStroke(listWarp, null, null, 0, 14, null));
                                    zArr[i17] = z5;
                                    i16++;
                                }
                            }
                        }
                        i17++;
                        linkedHashMap6 = linkedHashMap;
                    }
                    linkedHashMap4 = linkedHashMap6;
                    if (i15 > 0) {
                        i++;
                    }
                    if (i16 > 0) {
                        i10++;
                    }
                    for (int i18 = 0; i18 < i14; i18++) {
                        if (!zArr[i18]) {
                            linkedHashSet.add(Character.valueOf(cCharValue));
                            break;
                        }
                    }
                    linkedHashMap5.put(Character.valueOf(cCharValue), mutableList);
                }
            }
            if (i2 % 25 == 0 || i2 == CollectionsKt.getLastIndex(listDistinct)) {
                progress.invoke(Integer.valueOf(i9), Integer.valueOf(listDistinct.size()));
            }
            i6 = style;
            it7 = it;
            mapWhole = mapWhole;
            sb = sb;
            profile = profile;
            linkedHashSet2 = linkedHashSet;
            i8 = i;
            arrayList4 = arrayList;
        }
        int i19 = i8;
        LinkedHashMap linkedHashMap7 = linkedHashMap5;
        String string4 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string4, "toString(...)");
        return new Result(linkedHashMap7, string4, linkedHashSet2, arrayList4, i19, i10);
    }

    private static final boolean generate$equivalent(char c, String str, Item item) {
        Character chFirstOrNull = StringsKt.firstOrNull(item.getDisplay());
        if (chFirstOrNull == null) {
            return false;
        }
        char cCharValue = chFirstOrNull.charValue();
        if (cCharValue == c) {
            return true;
        }
        if (Intrinsics.areEqual(str, "top")) {
            if (cCharValue == 11950 && c == 31481) {
                return true;
            }
            if (cCharValue == 33401 && c == 33400) {
                return true;
            }
        }
        return false;
    }

    static /* synthetic */ List resample$default(ComponentComposer componentComposer, List list, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 24;
        }
        return componentComposer.resample(list, i);
    }

    private final List<PenPoint> resample(List<PenPoint> points, int count) {
        float[] fArr = new float[points.size()];
        int size = points.size();
        for (int i = 1; i < size; i++) {
            int i2 = i - 1;
            fArr[i] = fArr[i2] + distance(points.get(i2), points.get(i));
        }
        IntRange intRangeUntil = RangesKt.until(0, count);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil, 10));
        Iterator<Integer> it = intRangeUntil.iterator();
        int i3 = 1;
        while (it.hasNext()) {
            float fLast = (ArraysKt.last(fArr) * ((IntIterator) it).nextInt()) / (count - 1);
            while (i3 < CollectionsKt.getLastIndex(points) && fArr[i3] < fLast) {
                i3++;
            }
            int i4 = i3 - 1;
            float f = fArr[i4];
            float fMax = (fLast - f) / Math.max(1.0E-6f, fArr[i3] - f);
            arrayList.add(new PenPoint(points.get(i4).getX() + ((points.get(i3).getX() - points.get(i4).getX()) * fMax), points.get(i4).getY() + ((points.get(i3).getY() - points.get(i4).getY()) * fMax)));
        }
        return arrayList;
    }

    private final float distance(PenPoint a, PenPoint b) {
        return (float) Math.sqrt(((a.getX() - b.getX()) * (a.getX() - b.getX())) + ((a.getY() - b.getY()) * (a.getY() - b.getY())));
    }

    private final List<PenPoint> normalize(List<PenPoint> points) {
        InkBounds inkBoundsBounds = GlyphGeometryKt.bounds(CollectionsKt.listOf(new PenStroke(points, null, null, 0, 14, null)));
        Intrinsics.checkNotNull(inkBoundsBounds);
        float right = inkBoundsBounds.getRight() - inkBoundsBounds.getLeft();
        float bottom = inkBoundsBounds.getBottom() - inkBoundsBounds.getTop();
        float fMax = Math.max(1.0E-4f, Math.max(right, bottom));
        List<PenPoint> listResample$default = resample$default(this, points, 0, 2, null);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listResample$default, 10));
        for (PenPoint penPoint : listResample$default) {
            arrayList.add(new PenPoint(((penPoint.getX() - inkBoundsBounds.getLeft()) - (right / 2.0f)) / fMax, ((penPoint.getY() - inkBoundsBounds.getTop()) - (bottom / 2.0f)) / fMax));
        }
        return arrayList;
    }

    private final float shapeDistance(List<PenPoint> a, List<PenPoint> b) {
        List<PenPoint> listNormalize = normalize(a);
        List<PenPoint> listNormalize2 = normalize(b);
        Iterator<T> it = listNormalize.iterator();
        Iterator<T> it2 = listNormalize2.iterator();
        ArrayList arrayList = new ArrayList(Math.min(CollectionsKt.collectionSizeOrDefault(listNormalize, 10), CollectionsKt.collectionSizeOrDefault(listNormalize2, 10)));
        while (it.hasNext() && it2.hasNext()) {
            arrayList.add(Float.valueOf(distance((PenPoint) it.next(), (PenPoint) it2.next())));
        }
        return (float) CollectionsKt.averageOfFloat(arrayList);
    }

    private final List<PenStroke> placePart(List<PenStroke> actual, List<PenStroke> slots) {
        final InkBounds inkBoundsBounds;
        final InkBounds inkBoundsBounds2 = GlyphGeometryKt.bounds(actual);
        if (inkBoundsBounds2 == null || (inkBoundsBounds = GlyphGeometryKt.bounds(slots)) == null) {
            return null;
        }
        final float right = inkBoundsBounds2.getRight() - inkBoundsBounds2.getLeft();
        final float bottom = inkBoundsBounds2.getBottom() - inkBoundsBounds2.getTop();
        final float right2 = inkBoundsBounds.getRight() - inkBoundsBounds.getLeft();
        final float bottom2 = inkBoundsBounds.getBottom() - inkBoundsBounds.getTop();
        if (right >= 0.015f && bottom >= 0.015f) {
            List<PenStroke> listTransform = GlyphGeometryKt.transform(actual, new Function1() { // from class: com.example.xie.workbench.fonts.ComponentComposer$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ComponentComposer.placePart$lambda$47(inkBoundsBounds, inkBoundsBounds2, right2, right, bottom2, bottom, (PenPoint) obj);
                }
            });
            float f = 0.0f;
            for (Pair pair : CollectionsKt.zip(listTransform, slots)) {
                PenStroke penStroke = (PenStroke) pair.component1();
                PenStroke penStroke2 = (PenStroke) pair.component2();
                List listResample$default = resample$default(this, penStroke.getPoints(), 0, 2, null);
                List listResample$default2 = resample$default(this, penStroke2.getPoints(), 0, 2, null);
                Iterator it = listResample$default.iterator();
                Iterator it2 = listResample$default2.iterator();
                ArrayList arrayList = new ArrayList(Math.min(CollectionsKt.collectionSizeOrDefault(listResample$default, 10), CollectionsKt.collectionSizeOrDefault(listResample$default2, 10)));
                while (it.hasNext() && it2.hasNext()) {
                    arrayList.add(Float.valueOf(distance((PenPoint) it.next(), (PenPoint) it2.next())));
                }
                float fAverageOfFloat = ((float) CollectionsKt.averageOfFloat(arrayList)) / Math.max(0.05f, Math.max(right2, bottom2));
                if (fAverageOfFloat > 0.32f) {
                    return null;
                }
                f += fAverageOfFloat;
            }
            if (f / listTransform.size() <= 0.2f) {
                return listTransform;
            }
        }
        return null;
    }

    static final PenPoint placePart$lambda$47(InkBounds inkBounds, InkBounds inkBounds2, float f, float f2, float f3, float f4, PenPoint it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new PenPoint(inkBounds.getLeft() + (((it.getX() - inkBounds2.getLeft()) * f) / f2), inkBounds.getTop() + (((it.getY() - inkBounds2.getTop()) * f3) / f4));
    }

    private final List<PenPoint> warp(List<PenPoint> actual, List<PenPoint> slot) {
        InkBounds inkBoundsBounds = GlyphGeometryKt.bounds(CollectionsKt.listOf(new PenStroke(actual, null, null, 0, 14, null)));
        Intrinsics.checkNotNull(inkBoundsBounds);
        InkBounds inkBoundsBounds2 = GlyphGeometryKt.bounds(CollectionsKt.listOf(new PenStroke(slot, null, null, 0, 14, null)));
        Intrinsics.checkNotNull(inkBoundsBounds2);
        float right = inkBoundsBounds.getRight() - inkBoundsBounds.getLeft();
        float bottom = inkBoundsBounds.getBottom() - inkBoundsBounds.getTop();
        float right2 = inkBoundsBounds2.getRight() - inkBoundsBounds2.getLeft();
        float bottom2 = inkBoundsBounds2.getBottom() - inkBoundsBounds2.getTop();
        float fMax = Math.max(right, Math.max(right, bottom) * 0.15f);
        float fMax2 = Math.max(bottom, Math.max(right, bottom) * 0.15f);
        float fMax3 = Math.max(right2, Math.max(right2, bottom2) * 0.15f);
        float fMax4 = Math.max(bottom2, Math.max(right2, bottom2) * 0.15f);
        List<PenPoint> listResample = resample(actual, RangesKt.coerceIn(actual.size(), 24, FeedbackClient.MAX_CONTACT));
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listResample, 10));
        for (PenPoint penPoint : listResample) {
            arrayList.add(new PenPoint(inkBoundsBounds2.getLeft() + (right2 / 2.0f) + ((((penPoint.getX() - inkBoundsBounds.getLeft()) - (right / 2.0f)) * fMax3) / fMax), inkBoundsBounds2.getTop() + (bottom2 / 2.0f) + ((((penPoint.getY() - inkBoundsBounds.getTop()) - (bottom / 2.0f)) * fMax4) / fMax2)));
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = arrayList2;
        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
        int i = 0;
        for (Object obj : arrayList3) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            PenPoint penPoint2 = (PenPoint) obj;
            float lastIndex = i / CollectionsKt.getLastIndex(arrayList2);
            float f = 1.0f - lastIndex;
            arrayList4.add(new PenPoint(penPoint2.getX() + ((((PenPoint) CollectionsKt.first((List) slot)).getX() - ((PenPoint) CollectionsKt.first((List) arrayList2)).getX()) * f) + ((((PenPoint) CollectionsKt.last((List) slot)).getX() - ((PenPoint) CollectionsKt.last((List) arrayList2)).getX()) * lastIndex), penPoint2.getY() + ((((PenPoint) CollectionsKt.first((List) slot)).getY() - ((PenPoint) CollectionsKt.first((List) arrayList2)).getY()) * f) + ((((PenPoint) CollectionsKt.last((List) slot)).getY() - ((PenPoint) CollectionsKt.last((List) arrayList2)).getY()) * lastIndex)));
            i = i2;
        }
        return arrayList4;
    }

    private final boolean fits(List<PenPoint> placed, List<PenPoint> slot) {
        InkBounds inkBoundsBounds = GlyphGeometryKt.bounds(CollectionsKt.listOf(new PenStroke(slot, null, null, 0, 14, null)));
        Intrinsics.checkNotNull(inkBoundsBounds);
        float fMax = (Math.max(inkBoundsBounds.getRight() - inkBoundsBounds.getLeft(), inkBoundsBounds.getBottom() - inkBoundsBounds.getTop()) * 0.12f) + 0.012f;
        List<PenPoint> list = placed;
        if ((list instanceof Collection) && list.isEmpty()) {
            return true;
        }
        for (PenPoint penPoint : list) {
            if (Math.abs(penPoint.getX()) > Float.MAX_VALUE || Math.abs(penPoint.getY()) > Float.MAX_VALUE) {
                return false;
            }
            float x = penPoint.getX();
            if (0.005f > x || x > 0.995f) {
                return false;
            }
            float y = penPoint.getY();
            if (0.005f > y || y > 0.995f) {
                return false;
            }
            float left = inkBoundsBounds.getLeft() - fMax;
            float right = inkBoundsBounds.getRight() + fMax;
            float x2 = penPoint.getX();
            if (left > x2 || x2 > right) {
                return false;
            }
            float top = inkBoundsBounds.getTop() - fMax;
            float bottom = inkBoundsBounds.getBottom() + fMax;
            float y2 = penPoint.getY();
            if (top > y2 || y2 > bottom) {
                return false;
            }
        }
        return true;
    }

    private final List<PenStroke> layoutStyle(List<PenStroke> glyph, int style) {
        final float f;
        final float f2;
        if (style != 1) {
            f = (style == 2 || style == 3) ? 0.94f : 1.0f;
        } else {
            f = 1.07f;
        }
        if (style != 2) {
            f2 = style != 3 ? 1.0f : 0.94f;
        } else {
            f2 = 1.05f;
        }
        final float f3 = style == 4 ? -0.055f : 0.0f;
        List<PenStroke> listTransform = GlyphGeometryKt.transform(glyph, new Function1() { // from class: com.example.xie.workbench.fonts.ComponentComposer$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ComponentComposer.layoutStyle$lambda$54(f, f3, f2, (PenPoint) obj);
            }
        });
        InkBounds inkBoundsBounds = GlyphGeometryKt.bounds(listTransform);
        if (inkBoundsBounds == null) {
            return listTransform;
        }
        float right = inkBoundsBounds.getRight() - inkBoundsBounds.getLeft();
        float bottom = inkBoundsBounds.getBottom() - inkBoundsBounds.getTop();
        final float fMin = Math.min(1.0f, 0.94f / Math.max(1.0E-4f, Math.max(right, bottom)));
        final float left = inkBoundsBounds.getLeft() + (right / 2.0f);
        final float top = inkBoundsBounds.getTop() + (bottom / 2.0f);
        float f4 = (right * fMin) / 2.0f;
        final float fMax = Math.max(f4 + 0.03f, Math.min(0.97f - f4, left));
        float f5 = (bottom * fMin) / 2.0f;
        final float fMax2 = Math.max(0.03f + f5, Math.min(0.97f - f5, top));
        return GlyphGeometryKt.transform(listTransform, new Function1() { // from class: com.example.xie.workbench.fonts.ComponentComposer$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ComponentComposer.layoutStyle$lambda$55(fMax, left, fMin, fMax2, top, (PenPoint) obj);
            }
        });
    }

    static final PenPoint layoutStyle$lambda$54(float f, float f2, float f3, PenPoint it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new PenPoint(((it.getX() - 0.5f) * f) + 0.5f + (f2 * (it.getY() - 0.5f)), ((it.getY() - 0.52f) * f3) + 0.52f);
    }

    static final PenPoint layoutStyle$lambda$55(float f, float f2, float f3, float f4, float f5, PenPoint it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new PenPoint(f + ((it.getX() - f2) * f3), f4 + ((it.getY() - f5) * f3));
    }

    public final void validate(Map<String, ? extends List<PenStroke>> samples) {
        Intrinsics.checkNotNullParameter(samples, "samples");
        loop0: for (Map.Entry<String, ? extends List<PenStroke>> entry : samples.entrySet()) {
            String key = entry.getKey();
            List<PenStroke> value = entry.getValue();
            List<Item> list = this.items;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    if (Intrinsics.areEqual(((Item) it.next()).getId(), key)) {
                        if (!value.isEmpty() && value.size() <= 64) {
                            Iterator<T> it2 = value.iterator();
                            int size = 0;
                            while (it2.hasNext()) {
                                size += ((PenStroke) it2.next()).getPoints().size();
                            }
                            if (size <= 12000) {
                                List<PenStroke> list2 = value;
                                if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                                    for (PenStroke penStroke : list2) {
                                        int size2 = penStroke.getPoints().size();
                                        if (2 <= size2 && size2 < 1201) {
                                            List<PenPoint> points = penStroke.getPoints();
                                            if (!(points instanceof Collection) || !points.isEmpty()) {
                                                for (PenPoint penPoint : points) {
                                                    if (Math.abs(penPoint.getX() - penStroke.getPoints().get(0).getX()) + Math.abs(penPoint.getY() - penStroke.getPoints().get(0).getY()) > 1.0E-4f) {
                                                        List<PenPoint> points2 = penStroke.getPoints();
                                                        if (!(points2 instanceof Collection) || !points2.isEmpty()) {
                                                            for (PenPoint penPoint2 : points2) {
                                                                if (Math.abs(penPoint2.getX()) > Float.MAX_VALUE || Math.abs(penPoint2.getY()) > Float.MAX_VALUE) {
                                                                    break loop0;
                                                                }
                                                                float x = penPoint2.getX();
                                                                if (0.0f > x || x > 1.0f) {
                                                                    break loop0;
                                                                }
                                                                float y = penPoint2.getY();
                                                                if (0.0f > y || y > 1.0f) {
                                                                    break loop0;
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        throw new IllegalArgumentException("字根笔画无效".toString());
                                    }
                                }
                            }
                        }
                        throw new IllegalArgumentException("Failed requirement.".toString());
                    }
                }
            }
            throw new IllegalArgumentException("未知字根项目".toString());
        }
    }
}
