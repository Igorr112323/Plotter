package com.example.xie.workbench.machine;

import com.example.xie.workbench.CreationMode;
import com.example.xie.workbench.EditorDraft;
import com.example.xie.workbench.PageParameters;
import com.example.xie.workbench.writing.NotePages;
import com.example.xie.workbench.writing.PathDocument;
import com.example.xie.workbench.writing.TrialWritePolicy;
import com.tom_roush.pdfbox.contentstream.operator.OperatorName;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WritingProfile.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000&\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a \u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0000\u001aT\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0000¨\u0006\u0011"}, m444d2 = {"paperSize", "Lkotlin/Pair;", "", "Lcom/example/xie/workbench/machine/MotionRequest;", "doc", "Lcom/example/xie/workbench/writing/PathDocument;", "mapPaperPoint", "x", OperatorName.CURVE_TO_REPLICATE_FINAL_POINT, "width", "height", "origin", "", "invertX", "", "invertY", "swapXY", "app"}, m445k = 2, m446mv = {2, 2, 0}, m448xi = 48)
public final class WritingProfileKt {
    /* JADX WARN: Code duplicated, block: B:20:0x0043  */
    /* JADX WARN: Code duplicated, block: B:22:0x0049  */
    /* JADX WARN: Code duplicated, block: B:24:0x004f  */
    /* JADX WARN: Code duplicated, block: B:25:0x0054  */
    /* JADX WARN: Code duplicated, block: B:28:0x0066  */
    public static final Pair<Double, Double> paperSize(MotionRequest motionRequest, PathDocument doc) {
        float paperWidthMm;
        double dDoubleValue;
        Double logicalPaperHeight;
        float paperHeightMm;
        double dDoubleValue2;
        EditorDraft draft;
        Intrinsics.checkNotNullParameter(motionRequest, "<this>");
        Intrinsics.checkNotNullParameter(doc, "doc");
        TrialWritePolicy.Prepared trial = motionRequest.getTrial();
        PageParameters parameters = null;
        if (trial != null && (draft = trial.getDraft()) != null) {
            if (draft.getMode() != CreationMode.NOTE) {
                draft = null;
            }
            if (draft != null) {
                parameters = draft.getParameters();
            }
        }
        if (parameters != null) {
            paperWidthMm = NotePages.INSTANCE.width(parameters);
        } else {
            Double logicalPaperWidth = motionRequest.getLogicalPaperWidth();
            if (logicalPaperWidth != null) {
                dDoubleValue = logicalPaperWidth.doubleValue();
            } else {
                paperWidthMm = doc.getPaperWidthMm();
            }
            if (parameters == null) {
                logicalPaperHeight = motionRequest.getLogicalPaperHeight();
                if (logicalPaperHeight != null) {
                    dDoubleValue2 = logicalPaperHeight.doubleValue();
                } else {
                    paperHeightMm = doc.getPaperHeightMm();
                }
                if (Math.abs(dDoubleValue) <= Double.MAX_VALUE || Math.abs(dDoubleValue2) > Double.MAX_VALUE || dDoubleValue <= 0.0d || dDoubleValue2 <= 0.0d) {
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
                return TuplesKt.m451to(Double.valueOf(dDoubleValue), Double.valueOf(dDoubleValue2));
            }
            paperHeightMm = parameters.getHeight();
            dDoubleValue2 = paperHeightMm;
            if (Math.abs(dDoubleValue) <= Double.MAX_VALUE) {
            }
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        dDoubleValue = paperWidthMm;
        if (parameters == null) {
            paperHeightMm = parameters.getHeight();
        } else {
            logicalPaperHeight = motionRequest.getLogicalPaperHeight();
            if (logicalPaperHeight != null) {
                dDoubleValue2 = logicalPaperHeight.doubleValue();
            } else {
                paperHeightMm = doc.getPaperHeightMm();
            }
            if (Math.abs(dDoubleValue) <= Double.MAX_VALUE) {
            }
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        dDoubleValue2 = paperHeightMm;
        if (Math.abs(dDoubleValue) <= Double.MAX_VALUE) {
        }
        throw new IllegalArgumentException("Failed requirement.".toString());
    }

    public static final Pair<Double, Double> mapPaperPoint(double d, double d2, double d3, double d4, String origin, boolean z, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(origin, "origin");
        return new CoordinateConfig(origin, z, z2, z3).transform(d, d2, d3, d4);
    }
}
