package com.example.xie.workbench.writing;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.pdf.PdfRenderer;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import androidx.activity.compose.ManagedActivityResultLauncher;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.FlowRowScope;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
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
import androidx.compose.p000ui.platform.TestTagKt;
import androidx.compose.p000ui.text.TextStyle;
import androidx.compose.p000ui.text.input.VisualTransformation;
import androidx.compose.p000ui.unit.C0747Dp;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.Updater;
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
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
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
import org.opencv.videoio.Videoio;

/* compiled from: TextImportActions.kt */
@Metadata(m443d1 = {"\u0000`\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \u001aQ\u0010\u0000\u001a\u00020\u00012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\b2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\u0003H\u0007¢\u0006\u0002\u0010\u000b\u001a\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0000\u001a2\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\u0003H\u0080@¢\u0006\u0002\u0010\u0016¨\u0006\u0017²\u0006\f\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u008a\u008e\u0002²\u0006\n\u0010\u001a\u001a\u00020\u0006X\u008a\u008e\u0002²\u0006\f\u0010\u001b\u001a\u0004\u0018\u00010\nX\u008a\u008e\u0002²\u0006\f\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u008a\u008e\u0002²\u0006\f\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u008a\u008e\u0002²\u0006\n\u0010 \u001a\u00020!X\u008a\u008e\u0002²\u0006\u0010\u0010\"\u001a\b\u0012\u0004\u0012\u00020\n0#X\u008a\u008e\u0002"}, m444d2 = {"TextImportActions", "", "onMode", "Lkotlin/Function1;", "Lcom/example/xie/workbench/writing/NoteFormulaMode;", "canClear", "", "onClear", "Lkotlin/Function0;", "onImported", "", "(Lkotlin/jvm/functions/Function1;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "boundedBytes", "", "input", "Ljava/io/InputStream;", "recognizeDocument", "context", "Landroid/content/Context;", "uri", "Landroid/net/Uri;", NotificationCompat.CATEGORY_PROGRESS, "(Landroid/content/Context;Landroid/net/Uri;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app", "formula", "Lcom/example/xie/workbench/writing/FormulaImportKind;", "chemistry", NotificationCompat.CATEGORY_STATUS, "job", "Lkotlinx/coroutines/Job;", "review", "Lcom/example/xie/workbench/writing/TextImportResult;", "reviewIndex", "", "corrections", ""}, m445k = 2, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class TextImportActionsKt {

    /* compiled from: TextImportActions.kt */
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

    static final Unit TextImportActions$lambda$62(Function1 function1, boolean z, Function0 function0, Function1 function12, int i, int i2, Composer composer, int i3) {
        TextImportActions(function1, z, function0, function12, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x05e9  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x064a  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x06af  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0762  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0775  */
    /* JADX WARN: Removed duplicated region for block: B:128:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:129:0x06ba  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0654  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0638  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x05a2  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x076a  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x02d4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void TextImportActions(final kotlin.jvm.functions.Function1<? super com.example.xie.workbench.writing.NoteFormulaMode, kotlin.Unit> r44, boolean r45, kotlin.jvm.functions.Function0<kotlin.Unit> r46, final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r47, androidx.compose.runtime.Composer r48, final int r49, final int r50) {
        /*
            Method dump skipped, instructions count: 1926
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.writing.TextImportActionsKt.TextImportActions(kotlin.jvm.functions.Function1, boolean, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, androidx.compose.runtime.Composer, int, int):void");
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
    public static final void TextImportActions$applyImport(Function1<? super String, Unit> function1, Function1<? super NoteFormulaMode, Unit> function12, MutableState<Boolean> mutableState, MutableState<FormulaImportKind> mutableState2, String str) {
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
            FormulaImportKind TextImportActions$lambda$1 = TextImportActions$lambda$1(mutableState2);
            int i = TextImportActions$lambda$1 == null ? -1 : WhenMappings.$EnumSwitchMapping$0[TextImportActions$lambda$1.ordinal()];
            noteFormulaMode = i != 1 ? i != 2 ? NoteFormulaMode.Plain : NoteFormulaMode.Physics : NoteFormulaMode.Math;
        }
        function12.invoke(noteFormulaMode);
    }

    static final CharSequence TextImportActions$applyImport$lambda$21(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return NoteChemistry.INSTANCE.normalize(it).getText();
    }

    private static final void TextImportActions$launch(CoroutineScope coroutineScope, MutableState<String> mutableState, Context context, MutableState<FormulaImportKind> mutableState2, Function1<? super String, Unit> function1, Function1<? super NoteFormulaMode, Unit> function12, MutableState<Boolean> mutableState3, MutableState<TextImportResult> mutableState4, MutableIntState mutableIntState, MutableState<List<String>> mutableState5, MutableState<Job> mutableState6, Uri uri, boolean z) {
        Job launch$default;
        launch$default = BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new TextImportActionsKt$TextImportActions$launch$1(mutableState, z, context, uri, coroutineScope, mutableState2, function1, function12, mutableState3, mutableState4, mutableIntState, mutableState5, mutableState6, null), 3, null);
        mutableState6.setValue(launch$default);
    }

    static final Unit TextImportActions$lambda$23$lambda$22(CoroutineScope coroutineScope, MutableState mutableState, Context context, MutableState mutableState2, Function1 function1, Function1 function12, MutableState mutableState3, MutableState mutableState4, MutableIntState mutableIntState, MutableState mutableState5, MutableState mutableState6, Uri uri) {
        if (uri != null) {
            TextImportActions$launch(coroutineScope, mutableState, context, mutableState2, function1, function12, mutableState3, mutableState4, mutableIntState, mutableState5, mutableState6, uri, false);
        }
        return Unit.INSTANCE;
    }

    static final Unit TextImportActions$lambda$25$lambda$24(CoroutineScope coroutineScope, MutableState mutableState, Context context, MutableState mutableState2, Function1 function1, Function1 function12, MutableState mutableState3, MutableState mutableState4, MutableIntState mutableIntState, MutableState mutableState5, MutableState mutableState6, Uri uri) {
        if (uri != null) {
            TextImportActions$launch(coroutineScope, mutableState, context, mutableState2, function1, function12, mutableState3, mutableState4, mutableIntState, mutableState5, mutableState6, uri, true);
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
            Modifier testTag = TestTagKt.testTag(Modifier.INSTANCE, "import_grid_document");
            ComposerKt.sourceInformationMarkerStart(composer, -1011660857, "CC(remember):TextImportActions.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(managedActivityResultLauncher);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.example.xie.workbench.writing.TextImportActionsKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TextImportActionsKt.TextImportActions$lambda$28$lambda$27$lambda$26(ManagedActivityResultLauncher.this, mutableState2, mutableState3);
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonKt.TextButton((Function0) rememberedValue, testTag, z, null, null, null, null, null, null, ComposableSingletons$TextImportActionsKt.INSTANCE.m8683getLambda$449450496$app(), composer, 805306416, 504);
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
            Modifier testTag = TestTagKt.testTag(Modifier.INSTANCE, "import_grid_image");
            ComposerKt.sourceInformationMarkerStart(composer, -1102041242, "CC(remember):TextImportActions.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(managedActivityResultLauncher);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.example.xie.workbench.writing.TextImportActionsKt$$ExternalSyntheticLambda14
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TextImportActionsKt.TextImportActions$lambda$31$lambda$30$lambda$29(ManagedActivityResultLauncher.this, mutableState2, mutableState3);
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonKt.TextButton((Function0) rememberedValue, testTag, z, null, null, null, null, null, null, ComposableSingletons$TextImportActionsKt.INSTANCE.getLambda$1477239320$app(), composer, 805306416, 504);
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
            Modifier testTag = TestTagKt.testTag(Modifier.INSTANCE, "import_grid_math");
            ComposerKt.sourceInformationMarkerStart(composer, 919224843, "CC(remember):TextImportActions.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(managedActivityResultLauncher);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.example.xie.workbench.writing.TextImportActionsKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TextImportActionsKt.TextImportActions$lambda$38$lambda$33$lambda$32(ManagedActivityResultLauncher.this, mutableState2, mutableState3);
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonKt.TextButton((Function0) rememberedValue, testTag, z, null, null, null, null, null, null, ComposableSingletons$TextImportActionsKt.INSTANCE.getLambda$768199858$app(), composer, 805306416, 504);
            boolean z2 = TextImportActions$lambda$10(mutableState) == null;
            Modifier testTag2 = TestTagKt.testTag(Modifier.INSTANCE, "import_grid_physics");
            ComposerKt.sourceInformationMarkerStart(composer, 919235182, "CC(remember):TextImportActions.kt#9igjgp");
            boolean changedInstance2 = composer.changedInstance(managedActivityResultLauncher);
            Object rememberedValue2 = composer.rememberedValue();
            if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.example.xie.workbench.writing.TextImportActionsKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TextImportActionsKt.TextImportActions$lambda$38$lambda$35$lambda$34(ManagedActivityResultLauncher.this, mutableState2, mutableState3);
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonKt.TextButton((Function0) rememberedValue2, testTag2, z2, null, null, null, null, null, null, ComposableSingletons$TextImportActionsKt.INSTANCE.m8682getLambda$1692099543$app(), composer, 805306416, 504);
            boolean z3 = TextImportActions$lambda$10(mutableState) == null;
            Modifier testTag3 = TestTagKt.testTag(Modifier.INSTANCE, "import_note_chemistry");
            ComposerKt.sourceInformationMarkerStart(composer, 919245688, "CC(remember):TextImportActions.kt#9igjgp");
            boolean changedInstance3 = composer.changedInstance(managedActivityResultLauncher);
            Object rememberedValue3 = composer.rememberedValue();
            if (changedInstance3 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function0() { // from class: com.example.xie.workbench.writing.TextImportActionsKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TextImportActionsKt.TextImportActions$lambda$38$lambda$37$lambda$36(ManagedActivityResultLauncher.this, mutableState2, mutableState3);
                    }
                };
                composer.updateRememberedValue(rememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonKt.TextButton((Function0) rememberedValue3, testTag3, z3, null, null, null, null, null, null, ComposableSingletons$TextImportActionsKt.INSTANCE.getLambda$779680490$app(), composer, 805306416, 504);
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

    static final Unit TextImportActions$lambda$42(Function2 function2, Function2 function22, Function2 function23, FlowRowScope FlowRow, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(FlowRow, "$this$FlowRow");
        ComposerKt.sourceInformation(composer, "C85@5550L16,86@5575L16,87@5600L13:TextImportActions.kt#ccbhr6");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(274297505, i, -1, "com.example.xie.workbench.writing.TextImportActions.<anonymous> (TextImportActions.kt:85)");
            }
            function2.invoke(composer, 6);
            function22.invoke(composer, 6);
            function23.invoke(composer, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit TextImportActions$lambda$44$lambda$43(MutableState mutableState) {
        Job TextImportActions$lambda$10 = TextImportActions$lambda$10(mutableState);
        if (TextImportActions$lambda$10 != null) {
            Job.DefaultImpls.cancel$default(TextImportActions$lambda$10, (CancellationException) null, 1, (Object) null);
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
            Arrangement.HorizontalOrVertical m1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C0747Dp.m8149constructorimpl(8.0f));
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
            ComposerKt.sourceInformationMarkerStart(composer, -136370245, "C94@6080L10,94@6042L59,95@6181L10,95@6118L100,96@6278L76,96@6235L215:TextImportActions.kt#ccbhr6");
            LocalizedUiKt.m8673UiTextIbK3jfQ("原文与显示片段不一致", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodySmall(), false, composer, 6, 0, 196606);
            LocalizedUiKt.m8673UiTextIbK3jfQ(textImportResult.getReviews().get(TextImportActions$lambda$16(mutableIntState)).getOriginal(), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodySmall(), false, composer, 0, 12582912, 65534);
            String str = TextImportActions$lambda$19(mutableState).get(TextImportActions$lambda$16(mutableIntState));
            Modifier testTag = TestTagKt.testTag(Modifier.INSTANCE, "grid_formula_correction");
            ComposerKt.sourceInformationMarkerStart(composer, 272702844, "CC(remember):TextImportActions.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.example.xie.workbench.writing.TextImportActionsKt$$ExternalSyntheticLambda13
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return TextImportActionsKt.m334x1a21d6e6(MutableState.this, mutableIntState, (String) obj);
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            OutlinedTextFieldKt.OutlinedTextField(str, (Function1<? super String, Unit>) rememberedValue, testTag, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$TextImportActionsKt.INSTANCE.m8681getLambda$1404597098$app(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, false, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, composer, 1573296, 0, 0, 8388536);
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

    /* renamed from: TextImportActions$lambda$61$lambda$60$lambda$59$lambda$58$lambda$57 */
    static final Unit m334x1a21d6e6(MutableState mutableState, MutableIntState mutableIntState, String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        List mutableList = CollectionsKt.toMutableList((Collection) TextImportActions$lambda$19(mutableState));
        mutableList.set(TextImportActions$lambda$16(mutableIntState), value);
        mutableState.setValue(mutableList);
        return Unit.INSTANCE;
    }

    static final Unit TextImportActions$lambda$61$lambda$51(final TextImportResult textImportResult, final Function1 function1, final Function1 function12, final MutableIntState mutableIntState, final MutableState mutableState, final MutableState mutableState2, final MutableState mutableState3, final MutableState mutableState4, final MutableState mutableState5, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C98@6492L217,101@6767L64,98@6481L350:TextImportActions.kt#ccbhr6");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1724517045, i, -1, "com.example.xie.workbench.writing.TextImportActions.<anonymous>.<anonymous> (TextImportActions.kt:98)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, 596496612, "CC(remember):TextImportActions.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(textImportResult) | composer.changed(function1) | composer.changed(function12);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                Function0 function0 = new Function0() { // from class: com.example.xie.workbench.writing.TextImportActionsKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TextImportActionsKt.TextImportActions$lambda$61$lambda$51$lambda$49$lambda$48(TextImportResult.this, mutableIntState, mutableState, function1, function12, mutableState2, mutableState3, mutableState4, mutableState5);
                    }
                };
                composer.updateRememberedValue(function0);
                rememberedValue = function0;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonKt.TextButton((Function0) rememberedValue, TestTagKt.testTag(Modifier.INSTANCE, "confirm_grid_formula_review"), false, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(1479960238, true, new Function3() { // from class: com.example.xie.workbench.writing.TextImportActionsKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return TextImportActionsKt.TextImportActions$lambda$61$lambda$51$lambda$50(TextImportResult.this, mutableIntState, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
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

    static final Unit TextImportActions$lambda$61$lambda$51$lambda$49$lambda$48(TextImportResult textImportResult, MutableIntState mutableIntState, MutableState mutableState, Function1 function1, Function1 function12, MutableState mutableState2, MutableState mutableState3, MutableState mutableState4, MutableState mutableState5) {
        if (TextImportActions$lambda$16(mutableIntState) >= CollectionsKt.getLastIndex(textImportResult.getReviews())) {
            try {
                TextImportActions$applyImport(function1, function12, mutableState2, mutableState3, textImportResult.corrected(TextImportActions$lambda$19(mutableState)));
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
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.example.xie.workbench.writing.TextImportActionsKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TextImportActionsKt.TextImportActions$lambda$61$lambda$54$lambda$53$lambda$52(MutableState.this, mutableState2);
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonKt.TextButton((Function0) rememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$TextImportActionsKt.INSTANCE.getLambda$1210794860$app(), composer, 805306374, Videoio.CAP_PROP_XI_DEBOUNCE_POL);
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

    public static final byte[] boundedBytes(InputStream input) {
        Intrinsics.checkNotNullParameter(input, "input");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[8192];
        while (true) {
            int read = input.read(bArr);
            if (read < 0) {
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
                return byteArray;
            }
            if (byteArrayOutputStream.size() + read > 20971520) {
                throw new IllegalArgumentException("文件不能超过20MB".toString());
            }
            byteArrayOutputStream.write(bArr, 0, read);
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
                return text;
            }
            ArrayList arrayList = new ArrayList();
            ParcelFileDescriptor openFileDescriptor = context.getContentResolver().openFileDescriptor(uri, PDPageLabelRange.STYLE_ROMAN_LOWER);
            if (openFileDescriptor == null) {
                throw new IllegalStateException("无法打开PDF".toString());
            }
            ParcelFileDescriptor parcelFileDescriptor = openFileDescriptor;
            try {
                PdfRenderer.Page pdfRenderer = new PdfRenderer(parcelFileDescriptor);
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
                        pdfRenderer = pdfRenderer2.openPage(i);
                        try {
                            PdfRenderer.Page page = pdfRenderer;
                            float max = 1800.0f / Math.max(page.getWidth(), page.getHeight());
                            Bitmap createBitmap = Bitmap.createBitmap(RangesKt.coerceAtLeast(MathKt.roundToInt(page.getWidth() * max), 1), RangesKt.coerceAtLeast(MathKt.roundToInt(page.getHeight() * max), 1), Bitmap.Config.ARGB_8888);
                            Intrinsics.checkNotNullExpressionValue(createBitmap, "createBitmap(...)");
                            try {
                                createBitmap.eraseColor(-1);
                                page.render(createBitmap, null, null, 1);
                                String text2 = ((Text) Tasks.await(client.process(InputImage.fromBitmap(createBitmap, 0)))).getText();
                                Intrinsics.checkNotNullExpressionValue(text2, "getText(...)");
                                arrayList.add(text2);
                                createBitmap.recycle();
                                Unit unit = Unit.INSTANCE;
                                AutoCloseableKt.closeFinally(pdfRenderer, null);
                                i = i2;
                            } finally {
                            }
                        } finally {
                        }
                    }
                    Unit unit2 = Unit.INSTANCE;
                    AutoCloseableKt.closeFinally(pdfRenderer, null);
                    Unit unit3 = Unit.INSTANCE;
                    CloseableKt.closeFinally(parcelFileDescriptor, null);
                    String joinToString$default = CollectionsKt.joinToString$default(arrayList, "\n", null, null, 0, null, null, 62, null);
                    if (StringsKt.isBlank(joinToString$default)) {
                        throw new IllegalArgumentException("没有识别到文字".toString());
                    }
                    return joinToString$default;
                } finally {
                }
            } finally {
            }
        } finally {
            client.close();
        }
    }
}
