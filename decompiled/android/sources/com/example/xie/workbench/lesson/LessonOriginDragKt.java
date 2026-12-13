package com.example.xie.workbench.lesson;

import androidx.compose.p000ui.geometry.Offset;
import androidx.compose.runtime.MutableState;
import com.example.xie.workbench.CreationMode;
import com.example.xie.workbench.EditorDraft;
import com.example.xie.workbench.PreviewViewportState;
import com.example.xie.workbench.WorkbenchState;
import com.example.xie.workbench.writing.InkBounds;
import com.example.xie.workbench.writing.PenPoint;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.bouncycastle.asn1.cmc.BodyPartID;

/* JADX INFO: compiled from: LessonOriginDrag.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000.\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a>\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0000¨\u0006\u000e"}, m444d2 = {"beginLessonOriginDrag", "Lcom/example/xie/workbench/lesson/LessonHandleDrag;", "Lcom/example/xie/workbench/WorkbenchState;", "page", "Lcom/example/xie/workbench/lesson/LessonPage;", "table", "Lcom/example/xie/workbench/writing/InkBounds;", "corner", "", "scale", "", "preview", "Landroidx/compose/runtime/MutableState;", "Landroidx/compose/ui/geometry/Offset;", "app"}, m445k = 2, m446mv = {2, 2, 0}, m448xi = 48)
public final class LessonOriginDragKt {
    public static final LessonHandleDrag beginLessonOriginDrag(WorkbenchState workbenchState, LessonPage page, InkBounds inkBounds, String corner, float f, MutableState<Offset> preview) {
        Intrinsics.checkNotNullParameter(workbenchState, "<this>");
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(corner, "corner");
        Intrinsics.checkNotNullParameter(preview, "preview");
        CreationMode creationModeCurrentMode = workbenchState.currentMode();
        if (!creationModeCurrentMode.isPageEditor() || !workbenchState.getCanEditCoordinates() || workbenchState.getSheet() != null || Math.abs(f) > Float.MAX_VALUE || f <= 0.0f) {
            return null;
        }
        PreviewViewportState previewViewportState = (PreviewViewportState) MapsKt.getValue(workbenchState.getPreviewViewports$app(), creationModeCurrentMode);
        float zoom = previewViewportState.getZoom();
        long jM8621getPanF1C5BW0 = previewViewportState.m8621getPanF1C5BW0();
        PenPoint penPointWritingOrigin$default = LessonDocumentKt.writingOrigin$default(page, corner, inkBounds, null, 4, null);
        return new C20751(penPointWritingOrigin$default, f, zoom, page, preview, workbenchState, creationModeCurrentMode, corner, previewViewportState, jM8621getPanF1C5BW0, page.getOriginAdjustment() == null ? penPointWritingOrigin$default : LessonDocumentKt.writingOrigin$default(LessonPage.copy$default(page, null, null, 0.0f, 0.0f, null, 0.0f, null, false, null, 0, 767, null), corner, inkBounds, null, 4, null));
    }

    /* JADX INFO: renamed from: com.example.xie.workbench.lesson.LessonOriginDragKt$beginLessonOriginDrag$1 */
    /* JADX INFO: compiled from: LessonOriginDrag.kt */
    @Metadata(m443d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\b\u0010\n\u001a\u00020\u0005H\u0016J\b\u0010\u000b\u001a\u00020\u0005H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\f"}, m444d2 = {"com/example/xie/workbench/lesson/LessonOriginDragKt$beginLessonOriginDrag$1", "Lcom/example/xie/workbench/lesson/LessonHandleDrag;", "point", "Lcom/example/xie/workbench/writing/PenPoint;", "preview", "", "delta", "Landroidx/compose/ui/geometry/Offset;", "preview-k-4lQ0M", "(J)V", "finish", "cancel", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    public static final class C20751 implements LessonHandleDrag {
        final /* synthetic */ PenPoint $automatic;
        final /* synthetic */ String $corner;
        final /* synthetic */ CreationMode $mode;
        final /* synthetic */ LessonPage $page;
        final /* synthetic */ long $pan;
        final /* synthetic */ MutableState<Offset> $preview;
        final /* synthetic */ float $scale;
        final /* synthetic */ PenPoint $start;
        final /* synthetic */ WorkbenchState $this_beginLessonOriginDrag;
        final /* synthetic */ PreviewViewportState $viewport;
        final /* synthetic */ float $zoom;
        private PenPoint point;

        C20751(PenPoint penPoint, float f, float f2, LessonPage lessonPage, MutableState<Offset> mutableState, WorkbenchState workbenchState, CreationMode creationMode, String str, PreviewViewportState previewViewportState, long j, PenPoint penPoint2) {
            this.$start = penPoint;
            this.$scale = f;
            this.$zoom = f2;
            this.$page = lessonPage;
            this.$preview = mutableState;
            this.$this_beginLessonOriginDrag = workbenchState;
            this.$mode = creationMode;
            this.$corner = str;
            this.$viewport = previewViewportState;
            this.$pan = j;
            this.$automatic = penPoint2;
            this.point = penPoint;
        }

        @Override // com.example.xie.workbench.lesson.LessonHandleDrag
        /* JADX INFO: renamed from: preview-k-4lQ0M */
        public void mo8669previewk4lQ0M(long delta) {
            PenPoint penPoint = new PenPoint(RangesKt.coerceIn(this.$start.getX() + (Float.intBitsToFloat((int) (delta >> 32)) / (this.$scale * this.$zoom)), 0.0f, this.$page.getWidth()), RangesKt.coerceIn(this.$start.getY() + (Float.intBitsToFloat((int) (delta & BodyPartID.bodyIdMax)) / (this.$scale * this.$zoom)), 0.0f, this.$page.getHeight()));
            this.point = penPoint;
            MutableState<Offset> mutableState = this.$preview;
            float x = (penPoint.getX() - this.$start.getX()) * this.$scale;
            mutableState.setValue(Offset.m5110boximpl(Offset.m5113constructorimpl((((long) Float.floatToRawIntBits((this.point.getY() - this.$start.getY()) * this.$scale)) & BodyPartID.bodyIdMax) | (Float.floatToRawIntBits(x) << 32))));
        }

        @Override // com.example.xie.workbench.lesson.LessonHandleDrag
        public void finish() {
            final EditorDraft editorDraft = (EditorDraft) MapsKt.getValue(this.$this_beginLessonOriginDrag.getDrafts(), this.$mode);
            if (this.$this_beginLessonOriginDrag.currentMode() == this.$mode && this.$this_beginLessonOriginDrag.getCanEditCoordinates() && this.$this_beginLessonOriginDrag.getSheet() == null && Intrinsics.areEqual(editorDraft.getLesson().page(editorDraft.getPage()), this.$page) && Intrinsics.areEqual(this.$this_beginLessonOriginDrag.getCoordinateConfig().getOrigin(), this.$corner) && this.$viewport.getZoom() == this.$zoom && Offset.m5118equalsimpl0(this.$viewport.m8621getPanF1C5BW0(), this.$pan) && !Intrinsics.areEqual(this.point, this.$start)) {
                final LessonOriginAdjustment lessonOriginAdjustment = Intrinsics.areEqual(this.point, this.$automatic) ? null : new LessonOriginAdjustment(this.$corner, new PenPoint(this.point.getX() - this.$automatic.getX(), this.point.getY() - this.$automatic.getY()));
                LessonDocumentKt.updateLesson(this.$this_beginLessonOriginDrag, new Function1() { // from class: com.example.xie.workbench.lesson.LessonOriginDragKt$beginLessonOriginDrag$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return LessonOriginDragKt.C20751.finish$lambda$1(editorDraft, lessonOriginAdjustment, (LessonDocument) obj);
                    }
                });
            }
        }

        static final LessonDocument finish$lambda$1(EditorDraft editorDraft, final LessonOriginAdjustment lessonOriginAdjustment, LessonDocument book) {
            Intrinsics.checkNotNullParameter(book, "book");
            return book.replacePage(editorDraft.getPage(), new Function1() { // from class: com.example.xie.workbench.lesson.LessonOriginDragKt$beginLessonOriginDrag$1$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return LessonOriginDragKt.C20751.finish$lambda$1$lambda$0(lessonOriginAdjustment, (LessonPage) obj);
                }
            });
        }

        static final LessonPage finish$lambda$1$lambda$0(LessonOriginAdjustment lessonOriginAdjustment, LessonPage it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return LessonPage.copy$default(it, null, null, 0.0f, 0.0f, null, 0.0f, null, false, lessonOriginAdjustment, 0, 767, null);
        }

        @Override // com.example.xie.workbench.lesson.LessonHandleDrag
        public void cancel() {
            this.$preview.setValue(Offset.m5110boximpl(Offset.INSTANCE.m5137getZeroF1C5BW0()));
        }
    }
}
