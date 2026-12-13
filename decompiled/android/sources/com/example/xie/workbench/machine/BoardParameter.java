package com.example.xie.workbench.machine;

import com.tom_roush.pdfbox.contentstream.operator.OperatorName;
import com.tom_roush.pdfbox.pdmodel.common.PDPageLabelRange;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.Typography;
import org.bouncycastle.i18n.TextBundle;
import org.opencv.imgproc.Imgproc;
import org.opencv.videoio.Videoio;

/* JADX INFO: compiled from: BoardParameter.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00112\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u000e\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u000bR\u0011\u0010\u0010\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001c"}, m444d2 = {"Lcom/example/xie/workbench/machine/BoardParameter;", "", "number", "", "value", "", "<init>", "(ILjava/lang/String;)V", "getNumber", "()I", "getValue", "()Ljava/lang/String;", "key", "getKey", "description", "getDescription", "editable", "", "getEditable", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "toString", "Companion", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final /* data */ class BoardParameter {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Map<Integer, String> descriptions = MapsKt.mapOf(TuplesKt.m451to(0, "脉冲时间 (μs)"), TuplesKt.m451to(1, "步进空闲延迟 (ms)"), TuplesKt.m451to(2, "脉冲反转掩码"), TuplesKt.m451to(3, "方向反转掩码"), TuplesKt.m451to(4, "步进使能反转"), TuplesKt.m451to(5, "限位引脚反转"), TuplesKt.m451to(6, "探针引脚反转"), TuplesKt.m451to(10, "状态报告掩码"), TuplesKt.m451to(11, "偏差容差 (mm)"), TuplesKt.m451to(12, "弧线容差 (mm)"), TuplesKt.m451to(13, "报告英寸"), TuplesKt.m451to(20, "软限位使能"), TuplesKt.m451to(21, "硬限位使能"), TuplesKt.m451to(22, "归位使能"), TuplesKt.m451to(23, "归位方向掩码"), TuplesKt.m451to(24, "归位低速 (mm/min)"), TuplesKt.m451to(25, "归位搜索速度 (mm/min)"), TuplesKt.m451to(26, "归位去抖 (ms)"), TuplesKt.m451to(27, "归位回退 (mm)"), TuplesKt.m451to(30, "主轴最大转速"), TuplesKt.m451to(31, "主轴最小转速"), TuplesKt.m451to(32, "激光模式"), TuplesKt.m451to(100, "X 步进/mm"), TuplesKt.m451to(101, "Y 步进/mm"), TuplesKt.m451to(102, "Z 步进/mm"), TuplesKt.m451to(Integer.valueOf(Videoio.CAP_PROP_OPENNI2_SYNC), "X 最大速率 (mm/min)"), TuplesKt.m451to(111, "Y 最大速率 (mm/min)"), TuplesKt.m451to(112, "Z 最大速率 (mm/min)"), TuplesKt.m451to(120, "X 加速度 (mm/s²)"), TuplesKt.m451to(Integer.valueOf(Imgproc.COLOR_YUV2RGBA_YVYU), "Y 加速度 (mm/s²)"), TuplesKt.m451to(Integer.valueOf(Imgproc.COLOR_YUV2BGRA_YVYU), "Z 加速度 (mm/s²)"), TuplesKt.m451to(130, "X 最大行程 (mm)"), TuplesKt.m451to(Integer.valueOf(Imgproc.COLOR_RGB2YUV_YV12), "Y 最大行程 (mm)"), TuplesKt.m451to(Integer.valueOf(Imgproc.COLOR_BGR2YUV_YV12), "Z 最大行程 (mm)"));
    private static final Regex numberPattern = new Regex("[0-9]+(?:\\.[0-9]+)?");
    private final int number;
    private final String value;

    public static /* synthetic */ BoardParameter copy$default(BoardParameter boardParameter, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = boardParameter.number;
        }
        if ((i2 & 2) != 0) {
            str = boardParameter.value;
        }
        return boardParameter.copy(i, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getNumber() {
        return this.number;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    public final BoardParameter copy(int number, String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return new BoardParameter(number, value);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BoardParameter)) {
            return false;
        }
        BoardParameter boardParameter = (BoardParameter) other;
        return this.number == boardParameter.number && Intrinsics.areEqual(this.value, boardParameter.value);
    }

    public int hashCode() {
        return (Integer.hashCode(this.number) * 31) + this.value.hashCode();
    }

    public String toString() {
        return "BoardParameter(number=" + this.number + ", value=" + this.value + ")";
    }

    public BoardParameter(int i, String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.number = i;
        this.value = value;
    }

    public final int getNumber() {
        return this.number;
    }

    public final String getValue() {
        return this.value;
    }

    public final String getKey() {
        return "$" + this.number;
    }

    public final String getDescription() {
        String str = descriptions.get(Integer.valueOf(this.number));
        return str == null ? "扩展参数（只读）" : str;
    }

    public final boolean getEditable() {
        return descriptions.containsKey(Integer.valueOf(this.number));
    }

    /* JADX INFO: compiled from: BoardParameter.kt */
    @Metadata(m443d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\u000bJ\u0016\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0007J\u001a\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00072\b\u0010\u0014\u001a\u0004\u0018\u00010\u0007R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, m444d2 = {"Lcom/example/xie/workbench/machine/BoardParameter$Companion;", "", "<init>", "()V", "descriptions", "", "", "", "numberPattern", "Lkotlin/text/Regex;", "parse", "", "Lcom/example/xie/workbench/machine/BoardParameter;", "lines", "validatedValue", "number", TextBundle.TEXT_ENTRY, "sameValue", "", PDPageLabelRange.STYLE_LETTERS_LOWER, OperatorName.CLOSE_FILL_NON_ZERO_AND_STROKE, "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final List<BoardParameter> parse(List<String> lines) {
            Character chFirstOrNull;
            Intrinsics.checkNotNullParameter(lines, "lines");
            Regex regex = new Regex("\\$(\\d+)=([+-]?[0-9]+(?:\\.[0-9]+)?)(?:\\s+.*)?");
            ArrayList arrayList = new ArrayList();
            for (Object obj : lines) {
                String str = (String) obj;
                if (StringsKt.startsWith$default((CharSequence) str, Typography.dollar, false, 2, (Object) null) && (chFirstOrNull = StringsKt.firstOrNull(StringsKt.drop(str, 1))) != null && Character.isDigit(chFirstOrNull.charValue())) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = arrayList;
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                MatchResult matchResultMatchEntire = regex.matchEntire(StringsKt.trim((CharSequence) it.next()).toString());
                if (matchResultMatchEntire == null) {
                    throw new IllegalArgumentException("主板参数格式异常，请重新读取".toString());
                }
                String str2 = matchResultMatchEntire.getGroupValues().get(2);
                Double doubleOrNull = StringsKt.toDoubleOrNull(str2);
                if (doubleOrNull == null || Math.abs(doubleOrNull.doubleValue()) > Double.MAX_VALUE) {
                    throw new IllegalArgumentException("主板参数数值异常".toString());
                }
                arrayList3.add(new BoardParameter(Integer.parseInt(matchResultMatchEntire.getGroupValues().get(1)), str2));
            }
            ArrayList arrayList4 = arrayList3;
            if (!arrayList4.isEmpty()) {
                ArrayList arrayList5 = arrayList4;
                ArrayList arrayList6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList5, 10));
                Iterator it2 = arrayList5.iterator();
                while (it2.hasNext()) {
                    arrayList6.add(Integer.valueOf(((BoardParameter) it2.next()).getNumber()));
                }
                if (CollectionsKt.distinct(arrayList6).size() == arrayList4.size()) {
                    return CollectionsKt.sortedWith(arrayList4, new Comparator() { // from class: com.example.xie.workbench.machine.BoardParameter$Companion$parse$$inlined$sortedBy$1
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.util.Comparator
                        public final int compare(T t, T t2) {
                            return ComparisonsKt.compareValues(Integer.valueOf(((BoardParameter) t).getNumber()), Integer.valueOf(((BoardParameter) t2).getNumber()));
                        }
                    });
                }
            }
            throw new IllegalArgumentException("未收到完整主板参数，请重新读取".toString());
        }

        /* JADX WARN: Code duplicated, block: B:26:0x0072  */
        /* JADX WARN: Code duplicated, block: B:33:0x009d  */
        /* JADX WARN: Code duplicated, block: B:36:0x00a4  */
        /* JADX WARN: Code duplicated, block: B:38:0x00c1  */
        /* JADX WARN: Code duplicated, block: B:41:0x00c6  */
        /* JADX WARN: Code duplicated, block: B:46:0x00e8  */
        public final String validatedValue(int number, String text) {
            Intrinsics.checkNotNullParameter(text, "text");
            if (!BoardParameter.descriptions.containsKey(Integer.valueOf(number))) {
                throw new IllegalArgumentException("该主板参数仅支持读取".toString());
            }
            String string = StringsKt.trim((CharSequence) text).toString();
            int length = string.length();
            if (1 > length || length >= 25 || !BoardParameter.numberPattern.matches(string)) {
                throw new IllegalArgumentException(("$" + number + " 请输入有效数字").toString());
            }
            double d = Double.parseDouble(string);
            if (Math.abs(d) > Double.MAX_VALUE || 0.0d > d || d > 100000.0d) {
                throw new IllegalArgumentException(("$" + number + " 数值超出范围").toString());
            }
            if (number == 10) {
                if (d % 1.0d == 0.0d || d > 255.0d) {
                    throw new IllegalArgumentException(("$" + number + " 需为 0–255 的整数").toString());
                }
            } else if (number == 13) {
                if (d != 0.0d && d != 1.0d) {
                    throw new IllegalArgumentException(("$" + number + " 只能为 0 或 1").toString());
                }
            } else if (number == 26) {
                if (d % 1.0d != 0.0d) {
                    throw new IllegalArgumentException(("$" + number + " 需为整数").toString());
                }
            } else if (number != 32) {
                switch (number) {
                    case 0:
                        if (d % 1.0d != 0.0d) {
                            throw new IllegalArgumentException(("$" + number + " 需为整数").toString());
                        }
                        break;
                    case 1:
                        if (d % 1.0d == 0.0d) {
                            break;
                        }
                        throw new IllegalArgumentException(("$" + number + " 需为 0–255 的整数").toString());
                    case 2:
                    case 3:
                        if (d % 1.0d == 0.0d || d > 7.0d) {
                            throw new IllegalArgumentException(("$" + number + " 需为 0–7 的整数").toString());
                        }
                        break;
                    case 4:
                    case 5:
                    case 6:
                        if (d != 0.0d) {
                            throw new IllegalArgumentException(("$" + number + " 只能为 0 或 1").toString());
                        }
                        break;
                    default:
                        switch (number) {
                            case 20:
                            case 21:
                            case 22:
                                if (d != 0.0d) {
                                    throw new IllegalArgumentException(("$" + number + " 只能为 0 或 1").toString());
                                }
                                break;
                            case 23:
                                if (d % 1.0d == 0.0d) {
                                    break;
                                }
                                throw new IllegalArgumentException(("$" + number + " 需为 0–7 的整数").toString());
                        }
                        break;
                }
            } else if (d != 0.0d) {
                throw new IllegalArgumentException(("$" + number + " 只能为 0 或 1").toString());
            }
            if (CollectionsKt.listOf((Object[]) new Integer[]{0, 11, 12, 24, 25, 27, 100, 101, 102, Integer.valueOf(Videoio.CAP_PROP_OPENNI2_SYNC), 111, 112, 120, Integer.valueOf(Imgproc.COLOR_YUV2RGBA_YVYU), Integer.valueOf(Imgproc.COLOR_YUV2BGRA_YVYU), 130, Integer.valueOf(Imgproc.COLOR_RGB2YUV_YV12), Integer.valueOf(Imgproc.COLOR_BGR2YUV_YV12)}).contains(Integer.valueOf(number)) && d <= 0.0d) {
                throw new IllegalArgumentException(("$" + number + " 必须大于 0").toString());
            }
            String plainString = new BigDecimal(string).stripTrailingZeros().toPlainString();
            Intrinsics.checkNotNullExpressionValue(plainString, "toPlainString(...)");
            return plainString;
        }

        public final boolean sameValue(String a, String b) {
            BigDecimal bigDecimalOrNull;
            BigDecimal bigDecimalOrNull2;
            return (a == null || (bigDecimalOrNull = StringsKt.toBigDecimalOrNull(a)) == null || b == null || (bigDecimalOrNull2 = StringsKt.toBigDecimalOrNull(b)) == null || bigDecimalOrNull.compareTo(bigDecimalOrNull2) != 0) ? false : true;
        }
    }
}
