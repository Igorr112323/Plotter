package com.example.xie.workbench.writing;

import com.tom_roush.fontbox.ttf.OpenTypeScript;
import com.tom_roush.pdfbox.contentstream.operator.OperatorName;
import com.tom_roush.pdfbox.pdmodel.common.PDPageLabelRange;
import com.tom_roush.pdfbox.pdmodel.interactive.action.PDWindowsLaunchParams;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.SetsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;

/* compiled from: ChineseStrokeConnector.kt */
@Metadata(m443d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\f\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0018\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\"\bÁ\u0002\u0018\u00002\u00020\u0001:\u0002[\\B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JB\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011JD\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u0011H\u0002J.\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\u0018\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u000bH\u0002J(\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u001f\u001a\u00020\u0011H\u0002J \u0010 \u001a\u00020\u00112\u0006\u0010!\u001a\u00020\u001a2\u0006\u0010\"\u001a\u00020\u001a2\u0006\u0010\u0014\u001a\u00020\u000bH\u0002J \u0010#\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u000bH\u0002J\u0010\u0010$\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u001aH\u0002J\u0018\u0010%\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u001a2\u0006\u0010\u0014\u001a\u00020\u000bH\u0002J\u0010\u0010&\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u001aH\u0002J6\u0010'\u001a\u00020(2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00052\u0006\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u000b2\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020*H\u0002JK\u0010,\u001a\u00020(2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00052\u0006\u0010\u001e\u001a\u00020\u000b2\u0006\u0010-\u001a\u00020\u000b2\u0006\u0010.\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u000b2\u000e\u0010/\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010100H\u0002¢\u0006\u0002\u00102JJ\u00103\u001a\u0004\u0018\u0001012\u0006\u0010!\u001a\u00020\u001a2\u0006\u0010\"\u001a\u00020\u001a2\u0006\u00104\u001a\u00020\u00112\u0006\u00105\u001a\u00020\u00112\u0006\u0010)\u001a\u00020\u00112\u0006\u0010+\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\u0010\u0010\u001e\u001a\u00020\u000b2\u0006\u00106\u001a\u000201H\u0002J\u0010\u00107\u001a\u00020\u00112\u0006\u00106\u001a\u000201H\u0002JY\u00108\u001a\n\u0012\u0004\u0012\u000209\u0018\u00010\u00052\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00052\u0006\u0010:\u001a\u00020\u000f2\u0006\u00106\u001a\u0002012\u0006\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00020;2\u0014\u0010<\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u000209\u0018\u00010\u000500H\u0002¢\u0006\u0002\u0010=J(\u0010>\u001a\u0004\u0018\u0001092\f\u00106\u001a\b\u0012\u0004\u0012\u0002090\u00052\u0006\u0010?\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u000bH\u0002J6\u0010@\u001a\b\u0012\u0004\u0012\u0002090\u00052\u0006\u0010!\u001a\u0002092\u0006\u0010A\u001a\u0002092\u0006\u0010B\u001a\u0002092\u0006\u0010\"\u001a\u0002092\u0006\u0010C\u001a\u00020\u000fH\u0002J@\u0010D\u001a\n\u0012\u0004\u0012\u000209\u0018\u00010\u00052\u0006\u0010!\u001a\u00020\u001a2\u0006\u0010\"\u001a\u00020\u001a2\u0006\u00106\u001a\u0002012\u0006\u0010\u0014\u001a\u00020\u000b2\u0006\u0010E\u001a\u00020;2\u0006\u0010F\u001a\u00020\u000bH\u0002J8\u0010G\u001a\n\u0012\u0004\u0012\u000209\u0018\u00010\u00052\u0006\u0010!\u001a\u00020\u001a2\u0006\u0010\"\u001a\u00020\u001a2\u0006\u00106\u001a\u0002012\u0006\u0010\u0014\u001a\u00020\u000b2\u0006\u0010E\u001a\u00020;H\u0002J\u0016\u0010H\u001a\u00020\u000b2\f\u00106\u001a\b\u0012\u0004\u0012\u0002090\u0005H\u0002J&\u0010I\u001a\u00020\u00112\f\u00106\u001a\b\u0012\u0004\u0012\u0002090\u00052\u0006\u0010\"\u001a\u00020;2\u0006\u0010J\u001a\u00020\u000bH\u0002J\u0016\u0010K\u001a\u00020\u00112\f\u00106\u001a\b\u0012\u0004\u0012\u0002090\u0005H\u0002JW\u0010L\u001a\u00020\u00112\f\u0010M\u001a\b\u0012\u0004\u0012\u0002090\u00052\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00052\u0006\u0010N\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000b2\u0014\u0010<\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u000209\u0018\u00010\u0005002\u0006\u0010O\u001a\u00020\u0011H\u0002¢\u0006\u0002\u0010PJ$\u0010Q\u001a\b\u0012\u0004\u0012\u0002090\u00052\f\u00106\u001a\b\u0012\u0004\u0012\u0002090\u00052\u0006\u0010R\u001a\u00020\u000bH\u0002J.\u0010S\u001a\u00020\u00112\f\u00106\u001a\b\u0012\u0004\u0012\u0002090\u00052\u0006\u0010!\u001a\u0002092\u0006\u0010\"\u001a\u0002092\u0006\u0010T\u001a\u00020\u000bH\u0002J \u0010U\u001a\u00020\u000b2\u0006\u0010!\u001a\u0002092\u0006\u0010\"\u001a\u0002092\u0006\u0010V\u001a\u000209H\u0002J(\u0010W\u001a\u00020\u000b2\u0006\u0010!\u001a\u0002092\u0006\u0010\"\u001a\u0002092\u0006\u0010V\u001a\u0002092\u0006\u0010X\u001a\u000209H\u0002J \u0010Y\u001a\u00020\u000b2\u0006\u00106\u001a\u0002092\u0006\u0010!\u001a\u0002092\u0006\u0010\"\u001a\u000209H\u0002J\u0018\u0010Z\u001a\u00020\u000b2\u0006\u0010!\u001a\u0002092\u0006\u0010\"\u001a\u000209H\u0002¨\u0006]"}, m444d2 = {"Lcom/example/xie/workbench/writing/ChineseStrokeConnector;", "", "<init>", "()V", "apply", "", "Lcom/example/xie/workbench/writing/PenStroke;", "source", "character", "", "sizeMm", "", "e", "Lcom/example/xie/workbench/writing/WritingEffects;", "salt", "", "allowWaterReorder", "", "core", "char", "size", "waterOnly", "orderWater", OperatorName.CLOSE_AND_STROKE, "Lcom/example/xie/workbench/writing/StrokeConnections;", "describe", "Lcom/example/xie/workbench/writing/ChineseStrokeConnector$Info;", "stroke", "water", OperatorName.MOVE_TO, "limit", "last", "descends", PDPageLabelRange.STYLE_LETTERS_LOWER, OperatorName.CLOSE_FILL_NON_ZERO_AND_STROKE, "inside", "dot", "downward", "center", "radicals", "", "person", "", "wood", "components", "minY", "maxY", "pairs", "", "Lcom/example/xie/workbench/writing/StrokeConnectionRule;", "(Ljava/util/List;FFFF[Lcom/example/xie/workbench/writing/StrokeConnectionRule;)V", "classify", "three", "two", "p", "newScheme", "findBridge", "Lcom/example/xie/workbench/writing/PenPoint;", OperatorName.SET_FLATNESS, "Lcom/example/xie/workbench/writing/InkBounds;", "accepted", "(Ljava/util/List;ILcom/example/xie/workbench/writing/StrokeConnectionRule;FLcom/example/xie/workbench/writing/InkBounds;[Ljava/util/List;)Ljava/util/List;", "tangent", "end", "cubic", "c1", "c2", "steps", "makeBridge", "bounds", "scale", "returnCurve", "length", "bounded", "pad", "smooth", "clear", "bridge", "pair", "junctions", "(Ljava/util/List;Ljava/util/List;IF[Ljava/util/List;Z)Z", "trim", "allowance", "touches", "clearance", "cross", OperatorName.CURVE_TO, "segmentDistance", OperatorName.SET_LINE_DASHPATTERN, "pointSegment", "distance", "Kind", "Info", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class ChineseStrokeConnector {
    public static final int $stable = 0;
    public static final ChineseStrokeConnector INSTANCE = new ChineseStrokeConnector();

    /* compiled from: ChineseStrokeConnector.kt */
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

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: ChineseStrokeConnector.kt */
    @Metadata(m443d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, m444d2 = {"Lcom/example/xie/workbench/writing/ChineseStrokeConnector$Kind;", "", "<init>", "(Ljava/lang/String;I)V", OpenTypeScript.UNKNOWN, "Dot", "Horizontal", "Vertical", "LeftFalling", "RightFalling", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    private static final class Kind {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Kind[] $VALUES;
        public static final Kind Unknown = new Kind(OpenTypeScript.UNKNOWN, 0);
        public static final Kind Dot = new Kind("Dot", 1);
        public static final Kind Horizontal = new Kind("Horizontal", 2);
        public static final Kind Vertical = new Kind("Vertical", 3);
        public static final Kind LeftFalling = new Kind("LeftFalling", 4);
        public static final Kind RightFalling = new Kind("RightFalling", 5);

        private static final /* synthetic */ Kind[] $values() {
            return new Kind[]{Unknown, Dot, Horizontal, Vertical, LeftFalling, RightFalling};
        }

        public static EnumEntries<Kind> getEntries() {
            return $ENTRIES;
        }

        public static Kind valueOf(String str) {
            return (Kind) Enum.valueOf(Kind.class, str);
        }

        public static Kind[] values() {
            return (Kind[]) $VALUES.clone();
        }

        static {
            Kind[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private Kind(String str, int i) {
        }
    }

    private ChineseStrokeConnector() {
    }

    /* compiled from: ChineseStrokeConnector.kt */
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

        /* renamed from: component1, reason: from getter */
        public final PenStroke getStroke() {
            return this.stroke;
        }

        /* renamed from: component10, reason: from getter */
        public final boolean getFolded() {
            return this.folded;
        }

        /* renamed from: component11, reason: from getter */
        public final boolean getHeart() {
            return this.heart;
        }

        /* renamed from: component12, reason: from getter */
        public final float getMinX() {
            return this.minX;
        }

        /* renamed from: component13, reason: from getter */
        public final float getMaxX() {
            return this.maxX;
        }

        /* renamed from: component14, reason: from getter */
        public final float getMinY() {
            return this.minY;
        }

        /* renamed from: component15, reason: from getter */
        public final float getMaxY() {
            return this.maxY;
        }

        /* renamed from: component16, reason: from getter */
        public final float getLength() {
            return this.length;
        }

        /* renamed from: component17, reason: from getter */
        public final PenPoint getStart() {
            return this.start;
        }

        /* renamed from: component18, reason: from getter */
        public final PenPoint getEnd() {
            return this.end;
        }

        /* renamed from: component2, reason: from getter */
        public final Kind getKind() {
            return this.kind;
        }

        /* renamed from: component3, reason: from getter */
        public final boolean getOpen() {
            return this.open;
        }

        /* renamed from: component4, reason: from getter */
        public final boolean getShort() {
            return this.short;
        }

        /* renamed from: component5, reason: from getter */
        public final boolean getHorizontal() {
            return this.horizontal;
        }

        /* renamed from: component6, reason: from getter */
        public final boolean getVertical() {
            return this.vertical;
        }

        /* renamed from: component7, reason: from getter */
        public final boolean getLeft() {
            return this.left;
        }

        /* renamed from: component8, reason: from getter */
        public final boolean getRising() {
            return this.rising;
        }

        /* renamed from: component9, reason: from getter */
        public final boolean getHook() {
            return this.hook;
        }

        public final Info copy(PenStroke stroke, Kind kind, boolean open, boolean r24, boolean horizontal, boolean vertical, boolean left, boolean rising, boolean hook, boolean folded, boolean heart, float minX, float maxX, float minY, float maxY, float length, PenPoint start, PenPoint end) {
            Intrinsics.checkNotNullParameter(stroke, "stroke");
            Intrinsics.checkNotNullParameter(kind, "kind");
            Intrinsics.checkNotNullParameter(start, "start");
            Intrinsics.checkNotNullParameter(end, "end");
            return new Info(stroke, kind, open, r24, horizontal, vertical, left, rising, hook, folded, heart, minX, maxX, minY, maxY, length, start, end);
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

        /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
            java.lang.NullPointerException
            */
        public /* synthetic */ Info(com.example.xie.workbench.writing.PenStroke r19, com.example.xie.workbench.writing.ChineseStrokeConnector.Kind r20, boolean r21, boolean r22, boolean r23, boolean r24, boolean r25, boolean r26, boolean r27, boolean r28, boolean r29, float r30, float r31, float r32, float r33, float r34, com.example.xie.workbench.writing.PenPoint r35, com.example.xie.workbench.writing.PenPoint r36, int r37, kotlin.jvm.internal.DefaultConstructorMarker r38) {
            /*
                Method dump skipped, instructions count: 236
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.writing.ChineseStrokeConnector.Info.<init>(com.example.xie.workbench.writing.PenStroke, com.example.xie.workbench.writing.ChineseStrokeConnector$Kind, boolean, boolean, boolean, boolean, boolean, boolean, boolean, boolean, boolean, float, float, float, float, float, com.example.xie.workbench.writing.PenPoint, com.example.xie.workbench.writing.PenPoint, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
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
        List<PenStroke> orderWater;
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(e, "e");
        StrokeConnections strokeConnections = e.getStrokeConnections();
        if (!strokeConnections.getEnabled() || strokeConnections.getFrequency() == 0 || 2 > (size = source.size()) || size >= 97 || !CursiveRules.INSTANCE.chinese(character) || e.getPathMode() == TextGlyphPathMode.Outline) {
            return source;
        }
        float max = Math.max(0.1f, sizeMm);
        if (!allowWaterReorder || (!(strokeConnections.getRules().contains(StrokeConnectionRule.ThreeDotWater) || strokeConnections.getRules().contains(StrokeConnectionRule.TwoDotWater)) || (orderWater = orderWater(source, max, strokeConnections)) == null)) {
            c = character;
        } else {
            c = character;
            List<PenStroke> core = INSTANCE.core(orderWater, c, max, e, salt, true);
            if (core.size() < orderWater.size()) {
                source = core;
            }
        }
        return core(source, c, max, e, salt, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:90:0x023f, code lost:
    
        if (new com.example.xie.workbench.writing.DesktopRandom(r27.effectSeed(((r28 * 397) + (r25 * 31)) + r10)).next(100) >= r8.getFrequency()) goto L93;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.util.List<com.example.xie.workbench.writing.PenStroke> core(java.util.List<com.example.xie.workbench.writing.PenStroke> r24, char r25, float r26, com.example.xie.workbench.writing.WritingEffects r27, int r28, boolean r29) {
        /*
            Method dump skipped, instructions count: 781
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.writing.ChineseStrokeConnector.core(java.util.List, char, float, com.example.xie.workbench.writing.WritingEffects, int, boolean):java.util.List");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r20v0 */
    /* JADX WARN: Type inference failed for: r20v1 */
    /* JADX WARN: Type inference failed for: r20v5 */
    private final List<PenStroke> orderWater(List<PenStroke> source, float size, StrokeConnections s) {
        int i;
        boolean z;
        List<PenStroke> list;
        int i2;
        ?? r20;
        List<PenStroke> list2;
        List<PenStroke> list3 = source;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
        Iterator it = list3.iterator();
        while (it.hasNext()) {
            arrayList.add(INSTANCE.describe((PenStroke) it.next(), size));
        }
        ArrayList arrayList2 = arrayList;
        InkBounds bounds = GlyphGeometryKt.bounds(source);
        List<PenStroke> list4 = null;
        if (bounds == null || bounds.getRight() - bounds.getLeft() < 0.3f * size) {
            return null;
        }
        float left = bounds.getLeft() + ((bounds.getRight() - bounds.getLeft()) * 0.46f);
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
            z = true;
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
        if (s.getRules().contains(StrokeConnectionRule.ThreeDotWater)) {
            Iterator it4 = arrayList5.iterator();
            loop3: while (it4.hasNext()) {
                int intValue = ((Number) it4.next()).intValue();
                Iterator it5 = arrayList5.iterator();
                while (it5.hasNext()) {
                    int intValue2 = ((Number) it5.next()).intValue();
                    if (intValue2 > intValue) {
                        Iterator it6 = arrayList7.iterator();
                        while (it6.hasNext()) {
                            list = list4;
                            int intValue3 = ((Number) it6.next()).intValue();
                            if (intValue3 > intValue2) {
                                i2 = i;
                                boolean z2 = z;
                                if (descends((Info) arrayList2.get(intValue), (Info) arrayList2.get(intValue2), size) && descends((Info) arrayList2.get(intValue2), (Info) arrayList2.get(intValue3), size)) {
                                    Integer[] numArr = new Integer[3];
                                    numArr[i2] = Integer.valueOf(intValue);
                                    numArr[z2 ? 1 : 0] = Integer.valueOf(intValue2);
                                    numArr[2] = Integer.valueOf(intValue3);
                                    list2 = CollectionsKt.listOf((Object[]) numArr);
                                    r20 = z2;
                                    break loop3;
                                }
                                list4 = list;
                                i = i2;
                                z = z2 ? 1 : 0;
                            } else {
                                list4 = list;
                            }
                        }
                    }
                }
            }
        }
        list = list4;
        i2 = i;
        r20 = z;
        list2 = list;
        if (list2 == null && s.getRules().contains(StrokeConnectionRule.TwoDotWater)) {
            Iterator it7 = arrayList5.iterator();
            loop6: while (it7.hasNext()) {
                int intValue4 = ((Number) it7.next()).intValue();
                Iterator it8 = arrayList7.iterator();
                while (it8.hasNext()) {
                    int intValue5 = ((Number) it8.next()).intValue();
                    if (intValue5 > intValue4 && descends((Info) arrayList2.get(intValue4), (Info) arrayList2.get(intValue5), size)) {
                        ArrayList arrayList8 = arrayList7;
                        if (!(arrayList8 instanceof Collection) || !arrayList8.isEmpty()) {
                            Iterator it9 = arrayList8.iterator();
                            while (it9.hasNext()) {
                                int intValue6 = ((Number) it9.next()).intValue();
                                if (intValue6 <= intValue5 || !descends((Info) arrayList2.get(intValue5), (Info) arrayList2.get(intValue6), size)) {
                                }
                            }
                        }
                        Integer[] numArr2 = new Integer[2];
                        numArr2[i2] = Integer.valueOf(intValue4);
                        numArr2[r20] = Integer.valueOf(intValue5);
                        list2 = CollectionsKt.listOf((Object[]) numArr2);
                        break loop6;
                    }
                }
            }
        }
        if (list2 == null) {
            return list;
        }
        List<PenStroke> list5 = list2;
        ArrayList arrayList9 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list5, 10));
        Iterator it10 = list5.iterator();
        while (it10.hasNext()) {
            arrayList9.add(source.get(((Number) it10.next()).intValue()));
        }
        ArrayList arrayList10 = arrayList9;
        ArrayList arrayList11 = new ArrayList();
        int i3 = i2;
        for (Object obj : list3) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            if (!list2.contains(Integer.valueOf(i3))) {
                arrayList11.add(obj);
            }
            i3 = i4;
        }
        return CollectionsKt.plus((Collection) arrayList10, (Iterable) arrayList11);
    }

    /* JADX WARN: Removed duplicated region for block: B:163:0x046e  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0487  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x04cc  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x04cf  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01e4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final com.example.xie.workbench.writing.ChineseStrokeConnector.Info describe(com.example.xie.workbench.writing.PenStroke r22, float r23) {
        /*
            Method dump skipped, instructions count: 1271
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.writing.ChineseStrokeConnector.describe(com.example.xie.workbench.writing.PenStroke, float):com.example.xie.workbench.writing.ChineseStrokeConnector$Info");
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

    /* JADX WARN: Code restructure failed: missing block: B:84:0x02b3, code lost:
    
        if (java.lang.Math.abs(r25.get(r15).getMinY() - r8.getMinY()) < (r29 * 0.12f)) goto L92;
     */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0385 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01a8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void components(java.util.List<com.example.xie.workbench.writing.ChineseStrokeConnector.Info> r25, float r26, float r27, float r28, float r29, com.example.xie.workbench.writing.StrokeConnectionRule[] r30) {
        /*
            Method dump skipped, instructions count: 907
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.writing.ChineseStrokeConnector.components(java.util.List, float, float, float, float, com.example.xie.workbench.writing.StrokeConnectionRule[]):void");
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
        return two ? StrokeConnectionRule.TwoDotWater : (a.getKind() == Kind.LeftFalling && b.getKind() == Kind.RightFalling) ? StrokeConnectionRule.LeftToRight : (a.getKind() == Kind.Horizontal && b.getKind() == Kind.Vertical) ? StrokeConnectionRule.HorizontalToVertical : StrokeConnectionRule.Other;
    }

    private final float limit(StrokeConnectionRule p) {
        switch (WhenMappings.$EnumSwitchMapping$0[p.ordinal()]) {
        }
        return 0.43f;
    }

    private final boolean newScheme(StrokeConnectionRule p) {
        return !SetsKt.setOf((Object[]) new StrokeConnectionRule[]{StrokeConnectionRule.ThreeDotWater, StrokeConnectionRule.TwoDotWater, StrokeConnectionRule.LeftToRight, StrokeConnectionRule.HorizontalToVertical, StrokeConnectionRule.Other}).contains(p);
    }

    private final List<PenPoint> findBridge(List<Info> s, int i, StrokeConnectionRule p, float size, InkBounds b, List<PenPoint>[] accepted) {
        List<PenPoint> returnCurve;
        StrokeConnectionRule strokeConnectionRule = p;
        int i2 = newScheme(p) ? 3 : 1;
        int i3 = 0;
        while (i3 < i2) {
            ChineseStrokeConnector chineseStrokeConnector = INSTANCE;
            int i4 = i + 1;
            StrokeConnectionRule strokeConnectionRule2 = strokeConnectionRule;
            List<PenPoint> makeBridge = chineseStrokeConnector.makeBridge(s.get(i), s.get(i4), strokeConnectionRule2, size, b, (i3 * 0.65f) + 1.0f);
            if (makeBridge != null && (chineseStrokeConnector.distance(s.get(i).getEnd(), s.get(i4).getStart()) < 0.004f * size || chineseStrokeConnector.clear(makeBridge, s, i, size, accepted, chineseStrokeConnector.newScheme(p)))) {
                return makeBridge;
            }
            i3++;
            strokeConnectionRule = strokeConnectionRule2;
        }
        StrokeConnectionRule strokeConnectionRule3 = strokeConnectionRule;
        if (((strokeConnectionRule3 == StrokeConnectionRule.Grass && s.get(i).getHorizontal()) || (strokeConnectionRule3 == StrokeConnectionRule.Silk && s.get(i).getFolded() && s.get(i + 1).getRising())) && (returnCurve = returnCurve(s.get(i), s.get(i + 1), strokeConnectionRule3, size, b)) != null && INSTANCE.clear(returnCurve, s, i, size, accepted, true)) {
            return returnCurve;
        }
        return null;
    }

    private final PenPoint tangent(List<PenPoint> p, boolean end, float size) {
        int lastIndex = CollectionsKt.getLastIndex(p);
        int min = Math.min(4, lastIndex);
        for (int i = 0; i < min; i++) {
            PenPoint penPoint = end ? p.get((lastIndex - i) - 1) : p.get(i);
            PenPoint penPoint2 = p.get(end ? lastIndex - i : i + 1);
            float distance = INSTANCE.distance(penPoint, penPoint2);
            if (distance >= 0.003f * size) {
                return new PenPoint((penPoint2.getX() - penPoint.getX()) / distance, (penPoint2.getY() - penPoint.getY()) / distance);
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
        PenPoint tangent;
        float f;
        float f2;
        float distance = distance(a.getEnd(), b.getStart());
        if (distance < 0.004f * size) {
            return CollectionsKt.listOf((Object[]) new PenPoint[]{a.getEnd(), b.getStart()});
        }
        PenPoint tangent2 = tangent(a.getStroke().getPoints(), true, size);
        if (tangent2 == null || (tangent = tangent(b.getStroke().getPoints(), false, size)) == null) {
            return null;
        }
        float x = (b.getStart().getX() - a.getEnd().getX()) / distance;
        float y = (b.getStart().getY() - a.getEnd().getY()) / distance;
        float f3 = newScheme(p) ? -1.0f : p == StrokeConnectionRule.Other ? 0.2f : p == StrokeConnectionRule.HorizontalToVertical ? -0.35f : (p == StrokeConnectionRule.ThreeDotWater || p == StrokeConnectionRule.TwoDotWater) ? -0.8f : -0.65f;
        if ((tangent2.getX() * x) + (tangent2.getY() * y) >= f3 && (tangent.getX() * x) + (tangent.getY() * y) >= f3) {
            if (newScheme(p)) {
                f = 0.22f * size;
                f2 = Math.min(0.12f * size, 0.3f * distance) * scale;
            } else {
                f = 0.11f * size;
                f2 = 0.23f * distance;
            }
            float min = Math.min(f, f2);
            List<PenPoint> plus = CollectionsKt.plus((Collection) CollectionsKt.listOf(a.getEnd()), (Iterable) cubic(a.getEnd(), new PenPoint(a.getEnd().getX() + (tangent2.getX() * min), a.getEnd().getY() + (tangent2.getY() * min)), new PenPoint(b.getStart().getX() - (tangent.getX() * min), b.getStart().getY() - (tangent.getY() * min)), b.getStart(), newScheme(p) ? 24 : 10));
            ChineseStrokeConnector chineseStrokeConnector = INSTANCE;
            if (chineseStrokeConnector.bounded(plus, bounds, size * (chineseStrokeConnector.newScheme(p) ? 0.16f : 0.07f))) {
                if (chineseStrokeConnector.length(plus) <= distance * (chineseStrokeConnector.newScheme(p) ? 1.95f : p == StrokeConnectionRule.Other ? 1.25f : 1.52f) && (!chineseStrokeConnector.newScheme(p) || chineseStrokeConnector.smooth(plus))) {
                    return plus;
                }
            }
        }
        return null;
    }

    private final List<PenPoint> returnCurve(Info a, Info b, StrokeConnectionRule p, float size, InkBounds bounds) {
        PenPoint tangent;
        PenPoint tangent2 = tangent(a.getStroke().getPoints(), true, size);
        if (tangent2 == null || (tangent = tangent(b.getStroke().getPoints(), false, size)) == null) {
            return null;
        }
        PenPoint end = a.getEnd();
        PenPoint start = b.getStart();
        float f = size * 0.12f;
        PenPoint penPoint = p == StrokeConnectionRule.Grass ? new PenPoint(end.getX() + (0.06f * size), bounds.getTop() - (0.065f * size)) : new PenPoint(start.getX() - (0.045f * size), start.getY() - (size * 0.08f));
        List<PenPoint> plus = CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) CollectionsKt.listOf(end), (Iterable) cubic(end, new PenPoint(end.getX() + (tangent2.getX() * f), end.getY() + (tangent2.getY() * f)), p == StrokeConnectionRule.Grass ? new PenPoint(penPoint.getX() + f, penPoint.getY()) : new PenPoint(penPoint.getX() + (1.4f * f), penPoint.getY() - (0.2f * f)), penPoint, 24)), (Iterable) cubic(penPoint, p == StrokeConnectionRule.Grass ? new PenPoint(penPoint.getX() - (1.8f * f), penPoint.getY()) : new PenPoint(penPoint.getX() - (f * 0.4f), penPoint.getY() + (0.08f * f)), new PenPoint(start.getX() - ((tangent.getX() * f) * (p == StrokeConnectionRule.Grass ? 1.0f : 0.4f)), start.getY() - ((tangent.getY() * f) * (p == StrokeConnectionRule.Grass ? 1.0f : 0.4f))), start, 24));
        ChineseStrokeConnector chineseStrokeConnector = INSTANCE;
        if (chineseStrokeConnector.bounded(plus, bounds, 0.16f * size) && chineseStrokeConnector.length(plus) <= chineseStrokeConnector.distance(end, start) * 1.95f && chineseStrokeConnector.smooth(plus)) {
            return plus;
        }
        return null;
    }

    private final float length(List<PenPoint> p) {
        int size = p.size();
        float f = 0.0f;
        for (int i = 1; i < size; i++) {
            f += distance(p.get(i - 1), p.get(i));
        }
        return f;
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
            float sqrt = (float) Math.sqrt(((x * x) + (y * y)) * ((x2 * x2) + (y2 * y2)));
            if (sqrt > 1.0E-8f && ((x * x2) + (y * y2)) / sqrt < -0.1f) {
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

    /* JADX WARN: Removed duplicated region for block: B:27:0x00f0 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00f1 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final boolean clear(java.util.List<com.example.xie.workbench.writing.PenPoint> r21, java.util.List<com.example.xie.workbench.writing.ChineseStrokeConnector.Info> r22, int r23, float r24, java.util.List<com.example.xie.workbench.writing.PenPoint>[] r25, boolean r26) {
        /*
            Method dump skipped, instructions count: 305
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.writing.ChineseStrokeConnector.clear(java.util.List, java.util.List, int, float, java.util.List[], boolean):boolean");
    }

    private final List<PenPoint> trim(List<PenPoint> p, float allowance) {
        float length = length(p);
        float min = Math.min(allowance, 0.2f * length);
        ArrayList arrayList = new ArrayList();
        int size = p.size();
        float f = 0.0f;
        for (int i = 1; i < size; i++) {
            PenPoint penPoint = p.get(i - 1);
            PenPoint penPoint2 = p.get(i);
            float distance = distance(penPoint, penPoint2);
            if (distance > 0.0f && f + distance > min) {
                float f2 = length - min;
                if (f < f2) {
                    float max = Math.max(0.0f, (min - f) / distance);
                    float min2 = Math.min(1.0f, (f2 - f) / distance);
                    if (arrayList.isEmpty()) {
                        arrayList.add(new PenPoint(penPoint.getX() + ((penPoint2.getX() - penPoint.getX()) * max), penPoint.getY() + ((penPoint2.getY() - penPoint.getY()) * max)));
                    }
                    arrayList.add(new PenPoint(penPoint.getX() + ((penPoint2.getX() - penPoint.getX()) * min2), penPoint.getY() + ((penPoint2.getY() - penPoint.getY()) * min2)));
                }
            }
            f += distance;
        }
        return arrayList;
    }

    private final boolean touches(List<PenPoint> p, PenPoint a, PenPoint b, float clearance) {
        Iterable until = RangesKt.until(1, p.size());
        if ((until instanceof Collection) && ((Collection) until).isEmpty()) {
            return false;
        }
        Iterator it = until.iterator();
        while (it.hasNext()) {
            int nextInt = ((IntIterator) it).nextInt();
            if (INSTANCE.segmentDistance(p.get(nextInt - 1), p.get(nextInt), a, b) < clearance) {
                return true;
            }
        }
        return false;
    }

    private final float cross(PenPoint a, PenPoint b, PenPoint c) {
        return ((b.getX() - a.getX()) * (c.getY() - a.getY())) - ((b.getY() - a.getY()) * (c.getX() - a.getX()));
    }

    private final float segmentDistance(PenPoint a, PenPoint b, PenPoint c, PenPoint d) {
        float cross = cross(a, b, c);
        float cross2 = cross(a, b, d);
        float cross3 = cross(c, d, a);
        float cross4 = cross(c, d, b);
        if (((cross > 0.0f || cross2 < 0.0f) && (cross < 0.0f || cross2 > 0.0f)) || (((cross3 > 0.0f || cross4 < 0.0f) && (cross3 < 0.0f || cross4 > 0.0f)) || Math.max(a.getX(), b.getX()) < Math.min(c.getX(), d.getX()) || Math.max(c.getX(), d.getX()) < Math.min(a.getX(), b.getX()) || Math.max(a.getY(), b.getY()) < Math.min(c.getY(), d.getY()) || Math.max(c.getY(), d.getY()) < Math.min(a.getY(), b.getY()))) {
            return Math.min(Math.min(pointSegment(a, c, d), pointSegment(b, c, d)), Math.min(pointSegment(c, a, b), pointSegment(d, a, b)));
        }
        return 0.0f;
    }

    private final float pointSegment(PenPoint p, PenPoint a, PenPoint b) {
        float x = b.getX() - a.getX();
        float y = b.getY() - a.getY();
        float f = (x * x) + (y * y);
        float coerceIn = f >= 1.0E-8f ? RangesKt.coerceIn((((p.getX() - a.getX()) * x) + ((p.getY() - a.getY()) * y)) / f, 0.0f, 1.0f) : 0.0f;
        float x2 = p.getX() - (a.getX() + (x * coerceIn));
        float y2 = p.getY() - (a.getY() + (y * coerceIn));
        return (float) Math.sqrt((x2 * x2) + (y2 * y2));
    }

    private final float distance(PenPoint a, PenPoint b) {
        float x = a.getX() - b.getX();
        float y = a.getY() - b.getY();
        return (float) Math.sqrt((x * x) + (y * y));
    }
}
