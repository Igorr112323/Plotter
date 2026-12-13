package com.example.xie.workbench.writing;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.p000ui.Alignment;
import androidx.compose.p000ui.ComposedModifierKt;
import androidx.compose.p000ui.Modifier;
import androidx.compose.p000ui.graphics.AndroidCanvas_androidKt;
import androidx.compose.p000ui.graphics.ColorKt;
import androidx.compose.p000ui.graphics.RectangleShapeKt;
import androidx.compose.p000ui.graphics.Shape;
import androidx.compose.p000ui.graphics.drawscope.DrawScope;
import androidx.compose.p000ui.layout.MeasurePolicy;
import androidx.compose.p000ui.node.ComposeUiNode;
import androidx.compose.p000ui.platform.TestTagKt;
import androidx.compose.p000ui.semantics.SemanticsModifierKt;
import androidx.compose.p000ui.semantics.SemanticsPropertiesKt;
import androidx.compose.p000ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.p000ui.unit.C1364Dp;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import androidx.profileinstaller.ProfileVerifier;
import com.example.xie.p003ui.theme.CloudColors;
import com.example.xie.workbench.CreationMode;
import com.example.xie.workbench.EditorDraft;
import com.example.xie.workbench.PageParameters;
import com.example.xie.workbench.PreviewLineStyle;
import com.example.xie.workbench.PreviewPaperLayout;
import com.example.xie.workbench.PreviewRulersKt;
import com.example.xie.workbench.auth.FeedbackClient;
import com.example.xie.workbench.lesson.LessonPreviewKt;
import com.example.xie.workbench.localization.LocalizedUiKt;
import com.example.xie.workbench.localization.UiRuntime;
import com.example.xie.workbench.storage.FileWorkbenchStore;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.bouncycastle.asn1.cmc.BodyPartID;
import org.bouncycastle.pqc.crypto.crystals.kyber.KyberEngine;

/* JADX INFO: compiled from: PathPreview.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000F\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\u001a\u0016\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0002\u001ag\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u00102\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u0016H\u0007¢\u0006\u0002\u0010\u0017¨\u0006\u0018"}, m444d2 = {"previewPath", "Landroid/graphics/Path;", "strokes", "", "Lcom/example/xie/workbench/writing/PenStroke;", "RealPathPreview", "", "draft", "Lcom/example/xie/workbench/EditorDraft;", "document", "Lcom/example/xie/workbench/writing/PathDocument;", "error", "", "modifier", "Landroidx/compose/ui/Modifier;", "showRulers", "", "showCoordinates", "framed", "background", "Landroid/graphics/Bitmap;", "backgroundDarkness", "", "(Lcom/example/xie/workbench/EditorDraft;Lcom/example/xie/workbench/writing/PathDocument;Ljava/lang/String;Landroidx/compose/ui/Modifier;ZZZLandroid/graphics/Bitmap;FLandroidx/compose/runtime/Composer;II)V", "app"}, m445k = 2, m446mv = {2, 2, 0}, m448xi = 48)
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

    /* JADX WARN: Code duplicated, block: B:101:0x0138  */
    /* JADX WARN: Code duplicated, block: B:102:0x013b  */
    /* JADX WARN: Code duplicated, block: B:104:0x013f  */
    /* JADX WARN: Code duplicated, block: B:105:0x0141  */
    /* JADX WARN: Code duplicated, block: B:108:0x0146  */
    /* JADX WARN: Code duplicated, block: B:109:0x0148  */
    /* JADX WARN: Code duplicated, block: B:112:0x0150  */
    /* JADX WARN: Code duplicated, block: B:115:0x016d  */
    /* JADX WARN: Code duplicated, block: B:118:0x019b  */
    /* JADX WARN: Code duplicated, block: B:121:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:122:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:125:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:129:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:132:0x0235  */
    /* JADX WARN: Code duplicated, block: B:135:0x0247  */
    /* JADX WARN: Code duplicated, block: B:137:0x024a  */
    /* JADX WARN: Code duplicated, block: B:140:0x0264  */
    /* JADX WARN: Code duplicated, block: B:144:0x0271 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:145:0x0273  */
    /* JADX WARN: Code duplicated, block: B:146:0x0278  */
    /* JADX WARN: Code duplicated, block: B:148:0x027b  */
    /* JADX WARN: Code duplicated, block: B:152:0x0296  */
    /* JADX WARN: Code duplicated, block: B:154:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:155:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:157:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:158:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:161:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:166:0x030b A[LOOP:1: B:164:0x0305->B:166:0x030b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:170:0x033b  */
    /* JADX WARN: Code duplicated, block: B:172:0x0343 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:173:0x0345  */
    /* JADX WARN: Code duplicated, block: B:174:0x034a  */
    /* JADX WARN: Code duplicated, block: B:176:0x034d  */
    /* JADX WARN: Code duplicated, block: B:180:0x0363  */
    /* JADX WARN: Code duplicated, block: B:181:0x0370  */
    /* JADX WARN: Code duplicated, block: B:184:0x0379  */
    /* JADX WARN: Code duplicated, block: B:185:0x037e  */
    /* JADX WARN: Code duplicated, block: B:187:0x0384  */
    /* JADX WARN: Code duplicated, block: B:188:0x0399  */
    /* JADX WARN: Code duplicated, block: B:190:0x03a1  */
    /* JADX WARN: Code duplicated, block: B:191:0x03a8  */
    /* JADX WARN: Code duplicated, block: B:194:0x03fc  */
    /* JADX WARN: Code duplicated, block: B:196:0x040a  */
    /* JADX WARN: Code duplicated, block: B:199:0x041c  */
    /* JADX WARN: Code duplicated, block: B:203:0x02de A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:205:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x006d  */
    /* JADX WARN: Code duplicated, block: B:38:0x0070  */
    /* JADX WARN: Code duplicated, block: B:40:0x0074  */
    /* JADX WARN: Code duplicated, block: B:42:0x007c  */
    /* JADX WARN: Code duplicated, block: B:43:0x007f  */
    /* JADX WARN: Code duplicated, block: B:48:0x008b  */
    /* JADX WARN: Code duplicated, block: B:49:0x0092  */
    /* JADX WARN: Code duplicated, block: B:51:0x009a  */
    /* JADX WARN: Code duplicated, block: B:53:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:63:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:64:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:69:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:70:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:72:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:74:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:75:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:79:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:80:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:82:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:84:0x0103  */
    /* JADX WARN: Code duplicated, block: B:85:0x0106  */
    /* JADX WARN: Code duplicated, block: B:89:0x0117  */
    /* JADX WARN: Code duplicated, block: B:90:0x0119  */
    /* JADX WARN: Code duplicated, block: B:93:0x0123 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:94:0x0125  */
    /* JADX WARN: Code duplicated, block: B:95:0x012c  */
    /* JADX WARN: Code duplicated, block: B:97:0x0130  */
    /* JADX WARN: Code duplicated, block: B:99:0x0134  */
    public static final void RealPathPreview(final EditorDraft draft, final PathDocument pathDocument, final String str, Modifier modifier, boolean z, boolean z2, boolean z3, Bitmap bitmap, float f, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        boolean z4;
        int i4;
        int i5;
        boolean z5;
        char c;
        int i6;
        int i7;
        boolean z6;
        char c2;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        boolean z7;
        final Bitmap bitmap2;
        final boolean z8;
        final Modifier modifier3;
        final float f2;
        final boolean z9;
        final boolean z10;
        Composer composer2;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Modifier modifier4;
        boolean z11;
        final Bitmap bitmap3;
        float f3;
        Object objRememberedValue;
        Object obj;
        Object objRememberedValue2;
        boolean z12;
        Object objRememberedValue3;
        float f4;
        WritingPage writingPage;
        final int borderStrokeCount;
        boolean zChanged;
        List<PenStroke> listEmptyList;
        LinkedHashMap linkedHashMap;
        Iterator it;
        boolean z13;
        LinkedHashMap linkedHashMap2;
        PenStroke penStroke;
        Integer inkArgb;
        boolean z14;
        int argb;
        Integer numValueOf;
        Object obj2;
        Object obj3;
        boolean zChanged2;
        Object objRememberedValue4;
        List<PenStroke> listEmptyList2;
        RoundedCornerShape rectangleShape;
        CloudColors cloudColors;
        long jM8567getSurface0d7_KjU;
        BorderStroke borderStrokeM919BorderStrokecXLIe8U;
        float fM8149constructorimpl;
        List<WritingPage> pages;
        Intrinsics.checkNotNullParameter(draft, "draft");
        Composer composerStartRestartGroup = composer.startRestartGroup(2133416557);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(RealPathPreview)N(draft,document,error,modifier,showRulers,showCoordinates,framed,background,backgroundDarkness)33@1394L126,34@1540L39,35@1605L227,41@1950L260,46@2234L77,48@2575L4363,47@2316L4622:PathPreview.kt#ccbhr6");
        int i13 = (i & 6) == 0 ? (composerStartRestartGroup.changedInstance(draft) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i13 |= composerStartRestartGroup.changedInstance(pathDocument) ? 32 : 16;
        }
        if ((i & KyberEngine.KyberPolyBytes) == 0) {
            i13 |= composerStartRestartGroup.changed(str) ? 256 : 128;
        }
        int i14 = i2 & 8;
        if (i14 == 0) {
            if ((i & 3072) == 0) {
                modifier2 = modifier;
                i13 |= composerStartRestartGroup.changed(modifier2) ? 2048 : 1024;
            }
            i3 = i2 & 16;
            if (i3 != 0) {
                if ((i & 24576) == 0) {
                    z4 = z;
                    if (composerStartRestartGroup.changed(z4)) {
                        i4 = 16384;
                    } else {
                        i4 = 8192;
                    }
                    i13 |= i4;
                }
                i5 = i2 & 32;
                if (i5 != 0) {
                    i13 |= ProfileVerifier.CompilationStatus.f218xf2722a21;
                    z5 = z2;
                    c = 4;
                } else {
                    z5 = z2;
                    c = 4;
                    if ((i & ProfileVerifier.CompilationStatus.f218xf2722a21) == 0) {
                        if (composerStartRestartGroup.changed(z5)) {
                            i6 = 131072;
                        } else {
                            i6 = 65536;
                        }
                        i13 |= i6;
                    }
                }
                i7 = i2 & 64;
                if (i7 != 0) {
                    z6 = z3;
                    if ((i & 1572864) == 0) {
                        c2 = 2;
                        if (composerStartRestartGroup.changed(z6)) {
                            i8 = 1048576;
                        } else {
                            i8 = 524288;
                        }
                        i13 |= i8;
                    }
                    i9 = i2 & 128;
                    if (i9 != 0) {
                        i13 |= 12582912;
                    } else if ((i & 12582912) == 0) {
                        if (composerStartRestartGroup.changedInstance(bitmap)) {
                            i10 = 8388608;
                        } else {
                            i10 = 4194304;
                        }
                        i13 |= i10;
                    }
                    i11 = i2 & 256;
                    if (i11 != 0) {
                        i13 |= 100663296;
                    } else if ((i & 100663296) == 0) {
                        if (composerStartRestartGroup.changed(f)) {
                            i12 = AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
                        } else {
                            i12 = FileWorkbenchStore.MAX_BYTES;
                        }
                        i13 |= i12;
                    }
                    if ((i13 & 38347923) != 38347922) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (composerStartRestartGroup.shouldExecute(z7, i13 & 1)) {
                        Composer composer3 = composerStartRestartGroup;
                        composer3.skipToGroupEnd();
                        bitmap2 = bitmap;
                        z8 = z6;
                        modifier3 = modifier2;
                        f2 = f;
                        z9 = z5;
                        z10 = z4;
                        composer2 = composer3;
                    } else {
                        if (i14 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (i3 != 0) {
                            z4 = false;
                        }
                        if (i5 != 0) {
                            z5 = false;
                        }
                        if (i7 != 0) {
                            z11 = true;
                        } else {
                            z11 = z6;
                        }
                        if (i9 != 0) {
                            bitmap3 = null;
                        } else {
                            bitmap3 = bitmap;
                        }
                        if (i11 != 0) {
                            f3 = 0.0f;
                        } else {
                            f3 = f;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(2133416557, i13, -1, "com.example.xie.workbench.writing.RealPathPreview (PathPreview.kt:32)");
                        }
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1513920011, "CC(remember):PathPreview.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        obj = objRememberedValue;
                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            Paint paint = new Paint(1);
                            paint.setStyle(Paint.Style.STROKE);
                            paint.setStrokeJoin(Paint.Join.ROUND);
                            paint.setStrokeCap(Paint.Cap.ROUND);
                            composerStartRestartGroup.updateRememberedValue(paint);
                            obj = paint;
                        }
                        final Paint paint2 = (Paint) obj;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1513924596, "CC(remember):PathPreview.kt#9igjgp");
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue2 = new Paint(1);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        final Paint paint3 = (Paint) objRememberedValue2;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1513926864, "CC(remember):PathPreview.kt#9igjgp");
                        if ((234881024 & i13) == 67108864) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                        if (!z12 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                            float fCoerceIn = 1.0f - (RangesKt.coerceIn(f3, 0.0f, 1.0f) * 0.9f);
                            f4 = 0.0f;
                            float[] fArr = new float[20];
                            fArr[0] = fCoerceIn;
                            fArr[1] = 0.0f;
                            fArr[c2] = 0.0f;
                            fArr[3] = 0.0f;
                            fArr[c] = 0.0f;
                            fArr[5] = 0.0f;
                            fArr[6] = fCoerceIn;
                            fArr[7] = 0.0f;
                            fArr[8] = 0.0f;
                            fArr[9] = 0.0f;
                            fArr[10] = 0.0f;
                            fArr[11] = 0.0f;
                            fArr[12] = fCoerceIn;
                            fArr[13] = 0.0f;
                            fArr[14] = 0.0f;
                            fArr[15] = 0.0f;
                            fArr[16] = 0.0f;
                            fArr[17] = 0.0f;
                            fArr[18] = 1.0f;
                            fArr[19] = 0.0f;
                            objRememberedValue3 = new ColorMatrixColorFilter(fArr);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        } else {
                            f4 = 0.0f;
                        }
                        final ColorMatrixColorFilter colorMatrixColorFilter = (ColorMatrixColorFilter) objRememberedValue3;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        if (pathDocument != null || (pages = pathDocument.getPages()) == null) {
                            writingPage = null;
                        } else {
                            writingPage = (WritingPage) CollectionsKt.getOrNull(pages, draft.getPage());
                        }
                        borderStrokeCount = writingPage != null ? writingPage.getBorderStrokeCount() : 0;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1513937937, "CC(remember):PathPreview.kt#9igjgp");
                        zChanged = composerStartRestartGroup.changed(writingPage);
                        int i15 = i13;
                        Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                            if (writingPage != null) {
                                listEmptyList = writingPage.getStrokes();
                            } else {
                                listEmptyList = null;
                            }
                            if (listEmptyList == null) {
                                listEmptyList = CollectionsKt.emptyList();
                            }
                            List listDropLast = CollectionsKt.dropLast(listEmptyList, borderStrokeCount);
                            linkedHashMap = new LinkedHashMap();
                            it = listDropLast.iterator();
                            while (it.hasNext()) {
                                Iterator it2 = it;
                                Object next = it2.next();
                                penStroke = (PenStroke) next;
                                inkArgb = penStroke.getInkArgb();
                                if (inkArgb != null) {
                                    argb = inkArgb.intValue();
                                    z14 = z5;
                                } else {
                                    z14 = z5;
                                    if (penStroke.getColor() == NotePenColor.Black) {
                                        argb = ColorKt.m5420toArgb8_81llA(CloudColors.INSTANCE.m8557getInk0d7_KjU());
                                    } else {
                                        argb = penStroke.getColor().getArgb();
                                    }
                                }
                                numValueOf = Integer.valueOf(argb);
                                obj2 = linkedHashMap.get(numValueOf);
                                if (obj2 == null) {
                                    obj2 = (List) new ArrayList();
                                    linkedHashMap.put(numValueOf, obj2);
                                }
                                ((List) obj2).add(next);
                                it = it2;
                                z5 = z14;
                            }
                            z13 = z5;
                            linkedHashMap2 = new LinkedHashMap(MapsKt.mapCapacity(linkedHashMap.size()));
                            for (Map.Entry entry : linkedHashMap.entrySet()) {
                                linkedHashMap2.put(entry.getKey(), previewPath((List) entry.getValue()));
                            }
                            composerStartRestartGroup.updateRememberedValue(linkedHashMap2);
                            obj3 = linkedHashMap2;
                        } else {
                            z13 = z5;
                            obj3 = objRememberedValue5;
                        }
                        final Map map = (Map) obj3;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1513946842, "CC(remember):PathPreview.kt#9igjgp");
                        zChanged2 = composerStartRestartGroup.changed(writingPage);
                        objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged2 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                            if (writingPage != null) {
                                listEmptyList2 = writingPage.getStrokes();
                            } else {
                                listEmptyList2 = null;
                            }
                            if (listEmptyList2 == null) {
                                listEmptyList2 = CollectionsKt.emptyList();
                            }
                            objRememberedValue4 = previewPath(CollectionsKt.takeLast(listEmptyList2, borderStrokeCount));
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                        }
                        final Path path = (Path) objRememberedValue4;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        if (z11) {
                            rectangleShape = RoundedCornerShapeKt.m1755RoundedCornerShape0680j_4(C1364Dp.m8149constructorimpl(10.0f));
                        } else {
                            rectangleShape = RectangleShapeKt.getRectangleShape();
                        }
                        Shape shape = rectangleShape;
                        cloudColors = CloudColors.INSTANCE;
                        if (z4) {
                            jM8567getSurface0d7_KjU = cloudColors.m8549getBackground0d7_KjU();
                        } else {
                            jM8567getSurface0d7_KjU = cloudColors.m8567getSurface0d7_KjU();
                        }
                        if (z11) {
                            borderStrokeM919BorderStrokecXLIe8U = BorderStrokeKt.m919BorderStrokecXLIe8U(C1364Dp.m8149constructorimpl(1.0f), CloudColors.INSTANCE.m8558getLine0d7_KjU());
                        } else {
                            borderStrokeM919BorderStrokecXLIe8U = null;
                        }
                        if (z11) {
                            fM8149constructorimpl = C1364Dp.m8149constructorimpl(2.0f);
                        } else {
                            fM8149constructorimpl = C1364Dp.m8149constructorimpl(f4);
                        }
                        final WritingPage writingPage2 = writingPage;
                        final boolean z15 = z4;
                        Composer composer4 = composerStartRestartGroup;
                        final boolean z16 = z13;
                        float f5 = f3;
                        Bitmap bitmap4 = bitmap3;
                        Modifier modifier5 = modifier4;
                        SurfaceKt.m3198SurfaceT9BRK9s(modifier5, shape, jM8567getSurface0d7_KjU, 0L, 0.0f, fM8149constructorimpl, borderStrokeM919BorderStrokecXLIe8U, ComposableLambdaKt.rememberComposableLambda(169247986, true, new Function2() { // from class: com.example.xie.workbench.writing.PathPreviewKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj4, Object obj5) {
                                return PathPreviewKt.RealPathPreview$lambda$22(writingPage2, draft, z15, pathDocument, z16, paint2, bitmap3, colorMatrixColorFilter, map, borderStrokeCount, path, paint3, str, (Composer) obj4, ((Integer) obj5).intValue());
                            }
                        }, composer4, 54), composer4, ((i15 >> 9) & 14) | 12582912, 24);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        z10 = z15;
                        modifier3 = modifier5;
                        z8 = z11;
                        f2 = f5;
                        z9 = z16;
                        bitmap2 = bitmap4;
                        composer2 = composer4;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.writing.PathPreviewKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj4, Object obj5) {
                                return PathPreviewKt.RealPathPreview$lambda$23(draft, pathDocument, str, modifier3, z10, z9, z8, bitmap2, f2, i, i2, (Composer) obj4, ((Integer) obj5).intValue());
                            }
                        });
                    }
                }
                i13 |= 1572864;
                z6 = z3;
                c2 = 2;
                i9 = i2 & 128;
                if (i9 != 0) {
                    i13 |= 12582912;
                } else if ((i & 12582912) == 0) {
                    if (composerStartRestartGroup.changedInstance(bitmap)) {
                        i10 = 8388608;
                    } else {
                        i10 = 4194304;
                    }
                    i13 |= i10;
                }
                i11 = i2 & 256;
                if (i11 != 0) {
                    i13 |= 100663296;
                } else if ((i & 100663296) == 0) {
                    if (composerStartRestartGroup.changed(f)) {
                        i12 = AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
                    } else {
                        i12 = FileWorkbenchStore.MAX_BYTES;
                    }
                    i13 |= i12;
                }
                if ((i13 & 38347923) != 38347922) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (composerStartRestartGroup.shouldExecute(z7, i13 & 1)) {
                    Composer composer5 = composerStartRestartGroup;
                    composer5.skipToGroupEnd();
                    bitmap2 = bitmap;
                    z8 = z6;
                    modifier3 = modifier2;
                    f2 = f;
                    z9 = z5;
                    z10 = z4;
                    composer2 = composer5;
                } else {
                    if (i14 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i3 != 0) {
                        z4 = false;
                    }
                    if (i5 != 0) {
                        z5 = false;
                    }
                    if (i7 != 0) {
                        z11 = true;
                    } else {
                        z11 = z6;
                    }
                    if (i9 != 0) {
                        bitmap3 = null;
                    } else {
                        bitmap3 = bitmap;
                    }
                    if (i11 != 0) {
                        f3 = 0.0f;
                    } else {
                        f3 = f;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(2133416557, i13, -1, "com.example.xie.workbench.writing.RealPathPreview (PathPreview.kt:32)");
                    }
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1513920011, "CC(remember):PathPreview.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    obj = objRememberedValue;
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        Paint paint4 = new Paint(1);
                        paint4.setStyle(Paint.Style.STROKE);
                        paint4.setStrokeJoin(Paint.Join.ROUND);
                        paint4.setStrokeCap(Paint.Cap.ROUND);
                        composerStartRestartGroup.updateRememberedValue(paint4);
                        obj = paint4;
                    }
                    final Paint paint5 = (Paint) obj;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1513924596, "CC(remember):PathPreview.kt#9igjgp");
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new Paint(1);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    final Paint paint6 = (Paint) objRememberedValue2;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1513926864, "CC(remember):PathPreview.kt#9igjgp");
                    if ((234881024 & i13) == 67108864) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (z12) {
                        float fCoerceIn2 = 1.0f - (RangesKt.coerceIn(f3, 0.0f, 1.0f) * 0.9f);
                        f4 = 0.0f;
                        float[] fArr2 = new float[20];
                        fArr2[0] = fCoerceIn2;
                        fArr2[1] = 0.0f;
                        fArr2[c2] = 0.0f;
                        fArr2[3] = 0.0f;
                        fArr2[c] = 0.0f;
                        fArr2[5] = 0.0f;
                        fArr2[6] = fCoerceIn2;
                        fArr2[7] = 0.0f;
                        fArr2[8] = 0.0f;
                        fArr2[9] = 0.0f;
                        fArr2[10] = 0.0f;
                        fArr2[11] = 0.0f;
                        fArr2[12] = fCoerceIn2;
                        fArr2[13] = 0.0f;
                        fArr2[14] = 0.0f;
                        fArr2[15] = 0.0f;
                        fArr2[16] = 0.0f;
                        fArr2[17] = 0.0f;
                        fArr2[18] = 1.0f;
                        fArr2[19] = 0.0f;
                        objRememberedValue3 = new ColorMatrixColorFilter(fArr2);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    } else {
                        float fCoerceIn3 = 1.0f - (RangesKt.coerceIn(f3, 0.0f, 1.0f) * 0.9f);
                        f4 = 0.0f;
                        float[] fArr3 = new float[20];
                        fArr3[0] = fCoerceIn3;
                        fArr3[1] = 0.0f;
                        fArr3[c2] = 0.0f;
                        fArr3[3] = 0.0f;
                        fArr3[c] = 0.0f;
                        fArr3[5] = 0.0f;
                        fArr3[6] = fCoerceIn3;
                        fArr3[7] = 0.0f;
                        fArr3[8] = 0.0f;
                        fArr3[9] = 0.0f;
                        fArr3[10] = 0.0f;
                        fArr3[11] = 0.0f;
                        fArr3[12] = fCoerceIn3;
                        fArr3[13] = 0.0f;
                        fArr3[14] = 0.0f;
                        fArr3[15] = 0.0f;
                        fArr3[16] = 0.0f;
                        fArr3[17] = 0.0f;
                        fArr3[18] = 1.0f;
                        fArr3[19] = 0.0f;
                        objRememberedValue3 = new ColorMatrixColorFilter(fArr3);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    final ColorMatrixColorFilter colorMatrixColorFilter2 = (ColorMatrixColorFilter) objRememberedValue3;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    if (pathDocument != null) {
                        writingPage = null;
                    } else {
                        writingPage = null;
                    }
                    borderStrokeCount = writingPage != null ? writingPage.getBorderStrokeCount() : 0;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1513937937, "CC(remember):PathPreview.kt#9igjgp");
                    zChanged = composerStartRestartGroup.changed(writingPage);
                    int i16 = i13;
                    Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                    if (zChanged) {
                        if (writingPage != null) {
                            listEmptyList = writingPage.getStrokes();
                        } else {
                            listEmptyList = null;
                        }
                        if (listEmptyList == null) {
                            listEmptyList = CollectionsKt.emptyList();
                        }
                        List listDropLast2 = CollectionsKt.dropLast(listEmptyList, borderStrokeCount);
                        linkedHashMap = new LinkedHashMap();
                        it = listDropLast2.iterator();
                        while (it.hasNext()) {
                            Iterator it3 = it;
                            Object next2 = it3.next();
                            penStroke = (PenStroke) next2;
                            inkArgb = penStroke.getInkArgb();
                            if (inkArgb != null) {
                                argb = inkArgb.intValue();
                                z14 = z5;
                            } else {
                                z14 = z5;
                                if (penStroke.getColor() == NotePenColor.Black) {
                                    argb = ColorKt.m5420toArgb8_81llA(CloudColors.INSTANCE.m8557getInk0d7_KjU());
                                } else {
                                    argb = penStroke.getColor().getArgb();
                                }
                            }
                            numValueOf = Integer.valueOf(argb);
                            obj2 = linkedHashMap.get(numValueOf);
                            if (obj2 == null) {
                                obj2 = (List) new ArrayList();
                                linkedHashMap.put(numValueOf, obj2);
                            }
                            ((List) obj2).add(next2);
                            it = it3;
                            z5 = z14;
                        }
                        z13 = z5;
                        linkedHashMap2 = new LinkedHashMap(MapsKt.mapCapacity(linkedHashMap.size()));
                        while (r4.hasNext()) {
                            linkedHashMap2.put(entry.getKey(), previewPath((List) entry.getValue()));
                        }
                        composerStartRestartGroup.updateRememberedValue(linkedHashMap2);
                        obj3 = linkedHashMap2;
                    } else {
                        if (writingPage != null) {
                            listEmptyList = writingPage.getStrokes();
                        } else {
                            listEmptyList = null;
                        }
                        if (listEmptyList == null) {
                            listEmptyList = CollectionsKt.emptyList();
                        }
                        List listDropLast3 = CollectionsKt.dropLast(listEmptyList, borderStrokeCount);
                        linkedHashMap = new LinkedHashMap();
                        it = listDropLast3.iterator();
                        while (it.hasNext()) {
                            Iterator it4 = it;
                            Object next3 = it4.next();
                            penStroke = (PenStroke) next3;
                            inkArgb = penStroke.getInkArgb();
                            if (inkArgb != null) {
                                argb = inkArgb.intValue();
                                z14 = z5;
                            } else {
                                z14 = z5;
                                if (penStroke.getColor() == NotePenColor.Black) {
                                    argb = ColorKt.m5420toArgb8_81llA(CloudColors.INSTANCE.m8557getInk0d7_KjU());
                                } else {
                                    argb = penStroke.getColor().getArgb();
                                }
                            }
                            numValueOf = Integer.valueOf(argb);
                            obj2 = linkedHashMap.get(numValueOf);
                            if (obj2 == null) {
                                obj2 = (List) new ArrayList();
                                linkedHashMap.put(numValueOf, obj2);
                            }
                            ((List) obj2).add(next3);
                            it = it4;
                            z5 = z14;
                        }
                        z13 = z5;
                        linkedHashMap2 = new LinkedHashMap(MapsKt.mapCapacity(linkedHashMap.size()));
                        while (r4.hasNext()) {
                            linkedHashMap2.put(entry.getKey(), previewPath((List) entry.getValue()));
                        }
                        composerStartRestartGroup.updateRememberedValue(linkedHashMap2);
                        obj3 = linkedHashMap2;
                    }
                    final Map map2 = (Map) obj3;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1513946842, "CC(remember):PathPreview.kt#9igjgp");
                    zChanged2 = composerStartRestartGroup.changed(writingPage);
                    objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged2) {
                        if (writingPage != null) {
                            listEmptyList2 = writingPage.getStrokes();
                        } else {
                            listEmptyList2 = null;
                        }
                        if (listEmptyList2 == null) {
                            listEmptyList2 = CollectionsKt.emptyList();
                        }
                        objRememberedValue4 = previewPath(CollectionsKt.takeLast(listEmptyList2, borderStrokeCount));
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                    } else {
                        if (writingPage != null) {
                            listEmptyList2 = writingPage.getStrokes();
                        } else {
                            listEmptyList2 = null;
                        }
                        if (listEmptyList2 == null) {
                            listEmptyList2 = CollectionsKt.emptyList();
                        }
                        objRememberedValue4 = previewPath(CollectionsKt.takeLast(listEmptyList2, borderStrokeCount));
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                    }
                    final Path path2 = (Path) objRememberedValue4;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    if (z11) {
                        rectangleShape = RoundedCornerShapeKt.m1755RoundedCornerShape0680j_4(C1364Dp.m8149constructorimpl(10.0f));
                    } else {
                        rectangleShape = RectangleShapeKt.getRectangleShape();
                    }
                    Shape shape2 = rectangleShape;
                    cloudColors = CloudColors.INSTANCE;
                    if (z4) {
                        jM8567getSurface0d7_KjU = cloudColors.m8549getBackground0d7_KjU();
                    } else {
                        jM8567getSurface0d7_KjU = cloudColors.m8567getSurface0d7_KjU();
                    }
                    if (z11) {
                        borderStrokeM919BorderStrokecXLIe8U = BorderStrokeKt.m919BorderStrokecXLIe8U(C1364Dp.m8149constructorimpl(1.0f), CloudColors.INSTANCE.m8558getLine0d7_KjU());
                    } else {
                        borderStrokeM919BorderStrokecXLIe8U = null;
                    }
                    if (z11) {
                        fM8149constructorimpl = C1364Dp.m8149constructorimpl(2.0f);
                    } else {
                        fM8149constructorimpl = C1364Dp.m8149constructorimpl(f4);
                    }
                    final WritingPage writingPage3 = writingPage;
                    final boolean z17 = z4;
                    Composer composer6 = composerStartRestartGroup;
                    final boolean z18 = z13;
                    float f6 = f3;
                    Bitmap bitmap5 = bitmap3;
                    Modifier modifier6 = modifier4;
                    SurfaceKt.m3198SurfaceT9BRK9s(modifier6, shape2, jM8567getSurface0d7_KjU, 0L, 0.0f, fM8149constructorimpl, borderStrokeM919BorderStrokecXLIe8U, ComposableLambdaKt.rememberComposableLambda(169247986, true, new Function2() { // from class: com.example.xie.workbench.writing.PathPreviewKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj4, Object obj5) {
                            return PathPreviewKt.RealPathPreview$lambda$22(writingPage3, draft, z17, pathDocument, z18, paint5, bitmap3, colorMatrixColorFilter2, map2, borderStrokeCount, path2, paint6, str, (Composer) obj4, ((Integer) obj5).intValue());
                        }
                    }, composer6, 54), composer6, ((i16 >> 9) & 14) | 12582912, 24);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    z10 = z17;
                    modifier3 = modifier6;
                    z8 = z11;
                    f2 = f6;
                    z9 = z18;
                    bitmap2 = bitmap5;
                    composer2 = composer6;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.writing.PathPreviewKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj4, Object obj5) {
                            return PathPreviewKt.RealPathPreview$lambda$23(draft, pathDocument, str, modifier3, z10, z9, z8, bitmap2, f2, i, i2, (Composer) obj4, ((Integer) obj5).intValue());
                        }
                    });
                }
            }
            i13 |= 24576;
            z4 = z;
            i5 = i2 & 32;
            if (i5 != 0) {
                i13 |= ProfileVerifier.CompilationStatus.f218xf2722a21;
                z5 = z2;
                c = 4;
            } else {
                z5 = z2;
                c = 4;
                if ((i & ProfileVerifier.CompilationStatus.f218xf2722a21) == 0) {
                    if (composerStartRestartGroup.changed(z5)) {
                        i6 = 131072;
                    } else {
                        i6 = 65536;
                    }
                    i13 |= i6;
                }
            }
            i7 = i2 & 64;
            if (i7 != 0) {
                z6 = z3;
                if ((i & 1572864) == 0) {
                    c2 = 2;
                    if (composerStartRestartGroup.changed(z6)) {
                        i8 = 1048576;
                    } else {
                        i8 = 524288;
                    }
                    i13 |= i8;
                }
                i9 = i2 & 128;
                if (i9 != 0) {
                    i13 |= 12582912;
                } else if ((i & 12582912) == 0) {
                    if (composerStartRestartGroup.changedInstance(bitmap)) {
                        i10 = 8388608;
                    } else {
                        i10 = 4194304;
                    }
                    i13 |= i10;
                }
                i11 = i2 & 256;
                if (i11 != 0) {
                    i13 |= 100663296;
                } else if ((i & 100663296) == 0) {
                    if (composerStartRestartGroup.changed(f)) {
                        i12 = AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
                    } else {
                        i12 = FileWorkbenchStore.MAX_BYTES;
                    }
                    i13 |= i12;
                }
                if ((i13 & 38347923) != 38347922) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (composerStartRestartGroup.shouldExecute(z7, i13 & 1)) {
                    Composer composer7 = composerStartRestartGroup;
                    composer7.skipToGroupEnd();
                    bitmap2 = bitmap;
                    z8 = z6;
                    modifier3 = modifier2;
                    f2 = f;
                    z9 = z5;
                    z10 = z4;
                    composer2 = composer7;
                } else {
                    if (i14 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i3 != 0) {
                        z4 = false;
                    }
                    if (i5 != 0) {
                        z5 = false;
                    }
                    if (i7 != 0) {
                        z11 = true;
                    } else {
                        z11 = z6;
                    }
                    if (i9 != 0) {
                        bitmap3 = null;
                    } else {
                        bitmap3 = bitmap;
                    }
                    if (i11 != 0) {
                        f3 = 0.0f;
                    } else {
                        f3 = f;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(2133416557, i13, -1, "com.example.xie.workbench.writing.RealPathPreview (PathPreview.kt:32)");
                    }
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1513920011, "CC(remember):PathPreview.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    obj = objRememberedValue;
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        Paint paint7 = new Paint(1);
                        paint7.setStyle(Paint.Style.STROKE);
                        paint7.setStrokeJoin(Paint.Join.ROUND);
                        paint7.setStrokeCap(Paint.Cap.ROUND);
                        composerStartRestartGroup.updateRememberedValue(paint7);
                        obj = paint7;
                    }
                    final Paint paint8 = (Paint) obj;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1513924596, "CC(remember):PathPreview.kt#9igjgp");
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new Paint(1);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    final Paint paint9 = (Paint) objRememberedValue2;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1513926864, "CC(remember):PathPreview.kt#9igjgp");
                    if ((234881024 & i13) == 67108864) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (z12) {
                        float fCoerceIn4 = 1.0f - (RangesKt.coerceIn(f3, 0.0f, 1.0f) * 0.9f);
                        f4 = 0.0f;
                        float[] fArr4 = new float[20];
                        fArr4[0] = fCoerceIn4;
                        fArr4[1] = 0.0f;
                        fArr4[c2] = 0.0f;
                        fArr4[3] = 0.0f;
                        fArr4[c] = 0.0f;
                        fArr4[5] = 0.0f;
                        fArr4[6] = fCoerceIn4;
                        fArr4[7] = 0.0f;
                        fArr4[8] = 0.0f;
                        fArr4[9] = 0.0f;
                        fArr4[10] = 0.0f;
                        fArr4[11] = 0.0f;
                        fArr4[12] = fCoerceIn4;
                        fArr4[13] = 0.0f;
                        fArr4[14] = 0.0f;
                        fArr4[15] = 0.0f;
                        fArr4[16] = 0.0f;
                        fArr4[17] = 0.0f;
                        fArr4[18] = 1.0f;
                        fArr4[19] = 0.0f;
                        objRememberedValue3 = new ColorMatrixColorFilter(fArr4);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    } else {
                        float fCoerceIn5 = 1.0f - (RangesKt.coerceIn(f3, 0.0f, 1.0f) * 0.9f);
                        f4 = 0.0f;
                        float[] fArr5 = new float[20];
                        fArr5[0] = fCoerceIn5;
                        fArr5[1] = 0.0f;
                        fArr5[c2] = 0.0f;
                        fArr5[3] = 0.0f;
                        fArr5[c] = 0.0f;
                        fArr5[5] = 0.0f;
                        fArr5[6] = fCoerceIn5;
                        fArr5[7] = 0.0f;
                        fArr5[8] = 0.0f;
                        fArr5[9] = 0.0f;
                        fArr5[10] = 0.0f;
                        fArr5[11] = 0.0f;
                        fArr5[12] = fCoerceIn5;
                        fArr5[13] = 0.0f;
                        fArr5[14] = 0.0f;
                        fArr5[15] = 0.0f;
                        fArr5[16] = 0.0f;
                        fArr5[17] = 0.0f;
                        fArr5[18] = 1.0f;
                        fArr5[19] = 0.0f;
                        objRememberedValue3 = new ColorMatrixColorFilter(fArr5);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    final ColorMatrixColorFilter colorMatrixColorFilter3 = (ColorMatrixColorFilter) objRememberedValue3;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    if (pathDocument != null) {
                        writingPage = null;
                    } else {
                        writingPage = null;
                    }
                    borderStrokeCount = writingPage != null ? writingPage.getBorderStrokeCount() : 0;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1513937937, "CC(remember):PathPreview.kt#9igjgp");
                    zChanged = composerStartRestartGroup.changed(writingPage);
                    int i17 = i13;
                    Object objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                    if (zChanged) {
                        if (writingPage != null) {
                            listEmptyList = writingPage.getStrokes();
                        } else {
                            listEmptyList = null;
                        }
                        if (listEmptyList == null) {
                            listEmptyList = CollectionsKt.emptyList();
                        }
                        List listDropLast4 = CollectionsKt.dropLast(listEmptyList, borderStrokeCount);
                        linkedHashMap = new LinkedHashMap();
                        it = listDropLast4.iterator();
                        while (it.hasNext()) {
                            Iterator it5 = it;
                            Object next4 = it5.next();
                            penStroke = (PenStroke) next4;
                            inkArgb = penStroke.getInkArgb();
                            if (inkArgb != null) {
                                argb = inkArgb.intValue();
                                z14 = z5;
                            } else {
                                z14 = z5;
                                if (penStroke.getColor() == NotePenColor.Black) {
                                    argb = ColorKt.m5420toArgb8_81llA(CloudColors.INSTANCE.m8557getInk0d7_KjU());
                                } else {
                                    argb = penStroke.getColor().getArgb();
                                }
                            }
                            numValueOf = Integer.valueOf(argb);
                            obj2 = linkedHashMap.get(numValueOf);
                            if (obj2 == null) {
                                obj2 = (List) new ArrayList();
                                linkedHashMap.put(numValueOf, obj2);
                            }
                            ((List) obj2).add(next4);
                            it = it5;
                            z5 = z14;
                        }
                        z13 = z5;
                        linkedHashMap2 = new LinkedHashMap(MapsKt.mapCapacity(linkedHashMap.size()));
                        while (r4.hasNext()) {
                            linkedHashMap2.put(entry.getKey(), previewPath((List) entry.getValue()));
                        }
                        composerStartRestartGroup.updateRememberedValue(linkedHashMap2);
                        obj3 = linkedHashMap2;
                    } else {
                        if (writingPage != null) {
                            listEmptyList = writingPage.getStrokes();
                        } else {
                            listEmptyList = null;
                        }
                        if (listEmptyList == null) {
                            listEmptyList = CollectionsKt.emptyList();
                        }
                        List listDropLast5 = CollectionsKt.dropLast(listEmptyList, borderStrokeCount);
                        linkedHashMap = new LinkedHashMap();
                        it = listDropLast5.iterator();
                        while (it.hasNext()) {
                            Iterator it6 = it;
                            Object next5 = it6.next();
                            penStroke = (PenStroke) next5;
                            inkArgb = penStroke.getInkArgb();
                            if (inkArgb != null) {
                                argb = inkArgb.intValue();
                                z14 = z5;
                            } else {
                                z14 = z5;
                                if (penStroke.getColor() == NotePenColor.Black) {
                                    argb = ColorKt.m5420toArgb8_81llA(CloudColors.INSTANCE.m8557getInk0d7_KjU());
                                } else {
                                    argb = penStroke.getColor().getArgb();
                                }
                            }
                            numValueOf = Integer.valueOf(argb);
                            obj2 = linkedHashMap.get(numValueOf);
                            if (obj2 == null) {
                                obj2 = (List) new ArrayList();
                                linkedHashMap.put(numValueOf, obj2);
                            }
                            ((List) obj2).add(next5);
                            it = it6;
                            z5 = z14;
                        }
                        z13 = z5;
                        linkedHashMap2 = new LinkedHashMap(MapsKt.mapCapacity(linkedHashMap.size()));
                        while (r4.hasNext()) {
                            linkedHashMap2.put(entry.getKey(), previewPath((List) entry.getValue()));
                        }
                        composerStartRestartGroup.updateRememberedValue(linkedHashMap2);
                        obj3 = linkedHashMap2;
                    }
                    final Map map3 = (Map) obj3;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1513946842, "CC(remember):PathPreview.kt#9igjgp");
                    zChanged2 = composerStartRestartGroup.changed(writingPage);
                    objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged2) {
                        if (writingPage != null) {
                            listEmptyList2 = writingPage.getStrokes();
                        } else {
                            listEmptyList2 = null;
                        }
                        if (listEmptyList2 == null) {
                            listEmptyList2 = CollectionsKt.emptyList();
                        }
                        objRememberedValue4 = previewPath(CollectionsKt.takeLast(listEmptyList2, borderStrokeCount));
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                    } else {
                        if (writingPage != null) {
                            listEmptyList2 = writingPage.getStrokes();
                        } else {
                            listEmptyList2 = null;
                        }
                        if (listEmptyList2 == null) {
                            listEmptyList2 = CollectionsKt.emptyList();
                        }
                        objRememberedValue4 = previewPath(CollectionsKt.takeLast(listEmptyList2, borderStrokeCount));
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                    }
                    final Path path3 = (Path) objRememberedValue4;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    if (z11) {
                        rectangleShape = RoundedCornerShapeKt.m1755RoundedCornerShape0680j_4(C1364Dp.m8149constructorimpl(10.0f));
                    } else {
                        rectangleShape = RectangleShapeKt.getRectangleShape();
                    }
                    Shape shape3 = rectangleShape;
                    cloudColors = CloudColors.INSTANCE;
                    if (z4) {
                        jM8567getSurface0d7_KjU = cloudColors.m8549getBackground0d7_KjU();
                    } else {
                        jM8567getSurface0d7_KjU = cloudColors.m8567getSurface0d7_KjU();
                    }
                    if (z11) {
                        borderStrokeM919BorderStrokecXLIe8U = BorderStrokeKt.m919BorderStrokecXLIe8U(C1364Dp.m8149constructorimpl(1.0f), CloudColors.INSTANCE.m8558getLine0d7_KjU());
                    } else {
                        borderStrokeM919BorderStrokecXLIe8U = null;
                    }
                    if (z11) {
                        fM8149constructorimpl = C1364Dp.m8149constructorimpl(2.0f);
                    } else {
                        fM8149constructorimpl = C1364Dp.m8149constructorimpl(f4);
                    }
                    final WritingPage writingPage4 = writingPage;
                    final boolean z19 = z4;
                    Composer composer8 = composerStartRestartGroup;
                    final boolean z110 = z13;
                    float f7 = f3;
                    Bitmap bitmap6 = bitmap3;
                    Modifier modifier7 = modifier4;
                    SurfaceKt.m3198SurfaceT9BRK9s(modifier7, shape3, jM8567getSurface0d7_KjU, 0L, 0.0f, fM8149constructorimpl, borderStrokeM919BorderStrokecXLIe8U, ComposableLambdaKt.rememberComposableLambda(169247986, true, new Function2() { // from class: com.example.xie.workbench.writing.PathPreviewKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj4, Object obj5) {
                            return PathPreviewKt.RealPathPreview$lambda$22(writingPage4, draft, z19, pathDocument, z110, paint8, bitmap3, colorMatrixColorFilter3, map3, borderStrokeCount, path3, paint9, str, (Composer) obj4, ((Integer) obj5).intValue());
                        }
                    }, composer8, 54), composer8, ((i17 >> 9) & 14) | 12582912, 24);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    z10 = z19;
                    modifier3 = modifier7;
                    z8 = z11;
                    f2 = f7;
                    z9 = z110;
                    bitmap2 = bitmap6;
                    composer2 = composer8;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.writing.PathPreviewKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj4, Object obj5) {
                            return PathPreviewKt.RealPathPreview$lambda$23(draft, pathDocument, str, modifier3, z10, z9, z8, bitmap2, f2, i, i2, (Composer) obj4, ((Integer) obj5).intValue());
                        }
                    });
                }
            }
            i13 |= 1572864;
            z6 = z3;
            c2 = 2;
            i9 = i2 & 128;
            if (i9 != 0) {
                i13 |= 12582912;
            } else if ((i & 12582912) == 0) {
                if (composerStartRestartGroup.changedInstance(bitmap)) {
                    i10 = 8388608;
                } else {
                    i10 = 4194304;
                }
                i13 |= i10;
            }
            i11 = i2 & 256;
            if (i11 != 0) {
                i13 |= 100663296;
            } else if ((i & 100663296) == 0) {
                if (composerStartRestartGroup.changed(f)) {
                    i12 = AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
                } else {
                    i12 = FileWorkbenchStore.MAX_BYTES;
                }
                i13 |= i12;
            }
            if ((i13 & 38347923) != 38347922) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (composerStartRestartGroup.shouldExecute(z7, i13 & 1)) {
                Composer composer9 = composerStartRestartGroup;
                composer9.skipToGroupEnd();
                bitmap2 = bitmap;
                z8 = z6;
                modifier3 = modifier2;
                f2 = f;
                z9 = z5;
                z10 = z4;
                composer2 = composer9;
            } else {
                if (i14 != 0) {
                    modifier4 = Modifier.INSTANCE;
                } else {
                    modifier4 = modifier2;
                }
                if (i3 != 0) {
                    z4 = false;
                }
                if (i5 != 0) {
                    z5 = false;
                }
                if (i7 != 0) {
                    z11 = true;
                } else {
                    z11 = z6;
                }
                if (i9 != 0) {
                    bitmap3 = null;
                } else {
                    bitmap3 = bitmap;
                }
                if (i11 != 0) {
                    f3 = 0.0f;
                } else {
                    f3 = f;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(2133416557, i13, -1, "com.example.xie.workbench.writing.RealPathPreview (PathPreview.kt:32)");
                }
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1513920011, "CC(remember):PathPreview.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                obj = objRememberedValue;
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    Paint paint10 = new Paint(1);
                    paint10.setStyle(Paint.Style.STROKE);
                    paint10.setStrokeJoin(Paint.Join.ROUND);
                    paint10.setStrokeCap(Paint.Cap.ROUND);
                    composerStartRestartGroup.updateRememberedValue(paint10);
                    obj = paint10;
                }
                final Paint paint11 = (Paint) obj;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1513924596, "CC(remember):PathPreview.kt#9igjgp");
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Paint(1);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                final Paint paint12 = (Paint) objRememberedValue2;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1513926864, "CC(remember):PathPreview.kt#9igjgp");
                if ((234881024 & i13) == 67108864) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (z12) {
                    float fCoerceIn6 = 1.0f - (RangesKt.coerceIn(f3, 0.0f, 1.0f) * 0.9f);
                    f4 = 0.0f;
                    float[] fArr6 = new float[20];
                    fArr6[0] = fCoerceIn6;
                    fArr6[1] = 0.0f;
                    fArr6[c2] = 0.0f;
                    fArr6[3] = 0.0f;
                    fArr6[c] = 0.0f;
                    fArr6[5] = 0.0f;
                    fArr6[6] = fCoerceIn6;
                    fArr6[7] = 0.0f;
                    fArr6[8] = 0.0f;
                    fArr6[9] = 0.0f;
                    fArr6[10] = 0.0f;
                    fArr6[11] = 0.0f;
                    fArr6[12] = fCoerceIn6;
                    fArr6[13] = 0.0f;
                    fArr6[14] = 0.0f;
                    fArr6[15] = 0.0f;
                    fArr6[16] = 0.0f;
                    fArr6[17] = 0.0f;
                    fArr6[18] = 1.0f;
                    fArr6[19] = 0.0f;
                    objRememberedValue3 = new ColorMatrixColorFilter(fArr6);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                } else {
                    float fCoerceIn7 = 1.0f - (RangesKt.coerceIn(f3, 0.0f, 1.0f) * 0.9f);
                    f4 = 0.0f;
                    float[] fArr7 = new float[20];
                    fArr7[0] = fCoerceIn7;
                    fArr7[1] = 0.0f;
                    fArr7[c2] = 0.0f;
                    fArr7[3] = 0.0f;
                    fArr7[c] = 0.0f;
                    fArr7[5] = 0.0f;
                    fArr7[6] = fCoerceIn7;
                    fArr7[7] = 0.0f;
                    fArr7[8] = 0.0f;
                    fArr7[9] = 0.0f;
                    fArr7[10] = 0.0f;
                    fArr7[11] = 0.0f;
                    fArr7[12] = fCoerceIn7;
                    fArr7[13] = 0.0f;
                    fArr7[14] = 0.0f;
                    fArr7[15] = 0.0f;
                    fArr7[16] = 0.0f;
                    fArr7[17] = 0.0f;
                    fArr7[18] = 1.0f;
                    fArr7[19] = 0.0f;
                    objRememberedValue3 = new ColorMatrixColorFilter(fArr7);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                final ColorMatrixColorFilter colorMatrixColorFilter4 = (ColorMatrixColorFilter) objRememberedValue3;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (pathDocument != null) {
                    writingPage = null;
                } else {
                    writingPage = null;
                }
                borderStrokeCount = writingPage != null ? writingPage.getBorderStrokeCount() : 0;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1513937937, "CC(remember):PathPreview.kt#9igjgp");
                zChanged = composerStartRestartGroup.changed(writingPage);
                int i18 = i13;
                Object objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                if (zChanged) {
                    if (writingPage != null) {
                        listEmptyList = writingPage.getStrokes();
                    } else {
                        listEmptyList = null;
                    }
                    if (listEmptyList == null) {
                        listEmptyList = CollectionsKt.emptyList();
                    }
                    List listDropLast6 = CollectionsKt.dropLast(listEmptyList, borderStrokeCount);
                    linkedHashMap = new LinkedHashMap();
                    it = listDropLast6.iterator();
                    while (it.hasNext()) {
                        Iterator it7 = it;
                        Object next6 = it7.next();
                        penStroke = (PenStroke) next6;
                        inkArgb = penStroke.getInkArgb();
                        if (inkArgb != null) {
                            argb = inkArgb.intValue();
                            z14 = z5;
                        } else {
                            z14 = z5;
                            if (penStroke.getColor() == NotePenColor.Black) {
                                argb = ColorKt.m5420toArgb8_81llA(CloudColors.INSTANCE.m8557getInk0d7_KjU());
                            } else {
                                argb = penStroke.getColor().getArgb();
                            }
                        }
                        numValueOf = Integer.valueOf(argb);
                        obj2 = linkedHashMap.get(numValueOf);
                        if (obj2 == null) {
                            obj2 = (List) new ArrayList();
                            linkedHashMap.put(numValueOf, obj2);
                        }
                        ((List) obj2).add(next6);
                        it = it7;
                        z5 = z14;
                    }
                    z13 = z5;
                    linkedHashMap2 = new LinkedHashMap(MapsKt.mapCapacity(linkedHashMap.size()));
                    while (r4.hasNext()) {
                        linkedHashMap2.put(entry.getKey(), previewPath((List) entry.getValue()));
                    }
                    composerStartRestartGroup.updateRememberedValue(linkedHashMap2);
                    obj3 = linkedHashMap2;
                } else {
                    if (writingPage != null) {
                        listEmptyList = writingPage.getStrokes();
                    } else {
                        listEmptyList = null;
                    }
                    if (listEmptyList == null) {
                        listEmptyList = CollectionsKt.emptyList();
                    }
                    List listDropLast7 = CollectionsKt.dropLast(listEmptyList, borderStrokeCount);
                    linkedHashMap = new LinkedHashMap();
                    it = listDropLast7.iterator();
                    while (it.hasNext()) {
                        Iterator it8 = it;
                        Object next7 = it8.next();
                        penStroke = (PenStroke) next7;
                        inkArgb = penStroke.getInkArgb();
                        if (inkArgb != null) {
                            argb = inkArgb.intValue();
                            z14 = z5;
                        } else {
                            z14 = z5;
                            if (penStroke.getColor() == NotePenColor.Black) {
                                argb = ColorKt.m5420toArgb8_81llA(CloudColors.INSTANCE.m8557getInk0d7_KjU());
                            } else {
                                argb = penStroke.getColor().getArgb();
                            }
                        }
                        numValueOf = Integer.valueOf(argb);
                        obj2 = linkedHashMap.get(numValueOf);
                        if (obj2 == null) {
                            obj2 = (List) new ArrayList();
                            linkedHashMap.put(numValueOf, obj2);
                        }
                        ((List) obj2).add(next7);
                        it = it8;
                        z5 = z14;
                    }
                    z13 = z5;
                    linkedHashMap2 = new LinkedHashMap(MapsKt.mapCapacity(linkedHashMap.size()));
                    while (r4.hasNext()) {
                        linkedHashMap2.put(entry.getKey(), previewPath((List) entry.getValue()));
                    }
                    composerStartRestartGroup.updateRememberedValue(linkedHashMap2);
                    obj3 = linkedHashMap2;
                }
                final Map map4 = (Map) obj3;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1513946842, "CC(remember):PathPreview.kt#9igjgp");
                zChanged2 = composerStartRestartGroup.changed(writingPage);
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (!zChanged2) {
                    if (writingPage != null) {
                        listEmptyList2 = writingPage.getStrokes();
                    } else {
                        listEmptyList2 = null;
                    }
                    if (listEmptyList2 == null) {
                        listEmptyList2 = CollectionsKt.emptyList();
                    }
                    objRememberedValue4 = previewPath(CollectionsKt.takeLast(listEmptyList2, borderStrokeCount));
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                } else {
                    if (writingPage != null) {
                        listEmptyList2 = writingPage.getStrokes();
                    } else {
                        listEmptyList2 = null;
                    }
                    if (listEmptyList2 == null) {
                        listEmptyList2 = CollectionsKt.emptyList();
                    }
                    objRememberedValue4 = previewPath(CollectionsKt.takeLast(listEmptyList2, borderStrokeCount));
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                final Path path4 = (Path) objRememberedValue4;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (z11) {
                    rectangleShape = RoundedCornerShapeKt.m1755RoundedCornerShape0680j_4(C1364Dp.m8149constructorimpl(10.0f));
                } else {
                    rectangleShape = RectangleShapeKt.getRectangleShape();
                }
                Shape shape4 = rectangleShape;
                cloudColors = CloudColors.INSTANCE;
                if (z4) {
                    jM8567getSurface0d7_KjU = cloudColors.m8549getBackground0d7_KjU();
                } else {
                    jM8567getSurface0d7_KjU = cloudColors.m8567getSurface0d7_KjU();
                }
                if (z11) {
                    borderStrokeM919BorderStrokecXLIe8U = BorderStrokeKt.m919BorderStrokecXLIe8U(C1364Dp.m8149constructorimpl(1.0f), CloudColors.INSTANCE.m8558getLine0d7_KjU());
                } else {
                    borderStrokeM919BorderStrokecXLIe8U = null;
                }
                if (z11) {
                    fM8149constructorimpl = C1364Dp.m8149constructorimpl(2.0f);
                } else {
                    fM8149constructorimpl = C1364Dp.m8149constructorimpl(f4);
                }
                final WritingPage writingPage5 = writingPage;
                final boolean z111 = z4;
                Composer composer10 = composerStartRestartGroup;
                final boolean z112 = z13;
                float f8 = f3;
                Bitmap bitmap7 = bitmap3;
                Modifier modifier8 = modifier4;
                SurfaceKt.m3198SurfaceT9BRK9s(modifier8, shape4, jM8567getSurface0d7_KjU, 0L, 0.0f, fM8149constructorimpl, borderStrokeM919BorderStrokecXLIe8U, ComposableLambdaKt.rememberComposableLambda(169247986, true, new Function2() { // from class: com.example.xie.workbench.writing.PathPreviewKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj4, Object obj5) {
                        return PathPreviewKt.RealPathPreview$lambda$22(writingPage5, draft, z111, pathDocument, z112, paint11, bitmap3, colorMatrixColorFilter4, map4, borderStrokeCount, path4, paint12, str, (Composer) obj4, ((Integer) obj5).intValue());
                    }
                }, composer10, 54), composer10, ((i18 >> 9) & 14) | 12582912, 24);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z10 = z111;
                modifier3 = modifier8;
                z8 = z11;
                f2 = f8;
                z9 = z112;
                bitmap2 = bitmap7;
                composer2 = composer10;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.writing.PathPreviewKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj4, Object obj5) {
                        return PathPreviewKt.RealPathPreview$lambda$23(draft, pathDocument, str, modifier3, z10, z9, z8, bitmap2, f2, i, i2, (Composer) obj4, ((Integer) obj5).intValue());
                    }
                });
            }
        }
        i13 |= 3072;
        modifier2 = modifier;
        i3 = i2 & 16;
        if (i3 != 0) {
            if ((i & 24576) == 0) {
                z4 = z;
                if (composerStartRestartGroup.changed(z4)) {
                    i4 = 16384;
                } else {
                    i4 = 8192;
                }
                i13 |= i4;
            }
            i5 = i2 & 32;
            if (i5 != 0) {
                i13 |= ProfileVerifier.CompilationStatus.f218xf2722a21;
                z5 = z2;
                c = 4;
            } else {
                z5 = z2;
                c = 4;
                if ((i & ProfileVerifier.CompilationStatus.f218xf2722a21) == 0) {
                    if (composerStartRestartGroup.changed(z5)) {
                        i6 = 131072;
                    } else {
                        i6 = 65536;
                    }
                    i13 |= i6;
                }
            }
            i7 = i2 & 64;
            if (i7 != 0) {
                z6 = z3;
                if ((i & 1572864) == 0) {
                    c2 = 2;
                    if (composerStartRestartGroup.changed(z6)) {
                        i8 = 1048576;
                    } else {
                        i8 = 524288;
                    }
                    i13 |= i8;
                }
                i9 = i2 & 128;
                if (i9 != 0) {
                    i13 |= 12582912;
                } else if ((i & 12582912) == 0) {
                    if (composerStartRestartGroup.changedInstance(bitmap)) {
                        i10 = 8388608;
                    } else {
                        i10 = 4194304;
                    }
                    i13 |= i10;
                }
                i11 = i2 & 256;
                if (i11 != 0) {
                    i13 |= 100663296;
                } else if ((i & 100663296) == 0) {
                    if (composerStartRestartGroup.changed(f)) {
                        i12 = AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
                    } else {
                        i12 = FileWorkbenchStore.MAX_BYTES;
                    }
                    i13 |= i12;
                }
                if ((i13 & 38347923) != 38347922) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (composerStartRestartGroup.shouldExecute(z7, i13 & 1)) {
                    Composer composer11 = composerStartRestartGroup;
                    composer11.skipToGroupEnd();
                    bitmap2 = bitmap;
                    z8 = z6;
                    modifier3 = modifier2;
                    f2 = f;
                    z9 = z5;
                    z10 = z4;
                    composer2 = composer11;
                } else {
                    if (i14 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i3 != 0) {
                        z4 = false;
                    }
                    if (i5 != 0) {
                        z5 = false;
                    }
                    if (i7 != 0) {
                        z11 = true;
                    } else {
                        z11 = z6;
                    }
                    if (i9 != 0) {
                        bitmap3 = null;
                    } else {
                        bitmap3 = bitmap;
                    }
                    if (i11 != 0) {
                        f3 = 0.0f;
                    } else {
                        f3 = f;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(2133416557, i13, -1, "com.example.xie.workbench.writing.RealPathPreview (PathPreview.kt:32)");
                    }
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1513920011, "CC(remember):PathPreview.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    obj = objRememberedValue;
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        Paint paint13 = new Paint(1);
                        paint13.setStyle(Paint.Style.STROKE);
                        paint13.setStrokeJoin(Paint.Join.ROUND);
                        paint13.setStrokeCap(Paint.Cap.ROUND);
                        composerStartRestartGroup.updateRememberedValue(paint13);
                        obj = paint13;
                    }
                    final Paint paint14 = (Paint) obj;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1513924596, "CC(remember):PathPreview.kt#9igjgp");
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new Paint(1);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    final Paint paint15 = (Paint) objRememberedValue2;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1513926864, "CC(remember):PathPreview.kt#9igjgp");
                    if ((234881024 & i13) == 67108864) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (z12) {
                        float fCoerceIn8 = 1.0f - (RangesKt.coerceIn(f3, 0.0f, 1.0f) * 0.9f);
                        f4 = 0.0f;
                        float[] fArr8 = new float[20];
                        fArr8[0] = fCoerceIn8;
                        fArr8[1] = 0.0f;
                        fArr8[c2] = 0.0f;
                        fArr8[3] = 0.0f;
                        fArr8[c] = 0.0f;
                        fArr8[5] = 0.0f;
                        fArr8[6] = fCoerceIn8;
                        fArr8[7] = 0.0f;
                        fArr8[8] = 0.0f;
                        fArr8[9] = 0.0f;
                        fArr8[10] = 0.0f;
                        fArr8[11] = 0.0f;
                        fArr8[12] = fCoerceIn8;
                        fArr8[13] = 0.0f;
                        fArr8[14] = 0.0f;
                        fArr8[15] = 0.0f;
                        fArr8[16] = 0.0f;
                        fArr8[17] = 0.0f;
                        fArr8[18] = 1.0f;
                        fArr8[19] = 0.0f;
                        objRememberedValue3 = new ColorMatrixColorFilter(fArr8);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    } else {
                        float fCoerceIn9 = 1.0f - (RangesKt.coerceIn(f3, 0.0f, 1.0f) * 0.9f);
                        f4 = 0.0f;
                        float[] fArr9 = new float[20];
                        fArr9[0] = fCoerceIn9;
                        fArr9[1] = 0.0f;
                        fArr9[c2] = 0.0f;
                        fArr9[3] = 0.0f;
                        fArr9[c] = 0.0f;
                        fArr9[5] = 0.0f;
                        fArr9[6] = fCoerceIn9;
                        fArr9[7] = 0.0f;
                        fArr9[8] = 0.0f;
                        fArr9[9] = 0.0f;
                        fArr9[10] = 0.0f;
                        fArr9[11] = 0.0f;
                        fArr9[12] = fCoerceIn9;
                        fArr9[13] = 0.0f;
                        fArr9[14] = 0.0f;
                        fArr9[15] = 0.0f;
                        fArr9[16] = 0.0f;
                        fArr9[17] = 0.0f;
                        fArr9[18] = 1.0f;
                        fArr9[19] = 0.0f;
                        objRememberedValue3 = new ColorMatrixColorFilter(fArr9);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    final ColorMatrixColorFilter colorMatrixColorFilter5 = (ColorMatrixColorFilter) objRememberedValue3;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    if (pathDocument != null) {
                        writingPage = null;
                    } else {
                        writingPage = null;
                    }
                    borderStrokeCount = writingPage != null ? writingPage.getBorderStrokeCount() : 0;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1513937937, "CC(remember):PathPreview.kt#9igjgp");
                    zChanged = composerStartRestartGroup.changed(writingPage);
                    int i19 = i13;
                    Object objRememberedValue9 = composerStartRestartGroup.rememberedValue();
                    if (zChanged) {
                        if (writingPage != null) {
                            listEmptyList = writingPage.getStrokes();
                        } else {
                            listEmptyList = null;
                        }
                        if (listEmptyList == null) {
                            listEmptyList = CollectionsKt.emptyList();
                        }
                        List listDropLast8 = CollectionsKt.dropLast(listEmptyList, borderStrokeCount);
                        linkedHashMap = new LinkedHashMap();
                        it = listDropLast8.iterator();
                        while (it.hasNext()) {
                            Iterator it9 = it;
                            Object next8 = it9.next();
                            penStroke = (PenStroke) next8;
                            inkArgb = penStroke.getInkArgb();
                            if (inkArgb != null) {
                                argb = inkArgb.intValue();
                                z14 = z5;
                            } else {
                                z14 = z5;
                                if (penStroke.getColor() == NotePenColor.Black) {
                                    argb = ColorKt.m5420toArgb8_81llA(CloudColors.INSTANCE.m8557getInk0d7_KjU());
                                } else {
                                    argb = penStroke.getColor().getArgb();
                                }
                            }
                            numValueOf = Integer.valueOf(argb);
                            obj2 = linkedHashMap.get(numValueOf);
                            if (obj2 == null) {
                                obj2 = (List) new ArrayList();
                                linkedHashMap.put(numValueOf, obj2);
                            }
                            ((List) obj2).add(next8);
                            it = it9;
                            z5 = z14;
                        }
                        z13 = z5;
                        linkedHashMap2 = new LinkedHashMap(MapsKt.mapCapacity(linkedHashMap.size()));
                        while (r4.hasNext()) {
                            linkedHashMap2.put(entry.getKey(), previewPath((List) entry.getValue()));
                        }
                        composerStartRestartGroup.updateRememberedValue(linkedHashMap2);
                        obj3 = linkedHashMap2;
                    } else {
                        if (writingPage != null) {
                            listEmptyList = writingPage.getStrokes();
                        } else {
                            listEmptyList = null;
                        }
                        if (listEmptyList == null) {
                            listEmptyList = CollectionsKt.emptyList();
                        }
                        List listDropLast9 = CollectionsKt.dropLast(listEmptyList, borderStrokeCount);
                        linkedHashMap = new LinkedHashMap();
                        it = listDropLast9.iterator();
                        while (it.hasNext()) {
                            Iterator it10 = it;
                            Object next9 = it10.next();
                            penStroke = (PenStroke) next9;
                            inkArgb = penStroke.getInkArgb();
                            if (inkArgb != null) {
                                argb = inkArgb.intValue();
                                z14 = z5;
                            } else {
                                z14 = z5;
                                if (penStroke.getColor() == NotePenColor.Black) {
                                    argb = ColorKt.m5420toArgb8_81llA(CloudColors.INSTANCE.m8557getInk0d7_KjU());
                                } else {
                                    argb = penStroke.getColor().getArgb();
                                }
                            }
                            numValueOf = Integer.valueOf(argb);
                            obj2 = linkedHashMap.get(numValueOf);
                            if (obj2 == null) {
                                obj2 = (List) new ArrayList();
                                linkedHashMap.put(numValueOf, obj2);
                            }
                            ((List) obj2).add(next9);
                            it = it10;
                            z5 = z14;
                        }
                        z13 = z5;
                        linkedHashMap2 = new LinkedHashMap(MapsKt.mapCapacity(linkedHashMap.size()));
                        while (r4.hasNext()) {
                            linkedHashMap2.put(entry.getKey(), previewPath((List) entry.getValue()));
                        }
                        composerStartRestartGroup.updateRememberedValue(linkedHashMap2);
                        obj3 = linkedHashMap2;
                    }
                    final Map map5 = (Map) obj3;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1513946842, "CC(remember):PathPreview.kt#9igjgp");
                    zChanged2 = composerStartRestartGroup.changed(writingPage);
                    objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged2) {
                        if (writingPage != null) {
                            listEmptyList2 = writingPage.getStrokes();
                        } else {
                            listEmptyList2 = null;
                        }
                        if (listEmptyList2 == null) {
                            listEmptyList2 = CollectionsKt.emptyList();
                        }
                        objRememberedValue4 = previewPath(CollectionsKt.takeLast(listEmptyList2, borderStrokeCount));
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                    } else {
                        if (writingPage != null) {
                            listEmptyList2 = writingPage.getStrokes();
                        } else {
                            listEmptyList2 = null;
                        }
                        if (listEmptyList2 == null) {
                            listEmptyList2 = CollectionsKt.emptyList();
                        }
                        objRememberedValue4 = previewPath(CollectionsKt.takeLast(listEmptyList2, borderStrokeCount));
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                    }
                    final Path path5 = (Path) objRememberedValue4;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    if (z11) {
                        rectangleShape = RoundedCornerShapeKt.m1755RoundedCornerShape0680j_4(C1364Dp.m8149constructorimpl(10.0f));
                    } else {
                        rectangleShape = RectangleShapeKt.getRectangleShape();
                    }
                    Shape shape5 = rectangleShape;
                    cloudColors = CloudColors.INSTANCE;
                    if (z4) {
                        jM8567getSurface0d7_KjU = cloudColors.m8549getBackground0d7_KjU();
                    } else {
                        jM8567getSurface0d7_KjU = cloudColors.m8567getSurface0d7_KjU();
                    }
                    if (z11) {
                        borderStrokeM919BorderStrokecXLIe8U = BorderStrokeKt.m919BorderStrokecXLIe8U(C1364Dp.m8149constructorimpl(1.0f), CloudColors.INSTANCE.m8558getLine0d7_KjU());
                    } else {
                        borderStrokeM919BorderStrokecXLIe8U = null;
                    }
                    if (z11) {
                        fM8149constructorimpl = C1364Dp.m8149constructorimpl(2.0f);
                    } else {
                        fM8149constructorimpl = C1364Dp.m8149constructorimpl(f4);
                    }
                    final WritingPage writingPage6 = writingPage;
                    final boolean z113 = z4;
                    Composer composer12 = composerStartRestartGroup;
                    final boolean z114 = z13;
                    float f9 = f3;
                    Bitmap bitmap8 = bitmap3;
                    Modifier modifier9 = modifier4;
                    SurfaceKt.m3198SurfaceT9BRK9s(modifier9, shape5, jM8567getSurface0d7_KjU, 0L, 0.0f, fM8149constructorimpl, borderStrokeM919BorderStrokecXLIe8U, ComposableLambdaKt.rememberComposableLambda(169247986, true, new Function2() { // from class: com.example.xie.workbench.writing.PathPreviewKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj4, Object obj5) {
                            return PathPreviewKt.RealPathPreview$lambda$22(writingPage6, draft, z113, pathDocument, z114, paint14, bitmap3, colorMatrixColorFilter5, map5, borderStrokeCount, path5, paint15, str, (Composer) obj4, ((Integer) obj5).intValue());
                        }
                    }, composer12, 54), composer12, ((i19 >> 9) & 14) | 12582912, 24);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    z10 = z113;
                    modifier3 = modifier9;
                    z8 = z11;
                    f2 = f9;
                    z9 = z114;
                    bitmap2 = bitmap8;
                    composer2 = composer12;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.writing.PathPreviewKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj4, Object obj5) {
                            return PathPreviewKt.RealPathPreview$lambda$23(draft, pathDocument, str, modifier3, z10, z9, z8, bitmap2, f2, i, i2, (Composer) obj4, ((Integer) obj5).intValue());
                        }
                    });
                }
            }
            i13 |= 1572864;
            z6 = z3;
            c2 = 2;
            i9 = i2 & 128;
            if (i9 != 0) {
                i13 |= 12582912;
            } else if ((i & 12582912) == 0) {
                if (composerStartRestartGroup.changedInstance(bitmap)) {
                    i10 = 8388608;
                } else {
                    i10 = 4194304;
                }
                i13 |= i10;
            }
            i11 = i2 & 256;
            if (i11 != 0) {
                i13 |= 100663296;
            } else if ((i & 100663296) == 0) {
                if (composerStartRestartGroup.changed(f)) {
                    i12 = AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
                } else {
                    i12 = FileWorkbenchStore.MAX_BYTES;
                }
                i13 |= i12;
            }
            if ((i13 & 38347923) != 38347922) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (composerStartRestartGroup.shouldExecute(z7, i13 & 1)) {
                Composer composer13 = composerStartRestartGroup;
                composer13.skipToGroupEnd();
                bitmap2 = bitmap;
                z8 = z6;
                modifier3 = modifier2;
                f2 = f;
                z9 = z5;
                z10 = z4;
                composer2 = composer13;
            } else {
                if (i14 != 0) {
                    modifier4 = Modifier.INSTANCE;
                } else {
                    modifier4 = modifier2;
                }
                if (i3 != 0) {
                    z4 = false;
                }
                if (i5 != 0) {
                    z5 = false;
                }
                if (i7 != 0) {
                    z11 = true;
                } else {
                    z11 = z6;
                }
                if (i9 != 0) {
                    bitmap3 = null;
                } else {
                    bitmap3 = bitmap;
                }
                if (i11 != 0) {
                    f3 = 0.0f;
                } else {
                    f3 = f;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(2133416557, i13, -1, "com.example.xie.workbench.writing.RealPathPreview (PathPreview.kt:32)");
                }
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1513920011, "CC(remember):PathPreview.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                obj = objRememberedValue;
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    Paint paint16 = new Paint(1);
                    paint16.setStyle(Paint.Style.STROKE);
                    paint16.setStrokeJoin(Paint.Join.ROUND);
                    paint16.setStrokeCap(Paint.Cap.ROUND);
                    composerStartRestartGroup.updateRememberedValue(paint16);
                    obj = paint16;
                }
                final Paint paint17 = (Paint) obj;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1513924596, "CC(remember):PathPreview.kt#9igjgp");
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Paint(1);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                final Paint paint18 = (Paint) objRememberedValue2;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1513926864, "CC(remember):PathPreview.kt#9igjgp");
                if ((234881024 & i13) == 67108864) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (z12) {
                    float fCoerceIn10 = 1.0f - (RangesKt.coerceIn(f3, 0.0f, 1.0f) * 0.9f);
                    f4 = 0.0f;
                    float[] fArr10 = new float[20];
                    fArr10[0] = fCoerceIn10;
                    fArr10[1] = 0.0f;
                    fArr10[c2] = 0.0f;
                    fArr10[3] = 0.0f;
                    fArr10[c] = 0.0f;
                    fArr10[5] = 0.0f;
                    fArr10[6] = fCoerceIn10;
                    fArr10[7] = 0.0f;
                    fArr10[8] = 0.0f;
                    fArr10[9] = 0.0f;
                    fArr10[10] = 0.0f;
                    fArr10[11] = 0.0f;
                    fArr10[12] = fCoerceIn10;
                    fArr10[13] = 0.0f;
                    fArr10[14] = 0.0f;
                    fArr10[15] = 0.0f;
                    fArr10[16] = 0.0f;
                    fArr10[17] = 0.0f;
                    fArr10[18] = 1.0f;
                    fArr10[19] = 0.0f;
                    objRememberedValue3 = new ColorMatrixColorFilter(fArr10);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                } else {
                    float fCoerceIn11 = 1.0f - (RangesKt.coerceIn(f3, 0.0f, 1.0f) * 0.9f);
                    f4 = 0.0f;
                    float[] fArr11 = new float[20];
                    fArr11[0] = fCoerceIn11;
                    fArr11[1] = 0.0f;
                    fArr11[c2] = 0.0f;
                    fArr11[3] = 0.0f;
                    fArr11[c] = 0.0f;
                    fArr11[5] = 0.0f;
                    fArr11[6] = fCoerceIn11;
                    fArr11[7] = 0.0f;
                    fArr11[8] = 0.0f;
                    fArr11[9] = 0.0f;
                    fArr11[10] = 0.0f;
                    fArr11[11] = 0.0f;
                    fArr11[12] = fCoerceIn11;
                    fArr11[13] = 0.0f;
                    fArr11[14] = 0.0f;
                    fArr11[15] = 0.0f;
                    fArr11[16] = 0.0f;
                    fArr11[17] = 0.0f;
                    fArr11[18] = 1.0f;
                    fArr11[19] = 0.0f;
                    objRememberedValue3 = new ColorMatrixColorFilter(fArr11);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                final ColorMatrixColorFilter colorMatrixColorFilter6 = (ColorMatrixColorFilter) objRememberedValue3;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (pathDocument != null) {
                    writingPage = null;
                } else {
                    writingPage = null;
                }
                borderStrokeCount = writingPage != null ? writingPage.getBorderStrokeCount() : 0;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1513937937, "CC(remember):PathPreview.kt#9igjgp");
                zChanged = composerStartRestartGroup.changed(writingPage);
                int i110 = i13;
                Object objRememberedValue10 = composerStartRestartGroup.rememberedValue();
                if (zChanged) {
                    if (writingPage != null) {
                        listEmptyList = writingPage.getStrokes();
                    } else {
                        listEmptyList = null;
                    }
                    if (listEmptyList == null) {
                        listEmptyList = CollectionsKt.emptyList();
                    }
                    List listDropLast10 = CollectionsKt.dropLast(listEmptyList, borderStrokeCount);
                    linkedHashMap = new LinkedHashMap();
                    it = listDropLast10.iterator();
                    while (it.hasNext()) {
                        Iterator it11 = it;
                        Object next10 = it11.next();
                        penStroke = (PenStroke) next10;
                        inkArgb = penStroke.getInkArgb();
                        if (inkArgb != null) {
                            argb = inkArgb.intValue();
                            z14 = z5;
                        } else {
                            z14 = z5;
                            if (penStroke.getColor() == NotePenColor.Black) {
                                argb = ColorKt.m5420toArgb8_81llA(CloudColors.INSTANCE.m8557getInk0d7_KjU());
                            } else {
                                argb = penStroke.getColor().getArgb();
                            }
                        }
                        numValueOf = Integer.valueOf(argb);
                        obj2 = linkedHashMap.get(numValueOf);
                        if (obj2 == null) {
                            obj2 = (List) new ArrayList();
                            linkedHashMap.put(numValueOf, obj2);
                        }
                        ((List) obj2).add(next10);
                        it = it11;
                        z5 = z14;
                    }
                    z13 = z5;
                    linkedHashMap2 = new LinkedHashMap(MapsKt.mapCapacity(linkedHashMap.size()));
                    while (r4.hasNext()) {
                        linkedHashMap2.put(entry.getKey(), previewPath((List) entry.getValue()));
                    }
                    composerStartRestartGroup.updateRememberedValue(linkedHashMap2);
                    obj3 = linkedHashMap2;
                } else {
                    if (writingPage != null) {
                        listEmptyList = writingPage.getStrokes();
                    } else {
                        listEmptyList = null;
                    }
                    if (listEmptyList == null) {
                        listEmptyList = CollectionsKt.emptyList();
                    }
                    List listDropLast11 = CollectionsKt.dropLast(listEmptyList, borderStrokeCount);
                    linkedHashMap = new LinkedHashMap();
                    it = listDropLast11.iterator();
                    while (it.hasNext()) {
                        Iterator it12 = it;
                        Object next11 = it12.next();
                        penStroke = (PenStroke) next11;
                        inkArgb = penStroke.getInkArgb();
                        if (inkArgb != null) {
                            argb = inkArgb.intValue();
                            z14 = z5;
                        } else {
                            z14 = z5;
                            if (penStroke.getColor() == NotePenColor.Black) {
                                argb = ColorKt.m5420toArgb8_81llA(CloudColors.INSTANCE.m8557getInk0d7_KjU());
                            } else {
                                argb = penStroke.getColor().getArgb();
                            }
                        }
                        numValueOf = Integer.valueOf(argb);
                        obj2 = linkedHashMap.get(numValueOf);
                        if (obj2 == null) {
                            obj2 = (List) new ArrayList();
                            linkedHashMap.put(numValueOf, obj2);
                        }
                        ((List) obj2).add(next11);
                        it = it12;
                        z5 = z14;
                    }
                    z13 = z5;
                    linkedHashMap2 = new LinkedHashMap(MapsKt.mapCapacity(linkedHashMap.size()));
                    while (r4.hasNext()) {
                        linkedHashMap2.put(entry.getKey(), previewPath((List) entry.getValue()));
                    }
                    composerStartRestartGroup.updateRememberedValue(linkedHashMap2);
                    obj3 = linkedHashMap2;
                }
                final Map map6 = (Map) obj3;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1513946842, "CC(remember):PathPreview.kt#9igjgp");
                zChanged2 = composerStartRestartGroup.changed(writingPage);
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (!zChanged2) {
                    if (writingPage != null) {
                        listEmptyList2 = writingPage.getStrokes();
                    } else {
                        listEmptyList2 = null;
                    }
                    if (listEmptyList2 == null) {
                        listEmptyList2 = CollectionsKt.emptyList();
                    }
                    objRememberedValue4 = previewPath(CollectionsKt.takeLast(listEmptyList2, borderStrokeCount));
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                } else {
                    if (writingPage != null) {
                        listEmptyList2 = writingPage.getStrokes();
                    } else {
                        listEmptyList2 = null;
                    }
                    if (listEmptyList2 == null) {
                        listEmptyList2 = CollectionsKt.emptyList();
                    }
                    objRememberedValue4 = previewPath(CollectionsKt.takeLast(listEmptyList2, borderStrokeCount));
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                final Path path6 = (Path) objRememberedValue4;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (z11) {
                    rectangleShape = RoundedCornerShapeKt.m1755RoundedCornerShape0680j_4(C1364Dp.m8149constructorimpl(10.0f));
                } else {
                    rectangleShape = RectangleShapeKt.getRectangleShape();
                }
                Shape shape6 = rectangleShape;
                cloudColors = CloudColors.INSTANCE;
                if (z4) {
                    jM8567getSurface0d7_KjU = cloudColors.m8549getBackground0d7_KjU();
                } else {
                    jM8567getSurface0d7_KjU = cloudColors.m8567getSurface0d7_KjU();
                }
                if (z11) {
                    borderStrokeM919BorderStrokecXLIe8U = BorderStrokeKt.m919BorderStrokecXLIe8U(C1364Dp.m8149constructorimpl(1.0f), CloudColors.INSTANCE.m8558getLine0d7_KjU());
                } else {
                    borderStrokeM919BorderStrokecXLIe8U = null;
                }
                if (z11) {
                    fM8149constructorimpl = C1364Dp.m8149constructorimpl(2.0f);
                } else {
                    fM8149constructorimpl = C1364Dp.m8149constructorimpl(f4);
                }
                final WritingPage writingPage7 = writingPage;
                final boolean z115 = z4;
                Composer composer14 = composerStartRestartGroup;
                final boolean z116 = z13;
                float f10 = f3;
                Bitmap bitmap9 = bitmap3;
                Modifier modifier10 = modifier4;
                SurfaceKt.m3198SurfaceT9BRK9s(modifier10, shape6, jM8567getSurface0d7_KjU, 0L, 0.0f, fM8149constructorimpl, borderStrokeM919BorderStrokecXLIe8U, ComposableLambdaKt.rememberComposableLambda(169247986, true, new Function2() { // from class: com.example.xie.workbench.writing.PathPreviewKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj4, Object obj5) {
                        return PathPreviewKt.RealPathPreview$lambda$22(writingPage7, draft, z115, pathDocument, z116, paint17, bitmap3, colorMatrixColorFilter6, map6, borderStrokeCount, path6, paint18, str, (Composer) obj4, ((Integer) obj5).intValue());
                    }
                }, composer14, 54), composer14, ((i110 >> 9) & 14) | 12582912, 24);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z10 = z115;
                modifier3 = modifier10;
                z8 = z11;
                f2 = f10;
                z9 = z116;
                bitmap2 = bitmap9;
                composer2 = composer14;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.writing.PathPreviewKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj4, Object obj5) {
                        return PathPreviewKt.RealPathPreview$lambda$23(draft, pathDocument, str, modifier3, z10, z9, z8, bitmap2, f2, i, i2, (Composer) obj4, ((Integer) obj5).intValue());
                    }
                });
            }
        }
        i13 |= 24576;
        z4 = z;
        i5 = i2 & 32;
        if (i5 != 0) {
            i13 |= ProfileVerifier.CompilationStatus.f218xf2722a21;
            z5 = z2;
            c = 4;
        } else {
            z5 = z2;
            c = 4;
            if ((i & ProfileVerifier.CompilationStatus.f218xf2722a21) == 0) {
                if (composerStartRestartGroup.changed(z5)) {
                    i6 = 131072;
                } else {
                    i6 = 65536;
                }
                i13 |= i6;
            }
        }
        i7 = i2 & 64;
        if (i7 != 0) {
            z6 = z3;
            if ((i & 1572864) == 0) {
                c2 = 2;
                if (composerStartRestartGroup.changed(z6)) {
                    i8 = 1048576;
                } else {
                    i8 = 524288;
                }
                i13 |= i8;
            }
            i9 = i2 & 128;
            if (i9 != 0) {
                i13 |= 12582912;
            } else if ((i & 12582912) == 0) {
                if (composerStartRestartGroup.changedInstance(bitmap)) {
                    i10 = 8388608;
                } else {
                    i10 = 4194304;
                }
                i13 |= i10;
            }
            i11 = i2 & 256;
            if (i11 != 0) {
                i13 |= 100663296;
            } else if ((i & 100663296) == 0) {
                if (composerStartRestartGroup.changed(f)) {
                    i12 = AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
                } else {
                    i12 = FileWorkbenchStore.MAX_BYTES;
                }
                i13 |= i12;
            }
            if ((i13 & 38347923) != 38347922) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (composerStartRestartGroup.shouldExecute(z7, i13 & 1)) {
                Composer composer15 = composerStartRestartGroup;
                composer15.skipToGroupEnd();
                bitmap2 = bitmap;
                z8 = z6;
                modifier3 = modifier2;
                f2 = f;
                z9 = z5;
                z10 = z4;
                composer2 = composer15;
            } else {
                if (i14 != 0) {
                    modifier4 = Modifier.INSTANCE;
                } else {
                    modifier4 = modifier2;
                }
                if (i3 != 0) {
                    z4 = false;
                }
                if (i5 != 0) {
                    z5 = false;
                }
                if (i7 != 0) {
                    z11 = true;
                } else {
                    z11 = z6;
                }
                if (i9 != 0) {
                    bitmap3 = null;
                } else {
                    bitmap3 = bitmap;
                }
                if (i11 != 0) {
                    f3 = 0.0f;
                } else {
                    f3 = f;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(2133416557, i13, -1, "com.example.xie.workbench.writing.RealPathPreview (PathPreview.kt:32)");
                }
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1513920011, "CC(remember):PathPreview.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                obj = objRememberedValue;
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    Paint paint19 = new Paint(1);
                    paint19.setStyle(Paint.Style.STROKE);
                    paint19.setStrokeJoin(Paint.Join.ROUND);
                    paint19.setStrokeCap(Paint.Cap.ROUND);
                    composerStartRestartGroup.updateRememberedValue(paint19);
                    obj = paint19;
                }
                final Paint paint110 = (Paint) obj;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1513924596, "CC(remember):PathPreview.kt#9igjgp");
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Paint(1);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                final Paint paint111 = (Paint) objRememberedValue2;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1513926864, "CC(remember):PathPreview.kt#9igjgp");
                if ((234881024 & i13) == 67108864) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (z12) {
                    float fCoerceIn12 = 1.0f - (RangesKt.coerceIn(f3, 0.0f, 1.0f) * 0.9f);
                    f4 = 0.0f;
                    float[] fArr12 = new float[20];
                    fArr12[0] = fCoerceIn12;
                    fArr12[1] = 0.0f;
                    fArr12[c2] = 0.0f;
                    fArr12[3] = 0.0f;
                    fArr12[c] = 0.0f;
                    fArr12[5] = 0.0f;
                    fArr12[6] = fCoerceIn12;
                    fArr12[7] = 0.0f;
                    fArr12[8] = 0.0f;
                    fArr12[9] = 0.0f;
                    fArr12[10] = 0.0f;
                    fArr12[11] = 0.0f;
                    fArr12[12] = fCoerceIn12;
                    fArr12[13] = 0.0f;
                    fArr12[14] = 0.0f;
                    fArr12[15] = 0.0f;
                    fArr12[16] = 0.0f;
                    fArr12[17] = 0.0f;
                    fArr12[18] = 1.0f;
                    fArr12[19] = 0.0f;
                    objRememberedValue3 = new ColorMatrixColorFilter(fArr12);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                } else {
                    float fCoerceIn13 = 1.0f - (RangesKt.coerceIn(f3, 0.0f, 1.0f) * 0.9f);
                    f4 = 0.0f;
                    float[] fArr13 = new float[20];
                    fArr13[0] = fCoerceIn13;
                    fArr13[1] = 0.0f;
                    fArr13[c2] = 0.0f;
                    fArr13[3] = 0.0f;
                    fArr13[c] = 0.0f;
                    fArr13[5] = 0.0f;
                    fArr13[6] = fCoerceIn13;
                    fArr13[7] = 0.0f;
                    fArr13[8] = 0.0f;
                    fArr13[9] = 0.0f;
                    fArr13[10] = 0.0f;
                    fArr13[11] = 0.0f;
                    fArr13[12] = fCoerceIn13;
                    fArr13[13] = 0.0f;
                    fArr13[14] = 0.0f;
                    fArr13[15] = 0.0f;
                    fArr13[16] = 0.0f;
                    fArr13[17] = 0.0f;
                    fArr13[18] = 1.0f;
                    fArr13[19] = 0.0f;
                    objRememberedValue3 = new ColorMatrixColorFilter(fArr13);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                final ColorMatrixColorFilter colorMatrixColorFilter7 = (ColorMatrixColorFilter) objRememberedValue3;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (pathDocument != null) {
                    writingPage = null;
                } else {
                    writingPage = null;
                }
                borderStrokeCount = writingPage != null ? writingPage.getBorderStrokeCount() : 0;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1513937937, "CC(remember):PathPreview.kt#9igjgp");
                zChanged = composerStartRestartGroup.changed(writingPage);
                int i111 = i13;
                Object objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                if (zChanged) {
                    if (writingPage != null) {
                        listEmptyList = writingPage.getStrokes();
                    } else {
                        listEmptyList = null;
                    }
                    if (listEmptyList == null) {
                        listEmptyList = CollectionsKt.emptyList();
                    }
                    List listDropLast12 = CollectionsKt.dropLast(listEmptyList, borderStrokeCount);
                    linkedHashMap = new LinkedHashMap();
                    it = listDropLast12.iterator();
                    while (it.hasNext()) {
                        Iterator it13 = it;
                        Object next12 = it13.next();
                        penStroke = (PenStroke) next12;
                        inkArgb = penStroke.getInkArgb();
                        if (inkArgb != null) {
                            argb = inkArgb.intValue();
                            z14 = z5;
                        } else {
                            z14 = z5;
                            if (penStroke.getColor() == NotePenColor.Black) {
                                argb = ColorKt.m5420toArgb8_81llA(CloudColors.INSTANCE.m8557getInk0d7_KjU());
                            } else {
                                argb = penStroke.getColor().getArgb();
                            }
                        }
                        numValueOf = Integer.valueOf(argb);
                        obj2 = linkedHashMap.get(numValueOf);
                        if (obj2 == null) {
                            obj2 = (List) new ArrayList();
                            linkedHashMap.put(numValueOf, obj2);
                        }
                        ((List) obj2).add(next12);
                        it = it13;
                        z5 = z14;
                    }
                    z13 = z5;
                    linkedHashMap2 = new LinkedHashMap(MapsKt.mapCapacity(linkedHashMap.size()));
                    while (r4.hasNext()) {
                        linkedHashMap2.put(entry.getKey(), previewPath((List) entry.getValue()));
                    }
                    composerStartRestartGroup.updateRememberedValue(linkedHashMap2);
                    obj3 = linkedHashMap2;
                } else {
                    if (writingPage != null) {
                        listEmptyList = writingPage.getStrokes();
                    } else {
                        listEmptyList = null;
                    }
                    if (listEmptyList == null) {
                        listEmptyList = CollectionsKt.emptyList();
                    }
                    List listDropLast13 = CollectionsKt.dropLast(listEmptyList, borderStrokeCount);
                    linkedHashMap = new LinkedHashMap();
                    it = listDropLast13.iterator();
                    while (it.hasNext()) {
                        Iterator it14 = it;
                        Object next13 = it14.next();
                        penStroke = (PenStroke) next13;
                        inkArgb = penStroke.getInkArgb();
                        if (inkArgb != null) {
                            argb = inkArgb.intValue();
                            z14 = z5;
                        } else {
                            z14 = z5;
                            if (penStroke.getColor() == NotePenColor.Black) {
                                argb = ColorKt.m5420toArgb8_81llA(CloudColors.INSTANCE.m8557getInk0d7_KjU());
                            } else {
                                argb = penStroke.getColor().getArgb();
                            }
                        }
                        numValueOf = Integer.valueOf(argb);
                        obj2 = linkedHashMap.get(numValueOf);
                        if (obj2 == null) {
                            obj2 = (List) new ArrayList();
                            linkedHashMap.put(numValueOf, obj2);
                        }
                        ((List) obj2).add(next13);
                        it = it14;
                        z5 = z14;
                    }
                    z13 = z5;
                    linkedHashMap2 = new LinkedHashMap(MapsKt.mapCapacity(linkedHashMap.size()));
                    while (r4.hasNext()) {
                        linkedHashMap2.put(entry.getKey(), previewPath((List) entry.getValue()));
                    }
                    composerStartRestartGroup.updateRememberedValue(linkedHashMap2);
                    obj3 = linkedHashMap2;
                }
                final Map map7 = (Map) obj3;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1513946842, "CC(remember):PathPreview.kt#9igjgp");
                zChanged2 = composerStartRestartGroup.changed(writingPage);
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (!zChanged2) {
                    if (writingPage != null) {
                        listEmptyList2 = writingPage.getStrokes();
                    } else {
                        listEmptyList2 = null;
                    }
                    if (listEmptyList2 == null) {
                        listEmptyList2 = CollectionsKt.emptyList();
                    }
                    objRememberedValue4 = previewPath(CollectionsKt.takeLast(listEmptyList2, borderStrokeCount));
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                } else {
                    if (writingPage != null) {
                        listEmptyList2 = writingPage.getStrokes();
                    } else {
                        listEmptyList2 = null;
                    }
                    if (listEmptyList2 == null) {
                        listEmptyList2 = CollectionsKt.emptyList();
                    }
                    objRememberedValue4 = previewPath(CollectionsKt.takeLast(listEmptyList2, borderStrokeCount));
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                final Path path7 = (Path) objRememberedValue4;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (z11) {
                    rectangleShape = RoundedCornerShapeKt.m1755RoundedCornerShape0680j_4(C1364Dp.m8149constructorimpl(10.0f));
                } else {
                    rectangleShape = RectangleShapeKt.getRectangleShape();
                }
                Shape shape7 = rectangleShape;
                cloudColors = CloudColors.INSTANCE;
                if (z4) {
                    jM8567getSurface0d7_KjU = cloudColors.m8549getBackground0d7_KjU();
                } else {
                    jM8567getSurface0d7_KjU = cloudColors.m8567getSurface0d7_KjU();
                }
                if (z11) {
                    borderStrokeM919BorderStrokecXLIe8U = BorderStrokeKt.m919BorderStrokecXLIe8U(C1364Dp.m8149constructorimpl(1.0f), CloudColors.INSTANCE.m8558getLine0d7_KjU());
                } else {
                    borderStrokeM919BorderStrokecXLIe8U = null;
                }
                if (z11) {
                    fM8149constructorimpl = C1364Dp.m8149constructorimpl(2.0f);
                } else {
                    fM8149constructorimpl = C1364Dp.m8149constructorimpl(f4);
                }
                final WritingPage writingPage8 = writingPage;
                final boolean z117 = z4;
                Composer composer16 = composerStartRestartGroup;
                final boolean z118 = z13;
                float f11 = f3;
                Bitmap bitmap10 = bitmap3;
                Modifier modifier11 = modifier4;
                SurfaceKt.m3198SurfaceT9BRK9s(modifier11, shape7, jM8567getSurface0d7_KjU, 0L, 0.0f, fM8149constructorimpl, borderStrokeM919BorderStrokecXLIe8U, ComposableLambdaKt.rememberComposableLambda(169247986, true, new Function2() { // from class: com.example.xie.workbench.writing.PathPreviewKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj4, Object obj5) {
                        return PathPreviewKt.RealPathPreview$lambda$22(writingPage8, draft, z117, pathDocument, z118, paint110, bitmap3, colorMatrixColorFilter7, map7, borderStrokeCount, path7, paint111, str, (Composer) obj4, ((Integer) obj5).intValue());
                    }
                }, composer16, 54), composer16, ((i111 >> 9) & 14) | 12582912, 24);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z10 = z117;
                modifier3 = modifier11;
                z8 = z11;
                f2 = f11;
                z9 = z118;
                bitmap2 = bitmap10;
                composer2 = composer16;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.writing.PathPreviewKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj4, Object obj5) {
                        return PathPreviewKt.RealPathPreview$lambda$23(draft, pathDocument, str, modifier3, z10, z9, z8, bitmap2, f2, i, i2, (Composer) obj4, ((Integer) obj5).intValue());
                    }
                });
            }
        }
        i13 |= 1572864;
        z6 = z3;
        c2 = 2;
        i9 = i2 & 128;
        if (i9 != 0) {
            i13 |= 12582912;
        } else if ((i & 12582912) == 0) {
            if (composerStartRestartGroup.changedInstance(bitmap)) {
                i10 = 8388608;
            } else {
                i10 = 4194304;
            }
            i13 |= i10;
        }
        i11 = i2 & 256;
        if (i11 != 0) {
            i13 |= 100663296;
        } else if ((i & 100663296) == 0) {
            if (composerStartRestartGroup.changed(f)) {
                i12 = AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
            } else {
                i12 = FileWorkbenchStore.MAX_BYTES;
            }
            i13 |= i12;
        }
        if ((i13 & 38347923) != 38347922) {
            z7 = true;
        } else {
            z7 = false;
        }
        if (composerStartRestartGroup.shouldExecute(z7, i13 & 1)) {
            Composer composer17 = composerStartRestartGroup;
            composer17.skipToGroupEnd();
            bitmap2 = bitmap;
            z8 = z6;
            modifier3 = modifier2;
            f2 = f;
            z9 = z5;
            z10 = z4;
            composer2 = composer17;
        } else {
            if (i14 != 0) {
                modifier4 = Modifier.INSTANCE;
            } else {
                modifier4 = modifier2;
            }
            if (i3 != 0) {
                z4 = false;
            }
            if (i5 != 0) {
                z5 = false;
            }
            if (i7 != 0) {
                z11 = true;
            } else {
                z11 = z6;
            }
            if (i9 != 0) {
                bitmap3 = null;
            } else {
                bitmap3 = bitmap;
            }
            if (i11 != 0) {
                f3 = 0.0f;
            } else {
                f3 = f;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2133416557, i13, -1, "com.example.xie.workbench.writing.RealPathPreview (PathPreview.kt:32)");
            }
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1513920011, "CC(remember):PathPreview.kt#9igjgp");
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            obj = objRememberedValue;
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                Paint paint112 = new Paint(1);
                paint112.setStyle(Paint.Style.STROKE);
                paint112.setStrokeJoin(Paint.Join.ROUND);
                paint112.setStrokeCap(Paint.Cap.ROUND);
                composerStartRestartGroup.updateRememberedValue(paint112);
                obj = paint112;
            }
            final Paint paint113 = (Paint) obj;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1513924596, "CC(remember):PathPreview.kt#9igjgp");
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Paint(1);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            final Paint paint114 = (Paint) objRememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1513926864, "CC(remember):PathPreview.kt#9igjgp");
            if ((234881024 & i13) == 67108864) {
                z12 = true;
            } else {
                z12 = false;
            }
            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (z12) {
                float fCoerceIn14 = 1.0f - (RangesKt.coerceIn(f3, 0.0f, 1.0f) * 0.9f);
                f4 = 0.0f;
                float[] fArr14 = new float[20];
                fArr14[0] = fCoerceIn14;
                fArr14[1] = 0.0f;
                fArr14[c2] = 0.0f;
                fArr14[3] = 0.0f;
                fArr14[c] = 0.0f;
                fArr14[5] = 0.0f;
                fArr14[6] = fCoerceIn14;
                fArr14[7] = 0.0f;
                fArr14[8] = 0.0f;
                fArr14[9] = 0.0f;
                fArr14[10] = 0.0f;
                fArr14[11] = 0.0f;
                fArr14[12] = fCoerceIn14;
                fArr14[13] = 0.0f;
                fArr14[14] = 0.0f;
                fArr14[15] = 0.0f;
                fArr14[16] = 0.0f;
                fArr14[17] = 0.0f;
                fArr14[18] = 1.0f;
                fArr14[19] = 0.0f;
                objRememberedValue3 = new ColorMatrixColorFilter(fArr14);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            } else {
                float fCoerceIn15 = 1.0f - (RangesKt.coerceIn(f3, 0.0f, 1.0f) * 0.9f);
                f4 = 0.0f;
                float[] fArr15 = new float[20];
                fArr15[0] = fCoerceIn15;
                fArr15[1] = 0.0f;
                fArr15[c2] = 0.0f;
                fArr15[3] = 0.0f;
                fArr15[c] = 0.0f;
                fArr15[5] = 0.0f;
                fArr15[6] = fCoerceIn15;
                fArr15[7] = 0.0f;
                fArr15[8] = 0.0f;
                fArr15[9] = 0.0f;
                fArr15[10] = 0.0f;
                fArr15[11] = 0.0f;
                fArr15[12] = fCoerceIn15;
                fArr15[13] = 0.0f;
                fArr15[14] = 0.0f;
                fArr15[15] = 0.0f;
                fArr15[16] = 0.0f;
                fArr15[17] = 0.0f;
                fArr15[18] = 1.0f;
                fArr15[19] = 0.0f;
                objRememberedValue3 = new ColorMatrixColorFilter(fArr15);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            final ColorMatrixColorFilter colorMatrixColorFilter8 = (ColorMatrixColorFilter) objRememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (pathDocument != null) {
                writingPage = null;
            } else {
                writingPage = null;
            }
            borderStrokeCount = writingPage != null ? writingPage.getBorderStrokeCount() : 0;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1513937937, "CC(remember):PathPreview.kt#9igjgp");
            zChanged = composerStartRestartGroup.changed(writingPage);
            int i112 = i13;
            Object objRememberedValue12 = composerStartRestartGroup.rememberedValue();
            if (zChanged) {
                if (writingPage != null) {
                    listEmptyList = writingPage.getStrokes();
                } else {
                    listEmptyList = null;
                }
                if (listEmptyList == null) {
                    listEmptyList = CollectionsKt.emptyList();
                }
                List listDropLast14 = CollectionsKt.dropLast(listEmptyList, borderStrokeCount);
                linkedHashMap = new LinkedHashMap();
                it = listDropLast14.iterator();
                while (it.hasNext()) {
                    Iterator it15 = it;
                    Object next14 = it15.next();
                    penStroke = (PenStroke) next14;
                    inkArgb = penStroke.getInkArgb();
                    if (inkArgb != null) {
                        argb = inkArgb.intValue();
                        z14 = z5;
                    } else {
                        z14 = z5;
                        if (penStroke.getColor() == NotePenColor.Black) {
                            argb = ColorKt.m5420toArgb8_81llA(CloudColors.INSTANCE.m8557getInk0d7_KjU());
                        } else {
                            argb = penStroke.getColor().getArgb();
                        }
                    }
                    numValueOf = Integer.valueOf(argb);
                    obj2 = linkedHashMap.get(numValueOf);
                    if (obj2 == null) {
                        obj2 = (List) new ArrayList();
                        linkedHashMap.put(numValueOf, obj2);
                    }
                    ((List) obj2).add(next14);
                    it = it15;
                    z5 = z14;
                }
                z13 = z5;
                linkedHashMap2 = new LinkedHashMap(MapsKt.mapCapacity(linkedHashMap.size()));
                while (r4.hasNext()) {
                    linkedHashMap2.put(entry.getKey(), previewPath((List) entry.getValue()));
                }
                composerStartRestartGroup.updateRememberedValue(linkedHashMap2);
                obj3 = linkedHashMap2;
            } else {
                if (writingPage != null) {
                    listEmptyList = writingPage.getStrokes();
                } else {
                    listEmptyList = null;
                }
                if (listEmptyList == null) {
                    listEmptyList = CollectionsKt.emptyList();
                }
                List listDropLast15 = CollectionsKt.dropLast(listEmptyList, borderStrokeCount);
                linkedHashMap = new LinkedHashMap();
                it = listDropLast15.iterator();
                while (it.hasNext()) {
                    Iterator it16 = it;
                    Object next15 = it16.next();
                    penStroke = (PenStroke) next15;
                    inkArgb = penStroke.getInkArgb();
                    if (inkArgb != null) {
                        argb = inkArgb.intValue();
                        z14 = z5;
                    } else {
                        z14 = z5;
                        if (penStroke.getColor() == NotePenColor.Black) {
                            argb = ColorKt.m5420toArgb8_81llA(CloudColors.INSTANCE.m8557getInk0d7_KjU());
                        } else {
                            argb = penStroke.getColor().getArgb();
                        }
                    }
                    numValueOf = Integer.valueOf(argb);
                    obj2 = linkedHashMap.get(numValueOf);
                    if (obj2 == null) {
                        obj2 = (List) new ArrayList();
                        linkedHashMap.put(numValueOf, obj2);
                    }
                    ((List) obj2).add(next15);
                    it = it16;
                    z5 = z14;
                }
                z13 = z5;
                linkedHashMap2 = new LinkedHashMap(MapsKt.mapCapacity(linkedHashMap.size()));
                while (r4.hasNext()) {
                    linkedHashMap2.put(entry.getKey(), previewPath((List) entry.getValue()));
                }
                composerStartRestartGroup.updateRememberedValue(linkedHashMap2);
                obj3 = linkedHashMap2;
            }
            final Map map8 = (Map) obj3;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1513946842, "CC(remember):PathPreview.kt#9igjgp");
            zChanged2 = composerStartRestartGroup.changed(writingPage);
            objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (!zChanged2) {
                if (writingPage != null) {
                    listEmptyList2 = writingPage.getStrokes();
                } else {
                    listEmptyList2 = null;
                }
                if (listEmptyList2 == null) {
                    listEmptyList2 = CollectionsKt.emptyList();
                }
                objRememberedValue4 = previewPath(CollectionsKt.takeLast(listEmptyList2, borderStrokeCount));
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            } else {
                if (writingPage != null) {
                    listEmptyList2 = writingPage.getStrokes();
                } else {
                    listEmptyList2 = null;
                }
                if (listEmptyList2 == null) {
                    listEmptyList2 = CollectionsKt.emptyList();
                }
                objRememberedValue4 = previewPath(CollectionsKt.takeLast(listEmptyList2, borderStrokeCount));
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            final Path path8 = (Path) objRememberedValue4;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (z11) {
                rectangleShape = RoundedCornerShapeKt.m1755RoundedCornerShape0680j_4(C1364Dp.m8149constructorimpl(10.0f));
            } else {
                rectangleShape = RectangleShapeKt.getRectangleShape();
            }
            Shape shape8 = rectangleShape;
            cloudColors = CloudColors.INSTANCE;
            if (z4) {
                jM8567getSurface0d7_KjU = cloudColors.m8549getBackground0d7_KjU();
            } else {
                jM8567getSurface0d7_KjU = cloudColors.m8567getSurface0d7_KjU();
            }
            if (z11) {
                borderStrokeM919BorderStrokecXLIe8U = BorderStrokeKt.m919BorderStrokecXLIe8U(C1364Dp.m8149constructorimpl(1.0f), CloudColors.INSTANCE.m8558getLine0d7_KjU());
            } else {
                borderStrokeM919BorderStrokecXLIe8U = null;
            }
            if (z11) {
                fM8149constructorimpl = C1364Dp.m8149constructorimpl(2.0f);
            } else {
                fM8149constructorimpl = C1364Dp.m8149constructorimpl(f4);
            }
            final WritingPage writingPage9 = writingPage;
            final boolean z119 = z4;
            Composer composer18 = composerStartRestartGroup;
            final boolean z1110 = z13;
            float f12 = f3;
            Bitmap bitmap11 = bitmap3;
            Modifier modifier12 = modifier4;
            SurfaceKt.m3198SurfaceT9BRK9s(modifier12, shape8, jM8567getSurface0d7_KjU, 0L, 0.0f, fM8149constructorimpl, borderStrokeM919BorderStrokecXLIe8U, ComposableLambdaKt.rememberComposableLambda(169247986, true, new Function2() { // from class: com.example.xie.workbench.writing.PathPreviewKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj4, Object obj5) {
                    return PathPreviewKt.RealPathPreview$lambda$22(writingPage9, draft, z119, pathDocument, z1110, paint113, bitmap3, colorMatrixColorFilter8, map8, borderStrokeCount, path8, paint114, str, (Composer) obj4, ((Integer) obj5).intValue());
                }
            }, composer18, 54), composer18, ((i112 >> 9) & 14) | 12582912, 24);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            z10 = z119;
            modifier3 = modifier12;
            z8 = z11;
            f2 = f12;
            z9 = z1110;
            bitmap2 = bitmap11;
            composer2 = composer18;
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.writing.PathPreviewKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj4, Object obj5) {
                    return PathPreviewKt.RealPathPreview$lambda$23(draft, pathDocument, str, modifier3, z10, z9, z8, bitmap2, f2, i, i2, (Composer) obj4, ((Integer) obj5).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:48:0x0298  */
    /* JADX WARN: Code duplicated, block: B:61:0x02c2  */
    static final Unit RealPathPreview$lambda$22(final WritingPage writingPage, final EditorDraft editorDraft, final boolean z, final PathDocument pathDocument, final boolean z2, final Paint paint, final Bitmap bitmap, final ColorMatrixColorFilter colorMatrixColorFilter, final Map map, final int i, final Path path, final Paint paint2, String str, Composer composer, int i2) {
        String validationError;
        long jM8561getOrangeInk0d7_KjU;
        ComposerKt.sourceInformation(composer, "C:PathPreview.kt#ccbhr6");
        if (composer.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(169247986, i2, -1, "com.example.xie.workbench.writing.RealPathPreview.<anonymous> (PathPreview.kt:49)");
            }
            if (writingPage == null || writingPage.getValidationError() != null) {
                composer.startReplaceGroup(-561440559);
                ComposerKt.sourceInformation(composer, "49@2628L447");
                Modifier modifierM1447padding3ABfNKs = PaddingKt.m1447padding3ABfNKs(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), C1364Dp.m8149constructorimpl(20.0f));
                Alignment center = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
                CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierM1447padding3ABfNKs);
                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer.startReusableNode();
                if (composer.getInserting()) {
                    composer.createNode(constructor);
                } else {
                    composer.useNode();
                }
                Composer composerM4636constructorimpl = Updater.m4636constructorimpl(composer);
                Updater.m4644setimpl(composerM4636constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4644setimpl(composerM4636constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4640initimpl(composerM4636constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4642reconcileimpl(composerM4636constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4644setimpl(composerM4636constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer, -197111818, "C50@2719L346:PathPreview.kt#ccbhr6");
                Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
                Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(12.0f));
                ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Modifier.Companion companion = Modifier.INSTANCE;
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_4, centerHorizontally, composer, 54);
                ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
                CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, companion);
                Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer.startReusableNode();
                if (composer.getInserting()) {
                    composer.createNode(constructor2);
                } else {
                    composer.useNode();
                }
                Composer composerM4636constructorimpl2 = Updater.m4636constructorimpl(composer);
                Updater.m4644setimpl(composerM4636constructorimpl2, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4644setimpl(composerM4636constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4640initimpl(composerM4636constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4642reconcileimpl(composerM4636constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4644setimpl(composerM4636constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer, 783882153, "C52@2931L120:PathPreview.kt#ccbhr6");
                if (str != null) {
                    composer.startReplaceGroup(781055417);
                } else {
                    if ((writingPage != null ? writingPage.getValidationError() : null) == null) {
                        composer.startReplaceGroup(1133666436);
                        ComposerKt.sourceInformation(composer, "51@2887L27");
                        ProgressIndicatorKt.m2996CircularProgressIndicator4lLiAd8(null, 0L, 0.0f, 0L, 0, 0.0f, composer, 0, 63);
                    } else {
                        composer.startReplaceGroup(781055417);
                    }
                }
                composer.endReplaceGroup();
                if (writingPage == null || (validationError = writingPage.getValidationError()) == null) {
                    validationError = str == null ? "生成预览…" : str;
                }
                if (str != null) {
                    jM8561getOrangeInk0d7_KjU = CloudColors.INSTANCE.m8561getOrangeInk0d7_KjU();
                } else {
                    if ((writingPage != null ? writingPage.getValidationError() : null) == null) {
                        jM8561getOrangeInk0d7_KjU = CloudColors.INSTANCE.m8559getMuted0d7_KjU();
                    } else {
                        jM8561getOrangeInk0d7_KjU = CloudColors.INSTANCE.m8561getOrangeInk0d7_KjU();
                    }
                }
                LocalizedUiKt.m8673UiTextIbK3jfQ(validationError, null, jM8561getOrangeInk0d7_KjU, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composer, 0, 0, 262138);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-561422659);
                ComposerKt.sourceInformation(composer, "54@3149L320,57@3471L3461,54@3081L3851");
                Modifier modifierTestTag = TestTagKt.testTag(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), "real_path_canvas");
                ComposerKt.sourceInformationMarkerStart(composer, -561424014, "CC(remember):PathPreview.kt#9igjgp");
                boolean zChangedInstance = composer.changedInstance(editorDraft) | composer.changedInstance(writingPage) | composer.changed(z) | composer.changedInstance(pathDocument);
                Object objRememberedValue = composer.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function1() { // from class: com.example.xie.workbench.writing.PathPreviewKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return PathPreviewKt.RealPathPreview$lambda$22$lambda$14$lambda$13(editorDraft, writingPage, z, pathDocument, (SemanticsPropertyReceiver) obj);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                Modifier modifierSemantics$default = SemanticsModifierKt.semantics$default(modifierTestTag, false, (Function1) objRememberedValue, 1, null);
                ComposerKt.sourceInformationMarkerStart(composer, -561410569, "CC(remember):PathPreview.kt#9igjgp");
                boolean zChangedInstance2 = composer.changedInstance(editorDraft) | composer.changedInstance(pathDocument) | composer.changed(z) | composer.changed(z2) | composer.changedInstance(paint) | composer.changedInstance(bitmap) | composer.changedInstance(colorMatrixColorFilter) | composer.changedInstance(map) | composer.changed(i) | composer.changedInstance(path) | composer.changedInstance(paint2);
                Object objRememberedValue2 = composer.rememberedValue();
                if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    Function1 function1 = new Function1() { // from class: com.example.xie.workbench.writing.PathPreviewKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return PathPreviewKt.RealPathPreview$lambda$22$lambda$21$lambda$20(editorDraft, pathDocument, z, z2, paint, bitmap, colorMatrixColorFilter, map, i, path, paint2, (DrawScope) obj);
                        }
                    };
                    composer.updateRememberedValue(function1);
                    objRememberedValue2 = function1;
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                CanvasKt.Canvas(modifierSemantics$default, (Function1) objRememberedValue2, composer, 0);
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit RealPathPreview$lambda$22$lambda$14$lambda$13(EditorDraft editorDraft, WritingPage writingPage, boolean z, PathDocument pathDocument, SemanticsPropertyReceiver semantics) {
        String strPreviewRulerDescription;
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        String strText = UiRuntime.INSTANCE.text(editorDraft.getMode().getLabel() + "真实笔画预览，第" + (editorDraft.getPage() + 1) + "页，" + writingPage.getStrokes().size() + "笔。" + StringsKt.take(CollectionsKt.joinToString$default(writingPage.getLines(), " ", null, null, 0, null, null, 62, null), FeedbackClient.MAX_CONTACT));
        if (z) {
            Intrinsics.checkNotNull(pathDocument);
            strPreviewRulerDescription = PreviewRulersKt.previewRulerDescription(pathDocument.getPaperWidthMm(), pathDocument.getPaperHeightMm());
        } else {
            strPreviewRulerDescription = "";
        }
        SemanticsPropertiesKt.setContentDescription(semantics, strText + strPreviewRulerDescription);
        return Unit.INSTANCE;
    }

    static final Unit RealPathPreview$lambda$22$lambda$21$lambda$20(EditorDraft editorDraft, PathDocument pathDocument, boolean z, boolean z2, Paint paint, Bitmap bitmap, ColorMatrixColorFilter colorMatrixColorFilter, Map map, int i, Path path, Paint paint2, DrawScope Canvas) {
        float f;
        PageParameters pageParametersCopy$default;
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
            pageParametersCopy$default = PageParameters.copy$default(parameters, NotePages.INSTANCE.width(parameters), 0.0f, 0, 0, 0, 0.0f, 0.0f, 0.0f, 0.0f, null, null, 0, 0, false, false, false, false, false, 0.0f, false, 0, 0, 4194302, null);
        } else {
            f = scale;
            pageParametersCopy$default = parameters;
        }
        if (bitmap != null) {
            nativeCanvas.save();
            float f3 = 2.0f;
            if (!editorDraft.getMode().isPageEditor()) {
                nativeCanvas.rotate(parameters.getRotation(), pageParametersCopy$default.getWidth() / 2.0f, pageParametersCopy$default.getHeight() / 2.0f);
            }
            paint3.setStyle(Paint.Style.FILL);
            paint3.setColor(-1);
            paint3.setColorFilter(colorMatrixColorFilter);
            int i2 = 1;
            int i3 = parameters.getDoublePage() ? 2 : 1;
            int i4 = 0;
            while (i4 < i3) {
                float f4 = f3;
                float fMin = Math.min(parameters.getWidth() / bitmap.getWidth(), parameters.getHeight() / bitmap.getHeight());
                float width = bitmap.getWidth() * fMin;
                float height = bitmap.getHeight() * fMin;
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
        float fGridWidthPx = PreviewLineStyle.INSTANCE.gridWidthPx(Canvas.getDensity(), f) / f;
        paint3.setStrokeWidth(fGridWidthPx);
        paint3.setColor(ColorKt.m5420toArgb8_81llA(CloudColors.INSTANCE.m8563getPaperLine0d7_KjU()));
        if (editorDraft.getMode() == CreationMode.GRID) {
            float fCellWidth = GridPagination.INSTANCE.cellWidth(parameters);
            float fCellHeight = GridPagination.INSTANCE.cellHeight(parameters);
            int rows = parameters.getRows();
            int i5 = 0;
            while (i5 < rows) {
                int columns = parameters.getColumns();
                int i6 = 0;
                while (i6 < columns) {
                    float columnSpacing = (parameters.getColumnSpacing() + fCellWidth) * i6;
                    float rowSpacing = i5 * (fCellHeight + parameters.getRowSpacing());
                    float f5 = columnSpacing + fCellWidth;
                    PreviewPaperLayout previewPaperLayout3 = previewPaperLayout2;
                    float f6 = fCellHeight;
                    RealPathPreview$lambda$22$lambda$21$lambda$20$guide(editorDraft, pageParametersCopy$default, nativeCanvas, paint3, columnSpacing, rowSpacing, f5, rowSpacing);
                    float f7 = rowSpacing + f6;
                    paint3 = paint;
                    RealPathPreview$lambda$22$lambda$21$lambda$20$guide(editorDraft, pageParametersCopy$default, nativeCanvas, paint3, f5, rowSpacing, f5, f7);
                    RealPathPreview$lambda$22$lambda$21$lambda$20$guide(editorDraft, pageParametersCopy$default, nativeCanvas, paint3, f5, f7, columnSpacing, f7);
                    RealPathPreview$lambda$22$lambda$21$lambda$20$guide(editorDraft, pageParametersCopy$default, nativeCanvas, paint3, columnSpacing, f7, columnSpacing, rowSpacing);
                    i6++;
                    previewPaperLayout2 = previewPaperLayout3;
                    f = f;
                    fCellWidth = fCellWidth;
                    fCellHeight = f6;
                }
                i5++;
                paint3 = paint;
                fCellWidth = fCellWidth;
                fCellHeight = fCellHeight;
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
                    RealPathPreview$lambda$22$lambda$21$lambda$20$guide(editorDraft, pageParametersCopy$default, nativeCanvas, paint, penPoint.getX(), penPoint.getY(), penPoint2.getX(), penPoint2.getY());
                }
            }
        }
        paint.setStrokeWidth(PreviewLineStyle.INSTANCE.inkWidthPx(f2) / f2);
        for (Map.Entry entry : map.entrySet()) {
            int iIntValue = ((Number) entry.getKey()).intValue();
            Path path2 = (Path) entry.getValue();
            paint.setColor(iIntValue);
            nativeCanvas.drawPath(path2, paint);
        }
        if (i > 0) {
            paint.setColor(ColorKt.m5420toArgb8_81llA(CloudColors.INSTANCE.m8563getPaperLine0d7_KjU()));
            paint.setStrokeWidth(fGridWidthPx);
            nativeCanvas.drawPath(path, paint);
        }
        nativeCanvas.restore();
        if (z) {
            PreviewRulersKt.drawPreviewRulers(Canvas, previewPaperLayout, paint2, z2);
        }
        return Unit.INSTANCE;
    }

    private static final void RealPathPreview$lambda$22$lambda$21$lambda$20$guide(EditorDraft editorDraft, PageParameters pageParameters, Canvas canvas, Paint paint, float f, float f2, float f3, float f4) {
        PenPoint penPointPoint = PaperRotation.INSTANCE.point(new PenPoint(f, f2), editorDraft.getMode(), pageParameters);
        PenPoint penPointPoint2 = PaperRotation.INSTANCE.point(new PenPoint(f3, f4), editorDraft.getMode(), pageParameters);
        canvas.drawLine(penPointPoint.getX(), penPointPoint.getY(), penPointPoint2.getX(), penPointPoint2.getY(), paint);
    }
}
