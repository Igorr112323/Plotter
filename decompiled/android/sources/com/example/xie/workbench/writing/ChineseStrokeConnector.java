package com.example.xie.workbench.writing;

import com.tom_roush.fontbox.ttf.OpenTypeScript;
import com.tom_roush.pdfbox.contentstream.operator.OperatorName;
import com.tom_roush.pdfbox.pdmodel.common.PDPageLabelRange;
import com.tom_roush.pdfbox.pdmodel.interactive.action.PDWindowsLaunchParams;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.SetsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: ChineseStrokeConnector.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\f\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0018\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\"\bÁ\u0002\u0018\u00002\u00020\u0001:\u0002[\\B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JB\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011JD\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u0011H\u0002J.\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\u0018\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u000bH\u0002J(\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u001f\u001a\u00020\u0011H\u0002J \u0010 \u001a\u00020\u00112\u0006\u0010!\u001a\u00020\u001a2\u0006\u0010\"\u001a\u00020\u001a2\u0006\u0010\u0014\u001a\u00020\u000bH\u0002J \u0010#\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u000bH\u0002J\u0010\u0010$\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u001aH\u0002J\u0018\u0010%\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u001a2\u0006\u0010\u0014\u001a\u00020\u000bH\u0002J\u0010\u0010&\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u001aH\u0002J6\u0010'\u001a\u00020(2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00052\u0006\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u000b2\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020*H\u0002JK\u0010,\u001a\u00020(2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00052\u0006\u0010\u001e\u001a\u00020\u000b2\u0006\u0010-\u001a\u00020\u000b2\u0006\u0010.\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u000b2\u000e\u0010/\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010100H\u0002¢\u0006\u0002\u00102JJ\u00103\u001a\u0004\u0018\u0001012\u0006\u0010!\u001a\u00020\u001a2\u0006\u0010\"\u001a\u00020\u001a2\u0006\u00104\u001a\u00020\u00112\u0006\u00105\u001a\u00020\u00112\u0006\u0010)\u001a\u00020\u00112\u0006\u0010+\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\u0010\u0010\u001e\u001a\u00020\u000b2\u0006\u00106\u001a\u000201H\u0002J\u0010\u00107\u001a\u00020\u00112\u0006\u00106\u001a\u000201H\u0002JY\u00108\u001a\n\u0012\u0004\u0012\u000209\u0018\u00010\u00052\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00052\u0006\u0010:\u001a\u00020\u000f2\u0006\u00106\u001a\u0002012\u0006\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00020;2\u0014\u0010<\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u000209\u0018\u00010\u000500H\u0002¢\u0006\u0002\u0010=J(\u0010>\u001a\u0004\u0018\u0001092\f\u00106\u001a\b\u0012\u0004\u0012\u0002090\u00052\u0006\u0010?\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u000bH\u0002J6\u0010@\u001a\b\u0012\u0004\u0012\u0002090\u00052\u0006\u0010!\u001a\u0002092\u0006\u0010A\u001a\u0002092\u0006\u0010B\u001a\u0002092\u0006\u0010\"\u001a\u0002092\u0006\u0010C\u001a\u00020\u000fH\u0002J@\u0010D\u001a\n\u0012\u0004\u0012\u000209\u0018\u00010\u00052\u0006\u0010!\u001a\u00020\u001a2\u0006\u0010\"\u001a\u00020\u001a2\u0006\u00106\u001a\u0002012\u0006\u0010\u0014\u001a\u00020\u000b2\u0006\u0010E\u001a\u00020;2\u0006\u0010F\u001a\u00020\u000bH\u0002J8\u0010G\u001a\n\u0012\u0004\u0012\u000209\u0018\u00010\u00052\u0006\u0010!\u001a\u00020\u001a2\u0006\u0010\"\u001a\u00020\u001a2\u0006\u00106\u001a\u0002012\u0006\u0010\u0014\u001a\u00020\u000b2\u0006\u0010E\u001a\u00020;H\u0002J\u0016\u0010H\u001a\u00020\u000b2\f\u00106\u001a\b\u0012\u0004\u0012\u0002090\u0005H\u0002J&\u0010I\u001a\u00020\u00112\f\u00106\u001a\b\u0012\u0004\u0012\u0002090\u00052\u0006\u0010\"\u001a\u00020;2\u0006\u0010J\u001a\u00020\u000bH\u0002J\u0016\u0010K\u001a\u00020\u00112\f\u00106\u001a\b\u0012\u0004\u0012\u0002090\u0005H\u0002JW\u0010L\u001a\u00020\u00112\f\u0010M\u001a\b\u0012\u0004\u0012\u0002090\u00052\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00052\u0006\u0010N\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000b2\u0014\u0010<\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u000209\u0018\u00010\u0005002\u0006\u0010O\u001a\u00020\u0011H\u0002¢\u0006\u0002\u0010PJ$\u0010Q\u001a\b\u0012\u0004\u0012\u0002090\u00052\f\u00106\u001a\b\u0012\u0004\u0012\u0002090\u00052\u0006\u0010R\u001a\u00020\u000bH\u0002J.\u0010S\u001a\u00020\u00112\f\u00106\u001a\b\u0012\u0004\u0012\u0002090\u00052\u0006\u0010!\u001a\u0002092\u0006\u0010\"\u001a\u0002092\u0006\u0010T\u001a\u00020\u000bH\u0002J \u0010U\u001a\u00020\u000b2\u0006\u0010!\u001a\u0002092\u0006\u0010\"\u001a\u0002092\u0006\u0010V\u001a\u000209H\u0002J(\u0010W\u001a\u00020\u000b2\u0006\u0010!\u001a\u0002092\u0006\u0010\"\u001a\u0002092\u0006\u0010V\u001a\u0002092\u0006\u0010X\u001a\u000209H\u0002J \u0010Y\u001a\u00020\u000b2\u0006\u00106\u001a\u0002092\u0006\u0010!\u001a\u0002092\u0006\u0010\"\u001a\u000209H\u0002J\u0018\u0010Z\u001a\u00020\u000b2\u0006\u0010!\u001a\u0002092\u0006\u0010\"\u001a\u000209H\u0002¨\u0006]"}, m444d2 = {"Lcom/example/xie/workbench/writing/ChineseStrokeConnector;", "", "<init>", "()V", "apply", "", "Lcom/example/xie/workbench/writing/PenStroke;", "source", "character", "", "sizeMm", "", "e", "Lcom/example/xie/workbench/writing/WritingEffects;", "salt", "", "allowWaterReorder", "", "core", "char", "size", "waterOnly", "orderWater", OperatorName.CLOSE_AND_STROKE, "Lcom/example/xie/workbench/writing/StrokeConnections;", "describe", "Lcom/example/xie/workbench/writing/ChineseStrokeConnector$Info;", "stroke", "water", OperatorName.MOVE_TO, "limit", "last", "descends", PDPageLabelRange.STYLE_LETTERS_LOWER, OperatorName.CLOSE_FILL_NON_ZERO_AND_STROKE, "inside", "dot", "downward", "center", "radicals", "", "person", "", "wood", "components", "minY", "maxY", "pairs", "", "Lcom/example/xie/workbench/writing/StrokeConnectionRule;", "(Ljava/util/List;FFFF[Lcom/example/xie/workbench/writing/StrokeConnectionRule;)V", "classify", "three", "two", "p", "newScheme", "findBridge", "Lcom/example/xie/workbench/writing/PenPoint;", OperatorName.SET_FLATNESS, "Lcom/example/xie/workbench/writing/InkBounds;", "accepted", "(Ljava/util/List;ILcom/example/xie/workbench/writing/StrokeConnectionRule;FLcom/example/xie/workbench/writing/InkBounds;[Ljava/util/List;)Ljava/util/List;", "tangent", "end", "cubic", "c1", "c2", "steps", "makeBridge", "bounds", "scale", "returnCurve", "length", "bounded", "pad", "smooth", "clear", "bridge", "pair", "junctions", "(Ljava/util/List;Ljava/util/List;IF[Ljava/util/List;Z)Z", "trim", "allowance", "touches", "clearance", "cross", OperatorName.CURVE_TO, "segmentDistance", OperatorName.SET_LINE_DASHPATTERN, "pointSegment", "distance", "Kind", "Info", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final class ChineseStrokeConnector {
    public static final int $stable = 0;
    public static final ChineseStrokeConnector INSTANCE = new ChineseStrokeConnector();

    /* JADX INFO: compiled from: ChineseStrokeConnector.kt */
    @Metadata(m443d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, m444d2 = {"Lcom/example/xie/workbench/writing/ChineseStrokeConnector$Kind;", "", "<init>", "(Ljava/lang/String;I)V", OpenTypeScript.UNKNOWN, "Dot", "Horizontal", "Vertical", "LeftFalling", "RightFalling", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    private enum Kind {
        Unknown,
        Dot,
        Horizontal,
        Vertical,
        LeftFalling,
        RightFalling;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<Kind> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: ChineseStrokeConnector.kt */
    @Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[StrokeConnectionRule.values().length];
            try {
                iArr[StrokeConnectionRule.Other.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[StrokeConnectionRule.HorizontalToVertical.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[StrokeConnectionRule.HorizontalToHorizontal.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[StrokeConnectionRule.DotToHorizontal.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[StrokeConnectionRule.DoublePerson.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[StrokeConnectionRule.Wood.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[StrokeConnectionRule.FourDotBottom.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[StrokeConnectionRule.HeartBottom.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[StrokeConnectionRule.Grass.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[StrokeConnectionRule.Silk.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private ChineseStrokeConnector() {
    }

    /* JADX INFO: compiled from: ChineseStrokeConnector.kt */
    @Metadata(m443d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\bE\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B¹\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\f\u001a\u00020\u0007\u0012\b\b\u0002\u0010\r\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0017\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\t\u0010G\u001a\u00020\u0003HÆ\u0003J\t\u0010H\u001a\u00020\u0005HÆ\u0003J\t\u0010I\u001a\u00020\u0007HÆ\u0003J\t\u0010J\u001a\u00020\u0007HÆ\u0003J\t\u0010K\u001a\u00020\u0007HÆ\u0003J\t\u0010L\u001a\u00020\u0007HÆ\u0003J\t\u0010M\u001a\u00020\u0007HÆ\u0003J\t\u0010N\u001a\u00020\u0007HÆ\u0003J\t\u0010O\u001a\u00020\u0007HÆ\u0003J\t\u0010P\u001a\u00020\u0007HÆ\u0003J\t\u0010Q\u001a\u00020\u0007HÆ\u0003J\t\u0010R\u001a\u00020\u0011HÆ\u0003J\t\u0010S\u001a\u00020\u0011HÆ\u0003J\t\u0010T\u001a\u00020\u0011HÆ\u0003J\t\u0010U\u001a\u00020\u0011HÆ\u0003J\t\u0010V\u001a\u00020\u0011HÆ\u0003J\t\u0010W\u001a\u00020\u0017HÆ\u0003J\t\u0010X\u001a\u00020\u0017HÆ\u0003J½\u0001\u0010Y\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\r\u001a\u00020\u00072\b\b\u0002\u0010\u000e\u001a\u00020\u00072\b\b\u0002\u0010\u000f\u001a\u00020\u00072\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u00112\b\b\u0002\u0010\u0015\u001a\u00020\u00112\b\b\u0002\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u0017HÆ\u0001J\u0013\u0010Z\u001a\u00020\u00072\b\u0010[\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\\\u001a\u00020]HÖ\u0001J\t\u0010^\u001a\u00020_HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001a\u0010\b\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\"\"\u0004\b&\u0010$R\u001a\u0010\t\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\"\"\u0004\b(\u0010$R\u001a\u0010\n\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\"\"\u0004\b*\u0010$R\u001a\u0010\u000b\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\"\"\u0004\b,\u0010$R\u001a\u0010\f\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010\"\"\u0004\b.\u0010$R\u001a\u0010\r\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\"\"\u0004\b0\u0010$R\u001a\u0010\u000e\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010\"\"\u0004\b2\u0010$R\u001a\u0010\u000f\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u0010\"\"\u0004\b4\u0010$R\u001a\u0010\u0010\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\u001a\u0010\u0012\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u00106\"\u0004\b:\u00108R\u001a\u0010\u0013\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u00106\"\u0004\b<\u00108R\u001a\u0010\u0014\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u00106\"\u0004\b>\u00108R\u001a\u0010\u0015\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b?\u00106\"\u0004\b@\u00108R\u001a\u0010\u0016\u001a\u00020\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR\u001a\u0010\u0018\u001a\u00020\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bE\u0010B\"\u0004\bF\u0010D¨\u0006`"}, m444d2 = {"Lcom/example/xie/workbench/writing/ChineseStrokeConnector$Info;", "", "stroke", "Lcom/example/xie/workbench/writing/PenStroke;", "kind", "Lcom/example/xie/workbench/writing/ChineseStrokeConnector$Kind;", PDWindowsLaunchParams.OPERATION_OPEN, "", "short", "horizontal", "vertical", "left", "rising", "hook", "folded", "heart", "minX", "", "maxX", "minY", "maxY", "length", "start", "Lcom/example/xie/workbench/writing/PenPoint;", "end", "<init>", "(Lcom/example/xie/workbench/writing/PenStroke;Lcom/example/xie/workbench/writing/ChineseStrokeConnector$Kind;ZZZZZZZZZFFFFFLcom/example/xie/workbench/writing/PenPoint;Lcom/example/xie/workbench/writing/PenPoint;)V", "getStroke", "()Lcom/example/xie/workbench/writing/PenStroke;", "getKind", "()Lcom/example/xie/workbench/writing/ChineseStrokeConnector$Kind;", "setKind", "(Lcom/example/xie/workbench/writing/ChineseStrokeConnector$Kind;)V", "getOpen", "()Z", "setOpen", "(Z)V", "getShort", "setShort", "getHorizontal", "setHorizontal", "getVertical", "setVertical", "getLeft", "setLeft", "getRising", "setRising", "getHook", "setHook", "getFolded", "setFolded", "getHeart", "setHeart", "getMinX", "()F", "setMinX", "(F)V", "getMaxX", "setMaxX", "getMinY", "setMinY", "getMaxY", "setMaxY", "getLength", "setLength", "getStart", "()Lcom/example/xie/workbench/writing/PenPoint;", "setStart", "(Lcom/example/xie/workbench/writing/PenPoint;)V", "getEnd", "setEnd", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "copy", "equals", "other", "hashCode", "", "toString", "", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    private static final /* data */ class Info {
        private PenPoint end;
        private boolean folded;
        private boolean heart;
        private boolean hook;
        private boolean horizontal;
        private Kind kind;
        private boolean left;
        private float length;
        private float maxX;
        private float maxY;
        private float minX;
        private float minY;
        private boolean open;
        private boolean rising;
        private boolean short;
        private PenPoint start;
        private final PenStroke stroke;
        private boolean vertical;

        public static /* synthetic */ Info copy$default(Info info, PenStroke penStroke, Kind kind, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, float f, float f2, float f3, float f4, float f5, PenPoint penPoint, PenPoint penPoint2, int i, Object obj) {
            PenPoint penPoint3;
            PenPoint penPoint4;
            PenStroke penStroke2 = (i & 1) != 0 ? info.stroke : penStroke;
            Kind kind2 = (i & 2) != 0 ? info.kind : kind;
            boolean z10 = (i & 4) != 0 ? info.open : z;
            boolean z11 = (i & 8) != 0 ? info.short : z2;
            boolean z12 = (i & 16) != 0 ? info.horizontal : z3;
            boolean z13 = (i & 32) != 0 ? info.vertical : z4;
            boolean z14 = (i & 64) != 0 ? info.left : z5;
            boolean z15 = (i & 128) != 0 ? info.rising : z6;
            boolean z16 = (i & 256) != 0 ? info.hook : z7;
            boolean z17 = (i & 512) != 0 ? info.folded : z8;
            boolean z18 = (i & 1024) != 0 ? info.heart : z9;
            float f6 = (i & 2048) != 0 ? info.minX : f;
            float f7 = (i & 4096) != 0 ? info.maxX : f2;
            float f8 = (i & 8192) != 0 ? info.minY : f3;
            PenStroke penStroke3 = penStroke2;
            float f9 = (i & 16384) != 0 ? info.maxY : f4;
            float f10 = (i & 32768) != 0 ? info.length : f5;
            PenPoint penPoint5 = (i & 65536) != 0 ? info.start : penPoint;
            if ((i & 131072) != 0) {
                penPoint4 = penPoint5;
                penPoint3 = info.end;
            } else {
                penPoint3 = penPoint2;
                penPoint4 = penPoint5;
            }
            return info.copy(penStroke3, kind2, z10, z11, z12, z13, z14, z15, z16, z17, z18, f6, f7, f8, f9, f10, penPoint4, penPoint3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final PenStroke getStroke() {
            return this.stroke;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final boolean getFolded() {
            return this.folded;
        }

        /* JADX INFO: renamed from: component11, reason: from getter */
        public final boolean getHeart() {
            return this.heart;
        }

        /* JADX INFO: renamed from: component12, reason: from getter */
        public final float getMinX() {
            return this.minX;
        }

        /* JADX INFO: renamed from: component13, reason: from getter */
        public final float getMaxX() {
            return this.maxX;
        }

        /* JADX INFO: renamed from: component14, reason: from getter */
        public final float getMinY() {
            return this.minY;
        }

        /* JADX INFO: renamed from: component15, reason: from getter */
        public final float getMaxY() {
            return this.maxY;
        }

        /* JADX INFO: renamed from: component16, reason: from getter */
        public final float getLength() {
            return this.length;
        }

        /* JADX INFO: renamed from: component17, reason: from getter */
        public final PenPoint getStart() {
            return this.start;
        }

        /* JADX INFO: renamed from: component18, reason: from getter */
        public final PenPoint getEnd() {
            return this.end;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Kind getKind() {
            return this.kind;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getOpen() {
            return this.open;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getShort() {
            return this.short;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final boolean getHorizontal() {
            return this.horizontal;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final boolean getVertical() {
            return this.vertical;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final boolean getLeft() {
            return this.left;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final boolean getRising() {
            return this.rising;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final boolean getHook() {
            return this.hook;
        }

        public final Info copy(PenStroke stroke, Kind kind, boolean open, boolean z, boolean horizontal, boolean vertical, boolean left, boolean rising, boolean hook, boolean folded, boolean heart, float minX, float maxX, float minY, float maxY, float length, PenPoint start, PenPoint end) {
            Intrinsics.checkNotNullParameter(stroke, "stroke");
            Intrinsics.checkNotNullParameter(kind, "kind");
            Intrinsics.checkNotNullParameter(start, "start");
            Intrinsics.checkNotNullParameter(end, "end");
            return new Info(stroke, kind, open, z, horizontal, vertical, left, rising, hook, folded, heart, minX, maxX, minY, maxY, length, start, end);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Info)) {
                return false;
            }
            Info info = (Info) other;
            return Intrinsics.areEqual(this.stroke, info.stroke) && this.kind == info.kind && this.open == info.open && this.short == info.short && this.horizontal == info.horizontal && this.vertical == info.vertical && this.left == info.left && this.rising == info.rising && this.hook == info.hook && this.folded == info.folded && this.heart == info.heart && Float.compare(this.minX, info.minX) == 0 && Float.compare(this.maxX, info.maxX) == 0 && Float.compare(this.minY, info.minY) == 0 && Float.compare(this.maxY, info.maxY) == 0 && Float.compare(this.length, info.length) == 0 && Intrinsics.areEqual(this.start, info.start) && Intrinsics.areEqual(this.end, info.end);
        }

        public int hashCode() {
            return (((((((((((((((((((((((((((((((((this.stroke.hashCode() * 31) + this.kind.hashCode()) * 31) + Boolean.hashCode(this.open)) * 31) + Boolean.hashCode(this.short)) * 31) + Boolean.hashCode(this.horizontal)) * 31) + Boolean.hashCode(this.vertical)) * 31) + Boolean.hashCode(this.left)) * 31) + Boolean.hashCode(this.rising)) * 31) + Boolean.hashCode(this.hook)) * 31) + Boolean.hashCode(this.folded)) * 31) + Boolean.hashCode(this.heart)) * 31) + Float.hashCode(this.minX)) * 31) + Float.hashCode(this.maxX)) * 31) + Float.hashCode(this.minY)) * 31) + Float.hashCode(this.maxY)) * 31) + Float.hashCode(this.length)) * 31) + this.start.hashCode()) * 31) + this.end.hashCode();
        }

        public String toString() {
            return "Info(stroke=" + this.stroke + ", kind=" + this.kind + ", open=" + this.open + ", short=" + this.short + ", horizontal=" + this.horizontal + ", vertical=" + this.vertical + ", left=" + this.left + ", rising=" + this.rising + ", hook=" + this.hook + ", folded=" + this.folded + ", heart=" + this.heart + ", minX=" + this.minX + ", maxX=" + this.maxX + ", minY=" + this.minY + ", maxY=" + this.maxY + ", length=" + this.length + ", start=" + this.start + ", end=" + this.end + ")";
        }

        public Info(PenStroke stroke, Kind kind, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, float f, float f2, float f3, float f4, float f5, PenPoint start, PenPoint end) {
            Intrinsics.checkNotNullParameter(stroke, "stroke");
            Intrinsics.checkNotNullParameter(kind, "kind");
            Intrinsics.checkNotNullParameter(start, "start");
            Intrinsics.checkNotNullParameter(end, "end");
            this.stroke = stroke;
            this.kind = kind;
            this.open = z;
            this.short = z2;
            this.horizontal = z3;
            this.vertical = z4;
            this.left = z5;
            this.rising = z6;
            this.hook = z7;
            this.folded = z8;
            this.heart = z9;
            this.minX = f;
            this.maxX = f2;
            this.minY = f3;
            this.maxY = f4;
            this.length = f5;
            this.start = start;
            this.end = end;
        }

        public /* synthetic */ Info(PenStroke penStroke, Kind kind, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, float f, float f2, float f3, float f4, float f5, PenPoint penPoint, PenPoint penPoint2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            PenPoint penPoint3;
            PenPoint penPoint4;
            Kind kind2 = (i & 2) != 0 ? Kind.Unknown : kind;
            boolean z10 = (i & 4) != 0 ? false : z;
            boolean z11 = (i & 8) != 0 ? false : z2;
            boolean z12 = (i & 16) != 0 ? false : z3;
            boolean z13 = (i & 32) != 0 ? false : z4;
            boolean z14 = (i & 64) != 0 ? false : z5;
            boolean z15 = (i & 128) != 0 ? false : z6;
            boolean z16 = (i & 256) != 0 ? false : z7;
            boolean z17 = (i & 512) != 0 ? false : z8;
            boolean z18 = (i & 1024) == 0 ? z9 : false;
            float f6 = (i & 2048) != 0 ? 0.0f : f;
            float f7 = (i & 4096) != 0 ? 0.0f : f2;
            float f8 = (i & 8192) != 0 ? 0.0f : f3;
            float f9 = (i & 16384) != 0 ? 0.0f : f4;
            float f10 = (i & 32768) != 0 ? 0.0f : f5;
            PenPoint penPoint5 = (i & 65536) != 0 ? new PenPoint(0.0f, 0.0f) : penPoint;
            if ((i & 131072) != 0) {
                penPoint4 = penPoint5;
                penPoint3 = new PenPoint(0.0f, 0.0f);
            } else {
                penPoint3 = penPoint2;
                penPoint4 = penPoint5;
            }
            this(penStroke, kind2, z10, z11, z12, z13, z14, z15, z16, z17, z18, f6, f7, f8, f9, f10, penPoint4, penPoint3);
        }

        public final Kind getKind() {
            return this.kind;
        }

        public final boolean getOpen() {
            return this.open;
        }

        public final boolean getShort() {
            return this.short;
        }

        public final PenStroke getStroke() {
            return this.stroke;
        }

        public final void setKind(Kind kind) {
            Intrinsics.checkNotNullParameter(kind, "<set-?>");
            this.kind = kind;
        }

        public final void setOpen(boolean z) {
            this.open = z;
        }

        public final void setShort(boolean z) {
            this.short = z;
        }

        public final boolean getHook() {
            return this.hook;
        }

        public final boolean getHorizontal() {
            return this.horizontal;
        }

        public final boolean getLeft() {
            return this.left;
        }

        public final boolean getRising() {
            return this.rising;
        }

        public final boolean getVertical() {
            return this.vertical;
        }

        public final void setHook(boolean z) {
            this.hook = z;
        }

        public final void setHorizontal(boolean z) {
            this.horizontal = z;
        }

        public final void setLeft(boolean z) {
            this.left = z;
        }

        public final void setRising(boolean z) {
            this.rising = z;
        }

        public final void setVertical(boolean z) {
            this.vertical = z;
        }

        public final boolean getFolded() {
            return this.folded;
        }

        public final boolean getHeart() {
            return this.heart;
        }

        public final float getMaxX() {
            return this.maxX;
        }

        public final float getMaxY() {
            return this.maxY;
        }

        public final float getMinX() {
            return this.minX;
        }

        public final float getMinY() {
            return this.minY;
        }

        public final void setFolded(boolean z) {
            this.folded = z;
        }

        public final void setHeart(boolean z) {
            this.heart = z;
        }

        public final void setMaxX(float f) {
            this.maxX = f;
        }

        public final void setMaxY(float f) {
            this.maxY = f;
        }

        public final void setMinX(float f) {
            this.minX = f;
        }

        public final void setMinY(float f) {
            this.minY = f;
        }

        public final PenPoint getEnd() {
            return this.end;
        }

        public final float getLength() {
            return this.length;
        }

        public final PenPoint getStart() {
            return this.start;
        }

        public final void setEnd(PenPoint penPoint) {
            Intrinsics.checkNotNullParameter(penPoint, "<set-?>");
            this.end = penPoint;
        }

        public final void setLength(float f) {
            this.length = f;
        }

        public final void setStart(PenPoint penPoint) {
            Intrinsics.checkNotNullParameter(penPoint, "<set-?>");
            this.start = penPoint;
        }
    }

    public final List<PenStroke> apply(List<PenStroke> source, char character, float sizeMm, WritingEffects e, int salt, boolean allowWaterReorder) {
        int size;
        char c;
        List<PenStroke> listOrderWater;
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(e, "e");
        StrokeConnections strokeConnections = e.getStrokeConnections();
        if (!strokeConnections.getEnabled() || strokeConnections.getFrequency() == 0 || 2 > (size = source.size()) || size >= 97 || !CursiveRules.INSTANCE.chinese(character) || e.getPathMode() == TextGlyphPathMode.Outline) {
            return source;
        }
        float fMax = Math.max(0.1f, sizeMm);
        if (!allowWaterReorder || (!(strokeConnections.getRules().contains(StrokeConnectionRule.ThreeDotWater) || strokeConnections.getRules().contains(StrokeConnectionRule.TwoDotWater)) || (listOrderWater = orderWater(source, fMax, strokeConnections)) == null)) {
            c = character;
        } else {
            c = character;
            List<PenStroke> listCore = INSTANCE.core(listOrderWater, c, fMax, e, salt, true);
            if (listCore.size() < listOrderWater.size()) {
                source = listCore;
            }
        }
        return core(source, c, fMax, e, salt, false);
    }

    /* JADX WARN: Code duplicated, block: B:62:0x01a9 A[EDGE_INSN: B:62:0x01a9->B:63:0x01ad BREAK  A[LOOP:3: B:57:0x0169->B:121:?]] */
    /* JADX WARN: Multi-variable type inference failed */
    private final List<PenStroke> core(List<PenStroke> source, char c, float size, WritingEffects e, int salt, boolean waterOnly) {
        InkBounds inkBoundsBounds;
        int i;
        int i2;
        ArrayList arrayList;
        ChineseStrokeConnector chineseStrokeConnector;
        StrokeConnectionRule strokeConnectionRuleClassify;
        InkBounds inkBounds;
        int i3;
        char c2;
        StrokeConnections strokeConnections = e.getStrokeConnections();
        List<PenStroke> list = source;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList2.add(INSTANCE.describe((PenStroke) it.next(), size));
        }
        ArrayList arrayList3 = arrayList2;
        int size2 = arrayList3.size();
        char c3 = 2;
        if (size2 < 2 || (inkBoundsBounds = GlyphGeometryKt.bounds(source)) == null || inkBoundsBounds.getRight() - inkBoundsBounds.getLeft() < 0.3f * size) {
            return source;
        }
        float left = inkBoundsBounds.getLeft() + ((inkBoundsBounds.getRight() - inkBoundsBounds.getLeft()) * 0.46f);
        int i4 = size2 - 1;
        boolean[] zArr = new boolean[i4];
        boolean[] zArr2 = new boolean[i4];
        int i5 = size2 - 2;
        boolean z = false;
        int i6 = 0;
        while (i6 < i5) {
            if (water(arrayList3.get(i6), left, size, z)) {
                int i7 = i6 + 1;
                c2 = c3;
                if (water(arrayList3.get(i7), left, size, z)) {
                    int i8 = i6 + 2;
                    if (water(arrayList3.get(i8), left, size, true) && descends(arrayList3.get(i6), arrayList3.get(i7), size) && descends(arrayList3.get(i7), arrayList3.get(i8), size)) {
                        zArr[i6] = true;
                        zArr[i7] = true;
                    }
                }
            } else {
                c2 = c3;
            }
            i6++;
            c3 = c2;
            z = false;
        }
        char c4 = c3;
        boolean z2 = true;
        int i9 = 0;
        while (i9 < i4) {
            if (!zArr[i9] && water(arrayList3.get(i9), left, size, false)) {
                int i10 = i9 + 1;
                if (water(arrayList3.get(i10), left, size, z2) && descends(arrayList3.get(i9), arrayList3.get(i10), size) && ((i3 = i9 + 2) >= size2 || !water(arrayList3.get(i3), left, size, true) || !descends(arrayList3.get(i10), arrayList3.get(i3), size))) {
                    zArr2[i9] = true;
                }
            }
            i9++;
            z2 = true;
        }
        boolean[] zArr3 = new boolean[i4];
        boolean[] zArr4 = new boolean[i4];
        radicals(arrayList3, left, size, zArr3, zArr4);
        boolean[] zArr5 = zArr3;
        StrokeConnectionRule[] strokeConnectionRuleArr = new StrokeConnectionRule[i4];
        if (!waterOnly) {
            Set<StrokeConnectionRule> rules = strokeConnections.getRules();
            if (!(rules instanceof Collection) || !rules.isEmpty()) {
                Iterator<T> it2 = rules.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        i = 0;
                        break;
                    }
                    StrokeConnectionRule strokeConnectionRule = (StrokeConnectionRule) it2.next();
                    StrokeConnectionRule[] strokeConnectionRuleArr2 = new StrokeConnectionRule[4];
                    i = 0;
                    strokeConnectionRuleArr2[0] = StrokeConnectionRule.FourDotBottom;
                    strokeConnectionRuleArr2[1] = StrokeConnectionRule.HeartBottom;
                    strokeConnectionRuleArr2[c4] = StrokeConnectionRule.Grass;
                    strokeConnectionRuleArr2[3] = StrokeConnectionRule.Silk;
                    if (SetsKt.setOf((Object[]) strokeConnectionRuleArr2).contains(strokeConnectionRule)) {
                        components(arrayList3, left, inkBoundsBounds.getTop(), inkBoundsBounds.getBottom(), size, strokeConnectionRuleArr);
                        break;
                    }
                }
            } else {
                i = 0;
                break;
            }
        } else {
            i = 0;
            break;
        }
        List<PenPoint>[] listArr = new List[i4];
        int i11 = i;
        while (i11 < i4) {
            if (waterOnly) {
                if (zArr[i11]) {
                    strokeConnectionRuleClassify = StrokeConnectionRule.ThreeDotWater;
                } else {
                    strokeConnectionRuleClassify = zArr2[i11] ? StrokeConnectionRule.TwoDotWater : null;
                }
                chineseStrokeConnector = this;
                arrayList = arrayList3;
                i2 = i11;
            } else {
                int i12 = i11;
                i2 = i12;
                arrayList = arrayList3;
                chineseStrokeConnector = this;
                strokeConnectionRuleClassify = chineseStrokeConnector.classify(arrayList3.get(i11), arrayList3.get(i11 + 1), zArr[i11], zArr2[i12], zArr5[i12], zArr4[i12], size, strokeConnections);
            }
            if (!waterOnly && CollectionsKt.contains(strokeConnections.getRules(), strokeConnectionRuleArr[i2])) {
                strokeConnectionRuleClassify = strokeConnectionRuleArr[i2];
            }
            if (strokeConnectionRuleClassify != null && strokeConnections.getRules().contains(strokeConnectionRuleClassify)) {
                if (strokeConnections.getFrequency() >= 100 || new DesktopRandom(e.effectSeed((salt * 397) + (c * 31) + i2)).next(100) < strokeConnections.getFrequency()) {
                    if (chineseStrokeConnector.distance(arrayList.get(i2).getEnd(), arrayList.get(i2 + 1).getStart()) <= chineseStrokeConnector.limit(strokeConnectionRuleClassify) * size) {
                        arrayList3 = arrayList;
                        inkBounds = inkBoundsBounds;
                        listArr[i2] = chineseStrokeConnector.findBridge(arrayList3, i2, strokeConnectionRuleClassify, size, inkBounds, listArr);
                    }
                }
                i11 = i2 + 1;
                inkBoundsBounds = inkBounds;
                listArr = listArr;
                zArr5 = zArr5;
            }
            arrayList3 = arrayList;
            inkBounds = inkBoundsBounds;
            i11 = i2 + 1;
            inkBoundsBounds = inkBounds;
            listArr = listArr;
            zArr5 = zArr5;
        }
        List<PenPoint>[] listArr2 = listArr;
        List<PenStroke> mutableList = CollectionsKt.toMutableList((Collection) source);
        while (-1 < i5) {
            List<PenPoint> list2 = listArr2[i5];
            if (list2 != null) {
                int i13 = i5 + 1;
                mutableList.set(i5, PenStroke.copy$default(mutableList.get(i5), CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) mutableList.get(i5).getPoints(), (Iterable) CollectionsKt.drop(list2, 1)), (Iterable) CollectionsKt.drop(mutableList.get(i13).getPoints(), 1)), null, null, mutableList.get(i5).getSvipFeatures() | mutableList.get(i13).getSvipFeatures() | 2, 6, null));
                mutableList.remove(i13);
            }
            i5--;
        }
        return mutableList;
    }

    private final List<PenStroke> orderWater(List<PenStroke> source, float size, StrokeConnections s) {
        int i;
        char c;
        int i2;
        char c2;
        List<PenStroke> listListOf;
        List<PenStroke> list = source;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(INSTANCE.describe((PenStroke) it.next(), size));
        }
        ArrayList arrayList2 = arrayList;
        InkBounds inkBoundsBounds = GlyphGeometryKt.bounds(source);
        List<PenStroke> list2 = null;
        if (inkBoundsBounds == null || inkBoundsBounds.getRight() - inkBoundsBounds.getLeft() < 0.3f * size) {
            return null;
        }
        float left = inkBoundsBounds.getLeft() + ((inkBoundsBounds.getRight() - inkBoundsBounds.getLeft()) * 0.46f);
        ArrayList arrayList3 = arrayList2;
        IntRange indices = CollectionsKt.getIndices(arrayList3);
        ArrayList arrayList4 = new ArrayList();
        Iterator<Integer> it2 = indices.iterator();
        while (true) {
            i = 0;
            if (!it2.hasNext()) {
                break;
            }
            Integer next = it2.next();
            if (INSTANCE.water((Info) arrayList2.get(next.intValue()), left, size, false)) {
                arrayList4.add(next);
            }
        }
        ArrayList arrayList5 = arrayList4;
        IntRange indices2 = CollectionsKt.getIndices(arrayList3);
        ArrayList arrayList6 = new ArrayList();
        Iterator<Integer> it3 = indices2.iterator();
        while (true) {
            c = 1;
            if (!it3.hasNext()) {
                break;
            }
            Integer next2 = it3.next();
            if (INSTANCE.water((Info) arrayList2.get(next2.intValue()), left, size, true)) {
                arrayList6.add(next2);
            }
        }
        ArrayList arrayList7 = arrayList6;
        if (arrayList7.size() > 12) {
            return null;
        }
        if (!s.getRules().contains(StrokeConnectionRule.ThreeDotWater)) {
            list2 = list2;
            i2 = i;
            c2 = c;
            listListOf = list2;
            break;
        }
        Iterator it4 = arrayList5.iterator();
        loop3: while (true) {
            if (!it4.hasNext()) {
                list2 = list2;
                i2 = i;
                c2 = c;
                listListOf = list2;
                break;
            }
            int iIntValue = ((Number) it4.next()).intValue();
            Iterator it5 = arrayList5.iterator();
            while (it5.hasNext()) {
                int iIntValue2 = ((Number) it5.next()).intValue();
                if (iIntValue2 > iIntValue) {
                    Iterator it6 = arrayList7.iterator();
                    while (it6.hasNext()) {
                        list2 = list2;
                        int iIntValue3 = ((Number) it6.next()).intValue();
                        if (iIntValue3 > iIntValue2) {
                            i2 = i;
                            c2 = c;
                            if (descends((Info) arrayList2.get(iIntValue), (Info) arrayList2.get(iIntValue2), size) && descends((Info) arrayList2.get(iIntValue2), (Info) arrayList2.get(iIntValue3), size)) {
                                Integer[] numArr = new Integer[3];
                                numArr[i2] = Integer.valueOf(iIntValue);
                                numArr[c2] = Integer.valueOf(iIntValue2);
                                numArr[2] = Integer.valueOf(iIntValue3);
                                listListOf = CollectionsKt.listOf((Object[]) numArr);
                                break loop3;
                            }
                            i = i2;
                            c = c2;
                        }
                    }
                }
            }
        }
        if (listListOf == null && s.getRules().contains(StrokeConnectionRule.TwoDotWater)) {
            Iterator it7 = arrayList5.iterator();
            loop6: while (it7.hasNext()) {
                int iIntValue4 = ((Number) it7.next()).intValue();
                Iterator it8 = arrayList7.iterator();
                while (true) {
                    if (it8.hasNext()) {
                        int iIntValue5 = ((Number) it8.next()).intValue();
                        if (iIntValue5 > iIntValue4 && descends((Info) arrayList2.get(iIntValue4), (Info) arrayList2.get(iIntValue5), size)) {
                            ArrayList arrayList8 = arrayList7;
                            if (!(arrayList8 instanceof Collection) || !arrayList8.isEmpty()) {
                                Iterator it9 = arrayList8.iterator();
                                while (true) {
                                    if (it9.hasNext()) {
                                        int iIntValue6 = ((Number) it9.next()).intValue();
                                        if (iIntValue6 <= iIntValue5 || !descends((Info) arrayList2.get(iIntValue5), (Info) arrayList2.get(iIntValue6), size)) {
                                        }
                                    }
                                }
                            }
                            Integer[] numArr2 = new Integer[2];
                            numArr2[i2] = Integer.valueOf(iIntValue4);
                            numArr2[c2] = Integer.valueOf(iIntValue5);
                            listListOf = CollectionsKt.listOf((Object[]) numArr2);
                            break loop6;
                        }
                    }
                }
            }
        }
        if (listListOf == null) {
            return list2;
        }
        List<PenStroke> list3 = listListOf;
        ArrayList arrayList9 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
        Iterator<T> it10 = list3.iterator();
        while (it10.hasNext()) {
            arrayList9.add(source.get(((Number) it10.next()).intValue()));
        }
        ArrayList arrayList10 = arrayList9;
        ArrayList arrayList11 = new ArrayList();
        int i3 = i2;
        for (Object obj : list) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            if (!listListOf.contains(Integer.valueOf(i3))) {
                arrayList11.add(obj);
            }
            i3 = i4;
        }
        return CollectionsKt.plus((Collection) arrayList10, (Iterable) arrayList11);
    }

    /* JADX WARN: Code duplicated, block: B:134:0x0367  */
    /* JADX WARN: Code duplicated, block: B:172:0x0464  */
    /* JADX WARN: Code duplicated, block: B:59:0x01d8  */
    private final Info describe(PenStroke stroke, float size) {
        boolean z;
        float f;
        boolean z2;
        boolean z3;
        Kind kind;
        Info info = new Info(stroke, null, false, false, false, false, false, false, false, false, false, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, 262142, null);
        List<PenPoint> points = stroke.getPoints();
        if (points.size() >= 2) {
            info.setStart((PenPoint) CollectionsKt.first((List) points));
            info.setEnd((PenPoint) CollectionsKt.last((List) points));
            List<PenPoint> list = points;
            Iterator<T> it = list.iterator();
            if (!it.hasNext()) {
                throw new NoSuchElementException();
            }
            float x = ((PenPoint) it.next()).getX();
            while (it.hasNext()) {
                x = Math.min(x, ((PenPoint) it.next()).getX());
            }
            info.setMinX(x);
            Iterator<T> it2 = list.iterator();
            if (!it2.hasNext()) {
                throw new NoSuchElementException();
            }
            float x2 = ((PenPoint) it2.next()).getX();
            while (it2.hasNext()) {
                x2 = Math.max(x2, ((PenPoint) it2.next()).getX());
            }
            info.setMaxX(x2);
            Iterator<T> it3 = list.iterator();
            if (!it3.hasNext()) {
                throw new NoSuchElementException();
            }
            float y = ((PenPoint) it3.next()).getY();
            while (it3.hasNext()) {
                y = Math.min(y, ((PenPoint) it3.next()).getY());
            }
            info.setMinY(y);
            Iterator<T> it4 = list.iterator();
            if (!it4.hasNext()) {
                throw new NoSuchElementException();
            }
            float y2 = ((PenPoint) it4.next()).getY();
            while (it4.hasNext()) {
                y2 = Math.max(y2, ((PenPoint) it4.next()).getY());
            }
            info.setMaxY(y2);
            float x3 = info.getEnd().getX() - info.getStart().getX();
            float y3 = info.getEnd().getY() - info.getStart().getY();
            float fSqrt = (float) Math.sqrt((x3 * x3) + (y3 * y3));
            float fMax = 0.0f;
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                PenPoint penPoint = (PenPoint) obj;
                if (i > 0) {
                    info.setLength(info.getLength() + INSTANCE.distance(points.get(i - 1), penPoint));
                }
                if (fSqrt > 1.0E-4f) {
                    fMax = Math.max(fMax, Math.abs(((penPoint.getX() - info.getStart().getX()) * y3) - ((penPoint.getY() - info.getStart().getY()) * x3)) / fSqrt);
                }
                i = i2;
            }
            info.setOpen(fSqrt > 0.012f * size && (fSqrt >= size * 0.025f || info.getLength() <= 0.09f * size));
            if (!info.getOpen() || info.getLength() > 0.33f * size) {
                z = false;
            } else {
                float f2 = size * 0.3f;
                if (info.getMaxX() - info.getMinX() > f2 || info.getMaxY() - info.getMinY() > f2) {
                    z = false;
                } else {
                    z = true;
                }
            }
            info.setShort(z);
            if (info.getOpen()) {
                float f3 = 0.055f * size;
                float f4 = 0.24f;
                boolean z4 = fSqrt >= f3 && info.getLength() <= fSqrt * 1.4f && fMax <= fSqrt * 0.24f;
                info.setHorizontal(z4 && x3 >= size * 0.1f && Math.abs(y3) <= 0.32f * x3);
                info.setVertical(z4 && y3 >= size * 0.12f && Math.abs(x3) <= 0.3f * y3);
                info.setLeft(z4 && fSqrt >= size * 0.11f && x3 < (-fSqrt) * 0.25f && y3 > fSqrt * 0.25f);
                info.setRising(z4 && x3 >= 0.06f * size && y3 <= (-x3) * 0.12f && (-y3) <= 1.8f * x3);
                Iterator<Integer> it5 = CollectionsKt.getIndices(points).iterator();
                if (!it5.hasNext()) {
                    throw new NoSuchElementException();
                }
                IntIterator intIterator = (IntIterator) it5;
                int iNextInt = intIterator.nextInt();
                if (it5.hasNext()) {
                    float y4 = points.get(iNextInt).getY();
                    while (true) {
                        int iNextInt2 = intIterator.nextInt();
                        f = f4;
                        float y5 = points.get(iNextInt2).getY();
                        if (Float.compare(y4, y5) < 0) {
                            iNextInt = iNextInt2;
                            y4 = y5;
                        }
                        if (!it5.hasNext()) {
                            break;
                        }
                        f4 = f;
                    }
                } else {
                    f = 0.24f;
                }
                if (iNextInt <= 0 || iNextInt >= CollectionsKt.getLastIndex(points) || info.getLength() < 0.18f * size || points.get(iNextInt).getY() - info.getStart().getY() < size * 0.12f) {
                    z2 = false;
                } else {
                    float f5 = 0.018f * size;
                    if (points.get(iNextInt).getX() - info.getEnd().getX() >= f5) {
                        float f6 = 0.22f * size;
                        if (points.get(iNextInt).getX() - info.getEnd().getX() > f6 || points.get(iNextInt).getY() - info.getEnd().getY() < f5 || points.get(iNextInt).getY() - info.getEnd().getY() > f6) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                    } else {
                        z2 = false;
                    }
                }
                info.setHook(z2);
                float maxX = info.getMaxX() - info.getMinX();
                float maxY = info.getMaxY() - info.getMinY();
                info.setFolded(points.size() >= 3 && info.getStart().getX() - info.getMinX() >= f3 && info.getEnd().getX() - info.getMinX() >= 0.065f * size && info.getEnd().getY() - info.getStart().getY() >= size * 0.12f && maxX <= 0.4f * size && maxY <= 0.48f * size && info.getLength() >= 1.3f * fSqrt);
                if (points.size() < 4 || maxX < size * 0.25f || maxX > 0.85f * size) {
                    z3 = false;
                } else {
                    float f7 = 0.1f * size;
                    if (maxY < f7 || maxY > 0.45f * size || info.getEnd().getX() - info.getStart().getX() < 0.12f * size || info.getMaxY() - info.getStart().getY() < f7 || info.getMaxY() - info.getEnd().getY() < f3 || info.getMaxX() - info.getEnd().getX() < size * 0.025f || info.getLength() < 1.25f * fSqrt) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                }
                info.setHeart(z3);
                if (info.getShort() && info.getLength() <= 0.23f * size) {
                    info.setKind(Kind.Dot);
                    return info;
                }
                if (fSqrt >= size * 0.11f && info.getLength() <= 1.4f * fSqrt && fMax <= fSqrt * f) {
                    float f8 = x3 / fSqrt;
                    float f9 = y3 / fSqrt;
                    if (f9 >= 0.8f && Math.abs(f8) <= 0.25f) {
                        kind = Kind.Vertical;
                    } else if (f9 > 0.25f && f8 < -0.25f) {
                        kind = Kind.LeftFalling;
                    } else if (f9 <= 0.25f || f8 <= 0.25f) {
                        kind = Math.abs(f8) >= 0.87f ? Kind.Horizontal : Kind.Unknown;
                    } else {
                        kind = Kind.RightFalling;
                    }
                    info.setKind(kind);
                }
            }
        }
        return info;
    }

    private final boolean water(Info m, float limit, float size, boolean last) {
        if (!m.getOpen() || m.getMaxX() > limit + (0.035f * size)) {
            return false;
        }
        if (m.getLength() > (last ? 0.52f : 0.26f) * size) {
            return false;
        }
        if (m.getMaxX() - m.getMinX() <= (last ? 0.46f : 0.3f) * size) {
            return m.getMaxY() - m.getMinY() <= size * (last ? 0.5f : 0.3f);
        }
        return false;
    }

    private final boolean descends(Info a, Info b, float size) {
        return (((b.getMinY() + b.getMaxY()) - a.getMinY()) - a.getMaxY()) * 0.5f > size * 0.065f;
    }

    private final boolean inside(Info s, float limit, float size) {
        return s.getOpen() && s.getMaxX() <= limit + (size * 0.025f);
    }

    private final boolean dot(Info s) {
        return (!s.getShort() || s.getHorizontal() || s.getRising()) ? false : true;
    }

    private final boolean downward(Info s, float size) {
        float x = s.getEnd().getX() - s.getStart().getX();
        float y = s.getEnd().getY() - s.getStart().getY();
        return s.getOpen() && y >= 0.09f * size && Math.abs(x) <= y * 0.85f && s.getLength() <= 0.46f * size && s.getMaxY() - s.getMinY() <= size * 0.4f;
    }

    private final float center(Info s) {
        return (s.getMinX() + s.getMaxX()) * 0.5f;
    }

    private final void radicals(List<Info> s, float limit, float size, boolean[] person, boolean[] wood) {
        int size2 = s.size() - 2;
        int i = 0;
        while (i < size2) {
            Info info = s.get(i);
            int i2 = i + 1;
            Info info2 = s.get(i2);
            int i3 = i + 2;
            Info info3 = s.get(i3);
            if (inside(info, limit, size) && inside(info2, limit, size) && inside(info3, limit, size)) {
                if (info.getLeft() && info2.getLeft() && info3.getVertical() && descends(info, info2, size) && Math.abs(info.getStart().getX() - info2.getStart().getX()) <= 0.18f * size) {
                    float f = size * 0.1f;
                    if (pointSegment(info3.getStart(), info2.getStart(), info2.getEnd()) <= f && info3.getEnd().getY() > info2.getEnd().getY() + f) {
                        person[i] = true;
                        person[i2] = true;
                    }
                }
                int i4 = i + 3;
                if (i4 < s.size()) {
                    Info info4 = s.get(i4);
                    if (info.getHorizontal() && info2.getVertical() && info3.getLeft() && inside(info4, limit, size) && ((info4.getRising() || info4.getShort()) && !info4.getHorizontal() && info2.getStart().getY() < info.getStart().getY() - (0.06f * size) && info2.getEnd().getY() > info.getEnd().getY() + (0.15f * size))) {
                        float f2 = 0.03f * size;
                        if (info2.getStart().getX() > info.getMinX() + f2 && info2.getStart().getX() < info.getMaxX() - f2 && pointSegment(info3.getStart(), info2.getStart(), info2.getEnd()) <= 0.12f * size && info3.getEnd().getX() < info2.getEnd().getX() - (0.07f * size) && info4.getEnd().getX() > info3.getEnd().getX() + (size * 0.1f) && info4.getStart().getY() >= info.getMinY() - (0.05f * size)) {
                            wood[i] = true;
                            wood[i2] = true;
                            wood[i3] = true;
                        }
                    }
                }
            }
            i = i2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:99:0x02df  */
    private final void components(List<Info> s, float limit, float minY, float maxY, float size, StrokeConnectionRule[] pairs) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5 = maxY - minY;
        if (f5 < 0.25f * size) {
            return;
        }
        int size2 = s.size() - 2;
        int i = 0;
        while (i < size2) {
            Info info = s.get(i);
            int i2 = i + 1;
            Info info2 = s.get(i2);
            int i3 = i + 2;
            Info info3 = s.get(i3);
            if (info.getHorizontal() && info.getMaxX() - info.getMinX() >= 0.3f * size && downward(info2, size) && downward(info3, size) && info2.getStart().getX() + (size * 0.12f) < info3.getStart().getX()) {
                float f6 = size * 0.05f;
                if (info2.getMinX() < info.getMinX() - f6 || info3.getMaxX() > info.getMaxX() + f6) {
                    f = 0.43f;
                } else {
                    float f7 = 0.04f * size;
                    if (info2.getMinY() > info.getMaxY() + f7 || info3.getMinY() > info.getMaxY() + f7 || info2.getMaxY() < info.getMinY() || info3.getMaxY() < info.getMinY()) {
                        f = 0.43f;
                    } else {
                        f = 0.43f;
                        if (Math.max(info.getMaxY(), Math.max(info2.getMaxY(), info3.getMaxY())) <= minY + (f5 * 0.43f) + (0.02f * size)) {
                            pairs[i] = StrokeConnectionRule.Grass;
                            pairs[i2] = StrokeConnectionRule.Grass;
                        }
                    }
                }
            } else {
                f = 0.43f;
            }
            if (info.getFolded() && info2.getFolded() && info3.getRising() && inside(info, limit, size) && inside(info2, limit, size) && inside(info3, limit, size)) {
                float f8 = size * 0.07f;
                if (info2.getStart().getY() > info.getStart().getY() + f8 && info2.getEnd().getY() > info.getEnd().getY() + f8 && info2.getStart().getY() < info.getEnd().getY() + f8 && info3.getStart().getY() >= info2.getEnd().getY() - (size * 0.05f) && info3.getEnd().getX() > info2.getMinX() + (size * 0.1f)) {
                    pairs[i] = StrokeConnectionRule.Silk;
                    pairs[i2] = StrokeConnectionRule.Silk;
                }
            }
            int i4 = i + 3;
            if (i4 < s.size()) {
                Info info4 = s.get(i4);
                if (dot(info) && dot(info2) && dot(info3) && dot(info4)) {
                    float f9 = 0.065f * size;
                    if (center(info2) <= center(info) + f9 || center(info3) <= center(info2) + f9 || center(info4) <= center(info3) + f9) {
                        f2 = 0.07f;
                        f3 = 0.05f;
                    } else {
                        f2 = 0.07f;
                        f3 = 0.05f;
                        float fMin = Math.min(Math.min(info.getMinY(), info2.getMinY()), Math.min(info3.getMinY(), info4.getMinY()));
                        float fMax = Math.max(Math.max(info.getMaxY(), info2.getMaxY()), Math.max(info3.getMaxY(), info4.getMaxY()));
                        int i5 = i + 4;
                        boolean z = true;
                        boolean z2 = i5 < s.size() && dot(s.get(i5)) && center(s.get(i5)) > center(info4) && Math.abs(s.get(i5).getMinY() - info4.getMinY()) < size * 0.12f;
                        if (i > 0) {
                            int i6 = i - 1;
                            f4 = fMax;
                            if (!dot(s.get(i6)) || center(s.get(i6)) >= center(info) || Math.abs(s.get(i6).getMinY() - info.getMinY()) >= size * 0.12f) {
                            }
                            if (!z2 && !z && fMin >= minY + (0.58f * f5) && f4 - fMin <= 0.32f * size) {
                                pairs[i] = StrokeConnectionRule.FourDotBottom;
                                pairs[i2] = StrokeConnectionRule.FourDotBottom;
                                pairs[i3] = StrokeConnectionRule.FourDotBottom;
                            }
                        } else {
                            f4 = fMax;
                        }
                        z = false;
                        if (!z2) {
                            pairs[i] = StrokeConnectionRule.FourDotBottom;
                            pairs[i2] = StrokeConnectionRule.FourDotBottom;
                            pairs[i3] = StrokeConnectionRule.FourDotBottom;
                        }
                    }
                } else {
                    f2 = 0.07f;
                    f3 = 0.05f;
                }
                if (dot(info) && info2.getHeart() && dot(info3) && dot(info4) && info.getMaxX() < info2.getStart().getX() + (size * f3) && center(info3) > info2.getStart().getX() + (size * f2) && center(info4) > center(info3) + (size * 0.1f)) {
                    float f10 = 0.08f * size;
                    if (info3.getMinY() < info2.getMaxY() - f10 && info4.getMinY() < info2.getMaxY() - f10 && (s.size() == 4 || Math.min(info.getMinY(), Math.min(info2.getMinY(), Math.min(info3.getMinY(), info4.getMinY()))) >= minY + (f5 * f))) {
                        pairs[i] = StrokeConnectionRule.HeartBottom;
                        pairs[i2] = StrokeConnectionRule.HeartBottom;
                        pairs[i3] = StrokeConnectionRule.HeartBottom;
                    }
                }
            }
            i = i2;
        }
    }

    private final StrokeConnectionRule classify(Info a, Info b, boolean three, boolean two, boolean person, boolean wood, float size, StrokeConnections s) {
        if (!a.getOpen() || !b.getOpen()) {
            return null;
        }
        if (person && s.getRules().contains(StrokeConnectionRule.DoublePerson)) {
            return StrokeConnectionRule.DoublePerson;
        }
        if (wood && s.getRules().contains(StrokeConnectionRule.Wood)) {
            return StrokeConnectionRule.Wood;
        }
        if (s.getRules().contains(StrokeConnectionRule.HorizontalToHorizontal) && a.getHorizontal() && b.getHorizontal() && b.getStart().getY() > a.getEnd().getY() + Math.max(a.getMaxY() - a.getMinY(), size * 0.035f) && b.getStart().getX() < a.getEnd().getX()) {
            return StrokeConnectionRule.HorizontalToHorizontal;
        }
        if (s.getRules().contains(StrokeConnectionRule.DotToHorizontal) && a.getKind() == Kind.Dot && !a.getHorizontal() && !a.getRising() && b.getHorizontal() && b.getStart().getY() >= a.getMinY()) {
            return StrokeConnectionRule.DotToHorizontal;
        }
        if (s.getRules().contains(StrokeConnectionRule.HookToRising) && a.getHook() && b.getRising()) {
            return StrokeConnectionRule.HookToRising;
        }
        if (s.getRules().contains(StrokeConnectionRule.VerticalToRising) && a.getVertical() && b.getRising()) {
            return StrokeConnectionRule.VerticalToRising;
        }
        if (three) {
            return StrokeConnectionRule.ThreeDotWater;
        }
        if (two) {
            return StrokeConnectionRule.TwoDotWater;
        }
        if (a.getKind() == Kind.LeftFalling && b.getKind() == Kind.RightFalling) {
            return StrokeConnectionRule.LeftToRight;
        }
        return (a.getKind() == Kind.Horizontal && b.getKind() == Kind.Vertical) ? StrokeConnectionRule.HorizontalToVertical : StrokeConnectionRule.Other;
    }

    private final float limit(StrokeConnectionRule p) {
        switch (WhenMappings.$EnumSwitchMapping$0[p.ordinal()]) {
            case 1:
                return 0.15f;
            case 2:
                return 0.32f;
            case 3:
                return 0.8f;
            case 4:
            case 5:
                return 0.5f;
            case 6:
                return 0.6f;
            case 7:
                return 0.43f;
            case 8:
                return 0.58f;
            case 9:
                return 0.82f;
            case 10:
                return 0.55f;
            default:
                return 0.43f;
        }
    }

    private final boolean newScheme(StrokeConnectionRule p) {
        return !SetsKt.setOf((Object[]) new StrokeConnectionRule[]{StrokeConnectionRule.ThreeDotWater, StrokeConnectionRule.TwoDotWater, StrokeConnectionRule.LeftToRight, StrokeConnectionRule.HorizontalToVertical, StrokeConnectionRule.Other}).contains(p);
    }

    private final List<PenPoint> findBridge(List<Info> s, int i, StrokeConnectionRule p, float size, InkBounds b, List<PenPoint>[] accepted) {
        List<PenPoint> listReturnCurve;
        StrokeConnectionRule strokeConnectionRule = p;
        int i2 = newScheme(p) ? 3 : 1;
        int i3 = 0;
        while (i3 < i2) {
            ChineseStrokeConnector chineseStrokeConnector = INSTANCE;
            int i4 = i + 1;
            StrokeConnectionRule strokeConnectionRule2 = strokeConnectionRule;
            List<PenPoint> listMakeBridge = chineseStrokeConnector.makeBridge(s.get(i), s.get(i4), strokeConnectionRule2, size, b, (i3 * 0.65f) + 1.0f);
            if (listMakeBridge != null && (chineseStrokeConnector.distance(s.get(i).getEnd(), s.get(i4).getStart()) < 0.004f * size || chineseStrokeConnector.clear(listMakeBridge, s, i, size, accepted, chineseStrokeConnector.newScheme(p)))) {
                return listMakeBridge;
            }
            i3++;
            strokeConnectionRule = strokeConnectionRule2;
        }
        StrokeConnectionRule strokeConnectionRule3 = strokeConnectionRule;
        if (((strokeConnectionRule3 == StrokeConnectionRule.Grass && s.get(i).getHorizontal()) || (strokeConnectionRule3 == StrokeConnectionRule.Silk && s.get(i).getFolded() && s.get(i + 1).getRising())) && (listReturnCurve = returnCurve(s.get(i), s.get(i + 1), strokeConnectionRule3, size, b)) != null && INSTANCE.clear(listReturnCurve, s, i, size, accepted, true)) {
            return listReturnCurve;
        }
        return null;
    }

    private final PenPoint tangent(List<PenPoint> p, boolean end, float size) {
        int lastIndex = CollectionsKt.getLastIndex(p);
        int iMin = Math.min(4, lastIndex);
        for (int i = 0; i < iMin; i++) {
            PenPoint penPoint = end ? p.get((lastIndex - i) - 1) : p.get(i);
            PenPoint penPoint2 = p.get(end ? lastIndex - i : i + 1);
            float fDistance = INSTANCE.distance(penPoint, penPoint2);
            if (fDistance >= 0.003f * size) {
                return new PenPoint((penPoint2.getX() - penPoint.getX()) / fDistance, (penPoint2.getY() - penPoint.getY()) / fDistance);
            }
        }
        return null;
    }

    private final List<PenPoint> cubic(PenPoint a, PenPoint c1, PenPoint c2, PenPoint b, int steps) {
        ArrayList arrayList = new ArrayList(steps);
        int i = 0;
        while (i < steps) {
            i++;
            float f = i / steps;
            float f2 = 1.0f - f;
            float f3 = f2 * f2 * f2;
            float f4 = 3.0f * f2;
            float f5 = f2 * f4 * f;
            float f6 = f4 * f * f;
            float f7 = f * f * f;
            arrayList.add(new PenPoint((a.getX() * f3) + (c1.getX() * f5) + (c2.getX() * f6) + (b.getX() * f7), (f3 * a.getY()) + (f5 * c1.getY()) + (f6 * c2.getY()) + (f7 * b.getY())));
        }
        return arrayList;
    }

    private final List<PenPoint> makeBridge(Info a, Info b, StrokeConnectionRule p, float size, InkBounds bounds, float scale) {
        PenPoint penPointTangent;
        float f;
        float f2;
        float fMin;
        float f3;
        float fDistance = distance(a.getEnd(), b.getStart());
        if (fDistance < 0.004f * size) {
            return CollectionsKt.listOf((Object[]) new PenPoint[]{a.getEnd(), b.getStart()});
        }
        PenPoint penPointTangent2 = tangent(a.getStroke().getPoints(), true, size);
        if (penPointTangent2 == null || (penPointTangent = tangent(b.getStroke().getPoints(), false, size)) == null) {
            return null;
        }
        float x = (b.getStart().getX() - a.getEnd().getX()) / fDistance;
        float y = (b.getStart().getY() - a.getEnd().getY()) / fDistance;
        if (newScheme(p)) {
            f = -1.0f;
        } else if (p == StrokeConnectionRule.Other) {
            f = 0.2f;
        } else if (p == StrokeConnectionRule.HorizontalToVertical) {
            f = -0.35f;
        } else {
            f = (p == StrokeConnectionRule.ThreeDotWater || p == StrokeConnectionRule.TwoDotWater) ? -0.8f : -0.65f;
        }
        if ((penPointTangent2.getX() * x) + (penPointTangent2.getY() * y) >= f && (penPointTangent.getX() * x) + (penPointTangent.getY() * y) >= f) {
            if (newScheme(p)) {
                f2 = 0.22f * size;
                fMin = Math.min(0.12f * size, 0.3f * fDistance) * scale;
            } else {
                f2 = 0.11f * size;
                fMin = 0.23f * fDistance;
            }
            float fMin2 = Math.min(f2, fMin);
            List<PenPoint> listPlus = CollectionsKt.plus((Collection) CollectionsKt.listOf(a.getEnd()), (Iterable) cubic(a.getEnd(), new PenPoint(a.getEnd().getX() + (penPointTangent2.getX() * fMin2), a.getEnd().getY() + (penPointTangent2.getY() * fMin2)), new PenPoint(b.getStart().getX() - (penPointTangent.getX() * fMin2), b.getStart().getY() - (penPointTangent.getY() * fMin2)), b.getStart(), newScheme(p) ? 24 : 10));
            ChineseStrokeConnector chineseStrokeConnector = INSTANCE;
            if (chineseStrokeConnector.bounded(listPlus, bounds, size * (chineseStrokeConnector.newScheme(p) ? 0.16f : 0.07f))) {
                float length = chineseStrokeConnector.length(listPlus);
                if (chineseStrokeConnector.newScheme(p)) {
                    f3 = 1.95f;
                } else {
                    f3 = p == StrokeConnectionRule.Other ? 1.25f : 1.52f;
                }
                if (length <= fDistance * f3 && (!chineseStrokeConnector.newScheme(p) || chineseStrokeConnector.smooth(listPlus))) {
                    return listPlus;
                }
            }
        }
        return null;
    }

    private final List<PenPoint> returnCurve(Info a, Info b, StrokeConnectionRule p, float size, InkBounds bounds) {
        PenPoint penPointTangent;
        PenPoint penPointTangent2 = tangent(a.getStroke().getPoints(), true, size);
        if (penPointTangent2 == null || (penPointTangent = tangent(b.getStroke().getPoints(), false, size)) == null) {
            return null;
        }
        PenPoint end = a.getEnd();
        PenPoint start = b.getStart();
        float f = size * 0.12f;
        PenPoint penPoint = p == StrokeConnectionRule.Grass ? new PenPoint(end.getX() + (0.06f * size), bounds.getTop() - (0.065f * size)) : new PenPoint(start.getX() - (0.045f * size), start.getY() - (size * 0.08f));
        List<PenPoint> listPlus = CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) CollectionsKt.listOf(end), (Iterable) cubic(end, new PenPoint(end.getX() + (penPointTangent2.getX() * f), end.getY() + (penPointTangent2.getY() * f)), p == StrokeConnectionRule.Grass ? new PenPoint(penPoint.getX() + f, penPoint.getY()) : new PenPoint(penPoint.getX() + (1.4f * f), penPoint.getY() - (0.2f * f)), penPoint, 24)), (Iterable) cubic(penPoint, p == StrokeConnectionRule.Grass ? new PenPoint(penPoint.getX() - (1.8f * f), penPoint.getY()) : new PenPoint(penPoint.getX() - (f * 0.4f), penPoint.getY() + (0.08f * f)), new PenPoint(start.getX() - ((penPointTangent.getX() * f) * (p == StrokeConnectionRule.Grass ? 1.0f : 0.4f)), start.getY() - ((penPointTangent.getY() * f) * (p == StrokeConnectionRule.Grass ? 1.0f : 0.4f))), start, 24));
        ChineseStrokeConnector chineseStrokeConnector = INSTANCE;
        if (chineseStrokeConnector.bounded(listPlus, bounds, 0.16f * size) && chineseStrokeConnector.length(listPlus) <= chineseStrokeConnector.distance(end, start) * 1.95f && chineseStrokeConnector.smooth(listPlus)) {
            return listPlus;
        }
        return null;
    }

    private final float length(List<PenPoint> p) {
        int size = p.size();
        float fDistance = 0.0f;
        for (int i = 1; i < size; i++) {
            fDistance += distance(p.get(i - 1), p.get(i));
        }
        return fDistance;
    }

    private final boolean bounded(List<PenPoint> p, InkBounds b, float pad) {
        List<PenPoint> list = p;
        if ((list instanceof Collection) && list.isEmpty()) {
            return true;
        }
        for (PenPoint penPoint : list) {
            if (penPoint.getX() < b.getLeft() - pad || penPoint.getX() > b.getRight() + pad || penPoint.getY() < b.getTop() - pad || penPoint.getY() > b.getBottom() + pad) {
                return false;
            }
        }
        return true;
    }

    private final boolean smooth(List<PenPoint> p) {
        int size = p.size();
        int i = 2;
        while (true) {
            if (i >= size) {
                return true;
            }
            int i2 = i - 1;
            int i3 = i - 2;
            float x = p.get(i2).getX() - p.get(i3).getX();
            float y = p.get(i2).getY() - p.get(i3).getY();
            float x2 = p.get(i).getX() - p.get(i2).getX();
            float y2 = p.get(i).getY() - p.get(i2).getY();
            float fSqrt = (float) Math.sqrt(((x * x) + (y * y)) * ((x2 * x2) + (y2 * y2)));
            if (fSqrt > 1.0E-8f && ((x * x2) + (y * y2)) / fSqrt < -0.1f) {
                return false;
            }
            for (int i4 = 1; i4 < i2; i4++) {
                if (segmentDistance(p.get(i2), p.get(i), p.get(i4 - 1), p.get(i4)) <= 0.0f) {
                    return false;
                }
            }
            i++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00e1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:34:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:51:0x00f0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x00f1 A[SYNTHETIC] */
    private final boolean clear(List<PenPoint> bridge, List<Info> s, int pair, float size, List<PenPoint>[] accepted, boolean junctions) {
        boolean z;
        ChineseStrokeConnector chineseStrokeConnector;
        List<PenPoint> list;
        float fMax = Math.max(0.015f, 0.014f * size);
        float f = 0.045f;
        List<PenPoint> listTrim = junctions ? trim(bridge, size * 0.045f) : bridge;
        int i = 0;
        for (Object obj : s) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            List<PenPoint> points = ((Info) obj).getStroke().getPoints();
            int size2 = points.size();
            int i3 = 1;
            while (i3 < size2) {
                PenPoint penPoint = points.get(i3 - 1);
                PenPoint penPoint2 = points.get(i3);
                float f2 = size * f;
                if (i == pair && i3 == CollectionsKt.getLastIndex(points)) {
                    float fDistance = INSTANCE.distance(penPoint, penPoint2);
                    if (fDistance > f2) {
                        float f3 = f2 / fDistance;
                        z = false;
                        penPoint2 = new PenPoint(penPoint2.getX() + ((penPoint.getX() - penPoint2.getX()) * f3), penPoint2.getY() + ((penPoint.getY() - penPoint2.getY()) * f3));
                        chineseStrokeConnector = INSTANCE;
                        if (junctions) {
                            list = bridge;
                        } else {
                            list = bridge;
                        }
                        if (chineseStrokeConnector.touches(list, penPoint, penPoint2, fMax)) {
                            return z;
                        }
                    }
                } else {
                    z = false;
                    if (i == pair + 1 && i3 == 1) {
                        float fDistance2 = INSTANCE.distance(penPoint, penPoint2);
                        if (fDistance2 > f2) {
                            float f4 = f2 / fDistance2;
                            penPoint = new PenPoint(penPoint.getX() + ((penPoint2.getX() - penPoint.getX()) * f4), penPoint.getY() + ((penPoint2.getY() - penPoint.getY()) * f4));
                            chineseStrokeConnector = INSTANCE;
                            if (junctions) {
                                list = bridge;
                            } else {
                                list = bridge;
                            }
                            if (chineseStrokeConnector.touches(list, penPoint, penPoint2, fMax)) {
                                return z;
                            }
                        } else {
                            continue;
                        }
                    } else {
                        chineseStrokeConnector = INSTANCE;
                        if (junctions || !(i == pair || i == pair + 1)) {
                            list = bridge;
                        } else {
                            list = listTrim;
                        }
                        if (chineseStrokeConnector.touches(list, penPoint, penPoint2, fMax)) {
                            return z;
                        }
                    }
                }
                i3++;
                f = 0.045f;
            }
            i = i2;
        }
        for (List list2 : ArraysKt.filterNotNull(accepted)) {
            int size3 = list2.size();
            for (int i4 = 1; i4 < size3; i4++) {
                if (touches(bridge, (PenPoint) list2.get(i4 - 1), (PenPoint) list2.get(i4), fMax)) {
                    return false;
                }
            }
        }
        return true;
    }

    private final List<PenPoint> trim(List<PenPoint> p, float allowance) {
        float length = length(p);
        float fMin = Math.min(allowance, 0.2f * length);
        ArrayList arrayList = new ArrayList();
        int size = p.size();
        float f = 0.0f;
        for (int i = 1; i < size; i++) {
            PenPoint penPoint = p.get(i - 1);
            PenPoint penPoint2 = p.get(i);
            float fDistance = distance(penPoint, penPoint2);
            if (fDistance > 0.0f && f + fDistance > fMin) {
                float f2 = length - fMin;
                if (f < f2) {
                    float fMax = Math.max(0.0f, (fMin - f) / fDistance);
                    float fMin2 = Math.min(1.0f, (f2 - f) / fDistance);
                    if (arrayList.isEmpty()) {
                        arrayList.add(new PenPoint(penPoint.getX() + ((penPoint2.getX() - penPoint.getX()) * fMax), penPoint.getY() + ((penPoint2.getY() - penPoint.getY()) * fMax)));
                    }
                    arrayList.add(new PenPoint(penPoint.getX() + ((penPoint2.getX() - penPoint.getX()) * fMin2), penPoint.getY() + ((penPoint2.getY() - penPoint.getY()) * fMin2)));
                }
            }
            f += fDistance;
        }
        return arrayList;
    }

    private final boolean touches(List<PenPoint> p, PenPoint a, PenPoint b, float clearance) {
        Iterable iterableUntil = RangesKt.until(1, p.size());
        if ((iterableUntil instanceof Collection) && ((Collection) iterableUntil).isEmpty()) {
            return false;
        }
        Iterator it = iterableUntil.iterator();
        while (it.hasNext()) {
            int iNextInt = ((IntIterator) it).nextInt();
            if (INSTANCE.segmentDistance(p.get(iNextInt - 1), p.get(iNextInt), a, b) < clearance) {
                return true;
            }
        }
        return false;
    }

    private final float cross(PenPoint a, PenPoint b, PenPoint c) {
        return ((b.getX() - a.getX()) * (c.getY() - a.getY())) - ((b.getY() - a.getY()) * (c.getX() - a.getX()));
    }

    private final float segmentDistance(PenPoint a, PenPoint b, PenPoint c, PenPoint d) {
        float fCross = cross(a, b, c);
        float fCross2 = cross(a, b, d);
        float fCross3 = cross(c, d, a);
        float fCross4 = cross(c, d, b);
        if (((fCross > 0.0f || fCross2 < 0.0f) && (fCross < 0.0f || fCross2 > 0.0f)) || (((fCross3 > 0.0f || fCross4 < 0.0f) && (fCross3 < 0.0f || fCross4 > 0.0f)) || Math.max(a.getX(), b.getX()) < Math.min(c.getX(), d.getX()) || Math.max(c.getX(), d.getX()) < Math.min(a.getX(), b.getX()) || Math.max(a.getY(), b.getY()) < Math.min(c.getY(), d.getY()) || Math.max(c.getY(), d.getY()) < Math.min(a.getY(), b.getY()))) {
            return Math.min(Math.min(pointSegment(a, c, d), pointSegment(b, c, d)), Math.min(pointSegment(c, a, b), pointSegment(d, a, b)));
        }
        return 0.0f;
    }

    private final float pointSegment(PenPoint p, PenPoint a, PenPoint b) {
        float x = b.getX() - a.getX();
        float y = b.getY() - a.getY();
        float f = (x * x) + (y * y);
        float fCoerceIn = f >= 1.0E-8f ? RangesKt.coerceIn((((p.getX() - a.getX()) * x) + ((p.getY() - a.getY()) * y)) / f, 0.0f, 1.0f) : 0.0f;
        float x2 = p.getX() - (a.getX() + (x * fCoerceIn));
        float y2 = p.getY() - (a.getY() + (y * fCoerceIn));
        return (float) Math.sqrt((x2 * x2) + (y2 * y2));
    }

    private final float distance(PenPoint a, PenPoint b) {
        float x = a.getX() - b.getX();
        float y = a.getY() - b.getY();
        return (float) Math.sqrt((x * x) + (y * y));
    }
}
