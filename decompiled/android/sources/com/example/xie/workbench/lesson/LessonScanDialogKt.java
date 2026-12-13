package com.example.xie.workbench.lesson;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.ImageKt;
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
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.p000ui.Alignment;
import androidx.compose.p000ui.ComposedModifierKt;
import androidx.compose.p000ui.Modifier;
import androidx.compose.p000ui.geometry.Offset;
import androidx.compose.p000ui.geometry.Rect;
import androidx.compose.p000ui.graphics.AndroidImageBitmap_androidKt;
import androidx.compose.p000ui.graphics.AndroidPath_androidKt;
import androidx.compose.p000ui.graphics.Color;
import androidx.compose.p000ui.graphics.ImageBitmap;
import androidx.compose.p000ui.graphics.Path;
import androidx.compose.p000ui.graphics.PathFillType;
import androidx.compose.p000ui.graphics.drawscope.DrawScope;
import androidx.compose.p000ui.graphics.drawscope.Stroke;
import androidx.compose.p000ui.input.pointer.PointerInputEventHandler;
import androidx.compose.p000ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.p000ui.layout.ContentScale;
import androidx.compose.p000ui.layout.MeasurePolicy;
import androidx.compose.p000ui.node.ComposeUiNode;
import androidx.compose.p000ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p000ui.platform.TestTagKt;
import androidx.compose.p000ui.unit.C1364Dp;
import androidx.compose.p000ui.window.AndroidDialog_androidKt;
import androidx.compose.p000ui.window.DialogProperties;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import com.example.xie.p003ui.theme.CloudColors;
import com.example.xie.workbench.ComponentsKt;
import com.example.xie.workbench.localization.LocalizedUiKt;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.asn1.cmc.BodyPartID;
import org.bouncycastle.pqc.crypto.crystals.kyber.KyberEngine;
import org.opencv.videoio.Videoio;

/* JADX INFO: compiled from: LessonScanDialog.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000^\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\u001ao\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00010\r2\u0018\u0010\u000f\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\u0010H\u0001¢\u0006\u0002\u0010\u0011\u001a1\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00052\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u0017H\u0003¢\u0006\u0002\u0010\u0018\u001a \u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002\u001a\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e*\u00020\u001a2\u0006\u0010 \u001a\u00020\u0005H\u0002¨\u0006!²\u0006\f\u0010\u0015\u001a\u0004\u0018\u00010\u0005X\u008a\u008e\u0002²\u0006\n\u0010\"\u001a\u00020\u0007X\u008a\u008e\u0002²\u0006\n\u0010#\u001a\u00020\u000bX\u008a\u008e\u0002²\u0006\f\u0010$\u001a\u0004\u0018\u00010\u0014X\u008a\u008e\u0002²\u0006\n\u0010%\u001a\u00020\u000bX\u008a\u008e\u0002²\u0006\f\u0010&\u001a\u0004\u0018\u00010\u0014X\u008a\u008e\u0002²\u0006\n\u0010'\u001a\u00020\u000bX\u008a\u008e\u0002²\u0006\n\u0010(\u001a\u00020\u0005X\u008a\u0084\u0002²\u0006\u0016\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u0017X\u008a\u0084\u0002"}, m444d2 = {"LessonScanDialog", "", "source", "Landroid/net/Uri;", "accepted", "", "initialRotation", "", "cameraStatus", "", "canRetake", "", "onClose", "Lkotlin/Function0;", "onRetake", "onUse", "Lkotlin/Function2;", "(Landroid/net/Uri;[FILjava/lang/String;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "PaperCropView", "photo", "Landroid/graphics/Bitmap;", "corners", "onChange", "Lkotlin/Function1;", "(Landroid/graphics/Bitmap;[FLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "fittedPhoto", "Landroidx/compose/ui/geometry/Rect;", "width", "", "height", "", "Landroidx/compose/ui/geometry/Offset;", "values", "app", "rotation", "adjusting", "original", "loadError", "finished", "renderError", "latestCorners", "updateCorners"}, m445k = 2, m446mv = {2, 2, 0}, m448xi = 48)
public final class LessonScanDialogKt {
    static final Unit LessonScanDialog$lambda$45(Uri uri, float[] fArr, int i, String str, boolean z, Function0 function0, Function0 function1, Function2 function2, int i2, Composer composer, int i3) {
        LessonScanDialog(uri, fArr, i, str, z, function0, function1, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    static final Unit PaperCropView$lambda$57(Bitmap bitmap, float[] fArr, Function1 function1, int i, Composer composer, int i2) {
        PaperCropView(bitmap, fArr, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void LessonScanDialog(Uri source, final float[] fArr, final int i, final String str, final boolean z, final Function0<Unit> onClose, final Function0<Unit> onRetake, final Function2<? super float[], ? super Integer, Unit> onUse, Composer composer, final int i2) {
        int i3;
        Uri uri;
        Composer composer2;
        boolean z2;
        Object objMutableStateOf$default;
        MutableState mutableState;
        MutableState mutableState2;
        MutableState mutableState3;
        MutableIntState mutableIntState;
        boolean z3;
        final MutableState mutableState4;
        LessonScanDialogKt$LessonScanDialog$1$1 lessonScanDialogKt$LessonScanDialog$1$1;
        float[] fArr2;
        MutableState mutableState5;
        MutableState mutableState6;
        MutableState mutableState7;
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(onClose, "onClose");
        Intrinsics.checkNotNullParameter(onRetake, "onRetake");
        Intrinsics.checkNotNullParameter(onUse, "onUse");
        Composer composerStartRestartGroup = composer.startRestartGroup(1351943649);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(LessonScanDialog)N(source,accepted,initialRotation,cameraStatus,canRetake,onClose,onRetake,onUse)54@2098L7,55@2142L28,55@2125L45,56@2208L38,56@2191L55,57@2285L25,57@2268L42,58@2331L52,59@2405L44,60@2487L699,60@2454L732,78@3255L66,79@3345L58,80@3447L298,80@3408L337,86@3849L3163,86@3750L3262:LessonScanDialog.kt#l1jo0e");
        if ((i2 & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(source) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(fArr) ? 32 : 16;
        }
        if ((i2 & KyberEngine.KyberPolyBytes) == 0) {
            i3 |= composerStartRestartGroup.changed(i) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= composerStartRestartGroup.changed(str) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= composerStartRestartGroup.changed(z) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onClose) ? 131072 : 65536;
        }
        if ((1572864 & i2) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onRetake) ? 1048576 : 524288;
        }
        if ((12582912 & i2) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onUse) ? 8388608 : 4194304;
        }
        if (!composerStartRestartGroup.shouldExecute((4793491 & i3) != 4793490, i3 & 1)) {
            uri = source;
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1351943649, i3, -1, "com.example.xie.workbench.lesson.LessonScanDialog (LessonScanDialog.kt:53)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Context context = (Context) objConsume;
            Object[] objArr = new Object[0];
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2137733949, "CC(remember):LessonScanDialog.kt#9igjgp");
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(fArr);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.example.xie.workbench.lesson.LessonScanDialogKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(fArr, null, 2, null);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            MutableState mutableState8 = (MutableState) RememberSaveableKt.rememberSaveable(objArr, (Function0) objRememberedValue, composerStartRestartGroup, 0);
            Object[] objArr2 = new Object[0];
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2137736071, "CC(remember):LessonScanDialog.kt#9igjgp");
            int i4 = i3;
            boolean z4 = (i3 & 896) == 256;
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (z4 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.example.xie.workbench.lesson.LessonScanDialogKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SnapshotIntStateKt.mutableIntStateOf(i);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            MutableIntState mutableIntState2 = (MutableIntState) RememberSaveableKt.rememberSaveable(objArr2, (Function0) objRememberedValue2, composerStartRestartGroup, 0);
            Object[] objArr3 = new Object[0];
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2137738522, "CC(remember):LessonScanDialog.kt#9igjgp");
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function0() { // from class: com.example.xie.workbench.lesson.LessonScanDialogKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            MutableState mutableState9 = (MutableState) RememberSaveableKt.rememberSaveable(objArr3, (Function0) objRememberedValue3, composerStartRestartGroup, 48);
            int iLessonScanDialog$lambda$6 = LessonScanDialog$lambda$6(mutableIntState2);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2137740021, "CC(remember):LessonScanDialog.kt#9igjgp");
            boolean zChanged = composerStartRestartGroup.changed(iLessonScanDialog$lambda$6);
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            MutableState mutableState10 = (MutableState) objRememberedValue4;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            int iLessonScanDialog$lambda$7 = LessonScanDialog$lambda$6(mutableIntState2);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2137742381, "CC(remember):LessonScanDialog.kt#9igjgp");
            boolean zChanged2 = composerStartRestartGroup.changed(iLessonScanDialog$lambda$7);
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (zChanged2 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                z2 = false;
                objMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objMutableStateOf$default);
            } else {
                objMutableStateOf$default = objRememberedValue5;
                z2 = false;
            }
            MutableState mutableState11 = (MutableState) objMutableStateOf$default;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Integer numValueOf = Integer.valueOf(LessonScanDialog$lambda$6(mutableIntState2));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2137745660, "CC(remember):LessonScanDialog.kt#9igjgp");
            boolean zChanged3 = composerStartRestartGroup.changed(mutableState8) | composerStartRestartGroup.changedInstance(context) | composerStartRestartGroup.changedInstance(source) | composerStartRestartGroup.changed(mutableIntState2) | composerStartRestartGroup.changed(mutableState9) | composerStartRestartGroup.changed(mutableState10) | composerStartRestartGroup.changed(mutableState11);
            Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (zChanged3 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                mutableState = mutableState10;
                mutableState2 = mutableState9;
                LessonScanDialogKt$LessonScanDialog$1$1 lessonScanDialogKt$LessonScanDialog$1$2 = new LessonScanDialogKt$LessonScanDialog$1$1(mutableState8, context, source, mutableIntState2, mutableState2, mutableState, mutableState11, null);
                mutableState3 = mutableState8;
                mutableIntState = mutableIntState2;
                z3 = z2;
                mutableState4 = mutableState11;
                uri = source;
                lessonScanDialogKt$LessonScanDialog$1$1 = lessonScanDialogKt$LessonScanDialog$1$2;
                composerStartRestartGroup.updateRememberedValue(lessonScanDialogKt$LessonScanDialog$1$1);
            } else {
                mutableState4 = mutableState11;
                mutableState = mutableState10;
                mutableState2 = mutableState9;
                mutableIntState = mutableIntState2;
                z3 = z2;
                uri = source;
                lessonScanDialogKt$LessonScanDialog$1$1 = objRememberedValue6;
                mutableState3 = mutableState8;
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            EffectsKt.LaunchedEffect(uri, numValueOf, (Function2) lessonScanDialogKt$LessonScanDialog$1$1, composerStartRestartGroup, i4 & 14);
            final Bitmap bitmapLessonScanDialog$lambda$13 = LessonScanDialog$lambda$13(mutableState);
            float[] fArrLessonScanDialog$lambda$2 = LessonScanDialog$lambda$2(mutableState3);
            boolean zLessonScanDialog$lambda$10 = LessonScanDialog$lambda$10(mutableState2);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2137769603, r5);
            boolean zChanged4 = composerStartRestartGroup.changed(zLessonScanDialog$lambda$10) | composerStartRestartGroup.changed(bitmapLessonScanDialog$lambda$13) | composerStartRestartGroup.changed(fArrLessonScanDialog$lambda$2);
            Object objRememberedValue7 = composerStartRestartGroup.rememberedValue();
            if (zChanged4 || objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                MutableState mutableStateMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default);
                objRememberedValue7 = mutableStateMutableStateOf$default;
            }
            MutableState mutableState12 = (MutableState) objRememberedValue7;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            boolean zLessonScanDialog$lambda$11 = LessonScanDialog$lambda$10(mutableState2);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2137772475, r5);
            boolean zChanged5 = composerStartRestartGroup.changed(zLessonScanDialog$lambda$11) | composerStartRestartGroup.changed(bitmapLessonScanDialog$lambda$13) | composerStartRestartGroup.changed(fArrLessonScanDialog$lambda$2);
            Object objRememberedValue8 = composerStartRestartGroup.rememberedValue();
            if (zChanged5 || objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue8 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(z3), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
            }
            MutableState mutableState13 = (MutableState) objRememberedValue8;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Boolean boolValueOf = Boolean.valueOf(LessonScanDialog$lambda$10(mutableState2));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2137775979, "CC(remember):LessonScanDialog.kt#9igjgp");
            boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(bitmapLessonScanDialog$lambda$13) | composerStartRestartGroup.changedInstance(fArrLessonScanDialog$lambda$2) | composerStartRestartGroup.changed(mutableState2) | composerStartRestartGroup.changed(mutableState12) | composerStartRestartGroup.changed(mutableState13);
            LessonScanDialogKt$LessonScanDialog$2$1 lessonScanDialogKt$LessonScanDialog$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance2 || lessonScanDialogKt$LessonScanDialog$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                fArr2 = fArrLessonScanDialog$lambda$2;
                mutableState5 = mutableState2;
                mutableState6 = mutableState12;
                mutableState7 = mutableState13;
                lessonScanDialogKt$LessonScanDialog$2$1RememberedValue = new LessonScanDialogKt$LessonScanDialog$2$1(bitmapLessonScanDialog$lambda$13, fArr2, mutableState5, mutableState6, mutableState7, null);
                composerStartRestartGroup.updateRememberedValue(lessonScanDialogKt$LessonScanDialog$2$1RememberedValue);
            } else {
                fArr2 = fArrLessonScanDialog$lambda$2;
                mutableState5 = mutableState2;
                mutableState6 = mutableState12;
                mutableState7 = mutableState13;
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            EffectsKt.LaunchedEffect(bitmapLessonScanDialog$lambda$13, fArr2, boolValueOf, (Function2) lessonScanDialogKt$LessonScanDialog$2$1RememberedValue, composerStartRestartGroup, 0);
            composer2 = composerStartRestartGroup;
            final MutableState mutableState14 = mutableState3;
            final MutableIntState mutableIntState3 = mutableIntState;
            final float[] fArr3 = fArr2;
            final MutableState mutableState15 = mutableState5;
            final MutableState mutableState16 = mutableState6;
            final MutableState mutableState17 = mutableState7;
            AndroidDialog_androidKt.Dialog(onClose, new DialogProperties(false, false, false, 3, (DefaultConstructorMarker) null), ComposableLambdaKt.rememberComposableLambda(-152437320, true, new Function2() { // from class: com.example.xie.workbench.lesson.LessonScanDialogKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return LessonScanDialogKt.LessonScanDialog$lambda$44(onClose, bitmapLessonScanDialog$lambda$13, fArr3, mutableState14, mutableIntState3, mutableState15, mutableState4, mutableState17, mutableState16, str, z, onRetake, onUse, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer2, 54), composer2, ((i4 >> 15) & 14) | Videoio.CAP_PROP_XI_DECIMATION_VERTICAL, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Uri uri2 = uri;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.lesson.LessonScanDialogKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return LessonScanDialogKt.LessonScanDialog$lambda$45(uri2, fArr, i, str, z, onClose, onRetake, onUse, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float[] LessonScanDialog$lambda$2(MutableState<float[]> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int LessonScanDialog$lambda$6(MutableIntState mutableIntState) {
        return mutableIntState.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean LessonScanDialog$lambda$10(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void LessonScanDialog$lambda$11(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final Bitmap LessonScanDialog$lambda$13(MutableState<Bitmap> mutableState) {
        return mutableState.getValue();
    }

    private static final boolean LessonScanDialog$lambda$16(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void LessonScanDialog$lambda$17(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final Bitmap LessonScanDialog$lambda$20(MutableState<Bitmap> mutableState) {
        return mutableState.getValue();
    }

    private static final boolean LessonScanDialog$lambda$23(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void LessonScanDialog$lambda$24(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    static final Unit LessonScanDialog$lambda$44(final Function0 function0, final Bitmap bitmap, final float[] fArr, final MutableState mutableState, final MutableIntState mutableIntState, final MutableState mutableState2, final MutableState mutableState3, final MutableState mutableState4, final MutableState mutableState5, final String str, final boolean z, final Function0 function1, final Function2 function2, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C87@3921L3085,87@3859L3147:LessonScanDialog.kt#l1jo0e");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-152437320, i, -1, "com.example.xie.workbench.lesson.LessonScanDialog.<anonymous> (LessonScanDialog.kt:87)");
            }
            SurfaceKt.m3198SurfaceT9BRK9s(TestTagKt.testTag(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), "lesson_scan_dialog"), null, 0L, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-102186349, true, new Function2() { // from class: com.example.xie.workbench.lesson.LessonScanDialogKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return LessonScanDialogKt.LessonScanDialog$lambda$44$lambda$43(function0, bitmap, fArr, mutableState, mutableIntState, mutableState2, mutableState3, mutableState4, mutableState5, str, z, function1, function2, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), composer, 12582918, 126);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0692  */
    /* JADX WARN: Code duplicated, block: B:106:0x06ba  */
    /* JADX WARN: Code duplicated, block: B:107:0x06c4  */
    /* JADX WARN: Code duplicated, block: B:111:0x079e  */
    /* JADX WARN: Code duplicated, block: B:114:0x07aa  */
    /* JADX WARN: Code duplicated, block: B:115:0x07ae  */
    /* JADX WARN: Code duplicated, block: B:118:0x081e  */
    /* JADX WARN: Code duplicated, block: B:119:0x0822  */
    /* JADX WARN: Code duplicated, block: B:133:0x087a  */
    /* JADX WARN: Code duplicated, block: B:136:0x08c8  */
    /* JADX WARN: Code duplicated, block: B:56:0x0370  */
    /* JADX WARN: Code duplicated, block: B:57:0x03ed  */
    /* JADX WARN: Code duplicated, block: B:67:0x043b  */
    /* JADX WARN: Code duplicated, block: B:69:0x0441  */
    /* JADX WARN: Code duplicated, block: B:71:0x045c  */
    /* JADX WARN: Code duplicated, block: B:73:0x0464  */
    /* JADX WARN: Code duplicated, block: B:75:0x04a1  */
    /* JADX WARN: Code duplicated, block: B:78:0x0539  */
    /* JADX WARN: Code duplicated, block: B:81:0x0545  */
    /* JADX WARN: Code duplicated, block: B:82:0x0549  */
    /* JADX WARN: Code duplicated, block: B:85:0x059d  */
    /* JADX WARN: Code duplicated, block: B:87:0x05aa  */
    /* JADX WARN: Code duplicated, block: B:88:0x05b1  */
    /* JADX WARN: Code duplicated, block: B:93:0x062a  */
    /* JADX WARN: Code duplicated, block: B:95:0x065f  */
    /* JADX WARN: Code duplicated, block: B:97:0x0675  */
    /* JADX WARN: Code duplicated, block: B:98:0x0677  */
    static final Unit LessonScanDialog$lambda$44$lambda$43(Function0 function0, Bitmap bitmap, final float[] fArr, final MutableState mutableState, final MutableIntState mutableIntState, final MutableState mutableState2, MutableState mutableState3, MutableState mutableState4, MutableState mutableState5, String str, boolean z, Function0 function1, final Function2 function2, Composer composer, int i) {
        String str2;
        String str3;
        Bitmap bitmapLessonScanDialog$lambda$20;
        String str4;
        String str5;
        String str6;
        int i2;
        String str7;
        boolean zChanged;
        Object objRememberedValue;
        Function0<ComposeUiNode> constructor;
        String str8;
        RowScopeInstance rowScopeInstance;
        String str9;
        String str10;
        String str11;
        boolean z2;
        boolean zChanged2;
        Object objRememberedValue2;
        Composer composer2;
        Function0<ComposeUiNode> constructor2;
        String str12;
        boolean zChanged3;
        Object objRememberedValue3;
        String str13;
        boolean zChanged4;
        Object objRememberedValue4;
        ComposerKt.sourceInformation(composer, "C88@3935L3061:LessonScanDialog.kt#l1jo0e");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-102186349, i, -1, "com.example.xie.workbench.lesson.LessonScanDialog.<anonymous>.<anonymous> (LessonScanDialog.kt:88)");
            }
            Modifier modifierM1449paddingVpY3zN4$default = PaddingKt.m1449paddingVpY3zN4$default(WindowInsetsPadding_androidKt.systemBarsPadding(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null)), C1364Dp.m8149constructorimpl(16.0f), 0.0f, 2, null);
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierM1449paddingVpY3zN4$default);
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor3);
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
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -753044608, "C89@4032L611,98@4660L1016,115@5693L665,124@6375L607:LessonScanDialog.kt#l1jo0e");
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer, 48);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, modifierFillMaxWidth$default);
            Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor4);
            } else {
                composer.useNode();
            }
            Composer composerM4636constructorimpl2 = Updater.m4636constructorimpl(composer);
            Updater.m4644setimpl(composerM4636constructorimpl2, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(composerM4636constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(composerM4636constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(composerM4636constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(composerM4636constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 2053646076, "C90@4131L79,92@4338L10,91@4231L129,93@4443L166,93@4381L244:LessonScanDialog.kt#l1jo0e");
            IconButtonKt.IconButton(function0, null, false, null, null, null, ComposableSingletons$LessonScanDialogKt.INSTANCE.getLambda$2051810075$app(), composer, 1572864, 62);
            LocalizedUiKt.m8673UiTextIbK3jfQ(LessonScanDialog$lambda$10(mutableState2) ? "调整四角" : "扫描预览", RowScope.weight$default(rowScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getTitleLarge(), false, composer, 0, 0, 196604);
            boolean z3 = (bitmap == null || fArr == null) ? false : true;
            ComposerKt.sourceInformationMarkerStart(composer, -487933025, "CC(remember):LessonScanDialog.kt#9igjgp");
            boolean zChanged5 = composer.changed(mutableState) | composer.changedInstance(fArr) | composer.changed(mutableIntState);
            Object objRememberedValue5 = composer.rememberedValue();
            if (zChanged5 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = new Function0() { // from class: com.example.xie.workbench.lesson.LessonScanDialogKt$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LessonScanDialogKt.m292xb6c82ff(fArr, mutableState, mutableIntState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue5);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonKt.TextButton((Function0) objRememberedValue5, null, z3, null, null, null, null, null, null, ComposableSingletons$LessonScanDialogKt.INSTANCE.getLambda$1085882972$app(), composer, 805306368, 506);
            Composer composer3 = composer;
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            Modifier modifierM893backgroundbw27NRU$default = BackgroundKt.m893backgroundbw27NRU$default(SizeKt.fillMaxWidth$default(ColumnScope.weight$default(columnScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, 1, null), Color.m5365copywmQWz5c$default(CloudColors.INSTANCE.m8557getInk0d7_KjU(), 0.055f, 0.0f, 0.0f, 0.0f, 14, null), null, 2, null);
            Alignment center = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
            ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
            CompositionLocalMap currentCompositionLocalMap3 = composer3.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer3, modifierM893backgroundbw27NRU$default);
            Function0<ComposeUiNode> constructor5 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer3.startReusableNode();
            if (composer3.getInserting()) {
                composer3.createNode(constructor5);
            } else {
                composer3.useNode();
            }
            Composer composerM4636constructorimpl3 = Updater.m4636constructorimpl(composer3);
            Updater.m4644setimpl(composerM4636constructorimpl3, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(composerM4636constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(composerM4636constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(composerM4636constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(composerM4636constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer3, 930681891, "C:LessonScanDialog.kt#l1jo0e");
            if (LessonScanDialog$lambda$16(mutableState3)) {
                str3 = "无法读取照片，请重拍";
            } else {
                if (LessonScanDialog$lambda$23(mutableState4)) {
                    str3 = "无法生成扫描，请调整四角";
                } else {
                    str2 = null;
                }
                bitmapLessonScanDialog$lambda$20 = LessonScanDialog$lambda$20(mutableState5);
                if (str2 != null) {
                    composer3.startReplaceGroup(-385611384);
                    ComposerKt.sourceInformation(composer3, "107@5169L10,107@5110L81");
                    str4 = "C:LessonScanDialog.kt#l1jo0e";
                    str6 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                    str5 = "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh";
                    i2 = 0;
                    LocalizedUiKt.m8673UiTextIbK3jfQ(str2, PaddingKt.m1447padding3ABfNKs(Modifier.INSTANCE, C1364Dp.m8149constructorimpl(16.0f)), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer3, MaterialTheme.$stable).getBodyMedium(), false, composer, 48, 0, 196604);
                    composer3 = composer;
                    composer3.endReplaceGroup();
                    str7 = "CC(remember):LessonScanDialog.kt#9igjgp";
                } else {
                    str4 = "C:LessonScanDialog.kt#l1jo0e";
                    str5 = "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh";
                    str6 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                    i2 = 0;
                    if (!LessonScanDialog$lambda$10(mutableState2) && bitmap != null && fArr != null) {
                        composer3.startReplaceGroup(-385605662);
                        ComposerKt.sourceInformation(composer3, "109@5317L16,109@5290L43");
                        ComposerKt.sourceInformationMarkerStart(composer3, -385604825, "CC(remember):LessonScanDialog.kt#9igjgp");
                        boolean zChanged6 = composer3.changed(mutableState);
                        Object objRememberedValue6 = composer3.rememberedValue();
                        if (zChanged6 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue6 = new Function1() { // from class: com.example.xie.workbench.lesson.LessonScanDialogKt$$ExternalSyntheticLambda12
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return LessonScanDialogKt.m293x3bcd3eb3(mutableState, (float[]) obj);
                                }
                            };
                            composer3.updateRememberedValue(objRememberedValue6);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        PaperCropView(bitmap, fArr, (Function1) objRememberedValue6, composer3, 0);
                        composer3.endReplaceGroup();
                        str7 = "CC(remember):LessonScanDialog.kt#9igjgp";
                    } else if (bitmapLessonScanDialog$lambda$20 != null) {
                        composer3.startReplaceGroup(-385602742);
                        ComposerKt.sourceInformation(composer3, "110@5383L45,110@5377L179");
                        ComposerKt.sourceInformationMarkerStart(composer3, -385602684, "CC(remember):LessonScanDialog.kt#9igjgp");
                        zChanged = composer3.changed(bitmapLessonScanDialog$lambda$20);
                        objRememberedValue = composer3.rememberedValue();
                        if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = AndroidImageBitmap_androidKt.asImageBitmap(bitmapLessonScanDialog$lambda$20);
                            composer3.updateRememberedValue(objRememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        str7 = "CC(remember):LessonScanDialog.kt#9igjgp";
                        ImageKt.m950Image5hnEew((ImageBitmap) objRememberedValue, "整页扫描预览", TestTagKt.testTag(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), "lesson_scan_enhanced"), null, ContentScale.INSTANCE.getFit(), 0.0f, null, 0, composer3, 25008, 232);
                        composer3.endReplaceGroup();
                    } else {
                        str7 = "CC(remember):LessonScanDialog.kt#9igjgp";
                        composer3.startReplaceGroup(-385596090);
                        ComposerKt.sourceInformation(composer3, "112@5589L47");
                        ProgressIndicatorKt.m2996CircularProgressIndicator4lLiAd8(SizeKt.m1493size3ABfNKs(Modifier.INSTANCE, C1364Dp.m8149constructorimpl(28.0f)), 0L, 0.0f, 0L, 0, 0.0f, composer3, 6, 62);
                        composer3.endReplaceGroup();
                    }
                }
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                Modifier modifierM1481heightInVpY3zN4$default = SizeKt.m1481heightInVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), C1364Dp.m8149constructorimpl(48.0f), 0.0f, 2, null);
                Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart(composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically2, composer3, 48);
                ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, str5);
                int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, i2));
                CompositionLocalMap currentCompositionLocalMap4 = composer3.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composer3, modifierM1481heightInVpY3zN4$default);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                str8 = str6;
                ComposerKt.sourceInformationMarkerStart(composer3, -553112988, str8);
                if (!(composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer3.startReusableNode();
                if (composer3.getInserting()) {
                    composer3.createNode(constructor);
                } else {
                    composer3.useNode();
                }
                Composer composerM4636constructorimpl4 = Updater.m4636constructorimpl(composer3);
                Updater.m4644setimpl(composerM4636constructorimpl4, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4644setimpl(composerM4636constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4640initimpl(composerM4636constructorimpl4, Integer.valueOf(iHashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4642reconcileimpl(composerM4636constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4644setimpl(composerM4636constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                rowScopeInstance = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer3, 1448191315, str4);
                if (LessonScanDialog$lambda$10(mutableState2)) {
                    composer3.startReplaceGroup(1448197700);
                    ComposerKt.sourceInformation(composer3, "117@5932L10,117@5855L99,118@6000L41,118@5979L80");
                    if (str == null) {
                        str13 = "拖动四角框住整张纸";
                    } else {
                        str13 = str;
                    }
                    str9 = "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo";
                    str10 = str8;
                    LocalizedUiKt.m8673UiTextIbK3jfQ(str13, RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer3, MaterialTheme.$stable).getBodyMedium(), false, composer, 0, 0, 196604);
                    String str14 = str7;
                    ComposerKt.sourceInformationMarkerStart(composer, -784562677, str14);
                    zChanged4 = composer.changed(mutableState);
                    objRememberedValue4 = composer.rememberedValue();
                    if (zChanged4 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue4 = new Function0() { // from class: com.example.xie.workbench.lesson.LessonScanDialogKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return LessonScanDialogKt.m294xdaf5cad6(mutableState);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue4);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    str11 = str14;
                    ButtonKt.TextButton((Function0) objRememberedValue4, null, false, null, null, null, null, null, null, ComposableSingletons$LessonScanDialogKt.INSTANCE.m8664getLambda$1094146038$app(), composer, 805306368, Videoio.CAP_PROP_XI_DEBOUNCE_POL);
                    composer2 = composer;
                    composer2.endReplaceGroup();
                    Unit unit = Unit.INSTANCE;
                } else {
                    str9 = "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo";
                    str10 = str8;
                    str11 = str7;
                    composer3.startReplaceGroup(1448453667);
                    ComposerKt.sourceInformation(composer3, "120@6159L20,120@6113L84");
                    if (bitmap != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    ComposerKt.sourceInformationMarkerStart(composer3, -784557610, str11);
                    zChanged2 = composer3.changed(mutableState2);
                    objRememberedValue2 = composer3.rememberedValue();
                    if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new Function0() { // from class: com.example.xie.workbench.lesson.LessonScanDialogKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return LessonScanDialogKt.m295x4bf305a(mutableState2);
                            }
                        };
                        composer3.updateRememberedValue(objRememberedValue2);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ButtonKt.TextButton((Function0) objRememberedValue2, null, z2, null, null, null, null, null, null, ComposableSingletons$LessonScanDialogKt.INSTANCE.m8665getLambda$236640671$app(), composer, 805306368, 506);
                    composer2 = composer;
                    if (str == null) {
                        composer2.startReplaceGroup(1448596173);
                        composer2.endReplaceGroup();
                    } else {
                        composer2.startReplaceGroup(1448596174);
                        ComposerKt.sourceInformation(composer2, "*121@6294L10,121@6242L74");
                        LocalizedUiKt.m8673UiTextIbK3jfQ(str, RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodyMedium(), false, composer, 0, 0, 196604);
                        composer2 = composer;
                        Unit unit2 = Unit.INSTANCE;
                        composer2.endReplaceGroup();
                        Unit unit3 = Unit.INSTANCE;
                    }
                    composer2.endReplaceGroup();
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                Modifier modifierM1451paddingqDBjuR0$default = PaddingKt.m1451paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, 0.0f, 0.0f, C1364Dp.m8149constructorimpl(12.0f), 7, null);
                Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(12.0f));
                ComposerKt.sourceInformationMarkerStart(composer2, 844473419, str9);
                MeasurePolicy measurePolicyRowMeasurePolicy3 = RowKt.rowMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_4, Alignment.INSTANCE.getTop(), composer2, 6);
                ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, str5);
                int iHashCode5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                CompositionLocalMap currentCompositionLocalMap5 = composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composer2, modifierM1451paddingqDBjuR0$default);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer2, -553112988, str10);
                if (!(composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer2.startReusableNode();
                if (composer2.getInserting()) {
                    composer2.createNode(constructor2);
                } else {
                    composer2.useNode();
                }
                Composer composerM4636constructorimpl5 = Updater.m4636constructorimpl(composer2);
                Updater.m4644setimpl(composerM4636constructorimpl5, measurePolicyRowMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4644setimpl(composerM4636constructorimpl5, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4640initimpl(composerM4636constructorimpl5, Integer.valueOf(iHashCode5), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4642reconcileimpl(composerM4636constructorimpl5, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4644setimpl(composerM4636constructorimpl5, modifierMaterializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance3 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer2, 1294416245, "C125@6503L83,128@6832L132,126@6607L357:LessonScanDialog.kt#l1jo0e");
                ComponentsKt.SecondaryButton("重拍", RowScope.weight$default(rowScopeInstance3, Modifier.INSTANCE, 1.0f, false, 2, null), false, z, function1, composer2, 6, 4);
                if (LessonScanDialog$lambda$10(mutableState2)) {
                    str12 = "预览";
                } else {
                    str12 = "使用照片";
                }
                String str15 = str12;
                Modifier modifierTestTag = TestTagKt.testTag(RowScope.weight$default(rowScopeInstance3, Modifier.INSTANCE, 1.0f, false, 2, null), "lesson_scan_confirm");
                boolean z4 = LessonScanDialog$lambda$10(mutableState2) ? LessonScanDialog$lambda$20(mutableState5) != null : !(bitmap == null || fArr == null);
                ComposerKt.sourceInformationMarkerStart(composer2, -650971099, str11);
                zChanged3 = composer2.changed(mutableState2) | composer2.changed(function2) | composer2.changedInstance(fArr) | composer2.changed(mutableIntState);
                objRememberedValue3 = composer2.rememberedValue();
                if (zChanged3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new Function0() { // from class: com.example.xie.workbench.lesson.LessonScanDialogKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return LessonScanDialogKt.m296xbd6ba94f(function2, fArr, mutableState2, mutableIntState);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue3);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComponentsKt.PrimaryButton(str15, modifierTestTag, z4, null, (Function0) objRememberedValue3, composer2, 0, 8);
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
            }
            str2 = str3;
            bitmapLessonScanDialog$lambda$20 = LessonScanDialog$lambda$20(mutableState5);
            if (str2 != null) {
                composer3.startReplaceGroup(-385611384);
                ComposerKt.sourceInformation(composer3, "107@5169L10,107@5110L81");
                str4 = "C:LessonScanDialog.kt#l1jo0e";
                str6 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                str5 = "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh";
                i2 = 0;
                LocalizedUiKt.m8673UiTextIbK3jfQ(str2, PaddingKt.m1447padding3ABfNKs(Modifier.INSTANCE, C1364Dp.m8149constructorimpl(16.0f)), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer3, MaterialTheme.$stable).getBodyMedium(), false, composer, 48, 0, 196604);
                composer3 = composer;
                composer3.endReplaceGroup();
                str7 = "CC(remember):LessonScanDialog.kt#9igjgp";
            } else {
                str4 = "C:LessonScanDialog.kt#l1jo0e";
                str5 = "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh";
                str6 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                i2 = 0;
                if (!LessonScanDialog$lambda$10(mutableState2)) {
                    if (bitmapLessonScanDialog$lambda$20 != null) {
                        composer3.startReplaceGroup(-385602742);
                        ComposerKt.sourceInformation(composer3, "110@5383L45,110@5377L179");
                        ComposerKt.sourceInformationMarkerStart(composer3, -385602684, "CC(remember):LessonScanDialog.kt#9igjgp");
                        zChanged = composer3.changed(bitmapLessonScanDialog$lambda$20);
                        objRememberedValue = composer3.rememberedValue();
                        if (zChanged) {
                            objRememberedValue = AndroidImageBitmap_androidKt.asImageBitmap(bitmapLessonScanDialog$lambda$20);
                            composer3.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = AndroidImageBitmap_androidKt.asImageBitmap(bitmapLessonScanDialog$lambda$20);
                            composer3.updateRememberedValue(objRememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        str7 = "CC(remember):LessonScanDialog.kt#9igjgp";
                        ImageKt.m950Image5hnEew((ImageBitmap) objRememberedValue, "整页扫描预览", TestTagKt.testTag(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), "lesson_scan_enhanced"), null, ContentScale.INSTANCE.getFit(), 0.0f, null, 0, composer3, 25008, 232);
                        composer3.endReplaceGroup();
                    } else {
                        str7 = "CC(remember):LessonScanDialog.kt#9igjgp";
                        composer3.startReplaceGroup(-385596090);
                        ComposerKt.sourceInformation(composer3, "112@5589L47");
                        ProgressIndicatorKt.m2996CircularProgressIndicator4lLiAd8(SizeKt.m1493size3ABfNKs(Modifier.INSTANCE, C1364Dp.m8149constructorimpl(28.0f)), 0L, 0.0f, 0L, 0, 0.0f, composer3, 6, 62);
                        composer3.endReplaceGroup();
                    }
                } else if (bitmapLessonScanDialog$lambda$20 != null) {
                    composer3.startReplaceGroup(-385602742);
                    ComposerKt.sourceInformation(composer3, "110@5383L45,110@5377L179");
                    ComposerKt.sourceInformationMarkerStart(composer3, -385602684, "CC(remember):LessonScanDialog.kt#9igjgp");
                    zChanged = composer3.changed(bitmapLessonScanDialog$lambda$20);
                    objRememberedValue = composer3.rememberedValue();
                    if (zChanged) {
                        objRememberedValue = AndroidImageBitmap_androidKt.asImageBitmap(bitmapLessonScanDialog$lambda$20);
                        composer3.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = AndroidImageBitmap_androidKt.asImageBitmap(bitmapLessonScanDialog$lambda$20);
                        composer3.updateRememberedValue(objRememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    str7 = "CC(remember):LessonScanDialog.kt#9igjgp";
                    ImageKt.m950Image5hnEew((ImageBitmap) objRememberedValue, "整页扫描预览", TestTagKt.testTag(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), "lesson_scan_enhanced"), null, ContentScale.INSTANCE.getFit(), 0.0f, null, 0, composer3, 25008, 232);
                    composer3.endReplaceGroup();
                } else {
                    str7 = "CC(remember):LessonScanDialog.kt#9igjgp";
                    composer3.startReplaceGroup(-385596090);
                    ComposerKt.sourceInformation(composer3, "112@5589L47");
                    ProgressIndicatorKt.m2996CircularProgressIndicator4lLiAd8(SizeKt.m1493size3ABfNKs(Modifier.INSTANCE, C1364Dp.m8149constructorimpl(28.0f)), 0L, 0.0f, 0L, 0, 0.0f, composer3, 6, 62);
                    composer3.endReplaceGroup();
                }
            }
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            Modifier modifierM1481heightInVpY3zN4$default2 = SizeKt.m1481heightInVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), C1364Dp.m8149constructorimpl(48.0f), 0.0f, 2, null);
            Alignment.Vertical centerVertically3 = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy4 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically3, composer3, 48);
            ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, str5);
            int iHashCode6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, i2));
            CompositionLocalMap currentCompositionLocalMap6 = composer3.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier6 = ComposedModifierKt.materializeModifier(composer3, modifierM1481heightInVpY3zN4$default2);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            str8 = str6;
            ComposerKt.sourceInformationMarkerStart(composer3, -553112988, str8);
            if (!(composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer3.startReusableNode();
            if (composer3.getInserting()) {
                composer3.createNode(constructor);
            } else {
                composer3.useNode();
            }
            Composer composerM4636constructorimpl6 = Updater.m4636constructorimpl(composer3);
            Updater.m4644setimpl(composerM4636constructorimpl6, measurePolicyRowMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(composerM4636constructorimpl6, currentCompositionLocalMap6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(composerM4636constructorimpl6, Integer.valueOf(iHashCode6), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(composerM4636constructorimpl6, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(composerM4636constructorimpl6, modifierMaterializeModifier6, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer3, 1448191315, str4);
            if (LessonScanDialog$lambda$10(mutableState2)) {
                composer3.startReplaceGroup(1448197700);
                ComposerKt.sourceInformation(composer3, "117@5932L10,117@5855L99,118@6000L41,118@5979L80");
                if (str == null) {
                    str13 = "拖动四角框住整张纸";
                } else {
                    str13 = str;
                }
                str9 = "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo";
                str10 = str8;
                LocalizedUiKt.m8673UiTextIbK3jfQ(str13, RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer3, MaterialTheme.$stable).getBodyMedium(), false, composer, 0, 0, 196604);
                String str16 = str7;
                ComposerKt.sourceInformationMarkerStart(composer, -784562677, str16);
                zChanged4 = composer.changed(mutableState);
                objRememberedValue4 = composer.rememberedValue();
                if (zChanged4) {
                    objRememberedValue4 = new Function0() { // from class: com.example.xie.workbench.lesson.LessonScanDialogKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return LessonScanDialogKt.m294xdaf5cad6(mutableState);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue4);
                } else {
                    objRememberedValue4 = new Function0() { // from class: com.example.xie.workbench.lesson.LessonScanDialogKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return LessonScanDialogKt.m294xdaf5cad6(mutableState);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue4);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                str11 = str16;
                ButtonKt.TextButton((Function0) objRememberedValue4, null, false, null, null, null, null, null, null, ComposableSingletons$LessonScanDialogKt.INSTANCE.m8664getLambda$1094146038$app(), composer, 805306368, Videoio.CAP_PROP_XI_DEBOUNCE_POL);
                composer2 = composer;
                composer2.endReplaceGroup();
                Unit unit4 = Unit.INSTANCE;
            } else {
                str9 = "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo";
                str10 = str8;
                str11 = str7;
                composer3.startReplaceGroup(1448453667);
                ComposerKt.sourceInformation(composer3, "120@6159L20,120@6113L84");
                if (bitmap != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                ComposerKt.sourceInformationMarkerStart(composer3, -784557610, str11);
                zChanged2 = composer3.changed(mutableState2);
                objRememberedValue2 = composer3.rememberedValue();
                if (zChanged2) {
                    objRememberedValue2 = new Function0() { // from class: com.example.xie.workbench.lesson.LessonScanDialogKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return LessonScanDialogKt.m295x4bf305a(mutableState2);
                        }
                    };
                    composer3.updateRememberedValue(objRememberedValue2);
                } else {
                    objRememberedValue2 = new Function0() { // from class: com.example.xie.workbench.lesson.LessonScanDialogKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return LessonScanDialogKt.m295x4bf305a(mutableState2);
                        }
                    };
                    composer3.updateRememberedValue(objRememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ButtonKt.TextButton((Function0) objRememberedValue2, null, z2, null, null, null, null, null, null, ComposableSingletons$LessonScanDialogKt.INSTANCE.m8665getLambda$236640671$app(), composer, 805306368, 506);
                composer2 = composer;
                if (str == null) {
                    composer2.startReplaceGroup(1448596173);
                    composer2.endReplaceGroup();
                } else {
                    composer2.startReplaceGroup(1448596174);
                    ComposerKt.sourceInformation(composer2, "*121@6294L10,121@6242L74");
                    LocalizedUiKt.m8673UiTextIbK3jfQ(str, RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodyMedium(), false, composer, 0, 0, 196604);
                    composer2 = composer;
                    Unit unit5 = Unit.INSTANCE;
                    composer2.endReplaceGroup();
                    Unit unit6 = Unit.INSTANCE;
                }
                composer2.endReplaceGroup();
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            Modifier modifierM1451paddingqDBjuR0$default2 = PaddingKt.m1451paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, 0.0f, 0.0f, C1364Dp.m8149constructorimpl(12.0f), 7, null);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_5 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(12.0f));
            ComposerKt.sourceInformationMarkerStart(composer2, 844473419, str9);
            MeasurePolicy measurePolicyRowMeasurePolicy5 = RowKt.rowMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_5, Alignment.INSTANCE.getTop(), composer2, 6);
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, str5);
            int iHashCode7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap7 = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier7 = ComposedModifierKt.materializeModifier(composer2, modifierM1451paddingqDBjuR0$default2);
            constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer2, -553112988, str10);
            if (!(composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer2.startReusableNode();
            if (composer2.getInserting()) {
                composer2.createNode(constructor2);
            } else {
                composer2.useNode();
            }
            Composer composerM4636constructorimpl7 = Updater.m4636constructorimpl(composer2);
            Updater.m4644setimpl(composerM4636constructorimpl7, measurePolicyRowMeasurePolicy5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(composerM4636constructorimpl7, currentCompositionLocalMap7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(composerM4636constructorimpl7, Integer.valueOf(iHashCode7), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(composerM4636constructorimpl7, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(composerM4636constructorimpl7, modifierMaterializeModifier7, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance4 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer2, 1294416245, "C125@6503L83,128@6832L132,126@6607L357:LessonScanDialog.kt#l1jo0e");
            ComponentsKt.SecondaryButton("重拍", RowScope.weight$default(rowScopeInstance4, Modifier.INSTANCE, 1.0f, false, 2, null), false, z, function1, composer2, 6, 4);
            if (LessonScanDialog$lambda$10(mutableState2)) {
                str12 = "预览";
            } else {
                str12 = "使用照片";
            }
            String str17 = str12;
            Modifier modifierTestTag2 = TestTagKt.testTag(RowScope.weight$default(rowScopeInstance4, Modifier.INSTANCE, 1.0f, false, 2, null), "lesson_scan_confirm");
            if (LessonScanDialog$lambda$10(mutableState2)) {
            }
            ComposerKt.sourceInformationMarkerStart(composer2, -650971099, str11);
            zChanged3 = composer2.changed(mutableState2) | composer2.changed(function2) | composer2.changedInstance(fArr) | composer2.changed(mutableIntState);
            objRememberedValue3 = composer2.rememberedValue();
            if (zChanged3) {
                objRememberedValue3 = new Function0() { // from class: com.example.xie.workbench.lesson.LessonScanDialogKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LessonScanDialogKt.m296xbd6ba94f(function2, fArr, mutableState2, mutableIntState);
                    }
                };
                composer2.updateRememberedValue(objRememberedValue3);
            } else {
                objRememberedValue3 = new Function0() { // from class: com.example.xie.workbench.lesson.LessonScanDialogKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LessonScanDialogKt.m296xbd6ba94f(function2, fArr, mutableState2, mutableIntState);
                    }
                };
                composer2.updateRememberedValue(objRememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComponentsKt.PrimaryButton(str17, modifierTestTag2, z4, null, (Function0) objRememberedValue3, composer2, 0, 8);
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

    /* JADX INFO: renamed from: LessonScanDialog$lambda$44$lambda$43$lambda$42$lambda$28$lambda$27$lambda$26 */
    static final Unit m292xb6c82ff(float[] fArr, MutableState mutableState, MutableIntState mutableIntState) {
        LessonPaperScan lessonPaperScan = LessonPaperScan.INSTANCE;
        if (fArr == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        mutableState.setValue(lessonPaperScan.rotateCorners(fArr));
        mutableIntState.setIntValue((LessonScanDialog$lambda$6(mutableIntState) + 90) % 360);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: LessonScanDialog$lambda$44$lambda$43$lambda$42$lambda$32$lambda$30$lambda$29 */
    static final Unit m293x3bcd3eb3(MutableState mutableState, float[] it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: LessonScanDialog$lambda$44$lambda$43$lambda$42$lambda$38$lambda$34$lambda$33 */
    static final Unit m294xdaf5cad6(MutableState mutableState) {
        mutableState.setValue(LessonPaperScan.INSTANCE.fullPhoto());
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: LessonScanDialog$lambda$44$lambda$43$lambda$42$lambda$38$lambda$36$lambda$35 */
    static final Unit m295x4bf305a(MutableState mutableState) {
        LessonScanDialog$lambda$11(mutableState, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: LessonScanDialog$lambda$44$lambda$43$lambda$42$lambda$41$lambda$40$lambda$39 */
    static final Unit m296xbd6ba94f(Function2 function2, float[] fArr, MutableState mutableState, MutableIntState mutableIntState) {
        if (LessonScanDialog$lambda$10(mutableState)) {
            LessonScanDialog$lambda$11(mutableState, false);
        } else {
            if (fArr == null) {
                throw new IllegalArgumentException("Required value was null.".toString());
            }
            float[] fArrCopyOf = Arrays.copyOf(fArr, fArr.length);
            Intrinsics.checkNotNullExpressionValue(fArrCopyOf, "copyOf(...)");
            function2.invoke(fArrCopyOf, Integer.valueOf(LessonScanDialog$lambda$6(mutableIntState)));
        }
        return Unit.INSTANCE;
    }

    private static final void PaperCropView(final Bitmap bitmap, float[] fArr, final Function1<? super float[], Unit> function1, Composer composer, final int i) {
        int i2;
        final float[] fArr2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1102938735);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(PaperCropView)N(photo,corners,onChange)139@7149L29,140@7204L30,141@7251L41,142@7297L2145:LessonScanDialog.kt#l1jo0e");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(bitmap) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(fArr) ? 32 : 16;
        }
        if ((i & KyberEngine.KyberPolyBytes) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function1) ? 256 : 128;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1102938735, i2, -1, "com.example.xie.workbench.lesson.PaperCropView (LessonScanDialog.kt:138)");
            }
            State stateRememberUpdatedState = SnapshotStateKt.rememberUpdatedState(fArr, composerStartRestartGroup, (i2 >> 3) & 14);
            State stateRememberUpdatedState2 = SnapshotStateKt.rememberUpdatedState(function1, composerStartRestartGroup, (i2 >> 6) & 14);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 932805338, "CC(remember):LessonScanDialog.kt#9igjgp");
            boolean zChanged = composerStartRestartGroup.changed(bitmap);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = AndroidImageBitmap_androidKt.asImageBitmap(bitmap);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ImageBitmap imageBitmap = (ImageBitmap) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            Alignment center = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxSize$default);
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
            Updater.m4644setimpl(composerM4636constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(composerM4636constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(composerM4636constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(composerM4636constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(composerM4636constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 562433800, "C143@7372L81,144@7540L1111,164@8653L783,144@7462L1974:LessonScanDialog.kt#l1jo0e");
            ImageKt.m950Image5hnEew(imageBitmap, "待裁切的教案照片", SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), null, ContentScale.INSTANCE.getFit(), 0.0f, null, 0, composerStartRestartGroup, 25008, 232);
            Modifier modifierTestTag = TestTagKt.testTag(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), "lesson_scan_crop");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1403620770, "CC(remember):LessonScanDialog.kt#9igjgp");
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(bitmap) | composerStartRestartGroup.changed(stateRememberUpdatedState) | composerStartRestartGroup.changed(stateRememberUpdatedState2);
            LessonScanDialogKt$PaperCropView$1$1$1 lessonScanDialogKt$PaperCropView$1$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || lessonScanDialogKt$PaperCropView$1$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                lessonScanDialogKt$PaperCropView$1$1$1RememberedValue = new LessonScanDialogKt$PaperCropView$1$1$1(bitmap, stateRememberUpdatedState, stateRememberUpdatedState2);
                composerStartRestartGroup.updateRememberedValue(lessonScanDialogKt$PaperCropView$1$1$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Modifier modifierPointerInput = SuspendingPointerInputFilterKt.pointerInput(modifierTestTag, bitmap, (PointerInputEventHandler) lessonScanDialogKt$PaperCropView$1$1$1RememberedValue);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1403656058, "CC(remember):LessonScanDialog.kt#9igjgp");
            fArr2 = fArr;
            boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(bitmap) | composerStartRestartGroup.changedInstance(fArr2);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.example.xie.workbench.lesson.LessonScanDialogKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return LessonScanDialogKt.PaperCropView$lambda$56$lambda$55$lambda$54(bitmap, fArr2, (DrawScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            CanvasKt.Canvas(modifierPointerInput, (Function1) objRememberedValue2, composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            fArr2 = fArr;
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.lesson.LessonScanDialogKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return LessonScanDialogKt.PaperCropView$lambda$57(bitmap, fArr2, function1, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit PaperCropView$lambda$56$lambda$55$lambda$54(Bitmap bitmap, float[] fArr, DrawScope drawScope) {
        DrawScope Canvas = drawScope;
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        Rect rectFittedPhoto = fittedPhoto(bitmap, Float.intBitsToFloat((int) (Canvas.mo5940getSizeNHjbRc() >> 32)), Float.intBitsToFloat((int) (Canvas.mo5940getSizeNHjbRc() & BodyPartID.bodyIdMax)));
        List<Offset> listCorners = corners(rectFittedPhoto, fArr);
        Path Path = AndroidPath_androidKt.Path();
        Path.moveTo(Float.intBitsToFloat((int) (listCorners.get(0).m5131unboximpl() >> 32)), Float.intBitsToFloat((int) (listCorners.get(0).m5131unboximpl() & BodyPartID.bodyIdMax)));
        List<Offset> list = listCorners;
        Iterator it = CollectionsKt.drop(list, 1).iterator();
        while (it.hasNext()) {
            long jM5131unboximpl = ((Offset) it.next()).m5131unboximpl();
            Path.lineTo(Float.intBitsToFloat((int) (jM5131unboximpl >> 32)), Float.intBitsToFloat((int) (jM5131unboximpl & BodyPartID.bodyIdMax)));
        }
        Path.close();
        Path Path2 = AndroidPath_androidKt.Path();
        Path2.mo5256setFillTypeoQ8Xj4U(PathFillType.INSTANCE.m5662getEvenOddRgk1Os());
        Path.addRect$default(Path2, rectFittedPhoto, null, 2, null);
        Path.m5650addPathUv8p0NA$default(Path2, Path, 0L, 2, null);
        DrawScope.m5930drawPathLG529CI$default(Canvas, Path2, Color.m5365copywmQWz5c$default(Color.INSTANCE.m5392getBlack0d7_KjU(), 0.48f, 0.0f, 0.0f, 0.0f, 14, null), 0.0f, null, null, 0, 60, null);
        DrawScope.m5930drawPathLG529CI$default(Canvas, Path, CloudColors.INSTANCE.m8550getBlue0d7_KjU(), 0.0f, new Stroke(Canvas.mo1034toPx0680j_4(C1364Dp.m8149constructorimpl(2.0f)), 0.0f, 0, 0, null, 30, null), null, 0, 52, null);
        Iterator<T> it2 = list.iterator();
        while (it2.hasNext()) {
            long jM5131unboximpl2 = ((Offset) it2.next()).m5131unboximpl();
            DrawScope.m5921drawCircleVaOC9Bg$default(Canvas, Color.INSTANCE.m5403getWhite0d7_KjU(), Canvas.mo1034toPx0680j_4(C1364Dp.m8149constructorimpl(8.0f)), jM5131unboximpl2, 0.0f, null, null, 0, 120, null);
            DrawScope.m5921drawCircleVaOC9Bg$default(Canvas, CloudColors.INSTANCE.m8550getBlue0d7_KjU(), Canvas.mo1034toPx0680j_4(C1364Dp.m8149constructorimpl(6.0f)), jM5131unboximpl2, 0.0f, null, null, 0, 120, null);
            Canvas = drawScope;
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Rect fittedPhoto(Bitmap bitmap, float f, float f2) {
        float fMin = Math.min(f / bitmap.getWidth(), f2 / bitmap.getHeight());
        float width = (bitmap.getWidth() * fMin) / 2.0f;
        float height = (bitmap.getHeight() * fMin) / 2.0f;
        float f3 = f / 2.0f;
        float f4 = f2 / 2.0f;
        return new Rect(f3 - width, f4 - height, f3 + width, f4 + height);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<Offset> corners(Rect rect, float[] fArr) {
        ArrayList arrayList = new ArrayList(4);
        for (int i = 0; i < 4; i++) {
            int i2 = i * 2;
            float left = rect.getLeft() + ((rect.getRight() - rect.getLeft()) * fArr[i2]);
            arrayList.add(Offset.m5110boximpl(Offset.m5113constructorimpl((((long) Float.floatToRawIntBits(rect.getTop() + ((rect.getBottom() - rect.getTop()) * fArr[i2 + 1]))) & BodyPartID.bodyIdMax) | (Float.floatToRawIntBits(left) << 32))));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float[] PaperCropView$lambda$46(State<float[]> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Function1<float[], Unit> PaperCropView$lambda$47(State<? extends Function1<? super float[], Unit>> state) {
        return (Function1) state.getValue();
    }
}
