package com.example.xie.workbench.writing;

import com.google.android.gms.common.Scopes;
import com.google.mlkit.common.MlKitException;
import com.tom_roush.fontbox.ttf.OpenTypeScript;
import com.tom_roush.pdfbox.contentstream.operator.OperatorName;
import com.tom_roush.pdfbox.pdmodel.common.PDPageLabelRange;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.comparisons.ComparisonsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import org.bouncycastle.i18n.ErrorBundle;
import org.opencv.imgcodecs.Imgcodecs;

/* JADX INFO: compiled from: ChineseJoinPlanner.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\bÁ\u0002\u0018\u00002\u00020\u0001:\b[\\]^_`abB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0000¢\u0006\u0002\b\tJ\u0018\u0010\n\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0002J\u0018\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0002J%\u0010\f\u001a\u0004\u0018\u00010\u00072\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0000¢\u0006\u0002\b\u0011J\u0016\u0010\u0012\u001a\u00020\u00132\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\u000eH\u0002J\u001c\u0010\u0014\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002J \u0010\u0015\u001a\u0004\u0018\u00010\u00072\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\u000e2\u0006\u0010\u0016\u001a\u00020\u0010H\u0002J>\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00182\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u000e2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00070\u000e2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u000eH\u0002J \u0010\u001a\u001a\u00020\u00102\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u0005H\u0002J \u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010\u000f\u001a\u00020 H\u0002JT\u0010!\u001a\u0004\u0018\u00010\"2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001d0\u000e2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020%2\u0006\u0010'\u001a\u00020\u00052\u0006\u0010(\u001a\u00020 2\u0006\u0010)\u001a\u00020*2\n\b\u0002\u0010+\u001a\u0004\u0018\u00010,2\b\b\u0002\u0010-\u001a\u00020.J \u0010/\u001a\u0002002\u0006\u00101\u001a\u00020\u001d2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010'\u001a\u00020\u0005H\u0002J\u0018\u00102\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u0002002\u0006\u0010\b\u001a\u000200H\u0002J:\u00103\u001a\u0004\u0018\u0001042\u0006\u00105\u001a\u00020\u001d2\u0006\u00106\u001a\u00020\u00102\u0006\u00107\u001a\u00020 2\u0006\u0010'\u001a\u00020\u00052\u0006\u00108\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0005H\u0002J8\u00109\u001a\u0004\u0018\u00010:2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001d0\u000e2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020%2\u0006\u0010;\u001a\u00020:2\u0006\u0010'\u001a\u00020\u0005H\u0002J,\u0010<\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u000e2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u000e2\u0006\u0010=\u001a\u00020\u0005H\u0002J\u0018\u0010+\u001a\u00020>2\u0006\u0010?\u001a\u00020@2\u0006\u0010A\u001a\u00020\u0005H\u0002J8\u0010B\u001a\u00020@2\u0006\u0010)\u001a\u00020*2\u0006\u0010;\u001a\u00020:2\u0006\u0010'\u001a\u00020\u00052\u0006\u0010(\u001a\u00020 2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020%H\u0002Jt\u0010C\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u000e2\u0006\u0010$\u001a\u00020\u001d2\u0006\u0010&\u001a\u00020\u001d2\u0006\u0010'\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010D\u001a\u00020\u00052\u0006\u0010E\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u00052\u0006\u0010F\u001a\u00020\u00052\u0006\u0010G\u001a\u00020\u00052\u0006\u0010H\u001a\u00020\u00052\b\u00106\u001a\u0004\u0018\u00010\u00072\b\u0010I\u001a\u0004\u0018\u00010\u0007H\u0002J0\u0010J\u001a\u00020\u001d2\u0006\u00105\u001a\u00020\u001d2\u0006\u0010K\u001a\u00020\u00072\u0006\u00106\u001a\u00020\u00102\u0006\u0010'\u001a\u00020\u00052\u0006\u0010L\u001a\u00020\u0005H\u0002J(\u0010M\u001a\u00020\u001d2\u0006\u00105\u001a\u00020\u001d2\u0006\u0010N\u001a\u00020\u00072\u0006\u0010'\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020 H\u0002J \u0010O\u001a\u00020\u00052\u0006\u0010P\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0002J(\u0010Q\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010;\u001a\u00020\u00072\u0006\u0010R\u001a\u00020\u0007H\u0002JL\u0010S\u001a\u00020T2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00070\u000e2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001d0\u000e2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020%2\u0006\u0010\u0006\u001a\u00020\u001d2\u0006\u0010\b\u001a\u00020\u001d2\u0006\u0010'\u001a\u00020\u0005H\u0002J\u0016\u0010U\u001a\u00020V2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\u000eH\u0002J\u0010\u0010W\u001a\u00020\u00052\u0006\u0010X\u001a\u00020\u0005H\u0002J\u001e\u0010Y\u001a\u00020\u00052\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\u000e2\u0006\u0010'\u001a\u00020\u0005H\u0002J.\u0010Z\u001a\u00020\u00052\u000e\u0010$\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u000e2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\u000e2\u0006\u0010'\u001a\u00020\u0005H\u0002¨\u0006c"}, m444d2 = {"Lcom/example/xie/workbench/writing/ChineseJoinPlanner;", "", "<init>", "()V", "distance", "", PDPageLabelRange.STYLE_LETTERS_LOWER, "Lcom/example/xie/workbench/writing/PenPoint;", OperatorName.CLOSE_FILL_NON_ZERO_AND_STROKE, "distance$app", "dot", "sub", "tangent", "points", "", "end", "", "tangent$app", "arc", "", "angle", "segment", "last", "angles", "Lkotlin/Pair;", "bridge", "near", "t", "slice", "Lcom/example/xie/workbench/writing/PenStroke;", OperatorName.CLOSE_AND_STROKE, "start", "", "plan", "Lcom/example/xie/workbench/writing/ChineseJoinPlanner$Plan;", "strokes", "previous", "Lcom/example/xie/workbench/writing/ChineseJoinPlanner$Trace;", "current", "size", "salt", "e", "Lcom/example/xie/workbench/writing/WritingEffects;", Scopes.PROFILE, "Lcom/example/xie/workbench/writing/UserCursiveProfile;", "pair", "", "kind", "Lcom/example/xie/workbench/writing/ChineseJoinPlanner$Kind;", "stroke", "pairPreference", "shapeEndpoint", "Lcom/example/xie/workbench/writing/ChineseJoinPlanner$Endpoint;", "source", "outgoing", "firstIndex", "chord", "prepareTransition", "Lcom/example/xie/workbench/writing/ChineseJoinPlanner$Candidate;", OperatorName.CURVE_TO, "penetration", "clearance", "Lcom/example/xie/workbench/writing/ChineseJoinPlanner$Profile;", "style", "Lcom/example/xie/workbench/writing/ChineseCursiveConnectionStyle;", "dy", "resolve", "build", "liftScale", "peak", "outScale", "inScale", "liftRandom", "incoming", "rotate", "opposite", "preference", "extend", "entry", "pointDistance", "p", "segmentDistance", OperatorName.SET_LINE_DASHPATTERN, "collision", "Lcom/example/xie/workbench/writing/ChineseJoinPlanner$Collision;", ErrorBundle.SUMMARY_ENTRY, "Lcom/example/xie/workbench/writing/ChineseJoinPlanner$Summary;", "clamp", OperatorName.CURVE_TO_REPLICATE_INITIAL_POINT, "straightPenalty", "railPenalty", "Trace", "Plan", "Candidate", "Profile", "Collision", "Kind", "Endpoint", "Summary", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final class ChineseJoinPlanner {
    public static final int $stable = 0;
    public static final ChineseJoinPlanner INSTANCE = new ChineseJoinPlanner();

    /* JADX INFO: compiled from: ChineseJoinPlanner.kt */
    @Metadata(m443d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, m444d2 = {"Lcom/example/xie/workbench/writing/ChineseJoinPlanner$Kind;", "", "<init>", "(Ljava/lang/String;I)V", OpenTypeScript.UNKNOWN, "Dot", "Horizontal", "Vertical", "LeftFalling", "RightFalling", "Turning", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    private enum Kind {
        Unknown,
        Dot,
        Horizontal,
        Vertical,
        LeftFalling,
        RightFalling,
        Turning;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<Kind> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: ChineseJoinPlanner.kt */
    @Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ChineseCursiveConnectionStyle.values().length];
            try {
                iArr[ChineseCursiveConnectionStyle.DownwardDipAndLift.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ChineseCursiveConnectionStyle.UpwardLiftAndFall.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ChineseCursiveConnectionStyle.ShortLink.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ChineseCursiveConnectionStyle.LongArc.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ChineseCursiveConnectionStyle.GentleS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[ChineseCursiveConnectionStyle.SmoothTransition.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[ChineseCursiveConnectionStyle.LowSweep.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[ChineseCursiveConnectionStyle.HighSkim.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[ChineseCursiveConnectionStyle.OutwardSwingReturn.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[ChineseCursiveConnectionStyle.InwardThenOutward.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[ChineseCursiveConnectionStyle.LightBackstroke.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[ChineseCursiveConnectionStyle.DiagonalLead.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: compiled from: ChineseJoinPlanner.kt */
    @Metadata(m443d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b#\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001By\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\u0011\u0010)\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bHÆ\u0003J\t\u0010*\u001a\u00020\u000eHÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\fHÆ\u0003J\u0083\u0001\u0010-\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\fHÆ\u0001J\u0013\u0010.\u001a\u00020\u000e2\b\u0010/\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00100\u001a\u00020\u0003HÖ\u0001J\t\u00101\u001a\u000202HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0014R\u0019\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b!\u0010 ¨\u00063"}, m444d2 = {"Lcom/example/xie/workbench/writing/ChineseJoinPlanner$Trace;", "", "start", "", "end", "entry", "exit", "exitPointStart", "entryPointEnd", "incomingStart", "incoming", "", "Lcom/example/xie/workbench/writing/PenPoint;", "rotateContour", "", "outgoingTangent", "incomingTangent", "<init>", "(IIIIIIILjava/util/List;ZLcom/example/xie/workbench/writing/PenPoint;Lcom/example/xie/workbench/writing/PenPoint;)V", "getStart", "()I", "getEnd", "getEntry", "getExit", "getExitPointStart", "getEntryPointEnd", "getIncomingStart", "getIncoming", "()Ljava/util/List;", "getRotateContour", "()Z", "getOutgoingTangent", "()Lcom/example/xie/workbench/writing/PenPoint;", "getIncomingTangent", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "other", "hashCode", "toString", "", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    public static final /* data */ class Trace {
        public static final int $stable = 8;
        private final int end;
        private final int entry;
        private final int entryPointEnd;
        private final int exit;
        private final int exitPointStart;
        private final List<PenPoint> incoming;
        private final int incomingStart;
        private final PenPoint incomingTangent;
        private final PenPoint outgoingTangent;
        private final boolean rotateContour;
        private final int start;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Trace copy$default(Trace trace, int i, int i2, int i3, int i4, int i5, int i6, int i7, List list, boolean z, PenPoint penPoint, PenPoint penPoint2, int i8, Object obj) {
            if ((i8 & 1) != 0) {
                i = trace.start;
            }
            if ((i8 & 2) != 0) {
                i2 = trace.end;
            }
            if ((i8 & 4) != 0) {
                i3 = trace.entry;
            }
            if ((i8 & 8) != 0) {
                i4 = trace.exit;
            }
            if ((i8 & 16) != 0) {
                i5 = trace.exitPointStart;
            }
            if ((i8 & 32) != 0) {
                i6 = trace.entryPointEnd;
            }
            if ((i8 & 64) != 0) {
                i7 = trace.incomingStart;
            }
            if ((i8 & 128) != 0) {
                list = trace.incoming;
            }
            if ((i8 & 256) != 0) {
                z = trace.rotateContour;
            }
            if ((i8 & 512) != 0) {
                penPoint = trace.outgoingTangent;
            }
            if ((i8 & 1024) != 0) {
                penPoint2 = trace.incomingTangent;
            }
            PenPoint penPoint3 = penPoint;
            PenPoint penPoint4 = penPoint2;
            List list2 = list;
            boolean z2 = z;
            int i9 = i6;
            int i10 = i7;
            int i11 = i5;
            int i12 = i3;
            return trace.copy(i, i2, i12, i4, i11, i9, i10, list2, z2, penPoint3, penPoint4);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getStart() {
            return this.start;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final PenPoint getOutgoingTangent() {
            return this.outgoingTangent;
        }

        /* JADX INFO: renamed from: component11, reason: from getter */
        public final PenPoint getIncomingTangent() {
            return this.incomingTangent;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getEnd() {
            return this.end;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getEntry() {
            return this.entry;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getExit() {
            return this.exit;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final int getExitPointStart() {
            return this.exitPointStart;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final int getEntryPointEnd() {
            return this.entryPointEnd;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final int getIncomingStart() {
            return this.incomingStart;
        }

        public final List<PenPoint> component8() {
            return this.incoming;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final boolean getRotateContour() {
            return this.rotateContour;
        }

        public final Trace copy(int start, int end, int entry, int exit, int exitPointStart, int entryPointEnd, int incomingStart, List<PenPoint> incoming, boolean rotateContour, PenPoint outgoingTangent, PenPoint incomingTangent) {
            return new Trace(start, end, entry, exit, exitPointStart, entryPointEnd, incomingStart, incoming, rotateContour, outgoingTangent, incomingTangent);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Trace)) {
                return false;
            }
            Trace trace = (Trace) other;
            return this.start == trace.start && this.end == trace.end && this.entry == trace.entry && this.exit == trace.exit && this.exitPointStart == trace.exitPointStart && this.entryPointEnd == trace.entryPointEnd && this.incomingStart == trace.incomingStart && Intrinsics.areEqual(this.incoming, trace.incoming) && this.rotateContour == trace.rotateContour && Intrinsics.areEqual(this.outgoingTangent, trace.outgoingTangent) && Intrinsics.areEqual(this.incomingTangent, trace.incomingTangent);
        }

        public int hashCode() {
            int iHashCode = ((((((((((((Integer.hashCode(this.start) * 31) + Integer.hashCode(this.end)) * 31) + Integer.hashCode(this.entry)) * 31) + Integer.hashCode(this.exit)) * 31) + Integer.hashCode(this.exitPointStart)) * 31) + Integer.hashCode(this.entryPointEnd)) * 31) + Integer.hashCode(this.incomingStart)) * 31;
            List<PenPoint> list = this.incoming;
            int iHashCode2 = (((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + Boolean.hashCode(this.rotateContour)) * 31;
            PenPoint penPoint = this.outgoingTangent;
            int iHashCode3 = (iHashCode2 + (penPoint == null ? 0 : penPoint.hashCode())) * 31;
            PenPoint penPoint2 = this.incomingTangent;
            return iHashCode3 + (penPoint2 != null ? penPoint2.hashCode() : 0);
        }

        public String toString() {
            return "Trace(start=" + this.start + ", end=" + this.end + ", entry=" + this.entry + ", exit=" + this.exit + ", exitPointStart=" + this.exitPointStart + ", entryPointEnd=" + this.entryPointEnd + ", incomingStart=" + this.incomingStart + ", incoming=" + this.incoming + ", rotateContour=" + this.rotateContour + ", outgoingTangent=" + this.outgoingTangent + ", incomingTangent=" + this.incomingTangent + ")";
        }

        public Trace(int i, int i2, int i3, int i4, int i5, int i6, int i7, List<PenPoint> list, boolean z, PenPoint penPoint, PenPoint penPoint2) {
            this.start = i;
            this.end = i2;
            this.entry = i3;
            this.exit = i4;
            this.exitPointStart = i5;
            this.entryPointEnd = i6;
            this.incomingStart = i7;
            this.incoming = list;
            this.rotateContour = z;
            this.outgoingTangent = penPoint;
            this.incomingTangent = penPoint2;
        }

        public /* synthetic */ Trace(int i, int i2, int i3, int i4, int i5, int i6, int i7, List list, boolean z, PenPoint penPoint, PenPoint penPoint2, int i8, DefaultConstructorMarker defaultConstructorMarker) {
            this(i, i2, i3, i4, (i8 & 16) != 0 ? 0 : i5, (i8 & 32) != 0 ? Integer.MAX_VALUE : i6, (i8 & 64) != 0 ? 0 : i7, (i8 & 128) != 0 ? null : list, (i8 & 256) != 0 ? false : z, (i8 & 512) != 0 ? null : penPoint, (i8 & 1024) != 0 ? null : penPoint2);
        }

        public final int getEnd() {
            return this.end;
        }

        public final int getEntry() {
            return this.entry;
        }

        public final int getExit() {
            return this.exit;
        }

        public final int getExitPointStart() {
            return this.exitPointStart;
        }

        public final int getStart() {
            return this.start;
        }

        public final int getEntryPointEnd() {
            return this.entryPointEnd;
        }

        public final List<PenPoint> getIncoming() {
            return this.incoming;
        }

        public final int getIncomingStart() {
            return this.incomingStart;
        }

        public final PenPoint getIncomingTangent() {
            return this.incomingTangent;
        }

        public final PenPoint getOutgoingTangent() {
            return this.outgoingTangent;
        }

        public final boolean getRotateContour() {
            return this.rotateContour;
        }
    }

    private ChineseJoinPlanner() {
    }

    /* JADX INFO: compiled from: ChineseJoinPlanner.kt */
    @Metadata(m443d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\t¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\u000f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J\t\u0010$\u001a\u00020\tHÆ\u0003J\t\u0010%\u001a\u00020\tHÆ\u0003J\t\u0010&\u001a\u00020\fHÆ\u0003J\t\u0010'\u001a\u00020\fHÆ\u0003J\t\u0010(\u001a\u00020\u000fHÆ\u0003J\t\u0010)\u001a\u00020\tHÆ\u0003Ji\u0010*\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\tHÆ\u0001J\u0013\u0010+\u001a\u00020\t2\b\u0010,\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010-\u001a\u00020.HÖ\u0001J\t\u0010/\u001a\u000200HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\r\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001cR\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u0010\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0019¨\u00061"}, m444d2 = {"Lcom/example/xie/workbench/writing/ChineseJoinPlanner$Plan;", "", "previous", "Lcom/example/xie/workbench/writing/PenStroke;", "current", "connector", "", "Lcom/example/xie/workbench/writing/PenPoint;", "clear", "", "avoidsSelected", "angle", "", "score", "style", "Lcom/example/xie/workbench/writing/ChineseCursiveConnectionStyle;", "personal", "<init>", "(Lcom/example/xie/workbench/writing/PenStroke;Lcom/example/xie/workbench/writing/PenStroke;Ljava/util/List;ZZFFLcom/example/xie/workbench/writing/ChineseCursiveConnectionStyle;Z)V", "getPrevious", "()Lcom/example/xie/workbench/writing/PenStroke;", "getCurrent", "getConnector", "()Ljava/util/List;", "getClear", "()Z", "getAvoidsSelected", "getAngle", "()F", "getScore", "getStyle", "()Lcom/example/xie/workbench/writing/ChineseCursiveConnectionStyle;", "getPersonal", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "", "toString", "", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    public static final /* data */ class Plan {
        public static final int $stable = 8;
        private final float angle;
        private final boolean avoidsSelected;
        private final boolean clear;
        private final List<PenPoint> connector;
        private final PenStroke current;
        private final boolean personal;
        private final PenStroke previous;
        private final float score;
        private final ChineseCursiveConnectionStyle style;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Plan copy$default(Plan plan, PenStroke penStroke, PenStroke penStroke2, List list, boolean z, boolean z2, float f, float f2, ChineseCursiveConnectionStyle chineseCursiveConnectionStyle, boolean z3, int i, Object obj) {
            if ((i & 1) != 0) {
                penStroke = plan.previous;
            }
            if ((i & 2) != 0) {
                penStroke2 = plan.current;
            }
            if ((i & 4) != 0) {
                list = plan.connector;
            }
            if ((i & 8) != 0) {
                z = plan.clear;
            }
            if ((i & 16) != 0) {
                z2 = plan.avoidsSelected;
            }
            if ((i & 32) != 0) {
                f = plan.angle;
            }
            if ((i & 64) != 0) {
                f2 = plan.score;
            }
            if ((i & 128) != 0) {
                chineseCursiveConnectionStyle = plan.style;
            }
            if ((i & 256) != 0) {
                z3 = plan.personal;
            }
            ChineseCursiveConnectionStyle chineseCursiveConnectionStyle2 = chineseCursiveConnectionStyle;
            boolean z4 = z3;
            float f3 = f;
            float f4 = f2;
            boolean z5 = z2;
            List list2 = list;
            return plan.copy(penStroke, penStroke2, list2, z, z5, f3, f4, chineseCursiveConnectionStyle2, z4);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final PenStroke getPrevious() {
            return this.previous;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final PenStroke getCurrent() {
            return this.current;
        }

        public final List<PenPoint> component3() {
            return this.connector;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getClear() {
            return this.clear;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final boolean getAvoidsSelected() {
            return this.avoidsSelected;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final float getAngle() {
            return this.angle;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final float getScore() {
            return this.score;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final ChineseCursiveConnectionStyle getStyle() {
            return this.style;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final boolean getPersonal() {
            return this.personal;
        }

        public final Plan copy(PenStroke previous, PenStroke current, List<PenPoint> connector, boolean clear, boolean avoidsSelected, float angle, float score, ChineseCursiveConnectionStyle style, boolean personal) {
            Intrinsics.checkNotNullParameter(previous, "previous");
            Intrinsics.checkNotNullParameter(current, "current");
            Intrinsics.checkNotNullParameter(connector, "connector");
            Intrinsics.checkNotNullParameter(style, "style");
            return new Plan(previous, current, connector, clear, avoidsSelected, angle, score, style, personal);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Plan)) {
                return false;
            }
            Plan plan = (Plan) other;
            return Intrinsics.areEqual(this.previous, plan.previous) && Intrinsics.areEqual(this.current, plan.current) && Intrinsics.areEqual(this.connector, plan.connector) && this.clear == plan.clear && this.avoidsSelected == plan.avoidsSelected && Float.compare(this.angle, plan.angle) == 0 && Float.compare(this.score, plan.score) == 0 && this.style == plan.style && this.personal == plan.personal;
        }

        public int hashCode() {
            return (((((((((((((((this.previous.hashCode() * 31) + this.current.hashCode()) * 31) + this.connector.hashCode()) * 31) + Boolean.hashCode(this.clear)) * 31) + Boolean.hashCode(this.avoidsSelected)) * 31) + Float.hashCode(this.angle)) * 31) + Float.hashCode(this.score)) * 31) + this.style.hashCode()) * 31) + Boolean.hashCode(this.personal);
        }

        public String toString() {
            return "Plan(previous=" + this.previous + ", current=" + this.current + ", connector=" + this.connector + ", clear=" + this.clear + ", avoidsSelected=" + this.avoidsSelected + ", angle=" + this.angle + ", score=" + this.score + ", style=" + this.style + ", personal=" + this.personal + ")";
        }

        public Plan(PenStroke previous, PenStroke current, List<PenPoint> connector, boolean z, boolean z2, float f, float f2, ChineseCursiveConnectionStyle style, boolean z3) {
            Intrinsics.checkNotNullParameter(previous, "previous");
            Intrinsics.checkNotNullParameter(current, "current");
            Intrinsics.checkNotNullParameter(connector, "connector");
            Intrinsics.checkNotNullParameter(style, "style");
            this.previous = previous;
            this.current = current;
            this.connector = connector;
            this.clear = z;
            this.avoidsSelected = z2;
            this.angle = f;
            this.score = f2;
            this.style = style;
            this.personal = z3;
        }

        public /* synthetic */ Plan(PenStroke penStroke, PenStroke penStroke2, List list, boolean z, boolean z2, float f, float f2, ChineseCursiveConnectionStyle chineseCursiveConnectionStyle, boolean z3, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(penStroke, penStroke2, list, z, z2, f, f2, chineseCursiveConnectionStyle, (i & 256) != 0 ? false : z3);
        }

        public final boolean getClear() {
            return this.clear;
        }

        public final List<PenPoint> getConnector() {
            return this.connector;
        }

        public final PenStroke getCurrent() {
            return this.current;
        }

        public final PenStroke getPrevious() {
            return this.previous;
        }

        public final float getAngle() {
            return this.angle;
        }

        public final boolean getAvoidsSelected() {
            return this.avoidsSelected;
        }

        public final boolean getPersonal() {
            return this.personal;
        }

        public final float getScore() {
            return this.score;
        }

        public final ChineseCursiveConnectionStyle getStyle() {
            return this.style;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: ChineseJoinPlanner.kt */
    @Metadata(m443d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001a\u001a\u00020\tHÆ\u0003J\t\u0010\u001b\u001a\u00020\u0006HÆ\u0003JE\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020\tHÖ\u0001J\t\u0010!\u001a\u00020\"HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\n\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011¨\u0006#"}, m444d2 = {"Lcom/example/xie/workbench/writing/ChineseJoinPlanner$Candidate;", "", "previous", "Lcom/example/xie/workbench/writing/PenStroke;", "current", "distance", "", "score", "order", "", "preference", "<init>", "(Lcom/example/xie/workbench/writing/PenStroke;Lcom/example/xie/workbench/writing/PenStroke;FFIF)V", "getPrevious", "()Lcom/example/xie/workbench/writing/PenStroke;", "getCurrent", "getDistance", "()F", "getScore", "getOrder", "()I", "getPreference", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    static final /* data */ class Candidate {
        private final PenStroke current;
        private final float distance;
        private final int order;
        private final float preference;
        private final PenStroke previous;
        private final float score;

        public static /* synthetic */ Candidate copy$default(Candidate candidate, PenStroke penStroke, PenStroke penStroke2, float f, float f2, int i, float f3, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                penStroke = candidate.previous;
            }
            if ((i2 & 2) != 0) {
                penStroke2 = candidate.current;
            }
            if ((i2 & 4) != 0) {
                f = candidate.distance;
            }
            if ((i2 & 8) != 0) {
                f2 = candidate.score;
            }
            if ((i2 & 16) != 0) {
                i = candidate.order;
            }
            if ((i2 & 32) != 0) {
                f3 = candidate.preference;
            }
            int i3 = i;
            float f4 = f3;
            return candidate.copy(penStroke, penStroke2, f, f2, i3, f4);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final PenStroke getPrevious() {
            return this.previous;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final PenStroke getCurrent() {
            return this.current;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final float getDistance() {
            return this.distance;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final float getScore() {
            return this.score;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final int getOrder() {
            return this.order;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final float getPreference() {
            return this.preference;
        }

        public final Candidate copy(PenStroke previous, PenStroke current, float distance, float score, int order, float preference) {
            Intrinsics.checkNotNullParameter(previous, "previous");
            Intrinsics.checkNotNullParameter(current, "current");
            return new Candidate(previous, current, distance, score, order, preference);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Candidate)) {
                return false;
            }
            Candidate candidate = (Candidate) other;
            return Intrinsics.areEqual(this.previous, candidate.previous) && Intrinsics.areEqual(this.current, candidate.current) && Float.compare(this.distance, candidate.distance) == 0 && Float.compare(this.score, candidate.score) == 0 && this.order == candidate.order && Float.compare(this.preference, candidate.preference) == 0;
        }

        public int hashCode() {
            return (((((((((this.previous.hashCode() * 31) + this.current.hashCode()) * 31) + Float.hashCode(this.distance)) * 31) + Float.hashCode(this.score)) * 31) + Integer.hashCode(this.order)) * 31) + Float.hashCode(this.preference);
        }

        public String toString() {
            return "Candidate(previous=" + this.previous + ", current=" + this.current + ", distance=" + this.distance + ", score=" + this.score + ", order=" + this.order + ", preference=" + this.preference + ")";
        }

        public Candidate(PenStroke previous, PenStroke current, float f, float f2, int i, float f3) {
            Intrinsics.checkNotNullParameter(previous, "previous");
            Intrinsics.checkNotNullParameter(current, "current");
            this.previous = previous;
            this.current = current;
            this.distance = f;
            this.score = f2;
            this.order = i;
            this.preference = f3;
        }

        public final PenStroke getCurrent() {
            return this.current;
        }

        public final float getDistance() {
            return this.distance;
        }

        public final int getOrder() {
            return this.order;
        }

        public final float getPreference() {
            return this.preference;
        }

        public final PenStroke getPrevious() {
            return this.previous;
        }

        public final float getScore() {
            return this.score;
        }
    }

    /* JADX INFO: compiled from: ChineseJoinPlanner.kt */
    @Metadata(m443d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001BW\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003JY\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020%HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000e¨\u0006&"}, m444d2 = {"Lcom/example/xie/workbench/writing/ChineseJoinPlanner$Profile;", "", "direction", "", "lift", "peak", OperatorName.CLOSE_AND_STROKE, "randomPeak", "randomS", "outgoing", "incoming", "<init>", "(FFFFFFFF)V", "getDirection", "()F", "getLift", "getPeak", "getS", "getRandomPeak", "getRandomS", "getOutgoing", "getIncoming", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    private static final /* data */ class Profile {
        private final float direction;
        private final float incoming;
        private final float lift;
        private final float outgoing;
        private final float peak;
        private final float randomPeak;
        private final float randomS;
        private final float s;

        public Profile() {
            this(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 255, null);
        }

        public static /* synthetic */ Profile copy$default(Profile profile, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, int i, Object obj) {
            if ((i & 1) != 0) {
                f = profile.direction;
            }
            if ((i & 2) != 0) {
                f2 = profile.lift;
            }
            if ((i & 4) != 0) {
                f3 = profile.peak;
            }
            if ((i & 8) != 0) {
                f4 = profile.s;
            }
            if ((i & 16) != 0) {
                f5 = profile.randomPeak;
            }
            if ((i & 32) != 0) {
                f6 = profile.randomS;
            }
            if ((i & 64) != 0) {
                f7 = profile.outgoing;
            }
            if ((i & 128) != 0) {
                f8 = profile.incoming;
            }
            float f9 = f7;
            float f10 = f8;
            float f11 = f5;
            float f12 = f6;
            return profile.copy(f, f2, f3, f4, f11, f12, f9, f10);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final float getDirection() {
            return this.direction;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final float getLift() {
            return this.lift;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final float getPeak() {
            return this.peak;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final float getS() {
            return this.s;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final float getRandomPeak() {
            return this.randomPeak;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final float getRandomS() {
            return this.randomS;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final float getOutgoing() {
            return this.outgoing;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final float getIncoming() {
            return this.incoming;
        }

        public final Profile copy(float direction, float lift, float peak, float s, float randomPeak, float randomS, float outgoing, float incoming) {
            return new Profile(direction, lift, peak, s, randomPeak, randomS, outgoing, incoming);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Profile)) {
                return false;
            }
            Profile profile = (Profile) other;
            return Float.compare(this.direction, profile.direction) == 0 && Float.compare(this.lift, profile.lift) == 0 && Float.compare(this.peak, profile.peak) == 0 && Float.compare(this.s, profile.s) == 0 && Float.compare(this.randomPeak, profile.randomPeak) == 0 && Float.compare(this.randomS, profile.randomS) == 0 && Float.compare(this.outgoing, profile.outgoing) == 0 && Float.compare(this.incoming, profile.incoming) == 0;
        }

        public int hashCode() {
            return (((((((((((((Float.hashCode(this.direction) * 31) + Float.hashCode(this.lift)) * 31) + Float.hashCode(this.peak)) * 31) + Float.hashCode(this.s)) * 31) + Float.hashCode(this.randomPeak)) * 31) + Float.hashCode(this.randomS)) * 31) + Float.hashCode(this.outgoing)) * 31) + Float.hashCode(this.incoming);
        }

        public String toString() {
            return "Profile(direction=" + this.direction + ", lift=" + this.lift + ", peak=" + this.peak + ", s=" + this.s + ", randomPeak=" + this.randomPeak + ", randomS=" + this.randomS + ", outgoing=" + this.outgoing + ", incoming=" + this.incoming + ")";
        }

        public Profile(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8) {
            this.direction = f;
            this.lift = f2;
            this.peak = f3;
            this.s = f4;
            this.randomPeak = f5;
            this.randomS = f6;
            this.outgoing = f7;
            this.incoming = f8;
        }

        public /* synthetic */ Profile(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? 0.0f : f, (i & 2) != 0 ? 1.0f : f2, (i & 4) != 0 ? 0.0f : f3, (i & 8) != 0 ? 0.0f : f4, (i & 16) != 0 ? 0.34f : f5, (i & 32) != 0 ? 0.3f : f6, (i & 64) != 0 ? 1.0f : f7, (i & 128) != 0 ? 1.0f : f8);
        }

        public final float getDirection() {
            return this.direction;
        }

        public final float getLift() {
            return this.lift;
        }

        public final float getPeak() {
            return this.peak;
        }

        public final float getS() {
            return this.s;
        }

        public final float getIncoming() {
            return this.incoming;
        }

        public final float getOutgoing() {
            return this.outgoing;
        }

        public final float getRandomPeak() {
            return this.randomPeak;
        }

        public final float getRandomS() {
            return this.randomS;
        }
    }

    /* JADX INFO: compiled from: ChineseJoinPlanner.kt */
    @Metadata(m443d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, m444d2 = {"Lcom/example/xie/workbench/writing/ChineseJoinPlanner$Collision;", "", "clear", "", "selected", "severity", "", "<init>", "(ZZF)V", "getClear", "()Z", "getSelected", "getSeverity", "()F", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    private static final /* data */ class Collision {
        private final boolean clear;
        private final boolean selected;
        private final float severity;

        public static /* synthetic */ Collision copy$default(Collision collision, boolean z, boolean z2, float f, int i, Object obj) {
            if ((i & 1) != 0) {
                z = collision.clear;
            }
            if ((i & 2) != 0) {
                z2 = collision.selected;
            }
            if ((i & 4) != 0) {
                f = collision.severity;
            }
            return collision.copy(z, z2, f);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getClear() {
            return this.clear;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getSelected() {
            return this.selected;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final float getSeverity() {
            return this.severity;
        }

        public final Collision copy(boolean clear, boolean selected, float severity) {
            return new Collision(clear, selected, severity);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Collision)) {
                return false;
            }
            Collision collision = (Collision) other;
            return this.clear == collision.clear && this.selected == collision.selected && Float.compare(this.severity, collision.severity) == 0;
        }

        public int hashCode() {
            return (((Boolean.hashCode(this.clear) * 31) + Boolean.hashCode(this.selected)) * 31) + Float.hashCode(this.severity);
        }

        public String toString() {
            return "Collision(clear=" + this.clear + ", selected=" + this.selected + ", severity=" + this.severity + ")";
        }

        public Collision(boolean z, boolean z2, float f) {
            this.clear = z;
            this.selected = z2;
            this.severity = f;
        }

        public final boolean getClear() {
            return this.clear;
        }

        public final boolean getSelected() {
            return this.selected;
        }

        public final float getSeverity() {
            return this.severity;
        }
    }

    public final float distance$app(PenPoint a, PenPoint b) {
        Intrinsics.checkNotNullParameter(a, "a");
        Intrinsics.checkNotNullParameter(b, "b");
        float x = b.getX() - a.getX();
        float y = b.getY() - a.getY();
        return (float) Math.sqrt((x * x) + (y * y));
    }

    private final float dot(PenPoint a, PenPoint b) {
        return (a.getX() * b.getX()) + (a.getY() * b.getY());
    }

    private final PenPoint sub(PenPoint a, PenPoint b) {
        return new PenPoint(a.getX() - b.getX(), a.getY() - b.getY());
    }

    public final PenPoint tangent$app(List<PenPoint> points, boolean end) {
        Intrinsics.checkNotNullParameter(points, "points");
        PenPoint penPoint = (PenPoint) (end ? CollectionsKt.last((List) points) : CollectionsKt.first((List) points));
        IntRange intRangeDownTo = end ? RangesKt.downTo(CollectionsKt.getLastIndex(points) - 1, 0) : new IntRange(1, CollectionsKt.getLastIndex(points));
        int first = intRangeDownTo.getFirst();
        int last = intRangeDownTo.getLast();
        int step = intRangeDownTo.getStep();
        if ((step <= 0 || first > last) && (step >= 0 || last > first)) {
            return null;
        }
        while (true) {
            PenPoint penPoint2 = points.get(first);
            PenPoint penPointSub = end ? sub(penPoint, penPoint2) : sub(penPoint2, penPoint);
            float fDistance$app = distance$app(new PenPoint(0.0f, 0.0f), penPointSub);
            if (fDistance$app >= 1.0E-4f) {
                return new PenPoint(penPointSub.getX() / fDistance$app, penPointSub.getY() / fDistance$app);
            }
            if (first == last) {
                return null;
            }
            first += step;
        }
    }

    private final float[] arc(List<PenPoint> points) {
        float[] fArr = new float[points.size()];
        int size = points.size();
        for (int i = 1; i < size; i++) {
            int i2 = i - 1;
            fArr[i] = fArr[i2] + distance$app(points.get(i2), points.get(i));
        }
        return fArr;
    }

    private final float angle(PenPoint a, PenPoint b) {
        if (a == null || b == null) {
            return 180.0f;
        }
        return (float) ((Math.acos(RangesKt.coerceIn(dot(a, b), -1.0f, 1.0f)) * 180.0d) / 3.141592653589793d);
    }

    private final PenPoint segment(List<PenPoint> points, boolean last) {
        IntRange intRangeDownTo = last ? RangesKt.downTo(CollectionsKt.getLastIndex(points), 1) : new IntRange(1, CollectionsKt.getLastIndex(points));
        int first = intRangeDownTo.getFirst();
        int last2 = intRangeDownTo.getLast();
        int step = intRangeDownTo.getStep();
        if ((step <= 0 || first > last2) && (step >= 0 || last2 > first)) {
            return null;
        }
        while (true) {
            int i = first - 1;
            float fDistance$app = distance$app(points.get(i), points.get(first));
            if (fDistance$app >= 1.0E-4f) {
                return new PenPoint((points.get(first).getX() - points.get(i).getX()) / fDistance$app, (points.get(first).getY() - points.get(i).getY()) / fDistance$app);
            }
            if (first == last2) {
                return null;
            }
            first += step;
        }
    }

    private final Pair<Float, Float> angles(List<PenPoint> a, List<PenPoint> bridge, List<PenPoint> b) {
        return TuplesKt.m451to(Float.valueOf(angle(segment(a, true), segment(bridge, false))), Float.valueOf(angle(segment(bridge, true), segment(b, false))));
    }

    private final boolean near(PenPoint a, PenPoint b, float t) {
        return Math.abs(a.getX() - b.getX()) <= t && Math.abs(a.getY() - b.getY()) <= t;
    }

    private final PenStroke slice(PenStroke s, int start, int end) {
        int iCoerceIn = RangesKt.coerceIn(start, 0, s.getPoints().size() - 2);
        int iCoerceIn2 = RangesKt.coerceIn(end, iCoerceIn + 1, CollectionsKt.getLastIndex(s.getPoints()));
        return (iCoerceIn == 0 && iCoerceIn2 == CollectionsKt.getLastIndex(s.getPoints())) ? s : new PenStroke(s.getPoints().subList(iCoerceIn, iCoerceIn2 + 1), null, null, 0, 14, null);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x04cb  */
    public final Plan plan(List<PenStroke> strokes, Trace previous, Trace current, float size, int salt, WritingEffects e, UserCursiveProfile profile, String pair) {
        PenStroke penStroke;
        PenStroke penStroke2;
        PenStroke penStrokeRotate;
        WritingEffects e2 = e;
        Intrinsics.checkNotNullParameter(strokes, "strokes");
        Intrinsics.checkNotNullParameter(previous, "previous");
        Intrinsics.checkNotNullParameter(current, "current");
        Intrinsics.checkNotNullParameter(e2, "e");
        Intrinsics.checkNotNullParameter(pair, "pair");
        List<PenStroke> list = strokes;
        int size2 = list.size();
        int exit = previous.getExit();
        Plan plan = null;
        if (exit >= 0 && exit < size2) {
            int size3 = list.size();
            int entry = current.getEntry();
            if (entry >= 0 && entry < size3 && previous.getExit() < current.getEntry()) {
                PenStroke penStroke3 = strokes.get(previous.getExit());
                PenStroke penStroke4 = strokes.get(current.getEntry());
                if (penStroke3.getPoints().size() >= 2 && penStroke4.getPoints().size() >= 2) {
                    if (e2.getChineseCursiveStyle() != ChineseCursiveConnectionStyle.Auto || profile == null) {
                        penStroke = penStroke4;
                    } else {
                        penStroke = penStroke4;
                        List<PenPoint> listAdapt = profile.adapt(pair, penStroke3, penStroke, size, e2.effectSeed(salt));
                        if (listAdapt != null) {
                            Pair<Float, Float> pairAngles = angles(penStroke3.getPoints(), listAdapt, penStroke.getPoints());
                            if (Math.max(pairAngles.getFirst().floatValue(), pairAngles.getSecond().floatValue()) <= 110.0f) {
                                Collision collision = collision(listAdapt, strokes, previous, current, penStroke3, penStroke, size);
                                if (collision.getClear() && collision.getSelected()) {
                                    return new Plan(penStroke3, penStroke, listAdapt, true, true, Math.max(pairAngles.getFirst().floatValue(), pairAngles.getSecond().floatValue()), 0.0f, ChineseCursiveConnectionStyle.Auto, true);
                                }
                            }
                        }
                    }
                    ArrayList arrayList = new ArrayList();
                    PenStroke penStroke5 = penStroke;
                    plan$candidate(size, previous, penStroke3, arrayList, penStroke3, penStroke5, 0);
                    PenStroke penStroke6 = penStroke3;
                    ArrayList arrayList2 = arrayList;
                    PenStroke penStroke7 = penStroke5;
                    float f = 0.0f;
                    if (previous.getRotateContour() || current.getRotateContour()) {
                        int i = 0;
                        for (Object obj : CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.m451to(Float.valueOf(0.0f), Float.valueOf(0.0f)), TuplesKt.m451to(Float.valueOf(-1.0f), Float.valueOf(-1.0f)), TuplesKt.m451to(Float.valueOf(1.0f), Float.valueOf(1.0f)), TuplesKt.m451to(Float.valueOf(-1.0f), Float.valueOf(1.0f)), TuplesKt.m451to(Float.valueOf(1.0f), Float.valueOf(-1.0f))})) {
                            PenStroke penStroke8 = penStroke6;
                            int i2 = i + 1;
                            if (i < 0) {
                                CollectionsKt.throwIndexOverflow();
                            }
                            Pair pair2 = (Pair) obj;
                            float fFloatValue = ((Number) pair2.component1()).floatValue();
                            float fFloatValue2 = ((Number) pair2.component2()).floatValue();
                            if (current.getRotateContour()) {
                                penStroke2 = penStroke7;
                                penStrokeRotate = INSTANCE.rotate(penStroke7, (PenPoint) CollectionsKt.last((List) penStroke8.getPoints()), false, size, fFloatValue2);
                            } else {
                                penStroke2 = penStroke7;
                                penStrokeRotate = penStroke2;
                            }
                            PenStroke penStrokeRotate2 = previous.getRotateContour() ? INSTANCE.rotate(penStroke8, (PenPoint) CollectionsKt.first((List) penStrokeRotate.getPoints()), true, size, fFloatValue) : penStroke8;
                            if (current.getRotateContour()) {
                                penStrokeRotate = INSTANCE.rotate(penStroke2, (PenPoint) CollectionsKt.last((List) penStrokeRotate2.getPoints()), false, size, fFloatValue2);
                            }
                            ArrayList arrayList3 = arrayList2;
                            plan$candidate(size, previous, penStroke8, arrayList3, penStrokeRotate2, penStrokeRotate, i2);
                            arrayList2 = arrayList3;
                            i = i2;
                            penStroke7 = penStroke2;
                            penStroke6 = penStroke8;
                        }
                    }
                    ArrayList arrayList4 = arrayList2;
                    int i3 = 14;
                    float[] fArr = {0.35f, -0.35f, 1.0f, -1.0f, 0.72f, -0.72f, 1.35f, -1.35f, 1.75f, -1.75f, 1.1f, -1.1f, 1.45f, -1.45f};
                    float[] fArr2 = {0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, -0.58f, -0.58f, 0.58f, 0.58f};
                    float[] fArr3 = {0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.22f, -0.22f, -0.22f, 0.22f};
                    final Comparator comparator = new Comparator() { // from class: com.example.xie.workbench.writing.ChineseJoinPlanner$plan$$inlined$compareBy$1
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.util.Comparator
                        public final int compare(T t, T t2) {
                            return ComparisonsKt.compareValues(Float.valueOf(((ChineseJoinPlanner.Candidate) t).getScore()), Float.valueOf(((ChineseJoinPlanner.Candidate) t2).getScore()));
                        }
                    };
                    Iterator it = CollectionsKt.sortedWith(arrayList4, new Comparator() { // from class: com.example.xie.workbench.writing.ChineseJoinPlanner$plan$$inlined$thenBy$1
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.util.Comparator
                        public final int compare(T t, T t2) {
                            int iCompare = comparator.compare(t, t2);
                            return iCompare != 0 ? iCompare : ComparisonsKt.compareValues(Integer.valueOf(((ChineseJoinPlanner.Candidate) t).getOrder()), Integer.valueOf(((ChineseJoinPlanner.Candidate) t2).getOrder()));
                        }
                    }).iterator();
                    while (it.hasNext()) {
                        Candidate candidatePrepareTransition = prepareTransition(strokes, previous, current, (Candidate) it.next(), size);
                        if (candidatePrepareTransition != null) {
                            int exit2 = (((salt * 397) + previous.getExit()) * 397) + current.getEntry();
                            DesktopRandom desktopRandom = new DesktopRandom(e2.effectSeed(exit2));
                            float fNextDouble = (((float) desktopRandom.nextDouble()) * 0.32f) + 0.84f;
                            float fNextDouble2 = (((float) desktopRandom.nextDouble()) * 0.32f) + 0.84f;
                            float fNextDouble3 = (((float) desktopRandom.nextDouble()) * 0.36f) + 0.82f;
                            float f2 = desktopRandom.nextDouble() < 0.62d ? -1.0f : 1.0f;
                            float fNextDouble4 = (((float) desktopRandom.nextDouble()) * 1.04f) - 0.52f;
                            float fNextDouble5 = (((float) desktopRandom.nextDouble()) * 0.32f) - 0.16f;
                            ChineseCursiveConnectionStyle chineseCursiveConnectionStyleResolve = resolve(e2, candidatePrepareTransition, size, exit2, previous, current);
                            Profile profile2 = profile(chineseCursiveConnectionStyleResolve, (((PenPoint) CollectionsKt.first((List) candidatePrepareTransition.getCurrent().getPoints())).getY() - ((PenPoint) CollectionsKt.last((List) candidatePrepareTransition.getPrevious().getPoints())).getY()) / size);
                            Plan plan2 = plan;
                            int i4 = 0;
                            while (i4 < i3) {
                                int i5 = i4;
                                float[] fArr4 = fArr;
                                ChineseCursiveConnectionStyle chineseCursiveConnectionStyle = chineseCursiveConnectionStyleResolve;
                                float[] fArr5 = fArr3;
                                float f3 = f;
                                float[] fArr6 = fArr2;
                                float f4 = fNextDouble3;
                                List<PenPoint> listBuild = build(candidatePrepareTransition.getPrevious(), candidatePrepareTransition.getCurrent(), size, candidatePrepareTransition.getDistance(), fArr[i4] * (Math.abs(profile2.getDirection()) > 0.01f ? profile2.getDirection() : f2) * profile2.getLift(), RangesKt.coerceIn(profile2.getPeak() + (profile2.getRandomPeak() * fNextDouble4) + fArr2[i4], -0.92f, 0.92f), RangesKt.coerceIn(profile2.getS() + (profile2.getRandomS() * fNextDouble5) + fArr3[i4], -0.55f, 0.55f), profile2.getOutgoing() * fNextDouble, profile2.getIncoming() * fNextDouble2, f4, previous.getOutgoingTangent(), current.getIncomingTangent());
                                if (listBuild != null) {
                                    Pair<Float, Float> pairAngles2 = angles(candidatePrepareTransition.getPrevious().getPoints(), listBuild, candidatePrepareTransition.getCurrent().getPoints());
                                    float fFloatValue3 = pairAngles2.component1().floatValue();
                                    float fFloatValue4 = pairAngles2.component2().floatValue();
                                    float fMax = Math.max(fFloatValue3, fFloatValue4);
                                    if (fMax <= 110.0f) {
                                        Collision collision2 = collision(listBuild, strokes, previous, current, candidatePrepareTransition.getPrevious(), candidatePrepareTransition.getCurrent(), size);
                                        if (collision2.getClear() && collision2.getSelected()) {
                                            float score = candidatePrepareTransition.getScore() + RangesKt.coerceIn((-candidatePrepareTransition.getPreference()) * 0.4f, -0.9f, 0.9f) + ((fMax / 90.0f) * 1.2f) + (((fFloatValue3 + fFloatValue4) / 180.0f) * 0.35f) + (Math.max(f3, (ArraysKt.last(arc(listBuild)) / candidatePrepareTransition.getDistance()) - 1.0f) * 0.55f) + (Math.abs(fArr4[i5] - 1.0f) * 0.12f) + (Math.abs(fArr6[i5]) * 0.08f) + (Math.abs(fArr5[i5]) * 0.06f) + (fArr4[i5] < f3 ? 0.14f : f3) + straightPenalty(listBuild, size) + railPenalty(previous.getIncoming(), listBuild, size) + (collision2.getClear() ? f3 : 8.0f) + (collision2.getSelected() ? f3 : 1.2f) + (collision2.getSeverity() * 1.35f) + (fMax <= 110.0f ? f3 : ((fMax - 110.0f) * 0.25f) + 20.0f);
                                            Plan plan3 = new Plan(candidatePrepareTransition.getPrevious(), candidatePrepareTransition.getCurrent(), listBuild, collision2.getClear(), collision2.getSelected(), fMax, score, chineseCursiveConnectionStyle, false, 256, null);
                                            if (plan2 == null || score < plan2.getScore()) {
                                                plan2 = plan3;
                                            }
                                        }
                                    }
                                }
                                i4 = i5 + 1;
                                f = f3;
                                fArr = fArr4;
                                chineseCursiveConnectionStyleResolve = chineseCursiveConnectionStyle;
                                fArr3 = fArr5;
                                i3 = 14;
                                fNextDouble3 = f4;
                                fArr2 = fArr6;
                            }
                            e2 = e;
                            fArr = fArr;
                            plan = plan2;
                        }
                    }
                }
            }
        }
        return plan;
    }

    private static final void plan$candidate(float f, Trace trace, PenStroke penStroke, List<Candidate> list, PenStroke penStroke2, PenStroke penStroke3, int i) {
        ChineseJoinPlanner chineseJoinPlanner = INSTANCE;
        PenStroke penStrokeExtend = chineseJoinPlanner.extend(penStroke2, (PenPoint) CollectionsKt.first((List) penStroke3.getPoints()), f, trace.getExitPointStart());
        PenPoint penPoint = (PenPoint) CollectionsKt.last((List) penStrokeExtend.getPoints());
        PenPoint penPoint2 = (PenPoint) CollectionsKt.first((List) penStroke3.getPoints());
        PenPoint penPointSub = chineseJoinPlanner.sub(penPoint2, penPoint);
        float fDistance$app = chineseJoinPlanner.distance$app(penPoint, penPoint2);
        if (fDistance$app < Math.max(0.015f, 0.006f * f) || penPointSub.getX() < (-f) * 0.35f || fDistance$app > 2.35f * f) {
            return;
        }
        PenPoint penPoint3 = new PenPoint(penPointSub.getX() / fDistance$app, penPointSub.getY() / fDistance$app);
        PenPoint penPointTangent$app = chineseJoinPlanner.tangent$app(penStrokeExtend.getPoints(), true);
        if (penPointTangent$app == null) {
            penPointTangent$app = new PenPoint(0.0f, 0.0f);
        }
        float fCoerceIn = RangesKt.coerceIn(chineseJoinPlanner.dot(penPointTangent$app, penPoint3), -1.0f, 1.0f);
        PenPoint penPointTangent$app2 = chineseJoinPlanner.tangent$app(penStroke3.getPoints(), false);
        if (penPointTangent$app2 == null) {
            penPointTangent$app2 = new PenPoint(0.0f, 0.0f);
        }
        float fCoerceIn2 = RangesKt.coerceIn(chineseJoinPlanner.dot(penPointTangent$app2, penPoint3), -1.0f, 1.0f);
        float fMax = (float) ((Math.max(Math.acos(fCoerceIn), Math.acos(fCoerceIn2)) * 180.0d) / 3.141592653589793d);
        float fPairPreference = chineseJoinPlanner.pairPreference(chineseJoinPlanner.kind(penStrokeExtend, true, f), chineseJoinPlanner.kind(penStroke3, false, f));
        list.add(new Candidate(penStrokeExtend, penStroke3, fDistance$app, (((((((1.0f - fCoerceIn) * 0.925f) + ((1.0f - fCoerceIn2) * 0.925f)) + ((fDistance$app / f) * 0.3f)) + ((Math.abs(penPointSub.getY()) / f) * 0.08f)) + (Math.max(0, penStrokeExtend.getPoints().size() - penStroke.getPoints().size()) * 0.012f)) + (Math.max(0.0f, fMax - 80.0f) / 45.0f)) - (0.28f * fPairPreference), i, fPairPreference));
    }

    private final Kind kind(PenStroke stroke, boolean end, float size) {
        PenPoint penPointTangent$app = tangent$app(stroke.getPoints(), end);
        if (penPointTangent$app == null) {
            return Kind.Unknown;
        }
        if (ArraysKt.last(arc(stroke.getPoints())) <= Math.max(0.1f, size) * 0.15f) {
            return Kind.Dot;
        }
        if (Math.abs(penPointTangent$app.getX()) >= 0.86f) {
            return Kind.Horizontal;
        }
        if (Math.abs(penPointTangent$app.getY()) >= 0.86f) {
            return Kind.Vertical;
        }
        if (penPointTangent$app.getY() <= 0.12f || penPointTangent$app.getX() >= -0.12f) {
            return (penPointTangent$app.getY() <= 0.12f || penPointTangent$app.getX() <= 0.12f) ? Kind.Turning : Kind.RightFalling;
        }
        return Kind.LeftFalling;
    }

    private final float pairPreference(Kind a, Kind b) {
        if (CollectionsKt.listOf((Object[]) new Kind[]{Kind.Unknown, Kind.Turning}).contains(a) || CollectionsKt.listOf((Object[]) new Kind[]{Kind.Unknown, Kind.Turning}).contains(b)) {
            return 0.0f;
        }
        if (a == Kind.Dot || b == Kind.Dot) {
            return -0.45f;
        }
        if (a == Kind.Horizontal && b == Kind.Horizontal) {
            return 0.62f;
        }
        if (a == Kind.LeftFalling && b == Kind.RightFalling) {
            return 0.72f;
        }
        if (a == Kind.RightFalling && b == Kind.LeftFalling) {
            return 0.14f;
        }
        return a == b ? 0.16f : -0.06f;
    }

    /* JADX INFO: compiled from: ChineseJoinPlanner.kt */
    @Metadata(m443d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m444d2 = {"Lcom/example/xie/workbench/writing/ChineseJoinPlanner$Endpoint;", "", "stroke", "Lcom/example/xie/workbench/writing/PenStroke;", "boundary", "", "<init>", "(Lcom/example/xie/workbench/writing/PenStroke;I)V", "getStroke", "()Lcom/example/xie/workbench/writing/PenStroke;", "getBoundary", "()I", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    private static final /* data */ class Endpoint {
        private final int boundary;
        private final PenStroke stroke;

        public static /* synthetic */ Endpoint copy$default(Endpoint endpoint, PenStroke penStroke, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                penStroke = endpoint.stroke;
            }
            if ((i2 & 2) != 0) {
                i = endpoint.boundary;
            }
            return endpoint.copy(penStroke, i);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final PenStroke getStroke() {
            return this.stroke;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getBoundary() {
            return this.boundary;
        }

        public final Endpoint copy(PenStroke stroke, int boundary) {
            Intrinsics.checkNotNullParameter(stroke, "stroke");
            return new Endpoint(stroke, boundary);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Endpoint)) {
                return false;
            }
            Endpoint endpoint = (Endpoint) other;
            return Intrinsics.areEqual(this.stroke, endpoint.stroke) && this.boundary == endpoint.boundary;
        }

        public int hashCode() {
            return (this.stroke.hashCode() * 31) + Integer.hashCode(this.boundary);
        }

        public String toString() {
            return "Endpoint(stroke=" + this.stroke + ", boundary=" + this.boundary + ")";
        }

        public Endpoint(PenStroke stroke, int i) {
            Intrinsics.checkNotNullParameter(stroke, "stroke");
            this.stroke = stroke;
            this.boundary = i;
        }

        public final int getBoundary() {
            return this.boundary;
        }

        public final PenStroke getStroke() {
            return this.stroke;
        }
    }

    private final Endpoint shapeEndpoint(PenStroke source, boolean outgoing, int firstIndex, float size, PenPoint chord, float distance) {
        PenPoint penPoint;
        PenPoint penPoint2;
        ChineseJoinPlanner chineseJoinPlanner = this;
        List<PenPoint> points = source.getPoints();
        int lastIndex = CollectionsKt.getLastIndex(points);
        int iCoerceAtLeast = outgoing ? RangesKt.coerceAtLeast(firstIndex, 0) : 0;
        Endpoint endpoint = new Endpoint(source, outgoing ? lastIndex : 0);
        if (!chineseJoinPlanner.near(points.get(iCoerceAtLeast), points.get(lastIndex), Math.max(0.001f, 8.0E-4f * size))) {
            PenPoint penPointTangent$app = chineseJoinPlanner.tangent$app(points, outgoing);
            if (penPointTangent$app == null) {
                return null;
            }
            float f = 1.0f;
            float fAcos = (float) ((Math.acos(RangesKt.coerceIn(chineseJoinPlanner.dot(penPointTangent$app, chord), -1.0f, 1.0f)) * 180.0d) / 3.141592653589793d);
            if (fAcos > 145.0f) {
                return null;
            }
            if (fAcos >= 8.0f && lastIndex - iCoerceAtLeast >= 2) {
                float fMin = Math.min(Math.min(0.11f * size, distance * 0.25f), ArraysKt.last(chineseJoinPlanner.arc(points.subList(iCoerceAtLeast, points.size()))) * 0.35f);
                if (fMin >= 0.015f * size) {
                    float fMin2 = Math.min(0.42f, (fAcos / 125.0f) * 0.5f);
                    float f2 = 1.0f - fMin2;
                    PenPoint penPoint3 = new PenPoint((penPointTangent$app.getX() * f2) + (chord.getX() * fMin2), (penPointTangent$app.getY() * f2) + (chord.getY() * fMin2));
                    float fDistance$app = 0.0f;
                    float fDistance$app2 = chineseJoinPlanner.distance$app(new PenPoint(0.0f, 0.0f), penPoint3);
                    if (fDistance$app2 < 0.001f) {
                        return null;
                    }
                    PenPoint penPoint4 = new PenPoint(penPoint3.getX() / fDistance$app2, penPoint3.getY() / fDistance$app2);
                    List mutableList = CollectionsKt.toMutableList((Collection) points);
                    int boundary = endpoint.getBoundary();
                    IntRange intRangeDownTo = outgoing ? RangesKt.downTo(lastIndex - 1, iCoerceAtLeast + 1) : RangesKt.until(1, lastIndex);
                    int first = intRangeDownTo.getFirst();
                    int last = intRangeDownTo.getLast();
                    int step = intRangeDownTo.getStep();
                    if ((step > 0 && first <= last) || (step < 0 && last <= first)) {
                        while (true) {
                            if (outgoing) {
                                penPoint = points.get(first);
                                penPoint2 = points.get(first + 1);
                            } else {
                                penPoint = points.get(first - 1);
                                penPoint2 = points.get(first);
                            }
                            fDistance$app += chineseJoinPlanner.distance$app(penPoint, penPoint2);
                            if (fDistance$app >= fMin) {
                                break;
                            }
                            float f3 = f - (fDistance$app / fMin);
                            float f4 = fDistance$app * f3 * f3;
                            float f5 = outgoing ? -1.0f : f;
                            float x = (penPoint4.getX() - penPointTangent$app.getX()) * f4 * f5;
                            float y = (penPoint4.getY() - penPointTangent$app.getY()) * f4 * f5;
                            float fSqrt = (float) Math.sqrt((x * x) + (y * y));
                            float fMin3 = Math.min(0.3f, 0.025f * size);
                            if (fSqrt > fMin3) {
                                float f6 = fMin3 / fSqrt;
                                x *= f6;
                                y *= f6;
                            }
                            mutableList.set(first, new PenPoint(points.get(first).getX() + x, points.get(first).getY() + y));
                            boundary = outgoing ? first - 1 : first + 1;
                            if (first == last) {
                                break;
                            }
                            first += step;
                            chineseJoinPlanner = this;
                            f = f;
                        }
                    }
                    if (boundary != endpoint.getBoundary()) {
                        return new Endpoint(PenStroke.copy$default(source, mutableList, null, null, 0, 14, null), boundary);
                    }
                }
            }
        }
        return endpoint;
    }

    private final Candidate prepareTransition(List<PenStroke> strokes, Trace previous, Trace current, Candidate c, float size) {
        Endpoint endpoint;
        PenPoint penPoint = (PenPoint) CollectionsKt.last((List) c.getPrevious().getPoints());
        PenPoint penPoint2 = (PenPoint) CollectionsKt.first((List) c.getCurrent().getPoints());
        float fDistance$app = distance$app(penPoint, penPoint2);
        if (fDistance$app < 1.0E-4f) {
            return null;
        }
        PenPoint penPoint3 = new PenPoint((penPoint2.getX() - penPoint.getX()) / fDistance$app, (penPoint2.getY() - penPoint.getY()) / fDistance$app);
        if (c.getPrevious().getPoints().size() == strokes.get(previous.getExit()).getPoints().size()) {
            endpoint = shapeEndpoint(c.getPrevious(), true, previous.getExitPointStart(), size, penPoint3, fDistance$app);
            if (endpoint == null) {
                return null;
            }
        } else {
            endpoint = new Endpoint(c.getPrevious(), CollectionsKt.getLastIndex(c.getPrevious().getPoints()));
        }
        Endpoint endpointShapeEndpoint = shapeEndpoint(c.getCurrent(), false, 0, size, penPoint3, fDistance$app);
        if (endpointShapeEndpoint == null) {
            return null;
        }
        float fMax = Math.max(0.045f, Math.min(0.12f, 0.008f * size));
        int iMin = Math.min(strokes.size(), current.getEnd());
        for (int iCoerceAtLeast = RangesKt.coerceAtLeast(previous.getStart(), 0); iCoerceAtLeast < iMin; iCoerceAtLeast++) {
            if (iCoerceAtLeast != previous.getExit() && iCoerceAtLeast != current.getEntry()) {
                if (endpoint.getBoundary() < CollectionsKt.getLastIndex(endpoint.getStroke().getPoints()) && prepareTransition$worsened(fMax, endpoint.getStroke(), c.getPrevious(), endpoint.getBoundary(), CollectionsKt.getLastIndex(endpoint.getStroke().getPoints()), strokes.get(iCoerceAtLeast))) {
                    return null;
                }
                if (endpointShapeEndpoint.getBoundary() > 0 && prepareTransition$worsened(fMax, endpointShapeEndpoint.getStroke(), c.getCurrent(), 0, endpointShapeEndpoint.getBoundary(), strokes.get(iCoerceAtLeast))) {
                    return null;
                }
            }
        }
        return Candidate.copy$default(c, endpoint.getStroke(), endpointShapeEndpoint.getStroke(), 0.0f, 0.0f, 0, 0.0f, 60, null);
    }

    private static final boolean prepareTransition$worsened(float f, PenStroke penStroke, PenStroke penStroke2, int i, int i2, PenStroke penStroke3) {
        ChineseJoinPlanner chineseJoinPlanner = INSTANCE;
        int i3 = i2 + 1;
        float fPenetration = chineseJoinPlanner.penetration(penStroke.getPoints().subList(i, i3), penStroke3.getPoints(), f);
        if (fPenetration <= 0.0f) {
            return false;
        }
        float fPenetration2 = chineseJoinPlanner.penetration(penStroke2.getPoints().subList(i, i3), penStroke3.getPoints(), f);
        return fPenetration2 <= 0.0f || fPenetration > fPenetration2 + 0.05f;
    }

    private final float penetration(List<PenPoint> a, List<PenPoint> b, float clearance) {
        int size = a.size();
        float fMax = 0.0f;
        for (int i = 1; i < size; i++) {
            int size2 = b.size();
            for (int i2 = 1; i2 < size2; i2++) {
                float fSegmentDistance = segmentDistance(a.get(i - 1), a.get(i), b.get(i2 - 1), b.get(i2));
                if (fSegmentDistance < clearance) {
                    fMax = Math.max(fMax, (clearance - fSegmentDistance) / Math.max(1.0E-4f, clearance));
                }
            }
        }
        return fMax;
    }

    private final Profile profile(ChineseCursiveConnectionStyle style, float dy) {
        float f;
        switch (WhenMappings.$EnumSwitchMapping$0[style.ordinal()]) {
            case 1:
                return new Profile(-1.0f, 1.18f, 0.24f, 0.08f, 0.0f, 0.0f, 0.0f, 0.0f, 240, null);
            case 2:
                return new Profile(1.0f, 1.12f, -0.24f, -0.07f, 0.0f, 0.0f, 0.0f, 0.0f, 240, null);
            case 3:
                return new Profile(0.0f, 0.72f, 0.0f, 0.0f, 0.18f, 0.16f, 0.78f, 0.78f, 13, null);
            case 4:
                return new Profile(0.0f, 1.58f, 0.0f, 0.0f, 0.24f, 0.0f, 1.16f, 1.16f, 45, null);
            case 5:
                return new Profile(0.0f, 0.86f, 0.0f, 0.34f, 0.0f, 0.12f, 0.0f, 0.0f, 213, null);
            case 6:
                return new Profile(0.0f, 0.86f, 0.0f, 0.0f, 0.12f, 0.08f, 0.0f, 0.0f, MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR, null);
            case 7:
                return new Profile(-1.0f, 1.28f, -0.16f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, Imgcodecs.IMWRITE_PNG_ALL_FILTERS, null);
            case 8:
                return new Profile(1.0f, 1.22f, 0.16f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, Imgcodecs.IMWRITE_PNG_ALL_FILTERS, null);
            case 9:
                return new Profile(0.0f, 1.36f, -0.46f, 0.11f, 0.16f, 0.0f, 1.14f, 0.9f, 33, null);
            case 10:
                return new Profile(0.0f, 0.96f, 0.42f, -0.27f, 0.16f, 0.0f, 0.84f, 1.13f, 33, null);
            case 11:
                return new Profile(0.0f, 0.8f, 0.58f, 0.15f, 0.14f, 0.0f, 1.24f, 0.86f, 33, null);
            case 12:
                if (dy > 0.02f) {
                    f = -1.0f;
                } else {
                    f = dy < -0.02f ? 1.0f : 0.0f;
                }
                return new Profile(f, 0.76f, -0.3f, 0.0f, 0.12f, 0.1f, 0.92f, 0.92f, 8, null);
            default:
                return new Profile(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 255, null);
        }
    }

    private final ChineseCursiveConnectionStyle resolve(WritingEffects e, Candidate c, float size, int salt, Trace previous, Trace current) {
        if (e.getChineseCursiveStyle() == ChineseCursiveConnectionStyle.RandomMix) {
            return ChineseCursiveConnectionStyle.getEntries().get(new DesktopRandom(e.effectSeed(salt ^ 1671252593)).next(12) + 1);
        }
        if (e.getChineseCursiveStyle() != ChineseCursiveConnectionStyle.Auto) {
            return e.getChineseCursiveStyle();
        }
        PenPoint penPoint = (PenPoint) CollectionsKt.last((List) c.getPrevious().getPoints());
        PenPoint penPoint2 = (PenPoint) CollectionsKt.first((List) c.getCurrent().getPoints());
        PenPoint penPoint3 = new PenPoint((penPoint2.getX() - penPoint.getX()) / c.getDistance(), (penPoint2.getY() - penPoint.getY()) / c.getDistance());
        PenPoint outgoingTangent = previous.getOutgoingTangent();
        if (outgoingTangent == null && (outgoingTangent = tangent$app(c.getPrevious().getPoints(), true)) == null) {
            outgoingTangent = penPoint3;
        }
        PenPoint incomingTangent = current.getIncomingTangent();
        if (incomingTangent == null && (incomingTangent = tangent$app(c.getCurrent().getPoints(), false)) == null) {
            incomingTangent = penPoint3;
        }
        float fDot = dot(outgoingTangent, penPoint3);
        float fDot2 = dot(incomingTangent, penPoint3);
        float x = (outgoingTangent.getX() * penPoint3.getY()) - (outgoingTangent.getY() * penPoint3.getX());
        float x2 = (incomingTangent.getX() * penPoint3.getY()) - (incomingTangent.getY() * penPoint3.getX());
        float y = (penPoint2.getY() - penPoint.getY()) / size;
        Kind kind = kind(c.getPrevious(), true, size);
        Kind kind2 = kind(c.getCurrent(), false, size);
        if (kind == Kind.Horizontal && kind2 == Kind.Horizontal) {
            return ChineseCursiveConnectionStyle.SmoothTransition;
        }
        if (kind == Kind.LeftFalling && kind2 == Kind.RightFalling) {
            return ChineseCursiveConnectionStyle.DiagonalLead;
        }
        if (c.getDistance() / size <= 0.27f) {
            return ChineseCursiveConnectionStyle.ShortLink;
        }
        if (Math.min(fDot, fDot2) < -0.45f) {
            return ChineseCursiveConnectionStyle.LightBackstroke;
        }
        if (Math.abs(y) >= 0.26f) {
            return ChineseCursiveConnectionStyle.DiagonalLead;
        }
        if (x >= 0.58f && x2 <= -0.25f) {
            return ChineseCursiveConnectionStyle.UpwardLiftAndFall;
        }
        if (x <= -0.58f && x2 >= 0.25f) {
            return ChineseCursiveConnectionStyle.DownwardDipAndLift;
        }
        if (x * x2 < -0.18f || dot(outgoingTangent, incomingTangent) < -0.1f) {
            return ChineseCursiveConnectionStyle.GentleS;
        }
        if (y <= -0.12f) {
            return ChineseCursiveConnectionStyle.HighSkim;
        }
        if (y >= 0.12f) {
            return ChineseCursiveConnectionStyle.LowSweep;
        }
        if (c.getDistance() / size >= 0.78f) {
            return ChineseCursiveConnectionStyle.LongArc;
        }
        return (fDot < 0.72f || fDot2 < 0.72f) ? (ChineseCursiveConnectionStyle) CollectionsKt.listOf((Object[]) new ChineseCursiveConnectionStyle[]{ChineseCursiveConnectionStyle.OutwardSwingReturn, ChineseCursiveConnectionStyle.InwardThenOutward, ChineseCursiveConnectionStyle.SmoothTransition}).get(new DesktopRandom(e.effectSeed(salt ^ 790148037)).next(3)) : ChineseCursiveConnectionStyle.SmoothTransition;
    }

    private final List<PenPoint> build(PenStroke previous, PenStroke current, float size, float distance, float liftScale, float peak, float s, float outScale, float inScale, float liftRandom, PenPoint outgoing, PenPoint incoming) {
        PenPoint penPointTangent$app;
        PenPoint penPoint;
        PenPoint penPoint2 = (PenPoint) CollectionsKt.last((List) previous.getPoints());
        PenPoint penPoint3 = (PenPoint) CollectionsKt.first((List) current.getPoints());
        PenPoint penPoint4 = new PenPoint((penPoint3.getX() - penPoint2.getX()) / distance, (penPoint3.getY() - penPoint2.getY()) / distance);
        if (outgoing == null) {
            penPointTangent$app = tangent$app(previous.getPoints(), true);
            if (penPointTangent$app == null) {
                penPointTangent$app = penPoint4;
            }
        } else {
            penPointTangent$app = outgoing;
        }
        if (incoming == null) {
            PenPoint penPointTangent$app2 = tangent$app(current.getPoints(), false);
            penPoint = penPointTangent$app2 == null ? penPoint4 : penPointTangent$app2;
        } else {
            penPoint = incoming;
        }
        float fMin = Math.min(0.22f * size, 0.34f * distance);
        float f = size * 0.018f;
        float fMin2 = Math.min(f, 0.055f * distance);
        float fMax = Math.max(fMin2, (((RangesKt.coerceIn(dot(penPointTangent$app, penPoint4), -1.0f, 1.0f) + 1.0f) * 0.82f * 0.5f) + 0.18f) * fMin * outScale);
        float fMax2 = Math.max(fMin2, fMin * (((RangesKt.coerceIn(dot(penPoint, penPoint4), -1.0f, 1.0f) + 1.0f) * 0.82f * 0.5f) + 0.18f) * inScale);
        PenPoint penPointBuild$constrain = build$constrain(penPoint2, penPoint4, distance, size, new PenPoint(penPoint2.getX() + (penPointTangent$app.getX() * fMax), penPoint2.getY() + (penPointTangent$app.getY() * fMax)), true);
        PenPoint penPointBuild$constrain2 = build$constrain(penPoint2, penPoint4, distance, size, new PenPoint(penPoint3.getX() - (penPoint.getX() * fMax2), penPoint3.getY() - (penPoint.getY() * fMax2)), false);
        float fMin3 = Math.min(Math.max(0.052f * size, 0.135f * distance), Math.min(0.115f * size, 0.29f * distance)) * liftRandom;
        IntRange intRange = new IntRange(0, 64);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRange, 10));
        Iterator<Integer> it = intRange.iterator();
        while (it.hasNext()) {
            float fNextInt = ((IntIterator) it).nextInt() / 64.0f;
            float f2 = 1.0f - fNextInt;
            float fCoerceIn = RangesKt.coerceIn((0.72f * peak * fNextInt * f2) + fNextInt, 0.0f, 1.0f);
            float f3 = 1.0f - fCoerceIn;
            float f4 = ((liftScale * 16.0f * fCoerceIn * fCoerceIn * f3 * f3) + (16.0f * s * fNextInt * fNextInt * f2 * f2 * ((2.0f * fNextInt) - 1.0f))) * fMin3;
            float f5 = f2 * f2 * f2;
            float f6 = 3.0f * f2;
            float f7 = f2 * f6 * fNextInt;
            float f8 = f6 * fNextInt * fNextInt;
            float f9 = fNextInt * fNextInt * fNextInt;
            arrayList.add(new PenPoint((penPoint2.getX() * f5) + (penPointBuild$constrain.getX() * f7) + (penPointBuild$constrain2.getX() * f8) + (penPoint3.getX() * f9) + (penPoint4.getY() * f4), ((((f5 * penPoint2.getY()) + (f7 * penPointBuild$constrain.getY())) + (f8 * penPointBuild$constrain2.getY())) + (f9 * penPoint3.getY())) - (penPoint4.getX() * f4)));
        }
        ArrayList arrayList2 = arrayList;
        float f10 = -Math.min(0.06f * size, 0.13f * distance);
        float f11 = distance - f10;
        int size2 = arrayList2.size();
        float fMax3 = 0.0f;
        float f12 = 0.0f;
        int i = 1;
        PenPoint penPoint5 = null;
        while (i < size2) {
            int i2 = i - 1;
            PenPoint penPointSub = sub((PenPoint) arrayList2.get(i), (PenPoint) arrayList2.get(i2));
            float fDistance$app = distance$app((PenPoint) arrayList2.get(i2), (PenPoint) arrayList2.get(i));
            if (fDistance$app < 2.5E-4f) {
                return null;
            }
            float f13 = f10;
            float f14 = f11;
            PenPoint penPoint6 = new PenPoint(penPointSub.getX() / fDistance$app, penPointSub.getY() / fDistance$app);
            if (dot(penPointSub, penPoint4) >= (-Math.max(0.025f, f)) && (penPoint5 == null || dot(penPoint5, penPoint6) >= -0.35f)) {
                PenPoint penPointSub2 = sub((PenPoint) arrayList2.get(i), penPoint2);
                float fDot = dot(penPointSub2, penPoint4);
                float fAbs = Math.abs((penPointSub2.getX() * (-penPoint4.getY())) + (penPointSub2.getY() * penPoint4.getX()));
                if (fDot >= f13 && fDot <= f14 && fAbs <= Math.max(0.16f * size, 0.3f * distance)) {
                    fMax3 = Math.max(fMax3, fAbs);
                    f12 += fDistance$app;
                    i++;
                    f11 = f14;
                    penPoint5 = penPoint6;
                    f10 = f13;
                }
            }
            return null;
        }
        if (INSTANCE.distance$app((PenPoint) CollectionsKt.last((List) arrayList2), penPoint3) > 1.0E-4f || fMax3 < Math.min(0.008f * size, distance * 0.025f) || f12 > (1.38f * distance) + (0.015f * size)) {
            return null;
        }
        return arrayList2;
    }

    private static final PenPoint build$constrain(PenPoint penPoint, PenPoint penPoint2, float f, float f2, PenPoint penPoint3, boolean z) {
        ChineseJoinPlanner chineseJoinPlanner = INSTANCE;
        PenPoint penPointSub = chineseJoinPlanner.sub(penPoint3, penPoint);
        PenPoint penPoint4 = new PenPoint(-penPoint2.getY(), penPoint2.getX());
        float fMin = Math.min(0.44f * f, 0.34f * f2);
        float fMin2 = Math.min(0.12f * f, 0.055f * f2);
        float fDot = chineseJoinPlanner.dot(penPointSub, penPoint2);
        float f3 = z ? -fMin2 : f - fMin;
        if (!z) {
            fMin = f + fMin2;
        }
        float fCoerceIn = RangesKt.coerceIn(fDot, f3, fMin);
        float fMin3 = Math.min(f2 * 0.18f, f * 0.36f);
        float fCoerceIn2 = RangesKt.coerceIn(chineseJoinPlanner.dot(penPointSub, penPoint4), -fMin3, fMin3);
        return new PenPoint(penPoint.getX() + (penPoint2.getX() * fCoerceIn) + (penPoint4.getX() * fCoerceIn2), penPoint.getY() + (penPoint2.getY() * fCoerceIn) + (penPoint4.getY() * fCoerceIn2));
    }

    private final PenStroke rotate(PenStroke source, PenPoint opposite, boolean outgoing, float size, float preference) {
        float x;
        float left;
        List<PenPoint> points = source.getPoints();
        float f = 0.001f;
        float fMax = Math.max(0.001f, 8.0E-4f * size);
        if (points.size() >= 4 && near((PenPoint) CollectionsKt.first((List) points), (PenPoint) CollectionsKt.last((List) points), fMax)) {
            int size2 = points.size();
            do {
                size2--;
                if (size2 <= 2) {
                    break;
                }
            } while (near(points.get(size2 - 1), points.get(0), fMax));
            if (size2 >= 3) {
                List listTake = CollectionsKt.take(points, size2);
                InkBounds inkBoundsBounds = GlyphGeometryKt.bounds(CollectionsKt.listOf(new PenStroke(listTake, null, null, 0, 14, null)));
                Intrinsics.checkNotNull(inkBoundsBounds);
                int size3 = listTake.size();
                float f2 = Float.MAX_VALUE;
                int i = 0;
                int i2 = 0;
                while (i < size3) {
                    PenPoint penPoint = (PenPoint) listTake.get(i);
                    PenPoint penPoint2 = (PenPoint) listTake.get((outgoing ? (i + size2) - 1 : i + 1) % size2);
                    PenPoint penPointSub = outgoing ? sub(penPoint, penPoint2) : sub(penPoint2, penPoint);
                    PenPoint penPointSub2 = outgoing ? sub(opposite, penPoint) : sub(penPoint, opposite);
                    float fDistance$app = distance$app(penPoint, penPoint2);
                    float fDistance$app2 = distance$app(penPoint, opposite);
                    if (fDistance$app >= 1.0E-4f && fDistance$app2 >= 0.015f) {
                        float fDot = dot(penPointSub, penPointSub2) / (fDistance$app * fDistance$app2);
                        if (outgoing) {
                            x = inkBoundsBounds.getRight();
                            left = penPoint.getX();
                        } else {
                            x = penPoint.getX();
                            left = inkBoundsBounds.getLeft();
                        }
                        float f3 = x - left;
                        float y = (penPoint.getY() - inkBoundsBounds.getTop()) / Math.max(f, inkBoundsBounds.getBottom() - inkBoundsBounds.getTop());
                        float fMax2 = ((f3 / size) * 2.8f) + ((Math.max(0.0f, -penPointSub2.getX()) / size) * 4.0f) + (Math.max(0.0f, 0.82f - fDot) * 0.82f) + ((fDistance$app2 / size) * 0.1f) + ((preference < 0.0f ? y * (-preference) : (1.0f - y) * preference) * 0.72f);
                        if (fMax2 < f2) {
                            i2 = i;
                            f2 = fMax2;
                        }
                    }
                    i++;
                    f = 0.001f;
                }
                if (i2 != 0) {
                    ArrayList arrayList = new ArrayList(size2);
                    for (int i3 = 0; i3 < size2; i3++) {
                        arrayList.add((PenPoint) listTake.get((i2 + i3) % size2));
                    }
                    ArrayList arrayList2 = arrayList;
                    return new PenStroke(CollectionsKt.plus((Collection<? extends Object>) arrayList2, CollectionsKt.first((List) arrayList2)), null, null, 0, 14, null);
                }
            }
        }
        return source;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final PenStroke extend(PenStroke source, PenPoint entry, float size, int start) {
        int i;
        boolean z;
        List<PenPoint> points = source.getPoints();
        if (points.size() >= 4) {
            int iCoerceIn = RangesKt.coerceIn(start, 0, points.size() - 2);
            int size2 = points.size();
            while (true) {
                i = iCoerceIn + 2;
                if (size2 <= i || !near(points.get(size2 - 1), points.get(iCoerceIn), 0.001f)) {
                    break;
                }
                size2--;
            }
            if (size2 < points.size() && size2 > i) {
                boolean z2 = true;
                int i2 = iCoerceIn + 1;
                if (angle(tangent$app(CollectionsKt.listOf((Object[]) new PenPoint[]{points.get(size2 - 1), CollectionsKt.last((List) points)}), true), tangent$app(CollectionsKt.listOf((Object[]) new PenPoint[]{CollectionsKt.last((List) points), points.get(i2)}), false)) <= 118.0f) {
                    Iterator<T> it = points.subList(iCoerceIn, size2).iterator();
                    if (!it.hasNext()) {
                        throw new NoSuchElementException();
                    }
                    float x = ((PenPoint) it.next()).getX();
                    while (it.hasNext()) {
                        x = Math.max(x, ((PenPoint) it.next()).getX());
                    }
                    float f = Float.MAX_VALUE;
                    int i3 = iCoerceIn;
                    float f2 = 0.0f;
                    int i4 = i2;
                    while (i4 < size2) {
                        int i5 = i4 - 1;
                        PenPoint penPointSub = sub(points.get(i4), points.get(i5));
                        float fDistance$app = distance$app(points.get(i4), points.get(i5));
                        f2 += fDistance$app;
                        if (fDistance$app < 1.0E-4f || f2 > 0.58f * size) {
                            z = z2;
                        } else {
                            PenPoint penPointSub2 = sub(entry, points.get(i4));
                            z = z2;
                            float fDistance$app2 = distance$app(points.get(i4), entry);
                            if (fDistance$app2 >= 0.015f && penPointSub2.getX() >= 0.008f * size && fDistance$app2 <= 1.75f * size) {
                                float fDot = dot(penPointSub, penPointSub2) / (fDistance$app * fDistance$app2);
                                if (fDot >= 0.12f) {
                                    float fMax = fDistance$app2 + (0.18f * f2) + (Math.max(0.0f, x - points.get(i4).getX()) * 1.45f) + (Math.max(0.0f, 0.72f - fDot) * size * 0.48f);
                                    if (fMax < f) {
                                        f = fMax;
                                        i3 = i4;
                                    }
                                }
                            }
                        }
                        i4++;
                        z2 = z;
                    }
                    if (i3 > iCoerceIn) {
                        return new PenStroke(CollectionsKt.plus((Collection) points, (Iterable) points.subList(i2, i3 + 1)), null, null, 0, 14, null);
                    }
                }
            }
        }
        return source;
    }

    private final float pointDistance(PenPoint p, PenPoint a, PenPoint b) {
        PenPoint penPointSub = sub(b, a);
        float fDot = dot(penPointSub, penPointSub);
        if (fDot < 1.0E-8f) {
            return distance$app(p, a);
        }
        float fCoerceIn = RangesKt.coerceIn(dot(sub(p, a), penPointSub) / fDot, 0.0f, 1.0f);
        return distance$app(p, new PenPoint(a.getX() + (penPointSub.getX() * fCoerceIn), a.getY() + (penPointSub.getY() * fCoerceIn)));
    }

    private static final float segmentDistance$cross(PenPoint penPoint, PenPoint penPoint2, PenPoint penPoint3) {
        return ((penPoint2.getX() - penPoint.getX()) * (penPoint3.getY() - penPoint.getY())) - ((penPoint2.getY() - penPoint.getY()) * (penPoint3.getX() - penPoint.getX()));
    }

    private static final boolean segmentDistance$within(PenPoint penPoint, PenPoint penPoint2, PenPoint penPoint3) {
        return penPoint.getX() >= Math.min(penPoint2.getX(), penPoint3.getX()) - 1.0E-6f && penPoint.getX() <= Math.max(penPoint2.getX(), penPoint3.getX()) + 1.0E-6f && penPoint.getY() >= Math.min(penPoint2.getY(), penPoint3.getY()) - 1.0E-6f && penPoint.getY() <= Math.max(penPoint2.getY(), penPoint3.getY()) + 1.0E-6f;
    }

    private final float segmentDistance(PenPoint a, PenPoint b, PenPoint c, PenPoint d) {
        float fSegmentDistance$cross = segmentDistance$cross(a, b, c);
        float fSegmentDistance$cross2 = segmentDistance$cross(a, b, d);
        float fSegmentDistance$cross3 = segmentDistance$cross(c, d, a);
        float fSegmentDistance$cross4 = segmentDistance$cross(c, d, b);
        if (((fSegmentDistance$cross > 1.0E-6f && fSegmentDistance$cross2 < -1.0E-6f) || (fSegmentDistance$cross < -1.0E-6f && fSegmentDistance$cross2 > 1.0E-6f)) && ((fSegmentDistance$cross3 > 1.0E-6f && fSegmentDistance$cross4 < -1.0E-6f) || (fSegmentDistance$cross3 < -1.0E-6f && fSegmentDistance$cross4 > 1.0E-6f))) {
            return 0.0f;
        }
        if ((Math.abs(fSegmentDistance$cross) > 1.0E-6f || !segmentDistance$within(c, a, b)) && ((Math.abs(fSegmentDistance$cross2) > 1.0E-6f || !segmentDistance$within(d, a, b)) && ((Math.abs(fSegmentDistance$cross3) > 1.0E-6f || !segmentDistance$within(a, c, d)) && (Math.abs(fSegmentDistance$cross4) > 1.0E-6f || !segmentDistance$within(b, c, d))))) {
            return Math.min(Math.min(pointDistance(a, c, d), pointDistance(b, c, d)), Math.min(pointDistance(c, a, b), pointDistance(d, a, b)));
        }
        return 0.0f;
    }

    private final Collision collision(List<PenPoint> bridge, List<PenStroke> strokes, Trace previous, Trace current, PenStroke a, PenStroke b, float size) {
        float[] fArrArc = arc(bridge);
        float fLast = ArraysKt.last(fArrArc);
        float fMax = Math.max(0.045f, Math.min(0.12f, 0.008f * size));
        float fMax2 = Math.max(0.1f, Math.min(0.3f, 0.03f * size));
        float fMin = Math.min(0.025f * size, 0.2f * fLast);
        boolean z = false;
        int iCoerceAtLeast = RangesKt.coerceAtLeast(previous.getStart(), 0);
        int iMin = Math.min(strokes.size(), previous.getEnd());
        int i = iCoerceAtLeast;
        int i2 = 0;
        int i3 = 0;
        float f = 0.0f;
        while (i < iMin) {
            PenStroke penStrokeSlice = i == previous.getExit() ? a : strokes.get(i);
            if (i == previous.getEntry()) {
                penStrokeSlice = slice(penStrokeSlice, i == previous.getExit() ? Math.min(previous.getIncomingStart(), previous.getExitPointStart()) : previous.getIncomingStart(), i != previous.getExit() ? previous.getEntryPointEnd() : Integer.MAX_VALUE);
            } else if (i == previous.getExit()) {
                penStrokeSlice = slice(penStrokeSlice, previous.getExitPointStart(), Integer.MAX_VALUE);
            }
            float fCollision$check = collision$check(bridge, fArrArc, fMin, fLast, fMax2, fMax, penStrokeSlice, i == previous.getExit(), false);
            if (fCollision$check > 0.0f) {
                f += fCollision$check;
                if (i == previous.getExit()) {
                    i3++;
                } else {
                    i2++;
                }
            }
            i++;
        }
        int iCoerceAtLeast2 = RangesKt.coerceAtLeast(current.getStart(), 0);
        int iMin2 = Math.min(strokes.size(), current.getEnd());
        int i4 = i2;
        while (iCoerceAtLeast2 < iMin2) {
            PenStroke penStroke = iCoerceAtLeast2 == current.getEntry() ? b : strokes.get(iCoerceAtLeast2);
            boolean z2 = iCoerceAtLeast2 == current.getEntry() ? true : z;
            int i5 = i3;
            float fCollision$check2 = collision$check(bridge, fArrArc, fMin, fLast, fMax2, fMax, penStroke, false, z2);
            if (fCollision$check2 > 0.0f) {
                f += fCollision$check2;
                if (iCoerceAtLeast2 == current.getEntry()) {
                    i3 = i5 + 1;
                } else {
                    i4++;
                    i3 = i5;
                }
            } else {
                i3 = i5;
            }
            iCoerceAtLeast2++;
            z = false;
        }
        int i6 = i3;
        return new Collision(i4 == 0, i6 == 0, f + (i4 * 0.55f) + (i6 * 0.18f));
    }

    private static final float collision$check(List<PenPoint> list, float[] fArr, float f, float f2, float f3, float f4, PenStroke penStroke, boolean z, boolean z2) {
        List<PenPoint> list2 = list;
        List<PenPoint> points = penStroke.getPoints();
        float[] fArrArc = INSTANCE.arc(points);
        int size = list2.size();
        float fMax = 0.0f;
        int i = 1;
        while (i < size) {
            if (fArr[i] > f) {
                int i2 = i - 1;
                if (f2 - fArr[i2] > f) {
                    int size2 = points.size();
                    int i3 = 1;
                    while (i3 < size2) {
                        if ((!z2 || fArrArc[i3] > f3) && (!z || ArraysKt.last(fArrArc) - fArrArc[i3 - 1] > f3)) {
                            PenPoint penPoint = list2.get(i2);
                            PenPoint penPoint2 = list2.get(i);
                            PenPoint penPoint3 = points.get(i3 - 1);
                            PenPoint penPoint4 = points.get(i3);
                            if (Math.max(penPoint.getX(), penPoint2.getX()) + f4 >= Math.min(penPoint3.getX(), penPoint4.getX()) && Math.max(penPoint3.getX(), penPoint4.getX()) >= Math.min(penPoint.getX(), penPoint2.getX()) - f4 && Math.max(penPoint.getY(), penPoint2.getY()) + f4 >= Math.min(penPoint3.getY(), penPoint4.getY()) && Math.max(penPoint3.getY(), penPoint4.getY()) >= Math.min(penPoint.getY(), penPoint2.getY()) - f4) {
                                float fSegmentDistance = INSTANCE.segmentDistance(penPoint, penPoint2, penPoint3, penPoint4);
                                if (fSegmentDistance < f4) {
                                    fMax = Math.max(fMax, (f4 - fSegmentDistance) / Math.max(1.0E-4f, f4));
                                }
                            }
                        }
                        i3++;
                        list2 = list;
                    }
                }
            }
            i++;
            list2 = list;
        }
        return fMax;
    }

    /* JADX INFO: compiled from: ChineseJoinPlanner.kt */
    @Metadata(m443d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001c"}, m444d2 = {"Lcom/example/xie/workbench/writing/ChineseJoinPlanner$Summary;", "", OperatorName.CURVE_TO_REPLICATE_FINAL_POINT, "", "unit", "Lcom/example/xie/workbench/writing/PenPoint;", "length", "excursion", "<init>", "(FLcom/example/xie/workbench/writing/PenPoint;FF)V", "getY", "()F", "getUnit", "()Lcom/example/xie/workbench/writing/PenPoint;", "getLength", "getExcursion", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    private static final /* data */ class Summary {
        private final float excursion;
        private final float length;
        private final PenPoint unit;
        private final float y;

        public static /* synthetic */ Summary copy$default(Summary summary, float f, PenPoint penPoint, float f2, float f3, int i, Object obj) {
            if ((i & 1) != 0) {
                f = summary.y;
            }
            if ((i & 2) != 0) {
                penPoint = summary.unit;
            }
            if ((i & 4) != 0) {
                f2 = summary.length;
            }
            if ((i & 8) != 0) {
                f3 = summary.excursion;
            }
            return summary.copy(f, penPoint, f2, f3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final float getY() {
            return this.y;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final PenPoint getUnit() {
            return this.unit;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final float getLength() {
            return this.length;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final float getExcursion() {
            return this.excursion;
        }

        public final Summary copy(float y, PenPoint unit, float length, float excursion) {
            Intrinsics.checkNotNullParameter(unit, "unit");
            return new Summary(y, unit, length, excursion);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Summary)) {
                return false;
            }
            Summary summary = (Summary) other;
            return Float.compare(this.y, summary.y) == 0 && Intrinsics.areEqual(this.unit, summary.unit) && Float.compare(this.length, summary.length) == 0 && Float.compare(this.excursion, summary.excursion) == 0;
        }

        public int hashCode() {
            return (((((Float.hashCode(this.y) * 31) + this.unit.hashCode()) * 31) + Float.hashCode(this.length)) * 31) + Float.hashCode(this.excursion);
        }

        public String toString() {
            return "Summary(y=" + this.y + ", unit=" + this.unit + ", length=" + this.length + ", excursion=" + this.excursion + ")";
        }

        public Summary(float f, PenPoint unit, float f2, float f3) {
            Intrinsics.checkNotNullParameter(unit, "unit");
            this.y = f;
            this.unit = unit;
            this.length = f2;
            this.excursion = f3;
        }

        public final float getExcursion() {
            return this.excursion;
        }

        public final float getLength() {
            return this.length;
        }

        public final PenPoint getUnit() {
            return this.unit;
        }

        public final float getY() {
            return this.y;
        }
    }

    private final Summary summary(List<PenPoint> points) {
        PenPoint penPoint = (PenPoint) CollectionsKt.first((List) points);
        PenPoint penPoint2 = (PenPoint) CollectionsKt.last((List) points);
        float fDistance$app = distance$app(penPoint, penPoint2);
        PenPoint penPoint3 = new PenPoint((penPoint2.getX() - penPoint.getX()) / fDistance$app, (penPoint2.getY() - penPoint.getY()) / fDistance$app);
        float y = 0.0f;
        float fMax = 0.0f;
        for (PenPoint penPoint4 : points) {
            y += penPoint4.getY();
            fMax = Math.max(fMax, Math.abs(((penPoint4.getX() - penPoint.getX()) * (-penPoint3.getY())) + ((penPoint4.getY() - penPoint.getY()) * penPoint3.getX())));
        }
        return new Summary(y / points.size(), penPoint3, fDistance$app, fMax);
    }

    private final float clamp(float v) {
        return RangesKt.coerceIn(v, 0.0f, 1.0f);
    }

    private final float straightPenalty(List<PenPoint> points, float size) {
        Summary summary = summary(points);
        return clamp(((summary.getLength() / size) - 0.45f) / 0.55f) * 0.55f * clamp(((1.0f - Math.min(1.0f, Math.abs(summary.getUnit().getY()))) - 0.82f) / 0.18f) * clamp((0.028f - (summary.getExcursion() / size)) / 0.028f);
    }

    private final float railPenalty(List<PenPoint> previous, List<PenPoint> points, float size) {
        if (previous == null) {
            return 0.0f;
        }
        Summary summary = summary(previous);
        Summary summary2 = summary(points);
        float f = size * 0.3f;
        if (summary.getLength() < f || summary2.getLength() < f) {
            return 0.0f;
        }
        return clamp((dot(summary.getUnit(), summary2.getUnit()) - 0.92f) / 0.08f) * 0.7f * clamp((0.3f - Math.max(Math.abs(summary.getUnit().getY()), Math.abs(summary2.getUnit().getY()))) / 0.3f) * clamp((0.06f - (Math.abs(summary.getY() - summary2.getY()) / size)) / 0.06f);
    }
}
