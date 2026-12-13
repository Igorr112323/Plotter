package com.example.xie.workbench.machine;

import com.tom_roush.pdfbox.contentstream.operator.OperatorName;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WritingProfile.kt */
@Metadata(m443d1 = {"\u0000&\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a \u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0000\u001aT\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0000¨\u0006\u0011"}, m444d2 = {"paperSize", "Lkotlin/Pair;", "", "Lcom/example/xie/workbench/machine/MotionRequest;", "doc", "Lcom/example/xie/workbench/writing/PathDocument;", "mapPaperPoint", "x", OperatorName.CURVE_TO_REPLICATE_FINAL_POINT, "width", "height", "origin", "", "invertX", "", "invertY", "swapXY", "app"}, m445k = 2, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class WritingProfileKt {
    /* JADX WARN: Removed duplicated region for block: B:14:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Pair<java.lang.Double, java.lang.Double> paperSize(com.example.xie.workbench.machine.MotionRequest r6, com.example.xie.workbench.writing.PathDocument r7) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "doc"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            com.example.xie.workbench.writing.TrialWritePolicy$Prepared r0 = r6.getTrial()
            r1 = 0
            if (r0 == 0) goto L27
            com.example.xie.workbench.EditorDraft r0 = r0.getDraft()
            if (r0 == 0) goto L27
            com.example.xie.workbench.CreationMode r2 = r0.getMode()
            com.example.xie.workbench.CreationMode r3 = com.example.xie.workbench.CreationMode.NOTE
            if (r2 != r3) goto L20
            goto L21
        L20:
            r0 = r1
        L21:
            if (r0 == 0) goto L27
            com.example.xie.workbench.PageParameters r1 = r0.getParameters()
        L27:
            if (r1 == 0) goto L31
            com.example.xie.workbench.writing.NotePages r0 = com.example.xie.workbench.writing.NotePages.INSTANCE
            float r0 = r0.width(r1)
        L2f:
            double r2 = (double) r0
            goto L41
        L31:
            java.lang.Double r0 = r6.getLogicalPaperWidth()
            if (r0 == 0) goto L3c
            double r2 = r0.doubleValue()
            goto L41
        L3c:
            float r0 = r7.getPaperWidthMm()
            goto L2f
        L41:
            if (r1 == 0) goto L49
            float r6 = r1.getHeight()
        L47:
            double r6 = (double) r6
            goto L59
        L49:
            java.lang.Double r6 = r6.getLogicalPaperHeight()
            if (r6 == 0) goto L54
            double r6 = r6.doubleValue()
            goto L59
        L54:
            float r6 = r7.getPaperHeightMm()
            goto L47
        L59:
            double r0 = java.lang.Math.abs(r2)
            r4 = 9218868437227405311(0x7fefffffffffffff, double:1.7976931348623157E308)
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r0 > 0) goto L85
            double r0 = java.lang.Math.abs(r6)
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r0 > 0) goto L85
            r0 = 0
            int r4 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r4 <= 0) goto L85
            int r0 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r0 <= 0) goto L85
            java.lang.Double r0 = java.lang.Double.valueOf(r2)
            java.lang.Double r6 = java.lang.Double.valueOf(r6)
            kotlin.Pair r6 = kotlin.TuplesKt.m451to(r0, r6)
            return r6
        L85:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.String r7 = "Failed requirement."
            java.lang.String r7 = r7.toString()
            r6.<init>(r7)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.WritingProfileKt.paperSize(com.example.xie.workbench.machine.MotionRequest, com.example.xie.workbench.writing.PathDocument):kotlin.Pair");
    }

    public static final Pair<Double, Double> mapPaperPoint(double d, double d2, double d3, double d4, String origin, boolean z, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(origin, "origin");
        return new CoordinateConfig(origin, z, z2, z3).transform(d, d2, d3, d4);
    }
}
