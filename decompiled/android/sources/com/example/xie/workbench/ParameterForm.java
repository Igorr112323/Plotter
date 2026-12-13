package com.example.xie.workbench;

import com.example.xie.workbench.writing.GridPagination;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: EditorSheets.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\bJ\u0018\u0010\t\u001a\n \u000b*\u0004\u0018\u00010\n0\n2\u0006\u0010\f\u001a\u00020\rH\u0002J&\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bJ.\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u000f2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u000f2\u0006\u0010\u0007\u001a\u00020\bJ.\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00112\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u000f2\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¨\u0006\u0015"}, m444d2 = {"Lcom/example/xie/workbench/ParameterForm;", "", "<init>", "()V", "fields", "", "Lcom/example/xie/workbench/ParameterField;", "mode", "Lcom/example/xie/workbench/CreationMode;", "number", "", "kotlin.jvm.PlatformType", "value", "", "values", "", "p", "Lcom/example/xie/workbench/PageParameters;", "errors", "apply", "original", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final class ParameterForm {
    public static final int $stable = 0;
    public static final ParameterForm INSTANCE = new ParameterForm();

    private ParameterForm() {
    }

    public final List<ParameterField> fields(CreationMode mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        listCreateListBuilder.add(new ParameterField("width", "宽", 1.0f, 1000.0f, null, false, 48, null));
        listCreateListBuilder.add(new ParameterField("height", "高", 1.0f, 1000.0f, null, false, 48, null));
        if (mode != CreationMode.FONDANT) {
            listCreateListBuilder.add(new ParameterField("rows", "行数", 1.0f, 100.0f, "", true));
            if (mode == CreationMode.GRID) {
                listCreateListBuilder.add(new ParameterField("columns", "列数", 1.0f, 100.0f, "", true));
                listCreateListBuilder.add(new ParameterField("rowSpacing", "行间距", 0.0f, 50.0f, null, false, 48, null));
                listCreateListBuilder.add(new ParameterField("columnSpacing", "列间距", 0.0f, 50.0f, null, false, 48, null));
            }
            listCreateListBuilder.add(new ParameterField("letterSpacing", "字间隔", -20.0f, 50.0f, null, false, 48, null));
            if (mode == CreationMode.NOTE) {
                listCreateListBuilder.add(new ParameterField("doubleLine", "双横线间隔", 0.0f, 50.0f, null, false, 48, null));
                listCreateListBuilder.add(new ParameterField("pageGap", "双页间距", 0.0f, 200.0f, null, false, 48, null));
                listCreateListBuilder.add(new ParameterField("leftPageRows", "左页行数", 1.0f, 100.0f, "", true));
                listCreateListBuilder.add(new ParameterField("rightPageRows", "右页行数", 1.0f, 100.0f, "", true));
            }
            listCreateListBuilder.add(new ParameterField("indent", "段落缩进", 0.0f, mode == CreationMode.GRID ? 20.0f : 5.0f, "字符", true));
        }
        return CollectionsKt.build(listCreateListBuilder);
    }

    private final String number(float value) {
        return Math.abs(value) <= Float.MAX_VALUE ? new BigDecimal(String.valueOf(value)).stripTrailingZeros().toPlainString() : String.valueOf(value);
    }

    public static /* synthetic */ Map values$default(ParameterForm parameterForm, PageParameters pageParameters, CreationMode creationMode, int i, Object obj) {
        if ((i & 2) != 0) {
            creationMode = null;
        }
        return parameterForm.values(pageParameters, creationMode);
    }

    public final Map<String, String> values(PageParameters p, CreationMode mode) {
        Intrinsics.checkNotNullParameter(p, "p");
        Pair[] pairArr = new Pair[22];
        pairArr[0] = TuplesKt.m451to("width", number(p.getWidth()));
        pairArr[1] = TuplesKt.m451to("height", number(p.getHeight()));
        pairArr[2] = TuplesKt.m451to("rows", String.valueOf(p.getRows()));
        pairArr[3] = TuplesKt.m451to("columns", String.valueOf(p.getColumns()));
        pairArr[4] = TuplesKt.m451to("fontScale", String.valueOf(p.getFontScale()));
        pairArr[5] = TuplesKt.m451to("letterSpacing", number(p.getLetterSpacing()));
        pairArr[6] = TuplesKt.m451to("rowSpacing", number(p.getRowSpacing()));
        pairArr[7] = TuplesKt.m451to("columnSpacing", number(p.getColumnSpacing()));
        pairArr[8] = TuplesKt.m451to("doubleLine", number(p.getDoubleLine()));
        pairArr[9] = TuplesKt.m451to("indent", String.valueOf((mode != CreationMode.NOTE || p.getParagraphIndentEnabled()) ? p.getIndent() : 0));
        pairArr[10] = TuplesKt.m451to("direction", p.getDirection());
        pairArr[11] = TuplesKt.m451to("firstLine", p.getFirstLine());
        pairArr[12] = TuplesKt.m451to("rotation", String.valueOf(p.getRotation()));
        pairArr[13] = TuplesKt.m451to("lockRatio", String.valueOf(p.getLockRatio()));
        pairArr[14] = TuplesKt.m451to("keepDigitRunsInOneCell", String.valueOf(p.getKeepDigitRunsInOneCell()));
        pairArr[15] = TuplesKt.m451to("outputBorders", String.valueOf(p.getOutputBorders()));
        pairArr[16] = TuplesKt.m451to("paragraphIndentEnabled", String.valueOf(p.getParagraphIndentEnabled()));
        pairArr[17] = TuplesKt.m451to("doublePage", String.valueOf(p.getDoublePage()));
        pairArr[18] = TuplesKt.m451to("pageGap", number(p.getPageGap()));
        pairArr[19] = TuplesKt.m451to("mixedPageRows", String.valueOf(p.getMixedPageRows()));
        pairArr[20] = TuplesKt.m451to("leftPageRows", String.valueOf(p.getLeftPageRows()));
        pairArr[21] = TuplesKt.m451to("rightPageRows", String.valueOf(p.getRightPageRows()));
        return MapsKt.mapOf(pairArr);
    }

    public final Map<String, String> errors(Map<String, String> values, CreationMode mode) {
        String str;
        Intrinsics.checkNotNullParameter(values, "values");
        Intrinsics.checkNotNullParameter(mode, "mode");
        List<ParameterField> listFields = fields(mode);
        ArrayList arrayList = new ArrayList();
        for (ParameterField parameterField : listFields) {
            String str2 = values.get(parameterField.getKey());
            Float floatOrNull = str2 != null ? StringsKt.toFloatOrNull(str2) : null;
            if (floatOrNull == null || Math.abs(floatOrNull.floatValue()) > Float.MAX_VALUE) {
                str = "请输入有效数字";
            } else if (floatOrNull.floatValue() < parameterField.getMin() || floatOrNull.floatValue() > parameterField.getMax()) {
                str = "范围 " + EditorScreensKt.measureLabel(parameterField.getMin()) + "–" + EditorScreensKt.measureLabel(parameterField.getMax());
            } else {
                str = (!parameterField.getInteger() || floatOrNull.floatValue() % 1.0f == 0.0f) ? null : "请输入整数";
            }
            Pair pairM451to = str != null ? TuplesKt.m451to(parameterField.getKey(), str) : null;
            if (pairM451to != null) {
                arrayList.add(pairM451to);
            }
        }
        Map<String, String> map = MapsKt.toMap(arrayList);
        return (mode == CreationMode.GRID && map.isEmpty()) ? MapsKt.plus(map, GridPagination.INSTANCE.geometryErrors(INSTANCE.apply(new PageParameters(0.0f, 0.0f, 0, 0, 0, 0.0f, 0.0f, 0.0f, 0.0f, null, null, 0, 0, false, false, false, false, false, 0.0f, false, 0, 0, 4194303, null), values, mode))) : map;
    }

    public static /* synthetic */ PageParameters apply$default(ParameterForm parameterForm, PageParameters pageParameters, Map map, CreationMode creationMode, int i, Object obj) {
        if ((i & 4) != 0) {
            creationMode = null;
        }
        return parameterForm.apply(pageParameters, map, creationMode);
    }

    public final PageParameters apply(PageParameters original, Map<String, String> values, CreationMode mode) {
        boolean paragraphIndentEnabled;
        Boolean booleanStrictOrNull;
        Integer intOrNull;
        Integer intOrNull2;
        Boolean booleanStrictOrNull2;
        Float floatOrNull;
        Boolean booleanStrictOrNull3;
        Boolean booleanStrictOrNull4;
        Boolean booleanStrictOrNull5;
        Intrinsics.checkNotNullParameter(original, "original");
        Intrinsics.checkNotNullParameter(values, "values");
        float f = Float.parseFloat((String) MapsKt.getValue(values, "width"));
        float f2 = Float.parseFloat((String) MapsKt.getValue(values, "height"));
        int i = (int) Float.parseFloat((String) MapsKt.getValue(values, "rows"));
        int i2 = (int) Float.parseFloat((String) MapsKt.getValue(values, "columns"));
        int i3 = (int) Float.parseFloat((String) MapsKt.getValue(values, "fontScale"));
        float f3 = Float.parseFloat((String) MapsKt.getValue(values, "letterSpacing"));
        float f4 = Float.parseFloat((String) MapsKt.getValue(values, "rowSpacing"));
        float f5 = Float.parseFloat((String) MapsKt.getValue(values, "columnSpacing"));
        float f6 = Float.parseFloat((String) MapsKt.getValue(values, "doubleLine"));
        int i4 = (int) Float.parseFloat((String) MapsKt.getValue(values, "indent"));
        String str = (String) MapsKt.getValue(values, "direction");
        String str2 = (String) MapsKt.getValue(values, "firstLine");
        int i5 = Integer.parseInt((String) MapsKt.getValue(values, "rotation"));
        boolean z = Boolean.parseBoolean((String) MapsKt.getValue(values, "lockRatio"));
        String str3 = values.get("keepDigitRunsInOneCell");
        boolean keepDigitRunsInOneCell = (str3 == null || (booleanStrictOrNull5 = StringsKt.toBooleanStrictOrNull(str3)) == null) ? original.getKeepDigitRunsInOneCell() : booleanStrictOrNull5.booleanValue();
        String str4 = values.get("outputBorders");
        boolean outputBorders = (str4 == null || (booleanStrictOrNull4 = StringsKt.toBooleanStrictOrNull(str4)) == null) ? original.getOutputBorders() : booleanStrictOrNull4.booleanValue();
        if (mode == CreationMode.NOTE) {
            paragraphIndentEnabled = Float.parseFloat((String) MapsKt.getValue(values, "indent")) > 0.0f;
        } else {
            String str5 = values.get("paragraphIndentEnabled");
            paragraphIndentEnabled = (str5 == null || (booleanStrictOrNull = StringsKt.toBooleanStrictOrNull(str5)) == null) ? original.getParagraphIndentEnabled() : booleanStrictOrNull.booleanValue();
        }
        boolean z2 = paragraphIndentEnabled;
        String str6 = values.get("doublePage");
        boolean doublePage = (str6 == null || (booleanStrictOrNull3 = StringsKt.toBooleanStrictOrNull(str6)) == null) ? original.getDoublePage() : booleanStrictOrNull3.booleanValue();
        String str7 = values.get("pageGap");
        float pageGap = (str7 == null || (floatOrNull = StringsKt.toFloatOrNull(str7)) == null) ? original.getPageGap() : floatOrNull.floatValue();
        String str8 = values.get("mixedPageRows");
        boolean mixedPageRows = (str8 == null || (booleanStrictOrNull2 = StringsKt.toBooleanStrictOrNull(str8)) == null) ? original.getMixedPageRows() : booleanStrictOrNull2.booleanValue();
        String str9 = values.get("leftPageRows");
        int leftPageRows = (str9 == null || (intOrNull2 = StringsKt.toIntOrNull(str9)) == null) ? original.getLeftPageRows() : intOrNull2.intValue();
        String str10 = values.get("rightPageRows");
        return original.copy(f, f2, i, i2, i3, f3, f4, f5, f6, str, str2, i4, i5, z, keepDigitRunsInOneCell, outputBorders, z2, doublePage, pageGap, mixedPageRows, leftPageRows, (str10 == null || (intOrNull = StringsKt.toIntOrNull(str10)) == null) ? original.getRightPageRows() : intOrNull.intValue());
    }
}
