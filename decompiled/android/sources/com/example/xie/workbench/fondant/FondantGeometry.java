package com.example.xie.workbench.fondant;

import com.example.xie.workbench.writing.GlyphGeometryKt;
import com.example.xie.workbench.writing.InkBounds;
import com.example.xie.workbench.writing.PathDocument;
import com.example.xie.workbench.writing.PenPoint;
import com.example.xie.workbench.writing.PenStroke;
import com.example.xie.workbench.writing.WritingPage;
import com.tom_roush.pdfbox.contentstream.operator.OperatorName;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.bouncycastle.cms.CMSAttributeTableGenerator;
import org.bouncycastle.i18n.TextBundle;

/* JADX INFO: compiled from: FondantWorkspace.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007J\u000e\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000bJ\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007J2\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011J\u001c\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00020\u000fJ-\u0010\u0016\u001a\u0004\u0018\u00010\u00172\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0007H\u0000¢\u0006\u0002\b\u0019J&\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u0005¨\u0006\u001f"}, m444d2 = {"Lcom/example/xie/workbench/fondant/FondantGeometry;", "", "<init>", "()V", "hash", "", "strokes", "", "Lcom/example/xie/workbench/writing/PenStroke;", CMSAttributeTableGenerator.DIGEST, "bytes", "", "moveToOrigin", "rotate", "rotation", "", OperatorName.SET_LINE_WIDTH, "", OperatorName.CLOSE_PATH, "previewStrokes", "recognition", "Lcom/example/xie/workbench/fondant/FondantRecognition;", "selectionBounds", "Lcom/example/xie/workbench/writing/InkBounds;", "selected", "selectionBounds$app", "document", "Lcom/example/xie/workbench/writing/PathDocument;", "workspace", "Lcom/example/xie/workbench/fondant/FondantWorkspace;", TextBundle.TEXT_ENTRY, "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final class FondantGeometry {
    public static final int $stable = 0;
    public static final FondantGeometry INSTANCE = new FondantGeometry();

    private FondantGeometry() {
    }

    static final CharSequence hash$lambda$1(PenStroke s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return CollectionsKt.joinToString$default(s.getPoints(), ";", null, null, 0, null, new Function1() { // from class: com.example.xie.workbench.fondant.FondantGeometry$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FondantGeometry.hash$lambda$1$lambda$0((PenPoint) obj);
            }
        }, 30, null);
    }

    static final CharSequence hash$lambda$1$lambda$0(PenPoint it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getX() + "," + it.getY();
    }

    public final String hash(List<PenStroke> strokes) {
        Intrinsics.checkNotNullParameter(strokes, "strokes");
        byte[] bytes = CollectionsKt.joinToString$default(strokes, "|", null, null, 0, null, new Function1() { // from class: com.example.xie.workbench.fondant.FondantGeometry$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FondantGeometry.hash$lambda$1((PenStroke) obj);
            }
        }, 30, null).getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        return digest(bytes);
    }

    static final CharSequence digest$lambda$2(byte b) {
        String str = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public final String digest(byte[] bytes) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(bytes);
        Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
        return ArraysKt.joinToString$default(bArrDigest, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.example.xie.workbench.fondant.FondantGeometry$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FondantGeometry.digest$lambda$2(((Byte) obj).byteValue());
            }
        }, 30, (Object) null);
    }

    public final List<PenStroke> moveToOrigin(List<PenStroke> strokes) {
        Intrinsics.checkNotNullParameter(strokes, "strokes");
        final InkBounds inkBoundsBounds = GlyphGeometryKt.bounds(strokes);
        return inkBoundsBounds == null ? strokes : GlyphGeometryKt.transform(strokes, new Function1() { // from class: com.example.xie.workbench.fondant.FondantGeometry$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FondantGeometry.moveToOrigin$lambda$3(inkBoundsBounds, (PenPoint) obj);
            }
        });
    }

    static final PenPoint moveToOrigin$lambda$3(InkBounds inkBounds, PenPoint it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new PenPoint(it.getX() - inkBounds.getLeft(), it.getY() - inkBounds.getTop());
    }

    public final List<PenStroke> rotate(List<PenStroke> strokes, final int rotation, final float w, final float h) {
        Intrinsics.checkNotNullParameter(strokes, "strokes");
        return GlyphGeometryKt.transform(strokes, new Function1() { // from class: com.example.xie.workbench.fondant.FondantGeometry$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FondantGeometry.rotate$lambda$4(rotation, h, w, (PenPoint) obj);
            }
        });
    }

    static final PenPoint rotate$lambda$4(int i, float f, float f2, PenPoint p) {
        Intrinsics.checkNotNullParameter(p, "p");
        if (i == 90) {
            return new PenPoint(f - p.getY(), p.getX());
        }
        if (i != 180) {
            return i != 270 ? p : new PenPoint(p.getY(), f2 - p.getX());
        }
        return new PenPoint(f2 - p.getX(), f - p.getY());
    }

    public final List<PenStroke> previewStrokes(FondantRecognition recognition, int rotation) {
        Intrinsics.checkNotNullParameter(recognition, "recognition");
        return moveToOrigin(rotate(recognition.getStrokes(), rotation, recognition.getWidth(), recognition.getHeight()));
    }

    public final InkBounds selectionBounds$app(List<PenStroke> strokes, List<Integer> selected) {
        Intrinsics.checkNotNullParameter(strokes, "strokes");
        if (selected != null) {
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = selected.iterator();
            while (it.hasNext()) {
                PenStroke penStroke = (PenStroke) CollectionsKt.getOrNull(strokes, ((Number) it.next()).intValue());
                if (penStroke != null) {
                    arrayList.add(penStroke);
                }
            }
            strokes = arrayList;
        }
        return GlyphGeometryKt.bounds(strokes);
    }

    public final PathDocument document(FondantRecognition recognition, final FondantWorkspace workspace, int rotation, String text) {
        Intrinsics.checkNotNullParameter(recognition, "recognition");
        Intrinsics.checkNotNullParameter(workspace, "workspace");
        Intrinsics.checkNotNullParameter(text, "text");
        ArrayList arrayListPreviewStrokes = previewStrokes(recognition, rotation);
        List<Integer> selected = workspace.getSelected();
        if (selected != null && !Intrinsics.areEqual(workspace.getSelectionHash(), recognition.getGeometryHash())) {
            throw new IllegalArgumentException("路径已变化，请重新框选".toString());
        }
        if (selected != null) {
            List<Integer> list = selected;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    int iIntValue = ((Number) it.next()).intValue();
                    if (iIntValue < 0 || iIntValue >= arrayListPreviewStrokes.size()) {
                        throw new IllegalArgumentException("框选路径无效，请重新框选".toString());
                    }
                }
            }
        }
        if (selected != null) {
            List<Integer> list2 = selected;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it2 = list2.iterator();
            while (it2.hasNext()) {
                arrayList.add(arrayListPreviewStrokes.get(((Number) it2.next()).intValue()));
            }
            arrayListPreviewStrokes = arrayList;
        }
        List<PenStroke> listTransform = GlyphGeometryKt.transform(moveToOrigin(arrayListPreviewStrokes), new Function1() { // from class: com.example.xie.workbench.fondant.FondantGeometry$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FondantGeometry.document$lambda$9(workspace, (PenPoint) obj);
            }
        });
        boolean z = rotation == 90 || rotation == 270;
        float height = z ? recognition.getHeight() : recognition.getWidth();
        float width = z ? recognition.getWidth() : recognition.getHeight();
        List<PenStroke> list3 = listTransform;
        if (!(list3 instanceof Collection) || !list3.isEmpty()) {
            Iterator<T> it3 = list3.iterator();
            while (it3.hasNext()) {
                List<PenPoint> points = ((PenStroke) it3.next()).getPoints();
                if (!(points instanceof Collection) || !points.isEmpty()) {
                    for (PenPoint penPoint : points) {
                        if (penPoint.getX() < -0.001f || penPoint.getY() < -0.001f || penPoint.getX() > height + 0.001f || penPoint.getY() > 0.001f + width) {
                            throw new IllegalArgumentException("加工范围超出页面，请调整原点或尺寸".toString());
                        }
                    }
                }
            }
        }
        List listListOf = CollectionsKt.listOf(new WritingPage(CollectionsKt.listOf(text), listTransform, CollectionsKt.emptyList(), null, null, null, null, 0, null, 504, null));
        String geometryHash = recognition.getGeometryHash();
        byte[] bytes = text.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        return new PathDocument(listListOf, "", geometryHash, 0, null, height, width, 0.0f, 0.0f, digest(bytes), new PenPoint(workspace.getOriginX(), workspace.getOriginY()), 400, null);
    }

    static final PenPoint document$lambda$9(FondantWorkspace fondantWorkspace, PenPoint it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new PenPoint(it.getX() + fondantWorkspace.getOriginX(), it.getY() + fondantWorkspace.getOriginY());
    }
}
