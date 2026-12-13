package com.example.xie.workbench.fonts;

import android.animation.ValueAnimator;
import android.content.ContentResolver;
import android.content.Context;
import android.database.ContentObserver;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.p000ui.Alignment;
import androidx.compose.p000ui.ComposedModifierKt;
import androidx.compose.p000ui.Modifier;
import androidx.compose.p000ui.geometry.Offset;
import androidx.compose.p000ui.geometry.Size;
import androidx.compose.p000ui.graphics.AndroidPath_androidKt;
import androidx.compose.p000ui.graphics.Brush;
import androidx.compose.p000ui.graphics.ClipOp;
import androidx.compose.p000ui.graphics.Color;
import androidx.compose.p000ui.graphics.ColorKt;
import androidx.compose.p000ui.graphics.Path;
import androidx.compose.p000ui.graphics.StrokeCap;
import androidx.compose.p000ui.graphics.StrokeJoin;
import androidx.compose.p000ui.graphics.drawscope.DrawContext;
import androidx.compose.p000ui.graphics.drawscope.DrawScope;
import androidx.compose.p000ui.graphics.drawscope.Stroke;
import androidx.compose.p000ui.layout.MeasurePolicy;
import androidx.compose.p000ui.node.ComposeUiNode;
import androidx.compose.p000ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p000ui.platform.TestTagKt;
import androidx.compose.p000ui.semantics.ProgressBarRangeInfo;
import androidx.compose.p000ui.semantics.SemanticsModifierKt;
import androidx.compose.p000ui.semantics.SemanticsPropertiesKt;
import androidx.compose.p000ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.p000ui.unit.C1364Dp;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.LocalLifecycleOwnerKt;
import com.example.xie.p003ui.theme.CloudColors;
import com.example.xie.workbench.localization.LocalizedUiKt;
import com.example.xie.workbench.localization.UiRuntime;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;
import org.bouncycastle.asn1.cmc.BodyPartID;
import org.bouncycastle.pqc.crypto.crystals.kyber.KyberEngine;
import org.opencv.videoio.Videoio;

/* JADX INFO: compiled from: AiGenerationVisuals.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000$\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\u001a9\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nH\u0001¢\u0006\u0002\u0010\u000b\u001a\u0015\u0010\f\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\bH\u0003¢\u0006\u0002\u0010\r¨\u0006\u000e²\u0006\n\u0010\u000f\u001a\u00020\nX\u008a\u008e\u0002"}, m444d2 = {"AiGenerationProgress", "", "visual", "Lcom/example/xie/workbench/fonts/AiGenerationVisualState;", "styleCount", "", NotificationCompat.CATEGORY_PROGRESS, "modifier", "Landroidx/compose/ui/Modifier;", "cancelling", "", "(Lcom/example/xie/workbench/fonts/AiGenerationVisualState;IILandroidx/compose/ui/Modifier;ZLandroidx/compose/runtime/Composer;II)V", "AiGenerationIcon", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V", "app", "animationsEnabled"}, m445k = 2, m446mv = {2, 2, 0}, m448xi = 48)
public final class AiGenerationVisualsKt {
    static final Unit AiGenerationIcon$lambda$21(Modifier modifier, int i, Composer composer, int i2) {
        AiGenerationIcon(modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit AiGenerationProgress$lambda$15(AiGenerationVisualState aiGenerationVisualState, int i, int i2, Modifier modifier, boolean z, int i3, int i4, Composer composer, int i5) {
        AiGenerationProgress(aiGenerationVisualState, i, i2, modifier, z, composer, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), i4);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0293  */
    /* JADX WARN: Code duplicated, block: B:103:0x029e  */
    /* JADX WARN: Code duplicated, block: B:107:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:108:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:111:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:112:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:115:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:116:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:119:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:120:0x02da  */
    /* JADX WARN: Code duplicated, block: B:123:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:127:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:130:0x0360  */
    /* JADX WARN: Code duplicated, block: B:133:0x036c  */
    /* JADX WARN: Code duplicated, block: B:134:0x0370  */
    /* JADX WARN: Code duplicated, block: B:137:0x03be  */
    /* JADX WARN: Code duplicated, block: B:138:0x03e2  */
    /* JADX WARN: Code duplicated, block: B:142:0x03ee  */
    /* JADX WARN: Code duplicated, block: B:145:0x045f  */
    /* JADX WARN: Code duplicated, block: B:147:0x0464  */
    /* JADX WARN: Code duplicated, block: B:150:0x0472  */
    /* JADX WARN: Code duplicated, block: B:152:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x006d  */
    /* JADX WARN: Code duplicated, block: B:38:0x0070  */
    /* JADX WARN: Code duplicated, block: B:40:0x0074  */
    /* JADX WARN: Code duplicated, block: B:42:0x007c  */
    /* JADX WARN: Code duplicated, block: B:43:0x007f  */
    /* JADX WARN: Code duplicated, block: B:48:0x008d  */
    /* JADX WARN: Code duplicated, block: B:49:0x008f  */
    /* JADX WARN: Code duplicated, block: B:52:0x0098 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:53:0x009a  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:62:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:65:0x011c  */
    /* JADX WARN: Code duplicated, block: B:67:0x0124  */
    /* JADX WARN: Code duplicated, block: B:70:0x0153  */
    /* JADX WARN: Code duplicated, block: B:71:0x0155  */
    /* JADX WARN: Code duplicated, block: B:74:0x0161  */
    /* JADX WARN: Code duplicated, block: B:75:0x0163  */
    /* JADX WARN: Code duplicated, block: B:78:0x016b  */
    /* JADX WARN: Code duplicated, block: B:82:0x0179  */
    /* JADX WARN: Code duplicated, block: B:85:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:88:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:89:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:92:0x024f  */
    /* JADX WARN: Code duplicated, block: B:93:0x0251  */
    /* JADX WARN: Code duplicated, block: B:96:0x0286  */
    /* JADX WARN: Code duplicated, block: B:97:0x0288  */
    public static final void AiGenerationProgress(final AiGenerationVisualState visual, final int i, final int i2, Modifier modifier, boolean z, Composer composer, final int i3, final int i4) {
        int i5;
        int i6;
        boolean z2;
        int i7;
        boolean z3;
        Composer composer2;
        final Modifier modifier2;
        final boolean z4;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Modifier modifier3;
        final ContentResolver contentResolver;
        Lifecycle lifecycle;
        Object objRememberedValue;
        final MutableState mutableState;
        boolean zChangedInstance;
        Object objRememberedValue2;
        int i8;
        boolean z5;
        int i9;
        boolean z6;
        boolean z7;
        AiGenerationVisualsKt$AiGenerationProgress$2$1 aiGenerationVisualsKt$AiGenerationProgress$2$1RememberedValue;
        boolean z8;
        int i10;
        Function0<ComposeUiNode> constructor;
        String str;
        final boolean z9;
        int i11;
        int i12;
        boolean z10;
        boolean z11;
        Object objRememberedValue3;
        MutableState mutableState2;
        Modifier modifierSemantics$default;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        Object objRememberedValue4;
        int i13;
        Modifier modifier4;
        boolean z17;
        Function0<ComposeUiNode> constructor2;
        Intrinsics.checkNotNullParameter(visual, "visual");
        Composer composerStartRestartGroup = composer.startRestartGroup(1599819640);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(AiGenerationProgress)N(visual,styleCount,progress,modifier,cancelling)59@2580L7,60@2642L7,61@2689L64,62@2785L399,62@2758L426,69@3251L360,69@3189L422,79@3616L2401:AiGenerationVisuals.kt#z4vgs6");
        if ((i3 & 6) == 0) {
            i5 = (composerStartRestartGroup.changed(visual) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= composerStartRestartGroup.changed(i) ? 32 : 16;
        }
        if ((i3 & KyberEngine.KyberPolyBytes) == 0) {
            i5 |= composerStartRestartGroup.changed(i2) ? 256 : 128;
        }
        int i14 = i4 & 8;
        if (i14 == 0) {
            if ((i3 & 3072) == 0) {
                i5 |= composerStartRestartGroup.changed(modifier) ? 2048 : 1024;
            }
            i6 = i4 & 16;
            if (i6 != 0) {
                if ((i3 & 24576) == 0) {
                    z2 = z;
                    if (composerStartRestartGroup.changed(z2)) {
                        i7 = 16384;
                    } else {
                        i7 = 8192;
                    }
                    i5 |= i7;
                }
                if ((i5 & 9363) != 9362) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (composerStartRestartGroup.shouldExecute(z3, i5 & 1)) {
                    if (i14 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier;
                    }
                    if (i6 != 0) {
                        z2 = false;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1599819640, i5, -1, "com.example.xie.workbench.fonts.AiGenerationProgress (AiGenerationVisuals.kt:58)");
                    }
                    ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object objConsume = composerStartRestartGroup.consume(localContext);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    contentResolver = ((Context) objConsume).getContentResolver();
                    ProvidableCompositionLocal<LifecycleOwner> localLifecycleOwner = LocalLifecycleOwnerKt.getLocalLifecycleOwner();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object objConsume2 = composerStartRestartGroup.consume(localLifecycleOwner);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    lifecycle = ((LifecycleOwner) objConsume2).getLifecycle();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -171608296, "CC(remember):AiGenerationVisuals.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(ValueAnimator.areAnimatorsEnabled()), null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    mutableState = (MutableState) objRememberedValue;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -171604889, "CC(remember):AiGenerationVisuals.kt#9igjgp");
                    zChangedInstance = composerStartRestartGroup.changedInstance(contentResolver);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (zChangedInstance || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new Function1() { // from class: com.example.xie.workbench.fonts.AiGenerationVisualsKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return AiGenerationVisualsKt.AiGenerationProgress$lambda$5$lambda$4(contentResolver, mutableState, (DisposableEffectScope) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    EffectsKt.DisposableEffect(contentResolver, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) objRememberedValue2, composerStartRestartGroup, 0);
                    Object[] objArr = {visual, lifecycle, Boolean.valueOf(AiGenerationProgress$lambda$1(mutableState)), Boolean.valueOf(z2)};
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -171590016, "CC(remember):AiGenerationVisuals.kt#9igjgp");
                    i8 = i5 & 57344;
                    if (i8 == 16384) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    boolean zChangedInstance2 = z5 | composerStartRestartGroup.changedInstance(lifecycle);
                    i9 = i5 & 14;
                    if (i9 == 4) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    z7 = zChangedInstance2 | z6;
                    aiGenerationVisualsKt$AiGenerationProgress$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!z7 || aiGenerationVisualsKt$AiGenerationProgress$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                        z8 = z2;
                        i10 = 0;
                        aiGenerationVisualsKt$AiGenerationProgress$2$1RememberedValue = new AiGenerationVisualsKt$AiGenerationProgress$2$1(z8, lifecycle, mutableState, visual, null);
                        composerStartRestartGroup.updateRememberedValue(aiGenerationVisualsKt$AiGenerationProgress$2$1RememberedValue);
                    } else {
                        z8 = z2;
                        i10 = 0;
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    EffectsKt.LaunchedEffect(objArr, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) aiGenerationVisualsKt$AiGenerationProgress$2$1RememberedValue, composerStartRestartGroup, i10);
                    Modifier modifierTestTag = TestTagKt.testTag(modifier3, "ai_generation_running");
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(8.0f));
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_4, Alignment.INSTANCE.getStart(), composerStartRestartGroup, 6);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, i10));
                    CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierTestTag);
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
                    Updater.m4644setimpl(composerM4636constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4644setimpl(composerM4636constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m4640initimpl(composerM4636constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m4642reconcileimpl(composerM4636constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m4644setimpl(composerM4636constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -371144495, "C81@3891L146,84@4039L1595,81@3803L1831,109@5643L368:AiGenerationVisuals.kt#z4vgs6");
                    UiRuntime uiRuntime = UiRuntime.INSTANCE;
                    if (z8) {
                        str = "正在取消生成...";
                    } else {
                        str = "AI生成中...";
                    }
                    final String strText = uiRuntime.text(str);
                    z9 = z8;
                    Modifier modifierTestTag2 = TestTagKt.testTag(SizeKt.m1479height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), C1364Dp.m8149constructorimpl(8.0f)), "ai_generation_progress");
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1234956820, "CC(remember):AiGenerationVisuals.kt#9igjgp");
                    boolean zChanged = composerStartRestartGroup.changed(strText);
                    i11 = i5;
                    i12 = i11 & 896;
                    if (i12 == 256) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    z11 = zChanged | z10;
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (z11) {
                        mutableState2 = mutableState;
                    } else {
                        mutableState2 = mutableState;
                        if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        modifierSemantics$default = SemanticsModifierKt.semantics$default(modifierTestTag2, false, (Function1) objRememberedValue3, 1, null);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1234963005, "CC(remember):AiGenerationVisuals.kt#9igjgp");
                        if (i9 == 4) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        if ((i11 & 112) == 32) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        boolean z18 = z12 | z13;
                        if (i12 == 256) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        boolean z19 = z18 | z14;
                        if (i8 == 16384) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        z16 = z19 | z15;
                        objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                        if (!z16 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                            final MutableState mutableState3 = mutableState2;
                            i13 = -1159599143;
                            modifier4 = modifierSemantics$default;
                            Function1 function1 = new Function1() { // from class: com.example.xie.workbench.fonts.AiGenerationVisualsKt$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return AiGenerationVisualsKt.AiGenerationProgress$lambda$14$lambda$12$lambda$11(visual, i, i2, mutableState3, z9, (DrawScope) obj);
                                }
                            };
                            z17 = z9;
                            composerStartRestartGroup.updateRememberedValue(function1);
                            objRememberedValue4 = function1;
                        } else {
                            modifier4 = modifierSemantics$default;
                            z17 = z9;
                            i13 = -1159599143;
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        CanvasKt.Canvas(modifier4, (Function1) objRememberedValue4, composerStartRestartGroup, 0);
                        Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                        Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_5 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(6.0f));
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        Modifier.Companion companion = Modifier.INSTANCE;
                        MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_5, centerVertically, composerStartRestartGroup, 54);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, i13, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                        CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
                        constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(constructor2);
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        Composer composerM4636constructorimpl2 = Updater.m4636constructorimpl(composerStartRestartGroup);
                        Updater.m4644setimpl(composerM4636constructorimpl2, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4644setimpl(composerM4636constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m4640initimpl(composerM4636constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m4642reconcileimpl(composerM4636constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m4644setimpl(composerM4636constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -992689328, "C111@5917L10,111@5852L149:AiGenerationVisuals.kt#z4vgs6");
                        if (z17) {
                            composerStartRestartGroup.startReplaceGroup(-998407868);
                        } else {
                            composerStartRestartGroup.startReplaceGroup(-586211262);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "110@5771L68");
                            AiGenerationIcon(TestTagKt.testTag(SizeKt.m1493size3ABfNKs(Modifier.INSTANCE, C1364Dp.m8149constructorimpl(24.0f)), "ai_generation_icon"), composerStartRestartGroup, 6);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        String str2 = z17 ? "正在取消生成..." : "AI生成中...";
                        composer2 = composerStartRestartGroup;
                        modifier2 = modifier3;
                        LocalizedUiKt.m8673UiTextIbK3jfQ(str2, TestTagKt.testTag(Modifier.INSTANCE, "ai_generation_status"), CloudColors.INSTANCE.m8557getInk0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, MaterialTheme.$stable).getTitleSmall(), false, composer2, Videoio.CAP_PROP_XI_DECIMATION_VERTICAL, 0, 196600);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        z4 = z17;
                    }
                    objRememberedValue3 = new Function1() { // from class: com.example.xie.workbench.fonts.AiGenerationVisualsKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return AiGenerationVisualsKt.AiGenerationProgress$lambda$14$lambda$8$lambda$7(strText, i2, (SemanticsPropertyReceiver) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    modifierSemantics$default = SemanticsModifierKt.semantics$default(modifierTestTag2, false, (Function1) objRememberedValue3, 1, null);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1234963005, "CC(remember):AiGenerationVisuals.kt#9igjgp");
                    if (i9 == 4) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    if ((i11 & 112) == 32) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    boolean z110 = z12 | z13;
                    if (i12 == 256) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    boolean z111 = z110 | z14;
                    if (i8 == 16384) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    z16 = z111 | z15;
                    objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                    if (z16) {
                        final MutableState mutableState4 = mutableState2;
                        i13 = -1159599143;
                        modifier4 = modifierSemantics$default;
                        Function1 function2 = new Function1() { // from class: com.example.xie.workbench.fonts.AiGenerationVisualsKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return AiGenerationVisualsKt.AiGenerationProgress$lambda$14$lambda$12$lambda$11(visual, i, i2, mutableState4, z9, (DrawScope) obj);
                            }
                        };
                        z17 = z9;
                        composerStartRestartGroup.updateRememberedValue(function2);
                        objRememberedValue4 = function2;
                    } else {
                        final MutableState mutableState5 = mutableState2;
                        i13 = -1159599143;
                        modifier4 = modifierSemantics$default;
                        Function1 function3 = new Function1() { // from class: com.example.xie.workbench.fonts.AiGenerationVisualsKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return AiGenerationVisualsKt.AiGenerationProgress$lambda$14$lambda$12$lambda$11(visual, i, i2, mutableState5, z9, (DrawScope) obj);
                            }
                        };
                        z17 = z9;
                        composerStartRestartGroup.updateRememberedValue(function3);
                        objRememberedValue4 = function3;
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    CanvasKt.Canvas(modifier4, (Function1) objRememberedValue4, composerStartRestartGroup, 0);
                    Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_6 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(6.0f));
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    Modifier.Companion companion2 = Modifier.INSTANCE;
                    MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_6, centerVertically2, composerStartRestartGroup, 54);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, i13, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion2);
                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor2);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    Composer composerM4636constructorimpl3 = Updater.m4636constructorimpl(composerStartRestartGroup);
                    Updater.m4644setimpl(composerM4636constructorimpl3, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4644setimpl(composerM4636constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m4640initimpl(composerM4636constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m4642reconcileimpl(composerM4636constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m4644setimpl(composerM4636constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -992689328, "C111@5917L10,111@5852L149:AiGenerationVisuals.kt#z4vgs6");
                    if (z17) {
                        composerStartRestartGroup.startReplaceGroup(-586211262);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "110@5771L68");
                        AiGenerationIcon(TestTagKt.testTag(SizeKt.m1493size3ABfNKs(Modifier.INSTANCE, C1364Dp.m8149constructorimpl(24.0f)), "ai_generation_icon"), composerStartRestartGroup, 6);
                    } else {
                        composerStartRestartGroup.startReplaceGroup(-998407868);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    if (z17) {
                    }
                    composer2 = composerStartRestartGroup;
                    modifier2 = modifier3;
                    LocalizedUiKt.m8673UiTextIbK3jfQ(str2, TestTagKt.testTag(Modifier.INSTANCE, "ai_generation_status"), CloudColors.INSTANCE.m8557getInk0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, MaterialTheme.$stable).getTitleSmall(), false, composer2, Videoio.CAP_PROP_XI_DECIMATION_VERTICAL, 0, 196600);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    z4 = z17;
                } else {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    modifier2 = modifier;
                    z4 = z2;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.fonts.AiGenerationVisualsKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return AiGenerationVisualsKt.AiGenerationProgress$lambda$15(visual, i, i2, modifier2, z4, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i5 |= 24576;
            z2 = z;
            if ((i5 & 9363) != 9362) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (composerStartRestartGroup.shouldExecute(z3, i5 & 1)) {
                if (i14 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier;
                }
                if (i6 != 0) {
                    z2 = false;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1599819640, i5, -1, "com.example.xie.workbench.fonts.AiGenerationProgress (AiGenerationVisuals.kt:58)");
                }
                ProvidableCompositionLocal<Context> localContext2 = AndroidCompositionLocals_androidKt.getLocalContext();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume3 = composerStartRestartGroup.consume(localContext2);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                contentResolver = ((Context) objConsume3).getContentResolver();
                ProvidableCompositionLocal<LifecycleOwner> localLifecycleOwner2 = LocalLifecycleOwnerKt.getLocalLifecycleOwner();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume4 = composerStartRestartGroup.consume(localLifecycleOwner2);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                lifecycle = ((LifecycleOwner) objConsume4).getLifecycle();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -171608296, "CC(remember):AiGenerationVisuals.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(ValueAnimator.areAnimatorsEnabled()), null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                mutableState = (MutableState) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -171604889, "CC(remember):AiGenerationVisuals.kt#9igjgp");
                zChangedInstance = composerStartRestartGroup.changedInstance(contentResolver);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance) {
                    objRememberedValue2 = new Function1() { // from class: com.example.xie.workbench.fonts.AiGenerationVisualsKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return AiGenerationVisualsKt.AiGenerationProgress$lambda$5$lambda$4(contentResolver, mutableState, (DisposableEffectScope) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                } else {
                    objRememberedValue2 = new Function1() { // from class: com.example.xie.workbench.fonts.AiGenerationVisualsKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return AiGenerationVisualsKt.AiGenerationProgress$lambda$5$lambda$4(contentResolver, mutableState, (DisposableEffectScope) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                EffectsKt.DisposableEffect(contentResolver, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) objRememberedValue2, composerStartRestartGroup, 0);
                Object[] objArr2 = {visual, lifecycle, Boolean.valueOf(AiGenerationProgress$lambda$1(mutableState)), Boolean.valueOf(z2)};
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -171590016, "CC(remember):AiGenerationVisuals.kt#9igjgp");
                i8 = i5 & 57344;
                if (i8 == 16384) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                boolean zChangedInstance3 = z5 | composerStartRestartGroup.changedInstance(lifecycle);
                i9 = i5 & 14;
                if (i9 == 4) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                z7 = zChangedInstance3 | z6;
                aiGenerationVisualsKt$AiGenerationProgress$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (z7) {
                    z8 = z2;
                    i10 = 0;
                    aiGenerationVisualsKt$AiGenerationProgress$2$1RememberedValue = new AiGenerationVisualsKt$AiGenerationProgress$2$1(z8, lifecycle, mutableState, visual, null);
                    composerStartRestartGroup.updateRememberedValue(aiGenerationVisualsKt$AiGenerationProgress$2$1RememberedValue);
                } else {
                    z8 = z2;
                    i10 = 0;
                    aiGenerationVisualsKt$AiGenerationProgress$2$1RememberedValue = new AiGenerationVisualsKt$AiGenerationProgress$2$1(z8, lifecycle, mutableState, visual, null);
                    composerStartRestartGroup.updateRememberedValue(aiGenerationVisualsKt$AiGenerationProgress$2$1RememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                EffectsKt.LaunchedEffect(objArr2, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) aiGenerationVisualsKt$AiGenerationProgress$2$1RememberedValue, composerStartRestartGroup, i10);
                Modifier modifierTestTag3 = TestTagKt.testTag(modifier3, "ai_generation_running");
                Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_7 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(8.0f));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_7, Alignment.INSTANCE.getStart(), composerStartRestartGroup, 6);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, i10));
                CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierTestTag3);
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
                Updater.m4644setimpl(composerM4636constructorimpl4, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4644setimpl(composerM4636constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4640initimpl(composerM4636constructorimpl4, Integer.valueOf(iHashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4642reconcileimpl(composerM4636constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4644setimpl(composerM4636constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -371144495, "C81@3891L146,84@4039L1595,81@3803L1831,109@5643L368:AiGenerationVisuals.kt#z4vgs6");
                UiRuntime uiRuntime2 = UiRuntime.INSTANCE;
                if (z8) {
                    str = "正在取消生成...";
                } else {
                    str = "AI生成中...";
                }
                final String strText2 = uiRuntime2.text(str);
                z9 = z8;
                Modifier modifierTestTag4 = TestTagKt.testTag(SizeKt.m1479height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), C1364Dp.m8149constructorimpl(8.0f)), "ai_generation_progress");
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1234956820, "CC(remember):AiGenerationVisuals.kt#9igjgp");
                boolean zChanged2 = composerStartRestartGroup.changed(strText2);
                i11 = i5;
                i12 = i11 & 896;
                if (i12 == 256) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                z11 = zChanged2 | z10;
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (z11) {
                    mutableState2 = mutableState;
                    if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    modifierSemantics$default = SemanticsModifierKt.semantics$default(modifierTestTag4, false, (Function1) objRememberedValue3, 1, null);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1234963005, "CC(remember):AiGenerationVisuals.kt#9igjgp");
                    if (i9 == 4) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    if ((i11 & 112) == 32) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    boolean z112 = z12 | z13;
                    if (i12 == 256) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    boolean z113 = z112 | z14;
                    if (i8 == 16384) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    z16 = z113 | z15;
                    objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                    if (z16) {
                        final MutableState mutableState6 = mutableState2;
                        i13 = -1159599143;
                        modifier4 = modifierSemantics$default;
                        Function1 function4 = new Function1() { // from class: com.example.xie.workbench.fonts.AiGenerationVisualsKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return AiGenerationVisualsKt.AiGenerationProgress$lambda$14$lambda$12$lambda$11(visual, i, i2, mutableState6, z9, (DrawScope) obj);
                            }
                        };
                        z17 = z9;
                        composerStartRestartGroup.updateRememberedValue(function4);
                        objRememberedValue4 = function4;
                    } else {
                        final MutableState mutableState7 = mutableState2;
                        i13 = -1159599143;
                        modifier4 = modifierSemantics$default;
                        Function1 function5 = new Function1() { // from class: com.example.xie.workbench.fonts.AiGenerationVisualsKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return AiGenerationVisualsKt.AiGenerationProgress$lambda$14$lambda$12$lambda$11(visual, i, i2, mutableState7, z9, (DrawScope) obj);
                            }
                        };
                        z17 = z9;
                        composerStartRestartGroup.updateRememberedValue(function5);
                        objRememberedValue4 = function5;
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    CanvasKt.Canvas(modifier4, (Function1) objRememberedValue4, composerStartRestartGroup, 0);
                    Alignment.Vertical centerVertically3 = Alignment.INSTANCE.getCenterVertically();
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_8 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(6.0f));
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    Modifier.Companion companion3 = Modifier.INSTANCE;
                    MeasurePolicy measurePolicyRowMeasurePolicy3 = RowKt.rowMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_8, centerVertically3, composerStartRestartGroup, 54);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, i13, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap5 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion3);
                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor2);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    Composer composerM4636constructorimpl5 = Updater.m4636constructorimpl(composerStartRestartGroup);
                    Updater.m4644setimpl(composerM4636constructorimpl5, measurePolicyRowMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4644setimpl(composerM4636constructorimpl5, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m4640initimpl(composerM4636constructorimpl5, Integer.valueOf(iHashCode5), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m4642reconcileimpl(composerM4636constructorimpl5, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m4644setimpl(composerM4636constructorimpl5, modifierMaterializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance3 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -992689328, "C111@5917L10,111@5852L149:AiGenerationVisuals.kt#z4vgs6");
                    if (z17) {
                        composerStartRestartGroup.startReplaceGroup(-586211262);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "110@5771L68");
                        AiGenerationIcon(TestTagKt.testTag(SizeKt.m1493size3ABfNKs(Modifier.INSTANCE, C1364Dp.m8149constructorimpl(24.0f)), "ai_generation_icon"), composerStartRestartGroup, 6);
                    } else {
                        composerStartRestartGroup.startReplaceGroup(-998407868);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    if (z17) {
                    }
                    composer2 = composerStartRestartGroup;
                    modifier2 = modifier3;
                    LocalizedUiKt.m8673UiTextIbK3jfQ(str2, TestTagKt.testTag(Modifier.INSTANCE, "ai_generation_status"), CloudColors.INSTANCE.m8557getInk0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, MaterialTheme.$stable).getTitleSmall(), false, composer2, Videoio.CAP_PROP_XI_DECIMATION_VERTICAL, 0, 196600);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    z4 = z17;
                } else {
                    mutableState2 = mutableState;
                }
                objRememberedValue3 = new Function1() { // from class: com.example.xie.workbench.fonts.AiGenerationVisualsKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return AiGenerationVisualsKt.AiGenerationProgress$lambda$14$lambda$8$lambda$7(strText2, i2, (SemanticsPropertyReceiver) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                modifierSemantics$default = SemanticsModifierKt.semantics$default(modifierTestTag4, false, (Function1) objRememberedValue3, 1, null);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1234963005, "CC(remember):AiGenerationVisuals.kt#9igjgp");
                if (i9 == 4) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                if ((i11 & 112) == 32) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                boolean z114 = z12 | z13;
                if (i12 == 256) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                boolean z115 = z114 | z14;
                if (i8 == 16384) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                z16 = z115 | z15;
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (z16) {
                    final MutableState mutableState8 = mutableState2;
                    i13 = -1159599143;
                    modifier4 = modifierSemantics$default;
                    Function1 function6 = new Function1() { // from class: com.example.xie.workbench.fonts.AiGenerationVisualsKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return AiGenerationVisualsKt.AiGenerationProgress$lambda$14$lambda$12$lambda$11(visual, i, i2, mutableState8, z9, (DrawScope) obj);
                        }
                    };
                    z17 = z9;
                    composerStartRestartGroup.updateRememberedValue(function6);
                    objRememberedValue4 = function6;
                } else {
                    final MutableState mutableState9 = mutableState2;
                    i13 = -1159599143;
                    modifier4 = modifierSemantics$default;
                    Function1 function7 = new Function1() { // from class: com.example.xie.workbench.fonts.AiGenerationVisualsKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return AiGenerationVisualsKt.AiGenerationProgress$lambda$14$lambda$12$lambda$11(visual, i, i2, mutableState9, z9, (DrawScope) obj);
                        }
                    };
                    z17 = z9;
                    composerStartRestartGroup.updateRememberedValue(function7);
                    objRememberedValue4 = function7;
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                CanvasKt.Canvas(modifier4, (Function1) objRememberedValue4, composerStartRestartGroup, 0);
                Alignment.Vertical centerVertically4 = Alignment.INSTANCE.getCenterVertically();
                Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_9 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(6.0f));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Modifier.Companion companion4 = Modifier.INSTANCE;
                MeasurePolicy measurePolicyRowMeasurePolicy4 = RowKt.rowMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_9, centerVertically4, composerStartRestartGroup, 54);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, i13, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap6 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier6 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion4);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor2);
                } else {
                    composerStartRestartGroup.useNode();
                }
                Composer composerM4636constructorimpl6 = Updater.m4636constructorimpl(composerStartRestartGroup);
                Updater.m4644setimpl(composerM4636constructorimpl6, measurePolicyRowMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4644setimpl(composerM4636constructorimpl6, currentCompositionLocalMap6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4640initimpl(composerM4636constructorimpl6, Integer.valueOf(iHashCode6), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4642reconcileimpl(composerM4636constructorimpl6, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4644setimpl(composerM4636constructorimpl6, modifierMaterializeModifier6, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance4 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -992689328, "C111@5917L10,111@5852L149:AiGenerationVisuals.kt#z4vgs6");
                if (z17) {
                    composerStartRestartGroup.startReplaceGroup(-586211262);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "110@5771L68");
                    AiGenerationIcon(TestTagKt.testTag(SizeKt.m1493size3ABfNKs(Modifier.INSTANCE, C1364Dp.m8149constructorimpl(24.0f)), "ai_generation_icon"), composerStartRestartGroup, 6);
                } else {
                    composerStartRestartGroup.startReplaceGroup(-998407868);
                }
                composerStartRestartGroup.endReplaceGroup();
                if (z17) {
                }
                composer2 = composerStartRestartGroup;
                modifier2 = modifier3;
                LocalizedUiKt.m8673UiTextIbK3jfQ(str2, TestTagKt.testTag(Modifier.INSTANCE, "ai_generation_status"), CloudColors.INSTANCE.m8557getInk0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, MaterialTheme.$stable).getTitleSmall(), false, composer2, Videoio.CAP_PROP_XI_DECIMATION_VERTICAL, 0, 196600);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z4 = z17;
            } else {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                modifier2 = modifier;
                z4 = z2;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.fonts.AiGenerationVisualsKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return AiGenerationVisualsKt.AiGenerationProgress$lambda$15(visual, i, i2, modifier2, z4, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i5 |= 3072;
        i6 = i4 & 16;
        if (i6 != 0) {
            if ((i3 & 24576) == 0) {
                z2 = z;
                if (composerStartRestartGroup.changed(z2)) {
                    i7 = 16384;
                } else {
                    i7 = 8192;
                }
                i5 |= i7;
            }
            if ((i5 & 9363) != 9362) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (composerStartRestartGroup.shouldExecute(z3, i5 & 1)) {
                if (i14 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier;
                }
                if (i6 != 0) {
                    z2 = false;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1599819640, i5, -1, "com.example.xie.workbench.fonts.AiGenerationProgress (AiGenerationVisuals.kt:58)");
                }
                ProvidableCompositionLocal<Context> localContext3 = AndroidCompositionLocals_androidKt.getLocalContext();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume5 = composerStartRestartGroup.consume(localContext3);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                contentResolver = ((Context) objConsume5).getContentResolver();
                ProvidableCompositionLocal<LifecycleOwner> localLifecycleOwner3 = LocalLifecycleOwnerKt.getLocalLifecycleOwner();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume6 = composerStartRestartGroup.consume(localLifecycleOwner3);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                lifecycle = ((LifecycleOwner) objConsume6).getLifecycle();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -171608296, "CC(remember):AiGenerationVisuals.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(ValueAnimator.areAnimatorsEnabled()), null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                mutableState = (MutableState) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -171604889, "CC(remember):AiGenerationVisuals.kt#9igjgp");
                zChangedInstance = composerStartRestartGroup.changedInstance(contentResolver);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance) {
                    objRememberedValue2 = new Function1() { // from class: com.example.xie.workbench.fonts.AiGenerationVisualsKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return AiGenerationVisualsKt.AiGenerationProgress$lambda$5$lambda$4(contentResolver, mutableState, (DisposableEffectScope) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                } else {
                    objRememberedValue2 = new Function1() { // from class: com.example.xie.workbench.fonts.AiGenerationVisualsKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return AiGenerationVisualsKt.AiGenerationProgress$lambda$5$lambda$4(contentResolver, mutableState, (DisposableEffectScope) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                EffectsKt.DisposableEffect(contentResolver, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) objRememberedValue2, composerStartRestartGroup, 0);
                Object[] objArr3 = {visual, lifecycle, Boolean.valueOf(AiGenerationProgress$lambda$1(mutableState)), Boolean.valueOf(z2)};
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -171590016, "CC(remember):AiGenerationVisuals.kt#9igjgp");
                i8 = i5 & 57344;
                if (i8 == 16384) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                boolean zChangedInstance4 = z5 | composerStartRestartGroup.changedInstance(lifecycle);
                i9 = i5 & 14;
                if (i9 == 4) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                z7 = zChangedInstance4 | z6;
                aiGenerationVisualsKt$AiGenerationProgress$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (z7) {
                    z8 = z2;
                    i10 = 0;
                    aiGenerationVisualsKt$AiGenerationProgress$2$1RememberedValue = new AiGenerationVisualsKt$AiGenerationProgress$2$1(z8, lifecycle, mutableState, visual, null);
                    composerStartRestartGroup.updateRememberedValue(aiGenerationVisualsKt$AiGenerationProgress$2$1RememberedValue);
                } else {
                    z8 = z2;
                    i10 = 0;
                    aiGenerationVisualsKt$AiGenerationProgress$2$1RememberedValue = new AiGenerationVisualsKt$AiGenerationProgress$2$1(z8, lifecycle, mutableState, visual, null);
                    composerStartRestartGroup.updateRememberedValue(aiGenerationVisualsKt$AiGenerationProgress$2$1RememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                EffectsKt.LaunchedEffect(objArr3, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) aiGenerationVisualsKt$AiGenerationProgress$2$1RememberedValue, composerStartRestartGroup, i10);
                Modifier modifierTestTag5 = TestTagKt.testTag(modifier3, "ai_generation_running");
                Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_10 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(8.0f));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_10, Alignment.INSTANCE.getStart(), composerStartRestartGroup, 6);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, i10));
                CompositionLocalMap currentCompositionLocalMap7 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier7 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierTestTag5);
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
                Updater.m4644setimpl(composerM4636constructorimpl7, measurePolicyColumnMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4644setimpl(composerM4636constructorimpl7, currentCompositionLocalMap7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4640initimpl(composerM4636constructorimpl7, Integer.valueOf(iHashCode7), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4642reconcileimpl(composerM4636constructorimpl7, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4644setimpl(composerM4636constructorimpl7, modifierMaterializeModifier7, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -371144495, "C81@3891L146,84@4039L1595,81@3803L1831,109@5643L368:AiGenerationVisuals.kt#z4vgs6");
                UiRuntime uiRuntime3 = UiRuntime.INSTANCE;
                if (z8) {
                    str = "正在取消生成...";
                } else {
                    str = "AI生成中...";
                }
                final String strText3 = uiRuntime3.text(str);
                z9 = z8;
                Modifier modifierTestTag6 = TestTagKt.testTag(SizeKt.m1479height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), C1364Dp.m8149constructorimpl(8.0f)), "ai_generation_progress");
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1234956820, "CC(remember):AiGenerationVisuals.kt#9igjgp");
                boolean zChanged3 = composerStartRestartGroup.changed(strText3);
                i11 = i5;
                i12 = i11 & 896;
                if (i12 == 256) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                z11 = zChanged3 | z10;
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (z11) {
                    mutableState2 = mutableState;
                    if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    modifierSemantics$default = SemanticsModifierKt.semantics$default(modifierTestTag6, false, (Function1) objRememberedValue3, 1, null);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1234963005, "CC(remember):AiGenerationVisuals.kt#9igjgp");
                    if (i9 == 4) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    if ((i11 & 112) == 32) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    boolean z116 = z12 | z13;
                    if (i12 == 256) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    boolean z117 = z116 | z14;
                    if (i8 == 16384) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    z16 = z117 | z15;
                    objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                    if (z16) {
                        final MutableState mutableState10 = mutableState2;
                        i13 = -1159599143;
                        modifier4 = modifierSemantics$default;
                        Function1 function8 = new Function1() { // from class: com.example.xie.workbench.fonts.AiGenerationVisualsKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return AiGenerationVisualsKt.AiGenerationProgress$lambda$14$lambda$12$lambda$11(visual, i, i2, mutableState10, z9, (DrawScope) obj);
                            }
                        };
                        z17 = z9;
                        composerStartRestartGroup.updateRememberedValue(function8);
                        objRememberedValue4 = function8;
                    } else {
                        final MutableState mutableState11 = mutableState2;
                        i13 = -1159599143;
                        modifier4 = modifierSemantics$default;
                        Function1 function9 = new Function1() { // from class: com.example.xie.workbench.fonts.AiGenerationVisualsKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return AiGenerationVisualsKt.AiGenerationProgress$lambda$14$lambda$12$lambda$11(visual, i, i2, mutableState11, z9, (DrawScope) obj);
                            }
                        };
                        z17 = z9;
                        composerStartRestartGroup.updateRememberedValue(function9);
                        objRememberedValue4 = function9;
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    CanvasKt.Canvas(modifier4, (Function1) objRememberedValue4, composerStartRestartGroup, 0);
                    Alignment.Vertical centerVertically5 = Alignment.INSTANCE.getCenterVertically();
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_11 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(6.0f));
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    Modifier.Companion companion5 = Modifier.INSTANCE;
                    MeasurePolicy measurePolicyRowMeasurePolicy5 = RowKt.rowMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_11, centerVertically5, composerStartRestartGroup, 54);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, i13, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode8 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap8 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier8 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion5);
                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor2);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    Composer composerM4636constructorimpl8 = Updater.m4636constructorimpl(composerStartRestartGroup);
                    Updater.m4644setimpl(composerM4636constructorimpl8, measurePolicyRowMeasurePolicy5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4644setimpl(composerM4636constructorimpl8, currentCompositionLocalMap8, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m4640initimpl(composerM4636constructorimpl8, Integer.valueOf(iHashCode8), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m4642reconcileimpl(composerM4636constructorimpl8, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m4644setimpl(composerM4636constructorimpl8, modifierMaterializeModifier8, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance5 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -992689328, "C111@5917L10,111@5852L149:AiGenerationVisuals.kt#z4vgs6");
                    if (z17) {
                        composerStartRestartGroup.startReplaceGroup(-586211262);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "110@5771L68");
                        AiGenerationIcon(TestTagKt.testTag(SizeKt.m1493size3ABfNKs(Modifier.INSTANCE, C1364Dp.m8149constructorimpl(24.0f)), "ai_generation_icon"), composerStartRestartGroup, 6);
                    } else {
                        composerStartRestartGroup.startReplaceGroup(-998407868);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    if (z17) {
                    }
                    composer2 = composerStartRestartGroup;
                    modifier2 = modifier3;
                    LocalizedUiKt.m8673UiTextIbK3jfQ(str2, TestTagKt.testTag(Modifier.INSTANCE, "ai_generation_status"), CloudColors.INSTANCE.m8557getInk0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, MaterialTheme.$stable).getTitleSmall(), false, composer2, Videoio.CAP_PROP_XI_DECIMATION_VERTICAL, 0, 196600);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    z4 = z17;
                } else {
                    mutableState2 = mutableState;
                }
                objRememberedValue3 = new Function1() { // from class: com.example.xie.workbench.fonts.AiGenerationVisualsKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return AiGenerationVisualsKt.AiGenerationProgress$lambda$14$lambda$8$lambda$7(strText3, i2, (SemanticsPropertyReceiver) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                modifierSemantics$default = SemanticsModifierKt.semantics$default(modifierTestTag6, false, (Function1) objRememberedValue3, 1, null);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1234963005, "CC(remember):AiGenerationVisuals.kt#9igjgp");
                if (i9 == 4) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                if ((i11 & 112) == 32) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                boolean z118 = z12 | z13;
                if (i12 == 256) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                boolean z119 = z118 | z14;
                if (i8 == 16384) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                z16 = z119 | z15;
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (z16) {
                    final MutableState mutableState12 = mutableState2;
                    i13 = -1159599143;
                    modifier4 = modifierSemantics$default;
                    Function1 function10 = new Function1() { // from class: com.example.xie.workbench.fonts.AiGenerationVisualsKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return AiGenerationVisualsKt.AiGenerationProgress$lambda$14$lambda$12$lambda$11(visual, i, i2, mutableState12, z9, (DrawScope) obj);
                        }
                    };
                    z17 = z9;
                    composerStartRestartGroup.updateRememberedValue(function10);
                    objRememberedValue4 = function10;
                } else {
                    final MutableState mutableState13 = mutableState2;
                    i13 = -1159599143;
                    modifier4 = modifierSemantics$default;
                    Function1 function11 = new Function1() { // from class: com.example.xie.workbench.fonts.AiGenerationVisualsKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return AiGenerationVisualsKt.AiGenerationProgress$lambda$14$lambda$12$lambda$11(visual, i, i2, mutableState13, z9, (DrawScope) obj);
                        }
                    };
                    z17 = z9;
                    composerStartRestartGroup.updateRememberedValue(function11);
                    objRememberedValue4 = function11;
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                CanvasKt.Canvas(modifier4, (Function1) objRememberedValue4, composerStartRestartGroup, 0);
                Alignment.Vertical centerVertically6 = Alignment.INSTANCE.getCenterVertically();
                Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_12 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(6.0f));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Modifier.Companion companion6 = Modifier.INSTANCE;
                MeasurePolicy measurePolicyRowMeasurePolicy6 = RowKt.rowMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_12, centerVertically6, composerStartRestartGroup, 54);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, i13, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode9 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap9 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier9 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion6);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor2);
                } else {
                    composerStartRestartGroup.useNode();
                }
                Composer composerM4636constructorimpl9 = Updater.m4636constructorimpl(composerStartRestartGroup);
                Updater.m4644setimpl(composerM4636constructorimpl9, measurePolicyRowMeasurePolicy6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4644setimpl(composerM4636constructorimpl9, currentCompositionLocalMap9, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4640initimpl(composerM4636constructorimpl9, Integer.valueOf(iHashCode9), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4642reconcileimpl(composerM4636constructorimpl9, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4644setimpl(composerM4636constructorimpl9, modifierMaterializeModifier9, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance6 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -992689328, "C111@5917L10,111@5852L149:AiGenerationVisuals.kt#z4vgs6");
                if (z17) {
                    composerStartRestartGroup.startReplaceGroup(-586211262);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "110@5771L68");
                    AiGenerationIcon(TestTagKt.testTag(SizeKt.m1493size3ABfNKs(Modifier.INSTANCE, C1364Dp.m8149constructorimpl(24.0f)), "ai_generation_icon"), composerStartRestartGroup, 6);
                } else {
                    composerStartRestartGroup.startReplaceGroup(-998407868);
                }
                composerStartRestartGroup.endReplaceGroup();
                if (z17) {
                }
                composer2 = composerStartRestartGroup;
                modifier2 = modifier3;
                LocalizedUiKt.m8673UiTextIbK3jfQ(str2, TestTagKt.testTag(Modifier.INSTANCE, "ai_generation_status"), CloudColors.INSTANCE.m8557getInk0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, MaterialTheme.$stable).getTitleSmall(), false, composer2, Videoio.CAP_PROP_XI_DECIMATION_VERTICAL, 0, 196600);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z4 = z17;
            } else {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                modifier2 = modifier;
                z4 = z2;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.fonts.AiGenerationVisualsKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return AiGenerationVisualsKt.AiGenerationProgress$lambda$15(visual, i, i2, modifier2, z4, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i5 |= 24576;
        z2 = z;
        if ((i5 & 9363) != 9362) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (composerStartRestartGroup.shouldExecute(z3, i5 & 1)) {
            if (i14 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier;
            }
            if (i6 != 0) {
                z2 = false;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1599819640, i5, -1, "com.example.xie.workbench.fonts.AiGenerationProgress (AiGenerationVisuals.kt:58)");
            }
            ProvidableCompositionLocal<Context> localContext4 = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume7 = composerStartRestartGroup.consume(localContext4);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            contentResolver = ((Context) objConsume7).getContentResolver();
            ProvidableCompositionLocal<LifecycleOwner> localLifecycleOwner4 = LocalLifecycleOwnerKt.getLocalLifecycleOwner();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume8 = composerStartRestartGroup.consume(localLifecycleOwner4);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            lifecycle = ((LifecycleOwner) objConsume8).getLifecycle();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -171608296, "CC(remember):AiGenerationVisuals.kt#9igjgp");
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(ValueAnimator.areAnimatorsEnabled()), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            mutableState = (MutableState) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -171604889, "CC(remember):AiGenerationVisuals.kt#9igjgp");
            zChangedInstance = composerStartRestartGroup.changedInstance(contentResolver);
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance) {
                objRememberedValue2 = new Function1() { // from class: com.example.xie.workbench.fonts.AiGenerationVisualsKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return AiGenerationVisualsKt.AiGenerationProgress$lambda$5$lambda$4(contentResolver, mutableState, (DisposableEffectScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            } else {
                objRememberedValue2 = new Function1() { // from class: com.example.xie.workbench.fonts.AiGenerationVisualsKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return AiGenerationVisualsKt.AiGenerationProgress$lambda$5$lambda$4(contentResolver, mutableState, (DisposableEffectScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            EffectsKt.DisposableEffect(contentResolver, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) objRememberedValue2, composerStartRestartGroup, 0);
            Object[] objArr4 = {visual, lifecycle, Boolean.valueOf(AiGenerationProgress$lambda$1(mutableState)), Boolean.valueOf(z2)};
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -171590016, "CC(remember):AiGenerationVisuals.kt#9igjgp");
            i8 = i5 & 57344;
            if (i8 == 16384) {
                z5 = true;
            } else {
                z5 = false;
            }
            boolean zChangedInstance5 = z5 | composerStartRestartGroup.changedInstance(lifecycle);
            i9 = i5 & 14;
            if (i9 == 4) {
                z6 = true;
            } else {
                z6 = false;
            }
            z7 = zChangedInstance5 | z6;
            aiGenerationVisualsKt$AiGenerationProgress$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (z7) {
                z8 = z2;
                i10 = 0;
                aiGenerationVisualsKt$AiGenerationProgress$2$1RememberedValue = new AiGenerationVisualsKt$AiGenerationProgress$2$1(z8, lifecycle, mutableState, visual, null);
                composerStartRestartGroup.updateRememberedValue(aiGenerationVisualsKt$AiGenerationProgress$2$1RememberedValue);
            } else {
                z8 = z2;
                i10 = 0;
                aiGenerationVisualsKt$AiGenerationProgress$2$1RememberedValue = new AiGenerationVisualsKt$AiGenerationProgress$2$1(z8, lifecycle, mutableState, visual, null);
                composerStartRestartGroup.updateRememberedValue(aiGenerationVisualsKt$AiGenerationProgress$2$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            EffectsKt.LaunchedEffect(objArr4, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) aiGenerationVisualsKt$AiGenerationProgress$2$1RememberedValue, composerStartRestartGroup, i10);
            Modifier modifierTestTag7 = TestTagKt.testTag(modifier3, "ai_generation_running");
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_13 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(8.0f));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy4 = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_13, Alignment.INSTANCE.getStart(), composerStartRestartGroup, 6);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode10 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, i10));
            CompositionLocalMap currentCompositionLocalMap10 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier10 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierTestTag7);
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
            Composer composerM4636constructorimpl10 = Updater.m4636constructorimpl(composerStartRestartGroup);
            Updater.m4644setimpl(composerM4636constructorimpl10, measurePolicyColumnMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(composerM4636constructorimpl10, currentCompositionLocalMap10, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(composerM4636constructorimpl10, Integer.valueOf(iHashCode10), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(composerM4636constructorimpl10, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(composerM4636constructorimpl10, modifierMaterializeModifier10, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance4 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -371144495, "C81@3891L146,84@4039L1595,81@3803L1831,109@5643L368:AiGenerationVisuals.kt#z4vgs6");
            UiRuntime uiRuntime4 = UiRuntime.INSTANCE;
            if (z8) {
                str = "正在取消生成...";
            } else {
                str = "AI生成中...";
            }
            final String strText4 = uiRuntime4.text(str);
            z9 = z8;
            Modifier modifierTestTag8 = TestTagKt.testTag(SizeKt.m1479height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), C1364Dp.m8149constructorimpl(8.0f)), "ai_generation_progress");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1234956820, "CC(remember):AiGenerationVisuals.kt#9igjgp");
            boolean zChanged4 = composerStartRestartGroup.changed(strText4);
            i11 = i5;
            i12 = i11 & 896;
            if (i12 == 256) {
                z10 = true;
            } else {
                z10 = false;
            }
            z11 = zChanged4 | z10;
            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (z11) {
                mutableState2 = mutableState;
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                modifierSemantics$default = SemanticsModifierKt.semantics$default(modifierTestTag8, false, (Function1) objRememberedValue3, 1, null);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1234963005, "CC(remember):AiGenerationVisuals.kt#9igjgp");
                if (i9 == 4) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                if ((i11 & 112) == 32) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                boolean z1110 = z12 | z13;
                if (i12 == 256) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                boolean z1111 = z1110 | z14;
                if (i8 == 16384) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                z16 = z1111 | z15;
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (z16) {
                    final MutableState mutableState14 = mutableState2;
                    i13 = -1159599143;
                    modifier4 = modifierSemantics$default;
                    Function1 function12 = new Function1() { // from class: com.example.xie.workbench.fonts.AiGenerationVisualsKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return AiGenerationVisualsKt.AiGenerationProgress$lambda$14$lambda$12$lambda$11(visual, i, i2, mutableState14, z9, (DrawScope) obj);
                        }
                    };
                    z17 = z9;
                    composerStartRestartGroup.updateRememberedValue(function12);
                    objRememberedValue4 = function12;
                } else {
                    final MutableState mutableState15 = mutableState2;
                    i13 = -1159599143;
                    modifier4 = modifierSemantics$default;
                    Function1 function13 = new Function1() { // from class: com.example.xie.workbench.fonts.AiGenerationVisualsKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return AiGenerationVisualsKt.AiGenerationProgress$lambda$14$lambda$12$lambda$11(visual, i, i2, mutableState15, z9, (DrawScope) obj);
                        }
                    };
                    z17 = z9;
                    composerStartRestartGroup.updateRememberedValue(function13);
                    objRememberedValue4 = function13;
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                CanvasKt.Canvas(modifier4, (Function1) objRememberedValue4, composerStartRestartGroup, 0);
                Alignment.Vertical centerVertically7 = Alignment.INSTANCE.getCenterVertically();
                Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_14 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(6.0f));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Modifier.Companion companion7 = Modifier.INSTANCE;
                MeasurePolicy measurePolicyRowMeasurePolicy7 = RowKt.rowMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_14, centerVertically7, composerStartRestartGroup, 54);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, i13, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode11 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap11 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier11 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion7);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor2);
                } else {
                    composerStartRestartGroup.useNode();
                }
                Composer composerM4636constructorimpl11 = Updater.m4636constructorimpl(composerStartRestartGroup);
                Updater.m4644setimpl(composerM4636constructorimpl11, measurePolicyRowMeasurePolicy7, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4644setimpl(composerM4636constructorimpl11, currentCompositionLocalMap11, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4640initimpl(composerM4636constructorimpl11, Integer.valueOf(iHashCode11), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4642reconcileimpl(composerM4636constructorimpl11, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4644setimpl(composerM4636constructorimpl11, modifierMaterializeModifier11, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance7 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -992689328, "C111@5917L10,111@5852L149:AiGenerationVisuals.kt#z4vgs6");
                if (z17) {
                    composerStartRestartGroup.startReplaceGroup(-586211262);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "110@5771L68");
                    AiGenerationIcon(TestTagKt.testTag(SizeKt.m1493size3ABfNKs(Modifier.INSTANCE, C1364Dp.m8149constructorimpl(24.0f)), "ai_generation_icon"), composerStartRestartGroup, 6);
                } else {
                    composerStartRestartGroup.startReplaceGroup(-998407868);
                }
                composerStartRestartGroup.endReplaceGroup();
                if (z17) {
                }
                composer2 = composerStartRestartGroup;
                modifier2 = modifier3;
                LocalizedUiKt.m8673UiTextIbK3jfQ(str2, TestTagKt.testTag(Modifier.INSTANCE, "ai_generation_status"), CloudColors.INSTANCE.m8557getInk0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, MaterialTheme.$stable).getTitleSmall(), false, composer2, Videoio.CAP_PROP_XI_DECIMATION_VERTICAL, 0, 196600);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z4 = z17;
            } else {
                mutableState2 = mutableState;
            }
            objRememberedValue3 = new Function1() { // from class: com.example.xie.workbench.fonts.AiGenerationVisualsKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return AiGenerationVisualsKt.AiGenerationProgress$lambda$14$lambda$8$lambda$7(strText4, i2, (SemanticsPropertyReceiver) obj);
                }
            };
            composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            modifierSemantics$default = SemanticsModifierKt.semantics$default(modifierTestTag8, false, (Function1) objRememberedValue3, 1, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1234963005, "CC(remember):AiGenerationVisuals.kt#9igjgp");
            if (i9 == 4) {
                z12 = true;
            } else {
                z12 = false;
            }
            if ((i11 & 112) == 32) {
                z13 = true;
            } else {
                z13 = false;
            }
            boolean z1112 = z12 | z13;
            if (i12 == 256) {
                z14 = true;
            } else {
                z14 = false;
            }
            boolean z1113 = z1112 | z14;
            if (i8 == 16384) {
                z15 = true;
            } else {
                z15 = false;
            }
            z16 = z1113 | z15;
            objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (z16) {
                final MutableState mutableState16 = mutableState2;
                i13 = -1159599143;
                modifier4 = modifierSemantics$default;
                Function1 function14 = new Function1() { // from class: com.example.xie.workbench.fonts.AiGenerationVisualsKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return AiGenerationVisualsKt.AiGenerationProgress$lambda$14$lambda$12$lambda$11(visual, i, i2, mutableState16, z9, (DrawScope) obj);
                    }
                };
                z17 = z9;
                composerStartRestartGroup.updateRememberedValue(function14);
                objRememberedValue4 = function14;
            } else {
                final MutableState mutableState17 = mutableState2;
                i13 = -1159599143;
                modifier4 = modifierSemantics$default;
                Function1 function15 = new Function1() { // from class: com.example.xie.workbench.fonts.AiGenerationVisualsKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return AiGenerationVisualsKt.AiGenerationProgress$lambda$14$lambda$12$lambda$11(visual, i, i2, mutableState17, z9, (DrawScope) obj);
                    }
                };
                z17 = z9;
                composerStartRestartGroup.updateRememberedValue(function15);
                objRememberedValue4 = function15;
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            CanvasKt.Canvas(modifier4, (Function1) objRememberedValue4, composerStartRestartGroup, 0);
            Alignment.Vertical centerVertically8 = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_15 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(6.0f));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier.Companion companion8 = Modifier.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy8 = RowKt.rowMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_15, centerVertically8, composerStartRestartGroup, 54);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, i13, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode12 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap12 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier12 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion8);
            constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor2);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM4636constructorimpl12 = Updater.m4636constructorimpl(composerStartRestartGroup);
            Updater.m4644setimpl(composerM4636constructorimpl12, measurePolicyRowMeasurePolicy8, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(composerM4636constructorimpl12, currentCompositionLocalMap12, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(composerM4636constructorimpl12, Integer.valueOf(iHashCode12), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(composerM4636constructorimpl12, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(composerM4636constructorimpl12, modifierMaterializeModifier12, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance8 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -992689328, "C111@5917L10,111@5852L149:AiGenerationVisuals.kt#z4vgs6");
            if (z17) {
                composerStartRestartGroup.startReplaceGroup(-586211262);
                ComposerKt.sourceInformation(composerStartRestartGroup, "110@5771L68");
                AiGenerationIcon(TestTagKt.testTag(SizeKt.m1493size3ABfNKs(Modifier.INSTANCE, C1364Dp.m8149constructorimpl(24.0f)), "ai_generation_icon"), composerStartRestartGroup, 6);
            } else {
                composerStartRestartGroup.startReplaceGroup(-998407868);
            }
            composerStartRestartGroup.endReplaceGroup();
            if (z17) {
            }
            composer2 = composerStartRestartGroup;
            modifier2 = modifier3;
            LocalizedUiKt.m8673UiTextIbK3jfQ(str2, TestTagKt.testTag(Modifier.INSTANCE, "ai_generation_status"), CloudColors.INSTANCE.m8557getInk0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, MaterialTheme.$stable).getTitleSmall(), false, composer2, Videoio.CAP_PROP_XI_DECIMATION_VERTICAL, 0, 196600);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            z4 = z17;
        } else {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
            modifier2 = modifier;
            z4 = z2;
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.fonts.AiGenerationVisualsKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AiGenerationVisualsKt.AiGenerationProgress$lambda$15(visual, i, i2, modifier2, z4, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean AiGenerationProgress$lambda$1(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AiGenerationProgress$lambda$2(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [com.example.xie.workbench.fonts.AiGenerationVisualsKt$AiGenerationProgress$1$1$observer$1] */
    static final DisposableEffectResult AiGenerationProgress$lambda$5$lambda$4(final ContentResolver contentResolver, final MutableState mutableState, DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        final Handler handler = new Handler(Looper.getMainLooper());
        final ?? r0 = new ContentObserver(handler) { // from class: com.example.xie.workbench.fonts.AiGenerationVisualsKt$AiGenerationProgress$1$1$observer$1
            @Override // android.database.ContentObserver
            public void onChange(boolean selfChange) {
                AiGenerationVisualsKt.AiGenerationProgress$lambda$2(mutableState, ValueAnimator.areAnimatorsEnabled());
            }
        };
        contentResolver.registerContentObserver(Settings.Global.getUriFor("animator_duration_scale"), false, (ContentObserver) r0);
        return new DisposableEffectResult() { // from class: com.example.xie.workbench.fonts.AiGenerationVisualsKt$AiGenerationProgress$lambda$5$lambda$4$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
                contentResolver.unregisterContentObserver(r0);
            }
        };
    }

    static final Unit AiGenerationProgress$lambda$14$lambda$8$lambda$7(String str, int i, SemanticsPropertyReceiver semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        SemanticsPropertiesKt.setContentDescription(semantics, str);
        SemanticsPropertiesKt.setProgressBarRangeInfo(semantics, new ProgressBarRangeInfo(RangesKt.coerceIn(i, 0, 100) / 100.0f, RangesKt.rangeTo(0.0f, 1.0f), 0, 4, null));
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: AiGenerationProgress$lambda$14$lambda$12$lambda$11$lambda$10$light */
    private static final void m262x4af609e6(DrawScope drawScope, float f, float f2, float f3, float f4, float f5) {
        DrawScope.m5920drawCircleV9BoPsw$default(drawScope, Brush.Companion.m5317radialGradientP_VxKs$default(Brush.INSTANCE, CollectionsKt.listOf((Object[]) new Color[]{Color.m5356boximpl(Color.m5365copywmQWz5c$default(ColorKt.Color(4285528575L), f5 * 0.8627451f, 0.0f, 0.0f, 0.0f, 14, null)), Color.m5356boximpl(Color.INSTANCE.m5401getTransparent0d7_KjU())}), Offset.m5113constructorimpl((((long) Float.floatToRawIntBits(f3)) << 32) | (((long) Float.floatToRawIntBits(f)) & BodyPartID.bodyIdMax)), f4, 0, 8, (Object) null), f4, Offset.m5113constructorimpl((((long) Float.floatToRawIntBits(f3)) << 32) | (((long) Float.floatToRawIntBits(f)) & BodyPartID.bodyIdMax)), 0.0f, null, null, 0, 120, null);
        DrawScope.m5921drawCircleVaOC9Bg$default(drawScope, Color.m5365copywmQWz5c$default(ColorKt.Color(4292607999L), f5, 0.0f, 0.0f, 0.0f, 14, null), Math.max(f2, f4 / 5.0f), Offset.m5113constructorimpl((((long) Float.floatToRawIntBits(f3)) << 32) | (((long) Float.floatToRawIntBits(f)) & BodyPartID.bodyIdMax)), 0.0f, null, null, 0, 120, null);
    }

    private static final void AiGenerationIcon(final Modifier modifier, Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(47744309);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(AiGenerationIcon)N(modifier)119@6188L971,119@6171L988:AiGenerationVisuals.kt#z4vgs6");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(modifier) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(47744309, i2, -1, "com.example.xie.workbench.fonts.AiGenerationIcon (AiGenerationVisuals.kt:118)");
            }
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1362355680, "CC(remember):AiGenerationVisuals.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.example.xie.workbench.fonts.AiGenerationVisualsKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return AiGenerationVisualsKt.AiGenerationIcon$lambda$20$lambda$19((DrawScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            CanvasKt.Canvas(modifier, (Function1) objRememberedValue, composerStartRestartGroup, (i2 & 14) | 48);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.fonts.AiGenerationVisualsKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AiGenerationVisualsKt.AiGenerationIcon$lambda$21(modifier, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit AiGenerationIcon$lambda$20$lambda$19(DrawScope Canvas) {
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        long jM5113constructorimpl = Offset.m5113constructorimpl((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (Canvas.mo5940getSizeNHjbRc() >> 32)) * 0.5f)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (Canvas.mo5940getSizeNHjbRc() & BodyPartID.bodyIdMax)) * 0.04f)) & BodyPartID.bodyIdMax));
        long jM5113constructorimpl2 = Offset.m5113constructorimpl((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (Canvas.mo5940getSizeNHjbRc() >> 32)) * 0.94f)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (Canvas.mo5940getSizeNHjbRc() & BodyPartID.bodyIdMax)) * 0.27f)) & BodyPartID.bodyIdMax));
        int i = (int) (jM5113constructorimpl2 >> 32);
        float fIntBitsToFloat = Float.intBitsToFloat(i);
        long jM5113constructorimpl3 = Offset.m5113constructorimpl((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (Canvas.mo5940getSizeNHjbRc() & BodyPartID.bodyIdMax)) * 0.73f)) & BodyPartID.bodyIdMax) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32));
        int i2 = (int) (jM5113constructorimpl >> 32);
        float fIntBitsToFloat2 = Float.intBitsToFloat(i2);
        long jM5113constructorimpl4 = Offset.m5113constructorimpl((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (Canvas.mo5940getSizeNHjbRc() & BodyPartID.bodyIdMax)) * 0.96f)) & BodyPartID.bodyIdMax) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) << 32));
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (Canvas.mo5940getSizeNHjbRc() >> 32)) * 0.06f;
        int i3 = (int) (jM5113constructorimpl2 & BodyPartID.bodyIdMax);
        long jM5113constructorimpl5 = Offset.m5113constructorimpl((((long) Float.floatToRawIntBits(Float.intBitsToFloat(i3))) & BodyPartID.bodyIdMax) | (((long) Float.floatToRawIntBits(fIntBitsToFloat3)) << 32));
        int i4 = (int) (jM5113constructorimpl5 >> 32);
        float fIntBitsToFloat4 = Float.intBitsToFloat(i4);
        long jM5113constructorimpl6 = Offset.m5113constructorimpl((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (jM5113constructorimpl3 & BodyPartID.bodyIdMax)))) & BodyPartID.bodyIdMax) | (((long) Float.floatToRawIntBits(fIntBitsToFloat4)) << 32));
        float fIntBitsToFloat5 = Float.intBitsToFloat(i2);
        long jM5113constructorimpl7 = Offset.m5113constructorimpl((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (Canvas.mo5940getSizeNHjbRc() & BodyPartID.bodyIdMax)) * 0.5f)) & BodyPartID.bodyIdMax) | (((long) Float.floatToRawIntBits(fIntBitsToFloat5)) << 32));
        DrawScope.m5930drawPathLG529CI$default(Canvas, AiGenerationIcon$lambda$20$lambda$19$face(CollectionsKt.listOf((Object[]) new Offset[]{Offset.m5110boximpl(jM5113constructorimpl), Offset.m5110boximpl(jM5113constructorimpl2), Offset.m5110boximpl(jM5113constructorimpl7), Offset.m5110boximpl(jM5113constructorimpl5)})), Color.m5365copywmQWz5c$default(ColorKt.Color(4279322088L), 0.07058824f, 0.0f, 0.0f, 0.0f, 14, null), 0.0f, null, null, 0, 60, null);
        DrawScope.m5930drawPathLG529CI$default(Canvas, AiGenerationIcon$lambda$20$lambda$19$face(CollectionsKt.listOf((Object[]) new Offset[]{Offset.m5110boximpl(jM5113constructorimpl7), Offset.m5110boximpl(jM5113constructorimpl2), Offset.m5110boximpl(jM5113constructorimpl3), Offset.m5110boximpl(jM5113constructorimpl4)})), Color.m5365copywmQWz5c$default(ColorKt.Color(4278231022L), 0.09411765f, 0.0f, 0.0f, 0.0f, 14, null), 0.0f, null, null, 0, 60, null);
        Path pathAiGenerationIcon$lambda$20$lambda$19$face = AiGenerationIcon$lambda$20$lambda$19$face(CollectionsKt.listOf((Object[]) new Offset[]{Offset.m5110boximpl(jM5113constructorimpl), Offset.m5110boximpl(jM5113constructorimpl2), Offset.m5110boximpl(jM5113constructorimpl3), Offset.m5110boximpl(jM5113constructorimpl4), Offset.m5110boximpl(jM5113constructorimpl6), Offset.m5110boximpl(jM5113constructorimpl5)}));
        pathAiGenerationIcon$lambda$20$lambda$19$face.moveTo(Float.intBitsToFloat(i4), Float.intBitsToFloat((int) (jM5113constructorimpl5 & BodyPartID.bodyIdMax)));
        int i5 = (int) (jM5113constructorimpl7 >> 32);
        float fIntBitsToFloat6 = Float.intBitsToFloat(i5);
        int i6 = (int) (jM5113constructorimpl7 & BodyPartID.bodyIdMax);
        pathAiGenerationIcon$lambda$20$lambda$19$face.lineTo(fIntBitsToFloat6, Float.intBitsToFloat(i6));
        pathAiGenerationIcon$lambda$20$lambda$19$face.lineTo(Float.intBitsToFloat(i), Float.intBitsToFloat(i3));
        pathAiGenerationIcon$lambda$20$lambda$19$face.moveTo(Float.intBitsToFloat(i5), Float.intBitsToFloat(i6));
        pathAiGenerationIcon$lambda$20$lambda$19$face.lineTo(Float.intBitsToFloat((int) (jM5113constructorimpl4 >> 32)), Float.intBitsToFloat((int) (jM5113constructorimpl4 & BodyPartID.bodyIdMax)));
        DrawScope.m5929drawPathGBMwjPU$default(Canvas, pathAiGenerationIcon$lambda$20$lambda$19$face, Brush.Companion.m5313horizontalGradient8A3gB4$default(Brush.INSTANCE, CollectionsKt.listOf((Object[]) new Color[]{Color.m5356boximpl(ColorKt.Color(4279322088L)), Color.m5356boximpl(ColorKt.Color(4278231022L))}), 0.0f, 0.0f, 0, 14, (Object) null), 0.0f, new Stroke(Math.max(Canvas.mo1034toPx0680j_4(C1364Dp.m8149constructorimpl(1.5f)), Float.intBitsToFloat((int) (Canvas.mo5940getSizeNHjbRc() >> 32)) / 11.0f), 0.0f, StrokeCap.INSTANCE.m5741getRoundKaPHkGw(), StrokeJoin.INSTANCE.m5752getRoundLxFBmk8(), null, 18, null), null, 0, 52, null);
        return Unit.INSTANCE;
    }

    private static final Path AiGenerationIcon$lambda$20$lambda$19$face(List<Offset> list) {
        Path Path = AndroidPath_androidKt.Path();
        Path.moveTo(Float.intBitsToFloat((int) (list.get(0).m5131unboximpl() >> 32)), Float.intBitsToFloat((int) (list.get(0).m5131unboximpl() & BodyPartID.bodyIdMax)));
        Iterator it = CollectionsKt.drop(list, 1).iterator();
        while (it.hasNext()) {
            long jM5131unboximpl = ((Offset) it.next()).m5131unboximpl();
            Path.lineTo(Float.intBitsToFloat((int) (jM5131unboximpl >> 32)), Float.intBitsToFloat((int) (jM5131unboximpl & BodyPartID.bodyIdMax)));
        }
        Path.close();
        return Path;
    }

    static final Unit AiGenerationProgress$lambda$14$lambda$12$lambda$11(AiGenerationVisualState aiGenerationVisualState, int i, int i2, MutableState mutableState, boolean z, DrawScope Canvas) throws Throwable {
        DrawContext drawContext;
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        float f = Canvas.mo1034toPx0680j_4(C1364Dp.m8149constructorimpl(1.0f));
        DrawScope.m5934drawRectnJ9OG0$default(Canvas, ColorKt.Color(4293454832L), 0L, 0L, 0.0f, null, null, 0, 126, null);
        DrawScope.m5934drawRectnJ9OG0$default(Canvas, ColorKt.Color(4290100939L), 0L, 0L, 0.0f, new Stroke(f, 0.0f, 0, 0, null, 30, null), null, 0, Videoio.CAP_PROP_OPENNI2_SYNC, null);
        float f2 = 2.0f * f;
        float fCoerceAtLeast = RangesKt.coerceAtLeast(Float.intBitsToFloat((int) (Canvas.mo5940getSizeNHjbRc() >> 32)) - f2, 0.0f) * (AiGenerationProgress$lambda$1(mutableState) ? aiGenerationVisualState.fill(i) : RangesKt.coerceIn(i2, 0, 100) / 100.0f);
        if (fCoerceAtLeast <= 0.0f) {
            return Unit.INSTANCE;
        }
        float f3 = f + fCoerceAtLeast;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (Canvas.mo5940getSizeNHjbRc() & BodyPartID.bodyIdMax)) - f;
        int iM5355getIntersectrtfAjoo = ClipOp.INSTANCE.m5355getIntersectrtfAjoo();
        DrawContext drawContext2 = Canvas.getDrawContext();
        long jMo5861getSizeNHjbRc = drawContext2.mo5861getSizeNHjbRc();
        drawContext2.getCanvas().save();
        long j = jMo5861getSizeNHjbRc;
        try {
            try {
                drawContext2.getTransform().mo5864clipRectN_I0leg(f, f, f3, fIntBitsToFloat, iM5355getIntersectrtfAjoo);
                Brush brushM5313horizontalGradient8A3gB4$default = Brush.Companion.m5313horizontalGradient8A3gB4$default(Brush.INSTANCE, CollectionsKt.listOf((Object[]) new Color[]{Color.m5356boximpl(ColorKt.Color(4278735862L)), Color.m5356boximpl(ColorKt.Color(4278225919L))}), f, f3, 0, 8, (Object) null);
                float f4 = f;
                try {
                    DrawScope.m5933drawRectAsUm42w$default(Canvas, brushM5313horizontalGradient8A3gB4$default, Offset.m5113constructorimpl((((long) Float.floatToRawIntBits(f4)) << 32) | (((long) Float.floatToRawIntBits(f4)) & BodyPartID.bodyIdMax)), Size.m5181constructorimpl((((long) Float.floatToRawIntBits(fCoerceAtLeast)) << 32) | (((long) Float.floatToRawIntBits(RangesKt.coerceAtLeast(Float.intBitsToFloat((int) (Canvas.mo5940getSizeNHjbRc() & BodyPartID.bodyIdMax)) - f2, 0.0f))) & BodyPartID.bodyIdMax)), 0.0f, null, null, 0, 120, null);
                    float fIntBitsToFloat2 = Float.intBitsToFloat((int) (Canvas.mo5940getSizeNHjbRc() & BodyPartID.bodyIdMax)) / 2.0f;
                    if (AiGenerationProgress$lambda$1(mutableState) && !z) {
                        float f5 = Canvas.mo1034toPx0680j_4(C1364Dp.m8149constructorimpl(4.5f));
                        int i3 = 0;
                        while (i3 < 4) {
                            float f6 = f4;
                            m262x4af609e6(Canvas, fIntBitsToFloat2, f6, ((fCoerceAtLeast + (2.0f * f5)) * ((aiGenerationVisualState.phase(i) + (i3 / 4.0f)) % 1.0f)) + (f4 - f5), f5, 0.9f);
                            i3++;
                            f4 = f6;
                        }
                        float f7 = f4;
                        float f8 = f3 - f7;
                        m262x4af609e6(Canvas, fIntBitsToFloat2, f7, f8, Canvas.mo1034toPx0680j_4(C1364Dp.m8149constructorimpl(10.0f)), 1.0f);
                        DrawScope.m5926drawLineNGM6Ib0$default(Canvas, ColorKt.Color(4291230719L), Offset.m5113constructorimpl((((long) Float.floatToRawIntBits(f8)) << 32) | (((long) Float.floatToRawIntBits(f7)) & BodyPartID.bodyIdMax)), Offset.m5113constructorimpl((((long) Float.floatToRawIntBits(f8)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (Canvas.mo5940getSizeNHjbRc() & BodyPartID.bodyIdMax)) - f7)) & BodyPartID.bodyIdMax)), f7, 0, null, 0.0f, null, 0, 496, null);
                    }
                    drawContext2.getCanvas().restore();
                    drawContext2.mo5862setSizeuvyYCjk(j);
                    return Unit.INSTANCE;
                } catch (Throwable th) {
                    th = th;
                    drawContext = drawContext2;
                    j = j;
                    drawContext.getCanvas().restore();
                    drawContext.mo5862setSizeuvyYCjk(j);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                drawContext = drawContext2;
            }
        } catch (Throwable th3) {
            th = th3;
            drawContext = drawContext2;
        }
    }
}
