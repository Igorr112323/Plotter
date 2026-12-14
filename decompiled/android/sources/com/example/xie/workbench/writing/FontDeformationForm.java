package com.example.xie.workbench.writing;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.ClosedRange;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: FontDeformationForm.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\bJ&\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00052\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005J\"\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\b2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\f"}, m444d2 = {"Lcom/example/xie/workbench/writing/FontDeformationForm;", "", "<init>", "()V", "initial", "", "", "e", "Lcom/example/xie/workbench/writing/WritingEffects;", "errors", "values", "apply", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final class FontDeformationForm {
    public static final int $stable = 0;
    public static final FontDeformationForm INSTANCE = new FontDeformationForm();

    private FontDeformationForm() {
    }

    public final Map<String, String> initial(WritingEffects e) {
        Intrinsics.checkNotNullParameter(e, "e");
        EnumEntries<FontDeformationParameter> entries = FontDeformationParameter.getEntries();
        ArrayList arrayList = new ArrayList();
        for (FontDeformationParameter fontDeformationParameter : entries) {
            Pair<Integer, Integer> pairValues = fontDeformationParameter.values(e);
            CollectionsKt.addAll(arrayList, CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.m451to(fontDeformationParameter.getKey() + "Min", String.valueOf(RangesKt.coerceIn(pairValues.component1().intValue(), (ClosedRange<Integer>) fontDeformationParameter.getLimits()))), TuplesKt.m451to(fontDeformationParameter.getKey() + "Max", String.valueOf(RangesKt.coerceIn(pairValues.component2().intValue(), (ClosedRange<Integer>) fontDeformationParameter.getLimits())))}));
        }
        return MapsKt.toMap(arrayList);
    }

    public final Map<String, String> errors(Map<String, String> values) {
        Intrinsics.checkNotNullParameter(values, "values");
        Map mapCreateMapBuilder = MapsKt.createMapBuilder();
        for (FontDeformationParameter fontDeformationParameter : FontDeformationParameter.getEntries()) {
            Iterator it = CollectionsKt.listOf((Object[]) new String[]{"Min", "Max"}).iterator();
            while (it.hasNext()) {
                String str = fontDeformationParameter.getKey() + ((String) it.next());
                String str2 = values.get(str);
                if (str2 == null) {
                    str2 = "";
                }
                String strError = fontDeformationParameter.error(str2);
                if (strError != null) {
                }
            }
        }
        return MapsKt.build(mapCreateMapBuilder);
    }

    public final WritingEffects apply(WritingEffects e, Map<String, String> values) {
        Intrinsics.checkNotNullParameter(e, "e");
        Intrinsics.checkNotNullParameter(values, "values");
        if (!errors(values).isEmpty()) {
            throw new IllegalArgumentException("请检查字体变形范围".toString());
        }
        for (FontDeformationParameter fontDeformationParameter : FontDeformationParameter.getEntries()) {
            e = fontDeformationParameter.apply(e, Integer.parseInt(StringsKt.trim((CharSequence) MapsKt.getValue(values, fontDeformationParameter.getKey() + "Min")).toString()), Integer.parseInt(StringsKt.trim((CharSequence) MapsKt.getValue(values, fontDeformationParameter.getKey() + "Max")).toString()));
        }
        return e;
    }
}
