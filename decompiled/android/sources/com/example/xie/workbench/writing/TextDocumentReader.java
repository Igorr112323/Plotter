package com.example.xie.workbench.writing;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.nio.charset.CodingErrorAction;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.p010io.CloseableKt;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;
import org.bouncycastle.asn1.BERTags;
import org.bouncycastle.i18n.TextBundle;
import org.opencv.videoio.Videoio;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.xml.sax.EntityResolver;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;

/* JADX INFO: compiled from: TextDocumentReader.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bJ\u001a\u0010\f\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000fJ\u000e\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0007J\u0010\u0010\u0012\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0002J(\u0010\u0013\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0002J\u0010\u0010\u0017\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0018"}, m444d2 = {"Lcom/example/xie/workbench/writing/TextDocumentReader;", "", "<init>", "()V", "MAX_BYTES", "", "read", "", "bytes", "", "formula", "", "readResult", "Lcom/example/xie/workbench/writing/TextImportResult;", "kind", "Lcom/example/xie/workbench/writing/FormulaImportKind;", "normalizeFormula", TextBundle.TEXT_ENTRY, "decodeText", "docx", "reviews", "", "Lcom/example/xie/workbench/writing/FormulaReview;", "doc", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final class TextDocumentReader {
    public static final int $stable = 0;
    public static final TextDocumentReader INSTANCE = new TextDocumentReader();
    public static final int MAX_BYTES = 20971520;

    private TextDocumentReader() {
    }

    public static /* synthetic */ String read$default(TextDocumentReader textDocumentReader, byte[] bArr, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return textDocumentReader.read(bArr, z);
    }

    public final String read(byte[] bytes, boolean formula) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        return readResult(bytes, formula ? FormulaImportKind.MATH : null).getText();
    }

    public static /* synthetic */ TextImportResult readResult$default(TextDocumentReader textDocumentReader, byte[] bArr, FormulaImportKind formulaImportKind, int i, Object obj) {
        if ((i & 2) != 0) {
            formulaImportKind = null;
        }
        return textDocumentReader.readResult(bArr, formulaImportKind);
    }

    public final TextImportResult readResult(byte[] bytes, FormulaImportKind kind) throws ParserConfigurationException, IOException {
        String strDoc;
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        if (bytes.length > 20971520) {
            throw new IllegalArgumentException("文件不能超过20MB".toString());
        }
        ArrayList arrayList = new ArrayList();
        if (Intrinsics.areEqual(ArraysKt.take(bytes, 2), CollectionsKt.listOf((Object[]) new Byte[]{(byte) 80, (byte) 75}))) {
            strDoc = docx(bytes, kind, arrayList);
        } else {
            List<Byte> listTake = ArraysKt.take(bytes, 8);
            List listListOf = CollectionsKt.listOf((Object[]) new Integer[]{208, 207, 17, Integer.valueOf(BERTags.FLAGS), 161, 177, 26, 225});
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listListOf, 10));
            Iterator it = listListOf.iterator();
            while (it.hasNext()) {
                arrayList2.add(Byte.valueOf((byte) ((Number) it.next()).intValue()));
            }
            strDoc = Intrinsics.areEqual(listTake, arrayList2) ? doc(bytes) : decodeText(bytes);
        }
        String strReplace$default = StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(strDoc, "\r\n", "\n", false, 4, (Object) null), '\r', '\n', false, 4, (Object) null), (char) 7, '\t', false, 4, (Object) null);
        StringBuilder sb = new StringBuilder();
        int length = strReplace$default.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = strReplace$default.charAt(i);
            if (cCharAt == '\n' || cCharAt == '\t' || !Character.isISOControl(cCharAt)) {
                sb.append(cCharAt);
            }
        }
        String string = sb.toString();
        if (string.length() > 20000) {
            throw new IllegalArgumentException("内容超过20000字，请拆分导入".toString());
        }
        if (StringsKt.isBlank(string)) {
            throw new IllegalArgumentException("没有可导入的文字".toString());
        }
        if (kind != null) {
            string = FormulaImport.INSTANCE.normalize(string, kind);
        }
        if (string.length() > 20000) {
            throw new IllegalArgumentException("内容超过20000字，请拆分导入".toString());
        }
        return new TextImportResult(string, arrayList);
    }

    public final String normalizeFormula(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        return FormulaImport.INSTANCE.normalize(text, FormulaImportKind.MATH);
    }

    private static final boolean decodeText$starts(byte[] bArr, int... iArr) {
        if (bArr.length < iArr.length) {
            return false;
        }
        Iterable indices = ArraysKt.getIndices(iArr);
        if ((indices instanceof Collection) && ((Collection) indices).isEmpty()) {
            return true;
        }
        Iterator it = indices.iterator();
        while (it.hasNext()) {
            int iNextInt = ((IntIterator) it).nextInt();
            if ((bArr[iNextInt] & 255) != iArr[iNextInt]) {
                return false;
            }
        }
        return true;
    }

    private final String decodeText(byte[] bytes) {
        Object objM8696constructorimpl;
        int i;
        int i2 = 0;
        if (decodeText$starts(bytes, 255, 254, 0, 0)) {
            byte[] bArrCopyOfRange = ArraysKt.copyOfRange(bytes, 4, bytes.length);
            Charset charsetForName = Charset.forName("UTF-32LE");
            Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(...)");
            return new String(bArrCopyOfRange, charsetForName);
        }
        if (decodeText$starts(bytes, 0, 0, 254, 255)) {
            byte[] bArrCopyOfRange2 = ArraysKt.copyOfRange(bytes, 4, bytes.length);
            Charset charsetForName2 = Charset.forName("UTF-32BE");
            Intrinsics.checkNotNullExpressionValue(charsetForName2, "forName(...)");
            return new String(bArrCopyOfRange2, charsetForName2);
        }
        if (decodeText$starts(bytes, 255, 254)) {
            return new String(ArraysKt.copyOfRange(bytes, 2, bytes.length), Charsets.UTF_16LE);
        }
        if (decodeText$starts(bytes, 254, 255)) {
            return new String(ArraysKt.copyOfRange(bytes, 2, bytes.length), Charsets.UTF_16BE);
        }
        if (bytes.length >= 4 && bytes.length % 2 == 0) {
            int length = bytes.length / 2;
            Iterable iterableUntil = RangesKt.until(0, length);
            if ((iterableUntil instanceof Collection) && ((Collection) iterableUntil).isEmpty()) {
                i = 0;
            } else {
                Iterator it = iterableUntil.iterator();
                i = 0;
                while (it.hasNext()) {
                    if (bytes[((IntIterator) it).nextInt() * 2] == 0 && (i = i + 1) < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
            }
            Iterable iterableUntil2 = RangesKt.until(0, length);
            if (!(iterableUntil2 instanceof Collection) || !((Collection) iterableUntil2).isEmpty()) {
                Iterator it2 = iterableUntil2.iterator();
                while (it2.hasNext()) {
                    if (bytes[(((IntIterator) it2).nextInt() * 2) + 1] == 0 && (i2 = i2 + 1) < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
            }
            if (i2 * 4 >= length && i == 0) {
                return new String(bytes, Charsets.UTF_16LE);
            }
            if (i * 4 >= length && i2 == 0) {
                return new String(bytes, Charsets.UTF_16BE);
            }
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            TextDocumentReader textDocumentReader = this;
            objM8696constructorimpl = Result.m8696constructorimpl(Charsets.UTF_8.newDecoder().onMalformedInput(CodingErrorAction.REPORT).decode(ByteBuffer.wrap(bytes)).toString());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM8696constructorimpl = Result.m8696constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m8699exceptionOrNullimpl(objM8696constructorimpl) != null) {
            Charset charsetForName3 = Charset.forName("GB18030");
            Intrinsics.checkNotNullExpressionValue(charsetForName3, "forName(...)");
            objM8696constructorimpl = new String(bytes, charsetForName3);
        }
        Intrinsics.checkNotNullExpressionValue(objM8696constructorimpl, "getOrElse(...)");
        return StringsKt.removePrefix((String) objM8696constructorimpl, (CharSequence) "\ufeff");
    }

    private final String docx(byte[] bytes, FormulaImportKind kind, List<FormulaReview> reviews) throws ParserConfigurationException, IOException {
        int length;
        byte[] bArrBoundedBytes;
        ZipInputStream zipInputStream = new ZipInputStream(new ByteArrayInputStream(bytes));
        try {
            ZipInputStream zipInputStream2 = zipInputStream;
            ZipEntry nextEntry = zipInputStream2.getNextEntry();
            while (true) {
                if (nextEntry == null) {
                    length = 0;
                    bArrBoundedBytes = null;
                    break;
                }
                if (Intrinsics.areEqual(nextEntry.getName(), "word/document.xml")) {
                    bArrBoundedBytes = TextImportActionsKt.boundedBytes(zipInputStream2);
                    Intrinsics.checkNotNull(bArrBoundedBytes);
                    length = bArrBoundedBytes.length;
                    break;
                }
                nextEntry = zipInputStream2.getNextEntry();
            }
            if (length > 20971520) {
                throw new IllegalArgumentException("Word文档过大".toString());
            }
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(zipInputStream, null);
            if (bArrBoundedBytes == null) {
                throw new IllegalStateException("不是可读取的Word文档".toString());
            }
            ArrayList arrayList = new ArrayList();
            for (byte b : bArrBoundedBytes) {
                if (b != 0) {
                    arrayList.add(Byte.valueOf(b));
                }
            }
            if (StringsKt.contains((CharSequence) new String(CollectionsKt.toByteArray(arrayList), Charsets.ISO_8859_1), (CharSequence) "<!DOCTYPE", true)) {
                throw new IllegalArgumentException("Word文档不能包含外部实体".toString());
            }
            DocumentBuilderFactory documentBuilderFactoryNewInstance = DocumentBuilderFactory.newInstance();
            documentBuilderFactoryNewInstance.setNamespaceAware(true);
            documentBuilderFactoryNewInstance.setExpandEntityReferences(false);
            DocumentBuilder documentBuilderNewDocumentBuilder = documentBuilderFactoryNewInstance.newDocumentBuilder();
            documentBuilderNewDocumentBuilder.setEntityResolver(new EntityResolver() { // from class: com.example.xie.workbench.writing.TextDocumentReader$$ExternalSyntheticLambda0
                @Override // org.xml.sax.EntityResolver
                public final InputSource resolveEntity(String str, String str2) {
                    return TextDocumentReader.docx$lambda$17$lambda$16(str, str2);
                }
            });
            Element documentElement = documentBuilderNewDocumentBuilder.parse(new ByteArrayInputStream(bArrBoundedBytes)).getDocumentElement();
            Intrinsics.checkNotNullExpressionValue(documentElement, "getDocumentElement(...)");
            return StringsKt.trimEnd(docx$render$default(kind, reviews, documentElement, 0, 8, null), '\n');
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(zipInputStream, th);
                throw th2;
            }
        }
    }

    static final InputSource docx$lambda$17$lambda$16(String str, String str2) throws SAXException {
        throw new SAXException("不支持外部实体");
    }

    private static final List<Element> docx$children(Node node) {
        IntRange intRangeUntil = RangesKt.until(0, node.getChildNodes().getLength());
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil, 10));
        Iterator<Integer> it = intRangeUntil.iterator();
        while (it.hasNext()) {
            arrayList.add(node.getChildNodes().item(((IntIterator) it).nextInt()));
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (obj instanceof Element) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }

    static /* synthetic */ String docx$render$default(FormulaImportKind formulaImportKind, List list, Node node, int i, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            i = 0;
        }
        return docx$render(formulaImportKind, list, node, i);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:151:0x0412 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:152:0x0413  */
    /* JADX WARN: Code duplicated, block: B:207:0x01cb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:61:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:67:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:69:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:73:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:75:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:76:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:79:0x0212  */
    /* JADX WARN: Code duplicated, block: B:80:0x0214  */
    /* JADX WARN: Code duplicated, block: B:82:0x0217  */
    /* JADX WARN: Code duplicated, block: B:83:0x021a  */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r7v30 java.lang.Object, still in use, count: 2, list:
          (r7v30 java.lang.Object) from 0x01a1: PHI (r7 I:??) = (r7v13 java.lang.Object), (r7v30 java.lang.Object) binds: [B:55:0x01a0, B:205:0x01a1] A[DONT_GENERATE, DONT_INLINE]
          (r7v30 java.lang.Object) from 0x0191: CHECK_CAST (org.w3c.dom.Element) (r7v30 java.lang.Object)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    private static final java.lang.String docx$render(final com.example.xie.workbench.writing.FormulaImportKind r22, final java.util.List<com.example.xie.workbench.writing.FormulaReview> r23, org.w3c.dom.Node r24, final int r25) {
        /*
            Method dump skipped, instruction units count: 1302
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.writing.TextDocumentReader.docx$render(com.example.xie.workbench.writing.FormulaImportKind, java.util.List, org.w3c.dom.Node, int):java.lang.String");
    }

    private static final String docx$render$child(List<? extends Element> list, int i, FormulaImportKind formulaImportKind, List<FormulaReview> list2, String str) {
        Object next;
        String strDocx$render;
        Iterator<T> it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((Element) next).getLocalName(), str));
        Element element = (Element) next;
        return (element == null || (strDocx$render = docx$render(formulaImportKind, list2, element, i + 1)) == null) ? "" : strDocx$render;
    }

    private static final String docx$render$all(List<? extends Element> list, final int i, final FormulaImportKind formulaImportKind, final List<FormulaReview> list2) {
        return CollectionsKt.joinToString$default(list, "", null, null, 0, null, new Function1() { // from class: com.example.xie.workbench.writing.TextDocumentReader$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TextDocumentReader.docx$render$all$lambda$22(i, formulaImportKind, list2, (Element) obj);
            }
        }, 30, null);
    }

    static final CharSequence docx$render$all$lambda$22(int i, FormulaImportKind formulaImportKind, List list, Element it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return docx$render(formulaImportKind, list, it, i + 1);
    }

    static final CharSequence docx$render$lambda$28(final int i, final FormulaImportKind formulaImportKind, final List list, Element row) {
        Intrinsics.checkNotNullParameter(row, "row");
        List<Element> listDocx$children = docx$children(row);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listDocx$children) {
            if (Intrinsics.areEqual(((Element) obj).getLocalName(), "e")) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt.joinToString$default(arrayList, ", ", null, null, 0, null, new Function1() { // from class: com.example.xie.workbench.writing.TextDocumentReader$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return TextDocumentReader.docx$render$lambda$28$lambda$27(i, formulaImportKind, list, (Element) obj2);
            }
        }, 30, null);
    }

    static final CharSequence docx$render$lambda$28$lambda$27(int i, FormulaImportKind formulaImportKind, List list, Element it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return docx$render(formulaImportKind, list, it, i + 1);
    }

    private static final String docx$render$delimiter(List<? extends Element> list, Node node, String str, String str2) {
        Object obj;
        Object next;
        String attributeNS;
        Iterator<T> it = list.iterator();
        do {
            obj = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((Element) next).getLocalName(), "dPr"));
        Element element = (Element) next;
        if (element != null) {
            for (Object obj2 : docx$children(element)) {
                if (Intrinsics.areEqual(((Element) obj2).getLocalName(), str)) {
                    obj = obj2;
                    break;
                }
            }
            Element element2 = (Element) obj;
            if (element2 != null && (attributeNS = element2.getAttributeNS(node.getNamespaceURI(), "val")) != null) {
                return attributeNS;
            }
        }
        return str2;
    }

    static final CharSequence docx$render$lambda$40(int i, FormulaImportKind formulaImportKind, List list, Element it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return docx$render(formulaImportKind, list, it, i + 1);
    }

    private static final int doc$i(byte[] bArr, int i) {
        if (i < 0 || i + 4 > bArr.length) {
            throw new IllegalArgumentException("Word文件不完整".toString());
        }
        return ByteBuffer.wrap(bArr, i, 4).order(ByteOrder.LITTLE_ENDIAN).getInt();
    }

    private static final int doc$u(byte[] bArr, int i) {
        return doc$i(bArr, i) & 65535;
    }

    private final String doc(byte[] bytes) {
        Charset charsetForName;
        int iDoc$u = 1 << doc$u(bytes, 30);
        int i = 2;
        if (!CollectionsKt.listOf((Object[]) new Integer[]{512, 4096}).contains(Integer.valueOf(iDoc$u))) {
            throw new IllegalArgumentException("Word扇区无效".toString());
        }
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < 109; i2++) {
            int iDoc$i = doc$i(bytes, (i2 * 4) + 76);
            if (iDoc$i >= 0) {
                arrayList.add(Integer.valueOf(iDoc$i));
            }
        }
        int iDoc$i2 = doc$i(bytes, 68);
        int iCoerceIn = RangesKt.coerceIn(doc$i(bytes, 72), 0, 10000);
        for (int i3 = 0; i3 < iCoerceIn; i3++) {
            if (iDoc$i2 >= 0) {
                byte[] bArrDoc$block = doc$block(iDoc$u, bytes, iDoc$i2);
                int i4 = (iDoc$u / 4) - 1;
                for (int i5 = 0; i5 < i4; i5++) {
                    int iDoc$i3 = doc$i(bArrDoc$block, i5 * 4);
                    if (iDoc$i3 >= 0) {
                        arrayList.add(Integer.valueOf(iDoc$i3));
                    }
                }
                iDoc$i2 = doc$i(bArrDoc$block, iDoc$u - 4);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            byte[] bArrDoc$block2 = doc$block(iDoc$u, bytes, ((Number) it.next()).intValue());
            IntRange intRangeUntil = RangesKt.until(0, iDoc$u / 4);
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil, 10));
            Iterator<Integer> it2 = intRangeUntil.iterator();
            while (it2.hasNext()) {
                arrayList3.add(Integer.valueOf(doc$i(bArrDoc$block2, ((IntIterator) it2).nextInt() * 4)));
            }
            CollectionsKt.addAll(arrayList2, arrayList3);
        }
        ArrayList arrayList4 = arrayList2;
        byte[] bArrDoc$chain = doc$chain(doc$i(bytes, 48), arrayList4, new TextDocumentReader$doc$dir$1(iDoc$u, bytes));
        IntRange intRangeUntil2 = RangesKt.until(0, bArrDoc$chain.length / 128);
        ArrayList arrayList5 = new ArrayList();
        Iterator<Integer> it3 = intRangeUntil2.iterator();
        while (it3.hasNext()) {
            int iNextInt = ((IntIterator) it3).nextInt() * 128;
            int iDoc$u2 = doc$u(bArrDoc$chain, iNextInt + 64);
            Entry entry = (i > iDoc$u2 || iDoc$u2 >= 65) ? null : new Entry(new String(ArraysKt.copyOfRange(bArrDoc$chain, iNextInt, (iDoc$u2 + iNextInt) - i), Charsets.UTF_16LE), doc$i(bArrDoc$chain, iNextInt + 116), doc$i(bArrDoc$chain, iNextInt + 120));
            if (entry != null) {
                arrayList5.add(entry);
            }
            i = 2;
        }
        ArrayList arrayList6 = arrayList5;
        Entry entry2 = (Entry) CollectionsKt.firstOrNull((List) arrayList6);
        if (entry2 == null) {
            throw new IllegalStateException("Word目录为空".toString());
        }
        byte[] bArrDoc$chain2 = doc$chain(entry2.getStart(), arrayList4, new TextDocumentReader$doc$miniStream$1(iDoc$u, bytes));
        byte[] bArrDoc$chain3 = doc$i(bytes, 60) >= 0 ? doc$chain(doc$i(bytes, 60), arrayList4, new TextDocumentReader$doc$miniFatData$1(iDoc$u, bytes)) : new byte[0];
        IntRange intRangeUntil3 = RangesKt.until(0, bArrDoc$chain3.length / 4);
        ArrayList arrayList7 = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil3, 10));
        Iterator<Integer> it4 = intRangeUntil3.iterator();
        while (it4.hasNext()) {
            arrayList7.add(Integer.valueOf(doc$i(bArrDoc$chain3, ((IntIterator) it4).nextInt() * 4)));
        }
        ArrayList arrayList8 = arrayList7;
        byte[] bArrDoc$stream = doc$stream(arrayList6, bytes, arrayList8, arrayList4, bArrDoc$chain2, iDoc$u, "WordDocument");
        if (doc$u(bArrDoc$stream, 0) != 42476 || (doc$u(bArrDoc$stream, 10) & 256) != 0) {
            throw new IllegalArgumentException("不支持此Word文件或文档已加密".toString());
        }
        byte[] bArrDoc$stream2 = doc$stream(arrayList6, bytes, arrayList8, arrayList4, bArrDoc$chain2, iDoc$u, (doc$u(bArrDoc$stream, 10) & 512) != 0 ? "1Table" : "0Table");
        int iDoc$i4 = doc$i(bArrDoc$stream, 76);
        int iDoc$i5 = doc$i(bArrDoc$stream, Videoio.CAP_PROP_XI_AG_MAX_LIMIT);
        int iDoc$i6 = doc$i(bArrDoc$stream, Videoio.CAP_PROP_XI_EXPOSURE_BURST_COUNT) + iDoc$i5;
        if (iDoc$i5 < 0 || iDoc$i6 > bArrDoc$stream2.length || iDoc$i6 <= iDoc$i5) {
            throw new IllegalArgumentException("Word文本表无效".toString());
        }
        while (iDoc$i5 < iDoc$i6 && bArrDoc$stream2[iDoc$i5] == 1) {
            iDoc$i5 += doc$u(bArrDoc$stream2, iDoc$i5 + 1) + 3;
        }
        int i6 = iDoc$i5 + 5;
        if (i6 > iDoc$i6 || bArrDoc$stream2[iDoc$i5] != 2) {
            throw new IllegalArgumentException("Word文本表缺失".toString());
        }
        int iDoc$i7 = doc$i(bArrDoc$stream2, iDoc$i5 + 1);
        int i7 = (iDoc$i7 - 4) / 12;
        if (i7 < 0 || i7 >= 20001 || iDoc$i7 + i6 > iDoc$i6) {
            throw new IllegalArgumentException("Word片段表无效".toString());
        }
        StringBuilder sb = new StringBuilder();
        int i8 = 0;
        while (i8 < i7) {
            int iDoc$i8 = doc$i(bArrDoc$stream2, (i8 * 4) + i6);
            int i9 = i8 + 1;
            int iMin = Math.min(doc$i(bArrDoc$stream2, (i9 * 4) + i6), iDoc$i4);
            if (iMin > iDoc$i8) {
                int iDoc$i9 = doc$i(bArrDoc$stream2, ((i7 + 1) * 4) + i6 + (i8 * 8) + 2);
                boolean z = (1073741824 & iDoc$i9) != 0;
                int i10 = (iDoc$i9 & LockFreeTaskQueueCore.MAX_CAPACITY_MASK) / (z ? 2 : 1);
                int i11 = (iMin - iDoc$i8) * (z ? 1 : 2);
                if (i10 < 0 || i10 + i11 > bArrDoc$stream.length) {
                    throw new IllegalArgumentException("Word文本片段无效".toString());
                }
                byte[] bArrCopyOfRange = ArraysKt.copyOfRange(bArrDoc$stream, i10, i11 + i10);
                if (z) {
                    charsetForName = Charset.forName("windows-1252");
                    Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(...)");
                } else {
                    charsetForName = Charsets.UTF_16LE;
                }
                sb.append(new String(bArrCopyOfRange, charsetForName));
            }
            i8 = i9;
        }
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final byte[] doc$block(int i, byte[] bArr, int i2) {
        if (i2 < 0 || (((long) i2) + 2) * ((long) i) > bArr.length) {
            throw new IllegalArgumentException("Word数据链无效".toString());
        }
        return ArraysKt.copyOfRange(bArr, (i2 + 1) * i, (i2 + 2) * i);
    }

    private static final byte[] doc$chain(int i, List<Integer> list, Function1<? super Integer, byte[]> function1) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        while (i >= 0) {
            if (i >= list.size() || !linkedHashSet.add(Integer.valueOf(i)) || byteArrayOutputStream.size() >= 20971520) {
                throw new IllegalArgumentException("Word数据链损坏".toString());
            }
            byteArrayOutputStream.write(function1.invoke(Integer.valueOf(i)));
            i = list.get(i).intValue();
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
        return byteArray;
    }

    /* JADX INFO: compiled from: TextDocumentReader.kt */
    @Metadata(m443d1 = {"\u0000!\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004*\u0001\u0000\b\u008a\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J,\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0002\u0010\u0012J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0018"}, m444d2 = {"com/example/xie/workbench/writing/TextDocumentReader$doc$Entry", "", "name", "", "start", "", "size", "<init>", "(Ljava/lang/String;II)V", "getName", "()Ljava/lang/String;", "getStart", "()I", "getSize", "component1", "component2", "component3", "copy", "(Ljava/lang/String;II)Lcom/example/xie/workbench/writing/TextDocumentReader$doc$Entry;", "equals", "", "other", "hashCode", "toString", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    public static final /* data */ class Entry {
        private final String name;
        private final int size;
        private final int start;

        public static /* synthetic */ Entry copy$default(Entry entry, String str, int i, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                str = entry.name;
            }
            if ((i3 & 2) != 0) {
                i = entry.start;
            }
            if ((i3 & 4) != 0) {
                i2 = entry.size;
            }
            return entry.copy(str, i, i2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getStart() {
            return this.start;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getSize() {
            return this.size;
        }

        public final Entry copy(String name, int start, int size) {
            Intrinsics.checkNotNullParameter(name, "name");
            return new Entry(name, start, size);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Entry)) {
                return false;
            }
            Entry entry = (Entry) other;
            return Intrinsics.areEqual(this.name, entry.name) && this.start == entry.start && this.size == entry.size;
        }

        public int hashCode() {
            return (((this.name.hashCode() * 31) + Integer.hashCode(this.start)) * 31) + Integer.hashCode(this.size);
        }

        public String toString() {
            return "Entry(name=" + this.name + ", start=" + this.start + ", size=" + this.size + ")";
        }

        public Entry(String name, int i, int i2) {
            Intrinsics.checkNotNullParameter(name, "name");
            this.name = name;
            this.start = i;
            this.size = i2;
        }

        public final String getName() {
            return this.name;
        }

        public final int getSize() {
            return this.size;
        }

        public final int getStart() {
            return this.start;
        }
    }

    private static final byte[] doc$stream(List<Entry> list, byte[] bArr, List<Integer> list2, List<Integer> list3, final byte[] bArr2, int i, String str) {
        Object next;
        Iterator<T> it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((Entry) next).getName(), str));
        Entry entry = (Entry) next;
        if (entry == null) {
            throw new IllegalStateException(("Word缺少 " + str).toString());
        }
        int size = entry.getSize();
        if (size < 0 || size >= 20971521) {
            throw new IllegalArgumentException("Word内容过大".toString());
        }
        byte[] bArrCopyOf = Arrays.copyOf(entry.getSize() < doc$i(bArr, 56) ? doc$chain(entry.getStart(), list2, new Function1() { // from class: com.example.xie.workbench.writing.TextDocumentReader$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TextDocumentReader.doc$stream$lambda$55(bArr2, ((Integer) obj).intValue());
            }
        }) : doc$chain(entry.getStart(), list3, new TextDocumentReader$doc$stream$3(i, bArr)), entry.getSize());
        Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
        return bArrCopyOf;
    }

    static final byte[] doc$stream$lambda$55(byte[] bArr, int i) {
        if (i < 0 || (i + 1) * 64 > bArr.length) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        return ArraysKt.copyOfRange(bArr, i * 64, (i + 1) * 64);
    }
}
