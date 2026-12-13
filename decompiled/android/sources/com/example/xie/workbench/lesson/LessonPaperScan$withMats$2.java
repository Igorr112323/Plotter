package com.example.xie.workbench.lesson;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import org.opencv.core.Mat;

/* compiled from: LessonPaperScan.kt */
@Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class LessonPaperScan$withMats$2 implements Function0<Mat> {
    final /* synthetic */ List<Mat> $mats;

    public LessonPaperScan$withMats$2(List<Mat> list) {
        this.$mats = list;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Mat invoke() {
        Mat mat = new Mat();
        this.$mats.add(mat);
        return mat;
    }
}
