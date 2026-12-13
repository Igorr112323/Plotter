package com.example.xie.workbench;

import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxWithConstraintsKt;
import androidx.compose.foundation.layout.BoxWithConstraintsScope;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.MaterialTheme;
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
import androidx.compose.p000ui.platform.CompositionLocalsKt;
import androidx.compose.p000ui.platform.TestTagKt;
import androidx.compose.p000ui.semantics.SemanticsPropertiesKt;
import androidx.compose.p000ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.p000ui.unit.C0747Dp;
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
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.example.xie.p003ui.theme.CloudColors;
import com.example.xie.workbench.localization.LocalizedUiKt;
import com.example.xie.workbench.localization.UiRuntime;
import com.example.xie.workbench.writing.GfontData;
import com.example.xie.workbench.writing.InkBounds;
import com.example.xie.workbench.writing.PenPoint;
import com.example.xie.workbench.writing.PenStroke;
import java.util.Iterator;
import java.util.List;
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
import org.bouncycastle.asn1.cmc.BodyPartID;
import org.bouncycastle.i18n.TextBundle;
import org.bouncycastle.jcajce.util.AnnotatedPrivateKey;
import org.bouncycastle.pqc.crypto.crystals.kyber.KyberEngine;

/* compiled from: FontGlyphPreview.kt */
@Metadata(m443d1 = {"\u0000>\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u0007¢\u0006\u0002\u0010\u0006\u001a\u001f\u0010\u0007\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u0007¢\u0006\u0002\u0010\u0006\u001a\u0015\u0010\b\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\nH\u0007¢\u0006\u0002\u0010\u000b\u001a-\u0010\f\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0011H\u0003¢\u0006\u0002\u0010\u0012¨\u0006\u0013²\u0006\u0018\u0010\u0014\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u0016\u0018\u00010\u0015X\u008a\u0084\u0002²\u0006\n\u0010\u0018\u001a\u00020\u0011X\u008a\u008e\u0002²\u0006\u0012\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0015X\u008a\u0084\u0002²\u0006\u0018\u0010\u001a\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u0016\u0018\u00010\u0016X\u008a\u0084\u0002"}, m444d2 = {"FontGlyphPreview", "", "font", "Lcom/example/xie/workbench/BundledFont;", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/example/xie/workbench/BundledFont;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "FontManagerPreview", "FontSamplePanel", "data", "Lcom/example/xie/workbench/writing/GfontData;", "(Lcom/example/xie/workbench/writing/GfontData;Landroidx/compose/runtime/Composer;I)V", "FontSampleLine", AnnotatedPrivateKey.LABEL, "", TextBundle.TEXT_ENTRY, "em", "", "(Lcom/example/xie/workbench/writing/GfontData;Ljava/lang/String;Ljava/lang/String;ILandroidx/compose/runtime/Composer;I)V", "app", "sample", "Lkotlin/Result;", "", "Lcom/example/xie/workbench/writing/PenStroke;", "retry", "result", "samples"}, m445k = 2, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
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

    /* JADX WARN: Removed duplicated region for block: B:13:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:61:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x02b3  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void FontGlyphPreview(final com.example.xie.workbench.BundledFont r30, androidx.compose.p000ui.Modifier r31, androidx.compose.runtime.Composer r32, final int r33, final int r34) {
        /*
            Method dump skipped, instructions count: 710
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.FontGlyphPreviewKt.FontGlyphPreview(com.example.xie.workbench.BundledFont, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int, int):void");
    }

    static final Unit FontGlyphPreview$lambda$4$lambda$3(BundledFont bundledFont, SemanticsPropertyReceiver semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        SemanticsPropertiesKt.setContentDescription(semantics, UiRuntime.INSTANCE.text(bundledFont.getName() + "字形预览"));
        return Unit.INSTANCE;
    }

    static final Unit FontGlyphPreview$lambda$8$lambda$7(InkBounds inkBounds, List list, DrawScope Canvas) {
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        float min = Math.min(Float.intBitsToFloat((int) (Canvas.mo5940getSizeNHjbRc() >> 32)) / Math.max(1.0f, inkBounds.getRight() - inkBounds.getLeft()), Float.intBitsToFloat((int) (Canvas.mo5940getSizeNHjbRc() & BodyPartID.bodyIdMax)) / Math.max(1.0f, inkBounds.getBottom() - inkBounds.getTop()));
        float intBitsToFloat = (Float.intBitsToFloat((int) (Canvas.mo5940getSizeNHjbRc() >> 32)) - ((inkBounds.getRight() - inkBounds.getLeft()) * min)) / 2.0f;
        float intBitsToFloat2 = (Float.intBitsToFloat((int) (Canvas.mo5940getSizeNHjbRc() & BodyPartID.bodyIdMax)) - ((inkBounds.getBottom() - inkBounds.getTop()) * min)) / 2.0f;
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
                float x = ((penPoint.getX() - inkBounds.getLeft()) * min) + intBitsToFloat;
                float y = ((penPoint.getY() - inkBounds.getTop()) * min) + intBitsToFloat2;
                if (i == 0) {
                    Path.moveTo(x, y);
                } else {
                    Path.lineTo(x, y);
                }
                i = i2;
            }
        }
        DrawScope.m5930drawPathLG529CI$default(Canvas, Path, CloudColors.INSTANCE.m8552getBlueStrong0d7_KjU(), 0.0f, new Stroke(Canvas.mo1034toPx0680j_4(C0747Dp.m8149constructorimpl(1.0f)), 0.0f, StrokeCap.INSTANCE.m5741getRoundKaPHkGw(), StrokeJoin.INSTANCE.m5752getRoundLxFBmk8(), null, 18, null), null, 0, 52, null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:129:0x05c7  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x05c1  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x05d2  */
    /* JADX WARN: Removed duplicated region for block: B:95:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void FontManagerPreview(final com.example.xie.workbench.BundledFont r36, androidx.compose.p000ui.Modifier r37, androidx.compose.runtime.Composer r38, final int r39, final int r40) {
        /*
            Method dump skipped, instructions count: 1505
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.FontGlyphPreviewKt.FontManagerPreview(com.example.xie.workbench.BundledFont, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int, int):void");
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
        Composer startRestartGroup = composer.startRestartGroup(1522738478);
        ComposerKt.sourceInformation(startRestartGroup, "C(FontSamplePanel)N(data)80@4517L722:FontGlyphPreview.kt#o00eoc");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(data) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1522738478, i2, -1, "com.example.xie.workbench.FontSamplePanel (FontGlyphPreview.kt:79)");
            }
            Modifier testTag = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "font_manager_samples");
            Arrangement.HorizontalOrVertical m1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C0747Dp.m8149constructorimpl(10.0f));
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(m1317spacedBy0680j_4, Alignment.INSTANCE.getStart(), startRestartGroup, 6);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, testTag);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(startRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            startRestartGroup.startReusableNode();
            if (startRestartGroup.getInserting()) {
                startRestartGroup.createNode(constructor);
            } else {
                startRestartGroup.useNode();
            }
            Composer m4636constructorimpl = Updater.m4636constructorimpl(startRestartGroup);
            Updater.m4644setimpl(m4636constructorimpl, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(m4636constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(m4636constructorimpl, Integer.valueOf(hashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(m4636constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(m4636constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 263425421, "C81@4639L44,82@4692L84,83@4785L98,84@4892L41,85@4973L36,85@4942L291:FontGlyphPreview.kt#o00eoc");
            int i3 = i2 & 14;
            int i4 = i3 | 3504;
            FontSampleLine(data, "中文", "中文字体书写效果 永恒之道", 24, startRestartGroup, i4);
            FontSampleLine(gfontData, "英文", "ABCDEFGHIJKLMNOPQRSTUVWXYZ abcdefghijklmnopqrstuvwxyz", 22, startRestartGroup, i4);
            FontSampleLine(gfontData, "俄文", "АБВГДЕЁЖЗИЙКЛМНОПРСТУФХЦЧШЩЪЫЬЭЮЯ абвгдеёжзийклмнопрстуфхцчшщъыьэюя", 22, startRestartGroup, i4);
            FontSampleLine(gfontData, "数字", "0123456789", 26, startRestartGroup, i4);
            Modifier noteDemoTarget = NoteDemoControlsKt.noteDemoTarget(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "font_preview_sizes", startRestartGroup, 54);
            Arrangement.HorizontalOrVertical m1317spacedBy0680j_42 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C0747Dp.m8149constructorimpl(10.0f));
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(m1317spacedBy0680j_42, Alignment.INSTANCE.getStart(), startRestartGroup, 6);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap2 = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(startRestartGroup, noteDemoTarget);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(startRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            startRestartGroup.startReusableNode();
            if (startRestartGroup.getInserting()) {
                startRestartGroup.createNode(constructor2);
            } else {
                startRestartGroup.useNode();
            }
            Composer m4636constructorimpl2 = Updater.m4636constructorimpl(startRestartGroup);
            Updater.m4644setimpl(m4636constructorimpl2, columnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(m4636constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(m4636constructorimpl2, Integer.valueOf(hashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(m4636constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(m4636constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1669984438, "C86@5108L10,86@5076L54:FontGlyphPreview.kt#o00eoc");
            LocalizedUiKt.m8673UiTextIbK3jfQ("字号对比", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(startRestartGroup, MaterialTheme.$stable).getTitleSmall(), false, startRestartGroup, 6, 0, 196606);
            startRestartGroup.startReplaceGroup(-638864118);
            ComposerKt.sourceInformation(startRestartGroup, "*87@5175L48");
            Iterator it = CollectionsKt.listOf((Object[]) new Integer[]{12, 18, 24, 36}).iterator();
            while (it.hasNext()) {
                int intValue = ((Number) it.next()).intValue();
                FontSampleLine(gfontData, String.valueOf(intValue), "永恒之道 ABC 123", intValue, startRestartGroup, i3 | KyberEngine.KyberPolyBytes);
            }
            data = gfontData;
            startRestartGroup.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            startRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            startRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.FontGlyphPreviewKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FontGlyphPreviewKt.FontSamplePanel$lambda$27(GfontData.this, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void FontSampleLine(final GfontData gfontData, final String str, String str2, final int i, Composer composer, final int i2) {
        int i3;
        final String str3 = str2;
        Composer startRestartGroup = composer.startRestartGroup(-421793457);
        ComposerKt.sourceInformation(startRestartGroup, "C(FontSampleLine)N(data,label,text,em)94@5410L127,94@5351L186,95@5573L10,95@5542L68,96@5642L7,97@5708L632,97@5664L676:FontGlyphPreview.kt#o00eoc");
        if ((i2 & 6) == 0) {
            i3 = (startRestartGroup.changedInstance(gfontData) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= startRestartGroup.changed(str) ? 32 : 16;
        }
        if ((i2 & KyberEngine.KyberPolyBytes) == 0) {
            i3 |= startRestartGroup.changed(str3) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= startRestartGroup.changed(i) ? 2048 : 1024;
        }
        int i4 = i3;
        if (!startRestartGroup.shouldExecute((i4 & 1171) != 1170, i4 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-421793457, i4, -1, "com.example.xie.workbench.FontSampleLine (FontGlyphPreview.kt:93)");
            }
            String sha256 = gfontData.getSha256();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1616580882, "CC(remember):FontGlyphPreview.kt#9igjgp");
            int i5 = i4 & 896;
            boolean changedInstance = startRestartGroup.changedInstance(gfontData) | (i5 == 256);
            FontGlyphPreviewKt$FontSampleLine$samples$2$1 rememberedValue = startRestartGroup.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new FontGlyphPreviewKt$FontSampleLine$samples$2$1(str3, gfontData, null);
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final State produceState = SnapshotStateKt.produceState(null, sha256, str2, (Function2) rememberedValue, startRestartGroup, i5 | 6);
            str3 = str2;
            LocalizedUiKt.m8673UiTextIbK3jfQ(str, null, CloudColors.INSTANCE.m8559getMuted0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(startRestartGroup, MaterialTheme.$stable).getLabelMedium(), false, startRestartGroup, ((i4 >> 3) & 14) | KyberEngine.KyberPolyBytes, 0, 196602);
            startRestartGroup = startRestartGroup;
            ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localDensity);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final float fontScale = ((Density) consume).getFontScale();
            BoxWithConstraintsKt.BoxWithConstraints(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), null, false, ComposableLambdaKt.rememberComposableLambda(-1500809031, true, new Function3() { // from class: com.example.xie.workbench.FontGlyphPreviewKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return FontGlyphPreviewKt.FontSampleLine$lambda$35(i, fontScale, str3, produceState, (BoxWithConstraintsScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, startRestartGroup, 54), startRestartGroup, 3078, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.FontGlyphPreviewKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FontGlyphPreviewKt.FontSampleLine$lambda$36(GfontData.this, str, str3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit FontSampleLine$lambda$35$lambda$34$lambda$33(float f, State state, int i, DrawScope Canvas) {
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        float f2 = Canvas.mo1034toPx0680j_4(f);
        Path Path = AndroidPath_androidKt.Path();
        List<List<PenStroke>> FontSampleLine$lambda$29 = FontSampleLine$lambda$29(state);
        if (FontSampleLine$lambda$29 != null) {
            int i2 = 0;
            for (Object obj : FontSampleLine$lambda$29) {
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
        DrawScope.m5930drawPathLG529CI$default(Canvas, Path, CloudColors.INSTANCE.m8557getInk0d7_KjU(), 0.0f, new Stroke(Canvas.mo1034toPx0680j_4(C0747Dp.m8149constructorimpl(0.8f)), 0.0f, StrokeCap.INSTANCE.m5741getRoundKaPHkGw(), StrokeJoin.INSTANCE.m5752getRoundLxFBmk8(), null, 18, null), null, 0, 52, null);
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
            final float m8149constructorimpl = C0747Dp.m8149constructorimpl(i * f);
            final int coerceAtLeast = RangesKt.coerceAtLeast((int) (BoxWithConstraints.mo1343getMaxWidthD9Ej5fM() / m8149constructorimpl), 1);
            Modifier m1479height3ABfNKs = SizeKt.m1479height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), C0747Dp.m8149constructorimpl(C0747Dp.m8149constructorimpl(1.35f * m8149constructorimpl) * (((str.length() + coerceAtLeast) - 1) / coerceAtLeast)));
            ComposerKt.sourceInformationMarkerStart(composer, 831539336, "CC(remember):FontGlyphPreview.kt#9igjgp");
            boolean changed = composer.changed(m8149constructorimpl) | composer.changed(state) | composer.changed(coerceAtLeast);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.example.xie.workbench.FontGlyphPreviewKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FontGlyphPreviewKt.FontSampleLine$lambda$35$lambda$34$lambda$33(m8149constructorimpl, state, coerceAtLeast, (DrawScope) obj);
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            CanvasKt.Canvas(m1479height3ABfNKs, (Function1) rememberedValue, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
