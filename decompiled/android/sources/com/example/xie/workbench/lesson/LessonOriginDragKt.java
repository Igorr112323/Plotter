package com.example.xie.workbench.lesson;

import androidx.compose.p000ui.geometry.Offset;
import androidx.compose.runtime.MutableState;
import com.example.xie.workbench.CreationMode;
import com.example.xie.workbench.PreviewViewportState;
import com.example.xie.workbench.WorkbenchState;
import com.example.xie.workbench.writing.InkBounds;
import com.example.xie.workbench.writing.PenPoint;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LessonOriginDrag.kt */
@Metadata(m443d1 = {"\u0000.\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a>\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0000¨\u0006\u000e"}, m444d2 = {"beginLessonOriginDrag", "Lcom/example/xie/workbench/lesson/LessonHandleDrag;", "Lcom/example/xie/workbench/WorkbenchState;", "page", "Lcom/example/xie/workbench/lesson/LessonPage;", "table", "Lcom/example/xie/workbench/writing/InkBounds;", "corner", "", "scale", "", "preview", "Landroidx/compose/runtime/MutableState;", "Landroidx/compose/ui/geometry/Offset;", "app"}, m445k = 2, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class LessonOriginDragKt {
    public static final LessonHandleDrag beginLessonOriginDrag(WorkbenchState workbenchState, LessonPage page, InkBounds inkBounds, String corner, float f, MutableState<Offset> preview) {
        Intrinsics.checkNotNullParameter(workbenchState, "<this>");
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(corner, "corner");
        Intrinsics.checkNotNullParameter(preview, "preview");
        CreationMode currentMode = workbenchState.currentMode();
        if (!currentMode.isPageEditor() || !workbenchState.getCanEditCoordinates() || workbenchState.getSheet() != null || Math.abs(f) > Float.MAX_VALUE || f <= 0.0f) {
            return null;
        }
        PreviewViewportState previewViewportState = (PreviewViewportState) MapsKt.getValue(workbenchState.getPreviewViewports$app(), currentMode);
        float zoom = previewViewportState.getZoom();
        long m8621getPanF1C5BW0 = previewViewportState.m8621getPanF1C5BW0();
        PenPoint writingOrigin$default = LessonDocumentKt.writingOrigin$default(page, corner, inkBounds, null, 4, null);
        return new LessonOriginDragKt$beginLessonOriginDrag$1(writingOrigin$default, f, zoom, page, preview, workbenchState, currentMode, corner, previewViewportState, m8621getPanF1C5BW0, page.getOriginAdjustment() == null ? writingOrigin$default : LessonDocumentKt.writingOrigin$default(LessonPage.copy$default(page, null, null, 0.0f, 0.0f, null, 0.0f, null, false, null, 0, 767, null), corner, inkBounds, null, 4, null));
    }
}
