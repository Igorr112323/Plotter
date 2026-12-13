package com.example.xie.workbench.writing;

import androidx.core.view.PointerIconCompat;
import androidx.window.reflection.WindowExtensionsConstants;
import com.example.xie.workbench.CreationMode;
import com.example.xie.workbench.EditorDraft;
import com.example.xie.workbench.FontChoice;
import com.example.xie.workbench.PageParameters;
import com.example.xie.workbench.fonts.FormulaGlyphSettings;
import com.example.xie.workbench.fonts.HandwritingStyle;
import com.example.xie.workbench.lesson.LessonLayout;
import com.tom_roush.pdfbox.contentstream.operator.OperatorName;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import org.bouncycastle.pqc.crypto.crystals.kyber.KyberEngine;
import org.opencv.videoio.Videoio;

/* JADX INFO: compiled from: WritingEngine.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001Bk\b\u0002\u0012\u0014\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\t\u0012\u0018\u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\t\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012Bq\b\u0016\u0012\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\t\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u001a\b\u0002\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\t\u0012\u001a\b\u0002\u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\t\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0014Be\b\u0016\u0012\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u001a\b\u0002\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\t\u0012\u001a\b\u0002\u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\t\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0016J\u0010\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u0004H\u0002J\u0018\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\b\b\u0002\u0010 \u001a\u00020!J\u0018\u0010\"\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!H\u0002J(\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\n2\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020!H\u0002JB\u0010+\u001a\u00020'2\u0006\u0010%\u001a\u00020\n2\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020/2\u0006\u0010\u001e\u001a\u00020\u001f2\u0018\u00100\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020'01H\u0002Jj\u00102\u001a\u0002032\u0006\u00104\u001a\u0002052\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020!2\u0006\u0010\u001e\u001a\u00020\u001f2\u0018\u00100\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020'012\u0006\u00106\u001a\u00020-2\u0006\u00107\u001a\u00020-2\u0006\u00108\u001a\u00020-2\u0006\u00109\u001a\u00020$2\u0006\u0010:\u001a\u00020$H\u0002Jj\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u00020-2\f\u0010>\u001a\b\u0012\u0004\u0012\u0002050\u000b2\u0006\u0010?\u001a\u00020)2\u0006\u0010*\u001a\u00020!2\u0018\u00100\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020'012\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u00108\u001a\u00020-2\u0006\u0010@\u001a\u00020A2\b\b\u0002\u0010B\u001a\u00020-H\u0002J@\u0010C\u001a\u00020<2\f\u0010D\u001a\b\u0012\u0004\u0012\u00020E0\u000b2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010*\u001a\u00020!2\u0018\u00100\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020'01H\u0002JD\u0010F\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010G\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010H\u001a\u00020$2\u0006\u0010I\u001a\u00020$2\u0006\u0010J\u001a\u00020$2\u0006\u0010K\u001a\u00020$2\u0006\u0010L\u001a\u00020-H\u0002J\u0018\u0010M\u001a\u00020'2\u0006\u0010%\u001a\u00020\n2\u0006\u0010N\u001a\u00020'H\u0002J2\u0010O\u001a\u0004\u0018\u00010P2\u0006\u0010\u001a\u001a\u00020\u00052\u0006\u0010%\u001a\u00020\n2\u0006\u0010*\u001a\u00020!2\u0006\u00107\u001a\u00020-2\u0006\u0010Q\u001a\u00020-H\u0002JL\u0010R\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010S\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010%\u001a\u00020\n2\u0006\u0010T\u001a\u00020$2\u0006\u0010*\u001a\u00020!2\u0006\u00107\u001a\u00020-2\u0006\u0010Q\u001a\u00020-2\u0006\u0010U\u001a\u00020AH\u0002J<\u0010V\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010G\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010W\u001a\u00020$2\u0006\u0010X\u001a\u00020$2\u0006\u0010Y\u001a\u00020$2\u0006\u0010Z\u001a\u00020$H\u0002R\u001c\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\tX\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0017\u001a\u00020\u00108BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019¨\u0006["}, m444d2 = {"Lcom/example/xie/workbench/writing/WritingEngine;", "", "loadNative", "Lkotlin/Function1;", "", "Lcom/example/xie/workbench/writing/GfontData;", "outlineFonts", "Lcom/example/xie/workbench/writing/OutlineFontProvider;", "formulaSymbols", "", "", "", "Lcom/example/xie/workbench/writing/PenStroke;", "chemicalSymbols", "formulaProvider", "Lkotlin/Function0;", "Lcom/example/xie/workbench/fonts/FormulaGlyphSettings;", "<init>", "(Lkotlin/jvm/functions/Function1;Lcom/example/xie/workbench/writing/OutlineFontProvider;Ljava/util/Map;Ljava/util/Map;Lkotlin/jvm/functions/Function0;)V", "fonts", "(Ljava/util/Map;Lcom/example/xie/workbench/writing/OutlineFontProvider;Ljava/util/Map;Ljava/util/Map;Lkotlin/jvm/functions/Function0;)V", "loadFont", "(Lkotlin/jvm/functions/Function1;Ljava/util/Map;Ljava/util/Map;Lkotlin/jvm/functions/Function0;)V", "userFormula", "getUserFormula", "()Lcom/example/xie/workbench/fonts/FormulaGlyphSettings;", "font", "name", WindowExtensionsConstants.LAYOUT_PACKAGE, "Lcom/example/xie/workbench/writing/PathDocument;", "draft", "Lcom/example/xie/workbench/EditorDraft;", "effects", "Lcom/example/xie/workbench/writing/WritingEffects;", "layoutResolved", "estimate", "", OperatorName.CURVE_TO, "choice", "Lcom/example/xie/workbench/FontChoice;", "p", "Lcom/example/xie/workbench/PageParameters;", "e", "noteChoice", "index", "", "style", "Lcom/example/xie/workbench/writing/NoteTextStyle;", "choose", "Lkotlin/Function2;", "noteFormulaLayout", "Lcom/example/xie/workbench/writing/GridFormula$Result;", "line", "Lcom/example/xie/workbench/writing/NoteLine;", "glyphIndex", "row", "rowOffset", "offset", "end", "notePage", "Lcom/example/xie/workbench/writing/WritingPage;", "page", "inputLines", "pageParameters", "outlineFast", "", "firstRow", "gridPage", "cells", "Lcom/example/xie/workbench/writing/GridCell;", "anchor", "strokes", "x", OperatorName.CURVE_TO_REPLICATE_FINAL_POINT, "maxW", "maxH", "ha", "formulaChoice", "fallback", "variant", "Lcom/example/xie/workbench/writing/GfontGlyph;", "column", "connectStrokes", "shape", "size", "reorder", "contain", "left", "top", "right", "bottom", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final class WritingEngine {
    public static final int $stable = 8;
    private final Map<Character, List<PenStroke>> chemicalSymbols;
    private final Function0<FormulaGlyphSettings> formulaProvider;
    private final Map<Character, List<PenStroke>> formulaSymbols;
    private final Function1<String, GfontData> loadNative;
    private final OutlineFontProvider outlineFonts;

    /* JADX INFO: compiled from: WritingEngine.kt */
    @Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[GridAlignment.values().length];
            try {
                iArr[GridAlignment.Center.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[GridAlignment.Right.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private static final float contain$offset(float f, float f2, float f3, float f4) {
        float f5 = f < f3 ? f3 - f : 0.0f;
        float f6 = f2 + f5;
        return f6 > f4 ? f5 + (f4 - f6) : f5;
    }

    static final FormulaGlyphSettings layout$lambda$14(FormulaGlyphSettings formulaGlyphSettings) {
        return formulaGlyphSettings;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private WritingEngine(Function1<? super String, GfontData> function1, OutlineFontProvider outlineFontProvider, Map<Character, ? extends List<PenStroke>> map, Map<Character, ? extends List<PenStroke>> map2, Function0<FormulaGlyphSettings> function0) {
        this.loadNative = function1;
        this.outlineFonts = outlineFontProvider;
        this.formulaSymbols = map;
        this.chemicalSymbols = map2;
        this.formulaProvider = function0;
    }

    public /* synthetic */ WritingEngine(Map map, OutlineFontProvider outlineFontProvider, Map map2, Map map3, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((Map<String, GfontData>) map, (i & 2) != 0 ? null : outlineFontProvider, (Map<Character, ? extends List<PenStroke>>) ((i & 4) != 0 ? MapsKt.emptyMap() : map2), (Map<Character, ? extends List<PenStroke>>) ((i & 8) != 0 ? MapsKt.emptyMap() : map3), (Function0<FormulaGlyphSettings>) ((i & 16) != 0 ? new Function0() { // from class: com.example.xie.workbench.writing.WritingEngine$$ExternalSyntheticLambda18
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return WritingEngine._init_$lambda$0();
            }
        } : function0));
    }

    static final FormulaGlyphSettings _init_$lambda$0() {
        return new FormulaGlyphSettings(null, null, 3, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WritingEngine(final Map<String, GfontData> fonts, OutlineFontProvider outlineFontProvider, Map<Character, ? extends List<PenStroke>> formulaSymbols, Map<Character, ? extends List<PenStroke>> chemicalSymbols, Function0<FormulaGlyphSettings> formulaProvider) {
        this((Function1<? super String, GfontData>) new Function1() { // from class: com.example.xie.workbench.writing.WritingEngine$$ExternalSyntheticLambda34
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WritingEngine._init_$lambda$2(fonts, (String) obj);
            }
        }, outlineFontProvider, formulaSymbols, chemicalSymbols, formulaProvider);
        Intrinsics.checkNotNullParameter(fonts, "fonts");
        Intrinsics.checkNotNullParameter(formulaSymbols, "formulaSymbols");
        Intrinsics.checkNotNullParameter(chemicalSymbols, "chemicalSymbols");
        Intrinsics.checkNotNullParameter(formulaProvider, "formulaProvider");
    }

    static final GfontData _init_$lambda$2(Map map, String name) {
        Object next;
        Intrinsics.checkNotNullParameter(name, "name");
        Iterator it = map.entrySet().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!StringsKt.equals((String) ((Map.Entry) next).getKey(), name, true));
        Map.Entry entry = (Map.Entry) next;
        if (entry != null) {
            return (GfontData) entry.getValue();
        }
        return null;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WritingEngine(Function1<? super String, GfontData> loadFont, Map<Character, ? extends List<PenStroke>> formulaSymbols, Map<Character, ? extends List<PenStroke>> chemicalSymbols, Function0<FormulaGlyphSettings> formulaProvider) {
        this(loadFont, (OutlineFontProvider) null, formulaSymbols, chemicalSymbols, formulaProvider);
        Intrinsics.checkNotNullParameter(loadFont, "loadFont");
        Intrinsics.checkNotNullParameter(formulaSymbols, "formulaSymbols");
        Intrinsics.checkNotNullParameter(chemicalSymbols, "chemicalSymbols");
        Intrinsics.checkNotNullParameter(formulaProvider, "formulaProvider");
    }

    public /* synthetic */ WritingEngine(Function1 function1, Map map, Map map2, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(function1, (i & 2) != 0 ? MapsKt.emptyMap() : map, (i & 4) != 0 ? MapsKt.emptyMap() : map2, (i & 8) != 0 ? new Function0() { // from class: com.example.xie.workbench.writing.WritingEngine$$ExternalSyntheticLambda19
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return WritingEngine._init_$lambda$3();
            }
        } : function0);
    }

    static final FormulaGlyphSettings _init_$lambda$3() {
        return new FormulaGlyphSettings(null, null, 3, null);
    }

    private final FormulaGlyphSettings getUserFormula() {
        return this.formulaProvider.invoke();
    }

    private final GfontData font(String name) {
        GfontData gfontDataInvoke = this.loadNative.invoke(name);
        if (gfontDataInvoke != null) {
            return gfontDataInvoke;
        }
        throw new IllegalStateException(("字体“" + name + "”尚未接入真实字形，请选择 blood8-2（blood8）").toString());
    }

    public static /* synthetic */ PathDocument layout$default(WritingEngine writingEngine, EditorDraft editorDraft, WritingEffects writingEffects, int i, Object obj) {
        if ((i & 2) != 0) {
            writingEffects = editorDraft.getWritingEffects();
        }
        return writingEngine.layout(editorDraft, writingEffects);
    }

    static final PathDocument layout$lambda$4(WritingEngine writingEngine, WritingEffects writingEffects, EditorDraft it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return writingEngine.layout(it, writingEffects);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:23:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:26:0x00cb  */
    public final PathDocument layout(EditorDraft draft, final WritingEffects effects) {
        List listEmptyList;
        ArrayList arrayListEmptyList;
        Intrinsics.checkNotNullParameter(draft, "draft");
        Intrinsics.checkNotNullParameter(effects, "effects");
        if (draft.getMode().isPageEditor()) {
            return LessonLayout.INSTANCE.layout(draft.copy((12287 & 1) != 0 ? draft.mode : null, (12287 & 2) != 0 ? draft.text : null, (12287 & 4) != 0 ? draft.parameters : null, (12287 & 8) != 0 ? draft.page : 0, (12287 & 16) != 0 ? draft.asset : null, (12287 & 32) != 0 ? draft.fontChoices : null, (12287 & 64) != 0 ? draft.saved : false, (12287 & 128) != 0 ? draft.desktopExtensions : null, (12287 & 256) != 0 ? draft.writingEffects : effects, (12287 & 512) != 0 ? draft.baselineOverrides : null, (12287 & 1024) != 0 ? draft.fondant : null, (12287 & 2048) != 0 ? draft.grid : null, (12287 & 4096) != 0 ? draft.note : null, (12287 & 8192) != 0 ? draft.lesson : null), new Function1() { // from class: com.example.xie.workbench.writing.WritingEngine$$ExternalSyntheticLambda37
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return WritingEngine.layout$lambda$4(this.f$0, effects, (EditorDraft) obj);
                }
            });
        }
        final FormulaGlyphSettings formulaGlyphSettingsInvoke = this.formulaProvider.invoke();
        if (StringsKt.isBlank(formulaGlyphSettingsInvoke.getFontName())) {
            listEmptyList = CollectionsKt.emptyList();
        } else if (draft.getMode() == CreationMode.GRID) {
            List<String> listLines = StringsKt.lines(draft.getText());
            if ((listLines instanceof Collection) && listLines.isEmpty()) {
                if (draft.getMode() == CreationMode.NOTE) {
                }
                listEmptyList = CollectionsKt.emptyList();
            } else {
                Iterator<T> it = listLines.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (GridPagination.INSTANCE.formulaSource((String) it.next(), draft.getNote().getFormulaMode()) != null) {
                        }
                    } else if (draft.getMode() == CreationMode.NOTE || draft.getNote().getFormulaMode() == NoteFormulaMode.Plain) {
                        listEmptyList = CollectionsKt.emptyList();
                    }
                    listEmptyList = CollectionsKt.listOf(new FontChoice(formulaGlyphSettingsInvoke.getFontName(), 0, 0, 6, null));
                }
            }
        } else {
            if (draft.getMode() == CreationMode.NOTE) {
            }
            listEmptyList = CollectionsKt.emptyList();
        }
        if (draft.getMode() == CreationMode.NOTE) {
            List<NoteTextStyle> spans = draft.getNote().getSpans();
            ArrayList arrayList = new ArrayList();
            Iterator<T> it2 = spans.iterator();
            while (it2.hasNext()) {
                List<String> fonts = ((NoteTextStyle) it2.next()).getFonts();
                if (fonts == null) {
                    fonts = CollectionsKt.emptyList();
                }
                CollectionsKt.addAll(arrayList, fonts);
            }
            List listDistinct = CollectionsKt.distinct(arrayList);
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : listDistinct) {
                String str = (String) obj;
                List<FontChoice> fontChoices = draft.getFontChoices();
                if (!(fontChoices instanceof Collection) || !fontChoices.isEmpty()) {
                    Iterator<T> it3 = fontChoices.iterator();
                    do {
                        if (it3.hasNext()) {
                        }
                    } while (!Intrinsics.areEqual(((FontChoice) it3.next()).getName(), str));
                }
                arrayList2.add(obj);
            }
            ArrayList arrayList3 = arrayList2;
            ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
            Iterator it4 = arrayList3.iterator();
            while (it4.hasNext()) {
                arrayList4.add(new FontChoice((String) it4.next(), 0, 0, 6, null));
            }
            arrayListEmptyList = arrayList4;
        } else {
            arrayListEmptyList = CollectionsKt.emptyList();
        }
        List<FontChoice> listPlus = CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) draft.getFontChoices(), (Iterable) arrayListEmptyList), (Iterable) listEmptyList);
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(listPlus, 10)), 16));
        for (FontChoice fontChoice : listPlus) {
            GfontData gfontDataInvoke = this.loadNative.invoke(fontChoice.getName());
            if (gfontDataInvoke != null) {
                Function0<GfontData> function0 = gfontDataInvoke.getModeVariants().get(effects.getPathMode());
                GfontData gfontDataInvoke2 = function0 != null ? function0.invoke() : null;
                if (effects.getPathMode() == TextGlyphPathMode.Outline && gfontDataInvoke2 == null) {
                    throw new IllegalArgumentException(("字体“" + fontChoice.getName() + "”没有轮廓数据，请选轮廓字体或日常书写").toString());
                }
                if (gfontDataInvoke2 != null) {
                    gfontDataInvoke = gfontDataInvoke2;
                }
            } else {
                OutlineFontProvider outlineFontProvider = this.outlineFonts;
                if (outlineFontProvider == null || !outlineFontProvider.supports(fontChoice.getName())) {
                    throw new IllegalArgumentException(("字体“" + fontChoice.getName() + "”尚未接入真实字形，请选择内置 GFONT 或系统字体").toString());
                }
                if (effects.getPathMode() == TextGlyphPathMode.NativeSingleLine) {
                    throw new IllegalArgumentException(("仅原生单线模式不输出系统字体“" + fontChoice.getName() + "”，请选择 GFONT").toString());
                }
                OutlineFontProvider outlineFontProvider2 = this.outlineFonts;
                Intrinsics.checkNotNull(outlineFontProvider2);
                gfontDataInvoke = outlineFontProvider2.load(fontChoice.getName(), draft.getText(), effects.getPathMode());
            }
            Pair pairM451to = TuplesKt.m451to(fontChoice.getName(), gfontDataInvoke);
            linkedHashMap.put(pairM451to.getFirst(), pairM451to.getSecond());
        }
        return new WritingEngine(linkedHashMap, this.outlineFonts, this.formulaSymbols, this.chemicalSymbols, (Function0<FormulaGlyphSettings>) new Function0() { // from class: com.example.xie.workbench.writing.WritingEngine$$ExternalSyntheticLambda38
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return WritingEngine.layout$lambda$14(formulaGlyphSettingsInvoke);
            }
        }).layoutResolved(draft, effects);
    }

    /* JADX WARN: Code duplicated, block: B:129:0x0324  */
    /* JADX WARN: Code duplicated, block: B:254:0x0875  */
    private final PathDocument layoutResolved(final EditorDraft draft, final WritingEffects effects) throws IOException {
        PageParameters pageParameters;
        PageParameters pageParametersCopy$default;
        boolean z;
        WritingEffects writingEffects;
        String str;
        PageParameters pageParameters2;
        int i;
        boolean z2;
        ArrayList arrayListFit;
        Iterator it;
        ArrayList arrayList;
        WritingEngine writingEngine;
        List<FontChoice> list;
        boolean z3;
        String str2;
        int i2;
        PageParameters pageParameters3;
        final PageParameters pageParameters4;
        List listListOf;
        boolean z4;
        PageParameters pageParameters5;
        final PageParameters pageParametersCopy$default2;
        String str3;
        String str4;
        WritingPage writingPage;
        final WritingEngine writingEngine2 = this;
        final EditorDraft editorDraft = draft;
        if (editorDraft.getMode() == CreationMode.FONDANT) {
            throw new IllegalArgumentException("翻糖路径不在本阶段范围".toString());
        }
        if (!editorDraft.getDesktopExtensions().isEmpty()) {
            throw new IllegalArgumentException("此模版含尚未转换的电脑版扩展参数，不能忽略后生成真实路径".toString());
        }
        if (editorDraft.getFontChoices().isEmpty()) {
            throw new IllegalArgumentException("请先选择真实字体".toString());
        }
        Iterator<T> it2 = editorDraft.getFontChoices().iterator();
        while (it2.hasNext()) {
            writingEngine2.font(((FontChoice) it2.next()).getName());
        }
        final List<FontChoice> listSequence = DesktopFontMixer.INSTANCE.sequence(editorDraft.getFontChoices(), effects.getFontSeed());
        final Map<Character, List<PenStroke>> map = editorDraft.getNote().getFormulaMode() == NoteFormulaMode.Chemistry ? writingEngine2.chemicalSymbols : writingEngine2.formulaSymbols;
        String str5 = "";
        String strJoinToString$default = editorDraft.getMode() == CreationMode.GRID ? CollectionsKt.joinToString$default(StringsKt.lines(editorDraft.getText()), "", null, null, 0, null, new Function1() { // from class: com.example.xie.workbench.writing.WritingEngine$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WritingEngine.layoutResolved$lambda$24(editorDraft, writingEngine2, effects, map, (String) obj);
            }
        }, 30, null) : editorDraft.getText();
        StringBuilder sb = new StringBuilder();
        int length = strJoinToString$default.length();
        for (int i3 = 0; i3 < length; i3++) {
            char cCharAt = strJoinToString$default.charAt(i3);
            if (!CharsKt.isWhitespace(cCharAt) && !NotePagination.INSTANCE.invisible(cCharAt)) {
                List<FontChoice> fontChoices = editorDraft.getFontChoices();
                if (!(fontChoices instanceof Collection) || !fontChoices.isEmpty()) {
                    Iterator<T> it3 = fontChoices.iterator();
                    do {
                        if (!it3.hasNext()) {
                            sb.append(cCharAt);
                            break;
                        }
                    } while (!writingEngine2.font(((FontChoice) it3.next()).getName()).getGlyphs().containsKey(Character.valueOf(cCharAt)));
                } else {
                    sb.append(cCharAt);
                    break;
                    break;
                }
            }
        }
        String strJoinToString$default2 = CollectionsKt.joinToString$default(CollectionsKt.distinct(StringsKt.toList(sb.toString())), "", null, null, 0, null, null, 62, null);
        PageParameters parameters = editorDraft.getParameters();
        float height = 0.0f;
        if (editorDraft.getMode() == CreationMode.GRID) {
            List<List<GridCell>> listPages = GridPagination.INSTANCE.pages(editorDraft.getText(), parameters, effects, editorDraft.getGrid(), editorDraft.getNote().getFormulaMode(), editorDraft.getNote());
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listPages, 10));
            for (List<GridCell> list2 : listPages) {
                try {
                    writingPage = writingEngine2.gridPage(list2, editorDraft, effects, new WritingEngine$layoutResolved$pages$1$1(listSequence, writingEngine2));
                } catch (Exception e) {
                    List<String> listLines = GridPagination.INSTANCE.lines(list2, parameters);
                    List listEmptyList = CollectionsKt.emptyList();
                    List listEmptyList2 = CollectionsKt.emptyList();
                    String message = e.getMessage();
                    if (message == null) {
                        message = "当前页排版失败";
                    }
                    writingPage = new WritingPage(listLines, listEmptyList, listEmptyList2, null, message, null, null, 0, null, Videoio.CAP_PROP_XI_CC_MATRIX_21, null);
                }
                arrayList2.add(writingPage);
            }
            arrayListFit = arrayList2;
            z2 = true;
            i = 10;
            pageParameters2 = parameters;
            writingEffects = effects;
            str = "";
        } else {
            boolean zAlternating = NotePages.INSTANCE.alternating(parameters);
            if (zAlternating) {
                pageParameters = parameters;
                pageParametersCopy$default = PageParameters.copy$default(pageParameters, 0.0f, 0.0f, 0, 0, 0, 0.0f, 0.0f, 0.0f, 0.0f, null, null, 0, 0, false, false, false, false, true, 0.0f, false, 0, 0, 4063231, null);
            } else {
                pageParameters = parameters;
                pageParametersCopy$default = pageParameters;
            }
            int i4 = 2;
            if (strJoinToString$default2.length() == 0 && effects.getPathMode() == TextGlyphPathMode.Outline && editorDraft.getFontChoices().size() == 1 && editorDraft.getNote().getSpans().isEmpty()) {
                List<GridAlignment> alignments = editorDraft.getNote().getAlignments();
                if (!(alignments instanceof Collection) || !alignments.isEmpty()) {
                    Iterator<T> it4 = alignments.iterator();
                    while (true) {
                        if (it4.hasNext()) {
                            if (((GridAlignment) it4.next()) == null) {
                            }
                        } else if (editorDraft.getBaselineOverrides().isEmpty() && effects.getBaseline() == 100) {
                            if (effects.getLeftIncrease() != 0.0f || effects.getRightIncrease() != 0.0f) {
                                String text = editorDraft.getText();
                                int i5 = 0;
                                while (true) {
                                    if (i5 < text.length()) {
                                        if (!StringsKt.contains$default((CharSequence) effects.getWidthCharacters(), text.charAt(i5), false, 2, (Object) null)) {
                                            i5++;
                                        }
                                    } else if (effects.getJitter() != 0 && effects.getSizeMin() == 100 && effects.getSizeMax() == 100 && effects.getSpacingMin() == 100 && effects.getSpacingMax() == 100 && effects.getHorizontalMin() == 100 && effects.getHorizontalMax() == 100 && effects.getVerticalMin() == 100 && effects.getVerticalMax() == 100 && effects.getRotationMin() == 0 && effects.getRotationMax() == 0) {
                                        EnumEntries<CursiveLanguage> entries = CursiveLanguage.getEntries();
                                        if (!(entries instanceof Collection) || !entries.isEmpty()) {
                                            Iterator<CursiveLanguage> it5 = entries.iterator();
                                            while (true) {
                                                if (it5.hasNext()) {
                                                    CursiveSetting cursiveSetting = it5.next().setting(effects);
                                                    if (!cursiveSetting.getEnabled() || cursiveSetting.getFrequency() <= 0) {
                                                    }
                                                }
                                            }
                                        }
                                        z = true;
                                    }
                                }
                            } else if (effects.getJitter() != 0) {
                            }
                        }
                        z = false;
                    }
                } else if (editorDraft.getBaselineOverrides().isEmpty()) {
                    z = false;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            final PageParameters pageParameters6 = pageParametersCopy$default;
            Object obj = null;
            boolean z5 = false;
            final PageParameters pageParameters7 = pageParameters;
            WritingEngine writingEngine3 = this;
            List<FontChoice> list3 = listSequence;
            List<List<NoteLine>> listPages2 = NotePagination.INSTANCE.pages(editorDraft.getText(), pageParameters6, effects, new WritingEngine$layoutResolved$pages$raw$1(editorDraft, writingEngine2, pageParameters6, pageParameters, effects, listSequence), draft.getNote().getFormulaMode(), draft.getNote(), new Function3() { // from class: com.example.xie.workbench.writing.WritingEngine$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                    return WritingEngine.layoutResolved$lambda$34(draft, pageParameters6, pageParameters7, effects, this, listSequence, (String) obj2, (List) obj3, ((Integer) obj4).intValue());
                }
            });
            PageParameters pageParameters8 = pageParameters6;
            ArrayList arrayList3 = new ArrayList();
            Iterator it6 = listPages2.iterator();
            int i6 = 0;
            while (it6.hasNext()) {
                Object next = it6.next();
                int i7 = i6 + 1;
                if (i6 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                List list4 = (List) next;
                if (zAlternating) {
                    int iCount$default = NotePages.count$default(NotePages.INSTANCE, pageParameters8, z5, i4, obj);
                    int i8 = NotePages.INSTANCE.totalRows(pageParameters8) * i6;
                    List listCreateListBuilder = CollectionsKt.createListBuilder();
                    int i9 = i6 * 2;
                    List list5 = list4;
                    it = it6;
                    arrayList = arrayList3;
                    z3 = zAlternating;
                    list = list3;
                    PageParameters pageParameters9 = pageParameters8;
                    writingEngine = this;
                    listCreateListBuilder.add(writingEngine.notePage(i9, CollectionsKt.take(list5, iCount$default), NotePages.INSTANCE.side(pageParameters8, z5), effects, new WritingEngine$layoutResolved$pages$raw$3$1$1(list3, writingEngine3), draft, 0, z, i8));
                    List listDrop = CollectionsKt.drop(list5, iCount$default);
                    if (!(listDrop instanceof Collection) || !listDrop.isEmpty()) {
                        Iterator it7 = listDrop.iterator();
                        while (true) {
                            if (!it7.hasNext()) {
                                z4 = true;
                                break;
                            }
                            if (!((NoteLine) it7.next()).getPadding()) {
                                listCreateListBuilder.add(writingEngine.notePage(i9 + 1, CollectionsKt.drop(list5, iCount$default), NotePages.INSTANCE.side(pageParameters9, true), effects, new WritingEngine$layoutResolved$pages$raw$3$1$3(list, writingEngine), draft, 0, z, i8 + iCount$default));
                                z4 = true;
                                break;
                            }
                        }
                    } else {
                        z4 = true;
                        break;
                    }
                    listListOf = CollectionsKt.build(listCreateListBuilder);
                    pageParameters4 = pageParameters;
                    i2 = 2;
                    pageParameters3 = pageParameters9;
                    str2 = str5;
                } else {
                    it = it6;
                    PageParameters pageParameters10 = pageParameters8;
                    arrayList = arrayList3;
                    writingEngine = writingEngine3;
                    list = list3;
                    z3 = zAlternating;
                    if (pageParameters.getDoublePage()) {
                        int i10 = i6;
                        str2 = str5;
                        PageParameters pageParameters11 = pageParameters;
                        int iCount$default2 = NotePages.count$default(NotePages.INSTANCE, pageParameters11, false, 2, null);
                        List list6 = list4;
                        i2 = 2;
                        pageParameters3 = pageParameters10;
                        pageParameters4 = pageParameters11;
                        WritingPage writingPageNotePage$default = notePage$default(writingEngine, i10, CollectionsKt.take(list6, iCount$default2), NotePages.INSTANCE.side(pageParameters11, false), effects, new WritingEngine$layoutResolved$pages$raw$3$left$1(list, writingEngine), draft, 0, z, 0, 256, null);
                        WritingPage writingPageNotePage$default2 = notePage$default(writingEngine, i10, CollectionsKt.drop(list6, iCount$default2), NotePages.INSTANCE.side(pageParameters4, true), effects, new WritingEngine$layoutResolved$pages$raw$3$right$1(list, writingEngine), draft, iCount$default2, z, 0, 256, null);
                        List listPlus = CollectionsKt.plus((Collection) writingPageNotePage$default.getLines(), (Iterable) writingPageNotePage$default2.getLines());
                        List listPlus2 = CollectionsKt.plus((Collection) writingPageNotePage$default.getStrokes(), (Iterable) GlyphGeometryKt.transform(writingPageNotePage$default2.getStrokes(), new Function1() { // from class: com.example.xie.workbench.writing.WritingEngine$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return WritingEngine.layoutResolved$lambda$39$lambda$37(pageParameters4, (PenPoint) obj2);
                            }
                        }));
                        List<GlyphPlacement> glyphs = writingPageNotePage$default.getGlyphs();
                        List<GlyphPlacement> glyphs2 = writingPageNotePage$default2.getGlyphs();
                        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(glyphs2, 10));
                        for (GlyphPlacement glyphPlacement : glyphs2) {
                            arrayList4.add(GlyphPlacement.copy$default(glyphPlacement, null, null, glyphPlacement.getRow() + iCount$default2, 0, glyphPlacement.getFirstStroke() + writingPageNotePage$default.getStrokes().size(), 0, 0, null, null, null, PointerIconCompat.TYPE_HELP, null));
                        }
                        List listPlus3 = CollectionsKt.plus((Collection) glyphs, (Iterable) arrayList4);
                        String missingCharacters = writingPageNotePage$default.getMissingCharacters();
                        if (missingCharacters == null) {
                            missingCharacters = str2;
                        }
                        String missingCharacters2 = writingPageNotePage$default2.getMissingCharacters();
                        if (missingCharacters2 == null) {
                            missingCharacters2 = str2;
                        }
                        String strJoinToString$default3 = CollectionsKt.joinToString$default(CollectionsKt.distinct(StringsKt.toList(missingCharacters + missingCharacters2)), str2, null, null, 0, null, null, 62, null);
                        String validationError = writingPageNotePage$default.getValidationError();
                        if (validationError == null) {
                            validationError = writingPageNotePage$default2.getValidationError();
                        }
                        listListOf = CollectionsKt.listOf(new WritingPage(listPlus, listPlus2, listPlus3, strJoinToString$default3, validationError, CollectionsKt.plus((Collection) writingPageNotePage$default.getSourceLines(), (Iterable) writingPageNotePage$default2.getSourceLines()), CollectionsKt.plus((Collection) writingPageNotePage$default.getSourceAnchors(), (Iterable) writingPageNotePage$default2.getSourceAnchors()), 0, null, KyberEngine.KyberPolyBytes, null));
                    } else {
                        int i11 = i6;
                        str2 = str5;
                        PageParameters pageParameters12 = pageParameters;
                        pageParameters3 = pageParameters10;
                        listListOf = CollectionsKt.listOf(notePage$default(writingEngine, i11, list4, pageParameters12, effects, new WritingEngine$layoutResolved$pages$raw$3$2(list, writingEngine), draft, 0, z, 0, 256, null));
                        pageParameters4 = pageParameters12;
                        i2 = 2;
                    }
                }
                arrayList3 = arrayList;
                CollectionsKt.addAll(arrayList3, listListOf);
                writingEngine3 = writingEngine;
                list3 = list;
                pageParameters8 = pageParameters3;
                i6 = i7;
                i4 = i2;
                it6 = it;
                str5 = str2;
                obj = null;
                z5 = false;
                pageParameters = pageParameters4;
                zAlternating = z3;
            }
            editorDraft = draft;
            writingEffects = effects;
            writingEngine2 = writingEngine3;
            boolean z6 = zAlternating;
            str = str5;
            pageParameters2 = pageParameters;
            i = 10;
            z2 = true;
            ArrayList arrayList5 = arrayList3;
            arrayListFit = (pageParameters2.getDoublePage() || z6 || editorDraft.getNote().getFormulaMode() != NoteFormulaMode.Plain) ? arrayList5 : NotePaperLayout.INSTANCE.fit(arrayList5, pageParameters2, writingEffects, editorDraft.getNote());
            if (pageParameters2.getOutputBorders() && !StringsKt.isBlank(editorDraft.getText())) {
                List<WritingPage> list7 = arrayListFit;
                ArrayList arrayList6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list7, 10));
                int i12 = 0;
                for (Object obj2 : list7) {
                    int i13 = i12 + 1;
                    if (i12 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    WritingPage writingPage2 = (WritingPage) obj2;
                    List<PenStroke> listBorders = NotePages.INSTANCE.borders(pageParameters2, Integer.valueOf(i12));
                    arrayList6.add(WritingPage.copy$default(writingPage2, null, CollectionsKt.plus((Collection) writingPage2.getStrokes(), (Iterable) listBorders), null, null, null, null, null, listBorders.size(), null, 381, null));
                    i12 = i13;
                }
                arrayListFit = arrayList6;
            }
        }
        if (editorDraft.getMode() == CreationMode.NOTE) {
            pageParameters5 = pageParameters2;
            pageParametersCopy$default2 = PageParameters.copy$default(pageParameters5, NotePages.INSTANCE.width(pageParameters2), 0.0f, 0, 0, 0, 0.0f, 0.0f, 0.0f, 0.0f, null, null, 0, 0, false, false, false, false, false, 0.0f, false, 0, 0, 4063230, null);
        } else {
            pageParameters5 = pageParameters2;
            pageParametersCopy$default2 = pageParameters5;
        }
        boolean z7 = pageParameters5.getRotation() == 90 ? z2 : false;
        float height2 = z7 ? pageParameters5.getHeight() : pageParametersCopy$default2.getWidth();
        float width = z7 ? pageParametersCopy$default2.getWidth() : pageParameters5.getHeight();
        float width2 = (z7 && editorDraft.getMode() == CreationMode.NOTE) ? (pageParametersCopy$default2.getWidth() - pageParameters5.getHeight()) / 2.0f : 0.0f;
        if (z7 && editorDraft.getMode() == CreationMode.NOTE) {
            height = (pageParameters5.getHeight() - pageParametersCopy$default2.getWidth()) / 2.0f;
        }
        float f = height;
        List<WritingPage> list8 = arrayListFit;
        ArrayList arrayList7 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list8, i));
        for (WritingPage writingPageCopy$default : list8) {
            if (pageParameters5.getRotation() != 0) {
                writingPageCopy$default = WritingPage.copy$default(writingPageCopy$default, null, GlyphGeometryKt.transform(writingPageCopy$default.getStrokes(), new Function1() { // from class: com.example.xie.workbench.writing.WritingEngine$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        return WritingEngine.layoutResolved$lambda$42$lambda$41(editorDraft, pageParametersCopy$default2, (PenPoint) obj3);
                    }
                }), null, null, null, null, null, 0, null, Videoio.CAP_PROP_XI_DEBOUNCE_T1, null);
            }
            arrayList7.add(GlyphGeometryKt.fitNearPaperEdges(writingPageCopy$default, width2, f, width2 + height2, f + width));
        }
        ArrayList arrayList8 = arrayList7;
        if (editorDraft.getMode() == CreationMode.NOTE) {
            ArrayList arrayList9 = new ArrayList();
            Iterator<T> it8 = list8.iterator();
            while (it8.hasNext()) {
                String missingCharacters3 = ((WritingPage) it8.next()).getMissingCharacters();
                if (missingCharacters3 != null) {
                    arrayList9.add(missingCharacters3);
                }
            }
            strJoinToString$default2 = CollectionsKt.joinToString$default(CollectionsKt.distinct(StringsKt.toList(CollectionsKt.joinToString$default(arrayList9, str, null, null, 0, null, null, 62, null))), str, null, null, 0, null, null, 62, null);
        }
        String str6 = strJoinToString$default2;
        if (StringsKt.isBlank(writingEngine2.getUserFormula().getFontName()) && writingEngine2.getUserFormula().getGlyphs().isEmpty()) {
            str4 = str;
        } else {
            String fontName = writingEngine2.getUserFormula().getFontName();
            String strSignature = HandwritingStyle.INSTANCE.signature(writingEngine2.getUserFormula().getGlyphs());
            String fontName2 = writingEngine2.getUserFormula().getFontName();
            if (StringsKt.isBlank(fontName2)) {
                fontName2 = null;
            }
            if (fontName2 == null) {
                str3 = str;
            } else {
                GfontData gfontDataInvoke = writingEngine2.loadNative.invoke(fontName2);
                String sha256 = gfontDataInvoke != null ? gfontDataInvoke.getSha256() : null;
                String str7 = ":" + (sha256 == null ? str : sha256);
                if (str7 == null) {
                    str3 = str;
                } else {
                    str3 = str7;
                }
            }
            str4 = ";formula:" + fontName + ":" + strSignature + str3;
        }
        List<FontChoice> fontChoices2 = editorDraft.getFontChoices();
        ArrayList arrayList10 = new ArrayList(CollectionsKt.collectionSizeOrDefault(fontChoices2, i));
        Iterator<T> it9 = fontChoices2.iterator();
        while (it9.hasNext()) {
            arrayList10.add(((FontChoice) it9.next()).getName());
        }
        ArrayList arrayList11 = arrayList10;
        List<NoteTextStyle> spans = editorDraft.getNote().getSpans();
        ArrayList arrayList12 = new ArrayList();
        Iterator<T> it10 = spans.iterator();
        while (it10.hasNext()) {
            List<String> fonts = ((NoteTextStyle) it10.next()).getFonts();
            if (fonts == null) {
                fonts = CollectionsKt.emptyList();
            }
            CollectionsKt.addAll(arrayList12, fonts);
        }
        return new PathDocument(arrayList8, str6, CollectionsKt.joinToString$default(CollectionsKt.distinct(CollectionsKt.plus((Collection) arrayList11, (Iterable) arrayList12)), ";", null, null, 0, null, new Function1() { // from class: com.example.xie.workbench.writing.WritingEngine$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj3) {
                return WritingEngine.layoutResolved$lambda$48(this.f$0, (String) obj3);
            }
        }, 30, null) + str4, writingEffects.getSeed(), null, height2, width, width2, f, TrialWritePolicy.INSTANCE.sourceHash(editorDraft.getText()), null, 1040, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FontChoice layoutResolved$choose(List<FontChoice> list, WritingEngine writingEngine, char c, int i) {
        Object next;
        int iAbs = Math.abs(i) % list.size();
        IntRange indices = CollectionsKt.getIndices(list);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(indices, 10));
        Iterator<Integer> it = indices.iterator();
        while (it.hasNext()) {
            arrayList.add(list.get((((IntIterator) it).nextInt() + iAbs) % list.size()));
        }
        Iterator it2 = arrayList.iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (!writingEngine.font(((FontChoice) next).getName()).getGlyphs().containsKey(Character.valueOf(c)));
        FontChoice fontChoice = (FontChoice) next;
        return fontChoice == null ? list.get(iAbs) : fontChoice;
    }

    static final CharSequence layoutResolved$lambda$24(EditorDraft editorDraft, WritingEngine writingEngine, WritingEffects writingEffects, Map map, String line) {
        Object objM8696constructorimpl;
        GfontData gfontDataInvoke;
        Map<Character, GfontGlyph> glyphs;
        Intrinsics.checkNotNullParameter(line, "line");
        NoteFormula.Source sourceFormulaSource = GridPagination.INSTANCE.formulaSource(line, editorDraft.getNote().getFormulaMode());
        if (sourceFormulaSource == null) {
            return line;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            List<Pair<Character, Integer>> listCharacters = GridFormula.INSTANCE.characters(sourceFormulaSource.getText());
            ArrayList arrayList = new ArrayList();
            for (Object obj : listCharacters) {
                Pair pair = (Pair) obj;
                if (writingEffects.getPathMode() == TextGlyphPathMode.Outline || (!map.containsKey(pair.getFirst()) && !writingEngine.getUserFormula().getGlyphs().containsKey(pair.getFirst()))) {
                    if (StringsKt.isBlank(writingEngine.getUserFormula().getFontName()) || (gfontDataInvoke = writingEngine.loadNative.invoke(writingEngine.getUserFormula().getFontName())) == null || (glyphs = gfontDataInvoke.getGlyphs()) == null || !glyphs.containsKey(pair.getFirst())) {
                        arrayList.add(obj);
                    }
                }
            }
            objM8696constructorimpl = Result.m8696constructorimpl(CollectionsKt.joinToString$default(arrayList, "", null, null, 0, null, new Function1() { // from class: com.example.xie.workbench.writing.WritingEngine$$ExternalSyntheticLambda36
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return WritingEngine.layoutResolved$lambda$24$lambda$23$lambda$22((Pair) obj2);
                }
            }, 30, null));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM8696constructorimpl = Result.m8696constructorimpl(ResultKt.createFailure(th));
        }
        Object obj2 = line;
        if (!Result.m8702isFailureimpl(objM8696constructorimpl)) {
            obj2 = objM8696constructorimpl;
        }
        return (CharSequence) obj2;
    }

    static final CharSequence layoutResolved$lambda$24$lambda$23$lambda$22(Pair it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return String.valueOf(((Character) it.getFirst()).charValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float layoutResolved$estimate(EditorDraft editorDraft, WritingEngine writingEngine, PageParameters pageParameters, PageParameters pageParameters2, WritingEffects writingEffects, List<FontChoice> list, char c, int i, int i2, int i3) {
        PageParameters pageParametersSide;
        NoteTextStyle noteTextStyleM327at = editorDraft.getNote().m327at(i2);
        FontChoice fontChoiceNoteChoice = writingEngine.noteChoice(c, i, noteTextStyleM327at, editorDraft, new WritingEngine$layoutResolved$pages$estimate$choice$1(list, writingEngine));
        if (pageParameters.getDoublePage()) {
            pageParametersSide = NotePages.INSTANCE.side(pageParameters, i3 >= NotePages.count$default(NotePages.INSTANCE, pageParameters, false, 2, null));
        } else {
            pageParametersSide = pageParameters2;
        }
        Integer size = noteTextStyleM327at.getSize();
        int iIntValue = size != null ? size.intValue() : pageParameters2.getFontScale();
        Float spacing = noteTextStyleM327at.getSpacing();
        return writingEngine.estimate(c, fontChoiceNoteChoice, PageParameters.copy$default(pageParametersSide, 0.0f, 0.0f, 0, 0, iIntValue, spacing != null ? spacing.floatValue() : pageParameters2.getLetterSpacing(), 0.0f, 0.0f, 0.0f, null, null, 0, 0, false, false, false, false, false, 0.0f, false, 0, 0, 4194255, null), writingEffects);
    }

    static final List layoutResolved$lambda$34(final EditorDraft editorDraft, final PageParameters pageParameters, final PageParameters pageParameters2, final WritingEffects writingEffects, final WritingEngine writingEngine, final List list, String text, List sources, int i) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(sources, "sources");
        return NoteFormula.INSTANCE.wrap(text, sources, editorDraft.getNote().getFormulaMode(), i, new Function2() { // from class: com.example.xie.workbench.writing.WritingEngine$$ExternalSyntheticLambda35
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Boolean.valueOf(WritingEngine.layoutResolved$lambda$34$lambda$33(pageParameters, pageParameters2, editorDraft, writingEffects, writingEngine, list, (NoteLine) obj, ((Integer) obj2).intValue()));
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:25:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:26:0x00a8  */
    static final boolean layoutResolved$lambda$34$lambda$33(PageParameters pageParameters, PageParameters pageParameters2, EditorDraft editorDraft, WritingEffects writingEffects, WritingEngine writingEngine, List list, NoteLine line, int i) {
        PageParameters pageParameters3;
        PageParameters pageParameters4;
        int iCount$default;
        Intrinsics.checkNotNullParameter(line, "line");
        int i2 = i % NotePages.INSTANCE.totalRows(pageParameters);
        boolean z = pageParameters.getDoublePage() && i2 >= NotePages.count$default(NotePages.INSTANCE, pageParameters, false, 2, null);
        PageParameters pageParametersSide = pageParameters.getDoublePage() ? NotePages.INSTANCE.side(pageParameters, z) : pageParameters2;
        NoteFormatting note = editorDraft.getNote();
        Integer num = (Integer) CollectionsKt.firstOrNull((List) line.getSourceIndices());
        NoteTextStyle noteTextStyleM327at = note.m327at(num != null ? num.intValue() : line.getAnchor());
        Integer indent = noteTextStyleM327at.getIndent();
        try {
            try {
                if (indent != null) {
                    PageParameters pageParametersCopy$default = PageParameters.copy$default(pageParametersSide, 0.0f, 0.0f, 0, 0, 0, 0.0f, 0.0f, 0.0f, 0.0f, null, null, indent.intValue(), 0, false, false, false, true, false, 0.0f, false, 0, 0, 4126719, null);
                    pageParameters3 = pageParametersSide;
                    if (pageParametersCopy$default != null) {
                        pageParameters4 = pageParametersCopy$default;
                    }
                    if (z) {
                        iCount$default = NotePages.count$default(NotePages.INSTANCE, pageParameters, false, 2, null);
                    } else {
                        iCount$default = 0;
                    }
                    int i3 = i2 - iCount$default;
                    PageParameters pageParameters5 = pageParameters4;
                    writingEngine.noteFormulaLayout(line, pageParameters5, writingEffects, editorDraft, new WritingEngine$layoutResolved$pages$raw$2$1$1(list, writingEngine), 0, i3, i2 - i3, NotePagination.INSTANCE.start(pageParameters5, i3, line.getParagraphFirst(), writingEffects, i, NotePagination.INSTANCE.lineIndent(pageParameters3, noteTextStyleM327at)), writingEffects.lineSpacing(i, true));
                    return true;
                }
                pageParameters3 = pageParametersSide;
                writingEngine.noteFormulaLayout(line, pageParameters5, writingEffects, editorDraft, new WritingEngine$layoutResolved$pages$raw$2$1$1(list, writingEngine), 0, i3, i2 - i3, NotePagination.INSTANCE.start(pageParameters5, i3, line.getParagraphFirst(), writingEffects, i, NotePagination.INSTANCE.lineIndent(pageParameters3, noteTextStyleM327at)), writingEffects.lineSpacing(i, true));
                return true;
            } catch (IllegalArgumentException e) {
                e = e;
                String message = e.getMessage();
                if (message == null || !StringsKt.contains$default(message, "超出行宽", (boolean) r9, 2, (Object) null)) {
                    throw e;
                }
                return 0;
            }
        } catch (IllegalArgumentException e2) {
            e = e2;
        }
        pageParameters4 = pageParameters3;
        if (z) {
            iCount$default = NotePages.count$default(NotePages.INSTANCE, pageParameters, false, 2, null);
        } else {
            iCount$default = 0;
        }
        int i4 = i2 - iCount$default;
        PageParameters pageParameters6 = pageParameters4;
    }

    static final PenPoint layoutResolved$lambda$39$lambda$37(PageParameters pageParameters, PenPoint it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new PenPoint(it.getX() + pageParameters.getWidth() + pageParameters.getPageGap(), it.getY());
    }

    static final PenPoint layoutResolved$lambda$42$lambda$41(EditorDraft editorDraft, PageParameters pageParameters, PenPoint it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return PaperRotation.INSTANCE.point(it, editorDraft.getMode(), pageParameters);
    }

    static final CharSequence layoutResolved$lambda$48(WritingEngine writingEngine, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return writingEngine.font(it).getSha256();
    }

    private final float estimate(char c, FontChoice choice, PageParameters p, WritingEffects e) {
        if (NotePagination.INSTANCE.invisible(c)) {
            return 0.0f;
        }
        if (CharsKt.isWhitespace(c)) {
            return NotePagination.INSTANCE.size(p, Intrinsics.areEqual(p.getDirection(), "横向") ? p.getFontScale() : DesktopFontMixer.INSTANCE.combinedSize(p.getFontScale(), choice.getSizePercent())) * 0.55f * (Intrinsics.areEqual(p.getDirection(), "横向") ? Math.max(e.getSpacingMin(), e.getSpacingMax()) / 100.0f : 1.0f);
        }
        GfontData gfontDataFont = font(choice.getName());
        float size = NotePagination.INSTANCE.size(p, DesktopFontMixer.INSTANCE.combinedSize(p.getFontScale(), choice.getSizePercent()));
        GfontGlyph gfontGlyph = gfontDataFont.getGlyphs().get(Character.valueOf(c));
        float fAdvance = GlyphGeometry.INSTANCE.advance(gfontGlyph, c, size, gfontDataFont.getSourceSize(), p.getLetterSpacing(), e, gfontDataFont.getNative());
        if (gfontDataFont.getNative() && gfontGlyph != null && gfontGlyph.getPoints().size() >= 2) {
            Iterator<T> it = gfontGlyph.getPoints().iterator();
            if (!it.hasNext()) {
                throw new NoSuchElementException();
            }
            float x = ((PenPoint) it.next()).getX();
            while (it.hasNext()) {
                x = Math.max(x, ((PenPoint) it.next()).getX());
            }
            Iterator<T> it2 = gfontGlyph.getPoints().iterator();
            if (!it2.hasNext()) {
                throw new NoSuchElementException();
            }
            float x2 = ((PenPoint) it2.next()).getX();
            while (it2.hasNext()) {
                x2 = Math.min(x2, ((PenPoint) it2.next()).getX());
            }
            float sourceSize = ((x - x2) * size) / gfontDataFont.getSourceSize();
            fAdvance = Math.max(fAdvance, ((Math.max(0.0f, (size - sourceSize) * 0.5f) + sourceSize) + p.getLetterSpacing()) - 1.0f);
        }
        return GlyphGeometry.INSTANCE.estimated(fAdvance, e);
    }

    private final FontChoice noteChoice(char c, int index, NoteTextStyle style, EditorDraft draft, Function2<? super Character, ? super Integer, FontChoice> choose) {
        Object next;
        List<String> fonts = style.getFonts();
        if (fonts != null) {
            Object obj = null;
            if (fonts.isEmpty()) {
                fonts = null;
            }
            if (fonts != null) {
                List<String> list = fonts;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                for (String str : list) {
                    Iterator<T> it = draft.getFontChoices().iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!Intrinsics.areEqual(((FontChoice) next).getName(), str));
                    FontChoice fontChoice = (FontChoice) next;
                    if (fontChoice == null) {
                        fontChoice = new FontChoice(str, 0, 0, 6, null);
                    }
                    arrayList.add(fontChoice);
                }
                List<FontChoice> listSequence = DesktopFontMixer.INSTANCE.sequence(arrayList, draft.getWritingEffects().getFontSeed());
                int iAbs = Math.abs(index) % listSequence.size();
                IntRange indices = CollectionsKt.getIndices(listSequence);
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(indices, 10));
                Iterator<Integer> it2 = indices.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(listSequence.get((((IntIterator) it2).nextInt() + iAbs) % listSequence.size()));
                }
                for (Object obj2 : arrayList2) {
                    if (font(((FontChoice) obj2).getName()).getGlyphs().containsKey(Character.valueOf(c))) {
                        obj = obj2;
                        break;
                    }
                }
                FontChoice fontChoice2 = (FontChoice) obj;
                return fontChoice2 == null ? listSequence.get(iAbs) : fontChoice2;
            }
        }
        return choose.invoke(Character.valueOf(c), Integer.valueOf(index));
    }

    private final GridFormula.Result noteFormulaLayout(final NoteLine line, final PageParameters p, final WritingEffects e, final EditorDraft draft, final Function2<? super Character, ? super Integer, FontChoice> choose, final int glyphIndex, int row, int rowOffset, float offset, float end) {
        final NoteFormula.Source source = line.getFormula() ? new NoteFormula.Source(line.getText(), CollectionsKt.toList(StringsKt.getIndices(line.getText())), line.getFormulaError()) : NoteFormula.INSTANCE.source(line.getText(), draft.getNote().getFormulaMode());
        final Map<Integer, Integer> mapScriptKinds = GridFormula.INSTANCE.scriptKinds(source.getText());
        NoteFormatting note = draft.getNote();
        Integer num = (Integer) CollectionsKt.firstOrNull((List) line.getSourceIndices());
        GridAlignment alignment = note.m327at(num != null ? num.intValue() : line.getAnchor()).getAlignment();
        if (alignment == null && (alignment = (GridAlignment) CollectionsKt.getOrNull(draft.getNote().getAlignments(), row + rowOffset)) == null) {
            if (row == 0 && Intrinsics.areEqual(p.getFirstLine(), "首行居中")) {
                alignment = GridAlignment.Center;
            } else {
                alignment = (row == 0 && Intrinsics.areEqual(p.getFirstLine(), "首行右对齐")) ? GridAlignment.Right : GridAlignment.Left;
            }
        }
        return GridFormula.INSTANCE.layout(source.getText(), Math.max(0.2f, (p.getWidth() - offset) - end), Math.max(0.1f, (p.getHeight() / p.getRows()) - NotePagination.INSTANCE.doubleLine(p)), NotePagination.size$default(NotePagination.INSTANCE, p, 0, 2, null), alignment, new Function1() { // from class: com.example.xie.workbench.writing.WritingEngine$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Float.valueOf(WritingEngine.noteFormulaLayout$lambda$59(p, source, draft, line, this, glyphIndex, choose, ((Integer) obj).intValue()));
            }
        }, new Function3() { // from class: com.example.xie.workbench.writing.WritingEngine$$ExternalSyntheticLambda22
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return Float.valueOf(WritingEngine.noteFormulaLayout$lambda$62(this.f$0, glyphIndex, draft, choose, line, source, ((Character) obj).charValue(), ((Integer) obj2).intValue(), ((Float) obj3).floatValue()));
            }
        }, new Function2() { // from class: com.example.xie.workbench.writing.WritingEngine$$ExternalSyntheticLambda32
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Float.valueOf(WritingEngine.noteFormulaLayout$lambda$64(draft, e, mapScriptKinds, line, source, ((Integer) obj).intValue(), ((Float) obj2).floatValue()));
            }
        }, new Function1() { // from class: com.example.xie.workbench.writing.WritingEngine$$ExternalSyntheticLambda33
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Float.valueOf(WritingEngine.noteFormulaLayout$lambda$65(p, draft, line, source, ((Integer) obj).intValue()));
            }
        });
    }

    private static final int noteFormulaLayout$original(NoteLine noteLine, NoteFormula.Source source, int i) {
        List<Integer> sourceIndices = noteLine.getSourceIndices();
        List<Integer> offsets = source.getOffsets();
        int iIntValue = ((i < 0 || i >= offsets.size()) ? 0 : offsets.get(i)).intValue();
        return ((iIntValue < 0 || iIntValue >= sourceIndices.size()) ? -1 : sourceIndices.get(iIntValue)).intValue();
    }

    private static final NoteTextStyle noteFormulaLayout$style(EditorDraft editorDraft, NoteLine noteLine, NoteFormula.Source source, int i) {
        return editorDraft.getNote().m327at(noteFormulaLayout$original(noteLine, source, i));
    }

    private static final FontChoice noteFormulaLayout$selected(WritingEngine writingEngine, int i, EditorDraft editorDraft, Function2<? super Character, ? super Integer, FontChoice> function2, NoteLine noteLine, NoteFormula.Source source, char c, int i2) {
        return writingEngine.formulaChoice(c, writingEngine.noteChoice(c, i + i2, noteFormulaLayout$style(editorDraft, noteLine, source, i2), editorDraft, function2));
    }

    static final float noteFormulaLayout$lambda$59(PageParameters pageParameters, NoteFormula.Source source, EditorDraft editorDraft, NoteLine noteLine, WritingEngine writingEngine, int i, Function2 function2, int i2) {
        Integer size = noteFormulaLayout$style(editorDraft, noteLine, source, i2).getSize();
        float fIntValue = (size != null ? size.intValue() : pageParameters.getFontScale()) / pageParameters.getFontScale();
        String text = source.getText();
        return (fIntValue * noteFormulaLayout$selected(writingEngine, i, editorDraft, function2, noteLine, source, (i2 < 0 || i2 >= text.length()) ? ' ' : text.charAt(i2), i2).getSizePercent()) / 100.0f;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0055 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x0056  */
    /* JADX WARN: Code duplicated, block: B:22:0x006a  */
    /* JADX WARN: Code duplicated, block: B:25:0x007a A[LOOP:0: B:23:0x0074->B:25:0x007a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:28:0x0099  */
    /* JADX WARN: Code duplicated, block: B:31:0x00a9 A[LOOP:1: B:29:0x00a3->B:31:0x00a9, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:34:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:36:0x00d7  */
    static final float noteFormulaLayout$lambda$62(WritingEngine writingEngine, int i, EditorDraft editorDraft, Function2 function2, NoteLine noteLine, NoteFormula.Source source, char c, int i2, float f) {
        float f2;
        float f3;
        float f4;
        Iterator<T> it;
        float x;
        Iterator<T> it2;
        float x2;
        GfontData gfontDataFont = writingEngine.font(noteFormulaLayout$selected(writingEngine, i, editorDraft, function2, noteLine, source, c, i2).getName());
        GfontGlyph gfontGlyph = gfontDataFont.getGlyphs().get(Character.valueOf(c));
        if (!CharsKt.isWhitespace(c)) {
            if (13312 <= c && c < 40960) {
                f3 = f;
            } else if (StringsKt.contains$default((CharSequence) "()[]{}", c, false, 2, (Object) null)) {
                f2 = 0.45f;
            } else {
                f2 = StringsKt.contains$default((CharSequence) ".,，。", c, false, 2, (Object) null) ? 0.32f : 0.64f;
            }
            if (gfontGlyph == null) {
                return f3;
            }
            f4 = 1.65f * f;
            it = gfontGlyph.getPoints().iterator();
            if (it.hasNext()) {
                throw new NoSuchElementException();
            }
            x = ((PenPoint) it.next()).getX();
            while (it.hasNext()) {
                x = Math.max(x, ((PenPoint) it.next()).getX());
            }
            it2 = gfontGlyph.getPoints().iterator();
            if (it2.hasNext()) {
                throw new NoSuchElementException();
            }
            x2 = ((PenPoint) it2.next()).getX();
            while (it2.hasNext()) {
                x2 = Math.min(x2, ((PenPoint) it2.next()).getX());
            }
            return Math.max(f3, Math.min(f4, ((((x - x2) * f) * 0.88f) / gfontDataFont.getSourceSize()) + (f * 0.08f)));
        }
        f2 = 0.3f;
        f3 = f2 * f;
        if (gfontGlyph == null) {
            return f3;
        }
        f4 = 1.65f * f;
        it = gfontGlyph.getPoints().iterator();
        if (it.hasNext()) {
            throw new NoSuchElementException();
        }
        x = ((PenPoint) it.next()).getX();
        while (it.hasNext()) {
            x = Math.max(x, ((PenPoint) it.next()).getX());
        }
        it2 = gfontGlyph.getPoints().iterator();
        if (it2.hasNext()) {
            throw new NoSuchElementException();
        }
        x2 = ((PenPoint) it2.next()).getX();
        while (it2.hasNext()) {
            x2 = Math.min(x2, ((PenPoint) it2.next()).getX());
        }
        return Math.max(f3, Math.min(f4, ((((x - x2) * f) * 0.88f) / gfontDataFont.getSourceSize()) + (f * 0.08f)));
    }

    static final float noteFormulaLayout$lambda$64(EditorDraft editorDraft, WritingEffects writingEffects, Map map, NoteLine noteLine, NoteFormula.Source source, int i, float f) {
        BaselineOverride baselineOverridePrevious;
        int iIntValue;
        float subscriptOffset;
        Integer baseline = noteFormulaLayout$style(editorDraft, noteLine, source, i).getBaseline();
        if (baseline != null) {
            iIntValue = baseline.intValue();
        } else {
            List<BaselineOverride> baselineOverrides = editorDraft.getBaselineOverrides();
            ListIterator<BaselineOverride> listIterator = baselineOverrides.listIterator(baselineOverrides.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    baselineOverridePrevious = null;
                    break;
                }
                baselineOverridePrevious = listIterator.previous();
                BaselineOverride baselineOverride = baselineOverridePrevious;
                int start = baselineOverride.getStart();
                int end = baselineOverride.getEnd();
                int iNoteFormulaLayout$original = noteFormulaLayout$original(noteLine, source, i);
                if (start <= iNoteFormulaLayout$original && iNoteFormulaLayout$original < end) {
                    break;
                }
            }
            BaselineOverride baselineOverride2 = baselineOverridePrevious;
            Integer numValueOf = baselineOverride2 != null ? Integer.valueOf(baselineOverride2.getValue()) : null;
            iIntValue = numValueOf != null ? numValueOf.intValue() : writingEffects.getBaseline();
        }
        float fBaseline = GlyphGeometry.INSTANCE.baseline(f, iIntValue);
        Integer num = (Integer) map.get(Integer.valueOf(i));
        if (num != null && num.intValue() == 1) {
            subscriptOffset = editorDraft.getNote().getSuperscriptOffset();
        } else {
            subscriptOffset = (num != null && num.intValue() == -1) ? editorDraft.getNote().getSubscriptOffset() : editorDraft.getNote().getNormalOffset();
        }
        return fBaseline + subscriptOffset;
    }

    static final float noteFormulaLayout$lambda$65(PageParameters pageParameters, EditorDraft editorDraft, NoteLine noteLine, NoteFormula.Source source, int i) {
        Float spacing = noteFormulaLayout$style(editorDraft, noteLine, source, i).getSpacing();
        return spacing != null ? spacing.floatValue() : pageParameters.getLetterSpacing();
    }

    static /* synthetic */ WritingPage notePage$default(WritingEngine writingEngine, int i, List list, PageParameters pageParameters, WritingEffects writingEffects, Function2 function2, EditorDraft editorDraft, int i2, boolean z, int i3, int i4, Object obj) {
        return writingEngine.notePage(i, list, pageParameters, writingEffects, function2, editorDraft, i2, z, (i4 & 256) != 0 ? (NotePages.INSTANCE.totalRows(editorDraft.getParameters()) * i) + i2 : i3);
    }

    /* JADX WARN: Failed to calculate best type for var: r0v50 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v50 ??, new type: com.example.xie.workbench.PageParameters
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r0v51 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v51 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r0v52 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v52 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r1v100 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v100 ??, new type: com.example.xie.workbench.writing.WritingEngine
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r1v43 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v43 ??, new type: com.example.xie.workbench.writing.WritingEngine
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r1v44 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v44 ??, new type: com.example.xie.workbench.writing.WritingEngine
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r1v53 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v53 ??, new type: com.example.xie.workbench.writing.WritingEngine
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r1v90 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v90 ??, new type: com.example.xie.workbench.writing.WritingEngine
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r1v96 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v96 ??, new type: com.example.xie.workbench.writing.WritingEngine
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r1v99 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v99 ??, new type: com.example.xie.workbench.writing.WritingEngine
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r7v13 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v13 ??, new type: com.example.xie.workbench.writing.WritingEngine
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r7v14 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v14 ??, new type: com.example.xie.workbench.writing.WritingEngine
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r7v49 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v49 ??, new type: com.example.xie.workbench.writing.WritingEngine
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r83v0 'this'  ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r83v0 'this'  ??, new type: com.example.xie.workbench.writing.WritingEngine
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to set immutable type for var: r83v0 'this'  ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r83v0 'this'  ??, new type: com.example.xie.workbench.writing.WritingEngine
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setImmutableType(TypeInferenceVisitor.java:111)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:102)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:102)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r13v1 ??, new type: char
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
        	... 5 more
        */
    private final com.example.xie.workbench.writing.WritingPage notePage(int r84, java.util.List<com.example.xie.workbench.writing.NoteLine> r85, com.example.xie.workbench.PageParameters r86, com.example.xie.workbench.writing.WritingEffects r87, kotlin.jvm.functions.Function2<? super java.lang.Character, ? super java.lang.Integer, com.example.xie.workbench.FontChoice> r6, com.example.xie.workbench.EditorDraft r89, int r90, boolean r91, int r92) {
        /*
            Method dump skipped, instruction units count: 4496
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.writing.WritingEngine.notePage(int, java.util.List, com.example.xie.workbench.PageParameters, com.example.xie.workbench.writing.WritingEffects, kotlin.jvm.functions.Function2, com.example.xie.workbench.EditorDraft, int, boolean, int):com.example.xie.workbench.writing.WritingPage");
    }

    private static final int notePage$lambda$104$original$74(NoteLine noteLine, NoteFormula.Source source, int i) {
        List<Integer> sourceIndices = noteLine.getSourceIndices();
        List<Integer> offsets = source.getOffsets();
        int iIntValue = ((i < 0 || i >= offsets.size()) ? 0 : offsets.get(i)).intValue();
        return ((iIntValue < 0 || iIntValue >= sourceIndices.size()) ? -1 : sourceIndices.get(iIntValue)).intValue();
    }

    private static final NoteTextStyle notePage$lambda$104$style$75(EditorDraft editorDraft, NoteLine noteLine, NoteFormula.Source source, int i) {
        return editorDraft.getNote().m327at(notePage$lambda$104$original$74(noteLine, source, i));
    }

    private static final FontChoice notePage$lambda$104$selected$76(WritingEngine writingEngine, Ref.IntRef intRef, EditorDraft editorDraft, Function2<? super Character, ? super Integer, FontChoice> function2, NoteLine noteLine, NoteFormula.Source source, char c, int i) {
        return writingEngine.formulaChoice(c, writingEngine.noteChoice(c, intRef.element + i, notePage$lambda$104$style$75(editorDraft, noteLine, source, i), editorDraft, function2));
    }

    static final PenPoint notePage$lambda$104$lambda$87$lambda$77(Ref.FloatRef floatRef, float f, PenPoint it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new PenPoint(floatRef.element + it.getX(), f + it.getY());
    }

    static final PenPoint notePage$lambda$104$lambda$87$lambda$78(Ref.FloatRef floatRef, GridFormula.Glyph glyph, InkBounds inkBounds, float f, PenPoint it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new PenPoint((((floatRef.element + glyph.getX()) + Math.max(0.0f, (glyph.getWidth() - (inkBounds.getRight() - inkBounds.getLeft())) * 0.5f)) + it.getX()) - inkBounds.getLeft(), f + it.getY());
    }

    static final PenPoint notePage$lambda$104$lambda$87$lambda$79(Ref.FloatRef floatRef, GridFormula.Glyph glyph, float f, PenPoint it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new PenPoint(floatRef.element + glyph.getX() + (it.getX() * Math.max(glyph.getSize() * 0.18f, glyph.getWidth() - (glyph.getSize() * 0.07f))), ((f + glyph.getBaseline()) - (glyph.getSize() * 0.78f)) + (it.getY() * glyph.getSize() * 0.88f));
    }

    static final PenPoint notePage$lambda$104$lambda$87$lambda$81$lambda$80(Ref.FloatRef floatRef, GridFormula.Glyph glyph, float f, PenPoint it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new PenPoint(floatRef.element + glyph.getX() + (it.getX() * Math.max(glyph.getSize() * 0.18f, glyph.getWidth() - (glyph.getSize() * 0.07f))), ((f + glyph.getBaseline()) - (glyph.getSize() * 0.78f)) + (it.getY() * glyph.getSize() * 0.88f));
    }

    static final PenPoint notePage$lambda$104$lambda$87$lambda$84$lambda$83(Ref.FloatRef floatRef, GridFormula.Glyph glyph, float f, PenPoint it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new PenPoint(floatRef.element + glyph.getX() + (it.getX() * Math.max(glyph.getSize() * 0.18f, glyph.getWidth() - (glyph.getSize() * 0.07f))), ((f + glyph.getBaseline()) - (glyph.getSize() * 0.78f)) + (it.getY() * glyph.getSize() * 0.88f));
    }

    static final PenPoint notePage$lambda$104$lambda$103(boolean z, float f, PenPoint it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return z ? new PenPoint(it.getX(), it.getY() + f) : new PenPoint(it.getX() + f, it.getY());
    }

    static final CharSequence notePage$lambda$106(GlyphPlacement it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getText();
    }

    static final float notePage$lambda$110(Function2 function2, List list, PageParameters pageParameters, GlyphPlacement glyph) {
        Intrinsics.checkNotNullParameter(glyph, "glyph");
        return NotePagination.INSTANCE.size(pageParameters, DesktopFontMixer.INSTANCE.combinedSize(pageParameters.getFontScale(), ((FontChoice) function2.invoke(Character.valueOf(glyph.getText().charAt(0)), Integer.valueOf(list.indexOf(glyph)))).getSizePercent()));
    }

    static final GfontData notePage$lambda$111(WritingEngine writingEngine, GlyphPlacement it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return writingEngine.font(it.getFont());
    }

    /* JADX WARN: Code duplicated, block: B:149:0x06c2  */
    /* JADX WARN: Code duplicated, block: B:152:0x06de A[LOOP:6: B:150:0x06d8->B:152:0x06de, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:155:0x0701  */
    /* JADX WARN: Code duplicated, block: B:156:0x0706  */
    /* JADX WARN: Code duplicated, block: B:160:0x0730 A[LOOP:7: B:158:0x072a->B:160:0x0730, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:167:0x0778  */
    /* JADX WARN: Code duplicated, block: B:171:0x0786  */
    /* JADX WARN: Code duplicated, block: B:173:0x078e  */
    /* JADX WARN: Code duplicated, block: B:176:0x079f  */
    /* JADX WARN: Code duplicated, block: B:177:0x07a4  */
    /* JADX WARN: Code duplicated, block: B:181:0x07bf  */
    /* JADX WARN: Code duplicated, block: B:189:0x07de  */
    /* JADX WARN: Code duplicated, block: B:190:0x07e7  */
    /* JADX WARN: Code duplicated, block: B:195:0x0831  */
    /* JADX WARN: Code duplicated, block: B:198:0x084b  */
    /* JADX WARN: Code duplicated, block: B:201:0x08a1  */
    /* JADX WARN: Code duplicated, block: B:202:0x08a6  */
    /* JADX WARN: Code duplicated, block: B:205:0x08d1  */
    /* JADX WARN: Code duplicated, block: B:361:0x07d8 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v77, types: [int] */
    /* JADX WARN: Type inference failed for: r12v15 */
    /* JADX WARN: Type inference failed for: r12v18, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r12v20 */
    /* JADX WARN: Type inference failed for: r15v16 */
    /* JADX WARN: Type inference failed for: r15v17, types: [int] */
    /* JADX WARN: Type inference failed for: r15v18 */
    /* JADX WARN: Type inference failed for: r1v133 */
    /* JADX WARN: Type inference failed for: r1v31 */
    /* JADX WARN: Type inference failed for: r1v46 */
    /* JADX WARN: Type inference failed for: r1v82, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r22v3 */
    /* JADX WARN: Type inference failed for: r2v61 */
    /* JADX WARN: Type inference failed for: r2v62, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r2v90 */
    private final WritingPage gridPage(List<GridCell> cells, final EditorDraft draft, WritingEffects e, Function2<? super Character, ? super Integer, FontChoice> choose) throws IOException {
        PageParameters pageParameters;
        List<PenStroke> listEmptyList;
        int i;
        Map<Character, List<PenStroke>> map;
        PageParameters pageParameters2;
        WritingEffects writingEffects;
        BaselineOverride baselineOverride;
        int i2;
        int i3;
        TextSizeOverride textSizeOverride;
        int percent;
        int i4;
        float f;
        ArrayList arrayList;
        float f2;
        float f3;
        final ?? r12;
        WritingEffects writingEffects2;
        float f4;
        boolean z;
        GfontData gfontData;
        boolean z2;
        TextSizeOverride textSizeOverride2;
        List<PenStroke> listDeform;
        char c;
        boolean z3;
        boolean z4;
        float f5;
        float fMax;
        ArrayList arrayList2;
        TextSizeOverride textSizeOverride3;
        ArrayList arrayList3;
        Iterator it;
        ArrayList arrayList4;
        boolean z5;
        boolean z6;
        TextSizeOverride textSizeOverride4;
        ArrayList arrayList5;
        Iterator it2;
        InkBounds inkBoundsBounds;
        float right;
        final float f6;
        final ?? r15;
        List<PenStroke> listContain;
        Integer num;
        int sourceIndex;
        ListIterator<TextSizeOverride> listIterator;
        TextSizeOverride textSizeOverridePrevious;
        TextSizeOverride textSizeOverride5;
        ?? ValueOf;
        float f7;
        Integer num2;
        int sourceIndex2;
        InkBounds inkBoundsBounds2;
        TextSizeOverride textSizeOverride6;
        GridFormula.Result result;
        int i5;
        List<PenStroke> list;
        final WritingEngine writingEngine = this;
        final WritingEffects writingEffects3 = e;
        PageParameters parameters = draft.getParameters();
        Map<Character, List<PenStroke>> map2 = draft.getNote().getFormulaMode() == NoteFormulaMode.Chemistry ? writingEngine.chemicalSymbols : writingEngine.formulaSymbols;
        ArrayList arrayList6 = new ArrayList();
        ArrayList arrayList7 = new ArrayList();
        float fCellWidth = GridPagination.INSTANCE.cellWidth(parameters);
        float fCellHeight = GridPagination.INSTANCE.cellHeight(parameters);
        List<GridCell> list2 = cells;
        Iterator it3 = list2.iterator();
        while (true) {
            int i6 = 0;
            if (it3.hasNext()) {
                final GridCell gridCell = (GridCell) it3.next();
                float columnSpan = (gridCell.getColumnSpan() * fCellWidth) + (Math.max(0.0f, parameters.getColumnSpacing()) * (gridCell.getColumnSpan() - 1));
                final float column = (gridCell.getColumn() * (Math.max(0.0f, parameters.getColumnSpacing()) + fCellWidth)) + Math.max(0.0f, gridCell.getStart());
                final float row = gridCell.getRow() * (fCellHeight + Math.max(0.0f, parameters.getRowSpacing()));
                if (gridCell.getFormula()) {
                    if (gridCell.getFormulaError() == null) {
                        final WritingEngine writingEngine2 = this;
                        final Function2<? super Character, ? super Integer, FontChoice> function2 = choose;
                        GridFormula.Result resultLayout = GridFormula.INSTANCE.layout(gridCell.getText(), columnSpan, fCellHeight, Math.min((parameters.getFontScale() * fCellHeight) / 100.0f, fCellHeight * 0.9f), gridCell.getAlignment(), new WritingEngine$gridPage$1$formula$1(draft, parameters, gridCell, this, choose), new Function3() { // from class: com.example.xie.workbench.writing.WritingEngine$$ExternalSyntheticLambda6
                            @Override // kotlin.jvm.functions.Function3
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return Float.valueOf(WritingEngine.gridPage$lambda$142$lambda$118(this.f$0, gridCell, function2, ((Character) obj).charValue(), ((Integer) obj2).intValue(), ((Float) obj3).floatValue()));
                            }
                        }, new Function2() { // from class: com.example.xie.workbench.writing.WritingEngine$$ExternalSyntheticLambda8
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return Float.valueOf(WritingEngine.gridPage$lambda$142$lambda$120(draft, writingEffects3, gridCell, ((Integer) obj).intValue(), ((Float) obj2).floatValue()));
                            }
                        }, (256 & 256) != 0 ? 
                        /*  JADX ERROR: Method code generation error
                            jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x00f7: INVOKE (r4v102 'resultLayout' com.example.xie.workbench.writing.GridFormula$Result) = 
                              (wrap com.example.xie.workbench.writing.GridFormula:0x00a8: SGET  A[WRAPPED] (LINE:336) com.example.xie.workbench.writing.GridFormula.INSTANCE com.example.xie.workbench.writing.GridFormula)
                              (wrap java.lang.String:0x00aa: INVOKE (r3v8 'gridCell' com.example.xie.workbench.writing.GridCell) VIRTUAL call: com.example.xie.workbench.writing.GridCell.getText():java.lang.String A[MD:():java.lang.String (m), WRAPPED])
                              (r17v1 'columnSpan' float)
                              (r16v1 'fCellHeight' float)
                              (wrap float:0x00b9: INVOKE 
                              (wrap float:0x00b5: ARITH (wrap float:0x00b3: ARITH (wrap int:0x00ae: INVOKE (r2v1 'parameters' com.example.xie.workbench.PageParameters) VIRTUAL call: com.example.xie.workbench.PageParameters.getFontScale():int A[MD:():int (m), WRAPPED]) * (r16v1 'fCellHeight' float) A[WRAPPED]) / (100.0f float) A[WRAPPED])
                              (wrap float:0x00b7: ARITH (r16v1 'fCellHeight' float) * (0.9f float) A[WRAPPED])
                             STATIC call: java.lang.Math.min(float, float):float A[MD:(float, float):float (c), WRAPPED])
                              (wrap com.example.xie.workbench.writing.GridAlignment:0x00bd: INVOKE (r3v8 'gridCell' com.example.xie.workbench.writing.GridCell) VIRTUAL call: com.example.xie.workbench.writing.GridCell.getAlignment():com.example.xie.workbench.writing.GridAlignment A[MD:():com.example.xie.workbench.writing.GridAlignment (m), WRAPPED])
                              (wrap com.example.xie.workbench.writing.WritingEngine$gridPage$1$formula$1:0x00d0: CONSTRUCTOR 
                              (r86v0 'draft' com.example.xie.workbench.EditorDraft)
                              (r2v1 'parameters' com.example.xie.workbench.PageParameters)
                              (r3v8 'gridCell' com.example.xie.workbench.writing.GridCell)
                              (r84v0 'this' com.example.xie.workbench.writing.WritingEngine A[IMMUTABLE_TYPE, THIS])
                              (r88v0 'choose' kotlin.jvm.functions.Function2<? super java.lang.Character, ? super java.lang.Integer, com.example.xie.workbench.FontChoice>)
                             A[MD:(com.example.xie.workbench.EditorDraft, com.example.xie.workbench.PageParameters, com.example.xie.workbench.writing.GridCell, com.example.xie.workbench.writing.WritingEngine, kotlin.jvm.functions.Function2<? super java.lang.Character, ? super java.lang.Integer, com.example.xie.workbench.FontChoice>):void (m), WRAPPED] call: com.example.xie.workbench.writing.WritingEngine$gridPage$1$formula$1.<init>(com.example.xie.workbench.EditorDraft, com.example.xie.workbench.PageParameters, com.example.xie.workbench.writing.GridCell, com.example.xie.workbench.writing.WritingEngine, kotlin.jvm.functions.Function2):void type: CONSTRUCTOR)
                              (wrap kotlin.jvm.functions.Function3:0x00dd: CONSTRUCTOR 
                              (r0v111 'writingEngine2' com.example.xie.workbench.writing.WritingEngine A[DONT_INLINE])
                              (r3v8 'gridCell' com.example.xie.workbench.writing.GridCell A[DONT_INLINE])
                              (r1v119 'function2' kotlin.jvm.functions.Function2<? super java.lang.Character, ? super java.lang.Integer, com.example.xie.workbench.FontChoice> A[DONT_INLINE])
                             A[MD:(com.example.xie.workbench.writing.WritingEngine, com.example.xie.workbench.writing.GridCell, kotlin.jvm.functions.Function2):void (m), WRAPPED] call: com.example.xie.workbench.writing.WritingEngine$$ExternalSyntheticLambda6.<init>(com.example.xie.workbench.writing.WritingEngine, com.example.xie.workbench.writing.GridCell, kotlin.jvm.functions.Function2):void type: CONSTRUCTOR)
                              (wrap kotlin.jvm.functions.Function2:0x00e4: CONSTRUCTOR 
                              (r86v0 'draft' com.example.xie.workbench.EditorDraft A[DONT_INLINE])
                              (r6v1 'writingEffects3' com.example.xie.workbench.writing.WritingEffects A[DONT_INLINE])
                              (r3v8 'gridCell' com.example.xie.workbench.writing.GridCell A[DONT_INLINE])
                             A[MD:(com.example.xie.workbench.EditorDraft, com.example.xie.workbench.writing.WritingEffects, com.example.xie.workbench.writing.GridCell):void (m), WRAPPED] call: com.example.xie.workbench.writing.WritingEngine$$ExternalSyntheticLambda8.<init>(com.example.xie.workbench.EditorDraft, com.example.xie.workbench.writing.WritingEffects, com.example.xie.workbench.writing.GridCell):void type: CONSTRUCTOR)
                              (wrap kotlin.jvm.functions.Function1:?: TERNARY null = ((wrap int:0x0002: ARITH (256 int) & (256 int) A[WRAPPED]) != (0 int)) ? (wrap ??:0x000b: CONSTRUCTOR  A[MD:():void (m), WRAPPED] (LINE:66) call: com.example.xie.workbench.writing.GridFormula$$ExternalSyntheticLambda0.<init>():void type: CONSTRUCTOR) : (null kotlin.jvm.functions.Function1))
                             VIRTUAL call: com.example.xie.workbench.writing.GridFormula.layout(java.lang.String, float, float, float, com.example.xie.workbench.writing.GridAlignment, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function1):com.example.xie.workbench.writing.GridFormula$Result A[DECLARE_VAR, MD:(java.lang.String, float, float, float, com.example.xie.workbench.writing.GridAlignment, kotlin.jvm.functions.Function1<? super java.lang.Integer, java.lang.Float>, kotlin.jvm.functions.Function3<? super java.lang.Character, ? super java.lang.Integer, ? super java.lang.Float, java.lang.Float>, kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super java.lang.Float, java.lang.Float>, kotlin.jvm.functions.Function1<? super java.lang.Integer, java.lang.Float>):com.example.xie.workbench.writing.GridFormula$Result (m)] (LINE:65) in method: com.example.xie.workbench.writing.WritingEngine.gridPage(java.util.List<com.example.xie.workbench.writing.GridCell>, com.example.xie.workbench.EditorDraft, com.example.xie.workbench.writing.WritingEffects, kotlin.jvm.functions.Function2<? super java.lang.Character, ? super java.lang.Integer, com.example.xie.workbench.FontChoice>):com.example.xie.workbench.writing.WritingPage, file: classes2.dex
                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                            	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                            	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                            	at jadx.core.codegen.RegionGen.makeLoop(RegionGen.java:175)
                            	at jadx.core.dex.regions.loops.LoopRegion.generate(LoopRegion.java:173)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:186)
                            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
                            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                            	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                            	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(ReferencePipeline.java:284)
                            	at java.base/java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:571)
                            	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:560)
                            	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:153)
                            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:176)
                            	at java.base/java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:265)
                            	at java.base/java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:632)
                            	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:295)
                            	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:284)
                            	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:268)
                            	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:160)
                            	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:104)
                            	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:45)
                            	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
                            	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
                            	at jadx.core.ProcessClass.process(ProcessClass.java:89)
                            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:127)
                            	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:414)
                            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:402)
                            	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:352)
                            Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.example.xie.workbench.writing.GridFormula$$ExternalSyntheticLambda0, state: NOT_LOADED
                            	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:315)
                            	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                            	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                            	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                            	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:145)
                            	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:121)
                            	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:108)
                            	at jadx.core.codegen.InsnGen.makeTernary(InsnGen.java:1187)
                            	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:536)
                            	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:145)
                            	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:121)
                            	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:108)
                            	at jadx.core.codegen.InsnGen.generateMethodArguments(InsnGen.java:1143)
                            	at jadx.core.codegen.InsnGen.makeInvoke(InsnGen.java:910)
                            	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:422)
                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                            	... 59 more
                            */
                        /*
                            Method dump skipped, instruction units count: 3227
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.writing.WritingEngine.gridPage(java.util.List, com.example.xie.workbench.EditorDraft, com.example.xie.workbench.writing.WritingEffects, kotlin.jvm.functions.Function2):com.example.xie.workbench.writing.WritingPage");
                    }

                    private static final int gridPage$lambda$142$source(GridCell gridCell, int i) {
                        Integer num = (Integer) CollectionsKt.getOrNull(gridCell.getSourceIndices(), i);
                        return num != null ? num.intValue() : gridCell.getSourceIndex() + i;
                    }

                    private static final FontChoice gridPage$lambda$142$choice(WritingEngine writingEngine, GridCell gridCell, Function2<? super Character, ? super Integer, FontChoice> function2, int i) {
                        String text = gridCell.getText();
                        char cCharAt = ' ';
                        char cCharAt2 = (i < 0 || i >= text.length()) ? ' ' : text.charAt(i);
                        String text2 = gridCell.getText();
                        if (i >= 0 && i < text2.length()) {
                            cCharAt = text2.charAt(i);
                        }
                        return writingEngine.formulaChoice(cCharAt2, function2.invoke(Character.valueOf(cCharAt), Integer.valueOf(gridCell.getSequence() + i)));
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final float gridPage$lambda$142$scale(EditorDraft editorDraft, PageParameters pageParameters, GridCell gridCell, WritingEngine writingEngine, Function2<? super Character, ? super Integer, FontChoice> function2, int i) {
                        TextSizeOverride textSizeOverridePrevious;
                        List<TextSizeOverride> textSizes = editorDraft.getGrid().getTextSizes();
                        ListIterator<TextSizeOverride> listIterator = textSizes.listIterator(textSizes.size());
                        while (true) {
                            if (!listIterator.hasPrevious()) {
                                textSizeOverridePrevious = null;
                                break;
                            }
                            textSizeOverridePrevious = listIterator.previous();
                            TextSizeOverride textSizeOverride = textSizeOverridePrevious;
                            int start = textSizeOverride.getStart();
                            int end = textSizeOverride.getEnd();
                            int iGridPage$lambda$142$source = gridPage$lambda$142$source(gridCell, i);
                            if (start <= iGridPage$lambda$142$source && iGridPage$lambda$142$source < end) {
                                break;
                            }
                        }
                        TextSizeOverride textSizeOverride2 = textSizeOverridePrevious;
                        return (((textSizeOverride2 != null ? textSizeOverride2.getPercent() : pageParameters.getFontScale()) / pageParameters.getFontScale()) * gridPage$lambda$142$choice(writingEngine, gridCell, function2, i).getSizePercent()) / 100.0f;
                    }

                    /* JADX WARN: Code duplicated, block: B:19:0x0055 A[RETURN] */
                    /* JADX WARN: Code duplicated, block: B:20:0x0056  */
                    /* JADX WARN: Code duplicated, block: B:22:0x006a  */
                    /* JADX WARN: Code duplicated, block: B:25:0x007a A[LOOP:0: B:23:0x0074->B:25:0x007a, LOOP_END] */
                    /* JADX WARN: Code duplicated, block: B:28:0x0099  */
                    /* JADX WARN: Code duplicated, block: B:31:0x00a9 A[LOOP:1: B:29:0x00a3->B:31:0x00a9, LOOP_END] */
                    /* JADX WARN: Code duplicated, block: B:34:0x00d1  */
                    /* JADX WARN: Code duplicated, block: B:36:0x00d7  */
                    static final float gridPage$lambda$142$lambda$118(WritingEngine writingEngine, GridCell gridCell, Function2 function2, char c, int i, float f) {
                        float f2;
                        float f3;
                        float f4;
                        Iterator<T> it;
                        float x;
                        Iterator<T> it2;
                        float x2;
                        GfontData gfontDataFont = writingEngine.font(gridPage$lambda$142$choice(writingEngine, gridCell, function2, i).getName());
                        GfontGlyph gfontGlyph = gfontDataFont.getGlyphs().get(Character.valueOf(c));
                        if (!CharsKt.isWhitespace(c)) {
                            if (13312 <= c && c < 40960) {
                                f3 = f;
                            } else if (StringsKt.contains$default((CharSequence) "()[]{}", c, false, 2, (Object) null)) {
                                f2 = 0.45f;
                            } else {
                                f2 = StringsKt.contains$default((CharSequence) ".,，。", c, false, 2, (Object) null) ? 0.32f : 0.64f;
                            }
                            if (gfontGlyph == null) {
                                return f3;
                            }
                            f4 = 1.65f * f;
                            it = gfontGlyph.getPoints().iterator();
                            if (it.hasNext()) {
                                throw new NoSuchElementException();
                            }
                            x = ((PenPoint) it.next()).getX();
                            while (it.hasNext()) {
                                x = Math.max(x, ((PenPoint) it.next()).getX());
                            }
                            it2 = gfontGlyph.getPoints().iterator();
                            if (it2.hasNext()) {
                                throw new NoSuchElementException();
                            }
                            x2 = ((PenPoint) it2.next()).getX();
                            while (it2.hasNext()) {
                                x2 = Math.min(x2, ((PenPoint) it2.next()).getX());
                            }
                            return Math.max(f3, Math.min(f4, ((((x - x2) * f) * 0.88f) / gfontDataFont.getSourceSize()) + (f * 0.08f)));
                        }
                        f2 = 0.3f;
                        f3 = f2 * f;
                        if (gfontGlyph == null) {
                            return f3;
                        }
                        f4 = 1.65f * f;
                        it = gfontGlyph.getPoints().iterator();
                        if (it.hasNext()) {
                            throw new NoSuchElementException();
                        }
                        x = ((PenPoint) it.next()).getX();
                        while (it.hasNext()) {
                            x = Math.max(x, ((PenPoint) it.next()).getX());
                        }
                        it2 = gfontGlyph.getPoints().iterator();
                        if (it2.hasNext()) {
                            throw new NoSuchElementException();
                        }
                        x2 = ((PenPoint) it2.next()).getX();
                        while (it2.hasNext()) {
                            x2 = Math.min(x2, ((PenPoint) it2.next()).getX());
                        }
                        return Math.max(f3, Math.min(f4, ((((x - x2) * f) * 0.88f) / gfontDataFont.getSourceSize()) + (f * 0.08f)));
                    }

                    static final float gridPage$lambda$142$lambda$120(EditorDraft editorDraft, WritingEffects writingEffects, GridCell gridCell, int i, float f) {
                        BaselineOverride baselineOverridePrevious;
                        List<BaselineOverride> baselineOverrides = editorDraft.getBaselineOverrides();
                        ListIterator<BaselineOverride> listIterator = baselineOverrides.listIterator(baselineOverrides.size());
                        while (true) {
                            if (!listIterator.hasPrevious()) {
                                baselineOverridePrevious = null;
                                break;
                            }
                            baselineOverridePrevious = listIterator.previous();
                            BaselineOverride baselineOverride = baselineOverridePrevious;
                            int start = baselineOverride.getStart();
                            int end = baselineOverride.getEnd();
                            int iGridPage$lambda$142$source = gridPage$lambda$142$source(gridCell, i);
                            if (start <= iGridPage$lambda$142$source && iGridPage$lambda$142$source < end) {
                                break;
                            }
                        }
                        BaselineOverride baselineOverride2 = baselineOverridePrevious;
                        return GlyphGeometry.INSTANCE.baseline(f, baselineOverride2 != null ? baselineOverride2.getValue() : writingEffects.getBaseline());
                    }

                    static final PenPoint gridPage$lambda$142$lambda$126$lambda$121(float f, float f2, PenPoint it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        return new PenPoint(f + it.getX(), f2 + it.getY());
                    }

                    static final PenPoint gridPage$lambda$142$lambda$126$lambda$122(float f, GridFormula.Glyph glyph, InkBounds inkBounds, float f2, PenPoint it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        return new PenPoint((((f + glyph.getX()) + Math.max(0.0f, (glyph.getWidth() - (inkBounds.getRight() - inkBounds.getLeft())) * 0.5f)) + it.getX()) - inkBounds.getLeft(), f2 + it.getY());
                    }

                    static final PenPoint gridPage$lambda$142$lambda$126$lambda$123(float f, GridFormula.Glyph glyph, float f2, PenPoint it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        return new PenPoint(f + glyph.getX() + (it.getX() * Math.max(glyph.getSize() * 0.18f, glyph.getWidth() - (glyph.getSize() * 0.07f))), ((f2 + glyph.getBaseline()) - (glyph.getSize() * 0.78f)) + (it.getY() * glyph.getSize() * 0.88f));
                    }

                    static final PenPoint gridPage$lambda$142$lambda$126$lambda$125$lambda$124(float f, GridFormula.Glyph glyph, float f2, PenPoint it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        return new PenPoint(f + glyph.getX() + (it.getX() * Math.max(glyph.getSize() * 0.18f, glyph.getWidth() - (glyph.getSize() * 0.07f))), ((f2 + glyph.getBaseline()) - (glyph.getSize() * 0.78f)) + (it.getY() * glyph.getSize() * 0.88f));
                    }

                    static final PenPoint gridPage$lambda$142$lambda$141$lambda$131(float f, float f2, float f3, float f4, float f5, PenPoint it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        return new PenPoint(f + f2 + ((it.getX() - f2) * f3), f4 + it.getY() + f5);
                    }

                    static final PenPoint gridPage$lambda$142$lambda$141$lambda$132(float f, PenPoint it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        return new PenPoint(it.getX() + f, it.getY());
                    }

                    static final PenPoint gridPage$lambda$142$lambda$141$lambda$139$lambda$137$lambda$136(float f, float f2, float f3, PenPoint it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        return new PenPoint(f + ((it.getX() - f) * f2), f3 + ((it.getY() - f3) * f2));
                    }

                    static final PenPoint gridPage$lambda$142$lambda$141$lambda$139$lambda$138(List list, int i, float f, PenPoint it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        return new PenPoint(it.getX(), it.getY() + (((Number) list.get(i)).floatValue() * f));
                    }

                    static final CharSequence gridPage$lambda$145(WritingEffects writingEffects, Map map, WritingEngine writingEngine, GridCell cell) {
                        String text;
                        GfontData gfontDataInvoke;
                        Map<Character, GfontGlyph> glyphs;
                        Intrinsics.checkNotNullParameter(cell, "cell");
                        if (cell.getFormula()) {
                            List<Pair<Character, Integer>> listCharacters = GridFormula.INSTANCE.characters(cell.getText());
                            ArrayList arrayList = new ArrayList();
                            for (Object obj : listCharacters) {
                                Pair pair = (Pair) obj;
                                if (writingEffects.getPathMode() == TextGlyphPathMode.Outline || (!map.containsKey(pair.getFirst()) && !writingEngine.getUserFormula().getGlyphs().containsKey(pair.getFirst()))) {
                                    if (StringsKt.isBlank(writingEngine.getUserFormula().getFontName()) || (gfontDataInvoke = writingEngine.loadNative.invoke(writingEngine.getUserFormula().getFontName())) == null || (glyphs = gfontDataInvoke.getGlyphs()) == null || !glyphs.containsKey(pair.getFirst())) {
                                        arrayList.add(obj);
                                    }
                                }
                            }
                            text = CollectionsKt.joinToString$default(arrayList, "", null, null, 0, null, new Function1() { // from class: com.example.xie.workbench.writing.WritingEngine$$ExternalSyntheticLambda20
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return WritingEngine.gridPage$lambda$145$lambda$144((Pair) obj2);
                                }
                            }, 30, null);
                        } else {
                            text = cell.getText();
                        }
                        return text;
                    }

                    static final CharSequence gridPage$lambda$145$lambda$144(Pair it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        return String.valueOf(((Character) it.getFirst()).charValue());
                    }

                    private final List<PenStroke> anchor(List<PenStroke> strokes, final float x, float y, float maxW, float maxH, int ha) {
                        final InkBounds inkBoundsBounds = GlyphGeometryKt.bounds(strokes);
                        if (inkBoundsBounds == null) {
                            return strokes;
                        }
                        float fMax = Math.max(0.001f, inkBoundsBounds.getRight() - inkBoundsBounds.getLeft());
                        float fMax2 = Math.max(0.001f, inkBoundsBounds.getBottom() - inkBoundsBounds.getTop());
                        final float fMin = Math.min(1.0f, Math.min(maxW / fMax, maxH / fMax2));
                        if (ha >= 0) {
                            float f = fMax * fMin;
                            if (ha <= 0) {
                                f *= 0.5f;
                            }
                            x -= f;
                        }
                        final float f2 = y - ((fMax2 * fMin) * 0.5f);
                        return GlyphGeometryKt.transform(strokes, new Function1() { // from class: com.example.xie.workbench.writing.WritingEngine$$ExternalSyntheticLambda21
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return WritingEngine.anchor$lambda$151(x, inkBoundsBounds, fMin, f2, (PenPoint) obj);
                            }
                        });
                    }

                    static final PenPoint anchor$lambda$151(float f, InkBounds inkBounds, float f2, float f3, PenPoint it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        return new PenPoint(f + ((it.getX() - inkBounds.getLeft()) * f2), f3 + ((it.getY() - inkBounds.getTop()) * f2));
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public final FontChoice formulaChoice(char c, FontChoice fallback) {
                        GfontData gfontDataInvoke;
                        Map<Character, GfontGlyph> glyphs;
                        String fontName = getUserFormula().getFontName();
                        return (StringsKt.isBlank(fontName) || (gfontDataInvoke = this.loadNative.invoke(fontName)) == null || (glyphs = gfontDataInvoke.getGlyphs()) == null || !glyphs.containsKey(Character.valueOf(c))) ? fallback : new FontChoice(fontName, 0, 0, 6, null);
                    }

                    private final GfontGlyph variant(GfontData font, char c, WritingEffects e, int row, int column) {
                        List<GfontGlyph> list = font.getVariants().get(Character.valueOf(c));
                        if (list != null) {
                            if (list.isEmpty()) {
                                list = null;
                            }
                            if (list != null) {
                                int iEffectSeed = (e.effectSeed(((((row + 1093492224) * 397) + column) * 397) + c) * 397) + c;
                                return list.get(((iEffectSeed ^ (iEffectSeed >> 16)) & Integer.MAX_VALUE) % list.size());
                            }
                        }
                        return font.getGlyphs().get(Character.valueOf(c));
                    }

                    private final List<PenStroke> connectStrokes(List<PenStroke> shape, char c, float size, WritingEffects e, int row, int column, boolean reorder) {
                        return ChineseStrokeConnector.INSTANCE.apply(shape, c, size, e, e.effectSeed(((((RangesKt.coerceAtLeast(row, 0) + 1093492224) * 397) + RangesKt.coerceAtLeast(column, 0)) * 397) + c), reorder);
                    }

                    private final List<PenStroke> contain(List<PenStroke> strokes, final float left, final float top, final float right, final float bottom) {
                        InkBounds inkBoundsBounds = GlyphGeometryKt.bounds(strokes);
                        if (inkBoundsBounds == null) {
                            return strokes;
                        }
                        final float fContain$offset = contain$offset(inkBoundsBounds.getLeft(), inkBoundsBounds.getRight(), left, right);
                        final float fContain$offset2 = contain$offset(inkBoundsBounds.getTop(), inkBoundsBounds.getBottom(), top, bottom);
                        return GlyphGeometryKt.transform(strokes, new Function1() { // from class: com.example.xie.workbench.writing.WritingEngine$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return WritingEngine.contain$lambda$153(fContain$offset, left, right, fContain$offset2, top, bottom, (PenPoint) obj);
                            }
                        });
                    }

                    static final PenPoint contain$lambda$153(float f, float f2, float f3, float f4, float f5, float f6, PenPoint it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        return new PenPoint(RangesKt.coerceIn(it.getX() + f, f2, f3), RangesKt.coerceIn(it.getY() + f4, f5, f6));
                    }
                }
