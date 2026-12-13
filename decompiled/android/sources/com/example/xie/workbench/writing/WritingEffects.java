package com.example.xie.workbench.writing;

import androidx.core.view.accessibility.AccessibilityEventCompat;
import com.example.xie.workbench.storage.FileWorkbenchStore;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.bouncycastle.asn1.cmc.BodyPartID;

/* JADX INFO: compiled from: PathDocument.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b`\b\u0087\b\u0018\u00002\u00020\u0001Bù\u0002\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0015\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u001a\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u001a\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u001f\u0012\b\b\u0002\u0010 \u001a\u00020\u001a\u0012\b\b\u0002\u0010!\u001a\u00020\u0003\u0012\b\b\u0002\u0010\"\u001a\u00020\u001a\u0012\b\b\u0002\u0010#\u001a\u00020\u0003\u0012\b\b\u0002\u0010$\u001a\u00020\u001a\u0012\b\b\u0002\u0010%\u001a\u00020\u0003\u0012\b\b\u0002\u0010&\u001a\u00020\u001a\u0012\b\b\u0002\u0010'\u001a\u00020\u0003\u0012\b\b\u0002\u0010(\u001a\u00020\u001a\u0012\b\b\u0002\u0010)\u001a\u00020\u0003\u0012\b\b\u0002\u0010*\u001a\u00020+\u0012\b\b\u0002\u0010,\u001a\u00020-¢\u0006\u0004\b.\u0010/J\u0010\u0010\\\u001a\u00020\u00032\b\b\u0002\u0010]\u001a\u00020\u0003J\u0018\u0010^\u001a\u00020\u00072\u0006\u0010_\u001a\u00020\u00032\b\b\u0002\u0010`\u001a\u00020\u001aJ\u0010\u0010a\u001a\u00020\u00032\u0006\u0010b\u001a\u00020\u0003H\u0002J\t\u0010c\u001a\u00020\u0003HÆ\u0003J\t\u0010d\u001a\u00020\u0003HÆ\u0003J\t\u0010e\u001a\u00020\u0003HÆ\u0003J\t\u0010f\u001a\u00020\u0007HÆ\u0003J\t\u0010g\u001a\u00020\u0007HÆ\u0003J\t\u0010h\u001a\u00020\u0003HÆ\u0003J\t\u0010i\u001a\u00020\u0003HÆ\u0003J\t\u0010j\u001a\u00020\u0003HÆ\u0003J\t\u0010k\u001a\u00020\u0003HÆ\u0003J\t\u0010l\u001a\u00020\u0003HÆ\u0003J\t\u0010m\u001a\u00020\u0003HÆ\u0003J\t\u0010n\u001a\u00020\u0003HÆ\u0003J\t\u0010o\u001a\u00020\u0003HÆ\u0003J\t\u0010p\u001a\u00020\u0003HÆ\u0003J\t\u0010q\u001a\u00020\u0003HÆ\u0003J\t\u0010r\u001a\u00020\u0003HÆ\u0003J\t\u0010s\u001a\u00020\u0015HÆ\u0003J\t\u0010t\u001a\u00020\u0007HÆ\u0003J\t\u0010u\u001a\u00020\u0007HÆ\u0003J\t\u0010v\u001a\u00020\u0003HÆ\u0003J\t\u0010w\u001a\u00020\u001aHÆ\u0003J\t\u0010x\u001a\u00020\u0003HÆ\u0003J\t\u0010y\u001a\u00020\u001aHÆ\u0003J\t\u0010z\u001a\u00020\u0003HÆ\u0003J\t\u0010{\u001a\u00020\u001fHÆ\u0003J\t\u0010|\u001a\u00020\u001aHÆ\u0003J\t\u0010}\u001a\u00020\u0003HÆ\u0003J\t\u0010~\u001a\u00020\u001aHÆ\u0003J\t\u0010\u007f\u001a\u00020\u0003HÆ\u0003J\n\u0010\u0080\u0001\u001a\u00020\u001aHÆ\u0003J\n\u0010\u0081\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010\u0082\u0001\u001a\u00020\u001aHÆ\u0003J\n\u0010\u0083\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010\u0084\u0001\u001a\u00020\u001aHÆ\u0003J\n\u0010\u0085\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010\u0086\u0001\u001a\u00020+HÆ\u0003J\n\u0010\u0087\u0001\u001a\u00020-HÆ\u0003Jü\u0002\u0010\u0088\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u00032\b\b\u0002\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u00072\b\b\u0002\u0010\u0017\u001a\u00020\u00072\b\b\u0002\u0010\u0018\u001a\u00020\u00032\b\b\u0002\u0010\u0019\u001a\u00020\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u00032\b\b\u0002\u0010\u001c\u001a\u00020\u001a2\b\b\u0002\u0010\u001d\u001a\u00020\u00032\b\b\u0002\u0010\u001e\u001a\u00020\u001f2\b\b\u0002\u0010 \u001a\u00020\u001a2\b\b\u0002\u0010!\u001a\u00020\u00032\b\b\u0002\u0010\"\u001a\u00020\u001a2\b\b\u0002\u0010#\u001a\u00020\u00032\b\b\u0002\u0010$\u001a\u00020\u001a2\b\b\u0002\u0010%\u001a\u00020\u00032\b\b\u0002\u0010&\u001a\u00020\u001a2\b\b\u0002\u0010'\u001a\u00020\u00032\b\b\u0002\u0010(\u001a\u00020\u001a2\b\b\u0002\u0010)\u001a\u00020\u00032\b\b\u0002\u0010*\u001a\u00020+2\b\b\u0002\u0010,\u001a\u00020-HÆ\u0001J\u0015\u0010\u0089\u0001\u001a\u00020\u001a2\t\u0010\u008a\u0001\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\n\u0010\u008b\u0001\u001a\u00020\u0003HÖ\u0001J\n\u0010\u008c\u0001\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b2\u00101R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b3\u00101R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b4\u00105R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b6\u00105R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b7\u00101R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b8\u00101R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b9\u00101R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b:\u00101R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b;\u00101R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b<\u00101R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b=\u00101R\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b>\u00101R\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b?\u00101R\u0011\u0010\u0012\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b@\u00101R\u0011\u0010\u0013\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bA\u00101R\u0011\u0010\u0014\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\bB\u0010CR\u0011\u0010\u0016\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\bD\u00105R\u0011\u0010\u0017\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\bE\u00105R\u0011\u0010\u0018\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bF\u00101R\u0011\u0010\u0019\u001a\u00020\u001a¢\u0006\b\n\u0000\u001a\u0004\bG\u0010HR\u0011\u0010\u001b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bI\u00101R\u0011\u0010\u001c\u001a\u00020\u001a¢\u0006\b\n\u0000\u001a\u0004\bJ\u0010HR\u0011\u0010\u001d\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bK\u00101R\u0011\u0010\u001e\u001a\u00020\u001f¢\u0006\b\n\u0000\u001a\u0004\bL\u0010MR\u0011\u0010 \u001a\u00020\u001a¢\u0006\b\n\u0000\u001a\u0004\bN\u0010HR\u0011\u0010!\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bO\u00101R\u0011\u0010\"\u001a\u00020\u001a¢\u0006\b\n\u0000\u001a\u0004\bP\u0010HR\u0011\u0010#\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bQ\u00101R\u0011\u0010$\u001a\u00020\u001a¢\u0006\b\n\u0000\u001a\u0004\bR\u0010HR\u0011\u0010%\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bS\u00101R\u0011\u0010&\u001a\u00020\u001a¢\u0006\b\n\u0000\u001a\u0004\bT\u0010HR\u0011\u0010'\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bU\u00101R\u0011\u0010(\u001a\u00020\u001a¢\u0006\b\n\u0000\u001a\u0004\bV\u0010HR\u0011\u0010)\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bW\u00101R\u0011\u0010*\u001a\u00020+¢\u0006\b\n\u0000\u001a\u0004\bX\u0010YR\u0011\u0010,\u001a\u00020-¢\u0006\b\n\u0000\u001a\u0004\bZ\u0010[¨\u0006\u008d\u0001"}, m444d2 = {"Lcom/example/xie/workbench/writing/WritingEffects;", "", "seed", "", "baseline", "jitter", "lineStart", "", "lineEnd", "sizeMin", "sizeMax", "spacingMin", "spacingMax", "horizontalMin", "horizontalMax", "verticalMin", "verticalMax", "rotationMin", "rotationMax", "naturalness", "widthCharacters", "", "leftIncrease", "rightIncrease", "fontSeed", "englishCursiveEnabled", "", "englishCursiveFrequency", "simplifiedChineseCursiveEnabled", "simplifiedChineseCursiveFrequency", "chineseCursiveStyle", "Lcom/example/xie/workbench/writing/ChineseCursiveConnectionStyle;", "japaneseCursiveEnabled", "japaneseCursiveFrequency", "koreanCursiveEnabled", "koreanCursiveFrequency", "russianCursiveEnabled", "russianCursiveFrequency", "tibetanCursiveEnabled", "tibetanCursiveFrequency", "uyghurCursiveEnabled", "uyghurCursiveFrequency", "pathMode", "Lcom/example/xie/workbench/writing/TextGlyphPathMode;", "strokeConnections", "Lcom/example/xie/workbench/writing/StrokeConnections;", "<init>", "(IIIFFIIIIIIIIIIILjava/lang/String;FFIZIZILcom/example/xie/workbench/writing/ChineseCursiveConnectionStyle;ZIZIZIZIZILcom/example/xie/workbench/writing/TextGlyphPathMode;Lcom/example/xie/workbench/writing/StrokeConnections;)V", "getSeed", "()I", "getBaseline", "getJitter", "getLineStart", "()F", "getLineEnd", "getSizeMin", "getSizeMax", "getSpacingMin", "getSpacingMax", "getHorizontalMin", "getHorizontalMax", "getVerticalMin", "getVerticalMax", "getRotationMin", "getRotationMax", "getNaturalness", "getWidthCharacters", "()Ljava/lang/String;", "getLeftIncrease", "getRightIncrease", "getFontSeed", "getEnglishCursiveEnabled", "()Z", "getEnglishCursiveFrequency", "getSimplifiedChineseCursiveEnabled", "getSimplifiedChineseCursiveFrequency", "getChineseCursiveStyle", "()Lcom/example/xie/workbench/writing/ChineseCursiveConnectionStyle;", "getJapaneseCursiveEnabled", "getJapaneseCursiveFrequency", "getKoreanCursiveEnabled", "getKoreanCursiveFrequency", "getRussianCursiveEnabled", "getRussianCursiveFrequency", "getTibetanCursiveEnabled", "getTibetanCursiveFrequency", "getUyghurCursiveEnabled", "getUyghurCursiveFrequency", "getPathMode", "()Lcom/example/xie/workbench/writing/TextGlyphPathMode;", "getStrokeConnections", "()Lcom/example/xie/workbench/writing/StrokeConnections;", "effectSeed", "scope", "lineSpacing", "index", "end", "mix", "input", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component30", "component31", "component32", "component33", "component34", "component35", "component36", "component37", "copy", "equals", "other", "hashCode", "toString", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final /* data */ class WritingEffects {
    public static final int $stable = 8;
    private final int baseline;
    private final ChineseCursiveConnectionStyle chineseCursiveStyle;
    private final boolean englishCursiveEnabled;
    private final int englishCursiveFrequency;
    private final int fontSeed;
    private final int horizontalMax;
    private final int horizontalMin;
    private final boolean japaneseCursiveEnabled;
    private final int japaneseCursiveFrequency;
    private final int jitter;
    private final boolean koreanCursiveEnabled;
    private final int koreanCursiveFrequency;
    private final float leftIncrease;
    private final float lineEnd;
    private final float lineStart;
    private final int naturalness;
    private final TextGlyphPathMode pathMode;
    private final float rightIncrease;
    private final int rotationMax;
    private final int rotationMin;
    private final boolean russianCursiveEnabled;
    private final int russianCursiveFrequency;
    private final int seed;
    private final boolean simplifiedChineseCursiveEnabled;
    private final int simplifiedChineseCursiveFrequency;
    private final int sizeMax;
    private final int sizeMin;
    private final int spacingMax;
    private final int spacingMin;
    private final StrokeConnections strokeConnections;
    private final boolean tibetanCursiveEnabled;
    private final int tibetanCursiveFrequency;
    private final boolean uyghurCursiveEnabled;
    private final int uyghurCursiveFrequency;
    private final int verticalMax;
    private final int verticalMin;
    private final String widthCharacters;

    public WritingEffects() {
        this(0, 0, 0, 0.0f, 0.0f, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, null, 0.0f, 0.0f, 0, false, 0, false, 0, null, false, 0, false, 0, false, 0, false, 0, false, 0, null, null, -1, 31, null);
    }

    public static /* synthetic */ WritingEffects copy$default(WritingEffects writingEffects, int i, int i2, int i3, float f, float f2, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, String str, float f3, float f4, int i15, boolean z, int i16, boolean z2, int i17, ChineseCursiveConnectionStyle chineseCursiveConnectionStyle, boolean z3, int i18, boolean z4, int i19, boolean z5, int i20, boolean z6, int i21, boolean z7, int i22, TextGlyphPathMode textGlyphPathMode, StrokeConnections strokeConnections, int i23, int i24, Object obj) {
        StrokeConnections strokeConnections2;
        TextGlyphPathMode textGlyphPathMode2;
        int i25 = (i23 & 1) != 0 ? writingEffects.seed : i;
        int i26 = (i23 & 2) != 0 ? writingEffects.baseline : i2;
        int i27 = (i23 & 4) != 0 ? writingEffects.jitter : i3;
        float f5 = (i23 & 8) != 0 ? writingEffects.lineStart : f;
        float f6 = (i23 & 16) != 0 ? writingEffects.lineEnd : f2;
        int i28 = (i23 & 32) != 0 ? writingEffects.sizeMin : i4;
        int i29 = (i23 & 64) != 0 ? writingEffects.sizeMax : i5;
        int i30 = (i23 & 128) != 0 ? writingEffects.spacingMin : i6;
        int i31 = (i23 & 256) != 0 ? writingEffects.spacingMax : i7;
        int i32 = (i23 & 512) != 0 ? writingEffects.horizontalMin : i8;
        int i33 = (i23 & 1024) != 0 ? writingEffects.horizontalMax : i9;
        int i34 = (i23 & 2048) != 0 ? writingEffects.verticalMin : i10;
        int i35 = (i23 & 4096) != 0 ? writingEffects.verticalMax : i11;
        int i36 = (i23 & 8192) != 0 ? writingEffects.rotationMin : i12;
        int i37 = i25;
        int i38 = (i23 & 16384) != 0 ? writingEffects.rotationMax : i13;
        int i39 = (i23 & 32768) != 0 ? writingEffects.naturalness : i14;
        String str2 = (i23 & 65536) != 0 ? writingEffects.widthCharacters : str;
        float f7 = (i23 & 131072) != 0 ? writingEffects.leftIncrease : f3;
        float f8 = (i23 & 262144) != 0 ? writingEffects.rightIncrease : f4;
        int i40 = (i23 & 524288) != 0 ? writingEffects.fontSeed : i15;
        boolean z8 = (i23 & 1048576) != 0 ? writingEffects.englishCursiveEnabled : z;
        int i41 = (i23 & 2097152) != 0 ? writingEffects.englishCursiveFrequency : i16;
        boolean z9 = (i23 & 4194304) != 0 ? writingEffects.simplifiedChineseCursiveEnabled : z2;
        int i42 = (i23 & 8388608) != 0 ? writingEffects.simplifiedChineseCursiveFrequency : i17;
        ChineseCursiveConnectionStyle chineseCursiveConnectionStyle2 = (i23 & 16777216) != 0 ? writingEffects.chineseCursiveStyle : chineseCursiveConnectionStyle;
        boolean z10 = (i23 & FileWorkbenchStore.MAX_BYTES) != 0 ? writingEffects.japaneseCursiveEnabled : z3;
        int i43 = (i23 & AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL) != 0 ? writingEffects.japaneseCursiveFrequency : i18;
        boolean z11 = (i23 & 134217728) != 0 ? writingEffects.koreanCursiveEnabled : z4;
        int i44 = (i23 & 268435456) != 0 ? writingEffects.koreanCursiveFrequency : i19;
        boolean z12 = (i23 & 536870912) != 0 ? writingEffects.russianCursiveEnabled : z5;
        int i45 = (i23 & 1073741824) != 0 ? writingEffects.russianCursiveFrequency : i20;
        boolean z13 = (i23 & Integer.MIN_VALUE) != 0 ? writingEffects.tibetanCursiveEnabled : z6;
        int i46 = (i24 & 1) != 0 ? writingEffects.tibetanCursiveFrequency : i21;
        boolean z14 = (i24 & 2) != 0 ? writingEffects.uyghurCursiveEnabled : z7;
        int i47 = (i24 & 4) != 0 ? writingEffects.uyghurCursiveFrequency : i22;
        TextGlyphPathMode textGlyphPathMode3 = (i24 & 8) != 0 ? writingEffects.pathMode : textGlyphPathMode;
        if ((i24 & 16) != 0) {
            textGlyphPathMode2 = textGlyphPathMode3;
            strokeConnections2 = writingEffects.strokeConnections;
        } else {
            strokeConnections2 = strokeConnections;
            textGlyphPathMode2 = textGlyphPathMode3;
        }
        return writingEffects.copy(i37, i26, i27, f5, f6, i28, i29, i30, i31, i32, i33, i34, i35, i36, i38, i39, str2, f7, f8, i40, z8, i41, z9, i42, chineseCursiveConnectionStyle2, z10, i43, z11, i44, z12, i45, z13, i46, z14, i47, textGlyphPathMode2, strokeConnections2);
    }

    private final int mix(int input) {
        int i = ((input >>> 16) ^ input) * 2146121005;
        int i2 = (i ^ (i >>> 15)) * (-2073254261);
        return i2 ^ (i2 >>> 16);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getSeed() {
        return this.seed;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final int getHorizontalMin() {
        return this.horizontalMin;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final int getHorizontalMax() {
        return this.horizontalMax;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final int getVerticalMin() {
        return this.verticalMin;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final int getVerticalMax() {
        return this.verticalMax;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final int getRotationMin() {
        return this.rotationMin;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final int getRotationMax() {
        return this.rotationMax;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final int getNaturalness() {
        return this.naturalness;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getWidthCharacters() {
        return this.widthCharacters;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final float getLeftIncrease() {
        return this.leftIncrease;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final float getRightIncrease() {
        return this.rightIncrease;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getBaseline() {
        return this.baseline;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final int getFontSeed() {
        return this.fontSeed;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final boolean getEnglishCursiveEnabled() {
        return this.englishCursiveEnabled;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final int getEnglishCursiveFrequency() {
        return this.englishCursiveFrequency;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final boolean getSimplifiedChineseCursiveEnabled() {
        return this.simplifiedChineseCursiveEnabled;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final int getSimplifiedChineseCursiveFrequency() {
        return this.simplifiedChineseCursiveFrequency;
    }

    /* JADX INFO: renamed from: component25, reason: from getter */
    public final ChineseCursiveConnectionStyle getChineseCursiveStyle() {
        return this.chineseCursiveStyle;
    }

    /* JADX INFO: renamed from: component26, reason: from getter */
    public final boolean getJapaneseCursiveEnabled() {
        return this.japaneseCursiveEnabled;
    }

    /* JADX INFO: renamed from: component27, reason: from getter */
    public final int getJapaneseCursiveFrequency() {
        return this.japaneseCursiveFrequency;
    }

    /* JADX INFO: renamed from: component28, reason: from getter */
    public final boolean getKoreanCursiveEnabled() {
        return this.koreanCursiveEnabled;
    }

    /* JADX INFO: renamed from: component29, reason: from getter */
    public final int getKoreanCursiveFrequency() {
        return this.koreanCursiveFrequency;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getJitter() {
        return this.jitter;
    }

    /* JADX INFO: renamed from: component30, reason: from getter */
    public final boolean getRussianCursiveEnabled() {
        return this.russianCursiveEnabled;
    }

    /* JADX INFO: renamed from: component31, reason: from getter */
    public final int getRussianCursiveFrequency() {
        return this.russianCursiveFrequency;
    }

    /* JADX INFO: renamed from: component32, reason: from getter */
    public final boolean getTibetanCursiveEnabled() {
        return this.tibetanCursiveEnabled;
    }

    /* JADX INFO: renamed from: component33, reason: from getter */
    public final int getTibetanCursiveFrequency() {
        return this.tibetanCursiveFrequency;
    }

    /* JADX INFO: renamed from: component34, reason: from getter */
    public final boolean getUyghurCursiveEnabled() {
        return this.uyghurCursiveEnabled;
    }

    /* JADX INFO: renamed from: component35, reason: from getter */
    public final int getUyghurCursiveFrequency() {
        return this.uyghurCursiveFrequency;
    }

    /* JADX INFO: renamed from: component36, reason: from getter */
    public final TextGlyphPathMode getPathMode() {
        return this.pathMode;
    }

    /* JADX INFO: renamed from: component37, reason: from getter */
    public final StrokeConnections getStrokeConnections() {
        return this.strokeConnections;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final float getLineStart() {
        return this.lineStart;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final float getLineEnd() {
        return this.lineEnd;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getSizeMin() {
        return this.sizeMin;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getSizeMax() {
        return this.sizeMax;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getSpacingMin() {
        return this.spacingMin;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final int getSpacingMax() {
        return this.spacingMax;
    }

    public final WritingEffects copy(int seed, int baseline, int jitter, float lineStart, float lineEnd, int sizeMin, int sizeMax, int spacingMin, int spacingMax, int horizontalMin, int horizontalMax, int verticalMin, int verticalMax, int rotationMin, int rotationMax, int naturalness, String widthCharacters, float leftIncrease, float rightIncrease, int fontSeed, boolean englishCursiveEnabled, int englishCursiveFrequency, boolean simplifiedChineseCursiveEnabled, int simplifiedChineseCursiveFrequency, ChineseCursiveConnectionStyle chineseCursiveStyle, boolean japaneseCursiveEnabled, int japaneseCursiveFrequency, boolean koreanCursiveEnabled, int koreanCursiveFrequency, boolean russianCursiveEnabled, int russianCursiveFrequency, boolean tibetanCursiveEnabled, int tibetanCursiveFrequency, boolean uyghurCursiveEnabled, int uyghurCursiveFrequency, TextGlyphPathMode pathMode, StrokeConnections strokeConnections) {
        Intrinsics.checkNotNullParameter(widthCharacters, "widthCharacters");
        Intrinsics.checkNotNullParameter(chineseCursiveStyle, "chineseCursiveStyle");
        Intrinsics.checkNotNullParameter(pathMode, "pathMode");
        Intrinsics.checkNotNullParameter(strokeConnections, "strokeConnections");
        return new WritingEffects(seed, baseline, jitter, lineStart, lineEnd, sizeMin, sizeMax, spacingMin, spacingMax, horizontalMin, horizontalMax, verticalMin, verticalMax, rotationMin, rotationMax, naturalness, widthCharacters, leftIncrease, rightIncrease, fontSeed, englishCursiveEnabled, englishCursiveFrequency, simplifiedChineseCursiveEnabled, simplifiedChineseCursiveFrequency, chineseCursiveStyle, japaneseCursiveEnabled, japaneseCursiveFrequency, koreanCursiveEnabled, koreanCursiveFrequency, russianCursiveEnabled, russianCursiveFrequency, tibetanCursiveEnabled, tibetanCursiveFrequency, uyghurCursiveEnabled, uyghurCursiveFrequency, pathMode, strokeConnections);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WritingEffects)) {
            return false;
        }
        WritingEffects writingEffects = (WritingEffects) other;
        return this.seed == writingEffects.seed && this.baseline == writingEffects.baseline && this.jitter == writingEffects.jitter && Float.compare(this.lineStart, writingEffects.lineStart) == 0 && Float.compare(this.lineEnd, writingEffects.lineEnd) == 0 && this.sizeMin == writingEffects.sizeMin && this.sizeMax == writingEffects.sizeMax && this.spacingMin == writingEffects.spacingMin && this.spacingMax == writingEffects.spacingMax && this.horizontalMin == writingEffects.horizontalMin && this.horizontalMax == writingEffects.horizontalMax && this.verticalMin == writingEffects.verticalMin && this.verticalMax == writingEffects.verticalMax && this.rotationMin == writingEffects.rotationMin && this.rotationMax == writingEffects.rotationMax && this.naturalness == writingEffects.naturalness && Intrinsics.areEqual(this.widthCharacters, writingEffects.widthCharacters) && Float.compare(this.leftIncrease, writingEffects.leftIncrease) == 0 && Float.compare(this.rightIncrease, writingEffects.rightIncrease) == 0 && this.fontSeed == writingEffects.fontSeed && this.englishCursiveEnabled == writingEffects.englishCursiveEnabled && this.englishCursiveFrequency == writingEffects.englishCursiveFrequency && this.simplifiedChineseCursiveEnabled == writingEffects.simplifiedChineseCursiveEnabled && this.simplifiedChineseCursiveFrequency == writingEffects.simplifiedChineseCursiveFrequency && this.chineseCursiveStyle == writingEffects.chineseCursiveStyle && this.japaneseCursiveEnabled == writingEffects.japaneseCursiveEnabled && this.japaneseCursiveFrequency == writingEffects.japaneseCursiveFrequency && this.koreanCursiveEnabled == writingEffects.koreanCursiveEnabled && this.koreanCursiveFrequency == writingEffects.koreanCursiveFrequency && this.russianCursiveEnabled == writingEffects.russianCursiveEnabled && this.russianCursiveFrequency == writingEffects.russianCursiveFrequency && this.tibetanCursiveEnabled == writingEffects.tibetanCursiveEnabled && this.tibetanCursiveFrequency == writingEffects.tibetanCursiveFrequency && this.uyghurCursiveEnabled == writingEffects.uyghurCursiveEnabled && this.uyghurCursiveFrequency == writingEffects.uyghurCursiveFrequency && this.pathMode == writingEffects.pathMode && Intrinsics.areEqual(this.strokeConnections, writingEffects.strokeConnections);
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((Integer.hashCode(this.seed) * 31) + Integer.hashCode(this.baseline)) * 31) + Integer.hashCode(this.jitter)) * 31) + Float.hashCode(this.lineStart)) * 31) + Float.hashCode(this.lineEnd)) * 31) + Integer.hashCode(this.sizeMin)) * 31) + Integer.hashCode(this.sizeMax)) * 31) + Integer.hashCode(this.spacingMin)) * 31) + Integer.hashCode(this.spacingMax)) * 31) + Integer.hashCode(this.horizontalMin)) * 31) + Integer.hashCode(this.horizontalMax)) * 31) + Integer.hashCode(this.verticalMin)) * 31) + Integer.hashCode(this.verticalMax)) * 31) + Integer.hashCode(this.rotationMin)) * 31) + Integer.hashCode(this.rotationMax)) * 31) + Integer.hashCode(this.naturalness)) * 31) + this.widthCharacters.hashCode()) * 31) + Float.hashCode(this.leftIncrease)) * 31) + Float.hashCode(this.rightIncrease)) * 31) + Integer.hashCode(this.fontSeed)) * 31) + Boolean.hashCode(this.englishCursiveEnabled)) * 31) + Integer.hashCode(this.englishCursiveFrequency)) * 31) + Boolean.hashCode(this.simplifiedChineseCursiveEnabled)) * 31) + Integer.hashCode(this.simplifiedChineseCursiveFrequency)) * 31) + this.chineseCursiveStyle.hashCode()) * 31) + Boolean.hashCode(this.japaneseCursiveEnabled)) * 31) + Integer.hashCode(this.japaneseCursiveFrequency)) * 31) + Boolean.hashCode(this.koreanCursiveEnabled)) * 31) + Integer.hashCode(this.koreanCursiveFrequency)) * 31) + Boolean.hashCode(this.russianCursiveEnabled)) * 31) + Integer.hashCode(this.russianCursiveFrequency)) * 31) + Boolean.hashCode(this.tibetanCursiveEnabled)) * 31) + Integer.hashCode(this.tibetanCursiveFrequency)) * 31) + Boolean.hashCode(this.uyghurCursiveEnabled)) * 31) + Integer.hashCode(this.uyghurCursiveFrequency)) * 31) + this.pathMode.hashCode()) * 31) + this.strokeConnections.hashCode();
    }

    public String toString() {
        return "WritingEffects(seed=" + this.seed + ", baseline=" + this.baseline + ", jitter=" + this.jitter + ", lineStart=" + this.lineStart + ", lineEnd=" + this.lineEnd + ", sizeMin=" + this.sizeMin + ", sizeMax=" + this.sizeMax + ", spacingMin=" + this.spacingMin + ", spacingMax=" + this.spacingMax + ", horizontalMin=" + this.horizontalMin + ", horizontalMax=" + this.horizontalMax + ", verticalMin=" + this.verticalMin + ", verticalMax=" + this.verticalMax + ", rotationMin=" + this.rotationMin + ", rotationMax=" + this.rotationMax + ", naturalness=" + this.naturalness + ", widthCharacters=" + this.widthCharacters + ", leftIncrease=" + this.leftIncrease + ", rightIncrease=" + this.rightIncrease + ", fontSeed=" + this.fontSeed + ", englishCursiveEnabled=" + this.englishCursiveEnabled + ", englishCursiveFrequency=" + this.englishCursiveFrequency + ", simplifiedChineseCursiveEnabled=" + this.simplifiedChineseCursiveEnabled + ", simplifiedChineseCursiveFrequency=" + this.simplifiedChineseCursiveFrequency + ", chineseCursiveStyle=" + this.chineseCursiveStyle + ", japaneseCursiveEnabled=" + this.japaneseCursiveEnabled + ", japaneseCursiveFrequency=" + this.japaneseCursiveFrequency + ", koreanCursiveEnabled=" + this.koreanCursiveEnabled + ", koreanCursiveFrequency=" + this.koreanCursiveFrequency + ", russianCursiveEnabled=" + this.russianCursiveEnabled + ", russianCursiveFrequency=" + this.russianCursiveFrequency + ", tibetanCursiveEnabled=" + this.tibetanCursiveEnabled + ", tibetanCursiveFrequency=" + this.tibetanCursiveFrequency + ", uyghurCursiveEnabled=" + this.uyghurCursiveEnabled + ", uyghurCursiveFrequency=" + this.uyghurCursiveFrequency + ", pathMode=" + this.pathMode + ", strokeConnections=" + this.strokeConnections + ")";
    }

    public WritingEffects(int i, int i2, int i3, float f, float f2, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, String widthCharacters, float f3, float f4, int i15, boolean z, int i16, boolean z2, int i17, ChineseCursiveConnectionStyle chineseCursiveStyle, boolean z3, int i18, boolean z4, int i19, boolean z5, int i20, boolean z6, int i21, boolean z7, int i22, TextGlyphPathMode pathMode, StrokeConnections strokeConnections) {
        Intrinsics.checkNotNullParameter(widthCharacters, "widthCharacters");
        Intrinsics.checkNotNullParameter(chineseCursiveStyle, "chineseCursiveStyle");
        Intrinsics.checkNotNullParameter(pathMode, "pathMode");
        Intrinsics.checkNotNullParameter(strokeConnections, "strokeConnections");
        this.seed = i;
        this.baseline = i2;
        this.jitter = i3;
        this.lineStart = f;
        this.lineEnd = f2;
        this.sizeMin = i4;
        this.sizeMax = i5;
        this.spacingMin = i6;
        this.spacingMax = i7;
        this.horizontalMin = i8;
        this.horizontalMax = i9;
        this.verticalMin = i10;
        this.verticalMax = i11;
        this.rotationMin = i12;
        this.rotationMax = i13;
        this.naturalness = i14;
        this.widthCharacters = widthCharacters;
        this.leftIncrease = f3;
        this.rightIncrease = f4;
        this.fontSeed = i15;
        this.englishCursiveEnabled = z;
        this.englishCursiveFrequency = i16;
        this.simplifiedChineseCursiveEnabled = z2;
        this.simplifiedChineseCursiveFrequency = i17;
        this.chineseCursiveStyle = chineseCursiveStyle;
        this.japaneseCursiveEnabled = z3;
        this.japaneseCursiveFrequency = i18;
        this.koreanCursiveEnabled = z4;
        this.koreanCursiveFrequency = i19;
        this.russianCursiveEnabled = z5;
        this.russianCursiveFrequency = i20;
        this.tibetanCursiveEnabled = z6;
        this.tibetanCursiveFrequency = i21;
        this.uyghurCursiveEnabled = z7;
        this.uyghurCursiveFrequency = i22;
        this.pathMode = pathMode;
        this.strokeConnections = strokeConnections;
    }

    public final int getSeed() {
        return this.seed;
    }

    public final int getBaseline() {
        return this.baseline;
    }

    public final int getJitter() {
        return this.jitter;
    }

    public final float getLineStart() {
        return this.lineStart;
    }

    public final float getLineEnd() {
        return this.lineEnd;
    }

    public final int getSizeMax() {
        return this.sizeMax;
    }

    public final int getSizeMin() {
        return this.sizeMin;
    }

    public final int getSpacingMax() {
        return this.spacingMax;
    }

    public final int getSpacingMin() {
        return this.spacingMin;
    }

    public final int getHorizontalMax() {
        return this.horizontalMax;
    }

    public final int getHorizontalMin() {
        return this.horizontalMin;
    }

    public final int getVerticalMax() {
        return this.verticalMax;
    }

    public final int getVerticalMin() {
        return this.verticalMin;
    }

    public final int getRotationMax() {
        return this.rotationMax;
    }

    public final int getRotationMin() {
        return this.rotationMin;
    }

    public final int getNaturalness() {
        return this.naturalness;
    }

    public /* synthetic */ WritingEffects(int i, int i2, int i3, float f, float f2, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, String str, float f3, float f4, int i15, boolean z, int i16, boolean z2, int i17, ChineseCursiveConnectionStyle chineseCursiveConnectionStyle, boolean z3, int i18, boolean z4, int i19, boolean z5, int i20, boolean z6, int i21, boolean z7, int i22, TextGlyphPathMode textGlyphPathMode, StrokeConnections strokeConnections, int i23, int i24, DefaultConstructorMarker defaultConstructorMarker) {
        this((i23 & 1) != 0 ? 20260910 : i, (i23 & 2) != 0 ? 100 : i2, (i23 & 4) != 0 ? 0 : i3, (i23 & 8) != 0 ? 0.0f : f, (i23 & 16) != 0 ? 0.0f : f2, (i23 & 32) != 0 ? 100 : i4, (i23 & 64) != 0 ? 100 : i5, (i23 & 128) != 0 ? 100 : i6, (i23 & 256) != 0 ? 100 : i7, (i23 & 512) != 0 ? 100 : i8, (i23 & 1024) != 0 ? 100 : i9, (i23 & 2048) != 0 ? 100 : i10, (i23 & 4096) != 0 ? 100 : i11, (i23 & 8192) != 0 ? 0 : i12, (i23 & 16384) != 0 ? 0 : i13, (i23 & 32768) != 0 ? 0 : i14, (i23 & 65536) != 0 ? ", . 。" : str, (i23 & 131072) != 0 ? 0.0f : f3, (i23 & 262144) != 0 ? 0.0f : f4, (i23 & 524288) != 0 ? 20260910 : i15, (i23 & 1048576) != 0 ? false : z, (i23 & 2097152) != 0 ? 70 : i16, (i23 & 4194304) != 0 ? false : z2, (i23 & 8388608) != 0 ? 70 : i17, (i23 & 16777216) != 0 ? ChineseCursiveConnectionStyle.ShortLink : chineseCursiveConnectionStyle, (i23 & FileWorkbenchStore.MAX_BYTES) != 0 ? false : z3, (i23 & AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL) != 0 ? 70 : i18, (i23 & 134217728) != 0 ? false : z4, (i23 & 268435456) != 0 ? 70 : i19, (i23 & 536870912) != 0 ? false : z5, (i23 & 1073741824) != 0 ? 70 : i20, (i23 & Integer.MIN_VALUE) != 0 ? false : z6, (i24 & 1) != 0 ? 70 : i21, (i24 & 2) != 0 ? false : z7, (i24 & 4) == 0 ? i22 : 70, (i24 & 8) != 0 ? TextGlyphPathMode.Auto : textGlyphPathMode, (i24 & 16) != 0 ? new StrokeConnections(false, 0, null, 7, null) : strokeConnections);
    }

    public final String getWidthCharacters() {
        return this.widthCharacters;
    }

    public final float getLeftIncrease() {
        return this.leftIncrease;
    }

    public final float getRightIncrease() {
        return this.rightIncrease;
    }

    public final int getFontSeed() {
        return this.fontSeed;
    }

    public final boolean getEnglishCursiveEnabled() {
        return this.englishCursiveEnabled;
    }

    public final int getEnglishCursiveFrequency() {
        return this.englishCursiveFrequency;
    }

    public final boolean getSimplifiedChineseCursiveEnabled() {
        return this.simplifiedChineseCursiveEnabled;
    }

    public final int getSimplifiedChineseCursiveFrequency() {
        return this.simplifiedChineseCursiveFrequency;
    }

    public final ChineseCursiveConnectionStyle getChineseCursiveStyle() {
        return this.chineseCursiveStyle;
    }

    public final boolean getJapaneseCursiveEnabled() {
        return this.japaneseCursiveEnabled;
    }

    public final int getJapaneseCursiveFrequency() {
        return this.japaneseCursiveFrequency;
    }

    public final boolean getKoreanCursiveEnabled() {
        return this.koreanCursiveEnabled;
    }

    public final int getKoreanCursiveFrequency() {
        return this.koreanCursiveFrequency;
    }

    public final boolean getRussianCursiveEnabled() {
        return this.russianCursiveEnabled;
    }

    public final int getRussianCursiveFrequency() {
        return this.russianCursiveFrequency;
    }

    public final boolean getTibetanCursiveEnabled() {
        return this.tibetanCursiveEnabled;
    }

    public final int getTibetanCursiveFrequency() {
        return this.tibetanCursiveFrequency;
    }

    public final boolean getUyghurCursiveEnabled() {
        return this.uyghurCursiveEnabled;
    }

    public final int getUyghurCursiveFrequency() {
        return this.uyghurCursiveFrequency;
    }

    public final TextGlyphPathMode getPathMode() {
        return this.pathMode;
    }

    public final StrokeConnections getStrokeConnections() {
        return this.strokeConnections;
    }

    public static /* synthetic */ int effectSeed$default(WritingEffects writingEffects, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        return writingEffects.effectSeed(i);
    }

    public final int effectSeed(int scope) {
        return mix((scope * (-2048144789)) ^ (this.seed ^ (-1525552717))) & Integer.MAX_VALUE;
    }

    public static /* synthetic */ float lineSpacing$default(WritingEffects writingEffects, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        return writingEffects.lineSpacing(i, z);
    }

    public final float lineSpacing(int index, boolean end) {
        float f = end ? this.lineEnd : this.lineStart;
        if (f <= 0.0f) {
            return 0.0f;
        }
        return (float) (((((long) mix((RangesKt.coerceAtLeast(index, 0) * (-2048144789)) ^ ((end ? -1209970334 : 608135816) ^ this.seed))) & BodyPartID.bodyIdMax) / 4.294967295E9d) * ((double) f));
    }
}
