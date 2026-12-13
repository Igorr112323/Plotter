package com.example.xie.workbench.writing;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.i18n.TextBundle;

/* compiled from: NotePagination.kt */
@Metadata(m443d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u001e\b\u0081\b\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0005¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\t\u0010\u001d\u001a\u00020\bHÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003JW\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\f\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\"\u001a\u00020\u00052\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020\bHÖ\u0001J\t\u0010%\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0010R\u0011\u0010\f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012¨\u0006&"}, m444d2 = {"Lcom/example/xie/workbench/writing/NoteLine;", "", TextBundle.TEXT_ENTRY, "", "paragraphFirst", "", "sourceIndices", "", "", "anchor", "formula", "formulaError", "padding", "<init>", "(Ljava/lang/String;ZLjava/util/List;IZLjava/lang/String;Z)V", "getText", "()Ljava/lang/String;", "getParagraphFirst", "()Z", "getSourceIndices", "()Ljava/util/List;", "getAnchor", "()I", "getFormula", "getFormulaError", "getPadding", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "toString", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class NoteLine {
    public static final int $stable = 8;
    private final int anchor;
    private final boolean formula;
    private final String formulaError;
    private final boolean padding;
    private final boolean paragraphFirst;
    private final List<Integer> sourceIndices;
    private final String text;

    public static /* synthetic */ NoteLine copy$default(NoteLine noteLine, String str, boolean z, List list, int i, boolean z2, String str2, boolean z3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = noteLine.text;
        }
        if ((i2 & 2) != 0) {
            z = noteLine.paragraphFirst;
        }
        if ((i2 & 4) != 0) {
            list = noteLine.sourceIndices;
        }
        if ((i2 & 8) != 0) {
            i = noteLine.anchor;
        }
        if ((i2 & 16) != 0) {
            z2 = noteLine.formula;
        }
        if ((i2 & 32) != 0) {
            str2 = noteLine.formulaError;
        }
        if ((i2 & 64) != 0) {
            z3 = noteLine.padding;
        }
        String str3 = str2;
        boolean z4 = z3;
        boolean z5 = z2;
        List list2 = list;
        return noteLine.copy(str, z, list2, i, z5, str3, z4);
    }

    /* renamed from: component1, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getParagraphFirst() {
        return this.paragraphFirst;
    }

    public final List<Integer> component3() {
        return this.sourceIndices;
    }

    /* renamed from: component4, reason: from getter */
    public final int getAnchor() {
        return this.anchor;
    }

    /* renamed from: component5, reason: from getter */
    public final boolean getFormula() {
        return this.formula;
    }

    /* renamed from: component6, reason: from getter */
    public final String getFormulaError() {
        return this.formulaError;
    }

    /* renamed from: component7, reason: from getter */
    public final boolean getPadding() {
        return this.padding;
    }

    public final NoteLine copy(String text, boolean paragraphFirst, List<Integer> sourceIndices, int anchor, boolean formula, String formulaError, boolean padding) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(sourceIndices, "sourceIndices");
        return new NoteLine(text, paragraphFirst, sourceIndices, anchor, formula, formulaError, padding);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NoteLine)) {
            return false;
        }
        NoteLine noteLine = (NoteLine) other;
        return Intrinsics.areEqual(this.text, noteLine.text) && this.paragraphFirst == noteLine.paragraphFirst && Intrinsics.areEqual(this.sourceIndices, noteLine.sourceIndices) && this.anchor == noteLine.anchor && this.formula == noteLine.formula && Intrinsics.areEqual(this.formulaError, noteLine.formulaError) && this.padding == noteLine.padding;
    }

    public int hashCode() {
        int hashCode = ((((((((this.text.hashCode() * 31) + Boolean.hashCode(this.paragraphFirst)) * 31) + this.sourceIndices.hashCode()) * 31) + Integer.hashCode(this.anchor)) * 31) + Boolean.hashCode(this.formula)) * 31;
        String str = this.formulaError;
        return ((hashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.padding);
    }

    public String toString() {
        return "NoteLine(text=" + this.text + ", paragraphFirst=" + this.paragraphFirst + ", sourceIndices=" + this.sourceIndices + ", anchor=" + this.anchor + ", formula=" + this.formula + ", formulaError=" + this.formulaError + ", padding=" + this.padding + ")";
    }

    public NoteLine(String text, boolean z, List<Integer> sourceIndices, int i, boolean z2, String str, boolean z3) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(sourceIndices, "sourceIndices");
        this.text = text;
        this.paragraphFirst = z;
        this.sourceIndices = sourceIndices;
        this.anchor = i;
        this.formula = z2;
        this.formulaError = str;
        this.padding = z3;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.getPhiList()" because "resultVar" is null
        	at jadx.core.dex.visitors.InitCodeVariables.collectConnectedVars(InitCodeVariables.java:119)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:82)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:48)
        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:29)
        */
    public /* synthetic */ NoteLine(java.lang.String r9, boolean r10, java.util.List r11, int r12, boolean r13, java.lang.String r14, boolean r15, int r16, kotlin.jvm.internal.DefaultConstructorMarker r17) {
        /*
            r8 = this;
            r0 = r16 & 4
            if (r0 == 0) goto L8
            java.util.List r11 = kotlin.collections.CollectionsKt.emptyList()
        L8:
            r3 = r11
            r11 = r16 & 8
            r0 = 0
            if (r11 == 0) goto L10
            r4 = r0
            goto L11
        L10:
            r4 = r12
        L11:
            r11 = r16 & 16
            if (r11 == 0) goto L17
            r5 = r0
            goto L18
        L17:
            r5 = r13
        L18:
            r11 = r16 & 32
            if (r11 == 0) goto L1d
            r14 = 0
        L1d:
            r6 = r14
            r11 = r16 & 64
            if (r11 == 0) goto L27
            r7 = r0
            r1 = r9
            r2 = r10
            r0 = r8
            goto L2b
        L27:
            r7 = r15
            r0 = r8
            r1 = r9
            r2 = r10
        L2b:
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.writing.NoteLine.<init>(java.lang.String, boolean, java.util.List, int, boolean, java.lang.String, boolean, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }

    public final int getAnchor() {
        return this.anchor;
    }

    public final boolean getFormula() {
        return this.formula;
    }

    public final String getFormulaError() {
        return this.formulaError;
    }

    public final boolean getPadding() {
        return this.padding;
    }

    public final boolean getParagraphFirst() {
        return this.paragraphFirst;
    }

    public final List<Integer> getSourceIndices() {
        return this.sourceIndices;
    }

    public final String getText() {
        return this.text;
    }
}
