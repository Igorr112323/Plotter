package com.example.xie.workbench.writing;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.pdf.PdfRenderer;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import androidx.activity.compose.ActivityResultRegistryKt;
import androidx.activity.compose.ManagedActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.FlowLayoutKt;
import androidx.compose.foundation.layout.FlowRowScope;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material3.AndroidAlertDialog_androidKt;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.OutlinedTextFieldKt;
import androidx.compose.material3.TextFieldColors;
import androidx.compose.p000ui.Alignment;
import androidx.compose.p000ui.ComposedModifierKt;
import androidx.compose.p000ui.Modifier;
import androidx.compose.p000ui.graphics.Shape;
import androidx.compose.p000ui.layout.MeasurePolicy;
import androidx.compose.p000ui.node.ComposeUiNode;
import androidx.compose.p000ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p000ui.platform.TestTagKt;
import androidx.compose.p000ui.text.TextStyle;
import androidx.compose.p000ui.text.input.VisualTransformation;
import androidx.compose.p000ui.unit.C1364Dp;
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
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.core.app.NotificationCompat;
import com.example.xie.workbench.localization.LocalizedUiKt;
import com.google.android.gms.tasks.Tasks;
import com.google.mlkit.vision.common.InputImage;
import com.google.mlkit.vision.text.Text;
import com.google.mlkit.vision.text.TextRecognition;
import com.google.mlkit.vision.text.TextRecognizer;
import com.google.mlkit.vision.text.chinese.ChineseTextRecognizerOptions;
import com.tom_roush.pdfbox.pdmodel.common.PDPageLabelRange;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.p010io.CloseableKt;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import org.bouncycastle.pqc.crypto.crystals.kyber.KyberEngine;
import org.opencv.videoio.Videoio;

/* JADX INFO: compiled from: TextImportActions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000`\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \u001aQ\u0010\u0000\u001a\u00020\u00012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\b2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\u0003H\u0007¢\u0006\u0002\u0010\u000b\u001a\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0000\u001a2\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\u0003H\u0080@¢\u0006\u0002\u0010\u0016¨\u0006\u0017²\u0006\f\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u008a\u008e\u0002²\u0006\n\u0010\u001a\u001a\u00020\u0006X\u008a\u008e\u0002²\u0006\f\u0010\u001b\u001a\u0004\u0018\u00010\nX\u008a\u008e\u0002²\u0006\f\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u008a\u008e\u0002²\u0006\f\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u008a\u008e\u0002²\u0006\n\u0010 \u001a\u00020!X\u008a\u008e\u0002²\u0006\u0010\u0010\"\u001a\b\u0012\u0004\u0012\u00020\n0#X\u008a\u008e\u0002"}, m444d2 = {"TextImportActions", "", "onMode", "Lkotlin/Function1;", "Lcom/example/xie/workbench/writing/NoteFormulaMode;", "canClear", "", "onClear", "Lkotlin/Function0;", "onImported", "", "(Lkotlin/jvm/functions/Function1;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "boundedBytes", "", "input", "Ljava/io/InputStream;", "recognizeDocument", "context", "Landroid/content/Context;", "uri", "Landroid/net/Uri;", NotificationCompat.CATEGORY_PROGRESS, "(Landroid/content/Context;Landroid/net/Uri;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app", "formula", "Lcom/example/xie/workbench/writing/FormulaImportKind;", "chemistry", NotificationCompat.CATEGORY_STATUS, "job", "Lkotlinx/coroutines/Job;", "review", "Lcom/example/xie/workbench/writing/TextImportResult;", "reviewIndex", "", "corrections", ""}, m445k = 2, m446mv = {2, 2, 0}, m448xi = 48)
public final class TextImportActionsKt {

    /* JADX INFO: compiled from: TextImportActions.kt */
    @Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[FormulaImportKind.values().length];
            try {
                iArr[FormulaImportKind.MATH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FormulaImportKind.PHYSICS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    static final Unit TextImportActions$lambda$62(Function1 function1, boolean z, Function0 function0, Function1 function2, int i, int i2, Composer composer, int i3) {
        TextImportActions(function1, z, function0, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0269  */
    /* JADX WARN: Code duplicated, block: B:103:0x026b  */
    /* JADX WARN: Code duplicated, block: B:106:0x0273  */
    /* JADX WARN: Code duplicated, block: B:110:0x0285  */
    /* JADX WARN: Code duplicated, block: B:113:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:115:0x032e  */
    /* JADX WARN: Code duplicated, block: B:118:0x033a  */
    /* JADX WARN: Code duplicated, block: B:119:0x033e  */
    /* JADX WARN: Code duplicated, block: B:122:0x03ed  */
    /* JADX WARN: Code duplicated, block: B:125:0x03f9  */
    /* JADX WARN: Code duplicated, block: B:126:0x03fd  */
    /* JADX WARN: Code duplicated, block: B:129:0x044b  */
    /* JADX WARN: Code duplicated, block: B:132:0x0454  */
    /* JADX WARN: Code duplicated, block: B:135:0x0513  */
    /* JADX WARN: Code duplicated, block: B:138:0x051f  */
    /* JADX WARN: Code duplicated, block: B:139:0x0523  */
    /* JADX WARN: Code duplicated, block: B:141:0x05a2  */
    /* JADX WARN: Code duplicated, block: B:144:0x05e9  */
    /* JADX WARN: Code duplicated, block: B:146:0x0606  */
    /* JADX WARN: Code duplicated, block: B:148:0x0638  */
    /* JADX WARN: Code duplicated, block: B:151:0x064a  */
    /* JADX WARN: Code duplicated, block: B:152:0x0654  */
    /* JADX WARN: Code duplicated, block: B:155:0x06af  */
    /* JADX WARN: Code duplicated, block: B:156:0x06ba  */
    /* JADX WARN: Code duplicated, block: B:158:0x06d7  */
    /* JADX WARN: Code duplicated, block: B:162:0x0762  */
    /* JADX WARN: Code duplicated, block: B:164:0x076a  */
    /* JADX WARN: Code duplicated, block: B:167:0x0775  */
    /* JADX WARN: Code duplicated, block: B:169:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x004f  */
    /* JADX WARN: Code duplicated, block: B:24:0x0052  */
    /* JADX WARN: Code duplicated, block: B:26:0x0056  */
    /* JADX WARN: Code duplicated, block: B:28:0x005e  */
    /* JADX WARN: Code duplicated, block: B:29:0x0061  */
    /* JADX WARN: Code duplicated, block: B:34:0x006b  */
    /* JADX WARN: Code duplicated, block: B:36:0x0071  */
    /* JADX WARN: Code duplicated, block: B:37:0x0074  */
    /* JADX WARN: Code duplicated, block: B:41:0x007e  */
    /* JADX WARN: Code duplicated, block: B:42:0x0080  */
    /* JADX WARN: Code duplicated, block: B:45:0x0089 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:46:0x008b  */
    /* JADX WARN: Code duplicated, block: B:47:0x008e  */
    /* JADX WARN: Code duplicated, block: B:50:0x0093  */
    /* JADX WARN: Code duplicated, block: B:51:0x0096  */
    /* JADX WARN: Code duplicated, block: B:54:0x009e  */
    /* JADX WARN: Code duplicated, block: B:57:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:60:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:63:0x011c  */
    /* JADX WARN: Code duplicated, block: B:66:0x013e  */
    /* JADX WARN: Code duplicated, block: B:69:0x015e  */
    /* JADX WARN: Code duplicated, block: B:72:0x017c  */
    /* JADX WARN: Code duplicated, block: B:75:0x019a  */
    /* JADX WARN: Code duplicated, block: B:78:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:79:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:82:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:83:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:86:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:87:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:90:0x0205  */
    /* JADX WARN: Code duplicated, block: B:93:0x0210  */
    /* JADX WARN: Code duplicated, block: B:94:0x0220  */
    /* JADX WARN: Code duplicated, block: B:98:0x0260  */
    /* JADX WARN: Code duplicated, block: B:99:0x0262  */
    public static final void TextImportActions(final Function1<? super NoteFormulaMode, Unit> onMode, boolean z, Function0<Unit> function0, final Function1<? super String, Unit> onImported, Composer composer, final int i, final int i2) {
        int i3;
        boolean z2;
        int i4;
        Function0<Unit> function1;
        int i5;
        boolean z3;
        final boolean z4;
        final Function0<Unit> function2;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        boolean z5;
        Function0<Unit> function3;
        Context context;
        Object objRememberedValue;
        CoroutineScope coroutineScope;
        Object objRememberedValue2;
        MutableState mutableState;
        Object objRememberedValue3;
        MutableState mutableState2;
        Object objRememberedValue4;
        MutableState mutableState3;
        Object objRememberedValue5;
        final MutableState mutableState4;
        Object objRememberedValue6;
        MutableState mutableState5;
        Object objRememberedValue7;
        MutableIntState mutableIntState;
        Object objRememberedValue8;
        MutableState mutableState6;
        int i6;
        boolean z6;
        int i7;
        boolean z7;
        boolean z8;
        Object objRememberedValue9;
        int i8;
        final MutableState mutableState7;
        final MutableState mutableState8;
        final MutableState mutableState9;
        final CoroutineScope coroutineScope2;
        final MutableState mutableState10;
        final MutableState mutableState11;
        final MutableIntState mutableIntState2;
        final Context context2;
        ActivityResultContracts.OpenDocument openDocument;
        boolean z9;
        boolean z10;
        boolean z11;
        Object objRememberedValue10;
        ActivityResultContracts.OpenDocument openDocument2;
        final ComposableLambda composableLambdaRememberComposableLambda;
        final ComposableLambda composableLambdaRememberComposableLambda2;
        final ComposableLambda composableLambdaRememberComposableLambda3;
        Function0<Unit> function4;
        final MutableState mutableState12;
        String str;
        Composer composer2;
        final MutableState mutableState13;
        MutableState mutableState14;
        final MutableState mutableState15;
        String strTextImportActions$lambda$7;
        final TextImportResult textImportResultTextImportActions$lambda$13;
        Object objRememberedValue11;
        Object objRememberedValue12;
        Function0<ComposeUiNode> constructor;
        Function0<ComposeUiNode> constructor2;
        boolean z12;
        Function0<ComposeUiNode> constructor3;
        int i9;
        Intrinsics.checkNotNullParameter(onMode, "onMode");
        Intrinsics.checkNotNullParameter(onImported, "onImported");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1644000694);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(TextImportActions)N(onMode,canClear,onClear,onImported)29@1223L7,29@1241L24,30@1285L50,31@1357L31,32@1407L39,33@1462L36,34@1517L49,35@1590L30,36@1644L51,64@3393L37,64@3320L110,65@3518L36,65@3445L109,66@3604L274,69@3925L192,72@4167L968:TextImportActions.kt#ccbhr6");
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(onMode) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i10 = i2 & 2;
        if (i10 == 0) {
            if ((i & 48) == 0) {
                z2 = z;
                i3 |= composerStartRestartGroup.changed(z2) ? 32 : 16;
            }
            i4 = i2 & 4;
            if (i4 != 0) {
                if ((i & KyberEngine.KyberPolyBytes) == 0) {
                    function1 = function0;
                    if (composerStartRestartGroup.changedInstance(function1)) {
                        i5 = 256;
                    } else {
                        i5 = 128;
                    }
                    i3 |= i5;
                }
                if ((i & 3072) == 0) {
                    if (composerStartRestartGroup.changedInstance(onImported)) {
                        i9 = 2048;
                    } else {
                        i9 = 1024;
                    }
                    i3 |= i9;
                }
                if ((i3 & 1171) != 1170) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (composerStartRestartGroup.shouldExecute(z3, i3 & 1)) {
                    if (i10 != 0) {
                        z5 = false;
                    } else {
                        z5 = z2;
                    }
                    if (i4 != 0) {
                        function3 = null;
                    } else {
                        function3 = function1;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1644000694, i3, -1, "com.example.xie.workbench.writing.TextImportActions (TextImportActions.kt:28)");
                    }
                    ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object objConsume = composerStartRestartGroup.consume(localContext);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    context = (Context) objConsume;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)600@27430L68:Effects.kt#9igjgp");
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    coroutineScope = (CoroutineScope) objRememberedValue;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 663305500, "CC(remember):TextImportActions.kt#9igjgp");
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    mutableState = (MutableState) objRememberedValue2;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 663307785, "CC(remember):TextImportActions.kt#9igjgp");
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    mutableState2 = (MutableState) objRememberedValue3;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 663309393, "CC(remember):TextImportActions.kt#9igjgp");
                    objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                    }
                    mutableState3 = (MutableState) objRememberedValue4;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 663311150, "CC(remember):TextImportActions.kt#9igjgp");
                    objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                    }
                    mutableState4 = (MutableState) objRememberedValue5;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 663312923, "CC(remember):TextImportActions.kt#9igjgp");
                    objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                    }
                    mutableState5 = (MutableState) objRememberedValue6;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 663315240, "CC(remember):TextImportActions.kt#9igjgp");
                    objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue7 = SnapshotIntStateKt.mutableIntStateOf(0);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                    }
                    mutableIntState = (MutableIntState) objRememberedValue7;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 663316989, "CC(remember):TextImportActions.kt#9igjgp");
                    objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue8 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                    }
                    mutableState6 = (MutableState) objRememberedValue8;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ActivityResultContracts.OpenDocument openDocument3 = new ActivityResultContracts.OpenDocument();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 663372943, "CC(remember):TextImportActions.kt#9igjgp");
                    boolean zChangedInstance = composerStartRestartGroup.changedInstance(coroutineScope) | composerStartRestartGroup.changedInstance(context);
                    i6 = i3 & 7168;
                    if (i6 == 2048) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    boolean z13 = z6 | zChangedInstance;
                    i7 = i3 & 14;
                    if (i7 == 4) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    z8 = z13 | z7;
                    objRememberedValue9 = composerStartRestartGroup.rememberedValue();
                    if (z8) {
                        i8 = i3;
                    } else {
                        i8 = i3;
                        if (objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                            mutableState7 = mutableState6;
                            mutableState8 = mutableState3;
                            mutableState9 = mutableState5;
                            coroutineScope2 = coroutineScope;
                            mutableState10 = mutableState;
                            mutableState11 = mutableState2;
                            mutableIntState2 = mutableIntState;
                            context2 = context;
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        final ManagedActivityResultLauncher managedActivityResultLauncherRememberLauncherForActivityResult = ActivityResultRegistryKt.rememberLauncherForActivityResult(openDocument3, (Function1) objRememberedValue9, composerStartRestartGroup, 0);
                        openDocument = new ActivityResultContracts.OpenDocument();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 663376942, r8);
                        boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(coroutineScope2) | composerStartRestartGroup.changedInstance(context2);
                        if (i6 == 2048) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        boolean z14 = zChangedInstance2 | z9;
                        if (i7 == 4) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        z11 = z14 | z10;
                        objRememberedValue10 = composerStartRestartGroup.rememberedValue();
                        if (!z11 || objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                            openDocument2 = openDocument;
                            Function1 function5 = new Function1() { // from class: com.example.xie.workbench.writing.TextImportActionsKt$$ExternalSyntheticLambda18
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return TextImportActionsKt.TextImportActions$lambda$25$lambda$24(coroutineScope2, mutableState8, context2, mutableState10, onImported, onMode, mutableState11, mutableState9, mutableIntState2, mutableState7, mutableState4, (Uri) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(function5);
                            objRememberedValue10 = function5;
                        } else {
                            openDocument2 = openDocument;
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        final ManagedActivityResultLauncher managedActivityResultLauncherRememberLauncherForActivityResult2 = ActivityResultRegistryKt.rememberLauncherForActivityResult(openDocument2, (Function1) objRememberedValue10, composerStartRestartGroup, 0);
                        composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(1840286019, true, new Function2() { // from class: com.example.xie.workbench.writing.TextImportActionsKt$$ExternalSyntheticLambda19
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return TextImportActionsKt.TextImportActions$lambda$28(managedActivityResultLauncherRememberLauncherForActivityResult, mutableState4, mutableState11, mutableState10, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composerStartRestartGroup, 54);
                        composableLambdaRememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(-1913993803, true, new Function2() { // from class: com.example.xie.workbench.writing.TextImportActionsKt$$ExternalSyntheticLambda20
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return TextImportActionsKt.TextImportActions$lambda$31(managedActivityResultLauncherRememberLauncherForActivityResult2, mutableState4, mutableState11, mutableState10, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composerStartRestartGroup, 54);
                        composableLambdaRememberComposableLambda3 = ComposableLambdaKt.rememberComposableLambda(-1237030923, true, new Function2() { // from class: com.example.xie.workbench.writing.TextImportActionsKt$$ExternalSyntheticLambda21
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return TextImportActionsKt.TextImportActions$lambda$38(managedActivityResultLauncherRememberLauncherForActivityResult, mutableState4, mutableState11, mutableState10, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composerStartRestartGroup, 54);
                        if (function3 != null) {
                            composerStartRestartGroup.startReplaceGroup(663429754);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "77@5158L368");
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                            Modifier.Companion companion = Modifier.INSTANCE;
                            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
                            constructor = ComposeUiNode.INSTANCE.getConstructor();
                            MutableState mutableState16 = mutableState11;
                            MutableState mutableState17 = mutableState8;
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
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1418237551, "C78@5220L21,78@5175L247,83@5476L21,83@5431L89:TextImportActions.kt#ccbhr6");
                            Modifier modifierHorizontalScroll$default = ScrollKt.horizontalScroll$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1), false, null, false, 14, null);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composerStartRestartGroup, 0);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierHorizontalScroll$default);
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
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 384112212, "C79@5258L99,80@5370L16,81@5399L13:TextImportActions.kt#ccbhr6");
                            if (z5 || TextImportActions$lambda$10(mutableState4) != null) {
                                z12 = false;
                            } else {
                                z12 = true;
                            }
                            Function0<Unit> function6 = function3;
                            ButtonKt.TextButton(function6, TestTagKt.testTag(Modifier.INSTANCE, "clear_text"), z12, null, null, null, null, null, null, ComposableSingletons$TextImportActionsKt.INSTANCE.getLambda$1959301272$app(), composerStartRestartGroup, ((i8 >> 6) & 14) | 805306416, 504);
                            function4 = function6;
                            composableLambdaRememberComposableLambda.invoke(composerStartRestartGroup, 6);
                            composableLambdaRememberComposableLambda2.invoke(composerStartRestartGroup, 6);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            composerStartRestartGroup.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            Modifier modifierHorizontalScroll$default2 = ScrollKt.horizontalScroll$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1), false, null, false, 14, null);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                            MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composerStartRestartGroup, 0);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                            int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                            CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierHorizontalScroll$default2);
                            constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            composerStartRestartGroup.startReusableNode();
                            if (composerStartRestartGroup.getInserting()) {
                                composerStartRestartGroup.createNode(constructor3);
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
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2045993941, "C83@5502L16:TextImportActions.kt#ccbhr6");
                            composableLambdaRememberComposableLambda3.invoke(composerStartRestartGroup, 6);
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
                            composerStartRestartGroup.endReplaceGroup();
                            mutableState12 = mutableState17;
                            str = "CC(remember):TextImportActions.kt#9igjgp";
                            composer2 = composerStartRestartGroup;
                            mutableState14 = mutableState16;
                            mutableState13 = mutableState4;
                        } else {
                            function4 = function3;
                            composerStartRestartGroup.startReplaceGroup(663441441);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "84@5540L79,84@5532L87");
                            ComposableLambda composableLambdaRememberComposableLambda4 = ComposableLambdaKt.rememberComposableLambda(274297505, true, new Function3() { // from class: com.example.xie.workbench.writing.TextImportActionsKt$$ExternalSyntheticLambda22
                                @Override // kotlin.jvm.functions.Function3
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    return TextImportActionsKt.TextImportActions$lambda$42(composableLambdaRememberComposableLambda, composableLambdaRememberComposableLambda3, composableLambdaRememberComposableLambda2, (FlowRowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                                }
                            }, composerStartRestartGroup, 54);
                            mutableState12 = mutableState8;
                            str = "CC(remember):TextImportActions.kt#9igjgp";
                            composer2 = composerStartRestartGroup;
                            mutableState13 = mutableState4;
                            mutableState14 = mutableState11;
                            FlowLayoutKt.FlowRow(null, null, null, null, 0, 0, composableLambdaRememberComposableLambda4, composer2, 1572864, 63);
                            composer2.endReplaceGroup();
                        }
                        if (TextImportActions$lambda$10(mutableState13) != null) {
                            composer2.startReplaceGroup(663444755);
                            ComposerKt.sourceInformation(composer2, "89@5648L15,89@5637L41");
                            ComposerKt.sourceInformationMarkerStart(composer2, 663445081, str);
                            objRememberedValue12 = composer2.rememberedValue();
                            if (objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue12 = new Function0() { // from class: com.example.xie.workbench.writing.TextImportActionsKt$$ExternalSyntheticLambda1
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return TextImportActionsKt.TextImportActions$lambda$44$lambda$43(mutableState13);
                                    }
                                };
                                composer2.updateRememberedValue(objRememberedValue12);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            Composer composer3 = composer2;
                            mutableState15 = mutableState9;
                            ButtonKt.TextButton((Function0) objRememberedValue12, null, false, null, null, null, null, null, null, ComposableSingletons$TextImportActionsKt.INSTANCE.getLambda$355501915$app(), composer3, 805306374, Videoio.CAP_PROP_XI_DEBOUNCE_POL);
                            composerStartRestartGroup = composer3;
                        } else {
                            composerStartRestartGroup = composer2;
                            mutableState15 = mutableState9;
                            composerStartRestartGroup.startReplaceGroup(-913643240);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        strTextImportActions$lambda$7 = TextImportActions$lambda$7(mutableState12);
                        if (strTextImportActions$lambda$7 == null) {
                            composerStartRestartGroup.startReplaceGroup(-907993615);
                            composerStartRestartGroup.endReplaceGroup();
                        } else {
                            composerStartRestartGroup.startReplaceGroup(-907993614);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "*90@5723L10,90@5695L97");
                            Composer composer4 = composerStartRestartGroup;
                            LocalizedUiKt.m8673UiTextIbK3jfQ(strTextImportActions$lambda$7, TestTagKt.testTag(Modifier.INSTANCE, "grid_import_status"), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, MaterialTheme.$stable).getBodySmall(), false, composer4, 48, 0, 196604);
                            composerStartRestartGroup = composer4;
                            Unit unit = Unit.INSTANCE;
                            composerStartRestartGroup.endReplaceGroup();
                            Unit unit2 = Unit.INSTANCE;
                        }
                        textImportResultTextImportActions$lambda$13 = TextImportActions$lambda$13(mutableState15);
                        if (textImportResultTextImportActions$lambda$13 == null) {
                            composerStartRestartGroup.startReplaceGroup(-907848132);
                            composerStartRestartGroup.endReplaceGroup();
                        } else {
                            composerStartRestartGroup.startReplaceGroup(-907848131);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "*92@5857L28,98@6480L352,102@6860L54,92@5892L58,93@5969L496,92@5828L1087");
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -37026321, str);
                            objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue11 = new Function0() { // from class: com.example.xie.workbench.writing.TextImportActionsKt$$ExternalSyntheticLambda2
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return TextImportActionsKt.TextImportActions$lambda$61$lambda$47$lambda$46(mutableState15, mutableState12);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            final MutableState mutableState18 = mutableState14;
                            final MutableState mutableState19 = mutableState10;
                            final MutableState mutableState20 = mutableState12;
                            final MutableIntState mutableIntState3 = mutableIntState2;
                            final MutableState mutableState21 = mutableState7;
                            Composer composer5 = composerStartRestartGroup;
                            AndroidAlertDialog_androidKt.m2334AlertDialogOix01E0((Function0) objRememberedValue11, ComposableLambdaKt.rememberComposableLambda(-1724517045, true, new Function2() { // from class: com.example.xie.workbench.writing.TextImportActionsKt$$ExternalSyntheticLambda3
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return TextImportActionsKt.TextImportActions$lambda$61$lambda$51(textImportResultTextImportActions$lambda$13, onImported, onMode, mutableIntState3, mutableState21, mutableState18, mutableState19, mutableState15, mutableState20, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            }, composerStartRestartGroup, 54), null, ComposableLambdaKt.rememberComposableLambda(-1993682423, true, new Function2() { // from class: com.example.xie.workbench.writing.TextImportActionsKt$$ExternalSyntheticLambda4
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return TextImportActionsKt.TextImportActions$lambda$61$lambda$54(mutableState15, mutableState20, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            }, composerStartRestartGroup, 54), null, ComposableLambdaKt.rememberComposableLambda(2032119495, true, new Function2() { // from class: com.example.xie.workbench.writing.TextImportActionsKt$$ExternalSyntheticLambda15
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return TextImportActionsKt.TextImportActions$lambda$61$lambda$55(textImportResultTextImportActions$lambda$13, mutableIntState3, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(1897536806, true, new Function2() { // from class: com.example.xie.workbench.writing.TextImportActionsKt$$ExternalSyntheticLambda16
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return TextImportActionsKt.TextImportActions$lambda$61$lambda$60(textImportResultTextImportActions$lambda$13, mutableIntState3, mutableState21, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            }, composerStartRestartGroup, 54), null, 0L, 0L, 0L, 0L, 0.0f, null, composer5, 1772598, 0, 16276);
                            composerStartRestartGroup = composer5;
                            Unit unit3 = Unit.INSTANCE;
                            composerStartRestartGroup.endReplaceGroup();
                            Unit unit4 = Unit.INSTANCE;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        z4 = z5;
                        function2 = function4;
                    }
                    mutableState7 = mutableState6;
                    mutableState8 = mutableState3;
                    mutableState9 = mutableState5;
                    coroutineScope2 = coroutineScope;
                    mutableState10 = mutableState;
                    mutableState11 = mutableState2;
                    mutableIntState2 = mutableIntState;
                    context2 = context;
                    objRememberedValue9 = new Function1() { // from class: com.example.xie.workbench.writing.TextImportActionsKt$$ExternalSyntheticLambda11
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return TextImportActionsKt.TextImportActions$lambda$23$lambda$22(coroutineScope2, mutableState8, context2, mutableState10, onImported, onMode, mutableState11, mutableState9, mutableIntState2, mutableState7, mutableState4, (Uri) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    final ManagedActivityResultLauncher managedActivityResultLauncherRememberLauncherForActivityResult3 = ActivityResultRegistryKt.rememberLauncherForActivityResult(openDocument3, (Function1) objRememberedValue9, composerStartRestartGroup, 0);
                    openDocument = new ActivityResultContracts.OpenDocument();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 663376942, r8);
                    boolean zChangedInstance3 = composerStartRestartGroup.changedInstance(coroutineScope2) | composerStartRestartGroup.changedInstance(context2);
                    if (i6 == 2048) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    boolean z15 = zChangedInstance3 | z9;
                    if (i7 == 4) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    z11 = z15 | z10;
                    objRememberedValue10 = composerStartRestartGroup.rememberedValue();
                    if (z11) {
                        openDocument2 = openDocument;
                        Function1 function7 = new Function1() { // from class: com.example.xie.workbench.writing.TextImportActionsKt$$ExternalSyntheticLambda18
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return TextImportActionsKt.TextImportActions$lambda$25$lambda$24(coroutineScope2, mutableState8, context2, mutableState10, onImported, onMode, mutableState11, mutableState9, mutableIntState2, mutableState7, mutableState4, (Uri) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(function7);
                        objRememberedValue10 = function7;
                    } else {
                        openDocument2 = openDocument;
                        Function1 function8 = new Function1() { // from class: com.example.xie.workbench.writing.TextImportActionsKt$$ExternalSyntheticLambda18
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return TextImportActionsKt.TextImportActions$lambda$25$lambda$24(coroutineScope2, mutableState8, context2, mutableState10, onImported, onMode, mutableState11, mutableState9, mutableIntState2, mutableState7, mutableState4, (Uri) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(function8);
                        objRememberedValue10 = function8;
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    final ManagedActivityResultLauncher managedActivityResultLauncherRememberLauncherForActivityResult4 = ActivityResultRegistryKt.rememberLauncherForActivityResult(openDocument2, (Function1) objRememberedValue10, composerStartRestartGroup, 0);
                    composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(1840286019, true, new Function2() { // from class: com.example.xie.workbench.writing.TextImportActionsKt$$ExternalSyntheticLambda19
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return TextImportActionsKt.TextImportActions$lambda$28(managedActivityResultLauncherRememberLauncherForActivityResult3, mutableState4, mutableState11, mutableState10, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54);
                    composableLambdaRememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(-1913993803, true, new Function2() { // from class: com.example.xie.workbench.writing.TextImportActionsKt$$ExternalSyntheticLambda20
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return TextImportActionsKt.TextImportActions$lambda$31(managedActivityResultLauncherRememberLauncherForActivityResult4, mutableState4, mutableState11, mutableState10, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54);
                    composableLambdaRememberComposableLambda3 = ComposableLambdaKt.rememberComposableLambda(-1237030923, true, new Function2() { // from class: com.example.xie.workbench.writing.TextImportActionsKt$$ExternalSyntheticLambda21
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return TextImportActionsKt.TextImportActions$lambda$38(managedActivityResultLauncherRememberLauncherForActivityResult3, mutableState4, mutableState11, mutableState10, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54);
                    if (function3 != null) {
                        composerStartRestartGroup.startReplaceGroup(663429754);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "77@5158L368");
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        Modifier.Companion companion2 = Modifier.INSTANCE;
                        MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                        CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion2);
                        constructor = ComposeUiNode.INSTANCE.getConstructor();
                        MutableState mutableState110 = mutableState11;
                        MutableState mutableState111 = mutableState8;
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
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1418237551, "C78@5220L21,78@5175L247,83@5476L21,83@5431L89:TextImportActions.kt#ccbhr6");
                        Modifier modifierHorizontalScroll$default3 = ScrollKt.horizontalScroll$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1), false, null, false, 14, null);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicyRowMeasurePolicy3 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composerStartRestartGroup, 0);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                        CompositionLocalMap currentCompositionLocalMap5 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierHorizontalScroll$default3);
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
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 384112212, "C79@5258L99,80@5370L16,81@5399L13:TextImportActions.kt#ccbhr6");
                        if (z5) {
                            z12 = false;
                        } else {
                            z12 = false;
                        }
                        Function0<Unit> function9 = function3;
                        ButtonKt.TextButton(function9, TestTagKt.testTag(Modifier.INSTANCE, "clear_text"), z12, null, null, null, null, null, null, ComposableSingletons$TextImportActionsKt.INSTANCE.getLambda$1959301272$app(), composerStartRestartGroup, ((i8 >> 6) & 14) | 805306416, 504);
                        function4 = function9;
                        composableLambdaRememberComposableLambda.invoke(composerStartRestartGroup, 6);
                        composableLambdaRememberComposableLambda2.invoke(composerStartRestartGroup, 6);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        Modifier modifierHorizontalScroll$default4 = ScrollKt.horizontalScroll$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1), false, null, false, 14, null);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicyRowMeasurePolicy4 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composerStartRestartGroup, 0);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                        CompositionLocalMap currentCompositionLocalMap6 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier6 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierHorizontalScroll$default4);
                        constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(constructor3);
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
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2045993941, "C83@5502L16:TextImportActions.kt#ccbhr6");
                        composableLambdaRememberComposableLambda3.invoke(composerStartRestartGroup, 6);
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
                        composerStartRestartGroup.endReplaceGroup();
                        mutableState12 = mutableState111;
                        str = "CC(remember):TextImportActions.kt#9igjgp";
                        composer2 = composerStartRestartGroup;
                        mutableState14 = mutableState110;
                        mutableState13 = mutableState4;
                    } else {
                        function4 = function3;
                        composerStartRestartGroup.startReplaceGroup(663441441);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "84@5540L79,84@5532L87");
                        ComposableLambda composableLambdaRememberComposableLambda5 = ComposableLambdaKt.rememberComposableLambda(274297505, true, new Function3() { // from class: com.example.xie.workbench.writing.TextImportActionsKt$$ExternalSyntheticLambda22
                            @Override // kotlin.jvm.functions.Function3
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return TextImportActionsKt.TextImportActions$lambda$42(composableLambdaRememberComposableLambda, composableLambdaRememberComposableLambda3, composableLambdaRememberComposableLambda2, (FlowRowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                            }
                        }, composerStartRestartGroup, 54);
                        mutableState12 = mutableState8;
                        str = "CC(remember):TextImportActions.kt#9igjgp";
                        composer2 = composerStartRestartGroup;
                        mutableState13 = mutableState4;
                        mutableState14 = mutableState11;
                        FlowLayoutKt.FlowRow(null, null, null, null, 0, 0, composableLambdaRememberComposableLambda5, composer2, 1572864, 63);
                        composer2.endReplaceGroup();
                    }
                    if (TextImportActions$lambda$10(mutableState13) != null) {
                        composer2.startReplaceGroup(663444755);
                        ComposerKt.sourceInformation(composer2, "89@5648L15,89@5637L41");
                        ComposerKt.sourceInformationMarkerStart(composer2, 663445081, str);
                        objRememberedValue12 = composer2.rememberedValue();
                        if (objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue12 = new Function0() { // from class: com.example.xie.workbench.writing.TextImportActionsKt$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return TextImportActionsKt.TextImportActions$lambda$44$lambda$43(mutableState13);
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue12);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        Composer composer6 = composer2;
                        mutableState15 = mutableState9;
                        ButtonKt.TextButton((Function0) objRememberedValue12, null, false, null, null, null, null, null, null, ComposableSingletons$TextImportActionsKt.INSTANCE.getLambda$355501915$app(), composer6, 805306374, Videoio.CAP_PROP_XI_DEBOUNCE_POL);
                        composerStartRestartGroup = composer6;
                    } else {
                        composerStartRestartGroup = composer2;
                        mutableState15 = mutableState9;
                        composerStartRestartGroup.startReplaceGroup(-913643240);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    strTextImportActions$lambda$7 = TextImportActions$lambda$7(mutableState12);
                    if (strTextImportActions$lambda$7 == null) {
                        composerStartRestartGroup.startReplaceGroup(-907993615);
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        composerStartRestartGroup.startReplaceGroup(-907993614);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "*90@5723L10,90@5695L97");
                        Composer composer7 = composerStartRestartGroup;
                        LocalizedUiKt.m8673UiTextIbK3jfQ(strTextImportActions$lambda$7, TestTagKt.testTag(Modifier.INSTANCE, "grid_import_status"), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, MaterialTheme.$stable).getBodySmall(), false, composer7, 48, 0, 196604);
                        composerStartRestartGroup = composer7;
                        Unit unit5 = Unit.INSTANCE;
                        composerStartRestartGroup.endReplaceGroup();
                        Unit unit6 = Unit.INSTANCE;
                    }
                    textImportResultTextImportActions$lambda$13 = TextImportActions$lambda$13(mutableState15);
                    if (textImportResultTextImportActions$lambda$13 == null) {
                        composerStartRestartGroup.startReplaceGroup(-907848132);
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        composerStartRestartGroup.startReplaceGroup(-907848131);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "*92@5857L28,98@6480L352,102@6860L54,92@5892L58,93@5969L496,92@5828L1087");
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -37026321, str);
                        objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue11 = new Function0() { // from class: com.example.xie.workbench.writing.TextImportActionsKt$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return TextImportActionsKt.TextImportActions$lambda$61$lambda$47$lambda$46(mutableState15, mutableState12);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        final MutableState mutableState112 = mutableState14;
                        final MutableState mutableState113 = mutableState10;
                        final MutableState mutableState22 = mutableState12;
                        final MutableIntState mutableIntState4 = mutableIntState2;
                        final MutableState mutableState23 = mutableState7;
                        Composer composer8 = composerStartRestartGroup;
                        AndroidAlertDialog_androidKt.m2334AlertDialogOix01E0((Function0) objRememberedValue11, ComposableLambdaKt.rememberComposableLambda(-1724517045, true, new Function2() { // from class: com.example.xie.workbench.writing.TextImportActionsKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return TextImportActionsKt.TextImportActions$lambda$61$lambda$51(textImportResultTextImportActions$lambda$13, onImported, onMode, mutableIntState4, mutableState23, mutableState112, mutableState113, mutableState15, mutableState22, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composerStartRestartGroup, 54), null, ComposableLambdaKt.rememberComposableLambda(-1993682423, true, new Function2() { // from class: com.example.xie.workbench.writing.TextImportActionsKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return TextImportActionsKt.TextImportActions$lambda$61$lambda$54(mutableState15, mutableState22, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composerStartRestartGroup, 54), null, ComposableLambdaKt.rememberComposableLambda(2032119495, true, new Function2() { // from class: com.example.xie.workbench.writing.TextImportActionsKt$$ExternalSyntheticLambda15
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return TextImportActionsKt.TextImportActions$lambda$61$lambda$55(textImportResultTextImportActions$lambda$13, mutableIntState4, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(1897536806, true, new Function2() { // from class: com.example.xie.workbench.writing.TextImportActionsKt$$ExternalSyntheticLambda16
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return TextImportActionsKt.TextImportActions$lambda$61$lambda$60(textImportResultTextImportActions$lambda$13, mutableIntState4, mutableState23, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composerStartRestartGroup, 54), null, 0L, 0L, 0L, 0L, 0.0f, null, composer8, 1772598, 0, 16276);
                        composerStartRestartGroup = composer8;
                        Unit unit7 = Unit.INSTANCE;
                        composerStartRestartGroup.endReplaceGroup();
                        Unit unit8 = Unit.INSTANCE;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    z4 = z5;
                    function2 = function4;
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    z4 = z2;
                    function2 = function1;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.writing.TextImportActionsKt$$ExternalSyntheticLambda17
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return TextImportActionsKt.TextImportActions$lambda$62(onMode, z4, function2, onImported, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= KyberEngine.KyberPolyBytes;
            function1 = function0;
            if ((i & 3072) == 0) {
                if (composerStartRestartGroup.changedInstance(onImported)) {
                    i9 = 2048;
                } else {
                    i9 = 1024;
                }
                i3 |= i9;
            }
            if ((i3 & 1171) != 1170) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (composerStartRestartGroup.shouldExecute(z3, i3 & 1)) {
                if (i10 != 0) {
                    z5 = false;
                } else {
                    z5 = z2;
                }
                if (i4 != 0) {
                    function3 = null;
                } else {
                    function3 = function1;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1644000694, i3, -1, "com.example.xie.workbench.writing.TextImportActions (TextImportActions.kt:28)");
                }
                ProvidableCompositionLocal<Context> localContext2 = AndroidCompositionLocals_androidKt.getLocalContext();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume2 = composerStartRestartGroup.consume(localContext2);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                context = (Context) objConsume2;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)600@27430L68:Effects.kt#9igjgp");
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                coroutineScope = (CoroutineScope) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 663305500, "CC(remember):TextImportActions.kt#9igjgp");
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                mutableState = (MutableState) objRememberedValue2;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 663307785, "CC(remember):TextImportActions.kt#9igjgp");
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                mutableState2 = (MutableState) objRememberedValue3;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 663309393, "CC(remember):TextImportActions.kt#9igjgp");
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                mutableState3 = (MutableState) objRememberedValue4;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 663311150, "CC(remember):TextImportActions.kt#9igjgp");
                objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                }
                mutableState4 = (MutableState) objRememberedValue5;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 663312923, "CC(remember):TextImportActions.kt#9igjgp");
                objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                }
                mutableState5 = (MutableState) objRememberedValue6;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 663315240, "CC(remember):TextImportActions.kt#9igjgp");
                objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue7 = SnapshotIntStateKt.mutableIntStateOf(0);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                }
                mutableIntState = (MutableIntState) objRememberedValue7;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 663316989, "CC(remember):TextImportActions.kt#9igjgp");
                objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue8 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                }
                mutableState6 = (MutableState) objRememberedValue8;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ActivityResultContracts.OpenDocument openDocument4 = new ActivityResultContracts.OpenDocument();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 663372943, "CC(remember):TextImportActions.kt#9igjgp");
                boolean zChangedInstance4 = composerStartRestartGroup.changedInstance(coroutineScope) | composerStartRestartGroup.changedInstance(context);
                i6 = i3 & 7168;
                if (i6 == 2048) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                boolean z16 = z6 | zChangedInstance4;
                i7 = i3 & 14;
                if (i7 == 4) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                z8 = z16 | z7;
                objRememberedValue9 = composerStartRestartGroup.rememberedValue();
                if (z8) {
                    i8 = i3;
                    if (objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                        mutableState7 = mutableState6;
                        mutableState8 = mutableState3;
                        mutableState9 = mutableState5;
                        coroutineScope2 = coroutineScope;
                        mutableState10 = mutableState;
                        mutableState11 = mutableState2;
                        mutableIntState2 = mutableIntState;
                        context2 = context;
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    final ManagedActivityResultLauncher managedActivityResultLauncherRememberLauncherForActivityResult5 = ActivityResultRegistryKt.rememberLauncherForActivityResult(openDocument4, (Function1) objRememberedValue9, composerStartRestartGroup, 0);
                    openDocument = new ActivityResultContracts.OpenDocument();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 663376942, r8);
                    boolean zChangedInstance5 = composerStartRestartGroup.changedInstance(coroutineScope2) | composerStartRestartGroup.changedInstance(context2);
                    if (i6 == 2048) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    boolean z17 = zChangedInstance5 | z9;
                    if (i7 == 4) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    z11 = z17 | z10;
                    objRememberedValue10 = composerStartRestartGroup.rememberedValue();
                    if (z11) {
                        openDocument2 = openDocument;
                        Function1 function10 = new Function1() { // from class: com.example.xie.workbench.writing.TextImportActionsKt$$ExternalSyntheticLambda18
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return TextImportActionsKt.TextImportActions$lambda$25$lambda$24(coroutineScope2, mutableState8, context2, mutableState10, onImported, onMode, mutableState11, mutableState9, mutableIntState2, mutableState7, mutableState4, (Uri) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(function10);
                        objRememberedValue10 = function10;
                    } else {
                        openDocument2 = openDocument;
                        Function1 function11 = new Function1() { // from class: com.example.xie.workbench.writing.TextImportActionsKt$$ExternalSyntheticLambda18
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return TextImportActionsKt.TextImportActions$lambda$25$lambda$24(coroutineScope2, mutableState8, context2, mutableState10, onImported, onMode, mutableState11, mutableState9, mutableIntState2, mutableState7, mutableState4, (Uri) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(function11);
                        objRememberedValue10 = function11;
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    final ManagedActivityResultLauncher managedActivityResultLauncherRememberLauncherForActivityResult6 = ActivityResultRegistryKt.rememberLauncherForActivityResult(openDocument2, (Function1) objRememberedValue10, composerStartRestartGroup, 0);
                    composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(1840286019, true, new Function2() { // from class: com.example.xie.workbench.writing.TextImportActionsKt$$ExternalSyntheticLambda19
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return TextImportActionsKt.TextImportActions$lambda$28(managedActivityResultLauncherRememberLauncherForActivityResult5, mutableState4, mutableState11, mutableState10, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54);
                    composableLambdaRememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(-1913993803, true, new Function2() { // from class: com.example.xie.workbench.writing.TextImportActionsKt$$ExternalSyntheticLambda20
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return TextImportActionsKt.TextImportActions$lambda$31(managedActivityResultLauncherRememberLauncherForActivityResult6, mutableState4, mutableState11, mutableState10, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54);
                    composableLambdaRememberComposableLambda3 = ComposableLambdaKt.rememberComposableLambda(-1237030923, true, new Function2() { // from class: com.example.xie.workbench.writing.TextImportActionsKt$$ExternalSyntheticLambda21
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return TextImportActionsKt.TextImportActions$lambda$38(managedActivityResultLauncherRememberLauncherForActivityResult5, mutableState4, mutableState11, mutableState10, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54);
                    if (function3 != null) {
                        composerStartRestartGroup.startReplaceGroup(663429754);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "77@5158L368");
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        Modifier.Companion companion3 = Modifier.INSTANCE;
                        MeasurePolicy measurePolicyColumnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                        CompositionLocalMap currentCompositionLocalMap7 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier7 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion3);
                        constructor = ComposeUiNode.INSTANCE.getConstructor();
                        MutableState mutableState114 = mutableState11;
                        MutableState mutableState115 = mutableState8;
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
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1418237551, "C78@5220L21,78@5175L247,83@5476L21,83@5431L89:TextImportActions.kt#ccbhr6");
                        Modifier modifierHorizontalScroll$default5 = ScrollKt.horizontalScroll$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1), false, null, false, 14, null);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicyRowMeasurePolicy5 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composerStartRestartGroup, 0);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode8 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                        CompositionLocalMap currentCompositionLocalMap8 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier8 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierHorizontalScroll$default5);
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
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 384112212, "C79@5258L99,80@5370L16,81@5399L13:TextImportActions.kt#ccbhr6");
                        if (z5) {
                            z12 = false;
                        } else {
                            z12 = false;
                        }
                        Function0<Unit> function12 = function3;
                        ButtonKt.TextButton(function12, TestTagKt.testTag(Modifier.INSTANCE, "clear_text"), z12, null, null, null, null, null, null, ComposableSingletons$TextImportActionsKt.INSTANCE.getLambda$1959301272$app(), composerStartRestartGroup, ((i8 >> 6) & 14) | 805306416, 504);
                        function4 = function12;
                        composableLambdaRememberComposableLambda.invoke(composerStartRestartGroup, 6);
                        composableLambdaRememberComposableLambda2.invoke(composerStartRestartGroup, 6);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        Modifier modifierHorizontalScroll$default6 = ScrollKt.horizontalScroll$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1), false, null, false, 14, null);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicyRowMeasurePolicy6 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composerStartRestartGroup, 0);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode9 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                        CompositionLocalMap currentCompositionLocalMap9 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier9 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierHorizontalScroll$default6);
                        constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(constructor3);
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
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2045993941, "C83@5502L16:TextImportActions.kt#ccbhr6");
                        composableLambdaRememberComposableLambda3.invoke(composerStartRestartGroup, 6);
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
                        composerStartRestartGroup.endReplaceGroup();
                        mutableState12 = mutableState115;
                        str = "CC(remember):TextImportActions.kt#9igjgp";
                        composer2 = composerStartRestartGroup;
                        mutableState14 = mutableState114;
                        mutableState13 = mutableState4;
                    } else {
                        function4 = function3;
                        composerStartRestartGroup.startReplaceGroup(663441441);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "84@5540L79,84@5532L87");
                        ComposableLambda composableLambdaRememberComposableLambda6 = ComposableLambdaKt.rememberComposableLambda(274297505, true, new Function3() { // from class: com.example.xie.workbench.writing.TextImportActionsKt$$ExternalSyntheticLambda22
                            @Override // kotlin.jvm.functions.Function3
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return TextImportActionsKt.TextImportActions$lambda$42(composableLambdaRememberComposableLambda, composableLambdaRememberComposableLambda3, composableLambdaRememberComposableLambda2, (FlowRowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                            }
                        }, composerStartRestartGroup, 54);
                        mutableState12 = mutableState8;
                        str = "CC(remember):TextImportActions.kt#9igjgp";
                        composer2 = composerStartRestartGroup;
                        mutableState13 = mutableState4;
                        mutableState14 = mutableState11;
                        FlowLayoutKt.FlowRow(null, null, null, null, 0, 0, composableLambdaRememberComposableLambda6, composer2, 1572864, 63);
                        composer2.endReplaceGroup();
                    }
                    if (TextImportActions$lambda$10(mutableState13) != null) {
                        composer2.startReplaceGroup(663444755);
                        ComposerKt.sourceInformation(composer2, "89@5648L15,89@5637L41");
                        ComposerKt.sourceInformationMarkerStart(composer2, 663445081, str);
                        objRememberedValue12 = composer2.rememberedValue();
                        if (objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue12 = new Function0() { // from class: com.example.xie.workbench.writing.TextImportActionsKt$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return TextImportActionsKt.TextImportActions$lambda$44$lambda$43(mutableState13);
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue12);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        Composer composer9 = composer2;
                        mutableState15 = mutableState9;
                        ButtonKt.TextButton((Function0) objRememberedValue12, null, false, null, null, null, null, null, null, ComposableSingletons$TextImportActionsKt.INSTANCE.getLambda$355501915$app(), composer9, 805306374, Videoio.CAP_PROP_XI_DEBOUNCE_POL);
                        composerStartRestartGroup = composer9;
                    } else {
                        composerStartRestartGroup = composer2;
                        mutableState15 = mutableState9;
                        composerStartRestartGroup.startReplaceGroup(-913643240);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    strTextImportActions$lambda$7 = TextImportActions$lambda$7(mutableState12);
                    if (strTextImportActions$lambda$7 == null) {
                        composerStartRestartGroup.startReplaceGroup(-907993615);
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        composerStartRestartGroup.startReplaceGroup(-907993614);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "*90@5723L10,90@5695L97");
                        Composer composer10 = composerStartRestartGroup;
                        LocalizedUiKt.m8673UiTextIbK3jfQ(strTextImportActions$lambda$7, TestTagKt.testTag(Modifier.INSTANCE, "grid_import_status"), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, MaterialTheme.$stable).getBodySmall(), false, composer10, 48, 0, 196604);
                        composerStartRestartGroup = composer10;
                        Unit unit9 = Unit.INSTANCE;
                        composerStartRestartGroup.endReplaceGroup();
                        Unit unit10 = Unit.INSTANCE;
                    }
                    textImportResultTextImportActions$lambda$13 = TextImportActions$lambda$13(mutableState15);
                    if (textImportResultTextImportActions$lambda$13 == null) {
                        composerStartRestartGroup.startReplaceGroup(-907848132);
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        composerStartRestartGroup.startReplaceGroup(-907848131);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "*92@5857L28,98@6480L352,102@6860L54,92@5892L58,93@5969L496,92@5828L1087");
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -37026321, str);
                        objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue11 = new Function0() { // from class: com.example.xie.workbench.writing.TextImportActionsKt$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return TextImportActionsKt.TextImportActions$lambda$61$lambda$47$lambda$46(mutableState15, mutableState12);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        final MutableState mutableState116 = mutableState14;
                        final MutableState mutableState117 = mutableState10;
                        final MutableState mutableState24 = mutableState12;
                        final MutableIntState mutableIntState5 = mutableIntState2;
                        final MutableState mutableState25 = mutableState7;
                        Composer composer11 = composerStartRestartGroup;
                        AndroidAlertDialog_androidKt.m2334AlertDialogOix01E0((Function0) objRememberedValue11, ComposableLambdaKt.rememberComposableLambda(-1724517045, true, new Function2() { // from class: com.example.xie.workbench.writing.TextImportActionsKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return TextImportActionsKt.TextImportActions$lambda$61$lambda$51(textImportResultTextImportActions$lambda$13, onImported, onMode, mutableIntState5, mutableState25, mutableState116, mutableState117, mutableState15, mutableState24, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composerStartRestartGroup, 54), null, ComposableLambdaKt.rememberComposableLambda(-1993682423, true, new Function2() { // from class: com.example.xie.workbench.writing.TextImportActionsKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return TextImportActionsKt.TextImportActions$lambda$61$lambda$54(mutableState15, mutableState24, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composerStartRestartGroup, 54), null, ComposableLambdaKt.rememberComposableLambda(2032119495, true, new Function2() { // from class: com.example.xie.workbench.writing.TextImportActionsKt$$ExternalSyntheticLambda15
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return TextImportActionsKt.TextImportActions$lambda$61$lambda$55(textImportResultTextImportActions$lambda$13, mutableIntState5, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(1897536806, true, new Function2() { // from class: com.example.xie.workbench.writing.TextImportActionsKt$$ExternalSyntheticLambda16
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return TextImportActionsKt.TextImportActions$lambda$61$lambda$60(textImportResultTextImportActions$lambda$13, mutableIntState5, mutableState25, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composerStartRestartGroup, 54), null, 0L, 0L, 0L, 0L, 0.0f, null, composer11, 1772598, 0, 16276);
                        composerStartRestartGroup = composer11;
                        Unit unit11 = Unit.INSTANCE;
                        composerStartRestartGroup.endReplaceGroup();
                        Unit unit12 = Unit.INSTANCE;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    z4 = z5;
                    function2 = function4;
                } else {
                    i8 = i3;
                }
                mutableState7 = mutableState6;
                mutableState8 = mutableState3;
                mutableState9 = mutableState5;
                coroutineScope2 = coroutineScope;
                mutableState10 = mutableState;
                mutableState11 = mutableState2;
                mutableIntState2 = mutableIntState;
                context2 = context;
                objRememberedValue9 = new Function1() { // from class: com.example.xie.workbench.writing.TextImportActionsKt$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return TextImportActionsKt.TextImportActions$lambda$23$lambda$22(coroutineScope2, mutableState8, context2, mutableState10, onImported, onMode, mutableState11, mutableState9, mutableIntState2, mutableState7, mutableState4, (Uri) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                final ManagedActivityResultLauncher managedActivityResultLauncherRememberLauncherForActivityResult7 = ActivityResultRegistryKt.rememberLauncherForActivityResult(openDocument4, (Function1) objRememberedValue9, composerStartRestartGroup, 0);
                openDocument = new ActivityResultContracts.OpenDocument();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 663376942, r8);
                boolean zChangedInstance6 = composerStartRestartGroup.changedInstance(coroutineScope2) | composerStartRestartGroup.changedInstance(context2);
                if (i6 == 2048) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                boolean z18 = zChangedInstance6 | z9;
                if (i7 == 4) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                z11 = z18 | z10;
                objRememberedValue10 = composerStartRestartGroup.rememberedValue();
                if (z11) {
                    openDocument2 = openDocument;
                    Function1 function13 = new Function1() { // from class: com.example.xie.workbench.writing.TextImportActionsKt$$ExternalSyntheticLambda18
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return TextImportActionsKt.TextImportActions$lambda$25$lambda$24(coroutineScope2, mutableState8, context2, mutableState10, onImported, onMode, mutableState11, mutableState9, mutableIntState2, mutableState7, mutableState4, (Uri) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(function13);
                    objRememberedValue10 = function13;
                } else {
                    openDocument2 = openDocument;
                    Function1 function14 = new Function1() { // from class: com.example.xie.workbench.writing.TextImportActionsKt$$ExternalSyntheticLambda18
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return TextImportActionsKt.TextImportActions$lambda$25$lambda$24(coroutineScope2, mutableState8, context2, mutableState10, onImported, onMode, mutableState11, mutableState9, mutableIntState2, mutableState7, mutableState4, (Uri) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(function14);
                    objRememberedValue10 = function14;
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                final ManagedActivityResultLauncher managedActivityResultLauncherRememberLauncherForActivityResult8 = ActivityResultRegistryKt.rememberLauncherForActivityResult(openDocument2, (Function1) objRememberedValue10, composerStartRestartGroup, 0);
                composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(1840286019, true, new Function2() { // from class: com.example.xie.workbench.writing.TextImportActionsKt$$ExternalSyntheticLambda19
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return TextImportActionsKt.TextImportActions$lambda$28(managedActivityResultLauncherRememberLauncherForActivityResult7, mutableState4, mutableState11, mutableState10, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54);
                composableLambdaRememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(-1913993803, true, new Function2() { // from class: com.example.xie.workbench.writing.TextImportActionsKt$$ExternalSyntheticLambda20
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return TextImportActionsKt.TextImportActions$lambda$31(managedActivityResultLauncherRememberLauncherForActivityResult8, mutableState4, mutableState11, mutableState10, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54);
                composableLambdaRememberComposableLambda3 = ComposableLambdaKt.rememberComposableLambda(-1237030923, true, new Function2() { // from class: com.example.xie.workbench.writing.TextImportActionsKt$$ExternalSyntheticLambda21
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return TextImportActionsKt.TextImportActions$lambda$38(managedActivityResultLauncherRememberLauncherForActivityResult7, mutableState4, mutableState11, mutableState10, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54);
                if (function3 != null) {
                    composerStartRestartGroup.startReplaceGroup(663429754);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "77@5158L368");
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    Modifier.Companion companion4 = Modifier.INSTANCE;
                    MeasurePolicy measurePolicyColumnMeasurePolicy4 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode10 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap10 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier10 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion4);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    MutableState mutableState118 = mutableState11;
                    MutableState mutableState119 = mutableState8;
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
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1418237551, "C78@5220L21,78@5175L247,83@5476L21,83@5431L89:TextImportActions.kt#ccbhr6");
                    Modifier modifierHorizontalScroll$default7 = ScrollKt.horizontalScroll$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1), false, null, false, 14, null);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy7 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composerStartRestartGroup, 0);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode11 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap11 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier11 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierHorizontalScroll$default7);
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
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 384112212, "C79@5258L99,80@5370L16,81@5399L13:TextImportActions.kt#ccbhr6");
                    if (z5) {
                        z12 = false;
                    } else {
                        z12 = false;
                    }
                    Function0<Unit> function15 = function3;
                    ButtonKt.TextButton(function15, TestTagKt.testTag(Modifier.INSTANCE, "clear_text"), z12, null, null, null, null, null, null, ComposableSingletons$TextImportActionsKt.INSTANCE.getLambda$1959301272$app(), composerStartRestartGroup, ((i8 >> 6) & 14) | 805306416, 504);
                    function4 = function15;
                    composableLambdaRememberComposableLambda.invoke(composerStartRestartGroup, 6);
                    composableLambdaRememberComposableLambda2.invoke(composerStartRestartGroup, 6);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    Modifier modifierHorizontalScroll$default8 = ScrollKt.horizontalScroll$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1), false, null, false, 14, null);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy8 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composerStartRestartGroup, 0);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode12 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap12 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier12 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierHorizontalScroll$default8);
                    constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor3);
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
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2045993941, "C83@5502L16:TextImportActions.kt#ccbhr6");
                    composableLambdaRememberComposableLambda3.invoke(composerStartRestartGroup, 6);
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
                    composerStartRestartGroup.endReplaceGroup();
                    mutableState12 = mutableState119;
                    str = "CC(remember):TextImportActions.kt#9igjgp";
                    composer2 = composerStartRestartGroup;
                    mutableState14 = mutableState118;
                    mutableState13 = mutableState4;
                } else {
                    function4 = function3;
                    composerStartRestartGroup.startReplaceGroup(663441441);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "84@5540L79,84@5532L87");
                    ComposableLambda composableLambdaRememberComposableLambda7 = ComposableLambdaKt.rememberComposableLambda(274297505, true, new Function3() { // from class: com.example.xie.workbench.writing.TextImportActionsKt$$ExternalSyntheticLambda22
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return TextImportActionsKt.TextImportActions$lambda$42(composableLambdaRememberComposableLambda, composableLambdaRememberComposableLambda3, composableLambdaRememberComposableLambda2, (FlowRowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, composerStartRestartGroup, 54);
                    mutableState12 = mutableState8;
                    str = "CC(remember):TextImportActions.kt#9igjgp";
                    composer2 = composerStartRestartGroup;
                    mutableState13 = mutableState4;
                    mutableState14 = mutableState11;
                    FlowLayoutKt.FlowRow(null, null, null, null, 0, 0, composableLambdaRememberComposableLambda7, composer2, 1572864, 63);
                    composer2.endReplaceGroup();
                }
                if (TextImportActions$lambda$10(mutableState13) != null) {
                    composer2.startReplaceGroup(663444755);
                    ComposerKt.sourceInformation(composer2, "89@5648L15,89@5637L41");
                    ComposerKt.sourceInformationMarkerStart(composer2, 663445081, str);
                    objRememberedValue12 = composer2.rememberedValue();
                    if (objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue12 = new Function0() { // from class: com.example.xie.workbench.writing.TextImportActionsKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return TextImportActionsKt.TextImportActions$lambda$44$lambda$43(mutableState13);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue12);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    Composer composer12 = composer2;
                    mutableState15 = mutableState9;
                    ButtonKt.TextButton((Function0) objRememberedValue12, null, false, null, null, null, null, null, null, ComposableSingletons$TextImportActionsKt.INSTANCE.getLambda$355501915$app(), composer12, 805306374, Videoio.CAP_PROP_XI_DEBOUNCE_POL);
                    composerStartRestartGroup = composer12;
                } else {
                    composerStartRestartGroup = composer2;
                    mutableState15 = mutableState9;
                    composerStartRestartGroup.startReplaceGroup(-913643240);
                }
                composerStartRestartGroup.endReplaceGroup();
                strTextImportActions$lambda$7 = TextImportActions$lambda$7(mutableState12);
                if (strTextImportActions$lambda$7 == null) {
                    composerStartRestartGroup.startReplaceGroup(-907993615);
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(-907993614);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "*90@5723L10,90@5695L97");
                    Composer composer13 = composerStartRestartGroup;
                    LocalizedUiKt.m8673UiTextIbK3jfQ(strTextImportActions$lambda$7, TestTagKt.testTag(Modifier.INSTANCE, "grid_import_status"), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, MaterialTheme.$stable).getBodySmall(), false, composer13, 48, 0, 196604);
                    composerStartRestartGroup = composer13;
                    Unit unit13 = Unit.INSTANCE;
                    composerStartRestartGroup.endReplaceGroup();
                    Unit unit14 = Unit.INSTANCE;
                }
                textImportResultTextImportActions$lambda$13 = TextImportActions$lambda$13(mutableState15);
                if (textImportResultTextImportActions$lambda$13 == null) {
                    composerStartRestartGroup.startReplaceGroup(-907848132);
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(-907848131);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "*92@5857L28,98@6480L352,102@6860L54,92@5892L58,93@5969L496,92@5828L1087");
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -37026321, str);
                    objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue11 = new Function0() { // from class: com.example.xie.workbench.writing.TextImportActionsKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return TextImportActionsKt.TextImportActions$lambda$61$lambda$47$lambda$46(mutableState15, mutableState12);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    final MutableState mutableState1110 = mutableState14;
                    final MutableState mutableState1111 = mutableState10;
                    final MutableState mutableState26 = mutableState12;
                    final MutableIntState mutableIntState6 = mutableIntState2;
                    final MutableState mutableState27 = mutableState7;
                    Composer composer14 = composerStartRestartGroup;
                    AndroidAlertDialog_androidKt.m2334AlertDialogOix01E0((Function0) objRememberedValue11, ComposableLambdaKt.rememberComposableLambda(-1724517045, true, new Function2() { // from class: com.example.xie.workbench.writing.TextImportActionsKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return TextImportActionsKt.TextImportActions$lambda$61$lambda$51(textImportResultTextImportActions$lambda$13, onImported, onMode, mutableIntState6, mutableState27, mutableState1110, mutableState1111, mutableState15, mutableState26, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), null, ComposableLambdaKt.rememberComposableLambda(-1993682423, true, new Function2() { // from class: com.example.xie.workbench.writing.TextImportActionsKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return TextImportActionsKt.TextImportActions$lambda$61$lambda$54(mutableState15, mutableState26, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), null, ComposableLambdaKt.rememberComposableLambda(2032119495, true, new Function2() { // from class: com.example.xie.workbench.writing.TextImportActionsKt$$ExternalSyntheticLambda15
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return TextImportActionsKt.TextImportActions$lambda$61$lambda$55(textImportResultTextImportActions$lambda$13, mutableIntState6, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(1897536806, true, new Function2() { // from class: com.example.xie.workbench.writing.TextImportActionsKt$$ExternalSyntheticLambda16
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return TextImportActionsKt.TextImportActions$lambda$61$lambda$60(textImportResultTextImportActions$lambda$13, mutableIntState6, mutableState27, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), null, 0L, 0L, 0L, 0L, 0.0f, null, composer14, 1772598, 0, 16276);
                    composerStartRestartGroup = composer14;
                    Unit unit15 = Unit.INSTANCE;
                    composerStartRestartGroup.endReplaceGroup();
                    Unit unit16 = Unit.INSTANCE;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z4 = z5;
                function2 = function4;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                z4 = z2;
                function2 = function1;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.writing.TextImportActionsKt$$ExternalSyntheticLambda17
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return TextImportActionsKt.TextImportActions$lambda$62(onMode, z4, function2, onImported, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        z2 = z;
        i4 = i2 & 4;
        if (i4 != 0) {
            if ((i & KyberEngine.KyberPolyBytes) == 0) {
                function1 = function0;
                if (composerStartRestartGroup.changedInstance(function1)) {
                    i5 = 256;
                } else {
                    i5 = 128;
                }
                i3 |= i5;
            }
            if ((i & 3072) == 0) {
                if (composerStartRestartGroup.changedInstance(onImported)) {
                    i9 = 2048;
                } else {
                    i9 = 1024;
                }
                i3 |= i9;
            }
            if ((i3 & 1171) != 1170) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (composerStartRestartGroup.shouldExecute(z3, i3 & 1)) {
                if (i10 != 0) {
                    z5 = false;
                } else {
                    z5 = z2;
                }
                if (i4 != 0) {
                    function3 = null;
                } else {
                    function3 = function1;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1644000694, i3, -1, "com.example.xie.workbench.writing.TextImportActions (TextImportActions.kt:28)");
                }
                ProvidableCompositionLocal<Context> localContext3 = AndroidCompositionLocals_androidKt.getLocalContext();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume3 = composerStartRestartGroup.consume(localContext3);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                context = (Context) objConsume3;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)600@27430L68:Effects.kt#9igjgp");
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                coroutineScope = (CoroutineScope) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 663305500, "CC(remember):TextImportActions.kt#9igjgp");
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                mutableState = (MutableState) objRememberedValue2;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 663307785, "CC(remember):TextImportActions.kt#9igjgp");
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                mutableState2 = (MutableState) objRememberedValue3;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 663309393, "CC(remember):TextImportActions.kt#9igjgp");
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                mutableState3 = (MutableState) objRememberedValue4;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 663311150, "CC(remember):TextImportActions.kt#9igjgp");
                objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                }
                mutableState4 = (MutableState) objRememberedValue5;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 663312923, "CC(remember):TextImportActions.kt#9igjgp");
                objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                }
                mutableState5 = (MutableState) objRememberedValue6;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 663315240, "CC(remember):TextImportActions.kt#9igjgp");
                objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue7 = SnapshotIntStateKt.mutableIntStateOf(0);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                }
                mutableIntState = (MutableIntState) objRememberedValue7;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 663316989, "CC(remember):TextImportActions.kt#9igjgp");
                objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue8 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                }
                mutableState6 = (MutableState) objRememberedValue8;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ActivityResultContracts.OpenDocument openDocument5 = new ActivityResultContracts.OpenDocument();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 663372943, "CC(remember):TextImportActions.kt#9igjgp");
                boolean zChangedInstance7 = composerStartRestartGroup.changedInstance(coroutineScope) | composerStartRestartGroup.changedInstance(context);
                i6 = i3 & 7168;
                if (i6 == 2048) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                boolean z19 = z6 | zChangedInstance7;
                i7 = i3 & 14;
                if (i7 == 4) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                z8 = z19 | z7;
                objRememberedValue9 = composerStartRestartGroup.rememberedValue();
                if (z8) {
                    i8 = i3;
                    if (objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                        mutableState7 = mutableState6;
                        mutableState8 = mutableState3;
                        mutableState9 = mutableState5;
                        coroutineScope2 = coroutineScope;
                        mutableState10 = mutableState;
                        mutableState11 = mutableState2;
                        mutableIntState2 = mutableIntState;
                        context2 = context;
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    final ManagedActivityResultLauncher managedActivityResultLauncherRememberLauncherForActivityResult9 = ActivityResultRegistryKt.rememberLauncherForActivityResult(openDocument5, (Function1) objRememberedValue9, composerStartRestartGroup, 0);
                    openDocument = new ActivityResultContracts.OpenDocument();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 663376942, r8);
                    boolean zChangedInstance8 = composerStartRestartGroup.changedInstance(coroutineScope2) | composerStartRestartGroup.changedInstance(context2);
                    if (i6 == 2048) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    boolean z110 = zChangedInstance8 | z9;
                    if (i7 == 4) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    z11 = z110 | z10;
                    objRememberedValue10 = composerStartRestartGroup.rememberedValue();
                    if (z11) {
                        openDocument2 = openDocument;
                        Function1 function16 = new Function1() { // from class: com.example.xie.workbench.writing.TextImportActionsKt$$ExternalSyntheticLambda18
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return TextImportActionsKt.TextImportActions$lambda$25$lambda$24(coroutineScope2, mutableState8, context2, mutableState10, onImported, onMode, mutableState11, mutableState9, mutableIntState2, mutableState7, mutableState4, (Uri) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(function16);
                        objRememberedValue10 = function16;
                    } else {
                        openDocument2 = openDocument;
                        Function1 function17 = new Function1() { // from class: com.example.xie.workbench.writing.TextImportActionsKt$$ExternalSyntheticLambda18
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return TextImportActionsKt.TextImportActions$lambda$25$lambda$24(coroutineScope2, mutableState8, context2, mutableState10, onImported, onMode, mutableState11, mutableState9, mutableIntState2, mutableState7, mutableState4, (Uri) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(function17);
                        objRememberedValue10 = function17;
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    final ManagedActivityResultLauncher managedActivityResultLauncherRememberLauncherForActivityResult10 = ActivityResultRegistryKt.rememberLauncherForActivityResult(openDocument2, (Function1) objRememberedValue10, composerStartRestartGroup, 0);
                    composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(1840286019, true, new Function2() { // from class: com.example.xie.workbench.writing.TextImportActionsKt$$ExternalSyntheticLambda19
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return TextImportActionsKt.TextImportActions$lambda$28(managedActivityResultLauncherRememberLauncherForActivityResult9, mutableState4, mutableState11, mutableState10, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54);
                    composableLambdaRememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(-1913993803, true, new Function2() { // from class: com.example.xie.workbench.writing.TextImportActionsKt$$ExternalSyntheticLambda20
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return TextImportActionsKt.TextImportActions$lambda$31(managedActivityResultLauncherRememberLauncherForActivityResult10, mutableState4, mutableState11, mutableState10, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54);
                    composableLambdaRememberComposableLambda3 = ComposableLambdaKt.rememberComposableLambda(-1237030923, true, new Function2() { // from class: com.example.xie.workbench.writing.TextImportActionsKt$$ExternalSyntheticLambda21
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return TextImportActionsKt.TextImportActions$lambda$38(managedActivityResultLauncherRememberLauncherForActivityResult9, mutableState4, mutableState11, mutableState10, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54);
                    if (function3 != null) {
                        composerStartRestartGroup.startReplaceGroup(663429754);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "77@5158L368");
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        Modifier.Companion companion5 = Modifier.INSTANCE;
                        MeasurePolicy measurePolicyColumnMeasurePolicy5 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode13 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                        CompositionLocalMap currentCompositionLocalMap13 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier13 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion5);
                        constructor = ComposeUiNode.INSTANCE.getConstructor();
                        MutableState mutableState1112 = mutableState11;
                        MutableState mutableState1113 = mutableState8;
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
                        Composer composerM4636constructorimpl13 = Updater.m4636constructorimpl(composerStartRestartGroup);
                        Updater.m4644setimpl(composerM4636constructorimpl13, measurePolicyColumnMeasurePolicy5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4644setimpl(composerM4636constructorimpl13, currentCompositionLocalMap13, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m4640initimpl(composerM4636constructorimpl13, Integer.valueOf(iHashCode13), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m4642reconcileimpl(composerM4636constructorimpl13, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m4644setimpl(composerM4636constructorimpl13, modifierMaterializeModifier13, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance5 = ColumnScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1418237551, "C78@5220L21,78@5175L247,83@5476L21,83@5431L89:TextImportActions.kt#ccbhr6");
                        Modifier modifierHorizontalScroll$default9 = ScrollKt.horizontalScroll$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1), false, null, false, 14, null);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicyRowMeasurePolicy9 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composerStartRestartGroup, 0);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode14 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                        CompositionLocalMap currentCompositionLocalMap14 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier14 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierHorizontalScroll$default9);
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
                        Composer composerM4636constructorimpl14 = Updater.m4636constructorimpl(composerStartRestartGroup);
                        Updater.m4644setimpl(composerM4636constructorimpl14, measurePolicyRowMeasurePolicy9, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4644setimpl(composerM4636constructorimpl14, currentCompositionLocalMap14, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m4640initimpl(composerM4636constructorimpl14, Integer.valueOf(iHashCode14), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m4642reconcileimpl(composerM4636constructorimpl14, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m4644setimpl(composerM4636constructorimpl14, modifierMaterializeModifier14, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        RowScopeInstance rowScopeInstance9 = RowScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 384112212, "C79@5258L99,80@5370L16,81@5399L13:TextImportActions.kt#ccbhr6");
                        if (z5) {
                            z12 = false;
                        } else {
                            z12 = false;
                        }
                        Function0<Unit> function18 = function3;
                        ButtonKt.TextButton(function18, TestTagKt.testTag(Modifier.INSTANCE, "clear_text"), z12, null, null, null, null, null, null, ComposableSingletons$TextImportActionsKt.INSTANCE.getLambda$1959301272$app(), composerStartRestartGroup, ((i8 >> 6) & 14) | 805306416, 504);
                        function4 = function18;
                        composableLambdaRememberComposableLambda.invoke(composerStartRestartGroup, 6);
                        composableLambdaRememberComposableLambda2.invoke(composerStartRestartGroup, 6);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        Modifier modifierHorizontalScroll$default10 = ScrollKt.horizontalScroll$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1), false, null, false, 14, null);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicyRowMeasurePolicy10 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composerStartRestartGroup, 0);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode15 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                        CompositionLocalMap currentCompositionLocalMap15 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier15 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierHorizontalScroll$default10);
                        constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(constructor3);
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        Composer composerM4636constructorimpl15 = Updater.m4636constructorimpl(composerStartRestartGroup);
                        Updater.m4644setimpl(composerM4636constructorimpl15, measurePolicyRowMeasurePolicy10, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4644setimpl(composerM4636constructorimpl15, currentCompositionLocalMap15, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m4640initimpl(composerM4636constructorimpl15, Integer.valueOf(iHashCode15), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m4642reconcileimpl(composerM4636constructorimpl15, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m4644setimpl(composerM4636constructorimpl15, modifierMaterializeModifier15, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        RowScopeInstance rowScopeInstance10 = RowScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2045993941, "C83@5502L16:TextImportActions.kt#ccbhr6");
                        composableLambdaRememberComposableLambda3.invoke(composerStartRestartGroup, 6);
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
                        composerStartRestartGroup.endReplaceGroup();
                        mutableState12 = mutableState1113;
                        str = "CC(remember):TextImportActions.kt#9igjgp";
                        composer2 = composerStartRestartGroup;
                        mutableState14 = mutableState1112;
                        mutableState13 = mutableState4;
                    } else {
                        function4 = function3;
                        composerStartRestartGroup.startReplaceGroup(663441441);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "84@5540L79,84@5532L87");
                        ComposableLambda composableLambdaRememberComposableLambda8 = ComposableLambdaKt.rememberComposableLambda(274297505, true, new Function3() { // from class: com.example.xie.workbench.writing.TextImportActionsKt$$ExternalSyntheticLambda22
                            @Override // kotlin.jvm.functions.Function3
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return TextImportActionsKt.TextImportActions$lambda$42(composableLambdaRememberComposableLambda, composableLambdaRememberComposableLambda3, composableLambdaRememberComposableLambda2, (FlowRowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                            }
                        }, composerStartRestartGroup, 54);
                        mutableState12 = mutableState8;
                        str = "CC(remember):TextImportActions.kt#9igjgp";
                        composer2 = composerStartRestartGroup;
                        mutableState13 = mutableState4;
                        mutableState14 = mutableState11;
                        FlowLayoutKt.FlowRow(null, null, null, null, 0, 0, composableLambdaRememberComposableLambda8, composer2, 1572864, 63);
                        composer2.endReplaceGroup();
                    }
                    if (TextImportActions$lambda$10(mutableState13) != null) {
                        composer2.startReplaceGroup(663444755);
                        ComposerKt.sourceInformation(composer2, "89@5648L15,89@5637L41");
                        ComposerKt.sourceInformationMarkerStart(composer2, 663445081, str);
                        objRememberedValue12 = composer2.rememberedValue();
                        if (objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue12 = new Function0() { // from class: com.example.xie.workbench.writing.TextImportActionsKt$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return TextImportActionsKt.TextImportActions$lambda$44$lambda$43(mutableState13);
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue12);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        Composer composer15 = composer2;
                        mutableState15 = mutableState9;
                        ButtonKt.TextButton((Function0) objRememberedValue12, null, false, null, null, null, null, null, null, ComposableSingletons$TextImportActionsKt.INSTANCE.getLambda$355501915$app(), composer15, 805306374, Videoio.CAP_PROP_XI_DEBOUNCE_POL);
                        composerStartRestartGroup = composer15;
                    } else {
                        composerStartRestartGroup = composer2;
                        mutableState15 = mutableState9;
                        composerStartRestartGroup.startReplaceGroup(-913643240);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    strTextImportActions$lambda$7 = TextImportActions$lambda$7(mutableState12);
                    if (strTextImportActions$lambda$7 == null) {
                        composerStartRestartGroup.startReplaceGroup(-907993615);
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        composerStartRestartGroup.startReplaceGroup(-907993614);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "*90@5723L10,90@5695L97");
                        Composer composer16 = composerStartRestartGroup;
                        LocalizedUiKt.m8673UiTextIbK3jfQ(strTextImportActions$lambda$7, TestTagKt.testTag(Modifier.INSTANCE, "grid_import_status"), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, MaterialTheme.$stable).getBodySmall(), false, composer16, 48, 0, 196604);
                        composerStartRestartGroup = composer16;
                        Unit unit17 = Unit.INSTANCE;
                        composerStartRestartGroup.endReplaceGroup();
                        Unit unit18 = Unit.INSTANCE;
                    }
                    textImportResultTextImportActions$lambda$13 = TextImportActions$lambda$13(mutableState15);
                    if (textImportResultTextImportActions$lambda$13 == null) {
                        composerStartRestartGroup.startReplaceGroup(-907848132);
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        composerStartRestartGroup.startReplaceGroup(-907848131);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "*92@5857L28,98@6480L352,102@6860L54,92@5892L58,93@5969L496,92@5828L1087");
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -37026321, str);
                        objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue11 = new Function0() { // from class: com.example.xie.workbench.writing.TextImportActionsKt$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return TextImportActionsKt.TextImportActions$lambda$61$lambda$47$lambda$46(mutableState15, mutableState12);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        final MutableState mutableState1114 = mutableState14;
                        final MutableState mutableState1115 = mutableState10;
                        final MutableState mutableState28 = mutableState12;
                        final MutableIntState mutableIntState7 = mutableIntState2;
                        final MutableState mutableState29 = mutableState7;
                        Composer composer17 = composerStartRestartGroup;
                        AndroidAlertDialog_androidKt.m2334AlertDialogOix01E0((Function0) objRememberedValue11, ComposableLambdaKt.rememberComposableLambda(-1724517045, true, new Function2() { // from class: com.example.xie.workbench.writing.TextImportActionsKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return TextImportActionsKt.TextImportActions$lambda$61$lambda$51(textImportResultTextImportActions$lambda$13, onImported, onMode, mutableIntState7, mutableState29, mutableState1114, mutableState1115, mutableState15, mutableState28, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composerStartRestartGroup, 54), null, ComposableLambdaKt.rememberComposableLambda(-1993682423, true, new Function2() { // from class: com.example.xie.workbench.writing.TextImportActionsKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return TextImportActionsKt.TextImportActions$lambda$61$lambda$54(mutableState15, mutableState28, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composerStartRestartGroup, 54), null, ComposableLambdaKt.rememberComposableLambda(2032119495, true, new Function2() { // from class: com.example.xie.workbench.writing.TextImportActionsKt$$ExternalSyntheticLambda15
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return TextImportActionsKt.TextImportActions$lambda$61$lambda$55(textImportResultTextImportActions$lambda$13, mutableIntState7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(1897536806, true, new Function2() { // from class: com.example.xie.workbench.writing.TextImportActionsKt$$ExternalSyntheticLambda16
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return TextImportActionsKt.TextImportActions$lambda$61$lambda$60(textImportResultTextImportActions$lambda$13, mutableIntState7, mutableState29, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composerStartRestartGroup, 54), null, 0L, 0L, 0L, 0L, 0.0f, null, composer17, 1772598, 0, 16276);
                        composerStartRestartGroup = composer17;
                        Unit unit19 = Unit.INSTANCE;
                        composerStartRestartGroup.endReplaceGroup();
                        Unit unit110 = Unit.INSTANCE;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    z4 = z5;
                    function2 = function4;
                } else {
                    i8 = i3;
                }
                mutableState7 = mutableState6;
                mutableState8 = mutableState3;
                mutableState9 = mutableState5;
                coroutineScope2 = coroutineScope;
                mutableState10 = mutableState;
                mutableState11 = mutableState2;
                mutableIntState2 = mutableIntState;
                context2 = context;
                objRememberedValue9 = new Function1() { // from class: com.example.xie.workbench.writing.TextImportActionsKt$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return TextImportActionsKt.TextImportActions$lambda$23$lambda$22(coroutineScope2, mutableState8, context2, mutableState10, onImported, onMode, mutableState11, mutableState9, mutableIntState2, mutableState7, mutableState4, (Uri) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                final ManagedActivityResultLauncher managedActivityResultLauncherRememberLauncherForActivityResult11 = ActivityResultRegistryKt.rememberLauncherForActivityResult(openDocument5, (Function1) objRememberedValue9, composerStartRestartGroup, 0);
                openDocument = new ActivityResultContracts.OpenDocument();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 663376942, r8);
                boolean zChangedInstance9 = composerStartRestartGroup.changedInstance(coroutineScope2) | composerStartRestartGroup.changedInstance(context2);
                if (i6 == 2048) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                boolean z111 = zChangedInstance9 | z9;
                if (i7 == 4) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                z11 = z111 | z10;
                objRememberedValue10 = composerStartRestartGroup.rememberedValue();
                if (z11) {
                    openDocument2 = openDocument;
                    Function1 function19 = new Function1() { // from class: com.example.xie.workbench.writing.TextImportActionsKt$$ExternalSyntheticLambda18
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return TextImportActionsKt.TextImportActions$lambda$25$lambda$24(coroutineScope2, mutableState8, context2, mutableState10, onImported, onMode, mutableState11, mutableState9, mutableIntState2, mutableState7, mutableState4, (Uri) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(function19);
                    objRememberedValue10 = function19;
                } else {
                    openDocument2 = openDocument;
                    Function1 function110 = new Function1() { // from class: com.example.xie.workbench.writing.TextImportActionsKt$$ExternalSyntheticLambda18
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return TextImportActionsKt.TextImportActions$lambda$25$lambda$24(coroutineScope2, mutableState8, context2, mutableState10, onImported, onMode, mutableState11, mutableState9, mutableIntState2, mutableState7, mutableState4, (Uri) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(function110);
                    objRememberedValue10 = function110;
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                final ManagedActivityResultLauncher managedActivityResultLauncherRememberLauncherForActivityResult12 = ActivityResultRegistryKt.rememberLauncherForActivityResult(openDocument2, (Function1) objRememberedValue10, composerStartRestartGroup, 0);
                composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(1840286019, true, new Function2() { // from class: com.example.xie.workbench.writing.TextImportActionsKt$$ExternalSyntheticLambda19
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return TextImportActionsKt.TextImportActions$lambda$28(managedActivityResultLauncherRememberLauncherForActivityResult11, mutableState4, mutableState11, mutableState10, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54);
                composableLambdaRememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(-1913993803, true, new Function2() { // from class: com.example.xie.workbench.writing.TextImportActionsKt$$ExternalSyntheticLambda20
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return TextImportActionsKt.TextImportActions$lambda$31(managedActivityResultLauncherRememberLauncherForActivityResult12, mutableState4, mutableState11, mutableState10, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54);
                composableLambdaRememberComposableLambda3 = ComposableLambdaKt.rememberComposableLambda(-1237030923, true, new Function2() { // from class: com.example.xie.workbench.writing.TextImportActionsKt$$ExternalSyntheticLambda21
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return TextImportActionsKt.TextImportActions$lambda$38(managedActivityResultLauncherRememberLauncherForActivityResult11, mutableState4, mutableState11, mutableState10, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54);
                if (function3 != null) {
                    composerStartRestartGroup.startReplaceGroup(663429754);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "77@5158L368");
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    Modifier.Companion companion6 = Modifier.INSTANCE;
                    MeasurePolicy measurePolicyColumnMeasurePolicy6 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode16 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap16 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier16 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion6);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    MutableState mutableState1116 = mutableState11;
                    MutableState mutableState1117 = mutableState8;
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
                    Composer composerM4636constructorimpl16 = Updater.m4636constructorimpl(composerStartRestartGroup);
                    Updater.m4644setimpl(composerM4636constructorimpl16, measurePolicyColumnMeasurePolicy6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4644setimpl(composerM4636constructorimpl16, currentCompositionLocalMap16, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m4640initimpl(composerM4636constructorimpl16, Integer.valueOf(iHashCode16), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m4642reconcileimpl(composerM4636constructorimpl16, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m4644setimpl(composerM4636constructorimpl16, modifierMaterializeModifier16, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance6 = ColumnScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1418237551, "C78@5220L21,78@5175L247,83@5476L21,83@5431L89:TextImportActions.kt#ccbhr6");
                    Modifier modifierHorizontalScroll$default11 = ScrollKt.horizontalScroll$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1), false, null, false, 14, null);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy11 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composerStartRestartGroup, 0);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode17 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap17 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier17 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierHorizontalScroll$default11);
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
                    Composer composerM4636constructorimpl17 = Updater.m4636constructorimpl(composerStartRestartGroup);
                    Updater.m4644setimpl(composerM4636constructorimpl17, measurePolicyRowMeasurePolicy11, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4644setimpl(composerM4636constructorimpl17, currentCompositionLocalMap17, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m4640initimpl(composerM4636constructorimpl17, Integer.valueOf(iHashCode17), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m4642reconcileimpl(composerM4636constructorimpl17, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m4644setimpl(composerM4636constructorimpl17, modifierMaterializeModifier17, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance11 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 384112212, "C79@5258L99,80@5370L16,81@5399L13:TextImportActions.kt#ccbhr6");
                    if (z5) {
                        z12 = false;
                    } else {
                        z12 = false;
                    }
                    Function0<Unit> function111 = function3;
                    ButtonKt.TextButton(function111, TestTagKt.testTag(Modifier.INSTANCE, "clear_text"), z12, null, null, null, null, null, null, ComposableSingletons$TextImportActionsKt.INSTANCE.getLambda$1959301272$app(), composerStartRestartGroup, ((i8 >> 6) & 14) | 805306416, 504);
                    function4 = function111;
                    composableLambdaRememberComposableLambda.invoke(composerStartRestartGroup, 6);
                    composableLambdaRememberComposableLambda2.invoke(composerStartRestartGroup, 6);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    Modifier modifierHorizontalScroll$default12 = ScrollKt.horizontalScroll$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1), false, null, false, 14, null);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy12 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composerStartRestartGroup, 0);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode18 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap18 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier18 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierHorizontalScroll$default12);
                    constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor3);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    Composer composerM4636constructorimpl18 = Updater.m4636constructorimpl(composerStartRestartGroup);
                    Updater.m4644setimpl(composerM4636constructorimpl18, measurePolicyRowMeasurePolicy12, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4644setimpl(composerM4636constructorimpl18, currentCompositionLocalMap18, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m4640initimpl(composerM4636constructorimpl18, Integer.valueOf(iHashCode18), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m4642reconcileimpl(composerM4636constructorimpl18, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m4644setimpl(composerM4636constructorimpl18, modifierMaterializeModifier18, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance12 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2045993941, "C83@5502L16:TextImportActions.kt#ccbhr6");
                    composableLambdaRememberComposableLambda3.invoke(composerStartRestartGroup, 6);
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
                    composerStartRestartGroup.endReplaceGroup();
                    mutableState12 = mutableState1117;
                    str = "CC(remember):TextImportActions.kt#9igjgp";
                    composer2 = composerStartRestartGroup;
                    mutableState14 = mutableState1116;
                    mutableState13 = mutableState4;
                } else {
                    function4 = function3;
                    composerStartRestartGroup.startReplaceGroup(663441441);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "84@5540L79,84@5532L87");
                    ComposableLambda composableLambdaRememberComposableLambda9 = ComposableLambdaKt.rememberComposableLambda(274297505, true, new Function3() { // from class: com.example.xie.workbench.writing.TextImportActionsKt$$ExternalSyntheticLambda22
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return TextImportActionsKt.TextImportActions$lambda$42(composableLambdaRememberComposableLambda, composableLambdaRememberComposableLambda3, composableLambdaRememberComposableLambda2, (FlowRowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, composerStartRestartGroup, 54);
                    mutableState12 = mutableState8;
                    str = "CC(remember):TextImportActions.kt#9igjgp";
                    composer2 = composerStartRestartGroup;
                    mutableState13 = mutableState4;
                    mutableState14 = mutableState11;
                    FlowLayoutKt.FlowRow(null, null, null, null, 0, 0, composableLambdaRememberComposableLambda9, composer2, 1572864, 63);
                    composer2.endReplaceGroup();
                }
                if (TextImportActions$lambda$10(mutableState13) != null) {
                    composer2.startReplaceGroup(663444755);
                    ComposerKt.sourceInformation(composer2, "89@5648L15,89@5637L41");
                    ComposerKt.sourceInformationMarkerStart(composer2, 663445081, str);
                    objRememberedValue12 = composer2.rememberedValue();
                    if (objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue12 = new Function0() { // from class: com.example.xie.workbench.writing.TextImportActionsKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return TextImportActionsKt.TextImportActions$lambda$44$lambda$43(mutableState13);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue12);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    Composer composer18 = composer2;
                    mutableState15 = mutableState9;
                    ButtonKt.TextButton((Function0) objRememberedValue12, null, false, null, null, null, null, null, null, ComposableSingletons$TextImportActionsKt.INSTANCE.getLambda$355501915$app(), composer18, 805306374, Videoio.CAP_PROP_XI_DEBOUNCE_POL);
                    composerStartRestartGroup = composer18;
                } else {
                    composerStartRestartGroup = composer2;
                    mutableState15 = mutableState9;
                    composerStartRestartGroup.startReplaceGroup(-913643240);
                }
                composerStartRestartGroup.endReplaceGroup();
                strTextImportActions$lambda$7 = TextImportActions$lambda$7(mutableState12);
                if (strTextImportActions$lambda$7 == null) {
                    composerStartRestartGroup.startReplaceGroup(-907993615);
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(-907993614);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "*90@5723L10,90@5695L97");
                    Composer composer19 = composerStartRestartGroup;
                    LocalizedUiKt.m8673UiTextIbK3jfQ(strTextImportActions$lambda$7, TestTagKt.testTag(Modifier.INSTANCE, "grid_import_status"), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, MaterialTheme.$stable).getBodySmall(), false, composer19, 48, 0, 196604);
                    composerStartRestartGroup = composer19;
                    Unit unit111 = Unit.INSTANCE;
                    composerStartRestartGroup.endReplaceGroup();
                    Unit unit112 = Unit.INSTANCE;
                }
                textImportResultTextImportActions$lambda$13 = TextImportActions$lambda$13(mutableState15);
                if (textImportResultTextImportActions$lambda$13 == null) {
                    composerStartRestartGroup.startReplaceGroup(-907848132);
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(-907848131);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "*92@5857L28,98@6480L352,102@6860L54,92@5892L58,93@5969L496,92@5828L1087");
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -37026321, str);
                    objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue11 = new Function0() { // from class: com.example.xie.workbench.writing.TextImportActionsKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return TextImportActionsKt.TextImportActions$lambda$61$lambda$47$lambda$46(mutableState15, mutableState12);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    final MutableState mutableState1118 = mutableState14;
                    final MutableState mutableState1119 = mutableState10;
                    final MutableState mutableState210 = mutableState12;
                    final MutableIntState mutableIntState8 = mutableIntState2;
                    final MutableState mutableState211 = mutableState7;
                    Composer composer110 = composerStartRestartGroup;
                    AndroidAlertDialog_androidKt.m2334AlertDialogOix01E0((Function0) objRememberedValue11, ComposableLambdaKt.rememberComposableLambda(-1724517045, true, new Function2() { // from class: com.example.xie.workbench.writing.TextImportActionsKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return TextImportActionsKt.TextImportActions$lambda$61$lambda$51(textImportResultTextImportActions$lambda$13, onImported, onMode, mutableIntState8, mutableState211, mutableState1118, mutableState1119, mutableState15, mutableState210, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), null, ComposableLambdaKt.rememberComposableLambda(-1993682423, true, new Function2() { // from class: com.example.xie.workbench.writing.TextImportActionsKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return TextImportActionsKt.TextImportActions$lambda$61$lambda$54(mutableState15, mutableState210, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), null, ComposableLambdaKt.rememberComposableLambda(2032119495, true, new Function2() { // from class: com.example.xie.workbench.writing.TextImportActionsKt$$ExternalSyntheticLambda15
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return TextImportActionsKt.TextImportActions$lambda$61$lambda$55(textImportResultTextImportActions$lambda$13, mutableIntState8, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(1897536806, true, new Function2() { // from class: com.example.xie.workbench.writing.TextImportActionsKt$$ExternalSyntheticLambda16
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return TextImportActionsKt.TextImportActions$lambda$61$lambda$60(textImportResultTextImportActions$lambda$13, mutableIntState8, mutableState211, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), null, 0L, 0L, 0L, 0L, 0.0f, null, composer110, 1772598, 0, 16276);
                    composerStartRestartGroup = composer110;
                    Unit unit113 = Unit.INSTANCE;
                    composerStartRestartGroup.endReplaceGroup();
                    Unit unit114 = Unit.INSTANCE;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z4 = z5;
                function2 = function4;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                z4 = z2;
                function2 = function1;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.writing.TextImportActionsKt$$ExternalSyntheticLambda17
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return TextImportActionsKt.TextImportActions$lambda$62(onMode, z4, function2, onImported, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= KyberEngine.KyberPolyBytes;
        function1 = function0;
        if ((i & 3072) == 0) {
            if (composerStartRestartGroup.changedInstance(onImported)) {
                i9 = 2048;
            } else {
                i9 = 1024;
            }
            i3 |= i9;
        }
        if ((i3 & 1171) != 1170) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (composerStartRestartGroup.shouldExecute(z3, i3 & 1)) {
            if (i10 != 0) {
                z5 = false;
            } else {
                z5 = z2;
            }
            if (i4 != 0) {
                function3 = null;
            } else {
                function3 = function1;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1644000694, i3, -1, "com.example.xie.workbench.writing.TextImportActions (TextImportActions.kt:28)");
            }
            ProvidableCompositionLocal<Context> localContext4 = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume4 = composerStartRestartGroup.consume(localContext4);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            context = (Context) objConsume4;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)600@27430L68:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            coroutineScope = (CoroutineScope) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 663305500, "CC(remember):TextImportActions.kt#9igjgp");
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            mutableState = (MutableState) objRememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 663307785, "CC(remember):TextImportActions.kt#9igjgp");
            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            mutableState2 = (MutableState) objRememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 663309393, "CC(remember):TextImportActions.kt#9igjgp");
            objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            mutableState3 = (MutableState) objRememberedValue4;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 663311150, "CC(remember):TextImportActions.kt#9igjgp");
            objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            mutableState4 = (MutableState) objRememberedValue5;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 663312923, "CC(remember):TextImportActions.kt#9igjgp");
            objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
            }
            mutableState5 = (MutableState) objRememberedValue6;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 663315240, "CC(remember):TextImportActions.kt#9igjgp");
            objRememberedValue7 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue7 = SnapshotIntStateKt.mutableIntStateOf(0);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
            }
            mutableIntState = (MutableIntState) objRememberedValue7;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 663316989, "CC(remember):TextImportActions.kt#9igjgp");
            objRememberedValue8 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue8 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
            }
            mutableState6 = (MutableState) objRememberedValue8;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ActivityResultContracts.OpenDocument openDocument6 = new ActivityResultContracts.OpenDocument();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 663372943, "CC(remember):TextImportActions.kt#9igjgp");
            boolean zChangedInstance10 = composerStartRestartGroup.changedInstance(coroutineScope) | composerStartRestartGroup.changedInstance(context);
            i6 = i3 & 7168;
            if (i6 == 2048) {
                z6 = true;
            } else {
                z6 = false;
            }
            boolean z112 = z6 | zChangedInstance10;
            i7 = i3 & 14;
            if (i7 == 4) {
                z7 = true;
            } else {
                z7 = false;
            }
            z8 = z112 | z7;
            objRememberedValue9 = composerStartRestartGroup.rememberedValue();
            if (z8) {
                i8 = i3;
                if (objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                    mutableState7 = mutableState6;
                    mutableState8 = mutableState3;
                    mutableState9 = mutableState5;
                    coroutineScope2 = coroutineScope;
                    mutableState10 = mutableState;
                    mutableState11 = mutableState2;
                    mutableIntState2 = mutableIntState;
                    context2 = context;
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                final ManagedActivityResultLauncher managedActivityResultLauncherRememberLauncherForActivityResult13 = ActivityResultRegistryKt.rememberLauncherForActivityResult(openDocument6, (Function1) objRememberedValue9, composerStartRestartGroup, 0);
                openDocument = new ActivityResultContracts.OpenDocument();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 663376942, r8);
                boolean zChangedInstance11 = composerStartRestartGroup.changedInstance(coroutineScope2) | composerStartRestartGroup.changedInstance(context2);
                if (i6 == 2048) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                boolean z113 = zChangedInstance11 | z9;
                if (i7 == 4) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                z11 = z113 | z10;
                objRememberedValue10 = composerStartRestartGroup.rememberedValue();
                if (z11) {
                    openDocument2 = openDocument;
                    Function1 function112 = new Function1() { // from class: com.example.xie.workbench.writing.TextImportActionsKt$$ExternalSyntheticLambda18
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return TextImportActionsKt.TextImportActions$lambda$25$lambda$24(coroutineScope2, mutableState8, context2, mutableState10, onImported, onMode, mutableState11, mutableState9, mutableIntState2, mutableState7, mutableState4, (Uri) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(function112);
                    objRememberedValue10 = function112;
                } else {
                    openDocument2 = openDocument;
                    Function1 function113 = new Function1() { // from class: com.example.xie.workbench.writing.TextImportActionsKt$$ExternalSyntheticLambda18
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return TextImportActionsKt.TextImportActions$lambda$25$lambda$24(coroutineScope2, mutableState8, context2, mutableState10, onImported, onMode, mutableState11, mutableState9, mutableIntState2, mutableState7, mutableState4, (Uri) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(function113);
                    objRememberedValue10 = function113;
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                final ManagedActivityResultLauncher managedActivityResultLauncherRememberLauncherForActivityResult14 = ActivityResultRegistryKt.rememberLauncherForActivityResult(openDocument2, (Function1) objRememberedValue10, composerStartRestartGroup, 0);
                composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(1840286019, true, new Function2() { // from class: com.example.xie.workbench.writing.TextImportActionsKt$$ExternalSyntheticLambda19
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return TextImportActionsKt.TextImportActions$lambda$28(managedActivityResultLauncherRememberLauncherForActivityResult13, mutableState4, mutableState11, mutableState10, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54);
                composableLambdaRememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(-1913993803, true, new Function2() { // from class: com.example.xie.workbench.writing.TextImportActionsKt$$ExternalSyntheticLambda20
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return TextImportActionsKt.TextImportActions$lambda$31(managedActivityResultLauncherRememberLauncherForActivityResult14, mutableState4, mutableState11, mutableState10, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54);
                composableLambdaRememberComposableLambda3 = ComposableLambdaKt.rememberComposableLambda(-1237030923, true, new Function2() { // from class: com.example.xie.workbench.writing.TextImportActionsKt$$ExternalSyntheticLambda21
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return TextImportActionsKt.TextImportActions$lambda$38(managedActivityResultLauncherRememberLauncherForActivityResult13, mutableState4, mutableState11, mutableState10, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54);
                if (function3 != null) {
                    composerStartRestartGroup.startReplaceGroup(663429754);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "77@5158L368");
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    Modifier.Companion companion7 = Modifier.INSTANCE;
                    MeasurePolicy measurePolicyColumnMeasurePolicy7 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode19 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap19 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier19 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion7);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    MutableState mutableState11110 = mutableState11;
                    MutableState mutableState11111 = mutableState8;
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
                    Composer composerM4636constructorimpl19 = Updater.m4636constructorimpl(composerStartRestartGroup);
                    Updater.m4644setimpl(composerM4636constructorimpl19, measurePolicyColumnMeasurePolicy7, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4644setimpl(composerM4636constructorimpl19, currentCompositionLocalMap19, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m4640initimpl(composerM4636constructorimpl19, Integer.valueOf(iHashCode19), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m4642reconcileimpl(composerM4636constructorimpl19, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m4644setimpl(composerM4636constructorimpl19, modifierMaterializeModifier19, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance7 = ColumnScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1418237551, "C78@5220L21,78@5175L247,83@5476L21,83@5431L89:TextImportActions.kt#ccbhr6");
                    Modifier modifierHorizontalScroll$default13 = ScrollKt.horizontalScroll$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1), false, null, false, 14, null);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy13 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composerStartRestartGroup, 0);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode110 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap110 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier110 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierHorizontalScroll$default13);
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
                    Composer composerM4636constructorimpl110 = Updater.m4636constructorimpl(composerStartRestartGroup);
                    Updater.m4644setimpl(composerM4636constructorimpl110, measurePolicyRowMeasurePolicy13, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4644setimpl(composerM4636constructorimpl110, currentCompositionLocalMap110, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m4640initimpl(composerM4636constructorimpl110, Integer.valueOf(iHashCode110), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m4642reconcileimpl(composerM4636constructorimpl110, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m4644setimpl(composerM4636constructorimpl110, modifierMaterializeModifier110, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance13 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 384112212, "C79@5258L99,80@5370L16,81@5399L13:TextImportActions.kt#ccbhr6");
                    if (z5) {
                        z12 = false;
                    } else {
                        z12 = false;
                    }
                    Function0<Unit> function114 = function3;
                    ButtonKt.TextButton(function114, TestTagKt.testTag(Modifier.INSTANCE, "clear_text"), z12, null, null, null, null, null, null, ComposableSingletons$TextImportActionsKt.INSTANCE.getLambda$1959301272$app(), composerStartRestartGroup, ((i8 >> 6) & 14) | 805306416, 504);
                    function4 = function114;
                    composableLambdaRememberComposableLambda.invoke(composerStartRestartGroup, 6);
                    composableLambdaRememberComposableLambda2.invoke(composerStartRestartGroup, 6);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    Modifier modifierHorizontalScroll$default14 = ScrollKt.horizontalScroll$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1), false, null, false, 14, null);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy14 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composerStartRestartGroup, 0);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode111 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap111 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier111 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierHorizontalScroll$default14);
                    constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor3);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    Composer composerM4636constructorimpl111 = Updater.m4636constructorimpl(composerStartRestartGroup);
                    Updater.m4644setimpl(composerM4636constructorimpl111, measurePolicyRowMeasurePolicy14, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4644setimpl(composerM4636constructorimpl111, currentCompositionLocalMap111, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m4640initimpl(composerM4636constructorimpl111, Integer.valueOf(iHashCode111), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m4642reconcileimpl(composerM4636constructorimpl111, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m4644setimpl(composerM4636constructorimpl111, modifierMaterializeModifier111, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance14 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2045993941, "C83@5502L16:TextImportActions.kt#ccbhr6");
                    composableLambdaRememberComposableLambda3.invoke(composerStartRestartGroup, 6);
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
                    composerStartRestartGroup.endReplaceGroup();
                    mutableState12 = mutableState11111;
                    str = "CC(remember):TextImportActions.kt#9igjgp";
                    composer2 = composerStartRestartGroup;
                    mutableState14 = mutableState11110;
                    mutableState13 = mutableState4;
                } else {
                    function4 = function3;
                    composerStartRestartGroup.startReplaceGroup(663441441);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "84@5540L79,84@5532L87");
                    ComposableLambda composableLambdaRememberComposableLambda10 = ComposableLambdaKt.rememberComposableLambda(274297505, true, new Function3() { // from class: com.example.xie.workbench.writing.TextImportActionsKt$$ExternalSyntheticLambda22
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return TextImportActionsKt.TextImportActions$lambda$42(composableLambdaRememberComposableLambda, composableLambdaRememberComposableLambda3, composableLambdaRememberComposableLambda2, (FlowRowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, composerStartRestartGroup, 54);
                    mutableState12 = mutableState8;
                    str = "CC(remember):TextImportActions.kt#9igjgp";
                    composer2 = composerStartRestartGroup;
                    mutableState13 = mutableState4;
                    mutableState14 = mutableState11;
                    FlowLayoutKt.FlowRow(null, null, null, null, 0, 0, composableLambdaRememberComposableLambda10, composer2, 1572864, 63);
                    composer2.endReplaceGroup();
                }
                if (TextImportActions$lambda$10(mutableState13) != null) {
                    composer2.startReplaceGroup(663444755);
                    ComposerKt.sourceInformation(composer2, "89@5648L15,89@5637L41");
                    ComposerKt.sourceInformationMarkerStart(composer2, 663445081, str);
                    objRememberedValue12 = composer2.rememberedValue();
                    if (objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue12 = new Function0() { // from class: com.example.xie.workbench.writing.TextImportActionsKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return TextImportActionsKt.TextImportActions$lambda$44$lambda$43(mutableState13);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue12);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    Composer composer111 = composer2;
                    mutableState15 = mutableState9;
                    ButtonKt.TextButton((Function0) objRememberedValue12, null, false, null, null, null, null, null, null, ComposableSingletons$TextImportActionsKt.INSTANCE.getLambda$355501915$app(), composer111, 805306374, Videoio.CAP_PROP_XI_DEBOUNCE_POL);
                    composerStartRestartGroup = composer111;
                } else {
                    composerStartRestartGroup = composer2;
                    mutableState15 = mutableState9;
                    composerStartRestartGroup.startReplaceGroup(-913643240);
                }
                composerStartRestartGroup.endReplaceGroup();
                strTextImportActions$lambda$7 = TextImportActions$lambda$7(mutableState12);
                if (strTextImportActions$lambda$7 == null) {
                    composerStartRestartGroup.startReplaceGroup(-907993615);
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(-907993614);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "*90@5723L10,90@5695L97");
                    Composer composer112 = composerStartRestartGroup;
                    LocalizedUiKt.m8673UiTextIbK3jfQ(strTextImportActions$lambda$7, TestTagKt.testTag(Modifier.INSTANCE, "grid_import_status"), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, MaterialTheme.$stable).getBodySmall(), false, composer112, 48, 0, 196604);
                    composerStartRestartGroup = composer112;
                    Unit unit115 = Unit.INSTANCE;
                    composerStartRestartGroup.endReplaceGroup();
                    Unit unit116 = Unit.INSTANCE;
                }
                textImportResultTextImportActions$lambda$13 = TextImportActions$lambda$13(mutableState15);
                if (textImportResultTextImportActions$lambda$13 == null) {
                    composerStartRestartGroup.startReplaceGroup(-907848132);
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(-907848131);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "*92@5857L28,98@6480L352,102@6860L54,92@5892L58,93@5969L496,92@5828L1087");
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -37026321, str);
                    objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue11 = new Function0() { // from class: com.example.xie.workbench.writing.TextImportActionsKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return TextImportActionsKt.TextImportActions$lambda$61$lambda$47$lambda$46(mutableState15, mutableState12);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    final MutableState mutableState11112 = mutableState14;
                    final MutableState mutableState11113 = mutableState10;
                    final MutableState mutableState212 = mutableState12;
                    final MutableIntState mutableIntState9 = mutableIntState2;
                    final MutableState mutableState213 = mutableState7;
                    Composer composer113 = composerStartRestartGroup;
                    AndroidAlertDialog_androidKt.m2334AlertDialogOix01E0((Function0) objRememberedValue11, ComposableLambdaKt.rememberComposableLambda(-1724517045, true, new Function2() { // from class: com.example.xie.workbench.writing.TextImportActionsKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return TextImportActionsKt.TextImportActions$lambda$61$lambda$51(textImportResultTextImportActions$lambda$13, onImported, onMode, mutableIntState9, mutableState213, mutableState11112, mutableState11113, mutableState15, mutableState212, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), null, ComposableLambdaKt.rememberComposableLambda(-1993682423, true, new Function2() { // from class: com.example.xie.workbench.writing.TextImportActionsKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return TextImportActionsKt.TextImportActions$lambda$61$lambda$54(mutableState15, mutableState212, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), null, ComposableLambdaKt.rememberComposableLambda(2032119495, true, new Function2() { // from class: com.example.xie.workbench.writing.TextImportActionsKt$$ExternalSyntheticLambda15
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return TextImportActionsKt.TextImportActions$lambda$61$lambda$55(textImportResultTextImportActions$lambda$13, mutableIntState9, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(1897536806, true, new Function2() { // from class: com.example.xie.workbench.writing.TextImportActionsKt$$ExternalSyntheticLambda16
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return TextImportActionsKt.TextImportActions$lambda$61$lambda$60(textImportResultTextImportActions$lambda$13, mutableIntState9, mutableState213, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), null, 0L, 0L, 0L, 0L, 0.0f, null, composer113, 1772598, 0, 16276);
                    composerStartRestartGroup = composer113;
                    Unit unit117 = Unit.INSTANCE;
                    composerStartRestartGroup.endReplaceGroup();
                    Unit unit118 = Unit.INSTANCE;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z4 = z5;
                function2 = function4;
            } else {
                i8 = i3;
            }
            mutableState7 = mutableState6;
            mutableState8 = mutableState3;
            mutableState9 = mutableState5;
            coroutineScope2 = coroutineScope;
            mutableState10 = mutableState;
            mutableState11 = mutableState2;
            mutableIntState2 = mutableIntState;
            context2 = context;
            objRememberedValue9 = new Function1() { // from class: com.example.xie.workbench.writing.TextImportActionsKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return TextImportActionsKt.TextImportActions$lambda$23$lambda$22(coroutineScope2, mutableState8, context2, mutableState10, onImported, onMode, mutableState11, mutableState9, mutableIntState2, mutableState7, mutableState4, (Uri) obj);
                }
            };
            composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final ManagedActivityResultLauncher managedActivityResultLauncherRememberLauncherForActivityResult15 = ActivityResultRegistryKt.rememberLauncherForActivityResult(openDocument6, (Function1) objRememberedValue9, composerStartRestartGroup, 0);
            openDocument = new ActivityResultContracts.OpenDocument();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 663376942, r8);
            boolean zChangedInstance12 = composerStartRestartGroup.changedInstance(coroutineScope2) | composerStartRestartGroup.changedInstance(context2);
            if (i6 == 2048) {
                z9 = true;
            } else {
                z9 = false;
            }
            boolean z114 = zChangedInstance12 | z9;
            if (i7 == 4) {
                z10 = true;
            } else {
                z10 = false;
            }
            z11 = z114 | z10;
            objRememberedValue10 = composerStartRestartGroup.rememberedValue();
            if (z11) {
                openDocument2 = openDocument;
                Function1 function115 = new Function1() { // from class: com.example.xie.workbench.writing.TextImportActionsKt$$ExternalSyntheticLambda18
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return TextImportActionsKt.TextImportActions$lambda$25$lambda$24(coroutineScope2, mutableState8, context2, mutableState10, onImported, onMode, mutableState11, mutableState9, mutableIntState2, mutableState7, mutableState4, (Uri) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(function115);
                objRememberedValue10 = function115;
            } else {
                openDocument2 = openDocument;
                Function1 function116 = new Function1() { // from class: com.example.xie.workbench.writing.TextImportActionsKt$$ExternalSyntheticLambda18
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return TextImportActionsKt.TextImportActions$lambda$25$lambda$24(coroutineScope2, mutableState8, context2, mutableState10, onImported, onMode, mutableState11, mutableState9, mutableIntState2, mutableState7, mutableState4, (Uri) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(function116);
                objRememberedValue10 = function116;
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final ManagedActivityResultLauncher managedActivityResultLauncherRememberLauncherForActivityResult16 = ActivityResultRegistryKt.rememberLauncherForActivityResult(openDocument2, (Function1) objRememberedValue10, composerStartRestartGroup, 0);
            composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(1840286019, true, new Function2() { // from class: com.example.xie.workbench.writing.TextImportActionsKt$$ExternalSyntheticLambda19
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TextImportActionsKt.TextImportActions$lambda$28(managedActivityResultLauncherRememberLauncherForActivityResult15, mutableState4, mutableState11, mutableState10, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54);
            composableLambdaRememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(-1913993803, true, new Function2() { // from class: com.example.xie.workbench.writing.TextImportActionsKt$$ExternalSyntheticLambda20
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TextImportActionsKt.TextImportActions$lambda$31(managedActivityResultLauncherRememberLauncherForActivityResult16, mutableState4, mutableState11, mutableState10, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54);
            composableLambdaRememberComposableLambda3 = ComposableLambdaKt.rememberComposableLambda(-1237030923, true, new Function2() { // from class: com.example.xie.workbench.writing.TextImportActionsKt$$ExternalSyntheticLambda21
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TextImportActionsKt.TextImportActions$lambda$38(managedActivityResultLauncherRememberLauncherForActivityResult15, mutableState4, mutableState11, mutableState10, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54);
            if (function3 != null) {
                composerStartRestartGroup.startReplaceGroup(663429754);
                ComposerKt.sourceInformation(composerStartRestartGroup, "77@5158L368");
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Modifier.Companion companion8 = Modifier.INSTANCE;
                MeasurePolicy measurePolicyColumnMeasurePolicy8 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode112 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap112 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier112 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion8);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                MutableState mutableState11114 = mutableState11;
                MutableState mutableState11115 = mutableState8;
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
                Composer composerM4636constructorimpl112 = Updater.m4636constructorimpl(composerStartRestartGroup);
                Updater.m4644setimpl(composerM4636constructorimpl112, measurePolicyColumnMeasurePolicy8, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4644setimpl(composerM4636constructorimpl112, currentCompositionLocalMap112, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4640initimpl(composerM4636constructorimpl112, Integer.valueOf(iHashCode112), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4642reconcileimpl(composerM4636constructorimpl112, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4644setimpl(composerM4636constructorimpl112, modifierMaterializeModifier112, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance8 = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1418237551, "C78@5220L21,78@5175L247,83@5476L21,83@5431L89:TextImportActions.kt#ccbhr6");
                Modifier modifierHorizontalScroll$default15 = ScrollKt.horizontalScroll$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1), false, null, false, 14, null);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy15 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composerStartRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode113 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap113 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier113 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierHorizontalScroll$default15);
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
                Composer composerM4636constructorimpl113 = Updater.m4636constructorimpl(composerStartRestartGroup);
                Updater.m4644setimpl(composerM4636constructorimpl113, measurePolicyRowMeasurePolicy15, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4644setimpl(composerM4636constructorimpl113, currentCompositionLocalMap113, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4640initimpl(composerM4636constructorimpl113, Integer.valueOf(iHashCode113), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4642reconcileimpl(composerM4636constructorimpl113, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4644setimpl(composerM4636constructorimpl113, modifierMaterializeModifier113, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance15 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 384112212, "C79@5258L99,80@5370L16,81@5399L13:TextImportActions.kt#ccbhr6");
                if (z5) {
                    z12 = false;
                } else {
                    z12 = false;
                }
                Function0<Unit> function117 = function3;
                ButtonKt.TextButton(function117, TestTagKt.testTag(Modifier.INSTANCE, "clear_text"), z12, null, null, null, null, null, null, ComposableSingletons$TextImportActionsKt.INSTANCE.getLambda$1959301272$app(), composerStartRestartGroup, ((i8 >> 6) & 14) | 805306416, 504);
                function4 = function117;
                composableLambdaRememberComposableLambda.invoke(composerStartRestartGroup, 6);
                composableLambdaRememberComposableLambda2.invoke(composerStartRestartGroup, 6);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                Modifier modifierHorizontalScroll$default16 = ScrollKt.horizontalScroll$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1), false, null, false, 14, null);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy16 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composerStartRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode114 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap114 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier114 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierHorizontalScroll$default16);
                constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor3);
                } else {
                    composerStartRestartGroup.useNode();
                }
                Composer composerM4636constructorimpl114 = Updater.m4636constructorimpl(composerStartRestartGroup);
                Updater.m4644setimpl(composerM4636constructorimpl114, measurePolicyRowMeasurePolicy16, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4644setimpl(composerM4636constructorimpl114, currentCompositionLocalMap114, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4640initimpl(composerM4636constructorimpl114, Integer.valueOf(iHashCode114), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4642reconcileimpl(composerM4636constructorimpl114, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4644setimpl(composerM4636constructorimpl114, modifierMaterializeModifier114, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance16 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2045993941, "C83@5502L16:TextImportActions.kt#ccbhr6");
                composableLambdaRememberComposableLambda3.invoke(composerStartRestartGroup, 6);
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
                composerStartRestartGroup.endReplaceGroup();
                mutableState12 = mutableState11115;
                str = "CC(remember):TextImportActions.kt#9igjgp";
                composer2 = composerStartRestartGroup;
                mutableState14 = mutableState11114;
                mutableState13 = mutableState4;
            } else {
                function4 = function3;
                composerStartRestartGroup.startReplaceGroup(663441441);
                ComposerKt.sourceInformation(composerStartRestartGroup, "84@5540L79,84@5532L87");
                ComposableLambda composableLambdaRememberComposableLambda11 = ComposableLambdaKt.rememberComposableLambda(274297505, true, new Function3() { // from class: com.example.xie.workbench.writing.TextImportActionsKt$$ExternalSyntheticLambda22
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return TextImportActionsKt.TextImportActions$lambda$42(composableLambdaRememberComposableLambda, composableLambdaRememberComposableLambda3, composableLambdaRememberComposableLambda2, (FlowRowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerStartRestartGroup, 54);
                mutableState12 = mutableState8;
                str = "CC(remember):TextImportActions.kt#9igjgp";
                composer2 = composerStartRestartGroup;
                mutableState13 = mutableState4;
                mutableState14 = mutableState11;
                FlowLayoutKt.FlowRow(null, null, null, null, 0, 0, composableLambdaRememberComposableLambda11, composer2, 1572864, 63);
                composer2.endReplaceGroup();
            }
            if (TextImportActions$lambda$10(mutableState13) != null) {
                composer2.startReplaceGroup(663444755);
                ComposerKt.sourceInformation(composer2, "89@5648L15,89@5637L41");
                ComposerKt.sourceInformationMarkerStart(composer2, 663445081, str);
                objRememberedValue12 = composer2.rememberedValue();
                if (objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue12 = new Function0() { // from class: com.example.xie.workbench.writing.TextImportActionsKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TextImportActionsKt.TextImportActions$lambda$44$lambda$43(mutableState13);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue12);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                Composer composer114 = composer2;
                mutableState15 = mutableState9;
                ButtonKt.TextButton((Function0) objRememberedValue12, null, false, null, null, null, null, null, null, ComposableSingletons$TextImportActionsKt.INSTANCE.getLambda$355501915$app(), composer114, 805306374, Videoio.CAP_PROP_XI_DEBOUNCE_POL);
                composerStartRestartGroup = composer114;
            } else {
                composerStartRestartGroup = composer2;
                mutableState15 = mutableState9;
                composerStartRestartGroup.startReplaceGroup(-913643240);
            }
            composerStartRestartGroup.endReplaceGroup();
            strTextImportActions$lambda$7 = TextImportActions$lambda$7(mutableState12);
            if (strTextImportActions$lambda$7 == null) {
                composerStartRestartGroup.startReplaceGroup(-907993615);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(-907993614);
                ComposerKt.sourceInformation(composerStartRestartGroup, "*90@5723L10,90@5695L97");
                Composer composer115 = composerStartRestartGroup;
                LocalizedUiKt.m8673UiTextIbK3jfQ(strTextImportActions$lambda$7, TestTagKt.testTag(Modifier.INSTANCE, "grid_import_status"), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, MaterialTheme.$stable).getBodySmall(), false, composer115, 48, 0, 196604);
                composerStartRestartGroup = composer115;
                Unit unit119 = Unit.INSTANCE;
                composerStartRestartGroup.endReplaceGroup();
                Unit unit1110 = Unit.INSTANCE;
            }
            textImportResultTextImportActions$lambda$13 = TextImportActions$lambda$13(mutableState15);
            if (textImportResultTextImportActions$lambda$13 == null) {
                composerStartRestartGroup.startReplaceGroup(-907848132);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(-907848131);
                ComposerKt.sourceInformation(composerStartRestartGroup, "*92@5857L28,98@6480L352,102@6860L54,92@5892L58,93@5969L496,92@5828L1087");
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -37026321, str);
                objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue11 = new Function0() { // from class: com.example.xie.workbench.writing.TextImportActionsKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TextImportActionsKt.TextImportActions$lambda$61$lambda$47$lambda$46(mutableState15, mutableState12);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                final MutableState mutableState11116 = mutableState14;
                final MutableState mutableState11117 = mutableState10;
                final MutableState mutableState214 = mutableState12;
                final MutableIntState mutableIntState10 = mutableIntState2;
                final MutableState mutableState215 = mutableState7;
                Composer composer116 = composerStartRestartGroup;
                AndroidAlertDialog_androidKt.m2334AlertDialogOix01E0((Function0) objRememberedValue11, ComposableLambdaKt.rememberComposableLambda(-1724517045, true, new Function2() { // from class: com.example.xie.workbench.writing.TextImportActionsKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return TextImportActionsKt.TextImportActions$lambda$61$lambda$51(textImportResultTextImportActions$lambda$13, onImported, onMode, mutableIntState10, mutableState215, mutableState11116, mutableState11117, mutableState15, mutableState214, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), null, ComposableLambdaKt.rememberComposableLambda(-1993682423, true, new Function2() { // from class: com.example.xie.workbench.writing.TextImportActionsKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return TextImportActionsKt.TextImportActions$lambda$61$lambda$54(mutableState15, mutableState214, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), null, ComposableLambdaKt.rememberComposableLambda(2032119495, true, new Function2() { // from class: com.example.xie.workbench.writing.TextImportActionsKt$$ExternalSyntheticLambda15
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return TextImportActionsKt.TextImportActions$lambda$61$lambda$55(textImportResultTextImportActions$lambda$13, mutableIntState10, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(1897536806, true, new Function2() { // from class: com.example.xie.workbench.writing.TextImportActionsKt$$ExternalSyntheticLambda16
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return TextImportActionsKt.TextImportActions$lambda$61$lambda$60(textImportResultTextImportActions$lambda$13, mutableIntState10, mutableState215, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), null, 0L, 0L, 0L, 0L, 0.0f, null, composer116, 1772598, 0, 16276);
                composerStartRestartGroup = composer116;
                Unit unit1111 = Unit.INSTANCE;
                composerStartRestartGroup.endReplaceGroup();
                Unit unit1112 = Unit.INSTANCE;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            z4 = z5;
            function2 = function4;
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            z4 = z2;
            function2 = function1;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.writing.TextImportActionsKt$$ExternalSyntheticLambda17
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TextImportActionsKt.TextImportActions$lambda$62(onMode, z4, function2, onImported, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FormulaImportKind TextImportActions$lambda$1(MutableState<FormulaImportKind> mutableState) {
        return mutableState.getValue();
    }

    private static final boolean TextImportActions$lambda$4(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void TextImportActions$lambda$5(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final String TextImportActions$lambda$7(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final Job TextImportActions$lambda$10(MutableState<Job> mutableState) {
        return mutableState.getValue();
    }

    private static final TextImportResult TextImportActions$lambda$13(MutableState<TextImportResult> mutableState) {
        return mutableState.getValue();
    }

    private static final int TextImportActions$lambda$16(MutableIntState mutableIntState) {
        return mutableIntState.getIntValue();
    }

    private static final List<String> TextImportActions$lambda$19(MutableState<List<String>> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void TextImportActions$applyImport(Function1<? super String, Unit> function1, Function1<? super NoteFormulaMode, Unit> function2, MutableState<Boolean> mutableState, MutableState<FormulaImportKind> mutableState2, String str) {
        NoteFormulaMode noteFormulaMode;
        if (TextImportActions$lambda$4(mutableState)) {
            str = CollectionsKt.joinToString$default(StringsKt.lines(str), "\n", null, null, 0, null, new Function1() { // from class: com.example.xie.workbench.writing.TextImportActionsKt$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return TextImportActionsKt.TextImportActions$applyImport$lambda$21((String) obj);
                }
            }, 30, null);
        }
        function1.invoke(str);
        if (TextImportActions$lambda$4(mutableState)) {
            noteFormulaMode = NoteFormulaMode.Chemistry;
        } else {
            FormulaImportKind formulaImportKindTextImportActions$lambda$1 = TextImportActions$lambda$1(mutableState2);
            int i = formulaImportKindTextImportActions$lambda$1 == null ? -1 : WhenMappings.$EnumSwitchMapping$0[formulaImportKindTextImportActions$lambda$1.ordinal()];
            if (i != 1) {
                noteFormulaMode = i != 2 ? NoteFormulaMode.Plain : NoteFormulaMode.Physics;
            } else {
                noteFormulaMode = NoteFormulaMode.Math;
            }
        }
        function2.invoke(noteFormulaMode);
    }

    static final CharSequence TextImportActions$applyImport$lambda$21(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return NoteChemistry.INSTANCE.normalize(it).getText();
    }

    private static final void TextImportActions$launch(CoroutineScope coroutineScope, MutableState<String> mutableState, Context context, MutableState<FormulaImportKind> mutableState2, Function1<? super String, Unit> function1, Function1<? super NoteFormulaMode, Unit> function2, MutableState<Boolean> mutableState3, MutableState<TextImportResult> mutableState4, MutableIntState mutableIntState, MutableState<List<String>> mutableState5, MutableState<Job> mutableState6, Uri uri, boolean z) {
        mutableState6.setValue(BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new TextImportActionsKt$TextImportActions$launch$1(mutableState, z, context, uri, coroutineScope, mutableState2, function1, function2, mutableState3, mutableState4, mutableIntState, mutableState5, mutableState6, null), 3, null));
    }

    static final Unit TextImportActions$lambda$23$lambda$22(CoroutineScope coroutineScope, MutableState mutableState, Context context, MutableState mutableState2, Function1 function1, Function1 function2, MutableState mutableState3, MutableState mutableState4, MutableIntState mutableIntState, MutableState mutableState5, MutableState mutableState6, Uri uri) {
        if (uri != null) {
            TextImportActions$launch(coroutineScope, mutableState, context, mutableState2, function1, function2, mutableState3, mutableState4, mutableIntState, mutableState5, mutableState6, uri, false);
        }
        return Unit.INSTANCE;
    }

    static final Unit TextImportActions$lambda$25$lambda$24(CoroutineScope coroutineScope, MutableState mutableState, Context context, MutableState mutableState2, Function1 function1, Function1 function2, MutableState mutableState3, MutableState mutableState4, MutableIntState mutableIntState, MutableState mutableState5, MutableState mutableState6, Uri uri) {
        if (uri != null) {
            TextImportActions$launch(coroutineScope, mutableState, context, mutableState2, function1, function2, mutableState3, mutableState4, mutableIntState, mutableState5, mutableState6, uri, true);
        }
        return Unit.INSTANCE;
    }

    static final Unit TextImportActions$lambda$28(final ManagedActivityResultLauncher managedActivityResultLauncher, MutableState mutableState, final MutableState mutableState2, final MutableState mutableState3, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C67@3625L164,67@3614L258:TextImportActions.kt#ccbhr6");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1840286019, i, -1, "com.example.xie.workbench.writing.TextImportActions.<anonymous> (TextImportActions.kt:67)");
            }
            boolean z = TextImportActions$lambda$10(mutableState) == null;
            Modifier modifierTestTag = TestTagKt.testTag(Modifier.INSTANCE, "import_grid_document");
            ComposerKt.sourceInformationMarkerStart(composer, -1011660857, "CC(remember):TextImportActions.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(managedActivityResultLauncher);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.example.xie.workbench.writing.TextImportActionsKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TextImportActionsKt.TextImportActions$lambda$28$lambda$27$lambda$26(managedActivityResultLauncher, mutableState2, mutableState3);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonKt.TextButton((Function0) objRememberedValue, modifierTestTag, z, null, null, null, null, null, null, ComposableSingletons$TextImportActionsKt.INSTANCE.m8683getLambda$449450496$app(), composer, 805306416, 504);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit TextImportActions$lambda$28$lambda$27$lambda$26(ManagedActivityResultLauncher managedActivityResultLauncher, MutableState mutableState, MutableState mutableState2) {
        TextImportActions$lambda$5(mutableState, false);
        mutableState2.setValue(null);
        managedActivityResultLauncher.launch(new String[]{"text/plain", "application/msword", "application/vnd.openxmlformats-officedocument.wordprocessingml.document"});
        return Unit.INSTANCE;
    }

    static final Unit TextImportActions$lambda$31(final ManagedActivityResultLauncher managedActivityResultLauncher, MutableState mutableState, final MutableState mutableState2, final MutableState mutableState3, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C70@3946L81,70@3935L176:TextImportActions.kt#ccbhr6");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1913993803, i, -1, "com.example.xie.workbench.writing.TextImportActions.<anonymous> (TextImportActions.kt:70)");
            }
            boolean z = TextImportActions$lambda$10(mutableState) == null;
            Modifier modifierTestTag = TestTagKt.testTag(Modifier.INSTANCE, "import_grid_image");
            ComposerKt.sourceInformationMarkerStart(composer, -1102041242, "CC(remember):TextImportActions.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(managedActivityResultLauncher);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.example.xie.workbench.writing.TextImportActionsKt$$ExternalSyntheticLambda14
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TextImportActionsKt.TextImportActions$lambda$31$lambda$30$lambda$29(managedActivityResultLauncher, mutableState2, mutableState3);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonKt.TextButton((Function0) objRememberedValue, modifierTestTag, z, null, null, null, null, null, null, ComposableSingletons$TextImportActionsKt.INSTANCE.getLambda$1477239320$app(), composer, 805306416, 504);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit TextImportActions$lambda$31$lambda$30$lambda$29(ManagedActivityResultLauncher managedActivityResultLauncher, MutableState mutableState, MutableState mutableState2) {
        TextImportActions$lambda$5(mutableState, false);
        mutableState2.setValue(null);
        managedActivityResultLauncher.launch(new String[]{"image/*", "application/pdf"});
        return Unit.INSTANCE;
    }

    static final Unit TextImportActions$lambda$38(final ManagedActivityResultLauncher managedActivityResultLauncher, MutableState mutableState, final MutableState mutableState2, final MutableState mutableState3, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C73@4188L182,73@4177L314,74@4511L185,74@4500L320,75@4840L163,75@4829L300:TextImportActions.kt#ccbhr6");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1237030923, i, -1, "com.example.xie.workbench.writing.TextImportActions.<anonymous> (TextImportActions.kt:73)");
            }
            boolean z = TextImportActions$lambda$10(mutableState) == null;
            Modifier modifierTestTag = TestTagKt.testTag(Modifier.INSTANCE, "import_grid_math");
            ComposerKt.sourceInformationMarkerStart(composer, 919224843, "CC(remember):TextImportActions.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(managedActivityResultLauncher);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.example.xie.workbench.writing.TextImportActionsKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TextImportActionsKt.TextImportActions$lambda$38$lambda$33$lambda$32(managedActivityResultLauncher, mutableState2, mutableState3);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonKt.TextButton((Function0) objRememberedValue, modifierTestTag, z, null, null, null, null, null, null, ComposableSingletons$TextImportActionsKt.INSTANCE.getLambda$768199858$app(), composer, 805306416, 504);
            boolean z2 = TextImportActions$lambda$10(mutableState) == null;
            Modifier modifierTestTag2 = TestTagKt.testTag(Modifier.INSTANCE, "import_grid_physics");
            ComposerKt.sourceInformationMarkerStart(composer, 919235182, "CC(remember):TextImportActions.kt#9igjgp");
            boolean zChangedInstance2 = composer.changedInstance(managedActivityResultLauncher);
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.example.xie.workbench.writing.TextImportActionsKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TextImportActionsKt.TextImportActions$lambda$38$lambda$35$lambda$34(managedActivityResultLauncher, mutableState2, mutableState3);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonKt.TextButton((Function0) objRememberedValue2, modifierTestTag2, z2, null, null, null, null, null, null, ComposableSingletons$TextImportActionsKt.INSTANCE.m8682getLambda$1692099543$app(), composer, 805306416, 504);
            boolean z3 = TextImportActions$lambda$10(mutableState) == null;
            Modifier modifierTestTag3 = TestTagKt.testTag(Modifier.INSTANCE, "import_note_chemistry");
            ComposerKt.sourceInformationMarkerStart(composer, 919245688, "CC(remember):TextImportActions.kt#9igjgp");
            boolean zChangedInstance3 = composer.changedInstance(managedActivityResultLauncher);
            Object objRememberedValue3 = composer.rememberedValue();
            if (zChangedInstance3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function0() { // from class: com.example.xie.workbench.writing.TextImportActionsKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TextImportActionsKt.TextImportActions$lambda$38$lambda$37$lambda$36(managedActivityResultLauncher, mutableState2, mutableState3);
                    }
                };
                composer.updateRememberedValue(objRememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonKt.TextButton((Function0) objRememberedValue3, modifierTestTag3, z3, null, null, null, null, null, null, ComposableSingletons$TextImportActionsKt.INSTANCE.getLambda$779680490$app(), composer, 805306416, 504);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit TextImportActions$lambda$38$lambda$33$lambda$32(ManagedActivityResultLauncher managedActivityResultLauncher, MutableState mutableState, MutableState mutableState2) {
        TextImportActions$lambda$5(mutableState, false);
        mutableState2.setValue(FormulaImportKind.MATH);
        managedActivityResultLauncher.launch(new String[]{"text/plain", "application/msword", "application/vnd.openxmlformats-officedocument.wordprocessingml.document"});
        return Unit.INSTANCE;
    }

    static final Unit TextImportActions$lambda$38$lambda$35$lambda$34(ManagedActivityResultLauncher managedActivityResultLauncher, MutableState mutableState, MutableState mutableState2) {
        TextImportActions$lambda$5(mutableState, false);
        mutableState2.setValue(FormulaImportKind.PHYSICS);
        managedActivityResultLauncher.launch(new String[]{"text/plain", "application/msword", "application/vnd.openxmlformats-officedocument.wordprocessingml.document"});
        return Unit.INSTANCE;
    }

    static final Unit TextImportActions$lambda$38$lambda$37$lambda$36(ManagedActivityResultLauncher managedActivityResultLauncher, MutableState mutableState, MutableState mutableState2) {
        TextImportActions$lambda$5(mutableState, true);
        mutableState2.setValue(null);
        managedActivityResultLauncher.launch(new String[]{"text/plain", "application/msword", "application/vnd.openxmlformats-officedocument.wordprocessingml.document"});
        return Unit.INSTANCE;
    }

    static final Unit TextImportActions$lambda$42(Function2 function2, Function2 function3, Function2 function4, FlowRowScope FlowRow, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(FlowRow, "$this$FlowRow");
        ComposerKt.sourceInformation(composer, "C85@5550L16,86@5575L16,87@5600L13:TextImportActions.kt#ccbhr6");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(274297505, i, -1, "com.example.xie.workbench.writing.TextImportActions.<anonymous> (TextImportActions.kt:85)");
            }
            function2.invoke(composer, 6);
            function3.invoke(composer, 6);
            function4.invoke(composer, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit TextImportActions$lambda$44$lambda$43(MutableState mutableState) {
        Job jobTextImportActions$lambda$10 = TextImportActions$lambda$10(mutableState);
        if (jobTextImportActions$lambda$10 != null) {
            Job.DefaultImpls.cancel$default(jobTextImportActions$lambda$10, (CancellationException) null, 1, (Object) null);
        }
        return Unit.INSTANCE;
    }

    static final Unit TextImportActions$lambda$61$lambda$47$lambda$46(MutableState mutableState, MutableState mutableState2) {
        mutableState.setValue(null);
        mutableState2.setValue("已取消导入");
        return Unit.INSTANCE;
    }

    static final Unit TextImportActions$lambda$61$lambda$55(TextImportResult textImportResult, MutableIntState mutableIntState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C92@5893L56:TextImportActions.kt#ccbhr6");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2032119495, i, -1, "com.example.xie.workbench.writing.TextImportActions.<anonymous>.<anonymous> (TextImportActions.kt:92)");
            }
            LocalizedUiKt.m8673UiTextIbK3jfQ("校对公式 " + (TextImportActions$lambda$16(mutableIntState) + 1) + " / " + textImportResult.getReviews().size(), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit TextImportActions$lambda$61$lambda$60(TextImportResult textImportResult, final MutableIntState mutableIntState, final MutableState mutableState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C93@5970L494:TextImportActions.kt#ccbhr6");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1897536806, i, -1, "com.example.xie.workbench.writing.TextImportActions.<anonymous>.<anonymous> (TextImportActions.kt:93)");
            }
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(8.0f));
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
            ComposerKt.sourceInformationMarkerStart(composer, -136370245, "C94@6080L10,94@6042L59,95@6181L10,95@6118L100,96@6278L76,96@6235L215:TextImportActions.kt#ccbhr6");
            LocalizedUiKt.m8673UiTextIbK3jfQ("原文与显示片段不一致", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodySmall(), false, composer, 6, 0, 196606);
            LocalizedUiKt.m8673UiTextIbK3jfQ(textImportResult.getReviews().get(TextImportActions$lambda$16(mutableIntState)).getOriginal(), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodySmall(), false, composer, 0, 12582912, 65534);
            String str = TextImportActions$lambda$19(mutableState).get(TextImportActions$lambda$16(mutableIntState));
            Modifier modifierTestTag = TestTagKt.testTag(Modifier.INSTANCE, "grid_formula_correction");
            ComposerKt.sourceInformationMarkerStart(composer, 272702844, "CC(remember):TextImportActions.kt#9igjgp");
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.example.xie.workbench.writing.TextImportActionsKt$$ExternalSyntheticLambda13
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return TextImportActionsKt.m334x1a21d6e6(mutableState, mutableIntState, (String) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            OutlinedTextFieldKt.OutlinedTextField(str, (Function1<? super String, Unit>) objRememberedValue, modifierTestTag, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$TextImportActionsKt.INSTANCE.m8681getLambda$1404597098$app(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, false, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, composer, 1573296, 0, 0, 8388536);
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

    /* JADX INFO: renamed from: TextImportActions$lambda$61$lambda$60$lambda$59$lambda$58$lambda$57 */
    static final Unit m334x1a21d6e6(MutableState mutableState, MutableIntState mutableIntState, String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        List mutableList = CollectionsKt.toMutableList((Collection) TextImportActions$lambda$19(mutableState));
        mutableList.set(TextImportActions$lambda$16(mutableIntState), value);
        mutableState.setValue(mutableList);
        return Unit.INSTANCE;
    }

    static final Unit TextImportActions$lambda$61$lambda$51(final TextImportResult textImportResult, final Function1 function1, final Function1 function2, final MutableIntState mutableIntState, final MutableState mutableState, final MutableState mutableState2, final MutableState mutableState3, final MutableState mutableState4, final MutableState mutableState5, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C98@6492L217,101@6767L64,98@6481L350:TextImportActions.kt#ccbhr6");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1724517045, i, -1, "com.example.xie.workbench.writing.TextImportActions.<anonymous>.<anonymous> (TextImportActions.kt:98)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, 596496612, "CC(remember):TextImportActions.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(textImportResult) | composer.changed(function1) | composer.changed(function2);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                Function0 function0 = new Function0() { // from class: com.example.xie.workbench.writing.TextImportActionsKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TextImportActionsKt.TextImportActions$lambda$61$lambda$51$lambda$49$lambda$48(textImportResult, mutableIntState, mutableState, function1, function2, mutableState2, mutableState3, mutableState4, mutableState5);
                    }
                };
                composer.updateRememberedValue(function0);
                objRememberedValue = function0;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonKt.TextButton((Function0) objRememberedValue, TestTagKt.testTag(Modifier.INSTANCE, "confirm_grid_formula_review"), false, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(1479960238, true, new Function3() { // from class: com.example.xie.workbench.writing.TextImportActionsKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return TextImportActionsKt.TextImportActions$lambda$61$lambda$51$lambda$50(textImportResult, mutableIntState, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer, 54), composer, 805306416, Videoio.CAP_PROP_XI_DEBOUNCE_T0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit TextImportActions$lambda$61$lambda$51$lambda$49$lambda$48(TextImportResult textImportResult, MutableIntState mutableIntState, MutableState mutableState, Function1 function1, Function1 function2, MutableState mutableState2, MutableState mutableState3, MutableState mutableState4, MutableState mutableState5) {
        if (TextImportActions$lambda$16(mutableIntState) >= CollectionsKt.getLastIndex(textImportResult.getReviews())) {
            try {
                TextImportActions$applyImport(function1, function2, mutableState2, mutableState3, textImportResult.corrected(TextImportActions$lambda$19(mutableState)));
                mutableState4.setValue(null);
                mutableState5.setValue("已导入");
            } catch (Exception e) {
                mutableState5.setValue(e.getMessage());
            }
        } else {
            mutableIntState.setIntValue(TextImportActions$lambda$16(mutableIntState) + 1);
        }
        return Unit.INSTANCE;
    }

    static final Unit TextImportActions$lambda$61$lambda$51$lambda$50(TextImportResult textImportResult, MutableIntState mutableIntState, RowScope TextButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
        ComposerKt.sourceInformation(composer, "C101@6768L62:TextImportActions.kt#ccbhr6");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1479960238, i, -1, "com.example.xie.workbench.writing.TextImportActions.<anonymous>.<anonymous>.<anonymous> (TextImportActions.kt:101)");
            }
            LocalizedUiKt.m8673UiTextIbK3jfQ(TextImportActions$lambda$16(mutableIntState) < CollectionsKt.getLastIndex(textImportResult.getReviews()) ? "下一项" : "确认导入", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit TextImportActions$lambda$61$lambda$54(final MutableState mutableState, final MutableState mutableState2, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C102@6872L28,102@6861L52:TextImportActions.kt#ccbhr6");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1993682423, i, -1, "com.example.xie.workbench.writing.TextImportActions.<anonymous>.<anonymous> (TextImportActions.kt:102)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, -373394075, "CC(remember):TextImportActions.kt#9igjgp");
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.example.xie.workbench.writing.TextImportActionsKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TextImportActionsKt.TextImportActions$lambda$61$lambda$54$lambda$53$lambda$52(mutableState, mutableState2);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$TextImportActionsKt.INSTANCE.getLambda$1210794860$app(), composer, 805306374, Videoio.CAP_PROP_XI_DEBOUNCE_POL);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit TextImportActions$lambda$61$lambda$54$lambda$53$lambda$52(MutableState mutableState, MutableState mutableState2) {
        mutableState.setValue(null);
        mutableState2.setValue("已取消导入");
        return Unit.INSTANCE;
    }

    public static final byte[] boundedBytes(InputStream input) throws IOException {
        Intrinsics.checkNotNullParameter(input, "input");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[8192];
        while (true) {
            int i = input.read(bArr);
            if (i < 0) {
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
                return byteArray;
            }
            if (byteArrayOutputStream.size() + i > 20971520) {
                throw new IllegalArgumentException("文件不能超过20MB".toString());
            }
            byteArrayOutputStream.write(bArr, 0, i);
        }
    }

    public static final Object recognizeDocument(Context context, Uri uri, Function1<? super String, Unit> function1, Continuation<? super String> continuation) {
        String lastPathSegment;
        TextRecognizer client = TextRecognition.getClient(new ChineseTextRecognizerOptions.Builder().build());
        Intrinsics.checkNotNullExpressionValue(client, "getClient(...)");
        try {
            if (!Intrinsics.areEqual(context.getContentResolver().getType(uri), "application/pdf") && ((lastPathSegment = uri.getLastPathSegment()) == null || !StringsKt.endsWith(lastPathSegment, ".pdf", true))) {
                JobKt.ensureActive(continuation.get$context());
                String text = ((Text) Tasks.await(client.process(InputImage.fromFilePath(context, uri)))).getText();
                Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
                if (StringsKt.isBlank(text)) {
                    throw new IllegalArgumentException("没有识别到文字，请换一张清晰图片".toString());
                }
                client.close();
                return text;
            }
            ArrayList arrayList = new ArrayList();
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(uri, PDPageLabelRange.STYLE_ROMAN_LOWER);
            if (parcelFileDescriptorOpenFileDescriptor == null) {
                throw new IllegalStateException("无法打开PDF".toString());
            }
            ParcelFileDescriptor parcelFileDescriptor = parcelFileDescriptorOpenFileDescriptor;
            try {
                try {
                    PdfRenderer pdfRenderer = new PdfRenderer(parcelFileDescriptor);
                    try {
                        PdfRenderer pdfRenderer2 = pdfRenderer;
                        if (pdfRenderer2.getPageCount() > 50) {
                            throw new IllegalArgumentException("PDF超过50页，请拆分导入".toString());
                        }
                        int pageCount = pdfRenderer2.getPageCount();
                        int i = 0;
                        while (i < pageCount) {
                            JobKt.ensureActive(continuation.get$context());
                            int i2 = i + 1;
                            function1.invoke("识别第 " + i2 + " / " + pdfRenderer2.getPageCount() + " 页");
                            PdfRenderer.Page pageOpenPage = pdfRenderer2.openPage(i);
                            try {
                                PdfRenderer.Page page = pageOpenPage;
                                float fMax = 1800.0f / Math.max(page.getWidth(), page.getHeight());
                                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(RangesKt.coerceAtLeast(MathKt.roundToInt(page.getWidth() * fMax), 1), RangesKt.coerceAtLeast(MathKt.roundToInt(page.getHeight() * fMax), 1), Bitmap.Config.ARGB_8888);
                                Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
                                try {
                                    bitmapCreateBitmap.eraseColor(-1);
                                    page.render(bitmapCreateBitmap, null, null, 1);
                                    String text2 = ((Text) Tasks.await(client.process(InputImage.fromBitmap(bitmapCreateBitmap, 0)))).getText();
                                    Intrinsics.checkNotNullExpressionValue(text2, "getText(...)");
                                    arrayList.add(text2);
                                    bitmapCreateBitmap.recycle();
                                    Unit unit = Unit.INSTANCE;
                                    AutoCloseableKt.closeFinally(pageOpenPage, null);
                                    i = i2;
                                } catch (Throwable th) {
                                    bitmapCreateBitmap.recycle();
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                try {
                                    throw th2;
                                } catch (Throwable th3) {
                                    AutoCloseableKt.closeFinally(pageOpenPage, th2);
                                    throw th3;
                                }
                            }
                        }
                        Unit unit2 = Unit.INSTANCE;
                        AutoCloseableKt.closeFinally(pdfRenderer, null);
                        Unit unit3 = Unit.INSTANCE;
                        CloseableKt.closeFinally(parcelFileDescriptor, null);
                        String strJoinToString$default = CollectionsKt.joinToString$default(arrayList, "\n", null, null, 0, null, null, 62, null);
                        if (StringsKt.isBlank(strJoinToString$default)) {
                            throw new IllegalArgumentException("没有识别到文字".toString());
                        }
                        client.close();
                        return strJoinToString$default;
                    } catch (Throwable th4) {
                        try {
                            throw th4;
                        } catch (Throwable th5) {
                            AutoCloseableKt.closeFinally(pdfRenderer, th4);
                            throw th5;
                        }
                    }
                } catch (Throwable th6) {
                    throw th6;
                }
                throw th6;
            } catch (Throwable th7) {
                CloseableKt.closeFinally(parcelFileDescriptor, th6);
                throw th7;
            }
        } catch (Throwable th8) {
            client.close();
            throw th8;
        }
    }
}
