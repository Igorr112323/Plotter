package com.example.xie.workbench.writing;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.ClosedRange;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.bouncycastle.jcajce.util.AnnotatedPrivateKey;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: FontDeformationForm.kt */
@Metadata(m443d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B1\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u001a2\u0006\u0010\u001b\u001a\u00020\u001cJ\u001e\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\tJ\u0010\u0010 \u001a\u0004\u0018\u00010\u00032\u0006\u0010!\u001a\u00020\u0003J\u0018\u0010\"\u001a\u0004\u0018\u00010\u00032\u0006\u0010!\u001a\u00020\u00032\u0006\u0010#\u001a\u00020\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018¨\u0006$"}, m444d2 = {"Lcom/example/xie/workbench/writing/FontDeformationParameter;", "", "key", "", AnnotatedPrivateKey.LABEL, "limits", "Lkotlin/ranges/IntRange;", "unit", "original", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Lkotlin/ranges/IntRange;Ljava/lang/String;I)V", "getKey", "()Ljava/lang/String;", "getLabel", "getLimits", "()Lkotlin/ranges/IntRange;", "getUnit", "getOriginal", "()I", "Size", "Spacing", "Horizontal", "Vertical", "Rotation", "values", "Lkotlin/Pair;", "e", "Lcom/example/xie/workbench/writing/WritingEffects;", "apply", "min", "max", "error", "value", "step", "direction", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class FontDeformationParameter {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ FontDeformationParameter[] $VALUES;
    private final String key;
    private final String label;
    private final IntRange limits;
    private final int original;
    private final String unit;
    public static final FontDeformationParameter Size = new FontDeformationParameter("Size", 0, "size", "随机大小", new IntRange(0, 200), "%", 100);
    public static final FontDeformationParameter Spacing = new FontDeformationParameter("Spacing", 1, "spacing", "随机间距", new IntRange(0, 200), "%", 100);
    public static final FontDeformationParameter Horizontal = new FontDeformationParameter("Horizontal", 2, "horizontal", "随机水平拉伸", new IntRange(0, 200), "%", 100);
    public static final FontDeformationParameter Vertical = new FontDeformationParameter("Vertical", 3, "vertical", "随机垂直拉伸", new IntRange(0, 200), "%", 100);
    public static final FontDeformationParameter Rotation = new FontDeformationParameter("Rotation", 4, "rotation", "随机倾斜", new IntRange(-180, 180), "°", 0);

    /* compiled from: FontDeformationForm.kt */
    @Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[FontDeformationParameter.values().length];
            try {
                iArr[FontDeformationParameter.Size.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FontDeformationParameter.Spacing.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[FontDeformationParameter.Horizontal.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[FontDeformationParameter.Vertical.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[FontDeformationParameter.Rotation.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private static final /* synthetic */ FontDeformationParameter[] $values() {
        return new FontDeformationParameter[]{Size, Spacing, Horizontal, Vertical, Rotation};
    }

    public static EnumEntries<FontDeformationParameter> getEntries() {
        return $ENTRIES;
    }

    public static FontDeformationParameter valueOf(String str) {
        return (FontDeformationParameter) Enum.valueOf(FontDeformationParameter.class, str);
    }

    public static FontDeformationParameter[] values() {
        return (FontDeformationParameter[]) $VALUES.clone();
    }

    private FontDeformationParameter(String str, int i, String str2, String str3, IntRange intRange, String str4, int i2) {
        this.key = str2;
        this.label = str3;
        this.limits = intRange;
        this.unit = str4;
        this.original = i2;
    }

    public final String getKey() {
        return this.key;
    }

    public final String getLabel() {
        return this.label;
    }

    public final IntRange getLimits() {
        return this.limits;
    }

    public final int getOriginal() {
        return this.original;
    }

    public final String getUnit() {
        return this.unit;
    }

    static {
        FontDeformationParameter[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    public final Pair<Integer, Integer> values(WritingEffects e) {
        Intrinsics.checkNotNullParameter(e, "e");
        int i = WhenMappings.$EnumSwitchMapping$0[ordinal()];
        if (i == 1) {
            return TuplesKt.m451to(Integer.valueOf(e.getSizeMin()), Integer.valueOf(e.getSizeMax()));
        }
        if (i == 2) {
            return TuplesKt.m451to(Integer.valueOf(e.getSpacingMin()), Integer.valueOf(e.getSpacingMax()));
        }
        if (i == 3) {
            return TuplesKt.m451to(Integer.valueOf(e.getHorizontalMin()), Integer.valueOf(e.getHorizontalMax()));
        }
        if (i == 4) {
            return TuplesKt.m451to(Integer.valueOf(e.getVerticalMin()), Integer.valueOf(e.getVerticalMax()));
        }
        if (i != 5) {
            throw new NoWhenBranchMatchedException();
        }
        return TuplesKt.m451to(Integer.valueOf(e.getRotationMin()), Integer.valueOf(e.getRotationMax()));
    }

    public final WritingEffects apply(WritingEffects e, int min, int max) {
        Intrinsics.checkNotNullParameter(e, "e");
        int i = WhenMappings.$EnumSwitchMapping$0[ordinal()];
        if (i == 1) {
            return WritingEffects.copy$default(e, 0, 0, 0, 0.0f, 0.0f, min, max, 0, 0, 0, 0, 0, 0, 0, 0, 0, null, 0.0f, 0.0f, 0, false, 0, false, 0, null, false, 0, false, 0, false, 0, false, 0, false, 0, null, null, -97, 31, null);
        }
        if (i == 2) {
            return WritingEffects.copy$default(e, 0, 0, 0, 0.0f, 0.0f, 0, 0, min, max, 0, 0, 0, 0, 0, 0, 0, null, 0.0f, 0.0f, 0, false, 0, false, 0, null, false, 0, false, 0, false, 0, false, 0, false, 0, null, null, -385, 31, null);
        }
        if (i == 3) {
            return WritingEffects.copy$default(e, 0, 0, 0, 0.0f, 0.0f, 0, 0, 0, 0, min, max, 0, 0, 0, 0, 0, null, 0.0f, 0.0f, 0, false, 0, false, 0, null, false, 0, false, 0, false, 0, false, 0, false, 0, null, null, -1537, 31, null);
        }
        if (i == 4) {
            return WritingEffects.copy$default(e, 0, 0, 0, 0.0f, 0.0f, 0, 0, 0, 0, 0, 0, min, max, 0, 0, 0, null, 0.0f, 0.0f, 0, false, 0, false, 0, null, false, 0, false, 0, false, 0, false, 0, false, 0, null, null, -6145, 31, null);
        }
        if (i != 5) {
            throw new NoWhenBranchMatchedException();
        }
        return WritingEffects.copy$default(e, 0, 0, 0, 0.0f, 0.0f, 0, 0, 0, 0, 0, 0, 0, 0, min, max, 0, null, 0.0f, 0.0f, 0, false, 0, false, 0, null, false, 0, false, 0, false, 0, false, 0, false, 0, null, null, -24577, 31, null);
    }

    public final String error(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        Integer intOrNull = StringsKt.toIntOrNull(StringsKt.trim((CharSequence) value).toString());
        if (intOrNull == null) {
            return "请输入整数";
        }
        int intValue = intOrNull.intValue();
        IntRange intRange = this.limits;
        int first = intRange.getFirst();
        if (intValue <= intRange.getLast() && first <= intValue) {
            return null;
        }
        return "范围 " + this.limits.getFirst() + "～" + this.limits.getLast() + this.unit;
    }

    public final String step(String value, int direction) {
        Intrinsics.checkNotNullParameter(value, "value");
        Integer intOrNull = StringsKt.toIntOrNull(StringsKt.trim((CharSequence) value).toString());
        if (intOrNull != null) {
            int intValue = intOrNull.intValue();
            IntRange intRange = this.limits;
            int first = intRange.getFirst();
            if (intValue > intRange.getLast() || first > intValue) {
                intOrNull = null;
            }
            if (intOrNull != null) {
                return String.valueOf(RangesKt.coerceIn(intOrNull.intValue() + (RangesKt.coerceIn(direction, -1, 1) * 5), (ClosedRange<Integer>) this.limits));
            }
        }
        return null;
    }
}
