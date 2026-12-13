package com.example.xie.workbench;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.BoxWithConstraintsKt;
import androidx.compose.foundation.layout.BoxWithConstraintsScope;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.FlowLayoutKt;
import androidx.compose.foundation.layout.FlowRowScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.relocation.BringIntoViewRequester;
import androidx.compose.foundation.relocation.BringIntoViewRequesterKt;
import androidx.compose.material3.AndroidMenu_androidKt;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.IconButtonColors;
import androidx.compose.material3.IconButtonDefaults;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.RadioButtonKt;
import androidx.compose.p000ui.Alignment;
import androidx.compose.p000ui.ComposedModifierKt;
import androidx.compose.p000ui.Modifier;
import androidx.compose.p000ui.draw.DrawModifierKt;
import androidx.compose.p000ui.geometry.CornerRadius;
import androidx.compose.p000ui.geometry.Offset;
import androidx.compose.p000ui.geometry.Size;
import androidx.compose.p000ui.graphics.AndroidCanvas_androidKt;
import androidx.compose.p000ui.graphics.Color;
import androidx.compose.p000ui.graphics.ColorKt;
import androidx.compose.p000ui.graphics.GraphicsLayerScope;
import androidx.compose.p000ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.p000ui.graphics.drawscope.DrawScope;
import androidx.compose.p000ui.graphics.drawscope.Stroke;
import androidx.compose.p000ui.layout.MeasurePolicy;
import androidx.compose.p000ui.node.ComposeUiNode;
import androidx.compose.p000ui.platform.CompositionLocalsKt;
import androidx.compose.p000ui.platform.TestTagKt;
import androidx.compose.p000ui.semantics.SemanticsModifierKt;
import androidx.compose.p000ui.semantics.SemanticsPropertiesKt;
import androidx.compose.p000ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.p000ui.text.style.TextAlign;
import androidx.compose.p000ui.unit.C0747Dp;
import androidx.compose.p000ui.unit.Density;
import androidx.compose.p000ui.unit.LayoutDirection;
import androidx.compose.p000ui.window.PopupProperties;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.example.xie.p003ui.theme.CloudColors;
import com.example.xie.workbench.WorkbenchState;
import com.example.xie.workbench.auth.FeedbackClient;
import com.example.xie.workbench.fondant.FondantPreviewKt;
import com.example.xie.workbench.fondant.FondantWorkspace;
import com.example.xie.workbench.lesson.LessonDocumentKt;
import com.example.xie.workbench.lesson.LessonElement;
import com.example.xie.workbench.lesson.LessonPage;
import com.example.xie.workbench.lesson.LessonPreviewKt;
import com.example.xie.workbench.localization.LocalizedUiKt;
import com.example.xie.workbench.localization.UiRuntime;
import com.example.xie.workbench.machine.MotionController;
import com.example.xie.workbench.table.TableRotationKt;
import com.example.xie.workbench.writing.InkBounds;
import com.example.xie.workbench.writing.NoteEditorKt;
import com.example.xie.workbench.writing.PathDocument;
import com.example.xie.workbench.writing.PathPreviewKt;
import com.example.xie.workbench.writing.PenPoint;
import com.example.xie.workbench.writing.WritingPage;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import org.bouncycastle.asn1.BERTags;
import org.bouncycastle.asn1.cmc.BodyPartID;
import org.bouncycastle.i18n.TextBundle;
import org.bouncycastle.pqc.crypto.crystals.kyber.KyberEngine;
import org.opencv.videoio.Videoio;

/* compiled from: EditorScreens.kt */
@Metadata(m443d1 = {"\u0000f\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0006\u001a\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003\u001a4\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0015\b\u0002\u0010\n\u001a\u000f\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000b¢\u0006\u0002\b\fH\u0007¢\u0006\u0002\u0010\r\u001a\u001d\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0010H\u0003¢\u0006\u0002\u0010\u0011\u001a\u0015\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0003¢\u0006\u0002\u0010\u0013\u001aS\u0010\u0014\u001a\u00020\u00052\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u001b2\u001c\u0010\u001c\u001a\u0018\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u00050\u001d¢\u0006\u0002\b\f¢\u0006\u0002\b\u001fH\u0003¢\u0006\u0002\u0010 \u001a\u001d\u0010!\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0003¢\u0006\u0002\u0010\"\u001a\u001d\u0010#\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0010H\u0003¢\u0006\u0002\u0010\u0011\u001aC\u0010$\u001a\u00020\u00052\u0006\u0010%\u001a\u00020\u00012\b\b\u0002\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010&\u001a\u00020'2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00050\u000bH\u0001¢\u0006\u0004\b(\u0010)\u001aK\u0010*\u001a\u00020\u00052\u0006\u0010%\u001a\u00020\u00012\b\b\u0002\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010&\u001a\u00020'2\b\b\u0002\u0010+\u001a\u00020'2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00050\u000bH\u0003¢\u0006\u0004\b,\u0010-\u001a\u001d\u0010.\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0003¢\u0006\u0002\u0010\"\u001aI\u0010/\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0016\u001a\u00020\u00172\n\b\u0002\u00100\u001a\u0004\u0018\u0001012\b\b\u0002\u00102\u001a\u00020\u00192\b\b\u0002\u00103\u001a\u00020\u00192\b\b\u0002\u00104\u001a\u00020\u0019H\u0007¢\u0006\u0002\u00105¨\u00066²\u0006\n\u00107\u001a\u00020\u0019X\u008a\u008e\u0002²\u0006\n\u00107\u001a\u00020\u0019X\u008a\u008e\u0002"}, m444d2 = {"measureLabel", "", "value", "", "EditorScreen", "", "state", "Lcom/example/xie/workbench/WorkbenchState;", "mode", "Lcom/example/xie/workbench/CreationMode;", "demoMenu", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "(Lcom/example/xie/workbench/WorkbenchState;Lcom/example/xie/workbench/CreationMode;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "PageRotationButton", "draft", "Lcom/example/xie/workbench/EditorDraft;", "(Lcom/example/xie/workbench/WorkbenchState;Lcom/example/xie/workbench/EditorDraft;Landroidx/compose/runtime/Composer;I)V", "CreationMenu", "(Lcom/example/xie/workbench/WorkbenchState;Landroidx/compose/runtime/Composer;I)V", "PreviewActionButton", "onClick", "modifier", "Landroidx/compose/ui/Modifier;", "enabled", "", "contentPadding", "Landroidx/compose/foundation/layout/PaddingValues;", "content", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/RowScope;", "Lkotlin/ExtensionFunctionType;", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/foundation/layout/PaddingValues;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "FondantToolbar", "(Lcom/example/xie/workbench/WorkbenchState;Lcom/example/xie/workbench/CreationMode;Landroidx/compose/runtime/Composer;I)V", "TextEditorToolbar", "EditorMenuButton", TextBundle.TEXT_ENTRY, "minimumWidth", "Landroidx/compose/ui/unit/Dp;", "EditorMenuButton-hGBTI10", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;ZFLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "PreviewPageButton", "horizontalPadding", "PreviewPageButton-nSlTg7c", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;ZFFLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "EditorHistoryActions", "PaperPreview", "runningProgress", "", "showRulers", "showCoordinates", "framed", "(Lcom/example/xie/workbench/EditorDraft;Landroidx/compose/ui/Modifier;Ljava/lang/Integer;ZZZLandroidx/compose/runtime/Composer;II)V", "app", "expanded"}, m445k = 2, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class EditorScreensKt {

    /* compiled from: EditorScreens.kt */
    @Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CreationMode.values().length];
            try {
                iArr[CreationMode.GRID.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CreationMode.FONDANT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CreationMode.NOTE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[CreationMode.LESSON.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[CreationMode.TABLE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    static final Unit CreationMenu$lambda$88(WorkbenchState workbenchState, int i, Composer composer, int i2) {
        CreationMenu(workbenchState, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit EditorHistoryActions$lambda$116(WorkbenchState workbenchState, CreationMode creationMode, int i, Composer composer, int i2) {
        EditorHistoryActions(workbenchState, creationMode, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit EditorMenuButton_hGBTI10$lambda$107(String str, Modifier modifier, boolean z, float f, Function0 function0, int i, int i2, Composer composer, int i3) {
        m8610EditorMenuButtonhGBTI10(str, modifier, z, f, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit EditorScreen$lambda$51(WorkbenchState workbenchState, CreationMode creationMode, Function2 function2, int i, int i2, Composer composer, int i3) {
        EditorScreen(workbenchState, creationMode, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit FondantToolbar$lambda$96(WorkbenchState workbenchState, CreationMode creationMode, int i, Composer composer, int i2) {
        FondantToolbar(workbenchState, creationMode, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit PageRotationButton$lambda$68(WorkbenchState workbenchState, EditorDraft editorDraft, int i, Composer composer, int i2) {
        PageRotationButton(workbenchState, editorDraft, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit PaperPreview$lambda$132(EditorDraft editorDraft, Modifier modifier, Integer num, boolean z, boolean z2, boolean z3, int i, int i2, Composer composer, int i3) {
        PaperPreview(editorDraft, modifier, num, z, z2, z3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit PreviewActionButton$lambda$89(Function0 function0, Modifier modifier, boolean z, PaddingValues paddingValues, Function3 function3, int i, int i2, Composer composer, int i3) {
        PreviewActionButton(function0, modifier, z, paddingValues, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit PreviewPageButton_nSlTg7c$lambda$109(String str, Modifier modifier, boolean z, float f, float f2, Function0 function0, int i, int i2, Composer composer, int i3) {
        m8611PreviewPageButtonnSlTg7c(str, modifier, z, f, f2, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit TextEditorToolbar$lambda$106(WorkbenchState workbenchState, EditorDraft editorDraft, int i, Composer composer, int i2) {
        TextEditorToolbar(workbenchState, editorDraft, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final String measureLabel(float f) {
        int i = (int) f;
        if (f == i) {
            return String.valueOf(i);
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String format = String.format(Locale.US, "%.1f", Arrays.copyOf(new Object[]{Float.valueOf(f)}, 1));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        return format;
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x0309  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0314  */
    /* JADX WARN: Removed duplicated region for block: B:93:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void EditorScreen(final com.example.xie.workbench.WorkbenchState r32, final com.example.xie.workbench.CreationMode r33, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r34, androidx.compose.runtime.Composer r35, final int r36, final int r37) {
        /*
            Method dump skipped, instructions count: 805
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.EditorScreensKt.EditorScreen(com.example.xie.workbench.WorkbenchState, com.example.xie.workbench.CreationMode, kotlin.jvm.functions.Function2, androidx.compose.runtime.Composer, int, int):void");
    }

    static final Unit EditorScreen$lambda$50(float f, final boolean z, boolean z2, final float f2, float f3, final float f4, final CreationMode creationMode, final WorkbenchState workbenchState, BringIntoViewRequester bringIntoViewRequester, float f5, final EditorDraft editorDraft, final boolean z3, final WorkbenchState.WritingResult writingResult, Function2 function2, final MutableState mutableState, final MutableState mutableState2, final MotionController motionController, final boolean z4, final LessonPage lessonPage, final PenPoint penPoint, final MutableState mutableState3, final InkBounds inkBounds, final String str, final int i, BoxWithConstraintsScope BoxWithConstraints, Composer composer, int i2) {
        int i3;
        float f6;
        char c;
        float m8163unboximpl;
        Modifier.Companion companion;
        int i4;
        Composer composer2;
        String str2;
        List<WritingPage> pages;
        WritingPage writingPage;
        Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
        ComposerKt.sourceInformation(composer, "C98@5001L10605:EditorScreens.kt#o00eoc");
        if ((i2 & 6) == 0) {
            i3 = i2 | (composer.changed(BoxWithConstraints) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if (!composer.shouldExecute((i3 & 19) != 18, i3 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1582788940, i3, -1, "com.example.xie.workbench.EditorScreen.<anonymous> (EditorScreens.kt:79)");
            }
            boolean z5 = C0747Dp.m8148compareTo0680j_4(BoxWithConstraints.mo1342getMaxHeightD9Ej5fM(), C0747Dp.m8149constructorimpl(560.0f)) < 0 || f > 1.3f;
            if (z) {
                f6 = ((C0747Dp) ComparisonsKt.minOf(C0747Dp.m8147boximpl(z2 ? f2 : C0747Dp.m8149constructorimpl(C0747Dp.m8149constructorimpl(96.0f) * f)), RangesKt.coerceAtLeast(C0747Dp.m8147boximpl(C0747Dp.m8149constructorimpl(C0747Dp.m8149constructorimpl(C0747Dp.m8149constructorimpl(BoxWithConstraints.mo1343getMaxWidthD9Ej5fM() - C0747Dp.m8149constructorimpl(2.0f * f3)) - C0747Dp.m8149constructorimpl(4.0f * f4)) / 3.0f)), C0747Dp.m8147boximpl(C0747Dp.m8149constructorimpl(0.0f))))).m8163unboximpl();
            } else {
                f6 = f2;
            }
            int i5 = WhenMappings.$EnumSwitchMapping$0[creationMode.ordinal()];
            if (i5 == 1) {
                c = 4;
                m8163unboximpl = ((C0747Dp) ComparisonsKt.minOf(C0747Dp.m8147boximpl(C0747Dp.m8149constructorimpl(350.0f)), RangesKt.coerceAtLeast(C0747Dp.m8147boximpl(C0747Dp.m8149constructorimpl(BoxWithConstraints.mo1342getMaxHeightD9Ej5fM() - C0747Dp.m8149constructorimpl(12.0f))), C0747Dp.m8147boximpl(C0747Dp.m8149constructorimpl(160.0f))))).m8163unboximpl();
            } else if (i5 == 2) {
                c = 4;
                m8163unboximpl = ((C0747Dp) ComparisonsKt.minOf(C0747Dp.m8147boximpl(C0747Dp.m8149constructorimpl(350.0f)), RangesKt.coerceAtLeast(C0747Dp.m8147boximpl(C0747Dp.m8149constructorimpl(BoxWithConstraints.mo1342getMaxHeightD9Ej5fM() - C0747Dp.m8149constructorimpl(12.0f))), C0747Dp.m8147boximpl(C0747Dp.m8149constructorimpl(220.0f))))).m8163unboximpl();
            } else {
                if (i5 != 3 && i5 != 4 && i5 != 5) {
                    throw new NoWhenBranchMatchedException();
                }
                m8163unboximpl = C0747Dp.m8149constructorimpl(350.0f);
                c = 4;
            }
            if (creationMode != CreationMode.GRID) {
                composer.startReplaceGroup(-1584590314);
            } else {
                composer.startReplaceGroup(-1579894806);
                ComposerKt.sourceInformation(composer, "91@4781L201,91@4738L244");
                Boolean valueOf = Boolean.valueOf(workbenchState.getGridPreviewRequested$app());
                ComposerKt.sourceInformationMarkerStart(composer, 641774069, "CC(remember):EditorScreens.kt#9igjgp");
                boolean changedInstance = composer.changedInstance(workbenchState) | composer.changed(z5) | composer.changedInstance(bringIntoViewRequester);
                EditorScreensKt$EditorScreen$1$1$1 rememberedValue = composer.rememberedValue();
                if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new EditorScreensKt$EditorScreen$1$1$1(workbenchState, z5, bringIntoViewRequester, null);
                    composer.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                EffectsKt.LaunchedEffect(valueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue, composer, 0);
            }
            composer.endReplaceGroup();
            Modifier testTag = TestTagKt.testTag(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), "editor_" + creationMode.name());
            if (z5) {
                composer.startReplaceGroup(641783761);
                ComposerKt.sourceInformation(composer, "98@5104L21");
                companion = ScrollKt.verticalScroll$default(Modifier.INSTANCE, ScrollKt.rememberScrollState(0, composer, 0, 1), false, null, false, 14, null);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(641785108);
                composer.endReplaceGroup();
                companion = Modifier.INSTANCE;
            }
            Modifier m1451paddingqDBjuR0$default = PaddingKt.m1451paddingqDBjuR0$default(PaddingKt.m1449paddingVpY3zN4$default(testTag.then(companion), f3, 0.0f, 2, null), 0.0f, C0747Dp.m8149constructorimpl(8.0f), 0.0f, f5, 5, null);
            Arrangement.HorizontalOrVertical m1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C0747Dp.m8149constructorimpl(10.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(m1317spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer, 6);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, m1451paddingqDBjuR0$default);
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
            ComposerKt.sourceInformationMarkerStart(composer, 1531261930, "C100@5301L414,114@6338L25,115@6376L6932,203@13790L23,205@14026L1570,203@13706L1890:EditorScreens.kt#o00eoc");
            Modifier testTag2 = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "creation_header");
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical m1317spacedBy0680j_42 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C0747Dp.m8149constructorimpl(4.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(m1317spacedBy0680j_42, centerVertically, composer, 54);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer, testTag2);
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
            ComposerKt.sourceInformationMarkerStart(composer, -1406289077, "C102@5491L174,105@5682L19:EditorScreens.kt#o00eoc");
            Modifier weight$default = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier3 = ComposedModifierKt.materializeModifier(composer, weight$default);
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            boolean z6 = z5;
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
            Updater.m4644setimpl(m4636constructorimpl3, maybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(m4636constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(m4636constructorimpl3, Integer.valueOf(hashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(m4636constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(m4636constructorimpl3, materializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 710131274, "C103@5601L46,103@5538L109:EditorScreens.kt#o00eoc");
            String[] strArr = new String[5];
            strArr[0] = "笔记";
            strArr[1] = "格子";
            strArr[2] = "教案";
            strArr[3] = "表格";
            strArr[c] = "翻糖";
            List listOf = CollectionsKt.listOf((Object[]) strArr);
            int ordinal = creationMode.ordinal();
            ComposerKt.sourceInformationMarkerStart(composer, 715646074, "CC(remember):EditorScreens.kt#9igjgp");
            boolean changedInstance2 = composer.changedInstance(workbenchState);
            Object rememberedValue2 = composer.rememberedValue();
            if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function1() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda22
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return EditorScreensKt.m112xd15149db(WorkbenchState.this, ((Integer) obj).intValue());
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.SegmentBar(listOf, ordinal, false, (Function1) rememberedValue2, composer, 6, 4);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            CreationMenu(workbenchState, composer, 0);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (creationMode != CreationMode.FONDANT) {
                composer.startReplaceGroup(1531402049);
                ComposerKt.sourceInformation(composer, "108@5780L31");
                TextEditorToolbar(workbenchState, editorDraft, composer, 0);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-1058976419);
                ComposerKt.sourceInformation(composer, "109@5831L27");
                FondantToolbar(workbenchState, creationMode, composer, 0);
                composer.endReplaceGroup();
            }
            if (!workbenchState.getPathsEnabled() || creationMode == CreationMode.FONDANT || z3) {
                i4 = 1525683200;
                composer2 = composer;
                composer2.startReplaceGroup(1525683200);
            } else {
                composer.startReplaceGroup(1531577819);
                ComposerKt.sourceInformation(composer, "111@5965L28,111@5954L133");
                ComposerKt.sourceInformationMarkerStart(composer, -1058972130, "CC(remember):EditorScreens.kt#9igjgp");
                boolean changedInstance3 = composer.changedInstance(workbenchState) | composer.changed(creationMode.ordinal());
                Object rememberedValue3 = composer.rememberedValue();
                if (changedInstance3 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue3 = new Function0() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda33
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return EditorScreensKt.EditorScreen$lambda$50$lambda$49$lambda$13$lambda$12(WorkbenchState.this, creationMode);
                        }
                    };
                    composer.updateRememberedValue(rememberedValue3);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                i4 = 1525683200;
                ButtonKt.TextButton((Function0) rememberedValue3, TestTagKt.testTag(Modifier.INSTANCE, "use_real_font"), false, null, null, null, null, null, null, ComposableSingletons$EditorScreensKt.INSTANCE.m8585getLambda$661019183$app(), composer, 805306416, Videoio.CAP_PROP_XI_DEBOUNCE_T0);
                composer2 = composer;
            }
            composer2.endReplaceGroup();
            if (creationMode.isPageEditor()) {
                composer2.startReplaceGroup(-1058966620);
                ComposerKt.sourceInformation(composer2, "113@6137L34");
                LessonPreviewKt.LessonPreviewActions(workbenchState, editorDraft, composer2, 0);
            } else {
                composer2.startReplaceGroup(i4);
            }
            composer2.endReplaceGroup();
            Modifier bringIntoViewRequester2 = BringIntoViewRequesterKt.bringIntoViewRequester(NoteDemoControlsKt.noteDemoTarget(TestTagKt.testTag(z6 ? SizeKt.m1479height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), m8163unboximpl) : ColumnScope.weight$default(columnScopeInstance, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 1.0f, false, 2, null), "creation_preview"), "preview", composer2, 48), bringIntoViewRequester);
            ComposerKt.sourceInformationMarkerStart(composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap4 = composer2.getCurrentCompositionLocalMap();
            Modifier materializeModifier4 = ComposedModifierKt.materializeModifier(composer2, bringIntoViewRequester2);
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
            Updater.m4644setimpl(m4636constructorimpl4, maybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(m4636constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(m4636constructorimpl4, Integer.valueOf(hashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(m4636constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(m4636constructorimpl4, materializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer2, -48646651, "C118@6719L4905,178@11626L1575,116@6456L6745:EditorScreens.kt#o00eoc");
            final float f7 = f6;
            Composer composer3 = composer;
            PreviewViewportKt.m8617ZoomablePreviewFU0evQE((PreviewViewportState) MapsKt.getValue(workbenchState.getPreviewViewports$app(), creationMode), SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), (!z || workbenchState.getFondantEnabled()) ? CloudColors.INSTANCE.m8549getBackground0d7_KjU() : CloudColors.INSTANCE.m8553getFondant0d7_KjU(), z && workbenchState.getFondantSelecting(), ComposableLambdaKt.rememberComposableLambda(-1542300803, true, new Function3() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda44
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return EditorScreensKt.EditorScreen$lambda$50$lambda$49$lambda$36$lambda$32(f7, f2, f4, creationMode, workbenchState, editorDraft, writingResult, mutableState, mutableState2, z, motionController, z4, lessonPage, penPoint, mutableState3, inkBounds, str, (BoxScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer3, 54), ComposableLambdaKt.rememberComposableLambda(1923017500, true, new Function3() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda53
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return EditorScreensKt.EditorScreen$lambda$50$lambda$49$lambda$36$lambda$34(z, workbenchState, editorDraft, writingResult, f7, f4, z3, creationMode, mutableState, mutableState2, penPoint, mutableState3, (BoxScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer3, 54), composer3, 221232, 0);
            if (function2 != null) {
                composer3.startReplaceGroup(968472382);
                ComposerKt.sourceInformation(composer3, "195@13240L54");
                Modifier align = boxScopeInstance2.align(Modifier.INSTANCE, Alignment.INSTANCE.getTopStart());
                ComposerKt.sourceInformationMarkerStart(composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy maybeCachedBoxMeasurePolicy3 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int hashCode5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                CompositionLocalMap currentCompositionLocalMap5 = composer3.getCurrentCompositionLocalMap();
                Modifier materializeModifier5 = ComposedModifierKt.materializeModifier(composer3, align);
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
                Composer m4636constructorimpl5 = Updater.m4636constructorimpl(composer3);
                Updater.m4644setimpl(m4636constructorimpl5, maybeCachedBoxMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4644setimpl(m4636constructorimpl5, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4640initimpl(m4636constructorimpl5, Integer.valueOf(hashCode5), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4642reconcileimpl(m4636constructorimpl5, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4644setimpl(m4636constructorimpl5, materializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer3, 682847984, "C195@13282L10:EditorScreens.kt#o00eoc");
                function2.invoke(composer3, 0);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
            } else {
                composer3.startReplaceGroup(-55263974);
            }
            composer3.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            if (z3) {
                composer3.startReplaceGroup(1538918805);
                ComposerKt.sourceInformation(composer3, "");
                PathDocument document = writingResult != null ? writingResult.getDocument() : null;
                if (document == null || (pages = document.getPages()) == null || (writingPage = (WritingPage) CollectionsKt.getOrNull(pages, editorDraft.getPage())) == null || (str2 = writingPage.getMissingCharacters()) == null) {
                    String missingCharacters = document != null ? document.getMissingCharacters() : null;
                    str2 = missingCharacters == null ? "" : missingCharacters;
                }
                if (str2.length() > 0) {
                    composer3.startReplaceGroup(1539128830);
                    ComposerKt.sourceInformation(composer3, "201@13599L10,201@13549L130");
                    LocalizedUiKt.m8673UiTextIbK3jfQ("缺字：" + StringsKt.take(str2, 50), TestTagKt.testTag(Modifier.INSTANCE, "path_status"), CloudColors.INSTANCE.m8561getOrangeInk0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer3, MaterialTheme.$stable).getBodySmall(), false, composer, Videoio.CAP_PROP_XI_DECIMATION_VERTICAL, 0, 196600);
                    composer3 = composer;
                } else {
                    composer3.startReplaceGroup(1525683200);
                }
                composer3.endReplaceGroup();
            } else {
                composer3.startReplaceGroup(1525683200);
            }
            composer3.endReplaceGroup();
            FlowLayoutKt.FlowRow(NoteDemoControlsKt.noteDemoTarget(TestTagKt.testTag(SizeKt.m1481heightInVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), C0747Dp.m8149constructorimpl(48.0f), 0.0f, 2, null), "preview_pagination"), "pages", composer3, 54), Arrangement.INSTANCE.m1318spacedByD5KLDUw((z || creationMode.isPageEditor()) ? C0747Dp.m8149constructorimpl(8.0f) : C0747Dp.m8149constructorimpl(12.0f), Alignment.INSTANCE.getCenterHorizontally()), null, Alignment.INSTANCE.getCenterVertically(), 0, 0, ComposableLambdaKt.rememberComposableLambda(1824624551, true, new Function3() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda54
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return EditorScreensKt.EditorScreen$lambda$50$lambda$49$lambda$48(CreationMode.this, editorDraft, i, z, workbenchState, (FlowRowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer3, 54), composer3, 1575936, 52);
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

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: EditorScreen$lambda$50$lambda$49$lambda$11$lambda$10$lambda$9$lambda$8 */
    static final Unit m112xd15149db(WorkbenchState workbenchState, int i) {
        workbenchState.openEditor((CreationMode) CreationMode.getEntries().get(i));
        return Unit.INSTANCE;
    }

    static final Unit EditorScreen$lambda$50$lambda$49$lambda$13$lambda$12(WorkbenchState workbenchState, CreationMode creationMode) {
        workbenchState.useBundledFont(creationMode);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:62:0x03e6, code lost:
    
        if (r46 != false) goto L108;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x042a, code lost:
    
        if (r47.getCanResume() == true) goto L128;
     */
    /* JADX WARN: Removed duplicated region for block: B:101:0x04e3  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0536  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0542  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0594  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x05a6  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x05e5  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x064c  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0659  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x064e  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x05f2  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x05ab  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0599  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0546  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x04e8  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x06b2  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x06cf  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x06ec  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x06e0  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x06c3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static final kotlin.Unit EditorScreen$lambda$50$lambda$49$lambda$36$lambda$32(float r37, float r38, float r39, final com.example.xie.workbench.CreationMode r40, final com.example.xie.workbench.WorkbenchState r41, com.example.xie.workbench.EditorDraft r42, com.example.xie.workbench.WorkbenchState.WritingResult r43, androidx.compose.runtime.MutableState r44, androidx.compose.runtime.MutableState r45, final boolean r46, com.example.xie.workbench.machine.MotionController r47, boolean r48, final com.example.xie.workbench.lesson.LessonPage r49, com.example.xie.workbench.writing.PenPoint r50, final androidx.compose.runtime.MutableState r51, final com.example.xie.workbench.writing.InkBounds r52, final java.lang.String r53, androidx.compose.foundation.layout.BoxScope r54, androidx.compose.runtime.Composer r55, int r56) {
        /*
            Method dump skipped, instructions count: 1783
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.EditorScreensKt.EditorScreen$lambda$50$lambda$49$lambda$36$lambda$32(float, float, float, com.example.xie.workbench.CreationMode, com.example.xie.workbench.WorkbenchState, com.example.xie.workbench.EditorDraft, com.example.xie.workbench.WorkbenchState$WritingResult, androidx.compose.runtime.MutableState, androidx.compose.runtime.MutableState, boolean, com.example.xie.workbench.machine.MotionController, boolean, com.example.xie.workbench.lesson.LessonPage, com.example.xie.workbench.writing.PenPoint, androidx.compose.runtime.MutableState, com.example.xie.workbench.writing.InkBounds, java.lang.String, androidx.compose.foundation.layout.BoxScope, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    /* renamed from: EditorScreen$lambda$50$lambda$49$lambda$36$lambda$32$lambda$25$lambda$18$lambda$15$lambda$14 */
    static final Unit m113x38521f74(WorkbenchState workbenchState, CreationMode creationMode) {
        workbenchState.selectText(creationMode, CollectionsKt.emptyList());
        return Unit.INSTANCE;
    }

    /* renamed from: EditorScreen$lambda$50$lambda$49$lambda$36$lambda$32$lambda$25$lambda$18$lambda$17 */
    static final Unit m114xe42b3cfa(List list, RowScope TextButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
        ComposerKt.sourceInformation(composer, "C131@7841L10,131@7773L90:EditorScreens.kt#o00eoc");
        int i2 = 0;
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1743691135, i, -1, "com.example.xie.workbench.EditorScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (EditorScreens.kt:131)");
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                i2 += CollectionsKt.count((IntRange) it.next());
            }
            LocalizedUiKt.m8673UiTextIbK3jfQ("已选 " + i2 + " 字 · 取消", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getLabelSmall(), false, composer, 0, 0, 196606);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* renamed from: EditorScreen$lambda$50$lambda$49$lambda$36$lambda$32$lambda$25$lambda$20$lambda$19 */
    static final Unit m115x44b74c53(boolean z, WorkbenchState workbenchState) {
        if (z) {
            workbenchState.refreshFondant();
        } else {
            workbenchState.rerollCharacterEffects();
        }
        return Unit.INSTANCE;
    }

    /* renamed from: EditorScreen$lambda$50$lambda$49$lambda$36$lambda$32$lambda$25$lambda$22$lambda$21 */
    static final Unit m116x6e80b1ec(WorkbenchState workbenchState) {
        WorkbenchState.prepareBoundaryPreview$default(workbenchState, null, 1, null);
        return Unit.INSTANCE;
    }

    /* renamed from: EditorScreen$lambda$50$lambda$49$lambda$36$lambda$32$lambda$25$lambda$24$lambda$23 */
    static final Unit m117x984a1770(WorkbenchState workbenchState) {
        workbenchState.requestWriting();
        return Unit.INSTANCE;
    }

    /* renamed from: EditorScreen$lambda$50$lambda$49$lambda$36$lambda$32$lambda$31$lambda$27$lambda$26 */
    static final Unit m118xab1a1451(PreviewViewportState previewViewportState, GraphicsLayerScope graphicsLayer) {
        Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
        graphicsLayer.setScaleX(previewViewportState.getZoom());
        graphicsLayer.setScaleY(previewViewportState.getZoom());
        graphicsLayer.setTranslationX(Float.intBitsToFloat((int) (previewViewportState.m8621getPanF1C5BW0() >> 32)));
        graphicsLayer.setTranslationY(Float.intBitsToFloat((int) (previewViewportState.m8621getPanF1C5BW0() & BodyPartID.bodyIdMax)));
        return Unit.INSTANCE;
    }

    static final Unit EditorScreen$lambda$50$lambda$49$lambda$36$lambda$34(boolean z, WorkbenchState workbenchState, EditorDraft editorDraft, WorkbenchState.WritingResult writingResult, float f, float f2, boolean z2, CreationMode creationMode, MutableState mutableState, MutableState mutableState2, PenPoint penPoint, MutableState mutableState3, BoxScope ZoomablePreview, Composer composer, int i) {
        Composer composer2;
        Bitmap noteBackground;
        Bitmap bitmap;
        WorkbenchState workbenchState2;
        EditorDraft editorDraft2;
        float height;
        float width;
        Intrinsics.checkNotNullParameter(ZoomablePreview, "$this$ZoomablePreview");
        ComposerKt.sourceInformation(composer, "C:EditorScreens.kt#o00eoc");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1923017500, i, -1, "com.example.xie.workbench.EditorScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (EditorScreens.kt:179)");
            }
            if (z && workbenchState.getFondantEnabled()) {
                composer.startReplaceGroup(1183882150);
                ComposerKt.sourceInformation(composer, "179@11682L138");
                FondantPreviewKt.m8629FondantPreview3xixttE(workbenchState, editorDraft, writingResult != null ? writingResult.getDocument() : null, writingResult != null ? writingResult.getError() : null, C0747Dp.m8149constructorimpl(C0747Dp.m8149constructorimpl(3.0f * f) + C0747Dp.m8149constructorimpl(4.0f * f2)), composer, 0);
                composer2 = composer;
                composer2.endReplaceGroup();
            } else if (z2) {
                composer.startReplaceGroup(1183887879);
                ComposerKt.sourceInformation(composer, "181@11855L331");
                PathDocument document = writingResult != null ? writingResult.getDocument() : null;
                String error = writingResult != null ? writingResult.getError() : null;
                Modifier fillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                if (creationMode.isPageEditor()) {
                    composer.startReplaceGroup(1183892950);
                    ComposerKt.sourceInformation(composer, "181@12022L58");
                    noteBackground = LessonPreviewKt.lessonBackground(editorDraft.getLesson().page(editorDraft.getPage()).getBackground(), composer, 0);
                    composer.endReplaceGroup();
                } else {
                    composer.startReplaceGroup(1183895611);
                    composer.endReplaceGroup();
                    noteBackground = workbenchState.getNoteBackground();
                    if (creationMode != CreationMode.NOTE) {
                        bitmap = null;
                        PathPreviewKt.RealPathPreview(editorDraft, document, error, fillMaxSize$default, true, true, false, bitmap, workbenchState.getNoteBackgroundDarkness(), composer, 1797120, 0);
                        composer2 = composer;
                        composer2.endReplaceGroup();
                    }
                }
                bitmap = noteBackground;
                PathPreviewKt.RealPathPreview(editorDraft, document, error, fillMaxSize$default, true, true, false, bitmap, workbenchState.getNoteBackgroundDarkness(), composer, 1797120, 0);
                composer2 = composer;
                composer2.endReplaceGroup();
            } else {
                composer.startReplaceGroup(1183899073);
                ComposerKt.sourceInformation(composer, "182@12212L101");
                PaperPreview(editorDraft, SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), null, true, true, false, composer, 224304, 4);
                composer2 = composer;
                composer2.endReplaceGroup();
            }
            if (creationMode.isPageEditor()) {
                composer2.startReplaceGroup(1183903693);
                ComposerKt.sourceInformation(composer2, "183@12357L81");
                LessonPreviewKt.m8670LessonPreviewOverlayM8183LM(workbenchState, editorDraft, (LessonElement) mutableState.getValue(), (Offset) mutableState2.getValue(), composer2, 0, 0);
                composer2.endReplaceGroup();
                workbenchState2 = workbenchState;
                editorDraft2 = editorDraft;
            } else {
                if (z) {
                    workbenchState2 = workbenchState;
                    editorDraft2 = editorDraft;
                    composer2.startReplaceGroup(-1965952826);
                } else {
                    composer2.startReplaceGroup(1183907534);
                    ComposerKt.sourceInformation(composer2, "184@12478L50");
                    workbenchState2 = workbenchState;
                    editorDraft2 = editorDraft;
                    NoteEditorKt.TextPreviewSelection(workbenchState2, editorDraft2, writingResult != null ? writingResult.getDocument() : null, composer2, 0);
                }
                composer2.endReplaceGroup();
            }
            PathDocument document2 = writingResult != null ? writingResult.getDocument() : null;
            if (creationMode == CreationMode.FONDANT && workbenchState2.getFondantSelecting()) {
                composer2.startReplaceGroup(-1965952826);
                composer2.endReplaceGroup();
            } else {
                composer2.startReplaceGroup(-1953373057);
                ComposerKt.sourceInformation(composer2, "189@12814L347");
                PageParameters parameters = editorDraft2.getParameters();
                boolean z3 = parameters.getRotation() == 90 || parameters.getRotation() == 270;
                if (document2 != null) {
                    height = document2.getPaperWidthMm();
                } else {
                    height = z3 ? parameters.getHeight() : parameters.getWidth();
                }
                if (document2 != null) {
                    width = document2.getPaperHeightMm();
                } else {
                    width = z3 ? parameters.getWidth() : parameters.getHeight();
                }
                PreviewCoordinatesKt.m8615PreviewCoordinateControlIh1dARg(workbenchState2, height, width, null, penPoint, false, false, false, mutableState3, 0L, null, null, composer, 12779520, 0, 3656);
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit EditorScreen$lambda$50$lambda$49$lambda$48(final CreationMode creationMode, EditorDraft editorDraft, int i, boolean z, final WorkbenchState workbenchState, FlowRowScope FlowRow, Composer composer, int i2) {
        boolean z2;
        int i3;
        int i4;
        String str;
        int i5;
        boolean z3;
        Composer composer2;
        Intrinsics.checkNotNullParameter(FlowRow, "$this$FlowRow");
        ComposerKt.sourceInformation(composer, "C211@14514L25,211@14599L150,211@14455L294,215@15336L25,215@15432L150,215@15281L301:EditorScreens.kt#o00eoc");
        if (!composer.shouldExecute((i2 & 17) != 16, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1824624551, i2, -1, "com.example.xie.workbench.EditorScreen.<anonymous>.<anonymous>.<anonymous> (EditorScreens.kt:206)");
            }
            final int sourcePage = creationMode == CreationMode.FONDANT ? editorDraft.getFondant().getSourcePage() : editorDraft.getPage();
            final int pageCount = creationMode == CreationMode.FONDANT ? editorDraft.getFondant().getPageCount() : i;
            float m8149constructorimpl = C0747Dp.m8149constructorimpl(creationMode.isPageEditor() ? 64.0f : 76.0f);
            if (z) {
                composer.startReplaceGroup(1117546724);
                ComposerKt.sourceInformation(composer, "209@14337L29");
                FondantPreviewKt.FondantSelectionButton(workbenchState, composer, 0);
            } else {
                composer.startReplaceGroup(269985883);
            }
            composer.endReplaceGroup();
            if (creationMode.isPageEditor()) {
                composer.startReplaceGroup(1117548935);
                ComposerKt.sourceInformation(composer, "210@14406L32");
                PageRotationButton(workbenchState, editorDraft, composer, 0);
            } else {
                composer.startReplaceGroup(269985883);
            }
            composer.endReplaceGroup();
            Modifier noteDemoTarget = NoteDemoControlsKt.noteDemoTarget(TestTagKt.testTag(Modifier.INSTANCE, "previous_page"), "PDF 上一页", composer, 54);
            boolean z4 = sourcePage > 0;
            ComposerKt.sourceInformationMarkerStart(composer, 1117555229, "CC(remember):EditorScreens.kt#9igjgp");
            CreationMode creationMode2 = creationMode;
            boolean changed = composer.changed(creationMode2.ordinal()) | composer.changedInstance(workbenchState);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda46
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return EditorScreensKt.EditorScreen$lambda$50$lambda$49$lambda$48$lambda$40$lambda$39(CreationMode.this, workbenchState);
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            m8611PreviewPageButtonnSlTg7c("上一页", noteDemoTarget, z4, m8149constructorimpl, 0.0f, (Function0) rememberedValue, composer, 6, 16);
            if (creationMode == CreationMode.FONDANT) {
                z2 = true;
                i3 = 54;
                int i6 = pageCount;
                composer.startReplaceGroup(284903889);
                ComposerKt.sourceInformation(composer, "213@15126L24,214@15194L10,213@15030L234");
                i4 = sourcePage;
                str = "CC(remember):EditorScreens.kt#9igjgp";
                i5 = i6;
                z3 = false;
                LocalizedUiKt.m8673UiTextIbK3jfQ((sourcePage + 1) + " / " + i6, NoteDemoControlsKt.noteDemoTarget(TestTagKt.testTag(SizeKt.m1500widthInVpY3zN4$default(Modifier.INSTANCE, C0747Dp.m8149constructorimpl(44.0f), 0.0f, 2, null), "page_indicator"), "PDF 页码", composer, 54), CloudColors.INSTANCE.m8559getMuted0d7_KjU(), 0L, null, null, null, 0L, null, TextAlign.m8020boximpl(TextAlign.INSTANCE.m8027getCentere0LSkKk()), 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getLabelMedium(), false, composer, KyberEngine.KyberPolyBytes, 0, 196088);
                composer2 = composer;
                composer2.endReplaceGroup();
            } else {
                composer.startReplaceGroup(1117561595);
                ComposerKt.sourceInformation(composer, "212@14807L126,212@14969L39,212@14796L212");
                ComposerKt.sourceInformationMarkerStart(composer, 1117561861, "CC(remember):EditorScreens.kt#9igjgp");
                boolean changedInstance = composer.changedInstance(workbenchState) | composer.changed(creationMode2.ordinal());
                Object rememberedValue2 = composer.rememberedValue();
                if (changedInstance || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue2 = new Function0() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda47
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return EditorScreensKt.EditorScreen$lambda$50$lambda$49$lambda$48$lambda$42$lambda$41(WorkbenchState.this, creationMode);
                        }
                    };
                    composer.updateRememberedValue(rememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                z2 = true;
                i3 = 54;
                ButtonKt.TextButton((Function0) rememberedValue2, TestTagKt.testTag(Modifier.INSTANCE, "page_indicator"), false, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1771160457, true, new Function3() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda48
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return EditorScreensKt.EditorScreen$lambda$50$lambda$49$lambda$48$lambda$43(sourcePage, pageCount, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composer, 54), composer, 805306416, Videoio.CAP_PROP_XI_DEBOUNCE_T0);
                composer2 = composer;
                composer2.endReplaceGroup();
                i4 = sourcePage;
                i5 = pageCount;
                str = "CC(remember):EditorScreens.kt#9igjgp";
                z3 = false;
            }
            Modifier noteDemoTarget2 = NoteDemoControlsKt.noteDemoTarget(TestTagKt.testTag(Modifier.INSTANCE, "next_page"), "PDF 下一页", composer2, i3);
            boolean z5 = i4 < i5 + (-1) ? z2 : z3;
            ComposerKt.sourceInformationMarkerStart(composer2, 1117581885, str);
            boolean changed2 = composer2.changed(creationMode2.ordinal()) | composer2.changedInstance(workbenchState);
            Object rememberedValue3 = composer2.rememberedValue();
            if (changed2 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function0() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda49
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return EditorScreensKt.EditorScreen$lambda$50$lambda$49$lambda$48$lambda$47$lambda$46(CreationMode.this, workbenchState);
                    }
                };
                composer2.updateRememberedValue(rememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            m8611PreviewPageButtonnSlTg7c("下一页", noteDemoTarget2, z5, m8149constructorimpl, 0.0f, (Function0) rememberedValue3, composer, 6, 16);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit EditorScreen$lambda$50$lambda$49$lambda$48$lambda$40$lambda$39(CreationMode creationMode, WorkbenchState workbenchState) {
        if (creationMode == CreationMode.FONDANT) {
            workbenchState.updateFondant(new Function1() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return EditorScreensKt.m120x97b9e2d9((FondantWorkspace) obj);
                }
            });
        } else {
            workbenchState.updateDraft(creationMode, new Function1() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda14
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return EditorScreensKt.m121x97b9e2da((EditorDraft) obj);
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* renamed from: EditorScreen$lambda$50$lambda$49$lambda$48$lambda$40$lambda$39$lambda$37 */
    static final FondantWorkspace m120x97b9e2d9(FondantWorkspace it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return FondantWorkspace.copy$default(it, null, null, false, it.getSourcePage() - 1, 0, false, null, null, 0.0f, 0.0f, false, null, 0, 0, 0.0f, 0.0f, 0.0f, false, false, null, null, 0.0f, 0.0f, false, 0.0f, 33554423, null);
    }

    /* renamed from: EditorScreen$lambda$50$lambda$49$lambda$48$lambda$40$lambda$39$lambda$38 */
    static final EditorDraft m121x97b9e2da(EditorDraft it) {
        EditorDraft copy;
        Intrinsics.checkNotNullParameter(it, "it");
        copy = it.copy((r29 & 1) != 0 ? it.mode : null, (r29 & 2) != 0 ? it.text : null, (r29 & 4) != 0 ? it.parameters : null, (r29 & 8) != 0 ? it.page : it.getPage() - 1, (r29 & 16) != 0 ? it.asset : null, (r29 & 32) != 0 ? it.fontChoices : null, (r29 & 64) != 0 ? it.saved : false, (r29 & 128) != 0 ? it.desktopExtensions : null, (r29 & 256) != 0 ? it.writingEffects : null, (r29 & 512) != 0 ? it.baselineOverrides : null, (r29 & 1024) != 0 ? it.fondant : null, (r29 & 2048) != 0 ? it.grid : null, (r29 & 4096) != 0 ? it.note : null, (r29 & 8192) != 0 ? it.lesson : null);
        return copy;
    }

    static final Unit EditorScreen$lambda$50$lambda$49$lambda$48$lambda$42$lambda$41(WorkbenchState workbenchState, CreationMode creationMode) {
        int i = WhenMappings.$EnumSwitchMapping$0[creationMode.ordinal()];
        workbenchState.setSheet(i != 3 ? (i == 4 || i == 5) ? "lessonPages" : "gridPage" : "notePage");
        return Unit.INSTANCE;
    }

    static final Unit EditorScreen$lambda$50$lambda$49$lambda$48$lambda$43(int i, int i2, RowScope TextButton, Composer composer, int i3) {
        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
        ComposerKt.sourceInformation(composer, "C212@14970L37:EditorScreens.kt#o00eoc");
        if (composer.shouldExecute((i3 & 17) != 16, i3 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1771160457, i3, -1, "com.example.xie.workbench.EditorScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (EditorScreens.kt:212)");
            }
            LocalizedUiKt.m8673UiTextIbK3jfQ((i + 1) + " / " + i2, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit EditorScreen$lambda$50$lambda$49$lambda$48$lambda$47$lambda$46(CreationMode creationMode, WorkbenchState workbenchState) {
        if (creationMode == CreationMode.FONDANT) {
            workbenchState.updateFondant(new Function1() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return EditorScreensKt.m122x38ec2698((FondantWorkspace) obj);
                }
            });
        } else {
            workbenchState.updateDraft(creationMode, new Function1() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return EditorScreensKt.m123x38ec2699((EditorDraft) obj);
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* renamed from: EditorScreen$lambda$50$lambda$49$lambda$48$lambda$47$lambda$46$lambda$44 */
    static final FondantWorkspace m122x38ec2698(FondantWorkspace it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return FondantWorkspace.copy$default(it, null, null, false, it.getSourcePage() + 1, 0, false, null, null, 0.0f, 0.0f, false, null, 0, 0, 0.0f, 0.0f, 0.0f, false, false, null, null, 0.0f, 0.0f, false, 0.0f, 33554423, null);
    }

    /* renamed from: EditorScreen$lambda$50$lambda$49$lambda$48$lambda$47$lambda$46$lambda$45 */
    static final EditorDraft m123x38ec2699(EditorDraft it) {
        EditorDraft copy;
        Intrinsics.checkNotNullParameter(it, "it");
        copy = it.copy((r29 & 1) != 0 ? it.mode : null, (r29 & 2) != 0 ? it.text : null, (r29 & 4) != 0 ? it.parameters : null, (r29 & 8) != 0 ? it.page : it.getPage() + 1, (r29 & 16) != 0 ? it.asset : null, (r29 & 32) != 0 ? it.fontChoices : null, (r29 & 64) != 0 ? it.saved : false, (r29 & 128) != 0 ? it.desktopExtensions : null, (r29 & 256) != 0 ? it.writingEffects : null, (r29 & 512) != 0 ? it.baselineOverrides : null, (r29 & 1024) != 0 ? it.fondant : null, (r29 & 2048) != 0 ? it.grid : null, (r29 & 4096) != 0 ? it.note : null, (r29 & 8192) != 0 ? it.lesson : null);
        return copy;
    }

    private static final void PageRotationButton(final WorkbenchState workbenchState, final EditorDraft editorDraft, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Composer startRestartGroup = composer.startRestartGroup(-1269602085);
        ComposerKt.sourceInformation(startRestartGroup, "C(PageRotationButton)N(state,draft)225@15825L70,226@15900L687:EditorScreens.kt#o00eoc");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(workbenchState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changedInstance(editorDraft) ? 32 : 16;
        }
        if (!startRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1269602085, i2, -1, "com.example.xie.workbench.PageRotationButton (EditorScreens.kt:222)");
            }
            final LessonPage page = editorDraft.getLesson().page(editorDraft.getPage());
            String lowerCase = editorDraft.getMode().name().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            final String str = lowerCase + "_rotation";
            CreationMode mode = editorDraft.getMode();
            Object id = page.getId();
            int rotation = page.getRotation();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -316884863, "CC(remember):EditorScreens.kt#9igjgp");
            boolean changed = startRestartGroup.changed(mode.ordinal()) | startRestartGroup.changed(id) | startRestartGroup.changed(rotation);
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            final MutableState mutableState = (MutableState) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, companion);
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
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1454679341, "C227@15960L20,228@16078L19,227@15914L183,229@16129L20,229@16151L430,229@16106L475:EditorScreens.kt#o00eoc");
            Modifier noteDemoTarget = NoteDemoControlsKt.noteDemoTarget(TestTagKt.testTag(Modifier.INSTANCE, str), "旋转", startRestartGroup, 48);
            boolean canEditCoordinates = workbenchState.getCanEditCoordinates();
            float m8149constructorimpl = C0747Dp.m8149constructorimpl(56.0f);
            float m8149constructorimpl2 = C0747Dp.m8149constructorimpl(4.0f);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 91626792, "CC(remember):EditorScreens.kt#9igjgp");
            boolean changed2 = startRestartGroup.changed(mutableState);
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (changed2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda15
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return EditorScreensKt.PageRotationButton$lambda$67$lambda$56$lambda$55(MutableState.this);
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            m8611PreviewPageButtonnSlTg7c("旋转", noteDemoTarget, canEditCoordinates, m8149constructorimpl, m8149constructorimpl2, (Function0) rememberedValue2, startRestartGroup, 27654, 0);
            boolean PageRotationButton$lambda$53 = PageRotationButton$lambda$53(mutableState);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 91628425, "CC(remember):EditorScreens.kt#9igjgp");
            boolean changed3 = startRestartGroup.changed(mutableState);
            Object rememberedValue3 = startRestartGroup.rememberedValue();
            if (changed3 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function0() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda16
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return EditorScreensKt.PageRotationButton$lambda$67$lambda$58$lambda$57(MutableState.this);
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            composer2 = startRestartGroup;
            AndroidMenu_androidKt.m2337DropdownMenuIlH_yew(PageRotationButton$lambda$53, (Function0) rememberedValue3, null, 0L, null, null, null, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-1152534320, true, new Function3() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda17
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return EditorScreensKt.PageRotationButton$lambda$67$lambda$66(LessonPage.this, str, workbenchState, mutableState, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, startRestartGroup, 54), composer2, 0, 48, 2044);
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
            endRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda18
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return EditorScreensKt.PageRotationButton$lambda$68(WorkbenchState.this, editorDraft, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean PageRotationButton$lambda$53(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void PageRotationButton$lambda$54(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    static final Unit PageRotationButton$lambda$67$lambda$56$lambda$55(MutableState mutableState) {
        PageRotationButton$lambda$54(mutableState, true);
        return Unit.INSTANCE;
    }

    static final Unit PageRotationButton$lambda$67$lambda$58$lambda$57(MutableState mutableState) {
        PageRotationButton$lambda$54(mutableState, false);
        return Unit.INSTANCE;
    }

    static final Unit PageRotationButton$lambda$67$lambda$66(LessonPage lessonPage, String str, final WorkbenchState workbenchState, final MutableState mutableState, ColumnScope DropdownMenu, Composer composer, int i) {
        Composer composer2 = composer;
        Intrinsics.checkNotNullParameter(DropdownMenu, "$this$DropdownMenu");
        ComposerKt.sourceInformation(composer2, "C*233@16449L22,232@16297L19,234@16503L53,232@16332L40,232@16273L284:EditorScreens.kt#o00eoc");
        if (!composer2.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1152534320, i, -1, "com.example.xie.workbench.PageRotationButton.<anonymous>.<anonymous> (EditorScreens.kt:230)");
            }
            Iterator<T> it = TableRotationKt.getTableRotationAngles().iterator();
            while (it.hasNext()) {
                final int intValue = ((Number) it.next()).intValue();
                final boolean z = lessonPage.getRotation() == intValue;
                Modifier testTag = TestTagKt.testTag(Modifier.INSTANCE, str + "_" + intValue);
                ComposerKt.sourceInformationMarkerStart(composer2, -1266288642, "CC(remember):EditorScreens.kt#9igjgp");
                boolean changed = composer2.changed(z);
                Object rememberedValue = composer2.rememberedValue();
                if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function1() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda41
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return EditorScreensKt.m125x52780cfa(z, (SemanticsPropertyReceiver) obj);
                        }
                    };
                    composer2.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                Modifier semantics$default = SemanticsModifierKt.semantics$default(testTag, false, (Function1) rememberedValue, 1, null);
                ComposableLambda rememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-2116512328, true, new Function2() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda42
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return EditorScreensKt.PageRotationButton$lambda$67$lambda$66$lambda$65$lambda$61(intValue, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composer2, 54);
                ComposerKt.sourceInformationMarkerStart(composer2, -1266286883, "CC(remember):EditorScreens.kt#9igjgp");
                boolean changedInstance = composer2.changedInstance(workbenchState) | composer2.changed(intValue) | composer2.changed(mutableState);
                Object rememberedValue2 = composer2.rememberedValue();
                if (changedInstance || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue2 = new Function0() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda43
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return EditorScreensKt.m126x11262555(WorkbenchState.this, intValue, mutableState);
                        }
                    };
                    composer2.updateRememberedValue(rememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                AndroidMenu_androidKt.DropdownMenuItem(rememberComposableLambda, (Function0) rememberedValue2, semantics$default, ComposableLambdaKt.rememberComposableLambda(-923860613, true, new Function2() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda45
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return EditorScreensKt.PageRotationButton$lambda$67$lambda$66$lambda$65$lambda$64(z, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composer2, 54), null, false, null, null, null, composer2, 3078, 496);
                composer2 = composer;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit PageRotationButton$lambda$67$lambda$66$lambda$65$lambda$61(int i, Composer composer, int i2) {
        ComposerKt.sourceInformation(composer, "C232@16299L15:EditorScreens.kt#o00eoc");
        if (composer.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2116512328, i2, -1, "com.example.xie.workbench.PageRotationButton.<anonymous>.<anonymous>.<anonymous>.<anonymous> (EditorScreens.kt:232)");
            }
            LocalizedUiKt.m8673UiTextIbK3jfQ(i + "°", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit PageRotationButton$lambda$67$lambda$66$lambda$65$lambda$64(boolean z, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C232@16334L36:EditorScreens.kt#o00eoc");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-923860613, i, -1, "com.example.xie.workbench.PageRotationButton.<anonymous>.<anonymous>.<anonymous>.<anonymous> (EditorScreens.kt:232)");
            }
            RadioButtonKt.RadioButton(z, null, null, false, null, null, composer, 48, 60);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* renamed from: PageRotationButton$lambda$67$lambda$66$lambda$65$lambda$60$lambda$59 */
    static final Unit m125x52780cfa(boolean z, SemanticsPropertyReceiver semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        SemanticsPropertiesKt.setSelected(semantics, z);
        return Unit.INSTANCE;
    }

    /* renamed from: PageRotationButton$lambda$67$lambda$66$lambda$65$lambda$63$lambda$62 */
    static final Unit m126x11262555(WorkbenchState workbenchState, int i, MutableState mutableState) {
        TableRotationKt.rotateCurrentTable(workbenchState, i);
        PageRotationButton$lambda$54(mutableState, false);
        return Unit.INSTANCE;
    }

    private static final void CreationMenu(final WorkbenchState workbenchState, Composer composer, final int i) {
        int i2;
        Composer startRestartGroup = composer.startRestartGroup(1338888290);
        ComposerKt.sourceInformation(startRestartGroup, "C(CreationMenu)N(state)242@16673L34,243@16768L7,244@16842L7,245@16854L2083:EditorScreens.kt#o00eoc");
        if ((i & 6) == 0) {
            i2 = i | (startRestartGroup.changedInstance(workbenchState) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1338888290, i2, -1, "com.example.xie.workbench.CreationMenu (EditorScreens.kt:241)");
            }
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1818539452, "CC(remember):EditorScreens.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            final MutableState mutableState = (MutableState) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ProvidableCompositionLocal<NoteDemoStep> localNoteDemo = NoteDemoControlsKt.getLocalNoteDemo();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localNoteDemo);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            NoteDemoStep noteDemoStep = (NoteDemoStep) consume;
            List<String> targets = noteDemoStep != null ? noteDemoStep.getTargets() : null;
            if (targets == null) {
                targets = CollectionsKt.emptyList();
            }
            final boolean contains = targets.contains(Route.SUPPORT.getTitle());
            ProvidableCompositionLocal<LayoutDirection> localLayoutDirection = CompositionLocalsKt.getLocalLayoutDirection();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume2 = startRestartGroup.consume(localLayoutDirection);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final LayoutDirection layoutDirection = (LayoutDirection) consume2;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, companion);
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
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1803472776, "C246@16879L19,246@16946L22,246@16868L166,250@17262L1669,250@17147L1784:EditorScreens.kt#o00eoc");
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 218916431, "CC(remember):EditorScreens.kt#9igjgp");
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda55
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return EditorScreensKt.CreationMenu$lambda$87$lambda$73$lambda$72(MutableState.this);
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            IconButtonKt.IconButton((Function0) rememberedValue2, NoteDemoControlsKt.noteDemoTarget(TestTagKt.testTag(SizeKt.m1493size3ABfNKs(Modifier.INSTANCE, C0747Dp.m8149constructorimpl(48.0f)), "creation_menu"), "创作菜单", startRestartGroup, 54), false, null, null, null, ComposableSingletons$EditorScreensKt.INSTANCE.getLambda$1843954494$app(), startRestartGroup, 1572870, 60);
            CompositionLocalKt.CompositionLocalProvider(CompositionLocalsKt.getLocalLayoutDirection().provides(contains ? LayoutDirection.Rtl : layoutDirection), ComposableLambdaKt.rememberComposableLambda(-1206166052, true, new Function2() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda56
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return EditorScreensKt.CreationMenu$lambda$87$lambda$86(contains, mutableState, layoutDirection, workbenchState, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, startRestartGroup, 54), startRestartGroup, ProvidedValue.$stable | 48);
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
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda57
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return EditorScreensKt.CreationMenu$lambda$88(WorkbenchState.this, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean CreationMenu$lambda$70(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void CreationMenu$lambda$71(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    static final Unit CreationMenu$lambda$87$lambda$73$lambda$72(MutableState mutableState) {
        CreationMenu$lambda$71(mutableState, true);
        return Unit.INSTANCE;
    }

    static final Unit CreationMenu$lambda$87$lambda$86(final boolean z, final MutableState mutableState, final LayoutDirection layoutDirection, final WorkbenchState workbenchState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C251@17334L20,253@17536L1385,251@17276L1645:EditorScreens.kt#o00eoc");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1206166052, i, -1, "com.example.xie.workbench.CreationMenu.<anonymous>.<anonymous> (EditorScreens.kt:251)");
            }
            boolean z2 = CreationMenu$lambda$70(mutableState) || z;
            ComposerKt.sourceInformationMarkerStart(composer, 515596272, "CC(remember):EditorScreens.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda19
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return EditorScreensKt.CreationMenu$lambda$87$lambda$86$lambda$75$lambda$74(MutableState.this);
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            AndroidMenu_androidKt.m2337DropdownMenuIlH_yew(z2, (Function0) rememberedValue, TestTagKt.testTag(Modifier.INSTANCE, "creation_menu_items"), 0L, null, new PopupProperties(!z, false, !z, false, 10, (DefaultConstructorMarker) null), null, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-1033296105, true, new Function3() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda20
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return EditorScreensKt.CreationMenu$lambda$87$lambda$86$lambda$85(LayoutDirection.this, z, workbenchState, mutableState, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer, 54), composer, Videoio.CAP_PROP_XI_DECIMATION_VERTICAL, 48, 2008);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit CreationMenu$lambda$87$lambda$86$lambda$75$lambda$74(MutableState mutableState) {
        CreationMenu$lambda$71(mutableState, false);
        return Unit.INSTANCE;
    }

    static final Unit CreationMenu$lambda$87$lambda$86$lambda$85(LayoutDirection layoutDirection, final boolean z, final WorkbenchState workbenchState, final MutableState mutableState, ColumnScope DropdownMenu, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(DropdownMenu, "$this$DropdownMenu");
        ComposerKt.sourceInformation(composer, "C254@17626L1281,254@17554L1353:EditorScreens.kt#o00eoc");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1033296105, i, -1, "com.example.xie.workbench.CreationMenu.<anonymous>.<anonymous>.<anonymous> (EditorScreens.kt:254)");
            }
            CompositionLocalKt.CompositionLocalProvider(CompositionLocalsKt.getLocalLayoutDirection().provides(layoutDirection), ComposableLambdaKt.rememberComposableLambda(-165418025, true, new Function2() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda50
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return EditorScreensKt.CreationMenu$lambda$87$lambda$86$lambda$85$lambda$84(z, workbenchState, mutableState, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), composer, ProvidedValue.$stable | 48);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit CreationMenu$lambda$87$lambda$86$lambda$85$lambda$84(final boolean z, final WorkbenchState workbenchState, final MutableState mutableState, Composer composer, int i) {
        Modifier.Companion companion;
        ComposerKt.sourceInformation(composer, "C258@17834L71,255@17648L280,271@18792L74,268@18577L312:EditorScreens.kt#o00eoc");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-165418025, i, -1, "com.example.xie.workbench.CreationMenu.<anonymous>.<anonymous>.<anonymous>.<anonymous> (EditorScreens.kt:255)");
            }
            Modifier testTag = TestTagKt.testTag(Modifier.INSTANCE, "creation_menu_demo");
            Function2<Composer, Integer, Unit> lambda$1005507495$app = ComposableSingletons$EditorScreensKt.INSTANCE.getLambda$1005507495$app();
            ComposerKt.sourceInformationMarkerStart(composer, -52925346, "CC(remember):EditorScreens.kt#9igjgp");
            boolean changed = composer.changed(z) | composer.changedInstance(workbenchState);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda21
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return EditorScreensKt.m108x84ad0889(z, workbenchState, mutableState);
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            AndroidMenu_androidKt.DropdownMenuItem(lambda$1005507495$app, (Function0) rememberedValue, testTag, null, null, false, null, null, null, composer, 390, 504);
            if (z) {
                composer.startReplaceGroup(-52904559);
                ComposerKt.sourceInformation(composer, "261@18114L369,267@18494L48");
                Modifier.Companion companion2 = Modifier.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer, -52916088, "CC(remember):EditorScreens.kt#9igjgp");
                Object rememberedValue2 = composer.rememberedValue();
                if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue2 = new Function1() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda23
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return EditorScreensKt.m109xae766e0d((ContentDrawScope) obj);
                        }
                    };
                    composer.updateRememberedValue(rememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                Modifier drawWithContent = DrawModifierKt.drawWithContent(companion2, (Function1) rememberedValue2);
                ComposerKt.sourceInformationMarkerStart(composer, -52904249, "CC(remember):EditorScreens.kt#9igjgp");
                Object rememberedValue3 = composer.rememberedValue();
                if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue3 = new Function1() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda24
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return EditorScreensKt.m110xf027d7b((SemanticsPropertyReceiver) obj);
                        }
                    };
                    composer.updateRememberedValue(rememberedValue3);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                companion = SemanticsModifierKt.semantics$default(drawWithContent, false, (Function1) rememberedValue3, 1, null);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-52902561);
                composer.endReplaceGroup();
                companion = Modifier.INSTANCE;
            }
            Modifier then = TestTagKt.testTag(Modifier.INSTANCE, "creation_menu_support").then(companion);
            Function2<Composer, Integer, Unit> m8581getLambda$1520082978$app = ComposableSingletons$EditorScreensKt.INSTANCE.m8581getLambda$1520082978$app();
            ComposerKt.sourceInformationMarkerStart(composer, -52894687, "CC(remember):EditorScreens.kt#9igjgp");
            boolean changed2 = composer.changed(z) | composer.changedInstance(workbenchState);
            Object rememberedValue4 = composer.rememberedValue();
            if (changed2 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = new Function0() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda25
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return EditorScreensKt.m111x38cbe2ff(z, workbenchState, mutableState);
                    }
                };
                composer.updateRememberedValue(rememberedValue4);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            AndroidMenu_androidKt.DropdownMenuItem(m8581getLambda$1520082978$app, (Function0) rememberedValue4, then, null, null, false, null, null, null, composer, 6, 504);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* renamed from: CreationMenu$lambda$87$lambda$86$lambda$85$lambda$84$lambda$77$lambda$76 */
    static final Unit m108x84ad0889(boolean z, WorkbenchState workbenchState, MutableState mutableState) {
        if (!z) {
            CreationMenu$lambda$71(mutableState, false);
            workbenchState.navigate(Route.HELP);
        }
        return Unit.INSTANCE;
    }

    /* renamed from: CreationMenu$lambda$87$lambda$86$lambda$85$lambda$84$lambda$79$lambda$78 */
    static final Unit m109xae766e0d(ContentDrawScope drawWithContent) {
        Intrinsics.checkNotNullParameter(drawWithContent, "$this$drawWithContent");
        drawWithContent.drawContent();
        float f = drawWithContent.mo1034toPx0680j_4(C0747Dp.m8149constructorimpl(2.0f));
        long m8565getRed0d7_KjU = CloudColors.INSTANCE.m8565getRed0d7_KjU();
        long m5113constructorimpl = Offset.m5113constructorimpl((Float.floatToRawIntBits(f) << 32) | (Float.floatToRawIntBits(f) & BodyPartID.bodyIdMax));
        float f2 = 2.0f * f;
        float intBitsToFloat = Float.intBitsToFloat((int) (drawWithContent.mo5940getSizeNHjbRc() >> 32)) - f2;
        float intBitsToFloat2 = Float.intBitsToFloat((int) (drawWithContent.mo5940getSizeNHjbRc() & BodyPartID.bodyIdMax)) - f2;
        DrawScope.m5936drawRoundRectuAw5IA$default(drawWithContent, m8565getRed0d7_KjU, m5113constructorimpl, Size.m5181constructorimpl((Float.floatToRawIntBits(intBitsToFloat2) & BodyPartID.bodyIdMax) | (Float.floatToRawIntBits(intBitsToFloat) << 32)), CornerRadius.m5075constructorimpl((Float.floatToRawIntBits(r0) & BodyPartID.bodyIdMax) | (Float.floatToRawIntBits(drawWithContent.mo1034toPx0680j_4(C0747Dp.m8149constructorimpl(8.0f))) << 32)), new Stroke(f, 0.0f, 0, 0, null, 30, null), 0.0f, null, 0, BERTags.FLAGS, null);
        return Unit.INSTANCE;
    }

    /* renamed from: CreationMenu$lambda$87$lambda$86$lambda$85$lambda$84$lambda$81$lambda$80 */
    static final Unit m110xf027d7b(SemanticsPropertyReceiver semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        semantics.set(NoteDemoControlsKt.getNoteDemoTargetId(), Route.SUPPORT.getTitle());
        return Unit.INSTANCE;
    }

    /* renamed from: CreationMenu$lambda$87$lambda$86$lambda$85$lambda$84$lambda$83$lambda$82 */
    static final Unit m111x38cbe2ff(boolean z, WorkbenchState workbenchState, MutableState mutableState) {
        if (!z) {
            CreationMenu$lambda$71(mutableState, false);
            workbenchState.navigate(Route.SUPPORT);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:48:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x007d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final void PreviewActionButton(final kotlin.jvm.functions.Function0<kotlin.Unit> r21, final androidx.compose.p000ui.Modifier r22, final boolean r23, androidx.compose.foundation.layout.PaddingValues r24, final kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.RowScope, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r25, androidx.compose.runtime.Composer r26, final int r27, final int r28) {
        /*
            Method dump skipped, instructions count: 336
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.EditorScreensKt.PreviewActionButton(kotlin.jvm.functions.Function0, androidx.compose.ui.Modifier, boolean, androidx.compose.foundation.layout.PaddingValues, kotlin.jvm.functions.Function3, androidx.compose.runtime.Composer, int, int):void");
    }

    private static final void FondantToolbar(final WorkbenchState workbenchState, final CreationMode creationMode, Composer composer, final int i) {
        int i2;
        Composer startRestartGroup = composer.startRestartGroup(-154347141);
        ComposerKt.sourceInformation(startRestartGroup, "C(FondantToolbar)N(state,mode)290@19563L1131:EditorScreens.kt#o00eoc");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(workbenchState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changed(creationMode.ordinal()) ? 32 : 16;
        }
        int i3 = i2;
        if (!startRestartGroup.shouldExecute((i3 & 19) != 18, i3 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-154347141, i3, -1, "com.example.xie.workbench.FondantToolbar (EditorScreens.kt:289)");
            }
            Modifier testTag = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "fondant_toolbar");
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical m1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C0747Dp.m8149constructorimpl(8.0f));
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(m1317spacedBy0680j_4, centerVertically, startRestartGroup, 54);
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
            Updater.m4644setimpl(m4636constructorimpl, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(m4636constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(m4636constructorimpl, Integer.valueOf(hashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(m4636constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(m4636constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1601939795, "C292@19777L869,292@19737L909,305@20655L33:EditorScreens.kt#o00eoc");
            BoxWithConstraintsKt.BoxWithConstraints(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), null, false, ComposableLambdaKt.rememberComposableLambda(-803988171, true, new Function3() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda51
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return EditorScreensKt.FondantToolbar$lambda$95$lambda$94(WorkbenchState.this, creationMode, (BoxWithConstraintsScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, startRestartGroup, 54), startRestartGroup, 3072, 6);
            EditorHistoryActions(workbenchState, creationMode, startRestartGroup, i3 & 126);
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
            endRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda52
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return EditorScreensKt.FondantToolbar$lambda$96(WorkbenchState.this, creationMode, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit FondantToolbar$lambda$95$lambda$94(final WorkbenchState workbenchState, final CreationMode creationMode, BoxWithConstraintsScope BoxWithConstraints, Composer composer, int i) {
        Composer composer2 = composer;
        Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
        ComposerKt.sourceInformation(composer2, "C294@19912L21,294@19867L769:EditorScreens.kt#o00eoc");
        int i2 = (i & 6) == 0 ? i | (composer2.changed(BoxWithConstraints) ? 4 : 2) : i;
        if (!composer2.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-803988171, i2, -1, "com.example.xie.workbench.FondantToolbar.<anonymous>.<anonymous> (EditorScreens.kt:293)");
            }
            float m8163unboximpl = ((C0747Dp) RangesKt.coerceIn(C0747Dp.m8147boximpl(C0747Dp.m8149constructorimpl(C0747Dp.m8149constructorimpl(BoxWithConstraints.mo1343getMaxWidthD9Ej5fM() - C0747Dp.m8149constructorimpl(12.0f)) / 4.0f)), C0747Dp.m8147boximpl(C0747Dp.m8149constructorimpl(52.0f)), C0747Dp.m8147boximpl(C0747Dp.m8149constructorimpl(76.0f)))).m8163unboximpl();
            Modifier horizontalScroll$default = ScrollKt.horizontalScroll$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), ScrollKt.rememberScrollState(0, composer2, 0, 1), false, null, false, 14, null);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical m1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C0747Dp.m8149constructorimpl(4.0f));
            ComposerKt.sourceInformationMarkerStart(composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(m1317spacedBy0680j_4, centerVertically, composer2, 54);
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer2, horizontalScroll$default);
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
            ComposerKt.sourceInformationMarkerStart(composer2, -428133402, "C:EditorScreens.kt#o00eoc");
            composer2.startReplaceGroup(-13803222);
            ComposerKt.sourceInformation(composer2, "*299@20414L21,299@20463L133,299@20368L228");
            for (Triple triple : CollectionsKt.listOf((Object[]) new Triple[]{new Triple("打开", "asset", "open_asset"), new Triple("参数", "parameters", "open_parameters"), new Triple("识别", "fondantRecognition", "fondant_recognition"), new Triple("模版", "template", "save_creation_template")})) {
                String str = (String) triple.component1();
                final String str2 = (String) triple.component2();
                Modifier noteDemoTarget = NoteDemoControlsKt.noteDemoTarget(TestTagKt.testTag(Modifier.INSTANCE, (String) triple.component3()), str, composer2, 0);
                ComposerKt.sourceInformationMarkerStart(composer2, -1682276869, "CC(remember):EditorScreens.kt#9igjgp");
                boolean changed = composer2.changed(str2) | composer2.changedInstance(workbenchState) | composer2.changed(creationMode.ordinal());
                Object rememberedValue = composer2.rememberedValue();
                if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function0() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda37
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return EditorScreensKt.m124xd78b32a2(str2, workbenchState, creationMode);
                        }
                    };
                    composer2.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                float f = m8163unboximpl;
                m8610EditorMenuButtonhGBTI10(str, noteDemoTarget, false, f, (Function0) rememberedValue, composer2, 0, 4);
                composer2 = composer;
                m8163unboximpl = f;
            }
            composer.endReplaceGroup();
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

    /* renamed from: FondantToolbar$lambda$95$lambda$94$lambda$93$lambda$92$lambda$91$lambda$90 */
    static final Unit m124xd78b32a2(String str, WorkbenchState workbenchState, CreationMode creationMode) {
        if (Intrinsics.areEqual(str, "template")) {
            workbenchState.openTemplateManager(creationMode);
        } else {
            workbenchState.setSheet(str);
        }
        return Unit.INSTANCE;
    }

    private static final void TextEditorToolbar(final WorkbenchState workbenchState, final EditorDraft editorDraft, Composer composer, final int i) {
        int i2;
        Composer startRestartGroup = composer.startRestartGroup(-1034948063);
        ComposerKt.sourceInformation(startRestartGroup, "C(TextEditorToolbar)N(state,draft)314@20942L21,315@20997L7,320@21172L2253:EditorScreens.kt#o00eoc");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(workbenchState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changedInstance(editorDraft) ? 32 : 16;
        }
        int i3 = i2;
        if (!startRestartGroup.shouldExecute((i3 & 19) != 18, i3 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1034948063, i3, -1, "com.example.xie.workbench.TextEditorToolbar (EditorScreens.kt:310)");
            }
            final boolean z = editorDraft.getMode() == CreationMode.GRID;
            final boolean isPageEditor = editorDraft.getMode().isPageEditor();
            final String lowerCase = editorDraft.getMode().name().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            final ScrollState rememberScrollState = ScrollKt.rememberScrollState(0, startRestartGroup, 0, 1);
            ProvidableCompositionLocal<NoteDemoStep> localNoteDemo = NoteDemoControlsKt.getLocalNoteDemo();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localNoteDemo);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            NoteDemoStep noteDemoStep = (NoteDemoStep) consume;
            List<String> targets = noteDemoStep != null ? noteDemoStep.getTargets() : null;
            if (targets == null) {
                targets = CollectionsKt.emptyList();
            }
            if (!targets.contains("排版工具栏")) {
                startRestartGroup.startReplaceGroup(1411939745);
            } else {
                startRestartGroup.startReplaceGroup(1432801939);
                ComposerKt.sourceInformation(startRestartGroup, "316@21067L94,316@21035L126");
                Integer valueOf = Integer.valueOf(rememberScrollState.getMaxValue());
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1847336031, "CC(remember):EditorScreens.kt#9igjgp");
                boolean changed = startRestartGroup.changed(rememberScrollState);
                EditorScreensKt$TextEditorToolbar$1$1 rememberedValue = startRestartGroup.rememberedValue();
                if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new EditorScreensKt$TextEditorToolbar$1$1(rememberScrollState, null);
                    startRestartGroup.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                EffectsKt.LaunchedEffect(valueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue, startRestartGroup, 0);
            }
            startRestartGroup.endReplaceGroup();
            Modifier testTag = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), lowerCase + "_toolbar");
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical m1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C0747Dp.m8149constructorimpl(8.0f));
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(m1317spacedBy0680j_4, centerVertically, startRestartGroup, 54);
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
            Updater.m4644setimpl(m4636constructorimpl, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(m4636constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(m4636constructorimpl, Integer.valueOf(hashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(m4636constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(m4636constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1572054154, "C322@21390L23,322@21415L1956,322@21351L2020,348@23380L39:EditorScreens.kt#o00eoc");
            BoxWithConstraintsKt.BoxWithConstraints(NoteDemoControlsKt.noteDemoTarget(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), "排版工具栏", startRestartGroup, 48), null, false, ComposableLambdaKt.rememberComposableLambda(1725247323, true, new Function3() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return EditorScreensKt.TextEditorToolbar$lambda$105$lambda$104(z, isPageEditor, lowerCase, rememberScrollState, editorDraft, workbenchState, (BoxWithConstraintsScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, startRestartGroup, 54), startRestartGroup, 3072, 6);
            EditorHistoryActions(workbenchState, editorDraft.getMode(), startRestartGroup, i3 & 14);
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
            endRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return EditorScreensKt.TextEditorToolbar$lambda$106(WorkbenchState.this, editorDraft, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: TextEditorToolbar$lambda$105$lambda$104$lambda$103$lambda$100$lambda$99$lambda$98 */
    static final Unit m127xebfe4e6e(String str, WorkbenchState workbenchState) {
        if (Intrinsics.areEqual(str, "lessonTextBox")) {
            LessonDocumentKt.addLessonTextBox(workbenchState);
        } else {
            workbenchState.setSheet(str);
        }
        return Unit.INSTANCE;
    }

    /* renamed from: TextEditorToolbar$lambda$105$lambda$104$lambda$103$lambda$102$lambda$101 */
    static final Unit m128xb26e0a1a(WorkbenchState workbenchState, EditorDraft editorDraft) {
        workbenchState.openTemplateManager(editorDraft.getMode());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:55:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0052  */
    /* renamed from: EditorMenuButton-hGBTI10, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m8610EditorMenuButtonhGBTI10(final java.lang.String r17, androidx.compose.p000ui.Modifier r18, boolean r19, float r20, final kotlin.jvm.functions.Function0<kotlin.Unit> r21, androidx.compose.runtime.Composer r22, final int r23, final int r24) {
        /*
            Method dump skipped, instructions count: 393
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.EditorScreensKt.m8610EditorMenuButtonhGBTI10(java.lang.String, androidx.compose.ui.Modifier, boolean, float, kotlin.jvm.functions.Function0, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:55:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0052  */
    /* renamed from: PreviewPageButton-nSlTg7c, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final void m8611PreviewPageButtonnSlTg7c(final java.lang.String r24, androidx.compose.p000ui.Modifier r25, final boolean r26, float r27, float r28, final kotlin.jvm.functions.Function0<kotlin.Unit> r29, androidx.compose.runtime.Composer r30, final int r31, final int r32) {
        /*
            Method dump skipped, instructions count: 424
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.EditorScreensKt.m8611PreviewPageButtonnSlTg7c(java.lang.String, androidx.compose.ui.Modifier, boolean, float, float, kotlin.jvm.functions.Function0, androidx.compose.runtime.Composer, int, int):void");
    }

    static final Unit PreviewPageButton_nSlTg7c$lambda$108(String str, RowScope OutlinedButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(OutlinedButton, "$this$OutlinedButton");
        ComposerKt.sourceInformation(composer, "C365@24530L10,365@24497L69:EditorScreens.kt#o00eoc");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1864227825, i, -1, "com.example.xie.workbench.PreviewPageButton.<anonymous> (EditorScreens.kt:365)");
            }
            LocalizedUiKt.m8673UiTextIbK3jfQ(str, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getLabelSmall(), false, composer, 0, 3072, 188414);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    private static final void EditorHistoryActions(final WorkbenchState workbenchState, final CreationMode creationMode, Composer composer, final int i) {
        int i2;
        int i3;
        boolean z;
        Composer startRestartGroup = composer.startRestartGroup(1156568152);
        ComposerKt.sourceInformation(startRestartGroup, "C(EditorHistoryActions)N(state,mode)371@24709L25,371@24670L1004:EditorScreens.kt#o00eoc");
        if ((i & 6) == 0) {
            i2 = i | (startRestartGroup.changedInstance(workbenchState) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changed(creationMode.ordinal()) ? 32 : 16;
        }
        if (startRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1156568152, i2, -1, "com.example.xie.workbench.EditorHistoryActions (EditorScreens.kt:370)");
            }
            Modifier noteDemoTarget = NoteDemoControlsKt.noteDemoTarget(TestTagKt.testTag(Modifier.INSTANCE, "editor_history"), "history", startRestartGroup, 54);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, noteDemoTarget);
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
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1340505931, "C372@24778L96,374@24960L625,384@25594L74:EditorScreens.kt#o00eoc");
            int i4 = i2;
            IconButtonColors m2768iconButtonColorsro_MJ88 = IconButtonDefaults.INSTANCE.m2768iconButtonColorsro_MJ88(0L, CloudColors.INSTANCE.m8552getBlueStrong0d7_KjU(), 0L, Color.m5365copywmQWz5c$default(CloudColors.INSTANCE.m8559getMuted0d7_KjU(), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), startRestartGroup, (IconButtonDefaults.$stable << 12) | 3120, 5);
            startRestartGroup = startRestartGroup;
            float m8149constructorimpl = creationMode == CreationMode.FONDANT ? C0747Dp.m8149constructorimpl(48.0f) : C0747Dp.m8149constructorimpl(36.0f);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), startRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap2 = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(startRestartGroup, companion);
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
            Updater.m4644setimpl(m4636constructorimpl2, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(m4636constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(m4636constructorimpl2, Integer.valueOf(hashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(m4636constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(m4636constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1668750732, "C375@24989L25,375@24978L292,379@25294L25,379@25283L292:EditorScreens.kt#o00eoc");
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1747284869, "CC(remember):EditorScreens.kt#9igjgp");
            int i5 = i4 & 112;
            boolean changedInstance = startRestartGroup.changedInstance(workbenchState) | (i5 == 32);
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda26
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return EditorScreensKt.EditorHistoryActions$lambda$115$lambda$114$lambda$111$lambda$110(WorkbenchState.this, creationMode);
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            Function0 function0 = (Function0) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            Modifier testTag = TestTagKt.testTag(SizeKt.m1479height3ABfNKs(SizeKt.m1498width3ABfNKs(Modifier.INSTANCE, m8149constructorimpl), C0747Dp.m8149constructorimpl(48.0f)), "undo_creation");
            if (workbenchState.canUndo(creationMode) || !workbenchState.getHasSvip()) {
                i3 = i5;
                z = true;
            } else {
                i3 = i5;
                z = false;
            }
            int i6 = i3;
            IconButtonKt.IconButton(function0, testTag, z, m2768iconButtonColorsro_MJ88, null, null, ComposableSingletons$EditorScreensKt.INSTANCE.m8582getLambda$1528775200$app(), startRestartGroup, 1572864, 48);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1747275109, "CC(remember):EditorScreens.kt#9igjgp");
            boolean changedInstance2 = startRestartGroup.changedInstance(workbenchState) | (i6 == 32);
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda27
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return EditorScreensKt.EditorHistoryActions$lambda$115$lambda$114$lambda$113$lambda$112(WorkbenchState.this, creationMode);
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            Function0 function02 = (Function0) rememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            IconButtonKt.IconButton(function02, TestTagKt.testTag(SizeKt.m1479height3ABfNKs(SizeKt.m1498width3ABfNKs(Modifier.INSTANCE, m8149constructorimpl), C0747Dp.m8149constructorimpl(48.0f)), "redo_creation"), workbenchState.canRedo(creationMode) || !workbenchState.getHasSvip(), m2768iconButtonColorsro_MJ88, null, null, ComposableSingletons$EditorScreensKt.INSTANCE.m8584getLambda$1953587945$app(), startRestartGroup, 1572864, 48);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            startRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComponentsKt.SvipMark(PaddingKt.m1451paddingqDBjuR0$default(boxScopeInstance.align(Modifier.INSTANCE, Alignment.INSTANCE.getTopEnd()), 0.0f, C0747Dp.m8149constructorimpl(1.0f), C0747Dp.m8149constructorimpl(2.0f), 0.0f, 9, null), startRestartGroup, 0, 0);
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
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda28
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return EditorScreensKt.EditorHistoryActions$lambda$116(WorkbenchState.this, creationMode, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit EditorHistoryActions$lambda$115$lambda$114$lambda$111$lambda$110(WorkbenchState workbenchState, CreationMode creationMode) {
        workbenchState.undoDraft(creationMode);
        return Unit.INSTANCE;
    }

    static final Unit EditorHistoryActions$lambda$115$lambda$114$lambda$113$lambda$112(WorkbenchState workbenchState, CreationMode creationMode) {
        workbenchState.redoDraft(creationMode);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:83:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void PaperPreview(final com.example.xie.workbench.EditorDraft r26, androidx.compose.p000ui.Modifier r27, java.lang.Integer r28, boolean r29, boolean r30, boolean r31, androidx.compose.runtime.Composer r32, final int r33, final int r34) {
        /*
            Method dump skipped, instructions count: 642
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.EditorScreensKt.PaperPreview(com.example.xie.workbench.EditorDraft, androidx.compose.ui.Modifier, java.lang.Integer, boolean, boolean, boolean, androidx.compose.runtime.Composer, int, int):void");
    }

    static final Unit PaperPreview$lambda$131(final EditorDraft editorDraft, final List list, final boolean z, final float f, final float f2, final boolean z2, final PageParameters pageParameters, final Paint paint, final Integer num, final Paint paint2, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C400@26739L278,403@27019L6071,400@26667L6423:EditorScreens.kt#o00eoc");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1328309935, i, -1, "com.example.xie.workbench.PaperPreview.<anonymous> (EditorScreens.kt:400)");
            }
            Modifier testTag = TestTagKt.testTag(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), "paper_preview_canvas");
            ComposerKt.sourceInformationMarkerStart(composer, -900557721, "CC(remember):EditorScreens.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(editorDraft) | composer.changedInstance(list) | composer.changed(z) | composer.changed(f) | composer.changed(f2);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                Function1 function1 = new Function1() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda35
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return EditorScreensKt.PaperPreview$lambda$131$lambda$122$lambda$121(EditorDraft.this, list, z, f, f2, (SemanticsPropertyReceiver) obj);
                    }
                };
                composer.updateRememberedValue(function1);
                rememberedValue = function1;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            Modifier semantics$default = SemanticsModifierKt.semantics$default(testTag, false, (Function1) rememberedValue, 1, null);
            ComposerKt.sourceInformationMarkerStart(composer, -900542968, "CC(remember):EditorScreens.kt#9igjgp");
            boolean changed = composer.changed(f) | composer.changed(f2) | composer.changed(z) | composer.changed(z2) | composer.changed(pageParameters) | composer.changedInstance(paint) | composer.changedInstance(editorDraft) | composer.changedInstance(list) | composer.changed(num) | composer.changedInstance(paint2);
            Object rememberedValue2 = composer.rememberedValue();
            if (changed || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                Function1 function12 = new Function1() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda36
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return EditorScreensKt.PaperPreview$lambda$131$lambda$130$lambda$129(f, f2, z, z2, pageParameters, paint, editorDraft, list, num, paint2, (DrawScope) obj);
                    }
                };
                composer.updateRememberedValue(function12);
                rememberedValue2 = function12;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            CanvasKt.Canvas(semantics$default, (Function1) rememberedValue2, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit PaperPreview$lambda$131$lambda$122$lambda$121(EditorDraft editorDraft, List list, boolean z, float f, float f2, SemanticsPropertyReceiver semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        SemanticsPropertiesKt.setContentDescription(semantics, UiRuntime.INSTANCE.text(editorDraft.getMode().getLabel() + "示意预览，第 " + (editorDraft.getPage() + 1) + " 页。" + StringsKt.take(CollectionsKt.joinToString$default(list, " ", null, null, 0, null, null, 62, null), FeedbackClient.MAX_CONTACT)) + (z ? PreviewRulersKt.previewRulerDescription(f, f2) : ""));
        return Unit.INSTANCE;
    }

    static final Unit PaperPreview$lambda$131$lambda$130$lambda$129(float f, float f2, boolean z, boolean z2, PageParameters pageParameters, Paint paint, EditorDraft editorDraft, List list, Integer num, Paint paint2, DrawScope Canvas) {
        float f3;
        float f4;
        float f5;
        float f6;
        float textSize;
        int indent;
        float f7;
        Paint paint3 = paint;
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        Canvas nativeCanvas = AndroidCanvas_androidKt.getNativeCanvas(Canvas.getDrawContext().getCanvas());
        PreviewPaperLayout previewPaperLayout = PreviewRulersKt.previewPaperLayout(Float.intBitsToFloat((int) (Canvas.mo5940getSizeNHjbRc() >> 32)), Float.intBitsToFloat((int) (Canvas.mo5940getSizeNHjbRc() & BodyPartID.bodyIdMax)), f, f2, Canvas.getDensity(), Canvas.getFontScale(), z, z2);
        float scale = previewPaperLayout.getScale();
        float width = pageParameters.getWidth() * scale;
        float height = pageParameters.getHeight() * scale;
        nativeCanvas.save();
        float f8 = 2.0f;
        nativeCanvas.translate(previewPaperLayout.getLeft() + (previewPaperLayout.getWidth() / 2.0f), previewPaperLayout.getTop() + (previewPaperLayout.getHeight() / 2.0f));
        nativeCanvas.rotate(pageParameters.getRotation());
        nativeCanvas.translate((-width) / 2.0f, (-height) / 2.0f);
        float f9 = 0.0f;
        nativeCanvas.clipRect(0.0f, 0.0f, width, height);
        paint3.setStyle(Paint.Style.FILL);
        paint3.setPathEffect(null);
        paint3.setColor(ColorKt.m5420toArgb8_81llA(editorDraft.getMode() == CreationMode.FONDANT ? CloudColors.INSTANCE.m8553getFondant0d7_KjU() : CloudColors.INSTANCE.m8567getSurface0d7_KjU()));
        nativeCanvas.drawRect(0.0f, 0.0f, width, height, paint3);
        float f10 = width * 0.075f;
        paint3.setTypeface(OpenFonts.INSTANCE.getWriting());
        int i = WhenMappings.$EnumSwitchMapping$0[editorDraft.getMode().ordinal()];
        int i2 = 0;
        int i3 = 1;
        if (i != 1) {
            if (i == 2) {
                f3 = width;
                f4 = 2.0f;
                f5 = 100.0f;
            } else if (i == 3) {
                float coerceAtLeast = (height - (f10 * 2.0f)) / RangesKt.coerceAtLeast(pageParameters.getRows(), 1);
                paint3.setStrokeWidth(PreviewLineStyle.INSTANCE.gridWidthPx(Canvas.getDensity(), scale));
                paint3.setColor(ColorKt.m5420toArgb8_81llA(CloudColors.INSTANCE.m8563getPaperLine0d7_KjU()));
                int rows = pageParameters.getRows();
                int i4 = 0;
                while (i4 < rows) {
                    int i5 = i4 + 1;
                    float f11 = (i5 * coerceAtLeast) + f10;
                    int i6 = rows;
                    float f12 = f9;
                    nativeCanvas.drawLine(0.0f, f11, width, f11, paint3);
                    if (pageParameters.getDoubleLine() > f12) {
                        float f13 = coerceAtLeast / 3.0f;
                        paint3 = paint;
                        nativeCanvas.drawLine(0.0f, Math.min(pageParameters.getDoubleLine() * scale, f13) + f11, width, Math.min(pageParameters.getDoubleLine() * scale, f13) + f11, paint3);
                    } else {
                        paint3 = paint;
                    }
                    f9 = f12;
                    i3 = 1;
                    rows = i6;
                    i4 = i5;
                    width = width;
                }
                int i7 = i3;
                f3 = width;
                f5 = 100.0f;
                paint3.setColor(ColorKt.m5420toArgb8_81llA(CloudColors.INSTANCE.m8564getPaperMargin0d7_KjU()));
                float f14 = 0.72f * f10;
                nativeCanvas.drawLine(f14, 0.0f, f14, height, paint3);
                paint3.setTextSize(Math.min(0.46f * coerceAtLeast, f3 * 0.052f) * RangesKt.coerceIn(pageParameters.getFontScale() / 100.0f, 0.5f, 2.0f));
                paint3.setColor(ColorKt.m5420toArgb8_81llA(CloudColors.INSTANCE.m8557getInk0d7_KjU()));
                paint3.setStyle(Paint.Style.FILL);
                float f15 = 0.22f;
                if (!Intrinsics.areEqual(pageParameters.getDirection(), "横向")) {
                    List<String> characters = PreviewPagination.INSTANCE.characters(CollectionsKt.joinToString$default(list, "", null, null, 0, null, null, 62, null));
                    int coerceAtLeast2 = RangesKt.coerceAtLeast(pageParameters.getRows(), i7);
                    float textSize2 = paint3.getTextSize() * 1.6f;
                    for (Object obj : characters) {
                        int i8 = i2 + 1;
                        if (i2 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        float f16 = f15;
                        float f17 = f8;
                        nativeCanvas.drawText((String) obj, Intrinsics.areEqual(pageParameters.getDirection(), "竖向右向左") ? (f3 - f10) - ((r14 + 1) * textSize2) : ((i2 / coerceAtLeast2) * textSize2) + f10, ((((i2 % coerceAtLeast2) + 1) * coerceAtLeast) + f10) - (coerceAtLeast * f16), paint3);
                        f15 = f16;
                        i2 = i8;
                        f8 = f17;
                    }
                } else {
                    for (Object obj2 : list) {
                        int i9 = i2 + 1;
                        if (i2 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        String str = (String) obj2;
                        if (i2 != 0) {
                            f7 = f10;
                        } else if (Intrinsics.areEqual(pageParameters.getFirstLine(), "首行右对齐")) {
                            f7 = RangesKt.coerceAtLeast((f3 - f10) - paint3.measureText(str), f10);
                        } else if (Intrinsics.areEqual(pageParameters.getFirstLine(), "首行居中")) {
                            f7 = RangesKt.coerceAtLeast((f3 - paint3.measureText(str)) / 2.0f, f10);
                        } else {
                            if (Intrinsics.areEqual(pageParameters.getFirstLine(), "首行缩进")) {
                                textSize = paint3.getTextSize();
                                indent = RangesKt.coerceAtLeast(pageParameters.getIndent(), 2);
                            } else {
                                textSize = paint3.getTextSize();
                                indent = pageParameters.getIndent();
                            }
                            f7 = (textSize * indent) + f10;
                        }
                        nativeCanvas.drawText(str, f7, ((i9 * coerceAtLeast) + f10) - (coerceAtLeast * 0.22f), paint3);
                        i2 = i9;
                    }
                }
                f4 = f8;
            } else {
                if (i != 4 && i != 5) {
                    throw new NoWhenBranchMatchedException();
                }
                f3 = width;
                f4 = 2.0f;
                f6 = f10;
                f5 = 100.0f;
            }
            f6 = f10;
        } else {
            f3 = width;
            f4 = 2.0f;
            f5 = 100.0f;
            float f18 = f10 * 2.0f;
            float coerceAtLeast3 = (f3 - f18) / RangesKt.coerceAtLeast(pageParameters.getColumns(), 1);
            float coerceAtLeast4 = (height - f18) / RangesKt.coerceAtLeast(pageParameters.getRows(), 1);
            paint3.setStrokeWidth(PreviewLineStyle.INSTANCE.gridWidthPx(Canvas.getDensity(), scale));
            paint3.setStyle(Paint.Style.STROKE);
            paint3.setColor(ColorKt.m5420toArgb8_81llA(CloudColors.INSTANCE.m8563getPaperLine0d7_KjU()));
            int columns = pageParameters.getColumns() + 1;
            for (int i10 = 0; i10 < columns; i10++) {
                float f19 = (i10 * coerceAtLeast3) + f10;
                float f20 = f10;
                nativeCanvas.drawLine(f19, f20, f19, height - f10, paint3);
                paint3 = paint;
                f10 = f20;
            }
            float f21 = f10;
            int rows2 = pageParameters.getRows() + 1;
            for (int i11 = 0; i11 < rows2; i11++) {
                float f22 = (i11 * coerceAtLeast4) + f21;
                nativeCanvas.drawLine(f21, f22, f3 - f21, f22, paint);
            }
            paint3 = paint;
            f6 = f21;
            paint3.setStyle(Paint.Style.FILL);
            paint3.setTextSize(Math.min(coerceAtLeast3, coerceAtLeast4) * 0.44f * RangesKt.coerceIn(pageParameters.getFontScale() / 100.0f, 0.5f, 1.7f));
            paint3.setColor(ColorKt.m5420toArgb8_81llA(CloudColors.INSTANCE.m8557getInk0d7_KjU()));
            float textSize3 = paint3.getTextSize();
            for (Object obj3 : list) {
                int i12 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                String str2 = (String) obj3;
                paint3.setTextSize(textSize3);
                if (pageParameters.getKeepDigitRunsInOneCell() && str2.length() > 1) {
                    float measureText = paint3.measureText(str2);
                    if (measureText > coerceAtLeast3 * 0.9f) {
                        paint3.setTextSize(((textSize3 * coerceAtLeast3) * 0.9f) / measureText);
                    }
                }
                nativeCanvas.drawText(str2, f6 + ((i2 % pageParameters.getColumns()) * coerceAtLeast3) + ((coerceAtLeast3 - paint3.measureText(str2)) / 2.0f), ((f6 + ((i2 / pageParameters.getColumns()) * coerceAtLeast4)) + (coerceAtLeast4 / 2.0f)) - ((paint3.ascent() + paint3.descent()) / 2.0f), paint3);
                i2 = i12;
            }
            int coerceAtMost = RangesKt.coerceAtMost(list.size(), (pageParameters.getRows() * pageParameters.getColumns()) - 1);
            paint3.setColor(ColorKt.m5420toArgb8_81llA(CloudColors.INSTANCE.m8550getBlue0d7_KjU()));
            paint3.setStyle(Paint.Style.STROKE);
            paint3.setStrokeWidth(Canvas.mo1034toPx0680j_4(C0747Dp.m8149constructorimpl(2.0f)));
            float columns2 = f6 + ((coerceAtMost % pageParameters.getColumns()) * coerceAtLeast3);
            float columns3 = f6 + ((coerceAtMost / pageParameters.getColumns()) * coerceAtLeast4);
            nativeCanvas.drawRect(columns2, columns3, columns2 + coerceAtLeast3, columns3 + coerceAtLeast4, paint3);
        }
        if (num != null) {
            paint3.setStyle(Paint.Style.FILL);
            paint3.setPathEffect(null);
            paint3.setColor(ColorKt.m5420toArgb8_81llA(CloudColors.INSTANCE.m8550getBlue0d7_KjU()));
            paint3.setStrokeWidth(Canvas.mo1034toPx0680j_4(C0747Dp.m8149constructorimpl(f4)));
            float intValue = f6 + (((height - (f6 * f4)) * num.intValue()) / f5);
            nativeCanvas.drawLine(f6, intValue, f3 - f6, intValue, paint3);
            paint3.setColor(ColorKt.m5420toArgb8_81llA(CloudColors.INSTANCE.m8560getOrange0d7_KjU()));
            nativeCanvas.drawCircle(f3 * 0.74f, intValue, Canvas.mo1034toPx0680j_4(C0747Dp.m8149constructorimpl(6.0f)), paint3);
        }
        nativeCanvas.restore();
        if (z) {
            PreviewRulersKt.drawPreviewRulers(Canvas, previewPaperLayout, paint2, z2);
        }
        return Unit.INSTANCE;
    }

    static final Unit TextEditorToolbar$lambda$105$lambda$104(boolean z, boolean z2, String str, ScrollState scrollState, final EditorDraft editorDraft, final WorkbenchState workbenchState, BoxWithConstraintsScope BoxWithConstraints, Composer composer, int i) {
        List<Triple> listOf;
        float f;
        String str2;
        char c;
        char c2;
        Triple triple;
        Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
        ComposerKt.sourceInformation(composer, "C324@21515L7,328@21820L1541:EditorScreens.kt#o00eoc");
        int i2 = (i & 6) == 0 ? i | (composer.changed(BoxWithConstraints) ? 4 : 2) : i;
        if (composer.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1725247323, i2, -1, "com.example.xie.workbench.TextEditorToolbar.<anonymous>.<anonymous> (EditorScreens.kt:323)");
            }
            float m8149constructorimpl = C0747Dp.m8149constructorimpl(z ? 4.0f : 2.0f);
            ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = composer.consume(localDensity);
            ComposerKt.sourceInformationMarkerEnd(composer);
            float coerceAtLeast = RangesKt.coerceAtLeast(((Density) consume).getFontScale(), 1.0f);
            float m8163unboximpl = ((C0747Dp) RangesKt.coerceIn(C0747Dp.m8147boximpl(C0747Dp.m8149constructorimpl(C0747Dp.m8149constructorimpl(BoxWithConstraints.mo1343getMaxWidthD9Ej5fM() - C0747Dp.m8149constructorimpl((r6 - 1) * m8149constructorimpl)) / (z2 ? 6.5f : z ? 5 : 6))), C0747Dp.m8147boximpl(C0747Dp.m8149constructorimpl(C0747Dp.m8149constructorimpl(z2 ? 28.0f : 32.0f) * coerceAtLeast)), C0747Dp.m8147boximpl(C0747Dp.m8149constructorimpl(C0747Dp.m8149constructorimpl(76.0f) * coerceAtLeast)))).m8163unboximpl();
            Modifier horizontalScroll$default = ScrollKt.horizontalScroll$default(TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), str + "_menu_scroll"), scrollState, false, null, false, 14, null);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical m1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(m8149constructorimpl);
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(m1317spacedBy0680j_4, centerVertically, composer, 48);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, horizontalScroll$default);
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
            ComposerKt.sourceInformationMarkerStart(composer, 27962260, "C341@23023L41,343@23222L20,343@23270L77,343@23156L191:EditorScreens.kt#o00eoc");
            composer.startReplaceGroup(-1384558448);
            ComposerKt.sourceInformation(composer, "*339@22815L21,339@22910L78,339@22769L219");
            if (z2) {
                Triple[] tripleArr = new Triple[3];
                if (editorDraft.getMode() == CreationMode.TABLE) {
                    c2 = 2;
                    c = 1;
                    triple = new Triple("打开", "tableOpen", "table_open");
                } else {
                    c = 1;
                    c2 = 2;
                    triple = new Triple("添加", "lessonAdd", "lesson_add");
                }
                tripleArr[0] = triple;
                tripleArr[c] = new Triple("文字框", "lessonTextBox", "lesson_text_box");
                tripleArr[c2] = new Triple("选择字体", "fontSelection", "open_font_selection");
                listOf = CollectionsKt.listOf((Object[]) tripleArr);
            } else {
                listOf = CollectionsKt.listOf((Object[]) new Triple[]{new Triple("输入内容", TextBundle.TEXT_ENTRY, "open_text"), new Triple("页面参数", "parameters", "open_parameters"), new Triple("选择字体", "fontSelection", "open_font_selection")});
            }
            for (Triple triple2 : listOf) {
                String str3 = (String) triple2.component1();
                final String str4 = (String) triple2.component2();
                String str5 = (String) triple2.component3();
                int hashCode2 = str4.hashCode();
                if (hashCode2 == 3556653) {
                    if (str4.equals(TextBundle.TEXT_ENTRY)) {
                        str2 = "内容";
                    }
                    str2 = str3;
                } else if (hashCode2 != 452062717) {
                    if (hashCode2 == 458736106 && str4.equals("parameters")) {
                        str2 = "参数";
                    }
                    str2 = str3;
                } else {
                    if (str4.equals("fontSelection")) {
                        str2 = "字体";
                    }
                    str2 = str3;
                }
                Modifier noteDemoTarget = NoteDemoControlsKt.noteDemoTarget(TestTagKt.testTag(Modifier.INSTANCE, str5), str3, composer, 0);
                float m8149constructorimpl2 = Intrinsics.areEqual(str4, "lessonTextBox") ? C0747Dp.m8149constructorimpl(1.5f * m8163unboximpl) : m8163unboximpl;
                ComposerKt.sourceInformationMarkerStart(composer, 1533859210, "CC(remember):EditorScreens.kt#9igjgp");
                boolean changed = composer.changed(str4) | composer.changedInstance(workbenchState);
                Object rememberedValue = composer.rememberedValue();
                if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function0() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda32
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return EditorScreensKt.m127xebfe4e6e(str4, workbenchState);
                        }
                    };
                    composer.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                m8610EditorMenuButtonhGBTI10(str2, noteDemoTarget, false, m8149constructorimpl2, (Function0) rememberedValue, composer, 0, 4);
            }
            composer.endReplaceGroup();
            NoteEditorKt.m8685TextLayoutButtonTDGSqEk(workbenchState, editorDraft, m8163unboximpl, composer, 0);
            if (z) {
                f = m8163unboximpl;
                composer.startReplaceGroup(6046499);
            } else {
                composer.startReplaceGroup(-1384539188);
                ComposerKt.sourceInformation(composer, "342@23094L45");
                f = m8163unboximpl;
                NoteEditorKt.m8684NoteColorButtonuFdPcIQ(workbenchState, f, editorDraft.getMode(), composer, 0, 0);
            }
            composer.endReplaceGroup();
            Modifier noteDemoTarget2 = NoteDemoControlsKt.noteDemoTarget(TestTagKt.testTag(Modifier.INSTANCE, "save_creation_template"), "模版", composer, 54);
            ComposerKt.sourceInformationMarkerStart(composer, -1384533524, "CC(remember):EditorScreens.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(workbenchState) | composer.changedInstance(editorDraft);
            Object rememberedValue2 = composer.rememberedValue();
            if (changedInstance || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda34
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return EditorScreensKt.m128xb26e0a1a(WorkbenchState.this, editorDraft);
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            m8610EditorMenuButtonhGBTI10("模版", noteDemoTarget2, false, f, (Function0) rememberedValue2, composer, 6, 4);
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
}
