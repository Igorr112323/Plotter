package com.example.xie.workbench.fondant;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import androidx.activity.compose.ActivityResultRegistryKt;
import androidx.activity.compose.ManagedActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.BoxWithConstraintsKt;
import androidx.compose.foundation.layout.BoxWithConstraintsScope;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.selection.SelectableGroupKt;
import androidx.compose.foundation.selection.SelectableKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material3.AndroidAlertDialog_androidKt;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.ChipKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.OutlinedTextFieldKt;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.RadioButtonKt;
import androidx.compose.material3.SliderKt;
import androidx.compose.material3.TextFieldColors;
import androidx.compose.p000ui.Alignment;
import androidx.compose.p000ui.ComposedModifierKt;
import androidx.compose.p000ui.Modifier;
import androidx.compose.p000ui.graphics.AndroidImageBitmap_androidKt;
import androidx.compose.p000ui.graphics.Shape;
import androidx.compose.p000ui.layout.MeasurePolicy;
import androidx.compose.p000ui.node.ComposeUiNode;
import androidx.compose.p000ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p000ui.platform.CompositionLocalsKt;
import androidx.compose.p000ui.platform.TestTagKt;
import androidx.compose.p000ui.semantics.Role;
import androidx.compose.p000ui.semantics.SemanticsModifierKt;
import androidx.compose.p000ui.semantics.SemanticsPropertiesKt;
import androidx.compose.p000ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.p000ui.text.TextStyle;
import androidx.compose.p000ui.text.input.VisualTransformation;
import androidx.compose.p000ui.unit.C0747Dp;
import androidx.compose.p000ui.unit.Density;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.PrimitiveSnapshotStateKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.profileinstaller.ProfileVerifier;
import com.example.xie.workbench.ComponentsKt;
import com.example.xie.workbench.CreationMode;
import com.example.xie.workbench.EditorDraft;
import com.example.xie.workbench.EditorScreensKt;
import com.example.xie.workbench.EditorSheetsKt;
import com.example.xie.workbench.NoteDemoControlsKt;
import com.example.xie.workbench.NoteDemoStep;
import com.example.xie.workbench.WorkbenchState;
import com.example.xie.workbench.fondant.FondantFiles;
import com.example.xie.workbench.localization.LocalizedUiKt;
import com.example.xie.workbench.localization.UiRuntime;
import com.example.xie.workbench.machine.MachineConnectionState;
import com.example.xie.workbench.machine.MotionController;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.bouncycastle.i18n.TextBundle;
import org.bouncycastle.jcajce.util.AnnotatedPrivateKey;
import org.bouncycastle.pqc.crypto.crystals.kyber.KyberEngine;
import org.opencv.imgcodecs.Imgcodecs;
import org.opencv.videoio.Videoio;

/* compiled from: FondantSheets.kt */
@Metadata(m443d1 = {"\u0000H\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0015\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0007¢\u0006\u0002\u0010\u0004\u001a\u0015\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0007¢\u0006\u0002\u0010\u0004\u001a\u0015\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0007¢\u0006\u0002\u0010\u0004\u001a;\u0010\u0007\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\t2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00010\u000fH\u0003¢\u0006\u0002\u0010\u0010¨\u0006\u0011²\u0006\n\u0010\u0012\u001a\u00020\fX\u008a\u008e\u0002²\u0006\n\u0010\u0013\u001a\u00020\tX\u008a\u008e\u0002²\u0006\n\u0010\u0014\u001a\u00020\tX\u008a\u008e\u0002²\u0006\n\u0010\u0015\u001a\u00020\tX\u008a\u008e\u0002²\u0006\n\u0010\u0016\u001a\u00020\fX\u008a\u008e\u0002²\u0006\n\u0010\u0017\u001a\u00020\fX\u008a\u008e\u0002²\u0006\n\u0010\u0018\u001a\u00020\u0019X\u008a\u008e\u0002²\u0006\n\u0010\u001a\u001a\u00020\tX\u008a\u008e\u0002²\u0006\n\u0010\u001b\u001a\u00020\tX\u008a\u008e\u0002²\u0006\u0010\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dX\u008a\u008e\u0002²\u0006\f\u0010\u001f\u001a\u0004\u0018\u00010 X\u008a\u008e\u0002²\u0006\f\u0010!\u001a\u0004\u0018\u00010\"X\u008a\u008e\u0002²\u0006\f\u0010#\u001a\u0004\u0018\u00010\tX\u008a\u008e\u0002²\u0006\n\u0010$\u001a\u00020\fX\u008a\u008e\u0002²\u0006\n\u0010%\u001a\u00020\tX\u008a\u008e\u0002²\u0006\n\u0010&\u001a\u00020\u0019X\u008a\u008e\u0002²\u0006\n\u0010'\u001a\u00020\tX\u008a\u008e\u0002²\u0006\n\u0010(\u001a\u00020\fX\u008a\u008e\u0002"}, m444d2 = {"FondantAssetSheet", "", "state", "Lcom/example/xie/workbench/WorkbenchState;", "(Lcom/example/xie/workbench/WorkbenchState;Landroidx/compose/runtime/Composer;I)V", "FondantTextSheet", "FondantRecognitionSheet", "FondantRecognitionModeOption", AnnotatedPrivateKey.LABEL, "", "description", "selected", "", "tag", "onSelect", "Lkotlin/Function0;", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "app", "clear", TextBundle.TEXT_ENTRY, "size", "gap", "italic", "bold", "boldAmount", "", "font", "fontName", "catalog", "", "Lcom/example/xie/workbench/fondant/FondantFiles$FontEntry;", "preview", "Landroid/graphics/Bitmap;", "previewed", "Lcom/example/xie/workbench/EditorDraft;", "error", "busy", "method", "threshold", "mode", "invert"}, m445k = 2, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class FondantSheetsKt {
    static final Unit FondantAssetSheet$lambda$23(WorkbenchState workbenchState, int i, Composer composer, int i2) {
        FondantAssetSheet(workbenchState, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit FondantRecognitionModeOption$lambda$161(String str, String str2, boolean z, String str3, Function0 function0, int i, Composer composer, int i2) {
        FondantRecognitionModeOption(str, str2, z, str3, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit FondantRecognitionSheet$lambda$158(WorkbenchState workbenchState, int i, Composer composer, int i2) {
        FondantRecognitionSheet(workbenchState, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit FondantTextSheet$lambda$116(WorkbenchState workbenchState, int i, Composer composer, int i2) {
        FondantTextSheet(workbenchState, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void FondantAssetSheet(final WorkbenchState state, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(state, "state");
        Composer startRestartGroup = composer.startRestartGroup(1876697911);
        ComposerKt.sourceInformation(startRestartGroup, "C(FondantAssetSheet)N(state)36@1518L7,37@1564L7,38@1597L31,39@1717L48,39@1644L121,40@1788L18,40@1808L580,40@1770L618:FondantSheets.kt#pfrg1e");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(state) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1876697911, i2, -1, "com.example.xie.workbench.fondant.FondantAssetSheet (FondantSheets.kt:35)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final Context context = (Context) consume;
            ProvidableCompositionLocal<NoteDemoStep> localNoteDemo = NoteDemoControlsKt.getLocalNoteDemo();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume2 = startRestartGroup.consume(localNoteDemo);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final boolean z = consume2 != null;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -379566506, "CC(remember):FondantSheets.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            final MutableState mutableState = (MutableState) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ActivityResultContracts.OpenDocument openDocument = new ActivityResultContracts.OpenDocument();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -379562649, "CC(remember):FondantSheets.kt#9igjgp");
            boolean changedInstance = startRestartGroup.changedInstance(state) | startRestartGroup.changedInstance(context);
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (changedInstance || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function1() { // from class: com.example.xie.workbench.fondant.FondantSheetsKt$$ExternalSyntheticLambda36
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FondantSheetsKt.FondantAssetSheet$lambda$5$lambda$4(WorkbenchState.this, context, (Uri) obj);
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final ManagedActivityResultLauncher rememberLauncherForActivityResult = ActivityResultRegistryKt.rememberLauncherForActivityResult(openDocument, (Function1) rememberedValue2, startRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -379560407, "CC(remember):FondantSheets.kt#9igjgp");
            boolean changedInstance2 = startRestartGroup.changedInstance(state);
            Object rememberedValue3 = startRestartGroup.rememberedValue();
            if (changedInstance2 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function0() { // from class: com.example.xie.workbench.fondant.FondantSheetsKt$$ExternalSyntheticLambda37
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FondantSheetsKt.FondantAssetSheet$lambda$7$lambda$6(WorkbenchState.this);
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            EditorSheetsKt.SheetFrame("打开素材", (Function0) rememberedValue3, null, false, ComposableLambdaKt.rememberComposableLambda(-364987546, true, new Function3() { // from class: com.example.xie.workbench.fondant.FondantSheetsKt$$ExternalSyntheticLambda38
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return FondantSheetsKt.FondantAssetSheet$lambda$14(WorkbenchState.this, z, rememberLauncherForActivityResult, mutableState, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, startRestartGroup, 54), startRestartGroup, 24582, 12);
            if (FondantAssetSheet$lambda$1(mutableState)) {
                startRestartGroup.startReplaceGroup(-379540538);
                ComposerKt.sourceInformation(startRestartGroup, "45@2431L13,45@2509L77,45@2601L39,45@2402L239");
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -379539836, "CC(remember):FondantSheets.kt#9igjgp");
                Object rememberedValue4 = startRestartGroup.rememberedValue();
                if (rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue4 = new Function0() { // from class: com.example.xie.workbench.fondant.FondantSheetsKt$$ExternalSyntheticLambda39
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FondantSheetsKt.FondantAssetSheet$lambda$16$lambda$15(MutableState.this);
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue4);
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                AndroidAlertDialog_androidKt.m2334AlertDialogOix01E0((Function0) rememberedValue4, ComposableLambdaKt.rememberComposableLambda(-1411910582, true, new Function2() { // from class: com.example.xie.workbench.fondant.FondantSheetsKt$$ExternalSyntheticLambda40
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return FondantSheetsKt.FondantAssetSheet$lambda$19(WorkbenchState.this, mutableState, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, startRestartGroup, 54), null, ComposableLambdaKt.rememberComposableLambda(-736750456, true, new Function2() { // from class: com.example.xie.workbench.fondant.FondantSheetsKt$$ExternalSyntheticLambda41
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return FondantSheetsKt.FondantAssetSheet$lambda$22(MutableState.this, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, startRestartGroup, 54), null, ComposableSingletons$FondantSheetsKt.INSTANCE.m8627getLambda$61590330$app(), ComposableSingletons$FondantSheetsKt.INSTANCE.m8626getLambda$1871493915$app(), null, 0L, 0L, 0L, 0L, 0.0f, null, startRestartGroup, 1772598, 0, 16276);
                startRestartGroup = startRestartGroup;
            } else {
                startRestartGroup.startReplaceGroup(1116754027);
            }
            startRestartGroup.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.fondant.FondantSheetsKt$$ExternalSyntheticLambda42
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FondantSheetsKt.FondantAssetSheet$lambda$23(WorkbenchState.this, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean FondantAssetSheet$lambda$1(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void FondantAssetSheet$lambda$2(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    static final Unit FondantAssetSheet$lambda$5$lambda$4(WorkbenchState workbenchState, Context context, Uri uri) {
        if (uri != null) {
            WorkbenchState.importFondant$default(workbenchState, context, uri, null, 4, null);
        }
        return Unit.INSTANCE;
    }

    static final Unit FondantAssetSheet$lambda$7$lambda$6(WorkbenchState workbenchState) {
        workbenchState.setSheet(null);
        return Unit.INSTANCE;
    }

    static final Unit FondantAssetSheet$lambda$14(final WorkbenchState workbenchState, final boolean z, final ManagedActivityResultLauncher managedActivityResultLauncher, final MutableState mutableState, ColumnScope SheetFrame, Composer composer, int i) {
        MachineConnectionState machine;
        MotionController motion;
        Intrinsics.checkNotNullParameter(SheetFrame, "$this$SheetFrame");
        ComposerKt.sourceInformation(composer, "C41@1950L73,41@1818L205,42@2128L27,42@2032L123,43@2350L32,43@2164L218:FondantSheets.kt#pfrg1e");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-364987546, i, -1, "com.example.xie.workbench.fondant.FondantAssetSheet.<anonymous> (FondantSheets.kt:41)");
            }
            String str = workbenchState.getFondantImportBusy() ? "导入中…" : "导入图片 / PDF";
            Modifier testTag = TestTagKt.testTag(Modifier.INSTANCE, "fondant_import");
            boolean z2 = !workbenchState.getFondantImportBusy();
            ComposerKt.sourceInformationMarkerStart(composer, 1434291183, "CC(remember):FondantSheets.kt#9igjgp");
            boolean changed = composer.changed(z) | composer.changedInstance(managedActivityResultLauncher);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.example.xie.workbench.fondant.FondantSheetsKt$$ExternalSyntheticLambda33
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FondantSheetsKt.FondantAssetSheet$lambda$14$lambda$9$lambda$8(z, managedActivityResultLauncher);
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.PrimaryButton(str, testTag, z2, null, (Function0) rememberedValue, composer, 48, 8);
            Modifier testTag2 = TestTagKt.testTag(Modifier.INSTANCE, "fondant_create_text");
            boolean z3 = !workbenchState.getFondantImportBusy();
            ComposerKt.sourceInformationMarkerStart(composer, 1434296833, "CC(remember):FondantSheets.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(workbenchState);
            Object rememberedValue2 = composer.rememberedValue();
            if (changedInstance || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.example.xie.workbench.fondant.FondantSheetsKt$$ExternalSyntheticLambda44
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FondantSheetsKt.FondantAssetSheet$lambda$14$lambda$11$lambda$10(WorkbenchState.this);
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.SecondaryButton("创建文字", testTag2, false, z3, (Function0) rememberedValue2, composer, 54, 4);
            Modifier testTag3 = TestTagKt.testTag(Modifier.INSTANCE, "fondant_clear");
            boolean z4 = !workbenchState.getFondantImportBusy() && ((machine = workbenchState.getMachine()) == null || (motion = machine.getMotion()) == null || !motion.getBusy()) && workbenchState.hasContent((EditorDraft) MapsKt.getValue(workbenchState.getDrafts(), CreationMode.FONDANT));
            ComposerKt.sourceInformationMarkerStart(composer, 1434303942, "CC(remember):FondantSheets.kt#9igjgp");
            boolean changed2 = composer.changed(z);
            Object rememberedValue3 = composer.rememberedValue();
            if (changed2 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function0() { // from class: com.example.xie.workbench.fondant.FondantSheetsKt$$ExternalSyntheticLambda51
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FondantSheetsKt.FondantAssetSheet$lambda$14$lambda$13$lambda$12(z, mutableState);
                    }
                };
                composer.updateRememberedValue(rememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.SecondaryButton("清空", testTag3, false, z4, (Function0) rememberedValue3, composer, 54, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit FondantAssetSheet$lambda$14$lambda$9$lambda$8(boolean z, ManagedActivityResultLauncher managedActivityResultLauncher) {
        if (!z) {
            managedActivityResultLauncher.launch(new String[]{"image/*", "application/pdf"});
        }
        return Unit.INSTANCE;
    }

    static final Unit FondantAssetSheet$lambda$14$lambda$11$lambda$10(WorkbenchState workbenchState) {
        workbenchState.setSheet("fondantText");
        return Unit.INSTANCE;
    }

    static final Unit FondantAssetSheet$lambda$14$lambda$13$lambda$12(boolean z, MutableState mutableState) {
        if (!z) {
            FondantAssetSheet$lambda$2(mutableState, true);
        }
        return Unit.INSTANCE;
    }

    static final Unit FondantAssetSheet$lambda$16$lambda$15(MutableState mutableState) {
        FondantAssetSheet$lambda$2(mutableState, false);
        return Unit.INSTANCE;
    }

    static final Unit FondantAssetSheet$lambda$19(final WorkbenchState workbenchState, final MutableState mutableState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C45@2521L51,45@2510L75:FondantSheets.kt#pfrg1e");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1411910582, i, -1, "com.example.xie.workbench.fondant.FondantAssetSheet.<anonymous> (FondantSheets.kt:45)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, 363596669, "CC(remember):FondantSheets.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(workbenchState);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.example.xie.workbench.fondant.FondantSheetsKt$$ExternalSyntheticLambda52
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FondantSheetsKt.FondantAssetSheet$lambda$19$lambda$18$lambda$17(WorkbenchState.this, mutableState);
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonKt.TextButton((Function0) rememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$FondantSheetsKt.INSTANCE.getLambda$1469882477$app(), composer, 805306368, Videoio.CAP_PROP_XI_DEBOUNCE_POL);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit FondantAssetSheet$lambda$19$lambda$18$lambda$17(WorkbenchState workbenchState, MutableState mutableState) {
        workbenchState.clearFondant();
        workbenchState.setSheet(null);
        FondantAssetSheet$lambda$2(mutableState, false);
        return Unit.INSTANCE;
    }

    static final Unit FondantAssetSheet$lambda$22(final MutableState mutableState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C45@2613L13,45@2602L37:FondantSheets.kt#pfrg1e");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-736750456, i, -1, "com.example.xie.workbench.fondant.FondantAssetSheet.<anonymous> (FondantSheets.kt:45)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, 652416021, "CC(remember):FondantSheets.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.example.xie.workbench.fondant.FondantSheetsKt$$ExternalSyntheticLambda35
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FondantSheetsKt.FondantAssetSheet$lambda$22$lambda$21$lambda$20(MutableState.this);
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonKt.TextButton((Function0) rememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$FondantSheetsKt.INSTANCE.getLambda$2145042603$app(), composer, 805306374, Videoio.CAP_PROP_XI_DEBOUNCE_POL);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit FondantAssetSheet$lambda$22$lambda$21$lambda$20(MutableState mutableState) {
        FondantAssetSheet$lambda$2(mutableState, false);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x042e  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x046d  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x04e6  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x02fc A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0384  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x03a3  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x03c3  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x03e1  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0407  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void FondantTextSheet(final com.example.xie.workbench.WorkbenchState r70, androidx.compose.runtime.Composer r71, final int r72) {
        /*
            Method dump skipped, instructions count: 1280
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.fondant.FondantSheetsKt.FondantTextSheet(com.example.xie.workbench.WorkbenchState, androidx.compose.runtime.Composer, int):void");
    }

    private static final String FondantTextSheet$lambda$26(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final String FondantTextSheet$lambda$30(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final String FondantTextSheet$lambda$34(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final boolean FondantTextSheet$lambda$38(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void FondantTextSheet$lambda$39(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean FondantTextSheet$lambda$42(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void FondantTextSheet$lambda$43(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final float FondantTextSheet$lambda$46(MutableFloatState mutableFloatState) {
        return mutableFloatState.getFloatValue();
    }

    private static final String FondantTextSheet$lambda$50(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final String FondantTextSheet$lambda$54(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final List<FondantFiles.FontEntry> FondantTextSheet$lambda$57(MutableState<List<FondantFiles.FontEntry>> mutableState) {
        return mutableState.getValue();
    }

    static final Unit FondantTextSheet$lambda$62$lambda$61(final WorkbenchState workbenchState, Context context, final MutableState mutableState, final MutableState mutableState2, final MutableState mutableState3, Uri uri) {
        if (uri != null) {
            workbenchState.importFondant(context, uri, new Function1() { // from class: com.example.xie.workbench.fondant.FondantSheetsKt$$ExternalSyntheticLambda17
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return FondantSheetsKt.FondantTextSheet$lambda$62$lambda$61$lambda$60$lambda$59(WorkbenchState.this, mutableState, mutableState2, mutableState3, (FondantFiles.Imported) obj);
                }
            });
        }
        return Unit.INSTANCE;
    }

    static final Unit FondantTextSheet$lambda$62$lambda$61$lambda$60$lambda$59(WorkbenchState workbenchState, MutableState mutableState, MutableState mutableState2, MutableState mutableState3, FondantFiles.Imported imported) {
        Intrinsics.checkNotNullParameter(imported, "imported");
        mutableState.setValue(imported.getReference());
        mutableState2.setValue(StringsKt.removeSuffix(imported.getName(), (CharSequence) ".ttf"));
        mutableState3.setValue(workbenchState.fondantFonts());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Bitmap FondantTextSheet$lambda$67(MutableState<Bitmap> mutableState) {
        return mutableState.getValue();
    }

    private static final EditorDraft FondantTextSheet$lambda$70(MutableState<EditorDraft> mutableState) {
        return mutableState.getValue();
    }

    private static final String FondantTextSheet$lambda$73(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final boolean FondantTextSheet$lambda$76(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void FondantTextSheet$lambda$77(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    static final Unit FondantTextSheet$lambda$83$lambda$82(WorkbenchState workbenchState) {
        workbenchState.setSheet(null);
        return Unit.INSTANCE;
    }

    static final Unit FondantTextSheet$lambda$87(final EditorDraft editorDraft, final WorkbenchState workbenchState, MutableState mutableState, MutableState mutableState2, MutableState mutableState3, MutableState mutableState4, MutableState mutableState5, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C85@5619L85,85@5430L274:FondantSheets.kt#pfrg1e");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1440441559, i, -1, "com.example.xie.workbench.fondant.FondantTextSheet.<anonymous> (FondantSheets.kt:85)");
            }
            Modifier testTag = TestTagKt.testTag(Modifier.INSTANCE, "fondant_generate_text");
            boolean z = (editorDraft == null || StringsKt.isBlank(FondantTextSheet$lambda$26(mutableState)) || !Intrinsics.areEqual(FondantTextSheet$lambda$70(mutableState2), editorDraft) || FondantTextSheet$lambda$67(mutableState3) == null || FondantTextSheet$lambda$73(mutableState4) != null || FondantTextSheet$lambda$76(mutableState5) || workbenchState.getFondantImportBusy()) ? false : true;
            ComposerKt.sourceInformationMarkerStart(composer, -1284862722, "CC(remember):FondantSheets.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(workbenchState) | composer.changedInstance(editorDraft);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.example.xie.workbench.fondant.FondantSheetsKt$$ExternalSyntheticLambda54
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FondantSheetsKt.FondantTextSheet$lambda$87$lambda$86$lambda$85(WorkbenchState.this, editorDraft);
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.PrimaryButton("生成轮廓", testTag, z, null, (Function0) rememberedValue, composer, 54, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit FondantTextSheet$lambda$87$lambda$86$lambda$85(WorkbenchState workbenchState, final EditorDraft editorDraft) {
        workbenchState.updateDraft(CreationMode.FONDANT, new Function1() { // from class: com.example.xie.workbench.fondant.FondantSheetsKt$$ExternalSyntheticLambda43
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FondantSheetsKt.FondantTextSheet$lambda$87$lambda$86$lambda$85$lambda$84(EditorDraft.this, (EditorDraft) obj);
            }
        });
        workbenchState.setSheet(null);
        return Unit.INSTANCE;
    }

    static final EditorDraft FondantTextSheet$lambda$87$lambda$86$lambda$85$lambda$84(EditorDraft editorDraft, EditorDraft it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Intrinsics.checkNotNull(editorDraft);
        return editorDraft;
    }

    static final Unit FondantTextSheet$lambda$115(final MutableState mutableState, final WorkbenchState workbenchState, final MutableState mutableState2, final MutableState mutableState3, final MutableState mutableState4, MutableState mutableState5, final MutableState mutableState6, final Float f, final MutableState mutableState7, final Float f2, final boolean z, final ManagedActivityResultLauncher managedActivityResultLauncher, final MutableState mutableState8, final MutableState mutableState9, final MutableFloatState mutableFloatState, MutableState mutableState10, EditorDraft editorDraft, MutableState mutableState11, MutableState mutableState12, ColumnScope SheetFrame, Composer composer, int i) {
        float f3;
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(SheetFrame, "$this$SheetFrame");
        ComposerKt.sourceInformation(composer, "C88@5740L31,88@5841L20,88@5717L164,89@5936L36,89@5890L82,90@6008L7,91@6078L904,91@6034L948,99@6991L862,109@7986L11,109@8087L24,109@7929L706:FondantSheets.kt#pfrg1e");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-799579433, i, -1, "com.example.xie.workbench.fondant.FondantTextSheet.<anonymous> (FondantSheets.kt:88)");
            }
            String FondantTextSheet$lambda$26 = FondantTextSheet$lambda$26(mutableState);
            ComposerKt.sourceInformationMarkerStart(composer, 403311958, "CC(remember):FondantSheets.kt#9igjgp");
            boolean changed = composer.changed(mutableState);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.example.xie.workbench.fondant.FondantSheetsKt$$ExternalSyntheticLambda55
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FondantSheetsKt.FondantTextSheet$lambda$115$lambda$89$lambda$88(MutableState.this, mutableState4, (String) obj);
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            OutlinedTextFieldKt.OutlinedTextField(FondantTextSheet$lambda$26, (Function1<? super String, Unit>) rememberedValue, NoteDemoControlsKt.noteDemoTarget(TestTagKt.testTag(SizeKt.m1481heightInVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), C0747Dp.m8149constructorimpl(120.0f), 0.0f, 2, null), "fondant_text"), "文字", composer, 54), false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$FondantSheetsKt.INSTANCE.m8624getLambda$1717269891$app(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, false, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, composer, 1572864, 0, 0, 8388536);
            List<FondantFiles.FontEntry> FondantTextSheet$lambda$57 = FondantTextSheet$lambda$57(mutableState5);
            String FondantTextSheet$lambda$50 = FondantTextSheet$lambda$50(mutableState3);
            String FondantTextSheet$lambda$54 = FondantTextSheet$lambda$54(mutableState2);
            ComposerKt.sourceInformationMarkerStart(composer, 403318235, "CC(remember):FondantSheets.kt#9igjgp");
            boolean changed2 = composer.changed(mutableState2) | composer.changed(mutableState3);
            Object rememberedValue2 = composer.rememberedValue();
            if (changed2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function1() { // from class: com.example.xie.workbench.fondant.FondantSheetsKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FondantSheetsKt.FondantTextSheet$lambda$115$lambda$91$lambda$90(MutableState.this, mutableState3, (FondantFiles.FontEntry) obj);
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            FondantFontPickerKt.FondantFontPicker(workbenchState, FondantTextSheet$lambda$57, FondantTextSheet$lambda$50, FondantTextSheet$lambda$54, (Function1) rememberedValue2, composer, 0);
            ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = composer.consume(localDensity);
            ComposerKt.sourceInformationMarkerEnd(composer);
            final float fontScale = ((Density) consume).getFontScale();
            BoxWithConstraintsKt.BoxWithConstraints(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), null, false, ComposableLambdaKt.rememberComposableLambda(2056354753, true, new Function3() { // from class: com.example.xie.workbench.fondant.FondantSheetsKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return FondantSheetsKt.FondantTextSheet$lambda$115$lambda$99(fontScale, mutableState6, f, mutableState7, f2, workbenchState, z, managedActivityResultLauncher, (BoxWithConstraintsScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer, 54), composer, 3078, 6);
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical m1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C0747Dp.m8149constructorimpl(8.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(m1317spacedBy0680j_4, centerVertically, composer, 54);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, fillMaxWidth$default);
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
            Updater.m4644setimpl(m4636constructorimpl, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(m4636constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(m4636constructorimpl, Integer.valueOf(hashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(m4636constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(m4636constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 1203614756, "C100@7145L16,100@7127L123,101@7279L12,101@7263L115,102@7391L452:FondantSheets.kt#pfrg1e");
            boolean FondantTextSheet$lambda$38 = FondantTextSheet$lambda$38(mutableState8);
            ComposerKt.sourceInformationMarkerStart(composer, 731562819, "CC(remember):FondantSheets.kt#9igjgp");
            boolean changed3 = composer.changed(mutableState8);
            Object rememberedValue3 = composer.rememberedValue();
            if (changed3 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function0() { // from class: com.example.xie.workbench.fondant.FondantSheetsKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FondantSheetsKt.FondantTextSheet$lambda$115$lambda$109$lambda$101$lambda$100(MutableState.this);
                    }
                };
                composer.updateRememberedValue(rememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ChipKt.FilterChip(FondantTextSheet$lambda$38, (Function0) rememberedValue3, ComposableSingletons$FondantSheetsKt.INSTANCE.getLambda$1870031264$app(), TestTagKt.testTag(SizeKt.m1481heightInVpY3zN4$default(Modifier.INSTANCE, C0747Dp.m8149constructorimpl(48.0f), 0.0f, 2, null), "fondant_text_italic"), false, null, null, null, null, null, null, null, composer, 3456, 0, 4080);
            boolean FondantTextSheet$lambda$42 = FondantTextSheet$lambda$42(mutableState9);
            ComposerKt.sourceInformationMarkerStart(composer, 731567103, "CC(remember):FondantSheets.kt#9igjgp");
            boolean changed4 = composer.changed(mutableState9);
            Object rememberedValue4 = composer.rememberedValue();
            if (changed4 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = new Function0() { // from class: com.example.xie.workbench.fondant.FondantSheetsKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FondantSheetsKt.FondantTextSheet$lambda$115$lambda$109$lambda$103$lambda$102(MutableState.this);
                    }
                };
                composer.updateRememberedValue(rememberedValue4);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ChipKt.FilterChip(FondantTextSheet$lambda$42, (Function0) rememberedValue4, ComposableSingletons$FondantSheetsKt.INSTANCE.m8625getLambda$1814291831$app(), TestTagKt.testTag(SizeKt.m1481heightInVpY3zN4$default(Modifier.INSTANCE, C0747Dp.m8149constructorimpl(48.0f), 0.0f, 2, null), "fondant_text_bold"), false, null, null, null, null, null, null, null, composer, 3456, 0, 4080);
            Modifier weight$default = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer, weight$default);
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
            Updater.m4644setimpl(m4636constructorimpl2, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(m4636constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(m4636constructorimpl2, Integer.valueOf(hashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(m4636constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(m4636constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -2035824899, "C103@7497L10,103@7436L83,105@7746L82,104@7554L58,104@7536L293:FondantSheets.kt#pfrg1e");
            LocalizedUiKt.m8673UiTextIbK3jfQ("粗细 " + EditorScreensKt.measureLabel(FondantTextSheet$lambda$46(mutableFloatState)) + " mm", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getLabelSmall(), false, composer, 0, 0, 196606);
            float FondantTextSheet$lambda$46 = FondantTextSheet$lambda$46(mutableFloatState);
            ClosedFloatingPointRange<Float> rangeTo = RangesKt.rangeTo(0.0f, 1.0f);
            boolean FondantTextSheet$lambda$422 = FondantTextSheet$lambda$42(mutableState9);
            Modifier testTag = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "fondant_text_weight");
            ComposerKt.sourceInformationMarkerStart(composer, 1042716495, "CC(remember):FondantSheets.kt#9igjgp");
            Object rememberedValue5 = composer.rememberedValue();
            if (rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                rememberedValue5 = new Function1() { // from class: com.example.xie.workbench.fondant.FondantSheetsKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FondantSheetsKt.m247xccc2a1b0((SemanticsPropertyReceiver) obj);
                    }
                };
                composer.updateRememberedValue(rememberedValue5);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            Modifier semantics$default = SemanticsModifierKt.semantics$default(testTag, false, (Function1) rememberedValue5, 1, null);
            ComposerKt.sourceInformationMarkerStart(composer, 1042710327, "CC(remember):FondantSheets.kt#9igjgp");
            boolean changed5 = composer.changed(mutableFloatState);
            Object rememberedValue6 = composer.rememberedValue();
            if (changed5 || rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                rememberedValue6 = new Function1() { // from class: com.example.xie.workbench.fondant.FondantSheetsKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FondantSheetsKt.m248xdc25ec70(MutableFloatState.this, ((Float) obj).floatValue());
                    }
                };
                composer.updateRememberedValue(rememberedValue6);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            SliderKt.Slider(FondantTextSheet$lambda$46, (Function1) rememberedValue6, semantics$default, FondantTextSheet$lambda$422, rangeTo, 9, null, null, null, composer, ProfileVerifier.CompilationStatus.f218xf2722a21, Videoio.CAP_PROP_XI_WB_KR);
            Composer composer2 = composer;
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
            String FondantTextSheet$lambda$73 = FondantTextSheet$lambda$73(mutableState4);
            if (FondantTextSheet$lambda$73 == null) {
                composer2.startReplaceGroup(-380118601);
                composer2.endReplaceGroup();
                f3 = 1.0f;
                str = "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh";
                str2 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
            } else {
                composer2.startReplaceGroup(-380118600);
                ComposerKt.sourceInformation(composer2, "*108@7901L11,108@7873L46");
                f3 = 1.0f;
                str = "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh";
                str2 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                LocalizedUiKt.m8673UiTextIbK3jfQ(FondantTextSheet$lambda$73, null, MaterialTheme.INSTANCE.getColorScheme(composer2, MaterialTheme.$stable).getError(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composer, 0, 0, 262138);
                composer2 = composer;
                Unit unit = Unit.INSTANCE;
                composer2.endReplaceGroup();
                Unit unit2 = Unit.INSTANCE;
            }
            Modifier noteDemoTarget = NoteDemoControlsKt.noteDemoTarget(TestTagKt.testTag(PaddingKt.m1447padding3ABfNKs(BorderKt.m904borderxT4_qwU(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), C0747Dp.m8149constructorimpl(f3), MaterialTheme.INSTANCE.getColorScheme(composer2, MaterialTheme.$stable).getOutlineVariant(), RoundedCornerShapeKt.m1755RoundedCornerShape0680j_4(C0747Dp.m8149constructorimpl(12.0f))), C0747Dp.m8149constructorimpl(12.0f)), "fondant_text_preview"), "翻糖文字预览", composer2, 48);
            Arrangement.HorizontalOrVertical m1317spacedBy0680j_42 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C0747Dp.m8149constructorimpl(8.0f));
            ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(m1317spacedBy0680j_42, Alignment.INSTANCE.getStart(), composer2, 6);
            String str3 = str;
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, str3);
            int hashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap3 = composer2.getCurrentCompositionLocalMap();
            Modifier materializeModifier3 = ComposedModifierKt.materializeModifier(composer2, noteDemoTarget);
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            String str4 = str2;
            ComposerKt.sourceInformationMarkerStart(composer2, -553112988, str4);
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
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer2, -1149833282, "C110@8204L10,110@8173L110,111@8296L329:FondantSheets.kt#pfrg1e");
            LocalizedUiKt.m8673UiTextIbK3jfQ("预览框", TestTagKt.testTag(Modifier.INSTANCE, "fondant_text_preview_label"), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getLabelMedium(), false, composer, 54, 0, 196604);
            Modifier m1479height3ABfNKs = SizeKt.m1479height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), C0747Dp.m8149constructorimpl(180.0f));
            Alignment center = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, str3);
            int hashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap4 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier4 = ComposedModifierKt.materializeModifier(composer, m1479height3ABfNKs);
            Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, str4);
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor4);
            } else {
                composer.useNode();
            }
            Composer m4636constructorimpl4 = Updater.m4636constructorimpl(composer);
            Updater.m4644setimpl(m4636constructorimpl4, maybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(m4636constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(m4636constructorimpl4, Integer.valueOf(hashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(m4636constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(m4636constructorimpl4, materializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 2063776940, "C:FondantSheets.kt#pfrg1e");
            Bitmap FondantTextSheet$lambda$67 = FondantTextSheet$lambda$67(mutableState10);
            if (FondantTextSheet$lambda$67 == null || !Intrinsics.areEqual(FondantTextSheet$lambda$70(mutableState11), editorDraft)) {
                FondantTextSheet$lambda$67 = null;
            }
            if (FondantTextSheet$lambda$67 == null) {
                composer.startReplaceGroup(2063812185);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(2063812186);
                ComposerKt.sourceInformation(composer, "*112@8498L16,112@8434L104");
                ImageKt.m950Image5hnEew(AndroidImageBitmap_androidKt.asImageBitmap(FondantTextSheet$lambda$67), LocalizedUiKt.uiText("文字生成预览", composer, 6), SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), null, null, 0.0f, null, 0, composer, KyberEngine.KyberPolyBytes, Imgcodecs.IMWRITE_PNG_ALL_FILTERS);
                Unit unit3 = Unit.INSTANCE;
                composer.endReplaceGroup();
                Unit unit4 = Unit.INSTANCE;
            }
            if (FondantTextSheet$lambda$76(mutableState12)) {
                composer.startReplaceGroup(1590599466);
                ComposerKt.sourceInformation(composer, "113@8564L47");
                ProgressIndicatorKt.m2996CircularProgressIndicator4lLiAd8(SizeKt.m1493size3ABfNKs(Modifier.INSTANCE, C0747Dp.m8149constructorimpl(24.0f)), 0L, 0.0f, 0L, 0, 0.0f, composer, 6, 62);
            } else {
                composer.startReplaceGroup(2055445255);
            }
            composer.endReplaceGroup();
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
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit FondantTextSheet$lambda$115$lambda$89$lambda$88(MutableState mutableState, MutableState mutableState2, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(StringsKt.take(it, Videoio.CAP_IMAGES));
        mutableState2.setValue(null);
        return Unit.INSTANCE;
    }

    static final Unit FondantTextSheet$lambda$115$lambda$91$lambda$90(MutableState mutableState, MutableState mutableState2, FondantFiles.FontEntry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it.getName());
        mutableState2.setValue(it.getReference());
        return Unit.INSTANCE;
    }

    static final Unit FondantTextSheet$lambda$115$lambda$99(float f, final MutableState mutableState, Float f2, final MutableState mutableState2, Float f3, WorkbenchState workbenchState, final boolean z, final ManagedActivityResultLauncher managedActivityResultLauncher, BoxWithConstraintsScope BoxWithConstraints, Composer composer, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
        ComposerKt.sourceInformation(composer, "C93@6235L21,93@6190L782:FondantSheets.kt#pfrg1e");
        if ((i & 6) == 0) {
            i2 = i | (composer.changed(BoxWithConstraints) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (composer.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2056354753, i2, -1, "com.example.xie.workbench.fondant.FondantTextSheet.<anonymous>.<anonymous> (FondantSheets.kt:92)");
            }
            float m8163unboximpl = ((C0747Dp) RangesKt.coerceAtLeast(C0747Dp.m8147boximpl(C0747Dp.m8149constructorimpl(C0747Dp.m8149constructorimpl(BoxWithConstraints.mo1343getMaxWidthD9Ej5fM() - C0747Dp.m8149constructorimpl(16.0f)) / 3.0f)), C0747Dp.m8147boximpl(C0747Dp.m8149constructorimpl(C0747Dp.m8149constructorimpl(104.0f) * RangesKt.coerceAtMost(f, 1.5f))))).m8163unboximpl();
            Modifier testTag = TestTagKt.testTag(ScrollKt.horizontalScroll$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), ScrollKt.rememberScrollState(0, composer, 0, 1), false, null, false, 14, null), "fondant_text_parameters");
            Arrangement.HorizontalOrVertical m1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C0747Dp.m8149constructorimpl(8.0f));
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(m1317spacedBy0680j_4, centerVertically, composer, 54);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, testTag);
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
            Updater.m4644setimpl(m4636constructorimpl, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(m4636constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(m4636constructorimpl, Integer.valueOf(hashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(m4636constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(m4636constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -894639939, "C94@6427L9,94@6463L20,94@6405L125,95@6569L8,95@6604L21,95@6547L124,96@6703L108,96@6688L270:FondantSheets.kt#pfrg1e");
            String FondantTextSheet$lambda$30 = FondantTextSheet$lambda$30(mutableState);
            ComposerKt.sourceInformationMarkerStart(composer, -1137237850, "CC(remember):FondantSheets.kt#9igjgp");
            boolean changed = composer.changed(mutableState);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.example.xie.workbench.fondant.FondantSheetsKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FondantSheetsKt.m249x40355308(MutableState.this, (String) obj);
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            Function1 function1 = (Function1) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.NumberField("字号", FondantTextSheet$lambda$30, function1, NoteDemoControlsKt.noteDemoTarget(SizeKt.m1498width3ABfNKs(Modifier.INSTANCE, m8163unboximpl), "字号", composer, 48), "", f2 == null ? "请输入 0.1–10000" : null, false, composer, 24582, 64);
            String FondantTextSheet$lambda$34 = FondantTextSheet$lambda$34(mutableState2);
            ComposerKt.sourceInformationMarkerStart(composer, -1137233307, "CC(remember):FondantSheets.kt#9igjgp");
            boolean changed2 = composer.changed(mutableState2);
            Object rememberedValue2 = composer.rememberedValue();
            if (changed2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function1() { // from class: com.example.xie.workbench.fondant.FondantSheetsKt$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FondantSheetsKt.m250x69feb88c(MutableState.this, (String) obj);
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            Function1 function12 = (Function1) rememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.NumberField("行间隔", FondantTextSheet$lambda$34, function12, NoteDemoControlsKt.noteDemoTarget(SizeKt.m1498width3ABfNKs(Modifier.INSTANCE, m8163unboximpl), "行间隔", composer, 48), "mm", f3 == null ? "范围 -10–1000" : null, false, composer, 24582, 64);
            boolean z2 = !workbenchState.getFondantImportBusy();
            Modifier testTag2 = TestTagKt.testTag(SizeKt.m1481heightInVpY3zN4$default(SizeKt.m1498width3ABfNKs(Modifier.INSTANCE, m8163unboximpl), C0747Dp.m8149constructorimpl(56.0f), 0.0f, 2, null), "fondant_import_font");
            ComposerKt.sourceInformationMarkerStart(composer, -1137228919, "CC(remember):FondantSheets.kt#9igjgp");
            boolean changed3 = composer.changed(z) | composer.changedInstance(managedActivityResultLauncher);
            Object rememberedValue3 = composer.rememberedValue();
            if (changed3 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function0() { // from class: com.example.xie.workbench.fondant.FondantSheetsKt$$ExternalSyntheticLambda22
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FondantSheetsKt.m251x93c81e10(z, managedActivityResultLauncher);
                    }
                };
                composer.updateRememberedValue(rememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonKt.OutlinedButton((Function0) rememberedValue3, testTag2, z2, null, null, null, null, null, null, ComposableSingletons$FondantSheetsKt.INSTANCE.getLambda$2110127275$app(), composer, 805306368, 504);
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

    /* renamed from: FondantTextSheet$lambda$115$lambda$99$lambda$98$lambda$93$lambda$92 */
    static final Unit m249x40355308(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* renamed from: FondantTextSheet$lambda$115$lambda$99$lambda$98$lambda$95$lambda$94 */
    static final Unit m250x69feb88c(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* renamed from: FondantTextSheet$lambda$115$lambda$99$lambda$98$lambda$97$lambda$96 */
    static final Unit m251x93c81e10(boolean z, ManagedActivityResultLauncher managedActivityResultLauncher) {
        if (!z) {
            managedActivityResultLauncher.launch(new String[]{"font/ttf", "application/x-font-ttf", "application/octet-stream"});
        }
        return Unit.INSTANCE;
    }

    static final Unit FondantTextSheet$lambda$115$lambda$109$lambda$101$lambda$100(MutableState mutableState) {
        FondantTextSheet$lambda$39(mutableState, !FondantTextSheet$lambda$38(mutableState));
        return Unit.INSTANCE;
    }

    static final Unit FondantTextSheet$lambda$115$lambda$109$lambda$103$lambda$102(MutableState mutableState) {
        FondantTextSheet$lambda$43(mutableState, !FondantTextSheet$lambda$42(mutableState));
        return Unit.INSTANCE;
    }

    /* renamed from: FondantTextSheet$lambda$115$lambda$109$lambda$108$lambda$107$lambda$106 */
    static final Unit m248xdc25ec70(MutableFloatState mutableFloatState, float f) {
        mutableFloatState.setFloatValue(RangesKt.coerceIn(((float) Math.rint(f * 10.0f)) / 10.0f, 0.0f, 1.0f));
        return Unit.INSTANCE;
    }

    /* renamed from: FondantTextSheet$lambda$115$lambda$109$lambda$108$lambda$105$lambda$104 */
    static final Unit m247xccc2a1b0(SemanticsPropertyReceiver semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        SemanticsPropertiesKt.setContentDescription(semantics, UiRuntime.INSTANCE.text("字符粗细"));
        return Unit.INSTANCE;
    }

    public static final void FondantRecognitionSheet(final WorkbenchState state, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(state, "state");
        Composer startRestartGroup = composer.startRestartGroup(23958864);
        ComposerKt.sourceInformation(startRestartGroup, "C(FondantRecognitionSheet)N(state)122@8811L37,122@8795L53,123@8886L50,123@8870L66,124@8969L70,124@8953L86,125@9074L32,125@9058L48,126@9129L18,126@9155L411,133@9568L1410,126@9111L1867:FondantSheets.kt#pfrg1e");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(state) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(23958864, i2, -1, "com.example.xie.workbench.fondant.FondantRecognitionSheet (FondantSheets.kt:120)");
            }
            final FondantWorkspace fondant = ((EditorDraft) MapsKt.getValue(state.getDrafts(), CreationMode.FONDANT)).getFondant();
            Object[] objArr = new Object[0];
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1549637173, "CC(remember):FondantSheets.kt#9igjgp");
            boolean changedInstance = startRestartGroup.changedInstance(fondant);
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.example.xie.workbench.fondant.FondantSheetsKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        MutableState mutableStateOf$default;
                        mutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(FondantWorkspace.this.getMethod().name(), null, 2, null);
                        return mutableStateOf$default;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final MutableState mutableState = (MutableState) RememberSaveableKt.rememberSaveable(objArr, (Function0) rememberedValue, startRestartGroup, 0);
            Object[] objArr2 = new Object[0];
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1549639586, "CC(remember):FondantSheets.kt#9igjgp");
            boolean changedInstance2 = startRestartGroup.changedInstance(fondant);
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.example.xie.workbench.fondant.FondantSheetsKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        MutableFloatState mutableFloatStateOf;
                        FondantWorkspace fondantWorkspace = FondantWorkspace.this;
                        mutableFloatStateOf = PrimitiveSnapshotStateKt.mutableFloatStateOf(fondantWorkspace.getThreshold());
                        return mutableFloatStateOf;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final MutableFloatState mutableFloatState = (MutableFloatState) RememberSaveableKt.rememberSaveable(objArr2, (Function0) rememberedValue2, startRestartGroup, 0);
            Object[] objArr3 = new Object[0];
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1549642262, "CC(remember):FondantSheets.kt#9igjgp");
            boolean changedInstance3 = startRestartGroup.changedInstance(fondant);
            Object rememberedValue3 = startRestartGroup.rememberedValue();
            if (changedInstance3 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function0() { // from class: com.example.xie.workbench.fondant.FondantSheetsKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FondantSheetsKt.FondantRecognitionSheet$lambda$126$lambda$125(FondantWorkspace.this);
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final MutableState mutableState2 = (MutableState) RememberSaveableKt.rememberSaveable(objArr3, (Function0) rememberedValue3, startRestartGroup, 0);
            Object[] objArr4 = new Object[0];
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1549645584, "CC(remember):FondantSheets.kt#9igjgp");
            boolean changedInstance4 = startRestartGroup.changedInstance(fondant);
            Object rememberedValue4 = startRestartGroup.rememberedValue();
            if (changedInstance4 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = new Function0() { // from class: com.example.xie.workbench.fondant.FondantSheetsKt$$ExternalSyntheticLambda12
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        MutableState mutableStateOf$default;
                        mutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(FondantWorkspace.this.getInvert()), null, 2, null);
                        return mutableStateOf$default;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue4);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final MutableState mutableState3 = (MutableState) RememberSaveableKt.rememberSaveable(objArr4, (Function0) rememberedValue4, startRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1549647330, "CC(remember):FondantSheets.kt#9igjgp");
            boolean changedInstance5 = startRestartGroup.changedInstance(state);
            Object rememberedValue5 = startRestartGroup.rememberedValue();
            if (changedInstance5 || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                rememberedValue5 = new Function0() { // from class: com.example.xie.workbench.fondant.FondantSheetsKt$$ExternalSyntheticLambda13
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FondantSheetsKt.FondantRecognitionSheet$lambda$134$lambda$133(WorkbenchState.this);
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue5);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            EditorSheetsKt.SheetFrame("翻糖识别", (Function0) rememberedValue5, ComposableLambdaKt.rememberComposableLambda(-1857604179, true, new Function2() { // from class: com.example.xie.workbench.fondant.FondantSheetsKt$$ExternalSyntheticLambda14
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FondantSheetsKt.FondantRecognitionSheet$lambda$139(WorkbenchState.this, mutableState2, mutableState, mutableFloatState, mutableState3, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, startRestartGroup, 54), false, ComposableLambdaKt.rememberComposableLambda(331550271, true, new Function3() { // from class: com.example.xie.workbench.fondant.FondantSheetsKt$$ExternalSyntheticLambda15
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return FondantSheetsKt.FondantRecognitionSheet$lambda$157(MutableState.this, mutableState3, mutableFloatState, mutableState2, fondant, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, startRestartGroup, 54), startRestartGroup, 24966, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.fondant.FondantSheetsKt$$ExternalSyntheticLambda16
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FondantSheetsKt.FondantRecognitionSheet$lambda$158(WorkbenchState.this, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final String FondantRecognitionSheet$lambda$119(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final float FondantRecognitionSheet$lambda$123(MutableFloatState mutableFloatState) {
        return mutableFloatState.getFloatValue();
    }

    static final MutableState FondantRecognitionSheet$lambda$126$lambda$125(FondantWorkspace fondantWorkspace) {
        FondantRecognitionMode from = FondantRecognitionMode.INSTANCE.from(fondantWorkspace);
        String name = from != null ? from.name() : null;
        if (name == null) {
            name = "";
        }
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(name, null, 2, null);
    }

    private static final String FondantRecognitionSheet$lambda$127(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final boolean FondantRecognitionSheet$lambda$131(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void FondantRecognitionSheet$lambda$132(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    static final Unit FondantRecognitionSheet$lambda$134$lambda$133(WorkbenchState workbenchState) {
        workbenchState.setSheet(null);
        return Unit.INSTANCE;
    }

    static final Unit FondantRecognitionSheet$lambda$139(final WorkbenchState workbenchState, final MutableState mutableState, final MutableState mutableState2, final MutableFloatState mutableFloatState, final MutableState mutableState3, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C126@9224L341,126@9156L409:FondantSheets.kt#pfrg1e");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1857604179, i, -1, "com.example.xie.workbench.fondant.FondantRecognitionSheet.<anonymous> (FondantSheets.kt:126)");
            }
            Modifier testTag = TestTagKt.testTag(Modifier.INSTANCE, "fondant_apply_recognition");
            ComposerKt.sourceInformationMarkerStart(composer, 1548781666, "CC(remember):FondantSheets.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(workbenchState) | composer.changed(mutableState) | composer.changed(mutableState2) | composer.changed(mutableFloatState) | composer.changed(mutableState3);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                Function0 function0 = new Function0() { // from class: com.example.xie.workbench.fondant.FondantSheetsKt$$ExternalSyntheticLambda34
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FondantSheetsKt.FondantRecognitionSheet$lambda$139$lambda$138$lambda$137(WorkbenchState.this, mutableState, mutableState2, mutableFloatState, mutableState3);
                    }
                };
                composer.updateRememberedValue(function0);
                rememberedValue = function0;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.PrimaryButton("保存并更新", testTag, false, null, (Function0) rememberedValue, composer, 54, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit FondantRecognitionSheet$lambda$139$lambda$138$lambda$137(WorkbenchState workbenchState, final MutableState mutableState, final MutableState mutableState2, final MutableFloatState mutableFloatState, final MutableState mutableState3) {
        workbenchState.updateFondant(new Function1() { // from class: com.example.xie.workbench.fondant.FondantSheetsKt$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FondantSheetsKt.m243x485eebae(MutableState.this, mutableState2, mutableFloatState, mutableState3, (FondantWorkspace) obj);
            }
        });
        workbenchState.refreshFondant();
        workbenchState.setSheet(null);
        return Unit.INSTANCE;
    }

    /* renamed from: FondantRecognitionSheet$lambda$139$lambda$138$lambda$137$lambda$136 */
    static final FondantWorkspace m243x485eebae(MutableState mutableState, MutableState mutableState2, MutableFloatState mutableFloatState, MutableState mutableState3, FondantWorkspace it) {
        Object obj;
        FondantWorkspace applyTo;
        Intrinsics.checkNotNullParameter(it, "it");
        Iterator<E> it2 = FondantRecognitionMode.getEntries().iterator();
        while (true) {
            if (!it2.hasNext()) {
                obj = null;
                break;
            }
            obj = it2.next();
            if (Intrinsics.areEqual(((FondantRecognitionMode) obj).name(), FondantRecognitionSheet$lambda$127(mutableState))) {
                break;
            }
        }
        FondantRecognitionMode fondantRecognitionMode = (FondantRecognitionMode) obj;
        return FondantWorkspace.copy$default((fondantRecognitionMode == null || (applyTo = fondantRecognitionMode.applyTo(it)) == null) ? it : applyTo, null, null, false, 0, 0, false, null, null, 0.0f, 0.0f, false, ThresholdMethod.valueOf(FondantRecognitionSheet$lambda$119(mutableState2)), (int) FondantRecognitionSheet$lambda$123(mutableFloatState), 0, 0.0f, 0.0f, 0.0f, FondantRecognitionSheet$lambda$131(mutableState3), false, null, null, 0.0f, 0.0f, false, 0.0f, 33155071, null);
    }

    static final Unit FondantRecognitionSheet$lambda$157(final MutableState mutableState, final MutableState mutableState2, final MutableFloatState mutableFloatState, MutableState mutableState3, FondantWorkspace fondantWorkspace, ColumnScope SheetFrame, Composer composer, int i) {
        final MutableState mutableState4;
        Intrinsics.checkNotNullParameter(SheetFrame, "$this$SheetFrame");
        ComposerKt.sourceInformation(composer, "C134@9673L67,134@9578L162,135@9780L22,135@9749L360,139@10152L11,139@10118L45,140@10221L22,140@10172L603,149@10855L117,149@10784L188:FondantSheets.kt#pfrg1e");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(331550271, i, -1, "com.example.xie.workbench.fondant.FondantRecognitionSheet.<anonymous> (FondantSheets.kt:134)");
            }
            String label = ThresholdMethod.valueOf(FondantRecognitionSheet$lambda$119(mutableState)).getLabel();
            EnumEntries<ThresholdMethod> entries = ThresholdMethod.getEntries();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(entries, 10));
            Iterator<E> it = entries.iterator();
            while (it.hasNext()) {
                arrayList.add(((ThresholdMethod) it.next()).getLabel());
            }
            ArrayList arrayList2 = arrayList;
            ComposerKt.sourceInformationMarkerStart(composer, 792233954, "CC(remember):FondantSheets.kt#9igjgp");
            boolean changed = composer.changed(mutableState);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.example.xie.workbench.fondant.FondantSheetsKt$$ExternalSyntheticLambda45
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FondantSheetsKt.FondantRecognitionSheet$lambda$157$lambda$143$lambda$142(MutableState.this, (String) obj);
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.m8573ValuePickernXUVpJQ("阈值策略", label, arrayList2, null, false, null, false, false, null, 0, null, false, (Function1) rememberedValue, composer, 6, 0, 4088);
            Modifier noteDemoTarget = NoteDemoControlsKt.noteDemoTarget(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "翻糖阈值", composer, 54);
            Arrangement.HorizontalOrVertical m1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C0747Dp.m8149constructorimpl(14.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(m1317spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer, 6);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, noteDemoTarget);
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
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -44835384, "C136@9920L10,136@9869L73,137@9972L49,137@9955L144:FondantSheets.kt#pfrg1e");
            LocalizedUiKt.m8673UiTextIbK3jfQ("阈值 " + ((int) FondantRecognitionSheet$lambda$123(mutableFloatState)), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getTitleSmall(), false, composer, 0, 0, 196606);
            float FondantRecognitionSheet$lambda$123 = FondantRecognitionSheet$lambda$123(mutableFloatState);
            ClosedFloatingPointRange<Float> rangeTo = RangesKt.rangeTo(0.0f, 255.0f);
            Modifier testTag = TestTagKt.testTag(Modifier.INSTANCE, "fondant_threshold");
            ComposerKt.sourceInformationMarkerStart(composer, 1938219462, "CC(remember):FondantSheets.kt#9igjgp");
            boolean changed2 = composer.changed(mutableFloatState) | composer.changed(mutableState);
            Object rememberedValue2 = composer.rememberedValue();
            if (changed2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function1() { // from class: com.example.xie.workbench.fondant.FondantSheetsKt$$ExternalSyntheticLambda46
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FondantSheetsKt.m244xe28efb2f(MutableFloatState.this, mutableState, ((Float) obj).floatValue());
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            SliderKt.Slider(FondantRecognitionSheet$lambda$123, (Function1) rememberedValue2, testTag, false, rangeTo, 254, null, null, null, composer, 196992, 456);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            boolean FondantRecognitionSheet$lambda$131 = FondantRecognitionSheet$lambda$131(mutableState2);
            ComposerKt.sourceInformationMarkerStart(composer, 792249226, "CC(remember):FondantSheets.kt#9igjgp");
            boolean changed3 = composer.changed(mutableState2);
            Object rememberedValue3 = composer.rememberedValue();
            if (changed3 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function1() { // from class: com.example.xie.workbench.fondant.FondantSheetsKt$$ExternalSyntheticLambda47
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FondantSheetsKt.FondantRecognitionSheet$lambda$157$lambda$148$lambda$147(MutableState.this, ((Boolean) obj).booleanValue());
                    }
                };
                composer.updateRememberedValue(rememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.ToggleSetting("反色", null, FondantRecognitionSheet$lambda$131, false, false, false, (Function1) rememberedValue3, composer, 6, 58);
            Modifier noteDemoTarget2 = NoteDemoControlsKt.noteDemoTarget(SelectableGroupKt.selectableGroup(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null)), "识别模式", composer, 54);
            Arrangement.HorizontalOrVertical m1317spacedBy0680j_42 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C0747Dp.m8149constructorimpl(8.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(m1317spacedBy0680j_42, Alignment.INSTANCE.getStart(), composer, 6);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer, noteDemoTarget2);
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
            Updater.m4644setimpl(m4636constructorimpl2, columnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(m4636constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(m4636constructorimpl2, Integer.valueOf(hashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(m4636constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(m4636constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -1957275701, "C141@10337L10,141@10305L54:FondantSheets.kt#pfrg1e");
            LocalizedUiKt.m8673UiTextIbK3jfQ("识别模式", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getTitleSmall(), false, composer, 6, 0, 196606);
            if (FondantRecognitionMode.INSTANCE.from(fondantWorkspace) == null) {
                composer.startReplaceGroup(-1957173867);
                ComposerKt.sourceInformation(composer, "143@10524L9,143@10436L97");
                boolean z = FondantRecognitionSheet$lambda$127(mutableState3).length() == 0;
                ComposerKt.sourceInformationMarkerStart(composer, 2015078613, "CC(remember):FondantSheets.kt#9igjgp");
                mutableState4 = mutableState3;
                boolean changed4 = composer.changed(mutableState4);
                Object rememberedValue4 = composer.rememberedValue();
                if (changed4 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue4 = new Function0() { // from class: com.example.xie.workbench.fondant.FondantSheetsKt$$ExternalSyntheticLambda48
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FondantSheetsKt.m245x12382337(MutableState.this);
                        }
                    };
                    composer.updateRememberedValue(rememberedValue4);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                FondantRecognitionModeOption("原有设置", "保留已保存的识别效果", z, "fondant_mode_existing", (Function0) rememberedValue4, composer, 3126);
            } else {
                mutableState4 = mutableState3;
                composer.startReplaceGroup(-1967513514);
            }
            composer.endReplaceGroup();
            composer.startReplaceGroup(2015080922);
            ComposerKt.sourceInformation(composer, "*146@10733L18,146@10624L127");
            for (final FondantRecognitionMode fondantRecognitionMode : FondantRecognitionMode.getEntries()) {
                String label2 = fondantRecognitionMode.getLabel();
                String description = fondantRecognitionMode.getDescription();
                boolean areEqual = Intrinsics.areEqual(FondantRecognitionSheet$lambda$127(mutableState4), fondantRecognitionMode.name());
                String str = "fondant_mode_" + fondantRecognitionMode.name();
                ComposerKt.sourceInformationMarkerStart(composer, 770462703, "CC(remember):FondantSheets.kt#9igjgp");
                boolean changed5 = composer.changed(mutableState4) | composer.changed(fondantRecognitionMode.ordinal());
                Object rememberedValue5 = composer.rememberedValue();
                if (changed5 || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue5 = new Function0() { // from class: com.example.xie.workbench.fondant.FondantSheetsKt$$ExternalSyntheticLambda49
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FondantSheetsKt.m246xbaed2868(FondantRecognitionMode.this, mutableState4);
                        }
                    };
                    composer.updateRememberedValue(rememberedValue5);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                FondantRecognitionModeOption(label2, description, areEqual, str, (Function0) rememberedValue5, composer, 0);
            }
            composer.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            Modifier testTag2 = TestTagKt.testTag(Modifier.INSTANCE, "fondant_reset_recognition");
            ComposerKt.sourceInformationMarkerStart(composer, 792271828, "CC(remember):FondantSheets.kt#9igjgp");
            boolean changed6 = composer.changed(mutableState) | composer.changed(mutableFloatState) | composer.changed(mutableState4) | composer.changed(mutableState2);
            Object rememberedValue6 = composer.rememberedValue();
            if (changed6 || rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                rememberedValue6 = new Function0() { // from class: com.example.xie.workbench.fondant.FondantSheetsKt$$ExternalSyntheticLambda50
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FondantSheetsKt.FondantRecognitionSheet$lambda$157$lambda$156$lambda$155(MutableState.this, mutableFloatState, mutableState4, mutableState2);
                    }
                };
                composer.updateRememberedValue(rememberedValue6);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.SecondaryButton("恢复自动默认", testTag2, false, false, (Function0) rememberedValue6, composer, 54, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit FondantRecognitionSheet$lambda$157$lambda$143$lambda$142(MutableState mutableState, String label) {
        Intrinsics.checkNotNullParameter(label, "label");
        for (ThresholdMethod thresholdMethod : ThresholdMethod.getEntries()) {
            if (Intrinsics.areEqual(thresholdMethod.getLabel(), label)) {
                mutableState.setValue(thresholdMethod.name());
                return Unit.INSTANCE;
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    /* renamed from: FondantRecognitionSheet$lambda$157$lambda$146$lambda$145$lambda$144 */
    static final Unit m244xe28efb2f(MutableFloatState mutableFloatState, MutableState mutableState, float f) {
        mutableFloatState.setFloatValue(f);
        mutableState.setValue("MANUAL");
        return Unit.INSTANCE;
    }

    static final Unit FondantRecognitionSheet$lambda$157$lambda$148$lambda$147(MutableState mutableState, boolean z) {
        FondantRecognitionSheet$lambda$132(mutableState, z);
        return Unit.INSTANCE;
    }

    /* renamed from: FondantRecognitionSheet$lambda$157$lambda$154$lambda$150$lambda$149 */
    static final Unit m245x12382337(MutableState mutableState) {
        mutableState.setValue("");
        return Unit.INSTANCE;
    }

    /* renamed from: FondantRecognitionSheet$lambda$157$lambda$154$lambda$153$lambda$152$lambda$151 */
    static final Unit m246xbaed2868(FondantRecognitionMode fondantRecognitionMode, MutableState mutableState) {
        mutableState.setValue(fondantRecognitionMode.name());
        return Unit.INSTANCE;
    }

    static final Unit FondantRecognitionSheet$lambda$157$lambda$156$lambda$155(MutableState mutableState, MutableFloatState mutableFloatState, MutableState mutableState2, MutableState mutableState3) {
        mutableState.setValue("AUTO");
        mutableFloatState.setFloatValue(160.0f);
        mutableState2.setValue("STANDARD");
        FondantRecognitionSheet$lambda$132(mutableState3, false);
        return Unit.INSTANCE;
    }

    private static final void FondantRecognitionModeOption(final String str, final String str2, final boolean z, final String str3, final Function0<Unit> function0, Composer composer, final int i) {
        int i2;
        String str4;
        Function0<Unit> function02;
        Composer composer2;
        Composer startRestartGroup = composer.startRestartGroup(-1844045420);
        ComposerKt.sourceInformation(startRestartGroup, "C(FondantRecognitionModeOption)N(label,description,selected,tag,onSelect)156@11120L604:FondantSheets.kt#pfrg1e");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            str4 = str2;
            i2 |= startRestartGroup.changed(str4) ? 32 : 16;
        } else {
            str4 = str2;
        }
        if ((i & KyberEngine.KyberPolyBytes) == 0) {
            i2 |= startRestartGroup.changed(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= startRestartGroup.changed(str3) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            function02 = function0;
            i2 |= startRestartGroup.changedInstance(function02) ? 16384 : 8192;
        } else {
            function02 = function0;
        }
        if (!startRestartGroup.shouldExecute((i2 & 9363) != 9362, i2 & 1)) {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1844045420, i2, -1, "com.example.xie.workbench.fondant.FondantRecognitionModeOption (FondantSheets.kt:155)");
            }
            Modifier m1449paddingVpY3zN4$default = PaddingKt.m1449paddingVpY3zN4$default(SelectableKt.m1722selectableoSLSa3U$default(TestTagKt.testTag(SizeKt.m1481heightInVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), C0747Dp.m8149constructorimpl(64.0f), 0.0f, 2, null), str3), z, false, Role.m7361boximpl(Role.INSTANCE.m7373getRadioButtono7Vup1c()), null, function02, 10, null), 0.0f, C0747Dp.m8149constructorimpl(8.0f), 1, null);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical m1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C0747Dp.m8149constructorimpl(12.0f));
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(m1317spacedBy0680j_4, centerVertically, startRestartGroup, 54);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, m1449paddingVpY3zN4$default);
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
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 703234833, "C159@11396L43,160@11448L270:FondantSheets.kt#pfrg1e");
            RadioButtonKt.RadioButton(z, null, null, false, null, null, startRestartGroup, ((i2 >> 6) & 14) | 48, 60);
            Modifier weight$default = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
            Arrangement.HorizontalOrVertical m1317spacedBy0680j_42 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C0747Dp.m8149constructorimpl(2.0f));
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(m1317spacedBy0680j_42, Alignment.INSTANCE.getStart(), startRestartGroup, 6);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap2 = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(startRestartGroup, weight$default);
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
            Updater.m4644setimpl(m4636constructorimpl2, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(m4636constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(m4636constructorimpl2, Integer.valueOf(hashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(m4636constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(m4636constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1642200611, "C161@11567L10,161@11536L52,162@11638L10,162@11679L11,162@11601L107:FondantSheets.kt#pfrg1e");
            composer2 = startRestartGroup;
            LocalizedUiKt.m8673UiTextIbK3jfQ(str, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(startRestartGroup, MaterialTheme.$stable).getBodyLarge(), false, composer2, i2 & 14, 0, 196606);
            LocalizedUiKt.m8673UiTextIbK3jfQ(str4, null, MaterialTheme.INSTANCE.getColorScheme(composer2, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodySmall(), false, composer2, (i2 >> 3) & 14, 0, 196602);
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
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.fondant.FondantSheetsKt$$ExternalSyntheticLambda53
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FondantSheetsKt.FondantRecognitionModeOption$lambda$161(str, str2, z, str3, function0, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final DisposableEffectResult FondantTextSheet$lambda$80$lambda$79(final MutableState mutableState, DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        return new DisposableEffectResult() { // from class: com.example.xie.workbench.fondant.FondantSheetsKt$FondantTextSheet$lambda$80$lambda$79$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
                Bitmap FondantTextSheet$lambda$67;
                FondantTextSheet$lambda$67 = FondantSheetsKt.FondantTextSheet$lambda$67(MutableState.this);
                if (FondantTextSheet$lambda$67 != null) {
                    FondantTextSheet$lambda$67.recycle();
                }
            }
        };
    }
}
