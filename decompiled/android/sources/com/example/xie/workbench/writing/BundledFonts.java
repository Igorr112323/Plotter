package com.example.xie.workbench.writing;

import android.content.res.AssetManager;
import androidx.core.view.PointerIconCompat;
import com.example.xie.workbench.BundledFontCatalog;
import com.example.xie.workbench.DefaultFontPack;
import com.example.xie.workbench.FontManager;
import com.example.xie.workbench.OpenFonts;
import com.example.xie.workbench.fonts.FormulaGlyphSettings;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.p010io.CloseableKt;
import kotlin.p010io.TextStreamsKt;
import kotlin.text.Charsets;

/* compiled from: BundledFonts.kt */
@Metadata(m443d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\bJ\u0015\u0010\f\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\bH\u0000¢\u0006\u0002\b\rJ\u0016\u0010\u000e\u001a\u00020\u000f2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, m444d2 = {"Lcom/example/xie/workbench/writing/BundledFonts;", "", "assets", "Landroid/content/res/AssetManager;", "<init>", "(Landroid/content/res/AssetManager;)V", "fonts", "", "", "Lcom/example/xie/workbench/writing/GfontData;", "font", "name", "packagedFont", "packagedFont$app", "engine", "Lcom/example/xie/workbench/writing/WritingEngine;", "formulaProvider", "Lkotlin/Function0;", "Lcom/example/xie/workbench/fonts/FormulaGlyphSettings;", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class BundledFonts {
    public static final int $stable = 8;
    private final AssetManager assets;
    private final Map<String, GfontData> fonts;

    public BundledFonts(AssetManager assets) {
        Intrinsics.checkNotNullParameter(assets, "assets");
        this.assets = assets;
        this.fonts = new LinkedHashMap();
    }

    public final synchronized GfontData font(String name) {
        GfontData data;
        Intrinsics.checkNotNullParameter(name, "name");
        data = FontManager.INSTANCE.data(name);
        if (data == null) {
            BundledFonts bundledFonts = this;
            data = BundledFontCatalog.INSTANCE.getCompatibleNames().contains(name) ? OpenFonts.INSTANCE.data(name) : packagedFont$app(name);
        }
        return data;
    }

    public final synchronized GfontData packagedFont$app(String name) {
        GfontData gfontData;
        Object obj;
        Intrinsics.checkNotNullParameter(name, "name");
        Map<String, GfontData> map = this.fonts;
        gfontData = map.get(name);
        if (gfontData == null) {
            Iterator<T> it = DefaultFontPack.INSTANCE.getEntries().iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (Intrinsics.areEqual(((DefaultFontPack.Entry) obj).getName(), name)) {
                    break;
                }
            }
            DefaultFontPack.Entry entry = (DefaultFontPack.Entry) obj;
            if (entry == null) {
                throw new IllegalStateException(("字体不可用：" + name).toString());
            }
            gfontData = GfontData.copy$default(IndexedFontReader.INSTANCE.asset(this.assets, entry.getAsset(), name), null, entry.getAuthor(), 0.0f, 0.0f, null, null, null, false, null, null, PointerIconCompat.TYPE_GRABBING, null);
            map.put(name, gfontData);
        }
        return gfontData;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ WritingEngine engine$default(BundledFonts bundledFonts, Function0 function0, int i, Object obj) {
        if ((i & 1) != 0) {
            function0 = new Function0() { // from class: com.example.xie.workbench.writing.BundledFonts$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return BundledFonts.engine$lambda$3();
                }
            };
        }
        return bundledFonts.engine(function0);
    }

    static final FormulaGlyphSettings engine$lambda$3() {
        return new FormulaGlyphSettings(null, null, 3, null);
    }

    public final WritingEngine engine(Function0<FormulaGlyphSettings> formulaProvider) {
        Intrinsics.checkNotNullParameter(formulaProvider, "formulaProvider");
        BundledFonts$engine$2 bundledFonts$engine$2 = new BundledFonts$engine$2(this);
        FormulaSymbols formulaSymbols = FormulaSymbols.INSTANCE;
        InputStream open = this.assets.open("fonts/grid-formula-symbols.json");
        Intrinsics.checkNotNullExpressionValue(open, "open(...)");
        Reader inputStreamReader = new InputStreamReader(open, Charsets.UTF_8);
        BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
        try {
            String readText = TextStreamsKt.readText(bufferedReader);
            CloseableKt.closeFinally(bufferedReader, null);
            Map<Character, List<PenStroke>> decode = formulaSymbols.decode(readText);
            FormulaSymbols formulaSymbols2 = FormulaSymbols.INSTANCE;
            InputStream open2 = this.assets.open("fonts/note-chemistry-symbols.json");
            Intrinsics.checkNotNullExpressionValue(open2, "open(...)");
            Reader inputStreamReader2 = new InputStreamReader(open2, Charsets.UTF_8);
            bufferedReader = inputStreamReader2 instanceof BufferedReader ? (BufferedReader) inputStreamReader2 : new BufferedReader(inputStreamReader2, 8192);
            try {
                String readText2 = TextStreamsKt.readText(bufferedReader);
                CloseableKt.closeFinally(bufferedReader, null);
                return new WritingEngine(bundledFonts$engine$2, decode, formulaSymbols2.decode(readText2), formulaProvider);
            } finally {
            }
        } finally {
            try {
                throw th;
            } finally {
            }
        }
    }
}
