package com.example.xie.workbench.table;

import android.graphics.Path;
import android.graphics.PointF;
import com.tom_roush.pdfbox.contentstream.PDFGraphicsStreamEngine;
import com.tom_roush.pdfbox.contentstream.operator.OperatorName;
import com.tom_roush.pdfbox.cos.COSName;
import com.tom_roush.pdfbox.pdmodel.PDPage;
import com.tom_roush.pdfbox.pdmodel.common.PDPageLabelRange;
import com.tom_roush.pdfbox.pdmodel.graphics.image.PDImage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TablePdfImport.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m443d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\rH\u0002J\u0018\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0015H\u0016J\u0018\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0015H\u0016J\b\u0010\u0018\u001a\u00020\rH\u0016J\b\u0010\u0019\u001a\u00020\u0013H\u0016J(\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\rH\u0016J8\u0010\u001f\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u00152\u0006\u0010 \u001a\u00020\u00152\u0006\u0010!\u001a\u00020\u0015H\u0016J\u0010\u0010\"\u001a\u00020\u00132\u0006\u0010#\u001a\u00020$H\u0016J\b\u0010%\u001a\u00020\u0013H\u0016J\u0010\u0010&\u001a\u00020\u00132\u0006\u0010'\u001a\u00020(H\u0002J\b\u0010)\u001a\u00020\u0013H\u0016J\u0010\u0010*\u001a\u00020\u00132\u0006\u0010#\u001a\u00020$H\u0016J\u0010\u0010+\u001a\u00020\u00132\u0006\u0010#\u001a\u00020$H\u0016J\u0010\u0010,\u001a\u00020\u00132\u0006\u0010-\u001a\u00020.H\u0016J\u0010\u0010/\u001a\u00020\u00132\u0006\u00100\u001a\u000201H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR \u0010\u000b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\f0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00062"}, m444d2 = {"Lcom/example/xie/workbench/table/PdfRules;", "Lcom/tom_roush/pdfbox/contentstream/PDFGraphicsStreamEngine;", "page", "Lcom/tom_roush/pdfbox/pdmodel/PDPage;", "<init>", "(Lcom/tom_roush/pdfbox/pdmodel/PDPage;)V", "rules", "", "Lcom/example/xie/workbench/table/PdfRule;", "getRules", "()Ljava/util/List;", "path", "Lkotlin/Pair;", "Landroid/graphics/PointF;", "point", "first", "map", "p", "moveTo", "", "x", "", OperatorName.CURVE_TO_REPLICATE_FINAL_POINT, "lineTo", "getCurrentPoint", "closePath", "appendRectangle", PDPageLabelRange.STYLE_LETTERS_LOWER, OperatorName.CLOSE_FILL_NON_ZERO_AND_STROKE, OperatorName.CURVE_TO, OperatorName.SET_LINE_DASHPATTERN, "curveTo", "e", OperatorName.FILL_NON_ZERO, "clip", "windingRule", "Landroid/graphics/Path$FillType;", "endPath", "record", "fill", "", "strokePath", "fillPath", "fillAndStrokePath", "drawImage", "image", "Lcom/tom_roush/pdfbox/pdmodel/graphics/image/PDImage;", "shadingFill", "name", "Lcom/tom_roush/pdfbox/cos/COSName;", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
final class PdfRules extends PDFGraphicsStreamEngine {
    private PointF first;
    private final PDPage page;
    private final List<Pair<PointF, PointF>> path;
    private PointF point;
    private final List<PdfRule> rules;

    @Override // com.tom_roush.pdfbox.contentstream.PDFGraphicsStreamEngine
    public void clip(Path.FillType windingRule) {
        Intrinsics.checkNotNullParameter(windingRule, "windingRule");
    }

    @Override // com.tom_roush.pdfbox.contentstream.PDFGraphicsStreamEngine
    public void drawImage(PDImage image) {
        Intrinsics.checkNotNullParameter(image, "image");
    }

    @Override // com.tom_roush.pdfbox.contentstream.PDFGraphicsStreamEngine
    public void shadingFill(COSName name) {
        Intrinsics.checkNotNullParameter(name, "name");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PdfRules(PDPage page) {
        super(page);
        Intrinsics.checkNotNullParameter(page, "page");
        this.page = page;
        this.rules = new ArrayList();
        this.path = new ArrayList();
        this.point = new PointF();
        this.first = new PointF();
    }

    public final List<PdfRule> getRules() {
        return this.rules;
    }

    private final PointF map(PointF p) {
        float lowerLeftX = p.x - this.page.getCropBox().getLowerLeftX();
        float lowerLeftY = p.y - this.page.getCropBox().getLowerLeftY();
        int rotation = ((this.page.getRotation() % 360) + 360) % 360;
        if (rotation == 90) {
            return new PointF(lowerLeftY * 0.35277778f, lowerLeftX * 0.35277778f);
        }
        if (rotation == 180) {
            return new PointF((this.page.getCropBox().getWidth() - lowerLeftX) * 0.35277778f, lowerLeftY * 0.35277778f);
        }
        if (rotation == 270) {
            return new PointF((this.page.getCropBox().getHeight() - lowerLeftY) * 0.35277778f, (this.page.getCropBox().getWidth() - lowerLeftX) * 0.35277778f);
        }
        return new PointF(lowerLeftX * 0.35277778f, (this.page.getCropBox().getHeight() - lowerLeftY) * 0.35277778f);
    }

    @Override // com.tom_roush.pdfbox.contentstream.PDFGraphicsStreamEngine
    public void moveTo(float x, float y) {
        PointF pointF = new PointF(x, y);
        this.point = pointF;
        this.first = pointF;
    }

    @Override // com.tom_roush.pdfbox.contentstream.PDFGraphicsStreamEngine
    public void lineTo(float x, float y) {
        PointF pointF = new PointF(x, y);
        this.path.add(TuplesKt.m451to(map(this.point), map(pointF)));
        this.point = pointF;
    }

    @Override // com.tom_roush.pdfbox.contentstream.PDFGraphicsStreamEngine
    /* JADX INFO: renamed from: getCurrentPoint, reason: from getter */
    public PointF getPoint() {
        return this.point;
    }

    @Override // com.tom_roush.pdfbox.contentstream.PDFGraphicsStreamEngine
    public void closePath() {
        lineTo(this.first.x, this.first.y);
    }

    @Override // com.tom_roush.pdfbox.contentstream.PDFGraphicsStreamEngine
    public void appendRectangle(PointF a, PointF b, PointF c, PointF d) {
        Intrinsics.checkNotNullParameter(a, "a");
        Intrinsics.checkNotNullParameter(b, "b");
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(d, "d");
        moveTo(a.x, a.y);
        lineTo(b.x, b.y);
        lineTo(c.x, c.y);
        lineTo(d.x, d.y);
        closePath();
    }

    @Override // com.tom_roush.pdfbox.contentstream.PDFGraphicsStreamEngine
    public void curveTo(float a, float b, float c, float d, float e, float f) {
        this.point = new PointF(e, f);
    }

    @Override // com.tom_roush.pdfbox.contentstream.PDFGraphicsStreamEngine
    public void endPath() {
        this.path.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void record(boolean fill) {
        if (!fill || this.path.isEmpty()) {
            Iterator<T> it = this.path.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                PointF pointF = (PointF) pair.component1();
                PointF pointF2 = (PointF) pair.component2();
                if (Math.abs(pointF.y - pointF2.y) <= 0.2f && Math.abs(pointF.x - pointF2.x) >= 3.0f) {
                    this.rules.add(new PdfRule(true, (pointF.y + pointF2.y) / 2.0f, Math.min(pointF.x, pointF2.x), Math.max(pointF.x, pointF2.x)));
                } else if (Math.abs(pointF.x - pointF2.x) <= 0.2f && Math.abs(pointF.y - pointF2.y) >= 3.0f) {
                    this.rules.add(new PdfRule(false, (pointF.x + pointF2.x) / 2.0f, Math.min(pointF.y, pointF2.y), Math.max(pointF.y, pointF2.y)));
                }
            }
        } else {
            List<Pair<PointF, PointF>> list = this.path;
            ArrayList arrayList = new ArrayList();
            Iterator<T> it2 = list.iterator();
            while (it2.hasNext()) {
                Pair pair2 = (Pair) it2.next();
                CollectionsKt.addAll(arrayList, CollectionsKt.listOf((Object[]) new PointF[]{pair2.getFirst(), pair2.getSecond()}));
            }
            ArrayList arrayList2 = arrayList;
            Iterator it3 = arrayList2.iterator();
            if (!it3.hasNext()) {
                throw new NoSuchElementException();
            }
            float fMin = ((PointF) it3.next()).x;
            while (it3.hasNext()) {
                fMin = Math.min(fMin, ((PointF) it3.next()).x);
            }
            Iterator it4 = arrayList2.iterator();
            if (!it4.hasNext()) {
                throw new NoSuchElementException();
            }
            float fMin2 = ((PointF) it4.next()).y;
            while (it4.hasNext()) {
                fMin2 = Math.min(fMin2, ((PointF) it4.next()).y);
            }
            Iterator it5 = arrayList2.iterator();
            if (!it5.hasNext()) {
                throw new NoSuchElementException();
            }
            float fMax = ((PointF) it5.next()).x;
            while (it5.hasNext()) {
                fMax = Math.max(fMax, ((PointF) it5.next()).x);
            }
            float f = fMax - fMin;
            Iterator it6 = arrayList2.iterator();
            if (!it6.hasNext()) {
                throw new NoSuchElementException();
            }
            float fMax2 = ((PointF) it6.next()).y;
            while (it6.hasNext()) {
                fMax2 = Math.max(fMax2, ((PointF) it6.next()).y);
            }
            float f2 = fMax2 - fMin2;
            if (f2 <= 1.0f && f >= 3.0f) {
                this.rules.add(new PdfRule(true, fMin2 + (f2 / 2.0f), fMin, f + fMin));
            } else if (f <= 1.0f && f2 >= 3.0f) {
                this.rules.add(new PdfRule(false, fMin + (f / 2.0f), fMin2, f2 + fMin2));
            }
        }
        if (this.rules.size() > 100000) {
            throw new IllegalArgumentException("PDF线条过多".toString());
        }
        this.path.clear();
    }

    @Override // com.tom_roush.pdfbox.contentstream.PDFGraphicsStreamEngine
    public void strokePath() {
        record(false);
    }

    @Override // com.tom_roush.pdfbox.contentstream.PDFGraphicsStreamEngine
    public void fillPath(Path.FillType windingRule) {
        Intrinsics.checkNotNullParameter(windingRule, "windingRule");
        record(true);
    }

    @Override // com.tom_roush.pdfbox.contentstream.PDFGraphicsStreamEngine
    public void fillAndStrokePath(Path.FillType windingRule) {
        Intrinsics.checkNotNullParameter(windingRule, "windingRule");
        record(false);
    }
}
