package com.example.xie.workbench.fonts;

import android.content.res.AssetManager;
import androidx.compose.material3.internal.TextFieldImplKt;
import androidx.core.app.NotificationCompat;
import com.example.xie.workbench.auth.FeedbackClient;
import com.example.xie.workbench.fonts.ComponentComposer;
import com.example.xie.workbench.fonts.HandwritingStyle;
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
import org.json.JSONObject;

/* compiled from: ComponentComposer.kt */
@Metadata(m443d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\f\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001:\u0002DEB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J&\u0010!\u001a\b\u0012\u0004\u0012\u00020\t0\u000e2\u0018\u0010\"\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0\u000e0\u0015J \u0010$\u001a\u00020%2\u0018\u0010\"\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0\u000e0\u0015J2\u0010&\u001a\u0014\u0012\u0004\u0012\u00020'\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0\u000e0\u00152\u0018\u0010\"\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0\u000e0\u0015J\u0016\u0010(\u001a\b\u0012\u0004\u0012\u00020#0\u000e2\u0006\u0010)\u001a\u00020'H\u0002JL\u0010*\u001a\u00020+2\u0018\u0010\"\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0\u000e0\u00152\u0006\u0010,\u001a\u00020\t2\u0006\u0010-\u001a\u00020.2\u001a\b\u0002\u0010/\u001a\u0014\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020%00J&\u00101\u001a\b\u0012\u0004\u0012\u00020\u00160\u000e2\f\u00102\u001a\b\u0012\u0004\u0012\u00020\u00160\u000e2\b\b\u0002\u00103\u001a\u00020.H\u0002J\u0018\u00104\u001a\u0002052\u0006\u00106\u001a\u00020\u00162\u0006\u00107\u001a\u00020\u0016H\u0002J\u001c\u00108\u001a\b\u0012\u0004\u0012\u00020\u00160\u000e2\f\u00102\u001a\b\u0012\u0004\u0012\u00020\u00160\u000eH\u0002J$\u00109\u001a\u0002052\f\u00106\u001a\b\u0012\u0004\u0012\u00020\u00160\u000e2\f\u00107\u001a\b\u0012\u0004\u0012\u00020\u00160\u000eH\u0002J,\u0010:\u001a\n\u0012\u0004\u0012\u00020#\u0018\u00010\u000e2\f\u0010;\u001a\b\u0012\u0004\u0012\u00020#0\u000e2\f\u0010<\u001a\b\u0012\u0004\u0012\u00020#0\u000eH\u0002J*\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00160\u000e2\f\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00160\u000e2\f\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00160\u000eH\u0002J$\u0010?\u001a\u00020@2\f\u0010A\u001a\b\u0012\u0004\u0012\u00020\u00160\u000e2\f\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00160\u000eH\u0002J$\u0010B\u001a\b\u0012\u0004\u0012\u00020#0\u000e2\f\u0010C\u001a\b\u0012\u0004\u0012\u00020#0\u000e2\u0006\u0010-\u001a\u00020.H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\b\u001a\n \n*\u0004\u0018\u00010\t0\t¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001f\u0010\u0012\u001a\u0010\u0012\f\u0012\n \n*\u0004\u0018\u00010\t0\t0\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R(\u0010\u0014\u001a\u001c\u0012\f\u0012\n \n*\u0004\u0018\u00010\t0\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u000e0\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0017\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0018\u0010\u0019R\u001b\u0010\u001c\u001a\u00020\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010\u001b\u001a\u0004\b\u001e\u0010\u001f¨\u0006F"}, m444d2 = {"Lcom/example/xie/workbench/fonts/ComponentComposer;", "", "assets", "Landroid/content/res/AssetManager;", "<init>", "(Landroid/content/res/AssetManager;)V", "catalog", "Lorg/json/JSONObject;", "version", "", "kotlin.jvm.PlatformType", "getVersion", "()Ljava/lang/String;", "items", "", "Lcom/example/xie/workbench/fonts/ComponentComposer$Item;", "getItems", "()Ljava/util/List;", "styles", "getStyles", "prototypes", "", "Lcom/example/xie/workbench/writing/PenPoint;", "groups", "getGroups", "()Lorg/json/JSONObject;", "groups$delegate", "Lkotlin/Lazy;", "templates", "Lcom/example/xie/workbench/writing/GfontData;", "getTemplates", "()Lcom/example/xie/workbench/writing/GfontData;", "templates$delegate", "missingRequired", "samples", "Lcom/example/xie/workbench/writing/PenStroke;", "validate", "", "whole", "", "template", OperatorName.CURVE_TO, "generate", "Lcom/example/xie/workbench/fonts/ComponentComposer$Result;", "characters", "style", "", NotificationCompat.CATEGORY_PROGRESS, "Lkotlin/Function2;", "resample", "points", "count", "distance", "", PDPageLabelRange.STYLE_LETTERS_LOWER, OperatorName.CLOSE_FILL_NON_ZERO_AND_STROKE, "normalize", "shapeDistance", "placePart", "actual", "slots", "warp", "slot", "fits", "", "placed", "layoutStyle", "glyph", "Item", "Result", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class ComponentComposer {
    public static final int $stable = 8;
    private final AssetManager assets;
    private final JSONObject catalog;

    /* renamed from: groups$delegate, reason: from kotlin metadata */
    private final Lazy groups;
    private final List<Item> items;
    private final Map<String, List<PenPoint>> prototypes;
    private final List<String> styles;

    /* renamed from: templates$delegate, reason: from kotlin metadata */
    private final Lazy templates;
    private final String version;

    /* compiled from: ComponentComposer.kt */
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

        /* renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* renamed from: component2, reason: from getter */
        public final String getGroup() {
            return this.group;
        }

        /* renamed from: component3, reason: from getter */
        public final String getLabel() {
            return this.label;
        }

        /* renamed from: component4, reason: from getter */
        public final String getDisplay() {
            return this.display;
        }

        /* renamed from: component5, reason: from getter */
        public final String getRole() {
            return this.role;
        }

        /* renamed from: component6, reason: from getter */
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

    public ComponentComposer(AssetManager assets) {
        Intrinsics.checkNotNullParameter(assets, "assets");
        this.assets = assets;
        InputStream open = assets.open("fonts/component-catalog.json");
        Intrinsics.checkNotNullExpressionValue(open, "open(...)");
        Reader inputStreamReader = new InputStreamReader(open, Charsets.UTF_8);
        BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
        try {
            String readText = TextStreamsKt.readText(bufferedReader);
            CloseableKt.closeFinally(bufferedReader, null);
            JSONObject jSONObject = new JSONObject(readText);
            this.catalog = jSONObject;
            this.version = jSONObject.getString("version");
            JSONArray jSONArray = jSONObject.getJSONArray("items");
            IntRange until = RangesKt.until(0, jSONArray.length());
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(until, 10));
            Iterator<Integer> it = until.iterator();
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
            IntRange until2 = RangesKt.until(0, jSONArray2.length());
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(until2, 10));
            Iterator<Integer> it2 = until2.iterator();
            while (it2.hasNext()) {
                arrayList2.add(jSONArray2.getString(((IntIterator) it2).nextInt()));
            }
            this.styles = arrayList2;
            JSONObject jSONObject3 = this.catalog.getJSONObject("prototypes");
            Iterator<String> keys = jSONObject3.keys();
            Intrinsics.checkNotNullExpressionValue(keys, "keys(...)");
            Sequence<String> asSequence = SequencesKt.asSequence(keys);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (String str : asSequence) {
                JSONArray jSONArray3 = jSONObject3.getJSONArray(str);
                IntRange until3 = RangesKt.until(0, jSONArray3.length());
                ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(until3, 10));
                Iterator<Integer> it3 = until3.iterator();
                while (it3.hasNext()) {
                    JSONArray jSONArray4 = jSONArray3.getJSONArray(((IntIterator) it3).nextInt());
                    arrayList3.add(new PenPoint((float) jSONArray4.getDouble(0), (float) jSONArray4.getDouble(1)));
                }
                Pair m451to = TuplesKt.m451to(str, arrayList3);
                linkedHashMap.put(m451to.getFirst(), m451to.getSecond());
            }
            this.prototypes = linkedHashMap;
            this.groups = LazyKt.lazy(new Function0() { // from class: com.example.xie.workbench.fonts.ComponentComposer$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ComponentComposer.groups_delegate$lambda$9(ComponentComposer.this);
                }
            });
            this.templates = LazyKt.lazy(new Function0() { // from class: com.example.xie.workbench.fonts.ComponentComposer$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    GfontData asset;
                    asset = IndexedFontReader.INSTANCE.asset(ComponentComposer.this.assets, "fonts/component-templates.wfont", "部件结构模板");
                    return asset;
                }
            });
        } finally {
        }
    }

    /* compiled from: ComponentComposer.kt */
    @Metadata(m443d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001BU\u0012\u0018\u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\n\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\u0005\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u001c\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\bHÆ\u0003J\u000f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00040\nHÆ\u0003J\u000f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\b0\u0005HÆ\u0003J\t\u0010 \u001a\u00020\rHÆ\u0003J\t\u0010!\u001a\u00020\rHÆ\u0003Jc\u0010\"\u001a\u00020\u00002\u001a\b\u0002\u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\n2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\u00052\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\rHÆ\u0001J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020\rHÖ\u0001J\t\u0010'\u001a\u00020\bHÖ\u0001R#\u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u000e\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001a¨\u0006("}, m444d2 = {"Lcom/example/xie/workbench/fonts/ComponentComposer$Result;", "", "glyphs", "", "", "", "Lcom/example/xie/workbench/writing/PenStroke;", "missing", "", "review", "", "issues", "componentCount", "", "strokeCount", "<init>", "(Ljava/util/Map;Ljava/lang/String;Ljava/util/Set;Ljava/util/List;II)V", "getGlyphs", "()Ljava/util/Map;", "getMissing", "()Ljava/lang/String;", "getReview", "()Ljava/util/Set;", "getIssues", "()Ljava/util/List;", "getComponentCount", "()I", "getStrokeCount", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    public static final /* data */ class Result {
        public static final int $stable = 8;
        private final int componentCount;
        private final Map<Character, List<PenStroke>> glyphs;
        private final List<String> issues;
        private final String missing;
        private final Set<Character> review;
        private final int strokeCount;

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

        /* renamed from: component2, reason: from getter */
        public final String getMissing() {
            return this.missing;
        }

        public final Set<Character> component3() {
            return this.review;
        }

        public final List<String> component4() {
            return this.issues;
        }

        /* renamed from: component5, reason: from getter */
        public final int getComponentCount() {
            return this.componentCount;
        }

        /* renamed from: component6, reason: from getter */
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

    static final JSONObject groups_delegate$lambda$9(ComponentComposer componentComposer) {
        InputStream open = componentComposer.assets.open("fonts/component-groups.json");
        Intrinsics.checkNotNullExpressionValue(open, "open(...)");
        Reader inputStreamReader = new InputStreamReader(open, Charsets.UTF_8);
        BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
        try {
            String readText = TextStreamsKt.readText(bufferedReader);
            CloseableKt.closeFinally(bufferedReader, null);
            return new JSONObject(readText);
        } finally {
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
            Character valueOf = Character.valueOf(StringsKt.single(((Item) obj2).getDisplay()));
            Object obj3 = linkedHashMap.get(valueOf);
            if (obj3 == null) {
                obj3 = (List) new ArrayList();
                linkedHashMap.put(valueOf, obj3);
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
        return GlyphGeometry.build$default(GlyphGeometry.INSTANCE, getTemplates().getGlyphs().get(Character.valueOf(c)), 0.0f, 1.0f, 1.0f, 1.0f, false, null, null, 192, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Result generate$default(ComponentComposer componentComposer, Map map, String str, int i, Function2 function2, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            function2 = new Function2() { // from class: com.example.xie.workbench.fonts.ComponentComposer$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    Unit unit;
                    ((Integer) obj2).intValue();
                    ((Integer) obj3).intValue();
                    unit = Unit.INSTANCE;
                    return unit;
                }
            };
        }
        return componentComposer.generate(map, str, i, function2);
    }

    public final Result generate(Map<String, ? extends List<PenStroke>> samples, String characters, int style, Function2<? super Integer, ? super Integer, Unit> progress) {
        boolean z;
        boolean z2;
        Iterator it;
        Map<Character, List<PenStroke>> map;
        HandwritingStyle.Profile profile;
        StringBuilder sb;
        LinkedHashSet linkedHashSet;
        int i;
        int i2;
        ArrayList arrayList;
        JSONArray jSONArray;
        LinkedHashMap linkedHashMap;
        int i3;
        LinkedHashMap linkedHashMap2;
        int i4;
        boolean z3;
        boolean z4;
        int i5 = style;
        Intrinsics.checkNotNullParameter(samples, "samples");
        Intrinsics.checkNotNullParameter(characters, "characters");
        Intrinsics.checkNotNullParameter(progress, "progress");
        if (i5 < 0 || i5 >= this.styles.size()) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        validate(samples);
        if (!missingRequired(samples).isEmpty()) {
            throw new IllegalArgumentException("请先录齐160项字根".toString());
        }
        Map<Character, List<PenStroke>> whole = whole(samples);
        HandwritingStyle handwritingStyle = HandwritingStyle.INSTANCE;
        Set<Character> keySet = whole.keySet();
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(keySet, 10)), 16));
        for (Object obj : keySet) {
            linkedHashMap3.put(obj, template(((Character) obj).charValue()));
        }
        HandwritingStyle.Profile profile2 = handwritingStyle.profile(whole, linkedHashMap3);
        LinkedHashMap linkedHashMap4 = new LinkedHashMap();
        ArrayList arrayList2 = new ArrayList();
        List<Item> list = this.items;
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : list) {
            Item item = (Item) obj2;
            if (Intrinsics.areEqual(item.getRole(), "stroke") && samples.containsKey(item.getId())) {
                arrayList3.add(obj2);
            }
        }
        Iterator it2 = arrayList3.iterator();
        while (true) {
            z = true;
            if (!it2.hasNext()) {
                break;
            }
            Item item2 = (Item) it2.next();
            List list2 = (List) MapsKt.getValue(samples, item2.getId());
            String removePrefix = StringsKt.removePrefix(item2.getId(), (CharSequence) "stroke.");
            if (list2.size() != 1 || shapeDistance(((PenStroke) list2.get(0)).getPoints(), (List) MapsKt.getValue(this.prototypes, removePrefix)) > 0.3f) {
                arrayList2.add(item2.getLabel() + "：笔数或方向不匹配，未用于替换");
            } else {
                linkedHashMap4.put(removePrefix, ((PenStroke) list2.get(0)).getPoints());
            }
        }
        List<Item> list3 = this.items;
        ArrayList arrayList4 = new ArrayList();
        Iterator<T> it3 = list3.iterator();
        while (true) {
            z2 = z;
            if (!it3.hasNext()) {
                break;
            }
            Object next = it3.next();
            Item item3 = (Item) next;
            if (StringsKt.startsWith$default(item3.getId(), "part.", false, 2, (Object) null) && samples.containsKey(item3.getId())) {
                arrayList4.add(next);
            }
            z = z2;
        }
        ArrayList arrayList5 = arrayList4;
        LinkedHashMap linkedHashMap5 = new LinkedHashMap();
        StringBuilder sb2 = new StringBuilder();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        String str = characters;
        StringBuilder sb3 = new StringBuilder();
        int length = str.length();
        int i6 = 0;
        while (i6 < length) {
            ArrayList arrayList6 = arrayList5;
            char charAt = str.charAt(i6);
            if (!CharsKt.isWhitespace(charAt) && !Character.isISOControl(charAt) && !CharsKt.isSurrogate(charAt)) {
                sb3.append(charAt);
            }
            i6++;
            arrayList5 = arrayList6;
        }
        ArrayList arrayList7 = arrayList5;
        List distinct = CollectionsKt.distinct(CollectionsKt.plus((Collection) StringsKt.toList(sb3.toString()), (Iterable) whole.keySet()));
        Iterator it4 = distinct.iterator();
        boolean z5 = z2;
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        while (it4.hasNext()) {
            int i10 = i8 + 1;
            boolean z6 = z5;
            char charValue = ((Character) it4.next()).charValue();
            FontWorkCancellationKt.checkFontWorkCancellation();
            List list4 = distinct;
            if (whole.containsKey(Character.valueOf(charValue))) {
                it = it4;
                linkedHashMap5.put(Character.valueOf(charValue), MapsKt.getValue(whole, Character.valueOf(charValue)));
                map = whole;
                profile = profile2;
                sb = sb2;
                linkedHashSet = linkedHashSet2;
                i = i7;
                i2 = i8;
                arrayList = arrayList2;
            } else {
                it = it4;
                List<PenStroke> template = template(charValue);
                if (template.isEmpty()) {
                    sb2.append(charValue);
                    z5 = z6;
                    i8 = i10;
                    distinct = list4;
                    it4 = it;
                } else {
                    map = whole;
                    JSONObject optJSONObject = getGroups().optJSONObject(String.valueOf(charValue));
                    JSONArray optJSONArray = optJSONObject != null ? optJSONObject.optJSONArray("kinds") : null;
                    sb = sb2;
                    List<PenStroke> layoutStyle = layoutStyle(HandwritingStyle.INSTANCE.apply(template, profile2, charValue), i5);
                    List<PenStroke> list5 = layoutStyle;
                    List mutableList = CollectionsKt.toMutableList((Collection) list5);
                    profile = profile2;
                    int size = layoutStyle.size();
                    boolean[] zArr = new boolean[size];
                    if (optJSONObject == null || (jSONArray = optJSONObject.optJSONArray("groups")) == null) {
                        jSONArray = new JSONArray();
                    }
                    linkedHashSet = linkedHashSet2;
                    IntRange until = RangesKt.until(0, jSONArray.length());
                    i = i7;
                    ArrayList arrayList8 = new ArrayList(CollectionsKt.collectionSizeOrDefault(until, 10));
                    Iterator<Integer> it5 = until.iterator();
                    while (it5.hasNext()) {
                        arrayList8.add(jSONArray.getJSONObject(((IntIterator) it5).nextInt()));
                    }
                    Iterator it6 = CollectionsKt.sortedWith(arrayList8, new Comparator() { // from class: com.example.xie.workbench.fonts.ComponentComposer$generate$$inlined$sortedByDescending$1
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.util.Comparator
                        public final int compare(T t, T t2) {
                            return ComparisonsKt.compareValues(Integer.valueOf(((JSONObject) t2).getJSONArray("indices").length()), Integer.valueOf(((JSONObject) t).getJSONArray("indices").length()));
                        }
                    }).iterator();
                    int i11 = 0;
                    while (it6.hasNext()) {
                        JSONObject jSONObject = (JSONObject) it6.next();
                        JSONArray jSONArray2 = jSONObject.getJSONArray("indices");
                        Iterator it7 = it6;
                        IntRange until2 = RangesKt.until(0, jSONArray2.length());
                        int i12 = i11;
                        ArrayList arrayList9 = arrayList2;
                        ArrayList arrayList10 = new ArrayList(CollectionsKt.collectionSizeOrDefault(until2, 10));
                        Iterator<Integer> it8 = until2.iterator();
                        while (it8.hasNext()) {
                            arrayList10.add(Integer.valueOf(jSONArray2.getInt(((IntIterator) it8).nextInt())));
                        }
                        ArrayList arrayList11 = arrayList10;
                        ArrayList arrayList12 = arrayList11;
                        if (!(arrayList12 instanceof Collection) || !arrayList12.isEmpty()) {
                            Iterator it9 = arrayList12.iterator();
                            while (it9.hasNext()) {
                                int intValue = ((Number) it9.next()).intValue();
                                if (intValue < 0 || intValue >= size || zArr[intValue]) {
                                    i3 = size;
                                    linkedHashMap2 = linkedHashMap4;
                                    i4 = i8;
                                    break;
                                }
                            }
                        }
                        final String string = jSONObject.getString("role");
                        String string2 = jSONObject.getString("character");
                        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                        char first = StringsKt.first(string2);
                        if (!Intrinsics.areEqual(string, "standalone")) {
                            List<Item> list6 = this.items;
                            if (!(list6 instanceof Collection) || !list6.isEmpty()) {
                                Iterator it10 = list6.iterator();
                                while (it10.hasNext()) {
                                    Item item4 = (Item) it10.next();
                                    Iterator it11 = it10;
                                    i3 = size;
                                    linkedHashMap2 = linkedHashMap4;
                                    i4 = i8;
                                    if (StringsKt.startsWith$default(item4.getId(), "part.", false, 2, (Object) null) && Intrinsics.areEqual(item4.getRole(), string) && generate$equivalent(first, string, item4)) {
                                        z3 = z6;
                                        break;
                                    }
                                    size = i3;
                                    linkedHashMap4 = linkedHashMap2;
                                    it10 = it11;
                                    i8 = i4;
                                }
                            }
                        }
                        i3 = size;
                        linkedHashMap2 = linkedHashMap4;
                        i4 = i8;
                        z3 = false;
                        ArrayList arrayList13 = new ArrayList();
                        for (Object obj3 : arrayList7) {
                            Item item5 = (Item) obj3;
                            if (generate$equivalent(first, string, item5)) {
                                z4 = z3;
                                if (Intrinsics.areEqual(item5.getRole(), string) || (Intrinsics.areEqual(item5.getRole(), "standalone") && !z4)) {
                                    arrayList13.add(obj3);
                                }
                            } else {
                                z4 = z3;
                            }
                            z3 = z4;
                        }
                        Iterator it12 = CollectionsKt.sortedWith(arrayList13, new Comparator() { // from class: com.example.xie.workbench.fonts.ComponentComposer$generate$$inlined$sortedBy$1
                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // java.util.Comparator
                            public final int compare(T t, T t2) {
                                return ComparisonsKt.compareValues(Integer.valueOf(!Intrinsics.areEqual(((ComponentComposer.Item) t).getRole(), string) ? 1 : 0), Integer.valueOf(!Intrinsics.areEqual(((ComponentComposer.Item) t2).getRole(), string) ? 1 : 0));
                            }
                        }).iterator();
                        while (it12.hasNext()) {
                            List<PenStroke> list7 = (List) MapsKt.getValue(samples, ((Item) it12.next()).getId());
                            if (list7.size() == arrayList11.size()) {
                                ArrayList arrayList14 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList12, 10));
                                Iterator it13 = arrayList12.iterator();
                                while (it13.hasNext()) {
                                    arrayList14.add(layoutStyle.get(((Number) it13.next()).intValue()));
                                }
                                List<PenStroke> placePart = placePart(list7, arrayList14);
                                if (placePart != null) {
                                    int i13 = 0;
                                    for (Object obj4 : placePart) {
                                        int i14 = i13 + 1;
                                        if (i13 < 0) {
                                            CollectionsKt.throwIndexOverflow();
                                        }
                                        mutableList.set(((Number) arrayList11.get(i13)).intValue(), (PenStroke) obj4);
                                        zArr[((Number) arrayList11.get(i13)).intValue()] = z6;
                                        i13 = i14;
                                    }
                                    i11 = i12 + placePart.size();
                                    size = i3;
                                    linkedHashMap4 = linkedHashMap2;
                                    it6 = it7;
                                    arrayList2 = arrayList9;
                                    i8 = i4;
                                }
                            }
                        }
                        size = i3;
                        linkedHashMap4 = linkedHashMap2;
                        it6 = it7;
                        i11 = i12;
                        arrayList2 = arrayList9;
                        i8 = i4;
                    }
                    int i15 = size;
                    LinkedHashMap linkedHashMap6 = linkedHashMap4;
                    int i16 = i11;
                    i2 = i8;
                    arrayList = arrayList2;
                    int size2 = list5.size();
                    int i17 = 0;
                    int i18 = 0;
                    while (i18 < size2) {
                        if (zArr[i18] || optJSONArray == null || optJSONArray.isNull(i18)) {
                            linkedHashMap = linkedHashMap6;
                        } else {
                            linkedHashMap = linkedHashMap6;
                            List<PenPoint> list8 = (List) linkedHashMap.get(optJSONArray.getString(i18));
                            if (list8 != null) {
                                List<PenPoint> warp = warp(list8, layoutStyle.get(i18).getPoints());
                                if (fits(warp, layoutStyle.get(i18).getPoints())) {
                                    mutableList.set(i18, new PenStroke(warp, null, null, 0, 14, null));
                                    zArr[i18] = z6;
                                    i17++;
                                }
                            }
                        }
                        i18++;
                        linkedHashMap6 = linkedHashMap;
                    }
                    linkedHashMap4 = linkedHashMap6;
                    if (i16 > 0) {
                        i++;
                    }
                    if (i17 > 0) {
                        i9++;
                    }
                    int i19 = 0;
                    while (true) {
                        if (i19 >= i15) {
                            break;
                        }
                        if (!zArr[i19]) {
                            linkedHashSet.add(Character.valueOf(charValue));
                            break;
                        }
                        i19++;
                    }
                    linkedHashMap5.put(Character.valueOf(charValue), mutableList);
                }
            }
            if (i2 % 25 == 0 || i2 == CollectionsKt.getLastIndex(list4)) {
                progress.invoke(Integer.valueOf(i10), Integer.valueOf(list4.size()));
            }
            z5 = z6;
            i5 = style;
            i8 = i10;
            distinct = list4;
            it4 = it;
            whole = map;
            sb2 = sb;
            profile2 = profile;
            linkedHashSet2 = linkedHashSet;
            i7 = i;
            arrayList2 = arrayList;
        }
        int i20 = i7;
        LinkedHashMap linkedHashMap7 = linkedHashMap5;
        String sb4 = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(sb4, "toString(...)");
        return new Result(linkedHashMap7, sb4, linkedHashSet2, arrayList2, i20, i9);
    }

    private static final boolean generate$equivalent(char c, String str, Item item) {
        Character firstOrNull = StringsKt.firstOrNull(item.getDisplay());
        if (firstOrNull == null) {
            return false;
        }
        char charValue = firstOrNull.charValue();
        if (charValue == c) {
            return true;
        }
        if (Intrinsics.areEqual(str, "top")) {
            if (charValue == 11950 && c == 31481) {
                return true;
            }
            if (charValue == 33401 && c == 33400) {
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
        IntRange until = RangesKt.until(0, count);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(until, 10));
        Iterator<Integer> it = until.iterator();
        int i3 = 1;
        while (it.hasNext()) {
            float last = (ArraysKt.last(fArr) * ((IntIterator) it).nextInt()) / (count - 1);
            while (i3 < CollectionsKt.getLastIndex(points) && fArr[i3] < last) {
                i3++;
            }
            int i4 = i3 - 1;
            float f = fArr[i4];
            float max = (last - f) / Math.max(1.0E-6f, fArr[i3] - f);
            arrayList.add(new PenPoint(points.get(i4).getX() + ((points.get(i3).getX() - points.get(i4).getX()) * max), points.get(i4).getY() + ((points.get(i3).getY() - points.get(i4).getY()) * max)));
        }
        return arrayList;
    }

    private final float distance(PenPoint a, PenPoint b) {
        return (float) Math.sqrt(((a.getX() - b.getX()) * (a.getX() - b.getX())) + ((a.getY() - b.getY()) * (a.getY() - b.getY())));
    }

    private final List<PenPoint> normalize(List<PenPoint> points) {
        InkBounds bounds = GlyphGeometryKt.bounds(CollectionsKt.listOf(new PenStroke(points, null, null, 0, 14, null)));
        Intrinsics.checkNotNull(bounds);
        float right = bounds.getRight() - bounds.getLeft();
        float bottom = bounds.getBottom() - bounds.getTop();
        float max = Math.max(1.0E-4f, Math.max(right, bottom));
        List<PenPoint> resample$default = resample$default(this, points, 0, 2, null);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(resample$default, 10));
        for (PenPoint penPoint : resample$default) {
            arrayList.add(new PenPoint(((penPoint.getX() - bounds.getLeft()) - (right / 2.0f)) / max, ((penPoint.getY() - bounds.getTop()) - (bottom / 2.0f)) / max));
        }
        return arrayList;
    }

    private final float shapeDistance(List<PenPoint> a, List<PenPoint> b) {
        List<PenPoint> normalize = normalize(a);
        List<PenPoint> normalize2 = normalize(b);
        Iterator<T> it = normalize.iterator();
        Iterator<T> it2 = normalize2.iterator();
        ArrayList arrayList = new ArrayList(Math.min(CollectionsKt.collectionSizeOrDefault(normalize, 10), CollectionsKt.collectionSizeOrDefault(normalize2, 10)));
        while (it.hasNext() && it2.hasNext()) {
            arrayList.add(Float.valueOf(distance((PenPoint) it.next(), (PenPoint) it2.next())));
        }
        return (float) CollectionsKt.averageOfFloat(arrayList);
    }

    private final List<PenStroke> placePart(List<PenStroke> actual, List<PenStroke> slots) {
        final InkBounds bounds;
        final InkBounds bounds2 = GlyphGeometryKt.bounds(actual);
        if (bounds2 == null || (bounds = GlyphGeometryKt.bounds(slots)) == null) {
            return null;
        }
        final float right = bounds2.getRight() - bounds2.getLeft();
        final float bottom = bounds2.getBottom() - bounds2.getTop();
        final float right2 = bounds.getRight() - bounds.getLeft();
        final float bottom2 = bounds.getBottom() - bounds.getTop();
        if (right >= 0.015f && bottom >= 0.015f) {
            List<PenStroke> transform = GlyphGeometryKt.transform(actual, new Function1() { // from class: com.example.xie.workbench.fonts.ComponentComposer$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ComponentComposer.placePart$lambda$47(InkBounds.this, bounds2, right2, right, bottom2, bottom, (PenPoint) obj);
                }
            });
            float f = 0.0f;
            for (Pair pair : CollectionsKt.zip(transform, slots)) {
                PenStroke penStroke = (PenStroke) pair.component1();
                PenStroke penStroke2 = (PenStroke) pair.component2();
                List resample$default = resample$default(this, penStroke.getPoints(), 0, 2, null);
                List resample$default2 = resample$default(this, penStroke2.getPoints(), 0, 2, null);
                Iterator it = resample$default.iterator();
                Iterator it2 = resample$default2.iterator();
                ArrayList arrayList = new ArrayList(Math.min(CollectionsKt.collectionSizeOrDefault(resample$default, 10), CollectionsKt.collectionSizeOrDefault(resample$default2, 10)));
                while (it.hasNext() && it2.hasNext()) {
                    arrayList.add(Float.valueOf(distance((PenPoint) it.next(), (PenPoint) it2.next())));
                }
                float averageOfFloat = ((float) CollectionsKt.averageOfFloat(arrayList)) / Math.max(0.05f, Math.max(right2, bottom2));
                if (averageOfFloat > 0.32f) {
                    return null;
                }
                f += averageOfFloat;
            }
            if (f / transform.size() <= 0.2f) {
                return transform;
            }
        }
        return null;
    }

    static final PenPoint placePart$lambda$47(InkBounds inkBounds, InkBounds inkBounds2, float f, float f2, float f3, float f4, PenPoint it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new PenPoint(inkBounds.getLeft() + (((it.getX() - inkBounds2.getLeft()) * f) / f2), inkBounds.getTop() + (((it.getY() - inkBounds2.getTop()) * f3) / f4));
    }

    private final List<PenPoint> warp(List<PenPoint> actual, List<PenPoint> slot) {
        InkBounds bounds = GlyphGeometryKt.bounds(CollectionsKt.listOf(new PenStroke(actual, null, null, 0, 14, null)));
        Intrinsics.checkNotNull(bounds);
        InkBounds bounds2 = GlyphGeometryKt.bounds(CollectionsKt.listOf(new PenStroke(slot, null, null, 0, 14, null)));
        Intrinsics.checkNotNull(bounds2);
        float right = bounds.getRight() - bounds.getLeft();
        float bottom = bounds.getBottom() - bounds.getTop();
        float right2 = bounds2.getRight() - bounds2.getLeft();
        float bottom2 = bounds2.getBottom() - bounds2.getTop();
        float max = Math.max(right, Math.max(right, bottom) * 0.15f);
        float max2 = Math.max(bottom, Math.max(right, bottom) * 0.15f);
        float max3 = Math.max(right2, Math.max(right2, bottom2) * 0.15f);
        float max4 = Math.max(bottom2, Math.max(right2, bottom2) * 0.15f);
        List<PenPoint> resample = resample(actual, RangesKt.coerceIn(actual.size(), 24, FeedbackClient.MAX_CONTACT));
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(resample, 10));
        for (PenPoint penPoint : resample) {
            arrayList.add(new PenPoint(bounds2.getLeft() + (right2 / 2.0f) + ((((penPoint.getX() - bounds.getLeft()) - (right / 2.0f)) * max3) / max), bounds2.getTop() + (bottom2 / 2.0f) + ((((penPoint.getY() - bounds.getTop()) - (bottom / 2.0f)) * max4) / max2)));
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
        InkBounds bounds = GlyphGeometryKt.bounds(CollectionsKt.listOf(new PenStroke(slot, null, null, 0, 14, null)));
        Intrinsics.checkNotNull(bounds);
        float max = (Math.max(bounds.getRight() - bounds.getLeft(), bounds.getBottom() - bounds.getTop()) * 0.12f) + 0.012f;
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
            float left = bounds.getLeft() - max;
            float right = bounds.getRight() + max;
            float x2 = penPoint.getX();
            if (left > x2 || x2 > right) {
                return false;
            }
            float top = bounds.getTop() - max;
            float bottom = bounds.getBottom() + max;
            float y2 = penPoint.getY();
            if (top > y2 || y2 > bottom) {
                return false;
            }
        }
        return true;
    }

    private final List<PenStroke> layoutStyle(List<PenStroke> glyph, int style) {
        final float f = style != 1 ? (style == 2 || style == 3) ? 0.94f : 1.0f : 1.07f;
        final float f2 = style != 2 ? style != 3 ? 1.0f : 0.94f : 1.05f;
        final float f3 = style == 4 ? -0.055f : 0.0f;
        List<PenStroke> transform = GlyphGeometryKt.transform(glyph, new Function1() { // from class: com.example.xie.workbench.fonts.ComponentComposer$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ComponentComposer.layoutStyle$lambda$54(f, f3, f2, (PenPoint) obj);
            }
        });
        InkBounds bounds = GlyphGeometryKt.bounds(transform);
        if (bounds == null) {
            return transform;
        }
        float right = bounds.getRight() - bounds.getLeft();
        float bottom = bounds.getBottom() - bounds.getTop();
        final float min = Math.min(1.0f, 0.94f / Math.max(1.0E-4f, Math.max(right, bottom)));
        final float left = bounds.getLeft() + (right / 2.0f);
        final float top = bounds.getTop() + (bottom / 2.0f);
        float f4 = (right * min) / 2.0f;
        final float max = Math.max(f4 + 0.03f, Math.min(0.97f - f4, left));
        float f5 = (bottom * min) / 2.0f;
        final float max2 = Math.max(0.03f + f5, Math.min(0.97f - f5, top));
        return GlyphGeometryKt.transform(transform, new Function1() { // from class: com.example.xie.workbench.fonts.ComponentComposer$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ComponentComposer.layoutStyle$lambda$55(max, left, min, max2, top, (PenPoint) obj);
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

    /* JADX WARN: Code restructure failed: missing block: B:54:0x010d, code lost:
    
        r1 = r1.getPoints();
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0115, code lost:
    
        if ((r1 instanceof java.util.Collection) == false) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x011e, code lost:
    
        if (r1.isEmpty() == false) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0122, code lost:
    
        r1 = r1.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x012a, code lost:
    
        if (r1.hasNext() == false) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x012c, code lost:
    
        r3 = (com.example.xie.workbench.writing.PenPoint) r1.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x013f, code lost:
    
        if (java.lang.Math.abs(r3.getX()) > Float.MAX_VALUE) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x014b, code lost:
    
        if (java.lang.Math.abs(r3.getY()) > Float.MAX_VALUE) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x014d, code lost:
    
        r4 = r3.getX();
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0154, code lost:
    
        if (0.0f > r4) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x015a, code lost:
    
        if (r4 > 1.0f) goto L88;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x015c, code lost:
    
        r3 = r3.getY();
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0162, code lost:
    
        if (0.0f > r3) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0166, code lost:
    
        if (r3 > 1.0f) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0099, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0099, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void validate(java.util.Map<java.lang.String, ? extends java.util.List<com.example.xie.workbench.writing.PenStroke>> r8) {
        /*
            Method dump skipped, instructions count: 400
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.fonts.ComponentComposer.validate(java.util.Map):void");
    }
}
