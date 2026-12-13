package com.example.xie.workbench.lesson;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.net.Uri;
import androidx.activity.compose.ManagedActivityResultLauncher;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.InfiniteRepeatableSpec;
import androidx.compose.animation.core.InfiniteTransition;
import androidx.compose.animation.core.InfiniteTransitionKt;
import androidx.compose.animation.core.KeyframesSpec;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.selection.SelectableGroupKt;
import androidx.compose.foundation.selection.SelectableKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material3.AndroidAlertDialog_androidKt;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.OutlinedTextFieldKt;
import androidx.compose.material3.RadioButtonKt;
import androidx.compose.material3.SliderKt;
import androidx.compose.material3.TextFieldColors;
import androidx.compose.p000ui.Alignment;
import androidx.compose.p000ui.ComposedModifierKt;
import androidx.compose.p000ui.Modifier;
import androidx.compose.p000ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.p000ui.graphics.GraphicsLayerScope;
import androidx.compose.p000ui.graphics.Shape;
import androidx.compose.p000ui.layout.MeasurePolicy;
import androidx.compose.p000ui.node.ComposeUiNode;
import androidx.compose.p000ui.platform.TestTagKt;
import androidx.compose.p000ui.semantics.Role;
import androidx.compose.p000ui.text.TextStyle;
import androidx.compose.p000ui.text.font.FontWeight;
import androidx.compose.p000ui.text.input.VisualTransformation;
import androidx.compose.p000ui.unit.C0747Dp;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.PrimitiveSnapshotStateKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.core.app.NotificationCompat;
import androidx.core.view.PointerIconCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.example.xie.p003ui.theme.CloudColors;
import com.example.xie.workbench.ComponentsKt;
import com.example.xie.workbench.CreationMode;
import com.example.xie.workbench.EditorDraft;
import com.example.xie.workbench.EditorScreensKt;
import com.example.xie.workbench.EditorSheetsKt;
import com.example.xie.workbench.NoteDemoControlsKt;
import com.example.xie.workbench.NoteDemoStep;
import com.example.xie.workbench.PageParameters;
import com.example.xie.workbench.WorkbenchState;
import com.example.xie.workbench.localization.LocalizedUiKt;
import com.example.xie.workbench.writing.GridFormattingKt;
import com.example.xie.workbench.writing.NoteFormatting;
import com.example.xie.workbench.writing.NoteFormulaMode;
import com.example.xie.workbench.writing.TextImportActionsKt;
import com.tom_roush.pdfbox.contentstream.operator.OperatorName;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KFunction;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import org.bouncycastle.i18n.TextBundle;
import org.bouncycastle.pqc.crypto.crystals.kyber.KyberEngine;
import org.opencv.videoio.Videoio;

/* compiled from: LessonSheets.kt */
@Metadata(m443d1 = {"\u0000J\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u0014\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u0001¢\u0006\u0002\u0010\u0006\u001a\u0015\u0010\u0007\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0001¢\u0006\u0002\u0010\b\u001a\u0014\u0010\t\u001a\u00020\u0001*\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH\u0002\u001a\u0015\u0010\f\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0001¢\u0006\u0002\u0010\b\u001a\u0015\u0010\r\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0001¢\u0006\u0002\u0010\b\u001a\u0015\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0001¢\u0006\u0002\u0010\b¨\u0006\u000f²\u0006\n\u0010\u0010\u001a\u00020\u0005X\u008a\u008e\u0002²\u0006\n\u0010\u0011\u001a\u00020\u0012X\u008a\u008e\u0002²\u0006\n\u0010\u0013\u001a\u00020\u0012X\u008a\u008e\u0002²\u0006\n\u0010\u0014\u001a\u00020\u0012X\u008a\u008e\u0002²\u0006\n\u0010\u0015\u001a\u00020\u0012X\u008a\u008e\u0002²\u0006\n\u0010\u0016\u001a\u00020\u000bX\u008a\u008e\u0002²\u0006\f\u0010\u0017\u001a\u0004\u0018\u00010\u0012X\u008a\u008e\u0002²\u0006\f\u0010\u0018\u001a\u0004\u0018\u00010\u0012X\u008a\u008e\u0002²\u0006\f\u0010\u0019\u001a\u0004\u0018\u00010\u0012X\u008a\u008e\u0002²\u0006\f\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u008a\u008e\u0002²\u0006\n\u0010\u001c\u001a\u00020\u0005X\u008a\u008e\u0002²\u0006\n\u0010\u001d\u001a\u00020\u0005X\u008a\u008e\u0002²\u0006\f\u0010\u001e\u001a\u0004\u0018\u00010\u0012X\u008a\u008e\u0002²\u0006\f\u0010\u001f\u001a\u0004\u0018\u00010 X\u008a\u008e\u0002²\u0006\u001a\u0010!\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u00120\"X\u008a\u0084\u0002²\u0006\n\u0010#\u001a\u00020$X\u008a\u0084\u0002²\u0006\n\u0010%\u001a\u00020\u0005X\u008a\u008e\u0002²\u0006\n\u0010&\u001a\u00020\u0012X\u008a\u008e\u0002²\u0006\n\u0010'\u001a\u00020\u0012X\u008a\u008e\u0002²\u0006\n\u0010\u0011\u001a\u00020\u0012X\u008a\u008e\u0002²\u0006\n\u0010\u0013\u001a\u00020\u0012X\u008a\u008e\u0002²\u0006\n\u0010(\u001a\u00020\u0012X\u008a\u008e\u0002²\u0006\n\u0010)\u001a\u00020\u0012X\u008a\u008e\u0002²\u0006\n\u0010*\u001a\u00020\u0005X\u008a\u008e\u0002²\u0006\n\u0010+\u001a\u00020\u0012X\u008a\u008e\u0002²\u0006\n\u0010,\u001a\u00020\u0012X\u008a\u008e\u0002²\u0006\n\u0010-\u001a\u00020\u0012X\u008a\u008e\u0002²\u0006\n\u0010.\u001a\u00020\u0012X\u008a\u008e\u0002²\u0006\n\u0010/\u001a\u000200X\u008a\u008e\u0002²\u0006\n\u00101\u001a\u00020\u0005X\u008a\u008e\u0002²\u0006\n\u0010\u0011\u001a\u00020\u0012X\u008a\u008e\u0002²\u0006\n\u0010\u0013\u001a\u00020\u0012X\u008a\u008e\u0002²\u0006\n\u00102\u001a\u00020\u0005X\u008a\u008e\u0002²\u0006\n\u00103\u001a\u00020$X\u008a\u008e\u0002"}, m444d2 = {"LessonAddSheet", "", "state", "Lcom/example/xie/workbench/WorkbenchState;", "initialAppend", "", "(Lcom/example/xie/workbench/WorkbenchState;ZLandroidx/compose/runtime/Composer;II)V", "LessonPagesSheet", "(Lcom/example/xie/workbench/WorkbenchState;Landroidx/compose/runtime/Composer;I)V", "moveLessonPage", "delta", "", "LessonElementSheet", "LessonFlowSheet", "LessonPageParametersSheet", "app", "appendPages", "width", "", "height", "first", "last", "rotation", "uri", "captureName", "pendingCaptureName", "scanCorners", "", "editingScan", "pickingFile", NotificationCompat.CATEGORY_STATUS, "job", "Lkotlinx/coroutines/Job;", "cameraFiles", "Lkotlin/Pair;", "sizeWarningAlpha", "", "confirmDelete", "x", OperatorName.CURVE_TO_REPLICATE_FINAL_POINT, "lines", "padding", "fit", "size", "spacing", "rowSpacing", "content", "formulaMode", "Lcom/example/xie/workbench/writing/NoteFormulaMode;", "discard", "borders", "opacity"}, m445k = 2, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class LessonSheetsKt {
    static final Unit LessonAddSheet$lambda$115(WorkbenchState workbenchState, boolean z, int i, int i2, Composer composer, int i3) {
        LessonAddSheet(workbenchState, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit LessonAddSheet$lambda$75(WorkbenchState workbenchState, boolean z, int i, int i2, Composer composer, int i3) {
        LessonAddSheet(workbenchState, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit LessonElementSheet$lambda$158(WorkbenchState workbenchState, int i, Composer composer, int i2) {
        LessonElementSheet(workbenchState, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit LessonElementSheet$lambda$265(WorkbenchState workbenchState, int i, Composer composer, int i2) {
        LessonElementSheet(workbenchState, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit LessonFlowSheet$lambda$297(WorkbenchState workbenchState, int i, Composer composer, int i2) {
        LessonFlowSheet(workbenchState, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit LessonPageParametersSheet$lambda$336(WorkbenchState workbenchState, int i, Composer composer, int i2) {
        LessonPageParametersSheet(workbenchState, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit LessonPagesSheet$lambda$156(WorkbenchState workbenchState, int i, Composer composer, int i2) {
        LessonPagesSheet(workbenchState, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:49:0x01ac, code lost:
    
        if (r6 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) goto L71;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x06f2  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0748  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x077e  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0787  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x08d9 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0701  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x08be  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x08ce  */
    /* JADX WARN: Removed duplicated region for block: B:176:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:195:0x08c4  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LessonAddSheet(final com.example.xie.workbench.WorkbenchState r41, boolean r42, androidx.compose.runtime.Composer r43, final int r44, final int r45) {
        /*
            Method dump skipped, instructions count: 2266
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.lesson.LessonSheetsKt.LessonAddSheet(com.example.xie.workbench.WorkbenchState, boolean, androidx.compose.runtime.Composer, int, int):void");
    }

    private static final boolean LessonAddSheet$lambda$2(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void LessonAddSheet$lambda$3(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final String LessonAddSheet$lambda$8(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final String LessonAddSheet$lambda$13(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final String LessonAddSheet$lambda$17(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final String LessonAddSheet$lambda$21(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final int LessonAddSheet$lambda$25(MutableIntState mutableIntState) {
        return mutableIntState.getIntValue();
    }

    private static final String LessonAddSheet$lambda$29(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final String LessonAddSheet$lambda$33(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final String LessonAddSheet$lambda$37(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final float[] LessonAddSheet$lambda$41(MutableState<float[]> mutableState) {
        return mutableState.getValue();
    }

    private static final boolean LessonAddSheet$lambda$45(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void LessonAddSheet$lambda$46(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean LessonAddSheet$lambda$49(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void LessonAddSheet$lambda$50(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final String LessonAddSheet$lambda$52(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final Job LessonAddSheet$lambda$55(MutableState<Job> mutableState) {
        return mutableState.getValue();
    }

    static final Context LessonAddSheet$lambda$59$lambda$58(Context it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ContextWrapper contextWrapper = it instanceof ContextWrapper ? (ContextWrapper) it : null;
        if (contextWrapper != null) {
            return contextWrapper.getBaseContext();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void LessonAddSheet$releaseCapture(Context context, MutableState<String> mutableState, MutableState<float[]> mutableState2, MutableState<Boolean> mutableState3) {
        LessonCamera.INSTANCE.discard(context, LessonAddSheet$lambda$33(mutableState));
        mutableState.setValue(null);
        mutableState2.setValue(null);
        LessonAddSheet$lambda$46(mutableState3, false);
    }

    private static final void LessonAddSheet$syncRecovery(Function1<? super Boolean, Unit> function1, MutableState<Boolean> mutableState, MutableState<String> mutableState2, MutableState<String> mutableState3) {
        function1.invoke(Boolean.valueOf((!LessonAddSheet$lambda$49(mutableState) && LessonAddSheet$lambda$37(mutableState2) == null && LessonAddSheet$lambda$29(mutableState3) == null) ? false : true));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void LessonAddSheet$dismiss(Context context, Function1<? super Boolean, Unit> function1, WorkbenchState workbenchState, MutableState<Job> mutableState, MutableState<String> mutableState2, MutableState<float[]> mutableState3, MutableState<Boolean> mutableState4, MutableState<String> mutableState5) {
        Job LessonAddSheet$lambda$55 = LessonAddSheet$lambda$55(mutableState);
        if (LessonAddSheet$lambda$55 != null) {
            Job.DefaultImpls.cancel$default(LessonAddSheet$lambda$55, (CancellationException) null, 1, (Object) null);
        }
        LessonAddSheet$releaseCapture(context, mutableState2, mutableState3, mutableState4);
        LessonCamera.INSTANCE.discard(context, LessonAddSheet$lambda$37(mutableState5));
        mutableState5.setValue(null);
        function1.invoke(false);
        workbenchState.setSheet(null);
    }

    private static final void LessonAddSheet$addPages(NoteDemoStep noteDemoStep, boolean z, CoroutineScope coroutineScope, MutableState<Job> mutableState, MutableState<Boolean> mutableState2, MutableState<String> mutableState3, MutableState<String> mutableState4, MutableState<String> mutableState5, MutableState<String> mutableState6, MutableState<String> mutableState7, MutableIntState mutableIntState, MutableState<String> mutableState8, MutableState<String> mutableState9, MutableState<float[]> mutableState10, MutableState<String> mutableState11, MutableState<Boolean> mutableState12, WorkbenchState workbenchState, Function1<? super Boolean, Unit> function1, Context context, MutableState<Boolean> mutableState13, boolean z2) {
        String LessonAddSheet$lambda$29;
        Job launch$default;
        if (noteDemoStep == null && LessonAddSheet$lambda$55(mutableState) == null && !LessonAddSheet$lambda$49(mutableState2) && LessonAddSheet$lambda$37(mutableState3) == null && (LessonAddSheet$lambda$29 = LessonAddSheet$lambda$29(mutableState4)) != null) {
            Float floatOrNull = StringsKt.toFloatOrNull(LessonAddSheet$lambda$8(mutableState5));
            Float floatOrNull2 = StringsKt.toFloatOrNull(LessonAddSheet$lambda$13(mutableState6));
            if (z && floatOrNull != null && floatOrNull2 != null) {
                int LessonAddSheet$lambda$25 = LessonAddSheet$lambda$25(mutableIntState);
                Integer intOrNull = StringsKt.toIntOrNull(LessonAddSheet$lambda$17(mutableState8));
                int intValue = intOrNull != null ? intOrNull.intValue() : 0;
                Integer intOrNull2 = StringsKt.toIntOrNull(LessonAddSheet$lambda$21(mutableState9));
                int intValue2 = intOrNull2 != null ? intOrNull2.intValue() : 0;
                float[] LessonAddSheet$lambda$41 = LessonAddSheet$lambda$41(mutableState10);
                if (LessonAddSheet$lambda$33(mutableState11) == null || LessonAddSheet$lambda$41 != null) {
                    launch$default = BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new LessonSheetsKt$LessonAddSheet$addPages$1(LessonAddSheet$lambda$41, z2, workbenchState, function1, mutableState7, context, LessonAddSheet$lambda$29, floatOrNull, floatOrNull2, LessonAddSheet$lambda$25, intValue, intValue2, coroutineScope, LessonAddSheet$lambda$2(mutableState12), mutableState11, mutableState10, mutableState13, mutableState, null), 3, null);
                    mutableState.setValue(launch$default);
                    return;
                }
                return;
            }
            mutableState7.setValue("请输入有效宽高");
        }
    }

    static final Unit LessonAddSheet$lambda$66$lambda$65(MutableState mutableState, Context context, MutableState mutableState2, MutableState mutableState3, MutableState mutableState4, MutableState mutableState5, MutableState mutableState6, Function1 function1, MutableState mutableState7, Uri uri) {
        LessonAddSheet$lambda$50(mutableState, false);
        if (uri != null) {
            LessonAddSheet$releaseCapture(context, mutableState2, mutableState3, mutableState4);
            mutableState5.setValue(uri.toString());
            mutableState6.setValue("已选择文件");
        }
        LessonAddSheet$syncRecovery(function1, mutableState, mutableState7, mutableState5);
        return Unit.INSTANCE;
    }

    static final Unit LessonAddSheet$lambda$68$lambda$67(Context context, MutableState mutableState, MutableState mutableState2, MutableState mutableState3, MutableState mutableState4, MutableState mutableState5, MutableIntState mutableIntState, MutableState mutableState6, MutableState mutableState7, MutableState mutableState8, Function1 function1, MutableState mutableState9, boolean z) {
        String LessonAddSheet$lambda$37 = LessonAddSheet$lambda$37(mutableState);
        mutableState.setValue(null);
        if (LessonAddSheet$lambda$37 != null) {
            if (z && LessonCamera.INSTANCE.hasPhoto(context, LessonAddSheet$lambda$37)) {
                LessonAddSheet$releaseCapture(context, mutableState2, mutableState3, mutableState4);
                mutableState2.setValue(LessonAddSheet$lambda$37);
                String uri = LessonCamera.INSTANCE.uri(context, LessonAddSheet$lambda$37).toString();
                Intrinsics.checkNotNullExpressionValue(uri, "toString(...)");
                mutableState5.setValue(uri);
                mutableIntState.setIntValue(0);
                mutableState6.setValue("1");
                mutableState7.setValue("1");
                LessonAddSheet$lambda$46(mutableState4, true);
                mutableState8.setValue(null);
            } else {
                LessonCamera.INSTANCE.discard(context, LessonAddSheet$lambda$37);
                mutableState8.setValue(z ? "没有获取到照片，请重拍" : "已取消拍照");
            }
        }
        LessonAddSheet$syncRecovery(function1, mutableState9, mutableState, mutableState5);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void LessonAddSheet$takePhoto(NoteDemoStep noteDemoStep, boolean z, boolean z2, Context context, ManagedActivityResultLauncher<Uri, Boolean> managedActivityResultLauncher, MutableState<String> mutableState, MutableState<String> mutableState2, Function1<? super Boolean, Unit> function1, MutableState<Boolean> mutableState3, MutableState<String> mutableState4) {
        if (noteDemoStep == null && z && z2) {
            try {
                String create = LessonCamera.INSTANCE.create(context);
                mutableState.setValue(create);
                mutableState2.setValue(null);
                LessonAddSheet$syncRecovery(function1, mutableState3, mutableState, mutableState4);
                managedActivityResultLauncher.launch(LessonCamera.INSTANCE.uri(context, create));
            } catch (Exception unused) {
                LessonCamera.INSTANCE.discard(context, LessonAddSheet$lambda$37(mutableState));
                mutableState.setValue(null);
                LessonAddSheet$syncRecovery(function1, mutableState3, mutableState, mutableState4);
                mutableState2.setValue("无法打开相机，请检查设备相机后重试");
            }
        }
    }

    static final Unit LessonAddSheet$lambda$71$lambda$70(MutableState mutableState, MutableState mutableState2, Context context, MutableState mutableState3, MutableState mutableState4, Function1 function1, MutableState mutableState5, MutableState mutableState6) {
        LessonAddSheet$lambda$46(mutableState, false);
        if (LessonAddSheet$lambda$41(mutableState2) == null) {
            LessonAddSheet$releaseCapture(context, mutableState3, mutableState2, mutableState);
            mutableState4.setValue(null);
            LessonAddSheet$syncRecovery(function1, mutableState5, mutableState6, mutableState4);
        }
        return Unit.INSTANCE;
    }

    static final Unit LessonAddSheet$lambda$74$lambda$73(MutableState mutableState, MutableIntState mutableIntState, MutableState mutableState2, MutableState mutableState3, float[] corners, int i) {
        Intrinsics.checkNotNullParameter(corners, "corners");
        mutableState.setValue(corners);
        mutableIntState.setIntValue(i);
        LessonAddSheet$lambda$46(mutableState2, false);
        mutableState3.setValue(null);
        return Unit.INSTANCE;
    }

    static final Unit LessonAddSheet$lambda$82(boolean z, final boolean z2, boolean z3, final NoteDemoStep noteDemoStep, final MutableState mutableState, final MutableState mutableState2, final MutableState mutableState3, final MutableState mutableState4, final MutableState mutableState5, final MutableIntState mutableIntState, final MutableState mutableState6, final MutableState mutableState7, final MutableState mutableState8, final MutableState mutableState9, final MutableState mutableState10, final CoroutineScope coroutineScope, final Context context, final WorkbenchState workbenchState, final MutableState mutableState11, final Function1 function1, final MutableState mutableState12, final MutableState mutableState13, Composer composer, int i) {
        String str;
        MutableState mutableState14;
        MutableState mutableState15;
        MutableState mutableState16;
        MutableState mutableState17;
        MutableIntState mutableIntState2;
        Composer composer2;
        NoteDemoStep noteDemoStep2;
        boolean z4;
        MutableState mutableState18;
        Composer composer3;
        ComposerKt.sourceInformation(composer, "C167@8707L422:LessonSheets.kt#l1jo0e");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1535396005, i, -1, "com.example.xie.workbench.lesson.LessonAddSheet.<anonymous> (LessonSheets.kt:167)");
            }
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Arrangement.HorizontalOrVertical m1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C0747Dp.m8149constructorimpl(12.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(m1317spacedBy0680j_4, Alignment.INSTANCE.getTop(), composer, 6);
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
            ComposerKt.sourceInformationMarkerStart(composer, 1158530854, "C169@8976L19,169@8879L116,170@9101L18,170@9008L111:LessonSheets.kt#l1jo0e");
            boolean z5 = (LessonAddSheet$lambda$29(mutableState3) != null || z) && z2 && z3;
            Modifier testTag = TestTagKt.testTag(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), "lesson_background_only");
            ComposerKt.sourceInformationMarkerStart(composer, -2040832780, "CC(remember):LessonSheets.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(noteDemoStep) | composer.changed(mutableState) | composer.changed(mutableState2) | composer.changed(mutableState3) | composer.changed(mutableState4) | composer.changed(mutableState5) | composer.changed(z2) | composer.changed(mutableIntState) | composer.changed(mutableState6) | composer.changed(mutableState7) | composer.changed(mutableState8) | composer.changed(mutableState9) | composer.changed(mutableState10) | composer.changedInstance(coroutineScope) | composer.changedInstance(context) | composer.changedInstance(workbenchState) | composer.changed(mutableState11) | composer.changed(function1);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                str = "CC(remember):LessonSheets.kt#9igjgp";
                rememberedValue = new Function0() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda70
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LessonSheetsKt.LessonAddSheet$lambda$82$lambda$81$lambda$78$lambda$77(NoteDemoStep.this, z2, coroutineScope, mutableState12, mutableState, mutableState2, mutableState3, mutableState4, mutableState5, mutableState13, mutableIntState, mutableState6, mutableState7, mutableState8, mutableState9, mutableState10, workbenchState, function1, context, mutableState11);
                    }
                };
                mutableState14 = mutableState;
                mutableState15 = mutableState3;
                mutableState16 = mutableState4;
                mutableState17 = mutableState5;
                mutableIntState2 = mutableIntState;
                composer2 = composer;
                noteDemoStep2 = noteDemoStep;
                z4 = z2;
                mutableState18 = mutableState2;
                composer2.updateRememberedValue(rememberedValue);
            } else {
                mutableState14 = mutableState;
                composer2 = composer;
                str = "CC(remember):LessonSheets.kt#9igjgp";
                mutableState15 = mutableState3;
                mutableState16 = mutableState4;
                mutableState17 = mutableState5;
                mutableIntState2 = mutableIntState;
                noteDemoStep2 = noteDemoStep;
                z4 = z2;
                mutableState18 = mutableState2;
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            boolean z6 = z5;
            ComponentsKt.SecondaryButton("仅添加背景", testTag, false, z6, (Function0) rememberedValue, composer2, 6, 4);
            Composer composer4 = composer2;
            Modifier testTag2 = TestTagKt.testTag(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), "lesson_recognize");
            ComposerKt.sourceInformationMarkerStart(composer4, -2040828781, str);
            boolean changedInstance2 = composer4.changedInstance(noteDemoStep2) | composer4.changed(mutableState14) | composer4.changed(mutableState18) | composer4.changed(mutableState15) | composer4.changed(mutableState16) | composer4.changed(mutableState17) | composer4.changed(z4) | composer4.changed(mutableIntState2) | composer4.changed(mutableState6) | composer4.changed(mutableState7) | composer4.changed(mutableState8) | composer4.changed(mutableState9) | composer4.changed(mutableState10) | composer4.changedInstance(coroutineScope) | composer4.changedInstance(context) | composer4.changedInstance(workbenchState) | composer4.changed(mutableState11) | composer4.changed(function1);
            Object rememberedValue2 = composer.rememberedValue();
            if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                final MutableState mutableState19 = mutableState15;
                final boolean z7 = z4;
                final MutableState mutableState20 = mutableState16;
                final NoteDemoStep noteDemoStep3 = noteDemoStep2;
                final MutableState mutableState21 = mutableState18;
                final MutableState mutableState22 = mutableState17;
                final MutableIntState mutableIntState3 = mutableIntState2;
                final MutableState mutableState23 = mutableState14;
                rememberedValue2 = new Function0() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda71
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LessonSheetsKt.LessonAddSheet$lambda$82$lambda$81$lambda$80$lambda$79(NoteDemoStep.this, z7, coroutineScope, mutableState12, mutableState23, mutableState21, mutableState19, mutableState20, mutableState22, mutableState13, mutableIntState3, mutableState6, mutableState7, mutableState8, mutableState9, mutableState10, workbenchState, function1, context, mutableState11);
                    }
                };
                composer3 = composer;
                composer3.updateRememberedValue(rememberedValue2);
            } else {
                composer3 = composer;
            }
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComponentsKt.SecondaryButton("添加表格+背景", testTag2, false, z6, (Function0) rememberedValue2, composer3, 6, 4);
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

    static final Unit LessonAddSheet$lambda$82$lambda$81$lambda$78$lambda$77(NoteDemoStep noteDemoStep, boolean z, CoroutineScope coroutineScope, MutableState mutableState, MutableState mutableState2, MutableState mutableState3, MutableState mutableState4, MutableState mutableState5, MutableState mutableState6, MutableState mutableState7, MutableIntState mutableIntState, MutableState mutableState8, MutableState mutableState9, MutableState mutableState10, MutableState mutableState11, MutableState mutableState12, WorkbenchState workbenchState, Function1 function1, Context context, MutableState mutableState13) {
        LessonAddSheet$addPages(noteDemoStep, z, coroutineScope, mutableState, mutableState2, mutableState3, mutableState4, mutableState5, mutableState6, mutableState7, mutableIntState, mutableState8, mutableState9, mutableState10, mutableState11, mutableState12, workbenchState, function1, context, mutableState13, false);
        return Unit.INSTANCE;
    }

    static final Unit LessonAddSheet$lambda$82$lambda$81$lambda$80$lambda$79(NoteDemoStep noteDemoStep, boolean z, CoroutineScope coroutineScope, MutableState mutableState, MutableState mutableState2, MutableState mutableState3, MutableState mutableState4, MutableState mutableState5, MutableState mutableState6, MutableState mutableState7, MutableIntState mutableIntState, MutableState mutableState8, MutableState mutableState9, MutableState mutableState10, MutableState mutableState11, MutableState mutableState12, WorkbenchState workbenchState, Function1 function1, Context context, MutableState mutableState13) {
        LessonAddSheet$addPages(noteDemoStep, z, coroutineScope, mutableState, mutableState2, mutableState3, mutableState4, mutableState5, mutableState6, mutableState7, mutableIntState, mutableState8, mutableState9, mutableState10, mutableState11, mutableState12, workbenchState, function1, context, mutableState13, true);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static final Unit LessonAddSheet$lambda$114(String str, final boolean z, final MutableState mutableState, boolean z2, final MutableIntState mutableIntState, final MutableState mutableState2, final MutableState mutableState3, final NoteDemoStep noteDemoStep, MutableState mutableState4, final Function1 function1, final MutableState mutableState5, final MutableState mutableState6, final WorkbenchState workbenchState, final EditorDraft editorDraft, final ManagedActivityResultLauncher managedActivityResultLauncher, boolean z3, Context context, ManagedActivityResultLauncher managedActivityResultLauncher2, final MutableState mutableState7, final MutableState mutableState8, final MutableState mutableState9, final MutableState mutableState10, final MutableState mutableState11, ColumnScope SheetFrame, Composer composer, int i) {
        String str2;
        Object obj;
        String str3;
        String str4;
        int i2;
        NoteDemoStep noteDemoStep2;
        Composer composer2;
        String str5;
        String str6;
        Intrinsics.checkNotNullParameter(SheetFrame, "$this$SheetFrame");
        ComposerKt.sourceInformation(composer, "C173@9175L57,174@9337L155,174@9287L244,182@9540L363,187@9912L323,191@10244L930,208@11232L22,208@11183L803:LessonSheets.kt#l1jo0e");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(378505555, i, -1, "com.example.xie.workbench.lesson.LessonAddSheet.<anonymous> (LessonSheets.kt:173)");
            }
            InfiniteTransition rememberInfiniteTransition = InfiniteTransitionKt.rememberInfiniteTransition("lesson_size_warning", composer, 6, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1328375250, "CC(remember):LessonSheets.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda73
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return LessonSheetsKt.LessonAddSheet$lambda$114$lambda$84$lambda$83((KeyframesSpec.KeyframesSpecConfig) obj2);
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            final State<Float> animateFloat = InfiniteTransitionKt.animateFloat(rememberInfiniteTransition, 1.0f, 1.0f, AnimationSpecKt.m801infiniteRepeatable9IiC70o$default(AnimationSpecKt.keyframes((Function1) rememberedValue), null, 0L, 6, null), "lesson_size_warning_alpha", composer, InfiniteTransition.$stable | 25008 | (InfiniteRepeatableSpec.$stable << 9), 0);
            Arrangement.HorizontalOrVertical m1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C0747Dp.m8149constructorimpl(4.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(m1317spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer, 6);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, companion);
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
            ComposerKt.sourceInformationMarkerStart(composer, -883693524, "C183@9648L10,183@9611L59,184@9759L28,185@9842L10,184@9683L210:LessonSheets.kt#l1jo0e");
            LocalizedUiKt.m8673UiTextIbK3jfQ("格子区域尺寸", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getTitleSmall(), false, composer, 6, 0, 196606);
            Modifier testTag = TestTagKt.testTag(Modifier.INSTANCE, "lesson_import_size_warning");
            ComposerKt.sourceInformationMarkerStart(composer, 1911160889, "CC(remember):LessonSheets.kt#9igjgp");
            boolean changed = composer.changed(animateFloat);
            Object rememberedValue2 = composer.rememberedValue();
            if (changed || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function1() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda75
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return LessonSheetsKt.LessonAddSheet$lambda$114$lambda$88$lambda$87$lambda$86(State.this, (GraphicsLayerScope) obj2);
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            LocalizedUiKt.m8673UiTextIbK3jfQ("（不含白边）", GraphicsLayerModifierKt.graphicsLayer(testTag, (Function1) rememberedValue2), CloudColors.INSTANCE.m8565getRed0d7_KjU(), 0L, null, FontWeight.INSTANCE.getBold(), null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodySmall(), false, composer, 196998, 0, 196568);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            Arrangement.HorizontalOrVertical m1317spacedBy0680j_42 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C0747Dp.m8149constructorimpl(12.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier.Companion companion2 = Modifier.INSTANCE;
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(m1317spacedBy0680j_42, Alignment.INSTANCE.getTop(), composer, 6);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer, companion2);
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
            ComposerKt.sourceInformationMarkerStart(composer, -776560446, "C188@10007L14,188@9983L113,189@10134L15,189@10109L116:LessonSheets.kt#l1jo0e");
            String LessonAddSheet$lambda$8 = LessonAddSheet$lambda$8(mutableState2);
            ComposerKt.sourceInformationMarkerStart(composer, -2103259779, "CC(remember):LessonSheets.kt#9igjgp");
            boolean changed2 = composer.changed(mutableState2);
            Object rememberedValue3 = composer.rememberedValue();
            if (changed2 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function1() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda76
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return LessonSheetsKt.LessonAddSheet$lambda$114$lambda$93$lambda$90$lambda$89(MutableState.this, (String) obj2);
                    }
                };
                composer.updateRememberedValue(rememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.NumberField("宽", LessonAddSheet$lambda$8, (Function1) rememberedValue3, TestTagKt.testTag(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), "lesson_import_width"), "mm", null, z, composer, 24582, 32);
            String LessonAddSheet$lambda$13 = LessonAddSheet$lambda$13(mutableState3);
            ComposerKt.sourceInformationMarkerStart(composer, -2103255714, "CC(remember):LessonSheets.kt#9igjgp");
            boolean changed3 = composer.changed(mutableState3);
            Object rememberedValue4 = composer.rememberedValue();
            if (changed3 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = new Function1() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda77
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return LessonSheetsKt.LessonAddSheet$lambda$114$lambda$93$lambda$92$lambda$91(MutableState.this, (String) obj2);
                    }
                };
                composer.updateRememberedValue(rememberedValue4);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.NumberField("高", LessonAddSheet$lambda$13, (Function1) rememberedValue4, TestTagKt.testTag(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), "lesson_import_height"), "mm", null, z, composer, 24582, 32);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            Arrangement.HorizontalOrVertical m1317spacedBy0680j_43 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C0747Dp.m8149constructorimpl(12.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier.Companion companion3 = Modifier.INSTANCE;
            MeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(m1317spacedBy0680j_43, Alignment.INSTANCE.getTop(), composer, 6);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier3 = ComposedModifierKt.materializeModifier(composer, companion3);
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
            Composer m4636constructorimpl3 = Updater.m4636constructorimpl(composer);
            Updater.m4644setimpl(m4636constructorimpl3, rowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(m4636constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(m4636constructorimpl3, Integer.valueOf(hashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(m4636constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(m4636constructorimpl3, materializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -452542150, "C192@10413L615,192@10315L713,206@11152L11,206@11041L123:LessonSheets.kt#l1jo0e");
            Modifier testTag2 = TestTagKt.testTag(RowScope.weight$default(rowScopeInstance2, Modifier.INSTANCE, 1.6f, false, 2, null), "lesson_pick_image");
            ComposerKt.sourceInformationMarkerStart(composer, -1122973889, "CC(remember):LessonSheets.kt#9igjgp");
            final MutableState mutableState12 = mutableState4;
            boolean changedInstance = composer.changedInstance(noteDemoStep) | composer.changed(mutableState12) | composer.changed(function1) | composer.changed(mutableState5) | composer.changed(mutableState6) | composer.changedInstance(workbenchState) | composer.changedInstance(editorDraft) | composer.changedInstance(managedActivityResultLauncher);
            Object rememberedValue5 = composer.rememberedValue();
            if (changedInstance || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                str2 = "C101@5233L9:Row.kt#2w3rfo";
                str3 = "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh";
                str4 = "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo";
                i2 = 1456264949;
                obj = new Function0() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda78
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LessonSheetsKt.LessonAddSheet$lambda$114$lambda$97$lambda$95$lambda$94(NoteDemoStep.this, workbenchState, editorDraft, managedActivityResultLauncher, mutableState12, function1, mutableState5, mutableState6, mutableState7);
                    }
                };
                noteDemoStep2 = noteDemoStep;
                mutableState12 = mutableState12;
                composer.updateRememberedValue(obj);
            } else {
                str2 = "C101@5233L9:Row.kt#2w3rfo";
                str4 = "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo";
                noteDemoStep2 = noteDemoStep;
                obj = rememberedValue5;
                i2 = 1456264949;
                str3 = "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh";
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.SecondaryButton("选择图片 / PDF", testTag2, false, z, (Function0) obj, composer, 6, 4);
            Modifier testTag3 = TestTagKt.testTag(RowScope.weight$default(rowScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null), "lesson_take_photo");
            boolean z4 = z && z3;
            ComposerKt.sourceInformationMarkerStart(composer, -1122950845, "CC(remember):LessonSheets.kt#9igjgp");
            boolean changedInstance2 = composer.changedInstance(noteDemoStep2) | composer.changed(z) | composer.changed(z3) | composer.changedInstance(context) | composer.changed(mutableState5) | composer.changed(function1) | composer.changed(mutableState12) | composer.changed(mutableState6) | composer.changedInstance(managedActivityResultLauncher2);
            LessonSheetsKt$LessonAddSheet$8$3$2$1 rememberedValue6 = composer.rememberedValue();
            if (changedInstance2 || rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                composer2 = composer;
                rememberedValue6 = new LessonSheetsKt$LessonAddSheet$8$3$2$1(noteDemoStep2, z, z3, context, managedActivityResultLauncher2, mutableState5, mutableState7, function1, mutableState12, mutableState6);
                composer2.updateRememberedValue(rememberedValue6);
            } else {
                composer2 = composer;
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            Composer composer3 = composer2;
            ComponentsKt.SecondaryButton("拍照", testTag3, false, z4, (Function0) ((KFunction) rememberedValue6), composer3, 6, 4);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            float f = 0.0f;
            Object obj2 = null;
            Modifier noteDemoTarget = NoteDemoControlsKt.noteDemoTarget(SelectableGroupKt.selectableGroup(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null)), "导入方式", composer3, 54);
            ComposerKt.sourceInformationMarkerStart(composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            int i3 = 0;
            MeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer3, 0);
            ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, str3);
            int hashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
            CompositionLocalMap currentCompositionLocalMap4 = composer3.getCurrentCompositionLocalMap();
            Modifier materializeModifier4 = ComposedModifierKt.materializeModifier(composer3, noteDemoTarget);
            Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer3.startReusableNode();
            if (composer3.getInserting()) {
                composer3.createNode(constructor4);
            } else {
                composer3.useNode();
            }
            Composer m4636constructorimpl4 = Updater.m4636constructorimpl(composer3);
            Updater.m4644setimpl(m4636constructorimpl4, columnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(m4636constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(m4636constructorimpl4, Integer.valueOf(hashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(m4636constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(m4636constructorimpl4, materializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer3, -329411077, "C209@11305L10,209@11270L57:LessonSheets.kt#l1jo0e");
            String str7 = str3;
            int i4 = -553112988;
            String str8 = "CC(remember):LessonSheets.kt#9igjgp";
            String str9 = str2;
            int i5 = i2;
            int i6 = 844473419;
            LocalizedUiKt.m8673UiTextIbK3jfQ("导入方式", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer3, MaterialTheme.$stable).getTitleSmall(), false, composer3, 6, 0, 196606);
            Composer composer4 = composer3;
            composer4.startReplaceGroup(-149171326);
            ComposerKt.sourceInformation(composer4, "*213@11664L24,212@11474L488");
            char c = 2;
            for (Pair pair : CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.m451to(false, "新建"), TuplesKt.m451to(true, "追加页面")})) {
                final boolean booleanValue = ((Boolean) pair.component1()).booleanValue();
                String str10 = (String) pair.component2();
                int i7 = i6;
                boolean z5 = LessonAddSheet$lambda$2(mutableState8) == booleanValue ? 1 : i3;
                Modifier testTag4 = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, f, 1, obj2), booleanValue ? "lesson_import_append" : "lesson_import_new");
                Role m7361boximpl = Role.m7361boximpl(Role.INSTANCE.m7373getRadioButtono7Vup1c());
                ComposerKt.sourceInformationMarkerStart(composer4, -149161570, str8);
                boolean changed4 = composer4.changed(mutableState8) | composer4.changed(booleanValue);
                Object rememberedValue7 = composer4.rememberedValue();
                if (changed4 || rememberedValue7 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue7 = new Function0() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda80
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return LessonSheetsKt.LessonAddSheet$lambda$114$lambda$101$lambda$99$lambda$98(booleanValue, mutableState8);
                        }
                    };
                    composer4.updateRememberedValue(rememberedValue7);
                }
                ComposerKt.sourceInformationMarkerEnd(composer4);
                String str11 = str8;
                int i8 = i4;
                String str12 = str7;
                Modifier m1722selectableoSLSa3U$default = SelectableKt.m1722selectableoSLSa3U$default(testTag4, z5, z, m7361boximpl, null, (Function0) rememberedValue7, 8, null);
                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                String str13 = str4;
                ComposerKt.sourceInformationMarkerStart(composer4, i7, str13);
                MeasurePolicy rowMeasurePolicy3 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer4, 48);
                ComposerKt.sourceInformationMarkerStart(composer4, -1159599143, str12);
                int hashCode5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer4, 0));
                CompositionLocalMap currentCompositionLocalMap5 = composer4.getCurrentCompositionLocalMap();
                Modifier materializeModifier5 = ComposedModifierKt.materializeModifier(composer4, m1722selectableoSLSa3U$default);
                Function0<ComposeUiNode> constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer4, i8, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composer4.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer4.startReusableNode();
                if (composer4.getInserting()) {
                    composer4.createNode(constructor5);
                } else {
                    composer4.useNode();
                }
                Composer m4636constructorimpl5 = Updater.m4636constructorimpl(composer4);
                Updater.m4644setimpl(m4636constructorimpl5, rowMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4644setimpl(m4636constructorimpl5, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4640initimpl(m4636constructorimpl5, Integer.valueOf(hashCode5), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4642reconcileimpl(m4636constructorimpl5, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4644setimpl(m4636constructorimpl5, materializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer4, 1456264949, str9);
                RowScopeInstance rowScopeInstance3 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer4, 1938465071, "C215@11781L86,216@11888L56:LessonSheets.kt#l1jo0e");
                RadioButtonKt.RadioButton(z5, null, SizeKt.m1493size3ABfNKs(Modifier.INSTANCE, C0747Dp.m8149constructorimpl(48.0f)), z, null, null, composer4, Videoio.CAP_PROP_XI_DECIMATION_VERTICAL, 48);
                CloudColors cloudColors = CloudColors.INSTANCE;
                str7 = str12;
                str4 = str13;
                i3 = 0;
                LocalizedUiKt.m8673UiTextIbK3jfQ(str10, null, z ? cloudColors.m8552getBlueStrong0d7_KjU() : cloudColors.m8559getMuted0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composer, 0, 0, 262138);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                c = 2;
                i5 = 1456264949;
                composer4 = composer;
                i6 = i7;
                i4 = i8;
                str8 = str11;
                f = 0.0f;
                obj2 = null;
            }
            String str14 = str8;
            int i9 = i6;
            int i10 = i5;
            Composer composer5 = composer4;
            char c2 = c;
            String str15 = str4;
            int i11 = i4;
            String str16 = str7;
            composer5.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer5);
            ComposerKt.sourceInformationMarkerEnd(composer5);
            composer5.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer5);
            ComposerKt.sourceInformationMarkerEnd(composer5);
            ComposerKt.sourceInformationMarkerEnd(composer5);
            if (str != null) {
                composer5.startReplaceGroup(1772699392);
                ComposerKt.sourceInformation(composer5, "221@12098L22,221@12033L87");
                Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                str5 = str14;
                ComposerKt.sourceInformationMarkerStart(composer5, -1328287031, str5);
                boolean changed5 = composer5.changed(mutableState);
                Object rememberedValue8 = composer5.rememberedValue();
                if (changed5 || rememberedValue8 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue8 = new Function0() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda81
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return LessonSheetsKt.LessonAddSheet$lambda$114$lambda$103$lambda$102(MutableState.this);
                        }
                    };
                    composer5.updateRememberedValue(rememberedValue8);
                }
                ComposerKt.sourceInformationMarkerEnd(composer5);
                ComponentsKt.SecondaryButton("调整照片", fillMaxWidth$default, false, z, (Function0) rememberedValue8, composer5, 54, 4);
                composer5.endReplaceGroup();
            } else {
                str5 = str14;
                if (LessonAddSheet$lambda$29(mutableState6) != null || z2) {
                    composer5.startReplaceGroup(1772860995);
                    ComposerKt.sourceInformation(composer5, "223@12228L10,223@12184L65,224@12262L260,228@12598L53,228@12535L117");
                    LocalizedUiKt.m8673UiTextIbK3jfQ("PDF页码（图片无需填写）", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer5, MaterialTheme.$stable).getBodySmall(), false, composer5, 6, 0, 196606);
                    Arrangement.HorizontalOrVertical m1317spacedBy0680j_44 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C0747Dp.m8149constructorimpl(12.0f));
                    ComposerKt.sourceInformationMarkerStart(composer5, i9, str15);
                    Modifier.Companion companion4 = Modifier.INSTANCE;
                    MeasurePolicy rowMeasurePolicy4 = RowKt.rowMeasurePolicy(m1317spacedBy0680j_44, Alignment.INSTANCE.getTop(), composer5, 6);
                    ComposerKt.sourceInformationMarkerStart(composer5, -1159599143, str16);
                    int hashCode6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer5, i3));
                    CompositionLocalMap currentCompositionLocalMap6 = composer5.getCurrentCompositionLocalMap();
                    Modifier materializeModifier6 = ComposedModifierKt.materializeModifier(composer5, companion4);
                    Function0<ComposeUiNode> constructor6 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composer5, i11, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!(composer5.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer5.startReusableNode();
                    if (composer5.getInserting()) {
                        composer5.createNode(constructor6);
                    } else {
                        composer5.useNode();
                    }
                    Composer m4636constructorimpl6 = Updater.m4636constructorimpl(composer5);
                    Updater.m4644setimpl(m4636constructorimpl6, rowMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4644setimpl(m4636constructorimpl6, currentCompositionLocalMap6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m4640initimpl(m4636constructorimpl6, Integer.valueOf(hashCode6), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m4642reconcileimpl(m4636constructorimpl6, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m4644setimpl(m4636constructorimpl6, materializeModifier6, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer5, i10, str9);
                    RowScopeInstance rowScopeInstance4 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer5, 1903207469, "C225@12363L14,225@12337L78,226@12457L13,226@12432L76:LessonSheets.kt#l1jo0e");
                    String LessonAddSheet$lambda$17 = LessonAddSheet$lambda$17(mutableState9);
                    ComposerKt.sourceInformationMarkerStart(composer5, 892678457, str5);
                    boolean changed6 = composer5.changed(mutableState9);
                    Object rememberedValue9 = composer5.rememberedValue();
                    if (changed6 || rememberedValue9 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue9 = new Function1() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda82
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj3) {
                                return LessonSheetsKt.LessonAddSheet$lambda$114$lambda$108$lambda$105$lambda$104(MutableState.this, (String) obj3);
                            }
                        };
                        composer5.updateRememberedValue(rememberedValue9);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer5);
                    ComponentsKt.NumberField("起始页", LessonAddSheet$lambda$17, (Function1) rememberedValue9, RowScope.weight$default(rowScopeInstance4, Modifier.INSTANCE, 1.0f, false, 2, null), null, null, z, composer5, 6, 48);
                    String LessonAddSheet$lambda$21 = LessonAddSheet$lambda$21(mutableState10);
                    ComposerKt.sourceInformationMarkerStart(composer5, 892681464, str5);
                    boolean changed7 = composer5.changed(mutableState10);
                    Object rememberedValue10 = composer5.rememberedValue();
                    if (changed7 || rememberedValue10 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue10 = new Function1() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda83
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj3) {
                                return LessonSheetsKt.LessonAddSheet$lambda$114$lambda$108$lambda$107$lambda$106(MutableState.this, (String) obj3);
                            }
                        };
                        composer5.updateRememberedValue(rememberedValue10);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer5);
                    ComponentsKt.NumberField("结束页", LessonAddSheet$lambda$21, (Function1) rememberedValue10, RowScope.weight$default(rowScopeInstance4, Modifier.INSTANCE, 1.0f, false, 2, null), null, null, z, composer5, 6, 48);
                    ComposerKt.sourceInformationMarkerEnd(composer5);
                    ComposerKt.sourceInformationMarkerEnd(composer5);
                    composer5.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer5);
                    ComposerKt.sourceInformationMarkerEnd(composer5);
                    ComposerKt.sourceInformationMarkerEnd(composer5);
                    String[] strArr = new String[4];
                    strArr[i3] = "0°";
                    strArr[1] = "90°";
                    strArr[c2] = "180°";
                    strArr[3] = "270°";
                    List listOf = CollectionsKt.listOf((Object[]) strArr);
                    String str17 = LessonAddSheet$lambda$25(mutableIntState) + "°";
                    ComposerKt.sourceInformationMarkerStart(composer5, -1328271000, str5);
                    boolean changed8 = composer5.changed(z) | composer5.changed(mutableIntState);
                    Object rememberedValue11 = composer5.rememberedValue();
                    if (changed8 || rememberedValue11 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue11 = new Function1() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda84
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj3) {
                                return LessonSheetsKt.LessonAddSheet$lambda$114$lambda$110$lambda$109(z, mutableIntState, (String) obj3);
                            }
                        };
                        composer5.updateRememberedValue(rememberedValue11);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer5);
                    ComponentsKt.ChoiceChips(listOf, str17, (Function1) rememberedValue11, null, false, composer5, 6, 24);
                    composer5 = composer5;
                } else {
                    composer5.startReplaceGroup(1760772111);
                }
                composer5.endReplaceGroup();
            }
            String LessonAddSheet$lambda$52 = LessonAddSheet$lambda$52(mutableState7);
            if (LessonAddSheet$lambda$52 == null) {
                composer5.startReplaceGroup(1773354173);
                composer5.endReplaceGroup();
                str6 = str5;
            } else {
                composer5.startReplaceGroup(1773354174);
                ComposerKt.sourceInformation(composer5, "*230@12716L10,230@12685L105");
                str6 = str5;
                LocalizedUiKt.m8673UiTextIbK3jfQ(LessonAddSheet$lambda$52, TestTagKt.testTag(Modifier.INSTANCE, "lesson_import_status"), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer5, MaterialTheme.$stable).getBodySmall(), false, composer, 48, 0, 196604);
                composer5 = composer;
                Unit unit = Unit.INSTANCE;
                composer5.endReplaceGroup();
                Unit unit2 = Unit.INSTANCE;
            }
            if (LessonAddSheet$lambda$55(mutableState11) != null) {
                composer5.startReplaceGroup(-1328263967);
                ComposerKt.sourceInformation(composer5, "231@12829L17,231@12818L46");
                ComposerKt.sourceInformationMarkerStart(composer5, -1328263644, str6);
                Object rememberedValue12 = composer5.rememberedValue();
                if (rememberedValue12 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue12 = new Function0() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda74
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return LessonSheetsKt.LessonAddSheet$lambda$114$lambda$113$lambda$112(MutableState.this);
                        }
                    };
                    composer5.updateRememberedValue(rememberedValue12);
                }
                ComposerKt.sourceInformationMarkerEnd(composer5);
                ButtonKt.TextButton((Function0) rememberedValue12, null, false, null, null, null, null, null, null, ComposableSingletons$LessonSheetsKt.INSTANCE.getLambda$702349924$app(), composer5, 805306374, Videoio.CAP_PROP_XI_DEBOUNCE_POL);
            } else {
                composer5.startReplaceGroup(1760772111);
            }
            composer5.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit LessonAddSheet$lambda$114$lambda$84$lambda$83(KeyframesSpec.KeyframesSpecConfig keyframes) {
        Intrinsics.checkNotNullParameter(keyframes, "$this$keyframes");
        keyframes.setDurationMillis(1200);
        Float valueOf = Float.valueOf(1.0f);
        keyframes.mo7at((KeyframesSpec.KeyframesSpecConfig) valueOf, 0);
        keyframes.mo7at((KeyframesSpec.KeyframesSpecConfig) valueOf, 599);
        Float valueOf2 = Float.valueOf(0.0f);
        keyframes.mo7at((KeyframesSpec.KeyframesSpecConfig) valueOf2, 600);
        keyframes.mo7at((KeyframesSpec.KeyframesSpecConfig) valueOf2, 1199);
        keyframes.mo7at((KeyframesSpec.KeyframesSpecConfig) valueOf, 1200);
        return Unit.INSTANCE;
    }

    static final Unit LessonAddSheet$lambda$114$lambda$88$lambda$87$lambda$86(State state, GraphicsLayerScope graphicsLayer) {
        Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
        graphicsLayer.setAlpha(LessonAddSheet$lambda$114$lambda$85(state));
        return Unit.INSTANCE;
    }

    static final Unit LessonAddSheet$lambda$114$lambda$93$lambda$90$lambda$89(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    static final Unit LessonAddSheet$lambda$114$lambda$93$lambda$92$lambda$91(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    static final Unit LessonAddSheet$lambda$114$lambda$97$lambda$95$lambda$94(NoteDemoStep noteDemoStep, WorkbenchState workbenchState, EditorDraft editorDraft, ManagedActivityResultLauncher managedActivityResultLauncher, MutableState mutableState, Function1 function1, MutableState mutableState2, MutableState mutableState3, MutableState mutableState4) {
        if (noteDemoStep != null) {
            return Unit.INSTANCE;
        }
        LessonAddSheet$lambda$50(mutableState, true);
        LessonAddSheet$syncRecovery(function1, mutableState, mutableState2, mutableState3);
        workbenchState.getSessionLog().record("教案导入", "打开图片 / PDF，已有 " + editorDraft.getLesson().getPages().size() + " 页");
        try {
            managedActivityResultLauncher.launch(new String[]{"image/*", "application/pdf"});
        } catch (RuntimeException e) {
            LessonAddSheet$lambda$50(mutableState, false);
            LessonAddSheet$syncRecovery(function1, mutableState, mutableState2, mutableState3);
            mutableState4.setValue("无法打开文件选择器，请重试");
            workbenchState.getSessionLog().record("教案导入异常", "文件选择器启动失败（" + e.getClass().getSimpleName() + "）");
        }
        return Unit.INSTANCE;
    }

    static final Unit LessonAddSheet$lambda$114$lambda$101$lambda$99$lambda$98(boolean z, MutableState mutableState) {
        LessonAddSheet$lambda$3(mutableState, z);
        return Unit.INSTANCE;
    }

    static final Unit LessonAddSheet$lambda$114$lambda$103$lambda$102(MutableState mutableState) {
        LessonAddSheet$lambda$46(mutableState, true);
        return Unit.INSTANCE;
    }

    static final Unit LessonAddSheet$lambda$114$lambda$108$lambda$105$lambda$104(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    static final Unit LessonAddSheet$lambda$114$lambda$108$lambda$107$lambda$106(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    static final Unit LessonAddSheet$lambda$114$lambda$110$lambda$109(boolean z, MutableIntState mutableIntState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (z) {
            mutableIntState.setIntValue(Integer.parseInt(StringsKt.removeSuffix(it, (CharSequence) "°")));
        }
        return Unit.INSTANCE;
    }

    static final Unit LessonAddSheet$lambda$114$lambda$113$lambda$112(MutableState mutableState) {
        Job LessonAddSheet$lambda$55 = LessonAddSheet$lambda$55(mutableState);
        if (LessonAddSheet$lambda$55 != null) {
            Job.DefaultImpls.cancel$default(LessonAddSheet$lambda$55, (CancellationException) null, 1, (Object) null);
        }
        return Unit.INSTANCE;
    }

    public static final void LessonPagesSheet(final WorkbenchState state, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(state, "state");
        Composer startRestartGroup = composer.startRestartGroup(1065486907);
        ComposerKt.sourceInformation(startRestartGroup, "C(LessonPagesSheet)N(state)238@13025L34,239@13100L22,239@13124L1958,239@13064L2018:LessonSheets.kt#l1jo0e");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(state) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1065486907, i2, -1, "com.example.xie.workbench.lesson.LessonPagesSheet (LessonSheets.kt:236)");
            }
            final EditorDraft editorDraft = (EditorDraft) MapsKt.getValue(state.getDrafts(), state.currentMode());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1730706045, "CC(remember):LessonSheets.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            final MutableState mutableState = (MutableState) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            String str = editorDraft.getMode().getLabel() + "页面";
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1730708433, "CC(remember):LessonSheets.kt#9igjgp");
            boolean changedInstance = startRestartGroup.changedInstance(state);
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (changedInstance || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda57
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LessonSheetsKt.LessonPagesSheet$lambda$120$lambda$119(WorkbenchState.this);
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            EditorSheetsKt.SheetFrame(str, (Function0) rememberedValue2, null, false, ComposableLambdaKt.rememberComposableLambda(1189541996, true, new Function3() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda68
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return LessonSheetsKt.LessonPagesSheet$lambda$145(EditorDraft.this, state, mutableState, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, startRestartGroup, 54), startRestartGroup, 24576, 12);
            if (LessonPagesSheet$lambda$117(mutableState)) {
                startRestartGroup.startReplaceGroup(1730772978);
                ComposerKt.sourceInformation(startRestartGroup, "262@15137L25,263@15235L163,264@15424L56,262@15172L37,262@15106L375");
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1730773620, "CC(remember):LessonSheets.kt#9igjgp");
                Object rememberedValue3 = startRestartGroup.rememberedValue();
                if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue3 = new Function0() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda79
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return LessonSheetsKt.LessonPagesSheet$lambda$147$lambda$146(MutableState.this);
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue3);
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                AndroidAlertDialog_androidKt.m2334AlertDialogOix01E0((Function0) rememberedValue3, ComposableLambdaKt.rememberComposableLambda(-1269888504, true, new Function2() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda90
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return LessonSheetsKt.LessonPagesSheet$lambda$151(WorkbenchState.this, editorDraft, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, startRestartGroup, 54), null, ComposableLambdaKt.rememberComposableLambda(-1704394102, true, new Function2() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda101
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return LessonSheetsKt.LessonPagesSheet$lambda$154(MutableState.this, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, startRestartGroup, 54), null, ComposableLambdaKt.rememberComposableLambda(-2138899700, true, new Function2() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda112
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return LessonSheetsKt.LessonPagesSheet$lambda$155(EditorDraft.this, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, startRestartGroup, 54), null, null, 0L, 0L, 0L, 0L, 0.0f, null, startRestartGroup, 199734, 0, 16340);
                startRestartGroup = startRestartGroup;
            } else {
                startRestartGroup.startReplaceGroup(2099356999);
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
            endRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda123
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return LessonSheetsKt.LessonPagesSheet$lambda$156(WorkbenchState.this, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean LessonPagesSheet$lambda$117(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void LessonPagesSheet$lambda$118(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    static final Unit LessonPagesSheet$lambda$120$lambda$119(WorkbenchState workbenchState) {
        workbenchState.setSheet(null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v37 */
    static final Unit LessonPagesSheet$lambda$145(final EditorDraft editorDraft, final WorkbenchState workbenchState, final MutableState mutableState, ColumnScope SheetFrame, Composer composer, int i) {
        Composer composer2 = composer;
        Intrinsics.checkNotNullParameter(SheetFrame, "$this$SheetFrame");
        ComposerKt.sourceInformation(composer2, "C245@13492L526,251@14027L314,255@14468L358,255@14350L476,259@14930L24,259@14835L119,260@15046L30,260@14963L113:LessonSheets.kt#l1jo0e");
        ?? r5 = 1;
        if (composer2.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1189541996, i, -1, "com.example.xie.workbench.lesson.LessonPagesSheet.<anonymous> (LessonSheets.kt:240)");
            }
            composer2.startReplaceGroup(688558678);
            ComposerKt.sourceInformation(composer2, "*241@13201L104,241@13361L112,241@13190L283");
            final int i2 = 0;
            for (Object obj : editorDraft.getLesson().getPages()) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                final LessonPage lessonPage = (LessonPage) obj;
                ComposerKt.sourceInformationMarkerStart(composer2, -1881461340, "CC(remember):LessonSheets.kt#9igjgp");
                boolean changedInstance = composer2.changedInstance(workbenchState) | composer2.changed(i2);
                Object rememberedValue = composer2.rememberedValue();
                if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function0() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda51
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return LessonSheetsKt.LessonPagesSheet$lambda$145$lambda$125$lambda$123$lambda$122(WorkbenchState.this, i2);
                        }
                    };
                    composer2.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ButtonKt.TextButton((Function0) rememberedValue, TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, r5, null), "lesson_go_page_" + i2), false, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-616931905, r5, new Function3() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda52
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj2, Object obj3, Object obj4) {
                        return LessonSheetsKt.LessonPagesSheet$lambda$145$lambda$125$lambda$124(i2, lessonPage, editorDraft, (RowScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                    }
                }, composer2, 54), composer, 805306368, Videoio.CAP_PROP_XI_DEBOUNCE_T0);
                composer2 = composer;
                i2 = i3;
                r5 = 1;
            }
            composer2.endReplaceGroup();
            Arrangement.HorizontalOrVertical m1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C0747Dp.m8149constructorimpl(12.0f));
            ComposerKt.sourceInformationMarkerStart(composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(m1317spacedBy0680j_4, Alignment.INSTANCE.getTop(), composer2, 6);
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer2, companion);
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
            ComposerKt.sourceInformationMarkerStart(composer2, 989438622, "C246@13639L83,246@13563L159,247@13855L153,247@13735L273:LessonSheets.kt#l1jo0e");
            Modifier testTag = TestTagKt.testTag(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), "lesson_append_page");
            ComposerKt.sourceInformationMarkerStart(composer2, -1907743205, "CC(remember):LessonSheets.kt#9igjgp");
            boolean changedInstance2 = composer2.changedInstance(workbenchState) | composer2.changedInstance(editorDraft);
            Object rememberedValue2 = composer2.rememberedValue();
            if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda53
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LessonSheetsKt.LessonPagesSheet$lambda$145$lambda$131$lambda$127$lambda$126(WorkbenchState.this, editorDraft);
                    }
                };
                composer2.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComponentsKt.SecondaryButton("添加下一页", testTag, false, false, (Function0) rememberedValue2, composer2, 6, 12);
            Modifier testTag2 = TestTagKt.testTag(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), "lesson_duplicate_page");
            boolean z = editorDraft.getLesson().getPages().size() < 100;
            ComposerKt.sourceInformationMarkerStart(composer2, -1907736223, "CC(remember):LessonSheets.kt#9igjgp");
            boolean changedInstance3 = composer2.changedInstance(workbenchState);
            Object rememberedValue3 = composer2.rememberedValue();
            if (changedInstance3 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function0() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda54
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LessonSheetsKt.LessonPagesSheet$lambda$145$lambda$131$lambda$130$lambda$129(WorkbenchState.this);
                    }
                };
                composer2.updateRememberedValue(rememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComponentsKt.SecondaryButton("复制当前页", testTag2, false, z, (Function0) rememberedValue3, composer2, 6, 4);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            Arrangement.HorizontalOrVertical m1317spacedBy0680j_42 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C0747Dp.m8149constructorimpl(12.0f));
            ComposerKt.sourceInformationMarkerStart(composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier.Companion companion2 = Modifier.INSTANCE;
            MeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(m1317spacedBy0680j_42, Alignment.INSTANCE.getTop(), composer2, 6);
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer2, companion2);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer2.startReusableNode();
            if (composer2.getInserting()) {
                composer2.createNode(constructor2);
            } else {
                composer2.useNode();
            }
            Composer m4636constructorimpl2 = Updater.m4636constructorimpl(composer2);
            Updater.m4644setimpl(m4636constructorimpl2, rowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(m4636constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(m4636constructorimpl2, Integer.valueOf(hashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(m4636constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(m4636constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer2, 551003433, "C252@14167L28,252@14098L97,253@14304L27,253@14208L123:LessonSheets.kt#l1jo0e");
            Modifier weight$default = RowScope.weight$default(rowScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null);
            boolean z2 = editorDraft.getPage() > 0;
            ComposerKt.sourceInformationMarkerStart(composer2, 1957438957, "CC(remember):LessonSheets.kt#9igjgp");
            boolean changedInstance4 = composer2.changedInstance(workbenchState);
            Object rememberedValue4 = composer2.rememberedValue();
            if (changedInstance4 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = new Function0() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda55
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LessonSheetsKt.LessonPagesSheet$lambda$145$lambda$136$lambda$133$lambda$132(WorkbenchState.this);
                    }
                };
                composer2.updateRememberedValue(rememberedValue4);
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComponentsKt.SecondaryButton("前移", weight$default, false, z2, (Function0) rememberedValue4, composer2, 6, 4);
            Composer composer3 = composer2;
            Modifier weight$default2 = RowScope.weight$default(rowScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null);
            boolean z3 = editorDraft.getPage() < CollectionsKt.getLastIndex(editorDraft.getLesson().getPages());
            ComposerKt.sourceInformationMarkerStart(composer3, 1957443340, "CC(remember):LessonSheets.kt#9igjgp");
            boolean changedInstance5 = composer3.changedInstance(workbenchState);
            Object rememberedValue5 = composer3.rememberedValue();
            if (changedInstance5 || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                rememberedValue5 = new Function0() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda56
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LessonSheetsKt.LessonPagesSheet$lambda$145$lambda$136$lambda$135$lambda$134(WorkbenchState.this);
                    }
                };
                composer3.updateRememberedValue(rememberedValue5);
            }
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComponentsKt.SecondaryButton("后移", weight$default2, false, z3, (Function0) rememberedValue5, composer, 6, 4);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            Modifier testTag3 = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "lesson_blank_page");
            boolean z4 = editorDraft.getLesson().getPages().size() < 100;
            ComposerKt.sourceInformationMarkerStart(composer, 688600786, "CC(remember):LessonSheets.kt#9igjgp");
            boolean changedInstance6 = composer.changedInstance(editorDraft) | composer.changedInstance(workbenchState);
            Object rememberedValue6 = composer.rememberedValue();
            if (changedInstance6 || rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                rememberedValue6 = new Function0() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda58
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LessonSheetsKt.LessonPagesSheet$lambda$145$lambda$140$lambda$139(EditorDraft.this, workbenchState);
                    }
                };
                composer.updateRememberedValue(rememberedValue6);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.SecondaryButton("空白页", testTag3, false, z4, (Function0) rememberedValue6, composer, 54, 4);
            Modifier testTag4 = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "lesson_delete_page");
            ComposerKt.sourceInformationMarkerStart(composer, 688615236, "CC(remember):LessonSheets.kt#9igjgp");
            Object rememberedValue7 = composer.rememberedValue();
            if (rememberedValue7 == Composer.INSTANCE.getEmpty()) {
                rememberedValue7 = new Function0() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda59
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LessonSheetsKt.LessonPagesSheet$lambda$145$lambda$142$lambda$141(MutableState.this);
                    }
                };
                composer.updateRememberedValue(rememberedValue7);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.SecondaryButton("删除当前页", testTag4, true, false, (Function0) rememberedValue7, composer, 25014, 8);
            Modifier testTag5 = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "lesson_page_parameters");
            ComposerKt.sourceInformationMarkerStart(composer, 688618954, "CC(remember):LessonSheets.kt#9igjgp");
            boolean changedInstance7 = composer.changedInstance(workbenchState);
            Object rememberedValue8 = composer.rememberedValue();
            if (changedInstance7 || rememberedValue8 == Composer.INSTANCE.getEmpty()) {
                rememberedValue8 = new Function0() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda60
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LessonSheetsKt.LessonPagesSheet$lambda$145$lambda$144$lambda$143(WorkbenchState.this);
                    }
                };
                composer.updateRememberedValue(rememberedValue8);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.SecondaryButton("页面参数", testTag5, false, false, (Function0) rememberedValue8, composer, 54, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit LessonPagesSheet$lambda$145$lambda$125$lambda$123$lambda$122(WorkbenchState workbenchState, final int i) {
        workbenchState.updateDraft(workbenchState.currentMode(), new Function1() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda98
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LessonSheetsKt.m306xc5403083(i, (EditorDraft) obj);
            }
        });
        workbenchState.setSheet(null);
        return Unit.INSTANCE;
    }

    /* renamed from: LessonPagesSheet$lambda$145$lambda$125$lambda$123$lambda$122$lambda$121 */
    static final EditorDraft m306xc5403083(int i, EditorDraft it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return LessonDocumentKt.lessonTarget$default(it, null, i, null, 1, null);
    }

    static final Unit LessonPagesSheet$lambda$145$lambda$125$lambda$124(int i, LessonPage lessonPage, EditorDraft editorDraft, RowScope TextButton, Composer composer, int i2) {
        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
        ComposerKt.sourceInformation(composer, "C242@13379L80:LessonSheets.kt#l1jo0e");
        if (!composer.shouldExecute((i2 & 17) != 16, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-616931905, i2, -1, "com.example.xie.workbench.lesson.LessonPagesSheet.<anonymous>.<anonymous>.<anonymous> (LessonSheets.kt:242)");
            }
            LocalizedUiKt.m8673UiTextIbK3jfQ((i + 1) + ". " + lessonPage.getName() + (i == editorDraft.getPage() ? " · 当前" : ""), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 2, 0, null, null, false, composer, 0, 3072, 253950);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit LessonPagesSheet$lambda$145$lambda$131$lambda$127$lambda$126(WorkbenchState workbenchState, EditorDraft editorDraft) {
        workbenchState.setSheet(editorDraft.getMode() == CreationMode.TABLE ? "tableAppend" : "lessonAppend");
        return Unit.INSTANCE;
    }

    static final Unit LessonPagesSheet$lambda$145$lambda$131$lambda$130$lambda$129(WorkbenchState workbenchState) {
        workbenchState.updateDraft(workbenchState.currentMode(), new Function1() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda72
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LessonSheetsKt.m307x8ae22884((EditorDraft) obj);
            }
        });
        workbenchState.setSheet(null);
        return Unit.INSTANCE;
    }

    /* renamed from: LessonPagesSheet$lambda$145$lambda$131$lambda$130$lambda$129$lambda$128 */
    static final EditorDraft m307x8ae22884(EditorDraft it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return LessonDocumentKt.lessonTarget$default(it, it.getLesson().duplicate(it.getPage()), it.getPage() + 1, null, 4, null);
    }

    static final Unit LessonPagesSheet$lambda$145$lambda$136$lambda$133$lambda$132(WorkbenchState workbenchState) {
        moveLessonPage(workbenchState, -1);
        return Unit.INSTANCE;
    }

    static final Unit LessonPagesSheet$lambda$145$lambda$136$lambda$135$lambda$134(WorkbenchState workbenchState) {
        moveLessonPage(workbenchState, 1);
        return Unit.INSTANCE;
    }

    static final Unit LessonPagesSheet$lambda$145$lambda$140$lambda$139(EditorDraft editorDraft, WorkbenchState workbenchState) {
        final List mutableList = CollectionsKt.toMutableList((Collection) editorDraft.getLesson().getPages());
        mutableList.add(editorDraft.getPage() + 1, new LessonPage(null, editorDraft.getMode().getLabel() + "页", editorDraft.getParameters().getWidth(), editorDraft.getParameters().getHeight(), null, 0.0f, null, false, null, 0, PointerIconCompat.TYPE_VERTICAL_TEXT, null));
        workbenchState.updateDraft(workbenchState.currentMode(), new Function1() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda118
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LessonSheetsKt.LessonPagesSheet$lambda$145$lambda$140$lambda$139$lambda$138(mutableList, (EditorDraft) obj);
            }
        });
        workbenchState.setSheet(null);
        return Unit.INSTANCE;
    }

    static final EditorDraft LessonPagesSheet$lambda$145$lambda$140$lambda$139$lambda$138(List list, EditorDraft it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return LessonDocumentKt.lessonTarget$default(it, LessonDocument.copy$default(it.getLesson(), list, null, null, null, null, 28, null), it.getPage() + 1, null, 4, null);
    }

    static final Unit LessonPagesSheet$lambda$145$lambda$142$lambda$141(MutableState mutableState) {
        LessonPagesSheet$lambda$118(mutableState, true);
        return Unit.INSTANCE;
    }

    static final Unit LessonPagesSheet$lambda$145$lambda$144$lambda$143(WorkbenchState workbenchState) {
        workbenchState.setSheet("parameters");
        return Unit.INSTANCE;
    }

    static final Unit LessonPagesSheet$lambda$147$lambda$146(MutableState mutableState) {
        LessonPagesSheet$lambda$118(mutableState, false);
        return Unit.INSTANCE;
    }

    static final Unit LessonPagesSheet$lambda$155(EditorDraft editorDraft, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C262@15174L33:LessonSheets.kt#l1jo0e");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2138899700, i, -1, "com.example.xie.workbench.lesson.LessonPagesSheet.<anonymous> (LessonSheets.kt:262)");
            }
            LocalizedUiKt.m8673UiTextIbK3jfQ("删除当前" + editorDraft.getMode().getLabel() + "页？", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit LessonPagesSheet$lambda$151(final WorkbenchState workbenchState, final EditorDraft editorDraft, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C263@15248L132,263@15237L159:LessonSheets.kt#l1jo0e");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1269888504, i, -1, "com.example.xie.workbench.lesson.LessonPagesSheet.<anonymous> (LessonSheets.kt:263)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, -592139732, "CC(remember):LessonSheets.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(workbenchState) | composer.changedInstance(editorDraft);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda46
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LessonSheetsKt.LessonPagesSheet$lambda$151$lambda$150$lambda$149(WorkbenchState.this, editorDraft);
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonKt.TextButton((Function0) rememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$LessonSheetsKt.INSTANCE.m8666getLambda$1289254715$app(), composer, 805306368, Videoio.CAP_PROP_XI_DEBOUNCE_POL);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit LessonPagesSheet$lambda$151$lambda$150$lambda$149(WorkbenchState workbenchState, final EditorDraft editorDraft) {
        workbenchState.updateDraft(workbenchState.currentMode(), new Function1() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda94
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LessonSheetsKt.LessonPagesSheet$lambda$151$lambda$150$lambda$149$lambda$148(EditorDraft.this, (EditorDraft) obj);
            }
        });
        workbenchState.setSheet(null);
        return Unit.INSTANCE;
    }

    static final EditorDraft LessonPagesSheet$lambda$151$lambda$150$lambda$149$lambda$148(EditorDraft editorDraft, EditorDraft it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return LessonDocumentKt.lessonTarget$default(it, it.getLesson().delete(it.getPage(), editorDraft.getMode().getLabel() + "页"), 0, null, 6, null);
    }

    static final Unit LessonPagesSheet$lambda$154(final MutableState mutableState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C264@15437L25,264@15426L52:LessonSheets.kt#l1jo0e");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1704394102, i, -1, "com.example.xie.workbench.lesson.LessonPagesSheet.<anonymous> (LessonSheets.kt:264)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, -1540191805, "CC(remember):LessonSheets.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda93
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LessonSheetsKt.LessonPagesSheet$lambda$154$lambda$153$lambda$152(MutableState.this);
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonKt.TextButton((Function0) rememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$LessonSheetsKt.INSTANCE.m8667getLambda$1723760313$app(), composer, 805306374, Videoio.CAP_PROP_XI_DEBOUNCE_POL);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit LessonPagesSheet$lambda$154$lambda$153$lambda$152(MutableState mutableState) {
        LessonPagesSheet$lambda$118(mutableState, false);
        return Unit.INSTANCE;
    }

    private static final void moveLessonPage(WorkbenchState workbenchState, final int i) {
        workbenchState.updateDraft(workbenchState.currentMode(), new Function1() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda115
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LessonSheetsKt.moveLessonPage$lambda$157(i, (EditorDraft) obj);
            }
        });
    }

    static final EditorDraft moveLessonPage$lambda$157(int i, EditorDraft d) {
        Intrinsics.checkNotNullParameter(d, "d");
        List mutableList = CollectionsKt.toMutableList((Collection) d.getLesson().getPages());
        Collections.swap(mutableList, d.getPage(), d.getPage() + i);
        return LessonDocumentKt.lessonTarget$default(d, LessonDocument.copy$default(d.getLesson(), mutableList, null, null, null, null, 30, null), d.getPage() + i, null, 4, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:131:0x0477 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:135:0x04a6  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x04bf  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0541  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x04aa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LessonElementSheet(final com.example.xie.workbench.WorkbenchState r34, androidx.compose.runtime.Composer r35, final int r36) {
        /*
            Method dump skipped, instructions count: 1371
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.lesson.LessonSheetsKt.LessonElementSheet(com.example.xie.workbench.WorkbenchState, androidx.compose.runtime.Composer, int):void");
    }

    private static final String LessonElementSheet$lambda$161(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final String LessonElementSheet$lambda$165(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final String LessonElementSheet$lambda$169(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final String LessonElementSheet$lambda$173(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final String LessonElementSheet$lambda$177(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final String LessonElementSheet$lambda$181(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final boolean LessonElementSheet$lambda$185(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void LessonElementSheet$lambda$186(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final String LessonElementSheet$lambda$189(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final String LessonElementSheet$lambda$193(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final String LessonElementSheet$lambda$197(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    static final Unit LessonElementSheet$lambda$200$lambda$199(WorkbenchState workbenchState) {
        workbenchState.setSheet(null);
        return Unit.INSTANCE;
    }

    static final Unit LessonElementSheet$lambda$205(final boolean z, final WorkbenchState workbenchState, final LessonElement lessonElement, final boolean z2, final Float f, final Float f2, final Float f3, final Float f4, final Integer num, final Float f5, final MutableState mutableState, final Integer num2, final Float f6, final Float f7, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C303@18834L867,303@18741L960:LessonSheets.kt#l1jo0e");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(150320326, i, -1, "com.example.xie.workbench.lesson.LessonElementSheet.<anonymous> (LessonSheets.kt:303)");
            }
            Modifier testTag = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "lesson_save_element");
            ComposerKt.sourceInformationMarkerStart(composer, -1571050615, "CC(remember):LessonSheets.kt#9igjgp");
            boolean changed = composer.changed(z) | composer.changedInstance(workbenchState) | composer.changedInstance(lessonElement) | composer.changed(z2) | composer.changed(f) | composer.changed(f2) | composer.changed(f3) | composer.changed(f4) | composer.changed(num) | composer.changed(f5) | composer.changed(mutableState) | composer.changed(num2) | composer.changed(f6) | composer.changed(f7);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                Function0 function0 = new Function0() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda105
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LessonSheetsKt.LessonElementSheet$lambda$205$lambda$204$lambda$203(z, workbenchState, lessonElement, z2, f, f2, f3, f4, num, f5, num2, f6, f7, mutableState);
                    }
                };
                composer.updateRememberedValue(function0);
                rememberedValue = function0;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.PrimaryButton("确定", testTag, z, null, (Function0) rememberedValue, composer, 54, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit LessonElementSheet$lambda$205$lambda$204$lambda$203(boolean z, WorkbenchState workbenchState, final LessonElement lessonElement, final boolean z2, final Float f, final Float f2, final Float f3, final Float f4, final Integer num, final Float f5, final Integer num2, final Float f6, final Float f7, final MutableState mutableState) {
        if (!z) {
            return Unit.INSTANCE;
        }
        LessonDocumentKt.updateLesson(workbenchState, new Function1() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda117
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LessonSheetsKt.LessonElementSheet$lambda$205$lambda$204$lambda$203$lambda$202(LessonElement.this, z2, f, f2, f3, f4, num, f5, num2, f6, f7, mutableState, (LessonDocument) obj);
            }
        });
        workbenchState.setSheet(null);
        return Unit.INSTANCE;
    }

    static final LessonDocument LessonElementSheet$lambda$205$lambda$204$lambda$203$lambda$202(LessonElement lessonElement, final boolean z, final Float f, final Float f2, final Float f3, final Float f4, final Integer num, final Float f5, final Integer num2, final Float f6, final Float f7, final MutableState mutableState, LessonDocument book) {
        Intrinsics.checkNotNullParameter(book, "book");
        return book.replaceElement(lessonElement.getId(), new Function1() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda103
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LessonSheetsKt.m297x277e8da1(z, f, f2, f3, f4, num, f5, num2, f6, f7, mutableState, (LessonElement) obj);
            }
        });
    }

    /* renamed from: LessonElementSheet$lambda$205$lambda$204$lambda$203$lambda$202$lambda$201 */
    static final LessonElement m297x277e8da1(boolean z, Float f, Float f2, Float f3, Float f4, Integer num, Float f5, Integer num2, Float f6, Float f7, MutableState mutableState, LessonElement lessonElement) {
        int intValue;
        EditorDraft copy;
        LessonElement e = lessonElement;
        Intrinsics.checkNotNullParameter(e, "e");
        if (!z) {
            if (f == null) {
                throw new IllegalArgumentException("Required value was null.".toString());
            }
            float floatValue = f.floatValue();
            if (f2 == null) {
                throw new IllegalArgumentException("Required value was null.".toString());
            }
            float floatValue2 = f2.floatValue();
            if (f3 == null) {
                throw new IllegalArgumentException("Required value was null.".toString());
            }
            float floatValue3 = f3.floatValue();
            if (f4 == null) {
                throw new IllegalArgumentException("Required value was null.".toString());
            }
            float floatValue4 = f4.floatValue();
            if (num == null) {
                throw new IllegalArgumentException("Required value was null.".toString());
            }
            int intValue2 = num.intValue();
            if (f5 != null) {
                e = LessonElement.copy$default(e, null, floatValue, floatValue2, floatValue3, floatValue4, 0, 0, 0, 0, intValue2, f5.floatValue(), false, null, null, null, null, null, 0, 260577, null);
            } else {
                throw new IllegalArgumentException("Required value was null.".toString());
            }
        }
        LessonElement lessonElement2 = e;
        boolean LessonElementSheet$lambda$185 = LessonElementSheet$lambda$185(mutableState);
        EditorDraft draft = lessonElement2.getDraft();
        PageParameters parameters = lessonElement2.getDraft().getParameters();
        if (z) {
            intValue = lessonElement2.getDraft().getParameters().getFontScale();
        } else {
            if (num2 == null) {
                throw new IllegalArgumentException("Required value was null.".toString());
            }
            intValue = num2.intValue();
        }
        int i = intValue;
        if (f6 == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        float floatValue5 = f6.floatValue();
        if (f7 != null) {
            copy = draft.copy((r29 & 1) != 0 ? draft.mode : null, (r29 & 2) != 0 ? draft.text : null, (r29 & 4) != 0 ? draft.parameters : PageParameters.copy$default(parameters, 0.0f, 0.0f, 0, 0, i, floatValue5, f7.floatValue(), 0.0f, 0.0f, null, null, 0, 0, false, false, false, false, false, 0.0f, false, 0, 0, 4194191, null), (r29 & 8) != 0 ? draft.page : 0, (r29 & 16) != 0 ? draft.asset : null, (r29 & 32) != 0 ? draft.fontChoices : null, (r29 & 64) != 0 ? draft.saved : false, (r29 & 128) != 0 ? draft.desktopExtensions : null, (r29 & 256) != 0 ? draft.writingEffects : null, (r29 & 512) != 0 ? draft.baselineOverrides : null, (r29 & 1024) != 0 ? draft.fondant : null, (r29 & 2048) != 0 ? draft.grid : null, (r29 & 4096) != 0 ? draft.note : null, (r29 & 8192) != 0 ? draft.lesson : null);
            return LessonElement.copy$default(lessonElement2, null, 0.0f, 0.0f, 0.0f, 0.0f, 0, 0, 0, 0, 0, 0.0f, LessonElementSheet$lambda$185, copy, null, null, null, null, 0, 255999, null);
        }
        throw new IllegalArgumentException("Required value was null.".toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v27 */
    /* JADX WARN: Type inference failed for: r4v28, types: [int] */
    /* JADX WARN: Type inference failed for: r4v29 */
    /* JADX WARN: Type inference failed for: r4v30, types: [int] */
    /* JADX WARN: Type inference failed for: r4v31 */
    /* JADX WARN: Type inference failed for: r4v43 */
    static final Unit LessonElementSheet$lambda$264(boolean z, final LessonElement lessonElement, boolean z2, final MutableState mutableState, final MutableState mutableState2, EditorDraft editorDraft, final WorkbenchState workbenchState, final MutableState mutableState3, final MutableState mutableState4, final MutableState mutableState5, final MutableState mutableState6, final MutableState mutableState7, final MutableState mutableState8, final MutableState mutableState9, final MutableState mutableState10, ColumnScope SheetFrame, Composer composer, int i) {
        String str;
        String str2;
        Composer composer2;
        final MutableState mutableState11;
        float f;
        final WorkbenchState workbenchState2;
        Object obj;
        boolean z3;
        final LessonElement lessonElement2;
        final EditorDraft editorDraft2;
        ?? r4;
        Composer composer3 = composer;
        Intrinsics.checkNotNullParameter(SheetFrame, "$this$SheetFrame");
        ComposerKt.sourceInformation(composer3, "C341@21127L12,341@21078L62,342@21149L409,369@23490L79,369@23331L238,372@23673L235,372@23578L330:LessonSheets.kt#l1jo0e");
        if (composer3.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(791182452, i, -1, "com.example.xie.workbench.lesson.LessonElementSheet.<anonymous> (LessonSheets.kt:319)");
            }
            if (z && lessonElement.getVector().isEmpty()) {
                composer3.startReplaceGroup(-664018018);
                ComposerKt.sourceInformation(composer3, "320@19789L280");
                Arrangement.HorizontalOrVertical m1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C0747Dp.m8149constructorimpl(12.0f));
                ComposerKt.sourceInformationMarkerStart(composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Modifier.Companion companion = Modifier.INSTANCE;
                MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(m1317spacedBy0680j_4, Alignment.INSTANCE.getTop(), composer3, 6);
                ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer3, companion);
                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer3.startReusableNode();
                if (composer3.getInserting()) {
                    composer3.createNode(constructor);
                } else {
                    composer3.useNode();
                }
                Composer m4636constructorimpl = Updater.m4636constructorimpl(composer3);
                Updater.m4644setimpl(m4636constructorimpl, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4644setimpl(m4636constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4640initimpl(m4636constructorimpl, Integer.valueOf(hashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4642reconcileimpl(m4636constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4644setimpl(m4636constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer3, -1856914705, "C321@19938L24,321@19864L98,322@20022L33,322@19979L76:LessonSheets.kt#l1jo0e");
                Modifier testTag = TestTagKt.testTag(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), "lesson_edit_element");
                ComposerKt.sourceInformationMarkerStart(composer3, -1722466259, "CC(remember):LessonSheets.kt#9igjgp");
                boolean changedInstance = composer3.changedInstance(workbenchState);
                Object rememberedValue = composer3.rememberedValue();
                if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function0() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda125
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return LessonSheetsKt.LessonElementSheet$lambda$264$lambda$210$lambda$207$lambda$206(WorkbenchState.this);
                        }
                    };
                    composer3.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer3);
                str = "C101@5233L9:Row.kt#2w3rfo";
                str2 = "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh";
                ComponentsKt.SecondaryButton("内容", testTag, false, false, (Function0) rememberedValue, composer, 6, 12);
                Modifier weight$default = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
                ComposerKt.sourceInformationMarkerStart(composer, -1722463562, "CC(remember):LessonSheets.kt#9igjgp");
                boolean changedInstance2 = composer.changedInstance(workbenchState);
                Object rememberedValue2 = composer.rememberedValue();
                if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue2 = new Function0() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return LessonSheetsKt.LessonElementSheet$lambda$264$lambda$210$lambda$209$lambda$208(WorkbenchState.this);
                        }
                    };
                    composer.updateRememberedValue(rememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComponentsKt.SecondaryButton("字体", weight$default, false, false, (Function0) rememberedValue2, composer, 6, 12);
                composer3 = composer;
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
            } else {
                str = "C101@5233L9:Row.kt#2w3rfo";
                str2 = "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh";
                composer3.startReplaceGroup(-683645234);
            }
            composer3.endReplaceGroup();
            if (z2) {
                composer3.startReplaceGroup(-663683776);
                ComposerKt.sourceInformation(composer3, "326@20126L278");
                Arrangement.HorizontalOrVertical m1317spacedBy0680j_42 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C0747Dp.m8149constructorimpl(12.0f));
                ComposerKt.sourceInformationMarkerStart(composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Modifier.Companion companion2 = Modifier.INSTANCE;
                MeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(m1317spacedBy0680j_42, Alignment.INSTANCE.getTop(), composer3, 6);
                ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, str2);
                int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                CompositionLocalMap currentCompositionLocalMap2 = composer3.getCurrentCompositionLocalMap();
                Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer3, companion2);
                Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer3.startReusableNode();
                if (composer3.getInserting()) {
                    composer3.createNode(constructor2);
                } else {
                    composer3.useNode();
                }
                Composer m4636constructorimpl2 = Updater.m4636constructorimpl(composer3);
                Updater.m4644setimpl(m4636constructorimpl2, rowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4644setimpl(m4636constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4640initimpl(m4636constructorimpl2, Integer.valueOf(hashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4642reconcileimpl(m4636constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4644setimpl(m4636constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer3, 1456264949, str);
                RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer3, 1648077416, "C327@20221L10,327@20201L86,328@20324L10,328@20304L86:LessonSheets.kt#l1jo0e");
                String LessonElementSheet$lambda$161 = LessonElementSheet$lambda$161(mutableState3);
                ComposerKt.sourceInformationMarkerStart(composer3, -501025080, "CC(remember):LessonSheets.kt#9igjgp");
                boolean changed = composer3.changed(mutableState3);
                Object rememberedValue3 = composer3.rememberedValue();
                if (changed || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue3 = new Function1() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return LessonSheetsKt.LessonElementSheet$lambda$264$lambda$215$lambda$212$lambda$211(MutableState.this, (String) obj2);
                        }
                    };
                    composer3.updateRememberedValue(rememberedValue3);
                }
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComponentsKt.NumberField("左", LessonElementSheet$lambda$161, (Function1) rememberedValue3, TestTagKt.testTag(RowScope.weight$default(rowScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null), "lesson_element_x"), "mm", null, false, composer, 24582, 96);
                String LessonElementSheet$lambda$165 = LessonElementSheet$lambda$165(mutableState4);
                ComposerKt.sourceInformationMarkerStart(composer, -501021784, "CC(remember):LessonSheets.kt#9igjgp");
                boolean changed2 = composer.changed(mutableState4);
                Object rememberedValue4 = composer.rememberedValue();
                if (changed2 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue4 = new Function1() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return LessonSheetsKt.LessonElementSheet$lambda$264$lambda$215$lambda$214$lambda$213(MutableState.this, (String) obj2);
                        }
                    };
                    composer.updateRememberedValue(rememberedValue4);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComponentsKt.NumberField("上", LessonElementSheet$lambda$165, (Function1) rememberedValue4, TestTagKt.testTag(RowScope.weight$default(rowScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null), "lesson_element_y"), "mm", null, false, composer, 24582, 96);
                composer2 = composer;
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
            } else {
                composer2 = composer3;
                composer2.startReplaceGroup(-683645234);
            }
            composer2.endReplaceGroup();
            if (z) {
                composer2.startReplaceGroup(-663337692);
                ComposerKt.sourceInformation(composer2, "332@20465L305,336@20783L276");
                Arrangement.HorizontalOrVertical m1317spacedBy0680j_43 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C0747Dp.m8149constructorimpl(12.0f));
                ComposerKt.sourceInformationMarkerStart(composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Modifier.Companion companion3 = Modifier.INSTANCE;
                MeasurePolicy rowMeasurePolicy3 = RowKt.rowMeasurePolicy(m1317spacedBy0680j_43, Alignment.INSTANCE.getTop(), composer2, 6);
                ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, str2);
                int hashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                CompositionLocalMap currentCompositionLocalMap3 = composer2.getCurrentCompositionLocalMap();
                Modifier materializeModifier3 = ComposedModifierKt.materializeModifier(composer2, companion3);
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
                Updater.m4644setimpl(m4636constructorimpl3, rowMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4644setimpl(m4636constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4640initimpl(m4636constructorimpl3, Integer.valueOf(hashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4642reconcileimpl(m4636constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4644setimpl(m4636constructorimpl3, materializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, str);
                RowScopeInstance rowScopeInstance3 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer2, -1944954450, "C333@20564L14,333@20540L98,334@20680L15,334@20655L101:LessonSheets.kt#l1jo0e");
                String LessonElementSheet$lambda$169 = LessonElementSheet$lambda$169(mutableState5);
                ComposerKt.sourceInformationMarkerStart(composer2, -894023893, "CC(remember):LessonSheets.kt#9igjgp");
                boolean changed3 = composer2.changed(mutableState5);
                Object rememberedValue5 = composer2.rememberedValue();
                if (changed3 || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue5 = new Function1() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return LessonSheetsKt.LessonElementSheet$lambda$264$lambda$220$lambda$217$lambda$216(MutableState.this, (String) obj2);
                        }
                    };
                    composer2.updateRememberedValue(rememberedValue5);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                Composer composer4 = composer2;
                ComponentsKt.NumberField("宽", LessonElementSheet$lambda$169, (Function1) rememberedValue5, TestTagKt.testTag(RowScope.weight$default(rowScopeInstance3, Modifier.INSTANCE, 1.0f, false, 2, null), "lesson_element_width"), "mm", null, false, composer4, 24582, 96);
                String LessonElementSheet$lambda$173 = LessonElementSheet$lambda$173(mutableState6);
                ComposerKt.sourceInformationMarkerStart(composer4, -894020180, "CC(remember):LessonSheets.kt#9igjgp");
                boolean changed4 = composer4.changed(mutableState6);
                Object rememberedValue6 = composer4.rememberedValue();
                if (changed4 || rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue6 = new Function1() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return LessonSheetsKt.LessonElementSheet$lambda$264$lambda$220$lambda$219$lambda$218(MutableState.this, (String) obj2);
                        }
                    };
                    composer4.updateRememberedValue(rememberedValue6);
                }
                ComposerKt.sourceInformationMarkerEnd(composer4);
                ComponentsKt.NumberField("高", LessonElementSheet$lambda$173, (Function1) rememberedValue6, TestTagKt.testTag(RowScope.weight$default(rowScopeInstance3, Modifier.INSTANCE, 1.0f, false, 2, null), "lesson_element_height"), "mm", null, false, composer4, 24582, 96);
                composer2 = composer4;
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                Arrangement.HorizontalOrVertical m1317spacedBy0680j_44 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C0747Dp.m8149constructorimpl(12.0f));
                ComposerKt.sourceInformationMarkerStart(composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Modifier.Companion companion4 = Modifier.INSTANCE;
                MeasurePolicy rowMeasurePolicy4 = RowKt.rowMeasurePolicy(m1317spacedBy0680j_44, Alignment.INSTANCE.getTop(), composer2, 6);
                ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, str2);
                int hashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                CompositionLocalMap currentCompositionLocalMap4 = composer2.getCurrentCompositionLocalMap();
                Modifier materializeModifier4 = ComposedModifierKt.materializeModifier(composer2, companion4);
                Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer2.startReusableNode();
                if (composer2.getInserting()) {
                    composer2.createNode(constructor4);
                } else {
                    composer2.useNode();
                }
                Composer m4636constructorimpl4 = Updater.m4636constructorimpl(composer2);
                Updater.m4644setimpl(m4636constructorimpl4, rowMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4644setimpl(m4636constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4640initimpl(m4636constructorimpl4, Integer.valueOf(hashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4642reconcileimpl(m4636constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4644setimpl(m4636constructorimpl4, materializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, str);
                RowScopeInstance rowScopeInstance4 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer2, 590562850, "C337@20888L14,337@20858L98,338@21001L16,338@20973L72:LessonSheets.kt#l1jo0e");
                String LessonElementSheet$lambda$177 = LessonElementSheet$lambda$177(mutableState7);
                ComposerKt.sourceInformationMarkerStart(composer2, -1504969452, "CC(remember):LessonSheets.kt#9igjgp");
                boolean changed5 = composer2.changed(mutableState7);
                Object rememberedValue7 = composer2.rememberedValue();
                if (changed5 || rememberedValue7 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue7 = new Function1() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda9
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return LessonSheetsKt.LessonElementSheet$lambda$264$lambda$225$lambda$222$lambda$221(MutableState.this, (String) obj2);
                        }
                    };
                    composer2.updateRememberedValue(rememberedValue7);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComponentsKt.NumberField("行数（0自动）", LessonElementSheet$lambda$177, (Function1) rememberedValue7, TestTagKt.testTag(RowScope.weight$default(rowScopeInstance4, Modifier.INSTANCE, 1.0f, false, 2, null), "lesson_element_lines"), null, null, false, composer2, 6, 112);
                String LessonElementSheet$lambda$181 = LessonElementSheet$lambda$181(mutableState8);
                ComposerKt.sourceInformationMarkerStart(composer2, -1504965834, "CC(remember):LessonSheets.kt#9igjgp");
                boolean changed6 = composer2.changed(mutableState8);
                Object rememberedValue8 = composer2.rememberedValue();
                if (changed6 || rememberedValue8 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue8 = new Function1() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda10
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return LessonSheetsKt.LessonElementSheet$lambda$264$lambda$225$lambda$224$lambda$223(MutableState.this, (String) obj2);
                        }
                    };
                    composer2.updateRememberedValue(rememberedValue8);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComponentsKt.NumberField("内边距", LessonElementSheet$lambda$181, (Function1) rememberedValue8, RowScope.weight$default(rowScopeInstance4, Modifier.INSTANCE, 1.0f, false, 2, null), "mm", null, false, composer2, 24582, 96);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
            } else {
                composer2.startReplaceGroup(-683645234);
            }
            composer2.endReplaceGroup();
            boolean LessonElementSheet$lambda$185 = LessonElementSheet$lambda$185(mutableState);
            ComposerKt.sourceInformationMarkerStart(composer2, 117170368, "CC(remember):LessonSheets.kt#9igjgp");
            boolean changed7 = composer2.changed(mutableState);
            Object rememberedValue9 = composer2.rememberedValue();
            if (changed7 || rememberedValue9 == Composer.INSTANCE.getEmpty()) {
                rememberedValue9 = new Function1() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda12
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return LessonSheetsKt.LessonElementSheet$lambda$264$lambda$227$lambda$226(MutableState.this, ((Boolean) obj2).booleanValue());
                    }
                };
                composer2.updateRememberedValue(rememberedValue9);
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComponentsKt.ToggleSetting("内容自适应", null, LessonElementSheet$lambda$185, false, false, false, (Function1) rememberedValue9, composer2, 6, 58);
            Arrangement.HorizontalOrVertical m1317spacedBy0680j_45 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C0747Dp.m8149constructorimpl(12.0f));
            ComposerKt.sourceInformationMarkerStart(composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier.Companion companion5 = Modifier.INSTANCE;
            MeasurePolicy rowMeasurePolicy5 = RowKt.rowMeasurePolicy(m1317spacedBy0680j_45, Alignment.INSTANCE.getTop(), composer2, 6);
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, str2);
            int hashCode5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap5 = composer2.getCurrentCompositionLocalMap();
            Modifier materializeModifier5 = ComposedModifierKt.materializeModifier(composer2, companion5);
            Function0<ComposeUiNode> constructor5 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer2.startReusableNode();
            if (composer2.getInserting()) {
                composer2.createNode(constructor5);
            } else {
                composer2.useNode();
            }
            Composer m4636constructorimpl5 = Updater.m4636constructorimpl(composer2);
            Updater.m4644setimpl(m4636constructorimpl5, rowMeasurePolicy5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(m4636constructorimpl5, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(m4636constructorimpl5, Integer.valueOf(hashCode5), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(m4636constructorimpl5, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(m4636constructorimpl5, materializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, str);
            RowScopeInstance rowScopeInstance5 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer2, 921774699, "C344@21384L16,344@21356L72:LessonSheets.kt#l1jo0e");
            if (z) {
                composer2.startReplaceGroup(445377327);
                ComposerKt.sourceInformation(composer2, "343@21272L13,343@21248L95");
                String LessonElementSheet$lambda$189 = LessonElementSheet$lambda$189(mutableState9);
                ComposerKt.sourceInformationMarkerStart(composer2, 445378013, "CC(remember):LessonSheets.kt#9igjgp");
                boolean changed8 = composer2.changed(mutableState9);
                Object rememberedValue10 = composer2.rememberedValue();
                if (changed8 || rememberedValue10 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue10 = new Function1() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda13
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return LessonSheetsKt.LessonElementSheet$lambda$264$lambda$234$lambda$229$lambda$228(MutableState.this, (String) obj2);
                        }
                    };
                    composer2.updateRememberedValue(rememberedValue10);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComponentsKt.NumberField("字号", LessonElementSheet$lambda$189, (Function1) rememberedValue10, TestTagKt.testTag(RowScope.weight$default(rowScopeInstance5, Modifier.INSTANCE, 1.0f, false, 2, null), "lesson_element_size"), "%", null, false, composer2, 24582, 96);
                composer2.endReplaceGroup();
                rowScopeInstance5 = rowScopeInstance5;
            } else {
                composer2.startReplaceGroup(900713298);
                composer2.endReplaceGroup();
            }
            String LessonElementSheet$lambda$193 = LessonElementSheet$lambda$193(mutableState10);
            ComposerKt.sourceInformationMarkerStart(composer2, 445381600, "CC(remember):LessonSheets.kt#9igjgp");
            boolean changed9 = composer2.changed(mutableState10);
            Object rememberedValue11 = composer2.rememberedValue();
            if (changed9 || rememberedValue11 == Composer.INSTANCE.getEmpty()) {
                rememberedValue11 = new Function1() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda126
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return LessonSheetsKt.LessonElementSheet$lambda$264$lambda$234$lambda$231$lambda$230(MutableState.this, (String) obj2);
                    }
                };
                composer2.updateRememberedValue(rememberedValue11);
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            String str3 = str2;
            ComponentsKt.NumberField("字间隔", LessonElementSheet$lambda$193, (Function1) rememberedValue11, RowScope.weight$default(rowScopeInstance5, Modifier.INSTANCE, 1.0f, false, 2, null), "mm", null, false, composer2, 24582, 96);
            if (z) {
                mutableState11 = mutableState2;
                composer2.startReplaceGroup(900713298);
                composer2.endReplaceGroup();
            } else {
                composer2.startReplaceGroup(445384414);
                ComposerKt.sourceInformation(composer2, "345@21501L19,345@21470L78");
                String LessonElementSheet$lambda$197 = LessonElementSheet$lambda$197(mutableState2);
                ComposerKt.sourceInformationMarkerStart(composer2, 445385347, "CC(remember):LessonSheets.kt#9igjgp");
                boolean changed10 = composer2.changed(mutableState2);
                Object rememberedValue12 = composer2.rememberedValue();
                if (changed10 || rememberedValue12 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue12 = new Function1() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda127
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return LessonSheetsKt.LessonElementSheet$lambda$264$lambda$234$lambda$233$lambda$232(MutableState.this, (String) obj2);
                        }
                    };
                    composer2.updateRememberedValue(rememberedValue12);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComponentsKt.NumberField("行间隔", LessonElementSheet$lambda$197, (Function1) rememberedValue12, RowScope.weight$default(rowScopeInstance5, Modifier.INSTANCE, 1.0f, false, 2, null), "mm", null, false, composer2, 24582, 96);
                composer2.endReplaceGroup();
                mutableState11 = mutableState2;
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (z) {
                composer2.startReplaceGroup(117185414);
                ComposerKt.sourceInformation(composer2, "347@21626L19,347@21595L82");
                String LessonElementSheet$lambda$1972 = LessonElementSheet$lambda$197(mutableState11);
                ComposerKt.sourceInformationMarkerStart(composer2, 117186343, "CC(remember):LessonSheets.kt#9igjgp");
                boolean changed11 = composer2.changed(mutableState11);
                Object rememberedValue13 = composer2.rememberedValue();
                if (changed11 || rememberedValue13 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue13 = new Function1() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda128
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return LessonSheetsKt.LessonElementSheet$lambda$264$lambda$236$lambda$235(MutableState.this, (String) obj2);
                        }
                    };
                    composer2.updateRememberedValue(rememberedValue13);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                f = 0.0f;
                ComponentsKt.NumberField("行间隔", LessonElementSheet$lambda$1972, (Function1) rememberedValue13, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "mm", null, false, composer2, 27654, 96);
            } else {
                f = 0.0f;
                composer2.startReplaceGroup(-683645234);
            }
            composer2.endReplaceGroup();
            final int indexOf = editorDraft.getLesson().getFlowIds().indexOf(lessonElement.getId());
            if (lessonElement.getVector().isEmpty()) {
                composer2.startReplaceGroup(117191471);
                ComposerKt.sourceInformation(composer2, "349@21893L137,349@21779L251");
                String str4 = indexOf < 0 ? "设为续写区域" : "取消续写区域";
                Modifier testTag2 = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, f, 1, null), "lesson_toggle_flow");
                ComposerKt.sourceInformationMarkerStart(composer2, 117195005, "CC(remember):LessonSheets.kt#9igjgp");
                workbenchState2 = workbenchState;
                boolean changedInstance3 = composer2.changedInstance(workbenchState2) | composer2.changed(indexOf) | composer2.changedInstance(lessonElement);
                Object rememberedValue14 = composer2.rememberedValue();
                if (changedInstance3 || rememberedValue14 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue14 = new Function0() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda129
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return LessonSheetsKt.LessonElementSheet$lambda$264$lambda$239$lambda$238(WorkbenchState.this, indexOf, lessonElement);
                        }
                    };
                    composer2.updateRememberedValue(rememberedValue14);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComponentsKt.SecondaryButton(str4, testTag2, false, false, (Function0) rememberedValue14, composer2, 48, 12);
            } else {
                workbenchState2 = workbenchState;
                composer2.startReplaceGroup(-683645234);
            }
            composer2.endReplaceGroup();
            if (indexOf >= 0) {
                composer2.startReplaceGroup(-661738960);
                ComposerKt.sourceInformation(composer2, "353@22125L10,353@22073L73,354@22159L504,358@22753L30,358@22676L107");
                LocalizedUiKt.m8673UiTextIbK3jfQ("续写顺序：" + (indexOf + 1), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodySmall(), false, composer, 0, 0, 196606);
                composer2 = composer;
                Arrangement.HorizontalOrVertical m1317spacedBy0680j_46 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C0747Dp.m8149constructorimpl(12.0f));
                ComposerKt.sourceInformationMarkerStart(composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Modifier.Companion companion6 = Modifier.INSTANCE;
                MeasurePolicy rowMeasurePolicy6 = RowKt.rowMeasurePolicy(m1317spacedBy0680j_46, Alignment.INSTANCE.getTop(), composer2, 6);
                ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, str3);
                z3 = false;
                int hashCode6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                CompositionLocalMap currentCompositionLocalMap6 = composer2.getCurrentCompositionLocalMap();
                Modifier materializeModifier6 = ComposedModifierKt.materializeModifier(composer2, companion6);
                Function0<ComposeUiNode> constructor6 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer2.startReusableNode();
                if (composer2.getInserting()) {
                    composer2.createNode(constructor6);
                } else {
                    composer2.useNode();
                }
                Composer m4636constructorimpl6 = Updater.m4636constructorimpl(composer2);
                Updater.m4644setimpl(m4636constructorimpl6, rowMeasurePolicy6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4644setimpl(m4636constructorimpl6, currentCompositionLocalMap6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4640initimpl(m4636constructorimpl6, Integer.valueOf(hashCode6), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4642reconcileimpl(m4636constructorimpl6, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4644setimpl(m4636constructorimpl6, materializeModifier6, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, str);
                RowScopeInstance rowScopeInstance6 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer2, 160855591, "C355@22292L125,355@22231L186,356@22524L125,356@22434L215:LessonSheets.kt#l1jo0e");
                Modifier weight$default2 = RowScope.weight$default(rowScopeInstance6, Modifier.INSTANCE, 1.0f, false, 2, null);
                boolean z4 = indexOf > 0;
                ComposerKt.sourceInformationMarkerStart(composer2, -2073019433, "CC(remember):LessonSheets.kt#9igjgp");
                workbenchState2 = workbenchState;
                boolean changedInstance4 = composer2.changedInstance(workbenchState2) | composer2.changed(indexOf);
                Object rememberedValue15 = composer2.rememberedValue();
                if (changedInstance4 || rememberedValue15 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue15 = new Function0() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda130
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return LessonSheetsKt.LessonElementSheet$lambda$264$lambda$248$lambda$243$lambda$242(WorkbenchState.this, indexOf);
                        }
                    };
                    composer2.updateRememberedValue(rememberedValue15);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComponentsKt.SecondaryButton("前移", weight$default2, false, z4, (Function0) rememberedValue15, composer2, 6, 4);
                Modifier weight$default3 = RowScope.weight$default(rowScopeInstance6, Modifier.INSTANCE, 1.0f, false, 2, null);
                boolean z5 = indexOf < CollectionsKt.getLastIndex(editorDraft.getLesson().getFlowIds());
                ComposerKt.sourceInformationMarkerStart(composer2, -2073012009, "CC(remember):LessonSheets.kt#9igjgp");
                boolean changedInstance5 = composer2.changedInstance(workbenchState2) | composer2.changed(indexOf);
                Object rememberedValue16 = composer2.rememberedValue();
                if (changedInstance5 || rememberedValue16 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue16 = new Function0() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda131
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return LessonSheetsKt.LessonElementSheet$lambda$264$lambda$248$lambda$247$lambda$246(WorkbenchState.this, indexOf);
                        }
                    };
                    composer2.updateRememberedValue(rememberedValue16);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComponentsKt.SecondaryButton("后移", weight$default3, false, z5, (Function0) rememberedValue16, composer2, 6, 4);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                obj = null;
                Modifier testTag3 = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "lesson_edit_flow");
                ComposerKt.sourceInformationMarkerStart(composer2, 117222418, "CC(remember):LessonSheets.kt#9igjgp");
                boolean changedInstance6 = composer2.changedInstance(workbenchState2);
                Object rememberedValue17 = composer2.rememberedValue();
                if (changedInstance6 || rememberedValue17 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue17 = new Function0() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda132
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return LessonSheetsKt.LessonElementSheet$lambda$264$lambda$250$lambda$249(WorkbenchState.this);
                        }
                    };
                    composer2.updateRememberedValue(rememberedValue17);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComponentsKt.SecondaryButton("连续正文", testTag3, false, false, (Function0) rememberedValue17, composer2, 54, 12);
            } else {
                obj = null;
                z3 = false;
                composer2.startReplaceGroup(-683645234);
            }
            composer2.endReplaceGroup();
            if (lessonElement.isCell()) {
                composer2.startReplaceGroup(-660989318);
                ComposerKt.sourceInformation(composer2, "362@23004L64,361@22836L232");
                Modifier testTag4 = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, obj), "lesson_merge_menu");
                List<LessonElement> elements = editorDraft.getLesson().page(editorDraft.getPage()).getElements();
                if ((elements instanceof Collection) && elements.isEmpty()) {
                    r4 = z3;
                } else {
                    Iterator it = elements.iterator();
                    r4 = z3;
                    while (it.hasNext()) {
                        if (((LessonElement) it.next()).isCell() && (r4 = r4 + 1) < 0) {
                            CollectionsKt.throwCountOverflow();
                        }
                    }
                }
                boolean z6 = r4 > 1 ? true : z3;
                ComposerKt.sourceInformationMarkerStart(composer2, 117230484, "CC(remember):LessonSheets.kt#9igjgp");
                boolean changedInstance7 = composer2.changedInstance(workbenchState2);
                Object rememberedValue18 = composer2.rememberedValue();
                if (changedInstance7 || rememberedValue18 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue18 = new Function0() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda133
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return LessonSheetsKt.LessonElementSheet$lambda$264$lambda$253$lambda$252(WorkbenchState.this);
                        }
                    };
                    composer2.updateRememberedValue(rememberedValue18);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComponentsKt.SecondaryButton("多选合并", testTag4, false, z6, (Function0) rememberedValue18, composer2, 54, 4);
                if (lessonElement.getRowSpan() > 1 || lessonElement.getColumnSpan() > 1) {
                    composer2.startReplaceGroup(117234696);
                    ComposerKt.sourceInformation(composer2, "365@23205L107,365@23132L180");
                    Modifier testTag5 = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, obj), "lesson_split");
                    ComposerKt.sourceInformationMarkerStart(composer2, 117236959, "CC(remember):LessonSheets.kt#9igjgp");
                    editorDraft2 = editorDraft;
                    lessonElement2 = lessonElement;
                    boolean changedInstance8 = composer2.changedInstance(workbenchState2) | composer2.changedInstance(editorDraft2) | composer2.changedInstance(lessonElement2);
                    Object rememberedValue19 = composer2.rememberedValue();
                    if (changedInstance8 || rememberedValue19 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue19 = new Function0() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return LessonSheetsKt.LessonElementSheet$lambda$264$lambda$256$lambda$255(WorkbenchState.this, editorDraft2, lessonElement2);
                            }
                        };
                        composer2.updateRememberedValue(rememberedValue19);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComponentsKt.SecondaryButton("拆分格子", testTag5, false, false, (Function0) rememberedValue19, composer2, 54, 12);
                    composer2.endReplaceGroup();
                } else {
                    composer2.startReplaceGroup(-683645234);
                    composer2.endReplaceGroup();
                    lessonElement2 = lessonElement;
                    editorDraft2 = editorDraft;
                }
            } else {
                lessonElement2 = lessonElement;
                editorDraft2 = editorDraft;
                composer2.startReplaceGroup(-683645234);
            }
            composer2.endReplaceGroup();
            Modifier testTag6 = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, obj), "lesson_copy_element");
            if (editorDraft2.getPage() < CollectionsKt.getLastIndex(editorDraft2.getLesson().getPages()) || editorDraft2.getLesson().getPages().size() < 100) {
                z3 = true;
            }
            ComposerKt.sourceInformationMarkerStart(composer2, 117246051, "CC(remember):LessonSheets.kt#9igjgp");
            boolean changedInstance9 = composer2.changedInstance(workbenchState2) | composer2.changedInstance(lessonElement2);
            Object rememberedValue20 = composer2.rememberedValue();
            if (changedInstance9 || rememberedValue20 == Composer.INSTANCE.getEmpty()) {
                rememberedValue20 = new Function0() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LessonSheetsKt.LessonElementSheet$lambda$264$lambda$258$lambda$257(WorkbenchState.this, lessonElement2);
                    }
                };
                composer2.updateRememberedValue(rememberedValue20);
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComponentsKt.SecondaryButton("复制到下一页", testTag6, false, z3, (Function0) rememberedValue20, composer2, 54, 4);
            Modifier testTag7 = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, obj), "lesson_remove_element");
            ComposerKt.sourceInformationMarkerStart(composer2, 117252063, "CC(remember):LessonSheets.kt#9igjgp");
            boolean changedInstance10 = composer2.changedInstance(workbenchState2) | composer2.changedInstance(editorDraft2) | composer2.changedInstance(lessonElement2);
            Object rememberedValue21 = composer2.rememberedValue();
            if (changedInstance10 || rememberedValue21 == Composer.INSTANCE.getEmpty()) {
                rememberedValue21 = new Function0() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LessonSheetsKt.LessonElementSheet$lambda$264$lambda$263$lambda$262(WorkbenchState.this, editorDraft2, lessonElement2);
                    }
                };
                composer2.updateRememberedValue(rememberedValue21);
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComponentsKt.SecondaryButton("删除", testTag7, true, false, (Function0) rememberedValue21, composer2, 438, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit LessonElementSheet$lambda$264$lambda$210$lambda$207$lambda$206(WorkbenchState workbenchState) {
        workbenchState.setSheet(TextBundle.TEXT_ENTRY);
        return Unit.INSTANCE;
    }

    static final Unit LessonElementSheet$lambda$264$lambda$210$lambda$209$lambda$208(WorkbenchState workbenchState) {
        workbenchState.setSheet("fontSelection");
        return Unit.INSTANCE;
    }

    static final Unit LessonElementSheet$lambda$264$lambda$215$lambda$212$lambda$211(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    static final Unit LessonElementSheet$lambda$264$lambda$215$lambda$214$lambda$213(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    static final Unit LessonElementSheet$lambda$264$lambda$220$lambda$217$lambda$216(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    static final Unit LessonElementSheet$lambda$264$lambda$220$lambda$219$lambda$218(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    static final Unit LessonElementSheet$lambda$264$lambda$225$lambda$222$lambda$221(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    static final Unit LessonElementSheet$lambda$264$lambda$225$lambda$224$lambda$223(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    static final Unit LessonElementSheet$lambda$264$lambda$227$lambda$226(MutableState mutableState, boolean z) {
        LessonElementSheet$lambda$186(mutableState, z);
        return Unit.INSTANCE;
    }

    static final Unit LessonElementSheet$lambda$264$lambda$234$lambda$229$lambda$228(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    static final Unit LessonElementSheet$lambda$264$lambda$234$lambda$231$lambda$230(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    static final Unit LessonElementSheet$lambda$264$lambda$234$lambda$233$lambda$232(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    static final Unit LessonElementSheet$lambda$264$lambda$236$lambda$235(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    static final Unit LessonElementSheet$lambda$264$lambda$239$lambda$238(WorkbenchState workbenchState, final int i, final LessonElement lessonElement) {
        LessonDocumentKt.updateLesson(workbenchState, new Function1() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda96
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LessonSheetsKt.LessonElementSheet$lambda$264$lambda$239$lambda$238$lambda$237(i, lessonElement, (LessonDocument) obj);
            }
        });
        return Unit.INSTANCE;
    }

    static final LessonDocument LessonElementSheet$lambda$264$lambda$239$lambda$238$lambda$237(int i, LessonElement lessonElement, LessonDocument it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return LessonDocument.copy$default(it, null, null, i < 0 ? CollectionsKt.plus((Collection<? extends String>) it.getFlowIds(), lessonElement.getId()) : CollectionsKt.minus(it.getFlowIds(), lessonElement.getId()), null, null, 27, null);
    }

    static final Unit LessonElementSheet$lambda$264$lambda$248$lambda$243$lambda$242(WorkbenchState workbenchState, final int i) {
        LessonDocumentKt.updateLesson(workbenchState, new Function1() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda97
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LessonSheetsKt.m298x1f9f8256(i, (LessonDocument) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* renamed from: LessonElementSheet$lambda$264$lambda$248$lambda$243$lambda$242$lambda$241 */
    static final LessonDocument m298x1f9f8256(int i, LessonDocument b) {
        Intrinsics.checkNotNullParameter(b, "b");
        List mutableList = CollectionsKt.toMutableList((Collection) b.getFlowIds());
        Collections.swap(mutableList, i, i - 1);
        Unit unit = Unit.INSTANCE;
        return LessonDocument.copy$default(b, null, null, mutableList, null, null, 27, null);
    }

    static final Unit LessonElementSheet$lambda$264$lambda$248$lambda$247$lambda$246(WorkbenchState workbenchState, final int i) {
        LessonDocumentKt.updateLesson(workbenchState, new Function1() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda104
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LessonSheetsKt.m299x672c7cda(i, (LessonDocument) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* renamed from: LessonElementSheet$lambda$264$lambda$248$lambda$247$lambda$246$lambda$245 */
    static final LessonDocument m299x672c7cda(int i, LessonDocument b) {
        Intrinsics.checkNotNullParameter(b, "b");
        List mutableList = CollectionsKt.toMutableList((Collection) b.getFlowIds());
        Collections.swap(mutableList, i, i + 1);
        Unit unit = Unit.INSTANCE;
        return LessonDocument.copy$default(b, null, null, mutableList, null, null, 27, null);
    }

    static final Unit LessonElementSheet$lambda$264$lambda$250$lambda$249(WorkbenchState workbenchState) {
        workbenchState.setSheet("lessonFlow");
        return Unit.INSTANCE;
    }

    static final Unit LessonElementSheet$lambda$264$lambda$253$lambda$252(WorkbenchState workbenchState) {
        LessonDocumentKt.startLessonCellSelection(workbenchState);
        return Unit.INSTANCE;
    }

    static final Unit LessonElementSheet$lambda$264$lambda$256$lambda$255(WorkbenchState workbenchState, final EditorDraft editorDraft, final LessonElement lessonElement) {
        LessonDocumentKt.updateLesson(workbenchState, new Function1() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LessonSheetsKt.LessonElementSheet$lambda$264$lambda$256$lambda$255$lambda$254(EditorDraft.this, lessonElement, (LessonDocument) obj);
            }
        });
        workbenchState.setSheet(null);
        return Unit.INSTANCE;
    }

    static final LessonDocument LessonElementSheet$lambda$264$lambda$256$lambda$255$lambda$254(EditorDraft editorDraft, LessonElement lessonElement, LessonDocument it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return LessonDocumentKt.split(it, editorDraft.getPage(), lessonElement.getId());
    }

    static final Unit LessonElementSheet$lambda$264$lambda$258$lambda$257(WorkbenchState workbenchState, LessonElement lessonElement) {
        LessonDocumentKt.copyLessonElement(workbenchState, lessonElement.getId());
        workbenchState.setSheet(null);
        return Unit.INSTANCE;
    }

    static final Unit LessonElementSheet$lambda$264$lambda$263$lambda$262(WorkbenchState workbenchState, final EditorDraft editorDraft, final LessonElement lessonElement) {
        LessonDocumentKt.updateLesson(workbenchState, new Function1() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda119
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LessonSheetsKt.LessonElementSheet$lambda$264$lambda$263$lambda$262$lambda$261(EditorDraft.this, lessonElement, (LessonDocument) obj);
            }
        });
        workbenchState.setSheet(null);
        return Unit.INSTANCE;
    }

    static final LessonDocument LessonElementSheet$lambda$264$lambda$263$lambda$262$lambda$261(EditorDraft editorDraft, final LessonElement lessonElement, LessonDocument book) {
        Intrinsics.checkNotNullParameter(book, "book");
        return LessonDocument.copy$default(book.replacePage(editorDraft.getPage(), new Function1() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda91
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LessonSheetsKt.m300x3ed8199a(LessonElement.this, (LessonPage) obj);
            }
        }), null, null, CollectionsKt.minus(book.getFlowIds(), lessonElement.getId()), null, null, 25, null);
    }

    /* renamed from: LessonElementSheet$lambda$264$lambda$263$lambda$262$lambda$261$lambda$260 */
    static final LessonPage m300x3ed8199a(LessonElement lessonElement, LessonPage p) {
        Intrinsics.checkNotNullParameter(p, "p");
        List<LessonElement> elements = p.getElements();
        ArrayList arrayList = new ArrayList();
        for (Object obj : elements) {
            if (!Intrinsics.areEqual(((LessonElement) obj).getId(), lessonElement.getId())) {
                arrayList.add(obj);
            }
        }
        return LessonPage.copy$default(p, null, null, 0.0f, 0.0f, null, 0.0f, arrayList, false, null, 0, 959, null);
    }

    public static final void LessonFlowSheet(final WorkbenchState state, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(state, "state");
        Composer startRestartGroup = composer.startRestartGroup(1019964613);
        ComposerKt.sourceInformation(startRestartGroup, "C(LessonFlowSheet)N(state)381@24079L40,381@24062L57,382@24143L64,383@24227L34,384@24285L79,384@24375L302,388@24679L415,384@24266L828:LessonSheets.kt#l1jo0e");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(state) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1019964613, i2, -1, "com.example.xie.workbench.lesson.LessonFlowSheet (LessonSheets.kt:379)");
            }
            final EditorDraft editorDraft = (EditorDraft) MapsKt.getValue(state.getDrafts(), state.currentMode());
            Object[] objArr = new Object[0];
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 933454797, "CC(remember):LessonSheets.kt#9igjgp");
            boolean changedInstance = startRestartGroup.changedInstance(editorDraft);
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda61
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        MutableState mutableStateOf$default;
                        mutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(EditorDraft.this.getLesson().getContent(), null, 2, null);
                        return mutableStateOf$default;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final MutableState mutableState = (MutableState) RememberSaveableKt.rememberSaveable(objArr, (Function0) rememberedValue, startRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 933456869, "CC(remember):LessonSheets.kt#9igjgp");
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(editorDraft.getLesson().getFormatting().getFormulaMode(), null, 2, null);
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            final MutableState mutableState2 = (MutableState) rememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 933459527, "CC(remember):LessonSheets.kt#9igjgp");
            Object rememberedValue3 = startRestartGroup.rememberedValue();
            if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                startRestartGroup.updateRememberedValue(rememberedValue3);
            }
            final MutableState mutableState3 = (MutableState) rememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 933461428, "CC(remember):LessonSheets.kt#9igjgp");
            boolean changed = startRestartGroup.changed(mutableState) | startRestartGroup.changedInstance(editorDraft) | startRestartGroup.changedInstance(state);
            Object rememberedValue4 = startRestartGroup.rememberedValue();
            if (changed || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = new Function0() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda62
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LessonSheetsKt.LessonFlowSheet$lambda$277$lambda$276(EditorDraft.this, state, mutableState, mutableState3);
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue4);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            EditorSheetsKt.SheetFrame("连续正文", (Function0) rememberedValue4, ComposableLambdaKt.rememberComposableLambda(-1704759966, true, new Function2() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda63
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return LessonSheetsKt.LessonFlowSheet$lambda$281(WorkbenchState.this, mutableState, editorDraft, mutableState2, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, startRestartGroup, 54), false, ComposableLambdaKt.rememberComposableLambda(-1192790924, true, new Function3() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda64
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return LessonSheetsKt.LessonFlowSheet$lambda$288(MutableState.this, mutableState2, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, startRestartGroup, 54), startRestartGroup, 24966, 8);
            if (LessonFlowSheet$lambda$274(mutableState3)) {
                startRestartGroup.startReplaceGroup(933488040);
                ComposerKt.sourceInformation(startRestartGroup, "394@25143L19,395@25215L53,395@25286L52,394@25112L227");
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 933488824, "CC(remember):LessonSheets.kt#9igjgp");
                Object rememberedValue5 = startRestartGroup.rememberedValue();
                if (rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue5 = new Function0() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda65
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return LessonSheetsKt.LessonFlowSheet$lambda$290$lambda$289(MutableState.this);
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue5);
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                AndroidAlertDialog_androidKt.m2334AlertDialogOix01E0((Function0) rememberedValue5, ComposableLambdaKt.rememberComposableLambda(-1549222056, true, new Function2() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda66
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return LessonSheetsKt.LessonFlowSheet$lambda$293(WorkbenchState.this, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, startRestartGroup, 54), null, ComposableLambdaKt.rememberComposableLambda(-1978880362, true, new Function2() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda67
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return LessonSheetsKt.LessonFlowSheet$lambda$296(MutableState.this, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, startRestartGroup, 54), null, ComposableSingletons$LessonSheetsKt.INSTANCE.getLambda$1886428628$app(), null, null, 0L, 0L, 0L, 0L, 0.0f, null, startRestartGroup, 199734, 0, 16340);
                startRestartGroup = startRestartGroup;
            } else {
                startRestartGroup.startReplaceGroup(-1151560963);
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
            endRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda69
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return LessonSheetsKt.LessonFlowSheet$lambda$297(WorkbenchState.this, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final String LessonFlowSheet$lambda$268(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final NoteFormulaMode LessonFlowSheet$lambda$271(MutableState<NoteFormulaMode> mutableState) {
        return mutableState.getValue();
    }

    private static final boolean LessonFlowSheet$lambda$274(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void LessonFlowSheet$lambda$275(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    static final Unit LessonFlowSheet$lambda$277$lambda$276(EditorDraft editorDraft, WorkbenchState workbenchState, MutableState mutableState, MutableState mutableState2) {
        if (Intrinsics.areEqual(LessonFlowSheet$lambda$268(mutableState), editorDraft.getLesson().getContent())) {
            workbenchState.setSheet(null);
        } else {
            LessonFlowSheet$lambda$275(mutableState2, true);
        }
        return Unit.INSTANCE;
    }

    static final Unit LessonFlowSheet$lambda$281(final WorkbenchState workbenchState, final MutableState mutableState, final EditorDraft editorDraft, final MutableState mutableState2, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C385@24458L213,385@24385L286:LessonSheets.kt#l1jo0e");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1704759966, i, -1, "com.example.xie.workbench.lesson.LessonFlowSheet.<anonymous> (LessonSheets.kt:385)");
            }
            Modifier testTag = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "lesson_save_flow");
            ComposerKt.sourceInformationMarkerStart(composer, -1891784681, "CC(remember):LessonSheets.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(workbenchState) | composer.changed(mutableState) | composer.changedInstance(editorDraft);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda122
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LessonSheetsKt.LessonFlowSheet$lambda$281$lambda$280$lambda$279(WorkbenchState.this, editorDraft, mutableState, mutableState2);
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.PrimaryButton("确定", testTag, false, null, (Function0) rememberedValue, composer, 54, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit LessonFlowSheet$lambda$281$lambda$280$lambda$279(WorkbenchState workbenchState, final EditorDraft editorDraft, final MutableState mutableState, final MutableState mutableState2) {
        LessonDocumentKt.updateLesson(workbenchState, new Function1() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda116
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LessonSheetsKt.LessonFlowSheet$lambda$281$lambda$280$lambda$279$lambda$278(EditorDraft.this, mutableState, mutableState2, (LessonDocument) obj);
            }
        });
        workbenchState.setSheet(null);
        return Unit.INSTANCE;
    }

    static final LessonDocument LessonFlowSheet$lambda$281$lambda$280$lambda$279$lambda$278(EditorDraft editorDraft, MutableState mutableState, MutableState mutableState2, LessonDocument it) {
        EditorDraft copy;
        Intrinsics.checkNotNullParameter(it, "it");
        String LessonFlowSheet$lambda$268 = LessonFlowSheet$lambda$268(mutableState);
        copy = editorDraft.copy((r29 & 1) != 0 ? editorDraft.mode : null, (r29 & 2) != 0 ? editorDraft.text : it.getContent(), (r29 & 4) != 0 ? editorDraft.parameters : null, (r29 & 8) != 0 ? editorDraft.page : 0, (r29 & 16) != 0 ? editorDraft.asset : null, (r29 & 32) != 0 ? editorDraft.fontChoices : null, (r29 & 64) != 0 ? editorDraft.saved : false, (r29 & 128) != 0 ? editorDraft.desktopExtensions : null, (r29 & 256) != 0 ? editorDraft.writingEffects : null, (r29 & 512) != 0 ? editorDraft.baselineOverrides : null, (r29 & 1024) != 0 ? editorDraft.fondant : null, (r29 & 2048) != 0 ? editorDraft.grid : null, (r29 & 4096) != 0 ? editorDraft.note : it.getFormatting(), (r29 & 8192) != 0 ? editorDraft.lesson : null);
        return LessonDocument.copy$default(it, null, null, null, LessonFlowSheet$lambda$268, NoteFormatting.copy$default(GridFormattingKt.withEditedText(copy, LessonFlowSheet$lambda$268(mutableState)).getNote(), null, null, LessonFlowSheet$lambda$271(mutableState2), 0.0f, 0.0f, 0.0f, null, 123, null), 7, null);
    }

    static final Unit LessonFlowSheet$lambda$288(final MutableState mutableState, final MutableState mutableState2, ColumnScope SheetFrame, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(SheetFrame, "$this$SheetFrame");
        ComposerKt.sourceInformation(composer, "C389@24732L10,389@24689L64,390@24789L16,390@24807L16,390@24762L61,391@24859L28,391@24832L170,392@25067L10,392@25011L77:LessonSheets.kt#l1jo0e");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1192790924, i, -1, "com.example.xie.workbench.lesson.LessonFlowSheet.<anonymous> (LessonSheets.kt:389)");
            }
            LocalizedUiKt.m8673UiTextIbK3jfQ("按续写区域的顺序排入各页", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodySmall(), false, composer, 6, 0, 196606);
            ComposerKt.sourceInformationMarkerStart(composer, 484193604, "CC(remember):LessonSheets.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda99
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return LessonSheetsKt.LessonFlowSheet$lambda$288$lambda$283$lambda$282(MutableState.this, (NoteFormulaMode) obj);
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            Function1 function1 = (Function1) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 484194180, "CC(remember):LessonSheets.kt#9igjgp");
            boolean changed = composer.changed(mutableState);
            Object rememberedValue2 = composer.rememberedValue();
            if (changed || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function1() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda100
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return LessonSheetsKt.LessonFlowSheet$lambda$288$lambda$285$lambda$284(MutableState.this, (String) obj);
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            TextImportActionsKt.TextImportActions(function1, false, null, (Function1) rememberedValue2, composer, 6, 6);
            String LessonFlowSheet$lambda$268 = LessonFlowSheet$lambda$268(mutableState);
            ComposerKt.sourceInformationMarkerStart(composer, 484195856, "CC(remember):LessonSheets.kt#9igjgp");
            boolean changed2 = composer.changed(mutableState);
            Object rememberedValue3 = composer.rememberedValue();
            if (changed2 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function1() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda102
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return LessonSheetsKt.LessonFlowSheet$lambda$288$lambda$287$lambda$286(MutableState.this, (String) obj);
                    }
                };
                composer.updateRememberedValue(rememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            OutlinedTextFieldKt.OutlinedTextField(LessonFlowSheet$lambda$268, (Function1<? super String, Unit>) rememberedValue3, TestTagKt.testTag(SizeKt.m1481heightInVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), C0747Dp.m8149constructorimpl(220.0f), 0.0f, 2, null), "lesson_flow_text"), false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$LessonSheetsKt.INSTANCE.getLambda$152428174$app(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, false, 0, 7, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, composer, 1573248, 805306368, 0, 7864248);
            LocalizedUiKt.m8673UiTextIbK3jfQ(LessonFlowSheet$lambda$268(mutableState).length() + " / 20000", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodySmall(), false, composer, 0, 0, 196606);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit LessonFlowSheet$lambda$288$lambda$283$lambda$282(MutableState mutableState, NoteFormulaMode it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    static final Unit LessonFlowSheet$lambda$288$lambda$285$lambda$284(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    static final Unit LessonFlowSheet$lambda$288$lambda$287$lambda$286(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(StringsKt.take(it, AccessibilityNodeInfoCompat.EXTRA_DATA_TEXT_CHARACTER_LOCATION_ARG_MAX_LENGTH));
        return Unit.INSTANCE;
    }

    static final Unit LessonFlowSheet$lambda$290$lambda$289(MutableState mutableState) {
        LessonFlowSheet$lambda$275(mutableState, false);
        return Unit.INSTANCE;
    }

    static final Unit LessonFlowSheet$lambda$293(final WorkbenchState workbenchState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C395@25228L22,395@25217L49:LessonSheets.kt#l1jo0e");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1549222056, i, -1, "com.example.xie.workbench.lesson.LessonFlowSheet.<anonymous> (LessonSheets.kt:395)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, 1551256334, "CC(remember):LessonSheets.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(workbenchState);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda38
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LessonSheetsKt.LessonFlowSheet$lambda$293$lambda$292$lambda$291(WorkbenchState.this);
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonKt.TextButton((Function0) rememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$LessonSheetsKt.INSTANCE.m8668getLambda$2104036101$app(), composer, 805306368, Videoio.CAP_PROP_XI_DEBOUNCE_POL);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit LessonFlowSheet$lambda$293$lambda$292$lambda$291(WorkbenchState workbenchState) {
        workbenchState.setSheet(null);
        return Unit.INSTANCE;
    }

    static final Unit LessonFlowSheet$lambda$296(final MutableState mutableState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C395@25299L19,395@25288L48:LessonSheets.kt#l1jo0e");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1978880362, i, -1, "com.example.xie.workbench.lesson.LessonFlowSheet.<anonymous> (LessonSheets.kt:395)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, 966484681, "CC(remember):LessonSheets.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda92
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LessonSheetsKt.LessonFlowSheet$lambda$296$lambda$295$lambda$294(MutableState.this);
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonKt.TextButton((Function0) rememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$LessonSheetsKt.INSTANCE.getLambda$1761272889$app(), composer, 805306374, Videoio.CAP_PROP_XI_DEBOUNCE_POL);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit LessonFlowSheet$lambda$296$lambda$295$lambda$294(MutableState mutableState) {
        LessonFlowSheet$lambda$275(mutableState, false);
        return Unit.INSTANCE;
    }

    public static final void LessonPageParametersSheet(final WorkbenchState workbenchState, Composer composer, final int i) {
        int i2;
        Float floatOrNull;
        final WorkbenchState state = workbenchState;
        Intrinsics.checkNotNullParameter(state, "state");
        Composer startRestartGroup = composer.startRestartGroup(-896451142);
        ComposerKt.sourceInformation(startRestartGroup, "C(LessonPageParametersSheet)N(state)401@25548L42,401@25532L58,401@25621L43,401@25605L59,402@25700L36,402@25684L52,403@25772L45,403@25756L61,405@26005L18,405@26031L359,408@26391L630,405@25968L1053:LessonSheets.kt#l1jo0e");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(state) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        boolean z = false;
        if (startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-896451142, i2, -1, "com.example.xie.workbench.lesson.LessonPageParametersSheet (LessonSheets.kt:399)");
            }
            final EditorDraft editorDraft = (EditorDraft) MapsKt.getValue(state.getDrafts(), state.currentMode());
            final LessonPage page = editorDraft.getLesson().page(editorDraft.getPage());
            Object[] objArr = new Object[0];
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1798885636, "CC(remember):LessonSheets.kt#9igjgp");
            boolean changedInstance = startRestartGroup.changedInstance(page);
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda106
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        MutableState mutableStateOf$default;
                        mutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(EditorScreensKt.measureLabel(LessonPage.this.getWidth()), null, 2, null);
                        return mutableStateOf$default;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final MutableState mutableState = (MutableState) RememberSaveableKt.rememberSaveable(objArr, (Function0) rememberedValue, startRestartGroup, 0);
            Object[] objArr2 = new Object[0];
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1798887973, "CC(remember):LessonSheets.kt#9igjgp");
            boolean changedInstance2 = startRestartGroup.changedInstance(page);
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda107
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        MutableState mutableStateOf$default;
                        mutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(EditorScreensKt.measureLabel(LessonPage.this.getHeight()), null, 2, null);
                        return mutableStateOf$default;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final MutableState mutableState2 = (MutableState) RememberSaveableKt.rememberSaveable(objArr2, (Function0) rememberedValue2, startRestartGroup, 0);
            Object[] objArr3 = new Object[0];
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1798890494, "CC(remember):LessonSheets.kt#9igjgp");
            boolean changedInstance3 = startRestartGroup.changedInstance(page);
            Object rememberedValue3 = startRestartGroup.rememberedValue();
            if (changedInstance3 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function0() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda108
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        MutableState mutableStateOf$default;
                        mutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(LessonPage.this.getOutputBorders()), null, 2, null);
                        return mutableStateOf$default;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final MutableState mutableState3 = (MutableState) RememberSaveableKt.rememberSaveable(objArr3, (Function0) rememberedValue3, startRestartGroup, 0);
            Object[] objArr4 = new Object[0];
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1798892807, "CC(remember):LessonSheets.kt#9igjgp");
            boolean changedInstance4 = startRestartGroup.changedInstance(page);
            Object rememberedValue4 = startRestartGroup.rememberedValue();
            if (changedInstance4 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = new Function0() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda109
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        MutableFloatState mutableFloatStateOf;
                        mutableFloatStateOf = PrimitiveSnapshotStateKt.mutableFloatStateOf(LessonPage.this.getBackgroundOpacity());
                        return mutableFloatStateOf;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue4);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final MutableFloatState mutableFloatState = (MutableFloatState) RememberSaveableKt.rememberSaveable(objArr4, (Function0) rememberedValue4, startRestartGroup, 0);
            Float floatOrNull2 = StringsKt.toFloatOrNull(LessonPageParametersSheet$lambda$300(mutableState));
            if (floatOrNull2 != null) {
                float floatValue = floatOrNull2.floatValue();
                if (Math.abs(floatValue) <= Float.MAX_VALUE && 1.0f <= floatValue && floatValue <= 1000.0f && (floatOrNull = StringsKt.toFloatOrNull(LessonPageParametersSheet$lambda$304(mutableState2))) != null) {
                    float floatValue2 = floatOrNull.floatValue();
                    if (Math.abs(floatValue2) <= Float.MAX_VALUE && 1.0f <= floatValue2 && floatValue2 <= 1000.0f) {
                        z = true;
                    }
                }
            }
            String str = editorDraft.getMode().getLabel() + "页面参数";
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1798900236, "CC(remember):LessonSheets.kt#9igjgp");
            boolean changedInstance5 = startRestartGroup.changedInstance(state);
            Object rememberedValue5 = startRestartGroup.rememberedValue();
            if (changedInstance5 || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                rememberedValue5 = new Function0() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda110
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LessonSheetsKt.LessonPageParametersSheet$lambda$317$lambda$316(WorkbenchState.this);
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue5);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final boolean z2 = z;
            ComposableLambda rememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(1516953111, true, new Function2() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda111
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return LessonSheetsKt.LessonPageParametersSheet$lambda$323(z2, state, mutableState, mutableState2, mutableState3, editorDraft, mutableFloatState, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, startRestartGroup, 54);
            state = workbenchState;
            EditorSheetsKt.SheetFrame(str, (Function0) rememberedValue5, rememberComposableLambda, false, ComposableLambdaKt.rememberComposableLambda(-588859735, true, new Function3() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda113
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return LessonSheetsKt.LessonPageParametersSheet$lambda$335(MutableState.this, page, mutableFloatState, workbenchState, mutableState, mutableState2, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, startRestartGroup, 54), startRestartGroup, 24960, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda114
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return LessonSheetsKt.LessonPageParametersSheet$lambda$336(WorkbenchState.this, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final String LessonPageParametersSheet$lambda$300(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final String LessonPageParametersSheet$lambda$304(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final boolean LessonPageParametersSheet$lambda$308(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void LessonPageParametersSheet$lambda$309(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final float LessonPageParametersSheet$lambda$312(MutableFloatState mutableFloatState) {
        return mutableFloatState.getFloatValue();
    }

    static final Unit LessonPageParametersSheet$lambda$317$lambda$316(WorkbenchState workbenchState) {
        workbenchState.setSheet(null);
        return Unit.INSTANCE;
    }

    static final Unit LessonPageParametersSheet$lambda$323(boolean z, final WorkbenchState workbenchState, final MutableState mutableState, final MutableState mutableState2, final MutableState mutableState3, final EditorDraft editorDraft, final MutableFloatState mutableFloatState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C405@26116L273,405@26032L357:LessonSheets.kt#l1jo0e");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1516953111, i, -1, "com.example.xie.workbench.lesson.LessonPageParametersSheet.<anonymous> (LessonSheets.kt:405)");
            }
            Modifier testTag = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "save_parameters");
            ComposerKt.sourceInformationMarkerStart(composer, 1798029320, "CC(remember):LessonSheets.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(workbenchState) | composer.changed(mutableState) | composer.changed(mutableState2) | composer.changed(mutableState3) | composer.changedInstance(editorDraft) | composer.changed(mutableFloatState);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                Function0 function0 = new Function0() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda124
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LessonSheetsKt.LessonPageParametersSheet$lambda$323$lambda$322$lambda$321(WorkbenchState.this, mutableState, mutableState2, mutableState3, editorDraft, mutableFloatState);
                    }
                };
                composer.updateRememberedValue(function0);
                rememberedValue = function0;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.PrimaryButton("保存", testTag, z, null, (Function0) rememberedValue, composer, 54, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit LessonPageParametersSheet$lambda$323$lambda$322$lambda$321(WorkbenchState workbenchState, final MutableState mutableState, final MutableState mutableState2, final MutableState mutableState3, final EditorDraft editorDraft, final MutableFloatState mutableFloatState) {
        workbenchState.updateDraft(workbenchState.currentMode(), new Function1() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda120
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LessonSheetsKt.m301xa58a63b5(MutableState.this, mutableState2, mutableState3, (EditorDraft) obj);
            }
        });
        LessonDocumentKt.updateLesson(workbenchState, new Function1() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda121
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LessonSheetsKt.m302xa58a63cc(EditorDraft.this, mutableFloatState, (LessonDocument) obj);
            }
        });
        workbenchState.setSheet(null);
        return Unit.INSTANCE;
    }

    /* renamed from: LessonPageParametersSheet$lambda$323$lambda$322$lambda$321$lambda$318 */
    static final EditorDraft m301xa58a63b5(MutableState mutableState, MutableState mutableState2, MutableState mutableState3, EditorDraft it) {
        EditorDraft copy;
        Intrinsics.checkNotNullParameter(it, "it");
        copy = it.copy((r29 & 1) != 0 ? it.mode : null, (r29 & 2) != 0 ? it.text : null, (r29 & 4) != 0 ? it.parameters : PageParameters.copy$default(it.getParameters(), Float.parseFloat(LessonPageParametersSheet$lambda$300(mutableState)), Float.parseFloat(LessonPageParametersSheet$lambda$304(mutableState2)), 0, 0, 0, 0.0f, 0.0f, 0.0f, 0.0f, null, null, 0, 0, false, false, LessonPageParametersSheet$lambda$308(mutableState3), false, false, 0.0f, false, 0, 0, 4161532, null), (r29 & 8) != 0 ? it.page : 0, (r29 & 16) != 0 ? it.asset : null, (r29 & 32) != 0 ? it.fontChoices : null, (r29 & 64) != 0 ? it.saved : false, (r29 & 128) != 0 ? it.desktopExtensions : null, (r29 & 256) != 0 ? it.writingEffects : null, (r29 & 512) != 0 ? it.baselineOverrides : null, (r29 & 1024) != 0 ? it.fondant : null, (r29 & 2048) != 0 ? it.grid : null, (r29 & 4096) != 0 ? it.note : null, (r29 & 8192) != 0 ? it.lesson : null);
        return copy;
    }

    /* renamed from: LessonPageParametersSheet$lambda$323$lambda$322$lambda$321$lambda$320 */
    static final LessonDocument m302xa58a63cc(EditorDraft editorDraft, final MutableFloatState mutableFloatState, LessonDocument it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.replacePage(editorDraft.getPage(), new Function1() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda95
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LessonSheetsKt.m303x8cdbe316(MutableFloatState.this, (LessonPage) obj);
            }
        });
    }

    /* renamed from: LessonPageParametersSheet$lambda$323$lambda$322$lambda$321$lambda$320$lambda$319 */
    static final LessonPage m303x8cdbe316(MutableFloatState mutableFloatState, LessonPage p) {
        Intrinsics.checkNotNullParameter(p, "p");
        return LessonPage.copy$default(p, null, null, 0.0f, 0.0f, null, LessonPageParametersSheet$lambda$312(mutableFloatState), null, false, null, 0, 991, null);
    }

    static final Unit LessonPageParametersSheet$lambda$335(final MutableState mutableState, LessonPage lessonPage, final MutableFloatState mutableFloatState, final WorkbenchState workbenchState, final MutableState mutableState2, final MutableState mutableState3, ColumnScope SheetFrame, Composer composer, int i) {
        String str;
        Intrinsics.checkNotNullParameter(SheetFrame, "$this$SheetFrame");
        ComposerKt.sourceInformation(composer, "C409@26401L247,413@26703L12,413@26657L59,418@26985L30,418@26938L77:LessonSheets.kt#l1jo0e");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-588859735, i, -1, "com.example.xie.workbench.lesson.LessonPageParametersSheet.<anonymous> (LessonSheets.kt:409)");
            }
            Arrangement.HorizontalOrVertical m1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C0747Dp.m8149constructorimpl(12.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(m1317spacedBy0680j_4, Alignment.INSTANCE.getTop(), composer, 6);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, companion);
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
            ComposerKt.sourceInformationMarkerStart(composer, -430341747, "C410@26491L10,410@26469L77,411@26582L11,411@26559L79:LessonSheets.kt#l1jo0e");
            String LessonPageParametersSheet$lambda$300 = LessonPageParametersSheet$lambda$300(mutableState2);
            ComposerKt.sourceInformationMarkerStart(composer, 2064328535, "CC(remember):LessonSheets.kt#9igjgp");
            boolean changed = composer.changed(mutableState2);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda85
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return LessonSheetsKt.m304x6292d8d1(MutableState.this, (String) obj);
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.NumberField("宽", LessonPageParametersSheet$lambda$300, (Function1) rememberedValue, TestTagKt.testTag(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), "field_宽"), "mm", null, false, composer, 24582, 96);
            String LessonPageParametersSheet$lambda$304 = LessonPageParametersSheet$lambda$304(mutableState3);
            ComposerKt.sourceInformationMarkerStart(composer, 2064331448, "CC(remember):LessonSheets.kt#9igjgp");
            boolean changed2 = composer.changed(mutableState3);
            Object rememberedValue2 = composer.rememberedValue();
            if (changed2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function1() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda86
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return LessonSheetsKt.m305x71f62391(MutableState.this, (String) obj);
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            Composer composer2 = composer;
            ComponentsKt.NumberField("高", LessonPageParametersSheet$lambda$304, (Function1) rememberedValue2, TestTagKt.testTag(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), "field_高"), "mm", null, false, composer2, 24582, 96);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            boolean LessonPageParametersSheet$lambda$308 = LessonPageParametersSheet$lambda$308(mutableState);
            ComposerKt.sourceInformationMarkerStart(composer2, 1041487733, "CC(remember):LessonSheets.kt#9igjgp");
            boolean changed3 = composer2.changed(mutableState);
            Object rememberedValue3 = composer2.rememberedValue();
            if (changed3 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function1() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda87
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return LessonSheetsKt.LessonPageParametersSheet$lambda$335$lambda$330$lambda$329(MutableState.this, ((Boolean) obj).booleanValue());
                    }
                };
                composer2.updateRememberedValue(rememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComponentsKt.ToggleSetting("输出边框", null, LessonPageParametersSheet$lambda$308, false, false, false, (Function1) rememberedValue3, composer2, 6, 58);
            if (lessonPage.getBackground().length() > 0) {
                composer2.startReplaceGroup(-2073560115);
                ComposerKt.sourceInformation(composer2, "415@26804L10,415@26771L55,416@26857L15,416@26839L80");
                str = "CC(remember):LessonSheets.kt#9igjgp";
                LocalizedUiKt.m8673UiTextIbK3jfQ("背景透明度", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getTitleSmall(), false, composer, 6, 0, 196606);
                float LessonPageParametersSheet$lambda$312 = 1.0f - LessonPageParametersSheet$lambda$312(mutableFloatState);
                ComposerKt.sourceInformationMarkerStart(composer, 1041492664, str);
                boolean changed4 = composer.changed(mutableFloatState);
                Object rememberedValue4 = composer.rememberedValue();
                if (changed4 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue4 = new Function1() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda88
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return LessonSheetsKt.LessonPageParametersSheet$lambda$335$lambda$332$lambda$331(MutableFloatState.this, ((Float) obj).floatValue());
                        }
                    };
                    composer.updateRememberedValue(rememberedValue4);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                SliderKt.Slider(LessonPageParametersSheet$lambda$312, (Function1) rememberedValue4, TestTagKt.testTag(Modifier.INSTANCE, "lesson_background_opacity"), false, null, 0, null, null, null, composer, KyberEngine.KyberPolyBytes, 504);
                composer2 = composer;
            } else {
                str = "CC(remember):LessonSheets.kt#9igjgp";
                composer2.startReplaceGroup(-2100109383);
            }
            composer2.endReplaceGroup();
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composer2, 1041496775, str);
            boolean changedInstance = composer2.changedInstance(workbenchState);
            Object rememberedValue5 = composer2.rememberedValue();
            if (changedInstance || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                rememberedValue5 = new Function0() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda89
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LessonSheetsKt.LessonPageParametersSheet$lambda$335$lambda$334$lambda$333(WorkbenchState.this);
                    }
                };
                composer2.updateRememberedValue(rememberedValue5);
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComponentsKt.SecondaryButton("书写效果", fillMaxWidth$default, false, false, (Function0) rememberedValue5, composer2, 54, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* renamed from: LessonPageParametersSheet$lambda$335$lambda$328$lambda$325$lambda$324 */
    static final Unit m304x6292d8d1(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* renamed from: LessonPageParametersSheet$lambda$335$lambda$328$lambda$327$lambda$326 */
    static final Unit m305x71f62391(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    static final Unit LessonPageParametersSheet$lambda$335$lambda$330$lambda$329(MutableState mutableState, boolean z) {
        LessonPageParametersSheet$lambda$309(mutableState, z);
        return Unit.INSTANCE;
    }

    static final Unit LessonPageParametersSheet$lambda$335$lambda$332$lambda$331(MutableFloatState mutableFloatState, float f) {
        mutableFloatState.setFloatValue(1.0f - f);
        return Unit.INSTANCE;
    }

    static final Unit LessonPageParametersSheet$lambda$335$lambda$334$lambda$333(WorkbenchState workbenchState) {
        workbenchState.setSheet("writingEffects");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Pair<String, String> LessonAddSheet$lambda$57(State<Pair<String, String>> state) {
        return state.getValue();
    }

    static final DisposableEffectResult LessonAddSheet$lambda$62$lambda$61(final Activity activity, final WorkbenchState workbenchState, final String str, final Context context, final Function1 function1, final State state, DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        return new DisposableEffectResult() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$LessonAddSheet$lambda$62$lambda$61$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
                Pair LessonAddSheet$lambda$57;
                Pair LessonAddSheet$lambda$572;
                Activity activity2 = activity;
                if ((activity2 == null || !activity2.isFinishing()) && Intrinsics.areEqual(workbenchState.getSheet(), str)) {
                    return;
                }
                LessonCamera lessonCamera = LessonCamera.INSTANCE;
                Context context2 = context;
                LessonAddSheet$lambda$57 = LessonSheetsKt.LessonAddSheet$lambda$57(state);
                lessonCamera.discard(context2, (String) LessonAddSheet$lambda$57.getFirst());
                LessonCamera lessonCamera2 = LessonCamera.INSTANCE;
                Context context3 = context;
                LessonAddSheet$lambda$572 = LessonSheetsKt.LessonAddSheet$lambda$57(state);
                lessonCamera2.discard(context3, (String) LessonAddSheet$lambda$572.getSecond());
                function1.invoke(false);
            }
        };
    }

    private static final float LessonAddSheet$lambda$114$lambda$85(State<Float> state) {
        return state.getValue().floatValue();
    }
}
