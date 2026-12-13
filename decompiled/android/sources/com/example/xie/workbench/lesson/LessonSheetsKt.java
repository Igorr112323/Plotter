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
import androidx.compose.p000ui.unit.C1364Dp;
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
import java.io.IOException;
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
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KFunction;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import org.bouncycastle.i18n.TextBundle;
import org.bouncycastle.pqc.crypto.crystals.kyber.KyberEngine;
import org.opencv.videoio.Videoio;

/* JADX INFO: compiled from: LessonSheets.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000J\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u0014\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u0001¢\u0006\u0002\u0010\u0006\u001a\u0015\u0010\u0007\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0001¢\u0006\u0002\u0010\b\u001a\u0014\u0010\t\u001a\u00020\u0001*\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH\u0002\u001a\u0015\u0010\f\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0001¢\u0006\u0002\u0010\b\u001a\u0015\u0010\r\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0001¢\u0006\u0002\u0010\b\u001a\u0015\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0001¢\u0006\u0002\u0010\b¨\u0006\u000f²\u0006\n\u0010\u0010\u001a\u00020\u0005X\u008a\u008e\u0002²\u0006\n\u0010\u0011\u001a\u00020\u0012X\u008a\u008e\u0002²\u0006\n\u0010\u0013\u001a\u00020\u0012X\u008a\u008e\u0002²\u0006\n\u0010\u0014\u001a\u00020\u0012X\u008a\u008e\u0002²\u0006\n\u0010\u0015\u001a\u00020\u0012X\u008a\u008e\u0002²\u0006\n\u0010\u0016\u001a\u00020\u000bX\u008a\u008e\u0002²\u0006\f\u0010\u0017\u001a\u0004\u0018\u00010\u0012X\u008a\u008e\u0002²\u0006\f\u0010\u0018\u001a\u0004\u0018\u00010\u0012X\u008a\u008e\u0002²\u0006\f\u0010\u0019\u001a\u0004\u0018\u00010\u0012X\u008a\u008e\u0002²\u0006\f\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u008a\u008e\u0002²\u0006\n\u0010\u001c\u001a\u00020\u0005X\u008a\u008e\u0002²\u0006\n\u0010\u001d\u001a\u00020\u0005X\u008a\u008e\u0002²\u0006\f\u0010\u001e\u001a\u0004\u0018\u00010\u0012X\u008a\u008e\u0002²\u0006\f\u0010\u001f\u001a\u0004\u0018\u00010 X\u008a\u008e\u0002²\u0006\u001a\u0010!\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u00120\"X\u008a\u0084\u0002²\u0006\n\u0010#\u001a\u00020$X\u008a\u0084\u0002²\u0006\n\u0010%\u001a\u00020\u0005X\u008a\u008e\u0002²\u0006\n\u0010&\u001a\u00020\u0012X\u008a\u008e\u0002²\u0006\n\u0010'\u001a\u00020\u0012X\u008a\u008e\u0002²\u0006\n\u0010\u0011\u001a\u00020\u0012X\u008a\u008e\u0002²\u0006\n\u0010\u0013\u001a\u00020\u0012X\u008a\u008e\u0002²\u0006\n\u0010(\u001a\u00020\u0012X\u008a\u008e\u0002²\u0006\n\u0010)\u001a\u00020\u0012X\u008a\u008e\u0002²\u0006\n\u0010*\u001a\u00020\u0005X\u008a\u008e\u0002²\u0006\n\u0010+\u001a\u00020\u0012X\u008a\u008e\u0002²\u0006\n\u0010,\u001a\u00020\u0012X\u008a\u008e\u0002²\u0006\n\u0010-\u001a\u00020\u0012X\u008a\u008e\u0002²\u0006\n\u0010.\u001a\u00020\u0012X\u008a\u008e\u0002²\u0006\n\u0010/\u001a\u000200X\u008a\u008e\u0002²\u0006\n\u00101\u001a\u00020\u0005X\u008a\u008e\u0002²\u0006\n\u0010\u0011\u001a\u00020\u0012X\u008a\u008e\u0002²\u0006\n\u0010\u0013\u001a\u00020\u0012X\u008a\u008e\u0002²\u0006\n\u00102\u001a\u00020\u0005X\u008a\u008e\u0002²\u0006\n\u00103\u001a\u00020$X\u008a\u008e\u0002"}, m444d2 = {"LessonAddSheet", "", "state", "Lcom/example/xie/workbench/WorkbenchState;", "initialAppend", "", "(Lcom/example/xie/workbench/WorkbenchState;ZLandroidx/compose/runtime/Composer;II)V", "LessonPagesSheet", "(Lcom/example/xie/workbench/WorkbenchState;Landroidx/compose/runtime/Composer;I)V", "moveLessonPage", "delta", "", "LessonElementSheet", "LessonFlowSheet", "LessonPageParametersSheet", "app", "appendPages", "width", "", "height", "first", "last", "rotation", "uri", "captureName", "pendingCaptureName", "scanCorners", "", "editingScan", "pickingFile", NotificationCompat.CATEGORY_STATUS, "job", "Lkotlinx/coroutines/Job;", "cameraFiles", "Lkotlin/Pair;", "sizeWarningAlpha", "", "confirmDelete", "x", OperatorName.CURVE_TO_REPLICATE_FINAL_POINT, "lines", "padding", "fit", "size", "spacing", "rowSpacing", "content", "formulaMode", "Lcom/example/xie/workbench/writing/NoteFormulaMode;", "discard", "borders", "opacity"}, m445k = 2, m446mv = {2, 2, 0}, m448xi = 48)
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

    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r23v0 androidx.compose.runtime.MutableState
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.dex.visitors.ModVisitor.anonymousCallArgMod(ModVisitor.java:535)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.ModVisitor.processAnonymousConstructor(ModVisitor.java:528)
        	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:111)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
        */
    public static final void LessonAddSheet(final com.example.xie.workbench.WorkbenchState r41, boolean r42, androidx.compose.runtime.Composer r43, final int r44, final int r45) {
        /*
            Method dump skipped, instruction units count: 2266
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
    public static final void LessonAddSheet$releaseCapture(Context context, MutableState<String> mutableState, MutableState<float[]> mutableState2, MutableState<Boolean> mutableState3) throws IOException {
        LessonCamera.INSTANCE.discard(context, LessonAddSheet$lambda$33(mutableState));
        mutableState.setValue(null);
        mutableState2.setValue(null);
        LessonAddSheet$lambda$46(mutableState3, false);
    }

    private static final void LessonAddSheet$syncRecovery(Function1<? super Boolean, Unit> function1, MutableState<Boolean> mutableState, MutableState<String> mutableState2, MutableState<String> mutableState3) {
        function1.invoke(Boolean.valueOf((!LessonAddSheet$lambda$49(mutableState) && LessonAddSheet$lambda$37(mutableState2) == null && LessonAddSheet$lambda$29(mutableState3) == null) ? false : true));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void LessonAddSheet$dismiss(Context context, Function1<? super Boolean, Unit> function1, WorkbenchState workbenchState, MutableState<Job> mutableState, MutableState<String> mutableState2, MutableState<float[]> mutableState3, MutableState<Boolean> mutableState4, MutableState<String> mutableState5) throws IOException {
        Job jobLessonAddSheet$lambda$55 = LessonAddSheet$lambda$55(mutableState);
        if (jobLessonAddSheet$lambda$55 != null) {
            Job.DefaultImpls.cancel$default(jobLessonAddSheet$lambda$55, (CancellationException) null, 1, (Object) null);
        }
        LessonAddSheet$releaseCapture(context, mutableState2, mutableState3, mutableState4);
        LessonCamera.INSTANCE.discard(context, LessonAddSheet$lambda$37(mutableState5));
        mutableState5.setValue(null);
        function1.invoke(false);
        workbenchState.setSheet(null);
    }

    private static final void LessonAddSheet$addPages(NoteDemoStep noteDemoStep, boolean z, CoroutineScope coroutineScope, MutableState<Job> mutableState, MutableState<Boolean> mutableState2, MutableState<String> mutableState3, MutableState<String> mutableState4, MutableState<String> mutableState5, MutableState<String> mutableState6, MutableState<String> mutableState7, MutableIntState mutableIntState, MutableState<String> mutableState8, MutableState<String> mutableState9, MutableState<float[]> mutableState10, MutableState<String> mutableState11, MutableState<Boolean> mutableState12, WorkbenchState workbenchState, Function1<? super Boolean, Unit> function1, Context context, MutableState<Boolean> mutableState13, boolean z2) {
        String strLessonAddSheet$lambda$29;
        if (noteDemoStep == null && LessonAddSheet$lambda$55(mutableState) == null && !LessonAddSheet$lambda$49(mutableState2) && LessonAddSheet$lambda$37(mutableState3) == null && (strLessonAddSheet$lambda$29 = LessonAddSheet$lambda$29(mutableState4)) != null) {
            Float floatOrNull = StringsKt.toFloatOrNull(LessonAddSheet$lambda$8(mutableState5));
            Float floatOrNull2 = StringsKt.toFloatOrNull(LessonAddSheet$lambda$13(mutableState6));
            if (z && floatOrNull != null && floatOrNull2 != null) {
                int iLessonAddSheet$lambda$25 = LessonAddSheet$lambda$25(mutableIntState);
                Integer intOrNull = StringsKt.toIntOrNull(LessonAddSheet$lambda$17(mutableState8));
                int iIntValue = intOrNull != null ? intOrNull.intValue() : 0;
                Integer intOrNull2 = StringsKt.toIntOrNull(LessonAddSheet$lambda$21(mutableState9));
                int iIntValue2 = intOrNull2 != null ? intOrNull2.intValue() : 0;
                float[] fArrLessonAddSheet$lambda$41 = LessonAddSheet$lambda$41(mutableState10);
                if (LessonAddSheet$lambda$33(mutableState11) == null || fArrLessonAddSheet$lambda$41 != null) {
                    mutableState.setValue(BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new LessonSheetsKt$LessonAddSheet$addPages$1(fArrLessonAddSheet$lambda$41, z2, workbenchState, function1, mutableState7, context, strLessonAddSheet$lambda$29, floatOrNull, floatOrNull2, iLessonAddSheet$lambda$25, iIntValue, iIntValue2, coroutineScope, LessonAddSheet$lambda$2(mutableState12), mutableState11, mutableState10, mutableState13, mutableState, null), 3, null));
                    return;
                }
                return;
            }
            mutableState7.setValue("请输入有效宽高");
        }
    }

    static final Unit LessonAddSheet$lambda$66$lambda$65(MutableState mutableState, Context context, MutableState mutableState2, MutableState mutableState3, MutableState mutableState4, MutableState mutableState5, MutableState mutableState6, Function1 function1, MutableState mutableState7, Uri uri) throws IOException {
        LessonAddSheet$lambda$50(mutableState, false);
        if (uri != null) {
            LessonAddSheet$releaseCapture(context, mutableState2, mutableState3, mutableState4);
            mutableState5.setValue(uri.toString());
            mutableState6.setValue("已选择文件");
        }
        LessonAddSheet$syncRecovery(function1, mutableState, mutableState7, mutableState5);
        return Unit.INSTANCE;
    }

    static final Unit LessonAddSheet$lambda$68$lambda$67(Context context, MutableState mutableState, MutableState mutableState2, MutableState mutableState3, MutableState mutableState4, MutableState mutableState5, MutableIntState mutableIntState, MutableState mutableState6, MutableState mutableState7, MutableState mutableState8, Function1 function1, MutableState mutableState9, boolean z) throws IOException {
        String strLessonAddSheet$lambda$37 = LessonAddSheet$lambda$37(mutableState);
        mutableState.setValue(null);
        if (strLessonAddSheet$lambda$37 != null) {
            if (z && LessonCamera.INSTANCE.hasPhoto(context, strLessonAddSheet$lambda$37)) {
                LessonAddSheet$releaseCapture(context, mutableState2, mutableState3, mutableState4);
                mutableState2.setValue(strLessonAddSheet$lambda$37);
                String string = LessonCamera.INSTANCE.uri(context, strLessonAddSheet$lambda$37).toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                mutableState5.setValue(string);
                mutableIntState.setIntValue(0);
                mutableState6.setValue("1");
                mutableState7.setValue("1");
                LessonAddSheet$lambda$46(mutableState4, true);
                mutableState8.setValue(null);
            } else {
                LessonCamera.INSTANCE.discard(context, strLessonAddSheet$lambda$37);
                mutableState8.setValue(z ? "没有获取到照片，请重拍" : "已取消拍照");
            }
        }
        LessonAddSheet$syncRecovery(function1, mutableState9, mutableState, mutableState5);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void LessonAddSheet$takePhoto(NoteDemoStep noteDemoStep, boolean z, boolean z2, Context context, ManagedActivityResultLauncher<Uri, Boolean> managedActivityResultLauncher, MutableState<String> mutableState, MutableState<String> mutableState2, Function1<? super Boolean, Unit> function1, MutableState<Boolean> mutableState3, MutableState<String> mutableState4) throws IOException {
        if (noteDemoStep == null && z && z2) {
            try {
                String strCreate = LessonCamera.INSTANCE.create(context);
                mutableState.setValue(strCreate);
                mutableState2.setValue(null);
                LessonAddSheet$syncRecovery(function1, mutableState3, mutableState, mutableState4);
                managedActivityResultLauncher.launch(LessonCamera.INSTANCE.uri(context, strCreate));
            } catch (Exception unused) {
                LessonCamera.INSTANCE.discard(context, LessonAddSheet$lambda$37(mutableState));
                mutableState.setValue(null);
                LessonAddSheet$syncRecovery(function1, mutableState3, mutableState, mutableState4);
                mutableState2.setValue("无法打开相机，请检查设备相机后重试");
            }
        }
    }

    static final Unit LessonAddSheet$lambda$71$lambda$70(MutableState mutableState, MutableState mutableState2, Context context, MutableState mutableState3, MutableState mutableState4, Function1 function1, MutableState mutableState5, MutableState mutableState6) throws IOException {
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
        Composer composer2;
        NoteDemoStep noteDemoStep2;
        Composer composer3;
        ComposerKt.sourceInformation(composer, "C167@8707L422:LessonSheets.kt#l1jo0e");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1535396005, i, -1, "com.example.xie.workbench.lesson.LessonAddSheet.<anonymous> (LessonSheets.kt:167)");
            }
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(12.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_4, Alignment.INSTANCE.getTop(), composer, 6);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierFillMaxWidth$default);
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
            Updater.m4644setimpl(composerM4636constructorimpl, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(composerM4636constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(composerM4636constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(composerM4636constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(composerM4636constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 1158530854, "C169@8976L19,169@8879L116,170@9101L18,170@9008L111:LessonSheets.kt#l1jo0e");
            boolean z4 = (LessonAddSheet$lambda$29(mutableState3) != null || z) && z2 && z3;
            Modifier modifierTestTag = TestTagKt.testTag(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), "lesson_background_only");
            ComposerKt.sourceInformationMarkerStart(composer, -2040832780, "CC(remember):LessonSheets.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(noteDemoStep) | composer.changed(mutableState) | composer.changed(mutableState2) | composer.changed(mutableState3) | composer.changed(mutableState4) | composer.changed(mutableState5) | composer.changed(z2) | composer.changed(mutableIntState) | composer.changed(mutableState6) | composer.changed(mutableState7) | composer.changed(mutableState8) | composer.changed(mutableState9) | composer.changed(mutableState10) | composer.changedInstance(coroutineScope) | composer.changedInstance(context) | composer.changedInstance(workbenchState) | composer.changed(mutableState11) | composer.changed(function1);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda70
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LessonSheetsKt.LessonAddSheet$lambda$82$lambda$81$lambda$78$lambda$77(noteDemoStep, z2, coroutineScope, mutableState12, mutableState, mutableState2, mutableState3, mutableState4, mutableState5, mutableState13, mutableIntState, mutableState6, mutableState7, mutableState8, mutableState9, mutableState10, workbenchState, function1, context, mutableState11);
                    }
                };
                composer2 = composer;
                noteDemoStep2 = noteDemoStep;
                composer2.updateRememberedValue(objRememberedValue);
            } else {
                composer2 = composer;
                noteDemoStep2 = noteDemoStep;
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            boolean z5 = z4;
            ComponentsKt.SecondaryButton("仅添加背景", modifierTestTag, false, z5, (Function0) objRememberedValue, composer2, 6, 4);
            Composer composer4 = composer2;
            Modifier modifierTestTag2 = TestTagKt.testTag(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), "lesson_recognize");
            ComposerKt.sourceInformationMarkerStart(composer4, -2040828781, "CC(remember):LessonSheets.kt#9igjgp");
            boolean zChangedInstance2 = composer4.changedInstance(noteDemoStep2) | composer4.changed(r5) | composer4.changed(r6) | composer4.changed(r7) | composer4.changed(r8) | composer4.changed(r9) | composer4.changed(r2) | composer4.changed(r11) | composer4.changed(mutableState6) | composer4.changed(mutableState7) | composer4.changed(mutableState8) | composer4.changed(mutableState9) | composer4.changed(mutableState10) | composer4.changedInstance(coroutineScope) | composer4.changedInstance(context) | composer4.changedInstance(workbenchState) | composer4.changed(mutableState11) | composer4.changed(function1);
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                final NoteDemoStep noteDemoStep3 = noteDemoStep2;
                objRememberedValue2 = new Function0() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda71
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LessonSheetsKt.LessonAddSheet$lambda$82$lambda$81$lambda$80$lambda$79(noteDemoStep3, z2, coroutineScope, mutableState12, mutableState, mutableState2, mutableState3, mutableState4, mutableState5, mutableState13, mutableIntState, mutableState6, mutableState7, mutableState8, mutableState9, mutableState10, workbenchState, function1, context, mutableState11);
                    }
                };
                composer3 = composer;
                composer3.updateRememberedValue(objRememberedValue2);
            } else {
                composer3 = composer;
            }
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComponentsKt.SecondaryButton("添加表格+背景", modifierTestTag2, false, z5, (Function0) objRememberedValue2, composer3, 6, 4);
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
        Object obj;
        int i2;
        NoteDemoStep noteDemoStep2;
        Composer composer2;
        String str2;
        String str3;
        Intrinsics.checkNotNullParameter(SheetFrame, "$this$SheetFrame");
        ComposerKt.sourceInformation(composer, "C173@9175L57,174@9337L155,174@9287L244,182@9540L363,187@9912L323,191@10244L930,208@11232L22,208@11183L803:LessonSheets.kt#l1jo0e");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(378505555, i, -1, "com.example.xie.workbench.lesson.LessonAddSheet.<anonymous> (LessonSheets.kt:173)");
            }
            InfiniteTransition infiniteTransitionRememberInfiniteTransition = InfiniteTransitionKt.rememberInfiniteTransition("lesson_size_warning", composer, 6, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1328375250, "CC(remember):LessonSheets.kt#9igjgp");
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda73
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return LessonSheetsKt.LessonAddSheet$lambda$114$lambda$84$lambda$83((KeyframesSpec.KeyframesSpecConfig) obj2);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            final State<Float> stateAnimateFloat = InfiniteTransitionKt.animateFloat(infiniteTransitionRememberInfiniteTransition, 1.0f, 1.0f, AnimationSpecKt.m801infiniteRepeatable9IiC70o$default(AnimationSpecKt.keyframes((Function1) objRememberedValue), null, 0L, 6, null), "lesson_size_warning_alpha", composer, InfiniteTransition.$stable | 25008 | (InfiniteRepeatableSpec.$stable << 9), 0);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(4.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer, 6);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, companion);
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
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -883693524, "C183@9648L10,183@9611L59,184@9759L28,185@9842L10,184@9683L210:LessonSheets.kt#l1jo0e");
            LocalizedUiKt.m8673UiTextIbK3jfQ("格子区域尺寸", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getTitleSmall(), false, composer, 6, 0, 196606);
            Modifier modifierTestTag = TestTagKt.testTag(Modifier.INSTANCE, "lesson_import_size_warning");
            ComposerKt.sourceInformationMarkerStart(composer, 1911160889, "CC(remember):LessonSheets.kt#9igjgp");
            boolean zChanged = composer.changed(stateAnimateFloat);
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda75
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return LessonSheetsKt.LessonAddSheet$lambda$114$lambda$88$lambda$87$lambda$86(stateAnimateFloat, (GraphicsLayerScope) obj2);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            LocalizedUiKt.m8673UiTextIbK3jfQ("（不含白边）", GraphicsLayerModifierKt.graphicsLayer(modifierTestTag, (Function1) objRememberedValue2), CloudColors.INSTANCE.m8565getRed0d7_KjU(), 0L, null, FontWeight.INSTANCE.getBold(), null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodySmall(), false, composer, 196998, 0, 196568);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_5 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(12.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier.Companion companion2 = Modifier.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_5, Alignment.INSTANCE.getTop(), composer, 6);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, companion2);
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
            Updater.m4644setimpl(composerM4636constructorimpl2, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(composerM4636constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(composerM4636constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(composerM4636constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(composerM4636constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -776560446, "C188@10007L14,188@9983L113,189@10134L15,189@10109L116:LessonSheets.kt#l1jo0e");
            String strLessonAddSheet$lambda$8 = LessonAddSheet$lambda$8(mutableState2);
            ComposerKt.sourceInformationMarkerStart(composer, -2103259779, "CC(remember):LessonSheets.kt#9igjgp");
            boolean zChanged2 = composer.changed(mutableState2);
            Object objRememberedValue3 = composer.rememberedValue();
            if (zChanged2 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function1() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda76
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return LessonSheetsKt.LessonAddSheet$lambda$114$lambda$93$lambda$90$lambda$89(mutableState2, (String) obj2);
                    }
                };
                composer.updateRememberedValue(objRememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            String str4 = "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo";
            ComponentsKt.NumberField("宽", strLessonAddSheet$lambda$8, (Function1) objRememberedValue3, TestTagKt.testTag(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), "lesson_import_width"), "mm", null, z, composer, 24582, 32);
            String strLessonAddSheet$lambda$13 = LessonAddSheet$lambda$13(mutableState3);
            ComposerKt.sourceInformationMarkerStart(composer, -2103255714, "CC(remember):LessonSheets.kt#9igjgp");
            boolean zChanged3 = composer.changed(mutableState3);
            Object objRememberedValue4 = composer.rememberedValue();
            if (zChanged3 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = new Function1() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda77
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return LessonSheetsKt.LessonAddSheet$lambda$114$lambda$93$lambda$92$lambda$91(mutableState3, (String) obj2);
                    }
                };
                composer.updateRememberedValue(objRememberedValue4);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.NumberField("高", strLessonAddSheet$lambda$13, (Function1) objRememberedValue4, TestTagKt.testTag(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), "lesson_import_height"), "mm", null, z, composer, 24582, 32);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_6 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(12.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, str4);
            Modifier.Companion companion3 = Modifier.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_6, Alignment.INSTANCE.getTop(), composer, 6);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer, companion3);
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
            Composer composerM4636constructorimpl3 = Updater.m4636constructorimpl(composer);
            Updater.m4644setimpl(composerM4636constructorimpl3, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(composerM4636constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(composerM4636constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(composerM4636constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(composerM4636constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -452542150, "C192@10413L615,192@10315L713,206@11152L11,206@11041L123:LessonSheets.kt#l1jo0e");
            Modifier modifierTestTag2 = TestTagKt.testTag(RowScope.weight$default(rowScopeInstance2, Modifier.INSTANCE, 1.6f, false, 2, null), "lesson_pick_image");
            ComposerKt.sourceInformationMarkerStart(composer, -1122973889, "CC(remember):LessonSheets.kt#9igjgp");
            final MutableState mutableState12 = mutableState4;
            boolean zChangedInstance = composer.changedInstance(noteDemoStep) | composer.changed(mutableState12) | composer.changed(function1) | composer.changed(mutableState5) | composer.changed(mutableState6) | composer.changedInstance(workbenchState) | composer.changedInstance(editorDraft) | composer.changedInstance(managedActivityResultLauncher);
            Object objRememberedValue5 = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                i2 = 1456264949;
                obj = new Function0() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda78
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LessonSheetsKt.LessonAddSheet$lambda$114$lambda$97$lambda$95$lambda$94(noteDemoStep, workbenchState, editorDraft, managedActivityResultLauncher, mutableState12, function1, mutableState5, mutableState6, mutableState7);
                    }
                };
                noteDemoStep2 = noteDemoStep;
                mutableState12 = mutableState12;
                composer.updateRememberedValue(obj);
            } else {
                noteDemoStep2 = noteDemoStep;
                obj = objRememberedValue5;
                i2 = 1456264949;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.SecondaryButton("选择图片 / PDF", modifierTestTag2, false, z, (Function0) obj, composer, 6, 4);
            Modifier modifierTestTag3 = TestTagKt.testTag(RowScope.weight$default(rowScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null), "lesson_take_photo");
            boolean z4 = z && z3;
            ComposerKt.sourceInformationMarkerStart(composer, -1122950845, "CC(remember):LessonSheets.kt#9igjgp");
            boolean zChangedInstance2 = composer.changedInstance(noteDemoStep2) | composer.changed(z) | composer.changed(z3) | composer.changedInstance(context) | composer.changed(mutableState5) | composer.changed(function1) | composer.changed(mutableState12) | composer.changed(mutableState6) | composer.changedInstance(managedActivityResultLauncher2);
            LessonSheetsKt$LessonAddSheet$8$3$2$1 lessonSheetsKt$LessonAddSheet$8$3$2$1RememberedValue = composer.rememberedValue();
            if (zChangedInstance2 || lessonSheetsKt$LessonAddSheet$8$3$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                composer2 = composer;
                lessonSheetsKt$LessonAddSheet$8$3$2$1RememberedValue = new LessonSheetsKt$LessonAddSheet$8$3$2$1(noteDemoStep2, z, z3, context, managedActivityResultLauncher2, mutableState5, mutableState7, function1, mutableState12, mutableState6);
                composer2.updateRememberedValue(lessonSheetsKt$LessonAddSheet$8$3$2$1RememberedValue);
            } else {
                composer2 = composer;
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            Composer composer3 = composer2;
            ComponentsKt.SecondaryButton("拍照", modifierTestTag3, false, z4, (Function0) ((KFunction) lessonSheetsKt$LessonAddSheet$8$3$2$1RememberedValue), composer3, 6, 4);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            float f = 0.0f;
            Object obj2 = null;
            Modifier modifierNoteDemoTarget = NoteDemoControlsKt.noteDemoTarget(SelectableGroupKt.selectableGroup(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null)), "导入方式", composer3, 54);
            ComposerKt.sourceInformationMarkerStart(composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            int i3 = 0;
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer3, 0);
            ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, r3);
            int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
            CompositionLocalMap currentCompositionLocalMap4 = composer3.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composer3, modifierNoteDemoTarget);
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
            Composer composerM4636constructorimpl4 = Updater.m4636constructorimpl(composer3);
            Updater.m4644setimpl(composerM4636constructorimpl4, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(composerM4636constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(composerM4636constructorimpl4, Integer.valueOf(iHashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(composerM4636constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(composerM4636constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer3, -329411077, "C209@11305L10,209@11270L57:LessonSheets.kt#l1jo0e");
            String str5 = "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh";
            int i4 = -553112988;
            String str6 = "CC(remember):LessonSheets.kt#9igjgp";
            int i5 = i2;
            int i6 = 844473419;
            LocalizedUiKt.m8673UiTextIbK3jfQ("导入方式", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer3, MaterialTheme.$stable).getTitleSmall(), false, composer3, 6, 0, 196606);
            Composer composer4 = composer3;
            composer4.startReplaceGroup(-149171326);
            ComposerKt.sourceInformation(composer4, "*213@11664L24,212@11474L488");
            char c = 2;
            for (Pair pair : CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.m451to(false, "新建"), TuplesKt.m451to(true, "追加页面")})) {
                final boolean zBooleanValue = ((Boolean) pair.component1()).booleanValue();
                String str7 = (String) pair.component2();
                int i7 = i6;
                boolean z5 = LessonAddSheet$lambda$2(mutableState8) == zBooleanValue ? 1 : i3;
                Modifier modifierTestTag4 = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, f, 1, obj2), zBooleanValue ? "lesson_import_append" : "lesson_import_new");
                Role roleM7361boximpl = Role.m7361boximpl(Role.INSTANCE.m7373getRadioButtono7Vup1c());
                ComposerKt.sourceInformationMarkerStart(composer4, -149161570, str6);
                boolean zChanged4 = composer4.changed(mutableState8) | composer4.changed(zBooleanValue);
                Object objRememberedValue6 = composer4.rememberedValue();
                if (zChanged4 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue6 = new Function0() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda80
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return LessonSheetsKt.LessonAddSheet$lambda$114$lambda$101$lambda$99$lambda$98(zBooleanValue, mutableState8);
                        }
                    };
                    composer4.updateRememberedValue(objRememberedValue6);
                }
                ComposerKt.sourceInformationMarkerEnd(composer4);
                String str8 = str6;
                int i8 = i4;
                String str9 = str5;
                Modifier modifierM1722selectableoSLSa3U$default = SelectableKt.m1722selectableoSLSa3U$default(modifierTestTag4, z5, z, roleM7361boximpl, null, (Function0) objRememberedValue6, 8, null);
                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                String str10 = str4;
                ComposerKt.sourceInformationMarkerStart(composer4, i7, str10);
                MeasurePolicy measurePolicyRowMeasurePolicy3 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer4, 48);
                ComposerKt.sourceInformationMarkerStart(composer4, -1159599143, str9);
                int iHashCode5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer4, 0));
                CompositionLocalMap currentCompositionLocalMap5 = composer4.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composer4, modifierM1722selectableoSLSa3U$default);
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
                Composer composerM4636constructorimpl5 = Updater.m4636constructorimpl(composer4);
                Updater.m4644setimpl(composerM4636constructorimpl5, measurePolicyRowMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4644setimpl(composerM4636constructorimpl5, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4640initimpl(composerM4636constructorimpl5, Integer.valueOf(iHashCode5), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4642reconcileimpl(composerM4636constructorimpl5, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4644setimpl(composerM4636constructorimpl5, modifierMaterializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer4, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance3 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer4, 1938465071, "C215@11781L86,216@11888L56:LessonSheets.kt#l1jo0e");
                RadioButtonKt.RadioButton(z5, null, SizeKt.m1493size3ABfNKs(Modifier.INSTANCE, C1364Dp.m8149constructorimpl(48.0f)), z, null, null, composer4, Videoio.CAP_PROP_XI_DECIMATION_VERTICAL, 48);
                CloudColors cloudColors = CloudColors.INSTANCE;
                str5 = str9;
                str4 = str10;
                i3 = 0;
                LocalizedUiKt.m8673UiTextIbK3jfQ(str7, null, z ? cloudColors.m8552getBlueStrong0d7_KjU() : cloudColors.m8559getMuted0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composer, 0, 0, 262138);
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
                str6 = str8;
                f = 0.0f;
                obj2 = null;
            }
            String str11 = str6;
            int i9 = i6;
            int i10 = i5;
            Composer composer5 = composer4;
            char c2 = c;
            String str12 = str4;
            int i11 = i4;
            String str13 = str5;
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
                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                str2 = str11;
                ComposerKt.sourceInformationMarkerStart(composer5, -1328287031, str2);
                boolean zChanged5 = composer5.changed(mutableState);
                Object objRememberedValue7 = composer5.rememberedValue();
                if (zChanged5 || objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue7 = new Function0() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda81
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return LessonSheetsKt.LessonAddSheet$lambda$114$lambda$103$lambda$102(mutableState);
                        }
                    };
                    composer5.updateRememberedValue(objRememberedValue7);
                }
                ComposerKt.sourceInformationMarkerEnd(composer5);
                ComponentsKt.SecondaryButton("调整照片", modifierFillMaxWidth$default, false, z, (Function0) objRememberedValue7, composer5, 54, 4);
                composer5.endReplaceGroup();
            } else {
                str2 = str11;
                if (LessonAddSheet$lambda$29(mutableState6) != null || z2) {
                    composer5.startReplaceGroup(1772860995);
                    ComposerKt.sourceInformation(composer5, "223@12228L10,223@12184L65,224@12262L260,228@12598L53,228@12535L117");
                    LocalizedUiKt.m8673UiTextIbK3jfQ("PDF页码（图片无需填写）", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer5, MaterialTheme.$stable).getBodySmall(), false, composer5, 6, 0, 196606);
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_7 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(12.0f));
                    ComposerKt.sourceInformationMarkerStart(composer5, i9, str12);
                    Modifier.Companion companion4 = Modifier.INSTANCE;
                    MeasurePolicy measurePolicyRowMeasurePolicy4 = RowKt.rowMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_7, Alignment.INSTANCE.getTop(), composer5, 6);
                    ComposerKt.sourceInformationMarkerStart(composer5, -1159599143, str13);
                    int iHashCode6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer5, i3));
                    CompositionLocalMap currentCompositionLocalMap6 = composer5.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier6 = ComposedModifierKt.materializeModifier(composer5, companion4);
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
                    Composer composerM4636constructorimpl6 = Updater.m4636constructorimpl(composer5);
                    Updater.m4644setimpl(composerM4636constructorimpl6, measurePolicyRowMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4644setimpl(composerM4636constructorimpl6, currentCompositionLocalMap6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m4640initimpl(composerM4636constructorimpl6, Integer.valueOf(iHashCode6), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m4642reconcileimpl(composerM4636constructorimpl6, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m4644setimpl(composerM4636constructorimpl6, modifierMaterializeModifier6, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer5, i10, "C101@5233L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance4 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer5, 1903207469, "C225@12363L14,225@12337L78,226@12457L13,226@12432L76:LessonSheets.kt#l1jo0e");
                    String strLessonAddSheet$lambda$17 = LessonAddSheet$lambda$17(mutableState9);
                    ComposerKt.sourceInformationMarkerStart(composer5, 892678457, str2);
                    boolean zChanged6 = composer5.changed(mutableState9);
                    Object objRememberedValue8 = composer5.rememberedValue();
                    if (zChanged6 || objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue8 = new Function1() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda82
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj3) {
                                return LessonSheetsKt.LessonAddSheet$lambda$114$lambda$108$lambda$105$lambda$104(mutableState9, (String) obj3);
                            }
                        };
                        composer5.updateRememberedValue(objRememberedValue8);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer5);
                    ComponentsKt.NumberField("起始页", strLessonAddSheet$lambda$17, (Function1) objRememberedValue8, RowScope.weight$default(rowScopeInstance4, Modifier.INSTANCE, 1.0f, false, 2, null), null, null, z, composer5, 6, 48);
                    String strLessonAddSheet$lambda$21 = LessonAddSheet$lambda$21(mutableState10);
                    ComposerKt.sourceInformationMarkerStart(composer5, 892681464, str2);
                    boolean zChanged7 = composer5.changed(mutableState10);
                    Object objRememberedValue9 = composer5.rememberedValue();
                    if (zChanged7 || objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue9 = new Function1() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda83
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj3) {
                                return LessonSheetsKt.LessonAddSheet$lambda$114$lambda$108$lambda$107$lambda$106(mutableState10, (String) obj3);
                            }
                        };
                        composer5.updateRememberedValue(objRememberedValue9);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer5);
                    ComponentsKt.NumberField("结束页", strLessonAddSheet$lambda$21, (Function1) objRememberedValue9, RowScope.weight$default(rowScopeInstance4, Modifier.INSTANCE, 1.0f, false, 2, null), null, null, z, composer5, 6, 48);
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
                    List listListOf = CollectionsKt.listOf((Object[]) strArr);
                    String str14 = LessonAddSheet$lambda$25(mutableIntState) + "°";
                    ComposerKt.sourceInformationMarkerStart(composer5, -1328271000, str2);
                    boolean zChanged8 = composer5.changed(z) | composer5.changed(mutableIntState);
                    Object objRememberedValue10 = composer5.rememberedValue();
                    if (zChanged8 || objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue10 = new Function1() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda84
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj3) {
                                return LessonSheetsKt.LessonAddSheet$lambda$114$lambda$110$lambda$109(z, mutableIntState, (String) obj3);
                            }
                        };
                        composer5.updateRememberedValue(objRememberedValue10);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer5);
                    ComponentsKt.ChoiceChips(listListOf, str14, (Function1) objRememberedValue10, null, false, composer5, 6, 24);
                    composer5 = composer5;
                } else {
                    composer5.startReplaceGroup(1760772111);
                }
                composer5.endReplaceGroup();
            }
            String strLessonAddSheet$lambda$52 = LessonAddSheet$lambda$52(mutableState7);
            if (strLessonAddSheet$lambda$52 == null) {
                composer5.startReplaceGroup(1773354173);
                composer5.endReplaceGroup();
                str3 = str2;
            } else {
                composer5.startReplaceGroup(1773354174);
                ComposerKt.sourceInformation(composer5, "*230@12716L10,230@12685L105");
                str3 = str2;
                LocalizedUiKt.m8673UiTextIbK3jfQ(strLessonAddSheet$lambda$52, TestTagKt.testTag(Modifier.INSTANCE, "lesson_import_status"), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer5, MaterialTheme.$stable).getBodySmall(), false, composer, 48, 0, 196604);
                composer5 = composer;
                Unit unit = Unit.INSTANCE;
                composer5.endReplaceGroup();
                Unit unit2 = Unit.INSTANCE;
            }
            if (LessonAddSheet$lambda$55(mutableState11) != null) {
                composer5.startReplaceGroup(-1328263967);
                ComposerKt.sourceInformation(composer5, "231@12829L17,231@12818L46");
                ComposerKt.sourceInformationMarkerStart(composer5, -1328263644, str3);
                Object objRememberedValue11 = composer5.rememberedValue();
                if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue11 = new Function0() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda74
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return LessonSheetsKt.LessonAddSheet$lambda$114$lambda$113$lambda$112(mutableState11);
                        }
                    };
                    composer5.updateRememberedValue(objRememberedValue11);
                }
                ComposerKt.sourceInformationMarkerEnd(composer5);
                ButtonKt.TextButton((Function0) objRememberedValue11, null, false, null, null, null, null, null, null, ComposableSingletons$LessonSheetsKt.INSTANCE.getLambda$702349924$app(), composer5, 805306374, Videoio.CAP_PROP_XI_DEBOUNCE_POL);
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
        Float fValueOf = Float.valueOf(1.0f);
        keyframes.mo7at(fValueOf, 0);
        keyframes.mo7at(fValueOf, 599);
        Float fValueOf2 = Float.valueOf(0.0f);
        keyframes.mo7at(fValueOf2, 600);
        keyframes.mo7at(fValueOf2, 1199);
        keyframes.mo7at(fValueOf, 1200);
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
        Job jobLessonAddSheet$lambda$55 = LessonAddSheet$lambda$55(mutableState);
        if (jobLessonAddSheet$lambda$55 != null) {
            Job.DefaultImpls.cancel$default(jobLessonAddSheet$lambda$55, (CancellationException) null, 1, (Object) null);
        }
        return Unit.INSTANCE;
    }

    public static final void LessonPagesSheet(final WorkbenchState state, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(state, "state");
        Composer composerStartRestartGroup = composer.startRestartGroup(1065486907);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(LessonPagesSheet)N(state)238@13025L34,239@13100L22,239@13124L1958,239@13064L2018:LessonSheets.kt#l1jo0e");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(state) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1065486907, i2, -1, "com.example.xie.workbench.lesson.LessonPagesSheet (LessonSheets.kt:236)");
            }
            final EditorDraft editorDraft = (EditorDraft) MapsKt.getValue(state.getDrafts(), state.currentMode());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1730706045, "CC(remember):LessonSheets.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final MutableState mutableState = (MutableState) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            String str = editorDraft.getMode().getLabel() + "页面";
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1730708433, "CC(remember):LessonSheets.kt#9igjgp");
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(state);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda57
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LessonSheetsKt.LessonPagesSheet$lambda$120$lambda$119(state);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            EditorSheetsKt.SheetFrame(str, (Function0) objRememberedValue2, null, false, ComposableLambdaKt.rememberComposableLambda(1189541996, true, new Function3() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda68
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return LessonSheetsKt.LessonPagesSheet$lambda$145(editorDraft, state, mutableState, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 24576, 12);
            if (LessonPagesSheet$lambda$117(mutableState)) {
                composerStartRestartGroup.startReplaceGroup(1730772978);
                ComposerKt.sourceInformation(composerStartRestartGroup, "262@15137L25,263@15235L163,264@15424L56,262@15172L37,262@15106L375");
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1730773620, "CC(remember):LessonSheets.kt#9igjgp");
                Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new Function0() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda79
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return LessonSheetsKt.LessonPagesSheet$lambda$147$lambda$146(mutableState);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                AndroidAlertDialog_androidKt.m2334AlertDialogOix01E0((Function0) objRememberedValue3, ComposableLambdaKt.rememberComposableLambda(-1269888504, true, new Function2() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda90
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return LessonSheetsKt.LessonPagesSheet$lambda$151(state, editorDraft, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), null, ComposableLambdaKt.rememberComposableLambda(-1704394102, true, new Function2() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda101
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return LessonSheetsKt.LessonPagesSheet$lambda$154(mutableState, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), null, ComposableLambdaKt.rememberComposableLambda(-2138899700, true, new Function2() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda112
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return LessonSheetsKt.LessonPagesSheet$lambda$155(editorDraft, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), null, null, 0L, 0L, 0L, 0L, 0.0f, null, composerStartRestartGroup, 199734, 0, 16340);
                composerStartRestartGroup = composerStartRestartGroup;
            } else {
                composerStartRestartGroup.startReplaceGroup(2099356999);
            }
            composerStartRestartGroup.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda123
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return LessonSheetsKt.LessonPagesSheet$lambda$156(state, i, (Composer) obj, ((Integer) obj2).intValue());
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

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v79 */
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
                boolean zChangedInstance = composer2.changedInstance(workbenchState) | composer2.changed(i2);
                Object objRememberedValue = composer2.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda51
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return LessonSheetsKt.LessonPagesSheet$lambda$145$lambda$125$lambda$123$lambda$122(workbenchState, i2);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ButtonKt.TextButton((Function0) objRememberedValue, TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, r5, null), "lesson_go_page_" + i2), false, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-616931905, r5, new Function3() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda52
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
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(12.0f));
            ComposerKt.sourceInformationMarkerStart(composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_4, Alignment.INSTANCE.getTop(), composer2, 6);
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer2, companion);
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
            Composer composerM4636constructorimpl = Updater.m4636constructorimpl(composer2);
            Updater.m4644setimpl(composerM4636constructorimpl, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(composerM4636constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(composerM4636constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(composerM4636constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(composerM4636constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer2, 989438622, "C246@13639L83,246@13563L159,247@13855L153,247@13735L273:LessonSheets.kt#l1jo0e");
            Modifier modifierTestTag = TestTagKt.testTag(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), "lesson_append_page");
            ComposerKt.sourceInformationMarkerStart(composer2, -1907743205, "CC(remember):LessonSheets.kt#9igjgp");
            boolean zChangedInstance2 = composer2.changedInstance(workbenchState) | composer2.changedInstance(editorDraft);
            Object objRememberedValue2 = composer2.rememberedValue();
            if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda53
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LessonSheetsKt.LessonPagesSheet$lambda$145$lambda$131$lambda$127$lambda$126(workbenchState, editorDraft);
                    }
                };
                composer2.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComponentsKt.SecondaryButton("添加下一页", modifierTestTag, false, false, (Function0) objRememberedValue2, composer2, 6, 12);
            Modifier modifierTestTag2 = TestTagKt.testTag(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), "lesson_duplicate_page");
            boolean z = editorDraft.getLesson().getPages().size() < 100;
            ComposerKt.sourceInformationMarkerStart(composer2, -1907736223, "CC(remember):LessonSheets.kt#9igjgp");
            boolean zChangedInstance3 = composer2.changedInstance(workbenchState);
            Object objRememberedValue3 = composer2.rememberedValue();
            if (zChangedInstance3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function0() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda54
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LessonSheetsKt.LessonPagesSheet$lambda$145$lambda$131$lambda$130$lambda$129(workbenchState);
                    }
                };
                composer2.updateRememberedValue(objRememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComponentsKt.SecondaryButton("复制当前页", modifierTestTag2, false, z, (Function0) objRememberedValue3, composer2, 6, 4);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_5 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(12.0f));
            ComposerKt.sourceInformationMarkerStart(composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier.Companion companion2 = Modifier.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_5, Alignment.INSTANCE.getTop(), composer2, 6);
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer2, companion2);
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
            Composer composerM4636constructorimpl2 = Updater.m4636constructorimpl(composer2);
            Updater.m4644setimpl(composerM4636constructorimpl2, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(composerM4636constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(composerM4636constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(composerM4636constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(composerM4636constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer2, 551003433, "C252@14167L28,252@14098L97,253@14304L27,253@14208L123:LessonSheets.kt#l1jo0e");
            Modifier modifierWeight$default = RowScope.weight$default(rowScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null);
            boolean z2 = editorDraft.getPage() > 0;
            ComposerKt.sourceInformationMarkerStart(composer2, 1957438957, "CC(remember):LessonSheets.kt#9igjgp");
            boolean zChangedInstance4 = composer2.changedInstance(workbenchState);
            Object objRememberedValue4 = composer2.rememberedValue();
            if (zChangedInstance4 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = new Function0() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda55
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LessonSheetsKt.LessonPagesSheet$lambda$145$lambda$136$lambda$133$lambda$132(workbenchState);
                    }
                };
                composer2.updateRememberedValue(objRememberedValue4);
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComponentsKt.SecondaryButton("前移", modifierWeight$default, false, z2, (Function0) objRememberedValue4, composer2, 6, 4);
            Composer composer3 = composer2;
            Modifier modifierWeight$default2 = RowScope.weight$default(rowScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null);
            boolean z3 = editorDraft.getPage() < CollectionsKt.getLastIndex(editorDraft.getLesson().getPages());
            ComposerKt.sourceInformationMarkerStart(composer3, 1957443340, "CC(remember):LessonSheets.kt#9igjgp");
            boolean zChangedInstance5 = composer3.changedInstance(workbenchState);
            Object objRememberedValue5 = composer3.rememberedValue();
            if (zChangedInstance5 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = new Function0() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda56
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LessonSheetsKt.LessonPagesSheet$lambda$145$lambda$136$lambda$135$lambda$134(workbenchState);
                    }
                };
                composer3.updateRememberedValue(objRememberedValue5);
            }
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComponentsKt.SecondaryButton("后移", modifierWeight$default2, false, z3, (Function0) objRememberedValue5, composer, 6, 4);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            Modifier modifierTestTag3 = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "lesson_blank_page");
            boolean z4 = editorDraft.getLesson().getPages().size() < 100;
            ComposerKt.sourceInformationMarkerStart(composer, 688600786, "CC(remember):LessonSheets.kt#9igjgp");
            boolean zChangedInstance6 = composer.changedInstance(editorDraft) | composer.changedInstance(workbenchState);
            Object objRememberedValue6 = composer.rememberedValue();
            if (zChangedInstance6 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue6 = new Function0() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda58
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LessonSheetsKt.LessonPagesSheet$lambda$145$lambda$140$lambda$139(editorDraft, workbenchState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue6);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.SecondaryButton("空白页", modifierTestTag3, false, z4, (Function0) objRememberedValue6, composer, 54, 4);
            Modifier modifierTestTag4 = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "lesson_delete_page");
            ComposerKt.sourceInformationMarkerStart(composer, 688615236, "CC(remember):LessonSheets.kt#9igjgp");
            Object objRememberedValue7 = composer.rememberedValue();
            if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue7 = new Function0() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda59
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LessonSheetsKt.LessonPagesSheet$lambda$145$lambda$142$lambda$141(mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue7);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.SecondaryButton("删除当前页", modifierTestTag4, true, false, (Function0) objRememberedValue7, composer, 25014, 8);
            Modifier modifierTestTag5 = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "lesson_page_parameters");
            ComposerKt.sourceInformationMarkerStart(composer, 688618954, "CC(remember):LessonSheets.kt#9igjgp");
            boolean zChangedInstance7 = composer.changedInstance(workbenchState);
            Object objRememberedValue8 = composer.rememberedValue();
            if (zChangedInstance7 || objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue8 = new Function0() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda60
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LessonSheetsKt.LessonPagesSheet$lambda$145$lambda$144$lambda$143(workbenchState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue8);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.SecondaryButton("页面参数", modifierTestTag5, false, false, (Function0) objRememberedValue8, composer, 54, 12);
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

    /* JADX INFO: renamed from: LessonPagesSheet$lambda$145$lambda$125$lambda$123$lambda$122$lambda$121 */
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

    /* JADX INFO: renamed from: LessonPagesSheet$lambda$145$lambda$131$lambda$130$lambda$129$lambda$128 */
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
            boolean zChangedInstance = composer.changedInstance(workbenchState) | composer.changedInstance(editorDraft);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda46
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LessonSheetsKt.LessonPagesSheet$lambda$151$lambda$150$lambda$149(workbenchState, editorDraft);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$LessonSheetsKt.INSTANCE.m8666getLambda$1289254715$app(), composer, 805306368, Videoio.CAP_PROP_XI_DEBOUNCE_POL);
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
                return LessonSheetsKt.LessonPagesSheet$lambda$151$lambda$150$lambda$149$lambda$148(editorDraft, (EditorDraft) obj);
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
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda93
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LessonSheetsKt.LessonPagesSheet$lambda$154$lambda$153$lambda$152(mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$LessonSheetsKt.INSTANCE.m8667getLambda$1723760313$app(), composer, 805306374, Videoio.CAP_PROP_XI_DEBOUNCE_POL);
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

    /* JADX WARN: Code duplicated, block: B:159:0x0477 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:160:0x0479 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:170:0x04a6  */
    /* JADX WARN: Code duplicated, block: B:171:0x04aa  */
    /* JADX WARN: Code duplicated, block: B:174:0x04bf  */
    /* JADX WARN: Code duplicated, block: B:176:0x04c7  */
    /* JADX WARN: Code duplicated, block: B:179:0x0541  */
    public static final void LessonElementSheet(final WorkbenchState state, Composer composer, final int i) {
        int i2;
        Composer composer2;
        final WorkbenchState workbenchState;
        Float f;
        LessonElement lessonElement;
        boolean z;
        String str;
        boolean zChangedInstance;
        Object objRememberedValue;
        Intrinsics.checkNotNullParameter(state, "state");
        Composer composerStartRestartGroup = composer.startRestartGroup(1833326211);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(LessonElementSheet)N(state)279@16180L43,279@16151L72,279@16263L43,279@16234L72,280@16353L47,280@16324L76,280@16445L48,280@16416L77,281@16540L44,281@16511L73,281@16630L49,281@16601L78,282@16724L35,282@16695L64,283@16805L65,283@16776L94,284@16919L72,284@16890L101,285@17043L69,285@17014L98,302@18698L22,302@18731L976,318@19709L4205,302@18680L5234:LessonSheets.kt#l1jo0e");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(state) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1833326211, i2, -1, "com.example.xie.workbench.lesson.LessonElementSheet (LessonSheets.kt:273)");
            }
            final EditorDraft editorDraft = (EditorDraft) MapsKt.getValue(state.getDrafts(), state.currentMode());
            final LessonElement lessonElementActive = editorDraft.getLesson().active(editorDraft.getPage());
            if (lessonElementActive == null) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda134
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return LessonSheetsKt.LessonElementSheet$lambda$158(state, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            final boolean z2 = editorDraft.getMode() == CreationMode.TABLE && lessonElementActive.isCell();
            boolean z3 = editorDraft.getMode() == CreationMode.TABLE && !lessonElementActive.isCell();
            boolean zIsCell = lessonElementActive.isCell();
            final boolean z4 = !zIsCell;
            Object[] objArr = {lessonElementActive.getId()};
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 889911246, "CC(remember):LessonSheets.kt#9igjgp");
            boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(lessonElementActive);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda41
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(EditorScreensKt.measureLabel(lessonElementActive.getX()), null, 2, null);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final MutableState mutableState = (MutableState) RememberSaveableKt.rememberSaveable(objArr, (Function0) objRememberedValue2, composerStartRestartGroup, 0);
            Object[] objArr2 = {lessonElementActive.getId()};
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 889913902, "CC(remember):LessonSheets.kt#9igjgp");
            boolean zChangedInstance3 = composerStartRestartGroup.changedInstance(lessonElementActive);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function0() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda42
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(EditorScreensKt.measureLabel(lessonElementActive.getY()), null, 2, null);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final MutableState mutableState2 = (MutableState) RememberSaveableKt.rememberSaveable(objArr2, (Function0) objRememberedValue3, composerStartRestartGroup, 0);
            Object[] objArr3 = {lessonElementActive.getId()};
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 889916786, "CC(remember):LessonSheets.kt#9igjgp");
            boolean zChangedInstance4 = composerStartRestartGroup.changedInstance(lessonElementActive);
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance4 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = new Function0() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda43
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(EditorScreensKt.measureLabel(lessonElementActive.getWidth()), null, 2, null);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final MutableState mutableState3 = (MutableState) RememberSaveableKt.rememberSaveable(objArr3, (Function0) objRememberedValue4, composerStartRestartGroup, 0);
            Object[] objArr4 = {lessonElementActive.getId()};
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 889919731, "CC(remember):LessonSheets.kt#9igjgp");
            boolean zChangedInstance5 = composerStartRestartGroup.changedInstance(lessonElementActive);
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance5 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = new Function0() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda44
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(EditorScreensKt.measureLabel(lessonElementActive.getHeight()), null, 2, null);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final MutableState mutableState4 = (MutableState) RememberSaveableKt.rememberSaveable(objArr4, (Function0) objRememberedValue5, composerStartRestartGroup, 0);
            Object[] objArr5 = {lessonElementActive.getId()};
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 889922767, "CC(remember):LessonSheets.kt#9igjgp");
            boolean zChangedInstance6 = composerStartRestartGroup.changedInstance(lessonElementActive);
            Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance6 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue6 = new Function0() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda45
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(String.valueOf(lessonElementActive.getLines()), null, 2, null);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final MutableState mutableState5 = (MutableState) RememberSaveableKt.rememberSaveable(objArr5, (Function0) objRememberedValue6, composerStartRestartGroup, 0);
            Object[] objArr6 = {lessonElementActive.getId()};
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 889925652, "CC(remember):LessonSheets.kt#9igjgp");
            boolean zChangedInstance7 = composerStartRestartGroup.changedInstance(lessonElementActive);
            Object objRememberedValue7 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance7 || objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue7 = new Function0() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda47
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(EditorScreensKt.measureLabel(lessonElementActive.getPadding()), null, 2, null);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final MutableState mutableState6 = (MutableState) RememberSaveableKt.rememberSaveable(objArr6, (Function0) objRememberedValue7, composerStartRestartGroup, 0);
            Object[] objArr7 = {lessonElementActive.getId()};
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 889928646, "CC(remember):LessonSheets.kt#9igjgp");
            boolean zChangedInstance8 = composerStartRestartGroup.changedInstance(lessonElementActive);
            Object objRememberedValue8 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance8 || objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue8 = new Function0() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda48
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(lessonElementActive.getAutoFit()), null, 2, null);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final MutableState mutableState7 = (MutableState) RememberSaveableKt.rememberSaveable(objArr7, (Function0) objRememberedValue8, composerStartRestartGroup, 0);
            Object[] objArr8 = {lessonElementActive.getId()};
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 889931268, "CC(remember):LessonSheets.kt#9igjgp");
            boolean zChangedInstance9 = composerStartRestartGroup.changedInstance(lessonElementActive);
            Object objRememberedValue9 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance9 || objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue9 = new Function0() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda49
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(String.valueOf(lessonElementActive.getDraft().getParameters().getFontScale()), null, 2, null);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final MutableState mutableState8 = (MutableState) RememberSaveableKt.rememberSaveable(objArr8, (Function0) objRememberedValue9, composerStartRestartGroup, 0);
            Object[] objArr9 = {lessonElementActive.getId()};
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 889934923, "CC(remember):LessonSheets.kt#9igjgp");
            boolean zChangedInstance10 = composerStartRestartGroup.changedInstance(lessonElementActive);
            Object objRememberedValue10 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance10 || objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue10 = new Function0() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda50
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(EditorScreensKt.measureLabel(lessonElementActive.getDraft().getParameters().getLetterSpacing()), null, 2, null);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final MutableState mutableState9 = (MutableState) RememberSaveableKt.rememberSaveable(objArr9, (Function0) objRememberedValue10, composerStartRestartGroup, 0);
            Object[] objArr10 = {lessonElementActive.getId()};
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 889938888, "CC(remember):LessonSheets.kt#9igjgp");
            boolean zChangedInstance11 = composerStartRestartGroup.changedInstance(lessonElementActive);
            Object objRememberedValue11 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance11 || objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue11 = new Function0() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(EditorScreensKt.measureLabel(lessonElementActive.getDraft().getParameters().getRowSpacing()), null, 2, null);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final MutableState mutableState10 = (MutableState) RememberSaveableKt.rememberSaveable(objArr10, (Function0) objRememberedValue11, composerStartRestartGroup, 0);
            final Float fValueOf = (zIsCell || Intrinsics.areEqual(LessonElementSheet$lambda$161(mutableState), EditorScreensKt.measureLabel(lessonElementActive.getX()))) ? Float.valueOf(lessonElementActive.getX()) : StringsKt.toFloatOrNull(LessonElementSheet$lambda$161(mutableState));
            Float fValueOf2 = (zIsCell || Intrinsics.areEqual(LessonElementSheet$lambda$165(mutableState2), EditorScreensKt.measureLabel(lessonElementActive.getY()))) ? Float.valueOf(lessonElementActive.getY()) : StringsKt.toFloatOrNull(LessonElementSheet$lambda$165(mutableState2));
            Float floatOrNull = z3 ? StringsKt.toFloatOrNull(LessonElementSheet$lambda$169(mutableState3)) : Float.valueOf(lessonElementActive.getWidth());
            Float floatOrNull2 = z3 ? StringsKt.toFloatOrNull(LessonElementSheet$lambda$173(mutableState4)) : Float.valueOf(lessonElementActive.getHeight());
            Integer intOrNull = z3 ? StringsKt.toIntOrNull(LessonElementSheet$lambda$177(mutableState5)) : Integer.valueOf(lessonElementActive.getLines());
            Float floatOrNull3 = z3 ? StringsKt.toFloatOrNull(LessonElementSheet$lambda$181(mutableState6)) : Float.valueOf(lessonElementActive.getPadding());
            Integer intOrNull2 = z3 ? StringsKt.toIntOrNull(LessonElementSheet$lambda$189(mutableState8)) : Integer.valueOf(lessonElementActive.getDraft().getParameters().getFontScale());
            Float fValueOf3 = Intrinsics.areEqual(LessonElementSheet$lambda$193(mutableState9), EditorScreensKt.measureLabel(lessonElementActive.getDraft().getParameters().getLetterSpacing())) ? Float.valueOf(lessonElementActive.getDraft().getParameters().getLetterSpacing()) : StringsKt.toFloatOrNull(LessonElementSheet$lambda$193(mutableState9));
            final Float f2 = fValueOf2;
            Float fValueOf4 = Intrinsics.areEqual(LessonElementSheet$lambda$197(mutableState10), EditorScreensKt.measureLabel(lessonElementActive.getDraft().getParameters().getRowSpacing())) ? Float.valueOf(lessonElementActive.getDraft().getParameters().getRowSpacing()) : StringsKt.toFloatOrNull(LessonElementSheet$lambda$197(mutableState10));
            if (fValueOf == null || fValueOf.floatValue() < 0.0f || f2 == null || f2.floatValue() < 0.0f || floatOrNull == null || floatOrNull.floatValue() <= 0.0f || floatOrNull2 == null || floatOrNull2.floatValue() <= 0.0f || fValueOf.floatValue() + floatOrNull.floatValue() > editorDraft.getParameters().getWidth() + 0.01f || f2.floatValue() + floatOrNull2.floatValue() > editorDraft.getParameters().getHeight() + 0.01f || floatOrNull3 == null) {
                f = fValueOf4;
            } else {
                f = fValueOf4;
                if (RangesKt.rangeTo(0.0f, 20.0f).contains(floatOrNull3)) {
                    lessonElement = lessonElementActive;
                    IntRange intRange = new IntRange(0, 100);
                    if (intOrNull != null && intRange.contains(intOrNull.intValue())) {
                        IntRange intRange2 = new IntRange(10, 500);
                        if (intOrNull2 != null && intRange2.contains(intOrNull2.intValue())) {
                            z = true;
                        }
                    }
                    boolean z5 = (!z2 || z) && fValueOf3 != null && RangesKt.rangeTo(-20.0f, 50.0f).contains(fValueOf3) && f != null && RangesKt.rangeTo(0.0f, 50.0f).contains(f);
                    if (lessonElement.isCell()) {
                        str = "格子设置";
                    } else {
                        str = "文字框";
                    }
                    String str2 = str;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 889991801, "CC(remember):LessonSheets.kt#9igjgp");
                    zChangedInstance = composerStartRestartGroup.changedInstance(state);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function0() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda22
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return LessonSheetsKt.LessonElementSheet$lambda$200$lambda$199(state);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    Function0 function0 = (Function0) objRememberedValue;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    final boolean z6 = z5;
                    final Float f3 = floatOrNull;
                    final Float f4 = floatOrNull2;
                    final Integer num = intOrNull;
                    final Float f5 = floatOrNull3;
                    final Integer num2 = intOrNull2;
                    final Float f6 = f;
                    final LessonElement lessonElement2 = lessonElement;
                    final Float f7 = fValueOf3;
                    ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(150320326, true, new Function2() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda33
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return LessonSheetsKt.LessonElementSheet$lambda$205(z6, state, lessonElement2, z2, fValueOf, f2, f3, f4, num, f5, mutableState7, num2, f7, f6, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54);
                    final boolean z7 = z3;
                    final LessonElement lessonElement3 = lessonElement;
                    workbenchState = state;
                    composer2 = composerStartRestartGroup;
                    EditorSheetsKt.SheetFrame(str2, function0, composableLambdaRememberComposableLambda, false, ComposableLambdaKt.rememberComposableLambda(791182452, true, new Function3() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda39
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return LessonSheetsKt.LessonElementSheet$lambda$264(z7, lessonElement3, z4, mutableState7, mutableState10, editorDraft, state, mutableState, mutableState2, mutableState3, mutableState4, mutableState5, mutableState6, mutableState8, mutableState9, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, composer2, 54), composer2, 24960, 8);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
                z = false;
                if (z2) {
                }
                if (lessonElement.isCell()) {
                    str = "格子设置";
                } else {
                    str = "文字框";
                }
                String str3 = str;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 889991801, "CC(remember):LessonSheets.kt#9igjgp");
                zChangedInstance = composerStartRestartGroup.changedInstance(state);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance) {
                    objRememberedValue = new Function0() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda22
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return LessonSheetsKt.LessonElementSheet$lambda$200$lambda$199(state);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = new Function0() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda22
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return LessonSheetsKt.LessonElementSheet$lambda$200$lambda$199(state);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                Function0 function1 = (Function0) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                final boolean z8 = z5;
                final Float f8 = floatOrNull;
                final Float f9 = floatOrNull2;
                final Integer num3 = intOrNull;
                final Float f10 = floatOrNull3;
                final Integer num4 = intOrNull2;
                final Float f11 = f;
                final LessonElement lessonElement4 = lessonElement;
                final Float f12 = fValueOf3;
                ComposableLambda composableLambdaRememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(150320326, true, new Function2() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda33
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return LessonSheetsKt.LessonElementSheet$lambda$205(z8, state, lessonElement4, z2, fValueOf, f2, f8, f9, num3, f10, mutableState7, num4, f12, f11, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54);
                final boolean z9 = z3;
                final LessonElement lessonElement5 = lessonElement;
                workbenchState = state;
                composer2 = composerStartRestartGroup;
                EditorSheetsKt.SheetFrame(str3, function1, composableLambdaRememberComposableLambda2, false, ComposableLambdaKt.rememberComposableLambda(791182452, true, new Function3() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda39
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return LessonSheetsKt.LessonElementSheet$lambda$264(z9, lessonElement5, z4, mutableState7, mutableState10, editorDraft, state, mutableState, mutableState2, mutableState3, mutableState4, mutableState5, mutableState6, mutableState8, mutableState9, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composer2, 54), composer2, 24960, 8);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            lessonElement = lessonElementActive;
            z = false;
            if (z2) {
            }
            if (lessonElement.isCell()) {
                str = "格子设置";
            } else {
                str = "文字框";
            }
            String str4 = str;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 889991801, "CC(remember):LessonSheets.kt#9igjgp");
            zChangedInstance = composerStartRestartGroup.changedInstance(state);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance) {
                objRememberedValue = new Function0() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda22
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LessonSheetsKt.LessonElementSheet$lambda$200$lambda$199(state);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                objRememberedValue = new Function0() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda22
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LessonSheetsKt.LessonElementSheet$lambda$200$lambda$199(state);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            Function0 function2 = (Function0) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final boolean z10 = z5;
            final Float f13 = floatOrNull;
            final Float f14 = floatOrNull2;
            final Integer num5 = intOrNull;
            final Float f15 = floatOrNull3;
            final Integer num6 = intOrNull2;
            final Float f16 = f;
            final LessonElement lessonElement6 = lessonElement;
            final Float f17 = fValueOf3;
            ComposableLambda composableLambdaRememberComposableLambda3 = ComposableLambdaKt.rememberComposableLambda(150320326, true, new Function2() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda33
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return LessonSheetsKt.LessonElementSheet$lambda$205(z10, state, lessonElement6, z2, fValueOf, f2, f13, f14, num5, f15, mutableState7, num6, f17, f16, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54);
            final boolean z11 = z3;
            final LessonElement lessonElement7 = lessonElement;
            workbenchState = state;
            composer2 = composerStartRestartGroup;
            EditorSheetsKt.SheetFrame(str4, function2, composableLambdaRememberComposableLambda3, false, ComposableLambdaKt.rememberComposableLambda(791182452, true, new Function3() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda39
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return LessonSheetsKt.LessonElementSheet$lambda$264(z11, lessonElement7, z4, mutableState7, mutableState10, editorDraft, state, mutableState, mutableState2, mutableState3, mutableState4, mutableState5, mutableState6, mutableState8, mutableState9, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer2, 54), composer2, 24960, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer2 = composerStartRestartGroup;
            workbenchState = state;
            composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda40
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return LessonSheetsKt.LessonElementSheet$lambda$265(workbenchState, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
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
            Modifier modifierTestTag = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "lesson_save_element");
            ComposerKt.sourceInformationMarkerStart(composer, -1571050615, "CC(remember):LessonSheets.kt#9igjgp");
            boolean zChanged = composer.changed(z) | composer.changedInstance(workbenchState) | composer.changedInstance(lessonElement) | composer.changed(z2) | composer.changed(f) | composer.changed(f2) | composer.changed(f3) | composer.changed(f4) | composer.changed(num) | composer.changed(f5) | composer.changed(mutableState) | composer.changed(num2) | composer.changed(f6) | composer.changed(f7);
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                Function0 function0 = new Function0() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda105
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LessonSheetsKt.LessonElementSheet$lambda$205$lambda$204$lambda$203(z, workbenchState, lessonElement, z2, f, f2, f3, f4, num, f5, num2, f6, f7, mutableState);
                    }
                };
                composer.updateRememberedValue(function0);
                objRememberedValue = function0;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.PrimaryButton("确定", modifierTestTag, z, null, (Function0) objRememberedValue, composer, 54, 8);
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
                return LessonSheetsKt.LessonElementSheet$lambda$205$lambda$204$lambda$203$lambda$202(lessonElement, z2, f, f2, f3, f4, num, f5, num2, f6, f7, mutableState, (LessonDocument) obj);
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

    /* JADX INFO: renamed from: LessonElementSheet$lambda$205$lambda$204$lambda$203$lambda$202$lambda$201 */
    static final LessonElement m297x277e8da1(boolean z, Float f, Float f2, Float f3, Float f4, Integer num, Float f5, Integer num2, Float f6, Float f7, MutableState mutableState, LessonElement lessonElement) {
        int iIntValue;
        LessonElement e = lessonElement;
        Intrinsics.checkNotNullParameter(e, "e");
        if (!z) {
            if (f == null) {
                throw new IllegalArgumentException("Required value was null.".toString());
            }
            float fFloatValue = f.floatValue();
            if (f2 == null) {
                throw new IllegalArgumentException("Required value was null.".toString());
            }
            float fFloatValue2 = f2.floatValue();
            if (f3 == null) {
                throw new IllegalArgumentException("Required value was null.".toString());
            }
            float fFloatValue3 = f3.floatValue();
            if (f4 == null) {
                throw new IllegalArgumentException("Required value was null.".toString());
            }
            float fFloatValue4 = f4.floatValue();
            if (num == null) {
                throw new IllegalArgumentException("Required value was null.".toString());
            }
            int iIntValue2 = num.intValue();
            if (f5 != null) {
                e = LessonElement.copy$default(e, null, fFloatValue, fFloatValue2, fFloatValue3, fFloatValue4, 0, 0, 0, 0, iIntValue2, f5.floatValue(), false, null, null, null, null, null, 0, 260577, null);
            } else {
                throw new IllegalArgumentException("Required value was null.".toString());
            }
        }
        LessonElement lessonElement2 = e;
        boolean zLessonElementSheet$lambda$185 = LessonElementSheet$lambda$185(mutableState);
        EditorDraft draft = lessonElement2.getDraft();
        PageParameters parameters = lessonElement2.getDraft().getParameters();
        if (z) {
            iIntValue = lessonElement2.getDraft().getParameters().getFontScale();
        } else {
            if (num2 == null) {
                throw new IllegalArgumentException("Required value was null.".toString());
            }
            iIntValue = num2.intValue();
        }
        int i = iIntValue;
        if (f6 == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        float fFloatValue5 = f6.floatValue();
        if (f7 != null) {
            return LessonElement.copy$default(lessonElement2, null, 0.0f, 0.0f, 0.0f, 0.0f, 0, 0, 0, 0, 0, 0.0f, zLessonElementSheet$lambda$185, draft.copy((12287 & 1) != 0 ? draft.mode : null, (12287 & 2) != 0 ? draft.text : null, (12287 & 4) != 0 ? draft.parameters : PageParameters.copy$default(parameters, 0.0f, 0.0f, 0, 0, i, fFloatValue5, f7.floatValue(), 0.0f, 0.0f, null, null, 0, 0, false, false, false, false, false, 0.0f, false, 0, 0, 4194191, null), (12287 & 8) != 0 ? draft.page : 0, (12287 & 16) != 0 ? draft.asset : null, (12287 & 32) != 0 ? draft.fontChoices : null, (12287 & 64) != 0 ? draft.saved : false, (12287 & 128) != 0 ? draft.desktopExtensions : null, (12287 & 256) != 0 ? draft.writingEffects : null, (12287 & 512) != 0 ? draft.baselineOverrides : null, (12287 & 1024) != 0 ? draft.fondant : null, (12287 & 2048) != 0 ? draft.grid : null, (12287 & 4096) != 0 ? draft.note : null, (12287 & 8192) != 0 ? draft.lesson : null), null, null, null, null, 0, 255999, null);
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
                Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(12.0f));
                ComposerKt.sourceInformationMarkerStart(composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Modifier.Companion companion = Modifier.INSTANCE;
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_4, Alignment.INSTANCE.getTop(), composer3, 6);
                ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, companion);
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
                Composer composerM4636constructorimpl = Updater.m4636constructorimpl(composer3);
                Updater.m4644setimpl(composerM4636constructorimpl, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4644setimpl(composerM4636constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4640initimpl(composerM4636constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4642reconcileimpl(composerM4636constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4644setimpl(composerM4636constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer3, -1856914705, "C321@19938L24,321@19864L98,322@20022L33,322@19979L76:LessonSheets.kt#l1jo0e");
                Modifier modifierTestTag = TestTagKt.testTag(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), "lesson_edit_element");
                ComposerKt.sourceInformationMarkerStart(composer3, -1722466259, "CC(remember):LessonSheets.kt#9igjgp");
                boolean zChangedInstance = composer3.changedInstance(workbenchState);
                Object objRememberedValue = composer3.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda125
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return LessonSheetsKt.LessonElementSheet$lambda$264$lambda$210$lambda$207$lambda$206(workbenchState);
                        }
                    };
                    composer3.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer3);
                str = "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh";
                ComponentsKt.SecondaryButton("内容", modifierTestTag, false, false, (Function0) objRememberedValue, composer, 6, 12);
                Modifier modifierWeight$default = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
                ComposerKt.sourceInformationMarkerStart(composer, -1722463562, "CC(remember):LessonSheets.kt#9igjgp");
                boolean zChangedInstance2 = composer.changedInstance(workbenchState);
                Object objRememberedValue2 = composer.rememberedValue();
                if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function0() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return LessonSheetsKt.LessonElementSheet$lambda$264$lambda$210$lambda$209$lambda$208(workbenchState);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComponentsKt.SecondaryButton("字体", modifierWeight$default, false, false, (Function0) objRememberedValue2, composer, 6, 12);
                composer3 = composer;
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
            } else {
                str = "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh";
                composer3.startReplaceGroup(-683645234);
            }
            composer3.endReplaceGroup();
            if (z2) {
                composer3.startReplaceGroup(-663683776);
                ComposerKt.sourceInformation(composer3, "326@20126L278");
                Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_5 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(12.0f));
                ComposerKt.sourceInformationMarkerStart(composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Modifier.Companion companion2 = Modifier.INSTANCE;
                MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_5, Alignment.INSTANCE.getTop(), composer3, 6);
                ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, str);
                int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                CompositionLocalMap currentCompositionLocalMap2 = composer3.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer3, companion2);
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
                Composer composerM4636constructorimpl2 = Updater.m4636constructorimpl(composer3);
                Updater.m4644setimpl(composerM4636constructorimpl2, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4644setimpl(composerM4636constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4640initimpl(composerM4636constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4642reconcileimpl(composerM4636constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4644setimpl(composerM4636constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer3, 1648077416, "C327@20221L10,327@20201L86,328@20324L10,328@20304L86:LessonSheets.kt#l1jo0e");
                String strLessonElementSheet$lambda$161 = LessonElementSheet$lambda$161(mutableState3);
                ComposerKt.sourceInformationMarkerStart(composer3, -501025080, "CC(remember):LessonSheets.kt#9igjgp");
                boolean zChanged = composer3.changed(mutableState3);
                Object objRememberedValue3 = composer3.rememberedValue();
                if (zChanged || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new Function1() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return LessonSheetsKt.LessonElementSheet$lambda$264$lambda$215$lambda$212$lambda$211(mutableState3, (String) obj2);
                        }
                    };
                    composer3.updateRememberedValue(objRememberedValue3);
                }
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComponentsKt.NumberField("左", strLessonElementSheet$lambda$161, (Function1) objRememberedValue3, TestTagKt.testTag(RowScope.weight$default(rowScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null), "lesson_element_x"), "mm", null, false, composer, 24582, 96);
                String strLessonElementSheet$lambda$165 = LessonElementSheet$lambda$165(mutableState4);
                ComposerKt.sourceInformationMarkerStart(composer, -501021784, "CC(remember):LessonSheets.kt#9igjgp");
                boolean zChanged2 = composer.changed(mutableState4);
                Object objRememberedValue4 = composer.rememberedValue();
                if (zChanged2 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = new Function1() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return LessonSheetsKt.LessonElementSheet$lambda$264$lambda$215$lambda$214$lambda$213(mutableState4, (String) obj2);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue4);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComponentsKt.NumberField("上", strLessonElementSheet$lambda$165, (Function1) objRememberedValue4, TestTagKt.testTag(RowScope.weight$default(rowScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null), "lesson_element_y"), "mm", null, false, composer, 24582, 96);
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
                Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_6 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(12.0f));
                ComposerKt.sourceInformationMarkerStart(composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Modifier.Companion companion3 = Modifier.INSTANCE;
                MeasurePolicy measurePolicyRowMeasurePolicy3 = RowKt.rowMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_6, Alignment.INSTANCE.getTop(), composer2, 6);
                ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, str);
                int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                CompositionLocalMap currentCompositionLocalMap3 = composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer2, companion3);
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
                Composer composerM4636constructorimpl3 = Updater.m4636constructorimpl(composer2);
                Updater.m4644setimpl(composerM4636constructorimpl3, measurePolicyRowMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4644setimpl(composerM4636constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4640initimpl(composerM4636constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4642reconcileimpl(composerM4636constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4644setimpl(composerM4636constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, r14);
                RowScopeInstance rowScopeInstance3 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer2, -1944954450, "C333@20564L14,333@20540L98,334@20680L15,334@20655L101:LessonSheets.kt#l1jo0e");
                String strLessonElementSheet$lambda$169 = LessonElementSheet$lambda$169(mutableState5);
                ComposerKt.sourceInformationMarkerStart(composer2, -894023893, "CC(remember):LessonSheets.kt#9igjgp");
                boolean zChanged3 = composer2.changed(mutableState5);
                Object objRememberedValue5 = composer2.rememberedValue();
                if (zChanged3 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue5 = new Function1() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return LessonSheetsKt.LessonElementSheet$lambda$264$lambda$220$lambda$217$lambda$216(mutableState5, (String) obj2);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue5);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                Composer composer4 = composer2;
                ComponentsKt.NumberField("宽", strLessonElementSheet$lambda$169, (Function1) objRememberedValue5, TestTagKt.testTag(RowScope.weight$default(rowScopeInstance3, Modifier.INSTANCE, 1.0f, false, 2, null), "lesson_element_width"), "mm", null, false, composer4, 24582, 96);
                String strLessonElementSheet$lambda$173 = LessonElementSheet$lambda$173(mutableState6);
                ComposerKt.sourceInformationMarkerStart(composer4, -894020180, "CC(remember):LessonSheets.kt#9igjgp");
                boolean zChanged4 = composer4.changed(mutableState6);
                Object objRememberedValue6 = composer4.rememberedValue();
                if (zChanged4 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue6 = new Function1() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return LessonSheetsKt.LessonElementSheet$lambda$264$lambda$220$lambda$219$lambda$218(mutableState6, (String) obj2);
                        }
                    };
                    composer4.updateRememberedValue(objRememberedValue6);
                }
                ComposerKt.sourceInformationMarkerEnd(composer4);
                ComponentsKt.NumberField("高", strLessonElementSheet$lambda$173, (Function1) objRememberedValue6, TestTagKt.testTag(RowScope.weight$default(rowScopeInstance3, Modifier.INSTANCE, 1.0f, false, 2, null), "lesson_element_height"), "mm", null, false, composer4, 24582, 96);
                composer2 = composer4;
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_7 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(12.0f));
                ComposerKt.sourceInformationMarkerStart(composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Modifier.Companion companion4 = Modifier.INSTANCE;
                MeasurePolicy measurePolicyRowMeasurePolicy4 = RowKt.rowMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_7, Alignment.INSTANCE.getTop(), composer2, 6);
                ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, str);
                int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                CompositionLocalMap currentCompositionLocalMap4 = composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composer2, companion4);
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
                Composer composerM4636constructorimpl4 = Updater.m4636constructorimpl(composer2);
                Updater.m4644setimpl(composerM4636constructorimpl4, measurePolicyRowMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4644setimpl(composerM4636constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4640initimpl(composerM4636constructorimpl4, Integer.valueOf(iHashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4642reconcileimpl(composerM4636constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4644setimpl(composerM4636constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, r14);
                RowScopeInstance rowScopeInstance4 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer2, 590562850, "C337@20888L14,337@20858L98,338@21001L16,338@20973L72:LessonSheets.kt#l1jo0e");
                String strLessonElementSheet$lambda$177 = LessonElementSheet$lambda$177(mutableState7);
                ComposerKt.sourceInformationMarkerStart(composer2, -1504969452, "CC(remember):LessonSheets.kt#9igjgp");
                boolean zChanged5 = composer2.changed(mutableState7);
                Object objRememberedValue7 = composer2.rememberedValue();
                if (zChanged5 || objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue7 = new Function1() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda9
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return LessonSheetsKt.LessonElementSheet$lambda$264$lambda$225$lambda$222$lambda$221(mutableState7, (String) obj2);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue7);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComponentsKt.NumberField("行数（0自动）", strLessonElementSheet$lambda$177, (Function1) objRememberedValue7, TestTagKt.testTag(RowScope.weight$default(rowScopeInstance4, Modifier.INSTANCE, 1.0f, false, 2, null), "lesson_element_lines"), null, null, false, composer2, 6, 112);
                String strLessonElementSheet$lambda$181 = LessonElementSheet$lambda$181(mutableState8);
                ComposerKt.sourceInformationMarkerStart(composer2, -1504965834, "CC(remember):LessonSheets.kt#9igjgp");
                boolean zChanged6 = composer2.changed(mutableState8);
                Object objRememberedValue8 = composer2.rememberedValue();
                if (zChanged6 || objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue8 = new Function1() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda10
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return LessonSheetsKt.LessonElementSheet$lambda$264$lambda$225$lambda$224$lambda$223(mutableState8, (String) obj2);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue8);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComponentsKt.NumberField("内边距", strLessonElementSheet$lambda$181, (Function1) objRememberedValue8, RowScope.weight$default(rowScopeInstance4, Modifier.INSTANCE, 1.0f, false, 2, null), "mm", null, false, composer2, 24582, 96);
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
            boolean zLessonElementSheet$lambda$185 = LessonElementSheet$lambda$185(mutableState);
            ComposerKt.sourceInformationMarkerStart(composer2, 117170368, "CC(remember):LessonSheets.kt#9igjgp");
            boolean zChanged7 = composer2.changed(mutableState);
            Object objRememberedValue9 = composer2.rememberedValue();
            if (zChanged7 || objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue9 = new Function1() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda12
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return LessonSheetsKt.LessonElementSheet$lambda$264$lambda$227$lambda$226(mutableState, ((Boolean) obj2).booleanValue());
                    }
                };
                composer2.updateRememberedValue(objRememberedValue9);
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComponentsKt.ToggleSetting("内容自适应", null, zLessonElementSheet$lambda$185, false, false, false, (Function1) objRememberedValue9, composer2, 6, 58);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_8 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(12.0f));
            ComposerKt.sourceInformationMarkerStart(composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier.Companion companion5 = Modifier.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy5 = RowKt.rowMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_8, Alignment.INSTANCE.getTop(), composer2, 6);
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, str);
            int iHashCode5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap5 = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composer2, companion5);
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
            Composer composerM4636constructorimpl5 = Updater.m4636constructorimpl(composer2);
            Updater.m4644setimpl(composerM4636constructorimpl5, measurePolicyRowMeasurePolicy5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(composerM4636constructorimpl5, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(composerM4636constructorimpl5, Integer.valueOf(iHashCode5), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(composerM4636constructorimpl5, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(composerM4636constructorimpl5, modifierMaterializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, r14);
            RowScopeInstance rowScopeInstance5 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer2, 921774699, "C344@21384L16,344@21356L72:LessonSheets.kt#l1jo0e");
            if (z) {
                composer2.startReplaceGroup(445377327);
                ComposerKt.sourceInformation(composer2, "343@21272L13,343@21248L95");
                String strLessonElementSheet$lambda$189 = LessonElementSheet$lambda$189(mutableState9);
                ComposerKt.sourceInformationMarkerStart(composer2, 445378013, "CC(remember):LessonSheets.kt#9igjgp");
                boolean zChanged8 = composer2.changed(mutableState9);
                Object objRememberedValue10 = composer2.rememberedValue();
                if (zChanged8 || objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue10 = new Function1() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda13
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return LessonSheetsKt.LessonElementSheet$lambda$264$lambda$234$lambda$229$lambda$228(mutableState9, (String) obj2);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue10);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComponentsKt.NumberField("字号", strLessonElementSheet$lambda$189, (Function1) objRememberedValue10, TestTagKt.testTag(RowScope.weight$default(rowScopeInstance5, Modifier.INSTANCE, 1.0f, false, 2, null), "lesson_element_size"), "%", null, false, composer2, 24582, 96);
                composer2.endReplaceGroup();
                rowScopeInstance5 = rowScopeInstance5;
            } else {
                composer2.startReplaceGroup(900713298);
                composer2.endReplaceGroup();
            }
            String strLessonElementSheet$lambda$193 = LessonElementSheet$lambda$193(mutableState10);
            ComposerKt.sourceInformationMarkerStart(composer2, 445381600, "CC(remember):LessonSheets.kt#9igjgp");
            boolean zChanged9 = composer2.changed(mutableState10);
            Object objRememberedValue11 = composer2.rememberedValue();
            if (zChanged9 || objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue11 = new Function1() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda126
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return LessonSheetsKt.LessonElementSheet$lambda$264$lambda$234$lambda$231$lambda$230(mutableState10, (String) obj2);
                    }
                };
                composer2.updateRememberedValue(objRememberedValue11);
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            String str2 = str;
            ComponentsKt.NumberField("字间隔", strLessonElementSheet$lambda$193, (Function1) objRememberedValue11, RowScope.weight$default(rowScopeInstance5, Modifier.INSTANCE, 1.0f, false, 2, null), "mm", null, false, composer2, 24582, 96);
            if (z) {
                mutableState11 = mutableState2;
                composer2.startReplaceGroup(900713298);
                composer2.endReplaceGroup();
            } else {
                composer2.startReplaceGroup(445384414);
                ComposerKt.sourceInformation(composer2, "345@21501L19,345@21470L78");
                String strLessonElementSheet$lambda$197 = LessonElementSheet$lambda$197(mutableState2);
                ComposerKt.sourceInformationMarkerStart(composer2, 445385347, "CC(remember):LessonSheets.kt#9igjgp");
                boolean zChanged10 = composer2.changed(mutableState2);
                Object objRememberedValue12 = composer2.rememberedValue();
                if (zChanged10 || objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue12 = new Function1() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda127
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return LessonSheetsKt.LessonElementSheet$lambda$264$lambda$234$lambda$233$lambda$232(mutableState2, (String) obj2);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue12);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComponentsKt.NumberField("行间隔", strLessonElementSheet$lambda$197, (Function1) objRememberedValue12, RowScope.weight$default(rowScopeInstance5, Modifier.INSTANCE, 1.0f, false, 2, null), "mm", null, false, composer2, 24582, 96);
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
                String strLessonElementSheet$lambda$198 = LessonElementSheet$lambda$197(mutableState11);
                ComposerKt.sourceInformationMarkerStart(composer2, 117186343, "CC(remember):LessonSheets.kt#9igjgp");
                boolean zChanged11 = composer2.changed(mutableState11);
                Object objRememberedValue13 = composer2.rememberedValue();
                if (zChanged11 || objRememberedValue13 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue13 = new Function1() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda128
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return LessonSheetsKt.LessonElementSheet$lambda$264$lambda$236$lambda$235(mutableState11, (String) obj2);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue13);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                f = 0.0f;
                ComponentsKt.NumberField("行间隔", strLessonElementSheet$lambda$198, (Function1) objRememberedValue13, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "mm", null, false, composer2, 27654, 96);
            } else {
                f = 0.0f;
                composer2.startReplaceGroup(-683645234);
            }
            composer2.endReplaceGroup();
            final int iIndexOf = editorDraft.getLesson().getFlowIds().indexOf(lessonElement.getId());
            if (lessonElement.getVector().isEmpty()) {
                composer2.startReplaceGroup(117191471);
                ComposerKt.sourceInformation(composer2, "349@21893L137,349@21779L251");
                String str3 = iIndexOf < 0 ? "设为续写区域" : "取消续写区域";
                Modifier modifierTestTag2 = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, f, 1, null), "lesson_toggle_flow");
                ComposerKt.sourceInformationMarkerStart(composer2, 117195005, "CC(remember):LessonSheets.kt#9igjgp");
                workbenchState2 = workbenchState;
                boolean zChangedInstance3 = composer2.changedInstance(workbenchState2) | composer2.changed(iIndexOf) | composer2.changedInstance(lessonElement);
                Object objRememberedValue14 = composer2.rememberedValue();
                if (zChangedInstance3 || objRememberedValue14 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue14 = new Function0() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda129
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return LessonSheetsKt.LessonElementSheet$lambda$264$lambda$239$lambda$238(workbenchState2, iIndexOf, lessonElement);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue14);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComponentsKt.SecondaryButton(str3, modifierTestTag2, false, false, (Function0) objRememberedValue14, composer2, 48, 12);
            } else {
                workbenchState2 = workbenchState;
                composer2.startReplaceGroup(-683645234);
            }
            composer2.endReplaceGroup();
            if (iIndexOf >= 0) {
                composer2.startReplaceGroup(-661738960);
                ComposerKt.sourceInformation(composer2, "353@22125L10,353@22073L73,354@22159L504,358@22753L30,358@22676L107");
                LocalizedUiKt.m8673UiTextIbK3jfQ("续写顺序：" + (iIndexOf + 1), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodySmall(), false, composer, 0, 0, 196606);
                composer2 = composer;
                Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_9 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(12.0f));
                ComposerKt.sourceInformationMarkerStart(composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Modifier.Companion companion6 = Modifier.INSTANCE;
                MeasurePolicy measurePolicyRowMeasurePolicy6 = RowKt.rowMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_9, Alignment.INSTANCE.getTop(), composer2, 6);
                ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, str2);
                z3 = false;
                int iHashCode6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                CompositionLocalMap currentCompositionLocalMap6 = composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier6 = ComposedModifierKt.materializeModifier(composer2, companion6);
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
                Composer composerM4636constructorimpl6 = Updater.m4636constructorimpl(composer2);
                Updater.m4644setimpl(composerM4636constructorimpl6, measurePolicyRowMeasurePolicy6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4644setimpl(composerM4636constructorimpl6, currentCompositionLocalMap6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4640initimpl(composerM4636constructorimpl6, Integer.valueOf(iHashCode6), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4642reconcileimpl(composerM4636constructorimpl6, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4644setimpl(composerM4636constructorimpl6, modifierMaterializeModifier6, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, r14);
                RowScopeInstance rowScopeInstance6 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer2, 160855591, "C355@22292L125,355@22231L186,356@22524L125,356@22434L215:LessonSheets.kt#l1jo0e");
                Modifier modifierWeight$default2 = RowScope.weight$default(rowScopeInstance6, Modifier.INSTANCE, 1.0f, false, 2, null);
                boolean z4 = iIndexOf > 0;
                ComposerKt.sourceInformationMarkerStart(composer2, -2073019433, "CC(remember):LessonSheets.kt#9igjgp");
                workbenchState2 = workbenchState;
                boolean zChangedInstance4 = composer2.changedInstance(workbenchState2) | composer2.changed(iIndexOf);
                Object objRememberedValue15 = composer2.rememberedValue();
                if (zChangedInstance4 || objRememberedValue15 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue15 = new Function0() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda130
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return LessonSheetsKt.LessonElementSheet$lambda$264$lambda$248$lambda$243$lambda$242(workbenchState2, iIndexOf);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue15);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComponentsKt.SecondaryButton("前移", modifierWeight$default2, false, z4, (Function0) objRememberedValue15, composer2, 6, 4);
                Modifier modifierWeight$default3 = RowScope.weight$default(rowScopeInstance6, Modifier.INSTANCE, 1.0f, false, 2, null);
                boolean z5 = iIndexOf < CollectionsKt.getLastIndex(editorDraft.getLesson().getFlowIds());
                ComposerKt.sourceInformationMarkerStart(composer2, -2073012009, "CC(remember):LessonSheets.kt#9igjgp");
                boolean zChangedInstance5 = composer2.changedInstance(workbenchState2) | composer2.changed(iIndexOf);
                Object objRememberedValue16 = composer2.rememberedValue();
                if (zChangedInstance5 || objRememberedValue16 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue16 = new Function0() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda131
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return LessonSheetsKt.LessonElementSheet$lambda$264$lambda$248$lambda$247$lambda$246(workbenchState2, iIndexOf);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue16);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComponentsKt.SecondaryButton("后移", modifierWeight$default3, false, z5, (Function0) objRememberedValue16, composer2, 6, 4);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                obj = null;
                Modifier modifierTestTag3 = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "lesson_edit_flow");
                ComposerKt.sourceInformationMarkerStart(composer2, 117222418, "CC(remember):LessonSheets.kt#9igjgp");
                boolean zChangedInstance6 = composer2.changedInstance(workbenchState2);
                Object objRememberedValue17 = composer2.rememberedValue();
                if (zChangedInstance6 || objRememberedValue17 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue17 = new Function0() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda132
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return LessonSheetsKt.LessonElementSheet$lambda$264$lambda$250$lambda$249(workbenchState2);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue17);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComponentsKt.SecondaryButton("连续正文", modifierTestTag3, false, false, (Function0) objRememberedValue17, composer2, 54, 12);
            } else {
                obj = null;
                z3 = false;
                composer2.startReplaceGroup(-683645234);
            }
            composer2.endReplaceGroup();
            if (lessonElement.isCell()) {
                composer2.startReplaceGroup(-660989318);
                ComposerKt.sourceInformation(composer2, "362@23004L64,361@22836L232");
                Modifier modifierTestTag4 = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, obj), "lesson_merge_menu");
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
                boolean zChangedInstance7 = composer2.changedInstance(workbenchState2);
                Object objRememberedValue18 = composer2.rememberedValue();
                if (zChangedInstance7 || objRememberedValue18 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue18 = new Function0() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda133
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return LessonSheetsKt.LessonElementSheet$lambda$264$lambda$253$lambda$252(workbenchState2);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue18);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComponentsKt.SecondaryButton("多选合并", modifierTestTag4, false, z6, (Function0) objRememberedValue18, composer2, 54, 4);
                if (lessonElement.getRowSpan() > 1 || lessonElement.getColumnSpan() > 1) {
                    composer2.startReplaceGroup(117234696);
                    ComposerKt.sourceInformation(composer2, "365@23205L107,365@23132L180");
                    Modifier modifierTestTag5 = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, obj), "lesson_split");
                    ComposerKt.sourceInformationMarkerStart(composer2, 117236959, "CC(remember):LessonSheets.kt#9igjgp");
                    editorDraft2 = editorDraft;
                    lessonElement2 = lessonElement;
                    boolean zChangedInstance8 = composer2.changedInstance(workbenchState2) | composer2.changedInstance(editorDraft2) | composer2.changedInstance(lessonElement2);
                    Object objRememberedValue19 = composer2.rememberedValue();
                    if (zChangedInstance8 || objRememberedValue19 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue19 = new Function0() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return LessonSheetsKt.LessonElementSheet$lambda$264$lambda$256$lambda$255(workbenchState2, editorDraft2, lessonElement2);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue19);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComponentsKt.SecondaryButton("拆分格子", modifierTestTag5, false, false, (Function0) objRememberedValue19, composer2, 54, 12);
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
            Modifier modifierTestTag6 = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, obj), "lesson_copy_element");
            if (editorDraft2.getPage() < CollectionsKt.getLastIndex(editorDraft2.getLesson().getPages()) || editorDraft2.getLesson().getPages().size() < 100) {
                z3 = true;
            }
            ComposerKt.sourceInformationMarkerStart(composer2, 117246051, "CC(remember):LessonSheets.kt#9igjgp");
            boolean zChangedInstance9 = composer2.changedInstance(workbenchState2) | composer2.changedInstance(lessonElement2);
            Object objRememberedValue20 = composer2.rememberedValue();
            if (zChangedInstance9 || objRememberedValue20 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue20 = new Function0() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LessonSheetsKt.LessonElementSheet$lambda$264$lambda$258$lambda$257(workbenchState2, lessonElement2);
                    }
                };
                composer2.updateRememberedValue(objRememberedValue20);
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComponentsKt.SecondaryButton("复制到下一页", modifierTestTag6, false, z3, (Function0) objRememberedValue20, composer2, 54, 4);
            Modifier modifierTestTag7 = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, obj), "lesson_remove_element");
            ComposerKt.sourceInformationMarkerStart(composer2, 117252063, "CC(remember):LessonSheets.kt#9igjgp");
            boolean zChangedInstance10 = composer2.changedInstance(workbenchState2) | composer2.changedInstance(editorDraft2) | composer2.changedInstance(lessonElement2);
            Object objRememberedValue21 = composer2.rememberedValue();
            if (zChangedInstance10 || objRememberedValue21 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue21 = new Function0() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LessonSheetsKt.LessonElementSheet$lambda$264$lambda$263$lambda$262(workbenchState2, editorDraft2, lessonElement2);
                    }
                };
                composer2.updateRememberedValue(objRememberedValue21);
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComponentsKt.SecondaryButton("删除", modifierTestTag7, true, false, (Function0) objRememberedValue21, composer2, 438, 8);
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

    /* JADX INFO: renamed from: LessonElementSheet$lambda$264$lambda$248$lambda$243$lambda$242$lambda$241 */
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

    /* JADX INFO: renamed from: LessonElementSheet$lambda$264$lambda$248$lambda$247$lambda$246$lambda$245 */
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
                return LessonSheetsKt.LessonElementSheet$lambda$264$lambda$256$lambda$255$lambda$254(editorDraft, lessonElement, (LessonDocument) obj);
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
                return LessonSheetsKt.LessonElementSheet$lambda$264$lambda$263$lambda$262$lambda$261(editorDraft, lessonElement, (LessonDocument) obj);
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
                return LessonSheetsKt.m300x3ed8199a(lessonElement, (LessonPage) obj);
            }
        }), null, null, CollectionsKt.minus(book.getFlowIds(), lessonElement.getId()), null, null, 25, null);
    }

    /* JADX INFO: renamed from: LessonElementSheet$lambda$264$lambda$263$lambda$262$lambda$261$lambda$260 */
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
        Composer composerStartRestartGroup = composer.startRestartGroup(1019964613);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(LessonFlowSheet)N(state)381@24079L40,381@24062L57,382@24143L64,383@24227L34,384@24285L79,384@24375L302,388@24679L415,384@24266L828:LessonSheets.kt#l1jo0e");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(state) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1019964613, i2, -1, "com.example.xie.workbench.lesson.LessonFlowSheet (LessonSheets.kt:379)");
            }
            final EditorDraft editorDraft = (EditorDraft) MapsKt.getValue(state.getDrafts(), state.currentMode());
            Object[] objArr = new Object[0];
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 933454797, "CC(remember):LessonSheets.kt#9igjgp");
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(editorDraft);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda61
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(editorDraft.getLesson().getContent(), null, 2, null);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final MutableState mutableState = (MutableState) RememberSaveableKt.rememberSaveable(objArr, (Function0) objRememberedValue, composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 933456869, "CC(remember):LessonSheets.kt#9igjgp");
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(editorDraft.getLesson().getFormatting().getFormulaMode(), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            final MutableState mutableState2 = (MutableState) objRememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 933459527, "CC(remember):LessonSheets.kt#9igjgp");
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            final MutableState mutableState3 = (MutableState) objRememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 933461428, "CC(remember):LessonSheets.kt#9igjgp");
            boolean zChanged = composerStartRestartGroup.changed(mutableState) | composerStartRestartGroup.changedInstance(editorDraft) | composerStartRestartGroup.changedInstance(state);
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = new Function0() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda62
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LessonSheetsKt.LessonFlowSheet$lambda$277$lambda$276(editorDraft, state, mutableState, mutableState3);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            EditorSheetsKt.SheetFrame("连续正文", (Function0) objRememberedValue4, ComposableLambdaKt.rememberComposableLambda(-1704759966, true, new Function2() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda63
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return LessonSheetsKt.LessonFlowSheet$lambda$281(state, mutableState, editorDraft, mutableState2, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), false, ComposableLambdaKt.rememberComposableLambda(-1192790924, true, new Function3() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda64
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return LessonSheetsKt.LessonFlowSheet$lambda$288(mutableState, mutableState2, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 24966, 8);
            if (LessonFlowSheet$lambda$274(mutableState3)) {
                composerStartRestartGroup.startReplaceGroup(933488040);
                ComposerKt.sourceInformation(composerStartRestartGroup, "394@25143L19,395@25215L53,395@25286L52,394@25112L227");
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 933488824, "CC(remember):LessonSheets.kt#9igjgp");
                Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue5 = new Function0() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda65
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return LessonSheetsKt.LessonFlowSheet$lambda$290$lambda$289(mutableState3);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                AndroidAlertDialog_androidKt.m2334AlertDialogOix01E0((Function0) objRememberedValue5, ComposableLambdaKt.rememberComposableLambda(-1549222056, true, new Function2() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda66
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return LessonSheetsKt.LessonFlowSheet$lambda$293(state, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), null, ComposableLambdaKt.rememberComposableLambda(-1978880362, true, new Function2() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda67
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return LessonSheetsKt.LessonFlowSheet$lambda$296(mutableState3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), null, ComposableSingletons$LessonSheetsKt.INSTANCE.getLambda$1886428628$app(), null, null, 0L, 0L, 0L, 0L, 0.0f, null, composerStartRestartGroup, 199734, 0, 16340);
                composerStartRestartGroup = composerStartRestartGroup;
            } else {
                composerStartRestartGroup.startReplaceGroup(-1151560963);
            }
            composerStartRestartGroup.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda69
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return LessonSheetsKt.LessonFlowSheet$lambda$297(state, i, (Composer) obj, ((Integer) obj2).intValue());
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
            Modifier modifierTestTag = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "lesson_save_flow");
            ComposerKt.sourceInformationMarkerStart(composer, -1891784681, "CC(remember):LessonSheets.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(workbenchState) | composer.changed(mutableState) | composer.changedInstance(editorDraft);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda122
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LessonSheetsKt.LessonFlowSheet$lambda$281$lambda$280$lambda$279(workbenchState, editorDraft, mutableState, mutableState2);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.PrimaryButton("确定", modifierTestTag, false, null, (Function0) objRememberedValue, composer, 54, 12);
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
                return LessonSheetsKt.LessonFlowSheet$lambda$281$lambda$280$lambda$279$lambda$278(editorDraft, mutableState, mutableState2, (LessonDocument) obj);
            }
        });
        workbenchState.setSheet(null);
        return Unit.INSTANCE;
    }

    static final LessonDocument LessonFlowSheet$lambda$281$lambda$280$lambda$279$lambda$278(EditorDraft editorDraft, MutableState mutableState, MutableState mutableState2, LessonDocument it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return LessonDocument.copy$default(it, null, null, null, LessonFlowSheet$lambda$268(mutableState), NoteFormatting.copy$default(GridFormattingKt.withEditedText(editorDraft.copy((12287 & 1) != 0 ? editorDraft.mode : null, (12287 & 2) != 0 ? editorDraft.text : it.getContent(), (12287 & 4) != 0 ? editorDraft.parameters : null, (12287 & 8) != 0 ? editorDraft.page : 0, (12287 & 16) != 0 ? editorDraft.asset : null, (12287 & 32) != 0 ? editorDraft.fontChoices : null, (12287 & 64) != 0 ? editorDraft.saved : false, (12287 & 128) != 0 ? editorDraft.desktopExtensions : null, (12287 & 256) != 0 ? editorDraft.writingEffects : null, (12287 & 512) != 0 ? editorDraft.baselineOverrides : null, (12287 & 1024) != 0 ? editorDraft.fondant : null, (12287 & 2048) != 0 ? editorDraft.grid : null, (12287 & 4096) != 0 ? editorDraft.note : it.getFormatting(), (12287 & 8192) != 0 ? editorDraft.lesson : null), LessonFlowSheet$lambda$268(mutableState)).getNote(), null, null, LessonFlowSheet$lambda$271(mutableState2), 0.0f, 0.0f, 0.0f, null, 123, null), 7, null);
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
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda99
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return LessonSheetsKt.LessonFlowSheet$lambda$288$lambda$283$lambda$282(mutableState2, (NoteFormulaMode) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            Function1 function1 = (Function1) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 484194180, "CC(remember):LessonSheets.kt#9igjgp");
            boolean zChanged = composer.changed(mutableState);
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda100
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return LessonSheetsKt.LessonFlowSheet$lambda$288$lambda$285$lambda$284(mutableState, (String) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            TextImportActionsKt.TextImportActions(function1, false, null, (Function1) objRememberedValue2, composer, 6, 6);
            String strLessonFlowSheet$lambda$268 = LessonFlowSheet$lambda$268(mutableState);
            ComposerKt.sourceInformationMarkerStart(composer, 484195856, "CC(remember):LessonSheets.kt#9igjgp");
            boolean zChanged2 = composer.changed(mutableState);
            Object objRememberedValue3 = composer.rememberedValue();
            if (zChanged2 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function1() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda102
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return LessonSheetsKt.LessonFlowSheet$lambda$288$lambda$287$lambda$286(mutableState, (String) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            OutlinedTextFieldKt.OutlinedTextField(strLessonFlowSheet$lambda$268, (Function1<? super String, Unit>) objRememberedValue3, TestTagKt.testTag(SizeKt.m1481heightInVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), C1364Dp.m8149constructorimpl(220.0f), 0.0f, 2, null), "lesson_flow_text"), false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$LessonSheetsKt.INSTANCE.getLambda$152428174$app(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, false, 0, 7, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, composer, 1573248, 805306368, 0, 7864248);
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
            boolean zChangedInstance = composer.changedInstance(workbenchState);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda38
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LessonSheetsKt.LessonFlowSheet$lambda$293$lambda$292$lambda$291(workbenchState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$LessonSheetsKt.INSTANCE.m8668getLambda$2104036101$app(), composer, 805306368, Videoio.CAP_PROP_XI_DEBOUNCE_POL);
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
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda92
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LessonSheetsKt.LessonFlowSheet$lambda$296$lambda$295$lambda$294(mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$LessonSheetsKt.INSTANCE.getLambda$1761272889$app(), composer, 805306374, Videoio.CAP_PROP_XI_DEBOUNCE_POL);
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
        Composer composerStartRestartGroup = composer.startRestartGroup(-896451142);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(LessonPageParametersSheet)N(state)401@25548L42,401@25532L58,401@25621L43,401@25605L59,402@25700L36,402@25684L52,403@25772L45,403@25756L61,405@26005L18,405@26031L359,408@26391L630,405@25968L1053:LessonSheets.kt#l1jo0e");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(state) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        boolean z = false;
        if (composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-896451142, i2, -1, "com.example.xie.workbench.lesson.LessonPageParametersSheet (LessonSheets.kt:399)");
            }
            final EditorDraft editorDraft = (EditorDraft) MapsKt.getValue(state.getDrafts(), state.currentMode());
            final LessonPage lessonPagePage = editorDraft.getLesson().page(editorDraft.getPage());
            Object[] objArr = new Object[0];
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1798885636, "CC(remember):LessonSheets.kt#9igjgp");
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(lessonPagePage);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda106
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(EditorScreensKt.measureLabel(lessonPagePage.getWidth()), null, 2, null);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final MutableState mutableState = (MutableState) RememberSaveableKt.rememberSaveable(objArr, (Function0) objRememberedValue, composerStartRestartGroup, 0);
            Object[] objArr2 = new Object[0];
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1798887973, "CC(remember):LessonSheets.kt#9igjgp");
            boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(lessonPagePage);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda107
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(EditorScreensKt.measureLabel(lessonPagePage.getHeight()), null, 2, null);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final MutableState mutableState2 = (MutableState) RememberSaveableKt.rememberSaveable(objArr2, (Function0) objRememberedValue2, composerStartRestartGroup, 0);
            Object[] objArr3 = new Object[0];
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1798890494, "CC(remember):LessonSheets.kt#9igjgp");
            boolean zChangedInstance3 = composerStartRestartGroup.changedInstance(lessonPagePage);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function0() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda108
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(lessonPagePage.getOutputBorders()), null, 2, null);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final MutableState mutableState3 = (MutableState) RememberSaveableKt.rememberSaveable(objArr3, (Function0) objRememberedValue3, composerStartRestartGroup, 0);
            Object[] objArr4 = new Object[0];
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1798892807, "CC(remember):LessonSheets.kt#9igjgp");
            boolean zChangedInstance4 = composerStartRestartGroup.changedInstance(lessonPagePage);
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance4 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = new Function0() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda109
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PrimitiveSnapshotStateKt.mutableFloatStateOf(lessonPagePage.getBackgroundOpacity());
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final MutableFloatState mutableFloatState = (MutableFloatState) RememberSaveableKt.rememberSaveable(objArr4, (Function0) objRememberedValue4, composerStartRestartGroup, 0);
            Float floatOrNull2 = StringsKt.toFloatOrNull(LessonPageParametersSheet$lambda$300(mutableState));
            if (floatOrNull2 != null) {
                float fFloatValue = floatOrNull2.floatValue();
                if (Math.abs(fFloatValue) <= Float.MAX_VALUE && 1.0f <= fFloatValue && fFloatValue <= 1000.0f && (floatOrNull = StringsKt.toFloatOrNull(LessonPageParametersSheet$lambda$304(mutableState2))) != null) {
                    float fFloatValue2 = floatOrNull.floatValue();
                    if (Math.abs(fFloatValue2) <= Float.MAX_VALUE && 1.0f <= fFloatValue2 && fFloatValue2 <= 1000.0f) {
                        z = true;
                    }
                }
            }
            String str = editorDraft.getMode().getLabel() + "页面参数";
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1798900236, "CC(remember):LessonSheets.kt#9igjgp");
            boolean zChangedInstance5 = composerStartRestartGroup.changedInstance(state);
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance5 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = new Function0() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda110
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LessonSheetsKt.LessonPageParametersSheet$lambda$317$lambda$316(state);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final boolean z2 = z;
            ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(1516953111, true, new Function2() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda111
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return LessonSheetsKt.LessonPageParametersSheet$lambda$323(z2, state, mutableState, mutableState2, mutableState3, editorDraft, mutableFloatState, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54);
            state = workbenchState;
            EditorSheetsKt.SheetFrame(str, (Function0) objRememberedValue5, composableLambdaRememberComposableLambda, false, ComposableLambdaKt.rememberComposableLambda(-588859735, true, new Function3() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda113
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return LessonSheetsKt.LessonPageParametersSheet$lambda$335(mutableState3, lessonPagePage, mutableFloatState, workbenchState, mutableState, mutableState2, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 24960, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda114
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return LessonSheetsKt.LessonPageParametersSheet$lambda$336(state, i, (Composer) obj, ((Integer) obj2).intValue());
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
            Modifier modifierTestTag = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "save_parameters");
            ComposerKt.sourceInformationMarkerStart(composer, 1798029320, "CC(remember):LessonSheets.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(workbenchState) | composer.changed(mutableState) | composer.changed(mutableState2) | composer.changed(mutableState3) | composer.changedInstance(editorDraft) | composer.changed(mutableFloatState);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                Function0 function0 = new Function0() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda124
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LessonSheetsKt.LessonPageParametersSheet$lambda$323$lambda$322$lambda$321(workbenchState, mutableState, mutableState2, mutableState3, editorDraft, mutableFloatState);
                    }
                };
                composer.updateRememberedValue(function0);
                objRememberedValue = function0;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.PrimaryButton("保存", modifierTestTag, z, null, (Function0) objRememberedValue, composer, 54, 8);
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
                return LessonSheetsKt.m301xa58a63b5(mutableState, mutableState2, mutableState3, (EditorDraft) obj);
            }
        });
        LessonDocumentKt.updateLesson(workbenchState, new Function1() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda121
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LessonSheetsKt.m302xa58a63cc(editorDraft, mutableFloatState, (LessonDocument) obj);
            }
        });
        workbenchState.setSheet(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: LessonPageParametersSheet$lambda$323$lambda$322$lambda$321$lambda$318 */
    static final EditorDraft m301xa58a63b5(MutableState mutableState, MutableState mutableState2, MutableState mutableState3, EditorDraft it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.copy((12287 & 1) != 0 ? it.mode : null, (12287 & 2) != 0 ? it.text : null, (12287 & 4) != 0 ? it.parameters : PageParameters.copy$default(it.getParameters(), Float.parseFloat(LessonPageParametersSheet$lambda$300(mutableState)), Float.parseFloat(LessonPageParametersSheet$lambda$304(mutableState2)), 0, 0, 0, 0.0f, 0.0f, 0.0f, 0.0f, null, null, 0, 0, false, false, LessonPageParametersSheet$lambda$308(mutableState3), false, false, 0.0f, false, 0, 0, 4161532, null), (12287 & 8) != 0 ? it.page : 0, (12287 & 16) != 0 ? it.asset : null, (12287 & 32) != 0 ? it.fontChoices : null, (12287 & 64) != 0 ? it.saved : false, (12287 & 128) != 0 ? it.desktopExtensions : null, (12287 & 256) != 0 ? it.writingEffects : null, (12287 & 512) != 0 ? it.baselineOverrides : null, (12287 & 1024) != 0 ? it.fondant : null, (12287 & 2048) != 0 ? it.grid : null, (12287 & 4096) != 0 ? it.note : null, (12287 & 8192) != 0 ? it.lesson : null);
    }

    /* JADX INFO: renamed from: LessonPageParametersSheet$lambda$323$lambda$322$lambda$321$lambda$320 */
    static final LessonDocument m302xa58a63cc(EditorDraft editorDraft, final MutableFloatState mutableFloatState, LessonDocument it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.replacePage(editorDraft.getPage(), new Function1() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda95
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LessonSheetsKt.m303x8cdbe316(mutableFloatState, (LessonPage) obj);
            }
        });
    }

    /* JADX INFO: renamed from: LessonPageParametersSheet$lambda$323$lambda$322$lambda$321$lambda$320$lambda$319 */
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
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(12.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_4, Alignment.INSTANCE.getTop(), composer, 6);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, companion);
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
            Updater.m4644setimpl(composerM4636constructorimpl, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(composerM4636constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(composerM4636constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(composerM4636constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(composerM4636constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -430341747, "C410@26491L10,410@26469L77,411@26582L11,411@26559L79:LessonSheets.kt#l1jo0e");
            String strLessonPageParametersSheet$lambda$300 = LessonPageParametersSheet$lambda$300(mutableState2);
            ComposerKt.sourceInformationMarkerStart(composer, 2064328535, "CC(remember):LessonSheets.kt#9igjgp");
            boolean zChanged = composer.changed(mutableState2);
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda85
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return LessonSheetsKt.m304x6292d8d1(mutableState2, (String) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.NumberField("宽", strLessonPageParametersSheet$lambda$300, (Function1) objRememberedValue, TestTagKt.testTag(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), "field_宽"), "mm", null, false, composer, 24582, 96);
            String strLessonPageParametersSheet$lambda$304 = LessonPageParametersSheet$lambda$304(mutableState3);
            ComposerKt.sourceInformationMarkerStart(composer, 2064331448, "CC(remember):LessonSheets.kt#9igjgp");
            boolean zChanged2 = composer.changed(mutableState3);
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda86
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return LessonSheetsKt.m305x71f62391(mutableState3, (String) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            Composer composer2 = composer;
            ComponentsKt.NumberField("高", strLessonPageParametersSheet$lambda$304, (Function1) objRememberedValue2, TestTagKt.testTag(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), "field_高"), "mm", null, false, composer2, 24582, 96);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            boolean zLessonPageParametersSheet$lambda$308 = LessonPageParametersSheet$lambda$308(mutableState);
            ComposerKt.sourceInformationMarkerStart(composer2, 1041487733, "CC(remember):LessonSheets.kt#9igjgp");
            boolean zChanged3 = composer2.changed(mutableState);
            Object objRememberedValue3 = composer2.rememberedValue();
            if (zChanged3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function1() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda87
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return LessonSheetsKt.LessonPageParametersSheet$lambda$335$lambda$330$lambda$329(mutableState, ((Boolean) obj).booleanValue());
                    }
                };
                composer2.updateRememberedValue(objRememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComponentsKt.ToggleSetting("输出边框", null, zLessonPageParametersSheet$lambda$308, false, false, false, (Function1) objRememberedValue3, composer2, 6, 58);
            if (lessonPage.getBackground().length() > 0) {
                composer2.startReplaceGroup(-2073560115);
                ComposerKt.sourceInformation(composer2, "415@26804L10,415@26771L55,416@26857L15,416@26839L80");
                str = "CC(remember):LessonSheets.kt#9igjgp";
                LocalizedUiKt.m8673UiTextIbK3jfQ("背景透明度", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getTitleSmall(), false, composer, 6, 0, 196606);
                float fLessonPageParametersSheet$lambda$312 = 1.0f - LessonPageParametersSheet$lambda$312(mutableFloatState);
                ComposerKt.sourceInformationMarkerStart(composer, 1041492664, str);
                boolean zChanged4 = composer.changed(mutableFloatState);
                Object objRememberedValue4 = composer.rememberedValue();
                if (zChanged4 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = new Function1() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda88
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return LessonSheetsKt.LessonPageParametersSheet$lambda$335$lambda$332$lambda$331(mutableFloatState, ((Float) obj).floatValue());
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue4);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                SliderKt.Slider(fLessonPageParametersSheet$lambda$312, (Function1) objRememberedValue4, TestTagKt.testTag(Modifier.INSTANCE, "lesson_background_opacity"), false, null, 0, null, null, null, composer, KyberEngine.KyberPolyBytes, 504);
                composer2 = composer;
            } else {
                str = "CC(remember):LessonSheets.kt#9igjgp";
                composer2.startReplaceGroup(-2100109383);
            }
            composer2.endReplaceGroup();
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composer2, 1041496775, str);
            boolean zChangedInstance = composer2.changedInstance(workbenchState);
            Object objRememberedValue5 = composer2.rememberedValue();
            if (zChangedInstance || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = new Function0() { // from class: com.example.xie.workbench.lesson.LessonSheetsKt$$ExternalSyntheticLambda89
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LessonSheetsKt.LessonPageParametersSheet$lambda$335$lambda$334$lambda$333(workbenchState);
                    }
                };
                composer2.updateRememberedValue(objRememberedValue5);
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComponentsKt.SecondaryButton("书写效果", modifierFillMaxWidth$default, false, false, (Function0) objRememberedValue5, composer2, 54, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: LessonPageParametersSheet$lambda$335$lambda$328$lambda$325$lambda$324 */
    static final Unit m304x6292d8d1(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: LessonPageParametersSheet$lambda$335$lambda$328$lambda$327$lambda$326 */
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
            public void dispose() throws IOException {
                Activity activity2 = activity;
                if ((activity2 == null || !activity2.isFinishing()) && Intrinsics.areEqual(workbenchState.getSheet(), str)) {
                    return;
                }
                LessonCamera.INSTANCE.discard(context, (String) LessonSheetsKt.LessonAddSheet$lambda$57(state).getFirst());
                LessonCamera.INSTANCE.discard(context, (String) LessonSheetsKt.LessonAddSheet$lambda$57(state).getSecond());
                function1.invoke(false);
            }
        };
    }

    private static final float LessonAddSheet$lambda$114$lambda$85(State<Float> state) {
        return state.getValue().floatValue();
    }
}
