package com.example.xie.workbench.machine;

import com.tom_roush.pdfbox.pdmodel.common.PDPageLabelRange;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: MotionController.kt */
@Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.machine.MotionController", m455f = "MotionController.kt", m456i = {0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8}, m457l = {652, 657, 660, 662, 663, 672, 672, 679, 704}, m458m = "preflight", m459n = {PDPageLabelRange.STYLE_ROMAN_LOWER, "mode", "expectedReportInches", "stoppedParent", "reuseFirmware", "synchronizeModal", "reuseManualInspection", "reuseConfiguration", PDPageLabelRange.STYLE_ROMAN_LOWER, "mode", "expectedReportInches", "stoppedParent", "reuseFirmware", "synchronizeModal", "reuseManualInspection", "reuseConfiguration", "reuse", PDPageLabelRange.STYLE_ROMAN_LOWER, "mode", "expectedReportInches", "stoppedParent", "inspection", "settings", "reuseFirmware", "synchronizeModal", "reuseManualInspection", "reuseConfiguration", "reuse", PDPageLabelRange.STYLE_ROMAN_LOWER, "mode", "expectedReportInches", "stoppedParent", "inspection", "settings", "reuseFirmware", "synchronizeModal", "reuseManualInspection", "reuseConfiguration", "reuse", PDPageLabelRange.STYLE_ROMAN_LOWER, "mode", "expectedReportInches", "stoppedParent", "inspection", "settings", "reuseFirmware", "synchronizeModal", "reuseManualInspection", "reuseConfiguration", "reuse", PDPageLabelRange.STYLE_ROMAN_LOWER, "mode", "expectedReportInches", "stoppedParent", "inspection", "settings", "reportInches", "laserMode", "reuseFirmware", "synchronizeModal", "reuseManualInspection", "reuseConfiguration", "reuse", PDPageLabelRange.STYLE_ROMAN_LOWER, "mode", "expectedReportInches", "stoppedParent", "inspection", "settings", "reportInches", "laserMode", "reuseFirmware", "synchronizeModal", "reuseManualInspection", "reuseConfiguration", "reuse", PDPageLabelRange.STYLE_ROMAN_LOWER, "mode", "expectedReportInches", "stoppedParent", "inspection", "settings", "reportInches", "laserMode", "firmware", "connection", "originalModal", "reuseFirmware", "synchronizeModal", "reuseManualInspection", "reuseConfiguration", "reuse", "controllerGeneration", PDPageLabelRange.STYLE_ROMAN_LOWER, "mode", "expectedReportInches", "stoppedParent", "inspection", "settings", "reportInches", "laserMode", "firmware", "connection", "originalModal", "modal", "words", "reuseFirmware", "synchronizeModal", "reuseManualInspection", "reuseConfiguration", "reuse", "controllerGeneration", "cms32"}, m460s = {"L$0", "L$1", "L$2", "L$3", "Z$0", "Z$1", "Z$2", "Z$3", "L$0", "L$1", "L$2", "L$3", "Z$0", "Z$1", "Z$2", "Z$3", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "Z$0", "Z$1", "Z$2", "Z$3", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "Z$0", "Z$1", "Z$2", "Z$3", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "Z$0", "Z$1", "Z$2", "Z$3", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "Z$0", "Z$1", "Z$2", "Z$3", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "Z$0", "Z$1", "Z$2", "Z$3", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "Z$0", "Z$1", "Z$2", "Z$3", "I$0", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "Z$0", "Z$1", "Z$2", "Z$3", "I$0", "J$0", "I$1"})
/* loaded from: classes2.dex */
final class MotionController$preflight$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    long J$0;
    Object L$0;
    Object L$1;
    Object L$10;
    Object L$11;
    Object L$12;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    boolean Z$0;
    boolean Z$1;
    boolean Z$2;
    boolean Z$3;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ MotionController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MotionController$preflight$1(MotionController motionController, Continuation<? super MotionController$preflight$1> continuation) {
        super(continuation);
        this.this$0 = motionController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object preflight;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        preflight = this.this$0.preflight(null, null, false, false, null, false, false, null, this);
        return preflight;
    }
}
