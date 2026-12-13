package com.example.xie.workbench;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.BorderStrokeKt;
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
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.AndroidMenu_androidKt;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.IconButtonColors;
import androidx.compose.material3.IconButtonDefaults;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.RadioButtonKt;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.p000ui.Alignment;
import androidx.compose.p000ui.ComposedModifierKt;
import androidx.compose.p000ui.Modifier;
import androidx.compose.p000ui.draw.ClipKt;
import androidx.compose.p000ui.draw.DrawModifierKt;
import androidx.compose.p000ui.geometry.CornerRadius;
import androidx.compose.p000ui.geometry.Offset;
import androidx.compose.p000ui.geometry.Size;
import androidx.compose.p000ui.graphics.AndroidCanvas_androidKt;
import androidx.compose.p000ui.graphics.Color;
import androidx.compose.p000ui.graphics.ColorKt;
import androidx.compose.p000ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.p000ui.graphics.GraphicsLayerScope;
import androidx.compose.p000ui.graphics.RectangleShapeKt;
import androidx.compose.p000ui.graphics.Shape;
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
import androidx.compose.p000ui.unit.C1364Dp;
import androidx.compose.p000ui.unit.Density;
import androidx.compose.p000ui.unit.DpKt;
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
import androidx.profileinstaller.ProfileVerifier;
import com.example.xie.p003ui.theme.CloudColors;
import com.example.xie.workbench.auth.FeedbackClient;
import com.example.xie.workbench.fondant.FondantPreviewKt;
import com.example.xie.workbench.fondant.FondantWorkspace;
import com.example.xie.workbench.lesson.LessonDocumentKt;
import com.example.xie.workbench.lesson.LessonElement;
import com.example.xie.workbench.lesson.LessonOriginDragKt;
import com.example.xie.workbench.lesson.LessonPage;
import com.example.xie.workbench.lesson.LessonPreviewKt;
import com.example.xie.workbench.lesson.LessonTableHandleKt;
import com.example.xie.workbench.lesson.LessonTextBoxHandlesKt;
import com.example.xie.workbench.localization.LocalizedUiKt;
import com.example.xie.workbench.localization.UiLanguage;
import com.example.xie.workbench.localization.UiRuntime;
import com.example.xie.workbench.machine.MachineConnectionState;
import com.example.xie.workbench.machine.MotionController;
import com.example.xie.workbench.table.TableRotationKt;
import com.example.xie.workbench.writing.InkBounds;
import com.example.xie.workbench.writing.NoteEditorKt;
import com.example.xie.workbench.writing.PathDocument;
import com.example.xie.workbench.writing.PathPreviewKt;
import com.example.xie.workbench.writing.PenPoint;
import com.example.xie.workbench.writing.WritingEffects;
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

/* JADX INFO: compiled from: EditorScreens.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000f\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0006\u001a\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003\u001a4\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0015\b\u0002\u0010\n\u001a\u000f\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000b¢\u0006\u0002\b\fH\u0007¢\u0006\u0002\u0010\r\u001a\u001d\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0010H\u0003¢\u0006\u0002\u0010\u0011\u001a\u0015\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0003¢\u0006\u0002\u0010\u0013\u001aS\u0010\u0014\u001a\u00020\u00052\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u001b2\u001c\u0010\u001c\u001a\u0018\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u00050\u001d¢\u0006\u0002\b\f¢\u0006\u0002\b\u001fH\u0003¢\u0006\u0002\u0010 \u001a\u001d\u0010!\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0003¢\u0006\u0002\u0010\"\u001a\u001d\u0010#\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0010H\u0003¢\u0006\u0002\u0010\u0011\u001aC\u0010$\u001a\u00020\u00052\u0006\u0010%\u001a\u00020\u00012\b\b\u0002\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010&\u001a\u00020'2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00050\u000bH\u0001¢\u0006\u0004\b(\u0010)\u001aK\u0010*\u001a\u00020\u00052\u0006\u0010%\u001a\u00020\u00012\b\b\u0002\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010&\u001a\u00020'2\b\b\u0002\u0010+\u001a\u00020'2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00050\u000bH\u0003¢\u0006\u0004\b,\u0010-\u001a\u001d\u0010.\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0003¢\u0006\u0002\u0010\"\u001aI\u0010/\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0016\u001a\u00020\u00172\n\b\u0002\u00100\u001a\u0004\u0018\u0001012\b\b\u0002\u00102\u001a\u00020\u00192\b\b\u0002\u00103\u001a\u00020\u00192\b\b\u0002\u00104\u001a\u00020\u0019H\u0007¢\u0006\u0002\u00105¨\u00066²\u0006\n\u00107\u001a\u00020\u0019X\u008a\u008e\u0002²\u0006\n\u00107\u001a\u00020\u0019X\u008a\u008e\u0002"}, m444d2 = {"measureLabel", "", "value", "", "EditorScreen", "", "state", "Lcom/example/xie/workbench/WorkbenchState;", "mode", "Lcom/example/xie/workbench/CreationMode;", "demoMenu", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "(Lcom/example/xie/workbench/WorkbenchState;Lcom/example/xie/workbench/CreationMode;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "PageRotationButton", "draft", "Lcom/example/xie/workbench/EditorDraft;", "(Lcom/example/xie/workbench/WorkbenchState;Lcom/example/xie/workbench/EditorDraft;Landroidx/compose/runtime/Composer;I)V", "CreationMenu", "(Lcom/example/xie/workbench/WorkbenchState;Landroidx/compose/runtime/Composer;I)V", "PreviewActionButton", "onClick", "modifier", "Landroidx/compose/ui/Modifier;", "enabled", "", "contentPadding", "Landroidx/compose/foundation/layout/PaddingValues;", "content", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/RowScope;", "Lkotlin/ExtensionFunctionType;", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/foundation/layout/PaddingValues;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "FondantToolbar", "(Lcom/example/xie/workbench/WorkbenchState;Lcom/example/xie/workbench/CreationMode;Landroidx/compose/runtime/Composer;I)V", "TextEditorToolbar", "EditorMenuButton", TextBundle.TEXT_ENTRY, "minimumWidth", "Landroidx/compose/ui/unit/Dp;", "EditorMenuButton-hGBTI10", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;ZFLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "PreviewPageButton", "horizontalPadding", "PreviewPageButton-nSlTg7c", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;ZFFLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "EditorHistoryActions", "PaperPreview", "runningProgress", "", "showRulers", "showCoordinates", "framed", "(Lcom/example/xie/workbench/EditorDraft;Landroidx/compose/ui/Modifier;Ljava/lang/Integer;ZZZLandroidx/compose/runtime/Composer;II)V", "app", "expanded"}, m445k = 2, m446mv = {2, 2, 0}, m448xi = 48)
public final class EditorScreensKt {

    /* JADX INFO: compiled from: EditorScreens.kt */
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
        String str = String.format(Locale.US, "%.1f", Arrays.copyOf(new Object[]{Float.valueOf(f)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x021c  */
    /* JADX WARN: Code duplicated, block: B:104:0x0225  */
    /* JADX WARN: Code duplicated, block: B:107:0x022b  */
    /* JADX WARN: Code duplicated, block: B:109:0x0233  */
    /* JADX WARN: Code duplicated, block: B:110:0x0259  */
    /* JADX WARN: Code duplicated, block: B:112:0x026d  */
    /* JADX WARN: Code duplicated, block: B:115:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:118:0x0304  */
    /* JADX WARN: Code duplicated, block: B:120:0x0309  */
    /* JADX WARN: Code duplicated, block: B:123:0x0314  */
    /* JADX WARN: Code duplicated, block: B:125:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x0068  */
    /* JADX WARN: Code duplicated, block: B:31:0x006a  */
    /* JADX WARN: Code duplicated, block: B:34:0x0073 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x0075  */
    /* JADX WARN: Code duplicated, block: B:36:0x0077  */
    /* JADX WARN: Code duplicated, block: B:39:0x007e  */
    /* JADX WARN: Code duplicated, block: B:42:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:43:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:46:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:47:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:50:0x0102  */
    /* JADX WARN: Code duplicated, block: B:51:0x0107  */
    /* JADX WARN: Code duplicated, block: B:53:0x010d  */
    /* JADX WARN: Code duplicated, block: B:54:0x0114  */
    /* JADX WARN: Code duplicated, block: B:57:0x011d  */
    /* JADX WARN: Code duplicated, block: B:58:0x0120  */
    /* JADX WARN: Code duplicated, block: B:61:0x0134  */
    /* JADX WARN: Code duplicated, block: B:62:0x0136  */
    /* JADX WARN: Code duplicated, block: B:67:0x0145  */
    /* JADX WARN: Code duplicated, block: B:70:0x0175  */
    /* JADX WARN: Code duplicated, block: B:71:0x0177  */
    /* JADX WARN: Code duplicated, block: B:76:0x0190  */
    /* JADX WARN: Code duplicated, block: B:79:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:80:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:85:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:89:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:91:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:92:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:97:0x0209 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:98:0x020b  */
    /* JADX WARN: Code duplicated, block: B:99:0x0210  */
    public static final void EditorScreen(final WorkbenchState state, final CreationMode mode, Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i, final int i2) {
        int i3;
        Function2<? super Composer, ? super Integer, Unit> function3;
        boolean z;
        Composer composer2;
        final Function2<? super Composer, ? super Integer, Unit> function4;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        final Function2<? super Composer, ? super Integer, Unit> function5;
        WorkbenchState.WritingResult writingResult;
        MachineConnectionState machine;
        final MotionController motion;
        float fCoerceAtLeast;
        float fM8149constructorimpl;
        boolean z2;
        NoteDemoStep noteDemoStep;
        final boolean z3;
        String id;
        float f;
        float fM8149constructorimpl2;
        int i4;
        boolean z4;
        Object objRememberedValue;
        boolean z5;
        boolean zChanged;
        Object objRememberedValue2;
        boolean z6;
        boolean zChanged2;
        Object objRememberedValue3;
        final MutableState mutableState;
        LessonPage lessonPagePage;
        List<LessonElement> elements;
        boolean zChanged3;
        Object objRememberedValue4;
        InkBounds inkBoundsTableBounds;
        final InkBounds inkBounds;
        String origin;
        final PenPoint penPointWritingOrigin;
        Object objRememberedValue5;
        Offset offset;
        PenPoint penPoint;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(mode, "mode");
        Composer composerStartRestartGroup = composer.startRestartGroup(-8390154);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(EditorScreen)N(state,mode,demoMenu)60@2738L7,65@2955L7,68@3098L75,69@3199L88,70@3315L88,72@3506L60,76@3846L7,77@3905L37,78@3990L11622,78@3947L11665:EditorScreens.kt#o00eoc");
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(state) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(mode.ordinal()) ? 32 : 16;
        }
        int i5 = i2 & 4;
        if (i5 == 0) {
            if ((i & KyberEngine.KyberPolyBytes) == 0) {
                function3 = function2;
                i3 |= composerStartRestartGroup.changedInstance(function3) ? 256 : 128;
            }
            if ((i3 & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                function4 = function3;
            } else {
                if (i5 != 0) {
                    function5 = null;
                } else {
                    function5 = function3;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-8390154, i3, -1, "com.example.xie.workbench.EditorScreen (EditorScreens.kt:54)");
                }
                final EditorDraft editorDraft = (EditorDraft) MapsKt.getValue(state.getDrafts(), mode);
                final int iPageCount = state.pageCount(editorDraft);
                final boolean zUsesRealPath = state.usesRealPath(editorDraft);
                writingResult = state.writingResult(editorDraft);
                machine = state.getMachine();
                if (machine != null) {
                    motion = machine.getMotion();
                } else {
                    motion = null;
                }
                ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume = composerStartRestartGroup.consume(localDensity);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                fCoerceAtLeast = RangesKt.coerceAtLeast(((Density) objConsume).getFontScale(), 1.0f);
                final float fM8149constructorimpl3 = C1364Dp.m8149constructorimpl(C1364Dp.m8149constructorimpl(60.0f) * fCoerceAtLeast);
                final float fM8149constructorimpl4 = C1364Dp.m8149constructorimpl(18.0f);
                fM8149constructorimpl = C1364Dp.m8149constructorimpl(8.0f);
                if (mode == CreationMode.FONDANT) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                ProvidableCompositionLocal<NoteDemoStep> localNoteDemo = NoteDemoControlsKt.getLocalNoteDemo();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume2 = composerStartRestartGroup.consume(localNoteDemo);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                noteDemoStep = (NoteDemoStep) objConsume2;
                if (noteDemoStep != null) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (noteDemoStep != null) {
                    id = noteDemoStep.getId();
                } else {
                    id = null;
                }
                if (Intrinsics.areEqual(id, "fondant_pages")) {
                    f = 12.0f;
                } else {
                    f = 4.0f;
                }
                fM8149constructorimpl2 = C1364Dp.m8149constructorimpl(f);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 527020961, "CC(remember):EditorScreens.kt#9igjgp");
                i4 = i3 & 112;
                if (i4 == 32) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!z4 || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Offset.m5110boximpl(Offset.INSTANCE.m5137getZeroF1C5BW0()), null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                final MutableState mutableState2 = (MutableState) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                int page = editorDraft.getPage();
                String activeId = editorDraft.getLesson().getActiveId();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 527024206, "CC(remember):EditorScreens.kt#9igjgp");
                if (i4 == 32) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                zChanged = z5 | composerStartRestartGroup.changed(page) | composerStartRestartGroup.changed(activeId);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (!zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    MutableState mutableStateMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default);
                    objRememberedValue2 = mutableStateMutableStateOf$default;
                }
                final MutableState mutableState3 = (MutableState) objRememberedValue2;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                int page2 = editorDraft.getPage();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 527027918, "CC(remember):EditorScreens.kt#9igjgp");
                if (i4 == 32) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                zChanged2 = composerStartRestartGroup.changed(page2) | z6;
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (!zChanged2 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    MutableState mutableStateMutableStateOf$default2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default2);
                    objRememberedValue3 = mutableStateMutableStateOf$default2;
                }
                mutableState = (MutableState) objRememberedValue3;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                lessonPagePage = editorDraft.getLesson().page(editorDraft.getPage());
                if (!mode.isPageEditor()) {
                    lessonPagePage = null;
                }
                if (lessonPagePage != null) {
                    elements = lessonPagePage.getElements();
                } else {
                    elements = null;
                }
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 527034002, "CC(remember):EditorScreens.kt#9igjgp");
                zChanged3 = composerStartRestartGroup.changed(elements);
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (!zChanged3 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    if (lessonPagePage != null) {
                        inkBoundsTableBounds = LessonDocumentKt.tableBounds(lessonPagePage);
                    } else {
                        inkBoundsTableBounds = null;
                    }
                    composerStartRestartGroup.updateRememberedValue(inkBoundsTableBounds);
                    objRememberedValue4 = inkBoundsTableBounds;
                }
                inkBounds = (InkBounds) objRememberedValue4;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (lessonPagePage != null) {
                    origin = state.getCoordinateConfig().getOrigin();
                } else {
                    origin = "";
                }
                final boolean z7 = z2;
                if (lessonPagePage != null) {
                    offset = (Offset) mutableState.getValue();
                    if (offset != null) {
                        long jM5131unboximpl = offset.m5131unboximpl();
                        penPoint = new PenPoint(Float.intBitsToFloat((int) (jM5131unboximpl >> 32)), Float.intBitsToFloat((int) (jM5131unboximpl & BodyPartID.bodyIdMax)));
                    } else {
                        penPoint = new PenPoint(0.0f, 0.0f);
                    }
                    penPointWritingOrigin = LessonDocumentKt.writingOrigin(lessonPagePage, origin, inkBounds, penPoint);
                } else {
                    fM8149constructorimpl = fM8149constructorimpl;
                    writingResult = writingResult;
                    fCoerceAtLeast = fCoerceAtLeast;
                    fM8149constructorimpl2 = fM8149constructorimpl2;
                    penPointWritingOrigin = null;
                }
                ProvidableCompositionLocal<UiLanguage> localUiLanguage = LocalizedUiKt.getLocalUiLanguage();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume3 = composerStartRestartGroup.consume(localUiLanguage);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                final boolean zAreEqual = Intrinsics.areEqual(((UiLanguage) objConsume3).getLocale().getLanguage(), "zh");
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 527046747, "CC(remember):EditorScreens.kt#9igjgp");
                objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue5 = BringIntoViewRequesterKt.BringIntoViewRequester();
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                }
                final BringIntoViewRequester bringIntoViewRequester = (BringIntoViewRequester) objRememberedValue5;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                final LessonPage lessonPage = lessonPagePage;
                final float f2 = fM8149constructorimpl2;
                final WorkbenchState.WritingResult writingResult2 = writingResult;
                final float f3 = fM8149constructorimpl;
                final String str = origin;
                final float f4 = fCoerceAtLeast;
                composer2 = composerStartRestartGroup;
                BoxWithConstraintsKt.BoxWithConstraints(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), null, false, ComposableLambdaKt.rememberComposableLambda(1582788940, true, new Function3() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda38
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return EditorScreensKt.EditorScreen$lambda$50(f4, z7, zAreEqual, fM8149constructorimpl3, fM8149constructorimpl4, f3, mode, state, bringIntoViewRequester, f2, editorDraft, zUsesRealPath, writingResult2, function5, mutableState3, mutableState, motion, z3, lessonPage, penPointWritingOrigin, mutableState2, inkBounds, str, iPageCount, (BoxWithConstraintsScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composer2, 54), composer2, 3078, 6);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function4 = function5;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda39
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return EditorScreensKt.EditorScreen$lambda$51(state, mode, function4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= KyberEngine.KyberPolyBytes;
        function3 = function2;
        if ((i3 & 147) != 146) {
            z = true;
        } else {
            z = false;
        }
        if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
            function4 = function3;
        } else {
            if (i5 != 0) {
                function5 = null;
            } else {
                function5 = function3;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-8390154, i3, -1, "com.example.xie.workbench.EditorScreen (EditorScreens.kt:54)");
            }
            final EditorDraft editorDraft2 = (EditorDraft) MapsKt.getValue(state.getDrafts(), mode);
            final int iPageCount2 = state.pageCount(editorDraft2);
            final boolean zUsesRealPath2 = state.usesRealPath(editorDraft2);
            writingResult = state.writingResult(editorDraft2);
            machine = state.getMachine();
            if (machine != null) {
                motion = machine.getMotion();
            } else {
                motion = null;
            }
            ProvidableCompositionLocal<Density> localDensity2 = CompositionLocalsKt.getLocalDensity();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume4 = composerStartRestartGroup.consume(localDensity2);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            fCoerceAtLeast = RangesKt.coerceAtLeast(((Density) objConsume4).getFontScale(), 1.0f);
            final float fM8149constructorimpl5 = C1364Dp.m8149constructorimpl(C1364Dp.m8149constructorimpl(60.0f) * fCoerceAtLeast);
            final float fM8149constructorimpl6 = C1364Dp.m8149constructorimpl(18.0f);
            fM8149constructorimpl = C1364Dp.m8149constructorimpl(8.0f);
            if (mode == CreationMode.FONDANT) {
                z2 = true;
            } else {
                z2 = false;
            }
            ProvidableCompositionLocal<NoteDemoStep> localNoteDemo2 = NoteDemoControlsKt.getLocalNoteDemo();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume5 = composerStartRestartGroup.consume(localNoteDemo2);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            noteDemoStep = (NoteDemoStep) objConsume5;
            if (noteDemoStep != null) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (noteDemoStep != null) {
                id = noteDemoStep.getId();
            } else {
                id = null;
            }
            if (Intrinsics.areEqual(id, "fondant_pages")) {
                f = 12.0f;
            } else {
                f = 4.0f;
            }
            fM8149constructorimpl2 = C1364Dp.m8149constructorimpl(f);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 527020961, "CC(remember):EditorScreens.kt#9igjgp");
            i4 = i3 & 112;
            if (i4 == 32) {
                z4 = true;
            } else {
                z4 = false;
            }
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (!z4) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Offset.m5110boximpl(Offset.INSTANCE.m5137getZeroF1C5BW0()), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Offset.m5110boximpl(Offset.INSTANCE.m5137getZeroF1C5BW0()), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final MutableState mutableState4 = (MutableState) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            int page3 = editorDraft2.getPage();
            String activeId2 = editorDraft2.getLesson().getActiveId();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 527024206, "CC(remember):EditorScreens.kt#9igjgp");
            if (i4 == 32) {
                z5 = true;
            } else {
                z5 = false;
            }
            zChanged = z5 | composerStartRestartGroup.changed(page3) | composerStartRestartGroup.changed(activeId2);
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (!zChanged) {
                MutableState mutableStateMutableStateOf$default3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default3);
                objRememberedValue2 = mutableStateMutableStateOf$default3;
            } else {
                MutableState mutableStateMutableStateOf$default4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default4);
                objRememberedValue2 = mutableStateMutableStateOf$default4;
            }
            final MutableState mutableState5 = (MutableState) objRememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            int page4 = editorDraft2.getPage();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 527027918, "CC(remember):EditorScreens.kt#9igjgp");
            if (i4 == 32) {
                z6 = true;
            } else {
                z6 = false;
            }
            zChanged2 = composerStartRestartGroup.changed(page4) | z6;
            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (!zChanged2) {
                MutableState mutableStateMutableStateOf$default5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default5);
                objRememberedValue3 = mutableStateMutableStateOf$default5;
            } else {
                MutableState mutableStateMutableStateOf$default6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default6);
                objRememberedValue3 = mutableStateMutableStateOf$default6;
            }
            mutableState = (MutableState) objRememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            lessonPagePage = editorDraft2.getLesson().page(editorDraft2.getPage());
            if (!mode.isPageEditor()) {
                lessonPagePage = null;
            }
            if (lessonPagePage != null) {
                elements = lessonPagePage.getElements();
            } else {
                elements = null;
            }
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 527034002, "CC(remember):EditorScreens.kt#9igjgp");
            zChanged3 = composerStartRestartGroup.changed(elements);
            objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (!zChanged3) {
                if (lessonPagePage != null) {
                    inkBoundsTableBounds = LessonDocumentKt.tableBounds(lessonPagePage);
                } else {
                    inkBoundsTableBounds = null;
                }
                composerStartRestartGroup.updateRememberedValue(inkBoundsTableBounds);
                objRememberedValue4 = inkBoundsTableBounds;
            } else {
                if (lessonPagePage != null) {
                    inkBoundsTableBounds = LessonDocumentKt.tableBounds(lessonPagePage);
                } else {
                    inkBoundsTableBounds = null;
                }
                composerStartRestartGroup.updateRememberedValue(inkBoundsTableBounds);
                objRememberedValue4 = inkBoundsTableBounds;
            }
            inkBounds = (InkBounds) objRememberedValue4;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (lessonPagePage != null) {
                origin = state.getCoordinateConfig().getOrigin();
            } else {
                origin = "";
            }
            final boolean z8 = z2;
            if (lessonPagePage != null) {
                offset = (Offset) mutableState.getValue();
                if (offset != null) {
                    long jM5131unboximpl2 = offset.m5131unboximpl();
                    penPoint = new PenPoint(Float.intBitsToFloat((int) (jM5131unboximpl2 >> 32)), Float.intBitsToFloat((int) (jM5131unboximpl2 & BodyPartID.bodyIdMax)));
                } else {
                    penPoint = new PenPoint(0.0f, 0.0f);
                }
                penPointWritingOrigin = LessonDocumentKt.writingOrigin(lessonPagePage, origin, inkBounds, penPoint);
            } else {
                fM8149constructorimpl = fM8149constructorimpl;
                writingResult = writingResult;
                fCoerceAtLeast = fCoerceAtLeast;
                fM8149constructorimpl2 = fM8149constructorimpl2;
                penPointWritingOrigin = null;
            }
            ProvidableCompositionLocal<UiLanguage> localUiLanguage2 = LocalizedUiKt.getLocalUiLanguage();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume6 = composerStartRestartGroup.consume(localUiLanguage2);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final boolean zAreEqual2 = Intrinsics.areEqual(((UiLanguage) objConsume6).getLocale().getLanguage(), "zh");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 527046747, "CC(remember):EditorScreens.kt#9igjgp");
            objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = BringIntoViewRequesterKt.BringIntoViewRequester();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            final BringIntoViewRequester bringIntoViewRequester2 = (BringIntoViewRequester) objRememberedValue5;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final LessonPage lessonPage2 = lessonPagePage;
            final float f5 = fM8149constructorimpl2;
            final WorkbenchState.WritingResult writingResult3 = writingResult;
            final float f6 = fM8149constructorimpl;
            final String str2 = origin;
            final float f7 = fCoerceAtLeast;
            composer2 = composerStartRestartGroup;
            BoxWithConstraintsKt.BoxWithConstraints(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), null, false, ComposableLambdaKt.rememberComposableLambda(1582788940, true, new Function3() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda38
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return EditorScreensKt.EditorScreen$lambda$50(f7, z8, zAreEqual2, fM8149constructorimpl5, fM8149constructorimpl6, f6, mode, state, bringIntoViewRequester2, f5, editorDraft2, zUsesRealPath2, writingResult3, function5, mutableState5, mutableState, motion, z3, lessonPage2, penPointWritingOrigin, mutableState4, inkBounds, str2, iPageCount2, (BoxWithConstraintsScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer2, 54), composer2, 3078, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            function4 = function5;
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda39
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return EditorScreensKt.EditorScreen$lambda$51(state, mode, function4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit EditorScreen$lambda$50(float f, final boolean z, boolean z2, final float f2, float f3, final float f4, final CreationMode creationMode, final WorkbenchState workbenchState, BringIntoViewRequester bringIntoViewRequester, float f5, final EditorDraft editorDraft, final boolean z3, final WorkbenchState.WritingResult writingResult, Function2 function2, final MutableState mutableState, final MutableState mutableState2, final MotionController motionController, final boolean z4, final LessonPage lessonPage, final PenPoint penPoint, final MutableState mutableState3, final InkBounds inkBounds, final String str, final int i, BoxWithConstraintsScope BoxWithConstraints, Composer composer, int i2) {
        int i3;
        float fM8163unboximpl;
        float fM8163unboximpl2;
        Modifier.Companion companionVerticalScroll$default;
        int i4;
        Composer composer2;
        String missingCharacters;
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
            boolean z5 = C1364Dp.m8148compareTo0680j_4(BoxWithConstraints.mo1342getMaxHeightD9Ej5fM(), C1364Dp.m8149constructorimpl(560.0f)) < 0 || f > 1.3f;
            if (z) {
                fM8163unboximpl = ((C1364Dp) ComparisonsKt.minOf(C1364Dp.m8147boximpl(z2 ? f2 : C1364Dp.m8149constructorimpl(C1364Dp.m8149constructorimpl(96.0f) * f)), RangesKt.coerceAtLeast(C1364Dp.m8147boximpl(C1364Dp.m8149constructorimpl(C1364Dp.m8149constructorimpl(C1364Dp.m8149constructorimpl(BoxWithConstraints.mo1343getMaxWidthD9Ej5fM() - C1364Dp.m8149constructorimpl(2.0f * f3)) - C1364Dp.m8149constructorimpl(4.0f * f4)) / 3.0f)), C1364Dp.m8147boximpl(C1364Dp.m8149constructorimpl(0.0f))))).m8163unboximpl();
            } else {
                fM8163unboximpl = f2;
            }
            int i5 = WhenMappings.$EnumSwitchMapping$0[creationMode.ordinal()];
            if (i5 == 1) {
                fM8163unboximpl2 = ((C1364Dp) ComparisonsKt.minOf(C1364Dp.m8147boximpl(C1364Dp.m8149constructorimpl(350.0f)), RangesKt.coerceAtLeast(C1364Dp.m8147boximpl(C1364Dp.m8149constructorimpl(BoxWithConstraints.mo1342getMaxHeightD9Ej5fM() - C1364Dp.m8149constructorimpl(12.0f))), C1364Dp.m8147boximpl(C1364Dp.m8149constructorimpl(160.0f))))).m8163unboximpl();
            } else if (i5 == 2) {
                fM8163unboximpl2 = ((C1364Dp) ComparisonsKt.minOf(C1364Dp.m8147boximpl(C1364Dp.m8149constructorimpl(350.0f)), RangesKt.coerceAtLeast(C1364Dp.m8147boximpl(C1364Dp.m8149constructorimpl(BoxWithConstraints.mo1342getMaxHeightD9Ej5fM() - C1364Dp.m8149constructorimpl(12.0f))), C1364Dp.m8147boximpl(C1364Dp.m8149constructorimpl(220.0f))))).m8163unboximpl();
            } else {
                if (i5 != 3 && i5 != 4 && i5 != 5) {
                    throw new NoWhenBranchMatchedException();
                }
                fM8163unboximpl2 = C1364Dp.m8149constructorimpl(350.0f);
            }
            if (creationMode != CreationMode.GRID) {
                composer.startReplaceGroup(-1584590314);
            } else {
                composer.startReplaceGroup(-1579894806);
                ComposerKt.sourceInformation(composer, "91@4781L201,91@4738L244");
                Boolean boolValueOf = Boolean.valueOf(workbenchState.getGridPreviewRequested$app());
                ComposerKt.sourceInformationMarkerStart(composer, 641774069, "CC(remember):EditorScreens.kt#9igjgp");
                boolean zChangedInstance = composer.changedInstance(workbenchState) | composer.changed(z5) | composer.changedInstance(bringIntoViewRequester);
                EditorScreensKt$EditorScreen$1$1$1 editorScreensKt$EditorScreen$1$1$1RememberedValue = composer.rememberedValue();
                if (zChangedInstance || editorScreensKt$EditorScreen$1$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                    editorScreensKt$EditorScreen$1$1$1RememberedValue = new EditorScreensKt$EditorScreen$1$1$1(workbenchState, z5, bringIntoViewRequester, null);
                    composer.updateRememberedValue(editorScreensKt$EditorScreen$1$1$1RememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                EffectsKt.LaunchedEffect(boolValueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) editorScreensKt$EditorScreen$1$1$1RememberedValue, composer, 0);
            }
            composer.endReplaceGroup();
            Modifier modifierTestTag = TestTagKt.testTag(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), "editor_" + creationMode.name());
            if (z5) {
                composer.startReplaceGroup(641783761);
                ComposerKt.sourceInformation(composer, "98@5104L21");
                companionVerticalScroll$default = ScrollKt.verticalScroll$default(Modifier.INSTANCE, ScrollKt.rememberScrollState(0, composer, 0, 1), false, null, false, 14, null);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(641785108);
                composer.endReplaceGroup();
                companionVerticalScroll$default = Modifier.INSTANCE;
            }
            Modifier modifierM1451paddingqDBjuR0$default = PaddingKt.m1451paddingqDBjuR0$default(PaddingKt.m1449paddingVpY3zN4$default(modifierTestTag.then(companionVerticalScroll$default), f3, 0.0f, 2, null), 0.0f, C1364Dp.m8149constructorimpl(8.0f), 0.0f, f5, 5, null);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(10.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer, 6);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierM1451paddingqDBjuR0$default);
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
            ComposerKt.sourceInformationMarkerStart(composer, 1531261930, "C100@5301L414,114@6338L25,115@6376L6932,203@13790L23,205@14026L1570,203@13706L1890:EditorScreens.kt#o00eoc");
            Modifier modifierTestTag2 = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "creation_header");
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_5 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(4.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_5, centerVertically, composer, 54);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, modifierTestTag2);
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
            ComposerKt.sourceInformationMarkerStart(composer, -1406289077, "C102@5491L174,105@5682L19:EditorScreens.kt#o00eoc");
            Modifier modifierWeight$default = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer, modifierWeight$default);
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
            Composer composerM4636constructorimpl3 = Updater.m4636constructorimpl(composer);
            Updater.m4644setimpl(composerM4636constructorimpl3, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(composerM4636constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(composerM4636constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(composerM4636constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(composerM4636constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 710131274, "C103@5601L46,103@5538L109:EditorScreens.kt#o00eoc");
            List listListOf = CollectionsKt.listOf((Object[]) new String[]{"笔记", "格子", "教案", "表格", "翻糖"});
            int iOrdinal = creationMode.ordinal();
            ComposerKt.sourceInformationMarkerStart(composer, 715646074, "CC(remember):EditorScreens.kt#9igjgp");
            boolean zChangedInstance2 = composer.changedInstance(workbenchState);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance2 || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda22
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return EditorScreensKt.m112xd15149db(workbenchState, ((Integer) obj).intValue());
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.SegmentBar(listListOf, iOrdinal, false, (Function1) objRememberedValue, composer, 6, 4);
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
                boolean zChangedInstance3 = composer.changedInstance(workbenchState) | composer.changed(creationMode.ordinal());
                Object objRememberedValue2 = composer.rememberedValue();
                if (zChangedInstance3 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function0() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda33
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return EditorScreensKt.EditorScreen$lambda$50$lambda$49$lambda$13$lambda$12(workbenchState, creationMode);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                i4 = 1525683200;
                ButtonKt.TextButton((Function0) objRememberedValue2, TestTagKt.testTag(Modifier.INSTANCE, "use_real_font"), false, null, null, null, null, null, null, ComposableSingletons$EditorScreensKt.INSTANCE.m8585getLambda$661019183$app(), composer, 805306416, Videoio.CAP_PROP_XI_DEBOUNCE_T0);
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
            Modifier modifierBringIntoViewRequester = BringIntoViewRequesterKt.bringIntoViewRequester(NoteDemoControlsKt.noteDemoTarget(TestTagKt.testTag(z6 ? SizeKt.m1479height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), fM8163unboximpl2) : ColumnScope.weight$default(columnScopeInstance, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 1.0f, false, 2, null), "creation_preview"), "preview", composer2, 48), bringIntoViewRequester);
            ComposerKt.sourceInformationMarkerStart(composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap4 = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composer2, modifierBringIntoViewRequester);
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
            Updater.m4644setimpl(composerM4636constructorimpl4, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(composerM4636constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(composerM4636constructorimpl4, Integer.valueOf(iHashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(composerM4636constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(composerM4636constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer2, -48646651, "C118@6719L4905,178@11626L1575,116@6456L6745:EditorScreens.kt#o00eoc");
            final float f6 = fM8163unboximpl;
            Composer composer3 = composer;
            PreviewViewportKt.m8617ZoomablePreviewFU0evQE((PreviewViewportState) MapsKt.getValue(workbenchState.getPreviewViewports$app(), creationMode), SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), (!z || workbenchState.getFondantEnabled()) ? CloudColors.INSTANCE.m8549getBackground0d7_KjU() : CloudColors.INSTANCE.m8553getFondant0d7_KjU(), z && workbenchState.getFondantSelecting(), ComposableLambdaKt.rememberComposableLambda(-1542300803, true, new Function3() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda44
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return EditorScreensKt.EditorScreen$lambda$50$lambda$49$lambda$36$lambda$32(f6, f2, f4, creationMode, workbenchState, editorDraft, writingResult, mutableState, mutableState2, z, motionController, z4, lessonPage, penPoint, mutableState3, inkBounds, str, (BoxScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer3, 54), ComposableLambdaKt.rememberComposableLambda(1923017500, true, new Function3() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda53
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return EditorScreensKt.EditorScreen$lambda$50$lambda$49$lambda$36$lambda$34(z, workbenchState, editorDraft, writingResult, f6, f4, z3, creationMode, mutableState, mutableState2, penPoint, mutableState3, (BoxScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer3, 54), composer3, 221232, 0);
            if (function2 != null) {
                composer3.startReplaceGroup(968472382);
                ComposerKt.sourceInformation(composer3, "195@13240L54");
                Modifier modifierAlign = boxScopeInstance2.align(Modifier.INSTANCE, Alignment.INSTANCE.getTopStart());
                ComposerKt.sourceInformationMarkerStart(composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy3 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                CompositionLocalMap currentCompositionLocalMap5 = composer3.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composer3, modifierAlign);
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
                Composer composerM4636constructorimpl5 = Updater.m4636constructorimpl(composer3);
                Updater.m4644setimpl(composerM4636constructorimpl5, measurePolicyMaybeCachedBoxMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4644setimpl(composerM4636constructorimpl5, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4640initimpl(composerM4636constructorimpl5, Integer.valueOf(iHashCode5), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4642reconcileimpl(composerM4636constructorimpl5, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4644setimpl(composerM4636constructorimpl5, modifierMaterializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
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
                if (document == null || (pages = document.getPages()) == null || (writingPage = (WritingPage) CollectionsKt.getOrNull(pages, editorDraft.getPage())) == null || (missingCharacters = writingPage.getMissingCharacters()) == null) {
                    String missingCharacters2 = document != null ? document.getMissingCharacters() : null;
                    missingCharacters = missingCharacters2 == null ? "" : missingCharacters2;
                }
                if (missingCharacters.length() > 0) {
                    composer3.startReplaceGroup(1539128830);
                    ComposerKt.sourceInformation(composer3, "201@13599L10,201@13549L130");
                    LocalizedUiKt.m8673UiTextIbK3jfQ("缺字：" + StringsKt.take(missingCharacters, 50), TestTagKt.testTag(Modifier.INSTANCE, "path_status"), CloudColors.INSTANCE.m8561getOrangeInk0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer3, MaterialTheme.$stable).getBodySmall(), false, composer, Videoio.CAP_PROP_XI_DECIMATION_VERTICAL, 0, 196600);
                    composer3 = composer;
                } else {
                    composer3.startReplaceGroup(1525683200);
                }
                composer3.endReplaceGroup();
            } else {
                composer3.startReplaceGroup(1525683200);
            }
            composer3.endReplaceGroup();
            FlowLayoutKt.FlowRow(NoteDemoControlsKt.noteDemoTarget(TestTagKt.testTag(SizeKt.m1481heightInVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), C1364Dp.m8149constructorimpl(48.0f), 0.0f, 2, null), "preview_pagination"), "pages", composer3, 54), Arrangement.INSTANCE.m1318spacedByD5KLDUw((z || creationMode.isPageEditor()) ? C1364Dp.m8149constructorimpl(8.0f) : C1364Dp.m8149constructorimpl(12.0f), Alignment.INSTANCE.getCenterHorizontally()), null, Alignment.INSTANCE.getCenterVertically(), 0, 0, ComposableLambdaKt.rememberComposableLambda(1824624551, true, new Function3() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda54
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return EditorScreensKt.EditorScreen$lambda$50$lambda$49$lambda$48(creationMode, editorDraft, i, z, workbenchState, (FlowRowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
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

    /* JADX INFO: renamed from: EditorScreen$lambda$50$lambda$49$lambda$11$lambda$10$lambda$9$lambda$8 */
    static final Unit m112xd15149db(WorkbenchState workbenchState, int i) {
        workbenchState.openEditor(CreationMode.getEntries().get(i));
        return Unit.INSTANCE;
    }

    static final Unit EditorScreen$lambda$50$lambda$49$lambda$13$lambda$12(WorkbenchState workbenchState, CreationMode creationMode) {
        workbenchState.useBundledFont(creationMode);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:128:0x0452  */
    /* JADX WARN: Code duplicated, block: B:134:0x046d  */
    /* JADX WARN: Code duplicated, block: B:141:0x04b3  */
    /* JADX WARN: Code duplicated, block: B:143:0x04d5  */
    /* JADX WARN: Code duplicated, block: B:147:0x04e0  */
    /* JADX WARN: Code duplicated, block: B:149:0x04e3  */
    /* JADX WARN: Code duplicated, block: B:150:0x04e8  */
    /* JADX WARN: Code duplicated, block: B:153:0x0536  */
    /* JADX WARN: Code duplicated, block: B:156:0x0542  */
    /* JADX WARN: Code duplicated, block: B:157:0x0546  */
    /* JADX WARN: Code duplicated, block: B:160:0x0594  */
    /* JADX WARN: Code duplicated, block: B:161:0x0599 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:162:0x059b  */
    /* JADX WARN: Code duplicated, block: B:163:0x05a0  */
    /* JADX WARN: Code duplicated, block: B:165:0x05a6  */
    /* JADX WARN: Code duplicated, block: B:166:0x05ab A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:167:0x05ad  */
    /* JADX WARN: Code duplicated, block: B:168:0x05b2  */
    /* JADX WARN: Code duplicated, block: B:171:0x05ca  */
    /* JADX WARN: Code duplicated, block: B:173:0x05d2  */
    /* JADX WARN: Code duplicated, block: B:176:0x05e5  */
    /* JADX WARN: Code duplicated, block: B:177:0x05f2  */
    /* JADX WARN: Code duplicated, block: B:179:0x0627  */
    /* JADX WARN: Code duplicated, block: B:183:0x0632  */
    /* JADX WARN: Code duplicated, block: B:187:0x064c  */
    /* JADX WARN: Code duplicated, block: B:188:0x064e  */
    /* JADX WARN: Code duplicated, block: B:191:0x0659  */
    /* JADX WARN: Code duplicated, block: B:195:0x06b2  */
    /* JADX WARN: Code duplicated, block: B:196:0x06c3  */
    /* JADX WARN: Code duplicated, block: B:199:0x06cf  */
    /* JADX WARN: Code duplicated, block: B:200:0x06e0  */
    /* JADX WARN: Code duplicated, block: B:203:0x06ec  */
    /* JADX WARN: Code duplicated, block: B:90:0x03e9  */
    static final Unit EditorScreen$lambda$50$lambda$49$lambda$36$lambda$32(float f, float f2, float f3, final CreationMode creationMode, final WorkbenchState workbenchState, EditorDraft editorDraft, WorkbenchState.WritingResult writingResult, MutableState mutableState, MutableState mutableState2, final boolean z, MotionController motionController, boolean z2, final LessonPage lessonPage, PenPoint penPoint, final MutableState mutableState3, final InkBounds inkBounds, final String str, BoxScope ZoomablePreview, Composer composer, int i) {
        int i2;
        Composer composer2;
        String str2;
        String str3;
        boolean z3;
        float f4;
        int i3;
        boolean z4;
        boolean zChangedInstance;
        Object objRememberedValue;
        Composer composer3;
        final PreviewViewportState previewViewportState;
        PageParameters parameters;
        boolean z5;
        PathDocument document;
        Function0<ComposeUiNode> constructor;
        float width;
        float height;
        boolean zChanged;
        Object objRememberedValue2;
        boolean zChangedInstance2;
        Object objRememberedValue3;
        int i4;
        Function1 function1;
        int i5;
        int i6;
        final WorkbenchState workbenchState2 = workbenchState;
        Intrinsics.checkNotNullParameter(ZoomablePreview, "$this$ZoomablePreview");
        ComposerKt.sourceInformation(composer, "C121@6931L2716:EditorScreens.kt#o00eoc");
        if ((i & 6) == 0) {
            i2 = i | (composer.changed(ZoomablePreview) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (composer.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1542300803, i2, -1, "com.example.xie.workbench.EditorScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (EditorScreens.kt:120)");
            }
            Modifier modifierM1495sizeVpY3zN4 = SizeKt.m1495sizeVpY3zN4(Modifier.INSTANCE, f, f2);
            Modifier modifierTestTag = TestTagKt.testTag(PaddingKt.m1447padding3ABfNKs(SizeKt.fillMaxWidth$default(ZoomablePreview.align(Modifier.INSTANCE, Alignment.INSTANCE.getBottomEnd()), 0.0f, 1, null), f3), "creation_output_actions");
            Arrangement.Horizontal horizontalM1318spacedByD5KLDUw = Arrangement.INSTANCE.m1318spacedByD5KLDUw(f3, Alignment.INSTANCE.getEnd());
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalM1318spacedByD5KLDUw, Alignment.INSTANCE.getTop(), composer, 6);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierTestTag);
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
            Composer composerM4636constructorimpl = Updater.m4636constructorimpl(composer);
            Updater.m4644setimpl(composerM4636constructorimpl, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(composerM4636constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(composerM4636constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(composerM4636constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(composerM4636constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 551564908, "C136@8027L75,137@8214L20,135@7978L399,150@9599L26,147@9012L613:EditorScreens.kt#o00eoc");
            final List<IntRange> listTextSelection = workbenchState2.textSelection(creationMode);
            if (listTextSelection.isEmpty()) {
                composer2 = composer;
                str2 = "CC(remember):EditorScreens.kt#9igjgp";
                str3 = "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo";
                z3 = true;
                composer2.startReplaceGroup(544374209);
            } else {
                composer.startReplaceGroup(551603409);
                ComposerKt.sourceInformation(composer, "125@7295L632");
                Modifier modifierAlign = rowScopeInstance.align(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), Alignment.INSTANCE.getCenterVertically());
                ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
                CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, modifierAlign);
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
                Composer composerM4636constructorimpl2 = Updater.m4636constructorimpl(composer);
                Updater.m4644setimpl(composerM4636constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4644setimpl(composerM4636constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4640initimpl(composerM4636constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4642reconcileimpl(composerM4636constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4644setimpl(composerM4636constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer, -605931356, "C127@7446L39,129@7656L44,130@7735L162,126@7388L509:EditorScreens.kt#o00eoc");
                ComposerKt.sourceInformationMarkerStart(composer, -158092119, "CC(remember):EditorScreens.kt#9igjgp");
                boolean zChangedInstance3 = composer.changedInstance(workbenchState2) | composer.changed(creationMode.ordinal());
                Object objRememberedValue4 = composer.rememberedValue();
                if (zChangedInstance3 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = new Function0() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return EditorScreensKt.m113x38521f74(workbenchState2, creationMode);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue4);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                Modifier.Companion companion = Modifier.INSTANCE;
                String lowerCase = creationMode.name().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                str3 = "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo";
                z3 = true;
                str2 = "CC(remember):EditorScreens.kt#9igjgp";
                ButtonKt.TextButton((Function0) objRememberedValue4, TestTagKt.testTag(companion, "clear_" + lowerCase + "_selection"), false, null, ButtonDefaults.INSTANCE.m2403textButtonColorsro_MJ88(CloudColors.INSTANCE.m8567getSurface0d7_KjU(), 0L, 0L, 0L, composer, (ButtonDefaults.$stable << 12) | 6, 14), null, null, null, null, ComposableLambdaKt.rememberComposableLambda(1743691135, true, new Function3() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return EditorScreensKt.m114xe42b3cfa(listTextSelection, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composer, 54), composer, 805306368, Videoio.CAP_PROP_XI_CC_MATRIX_31);
                composer2 = composer;
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
            }
            composer2.endReplaceGroup();
            String str4 = str2;
            ComposerKt.sourceInformationMarkerStart(composer2, -1367655892, str4);
            boolean zChanged2 = composer2.changed(z) | composer2.changedInstance(workbenchState2);
            Object objRememberedValue5 = composer2.rememberedValue();
            if (zChanged2 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = new Function0() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return EditorScreensKt.m115x44b74c53(z, workbenchState2);
                    }
                };
                composer2.updateRememberedValue(objRememberedValue5);
            }
            Function0 function0 = (Function0) objRememberedValue5;
            ComposerKt.sourceInformationMarkerEnd(composer2);
            Composer composer4 = composer2;
            PreviewActionButton(function0, NoteDemoControlsKt.noteDemoTarget(TestTagKt.testTag(modifierM1495sizeVpY3zN4, z ? "fondant_update" : "reroll_character_effects"), "更新", composer2, 48), ((motionController == null || motionController.getBusy() != z3) && !(z && workbenchState2.getFondantImportBusy())) ? z3 : false, null, ComposableSingletons$EditorScreensKt.INSTANCE.getLambda$2084487034$app(), composer4, 24576, 8);
            Composer composer5 = composer4;
            if (z) {
                composer5.startReplaceGroup(552740613);
                ComposerKt.sourceInformation(composer5, "141@8465L34,141@8540L22,141@8445L516");
                ComposerKt.sourceInformationMarkerStart(composer5, -1367641917, str4);
                boolean zChangedInstance4 = composer5.changedInstance(workbenchState2);
                Object objRememberedValue6 = composer5.rememberedValue();
                if (zChangedInstance4 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue6 = new Function0() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return EditorScreensKt.m116x6e80b1ec(workbenchState2);
                        }
                    };
                    composer5.updateRememberedValue(objRememberedValue6);
                }
                Function0 function2 = (Function0) objRememberedValue6;
                ComposerKt.sourceInformationMarkerEnd(composer5);
                i3 = 2;
                f4 = 0.0f;
                PreviewActionButton(function2, NoteDemoControlsKt.noteDemoTarget(TestTagKt.testTag(modifierM1495sizeVpY3zN4, "fondant_boundary"), "边界预览", composer5, 48), (!z2 ? !((motionController == null || motionController.getBusy() != z3) && workbenchState2.getCanPreviewBoundary()) : !(workbenchState2.getConnected() && workbenchState2.canConfirmPath(creationMode))) ? z3 : false, PaddingKt.m1442PaddingValuesYgX7TsA$default(C1364Dp.m8149constructorimpl(4.0f), 0.0f, 2, null), ComposableSingletons$EditorScreensKt.INSTANCE.m8583getLambda$1934803636$app(), composer5, 27648, 0);
                composer5 = composer5;
            } else {
                f4 = 0.0f;
                i3 = 2;
                composer5.startReplaceGroup(544374209);
            }
            composer5.endReplaceGroup();
            String str5 = "雕刻";
            if (z2) {
                if (!z) {
                    str5 = "书写";
                }
            } else if (motionController != null && motionController.getCanResume()) {
                str5 = "恢复";
            } else if (workbenchState2.getTrialMode()) {
                str5 = "试写";
            } else if (motionController != null && workbenchState2.getLaserMode()) {
                str5 = "加工";
            } else if (motionController == null || !z) {
                if (motionController != null) {
                    str5 = "书写";
                } else {
                    str5 = "开始演示";
                }
            }
            Modifier modifierTestTag2 = TestTagKt.testTag(modifierM1495sizeVpY3zN4, "confirm_creation");
            PaddingValues paddingValuesM1440PaddingValues0680j_4 = PaddingKt.m1440PaddingValues0680j_4(f3);
            if (motionController != null) {
                z4 = true;
                boolean z6 = motionController.getCanResume();
                ComposerKt.sourceInformationMarkerStart(composer5, -1367605637, str4);
                zChangedInstance = composer5.changedInstance(workbenchState2);
                objRememberedValue = composer5.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return EditorScreensKt.m117x984a1770(workbenchState2);
                        }
                    };
                    composer5.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer5);
                Composer composer6 = composer5;
                ComponentsKt.PrimaryButton(str5, modifierTestTag2, z6, paddingValuesM1440PaddingValues0680j_4, (Function0) objRememberedValue, composer6, 3072, 0);
                composer3 = composer6;
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                if (creationMode == CreationMode.FONDANT || !workbenchState2.getFondantSelecting()) {
                    composer3.startReplaceGroup(880127617);
                    ComposerKt.sourceInformation(composer3, "159@10184L1217");
                    previewViewportState = (PreviewViewportState) MapsKt.getValue(workbenchState2.getPreviewViewports$app(), creationMode);
                    parameters = editorDraft.getParameters();
                    if (parameters.getRotation() != 90 || parameters.getRotation() == 270) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (writingResult != null) {
                        document = writingResult.getDocument();
                    } else {
                        document = null;
                    }
                    Modifier modifierClipToBounds = ClipKt.clipToBounds(SizeKt.fillMaxSize$default(Modifier.INSTANCE, f4, 1, null));
                    ComposerKt.sourceInformationMarkerStart(composer3, 1042775818, str3);
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                    ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                    CompositionLocalMap currentCompositionLocalMap3 = composer3.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer3, modifierClipToBounds);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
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
                    Composer composerM4636constructorimpl3 = Updater.m4636constructorimpl(composer3);
                    Updater.m4644setimpl(composerM4636constructorimpl3, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4644setimpl(composerM4636constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m4640initimpl(composerM4636constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m4642reconcileimpl(composerM4636constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m4644setimpl(composerM4636constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer3, 1970751495, "C163@10559L205,160@10257L1118:EditorScreens.kt#o00eoc");
                    if (document != null) {
                        width = document.getPaperWidthMm();
                    } else if (z5) {
                        width = parameters.getHeight();
                    } else {
                        width = parameters.getWidth();
                    }
                    if (document != null) {
                        height = document.getPaperHeightMm();
                    } else if (z5) {
                        height = parameters.getWidth();
                    } else {
                        height = parameters.getHeight();
                    }
                    Modifier.Companion companion2 = Modifier.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer3, -767702613, str4);
                    zChanged = composer3.changed(previewViewportState);
                    objRememberedValue2 = composer3.rememberedValue();
                    if (zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new Function1() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda8
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return EditorScreensKt.m118xab1a1451(previewViewportState, (GraphicsLayerScope) obj);
                            }
                        };
                        composer3.updateRememberedValue(objRememberedValue2);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    Modifier modifierGraphicsLayer = GraphicsLayerModifierKt.graphicsLayer(companion2, (Function1) objRememberedValue2);
                    if (lessonPage == null) {
                        composer3.startReplaceGroup(1971393007);
                        composer3.endReplaceGroup();
                        i4 = 0;
                        function1 = null;
                    } else {
                        composer3.startReplaceGroup(1971393008);
                        ComposerKt.sourceInformation(composer3, "*168@10947L164");
                        ComposerKt.sourceInformationMarkerStart(composer3, 644742352, str4);
                        zChangedInstance2 = composer3.changedInstance(workbenchState2) | composer3.changedInstance(lessonPage) | composer3.changed(inkBounds) | composer3.changed(str) | composer3.changed(mutableState3);
                        objRememberedValue3 = composer3.rememberedValue();
                        if (!zChangedInstance2 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                            i4 = 0;
                            Function1 function3 = new Function1() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda9
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return LessonOriginDragKt.beginLessonOriginDrag(workbenchState, lessonPage, inkBounds, str, ((Float) obj).floatValue(), mutableState3);
                                }
                            };
                            composer3.updateRememberedValue(function3);
                            objRememberedValue3 = function3;
                        } else {
                            i4 = 0;
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endReplaceGroup();
                        function1 = (Function1) objRememberedValue3;
                    }
                    if (z) {
                        i5 = 3;
                    } else {
                        i5 = i3;
                    }
                    long jM8171DpSizeYgX7TsA = DpKt.m8171DpSizeYgX7TsA(C1364Dp.m8149constructorimpl(C1364Dp.m8149constructorimpl(i5 * f) + C1364Dp.m8149constructorimpl((z ? 4 : 3) * f3)), C1364Dp.m8149constructorimpl(f2 + C1364Dp.m8149constructorimpl(2.0f * f3)));
                    workbenchState2 = workbenchState;
                    float f5 = height;
                    i6 = 870244197;
                    PreviewCoordinatesKt.m8615PreviewCoordinateControlIh1dARg(workbenchState2, width, f5, modifierGraphicsLayer, penPoint, false, false, false, mutableState3, jM8171DpSizeYgX7TsA, previewViewportState, function1, composer, 1572864, 0, FeedbackClient.MAX_CONTACT);
                    composer3 = composer;
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer3.endReplaceGroup();
                } else {
                    composer3.startReplaceGroup(870244197);
                    composer3.endReplaceGroup();
                    i6 = 870244197;
                    i4 = 0;
                }
                if (creationMode.isPageEditor()) {
                    composer3.startReplaceGroup(-387202641);
                    ComposerKt.sourceInformation(composer3, "176@11465L50");
                    LessonTextBoxHandlesKt.LessonTextBoxHandles(workbenchState2, editorDraft, mutableState, composer3, i4);
                } else {
                    composer3.startReplaceGroup(i6);
                }
                composer3.endReplaceGroup();
                if (creationMode.isPageEditor()) {
                    composer3.startReplaceGroup(-387199698);
                    ComposerKt.sourceInformation(composer3, "177@11557L49");
                    LessonTableHandleKt.LessonTableHandle(workbenchState2, editorDraft, mutableState2, composer3, i4);
                } else {
                    composer3.startReplaceGroup(i6);
                }
                composer3.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                z4 = true;
            }
            if ((motionController == null || motionController.getBusy() != z4) && !workbenchState2.getFondantImportBusy() && (!workbenchState2.getTrialMode() ? !(!workbenchState.hasContent(editorDraft) || !workbenchState2.canConfirmPath(creationMode)) : !z)) {
            }
            ComposerKt.sourceInformationMarkerStart(composer5, -1367605637, str4);
            zChangedInstance = composer5.changedInstance(workbenchState2);
            objRememberedValue = composer5.rememberedValue();
            if (zChangedInstance) {
                objRememberedValue = new Function0() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return EditorScreensKt.m117x984a1770(workbenchState2);
                    }
                };
                composer5.updateRememberedValue(objRememberedValue);
            } else {
                objRememberedValue = new Function0() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return EditorScreensKt.m117x984a1770(workbenchState2);
                    }
                };
                composer5.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer5);
            Composer composer7 = composer5;
            ComponentsKt.PrimaryButton(str5, modifierTestTag2, z6, paddingValuesM1440PaddingValues0680j_4, (Function0) objRememberedValue, composer7, 3072, 0);
            composer3 = composer7;
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            if (creationMode == CreationMode.FONDANT) {
                composer3.startReplaceGroup(880127617);
                ComposerKt.sourceInformation(composer3, "159@10184L1217");
                previewViewportState = (PreviewViewportState) MapsKt.getValue(workbenchState2.getPreviewViewports$app(), creationMode);
                parameters = editorDraft.getParameters();
                if (parameters.getRotation() != 90) {
                    z5 = true;
                } else {
                    z5 = true;
                }
                if (writingResult != null) {
                    document = writingResult.getDocument();
                } else {
                    document = null;
                }
                Modifier modifierClipToBounds2 = ClipKt.clipToBounds(SizeKt.fillMaxSize$default(Modifier.INSTANCE, f4, 1, null));
                ComposerKt.sourceInformationMarkerStart(composer3, 1042775818, str3);
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy3 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                CompositionLocalMap currentCompositionLocalMap4 = composer3.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composer3, modifierClipToBounds2);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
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
                Composer composerM4636constructorimpl4 = Updater.m4636constructorimpl(composer3);
                Updater.m4644setimpl(composerM4636constructorimpl4, measurePolicyMaybeCachedBoxMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4644setimpl(composerM4636constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4640initimpl(composerM4636constructorimpl4, Integer.valueOf(iHashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4642reconcileimpl(composerM4636constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4644setimpl(composerM4636constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer3, 1970751495, "C163@10559L205,160@10257L1118:EditorScreens.kt#o00eoc");
                if (document != null) {
                    width = document.getPaperWidthMm();
                } else if (z5) {
                    width = parameters.getHeight();
                } else {
                    width = parameters.getWidth();
                }
                if (document != null) {
                    height = document.getPaperHeightMm();
                } else if (z5) {
                    height = parameters.getWidth();
                } else {
                    height = parameters.getHeight();
                }
                Modifier.Companion companion3 = Modifier.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer3, -767702613, str4);
                zChanged = composer3.changed(previewViewportState);
                objRememberedValue2 = composer3.rememberedValue();
                if (zChanged) {
                    objRememberedValue2 = new Function1() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return EditorScreensKt.m118xab1a1451(previewViewportState, (GraphicsLayerScope) obj);
                        }
                    };
                    composer3.updateRememberedValue(objRememberedValue2);
                } else {
                    objRememberedValue2 = new Function1() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return EditorScreensKt.m118xab1a1451(previewViewportState, (GraphicsLayerScope) obj);
                        }
                    };
                    composer3.updateRememberedValue(objRememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composer3);
                Modifier modifierGraphicsLayer2 = GraphicsLayerModifierKt.graphicsLayer(companion3, (Function1) objRememberedValue2);
                if (lessonPage == null) {
                    composer3.startReplaceGroup(1971393007);
                    composer3.endReplaceGroup();
                    i4 = 0;
                    function1 = null;
                } else {
                    composer3.startReplaceGroup(1971393008);
                    ComposerKt.sourceInformation(composer3, "*168@10947L164");
                    ComposerKt.sourceInformationMarkerStart(composer3, 644742352, str4);
                    zChangedInstance2 = composer3.changedInstance(workbenchState2) | composer3.changedInstance(lessonPage) | composer3.changed(inkBounds) | composer3.changed(str) | composer3.changed(mutableState3);
                    objRememberedValue3 = composer3.rememberedValue();
                    if (zChangedInstance2) {
                        i4 = 0;
                        Function1 function4 = new Function1() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda9
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return LessonOriginDragKt.beginLessonOriginDrag(workbenchState, lessonPage, inkBounds, str, ((Float) obj).floatValue(), mutableState3);
                            }
                        };
                        composer3.updateRememberedValue(function4);
                        objRememberedValue3 = function4;
                    } else {
                        i4 = 0;
                        Function1 function5 = new Function1() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda9
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return LessonOriginDragKt.beginLessonOriginDrag(workbenchState, lessonPage, inkBounds, str, ((Float) obj).floatValue(), mutableState3);
                            }
                        };
                        composer3.updateRememberedValue(function5);
                        objRememberedValue3 = function5;
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer3.endReplaceGroup();
                    function1 = (Function1) objRememberedValue3;
                }
                if (z) {
                    i5 = 3;
                } else {
                    i5 = i3;
                }
                long jM8171DpSizeYgX7TsA2 = DpKt.m8171DpSizeYgX7TsA(C1364Dp.m8149constructorimpl(C1364Dp.m8149constructorimpl(i5 * f) + C1364Dp.m8149constructorimpl((z ? 4 : 3) * f3)), C1364Dp.m8149constructorimpl(f2 + C1364Dp.m8149constructorimpl(2.0f * f3)));
                workbenchState2 = workbenchState;
                float f6 = height;
                i6 = 870244197;
                PreviewCoordinatesKt.m8615PreviewCoordinateControlIh1dARg(workbenchState2, width, f6, modifierGraphicsLayer2, penPoint, false, false, false, mutableState3, jM8171DpSizeYgX7TsA2, previewViewportState, function1, composer, 1572864, 0, FeedbackClient.MAX_CONTACT);
                composer3 = composer;
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                composer3.endReplaceGroup();
            } else {
                composer3.startReplaceGroup(880127617);
                ComposerKt.sourceInformation(composer3, "159@10184L1217");
                previewViewportState = (PreviewViewportState) MapsKt.getValue(workbenchState2.getPreviewViewports$app(), creationMode);
                parameters = editorDraft.getParameters();
                if (parameters.getRotation() != 90) {
                    z5 = true;
                } else {
                    z5 = true;
                }
                if (writingResult != null) {
                    document = writingResult.getDocument();
                } else {
                    document = null;
                }
                Modifier modifierClipToBounds3 = ClipKt.clipToBounds(SizeKt.fillMaxSize$default(Modifier.INSTANCE, f4, 1, null));
                ComposerKt.sourceInformationMarkerStart(composer3, 1042775818, str3);
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy4 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                CompositionLocalMap currentCompositionLocalMap5 = composer3.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composer3, modifierClipToBounds3);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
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
                Composer composerM4636constructorimpl5 = Updater.m4636constructorimpl(composer3);
                Updater.m4644setimpl(composerM4636constructorimpl5, measurePolicyMaybeCachedBoxMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4644setimpl(composerM4636constructorimpl5, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4640initimpl(composerM4636constructorimpl5, Integer.valueOf(iHashCode5), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4642reconcileimpl(composerM4636constructorimpl5, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4644setimpl(composerM4636constructorimpl5, modifierMaterializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance4 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer3, 1970751495, "C163@10559L205,160@10257L1118:EditorScreens.kt#o00eoc");
                if (document != null) {
                    width = document.getPaperWidthMm();
                } else if (z5) {
                    width = parameters.getHeight();
                } else {
                    width = parameters.getWidth();
                }
                if (document != null) {
                    height = document.getPaperHeightMm();
                } else if (z5) {
                    height = parameters.getWidth();
                } else {
                    height = parameters.getHeight();
                }
                Modifier.Companion companion4 = Modifier.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer3, -767702613, str4);
                zChanged = composer3.changed(previewViewportState);
                objRememberedValue2 = composer3.rememberedValue();
                if (zChanged) {
                    objRememberedValue2 = new Function1() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return EditorScreensKt.m118xab1a1451(previewViewportState, (GraphicsLayerScope) obj);
                        }
                    };
                    composer3.updateRememberedValue(objRememberedValue2);
                } else {
                    objRememberedValue2 = new Function1() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return EditorScreensKt.m118xab1a1451(previewViewportState, (GraphicsLayerScope) obj);
                        }
                    };
                    composer3.updateRememberedValue(objRememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composer3);
                Modifier modifierGraphicsLayer3 = GraphicsLayerModifierKt.graphicsLayer(companion4, (Function1) objRememberedValue2);
                if (lessonPage == null) {
                    composer3.startReplaceGroup(1971393007);
                    composer3.endReplaceGroup();
                    i4 = 0;
                    function1 = null;
                } else {
                    composer3.startReplaceGroup(1971393008);
                    ComposerKt.sourceInformation(composer3, "*168@10947L164");
                    ComposerKt.sourceInformationMarkerStart(composer3, 644742352, str4);
                    zChangedInstance2 = composer3.changedInstance(workbenchState2) | composer3.changedInstance(lessonPage) | composer3.changed(inkBounds) | composer3.changed(str) | composer3.changed(mutableState3);
                    objRememberedValue3 = composer3.rememberedValue();
                    if (zChangedInstance2) {
                        i4 = 0;
                        Function1 function6 = new Function1() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda9
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return LessonOriginDragKt.beginLessonOriginDrag(workbenchState, lessonPage, inkBounds, str, ((Float) obj).floatValue(), mutableState3);
                            }
                        };
                        composer3.updateRememberedValue(function6);
                        objRememberedValue3 = function6;
                    } else {
                        i4 = 0;
                        Function1 function7 = new Function1() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda9
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return LessonOriginDragKt.beginLessonOriginDrag(workbenchState, lessonPage, inkBounds, str, ((Float) obj).floatValue(), mutableState3);
                            }
                        };
                        composer3.updateRememberedValue(function7);
                        objRememberedValue3 = function7;
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer3.endReplaceGroup();
                    function1 = (Function1) objRememberedValue3;
                }
                if (z) {
                    i5 = 3;
                } else {
                    i5 = i3;
                }
                long jM8171DpSizeYgX7TsA3 = DpKt.m8171DpSizeYgX7TsA(C1364Dp.m8149constructorimpl(C1364Dp.m8149constructorimpl(i5 * f) + C1364Dp.m8149constructorimpl((z ? 4 : 3) * f3)), C1364Dp.m8149constructorimpl(f2 + C1364Dp.m8149constructorimpl(2.0f * f3)));
                workbenchState2 = workbenchState;
                float f7 = height;
                i6 = 870244197;
                PreviewCoordinatesKt.m8615PreviewCoordinateControlIh1dARg(workbenchState2, width, f7, modifierGraphicsLayer3, penPoint, false, false, false, mutableState3, jM8171DpSizeYgX7TsA3, previewViewportState, function1, composer, 1572864, 0, FeedbackClient.MAX_CONTACT);
                composer3 = composer;
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                composer3.endReplaceGroup();
            }
            if (creationMode.isPageEditor()) {
                composer3.startReplaceGroup(-387202641);
                ComposerKt.sourceInformation(composer3, "176@11465L50");
                LessonTextBoxHandlesKt.LessonTextBoxHandles(workbenchState2, editorDraft, mutableState, composer3, i4);
            } else {
                composer3.startReplaceGroup(i6);
            }
            composer3.endReplaceGroup();
            if (creationMode.isPageEditor()) {
                composer3.startReplaceGroup(-387199698);
                ComposerKt.sourceInformation(composer3, "177@11557L49");
                LessonTableHandleKt.LessonTableHandle(workbenchState2, editorDraft, mutableState2, composer3, i4);
            } else {
                composer3.startReplaceGroup(i6);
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

    /* JADX INFO: renamed from: EditorScreen$lambda$50$lambda$49$lambda$36$lambda$32$lambda$25$lambda$18$lambda$15$lambda$14 */
    static final Unit m113x38521f74(WorkbenchState workbenchState, CreationMode creationMode) {
        workbenchState.selectText(creationMode, CollectionsKt.emptyList());
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: EditorScreen$lambda$50$lambda$49$lambda$36$lambda$32$lambda$25$lambda$18$lambda$17 */
    static final Unit m114xe42b3cfa(List list, RowScope TextButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
        ComposerKt.sourceInformation(composer, "C131@7841L10,131@7773L90:EditorScreens.kt#o00eoc");
        int iCount = 0;
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1743691135, i, -1, "com.example.xie.workbench.EditorScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (EditorScreens.kt:131)");
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                iCount += CollectionsKt.count((IntRange) it.next());
            }
            LocalizedUiKt.m8673UiTextIbK3jfQ("已选 " + iCount + " 字 · 取消", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getLabelSmall(), false, composer, 0, 0, 196606);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: EditorScreen$lambda$50$lambda$49$lambda$36$lambda$32$lambda$25$lambda$20$lambda$19 */
    static final Unit m115x44b74c53(boolean z, WorkbenchState workbenchState) {
        if (z) {
            workbenchState.refreshFondant();
        } else {
            workbenchState.rerollCharacterEffects();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: EditorScreen$lambda$50$lambda$49$lambda$36$lambda$32$lambda$25$lambda$22$lambda$21 */
    static final Unit m116x6e80b1ec(WorkbenchState workbenchState) {
        WorkbenchState.prepareBoundaryPreview$default(workbenchState, null, 1, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: EditorScreen$lambda$50$lambda$49$lambda$36$lambda$32$lambda$25$lambda$24$lambda$23 */
    static final Unit m117x984a1770(WorkbenchState workbenchState) {
        workbenchState.requestWriting();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: EditorScreen$lambda$50$lambda$49$lambda$36$lambda$32$lambda$31$lambda$27$lambda$26 */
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
                FondantPreviewKt.m8629FondantPreview3xixttE(workbenchState, editorDraft, writingResult != null ? writingResult.getDocument() : null, writingResult != null ? writingResult.getError() : null, C1364Dp.m8149constructorimpl(C1364Dp.m8149constructorimpl(3.0f * f) + C1364Dp.m8149constructorimpl(4.0f * f2)), composer, 0);
                composer2 = composer;
                composer2.endReplaceGroup();
            } else if (z2) {
                composer.startReplaceGroup(1183887879);
                ComposerKt.sourceInformation(composer, "181@11855L331");
                PathDocument document = writingResult != null ? writingResult.getDocument() : null;
                String error = writingResult != null ? writingResult.getError() : null;
                Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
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
                    }
                    PathPreviewKt.RealPathPreview(editorDraft, document, error, modifierFillMaxSize$default, true, true, false, bitmap, workbenchState.getNoteBackgroundDarkness(), composer, 1797120, 0);
                    composer2 = composer;
                    composer2.endReplaceGroup();
                }
                bitmap = noteBackground;
                PathPreviewKt.RealPathPreview(editorDraft, document, error, modifierFillMaxSize$default, true, true, false, bitmap, workbenchState.getNoteBackgroundDarkness(), composer, 1797120, 0);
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
            float fM8149constructorimpl = C1364Dp.m8149constructorimpl(creationMode.isPageEditor() ? 64.0f : 76.0f);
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
            Modifier modifierNoteDemoTarget = NoteDemoControlsKt.noteDemoTarget(TestTagKt.testTag(Modifier.INSTANCE, "previous_page"), "PDF 上一页", composer, 54);
            boolean z4 = sourcePage > 0;
            ComposerKt.sourceInformationMarkerStart(composer, 1117555229, "CC(remember):EditorScreens.kt#9igjgp");
            CreationMode creationMode2 = creationMode;
            boolean zChanged = composer.changed(creationMode2.ordinal()) | composer.changedInstance(workbenchState);
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda46
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return EditorScreensKt.EditorScreen$lambda$50$lambda$49$lambda$48$lambda$40$lambda$39(creationMode, workbenchState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            m8611PreviewPageButtonnSlTg7c("上一页", modifierNoteDemoTarget, z4, fM8149constructorimpl, 0.0f, (Function0) objRememberedValue, composer, 6, 16);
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
                LocalizedUiKt.m8673UiTextIbK3jfQ((sourcePage + 1) + " / " + i6, NoteDemoControlsKt.noteDemoTarget(TestTagKt.testTag(SizeKt.m1500widthInVpY3zN4$default(Modifier.INSTANCE, C1364Dp.m8149constructorimpl(44.0f), 0.0f, 2, null), "page_indicator"), "PDF 页码", composer, 54), CloudColors.INSTANCE.m8559getMuted0d7_KjU(), 0L, null, null, null, 0L, null, TextAlign.m8020boximpl(TextAlign.INSTANCE.m8027getCentere0LSkKk()), 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getLabelMedium(), false, composer, KyberEngine.KyberPolyBytes, 0, 196088);
                composer2 = composer;
                composer2.endReplaceGroup();
            } else {
                composer.startReplaceGroup(1117561595);
                ComposerKt.sourceInformation(composer, "212@14807L126,212@14969L39,212@14796L212");
                ComposerKt.sourceInformationMarkerStart(composer, 1117561861, "CC(remember):EditorScreens.kt#9igjgp");
                boolean zChangedInstance = composer.changedInstance(workbenchState) | composer.changed(creationMode2.ordinal());
                Object objRememberedValue2 = composer.rememberedValue();
                if (zChangedInstance || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function0() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda47
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return EditorScreensKt.EditorScreen$lambda$50$lambda$49$lambda$48$lambda$42$lambda$41(workbenchState, creationMode);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                z2 = true;
                i3 = 54;
                ButtonKt.TextButton((Function0) objRememberedValue2, TestTagKt.testTag(Modifier.INSTANCE, "page_indicator"), false, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1771160457, true, new Function3() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda48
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
            Modifier modifierNoteDemoTarget2 = NoteDemoControlsKt.noteDemoTarget(TestTagKt.testTag(Modifier.INSTANCE, "next_page"), "PDF 下一页", composer2, i3);
            boolean z5 = i4 < i5 + (-1) ? z2 : z3;
            ComposerKt.sourceInformationMarkerStart(composer2, 1117581885, str);
            boolean zChanged2 = composer2.changed(creationMode2.ordinal()) | composer2.changedInstance(workbenchState);
            Object objRememberedValue3 = composer2.rememberedValue();
            if (zChanged2 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function0() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda49
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return EditorScreensKt.EditorScreen$lambda$50$lambda$49$lambda$48$lambda$47$lambda$46(creationMode, workbenchState);
                    }
                };
                composer2.updateRememberedValue(objRememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            m8611PreviewPageButtonnSlTg7c("下一页", modifierNoteDemoTarget2, z5, fM8149constructorimpl, 0.0f, (Function0) objRememberedValue3, composer, 6, 16);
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

    /* JADX INFO: renamed from: EditorScreen$lambda$50$lambda$49$lambda$48$lambda$40$lambda$39$lambda$37 */
    static final FondantWorkspace m120x97b9e2d9(FondantWorkspace it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return FondantWorkspace.copy$default(it, null, null, false, it.getSourcePage() - 1, 0, false, null, null, 0.0f, 0.0f, false, null, 0, 0, 0.0f, 0.0f, 0.0f, false, false, null, null, 0.0f, 0.0f, false, 0.0f, 33554423, null);
    }

    /* JADX INFO: renamed from: EditorScreen$lambda$50$lambda$49$lambda$48$lambda$40$lambda$39$lambda$38 */
    static final EditorDraft m121x97b9e2da(EditorDraft it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.copy((12287 & 1) != 0 ? it.mode : null, (12287 & 2) != 0 ? it.text : null, (12287 & 4) != 0 ? it.parameters : null, (12287 & 8) != 0 ? it.page : it.getPage() - 1, (12287 & 16) != 0 ? it.asset : null, (12287 & 32) != 0 ? it.fontChoices : null, (12287 & 64) != 0 ? it.saved : false, (12287 & 128) != 0 ? it.desktopExtensions : null, (12287 & 256) != 0 ? it.writingEffects : null, (12287 & 512) != 0 ? it.baselineOverrides : null, (12287 & 1024) != 0 ? it.fondant : null, (12287 & 2048) != 0 ? it.grid : null, (12287 & 4096) != 0 ? it.note : null, (12287 & 8192) != 0 ? it.lesson : null);
    }

    static final Unit EditorScreen$lambda$50$lambda$49$lambda$48$lambda$42$lambda$41(WorkbenchState workbenchState, CreationMode creationMode) {
        String str;
        int i = WhenMappings.$EnumSwitchMapping$0[creationMode.ordinal()];
        if (i != 3) {
            str = (i == 4 || i == 5) ? "lessonPages" : "gridPage";
        } else {
            str = "notePage";
        }
        workbenchState.setSheet(str);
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

    /* JADX INFO: renamed from: EditorScreen$lambda$50$lambda$49$lambda$48$lambda$47$lambda$46$lambda$44 */
    static final FondantWorkspace m122x38ec2698(FondantWorkspace it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return FondantWorkspace.copy$default(it, null, null, false, it.getSourcePage() + 1, 0, false, null, null, 0.0f, 0.0f, false, null, 0, 0, 0.0f, 0.0f, 0.0f, false, false, null, null, 0.0f, 0.0f, false, 0.0f, 33554423, null);
    }

    /* JADX INFO: renamed from: EditorScreen$lambda$50$lambda$49$lambda$48$lambda$47$lambda$46$lambda$45 */
    static final EditorDraft m123x38ec2699(EditorDraft it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.copy((12287 & 1) != 0 ? it.mode : null, (12287 & 2) != 0 ? it.text : null, (12287 & 4) != 0 ? it.parameters : null, (12287 & 8) != 0 ? it.page : it.getPage() + 1, (12287 & 16) != 0 ? it.asset : null, (12287 & 32) != 0 ? it.fontChoices : null, (12287 & 64) != 0 ? it.saved : false, (12287 & 128) != 0 ? it.desktopExtensions : null, (12287 & 256) != 0 ? it.writingEffects : null, (12287 & 512) != 0 ? it.baselineOverrides : null, (12287 & 1024) != 0 ? it.fondant : null, (12287 & 2048) != 0 ? it.grid : null, (12287 & 4096) != 0 ? it.note : null, (12287 & 8192) != 0 ? it.lesson : null);
    }

    private static final void PageRotationButton(final WorkbenchState workbenchState, final EditorDraft editorDraft, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1269602085);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(PageRotationButton)N(state,draft)225@15825L70,226@15900L687:EditorScreens.kt#o00eoc");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(workbenchState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(editorDraft) ? 32 : 16;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1269602085, i2, -1, "com.example.xie.workbench.PageRotationButton (EditorScreens.kt:222)");
            }
            final LessonPage lessonPagePage = editorDraft.getLesson().page(editorDraft.getPage());
            String lowerCase = editorDraft.getMode().name().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            final String str = lowerCase + "_rotation";
            CreationMode mode = editorDraft.getMode();
            String id = lessonPagePage.getId();
            int rotation = lessonPagePage.getRotation();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -316884863, "CC(remember):EditorScreens.kt#9igjgp");
            boolean zChanged = composerStartRestartGroup.changed(mode.ordinal()) | composerStartRestartGroup.changed(id) | composerStartRestartGroup.changed(rotation);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final MutableState mutableState = (MutableState) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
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
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1454679341, "C227@15960L20,228@16078L19,227@15914L183,229@16129L20,229@16151L430,229@16106L475:EditorScreens.kt#o00eoc");
            Modifier modifierNoteDemoTarget = NoteDemoControlsKt.noteDemoTarget(TestTagKt.testTag(Modifier.INSTANCE, str), "旋转", composerStartRestartGroup, 48);
            boolean canEditCoordinates = workbenchState.getCanEditCoordinates();
            float fM8149constructorimpl = C1364Dp.m8149constructorimpl(56.0f);
            float fM8149constructorimpl2 = C1364Dp.m8149constructorimpl(4.0f);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 91626792, "CC(remember):EditorScreens.kt#9igjgp");
            boolean zChanged2 = composerStartRestartGroup.changed(mutableState);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda15
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return EditorScreensKt.PageRotationButton$lambda$67$lambda$56$lambda$55(mutableState);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            m8611PreviewPageButtonnSlTg7c("旋转", modifierNoteDemoTarget, canEditCoordinates, fM8149constructorimpl, fM8149constructorimpl2, (Function0) objRememberedValue2, composerStartRestartGroup, 27654, 0);
            boolean zPageRotationButton$lambda$53 = PageRotationButton$lambda$53(mutableState);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 91628425, "CC(remember):EditorScreens.kt#9igjgp");
            boolean zChanged3 = composerStartRestartGroup.changed(mutableState);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChanged3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function0() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda16
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return EditorScreensKt.PageRotationButton$lambda$67$lambda$58$lambda$57(mutableState);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composer2 = composerStartRestartGroup;
            AndroidMenu_androidKt.m2337DropdownMenuIlH_yew(zPageRotationButton$lambda$53, (Function0) objRememberedValue3, null, 0L, null, null, null, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-1152534320, true, new Function3() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda17
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return EditorScreensKt.PageRotationButton$lambda$67$lambda$66(lessonPagePage, str, workbenchState, mutableState, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composer2, 0, 48, 2044);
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
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda18
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return EditorScreensKt.PageRotationButton$lambda$68(workbenchState, editorDraft, i, (Composer) obj, ((Integer) obj2).intValue());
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
                final int iIntValue = ((Number) it.next()).intValue();
                final boolean z = lessonPage.getRotation() == iIntValue;
                Modifier modifierTestTag = TestTagKt.testTag(Modifier.INSTANCE, str + "_" + iIntValue);
                ComposerKt.sourceInformationMarkerStart(composer2, -1266288642, "CC(remember):EditorScreens.kt#9igjgp");
                boolean zChanged = composer2.changed(z);
                Object objRememberedValue = composer2.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function1() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda41
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return EditorScreensKt.m125x52780cfa(z, (SemanticsPropertyReceiver) obj);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                Modifier modifierSemantics$default = SemanticsModifierKt.semantics$default(modifierTestTag, false, (Function1) objRememberedValue, 1, null);
                ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-2116512328, true, new Function2() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda42
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return EditorScreensKt.PageRotationButton$lambda$67$lambda$66$lambda$65$lambda$61(iIntValue, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composer2, 54);
                ComposerKt.sourceInformationMarkerStart(composer2, -1266286883, "CC(remember):EditorScreens.kt#9igjgp");
                boolean zChangedInstance = composer2.changedInstance(workbenchState) | composer2.changed(iIntValue) | composer2.changed(mutableState);
                Object objRememberedValue2 = composer2.rememberedValue();
                if (zChangedInstance || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function0() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda43
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return EditorScreensKt.m126x11262555(workbenchState, iIntValue, mutableState);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                AndroidMenu_androidKt.DropdownMenuItem(composableLambdaRememberComposableLambda, (Function0) objRememberedValue2, modifierSemantics$default, ComposableLambdaKt.rememberComposableLambda(-923860613, true, new Function2() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda45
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

    /* JADX INFO: renamed from: PageRotationButton$lambda$67$lambda$66$lambda$65$lambda$60$lambda$59 */
    static final Unit m125x52780cfa(boolean z, SemanticsPropertyReceiver semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        SemanticsPropertiesKt.setSelected(semantics, z);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: PageRotationButton$lambda$67$lambda$66$lambda$65$lambda$63$lambda$62 */
    static final Unit m126x11262555(WorkbenchState workbenchState, int i, MutableState mutableState) {
        TableRotationKt.rotateCurrentTable(workbenchState, i);
        PageRotationButton$lambda$54(mutableState, false);
        return Unit.INSTANCE;
    }

    private static final void CreationMenu(final WorkbenchState workbenchState, Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1338888290);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(CreationMenu)N(state)242@16673L34,243@16768L7,244@16842L7,245@16854L2083:EditorScreens.kt#o00eoc");
        if ((i & 6) == 0) {
            i2 = i | (composerStartRestartGroup.changedInstance(workbenchState) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1338888290, i2, -1, "com.example.xie.workbench.CreationMenu (EditorScreens.kt:241)");
            }
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1818539452, "CC(remember):EditorScreens.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final MutableState mutableState = (MutableState) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ProvidableCompositionLocal<NoteDemoStep> localNoteDemo = NoteDemoControlsKt.getLocalNoteDemo();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localNoteDemo);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            NoteDemoStep noteDemoStep = (NoteDemoStep) objConsume;
            List<String> targets = noteDemoStep != null ? noteDemoStep.getTargets() : null;
            if (targets == null) {
                targets = CollectionsKt.emptyList();
            }
            final boolean zContains = targets.contains(Route.SUPPORT.getTitle());
            ProvidableCompositionLocal<LayoutDirection> localLayoutDirection = CompositionLocalsKt.getLocalLayoutDirection();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = composerStartRestartGroup.consume(localLayoutDirection);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final LayoutDirection layoutDirection = (LayoutDirection) objConsume2;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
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
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1803472776, "C246@16879L19,246@16946L22,246@16868L166,250@17262L1669,250@17147L1784:EditorScreens.kt#o00eoc");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 218916431, "CC(remember):EditorScreens.kt#9igjgp");
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda55
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return EditorScreensKt.CreationMenu$lambda$87$lambda$73$lambda$72(mutableState);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            IconButtonKt.IconButton((Function0) objRememberedValue2, NoteDemoControlsKt.noteDemoTarget(TestTagKt.testTag(SizeKt.m1493size3ABfNKs(Modifier.INSTANCE, C1364Dp.m8149constructorimpl(48.0f)), "creation_menu"), "创作菜单", composerStartRestartGroup, 54), false, null, null, null, ComposableSingletons$EditorScreensKt.INSTANCE.getLambda$1843954494$app(), composerStartRestartGroup, 1572870, 60);
            CompositionLocalKt.CompositionLocalProvider(CompositionLocalsKt.getLocalLayoutDirection().provides(zContains ? LayoutDirection.Rtl : layoutDirection), ComposableLambdaKt.rememberComposableLambda(-1206166052, true, new Function2() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda56
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return EditorScreensKt.CreationMenu$lambda$87$lambda$86(zContains, mutableState, layoutDirection, workbenchState, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, ProvidedValue.$stable | 48);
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
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda57
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return EditorScreensKt.CreationMenu$lambda$88(workbenchState, i, (Composer) obj, ((Integer) obj2).intValue());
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
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda19
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return EditorScreensKt.CreationMenu$lambda$87$lambda$86$lambda$75$lambda$74(mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            AndroidMenu_androidKt.m2337DropdownMenuIlH_yew(z2, (Function0) objRememberedValue, TestTagKt.testTag(Modifier.INSTANCE, "creation_menu_items"), 0L, null, new PopupProperties(!z, false, !z, false, 10, (DefaultConstructorMarker) null), null, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-1033296105, true, new Function3() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda20
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return EditorScreensKt.CreationMenu$lambda$87$lambda$86$lambda$85(layoutDirection, z, workbenchState, mutableState, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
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
        Modifier.Companion companionSemantics$default;
        ComposerKt.sourceInformation(composer, "C258@17834L71,255@17648L280,271@18792L74,268@18577L312:EditorScreens.kt#o00eoc");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-165418025, i, -1, "com.example.xie.workbench.CreationMenu.<anonymous>.<anonymous>.<anonymous>.<anonymous> (EditorScreens.kt:255)");
            }
            Modifier modifierTestTag = TestTagKt.testTag(Modifier.INSTANCE, "creation_menu_demo");
            Function2<Composer, Integer, Unit> lambda$1005507495$app = ComposableSingletons$EditorScreensKt.INSTANCE.getLambda$1005507495$app();
            ComposerKt.sourceInformationMarkerStart(composer, -52925346, "CC(remember):EditorScreens.kt#9igjgp");
            boolean zChanged = composer.changed(z) | composer.changedInstance(workbenchState);
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda21
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return EditorScreensKt.m108x84ad0889(z, workbenchState, mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            AndroidMenu_androidKt.DropdownMenuItem(lambda$1005507495$app, (Function0) objRememberedValue, modifierTestTag, null, null, false, null, null, null, composer, 390, 504);
            if (z) {
                composer.startReplaceGroup(-52904559);
                ComposerKt.sourceInformation(composer, "261@18114L369,267@18494L48");
                Modifier.Companion companion = Modifier.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer, -52916088, "CC(remember):EditorScreens.kt#9igjgp");
                Object objRememberedValue2 = composer.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function1() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda23
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return EditorScreensKt.m109xae766e0d((ContentDrawScope) obj);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                Modifier modifierDrawWithContent = DrawModifierKt.drawWithContent(companion, (Function1) objRememberedValue2);
                ComposerKt.sourceInformationMarkerStart(composer, -52904249, "CC(remember):EditorScreens.kt#9igjgp");
                Object objRememberedValue3 = composer.rememberedValue();
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new Function1() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda24
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return EditorScreensKt.m110xf027d7b((SemanticsPropertyReceiver) obj);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue3);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                companionSemantics$default = SemanticsModifierKt.semantics$default(modifierDrawWithContent, false, (Function1) objRememberedValue3, 1, null);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-52902561);
                composer.endReplaceGroup();
                companionSemantics$default = Modifier.INSTANCE;
            }
            Modifier modifierThen = TestTagKt.testTag(Modifier.INSTANCE, "creation_menu_support").then(companionSemantics$default);
            Function2<Composer, Integer, Unit> function2M8581getLambda$1520082978$app = ComposableSingletons$EditorScreensKt.INSTANCE.m8581getLambda$1520082978$app();
            ComposerKt.sourceInformationMarkerStart(composer, -52894687, "CC(remember):EditorScreens.kt#9igjgp");
            boolean zChanged2 = composer.changed(z) | composer.changedInstance(workbenchState);
            Object objRememberedValue4 = composer.rememberedValue();
            if (zChanged2 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = new Function0() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda25
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return EditorScreensKt.m111x38cbe2ff(z, workbenchState, mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue4);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            AndroidMenu_androidKt.DropdownMenuItem(function2M8581getLambda$1520082978$app, (Function0) objRememberedValue4, modifierThen, null, null, false, null, null, null, composer, 6, 504);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: CreationMenu$lambda$87$lambda$86$lambda$85$lambda$84$lambda$77$lambda$76 */
    static final Unit m108x84ad0889(boolean z, WorkbenchState workbenchState, MutableState mutableState) {
        if (!z) {
            CreationMenu$lambda$71(mutableState, false);
            workbenchState.navigate(Route.HELP);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: CreationMenu$lambda$87$lambda$86$lambda$85$lambda$84$lambda$79$lambda$78 */
    static final Unit m109xae766e0d(ContentDrawScope drawWithContent) {
        Intrinsics.checkNotNullParameter(drawWithContent, "$this$drawWithContent");
        drawWithContent.drawContent();
        float f = drawWithContent.mo1034toPx0680j_4(C1364Dp.m8149constructorimpl(2.0f));
        long jM8565getRed0d7_KjU = CloudColors.INSTANCE.m8565getRed0d7_KjU();
        long jM5113constructorimpl = Offset.m5113constructorimpl((((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(f)) & BodyPartID.bodyIdMax));
        float f2 = 2.0f * f;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (drawWithContent.mo5940getSizeNHjbRc() >> 32)) - f2;
        long jM5181constructorimpl = Size.m5181constructorimpl((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (drawWithContent.mo5940getSizeNHjbRc() & BodyPartID.bodyIdMax)) - f2)) & BodyPartID.bodyIdMax) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32));
        float f3 = drawWithContent.mo1034toPx0680j_4(C1364Dp.m8149constructorimpl(8.0f));
        DrawScope.m5936drawRoundRectuAw5IA$default(drawWithContent, jM8565getRed0d7_KjU, jM5113constructorimpl, jM5181constructorimpl, CornerRadius.m5075constructorimpl((((long) Float.floatToRawIntBits(f3)) & BodyPartID.bodyIdMax) | (Float.floatToRawIntBits(f3) << 32)), new Stroke(f, 0.0f, 0, 0, null, 30, null), 0.0f, null, 0, BERTags.FLAGS, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: CreationMenu$lambda$87$lambda$86$lambda$85$lambda$84$lambda$81$lambda$80 */
    static final Unit m110xf027d7b(SemanticsPropertyReceiver semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        semantics.set(NoteDemoControlsKt.getNoteDemoTargetId(), Route.SUPPORT.getTitle());
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: CreationMenu$lambda$87$lambda$86$lambda$85$lambda$84$lambda$83$lambda$82 */
    static final Unit m111x38cbe2ff(boolean z, WorkbenchState workbenchState, MutableState mutableState) {
        if (!z) {
            CreationMenu$lambda$71(mutableState, false);
            workbenchState.navigate(Route.SUPPORT);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x006e  */
    /* JADX WARN: Code duplicated, block: B:41:0x0076  */
    /* JADX WARN: Code duplicated, block: B:42:0x0079  */
    /* JADX WARN: Code duplicated, block: B:44:0x007d  */
    /* JADX WARN: Code duplicated, block: B:47:0x0085  */
    /* JADX WARN: Code duplicated, block: B:48:0x0087  */
    /* JADX WARN: Code duplicated, block: B:51:0x0090 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x0092  */
    /* JADX WARN: Code duplicated, block: B:53:0x009f  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:59:0x012c  */
    /* JADX WARN: Code duplicated, block: B:61:0x0131  */
    /* JADX WARN: Code duplicated, block: B:64:0x013d  */
    /* JADX WARN: Code duplicated, block: B:66:? A[RETURN, SYNTHETIC] */
    private static final void PreviewActionButton(final Function0<Unit> function0, final Modifier modifier, final boolean z, PaddingValues paddingValues, final Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function3, Composer composer, final int i, final int i2) {
        Function0<Unit> function1;
        int i3;
        Modifier modifier2;
        boolean z2;
        PaddingValues paddingValues2;
        boolean z3;
        Composer composer2;
        final PaddingValues paddingValues3;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        PaddingValues paddingValuesM1440PaddingValues0680j_4;
        int i4;
        Composer composerStartRestartGroup = composer.startRestartGroup(-434823236);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(PreviewActionButton)N(onClick,modifier,enabled,contentPadding,content)284@19333L77,282@19149L322:EditorScreens.kt#o00eoc");
        if ((i & 6) == 0) {
            function1 = function0;
            i3 = (composerStartRestartGroup.changedInstance(function1) ? 4 : 2) | i;
        } else {
            function1 = function0;
            i3 = i;
        }
        if ((i & 48) == 0) {
            modifier2 = modifier;
            i3 |= composerStartRestartGroup.changed(modifier2) ? 32 : 16;
        } else {
            modifier2 = modifier;
        }
        if ((i & KyberEngine.KyberPolyBytes) == 0) {
            z2 = z;
            i3 |= composerStartRestartGroup.changed(z2) ? 256 : 128;
        } else {
            z2 = z;
        }
        int i5 = i2 & 8;
        if (i5 == 0) {
            if ((i & 3072) == 0) {
                paddingValues2 = paddingValues;
                i3 |= composerStartRestartGroup.changed(paddingValues2) ? 2048 : 1024;
            }
            if ((i & 24576) != 0) {
                if (composerStartRestartGroup.changedInstance(function3)) {
                    i4 = 16384;
                } else {
                    i4 = 8192;
                }
                i3 |= i4;
            }
            if ((i3 & 9363) != 9362) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (composerStartRestartGroup.shouldExecute(z3, i3 & 1)) {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                paddingValues3 = paddingValues2;
            } else {
                if (i5 != 0) {
                    paddingValuesM1440PaddingValues0680j_4 = PaddingKt.m1440PaddingValues0680j_4(C1364Dp.m8149constructorimpl(8.0f));
                } else {
                    paddingValuesM1440PaddingValues0680j_4 = paddingValues2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-434823236, i3, -1, "com.example.xie.workbench.PreviewActionButton (EditorScreens.kt:281)");
                }
                PaddingValues paddingValues4 = paddingValuesM1440PaddingValues0680j_4;
                Function0<Unit> function2 = function1;
                Modifier modifier3 = modifier2;
                boolean z4 = z2;
                ButtonKt.OutlinedButton(function2, modifier3, z4, RoundedCornerShapeKt.m1755RoundedCornerShape0680j_4(C1364Dp.m8149constructorimpl(15.0f)), ButtonDefaults.INSTANCE.m2402outlinedButtonColorsro_MJ88(CloudColors.INSTANCE.m8567getSurface0d7_KjU(), CloudColors.INSTANCE.m8552getBlueStrong0d7_KjU(), 0L, 0L, composerStartRestartGroup, (ButtonDefaults.$stable << 12) | 54, 12), null, BorderStrokeKt.m919BorderStrokecXLIe8U(C1364Dp.m8149constructorimpl(1.0f), Color.m5365copywmQWz5c$default(CloudColors.INSTANCE.m8550getBlue0d7_KjU(), 0.35f, 0.0f, 0.0f, 0.0f, 14, null)), paddingValues4, null, function3, composerStartRestartGroup, (i3 & 14) | 1572864 | (i3 & 112) | (i3 & 896) | ((i3 << 12) & 29360128) | ((i3 << 15) & 1879048192), 288);
                composer2 = composerStartRestartGroup;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                paddingValues3 = paddingValues4;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda40
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return EditorScreensKt.PreviewActionButton$lambda$89(function0, modifier, z, paddingValues3, function3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        paddingValues2 = paddingValues;
        if ((i & 24576) != 0) {
            if (composerStartRestartGroup.changedInstance(function3)) {
                i4 = 16384;
            } else {
                i4 = 8192;
            }
            i3 |= i4;
        }
        if ((i3 & 9363) != 9362) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (composerStartRestartGroup.shouldExecute(z3, i3 & 1)) {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
            paddingValues3 = paddingValues2;
        } else {
            if (i5 != 0) {
                paddingValuesM1440PaddingValues0680j_4 = PaddingKt.m1440PaddingValues0680j_4(C1364Dp.m8149constructorimpl(8.0f));
            } else {
                paddingValuesM1440PaddingValues0680j_4 = paddingValues2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-434823236, i3, -1, "com.example.xie.workbench.PreviewActionButton (EditorScreens.kt:281)");
            }
            PaddingValues paddingValues5 = paddingValuesM1440PaddingValues0680j_4;
            Function0<Unit> function4 = function1;
            Modifier modifier4 = modifier2;
            boolean z5 = z2;
            ButtonKt.OutlinedButton(function4, modifier4, z5, RoundedCornerShapeKt.m1755RoundedCornerShape0680j_4(C1364Dp.m8149constructorimpl(15.0f)), ButtonDefaults.INSTANCE.m2402outlinedButtonColorsro_MJ88(CloudColors.INSTANCE.m8567getSurface0d7_KjU(), CloudColors.INSTANCE.m8552getBlueStrong0d7_KjU(), 0L, 0L, composerStartRestartGroup, (ButtonDefaults.$stable << 12) | 54, 12), null, BorderStrokeKt.m919BorderStrokecXLIe8U(C1364Dp.m8149constructorimpl(1.0f), Color.m5365copywmQWz5c$default(CloudColors.INSTANCE.m8550getBlue0d7_KjU(), 0.35f, 0.0f, 0.0f, 0.0f, 14, null)), paddingValues5, null, function3, composerStartRestartGroup, (i3 & 14) | 1572864 | (i3 & 112) | (i3 & 896) | ((i3 << 12) & 29360128) | ((i3 << 15) & 1879048192), 288);
            composer2 = composerStartRestartGroup;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            paddingValues3 = paddingValues5;
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda40
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return EditorScreensKt.PreviewActionButton$lambda$89(function0, modifier, z, paddingValues3, function3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void FondantToolbar(final WorkbenchState workbenchState, final CreationMode creationMode, Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-154347141);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(FondantToolbar)N(state,mode)290@19563L1131:EditorScreens.kt#o00eoc");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(workbenchState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(creationMode.ordinal()) ? 32 : 16;
        }
        int i3 = i2;
        if (!composerStartRestartGroup.shouldExecute((i3 & 19) != 18, i3 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-154347141, i3, -1, "com.example.xie.workbench.FondantToolbar (EditorScreens.kt:289)");
            }
            Modifier modifierTestTag = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "fondant_toolbar");
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(8.0f));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_4, centerVertically, composerStartRestartGroup, 54);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierTestTag);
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
            Updater.m4644setimpl(composerM4636constructorimpl, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(composerM4636constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(composerM4636constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(composerM4636constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(composerM4636constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1601939795, "C292@19777L869,292@19737L909,305@20655L33:EditorScreens.kt#o00eoc");
            BoxWithConstraintsKt.BoxWithConstraints(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), null, false, ComposableLambdaKt.rememberComposableLambda(-803988171, true, new Function3() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda51
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return EditorScreensKt.FondantToolbar$lambda$95$lambda$94(workbenchState, creationMode, (BoxWithConstraintsScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 3072, 6);
            EditorHistoryActions(workbenchState, creationMode, composerStartRestartGroup, i3 & 126);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda52
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return EditorScreensKt.FondantToolbar$lambda$96(workbenchState, creationMode, i, (Composer) obj, ((Integer) obj2).intValue());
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
            float fM8163unboximpl = ((C1364Dp) RangesKt.coerceIn(C1364Dp.m8147boximpl(C1364Dp.m8149constructorimpl(C1364Dp.m8149constructorimpl(BoxWithConstraints.mo1343getMaxWidthD9Ej5fM() - C1364Dp.m8149constructorimpl(12.0f)) / 4.0f)), C1364Dp.m8147boximpl(C1364Dp.m8149constructorimpl(52.0f)), C1364Dp.m8147boximpl(C1364Dp.m8149constructorimpl(76.0f)))).m8163unboximpl();
            Modifier modifierHorizontalScroll$default = ScrollKt.horizontalScroll$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), ScrollKt.rememberScrollState(0, composer2, 0, 1), false, null, false, 14, null);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(4.0f));
            ComposerKt.sourceInformationMarkerStart(composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_4, centerVertically, composer2, 54);
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer2, modifierHorizontalScroll$default);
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
            ComposerKt.sourceInformationMarkerStart(composer2, -428133402, "C:EditorScreens.kt#o00eoc");
            composer2.startReplaceGroup(-13803222);
            ComposerKt.sourceInformation(composer2, "*299@20414L21,299@20463L133,299@20368L228");
            for (Triple triple : CollectionsKt.listOf((Object[]) new Triple[]{new Triple("打开", "asset", "open_asset"), new Triple("参数", "parameters", "open_parameters"), new Triple("识别", "fondantRecognition", "fondant_recognition"), new Triple("模版", "template", "save_creation_template")})) {
                String str = (String) triple.component1();
                final String str2 = (String) triple.component2();
                Modifier modifierNoteDemoTarget = NoteDemoControlsKt.noteDemoTarget(TestTagKt.testTag(Modifier.INSTANCE, (String) triple.component3()), str, composer2, 0);
                ComposerKt.sourceInformationMarkerStart(composer2, -1682276869, "CC(remember):EditorScreens.kt#9igjgp");
                boolean zChanged = composer2.changed(str2) | composer2.changedInstance(workbenchState) | composer2.changed(creationMode.ordinal());
                Object objRememberedValue = composer2.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda37
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return EditorScreensKt.m124xd78b32a2(str2, workbenchState, creationMode);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                float f = fM8163unboximpl;
                m8610EditorMenuButtonhGBTI10(str, modifierNoteDemoTarget, false, f, (Function0) objRememberedValue, composer2, 0, 4);
                composer2 = composer;
                fM8163unboximpl = f;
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

    /* JADX INFO: renamed from: FondantToolbar$lambda$95$lambda$94$lambda$93$lambda$92$lambda$91$lambda$90 */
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
        Composer composerStartRestartGroup = composer.startRestartGroup(-1034948063);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(TextEditorToolbar)N(state,draft)314@20942L21,315@20997L7,320@21172L2253:EditorScreens.kt#o00eoc");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(workbenchState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(editorDraft) ? 32 : 16;
        }
        int i3 = i2;
        if (!composerStartRestartGroup.shouldExecute((i3 & 19) != 18, i3 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1034948063, i3, -1, "com.example.xie.workbench.TextEditorToolbar (EditorScreens.kt:310)");
            }
            final boolean z = editorDraft.getMode() == CreationMode.GRID;
            final boolean zIsPageEditor = editorDraft.getMode().isPageEditor();
            final String lowerCase = editorDraft.getMode().name().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            final ScrollState scrollStateRememberScrollState = ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1);
            ProvidableCompositionLocal<NoteDemoStep> localNoteDemo = NoteDemoControlsKt.getLocalNoteDemo();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localNoteDemo);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            NoteDemoStep noteDemoStep = (NoteDemoStep) objConsume;
            List<String> targets = noteDemoStep != null ? noteDemoStep.getTargets() : null;
            if (targets == null) {
                targets = CollectionsKt.emptyList();
            }
            if (!targets.contains("排版工具栏")) {
                composerStartRestartGroup.startReplaceGroup(1411939745);
            } else {
                composerStartRestartGroup.startReplaceGroup(1432801939);
                ComposerKt.sourceInformation(composerStartRestartGroup, "316@21067L94,316@21035L126");
                Integer numValueOf = Integer.valueOf(scrollStateRememberScrollState.getMaxValue());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1847336031, "CC(remember):EditorScreens.kt#9igjgp");
                boolean zChanged = composerStartRestartGroup.changed(scrollStateRememberScrollState);
                EditorScreensKt$TextEditorToolbar$1$1 editorScreensKt$TextEditorToolbar$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChanged || editorScreensKt$TextEditorToolbar$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                    editorScreensKt$TextEditorToolbar$1$1RememberedValue = new EditorScreensKt$TextEditorToolbar$1$1(scrollStateRememberScrollState, null);
                    composerStartRestartGroup.updateRememberedValue(editorScreensKt$TextEditorToolbar$1$1RememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                EffectsKt.LaunchedEffect(numValueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) editorScreensKt$TextEditorToolbar$1$1RememberedValue, composerStartRestartGroup, 0);
            }
            composerStartRestartGroup.endReplaceGroup();
            Modifier modifierTestTag = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), lowerCase + "_toolbar");
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(8.0f));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_4, centerVertically, composerStartRestartGroup, 54);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierTestTag);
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
            Updater.m4644setimpl(composerM4636constructorimpl, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(composerM4636constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(composerM4636constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(composerM4636constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(composerM4636constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1572054154, "C322@21390L23,322@21415L1956,322@21351L2020,348@23380L39:EditorScreens.kt#o00eoc");
            BoxWithConstraintsKt.BoxWithConstraints(NoteDemoControlsKt.noteDemoTarget(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), "排版工具栏", composerStartRestartGroup, 48), null, false, ComposableLambdaKt.rememberComposableLambda(1725247323, true, new Function3() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return EditorScreensKt.TextEditorToolbar$lambda$105$lambda$104(z, zIsPageEditor, lowerCase, scrollStateRememberScrollState, editorDraft, workbenchState, (BoxWithConstraintsScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 3072, 6);
            EditorHistoryActions(workbenchState, editorDraft.getMode(), composerStartRestartGroup, i3 & 14);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return EditorScreensKt.TextEditorToolbar$lambda$106(workbenchState, editorDraft, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: TextEditorToolbar$lambda$105$lambda$104$lambda$103$lambda$100$lambda$99$lambda$98 */
    static final Unit m127xebfe4e6e(String str, WorkbenchState workbenchState) {
        if (Intrinsics.areEqual(str, "lessonTextBox")) {
            LessonDocumentKt.addLessonTextBox(workbenchState);
        } else {
            workbenchState.setSheet(str);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: TextEditorToolbar$lambda$105$lambda$104$lambda$103$lambda$102$lambda$101 */
    static final Unit m128xb26e0a1a(WorkbenchState workbenchState, EditorDraft editorDraft) {
        workbenchState.openTemplateManager(editorDraft.getMode());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x004f  */
    /* JADX WARN: Code duplicated, block: B:24:0x0052  */
    /* JADX WARN: Code duplicated, block: B:26:0x0056  */
    /* JADX WARN: Code duplicated, block: B:28:0x005e  */
    /* JADX WARN: Code duplicated, block: B:29:0x0061  */
    /* JADX WARN: Code duplicated, block: B:34:0x006b  */
    /* JADX WARN: Code duplicated, block: B:35:0x006e  */
    /* JADX WARN: Code duplicated, block: B:37:0x0072  */
    /* JADX WARN: Code duplicated, block: B:39:0x007a  */
    /* JADX WARN: Code duplicated, block: B:40:0x007d  */
    /* JADX WARN: Code duplicated, block: B:45:0x0087  */
    /* JADX WARN: Code duplicated, block: B:47:0x008d  */
    /* JADX WARN: Code duplicated, block: B:48:0x0090  */
    /* JADX WARN: Code duplicated, block: B:52:0x009b  */
    /* JADX WARN: Code duplicated, block: B:53:0x009d  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:57:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:60:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:63:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:66:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:69:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:70:0x0106  */
    /* JADX WARN: Code duplicated, block: B:73:0x0115  */
    /* JADX WARN: Code duplicated, block: B:76:0x0166  */
    /* JADX WARN: Code duplicated, block: B:78:0x016d  */
    /* JADX WARN: Code duplicated, block: B:81:0x0179  */
    /* JADX WARN: Code duplicated, block: B:83:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: EditorMenuButton-hGBTI10, reason: not valid java name */
    public static final void m8610EditorMenuButtonhGBTI10(final String text, Modifier modifier, boolean z, float f, final Function0<Unit> onClick, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        int i4;
        boolean z2;
        int i5;
        int i6;
        float f2;
        int i7;
        boolean zAreEqual;
        boolean z3;
        final Modifier modifier3;
        final boolean z4;
        final float f3;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Modifier modifier4;
        float fM8149constructorimpl;
        Modifier.Companion companionM1498width3ABfNKs;
        int i8;
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Composer composerStartRestartGroup = composer.startRestartGroup(-396652994);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(EditorMenuButton)N(text,modifier,enabled,minimumWidth:c#ui.unit.Dp,onClick)355@23737L174:EditorScreens.kt#o00eoc");
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(text) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i9 = i2 & 2;
        if (i9 == 0) {
            if ((i & 48) == 0) {
                modifier2 = modifier;
                i3 |= composerStartRestartGroup.changed(modifier2) ? 32 : 16;
            }
            i4 = i2 & 4;
            if (i4 != 0) {
                if ((i & KyberEngine.KyberPolyBytes) == 0) {
                    z2 = z;
                    if (composerStartRestartGroup.changed(z2)) {
                        i5 = 256;
                    } else {
                        i5 = 128;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 8;
                if (i6 != 0) {
                    if ((i & 3072) == 0) {
                        f2 = f;
                        if (composerStartRestartGroup.changed(f2)) {
                            i7 = 2048;
                        } else {
                            i7 = 1024;
                        }
                        i3 |= i7;
                    }
                    if ((i & 24576) == 0) {
                        if (composerStartRestartGroup.changedInstance(onClick)) {
                            i8 = 16384;
                        } else {
                            i8 = 8192;
                        }
                        i3 |= i8;
                    }
                    zAreEqual = false;
                    if ((i3 & 9363) != 9362) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (composerStartRestartGroup.shouldExecute(z3, i3 & 1)) {
                        composerStartRestartGroup.skipToGroupEnd();
                        modifier3 = modifier2;
                        z4 = z2;
                        f3 = f2;
                    } else {
                        if (i9 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (i4 != 0) {
                            z2 = true;
                        }
                        if (i6 != 0) {
                            fM8149constructorimpl = C1364Dp.m8149constructorimpl(76.0f);
                        } else {
                            fM8149constructorimpl = f2;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-396652994, i3, -1, "com.example.xie.workbench.EditorMenuButton (EditorScreens.kt:353)");
                        }
                        if (C1364Dp.m8148compareTo0680j_4(fM8149constructorimpl, C1364Dp.m8149constructorimpl(48.0f)) < 0) {
                            composerStartRestartGroup.startReplaceGroup(1068568941);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "354@23657L7");
                            ProvidableCompositionLocal<UiLanguage> localUiLanguage = LocalizedUiKt.getLocalUiLanguage();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                            Object objConsume = composerStartRestartGroup.consume(localUiLanguage);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            zAreEqual = Intrinsics.areEqual(((UiLanguage) objConsume).getLocale().getLanguage(), "zh");
                        } else {
                            composerStartRestartGroup.startReplaceGroup(-1234099960);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        companionM1498width3ABfNKs = Modifier.INSTANCE;
                        if (zAreEqual) {
                            companionM1498width3ABfNKs = SizeKt.m1498width3ABfNKs(companionM1498width3ABfNKs, fM8149constructorimpl);
                        }
                        int i10 = (i3 & 8078) | ((i3 << 3) & 458752);
                        boolean z5 = z2;
                        m8611PreviewPageButtonnSlTg7c(text, modifier4.then(companionM1498width3ABfNKs), z5, fM8149constructorimpl, ((C1364Dp) RangesKt.coerceIn(C1364Dp.m8147boximpl(C1364Dp.m8149constructorimpl(C1364Dp.m8149constructorimpl(fM8149constructorimpl - C1364Dp.m8149constructorimpl(48.0f)) / 2.0f)), C1364Dp.m8147boximpl(C1364Dp.m8149constructorimpl(2.0f)), C1364Dp.m8147boximpl(C1364Dp.m8149constructorimpl(10.0f)))).m8163unboximpl(), onClick, composerStartRestartGroup, i10, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        f3 = fM8149constructorimpl;
                        z4 = z5;
                        modifier3 = modifier4;
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda29
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return EditorScreensKt.EditorMenuButton_hGBTI10$lambda$107(text, modifier3, z4, f3, onClick, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 3072;
                f2 = f;
                if ((i & 24576) == 0) {
                    if (composerStartRestartGroup.changedInstance(onClick)) {
                        i8 = 16384;
                    } else {
                        i8 = 8192;
                    }
                    i3 |= i8;
                }
                zAreEqual = false;
                if ((i3 & 9363) != 9362) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (composerStartRestartGroup.shouldExecute(z3, i3 & 1)) {
                    composerStartRestartGroup.skipToGroupEnd();
                    modifier3 = modifier2;
                    z4 = z2;
                    f3 = f2;
                } else {
                    if (i9 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i4 != 0) {
                        z2 = true;
                    }
                    if (i6 != 0) {
                        fM8149constructorimpl = C1364Dp.m8149constructorimpl(76.0f);
                    } else {
                        fM8149constructorimpl = f2;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-396652994, i3, -1, "com.example.xie.workbench.EditorMenuButton (EditorScreens.kt:353)");
                    }
                    if (C1364Dp.m8148compareTo0680j_4(fM8149constructorimpl, C1364Dp.m8149constructorimpl(48.0f)) < 0) {
                        composerStartRestartGroup.startReplaceGroup(1068568941);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "354@23657L7");
                        ProvidableCompositionLocal<UiLanguage> localUiLanguage2 = LocalizedUiKt.getLocalUiLanguage();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                        Object objConsume2 = composerStartRestartGroup.consume(localUiLanguage2);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        zAreEqual = Intrinsics.areEqual(((UiLanguage) objConsume2).getLocale().getLanguage(), "zh");
                    } else {
                        composerStartRestartGroup.startReplaceGroup(-1234099960);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    companionM1498width3ABfNKs = Modifier.INSTANCE;
                    if (zAreEqual) {
                        companionM1498width3ABfNKs = SizeKt.m1498width3ABfNKs(companionM1498width3ABfNKs, fM8149constructorimpl);
                    }
                    int i11 = (i3 & 8078) | ((i3 << 3) & 458752);
                    boolean z6 = z2;
                    m8611PreviewPageButtonnSlTg7c(text, modifier4.then(companionM1498width3ABfNKs), z6, fM8149constructorimpl, ((C1364Dp) RangesKt.coerceIn(C1364Dp.m8147boximpl(C1364Dp.m8149constructorimpl(C1364Dp.m8149constructorimpl(fM8149constructorimpl - C1364Dp.m8149constructorimpl(48.0f)) / 2.0f)), C1364Dp.m8147boximpl(C1364Dp.m8149constructorimpl(2.0f)), C1364Dp.m8147boximpl(C1364Dp.m8149constructorimpl(10.0f)))).m8163unboximpl(), onClick, composerStartRestartGroup, i11, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    f3 = fM8149constructorimpl;
                    z4 = z6;
                    modifier3 = modifier4;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda29
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return EditorScreensKt.EditorMenuButton_hGBTI10$lambda$107(text, modifier3, z4, f3, onClick, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= KyberEngine.KyberPolyBytes;
            z2 = z;
            i6 = i2 & 8;
            if (i6 != 0) {
                if ((i & 3072) == 0) {
                    f2 = f;
                    if (composerStartRestartGroup.changed(f2)) {
                        i7 = 2048;
                    } else {
                        i7 = 1024;
                    }
                    i3 |= i7;
                }
                if ((i & 24576) == 0) {
                    if (composerStartRestartGroup.changedInstance(onClick)) {
                        i8 = 16384;
                    } else {
                        i8 = 8192;
                    }
                    i3 |= i8;
                }
                zAreEqual = false;
                if ((i3 & 9363) != 9362) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (composerStartRestartGroup.shouldExecute(z3, i3 & 1)) {
                    composerStartRestartGroup.skipToGroupEnd();
                    modifier3 = modifier2;
                    z4 = z2;
                    f3 = f2;
                } else {
                    if (i9 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i4 != 0) {
                        z2 = true;
                    }
                    if (i6 != 0) {
                        fM8149constructorimpl = C1364Dp.m8149constructorimpl(76.0f);
                    } else {
                        fM8149constructorimpl = f2;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-396652994, i3, -1, "com.example.xie.workbench.EditorMenuButton (EditorScreens.kt:353)");
                    }
                    if (C1364Dp.m8148compareTo0680j_4(fM8149constructorimpl, C1364Dp.m8149constructorimpl(48.0f)) < 0) {
                        composerStartRestartGroup.startReplaceGroup(1068568941);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "354@23657L7");
                        ProvidableCompositionLocal<UiLanguage> localUiLanguage3 = LocalizedUiKt.getLocalUiLanguage();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                        Object objConsume3 = composerStartRestartGroup.consume(localUiLanguage3);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        zAreEqual = Intrinsics.areEqual(((UiLanguage) objConsume3).getLocale().getLanguage(), "zh");
                    } else {
                        composerStartRestartGroup.startReplaceGroup(-1234099960);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    companionM1498width3ABfNKs = Modifier.INSTANCE;
                    if (zAreEqual) {
                        companionM1498width3ABfNKs = SizeKt.m1498width3ABfNKs(companionM1498width3ABfNKs, fM8149constructorimpl);
                    }
                    int i12 = (i3 & 8078) | ((i3 << 3) & 458752);
                    boolean z7 = z2;
                    m8611PreviewPageButtonnSlTg7c(text, modifier4.then(companionM1498width3ABfNKs), z7, fM8149constructorimpl, ((C1364Dp) RangesKt.coerceIn(C1364Dp.m8147boximpl(C1364Dp.m8149constructorimpl(C1364Dp.m8149constructorimpl(fM8149constructorimpl - C1364Dp.m8149constructorimpl(48.0f)) / 2.0f)), C1364Dp.m8147boximpl(C1364Dp.m8149constructorimpl(2.0f)), C1364Dp.m8147boximpl(C1364Dp.m8149constructorimpl(10.0f)))).m8163unboximpl(), onClick, composerStartRestartGroup, i12, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    f3 = fM8149constructorimpl;
                    z4 = z7;
                    modifier3 = modifier4;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda29
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return EditorScreensKt.EditorMenuButton_hGBTI10$lambda$107(text, modifier3, z4, f3, onClick, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 3072;
            f2 = f;
            if ((i & 24576) == 0) {
                if (composerStartRestartGroup.changedInstance(onClick)) {
                    i8 = 16384;
                } else {
                    i8 = 8192;
                }
                i3 |= i8;
            }
            zAreEqual = false;
            if ((i3 & 9363) != 9362) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (composerStartRestartGroup.shouldExecute(z3, i3 & 1)) {
                composerStartRestartGroup.skipToGroupEnd();
                modifier3 = modifier2;
                z4 = z2;
                f3 = f2;
            } else {
                if (i9 != 0) {
                    modifier4 = Modifier.INSTANCE;
                } else {
                    modifier4 = modifier2;
                }
                if (i4 != 0) {
                    z2 = true;
                }
                if (i6 != 0) {
                    fM8149constructorimpl = C1364Dp.m8149constructorimpl(76.0f);
                } else {
                    fM8149constructorimpl = f2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-396652994, i3, -1, "com.example.xie.workbench.EditorMenuButton (EditorScreens.kt:353)");
                }
                if (C1364Dp.m8148compareTo0680j_4(fM8149constructorimpl, C1364Dp.m8149constructorimpl(48.0f)) < 0) {
                    composerStartRestartGroup.startReplaceGroup(1068568941);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "354@23657L7");
                    ProvidableCompositionLocal<UiLanguage> localUiLanguage4 = LocalizedUiKt.getLocalUiLanguage();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object objConsume4 = composerStartRestartGroup.consume(localUiLanguage4);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    zAreEqual = Intrinsics.areEqual(((UiLanguage) objConsume4).getLocale().getLanguage(), "zh");
                } else {
                    composerStartRestartGroup.startReplaceGroup(-1234099960);
                }
                composerStartRestartGroup.endReplaceGroup();
                companionM1498width3ABfNKs = Modifier.INSTANCE;
                if (zAreEqual) {
                    companionM1498width3ABfNKs = SizeKt.m1498width3ABfNKs(companionM1498width3ABfNKs, fM8149constructorimpl);
                }
                int i13 = (i3 & 8078) | ((i3 << 3) & 458752);
                boolean z8 = z2;
                m8611PreviewPageButtonnSlTg7c(text, modifier4.then(companionM1498width3ABfNKs), z8, fM8149constructorimpl, ((C1364Dp) RangesKt.coerceIn(C1364Dp.m8147boximpl(C1364Dp.m8149constructorimpl(C1364Dp.m8149constructorimpl(fM8149constructorimpl - C1364Dp.m8149constructorimpl(48.0f)) / 2.0f)), C1364Dp.m8147boximpl(C1364Dp.m8149constructorimpl(2.0f)), C1364Dp.m8147boximpl(C1364Dp.m8149constructorimpl(10.0f)))).m8163unboximpl(), onClick, composerStartRestartGroup, i13, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                f3 = fM8149constructorimpl;
                z4 = z8;
                modifier3 = modifier4;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda29
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return EditorScreensKt.EditorMenuButton_hGBTI10$lambda$107(text, modifier3, z4, f3, onClick, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        modifier2 = modifier;
        i4 = i2 & 4;
        if (i4 != 0) {
            if ((i & KyberEngine.KyberPolyBytes) == 0) {
                z2 = z;
                if (composerStartRestartGroup.changed(z2)) {
                    i5 = 256;
                } else {
                    i5 = 128;
                }
                i3 |= i5;
            }
            i6 = i2 & 8;
            if (i6 != 0) {
                if ((i & 3072) == 0) {
                    f2 = f;
                    if (composerStartRestartGroup.changed(f2)) {
                        i7 = 2048;
                    } else {
                        i7 = 1024;
                    }
                    i3 |= i7;
                }
                if ((i & 24576) == 0) {
                    if (composerStartRestartGroup.changedInstance(onClick)) {
                        i8 = 16384;
                    } else {
                        i8 = 8192;
                    }
                    i3 |= i8;
                }
                zAreEqual = false;
                if ((i3 & 9363) != 9362) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (composerStartRestartGroup.shouldExecute(z3, i3 & 1)) {
                    composerStartRestartGroup.skipToGroupEnd();
                    modifier3 = modifier2;
                    z4 = z2;
                    f3 = f2;
                } else {
                    if (i9 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i4 != 0) {
                        z2 = true;
                    }
                    if (i6 != 0) {
                        fM8149constructorimpl = C1364Dp.m8149constructorimpl(76.0f);
                    } else {
                        fM8149constructorimpl = f2;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-396652994, i3, -1, "com.example.xie.workbench.EditorMenuButton (EditorScreens.kt:353)");
                    }
                    if (C1364Dp.m8148compareTo0680j_4(fM8149constructorimpl, C1364Dp.m8149constructorimpl(48.0f)) < 0) {
                        composerStartRestartGroup.startReplaceGroup(1068568941);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "354@23657L7");
                        ProvidableCompositionLocal<UiLanguage> localUiLanguage5 = LocalizedUiKt.getLocalUiLanguage();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                        Object objConsume5 = composerStartRestartGroup.consume(localUiLanguage5);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        zAreEqual = Intrinsics.areEqual(((UiLanguage) objConsume5).getLocale().getLanguage(), "zh");
                    } else {
                        composerStartRestartGroup.startReplaceGroup(-1234099960);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    companionM1498width3ABfNKs = Modifier.INSTANCE;
                    if (zAreEqual) {
                        companionM1498width3ABfNKs = SizeKt.m1498width3ABfNKs(companionM1498width3ABfNKs, fM8149constructorimpl);
                    }
                    int i14 = (i3 & 8078) | ((i3 << 3) & 458752);
                    boolean z9 = z2;
                    m8611PreviewPageButtonnSlTg7c(text, modifier4.then(companionM1498width3ABfNKs), z9, fM8149constructorimpl, ((C1364Dp) RangesKt.coerceIn(C1364Dp.m8147boximpl(C1364Dp.m8149constructorimpl(C1364Dp.m8149constructorimpl(fM8149constructorimpl - C1364Dp.m8149constructorimpl(48.0f)) / 2.0f)), C1364Dp.m8147boximpl(C1364Dp.m8149constructorimpl(2.0f)), C1364Dp.m8147boximpl(C1364Dp.m8149constructorimpl(10.0f)))).m8163unboximpl(), onClick, composerStartRestartGroup, i14, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    f3 = fM8149constructorimpl;
                    z4 = z9;
                    modifier3 = modifier4;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda29
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return EditorScreensKt.EditorMenuButton_hGBTI10$lambda$107(text, modifier3, z4, f3, onClick, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 3072;
            f2 = f;
            if ((i & 24576) == 0) {
                if (composerStartRestartGroup.changedInstance(onClick)) {
                    i8 = 16384;
                } else {
                    i8 = 8192;
                }
                i3 |= i8;
            }
            zAreEqual = false;
            if ((i3 & 9363) != 9362) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (composerStartRestartGroup.shouldExecute(z3, i3 & 1)) {
                composerStartRestartGroup.skipToGroupEnd();
                modifier3 = modifier2;
                z4 = z2;
                f3 = f2;
            } else {
                if (i9 != 0) {
                    modifier4 = Modifier.INSTANCE;
                } else {
                    modifier4 = modifier2;
                }
                if (i4 != 0) {
                    z2 = true;
                }
                if (i6 != 0) {
                    fM8149constructorimpl = C1364Dp.m8149constructorimpl(76.0f);
                } else {
                    fM8149constructorimpl = f2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-396652994, i3, -1, "com.example.xie.workbench.EditorMenuButton (EditorScreens.kt:353)");
                }
                if (C1364Dp.m8148compareTo0680j_4(fM8149constructorimpl, C1364Dp.m8149constructorimpl(48.0f)) < 0) {
                    composerStartRestartGroup.startReplaceGroup(1068568941);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "354@23657L7");
                    ProvidableCompositionLocal<UiLanguage> localUiLanguage6 = LocalizedUiKt.getLocalUiLanguage();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object objConsume6 = composerStartRestartGroup.consume(localUiLanguage6);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    zAreEqual = Intrinsics.areEqual(((UiLanguage) objConsume6).getLocale().getLanguage(), "zh");
                } else {
                    composerStartRestartGroup.startReplaceGroup(-1234099960);
                }
                composerStartRestartGroup.endReplaceGroup();
                companionM1498width3ABfNKs = Modifier.INSTANCE;
                if (zAreEqual) {
                    companionM1498width3ABfNKs = SizeKt.m1498width3ABfNKs(companionM1498width3ABfNKs, fM8149constructorimpl);
                }
                int i15 = (i3 & 8078) | ((i3 << 3) & 458752);
                boolean z10 = z2;
                m8611PreviewPageButtonnSlTg7c(text, modifier4.then(companionM1498width3ABfNKs), z10, fM8149constructorimpl, ((C1364Dp) RangesKt.coerceIn(C1364Dp.m8147boximpl(C1364Dp.m8149constructorimpl(C1364Dp.m8149constructorimpl(fM8149constructorimpl - C1364Dp.m8149constructorimpl(48.0f)) / 2.0f)), C1364Dp.m8147boximpl(C1364Dp.m8149constructorimpl(2.0f)), C1364Dp.m8147boximpl(C1364Dp.m8149constructorimpl(10.0f)))).m8163unboximpl(), onClick, composerStartRestartGroup, i15, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                f3 = fM8149constructorimpl;
                z4 = z10;
                modifier3 = modifier4;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda29
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return EditorScreensKt.EditorMenuButton_hGBTI10$lambda$107(text, modifier3, z4, f3, onClick, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= KyberEngine.KyberPolyBytes;
        z2 = z;
        i6 = i2 & 8;
        if (i6 != 0) {
            if ((i & 3072) == 0) {
                f2 = f;
                if (composerStartRestartGroup.changed(f2)) {
                    i7 = 2048;
                } else {
                    i7 = 1024;
                }
                i3 |= i7;
            }
            if ((i & 24576) == 0) {
                if (composerStartRestartGroup.changedInstance(onClick)) {
                    i8 = 16384;
                } else {
                    i8 = 8192;
                }
                i3 |= i8;
            }
            zAreEqual = false;
            if ((i3 & 9363) != 9362) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (composerStartRestartGroup.shouldExecute(z3, i3 & 1)) {
                composerStartRestartGroup.skipToGroupEnd();
                modifier3 = modifier2;
                z4 = z2;
                f3 = f2;
            } else {
                if (i9 != 0) {
                    modifier4 = Modifier.INSTANCE;
                } else {
                    modifier4 = modifier2;
                }
                if (i4 != 0) {
                    z2 = true;
                }
                if (i6 != 0) {
                    fM8149constructorimpl = C1364Dp.m8149constructorimpl(76.0f);
                } else {
                    fM8149constructorimpl = f2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-396652994, i3, -1, "com.example.xie.workbench.EditorMenuButton (EditorScreens.kt:353)");
                }
                if (C1364Dp.m8148compareTo0680j_4(fM8149constructorimpl, C1364Dp.m8149constructorimpl(48.0f)) < 0) {
                    composerStartRestartGroup.startReplaceGroup(1068568941);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "354@23657L7");
                    ProvidableCompositionLocal<UiLanguage> localUiLanguage7 = LocalizedUiKt.getLocalUiLanguage();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object objConsume7 = composerStartRestartGroup.consume(localUiLanguage7);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    zAreEqual = Intrinsics.areEqual(((UiLanguage) objConsume7).getLocale().getLanguage(), "zh");
                } else {
                    composerStartRestartGroup.startReplaceGroup(-1234099960);
                }
                composerStartRestartGroup.endReplaceGroup();
                companionM1498width3ABfNKs = Modifier.INSTANCE;
                if (zAreEqual) {
                    companionM1498width3ABfNKs = SizeKt.m1498width3ABfNKs(companionM1498width3ABfNKs, fM8149constructorimpl);
                }
                int i16 = (i3 & 8078) | ((i3 << 3) & 458752);
                boolean z11 = z2;
                m8611PreviewPageButtonnSlTg7c(text, modifier4.then(companionM1498width3ABfNKs), z11, fM8149constructorimpl, ((C1364Dp) RangesKt.coerceIn(C1364Dp.m8147boximpl(C1364Dp.m8149constructorimpl(C1364Dp.m8149constructorimpl(fM8149constructorimpl - C1364Dp.m8149constructorimpl(48.0f)) / 2.0f)), C1364Dp.m8147boximpl(C1364Dp.m8149constructorimpl(2.0f)), C1364Dp.m8147boximpl(C1364Dp.m8149constructorimpl(10.0f)))).m8163unboximpl(), onClick, composerStartRestartGroup, i16, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                f3 = fM8149constructorimpl;
                z4 = z11;
                modifier3 = modifier4;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda29
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return EditorScreensKt.EditorMenuButton_hGBTI10$lambda$107(text, modifier3, z4, f3, onClick, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        f2 = f;
        if ((i & 24576) == 0) {
            if (composerStartRestartGroup.changedInstance(onClick)) {
                i8 = 16384;
            } else {
                i8 = 8192;
            }
            i3 |= i8;
        }
        zAreEqual = false;
        if ((i3 & 9363) != 9362) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (composerStartRestartGroup.shouldExecute(z3, i3 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
            modifier3 = modifier2;
            z4 = z2;
            f3 = f2;
        } else {
            if (i9 != 0) {
                modifier4 = Modifier.INSTANCE;
            } else {
                modifier4 = modifier2;
            }
            if (i4 != 0) {
                z2 = true;
            }
            if (i6 != 0) {
                fM8149constructorimpl = C1364Dp.m8149constructorimpl(76.0f);
            } else {
                fM8149constructorimpl = f2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-396652994, i3, -1, "com.example.xie.workbench.EditorMenuButton (EditorScreens.kt:353)");
            }
            if (C1364Dp.m8148compareTo0680j_4(fM8149constructorimpl, C1364Dp.m8149constructorimpl(48.0f)) < 0) {
                composerStartRestartGroup.startReplaceGroup(1068568941);
                ComposerKt.sourceInformation(composerStartRestartGroup, "354@23657L7");
                ProvidableCompositionLocal<UiLanguage> localUiLanguage8 = LocalizedUiKt.getLocalUiLanguage();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume8 = composerStartRestartGroup.consume(localUiLanguage8);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                zAreEqual = Intrinsics.areEqual(((UiLanguage) objConsume8).getLocale().getLanguage(), "zh");
            } else {
                composerStartRestartGroup.startReplaceGroup(-1234099960);
            }
            composerStartRestartGroup.endReplaceGroup();
            companionM1498width3ABfNKs = Modifier.INSTANCE;
            if (zAreEqual) {
                companionM1498width3ABfNKs = SizeKt.m1498width3ABfNKs(companionM1498width3ABfNKs, fM8149constructorimpl);
            }
            int i17 = (i3 & 8078) | ((i3 << 3) & 458752);
            boolean z12 = z2;
            m8611PreviewPageButtonnSlTg7c(text, modifier4.then(companionM1498width3ABfNKs), z12, fM8149constructorimpl, ((C1364Dp) RangesKt.coerceIn(C1364Dp.m8147boximpl(C1364Dp.m8149constructorimpl(C1364Dp.m8149constructorimpl(fM8149constructorimpl - C1364Dp.m8149constructorimpl(48.0f)) / 2.0f)), C1364Dp.m8147boximpl(C1364Dp.m8149constructorimpl(2.0f)), C1364Dp.m8147boximpl(C1364Dp.m8149constructorimpl(10.0f)))).m8163unboximpl(), onClick, composerStartRestartGroup, i17, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            f3 = fM8149constructorimpl;
            z4 = z12;
            modifier3 = modifier4;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda29
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return EditorScreensKt.EditorMenuButton_hGBTI10$lambda$107(text, modifier3, z4, f3, onClick, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0043  */
    /* JADX WARN: Code duplicated, block: B:25:0x004b  */
    /* JADX WARN: Code duplicated, block: B:26:0x004e  */
    /* JADX WARN: Code duplicated, block: B:28:0x0052  */
    /* JADX WARN: Code duplicated, block: B:31:0x0058  */
    /* JADX WARN: Code duplicated, block: B:32:0x005b  */
    /* JADX WARN: Code duplicated, block: B:34:0x005f  */
    /* JADX WARN: Code duplicated, block: B:36:0x0067  */
    /* JADX WARN: Code duplicated, block: B:37:0x006a  */
    /* JADX WARN: Code duplicated, block: B:42:0x0074  */
    /* JADX WARN: Code duplicated, block: B:43:0x0077  */
    /* JADX WARN: Code duplicated, block: B:45:0x007b  */
    /* JADX WARN: Code duplicated, block: B:47:0x0083  */
    /* JADX WARN: Code duplicated, block: B:48:0x0086  */
    /* JADX WARN: Code duplicated, block: B:53:0x0091  */
    /* JADX WARN: Code duplicated, block: B:55:0x0099  */
    /* JADX WARN: Code duplicated, block: B:56:0x009c  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:66:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:67:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:73:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:77:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:80:0x0184  */
    /* JADX WARN: Code duplicated, block: B:82:0x018c  */
    /* JADX WARN: Code duplicated, block: B:85:0x0199  */
    /* JADX WARN: Code duplicated, block: B:87:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: PreviewPageButton-nSlTg7c, reason: not valid java name */
    private static final void m8611PreviewPageButtonnSlTg7c(final String str, Modifier modifier, final boolean z, float f, float f2, final Function0<Unit> function0, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        int i4;
        float f3;
        int i5;
        int i6;
        float f4;
        int i7;
        boolean z2;
        Composer composer2;
        final Modifier modifier3;
        final float f5;
        final float f6;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Modifier.Companion companion;
        float fM8149constructorimpl;
        float fM8149constructorimpl2;
        int i8;
        int i9;
        Composer composerStartRestartGroup = composer.startRestartGroup(-2126141917);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(PreviewPageButton)N(text,modifier,enabled,minimumWidth:c#ui.unit.Dp,horizontalPadding:c#ui.unit.Dp,onClick)363@24319L77,364@24487L85,361@24104L468:EditorScreens.kt#o00eoc");
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i10 = i2 & 2;
        if (i10 == 0) {
            if ((i & 48) == 0) {
                modifier2 = modifier;
                i3 |= composerStartRestartGroup.changed(modifier2) ? 32 : 16;
            }
            if ((i & KyberEngine.KyberPolyBytes) != 0) {
                if (composerStartRestartGroup.changed(z)) {
                    i9 = 256;
                } else {
                    i9 = 128;
                }
                i3 |= i9;
            }
            i4 = i2 & 8;
            if (i4 != 0) {
                if ((i & 3072) == 0) {
                    f3 = f;
                    if (composerStartRestartGroup.changed(f3)) {
                        i5 = 2048;
                    } else {
                        i5 = 1024;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 16;
                if (i6 != 0) {
                    if ((i & 24576) == 0) {
                        f4 = f2;
                        if (composerStartRestartGroup.changed(f4)) {
                            i7 = 16384;
                        } else {
                            i7 = 8192;
                        }
                        i3 |= i7;
                    }
                    if ((196608 & i) != 0) {
                        if (composerStartRestartGroup.changedInstance(function0)) {
                            i8 = 131072;
                        } else {
                            i8 = 65536;
                        }
                        i3 |= i8;
                    }
                    if ((74899 & i3) != 74898) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (composerStartRestartGroup.shouldExecute(z2, i3 & 1)) {
                        composer2 = composerStartRestartGroup;
                        composer2.skipToGroupEnd();
                        modifier3 = modifier2;
                        f5 = f3;
                        f6 = f4;
                    } else {
                        if (i10 != 0) {
                            companion = Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if (i4 != 0) {
                            fM8149constructorimpl = C1364Dp.m8149constructorimpl(76.0f);
                        } else {
                            fM8149constructorimpl = f3;
                        }
                        if (i6 != 0) {
                            fM8149constructorimpl2 = C1364Dp.m8149constructorimpl(10.0f);
                        } else {
                            fM8149constructorimpl2 = f4;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-2126141917, i3, -1, "com.example.xie.workbench.PreviewPageButton (EditorScreens.kt:360)");
                        }
                        float f7 = fM8149constructorimpl2;
                        ButtonKt.OutlinedButton(function0, SizeKt.m1481heightInVpY3zN4$default(SizeKt.m1500widthInVpY3zN4$default(companion, fM8149constructorimpl, 0.0f, 2, null), C1364Dp.m8149constructorimpl(36.0f), 0.0f, 2, null), z, RoundedCornerShapeKt.m1755RoundedCornerShape0680j_4(C1364Dp.m8149constructorimpl(10.0f)), ButtonDefaults.INSTANCE.m2402outlinedButtonColorsro_MJ88(CloudColors.INSTANCE.m8567getSurface0d7_KjU(), CloudColors.INSTANCE.m8552getBlueStrong0d7_KjU(), 0L, 0L, composerStartRestartGroup, (ButtonDefaults.$stable << 12) | 54, 12), null, BorderStrokeKt.m919BorderStrokecXLIe8U(C1364Dp.m8149constructorimpl(1.0f), CloudColors.INSTANCE.m8558getLine0d7_KjU()), PaddingKt.m1441PaddingValuesYgX7TsA(f7, C1364Dp.m8149constructorimpl(4.0f)), null, ComposableLambdaKt.rememberComposableLambda(1864227825, true, new Function3() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda10
                            @Override // kotlin.jvm.functions.Function3
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return EditorScreensKt.PreviewPageButton_nSlTg7c$lambda$108(str, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                            }
                        }, composerStartRestartGroup, 54), composerStartRestartGroup, ((i3 >> 15) & 14) | 806879232 | (i3 & 896), 288);
                        composer2 = composerStartRestartGroup;
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        Modifier modifier4 = companion;
                        f6 = f7;
                        modifier3 = modifier4;
                        f5 = fM8149constructorimpl;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda12
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return EditorScreensKt.PreviewPageButton_nSlTg7c$lambda$109(str, modifier3, z, f5, f6, function0, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 24576;
                f4 = f2;
                if ((196608 & i) != 0) {
                    if (composerStartRestartGroup.changedInstance(function0)) {
                        i8 = 131072;
                    } else {
                        i8 = 65536;
                    }
                    i3 |= i8;
                }
                if ((74899 & i3) != 74898) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (composerStartRestartGroup.shouldExecute(z2, i3 & 1)) {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    modifier3 = modifier2;
                    f5 = f3;
                    f6 = f4;
                } else {
                    if (i10 != 0) {
                        companion = Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i4 != 0) {
                        fM8149constructorimpl = C1364Dp.m8149constructorimpl(76.0f);
                    } else {
                        fM8149constructorimpl = f3;
                    }
                    if (i6 != 0) {
                        fM8149constructorimpl2 = C1364Dp.m8149constructorimpl(10.0f);
                    } else {
                        fM8149constructorimpl2 = f4;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-2126141917, i3, -1, "com.example.xie.workbench.PreviewPageButton (EditorScreens.kt:360)");
                    }
                    float f8 = fM8149constructorimpl2;
                    ButtonKt.OutlinedButton(function0, SizeKt.m1481heightInVpY3zN4$default(SizeKt.m1500widthInVpY3zN4$default(companion, fM8149constructorimpl, 0.0f, 2, null), C1364Dp.m8149constructorimpl(36.0f), 0.0f, 2, null), z, RoundedCornerShapeKt.m1755RoundedCornerShape0680j_4(C1364Dp.m8149constructorimpl(10.0f)), ButtonDefaults.INSTANCE.m2402outlinedButtonColorsro_MJ88(CloudColors.INSTANCE.m8567getSurface0d7_KjU(), CloudColors.INSTANCE.m8552getBlueStrong0d7_KjU(), 0L, 0L, composerStartRestartGroup, (ButtonDefaults.$stable << 12) | 54, 12), null, BorderStrokeKt.m919BorderStrokecXLIe8U(C1364Dp.m8149constructorimpl(1.0f), CloudColors.INSTANCE.m8558getLine0d7_KjU()), PaddingKt.m1441PaddingValuesYgX7TsA(f8, C1364Dp.m8149constructorimpl(4.0f)), null, ComposableLambdaKt.rememberComposableLambda(1864227825, true, new Function3() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda10
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return EditorScreensKt.PreviewPageButton_nSlTg7c$lambda$108(str, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, ((i3 >> 15) & 14) | 806879232 | (i3 & 896), 288);
                    composer2 = composerStartRestartGroup;
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    Modifier modifier5 = companion;
                    f6 = f8;
                    modifier3 = modifier5;
                    f5 = fM8149constructorimpl;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda12
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return EditorScreensKt.PreviewPageButton_nSlTg7c$lambda$109(str, modifier3, z, f5, f6, function0, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 3072;
            f3 = f;
            i6 = i2 & 16;
            if (i6 != 0) {
                if ((i & 24576) == 0) {
                    f4 = f2;
                    if (composerStartRestartGroup.changed(f4)) {
                        i7 = 16384;
                    } else {
                        i7 = 8192;
                    }
                    i3 |= i7;
                }
                if ((196608 & i) != 0) {
                    if (composerStartRestartGroup.changedInstance(function0)) {
                        i8 = 131072;
                    } else {
                        i8 = 65536;
                    }
                    i3 |= i8;
                }
                if ((74899 & i3) != 74898) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (composerStartRestartGroup.shouldExecute(z2, i3 & 1)) {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    modifier3 = modifier2;
                    f5 = f3;
                    f6 = f4;
                } else {
                    if (i10 != 0) {
                        companion = Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i4 != 0) {
                        fM8149constructorimpl = C1364Dp.m8149constructorimpl(76.0f);
                    } else {
                        fM8149constructorimpl = f3;
                    }
                    if (i6 != 0) {
                        fM8149constructorimpl2 = C1364Dp.m8149constructorimpl(10.0f);
                    } else {
                        fM8149constructorimpl2 = f4;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-2126141917, i3, -1, "com.example.xie.workbench.PreviewPageButton (EditorScreens.kt:360)");
                    }
                    float f9 = fM8149constructorimpl2;
                    ButtonKt.OutlinedButton(function0, SizeKt.m1481heightInVpY3zN4$default(SizeKt.m1500widthInVpY3zN4$default(companion, fM8149constructorimpl, 0.0f, 2, null), C1364Dp.m8149constructorimpl(36.0f), 0.0f, 2, null), z, RoundedCornerShapeKt.m1755RoundedCornerShape0680j_4(C1364Dp.m8149constructorimpl(10.0f)), ButtonDefaults.INSTANCE.m2402outlinedButtonColorsro_MJ88(CloudColors.INSTANCE.m8567getSurface0d7_KjU(), CloudColors.INSTANCE.m8552getBlueStrong0d7_KjU(), 0L, 0L, composerStartRestartGroup, (ButtonDefaults.$stable << 12) | 54, 12), null, BorderStrokeKt.m919BorderStrokecXLIe8U(C1364Dp.m8149constructorimpl(1.0f), CloudColors.INSTANCE.m8558getLine0d7_KjU()), PaddingKt.m1441PaddingValuesYgX7TsA(f9, C1364Dp.m8149constructorimpl(4.0f)), null, ComposableLambdaKt.rememberComposableLambda(1864227825, true, new Function3() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda10
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return EditorScreensKt.PreviewPageButton_nSlTg7c$lambda$108(str, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, ((i3 >> 15) & 14) | 806879232 | (i3 & 896), 288);
                    composer2 = composerStartRestartGroup;
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    Modifier modifier6 = companion;
                    f6 = f9;
                    modifier3 = modifier6;
                    f5 = fM8149constructorimpl;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda12
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return EditorScreensKt.PreviewPageButton_nSlTg7c$lambda$109(str, modifier3, z, f5, f6, function0, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 24576;
            f4 = f2;
            if ((196608 & i) != 0) {
                if (composerStartRestartGroup.changedInstance(function0)) {
                    i8 = 131072;
                } else {
                    i8 = 65536;
                }
                i3 |= i8;
            }
            if ((74899 & i3) != 74898) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (composerStartRestartGroup.shouldExecute(z2, i3 & 1)) {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                modifier3 = modifier2;
                f5 = f3;
                f6 = f4;
            } else {
                if (i10 != 0) {
                    companion = Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if (i4 != 0) {
                    fM8149constructorimpl = C1364Dp.m8149constructorimpl(76.0f);
                } else {
                    fM8149constructorimpl = f3;
                }
                if (i6 != 0) {
                    fM8149constructorimpl2 = C1364Dp.m8149constructorimpl(10.0f);
                } else {
                    fM8149constructorimpl2 = f4;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-2126141917, i3, -1, "com.example.xie.workbench.PreviewPageButton (EditorScreens.kt:360)");
                }
                float f10 = fM8149constructorimpl2;
                ButtonKt.OutlinedButton(function0, SizeKt.m1481heightInVpY3zN4$default(SizeKt.m1500widthInVpY3zN4$default(companion, fM8149constructorimpl, 0.0f, 2, null), C1364Dp.m8149constructorimpl(36.0f), 0.0f, 2, null), z, RoundedCornerShapeKt.m1755RoundedCornerShape0680j_4(C1364Dp.m8149constructorimpl(10.0f)), ButtonDefaults.INSTANCE.m2402outlinedButtonColorsro_MJ88(CloudColors.INSTANCE.m8567getSurface0d7_KjU(), CloudColors.INSTANCE.m8552getBlueStrong0d7_KjU(), 0L, 0L, composerStartRestartGroup, (ButtonDefaults.$stable << 12) | 54, 12), null, BorderStrokeKt.m919BorderStrokecXLIe8U(C1364Dp.m8149constructorimpl(1.0f), CloudColors.INSTANCE.m8558getLine0d7_KjU()), PaddingKt.m1441PaddingValuesYgX7TsA(f10, C1364Dp.m8149constructorimpl(4.0f)), null, ComposableLambdaKt.rememberComposableLambda(1864227825, true, new Function3() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return EditorScreensKt.PreviewPageButton_nSlTg7c$lambda$108(str, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, ((i3 >> 15) & 14) | 806879232 | (i3 & 896), 288);
                composer2 = composerStartRestartGroup;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                Modifier modifier7 = companion;
                f6 = f10;
                modifier3 = modifier7;
                f5 = fM8149constructorimpl;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda12
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return EditorScreensKt.PreviewPageButton_nSlTg7c$lambda$109(str, modifier3, z, f5, f6, function0, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        modifier2 = modifier;
        if ((i & KyberEngine.KyberPolyBytes) != 0) {
            if (composerStartRestartGroup.changed(z)) {
                i9 = 256;
            } else {
                i9 = 128;
            }
            i3 |= i9;
        }
        i4 = i2 & 8;
        if (i4 != 0) {
            if ((i & 3072) == 0) {
                f3 = f;
                if (composerStartRestartGroup.changed(f3)) {
                    i5 = 2048;
                } else {
                    i5 = 1024;
                }
                i3 |= i5;
            }
            i6 = i2 & 16;
            if (i6 != 0) {
                if ((i & 24576) == 0) {
                    f4 = f2;
                    if (composerStartRestartGroup.changed(f4)) {
                        i7 = 16384;
                    } else {
                        i7 = 8192;
                    }
                    i3 |= i7;
                }
                if ((196608 & i) != 0) {
                    if (composerStartRestartGroup.changedInstance(function0)) {
                        i8 = 131072;
                    } else {
                        i8 = 65536;
                    }
                    i3 |= i8;
                }
                if ((74899 & i3) != 74898) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (composerStartRestartGroup.shouldExecute(z2, i3 & 1)) {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    modifier3 = modifier2;
                    f5 = f3;
                    f6 = f4;
                } else {
                    if (i10 != 0) {
                        companion = Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i4 != 0) {
                        fM8149constructorimpl = C1364Dp.m8149constructorimpl(76.0f);
                    } else {
                        fM8149constructorimpl = f3;
                    }
                    if (i6 != 0) {
                        fM8149constructorimpl2 = C1364Dp.m8149constructorimpl(10.0f);
                    } else {
                        fM8149constructorimpl2 = f4;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-2126141917, i3, -1, "com.example.xie.workbench.PreviewPageButton (EditorScreens.kt:360)");
                    }
                    float f11 = fM8149constructorimpl2;
                    ButtonKt.OutlinedButton(function0, SizeKt.m1481heightInVpY3zN4$default(SizeKt.m1500widthInVpY3zN4$default(companion, fM8149constructorimpl, 0.0f, 2, null), C1364Dp.m8149constructorimpl(36.0f), 0.0f, 2, null), z, RoundedCornerShapeKt.m1755RoundedCornerShape0680j_4(C1364Dp.m8149constructorimpl(10.0f)), ButtonDefaults.INSTANCE.m2402outlinedButtonColorsro_MJ88(CloudColors.INSTANCE.m8567getSurface0d7_KjU(), CloudColors.INSTANCE.m8552getBlueStrong0d7_KjU(), 0L, 0L, composerStartRestartGroup, (ButtonDefaults.$stable << 12) | 54, 12), null, BorderStrokeKt.m919BorderStrokecXLIe8U(C1364Dp.m8149constructorimpl(1.0f), CloudColors.INSTANCE.m8558getLine0d7_KjU()), PaddingKt.m1441PaddingValuesYgX7TsA(f11, C1364Dp.m8149constructorimpl(4.0f)), null, ComposableLambdaKt.rememberComposableLambda(1864227825, true, new Function3() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda10
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return EditorScreensKt.PreviewPageButton_nSlTg7c$lambda$108(str, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, ((i3 >> 15) & 14) | 806879232 | (i3 & 896), 288);
                    composer2 = composerStartRestartGroup;
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    Modifier modifier8 = companion;
                    f6 = f11;
                    modifier3 = modifier8;
                    f5 = fM8149constructorimpl;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda12
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return EditorScreensKt.PreviewPageButton_nSlTg7c$lambda$109(str, modifier3, z, f5, f6, function0, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 24576;
            f4 = f2;
            if ((196608 & i) != 0) {
                if (composerStartRestartGroup.changedInstance(function0)) {
                    i8 = 131072;
                } else {
                    i8 = 65536;
                }
                i3 |= i8;
            }
            if ((74899 & i3) != 74898) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (composerStartRestartGroup.shouldExecute(z2, i3 & 1)) {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                modifier3 = modifier2;
                f5 = f3;
                f6 = f4;
            } else {
                if (i10 != 0) {
                    companion = Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if (i4 != 0) {
                    fM8149constructorimpl = C1364Dp.m8149constructorimpl(76.0f);
                } else {
                    fM8149constructorimpl = f3;
                }
                if (i6 != 0) {
                    fM8149constructorimpl2 = C1364Dp.m8149constructorimpl(10.0f);
                } else {
                    fM8149constructorimpl2 = f4;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-2126141917, i3, -1, "com.example.xie.workbench.PreviewPageButton (EditorScreens.kt:360)");
                }
                float f12 = fM8149constructorimpl2;
                ButtonKt.OutlinedButton(function0, SizeKt.m1481heightInVpY3zN4$default(SizeKt.m1500widthInVpY3zN4$default(companion, fM8149constructorimpl, 0.0f, 2, null), C1364Dp.m8149constructorimpl(36.0f), 0.0f, 2, null), z, RoundedCornerShapeKt.m1755RoundedCornerShape0680j_4(C1364Dp.m8149constructorimpl(10.0f)), ButtonDefaults.INSTANCE.m2402outlinedButtonColorsro_MJ88(CloudColors.INSTANCE.m8567getSurface0d7_KjU(), CloudColors.INSTANCE.m8552getBlueStrong0d7_KjU(), 0L, 0L, composerStartRestartGroup, (ButtonDefaults.$stable << 12) | 54, 12), null, BorderStrokeKt.m919BorderStrokecXLIe8U(C1364Dp.m8149constructorimpl(1.0f), CloudColors.INSTANCE.m8558getLine0d7_KjU()), PaddingKt.m1441PaddingValuesYgX7TsA(f12, C1364Dp.m8149constructorimpl(4.0f)), null, ComposableLambdaKt.rememberComposableLambda(1864227825, true, new Function3() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return EditorScreensKt.PreviewPageButton_nSlTg7c$lambda$108(str, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, ((i3 >> 15) & 14) | 806879232 | (i3 & 896), 288);
                composer2 = composerStartRestartGroup;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                Modifier modifier9 = companion;
                f6 = f12;
                modifier3 = modifier9;
                f5 = fM8149constructorimpl;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda12
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return EditorScreensKt.PreviewPageButton_nSlTg7c$lambda$109(str, modifier3, z, f5, f6, function0, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        f3 = f;
        i6 = i2 & 16;
        if (i6 != 0) {
            if ((i & 24576) == 0) {
                f4 = f2;
                if (composerStartRestartGroup.changed(f4)) {
                    i7 = 16384;
                } else {
                    i7 = 8192;
                }
                i3 |= i7;
            }
            if ((196608 & i) != 0) {
                if (composerStartRestartGroup.changedInstance(function0)) {
                    i8 = 131072;
                } else {
                    i8 = 65536;
                }
                i3 |= i8;
            }
            if ((74899 & i3) != 74898) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (composerStartRestartGroup.shouldExecute(z2, i3 & 1)) {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                modifier3 = modifier2;
                f5 = f3;
                f6 = f4;
            } else {
                if (i10 != 0) {
                    companion = Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if (i4 != 0) {
                    fM8149constructorimpl = C1364Dp.m8149constructorimpl(76.0f);
                } else {
                    fM8149constructorimpl = f3;
                }
                if (i6 != 0) {
                    fM8149constructorimpl2 = C1364Dp.m8149constructorimpl(10.0f);
                } else {
                    fM8149constructorimpl2 = f4;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-2126141917, i3, -1, "com.example.xie.workbench.PreviewPageButton (EditorScreens.kt:360)");
                }
                float f13 = fM8149constructorimpl2;
                ButtonKt.OutlinedButton(function0, SizeKt.m1481heightInVpY3zN4$default(SizeKt.m1500widthInVpY3zN4$default(companion, fM8149constructorimpl, 0.0f, 2, null), C1364Dp.m8149constructorimpl(36.0f), 0.0f, 2, null), z, RoundedCornerShapeKt.m1755RoundedCornerShape0680j_4(C1364Dp.m8149constructorimpl(10.0f)), ButtonDefaults.INSTANCE.m2402outlinedButtonColorsro_MJ88(CloudColors.INSTANCE.m8567getSurface0d7_KjU(), CloudColors.INSTANCE.m8552getBlueStrong0d7_KjU(), 0L, 0L, composerStartRestartGroup, (ButtonDefaults.$stable << 12) | 54, 12), null, BorderStrokeKt.m919BorderStrokecXLIe8U(C1364Dp.m8149constructorimpl(1.0f), CloudColors.INSTANCE.m8558getLine0d7_KjU()), PaddingKt.m1441PaddingValuesYgX7TsA(f13, C1364Dp.m8149constructorimpl(4.0f)), null, ComposableLambdaKt.rememberComposableLambda(1864227825, true, new Function3() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return EditorScreensKt.PreviewPageButton_nSlTg7c$lambda$108(str, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, ((i3 >> 15) & 14) | 806879232 | (i3 & 896), 288);
                composer2 = composerStartRestartGroup;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                Modifier modifier10 = companion;
                f6 = f13;
                modifier3 = modifier10;
                f5 = fM8149constructorimpl;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda12
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return EditorScreensKt.PreviewPageButton_nSlTg7c$lambda$109(str, modifier3, z, f5, f6, function0, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 24576;
        f4 = f2;
        if ((196608 & i) != 0) {
            if (composerStartRestartGroup.changedInstance(function0)) {
                i8 = 131072;
            } else {
                i8 = 65536;
            }
            i3 |= i8;
        }
        if ((74899 & i3) != 74898) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (composerStartRestartGroup.shouldExecute(z2, i3 & 1)) {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
            modifier3 = modifier2;
            f5 = f3;
            f6 = f4;
        } else {
            if (i10 != 0) {
                companion = Modifier.INSTANCE;
            } else {
                companion = modifier2;
            }
            if (i4 != 0) {
                fM8149constructorimpl = C1364Dp.m8149constructorimpl(76.0f);
            } else {
                fM8149constructorimpl = f3;
            }
            if (i6 != 0) {
                fM8149constructorimpl2 = C1364Dp.m8149constructorimpl(10.0f);
            } else {
                fM8149constructorimpl2 = f4;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2126141917, i3, -1, "com.example.xie.workbench.PreviewPageButton (EditorScreens.kt:360)");
            }
            float f14 = fM8149constructorimpl2;
            ButtonKt.OutlinedButton(function0, SizeKt.m1481heightInVpY3zN4$default(SizeKt.m1500widthInVpY3zN4$default(companion, fM8149constructorimpl, 0.0f, 2, null), C1364Dp.m8149constructorimpl(36.0f), 0.0f, 2, null), z, RoundedCornerShapeKt.m1755RoundedCornerShape0680j_4(C1364Dp.m8149constructorimpl(10.0f)), ButtonDefaults.INSTANCE.m2402outlinedButtonColorsro_MJ88(CloudColors.INSTANCE.m8567getSurface0d7_KjU(), CloudColors.INSTANCE.m8552getBlueStrong0d7_KjU(), 0L, 0L, composerStartRestartGroup, (ButtonDefaults.$stable << 12) | 54, 12), null, BorderStrokeKt.m919BorderStrokecXLIe8U(C1364Dp.m8149constructorimpl(1.0f), CloudColors.INSTANCE.m8558getLine0d7_KjU()), PaddingKt.m1441PaddingValuesYgX7TsA(f14, C1364Dp.m8149constructorimpl(4.0f)), null, ComposableLambdaKt.rememberComposableLambda(1864227825, true, new Function3() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return EditorScreensKt.PreviewPageButton_nSlTg7c$lambda$108(str, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, ((i3 >> 15) & 14) | 806879232 | (i3 & 896), 288);
            composer2 = composerStartRestartGroup;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            Modifier modifier11 = companion;
            f6 = f14;
            modifier3 = modifier11;
            f5 = fM8149constructorimpl;
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return EditorScreensKt.PreviewPageButton_nSlTg7c$lambda$109(str, modifier3, z, f5, f6, function0, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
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
        Composer composerStartRestartGroup = composer.startRestartGroup(1156568152);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(EditorHistoryActions)N(state,mode)371@24709L25,371@24670L1004:EditorScreens.kt#o00eoc");
        if ((i & 6) == 0) {
            i2 = i | (composerStartRestartGroup.changedInstance(workbenchState) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(creationMode.ordinal()) ? 32 : 16;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1156568152, i2, -1, "com.example.xie.workbench.EditorHistoryActions (EditorScreens.kt:370)");
            }
            Modifier modifierNoteDemoTarget = NoteDemoControlsKt.noteDemoTarget(TestTagKt.testTag(Modifier.INSTANCE, "editor_history"), "history", composerStartRestartGroup, 54);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierNoteDemoTarget);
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
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1340505931, "C372@24778L96,374@24960L625,384@25594L74:EditorScreens.kt#o00eoc");
            int i3 = i2;
            IconButtonColors iconButtonColorsM2768iconButtonColorsro_MJ88 = IconButtonDefaults.INSTANCE.m2768iconButtonColorsro_MJ88(0L, CloudColors.INSTANCE.m8552getBlueStrong0d7_KjU(), 0L, Color.m5365copywmQWz5c$default(CloudColors.INSTANCE.m8559getMuted0d7_KjU(), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), composerStartRestartGroup, (IconButtonDefaults.$stable << 12) | 3120, 5);
            composerStartRestartGroup = composerStartRestartGroup;
            float fM8149constructorimpl = creationMode == CreationMode.FONDANT ? C1364Dp.m8149constructorimpl(48.0f) : C1364Dp.m8149constructorimpl(36.0f);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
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
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1668750732, "C375@24989L25,375@24978L292,379@25294L25,379@25283L292:EditorScreens.kt#o00eoc");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1747284869, "CC(remember):EditorScreens.kt#9igjgp");
            int i4 = i3 & 112;
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(workbenchState) | (i4 == 32);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda26
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return EditorScreensKt.EditorHistoryActions$lambda$115$lambda$114$lambda$111$lambda$110(workbenchState, creationMode);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            Function0 function0 = (Function0) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            IconButtonKt.IconButton(function0, TestTagKt.testTag(SizeKt.m1479height3ABfNKs(SizeKt.m1498width3ABfNKs(Modifier.INSTANCE, fM8149constructorimpl), C1364Dp.m8149constructorimpl(48.0f)), "undo_creation"), workbenchState.canUndo(creationMode) || !workbenchState.getHasSvip(), iconButtonColorsM2768iconButtonColorsro_MJ88, null, null, ComposableSingletons$EditorScreensKt.INSTANCE.m8582getLambda$1528775200$app(), composerStartRestartGroup, 1572864, 48);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1747275109, "CC(remember):EditorScreens.kt#9igjgp");
            boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(workbenchState) | (i4 == 32);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda27
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return EditorScreensKt.EditorHistoryActions$lambda$115$lambda$114$lambda$113$lambda$112(workbenchState, creationMode);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            Function0 function1 = (Function0) objRememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            IconButtonKt.IconButton(function1, TestTagKt.testTag(SizeKt.m1479height3ABfNKs(SizeKt.m1498width3ABfNKs(Modifier.INSTANCE, fM8149constructorimpl), C1364Dp.m8149constructorimpl(48.0f)), "redo_creation"), workbenchState.canRedo(creationMode) || !workbenchState.getHasSvip(), iconButtonColorsM2768iconButtonColorsro_MJ88, null, null, ComposableSingletons$EditorScreensKt.INSTANCE.m8584getLambda$1953587945$app(), composerStartRestartGroup, 1572864, 48);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComponentsKt.SvipMark(PaddingKt.m1451paddingqDBjuR0$default(boxScopeInstance.align(Modifier.INSTANCE, Alignment.INSTANCE.getTopEnd()), 0.0f, C1364Dp.m8149constructorimpl(1.0f), C1364Dp.m8149constructorimpl(2.0f), 0.0f, 9, null), composerStartRestartGroup, 0, 0);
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
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda28
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return EditorScreensKt.EditorHistoryActions$lambda$116(workbenchState, creationMode, i, (Composer) obj, ((Integer) obj2).intValue());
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

    /* JADX WARN: Code duplicated, block: B:100:0x0155  */
    /* JADX WARN: Code duplicated, block: B:102:0x0159  */
    /* JADX WARN: Code duplicated, block: B:103:0x015e  */
    /* JADX WARN: Code duplicated, block: B:105:0x0164  */
    /* JADX WARN: Code duplicated, block: B:106:0x0169  */
    /* JADX WARN: Code duplicated, block: B:109:0x019c  */
    /* JADX WARN: Code duplicated, block: B:111:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:113:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:116:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:120:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:121:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:124:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:125:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:127:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:128:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:130:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:131:0x0211  */
    /* JADX WARN: Code duplicated, block: B:133:0x0219  */
    /* JADX WARN: Code duplicated, block: B:134:0x021c  */
    /* JADX WARN: Code duplicated, block: B:137:0x0259  */
    /* JADX WARN: Code duplicated, block: B:139:0x0263  */
    /* JADX WARN: Code duplicated, block: B:142:0x0273  */
    /* JADX WARN: Code duplicated, block: B:144:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x0047  */
    /* JADX WARN: Code duplicated, block: B:24:0x004a  */
    /* JADX WARN: Code duplicated, block: B:26:0x004e  */
    /* JADX WARN: Code duplicated, block: B:28:0x0056  */
    /* JADX WARN: Code duplicated, block: B:29:0x0059  */
    /* JADX WARN: Code duplicated, block: B:34:0x0063  */
    /* JADX WARN: Code duplicated, block: B:35:0x0066  */
    /* JADX WARN: Code duplicated, block: B:37:0x006a  */
    /* JADX WARN: Code duplicated, block: B:39:0x0072  */
    /* JADX WARN: Code duplicated, block: B:40:0x0075  */
    /* JADX WARN: Code duplicated, block: B:45:0x007f  */
    /* JADX WARN: Code duplicated, block: B:46:0x0082  */
    /* JADX WARN: Code duplicated, block: B:48:0x0086  */
    /* JADX WARN: Code duplicated, block: B:50:0x008e  */
    /* JADX WARN: Code duplicated, block: B:51:0x0091  */
    /* JADX WARN: Code duplicated, block: B:56:0x009d  */
    /* JADX WARN: Code duplicated, block: B:57:0x009f  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:61:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:71:0x00cc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:72:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:76:0x00da  */
    /* JADX WARN: Code duplicated, block: B:77:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:79:0x00df  */
    /* JADX WARN: Code duplicated, block: B:80:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:82:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:83:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:85:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:86:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:89:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:92:0x0113  */
    /* JADX WARN: Code duplicated, block: B:95:0x0133  */
    /* JADX WARN: Code duplicated, block: B:98:0x014d  */
    public static final void PaperPreview(final EditorDraft draft, Modifier modifier, Integer num, boolean z, boolean z2, boolean z3, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        int i4;
        Integer num2;
        int i5;
        int i6;
        boolean z4;
        int i7;
        int i8;
        boolean z5;
        int i9;
        int i10;
        boolean z6;
        int i11;
        int i12;
        boolean z7;
        Composer composer2;
        final Modifier modifier3;
        final Integer num3;
        final boolean z8;
        final boolean z9;
        final boolean z10;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Modifier modifier4;
        final Integer num4;
        final boolean z11;
        final boolean z12;
        boolean z13;
        Object objRememberedValue;
        Object objRememberedValue2;
        final PageParameters parameters;
        boolean z14;
        float width;
        final float height;
        boolean zChanged;
        Object objRememberedValue3;
        int page;
        List<String> listEmptyList;
        RoundedCornerShape rectangleShape;
        CloudColors cloudColors;
        long jM8567getSurface0d7_KjU;
        BorderStroke borderStrokeM919BorderStrokecXLIe8U;
        float f;
        Intrinsics.checkNotNullParameter(draft, "draft");
        Composer composerStartRestartGroup = composer.startRestartGroup(162829068);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(PaperPreview)N(draft,modifier,runningProgress,showRulers,showCoordinates,framed)390@25893L41,391@25956L41,396@26212L126,399@26657L6439,397@26343L6753:EditorScreens.kt#o00eoc");
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(draft) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i13 = i2 & 2;
        if (i13 == 0) {
            if ((i & 48) == 0) {
                modifier2 = modifier;
                i3 |= composerStartRestartGroup.changed(modifier2) ? 32 : 16;
            }
            i4 = i2 & 4;
            if (i4 != 0) {
                if ((i & KyberEngine.KyberPolyBytes) == 0) {
                    num2 = num;
                    if (composerStartRestartGroup.changed(num2)) {
                        i5 = 256;
                    } else {
                        i5 = 128;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 8;
                if (i6 != 0) {
                    if ((i & 3072) == 0) {
                        z4 = z;
                        if (composerStartRestartGroup.changed(z4)) {
                            i7 = 2048;
                        } else {
                            i7 = 1024;
                        }
                        i3 |= i7;
                    }
                    i8 = i2 & 16;
                    if (i8 != 0) {
                        if ((i & 24576) == 0) {
                            z5 = z2;
                            if (composerStartRestartGroup.changed(z5)) {
                                i9 = 16384;
                            } else {
                                i9 = 8192;
                            }
                            i3 |= i9;
                        }
                        i10 = i2 & 32;
                        if (i10 != 0) {
                            if ((196608 & i) == 0) {
                                z6 = z3;
                                if (composerStartRestartGroup.changed(z6)) {
                                    i11 = 131072;
                                } else {
                                    i11 = 65536;
                                }
                                i3 |= i11;
                            }
                            i12 = i3;
                            if ((74899 & i12) != 74898) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            if (composerStartRestartGroup.shouldExecute(z7, i12 & 1)) {
                                composer2 = composerStartRestartGroup;
                                composer2.skipToGroupEnd();
                                modifier3 = modifier2;
                                num3 = num2;
                                z8 = z4;
                                z9 = z5;
                                z10 = z6;
                            } else {
                                if (i13 != 0) {
                                    modifier4 = Modifier.INSTANCE;
                                } else {
                                    modifier4 = modifier2;
                                }
                                if (i4 != 0) {
                                    num4 = null;
                                } else {
                                    num4 = num2;
                                }
                                if (i6 != 0) {
                                    z11 = false;
                                } else {
                                    z11 = z4;
                                }
                                if (i8 != 0) {
                                    z12 = false;
                                } else {
                                    z12 = z5;
                                }
                                if (i10 != 0) {
                                    z13 = true;
                                } else {
                                    z13 = z6;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(162829068, i12, -1, "com.example.xie.workbench.PaperPreview (EditorScreens.kt:389)");
                                }
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1859918613, "CC(remember):EditorScreens.kt#9igjgp");
                                objRememberedValue = composerStartRestartGroup.rememberedValue();
                                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = new Paint(1);
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                }
                                final Paint paint = (Paint) objRememberedValue;
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1859920629, "CC(remember):EditorScreens.kt#9igjgp");
                                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue2 = new Paint(1);
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                                }
                                final Paint paint2 = (Paint) objRememberedValue2;
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                parameters = draft.getParameters();
                                z14 = parameters.getRotation() != 90 || parameters.getRotation() == 270;
                                if (z14) {
                                    width = parameters.getHeight();
                                } else {
                                    width = parameters.getWidth();
                                }
                                if (z14) {
                                    height = parameters.getWidth();
                                } else {
                                    height = parameters.getHeight();
                                }
                                String text = draft.getText();
                                PageParameters parameters2 = draft.getParameters();
                                int page2 = draft.getPage();
                                WritingEffects writingEffects = draft.getWritingEffects();
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1859928906, "CC(remember):EditorScreens.kt#9igjgp");
                                zChanged = composerStartRestartGroup.changed(page2) | composerStartRestartGroup.changed(text) | composerStartRestartGroup.changed(parameters2) | composerStartRestartGroup.changed(writingEffects);
                                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                                if (!zChanged || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                                    List<List<String>> pages = draft.getPages();
                                    page = draft.getPage();
                                    if (page >= 0 || page >= pages.size()) {
                                        listEmptyList = CollectionsKt.emptyList();
                                    } else {
                                        listEmptyList = pages.get(page);
                                    }
                                    objRememberedValue3 = listEmptyList;
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                                }
                                final List list = (List) objRememberedValue3;
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                if (z13) {
                                    rectangleShape = RoundedCornerShapeKt.m1755RoundedCornerShape0680j_4(C1364Dp.m8149constructorimpl(10.0f));
                                } else {
                                    rectangleShape = RectangleShapeKt.getRectangleShape();
                                }
                                Shape shape = rectangleShape;
                                if (draft.getMode() == CreationMode.FONDANT) {
                                    jM8567getSurface0d7_KjU = CloudColors.INSTANCE.m8553getFondant0d7_KjU();
                                } else {
                                    cloudColors = CloudColors.INSTANCE;
                                    if (z11) {
                                        jM8567getSurface0d7_KjU = cloudColors.m8549getBackground0d7_KjU();
                                    } else {
                                        jM8567getSurface0d7_KjU = cloudColors.m8567getSurface0d7_KjU();
                                    }
                                }
                                if (z13) {
                                    borderStrokeM919BorderStrokecXLIe8U = BorderStrokeKt.m919BorderStrokecXLIe8U(C1364Dp.m8149constructorimpl(1.0f), CloudColors.INSTANCE.m8558getLine0d7_KjU());
                                } else {
                                    borderStrokeM919BorderStrokecXLIe8U = null;
                                }
                                if (z13) {
                                    f = 2.0f;
                                } else {
                                    f = 0.0f;
                                }
                                final float f2 = width;
                                composer2 = composerStartRestartGroup;
                                Modifier modifier5 = modifier4;
                                SurfaceKt.m3198SurfaceT9BRK9s(modifier5, shape, jM8567getSurface0d7_KjU, 0L, 0.0f, C1364Dp.m8149constructorimpl(f), borderStrokeM919BorderStrokecXLIe8U, ComposableLambdaKt.rememberComposableLambda(-1328309935, true, new Function2() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda30
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return EditorScreensKt.PaperPreview$lambda$131(draft, list, z11, f2, height, z12, parameters, paint, num4, paint2, (Composer) obj, ((Integer) obj2).intValue());
                                    }
                                }, composerStartRestartGroup, 54), composer2, ((i12 >> 3) & 14) | 12582912, 24);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                                z8 = z11;
                                z9 = z12;
                                num3 = num4;
                                modifier3 = modifier5;
                                z10 = z13;
                            }
                            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                            if (scopeUpdateScopeEndRestartGroup != null) {
                                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda31
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return EditorScreensKt.PaperPreview$lambda$132(draft, modifier3, num3, z8, z9, z10, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                                    }
                                });
                            }
                        }
                        i3 |= ProfileVerifier.CompilationStatus.f218xf2722a21;
                        z6 = z3;
                        i12 = i3;
                        if ((74899 & i12) != 74898) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        if (composerStartRestartGroup.shouldExecute(z7, i12 & 1)) {
                            composer2 = composerStartRestartGroup;
                            composer2.skipToGroupEnd();
                            modifier3 = modifier2;
                            num3 = num2;
                            z8 = z4;
                            z9 = z5;
                            z10 = z6;
                        } else {
                            if (i13 != 0) {
                                modifier4 = Modifier.INSTANCE;
                            } else {
                                modifier4 = modifier2;
                            }
                            if (i4 != 0) {
                                num4 = null;
                            } else {
                                num4 = num2;
                            }
                            if (i6 != 0) {
                                z11 = false;
                            } else {
                                z11 = z4;
                            }
                            if (i8 != 0) {
                                z12 = false;
                            } else {
                                z12 = z5;
                            }
                            if (i10 != 0) {
                                z13 = true;
                            } else {
                                z13 = z6;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(162829068, i12, -1, "com.example.xie.workbench.PaperPreview (EditorScreens.kt:389)");
                            }
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1859918613, "CC(remember):EditorScreens.kt#9igjgp");
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = new Paint(1);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            final Paint paint3 = (Paint) objRememberedValue;
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1859920629, "CC(remember):EditorScreens.kt#9igjgp");
                            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue2 = new Paint(1);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            }
                            final Paint paint4 = (Paint) objRememberedValue2;
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            parameters = draft.getParameters();
                            if (parameters.getRotation() != 90) {
                            }
                            if (z14) {
                                width = parameters.getHeight();
                            } else {
                                width = parameters.getWidth();
                            }
                            if (z14) {
                                height = parameters.getWidth();
                            } else {
                                height = parameters.getHeight();
                            }
                            String text2 = draft.getText();
                            PageParameters parameters3 = draft.getParameters();
                            int page3 = draft.getPage();
                            WritingEffects writingEffects2 = draft.getWritingEffects();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1859928906, "CC(remember):EditorScreens.kt#9igjgp");
                            zChanged = composerStartRestartGroup.changed(page3) | composerStartRestartGroup.changed(text2) | composerStartRestartGroup.changed(parameters3) | composerStartRestartGroup.changed(writingEffects2);
                            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                            if (!zChanged) {
                                List<List<String>> pages2 = draft.getPages();
                                page = draft.getPage();
                                if (page >= 0) {
                                    listEmptyList = CollectionsKt.emptyList();
                                } else {
                                    listEmptyList = CollectionsKt.emptyList();
                                }
                                objRememberedValue3 = listEmptyList;
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                            } else {
                                List<List<String>> pages3 = draft.getPages();
                                page = draft.getPage();
                                if (page >= 0) {
                                    listEmptyList = CollectionsKt.emptyList();
                                } else {
                                    listEmptyList = CollectionsKt.emptyList();
                                }
                                objRememberedValue3 = listEmptyList;
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                            }
                            final List list2 = (List) objRememberedValue3;
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            if (z13) {
                                rectangleShape = RoundedCornerShapeKt.m1755RoundedCornerShape0680j_4(C1364Dp.m8149constructorimpl(10.0f));
                            } else {
                                rectangleShape = RectangleShapeKt.getRectangleShape();
                            }
                            Shape shape2 = rectangleShape;
                            if (draft.getMode() == CreationMode.FONDANT) {
                                jM8567getSurface0d7_KjU = CloudColors.INSTANCE.m8553getFondant0d7_KjU();
                            } else {
                                cloudColors = CloudColors.INSTANCE;
                                if (z11) {
                                    jM8567getSurface0d7_KjU = cloudColors.m8549getBackground0d7_KjU();
                                } else {
                                    jM8567getSurface0d7_KjU = cloudColors.m8567getSurface0d7_KjU();
                                }
                            }
                            if (z13) {
                                borderStrokeM919BorderStrokecXLIe8U = BorderStrokeKt.m919BorderStrokecXLIe8U(C1364Dp.m8149constructorimpl(1.0f), CloudColors.INSTANCE.m8558getLine0d7_KjU());
                            } else {
                                borderStrokeM919BorderStrokecXLIe8U = null;
                            }
                            if (z13) {
                                f = 2.0f;
                            } else {
                                f = 0.0f;
                            }
                            final float f3 = width;
                            composer2 = composerStartRestartGroup;
                            Modifier modifier6 = modifier4;
                            SurfaceKt.m3198SurfaceT9BRK9s(modifier6, shape2, jM8567getSurface0d7_KjU, 0L, 0.0f, C1364Dp.m8149constructorimpl(f), borderStrokeM919BorderStrokecXLIe8U, ComposableLambdaKt.rememberComposableLambda(-1328309935, true, new Function2() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda30
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return EditorScreensKt.PaperPreview$lambda$131(draft, list2, z11, f3, height, z12, parameters, paint3, num4, paint4, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            }, composerStartRestartGroup, 54), composer2, ((i12 >> 3) & 14) | 12582912, 24);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            z8 = z11;
                            z9 = z12;
                            num3 = num4;
                            modifier3 = modifier6;
                            z10 = z13;
                        }
                        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda31
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return EditorScreensKt.PaperPreview$lambda$132(draft, modifier3, num3, z8, z9, z10, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i3 |= 24576;
                    z5 = z2;
                    i10 = i2 & 32;
                    if (i10 != 0) {
                        if ((196608 & i) == 0) {
                            z6 = z3;
                            if (composerStartRestartGroup.changed(z6)) {
                                i11 = 131072;
                            } else {
                                i11 = 65536;
                            }
                            i3 |= i11;
                        }
                        i12 = i3;
                        if ((74899 & i12) != 74898) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        if (composerStartRestartGroup.shouldExecute(z7, i12 & 1)) {
                            composer2 = composerStartRestartGroup;
                            composer2.skipToGroupEnd();
                            modifier3 = modifier2;
                            num3 = num2;
                            z8 = z4;
                            z9 = z5;
                            z10 = z6;
                        } else {
                            if (i13 != 0) {
                                modifier4 = Modifier.INSTANCE;
                            } else {
                                modifier4 = modifier2;
                            }
                            if (i4 != 0) {
                                num4 = null;
                            } else {
                                num4 = num2;
                            }
                            if (i6 != 0) {
                                z11 = false;
                            } else {
                                z11 = z4;
                            }
                            if (i8 != 0) {
                                z12 = false;
                            } else {
                                z12 = z5;
                            }
                            if (i10 != 0) {
                                z13 = true;
                            } else {
                                z13 = z6;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(162829068, i12, -1, "com.example.xie.workbench.PaperPreview (EditorScreens.kt:389)");
                            }
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1859918613, "CC(remember):EditorScreens.kt#9igjgp");
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = new Paint(1);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            final Paint paint5 = (Paint) objRememberedValue;
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1859920629, "CC(remember):EditorScreens.kt#9igjgp");
                            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue2 = new Paint(1);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            }
                            final Paint paint6 = (Paint) objRememberedValue2;
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            parameters = draft.getParameters();
                            if (parameters.getRotation() != 90) {
                            }
                            if (z14) {
                                width = parameters.getHeight();
                            } else {
                                width = parameters.getWidth();
                            }
                            if (z14) {
                                height = parameters.getWidth();
                            } else {
                                height = parameters.getHeight();
                            }
                            String text3 = draft.getText();
                            PageParameters parameters4 = draft.getParameters();
                            int page4 = draft.getPage();
                            WritingEffects writingEffects3 = draft.getWritingEffects();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1859928906, "CC(remember):EditorScreens.kt#9igjgp");
                            zChanged = composerStartRestartGroup.changed(page4) | composerStartRestartGroup.changed(text3) | composerStartRestartGroup.changed(parameters4) | composerStartRestartGroup.changed(writingEffects3);
                            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                            if (!zChanged) {
                                List<List<String>> pages4 = draft.getPages();
                                page = draft.getPage();
                                if (page >= 0) {
                                    listEmptyList = CollectionsKt.emptyList();
                                } else {
                                    listEmptyList = CollectionsKt.emptyList();
                                }
                                objRememberedValue3 = listEmptyList;
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                            } else {
                                List<List<String>> pages5 = draft.getPages();
                                page = draft.getPage();
                                if (page >= 0) {
                                    listEmptyList = CollectionsKt.emptyList();
                                } else {
                                    listEmptyList = CollectionsKt.emptyList();
                                }
                                objRememberedValue3 = listEmptyList;
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                            }
                            final List list3 = (List) objRememberedValue3;
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            if (z13) {
                                rectangleShape = RoundedCornerShapeKt.m1755RoundedCornerShape0680j_4(C1364Dp.m8149constructorimpl(10.0f));
                            } else {
                                rectangleShape = RectangleShapeKt.getRectangleShape();
                            }
                            Shape shape3 = rectangleShape;
                            if (draft.getMode() == CreationMode.FONDANT) {
                                jM8567getSurface0d7_KjU = CloudColors.INSTANCE.m8553getFondant0d7_KjU();
                            } else {
                                cloudColors = CloudColors.INSTANCE;
                                if (z11) {
                                    jM8567getSurface0d7_KjU = cloudColors.m8549getBackground0d7_KjU();
                                } else {
                                    jM8567getSurface0d7_KjU = cloudColors.m8567getSurface0d7_KjU();
                                }
                            }
                            if (z13) {
                                borderStrokeM919BorderStrokecXLIe8U = BorderStrokeKt.m919BorderStrokecXLIe8U(C1364Dp.m8149constructorimpl(1.0f), CloudColors.INSTANCE.m8558getLine0d7_KjU());
                            } else {
                                borderStrokeM919BorderStrokecXLIe8U = null;
                            }
                            if (z13) {
                                f = 2.0f;
                            } else {
                                f = 0.0f;
                            }
                            final float f4 = width;
                            composer2 = composerStartRestartGroup;
                            Modifier modifier7 = modifier4;
                            SurfaceKt.m3198SurfaceT9BRK9s(modifier7, shape3, jM8567getSurface0d7_KjU, 0L, 0.0f, C1364Dp.m8149constructorimpl(f), borderStrokeM919BorderStrokecXLIe8U, ComposableLambdaKt.rememberComposableLambda(-1328309935, true, new Function2() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda30
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return EditorScreensKt.PaperPreview$lambda$131(draft, list3, z11, f4, height, z12, parameters, paint5, num4, paint6, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            }, composerStartRestartGroup, 54), composer2, ((i12 >> 3) & 14) | 12582912, 24);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            z8 = z11;
                            z9 = z12;
                            num3 = num4;
                            modifier3 = modifier7;
                            z10 = z13;
                        }
                        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda31
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return EditorScreensKt.PaperPreview$lambda$132(draft, modifier3, num3, z8, z9, z10, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i3 |= ProfileVerifier.CompilationStatus.f218xf2722a21;
                    z6 = z3;
                    i12 = i3;
                    if ((74899 & i12) != 74898) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (composerStartRestartGroup.shouldExecute(z7, i12 & 1)) {
                        composer2 = composerStartRestartGroup;
                        composer2.skipToGroupEnd();
                        modifier3 = modifier2;
                        num3 = num2;
                        z8 = z4;
                        z9 = z5;
                        z10 = z6;
                    } else {
                        if (i13 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (i4 != 0) {
                            num4 = null;
                        } else {
                            num4 = num2;
                        }
                        if (i6 != 0) {
                            z11 = false;
                        } else {
                            z11 = z4;
                        }
                        if (i8 != 0) {
                            z12 = false;
                        } else {
                            z12 = z5;
                        }
                        if (i10 != 0) {
                            z13 = true;
                        } else {
                            z13 = z6;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(162829068, i12, -1, "com.example.xie.workbench.PaperPreview (EditorScreens.kt:389)");
                        }
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1859918613, "CC(remember):EditorScreens.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = new Paint(1);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        final Paint paint7 = (Paint) objRememberedValue;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1859920629, "CC(remember):EditorScreens.kt#9igjgp");
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue2 = new Paint(1);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        final Paint paint8 = (Paint) objRememberedValue2;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        parameters = draft.getParameters();
                        if (parameters.getRotation() != 90) {
                        }
                        if (z14) {
                            width = parameters.getHeight();
                        } else {
                            width = parameters.getWidth();
                        }
                        if (z14) {
                            height = parameters.getWidth();
                        } else {
                            height = parameters.getHeight();
                        }
                        String text4 = draft.getText();
                        PageParameters parameters5 = draft.getParameters();
                        int page5 = draft.getPage();
                        WritingEffects writingEffects4 = draft.getWritingEffects();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1859928906, "CC(remember):EditorScreens.kt#9igjgp");
                        zChanged = composerStartRestartGroup.changed(page5) | composerStartRestartGroup.changed(text4) | composerStartRestartGroup.changed(parameters5) | composerStartRestartGroup.changed(writingEffects4);
                        objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            List<List<String>> pages6 = draft.getPages();
                            page = draft.getPage();
                            if (page >= 0) {
                                listEmptyList = CollectionsKt.emptyList();
                            } else {
                                listEmptyList = CollectionsKt.emptyList();
                            }
                            objRememberedValue3 = listEmptyList;
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        } else {
                            List<List<String>> pages7 = draft.getPages();
                            page = draft.getPage();
                            if (page >= 0) {
                                listEmptyList = CollectionsKt.emptyList();
                            } else {
                                listEmptyList = CollectionsKt.emptyList();
                            }
                            objRememberedValue3 = listEmptyList;
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        }
                        final List list4 = (List) objRememberedValue3;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        if (z13) {
                            rectangleShape = RoundedCornerShapeKt.m1755RoundedCornerShape0680j_4(C1364Dp.m8149constructorimpl(10.0f));
                        } else {
                            rectangleShape = RectangleShapeKt.getRectangleShape();
                        }
                        Shape shape4 = rectangleShape;
                        if (draft.getMode() == CreationMode.FONDANT) {
                            jM8567getSurface0d7_KjU = CloudColors.INSTANCE.m8553getFondant0d7_KjU();
                        } else {
                            cloudColors = CloudColors.INSTANCE;
                            if (z11) {
                                jM8567getSurface0d7_KjU = cloudColors.m8549getBackground0d7_KjU();
                            } else {
                                jM8567getSurface0d7_KjU = cloudColors.m8567getSurface0d7_KjU();
                            }
                        }
                        if (z13) {
                            borderStrokeM919BorderStrokecXLIe8U = BorderStrokeKt.m919BorderStrokecXLIe8U(C1364Dp.m8149constructorimpl(1.0f), CloudColors.INSTANCE.m8558getLine0d7_KjU());
                        } else {
                            borderStrokeM919BorderStrokecXLIe8U = null;
                        }
                        if (z13) {
                            f = 2.0f;
                        } else {
                            f = 0.0f;
                        }
                        final float f5 = width;
                        composer2 = composerStartRestartGroup;
                        Modifier modifier8 = modifier4;
                        SurfaceKt.m3198SurfaceT9BRK9s(modifier8, shape4, jM8567getSurface0d7_KjU, 0L, 0.0f, C1364Dp.m8149constructorimpl(f), borderStrokeM919BorderStrokecXLIe8U, ComposableLambdaKt.rememberComposableLambda(-1328309935, true, new Function2() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda30
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return EditorScreensKt.PaperPreview$lambda$131(draft, list4, z11, f5, height, z12, parameters, paint7, num4, paint8, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composerStartRestartGroup, 54), composer2, ((i12 >> 3) & 14) | 12582912, 24);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        z8 = z11;
                        z9 = z12;
                        num3 = num4;
                        modifier3 = modifier8;
                        z10 = z13;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda31
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return EditorScreensKt.PaperPreview$lambda$132(draft, modifier3, num3, z8, z9, z10, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 3072;
                z4 = z;
                i8 = i2 & 16;
                if (i8 != 0) {
                    if ((i & 24576) == 0) {
                        z5 = z2;
                        if (composerStartRestartGroup.changed(z5)) {
                            i9 = 16384;
                        } else {
                            i9 = 8192;
                        }
                        i3 |= i9;
                    }
                    i10 = i2 & 32;
                    if (i10 != 0) {
                        if ((196608 & i) == 0) {
                            z6 = z3;
                            if (composerStartRestartGroup.changed(z6)) {
                                i11 = 131072;
                            } else {
                                i11 = 65536;
                            }
                            i3 |= i11;
                        }
                        i12 = i3;
                        if ((74899 & i12) != 74898) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        if (composerStartRestartGroup.shouldExecute(z7, i12 & 1)) {
                            composer2 = composerStartRestartGroup;
                            composer2.skipToGroupEnd();
                            modifier3 = modifier2;
                            num3 = num2;
                            z8 = z4;
                            z9 = z5;
                            z10 = z6;
                        } else {
                            if (i13 != 0) {
                                modifier4 = Modifier.INSTANCE;
                            } else {
                                modifier4 = modifier2;
                            }
                            if (i4 != 0) {
                                num4 = null;
                            } else {
                                num4 = num2;
                            }
                            if (i6 != 0) {
                                z11 = false;
                            } else {
                                z11 = z4;
                            }
                            if (i8 != 0) {
                                z12 = false;
                            } else {
                                z12 = z5;
                            }
                            if (i10 != 0) {
                                z13 = true;
                            } else {
                                z13 = z6;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(162829068, i12, -1, "com.example.xie.workbench.PaperPreview (EditorScreens.kt:389)");
                            }
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1859918613, "CC(remember):EditorScreens.kt#9igjgp");
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = new Paint(1);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            final Paint paint9 = (Paint) objRememberedValue;
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1859920629, "CC(remember):EditorScreens.kt#9igjgp");
                            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue2 = new Paint(1);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            }
                            final Paint paint10 = (Paint) objRememberedValue2;
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            parameters = draft.getParameters();
                            if (parameters.getRotation() != 90) {
                            }
                            if (z14) {
                                width = parameters.getHeight();
                            } else {
                                width = parameters.getWidth();
                            }
                            if (z14) {
                                height = parameters.getWidth();
                            } else {
                                height = parameters.getHeight();
                            }
                            String text5 = draft.getText();
                            PageParameters parameters6 = draft.getParameters();
                            int page6 = draft.getPage();
                            WritingEffects writingEffects5 = draft.getWritingEffects();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1859928906, "CC(remember):EditorScreens.kt#9igjgp");
                            zChanged = composerStartRestartGroup.changed(page6) | composerStartRestartGroup.changed(text5) | composerStartRestartGroup.changed(parameters6) | composerStartRestartGroup.changed(writingEffects5);
                            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                            if (!zChanged) {
                                List<List<String>> pages8 = draft.getPages();
                                page = draft.getPage();
                                if (page >= 0) {
                                    listEmptyList = CollectionsKt.emptyList();
                                } else {
                                    listEmptyList = CollectionsKt.emptyList();
                                }
                                objRememberedValue3 = listEmptyList;
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                            } else {
                                List<List<String>> pages9 = draft.getPages();
                                page = draft.getPage();
                                if (page >= 0) {
                                    listEmptyList = CollectionsKt.emptyList();
                                } else {
                                    listEmptyList = CollectionsKt.emptyList();
                                }
                                objRememberedValue3 = listEmptyList;
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                            }
                            final List list5 = (List) objRememberedValue3;
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            if (z13) {
                                rectangleShape = RoundedCornerShapeKt.m1755RoundedCornerShape0680j_4(C1364Dp.m8149constructorimpl(10.0f));
                            } else {
                                rectangleShape = RectangleShapeKt.getRectangleShape();
                            }
                            Shape shape5 = rectangleShape;
                            if (draft.getMode() == CreationMode.FONDANT) {
                                jM8567getSurface0d7_KjU = CloudColors.INSTANCE.m8553getFondant0d7_KjU();
                            } else {
                                cloudColors = CloudColors.INSTANCE;
                                if (z11) {
                                    jM8567getSurface0d7_KjU = cloudColors.m8549getBackground0d7_KjU();
                                } else {
                                    jM8567getSurface0d7_KjU = cloudColors.m8567getSurface0d7_KjU();
                                }
                            }
                            if (z13) {
                                borderStrokeM919BorderStrokecXLIe8U = BorderStrokeKt.m919BorderStrokecXLIe8U(C1364Dp.m8149constructorimpl(1.0f), CloudColors.INSTANCE.m8558getLine0d7_KjU());
                            } else {
                                borderStrokeM919BorderStrokecXLIe8U = null;
                            }
                            if (z13) {
                                f = 2.0f;
                            } else {
                                f = 0.0f;
                            }
                            final float f6 = width;
                            composer2 = composerStartRestartGroup;
                            Modifier modifier9 = modifier4;
                            SurfaceKt.m3198SurfaceT9BRK9s(modifier9, shape5, jM8567getSurface0d7_KjU, 0L, 0.0f, C1364Dp.m8149constructorimpl(f), borderStrokeM919BorderStrokecXLIe8U, ComposableLambdaKt.rememberComposableLambda(-1328309935, true, new Function2() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda30
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return EditorScreensKt.PaperPreview$lambda$131(draft, list5, z11, f6, height, z12, parameters, paint9, num4, paint10, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            }, composerStartRestartGroup, 54), composer2, ((i12 >> 3) & 14) | 12582912, 24);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            z8 = z11;
                            z9 = z12;
                            num3 = num4;
                            modifier3 = modifier9;
                            z10 = z13;
                        }
                        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda31
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return EditorScreensKt.PaperPreview$lambda$132(draft, modifier3, num3, z8, z9, z10, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i3 |= ProfileVerifier.CompilationStatus.f218xf2722a21;
                    z6 = z3;
                    i12 = i3;
                    if ((74899 & i12) != 74898) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (composerStartRestartGroup.shouldExecute(z7, i12 & 1)) {
                        composer2 = composerStartRestartGroup;
                        composer2.skipToGroupEnd();
                        modifier3 = modifier2;
                        num3 = num2;
                        z8 = z4;
                        z9 = z5;
                        z10 = z6;
                    } else {
                        if (i13 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (i4 != 0) {
                            num4 = null;
                        } else {
                            num4 = num2;
                        }
                        if (i6 != 0) {
                            z11 = false;
                        } else {
                            z11 = z4;
                        }
                        if (i8 != 0) {
                            z12 = false;
                        } else {
                            z12 = z5;
                        }
                        if (i10 != 0) {
                            z13 = true;
                        } else {
                            z13 = z6;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(162829068, i12, -1, "com.example.xie.workbench.PaperPreview (EditorScreens.kt:389)");
                        }
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1859918613, "CC(remember):EditorScreens.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = new Paint(1);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        final Paint paint11 = (Paint) objRememberedValue;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1859920629, "CC(remember):EditorScreens.kt#9igjgp");
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue2 = new Paint(1);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        final Paint paint12 = (Paint) objRememberedValue2;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        parameters = draft.getParameters();
                        if (parameters.getRotation() != 90) {
                        }
                        if (z14) {
                            width = parameters.getHeight();
                        } else {
                            width = parameters.getWidth();
                        }
                        if (z14) {
                            height = parameters.getWidth();
                        } else {
                            height = parameters.getHeight();
                        }
                        String text6 = draft.getText();
                        PageParameters parameters7 = draft.getParameters();
                        int page7 = draft.getPage();
                        WritingEffects writingEffects6 = draft.getWritingEffects();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1859928906, "CC(remember):EditorScreens.kt#9igjgp");
                        zChanged = composerStartRestartGroup.changed(page7) | composerStartRestartGroup.changed(text6) | composerStartRestartGroup.changed(parameters7) | composerStartRestartGroup.changed(writingEffects6);
                        objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            List<List<String>> pages10 = draft.getPages();
                            page = draft.getPage();
                            if (page >= 0) {
                                listEmptyList = CollectionsKt.emptyList();
                            } else {
                                listEmptyList = CollectionsKt.emptyList();
                            }
                            objRememberedValue3 = listEmptyList;
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        } else {
                            List<List<String>> pages11 = draft.getPages();
                            page = draft.getPage();
                            if (page >= 0) {
                                listEmptyList = CollectionsKt.emptyList();
                            } else {
                                listEmptyList = CollectionsKt.emptyList();
                            }
                            objRememberedValue3 = listEmptyList;
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        }
                        final List list6 = (List) objRememberedValue3;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        if (z13) {
                            rectangleShape = RoundedCornerShapeKt.m1755RoundedCornerShape0680j_4(C1364Dp.m8149constructorimpl(10.0f));
                        } else {
                            rectangleShape = RectangleShapeKt.getRectangleShape();
                        }
                        Shape shape6 = rectangleShape;
                        if (draft.getMode() == CreationMode.FONDANT) {
                            jM8567getSurface0d7_KjU = CloudColors.INSTANCE.m8553getFondant0d7_KjU();
                        } else {
                            cloudColors = CloudColors.INSTANCE;
                            if (z11) {
                                jM8567getSurface0d7_KjU = cloudColors.m8549getBackground0d7_KjU();
                            } else {
                                jM8567getSurface0d7_KjU = cloudColors.m8567getSurface0d7_KjU();
                            }
                        }
                        if (z13) {
                            borderStrokeM919BorderStrokecXLIe8U = BorderStrokeKt.m919BorderStrokecXLIe8U(C1364Dp.m8149constructorimpl(1.0f), CloudColors.INSTANCE.m8558getLine0d7_KjU());
                        } else {
                            borderStrokeM919BorderStrokecXLIe8U = null;
                        }
                        if (z13) {
                            f = 2.0f;
                        } else {
                            f = 0.0f;
                        }
                        final float f7 = width;
                        composer2 = composerStartRestartGroup;
                        Modifier modifier10 = modifier4;
                        SurfaceKt.m3198SurfaceT9BRK9s(modifier10, shape6, jM8567getSurface0d7_KjU, 0L, 0.0f, C1364Dp.m8149constructorimpl(f), borderStrokeM919BorderStrokecXLIe8U, ComposableLambdaKt.rememberComposableLambda(-1328309935, true, new Function2() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda30
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return EditorScreensKt.PaperPreview$lambda$131(draft, list6, z11, f7, height, z12, parameters, paint11, num4, paint12, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composerStartRestartGroup, 54), composer2, ((i12 >> 3) & 14) | 12582912, 24);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        z8 = z11;
                        z9 = z12;
                        num3 = num4;
                        modifier3 = modifier10;
                        z10 = z13;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda31
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return EditorScreensKt.PaperPreview$lambda$132(draft, modifier3, num3, z8, z9, z10, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 24576;
                z5 = z2;
                i10 = i2 & 32;
                if (i10 != 0) {
                    if ((196608 & i) == 0) {
                        z6 = z3;
                        if (composerStartRestartGroup.changed(z6)) {
                            i11 = 131072;
                        } else {
                            i11 = 65536;
                        }
                        i3 |= i11;
                    }
                    i12 = i3;
                    if ((74899 & i12) != 74898) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (composerStartRestartGroup.shouldExecute(z7, i12 & 1)) {
                        composer2 = composerStartRestartGroup;
                        composer2.skipToGroupEnd();
                        modifier3 = modifier2;
                        num3 = num2;
                        z8 = z4;
                        z9 = z5;
                        z10 = z6;
                    } else {
                        if (i13 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (i4 != 0) {
                            num4 = null;
                        } else {
                            num4 = num2;
                        }
                        if (i6 != 0) {
                            z11 = false;
                        } else {
                            z11 = z4;
                        }
                        if (i8 != 0) {
                            z12 = false;
                        } else {
                            z12 = z5;
                        }
                        if (i10 != 0) {
                            z13 = true;
                        } else {
                            z13 = z6;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(162829068, i12, -1, "com.example.xie.workbench.PaperPreview (EditorScreens.kt:389)");
                        }
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1859918613, "CC(remember):EditorScreens.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = new Paint(1);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        final Paint paint13 = (Paint) objRememberedValue;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1859920629, "CC(remember):EditorScreens.kt#9igjgp");
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue2 = new Paint(1);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        final Paint paint14 = (Paint) objRememberedValue2;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        parameters = draft.getParameters();
                        if (parameters.getRotation() != 90) {
                        }
                        if (z14) {
                            width = parameters.getHeight();
                        } else {
                            width = parameters.getWidth();
                        }
                        if (z14) {
                            height = parameters.getWidth();
                        } else {
                            height = parameters.getHeight();
                        }
                        String text7 = draft.getText();
                        PageParameters parameters8 = draft.getParameters();
                        int page8 = draft.getPage();
                        WritingEffects writingEffects7 = draft.getWritingEffects();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1859928906, "CC(remember):EditorScreens.kt#9igjgp");
                        zChanged = composerStartRestartGroup.changed(page8) | composerStartRestartGroup.changed(text7) | composerStartRestartGroup.changed(parameters8) | composerStartRestartGroup.changed(writingEffects7);
                        objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            List<List<String>> pages12 = draft.getPages();
                            page = draft.getPage();
                            if (page >= 0) {
                                listEmptyList = CollectionsKt.emptyList();
                            } else {
                                listEmptyList = CollectionsKt.emptyList();
                            }
                            objRememberedValue3 = listEmptyList;
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        } else {
                            List<List<String>> pages13 = draft.getPages();
                            page = draft.getPage();
                            if (page >= 0) {
                                listEmptyList = CollectionsKt.emptyList();
                            } else {
                                listEmptyList = CollectionsKt.emptyList();
                            }
                            objRememberedValue3 = listEmptyList;
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        }
                        final List list7 = (List) objRememberedValue3;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        if (z13) {
                            rectangleShape = RoundedCornerShapeKt.m1755RoundedCornerShape0680j_4(C1364Dp.m8149constructorimpl(10.0f));
                        } else {
                            rectangleShape = RectangleShapeKt.getRectangleShape();
                        }
                        Shape shape7 = rectangleShape;
                        if (draft.getMode() == CreationMode.FONDANT) {
                            jM8567getSurface0d7_KjU = CloudColors.INSTANCE.m8553getFondant0d7_KjU();
                        } else {
                            cloudColors = CloudColors.INSTANCE;
                            if (z11) {
                                jM8567getSurface0d7_KjU = cloudColors.m8549getBackground0d7_KjU();
                            } else {
                                jM8567getSurface0d7_KjU = cloudColors.m8567getSurface0d7_KjU();
                            }
                        }
                        if (z13) {
                            borderStrokeM919BorderStrokecXLIe8U = BorderStrokeKt.m919BorderStrokecXLIe8U(C1364Dp.m8149constructorimpl(1.0f), CloudColors.INSTANCE.m8558getLine0d7_KjU());
                        } else {
                            borderStrokeM919BorderStrokecXLIe8U = null;
                        }
                        if (z13) {
                            f = 2.0f;
                        } else {
                            f = 0.0f;
                        }
                        final float f8 = width;
                        composer2 = composerStartRestartGroup;
                        Modifier modifier11 = modifier4;
                        SurfaceKt.m3198SurfaceT9BRK9s(modifier11, shape7, jM8567getSurface0d7_KjU, 0L, 0.0f, C1364Dp.m8149constructorimpl(f), borderStrokeM919BorderStrokecXLIe8U, ComposableLambdaKt.rememberComposableLambda(-1328309935, true, new Function2() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda30
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return EditorScreensKt.PaperPreview$lambda$131(draft, list7, z11, f8, height, z12, parameters, paint13, num4, paint14, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composerStartRestartGroup, 54), composer2, ((i12 >> 3) & 14) | 12582912, 24);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        z8 = z11;
                        z9 = z12;
                        num3 = num4;
                        modifier3 = modifier11;
                        z10 = z13;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda31
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return EditorScreensKt.PaperPreview$lambda$132(draft, modifier3, num3, z8, z9, z10, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= ProfileVerifier.CompilationStatus.f218xf2722a21;
                z6 = z3;
                i12 = i3;
                if ((74899 & i12) != 74898) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (composerStartRestartGroup.shouldExecute(z7, i12 & 1)) {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    modifier3 = modifier2;
                    num3 = num2;
                    z8 = z4;
                    z9 = z5;
                    z10 = z6;
                } else {
                    if (i13 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i4 != 0) {
                        num4 = null;
                    } else {
                        num4 = num2;
                    }
                    if (i6 != 0) {
                        z11 = false;
                    } else {
                        z11 = z4;
                    }
                    if (i8 != 0) {
                        z12 = false;
                    } else {
                        z12 = z5;
                    }
                    if (i10 != 0) {
                        z13 = true;
                    } else {
                        z13 = z6;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(162829068, i12, -1, "com.example.xie.workbench.PaperPreview (EditorScreens.kt:389)");
                    }
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1859918613, "CC(remember):EditorScreens.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Paint(1);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    final Paint paint15 = (Paint) objRememberedValue;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1859920629, "CC(remember):EditorScreens.kt#9igjgp");
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new Paint(1);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    final Paint paint16 = (Paint) objRememberedValue2;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    parameters = draft.getParameters();
                    if (parameters.getRotation() != 90) {
                    }
                    if (z14) {
                        width = parameters.getHeight();
                    } else {
                        width = parameters.getWidth();
                    }
                    if (z14) {
                        height = parameters.getWidth();
                    } else {
                        height = parameters.getHeight();
                    }
                    String text8 = draft.getText();
                    PageParameters parameters9 = draft.getParameters();
                    int page9 = draft.getPage();
                    WritingEffects writingEffects8 = draft.getWritingEffects();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1859928906, "CC(remember):EditorScreens.kt#9igjgp");
                    zChanged = composerStartRestartGroup.changed(page9) | composerStartRestartGroup.changed(text8) | composerStartRestartGroup.changed(parameters9) | composerStartRestartGroup.changed(writingEffects8);
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        List<List<String>> pages14 = draft.getPages();
                        page = draft.getPage();
                        if (page >= 0) {
                            listEmptyList = CollectionsKt.emptyList();
                        } else {
                            listEmptyList = CollectionsKt.emptyList();
                        }
                        objRememberedValue3 = listEmptyList;
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    } else {
                        List<List<String>> pages15 = draft.getPages();
                        page = draft.getPage();
                        if (page >= 0) {
                            listEmptyList = CollectionsKt.emptyList();
                        } else {
                            listEmptyList = CollectionsKt.emptyList();
                        }
                        objRememberedValue3 = listEmptyList;
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    final List list8 = (List) objRememberedValue3;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    if (z13) {
                        rectangleShape = RoundedCornerShapeKt.m1755RoundedCornerShape0680j_4(C1364Dp.m8149constructorimpl(10.0f));
                    } else {
                        rectangleShape = RectangleShapeKt.getRectangleShape();
                    }
                    Shape shape8 = rectangleShape;
                    if (draft.getMode() == CreationMode.FONDANT) {
                        jM8567getSurface0d7_KjU = CloudColors.INSTANCE.m8553getFondant0d7_KjU();
                    } else {
                        cloudColors = CloudColors.INSTANCE;
                        if (z11) {
                            jM8567getSurface0d7_KjU = cloudColors.m8549getBackground0d7_KjU();
                        } else {
                            jM8567getSurface0d7_KjU = cloudColors.m8567getSurface0d7_KjU();
                        }
                    }
                    if (z13) {
                        borderStrokeM919BorderStrokecXLIe8U = BorderStrokeKt.m919BorderStrokecXLIe8U(C1364Dp.m8149constructorimpl(1.0f), CloudColors.INSTANCE.m8558getLine0d7_KjU());
                    } else {
                        borderStrokeM919BorderStrokecXLIe8U = null;
                    }
                    if (z13) {
                        f = 2.0f;
                    } else {
                        f = 0.0f;
                    }
                    final float f9 = width;
                    composer2 = composerStartRestartGroup;
                    Modifier modifier12 = modifier4;
                    SurfaceKt.m3198SurfaceT9BRK9s(modifier12, shape8, jM8567getSurface0d7_KjU, 0L, 0.0f, C1364Dp.m8149constructorimpl(f), borderStrokeM919BorderStrokecXLIe8U, ComposableLambdaKt.rememberComposableLambda(-1328309935, true, new Function2() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda30
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return EditorScreensKt.PaperPreview$lambda$131(draft, list8, z11, f9, height, z12, parameters, paint15, num4, paint16, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), composer2, ((i12 >> 3) & 14) | 12582912, 24);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    z8 = z11;
                    z9 = z12;
                    num3 = num4;
                    modifier3 = modifier12;
                    z10 = z13;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda31
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return EditorScreensKt.PaperPreview$lambda$132(draft, modifier3, num3, z8, z9, z10, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= KyberEngine.KyberPolyBytes;
            num2 = num;
            i6 = i2 & 8;
            if (i6 != 0) {
                if ((i & 3072) == 0) {
                    z4 = z;
                    if (composerStartRestartGroup.changed(z4)) {
                        i7 = 2048;
                    } else {
                        i7 = 1024;
                    }
                    i3 |= i7;
                }
                i8 = i2 & 16;
                if (i8 != 0) {
                    if ((i & 24576) == 0) {
                        z5 = z2;
                        if (composerStartRestartGroup.changed(z5)) {
                            i9 = 16384;
                        } else {
                            i9 = 8192;
                        }
                        i3 |= i9;
                    }
                    i10 = i2 & 32;
                    if (i10 != 0) {
                        if ((196608 & i) == 0) {
                            z6 = z3;
                            if (composerStartRestartGroup.changed(z6)) {
                                i11 = 131072;
                            } else {
                                i11 = 65536;
                            }
                            i3 |= i11;
                        }
                        i12 = i3;
                        if ((74899 & i12) != 74898) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        if (composerStartRestartGroup.shouldExecute(z7, i12 & 1)) {
                            composer2 = composerStartRestartGroup;
                            composer2.skipToGroupEnd();
                            modifier3 = modifier2;
                            num3 = num2;
                            z8 = z4;
                            z9 = z5;
                            z10 = z6;
                        } else {
                            if (i13 != 0) {
                                modifier4 = Modifier.INSTANCE;
                            } else {
                                modifier4 = modifier2;
                            }
                            if (i4 != 0) {
                                num4 = null;
                            } else {
                                num4 = num2;
                            }
                            if (i6 != 0) {
                                z11 = false;
                            } else {
                                z11 = z4;
                            }
                            if (i8 != 0) {
                                z12 = false;
                            } else {
                                z12 = z5;
                            }
                            if (i10 != 0) {
                                z13 = true;
                            } else {
                                z13 = z6;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(162829068, i12, -1, "com.example.xie.workbench.PaperPreview (EditorScreens.kt:389)");
                            }
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1859918613, "CC(remember):EditorScreens.kt#9igjgp");
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = new Paint(1);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            final Paint paint17 = (Paint) objRememberedValue;
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1859920629, "CC(remember):EditorScreens.kt#9igjgp");
                            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue2 = new Paint(1);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            }
                            final Paint paint18 = (Paint) objRememberedValue2;
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            parameters = draft.getParameters();
                            if (parameters.getRotation() != 90) {
                            }
                            if (z14) {
                                width = parameters.getHeight();
                            } else {
                                width = parameters.getWidth();
                            }
                            if (z14) {
                                height = parameters.getWidth();
                            } else {
                                height = parameters.getHeight();
                            }
                            String text9 = draft.getText();
                            PageParameters parameters10 = draft.getParameters();
                            int page10 = draft.getPage();
                            WritingEffects writingEffects9 = draft.getWritingEffects();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1859928906, "CC(remember):EditorScreens.kt#9igjgp");
                            zChanged = composerStartRestartGroup.changed(page10) | composerStartRestartGroup.changed(text9) | composerStartRestartGroup.changed(parameters10) | composerStartRestartGroup.changed(writingEffects9);
                            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                            if (!zChanged) {
                                List<List<String>> pages16 = draft.getPages();
                                page = draft.getPage();
                                if (page >= 0) {
                                    listEmptyList = CollectionsKt.emptyList();
                                } else {
                                    listEmptyList = CollectionsKt.emptyList();
                                }
                                objRememberedValue3 = listEmptyList;
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                            } else {
                                List<List<String>> pages17 = draft.getPages();
                                page = draft.getPage();
                                if (page >= 0) {
                                    listEmptyList = CollectionsKt.emptyList();
                                } else {
                                    listEmptyList = CollectionsKt.emptyList();
                                }
                                objRememberedValue3 = listEmptyList;
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                            }
                            final List list9 = (List) objRememberedValue3;
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            if (z13) {
                                rectangleShape = RoundedCornerShapeKt.m1755RoundedCornerShape0680j_4(C1364Dp.m8149constructorimpl(10.0f));
                            } else {
                                rectangleShape = RectangleShapeKt.getRectangleShape();
                            }
                            Shape shape9 = rectangleShape;
                            if (draft.getMode() == CreationMode.FONDANT) {
                                jM8567getSurface0d7_KjU = CloudColors.INSTANCE.m8553getFondant0d7_KjU();
                            } else {
                                cloudColors = CloudColors.INSTANCE;
                                if (z11) {
                                    jM8567getSurface0d7_KjU = cloudColors.m8549getBackground0d7_KjU();
                                } else {
                                    jM8567getSurface0d7_KjU = cloudColors.m8567getSurface0d7_KjU();
                                }
                            }
                            if (z13) {
                                borderStrokeM919BorderStrokecXLIe8U = BorderStrokeKt.m919BorderStrokecXLIe8U(C1364Dp.m8149constructorimpl(1.0f), CloudColors.INSTANCE.m8558getLine0d7_KjU());
                            } else {
                                borderStrokeM919BorderStrokecXLIe8U = null;
                            }
                            if (z13) {
                                f = 2.0f;
                            } else {
                                f = 0.0f;
                            }
                            final float f10 = width;
                            composer2 = composerStartRestartGroup;
                            Modifier modifier13 = modifier4;
                            SurfaceKt.m3198SurfaceT9BRK9s(modifier13, shape9, jM8567getSurface0d7_KjU, 0L, 0.0f, C1364Dp.m8149constructorimpl(f), borderStrokeM919BorderStrokecXLIe8U, ComposableLambdaKt.rememberComposableLambda(-1328309935, true, new Function2() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda30
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return EditorScreensKt.PaperPreview$lambda$131(draft, list9, z11, f10, height, z12, parameters, paint17, num4, paint18, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            }, composerStartRestartGroup, 54), composer2, ((i12 >> 3) & 14) | 12582912, 24);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            z8 = z11;
                            z9 = z12;
                            num3 = num4;
                            modifier3 = modifier13;
                            z10 = z13;
                        }
                        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda31
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return EditorScreensKt.PaperPreview$lambda$132(draft, modifier3, num3, z8, z9, z10, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i3 |= ProfileVerifier.CompilationStatus.f218xf2722a21;
                    z6 = z3;
                    i12 = i3;
                    if ((74899 & i12) != 74898) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (composerStartRestartGroup.shouldExecute(z7, i12 & 1)) {
                        composer2 = composerStartRestartGroup;
                        composer2.skipToGroupEnd();
                        modifier3 = modifier2;
                        num3 = num2;
                        z8 = z4;
                        z9 = z5;
                        z10 = z6;
                    } else {
                        if (i13 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (i4 != 0) {
                            num4 = null;
                        } else {
                            num4 = num2;
                        }
                        if (i6 != 0) {
                            z11 = false;
                        } else {
                            z11 = z4;
                        }
                        if (i8 != 0) {
                            z12 = false;
                        } else {
                            z12 = z5;
                        }
                        if (i10 != 0) {
                            z13 = true;
                        } else {
                            z13 = z6;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(162829068, i12, -1, "com.example.xie.workbench.PaperPreview (EditorScreens.kt:389)");
                        }
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1859918613, "CC(remember):EditorScreens.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = new Paint(1);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        final Paint paint19 = (Paint) objRememberedValue;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1859920629, "CC(remember):EditorScreens.kt#9igjgp");
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue2 = new Paint(1);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        final Paint paint110 = (Paint) objRememberedValue2;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        parameters = draft.getParameters();
                        if (parameters.getRotation() != 90) {
                        }
                        if (z14) {
                            width = parameters.getHeight();
                        } else {
                            width = parameters.getWidth();
                        }
                        if (z14) {
                            height = parameters.getWidth();
                        } else {
                            height = parameters.getHeight();
                        }
                        String text10 = draft.getText();
                        PageParameters parameters11 = draft.getParameters();
                        int page11 = draft.getPage();
                        WritingEffects writingEffects10 = draft.getWritingEffects();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1859928906, "CC(remember):EditorScreens.kt#9igjgp");
                        zChanged = composerStartRestartGroup.changed(page11) | composerStartRestartGroup.changed(text10) | composerStartRestartGroup.changed(parameters11) | composerStartRestartGroup.changed(writingEffects10);
                        objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            List<List<String>> pages18 = draft.getPages();
                            page = draft.getPage();
                            if (page >= 0) {
                                listEmptyList = CollectionsKt.emptyList();
                            } else {
                                listEmptyList = CollectionsKt.emptyList();
                            }
                            objRememberedValue3 = listEmptyList;
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        } else {
                            List<List<String>> pages19 = draft.getPages();
                            page = draft.getPage();
                            if (page >= 0) {
                                listEmptyList = CollectionsKt.emptyList();
                            } else {
                                listEmptyList = CollectionsKt.emptyList();
                            }
                            objRememberedValue3 = listEmptyList;
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        }
                        final List list10 = (List) objRememberedValue3;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        if (z13) {
                            rectangleShape = RoundedCornerShapeKt.m1755RoundedCornerShape0680j_4(C1364Dp.m8149constructorimpl(10.0f));
                        } else {
                            rectangleShape = RectangleShapeKt.getRectangleShape();
                        }
                        Shape shape10 = rectangleShape;
                        if (draft.getMode() == CreationMode.FONDANT) {
                            jM8567getSurface0d7_KjU = CloudColors.INSTANCE.m8553getFondant0d7_KjU();
                        } else {
                            cloudColors = CloudColors.INSTANCE;
                            if (z11) {
                                jM8567getSurface0d7_KjU = cloudColors.m8549getBackground0d7_KjU();
                            } else {
                                jM8567getSurface0d7_KjU = cloudColors.m8567getSurface0d7_KjU();
                            }
                        }
                        if (z13) {
                            borderStrokeM919BorderStrokecXLIe8U = BorderStrokeKt.m919BorderStrokecXLIe8U(C1364Dp.m8149constructorimpl(1.0f), CloudColors.INSTANCE.m8558getLine0d7_KjU());
                        } else {
                            borderStrokeM919BorderStrokecXLIe8U = null;
                        }
                        if (z13) {
                            f = 2.0f;
                        } else {
                            f = 0.0f;
                        }
                        final float f11 = width;
                        composer2 = composerStartRestartGroup;
                        Modifier modifier14 = modifier4;
                        SurfaceKt.m3198SurfaceT9BRK9s(modifier14, shape10, jM8567getSurface0d7_KjU, 0L, 0.0f, C1364Dp.m8149constructorimpl(f), borderStrokeM919BorderStrokecXLIe8U, ComposableLambdaKt.rememberComposableLambda(-1328309935, true, new Function2() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda30
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return EditorScreensKt.PaperPreview$lambda$131(draft, list10, z11, f11, height, z12, parameters, paint19, num4, paint110, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composerStartRestartGroup, 54), composer2, ((i12 >> 3) & 14) | 12582912, 24);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        z8 = z11;
                        z9 = z12;
                        num3 = num4;
                        modifier3 = modifier14;
                        z10 = z13;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda31
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return EditorScreensKt.PaperPreview$lambda$132(draft, modifier3, num3, z8, z9, z10, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 24576;
                z5 = z2;
                i10 = i2 & 32;
                if (i10 != 0) {
                    if ((196608 & i) == 0) {
                        z6 = z3;
                        if (composerStartRestartGroup.changed(z6)) {
                            i11 = 131072;
                        } else {
                            i11 = 65536;
                        }
                        i3 |= i11;
                    }
                    i12 = i3;
                    if ((74899 & i12) != 74898) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (composerStartRestartGroup.shouldExecute(z7, i12 & 1)) {
                        composer2 = composerStartRestartGroup;
                        composer2.skipToGroupEnd();
                        modifier3 = modifier2;
                        num3 = num2;
                        z8 = z4;
                        z9 = z5;
                        z10 = z6;
                    } else {
                        if (i13 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (i4 != 0) {
                            num4 = null;
                        } else {
                            num4 = num2;
                        }
                        if (i6 != 0) {
                            z11 = false;
                        } else {
                            z11 = z4;
                        }
                        if (i8 != 0) {
                            z12 = false;
                        } else {
                            z12 = z5;
                        }
                        if (i10 != 0) {
                            z13 = true;
                        } else {
                            z13 = z6;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(162829068, i12, -1, "com.example.xie.workbench.PaperPreview (EditorScreens.kt:389)");
                        }
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1859918613, "CC(remember):EditorScreens.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = new Paint(1);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        final Paint paint111 = (Paint) objRememberedValue;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1859920629, "CC(remember):EditorScreens.kt#9igjgp");
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue2 = new Paint(1);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        final Paint paint112 = (Paint) objRememberedValue2;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        parameters = draft.getParameters();
                        if (parameters.getRotation() != 90) {
                        }
                        if (z14) {
                            width = parameters.getHeight();
                        } else {
                            width = parameters.getWidth();
                        }
                        if (z14) {
                            height = parameters.getWidth();
                        } else {
                            height = parameters.getHeight();
                        }
                        String text11 = draft.getText();
                        PageParameters parameters12 = draft.getParameters();
                        int page12 = draft.getPage();
                        WritingEffects writingEffects11 = draft.getWritingEffects();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1859928906, "CC(remember):EditorScreens.kt#9igjgp");
                        zChanged = composerStartRestartGroup.changed(page12) | composerStartRestartGroup.changed(text11) | composerStartRestartGroup.changed(parameters12) | composerStartRestartGroup.changed(writingEffects11);
                        objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            List<List<String>> pages110 = draft.getPages();
                            page = draft.getPage();
                            if (page >= 0) {
                                listEmptyList = CollectionsKt.emptyList();
                            } else {
                                listEmptyList = CollectionsKt.emptyList();
                            }
                            objRememberedValue3 = listEmptyList;
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        } else {
                            List<List<String>> pages111 = draft.getPages();
                            page = draft.getPage();
                            if (page >= 0) {
                                listEmptyList = CollectionsKt.emptyList();
                            } else {
                                listEmptyList = CollectionsKt.emptyList();
                            }
                            objRememberedValue3 = listEmptyList;
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        }
                        final List list11 = (List) objRememberedValue3;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        if (z13) {
                            rectangleShape = RoundedCornerShapeKt.m1755RoundedCornerShape0680j_4(C1364Dp.m8149constructorimpl(10.0f));
                        } else {
                            rectangleShape = RectangleShapeKt.getRectangleShape();
                        }
                        Shape shape11 = rectangleShape;
                        if (draft.getMode() == CreationMode.FONDANT) {
                            jM8567getSurface0d7_KjU = CloudColors.INSTANCE.m8553getFondant0d7_KjU();
                        } else {
                            cloudColors = CloudColors.INSTANCE;
                            if (z11) {
                                jM8567getSurface0d7_KjU = cloudColors.m8549getBackground0d7_KjU();
                            } else {
                                jM8567getSurface0d7_KjU = cloudColors.m8567getSurface0d7_KjU();
                            }
                        }
                        if (z13) {
                            borderStrokeM919BorderStrokecXLIe8U = BorderStrokeKt.m919BorderStrokecXLIe8U(C1364Dp.m8149constructorimpl(1.0f), CloudColors.INSTANCE.m8558getLine0d7_KjU());
                        } else {
                            borderStrokeM919BorderStrokecXLIe8U = null;
                        }
                        if (z13) {
                            f = 2.0f;
                        } else {
                            f = 0.0f;
                        }
                        final float f12 = width;
                        composer2 = composerStartRestartGroup;
                        Modifier modifier15 = modifier4;
                        SurfaceKt.m3198SurfaceT9BRK9s(modifier15, shape11, jM8567getSurface0d7_KjU, 0L, 0.0f, C1364Dp.m8149constructorimpl(f), borderStrokeM919BorderStrokecXLIe8U, ComposableLambdaKt.rememberComposableLambda(-1328309935, true, new Function2() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda30
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return EditorScreensKt.PaperPreview$lambda$131(draft, list11, z11, f12, height, z12, parameters, paint111, num4, paint112, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composerStartRestartGroup, 54), composer2, ((i12 >> 3) & 14) | 12582912, 24);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        z8 = z11;
                        z9 = z12;
                        num3 = num4;
                        modifier3 = modifier15;
                        z10 = z13;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda31
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return EditorScreensKt.PaperPreview$lambda$132(draft, modifier3, num3, z8, z9, z10, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= ProfileVerifier.CompilationStatus.f218xf2722a21;
                z6 = z3;
                i12 = i3;
                if ((74899 & i12) != 74898) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (composerStartRestartGroup.shouldExecute(z7, i12 & 1)) {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    modifier3 = modifier2;
                    num3 = num2;
                    z8 = z4;
                    z9 = z5;
                    z10 = z6;
                } else {
                    if (i13 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i4 != 0) {
                        num4 = null;
                    } else {
                        num4 = num2;
                    }
                    if (i6 != 0) {
                        z11 = false;
                    } else {
                        z11 = z4;
                    }
                    if (i8 != 0) {
                        z12 = false;
                    } else {
                        z12 = z5;
                    }
                    if (i10 != 0) {
                        z13 = true;
                    } else {
                        z13 = z6;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(162829068, i12, -1, "com.example.xie.workbench.PaperPreview (EditorScreens.kt:389)");
                    }
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1859918613, "CC(remember):EditorScreens.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Paint(1);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    final Paint paint113 = (Paint) objRememberedValue;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1859920629, "CC(remember):EditorScreens.kt#9igjgp");
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new Paint(1);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    final Paint paint114 = (Paint) objRememberedValue2;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    parameters = draft.getParameters();
                    if (parameters.getRotation() != 90) {
                    }
                    if (z14) {
                        width = parameters.getHeight();
                    } else {
                        width = parameters.getWidth();
                    }
                    if (z14) {
                        height = parameters.getWidth();
                    } else {
                        height = parameters.getHeight();
                    }
                    String text12 = draft.getText();
                    PageParameters parameters13 = draft.getParameters();
                    int page13 = draft.getPage();
                    WritingEffects writingEffects12 = draft.getWritingEffects();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1859928906, "CC(remember):EditorScreens.kt#9igjgp");
                    zChanged = composerStartRestartGroup.changed(page13) | composerStartRestartGroup.changed(text12) | composerStartRestartGroup.changed(parameters13) | composerStartRestartGroup.changed(writingEffects12);
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        List<List<String>> pages112 = draft.getPages();
                        page = draft.getPage();
                        if (page >= 0) {
                            listEmptyList = CollectionsKt.emptyList();
                        } else {
                            listEmptyList = CollectionsKt.emptyList();
                        }
                        objRememberedValue3 = listEmptyList;
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    } else {
                        List<List<String>> pages113 = draft.getPages();
                        page = draft.getPage();
                        if (page >= 0) {
                            listEmptyList = CollectionsKt.emptyList();
                        } else {
                            listEmptyList = CollectionsKt.emptyList();
                        }
                        objRememberedValue3 = listEmptyList;
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    final List list12 = (List) objRememberedValue3;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    if (z13) {
                        rectangleShape = RoundedCornerShapeKt.m1755RoundedCornerShape0680j_4(C1364Dp.m8149constructorimpl(10.0f));
                    } else {
                        rectangleShape = RectangleShapeKt.getRectangleShape();
                    }
                    Shape shape12 = rectangleShape;
                    if (draft.getMode() == CreationMode.FONDANT) {
                        jM8567getSurface0d7_KjU = CloudColors.INSTANCE.m8553getFondant0d7_KjU();
                    } else {
                        cloudColors = CloudColors.INSTANCE;
                        if (z11) {
                            jM8567getSurface0d7_KjU = cloudColors.m8549getBackground0d7_KjU();
                        } else {
                            jM8567getSurface0d7_KjU = cloudColors.m8567getSurface0d7_KjU();
                        }
                    }
                    if (z13) {
                        borderStrokeM919BorderStrokecXLIe8U = BorderStrokeKt.m919BorderStrokecXLIe8U(C1364Dp.m8149constructorimpl(1.0f), CloudColors.INSTANCE.m8558getLine0d7_KjU());
                    } else {
                        borderStrokeM919BorderStrokecXLIe8U = null;
                    }
                    if (z13) {
                        f = 2.0f;
                    } else {
                        f = 0.0f;
                    }
                    final float f13 = width;
                    composer2 = composerStartRestartGroup;
                    Modifier modifier16 = modifier4;
                    SurfaceKt.m3198SurfaceT9BRK9s(modifier16, shape12, jM8567getSurface0d7_KjU, 0L, 0.0f, C1364Dp.m8149constructorimpl(f), borderStrokeM919BorderStrokecXLIe8U, ComposableLambdaKt.rememberComposableLambda(-1328309935, true, new Function2() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda30
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return EditorScreensKt.PaperPreview$lambda$131(draft, list12, z11, f13, height, z12, parameters, paint113, num4, paint114, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), composer2, ((i12 >> 3) & 14) | 12582912, 24);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    z8 = z11;
                    z9 = z12;
                    num3 = num4;
                    modifier3 = modifier16;
                    z10 = z13;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda31
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return EditorScreensKt.PaperPreview$lambda$132(draft, modifier3, num3, z8, z9, z10, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 3072;
            z4 = z;
            i8 = i2 & 16;
            if (i8 != 0) {
                if ((i & 24576) == 0) {
                    z5 = z2;
                    if (composerStartRestartGroup.changed(z5)) {
                        i9 = 16384;
                    } else {
                        i9 = 8192;
                    }
                    i3 |= i9;
                }
                i10 = i2 & 32;
                if (i10 != 0) {
                    if ((196608 & i) == 0) {
                        z6 = z3;
                        if (composerStartRestartGroup.changed(z6)) {
                            i11 = 131072;
                        } else {
                            i11 = 65536;
                        }
                        i3 |= i11;
                    }
                    i12 = i3;
                    if ((74899 & i12) != 74898) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (composerStartRestartGroup.shouldExecute(z7, i12 & 1)) {
                        composer2 = composerStartRestartGroup;
                        composer2.skipToGroupEnd();
                        modifier3 = modifier2;
                        num3 = num2;
                        z8 = z4;
                        z9 = z5;
                        z10 = z6;
                    } else {
                        if (i13 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (i4 != 0) {
                            num4 = null;
                        } else {
                            num4 = num2;
                        }
                        if (i6 != 0) {
                            z11 = false;
                        } else {
                            z11 = z4;
                        }
                        if (i8 != 0) {
                            z12 = false;
                        } else {
                            z12 = z5;
                        }
                        if (i10 != 0) {
                            z13 = true;
                        } else {
                            z13 = z6;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(162829068, i12, -1, "com.example.xie.workbench.PaperPreview (EditorScreens.kt:389)");
                        }
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1859918613, "CC(remember):EditorScreens.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = new Paint(1);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        final Paint paint115 = (Paint) objRememberedValue;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1859920629, "CC(remember):EditorScreens.kt#9igjgp");
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue2 = new Paint(1);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        final Paint paint116 = (Paint) objRememberedValue2;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        parameters = draft.getParameters();
                        if (parameters.getRotation() != 90) {
                        }
                        if (z14) {
                            width = parameters.getHeight();
                        } else {
                            width = parameters.getWidth();
                        }
                        if (z14) {
                            height = parameters.getWidth();
                        } else {
                            height = parameters.getHeight();
                        }
                        String text13 = draft.getText();
                        PageParameters parameters14 = draft.getParameters();
                        int page14 = draft.getPage();
                        WritingEffects writingEffects13 = draft.getWritingEffects();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1859928906, "CC(remember):EditorScreens.kt#9igjgp");
                        zChanged = composerStartRestartGroup.changed(page14) | composerStartRestartGroup.changed(text13) | composerStartRestartGroup.changed(parameters14) | composerStartRestartGroup.changed(writingEffects13);
                        objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            List<List<String>> pages114 = draft.getPages();
                            page = draft.getPage();
                            if (page >= 0) {
                                listEmptyList = CollectionsKt.emptyList();
                            } else {
                                listEmptyList = CollectionsKt.emptyList();
                            }
                            objRememberedValue3 = listEmptyList;
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        } else {
                            List<List<String>> pages115 = draft.getPages();
                            page = draft.getPage();
                            if (page >= 0) {
                                listEmptyList = CollectionsKt.emptyList();
                            } else {
                                listEmptyList = CollectionsKt.emptyList();
                            }
                            objRememberedValue3 = listEmptyList;
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        }
                        final List list13 = (List) objRememberedValue3;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        if (z13) {
                            rectangleShape = RoundedCornerShapeKt.m1755RoundedCornerShape0680j_4(C1364Dp.m8149constructorimpl(10.0f));
                        } else {
                            rectangleShape = RectangleShapeKt.getRectangleShape();
                        }
                        Shape shape13 = rectangleShape;
                        if (draft.getMode() == CreationMode.FONDANT) {
                            jM8567getSurface0d7_KjU = CloudColors.INSTANCE.m8553getFondant0d7_KjU();
                        } else {
                            cloudColors = CloudColors.INSTANCE;
                            if (z11) {
                                jM8567getSurface0d7_KjU = cloudColors.m8549getBackground0d7_KjU();
                            } else {
                                jM8567getSurface0d7_KjU = cloudColors.m8567getSurface0d7_KjU();
                            }
                        }
                        if (z13) {
                            borderStrokeM919BorderStrokecXLIe8U = BorderStrokeKt.m919BorderStrokecXLIe8U(C1364Dp.m8149constructorimpl(1.0f), CloudColors.INSTANCE.m8558getLine0d7_KjU());
                        } else {
                            borderStrokeM919BorderStrokecXLIe8U = null;
                        }
                        if (z13) {
                            f = 2.0f;
                        } else {
                            f = 0.0f;
                        }
                        final float f14 = width;
                        composer2 = composerStartRestartGroup;
                        Modifier modifier17 = modifier4;
                        SurfaceKt.m3198SurfaceT9BRK9s(modifier17, shape13, jM8567getSurface0d7_KjU, 0L, 0.0f, C1364Dp.m8149constructorimpl(f), borderStrokeM919BorderStrokecXLIe8U, ComposableLambdaKt.rememberComposableLambda(-1328309935, true, new Function2() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda30
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return EditorScreensKt.PaperPreview$lambda$131(draft, list13, z11, f14, height, z12, parameters, paint115, num4, paint116, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composerStartRestartGroup, 54), composer2, ((i12 >> 3) & 14) | 12582912, 24);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        z8 = z11;
                        z9 = z12;
                        num3 = num4;
                        modifier3 = modifier17;
                        z10 = z13;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda31
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return EditorScreensKt.PaperPreview$lambda$132(draft, modifier3, num3, z8, z9, z10, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= ProfileVerifier.CompilationStatus.f218xf2722a21;
                z6 = z3;
                i12 = i3;
                if ((74899 & i12) != 74898) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (composerStartRestartGroup.shouldExecute(z7, i12 & 1)) {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    modifier3 = modifier2;
                    num3 = num2;
                    z8 = z4;
                    z9 = z5;
                    z10 = z6;
                } else {
                    if (i13 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i4 != 0) {
                        num4 = null;
                    } else {
                        num4 = num2;
                    }
                    if (i6 != 0) {
                        z11 = false;
                    } else {
                        z11 = z4;
                    }
                    if (i8 != 0) {
                        z12 = false;
                    } else {
                        z12 = z5;
                    }
                    if (i10 != 0) {
                        z13 = true;
                    } else {
                        z13 = z6;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(162829068, i12, -1, "com.example.xie.workbench.PaperPreview (EditorScreens.kt:389)");
                    }
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1859918613, "CC(remember):EditorScreens.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Paint(1);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    final Paint paint117 = (Paint) objRememberedValue;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1859920629, "CC(remember):EditorScreens.kt#9igjgp");
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new Paint(1);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    final Paint paint118 = (Paint) objRememberedValue2;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    parameters = draft.getParameters();
                    if (parameters.getRotation() != 90) {
                    }
                    if (z14) {
                        width = parameters.getHeight();
                    } else {
                        width = parameters.getWidth();
                    }
                    if (z14) {
                        height = parameters.getWidth();
                    } else {
                        height = parameters.getHeight();
                    }
                    String text14 = draft.getText();
                    PageParameters parameters15 = draft.getParameters();
                    int page15 = draft.getPage();
                    WritingEffects writingEffects14 = draft.getWritingEffects();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1859928906, "CC(remember):EditorScreens.kt#9igjgp");
                    zChanged = composerStartRestartGroup.changed(page15) | composerStartRestartGroup.changed(text14) | composerStartRestartGroup.changed(parameters15) | composerStartRestartGroup.changed(writingEffects14);
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        List<List<String>> pages116 = draft.getPages();
                        page = draft.getPage();
                        if (page >= 0) {
                            listEmptyList = CollectionsKt.emptyList();
                        } else {
                            listEmptyList = CollectionsKt.emptyList();
                        }
                        objRememberedValue3 = listEmptyList;
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    } else {
                        List<List<String>> pages117 = draft.getPages();
                        page = draft.getPage();
                        if (page >= 0) {
                            listEmptyList = CollectionsKt.emptyList();
                        } else {
                            listEmptyList = CollectionsKt.emptyList();
                        }
                        objRememberedValue3 = listEmptyList;
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    final List list14 = (List) objRememberedValue3;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    if (z13) {
                        rectangleShape = RoundedCornerShapeKt.m1755RoundedCornerShape0680j_4(C1364Dp.m8149constructorimpl(10.0f));
                    } else {
                        rectangleShape = RectangleShapeKt.getRectangleShape();
                    }
                    Shape shape14 = rectangleShape;
                    if (draft.getMode() == CreationMode.FONDANT) {
                        jM8567getSurface0d7_KjU = CloudColors.INSTANCE.m8553getFondant0d7_KjU();
                    } else {
                        cloudColors = CloudColors.INSTANCE;
                        if (z11) {
                            jM8567getSurface0d7_KjU = cloudColors.m8549getBackground0d7_KjU();
                        } else {
                            jM8567getSurface0d7_KjU = cloudColors.m8567getSurface0d7_KjU();
                        }
                    }
                    if (z13) {
                        borderStrokeM919BorderStrokecXLIe8U = BorderStrokeKt.m919BorderStrokecXLIe8U(C1364Dp.m8149constructorimpl(1.0f), CloudColors.INSTANCE.m8558getLine0d7_KjU());
                    } else {
                        borderStrokeM919BorderStrokecXLIe8U = null;
                    }
                    if (z13) {
                        f = 2.0f;
                    } else {
                        f = 0.0f;
                    }
                    final float f15 = width;
                    composer2 = composerStartRestartGroup;
                    Modifier modifier18 = modifier4;
                    SurfaceKt.m3198SurfaceT9BRK9s(modifier18, shape14, jM8567getSurface0d7_KjU, 0L, 0.0f, C1364Dp.m8149constructorimpl(f), borderStrokeM919BorderStrokecXLIe8U, ComposableLambdaKt.rememberComposableLambda(-1328309935, true, new Function2() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda30
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return EditorScreensKt.PaperPreview$lambda$131(draft, list14, z11, f15, height, z12, parameters, paint117, num4, paint118, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), composer2, ((i12 >> 3) & 14) | 12582912, 24);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    z8 = z11;
                    z9 = z12;
                    num3 = num4;
                    modifier3 = modifier18;
                    z10 = z13;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda31
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return EditorScreensKt.PaperPreview$lambda$132(draft, modifier3, num3, z8, z9, z10, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 24576;
            z5 = z2;
            i10 = i2 & 32;
            if (i10 != 0) {
                if ((196608 & i) == 0) {
                    z6 = z3;
                    if (composerStartRestartGroup.changed(z6)) {
                        i11 = 131072;
                    } else {
                        i11 = 65536;
                    }
                    i3 |= i11;
                }
                i12 = i3;
                if ((74899 & i12) != 74898) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (composerStartRestartGroup.shouldExecute(z7, i12 & 1)) {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    modifier3 = modifier2;
                    num3 = num2;
                    z8 = z4;
                    z9 = z5;
                    z10 = z6;
                } else {
                    if (i13 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i4 != 0) {
                        num4 = null;
                    } else {
                        num4 = num2;
                    }
                    if (i6 != 0) {
                        z11 = false;
                    } else {
                        z11 = z4;
                    }
                    if (i8 != 0) {
                        z12 = false;
                    } else {
                        z12 = z5;
                    }
                    if (i10 != 0) {
                        z13 = true;
                    } else {
                        z13 = z6;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(162829068, i12, -1, "com.example.xie.workbench.PaperPreview (EditorScreens.kt:389)");
                    }
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1859918613, "CC(remember):EditorScreens.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Paint(1);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    final Paint paint119 = (Paint) objRememberedValue;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1859920629, "CC(remember):EditorScreens.kt#9igjgp");
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new Paint(1);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    final Paint paint1110 = (Paint) objRememberedValue2;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    parameters = draft.getParameters();
                    if (parameters.getRotation() != 90) {
                    }
                    if (z14) {
                        width = parameters.getHeight();
                    } else {
                        width = parameters.getWidth();
                    }
                    if (z14) {
                        height = parameters.getWidth();
                    } else {
                        height = parameters.getHeight();
                    }
                    String text15 = draft.getText();
                    PageParameters parameters16 = draft.getParameters();
                    int page16 = draft.getPage();
                    WritingEffects writingEffects15 = draft.getWritingEffects();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1859928906, "CC(remember):EditorScreens.kt#9igjgp");
                    zChanged = composerStartRestartGroup.changed(page16) | composerStartRestartGroup.changed(text15) | composerStartRestartGroup.changed(parameters16) | composerStartRestartGroup.changed(writingEffects15);
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        List<List<String>> pages118 = draft.getPages();
                        page = draft.getPage();
                        if (page >= 0) {
                            listEmptyList = CollectionsKt.emptyList();
                        } else {
                            listEmptyList = CollectionsKt.emptyList();
                        }
                        objRememberedValue3 = listEmptyList;
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    } else {
                        List<List<String>> pages119 = draft.getPages();
                        page = draft.getPage();
                        if (page >= 0) {
                            listEmptyList = CollectionsKt.emptyList();
                        } else {
                            listEmptyList = CollectionsKt.emptyList();
                        }
                        objRememberedValue3 = listEmptyList;
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    final List list15 = (List) objRememberedValue3;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    if (z13) {
                        rectangleShape = RoundedCornerShapeKt.m1755RoundedCornerShape0680j_4(C1364Dp.m8149constructorimpl(10.0f));
                    } else {
                        rectangleShape = RectangleShapeKt.getRectangleShape();
                    }
                    Shape shape15 = rectangleShape;
                    if (draft.getMode() == CreationMode.FONDANT) {
                        jM8567getSurface0d7_KjU = CloudColors.INSTANCE.m8553getFondant0d7_KjU();
                    } else {
                        cloudColors = CloudColors.INSTANCE;
                        if (z11) {
                            jM8567getSurface0d7_KjU = cloudColors.m8549getBackground0d7_KjU();
                        } else {
                            jM8567getSurface0d7_KjU = cloudColors.m8567getSurface0d7_KjU();
                        }
                    }
                    if (z13) {
                        borderStrokeM919BorderStrokecXLIe8U = BorderStrokeKt.m919BorderStrokecXLIe8U(C1364Dp.m8149constructorimpl(1.0f), CloudColors.INSTANCE.m8558getLine0d7_KjU());
                    } else {
                        borderStrokeM919BorderStrokecXLIe8U = null;
                    }
                    if (z13) {
                        f = 2.0f;
                    } else {
                        f = 0.0f;
                    }
                    final float f16 = width;
                    composer2 = composerStartRestartGroup;
                    Modifier modifier19 = modifier4;
                    SurfaceKt.m3198SurfaceT9BRK9s(modifier19, shape15, jM8567getSurface0d7_KjU, 0L, 0.0f, C1364Dp.m8149constructorimpl(f), borderStrokeM919BorderStrokecXLIe8U, ComposableLambdaKt.rememberComposableLambda(-1328309935, true, new Function2() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda30
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return EditorScreensKt.PaperPreview$lambda$131(draft, list15, z11, f16, height, z12, parameters, paint119, num4, paint1110, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), composer2, ((i12 >> 3) & 14) | 12582912, 24);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    z8 = z11;
                    z9 = z12;
                    num3 = num4;
                    modifier3 = modifier19;
                    z10 = z13;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda31
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return EditorScreensKt.PaperPreview$lambda$132(draft, modifier3, num3, z8, z9, z10, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= ProfileVerifier.CompilationStatus.f218xf2722a21;
            z6 = z3;
            i12 = i3;
            if ((74899 & i12) != 74898) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (composerStartRestartGroup.shouldExecute(z7, i12 & 1)) {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                modifier3 = modifier2;
                num3 = num2;
                z8 = z4;
                z9 = z5;
                z10 = z6;
            } else {
                if (i13 != 0) {
                    modifier4 = Modifier.INSTANCE;
                } else {
                    modifier4 = modifier2;
                }
                if (i4 != 0) {
                    num4 = null;
                } else {
                    num4 = num2;
                }
                if (i6 != 0) {
                    z11 = false;
                } else {
                    z11 = z4;
                }
                if (i8 != 0) {
                    z12 = false;
                } else {
                    z12 = z5;
                }
                if (i10 != 0) {
                    z13 = true;
                } else {
                    z13 = z6;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(162829068, i12, -1, "com.example.xie.workbench.PaperPreview (EditorScreens.kt:389)");
                }
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1859918613, "CC(remember):EditorScreens.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Paint(1);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                final Paint paint1111 = (Paint) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1859920629, "CC(remember):EditorScreens.kt#9igjgp");
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Paint(1);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                final Paint paint1112 = (Paint) objRememberedValue2;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                parameters = draft.getParameters();
                if (parameters.getRotation() != 90) {
                }
                if (z14) {
                    width = parameters.getHeight();
                } else {
                    width = parameters.getWidth();
                }
                if (z14) {
                    height = parameters.getWidth();
                } else {
                    height = parameters.getHeight();
                }
                String text16 = draft.getText();
                PageParameters parameters17 = draft.getParameters();
                int page17 = draft.getPage();
                WritingEffects writingEffects16 = draft.getWritingEffects();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1859928906, "CC(remember):EditorScreens.kt#9igjgp");
                zChanged = composerStartRestartGroup.changed(page17) | composerStartRestartGroup.changed(text16) | composerStartRestartGroup.changed(parameters17) | composerStartRestartGroup.changed(writingEffects16);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    List<List<String>> pages1110 = draft.getPages();
                    page = draft.getPage();
                    if (page >= 0) {
                        listEmptyList = CollectionsKt.emptyList();
                    } else {
                        listEmptyList = CollectionsKt.emptyList();
                    }
                    objRememberedValue3 = listEmptyList;
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                } else {
                    List<List<String>> pages1111 = draft.getPages();
                    page = draft.getPage();
                    if (page >= 0) {
                        listEmptyList = CollectionsKt.emptyList();
                    } else {
                        listEmptyList = CollectionsKt.emptyList();
                    }
                    objRememberedValue3 = listEmptyList;
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                final List list16 = (List) objRememberedValue3;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (z13) {
                    rectangleShape = RoundedCornerShapeKt.m1755RoundedCornerShape0680j_4(C1364Dp.m8149constructorimpl(10.0f));
                } else {
                    rectangleShape = RectangleShapeKt.getRectangleShape();
                }
                Shape shape16 = rectangleShape;
                if (draft.getMode() == CreationMode.FONDANT) {
                    jM8567getSurface0d7_KjU = CloudColors.INSTANCE.m8553getFondant0d7_KjU();
                } else {
                    cloudColors = CloudColors.INSTANCE;
                    if (z11) {
                        jM8567getSurface0d7_KjU = cloudColors.m8549getBackground0d7_KjU();
                    } else {
                        jM8567getSurface0d7_KjU = cloudColors.m8567getSurface0d7_KjU();
                    }
                }
                if (z13) {
                    borderStrokeM919BorderStrokecXLIe8U = BorderStrokeKt.m919BorderStrokecXLIe8U(C1364Dp.m8149constructorimpl(1.0f), CloudColors.INSTANCE.m8558getLine0d7_KjU());
                } else {
                    borderStrokeM919BorderStrokecXLIe8U = null;
                }
                if (z13) {
                    f = 2.0f;
                } else {
                    f = 0.0f;
                }
                final float f17 = width;
                composer2 = composerStartRestartGroup;
                Modifier modifier110 = modifier4;
                SurfaceKt.m3198SurfaceT9BRK9s(modifier110, shape16, jM8567getSurface0d7_KjU, 0L, 0.0f, C1364Dp.m8149constructorimpl(f), borderStrokeM919BorderStrokecXLIe8U, ComposableLambdaKt.rememberComposableLambda(-1328309935, true, new Function2() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda30
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return EditorScreensKt.PaperPreview$lambda$131(draft, list16, z11, f17, height, z12, parameters, paint1111, num4, paint1112, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), composer2, ((i12 >> 3) & 14) | 12582912, 24);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z8 = z11;
                z9 = z12;
                num3 = num4;
                modifier3 = modifier110;
                z10 = z13;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda31
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return EditorScreensKt.PaperPreview$lambda$132(draft, modifier3, num3, z8, z9, z10, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        modifier2 = modifier;
        i4 = i2 & 4;
        if (i4 != 0) {
            if ((i & KyberEngine.KyberPolyBytes) == 0) {
                num2 = num;
                if (composerStartRestartGroup.changed(num2)) {
                    i5 = 256;
                } else {
                    i5 = 128;
                }
                i3 |= i5;
            }
            i6 = i2 & 8;
            if (i6 != 0) {
                if ((i & 3072) == 0) {
                    z4 = z;
                    if (composerStartRestartGroup.changed(z4)) {
                        i7 = 2048;
                    } else {
                        i7 = 1024;
                    }
                    i3 |= i7;
                }
                i8 = i2 & 16;
                if (i8 != 0) {
                    if ((i & 24576) == 0) {
                        z5 = z2;
                        if (composerStartRestartGroup.changed(z5)) {
                            i9 = 16384;
                        } else {
                            i9 = 8192;
                        }
                        i3 |= i9;
                    }
                    i10 = i2 & 32;
                    if (i10 != 0) {
                        if ((196608 & i) == 0) {
                            z6 = z3;
                            if (composerStartRestartGroup.changed(z6)) {
                                i11 = 131072;
                            } else {
                                i11 = 65536;
                            }
                            i3 |= i11;
                        }
                        i12 = i3;
                        if ((74899 & i12) != 74898) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        if (composerStartRestartGroup.shouldExecute(z7, i12 & 1)) {
                            composer2 = composerStartRestartGroup;
                            composer2.skipToGroupEnd();
                            modifier3 = modifier2;
                            num3 = num2;
                            z8 = z4;
                            z9 = z5;
                            z10 = z6;
                        } else {
                            if (i13 != 0) {
                                modifier4 = Modifier.INSTANCE;
                            } else {
                                modifier4 = modifier2;
                            }
                            if (i4 != 0) {
                                num4 = null;
                            } else {
                                num4 = num2;
                            }
                            if (i6 != 0) {
                                z11 = false;
                            } else {
                                z11 = z4;
                            }
                            if (i8 != 0) {
                                z12 = false;
                            } else {
                                z12 = z5;
                            }
                            if (i10 != 0) {
                                z13 = true;
                            } else {
                                z13 = z6;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(162829068, i12, -1, "com.example.xie.workbench.PaperPreview (EditorScreens.kt:389)");
                            }
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1859918613, "CC(remember):EditorScreens.kt#9igjgp");
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = new Paint(1);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            final Paint paint1113 = (Paint) objRememberedValue;
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1859920629, "CC(remember):EditorScreens.kt#9igjgp");
                            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue2 = new Paint(1);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            }
                            final Paint paint1114 = (Paint) objRememberedValue2;
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            parameters = draft.getParameters();
                            if (parameters.getRotation() != 90) {
                            }
                            if (z14) {
                                width = parameters.getHeight();
                            } else {
                                width = parameters.getWidth();
                            }
                            if (z14) {
                                height = parameters.getWidth();
                            } else {
                                height = parameters.getHeight();
                            }
                            String text17 = draft.getText();
                            PageParameters parameters18 = draft.getParameters();
                            int page18 = draft.getPage();
                            WritingEffects writingEffects17 = draft.getWritingEffects();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1859928906, "CC(remember):EditorScreens.kt#9igjgp");
                            zChanged = composerStartRestartGroup.changed(page18) | composerStartRestartGroup.changed(text17) | composerStartRestartGroup.changed(parameters18) | composerStartRestartGroup.changed(writingEffects17);
                            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                            if (!zChanged) {
                                List<List<String>> pages1112 = draft.getPages();
                                page = draft.getPage();
                                if (page >= 0) {
                                    listEmptyList = CollectionsKt.emptyList();
                                } else {
                                    listEmptyList = CollectionsKt.emptyList();
                                }
                                objRememberedValue3 = listEmptyList;
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                            } else {
                                List<List<String>> pages1113 = draft.getPages();
                                page = draft.getPage();
                                if (page >= 0) {
                                    listEmptyList = CollectionsKt.emptyList();
                                } else {
                                    listEmptyList = CollectionsKt.emptyList();
                                }
                                objRememberedValue3 = listEmptyList;
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                            }
                            final List list17 = (List) objRememberedValue3;
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            if (z13) {
                                rectangleShape = RoundedCornerShapeKt.m1755RoundedCornerShape0680j_4(C1364Dp.m8149constructorimpl(10.0f));
                            } else {
                                rectangleShape = RectangleShapeKt.getRectangleShape();
                            }
                            Shape shape17 = rectangleShape;
                            if (draft.getMode() == CreationMode.FONDANT) {
                                jM8567getSurface0d7_KjU = CloudColors.INSTANCE.m8553getFondant0d7_KjU();
                            } else {
                                cloudColors = CloudColors.INSTANCE;
                                if (z11) {
                                    jM8567getSurface0d7_KjU = cloudColors.m8549getBackground0d7_KjU();
                                } else {
                                    jM8567getSurface0d7_KjU = cloudColors.m8567getSurface0d7_KjU();
                                }
                            }
                            if (z13) {
                                borderStrokeM919BorderStrokecXLIe8U = BorderStrokeKt.m919BorderStrokecXLIe8U(C1364Dp.m8149constructorimpl(1.0f), CloudColors.INSTANCE.m8558getLine0d7_KjU());
                            } else {
                                borderStrokeM919BorderStrokecXLIe8U = null;
                            }
                            if (z13) {
                                f = 2.0f;
                            } else {
                                f = 0.0f;
                            }
                            final float f18 = width;
                            composer2 = composerStartRestartGroup;
                            Modifier modifier111 = modifier4;
                            SurfaceKt.m3198SurfaceT9BRK9s(modifier111, shape17, jM8567getSurface0d7_KjU, 0L, 0.0f, C1364Dp.m8149constructorimpl(f), borderStrokeM919BorderStrokecXLIe8U, ComposableLambdaKt.rememberComposableLambda(-1328309935, true, new Function2() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda30
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return EditorScreensKt.PaperPreview$lambda$131(draft, list17, z11, f18, height, z12, parameters, paint1113, num4, paint1114, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            }, composerStartRestartGroup, 54), composer2, ((i12 >> 3) & 14) | 12582912, 24);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            z8 = z11;
                            z9 = z12;
                            num3 = num4;
                            modifier3 = modifier111;
                            z10 = z13;
                        }
                        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda31
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return EditorScreensKt.PaperPreview$lambda$132(draft, modifier3, num3, z8, z9, z10, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i3 |= ProfileVerifier.CompilationStatus.f218xf2722a21;
                    z6 = z3;
                    i12 = i3;
                    if ((74899 & i12) != 74898) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (composerStartRestartGroup.shouldExecute(z7, i12 & 1)) {
                        composer2 = composerStartRestartGroup;
                        composer2.skipToGroupEnd();
                        modifier3 = modifier2;
                        num3 = num2;
                        z8 = z4;
                        z9 = z5;
                        z10 = z6;
                    } else {
                        if (i13 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (i4 != 0) {
                            num4 = null;
                        } else {
                            num4 = num2;
                        }
                        if (i6 != 0) {
                            z11 = false;
                        } else {
                            z11 = z4;
                        }
                        if (i8 != 0) {
                            z12 = false;
                        } else {
                            z12 = z5;
                        }
                        if (i10 != 0) {
                            z13 = true;
                        } else {
                            z13 = z6;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(162829068, i12, -1, "com.example.xie.workbench.PaperPreview (EditorScreens.kt:389)");
                        }
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1859918613, "CC(remember):EditorScreens.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = new Paint(1);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        final Paint paint1115 = (Paint) objRememberedValue;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1859920629, "CC(remember):EditorScreens.kt#9igjgp");
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue2 = new Paint(1);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        final Paint paint1116 = (Paint) objRememberedValue2;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        parameters = draft.getParameters();
                        if (parameters.getRotation() != 90) {
                        }
                        if (z14) {
                            width = parameters.getHeight();
                        } else {
                            width = parameters.getWidth();
                        }
                        if (z14) {
                            height = parameters.getWidth();
                        } else {
                            height = parameters.getHeight();
                        }
                        String text18 = draft.getText();
                        PageParameters parameters19 = draft.getParameters();
                        int page19 = draft.getPage();
                        WritingEffects writingEffects18 = draft.getWritingEffects();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1859928906, "CC(remember):EditorScreens.kt#9igjgp");
                        zChanged = composerStartRestartGroup.changed(page19) | composerStartRestartGroup.changed(text18) | composerStartRestartGroup.changed(parameters19) | composerStartRestartGroup.changed(writingEffects18);
                        objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            List<List<String>> pages1114 = draft.getPages();
                            page = draft.getPage();
                            if (page >= 0) {
                                listEmptyList = CollectionsKt.emptyList();
                            } else {
                                listEmptyList = CollectionsKt.emptyList();
                            }
                            objRememberedValue3 = listEmptyList;
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        } else {
                            List<List<String>> pages1115 = draft.getPages();
                            page = draft.getPage();
                            if (page >= 0) {
                                listEmptyList = CollectionsKt.emptyList();
                            } else {
                                listEmptyList = CollectionsKt.emptyList();
                            }
                            objRememberedValue3 = listEmptyList;
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        }
                        final List list18 = (List) objRememberedValue3;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        if (z13) {
                            rectangleShape = RoundedCornerShapeKt.m1755RoundedCornerShape0680j_4(C1364Dp.m8149constructorimpl(10.0f));
                        } else {
                            rectangleShape = RectangleShapeKt.getRectangleShape();
                        }
                        Shape shape18 = rectangleShape;
                        if (draft.getMode() == CreationMode.FONDANT) {
                            jM8567getSurface0d7_KjU = CloudColors.INSTANCE.m8553getFondant0d7_KjU();
                        } else {
                            cloudColors = CloudColors.INSTANCE;
                            if (z11) {
                                jM8567getSurface0d7_KjU = cloudColors.m8549getBackground0d7_KjU();
                            } else {
                                jM8567getSurface0d7_KjU = cloudColors.m8567getSurface0d7_KjU();
                            }
                        }
                        if (z13) {
                            borderStrokeM919BorderStrokecXLIe8U = BorderStrokeKt.m919BorderStrokecXLIe8U(C1364Dp.m8149constructorimpl(1.0f), CloudColors.INSTANCE.m8558getLine0d7_KjU());
                        } else {
                            borderStrokeM919BorderStrokecXLIe8U = null;
                        }
                        if (z13) {
                            f = 2.0f;
                        } else {
                            f = 0.0f;
                        }
                        final float f19 = width;
                        composer2 = composerStartRestartGroup;
                        Modifier modifier112 = modifier4;
                        SurfaceKt.m3198SurfaceT9BRK9s(modifier112, shape18, jM8567getSurface0d7_KjU, 0L, 0.0f, C1364Dp.m8149constructorimpl(f), borderStrokeM919BorderStrokecXLIe8U, ComposableLambdaKt.rememberComposableLambda(-1328309935, true, new Function2() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda30
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return EditorScreensKt.PaperPreview$lambda$131(draft, list18, z11, f19, height, z12, parameters, paint1115, num4, paint1116, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composerStartRestartGroup, 54), composer2, ((i12 >> 3) & 14) | 12582912, 24);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        z8 = z11;
                        z9 = z12;
                        num3 = num4;
                        modifier3 = modifier112;
                        z10 = z13;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda31
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return EditorScreensKt.PaperPreview$lambda$132(draft, modifier3, num3, z8, z9, z10, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 24576;
                z5 = z2;
                i10 = i2 & 32;
                if (i10 != 0) {
                    if ((196608 & i) == 0) {
                        z6 = z3;
                        if (composerStartRestartGroup.changed(z6)) {
                            i11 = 131072;
                        } else {
                            i11 = 65536;
                        }
                        i3 |= i11;
                    }
                    i12 = i3;
                    if ((74899 & i12) != 74898) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (composerStartRestartGroup.shouldExecute(z7, i12 & 1)) {
                        composer2 = composerStartRestartGroup;
                        composer2.skipToGroupEnd();
                        modifier3 = modifier2;
                        num3 = num2;
                        z8 = z4;
                        z9 = z5;
                        z10 = z6;
                    } else {
                        if (i13 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (i4 != 0) {
                            num4 = null;
                        } else {
                            num4 = num2;
                        }
                        if (i6 != 0) {
                            z11 = false;
                        } else {
                            z11 = z4;
                        }
                        if (i8 != 0) {
                            z12 = false;
                        } else {
                            z12 = z5;
                        }
                        if (i10 != 0) {
                            z13 = true;
                        } else {
                            z13 = z6;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(162829068, i12, -1, "com.example.xie.workbench.PaperPreview (EditorScreens.kt:389)");
                        }
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1859918613, "CC(remember):EditorScreens.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = new Paint(1);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        final Paint paint1117 = (Paint) objRememberedValue;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1859920629, "CC(remember):EditorScreens.kt#9igjgp");
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue2 = new Paint(1);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        final Paint paint1118 = (Paint) objRememberedValue2;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        parameters = draft.getParameters();
                        if (parameters.getRotation() != 90) {
                        }
                        if (z14) {
                            width = parameters.getHeight();
                        } else {
                            width = parameters.getWidth();
                        }
                        if (z14) {
                            height = parameters.getWidth();
                        } else {
                            height = parameters.getHeight();
                        }
                        String text19 = draft.getText();
                        PageParameters parameters110 = draft.getParameters();
                        int page110 = draft.getPage();
                        WritingEffects writingEffects19 = draft.getWritingEffects();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1859928906, "CC(remember):EditorScreens.kt#9igjgp");
                        zChanged = composerStartRestartGroup.changed(page110) | composerStartRestartGroup.changed(text19) | composerStartRestartGroup.changed(parameters110) | composerStartRestartGroup.changed(writingEffects19);
                        objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            List<List<String>> pages1116 = draft.getPages();
                            page = draft.getPage();
                            if (page >= 0) {
                                listEmptyList = CollectionsKt.emptyList();
                            } else {
                                listEmptyList = CollectionsKt.emptyList();
                            }
                            objRememberedValue3 = listEmptyList;
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        } else {
                            List<List<String>> pages1117 = draft.getPages();
                            page = draft.getPage();
                            if (page >= 0) {
                                listEmptyList = CollectionsKt.emptyList();
                            } else {
                                listEmptyList = CollectionsKt.emptyList();
                            }
                            objRememberedValue3 = listEmptyList;
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        }
                        final List list19 = (List) objRememberedValue3;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        if (z13) {
                            rectangleShape = RoundedCornerShapeKt.m1755RoundedCornerShape0680j_4(C1364Dp.m8149constructorimpl(10.0f));
                        } else {
                            rectangleShape = RectangleShapeKt.getRectangleShape();
                        }
                        Shape shape19 = rectangleShape;
                        if (draft.getMode() == CreationMode.FONDANT) {
                            jM8567getSurface0d7_KjU = CloudColors.INSTANCE.m8553getFondant0d7_KjU();
                        } else {
                            cloudColors = CloudColors.INSTANCE;
                            if (z11) {
                                jM8567getSurface0d7_KjU = cloudColors.m8549getBackground0d7_KjU();
                            } else {
                                jM8567getSurface0d7_KjU = cloudColors.m8567getSurface0d7_KjU();
                            }
                        }
                        if (z13) {
                            borderStrokeM919BorderStrokecXLIe8U = BorderStrokeKt.m919BorderStrokecXLIe8U(C1364Dp.m8149constructorimpl(1.0f), CloudColors.INSTANCE.m8558getLine0d7_KjU());
                        } else {
                            borderStrokeM919BorderStrokecXLIe8U = null;
                        }
                        if (z13) {
                            f = 2.0f;
                        } else {
                            f = 0.0f;
                        }
                        final float f110 = width;
                        composer2 = composerStartRestartGroup;
                        Modifier modifier113 = modifier4;
                        SurfaceKt.m3198SurfaceT9BRK9s(modifier113, shape19, jM8567getSurface0d7_KjU, 0L, 0.0f, C1364Dp.m8149constructorimpl(f), borderStrokeM919BorderStrokecXLIe8U, ComposableLambdaKt.rememberComposableLambda(-1328309935, true, new Function2() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda30
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return EditorScreensKt.PaperPreview$lambda$131(draft, list19, z11, f110, height, z12, parameters, paint1117, num4, paint1118, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composerStartRestartGroup, 54), composer2, ((i12 >> 3) & 14) | 12582912, 24);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        z8 = z11;
                        z9 = z12;
                        num3 = num4;
                        modifier3 = modifier113;
                        z10 = z13;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda31
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return EditorScreensKt.PaperPreview$lambda$132(draft, modifier3, num3, z8, z9, z10, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= ProfileVerifier.CompilationStatus.f218xf2722a21;
                z6 = z3;
                i12 = i3;
                if ((74899 & i12) != 74898) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (composerStartRestartGroup.shouldExecute(z7, i12 & 1)) {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    modifier3 = modifier2;
                    num3 = num2;
                    z8 = z4;
                    z9 = z5;
                    z10 = z6;
                } else {
                    if (i13 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i4 != 0) {
                        num4 = null;
                    } else {
                        num4 = num2;
                    }
                    if (i6 != 0) {
                        z11 = false;
                    } else {
                        z11 = z4;
                    }
                    if (i8 != 0) {
                        z12 = false;
                    } else {
                        z12 = z5;
                    }
                    if (i10 != 0) {
                        z13 = true;
                    } else {
                        z13 = z6;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(162829068, i12, -1, "com.example.xie.workbench.PaperPreview (EditorScreens.kt:389)");
                    }
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1859918613, "CC(remember):EditorScreens.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Paint(1);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    final Paint paint1119 = (Paint) objRememberedValue;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1859920629, "CC(remember):EditorScreens.kt#9igjgp");
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new Paint(1);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    final Paint paint11110 = (Paint) objRememberedValue2;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    parameters = draft.getParameters();
                    if (parameters.getRotation() != 90) {
                    }
                    if (z14) {
                        width = parameters.getHeight();
                    } else {
                        width = parameters.getWidth();
                    }
                    if (z14) {
                        height = parameters.getWidth();
                    } else {
                        height = parameters.getHeight();
                    }
                    String text110 = draft.getText();
                    PageParameters parameters111 = draft.getParameters();
                    int page111 = draft.getPage();
                    WritingEffects writingEffects110 = draft.getWritingEffects();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1859928906, "CC(remember):EditorScreens.kt#9igjgp");
                    zChanged = composerStartRestartGroup.changed(page111) | composerStartRestartGroup.changed(text110) | composerStartRestartGroup.changed(parameters111) | composerStartRestartGroup.changed(writingEffects110);
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        List<List<String>> pages1118 = draft.getPages();
                        page = draft.getPage();
                        if (page >= 0) {
                            listEmptyList = CollectionsKt.emptyList();
                        } else {
                            listEmptyList = CollectionsKt.emptyList();
                        }
                        objRememberedValue3 = listEmptyList;
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    } else {
                        List<List<String>> pages1119 = draft.getPages();
                        page = draft.getPage();
                        if (page >= 0) {
                            listEmptyList = CollectionsKt.emptyList();
                        } else {
                            listEmptyList = CollectionsKt.emptyList();
                        }
                        objRememberedValue3 = listEmptyList;
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    final List list110 = (List) objRememberedValue3;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    if (z13) {
                        rectangleShape = RoundedCornerShapeKt.m1755RoundedCornerShape0680j_4(C1364Dp.m8149constructorimpl(10.0f));
                    } else {
                        rectangleShape = RectangleShapeKt.getRectangleShape();
                    }
                    Shape shape110 = rectangleShape;
                    if (draft.getMode() == CreationMode.FONDANT) {
                        jM8567getSurface0d7_KjU = CloudColors.INSTANCE.m8553getFondant0d7_KjU();
                    } else {
                        cloudColors = CloudColors.INSTANCE;
                        if (z11) {
                            jM8567getSurface0d7_KjU = cloudColors.m8549getBackground0d7_KjU();
                        } else {
                            jM8567getSurface0d7_KjU = cloudColors.m8567getSurface0d7_KjU();
                        }
                    }
                    if (z13) {
                        borderStrokeM919BorderStrokecXLIe8U = BorderStrokeKt.m919BorderStrokecXLIe8U(C1364Dp.m8149constructorimpl(1.0f), CloudColors.INSTANCE.m8558getLine0d7_KjU());
                    } else {
                        borderStrokeM919BorderStrokecXLIe8U = null;
                    }
                    if (z13) {
                        f = 2.0f;
                    } else {
                        f = 0.0f;
                    }
                    final float f111 = width;
                    composer2 = composerStartRestartGroup;
                    Modifier modifier114 = modifier4;
                    SurfaceKt.m3198SurfaceT9BRK9s(modifier114, shape110, jM8567getSurface0d7_KjU, 0L, 0.0f, C1364Dp.m8149constructorimpl(f), borderStrokeM919BorderStrokecXLIe8U, ComposableLambdaKt.rememberComposableLambda(-1328309935, true, new Function2() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda30
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return EditorScreensKt.PaperPreview$lambda$131(draft, list110, z11, f111, height, z12, parameters, paint1119, num4, paint11110, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), composer2, ((i12 >> 3) & 14) | 12582912, 24);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    z8 = z11;
                    z9 = z12;
                    num3 = num4;
                    modifier3 = modifier114;
                    z10 = z13;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda31
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return EditorScreensKt.PaperPreview$lambda$132(draft, modifier3, num3, z8, z9, z10, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 3072;
            z4 = z;
            i8 = i2 & 16;
            if (i8 != 0) {
                if ((i & 24576) == 0) {
                    z5 = z2;
                    if (composerStartRestartGroup.changed(z5)) {
                        i9 = 16384;
                    } else {
                        i9 = 8192;
                    }
                    i3 |= i9;
                }
                i10 = i2 & 32;
                if (i10 != 0) {
                    if ((196608 & i) == 0) {
                        z6 = z3;
                        if (composerStartRestartGroup.changed(z6)) {
                            i11 = 131072;
                        } else {
                            i11 = 65536;
                        }
                        i3 |= i11;
                    }
                    i12 = i3;
                    if ((74899 & i12) != 74898) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (composerStartRestartGroup.shouldExecute(z7, i12 & 1)) {
                        composer2 = composerStartRestartGroup;
                        composer2.skipToGroupEnd();
                        modifier3 = modifier2;
                        num3 = num2;
                        z8 = z4;
                        z9 = z5;
                        z10 = z6;
                    } else {
                        if (i13 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (i4 != 0) {
                            num4 = null;
                        } else {
                            num4 = num2;
                        }
                        if (i6 != 0) {
                            z11 = false;
                        } else {
                            z11 = z4;
                        }
                        if (i8 != 0) {
                            z12 = false;
                        } else {
                            z12 = z5;
                        }
                        if (i10 != 0) {
                            z13 = true;
                        } else {
                            z13 = z6;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(162829068, i12, -1, "com.example.xie.workbench.PaperPreview (EditorScreens.kt:389)");
                        }
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1859918613, "CC(remember):EditorScreens.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = new Paint(1);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        final Paint paint11111 = (Paint) objRememberedValue;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1859920629, "CC(remember):EditorScreens.kt#9igjgp");
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue2 = new Paint(1);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        final Paint paint11112 = (Paint) objRememberedValue2;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        parameters = draft.getParameters();
                        if (parameters.getRotation() != 90) {
                        }
                        if (z14) {
                            width = parameters.getHeight();
                        } else {
                            width = parameters.getWidth();
                        }
                        if (z14) {
                            height = parameters.getWidth();
                        } else {
                            height = parameters.getHeight();
                        }
                        String text111 = draft.getText();
                        PageParameters parameters112 = draft.getParameters();
                        int page112 = draft.getPage();
                        WritingEffects writingEffects111 = draft.getWritingEffects();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1859928906, "CC(remember):EditorScreens.kt#9igjgp");
                        zChanged = composerStartRestartGroup.changed(page112) | composerStartRestartGroup.changed(text111) | composerStartRestartGroup.changed(parameters112) | composerStartRestartGroup.changed(writingEffects111);
                        objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            List<List<String>> pages11110 = draft.getPages();
                            page = draft.getPage();
                            if (page >= 0) {
                                listEmptyList = CollectionsKt.emptyList();
                            } else {
                                listEmptyList = CollectionsKt.emptyList();
                            }
                            objRememberedValue3 = listEmptyList;
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        } else {
                            List<List<String>> pages11111 = draft.getPages();
                            page = draft.getPage();
                            if (page >= 0) {
                                listEmptyList = CollectionsKt.emptyList();
                            } else {
                                listEmptyList = CollectionsKt.emptyList();
                            }
                            objRememberedValue3 = listEmptyList;
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        }
                        final List list111 = (List) objRememberedValue3;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        if (z13) {
                            rectangleShape = RoundedCornerShapeKt.m1755RoundedCornerShape0680j_4(C1364Dp.m8149constructorimpl(10.0f));
                        } else {
                            rectangleShape = RectangleShapeKt.getRectangleShape();
                        }
                        Shape shape111 = rectangleShape;
                        if (draft.getMode() == CreationMode.FONDANT) {
                            jM8567getSurface0d7_KjU = CloudColors.INSTANCE.m8553getFondant0d7_KjU();
                        } else {
                            cloudColors = CloudColors.INSTANCE;
                            if (z11) {
                                jM8567getSurface0d7_KjU = cloudColors.m8549getBackground0d7_KjU();
                            } else {
                                jM8567getSurface0d7_KjU = cloudColors.m8567getSurface0d7_KjU();
                            }
                        }
                        if (z13) {
                            borderStrokeM919BorderStrokecXLIe8U = BorderStrokeKt.m919BorderStrokecXLIe8U(C1364Dp.m8149constructorimpl(1.0f), CloudColors.INSTANCE.m8558getLine0d7_KjU());
                        } else {
                            borderStrokeM919BorderStrokecXLIe8U = null;
                        }
                        if (z13) {
                            f = 2.0f;
                        } else {
                            f = 0.0f;
                        }
                        final float f112 = width;
                        composer2 = composerStartRestartGroup;
                        Modifier modifier115 = modifier4;
                        SurfaceKt.m3198SurfaceT9BRK9s(modifier115, shape111, jM8567getSurface0d7_KjU, 0L, 0.0f, C1364Dp.m8149constructorimpl(f), borderStrokeM919BorderStrokecXLIe8U, ComposableLambdaKt.rememberComposableLambda(-1328309935, true, new Function2() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda30
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return EditorScreensKt.PaperPreview$lambda$131(draft, list111, z11, f112, height, z12, parameters, paint11111, num4, paint11112, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composerStartRestartGroup, 54), composer2, ((i12 >> 3) & 14) | 12582912, 24);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        z8 = z11;
                        z9 = z12;
                        num3 = num4;
                        modifier3 = modifier115;
                        z10 = z13;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda31
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return EditorScreensKt.PaperPreview$lambda$132(draft, modifier3, num3, z8, z9, z10, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= ProfileVerifier.CompilationStatus.f218xf2722a21;
                z6 = z3;
                i12 = i3;
                if ((74899 & i12) != 74898) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (composerStartRestartGroup.shouldExecute(z7, i12 & 1)) {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    modifier3 = modifier2;
                    num3 = num2;
                    z8 = z4;
                    z9 = z5;
                    z10 = z6;
                } else {
                    if (i13 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i4 != 0) {
                        num4 = null;
                    } else {
                        num4 = num2;
                    }
                    if (i6 != 0) {
                        z11 = false;
                    } else {
                        z11 = z4;
                    }
                    if (i8 != 0) {
                        z12 = false;
                    } else {
                        z12 = z5;
                    }
                    if (i10 != 0) {
                        z13 = true;
                    } else {
                        z13 = z6;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(162829068, i12, -1, "com.example.xie.workbench.PaperPreview (EditorScreens.kt:389)");
                    }
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1859918613, "CC(remember):EditorScreens.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Paint(1);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    final Paint paint11113 = (Paint) objRememberedValue;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1859920629, "CC(remember):EditorScreens.kt#9igjgp");
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new Paint(1);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    final Paint paint11114 = (Paint) objRememberedValue2;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    parameters = draft.getParameters();
                    if (parameters.getRotation() != 90) {
                    }
                    if (z14) {
                        width = parameters.getHeight();
                    } else {
                        width = parameters.getWidth();
                    }
                    if (z14) {
                        height = parameters.getWidth();
                    } else {
                        height = parameters.getHeight();
                    }
                    String text112 = draft.getText();
                    PageParameters parameters113 = draft.getParameters();
                    int page113 = draft.getPage();
                    WritingEffects writingEffects112 = draft.getWritingEffects();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1859928906, "CC(remember):EditorScreens.kt#9igjgp");
                    zChanged = composerStartRestartGroup.changed(page113) | composerStartRestartGroup.changed(text112) | composerStartRestartGroup.changed(parameters113) | composerStartRestartGroup.changed(writingEffects112);
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        List<List<String>> pages11112 = draft.getPages();
                        page = draft.getPage();
                        if (page >= 0) {
                            listEmptyList = CollectionsKt.emptyList();
                        } else {
                            listEmptyList = CollectionsKt.emptyList();
                        }
                        objRememberedValue3 = listEmptyList;
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    } else {
                        List<List<String>> pages11113 = draft.getPages();
                        page = draft.getPage();
                        if (page >= 0) {
                            listEmptyList = CollectionsKt.emptyList();
                        } else {
                            listEmptyList = CollectionsKt.emptyList();
                        }
                        objRememberedValue3 = listEmptyList;
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    final List list112 = (List) objRememberedValue3;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    if (z13) {
                        rectangleShape = RoundedCornerShapeKt.m1755RoundedCornerShape0680j_4(C1364Dp.m8149constructorimpl(10.0f));
                    } else {
                        rectangleShape = RectangleShapeKt.getRectangleShape();
                    }
                    Shape shape112 = rectangleShape;
                    if (draft.getMode() == CreationMode.FONDANT) {
                        jM8567getSurface0d7_KjU = CloudColors.INSTANCE.m8553getFondant0d7_KjU();
                    } else {
                        cloudColors = CloudColors.INSTANCE;
                        if (z11) {
                            jM8567getSurface0d7_KjU = cloudColors.m8549getBackground0d7_KjU();
                        } else {
                            jM8567getSurface0d7_KjU = cloudColors.m8567getSurface0d7_KjU();
                        }
                    }
                    if (z13) {
                        borderStrokeM919BorderStrokecXLIe8U = BorderStrokeKt.m919BorderStrokecXLIe8U(C1364Dp.m8149constructorimpl(1.0f), CloudColors.INSTANCE.m8558getLine0d7_KjU());
                    } else {
                        borderStrokeM919BorderStrokecXLIe8U = null;
                    }
                    if (z13) {
                        f = 2.0f;
                    } else {
                        f = 0.0f;
                    }
                    final float f113 = width;
                    composer2 = composerStartRestartGroup;
                    Modifier modifier116 = modifier4;
                    SurfaceKt.m3198SurfaceT9BRK9s(modifier116, shape112, jM8567getSurface0d7_KjU, 0L, 0.0f, C1364Dp.m8149constructorimpl(f), borderStrokeM919BorderStrokecXLIe8U, ComposableLambdaKt.rememberComposableLambda(-1328309935, true, new Function2() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda30
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return EditorScreensKt.PaperPreview$lambda$131(draft, list112, z11, f113, height, z12, parameters, paint11113, num4, paint11114, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), composer2, ((i12 >> 3) & 14) | 12582912, 24);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    z8 = z11;
                    z9 = z12;
                    num3 = num4;
                    modifier3 = modifier116;
                    z10 = z13;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda31
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return EditorScreensKt.PaperPreview$lambda$132(draft, modifier3, num3, z8, z9, z10, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 24576;
            z5 = z2;
            i10 = i2 & 32;
            if (i10 != 0) {
                if ((196608 & i) == 0) {
                    z6 = z3;
                    if (composerStartRestartGroup.changed(z6)) {
                        i11 = 131072;
                    } else {
                        i11 = 65536;
                    }
                    i3 |= i11;
                }
                i12 = i3;
                if ((74899 & i12) != 74898) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (composerStartRestartGroup.shouldExecute(z7, i12 & 1)) {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    modifier3 = modifier2;
                    num3 = num2;
                    z8 = z4;
                    z9 = z5;
                    z10 = z6;
                } else {
                    if (i13 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i4 != 0) {
                        num4 = null;
                    } else {
                        num4 = num2;
                    }
                    if (i6 != 0) {
                        z11 = false;
                    } else {
                        z11 = z4;
                    }
                    if (i8 != 0) {
                        z12 = false;
                    } else {
                        z12 = z5;
                    }
                    if (i10 != 0) {
                        z13 = true;
                    } else {
                        z13 = z6;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(162829068, i12, -1, "com.example.xie.workbench.PaperPreview (EditorScreens.kt:389)");
                    }
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1859918613, "CC(remember):EditorScreens.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Paint(1);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    final Paint paint11115 = (Paint) objRememberedValue;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1859920629, "CC(remember):EditorScreens.kt#9igjgp");
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new Paint(1);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    final Paint paint11116 = (Paint) objRememberedValue2;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    parameters = draft.getParameters();
                    if (parameters.getRotation() != 90) {
                    }
                    if (z14) {
                        width = parameters.getHeight();
                    } else {
                        width = parameters.getWidth();
                    }
                    if (z14) {
                        height = parameters.getWidth();
                    } else {
                        height = parameters.getHeight();
                    }
                    String text113 = draft.getText();
                    PageParameters parameters114 = draft.getParameters();
                    int page114 = draft.getPage();
                    WritingEffects writingEffects113 = draft.getWritingEffects();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1859928906, "CC(remember):EditorScreens.kt#9igjgp");
                    zChanged = composerStartRestartGroup.changed(page114) | composerStartRestartGroup.changed(text113) | composerStartRestartGroup.changed(parameters114) | composerStartRestartGroup.changed(writingEffects113);
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        List<List<String>> pages11114 = draft.getPages();
                        page = draft.getPage();
                        if (page >= 0) {
                            listEmptyList = CollectionsKt.emptyList();
                        } else {
                            listEmptyList = CollectionsKt.emptyList();
                        }
                        objRememberedValue3 = listEmptyList;
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    } else {
                        List<List<String>> pages11115 = draft.getPages();
                        page = draft.getPage();
                        if (page >= 0) {
                            listEmptyList = CollectionsKt.emptyList();
                        } else {
                            listEmptyList = CollectionsKt.emptyList();
                        }
                        objRememberedValue3 = listEmptyList;
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    final List list113 = (List) objRememberedValue3;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    if (z13) {
                        rectangleShape = RoundedCornerShapeKt.m1755RoundedCornerShape0680j_4(C1364Dp.m8149constructorimpl(10.0f));
                    } else {
                        rectangleShape = RectangleShapeKt.getRectangleShape();
                    }
                    Shape shape113 = rectangleShape;
                    if (draft.getMode() == CreationMode.FONDANT) {
                        jM8567getSurface0d7_KjU = CloudColors.INSTANCE.m8553getFondant0d7_KjU();
                    } else {
                        cloudColors = CloudColors.INSTANCE;
                        if (z11) {
                            jM8567getSurface0d7_KjU = cloudColors.m8549getBackground0d7_KjU();
                        } else {
                            jM8567getSurface0d7_KjU = cloudColors.m8567getSurface0d7_KjU();
                        }
                    }
                    if (z13) {
                        borderStrokeM919BorderStrokecXLIe8U = BorderStrokeKt.m919BorderStrokecXLIe8U(C1364Dp.m8149constructorimpl(1.0f), CloudColors.INSTANCE.m8558getLine0d7_KjU());
                    } else {
                        borderStrokeM919BorderStrokecXLIe8U = null;
                    }
                    if (z13) {
                        f = 2.0f;
                    } else {
                        f = 0.0f;
                    }
                    final float f114 = width;
                    composer2 = composerStartRestartGroup;
                    Modifier modifier117 = modifier4;
                    SurfaceKt.m3198SurfaceT9BRK9s(modifier117, shape113, jM8567getSurface0d7_KjU, 0L, 0.0f, C1364Dp.m8149constructorimpl(f), borderStrokeM919BorderStrokecXLIe8U, ComposableLambdaKt.rememberComposableLambda(-1328309935, true, new Function2() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda30
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return EditorScreensKt.PaperPreview$lambda$131(draft, list113, z11, f114, height, z12, parameters, paint11115, num4, paint11116, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), composer2, ((i12 >> 3) & 14) | 12582912, 24);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    z8 = z11;
                    z9 = z12;
                    num3 = num4;
                    modifier3 = modifier117;
                    z10 = z13;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda31
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return EditorScreensKt.PaperPreview$lambda$132(draft, modifier3, num3, z8, z9, z10, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= ProfileVerifier.CompilationStatus.f218xf2722a21;
            z6 = z3;
            i12 = i3;
            if ((74899 & i12) != 74898) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (composerStartRestartGroup.shouldExecute(z7, i12 & 1)) {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                modifier3 = modifier2;
                num3 = num2;
                z8 = z4;
                z9 = z5;
                z10 = z6;
            } else {
                if (i13 != 0) {
                    modifier4 = Modifier.INSTANCE;
                } else {
                    modifier4 = modifier2;
                }
                if (i4 != 0) {
                    num4 = null;
                } else {
                    num4 = num2;
                }
                if (i6 != 0) {
                    z11 = false;
                } else {
                    z11 = z4;
                }
                if (i8 != 0) {
                    z12 = false;
                } else {
                    z12 = z5;
                }
                if (i10 != 0) {
                    z13 = true;
                } else {
                    z13 = z6;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(162829068, i12, -1, "com.example.xie.workbench.PaperPreview (EditorScreens.kt:389)");
                }
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1859918613, "CC(remember):EditorScreens.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Paint(1);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                final Paint paint11117 = (Paint) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1859920629, "CC(remember):EditorScreens.kt#9igjgp");
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Paint(1);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                final Paint paint11118 = (Paint) objRememberedValue2;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                parameters = draft.getParameters();
                if (parameters.getRotation() != 90) {
                }
                if (z14) {
                    width = parameters.getHeight();
                } else {
                    width = parameters.getWidth();
                }
                if (z14) {
                    height = parameters.getWidth();
                } else {
                    height = parameters.getHeight();
                }
                String text114 = draft.getText();
                PageParameters parameters115 = draft.getParameters();
                int page115 = draft.getPage();
                WritingEffects writingEffects114 = draft.getWritingEffects();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1859928906, "CC(remember):EditorScreens.kt#9igjgp");
                zChanged = composerStartRestartGroup.changed(page115) | composerStartRestartGroup.changed(text114) | composerStartRestartGroup.changed(parameters115) | composerStartRestartGroup.changed(writingEffects114);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    List<List<String>> pages11116 = draft.getPages();
                    page = draft.getPage();
                    if (page >= 0) {
                        listEmptyList = CollectionsKt.emptyList();
                    } else {
                        listEmptyList = CollectionsKt.emptyList();
                    }
                    objRememberedValue3 = listEmptyList;
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                } else {
                    List<List<String>> pages11117 = draft.getPages();
                    page = draft.getPage();
                    if (page >= 0) {
                        listEmptyList = CollectionsKt.emptyList();
                    } else {
                        listEmptyList = CollectionsKt.emptyList();
                    }
                    objRememberedValue3 = listEmptyList;
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                final List list114 = (List) objRememberedValue3;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (z13) {
                    rectangleShape = RoundedCornerShapeKt.m1755RoundedCornerShape0680j_4(C1364Dp.m8149constructorimpl(10.0f));
                } else {
                    rectangleShape = RectangleShapeKt.getRectangleShape();
                }
                Shape shape114 = rectangleShape;
                if (draft.getMode() == CreationMode.FONDANT) {
                    jM8567getSurface0d7_KjU = CloudColors.INSTANCE.m8553getFondant0d7_KjU();
                } else {
                    cloudColors = CloudColors.INSTANCE;
                    if (z11) {
                        jM8567getSurface0d7_KjU = cloudColors.m8549getBackground0d7_KjU();
                    } else {
                        jM8567getSurface0d7_KjU = cloudColors.m8567getSurface0d7_KjU();
                    }
                }
                if (z13) {
                    borderStrokeM919BorderStrokecXLIe8U = BorderStrokeKt.m919BorderStrokecXLIe8U(C1364Dp.m8149constructorimpl(1.0f), CloudColors.INSTANCE.m8558getLine0d7_KjU());
                } else {
                    borderStrokeM919BorderStrokecXLIe8U = null;
                }
                if (z13) {
                    f = 2.0f;
                } else {
                    f = 0.0f;
                }
                final float f115 = width;
                composer2 = composerStartRestartGroup;
                Modifier modifier118 = modifier4;
                SurfaceKt.m3198SurfaceT9BRK9s(modifier118, shape114, jM8567getSurface0d7_KjU, 0L, 0.0f, C1364Dp.m8149constructorimpl(f), borderStrokeM919BorderStrokecXLIe8U, ComposableLambdaKt.rememberComposableLambda(-1328309935, true, new Function2() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda30
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return EditorScreensKt.PaperPreview$lambda$131(draft, list114, z11, f115, height, z12, parameters, paint11117, num4, paint11118, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), composer2, ((i12 >> 3) & 14) | 12582912, 24);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z8 = z11;
                z9 = z12;
                num3 = num4;
                modifier3 = modifier118;
                z10 = z13;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda31
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return EditorScreensKt.PaperPreview$lambda$132(draft, modifier3, num3, z8, z9, z10, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= KyberEngine.KyberPolyBytes;
        num2 = num;
        i6 = i2 & 8;
        if (i6 != 0) {
            if ((i & 3072) == 0) {
                z4 = z;
                if (composerStartRestartGroup.changed(z4)) {
                    i7 = 2048;
                } else {
                    i7 = 1024;
                }
                i3 |= i7;
            }
            i8 = i2 & 16;
            if (i8 != 0) {
                if ((i & 24576) == 0) {
                    z5 = z2;
                    if (composerStartRestartGroup.changed(z5)) {
                        i9 = 16384;
                    } else {
                        i9 = 8192;
                    }
                    i3 |= i9;
                }
                i10 = i2 & 32;
                if (i10 != 0) {
                    if ((196608 & i) == 0) {
                        z6 = z3;
                        if (composerStartRestartGroup.changed(z6)) {
                            i11 = 131072;
                        } else {
                            i11 = 65536;
                        }
                        i3 |= i11;
                    }
                    i12 = i3;
                    if ((74899 & i12) != 74898) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (composerStartRestartGroup.shouldExecute(z7, i12 & 1)) {
                        composer2 = composerStartRestartGroup;
                        composer2.skipToGroupEnd();
                        modifier3 = modifier2;
                        num3 = num2;
                        z8 = z4;
                        z9 = z5;
                        z10 = z6;
                    } else {
                        if (i13 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (i4 != 0) {
                            num4 = null;
                        } else {
                            num4 = num2;
                        }
                        if (i6 != 0) {
                            z11 = false;
                        } else {
                            z11 = z4;
                        }
                        if (i8 != 0) {
                            z12 = false;
                        } else {
                            z12 = z5;
                        }
                        if (i10 != 0) {
                            z13 = true;
                        } else {
                            z13 = z6;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(162829068, i12, -1, "com.example.xie.workbench.PaperPreview (EditorScreens.kt:389)");
                        }
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1859918613, "CC(remember):EditorScreens.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = new Paint(1);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        final Paint paint11119 = (Paint) objRememberedValue;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1859920629, "CC(remember):EditorScreens.kt#9igjgp");
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue2 = new Paint(1);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        final Paint paint111110 = (Paint) objRememberedValue2;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        parameters = draft.getParameters();
                        if (parameters.getRotation() != 90) {
                        }
                        if (z14) {
                            width = parameters.getHeight();
                        } else {
                            width = parameters.getWidth();
                        }
                        if (z14) {
                            height = parameters.getWidth();
                        } else {
                            height = parameters.getHeight();
                        }
                        String text115 = draft.getText();
                        PageParameters parameters116 = draft.getParameters();
                        int page116 = draft.getPage();
                        WritingEffects writingEffects115 = draft.getWritingEffects();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1859928906, "CC(remember):EditorScreens.kt#9igjgp");
                        zChanged = composerStartRestartGroup.changed(page116) | composerStartRestartGroup.changed(text115) | composerStartRestartGroup.changed(parameters116) | composerStartRestartGroup.changed(writingEffects115);
                        objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            List<List<String>> pages11118 = draft.getPages();
                            page = draft.getPage();
                            if (page >= 0) {
                                listEmptyList = CollectionsKt.emptyList();
                            } else {
                                listEmptyList = CollectionsKt.emptyList();
                            }
                            objRememberedValue3 = listEmptyList;
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        } else {
                            List<List<String>> pages11119 = draft.getPages();
                            page = draft.getPage();
                            if (page >= 0) {
                                listEmptyList = CollectionsKt.emptyList();
                            } else {
                                listEmptyList = CollectionsKt.emptyList();
                            }
                            objRememberedValue3 = listEmptyList;
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        }
                        final List list115 = (List) objRememberedValue3;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        if (z13) {
                            rectangleShape = RoundedCornerShapeKt.m1755RoundedCornerShape0680j_4(C1364Dp.m8149constructorimpl(10.0f));
                        } else {
                            rectangleShape = RectangleShapeKt.getRectangleShape();
                        }
                        Shape shape115 = rectangleShape;
                        if (draft.getMode() == CreationMode.FONDANT) {
                            jM8567getSurface0d7_KjU = CloudColors.INSTANCE.m8553getFondant0d7_KjU();
                        } else {
                            cloudColors = CloudColors.INSTANCE;
                            if (z11) {
                                jM8567getSurface0d7_KjU = cloudColors.m8549getBackground0d7_KjU();
                            } else {
                                jM8567getSurface0d7_KjU = cloudColors.m8567getSurface0d7_KjU();
                            }
                        }
                        if (z13) {
                            borderStrokeM919BorderStrokecXLIe8U = BorderStrokeKt.m919BorderStrokecXLIe8U(C1364Dp.m8149constructorimpl(1.0f), CloudColors.INSTANCE.m8558getLine0d7_KjU());
                        } else {
                            borderStrokeM919BorderStrokecXLIe8U = null;
                        }
                        if (z13) {
                            f = 2.0f;
                        } else {
                            f = 0.0f;
                        }
                        final float f116 = width;
                        composer2 = composerStartRestartGroup;
                        Modifier modifier119 = modifier4;
                        SurfaceKt.m3198SurfaceT9BRK9s(modifier119, shape115, jM8567getSurface0d7_KjU, 0L, 0.0f, C1364Dp.m8149constructorimpl(f), borderStrokeM919BorderStrokecXLIe8U, ComposableLambdaKt.rememberComposableLambda(-1328309935, true, new Function2() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda30
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return EditorScreensKt.PaperPreview$lambda$131(draft, list115, z11, f116, height, z12, parameters, paint11119, num4, paint111110, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composerStartRestartGroup, 54), composer2, ((i12 >> 3) & 14) | 12582912, 24);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        z8 = z11;
                        z9 = z12;
                        num3 = num4;
                        modifier3 = modifier119;
                        z10 = z13;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda31
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return EditorScreensKt.PaperPreview$lambda$132(draft, modifier3, num3, z8, z9, z10, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= ProfileVerifier.CompilationStatus.f218xf2722a21;
                z6 = z3;
                i12 = i3;
                if ((74899 & i12) != 74898) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (composerStartRestartGroup.shouldExecute(z7, i12 & 1)) {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    modifier3 = modifier2;
                    num3 = num2;
                    z8 = z4;
                    z9 = z5;
                    z10 = z6;
                } else {
                    if (i13 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i4 != 0) {
                        num4 = null;
                    } else {
                        num4 = num2;
                    }
                    if (i6 != 0) {
                        z11 = false;
                    } else {
                        z11 = z4;
                    }
                    if (i8 != 0) {
                        z12 = false;
                    } else {
                        z12 = z5;
                    }
                    if (i10 != 0) {
                        z13 = true;
                    } else {
                        z13 = z6;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(162829068, i12, -1, "com.example.xie.workbench.PaperPreview (EditorScreens.kt:389)");
                    }
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1859918613, "CC(remember):EditorScreens.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Paint(1);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    final Paint paint111111 = (Paint) objRememberedValue;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1859920629, "CC(remember):EditorScreens.kt#9igjgp");
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new Paint(1);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    final Paint paint111112 = (Paint) objRememberedValue2;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    parameters = draft.getParameters();
                    if (parameters.getRotation() != 90) {
                    }
                    if (z14) {
                        width = parameters.getHeight();
                    } else {
                        width = parameters.getWidth();
                    }
                    if (z14) {
                        height = parameters.getWidth();
                    } else {
                        height = parameters.getHeight();
                    }
                    String text116 = draft.getText();
                    PageParameters parameters117 = draft.getParameters();
                    int page117 = draft.getPage();
                    WritingEffects writingEffects116 = draft.getWritingEffects();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1859928906, "CC(remember):EditorScreens.kt#9igjgp");
                    zChanged = composerStartRestartGroup.changed(page117) | composerStartRestartGroup.changed(text116) | composerStartRestartGroup.changed(parameters117) | composerStartRestartGroup.changed(writingEffects116);
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        List<List<String>> pages111110 = draft.getPages();
                        page = draft.getPage();
                        if (page >= 0) {
                            listEmptyList = CollectionsKt.emptyList();
                        } else {
                            listEmptyList = CollectionsKt.emptyList();
                        }
                        objRememberedValue3 = listEmptyList;
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    } else {
                        List<List<String>> pages111111 = draft.getPages();
                        page = draft.getPage();
                        if (page >= 0) {
                            listEmptyList = CollectionsKt.emptyList();
                        } else {
                            listEmptyList = CollectionsKt.emptyList();
                        }
                        objRememberedValue3 = listEmptyList;
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    final List list116 = (List) objRememberedValue3;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    if (z13) {
                        rectangleShape = RoundedCornerShapeKt.m1755RoundedCornerShape0680j_4(C1364Dp.m8149constructorimpl(10.0f));
                    } else {
                        rectangleShape = RectangleShapeKt.getRectangleShape();
                    }
                    Shape shape116 = rectangleShape;
                    if (draft.getMode() == CreationMode.FONDANT) {
                        jM8567getSurface0d7_KjU = CloudColors.INSTANCE.m8553getFondant0d7_KjU();
                    } else {
                        cloudColors = CloudColors.INSTANCE;
                        if (z11) {
                            jM8567getSurface0d7_KjU = cloudColors.m8549getBackground0d7_KjU();
                        } else {
                            jM8567getSurface0d7_KjU = cloudColors.m8567getSurface0d7_KjU();
                        }
                    }
                    if (z13) {
                        borderStrokeM919BorderStrokecXLIe8U = BorderStrokeKt.m919BorderStrokecXLIe8U(C1364Dp.m8149constructorimpl(1.0f), CloudColors.INSTANCE.m8558getLine0d7_KjU());
                    } else {
                        borderStrokeM919BorderStrokecXLIe8U = null;
                    }
                    if (z13) {
                        f = 2.0f;
                    } else {
                        f = 0.0f;
                    }
                    final float f117 = width;
                    composer2 = composerStartRestartGroup;
                    Modifier modifier1110 = modifier4;
                    SurfaceKt.m3198SurfaceT9BRK9s(modifier1110, shape116, jM8567getSurface0d7_KjU, 0L, 0.0f, C1364Dp.m8149constructorimpl(f), borderStrokeM919BorderStrokecXLIe8U, ComposableLambdaKt.rememberComposableLambda(-1328309935, true, new Function2() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda30
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return EditorScreensKt.PaperPreview$lambda$131(draft, list116, z11, f117, height, z12, parameters, paint111111, num4, paint111112, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), composer2, ((i12 >> 3) & 14) | 12582912, 24);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    z8 = z11;
                    z9 = z12;
                    num3 = num4;
                    modifier3 = modifier1110;
                    z10 = z13;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda31
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return EditorScreensKt.PaperPreview$lambda$132(draft, modifier3, num3, z8, z9, z10, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 24576;
            z5 = z2;
            i10 = i2 & 32;
            if (i10 != 0) {
                if ((196608 & i) == 0) {
                    z6 = z3;
                    if (composerStartRestartGroup.changed(z6)) {
                        i11 = 131072;
                    } else {
                        i11 = 65536;
                    }
                    i3 |= i11;
                }
                i12 = i3;
                if ((74899 & i12) != 74898) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (composerStartRestartGroup.shouldExecute(z7, i12 & 1)) {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    modifier3 = modifier2;
                    num3 = num2;
                    z8 = z4;
                    z9 = z5;
                    z10 = z6;
                } else {
                    if (i13 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i4 != 0) {
                        num4 = null;
                    } else {
                        num4 = num2;
                    }
                    if (i6 != 0) {
                        z11 = false;
                    } else {
                        z11 = z4;
                    }
                    if (i8 != 0) {
                        z12 = false;
                    } else {
                        z12 = z5;
                    }
                    if (i10 != 0) {
                        z13 = true;
                    } else {
                        z13 = z6;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(162829068, i12, -1, "com.example.xie.workbench.PaperPreview (EditorScreens.kt:389)");
                    }
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1859918613, "CC(remember):EditorScreens.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Paint(1);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    final Paint paint111113 = (Paint) objRememberedValue;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1859920629, "CC(remember):EditorScreens.kt#9igjgp");
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new Paint(1);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    final Paint paint111114 = (Paint) objRememberedValue2;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    parameters = draft.getParameters();
                    if (parameters.getRotation() != 90) {
                    }
                    if (z14) {
                        width = parameters.getHeight();
                    } else {
                        width = parameters.getWidth();
                    }
                    if (z14) {
                        height = parameters.getWidth();
                    } else {
                        height = parameters.getHeight();
                    }
                    String text117 = draft.getText();
                    PageParameters parameters118 = draft.getParameters();
                    int page118 = draft.getPage();
                    WritingEffects writingEffects117 = draft.getWritingEffects();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1859928906, "CC(remember):EditorScreens.kt#9igjgp");
                    zChanged = composerStartRestartGroup.changed(page118) | composerStartRestartGroup.changed(text117) | composerStartRestartGroup.changed(parameters118) | composerStartRestartGroup.changed(writingEffects117);
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        List<List<String>> pages111112 = draft.getPages();
                        page = draft.getPage();
                        if (page >= 0) {
                            listEmptyList = CollectionsKt.emptyList();
                        } else {
                            listEmptyList = CollectionsKt.emptyList();
                        }
                        objRememberedValue3 = listEmptyList;
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    } else {
                        List<List<String>> pages111113 = draft.getPages();
                        page = draft.getPage();
                        if (page >= 0) {
                            listEmptyList = CollectionsKt.emptyList();
                        } else {
                            listEmptyList = CollectionsKt.emptyList();
                        }
                        objRememberedValue3 = listEmptyList;
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    final List list117 = (List) objRememberedValue3;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    if (z13) {
                        rectangleShape = RoundedCornerShapeKt.m1755RoundedCornerShape0680j_4(C1364Dp.m8149constructorimpl(10.0f));
                    } else {
                        rectangleShape = RectangleShapeKt.getRectangleShape();
                    }
                    Shape shape117 = rectangleShape;
                    if (draft.getMode() == CreationMode.FONDANT) {
                        jM8567getSurface0d7_KjU = CloudColors.INSTANCE.m8553getFondant0d7_KjU();
                    } else {
                        cloudColors = CloudColors.INSTANCE;
                        if (z11) {
                            jM8567getSurface0d7_KjU = cloudColors.m8549getBackground0d7_KjU();
                        } else {
                            jM8567getSurface0d7_KjU = cloudColors.m8567getSurface0d7_KjU();
                        }
                    }
                    if (z13) {
                        borderStrokeM919BorderStrokecXLIe8U = BorderStrokeKt.m919BorderStrokecXLIe8U(C1364Dp.m8149constructorimpl(1.0f), CloudColors.INSTANCE.m8558getLine0d7_KjU());
                    } else {
                        borderStrokeM919BorderStrokecXLIe8U = null;
                    }
                    if (z13) {
                        f = 2.0f;
                    } else {
                        f = 0.0f;
                    }
                    final float f118 = width;
                    composer2 = composerStartRestartGroup;
                    Modifier modifier1111 = modifier4;
                    SurfaceKt.m3198SurfaceT9BRK9s(modifier1111, shape117, jM8567getSurface0d7_KjU, 0L, 0.0f, C1364Dp.m8149constructorimpl(f), borderStrokeM919BorderStrokecXLIe8U, ComposableLambdaKt.rememberComposableLambda(-1328309935, true, new Function2() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda30
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return EditorScreensKt.PaperPreview$lambda$131(draft, list117, z11, f118, height, z12, parameters, paint111113, num4, paint111114, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), composer2, ((i12 >> 3) & 14) | 12582912, 24);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    z8 = z11;
                    z9 = z12;
                    num3 = num4;
                    modifier3 = modifier1111;
                    z10 = z13;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda31
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return EditorScreensKt.PaperPreview$lambda$132(draft, modifier3, num3, z8, z9, z10, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= ProfileVerifier.CompilationStatus.f218xf2722a21;
            z6 = z3;
            i12 = i3;
            if ((74899 & i12) != 74898) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (composerStartRestartGroup.shouldExecute(z7, i12 & 1)) {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                modifier3 = modifier2;
                num3 = num2;
                z8 = z4;
                z9 = z5;
                z10 = z6;
            } else {
                if (i13 != 0) {
                    modifier4 = Modifier.INSTANCE;
                } else {
                    modifier4 = modifier2;
                }
                if (i4 != 0) {
                    num4 = null;
                } else {
                    num4 = num2;
                }
                if (i6 != 0) {
                    z11 = false;
                } else {
                    z11 = z4;
                }
                if (i8 != 0) {
                    z12 = false;
                } else {
                    z12 = z5;
                }
                if (i10 != 0) {
                    z13 = true;
                } else {
                    z13 = z6;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(162829068, i12, -1, "com.example.xie.workbench.PaperPreview (EditorScreens.kt:389)");
                }
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1859918613, "CC(remember):EditorScreens.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Paint(1);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                final Paint paint111115 = (Paint) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1859920629, "CC(remember):EditorScreens.kt#9igjgp");
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Paint(1);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                final Paint paint111116 = (Paint) objRememberedValue2;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                parameters = draft.getParameters();
                if (parameters.getRotation() != 90) {
                }
                if (z14) {
                    width = parameters.getHeight();
                } else {
                    width = parameters.getWidth();
                }
                if (z14) {
                    height = parameters.getWidth();
                } else {
                    height = parameters.getHeight();
                }
                String text118 = draft.getText();
                PageParameters parameters119 = draft.getParameters();
                int page119 = draft.getPage();
                WritingEffects writingEffects118 = draft.getWritingEffects();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1859928906, "CC(remember):EditorScreens.kt#9igjgp");
                zChanged = composerStartRestartGroup.changed(page119) | composerStartRestartGroup.changed(text118) | composerStartRestartGroup.changed(parameters119) | composerStartRestartGroup.changed(writingEffects118);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    List<List<String>> pages111114 = draft.getPages();
                    page = draft.getPage();
                    if (page >= 0) {
                        listEmptyList = CollectionsKt.emptyList();
                    } else {
                        listEmptyList = CollectionsKt.emptyList();
                    }
                    objRememberedValue3 = listEmptyList;
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                } else {
                    List<List<String>> pages111115 = draft.getPages();
                    page = draft.getPage();
                    if (page >= 0) {
                        listEmptyList = CollectionsKt.emptyList();
                    } else {
                        listEmptyList = CollectionsKt.emptyList();
                    }
                    objRememberedValue3 = listEmptyList;
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                final List list118 = (List) objRememberedValue3;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (z13) {
                    rectangleShape = RoundedCornerShapeKt.m1755RoundedCornerShape0680j_4(C1364Dp.m8149constructorimpl(10.0f));
                } else {
                    rectangleShape = RectangleShapeKt.getRectangleShape();
                }
                Shape shape118 = rectangleShape;
                if (draft.getMode() == CreationMode.FONDANT) {
                    jM8567getSurface0d7_KjU = CloudColors.INSTANCE.m8553getFondant0d7_KjU();
                } else {
                    cloudColors = CloudColors.INSTANCE;
                    if (z11) {
                        jM8567getSurface0d7_KjU = cloudColors.m8549getBackground0d7_KjU();
                    } else {
                        jM8567getSurface0d7_KjU = cloudColors.m8567getSurface0d7_KjU();
                    }
                }
                if (z13) {
                    borderStrokeM919BorderStrokecXLIe8U = BorderStrokeKt.m919BorderStrokecXLIe8U(C1364Dp.m8149constructorimpl(1.0f), CloudColors.INSTANCE.m8558getLine0d7_KjU());
                } else {
                    borderStrokeM919BorderStrokecXLIe8U = null;
                }
                if (z13) {
                    f = 2.0f;
                } else {
                    f = 0.0f;
                }
                final float f119 = width;
                composer2 = composerStartRestartGroup;
                Modifier modifier1112 = modifier4;
                SurfaceKt.m3198SurfaceT9BRK9s(modifier1112, shape118, jM8567getSurface0d7_KjU, 0L, 0.0f, C1364Dp.m8149constructorimpl(f), borderStrokeM919BorderStrokecXLIe8U, ComposableLambdaKt.rememberComposableLambda(-1328309935, true, new Function2() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda30
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return EditorScreensKt.PaperPreview$lambda$131(draft, list118, z11, f119, height, z12, parameters, paint111115, num4, paint111116, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), composer2, ((i12 >> 3) & 14) | 12582912, 24);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z8 = z11;
                z9 = z12;
                num3 = num4;
                modifier3 = modifier1112;
                z10 = z13;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda31
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return EditorScreensKt.PaperPreview$lambda$132(draft, modifier3, num3, z8, z9, z10, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        z4 = z;
        i8 = i2 & 16;
        if (i8 != 0) {
            if ((i & 24576) == 0) {
                z5 = z2;
                if (composerStartRestartGroup.changed(z5)) {
                    i9 = 16384;
                } else {
                    i9 = 8192;
                }
                i3 |= i9;
            }
            i10 = i2 & 32;
            if (i10 != 0) {
                if ((196608 & i) == 0) {
                    z6 = z3;
                    if (composerStartRestartGroup.changed(z6)) {
                        i11 = 131072;
                    } else {
                        i11 = 65536;
                    }
                    i3 |= i11;
                }
                i12 = i3;
                if ((74899 & i12) != 74898) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (composerStartRestartGroup.shouldExecute(z7, i12 & 1)) {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    modifier3 = modifier2;
                    num3 = num2;
                    z8 = z4;
                    z9 = z5;
                    z10 = z6;
                } else {
                    if (i13 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i4 != 0) {
                        num4 = null;
                    } else {
                        num4 = num2;
                    }
                    if (i6 != 0) {
                        z11 = false;
                    } else {
                        z11 = z4;
                    }
                    if (i8 != 0) {
                        z12 = false;
                    } else {
                        z12 = z5;
                    }
                    if (i10 != 0) {
                        z13 = true;
                    } else {
                        z13 = z6;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(162829068, i12, -1, "com.example.xie.workbench.PaperPreview (EditorScreens.kt:389)");
                    }
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1859918613, "CC(remember):EditorScreens.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Paint(1);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    final Paint paint111117 = (Paint) objRememberedValue;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1859920629, "CC(remember):EditorScreens.kt#9igjgp");
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new Paint(1);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    final Paint paint111118 = (Paint) objRememberedValue2;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    parameters = draft.getParameters();
                    if (parameters.getRotation() != 90) {
                    }
                    if (z14) {
                        width = parameters.getHeight();
                    } else {
                        width = parameters.getWidth();
                    }
                    if (z14) {
                        height = parameters.getWidth();
                    } else {
                        height = parameters.getHeight();
                    }
                    String text119 = draft.getText();
                    PageParameters parameters1110 = draft.getParameters();
                    int page1110 = draft.getPage();
                    WritingEffects writingEffects119 = draft.getWritingEffects();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1859928906, "CC(remember):EditorScreens.kt#9igjgp");
                    zChanged = composerStartRestartGroup.changed(page1110) | composerStartRestartGroup.changed(text119) | composerStartRestartGroup.changed(parameters1110) | composerStartRestartGroup.changed(writingEffects119);
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        List<List<String>> pages111116 = draft.getPages();
                        page = draft.getPage();
                        if (page >= 0) {
                            listEmptyList = CollectionsKt.emptyList();
                        } else {
                            listEmptyList = CollectionsKt.emptyList();
                        }
                        objRememberedValue3 = listEmptyList;
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    } else {
                        List<List<String>> pages111117 = draft.getPages();
                        page = draft.getPage();
                        if (page >= 0) {
                            listEmptyList = CollectionsKt.emptyList();
                        } else {
                            listEmptyList = CollectionsKt.emptyList();
                        }
                        objRememberedValue3 = listEmptyList;
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    final List list119 = (List) objRememberedValue3;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    if (z13) {
                        rectangleShape = RoundedCornerShapeKt.m1755RoundedCornerShape0680j_4(C1364Dp.m8149constructorimpl(10.0f));
                    } else {
                        rectangleShape = RectangleShapeKt.getRectangleShape();
                    }
                    Shape shape119 = rectangleShape;
                    if (draft.getMode() == CreationMode.FONDANT) {
                        jM8567getSurface0d7_KjU = CloudColors.INSTANCE.m8553getFondant0d7_KjU();
                    } else {
                        cloudColors = CloudColors.INSTANCE;
                        if (z11) {
                            jM8567getSurface0d7_KjU = cloudColors.m8549getBackground0d7_KjU();
                        } else {
                            jM8567getSurface0d7_KjU = cloudColors.m8567getSurface0d7_KjU();
                        }
                    }
                    if (z13) {
                        borderStrokeM919BorderStrokecXLIe8U = BorderStrokeKt.m919BorderStrokecXLIe8U(C1364Dp.m8149constructorimpl(1.0f), CloudColors.INSTANCE.m8558getLine0d7_KjU());
                    } else {
                        borderStrokeM919BorderStrokecXLIe8U = null;
                    }
                    if (z13) {
                        f = 2.0f;
                    } else {
                        f = 0.0f;
                    }
                    final float f1110 = width;
                    composer2 = composerStartRestartGroup;
                    Modifier modifier1113 = modifier4;
                    SurfaceKt.m3198SurfaceT9BRK9s(modifier1113, shape119, jM8567getSurface0d7_KjU, 0L, 0.0f, C1364Dp.m8149constructorimpl(f), borderStrokeM919BorderStrokecXLIe8U, ComposableLambdaKt.rememberComposableLambda(-1328309935, true, new Function2() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda30
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return EditorScreensKt.PaperPreview$lambda$131(draft, list119, z11, f1110, height, z12, parameters, paint111117, num4, paint111118, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), composer2, ((i12 >> 3) & 14) | 12582912, 24);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    z8 = z11;
                    z9 = z12;
                    num3 = num4;
                    modifier3 = modifier1113;
                    z10 = z13;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda31
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return EditorScreensKt.PaperPreview$lambda$132(draft, modifier3, num3, z8, z9, z10, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= ProfileVerifier.CompilationStatus.f218xf2722a21;
            z6 = z3;
            i12 = i3;
            if ((74899 & i12) != 74898) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (composerStartRestartGroup.shouldExecute(z7, i12 & 1)) {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                modifier3 = modifier2;
                num3 = num2;
                z8 = z4;
                z9 = z5;
                z10 = z6;
            } else {
                if (i13 != 0) {
                    modifier4 = Modifier.INSTANCE;
                } else {
                    modifier4 = modifier2;
                }
                if (i4 != 0) {
                    num4 = null;
                } else {
                    num4 = num2;
                }
                if (i6 != 0) {
                    z11 = false;
                } else {
                    z11 = z4;
                }
                if (i8 != 0) {
                    z12 = false;
                } else {
                    z12 = z5;
                }
                if (i10 != 0) {
                    z13 = true;
                } else {
                    z13 = z6;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(162829068, i12, -1, "com.example.xie.workbench.PaperPreview (EditorScreens.kt:389)");
                }
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1859918613, "CC(remember):EditorScreens.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Paint(1);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                final Paint paint111119 = (Paint) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1859920629, "CC(remember):EditorScreens.kt#9igjgp");
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Paint(1);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                final Paint paint1111110 = (Paint) objRememberedValue2;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                parameters = draft.getParameters();
                if (parameters.getRotation() != 90) {
                }
                if (z14) {
                    width = parameters.getHeight();
                } else {
                    width = parameters.getWidth();
                }
                if (z14) {
                    height = parameters.getWidth();
                } else {
                    height = parameters.getHeight();
                }
                String text1110 = draft.getText();
                PageParameters parameters1111 = draft.getParameters();
                int page1111 = draft.getPage();
                WritingEffects writingEffects1110 = draft.getWritingEffects();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1859928906, "CC(remember):EditorScreens.kt#9igjgp");
                zChanged = composerStartRestartGroup.changed(page1111) | composerStartRestartGroup.changed(text1110) | composerStartRestartGroup.changed(parameters1111) | composerStartRestartGroup.changed(writingEffects1110);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    List<List<String>> pages111118 = draft.getPages();
                    page = draft.getPage();
                    if (page >= 0) {
                        listEmptyList = CollectionsKt.emptyList();
                    } else {
                        listEmptyList = CollectionsKt.emptyList();
                    }
                    objRememberedValue3 = listEmptyList;
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                } else {
                    List<List<String>> pages111119 = draft.getPages();
                    page = draft.getPage();
                    if (page >= 0) {
                        listEmptyList = CollectionsKt.emptyList();
                    } else {
                        listEmptyList = CollectionsKt.emptyList();
                    }
                    objRememberedValue3 = listEmptyList;
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                final List list1110 = (List) objRememberedValue3;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (z13) {
                    rectangleShape = RoundedCornerShapeKt.m1755RoundedCornerShape0680j_4(C1364Dp.m8149constructorimpl(10.0f));
                } else {
                    rectangleShape = RectangleShapeKt.getRectangleShape();
                }
                Shape shape1110 = rectangleShape;
                if (draft.getMode() == CreationMode.FONDANT) {
                    jM8567getSurface0d7_KjU = CloudColors.INSTANCE.m8553getFondant0d7_KjU();
                } else {
                    cloudColors = CloudColors.INSTANCE;
                    if (z11) {
                        jM8567getSurface0d7_KjU = cloudColors.m8549getBackground0d7_KjU();
                    } else {
                        jM8567getSurface0d7_KjU = cloudColors.m8567getSurface0d7_KjU();
                    }
                }
                if (z13) {
                    borderStrokeM919BorderStrokecXLIe8U = BorderStrokeKt.m919BorderStrokecXLIe8U(C1364Dp.m8149constructorimpl(1.0f), CloudColors.INSTANCE.m8558getLine0d7_KjU());
                } else {
                    borderStrokeM919BorderStrokecXLIe8U = null;
                }
                if (z13) {
                    f = 2.0f;
                } else {
                    f = 0.0f;
                }
                final float f1111 = width;
                composer2 = composerStartRestartGroup;
                Modifier modifier1114 = modifier4;
                SurfaceKt.m3198SurfaceT9BRK9s(modifier1114, shape1110, jM8567getSurface0d7_KjU, 0L, 0.0f, C1364Dp.m8149constructorimpl(f), borderStrokeM919BorderStrokecXLIe8U, ComposableLambdaKt.rememberComposableLambda(-1328309935, true, new Function2() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda30
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return EditorScreensKt.PaperPreview$lambda$131(draft, list1110, z11, f1111, height, z12, parameters, paint111119, num4, paint1111110, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), composer2, ((i12 >> 3) & 14) | 12582912, 24);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z8 = z11;
                z9 = z12;
                num3 = num4;
                modifier3 = modifier1114;
                z10 = z13;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda31
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return EditorScreensKt.PaperPreview$lambda$132(draft, modifier3, num3, z8, z9, z10, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 24576;
        z5 = z2;
        i10 = i2 & 32;
        if (i10 != 0) {
            if ((196608 & i) == 0) {
                z6 = z3;
                if (composerStartRestartGroup.changed(z6)) {
                    i11 = 131072;
                } else {
                    i11 = 65536;
                }
                i3 |= i11;
            }
            i12 = i3;
            if ((74899 & i12) != 74898) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (composerStartRestartGroup.shouldExecute(z7, i12 & 1)) {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                modifier3 = modifier2;
                num3 = num2;
                z8 = z4;
                z9 = z5;
                z10 = z6;
            } else {
                if (i13 != 0) {
                    modifier4 = Modifier.INSTANCE;
                } else {
                    modifier4 = modifier2;
                }
                if (i4 != 0) {
                    num4 = null;
                } else {
                    num4 = num2;
                }
                if (i6 != 0) {
                    z11 = false;
                } else {
                    z11 = z4;
                }
                if (i8 != 0) {
                    z12 = false;
                } else {
                    z12 = z5;
                }
                if (i10 != 0) {
                    z13 = true;
                } else {
                    z13 = z6;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(162829068, i12, -1, "com.example.xie.workbench.PaperPreview (EditorScreens.kt:389)");
                }
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1859918613, "CC(remember):EditorScreens.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Paint(1);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                final Paint paint1111111 = (Paint) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1859920629, "CC(remember):EditorScreens.kt#9igjgp");
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Paint(1);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                final Paint paint1111112 = (Paint) objRememberedValue2;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                parameters = draft.getParameters();
                if (parameters.getRotation() != 90) {
                }
                if (z14) {
                    width = parameters.getHeight();
                } else {
                    width = parameters.getWidth();
                }
                if (z14) {
                    height = parameters.getWidth();
                } else {
                    height = parameters.getHeight();
                }
                String text1111 = draft.getText();
                PageParameters parameters1112 = draft.getParameters();
                int page1112 = draft.getPage();
                WritingEffects writingEffects1111 = draft.getWritingEffects();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1859928906, "CC(remember):EditorScreens.kt#9igjgp");
                zChanged = composerStartRestartGroup.changed(page1112) | composerStartRestartGroup.changed(text1111) | composerStartRestartGroup.changed(parameters1112) | composerStartRestartGroup.changed(writingEffects1111);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    List<List<String>> pages1111110 = draft.getPages();
                    page = draft.getPage();
                    if (page >= 0) {
                        listEmptyList = CollectionsKt.emptyList();
                    } else {
                        listEmptyList = CollectionsKt.emptyList();
                    }
                    objRememberedValue3 = listEmptyList;
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                } else {
                    List<List<String>> pages1111111 = draft.getPages();
                    page = draft.getPage();
                    if (page >= 0) {
                        listEmptyList = CollectionsKt.emptyList();
                    } else {
                        listEmptyList = CollectionsKt.emptyList();
                    }
                    objRememberedValue3 = listEmptyList;
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                final List list1111 = (List) objRememberedValue3;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (z13) {
                    rectangleShape = RoundedCornerShapeKt.m1755RoundedCornerShape0680j_4(C1364Dp.m8149constructorimpl(10.0f));
                } else {
                    rectangleShape = RectangleShapeKt.getRectangleShape();
                }
                Shape shape1111 = rectangleShape;
                if (draft.getMode() == CreationMode.FONDANT) {
                    jM8567getSurface0d7_KjU = CloudColors.INSTANCE.m8553getFondant0d7_KjU();
                } else {
                    cloudColors = CloudColors.INSTANCE;
                    if (z11) {
                        jM8567getSurface0d7_KjU = cloudColors.m8549getBackground0d7_KjU();
                    } else {
                        jM8567getSurface0d7_KjU = cloudColors.m8567getSurface0d7_KjU();
                    }
                }
                if (z13) {
                    borderStrokeM919BorderStrokecXLIe8U = BorderStrokeKt.m919BorderStrokecXLIe8U(C1364Dp.m8149constructorimpl(1.0f), CloudColors.INSTANCE.m8558getLine0d7_KjU());
                } else {
                    borderStrokeM919BorderStrokecXLIe8U = null;
                }
                if (z13) {
                    f = 2.0f;
                } else {
                    f = 0.0f;
                }
                final float f1112 = width;
                composer2 = composerStartRestartGroup;
                Modifier modifier1115 = modifier4;
                SurfaceKt.m3198SurfaceT9BRK9s(modifier1115, shape1111, jM8567getSurface0d7_KjU, 0L, 0.0f, C1364Dp.m8149constructorimpl(f), borderStrokeM919BorderStrokecXLIe8U, ComposableLambdaKt.rememberComposableLambda(-1328309935, true, new Function2() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda30
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return EditorScreensKt.PaperPreview$lambda$131(draft, list1111, z11, f1112, height, z12, parameters, paint1111111, num4, paint1111112, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), composer2, ((i12 >> 3) & 14) | 12582912, 24);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z8 = z11;
                z9 = z12;
                num3 = num4;
                modifier3 = modifier1115;
                z10 = z13;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda31
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return EditorScreensKt.PaperPreview$lambda$132(draft, modifier3, num3, z8, z9, z10, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= ProfileVerifier.CompilationStatus.f218xf2722a21;
        z6 = z3;
        i12 = i3;
        if ((74899 & i12) != 74898) {
            z7 = true;
        } else {
            z7 = false;
        }
        if (composerStartRestartGroup.shouldExecute(z7, i12 & 1)) {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
            modifier3 = modifier2;
            num3 = num2;
            z8 = z4;
            z9 = z5;
            z10 = z6;
        } else {
            if (i13 != 0) {
                modifier4 = Modifier.INSTANCE;
            } else {
                modifier4 = modifier2;
            }
            if (i4 != 0) {
                num4 = null;
            } else {
                num4 = num2;
            }
            if (i6 != 0) {
                z11 = false;
            } else {
                z11 = z4;
            }
            if (i8 != 0) {
                z12 = false;
            } else {
                z12 = z5;
            }
            if (i10 != 0) {
                z13 = true;
            } else {
                z13 = z6;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(162829068, i12, -1, "com.example.xie.workbench.PaperPreview (EditorScreens.kt:389)");
            }
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1859918613, "CC(remember):EditorScreens.kt#9igjgp");
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Paint(1);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final Paint paint1111113 = (Paint) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1859920629, "CC(remember):EditorScreens.kt#9igjgp");
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Paint(1);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            final Paint paint1111114 = (Paint) objRememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            parameters = draft.getParameters();
            if (parameters.getRotation() != 90) {
            }
            if (z14) {
                width = parameters.getHeight();
            } else {
                width = parameters.getWidth();
            }
            if (z14) {
                height = parameters.getWidth();
            } else {
                height = parameters.getHeight();
            }
            String text1112 = draft.getText();
            PageParameters parameters1113 = draft.getParameters();
            int page1113 = draft.getPage();
            WritingEffects writingEffects1112 = draft.getWritingEffects();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1859928906, "CC(remember):EditorScreens.kt#9igjgp");
            zChanged = composerStartRestartGroup.changed(page1113) | composerStartRestartGroup.changed(text1112) | composerStartRestartGroup.changed(parameters1113) | composerStartRestartGroup.changed(writingEffects1112);
            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (!zChanged) {
                List<List<String>> pages1111112 = draft.getPages();
                page = draft.getPage();
                if (page >= 0) {
                    listEmptyList = CollectionsKt.emptyList();
                } else {
                    listEmptyList = CollectionsKt.emptyList();
                }
                objRememberedValue3 = listEmptyList;
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            } else {
                List<List<String>> pages1111113 = draft.getPages();
                page = draft.getPage();
                if (page >= 0) {
                    listEmptyList = CollectionsKt.emptyList();
                } else {
                    listEmptyList = CollectionsKt.emptyList();
                }
                objRememberedValue3 = listEmptyList;
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            final List list1112 = (List) objRememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (z13) {
                rectangleShape = RoundedCornerShapeKt.m1755RoundedCornerShape0680j_4(C1364Dp.m8149constructorimpl(10.0f));
            } else {
                rectangleShape = RectangleShapeKt.getRectangleShape();
            }
            Shape shape1112 = rectangleShape;
            if (draft.getMode() == CreationMode.FONDANT) {
                jM8567getSurface0d7_KjU = CloudColors.INSTANCE.m8553getFondant0d7_KjU();
            } else {
                cloudColors = CloudColors.INSTANCE;
                if (z11) {
                    jM8567getSurface0d7_KjU = cloudColors.m8549getBackground0d7_KjU();
                } else {
                    jM8567getSurface0d7_KjU = cloudColors.m8567getSurface0d7_KjU();
                }
            }
            if (z13) {
                borderStrokeM919BorderStrokecXLIe8U = BorderStrokeKt.m919BorderStrokecXLIe8U(C1364Dp.m8149constructorimpl(1.0f), CloudColors.INSTANCE.m8558getLine0d7_KjU());
            } else {
                borderStrokeM919BorderStrokecXLIe8U = null;
            }
            if (z13) {
                f = 2.0f;
            } else {
                f = 0.0f;
            }
            final float f1113 = width;
            composer2 = composerStartRestartGroup;
            Modifier modifier1116 = modifier4;
            SurfaceKt.m3198SurfaceT9BRK9s(modifier1116, shape1112, jM8567getSurface0d7_KjU, 0L, 0.0f, C1364Dp.m8149constructorimpl(f), borderStrokeM919BorderStrokecXLIe8U, ComposableLambdaKt.rememberComposableLambda(-1328309935, true, new Function2() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda30
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return EditorScreensKt.PaperPreview$lambda$131(draft, list1112, z11, f1113, height, z12, parameters, paint1111113, num4, paint1111114, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), composer2, ((i12 >> 3) & 14) | 12582912, 24);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            z8 = z11;
            z9 = z12;
            num3 = num4;
            modifier3 = modifier1116;
            z10 = z13;
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda31
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return EditorScreensKt.PaperPreview$lambda$132(draft, modifier3, num3, z8, z9, z10, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit PaperPreview$lambda$131(final EditorDraft editorDraft, final List list, final boolean z, final float f, final float f2, final boolean z2, final PageParameters pageParameters, final Paint paint, final Integer num, final Paint paint2, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C400@26739L278,403@27019L6071,400@26667L6423:EditorScreens.kt#o00eoc");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1328309935, i, -1, "com.example.xie.workbench.PaperPreview.<anonymous> (EditorScreens.kt:400)");
            }
            Modifier modifierTestTag = TestTagKt.testTag(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), "paper_preview_canvas");
            ComposerKt.sourceInformationMarkerStart(composer, -900557721, "CC(remember):EditorScreens.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(editorDraft) | composer.changedInstance(list) | composer.changed(z) | composer.changed(f) | composer.changed(f2);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                Function1 function1 = new Function1() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda35
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return EditorScreensKt.PaperPreview$lambda$131$lambda$122$lambda$121(editorDraft, list, z, f, f2, (SemanticsPropertyReceiver) obj);
                    }
                };
                composer.updateRememberedValue(function1);
                objRememberedValue = function1;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            Modifier modifierSemantics$default = SemanticsModifierKt.semantics$default(modifierTestTag, false, (Function1) objRememberedValue, 1, null);
            ComposerKt.sourceInformationMarkerStart(composer, -900542968, "CC(remember):EditorScreens.kt#9igjgp");
            boolean zChanged = composer.changed(f) | composer.changed(f2) | composer.changed(z) | composer.changed(z2) | composer.changed(pageParameters) | composer.changedInstance(paint) | composer.changedInstance(editorDraft) | composer.changedInstance(list) | composer.changed(num) | composer.changedInstance(paint2);
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                Function1 function2 = new Function1() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda36
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return EditorScreensKt.PaperPreview$lambda$131$lambda$130$lambda$129(f, f2, z, z2, pageParameters, paint, editorDraft, list, num, paint2, (DrawScope) obj);
                    }
                };
                composer.updateRememberedValue(function2);
                objRememberedValue2 = function2;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            CanvasKt.Canvas(modifierSemantics$default, (Function1) objRememberedValue2, composer, 0);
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
        float fCoerceAtLeast;
        Paint paint3 = paint;
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        Canvas nativeCanvas = AndroidCanvas_androidKt.getNativeCanvas(Canvas.getDrawContext().getCanvas());
        PreviewPaperLayout previewPaperLayout = PreviewRulersKt.previewPaperLayout(Float.intBitsToFloat((int) (Canvas.mo5940getSizeNHjbRc() >> 32)), Float.intBitsToFloat((int) (Canvas.mo5940getSizeNHjbRc() & BodyPartID.bodyIdMax)), f, f2, Canvas.getDensity(), Canvas.getFontScale(), z, z2);
        float scale = previewPaperLayout.getScale();
        float width = pageParameters.getWidth() * scale;
        float height = pageParameters.getHeight() * scale;
        nativeCanvas.save();
        float f7 = 2.0f;
        nativeCanvas.translate(previewPaperLayout.getLeft() + (previewPaperLayout.getWidth() / 2.0f), previewPaperLayout.getTop() + (previewPaperLayout.getHeight() / 2.0f));
        nativeCanvas.rotate(pageParameters.getRotation());
        nativeCanvas.translate((-width) / 2.0f, (-height) / 2.0f);
        float f8 = 0.0f;
        nativeCanvas.clipRect(0.0f, 0.0f, width, height);
        paint3.setStyle(Paint.Style.FILL);
        paint3.setPathEffect(null);
        paint3.setColor(ColorKt.m5420toArgb8_81llA(editorDraft.getMode() == CreationMode.FONDANT ? CloudColors.INSTANCE.m8553getFondant0d7_KjU() : CloudColors.INSTANCE.m8567getSurface0d7_KjU()));
        nativeCanvas.drawRect(0.0f, 0.0f, width, height, paint3);
        float f9 = width * 0.075f;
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
                float fCoerceAtLeast2 = (height - (f9 * 2.0f)) / RangesKt.coerceAtLeast(pageParameters.getRows(), 1);
                paint3.setStrokeWidth(PreviewLineStyle.INSTANCE.gridWidthPx(Canvas.getDensity(), scale));
                paint3.setColor(ColorKt.m5420toArgb8_81llA(CloudColors.INSTANCE.m8563getPaperLine0d7_KjU()));
                int rows = pageParameters.getRows();
                int i4 = 0;
                while (i4 < rows) {
                    int i5 = i4 + 1;
                    float f10 = (i5 * fCoerceAtLeast2) + f9;
                    int i6 = rows;
                    float f11 = f8;
                    nativeCanvas.drawLine(0.0f, f10, width, f10, paint3);
                    if (pageParameters.getDoubleLine() > f11) {
                        float f12 = fCoerceAtLeast2 / 3.0f;
                        paint3 = paint;
                        nativeCanvas.drawLine(0.0f, Math.min(pageParameters.getDoubleLine() * scale, f12) + f10, width, Math.min(pageParameters.getDoubleLine() * scale, f12) + f10, paint3);
                    } else {
                        paint3 = paint;
                    }
                    f8 = f11;
                    i3 = 1;
                    rows = i6;
                    i4 = i5;
                    width = width;
                }
                int i7 = i3;
                f3 = width;
                f5 = 100.0f;
                paint3.setColor(ColorKt.m5420toArgb8_81llA(CloudColors.INSTANCE.m8564getPaperMargin0d7_KjU()));
                float f13 = 0.72f * f9;
                nativeCanvas.drawLine(f13, 0.0f, f13, height, paint3);
                paint3.setTextSize(Math.min(0.46f * fCoerceAtLeast2, f3 * 0.052f) * RangesKt.coerceIn(pageParameters.getFontScale() / 100.0f, 0.5f, 2.0f));
                paint3.setColor(ColorKt.m5420toArgb8_81llA(CloudColors.INSTANCE.m8557getInk0d7_KjU()));
                paint3.setStyle(Paint.Style.FILL);
                float f14 = 0.22f;
                if (!Intrinsics.areEqual(pageParameters.getDirection(), "横向")) {
                    List<String> listCharacters = PreviewPagination.INSTANCE.characters(CollectionsKt.joinToString$default(list, "", null, null, 0, null, null, 62, null));
                    int iCoerceAtLeast = RangesKt.coerceAtLeast(pageParameters.getRows(), i7);
                    float textSize2 = paint3.getTextSize() * 1.6f;
                    for (Object obj : listCharacters) {
                        int i8 = i2 + 1;
                        if (i2 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        int i9 = i2 / iCoerceAtLeast;
                        float f15 = f14;
                        float f16 = f7;
                        nativeCanvas.drawText((String) obj, Intrinsics.areEqual(pageParameters.getDirection(), "竖向右向左") ? (f3 - f9) - ((i9 + 1) * textSize2) : (i9 * textSize2) + f9, ((((i2 % iCoerceAtLeast) + 1) * fCoerceAtLeast2) + f9) - (fCoerceAtLeast2 * f15), paint3);
                        f14 = f15;
                        i2 = i8;
                        f7 = f16;
                    }
                } else {
                    for (Object obj2 : list) {
                        int i10 = i2 + 1;
                        if (i2 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        String str = (String) obj2;
                        if (i2 != 0) {
                            fCoerceAtLeast = f9;
                        } else if (Intrinsics.areEqual(pageParameters.getFirstLine(), "首行右对齐")) {
                            fCoerceAtLeast = RangesKt.coerceAtLeast((f3 - f9) - paint3.measureText(str), f9);
                        } else if (Intrinsics.areEqual(pageParameters.getFirstLine(), "首行居中")) {
                            fCoerceAtLeast = RangesKt.coerceAtLeast((f3 - paint3.measureText(str)) / 2.0f, f9);
                        } else {
                            if (Intrinsics.areEqual(pageParameters.getFirstLine(), "首行缩进")) {
                                textSize = paint3.getTextSize();
                                indent = RangesKt.coerceAtLeast(pageParameters.getIndent(), 2);
                            } else {
                                textSize = paint3.getTextSize();
                                indent = pageParameters.getIndent();
                            }
                            fCoerceAtLeast = (textSize * indent) + f9;
                        }
                        nativeCanvas.drawText(str, fCoerceAtLeast, ((i10 * fCoerceAtLeast2) + f9) - (fCoerceAtLeast2 * 0.22f), paint3);
                        i2 = i10;
                    }
                }
                f4 = f7;
            } else {
                if (i != 4 && i != 5) {
                    throw new NoWhenBranchMatchedException();
                }
                f3 = width;
                f4 = 2.0f;
                f6 = f9;
                f5 = 100.0f;
            }
            f6 = f9;
        } else {
            f3 = width;
            f4 = 2.0f;
            f5 = 100.0f;
            float f17 = f9 * 2.0f;
            float fCoerceAtLeast3 = (f3 - f17) / RangesKt.coerceAtLeast(pageParameters.getColumns(), 1);
            float fCoerceAtLeast4 = (height - f17) / RangesKt.coerceAtLeast(pageParameters.getRows(), 1);
            paint3.setStrokeWidth(PreviewLineStyle.INSTANCE.gridWidthPx(Canvas.getDensity(), scale));
            paint3.setStyle(Paint.Style.STROKE);
            paint3.setColor(ColorKt.m5420toArgb8_81llA(CloudColors.INSTANCE.m8563getPaperLine0d7_KjU()));
            int columns = pageParameters.getColumns() + 1;
            for (int i11 = 0; i11 < columns; i11++) {
                float f18 = (i11 * fCoerceAtLeast3) + f9;
                float f19 = f9;
                nativeCanvas.drawLine(f18, f19, f18, height - f9, paint3);
                paint3 = paint;
                f9 = f19;
            }
            float f20 = f9;
            int rows2 = pageParameters.getRows() + 1;
            for (int i12 = 0; i12 < rows2; i12++) {
                float f21 = (i12 * fCoerceAtLeast4) + f20;
                nativeCanvas.drawLine(f20, f21, f3 - f20, f21, paint);
            }
            paint3 = paint;
            f6 = f20;
            paint3.setStyle(Paint.Style.FILL);
            paint3.setTextSize(Math.min(fCoerceAtLeast3, fCoerceAtLeast4) * 0.44f * RangesKt.coerceIn(pageParameters.getFontScale() / 100.0f, 0.5f, 1.7f));
            paint3.setColor(ColorKt.m5420toArgb8_81llA(CloudColors.INSTANCE.m8557getInk0d7_KjU()));
            float textSize3 = paint3.getTextSize();
            for (Object obj3 : list) {
                int i13 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                String str2 = (String) obj3;
                paint3.setTextSize(textSize3);
                if (pageParameters.getKeepDigitRunsInOneCell() && str2.length() > 1) {
                    float fMeasureText = paint3.measureText(str2);
                    if (fMeasureText > fCoerceAtLeast3 * 0.9f) {
                        paint3.setTextSize(((textSize3 * fCoerceAtLeast3) * 0.9f) / fMeasureText);
                    }
                }
                nativeCanvas.drawText(str2, f6 + ((i2 % pageParameters.getColumns()) * fCoerceAtLeast3) + ((fCoerceAtLeast3 - paint3.measureText(str2)) / 2.0f), ((f6 + ((i2 / pageParameters.getColumns()) * fCoerceAtLeast4)) + (fCoerceAtLeast4 / 2.0f)) - ((paint3.ascent() + paint3.descent()) / 2.0f), paint3);
                i2 = i13;
            }
            int iCoerceAtMost = RangesKt.coerceAtMost(list.size(), (pageParameters.getRows() * pageParameters.getColumns()) - 1);
            paint3.setColor(ColorKt.m5420toArgb8_81llA(CloudColors.INSTANCE.m8550getBlue0d7_KjU()));
            paint3.setStyle(Paint.Style.STROKE);
            paint3.setStrokeWidth(Canvas.mo1034toPx0680j_4(C1364Dp.m8149constructorimpl(2.0f)));
            float columns2 = f6 + ((iCoerceAtMost % pageParameters.getColumns()) * fCoerceAtLeast3);
            float columns3 = f6 + ((iCoerceAtMost / pageParameters.getColumns()) * fCoerceAtLeast4);
            nativeCanvas.drawRect(columns2, columns3, columns2 + fCoerceAtLeast3, columns3 + fCoerceAtLeast4, paint3);
        }
        if (num != null) {
            paint3.setStyle(Paint.Style.FILL);
            paint3.setPathEffect(null);
            paint3.setColor(ColorKt.m5420toArgb8_81llA(CloudColors.INSTANCE.m8550getBlue0d7_KjU()));
            paint3.setStrokeWidth(Canvas.mo1034toPx0680j_4(C1364Dp.m8149constructorimpl(f4)));
            float fIntValue = f6 + (((height - (f6 * f4)) * num.intValue()) / f5);
            nativeCanvas.drawLine(f6, fIntValue, f3 - f6, fIntValue, paint3);
            paint3.setColor(ColorKt.m5420toArgb8_81llA(CloudColors.INSTANCE.m8560getOrange0d7_KjU()));
            nativeCanvas.drawCircle(f3 * 0.74f, fIntValue, Canvas.mo1034toPx0680j_4(C1364Dp.m8149constructorimpl(6.0f)), paint3);
        }
        nativeCanvas.restore();
        if (z) {
            PreviewRulersKt.drawPreviewRulers(Canvas, previewPaperLayout, paint2, z2);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:69:0x027d  */
    static final Unit TextEditorToolbar$lambda$105$lambda$104(boolean z, boolean z2, String str, ScrollState scrollState, final EditorDraft editorDraft, final WorkbenchState workbenchState, BoxWithConstraintsScope BoxWithConstraints, Composer composer, int i) {
        List<Triple> listListOf;
        float f;
        String str2;
        char c;
        Triple triple;
        Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
        ComposerKt.sourceInformation(composer, "C324@21515L7,328@21820L1541:EditorScreens.kt#o00eoc");
        int i2 = (i & 6) == 0 ? i | (composer.changed(BoxWithConstraints) ? 4 : 2) : i;
        if (composer.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1725247323, i2, -1, "com.example.xie.workbench.TextEditorToolbar.<anonymous>.<anonymous> (EditorScreens.kt:323)");
            }
            float fM8149constructorimpl = C1364Dp.m8149constructorimpl(z ? 4.0f : 2.0f);
            ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composer.consume(localDensity);
            ComposerKt.sourceInformationMarkerEnd(composer);
            float fCoerceAtLeast = RangesKt.coerceAtLeast(((Density) objConsume).getFontScale(), 1.0f);
            int i3 = z ? 5 : 6;
            float fM8163unboximpl = ((C1364Dp) RangesKt.coerceIn(C1364Dp.m8147boximpl(C1364Dp.m8149constructorimpl(C1364Dp.m8149constructorimpl(BoxWithConstraints.mo1343getMaxWidthD9Ej5fM() - C1364Dp.m8149constructorimpl((i3 - 1) * fM8149constructorimpl)) / (z2 ? 6.5f : i3))), C1364Dp.m8147boximpl(C1364Dp.m8149constructorimpl(C1364Dp.m8149constructorimpl(z2 ? 28.0f : 32.0f) * fCoerceAtLeast)), C1364Dp.m8147boximpl(C1364Dp.m8149constructorimpl(C1364Dp.m8149constructorimpl(76.0f) * fCoerceAtLeast)))).m8163unboximpl();
            Modifier modifierHorizontalScroll$default = ScrollKt.horizontalScroll$default(TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), str + "_menu_scroll"), scrollState, false, null, false, 14, null);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(fM8149constructorimpl);
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_4, centerVertically, composer, 48);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierHorizontalScroll$default);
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
            ComposerKt.sourceInformationMarkerStart(composer, 27962260, "C341@23023L41,343@23222L20,343@23270L77,343@23156L191:EditorScreens.kt#o00eoc");
            composer.startReplaceGroup(-1384558448);
            ComposerKt.sourceInformation(composer, "*339@22815L21,339@22910L78,339@22769L219");
            if (z2) {
                Triple[] tripleArr = new Triple[3];
                if (editorDraft.getMode() == CreationMode.TABLE) {
                    c = 2;
                    triple = new Triple("打开", "tableOpen", "table_open");
                } else {
                    c = 2;
                    triple = new Triple("添加", "lessonAdd", "lesson_add");
                }
                tripleArr[0] = triple;
                tripleArr[1] = new Triple("文字框", "lessonTextBox", "lesson_text_box");
                tripleArr[c] = new Triple("选择字体", "fontSelection", "open_font_selection");
                listListOf = CollectionsKt.listOf((Object[]) tripleArr);
            } else {
                listListOf = CollectionsKt.listOf((Object[]) new Triple[]{new Triple("输入内容", TextBundle.TEXT_ENTRY, "open_text"), new Triple("页面参数", "parameters", "open_parameters"), new Triple("选择字体", "fontSelection", "open_font_selection")});
            }
            for (Triple triple2 : listListOf) {
                String str3 = (String) triple2.component1();
                final String str4 = (String) triple2.component2();
                String str5 = (String) triple2.component3();
                int iHashCode2 = str4.hashCode();
                if (iHashCode2 != 3556653) {
                    if (iHashCode2 != 452062717) {
                        if (iHashCode2 == 458736106 && str4.equals("parameters")) {
                            str2 = "参数";
                        } else {
                            str2 = str3;
                        }
                    } else if (str4.equals("fontSelection")) {
                        str2 = "字体";
                    } else {
                        str2 = str3;
                    }
                } else if (str4.equals(TextBundle.TEXT_ENTRY)) {
                    str2 = "内容";
                } else {
                    str2 = str3;
                }
                Modifier modifierNoteDemoTarget = NoteDemoControlsKt.noteDemoTarget(TestTagKt.testTag(Modifier.INSTANCE, str5), str3, composer, 0);
                float fM8149constructorimpl2 = Intrinsics.areEqual(str4, "lessonTextBox") ? C1364Dp.m8149constructorimpl(1.5f * fM8163unboximpl) : fM8163unboximpl;
                ComposerKt.sourceInformationMarkerStart(composer, 1533859210, "CC(remember):EditorScreens.kt#9igjgp");
                boolean zChanged = composer.changed(str4) | composer.changedInstance(workbenchState);
                Object objRememberedValue = composer.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda32
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return EditorScreensKt.m127xebfe4e6e(str4, workbenchState);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                m8610EditorMenuButtonhGBTI10(str2, modifierNoteDemoTarget, false, fM8149constructorimpl2, (Function0) objRememberedValue, composer, 0, 4);
            }
            composer.endReplaceGroup();
            NoteEditorKt.m8685TextLayoutButtonTDGSqEk(workbenchState, editorDraft, fM8163unboximpl, composer, 0);
            if (z) {
                f = fM8163unboximpl;
                composer.startReplaceGroup(6046499);
            } else {
                composer.startReplaceGroup(-1384539188);
                ComposerKt.sourceInformation(composer, "342@23094L45");
                f = fM8163unboximpl;
                NoteEditorKt.m8684NoteColorButtonuFdPcIQ(workbenchState, f, editorDraft.getMode(), composer, 0, 0);
            }
            composer.endReplaceGroup();
            Modifier modifierNoteDemoTarget2 = NoteDemoControlsKt.noteDemoTarget(TestTagKt.testTag(Modifier.INSTANCE, "save_creation_template"), "模版", composer, 54);
            ComposerKt.sourceInformationMarkerStart(composer, -1384533524, "CC(remember):EditorScreens.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(workbenchState) | composer.changedInstance(editorDraft);
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.example.xie.workbench.EditorScreensKt$$ExternalSyntheticLambda34
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return EditorScreensKt.m128xb26e0a1a(workbenchState, editorDraft);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            m8610EditorMenuButtonhGBTI10("模版", modifierNoteDemoTarget2, false, f, (Function0) objRememberedValue2, composer, 6, 4);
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
