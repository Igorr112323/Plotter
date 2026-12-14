package com.example.xie.workbench;

import android.content.Context;
import android.content.res.AssetManager;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.BoxWithConstraintsKt;
import androidx.compose.foundation.layout.BoxWithConstraintsScope;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.p000ui.Alignment;
import androidx.compose.p000ui.ComposedModifierKt;
import androidx.compose.p000ui.Modifier;
import androidx.compose.p000ui.graphics.AndroidPath_androidKt;
import androidx.compose.p000ui.graphics.Path;
import androidx.compose.p000ui.graphics.StrokeCap;
import androidx.compose.p000ui.graphics.StrokeJoin;
import androidx.compose.p000ui.graphics.drawscope.DrawScope;
import androidx.compose.p000ui.graphics.drawscope.Stroke;
import androidx.compose.p000ui.layout.MeasurePolicy;
import androidx.compose.p000ui.node.ComposeUiNode;
import androidx.compose.p000ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p000ui.platform.CompositionLocalsKt;
import androidx.compose.p000ui.platform.TestTagKt;
import androidx.compose.p000ui.semantics.SemanticsModifierKt;
import androidx.compose.p000ui.semantics.SemanticsPropertiesKt;
import androidx.compose.p000ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.p000ui.unit.C1364Dp;
import androidx.compose.p000ui.unit.Density;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.example.xie.p003ui.theme.CloudColors;
import com.example.xie.workbench.localization.LocalizedUiKt;
import com.example.xie.workbench.localization.UiRuntime;
import com.example.xie.workbench.writing.GfontData;
import com.example.xie.workbench.writing.GlyphGeometryKt;
import com.example.xie.workbench.writing.InkBounds;
import com.example.xie.workbench.writing.PenPoint;
import com.example.xie.workbench.writing.PenStroke;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.bouncycastle.asn1.cmc.BodyPartID;
import org.bouncycastle.i18n.TextBundle;
import org.bouncycastle.jcajce.util.AnnotatedPrivateKey;
import org.bouncycastle.pqc.crypto.crystals.kyber.KyberEngine;

/* JADX INFO: compiled from: FontGlyphPreview.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000>\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u0007¢\u0006\u0002\u0010\u0006\u001a\u001f\u0010\u0007\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u0007¢\u0006\u0002\u0010\u0006\u001a\u0015\u0010\b\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\nH\u0007¢\u0006\u0002\u0010\u000b\u001a-\u0010\f\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0011H\u0003¢\u0006\u0002\u0010\u0012¨\u0006\u0013²\u0006\u0018\u0010\u0014\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u0016\u0018\u00010\u0015X\u008a\u0084\u0002²\u0006\n\u0010\u0018\u001a\u00020\u0011X\u008a\u008e\u0002²\u0006\u0012\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0015X\u008a\u0084\u0002²\u0006\u0018\u0010\u001a\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u0016\u0018\u00010\u0016X\u008a\u0084\u0002"}, m444d2 = {"FontGlyphPreview", "", "font", "Lcom/example/xie/workbench/BundledFont;", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/example/xie/workbench/BundledFont;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "FontManagerPreview", "FontSamplePanel", "data", "Lcom/example/xie/workbench/writing/GfontData;", "(Lcom/example/xie/workbench/writing/GfontData;Landroidx/compose/runtime/Composer;I)V", "FontSampleLine", AnnotatedPrivateKey.LABEL, "", TextBundle.TEXT_ENTRY, "em", "", "(Lcom/example/xie/workbench/writing/GfontData;Ljava/lang/String;Ljava/lang/String;ILandroidx/compose/runtime/Composer;I)V", "app", "sample", "Lkotlin/Result;", "", "Lcom/example/xie/workbench/writing/PenStroke;", "retry", "result", "samples"}, m445k = 2, m446mv = {2, 2, 0}, m448xi = 48)
public final class FontGlyphPreviewKt {
    static final Unit FontGlyphPreview$lambda$10(BundledFont bundledFont, Modifier modifier, int i, int i2, Composer composer, int i3) {
        FontGlyphPreview(bundledFont, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit FontManagerPreview$lambda$24(BundledFont bundledFont, Modifier modifier, int i, int i2, Composer composer, int i3) {
        FontManagerPreview(bundledFont, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit FontSampleLine$lambda$36(GfontData gfontData, String str, String str2, int i, int i2, Composer composer, int i3) {
        FontSampleLine(gfontData, str, str2, i, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    static final Unit FontSamplePanel$lambda$27(GfontData gfontData, int i, Composer composer, int i2) {
        FontSamplePanel(gfontData, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x004e  */
    /* JADX WARN: Code duplicated, block: B:24:0x0050  */
    /* JADX WARN: Code duplicated, block: B:27:0x0059 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x005b  */
    /* JADX WARN: Code duplicated, block: B:29:0x0061  */
    /* JADX WARN: Code duplicated, block: B:32:0x0068  */
    /* JADX WARN: Code duplicated, block: B:35:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:36:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:41:0x00be  */
    /* JADX WARN: Code duplicated, block: B:44:0x00df  */
    /* JADX WARN: Code duplicated, block: B:46:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:48:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:53:0x0106 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x0108  */
    /* JADX WARN: Code duplicated, block: B:55:0x010d  */
    /* JADX WARN: Code duplicated, block: B:75:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:77:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:80:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:81:0x0200  */
    /* JADX WARN: Code duplicated, block: B:84:0x0252  */
    /* JADX WARN: Code duplicated, block: B:87:0x0260  */
    /* JADX WARN: Code duplicated, block: B:91:0x02af  */
    /* JADX WARN: Code duplicated, block: B:92:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:95:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:97:? A[RETURN, SYNTHETIC] */
    public static final void FontGlyphPreview(final BundledFont font, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        boolean z;
        final Modifier modifier3;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        AssetManager assets;
        int i4;
        boolean z2;
        boolean z3;
        FontGlyphPreviewKt$FontGlyphPreview$sample$2$1 fontGlyphPreviewKt$FontGlyphPreview$sample$2$1RememberedValue;
        State stateProduceState;
        Result<List<PenStroke>> resultFontGlyphPreview$lambda$1;
        final List list;
        boolean zChanged;
        Object objRememberedValue;
        InkBounds inkBoundsBounds;
        Function0<ComposeUiNode> constructor;
        Result<List<PenStroke>> resultFontGlyphPreview$lambda$2;
        String str;
        Object value;
        Intrinsics.checkNotNullParameter(font, "font");
        Composer composerStartRestartGroup = composer.startRestartGroup(125824378);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(FontGlyphPreview)N(font,modifier)29@1191L7,31@1350L411,31@1281L480,39@1804L36:FontGlyphPreview.kt#o00eoc");
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(font) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i5 = i2 & 2;
        if (i5 == 0) {
            if ((i & 48) == 0) {
                modifier2 = modifier;
                i3 |= composerStartRestartGroup.changed(modifier2) ? 32 : 16;
            }
            if ((i3 & 19) != 18) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
                if (i5 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(125824378, i3, -1, "com.example.xie.workbench.FontGlyphPreview (FontGlyphPreview.kt:28)");
                }
                ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume = composerStartRestartGroup.consume(localContext);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                assets = ((Context) objConsume).getApplicationContext().getAssets();
                int revision = FontManager.INSTANCE.getRevision();
                String id = font.getId();
                Integer numValueOf = Integer.valueOf(revision);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 658151925, "CC(remember):FontGlyphPreview.kt#9igjgp");
                boolean zChangedInstance = composerStartRestartGroup.changedInstance(assets);
                i4 = i3 & 14;
                if (i4 == 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                z3 = zChangedInstance | z2;
                fontGlyphPreviewKt$FontGlyphPreview$sample$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (z3 || fontGlyphPreviewKt$FontGlyphPreview$sample$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                    fontGlyphPreviewKt$FontGlyphPreview$sample$2$1RememberedValue = new FontGlyphPreviewKt$FontGlyphPreview$sample$2$1(assets, font, null);
                    composerStartRestartGroup.updateRememberedValue(fontGlyphPreviewKt$FontGlyphPreview$sample$2$1RememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                stateProduceState = SnapshotStateKt.produceState(null, assets, id, numValueOf, (Function2) fontGlyphPreviewKt$FontGlyphPreview$sample$2$1RememberedValue, composerStartRestartGroup, 6);
                resultFontGlyphPreview$lambda$1 = FontGlyphPreview$lambda$1(stateProduceState);
                if (resultFontGlyphPreview$lambda$1 != null) {
                    value = resultFontGlyphPreview$lambda$1.getValue();
                    if (Result.m8702isFailureimpl(value)) {
                        value = null;
                    }
                    list = (List) value;
                } else {
                    list = null;
                }
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 658166078, "CC(remember):FontGlyphPreview.kt#9igjgp");
                zChanged = composerStartRestartGroup.changed(list);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    if (list != null) {
                        inkBoundsBounds = GlyphGeometryKt.bounds(list);
                    } else {
                        inkBoundsBounds = null;
                    }
                    composerStartRestartGroup.updateRememberedValue(inkBoundsBounds);
                    objRememberedValue = inkBoundsBounds;
                }
                final InkBounds inkBounds = (InkBounds) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (list != null || inkBounds == null) {
                    composerStartRestartGroup.startReplaceGroup(658189126);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "45@2522L108");
                    Alignment center = Alignment.INSTANCE.getCenter();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier3);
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
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 694288484, "C45@2570L59:FontGlyphPreview.kt#o00eoc");
                    resultFontGlyphPreview$lambda$2 = FontGlyphPreview$lambda$1(stateProduceState);
                    if (resultFontGlyphPreview$lambda$2 == null && Result.m8702isFailureimpl(resultFontGlyphPreview$lambda$2.getValue())) {
                        str = "不可用";
                    } else {
                        str = "…";
                    }
                    LocalizedUiKt.m8673UiTextIbK3jfQ(str, null, CloudColors.INSTANCE.m8559getMuted0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composerStartRestartGroup, KyberEngine.KyberPolyBytes, 0, 262138);
                    composerStartRestartGroup = composerStartRestartGroup;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(658168832);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "40@1943L94,40@2038L479,40@1871L646");
                    Modifier modifierTestTag = TestTagKt.testTag(PaddingKt.m1447padding3ABfNKs(modifier3, C1364Dp.m8149constructorimpl(6.0f)), "font_glyph_" + font.getId());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 658170584, "CC(remember):FontGlyphPreview.kt#9igjgp");
                    boolean z4 = i4 == 4;
                    Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (z4 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new Function1() { // from class: com.example.xie.workbench.FontGlyphPreviewKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return FontGlyphPreviewKt.FontGlyphPreview$lambda$4$lambda$3(font, (SemanticsPropertyReceiver) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    Modifier modifierSemantics$default = SemanticsModifierKt.semantics$default(modifierTestTag, false, (Function1) objRememberedValue2, 1, null);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 658174009, "CC(remember):FontGlyphPreview.kt#9igjgp");
                    boolean zChanged2 = composerStartRestartGroup.changed(inkBounds) | composerStartRestartGroup.changedInstance(list);
                    Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (zChanged2 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue3 = new Function1() { // from class: com.example.xie.workbench.FontGlyphPreviewKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return FontGlyphPreviewKt.FontGlyphPreview$lambda$8$lambda$7(inkBounds, list, (DrawScope) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    CanvasKt.Canvas(modifierSemantics$default, (Function1) objRememberedValue3, composerStartRestartGroup, 0);
                    composerStartRestartGroup.endReplaceGroup();
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                modifier3 = modifier2;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.FontGlyphPreviewKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return FontGlyphPreviewKt.FontGlyphPreview$lambda$10(font, modifier3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        modifier2 = modifier;
        if ((i3 & 19) != 18) {
            z = true;
        } else {
            z = false;
        }
        if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
            if (i5 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(125824378, i3, -1, "com.example.xie.workbench.FontGlyphPreview (FontGlyphPreview.kt:28)");
            }
            ProvidableCompositionLocal<Context> localContext2 = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = composerStartRestartGroup.consume(localContext2);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            assets = ((Context) objConsume2).getApplicationContext().getAssets();
            int revision2 = FontManager.INSTANCE.getRevision();
            String id2 = font.getId();
            Integer numValueOf2 = Integer.valueOf(revision2);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 658151925, "CC(remember):FontGlyphPreview.kt#9igjgp");
            boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(assets);
            i4 = i3 & 14;
            if (i4 == 4) {
                z2 = true;
            } else {
                z2 = false;
            }
            z3 = zChangedInstance2 | z2;
            fontGlyphPreviewKt$FontGlyphPreview$sample$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (z3) {
                fontGlyphPreviewKt$FontGlyphPreview$sample$2$1RememberedValue = new FontGlyphPreviewKt$FontGlyphPreview$sample$2$1(assets, font, null);
                composerStartRestartGroup.updateRememberedValue(fontGlyphPreviewKt$FontGlyphPreview$sample$2$1RememberedValue);
            } else {
                fontGlyphPreviewKt$FontGlyphPreview$sample$2$1RememberedValue = new FontGlyphPreviewKt$FontGlyphPreview$sample$2$1(assets, font, null);
                composerStartRestartGroup.updateRememberedValue(fontGlyphPreviewKt$FontGlyphPreview$sample$2$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            stateProduceState = SnapshotStateKt.produceState(null, assets, id2, numValueOf2, (Function2) fontGlyphPreviewKt$FontGlyphPreview$sample$2$1RememberedValue, composerStartRestartGroup, 6);
            resultFontGlyphPreview$lambda$1 = FontGlyphPreview$lambda$1(stateProduceState);
            if (resultFontGlyphPreview$lambda$1 != null) {
                value = resultFontGlyphPreview$lambda$1.getValue();
                if (Result.m8702isFailureimpl(value)) {
                    value = null;
                }
                list = (List) value;
            } else {
                list = null;
            }
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 658166078, "CC(remember):FontGlyphPreview.kt#9igjgp");
            zChanged = composerStartRestartGroup.changed(list);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged) {
                if (list != null) {
                    inkBoundsBounds = GlyphGeometryKt.bounds(list);
                } else {
                    inkBoundsBounds = null;
                }
                composerStartRestartGroup.updateRememberedValue(inkBoundsBounds);
                objRememberedValue = inkBoundsBounds;
            } else {
                if (list != null) {
                    inkBoundsBounds = GlyphGeometryKt.bounds(list);
                } else {
                    inkBoundsBounds = null;
                }
                composerStartRestartGroup.updateRememberedValue(inkBoundsBounds);
                objRememberedValue = inkBoundsBounds;
            }
            final InkBounds inkBounds2 = (InkBounds) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (list != null) {
                composerStartRestartGroup.startReplaceGroup(658189126);
                ComposerKt.sourceInformation(composerStartRestartGroup, "45@2522L108");
                Alignment center2 = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(center2, false);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier3);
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
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 694288484, "C45@2570L59:FontGlyphPreview.kt#o00eoc");
                resultFontGlyphPreview$lambda$2 = FontGlyphPreview$lambda$1(stateProduceState);
                if (resultFontGlyphPreview$lambda$2 == null) {
                    str = "…";
                } else {
                    str = "…";
                }
                LocalizedUiKt.m8673UiTextIbK3jfQ(str, null, CloudColors.INSTANCE.m8559getMuted0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composerStartRestartGroup, KyberEngine.KyberPolyBytes, 0, 262138);
                composerStartRestartGroup = composerStartRestartGroup;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(658189126);
                ComposerKt.sourceInformation(composerStartRestartGroup, "45@2522L108");
                Alignment center3 = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy3 = BoxKt.maybeCachedBoxMeasurePolicy(center3, false);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier3);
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
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 694288484, "C45@2570L59:FontGlyphPreview.kt#o00eoc");
                resultFontGlyphPreview$lambda$2 = FontGlyphPreview$lambda$1(stateProduceState);
                if (resultFontGlyphPreview$lambda$2 == null) {
                    str = "…";
                } else {
                    str = "…";
                }
                LocalizedUiKt.m8673UiTextIbK3jfQ(str, null, CloudColors.INSTANCE.m8559getMuted0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composerStartRestartGroup, KyberEngine.KyberPolyBytes, 0, 262138);
                composerStartRestartGroup = composerStartRestartGroup;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            modifier3 = modifier2;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.FontGlyphPreviewKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FontGlyphPreviewKt.FontGlyphPreview$lambda$10(font, modifier3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit FontGlyphPreview$lambda$4$lambda$3(BundledFont bundledFont, SemanticsPropertyReceiver semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        SemanticsPropertiesKt.setContentDescription(semantics, UiRuntime.INSTANCE.text(bundledFont.getName() + "字形预览"));
        return Unit.INSTANCE;
    }

    static final Unit FontGlyphPreview$lambda$8$lambda$7(InkBounds inkBounds, List list, DrawScope Canvas) {
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        float fMin = Math.min(Float.intBitsToFloat((int) (Canvas.mo5940getSizeNHjbRc() >> 32)) / Math.max(1.0f, inkBounds.getRight() - inkBounds.getLeft()), Float.intBitsToFloat((int) (Canvas.mo5940getSizeNHjbRc() & BodyPartID.bodyIdMax)) / Math.max(1.0f, inkBounds.getBottom() - inkBounds.getTop()));
        float fIntBitsToFloat = (Float.intBitsToFloat((int) (Canvas.mo5940getSizeNHjbRc() >> 32)) - ((inkBounds.getRight() - inkBounds.getLeft()) * fMin)) / 2.0f;
        float fIntBitsToFloat2 = (Float.intBitsToFloat((int) (Canvas.mo5940getSizeNHjbRc() & BodyPartID.bodyIdMax)) - ((inkBounds.getBottom() - inkBounds.getTop()) * fMin)) / 2.0f;
        Path Path = AndroidPath_androidKt.Path();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            int i = 0;
            for (Object obj : ((PenStroke) it.next()).getPoints()) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                PenPoint penPoint = (PenPoint) obj;
                float x = ((penPoint.getX() - inkBounds.getLeft()) * fMin) + fIntBitsToFloat;
                float y = ((penPoint.getY() - inkBounds.getTop()) * fMin) + fIntBitsToFloat2;
                if (i == 0) {
                    Path.moveTo(x, y);
                } else {
                    Path.lineTo(x, y);
                }
                i = i2;
            }
        }
        DrawScope.m5930drawPathLG529CI$default(Canvas, Path, CloudColors.INSTANCE.m8552getBlueStrong0d7_KjU(), 0.0f, new Stroke(Canvas.mo1034toPx0680j_4(C1364Dp.m8149constructorimpl(1.0f)), 0.0f, StrokeCap.INSTANCE.m5741getRoundKaPHkGw(), StrokeJoin.INSTANCE.m5752getRoundLxFBmk8(), null, 18, null), null, 0, 52, null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0459  */
    /* JADX WARN: Code duplicated, block: B:103:0x0463  */
    /* JADX WARN: Code duplicated, block: B:105:0x0468  */
    /* JADX WARN: Code duplicated, block: B:107:0x046b  */
    /* JADX WARN: Code duplicated, block: B:108:0x0476  */
    /* JADX WARN: Code duplicated, block: B:110:0x048c  */
    /* JADX WARN: Code duplicated, block: B:111:0x04d4  */
    /* JADX WARN: Code duplicated, block: B:114:0x04ee  */
    /* JADX WARN: Code duplicated, block: B:130:0x05a7 A[PHI: r9
      0x05a7: PHI (r9v9 androidx.compose.runtime.Composer) = (r9v8 androidx.compose.runtime.Composer), (r9v10 androidx.compose.runtime.Composer) binds: [B:113:0x04ec, B:128:0x056f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:133:0x05c1  */
    /* JADX WARN: Code duplicated, block: B:135:0x05c7  */
    /* JADX WARN: Code duplicated, block: B:138:0x05d2  */
    /* JADX WARN: Code duplicated, block: B:140:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x004b  */
    /* JADX WARN: Code duplicated, block: B:24:0x004d  */
    /* JADX WARN: Code duplicated, block: B:27:0x0056 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x0058  */
    /* JADX WARN: Code duplicated, block: B:29:0x005e  */
    /* JADX WARN: Code duplicated, block: B:32:0x0065  */
    /* JADX WARN: Code duplicated, block: B:35:0x009f  */
    /* JADX WARN: Code duplicated, block: B:36:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:43:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:47:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:50:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:51:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:56:0x010c  */
    /* JADX WARN: Code duplicated, block: B:59:0x017a  */
    /* JADX WARN: Code duplicated, block: B:62:0x0186  */
    /* JADX WARN: Code duplicated, block: B:63:0x018a  */
    /* JADX WARN: Code duplicated, block: B:66:0x0230  */
    /* JADX WARN: Code duplicated, block: B:69:0x023c  */
    /* JADX WARN: Code duplicated, block: B:70:0x0240  */
    /* JADX WARN: Code duplicated, block: B:73:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:75:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:77:0x02f5  */
    /* JADX WARN: Code duplicated, block: B:80:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:81:0x0306  */
    /* JADX WARN: Code duplicated, block: B:84:0x032b  */
    /* JADX WARN: Code duplicated, block: B:87:0x0330  */
    /* JADX WARN: Code duplicated, block: B:88:0x033e  */
    /* JADX WARN: Code duplicated, block: B:90:0x0341  */
    /* JADX WARN: Code duplicated, block: B:93:0x03bd  */
    /* JADX WARN: Code duplicated, block: B:94:0x03de  */
    /* JADX WARN: Code duplicated, block: B:96:0x03ea  */
    /* JADX WARN: Code duplicated, block: B:97:0x03ee  */
    public static final void FontManagerPreview(final BundledFont font, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        final Modifier modifier2;
        boolean z;
        Composer composer2;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Modifier modifier3;
        AssetManager assets;
        NoteDemoStep noteDemoStep;
        NoteDemoScene scene;
        boolean z2;
        Object objRememberedValue;
        int revision;
        boolean z3;
        boolean z4;
        FontGlyphPreviewKt$FontManagerPreview$result$2$1 fontGlyphPreviewKt$FontManagerPreview$result$2$1RememberedValue;
        State stateProduceState;
        Function0<ComposeUiNode> constructor;
        Function0<ComposeUiNode> constructor2;
        Composer composer3;
        Result<GfontData> resultFontManagerPreview$lambda$15;
        GfontData gfontData;
        String author;
        String str;
        String str2;
        String str3;
        Result<GfontData> resultFontManagerPreview$lambda$16;
        GfontData gfontData2;
        Unit unit;
        Result<GfontData> resultFontManagerPreview$lambda$17;
        String message;
        Throwable thM8699exceptionOrNullimpl;
        Object value;
        Object value2;
        Intrinsics.checkNotNullParameter(font, "font");
        Composer composerStartRestartGroup = composer.startRestartGroup(-395006917);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(FontManagerPreview)N(font,modifier)50@2744L7,51@2807L7,52@2869L30,54@3036L251,54@2975L312,59@3292L1167:FontGlyphPreview.kt#o00eoc");
        if ((i & 6) == 0) {
            i3 = i | (composerStartRestartGroup.changed(font) ? 4 : 2);
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 == 0) {
            if ((i & 48) == 0) {
                modifier2 = modifier;
                i3 |= composerStartRestartGroup.changed(modifier2) ? 32 : 16;
            }
            if ((i3 & 19) != 18) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
            } else {
                if (i4 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-395006917, i3, -1, "com.example.xie.workbench.FontManagerPreview (FontGlyphPreview.kt:49)");
                }
                ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume = composerStartRestartGroup.consume(localContext);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                assets = ((Context) objConsume).getApplicationContext().getAssets();
                ProvidableCompositionLocal<NoteDemoStep> localNoteDemo = NoteDemoControlsKt.getLocalNoteDemo();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume2 = composerStartRestartGroup.consume(localNoteDemo);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                noteDemoStep = (NoteDemoStep) objConsume2;
                if (noteDemoStep != null) {
                    scene = noteDemoStep.getScene();
                } else {
                    scene = null;
                }
                if (scene == NoteDemoScene.FONT_MANAGER) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1644517639, "CC(remember):FontGlyphPreview.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = SnapshotIntStateKt.mutableIntStateOf(0);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                final MutableIntState mutableIntState = (MutableIntState) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (z2) {
                    revision = 0;
                } else {
                    revision = FontManager.INSTANCE.getRevision();
                }
                String id = font.getId();
                Integer numValueOf = Integer.valueOf(revision);
                Integer numValueOf2 = Integer.valueOf(FontManagerPreview$lambda$12(mutableIntState));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1644512074, "CC(remember):FontGlyphPreview.kt#9igjgp");
                boolean zChangedInstance = composerStartRestartGroup.changedInstance(assets) | composerStartRestartGroup.changed(z2);
                if ((i3 & 14) == 4) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z4 = z3 | zChangedInstance;
                fontGlyphPreviewKt$FontManagerPreview$result$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (!z4 || fontGlyphPreviewKt$FontManagerPreview$result$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                    fontGlyphPreviewKt$FontManagerPreview$result$2$1RememberedValue = new FontGlyphPreviewKt$FontManagerPreview$result$2$1(assets, z2, font, null);
                    composerStartRestartGroup.updateRememberedValue(fontGlyphPreviewKt$FontManagerPreview$result$2$1RememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                stateProduceState = SnapshotStateKt.produceState(null, id, numValueOf, numValueOf2, (Function2) fontGlyphPreviewKt$FontManagerPreview$result$2$1RememberedValue, composerStartRestartGroup, 6);
                Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(10.0f));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_4, Alignment.INSTANCE.getStart(), composerStartRestartGroup, 6);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier3);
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
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1622466188, "C60@3398L35,60@3367L656:FontGlyphPreview.kt#o00eoc");
                Modifier modifierNoteDemoTarget = NoteDemoControlsKt.noteDemoTarget(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "font_preview_info", composerStartRestartGroup, 54);
                Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_5 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(10.0f));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_5, Alignment.INSTANCE.getStart(), composerStartRestartGroup, 6);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierNoteDemoTarget);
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
                Updater.m4644setimpl(composerM4636constructorimpl2, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4644setimpl(composerM4636constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4640initimpl(composerM4636constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4642reconcileimpl(composerM4636constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4644setimpl(composerM4636constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -677409829, "C61@3535L10,61@3500L74:FontGlyphPreview.kt#o00eoc");
                Modifier modifier4 = modifier3;
                LocalizedUiKt.m8673UiTextIbK3jfQ(font.getName(), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, MaterialTheme.$stable).getTitleMedium(), false, composerStartRestartGroup, 0, 12582912, 65534);
                composer3 = composerStartRestartGroup;
                resultFontManagerPreview$lambda$15 = FontManagerPreview$lambda$15(stateProduceState);
                if (resultFontManagerPreview$lambda$15 != null) {
                    value2 = resultFontManagerPreview$lambda$15.getValue();
                    if (Result.m8702isFailureimpl(value2)) {
                        value2 = null;
                    }
                    gfontData = (GfontData) value2;
                } else {
                    gfontData = null;
                }
                if (gfontData == null) {
                    composer3.startReplaceGroup(-677306043);
                    composer3.endReplaceGroup();
                    str2 = "";
                } else {
                    composer3.startReplaceGroup(-677306042);
                    ComposerKt.sourceInformation(composer3, "*63@3772L10,63@3638L169,64@3964L10,64@3824L175");
                    String description = font.getDescription();
                    int size = gfontData.getGlyphs().size();
                    author = gfontData.getAuthor();
                    if (StringsKt.isBlank(author)) {
                        author = null;
                    }
                    if (author != null) {
                        str = " · " + author;
                    } else {
                        str = null;
                    }
                    if (str == null) {
                        str = "";
                    }
                    str2 = "";
                    LocalizedUiKt.m8673UiTextIbK3jfQ(description + " · " + size + " 字" + str, null, CloudColors.INSTANCE.m8559getMuted0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer3, MaterialTheme.$stable).getBodySmall(), false, composer3, KyberEngine.KyberPolyBytes, 0, 196602);
                    if (font.getImported()) {
                        String upperCase = font.getFormat().toUpperCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                        str3 = "导入 " + upperCase;
                    } else if (Intrinsics.areEqual(font.getFormat(), "gfont")) {
                        str3 = "默认字体包";
                    } else {
                        str3 = "随附开源字体 · OFL 1.1";
                    }
                    LocalizedUiKt.m8673UiTextIbK3jfQ("来源：" + str3, null, CloudColors.INSTANCE.m8559getMuted0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer3, MaterialTheme.$stable).getBodySmall(), false, composer3, KyberEngine.KyberPolyBytes, 0, 196602);
                    composer3 = composer3;
                    Unit unit2 = Unit.INSTANCE;
                    composer3.endReplaceGroup();
                    Unit unit3 = Unit.INSTANCE;
                }
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                resultFontManagerPreview$lambda$16 = FontManagerPreview$lambda$15(stateProduceState);
                if (resultFontManagerPreview$lambda$16 != null) {
                    value = resultFontManagerPreview$lambda$16.getValue();
                    if (Result.m8702isFailureimpl(value)) {
                        value = null;
                    }
                    gfontData2 = (GfontData) value;
                } else {
                    gfontData2 = null;
                }
                if (gfontData2 == null) {
                    composer3.startReplaceGroup(-1621812896);
                    composer3.endReplaceGroup();
                    unit = null;
                } else {
                    composer3.startReplaceGroup(-1621812895);
                    ComposerKt.sourceInformation(composer3, str2);
                    if (StringsKt.startsWith$default(font.getId(), "formula-", false, 2, (Object) null)) {
                        composer3.startReplaceGroup(-313844977);
                        ComposerKt.sourceInformation(composer3, "69@4128L83");
                        Composer composer4 = composer3;
                        FontSampleLine(gfontData2, "已录入字形", CollectionsKt.joinToString$default(CollectionsKt.take(CollectionsKt.sorted(gfontData2.getGlyphs().keySet()), 96), str2, null, null, 0, null, null, 62, null), 24, composer4, 3120);
                        composer3 = composer4;
                        composer3.endReplaceGroup();
                    } else {
                        composer3.startReplaceGroup(-1534140939);
                        ComposerKt.sourceInformation(composer3, "70@4230L21");
                        FontSamplePanel(gfontData2, composer3, 0);
                        composer3.endReplaceGroup();
                    }
                    Unit unit4 = Unit.INSTANCE;
                    composer3.endReplaceGroup();
                    unit = Unit.INSTANCE;
                }
                if (unit != null) {
                    composer2 = composer3;
                } else {
                    resultFontManagerPreview$lambda$17 = FontManagerPreview$lambda$15(stateProduceState);
                    if (resultFontManagerPreview$lambda$17 == null && Result.m8702isFailureimpl(resultFontManagerPreview$lambda$17.getValue())) {
                        composer3.startReplaceGroup(-1621580178);
                        ComposerKt.sourceInformation(composer3, "72@4304L62,73@4402L9,73@4379L32");
                        Result<GfontData> resultFontManagerPreview$lambda$18 = FontManagerPreview$lambda$15(stateProduceState);
                        if (resultFontManagerPreview$lambda$18 == null || (thM8699exceptionOrNullimpl = Result.m8699exceptionOrNullimpl(resultFontManagerPreview$lambda$18.getValue())) == null || (message = thM8699exceptionOrNullimpl.getMessage()) == null) {
                            message = "字体加载失败";
                        }
                        Composer composer5 = composer3;
                        LocalizedUiKt.m8673UiTextIbK3jfQ(message, null, CloudColors.INSTANCE.m8565getRed0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composer5, KyberEngine.KyberPolyBytes, 0, 262138);
                        composer3 = composer5;
                        ComposerKt.sourceInformationMarkerStart(composer3, -2130515558, "CC(remember):FontGlyphPreview.kt#9igjgp");
                        Object objRememberedValue2 = composer3.rememberedValue();
                        if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue2 = new Function0() { // from class: com.example.xie.workbench.FontGlyphPreviewKt$$ExternalSyntheticLambda3
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return FontGlyphPreviewKt.FontManagerPreview$lambda$23$lambda$22$lambda$21(mutableIntState);
                                }
                            };
                            composer3.updateRememberedValue(objRememberedValue2);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComponentsKt.SecondaryButton("重新加载", null, false, false, (Function0) objRememberedValue2, composer3, 24582, 14);
                        composer3.endReplaceGroup();
                        composer2 = composer3;
                    } else {
                        composer3.startReplaceGroup(-2130514772);
                        ComposerKt.sourceInformation(composer3, "74@4426L27");
                        composer2 = composer3;
                        ProgressIndicatorKt.m2996CircularProgressIndicator4lLiAd8(null, 0L, 0.0f, 0L, 0, 0.0f, composer2, 0, 63);
                        composer2.endReplaceGroup();
                    }
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier2 = modifier4;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.FontGlyphPreviewKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return FontGlyphPreviewKt.FontManagerPreview$lambda$24(font, modifier2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        modifier2 = modifier;
        if ((i3 & 19) != 18) {
            z = true;
        } else {
            z = false;
        }
        if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (i4 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-395006917, i3, -1, "com.example.xie.workbench.FontManagerPreview (FontGlyphPreview.kt:49)");
            }
            ProvidableCompositionLocal<Context> localContext2 = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume3 = composerStartRestartGroup.consume(localContext2);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            assets = ((Context) objConsume3).getApplicationContext().getAssets();
            ProvidableCompositionLocal<NoteDemoStep> localNoteDemo2 = NoteDemoControlsKt.getLocalNoteDemo();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume4 = composerStartRestartGroup.consume(localNoteDemo2);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            noteDemoStep = (NoteDemoStep) objConsume4;
            if (noteDemoStep != null) {
                scene = noteDemoStep.getScene();
            } else {
                scene = null;
            }
            if (scene == NoteDemoScene.FONT_MANAGER) {
                z2 = true;
            } else {
                z2 = false;
            }
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1644517639, "CC(remember):FontGlyphPreview.kt#9igjgp");
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SnapshotIntStateKt.mutableIntStateOf(0);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final MutableIntState mutableIntState2 = (MutableIntState) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (z2) {
                revision = 0;
            } else {
                revision = FontManager.INSTANCE.getRevision();
            }
            String id2 = font.getId();
            Integer numValueOf3 = Integer.valueOf(revision);
            Integer numValueOf4 = Integer.valueOf(FontManagerPreview$lambda$12(mutableIntState2));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1644512074, "CC(remember):FontGlyphPreview.kt#9igjgp");
            boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(assets) | composerStartRestartGroup.changed(z2);
            if ((i3 & 14) == 4) {
                z3 = true;
            } else {
                z3 = false;
            }
            z4 = z3 | zChangedInstance2;
            fontGlyphPreviewKt$FontManagerPreview$result$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (!z4) {
                fontGlyphPreviewKt$FontManagerPreview$result$2$1RememberedValue = new FontGlyphPreviewKt$FontManagerPreview$result$2$1(assets, z2, font, null);
                composerStartRestartGroup.updateRememberedValue(fontGlyphPreviewKt$FontManagerPreview$result$2$1RememberedValue);
            } else {
                fontGlyphPreviewKt$FontManagerPreview$result$2$1RememberedValue = new FontGlyphPreviewKt$FontManagerPreview$result$2$1(assets, z2, font, null);
                composerStartRestartGroup.updateRememberedValue(fontGlyphPreviewKt$FontManagerPreview$result$2$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            stateProduceState = SnapshotStateKt.produceState(null, id2, numValueOf3, numValueOf4, (Function2) fontGlyphPreviewKt$FontManagerPreview$result$2$1RememberedValue, composerStartRestartGroup, 6);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_6 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(10.0f));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_6, Alignment.INSTANCE.getStart(), composerStartRestartGroup, 6);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier3);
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
            Updater.m4644setimpl(composerM4636constructorimpl3, measurePolicyColumnMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(composerM4636constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(composerM4636constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(composerM4636constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(composerM4636constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1622466188, "C60@3398L35,60@3367L656:FontGlyphPreview.kt#o00eoc");
            Modifier modifierNoteDemoTarget2 = NoteDemoControlsKt.noteDemoTarget(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "font_preview_info", composerStartRestartGroup, 54);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_7 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(10.0f));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy4 = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_7, Alignment.INSTANCE.getStart(), composerStartRestartGroup, 6);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierNoteDemoTarget2);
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
            Composer composerM4636constructorimpl4 = Updater.m4636constructorimpl(composerStartRestartGroup);
            Updater.m4644setimpl(composerM4636constructorimpl4, measurePolicyColumnMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(composerM4636constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(composerM4636constructorimpl4, Integer.valueOf(iHashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(composerM4636constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(composerM4636constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance4 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -677409829, "C61@3535L10,61@3500L74:FontGlyphPreview.kt#o00eoc");
            Modifier modifier5 = modifier3;
            LocalizedUiKt.m8673UiTextIbK3jfQ(font.getName(), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, MaterialTheme.$stable).getTitleMedium(), false, composerStartRestartGroup, 0, 12582912, 65534);
            composer3 = composerStartRestartGroup;
            resultFontManagerPreview$lambda$15 = FontManagerPreview$lambda$15(stateProduceState);
            if (resultFontManagerPreview$lambda$15 != null) {
                value2 = resultFontManagerPreview$lambda$15.getValue();
                if (Result.m8702isFailureimpl(value2)) {
                    value2 = null;
                }
                gfontData = (GfontData) value2;
            } else {
                gfontData = null;
            }
            if (gfontData == null) {
                composer3.startReplaceGroup(-677306043);
                composer3.endReplaceGroup();
                str2 = "";
            } else {
                composer3.startReplaceGroup(-677306042);
                ComposerKt.sourceInformation(composer3, "*63@3772L10,63@3638L169,64@3964L10,64@3824L175");
                String description2 = font.getDescription();
                int size2 = gfontData.getGlyphs().size();
                author = gfontData.getAuthor();
                if (StringsKt.isBlank(author)) {
                    author = null;
                }
                if (author != null) {
                    str = " · " + author;
                } else {
                    str = null;
                }
                if (str == null) {
                    str = "";
                }
                str2 = "";
                LocalizedUiKt.m8673UiTextIbK3jfQ(description2 + " · " + size2 + " 字" + str, null, CloudColors.INSTANCE.m8559getMuted0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer3, MaterialTheme.$stable).getBodySmall(), false, composer3, KyberEngine.KyberPolyBytes, 0, 196602);
                if (font.getImported()) {
                    String upperCase2 = font.getFormat().toUpperCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
                    str3 = "导入 " + upperCase2;
                } else if (Intrinsics.areEqual(font.getFormat(), "gfont")) {
                    str3 = "默认字体包";
                } else {
                    str3 = "随附开源字体 · OFL 1.1";
                }
                LocalizedUiKt.m8673UiTextIbK3jfQ("来源：" + str3, null, CloudColors.INSTANCE.m8559getMuted0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer3, MaterialTheme.$stable).getBodySmall(), false, composer3, KyberEngine.KyberPolyBytes, 0, 196602);
                composer3 = composer3;
                Unit unit5 = Unit.INSTANCE;
                composer3.endReplaceGroup();
                Unit unit6 = Unit.INSTANCE;
            }
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            resultFontManagerPreview$lambda$16 = FontManagerPreview$lambda$15(stateProduceState);
            if (resultFontManagerPreview$lambda$16 != null) {
                value = resultFontManagerPreview$lambda$16.getValue();
                if (Result.m8702isFailureimpl(value)) {
                    value = null;
                }
                gfontData2 = (GfontData) value;
            } else {
                gfontData2 = null;
            }
            if (gfontData2 == null) {
                composer3.startReplaceGroup(-1621812896);
                composer3.endReplaceGroup();
                unit = null;
            } else {
                composer3.startReplaceGroup(-1621812895);
                ComposerKt.sourceInformation(composer3, str2);
                if (StringsKt.startsWith$default(font.getId(), "formula-", false, 2, (Object) null)) {
                    composer3.startReplaceGroup(-313844977);
                    ComposerKt.sourceInformation(composer3, "69@4128L83");
                    Composer composer6 = composer3;
                    FontSampleLine(gfontData2, "已录入字形", CollectionsKt.joinToString$default(CollectionsKt.take(CollectionsKt.sorted(gfontData2.getGlyphs().keySet()), 96), str2, null, null, 0, null, null, 62, null), 24, composer6, 3120);
                    composer3 = composer6;
                    composer3.endReplaceGroup();
                } else {
                    composer3.startReplaceGroup(-1534140939);
                    ComposerKt.sourceInformation(composer3, "70@4230L21");
                    FontSamplePanel(gfontData2, composer3, 0);
                    composer3.endReplaceGroup();
                }
                Unit unit7 = Unit.INSTANCE;
                composer3.endReplaceGroup();
                unit = Unit.INSTANCE;
            }
            if (unit != null) {
                composer2 = composer3;
            } else {
                resultFontManagerPreview$lambda$17 = FontManagerPreview$lambda$15(stateProduceState);
                if (resultFontManagerPreview$lambda$17 == null) {
                }
                composer3.startReplaceGroup(-2130514772);
                ComposerKt.sourceInformation(composer3, "74@4426L27");
                composer2 = composer3;
                ProgressIndicatorKt.m2996CircularProgressIndicator4lLiAd8(null, 0L, 0.0f, 0L, 0, 0.0f, composer2, 0, 63);
                composer2.endReplaceGroup();
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier2 = modifier5;
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.FontGlyphPreviewKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FontGlyphPreviewKt.FontManagerPreview$lambda$24(font, modifier2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final int FontManagerPreview$lambda$12(MutableIntState mutableIntState) {
        return mutableIntState.getIntValue();
    }

    static final Unit FontManagerPreview$lambda$23$lambda$22$lambda$21(MutableIntState mutableIntState) {
        mutableIntState.setIntValue(FontManagerPreview$lambda$12(mutableIntState) + 1);
        return Unit.INSTANCE;
    }

    public static final void FontSamplePanel(GfontData gfontData, Composer composer, final int i) {
        int i2;
        final GfontData data = gfontData;
        Intrinsics.checkNotNullParameter(data, "data");
        Composer composerStartRestartGroup = composer.startRestartGroup(1522738478);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(FontSamplePanel)N(data)80@4517L722:FontGlyphPreview.kt#o00eoc");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(data) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1522738478, i2, -1, "com.example.xie.workbench.FontSamplePanel (FontGlyphPreview.kt:79)");
            }
            Modifier modifierTestTag = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "font_manager_samples");
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(10.0f));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_4, Alignment.INSTANCE.getStart(), composerStartRestartGroup, 6);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierTestTag);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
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
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 263425421, "C81@4639L44,82@4692L84,83@4785L98,84@4892L41,85@4973L36,85@4942L291:FontGlyphPreview.kt#o00eoc");
            int i3 = i2 & 14;
            int i4 = i3 | 3504;
            FontSampleLine(data, "中文", "中文字体书写效果 永恒之道", 24, composerStartRestartGroup, i4);
            FontSampleLine(gfontData, "英文", "ABCDEFGHIJKLMNOPQRSTUVWXYZ abcdefghijklmnopqrstuvwxyz", 22, composerStartRestartGroup, i4);
            FontSampleLine(gfontData, "俄文", "АБВГДЕЁЖЗИЙКЛМНОПРСТУФХЦЧШЩЪЫЬЭЮЯ абвгдеёжзийклмнопрстуфхцчшщъыьэюя", 22, composerStartRestartGroup, i4);
            FontSampleLine(gfontData, "数字", "0123456789", 26, composerStartRestartGroup, i4);
            Modifier modifierNoteDemoTarget = NoteDemoControlsKt.noteDemoTarget(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "font_preview_sizes", composerStartRestartGroup, 54);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_5 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(10.0f));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_5, Alignment.INSTANCE.getStart(), composerStartRestartGroup, 6);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierNoteDemoTarget);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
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
            Updater.m4644setimpl(composerM4636constructorimpl2, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(composerM4636constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(composerM4636constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(composerM4636constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(composerM4636constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1669984438, "C86@5108L10,86@5076L54:FontGlyphPreview.kt#o00eoc");
            LocalizedUiKt.m8673UiTextIbK3jfQ("字号对比", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, MaterialTheme.$stable).getTitleSmall(), false, composerStartRestartGroup, 6, 0, 196606);
            composerStartRestartGroup.startReplaceGroup(-638864118);
            ComposerKt.sourceInformation(composerStartRestartGroup, "*87@5175L48");
            Iterator it = CollectionsKt.listOf((Object[]) new Integer[]{12, 18, 24, 36}).iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                FontSampleLine(gfontData, String.valueOf(iIntValue), "永恒之道 ABC 123", iIntValue, composerStartRestartGroup, i3 | KyberEngine.KyberPolyBytes);
            }
            data = gfontData;
            composerStartRestartGroup.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.FontGlyphPreviewKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FontGlyphPreviewKt.FontSamplePanel$lambda$27(data, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void FontSampleLine(final GfontData gfontData, final String str, String str2, final int i, Composer composer, final int i2) {
        int i3;
        final String str3 = str2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-421793457);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(FontSampleLine)N(data,label,text,em)94@5410L127,94@5351L186,95@5573L10,95@5542L68,96@5642L7,97@5708L632,97@5664L676:FontGlyphPreview.kt#o00eoc");
        if ((i2 & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(gfontData) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(str) ? 32 : 16;
        }
        if ((i2 & KyberEngine.KyberPolyBytes) == 0) {
            i3 |= composerStartRestartGroup.changed(str3) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= composerStartRestartGroup.changed(i) ? 2048 : 1024;
        }
        int i4 = i3;
        if (!composerStartRestartGroup.shouldExecute((i4 & 1171) != 1170, i4 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-421793457, i4, -1, "com.example.xie.workbench.FontSampleLine (FontGlyphPreview.kt:93)");
            }
            String sha256 = gfontData.getSha256();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1616580882, "CC(remember):FontGlyphPreview.kt#9igjgp");
            int i5 = i4 & 896;
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(gfontData) | (i5 == 256);
            FontGlyphPreviewKt$FontSampleLine$samples$2$1 fontGlyphPreviewKt$FontSampleLine$samples$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || fontGlyphPreviewKt$FontSampleLine$samples$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                fontGlyphPreviewKt$FontSampleLine$samples$2$1RememberedValue = new FontGlyphPreviewKt$FontSampleLine$samples$2$1(str3, gfontData, null);
                composerStartRestartGroup.updateRememberedValue(fontGlyphPreviewKt$FontSampleLine$samples$2$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final State stateProduceState = SnapshotStateKt.produceState(null, sha256, str2, (Function2) fontGlyphPreviewKt$FontSampleLine$samples$2$1RememberedValue, composerStartRestartGroup, i5 | 6);
            str3 = str2;
            LocalizedUiKt.m8673UiTextIbK3jfQ(str, null, CloudColors.INSTANCE.m8559getMuted0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, MaterialTheme.$stable).getLabelMedium(), false, composerStartRestartGroup, ((i4 >> 3) & 14) | KyberEngine.KyberPolyBytes, 0, 196602);
            composerStartRestartGroup = composerStartRestartGroup;
            ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localDensity);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final float fontScale = ((Density) objConsume).getFontScale();
            BoxWithConstraintsKt.BoxWithConstraints(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), null, false, ComposableLambdaKt.rememberComposableLambda(-1500809031, true, new Function3() { // from class: com.example.xie.workbench.FontGlyphPreviewKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return FontGlyphPreviewKt.FontSampleLine$lambda$35(i, fontScale, str3, stateProduceState, (BoxWithConstraintsScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 3078, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.FontGlyphPreviewKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FontGlyphPreviewKt.FontSampleLine$lambda$36(gfontData, str, str3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit FontSampleLine$lambda$35$lambda$34$lambda$33(float f, State state, int i, DrawScope Canvas) {
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        float f2 = Canvas.mo1034toPx0680j_4(f);
        Path Path = AndroidPath_androidKt.Path();
        List<List<PenStroke>> listFontSampleLine$lambda$29 = FontSampleLine$lambda$29(state);
        if (listFontSampleLine$lambda$29 != null) {
            int i2 = 0;
            for (Object obj : listFontSampleLine$lambda$29) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                float f3 = (i2 % i) * f2;
                float f4 = (i2 / i) * f2 * 1.35f;
                Iterator it = ((List) obj).iterator();
                while (it.hasNext()) {
                    int i4 = 0;
                    for (Object obj2 : ((PenStroke) it.next()).getPoints()) {
                        int i5 = i4 + 1;
                        if (i4 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        PenPoint penPoint = (PenPoint) obj2;
                        if (i4 == 0) {
                            Path.moveTo((penPoint.getX() * f2) + f3, (penPoint.getY() * f2) + f4);
                        } else {
                            Path.lineTo((penPoint.getX() * f2) + f3, (penPoint.getY() * f2) + f4);
                        }
                        i4 = i5;
                    }
                }
                i2 = i3;
            }
        }
        DrawScope.m5930drawPathLG529CI$default(Canvas, Path, CloudColors.INSTANCE.m8557getInk0d7_KjU(), 0.0f, new Stroke(Canvas.mo1034toPx0680j_4(C1364Dp.m8149constructorimpl(0.8f)), 0.0f, StrokeCap.INSTANCE.m5741getRoundKaPHkGw(), StrokeJoin.INSTANCE.m5752getRoundLxFBmk8(), null, 18, null), null, 0, 52, null);
        return Unit.INSTANCE;
    }

    private static final Result<List<PenStroke>> FontGlyphPreview$lambda$1(State<? extends Result<? extends List<PenStroke>>> state) {
        return (Result) state.getValue();
    }

    private static final Result<GfontData> FontManagerPreview$lambda$15(State<Result<GfontData>> state) {
        return state.getValue();
    }

    private static final List<List<PenStroke>> FontSampleLine$lambda$29(State<? extends List<? extends List<PenStroke>>> state) {
        return (List) state.getValue();
    }

    static final Unit FontSampleLine$lambda$35(int i, float f, String str, final State state, BoxWithConstraintsScope BoxWithConstraints, Composer composer, int i2) {
        Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
        ComposerKt.sourceInformation(composer, "C99@5903L431,99@5847L487:FontGlyphPreview.kt#o00eoc");
        if ((i2 & 6) == 0) {
            i2 |= composer.changed(BoxWithConstraints) ? 4 : 2;
        }
        if (composer.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1500809031, i2, -1, "com.example.xie.workbench.FontSampleLine.<anonymous> (FontGlyphPreview.kt:98)");
            }
            final float fM8149constructorimpl = C1364Dp.m8149constructorimpl(i * f);
            final int iCoerceAtLeast = RangesKt.coerceAtLeast((int) (BoxWithConstraints.mo1343getMaxWidthD9Ej5fM() / fM8149constructorimpl), 1);
            Modifier modifierM1479height3ABfNKs = SizeKt.m1479height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), C1364Dp.m8149constructorimpl(C1364Dp.m8149constructorimpl(1.35f * fM8149constructorimpl) * (((str.length() + iCoerceAtLeast) - 1) / iCoerceAtLeast)));
            ComposerKt.sourceInformationMarkerStart(composer, 831539336, "CC(remember):FontGlyphPreview.kt#9igjgp");
            boolean zChanged = composer.changed(fM8149constructorimpl) | composer.changed(state) | composer.changed(iCoerceAtLeast);
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.example.xie.workbench.FontGlyphPreviewKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FontGlyphPreviewKt.FontSampleLine$lambda$35$lambda$34$lambda$33(fM8149constructorimpl, state, iCoerceAtLeast, (DrawScope) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            CanvasKt.Canvas(modifierM1479height3ABfNKs, (Function1) objRememberedValue, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
