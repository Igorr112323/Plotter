package com.example.xie.workbench;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.jcajce.util.AnnotatedPrivateKey;

/* JADX INFO: compiled from: EditorSheets.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\nHÆ\u0003JE\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\n2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006\""}, m444d2 = {"Lcom/example/xie/workbench/ParameterField;", "", "key", "", AnnotatedPrivateKey.LABEL, "min", "", "max", "unit", "integer", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;FFLjava/lang/String;Z)V", "getKey", "()Ljava/lang/String;", "getLabel", "getMin", "()F", "getMax", "getUnit", "getInteger", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toString", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final /* data */ class ParameterField {
    public static final int $stable = 0;
    private final boolean integer;
    private final String key;
    private final String label;
    private final float max;
    private final float min;
    private final String unit;

    public static /* synthetic */ ParameterField copy$default(ParameterField parameterField, String str, String str2, float f, float f2, String str3, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = parameterField.key;
        }
        if ((i & 2) != 0) {
            str2 = parameterField.label;
        }
        if ((i & 4) != 0) {
            f = parameterField.min;
        }
        if ((i & 8) != 0) {
            f2 = parameterField.max;
        }
        if ((i & 16) != 0) {
            str3 = parameterField.unit;
        }
        if ((i & 32) != 0) {
            z = parameterField.integer;
        }
        String str4 = str3;
        boolean z2 = z;
        return parameterField.copy(str, str2, f, f2, str4, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getKey() {
        return this.key;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final float getMin() {
        return this.min;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final float getMax() {
        return this.max;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getUnit() {
        return this.unit;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getInteger() {
        return this.integer;
    }

    public final ParameterField copy(String key, String label, float min, float max, String unit, boolean integer) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(unit, "unit");
        return new ParameterField(key, label, min, max, unit, integer);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ParameterField)) {
            return false;
        }
        ParameterField parameterField = (ParameterField) other;
        return Intrinsics.areEqual(this.key, parameterField.key) && Intrinsics.areEqual(this.label, parameterField.label) && Float.compare(this.min, parameterField.min) == 0 && Float.compare(this.max, parameterField.max) == 0 && Intrinsics.areEqual(this.unit, parameterField.unit) && this.integer == parameterField.integer;
    }

    public int hashCode() {
        return (((((((((this.key.hashCode() * 31) + this.label.hashCode()) * 31) + Float.hashCode(this.min)) * 31) + Float.hashCode(this.max)) * 31) + this.unit.hashCode()) * 31) + Boolean.hashCode(this.integer);
    }

    public String toString() {
        return "ParameterField(key=" + this.key + ", label=" + this.label + ", min=" + this.min + ", max=" + this.max + ", unit=" + this.unit + ", integer=" + this.integer + ")";
    }

    public ParameterField(String key, String label, float f, float f2, String unit, boolean z) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(unit, "unit");
        this.key = key;
        this.label = label;
        this.min = f;
        this.max = f2;
        this.unit = unit;
        this.integer = z;
    }

    public /* synthetic */ ParameterField(String str, String str2, float f, float f2, String str3, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, f, f2, (i & 16) != 0 ? "mm" : str3, (i & 32) != 0 ? false : z);
    }

    public final boolean getInteger() {
        return this.integer;
    }

    public final String getKey() {
        return this.key;
    }

    public final String getLabel() {
        return this.label;
    }

    public final float getMax() {
        return this.max;
    }

    public final float getMin() {
        return this.min;
    }

    public final String getUnit() {
        return this.unit;
    }
}
