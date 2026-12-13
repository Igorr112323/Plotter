package com.example.xie.workbench.fonts;

import android.content.res.Configuration;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsetsPadding_androidKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.AndroidAlertDialog_androidKt;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.DividerKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.p000ui.Alignment;
import androidx.compose.p000ui.ComposedModifierKt;
import androidx.compose.p000ui.Modifier;
import androidx.compose.p000ui.layout.MeasurePolicy;
import androidx.compose.p000ui.node.ComposeUiNode;
import androidx.compose.p000ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p000ui.platform.CompositionLocalsKt;
import androidx.compose.p000ui.platform.TestTagKt;
import androidx.compose.p000ui.platform.WindowInfo;
import androidx.compose.p000ui.text.style.TextAlign;
import androidx.compose.p000ui.unit.C0747Dp;
import androidx.compose.p000ui.unit.Density;
import androidx.compose.p000ui.window.DialogProperties;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.runtime.saveable.SaveableStateHolder;
import androidx.compose.runtime.saveable.SaveableStateHolderKt;
import androidx.core.app.NotificationCompat;
import androidx.profileinstaller.ProfileVerifier;
import com.example.xie.p003ui.theme.CloudColors;
import com.example.xie.workbench.ComponentsKt;
import com.example.xie.workbench.NoteDemoControlsKt;
import com.example.xie.workbench.fonts.ComponentComposer;
import com.example.xie.workbench.localization.LocalizedUiKt;
import com.google.android.gms.common.internal.ImagesContract;
import com.tom_roush.pdfbox.contentstream.operator.OperatorName;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KFunction;
import org.bouncycastle.asn1.cmc.BodyPartID;
import org.bouncycastle.i18n.ErrorBundle;
import org.bouncycastle.jcajce.util.AnnotatedPrivateKey;
import org.bouncycastle.pqc.crypto.crystals.kyber.KyberEngine;
import org.opencv.videoio.Videoio;

/* compiled from: AiCaptureDialogs.kt */
@Metadata(m443d1 = {"\u0000N\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u001d\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0001¢\u0006\u0002\u0010\u0006\u001ae\u0010\u0007\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00052\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00010\f2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00010\u000e2\u001c\u0010\u0010\u001a\u0018\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00010\u000e¢\u0006\u0002\b\u0012¢\u0006\u0002\b\u0013H\u0003¢\u0006\u0002\u0010\u0014\u001a=\u0010\u0015\u001a\u00020\u00012\u0006\u0010\u0016\u001a\u00020\u00052\b\b\u0002\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u00182\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00010\u000eH\u0001¢\u0006\u0002\u0010\u001a\u001a\u0015\u0010\u001b\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0001¢\u0006\u0002\u0010\u001c\u001a\u0015\u0010\u001d\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0003¢\u0006\u0002\u0010\u001c\u001a2\u0010\u001e\u001a\u00020\u00012\b\u0010\u001f\u001a\u0004\u0018\u00010\u00182\u0006\u0010 \u001a\u00020\u00182\u0011\u0010!\u001a\r\u0012\u0004\u0012\u00020\u00010\f¢\u0006\u0002\b\u0012H\u0003¢\u0006\u0002\u0010\"\u001a\u001d\u0010#\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0005H\u0003¢\u0006\u0002\u0010\u0006\u001a\u0015\u0010$\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0003¢\u0006\u0002\u0010\u001c\u001a\u001f\u0010%\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010&\u001a\u00020'H\u0003¢\u0006\u0002\u0010(¨\u0006)²\u0006\f\u0010*\u001a\u0004\u0018\u00010\u0018X\u008a\u008e\u0002²\u0006\n\u0010+\u001a\u00020\u0005X\u008a\u008e\u0002²\u0006\n\u0010,\u001a\u00020\u0005X\u008a\u008e\u0002"}, m444d2 = {"AiCaptureMethods", "", OperatorName.SET_LINE_WIDTH, "Lcom/example/xie/workbench/fonts/FontWorkspace;", "editable", "", "(Lcom/example/xie/workbench/fonts/FontWorkspace;ZLandroidx/compose/runtime/Composer;I)V", "AiCaptureDialog", "method", "Lcom/example/xie/workbench/fonts/AiCaptureMethod;", "canGenerate", "onClose", "Lkotlin/Function0;", "onGenerate", "Lkotlin/Function1;", "", "content", "Landroidx/compose/foundation/layout/ColumnScope;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "(Lcom/example/xie/workbench/fonts/AiCaptureMethod;Lcom/example/xie/workbench/fonts/FontWorkspace;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;I)V", "AiGenerateButtons", "enabled", "tagPrefix", "", "singleLabel", "(ZLjava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "FontDemoGenerationDialog", "(Lcom/example/xie/workbench/fonts/FontWorkspace;Landroidx/compose/runtime/Composer;I)V", "AiScanCapturePanel", "AiQrCapturePanel", ImagesContract.URL, AnnotatedPrivateKey.LABEL, NotificationCompat.CATEGORY_STATUS, "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "AiComponentCapturePanel", "AiScanCaptureStatus", "AiLocalCaptureButton", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/example/xie/workbench/fonts/FontWorkspace;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "app", "opened", ErrorBundle.DETAIL_ENTRY, "localOpen"}, m445k = 2, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class AiCaptureDialogsKt {

    /* compiled from: AiCaptureDialogs.kt */
    @Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AiCaptureMethod.values().length];
            try {
                iArr[AiCaptureMethod.Scan.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AiCaptureMethod.Components.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AiCaptureMethod.Photo.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AiCaptureMethod.Template.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    static final Unit AiCaptureDialog$lambda$33(AiCaptureMethod aiCaptureMethod, FontWorkspace fontWorkspace, boolean z, Function0 function0, Function1 function1, Function3 function3, int i, Composer composer, int i2) {
        AiCaptureDialog(aiCaptureMethod, fontWorkspace, z, function0, function1, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit AiCaptureMethods$lambda$11(FontWorkspace fontWorkspace, boolean z, int i, Composer composer, int i2) {
        AiCaptureMethods(fontWorkspace, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit AiCaptureMethods$lambda$20(FontWorkspace fontWorkspace, boolean z, int i, Composer composer, int i2) {
        AiCaptureMethods(fontWorkspace, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit AiComponentCapturePanel$lambda$59(FontWorkspace fontWorkspace, boolean z, int i, Composer composer, int i2) {
        AiComponentCapturePanel(fontWorkspace, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit AiComponentCapturePanel$lambda$69(FontWorkspace fontWorkspace, boolean z, int i, Composer composer, int i2) {
        AiComponentCapturePanel(fontWorkspace, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit AiGenerateButtons$lambda$39(boolean z, String str, String str2, Function1 function1, int i, int i2, Composer composer, int i3) {
        AiGenerateButtons(z, str, str2, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit AiLocalCaptureButton$lambda$84(FontWorkspace fontWorkspace, Modifier modifier, int i, int i2, Composer composer, int i3) {
        AiLocalCaptureButton(fontWorkspace, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit AiQrCapturePanel$lambda$52(String str, String str2, Function2 function2, int i, Composer composer, int i2) {
        AiQrCapturePanel(str, str2, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit AiScanCapturePanel$lambda$46(FontWorkspace fontWorkspace, int i, Composer composer, int i2) {
        AiScanCapturePanel(fontWorkspace, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit AiScanCaptureStatus$lambda$74(FontWorkspace fontWorkspace, int i, Composer composer, int i2) {
        AiScanCaptureStatus(fontWorkspace, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit FontDemoGenerationDialog$lambda$44(FontWorkspace fontWorkspace, int i, Composer composer, int i2) {
        FontDemoGenerationDialog(fontWorkspace, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void AiCaptureMethods(final FontWorkspace w, final boolean z, Composer composer, final int i) {
        int i2;
        ScopeUpdateScope endRestartGroup;
        Function2<? super Composer, ? super Integer, Unit> function2;
        Object obj;
        Intrinsics.checkNotNullParameter(w, "w");
        Composer startRestartGroup = composer.startRestartGroup(-1760085923);
        ComposerKt.sourceInformation(startRestartGroup, "C(AiCaptureMethods)N(w,editable)36@1671L31,36@1636L66,37@1718L29,51@2379L33,51@2318L540,71@3436L7,71@3455L483,81@3940L375,71@3399L916:AiCaptureDialogs.kt#z4vgs6");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(w) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changed(z) ? 32 : 16;
        }
        if (startRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1760085923, i2, -1, "com.example.xie.workbench.fonts.AiCaptureMethods (AiCaptureDialogs.kt:35)");
            }
            Object[] objArr = {w.getSelectedProject()};
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 774546844, "CC(remember):AiCaptureDialogs.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.example.xie.workbench.fonts.AiCaptureDialogsKt$$ExternalSyntheticLambda33
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        MutableState mutableStateOf$default;
                        mutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                        return mutableStateOf$default;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final MutableState mutableState = (MutableState) RememberSaveableKt.rememberSaveable(objArr, (Function0) rememberedValue, startRestartGroup, 48);
            final SaveableStateHolder rememberSaveableStateHolder = SaveableStateHolderKt.rememberSaveableStateHolder(startRestartGroup, 0);
            boolean z2 = (!z || w.getBusy() || w.getGenerating() || w.project(false) == null) ? false : true;
            Modifier noteDemoTarget = NoteDemoControlsKt.noteDemoTarget(TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "ai_capture_methods"), "font_ai_methods", startRestartGroup, 54);
            Arrangement.HorizontalOrVertical m1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C0747Dp.m8149constructorimpl(8.0f));
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(m1317spacedBy0680j_4, Alignment.INSTANCE.getStart(), startRestartGroup, 6);
            String str = "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh";
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, noteDemoTarget);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            String str2 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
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
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -63582113, "C:AiCaptureDialogs.kt#z4vgs6");
            startRestartGroup.startReplaceGroup(-2049951);
            ComposerKt.sourceInformation(startRestartGroup, "*53@2534L308");
            Iterator it = CollectionsKt.chunked(AiCaptureMethod.getEntries(), 2).iterator();
            while (it.hasNext()) {
                List list = (List) it.next();
                int i3 = i2;
                Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                Arrangement.HorizontalOrVertical m1317spacedBy0680j_42 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C0747Dp.m8149constructorimpl(8.0f));
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(m1317spacedBy0680j_42, Alignment.INSTANCE.getTop(), startRestartGroup, 6);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, str);
                Iterator it2 = it;
                int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap2 = startRestartGroup.getCurrentCompositionLocalMap();
                Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(startRestartGroup, fillMaxWidth$default);
                Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, str2);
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
                Updater.m4644setimpl(m4636constructorimpl2, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4644setimpl(m4636constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4640initimpl(m4636constructorimpl2, Integer.valueOf(hashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4642reconcileimpl(m4636constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4644setimpl(m4636constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -31336849, "C:AiCaptureDialogs.kt#z4vgs6");
                startRestartGroup.startReplaceGroup(-1940673392);
                ComposerKt.sourceInformation(startRestartGroup, "*55@2813L14,54@2650L177");
                Iterator it3 = list.iterator();
                while (it3.hasNext()) {
                    final AiCaptureMethod aiCaptureMethod = (AiCaptureMethod) it3.next();
                    String label = aiCaptureMethod.getLabel();
                    Iterator it4 = it3;
                    Modifier testTag = TestTagKt.testTag(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), "ai_capture_" + aiCaptureMethod.getTag());
                    boolean z3 = z2 && (!w.getCapturing() || w.getAiCaptureMethod$app() == aiCaptureMethod);
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -268320060, "CC(remember):AiCaptureDialogs.kt#9igjgp");
                    boolean changedInstance = startRestartGroup.changedInstance(w) | startRestartGroup.changed(mutableState) | startRestartGroup.changed(aiCaptureMethod.ordinal());
                    Object rememberedValue2 = startRestartGroup.rememberedValue();
                    if (changedInstance || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue2 = new Function0() { // from class: com.example.xie.workbench.fonts.AiCaptureDialogsKt$$ExternalSyntheticLambda34
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return AiCaptureDialogsKt.m252x7b2534f1(AiCaptureMethod.this, w, mutableState);
                            }
                        };
                        startRestartGroup.updateRememberedValue(rememberedValue2);
                    }
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComponentsKt.SecondaryButton(label, testTag, false, z3, (Function0) rememberedValue2, startRestartGroup, 0, 4);
                    str = str;
                    str2 = str2;
                    it3 = it4;
                }
                startRestartGroup.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                startRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                i2 = i3;
                it = it2;
            }
            int i4 = i2;
            startRestartGroup.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            startRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            Iterator<E> it5 = AiCaptureMethod.getEntries().iterator();
            while (true) {
                if (!it5.hasNext()) {
                    obj = null;
                    break;
                } else {
                    obj = it5.next();
                    if (Intrinsics.areEqual(((AiCaptureMethod) obj).name(), AiCaptureMethods$lambda$2(mutableState))) {
                        break;
                    }
                }
            }
            final AiCaptureMethod aiCaptureMethod2 = (AiCaptureMethod) obj;
            if (aiCaptureMethod2 == null) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                endRestartGroup = startRestartGroup.endRestartGroup();
                if (endRestartGroup != null) {
                    function2 = new Function2() { // from class: com.example.xie.workbench.fonts.AiCaptureDialogsKt$$ExternalSyntheticLambda35
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return AiCaptureDialogsKt.AiCaptureMethods$lambda$11(FontWorkspace.this, z, i, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    };
                    endRestartGroup.updateScope(function2);
                }
                return;
            }
            final boolean z4 = (!z || w.getBusy() || w.getGenerating()) ? false : true;
            boolean z5 = z4 && !w.getHasPendingCommit() && w.aiInputReady$app(aiCaptureMethod2);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 774603300, "CC(remember):AiCaptureDialogs.kt#9igjgp");
            AiCaptureMethod aiCaptureMethod3 = aiCaptureMethod2;
            boolean changedInstance2 = startRestartGroup.changedInstance(w) | startRestartGroup.changed(aiCaptureMethod3.ordinal()) | startRestartGroup.changed(mutableState);
            AiCaptureDialogsKt$AiCaptureMethods$2$1 rememberedValue3 = startRestartGroup.rememberedValue();
            if (changedInstance2 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new AiCaptureDialogsKt$AiCaptureMethods$2$1(w, aiCaptureMethod2, mutableState);
                startRestartGroup.updateRememberedValue(rememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            Function0 function0 = (Function0) ((KFunction) rememberedValue3);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 774604384, "CC(remember):AiCaptureDialogs.kt#9igjgp");
            boolean changed = startRestartGroup.changed(aiCaptureMethod3.ordinal()) | startRestartGroup.changedInstance(w) | startRestartGroup.changed(mutableState);
            Object rememberedValue4 = startRestartGroup.rememberedValue();
            if (changed || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = new Function1() { // from class: com.example.xie.workbench.fonts.AiCaptureDialogsKt$$ExternalSyntheticLambda36
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return AiCaptureDialogsKt.AiCaptureMethods$lambda$17$lambda$16(AiCaptureMethod.this, w, mutableState, ((Integer) obj2).intValue());
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue4);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            AiCaptureDialog(aiCaptureMethod2, w, z5, function0, (Function1) rememberedValue4, ComposableLambdaKt.rememberComposableLambda(2120491223, true, new Function3() { // from class: com.example.xie.workbench.fonts.AiCaptureDialogsKt$$ExternalSyntheticLambda37
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                    return AiCaptureDialogsKt.AiCaptureMethods$lambda$19(AiCaptureMethod.this, rememberSaveableStateHolder, w, z4, (ColumnScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                }
            }, startRestartGroup, 54), startRestartGroup, ((i4 << 3) & 112) | ProfileVerifier.CompilationStatus.f218xf2722a21);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            function2 = new Function2() { // from class: com.example.xie.workbench.fonts.AiCaptureDialogsKt$$ExternalSyntheticLambda38
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return AiCaptureDialogsKt.AiCaptureMethods$lambda$20(FontWorkspace.this, z, i, (Composer) obj2, ((Integer) obj3).intValue());
                }
            };
            endRestartGroup.updateScope(function2);
        }
    }

    private static final String AiCaptureMethods$lambda$2(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final void AiCaptureMethods$open(FontWorkspace fontWorkspace, MutableState<String> mutableState, AiCaptureMethod aiCaptureMethod) {
        fontWorkspace.dismissError();
        mutableState.setValue(aiCaptureMethod.name());
        int i = WhenMappings.$EnumSwitchMapping$0[aiCaptureMethod.ordinal()];
        if (i == 1) {
            fontWorkspace.leaveComponents();
            if (!fontWorkspace.getCapturing()) {
                fontWorkspace.startCapture(false, true);
                return;
            } else {
                if (fontWorkspace.getCapturePaused()) {
                    fontWorkspace.retryCapture();
                    return;
                }
                return;
            }
        }
        if (i == 2) {
            if (!fontWorkspace.getCapturing()) {
                fontWorkspace.openComponents();
                return;
            } else {
                if (fontWorkspace.getCapturePaused()) {
                    fontWorkspace.retryCapture();
                    return;
                }
                return;
            }
        }
        fontWorkspace.leaveComponents();
        fontWorkspace.preparePhotoDialog$app();
    }

    /* renamed from: AiCaptureMethods$lambda$9$lambda$8$lambda$7$lambda$6$lambda$5$lambda$4 */
    static final Unit m252x7b2534f1(AiCaptureMethod aiCaptureMethod, FontWorkspace fontWorkspace, MutableState mutableState) {
        AiCaptureMethods$open(fontWorkspace, mutableState, aiCaptureMethod);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AiCaptureMethods$close(FontWorkspace fontWorkspace, AiCaptureMethod aiCaptureMethod, final MutableState<String> mutableState) {
        if (fontWorkspace.getGenerating()) {
            return;
        }
        if (!fontWorkspace.getBusy() || fontWorkspace.getPhotoWorking()) {
            int i = WhenMappings.$EnumSwitchMapping$0[aiCaptureMethod.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    FontWorkspace.finishComponents$app$default(fontWorkspace, null, false, new Function0() { // from class: com.example.xie.workbench.fonts.AiCaptureDialogsKt$$ExternalSyntheticLambda10
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return AiCaptureDialogsKt.AiCaptureMethods$close$lambda$12(MutableState.this);
                        }
                    }, 3, null);
                    return;
                }
                fontWorkspace.cancelPhotoOperation();
            } else if (fontWorkspace.getAiCaptureMethod$app() == aiCaptureMethod) {
                fontWorkspace.cancelCapture();
            }
            mutableState.setValue(null);
        }
    }

    static final Unit AiCaptureMethods$close$lambda$12(MutableState mutableState) {
        mutableState.setValue(null);
        return Unit.INSTANCE;
    }

    static final Unit AiCaptureMethods$lambda$17$lambda$16(AiCaptureMethod aiCaptureMethod, final FontWorkspace fontWorkspace, final MutableState mutableState, int i) {
        int i2 = WhenMappings.$EnumSwitchMapping$0[aiCaptureMethod.ordinal()];
        if (i2 == 1) {
            if (fontWorkspace.getCapturing()) {
                fontWorkspace.cancelCapture();
            }
            fontWorkspace.generateStyles(i, AiCaptureMethod.Scan);
            if (fontWorkspace.getGenerating()) {
                mutableState.setValue(null);
            }
        } else if (i2 == 2) {
            FontWorkspace.finishComponents$app$default(fontWorkspace, Integer.valueOf(i), false, new Function0() { // from class: com.example.xie.workbench.fonts.AiCaptureDialogsKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return AiCaptureDialogsKt.AiCaptureMethods$lambda$17$lambda$16$lambda$15(FontWorkspace.this, mutableState);
                }
            }, 2, null);
        } else {
            if (i2 != 3 && i2 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            fontWorkspace.generateFromPhotos$app(i, aiCaptureMethod == AiCaptureMethod.Template, new Function0() { // from class: com.example.xie.workbench.fonts.AiCaptureDialogsKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return AiCaptureDialogsKt.AiCaptureMethods$lambda$17$lambda$16$lambda$14(MutableState.this);
                }
            });
        }
        return Unit.INSTANCE;
    }

    static final Unit AiCaptureMethods$lambda$17$lambda$16$lambda$14(MutableState mutableState) {
        mutableState.setValue(null);
        return Unit.INSTANCE;
    }

    static final Unit AiCaptureMethods$lambda$17$lambda$16$lambda$15(FontWorkspace fontWorkspace, MutableState mutableState) {
        fontWorkspace.leaveComponents();
        mutableState.setValue(null);
        return Unit.INSTANCE;
    }

    static final Unit AiCaptureMethods$lambda$19(final AiCaptureMethod aiCaptureMethod, SaveableStateHolder saveableStateHolder, final FontWorkspace fontWorkspace, final boolean z, ColumnScope AiCaptureDialog, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(AiCaptureDialog, "$this$AiCaptureDialog");
        ComposerKt.sourceInformation(composer, "C:AiCaptureDialogs.kt#z4vgs6");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2120491223, i, -1, "com.example.xie.workbench.fonts.AiCaptureMethods.<anonymous> (AiCaptureDialogs.kt:82)");
            }
            int i2 = WhenMappings.$EnumSwitchMapping$0[aiCaptureMethod.ordinal()];
            if (i2 == 1) {
                composer.startReplaceGroup(1977575436);
                ComposerKt.sourceInformation(composer, "86@4203L21");
                AiScanCapturePanel(fontWorkspace, composer, 0);
                composer.endReplaceGroup();
            } else if (i2 == 2) {
                composer.startReplaceGroup(1977577433);
                ComposerKt.sourceInformation(composer, "87@4265L34");
                AiComponentCapturePanel(fontWorkspace, z, composer, 0);
                composer.endReplaceGroup();
            } else {
                if (i2 != 3 && i2 != 4) {
                    composer.startReplaceGroup(1977567678);
                    composer.endReplaceGroup();
                    throw new NoWhenBranchMatchedException();
                }
                composer.startReplaceGroup(1977570079);
                ComposerKt.sourceInformation(composer, "83@4067L101,83@4032L136");
                saveableStateHolder.SaveableStateProvider(aiCaptureMethod.name(), ComposableLambdaKt.rememberComposableLambda(-837912882, true, new Function2() { // from class: com.example.xie.workbench.fonts.AiCaptureDialogsKt$$ExternalSyntheticLambda15
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return AiCaptureDialogsKt.AiCaptureMethods$lambda$19$lambda$18(FontWorkspace.this, z, aiCaptureMethod, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composer, 54), composer, 48);
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit AiCaptureMethods$lambda$19$lambda$18(FontWorkspace fontWorkspace, boolean z, AiCaptureMethod aiCaptureMethod, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C84@4085L69:AiCaptureDialogs.kt#z4vgs6");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-837912882, i, -1, "com.example.xie.workbench.fonts.AiCaptureMethods.<anonymous>.<anonymous> (AiCaptureDialogs.kt:84)");
            }
            PhotoPanelsKt.PhotoImportPanel(fontWorkspace, z, aiCaptureMethod == AiCaptureMethod.Template, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    private static final void AiCaptureDialog(final AiCaptureMethod aiCaptureMethod, FontWorkspace fontWorkspace, final boolean z, Function0<Unit> function0, final Function1<? super Integer, Unit> function1, final Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> function3, Composer composer, final int i) {
        int i2;
        boolean z2;
        final Function1<? super Integer, Unit> function12;
        final AiCaptureMethod aiCaptureMethod2;
        Composer composer2;
        final FontWorkspace fontWorkspace2 = fontWorkspace;
        final Function0<Unit> function02 = function0;
        Composer startRestartGroup = composer.startRestartGroup(6921055);
        ComposerKt.sourceInformation(startRestartGroup, "C(AiCaptureDialog)N(method,w,canGenerate,onClose,onGenerate,content)95@4543L7,98@4836L1653,97@4671L1818:AiCaptureDialogs.kt#z4vgs6");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(aiCaptureMethod.ordinal()) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changedInstance(fontWorkspace2) ? 32 : 16;
        }
        if ((i & KyberEngine.KyberPolyBytes) == 0) {
            z2 = z;
            i2 |= startRestartGroup.changed(z2) ? 256 : 128;
        } else {
            z2 = z;
        }
        if ((i & 3072) == 0) {
            i2 |= startRestartGroup.changedInstance(function02) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            function12 = function1;
            i2 |= startRestartGroup.changedInstance(function12) ? 16384 : 8192;
        } else {
            function12 = function1;
        }
        if ((196608 & i) == 0) {
            i2 |= startRestartGroup.changedInstance(function3) ? 131072 : 65536;
        }
        int i3 = i2;
        if (startRestartGroup.shouldExecute((74899 & i3) != 74898, i3 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(6921055, i3, -1, "com.example.xie.workbench.fonts.AiCaptureDialog (AiCaptureDialogs.kt:94)");
            }
            startRestartGroup.startReplaceGroup(-1938794062);
            ComposerKt.sourceInformation(startRestartGroup, "*95@4568L7");
            ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localDensity);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ProvidableCompositionLocal<WindowInfo> localWindowInfo = CompositionLocalsKt.getLocalWindowInfo();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume2 = startRestartGroup.consume(localWindowInfo);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final float m8149constructorimpl = C0747Dp.m8149constructorimpl(((Density) consume).mo1031toDpu2uoSUM((int) (((WindowInfo) consume2).mo7315getContainerSizeYbymL2g() & BodyPartID.bodyIdMax)) * 0.9f);
            startRestartGroup.endReplaceGroup();
            boolean z3 = !fontWorkspace2.getGenerating() && (!fontWorkspace2.getBusy() || fontWorkspace2.getPhotoWorking());
            DialogProperties dialogProperties = new DialogProperties(z3, false, false);
            final boolean z4 = z3;
            final boolean z5 = z2;
            Function2 function2 = new Function2() { // from class: com.example.xie.workbench.fonts.AiCaptureDialogsKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AiCaptureDialogsKt.AiCaptureDialog$lambda$27(m8149constructorimpl, aiCaptureMethod, fontWorkspace2, z5, function12, function02, z4, function3, (Composer) obj, ((Integer) obj2).intValue());
                }
            };
            aiCaptureMethod2 = aiCaptureMethod;
            fontWorkspace2 = fontWorkspace2;
            function02 = function02;
            NoteDemoControlsKt.NoteDemoDialog(function02, dialogProperties, ComposableLambdaKt.rememberComposableLambda(-648024693, true, function2, startRestartGroup, 54), startRestartGroup, ((i3 >> 9) & 14) | KyberEngine.KyberPolyBytes);
            if (aiCaptureMethod2 == AiCaptureMethod.Photo) {
                startRestartGroup.startReplaceGroup(-1938729373);
                ComposerKt.sourceInformation(startRestartGroup, "");
                final String error = fontWorkspace2.getError();
                if (error == null) {
                    startRestartGroup.startReplaceGroup(28931582);
                    startRestartGroup.endReplaceGroup();
                    composer2 = startRestartGroup;
                } else {
                    startRestartGroup.startReplaceGroup(28931583);
                    ComposerKt.sourceInformation(startRestartGroup, "*121@6587L15,123@6773L106,122@6693L52,121@6558L392");
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1006052747, "CC(remember):AiCaptureDialogs.kt#9igjgp");
                    boolean changedInstance = startRestartGroup.changedInstance(fontWorkspace2);
                    AiCaptureDialogsKt$AiCaptureDialog$2$1$1 rememberedValue = startRestartGroup.rememberedValue();
                    if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                        rememberedValue = new AiCaptureDialogsKt$AiCaptureDialog$2$1$1(fontWorkspace2);
                        startRestartGroup.updateRememberedValue(rememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    AndroidAlertDialog_androidKt.m2334AlertDialogOix01E0((Function0) ((KFunction) rememberedValue), ComposableLambdaKt.rememberComposableLambda(218245316, true, new Function2() { // from class: com.example.xie.workbench.fonts.AiCaptureDialogsKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return AiCaptureDialogsKt.AiCaptureDialog$lambda$32$lambda$30(FontWorkspace.this, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, startRestartGroup, 54), TestTagKt.testTag(Modifier.INSTANCE, "ai_capture_error_dialog"), null, null, ComposableSingletons$AiCaptureDialogsKt.INSTANCE.getLambda$508989128$app(), ComposableLambdaKt.rememberComposableLambda(-492066743, true, new Function2() { // from class: com.example.xie.workbench.fonts.AiCaptureDialogsKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return AiCaptureDialogsKt.AiCaptureDialog$lambda$32$lambda$31(error, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, startRestartGroup, 54), null, 0L, 0L, 0L, 0L, 0.0f, new DialogProperties(false, false, false, 5, (DefaultConstructorMarker) null), startRestartGroup, 1769904, 3072, 8088);
                    composer2 = startRestartGroup;
                    composer2.endReplaceGroup();
                }
            } else {
                composer2 = startRestartGroup;
                composer2.startReplaceGroup(22433859);
            }
            composer2.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            aiCaptureMethod2 = aiCaptureMethod;
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.fonts.AiCaptureDialogsKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AiCaptureDialogsKt.AiCaptureDialog$lambda$33(AiCaptureMethod.this, fontWorkspace2, z, function02, function1, function3, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit AiCaptureDialog$lambda$27(float f, final AiCaptureMethod aiCaptureMethod, final FontWorkspace fontWorkspace, final boolean z, final Function1 function1, final Function0 function0, final boolean z2, final Function3 function3, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C100@5044L1439,99@4846L1637:AiCaptureDialogs.kt#z4vgs6");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-648024693, i, -1, "com.example.xie.workbench.fonts.AiCaptureDialog.<anonymous> (AiCaptureDialogs.kt:99)");
            }
            SurfaceKt.m3198SurfaceT9BRK9s(TestTagKt.testTag(WindowInsetsPadding_androidKt.imePadding(SizeKt.m1481heightInVpY3zN4$default(SizeKt.fillMaxWidth(SizeKt.m1500widthInVpY3zN4$default(Modifier.INSTANCE, 0.0f, C0747Dp.m8149constructorimpl(720.0f), 1, null), 0.94f), 0.0f, f, 1, null)), "ai_capture_dialog_" + aiCaptureMethod.getTag()), RoundedCornerShapeKt.m1755RoundedCornerShape0680j_4(C0747Dp.m8149constructorimpl(24.0f)), CloudColors.INSTANCE.m8567getSurface0d7_KjU(), 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(1412347622, true, new Function2() { // from class: com.example.xie.workbench.fonts.AiCaptureDialogsKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AiCaptureDialogsKt.AiCaptureDialog$lambda$27$lambda$26(FontWorkspace.this, z, function1, aiCaptureMethod, function0, z2, function3, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), composer, 12583296, 120);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit AiCaptureDialog$lambda$27$lambda$26(FontWorkspace fontWorkspace, boolean z, Function1 function1, AiCaptureMethod aiCaptureMethod, Function0 function0, boolean z2, Function3 function3, Composer composer, int i) {
        int i2;
        ColumnScopeInstance columnScopeInstance;
        String str;
        int i3;
        int i4;
        ColumnScopeInstance columnScopeInstance2;
        String str2;
        String str3;
        ComposerKt.sourceInformation(composer, "C101@5058L1415:AiCaptureDialogs.kt#z4vgs6");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1412347622, i, -1, "com.example.xie.workbench.fonts.AiCaptureDialog.<anonymous>.<anonymous> (AiCaptureDialogs.kt:101)");
            }
            Modifier m1447padding3ABfNKs = PaddingKt.m1447padding3ABfNKs(Modifier.INSTANCE, C0747Dp.m8149constructorimpl(16.0f));
            Arrangement.HorizontalOrVertical m1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C0747Dp.m8149constructorimpl(12.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(m1317spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer, 6);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, m1447padding3ABfNKs);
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
            Composer m4636constructorimpl = Updater.m4636constructorimpl(composer);
            Updater.m4644setimpl(m4636constructorimpl, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(m4636constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(m4636constructorimpl, Integer.valueOf(hashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(m4636constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(m4636constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 1302485980, "C102@5156L369,107@5697L21,107@5644L667,115@6328L31,116@6376L83:AiCaptureDialogs.kt#z4vgs6");
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical m1317spacedBy0680j_42 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C0747Dp.m8149constructorimpl(8.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(m1317spacedBy0680j_42, centerVertically, composer, 54);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer, fillMaxWidth$default);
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
            Composer m4636constructorimpl2 = Updater.m4636constructorimpl(composer);
            Updater.m4644setimpl(m4636constructorimpl2, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(m4636constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(m4636constructorimpl2, Integer.valueOf(hashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(m4636constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(m4636constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -909829655, "C103@5359L10,103@5301L80,104@5402L105:AiCaptureDialogs.kt#z4vgs6");
            LocalizedUiKt.m8673UiTextIbK3jfQ(aiCaptureMethod.getLabel(), RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getTitleLarge(), false, composer, 0, 0, 196604);
            ButtonKt.TextButton(function0, TestTagKt.testTag(SizeKt.m1481heightInVpY3zN4$default(Modifier.INSTANCE, C0747Dp.m8149constructorimpl(48.0f), 0.0f, 2, null), "close_ai_capture"), z2, null, null, null, null, null, null, ComposableSingletons$AiCaptureDialogsKt.INSTANCE.m8633getLambda$656246737$app(), composer, 805306416, 504);
            Composer composer2 = composer;
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (fontWorkspace.getBusy()) {
                composer2.startReplaceGroup(-1759088197);
                ComposerKt.sourceInformation(composer2, "106@5552L75");
                i2 = 1;
                ProgressIndicatorKt.m3009LinearProgressIndicatorrIrjwxo(TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "ai_capture_busy"), 0L, 0L, 0, 0.0f, composer, 6, 30);
                composer2 = composer;
            } else {
                i2 = 1;
                composer2.startReplaceGroup(1297329842);
            }
            composer2.endReplaceGroup();
            Modifier testTag = TestTagKt.testTag(ScrollKt.verticalScroll$default(columnScopeInstance3.weight(Modifier.INSTANCE, 1.0f, false), ScrollKt.rememberScrollState(0, composer2, 0, i2), false, null, false, 14, null), "ai_capture_content");
            Arrangement.HorizontalOrVertical m1317spacedBy0680j_43 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C0747Dp.m8149constructorimpl(12.0f));
            ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(m1317spacedBy0680j_43, Alignment.INSTANCE.getStart(), composer2, 6);
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap3 = composer2.getCurrentCompositionLocalMap();
            Modifier materializeModifier3 = ComposedModifierKt.materializeModifier(composer2, testTag);
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer2.startReusableNode();
            if (composer2.getInserting()) {
                composer2.createNode(constructor3);
            } else {
                composer2.useNode();
            }
            Composer m4636constructorimpl3 = Updater.m4636constructorimpl(composer2);
            Updater.m4644setimpl(m4636constructorimpl3, columnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(m4636constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(m4636constructorimpl3, Integer.valueOf(hashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(m4636constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(m4636constructorimpl3, materializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance4 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer2, -1669073370, "C113@6284L9:AiCaptureDialogs.kt#z4vgs6");
            if (aiCaptureMethod != AiCaptureMethod.Photo) {
                composer2.startReplaceGroup(1608728705);
                ComposerKt.sourceInformation(composer2, "");
                String error = fontWorkspace.getError();
                if (error == null) {
                    composer2.startReplaceGroup(-1669017696);
                    composer2.endReplaceGroup();
                    columnScopeInstance = columnScopeInstance4;
                    str = "";
                    i3 = 6;
                    i4 = -1674883608;
                } else {
                    composer2.startReplaceGroup(-1669017695);
                    ComposerKt.sourceInformation(composer2, "*110@5990L10,110@5913L98");
                    i3 = 6;
                    columnScopeInstance = columnScopeInstance4;
                    i4 = -1674883608;
                    str = "";
                    LocalizedUiKt.m8673UiTextIbK3jfQ(error, TestTagKt.testTag(Modifier.INSTANCE, "ai_capture_error"), CloudColors.INSTANCE.m8565getRed0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodySmall(), false, composer, Videoio.CAP_PROP_XI_DECIMATION_VERTICAL, 0, 196600);
                    composer2 = composer;
                    Unit unit = Unit.INSTANCE;
                    composer2.endReplaceGroup();
                    Unit unit2 = Unit.INSTANCE;
                }
            } else {
                columnScopeInstance = columnScopeInstance4;
                str = "";
                i3 = 6;
                i4 = -1674883608;
                composer2.startReplaceGroup(-1674883608);
            }
            composer2.endReplaceGroup();
            if (aiCaptureMethod == AiCaptureMethod.Scan || aiCaptureMethod == AiCaptureMethod.Components) {
                columnScopeInstance2 = columnScopeInstance;
                composer2.startReplaceGroup(i4);
            } else {
                composer2.startReplaceGroup(-1668801377);
                ComposerKt.sourceInformation(composer2, "112@6228L10,112@6126L137");
                if (fontWorkspace.getPhotoWorking()) {
                    str2 = fontWorkspace.getStatus();
                    if (str2 == null) {
                        str3 = str;
                        columnScopeInstance2 = columnScopeInstance;
                        LocalizedUiKt.m8673UiTextIbK3jfQ(str3, null, CloudColors.INSTANCE.m8559getMuted0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodySmall(), false, composer, KyberEngine.KyberPolyBytes, 0, 196602);
                        composer2 = composer;
                    }
                } else {
                    str2 = "已录入 " + fontWorkspace.aiSampleCount$app(aiCaptureMethod) + " 字";
                }
                str3 = str2;
                columnScopeInstance2 = columnScopeInstance;
                LocalizedUiKt.m8673UiTextIbK3jfQ(str3, null, CloudColors.INSTANCE.m8559getMuted0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodySmall(), false, composer, KyberEngine.KyberPolyBytes, 0, 196602);
                composer2 = composer;
            }
            composer2.endReplaceGroup();
            function3.invoke(columnScopeInstance2, composer2, Integer.valueOf(i3));
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            DividerKt.m2668HorizontalDivider9IZ8Weo(null, 0.0f, CloudColors.INSTANCE.m8558getLine0d7_KjU(), composer2, KyberEngine.KyberPolyBytes, 3);
            AiGenerateButtons(z, "dialog_", "生成1种风格", function1, composer, Videoio.CAP_PROP_XI_DECIMATION_VERTICAL, 0);
            ComposerKt.sourceInformationMarkerEnd(composer);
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

    static final Unit AiCaptureDialog$lambda$32$lambda$31(String str, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C122@6694L50:AiCaptureDialogs.kt#z4vgs6");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-492066743, i, -1, "com.example.xie.workbench.fonts.AiCaptureDialog.<anonymous>.<anonymous> (AiCaptureDialogs.kt:122)");
            }
            LocalizedUiKt.m8673UiTextIbK3jfQ(str, TestTagKt.testTag(Modifier.INSTANCE, "ai_capture_error"), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composer, 48, 0, 262140);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit AiCaptureDialog$lambda$32$lambda$30(FontWorkspace fontWorkspace, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C123@6785L15,123@6774L104:AiCaptureDialogs.kt#z4vgs6");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(218245316, i, -1, "com.example.xie.workbench.fonts.AiCaptureDialog.<anonymous>.<anonymous> (AiCaptureDialogs.kt:123)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, -719648429, "CC(remember):AiCaptureDialogs.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(fontWorkspace);
            AiCaptureDialogsKt$AiCaptureDialog$2$2$1$1 rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new AiCaptureDialogsKt$AiCaptureDialog$2$2$1$1(fontWorkspace);
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonKt.TextButton((Function0) ((KFunction) rememberedValue), TestTagKt.testTag(SizeKt.m1481heightInVpY3zN4$default(Modifier.INSTANCE, C0747Dp.m8149constructorimpl(48.0f), 0.0f, 2, null), "ai_capture_error_confirm"), false, null, null, null, null, null, null, ComposableSingletons$AiCaptureDialogsKt.INSTANCE.m8634getLambda$690180159$app(), composer, 805306416, Videoio.CAP_PROP_XI_DEBOUNCE_T0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:63:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void AiGenerateButtons(final boolean r25, java.lang.String r26, java.lang.String r27, final kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r28, androidx.compose.runtime.Composer r29, final int r30, final int r31) {
        /*
            Method dump skipped, instructions count: 603
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.fonts.AiCaptureDialogsKt.AiGenerateButtons(boolean, java.lang.String, java.lang.String, kotlin.jvm.functions.Function1, androidx.compose.runtime.Composer, int, int):void");
    }

    static final Unit AiGenerateButtons$lambda$38$lambda$35$lambda$34(Function1 function1) {
        function1.invoke(1);
        return Unit.INSTANCE;
    }

    static final Unit AiGenerateButtons$lambda$38$lambda$37$lambda$36(Function1 function1) {
        function1.invoke(5);
        return Unit.INSTANCE;
    }

    public static final void FontDemoGenerationDialog(FontWorkspace w, Composer composer, final int i) {
        int i2;
        final FontWorkspace fontWorkspace;
        Intrinsics.checkNotNullParameter(w, "w");
        Composer startRestartGroup = composer.startRestartGroup(1347638943);
        ComposerKt.sourceInformation(startRestartGroup, "C(FontDemoGenerationDialog)N(w)138@7630L2,138@7647L2,138@7559L174:AiCaptureDialogs.kt#z4vgs6");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(w) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            fontWorkspace = w;
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1347638943, i2, -1, "com.example.xie.workbench.fonts.FontDemoGenerationDialog (AiCaptureDialogs.kt:137)");
            }
            AiCaptureMethod aiCaptureMethod = AiCaptureMethod.Scan;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1999094527, "CC(remember):AiCaptureDialogs.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.example.xie.workbench.fonts.AiCaptureDialogsKt$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            Function0 function0 = (Function0) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1999093983, "CC(remember):AiCaptureDialogs.kt#9igjgp");
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function1() { // from class: com.example.xie.workbench.fonts.AiCaptureDialogsKt$$ExternalSyntheticLambda22
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit unit;
                        ((Integer) obj).intValue();
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            fontWorkspace = w;
            AiCaptureDialog(aiCaptureMethod, fontWorkspace, true, function0, (Function1) rememberedValue2, ComposableSingletons$AiCaptureDialogsKt.INSTANCE.getLambda$933248793$app(), startRestartGroup, ((i2 << 3) & 112) | 224646);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.fonts.AiCaptureDialogsKt$$ExternalSyntheticLambda32
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AiCaptureDialogsKt.FontDemoGenerationDialog$lambda$44(FontWorkspace.this, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void AiScanCapturePanel(final FontWorkspace fontWorkspace, Composer composer, final int i) {
        int i2;
        Composer startRestartGroup = composer.startRestartGroup(2000215408);
        ComposerKt.sourceInformation(startRestartGroup, "C(AiScanCapturePanel)N(w)146@7933L24,146@7889L68:AiCaptureDialogs.kt#z4vgs6");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(fontWorkspace) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2000215408, i2, -1, "com.example.xie.workbench.fonts.AiScanCapturePanel (AiCaptureDialogs.kt:145)");
            }
            AiQrCapturePanel(fontWorkspace.getCaptureUrl(), "AI造字批量书写二维码", ComposableLambdaKt.rememberComposableLambda(831703354, true, new Function2() { // from class: com.example.xie.workbench.fonts.AiCaptureDialogsKt$$ExternalSyntheticLambda29
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AiCaptureDialogsKt.AiScanCapturePanel$lambda$45(FontWorkspace.this, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, startRestartGroup, 54), startRestartGroup, Videoio.CAP_PROP_XI_DECIMATION_VERTICAL);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.fonts.AiCaptureDialogsKt$$ExternalSyntheticLambda30
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AiCaptureDialogsKt.AiScanCapturePanel$lambda$46(FontWorkspace.this, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit AiScanCapturePanel$lambda$45(FontWorkspace fontWorkspace, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C146@7934L22:AiCaptureDialogs.kt#z4vgs6");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(831703354, i, -1, "com.example.xie.workbench.fonts.AiScanCapturePanel.<anonymous> (AiCaptureDialogs.kt:146)");
            }
            AiScanCaptureStatus(fontWorkspace, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    private static final void AiQrCapturePanel(String str, String str2, final Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i) {
        int i2;
        final String str3 = str;
        final String str4 = str2;
        Composer startRestartGroup = composer.startRestartGroup(2096452345);
        ComposerKt.sourceInformation(startRestartGroup, "C(AiQrCapturePanel)N(url,label,status)151@8122L7:AiCaptureDialogs.kt#z4vgs6");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(str3) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changed(str4) ? 32 : 16;
        }
        if ((i & KyberEngine.KyberPolyBytes) == 0) {
            i2 |= startRestartGroup.changedInstance(function2) ? 256 : 128;
        }
        int i3 = i2;
        if (!startRestartGroup.shouldExecute((i3 & 147) != 146, i3 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2096452345, i3, -1, "com.example.xie.workbench.fonts.AiQrCapturePanel (AiCaptureDialogs.kt:150)");
            }
            ProvidableCompositionLocal<Configuration> localConfiguration = AndroidCompositionLocals_androidKt.getLocalConfiguration();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localConfiguration);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            if (((Configuration) consume).screenHeightDp < 480 && str3 != null) {
                startRestartGroup.startReplaceGroup(351048938);
                ComposerKt.sourceInformation(startRestartGroup, "152@8175L369");
                Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                Arrangement.HorizontalOrVertical m1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C0747Dp.m8149constructorimpl(12.0f));
                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(m1317spacedBy0680j_4, centerVertically, startRestartGroup, 54);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
                Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, fillMaxWidth$default);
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
                Updater.m4644setimpl(m4636constructorimpl, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4644setimpl(m4636constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4640initimpl(m4636constructorimpl, Integer.valueOf(hashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4642reconcileimpl(m4636constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4644setimpl(m4636constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1991807844, "C153@8309L135,156@8453L85:AiCaptureDialogs.kt#z4vgs6");
                Modifier testTag = TestTagKt.testTag(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), "font_capture_qr");
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap2 = startRestartGroup.getCurrentCompositionLocalMap();
                Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(startRestartGroup, testTag);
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
                Updater.m4644setimpl(m4636constructorimpl2, maybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4644setimpl(m4636constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4640initimpl(m4636constructorimpl2, Integer.valueOf(hashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4642reconcileimpl(m4636constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4644setimpl(m4636constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1767636948, "C154@8375L59:AiCaptureDialogs.kt#z4vgs6");
                PhotoPanelsKt.QrPreview(str, str4, SizeKt.m1479height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), C0747Dp.m8149constructorimpl(144.0f)), startRestartGroup, (i3 & 112) | (i3 & 14) | KyberEngine.KyberPolyBytes, 0);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                startRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                Modifier weight$default = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
                Arrangement.HorizontalOrVertical m1317spacedBy0680j_42 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C0747Dp.m8149constructorimpl(12.0f));
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(m1317spacedBy0680j_42, Alignment.INSTANCE.getStart(), startRestartGroup, 6);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int hashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap3 = startRestartGroup.getCurrentCompositionLocalMap();
                Modifier materializeModifier3 = ComposedModifierKt.materializeModifier(startRestartGroup, weight$default);
                Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(startRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                startRestartGroup.startReusableNode();
                if (startRestartGroup.getInserting()) {
                    startRestartGroup.createNode(constructor3);
                } else {
                    startRestartGroup.useNode();
                }
                Composer m4636constructorimpl3 = Updater.m4636constructorimpl(startRestartGroup);
                Updater.m4644setimpl(m4636constructorimpl3, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4644setimpl(m4636constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4640initimpl(m4636constructorimpl3, Integer.valueOf(hashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4642reconcileimpl(m4636constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4644setimpl(m4636constructorimpl3, materializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -231757897, "C156@8529L8:AiCaptureDialogs.kt#z4vgs6");
                function2.invoke(startRestartGroup, Integer.valueOf((i3 >> 6) & 14));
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
                startRestartGroup.endReplaceGroup();
                str3 = str;
                str4 = str2;
            } else {
                startRestartGroup.startReplaceGroup(-2002022015);
                ComposerKt.sourceInformation(startRestartGroup, "159@8639L8");
                if (str == null) {
                    startRestartGroup.startReplaceGroup(-2002008314);
                    startRestartGroup.endReplaceGroup();
                    str3 = str;
                    str4 = str2;
                } else {
                    startRestartGroup.startReplaceGroup(-2002008313);
                    ComposerKt.sourceInformation(startRestartGroup, "*158@8568L61");
                    Modifier testTag2 = TestTagKt.testTag(Modifier.INSTANCE, "font_capture_qr");
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy maybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int hashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap4 = startRestartGroup.getCurrentCompositionLocalMap();
                    Modifier materializeModifier4 = ComposedModifierKt.materializeModifier(startRestartGroup, testTag2);
                    Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!(startRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    startRestartGroup.startReusableNode();
                    if (startRestartGroup.getInserting()) {
                        startRestartGroup.createNode(constructor4);
                    } else {
                        startRestartGroup.useNode();
                    }
                    Composer m4636constructorimpl4 = Updater.m4636constructorimpl(startRestartGroup);
                    Updater.m4644setimpl(m4636constructorimpl4, maybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4644setimpl(m4636constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m4640initimpl(m4636constructorimpl4, Integer.valueOf(hashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m4642reconcileimpl(m4636constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m4644setimpl(m4636constructorimpl4, materializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2040650999, "C158@8609L19:AiCaptureDialogs.kt#z4vgs6");
                    str3 = str;
                    str4 = str2;
                    PhotoPanelsKt.QrPreview(str3, str4, null, startRestartGroup, i3 & 112, 4);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    startRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    Unit unit = Unit.INSTANCE;
                    startRestartGroup.endReplaceGroup();
                    Unit unit2 = Unit.INSTANCE;
                }
                function2.invoke(startRestartGroup, Integer.valueOf((i3 >> 6) & 14));
                startRestartGroup.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.fonts.AiCaptureDialogsKt$$ExternalSyntheticLambda31
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AiCaptureDialogsKt.AiQrCapturePanel$lambda$52(str3, str4, function2, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void AiComponentCapturePanel(final FontWorkspace fontWorkspace, final boolean z, Composer composer, final int i) {
        int i2;
        Composer composer2;
        ScopeUpdateScope endRestartGroup;
        Function2<? super Composer, ? super Integer, Unit> function2;
        Composer startRestartGroup = composer.startRestartGroup(1389115168);
        ComposerKt.sourceInformation(startRestartGroup, "C(AiComponentCapturePanel)N(w,enabled)166@8851L23,166@8835L39,174@9201L1028,174@9160L1069:AiCaptureDialogs.kt#z4vgs6");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(fontWorkspace) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changed(z) ? 32 : 16;
        }
        int i3 = 0;
        if (!startRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1389115168, i2, -1, "com.example.xie.workbench.fonts.AiComponentCapturePanel (AiCaptureDialogs.kt:165)");
            }
            Object[] objArr = new Object[0];
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -795148809, "CC(remember):AiCaptureDialogs.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.example.xie.workbench.fonts.AiCaptureDialogsKt$$ExternalSyntheticLambda20
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        MutableState mutableStateOf$default;
                        mutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                        return mutableStateOf$default;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final MutableState mutableState = (MutableState) RememberSaveableKt.rememberSaveable(objArr, (Function0) rememberedValue, startRestartGroup, 48);
            if (AiComponentCapturePanel$lambda$55(mutableState)) {
                startRestartGroup.startReplaceGroup(1120234750);
                ComposerKt.sourceInformation(startRestartGroup, "168@8912L15,168@8901L99,169@9009L25");
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -795146865, "CC(remember):AiCaptureDialogs.kt#9igjgp");
                boolean changed = startRestartGroup.changed(mutableState);
                Object rememberedValue2 = startRestartGroup.rememberedValue();
                if (changed || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue2 = new Function0() { // from class: com.example.xie.workbench.fonts.AiCaptureDialogsKt$$ExternalSyntheticLambda21
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return AiCaptureDialogsKt.AiComponentCapturePanel$lambda$58$lambda$57(MutableState.this);
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ButtonKt.TextButton((Function0) rememberedValue2, TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "return_to_component_qr"), false, null, null, null, null, null, null, ComposableSingletons$AiCaptureDialogsKt.INSTANCE.m8630getLambda$1120649608$app(), startRestartGroup, 805306416, Videoio.CAP_PROP_XI_DEBOUNCE_T0);
                PhotoPanelsKt.ComponentPanel(fontWorkspace, z, startRestartGroup, i2 & 126);
                startRestartGroup.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                endRestartGroup = startRestartGroup.endRestartGroup();
                if (endRestartGroup != null) {
                    function2 = new Function2() { // from class: com.example.xie.workbench.fonts.AiCaptureDialogsKt$$ExternalSyntheticLambda23
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return AiCaptureDialogsKt.AiComponentCapturePanel$lambda$59(FontWorkspace.this, z, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    };
                    endRestartGroup.updateScope(function2);
                }
                return;
            }
            composer2 = startRestartGroup;
            composer2.startReplaceGroup(1111408802);
            composer2.endReplaceGroup();
            List<ComponentComposer.Item> componentItems$app = fontWorkspace.getComponentItems$app();
            if (!(componentItems$app instanceof Collection) || !componentItems$app.isEmpty()) {
                Iterator<T> it = componentItems$app.iterator();
                while (it.hasNext()) {
                    if (((ComponentComposer.Item) it.next()).getRequired() && (i3 = i3 + 1) < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
            }
            final int i4 = i3;
            final int size = i4 - fontWorkspace.getMissingComponents().size();
            AiQrCapturePanel(fontWorkspace.getCaptureUrl(), "扫码录入二维码", ComposableLambdaKt.rememberComposableLambda(-1037483114, true, new Function2() { // from class: com.example.xie.workbench.fonts.AiCaptureDialogsKt$$ExternalSyntheticLambda24
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AiCaptureDialogsKt.AiComponentCapturePanel$lambda$68(FontWorkspace.this, size, i4, z, mutableState, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer2, 54), composer2, Videoio.CAP_PROP_XI_DECIMATION_VERTICAL);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            function2 = new Function2() { // from class: com.example.xie.workbench.fonts.AiCaptureDialogsKt$$ExternalSyntheticLambda25
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AiCaptureDialogsKt.AiComponentCapturePanel$lambda$69(FontWorkspace.this, z, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            };
            endRestartGroup.updateScope(function2);
        }
    }

    private static final boolean AiComponentCapturePanel$lambda$55(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void AiComponentCapturePanel$lambda$56(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    static final Unit AiComponentCapturePanel$lambda$58$lambda$57(MutableState mutableState) {
        AiComponentCapturePanel$lambda$56(mutableState, false);
        return Unit.INSTANCE;
    }

    static final Unit AiComponentCapturePanel$lambda$68(final FontWorkspace fontWorkspace, final int i, final int i2, boolean z, final MutableState mutableState, Composer composer, int i3) {
        String str;
        int i4;
        String str2;
        int i5;
        ComposerKt.sourceInformation(composer, "C177@9437L10,175@9211L262,181@9688L318:AiCaptureDialogs.kt#z4vgs6");
        if (composer.shouldExecute((i3 & 3) != 2, i3 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1037483114, i3, -1, "com.example.xie.workbench.fonts.AiComponentCapturePanel.<anonymous> (AiCaptureDialogs.kt:175)");
            }
            if (fontWorkspace.getBusy()) {
                str = fontWorkspace.getStatus();
                if (str == null) {
                    str = "";
                }
            } else {
                str = "已录入 " + i + " / " + i2 + " 项";
            }
            LocalizedUiKt.m8673UiTextIbK3jfQ(str, TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "ai_component_status"), CloudColors.INSTANCE.m8559getMuted0d7_KjU(), 0L, null, null, null, 0L, null, TextAlign.m8020boximpl(TextAlign.INSTANCE.m8027getCentere0LSkKk()), 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodyMedium(), false, composer, Videoio.CAP_PROP_XI_DECIMATION_VERTICAL, 0, 196088);
            Composer composer2 = composer;
            if (i2 > 0) {
                composer2.startReplaceGroup(-588850321);
                ComposerKt.sourceInformation(composer2, "178@9527L67,178@9494L185");
                ComposerKt.sourceInformationMarkerStart(composer2, -588849383, "CC(remember):AiCaptureDialogs.kt#9igjgp");
                boolean changed = composer2.changed(i) | composer2.changed(i2);
                Object rememberedValue = composer2.rememberedValue();
                if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function0() { // from class: com.example.xie.workbench.fonts.AiCaptureDialogsKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            float coerceIn;
                            coerceIn = RangesKt.coerceIn(i / i2, 0.0f, 1.0f);
                            return Float.valueOf(coerceIn);
                        }
                    };
                    composer2.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                i5 = 1;
                str2 = "CC(remember):AiCaptureDialogs.kt#9igjgp";
                i4 = -1083915540;
                ProgressIndicatorKt.m3004LinearProgressIndicatorGJbTh5U((Function0) rememberedValue, TestTagKt.testTag(SizeKt.m1479height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), C0747Dp.m8149constructorimpl(8.0f)), "component_capture_progress"), 0L, 0L, 0, 0.0f, null, composer, 48, 124);
                composer2 = composer;
            } else {
                i4 = -1083915540;
                str2 = "CC(remember):AiCaptureDialogs.kt#9igjgp";
                i5 = 1;
                composer2.startReplaceGroup(-1083915540);
            }
            composer2.endReplaceGroup();
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, i5, null);
            Arrangement.HorizontalOrVertical m1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C0747Dp.m8149constructorimpl(8.0f));
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(m1317spacedBy0680j_4, centerVertically, composer2, 54);
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer2, fillMaxWidth$default);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer2.startReusableNode();
            if (composer2.getInserting()) {
                composer2.createNode(constructor);
            } else {
                composer2.useNode();
            }
            Composer m4636constructorimpl = Updater.m4636constructorimpl(composer2);
            Updater.m4644setimpl(m4636constructorimpl, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(m4636constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(m4636constructorimpl, Integer.valueOf(hashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(m4636constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(m4636constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer2, 2140740286, "C182@9825L43,183@9892L14,183@9881L115:AiCaptureDialogs.kt#z4vgs6");
            AiLocalCaptureButton(fontWorkspace, RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), composer2, 0, 0);
            String str3 = str2;
            ComposerKt.sourceInformationMarkerStart(composer2, -1177867864, str3);
            boolean changed2 = composer2.changed(mutableState);
            Object rememberedValue2 = composer2.rememberedValue();
            if (changed2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.example.xie.workbench.fonts.AiCaptureDialogsKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return AiCaptureDialogsKt.AiComponentCapturePanel$lambda$68$lambda$65$lambda$64$lambda$63(MutableState.this);
                    }
                };
                composer2.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            int i6 = i4;
            Composer composer3 = composer2;
            ButtonKt.TextButton((Function0) rememberedValue2, TestTagKt.testTag(SizeKt.m1481heightInVpY3zN4$default(Modifier.INSTANCE, C0747Dp.m8149constructorimpl(48.0f), 0.0f, 2, null), "preview_components"), z, null, null, null, null, null, null, ComposableSingletons$AiCaptureDialogsKt.INSTANCE.getLambda$284679799$app(), composer3, 805306416, 504);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            if (fontWorkspace.getBusy() || (fontWorkspace.getCapturing() && !fontWorkspace.getCapturePaused())) {
                composer3.startReplaceGroup(i6);
            } else {
                composer3.startReplaceGroup(-588832262);
                ComposerKt.sourceInformation(composer3, "185@10070L78,185@10059L164");
                ComposerKt.sourceInformationMarkerStart(composer3, -588831996, str3);
                boolean changedInstance = composer3.changedInstance(fontWorkspace);
                Object rememberedValue3 = composer3.rememberedValue();
                if (changedInstance || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue3 = new Function0() { // from class: com.example.xie.workbench.fonts.AiCaptureDialogsKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return AiCaptureDialogsKt.AiComponentCapturePanel$lambda$68$lambda$67$lambda$66(FontWorkspace.this);
                        }
                    };
                    composer3.updateRememberedValue(rememberedValue3);
                }
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ButtonKt.TextButton((Function0) rememberedValue3, TestTagKt.testTag(Modifier.INSTANCE, "retry_component_capture"), z, null, null, null, null, null, null, ComposableSingletons$AiCaptureDialogsKt.INSTANCE.getLambda$1315032357$app(), composer3, 805306416, 504);
            }
            composer3.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit AiComponentCapturePanel$lambda$68$lambda$65$lambda$64$lambda$63(MutableState mutableState) {
        AiComponentCapturePanel$lambda$56(mutableState, true);
        return Unit.INSTANCE;
    }

    static final Unit AiComponentCapturePanel$lambda$68$lambda$67$lambda$66(FontWorkspace fontWorkspace) {
        if (fontWorkspace.getCapturing()) {
            fontWorkspace.retryCapture();
        } else {
            fontWorkspace.openComponents();
        }
        return Unit.INSTANCE;
    }

    private static final void AiScanCaptureStatus(final FontWorkspace fontWorkspace, Composer composer, final int i) {
        int i2;
        int i3;
        Composer startRestartGroup = composer.startRestartGroup(1549136676);
        ComposerKt.sourceInformation(startRestartGroup, "C(AiScanCaptureStatus)N(w)194@10460L10,193@10300L196,198@10718L47:AiCaptureDialogs.kt#z4vgs6");
        if ((i & 6) == 0) {
            i2 = i | (startRestartGroup.changedInstance(fontWorkspace) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1549136676, i2, -1, "com.example.xie.workbench.fonts.AiScanCaptureStatus (AiCaptureDialogs.kt:192)");
            }
            int i4 = i2;
            LocalizedUiKt.m8673UiTextIbK3jfQ(fontWorkspace.getAiCaptureStatus(), TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "ai_scan_status"), CloudColors.INSTANCE.m8559getMuted0d7_KjU(), 0L, null, null, null, 0L, null, TextAlign.m8020boximpl(TextAlign.INSTANCE.m8027getCentere0LSkKk()), 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(startRestartGroup, MaterialTheme.$stable).getBodyMedium(), false, startRestartGroup, Videoio.CAP_PROP_XI_DECIMATION_VERTICAL, 0, 196088);
            startRestartGroup = startRestartGroup;
            if (fontWorkspace.getAiCaptureTarget() > 0) {
                startRestartGroup.startReplaceGroup(-1633296575);
                ComposerKt.sourceInformation(startRestartGroup, "195@10557L81,195@10524L189");
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1633295627, "CC(remember):AiCaptureDialogs.kt#9igjgp");
                boolean changedInstance = startRestartGroup.changedInstance(fontWorkspace);
                Object rememberedValue = startRestartGroup.rememberedValue();
                if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function0() { // from class: com.example.xie.workbench.fonts.AiCaptureDialogsKt$$ExternalSyntheticLambda12
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            float coerceIn;
                            FontWorkspace fontWorkspace2 = FontWorkspace.this;
                            coerceIn = RangesKt.coerceIn(fontWorkspace2.getAiCaptureRecorded() / fontWorkspace2.getAiCaptureTarget(), 0.0f, 1.0f);
                            return Float.valueOf(coerceIn);
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                i3 = 896967070;
                ProgressIndicatorKt.m3004LinearProgressIndicatorGJbTh5U((Function0) rememberedValue, TestTagKt.testTag(SizeKt.m1479height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), C0747Dp.m8149constructorimpl(8.0f)), "ai_scan_progress"), 0L, 0L, 0, 0.0f, null, startRestartGroup, 48, 124);
                startRestartGroup = startRestartGroup;
            } else {
                i3 = 896967070;
                startRestartGroup.startReplaceGroup(896967070);
            }
            startRestartGroup.endReplaceGroup();
            AiLocalCaptureButton(fontWorkspace, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), startRestartGroup, (i4 & 14) | 48, 0);
            if (fontWorkspace.getBusy() || (fontWorkspace.getError() == null && !fontWorkspace.getCapturePaused())) {
                startRestartGroup.startReplaceGroup(i3);
            } else {
                startRestartGroup.startReplaceGroup(-1633287314);
                ComposerKt.sourceInformation(startRestartGroup, "199@10826L78,199@10815L138");
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1633287022, "CC(remember):AiCaptureDialogs.kt#9igjgp");
                boolean changedInstance2 = startRestartGroup.changedInstance(fontWorkspace);
                Object rememberedValue2 = startRestartGroup.rememberedValue();
                if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue2 = new Function0() { // from class: com.example.xie.workbench.fonts.AiCaptureDialogsKt$$ExternalSyntheticLambda13
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return AiCaptureDialogsKt.AiScanCaptureStatus$lambda$73$lambda$72(FontWorkspace.this);
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ButtonKt.TextButton((Function0) rememberedValue2, TestTagKt.testTag(Modifier.INSTANCE, "ai_scan_retry"), false, null, null, null, null, null, null, ComposableSingletons$AiCaptureDialogsKt.INSTANCE.m8632getLambda$569881357$app(), startRestartGroup, 805306416, Videoio.CAP_PROP_XI_DEBOUNCE_T0);
            }
            startRestartGroup.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.fonts.AiCaptureDialogsKt$$ExternalSyntheticLambda14
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AiCaptureDialogsKt.AiScanCaptureStatus$lambda$74(FontWorkspace.this, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit AiScanCaptureStatus$lambda$73$lambda$72(FontWorkspace fontWorkspace) {
        if (fontWorkspace.getCapturing()) {
            fontWorkspace.retryCapture();
        } else {
            fontWorkspace.startCapture(false, true);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:36:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final void AiLocalCaptureButton(final com.example.xie.workbench.fonts.FontWorkspace r21, androidx.compose.p000ui.Modifier r22, androidx.compose.runtime.Composer r23, final int r24, final int r25) {
        /*
            Method dump skipped, instructions count: 378
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.fonts.AiCaptureDialogsKt.AiLocalCaptureButton(com.example.xie.workbench.fonts.FontWorkspace, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int, int):void");
    }

    private static final boolean AiLocalCaptureButton$lambda$77(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void AiLocalCaptureButton$lambda$78(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    static final Unit AiLocalCaptureButton$lambda$83$lambda$80$lambda$79(MutableState mutableState) {
        AiLocalCaptureButton$lambda$78(mutableState, true);
        return Unit.INSTANCE;
    }

    static final Unit AiLocalCaptureButton$lambda$83$lambda$82$lambda$81(MutableState mutableState) {
        AiLocalCaptureButton$lambda$78(mutableState, false);
        return Unit.INSTANCE;
    }
}
