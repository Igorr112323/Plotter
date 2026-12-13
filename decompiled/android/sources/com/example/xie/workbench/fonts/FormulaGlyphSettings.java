package com.example.xie.workbench.fonts;

import com.example.xie.workbench.writing.PenStroke;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FontProjects.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u001a\b\u0002\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0005¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u001b\u0010\u0010\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0005HÆ\u0003J/\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u001a\b\u0002\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR#\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0018"}, m444d2 = {"Lcom/example/xie/workbench/fonts/FormulaGlyphSettings;", "", "fontName", "", "glyphs", "", "", "", "Lcom/example/xie/workbench/writing/PenStroke;", "<init>", "(Ljava/lang/String;Ljava/util/Map;)V", "getFontName", "()Ljava/lang/String;", "getGlyphs", "()Ljava/util/Map;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final /* data */ class FormulaGlyphSettings {
    public static final int $stable = 8;
    private final String fontName;
    private final Map<Character, List<PenStroke>> glyphs;

    /* JADX WARN: Multi-variable type inference failed */
    public FormulaGlyphSettings() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FormulaGlyphSettings copy$default(FormulaGlyphSettings formulaGlyphSettings, String str, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            str = formulaGlyphSettings.fontName;
        }
        if ((i & 2) != 0) {
            map = formulaGlyphSettings.glyphs;
        }
        return formulaGlyphSettings.copy(str, map);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getFontName() {
        return this.fontName;
    }

    public final Map<Character, List<PenStroke>> component2() {
        return this.glyphs;
    }

    public final FormulaGlyphSettings copy(String fontName, Map<Character, ? extends List<PenStroke>> glyphs) {
        Intrinsics.checkNotNullParameter(fontName, "fontName");
        Intrinsics.checkNotNullParameter(glyphs, "glyphs");
        return new FormulaGlyphSettings(fontName, glyphs);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FormulaGlyphSettings)) {
            return false;
        }
        FormulaGlyphSettings formulaGlyphSettings = (FormulaGlyphSettings) other;
        return Intrinsics.areEqual(this.fontName, formulaGlyphSettings.fontName) && Intrinsics.areEqual(this.glyphs, formulaGlyphSettings.glyphs);
    }

    public int hashCode() {
        return (this.fontName.hashCode() * 31) + this.glyphs.hashCode();
    }

    public String toString() {
        return "FormulaGlyphSettings(fontName=" + this.fontName + ", glyphs=" + this.glyphs + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FormulaGlyphSettings(String fontName, Map<Character, ? extends List<PenStroke>> glyphs) {
        Intrinsics.checkNotNullParameter(fontName, "fontName");
        Intrinsics.checkNotNullParameter(glyphs, "glyphs");
        this.fontName = fontName;
        this.glyphs = glyphs;
    }

    public /* synthetic */ FormulaGlyphSettings(String str, Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? MapsKt.emptyMap() : map);
    }

    public final String getFontName() {
        return this.fontName;
    }

    public final Map<Character, List<PenStroke>> getGlyphs() {
        return this.glyphs;
    }
}
