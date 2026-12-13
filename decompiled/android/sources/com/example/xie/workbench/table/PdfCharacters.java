package com.example.xie.workbench.table;

import com.tom_roush.pdfbox.contentstream.operator.color.SetNonStrokingColor;
import com.tom_roush.pdfbox.contentstream.operator.color.SetNonStrokingColorN;
import com.tom_roush.pdfbox.contentstream.operator.color.SetNonStrokingColorSpace;
import com.tom_roush.pdfbox.contentstream.operator.color.SetNonStrokingDeviceCMYKColor;
import com.tom_roush.pdfbox.contentstream.operator.color.SetNonStrokingDeviceGrayColor;
import com.tom_roush.pdfbox.contentstream.operator.color.SetNonStrokingDeviceRGBColor;
import com.tom_roush.pdfbox.contentstream.operator.color.SetStrokingColor;
import com.tom_roush.pdfbox.contentstream.operator.color.SetStrokingColorN;
import com.tom_roush.pdfbox.contentstream.operator.color.SetStrokingColorSpace;
import com.tom_roush.pdfbox.contentstream.operator.color.SetStrokingDeviceCMYKColor;
import com.tom_roush.pdfbox.contentstream.operator.color.SetStrokingDeviceGrayColor;
import com.tom_roush.pdfbox.contentstream.operator.color.SetStrokingDeviceRGBColor;
import com.tom_roush.pdfbox.pdmodel.graphics.color.PDColor;
import com.tom_roush.pdfbox.pdmodel.graphics.state.RenderingMode;
import com.tom_roush.pdfbox.text.PDFTextStripper;
import com.tom_roush.pdfbox.text.TextPosition;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TablePdfImport.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m443d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0014R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000f"}, m444d2 = {"Lcom/example/xie/workbench/table/PdfCharacters;", "Lcom/tom_roush/pdfbox/text/PDFTextStripper;", "page", "", "<init>", "(I)V", "characters", "", "Lcom/example/xie/workbench/table/PdfCharacter;", "getCharacters", "()Ljava/util/List;", "processTextPosition", "", "p", "Lcom/tom_roush/pdfbox/text/TextPosition;", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
final class PdfCharacters extends PDFTextStripper {
    private final List<PdfCharacter> characters = new ArrayList();

    public PdfCharacters(int i) {
        setStartPage(i);
        setEndPage(i);
        setSortByPosition(true);
        addOperator(new SetNonStrokingColorSpace());
        addOperator(new SetNonStrokingColor());
        addOperator(new SetNonStrokingColorN());
        addOperator(new SetNonStrokingDeviceRGBColor());
        addOperator(new SetNonStrokingDeviceCMYKColor());
        addOperator(new SetNonStrokingDeviceGrayColor());
        addOperator(new SetStrokingColorSpace());
        addOperator(new SetStrokingColor());
        addOperator(new SetStrokingColorN());
        addOperator(new SetStrokingDeviceRGBColor());
        addOperator(new SetStrokingDeviceCMYKColor());
        addOperator(new SetStrokingDeviceGrayColor());
    }

    public final List<PdfCharacter> getCharacters() {
        return this.characters;
    }

    @Override // com.tom_roush.pdfbox.text.PDFTextStripper, com.tom_roush.pdfbox.text.LegacyPDFStreamEngine
    protected void processTextPosition(TextPosition p) {
        Object objM8696constructorimpl;
        Intrinsics.checkNotNullParameter(p, "p");
        RenderingMode renderingMode = getGraphicsState().getTextState().getRenderingMode();
        PDColor nonStrokingColor = (!renderingMode.isStroke() || renderingMode.isFill()) ? getGraphicsState().getNonStrokingColor() : getGraphicsState().getStrokingColor();
        try {
            Result.Companion companion = Result.INSTANCE;
            PdfCharacters pdfCharacters = this;
            objM8696constructorimpl = Result.m8696constructorimpl(Integer.valueOf(nonStrokingColor.toRGB()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM8696constructorimpl = Result.m8696constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m8702isFailureimpl(objM8696constructorimpl)) {
            objM8696constructorimpl = 0;
        }
        int iIntValue = ((Number) objM8696constructorimpl).intValue();
        String unicode = p.getUnicode();
        Intrinsics.checkNotNullExpressionValue(unicode, "getUnicode(...)");
        if (unicode.length() > 0) {
            List<PdfCharacter> list = this.characters;
            String unicode2 = p.getUnicode();
            Intrinsics.checkNotNullExpressionValue(unicode2, "getUnicode(...)");
            list.add(new PdfCharacter(unicode2, p.getX() * 0.35277778f, p.getY() * 0.35277778f, p.getWidth() * 0.35277778f, p.getHeight() * 0.35277778f, iIntValue, p.getXDirAdj() * 0.35277778f, p.getYDirAdj() * 0.35277778f, p.getWidthDirAdj() * 0.35277778f));
        }
        super.processTextPosition(p);
    }
}
