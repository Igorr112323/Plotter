package com.example.xie.workbench.lesson;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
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
import androidx.compose.p000ui.unit.C0747Dp;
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

/* compiled from: LessonScanDialog.kt */
@Metadata(m443d1 = {"\u0000^\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\u001ao\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00010\r2\u0018\u0010\u000f\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\u0010H\u0001¢\u0006\u0002\u0010\u0011\u001a1\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00052\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u0017H\u0003¢\u0006\u0002\u0010\u0018\u001a \u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002\u001a\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e*\u00020\u001a2\u0006\u0010 \u001a\u00020\u0005H\u0002¨\u0006!²\u0006\f\u0010\u0015\u001a\u0004\u0018\u00010\u0005X\u008a\u008e\u0002²\u0006\n\u0010\"\u001a\u00020\u0007X\u008a\u008e\u0002²\u0006\n\u0010#\u001a\u00020\u000bX\u008a\u008e\u0002²\u0006\f\u0010$\u001a\u0004\u0018\u00010\u0014X\u008a\u008e\u0002²\u0006\n\u0010%\u001a\u00020\u000bX\u008a\u008e\u0002²\u0006\f\u0010&\u001a\u0004\u0018\u00010\u0014X\u008a\u008e\u0002²\u0006\n\u0010'\u001a\u00020\u000bX\u008a\u008e\u0002²\u0006\n\u0010(\u001a\u00020\u0005X\u008a\u0084\u0002²\u0006\u0016\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u0017X\u008a\u0084\u0002"}, m444d2 = {"LessonScanDialog", "", "source", "Landroid/net/Uri;", "accepted", "", "initialRotation", "", "cameraStatus", "", "canRetake", "", "onClose", "Lkotlin/Function0;", "onRetake", "onUse", "Lkotlin/Function2;", "(Landroid/net/Uri;[FILjava/lang/String;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "PaperCropView", "photo", "Landroid/graphics/Bitmap;", "corners", "onChange", "Lkotlin/Function1;", "(Landroid/graphics/Bitmap;[FLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "fittedPhoto", "Landroidx/compose/ui/geometry/Rect;", "width", "", "height", "", "Landroidx/compose/ui/geometry/Offset;", "values", "app", "rotation", "adjusting", "original", "loadError", "finished", "renderError", "latestCorners", "updateCorners"}, m445k = 2, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class LessonScanDialogKt {
    static final Unit LessonScanDialog$lambda$45(Uri uri, float[] fArr, int i, String str, boolean z, Function0 function0, Function0 function02, Function2 function2, int i2, Composer composer, int i3) {
        LessonScanDialog(uri, fArr, i, str, z, function0, function02, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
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
        Object mutableStateOf$default;
        Integer num;
        MutableState mutableState;
        String str2;
        int i4;
        MutableState mutableState2;
        MutableState mutableState3;
        MutableIntState mutableIntState;
        boolean z3;
        final MutableState mutableState4;
        Object obj;
        float[] fArr2;
        MutableState mutableState5;
        MutableState mutableState6;
        MutableState mutableState7;
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(onClose, "onClose");
        Intrinsics.checkNotNullParameter(onRetake, "onRetake");
        Intrinsics.checkNotNullParameter(onUse, "onUse");
        Composer startRestartGroup = composer.startRestartGroup(1351943649);
        ComposerKt.sourceInformation(startRestartGroup, "C(LessonScanDialog)N(source,accepted,initialRotation,cameraStatus,canRetake,onClose,onRetake,onUse)54@2098L7,55@2142L28,55@2125L45,56@2208L38,56@2191L55,57@2285L25,57@2268L42,58@2331L52,59@2405L44,60@2487L699,60@2454L732,78@3255L66,79@3345L58,80@3447L298,80@3408L337,86@3849L3163,86@3750L3262:LessonScanDialog.kt#l1jo0e");
        if ((i2 & 6) == 0) {
            i3 = (startRestartGroup.changedInstance(source) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= startRestartGroup.changedInstance(fArr) ? 32 : 16;
        }
        if ((i2 & KyberEngine.KyberPolyBytes) == 0) {
            i3 |= startRestartGroup.changed(i) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= startRestartGroup.changed(str) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= startRestartGroup.changed(z) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= startRestartGroup.changedInstance(onClose) ? 131072 : 65536;
        }
        if ((1572864 & i2) == 0) {
            i3 |= startRestartGroup.changedInstance(onRetake) ? 1048576 : 524288;
        }
        if ((12582912 & i2) == 0) {
            i3 |= startRestartGroup.changedInstance(onUse) ? 8388608 : 4194304;
        }
        if (!startRestartGroup.shouldExecute((4793491 & i3) != 4793490, i3 & 1)) {
            uri = source;
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1351943649, i3, -1, "com.example.xie.workbench.lesson.LessonScanDialog (LessonScanDialog.kt:53)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            Context context = (Context) consume;
            Object[] objArr = new Object[0];
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2137733949, "CC(remember):LessonScanDialog.kt#9igjgp");
            boolean changedInstance = startRestartGroup.changedInstance(fArr);
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.example.xie.workbench.lesson.LessonScanDialogKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        MutableState mutableStateOf$default2;
                        mutableStateOf$default2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(fArr, null, 2, null);
                        return mutableStateOf$default2;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            MutableState mutableState8 = (MutableState) RememberSaveableKt.rememberSaveable(objArr, (Function0) rememberedValue, startRestartGroup, 0);
            Object[] objArr2 = new Object[0];
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2137736071, "CC(remember):LessonScanDialog.kt#9igjgp");
            int i5 = i3;
            boolean z4 = (i3 & 896) == 256;
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (z4 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.example.xie.workbench.lesson.LessonScanDialogKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        MutableIntState mutableIntStateOf;
                        mutableIntStateOf = SnapshotIntStateKt.mutableIntStateOf(i);
                        return mutableIntStateOf;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            MutableIntState mutableIntState2 = (MutableIntState) RememberSaveableKt.rememberSaveable(objArr2, (Function0) rememberedValue2, startRestartGroup, 0);
            Object[] objArr3 = new Object[0];
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2137738522, "CC(remember):LessonScanDialog.kt#9igjgp");
            Object rememberedValue3 = startRestartGroup.rememberedValue();
            if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function0() { // from class: com.example.xie.workbench.lesson.LessonScanDialogKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        MutableState mutableStateOf$default2;
                        mutableStateOf$default2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                        return mutableStateOf$default2;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            MutableState mutableState9 = (MutableState) RememberSaveableKt.rememberSaveable(objArr3, (Function0) rememberedValue3, startRestartGroup, 48);
            int LessonScanDialog$lambda$6 = LessonScanDialog$lambda$6(mutableIntState2);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2137740021, "CC(remember):LessonScanDialog.kt#9igjgp");
            boolean changed = startRestartGroup.changed(LessonScanDialog$lambda$6);
            Object rememberedValue4 = startRestartGroup.rememberedValue();
            if (changed || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                startRestartGroup.updateRememberedValue(rememberedValue4);
            }
            MutableState mutableState10 = (MutableState) rememberedValue4;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            int LessonScanDialog$lambda$62 = LessonScanDialog$lambda$6(mutableIntState2);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2137742381, "CC(remember):LessonScanDialog.kt#9igjgp");
            boolean changed2 = startRestartGroup.changed(LessonScanDialog$lambda$62);
            Object rememberedValue5 = startRestartGroup.rememberedValue();
            if (changed2 || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                z2 = false;
                mutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                startRestartGroup.updateRememberedValue(mutableStateOf$default);
            } else {
                mutableStateOf$default = rememberedValue5;
                z2 = false;
            }
            MutableState mutableState11 = (MutableState) mutableStateOf$default;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            Integer valueOf = Integer.valueOf(LessonScanDialog$lambda$6(mutableIntState2));
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2137745660, "CC(remember):LessonScanDialog.kt#9igjgp");
            boolean changed3 = startRestartGroup.changed(mutableState8) | startRestartGroup.changedInstance(context) | startRestartGroup.changedInstance(source) | startRestartGroup.changed(mutableIntState2) | startRestartGroup.changed(mutableState9) | startRestartGroup.changed(mutableState10) | startRestartGroup.changed(mutableState11);
            Object rememberedValue6 = startRestartGroup.rememberedValue();
            if (changed3 || rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                num = valueOf;
                mutableState = mutableState10;
                str2 = "CC(remember):LessonScanDialog.kt#9igjgp";
                i4 = i5;
                mutableState2 = mutableState9;
                Object lessonScanDialogKt$LessonScanDialog$1$1 = new LessonScanDialogKt$LessonScanDialog$1$1(mutableState8, context, source, mutableIntState2, mutableState2, mutableState, mutableState11, null);
                mutableState3 = mutableState8;
                mutableIntState = mutableIntState2;
                z3 = z2;
                mutableState4 = mutableState11;
                uri = source;
                obj = (Function2) lessonScanDialogKt$LessonScanDialog$1$1;
                startRestartGroup.updateRememberedValue(obj);
            } else {
                mutableState4 = mutableState11;
                str2 = "CC(remember):LessonScanDialog.kt#9igjgp";
                num = valueOf;
                mutableState = mutableState10;
                i4 = i5;
                mutableState2 = mutableState9;
                mutableIntState = mutableIntState2;
                z3 = z2;
                uri = source;
                obj = rememberedValue6;
                mutableState3 = mutableState8;
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            EffectsKt.LaunchedEffect(uri, num, (Function2) obj, startRestartGroup, i4 & 14);
            final Bitmap LessonScanDialog$lambda$13 = LessonScanDialog$lambda$13(mutableState);
            float[] LessonScanDialog$lambda$2 = LessonScanDialog$lambda$2(mutableState3);
            boolean LessonScanDialog$lambda$10 = LessonScanDialog$lambda$10(mutableState2);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2137769603, str2);
            boolean changed4 = startRestartGroup.changed(LessonScanDialog$lambda$10) | startRestartGroup.changed(LessonScanDialog$lambda$13) | startRestartGroup.changed(LessonScanDialog$lambda$2);
            Object rememberedValue7 = startRestartGroup.rememberedValue();
            if (changed4 || rememberedValue7 == Composer.INSTANCE.getEmpty()) {
                Object mutableStateOf$default2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                startRestartGroup.updateRememberedValue(mutableStateOf$default2);
                rememberedValue7 = mutableStateOf$default2;
            }
            MutableState mutableState12 = (MutableState) rememberedValue7;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            boolean LessonScanDialog$lambda$102 = LessonScanDialog$lambda$10(mutableState2);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2137772475, str2);
            boolean changed5 = startRestartGroup.changed(LessonScanDialog$lambda$102) | startRestartGroup.changed(LessonScanDialog$lambda$13) | startRestartGroup.changed(LessonScanDialog$lambda$2);
            Object rememberedValue8 = startRestartGroup.rememberedValue();
            if (changed5 || rememberedValue8 == Composer.INSTANCE.getEmpty()) {
                rememberedValue8 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(z3), null, 2, null);
                startRestartGroup.updateRememberedValue(rememberedValue8);
            }
            MutableState mutableState13 = (MutableState) rememberedValue8;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            Boolean valueOf2 = Boolean.valueOf(LessonScanDialog$lambda$10(mutableState2));
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2137775979, str2);
            boolean changedInstance2 = startRestartGroup.changedInstance(LessonScanDialog$lambda$13) | startRestartGroup.changedInstance(LessonScanDialog$lambda$2) | startRestartGroup.changed(mutableState2) | startRestartGroup.changed(mutableState12) | startRestartGroup.changed(mutableState13);
            Object rememberedValue9 = startRestartGroup.rememberedValue();
            if (changedInstance2 || rememberedValue9 == Composer.INSTANCE.getEmpty()) {
                fArr2 = LessonScanDialog$lambda$2;
                mutableState5 = mutableState2;
                mutableState6 = mutableState12;
                mutableState7 = mutableState13;
                rememberedValue9 = (Function2) new LessonScanDialogKt$LessonScanDialog$2$1(LessonScanDialog$lambda$13, fArr2, mutableState5, mutableState6, mutableState7, null);
                startRestartGroup.updateRememberedValue(rememberedValue9);
            } else {
                fArr2 = LessonScanDialog$lambda$2;
                mutableState5 = mutableState2;
                mutableState6 = mutableState12;
                mutableState7 = mutableState13;
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            EffectsKt.LaunchedEffect(LessonScanDialog$lambda$13, fArr2, valueOf2, (Function2) rememberedValue9, startRestartGroup, 0);
            composer2 = startRestartGroup;
            final MutableState mutableState14 = mutableState3;
            final MutableIntState mutableIntState3 = mutableIntState;
            final float[] fArr3 = fArr2;
            final MutableState mutableState15 = mutableState5;
            final MutableState mutableState16 = mutableState6;
            final MutableState mutableState17 = mutableState7;
            AndroidDialog_androidKt.Dialog(onClose, new DialogProperties(false, false, false, 3, (DefaultConstructorMarker) null), ComposableLambdaKt.rememberComposableLambda(-152437320, true, new Function2() { // from class: com.example.xie.workbench.lesson.LessonScanDialogKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return LessonScanDialogKt.LessonScanDialog$lambda$44(Function0.this, LessonScanDialog$lambda$13, fArr3, mutableState14, mutableIntState3, mutableState15, mutableState4, mutableState17, mutableState16, str, z, onRetake, onUse, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer2, 54), composer2, ((i4 >> 15) & 14) | Videoio.CAP_PROP_XI_DECIMATION_VERTICAL, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            final Uri uri2 = uri;
            endRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.lesson.LessonScanDialogKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return LessonScanDialogKt.LessonScanDialog$lambda$45(uri2, fArr, i, str, z, onClose, onRetake, onUse, i2, (Composer) obj2, ((Integer) obj3).intValue());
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

    static final Unit LessonScanDialog$lambda$44(final Function0 function0, final Bitmap bitmap, final float[] fArr, final MutableState mutableState, final MutableIntState mutableIntState, final MutableState mutableState2, final MutableState mutableState3, final MutableState mutableState4, final MutableState mutableState5, final String str, final boolean z, final Function0 function02, final Function2 function2, Composer composer, int i) {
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
                    return LessonScanDialogKt.LessonScanDialog$lambda$44$lambda$43(Function0.this, bitmap, fArr, mutableState, mutableIntState, mutableState2, mutableState3, mutableState4, mutableState5, str, z, function02, function2, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), composer, 12582918, 126);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0549  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x03ed  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0370  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0539  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0545  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x059d  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x079e  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x07aa  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x081e  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x08c8  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0822  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x07ae  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x065f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static final kotlin.Unit LessonScanDialog$lambda$44$lambda$43(kotlin.jvm.functions.Function0 r48, android.graphics.Bitmap r49, final float[] r50, final androidx.compose.runtime.MutableState r51, final androidx.compose.runtime.MutableIntState r52, final androidx.compose.runtime.MutableState r53, androidx.compose.runtime.MutableState r54, androidx.compose.runtime.MutableState r55, androidx.compose.runtime.MutableState r56, java.lang.String r57, boolean r58, kotlin.jvm.functions.Function0 r59, final kotlin.jvm.functions.Function2 r60, androidx.compose.runtime.Composer r61, int r62) {
        /*
            Method dump skipped, instructions count: 2258
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.lesson.LessonScanDialogKt.LessonScanDialog$lambda$44$lambda$43(kotlin.jvm.functions.Function0, android.graphics.Bitmap, float[], androidx.compose.runtime.MutableState, androidx.compose.runtime.MutableIntState, androidx.compose.runtime.MutableState, androidx.compose.runtime.MutableState, androidx.compose.runtime.MutableState, androidx.compose.runtime.MutableState, java.lang.String, boolean, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function2, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    /* renamed from: LessonScanDialog$lambda$44$lambda$43$lambda$42$lambda$28$lambda$27$lambda$26 */
    static final Unit m292xb6c82ff(float[] fArr, MutableState mutableState, MutableIntState mutableIntState) {
        LessonPaperScan lessonPaperScan = LessonPaperScan.INSTANCE;
        if (fArr == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        mutableState.setValue(lessonPaperScan.rotateCorners(fArr));
        mutableIntState.setIntValue((LessonScanDialog$lambda$6(mutableIntState) + 90) % 360);
        return Unit.INSTANCE;
    }

    /* renamed from: LessonScanDialog$lambda$44$lambda$43$lambda$42$lambda$32$lambda$30$lambda$29 */
    static final Unit m293x3bcd3eb3(MutableState mutableState, float[] it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* renamed from: LessonScanDialog$lambda$44$lambda$43$lambda$42$lambda$38$lambda$34$lambda$33 */
    static final Unit m294xdaf5cad6(MutableState mutableState) {
        mutableState.setValue(LessonPaperScan.INSTANCE.fullPhoto());
        return Unit.INSTANCE;
    }

    /* renamed from: LessonScanDialog$lambda$44$lambda$43$lambda$42$lambda$38$lambda$36$lambda$35 */
    static final Unit m295x4bf305a(MutableState mutableState) {
        LessonScanDialog$lambda$11(mutableState, true);
        return Unit.INSTANCE;
    }

    /* renamed from: LessonScanDialog$lambda$44$lambda$43$lambda$42$lambda$41$lambda$40$lambda$39 */
    static final Unit m296xbd6ba94f(Function2 function2, float[] fArr, MutableState mutableState, MutableIntState mutableIntState) {
        if (LessonScanDialog$lambda$10(mutableState)) {
            LessonScanDialog$lambda$11(mutableState, false);
        } else {
            if (fArr == null) {
                throw new IllegalArgumentException("Required value was null.".toString());
            }
            float[] copyOf = Arrays.copyOf(fArr, fArr.length);
            Intrinsics.checkNotNullExpressionValue(copyOf, "copyOf(...)");
            function2.invoke(copyOf, Integer.valueOf(LessonScanDialog$lambda$6(mutableIntState)));
        }
        return Unit.INSTANCE;
    }

    private static final void PaperCropView(final Bitmap bitmap, float[] fArr, final Function1<? super float[], Unit> function1, Composer composer, final int i) {
        int i2;
        final float[] fArr2;
        Composer startRestartGroup = composer.startRestartGroup(-1102938735);
        ComposerKt.sourceInformation(startRestartGroup, "C(PaperCropView)N(photo,corners,onChange)139@7149L29,140@7204L30,141@7251L41,142@7297L2145:LessonScanDialog.kt#l1jo0e");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(bitmap) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changedInstance(fArr) ? 32 : 16;
        }
        if ((i & KyberEngine.KyberPolyBytes) == 0) {
            i2 |= startRestartGroup.changedInstance(function1) ? 256 : 128;
        }
        if (startRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1102938735, i2, -1, "com.example.xie.workbench.lesson.PaperCropView (LessonScanDialog.kt:138)");
            }
            State rememberUpdatedState = SnapshotStateKt.rememberUpdatedState(fArr, startRestartGroup, (i2 >> 3) & 14);
            State rememberUpdatedState2 = SnapshotStateKt.rememberUpdatedState(function1, startRestartGroup, (i2 >> 6) & 14);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 932805338, "CC(remember):LessonScanDialog.kt#9igjgp");
            boolean changed = startRestartGroup.changed(bitmap);
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = AndroidImageBitmap_androidKt.asImageBitmap(bitmap);
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            ImageBitmap imageBitmap = (ImageBitmap) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            Modifier fillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            Alignment center = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, fillMaxSize$default);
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
            Updater.m4644setimpl(m4636constructorimpl, maybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(m4636constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(m4636constructorimpl, Integer.valueOf(hashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(m4636constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(m4636constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 562433800, "C143@7372L81,144@7540L1111,164@8653L783,144@7462L1974:LessonScanDialog.kt#l1jo0e");
            ImageKt.m950Image5hnEew(imageBitmap, "待裁切的教案照片", SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), null, ContentScale.INSTANCE.getFit(), 0.0f, null, 0, startRestartGroup, 25008, 232);
            Modifier testTag = TestTagKt.testTag(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), "lesson_scan_crop");
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1403620770, "CC(remember):LessonScanDialog.kt#9igjgp");
            boolean changedInstance = startRestartGroup.changedInstance(bitmap) | startRestartGroup.changed(rememberUpdatedState) | startRestartGroup.changed(rememberUpdatedState2);
            LessonScanDialogKt$PaperCropView$1$1$1 rememberedValue2 = startRestartGroup.rememberedValue();
            if (changedInstance || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new LessonScanDialogKt$PaperCropView$1$1$1(bitmap, rememberUpdatedState, rememberUpdatedState2);
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            Modifier pointerInput = SuspendingPointerInputFilterKt.pointerInput(testTag, bitmap, (PointerInputEventHandler) rememberedValue2);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1403656058, "CC(remember):LessonScanDialog.kt#9igjgp");
            fArr2 = fArr;
            boolean changedInstance2 = startRestartGroup.changedInstance(bitmap) | startRestartGroup.changedInstance(fArr2);
            Object rememberedValue3 = startRestartGroup.rememberedValue();
            if (changedInstance2 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function1() { // from class: com.example.xie.workbench.lesson.LessonScanDialogKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return LessonScanDialogKt.PaperCropView$lambda$56$lambda$55$lambda$54(bitmap, fArr2, (DrawScope) obj);
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            CanvasKt.Canvas(pointerInput, (Function1) rememberedValue3, startRestartGroup, 0);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            startRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            fArr2 = fArr;
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.lesson.LessonScanDialogKt$$ExternalSyntheticLambda4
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
        Rect fittedPhoto = fittedPhoto(bitmap, Float.intBitsToFloat((int) (Canvas.mo5940getSizeNHjbRc() >> 32)), Float.intBitsToFloat((int) (Canvas.mo5940getSizeNHjbRc() & BodyPartID.bodyIdMax)));
        List<Offset> corners = corners(fittedPhoto, fArr);
        Path Path = AndroidPath_androidKt.Path();
        Path.moveTo(Float.intBitsToFloat((int) (corners.get(0).m5131unboximpl() >> 32)), Float.intBitsToFloat((int) (corners.get(0).m5131unboximpl() & BodyPartID.bodyIdMax)));
        List<Offset> list = corners;
        Iterator it = CollectionsKt.drop(list, 1).iterator();
        while (it.hasNext()) {
            long m5131unboximpl = ((Offset) it.next()).m5131unboximpl();
            Path.lineTo(Float.intBitsToFloat((int) (m5131unboximpl >> 32)), Float.intBitsToFloat((int) (m5131unboximpl & BodyPartID.bodyIdMax)));
        }
        Path.close();
        Path Path2 = AndroidPath_androidKt.Path();
        Path2.mo5256setFillTypeoQ8Xj4U(PathFillType.INSTANCE.m5662getEvenOddRgk1Os());
        Path.addRect$default(Path2, fittedPhoto, null, 2, null);
        Path.m5650addPathUv8p0NA$default(Path2, Path, 0L, 2, null);
        DrawScope.m5930drawPathLG529CI$default(Canvas, Path2, Color.m5365copywmQWz5c$default(Color.INSTANCE.m5392getBlack0d7_KjU(), 0.48f, 0.0f, 0.0f, 0.0f, 14, null), 0.0f, null, null, 0, 60, null);
        DrawScope.m5930drawPathLG529CI$default(Canvas, Path, CloudColors.INSTANCE.m8550getBlue0d7_KjU(), 0.0f, new Stroke(Canvas.mo1034toPx0680j_4(C0747Dp.m8149constructorimpl(2.0f)), 0.0f, 0, 0, null, 30, null), null, 0, 52, null);
        Iterator<T> it2 = list.iterator();
        while (it2.hasNext()) {
            long m5131unboximpl2 = ((Offset) it2.next()).m5131unboximpl();
            DrawScope.m5921drawCircleVaOC9Bg$default(Canvas, Color.INSTANCE.m5403getWhite0d7_KjU(), Canvas.mo1034toPx0680j_4(C0747Dp.m8149constructorimpl(8.0f)), m5131unboximpl2, 0.0f, null, null, 0, 120, null);
            DrawScope.m5921drawCircleVaOC9Bg$default(Canvas, CloudColors.INSTANCE.m8550getBlue0d7_KjU(), Canvas.mo1034toPx0680j_4(C0747Dp.m8149constructorimpl(6.0f)), m5131unboximpl2, 0.0f, null, null, 0, 120, null);
            Canvas = drawScope;
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Rect fittedPhoto(Bitmap bitmap, float f, float f2) {
        float min = Math.min(f / bitmap.getWidth(), f2 / bitmap.getHeight());
        float width = (bitmap.getWidth() * min) / 2.0f;
        float height = (bitmap.getHeight() * min) / 2.0f;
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
            float top = rect.getTop() + ((rect.getBottom() - rect.getTop()) * fArr[i2 + 1]);
            arrayList.add(Offset.m5110boximpl(Offset.m5113constructorimpl((Float.floatToRawIntBits(top) & BodyPartID.bodyIdMax) | (Float.floatToRawIntBits(left) << 32))));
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
