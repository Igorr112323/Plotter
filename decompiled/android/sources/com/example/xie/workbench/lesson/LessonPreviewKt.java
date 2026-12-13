package com.example.xie.workbench.lesson;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import androidx.activity.compose.BackHandlerKt;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.BoxWithConstraintsKt;
import androidx.compose.foundation.layout.BoxWithConstraintsScope;
import androidx.compose.foundation.layout.FlowLayoutKt;
import androidx.compose.foundation.layout.FlowRowScope;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.p000ui.Alignment;
import androidx.compose.p000ui.ComposedModifierKt;
import androidx.compose.p000ui.Modifier;
import androidx.compose.p000ui.geometry.Offset;
import androidx.compose.p000ui.geometry.Size;
import androidx.compose.p000ui.graphics.Color;
import androidx.compose.p000ui.graphics.drawscope.DrawScope;
import androidx.compose.p000ui.graphics.drawscope.Stroke;
import androidx.compose.p000ui.input.pointer.PointerInputEventHandler;
import androidx.compose.p000ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.p000ui.layout.MeasurePolicy;
import androidx.compose.p000ui.node.ComposeUiNode;
import androidx.compose.p000ui.platform.CompositionLocalsKt;
import androidx.compose.p000ui.platform.TestTagKt;
import androidx.compose.p000ui.semantics.CustomAccessibilityAction;
import androidx.compose.p000ui.semantics.SemanticsModifierKt;
import androidx.compose.p000ui.semantics.SemanticsPropertiesKt;
import androidx.compose.p000ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.p000ui.unit.C1364Dp;
import androidx.compose.p000ui.unit.Constraints;
import androidx.compose.p000ui.unit.Density;
import androidx.compose.p000ui.unit.IntOffset;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.ProduceStateScope;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.example.xie.p003ui.theme.CloudColors;
import com.example.xie.workbench.CreationMode;
import com.example.xie.workbench.EditorDraft;
import com.example.xie.workbench.EditorScreensKt;
import com.example.xie.workbench.NoteDemoControlsKt;
import com.example.xie.workbench.NoteDemoStep;
import com.example.xie.workbench.PreviewLineStyle;
import com.example.xie.workbench.PreviewPaperLayout;
import com.example.xie.workbench.PreviewRulersKt;
import com.example.xie.workbench.WorkbenchState;
import com.example.xie.workbench.localization.LocalizedUiKt;
import com.example.xie.workbench.table.TableActionsKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import org.bouncycastle.asn1.cmc.BodyPartID;
import org.bouncycastle.pqc.crypto.crystals.kyber.KyberEngine;

/* JADX INFO: compiled from: LessonPreview.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000J\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\u001a\u0017\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0001¢\u0006\u0002\u0010\u0004\u001a(\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0000\u001a7\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0001¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u001d\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0001¢\u0006\u0002\u0010\u001a¨\u0006\u001b²\u0006\f\u0010\t\u001a\u0004\u0018\u00010\u0001X\u008a\u0084\u0002²\u0006\n\u0010\u001c\u001a\u00020\u001dX\u008a\u0084\u0002"}, m444d2 = {"lessonBackground", "Landroid/graphics/Bitmap;", "encoded", "", "(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)Landroid/graphics/Bitmap;", "drawLessonBackground", "", "canvas", "Landroid/graphics/Canvas;", "bitmap", "page", "Lcom/example/xie/workbench/lesson/LessonPage;", "paint", "Landroid/graphics/Paint;", "LessonPreviewOverlay", "state", "Lcom/example/xie/workbench/WorkbenchState;", "draft", "Lcom/example/xie/workbench/EditorDraft;", "boxPreview", "Lcom/example/xie/workbench/lesson/LessonElement;", "tablePreview", "Landroidx/compose/ui/geometry/Offset;", "LessonPreviewOverlay-M8183LM", "(Lcom/example/xie/workbench/WorkbenchState;Lcom/example/xie/workbench/EditorDraft;Lcom/example/xie/workbench/lesson/LessonElement;Landroidx/compose/ui/geometry/Offset;Landroidx/compose/runtime/Composer;II)V", "LessonPreviewActions", "(Lcom/example/xie/workbench/WorkbenchState;Lcom/example/xie/workbench/EditorDraft;Landroidx/compose/runtime/Composer;I)V", "app", "selectingNow", ""}, m445k = 2, m446mv = {2, 2, 0}, m448xi = 48)
public final class LessonPreviewKt {
    static final Unit LessonPreviewActions$lambda$55(WorkbenchState workbenchState, EditorDraft editorDraft, int i, Composer composer, int i2) {
        LessonPreviewActions(workbenchState, editorDraft, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit LessonPreviewOverlay_M8183LM$lambda$36(WorkbenchState workbenchState, EditorDraft editorDraft, LessonElement lessonElement, Offset offset, int i, int i2, Composer composer, int i3) {
        m8670LessonPreviewOverlayM8183LM(workbenchState, editorDraft, lessonElement, offset, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final Bitmap lessonBackground(String encoded, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(encoded, "encoded");
        ComposerKt.sourceInformationMarkerStart(composer, 109823928, "C(lessonBackground)N(encoded)33@1355L245,33@1318L282,38@1630L58,38@1605L83:LessonPreview.kt#l1jo0e");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(109823928, i, -1, "com.example.xie.workbench.lesson.lessonBackground (LessonPreview.kt:32)");
        }
        ComposerKt.sourceInformationMarkerStart(composer, -1833383347, "CC(remember):LessonPreview.kt#9igjgp");
        boolean z = (((i & 14) ^ 6) > 4 && composer.changed(encoded)) || (i & 6) == 4;
        Object objRememberedValue = composer.rememberedValue();
        if (z || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = (Function2) new LessonPreviewKt$lessonBackground$bitmap$2$1(encoded, null);
            composer.updateRememberedValue(objRememberedValue);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        final State stateProduceState = SnapshotStateKt.produceState((Object) null, encoded, (Function2<? super ProduceStateScope<Object>, ? super Continuation<? super Unit>, ? extends Object>) objRememberedValue, composer, ((i << 3) & 112) | 6);
        Bitmap bitmapLessonBackground$lambda$1 = lessonBackground$lambda$1(stateProduceState);
        ComposerKt.sourceInformationMarkerStart(composer, -1833374734, "CC(remember):LessonPreview.kt#9igjgp");
        boolean zChanged = composer.changed(stateProduceState);
        Object objRememberedValue2 = composer.rememberedValue();
        if (zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue2 = new Function1() { // from class: com.example.xie.workbench.lesson.LessonPreviewKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return LessonPreviewKt.lessonBackground$lambda$4$lambda$3(stateProduceState, (DisposableEffectScope) obj);
                }
            };
            composer.updateRememberedValue(objRememberedValue2);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        EffectsKt.DisposableEffect(bitmapLessonBackground$lambda$1, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) objRememberedValue2, composer, 0);
        Bitmap bitmapLessonBackground$lambda$2 = lessonBackground$lambda$1(stateProduceState);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        return bitmapLessonBackground$lambda$2;
    }

    static final DisposableEffectResult lessonBackground$lambda$4$lambda$3(State state, DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        final Bitmap bitmapLessonBackground$lambda$1 = lessonBackground$lambda$1(state);
        return new DisposableEffectResult() { // from class: com.example.xie.workbench.lesson.LessonPreviewKt$lessonBackground$lambda$4$lambda$3$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
                Bitmap bitmap = bitmapLessonBackground$lambda$1;
                if (bitmap != null) {
                    bitmap.recycle();
                }
            }
        };
    }

    public static final void drawLessonBackground(Canvas canvas, Bitmap bitmap, LessonPage page, Paint paint) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(paint, "paint");
        canvas.save();
        int alpha = paint.getAlpha();
        paint.setAlpha((int) (page.getBackgroundOpacity() * 255.0f));
        int rotation = page.getRotation();
        if (rotation == 90) {
            canvas.translate(page.getWidth(), 0.0f);
            canvas.rotate(90.0f);
        } else if (rotation == 180) {
            canvas.translate(page.getWidth(), page.getHeight());
            canvas.rotate(180.0f);
        }
        boolean z = page.getRotation() == 90;
        canvas.drawBitmap(bitmap, (Rect) null, new RectF(0.0f, 0.0f, z ? page.getHeight() : page.getWidth(), z ? page.getWidth() : page.getHeight()), paint);
        paint.setAlpha(alpha);
        canvas.restore();
    }

    /* JADX WARN: Code duplicated, block: B:100:0x021f  */
    /* JADX WARN: Code duplicated, block: B:103:0x0240  */
    /* JADX WARN: Code duplicated, block: B:106:0x0248  */
    /* JADX WARN: Code duplicated, block: B:109:0x0259  */
    /* JADX WARN: Code duplicated, block: B:111:0x0261  */
    /* JADX WARN: Code duplicated, block: B:114:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:117:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:118:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:121:0x0375  */
    /* JADX WARN: Code duplicated, block: B:125:0x0387  */
    /* JADX WARN: Code duplicated, block: B:128:0x03da  */
    /* JADX WARN: Code duplicated, block: B:130:0x03e2  */
    /* JADX WARN: Code duplicated, block: B:133:0x040d  */
    /* JADX WARN: Code duplicated, block: B:134:0x040f  */
    /* JADX WARN: Code duplicated, block: B:137:0x0435  */
    /* JADX WARN: Code duplicated, block: B:141:0x0443  */
    /* JADX WARN: Code duplicated, block: B:144:0x047d  */
    /* JADX WARN: Code duplicated, block: B:145:0x0482  */
    /* JADX WARN: Code duplicated, block: B:147:0x0485  */
    /* JADX WARN: Code duplicated, block: B:150:0x0495  */
    /* JADX WARN: Code duplicated, block: B:153:0x04b1  */
    /* JADX WARN: Code duplicated, block: B:158:0x04d2  */
    /* JADX WARN: Code duplicated, block: B:159:0x04d5  */
    /* JADX WARN: Code duplicated, block: B:161:0x04d9  */
    /* JADX WARN: Code duplicated, block: B:162:0x0513  */
    /* JADX WARN: Code duplicated, block: B:164:0x051b  */
    /* JADX WARN: Code duplicated, block: B:167:0x053a  */
    /* JADX WARN: Code duplicated, block: B:169:0x0541  */
    /* JADX WARN: Code duplicated, block: B:172:0x054e  */
    /* JADX WARN: Code duplicated, block: B:175:0x010d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:177:0x00f9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:181:0x04c2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:183:0x04ab A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:185:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x005e  */
    /* JADX WARN: Code duplicated, block: B:31:0x0061  */
    /* JADX WARN: Code duplicated, block: B:33:0x0065  */
    /* JADX WARN: Code duplicated, block: B:35:0x006d  */
    /* JADX WARN: Code duplicated, block: B:36:0x0070  */
    /* JADX WARN: Code duplicated, block: B:41:0x007e  */
    /* JADX WARN: Code duplicated, block: B:42:0x0080  */
    /* JADX WARN: Code duplicated, block: B:45:0x0089 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:46:0x008b  */
    /* JADX WARN: Code duplicated, block: B:47:0x008d  */
    /* JADX WARN: Code duplicated, block: B:49:0x0090  */
    /* JADX WARN: Code duplicated, block: B:50:0x0093  */
    /* JADX WARN: Code duplicated, block: B:53:0x009b  */
    /* JADX WARN: Code duplicated, block: B:57:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:62:0x0119  */
    /* JADX WARN: Code duplicated, block: B:67:0x0133  */
    /* JADX WARN: Code duplicated, block: B:69:0x0136  */
    /* JADX WARN: Code duplicated, block: B:72:0x013e  */
    /* JADX WARN: Code duplicated, block: B:74:0x0141  */
    /* JADX WARN: Code duplicated, block: B:77:0x0149  */
    /* JADX WARN: Code duplicated, block: B:79:0x014c  */
    /* JADX WARN: Code duplicated, block: B:80:0x0151  */
    /* JADX WARN: Code duplicated, block: B:82:0x0155  */
    /* JADX WARN: Code duplicated, block: B:86:0x017b A[LOOP:1: B:84:0x0175->B:86:0x017b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:89:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:92:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:96:0x020b  */
    /* JADX INFO: renamed from: LessonPreviewOverlay-M8183LM, reason: not valid java name */
    public static final void m8670LessonPreviewOverlayM8183LM(final WorkbenchState state, final EditorDraft editorDraft, LessonElement lessonElement, Offset offset, Composer composer, final int i, final int i2) {
        LessonElement lessonElement2;
        int i3;
        Offset offset2;
        int i4;
        int i5;
        boolean z;
        WorkbenchState workbenchState;
        Composer composer2;
        final LessonElement lessonElement3;
        final Offset offset3;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        LessonElement lessonElement4;
        Offset offset4;
        final LessonPage lessonPagePage;
        final LessonElement lessonElementActive;
        final Density density;
        ArrayList arrayList;
        final ArrayList arrayList2;
        LessonCellSelection lessonCellSelection;
        LessonCellSelection lessonCellSelection2;
        boolean z2;
        boolean z3;
        Set<String> setEmptySet;
        ArrayList arrayList3;
        final boolean z4;
        ArrayList arrayList4;
        Iterator it;
        Set setIntersect;
        State stateRememberUpdatedState;
        LessonCellSelection lessonCellSelection3;
        boolean zChangedInstance;
        Object objRememberedValue;
        LessonElement lessonElement5;
        boolean zChangedInstance2;
        LessonPreviewKt$LessonPreviewOverlay$2$1 lessonPreviewKt$LessonPreviewOverlay$2$1RememberedValue;
        boolean z5;
        boolean zChangedInstance3;
        Object objRememberedValue2;
        Function0<ComposeUiNode> constructor;
        boolean zChangedInstance4;
        Object obj;
        final Set set;
        final boolean z6;
        boolean z7;
        boolean zChangedInstance5;
        LessonPreviewKt$LessonPreviewOverlay$4$2$1 lessonPreviewKt$LessonPreviewOverlay$4$2$1RememberedValue;
        boolean z8;
        boolean zChangedInstance6;
        Object objRememberedValue3;
        Offset offset5;
        LessonElement lessonElement6;
        NoteDemoStep noteDemoStep;
        List<String> listEmptyList;
        ArrayList arrayList5;
        final ArrayList arrayList6;
        LessonElement lessonElement7;
        final LessonElement lessonElement8;
        final EditorDraft draft = editorDraft;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(draft, "draft");
        Composer composerStartRestartGroup = composer.startRestartGroup(-986372751);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(LessonPreviewOverlay)N(state,draft,boxPreview,tablePreview:c#ui.geometry.Offset)62@2746L7,68@3131L31,69@3205L62,69@3167L100,72@3315L453,72@3272L496,79@3835L36,79@3773L98,80@3876L4576:LessonPreview.kt#l1jo0e");
        int i6 = (i & 6) == 0 ? (composerStartRestartGroup.changedInstance(state) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i6 |= composerStartRestartGroup.changedInstance(draft) ? 32 : 16;
        }
        int i7 = i2 & 4;
        if (i7 == 0) {
            if ((i & KyberEngine.KyberPolyBytes) == 0) {
                lessonElement2 = lessonElement;
                i6 |= composerStartRestartGroup.changedInstance(lessonElement2) ? 256 : 128;
            }
            i3 = i2 & 8;
            if (i3 != 0) {
                if ((i & 3072) == 0) {
                    offset2 = offset;
                    if (composerStartRestartGroup.changed(offset2)) {
                        i4 = 2048;
                    } else {
                        i4 = 1024;
                    }
                    i6 |= i4;
                }
                i5 = i6;
                if ((i5 & 1171) != 1170) {
                    z = true;
                } else {
                    z = false;
                }
                if (composerStartRestartGroup.shouldExecute(z, i5 & 1)) {
                    if (i7 != 0) {
                        lessonElement4 = null;
                    } else {
                        lessonElement4 = lessonElement2;
                    }
                    if (i3 != 0) {
                        offset4 = null;
                    } else {
                        offset4 = offset2;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-986372751, i5, -1, "com.example.xie.workbench.lesson.LessonPreviewOverlay (LessonPreview.kt:58)");
                    }
                    lessonPagePage = draft.getLesson().page(draft.getPage());
                    lessonElementActive = draft.getLesson().active(draft.getPage());
                    String lowerCase = draft.getMode().name().toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object objConsume = composerStartRestartGroup.consume(localDensity);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    density = (Density) objConsume;
                    List<LessonElement> elements = lessonPagePage.getElements();
                    arrayList = new ArrayList();
                    for (Object obj2 : elements) {
                        if (((LessonElement) obj2).isCell()) {
                            arrayList.add(obj2);
                        }
                    }
                    arrayList2 = arrayList;
                    lessonCellSelection = state.getLessonCellSelection();
                    if (lessonCellSelection == null && lessonCellSelection.getMode() == draft.getMode() && Intrinsics.areEqual(lessonCellSelection.getPageId(), lessonPagePage.getId())) {
                        lessonCellSelection2 = lessonCellSelection;
                    } else {
                        lessonCellSelection2 = null;
                    }
                    if (lessonCellSelection2 != null || lessonCellSelection2.getWholeTable()) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    if (lessonCellSelection2 == null && lessonCellSelection2.getWholeTable()) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (lessonCellSelection2 != null) {
                        setEmptySet = lessonCellSelection2.getIds();
                    } else {
                        setEmptySet = null;
                    }
                    if (setEmptySet == null) {
                        setEmptySet = SetsKt.emptySet();
                    }
                    Set<String> set2 = setEmptySet;
                    arrayList3 = arrayList2;
                    z4 = z3;
                    arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
                    for (it = arrayList3.iterator(); it.hasNext(); it = it) {
                        arrayList4.add(((LessonElement) it.next()).getId());
                    }
                    setIntersect = CollectionsKt.intersect(set2, CollectionsKt.toSet(arrayList4));
                    stateRememberUpdatedState = SnapshotStateKt.rememberUpdatedState(Boolean.valueOf(z2), composerStartRestartGroup, 0);
                    CreationMode mode = draft.getMode();
                    String id = lessonPagePage.getId();
                    lessonCellSelection3 = lessonCellSelection2;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1283583727, "CC(remember):LessonPreview.kt#9igjgp");
                    zChangedInstance = composerStartRestartGroup.changedInstance(state);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (zChangedInstance) {
                        lessonElement5 = lessonElement4;
                    } else {
                        lessonElement5 = lessonElement4;
                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        EffectsKt.DisposableEffect(mode, id, (Function1) objRememberedValue, composerStartRestartGroup, 0);
                        List<LessonElement> elements2 = lessonPagePage.getElements();
                        String sheet = state.getSheet();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1283587638, "CC(remember):LessonPreview.kt#9igjgp");
                        zChangedInstance2 = composerStartRestartGroup.changedInstance(state) | composerStartRestartGroup.changedInstance(draft) | composerStartRestartGroup.changedInstance(lessonPagePage) | composerStartRestartGroup.changedInstance(arrayList2);
                        lessonPreviewKt$LessonPreviewOverlay$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                        if (zChangedInstance2 || lessonPreviewKt$LessonPreviewOverlay$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                            lessonPreviewKt$LessonPreviewOverlay$2$1RememberedValue = new LessonPreviewKt$LessonPreviewOverlay$2$1(state, draft, lessonPagePage, arrayList2, null);
                            composerStartRestartGroup.updateRememberedValue(lessonPreviewKt$LessonPreviewOverlay$2$1RememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        EffectsKt.LaunchedEffect(elements2, sheet, (Function2) lessonPreviewKt$LessonPreviewOverlay$2$1RememberedValue, composerStartRestartGroup, 0);
                        if (lessonCellSelection3 == null && state.getSheet() == null) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1283603861, "CC(remember):LessonPreview.kt#9igjgp");
                        zChangedInstance3 = composerStartRestartGroup.changedInstance(state);
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (zChangedInstance3 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue2 = new Function0() { // from class: com.example.xie.workbench.lesson.LessonPreviewKt$$ExternalSyntheticLambda15
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return LessonPreviewKt.LessonPreviewOverlay_M8183LM$lambda$14$lambda$13(state);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        BackHandlerKt.BackHandler(z5, (Function0) objRememberedValue2, composerStartRestartGroup, 0, 0);
                        Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                        CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxSize$default);
                        constructor = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(constructor);
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        Composer composerM4636constructorimpl = Updater.m4636constructorimpl(composerStartRestartGroup);
                        Updater.m4644setimpl(composerM4636constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4644setimpl(composerM4636constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m4640initimpl(composerM4636constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m4642reconcileimpl(composerM4636constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m4644setimpl(composerM4636constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 89805828, "C81@3983L867,89@4902L1134,103@6038L1151,81@3914L3275,117@7226L7:LessonPreview.kt#l1jo0e");
                        Modifier modifierTestTag = TestTagKt.testTag(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), lowerCase + "_regions");
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 972726830, "CC(remember):LessonPreview.kt#9igjgp");
                        zChangedInstance4 = composerStartRestartGroup.changedInstance(draft) | composerStartRestartGroup.changedInstance(lessonPagePage) | composerStartRestartGroup.changed(z4) | composerStartRestartGroup.changedInstance(setIntersect) | composerStartRestartGroup.changed(z2) | composerStartRestartGroup.changedInstance(lessonElementActive) | composerStartRestartGroup.changedInstance(arrayList2) | composerStartRestartGroup.changedInstance(state);
                        Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                        if (!zChangedInstance4 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                            set = setIntersect;
                            z6 = z2;
                            obj = new Function1() { // from class: com.example.xie.workbench.lesson.LessonPreviewKt$$ExternalSyntheticLambda16
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj3) {
                                    return LessonPreviewKt.LessonPreviewOverlay_M8183LM$lambda$35$lambda$22$lambda$21(draft, lessonPagePage, z4, set, z6, lessonElementActive, arrayList2, state, (SemanticsPropertyReceiver) obj3);
                                }
                            };
                            z7 = z4;
                            lessonPagePage = lessonPagePage;
                            draft = draft;
                            composerStartRestartGroup.updateRememberedValue(obj);
                        } else {
                            obj = objRememberedValue4;
                            z7 = z4;
                            set = setIntersect;
                            z6 = z2;
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        Modifier modifierSemantics$default = SemanticsModifierKt.semantics$default(modifierTestTag, false, (Function1) obj, 1, null);
                        Object[] objArr = {lessonPagePage, draft.getLesson().getActiveId(), density};
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 972756505, "CC(remember):LessonPreview.kt#9igjgp");
                        zChangedInstance5 = composerStartRestartGroup.changedInstance(lessonPagePage) | composerStartRestartGroup.changed(density) | composerStartRestartGroup.changed(stateRememberUpdatedState) | composerStartRestartGroup.changedInstance(workbenchState);
                        lessonPreviewKt$LessonPreviewOverlay$4$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                        if (zChangedInstance5 || lessonPreviewKt$LessonPreviewOverlay$4$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                            lessonPreviewKt$LessonPreviewOverlay$4$2$1RememberedValue = new LessonPreviewKt$LessonPreviewOverlay$4$2$1(lessonPagePage, density, stateRememberUpdatedState, state);
                            composerStartRestartGroup.updateRememberedValue(lessonPreviewKt$LessonPreviewOverlay$4$2$1RememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        Modifier modifierPointerInput = SuspendingPointerInputFilterKt.pointerInput(modifierSemantics$default, objArr, (PointerInputEventHandler) lessonPreviewKt$LessonPreviewOverlay$4$2$1RememberedValue);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 972792874, "CC(remember):LessonPreview.kt#9igjgp");
                        boolean zChangedInstance7 = composerStartRestartGroup.changedInstance(lessonPagePage) | composerStartRestartGroup.changed(density);
                        if ((i5 & 7168) == 2048) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        zChangedInstance6 = zChangedInstance7 | z8 | composerStartRestartGroup.changedInstance(lessonElement5) | composerStartRestartGroup.changed(z6) | composerStartRestartGroup.changed(z7) | composerStartRestartGroup.changedInstance(set) | composerStartRestartGroup.changedInstance(lessonElementActive) | composerStartRestartGroup.changedInstance(draft);
                        objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                        if (!zChangedInstance6 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                            final EditorDraft editorDraft2 = draft;
                            final LessonPage lessonPage = lessonPagePage;
                            final Set set3 = set;
                            final boolean z9 = z7;
                            final LessonElement lessonElement9 = lessonElement5;
                            final Offset offset6 = offset4;
                            Function1 function1 = new Function1() { // from class: com.example.xie.workbench.lesson.LessonPreviewKt$$ExternalSyntheticLambda17
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj3) {
                                    return LessonPreviewKt.LessonPreviewOverlay_M8183LM$lambda$35$lambda$27$lambda$26(lessonPage, density, offset6, lessonElement9, z6, z9, set3, lessonElementActive, editorDraft2, (DrawScope) obj3);
                                }
                            };
                            offset5 = offset6;
                            lessonElement6 = lessonElement9;
                            set = set3;
                            lessonElementActive = lessonElementActive;
                            lessonPagePage = lessonPage;
                            composerStartRestartGroup.updateRememberedValue(function1);
                            objRememberedValue3 = function1;
                        } else {
                            lessonElement6 = lessonElement5;
                            offset5 = offset4;
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        CanvasKt.Canvas(modifierPointerInput, (Function1) objRememberedValue3, composerStartRestartGroup, 0);
                        ProvidableCompositionLocal<NoteDemoStep> localNoteDemo = NoteDemoControlsKt.getLocalNoteDemo();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                        Object objConsume2 = composerStartRestartGroup.consume(localNoteDemo);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        noteDemoStep = (NoteDemoStep) objConsume2;
                        if (noteDemoStep != null) {
                            listEmptyList = noteDemoStep.getTargets();
                        } else {
                            listEmptyList = null;
                        }
                        if (listEmptyList == null) {
                            listEmptyList = CollectionsKt.emptyList();
                        }
                        if (listEmptyList.contains("教案选中格子")) {
                            composerStartRestartGroup.startReplaceGroup(93046319);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "");
                            arrayList5 = new ArrayList();
                            for (Object obj3 : arrayList3) {
                                if (set.contains(((LessonElement) obj3).getId())) {
                                    arrayList5.add(obj3);
                                }
                            }
                            arrayList6 = arrayList5;
                            lessonElement7 = (LessonElement) CollectionsKt.firstOrNull((List) arrayList6);
                            if (lessonElement7 == null) {
                                lessonElement8 = lessonElementActive;
                            } else {
                                lessonElement8 = lessonElement7;
                            }
                            if (lessonElement8 != null) {
                                composerStartRestartGroup.startReplaceGroup(972838172);
                                ComposerKt.sourceInformation(composerStartRestartGroup, "121@7502L934,121@7459L977");
                                final LessonPage lessonPage2 = lessonPagePage;
                                final List<String> list = listEmptyList;
                                BoxWithConstraintsKt.BoxWithConstraints(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), null, false, ComposableLambdaKt.rememberComposableLambda(-76470561, true, new Function3() { // from class: com.example.xie.workbench.lesson.LessonPreviewKt$$ExternalSyntheticLambda18
                                    @Override // kotlin.jvm.functions.Function3
                                    public final Object invoke(Object obj4, Object obj5, Object obj6) {
                                        return LessonPreviewKt.LessonPreviewOverlay_M8183LM$lambda$35$lambda$34(lessonPage2, density, arrayList6, lessonElement8, list, (BoxWithConstraintsScope) obj4, (Composer) obj5, ((Integer) obj6).intValue());
                                    }
                                }, composerStartRestartGroup, 54), composerStartRestartGroup, 3078, 6);
                                composer2 = composerStartRestartGroup;
                            } else {
                                composer2 = composerStartRestartGroup;
                                composer2.startReplaceGroup(85781655);
                            }
                            composer2.endReplaceGroup();
                        } else {
                            composer2 = composerStartRestartGroup;
                            composer2.startReplaceGroup(85781655);
                        }
                        composer2.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        offset3 = offset5;
                        lessonElement3 = lessonElement6;
                    }
                    objRememberedValue = new Function1() { // from class: com.example.xie.workbench.lesson.LessonPreviewKt$$ExternalSyntheticLambda14
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj4) {
                            return LessonPreviewKt.LessonPreviewOverlay_M8183LM$lambda$11$lambda$10(state, (DisposableEffectScope) obj4);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    EffectsKt.DisposableEffect(mode, id, (Function1) objRememberedValue, composerStartRestartGroup, 0);
                    List<LessonElement> elements3 = lessonPagePage.getElements();
                    String sheet2 = state.getSheet();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1283587638, "CC(remember):LessonPreview.kt#9igjgp");
                    zChangedInstance2 = composerStartRestartGroup.changedInstance(state) | composerStartRestartGroup.changedInstance(draft) | composerStartRestartGroup.changedInstance(lessonPagePage) | composerStartRestartGroup.changedInstance(arrayList2);
                    lessonPreviewKt$LessonPreviewOverlay$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                    if (zChangedInstance2) {
                        lessonPreviewKt$LessonPreviewOverlay$2$1RememberedValue = new LessonPreviewKt$LessonPreviewOverlay$2$1(state, draft, lessonPagePage, arrayList2, null);
                        composerStartRestartGroup.updateRememberedValue(lessonPreviewKt$LessonPreviewOverlay$2$1RememberedValue);
                    } else {
                        lessonPreviewKt$LessonPreviewOverlay$2$1RememberedValue = new LessonPreviewKt$LessonPreviewOverlay$2$1(state, draft, lessonPagePage, arrayList2, null);
                        composerStartRestartGroup.updateRememberedValue(lessonPreviewKt$LessonPreviewOverlay$2$1RememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    EffectsKt.LaunchedEffect(elements3, sheet2, (Function2) lessonPreviewKt$LessonPreviewOverlay$2$1RememberedValue, composerStartRestartGroup, 0);
                    if (lessonCellSelection3 == null) {
                        z5 = false;
                    } else {
                        z5 = false;
                    }
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1283603861, "CC(remember):LessonPreview.kt#9igjgp");
                    zChangedInstance3 = composerStartRestartGroup.changedInstance(state);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (zChangedInstance3) {
                        objRememberedValue2 = new Function0() { // from class: com.example.xie.workbench.lesson.LessonPreviewKt$$ExternalSyntheticLambda15
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return LessonPreviewKt.LessonPreviewOverlay_M8183LM$lambda$14$lambda$13(state);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    } else {
                        objRememberedValue2 = new Function0() { // from class: com.example.xie.workbench.lesson.LessonPreviewKt$$ExternalSyntheticLambda15
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return LessonPreviewKt.LessonPreviewOverlay_M8183LM$lambda$14$lambda$13(state);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    BackHandlerKt.BackHandler(z5, (Function0) objRememberedValue2, composerStartRestartGroup, 0, 0);
                    Modifier modifierFillMaxSize$default2 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxSize$default2);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    Composer composerM4636constructorimpl2 = Updater.m4636constructorimpl(composerStartRestartGroup);
                    Updater.m4644setimpl(composerM4636constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4644setimpl(composerM4636constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m4640initimpl(composerM4636constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m4642reconcileimpl(composerM4636constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m4644setimpl(composerM4636constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 89805828, "C81@3983L867,89@4902L1134,103@6038L1151,81@3914L3275,117@7226L7:LessonPreview.kt#l1jo0e");
                    Modifier modifierTestTag2 = TestTagKt.testTag(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), lowerCase + "_regions");
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 972726830, "CC(remember):LessonPreview.kt#9igjgp");
                    zChangedInstance4 = composerStartRestartGroup.changedInstance(draft) | composerStartRestartGroup.changedInstance(lessonPagePage) | composerStartRestartGroup.changed(z4) | composerStartRestartGroup.changedInstance(setIntersect) | composerStartRestartGroup.changed(z2) | composerStartRestartGroup.changedInstance(lessonElementActive) | composerStartRestartGroup.changedInstance(arrayList2) | composerStartRestartGroup.changedInstance(state);
                    Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                    if (zChangedInstance4) {
                        set = setIntersect;
                        z6 = z2;
                        obj = new Function1() { // from class: com.example.xie.workbench.lesson.LessonPreviewKt$$ExternalSyntheticLambda16
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj4) {
                                return LessonPreviewKt.LessonPreviewOverlay_M8183LM$lambda$35$lambda$22$lambda$21(draft, lessonPagePage, z4, set, z6, lessonElementActive, arrayList2, state, (SemanticsPropertyReceiver) obj4);
                            }
                        };
                        z7 = z4;
                        lessonPagePage = lessonPagePage;
                        draft = draft;
                        composerStartRestartGroup.updateRememberedValue(obj);
                    } else {
                        set = setIntersect;
                        z6 = z2;
                        obj = new Function1() { // from class: com.example.xie.workbench.lesson.LessonPreviewKt$$ExternalSyntheticLambda16
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj4) {
                                return LessonPreviewKt.LessonPreviewOverlay_M8183LM$lambda$35$lambda$22$lambda$21(draft, lessonPagePage, z4, set, z6, lessonElementActive, arrayList2, state, (SemanticsPropertyReceiver) obj4);
                            }
                        };
                        z7 = z4;
                        lessonPagePage = lessonPagePage;
                        draft = draft;
                        composerStartRestartGroup.updateRememberedValue(obj);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    Modifier modifierSemantics$default2 = SemanticsModifierKt.semantics$default(modifierTestTag2, false, (Function1) obj, 1, null);
                    Object[] objArr2 = {lessonPagePage, draft.getLesson().getActiveId(), density};
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 972756505, "CC(remember):LessonPreview.kt#9igjgp");
                    zChangedInstance5 = composerStartRestartGroup.changedInstance(lessonPagePage) | composerStartRestartGroup.changed(density) | composerStartRestartGroup.changed(stateRememberUpdatedState) | composerStartRestartGroup.changedInstance(workbenchState);
                    lessonPreviewKt$LessonPreviewOverlay$4$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                    if (zChangedInstance5) {
                        lessonPreviewKt$LessonPreviewOverlay$4$2$1RememberedValue = new LessonPreviewKt$LessonPreviewOverlay$4$2$1(lessonPagePage, density, stateRememberUpdatedState, state);
                        composerStartRestartGroup.updateRememberedValue(lessonPreviewKt$LessonPreviewOverlay$4$2$1RememberedValue);
                    } else {
                        lessonPreviewKt$LessonPreviewOverlay$4$2$1RememberedValue = new LessonPreviewKt$LessonPreviewOverlay$4$2$1(lessonPagePage, density, stateRememberUpdatedState, state);
                        composerStartRestartGroup.updateRememberedValue(lessonPreviewKt$LessonPreviewOverlay$4$2$1RememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    Modifier modifierPointerInput2 = SuspendingPointerInputFilterKt.pointerInput(modifierSemantics$default2, objArr2, (PointerInputEventHandler) lessonPreviewKt$LessonPreviewOverlay$4$2$1RememberedValue);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 972792874, "CC(remember):LessonPreview.kt#9igjgp");
                    boolean zChangedInstance8 = composerStartRestartGroup.changedInstance(lessonPagePage) | composerStartRestartGroup.changed(density);
                    if ((i5 & 7168) == 2048) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    zChangedInstance6 = zChangedInstance8 | z8 | composerStartRestartGroup.changedInstance(lessonElement5) | composerStartRestartGroup.changed(z6) | composerStartRestartGroup.changed(z7) | composerStartRestartGroup.changedInstance(set) | composerStartRestartGroup.changedInstance(lessonElementActive) | composerStartRestartGroup.changedInstance(draft);
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (zChangedInstance6) {
                        final EditorDraft editorDraft3 = draft;
                        final LessonPage lessonPage3 = lessonPagePage;
                        final Set set4 = set;
                        final boolean z10 = z7;
                        final LessonElement lessonElement10 = lessonElement5;
                        final Offset offset7 = offset4;
                        Function1 function2 = new Function1() { // from class: com.example.xie.workbench.lesson.LessonPreviewKt$$ExternalSyntheticLambda17
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj4) {
                                return LessonPreviewKt.LessonPreviewOverlay_M8183LM$lambda$35$lambda$27$lambda$26(lessonPage3, density, offset7, lessonElement10, z6, z10, set4, lessonElementActive, editorDraft3, (DrawScope) obj4);
                            }
                        };
                        offset5 = offset7;
                        lessonElement6 = lessonElement10;
                        set = set4;
                        lessonElementActive = lessonElementActive;
                        lessonPagePage = lessonPage3;
                        composerStartRestartGroup.updateRememberedValue(function2);
                        objRememberedValue3 = function2;
                    } else {
                        final EditorDraft editorDraft4 = draft;
                        final LessonPage lessonPage4 = lessonPagePage;
                        final Set set5 = set;
                        final boolean z11 = z7;
                        final LessonElement lessonElement11 = lessonElement5;
                        final Offset offset8 = offset4;
                        Function1 function3 = new Function1() { // from class: com.example.xie.workbench.lesson.LessonPreviewKt$$ExternalSyntheticLambda17
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj4) {
                                return LessonPreviewKt.LessonPreviewOverlay_M8183LM$lambda$35$lambda$27$lambda$26(lessonPage4, density, offset8, lessonElement11, z6, z11, set5, lessonElementActive, editorDraft4, (DrawScope) obj4);
                            }
                        };
                        offset5 = offset8;
                        lessonElement6 = lessonElement11;
                        set = set5;
                        lessonElementActive = lessonElementActive;
                        lessonPagePage = lessonPage4;
                        composerStartRestartGroup.updateRememberedValue(function3);
                        objRememberedValue3 = function3;
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    CanvasKt.Canvas(modifierPointerInput2, (Function1) objRememberedValue3, composerStartRestartGroup, 0);
                    ProvidableCompositionLocal<NoteDemoStep> localNoteDemo2 = NoteDemoControlsKt.getLocalNoteDemo();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object objConsume3 = composerStartRestartGroup.consume(localNoteDemo2);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    noteDemoStep = (NoteDemoStep) objConsume3;
                    if (noteDemoStep != null) {
                        listEmptyList = noteDemoStep.getTargets();
                    } else {
                        listEmptyList = null;
                    }
                    if (listEmptyList == null) {
                        listEmptyList = CollectionsKt.emptyList();
                    }
                    if (listEmptyList.contains("教案选中格子")) {
                        composerStartRestartGroup.startReplaceGroup(93046319);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "");
                        arrayList5 = new ArrayList();
                        while (r2.hasNext()) {
                            if (set.contains(((LessonElement) obj3).getId())) {
                                arrayList5.add(obj3);
                            }
                        }
                        arrayList6 = arrayList5;
                        lessonElement7 = (LessonElement) CollectionsKt.firstOrNull((List) arrayList6);
                        if (lessonElement7 == null) {
                            lessonElement8 = lessonElementActive;
                        } else {
                            lessonElement8 = lessonElement7;
                        }
                        if (lessonElement8 != null) {
                            composerStartRestartGroup.startReplaceGroup(972838172);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "121@7502L934,121@7459L977");
                            final LessonPage lessonPage5 = lessonPagePage;
                            final List list2 = listEmptyList;
                            BoxWithConstraintsKt.BoxWithConstraints(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), null, false, ComposableLambdaKt.rememberComposableLambda(-76470561, true, new Function3() { // from class: com.example.xie.workbench.lesson.LessonPreviewKt$$ExternalSyntheticLambda18
                                @Override // kotlin.jvm.functions.Function3
                                public final Object invoke(Object obj4, Object obj5, Object obj6) {
                                    return LessonPreviewKt.LessonPreviewOverlay_M8183LM$lambda$35$lambda$34(lessonPage5, density, arrayList6, lessonElement8, list2, (BoxWithConstraintsScope) obj4, (Composer) obj5, ((Integer) obj6).intValue());
                                }
                            }, composerStartRestartGroup, 54), composerStartRestartGroup, 3078, 6);
                            composer2 = composerStartRestartGroup;
                        } else {
                            composer2 = composerStartRestartGroup;
                            composer2.startReplaceGroup(85781655);
                        }
                        composer2.endReplaceGroup();
                    } else {
                        composer2 = composerStartRestartGroup;
                        composer2.startReplaceGroup(85781655);
                    }
                    composer2.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    offset3 = offset5;
                    lessonElement3 = lessonElement6;
                } else {
                    workbenchState = state;
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    lessonElement3 = lessonElement2;
                    offset3 = offset2;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final WorkbenchState workbenchState2 = workbenchState;
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.lesson.LessonPreviewKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj4, Object obj5) {
                            return LessonPreviewKt.LessonPreviewOverlay_M8183LM$lambda$36(workbenchState2, editorDraft, lessonElement3, offset3, i, i2, (Composer) obj4, ((Integer) obj5).intValue());
                        }
                    });
                }
            }
            i6 |= 3072;
            offset2 = offset;
            i5 = i6;
            if ((i5 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i5 & 1)) {
                if (i7 != 0) {
                    lessonElement4 = null;
                } else {
                    lessonElement4 = lessonElement2;
                }
                if (i3 != 0) {
                    offset4 = null;
                } else {
                    offset4 = offset2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-986372751, i5, -1, "com.example.xie.workbench.lesson.LessonPreviewOverlay (LessonPreview.kt:58)");
                }
                lessonPagePage = draft.getLesson().page(draft.getPage());
                lessonElementActive = draft.getLesson().active(draft.getPage());
                String lowerCase2 = draft.getMode().name().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                ProvidableCompositionLocal<Density> localDensity2 = CompositionLocalsKt.getLocalDensity();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume4 = composerStartRestartGroup.consume(localDensity2);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                density = (Density) objConsume4;
                List<LessonElement> elements4 = lessonPagePage.getElements();
                arrayList = new ArrayList();
                while (r0.hasNext()) {
                    if (((LessonElement) obj2).isCell()) {
                        arrayList.add(obj2);
                    }
                }
                arrayList2 = arrayList;
                lessonCellSelection = state.getLessonCellSelection();
                if (lessonCellSelection == null) {
                    lessonCellSelection2 = null;
                } else {
                    lessonCellSelection2 = null;
                }
                if (lessonCellSelection2 != null) {
                    z2 = false;
                } else {
                    z2 = false;
                }
                if (lessonCellSelection2 == null) {
                    z3 = false;
                } else {
                    z3 = false;
                }
                if (lessonCellSelection2 != null) {
                    setEmptySet = lessonCellSelection2.getIds();
                } else {
                    setEmptySet = null;
                }
                if (setEmptySet == null) {
                    setEmptySet = SetsKt.emptySet();
                }
                Set<String> set6 = setEmptySet;
                arrayList3 = arrayList2;
                z4 = z3;
                arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
                while (it.hasNext()) {
                    arrayList4.add(((LessonElement) it.next()).getId());
                }
                setIntersect = CollectionsKt.intersect(set6, CollectionsKt.toSet(arrayList4));
                stateRememberUpdatedState = SnapshotStateKt.rememberUpdatedState(Boolean.valueOf(z2), composerStartRestartGroup, 0);
                CreationMode mode2 = draft.getMode();
                String id2 = lessonPagePage.getId();
                lessonCellSelection3 = lessonCellSelection2;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1283583727, "CC(remember):LessonPreview.kt#9igjgp");
                zChangedInstance = composerStartRestartGroup.changedInstance(state);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance) {
                    lessonElement5 = lessonElement4;
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    EffectsKt.DisposableEffect(mode2, id2, (Function1) objRememberedValue, composerStartRestartGroup, 0);
                    List<LessonElement> elements5 = lessonPagePage.getElements();
                    String sheet3 = state.getSheet();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1283587638, "CC(remember):LessonPreview.kt#9igjgp");
                    zChangedInstance2 = composerStartRestartGroup.changedInstance(state) | composerStartRestartGroup.changedInstance(draft) | composerStartRestartGroup.changedInstance(lessonPagePage) | composerStartRestartGroup.changedInstance(arrayList2);
                    lessonPreviewKt$LessonPreviewOverlay$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                    if (zChangedInstance2) {
                        lessonPreviewKt$LessonPreviewOverlay$2$1RememberedValue = new LessonPreviewKt$LessonPreviewOverlay$2$1(state, draft, lessonPagePage, arrayList2, null);
                        composerStartRestartGroup.updateRememberedValue(lessonPreviewKt$LessonPreviewOverlay$2$1RememberedValue);
                    } else {
                        lessonPreviewKt$LessonPreviewOverlay$2$1RememberedValue = new LessonPreviewKt$LessonPreviewOverlay$2$1(state, draft, lessonPagePage, arrayList2, null);
                        composerStartRestartGroup.updateRememberedValue(lessonPreviewKt$LessonPreviewOverlay$2$1RememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    EffectsKt.LaunchedEffect(elements5, sheet3, (Function2) lessonPreviewKt$LessonPreviewOverlay$2$1RememberedValue, composerStartRestartGroup, 0);
                    if (lessonCellSelection3 == null) {
                        z5 = false;
                    } else {
                        z5 = false;
                    }
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1283603861, "CC(remember):LessonPreview.kt#9igjgp");
                    zChangedInstance3 = composerStartRestartGroup.changedInstance(state);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (zChangedInstance3) {
                        objRememberedValue2 = new Function0() { // from class: com.example.xie.workbench.lesson.LessonPreviewKt$$ExternalSyntheticLambda15
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return LessonPreviewKt.LessonPreviewOverlay_M8183LM$lambda$14$lambda$13(state);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    } else {
                        objRememberedValue2 = new Function0() { // from class: com.example.xie.workbench.lesson.LessonPreviewKt$$ExternalSyntheticLambda15
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return LessonPreviewKt.LessonPreviewOverlay_M8183LM$lambda$14$lambda$13(state);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    BackHandlerKt.BackHandler(z5, (Function0) objRememberedValue2, composerStartRestartGroup, 0, 0);
                    Modifier modifierFillMaxSize$default3 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy3 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxSize$default3);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    Composer composerM4636constructorimpl3 = Updater.m4636constructorimpl(composerStartRestartGroup);
                    Updater.m4644setimpl(composerM4636constructorimpl3, measurePolicyMaybeCachedBoxMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4644setimpl(composerM4636constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m4640initimpl(composerM4636constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m4642reconcileimpl(composerM4636constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m4644setimpl(composerM4636constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 89805828, "C81@3983L867,89@4902L1134,103@6038L1151,81@3914L3275,117@7226L7:LessonPreview.kt#l1jo0e");
                    Modifier modifierTestTag3 = TestTagKt.testTag(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), lowerCase2 + "_regions");
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 972726830, "CC(remember):LessonPreview.kt#9igjgp");
                    zChangedInstance4 = composerStartRestartGroup.changedInstance(draft) | composerStartRestartGroup.changedInstance(lessonPagePage) | composerStartRestartGroup.changed(z4) | composerStartRestartGroup.changedInstance(setIntersect) | composerStartRestartGroup.changed(z2) | composerStartRestartGroup.changedInstance(lessonElementActive) | composerStartRestartGroup.changedInstance(arrayList2) | composerStartRestartGroup.changedInstance(state);
                    Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                    if (zChangedInstance4) {
                        set = setIntersect;
                        z6 = z2;
                        obj = new Function1() { // from class: com.example.xie.workbench.lesson.LessonPreviewKt$$ExternalSyntheticLambda16
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj4) {
                                return LessonPreviewKt.LessonPreviewOverlay_M8183LM$lambda$35$lambda$22$lambda$21(draft, lessonPagePage, z4, set, z6, lessonElementActive, arrayList2, state, (SemanticsPropertyReceiver) obj4);
                            }
                        };
                        z7 = z4;
                        lessonPagePage = lessonPagePage;
                        draft = draft;
                        composerStartRestartGroup.updateRememberedValue(obj);
                    } else {
                        set = setIntersect;
                        z6 = z2;
                        obj = new Function1() { // from class: com.example.xie.workbench.lesson.LessonPreviewKt$$ExternalSyntheticLambda16
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj4) {
                                return LessonPreviewKt.LessonPreviewOverlay_M8183LM$lambda$35$lambda$22$lambda$21(draft, lessonPagePage, z4, set, z6, lessonElementActive, arrayList2, state, (SemanticsPropertyReceiver) obj4);
                            }
                        };
                        z7 = z4;
                        lessonPagePage = lessonPagePage;
                        draft = draft;
                        composerStartRestartGroup.updateRememberedValue(obj);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    Modifier modifierSemantics$default3 = SemanticsModifierKt.semantics$default(modifierTestTag3, false, (Function1) obj, 1, null);
                    Object[] objArr3 = {lessonPagePage, draft.getLesson().getActiveId(), density};
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 972756505, "CC(remember):LessonPreview.kt#9igjgp");
                    zChangedInstance5 = composerStartRestartGroup.changedInstance(lessonPagePage) | composerStartRestartGroup.changed(density) | composerStartRestartGroup.changed(stateRememberUpdatedState) | composerStartRestartGroup.changedInstance(workbenchState);
                    lessonPreviewKt$LessonPreviewOverlay$4$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                    if (zChangedInstance5) {
                        lessonPreviewKt$LessonPreviewOverlay$4$2$1RememberedValue = new LessonPreviewKt$LessonPreviewOverlay$4$2$1(lessonPagePage, density, stateRememberUpdatedState, state);
                        composerStartRestartGroup.updateRememberedValue(lessonPreviewKt$LessonPreviewOverlay$4$2$1RememberedValue);
                    } else {
                        lessonPreviewKt$LessonPreviewOverlay$4$2$1RememberedValue = new LessonPreviewKt$LessonPreviewOverlay$4$2$1(lessonPagePage, density, stateRememberUpdatedState, state);
                        composerStartRestartGroup.updateRememberedValue(lessonPreviewKt$LessonPreviewOverlay$4$2$1RememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    Modifier modifierPointerInput3 = SuspendingPointerInputFilterKt.pointerInput(modifierSemantics$default3, objArr3, (PointerInputEventHandler) lessonPreviewKt$LessonPreviewOverlay$4$2$1RememberedValue);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 972792874, "CC(remember):LessonPreview.kt#9igjgp");
                    boolean zChangedInstance9 = composerStartRestartGroup.changedInstance(lessonPagePage) | composerStartRestartGroup.changed(density);
                    if ((i5 & 7168) == 2048) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    zChangedInstance6 = zChangedInstance9 | z8 | composerStartRestartGroup.changedInstance(lessonElement5) | composerStartRestartGroup.changed(z6) | composerStartRestartGroup.changed(z7) | composerStartRestartGroup.changedInstance(set) | composerStartRestartGroup.changedInstance(lessonElementActive) | composerStartRestartGroup.changedInstance(draft);
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (zChangedInstance6) {
                        final EditorDraft editorDraft5 = draft;
                        final LessonPage lessonPage6 = lessonPagePage;
                        final Set set7 = set;
                        final boolean z12 = z7;
                        final LessonElement lessonElement12 = lessonElement5;
                        final Offset offset9 = offset4;
                        Function1 function4 = new Function1() { // from class: com.example.xie.workbench.lesson.LessonPreviewKt$$ExternalSyntheticLambda17
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj4) {
                                return LessonPreviewKt.LessonPreviewOverlay_M8183LM$lambda$35$lambda$27$lambda$26(lessonPage6, density, offset9, lessonElement12, z6, z12, set7, lessonElementActive, editorDraft5, (DrawScope) obj4);
                            }
                        };
                        offset5 = offset9;
                        lessonElement6 = lessonElement12;
                        set = set7;
                        lessonElementActive = lessonElementActive;
                        lessonPagePage = lessonPage6;
                        composerStartRestartGroup.updateRememberedValue(function4);
                        objRememberedValue3 = function4;
                    } else {
                        final EditorDraft editorDraft6 = draft;
                        final LessonPage lessonPage7 = lessonPagePage;
                        final Set set8 = set;
                        final boolean z13 = z7;
                        final LessonElement lessonElement13 = lessonElement5;
                        final Offset offset10 = offset4;
                        Function1 function5 = new Function1() { // from class: com.example.xie.workbench.lesson.LessonPreviewKt$$ExternalSyntheticLambda17
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj4) {
                                return LessonPreviewKt.LessonPreviewOverlay_M8183LM$lambda$35$lambda$27$lambda$26(lessonPage7, density, offset10, lessonElement13, z6, z13, set8, lessonElementActive, editorDraft6, (DrawScope) obj4);
                            }
                        };
                        offset5 = offset10;
                        lessonElement6 = lessonElement13;
                        set = set8;
                        lessonElementActive = lessonElementActive;
                        lessonPagePage = lessonPage7;
                        composerStartRestartGroup.updateRememberedValue(function5);
                        objRememberedValue3 = function5;
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    CanvasKt.Canvas(modifierPointerInput3, (Function1) objRememberedValue3, composerStartRestartGroup, 0);
                    ProvidableCompositionLocal<NoteDemoStep> localNoteDemo3 = NoteDemoControlsKt.getLocalNoteDemo();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object objConsume5 = composerStartRestartGroup.consume(localNoteDemo3);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    noteDemoStep = (NoteDemoStep) objConsume5;
                    if (noteDemoStep != null) {
                        listEmptyList = noteDemoStep.getTargets();
                    } else {
                        listEmptyList = null;
                    }
                    if (listEmptyList == null) {
                        listEmptyList = CollectionsKt.emptyList();
                    }
                    if (listEmptyList.contains("教案选中格子")) {
                        composerStartRestartGroup.startReplaceGroup(93046319);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "");
                        arrayList5 = new ArrayList();
                        while (r2.hasNext()) {
                            if (set.contains(((LessonElement) obj3).getId())) {
                                arrayList5.add(obj3);
                            }
                        }
                        arrayList6 = arrayList5;
                        lessonElement7 = (LessonElement) CollectionsKt.firstOrNull((List) arrayList6);
                        if (lessonElement7 == null) {
                            lessonElement8 = lessonElementActive;
                        } else {
                            lessonElement8 = lessonElement7;
                        }
                        if (lessonElement8 != null) {
                            composerStartRestartGroup.startReplaceGroup(972838172);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "121@7502L934,121@7459L977");
                            final LessonPage lessonPage8 = lessonPagePage;
                            final List list3 = listEmptyList;
                            BoxWithConstraintsKt.BoxWithConstraints(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), null, false, ComposableLambdaKt.rememberComposableLambda(-76470561, true, new Function3() { // from class: com.example.xie.workbench.lesson.LessonPreviewKt$$ExternalSyntheticLambda18
                                @Override // kotlin.jvm.functions.Function3
                                public final Object invoke(Object obj4, Object obj5, Object obj6) {
                                    return LessonPreviewKt.LessonPreviewOverlay_M8183LM$lambda$35$lambda$34(lessonPage8, density, arrayList6, lessonElement8, list3, (BoxWithConstraintsScope) obj4, (Composer) obj5, ((Integer) obj6).intValue());
                                }
                            }, composerStartRestartGroup, 54), composerStartRestartGroup, 3078, 6);
                            composer2 = composerStartRestartGroup;
                        } else {
                            composer2 = composerStartRestartGroup;
                            composer2.startReplaceGroup(85781655);
                        }
                        composer2.endReplaceGroup();
                    } else {
                        composer2 = composerStartRestartGroup;
                        composer2.startReplaceGroup(85781655);
                    }
                    composer2.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    offset3 = offset5;
                    lessonElement3 = lessonElement6;
                } else {
                    lessonElement5 = lessonElement4;
                }
                objRememberedValue = new Function1() { // from class: com.example.xie.workbench.lesson.LessonPreviewKt$$ExternalSyntheticLambda14
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj4) {
                        return LessonPreviewKt.LessonPreviewOverlay_M8183LM$lambda$11$lambda$10(state, (DisposableEffectScope) obj4);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                EffectsKt.DisposableEffect(mode2, id2, (Function1) objRememberedValue, composerStartRestartGroup, 0);
                List<LessonElement> elements6 = lessonPagePage.getElements();
                String sheet4 = state.getSheet();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1283587638, "CC(remember):LessonPreview.kt#9igjgp");
                zChangedInstance2 = composerStartRestartGroup.changedInstance(state) | composerStartRestartGroup.changedInstance(draft) | composerStartRestartGroup.changedInstance(lessonPagePage) | composerStartRestartGroup.changedInstance(arrayList2);
                lessonPreviewKt$LessonPreviewOverlay$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance2) {
                    lessonPreviewKt$LessonPreviewOverlay$2$1RememberedValue = new LessonPreviewKt$LessonPreviewOverlay$2$1(state, draft, lessonPagePage, arrayList2, null);
                    composerStartRestartGroup.updateRememberedValue(lessonPreviewKt$LessonPreviewOverlay$2$1RememberedValue);
                } else {
                    lessonPreviewKt$LessonPreviewOverlay$2$1RememberedValue = new LessonPreviewKt$LessonPreviewOverlay$2$1(state, draft, lessonPagePage, arrayList2, null);
                    composerStartRestartGroup.updateRememberedValue(lessonPreviewKt$LessonPreviewOverlay$2$1RememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                EffectsKt.LaunchedEffect(elements6, sheet4, (Function2) lessonPreviewKt$LessonPreviewOverlay$2$1RememberedValue, composerStartRestartGroup, 0);
                if (lessonCellSelection3 == null) {
                    z5 = false;
                } else {
                    z5 = false;
                }
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1283603861, "CC(remember):LessonPreview.kt#9igjgp");
                zChangedInstance3 = composerStartRestartGroup.changedInstance(state);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance3) {
                    objRememberedValue2 = new Function0() { // from class: com.example.xie.workbench.lesson.LessonPreviewKt$$ExternalSyntheticLambda15
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return LessonPreviewKt.LessonPreviewOverlay_M8183LM$lambda$14$lambda$13(state);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                } else {
                    objRememberedValue2 = new Function0() { // from class: com.example.xie.workbench.lesson.LessonPreviewKt$$ExternalSyntheticLambda15
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return LessonPreviewKt.LessonPreviewOverlay_M8183LM$lambda$14$lambda$13(state);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                BackHandlerKt.BackHandler(z5, (Function0) objRememberedValue2, composerStartRestartGroup, 0, 0);
                Modifier modifierFillMaxSize$default4 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy4 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxSize$default4);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor);
                } else {
                    composerStartRestartGroup.useNode();
                }
                Composer composerM4636constructorimpl4 = Updater.m4636constructorimpl(composerStartRestartGroup);
                Updater.m4644setimpl(composerM4636constructorimpl4, measurePolicyMaybeCachedBoxMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4644setimpl(composerM4636constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4640initimpl(composerM4636constructorimpl4, Integer.valueOf(iHashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4642reconcileimpl(composerM4636constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4644setimpl(composerM4636constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance4 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 89805828, "C81@3983L867,89@4902L1134,103@6038L1151,81@3914L3275,117@7226L7:LessonPreview.kt#l1jo0e");
                Modifier modifierTestTag4 = TestTagKt.testTag(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), lowerCase2 + "_regions");
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 972726830, "CC(remember):LessonPreview.kt#9igjgp");
                zChangedInstance4 = composerStartRestartGroup.changedInstance(draft) | composerStartRestartGroup.changedInstance(lessonPagePage) | composerStartRestartGroup.changed(z4) | composerStartRestartGroup.changedInstance(setIntersect) | composerStartRestartGroup.changed(z2) | composerStartRestartGroup.changedInstance(lessonElementActive) | composerStartRestartGroup.changedInstance(arrayList2) | composerStartRestartGroup.changedInstance(state);
                Object objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance4) {
                    set = setIntersect;
                    z6 = z2;
                    obj = new Function1() { // from class: com.example.xie.workbench.lesson.LessonPreviewKt$$ExternalSyntheticLambda16
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj4) {
                            return LessonPreviewKt.LessonPreviewOverlay_M8183LM$lambda$35$lambda$22$lambda$21(draft, lessonPagePage, z4, set, z6, lessonElementActive, arrayList2, state, (SemanticsPropertyReceiver) obj4);
                        }
                    };
                    z7 = z4;
                    lessonPagePage = lessonPagePage;
                    draft = draft;
                    composerStartRestartGroup.updateRememberedValue(obj);
                } else {
                    set = setIntersect;
                    z6 = z2;
                    obj = new Function1() { // from class: com.example.xie.workbench.lesson.LessonPreviewKt$$ExternalSyntheticLambda16
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj4) {
                            return LessonPreviewKt.LessonPreviewOverlay_M8183LM$lambda$35$lambda$22$lambda$21(draft, lessonPagePage, z4, set, z6, lessonElementActive, arrayList2, state, (SemanticsPropertyReceiver) obj4);
                        }
                    };
                    z7 = z4;
                    lessonPagePage = lessonPagePage;
                    draft = draft;
                    composerStartRestartGroup.updateRememberedValue(obj);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                Modifier modifierSemantics$default4 = SemanticsModifierKt.semantics$default(modifierTestTag4, false, (Function1) obj, 1, null);
                Object[] objArr4 = {lessonPagePage, draft.getLesson().getActiveId(), density};
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 972756505, "CC(remember):LessonPreview.kt#9igjgp");
                zChangedInstance5 = composerStartRestartGroup.changedInstance(lessonPagePage) | composerStartRestartGroup.changed(density) | composerStartRestartGroup.changed(stateRememberUpdatedState) | composerStartRestartGroup.changedInstance(workbenchState);
                lessonPreviewKt$LessonPreviewOverlay$4$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance5) {
                    lessonPreviewKt$LessonPreviewOverlay$4$2$1RememberedValue = new LessonPreviewKt$LessonPreviewOverlay$4$2$1(lessonPagePage, density, stateRememberUpdatedState, state);
                    composerStartRestartGroup.updateRememberedValue(lessonPreviewKt$LessonPreviewOverlay$4$2$1RememberedValue);
                } else {
                    lessonPreviewKt$LessonPreviewOverlay$4$2$1RememberedValue = new LessonPreviewKt$LessonPreviewOverlay$4$2$1(lessonPagePage, density, stateRememberUpdatedState, state);
                    composerStartRestartGroup.updateRememberedValue(lessonPreviewKt$LessonPreviewOverlay$4$2$1RememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                Modifier modifierPointerInput4 = SuspendingPointerInputFilterKt.pointerInput(modifierSemantics$default4, objArr4, (PointerInputEventHandler) lessonPreviewKt$LessonPreviewOverlay$4$2$1RememberedValue);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 972792874, "CC(remember):LessonPreview.kt#9igjgp");
                boolean zChangedInstance10 = composerStartRestartGroup.changedInstance(lessonPagePage) | composerStartRestartGroup.changed(density);
                if ((i5 & 7168) == 2048) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                zChangedInstance6 = zChangedInstance10 | z8 | composerStartRestartGroup.changedInstance(lessonElement5) | composerStartRestartGroup.changed(z6) | composerStartRestartGroup.changed(z7) | composerStartRestartGroup.changedInstance(set) | composerStartRestartGroup.changedInstance(lessonElementActive) | composerStartRestartGroup.changedInstance(draft);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance6) {
                    final EditorDraft editorDraft7 = draft;
                    final LessonPage lessonPage9 = lessonPagePage;
                    final Set set9 = set;
                    final boolean z14 = z7;
                    final LessonElement lessonElement14 = lessonElement5;
                    final Offset offset11 = offset4;
                    Function1 function6 = new Function1() { // from class: com.example.xie.workbench.lesson.LessonPreviewKt$$ExternalSyntheticLambda17
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj4) {
                            return LessonPreviewKt.LessonPreviewOverlay_M8183LM$lambda$35$lambda$27$lambda$26(lessonPage9, density, offset11, lessonElement14, z6, z14, set9, lessonElementActive, editorDraft7, (DrawScope) obj4);
                        }
                    };
                    offset5 = offset11;
                    lessonElement6 = lessonElement14;
                    set = set9;
                    lessonElementActive = lessonElementActive;
                    lessonPagePage = lessonPage9;
                    composerStartRestartGroup.updateRememberedValue(function6);
                    objRememberedValue3 = function6;
                } else {
                    final EditorDraft editorDraft8 = draft;
                    final LessonPage lessonPage10 = lessonPagePage;
                    final Set set10 = set;
                    final boolean z15 = z7;
                    final LessonElement lessonElement15 = lessonElement5;
                    final Offset offset12 = offset4;
                    Function1 function7 = new Function1() { // from class: com.example.xie.workbench.lesson.LessonPreviewKt$$ExternalSyntheticLambda17
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj4) {
                            return LessonPreviewKt.LessonPreviewOverlay_M8183LM$lambda$35$lambda$27$lambda$26(lessonPage10, density, offset12, lessonElement15, z6, z15, set10, lessonElementActive, editorDraft8, (DrawScope) obj4);
                        }
                    };
                    offset5 = offset12;
                    lessonElement6 = lessonElement15;
                    set = set10;
                    lessonElementActive = lessonElementActive;
                    lessonPagePage = lessonPage10;
                    composerStartRestartGroup.updateRememberedValue(function7);
                    objRememberedValue3 = function7;
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                CanvasKt.Canvas(modifierPointerInput4, (Function1) objRememberedValue3, composerStartRestartGroup, 0);
                ProvidableCompositionLocal<NoteDemoStep> localNoteDemo4 = NoteDemoControlsKt.getLocalNoteDemo();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume6 = composerStartRestartGroup.consume(localNoteDemo4);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                noteDemoStep = (NoteDemoStep) objConsume6;
                if (noteDemoStep != null) {
                    listEmptyList = noteDemoStep.getTargets();
                } else {
                    listEmptyList = null;
                }
                if (listEmptyList == null) {
                    listEmptyList = CollectionsKt.emptyList();
                }
                if (listEmptyList.contains("教案选中格子")) {
                    composerStartRestartGroup.startReplaceGroup(93046319);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "");
                    arrayList5 = new ArrayList();
                    while (r2.hasNext()) {
                        if (set.contains(((LessonElement) obj3).getId())) {
                            arrayList5.add(obj3);
                        }
                    }
                    arrayList6 = arrayList5;
                    lessonElement7 = (LessonElement) CollectionsKt.firstOrNull((List) arrayList6);
                    if (lessonElement7 == null) {
                        lessonElement8 = lessonElementActive;
                    } else {
                        lessonElement8 = lessonElement7;
                    }
                    if (lessonElement8 != null) {
                        composerStartRestartGroup.startReplaceGroup(972838172);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "121@7502L934,121@7459L977");
                        final LessonPage lessonPage11 = lessonPagePage;
                        final List list4 = listEmptyList;
                        BoxWithConstraintsKt.BoxWithConstraints(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), null, false, ComposableLambdaKt.rememberComposableLambda(-76470561, true, new Function3() { // from class: com.example.xie.workbench.lesson.LessonPreviewKt$$ExternalSyntheticLambda18
                            @Override // kotlin.jvm.functions.Function3
                            public final Object invoke(Object obj4, Object obj5, Object obj6) {
                                return LessonPreviewKt.LessonPreviewOverlay_M8183LM$lambda$35$lambda$34(lessonPage11, density, arrayList6, lessonElement8, list4, (BoxWithConstraintsScope) obj4, (Composer) obj5, ((Integer) obj6).intValue());
                            }
                        }, composerStartRestartGroup, 54), composerStartRestartGroup, 3078, 6);
                        composer2 = composerStartRestartGroup;
                    } else {
                        composer2 = composerStartRestartGroup;
                        composer2.startReplaceGroup(85781655);
                    }
                    composer2.endReplaceGroup();
                } else {
                    composer2 = composerStartRestartGroup;
                    composer2.startReplaceGroup(85781655);
                }
                composer2.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                offset3 = offset5;
                lessonElement3 = lessonElement6;
            } else {
                workbenchState = state;
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                lessonElement3 = lessonElement2;
                offset3 = offset2;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final WorkbenchState workbenchState3 = workbenchState;
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.lesson.LessonPreviewKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj4, Object obj5) {
                        return LessonPreviewKt.LessonPreviewOverlay_M8183LM$lambda$36(workbenchState3, editorDraft, lessonElement3, offset3, i, i2, (Composer) obj4, ((Integer) obj5).intValue());
                    }
                });
            }
        }
        i6 |= KyberEngine.KyberPolyBytes;
        lessonElement2 = lessonElement;
        i3 = i2 & 8;
        if (i3 != 0) {
            if ((i & 3072) == 0) {
                offset2 = offset;
                if (composerStartRestartGroup.changed(offset2)) {
                    i4 = 2048;
                } else {
                    i4 = 1024;
                }
                i6 |= i4;
            }
            i5 = i6;
            if ((i5 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i5 & 1)) {
                if (i7 != 0) {
                    lessonElement4 = null;
                } else {
                    lessonElement4 = lessonElement2;
                }
                if (i3 != 0) {
                    offset4 = null;
                } else {
                    offset4 = offset2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-986372751, i5, -1, "com.example.xie.workbench.lesson.LessonPreviewOverlay (LessonPreview.kt:58)");
                }
                lessonPagePage = draft.getLesson().page(draft.getPage());
                lessonElementActive = draft.getLesson().active(draft.getPage());
                String lowerCase3 = draft.getMode().name().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
                ProvidableCompositionLocal<Density> localDensity3 = CompositionLocalsKt.getLocalDensity();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume7 = composerStartRestartGroup.consume(localDensity3);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                density = (Density) objConsume7;
                List<LessonElement> elements7 = lessonPagePage.getElements();
                arrayList = new ArrayList();
                while (r0.hasNext()) {
                    if (((LessonElement) obj2).isCell()) {
                        arrayList.add(obj2);
                    }
                }
                arrayList2 = arrayList;
                lessonCellSelection = state.getLessonCellSelection();
                if (lessonCellSelection == null) {
                    lessonCellSelection2 = null;
                } else {
                    lessonCellSelection2 = null;
                }
                if (lessonCellSelection2 != null) {
                    z2 = false;
                } else {
                    z2 = false;
                }
                if (lessonCellSelection2 == null) {
                    z3 = false;
                } else {
                    z3 = false;
                }
                if (lessonCellSelection2 != null) {
                    setEmptySet = lessonCellSelection2.getIds();
                } else {
                    setEmptySet = null;
                }
                if (setEmptySet == null) {
                    setEmptySet = SetsKt.emptySet();
                }
                Set<String> set11 = setEmptySet;
                arrayList3 = arrayList2;
                z4 = z3;
                arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
                while (it.hasNext()) {
                    arrayList4.add(((LessonElement) it.next()).getId());
                }
                setIntersect = CollectionsKt.intersect(set11, CollectionsKt.toSet(arrayList4));
                stateRememberUpdatedState = SnapshotStateKt.rememberUpdatedState(Boolean.valueOf(z2), composerStartRestartGroup, 0);
                CreationMode mode3 = draft.getMode();
                String id3 = lessonPagePage.getId();
                lessonCellSelection3 = lessonCellSelection2;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1283583727, "CC(remember):LessonPreview.kt#9igjgp");
                zChangedInstance = composerStartRestartGroup.changedInstance(state);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance) {
                    lessonElement5 = lessonElement4;
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    EffectsKt.DisposableEffect(mode3, id3, (Function1) objRememberedValue, composerStartRestartGroup, 0);
                    List<LessonElement> elements8 = lessonPagePage.getElements();
                    String sheet5 = state.getSheet();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1283587638, "CC(remember):LessonPreview.kt#9igjgp");
                    zChangedInstance2 = composerStartRestartGroup.changedInstance(state) | composerStartRestartGroup.changedInstance(draft) | composerStartRestartGroup.changedInstance(lessonPagePage) | composerStartRestartGroup.changedInstance(arrayList2);
                    lessonPreviewKt$LessonPreviewOverlay$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                    if (zChangedInstance2) {
                        lessonPreviewKt$LessonPreviewOverlay$2$1RememberedValue = new LessonPreviewKt$LessonPreviewOverlay$2$1(state, draft, lessonPagePage, arrayList2, null);
                        composerStartRestartGroup.updateRememberedValue(lessonPreviewKt$LessonPreviewOverlay$2$1RememberedValue);
                    } else {
                        lessonPreviewKt$LessonPreviewOverlay$2$1RememberedValue = new LessonPreviewKt$LessonPreviewOverlay$2$1(state, draft, lessonPagePage, arrayList2, null);
                        composerStartRestartGroup.updateRememberedValue(lessonPreviewKt$LessonPreviewOverlay$2$1RememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    EffectsKt.LaunchedEffect(elements8, sheet5, (Function2) lessonPreviewKt$LessonPreviewOverlay$2$1RememberedValue, composerStartRestartGroup, 0);
                    if (lessonCellSelection3 == null) {
                        z5 = false;
                    } else {
                        z5 = false;
                    }
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1283603861, "CC(remember):LessonPreview.kt#9igjgp");
                    zChangedInstance3 = composerStartRestartGroup.changedInstance(state);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (zChangedInstance3) {
                        objRememberedValue2 = new Function0() { // from class: com.example.xie.workbench.lesson.LessonPreviewKt$$ExternalSyntheticLambda15
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return LessonPreviewKt.LessonPreviewOverlay_M8183LM$lambda$14$lambda$13(state);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    } else {
                        objRememberedValue2 = new Function0() { // from class: com.example.xie.workbench.lesson.LessonPreviewKt$$ExternalSyntheticLambda15
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return LessonPreviewKt.LessonPreviewOverlay_M8183LM$lambda$14$lambda$13(state);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    BackHandlerKt.BackHandler(z5, (Function0) objRememberedValue2, composerStartRestartGroup, 0, 0);
                    Modifier modifierFillMaxSize$default5 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy5 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap5 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxSize$default5);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    Composer composerM4636constructorimpl5 = Updater.m4636constructorimpl(composerStartRestartGroup);
                    Updater.m4644setimpl(composerM4636constructorimpl5, measurePolicyMaybeCachedBoxMeasurePolicy5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4644setimpl(composerM4636constructorimpl5, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m4640initimpl(composerM4636constructorimpl5, Integer.valueOf(iHashCode5), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m4642reconcileimpl(composerM4636constructorimpl5, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m4644setimpl(composerM4636constructorimpl5, modifierMaterializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance5 = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 89805828, "C81@3983L867,89@4902L1134,103@6038L1151,81@3914L3275,117@7226L7:LessonPreview.kt#l1jo0e");
                    Modifier modifierTestTag5 = TestTagKt.testTag(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), lowerCase3 + "_regions");
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 972726830, "CC(remember):LessonPreview.kt#9igjgp");
                    zChangedInstance4 = composerStartRestartGroup.changedInstance(draft) | composerStartRestartGroup.changedInstance(lessonPagePage) | composerStartRestartGroup.changed(z4) | composerStartRestartGroup.changedInstance(setIntersect) | composerStartRestartGroup.changed(z2) | composerStartRestartGroup.changedInstance(lessonElementActive) | composerStartRestartGroup.changedInstance(arrayList2) | composerStartRestartGroup.changedInstance(state);
                    Object objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                    if (zChangedInstance4) {
                        set = setIntersect;
                        z6 = z2;
                        obj = new Function1() { // from class: com.example.xie.workbench.lesson.LessonPreviewKt$$ExternalSyntheticLambda16
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj4) {
                                return LessonPreviewKt.LessonPreviewOverlay_M8183LM$lambda$35$lambda$22$lambda$21(draft, lessonPagePage, z4, set, z6, lessonElementActive, arrayList2, state, (SemanticsPropertyReceiver) obj4);
                            }
                        };
                        z7 = z4;
                        lessonPagePage = lessonPagePage;
                        draft = draft;
                        composerStartRestartGroup.updateRememberedValue(obj);
                    } else {
                        set = setIntersect;
                        z6 = z2;
                        obj = new Function1() { // from class: com.example.xie.workbench.lesson.LessonPreviewKt$$ExternalSyntheticLambda16
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj4) {
                                return LessonPreviewKt.LessonPreviewOverlay_M8183LM$lambda$35$lambda$22$lambda$21(draft, lessonPagePage, z4, set, z6, lessonElementActive, arrayList2, state, (SemanticsPropertyReceiver) obj4);
                            }
                        };
                        z7 = z4;
                        lessonPagePage = lessonPagePage;
                        draft = draft;
                        composerStartRestartGroup.updateRememberedValue(obj);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    Modifier modifierSemantics$default5 = SemanticsModifierKt.semantics$default(modifierTestTag5, false, (Function1) obj, 1, null);
                    Object[] objArr5 = {lessonPagePage, draft.getLesson().getActiveId(), density};
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 972756505, "CC(remember):LessonPreview.kt#9igjgp");
                    zChangedInstance5 = composerStartRestartGroup.changedInstance(lessonPagePage) | composerStartRestartGroup.changed(density) | composerStartRestartGroup.changed(stateRememberUpdatedState) | composerStartRestartGroup.changedInstance(workbenchState);
                    lessonPreviewKt$LessonPreviewOverlay$4$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                    if (zChangedInstance5) {
                        lessonPreviewKt$LessonPreviewOverlay$4$2$1RememberedValue = new LessonPreviewKt$LessonPreviewOverlay$4$2$1(lessonPagePage, density, stateRememberUpdatedState, state);
                        composerStartRestartGroup.updateRememberedValue(lessonPreviewKt$LessonPreviewOverlay$4$2$1RememberedValue);
                    } else {
                        lessonPreviewKt$LessonPreviewOverlay$4$2$1RememberedValue = new LessonPreviewKt$LessonPreviewOverlay$4$2$1(lessonPagePage, density, stateRememberUpdatedState, state);
                        composerStartRestartGroup.updateRememberedValue(lessonPreviewKt$LessonPreviewOverlay$4$2$1RememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    Modifier modifierPointerInput5 = SuspendingPointerInputFilterKt.pointerInput(modifierSemantics$default5, objArr5, (PointerInputEventHandler) lessonPreviewKt$LessonPreviewOverlay$4$2$1RememberedValue);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 972792874, "CC(remember):LessonPreview.kt#9igjgp");
                    boolean zChangedInstance11 = composerStartRestartGroup.changedInstance(lessonPagePage) | composerStartRestartGroup.changed(density);
                    if ((i5 & 7168) == 2048) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    zChangedInstance6 = zChangedInstance11 | z8 | composerStartRestartGroup.changedInstance(lessonElement5) | composerStartRestartGroup.changed(z6) | composerStartRestartGroup.changed(z7) | composerStartRestartGroup.changedInstance(set) | composerStartRestartGroup.changedInstance(lessonElementActive) | composerStartRestartGroup.changedInstance(draft);
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (zChangedInstance6) {
                        final EditorDraft editorDraft9 = draft;
                        final LessonPage lessonPage12 = lessonPagePage;
                        final Set set12 = set;
                        final boolean z16 = z7;
                        final LessonElement lessonElement16 = lessonElement5;
                        final Offset offset13 = offset4;
                        Function1 function8 = new Function1() { // from class: com.example.xie.workbench.lesson.LessonPreviewKt$$ExternalSyntheticLambda17
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj4) {
                                return LessonPreviewKt.LessonPreviewOverlay_M8183LM$lambda$35$lambda$27$lambda$26(lessonPage12, density, offset13, lessonElement16, z6, z16, set12, lessonElementActive, editorDraft9, (DrawScope) obj4);
                            }
                        };
                        offset5 = offset13;
                        lessonElement6 = lessonElement16;
                        set = set12;
                        lessonElementActive = lessonElementActive;
                        lessonPagePage = lessonPage12;
                        composerStartRestartGroup.updateRememberedValue(function8);
                        objRememberedValue3 = function8;
                    } else {
                        final EditorDraft editorDraft10 = draft;
                        final LessonPage lessonPage13 = lessonPagePage;
                        final Set set13 = set;
                        final boolean z17 = z7;
                        final LessonElement lessonElement17 = lessonElement5;
                        final Offset offset14 = offset4;
                        Function1 function9 = new Function1() { // from class: com.example.xie.workbench.lesson.LessonPreviewKt$$ExternalSyntheticLambda17
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj4) {
                                return LessonPreviewKt.LessonPreviewOverlay_M8183LM$lambda$35$lambda$27$lambda$26(lessonPage13, density, offset14, lessonElement17, z6, z17, set13, lessonElementActive, editorDraft10, (DrawScope) obj4);
                            }
                        };
                        offset5 = offset14;
                        lessonElement6 = lessonElement17;
                        set = set13;
                        lessonElementActive = lessonElementActive;
                        lessonPagePage = lessonPage13;
                        composerStartRestartGroup.updateRememberedValue(function9);
                        objRememberedValue3 = function9;
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    CanvasKt.Canvas(modifierPointerInput5, (Function1) objRememberedValue3, composerStartRestartGroup, 0);
                    ProvidableCompositionLocal<NoteDemoStep> localNoteDemo5 = NoteDemoControlsKt.getLocalNoteDemo();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object objConsume8 = composerStartRestartGroup.consume(localNoteDemo5);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    noteDemoStep = (NoteDemoStep) objConsume8;
                    if (noteDemoStep != null) {
                        listEmptyList = noteDemoStep.getTargets();
                    } else {
                        listEmptyList = null;
                    }
                    if (listEmptyList == null) {
                        listEmptyList = CollectionsKt.emptyList();
                    }
                    if (listEmptyList.contains("教案选中格子")) {
                        composerStartRestartGroup.startReplaceGroup(93046319);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "");
                        arrayList5 = new ArrayList();
                        while (r2.hasNext()) {
                            if (set.contains(((LessonElement) obj3).getId())) {
                                arrayList5.add(obj3);
                            }
                        }
                        arrayList6 = arrayList5;
                        lessonElement7 = (LessonElement) CollectionsKt.firstOrNull((List) arrayList6);
                        if (lessonElement7 == null) {
                            lessonElement8 = lessonElementActive;
                        } else {
                            lessonElement8 = lessonElement7;
                        }
                        if (lessonElement8 != null) {
                            composerStartRestartGroup.startReplaceGroup(972838172);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "121@7502L934,121@7459L977");
                            final LessonPage lessonPage14 = lessonPagePage;
                            final List list5 = listEmptyList;
                            BoxWithConstraintsKt.BoxWithConstraints(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), null, false, ComposableLambdaKt.rememberComposableLambda(-76470561, true, new Function3() { // from class: com.example.xie.workbench.lesson.LessonPreviewKt$$ExternalSyntheticLambda18
                                @Override // kotlin.jvm.functions.Function3
                                public final Object invoke(Object obj4, Object obj5, Object obj6) {
                                    return LessonPreviewKt.LessonPreviewOverlay_M8183LM$lambda$35$lambda$34(lessonPage14, density, arrayList6, lessonElement8, list5, (BoxWithConstraintsScope) obj4, (Composer) obj5, ((Integer) obj6).intValue());
                                }
                            }, composerStartRestartGroup, 54), composerStartRestartGroup, 3078, 6);
                            composer2 = composerStartRestartGroup;
                        } else {
                            composer2 = composerStartRestartGroup;
                            composer2.startReplaceGroup(85781655);
                        }
                        composer2.endReplaceGroup();
                    } else {
                        composer2 = composerStartRestartGroup;
                        composer2.startReplaceGroup(85781655);
                    }
                    composer2.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    offset3 = offset5;
                    lessonElement3 = lessonElement6;
                } else {
                    lessonElement5 = lessonElement4;
                }
                objRememberedValue = new Function1() { // from class: com.example.xie.workbench.lesson.LessonPreviewKt$$ExternalSyntheticLambda14
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj4) {
                        return LessonPreviewKt.LessonPreviewOverlay_M8183LM$lambda$11$lambda$10(state, (DisposableEffectScope) obj4);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                EffectsKt.DisposableEffect(mode3, id3, (Function1) objRememberedValue, composerStartRestartGroup, 0);
                List<LessonElement> elements9 = lessonPagePage.getElements();
                String sheet6 = state.getSheet();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1283587638, "CC(remember):LessonPreview.kt#9igjgp");
                zChangedInstance2 = composerStartRestartGroup.changedInstance(state) | composerStartRestartGroup.changedInstance(draft) | composerStartRestartGroup.changedInstance(lessonPagePage) | composerStartRestartGroup.changedInstance(arrayList2);
                lessonPreviewKt$LessonPreviewOverlay$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance2) {
                    lessonPreviewKt$LessonPreviewOverlay$2$1RememberedValue = new LessonPreviewKt$LessonPreviewOverlay$2$1(state, draft, lessonPagePage, arrayList2, null);
                    composerStartRestartGroup.updateRememberedValue(lessonPreviewKt$LessonPreviewOverlay$2$1RememberedValue);
                } else {
                    lessonPreviewKt$LessonPreviewOverlay$2$1RememberedValue = new LessonPreviewKt$LessonPreviewOverlay$2$1(state, draft, lessonPagePage, arrayList2, null);
                    composerStartRestartGroup.updateRememberedValue(lessonPreviewKt$LessonPreviewOverlay$2$1RememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                EffectsKt.LaunchedEffect(elements9, sheet6, (Function2) lessonPreviewKt$LessonPreviewOverlay$2$1RememberedValue, composerStartRestartGroup, 0);
                if (lessonCellSelection3 == null) {
                    z5 = false;
                } else {
                    z5 = false;
                }
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1283603861, "CC(remember):LessonPreview.kt#9igjgp");
                zChangedInstance3 = composerStartRestartGroup.changedInstance(state);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance3) {
                    objRememberedValue2 = new Function0() { // from class: com.example.xie.workbench.lesson.LessonPreviewKt$$ExternalSyntheticLambda15
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return LessonPreviewKt.LessonPreviewOverlay_M8183LM$lambda$14$lambda$13(state);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                } else {
                    objRememberedValue2 = new Function0() { // from class: com.example.xie.workbench.lesson.LessonPreviewKt$$ExternalSyntheticLambda15
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return LessonPreviewKt.LessonPreviewOverlay_M8183LM$lambda$14$lambda$13(state);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                BackHandlerKt.BackHandler(z5, (Function0) objRememberedValue2, composerStartRestartGroup, 0, 0);
                Modifier modifierFillMaxSize$default6 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy6 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap6 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier6 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxSize$default6);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor);
                } else {
                    composerStartRestartGroup.useNode();
                }
                Composer composerM4636constructorimpl6 = Updater.m4636constructorimpl(composerStartRestartGroup);
                Updater.m4644setimpl(composerM4636constructorimpl6, measurePolicyMaybeCachedBoxMeasurePolicy6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4644setimpl(composerM4636constructorimpl6, currentCompositionLocalMap6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4640initimpl(composerM4636constructorimpl6, Integer.valueOf(iHashCode6), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4642reconcileimpl(composerM4636constructorimpl6, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4644setimpl(composerM4636constructorimpl6, modifierMaterializeModifier6, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance6 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 89805828, "C81@3983L867,89@4902L1134,103@6038L1151,81@3914L3275,117@7226L7:LessonPreview.kt#l1jo0e");
                Modifier modifierTestTag6 = TestTagKt.testTag(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), lowerCase3 + "_regions");
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 972726830, "CC(remember):LessonPreview.kt#9igjgp");
                zChangedInstance4 = composerStartRestartGroup.changedInstance(draft) | composerStartRestartGroup.changedInstance(lessonPagePage) | composerStartRestartGroup.changed(z4) | composerStartRestartGroup.changedInstance(setIntersect) | composerStartRestartGroup.changed(z2) | composerStartRestartGroup.changedInstance(lessonElementActive) | composerStartRestartGroup.changedInstance(arrayList2) | composerStartRestartGroup.changedInstance(state);
                Object objRememberedValue9 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance4) {
                    set = setIntersect;
                    z6 = z2;
                    obj = new Function1() { // from class: com.example.xie.workbench.lesson.LessonPreviewKt$$ExternalSyntheticLambda16
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj4) {
                            return LessonPreviewKt.LessonPreviewOverlay_M8183LM$lambda$35$lambda$22$lambda$21(draft, lessonPagePage, z4, set, z6, lessonElementActive, arrayList2, state, (SemanticsPropertyReceiver) obj4);
                        }
                    };
                    z7 = z4;
                    lessonPagePage = lessonPagePage;
                    draft = draft;
                    composerStartRestartGroup.updateRememberedValue(obj);
                } else {
                    set = setIntersect;
                    z6 = z2;
                    obj = new Function1() { // from class: com.example.xie.workbench.lesson.LessonPreviewKt$$ExternalSyntheticLambda16
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj4) {
                            return LessonPreviewKt.LessonPreviewOverlay_M8183LM$lambda$35$lambda$22$lambda$21(draft, lessonPagePage, z4, set, z6, lessonElementActive, arrayList2, state, (SemanticsPropertyReceiver) obj4);
                        }
                    };
                    z7 = z4;
                    lessonPagePage = lessonPagePage;
                    draft = draft;
                    composerStartRestartGroup.updateRememberedValue(obj);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                Modifier modifierSemantics$default6 = SemanticsModifierKt.semantics$default(modifierTestTag6, false, (Function1) obj, 1, null);
                Object[] objArr6 = {lessonPagePage, draft.getLesson().getActiveId(), density};
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 972756505, "CC(remember):LessonPreview.kt#9igjgp");
                zChangedInstance5 = composerStartRestartGroup.changedInstance(lessonPagePage) | composerStartRestartGroup.changed(density) | composerStartRestartGroup.changed(stateRememberUpdatedState) | composerStartRestartGroup.changedInstance(workbenchState);
                lessonPreviewKt$LessonPreviewOverlay$4$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance5) {
                    lessonPreviewKt$LessonPreviewOverlay$4$2$1RememberedValue = new LessonPreviewKt$LessonPreviewOverlay$4$2$1(lessonPagePage, density, stateRememberUpdatedState, state);
                    composerStartRestartGroup.updateRememberedValue(lessonPreviewKt$LessonPreviewOverlay$4$2$1RememberedValue);
                } else {
                    lessonPreviewKt$LessonPreviewOverlay$4$2$1RememberedValue = new LessonPreviewKt$LessonPreviewOverlay$4$2$1(lessonPagePage, density, stateRememberUpdatedState, state);
                    composerStartRestartGroup.updateRememberedValue(lessonPreviewKt$LessonPreviewOverlay$4$2$1RememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                Modifier modifierPointerInput6 = SuspendingPointerInputFilterKt.pointerInput(modifierSemantics$default6, objArr6, (PointerInputEventHandler) lessonPreviewKt$LessonPreviewOverlay$4$2$1RememberedValue);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 972792874, "CC(remember):LessonPreview.kt#9igjgp");
                boolean zChangedInstance12 = composerStartRestartGroup.changedInstance(lessonPagePage) | composerStartRestartGroup.changed(density);
                if ((i5 & 7168) == 2048) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                zChangedInstance6 = zChangedInstance12 | z8 | composerStartRestartGroup.changedInstance(lessonElement5) | composerStartRestartGroup.changed(z6) | composerStartRestartGroup.changed(z7) | composerStartRestartGroup.changedInstance(set) | composerStartRestartGroup.changedInstance(lessonElementActive) | composerStartRestartGroup.changedInstance(draft);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance6) {
                    final EditorDraft editorDraft11 = draft;
                    final LessonPage lessonPage15 = lessonPagePage;
                    final Set set14 = set;
                    final boolean z18 = z7;
                    final LessonElement lessonElement18 = lessonElement5;
                    final Offset offset15 = offset4;
                    Function1 function10 = new Function1() { // from class: com.example.xie.workbench.lesson.LessonPreviewKt$$ExternalSyntheticLambda17
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj4) {
                            return LessonPreviewKt.LessonPreviewOverlay_M8183LM$lambda$35$lambda$27$lambda$26(lessonPage15, density, offset15, lessonElement18, z6, z18, set14, lessonElementActive, editorDraft11, (DrawScope) obj4);
                        }
                    };
                    offset5 = offset15;
                    lessonElement6 = lessonElement18;
                    set = set14;
                    lessonElementActive = lessonElementActive;
                    lessonPagePage = lessonPage15;
                    composerStartRestartGroup.updateRememberedValue(function10);
                    objRememberedValue3 = function10;
                } else {
                    final EditorDraft editorDraft12 = draft;
                    final LessonPage lessonPage16 = lessonPagePage;
                    final Set set15 = set;
                    final boolean z19 = z7;
                    final LessonElement lessonElement19 = lessonElement5;
                    final Offset offset16 = offset4;
                    Function1 function11 = new Function1() { // from class: com.example.xie.workbench.lesson.LessonPreviewKt$$ExternalSyntheticLambda17
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj4) {
                            return LessonPreviewKt.LessonPreviewOverlay_M8183LM$lambda$35$lambda$27$lambda$26(lessonPage16, density, offset16, lessonElement19, z6, z19, set15, lessonElementActive, editorDraft12, (DrawScope) obj4);
                        }
                    };
                    offset5 = offset16;
                    lessonElement6 = lessonElement19;
                    set = set15;
                    lessonElementActive = lessonElementActive;
                    lessonPagePage = lessonPage16;
                    composerStartRestartGroup.updateRememberedValue(function11);
                    objRememberedValue3 = function11;
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                CanvasKt.Canvas(modifierPointerInput6, (Function1) objRememberedValue3, composerStartRestartGroup, 0);
                ProvidableCompositionLocal<NoteDemoStep> localNoteDemo6 = NoteDemoControlsKt.getLocalNoteDemo();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume9 = composerStartRestartGroup.consume(localNoteDemo6);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                noteDemoStep = (NoteDemoStep) objConsume9;
                if (noteDemoStep != null) {
                    listEmptyList = noteDemoStep.getTargets();
                } else {
                    listEmptyList = null;
                }
                if (listEmptyList == null) {
                    listEmptyList = CollectionsKt.emptyList();
                }
                if (listEmptyList.contains("教案选中格子")) {
                    composerStartRestartGroup.startReplaceGroup(93046319);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "");
                    arrayList5 = new ArrayList();
                    while (r2.hasNext()) {
                        if (set.contains(((LessonElement) obj3).getId())) {
                            arrayList5.add(obj3);
                        }
                    }
                    arrayList6 = arrayList5;
                    lessonElement7 = (LessonElement) CollectionsKt.firstOrNull((List) arrayList6);
                    if (lessonElement7 == null) {
                        lessonElement8 = lessonElementActive;
                    } else {
                        lessonElement8 = lessonElement7;
                    }
                    if (lessonElement8 != null) {
                        composerStartRestartGroup.startReplaceGroup(972838172);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "121@7502L934,121@7459L977");
                        final LessonPage lessonPage17 = lessonPagePage;
                        final List list6 = listEmptyList;
                        BoxWithConstraintsKt.BoxWithConstraints(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), null, false, ComposableLambdaKt.rememberComposableLambda(-76470561, true, new Function3() { // from class: com.example.xie.workbench.lesson.LessonPreviewKt$$ExternalSyntheticLambda18
                            @Override // kotlin.jvm.functions.Function3
                            public final Object invoke(Object obj4, Object obj5, Object obj6) {
                                return LessonPreviewKt.LessonPreviewOverlay_M8183LM$lambda$35$lambda$34(lessonPage17, density, arrayList6, lessonElement8, list6, (BoxWithConstraintsScope) obj4, (Composer) obj5, ((Integer) obj6).intValue());
                            }
                        }, composerStartRestartGroup, 54), composerStartRestartGroup, 3078, 6);
                        composer2 = composerStartRestartGroup;
                    } else {
                        composer2 = composerStartRestartGroup;
                        composer2.startReplaceGroup(85781655);
                    }
                    composer2.endReplaceGroup();
                } else {
                    composer2 = composerStartRestartGroup;
                    composer2.startReplaceGroup(85781655);
                }
                composer2.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                offset3 = offset5;
                lessonElement3 = lessonElement6;
            } else {
                workbenchState = state;
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                lessonElement3 = lessonElement2;
                offset3 = offset2;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final WorkbenchState workbenchState4 = workbenchState;
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.lesson.LessonPreviewKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj4, Object obj5) {
                        return LessonPreviewKt.LessonPreviewOverlay_M8183LM$lambda$36(workbenchState4, editorDraft, lessonElement3, offset3, i, i2, (Composer) obj4, ((Integer) obj5).intValue());
                    }
                });
            }
        }
        i6 |= 3072;
        offset2 = offset;
        i5 = i6;
        if ((i5 & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if (composerStartRestartGroup.shouldExecute(z, i5 & 1)) {
            if (i7 != 0) {
                lessonElement4 = null;
            } else {
                lessonElement4 = lessonElement2;
            }
            if (i3 != 0) {
                offset4 = null;
            } else {
                offset4 = offset2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-986372751, i5, -1, "com.example.xie.workbench.lesson.LessonPreviewOverlay (LessonPreview.kt:58)");
            }
            lessonPagePage = draft.getLesson().page(draft.getPage());
            lessonElementActive = draft.getLesson().active(draft.getPage());
            String lowerCase4 = draft.getMode().name().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase4, "toLowerCase(...)");
            ProvidableCompositionLocal<Density> localDensity4 = CompositionLocalsKt.getLocalDensity();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume10 = composerStartRestartGroup.consume(localDensity4);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            density = (Density) objConsume10;
            List<LessonElement> elements10 = lessonPagePage.getElements();
            arrayList = new ArrayList();
            while (r0.hasNext()) {
                if (((LessonElement) obj2).isCell()) {
                    arrayList.add(obj2);
                }
            }
            arrayList2 = arrayList;
            lessonCellSelection = state.getLessonCellSelection();
            if (lessonCellSelection == null) {
                lessonCellSelection2 = null;
            } else {
                lessonCellSelection2 = null;
            }
            if (lessonCellSelection2 != null) {
                z2 = false;
            } else {
                z2 = false;
            }
            if (lessonCellSelection2 == null) {
                z3 = false;
            } else {
                z3 = false;
            }
            if (lessonCellSelection2 != null) {
                setEmptySet = lessonCellSelection2.getIds();
            } else {
                setEmptySet = null;
            }
            if (setEmptySet == null) {
                setEmptySet = SetsKt.emptySet();
            }
            Set<String> set16 = setEmptySet;
            arrayList3 = arrayList2;
            z4 = z3;
            arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
            while (it.hasNext()) {
                arrayList4.add(((LessonElement) it.next()).getId());
            }
            setIntersect = CollectionsKt.intersect(set16, CollectionsKt.toSet(arrayList4));
            stateRememberUpdatedState = SnapshotStateKt.rememberUpdatedState(Boolean.valueOf(z2), composerStartRestartGroup, 0);
            CreationMode mode4 = draft.getMode();
            String id4 = lessonPagePage.getId();
            lessonCellSelection3 = lessonCellSelection2;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1283583727, "CC(remember):LessonPreview.kt#9igjgp");
            zChangedInstance = composerStartRestartGroup.changedInstance(state);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance) {
                lessonElement5 = lessonElement4;
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                EffectsKt.DisposableEffect(mode4, id4, (Function1) objRememberedValue, composerStartRestartGroup, 0);
                List<LessonElement> elements11 = lessonPagePage.getElements();
                String sheet7 = state.getSheet();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1283587638, "CC(remember):LessonPreview.kt#9igjgp");
                zChangedInstance2 = composerStartRestartGroup.changedInstance(state) | composerStartRestartGroup.changedInstance(draft) | composerStartRestartGroup.changedInstance(lessonPagePage) | composerStartRestartGroup.changedInstance(arrayList2);
                lessonPreviewKt$LessonPreviewOverlay$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance2) {
                    lessonPreviewKt$LessonPreviewOverlay$2$1RememberedValue = new LessonPreviewKt$LessonPreviewOverlay$2$1(state, draft, lessonPagePage, arrayList2, null);
                    composerStartRestartGroup.updateRememberedValue(lessonPreviewKt$LessonPreviewOverlay$2$1RememberedValue);
                } else {
                    lessonPreviewKt$LessonPreviewOverlay$2$1RememberedValue = new LessonPreviewKt$LessonPreviewOverlay$2$1(state, draft, lessonPagePage, arrayList2, null);
                    composerStartRestartGroup.updateRememberedValue(lessonPreviewKt$LessonPreviewOverlay$2$1RememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                EffectsKt.LaunchedEffect(elements11, sheet7, (Function2) lessonPreviewKt$LessonPreviewOverlay$2$1RememberedValue, composerStartRestartGroup, 0);
                if (lessonCellSelection3 == null) {
                    z5 = false;
                } else {
                    z5 = false;
                }
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1283603861, "CC(remember):LessonPreview.kt#9igjgp");
                zChangedInstance3 = composerStartRestartGroup.changedInstance(state);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance3) {
                    objRememberedValue2 = new Function0() { // from class: com.example.xie.workbench.lesson.LessonPreviewKt$$ExternalSyntheticLambda15
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return LessonPreviewKt.LessonPreviewOverlay_M8183LM$lambda$14$lambda$13(state);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                } else {
                    objRememberedValue2 = new Function0() { // from class: com.example.xie.workbench.lesson.LessonPreviewKt$$ExternalSyntheticLambda15
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return LessonPreviewKt.LessonPreviewOverlay_M8183LM$lambda$14$lambda$13(state);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                BackHandlerKt.BackHandler(z5, (Function0) objRememberedValue2, composerStartRestartGroup, 0, 0);
                Modifier modifierFillMaxSize$default7 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy7 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap7 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier7 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxSize$default7);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor);
                } else {
                    composerStartRestartGroup.useNode();
                }
                Composer composerM4636constructorimpl7 = Updater.m4636constructorimpl(composerStartRestartGroup);
                Updater.m4644setimpl(composerM4636constructorimpl7, measurePolicyMaybeCachedBoxMeasurePolicy7, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4644setimpl(composerM4636constructorimpl7, currentCompositionLocalMap7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4640initimpl(composerM4636constructorimpl7, Integer.valueOf(iHashCode7), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4642reconcileimpl(composerM4636constructorimpl7, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4644setimpl(composerM4636constructorimpl7, modifierMaterializeModifier7, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance7 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 89805828, "C81@3983L867,89@4902L1134,103@6038L1151,81@3914L3275,117@7226L7:LessonPreview.kt#l1jo0e");
                Modifier modifierTestTag7 = TestTagKt.testTag(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), lowerCase4 + "_regions");
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 972726830, "CC(remember):LessonPreview.kt#9igjgp");
                zChangedInstance4 = composerStartRestartGroup.changedInstance(draft) | composerStartRestartGroup.changedInstance(lessonPagePage) | composerStartRestartGroup.changed(z4) | composerStartRestartGroup.changedInstance(setIntersect) | composerStartRestartGroup.changed(z2) | composerStartRestartGroup.changedInstance(lessonElementActive) | composerStartRestartGroup.changedInstance(arrayList2) | composerStartRestartGroup.changedInstance(state);
                Object objRememberedValue10 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance4) {
                    set = setIntersect;
                    z6 = z2;
                    obj = new Function1() { // from class: com.example.xie.workbench.lesson.LessonPreviewKt$$ExternalSyntheticLambda16
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj4) {
                            return LessonPreviewKt.LessonPreviewOverlay_M8183LM$lambda$35$lambda$22$lambda$21(draft, lessonPagePage, z4, set, z6, lessonElementActive, arrayList2, state, (SemanticsPropertyReceiver) obj4);
                        }
                    };
                    z7 = z4;
                    lessonPagePage = lessonPagePage;
                    draft = draft;
                    composerStartRestartGroup.updateRememberedValue(obj);
                } else {
                    set = setIntersect;
                    z6 = z2;
                    obj = new Function1() { // from class: com.example.xie.workbench.lesson.LessonPreviewKt$$ExternalSyntheticLambda16
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj4) {
                            return LessonPreviewKt.LessonPreviewOverlay_M8183LM$lambda$35$lambda$22$lambda$21(draft, lessonPagePage, z4, set, z6, lessonElementActive, arrayList2, state, (SemanticsPropertyReceiver) obj4);
                        }
                    };
                    z7 = z4;
                    lessonPagePage = lessonPagePage;
                    draft = draft;
                    composerStartRestartGroup.updateRememberedValue(obj);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                Modifier modifierSemantics$default7 = SemanticsModifierKt.semantics$default(modifierTestTag7, false, (Function1) obj, 1, null);
                Object[] objArr7 = {lessonPagePage, draft.getLesson().getActiveId(), density};
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 972756505, "CC(remember):LessonPreview.kt#9igjgp");
                zChangedInstance5 = composerStartRestartGroup.changedInstance(lessonPagePage) | composerStartRestartGroup.changed(density) | composerStartRestartGroup.changed(stateRememberUpdatedState) | composerStartRestartGroup.changedInstance(workbenchState);
                lessonPreviewKt$LessonPreviewOverlay$4$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance5) {
                    lessonPreviewKt$LessonPreviewOverlay$4$2$1RememberedValue = new LessonPreviewKt$LessonPreviewOverlay$4$2$1(lessonPagePage, density, stateRememberUpdatedState, state);
                    composerStartRestartGroup.updateRememberedValue(lessonPreviewKt$LessonPreviewOverlay$4$2$1RememberedValue);
                } else {
                    lessonPreviewKt$LessonPreviewOverlay$4$2$1RememberedValue = new LessonPreviewKt$LessonPreviewOverlay$4$2$1(lessonPagePage, density, stateRememberUpdatedState, state);
                    composerStartRestartGroup.updateRememberedValue(lessonPreviewKt$LessonPreviewOverlay$4$2$1RememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                Modifier modifierPointerInput7 = SuspendingPointerInputFilterKt.pointerInput(modifierSemantics$default7, objArr7, (PointerInputEventHandler) lessonPreviewKt$LessonPreviewOverlay$4$2$1RememberedValue);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 972792874, "CC(remember):LessonPreview.kt#9igjgp");
                boolean zChangedInstance13 = composerStartRestartGroup.changedInstance(lessonPagePage) | composerStartRestartGroup.changed(density);
                if ((i5 & 7168) == 2048) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                zChangedInstance6 = zChangedInstance13 | z8 | composerStartRestartGroup.changedInstance(lessonElement5) | composerStartRestartGroup.changed(z6) | composerStartRestartGroup.changed(z7) | composerStartRestartGroup.changedInstance(set) | composerStartRestartGroup.changedInstance(lessonElementActive) | composerStartRestartGroup.changedInstance(draft);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance6) {
                    final EditorDraft editorDraft13 = draft;
                    final LessonPage lessonPage18 = lessonPagePage;
                    final Set set17 = set;
                    final boolean z110 = z7;
                    final LessonElement lessonElement110 = lessonElement5;
                    final Offset offset17 = offset4;
                    Function1 function12 = new Function1() { // from class: com.example.xie.workbench.lesson.LessonPreviewKt$$ExternalSyntheticLambda17
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj4) {
                            return LessonPreviewKt.LessonPreviewOverlay_M8183LM$lambda$35$lambda$27$lambda$26(lessonPage18, density, offset17, lessonElement110, z6, z110, set17, lessonElementActive, editorDraft13, (DrawScope) obj4);
                        }
                    };
                    offset5 = offset17;
                    lessonElement6 = lessonElement110;
                    set = set17;
                    lessonElementActive = lessonElementActive;
                    lessonPagePage = lessonPage18;
                    composerStartRestartGroup.updateRememberedValue(function12);
                    objRememberedValue3 = function12;
                } else {
                    final EditorDraft editorDraft14 = draft;
                    final LessonPage lessonPage19 = lessonPagePage;
                    final Set set18 = set;
                    final boolean z111 = z7;
                    final LessonElement lessonElement111 = lessonElement5;
                    final Offset offset18 = offset4;
                    Function1 function13 = new Function1() { // from class: com.example.xie.workbench.lesson.LessonPreviewKt$$ExternalSyntheticLambda17
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj4) {
                            return LessonPreviewKt.LessonPreviewOverlay_M8183LM$lambda$35$lambda$27$lambda$26(lessonPage19, density, offset18, lessonElement111, z6, z111, set18, lessonElementActive, editorDraft14, (DrawScope) obj4);
                        }
                    };
                    offset5 = offset18;
                    lessonElement6 = lessonElement111;
                    set = set18;
                    lessonElementActive = lessonElementActive;
                    lessonPagePage = lessonPage19;
                    composerStartRestartGroup.updateRememberedValue(function13);
                    objRememberedValue3 = function13;
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                CanvasKt.Canvas(modifierPointerInput7, (Function1) objRememberedValue3, composerStartRestartGroup, 0);
                ProvidableCompositionLocal<NoteDemoStep> localNoteDemo7 = NoteDemoControlsKt.getLocalNoteDemo();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume11 = composerStartRestartGroup.consume(localNoteDemo7);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                noteDemoStep = (NoteDemoStep) objConsume11;
                if (noteDemoStep != null) {
                    listEmptyList = noteDemoStep.getTargets();
                } else {
                    listEmptyList = null;
                }
                if (listEmptyList == null) {
                    listEmptyList = CollectionsKt.emptyList();
                }
                if (listEmptyList.contains("教案选中格子")) {
                    composerStartRestartGroup.startReplaceGroup(93046319);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "");
                    arrayList5 = new ArrayList();
                    while (r2.hasNext()) {
                        if (set.contains(((LessonElement) obj3).getId())) {
                            arrayList5.add(obj3);
                        }
                    }
                    arrayList6 = arrayList5;
                    lessonElement7 = (LessonElement) CollectionsKt.firstOrNull((List) arrayList6);
                    if (lessonElement7 == null) {
                        lessonElement8 = lessonElementActive;
                    } else {
                        lessonElement8 = lessonElement7;
                    }
                    if (lessonElement8 != null) {
                        composerStartRestartGroup.startReplaceGroup(972838172);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "121@7502L934,121@7459L977");
                        final LessonPage lessonPage110 = lessonPagePage;
                        final List list7 = listEmptyList;
                        BoxWithConstraintsKt.BoxWithConstraints(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), null, false, ComposableLambdaKt.rememberComposableLambda(-76470561, true, new Function3() { // from class: com.example.xie.workbench.lesson.LessonPreviewKt$$ExternalSyntheticLambda18
                            @Override // kotlin.jvm.functions.Function3
                            public final Object invoke(Object obj4, Object obj5, Object obj6) {
                                return LessonPreviewKt.LessonPreviewOverlay_M8183LM$lambda$35$lambda$34(lessonPage110, density, arrayList6, lessonElement8, list7, (BoxWithConstraintsScope) obj4, (Composer) obj5, ((Integer) obj6).intValue());
                            }
                        }, composerStartRestartGroup, 54), composerStartRestartGroup, 3078, 6);
                        composer2 = composerStartRestartGroup;
                    } else {
                        composer2 = composerStartRestartGroup;
                        composer2.startReplaceGroup(85781655);
                    }
                    composer2.endReplaceGroup();
                } else {
                    composer2 = composerStartRestartGroup;
                    composer2.startReplaceGroup(85781655);
                }
                composer2.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                offset3 = offset5;
                lessonElement3 = lessonElement6;
            } else {
                lessonElement5 = lessonElement4;
            }
            objRememberedValue = new Function1() { // from class: com.example.xie.workbench.lesson.LessonPreviewKt$$ExternalSyntheticLambda14
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj4) {
                    return LessonPreviewKt.LessonPreviewOverlay_M8183LM$lambda$11$lambda$10(state, (DisposableEffectScope) obj4);
                }
            };
            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            EffectsKt.DisposableEffect(mode4, id4, (Function1) objRememberedValue, composerStartRestartGroup, 0);
            List<LessonElement> elements12 = lessonPagePage.getElements();
            String sheet8 = state.getSheet();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1283587638, "CC(remember):LessonPreview.kt#9igjgp");
            zChangedInstance2 = composerStartRestartGroup.changedInstance(state) | composerStartRestartGroup.changedInstance(draft) | composerStartRestartGroup.changedInstance(lessonPagePage) | composerStartRestartGroup.changedInstance(arrayList2);
            lessonPreviewKt$LessonPreviewOverlay$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance2) {
                lessonPreviewKt$LessonPreviewOverlay$2$1RememberedValue = new LessonPreviewKt$LessonPreviewOverlay$2$1(state, draft, lessonPagePage, arrayList2, null);
                composerStartRestartGroup.updateRememberedValue(lessonPreviewKt$LessonPreviewOverlay$2$1RememberedValue);
            } else {
                lessonPreviewKt$LessonPreviewOverlay$2$1RememberedValue = new LessonPreviewKt$LessonPreviewOverlay$2$1(state, draft, lessonPagePage, arrayList2, null);
                composerStartRestartGroup.updateRememberedValue(lessonPreviewKt$LessonPreviewOverlay$2$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            EffectsKt.LaunchedEffect(elements12, sheet8, (Function2) lessonPreviewKt$LessonPreviewOverlay$2$1RememberedValue, composerStartRestartGroup, 0);
            if (lessonCellSelection3 == null) {
                z5 = false;
            } else {
                z5 = false;
            }
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1283603861, "CC(remember):LessonPreview.kt#9igjgp");
            zChangedInstance3 = composerStartRestartGroup.changedInstance(state);
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance3) {
                objRememberedValue2 = new Function0() { // from class: com.example.xie.workbench.lesson.LessonPreviewKt$$ExternalSyntheticLambda15
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LessonPreviewKt.LessonPreviewOverlay_M8183LM$lambda$14$lambda$13(state);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            } else {
                objRememberedValue2 = new Function0() { // from class: com.example.xie.workbench.lesson.LessonPreviewKt$$ExternalSyntheticLambda15
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LessonPreviewKt.LessonPreviewOverlay_M8183LM$lambda$14$lambda$13(state);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            BackHandlerKt.BackHandler(z5, (Function0) objRememberedValue2, composerStartRestartGroup, 0, 0);
            Modifier modifierFillMaxSize$default8 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy8 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode8 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap8 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier8 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxSize$default8);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM4636constructorimpl8 = Updater.m4636constructorimpl(composerStartRestartGroup);
            Updater.m4644setimpl(composerM4636constructorimpl8, measurePolicyMaybeCachedBoxMeasurePolicy8, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(composerM4636constructorimpl8, currentCompositionLocalMap8, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(composerM4636constructorimpl8, Integer.valueOf(iHashCode8), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(composerM4636constructorimpl8, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(composerM4636constructorimpl8, modifierMaterializeModifier8, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance8 = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 89805828, "C81@3983L867,89@4902L1134,103@6038L1151,81@3914L3275,117@7226L7:LessonPreview.kt#l1jo0e");
            Modifier modifierTestTag8 = TestTagKt.testTag(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), lowerCase4 + "_regions");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 972726830, "CC(remember):LessonPreview.kt#9igjgp");
            zChangedInstance4 = composerStartRestartGroup.changedInstance(draft) | composerStartRestartGroup.changedInstance(lessonPagePage) | composerStartRestartGroup.changed(z4) | composerStartRestartGroup.changedInstance(setIntersect) | composerStartRestartGroup.changed(z2) | composerStartRestartGroup.changedInstance(lessonElementActive) | composerStartRestartGroup.changedInstance(arrayList2) | composerStartRestartGroup.changedInstance(state);
            Object objRememberedValue11 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance4) {
                set = setIntersect;
                z6 = z2;
                obj = new Function1() { // from class: com.example.xie.workbench.lesson.LessonPreviewKt$$ExternalSyntheticLambda16
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj4) {
                        return LessonPreviewKt.LessonPreviewOverlay_M8183LM$lambda$35$lambda$22$lambda$21(draft, lessonPagePage, z4, set, z6, lessonElementActive, arrayList2, state, (SemanticsPropertyReceiver) obj4);
                    }
                };
                z7 = z4;
                lessonPagePage = lessonPagePage;
                draft = draft;
                composerStartRestartGroup.updateRememberedValue(obj);
            } else {
                set = setIntersect;
                z6 = z2;
                obj = new Function1() { // from class: com.example.xie.workbench.lesson.LessonPreviewKt$$ExternalSyntheticLambda16
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj4) {
                        return LessonPreviewKt.LessonPreviewOverlay_M8183LM$lambda$35$lambda$22$lambda$21(draft, lessonPagePage, z4, set, z6, lessonElementActive, arrayList2, state, (SemanticsPropertyReceiver) obj4);
                    }
                };
                z7 = z4;
                lessonPagePage = lessonPagePage;
                draft = draft;
                composerStartRestartGroup.updateRememberedValue(obj);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Modifier modifierSemantics$default8 = SemanticsModifierKt.semantics$default(modifierTestTag8, false, (Function1) obj, 1, null);
            Object[] objArr8 = {lessonPagePage, draft.getLesson().getActiveId(), density};
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 972756505, "CC(remember):LessonPreview.kt#9igjgp");
            zChangedInstance5 = composerStartRestartGroup.changedInstance(lessonPagePage) | composerStartRestartGroup.changed(density) | composerStartRestartGroup.changed(stateRememberUpdatedState) | composerStartRestartGroup.changedInstance(workbenchState);
            lessonPreviewKt$LessonPreviewOverlay$4$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance5) {
                lessonPreviewKt$LessonPreviewOverlay$4$2$1RememberedValue = new LessonPreviewKt$LessonPreviewOverlay$4$2$1(lessonPagePage, density, stateRememberUpdatedState, state);
                composerStartRestartGroup.updateRememberedValue(lessonPreviewKt$LessonPreviewOverlay$4$2$1RememberedValue);
            } else {
                lessonPreviewKt$LessonPreviewOverlay$4$2$1RememberedValue = new LessonPreviewKt$LessonPreviewOverlay$4$2$1(lessonPagePage, density, stateRememberUpdatedState, state);
                composerStartRestartGroup.updateRememberedValue(lessonPreviewKt$LessonPreviewOverlay$4$2$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Modifier modifierPointerInput8 = SuspendingPointerInputFilterKt.pointerInput(modifierSemantics$default8, objArr8, (PointerInputEventHandler) lessonPreviewKt$LessonPreviewOverlay$4$2$1RememberedValue);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 972792874, "CC(remember):LessonPreview.kt#9igjgp");
            boolean zChangedInstance14 = composerStartRestartGroup.changedInstance(lessonPagePage) | composerStartRestartGroup.changed(density);
            if ((i5 & 7168) == 2048) {
                z8 = true;
            } else {
                z8 = false;
            }
            zChangedInstance6 = zChangedInstance14 | z8 | composerStartRestartGroup.changedInstance(lessonElement5) | composerStartRestartGroup.changed(z6) | composerStartRestartGroup.changed(z7) | composerStartRestartGroup.changedInstance(set) | composerStartRestartGroup.changedInstance(lessonElementActive) | composerStartRestartGroup.changedInstance(draft);
            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance6) {
                final EditorDraft editorDraft15 = draft;
                final LessonPage lessonPage111 = lessonPagePage;
                final Set set19 = set;
                final boolean z112 = z7;
                final LessonElement lessonElement112 = lessonElement5;
                final Offset offset19 = offset4;
                Function1 function14 = new Function1() { // from class: com.example.xie.workbench.lesson.LessonPreviewKt$$ExternalSyntheticLambda17
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj4) {
                        return LessonPreviewKt.LessonPreviewOverlay_M8183LM$lambda$35$lambda$27$lambda$26(lessonPage111, density, offset19, lessonElement112, z6, z112, set19, lessonElementActive, editorDraft15, (DrawScope) obj4);
                    }
                };
                offset5 = offset19;
                lessonElement6 = lessonElement112;
                set = set19;
                lessonElementActive = lessonElementActive;
                lessonPagePage = lessonPage111;
                composerStartRestartGroup.updateRememberedValue(function14);
                objRememberedValue3 = function14;
            } else {
                final EditorDraft editorDraft16 = draft;
                final LessonPage lessonPage112 = lessonPagePage;
                final Set set110 = set;
                final boolean z113 = z7;
                final LessonElement lessonElement113 = lessonElement5;
                final Offset offset110 = offset4;
                Function1 function15 = new Function1() { // from class: com.example.xie.workbench.lesson.LessonPreviewKt$$ExternalSyntheticLambda17
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj4) {
                        return LessonPreviewKt.LessonPreviewOverlay_M8183LM$lambda$35$lambda$27$lambda$26(lessonPage112, density, offset110, lessonElement113, z6, z113, set110, lessonElementActive, editorDraft16, (DrawScope) obj4);
                    }
                };
                offset5 = offset110;
                lessonElement6 = lessonElement113;
                set = set110;
                lessonElementActive = lessonElementActive;
                lessonPagePage = lessonPage112;
                composerStartRestartGroup.updateRememberedValue(function15);
                objRememberedValue3 = function15;
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            CanvasKt.Canvas(modifierPointerInput8, (Function1) objRememberedValue3, composerStartRestartGroup, 0);
            ProvidableCompositionLocal<NoteDemoStep> localNoteDemo8 = NoteDemoControlsKt.getLocalNoteDemo();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume12 = composerStartRestartGroup.consume(localNoteDemo8);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            noteDemoStep = (NoteDemoStep) objConsume12;
            if (noteDemoStep != null) {
                listEmptyList = noteDemoStep.getTargets();
            } else {
                listEmptyList = null;
            }
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            if (listEmptyList.contains("教案选中格子")) {
                composerStartRestartGroup.startReplaceGroup(93046319);
                ComposerKt.sourceInformation(composerStartRestartGroup, "");
                arrayList5 = new ArrayList();
                while (r2.hasNext()) {
                    if (set.contains(((LessonElement) obj3).getId())) {
                        arrayList5.add(obj3);
                    }
                }
                arrayList6 = arrayList5;
                lessonElement7 = (LessonElement) CollectionsKt.firstOrNull((List) arrayList6);
                if (lessonElement7 == null) {
                    lessonElement8 = lessonElementActive;
                } else {
                    lessonElement8 = lessonElement7;
                }
                if (lessonElement8 != null) {
                    composerStartRestartGroup.startReplaceGroup(972838172);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "121@7502L934,121@7459L977");
                    final LessonPage lessonPage113 = lessonPagePage;
                    final List list8 = listEmptyList;
                    BoxWithConstraintsKt.BoxWithConstraints(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), null, false, ComposableLambdaKt.rememberComposableLambda(-76470561, true, new Function3() { // from class: com.example.xie.workbench.lesson.LessonPreviewKt$$ExternalSyntheticLambda18
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj4, Object obj5, Object obj6) {
                            return LessonPreviewKt.LessonPreviewOverlay_M8183LM$lambda$35$lambda$34(lessonPage113, density, arrayList6, lessonElement8, list8, (BoxWithConstraintsScope) obj4, (Composer) obj5, ((Integer) obj6).intValue());
                        }
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, 3078, 6);
                    composer2 = composerStartRestartGroup;
                } else {
                    composer2 = composerStartRestartGroup;
                    composer2.startReplaceGroup(85781655);
                }
                composer2.endReplaceGroup();
            } else {
                composer2 = composerStartRestartGroup;
                composer2.startReplaceGroup(85781655);
            }
            composer2.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            offset3 = offset5;
            lessonElement3 = lessonElement6;
        } else {
            workbenchState = state;
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
            lessonElement3 = lessonElement2;
            offset3 = offset2;
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final WorkbenchState workbenchState5 = workbenchState;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.lesson.LessonPreviewKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj4, Object obj5) {
                    return LessonPreviewKt.LessonPreviewOverlay_M8183LM$lambda$36(workbenchState5, editorDraft, lessonElement3, offset3, i, i2, (Composer) obj4, ((Integer) obj5).intValue());
                }
            });
        }
    }

    static final Unit LessonPreviewOverlay_M8183LM$lambda$14$lambda$13(WorkbenchState workbenchState) {
        workbenchState.setLessonCellSelection(null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0105  */
    /* JADX WARN: Code duplicated, block: B:46:0x0122  */
    /* JADX WARN: Code duplicated, block: B:48:0x0134  */
    /* JADX WARN: Code duplicated, block: B:49:0x0138  */
    /* JADX WARN: Code duplicated, block: B:52:0x0175  */
    /* JADX WARN: Code duplicated, block: B:55:0x0196  */
    /* JADX WARN: Code duplicated, block: B:57:0x019e  */
    /* JADX WARN: Code duplicated, block: B:60:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:61:0x01ad  */
    static final Unit LessonPreviewOverlay_M8183LM$lambda$35$lambda$22$lambda$21(EditorDraft editorDraft, LessonPage lessonPage, boolean z, Set set, boolean z2, LessonElement lessonElement, List list, final WorkbenchState workbenchState, SemanticsPropertyReceiver semantics) {
        int i;
        int i2;
        StringBuilder sbAppend;
        String str;
        String string;
        ArrayList arrayList;
        ArrayList arrayList2;
        final LessonElement lessonElement2;
        String str2;
        ArrayList arrayList3;
        String str3;
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        String label = editorDraft.getMode().getLabel();
        List<LessonElement> elements = lessonPage.getElements();
        int i3 = 0;
        if ((elements instanceof Collection) && elements.isEmpty()) {
            i = 0;
        } else {
            Iterator<T> it = elements.iterator();
            i = 0;
            while (it.hasNext()) {
                if (((LessonElement) it.next()).isCell() && (i = i + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        List<LessonElement> elements2 = lessonPage.getElements();
        if ((elements2 instanceof Collection) && elements2.isEmpty()) {
            i2 = 0;
        } else {
            Iterator<T> it2 = elements2.iterator();
            i2 = 0;
            while (it2.hasNext()) {
                if (!((LessonElement) it2.next()).isCell() && (i2 = i2 + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        SemanticsPropertiesKt.setContentDescription(semantics, label + "区域，" + i + "个格子，" + i2 + "个文字框");
        if (z) {
            sbAppend = new StringBuilder("已选整个表格，").append(set.size());
            str = "个格子";
        } else {
            if (!z2) {
                if (lessonElement == null) {
                    string = "单击选择，双击编辑，长按设置";
                } else {
                    sbAppend = new StringBuilder("已选").append(lessonElement.isCell() ? "格子" : "文字框");
                    str = "，双击编辑";
                }
                SemanticsPropertiesKt.setStateDescription(semantics, string);
                if (z2) {
                    List<LessonElement> listTake = CollectionsKt.take(list, 80);
                    arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listTake, 10));
                    for (final LessonElement lessonElement3 : listTake) {
                        if (set.contains(lessonElement3.getId())) {
                            str3 = "取消选择";
                        } else {
                            str3 = "选择";
                        }
                        arrayList3.add(new CustomAccessibilityAction(str3 + (lessonElement3.getRow() + 1) + "行" + (lessonElement3.getColumn() + 1) + "列", new Function0() { // from class: com.example.xie.workbench.lesson.LessonPreviewKt$$ExternalSyntheticLambda12
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Boolean.valueOf(LessonPreviewKt.m289xd204e3ce(workbenchState, lessonElement3));
                            }
                        }));
                    }
                    arrayList2 = arrayList3;
                } else {
                    List listTake2 = CollectionsKt.take(lessonPage.getElements(), 80);
                    arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listTake2, 10));
                    for (Object obj : listTake2) {
                        int i4 = i3 + 1;
                        if (i3 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        lessonElement2 = (LessonElement) obj;
                        if (lessonElement2.isCell()) {
                            str2 = "格子";
                        } else {
                            str2 = "文字框";
                        }
                        arrayList.add(new CustomAccessibilityAction("编辑" + str2 + i4, new Function0() { // from class: com.example.xie.workbench.lesson.LessonPreviewKt$$ExternalSyntheticLambda13
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Boolean.valueOf(LessonPreviewKt.m290x3290f327(workbenchState, lessonElement2));
                            }
                        }));
                        i3 = i4;
                    }
                    arrayList2 = arrayList;
                }
                SemanticsPropertiesKt.setCustomActions(semantics, arrayList2);
                return Unit.INSTANCE;
            }
            sbAppend = new StringBuilder("多选，已选").append(set.size());
            str = "格";
        }
        string = sbAppend.append(str).toString();
        SemanticsPropertiesKt.setStateDescription(semantics, string);
        if (z2) {
            List<LessonElement> listTake3 = CollectionsKt.take(list, 80);
            arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listTake3, 10));
            while (r5.hasNext()) {
                if (set.contains(lessonElement3.getId())) {
                    str3 = "取消选择";
                } else {
                    str3 = "选择";
                }
                arrayList3.add(new CustomAccessibilityAction(str3 + (lessonElement3.getRow() + 1) + "行" + (lessonElement3.getColumn() + 1) + "列", new Function0() { // from class: com.example.xie.workbench.lesson.LessonPreviewKt$$ExternalSyntheticLambda12
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Boolean.valueOf(LessonPreviewKt.m289xd204e3ce(workbenchState, lessonElement3));
                    }
                }));
            }
            arrayList2 = arrayList3;
        } else {
            List listTake4 = CollectionsKt.take(lessonPage.getElements(), 80);
            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listTake4, 10));
            while (r6.hasNext()) {
                int i5 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                lessonElement2 = (LessonElement) obj;
                if (lessonElement2.isCell()) {
                    str2 = "格子";
                } else {
                    str2 = "文字框";
                }
                arrayList.add(new CustomAccessibilityAction("编辑" + str2 + i5, new Function0() { // from class: com.example.xie.workbench.lesson.LessonPreviewKt$$ExternalSyntheticLambda13
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Boolean.valueOf(LessonPreviewKt.m290x3290f327(workbenchState, lessonElement2));
                    }
                }));
                i3 = i5;
            }
            arrayList2 = arrayList;
        }
        SemanticsPropertiesKt.setCustomActions(semantics, arrayList2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: LessonPreviewOverlay_M8183LM$lambda$35$lambda$22$lambda$21$lambda$18$lambda$17 */
    static final boolean m289xd204e3ce(WorkbenchState workbenchState, LessonElement lessonElement) {
        LessonDocumentKt.toggleLessonCellSelection(workbenchState, lessonElement.getId());
        return true;
    }

    /* JADX INFO: renamed from: LessonPreviewOverlay_M8183LM$lambda$35$lambda$22$lambda$21$lambda$20$lambda$19 */
    static final boolean m290x3290f327(WorkbenchState workbenchState, LessonElement lessonElement) {
        LessonDocumentKt.selectLessonElement(workbenchState, lessonElement.getId(), true);
        return true;
    }

    static final Unit LessonPreviewOverlay_M8183LM$lambda$35$lambda$27$lambda$26(LessonPage lessonPage, Density density, Offset offset, LessonElement lessonElement, boolean z, boolean z2, Set set, LessonElement lessonElement2, EditorDraft editorDraft, DrawScope drawScope) {
        DrawScope Canvas = drawScope;
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        PreviewPaperLayout previewPaperLayout = PreviewRulersKt.previewPaperLayout(Float.intBitsToFloat((int) (Canvas.mo5940getSizeNHjbRc() >> 32)), Float.intBitsToFloat((int) (Canvas.mo5940getSizeNHjbRc() & BodyPartID.bodyIdMax)), lessonPage.getWidth(), lessonPage.getHeight(), density.getDensity(), density.getFontScale(), true, true);
        for (LessonElement lessonElementCopy$default : lessonPage.getElements()) {
            if (lessonElementCopy$default.isCell() && offset != null) {
                lessonElementCopy$default = LessonElement.copy$default(lessonElementCopy$default, null, lessonElementCopy$default.getX() + Float.intBitsToFloat((int) (offset.m5131unboximpl() >> 32)), lessonElementCopy$default.getY() + Float.intBitsToFloat((int) (offset.m5131unboximpl() & BodyPartID.bodyIdMax)), 0.0f, 0.0f, 0, 0, 0, 0, 0, 0.0f, false, null, null, null, null, null, 0, 262137, null);
            } else if (lessonElement != null) {
                LessonElement lessonElement3 = Intrinsics.areEqual(lessonElement.getId(), lessonElementCopy$default.getId()) ? lessonElement : null;
                if (lessonElement3 != null) {
                    lessonElementCopy$default = lessonElement3;
                }
            }
            long jM5113constructorimpl = Offset.m5113constructorimpl((((long) Float.floatToRawIntBits(previewPaperLayout.getLeft() + (lessonElementCopy$default.getX() * previewPaperLayout.getScale()))) << 32) | (((long) Float.floatToRawIntBits(previewPaperLayout.getTop() + (lessonElementCopy$default.getY() * previewPaperLayout.getScale()))) & BodyPartID.bodyIdMax));
            long jM5181constructorimpl = Size.m5181constructorimpl((((long) Float.floatToRawIntBits(lessonElementCopy$default.getWidth() * previewPaperLayout.getScale())) << 32) | (((long) Float.floatToRawIntBits(lessonElementCopy$default.getHeight() * previewPaperLayout.getScale())) & BodyPartID.bodyIdMax));
            boolean zContains = (z || z2) ? set.contains(lessonElementCopy$default.getId()) : Intrinsics.areEqual(lessonElementCopy$default.getId(), lessonElement2 != null ? lessonElement2.getId() : null);
            float fGridWidthPx = PreviewLineStyle.INSTANCE.gridWidthPx(density.getDensity(), previewPaperLayout.getScale());
            if (zContains) {
                DrawScope.m5934drawRectnJ9OG0$default(Canvas, Color.m5365copywmQWz5c$default(CloudColors.INSTANCE.m8550getBlue0d7_KjU(), 0.18f, 0.0f, 0.0f, 0.0f, 14, null), jM5113constructorimpl, jM5181constructorimpl, 0.0f, null, null, 0, 120, null);
            }
            CloudColors cloudColors = CloudColors.INSTANCE;
            DrawScope.m5934drawRectnJ9OG0$default(drawScope, zContains ? cloudColors.m8552getBlueStrong0d7_KjU() : cloudColors.m8563getPaperLine0d7_KjU(), jM5113constructorimpl, jM5181constructorimpl, 0.0f, new Stroke(fGridWidthPx * (zContains ? 1.5f : 1.0f), 0.0f, 0, 0, null, 30, null), null, 0, 104, null);
            if (editorDraft.getLesson().getFlowIds().contains(lessonElementCopy$default.getId())) {
                DrawScope.m5921drawCircleVaOC9Bg$default(drawScope, CloudColors.INSTANCE.m8552getBlueStrong0d7_KjU(), drawScope.mo1034toPx0680j_4(C1364Dp.m8149constructorimpl(3.0f)), Offset.m5126plusMKHz9U(jM5113constructorimpl, Offset.m5113constructorimpl((((long) Float.floatToRawIntBits(drawScope.mo1034toPx0680j_4(C1364Dp.m8149constructorimpl(5.0f)))) << 32) | (((long) Float.floatToRawIntBits(drawScope.mo1034toPx0680j_4(C1364Dp.m8149constructorimpl(5.0f)))) & BodyPartID.bodyIdMax))), 0.0f, null, null, 0, 120, null);
            }
            Canvas = drawScope;
        }
        return Unit.INSTANCE;
    }

    static final Unit LessonPreviewOverlay_M8183LM$lambda$35$lambda$34(LessonPage lessonPage, Density density, List list, LessonElement lessonElement, List list2, BoxWithConstraintsScope BoxWithConstraints, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
        ComposerKt.sourceInformation(composer, "C*130@8054L188,134@8381L22,130@8034L370:LessonPreview.kt#l1jo0e");
        int i2 = (i & 6) == 0 ? i | (composer.changed(BoxWithConstraints) ? 4 : 2) : i;
        if (composer.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-76470561, i2, -1, "com.example.xie.workbench.lesson.LessonPreviewOverlay.<anonymous>.<anonymous> (LessonPreview.kt:122)");
            }
            final PreviewPaperLayout previewPaperLayout = PreviewRulersKt.previewPaperLayout(Constraints.m8102getMaxWidthimpl(BoxWithConstraints.mo1341getConstraintsmsEJaDk()), Constraints.m8101getMaxHeightimpl(BoxWithConstraints.mo1341getConstraintsmsEJaDk()), lessonPage.getWidth(), lessonPage.getHeight(), density.getDensity(), density.getFontScale(), true, true);
            LessonElement lessonElement2 = (LessonElement) CollectionsKt.getOrNull(list, 1);
            List listCreateListBuilder = CollectionsKt.createListBuilder();
            listCreateListBuilder.add(TuplesKt.m451to("教案选中格子", lessonElement));
            if (lessonElement2 != null && list2.contains("教案相邻格子")) {
                listCreateListBuilder.add(TuplesKt.m451to("教案相邻格子", lessonElement2));
            }
            for (Pair pair : CollectionsKt.build(listCreateListBuilder)) {
                String str = (String) pair.component1();
                final LessonElement lessonElement3 = (LessonElement) pair.component2();
                Modifier.Companion companion = Modifier.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer, -473747237, "CC(remember):LessonPreview.kt#9igjgp");
                boolean zChanged = composer.changed(previewPaperLayout) | composer.changedInstance(lessonElement3);
                Object objRememberedValue = composer.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function1() { // from class: com.example.xie.workbench.lesson.LessonPreviewKt$$ExternalSyntheticLambda9
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return LessonPreviewKt.m291xaea97d45(previewPaperLayout, lessonElement3, (Density) obj);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                BoxKt.Box(NoteDemoControlsKt.noteDemoTarget(SizeKt.m1495sizeVpY3zN4(OffsetKt.offset(companion, (Function1) objRememberedValue), density.mo1030toDpu2uoSUM(lessonElement3.getWidth() * previewPaperLayout.getScale()), density.mo1030toDpu2uoSUM(lessonElement3.getHeight() * previewPaperLayout.getScale())), str, composer, 0), composer, 0);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: LessonPreviewOverlay_M8183LM$lambda$35$lambda$34$lambda$31$lambda$30 */
    static final IntOffset m291xaea97d45(PreviewPaperLayout previewPaperLayout, LessonElement lessonElement, Density offset) {
        Intrinsics.checkNotNullParameter(offset, "$this$offset");
        return IntOffset.m8268boximpl(IntOffset.m8271constructorimpl((((long) MathKt.roundToInt(previewPaperLayout.getLeft() + (lessonElement.getX() * previewPaperLayout.getScale()))) << 32) | (((long) MathKt.roundToInt(previewPaperLayout.getTop() + (lessonElement.getY() * previewPaperLayout.getScale()))) & BodyPartID.bodyIdMax)));
    }

    public static final void LessonPreviewActions(final WorkbenchState state, final EditorDraft draft, Composer composer, final int i) {
        final WorkbenchState workbenchState;
        Composer composer2;
        final EditorDraft editorDraft;
        StringBuilder sbAppend;
        String str;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(draft, "draft");
        Composer composerStartRestartGroup = composer.startRestartGroup(2115295813);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(LessonPreviewActions)N(state,draft)154@9477L1758,153@9254L1981:LessonPreview.kt#l1jo0e");
        int i2 = (i & 6) == 0 ? (composerStartRestartGroup.changedInstance(state) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(draft) ? 32 : 16;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            workbenchState = state;
            composer2 = composerStartRestartGroup;
            editorDraft = draft;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2115295813, i2, -1, "com.example.xie.workbench.lesson.LessonPreviewActions (LessonPreview.kt:143)");
            }
            final LessonPage lessonPagePage = draft.getLesson().page(draft.getPage());
            final LessonElement lessonElementActive = draft.getLesson().active(draft.getPage());
            final String lowerCase = draft.getMode().name().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            List<LessonElement> elements = lessonPagePage.getElements();
            ArrayList arrayList = new ArrayList();
            for (Object obj : elements) {
                if (((LessonElement) obj).isCell()) {
                    arrayList.add(obj);
                }
            }
            final ArrayList arrayList2 = arrayList;
            LessonCellSelection lessonCellSelection = state.getLessonCellSelection();
            if (lessonCellSelection == null || lessonCellSelection.getMode() != draft.getMode() || !Intrinsics.areEqual(lessonCellSelection.getPageId(), lessonPagePage.getId())) {
                lessonCellSelection = null;
            }
            final boolean z = (lessonCellSelection == null || lessonCellSelection.getWholeTable()) ? false : true;
            Set<String> ids = lessonCellSelection != null ? lessonCellSelection.getIds() : null;
            if (ids == null) {
                ids = SetsKt.emptySet();
            }
            Set<String> set = ids;
            ArrayList arrayList3 = arrayList2;
            ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
            Iterator it = arrayList3.iterator();
            while (it.hasNext()) {
                arrayList4.add(((LessonElement) it.next()).getId());
            }
            final Set setIntersect = CollectionsKt.intersect(set, CollectionsKt.toSet(arrayList4));
            final boolean z2 = draft.getMode() == CreationMode.TABLE;
            if (lessonCellSelection == null || !lessonCellSelection.getWholeTable()) {
                sbAppend = new StringBuilder().append(lowerCase);
                str = "_selection_actions";
            } else {
                sbAppend = new StringBuilder().append(lowerCase);
                str = "_whole_table_selected";
            }
            final LessonCellSelection lessonCellSelection2 = lessonCellSelection;
            Modifier modifierTestTag = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), sbAppend.append(str).toString());
            Arrangement.Horizontal horizontalM1318spacedByD5KLDUw = Arrangement.INSTANCE.m1318spacedByD5KLDUw(C1364Dp.m8149constructorimpl(8.0f), Alignment.INSTANCE.getEnd());
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(8.0f));
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            workbenchState = state;
            ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1083123734, true, new Function3() { // from class: com.example.xie.workbench.lesson.LessonPreviewKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                    return LessonPreviewKt.LessonPreviewActions$lambda$54(lessonCellSelection2, lowerCase, state, z, setIntersect, lessonElementActive, arrayList2, z2, draft, lessonPagePage, (FlowRowScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                }
            }, composerStartRestartGroup, 54);
            composer2 = composerStartRestartGroup;
            editorDraft = draft;
            FlowLayoutKt.FlowRow(modifierTestTag, horizontalM1318spacedByD5KLDUw, horizontalOrVerticalM1317spacedBy0680j_4, centerVertically, 0, 0, composableLambdaRememberComposableLambda, composer2, 1576368, 48);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.lesson.LessonPreviewKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return LessonPreviewKt.LessonPreviewActions$lambda$55(workbenchState, editorDraft, i, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static final Unit LessonPreviewActions$lambda$54(LessonCellSelection lessonCellSelection, String str, WorkbenchState workbenchState, boolean z, Set set, LessonElement lessonElement, List list, boolean z2, EditorDraft editorDraft, LessonPage lessonPage, FlowRowScope FlowRow, Composer composer, int i) {
        String str2;
        final WorkbenchState workbenchState2;
        String str3;
        Object obj;
        int i2;
        float f;
        int i3;
        int i4;
        int i5;
        int i6;
        Composer composer2 = composer;
        Intrinsics.checkNotNullParameter(FlowRow, "$this$FlowRow");
        ComposerKt.sourceInformation(composer2, "C:LessonPreview.kt#l1jo0e");
        int i7 = 0;
        if (composer2.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1083123734, i, -1, "com.example.xie.workbench.lesson.LessonPreviewActions.<anonymous> (LessonPreview.kt:155)");
            }
            if (lessonCellSelection == null || !lessonCellSelection.getWholeTable()) {
                str2 = str;
                workbenchState2 = workbenchState;
                str3 = "CC(remember):LessonPreview.kt#9igjgp";
                obj = null;
                i2 = 2;
                f = 0.0f;
                if (z) {
                    composer2.startReplaceGroup(750456044);
                    ComposerKt.sourceInformation(composer2, "159@9913L22,160@10009L36,159@9801L244,161@10169L36,161@10058L147");
                    String str4 = "合并（" + set.size() + "）";
                    i3 = 48;
                    Modifier modifierNoteDemoTarget = NoteDemoControlsKt.noteDemoTarget(TestTagKt.testTag(SizeKt.m1481heightInVpY3zN4$default(Modifier.INSTANCE, C1364Dp.m8149constructorimpl(48.0f), 0.0f, 2, null), str2 + "_merge_confirm"), "合并格子", composer2, 48);
                    float fM8149constructorimpl = C1364Dp.m8149constructorimpl(76.0f);
                    i4 = 1;
                    boolean z3 = set.size() > 1;
                    ComposerKt.sourceInformationMarkerStart(composer2, -1499805682, str3);
                    boolean zChangedInstance = composer2.changedInstance(workbenchState2);
                    Object objRememberedValue = composer2.rememberedValue();
                    if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function0() { // from class: com.example.xie.workbench.lesson.LessonPreviewKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return LessonPreviewKt.LessonPreviewActions$lambda$54$lambda$43$lambda$42(workbenchState2);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    EditorScreensKt.m8610EditorMenuButtonhGBTI10(str4, modifierNoteDemoTarget, z3, fM8149constructorimpl, (Function0) objRememberedValue, composer2, 3072, 0);
                    Modifier modifierTestTag = TestTagKt.testTag(SizeKt.m1481heightInVpY3zN4$default(Modifier.INSTANCE, C1364Dp.m8149constructorimpl(48.0f), 0.0f, 2, null), str2 + "_merge_cancel");
                    float fM8149constructorimpl2 = C1364Dp.m8149constructorimpl(48.0f);
                    ComposerKt.sourceInformationMarkerStart(composer2, -1499800562, str3);
                    boolean zChangedInstance2 = composer2.changedInstance(workbenchState2);
                    Object objRememberedValue2 = composer2.rememberedValue();
                    if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new Function0() { // from class: com.example.xie.workbench.lesson.LessonPreviewKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return LessonPreviewKt.LessonPreviewActions$lambda$54$lambda$45$lambda$44(workbenchState2);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue2);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    EditorScreensKt.m8610EditorMenuButtonhGBTI10("取消", modifierTestTag, false, fM8149constructorimpl2, (Function0) objRememberedValue2, composer2, 3078, 4);
                    composer2.endReplaceGroup();
                } else {
                    i3 = 48;
                    i4 = 1;
                    if (lessonElement != null) {
                        composer2.startReplaceGroup(750900491);
                        ComposerKt.sourceInformation(composer2, "163@10373L33,163@10257L149");
                        Modifier modifierTestTag2 = TestTagKt.testTag(SizeKt.m1481heightInVpY3zN4$default(Modifier.INSTANCE, C1364Dp.m8149constructorimpl(48.0f), 0.0f, 2, null), str2 + "_selected_settings");
                        float fM8149constructorimpl3 = C1364Dp.m8149constructorimpl(48.0f);
                        ComposerKt.sourceInformationMarkerStart(composer2, -1499794037, str3);
                        boolean zChangedInstance3 = composer2.changedInstance(workbenchState2);
                        Object objRememberedValue3 = composer2.rememberedValue();
                        if (zChangedInstance3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue3 = new Function0() { // from class: com.example.xie.workbench.lesson.LessonPreviewKt$$ExternalSyntheticLambda5
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return LessonPreviewKt.LessonPreviewActions$lambda$54$lambda$47$lambda$46(workbenchState2);
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue3);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        EditorScreensKt.m8610EditorMenuButtonhGBTI10("设置", modifierTestTag2, false, fM8149constructorimpl3, (Function0) objRememberedValue3, composer2, 3078, 4);
                        composer2.endReplaceGroup();
                    } else {
                        i5 = 740733080;
                        composer2.startReplaceGroup(740733080);
                        composer2.endReplaceGroup();
                    }
                }
                i5 = 740733080;
            } else {
                composer2.startReplaceGroup(750184577);
                ComposerKt.sourceInformation(composer2, "156@9584L10,156@9533L74,157@9724L32,157@9620L136");
                obj = null;
                i2 = 2;
                LocalizedUiKt.m8673UiTextIbK3jfQ("已选整表", null, CloudColors.INSTANCE.m8552getBlueStrong0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getLabelMedium(), false, composer, 390, 0, 196602);
                composer2 = composer;
                f = 0.0f;
                str2 = str;
                Modifier modifierTestTag3 = TestTagKt.testTag(SizeKt.m1481heightInVpY3zN4$default(Modifier.INSTANCE, C1364Dp.m8149constructorimpl(48.0f), 0.0f, 2, null), str2 + "_table_cancel");
                float fM8149constructorimpl4 = C1364Dp.m8149constructorimpl(48.0f);
                str3 = "CC(remember):LessonPreview.kt#9igjgp";
                ComposerKt.sourceInformationMarkerStart(composer2, -1499814806, str3);
                workbenchState2 = workbenchState;
                boolean zChangedInstance4 = composer2.changedInstance(workbenchState2);
                Object objRememberedValue4 = composer2.rememberedValue();
                if (zChangedInstance4 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = new Function0() { // from class: com.example.xie.workbench.lesson.LessonPreviewKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return LessonPreviewKt.LessonPreviewActions$lambda$54$lambda$41$lambda$40(workbenchState2);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue4);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                EditorScreensKt.m8610EditorMenuButtonhGBTI10("取消", modifierTestTag3, false, fM8149constructorimpl4, (Function0) objRememberedValue4, composer2, 3078, 4);
                composer2.endReplaceGroup();
                i5 = 740733080;
                i3 = 48;
                i4 = 1;
            }
            if (lessonCellSelection != null || list.size() <= i4) {
                i6 = i5;
                composer2.startReplaceGroup(i6);
            } else {
                composer2.startReplaceGroup(-1499790907);
                ComposerKt.sourceInformation(composer2, "165@10553L20,165@10597L56,165@10466L187");
                Modifier modifierNoteDemoTarget2 = NoteDemoControlsKt.noteDemoTarget(TestTagKt.testTag(SizeKt.m1481heightInVpY3zN4$default(Modifier.INSTANCE, C1364Dp.m8149constructorimpl(48.0f), f, i2, obj), str2 + "_multiselect"), "多选", composer2, i3);
                float fM8149constructorimpl5 = C1364Dp.m8149constructorimpl(48.0f);
                ComposerKt.sourceInformationMarkerStart(composer2, -1499786846, str3);
                boolean zChangedInstance5 = composer2.changedInstance(workbenchState2);
                Object objRememberedValue5 = composer2.rememberedValue();
                if (zChangedInstance5 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue5 = new Function0() { // from class: com.example.xie.workbench.lesson.LessonPreviewKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return LessonPreviewKt.LessonPreviewActions$lambda$54$lambda$49$lambda$48(workbenchState2);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue5);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                i6 = i5;
                EditorScreensKt.m8610EditorMenuButtonhGBTI10("多选", modifierNoteDemoTarget2, false, fM8149constructorimpl5, (Function0) objRememberedValue5, composer2, 3078, 4);
            }
            composer2.endReplaceGroup();
            if (z2) {
                composer2.startReplaceGroup(i6);
            } else {
                composer2.startReplaceGroup(751330151);
                ComposerKt.sourceInformation(composer2, "169@10865L50,168@10674L241");
                Modifier modifierTestTag4 = TestTagKt.testTag(SizeKt.m1481heightInVpY3zN4$default(Modifier.INSTANCE, C1364Dp.m8149constructorimpl(48.0f), f, i2, obj), "lesson_clear_preview");
                float fM8149constructorimpl6 = C1364Dp.m8149constructorimpl(48.0f);
                boolean z4 = (workbenchState2.getCanEditCoordinates() && editorDraft.getLesson().getHasPreviewToClear$app()) ? i4 : 0;
                ComposerKt.sourceInformationMarkerStart(composer2, -1499778276, str3);
                boolean zChangedInstance6 = composer2.changedInstance(workbenchState2);
                Object objRememberedValue6 = composer2.rememberedValue();
                if (zChangedInstance6 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue6 = new Function0() { // from class: com.example.xie.workbench.lesson.LessonPreviewKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return LessonPreviewKt.LessonPreviewActions$lambda$54$lambda$51$lambda$50(workbenchState2);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue6);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                EditorScreensKt.m8610EditorMenuButtonhGBTI10("清除", modifierTestTag4, z4, fM8149constructorimpl6, (Function0) objRememberedValue6, composer2, 3126, 0);
            }
            composer2.endReplaceGroup();
            if (z2) {
                composer2.startReplaceGroup(751590706);
                ComposerKt.sourceInformation(composer2, "172@11020L20,173@11176L53,172@10935L294");
                Modifier modifierNoteDemoTarget3 = NoteDemoControlsKt.noteDemoTarget(TestTagKt.testTag(SizeKt.m1481heightInVpY3zN4$default(Modifier.INSTANCE, C1364Dp.m8149constructorimpl(48.0f), f, i2, obj), "table_clear_preview"), "清除", composer2, 54);
                float fM8149constructorimpl7 = C1364Dp.m8149constructorimpl(48.0f);
                if (workbenchState2.getCanEditCoordinates() && (!lessonPage.getElements().isEmpty() || lessonPage.getBackground().length() > 0)) {
                    i7 = i4;
                }
                ComposerKt.sourceInformationMarkerStart(composer2, -1499768321, str3);
                boolean zChangedInstance7 = composer2.changedInstance(workbenchState2);
                Object objRememberedValue7 = composer2.rememberedValue();
                if (zChangedInstance7 || objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue7 = new Function0() { // from class: com.example.xie.workbench.lesson.LessonPreviewKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return LessonPreviewKt.LessonPreviewActions$lambda$54$lambda$53$lambda$52(workbenchState2);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue7);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                EditorScreensKt.m8610EditorMenuButtonhGBTI10("清除", modifierNoteDemoTarget3, i7, fM8149constructorimpl7, (Function0) objRememberedValue7, composer2, 3078, 0);
            } else {
                composer2.startReplaceGroup(i6);
            }
            composer2.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer2.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit LessonPreviewActions$lambda$54$lambda$41$lambda$40(WorkbenchState workbenchState) {
        workbenchState.setLessonCellSelection(null);
        return Unit.INSTANCE;
    }

    static final Unit LessonPreviewActions$lambda$54$lambda$43$lambda$42(WorkbenchState workbenchState) {
        LessonDocumentKt.mergeLessonCellSelection(workbenchState);
        return Unit.INSTANCE;
    }

    static final Unit LessonPreviewActions$lambda$54$lambda$45$lambda$44(WorkbenchState workbenchState) {
        workbenchState.setLessonCellSelection(null);
        return Unit.INSTANCE;
    }

    static final Unit LessonPreviewActions$lambda$54$lambda$47$lambda$46(WorkbenchState workbenchState) {
        workbenchState.setSheet("lessonElement");
        return Unit.INSTANCE;
    }

    static final Unit LessonPreviewActions$lambda$54$lambda$49$lambda$48(WorkbenchState workbenchState) {
        LessonDocumentKt.startLessonCellSelection(workbenchState);
        return Unit.INSTANCE;
    }

    static final Unit LessonPreviewActions$lambda$54$lambda$51$lambda$50(WorkbenchState workbenchState) {
        LessonDocumentKt.clearLessonPreview(workbenchState);
        return Unit.INSTANCE;
    }

    static final Unit LessonPreviewActions$lambda$54$lambda$53$lambda$52(WorkbenchState workbenchState) {
        TableActionsKt.clearCurrentTablePage(workbenchState);
        return Unit.INSTANCE;
    }

    private static final Bitmap lessonBackground$lambda$1(State<Bitmap> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean LessonPreviewOverlay_M8183LM$lambda$8(State<Boolean> state) {
        return state.getValue().booleanValue();
    }

    static final DisposableEffectResult LessonPreviewOverlay_M8183LM$lambda$11$lambda$10(final WorkbenchState workbenchState, DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        return new DisposableEffectResult() { // from class: com.example.xie.workbench.lesson.LessonPreviewKt$LessonPreviewOverlay_M8183LM$lambda$11$lambda$10$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
                workbenchState.setLessonCellSelection(null);
            }
        };
    }
}
