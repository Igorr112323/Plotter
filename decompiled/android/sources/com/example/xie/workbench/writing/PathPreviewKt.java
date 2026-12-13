package com.example.xie.workbench.writing;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import androidx.compose.p000ui.Modifier;
import androidx.compose.p000ui.graphics.AndroidCanvas_androidKt;
import androidx.compose.p000ui.graphics.ColorKt;
import androidx.compose.p000ui.graphics.drawscope.DrawScope;
import androidx.compose.p000ui.semantics.SemanticsPropertiesKt;
import androidx.compose.p000ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import com.example.xie.p003ui.theme.CloudColors;
import com.example.xie.workbench.CreationMode;
import com.example.xie.workbench.EditorDraft;
import com.example.xie.workbench.PageParameters;
import com.example.xie.workbench.PreviewLineStyle;
import com.example.xie.workbench.PreviewPaperLayout;
import com.example.xie.workbench.PreviewRulersKt;
import com.example.xie.workbench.auth.FeedbackClient;
import com.example.xie.workbench.lesson.LessonPreviewKt;
import com.example.xie.workbench.localization.UiRuntime;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.bouncycastle.asn1.cmc.BodyPartID;

/* compiled from: PathPreview.kt */
@Metadata(m443d1 = {"\u0000F\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\u001a\u0016\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0002\u001ag\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u00102\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u0016H\u0007¢\u0006\u0002\u0010\u0017¨\u0006\u0018"}, m444d2 = {"previewPath", "Landroid/graphics/Path;", "strokes", "", "Lcom/example/xie/workbench/writing/PenStroke;", "RealPathPreview", "", "draft", "Lcom/example/xie/workbench/EditorDraft;", "document", "Lcom/example/xie/workbench/writing/PathDocument;", "error", "", "modifier", "Landroidx/compose/ui/Modifier;", "showRulers", "", "showCoordinates", "framed", "background", "Landroid/graphics/Bitmap;", "backgroundDarkness", "", "(Lcom/example/xie/workbench/EditorDraft;Lcom/example/xie/workbench/writing/PathDocument;Ljava/lang/String;Landroidx/compose/ui/Modifier;ZZZLandroid/graphics/Bitmap;FLandroidx/compose/runtime/Composer;II)V", "app"}, m445k = 2, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class PathPreviewKt {
    static final Unit RealPathPreview$lambda$23(EditorDraft editorDraft, PathDocument pathDocument, String str, Modifier modifier, boolean z, boolean z2, boolean z3, Bitmap bitmap, float f, int i, int i2, Composer composer, int i3) {
        RealPathPreview(editorDraft, pathDocument, str, modifier, z, z2, z3, bitmap, f, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    private static final Path previewPath(List<PenStroke> list) {
        Path path = new Path();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            int i = 0;
            for (Object obj : ((PenStroke) it.next()).getPoints()) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                PenPoint penPoint = (PenPoint) obj;
                if (i == 0) {
                    path.moveTo(penPoint.getX(), penPoint.getY());
                } else {
                    path.lineTo(penPoint.getX(), penPoint.getY());
                }
                i = i2;
            }
        }
        return path;
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x041c  */
    /* JADX WARN: Removed duplicated region for block: B:112:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:158:0x040a  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0123  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void RealPathPreview(final com.example.xie.workbench.EditorDraft r28, final com.example.xie.workbench.writing.PathDocument r29, final java.lang.String r30, androidx.compose.p000ui.Modifier r31, boolean r32, boolean r33, boolean r34, android.graphics.Bitmap r35, float r36, androidx.compose.runtime.Composer r37, final int r38, final int r39) {
        /*
            Method dump skipped, instructions count: 1070
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.writing.PathPreviewKt.RealPathPreview(com.example.xie.workbench.EditorDraft, com.example.xie.workbench.writing.PathDocument, java.lang.String, androidx.compose.ui.Modifier, boolean, boolean, boolean, android.graphics.Bitmap, float, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x02b3  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x02ab  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x02af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static final kotlin.Unit RealPathPreview$lambda$22(final com.example.xie.workbench.writing.WritingPage r26, final com.example.xie.workbench.EditorDraft r27, final boolean r28, final com.example.xie.workbench.writing.PathDocument r29, final boolean r30, final android.graphics.Paint r31, final android.graphics.Bitmap r32, final android.graphics.ColorMatrixColorFilter r33, final java.util.Map r34, final int r35, final android.graphics.Path r36, final android.graphics.Paint r37, java.lang.String r38, androidx.compose.runtime.Composer r39, int r40) {
        /*
            Method dump skipped, instructions count: 805
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.writing.PathPreviewKt.RealPathPreview$lambda$22(com.example.xie.workbench.writing.WritingPage, com.example.xie.workbench.EditorDraft, boolean, com.example.xie.workbench.writing.PathDocument, boolean, android.graphics.Paint, android.graphics.Bitmap, android.graphics.ColorMatrixColorFilter, java.util.Map, int, android.graphics.Path, android.graphics.Paint, java.lang.String, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    static final Unit RealPathPreview$lambda$22$lambda$14$lambda$13(EditorDraft editorDraft, WritingPage writingPage, boolean z, PathDocument pathDocument, SemanticsPropertyReceiver semantics) {
        String str;
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        String text = UiRuntime.INSTANCE.text(editorDraft.getMode().getLabel() + "真实笔画预览，第" + (editorDraft.getPage() + 1) + "页，" + writingPage.getStrokes().size() + "笔。" + StringsKt.take(CollectionsKt.joinToString$default(writingPage.getLines(), " ", null, null, 0, null, null, 62, null), FeedbackClient.MAX_CONTACT));
        if (z) {
            Intrinsics.checkNotNull(pathDocument);
            str = PreviewRulersKt.previewRulerDescription(pathDocument.getPaperWidthMm(), pathDocument.getPaperHeightMm());
        } else {
            str = "";
        }
        SemanticsPropertiesKt.setContentDescription(semantics, text + str);
        return Unit.INSTANCE;
    }

    static final Unit RealPathPreview$lambda$22$lambda$21$lambda$20(EditorDraft editorDraft, PathDocument pathDocument, boolean z, boolean z2, Paint paint, Bitmap bitmap, ColorMatrixColorFilter colorMatrixColorFilter, Map map, int i, Path path, Paint paint2, DrawScope Canvas) {
        float f;
        PageParameters pageParameters;
        float f2;
        PreviewPaperLayout previewPaperLayout;
        Paint paint3 = paint;
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        PageParameters parameters = editorDraft.getParameters();
        Canvas nativeCanvas = AndroidCanvas_androidKt.getNativeCanvas(Canvas.getDrawContext().getCanvas());
        Intrinsics.checkNotNull(pathDocument);
        float paperWidthMm = pathDocument.getPaperWidthMm();
        float paperHeightMm = pathDocument.getPaperHeightMm();
        PreviewPaperLayout previewPaperLayout2 = PreviewRulersKt.previewPaperLayout(Float.intBitsToFloat((int) (Canvas.mo5940getSizeNHjbRc() >> 32)), Float.intBitsToFloat((int) (Canvas.mo5940getSizeNHjbRc() & BodyPartID.bodyIdMax)), paperWidthMm, paperHeightMm, Canvas.getDensity(), Canvas.getFontScale(), z, z2);
        float scale = previewPaperLayout2.getScale();
        if (z) {
            paint3.setStyle(Paint.Style.FILL);
            paint3.setColor(ColorKt.m5420toArgb8_81llA(CloudColors.INSTANCE.m8567getSurface0d7_KjU()));
            nativeCanvas.drawRect(previewPaperLayout2.getLeft(), previewPaperLayout2.getTop(), previewPaperLayout2.getRight(), previewPaperLayout2.getBottom(), paint);
            nativeCanvas = nativeCanvas;
            paint3 = paint;
            paint3.setStyle(Paint.Style.STROKE);
        }
        nativeCanvas.save();
        nativeCanvas.translate(previewPaperLayout2.getLeft(), previewPaperLayout2.getTop());
        nativeCanvas.scale(scale, scale);
        nativeCanvas.translate(-pathDocument.getViewportLeftMm(), -pathDocument.getViewportTopMm());
        nativeCanvas.clipRect(pathDocument.getViewportLeftMm(), pathDocument.getViewportTopMm(), pathDocument.getViewportLeftMm() + paperWidthMm, pathDocument.getViewportTopMm() + paperHeightMm);
        if (editorDraft.getMode() == CreationMode.NOTE) {
            f = scale;
            pageParameters = PageParameters.copy$default(parameters, NotePages.INSTANCE.width(parameters), 0.0f, 0, 0, 0, 0.0f, 0.0f, 0.0f, 0.0f, null, null, 0, 0, false, false, false, false, false, 0.0f, false, 0, 0, 4194302, null);
        } else {
            f = scale;
            pageParameters = parameters;
        }
        if (bitmap != null) {
            nativeCanvas.save();
            float f3 = 2.0f;
            if (!editorDraft.getMode().isPageEditor()) {
                nativeCanvas.rotate(parameters.getRotation(), pageParameters.getWidth() / 2.0f, pageParameters.getHeight() / 2.0f);
            }
            paint3.setStyle(Paint.Style.FILL);
            paint3.setColor(-1);
            paint3.setColorFilter(colorMatrixColorFilter);
            int i2 = 1;
            int i3 = parameters.getDoublePage() ? 2 : 1;
            int i4 = 0;
            while (i4 < i3) {
                float f4 = f3;
                float min = Math.min(parameters.getWidth() / bitmap.getWidth(), parameters.getHeight() / bitmap.getHeight());
                float width = bitmap.getWidth() * min;
                float height = bitmap.getHeight() * min;
                float width2 = ((parameters.getWidth() - width) / f4) + (i4 == i2 ? parameters.getWidth() + parameters.getPageGap() : 0.0f);
                float height2 = (parameters.getHeight() - height) / f4;
                if (editorDraft.getMode().isPageEditor()) {
                    LessonPreviewKt.drawLessonBackground(nativeCanvas, bitmap, editorDraft.getLesson().page(editorDraft.getPage()), paint3);
                } else {
                    nativeCanvas.drawBitmap(bitmap, (Rect) null, new RectF(width2, height2, width + width2, height + height2), paint3);
                }
                i4++;
                f3 = f4;
                i2 = 1;
            }
            paint3.setColorFilter(null);
            nativeCanvas.restore();
            paint3.setStyle(Paint.Style.STROKE);
        }
        float gridWidthPx = PreviewLineStyle.INSTANCE.gridWidthPx(Canvas.getDensity(), f) / f;
        paint3.setStrokeWidth(gridWidthPx);
        paint3.setColor(ColorKt.m5420toArgb8_81llA(CloudColors.INSTANCE.m8563getPaperLine0d7_KjU()));
        if (editorDraft.getMode() == CreationMode.GRID) {
            float cellWidth = GridPagination.INSTANCE.cellWidth(parameters);
            float cellHeight = GridPagination.INSTANCE.cellHeight(parameters);
            int rows = parameters.getRows();
            int i5 = 0;
            while (i5 < rows) {
                int columns = parameters.getColumns();
                int i6 = 0;
                while (i6 < columns) {
                    float columnSpacing = (parameters.getColumnSpacing() + cellWidth) * i6;
                    float rowSpacing = i5 * (cellHeight + parameters.getRowSpacing());
                    float f5 = columnSpacing + cellWidth;
                    PreviewPaperLayout previewPaperLayout3 = previewPaperLayout2;
                    float f6 = cellHeight;
                    RealPathPreview$lambda$22$lambda$21$lambda$20$guide(editorDraft, pageParameters, nativeCanvas, paint3, columnSpacing, rowSpacing, f5, rowSpacing);
                    float f7 = rowSpacing + f6;
                    paint3 = paint;
                    RealPathPreview$lambda$22$lambda$21$lambda$20$guide(editorDraft, pageParameters, nativeCanvas, paint3, f5, rowSpacing, f5, f7);
                    RealPathPreview$lambda$22$lambda$21$lambda$20$guide(editorDraft, pageParameters, nativeCanvas, paint3, f5, f7, columnSpacing, f7);
                    RealPathPreview$lambda$22$lambda$21$lambda$20$guide(editorDraft, pageParameters, nativeCanvas, paint3, columnSpacing, f7, columnSpacing, rowSpacing);
                    i6++;
                    previewPaperLayout2 = previewPaperLayout3;
                    f = f;
                    cellWidth = cellWidth;
                    cellHeight = f6;
                }
                i5++;
                paint3 = paint;
                cellWidth = cellWidth;
                cellHeight = cellHeight;
            }
            f2 = f;
            previewPaperLayout = previewPaperLayout2;
        } else {
            f2 = f;
            previewPaperLayout = previewPaperLayout2;
            if (editorDraft.getMode() == CreationMode.NOTE) {
                for (PenStroke penStroke : NotePages.INSTANCE.borders(parameters, Integer.valueOf(editorDraft.getPage()))) {
                    PenPoint penPoint = (PenPoint) CollectionsKt.first((List) penStroke.getPoints());
                    PenPoint penPoint2 = (PenPoint) CollectionsKt.last((List) penStroke.getPoints());
                    RealPathPreview$lambda$22$lambda$21$lambda$20$guide(editorDraft, pageParameters, nativeCanvas, paint, penPoint.getX(), penPoint.getY(), penPoint2.getX(), penPoint2.getY());
                }
            }
        }
        paint.setStrokeWidth(PreviewLineStyle.INSTANCE.inkWidthPx(f2) / f2);
        for (Map.Entry entry : map.entrySet()) {
            int intValue = ((Number) entry.getKey()).intValue();
            Path path2 = (Path) entry.getValue();
            paint.setColor(intValue);
            nativeCanvas.drawPath(path2, paint);
        }
        if (i > 0) {
            paint.setColor(ColorKt.m5420toArgb8_81llA(CloudColors.INSTANCE.m8563getPaperLine0d7_KjU()));
            paint.setStrokeWidth(gridWidthPx);
            nativeCanvas.drawPath(path, paint);
        }
        nativeCanvas.restore();
        if (z) {
            PreviewRulersKt.drawPreviewRulers(Canvas, previewPaperLayout, paint2, z2);
        }
        return Unit.INSTANCE;
    }

    private static final void RealPathPreview$lambda$22$lambda$21$lambda$20$guide(EditorDraft editorDraft, PageParameters pageParameters, Canvas canvas, Paint paint, float f, float f2, float f3, float f4) {
        PenPoint point = PaperRotation.INSTANCE.point(new PenPoint(f, f2), editorDraft.getMode(), pageParameters);
        PenPoint point2 = PaperRotation.INSTANCE.point(new PenPoint(f3, f4), editorDraft.getMode(), pageParameters);
        canvas.drawLine(point.getX(), point.getY(), point2.getX(), point2.getY(), paint);
    }
}
