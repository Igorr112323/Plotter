package com.example.xie.workbench;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: FontSelection.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u0018\u0010\f\u001a\u0004\u0018\u00010\t2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u000fJ \u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00120\u00112\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005J\u0016\u0010\u0013\u001a\u0004\u0018\u00010\t2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005J\u001c\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0016"}, m444d2 = {"Lcom/example/xie/workbench/FontSelectionForm;", "", "<init>", "()V", "toggle", "", "Lcom/example/xie/workbench/FontSelectionRow;", "rows", "name", "", "checked", "", "numberError", "value", "range", "Lkotlin/ranges/IntRange;", "errors", "", "Lcom/example/xie/workbench/FontRowErrors;", "selectionError", "confirmed", "Lcom/example/xie/workbench/FontChoice;", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final class FontSelectionForm {
    public static final int $stable = 0;
    public static final FontSelectionForm INSTANCE = new FontSelectionForm();

    private FontSelectionForm() {
    }

    public final List<FontSelectionRow> toggle(List<FontSelectionRow> rows, String name, boolean checked) {
        Intrinsics.checkNotNullParameter(rows, "rows");
        Intrinsics.checkNotNullParameter(name, "name");
        if (checked) {
            List<FontSelectionRow> list = rows;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    if (Intrinsics.areEqual(((FontSelectionRow) it.next()).getName(), name)) {
                        return rows;
                    }
                }
            }
            return !BundledFontCatalog.INSTANCE.contains(name) ? rows : CollectionsKt.plus((Collection<? extends FontSelectionRow>) rows, new FontSelectionRow(name, null, null, 6, null));
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : rows) {
            if (!Intrinsics.areEqual(((FontSelectionRow) obj).getName(), name)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final String numberError(String value, IntRange range) {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(range, "range");
        Integer intOrNull = StringsKt.toIntOrNull(StringsKt.trim((CharSequence) value).toString());
        if (intOrNull == null) {
            return "请输入整数";
        }
        int iIntValue = intOrNull.intValue();
        int first = range.getFirst();
        if (iIntValue <= range.getLast() && first <= iIntValue) {
            return null;
        }
        return "范围 " + range.getFirst() + "–" + range.getLast();
    }

    public final Map<String, FontRowErrors> errors(List<FontSelectionRow> rows) {
        Intrinsics.checkNotNullParameter(rows, "rows");
        ArrayList arrayList = new ArrayList();
        for (FontSelectionRow fontSelectionRow : rows) {
            FontSelectionForm fontSelectionForm = INSTANCE;
            FontRowErrors fontRowErrors = new FontRowErrors(fontSelectionForm.numberError(fontSelectionRow.getPriority(), new IntRange(0, 100)), fontSelectionForm.numberError(fontSelectionRow.getSizePercent(), new IntRange(10, 500)));
            Pair pairM451to = (fontRowErrors.getPriority() == null && fontRowErrors.getSizePercent() == null) ? null : TuplesKt.m451to(fontSelectionRow.getName(), fontRowErrors);
            if (pairM451to != null) {
                arrayList.add(pairM451to);
            }
        }
        return MapsKt.toMap(arrayList);
    }

    public final String selectionError(List<FontSelectionRow> rows) {
        Intrinsics.checkNotNullParameter(rows, "rows");
        if (rows.isEmpty()) {
            return "请至少选择一种字体";
        }
        if (rows.size() > 5) {
            return "最多选择5种字体";
        }
        List<FontSelectionRow> list = rows;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (!BundledFontCatalog.INSTANCE.contains(((FontSelectionRow) it.next()).getName())) {
                    return "包含不可用的字体，请重新选择";
                }
            }
        }
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it2 = list.iterator();
        while (it2.hasNext()) {
            String lowerCase = ((FontSelectionRow) it2.next()).getName().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            arrayList.add(lowerCase);
        }
        if (CollectionsKt.distinct(arrayList).size() != rows.size()) {
            return "请勿重复选择同一种字体";
        }
        return null;
    }

    public final List<FontChoice> confirmed(List<FontSelectionRow> rows) {
        Intrinsics.checkNotNullParameter(rows, "rows");
        if (selectionError(rows) != null || !errors(rows).isEmpty()) {
            return null;
        }
        List<FontSelectionRow> list = rows;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (FontSelectionRow fontSelectionRow : list) {
            arrayList.add(new FontChoice(fontSelectionRow.getName(), Integer.parseInt(StringsKt.trim((CharSequence) fontSelectionRow.getPriority()).toString()), Integer.parseInt(StringsKt.trim((CharSequence) fontSelectionRow.getSizePercent()).toString())));
        }
        return arrayList;
    }
}
