package com.example.xie.workbench.writing;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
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

/* compiled from: TextDocumentReader.kt */
@Metadata(m443d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bJ\u001a\u0010\f\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000fJ\u000e\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0007J\u0010\u0010\u0012\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0002J(\u0010\u0013\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0002J\u0010\u0010\u0017\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0018"}, m444d2 = {"Lcom/example/xie/workbench/writing/TextDocumentReader;", "", "<init>", "()V", "MAX_BYTES", "", "read", "", "bytes", "", "formula", "", "readResult", "Lcom/example/xie/workbench/writing/TextImportResult;", "kind", "Lcom/example/xie/workbench/writing/FormulaImportKind;", "normalizeFormula", TextBundle.TEXT_ENTRY, "decodeText", "docx", "reviews", "", "Lcom/example/xie/workbench/writing/FormulaReview;", "doc", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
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

    public final TextImportResult readResult(byte[] bytes, FormulaImportKind kind) {
        String doc;
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        if (bytes.length > 20971520) {
            throw new IllegalArgumentException("文件不能超过20MB".toString());
        }
        ArrayList arrayList = new ArrayList();
        if (Intrinsics.areEqual(ArraysKt.take(bytes, 2), CollectionsKt.listOf((Object[]) new Byte[]{(byte) 80, (byte) 75}))) {
            doc = docx(bytes, kind, arrayList);
        } else {
            List<Byte> take = ArraysKt.take(bytes, 8);
            List listOf = CollectionsKt.listOf((Object[]) new Integer[]{208, 207, 17, Integer.valueOf(BERTags.FLAGS), 161, 177, 26, 225});
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listOf, 10));
            Iterator it = listOf.iterator();
            while (it.hasNext()) {
                arrayList2.add(Byte.valueOf((byte) ((Number) it.next()).intValue()));
            }
            doc = Intrinsics.areEqual(take, arrayList2) ? doc(bytes) : decodeText(bytes);
        }
        String replace$default = StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(doc, "\r\n", "\n", false, 4, (Object) null), '\r', '\n', false, 4, (Object) null), (char) 7, '\t', false, 4, (Object) null);
        StringBuilder sb = new StringBuilder();
        int length = replace$default.length();
        for (int i = 0; i < length; i++) {
            char charAt = replace$default.charAt(i);
            if (charAt == '\n' || charAt == '\t' || !Character.isISOControl(charAt)) {
                sb.append(charAt);
            }
        }
        String sb2 = sb.toString();
        if (sb2.length() > 20000) {
            throw new IllegalArgumentException("内容超过20000字，请拆分导入".toString());
        }
        if (StringsKt.isBlank(sb2)) {
            throw new IllegalArgumentException("没有可导入的文字".toString());
        }
        if (kind != null) {
            sb2 = FormulaImport.INSTANCE.normalize(sb2, kind);
        }
        if (sb2.length() > 20000) {
            throw new IllegalArgumentException("内容超过20000字，请拆分导入".toString());
        }
        return new TextImportResult(sb2, arrayList);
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
            int nextInt = ((IntIterator) it).nextInt();
            if ((bArr[nextInt] & 255) != iArr[nextInt]) {
                return false;
            }
        }
        return true;
    }

    private final String decodeText(byte[] bytes) {
        Object m8696constructorimpl;
        int i;
        int i2 = 0;
        if (decodeText$starts(bytes, 255, 254, 0, 0)) {
            byte[] copyOfRange = ArraysKt.copyOfRange(bytes, 4, bytes.length);
            Charset forName = Charset.forName("UTF-32LE");
            Intrinsics.checkNotNullExpressionValue(forName, "forName(...)");
            return new String(copyOfRange, forName);
        }
        if (decodeText$starts(bytes, 0, 0, 254, 255)) {
            byte[] copyOfRange2 = ArraysKt.copyOfRange(bytes, 4, bytes.length);
            Charset forName2 = Charset.forName("UTF-32BE");
            Intrinsics.checkNotNullExpressionValue(forName2, "forName(...)");
            return new String(copyOfRange2, forName2);
        }
        if (decodeText$starts(bytes, 255, 254)) {
            return new String(ArraysKt.copyOfRange(bytes, 2, bytes.length), Charsets.UTF_16LE);
        }
        if (decodeText$starts(bytes, 254, 255)) {
            return new String(ArraysKt.copyOfRange(bytes, 2, bytes.length), Charsets.UTF_16BE);
        }
        if (bytes.length >= 4 && bytes.length % 2 == 0) {
            int length = bytes.length / 2;
            Iterable until = RangesKt.until(0, length);
            if ((until instanceof Collection) && ((Collection) until).isEmpty()) {
                i = 0;
            } else {
                Iterator it = until.iterator();
                i = 0;
                while (it.hasNext()) {
                    if (bytes[((IntIterator) it).nextInt() * 2] == 0 && (i = i + 1) < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
            }
            Iterable until2 = RangesKt.until(0, length);
            if (!(until2 instanceof Collection) || !((Collection) until2).isEmpty()) {
                Iterator it2 = until2.iterator();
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
            m8696constructorimpl = Result.m8696constructorimpl(Charsets.UTF_8.newDecoder().onMalformedInput(CodingErrorAction.REPORT).decode(ByteBuffer.wrap(bytes)).toString());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            m8696constructorimpl = Result.m8696constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m8699exceptionOrNullimpl(m8696constructorimpl) != null) {
            Charset forName3 = Charset.forName("GB18030");
            Intrinsics.checkNotNullExpressionValue(forName3, "forName(...)");
            m8696constructorimpl = new String(bytes, forName3);
        }
        Intrinsics.checkNotNullExpressionValue(m8696constructorimpl, "getOrElse(...)");
        return StringsKt.removePrefix((String) m8696constructorimpl, (CharSequence) "\ufeff");
    }

    private final String docx(byte[] bytes, FormulaImportKind kind, List<FormulaReview> reviews) {
        int i;
        byte[] bArr;
        ZipInputStream zipInputStream = new ZipInputStream(new ByteArrayInputStream(bytes));
        try {
            ZipInputStream zipInputStream2 = zipInputStream;
            ZipEntry nextEntry = zipInputStream2.getNextEntry();
            while (true) {
                if (nextEntry == null) {
                    i = 0;
                    bArr = null;
                    break;
                }
                if (Intrinsics.areEqual(nextEntry.getName(), "word/document.xml")) {
                    bArr = TextImportActionsKt.boundedBytes(zipInputStream2);
                    Intrinsics.checkNotNull(bArr);
                    i = bArr.length;
                    break;
                }
                nextEntry = zipInputStream2.getNextEntry();
            }
            if (i > 20971520) {
                throw new IllegalArgumentException("Word文档过大".toString());
            }
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(zipInputStream, null);
            if (bArr == null) {
                throw new IllegalStateException("不是可读取的Word文档".toString());
            }
            ArrayList arrayList = new ArrayList();
            for (byte b : bArr) {
                if (b != 0) {
                    arrayList.add(Byte.valueOf(b));
                }
            }
            if (StringsKt.contains((CharSequence) new String(CollectionsKt.toByteArray(arrayList), Charsets.ISO_8859_1), (CharSequence) "<!DOCTYPE", true)) {
                throw new IllegalArgumentException("Word文档不能包含外部实体".toString());
            }
            DocumentBuilderFactory newInstance = DocumentBuilderFactory.newInstance();
            newInstance.setNamespaceAware(true);
            newInstance.setExpandEntityReferences(false);
            DocumentBuilder newDocumentBuilder = newInstance.newDocumentBuilder();
            newDocumentBuilder.setEntityResolver(new EntityResolver() { // from class: com.example.xie.workbench.writing.TextDocumentReader$$ExternalSyntheticLambda0
                @Override // org.xml.sax.EntityResolver
                public final InputSource resolveEntity(String str, String str2) {
                    return TextDocumentReader.docx$lambda$17$lambda$16(str, str2);
                }
            });
            Element documentElement = newDocumentBuilder.parse(new ByteArrayInputStream(bArr)).getDocumentElement();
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

    static final InputSource docx$lambda$17$lambda$16(String str, String str2) {
        throw new SAXException("不支持外部实体");
    }

    private static final List<Element> docx$children(Node node) {
        IntRange until = RangesKt.until(0, node.getChildNodes().getLength());
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(until, 10));
        Iterator<Integer> it = until.iterator();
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
    /* JADX WARN: Code restructure failed: missing block: B:145:0x03d9, code lost:
    
        if (r4.equals(r7) == false) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x042a, code lost:
    
        if (r4.equals("drawing") == false) goto L195;
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x044e, code lost:
    
        return r16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x0442, code lost:
    
        if (r4.equals("rPr") == false) goto L195;
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x044b, code lost:
    
        if (r4.equals("pPr") == false) goto L195;
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x0455, code lost:
    
        if (r4.equals("cr") == false) goto L195;
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x0461, code lost:
    
        return "\n";
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x045e, code lost:
    
        if (r4.equals("br") == false) goto L195;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x01db, code lost:
    
        if (r4 != null) goto L70;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0412 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0413  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final java.lang.String docx$render(final com.example.xie.workbench.writing.FormulaImportKind r22, final java.util.List<com.example.xie.workbench.writing.FormulaReview> r23, org.w3c.dom.Node r24, final int r25) {
        /*
            Method dump skipped, instructions count: 1302
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.writing.TextDocumentReader.docx$render(com.example.xie.workbench.writing.FormulaImportKind, java.util.List, org.w3c.dom.Node, int):java.lang.String");
    }

    private static final String docx$render$child(List<? extends Element> list, int i, FormulaImportKind formulaImportKind, List<FormulaReview> list2, String str) {
        Object obj;
        String docx$render;
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (Intrinsics.areEqual(((Element) obj).getLocalName(), str)) {
                break;
            }
        }
        Element element = (Element) obj;
        return (element == null || (docx$render = docx$render(formulaImportKind, list2, element, i + 1)) == null) ? "" : docx$render;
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
        List<Element> docx$children = docx$children(row);
        ArrayList arrayList = new ArrayList();
        for (Object obj : docx$children) {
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
        Object obj2;
        String attributeNS;
        Iterator<T> it = list.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                obj2 = null;
                break;
            }
            obj2 = it.next();
            if (Intrinsics.areEqual(((Element) obj2).getLocalName(), "dPr")) {
                break;
            }
        }
        Element element = (Element) obj2;
        if (element != null) {
            Iterator<T> it2 = docx$children(element).iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next = it2.next();
                if (Intrinsics.areEqual(((Element) next).getLocalName(), str)) {
                    obj = next;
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
        Charset charset;
        int doc$u = 1 << doc$u(bytes, 30);
        int i = 2;
        if (!CollectionsKt.listOf((Object[]) new Integer[]{512, 4096}).contains(Integer.valueOf(doc$u))) {
            throw new IllegalArgumentException("Word扇区无效".toString());
        }
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < 109; i2++) {
            int doc$i = doc$i(bytes, (i2 * 4) + 76);
            if (doc$i >= 0) {
                arrayList.add(Integer.valueOf(doc$i));
            }
        }
        int doc$i2 = doc$i(bytes, 68);
        int coerceIn = RangesKt.coerceIn(doc$i(bytes, 72), 0, 10000);
        for (int i3 = 0; i3 < coerceIn; i3++) {
            if (doc$i2 >= 0) {
                byte[] doc$block = doc$block(doc$u, bytes, doc$i2);
                int i4 = (doc$u / 4) - 1;
                for (int i5 = 0; i5 < i4; i5++) {
                    int doc$i3 = doc$i(doc$block, i5 * 4);
                    if (doc$i3 >= 0) {
                        arrayList.add(Integer.valueOf(doc$i3));
                    }
                }
                doc$i2 = doc$i(doc$block, doc$u - 4);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            byte[] doc$block2 = doc$block(doc$u, bytes, ((Number) it.next()).intValue());
            IntRange until = RangesKt.until(0, doc$u / 4);
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(until, 10));
            Iterator<Integer> it2 = until.iterator();
            while (it2.hasNext()) {
                arrayList3.add(Integer.valueOf(doc$i(doc$block2, ((IntIterator) it2).nextInt() * 4)));
            }
            CollectionsKt.addAll(arrayList2, arrayList3);
        }
        ArrayList arrayList4 = arrayList2;
        byte[] doc$chain = doc$chain(doc$i(bytes, 48), arrayList4, new TextDocumentReader$doc$dir$1(doc$u, bytes));
        IntRange until2 = RangesKt.until(0, doc$chain.length / 128);
        ArrayList arrayList5 = new ArrayList();
        Iterator<Integer> it3 = until2.iterator();
        while (it3.hasNext()) {
            int nextInt = ((IntIterator) it3).nextInt() * 128;
            int doc$u2 = doc$u(doc$chain, nextInt + 64);
            TextDocumentReader$doc$Entry textDocumentReader$doc$Entry = (i > doc$u2 || doc$u2 >= 65) ? null : new TextDocumentReader$doc$Entry(new String(ArraysKt.copyOfRange(doc$chain, nextInt, (doc$u2 + nextInt) - i), Charsets.UTF_16LE), doc$i(doc$chain, nextInt + 116), doc$i(doc$chain, nextInt + 120));
            if (textDocumentReader$doc$Entry != null) {
                arrayList5.add(textDocumentReader$doc$Entry);
            }
            i = 2;
        }
        ArrayList arrayList6 = arrayList5;
        TextDocumentReader$doc$Entry textDocumentReader$doc$Entry2 = (TextDocumentReader$doc$Entry) CollectionsKt.firstOrNull((List) arrayList6);
        if (textDocumentReader$doc$Entry2 == null) {
            throw new IllegalStateException("Word目录为空".toString());
        }
        byte[] doc$chain2 = doc$chain(textDocumentReader$doc$Entry2.getStart(), arrayList4, new TextDocumentReader$doc$miniStream$1(doc$u, bytes));
        byte[] doc$chain3 = doc$i(bytes, 60) >= 0 ? doc$chain(doc$i(bytes, 60), arrayList4, new TextDocumentReader$doc$miniFatData$1(doc$u, bytes)) : new byte[0];
        IntRange until3 = RangesKt.until(0, doc$chain3.length / 4);
        ArrayList arrayList7 = new ArrayList(CollectionsKt.collectionSizeOrDefault(until3, 10));
        Iterator<Integer> it4 = until3.iterator();
        while (it4.hasNext()) {
            arrayList7.add(Integer.valueOf(doc$i(doc$chain3, ((IntIterator) it4).nextInt() * 4)));
        }
        ArrayList arrayList8 = arrayList7;
        byte[] doc$stream = doc$stream(arrayList6, bytes, arrayList8, arrayList4, doc$chain2, doc$u, "WordDocument");
        if (doc$u(doc$stream, 0) != 42476 || (doc$u(doc$stream, 10) & 256) != 0) {
            throw new IllegalArgumentException("不支持此Word文件或文档已加密".toString());
        }
        byte[] doc$stream2 = doc$stream(arrayList6, bytes, arrayList8, arrayList4, doc$chain2, doc$u, (doc$u(doc$stream, 10) & 512) != 0 ? "1Table" : "0Table");
        int doc$i4 = doc$i(doc$stream, 76);
        int doc$i5 = doc$i(doc$stream, Videoio.CAP_PROP_XI_AG_MAX_LIMIT);
        int doc$i6 = doc$i(doc$stream, Videoio.CAP_PROP_XI_EXPOSURE_BURST_COUNT) + doc$i5;
        if (doc$i5 < 0 || doc$i6 > doc$stream2.length || doc$i6 <= doc$i5) {
            throw new IllegalArgumentException("Word文本表无效".toString());
        }
        while (doc$i5 < doc$i6 && doc$stream2[doc$i5] == 1) {
            doc$i5 += doc$u(doc$stream2, doc$i5 + 1) + 3;
        }
        int i6 = doc$i5 + 5;
        if (i6 > doc$i6 || doc$stream2[doc$i5] != 2) {
            throw new IllegalArgumentException("Word文本表缺失".toString());
        }
        int doc$i7 = doc$i(doc$stream2, doc$i5 + 1);
        int i7 = (doc$i7 - 4) / 12;
        if (i7 < 0 || i7 >= 20001 || doc$i7 + i6 > doc$i6) {
            throw new IllegalArgumentException("Word片段表无效".toString());
        }
        StringBuilder sb = new StringBuilder();
        int i8 = 0;
        while (i8 < i7) {
            int doc$i8 = doc$i(doc$stream2, (i8 * 4) + i6);
            int i9 = i8 + 1;
            int min = Math.min(doc$i(doc$stream2, (i9 * 4) + i6), doc$i4);
            if (min > doc$i8) {
                int doc$i9 = doc$i(doc$stream2, ((i7 + 1) * 4) + i6 + (i8 * 8) + 2);
                boolean z = (1073741824 & doc$i9) != 0;
                int i10 = (doc$i9 & LockFreeTaskQueueCore.MAX_CAPACITY_MASK) / (z ? 2 : 1);
                int i11 = (min - doc$i8) * (z ? 1 : 2);
                if (i10 < 0 || i10 + i11 > doc$stream.length) {
                    throw new IllegalArgumentException("Word文本片段无效".toString());
                }
                byte[] copyOfRange = ArraysKt.copyOfRange(doc$stream, i10, i11 + i10);
                if (z) {
                    charset = Charset.forName("windows-1252");
                    Intrinsics.checkNotNullExpressionValue(charset, "forName(...)");
                } else {
                    charset = Charsets.UTF_16LE;
                }
                sb.append(new String(copyOfRange, charset));
            }
            i8 = i9;
        }
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final byte[] doc$block(int i, byte[] bArr, int i2) {
        if (i2 < 0 || (i2 + 2) * i > bArr.length) {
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

    private static final byte[] doc$stream(List<TextDocumentReader$doc$Entry> list, byte[] bArr, List<Integer> list2, List<Integer> list3, final byte[] bArr2, int i, String str) {
        Object obj;
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (Intrinsics.areEqual(((TextDocumentReader$doc$Entry) obj).getName(), str)) {
                break;
            }
        }
        TextDocumentReader$doc$Entry textDocumentReader$doc$Entry = (TextDocumentReader$doc$Entry) obj;
        if (textDocumentReader$doc$Entry == null) {
            throw new IllegalStateException(("Word缺少 " + str).toString());
        }
        int size = textDocumentReader$doc$Entry.getSize();
        if (size < 0 || size >= 20971521) {
            throw new IllegalArgumentException("Word内容过大".toString());
        }
        byte[] copyOf = Arrays.copyOf(textDocumentReader$doc$Entry.getSize() < doc$i(bArr, 56) ? doc$chain(textDocumentReader$doc$Entry.getStart(), list2, new Function1() { // from class: com.example.xie.workbench.writing.TextDocumentReader$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return TextDocumentReader.doc$stream$lambda$55(bArr2, ((Integer) obj2).intValue());
            }
        }) : doc$chain(textDocumentReader$doc$Entry.getStart(), list3, new TextDocumentReader$doc$stream$3(i, bArr)), textDocumentReader$doc$Entry.getSize());
        Intrinsics.checkNotNullExpressionValue(copyOf, "copyOf(...)");
        return copyOf;
    }

    static final byte[] doc$stream$lambda$55(byte[] bArr, int i) {
        if (i < 0 || (i + 1) * 64 > bArr.length) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        return ArraysKt.copyOfRange(bArr, i * 64, (i + 1) * 64);
    }
}
