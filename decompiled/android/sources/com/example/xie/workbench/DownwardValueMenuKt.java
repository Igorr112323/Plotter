package com.example.xie.workbench;

import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.IntrinsicKt;
import androidx.compose.foundation.layout.IntrinsicSize;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsets_androidKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.p000ui.Alignment;
import androidx.compose.p000ui.ComposedModifierKt;
import androidx.compose.p000ui.Modifier;
import androidx.compose.p000ui.layout.MeasurePolicy;
import androidx.compose.p000ui.node.ComposeUiNode;
import androidx.compose.p000ui.platform.CompositionLocalsKt;
import androidx.compose.p000ui.platform.TestTagKt;
import androidx.compose.p000ui.platform.WindowInfo;
import androidx.compose.p000ui.unit.C1364Dp;
import androidx.compose.p000ui.unit.Density;
import androidx.compose.p000ui.window.AndroidPopup_androidKt;
import androidx.compose.p000ui.window.PopupProperties;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.example.xie.p003ui.theme.CloudColors;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.bouncycastle.asn1.cmc.BodyPartID;
import org.bouncycastle.pqc.crypto.crystals.kyber.KyberEngine;

/* JADX INFO: compiled from: DownwardValueMenu.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000.\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aI\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u001c\u0010\b\u001a\u0018\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\t¢\u0006\u0002\b\u000b¢\u0006\u0002\b\fH\u0001¢\u0006\u0002\u0010\r¨\u0006\u000e"}, m444d2 = {"DownwardValueMenu", "", "expanded", "", "onDismiss", "Lkotlin/Function0;", "anchorBottom", "", "content", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/ColumnScope;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "(ZLkotlin/jvm/functions/Function0;ILkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;I)V", "app"}, m445k = 2, m446mv = {2, 2, 0}, m448xi = 48)
public final class DownwardValueMenuKt {
    static final Unit DownwardValueMenu$lambda$0(boolean z, Function0 function0, int i, Function3 function3, int i2, Composer composer, int i3) {
        DownwardValueMenu(z, function0, i, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    static final Unit DownwardValueMenu$lambda$7(boolean z, Function0 function0, int i, Function3 function3, int i2, Composer composer, int i3) {
        DownwardValueMenu(z, function0, i, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    public static final void DownwardValueMenu(final boolean z, final Function0<Unit> onDismiss, final int i, final Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> content, Composer composer, final int i2) {
        int i3;
        final Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> function3;
        Composer composer2;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Function2<? super Composer, ? super Integer, Unit> function2;
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Intrinsics.checkNotNullParameter(content, "content");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1934941787);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(DownwardValueMenu)N(expanded,onDismiss,anchorBottom,content)30@1541L7,32@1621L11,34@1844L45,35@2000L328,34@1816L512:DownwardValueMenu.kt#o00eoc");
        if ((i2 & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(z) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onDismiss) ? 32 : 16;
        }
        if ((i2 & KyberEngine.KyberPolyBytes) == 0) {
            i3 |= composerStartRestartGroup.changed(i) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(content) ? 2048 : 1024;
        }
        if (composerStartRestartGroup.shouldExecute((i3 & 1171) != 1170, i3 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1934941787, i3, -1, "com.example.xie.workbench.DownwardValueMenu (DownwardValueMenu.kt:28)");
            }
            if (z) {
                function3 = content;
                ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume = composerStartRestartGroup.consume(localDensity);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                Density density = (Density) objConsume;
                int iMo1028roundToPx0680j_4 = density.mo1028roundToPx0680j_4(C1364Dp.m8149constructorimpl(4.0f));
                int bottom = WindowInsets_androidKt.getSafeDrawing(WindowInsets.INSTANCE, composerStartRestartGroup, 6).getBottom(density) + density.mo1028roundToPx0680j_4(C1364Dp.m8149constructorimpl(8.0f));
                composerStartRestartGroup.startReplaceGroup(241793298);
                ComposerKt.sourceInformation(composerStartRestartGroup, "*33@1733L7");
                ProvidableCompositionLocal<WindowInfo> localWindowInfo = CompositionLocalsKt.getLocalWindowInfo();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume2 = composerStartRestartGroup.consume(localWindowInfo);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                final float fMo1031toDpu2uoSUM = density.mo1031toDpu2uoSUM(RangesKt.coerceAtLeast(((((int) (((WindowInfo) objConsume2).mo7315getContainerSizeYbymL2g() & BodyPartID.bodyIdMax)) - i) - iMo1028roundToPx0680j_4) - bottom, 1));
                composerStartRestartGroup.endReplaceGroup();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 241797778, "CC(remember):DownwardValueMenu.kt#9igjgp");
                boolean zChanged = composerStartRestartGroup.changed(iMo1028roundToPx0680j_4);
                Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new DownwardValueMenuPosition(iMo1028roundToPx0680j_4);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composer2 = composerStartRestartGroup;
                AndroidPopup_androidKt.Popup((DownwardValueMenuPosition) objRememberedValue, onDismiss, new PopupProperties(true, false, false, null, false, false, false, 62, null), ComposableLambdaKt.rememberComposableLambda(-1502834745, true, new Function2() { // from class: com.example.xie.workbench.DownwardValueMenuKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return DownwardValueMenuKt.DownwardValueMenu$lambda$6(fMo1031toDpu2uoSUM, function3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), composer2, (i3 & 112) | 3456, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup == null) {
                    return;
                } else {
                    function2 = new Function2() { // from class: com.example.xie.workbench.DownwardValueMenuKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return DownwardValueMenuKt.DownwardValueMenu$lambda$0(z, onDismiss, i, content, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    };
                }
            }
            scopeUpdateScopeEndRestartGroup.updateScope(function2);
        }
        function3 = content;
        composer2 = composerStartRestartGroup;
        composer2.skipToGroupEnd();
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> function4 = function3;
            function2 = new Function2() { // from class: com.example.xie.workbench.DownwardValueMenuKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DownwardValueMenuKt.DownwardValueMenu$lambda$7(z, onDismiss, i, function4, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            };
            scopeUpdateScopeEndRestartGroup.updateScope(function2);
        }
    }

    static final Unit DownwardValueMenu$lambda$6$lambda$5(float f, Function3 function3, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C38@2219L21,37@2102L210:DownwardValueMenu.kt#o00eoc");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1414292702, i, -1, "com.example.xie.workbench.DownwardValueMenu.<anonymous>.<anonymous> (DownwardValueMenu.kt:37)");
            }
            Modifier modifierTestTag = TestTagKt.testTag(PaddingKt.m1449paddingVpY3zN4$default(ScrollKt.verticalScroll$default(SizeKt.m1481heightInVpY3zN4$default(SizeKt.m1500widthInVpY3zN4$default(IntrinsicKt.width(Modifier.INSTANCE, IntrinsicSize.Max), C1364Dp.m8149constructorimpl(112.0f), 0.0f, 2, null), 0.0f, f, 1, null), ScrollKt.rememberScrollState(0, composer, 0, 1), false, null, false, 14, null), 0.0f, C1364Dp.m8149constructorimpl(8.0f), 1, null), "downward_value_menu");
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierTestTag);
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
            Updater.m4644setimpl(composerM4636constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(composerM4636constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(composerM4636constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(composerM4636constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(composerM4636constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            function3.invoke(ColumnScopeInstance.INSTANCE, composer, 6);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit DownwardValueMenu$lambda$6(final float f, final Function3 function3, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C36@2088L234,36@2010L312:DownwardValueMenu.kt#o00eoc");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1502834745, i, -1, "com.example.xie.workbench.DownwardValueMenu.<anonymous> (DownwardValueMenu.kt:36)");
            }
            SurfaceKt.m3198SurfaceT9BRK9s(null, RoundedCornerShapeKt.m1755RoundedCornerShape0680j_4(C1364Dp.m8149constructorimpl(12.0f)), CloudColors.INSTANCE.m8567getSurface0d7_KjU(), 0L, 0.0f, C1364Dp.m8149constructorimpl(4.0f), null, ComposableLambdaKt.rememberComposableLambda(-1414292702, true, new Function2() { // from class: com.example.xie.workbench.DownwardValueMenuKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DownwardValueMenuKt.DownwardValueMenu$lambda$6$lambda$5(f, function3, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), composer, 12779904, 89);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
