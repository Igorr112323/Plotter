package com.example.xie.workbench.writing;

import androidx.window.reflection.WindowExtensionsConstants;
import com.example.xie.workbench.EditorDraft;
import com.example.xie.workbench.FontChoice;
import com.example.xie.workbench.PageParameters;
import com.example.xie.workbench.fonts.FormulaGlyphSettings;
import com.example.xie.workbench.writing.GridFormula;
import com.example.xie.workbench.writing.NoteFormula;
import com.tom_roush.pdfbox.contentstream.operator.OperatorName;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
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

/* compiled from: WritingEngine.kt */
@Metadata(m443d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001Bk\b\u0002\u0012\u0014\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\t\u0012\u0018\u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\t\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012Bq\b\u0016\u0012\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\t\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u001a\b\u0002\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\t\u0012\u001a\b\u0002\u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\t\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0014Be\b\u0016\u0012\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u001a\b\u0002\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\t\u0012\u001a\b\u0002\u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\t\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0016J\u0010\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u0004H\u0002J\u0018\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\b\b\u0002\u0010 \u001a\u00020!J\u0018\u0010\"\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!H\u0002J(\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\n2\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020!H\u0002JB\u0010+\u001a\u00020'2\u0006\u0010%\u001a\u00020\n2\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020/2\u0006\u0010\u001e\u001a\u00020\u001f2\u0018\u00100\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020'01H\u0002Jj\u00102\u001a\u0002032\u0006\u00104\u001a\u0002052\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020!2\u0006\u0010\u001e\u001a\u00020\u001f2\u0018\u00100\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020'012\u0006\u00106\u001a\u00020-2\u0006\u00107\u001a\u00020-2\u0006\u00108\u001a\u00020-2\u0006\u00109\u001a\u00020$2\u0006\u0010:\u001a\u00020$H\u0002Jj\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u00020-2\f\u0010>\u001a\b\u0012\u0004\u0012\u0002050\u000b2\u0006\u0010?\u001a\u00020)2\u0006\u0010*\u001a\u00020!2\u0018\u00100\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020'012\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u00108\u001a\u00020-2\u0006\u0010@\u001a\u00020A2\b\b\u0002\u0010B\u001a\u00020-H\u0002J@\u0010C\u001a\u00020<2\f\u0010D\u001a\b\u0012\u0004\u0012\u00020E0\u000b2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010*\u001a\u00020!2\u0018\u00100\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020'01H\u0002JD\u0010F\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010G\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010H\u001a\u00020$2\u0006\u0010I\u001a\u00020$2\u0006\u0010J\u001a\u00020$2\u0006\u0010K\u001a\u00020$2\u0006\u0010L\u001a\u00020-H\u0002J\u0018\u0010M\u001a\u00020'2\u0006\u0010%\u001a\u00020\n2\u0006\u0010N\u001a\u00020'H\u0002J2\u0010O\u001a\u0004\u0018\u00010P2\u0006\u0010\u001a\u001a\u00020\u00052\u0006\u0010%\u001a\u00020\n2\u0006\u0010*\u001a\u00020!2\u0006\u00107\u001a\u00020-2\u0006\u0010Q\u001a\u00020-H\u0002JL\u0010R\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010S\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010%\u001a\u00020\n2\u0006\u0010T\u001a\u00020$2\u0006\u0010*\u001a\u00020!2\u0006\u00107\u001a\u00020-2\u0006\u0010Q\u001a\u00020-2\u0006\u0010U\u001a\u00020AH\u0002J<\u0010V\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010G\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010W\u001a\u00020$2\u0006\u0010X\u001a\u00020$2\u0006\u0010Y\u001a\u00020$2\u0006\u0010Z\u001a\u00020$H\u0002R\u001c\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\tX\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0017\u001a\u00020\u00108BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019¨\u0006["}, m444d2 = {"Lcom/example/xie/workbench/writing/WritingEngine;", "", "loadNative", "Lkotlin/Function1;", "", "Lcom/example/xie/workbench/writing/GfontData;", "outlineFonts", "Lcom/example/xie/workbench/writing/OutlineFontProvider;", "formulaSymbols", "", "", "", "Lcom/example/xie/workbench/writing/PenStroke;", "chemicalSymbols", "formulaProvider", "Lkotlin/Function0;", "Lcom/example/xie/workbench/fonts/FormulaGlyphSettings;", "<init>", "(Lkotlin/jvm/functions/Function1;Lcom/example/xie/workbench/writing/OutlineFontProvider;Ljava/util/Map;Ljava/util/Map;Lkotlin/jvm/functions/Function0;)V", "fonts", "(Ljava/util/Map;Lcom/example/xie/workbench/writing/OutlineFontProvider;Ljava/util/Map;Ljava/util/Map;Lkotlin/jvm/functions/Function0;)V", "loadFont", "(Lkotlin/jvm/functions/Function1;Ljava/util/Map;Ljava/util/Map;Lkotlin/jvm/functions/Function0;)V", "userFormula", "getUserFormula", "()Lcom/example/xie/workbench/fonts/FormulaGlyphSettings;", "font", "name", WindowExtensionsConstants.LAYOUT_PACKAGE, "Lcom/example/xie/workbench/writing/PathDocument;", "draft", "Lcom/example/xie/workbench/EditorDraft;", "effects", "Lcom/example/xie/workbench/writing/WritingEffects;", "layoutResolved", "estimate", "", OperatorName.CURVE_TO, "choice", "Lcom/example/xie/workbench/FontChoice;", "p", "Lcom/example/xie/workbench/PageParameters;", "e", "noteChoice", "index", "", "style", "Lcom/example/xie/workbench/writing/NoteTextStyle;", "choose", "Lkotlin/Function2;", "noteFormulaLayout", "Lcom/example/xie/workbench/writing/GridFormula$Result;", "line", "Lcom/example/xie/workbench/writing/NoteLine;", "glyphIndex", "row", "rowOffset", "offset", "end", "notePage", "Lcom/example/xie/workbench/writing/WritingPage;", "page", "inputLines", "pageParameters", "outlineFast", "", "firstRow", "gridPage", "cells", "Lcom/example/xie/workbench/writing/GridCell;", "anchor", "strokes", "x", OperatorName.CURVE_TO_REPLICATE_FINAL_POINT, "maxW", "maxH", "ha", "formulaChoice", "fallback", "variant", "Lcom/example/xie/workbench/writing/GfontGlyph;", "column", "connectStrokes", "shape", "size", "reorder", "contain", "left", "top", "right", "bottom", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class WritingEngine {
    public static final int $stable = 8;
    private final Map<Character, List<PenStroke>> chemicalSymbols;
    private final Function0<FormulaGlyphSettings> formulaProvider;
    private final Map<Character, List<PenStroke>> formulaSymbols;
    private final Function1<String, GfontData> loadNative;
    private final OutlineFontProvider outlineFonts;

    /* compiled from: WritingEngine.kt */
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
        Object obj;
        Intrinsics.checkNotNullParameter(name, "name");
        Iterator it = map.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (StringsKt.equals((String) ((Map.Entry) obj).getKey(), name, true)) {
                break;
            }
        }
        Map.Entry entry = (Map.Entry) obj;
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
        GfontData invoke = this.loadNative.invoke(name);
        if (invoke != null) {
            return invoke;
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

    /* JADX WARN: Code restructure failed: missing block: B:103:0x00b6, code lost:
    
        if (r21.getNote().getFormulaMode() != com.example.xie.workbench.writing.NoteFormulaMode.Plain) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x00b8, code lost:
    
        r3 = kotlin.collections.CollectionsKt.listOf(new com.example.xie.workbench.FontChoice(r2.getFontName(), 0, 0, 6, null));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.example.xie.workbench.writing.PathDocument layout(com.example.xie.workbench.EditorDraft r21, final com.example.xie.workbench.writing.WritingEffects r22) {
        /*
            Method dump skipped, instructions count: 714
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.writing.WritingEngine.layout(com.example.xie.workbench.EditorDraft, com.example.xie.workbench.writing.WritingEffects):com.example.xie.workbench.writing.PathDocument");
    }

    /* JADX WARN: Removed duplicated region for block: B:203:0x037e  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x065f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final com.example.xie.workbench.writing.PathDocument layoutResolved(final com.example.xie.workbench.EditorDraft r47, final com.example.xie.workbench.writing.WritingEffects r48) {
        /*
            Method dump skipped, instructions count: 2419
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.writing.WritingEngine.layoutResolved(com.example.xie.workbench.EditorDraft, com.example.xie.workbench.writing.WritingEffects):com.example.xie.workbench.writing.PathDocument");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FontChoice layoutResolved$choose(List<FontChoice> list, WritingEngine writingEngine, char c, int i) {
        Object obj;
        int abs = Math.abs(i) % list.size();
        IntRange indices = CollectionsKt.getIndices(list);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(indices, 10));
        Iterator<Integer> it = indices.iterator();
        while (it.hasNext()) {
            arrayList.add(list.get((((IntIterator) it).nextInt() + abs) % list.size()));
        }
        Iterator it2 = arrayList.iterator();
        while (true) {
            if (!it2.hasNext()) {
                obj = null;
                break;
            }
            obj = it2.next();
            if (writingEngine.font(((FontChoice) obj).getName()).getGlyphs().containsKey(Character.valueOf(c))) {
                break;
            }
        }
        FontChoice fontChoice = (FontChoice) obj;
        return fontChoice == null ? list.get(abs) : fontChoice;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static final CharSequence layoutResolved$lambda$24(EditorDraft editorDraft, WritingEngine writingEngine, WritingEffects writingEffects, Map map, String line) {
        String str;
        GfontData invoke;
        Map<Character, GfontGlyph> glyphs;
        Intrinsics.checkNotNullParameter(line, "line");
        NoteFormula.Source formulaSource = GridPagination.INSTANCE.formulaSource(line, editorDraft.getNote().getFormulaMode());
        if (formulaSource == null) {
            return line;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            List<Pair<Character, Integer>> characters = GridFormula.INSTANCE.characters(formulaSource.getText());
            ArrayList arrayList = new ArrayList();
            for (Object obj : characters) {
                Pair pair = (Pair) obj;
                if (writingEffects.getPathMode() == TextGlyphPathMode.Outline || (!map.containsKey(pair.getFirst()) && !writingEngine.getUserFormula().getGlyphs().containsKey(pair.getFirst()))) {
                    if (StringsKt.isBlank(writingEngine.getUserFormula().getFontName()) || (invoke = writingEngine.loadNative.invoke(writingEngine.getUserFormula().getFontName())) == null || (glyphs = invoke.getGlyphs()) == null || !glyphs.containsKey(pair.getFirst())) {
                        arrayList.add(obj);
                    }
                }
            }
            str = Result.m8696constructorimpl(CollectionsKt.joinToString$default(arrayList, "", null, null, 0, null, new Function1() { // from class: com.example.xie.workbench.writing.WritingEngine$$ExternalSyntheticLambda36
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return WritingEngine.layoutResolved$lambda$24$lambda$23$lambda$22((Pair) obj2);
                }
            }, 30, null));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            str = Result.m8696constructorimpl(ResultKt.createFailure(th));
        }
        if (!Result.m8702isFailureimpl(str)) {
            line = str;
        }
        return line;
    }

    static final CharSequence layoutResolved$lambda$24$lambda$23$lambda$22(Pair it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return String.valueOf(((Character) it.getFirst()).charValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float layoutResolved$estimate(EditorDraft editorDraft, WritingEngine writingEngine, PageParameters pageParameters, PageParameters pageParameters2, WritingEffects writingEffects, List<FontChoice> list, char c, int i, int i2, int i3) {
        PageParameters pageParameters3;
        NoteTextStyle m327at = editorDraft.getNote().m327at(i2);
        FontChoice noteChoice = writingEngine.noteChoice(c, i, m327at, editorDraft, new WritingEngine$layoutResolved$pages$estimate$choice$1(list, writingEngine));
        if (pageParameters.getDoublePage()) {
            pageParameters3 = NotePages.INSTANCE.side(pageParameters, i3 >= NotePages.count$default(NotePages.INSTANCE, pageParameters, false, 2, null));
        } else {
            pageParameters3 = pageParameters2;
        }
        Integer size = m327at.getSize();
        int intValue = size != null ? size.intValue() : pageParameters2.getFontScale();
        Float spacing = m327at.getSpacing();
        return writingEngine.estimate(c, noteChoice, PageParameters.copy$default(pageParameters3, 0.0f, 0.0f, 0, 0, intValue, spacing != null ? spacing.floatValue() : pageParameters2.getLetterSpacing(), 0.0f, 0.0f, 0.0f, null, null, 0, 0, false, false, false, false, false, 0.0f, false, 0, 0, 4194255, null), writingEffects);
    }

    static final List layoutResolved$lambda$34(final EditorDraft editorDraft, final PageParameters pageParameters, final PageParameters pageParameters2, final WritingEffects writingEffects, final WritingEngine writingEngine, final List list, String text, List sources, int i) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(sources, "sources");
        return NoteFormula.INSTANCE.wrap(text, sources, editorDraft.getNote().getFormulaMode(), i, new Function2() { // from class: com.example.xie.workbench.writing.WritingEngine$$ExternalSyntheticLambda35
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Boolean.valueOf(WritingEngine.layoutResolved$lambda$34$lambda$33(PageParameters.this, pageParameters2, editorDraft, writingEffects, writingEngine, list, (NoteLine) obj, ((Integer) obj2).intValue()));
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static final boolean layoutResolved$lambda$34$lambda$33(com.example.xie.workbench.PageParameters r41, com.example.xie.workbench.PageParameters r42, com.example.xie.workbench.EditorDraft r43, com.example.xie.workbench.writing.WritingEffects r44, com.example.xie.workbench.writing.WritingEngine r45, java.util.List r46, com.example.xie.workbench.writing.NoteLine r47, int r48) {
        /*
            Method dump skipped, instructions count: 252
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.writing.WritingEngine.layoutResolved$lambda$34$lambda$33(com.example.xie.workbench.PageParameters, com.example.xie.workbench.PageParameters, com.example.xie.workbench.EditorDraft, com.example.xie.workbench.writing.WritingEffects, com.example.xie.workbench.writing.WritingEngine, java.util.List, com.example.xie.workbench.writing.NoteLine, int):boolean");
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
        GfontData font = font(choice.getName());
        float size = NotePagination.INSTANCE.size(p, DesktopFontMixer.INSTANCE.combinedSize(p.getFontScale(), choice.getSizePercent()));
        GfontGlyph gfontGlyph = font.getGlyphs().get(Character.valueOf(c));
        float advance = GlyphGeometry.INSTANCE.advance(gfontGlyph, c, size, font.getSourceSize(), p.getLetterSpacing(), e, font.getNative());
        if (font.getNative() && gfontGlyph != null && gfontGlyph.getPoints().size() >= 2) {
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
            float sourceSize = ((x - x2) * size) / font.getSourceSize();
            advance = Math.max(advance, ((Math.max(0.0f, (size - sourceSize) * 0.5f) + sourceSize) + p.getLetterSpacing()) - 1.0f);
        }
        return GlyphGeometry.INSTANCE.estimated(advance, e);
    }

    private final FontChoice noteChoice(char c, int index, NoteTextStyle style, EditorDraft draft, Function2<? super Character, ? super Integer, FontChoice> choose) {
        Object obj;
        List<String> fonts = style.getFonts();
        if (fonts != null) {
            Object obj2 = null;
            if (fonts.isEmpty()) {
                fonts = null;
            }
            if (fonts != null) {
                List<String> list = fonts;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                for (String str : list) {
                    Iterator<T> it = draft.getFontChoices().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            obj = null;
                            break;
                        }
                        obj = it.next();
                        if (Intrinsics.areEqual(((FontChoice) obj).getName(), str)) {
                            break;
                        }
                    }
                    FontChoice fontChoice = (FontChoice) obj;
                    if (fontChoice == null) {
                        fontChoice = new FontChoice(str, 0, 0, 6, null);
                    }
                    arrayList.add(fontChoice);
                }
                List<FontChoice> sequence = DesktopFontMixer.INSTANCE.sequence(arrayList, draft.getWritingEffects().getFontSeed());
                int abs = Math.abs(index) % sequence.size();
                IntRange indices = CollectionsKt.getIndices(sequence);
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(indices, 10));
                Iterator<Integer> it2 = indices.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(sequence.get((((IntIterator) it2).nextInt() + abs) % sequence.size()));
                }
                Iterator it3 = arrayList2.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        break;
                    }
                    Object next = it3.next();
                    if (font(((FontChoice) next).getName()).getGlyphs().containsKey(Character.valueOf(c))) {
                        obj2 = next;
                        break;
                    }
                }
                FontChoice fontChoice2 = (FontChoice) obj2;
                return fontChoice2 == null ? sequence.get(abs) : fontChoice2;
            }
        }
        return choose.invoke(Character.valueOf(c), Integer.valueOf(index));
    }

    private final GridFormula.Result noteFormulaLayout(final NoteLine line, final PageParameters p, final WritingEffects e, final EditorDraft draft, final Function2<? super Character, ? super Integer, FontChoice> choose, final int glyphIndex, int row, int rowOffset, float offset, float end) {
        final NoteFormula.Source source = line.getFormula() ? new NoteFormula.Source(line.getText(), CollectionsKt.toList(StringsKt.getIndices(line.getText())), line.getFormulaError()) : NoteFormula.INSTANCE.source(line.getText(), draft.getNote().getFormulaMode());
        final Map<Integer, Integer> scriptKinds = GridFormula.INSTANCE.scriptKinds(source.getText());
        NoteFormatting note = draft.getNote();
        Integer num = (Integer) CollectionsKt.firstOrNull((List) line.getSourceIndices());
        GridAlignment alignment = note.m327at(num != null ? num.intValue() : line.getAnchor()).getAlignment();
        if (alignment == null && (alignment = (GridAlignment) CollectionsKt.getOrNull(draft.getNote().getAlignments(), row + rowOffset)) == null) {
            alignment = (row == 0 && Intrinsics.areEqual(p.getFirstLine(), "首行居中")) ? GridAlignment.Center : (row == 0 && Intrinsics.areEqual(p.getFirstLine(), "首行右对齐")) ? GridAlignment.Right : GridAlignment.Left;
        }
        return GridFormula.INSTANCE.layout(source.getText(), Math.max(0.2f, (p.getWidth() - offset) - end), Math.max(0.1f, (p.getHeight() / p.getRows()) - NotePagination.INSTANCE.doubleLine(p)), NotePagination.size$default(NotePagination.INSTANCE, p, 0, 2, null), alignment, new Function1() { // from class: com.example.xie.workbench.writing.WritingEngine$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Float.valueOf(WritingEngine.noteFormulaLayout$lambda$59(PageParameters.this, source, draft, line, this, glyphIndex, choose, ((Integer) obj).intValue()));
            }
        }, new Function3() { // from class: com.example.xie.workbench.writing.WritingEngine$$ExternalSyntheticLambda22
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return Float.valueOf(WritingEngine.noteFormulaLayout$lambda$62(WritingEngine.this, glyphIndex, draft, choose, line, source, ((Character) obj).charValue(), ((Integer) obj2).intValue(), ((Float) obj3).floatValue()));
            }
        }, new Function2() { // from class: com.example.xie.workbench.writing.WritingEngine$$ExternalSyntheticLambda32
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Float.valueOf(WritingEngine.noteFormulaLayout$lambda$64(EditorDraft.this, e, scriptKinds, line, source, ((Integer) obj).intValue(), ((Float) obj2).floatValue()));
            }
        }, new Function1() { // from class: com.example.xie.workbench.writing.WritingEngine$$ExternalSyntheticLambda33
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Float.valueOf(WritingEngine.noteFormulaLayout$lambda$65(PageParameters.this, draft, line, source, ((Integer) obj).intValue()));
            }
        });
    }

    private static final int noteFormulaLayout$original(NoteLine noteLine, NoteFormula.Source source, int i) {
        List<Integer> sourceIndices = noteLine.getSourceIndices();
        List<Integer> offsets = source.getOffsets();
        int intValue = ((i < 0 || i >= offsets.size()) ? 0 : offsets.get(i)).intValue();
        return ((intValue < 0 || intValue >= sourceIndices.size()) ? -1 : sourceIndices.get(intValue)).intValue();
    }

    private static final NoteTextStyle noteFormulaLayout$style(EditorDraft editorDraft, NoteLine noteLine, NoteFormula.Source source, int i) {
        return editorDraft.getNote().m327at(noteFormulaLayout$original(noteLine, source, i));
    }

    private static final FontChoice noteFormulaLayout$selected(WritingEngine writingEngine, int i, EditorDraft editorDraft, Function2<? super Character, ? super Integer, FontChoice> function2, NoteLine noteLine, NoteFormula.Source source, char c, int i2) {
        return writingEngine.formulaChoice(c, writingEngine.noteChoice(c, i + i2, noteFormulaLayout$style(editorDraft, noteLine, source, i2), editorDraft, function2));
    }

    static final float noteFormulaLayout$lambda$59(PageParameters pageParameters, NoteFormula.Source source, EditorDraft editorDraft, NoteLine noteLine, WritingEngine writingEngine, int i, Function2 function2, int i2) {
        return (((noteFormulaLayout$style(editorDraft, noteLine, source, i2).getSize() != null ? r0.intValue() : pageParameters.getFontScale()) / pageParameters.getFontScale()) * noteFormulaLayout$selected(writingEngine, i, editorDraft, function2, noteLine, source, (i2 < 0 || i2 >= source.getText().length()) ? ' ' : r0.charAt(i2), i2).getSizePercent()) / 100.0f;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0055 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static final float noteFormulaLayout$lambda$62(com.example.xie.workbench.writing.WritingEngine r0, int r1, com.example.xie.workbench.EditorDraft r2, kotlin.jvm.functions.Function2 r3, com.example.xie.workbench.writing.NoteLine r4, com.example.xie.workbench.writing.NoteFormula.Source r5, char r6, int r7, float r8) {
        /*
            com.example.xie.workbench.FontChoice r1 = noteFormulaLayout$selected(r0, r1, r2, r3, r4, r5, r6, r7)
            java.lang.String r1 = r1.getName()
            com.example.xie.workbench.writing.GfontData r0 = r0.font(r1)
            java.util.Map r1 = r0.getGlyphs()
            java.lang.Character r2 = java.lang.Character.valueOf(r6)
            java.lang.Object r1 = r1.get(r2)
            com.example.xie.workbench.writing.GfontGlyph r1 = (com.example.xie.workbench.writing.GfontGlyph) r1
            boolean r2 = kotlin.text.CharsKt.isWhitespace(r6)
            if (r2 == 0) goto L25
            r2 = 1050253722(0x3e99999a, float:0.3)
        L23:
            float r2 = r2 * r8
            goto L53
        L25:
            r2 = 13312(0x3400, float:1.8654E-41)
            if (r2 > r6) goto L30
            r2 = 40960(0xa000, float:5.7397E-41)
            if (r6 >= r2) goto L30
            r2 = r8
            goto L53
        L30:
            java.lang.String r2 = "()[]{}"
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            r3 = 0
            r4 = 2
            r5 = 0
            boolean r2 = kotlin.text.StringsKt.contains$default(r2, r6, r3, r4, r5)
            if (r2 == 0) goto L41
            r2 = 1055286886(0x3ee66666, float:0.45)
            goto L23
        L41:
            java.lang.String r2 = ".,，。"
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            boolean r2 = kotlin.text.StringsKt.contains$default(r2, r6, r3, r4, r5)
            if (r2 == 0) goto L4f
            r2 = 1050924810(0x3ea3d70a, float:0.32)
            goto L23
        L4f:
            r2 = 1059313418(0x3f23d70a, float:0.64)
            goto L23
        L53:
            if (r1 != 0) goto L56
            return r2
        L56:
            r3 = 1070805811(0x3fd33333, float:1.65)
            float r3 = r3 * r8
            java.util.List r4 = r1.getPoints()
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.Iterator r4 = r4.iterator()
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto Ld7
            java.lang.Object r5 = r4.next()
            com.example.xie.workbench.writing.PenPoint r5 = (com.example.xie.workbench.writing.PenPoint) r5
            float r5 = r5.getX()
        L74:
            boolean r6 = r4.hasNext()
            if (r6 == 0) goto L89
            java.lang.Object r6 = r4.next()
            com.example.xie.workbench.writing.PenPoint r6 = (com.example.xie.workbench.writing.PenPoint) r6
            float r6 = r6.getX()
            float r5 = java.lang.Math.max(r5, r6)
            goto L74
        L89:
            java.util.List r1 = r1.getPoints()
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Iterator r1 = r1.iterator()
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto Ld1
            java.lang.Object r4 = r1.next()
            com.example.xie.workbench.writing.PenPoint r4 = (com.example.xie.workbench.writing.PenPoint) r4
            float r4 = r4.getX()
        La3:
            boolean r6 = r1.hasNext()
            if (r6 == 0) goto Lb8
            java.lang.Object r6 = r1.next()
            com.example.xie.workbench.writing.PenPoint r6 = (com.example.xie.workbench.writing.PenPoint) r6
            float r6 = r6.getX()
            float r4 = java.lang.Math.min(r4, r6)
            goto La3
        Lb8:
            float r5 = r5 - r4
            float r5 = r5 * r8
            r1 = 1063339950(0x3f6147ae, float:0.88)
            float r5 = r5 * r1
            float r0 = r0.getSourceSize()
            float r5 = r5 / r0
            r0 = 1034147594(0x3da3d70a, float:0.08)
            float r8 = r8 * r0
            float r5 = r5 + r8
            float r0 = java.lang.Math.min(r3, r5)
            float r0 = java.lang.Math.max(r2, r0)
            return r0
        Ld1:
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
            r0.<init>()
            throw r0
        Ld7:
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.writing.WritingEngine.noteFormulaLayout$lambda$62(com.example.xie.workbench.writing.WritingEngine, int, com.example.xie.workbench.EditorDraft, kotlin.jvm.functions.Function2, com.example.xie.workbench.writing.NoteLine, com.example.xie.workbench.writing.NoteFormula$Source, char, int, float):float");
    }

    static final float noteFormulaLayout$lambda$64(EditorDraft editorDraft, WritingEffects writingEffects, Map map, NoteLine noteLine, NoteFormula.Source source, int i, float f) {
        BaselineOverride baselineOverride;
        int intValue;
        Integer baseline = noteFormulaLayout$style(editorDraft, noteLine, source, i).getBaseline();
        if (baseline != null) {
            intValue = baseline.intValue();
        } else {
            List<BaselineOverride> baselineOverrides = editorDraft.getBaselineOverrides();
            ListIterator<BaselineOverride> listIterator = baselineOverrides.listIterator(baselineOverrides.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    baselineOverride = null;
                    break;
                }
                baselineOverride = listIterator.previous();
                BaselineOverride baselineOverride2 = baselineOverride;
                int start = baselineOverride2.getStart();
                int end = baselineOverride2.getEnd();
                int noteFormulaLayout$original = noteFormulaLayout$original(noteLine, source, i);
                if (start <= noteFormulaLayout$original && noteFormulaLayout$original < end) {
                    break;
                }
            }
            BaselineOverride baselineOverride3 = baselineOverride;
            Integer valueOf = baselineOverride3 != null ? Integer.valueOf(baselineOverride3.getValue()) : null;
            intValue = valueOf != null ? valueOf.intValue() : writingEffects.getBaseline();
        }
        float baseline2 = GlyphGeometry.INSTANCE.baseline(f, intValue);
        Integer num = (Integer) map.get(Integer.valueOf(i));
        return baseline2 + ((num != null && num.intValue() == 1) ? editorDraft.getNote().getSuperscriptOffset() : (num != null && num.intValue() == -1) ? editorDraft.getNote().getSubscriptOffset() : editorDraft.getNote().getNormalOffset());
    }

    static final float noteFormulaLayout$lambda$65(PageParameters pageParameters, EditorDraft editorDraft, NoteLine noteLine, NoteFormula.Source source, int i) {
        Float spacing = noteFormulaLayout$style(editorDraft, noteLine, source, i).getSpacing();
        return spacing != null ? spacing.floatValue() : pageParameters.getLetterSpacing();
    }

    static /* synthetic */ WritingPage notePage$default(WritingEngine writingEngine, int i, List list, PageParameters pageParameters, WritingEffects writingEffects, Function2 function2, EditorDraft editorDraft, int i2, boolean z, int i3, int i4, Object obj) {
        return writingEngine.notePage(i, list, pageParameters, writingEffects, function2, editorDraft, i2, z, (i4 & 256) != 0 ? (NotePages.INSTANCE.totalRows(editorDraft.getParameters()) * i) + i2 : i3);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x018e, code lost:
    
        if (r3 == null) goto L42;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:109:0x04f3 A[Catch: Exception -> 0x05f6, TryCatch #5 {Exception -> 0x05f6, blocks: (B:86:0x03f2, B:88:0x0440, B:89:0x0458, B:91:0x0462, B:93:0x046a, B:95:0x047a, B:96:0x047e, B:97:0x0489, B:99:0x0491, B:101:0x04a9, B:102:0x04b8, B:104:0x04cc, B:106:0x04d4, B:107:0x04e7, B:109:0x04f3, B:111:0x050b, B:112:0x051a, B:113:0x055e, B:115:0x0564, B:117:0x0572, B:119:0x0580, B:150:0x04db), top: B:85:0x03f2 }] */
    /* JADX WARN: Removed duplicated region for block: B:111:0x050b A[Catch: Exception -> 0x05f6, TryCatch #5 {Exception -> 0x05f6, blocks: (B:86:0x03f2, B:88:0x0440, B:89:0x0458, B:91:0x0462, B:93:0x046a, B:95:0x047a, B:96:0x047e, B:97:0x0489, B:99:0x0491, B:101:0x04a9, B:102:0x04b8, B:104:0x04cc, B:106:0x04d4, B:107:0x04e7, B:109:0x04f3, B:111:0x050b, B:112:0x051a, B:113:0x055e, B:115:0x0564, B:117:0x0572, B:119:0x0580, B:150:0x04db), top: B:85:0x03f2 }] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0564 A[Catch: Exception -> 0x05f6, LOOP:3: B:113:0x055e->B:115:0x0564, LOOP_END, TryCatch #5 {Exception -> 0x05f6, blocks: (B:86:0x03f2, B:88:0x0440, B:89:0x0458, B:91:0x0462, B:93:0x046a, B:95:0x047a, B:96:0x047e, B:97:0x0489, B:99:0x0491, B:101:0x04a9, B:102:0x04b8, B:104:0x04cc, B:106:0x04d4, B:107:0x04e7, B:109:0x04f3, B:111:0x050b, B:112:0x051a, B:113:0x055e, B:115:0x0564, B:117:0x0572, B:119:0x0580, B:150:0x04db), top: B:85:0x03f2 }] */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0580 A[Catch: Exception -> 0x05f6, TRY_LEAVE, TryCatch #5 {Exception -> 0x05f6, blocks: (B:86:0x03f2, B:88:0x0440, B:89:0x0458, B:91:0x0462, B:93:0x046a, B:95:0x047a, B:96:0x047e, B:97:0x0489, B:99:0x0491, B:101:0x04a9, B:102:0x04b8, B:104:0x04cc, B:106:0x04d4, B:107:0x04e7, B:109:0x04f3, B:111:0x050b, B:112:0x051a, B:113:0x055e, B:115:0x0564, B:117:0x0572, B:119:0x0580, B:150:0x04db), top: B:85:0x03f2 }] */
    /* JADX WARN: Removed duplicated region for block: B:137:0x06b8  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x05e2  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x0ac8  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x0c5b  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x0c62  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x0d3f  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x0d58  */
    /* JADX WARN: Removed duplicated region for block: B:339:0x0db5  */
    /* JADX WARN: Removed duplicated region for block: B:344:0x0e14 A[LOOP:9: B:342:0x0e0e->B:344:0x0e14, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:348:0x0e3d  */
    /* JADX WARN: Removed duplicated region for block: B:351:0x0e4b  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x0e50  */
    /* JADX WARN: Removed duplicated region for block: B:355:0x0e42  */
    /* JADX WARN: Removed duplicated region for block: B:356:0x0dc7  */
    /* JADX WARN: Removed duplicated region for block: B:367:0x0c9f  */
    /* JADX WARN: Removed duplicated region for block: B:376:0x0c5e  */
    /* JADX WARN: Removed duplicated region for block: B:410:0x0eee  */
    /* JADX WARN: Removed duplicated region for block: B:413:0x0f12  */
    /* JADX WARN: Removed duplicated region for block: B:422:0x0ef9  */
    /* JADX WARN: Removed duplicated region for block: B:437:0x0fb5  */
    /* JADX WARN: Removed duplicated region for block: B:440:0x0fd1  */
    /* JADX WARN: Removed duplicated region for block: B:443:0x0fdf  */
    /* JADX WARN: Removed duplicated region for block: B:448:0x0fec  */
    /* JADX WARN: Removed duplicated region for block: B:454:0x0fe4  */
    /* JADX WARN: Removed duplicated region for block: B:455:0x0fbe  */
    /* JADX WARN: Type inference failed for: r12v43 */
    /* JADX WARN: Type inference failed for: r12v44 */
    /* JADX WARN: Type inference failed for: r12v45 */
    /* JADX WARN: Type inference failed for: r12v46 */
    /* JADX WARN: Type inference failed for: r12v47 */
    /* JADX WARN: Type inference failed for: r12v48 */
    /* JADX WARN: Type inference failed for: r12v60 */
    /* JADX WARN: Type inference failed for: r12v61 */
    /* JADX WARN: Type inference failed for: r1v127, types: [T, java.util.List] */
    /* JADX WARN: Type inference failed for: r1v143, types: [T, java.util.List] */
    /* JADX WARN: Type inference failed for: r1v146, types: [T, java.util.List] */
    /* JADX WARN: Type inference failed for: r1v157, types: [T, java.util.List] */
    /* JADX WARN: Type inference failed for: r1v166, types: [T, java.util.List] */
    /* JADX WARN: Type inference failed for: r1v168, types: [T, java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final com.example.xie.workbench.writing.WritingPage notePage(int r84, java.util.List<com.example.xie.workbench.writing.NoteLine> r85, final com.example.xie.workbench.PageParameters r86, com.example.xie.workbench.writing.WritingEffects r87, final kotlin.jvm.functions.Function2<? super java.lang.Character, ? super java.lang.Integer, com.example.xie.workbench.FontChoice> r88, com.example.xie.workbench.EditorDraft r89, int r90, boolean r91, int r92) {
        /*
            Method dump skipped, instructions count: 4496
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.writing.WritingEngine.notePage(int, java.util.List, com.example.xie.workbench.PageParameters, com.example.xie.workbench.writing.WritingEffects, kotlin.jvm.functions.Function2, com.example.xie.workbench.EditorDraft, int, boolean, int):com.example.xie.workbench.writing.WritingPage");
    }

    private static final int notePage$lambda$104$original$74(NoteLine noteLine, NoteFormula.Source source, int i) {
        List<Integer> sourceIndices = noteLine.getSourceIndices();
        List<Integer> offsets = source.getOffsets();
        int intValue = ((i < 0 || i >= offsets.size()) ? 0 : offsets.get(i)).intValue();
        return ((intValue < 0 || intValue >= sourceIndices.size()) ? -1 : sourceIndices.get(intValue)).intValue();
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

    /* JADX WARN: Code restructure failed: missing block: B:103:0x0502, code lost:
    
        if (r9.getGlyphs().containsKey(java.lang.Character.valueOf(r2)) == false) goto L116;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:124:0x06c2  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x08d1  */
    /* JADX WARN: Type inference failed for: r12v15 */
    /* JADX WARN: Type inference failed for: r12v18, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r12v20 */
    /* JADX WARN: Type inference failed for: r15v16 */
    /* JADX WARN: Type inference failed for: r15v17, types: [int] */
    /* JADX WARN: Type inference failed for: r15v18 */
    /* JADX WARN: Type inference failed for: r1v82, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v61 */
    /* JADX WARN: Type inference failed for: r2v62, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r2v90 */
    /* JADX WARN: Type inference failed for: r8v28 */
    /* JADX WARN: Type inference failed for: r8v29, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v31 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final com.example.xie.workbench.writing.WritingPage gridPage(java.util.List<com.example.xie.workbench.writing.GridCell> r85, final com.example.xie.workbench.EditorDraft r86, com.example.xie.workbench.writing.WritingEffects r87, kotlin.jvm.functions.Function2<? super java.lang.Character, ? super java.lang.Integer, com.example.xie.workbench.FontChoice> r88) {
        /*
            Method dump skipped, instructions count: 3227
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
        char c = ' ';
        char charAt = (i < 0 || i >= text.length()) ? ' ' : text.charAt(i);
        String text2 = gridCell.getText();
        if (i >= 0 && i < text2.length()) {
            c = text2.charAt(i);
        }
        return writingEngine.formulaChoice(charAt, function2.invoke(Character.valueOf(c), Integer.valueOf(gridCell.getSequence() + i)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float gridPage$lambda$142$scale(EditorDraft editorDraft, PageParameters pageParameters, GridCell gridCell, WritingEngine writingEngine, Function2<? super Character, ? super Integer, FontChoice> function2, int i) {
        TextSizeOverride textSizeOverride;
        List<TextSizeOverride> textSizes = editorDraft.getGrid().getTextSizes();
        ListIterator<TextSizeOverride> listIterator = textSizes.listIterator(textSizes.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                textSizeOverride = null;
                break;
            }
            textSizeOverride = listIterator.previous();
            TextSizeOverride textSizeOverride2 = textSizeOverride;
            int start = textSizeOverride2.getStart();
            int end = textSizeOverride2.getEnd();
            int gridPage$lambda$142$source = gridPage$lambda$142$source(gridCell, i);
            if (start <= gridPage$lambda$142$source && gridPage$lambda$142$source < end) {
                break;
            }
        }
        return (((textSizeOverride != null ? r0.getPercent() : pageParameters.getFontScale()) / pageParameters.getFontScale()) * gridPage$lambda$142$choice(writingEngine, gridCell, function2, i).getSizePercent()) / 100.0f;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0055 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static final float gridPage$lambda$142$lambda$118(com.example.xie.workbench.writing.WritingEngine r2, com.example.xie.workbench.writing.GridCell r3, kotlin.jvm.functions.Function2 r4, char r5, int r6, float r7) {
        /*
            com.example.xie.workbench.FontChoice r3 = gridPage$lambda$142$choice(r2, r3, r4, r6)
            java.lang.String r3 = r3.getName()
            com.example.xie.workbench.writing.GfontData r2 = r2.font(r3)
            java.util.Map r3 = r2.getGlyphs()
            java.lang.Character r4 = java.lang.Character.valueOf(r5)
            java.lang.Object r3 = r3.get(r4)
            com.example.xie.workbench.writing.GfontGlyph r3 = (com.example.xie.workbench.writing.GfontGlyph) r3
            boolean r4 = kotlin.text.CharsKt.isWhitespace(r5)
            if (r4 == 0) goto L25
            r4 = 1050253722(0x3e99999a, float:0.3)
        L23:
            float r4 = r4 * r7
            goto L53
        L25:
            r4 = 13312(0x3400, float:1.8654E-41)
            if (r4 > r5) goto L30
            r4 = 40960(0xa000, float:5.7397E-41)
            if (r5 >= r4) goto L30
            r4 = r7
            goto L53
        L30:
            java.lang.String r4 = "()[]{}"
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4
            r6 = 0
            r0 = 2
            r1 = 0
            boolean r4 = kotlin.text.StringsKt.contains$default(r4, r5, r6, r0, r1)
            if (r4 == 0) goto L41
            r4 = 1055286886(0x3ee66666, float:0.45)
            goto L23
        L41:
            java.lang.String r4 = ".,，。"
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4
            boolean r4 = kotlin.text.StringsKt.contains$default(r4, r5, r6, r0, r1)
            if (r4 == 0) goto L4f
            r4 = 1050924810(0x3ea3d70a, float:0.32)
            goto L23
        L4f:
            r4 = 1059313418(0x3f23d70a, float:0.64)
            goto L23
        L53:
            if (r3 != 0) goto L56
            return r4
        L56:
            r5 = 1070805811(0x3fd33333, float:1.65)
            float r5 = r5 * r7
            java.util.List r6 = r3.getPoints()
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.Iterator r6 = r6.iterator()
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto Ld7
            java.lang.Object r0 = r6.next()
            com.example.xie.workbench.writing.PenPoint r0 = (com.example.xie.workbench.writing.PenPoint) r0
            float r0 = r0.getX()
        L74:
            boolean r1 = r6.hasNext()
            if (r1 == 0) goto L89
            java.lang.Object r1 = r6.next()
            com.example.xie.workbench.writing.PenPoint r1 = (com.example.xie.workbench.writing.PenPoint) r1
            float r1 = r1.getX()
            float r0 = java.lang.Math.max(r0, r1)
            goto L74
        L89:
            java.util.List r3 = r3.getPoints()
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.Iterator r3 = r3.iterator()
            boolean r6 = r3.hasNext()
            if (r6 == 0) goto Ld1
            java.lang.Object r6 = r3.next()
            com.example.xie.workbench.writing.PenPoint r6 = (com.example.xie.workbench.writing.PenPoint) r6
            float r6 = r6.getX()
        La3:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto Lb8
            java.lang.Object r1 = r3.next()
            com.example.xie.workbench.writing.PenPoint r1 = (com.example.xie.workbench.writing.PenPoint) r1
            float r1 = r1.getX()
            float r6 = java.lang.Math.min(r6, r1)
            goto La3
        Lb8:
            float r0 = r0 - r6
            float r0 = r0 * r7
            r3 = 1063339950(0x3f6147ae, float:0.88)
            float r0 = r0 * r3
            float r2 = r2.getSourceSize()
            float r0 = r0 / r2
            r2 = 1034147594(0x3da3d70a, float:0.08)
            float r7 = r7 * r2
            float r0 = r0 + r7
            float r2 = java.lang.Math.min(r5, r0)
            float r2 = java.lang.Math.max(r4, r2)
            return r2
        Ld1:
            java.util.NoSuchElementException r2 = new java.util.NoSuchElementException
            r2.<init>()
            throw r2
        Ld7:
            java.util.NoSuchElementException r2 = new java.util.NoSuchElementException
            r2.<init>()
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.writing.WritingEngine.gridPage$lambda$142$lambda$118(com.example.xie.workbench.writing.WritingEngine, com.example.xie.workbench.writing.GridCell, kotlin.jvm.functions.Function2, char, int, float):float");
    }

    static final float gridPage$lambda$142$lambda$120(EditorDraft editorDraft, WritingEffects writingEffects, GridCell gridCell, int i, float f) {
        BaselineOverride baselineOverride;
        List<BaselineOverride> baselineOverrides = editorDraft.getBaselineOverrides();
        ListIterator<BaselineOverride> listIterator = baselineOverrides.listIterator(baselineOverrides.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                baselineOverride = null;
                break;
            }
            baselineOverride = listIterator.previous();
            BaselineOverride baselineOverride2 = baselineOverride;
            int start = baselineOverride2.getStart();
            int end = baselineOverride2.getEnd();
            int gridPage$lambda$142$source = gridPage$lambda$142$source(gridCell, i);
            if (start <= gridPage$lambda$142$source && gridPage$lambda$142$source < end) {
                break;
            }
        }
        BaselineOverride baselineOverride3 = baselineOverride;
        return GlyphGeometry.INSTANCE.baseline(f, baselineOverride3 != null ? baselineOverride3.getValue() : writingEffects.getBaseline());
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
        GfontData invoke;
        Map<Character, GfontGlyph> glyphs;
        Intrinsics.checkNotNullParameter(cell, "cell");
        if (cell.getFormula()) {
            List<Pair<Character, Integer>> characters = GridFormula.INSTANCE.characters(cell.getText());
            ArrayList arrayList = new ArrayList();
            for (Object obj : characters) {
                Pair pair = (Pair) obj;
                if (writingEffects.getPathMode() == TextGlyphPathMode.Outline || (!map.containsKey(pair.getFirst()) && !writingEngine.getUserFormula().getGlyphs().containsKey(pair.getFirst()))) {
                    if (StringsKt.isBlank(writingEngine.getUserFormula().getFontName()) || (invoke = writingEngine.loadNative.invoke(writingEngine.getUserFormula().getFontName())) == null || (glyphs = invoke.getGlyphs()) == null || !glyphs.containsKey(pair.getFirst())) {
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
        final InkBounds bounds = GlyphGeometryKt.bounds(strokes);
        if (bounds == null) {
            return strokes;
        }
        float max = Math.max(0.001f, bounds.getRight() - bounds.getLeft());
        float max2 = Math.max(0.001f, bounds.getBottom() - bounds.getTop());
        final float min = Math.min(1.0f, Math.min(maxW / max, maxH / max2));
        if (ha >= 0) {
            float f = max * min;
            if (ha <= 0) {
                f *= 0.5f;
            }
            x -= f;
        }
        final float f2 = y - ((max2 * min) * 0.5f);
        return GlyphGeometryKt.transform(strokes, new Function1() { // from class: com.example.xie.workbench.writing.WritingEngine$$ExternalSyntheticLambda21
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WritingEngine.anchor$lambda$151(x, bounds, min, f2, (PenPoint) obj);
            }
        });
    }

    static final PenPoint anchor$lambda$151(float f, InkBounds inkBounds, float f2, float f3, PenPoint it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new PenPoint(f + ((it.getX() - inkBounds.getLeft()) * f2), f3 + ((it.getY() - inkBounds.getTop()) * f2));
    }

    private final FontChoice formulaChoice(char c, FontChoice fallback) {
        GfontData invoke;
        Map<Character, GfontGlyph> glyphs;
        String fontName = getUserFormula().getFontName();
        return (StringsKt.isBlank(fontName) || (invoke = this.loadNative.invoke(fontName)) == null || (glyphs = invoke.getGlyphs()) == null || !glyphs.containsKey(Character.valueOf(c))) ? fallback : new FontChoice(fontName, 0, 0, 6, null);
    }

    private final GfontGlyph variant(GfontData font, char c, WritingEffects e, int row, int column) {
        List<GfontGlyph> list = font.getVariants().get(Character.valueOf(c));
        if (list != null) {
            if (list.isEmpty()) {
                list = null;
            }
            if (list != null) {
                int effectSeed = (e.effectSeed(((((row + 1093492224) * 397) + column) * 397) + c) * 397) + c;
                return list.get(((effectSeed ^ (effectSeed >> 16)) & Integer.MAX_VALUE) % list.size());
            }
        }
        return font.getGlyphs().get(Character.valueOf(c));
    }

    private final List<PenStroke> connectStrokes(List<PenStroke> shape, char c, float size, WritingEffects e, int row, int column, boolean reorder) {
        return ChineseStrokeConnector.INSTANCE.apply(shape, c, size, e, e.effectSeed(((((RangesKt.coerceAtLeast(row, 0) + 1093492224) * 397) + RangesKt.coerceAtLeast(column, 0)) * 397) + c), reorder);
    }

    private final List<PenStroke> contain(List<PenStroke> strokes, final float left, final float top, final float right, final float bottom) {
        InkBounds bounds = GlyphGeometryKt.bounds(strokes);
        if (bounds == null) {
            return strokes;
        }
        final float contain$offset = contain$offset(bounds.getLeft(), bounds.getRight(), left, right);
        final float contain$offset2 = contain$offset(bounds.getTop(), bounds.getBottom(), top, bottom);
        return GlyphGeometryKt.transform(strokes, new Function1() { // from class: com.example.xie.workbench.writing.WritingEngine$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WritingEngine.contain$lambda$153(contain$offset, left, right, contain$offset2, top, bottom, (PenPoint) obj);
            }
        });
    }

    static final PenPoint contain$lambda$153(float f, float f2, float f3, float f4, float f5, float f6, PenPoint it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new PenPoint(RangesKt.coerceIn(it.getX() + f, f2, f3), RangesKt.coerceIn(it.getY() + f4, f5, f6));
    }
}
