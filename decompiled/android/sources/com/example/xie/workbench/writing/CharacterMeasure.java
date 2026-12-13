package com.example.xie.workbench.writing;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.bouncycastle.i18n.MessageBundle;
import org.bouncycastle.i18n.TextBundle;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: CharacterMeasure.kt */
@Metadata(m443d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0080\u0081\u0002\u0018\u0000 \u00112\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0011B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\u0016\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\u0012"}, m444d2 = {"Lcom/example/xie/workbench/writing/CharacterMeasure;", "", MessageBundle.TITLE_ENTRY, "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "Left", "Right", "LineStart", "LineEnd", "value", "", "e", "Lcom/example/xie/workbench/writing/WritingEffects;", "apply", "Companion", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class CharacterMeasure {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ CharacterMeasure[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private final String title;
    public static final CharacterMeasure Left = new CharacterMeasure("Left", 0, "左侧增加");
    public static final CharacterMeasure Right = new CharacterMeasure("Right", 1, "右侧增加");
    public static final CharacterMeasure LineStart = new CharacterMeasure("LineStart", 2, "行首留白");
    public static final CharacterMeasure LineEnd = new CharacterMeasure("LineEnd", 3, "行尾留白");

    /* compiled from: CharacterMeasure.kt */
    @Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CharacterMeasure.values().length];
            try {
                iArr[CharacterMeasure.Left.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CharacterMeasure.Right.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CharacterMeasure.LineStart.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[CharacterMeasure.LineEnd.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private static final /* synthetic */ CharacterMeasure[] $values() {
        return new CharacterMeasure[]{Left, Right, LineStart, LineEnd};
    }

    public static EnumEntries<CharacterMeasure> getEntries() {
        return $ENTRIES;
    }

    public static CharacterMeasure valueOf(String str) {
        return (CharacterMeasure) Enum.valueOf(CharacterMeasure.class, str);
    }

    public static CharacterMeasure[] values() {
        return (CharacterMeasure[]) $VALUES.clone();
    }

    private CharacterMeasure(String str, int i, String str2) {
        this.title = str2;
    }

    public final String getTitle() {
        return this.title;
    }

    static {
        CharacterMeasure[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
        INSTANCE = new Companion(null);
    }

    public final float value(WritingEffects e) {
        Intrinsics.checkNotNullParameter(e, "e");
        int i = WhenMappings.$EnumSwitchMapping$0[ordinal()];
        if (i == 1) {
            return e.getLeftIncrease();
        }
        if (i == 2) {
            return e.getRightIncrease();
        }
        if (i == 3) {
            return e.getLineStart();
        }
        if (i != 4) {
            throw new NoWhenBranchMatchedException();
        }
        return e.getLineEnd();
    }

    public final WritingEffects apply(WritingEffects e, float value) {
        Intrinsics.checkNotNullParameter(e, "e");
        int i = WhenMappings.$EnumSwitchMapping$0[ordinal()];
        if (i == 1) {
            return WritingEffects.copy$default(e, 0, 0, 0, 0.0f, 0.0f, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, null, value, 0.0f, 0, false, 0, false, 0, null, false, 0, false, 0, false, 0, false, 0, false, 0, null, null, -131073, 31, null);
        }
        if (i == 2) {
            return WritingEffects.copy$default(e, 0, 0, 0, 0.0f, 0.0f, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, null, 0.0f, value, 0, false, 0, false, 0, null, false, 0, false, 0, false, 0, false, 0, false, 0, null, null, -262145, 31, null);
        }
        if (i == 3) {
            return WritingEffects.copy$default(e, 0, 0, 0, value, 0.0f, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, null, 0.0f, 0.0f, 0, false, 0, false, 0, null, false, 0, false, 0, false, 0, false, 0, false, 0, null, null, -9, 31, null);
        }
        if (i != 4) {
            throw new NoWhenBranchMatchedException();
        }
        return WritingEffects.copy$default(e, 0, 0, 0, 0.0f, value, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, null, 0.0f, 0.0f, 0, false, 0, false, 0, null, false, 0, false, 0, false, 0, false, 0, false, 0, null, null, -17, 31, null);
    }

    /* compiled from: CharacterMeasure.kt */
    @Metadata(m443d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\b¨\u0006\t"}, m444d2 = {"Lcom/example/xie/workbench/writing/CharacterMeasure$Companion;", "", "<init>", "()V", "parse", "", TextBundle.TEXT_ENTRY, "", "(Ljava/lang/String;)Ljava/lang/Float;", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Float parse(String text) {
            Intrinsics.checkNotNullParameter(text, "text");
            Double doubleOrNull = StringsKt.toDoubleOrNull(StringsKt.trim((CharSequence) text).toString());
            if (doubleOrNull != null) {
                double doubleValue = doubleOrNull.doubleValue();
                if (Math.abs(doubleValue) > Double.MAX_VALUE || 0.0d > doubleValue || doubleValue > 100.0d) {
                    doubleOrNull = null;
                }
                if (doubleOrNull != null) {
                    return Float.valueOf((float) doubleOrNull.doubleValue());
                }
            }
            return null;
        }
    }
}
