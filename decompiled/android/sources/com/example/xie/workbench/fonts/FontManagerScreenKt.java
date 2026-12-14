package com.example.xie.workbench.fonts;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.net.Uri;
import androidx.activity.compose.ActivityResultRegistryKt;
import androidx.activity.compose.ManagedActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.gestures.ForEachGestureKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.AspectRatioKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.BoxWithConstraintsKt;
import androidx.compose.foundation.layout.BoxWithConstraintsScope;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsetsPadding_androidKt;
import androidx.compose.foundation.lazy.grid.LazyGridItemScope;
import androidx.compose.foundation.lazy.grid.LazyGridScope;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material3.AndroidAlertDialog_androidKt;
import androidx.compose.material3.AndroidMenu_androidKt;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.DividerKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.OutlinedTextFieldKt;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.TabKt;
import androidx.compose.material3.TabRowKt;
import androidx.compose.material3.TextFieldColors;
import androidx.compose.p000ui.Alignment;
import androidx.compose.p000ui.ComposedModifierKt;
import androidx.compose.p000ui.Modifier;
import androidx.compose.p000ui.geometry.Offset;
import androidx.compose.p000ui.geometry.Size;
import androidx.compose.p000ui.graphics.AndroidImageBitmap_androidKt;
import androidx.compose.p000ui.graphics.AndroidPath_androidKt;
import androidx.compose.p000ui.graphics.Color;
import androidx.compose.p000ui.graphics.ColorKt;
import androidx.compose.p000ui.graphics.FilterQuality;
import androidx.compose.p000ui.graphics.ImageBitmap;
import androidx.compose.p000ui.graphics.Path;
import androidx.compose.p000ui.graphics.Shape;
import androidx.compose.p000ui.graphics.StrokeCap;
import androidx.compose.p000ui.graphics.StrokeJoin;
import androidx.compose.p000ui.graphics.drawscope.DrawScope;
import androidx.compose.p000ui.graphics.drawscope.Stroke;
import androidx.compose.p000ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.p000ui.input.pointer.PointerInputEventHandler;
import androidx.compose.p000ui.input.pointer.PointerInputScope;
import androidx.compose.p000ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.p000ui.layout.MeasurePolicy;
import androidx.compose.p000ui.layout.OnRemeasuredModifierKt;
import androidx.compose.p000ui.node.ComposeUiNode;
import androidx.compose.p000ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p000ui.platform.CompositionLocalsKt;
import androidx.compose.p000ui.platform.TestTagKt;
import androidx.compose.p000ui.semantics.SemanticsModifierKt;
import androidx.compose.p000ui.semantics.SemanticsPropertiesKt;
import androidx.compose.p000ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.p000ui.text.TextStyle;
import androidx.compose.p000ui.text.input.PasswordVisualTransformation;
import androidx.compose.p000ui.text.input.VisualTransformation;
import androidx.compose.p000ui.unit.C1364Dp;
import androidx.compose.p000ui.unit.Density;
import androidx.compose.p000ui.unit.IntSize;
import androidx.compose.p000ui.window.DialogProperties;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.PrimitiveSnapshotStateKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import com.example.xie.p003ui.theme.CloudColors;
import com.example.xie.workbench.ComponentsKt;
import com.example.xie.workbench.DeviceSettingsScreensKt;
import com.example.xie.workbench.EditorSheetsKt;
import com.example.xie.workbench.FontGlyphPreviewKt;
import com.example.xie.workbench.Glyph;
import com.example.xie.workbench.NoteDemoControlsKt;
import com.example.xie.workbench.NoteDemoScene;
import com.example.xie.workbench.NoteDemoStep;
import com.example.xie.workbench.Route;
import com.example.xie.workbench.SaveFeedbackState;
import com.example.xie.workbench.WorkbenchState;
import com.example.xie.workbench.auth.AuthenticationState;
import com.example.xie.workbench.auth.FontCloudClientKt;
import com.example.xie.workbench.localization.LocalizedUiKt;
import com.example.xie.workbench.localization.UiRuntime;
import com.example.xie.workbench.writing.GfontData;
import com.example.xie.workbench.writing.PenPoint;
import com.example.xie.workbench.writing.PenStroke;
import com.tom_roush.pdfbox.contentstream.operator.OperatorName;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.bouncycastle.asn1.cmc.BodyPartID;
import org.bouncycastle.pqc.crypto.crystals.kyber.KyberEngine;
import org.json.JSONException;
import org.json.JSONObject;
import org.opencv.videoio.Videoio;

/* JADX INFO: compiled from: FontManagerScreen.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000|\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a#\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007¢\u0006\u0002\u0010\u0006\u001a\u001b\u0010\u0007\u001a\u00020\u00012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0001¢\u0006\u0002\u0010\t\u001a+\u0010\n\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\f2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0001¢\u0006\u0002\u0010\r\u001a%\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0003¢\u0006\u0002\u0010\u0012\u001a/\u0010\u0013\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00112\b\b\u0002\u0010\u0017\u001a\u00020\u0018H\u0003¢\u0006\u0002\u0010\u0019\u001a+\u0010\u001a\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u00112\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0003¢\u0006\u0002\u0010\u001d\u001a\u001d\u0010\u001e\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\fH\u0001¢\u0006\u0002\u0010\u001f\u001aJ\u0010 \u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u00112\b\u0010!\u001a\u0004\u0018\u00010\"2\u0006\u0010#\u001a\u00020$2\u0011\u0010%\u001a\r\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\u0002\b&H\u0003¢\u0006\u0002\u0010'\u001a\u0015\u0010(\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\fH\u0001¢\u0006\u0002\u0010)\u001a\u0015\u0010*\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\fH\u0001¢\u0006\u0002\u0010)¨\u0006+²\u0006\f\u0010,\u001a\u0004\u0018\u00010-X\u008a\u008e\u0002²\u0006\n\u0010.\u001a\u00020-X\u008a\u008e\u0002²\u0006\n\u0010/\u001a\u00020-X\u008a\u008e\u0002²\u0006\n\u00100\u001a\u00020-X\u008a\u008e\u0002²\u0006\n\u00101\u001a\u000202X\u008a\u008e\u0002²\u0006\n\u00103\u001a\u00020\u0011X\u008a\u008e\u0002²\u0006\f\u0010!\u001a\u0004\u0018\u00010\"X\u008a\u008e\u0002²\u0006\n\u00104\u001a\u00020\u0011X\u008a\u008e\u0002²\u0006\n\u0010#\u001a\u00020$X\u008a\u008e\u0002²\u0006\n\u00105\u001a\u00020\u0011X\u008a\u008e\u0002²\u0006\n\u00106\u001a\u000207X\u008a\u008e\u0002²\u0006\f\u00108\u001a\u0004\u0018\u000109X\u008a\u008e\u0002²\u0006\n\u0010:\u001a\u000202X\u008a\u008e\u0002²\u0006\u0010\u0010;\u001a\b\u0012\u0004\u0012\u00020=0<X\u008a\u008e\u0002²\u0006\u0010\u0010>\u001a\b\u0012\u0004\u0012\u00020=0<X\u008a\u008e\u0002²\u0006\n\u0010?\u001a\u00020\u0011X\u008a\u0084\u0002²\u0006\u001c\u0010@\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020=0<\u0012\u0004\u0012\u00020\u00010AX\u008a\u0084\u0002²\u0006\f\u0010B\u001a\u0004\u0018\u00010-X\u008a\u008e\u0002²\u0006\f\u0010C\u001a\u0004\u0018\u00010-X\u008a\u008e\u0002²\u0006\n\u0010D\u001a\u00020\u0011X\u008a\u008e\u0002"}, m444d2 = {"FontManagerScreen", "", "state", "Lcom/example/xie/workbench/WorkbenchState;", "onImport", "Lkotlin/Function0;", "(Lcom/example/xie/workbench/WorkbenchState;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "FontManagerLogin", "onLogin", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "FontManagerContent", "workspace", "Lcom/example/xie/workbench/fonts/FontWorkspace;", "(Lcom/example/xie/workbench/WorkbenchState;Lcom/example/xie/workbench/fonts/FontWorkspace;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "GlyphRecordingPage", OperatorName.SET_LINE_WIDTH, "formula", "", "(Lcom/example/xie/workbench/WorkbenchState;Lcom/example/xie/workbench/fonts/FontWorkspace;ZLandroidx/compose/runtime/Composer;I)V", "GlyphToolButton", "tool", "Lcom/example/xie/workbench/fonts/GlyphTool;", "enabled", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/example/xie/workbench/fonts/FontWorkspace;Lcom/example/xie/workbench/fonts/GlyphTool;ZLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "FontIdentity", "editable", "onDelete", "(Lcom/example/xie/workbench/fonts/FontWorkspace;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "AiFontPage", "(Lcom/example/xie/workbench/WorkbenchState;Lcom/example/xie/workbench/fonts/FontWorkspace;Landroidx/compose/runtime/Composer;I)V", "GlyphCanvas", "background", "Landroid/graphics/Bitmap;", "alpha", "", "tools", "Landroidx/compose/runtime/Composable;", "(Lcom/example/xie/workbench/fonts/FontWorkspace;ZZLandroid/graphics/Bitmap;FLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "FontDownloadPage", "(Lcom/example/xie/workbench/fonts/FontWorkspace;Landroidx/compose/runtime/Composer;I)V", "CapturePanel", "app", "dialog", "", "value", "charInput", "filter", "rootPage", "", "captureDialog", "backgroundMenu", "deleting", "canvasSize", "Landroidx/compose/ui/unit/IntSize;", "live", "Lcom/example/xie/workbench/fonts/NaturalInkStroke;", "liveRevision", "penNodes", "", "Lcom/example/xie/workbench/writing/PenPoint;", "penHandles", "latestEditable", "latestAdd", "Lkotlin/Function1;", "previewFontId", "passwordFontId", "passwordPreview"}, m445k = 2, m446mv = {2, 2, 0}, m448xi = 48)
public final class FontManagerScreenKt {

    /* JADX INFO: compiled from: FontManagerScreen.kt */
    @Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[FontManagerPage.values().length];
            try {
                iArr[FontManagerPage.Preview.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FontManagerPage.Recording.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[FontManagerPage.Formula.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[FontManagerPage.Download.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[FontManagerPage.Ai.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    static final Unit AiFontPage$lambda$239(WorkbenchState workbenchState, FontWorkspace fontWorkspace, int i, Composer composer, int i2) {
        AiFontPage(workbenchState, fontWorkspace, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit CapturePanel$lambda$343(FontWorkspace fontWorkspace, int i, Composer composer, int i2) {
        CapturePanel(fontWorkspace, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit FontDownloadPage$lambda$340(FontWorkspace fontWorkspace, int i, Composer composer, int i2) {
        FontDownloadPage(fontWorkspace, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit FontIdentity$lambda$209(FontWorkspace fontWorkspace, boolean z, Function0 function0, int i, Composer composer, int i2) {
        FontIdentity(fontWorkspace, z, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit FontManagerContent$lambda$35(WorkbenchState workbenchState, FontWorkspace fontWorkspace, Function0 function0, int i, Composer composer, int i2) {
        FontManagerContent(workbenchState, fontWorkspace, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit FontManagerLogin$lambda$9(Function0 function0, int i, Composer composer, int i2) {
        FontManagerLogin(function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit FontManagerScreen$lambda$2(WorkbenchState workbenchState, Function0 function0, int i, Composer composer, int i2) {
        FontManagerScreen(workbenchState, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit FontManagerScreen$lambda$6(WorkbenchState workbenchState, Function0 function0, int i, Composer composer, int i2) {
        FontManagerScreen(workbenchState, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit FontManagerScreen$lambda$7(WorkbenchState workbenchState, Function0 function0, int i, Composer composer, int i2) {
        FontManagerScreen(workbenchState, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit GlyphCanvas$lambda$282(FontWorkspace fontWorkspace, boolean z, boolean z2, Bitmap bitmap, float f, Function2 function2, int i, Composer composer, int i2) {
        GlyphCanvas(fontWorkspace, z, z2, bitmap, f, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit GlyphRecordingPage$lambda$185(WorkbenchState workbenchState, FontWorkspace fontWorkspace, boolean z, int i, Composer composer, int i2) {
        GlyphRecordingPage(workbenchState, fontWorkspace, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit GlyphToolButton$lambda$191(FontWorkspace fontWorkspace, GlyphTool glyphTool, boolean z, Modifier modifier, int i, int i2, Composer composer, int i3) {
        GlyphToolButton(fontWorkspace, glyphTool, z, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:48:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:50:0x010c  */
    /* JADX WARN: Code duplicated, block: B:53:0x0115  */
    /* JADX WARN: Code duplicated, block: B:54:0x011b  */
    /* JADX WARN: Code duplicated, block: B:56:0x0131  */
    /* JADX WARN: Code duplicated, block: B:62:? A[RETURN, SYNTHETIC] */
    public static final void FontManagerScreen(final WorkbenchState state, final Function0<Unit> onImport, Composer composer, final int i) {
        int i2;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Function2<? super Composer, ? super Integer, Unit> function2;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(onImport, "onImport");
        Composer composerStartRestartGroup = composer.startRestartGroup(1308272140);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(FontManagerScreen)N(state,onImport)55@2455L46:FontManagerScreen.kt#z4vgs6");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(state) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onImport) ? 32 : 16;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1308272140, i2, -1, "com.example.xie.workbench.fonts.FontManagerScreen (FontManagerScreen.kt:47)");
            }
            FontWorkspace fontWorkspace = state.getFontWorkspace();
            if (state.getAuthentication() == null) {
                composerStartRestartGroup.startReplaceGroup(-2094798058);
                composerStartRestartGroup.endReplaceGroup();
                if (fontWorkspace == null) {
                    composerStartRestartGroup.startReplaceGroup(-2092555983);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "53@2279L7,54@2306L136,54@2295L147");
                    ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object objConsume = composerStartRestartGroup.consume(localContext);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    final Context context = (Context) objConsume;
                    ComponentsKt.m8571ScrollPageuFdPcIQ(null, 0.0f, ComposableLambdaKt.rememberComposableLambda(1844258489, true, new Function3() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda116
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return FontManagerScreenKt.FontManagerScreen$lambda$5(state, context, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, KyberEngine.KyberPolyBytes, 3);
                    composerStartRestartGroup.endReplaceGroup();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        return;
                    } else {
                        function2 = new Function2() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda117
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return FontManagerScreenKt.FontManagerScreen$lambda$6(state, onImport, i, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        };
                    }
                } else {
                    composerStartRestartGroup.startReplaceGroup(-2094798058);
                    composerStartRestartGroup.endReplaceGroup();
                    FontManagerContent(state, fontWorkspace, onImport, composerStartRestartGroup, ((i2 << 3) & 896) | (i2 & 14));
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            } else {
                AuthenticationState authentication = state.getAuthentication();
                if ((authentication != null ? authentication.getUsername() : null) == null) {
                    composerStartRestartGroup.startReplaceGroup(-2092661817);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "50@2177L31,50@2160L48");
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1175883061, "CC(remember):FontManagerScreen.kt#9igjgp");
                    boolean zChangedInstance = composerStartRestartGroup.changedInstance(state);
                    Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function0() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda114
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return FontManagerScreenKt.FontManagerScreen$lambda$1$lambda$0(state);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    FontManagerLogin((Function0) objRememberedValue, composerStartRestartGroup, 0);
                    composerStartRestartGroup.endReplaceGroup();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup == null) {
                        return;
                    } else {
                        function2 = new Function2() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda115
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return FontManagerScreenKt.FontManagerScreen$lambda$2(state, onImport, i, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        };
                    }
                } else {
                    composerStartRestartGroup.startReplaceGroup(-2094798058);
                    composerStartRestartGroup.endReplaceGroup();
                    if (fontWorkspace == null) {
                        composerStartRestartGroup.startReplaceGroup(-2092555983);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "53@2279L7,54@2306L136,54@2295L147");
                        ProvidableCompositionLocal<Context> localContext2 = AndroidCompositionLocals_androidKt.getLocalContext();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                        Object objConsume2 = composerStartRestartGroup.consume(localContext2);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        final Context context2 = (Context) objConsume2;
                        ComponentsKt.m8571ScrollPageuFdPcIQ(null, 0.0f, ComposableLambdaKt.rememberComposableLambda(1844258489, true, new Function3() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda116
                            @Override // kotlin.jvm.functions.Function3
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return FontManagerScreenKt.FontManagerScreen$lambda$5(state, context2, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                            }
                        }, composerStartRestartGroup, 54), composerStartRestartGroup, KyberEngine.KyberPolyBytes, 3);
                        composerStartRestartGroup.endReplaceGroup();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            return;
                        } else {
                            function2 = new Function2() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda117
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return FontManagerScreenKt.FontManagerScreen$lambda$6(state, onImport, i, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            };
                        }
                    } else {
                        composerStartRestartGroup.startReplaceGroup(-2094798058);
                        composerStartRestartGroup.endReplaceGroup();
                        FontManagerContent(state, fontWorkspace, onImport, composerStartRestartGroup, ((i2 << 3) & 896) | (i2 & 14));
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }
            }
            scopeUpdateScopeEndRestartGroup.updateScope(function2);
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            function2 = new Function2() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda118
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FontManagerScreenKt.FontManagerScreen$lambda$7(state, onImport, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            };
            scopeUpdateScopeEndRestartGroup.updateScope(function2);
        }
    }

    static final Unit FontManagerScreen$lambda$1$lambda$0(WorkbenchState workbenchState) {
        workbenchState.navigate(Route.LOGIN);
        return Unit.INSTANCE;
    }

    static final Unit FontManagerScreen$lambda$5(final WorkbenchState workbenchState, final Context context, ColumnScope ScrollPage, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(ScrollPage, "$this$ScrollPage");
        ComposerKt.sourceInformation(composer, "C54@2307L78,54@2409L32,54@2386L55:FontManagerScreen.kt#z4vgs6");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1844258489, i, -1, "com.example.xie.workbench.fonts.FontManagerScreen.<anonymous> (FontManagerScreen.kt:54)");
            }
            String fontLibraryError = workbenchState.getFontLibraryError();
            if (fontLibraryError == null) {
                fontLibraryError = "正在读取字体库";
            }
            ComponentsKt.Notice(fontLibraryError, null, workbenchState.getFontLibraryError() != null, composer, 0, 2);
            ComposerKt.sourceInformationMarkerStart(composer, -1489081991, "CC(remember):FontManagerScreen.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(workbenchState) | composer.changedInstance(context);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda80
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FontManagerScreenKt.FontManagerScreen$lambda$5$lambda$4$lambda$3(workbenchState, context);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.SecondaryButton("重新读取", null, false, false, (Function0) objRememberedValue, composer, 6, 14);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit FontManagerScreen$lambda$5$lambda$4$lambda$3(WorkbenchState workbenchState, Context context) {
        workbenchState.initializeFonts(context);
        return Unit.INSTANCE;
    }

    public static final void FontManagerLogin(final Function0<Unit> onLogin, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(onLogin, "onLogin");
        Composer composerStartRestartGroup = composer.startRestartGroup(400567021);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(FontManagerLogin)N(onLogin)60@2585L123,60@2574L134:FontManagerScreen.kt#z4vgs6");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(onLogin) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(400567021, i2, -1, "com.example.xie.workbench.fonts.FontManagerLogin (FontManagerScreen.kt:59)");
            }
            ComponentsKt.m8571ScrollPageuFdPcIQ(null, 0.0f, ComposableLambdaKt.rememberComposableLambda(1479138120, true, new Function3() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda44
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return FontManagerScreenKt.FontManagerLogin$lambda$8(onLogin, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, KyberEngine.KyberPolyBytes, 3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda55
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FontManagerScreenKt.FontManagerLogin$lambda$9(onLogin, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit FontManagerLogin$lambda$8(Function0 function0, ColumnScope ScrollPage, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(ScrollPage, "$this$ScrollPage");
        ComposerKt.sourceInformation(composer, "C61@2595L18,62@2622L80:FontManagerScreen.kt#z4vgs6");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1479138120, i, -1, "com.example.xie.workbench.fonts.FontManagerLogin.<anonymous> (FontManagerScreen.kt:61)");
            }
            ComponentsKt.EmptyState("请先登录", null, null, null, composer, 6, 14);
            ComponentsKt.PrimaryButton("前往登录", TestTagKt.testTag(Modifier.INSTANCE, "font_manager_login"), false, null, function0, composer, 54, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final void FontManagerContent(final WorkbenchState state, final FontWorkspace workspace, Function0<Unit> onImport, Composer composer, final int i) {
        int i2;
        final Function0<Unit> function0;
        Composer composer2;
        int i3;
        String str;
        String str2;
        String str3;
        int i4;
        Function0<Unit> function1;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(workspace, "workspace");
        Intrinsics.checkNotNullParameter(onImport, "onImport");
        Composer composerStartRestartGroup = composer.startRestartGroup(1443687487);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(FontManagerContent)N(state,workspace,onImport)69@2873L2667,101@5545L51,102@5601L50:FontManagerScreen.kt#z4vgs6");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(state) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(workspace) ? 32 : 16;
        }
        if ((i & KyberEngine.KyberPolyBytes) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onImport) ? 256 : 128;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1443687487, i2, -1, "com.example.xie.workbench.fonts.FontManagerContent (FontManagerScreen.kt:68)");
            }
            Modifier modifierTestTag = TestTagKt.testTag(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), "font_manager_screen");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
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
            Updater.m4644setimpl(composerM4636constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(composerM4636constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(composerM4636constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(composerM4636constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(composerM4636constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -923472483, "C70@3011L325,70@2945L391,80@4096L460:FontManagerScreen.kt#z4vgs6");
            int i5 = i2;
            TabRowKt.m3243PrimaryScrollableTabRowcx2KkNY(workspace.getPage().ordinal(), null, null, 0L, 0L, C1364Dp.m8149constructorimpl(12.0f), null, null, 0.0f, ComposableLambdaKt.rememberComposableLambda(-1435837393, true, new Function2() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda95
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FontManagerScreenKt.FontManagerContent$lambda$29$lambda$14(workspace, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 805502976, Videoio.CAP_PROP_XI_SHARPNESS);
            if (workspace.getGenerating() || !(workspace.getBusy() || state.getFontImportBusy())) {
                composer2 = composerStartRestartGroup;
                i3 = -926475175;
                composer2.startReplaceGroup(-926475175);
            } else {
                composerStartRestartGroup.startReplaceGroup(1078601590);
                ComposerKt.sourceInformation(composerStartRestartGroup, "77@3410L77");
                i3 = -926475175;
                ProgressIndicatorKt.m3009LinearProgressIndicatorrIrjwxo(TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "font_manager_busy"), 0L, 0L, 0, 0.0f, composerStartRestartGroup, 6, 30);
                composer2 = composerStartRestartGroup;
            }
            composer2.endReplaceGroup();
            String error = workspace.getError();
            String str4 = (error == null || Intrinsics.areEqual(error, FontWorkspaceKt.FONT_NAME_EXISTS_MESSAGE)) ? null : error;
            if (str4 == null) {
                composer2.startReplaceGroup(-922938665);
                composer2.endReplaceGroup();
                str2 = "CC(remember):FontManagerScreen.kt#9igjgp";
                i4 = i3;
                str = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                str3 = "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh";
                composerStartRestartGroup = composer2;
            } else {
                composer2.startReplaceGroup(-922938664);
                ComposerKt.sourceInformation(composer2, "*78@3568L275");
                Modifier modifierTestTag2 = TestTagKt.testTag(PaddingKt.m1449paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), C1364Dp.m8149constructorimpl(18.0f), 0.0f, 2, null), "font_manager_error_banner");
                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart(composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer2, 48);
                ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer2, modifierTestTag2);
                Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                str = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                ComposerKt.sourceInformationMarkerStart(composer2, -553112988, str);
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
                Updater.m4644setimpl(composerM4636constructorimpl2, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4644setimpl(composerM4636constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4640initimpl(composerM4636constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4642reconcileimpl(composerM4636constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4644setimpl(composerM4636constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer2, -957974929, "C78@3770L10,78@3705L86,78@3803L26,78@3792L50:FontManagerScreen.kt#z4vgs6");
                Composer composer3 = composer2;
                str2 = "CC(remember):FontManagerScreen.kt#9igjgp";
                str3 = "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh";
                i4 = i3;
                LocalizedUiKt.m8673UiTextIbK3jfQ(str4, RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), CloudColors.INSTANCE.m8565getRed0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodySmall(), false, composer3, KyberEngine.KyberPolyBytes, 0, 196600);
                composerStartRestartGroup = composer3;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1216026597, str2);
                boolean zChangedInstance = composerStartRestartGroup.changedInstance(workspace);
                Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda96
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FontManagerScreenKt.m269x6b9571b9(workspace);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$FontManagerScreenKt.INSTANCE.m8638getLambda$1046272984$app(), composerStartRestartGroup, 805306368, Videoio.CAP_PROP_XI_DEBOUNCE_POL);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                Unit unit = Unit.INSTANCE;
                composerStartRestartGroup.endReplaceGroup();
                Unit unit2 = Unit.INSTANCE;
            }
            if (workspace.getGenerating() || workspace.getPage() == FontManagerPage.Recording) {
                composerStartRestartGroup.startReplaceGroup(i4);
            } else {
                composerStartRestartGroup.startReplaceGroup(1078618589);
                ComposerKt.sourceInformation(composerStartRestartGroup, "");
                String status = workspace.getStatus();
                if (status == null) {
                    composerStartRestartGroup.startReplaceGroup(-922562108);
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(-922562107);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "*79@4051L10,79@3943L143");
                    Composer composer4 = composerStartRestartGroup;
                    LocalizedUiKt.m8673UiTextIbK3jfQ(status, TestTagKt.testTag(PaddingKt.m1448paddingVpY3zN4(Modifier.INSTANCE, C1364Dp.m8149constructorimpl(18.0f), C1364Dp.m8149constructorimpl(4.0f)), "font_manager_status"), CloudColors.INSTANCE.m8559getMuted0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, MaterialTheme.$stable).getBodySmall(), false, composer4, Videoio.CAP_PROP_XI_DECIMATION_VERTICAL, 0, 196600);
                    composerStartRestartGroup = composer4;
                    Unit unit3 = Unit.INSTANCE;
                    composerStartRestartGroup.endReplaceGroup();
                    Unit unit4 = Unit.INSTANCE;
                }
            }
            composerStartRestartGroup.endReplaceGroup();
            Modifier modifierWeight$default = ColumnScope.weight$default(columnScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            String str5 = str3;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, str5);
            int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierWeight$default);
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, str);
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
            Updater.m4644setimpl(composerM4636constructorimpl3, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(composerM4636constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(composerM4636constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(composerM4636constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(composerM4636constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -237554715, "C:FontManagerScreen.kt#z4vgs6");
            int i6 = WhenMappings.$EnumSwitchMapping$0[workspace.getPage().ordinal()];
            if (i6 != 1) {
                if (i6 == 2) {
                    composerStartRestartGroup.startReplaceGroup(1516361708);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "83@4275L41");
                    GlyphRecordingPage(state, workspace, false, composerStartRestartGroup, (i5 & 14) | KyberEngine.KyberPolyBytes | (i5 & 112));
                    composerStartRestartGroup.endReplaceGroup();
                    Unit unit5 = Unit.INSTANCE;
                } else if (i6 == 3) {
                    composerStartRestartGroup.startReplaceGroup(1516364363);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "84@4358L40");
                    GlyphRecordingPage(state, workspace, true, composerStartRestartGroup, (i5 & 14) | KyberEngine.KyberPolyBytes | (i5 & 112));
                    composerStartRestartGroup.endReplaceGroup();
                    Unit unit6 = Unit.INSTANCE;
                } else if (i6 == 4) {
                    composerStartRestartGroup.startReplaceGroup(1516367006);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "85@4441L27");
                    FontDownloadPage(workspace, composerStartRestartGroup, (i5 >> 3) & 14);
                    composerStartRestartGroup.endReplaceGroup();
                    Unit unit7 = Unit.INSTANCE;
                } else {
                    if (i6 != 5) {
                        composerStartRestartGroup.startReplaceGroup(1516357598);
                        composerStartRestartGroup.endReplaceGroup();
                        throw new NoWhenBranchMatchedException();
                    }
                    composerStartRestartGroup.startReplaceGroup(1516369054);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "86@4505L27");
                    AiFontPage(state, workspace, composerStartRestartGroup, i5 & 126);
                    composerStartRestartGroup.endReplaceGroup();
                    Unit unit8 = Unit.INSTANCE;
                }
                function1 = onImport;
            } else {
                composerStartRestartGroup.startReplaceGroup(1516359236);
                ComposerKt.sourceInformation(composerStartRestartGroup, "82@4198L33");
                function1 = onImport;
                DeviceSettingsScreensKt.FontLibraryScreen(state, function1, composerStartRestartGroup, (i5 & 14) | ((i5 >> 3) & 112), 0);
                composerStartRestartGroup.endReplaceGroup();
                Unit unit9 = Unit.INSTANCE;
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (workspace.getGenerating()) {
                composerStartRestartGroup.startReplaceGroup(1078640186);
                ComposerKt.sourceInformation(composerStartRestartGroup, "89@4589L945");
                Modifier modifierTestTag3 = TestTagKt.testTag(WindowInsetsPadding_androidKt.imePadding(BackgroundKt.m893backgroundbw27NRU$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), CloudColors.INSTANCE.m8567getSurface0d7_KjU(), null, 2, null)), "ai_generation_footer");
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, str5);
                int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierTestTag3);
                Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, str);
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor4);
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
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -793581715, "C90@4702L31,91@4746L778:FontManagerScreen.kt#z4vgs6");
                Composer composer5 = composerStartRestartGroup;
                DividerKt.m2668HorizontalDivider9IZ8Weo(null, 0.0f, CloudColors.INSTANCE.m8558getLine0d7_KjU(), composer5, KyberEngine.KyberPolyBytes, 3);
                Modifier modifierM1448paddingVpY3zN4 = PaddingKt.m1448paddingVpY3zN4(Modifier.INSTANCE, C1364Dp.m8149constructorimpl(18.0f), C1364Dp.m8149constructorimpl(12.0f));
                Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(8.0f));
                ComposerKt.sourceInformationMarkerStart(composer5, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer5, 6);
                ComposerKt.sourceInformationMarkerStart(composer5, -1159599143, str5);
                int iHashCode5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer5, 0));
                CompositionLocalMap currentCompositionLocalMap5 = composer5.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composer5, modifierM1448paddingVpY3zN4);
                Function0<ComposeUiNode> constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer5, -553112988, str);
                if (!(composer5.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer5.startReusableNode();
                if (composer5.getInserting()) {
                    composer5.createNode(constructor5);
                } else {
                    composer5.useNode();
                }
                Composer composerM4636constructorimpl5 = Updater.m4636constructorimpl(composer5);
                Updater.m4644setimpl(composerM4636constructorimpl5, measurePolicyColumnMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4644setimpl(composerM4636constructorimpl5, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4640initimpl(composerM4636constructorimpl5, Integer.valueOf(iHashCode5), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4642reconcileimpl(composerM4636constructorimpl5, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4644setimpl(composerM4636constructorimpl5, modifierMaterializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer5, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer5, 863082488, "C92@4869L195,94@5081L429:FontManagerScreen.kt#z4vgs6");
                AiGenerationVisualsKt.AiGenerationProgress(workspace.getGenerationVisual(), workspace.getGenerationStyleCount(), workspace.getGenerationProgress(), SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), workspace.getGenerationCancelling(), composer5, 3072, 0);
                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_5 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(8.0f));
                Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart(composer5, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_5, centerVertically2, composer5, 54);
                ComposerKt.sourceInformationMarkerStart(composer5, -1159599143, str5);
                int iHashCode6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer5, 0));
                CompositionLocalMap currentCompositionLocalMap6 = composer5.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier6 = ComposedModifierKt.materializeModifier(composer5, modifierFillMaxWidth$default);
                Function0<ComposeUiNode> constructor6 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer5, -553112988, str);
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
                Updater.m4644setimpl(composerM4636constructorimpl6, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4644setimpl(composerM4636constructorimpl6, currentCompositionLocalMap6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4640initimpl(composerM4636constructorimpl6, Integer.valueOf(iHashCode6), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4642reconcileimpl(composerM4636constructorimpl6, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4644setimpl(composerM4636constructorimpl6, modifierMaterializeModifier6, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer5, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer5, 1503678835, "C95@5341L30,95@5226L145,96@5403L14,96@5392L100:FontManagerScreen.kt#z4vgs6");
                Modifier modifierTestTag4 = TestTagKt.testTag(RowScope.weight$default(rowScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null), "cancel_ai_generation");
                boolean z = !workspace.getGenerationCancelling();
                ComposerKt.sourceInformationMarkerStart(composer5, -782774780, str2);
                boolean zChangedInstance2 = composer5.changedInstance(workspace);
                Object objRememberedValue2 = composer5.rememberedValue();
                if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function0() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda97
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FontManagerScreenKt.m270x68f2eb08(workspace);
                        }
                    };
                    composer5.updateRememberedValue(objRememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composer5);
                ComponentsKt.SecondaryButton("取消生成", modifierTestTag4, false, z, (Function0) objRememberedValue2, composer5, 6, 4);
                ComposerKt.sourceInformationMarkerStart(composer5, -782772812, str2);
                boolean zChangedInstance3 = composer5.changedInstance(state);
                Object objRememberedValue3 = composer5.rememberedValue();
                if (zChangedInstance3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new Function0() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda98
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FontManagerScreenKt.m271x92bc508c(state);
                        }
                    };
                    composer5.updateRememberedValue(objRememberedValue3);
                }
                ComposerKt.sourceInformationMarkerEnd(composer5);
                composerStartRestartGroup = composer5;
                function0 = onImport;
                ButtonKt.TextButton((Function0) objRememberedValue3, RowScope.weight$default(rowScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null), !workspace.getGenerationCancelling(), null, null, null, null, null, null, ComposableSingletons$FontManagerScreenKt.INSTANCE.getLambda$2129899689$app(), composerStartRestartGroup, 805306368, 504);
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
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            } else {
                function0 = function1;
                composerStartRestartGroup.startReplaceGroup(i4);
            }
            composerStartRestartGroup.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            int i7 = (i5 >> 3) & 14;
            AiGenerationResultsKt.AiGenerationResults(workspace, state.getCanManageFonts(), composerStartRestartGroup, i7);
            FontPurchaseDialogKt.FontPurchaseDialog(workspace, state.getCanManageFonts(), composerStartRestartGroup, i7);
            if (Intrinsics.areEqual(workspace.getError(), FontWorkspaceKt.FONT_NAME_EXISTS_MESSAGE)) {
                composerStartRestartGroup.startReplaceGroup(-905602258);
                ComposerKt.sourceInformation(composerStartRestartGroup, "104@5739L26,106@5910L99,103@5701L309");
                Modifier modifierTestTag5 = TestTagKt.testTag(Modifier.INSTANCE, "font_name_conflict_dialog");
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 109335289, str2);
                boolean zChangedInstance4 = composerStartRestartGroup.changedInstance(workspace);
                Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance4 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = new Function0() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda100
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FontManagerScreenKt.FontManagerContent$lambda$31$lambda$30(workspace);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                Composer composer6 = composerStartRestartGroup;
                AndroidAlertDialog_androidKt.m2334AlertDialogOix01E0((Function0) objRememberedValue4, ComposableLambdaKt.rememberComposableLambda(-71694516, true, new Function2() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda101
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return FontManagerScreenKt.FontManagerContent$lambda$34(workspace, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), modifierTestTag5, null, null, ComposableSingletons$FontManagerScreenKt.INSTANCE.getLambda$617961808$app(), ComposableSingletons$FontManagerScreenKt.INSTANCE.getLambda$790375889$app(), null, 0L, 0L, 0L, 0L, 0.0f, null, composer6, 1769904, 0, 16280);
                composerStartRestartGroup = composer6;
            } else {
                composerStartRestartGroup.startReplaceGroup(-911268221);
            }
            composerStartRestartGroup.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            function0 = onImport;
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda102
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FontManagerScreenKt.FontManagerContent$lambda$35(state, workspace, function0, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit FontManagerContent$lambda$29$lambda$14(final FontWorkspace fontWorkspace, Composer composer, int i) {
        Composer composer2 = composer;
        ComposerKt.sourceInformation(composer2, "C*74@3292L19,73@3183L25,74@3237L20,73@3134L178:FontManagerScreen.kt#z4vgs6");
        boolean z = true;
        if (composer2.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1435837393, i, -1, "com.example.xie.workbench.fonts.FontManagerContent.<anonymous>.<anonymous> (FontManagerScreen.kt:71)");
            }
            Iterator<FontManagerPage> it = FontManagerPage.getEntries().iterator();
            while (it.hasNext()) {
                final FontManagerPage next = it.next();
                String str = "font_page_" + next.name();
                boolean z2 = fontWorkspace.getPage() == next ? z : false;
                Modifier modifierNoteDemoTarget = NoteDemoControlsKt.noteDemoTarget(TestTagKt.testTag(Modifier.INSTANCE, str), str, composer2, 0);
                ComposerKt.sourceInformationMarkerStart(composer2, -874633218, "CC(remember):FontManagerScreen.kt#9igjgp");
                boolean zChangedInstance = composer2.changedInstance(fontWorkspace) | composer2.changed(next.ordinal());
                Object objRememberedValue = composer2.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda93
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FontManagerScreenKt.m268x46b08c63(fontWorkspace, next);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                TabKt.m3232TabwqdebIU(z2, (Function0) objRememberedValue, modifierNoteDemoTarget, false, ComposableLambdaKt.rememberComposableLambda(494121931, z, new Function2() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda94
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return FontManagerScreenKt.FontManagerContent$lambda$29$lambda$14$lambda$13$lambda$12(next, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composer2, 54), null, 0L, 0L, null, composer2, 24576, Videoio.CAP_PROP_XI_CC_MATRIX_21);
                composer2 = composer;
                z = z;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: FontManagerContent$lambda$29$lambda$14$lambda$13$lambda$11$lambda$10 */
    static final Unit m268x46b08c63(FontWorkspace fontWorkspace, FontManagerPage fontManagerPage) {
        fontWorkspace.setPage(fontManagerPage);
        return Unit.INSTANCE;
    }

    static final Unit FontManagerContent$lambda$29$lambda$14$lambda$13$lambda$12(FontManagerPage fontManagerPage, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C74@3239L16:FontManagerScreen.kt#z4vgs6");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(494121931, i, -1, "com.example.xie.workbench.fonts.FontManagerContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (FontManagerScreen.kt:74)");
            }
            LocalizedUiKt.m8673UiTextIbK3jfQ(fontManagerPage.getLabel(), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: FontManagerContent$lambda$29$lambda$19$lambda$18$lambda$17$lambda$16 */
    static final Unit m269x6b9571b9(FontWorkspace fontWorkspace) {
        fontWorkspace.dismissError();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: FontManagerContent$lambda$29$lambda$28$lambda$27$lambda$26$lambda$23$lambda$22 */
    static final Unit m270x68f2eb08(FontWorkspace fontWorkspace) {
        fontWorkspace.cancelGeneration();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: FontManagerContent$lambda$29$lambda$28$lambda$27$lambda$26$lambda$25$lambda$24 */
    static final Unit m271x92bc508c(WorkbenchState workbenchState) {
        workbenchState.back();
        return Unit.INSTANCE;
    }

    static final Unit FontManagerContent$lambda$31$lambda$30(FontWorkspace fontWorkspace) {
        fontWorkspace.dismissError();
        return Unit.INSTANCE;
    }

    static final Unit FontManagerContent$lambda$34(final FontWorkspace fontWorkspace, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C106@5922L26,106@5911L97:FontManagerScreen.kt#z4vgs6");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-71694516, i, -1, "com.example.xie.workbench.fonts.FontManagerContent.<anonymous> (FontManagerScreen.kt:106)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, -178952730, "CC(remember):FontManagerScreen.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(fontWorkspace);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda26
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FontManagerScreenKt.FontManagerContent$lambda$34$lambda$33$lambda$32(fontWorkspace);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonKt.TextButton((Function0) objRememberedValue, TestTagKt.testTag(Modifier.INSTANCE, "font_name_conflict_confirm"), false, null, null, null, null, null, null, ComposableSingletons$FontManagerScreenKt.INSTANCE.getLambda$1929239881$app(), composer, 805306416, Videoio.CAP_PROP_XI_DEBOUNCE_T0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit FontManagerContent$lambda$34$lambda$33$lambda$32(FontWorkspace fontWorkspace) {
        fontWorkspace.dismissError();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:104:0x028c  */
    /* JADX WARN: Code duplicated, block: B:107:0x02db  */
    /* JADX WARN: Code duplicated, block: B:110:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:111:0x02f5  */
    /* JADX WARN: Code duplicated, block: B:114:0x0300  */
    /* JADX WARN: Code duplicated, block: B:115:0x0302  */
    /* JADX WARN: Code duplicated, block: B:120:0x0316  */
    /* JADX WARN: Code duplicated, block: B:123:0x0326  */
    /* JADX WARN: Code duplicated, block: B:124:0x032b  */
    /* JADX WARN: Code duplicated, block: B:127:0x0336  */
    /* JADX WARN: Code duplicated, block: B:128:0x0338  */
    /* JADX WARN: Code duplicated, block: B:135:0x034f  */
    /* JADX WARN: Code duplicated, block: B:138:0x037d  */
    /* JADX WARN: Code duplicated, block: B:143:0x03c5  */
    /* JADX WARN: Code duplicated, block: B:146:0x041b  */
    /* JADX WARN: Code duplicated, block: B:150:0x044f  */
    /* JADX WARN: Code duplicated, block: B:152:0x04b8  */
    /* JADX WARN: Code duplicated, block: B:155:0x04cd  */
    /* JADX WARN: Code duplicated, block: B:156:0x04dc  */
    /* JADX WARN: Code duplicated, block: B:158:0x04ef  */
    /* JADX WARN: Code duplicated, block: B:159:0x04fb  */
    /* JADX WARN: Code duplicated, block: B:164:0x0533  */
    /* JADX WARN: Code duplicated, block: B:168:0x05ac  */
    private static final void GlyphRecordingPage(final WorkbenchState workbenchState, final FontWorkspace fontWorkspace, final boolean z, Composer composer, final int i) {
        int i2;
        boolean z2;
        boolean zChanged;
        FontManagerScreenKt$GlyphRecordingPage$2$1 fontManagerScreenKt$GlyphRecordingPage$2$1;
        final Context context;
        Object objRememberedValue;
        final CoroutineScope coroutineScope;
        String id;
        boolean z3;
        boolean zChanged2;
        Object objRememberedValue2;
        final MutableState mutableState;
        String id2;
        boolean z4;
        boolean zChanged3;
        Object objRememberedValue3;
        Object objRememberedValue4;
        boolean zChangedInstance;
        Object objRememberedValue5;
        int i3;
        boolean z5;
        String str;
        final String strGlyphRecordingPage$lambda$40;
        ComposableLambda composableLambda;
        boolean zChanged4;
        Object objRememberedValue6;
        boolean zChangedInstance2;
        Object objRememberedValue7;
        workbenchState = workbenchState;
        final boolean z6 = z;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1732297528);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(GlyphRecordingPage)N(state,w,formula)111@6142L7,113@6308L44,114@6396L31,114@6371L56,115@6470L20,115@6445L45,116@6537L64,116@6512L89,117@6645L23,117@6620L48,118@6720L22,118@6689L53,119@6799L23,119@6768L54,120@6856L23,120@6827L52,121@6932L61,121@6884L109,122@7023L7,122@7041L24,123@7088L54,124@7169L46,125@7258L26,125@7233L51,126@7378L656,126@7305L729,133@8050L7217,133@8039L7228:FontManagerScreen.kt#z4vgs6");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(workbenchState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(fontWorkspace) ? 32 : 16;
        }
        if ((i & KyberEngine.KyberPolyBytes) == 0) {
            i2 |= composerStartRestartGroup.changed(z6) ? 256 : 128;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1732297528, i2, -1, "com.example.xie.workbench.fonts.GlyphRecordingPage (FontManagerScreen.kt:110)");
            }
            ProvidableCompositionLocal<NoteDemoStep> localNoteDemo = NoteDemoControlsKt.getLocalNoteDemo();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localNoteDemo);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final NoteDemoStep noteDemoStep = (NoteDemoStep) objConsume;
            if (noteDemoStep == null || noteDemoStep.getScene() != NoteDemoScene.FONT_MANAGER) {
                noteDemoStep = null;
            }
            final GlyphProject glyphProjectProject = fontWorkspace.project(z);
            boolean z7 = (!workbenchState.getCanManageFonts() || fontWorkspace.getBusy() || fontWorkspace.getCapturing()) ? false : true;
            String id3 = glyphProjectProject != null ? glyphProjectProject.getId() : null;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1709395892, "CC(remember):FontManagerScreen.kt#9igjgp");
            int i4 = i2 & 896;
            boolean zChanged5 = (i4 == 256) | composerStartRestartGroup.changed(id3);
            Object objRememberedValue8 = composerStartRestartGroup.rememberedValue();
            if (zChanged5 || objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue8 = new SaveFeedbackState();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
            }
            final SaveFeedbackState saveFeedbackState = (SaveFeedbackState) objRememberedValue8;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Object[] objArr = {Boolean.valueOf(z6)};
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1709398695, "CC(remember):FontManagerScreen.kt#9igjgp");
            Object objRememberedValue9 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue9 = new Function0() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda119
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final MutableState mutableState2 = (MutableState) RememberSaveableKt.rememberSaveable(objArr, (Function0) objRememberedValue9, composerStartRestartGroup, 48);
            Object[] objArr2 = {Boolean.valueOf(z6)};
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1709401052, "CC(remember):FontManagerScreen.kt#9igjgp");
            Object objRememberedValue10 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue10 = new Function0() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda129
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final MutableState mutableState3 = (MutableState) RememberSaveableKt.rememberSaveable(objArr2, (Function0) objRememberedValue10, composerStartRestartGroup, 48);
            Object[] objArr3 = {Boolean.valueOf(z6)};
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1709403240, "CC(remember):FontManagerScreen.kt#9igjgp");
            boolean zChangedInstance3 = composerStartRestartGroup.changedInstance(noteDemoStep);
            Object objRememberedValue11 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance3 || objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue11 = new Function0() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda130
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        NoteDemoStep noteDemoStep2 = noteDemoStep;
                        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Intrinsics.areEqual(noteDemoStep2 != null ? noteDemoStep2.getId() : null, "font_record_character") ? "人" : "", null, 2, null);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final MutableState mutableState4 = (MutableState) RememberSaveableKt.rememberSaveable(objArr3, (Function0) objRememberedValue11, composerStartRestartGroup, 0);
            Object[] objArr4 = {Boolean.valueOf(z6)};
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1709406655, "CC(remember):FontManagerScreen.kt#9igjgp");
            Object objRememberedValue12 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue12 = new Function0() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda131
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("未录入", null, 2, null);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue12);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final MutableState mutableState5 = (MutableState) RememberSaveableKt.rememberSaveable(objArr4, (Function0) objRememberedValue12, composerStartRestartGroup, 48);
            Object[] objArr5 = {Boolean.valueOf(z6), glyphProjectProject != null ? glyphProjectProject.getId() : null};
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1709409054, "CC(remember):FontManagerScreen.kt#9igjgp");
            Object objRememberedValue13 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue13 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue13 = new Function0() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SnapshotIntStateKt.mutableIntStateOf(0);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue13);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final MutableIntState mutableIntState = (MutableIntState) RememberSaveableKt.rememberSaveable(objArr5, (Function0) objRememberedValue13, composerStartRestartGroup, 48);
            Object[] objArr6 = {Boolean.valueOf(z6), glyphProjectProject != null ? glyphProjectProject.getId() : null};
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1709411583, "CC(remember):FontManagerScreen.kt#9igjgp");
            Object objRememberedValue14 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue14 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue14 = new Function0() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue14);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final MutableState mutableState6 = (MutableState) RememberSaveableKt.rememberSaveable(objArr6, (Function0) objRememberedValue14, composerStartRestartGroup, 48);
            Boolean boolValueOf = Boolean.valueOf(z6);
            String id4 = glyphProjectProject != null ? glyphProjectProject.getId() : null;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1709413407, "CC(remember):FontManagerScreen.kt#9igjgp");
            boolean zChangedInstance4 = composerStartRestartGroup.changedInstance(fontWorkspace);
            FontManagerScreenKt$GlyphRecordingPage$1$1 fontManagerScreenKt$GlyphRecordingPage$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance4) {
                z2 = z7;
            } else {
                z2 = z7;
                if (fontManagerScreenKt$GlyphRecordingPage$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                EffectsKt.LaunchedEffect(boolValueOf, id4, (Function2) fontManagerScreenKt$GlyphRecordingPage$1$1RememberedValue, composerStartRestartGroup, (i2 >> 6) & 14);
                Boolean boolValueOf2 = Boolean.valueOf(GlyphRecordingPage$lambda$60(mutableState6));
                Boolean boolValueOf3 = Boolean.valueOf(fontWorkspace.getBusy());
                Boolean boolValueOf4 = Boolean.valueOf(fontWorkspace.getCapturing());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1709415877, "CC(remember):FontManagerScreen.kt#9igjgp");
                zChanged = composerStartRestartGroup.changed(mutableState6) | composerStartRestartGroup.changedInstance(fontWorkspace);
                Object objRememberedValue15 = composerStartRestartGroup.rememberedValue();
                if (!zChanged || objRememberedValue15 == Composer.INSTANCE.getEmpty()) {
                    fontManagerScreenKt$GlyphRecordingPage$2$1 = new FontManagerScreenKt$GlyphRecordingPage$2$1(fontWorkspace, mutableState6, null);
                    composerStartRestartGroup.updateRememberedValue(fontManagerScreenKt$GlyphRecordingPage$2$1);
                } else {
                    fontManagerScreenKt$GlyphRecordingPage$2$1 = objRememberedValue15;
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                EffectsKt.LaunchedEffect(boolValueOf2, boolValueOf3, boolValueOf4, (Function2) fontManagerScreenKt$GlyphRecordingPage$2$1, composerStartRestartGroup, 0);
                ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume2 = composerStartRestartGroup.consume(localContext);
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
                if (glyphProjectProject != null) {
                    id = glyphProjectProject.getId();
                } else {
                    id = null;
                }
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1709420862, "CC(remember):FontManagerScreen.kt#9igjgp");
                if (i4 == 256) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                zChanged2 = composerStartRestartGroup.changed(id) | z3;
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                mutableState = (MutableState) objRememberedValue2;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (glyphProjectProject != null) {
                    id2 = glyphProjectProject.getId();
                } else {
                    id2 = null;
                }
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1709423446, "CC(remember):FontManagerScreen.kt#9igjgp");
                if (i4 == 256) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                zChanged3 = z4 | composerStartRestartGroup.changed(id2);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (zChanged3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                final MutableState mutableState7 = (MutableState) objRememberedValue3;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                Object[] objArr7 = {Boolean.valueOf(z)};
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1709426274, "CC(remember):FontManagerScreen.kt#9igjgp");
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = new Function0() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PrimitiveSnapshotStateKt.mutableFloatStateOf(0.2f);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                final MutableFloatState mutableFloatState = (MutableFloatState) RememberSaveableKt.rememberSaveable(objArr7, (Function0) objRememberedValue4, composerStartRestartGroup, 48);
                ActivityResultContracts.OpenDocument openDocument = new ActivityResultContracts.OpenDocument();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1709430744, "CC(remember):FontManagerScreen.kt#9igjgp");
                zChangedInstance = composerStartRestartGroup.changedInstance(coroutineScope) | composerStartRestartGroup.changedInstance(context) | composerStartRestartGroup.changed(mutableState) | composerStartRestartGroup.changedInstance(fontWorkspace);
                objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue5 = new Function1() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return FontManagerScreenKt.GlyphRecordingPage$lambda$75$lambda$74(coroutineScope, context, mutableState, fontWorkspace, (Uri) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                final ManagedActivityResultLauncher managedActivityResultLauncherRememberLauncherForActivityResult = ActivityResultRegistryKt.rememberLauncherForActivityResult(openDocument, (Function1) objRememberedValue5, composerStartRestartGroup, 0);
                final boolean z8 = z2;
                final NoteDemoStep noteDemoStep2 = noteDemoStep;
                Function3 function3 = new Function3() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return FontManagerScreenKt.GlyphRecordingPage$lambda$158(z, fontWorkspace, z8, mutableState2, glyphProjectProject, mutableFloatState, saveFeedbackState, mutableState5, mutableIntState, mutableState3, mutableState, mutableState6, noteDemoStep2, managedActivityResultLauncherRememberLauncherForActivityResult, mutableState7, workbenchState, mutableState4, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                };
                composerStartRestartGroup = composerStartRestartGroup;
                ComponentsKt.m8571ScrollPageuFdPcIQ(null, 0.0f, ComposableLambdaKt.rememberComposableLambda(1014271565, true, function3, composerStartRestartGroup, 54), composerStartRestartGroup, KyberEngine.KyberPolyBytes, 3);
                if (GlyphRecordingPage$lambda$60(mutableState6)) {
                    composerStartRestartGroup.startReplaceGroup(1460605347);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "206@15318L52,212@15740L595,208@15465L260,206@15289L1047");
                    Modifier modifierTestTag = TestTagKt.testTag(Modifier.INSTANCE, "glyph_capture_dialog");
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1709684220, "CC(remember):FontManagerScreen.kt#9igjgp");
                    zChangedInstance2 = composerStartRestartGroup.changedInstance(fontWorkspace) | composerStartRestartGroup.changed(mutableState6);
                    objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                    if (zChangedInstance2 || objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue7 = new Function0() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda6
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return FontManagerScreenKt.GlyphRecordingPage$lambda$160$lambda$159(fontWorkspace, mutableState6);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    str = "CC(remember):FontManagerScreen.kt#9igjgp";
                    z5 = true;
                    i3 = 54;
                    AndroidAlertDialog_androidKt.m2334AlertDialogOix01E0((Function0) objRememberedValue7, ComposableLambdaKt.rememberComposableLambda(-853428459, true, new Function2() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda120
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return FontManagerScreenKt.GlyphRecordingPage$lambda$166(fontWorkspace, mutableState6, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), modifierTestTag, null, null, ComposableSingletons$FontManagerScreenKt.INSTANCE.m8655getLambda$97404391$app(), ComposableLambdaKt.rememberComposableLambda(-982140198, true, new Function2() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda122
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return FontManagerScreenKt.GlyphRecordingPage$lambda$169(fontWorkspace, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), null, 0L, 0L, 0L, 0L, 0.0f, null, composerStartRestartGroup, 1769904, 0, 16280);
                    composerStartRestartGroup = composerStartRestartGroup;
                } else {
                    i3 = 54;
                    z5 = true;
                    str = "CC(remember):FontManagerScreen.kt#9igjgp";
                    composerStartRestartGroup.startReplaceGroup(1445405210);
                }
                composerStartRestartGroup.endReplaceGroup();
                strGlyphRecordingPage$lambda$40 = GlyphRecordingPage$lambda$40(mutableState2);
                if (strGlyphRecordingPage$lambda$40 == null) {
                    composerStartRestartGroup.startReplaceGroup(1461643877);
                    composerStartRestartGroup.endReplaceGroup();
                    z6 = z;
                } else {
                    composerStartRestartGroup.startReplaceGroup(1461643878);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "*216@16388L13,218@16703L209,219@16936L39,216@16408L102,216@16359L617");
                    if (Intrinsics.areEqual(strGlyphRecordingPage$lambda$40, "delete")) {
                        composerStartRestartGroup.startReplaceGroup(391514071);
                        composerStartRestartGroup.endReplaceGroup();
                        composableLambda = null;
                    } else {
                        composerStartRestartGroup.startReplaceGroup(-125917374);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "217@16554L124");
                        ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(1255383909, z5, new Function2() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda123
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return FontManagerScreenKt.GlyphRecordingPage$lambda$184$lambda$173(mutableState3, strGlyphRecordingPage$lambda$40, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composerStartRestartGroup, i3);
                        composerStartRestartGroup.endReplaceGroup();
                        composableLambda = composableLambdaRememberComposableLambda;
                    }
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -125922797, str);
                    zChanged4 = composerStartRestartGroup.changed(mutableState2);
                    objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                    if (zChanged4 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue6 = new Function0() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda124
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return FontManagerScreenKt.GlyphRecordingPage$lambda$184$lambda$175$lambda$174(mutableState2);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    boolean z9 = z5;
                    int i5 = i3;
                    z6 = z;
                    Composer composer2 = composerStartRestartGroup;
                    AndroidAlertDialog_androidKt.m2334AlertDialogOix01E0((Function0) objRememberedValue6, ComposableLambdaKt.rememberComposableLambda(-644385346, z9, new Function2() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda125
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return FontManagerScreenKt.GlyphRecordingPage$lambda$184$lambda$179(strGlyphRecordingPage$lambda$40, fontWorkspace, z, mutableState3, mutableState2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, i5), null, ComposableLambdaKt.rememberComposableLambda(1720080124, z9, new Function2() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda126
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return FontManagerScreenKt.GlyphRecordingPage$lambda$184$lambda$182(mutableState2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, i5), null, ComposableLambdaKt.rememberComposableLambda(-210421702, z9, new Function2() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda127
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return FontManagerScreenKt.GlyphRecordingPage$lambda$184$lambda$183(strGlyphRecordingPage$lambda$40, glyphProjectProject, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, i5), composableLambda, null, 0L, 0L, 0L, 0L, 0.0f, null, composer2, 199728, 0, 16276);
                    composerStartRestartGroup = composer2;
                    Unit unit = Unit.INSTANCE;
                    composerStartRestartGroup.endReplaceGroup();
                    Unit unit2 = Unit.INSTANCE;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            fontManagerScreenKt$GlyphRecordingPage$1$1RememberedValue = new FontManagerScreenKt$GlyphRecordingPage$1$1(fontWorkspace, null);
            composerStartRestartGroup.updateRememberedValue(fontManagerScreenKt$GlyphRecordingPage$1$1RememberedValue);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            EffectsKt.LaunchedEffect(boolValueOf, id4, (Function2) fontManagerScreenKt$GlyphRecordingPage$1$1RememberedValue, composerStartRestartGroup, (i2 >> 6) & 14);
            Boolean boolValueOf5 = Boolean.valueOf(GlyphRecordingPage$lambda$60(mutableState6));
            Boolean boolValueOf6 = Boolean.valueOf(fontWorkspace.getBusy());
            Boolean boolValueOf7 = Boolean.valueOf(fontWorkspace.getCapturing());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1709415877, "CC(remember):FontManagerScreen.kt#9igjgp");
            zChanged = composerStartRestartGroup.changed(mutableState6) | composerStartRestartGroup.changedInstance(fontWorkspace);
            Object objRememberedValue16 = composerStartRestartGroup.rememberedValue();
            if (zChanged) {
                fontManagerScreenKt$GlyphRecordingPage$2$1 = new FontManagerScreenKt$GlyphRecordingPage$2$1(fontWorkspace, mutableState6, null);
                composerStartRestartGroup.updateRememberedValue(fontManagerScreenKt$GlyphRecordingPage$2$1);
            } else {
                fontManagerScreenKt$GlyphRecordingPage$2$1 = new FontManagerScreenKt$GlyphRecordingPage$2$1(fontWorkspace, mutableState6, null);
                composerStartRestartGroup.updateRememberedValue(fontManagerScreenKt$GlyphRecordingPage$2$1);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            EffectsKt.LaunchedEffect(boolValueOf5, boolValueOf6, boolValueOf7, (Function2) fontManagerScreenKt$GlyphRecordingPage$2$1, composerStartRestartGroup, 0);
            ProvidableCompositionLocal<Context> localContext2 = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume3 = composerStartRestartGroup.consume(localContext2);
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
            if (glyphProjectProject != null) {
                id = glyphProjectProject.getId();
            } else {
                id = null;
            }
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1709420862, "CC(remember):FontManagerScreen.kt#9igjgp");
            if (i4 == 256) {
                z3 = true;
            } else {
                z3 = false;
            }
            zChanged2 = composerStartRestartGroup.changed(id) | z3;
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChanged2) {
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            } else {
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            mutableState = (MutableState) objRememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (glyphProjectProject != null) {
                id2 = glyphProjectProject.getId();
            } else {
                id2 = null;
            }
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1709423446, "CC(remember):FontManagerScreen.kt#9igjgp");
            if (i4 == 256) {
                z4 = true;
            } else {
                z4 = false;
            }
            zChanged3 = z4 | composerStartRestartGroup.changed(id2);
            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChanged3) {
                objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            } else {
                objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            final MutableState mutableState8 = (MutableState) objRememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Object[] objArr8 = {Boolean.valueOf(z)};
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1709426274, "CC(remember):FontManagerScreen.kt#9igjgp");
            objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = new Function0() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PrimitiveSnapshotStateKt.mutableFloatStateOf(0.2f);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final MutableFloatState mutableFloatState2 = (MutableFloatState) RememberSaveableKt.rememberSaveable(objArr8, (Function0) objRememberedValue4, composerStartRestartGroup, 48);
            ActivityResultContracts.OpenDocument openDocument2 = new ActivityResultContracts.OpenDocument();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1709430744, "CC(remember):FontManagerScreen.kt#9igjgp");
            zChangedInstance = composerStartRestartGroup.changedInstance(coroutineScope) | composerStartRestartGroup.changedInstance(context) | composerStartRestartGroup.changed(mutableState) | composerStartRestartGroup.changedInstance(fontWorkspace);
            objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance) {
                objRememberedValue5 = new Function1() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FontManagerScreenKt.GlyphRecordingPage$lambda$75$lambda$74(coroutineScope, context, mutableState, fontWorkspace, (Uri) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            } else {
                objRememberedValue5 = new Function1() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FontManagerScreenKt.GlyphRecordingPage$lambda$75$lambda$74(coroutineScope, context, mutableState, fontWorkspace, (Uri) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final ManagedActivityResultLauncher managedActivityResultLauncherRememberLauncherForActivityResult2 = ActivityResultRegistryKt.rememberLauncherForActivityResult(openDocument2, (Function1) objRememberedValue5, composerStartRestartGroup, 0);
            final boolean z10 = z2;
            final NoteDemoStep noteDemoStep3 = noteDemoStep;
            Function3 function4 = new Function3() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return FontManagerScreenKt.GlyphRecordingPage$lambda$158(z, fontWorkspace, z10, mutableState2, glyphProjectProject, mutableFloatState2, saveFeedbackState, mutableState5, mutableIntState, mutableState3, mutableState, mutableState6, noteDemoStep3, managedActivityResultLauncherRememberLauncherForActivityResult2, mutableState8, workbenchState, mutableState4, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            };
            composerStartRestartGroup = composerStartRestartGroup;
            ComponentsKt.m8571ScrollPageuFdPcIQ(null, 0.0f, ComposableLambdaKt.rememberComposableLambda(1014271565, true, function4, composerStartRestartGroup, 54), composerStartRestartGroup, KyberEngine.KyberPolyBytes, 3);
            if (GlyphRecordingPage$lambda$60(mutableState6)) {
                composerStartRestartGroup.startReplaceGroup(1460605347);
                ComposerKt.sourceInformation(composerStartRestartGroup, "206@15318L52,212@15740L595,208@15465L260,206@15289L1047");
                Modifier modifierTestTag2 = TestTagKt.testTag(Modifier.INSTANCE, "glyph_capture_dialog");
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1709684220, "CC(remember):FontManagerScreen.kt#9igjgp");
                zChangedInstance2 = composerStartRestartGroup.changedInstance(fontWorkspace) | composerStartRestartGroup.changed(mutableState6);
                objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance2) {
                    objRememberedValue7 = new Function0() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FontManagerScreenKt.GlyphRecordingPage$lambda$160$lambda$159(fontWorkspace, mutableState6);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                } else {
                    objRememberedValue7 = new Function0() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FontManagerScreenKt.GlyphRecordingPage$lambda$160$lambda$159(fontWorkspace, mutableState6);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                str = "CC(remember):FontManagerScreen.kt#9igjgp";
                z5 = true;
                i3 = 54;
                AndroidAlertDialog_androidKt.m2334AlertDialogOix01E0((Function0) objRememberedValue7, ComposableLambdaKt.rememberComposableLambda(-853428459, true, new Function2() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda120
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return FontManagerScreenKt.GlyphRecordingPage$lambda$166(fontWorkspace, mutableState6, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), modifierTestTag2, null, null, ComposableSingletons$FontManagerScreenKt.INSTANCE.m8655getLambda$97404391$app(), ComposableLambdaKt.rememberComposableLambda(-982140198, true, new Function2() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda122
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return FontManagerScreenKt.GlyphRecordingPage$lambda$169(fontWorkspace, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), null, 0L, 0L, 0L, 0L, 0.0f, null, composerStartRestartGroup, 1769904, 0, 16280);
                composerStartRestartGroup = composerStartRestartGroup;
            } else {
                i3 = 54;
                z5 = true;
                str = "CC(remember):FontManagerScreen.kt#9igjgp";
                composerStartRestartGroup.startReplaceGroup(1445405210);
            }
            composerStartRestartGroup.endReplaceGroup();
            strGlyphRecordingPage$lambda$40 = GlyphRecordingPage$lambda$40(mutableState2);
            if (strGlyphRecordingPage$lambda$40 == null) {
                composerStartRestartGroup.startReplaceGroup(1461643877);
                composerStartRestartGroup.endReplaceGroup();
                z6 = z;
            } else {
                composerStartRestartGroup.startReplaceGroup(1461643878);
                ComposerKt.sourceInformation(composerStartRestartGroup, "*216@16388L13,218@16703L209,219@16936L39,216@16408L102,216@16359L617");
                if (Intrinsics.areEqual(strGlyphRecordingPage$lambda$40, "delete")) {
                    composerStartRestartGroup.startReplaceGroup(391514071);
                    composerStartRestartGroup.endReplaceGroup();
                    composableLambda = null;
                } else {
                    composerStartRestartGroup.startReplaceGroup(-125917374);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "217@16554L124");
                    ComposableLambda composableLambdaRememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(1255383909, z5, new Function2() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda123
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return FontManagerScreenKt.GlyphRecordingPage$lambda$184$lambda$173(mutableState3, strGlyphRecordingPage$lambda$40, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, i3);
                    composerStartRestartGroup.endReplaceGroup();
                    composableLambda = composableLambdaRememberComposableLambda2;
                }
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -125922797, str);
                zChanged4 = composerStartRestartGroup.changed(mutableState2);
                objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                if (zChanged4) {
                    objRememberedValue6 = new Function0() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda124
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FontManagerScreenKt.GlyphRecordingPage$lambda$184$lambda$175$lambda$174(mutableState2);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                } else {
                    objRememberedValue6 = new Function0() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda124
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FontManagerScreenKt.GlyphRecordingPage$lambda$184$lambda$175$lambda$174(mutableState2);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                boolean z11 = z5;
                int i6 = i3;
                z6 = z;
                Composer composer3 = composerStartRestartGroup;
                AndroidAlertDialog_androidKt.m2334AlertDialogOix01E0((Function0) objRememberedValue6, ComposableLambdaKt.rememberComposableLambda(-644385346, z11, new Function2() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda125
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return FontManagerScreenKt.GlyphRecordingPage$lambda$184$lambda$179(strGlyphRecordingPage$lambda$40, fontWorkspace, z, mutableState3, mutableState2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, i6), null, ComposableLambdaKt.rememberComposableLambda(1720080124, z11, new Function2() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda126
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return FontManagerScreenKt.GlyphRecordingPage$lambda$184$lambda$182(mutableState2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, i6), null, ComposableLambdaKt.rememberComposableLambda(-210421702, z11, new Function2() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda127
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return FontManagerScreenKt.GlyphRecordingPage$lambda$184$lambda$183(strGlyphRecordingPage$lambda$40, glyphProjectProject, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, i6), composableLambda, null, 0L, 0L, 0L, 0L, 0.0f, null, composer3, 199728, 0, 16276);
                composerStartRestartGroup = composer3;
                Unit unit3 = Unit.INSTANCE;
                composerStartRestartGroup.endReplaceGroup();
                Unit unit4 = Unit.INSTANCE;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda128
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FontManagerScreenKt.GlyphRecordingPage$lambda$185(workbenchState, fontWorkspace, z6, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final String GlyphRecordingPage$lambda$40(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final String GlyphRecordingPage$lambda$44(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final String GlyphRecordingPage$lambda$48(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final String GlyphRecordingPage$lambda$52(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final int GlyphRecordingPage$lambda$56(MutableIntState mutableIntState) {
        return mutableIntState.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean GlyphRecordingPage$lambda$60(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void GlyphRecordingPage$lambda$61(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final Bitmap GlyphRecordingPage$lambda$65(MutableState<Bitmap> mutableState) {
        return mutableState.getValue();
    }

    private static final boolean GlyphRecordingPage$lambda$68(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void GlyphRecordingPage$lambda$69(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final float GlyphRecordingPage$lambda$72(MutableFloatState mutableFloatState) {
        return mutableFloatState.getFloatValue();
    }

    static final Unit GlyphRecordingPage$lambda$75$lambda$74(CoroutineScope coroutineScope, Context context, MutableState mutableState, FontWorkspace fontWorkspace, Uri uri) {
        if (uri != null) {
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new FontManagerScreenKt$GlyphRecordingPage$imagePicker$1$1$1(context, uri, mutableState, fontWorkspace, null), 3, null);
        }
        return Unit.INSTANCE;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 42121. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    static final kotlin.Unit GlyphRecordingPage$lambda$158(boolean r65, com.example.xie.workbench.fonts.FontWorkspace r66, boolean r67, androidx.compose.runtime.MutableState r68, com.example.xie.workbench.fonts.GlyphProject r69, androidx.compose.runtime.MutableFloatState r70, com.example.xie.workbench.SaveFeedbackState r71, androidx.compose.runtime.MutableState r72, androidx.compose.runtime.MutableIntState r73, androidx.compose.runtime.MutableState r74, androidx.compose.runtime.MutableState r75, androidx.compose.runtime.MutableState r76, com.example.xie.workbench.NoteDemoStep r77, androidx.activity.compose.ManagedActivityResultLauncher r78, androidx.compose.runtime.MutableState r79, com.example.xie.workbench.WorkbenchState r80, androidx.compose.runtime.MutableState r81, androidx.compose.foundation.layout.ColumnScope r82, androidx.compose.runtime.Composer r83, int r84) {
        /*
            Method dump skipped, instruction units count: 4212
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.fonts.FontManagerScreenKt.GlyphRecordingPage$lambda$158(boolean, com.example.xie.workbench.fonts.FontWorkspace, boolean, androidx.compose.runtime.MutableState, com.example.xie.workbench.fonts.GlyphProject, androidx.compose.runtime.MutableFloatState, com.example.xie.workbench.SaveFeedbackState, androidx.compose.runtime.MutableState, androidx.compose.runtime.MutableIntState, androidx.compose.runtime.MutableState, androidx.compose.runtime.MutableState, androidx.compose.runtime.MutableState, com.example.xie.workbench.NoteDemoStep, androidx.activity.compose.ManagedActivityResultLauncher, androidx.compose.runtime.MutableState, com.example.xie.workbench.WorkbenchState, androidx.compose.runtime.MutableState, androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    static final Unit GlyphRecordingPage$lambda$158$lambda$95$lambda$77$lambda$76(FontWorkspace fontWorkspace, MutableIntState mutableIntState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        fontWorkspace.setFormulaType(it);
        mutableIntState.setIntValue(0);
        return Unit.INSTANCE;
    }

    static final Unit GlyphRecordingPage$lambda$158$lambda$95$lambda$81$lambda$80(FontWorkspace fontWorkspace, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (Intrinsics.areEqual(it, "跟随创作字体")) {
            it = "";
        }
        fontWorkspace.chooseFormulaFont(it);
        return Unit.INSTANCE;
    }

    static final Unit GlyphRecordingPage$lambda$158$lambda$95$lambda$87$lambda$86(FontWorkspace fontWorkspace, String name) {
        Object next;
        Intrinsics.checkNotNullParameter(name, "name");
        Iterator<T> it = fontWorkspace.getProjects().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            GlyphProject glyphProject = (GlyphProject) next;
            if (glyphProject.getFormula() && Intrinsics.areEqual(glyphProject.getName(), name)) {
                break;
            }
        }
        GlyphProject glyphProject2 = (GlyphProject) next;
        if (glyphProject2 != null) {
            fontWorkspace.openProject(glyphProject2.getId());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: GlyphRecordingPage$lambda$158$lambda$95$lambda$94$lambda$89$lambda$88 */
    static final Unit m281xe20f0dc3(MutableState mutableState, MutableState mutableState2) {
        mutableState.setValue("");
        mutableState2.setValue("create");
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: GlyphRecordingPage$lambda$158$lambda$95$lambda$94$lambda$91$lambda$90 */
    static final Unit m282x429b1d31(GlyphProject glyphProject, MutableState mutableState, MutableState mutableState2) {
        String name = glyphProject != null ? glyphProject.getName() : null;
        if (name == null) {
            name = "";
        }
        mutableState.setValue(name);
        mutableState2.setValue("rename");
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: GlyphRecordingPage$lambda$158$lambda$95$lambda$94$lambda$93$lambda$92 */
    static final Unit m283x6c6482b5(MutableState mutableState) {
        mutableState.setValue("delete");
        return Unit.INSTANCE;
    }

    static final Unit GlyphRecordingPage$lambda$158$lambda$97$lambda$96(MutableState mutableState) {
        mutableState.setValue("delete");
        return Unit.INSTANCE;
    }

    static final Unit GlyphRecordingPage$lambda$158$lambda$113(final FontWorkspace fontWorkspace, boolean z, final MutableState mutableState, final boolean z2, final NoteDemoStep noteDemoStep, final MutableState mutableState2, final ManagedActivityResultLauncher managedActivityResultLauncher, final MutableState mutableState3, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C151@9640L35,151@9588L1630:FontManagerScreen.kt#z4vgs6");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1076538151, i, -1, "com.example.xie.workbench.fonts.GlyphRecordingPage.<anonymous>.<anonymous> (FontManagerScreen.kt:151)");
            }
            Modifier modifierNoteDemoTarget = NoteDemoControlsKt.noteDemoTarget(TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "record_tools"), "font_record_tools", composer, 54);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(8.0f));
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_4, centerVertically, composer, 54);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierNoteDemoTarget);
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
            ComposerKt.sourceInformationMarkerStart(composer, -2069242024, "C152@9833L21,152@9792L465,157@10278L922:FontManagerScreen.kt#z4vgs6");
            Modifier modifierHorizontalScroll$default = ScrollKt.horizontalScroll$default(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), ScrollKt.rememberScrollState(0, composer, 0, 1), false, null, false, 14, null);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_5 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(8.0f));
            Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_5, centerVertically2, composer, 54);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, modifierHorizontalScroll$default);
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
            Updater.m4644setimpl(composerM4636constructorimpl2, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(composerM4636constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(composerM4636constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(composerM4636constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(composerM4636constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -958971183, "C153@9976L42,154@10054L44,154@10043L126,155@10194L41:FontManagerScreen.kt#z4vgs6");
            GlyphToolButton(fontWorkspace, GlyphTool.Hand, z, null, composer, 48, 8);
            ComposerKt.sourceInformationMarkerStart(composer, 384709723, "CC(remember):FontManagerScreen.kt#9igjgp");
            boolean zChanged = composer.changed(mutableState) | composer.changedInstance(fontWorkspace) | composer.changed(z2);
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda71
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FontManagerScreenKt.m272x5a5e0c3(fontWorkspace, z2, mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonKt.TextButton((Function0) objRememberedValue, TestTagKt.testTag(Modifier.INSTANCE, "glyph_scan_capture"), z, null, null, null, null, null, null, ComposableSingletons$FontManagerScreenKt.INSTANCE.m8654getLambda$864465812$app(), composer, 805306416, 504);
            GlyphToolButton(fontWorkspace, GlyphTool.Pen, z, null, composer, 48, 8);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer, companion);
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
            Updater.m4644setimpl(composerM4636constructorimpl3, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(composerM4636constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(composerM4636constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(composerM4636constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(composerM4636constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -1411437045, "C158@10318L100,158@10473L192,158@10307L358,162@10772L22,162@10795L383,162@10690L488:FontManagerScreen.kt#z4vgs6");
            ComposerKt.sourceInformationMarkerStart(composer, -738267307, "CC(remember):FontManagerScreen.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(noteDemoStep) | composer.changed(mutableState2) | composer.changedInstance(managedActivityResultLauncher) | composer.changed(mutableState3);
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda72
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FontManagerScreenKt.m273x3502c471(noteDemoStep, managedActivityResultLauncher, mutableState2, mutableState3);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonKt.TextButton((Function0) objRememberedValue2, TestTagKt.testTag(Modifier.INSTANCE, "glyph_background"), z, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(801402894, true, new Function3() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda73
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return FontManagerScreenKt.m274x9c1af549(mutableState2, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer, 54), composer, 805306416, 504);
            boolean z3 = GlyphRecordingPage$lambda$65(mutableState2) != null && GlyphRecordingPage$lambda$68(mutableState3) && z;
            ComposerKt.sourceInformationMarkerStart(composer, -738252857, "CC(remember):FontManagerScreen.kt#9igjgp");
            boolean zChanged2 = composer.changed(mutableState3);
            Object objRememberedValue3 = composer.rememberedValue();
            if (zChanged2 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function0() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda74
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FontManagerScreenKt.m275x4c17b491(mutableState3);
                    }
                };
                composer.updateRememberedValue(objRememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            AndroidMenu_androidKt.m2337DropdownMenuIlH_yew(z3, (Function0) objRememberedValue3, null, 0L, null, null, null, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-1600147850, true, new Function3() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda75
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return FontManagerScreenKt.m276x9c1af565(mutableState3, managedActivityResultLauncher, mutableState2, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer, 54), composer, 0, 48, 2044);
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

    /* JADX INFO: renamed from: GlyphRecordingPage$lambda$158$lambda$113$lambda$112$lambda$100$lambda$99$lambda$98 */
    static final Unit m272x5a5e0c3(FontWorkspace fontWorkspace, boolean z, MutableState mutableState) {
        GlyphRecordingPage$lambda$61(mutableState, true);
        FontWorkspace.startCapture$default(fontWorkspace, z, false, 2, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: GlyphRecordingPage$lambda$158$lambda$113$lambda$112$lambda$111$lambda$102$lambda$101 */
    static final Unit m273x3502c471(NoteDemoStep noteDemoStep, ManagedActivityResultLauncher managedActivityResultLauncher, MutableState mutableState, MutableState mutableState2) {
        if (noteDemoStep == null) {
            if (GlyphRecordingPage$lambda$65(mutableState) == null) {
                managedActivityResultLauncher.launch(new String[]{"image/*"});
            } else {
                GlyphRecordingPage$lambda$69(mutableState2, true);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: GlyphRecordingPage$lambda$158$lambda$113$lambda$112$lambda$111$lambda$103 */
    static final Unit m274x9c1af549(MutableState mutableState, RowScope TextButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
        ComposerKt.sourceInformation(composer, "C159@10503L40:FontManagerScreen.kt#z4vgs6");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(801402894, i, -1, "com.example.xie.workbench.fonts.GlyphRecordingPage.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (FontManagerScreen.kt:159)");
            }
            LocalizedUiKt.m8673UiTextIbK3jfQ(GlyphRecordingPage$lambda$65(mutableState) == null ? "添加背景" : "背景", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composer, 0, 0, 262142);
            if (GlyphRecordingPage$lambda$65(mutableState) != null) {
                composer.startReplaceGroup(1349039005);
                ComposerKt.sourceInformation(composer, "160@10592L47");
                ComponentsKt.m8572Symbolcf5BqRc(Glyph.CHEVRON_DOWN, SizeKt.m1493size3ABfNKs(Modifier.INSTANCE, C1364Dp.m8149constructorimpl(16.0f)), 0L, null, composer, 54, 12);
            } else {
                composer.startReplaceGroup(-1139973516);
            }
            composer.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: GlyphRecordingPage$lambda$158$lambda$113$lambda$112$lambda$111$lambda$105$lambda$104 */
    static final Unit m275x4c17b491(MutableState mutableState) {
        GlyphRecordingPage$lambda$69(mutableState, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: GlyphRecordingPage$lambda$158$lambda$113$lambda$112$lambda$111$lambda$110 */
    static final Unit m276x9c1af565(final MutableState mutableState, final ManagedActivityResultLauncher managedActivityResultLauncher, final MutableState mutableState2, ColumnScope DropdownMenu, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(DropdownMenu, "$this$DropdownMenu");
        ComposerKt.sourceInformation(composer, "C163@10870L61,163@10825L161,164@11060L38,164@11015L137:FontManagerScreen.kt#z4vgs6");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1600147850, i, -1, "com.example.xie.workbench.fonts.GlyphRecordingPage.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (FontManagerScreen.kt:163)");
            }
            Function2<Composer, Integer, Unit> function2M8639getLambda$1090658138$app = ComposableSingletons$FontManagerScreenKt.INSTANCE.m8639getLambda$1090658138$app();
            ComposerKt.sourceInformationMarkerStart(composer, -143789421, "CC(remember):FontManagerScreen.kt#9igjgp");
            boolean zChanged = composer.changed(mutableState) | composer.changedInstance(managedActivityResultLauncher);
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda91
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FontManagerScreenKt.m277x4baf4e44(managedActivityResultLauncher, mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            AndroidMenu_androidKt.DropdownMenuItem(function2M8639getLambda$1090658138$app, (Function0) objRememberedValue, TestTagKt.testTag(Modifier.INSTANCE, "glyph_replace_background"), null, null, false, null, null, null, composer, 390, 504);
            Function2<Composer, Integer, Unit> lambda$1852744015$app = ComposableSingletons$FontManagerScreenKt.INSTANCE.getLambda$1852744015$app();
            ComposerKt.sourceInformationMarkerStart(composer, -143783364, "CC(remember):FontManagerScreen.kt#9igjgp");
            boolean zChanged2 = composer.changed(mutableState) | composer.changed(mutableState2);
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda92
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FontManagerScreenKt.m278x5b129904(mutableState, mutableState2);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            AndroidMenu_androidKt.DropdownMenuItem(lambda$1852744015$app, (Function0) objRememberedValue2, TestTagKt.testTag(Modifier.INSTANCE, "glyph_remove_background"), null, null, false, null, null, null, composer, 390, 504);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: GlyphRecordingPage$lambda$158$lambda$113$lambda$112$lambda$111$lambda$110$lambda$107$lambda$106 */
    static final Unit m277x4baf4e44(ManagedActivityResultLauncher managedActivityResultLauncher, MutableState mutableState) {
        GlyphRecordingPage$lambda$69(mutableState, false);
        managedActivityResultLauncher.launch(new String[]{"image/*"});
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: GlyphRecordingPage$lambda$158$lambda$113$lambda$112$lambda$111$lambda$110$lambda$109$lambda$108 */
    static final Unit m278x5b129904(MutableState mutableState, MutableState mutableState2) {
        GlyphRecordingPage$lambda$69(mutableState, false);
        mutableState2.setValue(null);
        return Unit.INSTANCE;
    }

    static final Unit GlyphRecordingPage$lambda$158$lambda$115$lambda$114(MutableFloatState mutableFloatState, float f) {
        mutableFloatState.setFloatValue(f);
        return Unit.INSTANCE;
    }

    static final Unit GlyphRecordingPage$lambda$158$lambda$117$lambda$116(SemanticsPropertyReceiver semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        SemanticsPropertiesKt.setContentDescription(semantics, UiRuntime.INSTANCE.text("背景明暗度"));
        return Unit.INSTANCE;
    }

    static final Unit GlyphRecordingPage$lambda$158$lambda$123(boolean z, final FontWorkspace fontWorkspace, final boolean z2, final WorkbenchState workbenchState, final SaveFeedbackState saveFeedbackState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C172@11534L42,172@11521L415:FontManagerScreen.kt#z4vgs6");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-4285044, i, -1, "com.example.xie.workbench.fonts.GlyphRecordingPage.<anonymous>.<anonymous> (FontManagerScreen.kt:172)");
            }
            Modifier modifierNoteDemoTarget = NoteDemoControlsKt.noteDemoTarget(Modifier.INSTANCE, "font_record_save_actions", composer, 54);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(8.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_4, Alignment.INSTANCE.getTop(), composer, 6);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierNoteDemoTarget);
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
            ComposerKt.sourceInformationMarkerStart(composer, 902387909, "C173@11730L72,173@11644L158,174@11901L21,174@11819L103:FontManagerScreen.kt#z4vgs6");
            Modifier modifierTestTag = TestTagKt.testTag(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), "save_recorded_font");
            ComposerKt.sourceInformationMarkerStart(composer, -1356361488, "CC(remember):FontManagerScreen.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(fontWorkspace) | composer.changed(z2) | composer.changedInstance(workbenchState) | composer.changed(saveFeedbackState);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda76
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FontManagerScreenKt.m279x3c826f05(fontWorkspace, z2, workbenchState, saveFeedbackState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.PrimaryButton("保存", modifierTestTag, z, null, (Function0) objRememberedValue, composer, 6, 8);
            Modifier modifierTestTag2 = TestTagKt.testTag(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), "glyph_complete");
            ComposerKt.sourceInformationMarkerStart(composer, -1356356067, "CC(remember):FontManagerScreen.kt#9igjgp");
            boolean zChangedInstance2 = composer.changedInstance(fontWorkspace) | composer.changed(z2);
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda78
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FontManagerScreenKt.m280xed784aa5(fontWorkspace, z2);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.PrimaryButton("继续", modifierTestTag2, z, null, (Function0) objRememberedValue2, composer, 6, 8);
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

    /* JADX INFO: renamed from: GlyphRecordingPage$lambda$158$lambda$123$lambda$122$lambda$119$lambda$118 */
    static final Unit m279x3c826f05(FontWorkspace fontWorkspace, boolean z, WorkbenchState workbenchState, SaveFeedbackState saveFeedbackState) {
        FontWorkspace.save$default(fontWorkspace, z, false, workbenchState.settingsSaveResult$app(saveFeedbackState.begin()), 2, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: GlyphRecordingPage$lambda$158$lambda$123$lambda$122$lambda$121$lambda$120 */
    static final Unit m280xed784aa5(FontWorkspace fontWorkspace, boolean z) {
        fontWorkspace.complete(z);
        return Unit.INSTANCE;
    }

    static final Unit GlyphRecordingPage$lambda$158$lambda$128$lambda$125$lambda$124(FontWorkspace fontWorkspace, boolean z) {
        fontWorkspace.undo(z);
        return Unit.INSTANCE;
    }

    static final Unit GlyphRecordingPage$lambda$158$lambda$128$lambda$127$lambda$126(FontWorkspace fontWorkspace, boolean z) {
        fontWorkspace.setStrokes(z, CollectionsKt.emptyList());
        return Unit.INSTANCE;
    }

    static final Unit GlyphRecordingPage$lambda$158$lambda$130$lambda$129(MutableState mutableState, MutableIntState mutableIntState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        mutableIntState.setIntValue(0);
        return Unit.INSTANCE;
    }

    static final Unit GlyphRecordingPage$lambda$158$lambda$136$lambda$135(String str, int i, final FontWorkspace fontWorkspace, final boolean z, final boolean z2, LazyGridScope LazyVerticalGrid) {
        Intrinsics.checkNotNullParameter(LazyVerticalGrid, "$this$LazyVerticalGrid");
        final List<Character> list = StringsKt.toList(StringsKt.take(StringsKt.drop(str, i * 48), 48));
        final Function1 function1 = new Function1() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda13
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Character.valueOf(((Character) obj).charValue());
            }
        };
        final C2028xcdc289c c2028xcdc289c = new Function1() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$GlyphRecordingPage$lambda$158$lambda$136$lambda$135$$inlined$items$default$1
            @Override // kotlin.jvm.functions.Function1
            public final Void invoke(Character ch) {
                return null;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke((Character) obj);
            }
        };
        LazyVerticalGrid.items(list.size(), new Function1<Integer, Object>() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$GlyphRecordingPage$lambda$158$lambda$136$lambda$135$$inlined$items$default$2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i2) {
                return function1.invoke(list.get(i2));
            }
        }, null, new Function1<Integer, Object>() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$GlyphRecordingPage$lambda$158$lambda$136$lambda$135$$inlined$items$default$4
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i2) {
                return c2028xcdc289c.invoke(list.get(i2));
            }
        }, ComposableLambdaKt.composableLambdaInstance(-1117249557, true, new Function4<LazyGridItemScope, Integer, Composer, Integer, Unit>() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$GlyphRecordingPage$lambda$158$lambda$136$lambda$135$$inlined$items$default$5
            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(LazyGridItemScope lazyGridItemScope, Integer num, Composer composer, Integer num2) {
                invoke(lazyGridItemScope, num.intValue(), composer, num2.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(LazyGridItemScope lazyGridItemScope, int i2, Composer composer, int i3) {
                int i4;
                ComposerKt.sourceInformation(composer, "CN(it)539@23988L22:LazyGridDsl.kt#7791vq");
                if ((i3 & 6) == 0) {
                    i4 = i3 | (composer.changed(lazyGridItemScope) ? 4 : 2);
                } else {
                    i4 = i3;
                }
                if ((i3 & 48) == 0) {
                    i4 |= composer.changed(i2) ? 32 : 16;
                }
                if (!composer.shouldExecute((i4 & 147) != 146, i4 & 1)) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1117249557, i4, -1, "androidx.compose.foundation.lazy.grid.items.<anonymous> (LazyGridDsl.kt:539)");
                }
                final char cCharValue = ((Character) list.get(i2)).charValue();
                composer.startReplaceGroup(1361549502);
                ComposerKt.sourceInformation(composer, "CN(c)*187@13172L30,187@13303L36,187@13157L182:FontManagerScreen.kt#z4vgs6");
                Modifier modifierTestTag = TestTagKt.testTag(SizeKt.m1481heightInVpY3zN4$default(Modifier.INSTANCE, C1364Dp.m8149constructorimpl(48.0f), 0.0f, 2, null), "root_" + cCharValue);
                PaddingValues paddingValuesM1440PaddingValues0680j_4 = PaddingKt.m1440PaddingValues0680j_4(C1364Dp.m8149constructorimpl(0.0f));
                ComposerKt.sourceInformationMarkerStart(composer, 1567941933, "CC(remember):FontManagerScreen.kt#9igjgp");
                boolean zChangedInstance = composer.changedInstance(fontWorkspace) | composer.changed(z) | composer.changed(cCharValue);
                Object objRememberedValue = composer.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    final FontWorkspace fontWorkspace2 = fontWorkspace;
                    final boolean z3 = z;
                    objRememberedValue = (Function0) new Function0<Unit>() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$GlyphRecordingPage$3$9$1$2$1$1
                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            fontWorkspace2.selectCharacter(z3, cCharValue);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                ButtonKt.OutlinedButton((Function0) objRememberedValue, modifierTestTag, z2, null, null, null, null, paddingValuesM1440PaddingValues0680j_4, null, ComposableLambdaKt.rememberComposableLambda(-1875691075, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$GlyphRecordingPage$3$9$1$2$2
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                        invoke(rowScope, composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(RowScope OutlinedButton, Composer composer2, int i5) {
                        Intrinsics.checkNotNullParameter(OutlinedButton, "$this$OutlinedButton");
                        ComposerKt.sourceInformation(composer2, "C187@13304L34:FontManagerScreen.kt#z4vgs6");
                        if (!composer2.shouldExecute((i5 & 17) != 16, i5 & 1)) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1875691075, i5, -1, "com.example.xie.workbench.fonts.GlyphRecordingPage.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (FontManagerScreen.kt:187)");
                        }
                        LocalizedUiKt.m8673UiTextIbK3jfQ(String.valueOf(cCharValue), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composer2, 0, 12582912, 131070);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer, 54), composer, 817889280, 376);
                composer.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }));
        return Unit.INSTANCE;
    }

    static final Unit GlyphRecordingPage$lambda$158$lambda$141$lambda$138$lambda$137(int i, MutableIntState mutableIntState) {
        mutableIntState.setIntValue(i - 1);
        return Unit.INSTANCE;
    }

    static final Unit GlyphRecordingPage$lambda$158$lambda$141$lambda$140$lambda$139(int i, MutableIntState mutableIntState) {
        mutableIntState.setIntValue(i + 1);
        return Unit.INSTANCE;
    }

    static final Unit GlyphRecordingPage$lambda$158$lambda$150$lambda$143$lambda$142(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(StringsKt.take(it, 1));
        return Unit.INSTANCE;
    }

    static final Unit GlyphRecordingPage$lambda$158$lambda$150$lambda$147$lambda$146(RowScope rowScope, FontWorkspace fontWorkspace, boolean z, MutableState mutableState) {
        Object objM8696constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            fontWorkspace.selectCharacter(z, StringsKt.single(GlyphRecordingPage$lambda$48(mutableState)));
            objM8696constructorimpl = Result.m8696constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM8696constructorimpl = Result.m8696constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM8699exceptionOrNullimpl = Result.m8699exceptionOrNullimpl(objM8696constructorimpl);
        if (thM8699exceptionOrNullimpl != null) {
            String message = thM8699exceptionOrNullimpl.getMessage();
            if (message == null) {
                message = "无效字符";
            }
            fontWorkspace.fail(message);
        }
        return Unit.INSTANCE;
    }

    static final Unit GlyphRecordingPage$lambda$158$lambda$150$lambda$149$lambda$148(MutableState mutableState, MutableState mutableState2) {
        mutableState.setValue("");
        mutableState2.setValue("roots");
        return Unit.INSTANCE;
    }

    static final Unit GlyphRecordingPage$lambda$158$lambda$152$lambda$151(FontWorkspace fontWorkspace) {
        fontWorkspace.restoreFormula();
        return Unit.INSTANCE;
    }

    static final Unit GlyphRecordingPage$lambda$158$lambda$157$lambda$154$lambda$153(FontWorkspace fontWorkspace, MutableState mutableState) {
        GlyphRecordingPage$lambda$61(mutableState, true);
        fontWorkspace.startCursive();
        return Unit.INSTANCE;
    }

    static final Unit GlyphRecordingPage$lambda$158$lambda$157$lambda$156$lambda$155(FontWorkspace fontWorkspace, WorkbenchState workbenchState, SaveFeedbackState saveFeedbackState) {
        fontWorkspace.save(false, false, workbenchState.settingsSaveResult$app(saveFeedbackState.begin()));
        return Unit.INSTANCE;
    }

    static final Unit GlyphRecordingPage$lambda$160$lambda$159(FontWorkspace fontWorkspace, MutableState mutableState) {
        if (!fontWorkspace.getBusy()) {
            fontWorkspace.cancelCapture();
            GlyphRecordingPage$lambda$61(mutableState, false);
        }
        return Unit.INSTANCE;
    }

    static final Unit GlyphRecordingPage$lambda$169(FontWorkspace fontWorkspace, Composer composer, int i) {
        int i2;
        Composer composer2 = composer;
        ComposerKt.sourceInformation(composer2, "C208@15497L21,208@15466L258:FontManagerScreen.kt#z4vgs6");
        if (composer2.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-982140198, i, -1, "com.example.xie.workbench.fonts.GlyphRecordingPage.<anonymous> (FontManagerScreen.kt:208)");
            }
            Modifier modifierVerticalScroll$default = ScrollKt.verticalScroll$default(Modifier.INSTANCE, ScrollKt.rememberScrollState(0, composer2, 0, 1), false, null, false, 14, null);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(8.0f));
            ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer2, 6);
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer2, modifierVerticalScroll$default);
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
            Updater.m4644setimpl(composerM4636constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(composerM4636constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(composerM4636constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(composerM4636constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(composerM4636constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer2, -1835606770, "C211@15699L15:FontManagerScreen.kt#z4vgs6");
            if (fontWorkspace.getBusy()) {
                composer2.startReplaceGroup(-1444686208);
                ComposerKt.sourceInformation(composer2, "209@15591L48");
                ProgressIndicatorKt.m3009LinearProgressIndicatorrIrjwxo(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0L, 0L, 0, 0.0f, composer2, 6, 30);
            } else {
                composer2.startReplaceGroup(-1851068238);
            }
            composer2.endReplaceGroup();
            String error = fontWorkspace.getError();
            if (error == null) {
                composer2.startReplaceGroup(-1835530760);
                composer2.endReplaceGroup();
                i2 = 0;
            } else {
                composer2.startReplaceGroup(-1835530759);
                ComposerKt.sourceInformation(composer2, "*210@15665L20");
                LocalizedUiKt.m8673UiTextIbK3jfQ(error, null, CloudColors.INSTANCE.m8565getRed0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composer, KyberEngine.KyberPolyBytes, 0, 262138);
                composer2 = composer;
                composer2.endReplaceGroup();
                i2 = 0;
            }
            CapturePanel(fontWorkspace, composer2, i2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer2.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit GlyphRecordingPage$lambda$166(final FontWorkspace fontWorkspace, final MutableState mutableState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C212@15741L593:FontManagerScreen.kt#z4vgs6");
        boolean z = false;
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-853428459, i, -1, "com.example.xie.workbench.fonts.GlyphRecordingPage.<anonymous> (FontManagerScreen.kt:212)");
            }
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(8.0f));
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_4, centerVertically, composer, 54);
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
            ComposerKt.sourceInformationMarkerStart(composer, 214953035, "C213@15888L18,213@15877L204,214@16105L61,214@16094L230:FontManagerScreen.kt#z4vgs6");
            ComposerKt.sourceInformationMarkerStart(composer, -824350101, "CC(remember):FontManagerScreen.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(fontWorkspace);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda81
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FontManagerScreenKt.GlyphRecordingPage$lambda$166$lambda$165$lambda$162$lambda$161(fontWorkspace);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            Function0 function0 = (Function0) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            Modifier modifierTestTag = TestTagKt.testTag(SizeKt.m1481heightInVpY3zN4$default(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), C1364Dp.m8149constructorimpl(48.0f), 0.0f, 2, null), "glyph_capture_retry");
            if (!fontWorkspace.getBusy() && fontWorkspace.getCapturing()) {
                z = true;
            }
            ButtonKt.TextButton(function0, modifierTestTag, z, null, null, null, null, PaddingKt.m1441PaddingValuesYgX7TsA(C1364Dp.m8149constructorimpl(4.0f), C1364Dp.m8149constructorimpl(8.0f)), null, ComposableSingletons$FontManagerScreenKt.INSTANCE.m8651getLambda$725061642$app(), composer, 817889280, 376);
            ComposerKt.sourceInformationMarkerStart(composer, -824343114, "CC(remember):FontManagerScreen.kt#9igjgp");
            boolean zChangedInstance2 = composer.changedInstance(fontWorkspace) | composer.changed(mutableState);
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda82
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FontManagerScreenKt.GlyphRecordingPage$lambda$166$lambda$165$lambda$164$lambda$163(fontWorkspace, mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonKt.TextButton((Function0) objRememberedValue2, TestTagKt.testTag(SizeKt.m1481heightInVpY3zN4$default(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), C1364Dp.m8149constructorimpl(48.0f), 0.0f, 2, null), "glyph_capture_end"), !fontWorkspace.getBusy(), null, null, null, null, PaddingKt.m1441PaddingValuesYgX7TsA(C1364Dp.m8149constructorimpl(4.0f), C1364Dp.m8149constructorimpl(8.0f)), null, ComposableSingletons$FontManagerScreenKt.INSTANCE.m8637getLambda$1028346707$app(), composer, 817889280, 376);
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

    static final Unit GlyphRecordingPage$lambda$166$lambda$165$lambda$162$lambda$161(FontWorkspace fontWorkspace) {
        fontWorkspace.retryCapture();
        return Unit.INSTANCE;
    }

    static final Unit GlyphRecordingPage$lambda$166$lambda$165$lambda$164$lambda$163(FontWorkspace fontWorkspace, MutableState mutableState) {
        fontWorkspace.cancelCapture();
        GlyphRecordingPage$lambda$61(mutableState, false);
        fontWorkspace.setTool(GlyphTool.Hand);
        return Unit.INSTANCE;
    }

    static final Unit GlyphRecordingPage$lambda$184$lambda$175$lambda$174(MutableState mutableState) {
        mutableState.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0084  */
    static final Unit GlyphRecordingPage$lambda$184$lambda$183(String str, GlyphProject glyphProject, Composer composer, int i) {
        String str2;
        ComposerKt.sourceInformation(composer, "C216@16409L100:FontManagerScreen.kt#z4vgs6");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-210421702, i, -1, "com.example.xie.workbench.fonts.GlyphRecordingPage.<anonymous>.<anonymous> (FontManagerScreen.kt:216)");
            }
            int iHashCode = str.hashCode();
            if (iHashCode != -1335458389) {
                if (iHashCode != -934594754) {
                    if (iHashCode == 108698577 && str.equals("roots")) {
                        str2 = "增加字根";
                    } else {
                        str2 = "新建方案";
                    }
                } else if (str.equals("rename")) {
                    str2 = "重命名方案";
                } else {
                    str2 = "新建方案";
                }
            } else if (str.equals("delete")) {
                String name = glyphProject != null ? glyphProject.getName() : null;
                if (name == null) {
                    name = "";
                }
                str2 = "删除" + name + "？";
            } else {
                str2 = "新建方案";
            }
            LocalizedUiKt.m8673UiTextIbK3jfQ(str2, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit GlyphRecordingPage$lambda$184$lambda$173(final MutableState mutableState, final String str, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C217@16579L46,217@16632L44,217@16555L122:FontManagerScreen.kt#z4vgs6");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1255383909, i, -1, "com.example.xie.workbench.fonts.GlyphRecordingPage.<anonymous>.<anonymous> (FontManagerScreen.kt:217)");
            }
            String strGlyphRecordingPage$lambda$44 = GlyphRecordingPage$lambda$44(mutableState);
            ComposerKt.sourceInformationMarkerStart(composer, -461872781, "CC(remember):FontManagerScreen.kt#9igjgp");
            boolean zChanged = composer.changed(mutableState) | composer.changed(str);
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda14
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FontManagerScreenKt.GlyphRecordingPage$lambda$184$lambda$173$lambda$171$lambda$170(str, mutableState, (String) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            OutlinedTextFieldKt.OutlinedTextField(strGlyphRecordingPage$lambda$44, (Function1<? super String, Unit>) objRememberedValue, (Modifier) null, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(-81083905, true, new Function2() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda15
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FontManagerScreenKt.GlyphRecordingPage$lambda$184$lambda$173$lambda$172(str, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, false, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, composer, 1572864, 0, 0, 8388540);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit GlyphRecordingPage$lambda$184$lambda$173$lambda$171$lambda$170(String str, MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(StringsKt.take(it, Intrinsics.areEqual(str, "roots") ? 4096 : 32));
        return Unit.INSTANCE;
    }

    static final Unit GlyphRecordingPage$lambda$184$lambda$173$lambda$172(String str, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C217@16633L42:FontManagerScreen.kt#z4vgs6");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-81083905, i, -1, "com.example.xie.workbench.fonts.GlyphRecordingPage.<anonymous>.<anonymous>.<anonymous> (FontManagerScreen.kt:217)");
            }
            LocalizedUiKt.m8673UiTextIbK3jfQ(Intrinsics.areEqual(str, "roots") ? "输入或粘贴字根" : "字体名称", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit GlyphRecordingPage$lambda$184$lambda$179(final String str, final FontWorkspace fontWorkspace, final boolean z, final MutableState mutableState, final MutableState mutableState2, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C218@16715L157,218@16873L38,218@16704L207:FontManagerScreen.kt#z4vgs6");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-644385346, i, -1, "com.example.xie.workbench.fonts.GlyphRecordingPage.<anonymous>.<anonymous> (FontManagerScreen.kt:218)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, -779026341, "CC(remember):FontManagerScreen.kt#9igjgp");
            boolean zChanged = composer.changed(str) | composer.changedInstance(fontWorkspace) | composer.changed(z) | composer.changed(mutableState) | composer.changed(mutableState2);
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                Function0 function0 = new Function0() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda29
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FontManagerScreenKt.GlyphRecordingPage$lambda$184$lambda$179$lambda$177$lambda$176(str, fontWorkspace, z, mutableState, mutableState2);
                    }
                };
                composer.updateRememberedValue(function0);
                objRememberedValue = function0;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1376993183, true, new Function3() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda30
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return FontManagerScreenKt.GlyphRecordingPage$lambda$184$lambda$179$lambda$178(str, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer, 54), composer, 805306368, Videoio.CAP_PROP_XI_DEBOUNCE_POL);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0042  */
    static final Unit GlyphRecordingPage$lambda$184$lambda$179$lambda$177$lambda$176(String str, FontWorkspace fontWorkspace, boolean z, MutableState mutableState, MutableState mutableState2) {
        int iHashCode = str.hashCode();
        if (iHashCode != -1335458389) {
            if (iHashCode != -934594754) {
                if (iHashCode == 108698577 && str.equals("roots")) {
                    fontWorkspace.addRoots(z, GlyphRecordingPage$lambda$44(mutableState));
                } else {
                    fontWorkspace.createFormula(GlyphRecordingPage$lambda$44(mutableState));
                }
            } else if (str.equals("rename")) {
                fontWorkspace.renameFormula(GlyphRecordingPage$lambda$44(mutableState));
            } else {
                fontWorkspace.createFormula(GlyphRecordingPage$lambda$44(mutableState));
            }
        } else if (str.equals("delete")) {
            fontWorkspace.deleteProject(z);
        } else {
            fontWorkspace.createFormula(GlyphRecordingPage$lambda$44(mutableState));
        }
        mutableState2.setValue(null);
        return Unit.INSTANCE;
    }

    static final Unit GlyphRecordingPage$lambda$184$lambda$179$lambda$178(String str, RowScope TextButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
        ComposerKt.sourceInformation(composer, "C218@16874L36:FontManagerScreen.kt#z4vgs6");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1376993183, i, -1, "com.example.xie.workbench.fonts.GlyphRecordingPage.<anonymous>.<anonymous>.<anonymous> (FontManagerScreen.kt:218)");
            }
            LocalizedUiKt.m8673UiTextIbK3jfQ(Intrinsics.areEqual(str, "delete") ? "删除" : "确定", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit GlyphRecordingPage$lambda$184$lambda$182(final MutableState mutableState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C219@16948L13,219@16937L37:FontManagerScreen.kt#z4vgs6");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1720080124, i, -1, "com.example.xie.workbench.fonts.GlyphRecordingPage.<anonymous>.<anonymous> (FontManagerScreen.kt:219)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, -565409399, "CC(remember):FontManagerScreen.kt#9igjgp");
            boolean zChanged = composer.changed(mutableState);
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda79
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FontManagerScreenKt.GlyphRecordingPage$lambda$184$lambda$182$lambda$181$lambda$180(mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$FontManagerScreenKt.INSTANCE.getLambda$987472287$app(), composer, 805306368, Videoio.CAP_PROP_XI_DEBOUNCE_POL);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit GlyphRecordingPage$lambda$184$lambda$182$lambda$181$lambda$180(MutableState mutableState) {
        mutableState.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0076  */
    /* JADX WARN: Code duplicated, block: B:39:0x0078  */
    /* JADX WARN: Code duplicated, block: B:42:0x0081 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:43:0x0083  */
    /* JADX WARN: Code duplicated, block: B:44:0x0088  */
    /* JADX WARN: Code duplicated, block: B:47:0x008f  */
    /* JADX WARN: Code duplicated, block: B:50:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:51:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:56:0x00da  */
    /* JADX WARN: Code duplicated, block: B:59:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:60:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:65:0x0106  */
    /* JADX WARN: Code duplicated, block: B:68:0x0145  */
    /* JADX WARN: Code duplicated, block: B:69:0x0149  */
    /* JADX WARN: Code duplicated, block: B:72:0x0155  */
    /* JADX WARN: Code duplicated, block: B:74:? A[RETURN, SYNTHETIC] */
    private static final void GlyphToolButton(final FontWorkspace fontWorkspace, final GlyphTool glyphTool, final boolean z, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        boolean z2;
        Modifier modifier2;
        boolean z3;
        Composer composer2;
        final Modifier modifier3;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Modifier.Companion companion;
        int i4;
        boolean z4;
        boolean z5;
        Object objRememberedValue;
        boolean z6;
        boolean z7;
        Object objRememberedValue2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-435309779);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(GlyphToolButton)N(w,tool,enabled,modifier)225@17192L13,225@17222L23,225@17262L18,225@17181L99:FontManagerScreen.kt#z4vgs6");
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(fontWorkspace) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(glyphTool.ordinal()) ? 32 : 16;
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
                modifier2 = modifier;
                i3 |= composerStartRestartGroup.changed(modifier2) ? 2048 : 1024;
            }
            if ((i3 & 1171) != 1170) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (composerStartRestartGroup.shouldExecute(z3, i3 & 1)) {
                if (i5 != 0) {
                    companion = Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-435309779, i3, -1, "com.example.xie.workbench.fonts.GlyphToolButton (FontManagerScreen.kt:223)");
                }
                Modifier modifierTestTag = TestTagKt.testTag(SizeKt.m1481heightInVpY3zN4$default(companion, C1364Dp.m8149constructorimpl(48.0f), 0.0f, 2, null), "glyph_tool_" + glyphTool.name());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1720863142, "CC(remember):FontManagerScreen.kt#9igjgp");
                boolean zChangedInstance = composerStartRestartGroup.changedInstance(fontWorkspace);
                i4 = i3 & 112;
                if (i4 == 32) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                z5 = zChangedInstance | z4;
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (z5 || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda31
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FontManagerScreenKt.GlyphToolButton$lambda$187$lambda$186(fontWorkspace, glyphTool);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                Function0 function0 = (Function0) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1720862172, "CC(remember):FontManagerScreen.kt#9igjgp");
                boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(fontWorkspace);
                if (i4 == 32) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                z7 = z6 | zChangedInstance2;
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (z7 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function1() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda32
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return FontManagerScreenKt.GlyphToolButton$lambda$189$lambda$188(fontWorkspace, glyphTool, (SemanticsPropertyReceiver) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                int i6 = (i3 & 896) | 805306368;
                modifier3 = companion;
                composer2 = composerStartRestartGroup;
                ButtonKt.TextButton(function0, SemanticsModifierKt.semantics$default(modifierTestTag, false, (Function1) objRememberedValue2, 1, null), z2, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1147886550, true, new Function3() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda34
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return FontManagerScreenKt.GlyphToolButton$lambda$190(glyphTool, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerStartRestartGroup, 54), composer2, i6, 504);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                modifier3 = modifier2;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda35
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return FontManagerScreenKt.GlyphToolButton$lambda$191(fontWorkspace, glyphTool, z, modifier3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        modifier2 = modifier;
        if ((i3 & 1171) != 1170) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (composerStartRestartGroup.shouldExecute(z3, i3 & 1)) {
            if (i5 != 0) {
                companion = Modifier.INSTANCE;
            } else {
                companion = modifier2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-435309779, i3, -1, "com.example.xie.workbench.fonts.GlyphToolButton (FontManagerScreen.kt:223)");
            }
            Modifier modifierTestTag2 = TestTagKt.testTag(SizeKt.m1481heightInVpY3zN4$default(companion, C1364Dp.m8149constructorimpl(48.0f), 0.0f, 2, null), "glyph_tool_" + glyphTool.name());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1720863142, "CC(remember):FontManagerScreen.kt#9igjgp");
            boolean zChangedInstance3 = composerStartRestartGroup.changedInstance(fontWorkspace);
            i4 = i3 & 112;
            if (i4 == 32) {
                z4 = true;
            } else {
                z4 = false;
            }
            z5 = zChangedInstance3 | z4;
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (z5) {
                objRememberedValue = new Function0() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda31
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FontManagerScreenKt.GlyphToolButton$lambda$187$lambda$186(fontWorkspace, glyphTool);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                objRememberedValue = new Function0() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda31
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FontManagerScreenKt.GlyphToolButton$lambda$187$lambda$186(fontWorkspace, glyphTool);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            Function0 function1 = (Function0) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1720862172, "CC(remember):FontManagerScreen.kt#9igjgp");
            boolean zChangedInstance4 = composerStartRestartGroup.changedInstance(fontWorkspace);
            if (i4 == 32) {
                z6 = true;
            } else {
                z6 = false;
            }
            z7 = z6 | zChangedInstance4;
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (z7) {
                objRememberedValue2 = new Function1() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda32
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FontManagerScreenKt.GlyphToolButton$lambda$189$lambda$188(fontWorkspace, glyphTool, (SemanticsPropertyReceiver) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            } else {
                objRememberedValue2 = new Function1() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda32
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FontManagerScreenKt.GlyphToolButton$lambda$189$lambda$188(fontWorkspace, glyphTool, (SemanticsPropertyReceiver) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            int i7 = (i3 & 896) | 805306368;
            modifier3 = companion;
            composer2 = composerStartRestartGroup;
            ButtonKt.TextButton(function1, SemanticsModifierKt.semantics$default(modifierTestTag2, false, (Function1) objRememberedValue2, 1, null), z2, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1147886550, true, new Function3() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda34
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return FontManagerScreenKt.GlyphToolButton$lambda$190(glyphTool, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composer2, i7, 504);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
            modifier3 = modifier2;
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda35
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FontManagerScreenKt.GlyphToolButton$lambda$191(fontWorkspace, glyphTool, z, modifier3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit GlyphToolButton$lambda$187$lambda$186(FontWorkspace fontWorkspace, GlyphTool glyphTool) {
        fontWorkspace.setTool(glyphTool);
        return Unit.INSTANCE;
    }

    static final Unit GlyphToolButton$lambda$189$lambda$188(FontWorkspace fontWorkspace, GlyphTool glyphTool, SemanticsPropertyReceiver semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        SemanticsPropertiesKt.setSelected(semantics, fontWorkspace.getTool() == glyphTool);
        return Unit.INSTANCE;
    }

    static final Unit GlyphToolButton$lambda$190(GlyphTool glyphTool, RowScope TextButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
        ComposerKt.sourceInformation(composer, "C225@17263L16:FontManagerScreen.kt#z4vgs6");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1147886550, i, -1, "com.example.xie.workbench.fonts.GlyphToolButton.<anonymous> (FontManagerScreen.kt:225)");
            }
            LocalizedUiKt.m8673UiTextIbK3jfQ(glyphTool.getLabel(), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    private static final void FontIdentity(final FontWorkspace fontWorkspace, boolean z, Function0<Unit> function0, Composer composer, final int i) {
        int i2;
        final boolean z2;
        String str;
        int i3;
        String name;
        final FontWorkspace fontWorkspace2 = fontWorkspace;
        final Function0<Unit> function1 = function0;
        Composer composerStartRestartGroup = composer.startRestartGroup(1464710933);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(FontIdentity)N(w,editable,onDelete)232@17712L36,232@17681L785,238@18471L280:FontManagerScreen.kt#z4vgs6");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(fontWorkspace2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? 32 : 16;
        }
        if ((i & KyberEngine.KyberPolyBytes) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function1) ? 256 : 128;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1464710933, i2, -1, "com.example.xie.workbench.fonts.FontIdentity (FontManagerScreen.kt:229)");
            }
            GlyphProject glyphProjectProject = fontWorkspace2.project(false);
            if (fontWorkspace2.getEntryProjects().isEmpty()) {
                str = "CC(remember):FontManagerScreen.kt#9igjgp";
                i3 = 1;
                composerStartRestartGroup.startReplaceGroup(-1681469075);
            } else {
                composerStartRestartGroup.startReplaceGroup(-1162061309);
                ComposerKt.sourceInformation(composerStartRestartGroup, "231@17599L77,231@17438L238");
                if (glyphProjectProject == null || (name = glyphProjectProject.getName()) == null) {
                    name = "选择字体";
                }
                List<GlyphProject> entryProjects = fontWorkspace2.getEntryProjects();
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(entryProjects, 10));
                Iterator<T> it = entryProjects.iterator();
                while (it.hasNext()) {
                    arrayList.add(((GlyphProject) it.next()).getName());
                }
                ArrayList arrayList2 = arrayList;
                Set of = glyphProjectProject == null ? SetsKt.setOf("选择字体") : SetsKt.emptySet();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1162056318, "CC(remember):FontManagerScreen.kt#9igjgp");
                boolean zChangedInstance = composerStartRestartGroup.changedInstance(fontWorkspace2);
                Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function1() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda83
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return FontManagerScreenKt.FontIdentity$lambda$196$lambda$195(fontWorkspace2, (String) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                str = "CC(remember):FontManagerScreen.kt#9igjgp";
                i3 = 1;
                ComponentsKt.m8573ValuePickernXUVpJQ("已建字体", name, arrayList2, null, z, null, false, false, of, 0, null, false, (Function1) objRememberedValue, composerStartRestartGroup, ((i2 << 9) & 57344) | 12582918, 0, 3688);
            }
            composerStartRestartGroup.endReplaceGroup();
            Modifier modifierNoteDemoTarget = NoteDemoControlsKt.noteDemoTarget(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, i3, null), "font_record_fields", composerStartRestartGroup, 54);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(12.0f));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_4, Alignment.INSTANCE.getStart(), composerStartRestartGroup, 6);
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
            Updater.m4644setimpl(composerM4636constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(composerM4636constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(composerM4636constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(composerM4636constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(composerM4636constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1334895505, "C233@17891L16,233@17811L96,234@17946L25,234@17916L162,235@18119L26,235@18087L165,236@18295L28,236@18261L199:FontManagerScreen.kt#z4vgs6");
            String entryType = fontWorkspace.getEntryType();
            List list = CollectionsKt.toList(fontWorkspace.getHandwritingSets().keySet());
            String str2 = str;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1480961435, str2);
            boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(fontWorkspace);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda84
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FontManagerScreenKt.FontIdentity$lambda$205$lambda$198$lambda$197(fontWorkspace, (String) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComponentsKt.m8573ValuePickernXUVpJQ("字库选择", entryType, list, null, z, null, false, false, null, 0, null, false, (Function1) objRememberedValue2, composerStartRestartGroup, ((i2 << 9) & 57344) | 6, 0, 4072);
            String nameInput = fontWorkspace.getNameInput();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1480963204, str2);
            boolean zChangedInstance3 = composerStartRestartGroup.changedInstance(fontWorkspace);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function1() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda85
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FontManagerScreenKt.FontIdentity$lambda$205$lambda$200$lambda$199(fontWorkspace, (String) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            int i4 = i2 << 6;
            int i5 = (i4 & 7168) | 1573248;
            OutlinedTextFieldKt.OutlinedTextField(nameInput, (Function1<? super String, Unit>) objRememberedValue3, TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "record_font_name"), z, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$FontManagerScreenKt.INSTANCE.m8653getLambda$817533531$app(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, composerStartRestartGroup, i5, 12582912, 0, 8257456);
            String authorInput = fontWorkspace.getAuthorInput();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1480968741, str2);
            boolean zChangedInstance4 = composerStartRestartGroup.changedInstance(fontWorkspace);
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance4 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = new Function1() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda86
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FontManagerScreenKt.FontIdentity$lambda$205$lambda$202$lambda$201(fontWorkspace, (String) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            OutlinedTextFieldKt.OutlinedTextField(authorInput, (Function1<? super String, Unit>) objRememberedValue4, TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "record_font_author"), z, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$FontManagerScreenKt.INSTANCE.getLambda$2032991132$app(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, composerStartRestartGroup, i5, 12582912, 0, 8257456);
            String passwordInput = fontWorkspace.getPasswordInput();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1480974375, str2);
            boolean zChangedInstance5 = composerStartRestartGroup.changedInstance(fontWorkspace);
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance5 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = new Function1() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda87
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FontManagerScreenKt.FontIdentity$lambda$205$lambda$204$lambda$203(fontWorkspace, (String) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            OutlinedTextFieldKt.OutlinedTextField(passwordInput, (Function1<? super String, Unit>) objRememberedValue5, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), z, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$FontManagerScreenKt.INSTANCE.m8650getLambda$69462371$app(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) new PasswordVisualTransformation((char) 0, 1, null), (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, composerStartRestartGroup, i5, 12582912, 0, 8241072);
            composerStartRestartGroup = composerStartRestartGroup;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_5 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(8.0f));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_5, Alignment.INSTANCE.getTop(), composerStartRestartGroup, 6);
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
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2088941367, "C239@18620L18,239@18534L104,240@18647L98:FontManagerScreen.kt#z4vgs6");
            Modifier modifierTestTag = TestTagKt.testTag(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), "confirm_font_entry");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1318085557, str2);
            fontWorkspace2 = fontWorkspace;
            boolean zChangedInstance6 = composerStartRestartGroup.changedInstance(fontWorkspace2);
            Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance6 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue6 = new Function0() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda89
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FontManagerScreenKt.FontIdentity$lambda$208$lambda$207$lambda$206(fontWorkspace2);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComponentsKt.PrimaryButton("确认", modifierTestTag, z, null, (Function0) objRememberedValue6, composerStartRestartGroup, ((i2 << 3) & 896) | 6, 8);
            z2 = z;
            ComponentsKt.SecondaryButton("删除字体", RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), true, z2 && glyphProjectProject != null, function0, composerStartRestartGroup, (i4 & 57344) | 390, 0);
            function1 = function0;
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
            z2 = z;
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda90
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FontManagerScreenKt.FontIdentity$lambda$209(fontWorkspace2, z2, function1, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit FontIdentity$lambda$196$lambda$195(FontWorkspace fontWorkspace, String name) {
        Object next;
        Intrinsics.checkNotNullParameter(name, "name");
        Iterator<T> it = fontWorkspace.getEntryProjects().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((GlyphProject) next).getName(), name));
        GlyphProject glyphProject = (GlyphProject) next;
        if (glyphProject != null) {
            fontWorkspace.openProject(glyphProject.getId());
        }
        return Unit.INSTANCE;
    }

    static final Unit FontIdentity$lambda$205$lambda$198$lambda$197(FontWorkspace fontWorkspace, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        fontWorkspace.setEntryType(it);
        return Unit.INSTANCE;
    }

    static final Unit FontIdentity$lambda$205$lambda$200$lambda$199(FontWorkspace fontWorkspace, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        fontWorkspace.setNameInput(StringsKt.take(it, 32));
        return Unit.INSTANCE;
    }

    static final Unit FontIdentity$lambda$205$lambda$202$lambda$201(FontWorkspace fontWorkspace, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        fontWorkspace.setAuthorInput(StringsKt.take(it, 4));
        return Unit.INSTANCE;
    }

    static final Unit FontIdentity$lambda$205$lambda$204$lambda$203(FontWorkspace fontWorkspace, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        fontWorkspace.setPasswordInput(StringsKt.take(it, 6));
        return Unit.INSTANCE;
    }

    static final Unit FontIdentity$lambda$208$lambda$207$lambda$206(FontWorkspace fontWorkspace) {
        fontWorkspace.confirmEntry();
        return Unit.INSTANCE;
    }

    public static final void AiFontPage(final WorkbenchState state, final FontWorkspace w, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(w, "w");
        Composer composerStartRestartGroup = composer.startRestartGroup(1870555670);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(AiFontPage)N(state,w)247@18927L23,247@18911L39,248@18965L24,249@19012L7,252@19162L1324,252@19151L1335:FontManagerScreen.kt#z4vgs6");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(state) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(w) ? 32 : 16;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1870555670, i2, -1, "com.example.xie.workbench.fonts.AiFontPage (FontManagerScreen.kt:245)");
            }
            final boolean z = (!state.getCanManageFonts() || w.getBusy() || w.getCapturing()) ? false : true;
            Object[] objArr = new Object[0];
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1987292627, "CC(remember):FontManagerScreen.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda103
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final MutableState mutableState = (MutableState) RememberSaveableKt.rememberSaveable(objArr, (Function0) objRememberedValue, composerStartRestartGroup, 48);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)600@27430L68:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            final CoroutineScope coroutineScope = (CoroutineScope) objRememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ProvidableCompositionLocal<NoteDemoStep> localNoteDemo = NoteDemoControlsKt.getLocalNoteDemo();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localNoteDemo);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            NoteDemoStep noteDemoStep = (NoteDemoStep) objConsume;
            if ((noteDemoStep != null ? noteDemoStep.getScene() : null) == NoteDemoScene.FONT_MANAGER) {
                composerStartRestartGroup.startReplaceGroup(-1495306580);
            } else {
                composerStartRestartGroup.startReplaceGroup(-1476397324);
                ComposerKt.sourceInformation(composerStartRestartGroup, "250@19116L24,250@19068L72");
                AuthenticationState authentication = state.getAuthentication();
                String username = authentication != null ? authentication.getUsername() : null;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1987286578, "CC(remember):FontManagerScreen.kt#9igjgp");
                boolean zChangedInstance = composerStartRestartGroup.changedInstance(w);
                FontManagerScreenKt$AiFontPage$1$1 fontManagerScreenKt$AiFontPage$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance || fontManagerScreenKt$AiFontPage$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                    fontManagerScreenKt$AiFontPage$1$1RememberedValue = new FontManagerScreenKt$AiFontPage$1$1(w, null);
                    composerStartRestartGroup.updateRememberedValue(fontManagerScreenKt$AiFontPage$1$1RememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                EffectsKt.LaunchedEffect(w, username, (Function2) fontManagerScreenKt$AiFontPage$1$1RememberedValue, composerStartRestartGroup, (i2 >> 3) & 14);
            }
            composerStartRestartGroup.endReplaceGroup();
            ComponentsKt.m8571ScrollPageuFdPcIQ(null, 0.0f, ComposableLambdaKt.rememberComposableLambda(1917412763, true, new Function3() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda104
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return FontManagerScreenKt.AiFontPage$lambda$230(w, z, mutableState, state, coroutineScope, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, KyberEngine.KyberPolyBytes, 3);
            if (AiFontPage$lambda$212(mutableState)) {
                composerStartRestartGroup.startReplaceGroup(-1987242011);
                ComposerKt.sourceInformation(composerStartRestartGroup, "269@20532L16,269@20587L65,269@20667L42,269@20503L207");
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1987241274, "CC(remember):FontManagerScreen.kt#9igjgp");
                boolean zChanged = composerStartRestartGroup.changed(mutableState);
                Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (zChanged || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new Function0() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda105
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FontManagerScreenKt.AiFontPage$lambda$232$lambda$231(mutableState);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                AndroidAlertDialog_androidKt.m2334AlertDialogOix01E0((Function0) objRememberedValue3, ComposableLambdaKt.rememberComposableLambda(1977816780, true, new Function2() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda106
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return FontManagerScreenKt.AiFontPage$lambda$235(w, mutableState, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), null, ComposableLambdaKt.rememberComposableLambda(1821836238, true, new Function2() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda107
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return FontManagerScreenKt.AiFontPage$lambda$238(mutableState, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), null, ComposableSingletons$FontManagerScreenKt.INSTANCE.getLambda$1665855696$app(), null, null, 0L, 0L, 0L, 0L, 0.0f, null, composerStartRestartGroup, 199728, 0, 16340);
                composerStartRestartGroup = composerStartRestartGroup;
            } else {
                composerStartRestartGroup.startReplaceGroup(-1495306580);
            }
            composerStartRestartGroup.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda108
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FontManagerScreenKt.AiFontPage$lambda$239(state, w, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean AiFontPage$lambda$212(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void AiFontPage$lambda$213(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX WARN: Code duplicated, block: B:52:0x023e  */
    static final Unit AiFontPage$lambda$230(final FontWorkspace fontWorkspace, boolean z, final MutableState mutableState, WorkbenchState workbenchState, final CoroutineScope coroutineScope, ColumnScope ScrollPage, Composer composer, int i) {
        String str;
        Object objM8696constructorimpl;
        String str2;
        String str3;
        boolean z2;
        Intrinsics.checkNotNullParameter(ScrollPage, "$this$ScrollPage");
        ComposerKt.sourceInformation(composer, "C253@19195L15,253@19172L38,254@19251L10,254@19340L11,254@19219L133,255@19361L40,257@19499L810:FontManagerScreen.kt#z4vgs6");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1917412763, i, -1, "com.example.xie.workbench.fonts.AiFontPage.<anonymous> (FontManagerScreen.kt:253)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, 92696330, "CC(remember):FontManagerScreen.kt#9igjgp");
            boolean zChanged = composer.changed(mutableState);
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda66
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FontManagerScreenKt.AiFontPage$lambda$230$lambda$216$lambda$215(mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            FontIdentity(fontWorkspace, z, (Function0) objRememberedValue, composer, 0);
            TextStyle titleMedium = MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getTitleMedium();
            Modifier modifierTestTag = TestTagKt.testTag(Modifier.INSTANCE, "ai_generation_methods_title");
            ComposerKt.sourceInformationMarkerStart(composer, 92700966, "CC(remember):FontManagerScreen.kt#9igjgp");
            Object objRememberedValue2 = composer.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda77
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FontManagerScreenKt.AiFontPage$lambda$230$lambda$218$lambda$217((SemanticsPropertyReceiver) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            LocalizedUiKt.m8673UiTextIbK3jfQ("生成方式", SemanticsModifierKt.semantics$default(modifierTestTag, false, (Function1) objRememberedValue2, 1, null), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, titleMedium, false, composer, 6, 0, 196604);
            AiCaptureDialogsKt.AiCaptureMethods(fontWorkspace, workbenchState.getCanManageFonts(), composer, 0);
            if (fontWorkspace.getHasPendingCommit()) {
                composer.startReplaceGroup(92703957);
                ComposerKt.sourceInformation(composer, "256@19473L17,256@19432L58");
                boolean z3 = !fontWorkspace.getBusy();
                str = "CC(remember):FontManagerScreen.kt#9igjgp";
                ComposerKt.sourceInformationMarkerStart(composer, 92705228, str);
                boolean zChangedInstance = composer.changedInstance(fontWorkspace);
                Object objRememberedValue3 = composer.rememberedValue();
                if (zChangedInstance || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new Function0() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda88
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FontManagerScreenKt.AiFontPage$lambda$230$lambda$220$lambda$219(fontWorkspace);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue3);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComponentsKt.SecondaryButton("重试额度确认", null, false, z3, (Function0) objRememberedValue3, composer, 6, 6);
            } else {
                str = "CC(remember):FontManagerScreen.kt#9igjgp";
                composer.startReplaceGroup(-1440423961);
            }
            composer.endReplaceGroup();
            Modifier modifierTestTag2 = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "ai_quota_row");
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer, 48);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierTestTag2);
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
            ComposerKt.sourceInformationMarkerStart(composer, -524871044, "C263@19999L10,263@19894L139,265@20205L22,265@20194L105:FontManagerScreen.kt#z4vgs6");
            if (fontWorkspace.getEntitlementLoading()) {
                str2 = "加载中…";
            } else if (fontWorkspace.getEntitlementError()) {
                str2 = "获取失败";
            } else {
                JSONObject entitlement = fontWorkspace.getEntitlement();
                if (entitlement != null) {
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        objM8696constructorimpl = Result.m8696constructorimpl(String.valueOf(FontCloudClientKt.aiFontGenerationsRemaining(entitlement)));
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM8696constructorimpl = Result.m8696constructorimpl(ResultKt.createFailure(th));
                    }
                    Object obj = objM8696constructorimpl;
                    if (Result.m8702isFailureimpl(obj)) {
                        obj = null;
                    }
                    str2 = (String) obj;
                    if (str2 == null) {
                        str2 = "暂不可用";
                    }
                } else {
                    str2 = "暂不可用";
                }
            }
            String str4 = str;
            LocalizedUiKt.m8673UiTextIbK3jfQ("剩余AI生成字体次数：" + str2, TestTagKt.testTag(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), "ai_remaining_generations"), CloudColors.INSTANCE.m8557getInk0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodyMedium(), false, composer, KyberEngine.KyberPolyBytes, 0, 196600);
            if (fontWorkspace.getEntitlementError()) {
                composer.startReplaceGroup(-986748600);
                ComposerKt.sourceInformation(composer, "264@20079L38,264@20068L113");
                ComposerKt.sourceInformationMarkerStart(composer, -986748323, str4);
                boolean zChangedInstance2 = composer.changedInstance(coroutineScope) | composer.changedInstance(fontWorkspace);
                Object objRememberedValue4 = composer.rememberedValue();
                if (zChangedInstance2 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = new Function0() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda99
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FontManagerScreenKt.AiFontPage$lambda$230$lambda$227$lambda$224$lambda$223(coroutineScope, fontWorkspace);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue4);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                str3 = str4;
                z2 = false;
                ButtonKt.TextButton((Function0) objRememberedValue4, TestTagKt.testTag(Modifier.INSTANCE, "retry_ai_remaining_generations"), false, null, null, null, null, null, null, ComposableSingletons$FontManagerScreenKt.INSTANCE.getLambda$1513046879$app(), composer, 805306416, Videoio.CAP_PROP_XI_DEBOUNCE_T0);
            } else {
                str3 = str4;
                z2 = false;
                composer.startReplaceGroup(-544347477);
            }
            composer.endReplaceGroup();
            ComposerKt.sourceInformationMarkerStart(composer, -986744307, str3);
            boolean zChangedInstance3 = composer.changedInstance(fontWorkspace);
            Object objRememberedValue5 = composer.rememberedValue();
            if (zChangedInstance3 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = new Function0() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda110
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FontManagerScreenKt.AiFontPage$lambda$230$lambda$227$lambda$226$lambda$225(fontWorkspace);
                    }
                };
                composer.updateRememberedValue(objRememberedValue5);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonKt.TextButton((Function0) objRememberedValue5, TestTagKt.testTag(Modifier.INSTANCE, "open_font_purchase"), z, null, null, null, null, null, null, ComposableSingletons$FontManagerScreenKt.INSTANCE.m8648getLambda$45209894$app(), composer, 805306416, 504);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (fontWorkspace.getProjectGenerationMethods$app().isEmpty()) {
                composer.startReplaceGroup(-1440423961);
            } else {
                composer.startReplaceGroup(92733746);
                ComposerKt.sourceInformation(composer, "267@20453L27,267@20361L119");
                Modifier modifierTestTag3 = TestTagKt.testTag(Modifier.INSTANCE, "open_ai_results");
                boolean z4 = (fontWorkspace.getBusy() || fontWorkspace.getGenerating()) ? z2 : true;
                ComposerKt.sourceInformationMarkerStart(composer, 92736598, str3);
                boolean zChangedInstance4 = composer.changedInstance(fontWorkspace);
                Object objRememberedValue6 = composer.rememberedValue();
                if (zChangedInstance4 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue6 = new Function0() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda121
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FontManagerScreenKt.AiFontPage$lambda$230$lambda$229$lambda$228(fontWorkspace);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue6);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComponentsKt.SecondaryButton("查看生成结果", modifierTestTag3, false, z4, (Function0) objRememberedValue6, composer, 54, 4);
            }
            composer.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit AiFontPage$lambda$230$lambda$216$lambda$215(MutableState mutableState) {
        AiFontPage$lambda$213(mutableState, true);
        return Unit.INSTANCE;
    }

    static final Unit AiFontPage$lambda$230$lambda$218$lambda$217(SemanticsPropertyReceiver semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        SemanticsPropertiesKt.heading(semantics);
        return Unit.INSTANCE;
    }

    static final Unit AiFontPage$lambda$230$lambda$220$lambda$219(FontWorkspace fontWorkspace) {
        fontWorkspace.retryCommit();
        return Unit.INSTANCE;
    }

    static final Unit AiFontPage$lambda$230$lambda$227$lambda$224$lambda$223(CoroutineScope coroutineScope, FontWorkspace fontWorkspace) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new FontManagerScreenKt$AiFontPage$2$4$1$1$1(fontWorkspace, null), 3, null);
        return Unit.INSTANCE;
    }

    static final Unit AiFontPage$lambda$230$lambda$227$lambda$226$lambda$225(FontWorkspace fontWorkspace) {
        FontWorkspace.openFontPurchase$default(fontWorkspace, null, 0, 3, null);
        return Unit.INSTANCE;
    }

    static final Unit AiFontPage$lambda$230$lambda$229$lambda$228(FontWorkspace fontWorkspace) {
        FontWorkspace.openGenerationResults$default(fontWorkspace, null, 1, null);
        return Unit.INSTANCE;
    }

    static final Unit AiFontPage$lambda$232$lambda$231(MutableState mutableState) {
        AiFontPage$lambda$213(mutableState, false);
        return Unit.INSTANCE;
    }

    static final Unit AiFontPage$lambda$235(final FontWorkspace fontWorkspace, final MutableState mutableState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C269@20599L39,269@20588L63:FontManagerScreen.kt#z4vgs6");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1977816780, i, -1, "com.example.xie.workbench.fonts.AiFontPage.<anonymous> (FontManagerScreen.kt:269)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, -1988586125, "CC(remember):FontManagerScreen.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(fontWorkspace) | composer.changed(mutableState);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda112
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FontManagerScreenKt.AiFontPage$lambda$235$lambda$234$lambda$233(fontWorkspace, mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$FontManagerScreenKt.INSTANCE.m8646getLambda$268138807$app(), composer, 805306368, Videoio.CAP_PROP_XI_DEBOUNCE_POL);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit AiFontPage$lambda$235$lambda$234$lambda$233(FontWorkspace fontWorkspace, MutableState mutableState) {
        fontWorkspace.deleteProject(false);
        AiFontPage$lambda$213(mutableState, false);
        return Unit.INSTANCE;
    }

    static final Unit AiFontPage$lambda$238(final MutableState mutableState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C269@20679L16,269@20668L40:FontManagerScreen.kt#z4vgs6");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1821836238, i, -1, "com.example.xie.workbench.fonts.AiFontPage.<anonymous> (FontManagerScreen.kt:269)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, -1562031650, "CC(remember):FontManagerScreen.kt#9igjgp");
            boolean zChanged = composer.changed(mutableState);
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda111
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FontManagerScreenKt.AiFontPage$lambda$238$lambda$237$lambda$236(mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$FontManagerScreenKt.INSTANCE.m8647getLambda$424119349$app(), composer, 805306368, Videoio.CAP_PROP_XI_DEBOUNCE_POL);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit AiFontPage$lambda$238$lambda$237$lambda$236(MutableState mutableState) {
        AiFontPage$lambda$213(mutableState, false);
        return Unit.INSTANCE;
    }

    private static final void GlyphCanvas(final FontWorkspace fontWorkspace, final boolean z, final boolean z2, final Bitmap bitmap, final float f, final Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i) {
        int i2;
        Function2<? super Composer, ? super Integer, Unit> function3;
        Composer composer2;
        final char c;
        ImageBitmap imageBitmapAsImageBitmap;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1075748520);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(GlyphCanvas)N(w,formula,editable,background,alpha,tools)276@20963L7,277@21001L63,278@21083L295,283@21395L83,284@21503L64,285@21588L105,286@21716L105,287@21840L68,288@21935L30,289@22032L25,289@21987L71,290@22136L7,291@22213L3790,291@22169L3834:FontManagerScreen.kt#z4vgs6");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(fontWorkspace) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? 32 : 16;
        }
        if ((i & KyberEngine.KyberPolyBytes) == 0) {
            i2 |= composerStartRestartGroup.changed(z2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(bitmap) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerStartRestartGroup.changed(f) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            function3 = function2;
            i2 |= composerStartRestartGroup.changedInstance(function3) ? 131072 : 65536;
        } else {
            function3 = function2;
        }
        if (composerStartRestartGroup.shouldExecute((74899 & i2) != 74898, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1075748520, i2, -1, "com.example.xie.workbench.fonts.GlyphCanvas (FontManagerScreen.kt:273)");
            }
            char cCharacter = fontWorkspace.character(z);
            final List<PenStroke> listStrokes = fontWorkspace.strokes(z);
            ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localDensity);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final float density = ((Density) objConsume).getDensity();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1292799863, "CC(remember):FontManagerScreen.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                MutableState mutableStateMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(IntSize.m8312boximpl(IntSize.INSTANCE.m8325getZeroYbymL2g()), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default);
                objRememberedValue = mutableStateMutableStateOf$default;
            }
            final MutableState mutableState = (MutableState) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            long jGlyphCanvas$lambda$241 = GlyphCanvas$lambda$241(mutableState);
            boolean z3 = bitmap == null;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1292802719, "CC(remember):FontManagerScreen.kt#9igjgp");
            boolean zChanged = composerStartRestartGroup.changed(jGlyphCanvas$lambda$241) | composerStartRestartGroup.changed(cCharacter) | composerStartRestartGroup.changed(density) | composerStartRestartGroup.changed(z3);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                if (bitmap != null || ((int) (GlyphCanvas$lambda$241(mutableState) >> 32)) <= 0 || ((int) (GlyphCanvas$lambda$241(mutableState) & BodyPartID.bodyIdMax)) <= 0) {
                    c = cCharacter;
                    imageBitmapAsImageBitmap = null;
                } else {
                    c = cCharacter;
                    imageBitmapAsImageBitmap = AndroidImageBitmap_androidKt.asImageBitmap(GlyphReference.INSTANCE.render(cCharacter, (int) (GlyphCanvas$lambda$241(mutableState) >> 32), (int) (GlyphCanvas$lambda$241(mutableState) & BodyPartID.bodyIdMax), 40.0f * density, ColorKt.m5420toArgb8_81llA(Color.m5365copywmQWz5c$default(CloudColors.INSTANCE.m8559getMuted0d7_KjU(), 0.20392157f, 0.0f, 0.0f, 0.0f, 14, null))));
                }
                composerStartRestartGroup.updateRememberedValue(imageBitmapAsImageBitmap);
                objRememberedValue2 = imageBitmapAsImageBitmap;
            } else {
                c = cCharacter;
            }
            final ImageBitmap imageBitmap = (ImageBitmap) objRememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            GlyphProject glyphProjectProject = fontWorkspace.project(z);
            String id = glyphProjectProject != null ? glyphProjectProject.getId() : null;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1292812491, "CC(remember):FontManagerScreen.kt#9igjgp");
            boolean zChanged2 = composerStartRestartGroup.changed(id) | composerStartRestartGroup.changed(c);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChanged2 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            final MutableState mutableState2 = (MutableState) objRememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            GlyphProject glyphProjectProject2 = fontWorkspace.project(z);
            String id2 = glyphProjectProject2 != null ? glyphProjectProject2.getId() : null;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1292815928, "CC(remember):FontManagerScreen.kt#9igjgp");
            boolean zChanged3 = composerStartRestartGroup.changed(id2) | composerStartRestartGroup.changed(c);
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (zChanged3 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = SnapshotIntStateKt.mutableIntStateOf(0);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            final MutableIntState mutableIntState = (MutableIntState) objRememberedValue4;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            GlyphProject glyphProjectProject3 = fontWorkspace.project(z);
            String id3 = glyphProjectProject3 != null ? glyphProjectProject3.getId() : null;
            char cCharacter2 = fontWorkspace.character(z);
            GlyphTool tool = fontWorkspace.getTool();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1292818689, "CC(remember):FontManagerScreen.kt#9igjgp");
            boolean zChanged4 = composerStartRestartGroup.changed(cCharacter2) | composerStartRestartGroup.changed(id3) | composerStartRestartGroup.changed(tool.ordinal());
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (zChanged4 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                MutableState mutableStateMutableStateOf$default2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default2);
                objRememberedValue5 = mutableStateMutableStateOf$default2;
            }
            final MutableState mutableState3 = (MutableState) objRememberedValue5;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            GlyphProject glyphProjectProject4 = fontWorkspace.project(z);
            String id4 = glyphProjectProject4 != null ? glyphProjectProject4.getId() : null;
            char cCharacter3 = fontWorkspace.character(z);
            GlyphTool tool2 = fontWorkspace.getTool();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1292822785, "CC(remember):FontManagerScreen.kt#9igjgp");
            boolean zChanged5 = composerStartRestartGroup.changed(id4) | composerStartRestartGroup.changed(cCharacter3) | composerStartRestartGroup.changed(tool2.ordinal());
            Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (zChanged5 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                MutableState mutableStateMutableStateOf$default3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default3);
                objRememberedValue6 = mutableStateMutableStateOf$default3;
            }
            final MutableState mutableState4 = (MutableState) objRememberedValue6;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            List<PenPoint> listGlyphCanvas$lambda$251 = GlyphCanvas$lambda$251(mutableState3);
            List<PenPoint> listGlyphCanvas$lambda$254 = GlyphCanvas$lambda$254(mutableState4);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1292826716, "CC(remember):FontManagerScreen.kt#9igjgp");
            boolean zChanged6 = composerStartRestartGroup.changed(listGlyphCanvas$lambda$251) | composerStartRestartGroup.changed(listGlyphCanvas$lambda$254);
            Object objRememberedValue7 = composerStartRestartGroup.rememberedValue();
            if (zChanged6 || objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue7 = PenCurve.INSTANCE.flatten(GlyphCanvas$lambda$251(mutableState3), GlyphCanvas$lambda$254(mutableState4));
                composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
            }
            final List list = (List) objRememberedValue7;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final State stateRememberUpdatedState = SnapshotStateKt.rememberUpdatedState(Boolean.valueOf(z2), composerStartRestartGroup, (i2 >> 6) & 14);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1292832817, "CC(remember):FontManagerScreen.kt#9igjgp");
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(fontWorkspace) | ((i2 & 112) == 32);
            Object objRememberedValue8 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue8 = new Function1() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FontManagerScreenKt.GlyphCanvas$lambda$259$lambda$258(fontWorkspace, z, (List) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final State stateRememberUpdatedState2 = SnapshotStateKt.rememberUpdatedState((Function1) objRememberedValue8, composerStartRestartGroup, 0);
            ProvidableCompositionLocal<Configuration> localConfiguration = AndroidCompositionLocals_androidKt.getLocalConfiguration();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = composerStartRestartGroup.consume(localConfiguration);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final float fM8149constructorimpl = C1364Dp.m8149constructorimpl(Math.min(360, ((Configuration) objConsume2).screenHeightDp / 2));
            final Function2<? super Composer, ? super Integer, Unit> function4 = function3;
            composer2 = composerStartRestartGroup;
            BoxWithConstraintsKt.BoxWithConstraints(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), null, false, ComposableLambdaKt.rememberComposableLambda(-1514293586, true, new Function3() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return FontManagerScreenKt.GlyphCanvas$lambda$276(fM8149constructorimpl, function4, c, fontWorkspace, z, stateRememberUpdatedState, mutableState3, mutableState4, density, mutableState2, mutableIntState, stateRememberUpdatedState2, bitmap, f, imageBitmap, listStrokes, list, mutableState, (BoxWithConstraintsScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer2, 54), composer2, 3078, 6);
            if (fontWorkspace.getTool() == GlyphTool.Pen) {
                composer2.startReplaceGroup(1427092468);
                ComposerKt.sourceInformation(composer2, "336@26072L10,336@26034L73,337@26116L322");
                LocalizedUiKt.m8673UiTextIbK3jfQ("点击加节点，拖动弯曲", null, CloudColors.INSTANCE.m8559getMuted0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodySmall(), false, composer2, 390, 0, 196602);
                composer2 = composer2;
                ComposerKt.sourceInformationMarkerStart(composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Modifier.Companion companion = Modifier.INSTANCE;
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composer2, 0);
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
                ComposerKt.sourceInformationMarkerStart(composer2, -18484145, "C337@26131L66,337@26120L173,338@26317L65,338@26306L131:FontManagerScreen.kt#z4vgs6");
                boolean z4 = z2 && GlyphCanvas$lambda$251(mutableState3).size() > 1;
                Modifier modifierTestTag = TestTagKt.testTag(Modifier.INSTANCE, "finish_pen_stroke");
                ComposerKt.sourceInformationMarkerStart(composer2, -1247522151, "CC(remember):FontManagerScreen.kt#9igjgp");
                boolean zChanged7 = composer2.changed(stateRememberUpdatedState2) | composer2.changedInstance(list) | composer2.changed(mutableState3) | composer2.changed(mutableState4);
                Object objRememberedValue9 = composer2.rememberedValue();
                if (zChanged7 || objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue9 = new Function0() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda9
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FontManagerScreenKt.GlyphCanvas$lambda$281$lambda$278$lambda$277(list, stateRememberUpdatedState2, mutableState3, mutableState4);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue9);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ButtonKt.TextButton((Function0) objRememberedValue9, modifierTestTag, z4, null, null, null, null, null, null, ComposableSingletons$FontManagerScreenKt.INSTANCE.getLambda$1553714004$app(), composer2, 805306416, 504);
                ComposerKt.sourceInformationMarkerStart(composer2, -1247516200, "CC(remember):FontManagerScreen.kt#9igjgp");
                boolean zChanged8 = composer2.changed(mutableState3) | composer2.changed(mutableState4);
                Object objRememberedValue10 = composer2.rememberedValue();
                if (zChanged8 || objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue10 = new Function0() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda10
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FontManagerScreenKt.GlyphCanvas$lambda$281$lambda$280$lambda$279(mutableState3, mutableState4);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue10);
                }
                Function0 function0 = (Function0) objRememberedValue10;
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ButtonKt.TextButton(function0, null, z2 && !GlyphCanvas$lambda$251(mutableState3).isEmpty(), null, null, null, null, null, null, ComposableSingletons$FontManagerScreenKt.INSTANCE.m8652getLambda$767361333$app(), composer2, 805306368, 506);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
            } else {
                composer2.startReplaceGroup(1401254154);
            }
            composer2.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FontManagerScreenKt.GlyphCanvas$lambda$282(fontWorkspace, z, z2, bitmap, f, function2, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final long GlyphCanvas$lambda$241(MutableState<IntSize> mutableState) {
        return mutableState.getValue().m8324unboximpl();
    }

    private static final void GlyphCanvas$lambda$242(MutableState<IntSize> mutableState, long j) {
        mutableState.setValue(IntSize.m8312boximpl(j));
    }

    private static final NaturalInkStroke GlyphCanvas$lambda$245(MutableState<NaturalInkStroke> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int GlyphCanvas$lambda$248(MutableIntState mutableIntState) {
        return mutableIntState.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<PenPoint> GlyphCanvas$lambda$251(MutableState<List<PenPoint>> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<PenPoint> GlyphCanvas$lambda$254(MutableState<List<PenPoint>> mutableState) {
        return mutableState.getValue();
    }

    static final Unit GlyphCanvas$lambda$259$lambda$258(FontWorkspace fontWorkspace, boolean z, List it) {
        Intrinsics.checkNotNullParameter(it, "it");
        fontWorkspace.addStroke(z, it);
        return Unit.INSTANCE;
    }

    static final Unit GlyphCanvas$lambda$276(float f, Function2 function2, final char c, final FontWorkspace fontWorkspace, final boolean z, final State state, final MutableState mutableState, final MutableState mutableState2, final float f2, final MutableState mutableState3, final MutableIntState mutableIntState, final State state2, final Bitmap bitmap, final float f3, final ImageBitmap imageBitmap, final List list, final List list2, final MutableState mutableState4, BoxWithConstraintsScope BoxWithConstraints, Composer composer, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
        ComposerKt.sourceInformation(composer, "C293@22268L3729:FontManagerScreen.kt#z4vgs6");
        if ((i & 6) == 0) {
            i2 = i | (composer.changed(BoxWithConstraints) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (!composer.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1514293586, i2, -1, "com.example.xie.workbench.fonts.GlyphCanvas.<anonymous> (FontManagerScreen.kt:292)");
            }
            float fM8163unboximpl = ((C1364Dp) ComparisonsKt.minOf(C1364Dp.m8147boximpl(BoxWithConstraints.mo1343getMaxWidthD9Ej5fM()), C1364Dp.m8147boximpl(f))).m8163unboximpl();
            Modifier modifierAlign = BoxWithConstraints.align(SizeKt.m1498width3ABfNKs(Modifier.INSTANCE, ((C1364Dp) ComparisonsKt.minOf(C1364Dp.m8147boximpl(BoxWithConstraints.mo1343getMaxWidthD9Ej5fM()), ComparisonsKt.maxOf(C1364Dp.m8147boximpl(f), C1364Dp.m8147boximpl(C1364Dp.m8149constructorimpl(320.0f))))).m8163unboximpl()), Alignment.INSTANCE.getCenter());
            Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(8.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_4, centerHorizontally, composer, 54);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierAlign);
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
            ComposerKt.sourceInformationMarkerStart(composer, -1094071531, "C294@22461L7,295@22590L35,296@22648L15,297@22682L93,298@22849L1710,323@24561L1430,295@22473L3518:FontManagerScreen.kt#z4vgs6");
            function2.invoke(composer, 0);
            Modifier modifierNoteDemoTarget = NoteDemoControlsKt.noteDemoTarget(TestTagKt.testTag(BorderKt.m905borderxT4_qwU$default(BackgroundKt.m893backgroundbw27NRU$default(AspectRatioKt.aspectRatio$default(SizeKt.m1498width3ABfNKs(Modifier.INSTANCE, fM8163unboximpl), 1.0f, false, 2, null), CloudColors.INSTANCE.m8567getSurface0d7_KjU(), null, 2, null), C1364Dp.m8149constructorimpl(1.0f), CloudColors.INSTANCE.m8558getLine0d7_KjU(), null, 4, null), "glyph_canvas"), "font_glyph_canvas", composer, 48);
            ComposerKt.sourceInformationMarkerStart(composer, 103257171, "CC(remember):FontManagerScreen.kt#9igjgp");
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda16
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FontManagerScreenKt.GlyphCanvas$lambda$276$lambda$275$lambda$262$lambda$261(mutableState4, (IntSize) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            Modifier modifierOnSizeChanged = OnRemeasuredModifierKt.onSizeChanged(modifierNoteDemoTarget, (Function1) objRememberedValue);
            ComposerKt.sourceInformationMarkerStart(composer, 103258337, "CC(remember):FontManagerScreen.kt#9igjgp");
            boolean zChanged = composer.changed(c);
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda17
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FontManagerScreenKt.GlyphCanvas$lambda$276$lambda$275$lambda$264$lambda$263(c, (SemanticsPropertyReceiver) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            Modifier modifierSemantics$default = SemanticsModifierKt.semantics$default(modifierOnSizeChanged, false, (Function1) objRememberedValue2, 1, null);
            GlyphProject glyphProjectProject = fontWorkspace.project(z);
            Object[] objArr = {glyphProjectProject != null ? glyphProjectProject.getId() : null, Character.valueOf(fontWorkspace.character(z)), fontWorkspace.getTool()};
            ComposerKt.sourceInformationMarkerStart(composer, 103265298, "CC(remember):FontManagerScreen.kt#9igjgp");
            boolean zChanged2 = composer.changed(state) | composer.changedInstance(fontWorkspace) | composer.changed(z) | composer.changed(mutableState) | composer.changed(mutableState2) | composer.changed(f2) | composer.changed(mutableState3) | composer.changed(mutableIntState) | composer.changed(state2);
            PointerInputEventHandler pointerInputEventHandlerRememberedValue = composer.rememberedValue();
            if (zChanged2 || pointerInputEventHandlerRememberedValue == Composer.INSTANCE.getEmpty()) {
                pointerInputEventHandlerRememberedValue = new PointerInputEventHandler() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$GlyphCanvas$1$1$3$1

                    /* JADX INFO: renamed from: com.example.xie.workbench.fonts.FontManagerScreenKt$GlyphCanvas$1$1$3$1$1 */
                    /* JADX INFO: compiled from: FontManagerScreen.kt */
                    @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
                    @DebugMetadata(m454c = "com.example.xie.workbench.fonts.FontManagerScreenKt$GlyphCanvas$1$1$3$1$1", m455f = "FontManagerScreen.kt", m456i = {0, 1, 1, 1, 2, 2, 2, 2, 2, 2}, m457l = {300, Videoio.CAP_PROP_PVAPI_PIXELFORMAT, 315}, m458m = "invokeSuspend", m459n = {"$this$awaitEachGesture", "$this$awaitEachGesture", "down", "start", "$this$awaitEachGesture", "down", "start", "projectId", "stroke", "capturedCharacter"}, m460s = {"L$0", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$4", "C$0"})
                    static final class C20271 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object> {
                        final /* synthetic */ float $density;
                        final /* synthetic */ boolean $formula;
                        final /* synthetic */ State<Function1<List<PenPoint>, Unit>> $latestAdd$delegate;
                        final /* synthetic */ State<Boolean> $latestEditable$delegate;
                        final /* synthetic */ MutableState<NaturalInkStroke> $live$delegate;
                        final /* synthetic */ MutableIntState $liveRevision$delegate;
                        final /* synthetic */ MutableState<List<PenPoint>> $penHandles$delegate;
                        final /* synthetic */ MutableState<List<PenPoint>> $penNodes$delegate;

                        /* JADX INFO: renamed from: $w */
                        final /* synthetic */ FontWorkspace f258$w;
                        char C$0;
                        private /* synthetic */ Object L$0;
                        Object L$1;
                        Object L$2;
                        Object L$3;
                        Object L$4;
                        int label;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        C20271(FontWorkspace fontWorkspace, boolean z, float f, State<Boolean> state, MutableState<List<PenPoint>> mutableState, MutableState<List<PenPoint>> mutableState2, MutableState<NaturalInkStroke> mutableState3, MutableIntState mutableIntState, State<? extends Function1<? super List<PenPoint>, Unit>> state2, Continuation<? super C20271> continuation) {
                            super(2, continuation);
                            this.f258$w = fontWorkspace;
                            this.$formula = z;
                            this.$density = f;
                            this.$latestEditable$delegate = state;
                            this.$penNodes$delegate = mutableState;
                            this.$penHandles$delegate = mutableState2;
                            this.$live$delegate = mutableState3;
                            this.$liveRevision$delegate = mutableIntState;
                            this.$latestAdd$delegate = state2;
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                            C20271 c20271 = new C20271(this.f258$w, this.$formula, this.$density, this.$latestEditable$delegate, this.$penNodes$delegate, this.$penHandles$delegate, this.$live$delegate, this.$liveRevision$delegate, this.$latestAdd$delegate, continuation);
                            c20271.L$0 = obj;
                            return c20271;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(AwaitPointerEventScope awaitPointerEventScope, Continuation<? super Unit> continuation) {
                            return ((C20271) create(awaitPointerEventScope, continuation)).invokeSuspend(Unit.INSTANCE);
                        }

                        /* JADX WARN: Code duplicated, block: B:124:0x0213 A[SYNTHETIC] */
                        /* JADX WARN: Code duplicated, block: B:69:0x01f9 A[Catch: all -> 0x0034, TryCatch #0 {all -> 0x0034, blocks: (B:8:0x002b, B:66:0x01e7, B:67:0x01f3, B:69:0x01f9, B:74:0x021d, B:77:0x0223, B:78:0x022d, B:80:0x0233, B:81:0x0246, B:83:0x0270, B:86:0x027a, B:87:0x027e, B:89:0x0284, B:91:0x0298, B:63:0x01ca), top: B:121:0x002b }] */
                        /* JADX WARN: Code duplicated, block: B:72:0x0214 A[LOOP:0: B:67:0x01f3->B:72:0x0214, LOOP_END] */
                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x00d6 -> B:33:0x00da). Please report as a decompilation issue!!! */
                        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:64:0x01e4 -> B:66:0x01e7). Please report as a decompilation issue!!! */
                        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
                            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                            */
                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final java.lang.Object invokeSuspend(java.lang.Object r23) {
                            /*
                                Method dump skipped, instruction units count: 799
                                To view this dump add '--comments-level debug' option
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.fonts.FontManagerScreenKt$GlyphCanvas$1$1$3$1.C20271.invokeSuspend(java.lang.Object):java.lang.Object");
                        }

                        private static final PenPoint invokeSuspend$point(AwaitPointerEventScope awaitPointerEventScope, long j) {
                            return new PenPoint(RangesKt.coerceIn(Float.intBitsToFloat((int) (j >> 32)) / ((int) (awaitPointerEventScope.mo6575getSizeYbymL2g() >> 32)), 0.0f, 1.0f), RangesKt.coerceIn(Float.intBitsToFloat((int) (j & BodyPartID.bodyIdMax)) / ((int) (BodyPartID.bodyIdMax & awaitPointerEventScope.mo6575getSizeYbymL2g())), 0.0f, 1.0f));
                        }
                    }

                    @Override // androidx.compose.p000ui.input.pointer.PointerInputEventHandler
                    public final Object invoke(PointerInputScope pointerInputScope, Continuation<? super Unit> continuation) {
                        Object objAwaitEachGesture = ForEachGestureKt.awaitEachGesture(pointerInputScope, new C20271(fontWorkspace, z, f2, state, mutableState, mutableState2, mutableState3, mutableIntState, state2, null), continuation);
                        return objAwaitEachGesture == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAwaitEachGesture : Unit.INSTANCE;
                    }
                };
                composer.updateRememberedValue(pointerInputEventHandlerRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            Modifier modifierPointerInput = SuspendingPointerInputFilterKt.pointerInput(modifierSemantics$default, objArr, (PointerInputEventHandler) pointerInputEventHandlerRememberedValue);
            ComposerKt.sourceInformationMarkerStart(composer, 103319802, "CC(remember):FontManagerScreen.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(bitmap) | composer.changed(f3) | composer.changedInstance(imageBitmap) | composer.changed(mutableIntState) | composer.changedInstance(list) | composer.changed(mutableState3) | composer.changedInstance(list2) | composer.changed(mutableState) | composer.changed(mutableState2);
            Object objRememberedValue3 = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                Function1 function1 = new Function1() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda18
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FontManagerScreenKt.GlyphCanvas$lambda$276$lambda$275$lambda$274$lambda$273(bitmap, imageBitmap, list, list2, f3, mutableIntState, mutableState3, mutableState, mutableState2, (DrawScope) obj);
                    }
                };
                composer.updateRememberedValue(function1);
                objRememberedValue3 = function1;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            CanvasKt.Canvas(modifierPointerInput, (Function1) objRememberedValue3, composer, 0);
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

    static final Unit GlyphCanvas$lambda$276$lambda$275$lambda$262$lambda$261(MutableState mutableState, IntSize intSize) {
        GlyphCanvas$lambda$242(mutableState, intSize.m8324unboximpl());
        return Unit.INSTANCE;
    }

    static final Unit GlyphCanvas$lambda$276$lambda$275$lambda$264$lambda$263(char c, SemanticsPropertyReceiver semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        SemanticsPropertiesKt.setContentDescription(semantics, UiRuntime.INSTANCE.text("录入字根 " + c));
        return Unit.INSTANCE;
    }

    static final Unit GlyphCanvas$lambda$276$lambda$275$lambda$274$lambda$273(Bitmap bitmap, ImageBitmap imageBitmap, List list, List list2, float f, MutableIntState mutableIntState, MutableState mutableState, MutableState mutableState2, MutableState mutableState3, DrawScope Canvas) {
        float f2;
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        if (bitmap != null) {
            Bitmap bitmap2 = !bitmap.isRecycled() ? bitmap : null;
            if (bitmap2 != null) {
                DrawScope.m5923drawImageAZ2fEMs$default(Canvas, AndroidImageBitmap_androidKt.asImageBitmap(bitmap2), 0L, 0L, 0L, IntSize.m8315constructorimpl((((long) ((int) Float.intBitsToFloat((int) (Canvas.mo5940getSizeNHjbRc() & BodyPartID.bodyIdMax)))) & BodyPartID.bodyIdMax) | (((long) ((int) Float.intBitsToFloat((int) (Canvas.mo5940getSizeNHjbRc() >> 32)))) << 32)), f, null, null, 0, 0, 974, null);
                Unit unit = Unit.INSTANCE;
                Unit unit2 = Unit.INSTANCE;
            }
        }
        if (imageBitmap != null) {
            DrawScope.m5923drawImageAZ2fEMs$default(Canvas, imageBitmap, 0L, 0L, 0L, IntSize.m8315constructorimpl((((long) ((int) Float.intBitsToFloat((int) (Canvas.mo5940getSizeNHjbRc() & BodyPartID.bodyIdMax)))) & BodyPartID.bodyIdMax) | (((long) ((int) Float.intBitsToFloat((int) (Canvas.mo5940getSizeNHjbRc() >> 32)))) << 32)), 0.0f, null, null, 0, FilterQuality.INSTANCE.m5465getHighfv9h1I(), Videoio.CAP_PROP_XI_CC_MATRIX_33, null);
            Unit unit3 = Unit.INSTANCE;
            Unit unit4 = Unit.INSTANCE;
        }
        long jM5365copywmQWz5c$default = Color.m5365copywmQWz5c$default(CloudColors.INSTANCE.m8558getLine0d7_KjU(), 0.7f, 0.0f, 0.0f, 0.0f, 14, null);
        float f3 = 0.0f;
        DrawScope.m5926drawLineNGM6Ib0$default(Canvas, jM5365copywmQWz5c$default, Offset.m5113constructorimpl((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (Canvas.mo5940getSizeNHjbRc() >> 32)) / 2.0f)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & BodyPartID.bodyIdMax)), Offset.m5113constructorimpl((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (Canvas.mo5940getSizeNHjbRc() & BodyPartID.bodyIdMax)))) & BodyPartID.bodyIdMax) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (Canvas.mo5940getSizeNHjbRc() >> 32)) / 2.0f)) << 32)), 0.0f, 0, null, 0.0f, null, 0, 504, null);
        DrawScope.m5926drawLineNGM6Ib0$default(Canvas, jM5365copywmQWz5c$default, Offset.m5113constructorimpl((((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (Canvas.mo5940getSizeNHjbRc() & BodyPartID.bodyIdMax)) / 2.0f)) & BodyPartID.bodyIdMax)), Offset.m5113constructorimpl((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (Canvas.mo5940getSizeNHjbRc() >> 32)))) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (Canvas.mo5940getSizeNHjbRc() & BodyPartID.bodyIdMax)) / 2.0f)) & BodyPartID.bodyIdMax)), 0.0f, 0, null, 0.0f, null, 0, 504, null);
        DrawScope.m5926drawLineNGM6Ib0$default(Canvas, jM5365copywmQWz5c$default, Offset.INSTANCE.m5137getZeroF1C5BW0(), Offset.m5113constructorimpl((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (Canvas.mo5940getSizeNHjbRc() >> 32)))) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (Canvas.mo5940getSizeNHjbRc() & BodyPartID.bodyIdMax)))) & BodyPartID.bodyIdMax)), 0.0f, 0, null, 0.0f, null, 0, 504, null);
        DrawScope drawScope = Canvas;
        DrawScope.m5926drawLineNGM6Ib0$default(drawScope, jM5365copywmQWz5c$default, Offset.m5113constructorimpl((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (Canvas.mo5940getSizeNHjbRc() >> 32)))) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & BodyPartID.bodyIdMax)), Offset.m5113constructorimpl((((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (Canvas.mo5940getSizeNHjbRc() & BodyPartID.bodyIdMax)))) & BodyPartID.bodyIdMax)), 0.0f, 0, null, 0.0f, null, 0, 504, null);
        GlyphCanvas$lambda$248(mutableIntState);
        List list3 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
        Iterator it = list3.iterator();
        while (it.hasNext()) {
            arrayList.add(((PenStroke) it.next()).getPoints());
        }
        ArrayList arrayList2 = arrayList;
        List[] listArr = new List[2];
        NaturalInkStroke naturalInkStrokeGlyphCanvas$lambda$245 = GlyphCanvas$lambda$245(mutableState);
        List<PenPoint> listSnapshot = naturalInkStrokeGlyphCanvas$lambda$245 != null ? naturalInkStrokeGlyphCanvas$lambda$245.snapshot() : null;
        if (listSnapshot == null) {
            listSnapshot = CollectionsKt.emptyList();
        }
        listArr[0] = listSnapshot;
        listArr[1] = list2;
        for (List list4 : CollectionsKt.plus((Collection) arrayList2, (Iterable) CollectionsKt.listOf((Object[]) listArr))) {
            Path Path = AndroidPath_androidKt.Path();
            int i = 0;
            for (Object obj : list4) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                PenPoint penPoint = (PenPoint) obj;
                if (i == 0) {
                    Path.moveTo(penPoint.getX() * Float.intBitsToFloat((int) (drawScope.mo5940getSizeNHjbRc() >> 32)), penPoint.getY() * Float.intBitsToFloat((int) (drawScope.mo5940getSizeNHjbRc() & BodyPartID.bodyIdMax)));
                } else {
                    Path.lineTo(penPoint.getX() * Float.intBitsToFloat((int) (drawScope.mo5940getSizeNHjbRc() >> 32)), penPoint.getY() * Float.intBitsToFloat((int) (drawScope.mo5940getSizeNHjbRc() & BodyPartID.bodyIdMax)));
                }
                i = i2;
            }
            DrawScope.m5930drawPathLG529CI$default(drawScope, Path, CloudColors.INSTANCE.m8557getInk0d7_KjU(), 0.0f, new Stroke(Math.max(drawScope.mo1034toPx0680j_4(C1364Dp.m8149constructorimpl(2.4f)), Size.m5189getMinDimensionimpl(drawScope.mo5940getSizeNHjbRc()) * 0.006f), 0.0f, StrokeCap.INSTANCE.m5741getRoundKaPHkGw(), StrokeJoin.INSTANCE.m5752getRoundLxFBmk8(), null, 18, null), null, 0, 52, null);
        }
        int i3 = 0;
        for (Object obj2 : GlyphCanvas$lambda$251(mutableState2)) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            PenPoint penPoint2 = (PenPoint) obj2;
            DrawScope.m5921drawCircleVaOC9Bg$default(drawScope, CloudColors.INSTANCE.m8550getBlue0d7_KjU(), drawScope.mo1034toPx0680j_4(C1364Dp.m8149constructorimpl(4.0f)), Offset.m5113constructorimpl((((long) Float.floatToRawIntBits(penPoint2.getY() * Float.intBitsToFloat((int) (drawScope.mo5940getSizeNHjbRc() & BodyPartID.bodyIdMax)))) & BodyPartID.bodyIdMax) | (((long) Float.floatToRawIntBits(penPoint2.getX() * Float.intBitsToFloat((int) (drawScope.mo5940getSizeNHjbRc() >> 32)))) << 32)), 0.0f, null, null, 0, 120, null);
            PenPoint penPoint3 = (PenPoint) CollectionsKt.getOrNull(GlyphCanvas$lambda$254(mutableState3), i3);
            if (penPoint3 == null) {
                f2 = f3;
                penPoint3 = new PenPoint(f2, f2);
            } else {
                f2 = f3;
            }
            long jM5365copywmQWz5c$default2 = Color.m5365copywmQWz5c$default(CloudColors.INSTANCE.m8550getBlue0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, null);
            long jM5113constructorimpl = Offset.m5113constructorimpl((((long) Float.floatToRawIntBits((penPoint2.getY() - penPoint3.getY()) * Float.intBitsToFloat((int) (Canvas.mo5940getSizeNHjbRc() & BodyPartID.bodyIdMax)))) & BodyPartID.bodyIdMax) | (((long) Float.floatToRawIntBits((penPoint2.getX() - penPoint3.getX()) * Float.intBitsToFloat((int) (Canvas.mo5940getSizeNHjbRc() >> 32)))) << 32));
            float x = (penPoint2.getX() + penPoint3.getX()) * Float.intBitsToFloat((int) (Canvas.mo5940getSizeNHjbRc() >> 32));
            drawScope = Canvas;
            DrawScope.m5926drawLineNGM6Ib0$default(drawScope, jM5365copywmQWz5c$default2, jM5113constructorimpl, Offset.m5113constructorimpl((((long) Float.floatToRawIntBits((penPoint2.getY() + penPoint3.getY()) * Float.intBitsToFloat((int) (Canvas.mo5940getSizeNHjbRc() & BodyPartID.bodyIdMax)))) & BodyPartID.bodyIdMax) | (((long) Float.floatToRawIntBits(x)) << 32)), 0.0f, 0, null, 0.0f, null, 0, 504, null);
            i3 = i4;
            f3 = f2;
        }
        return Unit.INSTANCE;
    }

    static final Unit GlyphCanvas$lambda$281$lambda$278$lambda$277(List list, State state, MutableState mutableState, MutableState mutableState2) {
        GlyphCanvas$lambda$260(state).invoke(list);
        mutableState.setValue(CollectionsKt.emptyList());
        mutableState2.setValue(CollectionsKt.emptyList());
        return Unit.INSTANCE;
    }

    static final Unit GlyphCanvas$lambda$281$lambda$280$lambda$279(MutableState mutableState, MutableState mutableState2) {
        mutableState.setValue(CollectionsKt.dropLast(GlyphCanvas$lambda$251(mutableState), 1));
        mutableState2.setValue(CollectionsKt.dropLast(GlyphCanvas$lambda$254(mutableState2), 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v4 */
    public static final void FontDownloadPage(FontWorkspace fontWorkspace, Composer composer, final int i) {
        int i2;
        final MutableState mutableState;
        JSONObject jSONObject;
        PasswordVisualTransformation passwordVisualTransformation;
        ?? r6;
        String str;
        String str2;
        final FontWorkspace w = fontWorkspace;
        Intrinsics.checkNotNullParameter(w, "w");
        Composer composerStartRestartGroup = composer.startRestartGroup(-597931804);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(FontDownloadPage)N(w)343@26545L31,343@26529L47,344@26619L31,344@26603L47,345@26694L23,345@26678L39,346@26741L40,353@27117L7,356@27257L2201,356@27246L2212:FontManagerScreen.kt#z4vgs6");
        if ((i & 6) == 0) {
            i2 = i | (composerStartRestartGroup.changedInstance(w) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-597931804, i2, -1, "com.example.xie.workbench.fonts.FontDownloadPage (FontManagerScreen.kt:342)");
            }
            Object[] objArr = new Object[0];
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 913157315, "CC(remember):FontManagerScreen.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda132
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final MutableState mutableState2 = (MutableState) RememberSaveableKt.rememberSaveable(objArr, (Function0) objRememberedValue, composerStartRestartGroup, 48);
            Object[] objArr2 = new Object[0];
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 913159683, "CC(remember):FontManagerScreen.kt#9igjgp");
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda33
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final MutableState mutableState3 = (MutableState) RememberSaveableKt.rememberSaveable(objArr2, (Function0) objRememberedValue2, composerStartRestartGroup, 48);
            Object[] objArr3 = new Object[0];
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 913162075, "CC(remember):FontManagerScreen.kt#9igjgp");
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function0() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda37
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final MutableState mutableState4 = (MutableState) RememberSaveableKt.rememberSaveable(objArr3, (Function0) objRememberedValue3, composerStartRestartGroup, 48);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 913163596, "CC(remember):FontManagerScreen.kt#9igjgp");
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = new PasswordVisualTransformation((char) 0, 1, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            PasswordVisualTransformation passwordVisualTransformation2 = (PasswordVisualTransformation) objRememberedValue4;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ProvidableCompositionLocal<NoteDemoStep> localNoteDemo = NoteDemoControlsKt.getLocalNoteDemo();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localNoteDemo);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            NoteDemoStep noteDemoStep = (NoteDemoStep) objConsume;
            if ((noteDemoStep != null ? noteDemoStep.getScene() : null) != NoteDemoScene.FONT_MANAGER) {
                composerStartRestartGroup.startReplaceGroup(-1756279792);
                ComposerKt.sourceInformation(composerStartRestartGroup, "354@27197L38,354@27173L62");
                Boolean boolValueOf = Boolean.valueOf(w.getBusy());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 913178186, "CC(remember):FontManagerScreen.kt#9igjgp");
                boolean zChangedInstance = composerStartRestartGroup.changedInstance(w);
                FontManagerScreenKt$FontDownloadPage$1$1 fontManagerScreenKt$FontDownloadPage$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance || fontManagerScreenKt$FontDownloadPage$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                    fontManagerScreenKt$FontDownloadPage$1$1RememberedValue = new FontManagerScreenKt$FontDownloadPage$1$1(w, null);
                    composerStartRestartGroup.updateRememberedValue(fontManagerScreenKt$FontDownloadPage$1$1RememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                EffectsKt.LaunchedEffect(w, boolValueOf, (Function2) fontManagerScreenKt$FontDownloadPage$1$1RememberedValue, composerStartRestartGroup, i2 & 14);
            } else {
                composerStartRestartGroup.startReplaceGroup(-1783228898);
            }
            composerStartRestartGroup.endReplaceGroup();
            ComponentsKt.m8571ScrollPageuFdPcIQ(null, 0.0f, ComposableLambdaKt.rememberComposableLambda(-2058333249, true, new Function3() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda38
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return FontManagerScreenKt.FontDownloadPage$lambda$315(w, mutableState2, mutableState3, mutableState4, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, KyberEngine.KyberPolyBytes, 3);
            JSONObject selectedDownload = w.getSelectedDownload();
            if (selectedDownload == null || !Intrinsics.areEqual(selectedDownload.optString("id"), FontDownloadPage$lambda$285(mutableState2))) {
                selectedDownload = null;
            }
            if (selectedDownload == null) {
                composerStartRestartGroup.startReplaceGroup(-1753916849);
                composerStartRestartGroup.endReplaceGroup();
                passwordVisualTransformation = passwordVisualTransformation2;
                r6 = 1;
                str = "CC(remember):FontManagerScreen.kt#9igjgp";
                mutableState = mutableState3;
                jSONObject = null;
                str2 = "id";
            } else {
                composerStartRestartGroup.startReplaceGroup(-1753916848);
                ComposerKt.sourceInformation(composerStartRestartGroup, "*382@29563L20,382@29585L621,382@29545L661");
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -648453168, "CC(remember):FontManagerScreen.kt#9igjgp");
                boolean zChanged = composerStartRestartGroup.changed(mutableState2);
                Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (zChanged || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue5 = new Function0() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda39
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FontManagerScreenKt.FontDownloadPage$lambda$324$lambda$318$lambda$317(mutableState2);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                mutableState = mutableState3;
                final JSONObject jSONObject2 = selectedDownload;
                jSONObject = null;
                passwordVisualTransformation = passwordVisualTransformation2;
                r6 = 1;
                str = "CC(remember):FontManagerScreen.kt#9igjgp";
                str2 = "id";
                EditorSheetsKt.SheetFrame("字体预览", (Function0) objRememberedValue5, null, false, ComposableLambdaKt.rememberComposableLambda(184726829, true, new Function3() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda40
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return FontManagerScreenKt.FontDownloadPage$lambda$324$lambda$323(jSONObject2, w, mutableState2, mutableState, mutableState4, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, 24582, 12);
                composerStartRestartGroup = composerStartRestartGroup;
                composerStartRestartGroup.endReplaceGroup();
            }
            JSONObject selectedDownload2 = w.getSelectedDownload();
            if (selectedDownload2 == null || !Intrinsics.areEqual(selectedDownload2.optString(str2), FontDownloadPage$lambda$289(mutableState))) {
                selectedDownload2 = jSONObject;
            }
            if (selectedDownload2 == null) {
                composerStartRestartGroup.startReplaceGroup(-1753159457);
            } else {
                composerStartRestartGroup.startReplaceGroup(-1753159456);
                ComposerKt.sourceInformation(composerStartRestartGroup, "*393@30329L43,397@30887L248,398@31163L69,395@30606L50,396@30675L184,393@30300L933");
                Modifier modifierTestTag = TestTagKt.testTag(PaddingKt.m1449paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(SizeKt.m1500widthInVpY3zN4$default(Modifier.INSTANCE, 0.0f, C1364Dp.m8149constructorimpl(560.0f), r6, jSONObject), 0.0f, r6, jSONObject), C1364Dp.m8149constructorimpl(24.0f), 0.0f, 2, jSONObject), "download_password_dialog");
                DialogProperties dialogProperties = new DialogProperties(false, false, false, 3, (DefaultConstructorMarker) null);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -938908738, str);
                boolean zChanged2 = composerStartRestartGroup.changed(mutableState) | composerStartRestartGroup.changedInstance(w);
                Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                if (zChanged2 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue6 = new Function0() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda41
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FontManagerScreenKt.FontDownloadPage$lambda$339$lambda$327$lambda$326(w, mutableState);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                }
                Function0 function0 = (Function0) objRememberedValue6;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                final MutableState mutableState5 = mutableState;
                final JSONObject jSONObject3 = selectedDownload2;
                final PasswordVisualTransformation passwordVisualTransformation3 = passwordVisualTransformation;
                Function2 function2 = new Function2() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda42
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return FontManagerScreenKt.FontDownloadPage$lambda$339$lambda$331(mutableState5, mutableState4, mutableState2, jSONObject3, w, (Composer) obj, ((Integer) obj2).intValue());
                    }
                };
                w = w;
                Composer composer2 = composerStartRestartGroup;
                AndroidAlertDialog_androidKt.m2334AlertDialogOix01E0(function0, ComposableLambdaKt.rememberComposableLambda(584567547, r6, function2, composerStartRestartGroup, 54), modifierTestTag, ComposableLambdaKt.rememberComposableLambda(-231479683, r6, new Function2() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda43
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return FontManagerScreenKt.FontDownloadPage$lambda$339$lambda$334(mutableState5, w, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), null, ComposableLambdaKt.rememberComposableLambda(-1047526913, r6, new Function2() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda45
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return FontManagerScreenKt.FontDownloadPage$lambda$339$lambda$335(jSONObject3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-1455550528, r6, new Function2() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return FontManagerScreenKt.FontDownloadPage$lambda$339$lambda$338(w, passwordVisualTransformation3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), null, 0L, 0L, 0L, 0L, 0.0f, dialogProperties, composer2, 1772976, 3072, 8080);
                composerStartRestartGroup = composer2;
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda22
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FontManagerScreenKt.FontDownloadPage$lambda$340(w, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final String FontDownloadPage$lambda$285(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final String FontDownloadPage$lambda$289(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final boolean FontDownloadPage$lambda$293(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void FontDownloadPage$lambda$294(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final void FontDownloadPage$act(FontWorkspace fontWorkspace, MutableState<String> mutableState, MutableState<String> mutableState2, MutableState<Boolean> mutableState3, JSONObject jSONObject, boolean z) throws JSONException {
        mutableState.setValue(null);
        fontWorkspace.selectDownload(jSONObject);
        if (jSONObject.optBoolean("isPasswordProtected")) {
            mutableState2.setValue(jSONObject.getString("id"));
            FontDownloadPage$lambda$294(mutableState3, z);
        } else {
            if (z) {
                mutableState.setValue(jSONObject.getString("id"));
            }
            fontWorkspace.download(z);
        }
    }

    static final Unit FontDownloadPage$lambda$315(final FontWorkspace fontWorkspace, final MutableState mutableState, final MutableState mutableState2, final MutableState mutableState3, ColumnScope ScrollPage, Composer composer, int i) throws JSONException {
        int i2;
        final JSONObject jSONObject;
        FontWorkspace fontWorkspace2;
        Intrinsics.checkNotNullParameter(ScrollPage, "$this$ScrollPage");
        ComposerKt.sourceInformation(composer, "C357@27298L46,357@27267L603,363@27950L79,363@28064L31,363@27879L231,*368@28324L1074,378@29411L31:FontManagerScreen.kt#z4vgs6");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2058333249, i, -1, "com.example.xie.workbench.fonts.FontDownloadPage.<anonymous> (FontManagerScreen.kt:357)");
            }
            Modifier modifierNoteDemoTarget = NoteDemoControlsKt.noteDemoTarget(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "font_download_search_actions", composer, 54);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(12.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer, 6);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierNoteDemoTarget);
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
            ComposerKt.sourceInformationMarkerStart(composer, 1416606537, "C358@27441L20,358@27407L148,359@27564L296:FontManagerScreen.kt#z4vgs6");
            String downloadQuery = fontWorkspace.getDownloadQuery();
            ComposerKt.sourceInformationMarkerStart(composer, 1154076297, "CC(remember):FontManagerScreen.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(fontWorkspace);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda19
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FontManagerScreenKt.FontDownloadPage$lambda$315$lambda$304$lambda$298$lambda$297(fontWorkspace, (String) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            String str = "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh";
            String str2 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
            String str3 = "C89@4557L9:Column.kt#2w3rfo";
            String str4 = "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo";
            OutlinedTextFieldKt.OutlinedTextField(downloadQuery, (Function1<? super String, Unit>) objRememberedValue, TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "download_font_search"), false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$FontManagerScreenKt.INSTANCE.m8644getLambda$1844259249$app(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, composer, 1573248, 12582912, 0, 8257464);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_5 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(8.0f));
            String str5 = "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo";
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_5, Alignment.INSTANCE.getTop(), composer, 6);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, str);
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, companion);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, str2);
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
            ComposerKt.sourceInformationMarkerStart(composer, -1781190769, "C360@27713L17,360@27631L99,360@27814L36,360@27731L119:FontManagerScreen.kt#z4vgs6");
            Modifier modifierTestTag = TestTagKt.testTag(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), "download_search");
            boolean z = !fontWorkspace.getBusy();
            ComposerKt.sourceInformationMarkerStart(composer, -1304381334, "CC(remember):FontManagerScreen.kt#9igjgp");
            boolean zChangedInstance2 = composer.changedInstance(fontWorkspace);
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda20
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FontManagerScreenKt.m263x22f98a76(fontWorkspace);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            int i3 = 0;
            String str6 = "C101@5233L9:Row.kt#2w3rfo";
            String str7 = "CC(remember):FontManagerScreen.kt#9igjgp";
            int i4 = 1;
            ComponentsKt.PrimaryButton("搜索", modifierTestTag, z, null, (Function0) objRememberedValue2, composer, 6, 8);
            Modifier modifierTestTag2 = TestTagKt.testTag(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), "download_clear");
            boolean z2 = !fontWorkspace.getBusy();
            ComposerKt.sourceInformationMarkerStart(composer, -1304378083, str7);
            boolean zChangedInstance3 = composer.changedInstance(fontWorkspace);
            Object objRememberedValue3 = composer.rememberedValue();
            if (zChangedInstance3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function0() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda21
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FontManagerScreenKt.m264x325cd7d6(fontWorkspace);
                    }
                };
                composer.updateRememberedValue(objRememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.SecondaryButton("清空", modifierTestTag2, false, z2, (Function0) objRememberedValue3, composer, 6, 4);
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
            List listListOf = CollectionsKt.listOf((Object[]) new String[]{"热门", "最新"});
            String str8 = Intrinsics.areEqual(fontWorkspace.getDownloadSort(), "latest") ? "最新" : "热门";
            ComposerKt.sourceInformationMarkerStart(composer, 1921693422, str7);
            boolean zChangedInstance4 = composer.changedInstance(fontWorkspace);
            Object objRememberedValue4 = composer.rememberedValue();
            if (zChangedInstance4 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = new Function1() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda23
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FontManagerScreenKt.FontDownloadPage$lambda$315$lambda$306$lambda$305(fontWorkspace, (String) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue4);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.ChoiceChips(listListOf, str8, (Function1) objRememberedValue4, NoteDemoControlsKt.noteDemoTarget(TestTagKt.testTag(Modifier.INSTANCE, "download_sort"), "download_sort", composer, 54), true, composer, 24582, 0);
            Composer composer2 = composer;
            if (fontWorkspace.getCatalog().isEmpty()) {
                composer2.startReplaceGroup(1921699508);
                ComposerKt.sourceInformation(composer2, "364@28142L21");
                ComponentsKt.EmptyState("暂无可下载字体", null, null, null, composer2, 6, 14);
            } else {
                composer2.startReplaceGroup(-584775901);
            }
            composer2.endReplaceGroup();
            for (JSONObject jSONObject2 : fontWorkspace.getCatalog()) {
                String string = jSONObject2.getString("id");
                Modifier modifierTestTag3 = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, i4, null), "download_item_" + string);
                if (Intrinsics.areEqual(string, "demo-ink")) {
                    composer2.startReplaceGroup(1142330152);
                    ComposerKt.sourceInformation(composer2, "368@28350L35");
                    modifierTestTag3 = NoteDemoControlsKt.noteDemoTarget(modifierTestTag3, "font_download_row", composer2, 48);
                } else {
                    composer2.startReplaceGroup(1142331400);
                }
                composer2.endReplaceGroup();
                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_6 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(8.0f));
                ComposerKt.sourceInformationMarkerStart(composer2, 844473419, str5);
                MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_6, centerVertically, composer2, 54);
                ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, str);
                int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, i3));
                CompositionLocalMap currentCompositionLocalMap3 = composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer2, modifierTestTag3);
                Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer2, -553112988, str2);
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
                Updater.m4644setimpl(composerM4636constructorimpl3, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4644setimpl(composerM4636constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4640initimpl(composerM4636constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4642reconcileimpl(composerM4636constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4644setimpl(composerM4636constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, str6);
                RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer2, -1406078668, "C369@28506L387,373@28910L474:FontManagerScreen.kt#z4vgs6");
                Modifier modifierWeight$default = RowScope.weight$default(rowScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null);
                Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_7 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(4.0f));
                ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, str4);
                MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_7, Alignment.INSTANCE.getStart(), composer2, 6);
                ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, str);
                int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                CompositionLocalMap currentCompositionLocalMap4 = composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composer2, modifierWeight$default);
                Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer2, -553112988, str2);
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
                Updater.m4644setimpl(composerM4636constructorimpl4, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4644setimpl(composerM4636constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4640initimpl(composerM4636constructorimpl4, Integer.valueOf(iHashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4642reconcileimpl(composerM4636constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4644setimpl(composerM4636constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                String str9 = str3;
                ComposerKt.sourceInformationMarkerStart(composer2, 2093002350, str9);
                ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer2, -465063193, "C370@28654L10,370@28602L90,371@28840L10,371@28713L162:FontManagerScreen.kt#z4vgs6");
                String strOptString = jSONObject2.optString("fontName");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                String str10 = str7;
                String str11 = str5;
                str3 = str9;
                String str12 = str4;
                LocalizedUiKt.m8673UiTextIbK3jfQ(strOptString, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getTitleSmall(), false, composer, 0, 12582912, 65534);
                LocalizedUiKt.m8673UiTextIbK3jfQ(jSONObject2.optString("author") + " · " + jSONObject2.optInt("glyphCount") + " 字 · " + jSONObject2.optLong("downloadCount") + " 次下载", null, CloudColors.INSTANCE.m8559getMuted0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodySmall(), false, composer, KyberEngine.KyberPolyBytes, 0, 196602);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_8 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(8.0f));
                ComposerKt.sourceInformationMarkerStart(composer, 844473419, str11);
                Modifier.Companion companion2 = Modifier.INSTANCE;
                MeasurePolicy measurePolicyRowMeasurePolicy3 = RowKt.rowMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_8, Alignment.INSTANCE.getTop(), composer, 6);
                ComposerKt.sourceInformationMarkerStart(composer, -1159599143, str);
                i3 = 0;
                int iHashCode5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
                CompositionLocalMap currentCompositionLocalMap5 = composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composer, companion2);
                Function0<ComposeUiNode> constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer, -553112988, str2);
                if (!(composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer.startReusableNode();
                if (composer.getInserting()) {
                    composer.createNode(constructor5);
                } else {
                    composer.useNode();
                }
                Composer composerM4636constructorimpl5 = Updater.m4636constructorimpl(composer);
                Updater.m4644setimpl(composerM4636constructorimpl5, measurePolicyRowMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4644setimpl(composerM4636constructorimpl5, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4640initimpl(composerM4636constructorimpl5, Integer.valueOf(iHashCode5), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4642reconcileimpl(composerM4636constructorimpl5, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4644setimpl(composerM4636constructorimpl5, modifierMaterializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer, 1456264949, str6);
                RowScopeInstance rowScopeInstance3 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer, 784947433, "C374@28996L16,374@28985L177,375@29201L17,375@29183L183:FontManagerScreen.kt#z4vgs6");
                ComposerKt.sourceInformationMarkerStart(composer, 1272246861, str10);
                boolean zChanged = composer.changed(mutableState) | composer.changedInstance(fontWorkspace) | composer.changed(mutableState2) | composer.changed(mutableState3) | composer.changedInstance(jSONObject2);
                Object objRememberedValue5 = composer.rememberedValue();
                if (zChanged || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    i2 = 1;
                    jSONObject = jSONObject2;
                    Function0 function0 = new Function0() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda24
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FontManagerScreenKt.m265x4e886be3(jSONObject, fontWorkspace, mutableState, mutableState2, mutableState3);
                        }
                    };
                    fontWorkspace2 = fontWorkspace;
                    composer.updateRememberedValue(function0);
                    objRememberedValue5 = function0;
                } else {
                    i2 = 1;
                    jSONObject = jSONObject2;
                    fontWorkspace2 = fontWorkspace;
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                final JSONObject jSONObject3 = jSONObject;
                ButtonKt.TextButton((Function0) objRememberedValue5, TestTagKt.testTag(SizeKt.m1481heightInVpY3zN4$default(Modifier.INSTANCE, C1364Dp.m8149constructorimpl(48.0f), 0.0f, 2, null), "download_preview_" + string), !fontWorkspace2.getBusy(), null, null, null, null, PaddingKt.m1441PaddingValuesYgX7TsA(C1364Dp.m8149constructorimpl(8.0f), C1364Dp.m8149constructorimpl(8.0f)), null, ComposableSingletons$FontManagerScreenKt.INSTANCE.m8643getLambda$1503352960$app(), composer, 817889280, 376);
                ComposerKt.sourceInformationMarkerStart(composer, 1272253422, str10);
                boolean zChanged2 = composer.changed(mutableState) | composer.changedInstance(fontWorkspace2) | composer.changed(mutableState2) | composer.changed(mutableState3) | composer.changedInstance(jSONObject3);
                Object objRememberedValue6 = composer.rememberedValue();
                if (zChanged2 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    final FontWorkspace fontWorkspace3 = fontWorkspace2;
                    Function0 function1 = new Function0() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda25
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FontManagerScreenKt.m266xff7e4783(jSONObject3, fontWorkspace3, mutableState, mutableState2, mutableState3);
                        }
                    };
                    composer.updateRememberedValue(function1);
                    objRememberedValue6 = function1;
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                ButtonKt.FilledTonalButton((Function0) objRememberedValue6, TestTagKt.testTag(SizeKt.m1481heightInVpY3zN4$default(Modifier.INSTANCE, C1364Dp.m8149constructorimpl(48.0f), 0.0f, 2, null), "download_font_" + string), !fontWorkspace.getBusy(), null, null, null, null, PaddingKt.m1441PaddingValuesYgX7TsA(C1364Dp.m8149constructorimpl(12.0f), C1364Dp.m8149constructorimpl(8.0f)), null, ComposableSingletons$FontManagerScreenKt.INSTANCE.getLambda$1142318795$app(), composer, 817889280, 376);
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
                DividerKt.m2668HorizontalDivider9IZ8Weo(null, 0.0f, CloudColors.INSTANCE.m8558getLine0d7_KjU(), composer, KyberEngine.KyberPolyBytes, 3);
                composer2 = composer;
                str7 = str10;
                str6 = str6;
                str5 = str11;
                str = str;
                str2 = str2;
                str4 = str12;
                i4 = i2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit FontDownloadPage$lambda$315$lambda$304$lambda$298$lambda$297(FontWorkspace fontWorkspace, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        fontWorkspace.setDownloadQuery(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: FontDownloadPage$lambda$315$lambda$304$lambda$303$lambda$300$lambda$299 */
    static final Unit m263x22f98a76(FontWorkspace fontWorkspace) {
        fontWorkspace.loadCatalog();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: FontDownloadPage$lambda$315$lambda$304$lambda$303$lambda$302$lambda$301 */
    static final Unit m264x325cd7d6(FontWorkspace fontWorkspace) {
        fontWorkspace.setDownloadQuery("");
        fontWorkspace.loadCatalog();
        return Unit.INSTANCE;
    }

    static final Unit FontDownloadPage$lambda$315$lambda$306$lambda$305(FontWorkspace fontWorkspace, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (!fontWorkspace.getBusy()) {
            fontWorkspace.setDownloadSort(Intrinsics.areEqual(it, "最新") ? "latest" : "popular");
            fontWorkspace.loadCatalog();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: FontDownloadPage$lambda$315$lambda$314$lambda$313$lambda$312$lambda$309$lambda$308 */
    static final Unit m265x4e886be3(JSONObject jSONObject, FontWorkspace fontWorkspace, MutableState mutableState, MutableState mutableState2, MutableState mutableState3) throws JSONException {
        FontDownloadPage$act(fontWorkspace, mutableState, mutableState2, mutableState3, jSONObject, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: FontDownloadPage$lambda$315$lambda$314$lambda$313$lambda$312$lambda$311$lambda$310 */
    static final Unit m266xff7e4783(JSONObject jSONObject, FontWorkspace fontWorkspace, MutableState mutableState, MutableState mutableState2, MutableState mutableState3) throws JSONException {
        FontDownloadPage$act(fontWorkspace, mutableState, mutableState2, mutableState3, jSONObject, false);
        return Unit.INSTANCE;
    }

    static final Unit FontDownloadPage$lambda$324$lambda$318$lambda$317(MutableState mutableState) {
        mutableState.setValue(null);
        return Unit.INSTANCE;
    }

    static final Unit FontDownloadPage$lambda$324$lambda$323(final JSONObject jSONObject, final FontWorkspace fontWorkspace, final MutableState mutableState, final MutableState mutableState2, final MutableState mutableState3, ColumnScope SheetFrame, Composer composer, int i) {
        Unit unit;
        Intrinsics.checkNotNullParameter(SheetFrame, "$this$SheetFrame");
        ComposerKt.sourceInformation(composer, "C383@29599L597:FontManagerScreen.kt#z4vgs6");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(184726829, i, -1, "com.example.xie.workbench.fonts.FontDownloadPage.<anonymous>.<anonymous> (FontManagerScreen.kt:383)");
            }
            Modifier modifierTestTag = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "download_preview_content_" + jSONObject.getString("id"));
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(10.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer, 6);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierTestTag);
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
            ComposerKt.sourceInformationMarkerStart(composer, -277200254, "C384@29808L10,384@29756L91:FontManagerScreen.kt#z4vgs6");
            String strOptString = jSONObject.optString("fontName");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            LocalizedUiKt.m8673UiTextIbK3jfQ(strOptString, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getTitleMedium(), false, composer, 0, 12582912, 65534);
            GfontData downloadedPreview = fontWorkspace.getDownloadedPreview();
            if (downloadedPreview == null) {
                composer.startReplaceGroup(-277084750);
                composer.endReplaceGroup();
                unit = null;
            } else {
                composer.startReplaceGroup(-277084749);
                ComposerKt.sourceInformation(composer, "*385@29889L19");
                FontGlyphPreviewKt.FontSamplePanel(downloadedPreview, composer, 0);
                composer.endReplaceGroup();
                unit = Unit.INSTANCE;
            }
            if (unit == null) {
                if (fontWorkspace.getError() != null) {
                    composer.startReplaceGroup(-277037319);
                    ComposerKt.sourceInformation(composer, "386@29950L35,387@30072L16,387@30006L82");
                    String error = fontWorkspace.getError();
                    if (error == null) {
                        error = "";
                    }
                    LocalizedUiKt.m8673UiTextIbK3jfQ(error, null, CloudColors.INSTANCE.m8565getRed0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composer, KyberEngine.KyberPolyBytes, 0, 262138);
                    Modifier modifierTestTag2 = TestTagKt.testTag(Modifier.INSTANCE, "download_preview_retry");
                    ComposerKt.sourceInformationMarkerStart(composer, 822351751, "CC(remember):FontManagerScreen.kt#9igjgp");
                    boolean zChanged = composer.changed(mutableState) | composer.changedInstance(fontWorkspace) | composer.changed(mutableState2) | composer.changed(mutableState3) | composer.changedInstance(jSONObject);
                    Object objRememberedValue = composer.rememberedValue();
                    if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        Function0 function0 = new Function0() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda109
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return FontManagerScreenKt.m267x64eb4ab4(jSONObject, fontWorkspace, mutableState, mutableState2, mutableState3);
                            }
                        };
                        composer.updateRememberedValue(function0);
                        objRememberedValue = function0;
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComponentsKt.SecondaryButton("重新加载", modifierTestTag2, false, false, (Function0) objRememberedValue, composer, 54, 12);
                    composer.endReplaceGroup();
                } else {
                    composer.startReplaceGroup(822353054);
                    ComposerKt.sourceInformation(composer, "388@30111L71");
                    ProgressIndicatorKt.m2996CircularProgressIndicator4lLiAd8(TestTagKt.testTag(Modifier.INSTANCE, "download_preview_loading"), 0L, 0.0f, 0L, 0, 0.0f, composer, 6, 62);
                    composer.endReplaceGroup();
                }
            }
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

    /* JADX INFO: renamed from: FontDownloadPage$lambda$324$lambda$323$lambda$322$lambda$321$lambda$320 */
    static final Unit m267x64eb4ab4(JSONObject jSONObject, FontWorkspace fontWorkspace, MutableState mutableState, MutableState mutableState2, MutableState mutableState3) throws JSONException {
        FontDownloadPage$act(fontWorkspace, mutableState, mutableState2, mutableState3, jSONObject, true);
        return Unit.INSTANCE;
    }

    static final Unit FontDownloadPage$lambda$339$lambda$327$lambda$326(FontWorkspace fontWorkspace, MutableState mutableState) {
        mutableState.setValue(null);
        fontWorkspace.setDownloadPassword("");
        return Unit.INSTANCE;
    }

    static final Unit FontDownloadPage$lambda$339$lambda$335(JSONObject jSONObject, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C395@30607L48:FontManagerScreen.kt#z4vgs6");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1047526913, i, -1, "com.example.xie.workbench.fonts.FontDownloadPage.<anonymous>.<anonymous> (FontManagerScreen.kt:395)");
            }
            String strOptString = jSONObject.optString("fontName");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            LocalizedUiKt.m8673UiTextIbK3jfQ(strOptString, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composer, 0, 12582912, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit FontDownloadPage$lambda$339$lambda$338(final FontWorkspace fontWorkspace, PasswordVisualTransformation passwordVisualTransformation, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C396@30713L31,396@30676L182:FontManagerScreen.kt#z4vgs6");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1455550528, i, -1, "com.example.xie.workbench.fonts.FontDownloadPage.<anonymous>.<anonymous> (FontManagerScreen.kt:396)");
            }
            String downloadPassword = fontWorkspace.getDownloadPassword();
            ComposerKt.sourceInformationMarkerStart(composer, 1375282335, "CC(remember):FontManagerScreen.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(fontWorkspace);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FontManagerScreenKt.FontDownloadPage$lambda$339$lambda$338$lambda$337$lambda$336(fontWorkspace, (String) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            OutlinedTextFieldKt.OutlinedTextField(downloadPassword, (Function1<? super String, Unit>) objRememberedValue, TestTagKt.testTag(Modifier.INSTANCE, "download_password"), false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$FontManagerScreenKt.INSTANCE.m8645getLambda$2082373414$app(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) passwordVisualTransformation, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, composer, 1573248, 12607488, 0, 8241080);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit FontDownloadPage$lambda$339$lambda$338$lambda$337$lambda$336(FontWorkspace fontWorkspace, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        fontWorkspace.setDownloadPassword(StringsKt.take(it, 6));
        return Unit.INSTANCE;
    }

    static final Unit FontDownloadPage$lambda$339$lambda$331(final MutableState mutableState, final MutableState mutableState2, final MutableState mutableState3, final JSONObject jSONObject, final FontWorkspace fontWorkspace, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C397@30899L103,397@31095L39,397@30888L246:FontManagerScreen.kt#z4vgs6");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(584567547, i, -1, "com.example.xie.workbench.fonts.FontDownloadPage.<anonymous>.<anonymous> (FontManagerScreen.kt:397)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, -871302622, "CC(remember):FontManagerScreen.kt#9igjgp");
            boolean zChanged = composer.changed(mutableState) | composer.changed(mutableState2) | composer.changed(mutableState3) | composer.changedInstance(jSONObject) | composer.changedInstance(fontWorkspace);
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                Function0 function0 = new Function0() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda27
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FontManagerScreenKt.FontDownloadPage$lambda$339$lambda$331$lambda$329$lambda$328(jSONObject, fontWorkspace, mutableState, mutableState2, mutableState3);
                    }
                };
                composer.updateRememberedValue(function0);
                objRememberedValue = function0;
            }
            Function0 function1 = (Function0) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonKt.TextButton(function1, TestTagKt.testTag(Modifier.INSTANCE, "download_password_confirm"), !fontWorkspace.getBusy() && fontWorkspace.getDownloadPassword().length() == 6, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(224548152, true, new Function3() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda28
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return FontManagerScreenKt.FontDownloadPage$lambda$339$lambda$331$lambda$330(mutableState2, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer, 54), composer, 805306416, 504);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit FontDownloadPage$lambda$339$lambda$331$lambda$329$lambda$328(JSONObject jSONObject, FontWorkspace fontWorkspace, MutableState mutableState, MutableState mutableState2, MutableState mutableState3) throws JSONException {
        mutableState.setValue(null);
        if (FontDownloadPage$lambda$293(mutableState2)) {
            mutableState3.setValue(jSONObject.getString("id"));
        }
        fontWorkspace.download(FontDownloadPage$lambda$293(mutableState2));
        return Unit.INSTANCE;
    }

    static final Unit FontDownloadPage$lambda$339$lambda$331$lambda$330(MutableState mutableState, RowScope TextButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
        ComposerKt.sourceInformation(composer, "C397@31096L37:FontManagerScreen.kt#z4vgs6");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(224548152, i, -1, "com.example.xie.workbench.fonts.FontDownloadPage.<anonymous>.<anonymous>.<anonymous> (FontManagerScreen.kt:397)");
            }
            LocalizedUiKt.m8673UiTextIbK3jfQ(FontDownloadPage$lambda$293(mutableState) ? "预览" : "下载", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit FontDownloadPage$lambda$339$lambda$334(final MutableState mutableState, final FontWorkspace fontWorkspace, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C398@31175L43,398@31164L67:FontManagerScreen.kt#z4vgs6");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-231479683, i, -1, "com.example.xie.workbench.fonts.FontDownloadPage.<anonymous>.<anonymous> (FontManagerScreen.kt:398)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, 886324456, "CC(remember):FontManagerScreen.kt#9igjgp");
            boolean zChanged = composer.changed(mutableState) | composer.changedInstance(fontWorkspace);
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda36
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FontManagerScreenKt.FontDownloadPage$lambda$339$lambda$334$lambda$333$lambda$332(fontWorkspace, mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$FontManagerScreenKt.INSTANCE.m8649getLambda$591499078$app(), composer, 805306368, Videoio.CAP_PROP_XI_DEBOUNCE_POL);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit FontDownloadPage$lambda$339$lambda$334$lambda$333$lambda$332(FontWorkspace fontWorkspace, MutableState mutableState) {
        mutableState.setValue(null);
        fontWorkspace.setDownloadPassword("");
        return Unit.INSTANCE;
    }

    public static final void CapturePanel(final FontWorkspace w, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(w, "w");
        Composer composerStartRestartGroup = composer.startRestartGroup(-252541012);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(CapturePanel)N(w):FontManagerScreen.kt#z4vgs6");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(w) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-252541012, i2, -1, "com.example.xie.workbench.fonts.CapturePanel (FontManagerScreen.kt:403)");
            }
            String captureUrl = w.getCaptureUrl();
            if (captureUrl == null) {
                composerStartRestartGroup.startReplaceGroup(1333494360);
            } else {
                composerStartRestartGroup.startReplaceGroup(1333494361);
                ComposerKt.sourceInformation(composerStartRestartGroup, "*405@31336L66,406@31480L10,406@31411L90");
                Modifier modifierTestTag = TestTagKt.testTag(Modifier.INSTANCE, "font_capture_qr");
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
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
                Updater.m4644setimpl(composerM4636constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4644setimpl(composerM4636constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4640initimpl(composerM4636constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4642reconcileimpl(composerM4636constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4644setimpl(composerM4636constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 474736739, "C405@31377L24:FontManagerScreen.kt#z4vgs6");
                PhotoPanelsKt.QrPreview(captureUrl, "扫码录入二维码", null, composerStartRestartGroup, 48, 4);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                LocalizedUiKt.m8673UiTextIbK3jfQ("已收到 " + w.getCaptureCount() + " / " + w.getCaptureTotal(), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, MaterialTheme.$stable).getBodySmall(), false, composerStartRestartGroup, 0, 0, 196606);
                composerStartRestartGroup = composerStartRestartGroup;
            }
            composerStartRestartGroup.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda113
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FontManagerScreenKt.CapturePanel$lambda$343(w, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean GlyphCanvas$lambda$257(State<Boolean> state) {
        return state.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Function1<List<PenPoint>, Unit> GlyphCanvas$lambda$260(State<? extends Function1<? super List<PenPoint>, Unit>> state) {
        return (Function1) state.getValue();
    }
}
