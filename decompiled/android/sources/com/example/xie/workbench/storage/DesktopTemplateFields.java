package com.example.xie.workbench.storage;

import com.example.xie.workbench.CreationMode;
import com.example.xie.workbench.EditorDraft;
import com.example.xie.workbench.FontChoice;
import com.example.xie.workbench.PageParameters;
import com.example.xie.workbench.lesson.LessonJson;
import com.example.xie.workbench.writing.BaselineOverride;
import com.example.xie.workbench.writing.GridAlignment;
import com.example.xie.workbench.writing.NoteFormulaMode;
import com.example.xie.workbench.writing.NotePenColor;
import com.example.xie.workbench.writing.NoteTextStyle;
import com.example.xie.workbench.writing.TextSizeOverride;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: DesktopTemplateFields.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, m444d2 = {"Lcom/example/xie/workbench/storage/DesktopTemplateFields;", "", "<init>", "()V", "firstLine", "", "", "direction", "sharedFields", "Lorg/json/JSONObject;", "draft", "Lcom/example/xie/workbench/EditorDraft;", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final class DesktopTemplateFields {
    public static final DesktopTemplateFields INSTANCE = new DesktopTemplateFields();
    private static final Map<String, String> firstLine = MapsKt.mapOf(TuplesKt.m451to("首行左对齐", "LeftAlign"), TuplesKt.m451to("首行右对齐", "RightAlign"), TuplesKt.m451to("首行居中", "Center"), TuplesKt.m451to("首行缩进", "Indent"));
    private static final Map<String, String> direction = MapsKt.mapOf(TuplesKt.m451to("横向", "Horizontal"), TuplesKt.m451to("竖向右向左", "VerticalRightToLeft"), TuplesKt.m451to("竖向左向右", "VerticalLeftToRight"));
    public static final int $stable = 8;

    /* JADX INFO: compiled from: DesktopTemplateFields.kt */
    @Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CreationMode.values().length];
            try {
                iArr[CreationMode.LESSON.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CreationMode.TABLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CreationMode.NOTE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[CreationMode.GRID.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[CreationMode.FONDANT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private DesktopTemplateFields() {
    }

    public final JSONObject sharedFields(EditorDraft draft) throws JSONException {
        String strName;
        Object objName;
        Intrinsics.checkNotNullParameter(draft, "draft");
        PageParameters parameters = draft.getParameters();
        JSONObject jSONObject = new JSONObject();
        List<FontChoice> fontChoices = draft.getFontChoices();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(fontChoices, 10));
        Iterator<T> it = fontChoices.iterator();
        while (it.hasNext()) {
            arrayList.add(((FontChoice) it.next()).getName());
        }
        jSONObject.put("SelectedFonts", new JSONArray((Collection) arrayList));
        List<FontChoice> fontChoices2 = draft.getFontChoices();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(fontChoices2, 10)), 16));
        for (FontChoice fontChoice : fontChoices2) {
            Pair pairM451to = TuplesKt.m451to(fontChoice.getName(), Integer.valueOf(fontChoice.getPriority()));
            linkedHashMap.put(pairM451to.getFirst(), pairM451to.getSecond());
        }
        jSONObject.put("FontPriorities", new JSONObject(linkedHashMap));
        List<FontChoice> fontChoices3 = draft.getFontChoices();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(fontChoices3, 10)), 16));
        for (FontChoice fontChoice2 : fontChoices3) {
            Pair pairM451to2 = TuplesKt.m451to(fontChoice2.getName(), Integer.valueOf(fontChoice2.getSizePercent()));
            linkedHashMap2.put(pairM451to2.getFirst(), pairM451to2.getSecond());
        }
        jSONObject.put("FontSizePercents", new JSONObject(linkedHashMap2));
        int i = WhenMappings.$EnumSwitchMapping$0[draft.getMode().ordinal()];
        if (i == 1 || i == 2) {
            jSONObject.put("LessonDocument", LessonJson.INSTANCE.encode(draft.getLesson()));
            return jSONObject;
        }
        if (i != 3) {
            if (i != 4) {
                if (i != 5) {
                    throw new NoWhenBranchMatchedException();
                }
                jSONObject.put("Numbers", new JSONObject().put("PageWidth", Float.valueOf(parameters.getWidth())).put("PageHeight", Float.valueOf(parameters.getHeight())));
                jSONObject.put("Booleans", new JSONObject().put("PreserveAspect", parameters.getLockRatio()));
                return jSONObject;
            }
            jSONObject.put("Numbers", new JSONObject(MapsKt.mapOf(TuplesKt.m451to("PageWidth", Float.valueOf(parameters.getWidth())), TuplesKt.m451to("PageHeight", Float.valueOf(parameters.getHeight())), TuplesKt.m451to("Rows", Integer.valueOf(parameters.getRows())), TuplesKt.m451to("Columns", Integer.valueOf(parameters.getColumns())), TuplesKt.m451to("RowSpacing", Float.valueOf(parameters.getRowSpacing())), TuplesKt.m451to("ColumnSpacing", Float.valueOf(parameters.getColumnSpacing())), TuplesKt.m451to("FontSizePercent", Integer.valueOf(parameters.getFontScale())), TuplesKt.m451to("CharacterSpacing", Float.valueOf(parameters.getLetterSpacing())), TuplesKt.m451to("AutomaticParagraph", Integer.valueOf(parameters.getIndent())))));
            jSONObject.put("Strings", new JSONObject().put("FirstLineFormat", MapsKt.getValue(firstLine, parameters.getFirstLine())));
            jSONObject.put("Booleans", new JSONObject().put("KeepDigitRunsInOneCell", parameters.getKeepDigitRunsInOneCell()).put("OutputBorder", parameters.getOutputBorders()));
            List<GridAlignment> alignments = draft.getGrid().getAlignments();
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(alignments, 10));
            for (GridAlignment gridAlignment : alignments) {
                if (gridAlignment == null || (objName = gridAlignment.name()) == null) {
                    objName = JSONObject.NULL;
                }
                arrayList2.add(objName);
            }
            jSONObject.put("LineAlignmentOverrides", new JSONArray((Collection) arrayList2));
            List<TextSizeOverride> textSizes = draft.getGrid().getTextSizes();
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(textSizes, 10));
            for (TextSizeOverride textSizeOverride : textSizes) {
                arrayList3.add(new JSONObject().put("StartChar", textSizeOverride.getStart()).put("EndChar", textSizeOverride.getEnd()).put("TextSizePercent", textSizeOverride.getPercent()));
            }
            jSONObject.put("TextSizeSpans", new JSONArray((Collection) arrayList3));
            List<BaselineOverride> baselineOverrides = draft.getBaselineOverrides();
            ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(baselineOverrides, 10));
            for (BaselineOverride baselineOverride : baselineOverrides) {
                arrayList4.add(new JSONObject().put("StartChar", baselineOverride.getStart()).put("EndChar", baselineOverride.getEnd()).put("BaselinePosition", baselineOverride.getValue()));
            }
            jSONObject.put("BaselineSpans", new JSONArray((Collection) arrayList4));
            return jSONObject;
        }
        jSONObject.put("PaperWidthMm", Float.valueOf(parameters.getWidth()));
        jSONObject.put("PaperHeightMm", Float.valueOf(parameters.getHeight()));
        jSONObject.put("LineCount", parameters.getRows());
        jSONObject.put("TextSizePercent", parameters.getFontScale());
        jSONObject.put("LetterSpacingMm", Float.valueOf(parameters.getLetterSpacing()));
        jSONObject.put("DoubleLineSpacingMm", Float.valueOf(parameters.getDoubleLine()));
        jSONObject.put("ParagraphIndentChars", parameters.getIndent());
        jSONObject.put("FirstLineFormat", MapsKt.getValue(firstLine, parameters.getFirstLine()));
        jSONObject.put("TextDirection", MapsKt.getValue(direction, parameters.getDirection()));
        jSONObject.put("ParagraphIndentEnabled", parameters.getParagraphIndentEnabled());
        jSONObject.put("OutputBorders", parameters.getOutputBorders());
        jSONObject.put("DoublePageEnabled", parameters.getDoublePage());
        jSONObject.put("PageGapMm", Float.valueOf(parameters.getPageGap()));
        jSONObject.put("MixedPageLineCounts", parameters.getMixedPageRows());
        jSONObject.put("LeftPageLineCount", parameters.getLeftPageRows());
        jSONObject.put("RightPageLineCount", parameters.getRightPageRows());
        jSONObject.put("CharacterBaselinePosition", draft.getWritingEffects().getBaseline());
        jSONObject.put("FormulaNormalBaselineOffsetMm", Float.valueOf(draft.getNote().getNormalOffset()));
        jSONObject.put("FormulaSuperscriptBaselineOffsetMm", Float.valueOf(draft.getNote().getSuperscriptOffset()));
        jSONObject.put("FormulaSubscriptBaselineOffsetMm", Float.valueOf(draft.getNote().getSubscriptOffset()));
        jSONObject.put("ChemicalFormulaEnabled", draft.getNote().getFormulaMode() == NoteFormulaMode.Chemistry);
        jSONObject.put("PhysicsFormulaEnabled", CollectionsKt.listOf((Object[]) new NoteFormulaMode[]{NoteFormulaMode.Math, NoteFormulaMode.Physics}).contains(draft.getNote().getFormulaMode()));
        List<GridAlignment> alignments2 = draft.getNote().getAlignments();
        ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(alignments2, 10));
        for (GridAlignment gridAlignment2 : alignments2) {
            if (gridAlignment2 == null || (strName = gridAlignment2.name()) == null) {
                strName = "Left";
            }
            arrayList5.add(strName);
        }
        jSONObject.put("LineAlignments", new JSONArray((Collection) arrayList5));
        jSONObject.put("Content", draft.getText());
        List<NoteTextStyle> spans = draft.getNote().getSpans();
        ArrayList arrayList6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(spans, 10));
        for (NoteTextStyle noteTextStyle : spans) {
            JSONObject jSONObjectPut = new JSONObject().put("StartChar", noteTextStyle.getStart()).put("EndChar", noteTextStyle.getEnd());
            List<String> fonts = noteTextStyle.getFonts();
            if (fonts != null) {
                jSONObjectPut.put("Fonts", new JSONArray((Collection) fonts));
            }
            Integer size = noteTextStyle.getSize();
            if (size != null) {
                jSONObjectPut.put("TextSizePercent", size.intValue());
            }
            Float spacing = noteTextStyle.getSpacing();
            if (spacing != null) {
                jSONObjectPut.put("LetterSpacingMm", Float.valueOf(spacing.floatValue()));
            }
            Integer baseline = noteTextStyle.getBaseline();
            if (baseline != null) {
                jSONObjectPut.put("BaselinePosition", baseline.intValue());
            }
            NotePenColor color = noteTextStyle.getColor();
            if (color != null) {
                jSONObjectPut.put("PenColor", color.ordinal());
            }
            arrayList6.add(jSONObjectPut);
        }
        jSONObject.put("ContentTypography", new JSONArray((Collection) arrayList6));
        return jSONObject;
    }
}
