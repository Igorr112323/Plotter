package com.example.xie.workbench.writing;

import android.content.res.AssetManager;
import androidx.core.view.PointerIconCompat;
import com.example.xie.workbench.BundledFontCatalog;
import com.example.xie.workbench.DefaultFontPack;
import com.example.xie.workbench.FontManager;
import com.example.xie.workbench.OpenFonts;
import com.example.xie.workbench.fonts.FormulaGlyphSettings;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.p010io.CloseableKt;
import kotlin.p010io.TextStreamsKt;
import kotlin.text.Charsets;
import org.json.JSONException;

/* JADX INFO: compiled from: BundledFonts.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\bJ\u0015\u0010\f\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\bH\u0000¢\u0006\u0002\b\rJ\u0016\u0010\u000e\u001a\u00020\u000f2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, m444d2 = {"Lcom/example/xie/workbench/writing/BundledFonts;", "", "assets", "Landroid/content/res/AssetManager;", "<init>", "(Landroid/content/res/AssetManager;)V", "fonts", "", "", "Lcom/example/xie/workbench/writing/GfontData;", "font", "name", "packagedFont", "packagedFont$app", "engine", "Lcom/example/xie/workbench/writing/WritingEngine;", "formulaProvider", "Lkotlin/Function0;", "Lcom/example/xie/workbench/fonts/FormulaGlyphSettings;", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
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
        GfontData gfontDataData;
        Intrinsics.checkNotNullParameter(name, "name");
        gfontDataData = FontManager.INSTANCE.data(name);
        if (gfontDataData == null) {
            BundledFonts bundledFonts = this;
            gfontDataData = BundledFontCatalog.INSTANCE.getCompatibleNames().contains(name) ? OpenFonts.INSTANCE.data(name) : packagedFont$app(name);
        }
        return gfontDataData;
    }

    public final synchronized GfontData packagedFont$app(String name) {
        GfontData gfontDataCopy$default;
        Object next;
        Intrinsics.checkNotNullParameter(name, "name");
        Map<String, GfontData> map = this.fonts;
        gfontDataCopy$default = map.get(name);
        if (gfontDataCopy$default == null) {
            Iterator<T> it = DefaultFontPack.INSTANCE.getEntries().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((DefaultFontPack.Entry) next).getName(), name));
            DefaultFontPack.Entry entry = (DefaultFontPack.Entry) next;
            if (entry == null) {
                throw new IllegalStateException(("字体不可用：" + name).toString());
            }
            gfontDataCopy$default = GfontData.copy$default(IndexedFontReader.INSTANCE.asset(this.assets, entry.getAsset(), name), null, entry.getAuthor(), 0.0f, 0.0f, null, null, null, false, null, null, PointerIconCompat.TYPE_GRABBING, null);
            map.put(name, gfontDataCopy$default);
        }
        return gfontDataCopy$default;
    }

    /* JADX INFO: renamed from: com.example.xie.workbench.writing.BundledFonts$engine$2 */
    /* JADX INFO: compiled from: BundledFonts.kt */
    @Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    static final /* synthetic */ class C21972 extends FunctionReferenceImpl implements Function1<String, GfontData> {
        C21972(Object obj) {
            super(1, obj, BundledFonts.class, "font", "font(Ljava/lang/String;)Lcom/example/xie/workbench/writing/GfontData;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final GfontData invoke(String p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return ((BundledFonts) this.receiver).font(p0);
        }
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

    public final WritingEngine engine(Function0<FormulaGlyphSettings> formulaProvider) throws JSONException, IOException {
        Intrinsics.checkNotNullParameter(formulaProvider, "formulaProvider");
        C21972 c21972 = new C21972(this);
        FormulaSymbols formulaSymbols = FormulaSymbols.INSTANCE;
        InputStream inputStreamOpen = this.assets.open("fonts/grid-formula-symbols.json");
        Intrinsics.checkNotNullExpressionValue(inputStreamOpen, "open(...)");
        Reader inputStreamReader = new InputStreamReader(inputStreamOpen, Charsets.UTF_8);
        BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
        try {
            String text = TextStreamsKt.readText(bufferedReader);
            CloseableKt.closeFinally(bufferedReader, null);
            Map<Character, List<PenStroke>> mapDecode = formulaSymbols.decode(text);
            FormulaSymbols formulaSymbols2 = FormulaSymbols.INSTANCE;
            InputStream inputStreamOpen2 = this.assets.open("fonts/note-chemistry-symbols.json");
            Intrinsics.checkNotNullExpressionValue(inputStreamOpen2, "open(...)");
            Reader inputStreamReader2 = new InputStreamReader(inputStreamOpen2, Charsets.UTF_8);
            BufferedReader bufferedReader2 = inputStreamReader2 instanceof BufferedReader ? (BufferedReader) inputStreamReader2 : new BufferedReader(inputStreamReader2, 8192);
            try {
                String text2 = TextStreamsKt.readText(bufferedReader2);
                CloseableKt.closeFinally(bufferedReader2, null);
                return new WritingEngine(c21972, mapDecode, formulaSymbols2.decode(text2), formulaProvider);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(bufferedReader2, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                CloseableKt.closeFinally(bufferedReader, th3);
                throw th4;
            }
        }
    }
}
