package com.example.xie.workbench;

import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.foundation.gestures.ForEachGestureKt;
import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.p000ui.Alignment;
import androidx.compose.p000ui.ComposedModifierKt;
import androidx.compose.p000ui.Modifier;
import androidx.compose.p000ui.draw.ClipKt;
import androidx.compose.p000ui.geometry.Offset;
import androidx.compose.p000ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.p000ui.graphics.GraphicsLayerScope;
import androidx.compose.p000ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.p000ui.input.pointer.PointerInputEventHandler;
import androidx.compose.p000ui.input.pointer.PointerInputScope;
import androidx.compose.p000ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.p000ui.layout.MeasurePolicy;
import androidx.compose.p000ui.layout.OnRemeasuredModifierKt;
import androidx.compose.p000ui.node.ComposeUiNode;
import androidx.compose.p000ui.platform.TestTagKt;
import androidx.compose.p000ui.semantics.CustomAccessibilityAction;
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
import com.example.xie.p003ui.theme.CloudColors;
import com.example.xie.workbench.localization.UiRuntime;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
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
import kotlin.ranges.RangesKt;
import kotlin.reflect.KFunction;
import org.bouncycastle.asn1.cmc.BodyPartID;
import org.bouncycastle.pqc.crypto.crystals.kyber.KyberEngine;

/* JADX INFO: compiled from: PreviewViewport.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000<\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u0000\u001as\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\u001e\b\u0002\u0010\r\u001a\u0018\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00040\u000e¢\u0006\u0002\b\u0010¢\u0006\u0002\b\u00112\u001c\u0010\u0012\u001a\u0018\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00040\u000e¢\u0006\u0002\b\u0010¢\u0006\u0002\b\u0011H\u0001¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u001c\u0010\u0015\u001a\u00020\b*\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\fH\u0002¨\u0006\u0016"}, m444d2 = {"previewWheelZoom", "", "delta", "ZoomablePreview", "", "viewport", "Lcom/example/xie/workbench/PreviewViewportState;", "modifier", "Landroidx/compose/ui/Modifier;", "background", "Landroidx/compose/ui/graphics/Color;", "selectionMode", "", "foreground", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/BoxScope;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "content", "ZoomablePreview-FU0evQE", "(Lcom/example/xie/workbench/PreviewViewportState;Landroidx/compose/ui/Modifier;JZLkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "previewGestures", "app"}, m445k = 2, m446mv = {2, 2, 0}, m448xi = 48)
public final class PreviewViewportKt {
    static final Unit ZoomablePreview_FU0evQE$lambda$8(PreviewViewportState previewViewportState, Modifier modifier, long j, boolean z, Function3 function3, Function3 function4, int i, int i2, Composer composer, int i3) {
        m8617ZoomablePreviewFU0evQE(previewViewportState, modifier, j, z, function3, function4, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final float previewWheelZoom(float f) {
        return (float) Math.exp((-RangesKt.coerceIn(f, -20.0f, 20.0f)) * 0.12f);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x004f  */
    /* JADX WARN: Code duplicated, block: B:24:0x0052  */
    /* JADX WARN: Code duplicated, block: B:26:0x0056  */
    /* JADX WARN: Code duplicated, block: B:28:0x005e  */
    /* JADX WARN: Code duplicated, block: B:29:0x0061  */
    /* JADX WARN: Code duplicated, block: B:34:0x006b  */
    /* JADX WARN: Code duplicated, block: B:35:0x006e  */
    /* JADX WARN: Code duplicated, block: B:37:0x0072  */
    /* JADX WARN: Code duplicated, block: B:39:0x007a  */
    /* JADX WARN: Code duplicated, block: B:40:0x007d  */
    /* JADX WARN: Code duplicated, block: B:45:0x0087  */
    /* JADX WARN: Code duplicated, block: B:46:0x008a  */
    /* JADX WARN: Code duplicated, block: B:48:0x008e  */
    /* JADX WARN: Code duplicated, block: B:50:0x0096  */
    /* JADX WARN: Code duplicated, block: B:51:0x0099  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:58:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:63:0x00be  */
    /* JADX WARN: Code duplicated, block: B:64:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:67:0x00ca A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:68:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:69:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:71:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:72:0x00de  */
    /* JADX WARN: Code duplicated, block: B:74:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:75:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:77:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:78:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:81:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:84:0x0151  */
    /* JADX WARN: Code duplicated, block: B:86:0x0159  */
    /* JADX WARN: Code duplicated, block: B:89:0x016a  */
    /* JADX WARN: Code duplicated, block: B:91:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: ZoomablePreview-FU0evQE, reason: not valid java name */
    public static final void m8617ZoomablePreviewFU0evQE(final PreviewViewportState viewport, Modifier modifier, long j, boolean z, Function3<? super BoxScope, ? super Composer, ? super Integer, Unit> function3, final Function3<? super BoxScope, ? super Composer, ? super Integer, Unit> content, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        Function3<? super BoxScope, ? super Composer, ? super Integer, Unit> function4;
        int i9;
        boolean z2;
        Composer composer2;
        final long j2;
        final Modifier modifier3;
        final Function3<? super BoxScope, ? super Composer, ? super Integer, Unit> function5;
        final boolean z3;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Modifier modifier4;
        long jM8549getBackground0d7_KjU;
        final boolean z4;
        final Function3<? super BoxScope, ? super Composer, ? super Integer, Unit> lambda$1935904682$app;
        int i10;
        Intrinsics.checkNotNullParameter(viewport, "viewport");
        Intrinsics.checkNotNullParameter(content, "content");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1131835516);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(ZoomablePreview)N(viewport,modifier,background:c#ui.graphics.Color,selectionMode,foreground,content)88@3956L809,87@3814L951:PreviewViewport.kt#o00eoc");
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(viewport) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i11 = i2 & 2;
        if (i11 == 0) {
            if ((i & 48) == 0) {
                modifier2 = modifier;
                i3 |= composerStartRestartGroup.changed(modifier2) ? 32 : 16;
            }
            i4 = i2 & 4;
            if (i4 != 0) {
                if ((i & KyberEngine.KyberPolyBytes) == 0) {
                    if (composerStartRestartGroup.changed(j)) {
                        i5 = 256;
                    } else {
                        i5 = 128;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 8;
                if (i6 != 0) {
                    if ((i & 3072) == 0) {
                        if (composerStartRestartGroup.changed(z)) {
                            i7 = 2048;
                        } else {
                            i7 = 1024;
                        }
                        i3 |= i7;
                    }
                    i8 = i2 & 16;
                    if (i8 != 0) {
                        if ((i & 24576) == 0) {
                            function4 = function3;
                            if (composerStartRestartGroup.changedInstance(function4)) {
                                i9 = 16384;
                            } else {
                                i9 = 8192;
                            }
                            i3 |= i9;
                        }
                        if ((196608 & i) == 0) {
                            if (composerStartRestartGroup.changedInstance(content)) {
                                i10 = 131072;
                            } else {
                                i10 = 65536;
                            }
                            i3 |= i10;
                        }
                        if ((74899 & i3) != 74898) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (composerStartRestartGroup.shouldExecute(z2, i3 & 1)) {
                            composer2 = composerStartRestartGroup;
                            composer2.skipToGroupEnd();
                            j2 = j;
                            modifier3 = modifier2;
                            function5 = function4;
                            z3 = z;
                        } else {
                            if (i11 != 0) {
                                modifier4 = Modifier.INSTANCE;
                            } else {
                                modifier4 = modifier2;
                            }
                            if (i4 != 0) {
                                jM8549getBackground0d7_KjU = CloudColors.INSTANCE.m8549getBackground0d7_KjU();
                            } else {
                                jM8549getBackground0d7_KjU = j;
                            }
                            if (i6 != 0) {
                                z4 = false;
                            } else {
                                z4 = z;
                            }
                            if (i8 != 0) {
                                lambda$1935904682$app = ComposableSingletons$PreviewViewportKt.INSTANCE.getLambda$1935904682$app();
                            } else {
                                lambda$1935904682$app = function4;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1131835516, i3, -1, "com.example.xie.workbench.ZoomablePreview (PreviewViewport.kt:86)");
                            }
                            composer2 = composerStartRestartGroup;
                            SurfaceKt.m3198SurfaceT9BRK9s(modifier4, RoundedCornerShapeKt.m1755RoundedCornerShape0680j_4(C1364Dp.m8149constructorimpl(10.0f)), jM8549getBackground0d7_KjU, 0L, 0.0f, C1364Dp.m8149constructorimpl(2.0f), BorderStrokeKt.m919BorderStrokecXLIe8U(C1364Dp.m8149constructorimpl(1.0f), CloudColors.INSTANCE.m8558getLine0d7_KjU()), ComposableLambdaKt.rememberComposableLambda(1087777993, true, new Function2() { // from class: com.example.xie.workbench.PreviewViewportKt$$ExternalSyntheticLambda3
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return PreviewViewportKt.ZoomablePreview_FU0evQE$lambda$7(viewport, z4, content, lambda$1935904682$app, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            }, composerStartRestartGroup, 54), composer2, ((i3 >> 3) & 14) | 14352384 | (i3 & 896), 24);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            function5 = lambda$1935904682$app;
                            modifier3 = modifier4;
                            j2 = jM8549getBackground0d7_KjU;
                            z3 = z4;
                        }
                        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.PreviewViewportKt$$ExternalSyntheticLambda4
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return PreviewViewportKt.ZoomablePreview_FU0evQE$lambda$8(viewport, modifier3, j2, z3, function5, content, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i3 |= 24576;
                    function4 = function3;
                    if ((196608 & i) == 0) {
                        if (composerStartRestartGroup.changedInstance(content)) {
                            i10 = 131072;
                        } else {
                            i10 = 65536;
                        }
                        i3 |= i10;
                    }
                    if ((74899 & i3) != 74898) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (composerStartRestartGroup.shouldExecute(z2, i3 & 1)) {
                        composer2 = composerStartRestartGroup;
                        composer2.skipToGroupEnd();
                        j2 = j;
                        modifier3 = modifier2;
                        function5 = function4;
                        z3 = z;
                    } else {
                        if (i11 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (i4 != 0) {
                            jM8549getBackground0d7_KjU = CloudColors.INSTANCE.m8549getBackground0d7_KjU();
                        } else {
                            jM8549getBackground0d7_KjU = j;
                        }
                        if (i6 != 0) {
                            z4 = false;
                        } else {
                            z4 = z;
                        }
                        if (i8 != 0) {
                            lambda$1935904682$app = ComposableSingletons$PreviewViewportKt.INSTANCE.getLambda$1935904682$app();
                        } else {
                            lambda$1935904682$app = function4;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1131835516, i3, -1, "com.example.xie.workbench.ZoomablePreview (PreviewViewport.kt:86)");
                        }
                        composer2 = composerStartRestartGroup;
                        SurfaceKt.m3198SurfaceT9BRK9s(modifier4, RoundedCornerShapeKt.m1755RoundedCornerShape0680j_4(C1364Dp.m8149constructorimpl(10.0f)), jM8549getBackground0d7_KjU, 0L, 0.0f, C1364Dp.m8149constructorimpl(2.0f), BorderStrokeKt.m919BorderStrokecXLIe8U(C1364Dp.m8149constructorimpl(1.0f), CloudColors.INSTANCE.m8558getLine0d7_KjU()), ComposableLambdaKt.rememberComposableLambda(1087777993, true, new Function2() { // from class: com.example.xie.workbench.PreviewViewportKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return PreviewViewportKt.ZoomablePreview_FU0evQE$lambda$7(viewport, z4, content, lambda$1935904682$app, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composerStartRestartGroup, 54), composer2, ((i3 >> 3) & 14) | 14352384 | (i3 & 896), 24);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        function5 = lambda$1935904682$app;
                        modifier3 = modifier4;
                        j2 = jM8549getBackground0d7_KjU;
                        z3 = z4;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.PreviewViewportKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return PreviewViewportKt.ZoomablePreview_FU0evQE$lambda$8(viewport, modifier3, j2, z3, function5, content, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 3072;
                i8 = i2 & 16;
                if (i8 != 0) {
                    if ((i & 24576) == 0) {
                        function4 = function3;
                        if (composerStartRestartGroup.changedInstance(function4)) {
                            i9 = 16384;
                        } else {
                            i9 = 8192;
                        }
                        i3 |= i9;
                    }
                    if ((196608 & i) == 0) {
                        if (composerStartRestartGroup.changedInstance(content)) {
                            i10 = 131072;
                        } else {
                            i10 = 65536;
                        }
                        i3 |= i10;
                    }
                    if ((74899 & i3) != 74898) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (composerStartRestartGroup.shouldExecute(z2, i3 & 1)) {
                        composer2 = composerStartRestartGroup;
                        composer2.skipToGroupEnd();
                        j2 = j;
                        modifier3 = modifier2;
                        function5 = function4;
                        z3 = z;
                    } else {
                        if (i11 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (i4 != 0) {
                            jM8549getBackground0d7_KjU = CloudColors.INSTANCE.m8549getBackground0d7_KjU();
                        } else {
                            jM8549getBackground0d7_KjU = j;
                        }
                        if (i6 != 0) {
                            z4 = false;
                        } else {
                            z4 = z;
                        }
                        if (i8 != 0) {
                            lambda$1935904682$app = ComposableSingletons$PreviewViewportKt.INSTANCE.getLambda$1935904682$app();
                        } else {
                            lambda$1935904682$app = function4;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1131835516, i3, -1, "com.example.xie.workbench.ZoomablePreview (PreviewViewport.kt:86)");
                        }
                        composer2 = composerStartRestartGroup;
                        SurfaceKt.m3198SurfaceT9BRK9s(modifier4, RoundedCornerShapeKt.m1755RoundedCornerShape0680j_4(C1364Dp.m8149constructorimpl(10.0f)), jM8549getBackground0d7_KjU, 0L, 0.0f, C1364Dp.m8149constructorimpl(2.0f), BorderStrokeKt.m919BorderStrokecXLIe8U(C1364Dp.m8149constructorimpl(1.0f), CloudColors.INSTANCE.m8558getLine0d7_KjU()), ComposableLambdaKt.rememberComposableLambda(1087777993, true, new Function2() { // from class: com.example.xie.workbench.PreviewViewportKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return PreviewViewportKt.ZoomablePreview_FU0evQE$lambda$7(viewport, z4, content, lambda$1935904682$app, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composerStartRestartGroup, 54), composer2, ((i3 >> 3) & 14) | 14352384 | (i3 & 896), 24);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        function5 = lambda$1935904682$app;
                        modifier3 = modifier4;
                        j2 = jM8549getBackground0d7_KjU;
                        z3 = z4;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.PreviewViewportKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return PreviewViewportKt.ZoomablePreview_FU0evQE$lambda$8(viewport, modifier3, j2, z3, function5, content, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 24576;
                function4 = function3;
                if ((196608 & i) == 0) {
                    if (composerStartRestartGroup.changedInstance(content)) {
                        i10 = 131072;
                    } else {
                        i10 = 65536;
                    }
                    i3 |= i10;
                }
                if ((74899 & i3) != 74898) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (composerStartRestartGroup.shouldExecute(z2, i3 & 1)) {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    j2 = j;
                    modifier3 = modifier2;
                    function5 = function4;
                    z3 = z;
                } else {
                    if (i11 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i4 != 0) {
                        jM8549getBackground0d7_KjU = CloudColors.INSTANCE.m8549getBackground0d7_KjU();
                    } else {
                        jM8549getBackground0d7_KjU = j;
                    }
                    if (i6 != 0) {
                        z4 = false;
                    } else {
                        z4 = z;
                    }
                    if (i8 != 0) {
                        lambda$1935904682$app = ComposableSingletons$PreviewViewportKt.INSTANCE.getLambda$1935904682$app();
                    } else {
                        lambda$1935904682$app = function4;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1131835516, i3, -1, "com.example.xie.workbench.ZoomablePreview (PreviewViewport.kt:86)");
                    }
                    composer2 = composerStartRestartGroup;
                    SurfaceKt.m3198SurfaceT9BRK9s(modifier4, RoundedCornerShapeKt.m1755RoundedCornerShape0680j_4(C1364Dp.m8149constructorimpl(10.0f)), jM8549getBackground0d7_KjU, 0L, 0.0f, C1364Dp.m8149constructorimpl(2.0f), BorderStrokeKt.m919BorderStrokecXLIe8U(C1364Dp.m8149constructorimpl(1.0f), CloudColors.INSTANCE.m8558getLine0d7_KjU()), ComposableLambdaKt.rememberComposableLambda(1087777993, true, new Function2() { // from class: com.example.xie.workbench.PreviewViewportKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return PreviewViewportKt.ZoomablePreview_FU0evQE$lambda$7(viewport, z4, content, lambda$1935904682$app, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), composer2, ((i3 >> 3) & 14) | 14352384 | (i3 & 896), 24);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function5 = lambda$1935904682$app;
                    modifier3 = modifier4;
                    j2 = jM8549getBackground0d7_KjU;
                    z3 = z4;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.PreviewViewportKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return PreviewViewportKt.ZoomablePreview_FU0evQE$lambda$8(viewport, modifier3, j2, z3, function5, content, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= KyberEngine.KyberPolyBytes;
            i6 = i2 & 8;
            if (i6 != 0) {
                if ((i & 3072) == 0) {
                    if (composerStartRestartGroup.changed(z)) {
                        i7 = 2048;
                    } else {
                        i7 = 1024;
                    }
                    i3 |= i7;
                }
                i8 = i2 & 16;
                if (i8 != 0) {
                    if ((i & 24576) == 0) {
                        function4 = function3;
                        if (composerStartRestartGroup.changedInstance(function4)) {
                            i9 = 16384;
                        } else {
                            i9 = 8192;
                        }
                        i3 |= i9;
                    }
                    if ((196608 & i) == 0) {
                        if (composerStartRestartGroup.changedInstance(content)) {
                            i10 = 131072;
                        } else {
                            i10 = 65536;
                        }
                        i3 |= i10;
                    }
                    if ((74899 & i3) != 74898) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (composerStartRestartGroup.shouldExecute(z2, i3 & 1)) {
                        composer2 = composerStartRestartGroup;
                        composer2.skipToGroupEnd();
                        j2 = j;
                        modifier3 = modifier2;
                        function5 = function4;
                        z3 = z;
                    } else {
                        if (i11 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (i4 != 0) {
                            jM8549getBackground0d7_KjU = CloudColors.INSTANCE.m8549getBackground0d7_KjU();
                        } else {
                            jM8549getBackground0d7_KjU = j;
                        }
                        if (i6 != 0) {
                            z4 = false;
                        } else {
                            z4 = z;
                        }
                        if (i8 != 0) {
                            lambda$1935904682$app = ComposableSingletons$PreviewViewportKt.INSTANCE.getLambda$1935904682$app();
                        } else {
                            lambda$1935904682$app = function4;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1131835516, i3, -1, "com.example.xie.workbench.ZoomablePreview (PreviewViewport.kt:86)");
                        }
                        composer2 = composerStartRestartGroup;
                        SurfaceKt.m3198SurfaceT9BRK9s(modifier4, RoundedCornerShapeKt.m1755RoundedCornerShape0680j_4(C1364Dp.m8149constructorimpl(10.0f)), jM8549getBackground0d7_KjU, 0L, 0.0f, C1364Dp.m8149constructorimpl(2.0f), BorderStrokeKt.m919BorderStrokecXLIe8U(C1364Dp.m8149constructorimpl(1.0f), CloudColors.INSTANCE.m8558getLine0d7_KjU()), ComposableLambdaKt.rememberComposableLambda(1087777993, true, new Function2() { // from class: com.example.xie.workbench.PreviewViewportKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return PreviewViewportKt.ZoomablePreview_FU0evQE$lambda$7(viewport, z4, content, lambda$1935904682$app, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composerStartRestartGroup, 54), composer2, ((i3 >> 3) & 14) | 14352384 | (i3 & 896), 24);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        function5 = lambda$1935904682$app;
                        modifier3 = modifier4;
                        j2 = jM8549getBackground0d7_KjU;
                        z3 = z4;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.PreviewViewportKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return PreviewViewportKt.ZoomablePreview_FU0evQE$lambda$8(viewport, modifier3, j2, z3, function5, content, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 24576;
                function4 = function3;
                if ((196608 & i) == 0) {
                    if (composerStartRestartGroup.changedInstance(content)) {
                        i10 = 131072;
                    } else {
                        i10 = 65536;
                    }
                    i3 |= i10;
                }
                if ((74899 & i3) != 74898) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (composerStartRestartGroup.shouldExecute(z2, i3 & 1)) {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    j2 = j;
                    modifier3 = modifier2;
                    function5 = function4;
                    z3 = z;
                } else {
                    if (i11 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i4 != 0) {
                        jM8549getBackground0d7_KjU = CloudColors.INSTANCE.m8549getBackground0d7_KjU();
                    } else {
                        jM8549getBackground0d7_KjU = j;
                    }
                    if (i6 != 0) {
                        z4 = false;
                    } else {
                        z4 = z;
                    }
                    if (i8 != 0) {
                        lambda$1935904682$app = ComposableSingletons$PreviewViewportKt.INSTANCE.getLambda$1935904682$app();
                    } else {
                        lambda$1935904682$app = function4;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1131835516, i3, -1, "com.example.xie.workbench.ZoomablePreview (PreviewViewport.kt:86)");
                    }
                    composer2 = composerStartRestartGroup;
                    SurfaceKt.m3198SurfaceT9BRK9s(modifier4, RoundedCornerShapeKt.m1755RoundedCornerShape0680j_4(C1364Dp.m8149constructorimpl(10.0f)), jM8549getBackground0d7_KjU, 0L, 0.0f, C1364Dp.m8149constructorimpl(2.0f), BorderStrokeKt.m919BorderStrokecXLIe8U(C1364Dp.m8149constructorimpl(1.0f), CloudColors.INSTANCE.m8558getLine0d7_KjU()), ComposableLambdaKt.rememberComposableLambda(1087777993, true, new Function2() { // from class: com.example.xie.workbench.PreviewViewportKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return PreviewViewportKt.ZoomablePreview_FU0evQE$lambda$7(viewport, z4, content, lambda$1935904682$app, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), composer2, ((i3 >> 3) & 14) | 14352384 | (i3 & 896), 24);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function5 = lambda$1935904682$app;
                    modifier3 = modifier4;
                    j2 = jM8549getBackground0d7_KjU;
                    z3 = z4;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.PreviewViewportKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return PreviewViewportKt.ZoomablePreview_FU0evQE$lambda$8(viewport, modifier3, j2, z3, function5, content, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 3072;
            i8 = i2 & 16;
            if (i8 != 0) {
                if ((i & 24576) == 0) {
                    function4 = function3;
                    if (composerStartRestartGroup.changedInstance(function4)) {
                        i9 = 16384;
                    } else {
                        i9 = 8192;
                    }
                    i3 |= i9;
                }
                if ((196608 & i) == 0) {
                    if (composerStartRestartGroup.changedInstance(content)) {
                        i10 = 131072;
                    } else {
                        i10 = 65536;
                    }
                    i3 |= i10;
                }
                if ((74899 & i3) != 74898) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (composerStartRestartGroup.shouldExecute(z2, i3 & 1)) {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    j2 = j;
                    modifier3 = modifier2;
                    function5 = function4;
                    z3 = z;
                } else {
                    if (i11 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i4 != 0) {
                        jM8549getBackground0d7_KjU = CloudColors.INSTANCE.m8549getBackground0d7_KjU();
                    } else {
                        jM8549getBackground0d7_KjU = j;
                    }
                    if (i6 != 0) {
                        z4 = false;
                    } else {
                        z4 = z;
                    }
                    if (i8 != 0) {
                        lambda$1935904682$app = ComposableSingletons$PreviewViewportKt.INSTANCE.getLambda$1935904682$app();
                    } else {
                        lambda$1935904682$app = function4;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1131835516, i3, -1, "com.example.xie.workbench.ZoomablePreview (PreviewViewport.kt:86)");
                    }
                    composer2 = composerStartRestartGroup;
                    SurfaceKt.m3198SurfaceT9BRK9s(modifier4, RoundedCornerShapeKt.m1755RoundedCornerShape0680j_4(C1364Dp.m8149constructorimpl(10.0f)), jM8549getBackground0d7_KjU, 0L, 0.0f, C1364Dp.m8149constructorimpl(2.0f), BorderStrokeKt.m919BorderStrokecXLIe8U(C1364Dp.m8149constructorimpl(1.0f), CloudColors.INSTANCE.m8558getLine0d7_KjU()), ComposableLambdaKt.rememberComposableLambda(1087777993, true, new Function2() { // from class: com.example.xie.workbench.PreviewViewportKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return PreviewViewportKt.ZoomablePreview_FU0evQE$lambda$7(viewport, z4, content, lambda$1935904682$app, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), composer2, ((i3 >> 3) & 14) | 14352384 | (i3 & 896), 24);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function5 = lambda$1935904682$app;
                    modifier3 = modifier4;
                    j2 = jM8549getBackground0d7_KjU;
                    z3 = z4;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.PreviewViewportKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return PreviewViewportKt.ZoomablePreview_FU0evQE$lambda$8(viewport, modifier3, j2, z3, function5, content, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 24576;
            function4 = function3;
            if ((196608 & i) == 0) {
                if (composerStartRestartGroup.changedInstance(content)) {
                    i10 = 131072;
                } else {
                    i10 = 65536;
                }
                i3 |= i10;
            }
            if ((74899 & i3) != 74898) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (composerStartRestartGroup.shouldExecute(z2, i3 & 1)) {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                j2 = j;
                modifier3 = modifier2;
                function5 = function4;
                z3 = z;
            } else {
                if (i11 != 0) {
                    modifier4 = Modifier.INSTANCE;
                } else {
                    modifier4 = modifier2;
                }
                if (i4 != 0) {
                    jM8549getBackground0d7_KjU = CloudColors.INSTANCE.m8549getBackground0d7_KjU();
                } else {
                    jM8549getBackground0d7_KjU = j;
                }
                if (i6 != 0) {
                    z4 = false;
                } else {
                    z4 = z;
                }
                if (i8 != 0) {
                    lambda$1935904682$app = ComposableSingletons$PreviewViewportKt.INSTANCE.getLambda$1935904682$app();
                } else {
                    lambda$1935904682$app = function4;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1131835516, i3, -1, "com.example.xie.workbench.ZoomablePreview (PreviewViewport.kt:86)");
                }
                composer2 = composerStartRestartGroup;
                SurfaceKt.m3198SurfaceT9BRK9s(modifier4, RoundedCornerShapeKt.m1755RoundedCornerShape0680j_4(C1364Dp.m8149constructorimpl(10.0f)), jM8549getBackground0d7_KjU, 0L, 0.0f, C1364Dp.m8149constructorimpl(2.0f), BorderStrokeKt.m919BorderStrokecXLIe8U(C1364Dp.m8149constructorimpl(1.0f), CloudColors.INSTANCE.m8558getLine0d7_KjU()), ComposableLambdaKt.rememberComposableLambda(1087777993, true, new Function2() { // from class: com.example.xie.workbench.PreviewViewportKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return PreviewViewportKt.ZoomablePreview_FU0evQE$lambda$7(viewport, z4, content, lambda$1935904682$app, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), composer2, ((i3 >> 3) & 14) | 14352384 | (i3 & 896), 24);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function5 = lambda$1935904682$app;
                modifier3 = modifier4;
                j2 = jM8549getBackground0d7_KjU;
                z3 = z4;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.PreviewViewportKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return PreviewViewportKt.ZoomablePreview_FU0evQE$lambda$8(viewport, modifier3, j2, z3, function5, content, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        modifier2 = modifier;
        i4 = i2 & 4;
        if (i4 != 0) {
            if ((i & KyberEngine.KyberPolyBytes) == 0) {
                if (composerStartRestartGroup.changed(j)) {
                    i5 = 256;
                } else {
                    i5 = 128;
                }
                i3 |= i5;
            }
            i6 = i2 & 8;
            if (i6 != 0) {
                if ((i & 3072) == 0) {
                    if (composerStartRestartGroup.changed(z)) {
                        i7 = 2048;
                    } else {
                        i7 = 1024;
                    }
                    i3 |= i7;
                }
                i8 = i2 & 16;
                if (i8 != 0) {
                    if ((i & 24576) == 0) {
                        function4 = function3;
                        if (composerStartRestartGroup.changedInstance(function4)) {
                            i9 = 16384;
                        } else {
                            i9 = 8192;
                        }
                        i3 |= i9;
                    }
                    if ((196608 & i) == 0) {
                        if (composerStartRestartGroup.changedInstance(content)) {
                            i10 = 131072;
                        } else {
                            i10 = 65536;
                        }
                        i3 |= i10;
                    }
                    if ((74899 & i3) != 74898) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (composerStartRestartGroup.shouldExecute(z2, i3 & 1)) {
                        composer2 = composerStartRestartGroup;
                        composer2.skipToGroupEnd();
                        j2 = j;
                        modifier3 = modifier2;
                        function5 = function4;
                        z3 = z;
                    } else {
                        if (i11 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (i4 != 0) {
                            jM8549getBackground0d7_KjU = CloudColors.INSTANCE.m8549getBackground0d7_KjU();
                        } else {
                            jM8549getBackground0d7_KjU = j;
                        }
                        if (i6 != 0) {
                            z4 = false;
                        } else {
                            z4 = z;
                        }
                        if (i8 != 0) {
                            lambda$1935904682$app = ComposableSingletons$PreviewViewportKt.INSTANCE.getLambda$1935904682$app();
                        } else {
                            lambda$1935904682$app = function4;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1131835516, i3, -1, "com.example.xie.workbench.ZoomablePreview (PreviewViewport.kt:86)");
                        }
                        composer2 = composerStartRestartGroup;
                        SurfaceKt.m3198SurfaceT9BRK9s(modifier4, RoundedCornerShapeKt.m1755RoundedCornerShape0680j_4(C1364Dp.m8149constructorimpl(10.0f)), jM8549getBackground0d7_KjU, 0L, 0.0f, C1364Dp.m8149constructorimpl(2.0f), BorderStrokeKt.m919BorderStrokecXLIe8U(C1364Dp.m8149constructorimpl(1.0f), CloudColors.INSTANCE.m8558getLine0d7_KjU()), ComposableLambdaKt.rememberComposableLambda(1087777993, true, new Function2() { // from class: com.example.xie.workbench.PreviewViewportKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return PreviewViewportKt.ZoomablePreview_FU0evQE$lambda$7(viewport, z4, content, lambda$1935904682$app, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composerStartRestartGroup, 54), composer2, ((i3 >> 3) & 14) | 14352384 | (i3 & 896), 24);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        function5 = lambda$1935904682$app;
                        modifier3 = modifier4;
                        j2 = jM8549getBackground0d7_KjU;
                        z3 = z4;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.PreviewViewportKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return PreviewViewportKt.ZoomablePreview_FU0evQE$lambda$8(viewport, modifier3, j2, z3, function5, content, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 24576;
                function4 = function3;
                if ((196608 & i) == 0) {
                    if (composerStartRestartGroup.changedInstance(content)) {
                        i10 = 131072;
                    } else {
                        i10 = 65536;
                    }
                    i3 |= i10;
                }
                if ((74899 & i3) != 74898) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (composerStartRestartGroup.shouldExecute(z2, i3 & 1)) {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    j2 = j;
                    modifier3 = modifier2;
                    function5 = function4;
                    z3 = z;
                } else {
                    if (i11 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i4 != 0) {
                        jM8549getBackground0d7_KjU = CloudColors.INSTANCE.m8549getBackground0d7_KjU();
                    } else {
                        jM8549getBackground0d7_KjU = j;
                    }
                    if (i6 != 0) {
                        z4 = false;
                    } else {
                        z4 = z;
                    }
                    if (i8 != 0) {
                        lambda$1935904682$app = ComposableSingletons$PreviewViewportKt.INSTANCE.getLambda$1935904682$app();
                    } else {
                        lambda$1935904682$app = function4;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1131835516, i3, -1, "com.example.xie.workbench.ZoomablePreview (PreviewViewport.kt:86)");
                    }
                    composer2 = composerStartRestartGroup;
                    SurfaceKt.m3198SurfaceT9BRK9s(modifier4, RoundedCornerShapeKt.m1755RoundedCornerShape0680j_4(C1364Dp.m8149constructorimpl(10.0f)), jM8549getBackground0d7_KjU, 0L, 0.0f, C1364Dp.m8149constructorimpl(2.0f), BorderStrokeKt.m919BorderStrokecXLIe8U(C1364Dp.m8149constructorimpl(1.0f), CloudColors.INSTANCE.m8558getLine0d7_KjU()), ComposableLambdaKt.rememberComposableLambda(1087777993, true, new Function2() { // from class: com.example.xie.workbench.PreviewViewportKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return PreviewViewportKt.ZoomablePreview_FU0evQE$lambda$7(viewport, z4, content, lambda$1935904682$app, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), composer2, ((i3 >> 3) & 14) | 14352384 | (i3 & 896), 24);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function5 = lambda$1935904682$app;
                    modifier3 = modifier4;
                    j2 = jM8549getBackground0d7_KjU;
                    z3 = z4;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.PreviewViewportKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return PreviewViewportKt.ZoomablePreview_FU0evQE$lambda$8(viewport, modifier3, j2, z3, function5, content, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 3072;
            i8 = i2 & 16;
            if (i8 != 0) {
                if ((i & 24576) == 0) {
                    function4 = function3;
                    if (composerStartRestartGroup.changedInstance(function4)) {
                        i9 = 16384;
                    } else {
                        i9 = 8192;
                    }
                    i3 |= i9;
                }
                if ((196608 & i) == 0) {
                    if (composerStartRestartGroup.changedInstance(content)) {
                        i10 = 131072;
                    } else {
                        i10 = 65536;
                    }
                    i3 |= i10;
                }
                if ((74899 & i3) != 74898) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (composerStartRestartGroup.shouldExecute(z2, i3 & 1)) {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    j2 = j;
                    modifier3 = modifier2;
                    function5 = function4;
                    z3 = z;
                } else {
                    if (i11 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i4 != 0) {
                        jM8549getBackground0d7_KjU = CloudColors.INSTANCE.m8549getBackground0d7_KjU();
                    } else {
                        jM8549getBackground0d7_KjU = j;
                    }
                    if (i6 != 0) {
                        z4 = false;
                    } else {
                        z4 = z;
                    }
                    if (i8 != 0) {
                        lambda$1935904682$app = ComposableSingletons$PreviewViewportKt.INSTANCE.getLambda$1935904682$app();
                    } else {
                        lambda$1935904682$app = function4;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1131835516, i3, -1, "com.example.xie.workbench.ZoomablePreview (PreviewViewport.kt:86)");
                    }
                    composer2 = composerStartRestartGroup;
                    SurfaceKt.m3198SurfaceT9BRK9s(modifier4, RoundedCornerShapeKt.m1755RoundedCornerShape0680j_4(C1364Dp.m8149constructorimpl(10.0f)), jM8549getBackground0d7_KjU, 0L, 0.0f, C1364Dp.m8149constructorimpl(2.0f), BorderStrokeKt.m919BorderStrokecXLIe8U(C1364Dp.m8149constructorimpl(1.0f), CloudColors.INSTANCE.m8558getLine0d7_KjU()), ComposableLambdaKt.rememberComposableLambda(1087777993, true, new Function2() { // from class: com.example.xie.workbench.PreviewViewportKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return PreviewViewportKt.ZoomablePreview_FU0evQE$lambda$7(viewport, z4, content, lambda$1935904682$app, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), composer2, ((i3 >> 3) & 14) | 14352384 | (i3 & 896), 24);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function5 = lambda$1935904682$app;
                    modifier3 = modifier4;
                    j2 = jM8549getBackground0d7_KjU;
                    z3 = z4;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.PreviewViewportKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return PreviewViewportKt.ZoomablePreview_FU0evQE$lambda$8(viewport, modifier3, j2, z3, function5, content, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 24576;
            function4 = function3;
            if ((196608 & i) == 0) {
                if (composerStartRestartGroup.changedInstance(content)) {
                    i10 = 131072;
                } else {
                    i10 = 65536;
                }
                i3 |= i10;
            }
            if ((74899 & i3) != 74898) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (composerStartRestartGroup.shouldExecute(z2, i3 & 1)) {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                j2 = j;
                modifier3 = modifier2;
                function5 = function4;
                z3 = z;
            } else {
                if (i11 != 0) {
                    modifier4 = Modifier.INSTANCE;
                } else {
                    modifier4 = modifier2;
                }
                if (i4 != 0) {
                    jM8549getBackground0d7_KjU = CloudColors.INSTANCE.m8549getBackground0d7_KjU();
                } else {
                    jM8549getBackground0d7_KjU = j;
                }
                if (i6 != 0) {
                    z4 = false;
                } else {
                    z4 = z;
                }
                if (i8 != 0) {
                    lambda$1935904682$app = ComposableSingletons$PreviewViewportKt.INSTANCE.getLambda$1935904682$app();
                } else {
                    lambda$1935904682$app = function4;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1131835516, i3, -1, "com.example.xie.workbench.ZoomablePreview (PreviewViewport.kt:86)");
                }
                composer2 = composerStartRestartGroup;
                SurfaceKt.m3198SurfaceT9BRK9s(modifier4, RoundedCornerShapeKt.m1755RoundedCornerShape0680j_4(C1364Dp.m8149constructorimpl(10.0f)), jM8549getBackground0d7_KjU, 0L, 0.0f, C1364Dp.m8149constructorimpl(2.0f), BorderStrokeKt.m919BorderStrokecXLIe8U(C1364Dp.m8149constructorimpl(1.0f), CloudColors.INSTANCE.m8558getLine0d7_KjU()), ComposableLambdaKt.rememberComposableLambda(1087777993, true, new Function2() { // from class: com.example.xie.workbench.PreviewViewportKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return PreviewViewportKt.ZoomablePreview_FU0evQE$lambda$7(viewport, z4, content, lambda$1935904682$app, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), composer2, ((i3 >> 3) & 14) | 14352384 | (i3 & 896), 24);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function5 = lambda$1935904682$app;
                modifier3 = modifier4;
                j2 = jM8549getBackground0d7_KjU;
                z3 = z4;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.PreviewViewportKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return PreviewViewportKt.ZoomablePreview_FU0evQE$lambda$8(viewport, modifier3, j2, z3, function5, content, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= KyberEngine.KyberPolyBytes;
        i6 = i2 & 8;
        if (i6 != 0) {
            if ((i & 3072) == 0) {
                if (composerStartRestartGroup.changed(z)) {
                    i7 = 2048;
                } else {
                    i7 = 1024;
                }
                i3 |= i7;
            }
            i8 = i2 & 16;
            if (i8 != 0) {
                if ((i & 24576) == 0) {
                    function4 = function3;
                    if (composerStartRestartGroup.changedInstance(function4)) {
                        i9 = 16384;
                    } else {
                        i9 = 8192;
                    }
                    i3 |= i9;
                }
                if ((196608 & i) == 0) {
                    if (composerStartRestartGroup.changedInstance(content)) {
                        i10 = 131072;
                    } else {
                        i10 = 65536;
                    }
                    i3 |= i10;
                }
                if ((74899 & i3) != 74898) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (composerStartRestartGroup.shouldExecute(z2, i3 & 1)) {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    j2 = j;
                    modifier3 = modifier2;
                    function5 = function4;
                    z3 = z;
                } else {
                    if (i11 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i4 != 0) {
                        jM8549getBackground0d7_KjU = CloudColors.INSTANCE.m8549getBackground0d7_KjU();
                    } else {
                        jM8549getBackground0d7_KjU = j;
                    }
                    if (i6 != 0) {
                        z4 = false;
                    } else {
                        z4 = z;
                    }
                    if (i8 != 0) {
                        lambda$1935904682$app = ComposableSingletons$PreviewViewportKt.INSTANCE.getLambda$1935904682$app();
                    } else {
                        lambda$1935904682$app = function4;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1131835516, i3, -1, "com.example.xie.workbench.ZoomablePreview (PreviewViewport.kt:86)");
                    }
                    composer2 = composerStartRestartGroup;
                    SurfaceKt.m3198SurfaceT9BRK9s(modifier4, RoundedCornerShapeKt.m1755RoundedCornerShape0680j_4(C1364Dp.m8149constructorimpl(10.0f)), jM8549getBackground0d7_KjU, 0L, 0.0f, C1364Dp.m8149constructorimpl(2.0f), BorderStrokeKt.m919BorderStrokecXLIe8U(C1364Dp.m8149constructorimpl(1.0f), CloudColors.INSTANCE.m8558getLine0d7_KjU()), ComposableLambdaKt.rememberComposableLambda(1087777993, true, new Function2() { // from class: com.example.xie.workbench.PreviewViewportKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return PreviewViewportKt.ZoomablePreview_FU0evQE$lambda$7(viewport, z4, content, lambda$1935904682$app, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), composer2, ((i3 >> 3) & 14) | 14352384 | (i3 & 896), 24);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function5 = lambda$1935904682$app;
                    modifier3 = modifier4;
                    j2 = jM8549getBackground0d7_KjU;
                    z3 = z4;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.PreviewViewportKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return PreviewViewportKt.ZoomablePreview_FU0evQE$lambda$8(viewport, modifier3, j2, z3, function5, content, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 24576;
            function4 = function3;
            if ((196608 & i) == 0) {
                if (composerStartRestartGroup.changedInstance(content)) {
                    i10 = 131072;
                } else {
                    i10 = 65536;
                }
                i3 |= i10;
            }
            if ((74899 & i3) != 74898) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (composerStartRestartGroup.shouldExecute(z2, i3 & 1)) {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                j2 = j;
                modifier3 = modifier2;
                function5 = function4;
                z3 = z;
            } else {
                if (i11 != 0) {
                    modifier4 = Modifier.INSTANCE;
                } else {
                    modifier4 = modifier2;
                }
                if (i4 != 0) {
                    jM8549getBackground0d7_KjU = CloudColors.INSTANCE.m8549getBackground0d7_KjU();
                } else {
                    jM8549getBackground0d7_KjU = j;
                }
                if (i6 != 0) {
                    z4 = false;
                } else {
                    z4 = z;
                }
                if (i8 != 0) {
                    lambda$1935904682$app = ComposableSingletons$PreviewViewportKt.INSTANCE.getLambda$1935904682$app();
                } else {
                    lambda$1935904682$app = function4;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1131835516, i3, -1, "com.example.xie.workbench.ZoomablePreview (PreviewViewport.kt:86)");
                }
                composer2 = composerStartRestartGroup;
                SurfaceKt.m3198SurfaceT9BRK9s(modifier4, RoundedCornerShapeKt.m1755RoundedCornerShape0680j_4(C1364Dp.m8149constructorimpl(10.0f)), jM8549getBackground0d7_KjU, 0L, 0.0f, C1364Dp.m8149constructorimpl(2.0f), BorderStrokeKt.m919BorderStrokecXLIe8U(C1364Dp.m8149constructorimpl(1.0f), CloudColors.INSTANCE.m8558getLine0d7_KjU()), ComposableLambdaKt.rememberComposableLambda(1087777993, true, new Function2() { // from class: com.example.xie.workbench.PreviewViewportKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return PreviewViewportKt.ZoomablePreview_FU0evQE$lambda$7(viewport, z4, content, lambda$1935904682$app, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), composer2, ((i3 >> 3) & 14) | 14352384 | (i3 & 896), 24);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function5 = lambda$1935904682$app;
                modifier3 = modifier4;
                j2 = jM8549getBackground0d7_KjU;
                z3 = z4;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.PreviewViewportKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return PreviewViewportKt.ZoomablePreview_FU0evQE$lambda$8(viewport, modifier3, j2, z3, function5, content, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        i8 = i2 & 16;
        if (i8 != 0) {
            if ((i & 24576) == 0) {
                function4 = function3;
                if (composerStartRestartGroup.changedInstance(function4)) {
                    i9 = 16384;
                } else {
                    i9 = 8192;
                }
                i3 |= i9;
            }
            if ((196608 & i) == 0) {
                if (composerStartRestartGroup.changedInstance(content)) {
                    i10 = 131072;
                } else {
                    i10 = 65536;
                }
                i3 |= i10;
            }
            if ((74899 & i3) != 74898) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (composerStartRestartGroup.shouldExecute(z2, i3 & 1)) {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                j2 = j;
                modifier3 = modifier2;
                function5 = function4;
                z3 = z;
            } else {
                if (i11 != 0) {
                    modifier4 = Modifier.INSTANCE;
                } else {
                    modifier4 = modifier2;
                }
                if (i4 != 0) {
                    jM8549getBackground0d7_KjU = CloudColors.INSTANCE.m8549getBackground0d7_KjU();
                } else {
                    jM8549getBackground0d7_KjU = j;
                }
                if (i6 != 0) {
                    z4 = false;
                } else {
                    z4 = z;
                }
                if (i8 != 0) {
                    lambda$1935904682$app = ComposableSingletons$PreviewViewportKt.INSTANCE.getLambda$1935904682$app();
                } else {
                    lambda$1935904682$app = function4;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1131835516, i3, -1, "com.example.xie.workbench.ZoomablePreview (PreviewViewport.kt:86)");
                }
                composer2 = composerStartRestartGroup;
                SurfaceKt.m3198SurfaceT9BRK9s(modifier4, RoundedCornerShapeKt.m1755RoundedCornerShape0680j_4(C1364Dp.m8149constructorimpl(10.0f)), jM8549getBackground0d7_KjU, 0L, 0.0f, C1364Dp.m8149constructorimpl(2.0f), BorderStrokeKt.m919BorderStrokecXLIe8U(C1364Dp.m8149constructorimpl(1.0f), CloudColors.INSTANCE.m8558getLine0d7_KjU()), ComposableLambdaKt.rememberComposableLambda(1087777993, true, new Function2() { // from class: com.example.xie.workbench.PreviewViewportKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return PreviewViewportKt.ZoomablePreview_FU0evQE$lambda$7(viewport, z4, content, lambda$1935904682$app, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), composer2, ((i3 >> 3) & 14) | 14352384 | (i3 & 896), 24);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function5 = lambda$1935904682$app;
                modifier3 = modifier4;
                j2 = jM8549getBackground0d7_KjU;
                z3 = z4;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.PreviewViewportKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return PreviewViewportKt.ZoomablePreview_FU0evQE$lambda$8(viewport, modifier3, j2, z3, function5, content, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 24576;
        function4 = function3;
        if ((196608 & i) == 0) {
            if (composerStartRestartGroup.changedInstance(content)) {
                i10 = 131072;
            } else {
                i10 = 65536;
            }
            i3 |= i10;
        }
        if ((74899 & i3) != 74898) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (composerStartRestartGroup.shouldExecute(z2, i3 & 1)) {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
            j2 = j;
            modifier3 = modifier2;
            function5 = function4;
            z3 = z;
        } else {
            if (i11 != 0) {
                modifier4 = Modifier.INSTANCE;
            } else {
                modifier4 = modifier2;
            }
            if (i4 != 0) {
                jM8549getBackground0d7_KjU = CloudColors.INSTANCE.m8549getBackground0d7_KjU();
            } else {
                jM8549getBackground0d7_KjU = j;
            }
            if (i6 != 0) {
                z4 = false;
            } else {
                z4 = z;
            }
            if (i8 != 0) {
                lambda$1935904682$app = ComposableSingletons$PreviewViewportKt.INSTANCE.getLambda$1935904682$app();
            } else {
                lambda$1935904682$app = function4;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1131835516, i3, -1, "com.example.xie.workbench.ZoomablePreview (PreviewViewport.kt:86)");
            }
            composer2 = composerStartRestartGroup;
            SurfaceKt.m3198SurfaceT9BRK9s(modifier4, RoundedCornerShapeKt.m1755RoundedCornerShape0680j_4(C1364Dp.m8149constructorimpl(10.0f)), jM8549getBackground0d7_KjU, 0L, 0.0f, C1364Dp.m8149constructorimpl(2.0f), BorderStrokeKt.m919BorderStrokecXLIe8U(C1364Dp.m8149constructorimpl(1.0f), CloudColors.INSTANCE.m8558getLine0d7_KjU()), ComposableLambdaKt.rememberComposableLambda(1087777993, true, new Function2() { // from class: com.example.xie.workbench.PreviewViewportKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PreviewViewportKt.ZoomablePreview_FU0evQE$lambda$7(viewport, z4, content, lambda$1935904682$app, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), composer2, ((i3 >> 3) & 14) | 14352384 | (i3 & 896), 24);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            function5 = lambda$1935904682$app;
            modifier3 = modifier4;
            j2 = jM8549getBackground0d7_KjU;
            z3 = z4;
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.PreviewViewportKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PreviewViewportKt.ZoomablePreview_FU0evQE$lambda$8(viewport, modifier3, j2, z3, function5, content, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit ZoomablePreview_FU0evQE$lambda$7(final PreviewViewportState previewViewportState, boolean z, Function3 function3, Function3 function4, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C90@4063L16,91@4104L307,89@3966L793:PreviewViewport.kt#o00eoc");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1087777993, i, -1, "com.example.xie.workbench.ZoomablePreview.<anonymous> (PreviewViewport.kt:89)");
            }
            Modifier modifierTestTag = TestTagKt.testTag(ClipKt.clipToBounds(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null)), "preview_viewport");
            ComposerKt.sourceInformationMarkerStart(composer, 1677601785, "CC(remember):PreviewViewport.kt#9igjgp");
            boolean zChanged = composer.changed(previewViewportState);
            PreviewViewportKt$ZoomablePreview$1$1$1 previewViewportKt$ZoomablePreview$1$1$1RememberedValue = composer.rememberedValue();
            if (zChanged || previewViewportKt$ZoomablePreview$1$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                previewViewportKt$ZoomablePreview$1$1$1RememberedValue = new PreviewViewportKt$ZoomablePreview$1$1$1(previewViewportState);
                composer.updateRememberedValue(previewViewportKt$ZoomablePreview$1$1$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            Modifier modifierOnSizeChanged = OnRemeasuredModifierKt.onSizeChanged(modifierTestTag, (Function1) ((KFunction) previewViewportKt$ZoomablePreview$1$1$1RememberedValue));
            ComposerKt.sourceInformationMarkerStart(composer, 1677603388, "CC(remember):PreviewViewport.kt#9igjgp");
            boolean zChanged2 = composer.changed(previewViewportState);
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged2 || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.example.xie.workbench.PreviewViewportKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return PreviewViewportKt.ZoomablePreview_FU0evQE$lambda$7$lambda$3$lambda$2(previewViewportState, (SemanticsPropertyReceiver) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            Modifier modifierPreviewGestures = previewGestures(SemanticsModifierKt.semantics$default(modifierOnSizeChanged, false, (Function1) objRememberedValue, 1, null), previewViewportState, z);
            ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierPreviewGestures);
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
            ComposerKt.sourceInformationMarkerStart(composer, -319958008, "C96@4522L155,96@4481L243,100@4737L12:PreviewViewport.kt#o00eoc");
            Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composer, 1236605962, "CC(remember):PreviewViewport.kt#9igjgp");
            boolean zChanged3 = composer.changed(previewViewportState);
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChanged3 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.example.xie.workbench.PreviewViewportKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return PreviewViewportKt.ZoomablePreview_FU0evQE$lambda$7$lambda$6$lambda$5$lambda$4(previewViewportState, (GraphicsLayerScope) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            Modifier modifierTestTag2 = TestTagKt.testTag(GraphicsLayerModifierKt.graphicsLayer(modifierFillMaxSize$default, (Function1) objRememberedValue2), "preview_content");
            ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, modifierTestTag2);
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
            Updater.m4644setimpl(composerM4636constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(composerM4636constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(composerM4636constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(composerM4636constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(composerM4636constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            function3.invoke(BoxScopeInstance.INSTANCE, composer, 6);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            function4.invoke(boxScopeInstance, composer, 6);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit ZoomablePreview_FU0evQE$lambda$7$lambda$3$lambda$2(final PreviewViewportState previewViewportState, SemanticsPropertyReceiver semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        SemanticsPropertiesKt.setStateDescription(semantics, UiRuntime.INSTANCE.text("预览缩放 " + MathKt.roundToInt(previewViewportState.getZoom() * 100.0f) + "%"));
        SemanticsPropertiesKt.setCustomActions(semantics, CollectionsKt.listOf(new CustomAccessibilityAction(UiRuntime.INSTANCE.text("还原预览"), new Function0() { // from class: com.example.xie.workbench.PreviewViewportKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(PreviewViewportKt.ZoomablePreview_FU0evQE$lambda$7$lambda$3$lambda$2$lambda$1(previewViewportState));
            }
        })));
        return Unit.INSTANCE;
    }

    static final boolean ZoomablePreview_FU0evQE$lambda$7$lambda$3$lambda$2$lambda$1(PreviewViewportState previewViewportState) {
        previewViewportState.reset();
        return true;
    }

    static final Unit ZoomablePreview_FU0evQE$lambda$7$lambda$6$lambda$5$lambda$4(PreviewViewportState previewViewportState, GraphicsLayerScope graphicsLayer) {
        Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
        graphicsLayer.setScaleX(previewViewportState.getZoom());
        graphicsLayer.setScaleY(previewViewportState.getZoom());
        graphicsLayer.setTranslationX(Float.intBitsToFloat((int) (previewViewportState.m8621getPanF1C5BW0() >> 32)));
        graphicsLayer.setTranslationY(Float.intBitsToFloat((int) (previewViewportState.m8621getPanF1C5BW0() & BodyPartID.bodyIdMax)));
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.example.xie.workbench.PreviewViewportKt$previewGestures$1 */
    /* JADX INFO: compiled from: PreviewViewport.kt */
    @Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    static final class C19181 implements PointerInputEventHandler {
        final /* synthetic */ boolean $selectionMode;
        final /* synthetic */ PreviewViewportState $viewport;

        C19181(boolean z, PreviewViewportState previewViewportState) {
            this.$selectionMode = z;
            this.$viewport = previewViewportState;
        }

        static final Unit invoke$lambda$0(PreviewViewportState previewViewportState, Offset offset) {
            previewViewportState.reset();
            return Unit.INSTANCE;
        }

        @Override // androidx.compose.p000ui.input.pointer.PointerInputEventHandler
        public final Object invoke(PointerInputScope pointerInputScope, Continuation<? super Unit> continuation) {
            if (this.$selectionMode) {
                return Unit.INSTANCE;
            }
            final PreviewViewportState previewViewportState = this.$viewport;
            Object objDetectTapGestures$default = TapGestureDetectorKt.detectTapGestures$default(pointerInputScope, new Function1() { // from class: com.example.xie.workbench.PreviewViewportKt$previewGestures$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return PreviewViewportKt.C19181.invoke$lambda$0(previewViewportState, (Offset) obj);
                }
            }, null, null, null, continuation, 14, null);
            return objDetectTapGestures$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectTapGestures$default : Unit.INSTANCE;
        }
    }

    private static final Modifier previewGestures(Modifier modifier, final PreviewViewportState previewViewportState, final boolean z) {
        return SuspendingPointerInputFilterKt.pointerInput(SuspendingPointerInputFilterKt.pointerInput(SuspendingPointerInputFilterKt.pointerInput(modifier, previewViewportState, Boolean.valueOf(z), new C19181(z, previewViewportState)), previewViewportState, Boolean.valueOf(z), new PointerInputEventHandler() { // from class: com.example.xie.workbench.PreviewViewportKt.previewGestures.2

            /* JADX INFO: renamed from: com.example.xie.workbench.PreviewViewportKt$previewGestures$2$1, reason: invalid class name */
            /* JADX INFO: compiled from: PreviewViewport.kt */
            @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
            @DebugMetadata(m454c = "com.example.xie.workbench.PreviewViewportKt$previewGestures$2$1", m455f = "PreviewViewport.kt", m456i = {0, 0, 1, 1, 1, 1, 1}, m457l = {114, 119}, m458m = "invokeSuspend", m459n = {"$this$awaitEachGesture", "pass", "$this$awaitEachGesture", "pass", "multiTouch", "dragging", "accumulatedPan"}, m460s = {"L$0", "L$1", "L$0", "L$1", "I$0", "I$1", "J$0"})
            static final class AnonymousClass1 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object> {
                final /* synthetic */ boolean $selectionMode;
                final /* synthetic */ PreviewViewportState $viewport;
                int I$0;
                int I$1;
                long J$0;
                private /* synthetic */ Object L$0;
                Object L$1;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                AnonymousClass1(boolean z, PreviewViewportState previewViewportState, Continuation<? super AnonymousClass1> continuation) {
                    super(2, continuation);
                    this.$selectionMode = z;
                    this.$viewport = previewViewportState;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$selectionMode, this.$viewport, continuation);
                    anonymousClass1.L$0 = obj;
                    return anonymousClass1;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(AwaitPointerEventScope awaitPointerEventScope, Continuation<? super Unit> continuation) {
                    return ((AnonymousClass1) create(awaitPointerEventScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                /* JADX WARN: Code duplicated, block: B:101:0x010f A[SYNTHETIC] */
                /* JADX WARN: Code duplicated, block: B:102:0x0174 A[SYNTHETIC] */
                /* JADX WARN: Code duplicated, block: B:103:? A[LOOP:2: B:54:0x00fb->B:103:?, LOOP_END, SYNTHETIC] */
                /* JADX WARN: Code duplicated, block: B:56:0x0101  */
                /* JADX WARN: Code duplicated, block: B:60:0x0111 A[ADDED_TO_REGION] */
                /* JADX WARN: Code duplicated, block: B:63:0x0116  */
                /* JADX WARN: Code duplicated, block: B:66:0x012b  */
                /* JADX WARN: Code duplicated, block: B:68:0x013f  */
                /* JADX WARN: Code duplicated, block: B:70:0x0142 A[ADDED_TO_REGION] */
                /* JADX WARN: Code duplicated, block: B:71:0x0144  */
                /* JADX WARN: Code duplicated, block: B:73:0x014e  */
                /* JADX WARN: Code duplicated, block: B:76:0x0158 A[ADDED_TO_REGION] */
                /* JADX WARN: Code duplicated, block: B:77:0x015a  */
                /* JADX WARN: Code duplicated, block: B:80:0x016a A[LOOP:3: B:78:0x0164->B:80:0x016a, LOOP_END] */
                /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x006d -> B:21:0x0070). Please report as a decompilation issue!!! */
                /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                    jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
                    	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                    	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                    	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                    */
                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final java.lang.Object invokeSuspend(java.lang.Object r23) {
                    /*
                        Method dump skipped, instruction units count: 428
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.PreviewViewportKt.C19192.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
                }
            }

            @Override // androidx.compose.p000ui.input.pointer.PointerInputEventHandler
            public final Object invoke(PointerInputScope pointerInputScope, Continuation<? super Unit> continuation) {
                Object objAwaitEachGesture = ForEachGestureKt.awaitEachGesture(pointerInputScope, new AnonymousClass1(z, previewViewportState, null), continuation);
                return objAwaitEachGesture == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAwaitEachGesture : Unit.INSTANCE;
            }
        }), previewViewportState, new PointerInputEventHandler() { // from class: com.example.xie.workbench.PreviewViewportKt.previewGestures.3

            /* JADX INFO: renamed from: com.example.xie.workbench.PreviewViewportKt$previewGestures$3$1, reason: invalid class name */
            /* JADX INFO: compiled from: PreviewViewport.kt */
            @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
            @DebugMetadata(m454c = "com.example.xie.workbench.PreviewViewportKt$previewGestures$3$1", m455f = "PreviewViewport.kt", m456i = {0}, m457l = {151}, m458m = "invokeSuspend", m459n = {"$this$awaitPointerEventScope"}, m460s = {"L$0"})
            static final class AnonymousClass1 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object> {
                final /* synthetic */ PreviewViewportState $viewport;
                private /* synthetic */ Object L$0;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                AnonymousClass1(PreviewViewportState previewViewportState, Continuation<? super AnonymousClass1> continuation) {
                    super(2, continuation);
                    this.$viewport = previewViewportState;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$viewport, continuation);
                    anonymousClass1.L$0 = obj;
                    return anonymousClass1;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(AwaitPointerEventScope awaitPointerEventScope, Continuation<? super Unit> continuation) {
                    return ((AnonymousClass1) create(awaitPointerEventScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                /* JADX WARN: Code duplicated, block: B:11:0x002d A[RETURN] */
                /* JADX WARN: Code duplicated, block: B:14:0x0040  */
                /* JADX WARN: Code duplicated, block: B:17:0x0055  */
                /* JADX WARN: Code duplicated, block: B:19:0x006b  */
                /* JADX WARN: Code duplicated, block: B:20:0x006d  */
                /* JADX WARN: Code duplicated, block: B:26:0x0076  */
                /* JADX WARN: Code duplicated, block: B:29:0x00a8 A[LOOP:1: B:27:0x00a2->B:29:0x00a8, LOOP_END] */
                /* JADX WARN: Code duplicated, block: B:30:0x0071 A[SYNTHETIC] */
                /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x002b -> B:12:0x002e). Please report as a decompilation issue!!! */
                /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                    jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:15:0x004a
                    	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                    	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                    	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                    */
                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final java.lang.Object invokeSuspend(java.lang.Object r14) {
                    /*
                        r13 = this;
                        java.lang.Object r0 = r13.L$0
                        androidx.compose.ui.input.pointer.AwaitPointerEventScope r0 = (androidx.compose.p000ui.input.pointer.AwaitPointerEventScope) r0
                        java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                        int r2 = r13.label
                        r3 = 1
                        if (r2 == 0) goto L1b
                        if (r2 != r3) goto L13
                        kotlin.ResultKt.throwOnFailure(r14)
                        goto L2e
                    L13:
                        java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
                        java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
                        r13.<init>(r14)
                        throw r13
                    L1b:
                        kotlin.ResultKt.throwOnFailure(r14)
                    L1e:
                        androidx.compose.ui.input.pointer.PointerEventPass r14 = androidx.compose.p000ui.input.pointer.PointerEventPass.Initial
                        r2 = r13
                        kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                        r13.L$0 = r0
                        r13.label = r3
                        java.lang.Object r14 = r0.awaitPointerEvent(r14, r2)
                        if (r14 != r1) goto L2e
                        return r1
                    L2e:
                        androidx.compose.ui.input.pointer.PointerEvent r14 = (androidx.compose.p000ui.input.pointer.PointerEvent) r14
                        int r2 = r14.getType()
                        androidx.compose.ui.input.pointer.PointerEventType$Companion r4 = androidx.compose.p000ui.input.pointer.PointerEventType.INSTANCE
                        int r4 = r4.m6637getScroll7fucELk()
                        boolean r2 = androidx.compose.p000ui.input.pointer.PointerEventType.m6628equalsimpl0(r2, r4)
                        if (r2 == 0) goto L1e
                        java.util.List r2 = r14.getChanges()
                        java.lang.Iterable r2 = (java.lang.Iterable) r2
                        java.util.Iterator r2 = r2.iterator()
                    L4a:
                        boolean r4 = r2.hasNext()
                        r5 = 4294967295(0xffffffff, double:2.1219957905E-314)
                        if (r4 == 0) goto L71
                        java.lang.Object r4 = r2.next()
                        r7 = r4
                        androidx.compose.ui.input.pointer.PointerInputChange r7 = (androidx.compose.p000ui.input.pointer.PointerInputChange) r7
                        long r7 = r7.getScrollDelta()
                        long r7 = r7 & r5
                        int r7 = (int) r7
                        float r7 = java.lang.Float.intBitsToFloat(r7)
                        r8 = 0
                        int r7 = (r7 > r8 ? 1 : (r7 == r8 ? 0 : -1))
                        if (r7 != 0) goto L6d
                        r7 = r3
                        goto L6e
                    L6d:
                        r7 = 0
                    L6e:
                        if (r7 != 0) goto L4a
                        goto L72
                    L71:
                        r4 = 0
                    L72:
                        androidx.compose.ui.input.pointer.PointerInputChange r4 = (androidx.compose.p000ui.input.pointer.PointerInputChange) r4
                        if (r4 == 0) goto L1e
                        com.example.xie.workbench.PreviewViewportState r7 = r13.$viewport
                        long r8 = r4.getScrollDelta()
                        long r5 = r5 & r8
                        int r2 = (int) r5
                        float r2 = java.lang.Float.intBitsToFloat(r2)
                        float r8 = com.example.xie.workbench.PreviewViewportKt.previewWheelZoom(r2)
                        androidx.compose.ui.geometry.Offset$Companion r2 = androidx.compose.p000ui.geometry.Offset.INSTANCE
                        long r9 = r2.m5137getZeroF1C5BW0()
                        long r11 = r4.getPosition()
                        r7.m8623transform2x9bVx0(r8, r9, r11)
                        com.example.xie.workbench.PreviewViewportState r2 = r13.$viewport
                        r2.finishInteraction()
                        java.util.List r14 = r14.getChanges()
                        java.lang.Iterable r14 = (java.lang.Iterable) r14
                        java.util.Iterator r14 = r14.iterator()
                    La2:
                        boolean r2 = r14.hasNext()
                        if (r2 == 0) goto L1e
                        java.lang.Object r2 = r14.next()
                        androidx.compose.ui.input.pointer.PointerInputChange r2 = (androidx.compose.p000ui.input.pointer.PointerInputChange) r2
                        r2.consume()
                        goto La2
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.PreviewViewportKt.C19203.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
                }
            }

            @Override // androidx.compose.p000ui.input.pointer.PointerInputEventHandler
            public final Object invoke(PointerInputScope pointerInputScope, Continuation<? super Unit> continuation) {
                Object objAwaitPointerEventScope = pointerInputScope.awaitPointerEventScope(new AnonymousClass1(previewViewportState, null), continuation);
                return objAwaitPointerEventScope == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAwaitPointerEventScope : Unit.INSTANCE;
            }
        });
    }
}
