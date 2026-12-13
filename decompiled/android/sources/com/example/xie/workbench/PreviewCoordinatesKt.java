package com.example.xie.workbench;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.gestures.ForEachGestureKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxWithConstraintsKt;
import androidx.compose.foundation.layout.BoxWithConstraintsScope;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.p000ui.Modifier;
import androidx.compose.p000ui.geometry.Offset;
import androidx.compose.p000ui.geometry.Size;
import androidx.compose.p000ui.graphics.AndroidCanvas_androidKt;
import androidx.compose.p000ui.graphics.ColorFilter;
import androidx.compose.p000ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.p000ui.graphics.GraphicsLayerScope;
import androidx.compose.p000ui.graphics.drawscope.DrawScope;
import androidx.compose.p000ui.graphics.painter.Painter;
import androidx.compose.p000ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.p000ui.input.pointer.PointerInputEventHandler;
import androidx.compose.p000ui.input.pointer.PointerInputScope;
import androidx.compose.p000ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.p000ui.platform.CompositionLocalsKt;
import androidx.compose.p000ui.platform.TestTagKt;
import androidx.compose.p000ui.platform.ViewConfiguration;
import androidx.compose.p000ui.res.PainterResources_androidKt;
import androidx.compose.p000ui.semantics.SemanticsModifierKt;
import androidx.compose.p000ui.semantics.SemanticsPropertiesKt;
import androidx.compose.p000ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.p000ui.unit.C1364Dp;
import androidx.compose.p000ui.unit.Density;
import androidx.compose.p000ui.unit.DpKt;
import androidx.compose.p000ui.unit.DpSize;
import androidx.compose.p000ui.unit.IntOffset;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.core.app.NotificationCompat;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import androidx.profileinstaller.ProfileVerifier;
import androidx.window.reflection.WindowExtensionsConstants;
import com.example.xie.p003ui.theme.CloudColors;
import com.example.xie.workbench.fondant.FondantWorkspace;
import com.example.xie.workbench.lesson.LessonHandleDrag;
import com.example.xie.workbench.lesson.LessonTextBoxHandlesKt;
import com.example.xie.workbench.localization.UiRuntime;
import com.example.xie.workbench.storage.FileWorkbenchStore;
import com.example.xie.workbench.writing.PenPoint;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import org.bouncycastle.asn1.cmc.BodyPartID;
import org.bouncycastle.pqc.crypto.crystals.kyber.KyberEngine;
import org.opencv.imgproc.Imgproc;

/* JADX INFO: compiled from: PreviewCoordinates.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000l\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001d\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0000¢\u0006\u0002\u0010\u0006\u001a\u009d\u0001\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u00132\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u00192\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0018\b\u0002\u0010\u001c\u001a\u0012\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\u001e\u0018\u00010\u001dH\u0001¢\u0006\u0004\b\u001f\u0010 \u001a+\u0010!\u001a\u00020\b*\u00020\"2\u0006\u0010#\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010$\u001a\u00020%H\u0002¢\u0006\u0004\b&\u0010'¨\u0006(²\u0006\n\u0010)\u001a\u00020\u0001X\u008a\u008e\u0002"}, m444d2 = {"previewCoordinateOrigin", "Landroidx/compose/ui/geometry/Offset;", WindowExtensionsConstants.LAYOUT_PACKAGE, "Lcom/example/xie/workbench/PreviewPaperLayout;", "coordinates", "Lcom/example/xie/workbench/PreviewCoordinates;", "(Lcom/example/xie/workbench/PreviewPaperLayout;Lcom/example/xie/workbench/PreviewCoordinates;)J", "PreviewCoordinateControl", "", "state", "Lcom/example/xie/workbench/WorkbenchState;", "paperWidthMm", "", "paperHeightMm", "modifier", "Landroidx/compose/ui/Modifier;", "anchor", "Lcom/example/xie/workbench/writing/PenPoint;", "interactive", "", "showAxes", "showPencil", "dragOffset", "Landroidx/compose/runtime/MutableState;", "protectedActions", "Landroidx/compose/ui/unit/DpSize;", "viewport", "Lcom/example/xie/workbench/PreviewViewportState;", "originDrag", "Lkotlin/Function1;", "Lcom/example/xie/workbench/lesson/LessonHandleDrag;", "PreviewCoordinateControl-Ih1dARg", "(Lcom/example/xie/workbench/WorkbenchState;FFLandroidx/compose/ui/Modifier;Lcom/example/xie/workbench/writing/PenPoint;ZZZLandroidx/compose/runtime/MutableState;JLcom/example/xie/workbench/PreviewViewportState;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;III)V", "drawPreviewCoordinates", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "tip", "paint", "Landroid/graphics/Paint;", "drawPreviewCoordinates-ubNVwUQ", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;JLcom/example/xie/workbench/PreviewCoordinates;Landroid/graphics/Paint;)V", "app", "drag"}, m445k = 2, m446mv = {2, 2, 0}, m448xi = 48)
public final class PreviewCoordinatesKt {
    static final Unit PreviewCoordinateControl_Ih1dARg$lambda$27(WorkbenchState workbenchState, float f, float f2, Modifier modifier, PenPoint penPoint, boolean z, boolean z2, boolean z3, MutableState mutableState, long j, PreviewViewportState previewViewportState, Function1 function1, int i, int i2, int i3, Composer composer, int i4) {
        m8615PreviewCoordinateControlIh1dARg(workbenchState, f, f2, modifier, penPoint, z, z2, z3, mutableState, j, previewViewportState, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2), i3);
        return Unit.INSTANCE;
    }

    public static final long previewCoordinateOrigin(PreviewPaperLayout layout, PreviewCoordinates coordinates) {
        Intrinsics.checkNotNullParameter(layout, "layout");
        Intrinsics.checkNotNullParameter(coordinates, "coordinates");
        float right = coordinates.getRight() ? layout.getRight() : layout.getLeft();
        return Offset.m5113constructorimpl((((long) Float.floatToRawIntBits(coordinates.getBottom() ? layout.getBottom() : layout.getTop())) & BodyPartID.bodyIdMax) | (((long) Float.floatToRawIntBits(right)) << 32));
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0127  */
    /* JADX WARN: Code duplicated, block: B:102:0x012b  */
    /* JADX WARN: Code duplicated, block: B:104:0x0133  */
    /* JADX WARN: Code duplicated, block: B:105:0x0136  */
    /* JADX WARN: Code duplicated, block: B:107:0x013b  */
    /* JADX WARN: Code duplicated, block: B:110:0x0145  */
    /* JADX WARN: Code duplicated, block: B:111:0x014a  */
    /* JADX WARN: Code duplicated, block: B:113:0x014e  */
    /* JADX WARN: Code duplicated, block: B:115:0x0158  */
    /* JADX WARN: Code duplicated, block: B:116:0x015b  */
    /* JADX WARN: Code duplicated, block: B:118:0x0160  */
    /* JADX WARN: Code duplicated, block: B:121:0x0174  */
    /* JADX WARN: Code duplicated, block: B:125:0x017d  */
    /* JADX WARN: Code duplicated, block: B:128:0x0186  */
    /* JADX WARN: Code duplicated, block: B:130:0x0190  */
    /* JADX WARN: Code duplicated, block: B:138:0x01b5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:139:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:140:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:142:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:144:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:146:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:148:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:150:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:151:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:154:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:155:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:157:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:158:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:161:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:162:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:165:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:168:0x0229  */
    /* JADX WARN: Code duplicated, block: B:171:0x0266  */
    /* JADX WARN: Code duplicated, block: B:172:0x0271  */
    /* JADX WARN: Code duplicated, block: B:175:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:177:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:180:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:182:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x006d  */
    /* JADX WARN: Code duplicated, block: B:38:0x0070  */
    /* JADX WARN: Code duplicated, block: B:40:0x0074  */
    /* JADX WARN: Code duplicated, block: B:42:0x007c  */
    /* JADX WARN: Code duplicated, block: B:43:0x007f  */
    /* JADX WARN: Code duplicated, block: B:48:0x008c  */
    /* JADX WARN: Code duplicated, block: B:49:0x0091  */
    /* JADX WARN: Code duplicated, block: B:51:0x0097  */
    /* JADX WARN: Code duplicated, block: B:53:0x009d  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:58:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:59:0x00af  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:63:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:64:0x00be  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:69:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:71:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:74:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:78:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:79:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:81:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:83:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:84:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:88:0x0104  */
    /* JADX WARN: Code duplicated, block: B:90:0x0108  */
    /* JADX WARN: Code duplicated, block: B:93:0x0113 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:96:0x011a  */
    /* JADX WARN: Code duplicated, block: B:99:0x0120  */
    /* JADX INFO: renamed from: PreviewCoordinateControl-Ih1dARg, reason: not valid java name */
    public static final void m8615PreviewCoordinateControlIh1dARg(final WorkbenchState state, final float f, final float f2, Modifier modifier, PenPoint penPoint, boolean z, boolean z2, boolean z3, MutableState<Offset> mutableState, long j, final PreviewViewportState previewViewportState, Function1<? super Float, ? extends LessonHandleDrag> function1, Composer composer, final int i, final int i2, final int i3) {
        int i4;
        Modifier modifier2;
        int i5;
        PenPoint penPoint2;
        int i6;
        int i7;
        final boolean z4;
        int i8;
        int i9;
        final boolean z5;
        int i10;
        int i11;
        boolean z6;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        boolean z7;
        Composer composer2;
        final MutableState<Offset> mutableState2;
        final PreviewViewportState previewViewportState2;
        final Function1<? super Float, ? extends LessonHandleDrag> function2;
        final boolean z8;
        final Modifier modifier3;
        final PenPoint penPoint3;
        final long j2;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Modifier.Companion companion;
        MutableState<Offset> mutableState3;
        int i22;
        PreviewViewportState previewViewportState3;
        final boolean z9;
        final boolean z10;
        MutableState<Offset> mutableState4;
        final Function1<? super Float, ? extends LessonHandleDrag> function3;
        Object objRememberedValue;
        Modifier.Companion companionTestTag;
        Intrinsics.checkNotNullParameter(state, "state");
        Composer composerStartRestartGroup = composer.startRestartGroup(378915400);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(PreviewCoordinateControl)N(state,paperWidthMm,paperHeightMm,modifier,anchor,interactive,showAxes,showPencil,dragOffset,protectedActions:c#ui.unit.DpSize,viewport,originDrag)76@3611L41,77@3670L39,78@3748L7,79@3884L5689,79@3760L5813:PreviewCoordinates.kt#o00eoc");
        if ((i & 6) == 0) {
            i4 = (composerStartRestartGroup.changedInstance(state) ? 4 : 2) | i;
        } else {
            i4 = i;
        }
        if ((i & 48) == 0) {
            i4 |= composerStartRestartGroup.changed(f) ? 32 : 16;
        }
        if ((i & KyberEngine.KyberPolyBytes) == 0) {
            i4 |= composerStartRestartGroup.changed(f2) ? 256 : 128;
        }
        int i23 = i3 & 8;
        if (i23 == 0) {
            if ((i & 3072) == 0) {
                modifier2 = modifier;
                i4 |= composerStartRestartGroup.changed(modifier2) ? 2048 : 1024;
            }
            i5 = i3 & 16;
            if (i5 != 0) {
                if ((i & 24576) == 0) {
                    penPoint2 = penPoint;
                    if (composerStartRestartGroup.changed(penPoint2)) {
                        i6 = 16384;
                    } else {
                        i6 = 8192;
                    }
                    i4 |= i6;
                }
                i7 = i3 & 32;
                if (i7 != 0) {
                    i4 |= ProfileVerifier.CompilationStatus.f218xf2722a21;
                    z4 = z;
                } else {
                    z4 = z;
                    if ((i & ProfileVerifier.CompilationStatus.f218xf2722a21) == 0) {
                        if (composerStartRestartGroup.changed(z4)) {
                            i8 = 131072;
                        } else {
                            i8 = 65536;
                        }
                        i4 |= i8;
                    }
                }
                i9 = i3 & 64;
                if (i9 != 0) {
                    i4 |= 1572864;
                    z5 = z2;
                } else {
                    z5 = z2;
                    if ((i & 1572864) == 0) {
                        if (composerStartRestartGroup.changed(z5)) {
                            i10 = 1048576;
                        } else {
                            i10 = 524288;
                        }
                        i4 |= i10;
                    }
                }
                i11 = i3 & 128;
                if (i11 != 0) {
                    i4 |= 12582912;
                    z6 = z3;
                } else {
                    z6 = z3;
                    if ((i & 12582912) == 0) {
                        if (composerStartRestartGroup.changed(z6)) {
                            i12 = 8388608;
                        } else {
                            i12 = 4194304;
                        }
                        i4 |= i12;
                    }
                }
                i13 = i3 & 256;
                if (i13 != 0) {
                    i4 |= 100663296;
                } else if ((i & 100663296) == 0) {
                    if (composerStartRestartGroup.changed(mutableState)) {
                        i14 = AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
                    } else {
                        i14 = FileWorkbenchStore.MAX_BYTES;
                    }
                    i4 |= i14;
                }
                if ((i & 805306368) != 0) {
                    i4 |= ((i3 & 512) == 0 || !composerStartRestartGroup.changed(j)) ? 268435456 : 536870912;
                }
                i15 = i3 & 1024;
                if (i15 != 0) {
                    i16 = i2 | 6;
                } else if ((i2 & 6) == 0) {
                    if (composerStartRestartGroup.changed(previewViewportState)) {
                        i17 = 4;
                    } else {
                        i17 = 2;
                    }
                    i16 = i2 | i17;
                } else {
                    i16 = i2;
                }
                i18 = i3 & 2048;
                if (i18 != 0) {
                    i16 |= 48;
                } else if ((i2 & 48) != 0) {
                    if (composerStartRestartGroup.changedInstance(function1)) {
                        i19 = 32;
                    } else {
                        i19 = 16;
                    }
                    i16 |= i19;
                }
                i20 = i16;
                i21 = i4;
                if ((i4 & 306783379) == 306783378 || (i20 & 19) != 18) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (composerStartRestartGroup.shouldExecute(z7, i21 & 1)) {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                        if (i23 != 0) {
                            companion = Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if (i5 != 0) {
                            penPoint2 = null;
                        }
                        if (i7 != 0) {
                            z4 = true;
                        }
                        if (i9 != 0) {
                            z5 = true;
                        }
                        if (i11 != 0) {
                            z6 = true;
                        }
                        if (i13 != 0) {
                            mutableState3 = null;
                        } else {
                            mutableState3 = mutableState;
                        }
                        if ((i3 & 512) != 0) {
                            j = DpSize.INSTANCE.m8257getZeroMYxV2XQ();
                            i22 = i21 & (-1879048193);
                        } else {
                            j = j;
                            i22 = i21;
                        }
                        if (i15 != 0) {
                            previewViewportState3 = null;
                        } else {
                            previewViewportState3 = previewViewportState;
                        }
                        boolean z11 = z6;
                        z9 = z4;
                        z10 = z5;
                        mutableState4 = mutableState3;
                        z8 = z11;
                        previewViewportState = previewViewportState3;
                        if (i18 != 0) {
                            function3 = null;
                        } else {
                            function3 = function1;
                        }
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        i22 = (i3 & 512) != 0 ? i21 & (-1879048193) : i21;
                        z8 = z6;
                        companion = modifier2;
                        function3 = function1;
                        z9 = z4;
                        z10 = z5;
                        mutableState4 = mutableState;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(378915400, i22, i20, "com.example.xie.workbench.PreviewCoordinateControl (PreviewCoordinates.kt:74)");
                    }
                    final PreviewCoordinates previewCoordinatesFromSettings = PreviewCoordinates.INSTANCE.fromSettings(state.getValues(), state.getToggles());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -934503087, "CC(remember):PreviewCoordinates.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Paint(1);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    final Paint paint = (Paint) objRememberedValue;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    final Painter painterPainterResource = PainterResources_androidKt.painterResource(Glyph.PEN_TIP.getResource(), composerStartRestartGroup, 6);
                    ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object objConsume = composerStartRestartGroup.consume(localDensity);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    final Density density = (Density) objConsume;
                    Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(companion, 0.0f, 1, null);
                    if (z9) {
                        companionTestTag = TestTagKt.testTag(Modifier.INSTANCE, "preview_coordinate_surface");
                    } else {
                        companionTestTag = Modifier.INSTANCE;
                    }
                    Modifier modifierThen = modifierFillMaxSize$default.then(companionTestTag);
                    final MutableState<Offset> mutableState5 = mutableState4;
                    final PenPoint penPoint4 = penPoint2;
                    final long j3 = j;
                    Modifier modifier4 = companion;
                    Function3 function4 = new Function3() { // from class: com.example.xie.workbench.PreviewCoordinatesKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return PreviewCoordinatesKt.PreviewCoordinateControl_Ih1dARg$lambda$26(density, previewCoordinatesFromSettings, state, penPoint4, mutableState5, z10, paint, z8, painterPainterResource, z9, function3, f, f2, previewViewportState, j3, (BoxWithConstraintsScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    };
                    composer2 = composerStartRestartGroup;
                    BoxWithConstraintsKt.BoxWithConstraints(modifierThen, null, false, ComposableLambdaKt.rememberComposableLambda(1080283058, true, function4, composer2, 54), composer2, 3072, 6);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    mutableState2 = mutableState5;
                    z5 = z10;
                    z4 = z9;
                    function2 = function3;
                    previewViewportState2 = previewViewportState;
                    j2 = j3;
                    penPoint3 = penPoint4;
                    modifier3 = modifier4;
                } else {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    mutableState2 = mutableState;
                    previewViewportState2 = previewViewportState;
                    function2 = function1;
                    z8 = z6;
                    modifier3 = modifier2;
                    penPoint3 = penPoint2;
                    j2 = j;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.PreviewCoordinatesKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return PreviewCoordinatesKt.PreviewCoordinateControl_Ih1dARg$lambda$27(state, f, f2, modifier3, penPoint3, z4, z5, z8, mutableState2, j2, previewViewportState2, function2, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= 24576;
            penPoint2 = penPoint;
            i7 = i3 & 32;
            if (i7 != 0) {
                i4 |= ProfileVerifier.CompilationStatus.f218xf2722a21;
                z4 = z;
            } else {
                z4 = z;
                if ((i & ProfileVerifier.CompilationStatus.f218xf2722a21) == 0) {
                    if (composerStartRestartGroup.changed(z4)) {
                        i8 = 131072;
                    } else {
                        i8 = 65536;
                    }
                    i4 |= i8;
                }
            }
            i9 = i3 & 64;
            if (i9 != 0) {
                i4 |= 1572864;
                z5 = z2;
            } else {
                z5 = z2;
                if ((i & 1572864) == 0) {
                    if (composerStartRestartGroup.changed(z5)) {
                        i10 = 1048576;
                    } else {
                        i10 = 524288;
                    }
                    i4 |= i10;
                }
            }
            i11 = i3 & 128;
            if (i11 != 0) {
                i4 |= 12582912;
                z6 = z3;
            } else {
                z6 = z3;
                if ((i & 12582912) == 0) {
                    if (composerStartRestartGroup.changed(z6)) {
                        i12 = 8388608;
                    } else {
                        i12 = 4194304;
                    }
                    i4 |= i12;
                }
            }
            i13 = i3 & 256;
            if (i13 != 0) {
                i4 |= 100663296;
            } else if ((i & 100663296) == 0) {
                if (composerStartRestartGroup.changed(mutableState)) {
                    i14 = AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
                } else {
                    i14 = FileWorkbenchStore.MAX_BYTES;
                }
                i4 |= i14;
            }
            if ((i & 805306368) != 0) {
                i4 |= ((i3 & 512) == 0 || !composerStartRestartGroup.changed(j)) ? 268435456 : 536870912;
            }
            i15 = i3 & 1024;
            if (i15 != 0) {
                i16 = i2 | 6;
            } else if ((i2 & 6) == 0) {
                if (composerStartRestartGroup.changed(previewViewportState)) {
                    i17 = 4;
                } else {
                    i17 = 2;
                }
                i16 = i2 | i17;
            } else {
                i16 = i2;
            }
            i18 = i3 & 2048;
            if (i18 != 0) {
                i16 |= 48;
            } else if ((i2 & 48) != 0) {
                if (composerStartRestartGroup.changedInstance(function1)) {
                    i19 = 32;
                } else {
                    i19 = 16;
                }
                i16 |= i19;
            }
            i20 = i16;
            i21 = i4;
            if ((i4 & 306783379) == 306783378) {
                z7 = true;
            } else {
                z7 = true;
            }
            if (composerStartRestartGroup.shouldExecute(z7, i21 & 1)) {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i23 != 0) {
                        companion = Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i5 != 0) {
                        penPoint2 = null;
                    }
                    if (i7 != 0) {
                        z4 = true;
                    }
                    if (i9 != 0) {
                        z5 = true;
                    }
                    if (i11 != 0) {
                        z6 = true;
                    }
                    if (i13 != 0) {
                        mutableState3 = null;
                    } else {
                        mutableState3 = mutableState;
                    }
                    if ((i3 & 512) != 0) {
                        j = DpSize.INSTANCE.m8257getZeroMYxV2XQ();
                        i22 = i21 & (-1879048193);
                    } else {
                        j = j;
                        i22 = i21;
                    }
                    if (i15 != 0) {
                        previewViewportState3 = null;
                    } else {
                        previewViewportState3 = previewViewportState;
                    }
                    boolean z12 = z6;
                    z9 = z4;
                    z10 = z5;
                    mutableState4 = mutableState3;
                    z8 = z12;
                    previewViewportState = previewViewportState3;
                    if (i18 != 0) {
                        function3 = null;
                    } else {
                        function3 = function1;
                    }
                } else {
                    if (i23 != 0) {
                        companion = Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i5 != 0) {
                        penPoint2 = null;
                    }
                    if (i7 != 0) {
                        z4 = true;
                    }
                    if (i9 != 0) {
                        z5 = true;
                    }
                    if (i11 != 0) {
                        z6 = true;
                    }
                    if (i13 != 0) {
                        mutableState3 = null;
                    } else {
                        mutableState3 = mutableState;
                    }
                    if ((i3 & 512) != 0) {
                        j = DpSize.INSTANCE.m8257getZeroMYxV2XQ();
                        i22 = i21 & (-1879048193);
                    } else {
                        j = j;
                        i22 = i21;
                    }
                    if (i15 != 0) {
                        previewViewportState3 = null;
                    } else {
                        previewViewportState3 = previewViewportState;
                    }
                    boolean z13 = z6;
                    z9 = z4;
                    z10 = z5;
                    mutableState4 = mutableState3;
                    z8 = z13;
                    previewViewportState = previewViewportState3;
                    if (i18 != 0) {
                        function3 = null;
                    } else {
                        function3 = function1;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(378915400, i22, i20, "com.example.xie.workbench.PreviewCoordinateControl (PreviewCoordinates.kt:74)");
                }
                final PreviewCoordinates previewCoordinatesFromSettings2 = PreviewCoordinates.INSTANCE.fromSettings(state.getValues(), state.getToggles());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -934503087, "CC(remember):PreviewCoordinates.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Paint(1);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                final Paint paint2 = (Paint) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                final Painter painterPainterResource2 = PainterResources_androidKt.painterResource(Glyph.PEN_TIP.getResource(), composerStartRestartGroup, 6);
                ProvidableCompositionLocal<Density> localDensity2 = CompositionLocalsKt.getLocalDensity();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume2 = composerStartRestartGroup.consume(localDensity2);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                final Density density2 = (Density) objConsume2;
                Modifier modifierFillMaxSize$default2 = SizeKt.fillMaxSize$default(companion, 0.0f, 1, null);
                if (z9) {
                    companionTestTag = TestTagKt.testTag(Modifier.INSTANCE, "preview_coordinate_surface");
                } else {
                    companionTestTag = Modifier.INSTANCE;
                }
                Modifier modifierThen2 = modifierFillMaxSize$default2.then(companionTestTag);
                final MutableState mutableState6 = mutableState4;
                final PenPoint penPoint5 = penPoint2;
                final long j4 = j;
                Modifier modifier5 = companion;
                Function3 function5 = new Function3() { // from class: com.example.xie.workbench.PreviewCoordinatesKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return PreviewCoordinatesKt.PreviewCoordinateControl_Ih1dARg$lambda$26(density2, previewCoordinatesFromSettings2, state, penPoint5, mutableState6, z10, paint2, z8, painterPainterResource2, z9, function3, f, f2, previewViewportState, j4, (BoxWithConstraintsScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                };
                composer2 = composerStartRestartGroup;
                BoxWithConstraintsKt.BoxWithConstraints(modifierThen2, null, false, ComposableLambdaKt.rememberComposableLambda(1080283058, true, function5, composer2, 54), composer2, 3072, 6);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                mutableState2 = mutableState6;
                z5 = z10;
                z4 = z9;
                function2 = function3;
                previewViewportState2 = previewViewportState;
                j2 = j4;
                penPoint3 = penPoint5;
                modifier3 = modifier5;
            } else {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                mutableState2 = mutableState;
                previewViewportState2 = previewViewportState;
                function2 = function1;
                z8 = z6;
                modifier3 = modifier2;
                penPoint3 = penPoint2;
                j2 = j;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.PreviewCoordinatesKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return PreviewCoordinatesKt.PreviewCoordinateControl_Ih1dARg$lambda$27(state, f, f2, modifier3, penPoint3, z4, z5, z8, mutableState2, j2, previewViewportState2, function2, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 3072;
        modifier2 = modifier;
        i5 = i3 & 16;
        if (i5 != 0) {
            if ((i & 24576) == 0) {
                penPoint2 = penPoint;
                if (composerStartRestartGroup.changed(penPoint2)) {
                    i6 = 16384;
                } else {
                    i6 = 8192;
                }
                i4 |= i6;
            }
            i7 = i3 & 32;
            if (i7 != 0) {
                i4 |= ProfileVerifier.CompilationStatus.f218xf2722a21;
                z4 = z;
            } else {
                z4 = z;
                if ((i & ProfileVerifier.CompilationStatus.f218xf2722a21) == 0) {
                    if (composerStartRestartGroup.changed(z4)) {
                        i8 = 131072;
                    } else {
                        i8 = 65536;
                    }
                    i4 |= i8;
                }
            }
            i9 = i3 & 64;
            if (i9 != 0) {
                i4 |= 1572864;
                z5 = z2;
            } else {
                z5 = z2;
                if ((i & 1572864) == 0) {
                    if (composerStartRestartGroup.changed(z5)) {
                        i10 = 1048576;
                    } else {
                        i10 = 524288;
                    }
                    i4 |= i10;
                }
            }
            i11 = i3 & 128;
            if (i11 != 0) {
                i4 |= 12582912;
                z6 = z3;
            } else {
                z6 = z3;
                if ((i & 12582912) == 0) {
                    if (composerStartRestartGroup.changed(z6)) {
                        i12 = 8388608;
                    } else {
                        i12 = 4194304;
                    }
                    i4 |= i12;
                }
            }
            i13 = i3 & 256;
            if (i13 != 0) {
                i4 |= 100663296;
            } else if ((i & 100663296) == 0) {
                if (composerStartRestartGroup.changed(mutableState)) {
                    i14 = AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
                } else {
                    i14 = FileWorkbenchStore.MAX_BYTES;
                }
                i4 |= i14;
            }
            if ((i & 805306368) != 0) {
                i4 |= ((i3 & 512) == 0 || !composerStartRestartGroup.changed(j)) ? 268435456 : 536870912;
            }
            i15 = i3 & 1024;
            if (i15 != 0) {
                i16 = i2 | 6;
            } else if ((i2 & 6) == 0) {
                if (composerStartRestartGroup.changed(previewViewportState)) {
                    i17 = 4;
                } else {
                    i17 = 2;
                }
                i16 = i2 | i17;
            } else {
                i16 = i2;
            }
            i18 = i3 & 2048;
            if (i18 != 0) {
                i16 |= 48;
            } else if ((i2 & 48) != 0) {
                if (composerStartRestartGroup.changedInstance(function1)) {
                    i19 = 32;
                } else {
                    i19 = 16;
                }
                i16 |= i19;
            }
            i20 = i16;
            i21 = i4;
            if ((i4 & 306783379) == 306783378) {
                z7 = true;
            } else {
                z7 = true;
            }
            if (composerStartRestartGroup.shouldExecute(z7, i21 & 1)) {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i23 != 0) {
                        companion = Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i5 != 0) {
                        penPoint2 = null;
                    }
                    if (i7 != 0) {
                        z4 = true;
                    }
                    if (i9 != 0) {
                        z5 = true;
                    }
                    if (i11 != 0) {
                        z6 = true;
                    }
                    if (i13 != 0) {
                        mutableState3 = null;
                    } else {
                        mutableState3 = mutableState;
                    }
                    if ((i3 & 512) != 0) {
                        j = DpSize.INSTANCE.m8257getZeroMYxV2XQ();
                        i22 = i21 & (-1879048193);
                    } else {
                        j = j;
                        i22 = i21;
                    }
                    if (i15 != 0) {
                        previewViewportState3 = null;
                    } else {
                        previewViewportState3 = previewViewportState;
                    }
                    boolean z14 = z6;
                    z9 = z4;
                    z10 = z5;
                    mutableState4 = mutableState3;
                    z8 = z14;
                    previewViewportState = previewViewportState3;
                    if (i18 != 0) {
                        function3 = null;
                    } else {
                        function3 = function1;
                    }
                } else {
                    if (i23 != 0) {
                        companion = Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i5 != 0) {
                        penPoint2 = null;
                    }
                    if (i7 != 0) {
                        z4 = true;
                    }
                    if (i9 != 0) {
                        z5 = true;
                    }
                    if (i11 != 0) {
                        z6 = true;
                    }
                    if (i13 != 0) {
                        mutableState3 = null;
                    } else {
                        mutableState3 = mutableState;
                    }
                    if ((i3 & 512) != 0) {
                        j = DpSize.INSTANCE.m8257getZeroMYxV2XQ();
                        i22 = i21 & (-1879048193);
                    } else {
                        j = j;
                        i22 = i21;
                    }
                    if (i15 != 0) {
                        previewViewportState3 = null;
                    } else {
                        previewViewportState3 = previewViewportState;
                    }
                    boolean z15 = z6;
                    z9 = z4;
                    z10 = z5;
                    mutableState4 = mutableState3;
                    z8 = z15;
                    previewViewportState = previewViewportState3;
                    if (i18 != 0) {
                        function3 = null;
                    } else {
                        function3 = function1;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(378915400, i22, i20, "com.example.xie.workbench.PreviewCoordinateControl (PreviewCoordinates.kt:74)");
                }
                final PreviewCoordinates previewCoordinatesFromSettings3 = PreviewCoordinates.INSTANCE.fromSettings(state.getValues(), state.getToggles());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -934503087, "CC(remember):PreviewCoordinates.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Paint(1);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                final Paint paint3 = (Paint) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                final Painter painterPainterResource3 = PainterResources_androidKt.painterResource(Glyph.PEN_TIP.getResource(), composerStartRestartGroup, 6);
                ProvidableCompositionLocal<Density> localDensity3 = CompositionLocalsKt.getLocalDensity();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume3 = composerStartRestartGroup.consume(localDensity3);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                final Density density3 = (Density) objConsume3;
                Modifier modifierFillMaxSize$default3 = SizeKt.fillMaxSize$default(companion, 0.0f, 1, null);
                if (z9) {
                    companionTestTag = TestTagKt.testTag(Modifier.INSTANCE, "preview_coordinate_surface");
                } else {
                    companionTestTag = Modifier.INSTANCE;
                }
                Modifier modifierThen3 = modifierFillMaxSize$default3.then(companionTestTag);
                final MutableState mutableState7 = mutableState4;
                final PenPoint penPoint6 = penPoint2;
                final long j5 = j;
                Modifier modifier6 = companion;
                Function3 function6 = new Function3() { // from class: com.example.xie.workbench.PreviewCoordinatesKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return PreviewCoordinatesKt.PreviewCoordinateControl_Ih1dARg$lambda$26(density3, previewCoordinatesFromSettings3, state, penPoint6, mutableState7, z10, paint3, z8, painterPainterResource3, z9, function3, f, f2, previewViewportState, j5, (BoxWithConstraintsScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                };
                composer2 = composerStartRestartGroup;
                BoxWithConstraintsKt.BoxWithConstraints(modifierThen3, null, false, ComposableLambdaKt.rememberComposableLambda(1080283058, true, function6, composer2, 54), composer2, 3072, 6);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                mutableState2 = mutableState7;
                z5 = z10;
                z4 = z9;
                function2 = function3;
                previewViewportState2 = previewViewportState;
                j2 = j5;
                penPoint3 = penPoint6;
                modifier3 = modifier6;
            } else {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                mutableState2 = mutableState;
                previewViewportState2 = previewViewportState;
                function2 = function1;
                z8 = z6;
                modifier3 = modifier2;
                penPoint3 = penPoint2;
                j2 = j;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.PreviewCoordinatesKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return PreviewCoordinatesKt.PreviewCoordinateControl_Ih1dARg$lambda$27(state, f, f2, modifier3, penPoint3, z4, z5, z8, mutableState2, j2, previewViewportState2, function2, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 24576;
        penPoint2 = penPoint;
        i7 = i3 & 32;
        if (i7 != 0) {
            i4 |= ProfileVerifier.CompilationStatus.f218xf2722a21;
            z4 = z;
        } else {
            z4 = z;
            if ((i & ProfileVerifier.CompilationStatus.f218xf2722a21) == 0) {
                if (composerStartRestartGroup.changed(z4)) {
                    i8 = 131072;
                } else {
                    i8 = 65536;
                }
                i4 |= i8;
            }
        }
        i9 = i3 & 64;
        if (i9 != 0) {
            i4 |= 1572864;
            z5 = z2;
        } else {
            z5 = z2;
            if ((i & 1572864) == 0) {
                if (composerStartRestartGroup.changed(z5)) {
                    i10 = 1048576;
                } else {
                    i10 = 524288;
                }
                i4 |= i10;
            }
        }
        i11 = i3 & 128;
        if (i11 != 0) {
            i4 |= 12582912;
            z6 = z3;
        } else {
            z6 = z3;
            if ((i & 12582912) == 0) {
                if (composerStartRestartGroup.changed(z6)) {
                    i12 = 8388608;
                } else {
                    i12 = 4194304;
                }
                i4 |= i12;
            }
        }
        i13 = i3 & 256;
        if (i13 != 0) {
            i4 |= 100663296;
        } else if ((i & 100663296) == 0) {
            if (composerStartRestartGroup.changed(mutableState)) {
                i14 = AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
            } else {
                i14 = FileWorkbenchStore.MAX_BYTES;
            }
            i4 |= i14;
        }
        if ((i & 805306368) != 0) {
            i4 |= ((i3 & 512) == 0 || !composerStartRestartGroup.changed(j)) ? 268435456 : 536870912;
        }
        i15 = i3 & 1024;
        if (i15 != 0) {
            i16 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            if (composerStartRestartGroup.changed(previewViewportState)) {
                i17 = 4;
            } else {
                i17 = 2;
            }
            i16 = i2 | i17;
        } else {
            i16 = i2;
        }
        i18 = i3 & 2048;
        if (i18 != 0) {
            i16 |= 48;
        } else if ((i2 & 48) != 0) {
            if (composerStartRestartGroup.changedInstance(function1)) {
                i19 = 32;
            } else {
                i19 = 16;
            }
            i16 |= i19;
        }
        i20 = i16;
        i21 = i4;
        if ((i4 & 306783379) == 306783378) {
            z7 = true;
        } else {
            z7 = true;
        }
        if (composerStartRestartGroup.shouldExecute(z7, i21 & 1)) {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) != 0) {
                if (i23 != 0) {
                    companion = Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if (i5 != 0) {
                    penPoint2 = null;
                }
                if (i7 != 0) {
                    z4 = true;
                }
                if (i9 != 0) {
                    z5 = true;
                }
                if (i11 != 0) {
                    z6 = true;
                }
                if (i13 != 0) {
                    mutableState3 = null;
                } else {
                    mutableState3 = mutableState;
                }
                if ((i3 & 512) != 0) {
                    j = DpSize.INSTANCE.m8257getZeroMYxV2XQ();
                    i22 = i21 & (-1879048193);
                } else {
                    j = j;
                    i22 = i21;
                }
                if (i15 != 0) {
                    previewViewportState3 = null;
                } else {
                    previewViewportState3 = previewViewportState;
                }
                boolean z16 = z6;
                z9 = z4;
                z10 = z5;
                mutableState4 = mutableState3;
                z8 = z16;
                previewViewportState = previewViewportState3;
                if (i18 != 0) {
                    function3 = null;
                } else {
                    function3 = function1;
                }
            } else {
                if (i23 != 0) {
                    companion = Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if (i5 != 0) {
                    penPoint2 = null;
                }
                if (i7 != 0) {
                    z4 = true;
                }
                if (i9 != 0) {
                    z5 = true;
                }
                if (i11 != 0) {
                    z6 = true;
                }
                if (i13 != 0) {
                    mutableState3 = null;
                } else {
                    mutableState3 = mutableState;
                }
                if ((i3 & 512) != 0) {
                    j = DpSize.INSTANCE.m8257getZeroMYxV2XQ();
                    i22 = i21 & (-1879048193);
                } else {
                    j = j;
                    i22 = i21;
                }
                if (i15 != 0) {
                    previewViewportState3 = null;
                } else {
                    previewViewportState3 = previewViewportState;
                }
                boolean z17 = z6;
                z9 = z4;
                z10 = z5;
                mutableState4 = mutableState3;
                z8 = z17;
                previewViewportState = previewViewportState3;
                if (i18 != 0) {
                    function3 = null;
                } else {
                    function3 = function1;
                }
            }
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(378915400, i22, i20, "com.example.xie.workbench.PreviewCoordinateControl (PreviewCoordinates.kt:74)");
            }
            final PreviewCoordinates previewCoordinatesFromSettings4 = PreviewCoordinates.INSTANCE.fromSettings(state.getValues(), state.getToggles());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -934503087, "CC(remember):PreviewCoordinates.kt#9igjgp");
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Paint(1);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final Paint paint4 = (Paint) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final Painter painterPainterResource4 = PainterResources_androidKt.painterResource(Glyph.PEN_TIP.getResource(), composerStartRestartGroup, 6);
            ProvidableCompositionLocal<Density> localDensity4 = CompositionLocalsKt.getLocalDensity();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume4 = composerStartRestartGroup.consume(localDensity4);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final Density density4 = (Density) objConsume4;
            Modifier modifierFillMaxSize$default4 = SizeKt.fillMaxSize$default(companion, 0.0f, 1, null);
            if (z9) {
                companionTestTag = TestTagKt.testTag(Modifier.INSTANCE, "preview_coordinate_surface");
            } else {
                companionTestTag = Modifier.INSTANCE;
            }
            Modifier modifierThen4 = modifierFillMaxSize$default4.then(companionTestTag);
            final MutableState mutableState8 = mutableState4;
            final PenPoint penPoint7 = penPoint2;
            final long j6 = j;
            Modifier modifier7 = companion;
            Function3 function7 = new Function3() { // from class: com.example.xie.workbench.PreviewCoordinatesKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return PreviewCoordinatesKt.PreviewCoordinateControl_Ih1dARg$lambda$26(density4, previewCoordinatesFromSettings4, state, penPoint7, mutableState8, z10, paint4, z8, painterPainterResource4, z9, function3, f, f2, previewViewportState, j6, (BoxWithConstraintsScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            };
            composer2 = composerStartRestartGroup;
            BoxWithConstraintsKt.BoxWithConstraints(modifierThen4, null, false, ComposableLambdaKt.rememberComposableLambda(1080283058, true, function7, composer2, 54), composer2, 3072, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            mutableState2 = mutableState8;
            z5 = z10;
            z4 = z9;
            function2 = function3;
            previewViewportState2 = previewViewportState;
            j2 = j6;
            penPoint3 = penPoint7;
            modifier3 = modifier7;
        } else {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
            mutableState2 = mutableState;
            previewViewportState2 = previewViewportState;
            function2 = function1;
            z8 = z6;
            modifier3 = modifier2;
            penPoint3 = penPoint2;
            j2 = j;
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.PreviewCoordinatesKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PreviewCoordinatesKt.PreviewCoordinateControl_Ih1dARg$lambda$27(state, f, f2, modifier3, penPoint3, z4, z5, z8, mutableState2, j2, previewViewportState2, function2, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit PreviewCoordinateControl_Ih1dARg$lambda$26(final Density density, final PreviewCoordinates previewCoordinates, final WorkbenchState workbenchState, PenPoint penPoint, MutableState mutableState, final boolean z, final Paint paint, final boolean z2, final Painter painter, boolean z3, Function1 function1, float f, float f2, PreviewViewportState previewViewportState, long j, BoxWithConstraintsScope BoxWithConstraints, Composer composer, int i) {
        int i2;
        long j2;
        char c;
        long jM5137getZeroF1C5BW0;
        FondantWorkspace fondant;
        MutableState mutableState2;
        long jM5126plusMKHz9U;
        Modifier.Companion companionSemantics$default;
        final MutableState mutableState3;
        Modifier.Companion companionGraphicsLayer;
        final Function1 function2;
        Modifier modifierPointerInput;
        Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
        ComposerKt.sourceInformation(composer, "C105@5756L7,108@6002L429,106@5772L659:PreviewCoordinates.kt#o00eoc");
        if ((i & 6) == 0) {
            i2 = i | (composer.changed(BoxWithConstraints) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (composer.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1080283058, i2, -1, "com.example.xie.workbench.PreviewCoordinateControl.<anonymous> (PreviewCoordinates.kt:80)");
            }
            final PreviewPaperLayout previewPaperLayout = PreviewRulersKt.previewPaperLayout(density.mo1034toPx0680j_4(BoxWithConstraints.mo1343getMaxWidthD9Ej5fM()), density.mo1034toPx0680j_4(BoxWithConstraints.mo1342getMaxHeightD9Ej5fM()), f, f2, density.getDensity(), density.getFontScale(), true, true);
            long jPreviewCoordinateOrigin = previewCoordinateOrigin(previewPaperLayout, previewCoordinates);
            Object value = MapsKt.getValue(workbenchState.getDrafts(), CreationMode.FONDANT);
            if (workbenchState.currentMode() != CreationMode.FONDANT || !workbenchState.getFondantEnabled()) {
                value = null;
            }
            EditorDraft editorDraft = (EditorDraft) value;
            if (penPoint != null) {
                float left = previewPaperLayout.getLeft() + (penPoint.getX() * previewPaperLayout.getScale());
                float top = previewPaperLayout.getTop() + (penPoint.getY() * previewPaperLayout.getScale());
                int iFloatToRawIntBits = Float.floatToRawIntBits(left);
                j2 = BodyPartID.bodyIdMax;
                jPreviewCoordinateOrigin = Offset.m5113constructorimpl((((long) Float.floatToRawIntBits(top)) & BodyPartID.bodyIdMax) | (((long) iFloatToRawIntBits) << 32));
            } else {
                j2 = BodyPartID.bodyIdMax;
                if (editorDraft != null) {
                    jPreviewCoordinateOrigin = Offset.m5113constructorimpl((((long) Float.floatToRawIntBits(previewPaperLayout.getTop())) & BodyPartID.bodyIdMax) | (((long) Float.floatToRawIntBits(previewPaperLayout.getLeft())) << 32));
                }
            }
            if (penPoint != null) {
                jM5137getZeroF1C5BW0 = Offset.INSTANCE.m5137getZeroF1C5BW0();
                c = ' ';
            } else if (editorDraft == null || (fondant = editorDraft.getFondant()) == null) {
                c = ' ';
                jM5137getZeroF1C5BW0 = Offset.INSTANCE.m5137getZeroF1C5BW0();
            } else {
                c = ' ';
                jM5137getZeroF1C5BW0 = Offset.m5113constructorimpl((((long) Float.floatToRawIntBits(fondant.getOriginX() * previewPaperLayout.getScale())) << 32) | (((long) Float.floatToRawIntBits(fondant.getOriginY() * previewPaperLayout.getScale())) & j2));
            }
            if (mutableState == null) {
                composer.startReplaceGroup(523453483);
                ComposerKt.sourceInformation(composer, "89@4711L37");
                ComposerKt.sourceInformationMarkerStart(composer, -1230040393, "CC(remember):PreviewCoordinates.kt#9igjgp");
                Object objRememberedValue = composer.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Offset.m5110boximpl(Offset.INSTANCE.m5137getZeroF1C5BW0()), null, 2, null);
                    composer.updateRememberedValue(objRememberedValue);
                }
                mutableState2 = (MutableState) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-1230040765);
                composer.endReplaceGroup();
                mutableState2 = mutableState;
            }
            final long jM5126plusMKHz9U2 = Offset.m5126plusMKHz9U(jPreviewCoordinateOrigin, jM5137getZeroF1C5BW0);
            if (editorDraft == null) {
                jM5126plusMKHz9U = Offset.m5126plusMKHz9U(jM5126plusMKHz9U2, Offset.m5113constructorimpl((((long) Float.floatToRawIntBits(-density.mo1034toPx0680j_4(C1364Dp.m8149constructorimpl(10.0f)))) & j2) | (((long) Float.floatToRawIntBits(density.mo1034toPx0680j_4(C1364Dp.m8149constructorimpl(10.0f)))) << c)));
            } else {
                jM5126plusMKHz9U = jM5126plusMKHz9U2;
            }
            long jM5113constructorimpl = Offset.m5113constructorimpl((((long) Float.floatToRawIntBits(density.mo1034toPx0680j_4(BoxWithConstraints.mo1343getMaxWidthD9Ej5fM()) / 2.0f)) << c) | (((long) Float.floatToRawIntBits(density.mo1034toPx0680j_4(BoxWithConstraints.mo1342getMaxHeightD9Ej5fM()) / 2.0f)) & j2));
            float zoom = previewViewportState != null ? previewViewportState.getZoom() : 1.0f;
            long jM5126plusMKHz9U3 = Offset.m5126plusMKHz9U(Offset.m5126plusMKHz9U(jM5113constructorimpl, Offset.m5128timestuRUvjQ(Offset.m5125minusMKHz9U(jM5126plusMKHz9U, jM5113constructorimpl), zoom)), previewViewportState != null ? previewViewportState.m8621getPanF1C5BW0() : Offset.INSTANCE.m5137getZeroF1C5BW0());
            float fMo1034toPx0680j_4 = density.mo1034toPx0680j_4(C1364Dp.m8149constructorimpl(24.0f)) * zoom;
            boolean z4 = !DpSize.m8244equalsimpl0(j, DpSize.INSTANCE.m8257getZeroMYxV2XQ()) && editorDraft == null && Float.intBitsToFloat((int) (jM5126plusMKHz9U3 >> c)) + fMo1034toPx0680j_4 > density.mo1034toPx0680j_4(BoxWithConstraints.mo1343getMaxWidthD9Ej5fM()) - density.mo1034toPx0680j_4(DpSize.m8247getWidthD9Ej5fM(j)) && Float.intBitsToFloat((int) (jM5126plusMKHz9U3 & j2)) + fMo1034toPx0680j_4 > density.mo1034toPx0680j_4(BoxWithConstraints.mo1342getMaxHeightD9Ej5fM()) - density.mo1034toPx0680j_4(DpSize.m8245getHeightD9Ej5fM(j));
            long jM8171DpSizeYgX7TsA = z4 ? DpKt.m8171DpSizeYgX7TsA(C1364Dp.m8149constructorimpl(24.0f), C1364Dp.m8149constructorimpl(12.0f)) : DpKt.m8171DpSizeYgX7TsA(C1364Dp.m8149constructorimpl(48.0f), C1364Dp.m8149constructorimpl(48.0f));
            ProvidableCompositionLocal<ViewConfiguration> localViewConfiguration = CompositionLocalsKt.getLocalViewConfiguration();
            final long j3 = jM8171DpSizeYgX7TsA;
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composer.consume(localViewConfiguration);
            ComposerKt.sourceInformationMarkerEnd(composer);
            final ViewConfiguration viewConfiguration = (ViewConfiguration) objConsume;
            boolean z5 = z4;
            Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            if (z) {
                composer.startReplaceGroup(-1230003723);
                ComposerKt.sourceInformation(composer, "106@5864L121");
                Modifier modifierTestTag = TestTagKt.testTag(Modifier.INSTANCE, "preview_axes");
                ComposerKt.sourceInformationMarkerStart(composer, -1230003413, "CC(remember):PreviewCoordinates.kt#9igjgp");
                boolean zChanged = composer.changed(previewCoordinates);
                Object objRememberedValue2 = composer.rememberedValue();
                if (zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function1() { // from class: com.example.xie.workbench.PreviewCoordinatesKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return PreviewCoordinatesKt.PreviewCoordinateControl_Ih1dARg$lambda$26$lambda$10$lambda$9(previewCoordinates, (SemanticsPropertyReceiver) obj);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                companionSemantics$default = SemanticsModifierKt.semantics$default(modifierTestTag, false, (Function1) objRememberedValue2, 1, null);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-1229999462);
                composer.endReplaceGroup();
                companionSemantics$default = Modifier.INSTANCE;
            }
            Modifier modifierThen = modifierFillMaxSize$default.then(companionSemantics$default);
            ComposerKt.sourceInformationMarkerStart(composer, -1229998689, "CC(remember):PreviewCoordinates.kt#9igjgp");
            boolean zChanged2 = composer.changed(jM5126plusMKHz9U2) | composer.changed(mutableState2) | composer.changed(z) | composer.changed(previewCoordinates) | composer.changedInstance(paint) | composer.changed(z2) | composer.changedInstance(painter);
            Object objRememberedValue3 = composer.rememberedValue();
            if (zChanged2 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                mutableState3 = mutableState2;
                Object obj = new Function1() { // from class: com.example.xie.workbench.PreviewCoordinatesKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return PreviewCoordinatesKt.PreviewCoordinateControl_Ih1dARg$lambda$26$lambda$14$lambda$13(jM5126plusMKHz9U2, z, previewCoordinates, paint, z2, mutableState3, painter, (DrawScope) obj2);
                    }
                };
                composer.updateRememberedValue(obj);
                objRememberedValue3 = obj;
            } else {
                mutableState3 = mutableState2;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            CanvasKt.Canvas(modifierThen, (Function1) objRememberedValue3, composer, 0);
            if (z3) {
                composer.startReplaceGroup(-1229979805);
                ComposerKt.sourceInformation(composer, "117@6530L157,120@6836L59,153@9312L254,117@6510L3057");
                Modifier.Companion companion = Modifier.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer, -1229982065, r2);
                boolean zChanged3 = composer.changed(density) | composer.changed(jM5126plusMKHz9U) | composer.changed(j3);
                Object objRememberedValue4 = composer.rememberedValue();
                if (zChanged3 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    final long j4 = jM5126plusMKHz9U;
                    objRememberedValue4 = new Function1() { // from class: com.example.xie.workbench.PreviewCoordinatesKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return PreviewCoordinatesKt.PreviewCoordinateControl_Ih1dARg$lambda$26$lambda$17$lambda$16(density, j4, j3, (Density) obj2);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue4);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                Modifier modifierM1494size6HolHcs = SizeKt.m1494size6HolHcs(OffsetKt.offset(companion, (Function1) objRememberedValue4), j3);
                if (z5) {
                    composer.startReplaceGroup(-1229975217);
                    ComposerKt.sourceInformation(composer, "119@6761L16");
                    Modifier.Companion companion2 = Modifier.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer, -1229974814, "CC(remember):PreviewCoordinates.kt#9igjgp");
                    Object objRememberedValue5 = composer.rememberedValue();
                    if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue5 = new Function1() { // from class: com.example.xie.workbench.PreviewCoordinatesKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return PreviewCoordinatesKt.PreviewCoordinateControl_Ih1dARg$lambda$26$lambda$19$lambda$18((GraphicsLayerScope) obj2);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue5);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    companionGraphicsLayer = GraphicsLayerModifierKt.graphicsLayer(companion2, (Function1) objRememberedValue5);
                    composer.endReplaceGroup();
                } else {
                    composer.startReplaceGroup(-1229974150);
                    composer.endReplaceGroup();
                    companionGraphicsLayer = Modifier.INSTANCE;
                }
                Modifier modifierNoteDemoTarget = NoteDemoControlsKt.noteDemoTarget(TestTagKt.testTag(modifierM1494size6HolHcs.then(companionGraphicsLayer), "preview_coordinates"), editorDraft == null ? "教案笔尖起点" : "翻糖笔尖起点", composer, 0);
                if (function1 != null) {
                    composer.startReplaceGroup(-1229968839);
                    ComposerKt.sourceInformation(composer, "121@6958L28,121@6947L39");
                    Modifier.Companion companion3 = Modifier.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer, -1229968498, r2);
                    function2 = function1;
                    boolean zChanged4 = composer.changed(function2) | composer.changed(previewPaperLayout);
                    Object objRememberedValue6 = composer.rememberedValue();
                    if (zChanged4 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue6 = new Function0() { // from class: com.example.xie.workbench.PreviewCoordinatesKt$$ExternalSyntheticLambda6
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return PreviewCoordinatesKt.PreviewCoordinateControl_Ih1dARg$lambda$26$lambda$21$lambda$20(function2, previewPaperLayout);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue6);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    modifierPointerInput = LessonTextBoxHandlesKt.lessonDrag(companion3, null, (Function0) objRememberedValue6, composer, 6, 1);
                    composer.endReplaceGroup();
                } else {
                    function2 = function1;
                    if (editorDraft == null) {
                        composer.startReplaceGroup(-1229966175);
                        ComposerKt.sourceInformation(composer, "122@7048L29");
                        Modifier.Companion companion4 = Modifier.INSTANCE;
                        Unit unit = Unit.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer, -1229965617, r2);
                        Object objRememberedValue7 = composer.rememberedValue();
                        if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue7 = (PointerInputEventHandler) PreviewCoordinatesKt$PreviewCoordinateControl$1$6$1.INSTANCE;
                            composer.updateRememberedValue(objRememberedValue7);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer);
                        modifierPointerInput = SuspendingPointerInputFilterKt.pointerInput(companion4, unit, (PointerInputEventHandler) objRememberedValue7);
                        composer.endReplaceGroup();
                    } else {
                        composer.startReplaceGroup(-1229961671);
                        ComposerKt.sourceInformation(composer, "123@7178L2109");
                        Modifier.Companion companion5 = Modifier.INSTANCE;
                        Object[] objArr = {Float.valueOf(editorDraft.getFondant().getOriginX()), Float.valueOf(editorDraft.getFondant().getOriginY()), Float.valueOf(previewPaperLayout.getScale())};
                        ComposerKt.sourceInformationMarkerStart(composer, -1229959377, r2);
                        boolean zChangedInstance = composer.changedInstance(workbenchState) | composer.changedInstance(viewConfiguration) | composer.changed(mutableState3) | composer.changed(previewPaperLayout);
                        Object objRememberedValue8 = composer.rememberedValue();
                        if (zChangedInstance || objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue8 = (PointerInputEventHandler) new PointerInputEventHandler() { // from class: com.example.xie.workbench.PreviewCoordinatesKt$PreviewCoordinateControl$1$7$1

                                /* JADX INFO: renamed from: com.example.xie.workbench.PreviewCoordinatesKt$PreviewCoordinateControl$1$7$1$1 */
                                /* JADX INFO: compiled from: PreviewCoordinates.kt */
                                @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
                                @DebugMetadata(m454c = "com.example.xie.workbench.PreviewCoordinatesKt$PreviewCoordinateControl$1$7$1$1", m455f = "PreviewCoordinates.kt", m456i = {0, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2}, m457l = {126, Imgproc.COLOR_BGR2YUV_YV12, 140}, m458m = "invokeSuspend", m459n = {"$this$awaitEachGesture", "$this$awaitEachGesture", "down", "gestureViewport", "initialZoom", "initialPan", "movement", "moved", "cancelled", "$this$awaitEachGesture", "down", "gestureViewport", NotificationCompat.CATEGORY_EVENT, "change", "initialZoom", "initialPan", "movement", "moved", "cancelled"}, m460s = {"L$0", "L$0", "L$1", "L$2", "F$0", "J$0", "J$1", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "F$0", "J$0", "J$1", "I$0", "I$1"})
                                static final class C19161 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object> {
                                    final /* synthetic */ MutableState<Offset> $drag$delegate;
                                    final /* synthetic */ PreviewPaperLayout $layout;
                                    final /* synthetic */ WorkbenchState $state;
                                    final /* synthetic */ ViewConfiguration $viewConfiguration;
                                    float F$0;
                                    int I$0;
                                    int I$1;
                                    long J$0;
                                    long J$1;
                                    private /* synthetic */ Object L$0;
                                    Object L$1;
                                    Object L$2;
                                    Object L$3;
                                    Object L$4;
                                    int label;

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    C19161(WorkbenchState workbenchState, ViewConfiguration viewConfiguration, PreviewPaperLayout previewPaperLayout, MutableState<Offset> mutableState, Continuation<? super C19161> continuation) {
                                        super(2, continuation);
                                        this.$state = workbenchState;
                                        this.$viewConfiguration = viewConfiguration;
                                        this.$layout = previewPaperLayout;
                                        this.$drag$delegate = mutableState;
                                    }

                                    static final FondantWorkspace invokeSuspend$lambda$4(FondantWorkspace fondantWorkspace, FondantWorkspace fondantWorkspace2) {
                                        return fondantWorkspace;
                                    }

                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                                        C19161 c19161 = new C19161(this.$state, this.$viewConfiguration, this.$layout, this.$drag$delegate, continuation);
                                        c19161.L$0 = obj;
                                        return c19161;
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(AwaitPointerEventScope awaitPointerEventScope, Continuation<? super Unit> continuation) {
                                        return ((C19161) create(awaitPointerEventScope, continuation)).invokeSuspend(Unit.INSTANCE);
                                    }

                                    /* JADX WARN: Code duplicated, block: B:38:0x0120  */
                                    /* JADX WARN: Code duplicated, block: B:41:0x013c A[LOOP:0: B:36:0x011a->B:41:0x013c, LOOP_END] */
                                    /* JADX WARN: Code duplicated, block: B:92:0x0148 A[EDGE_INSN: B:92:0x0148->B:43:0x0148 BREAK  A[LOOP:0: B:36:0x011a->B:41:0x013c], SYNTHETIC] */
                                    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:55:0x01a3 -> B:56:0x01a9). Please report as a decompilation issue!!! */
                                    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                                        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
                                        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                                        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                                        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                                        */
                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final java.lang.Object invokeSuspend(java.lang.Object r48) {
                                        /*
                                            Method dump skipped, instruction units count: 722
                                            To view this dump add '--comments-level debug' option
                                        */
                                        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.PreviewCoordinatesKt$PreviewCoordinateControl$1$7$1.C19161.invokeSuspend(java.lang.Object):java.lang.Object");
                                    }
                                }

                                @Override // androidx.compose.p000ui.input.pointer.PointerInputEventHandler
                                public final Object invoke(PointerInputScope pointerInputScope, Continuation<? super Unit> continuation) {
                                    Object objAwaitEachGesture = ForEachGestureKt.awaitEachGesture(pointerInputScope, new C19161(workbenchState, viewConfiguration, previewPaperLayout, mutableState3, null), continuation);
                                    return objAwaitEachGesture == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAwaitEachGesture : Unit.INSTANCE;
                                }
                            };
                            composer.updateRememberedValue(objRememberedValue8);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer);
                        modifierPointerInput = SuspendingPointerInputFilterKt.pointerInput((Modifier) companion5, objArr, (PointerInputEventHandler) objRememberedValue8);
                        composer.endReplaceGroup();
                    }
                }
                Modifier modifierThen2 = modifierNoteDemoTarget.then(modifierPointerInput);
                ComposerKt.sourceInformationMarkerStart(composer, -1229892944, r2);
                boolean zChanged5 = composer.changed(function2) | composer.changed(previewCoordinates);
                Object objRememberedValue9 = composer.rememberedValue();
                if (zChanged5 || objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue9 = new Function1() { // from class: com.example.xie.workbench.PreviewCoordinatesKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return PreviewCoordinatesKt.PreviewCoordinateControl_Ih1dARg$lambda$26$lambda$25$lambda$24(function2, previewCoordinates, (SemanticsPropertyReceiver) obj2);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue9);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                BoxKt.Box(SemanticsModifierKt.semantics$default(modifierThen2, false, (Function1) objRememberedValue9, 1, null), composer, 0);
            } else {
                composer.startReplaceGroup(518778032);
            }
            composer.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long PreviewCoordinateControl_Ih1dARg$lambda$26$lambda$5(MutableState<Offset> mutableState) {
        return mutableState.getValue().m5131unboximpl();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void PreviewCoordinateControl_Ih1dARg$lambda$26$lambda$6(MutableState<Offset> mutableState, long j) {
        mutableState.setValue(Offset.m5110boximpl(j));
    }

    static final Unit PreviewCoordinateControl_Ih1dARg$lambda$26$lambda$10$lambda$9(PreviewCoordinates previewCoordinates, SemanticsPropertyReceiver semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        SemanticsPropertiesKt.setStateDescription(semantics, UiRuntime.INSTANCE.text(previewCoordinates.getDescription()));
        return Unit.INSTANCE;
    }

    static final Unit PreviewCoordinateControl_Ih1dARg$lambda$26$lambda$14$lambda$13(long j, boolean z, PreviewCoordinates previewCoordinates, Paint paint, boolean z2, MutableState mutableState, Painter painter, DrawScope Canvas) {
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        long jM5126plusMKHz9U = Offset.m5126plusMKHz9U(j, PreviewCoordinateControl_Ih1dARg$lambda$26$lambda$5(mutableState));
        if (z) {
            m8616drawPreviewCoordinatesubNVwUQ(Canvas, jM5126plusMKHz9U, previewCoordinates, paint);
        }
        if (z2) {
            float fIntBitsToFloat = Float.intBitsToFloat((int) (jM5126plusMKHz9U >> 32)) - Canvas.mo1034toPx0680j_4(C1364Dp.m8149constructorimpl(2.0f));
            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jM5126plusMKHz9U & BodyPartID.bodyIdMax)) - Canvas.mo1034toPx0680j_4(C1364Dp.m8149constructorimpl(22.0f));
            Canvas.getDrawContext().getTransform().translate(fIntBitsToFloat, fIntBitsToFloat2);
            try {
                float f = Canvas.mo1034toPx0680j_4(C1364Dp.m8149constructorimpl(24.0f));
                float f2 = Canvas.mo1034toPx0680j_4(C1364Dp.m8149constructorimpl(24.0f));
                Painter.m6065drawx_KDEd0$default(painter, Canvas, Size.m5181constructorimpl((((long) Float.floatToRawIntBits(f)) << 32) | (BodyPartID.bodyIdMax & ((long) Float.floatToRawIntBits(f2)))), 0.0f, ColorFilter.Companion.m5407tintxETnrds$default(ColorFilter.INSTANCE, CloudColors.INSTANCE.m8557getInk0d7_KjU(), 0, 2, null), 2, null);
            } finally {
                Canvas.getDrawContext().getTransform().translate(-fIntBitsToFloat, -fIntBitsToFloat2);
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit PreviewCoordinateControl_Ih1dARg$lambda$26$lambda$19$lambda$18(GraphicsLayerScope graphicsLayer) {
        Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
        graphicsLayer.setRotationZ(-45.0f);
        return Unit.INSTANCE;
    }

    static final LessonHandleDrag PreviewCoordinateControl_Ih1dARg$lambda$26$lambda$21$lambda$20(Function1 function1, PreviewPaperLayout previewPaperLayout) {
        return (LessonHandleDrag) function1.invoke(Float.valueOf(previewPaperLayout.getScale()));
    }

    static final Unit PreviewCoordinateControl_Ih1dARg$lambda$26$lambda$25$lambda$24(Function1 function1, PreviewCoordinates previewCoordinates, SemanticsPropertyReceiver semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        if (function1 != null) {
            SemanticsPropertiesKt.setContentDescription(semantics, UiRuntime.INSTANCE.text("拖动书写起点"));
        }
        SemanticsPropertiesKt.setStateDescription(semantics, UiRuntime.INSTANCE.text(previewCoordinates.getDescription()));
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: drawPreviewCoordinates-ubNVwUQ, reason: not valid java name */
    private static final void m8616drawPreviewCoordinatesubNVwUQ(DrawScope drawScope, long j, PreviewCoordinates previewCoordinates, Paint paint) {
        Canvas nativeCanvas = AndroidCanvas_androidKt.getNativeCanvas(drawScope.getDrawContext().getCanvas());
        nativeCanvas.save();
        nativeCanvas.translate(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & BodyPartID.bodyIdMax)));
        nativeCanvas.scale(drawScope.getDensity(), drawScope.getDensity());
        paint.reset();
        paint.setAntiAlias(true);
        drawPreviewCoordinates_ubNVwUQ$axis(paint, nativeCanvas, previewCoordinates.getXAxis(), "X", Color.argb(230, 230, 30, 35));
        drawPreviewCoordinates_ubNVwUQ$axis(paint, nativeCanvas, previewCoordinates.getYAxis(), "Y", Color.argb(235, 30, 80, 230));
        nativeCanvas.restore();
    }

    private static final void drawPreviewCoordinates_ubNVwUQ$axis(Paint paint, Canvas canvas, PreviewAxis previewAxis, String str, int i) {
        float x = previewAxis.getX() * 44.0f;
        float y = previewAxis.getY() * 44.0f;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(1.6f);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setColor(i);
        canvas.drawLine(0.0f, 0.0f, x, y, paint);
        canvas.drawLine(x, y, (x - (previewAxis.getX() * 6.0f)) - (previewAxis.getY() * 3.0f), (y - (previewAxis.getY() * 6.0f)) + (previewAxis.getX() * 3.0f), paint);
        canvas.drawLine(x, y, (x - (previewAxis.getX() * 6.0f)) + (previewAxis.getY() * 3.0f), (y - (previewAxis.getY() * 6.0f)) - (previewAxis.getX() * 3.0f), paint);
        paint.setStyle(Paint.Style.FILL);
        paint.setTextSize(10.0f);
        paint.setTypeface(OpenFonts.INSTANCE.getUiBold());
        paint.setTextAlign(Paint.Align.CENTER);
        canvas.drawText(str, previewAxis.getX() * 52.0f, (previewAxis.getY() * 52.0f) - ((paint.ascent() + paint.descent()) / 2.0f), paint);
    }

    static final IntOffset PreviewCoordinateControl_Ih1dARg$lambda$26$lambda$17$lambda$16(Density density, long j, long j2, Density offset) {
        Intrinsics.checkNotNullParameter(offset, "$this$offset");
        return IntOffset.m8268boximpl(IntOffset.m8271constructorimpl((((long) MathKt.roundToInt(Float.intBitsToFloat((int) (j >> 32)) - (density.mo1034toPx0680j_4(DpSize.m8247getWidthD9Ej5fM(j2)) / 2.0f))) << 32) | (((long) MathKt.roundToInt(Float.intBitsToFloat((int) (j & BodyPartID.bodyIdMax)) - (density.mo1034toPx0680j_4(DpSize.m8245getHeightD9Ej5fM(j2)) / 2.0f))) & BodyPartID.bodyIdMax)));
    }
}
