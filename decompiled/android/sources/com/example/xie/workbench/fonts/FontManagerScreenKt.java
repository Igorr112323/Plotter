package com.example.xie.workbench.fonts;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.net.Uri;
import androidx.activity.compose.ManagedActivityResultLauncher;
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
import androidx.compose.foundation.lazy.grid.GridCells;
import androidx.compose.foundation.lazy.grid.LazyGridDslKt;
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
import androidx.compose.material3.SliderKt;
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
import androidx.compose.p000ui.unit.C0747Dp;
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
import androidx.profileinstaller.ProfileVerifier;
import com.example.xie.p003ui.theme.CloudColors;
import com.example.xie.workbench.BundledFont;
import com.example.xie.workbench.BundledFontCatalog;
import com.example.xie.workbench.ComponentsKt;
import com.example.xie.workbench.DeviceSettingsScreensKt;
import com.example.xie.workbench.EditorSheetsKt;
import com.example.xie.workbench.FontGlyphPreviewKt;
import com.example.xie.workbench.Glyph;
import com.example.xie.workbench.NoteDemoControlsKt;
import com.example.xie.workbench.NoteDemoScene;
import com.example.xie.workbench.NoteDemoStep;
import com.example.xie.workbench.Route;
import com.example.xie.workbench.SaveFeedbackKt;
import com.example.xie.workbench.SaveFeedbackState;
import com.example.xie.workbench.WorkbenchState;
import com.example.xie.workbench.auth.AuthenticationState;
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
import org.json.JSONObject;
import org.opencv.videoio.Videoio;

/* compiled from: FontManagerScreen.kt */
@Metadata(m443d1 = {"\u0000|\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a#\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007¢\u0006\u0002\u0010\u0006\u001a\u001b\u0010\u0007\u001a\u00020\u00012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0001¢\u0006\u0002\u0010\t\u001a+\u0010\n\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\f2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0001¢\u0006\u0002\u0010\r\u001a%\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0003¢\u0006\u0002\u0010\u0012\u001a/\u0010\u0013\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00112\b\b\u0002\u0010\u0017\u001a\u00020\u0018H\u0003¢\u0006\u0002\u0010\u0019\u001a+\u0010\u001a\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u00112\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0003¢\u0006\u0002\u0010\u001d\u001a\u001d\u0010\u001e\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\fH\u0001¢\u0006\u0002\u0010\u001f\u001aJ\u0010 \u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u00112\b\u0010!\u001a\u0004\u0018\u00010\"2\u0006\u0010#\u001a\u00020$2\u0011\u0010%\u001a\r\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\u0002\b&H\u0003¢\u0006\u0002\u0010'\u001a\u0015\u0010(\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\fH\u0001¢\u0006\u0002\u0010)\u001a\u0015\u0010*\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\fH\u0001¢\u0006\u0002\u0010)¨\u0006+²\u0006\f\u0010,\u001a\u0004\u0018\u00010-X\u008a\u008e\u0002²\u0006\n\u0010.\u001a\u00020-X\u008a\u008e\u0002²\u0006\n\u0010/\u001a\u00020-X\u008a\u008e\u0002²\u0006\n\u00100\u001a\u00020-X\u008a\u008e\u0002²\u0006\n\u00101\u001a\u000202X\u008a\u008e\u0002²\u0006\n\u00103\u001a\u00020\u0011X\u008a\u008e\u0002²\u0006\f\u0010!\u001a\u0004\u0018\u00010\"X\u008a\u008e\u0002²\u0006\n\u00104\u001a\u00020\u0011X\u008a\u008e\u0002²\u0006\n\u0010#\u001a\u00020$X\u008a\u008e\u0002²\u0006\n\u00105\u001a\u00020\u0011X\u008a\u008e\u0002²\u0006\n\u00106\u001a\u000207X\u008a\u008e\u0002²\u0006\f\u00108\u001a\u0004\u0018\u000109X\u008a\u008e\u0002²\u0006\n\u0010:\u001a\u000202X\u008a\u008e\u0002²\u0006\u0010\u0010;\u001a\b\u0012\u0004\u0012\u00020=0<X\u008a\u008e\u0002²\u0006\u0010\u0010>\u001a\b\u0012\u0004\u0012\u00020=0<X\u008a\u008e\u0002²\u0006\n\u0010?\u001a\u00020\u0011X\u008a\u0084\u0002²\u0006\u001c\u0010@\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020=0<\u0012\u0004\u0012\u00020\u00010AX\u008a\u0084\u0002²\u0006\f\u0010B\u001a\u0004\u0018\u00010-X\u008a\u008e\u0002²\u0006\f\u0010C\u001a\u0004\u0018\u00010-X\u008a\u008e\u0002²\u0006\n\u0010D\u001a\u00020\u0011X\u008a\u008e\u0002"}, m444d2 = {"FontManagerScreen", "", "state", "Lcom/example/xie/workbench/WorkbenchState;", "onImport", "Lkotlin/Function0;", "(Lcom/example/xie/workbench/WorkbenchState;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "FontManagerLogin", "onLogin", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "FontManagerContent", "workspace", "Lcom/example/xie/workbench/fonts/FontWorkspace;", "(Lcom/example/xie/workbench/WorkbenchState;Lcom/example/xie/workbench/fonts/FontWorkspace;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "GlyphRecordingPage", OperatorName.SET_LINE_WIDTH, "formula", "", "(Lcom/example/xie/workbench/WorkbenchState;Lcom/example/xie/workbench/fonts/FontWorkspace;ZLandroidx/compose/runtime/Composer;I)V", "GlyphToolButton", "tool", "Lcom/example/xie/workbench/fonts/GlyphTool;", "enabled", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/example/xie/workbench/fonts/FontWorkspace;Lcom/example/xie/workbench/fonts/GlyphTool;ZLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "FontIdentity", "editable", "onDelete", "(Lcom/example/xie/workbench/fonts/FontWorkspace;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "AiFontPage", "(Lcom/example/xie/workbench/WorkbenchState;Lcom/example/xie/workbench/fonts/FontWorkspace;Landroidx/compose/runtime/Composer;I)V", "GlyphCanvas", "background", "Landroid/graphics/Bitmap;", "alpha", "", "tools", "Landroidx/compose/runtime/Composable;", "(Lcom/example/xie/workbench/fonts/FontWorkspace;ZZLandroid/graphics/Bitmap;FLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "FontDownloadPage", "(Lcom/example/xie/workbench/fonts/FontWorkspace;Landroidx/compose/runtime/Composer;I)V", "CapturePanel", "app", "dialog", "", "value", "charInput", "filter", "rootPage", "", "captureDialog", "backgroundMenu", "deleting", "canvasSize", "Landroidx/compose/ui/unit/IntSize;", "live", "Lcom/example/xie/workbench/fonts/NaturalInkStroke;", "liveRevision", "penNodes", "", "Lcom/example/xie/workbench/writing/PenPoint;", "penHandles", "latestEditable", "latestAdd", "Lkotlin/Function1;", "previewFontId", "passwordFontId", "passwordPreview"}, m445k = 2, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class FontManagerScreenKt {

    /* compiled from: FontManagerScreen.kt */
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
                iArr[FontManagerPage.f251Ai.ordinal()] = 5;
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

    public static final void FontManagerScreen(final WorkbenchState state, final Function0<Unit> onImport, Composer composer, final int i) {
        int i2;
        ScopeUpdateScope endRestartGroup;
        Function2<? super Composer, ? super Integer, Unit> function2;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(onImport, "onImport");
        Composer startRestartGroup = composer.startRestartGroup(1308272140);
        ComposerKt.sourceInformation(startRestartGroup, "C(FontManagerScreen)N(state,onImport)55@2455L46:FontManagerScreen.kt#z4vgs6");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(state) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changedInstance(onImport) ? 32 : 16;
        }
        if (!startRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1308272140, i2, -1, "com.example.xie.workbench.fonts.FontManagerScreen (FontManagerScreen.kt:47)");
            }
            FontWorkspace fontWorkspace = state.getFontWorkspace();
            if (state.getAuthentication() != null) {
                AuthenticationState authentication = state.getAuthentication();
                if ((authentication != null ? authentication.getUsername() : null) == null) {
                    startRestartGroup.startReplaceGroup(-2092661817);
                    ComposerKt.sourceInformation(startRestartGroup, "50@2177L31,50@2160L48");
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1175883061, "CC(remember):FontManagerScreen.kt#9igjgp");
                    boolean changedInstance = startRestartGroup.changedInstance(state);
                    Object rememberedValue = startRestartGroup.rememberedValue();
                    if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                        rememberedValue = new Function0() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda114
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return FontManagerScreenKt.FontManagerScreen$lambda$1$lambda$0(WorkbenchState.this);
                            }
                        };
                        startRestartGroup.updateRememberedValue(rememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    FontManagerLogin((Function0) rememberedValue, startRestartGroup, 0);
                    startRestartGroup.endReplaceGroup();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    endRestartGroup = startRestartGroup.endRestartGroup();
                    if (endRestartGroup != null) {
                        function2 = new Function2() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda115
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return FontManagerScreenKt.FontManagerScreen$lambda$2(WorkbenchState.this, onImport, i, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        };
                        endRestartGroup.updateScope(function2);
                    }
                    return;
                }
            }
            startRestartGroup.startReplaceGroup(-2094798058);
            startRestartGroup.endReplaceGroup();
            if (fontWorkspace == null) {
                startRestartGroup.startReplaceGroup(-2092555983);
                ComposerKt.sourceInformation(startRestartGroup, "53@2279L7,54@2306L136,54@2295L147");
                ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object consume = startRestartGroup.consume(localContext);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                final Context context = (Context) consume;
                ComponentsKt.m8571ScrollPageuFdPcIQ(null, 0.0f, ComposableLambdaKt.rememberComposableLambda(1844258489, true, new Function3() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda116
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return FontManagerScreenKt.FontManagerScreen$lambda$5(WorkbenchState.this, context, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, startRestartGroup, 54), startRestartGroup, KyberEngine.KyberPolyBytes, 3);
                startRestartGroup.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                endRestartGroup = startRestartGroup.endRestartGroup();
                if (endRestartGroup != null) {
                    function2 = new Function2() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda117
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return FontManagerScreenKt.FontManagerScreen$lambda$6(WorkbenchState.this, onImport, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    };
                    endRestartGroup.updateScope(function2);
                }
                return;
            }
            startRestartGroup.startReplaceGroup(-2094798058);
            startRestartGroup.endReplaceGroup();
            FontManagerContent(state, fontWorkspace, onImport, startRestartGroup, ((i2 << 3) & 896) | (i2 & 14));
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            function2 = new Function2() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda118
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FontManagerScreenKt.FontManagerScreen$lambda$7(WorkbenchState.this, onImport, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            };
            endRestartGroup.updateScope(function2);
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
            boolean changedInstance = composer.changedInstance(workbenchState) | composer.changedInstance(context);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda80
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FontManagerScreenKt.FontManagerScreen$lambda$5$lambda$4$lambda$3(WorkbenchState.this, context);
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.SecondaryButton("重新读取", null, false, false, (Function0) rememberedValue, composer, 6, 14);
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
        Composer startRestartGroup = composer.startRestartGroup(400567021);
        ComposerKt.sourceInformation(startRestartGroup, "C(FontManagerLogin)N(onLogin)60@2585L123,60@2574L134:FontManagerScreen.kt#z4vgs6");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(onLogin) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(400567021, i2, -1, "com.example.xie.workbench.fonts.FontManagerLogin (FontManagerScreen.kt:59)");
            }
            ComponentsKt.m8571ScrollPageuFdPcIQ(null, 0.0f, ComposableLambdaKt.rememberComposableLambda(1479138120, true, new Function3() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda44
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return FontManagerScreenKt.FontManagerLogin$lambda$8(Function0.this, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, startRestartGroup, 54), startRestartGroup, KyberEngine.KyberPolyBytes, 3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda55
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FontManagerScreenKt.FontManagerLogin$lambda$9(Function0.this, i, (Composer) obj, ((Integer) obj2).intValue());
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
        Function0<Unit> function02;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(workspace, "workspace");
        Intrinsics.checkNotNullParameter(onImport, "onImport");
        Composer startRestartGroup = composer.startRestartGroup(1443687487);
        ComposerKt.sourceInformation(startRestartGroup, "C(FontManagerContent)N(state,workspace,onImport)69@2873L2667,101@5545L51,102@5601L50:FontManagerScreen.kt#z4vgs6");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(state) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changedInstance(workspace) ? 32 : 16;
        }
        if ((i & KyberEngine.KyberPolyBytes) == 0) {
            i2 |= startRestartGroup.changedInstance(onImport) ? 256 : 128;
        }
        if (startRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1443687487, i2, -1, "com.example.xie.workbench.fonts.FontManagerContent (FontManagerScreen.kt:68)");
            }
            Modifier testTag = TestTagKt.testTag(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), "font_manager_screen");
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), startRestartGroup, 0);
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
            Updater.m4644setimpl(m4636constructorimpl, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(m4636constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(m4636constructorimpl, Integer.valueOf(hashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(m4636constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(m4636constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -923472483, "C70@3011L325,70@2945L391,80@4096L460:FontManagerScreen.kt#z4vgs6");
            int i5 = i2;
            TabRowKt.m3243PrimaryScrollableTabRowcx2KkNY(workspace.getPage().ordinal(), null, null, 0L, 0L, C0747Dp.m8149constructorimpl(12.0f), null, null, 0.0f, ComposableLambdaKt.rememberComposableLambda(-1435837393, true, new Function2() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda95
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FontManagerScreenKt.FontManagerContent$lambda$29$lambda$14(FontWorkspace.this, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, startRestartGroup, 54), startRestartGroup, 805502976, Videoio.CAP_PROP_XI_SHARPNESS);
            if (workspace.getGenerating() || !(workspace.getBusy() || state.getFontImportBusy())) {
                composer2 = startRestartGroup;
                i3 = -926475175;
                composer2.startReplaceGroup(-926475175);
            } else {
                startRestartGroup.startReplaceGroup(1078601590);
                ComposerKt.sourceInformation(startRestartGroup, "77@3410L77");
                i3 = -926475175;
                ProgressIndicatorKt.m3009LinearProgressIndicatorrIrjwxo(TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "font_manager_busy"), 0L, 0L, 0, 0.0f, startRestartGroup, 6, 30);
                composer2 = startRestartGroup;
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
                startRestartGroup = composer2;
            } else {
                composer2.startReplaceGroup(-922938664);
                ComposerKt.sourceInformation(composer2, "*78@3568L275");
                Modifier testTag2 = TestTagKt.testTag(PaddingKt.m1449paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), C0747Dp.m8149constructorimpl(18.0f), 0.0f, 2, null), "font_manager_error_banner");
                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart(composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer2, 48);
                ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer2, testTag2);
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
                Composer m4636constructorimpl2 = Updater.m4636constructorimpl(composer2);
                Updater.m4644setimpl(m4636constructorimpl2, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4644setimpl(m4636constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4640initimpl(m4636constructorimpl2, Integer.valueOf(hashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4642reconcileimpl(m4636constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4644setimpl(m4636constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer2, -957974929, "C78@3770L10,78@3705L86,78@3803L26,78@3792L50:FontManagerScreen.kt#z4vgs6");
                Composer composer3 = composer2;
                str2 = "CC(remember):FontManagerScreen.kt#9igjgp";
                str3 = "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh";
                i4 = i3;
                LocalizedUiKt.m8673UiTextIbK3jfQ(str4, RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), CloudColors.INSTANCE.m8565getRed0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodySmall(), false, composer3, KyberEngine.KyberPolyBytes, 0, 196600);
                startRestartGroup = composer3;
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1216026597, str2);
                boolean changedInstance = startRestartGroup.changedInstance(workspace);
                Object rememberedValue = startRestartGroup.rememberedValue();
                if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function0() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda96
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FontManagerScreenKt.m269x6b9571b9(FontWorkspace.this);
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ButtonKt.TextButton((Function0) rememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$FontManagerScreenKt.INSTANCE.m8638getLambda$1046272984$app(), startRestartGroup, 805306368, Videoio.CAP_PROP_XI_DEBOUNCE_POL);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                startRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                Unit unit = Unit.INSTANCE;
                startRestartGroup.endReplaceGroup();
                Unit unit2 = Unit.INSTANCE;
            }
            if (workspace.getGenerating() || workspace.getPage() == FontManagerPage.Recording) {
                startRestartGroup.startReplaceGroup(i4);
            } else {
                startRestartGroup.startReplaceGroup(1078618589);
                ComposerKt.sourceInformation(startRestartGroup, "");
                String status = workspace.getStatus();
                if (status == null) {
                    startRestartGroup.startReplaceGroup(-922562108);
                    startRestartGroup.endReplaceGroup();
                } else {
                    startRestartGroup.startReplaceGroup(-922562107);
                    ComposerKt.sourceInformation(startRestartGroup, "*79@4051L10,79@3943L143");
                    Composer composer4 = startRestartGroup;
                    LocalizedUiKt.m8673UiTextIbK3jfQ(status, TestTagKt.testTag(PaddingKt.m1448paddingVpY3zN4(Modifier.INSTANCE, C0747Dp.m8149constructorimpl(18.0f), C0747Dp.m8149constructorimpl(4.0f)), "font_manager_status"), CloudColors.INSTANCE.m8559getMuted0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(startRestartGroup, MaterialTheme.$stable).getBodySmall(), false, composer4, Videoio.CAP_PROP_XI_DECIMATION_VERTICAL, 0, 196600);
                    startRestartGroup = composer4;
                    Unit unit3 = Unit.INSTANCE;
                    startRestartGroup.endReplaceGroup();
                    Unit unit4 = Unit.INSTANCE;
                }
            }
            startRestartGroup.endReplaceGroup();
            Modifier weight$default = ColumnScope.weight$default(columnScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            String str5 = str3;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, str5);
            int hashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap3 = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier3 = ComposedModifierKt.materializeModifier(startRestartGroup, weight$default);
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, str);
            if (!(startRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            startRestartGroup.startReusableNode();
            if (startRestartGroup.getInserting()) {
                startRestartGroup.createNode(constructor3);
            } else {
                startRestartGroup.useNode();
            }
            Composer m4636constructorimpl3 = Updater.m4636constructorimpl(startRestartGroup);
            Updater.m4644setimpl(m4636constructorimpl3, maybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(m4636constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(m4636constructorimpl3, Integer.valueOf(hashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(m4636constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(m4636constructorimpl3, materializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -237554715, "C:FontManagerScreen.kt#z4vgs6");
            int i6 = WhenMappings.$EnumSwitchMapping$0[workspace.getPage().ordinal()];
            if (i6 != 1) {
                if (i6 == 2) {
                    startRestartGroup.startReplaceGroup(1516361708);
                    ComposerKt.sourceInformation(startRestartGroup, "83@4275L41");
                    GlyphRecordingPage(state, workspace, false, startRestartGroup, (i5 & 14) | KyberEngine.KyberPolyBytes | (i5 & 112));
                    startRestartGroup.endReplaceGroup();
                    Unit unit5 = Unit.INSTANCE;
                } else if (i6 == 3) {
                    startRestartGroup.startReplaceGroup(1516364363);
                    ComposerKt.sourceInformation(startRestartGroup, "84@4358L40");
                    GlyphRecordingPage(state, workspace, true, startRestartGroup, (i5 & 14) | KyberEngine.KyberPolyBytes | (i5 & 112));
                    startRestartGroup.endReplaceGroup();
                    Unit unit6 = Unit.INSTANCE;
                } else if (i6 == 4) {
                    startRestartGroup.startReplaceGroup(1516367006);
                    ComposerKt.sourceInformation(startRestartGroup, "85@4441L27");
                    FontDownloadPage(workspace, startRestartGroup, (i5 >> 3) & 14);
                    startRestartGroup.endReplaceGroup();
                    Unit unit7 = Unit.INSTANCE;
                } else {
                    if (i6 != 5) {
                        startRestartGroup.startReplaceGroup(1516357598);
                        startRestartGroup.endReplaceGroup();
                        throw new NoWhenBranchMatchedException();
                    }
                    startRestartGroup.startReplaceGroup(1516369054);
                    ComposerKt.sourceInformation(startRestartGroup, "86@4505L27");
                    AiFontPage(state, workspace, startRestartGroup, i5 & 126);
                    startRestartGroup.endReplaceGroup();
                    Unit unit8 = Unit.INSTANCE;
                }
                function02 = onImport;
            } else {
                startRestartGroup.startReplaceGroup(1516359236);
                ComposerKt.sourceInformation(startRestartGroup, "82@4198L33");
                function02 = onImport;
                DeviceSettingsScreensKt.FontLibraryScreen(state, function02, startRestartGroup, (i5 & 14) | ((i5 >> 3) & 112), 0);
                startRestartGroup.endReplaceGroup();
                Unit unit9 = Unit.INSTANCE;
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            startRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            if (workspace.getGenerating()) {
                startRestartGroup.startReplaceGroup(1078640186);
                ComposerKt.sourceInformation(startRestartGroup, "89@4589L945");
                Modifier testTag3 = TestTagKt.testTag(WindowInsetsPadding_androidKt.imePadding(BackgroundKt.m893backgroundbw27NRU$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), CloudColors.INSTANCE.m8567getSurface0d7_KjU(), null, 2, null)), "ai_generation_footer");
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), startRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, str5);
                int hashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap4 = startRestartGroup.getCurrentCompositionLocalMap();
                Modifier materializeModifier4 = ComposedModifierKt.materializeModifier(startRestartGroup, testTag3);
                Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, str);
                if (!(startRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                startRestartGroup.startReusableNode();
                if (startRestartGroup.getInserting()) {
                    startRestartGroup.createNode(constructor4);
                } else {
                    startRestartGroup.useNode();
                }
                Composer m4636constructorimpl4 = Updater.m4636constructorimpl(startRestartGroup);
                Updater.m4644setimpl(m4636constructorimpl4, columnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4644setimpl(m4636constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4640initimpl(m4636constructorimpl4, Integer.valueOf(hashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4642reconcileimpl(m4636constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4644setimpl(m4636constructorimpl4, materializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -793581715, "C90@4702L31,91@4746L778:FontManagerScreen.kt#z4vgs6");
                Composer composer5 = startRestartGroup;
                DividerKt.m2668HorizontalDivider9IZ8Weo(null, 0.0f, CloudColors.INSTANCE.m8558getLine0d7_KjU(), composer5, KyberEngine.KyberPolyBytes, 3);
                Modifier m1448paddingVpY3zN4 = PaddingKt.m1448paddingVpY3zN4(Modifier.INSTANCE, C0747Dp.m8149constructorimpl(18.0f), C0747Dp.m8149constructorimpl(12.0f));
                Arrangement.HorizontalOrVertical m1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C0747Dp.m8149constructorimpl(8.0f));
                ComposerKt.sourceInformationMarkerStart(composer5, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy columnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(m1317spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer5, 6);
                ComposerKt.sourceInformationMarkerStart(composer5, -1159599143, str5);
                int hashCode5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer5, 0));
                CompositionLocalMap currentCompositionLocalMap5 = composer5.getCurrentCompositionLocalMap();
                Modifier materializeModifier5 = ComposedModifierKt.materializeModifier(composer5, m1448paddingVpY3zN4);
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
                Composer m4636constructorimpl5 = Updater.m4636constructorimpl(composer5);
                Updater.m4644setimpl(m4636constructorimpl5, columnMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4644setimpl(m4636constructorimpl5, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4640initimpl(m4636constructorimpl5, Integer.valueOf(hashCode5), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4642reconcileimpl(m4636constructorimpl5, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4644setimpl(m4636constructorimpl5, materializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer5, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer5, 863082488, "C92@4869L195,94@5081L429:FontManagerScreen.kt#z4vgs6");
                AiGenerationVisualsKt.AiGenerationProgress(workspace.getGenerationVisual(), workspace.getGenerationStyleCount(), workspace.getGenerationProgress(), SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), workspace.getGenerationCancelling(), composer5, 3072, 0);
                Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                Arrangement.HorizontalOrVertical m1317spacedBy0680j_42 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C0747Dp.m8149constructorimpl(8.0f));
                Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart(composer5, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(m1317spacedBy0680j_42, centerVertically2, composer5, 54);
                ComposerKt.sourceInformationMarkerStart(composer5, -1159599143, str5);
                int hashCode6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer5, 0));
                CompositionLocalMap currentCompositionLocalMap6 = composer5.getCurrentCompositionLocalMap();
                Modifier materializeModifier6 = ComposedModifierKt.materializeModifier(composer5, fillMaxWidth$default);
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
                Composer m4636constructorimpl6 = Updater.m4636constructorimpl(composer5);
                Updater.m4644setimpl(m4636constructorimpl6, rowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4644setimpl(m4636constructorimpl6, currentCompositionLocalMap6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4640initimpl(m4636constructorimpl6, Integer.valueOf(hashCode6), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4642reconcileimpl(m4636constructorimpl6, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4644setimpl(m4636constructorimpl6, materializeModifier6, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer5, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer5, 1503678835, "C95@5341L30,95@5226L145,96@5403L14,96@5392L100:FontManagerScreen.kt#z4vgs6");
                Modifier testTag4 = TestTagKt.testTag(RowScope.weight$default(rowScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null), "cancel_ai_generation");
                boolean z = !workspace.getGenerationCancelling();
                ComposerKt.sourceInformationMarkerStart(composer5, -782774780, str2);
                boolean changedInstance2 = composer5.changedInstance(workspace);
                Object rememberedValue2 = composer5.rememberedValue();
                if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue2 = new Function0() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda97
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FontManagerScreenKt.m270x68f2eb08(FontWorkspace.this);
                        }
                    };
                    composer5.updateRememberedValue(rememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composer5);
                ComponentsKt.SecondaryButton("取消生成", testTag4, false, z, (Function0) rememberedValue2, composer5, 6, 4);
                ComposerKt.sourceInformationMarkerStart(composer5, -782772812, str2);
                boolean changedInstance3 = composer5.changedInstance(state);
                Object rememberedValue3 = composer5.rememberedValue();
                if (changedInstance3 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue3 = new Function0() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda98
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FontManagerScreenKt.m271x92bc508c(WorkbenchState.this);
                        }
                    };
                    composer5.updateRememberedValue(rememberedValue3);
                }
                ComposerKt.sourceInformationMarkerEnd(composer5);
                startRestartGroup = composer5;
                function0 = onImport;
                ButtonKt.TextButton((Function0) rememberedValue3, RowScope.weight$default(rowScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null), !workspace.getGenerationCancelling(), null, null, null, null, null, null, ComposableSingletons$FontManagerScreenKt.INSTANCE.getLambda$2129899689$app(), startRestartGroup, 805306368, 504);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                startRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                startRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                startRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            } else {
                function0 = function02;
                startRestartGroup.startReplaceGroup(i4);
            }
            startRestartGroup.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            startRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            int i7 = (i5 >> 3) & 14;
            AiGenerationResultsKt.AiGenerationResults(workspace, state.getCanManageFonts(), startRestartGroup, i7);
            FontPurchaseDialogKt.FontPurchaseDialog(workspace, state.getCanManageFonts(), startRestartGroup, i7);
            if (Intrinsics.areEqual(workspace.getError(), FontWorkspaceKt.FONT_NAME_EXISTS_MESSAGE)) {
                startRestartGroup.startReplaceGroup(-905602258);
                ComposerKt.sourceInformation(startRestartGroup, "104@5739L26,106@5910L99,103@5701L309");
                Modifier testTag5 = TestTagKt.testTag(Modifier.INSTANCE, "font_name_conflict_dialog");
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 109335289, str2);
                boolean changedInstance4 = startRestartGroup.changedInstance(workspace);
                Object rememberedValue4 = startRestartGroup.rememberedValue();
                if (changedInstance4 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue4 = new Function0() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda100
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FontManagerScreenKt.FontManagerContent$lambda$31$lambda$30(FontWorkspace.this);
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue4);
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                Composer composer6 = startRestartGroup;
                AndroidAlertDialog_androidKt.m2334AlertDialogOix01E0((Function0) rememberedValue4, ComposableLambdaKt.rememberComposableLambda(-71694516, true, new Function2() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda101
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return FontManagerScreenKt.FontManagerContent$lambda$34(FontWorkspace.this, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, startRestartGroup, 54), testTag5, null, null, ComposableSingletons$FontManagerScreenKt.INSTANCE.getLambda$617961808$app(), ComposableSingletons$FontManagerScreenKt.INSTANCE.getLambda$790375889$app(), null, 0L, 0L, 0L, 0L, 0.0f, null, composer6, 1769904, 0, 16280);
                startRestartGroup = composer6;
            } else {
                startRestartGroup.startReplaceGroup(-911268221);
            }
            startRestartGroup.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            function0 = onImport;
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda102
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FontManagerScreenKt.FontManagerContent$lambda$35(WorkbenchState.this, workspace, function0, i, (Composer) obj, ((Integer) obj2).intValue());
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
            for (final FontManagerPage fontManagerPage : FontManagerPage.getEntries()) {
                String str = "font_page_" + fontManagerPage.name();
                boolean z2 = fontWorkspace.getPage() == fontManagerPage ? z : false;
                Modifier noteDemoTarget = NoteDemoControlsKt.noteDemoTarget(TestTagKt.testTag(Modifier.INSTANCE, str), str, composer2, 0);
                ComposerKt.sourceInformationMarkerStart(composer2, -874633218, "CC(remember):FontManagerScreen.kt#9igjgp");
                boolean changedInstance = composer2.changedInstance(fontWorkspace) | composer2.changed(fontManagerPage.ordinal());
                Object rememberedValue = composer2.rememberedValue();
                if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function0() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda93
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FontManagerScreenKt.m268x46b08c63(FontWorkspace.this, fontManagerPage);
                        }
                    };
                    composer2.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                TabKt.m3232TabwqdebIU(z2, (Function0) rememberedValue, noteDemoTarget, false, ComposableLambdaKt.rememberComposableLambda(494121931, z, new Function2() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda94
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return FontManagerScreenKt.FontManagerContent$lambda$29$lambda$14$lambda$13$lambda$12(FontManagerPage.this, (Composer) obj, ((Integer) obj2).intValue());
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

    /* renamed from: FontManagerContent$lambda$29$lambda$14$lambda$13$lambda$11$lambda$10 */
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

    /* renamed from: FontManagerContent$lambda$29$lambda$19$lambda$18$lambda$17$lambda$16 */
    static final Unit m269x6b9571b9(FontWorkspace fontWorkspace) {
        fontWorkspace.dismissError();
        return Unit.INSTANCE;
    }

    /* renamed from: FontManagerContent$lambda$29$lambda$28$lambda$27$lambda$26$lambda$23$lambda$22 */
    static final Unit m270x68f2eb08(FontWorkspace fontWorkspace) {
        fontWorkspace.cancelGeneration();
        return Unit.INSTANCE;
    }

    /* renamed from: FontManagerContent$lambda$29$lambda$28$lambda$27$lambda$26$lambda$25$lambda$24 */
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
            boolean changedInstance = composer.changedInstance(fontWorkspace);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda26
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FontManagerScreenKt.FontManagerContent$lambda$34$lambda$33$lambda$32(FontWorkspace.this);
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonKt.TextButton((Function0) rememberedValue, TestTagKt.testTag(Modifier.INSTANCE, "font_name_conflict_confirm"), false, null, null, null, null, null, null, ComposableSingletons$FontManagerScreenKt.INSTANCE.getLambda$1929239881$app(), composer, 805306416, Videoio.CAP_PROP_XI_DEBOUNCE_T0);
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

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    private static final void GlyphRecordingPage(com.example.xie.workbench.WorkbenchState r32, com.example.xie.workbench.fonts.FontWorkspace r33, boolean r34, androidx.compose.runtime.Composer r35, int r36) {
        /*
            Method dump skipped, instructions count: 1476
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.fonts.FontManagerScreenKt.GlyphRecordingPage(com.example.xie.workbench.WorkbenchState, com.example.xie.workbench.fonts.FontWorkspace, boolean, androidx.compose.runtime.Composer, int):void");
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

    /* JADX WARN: Type inference failed for: r13v24 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5, types: [boolean, int] */
    static final Unit GlyphRecordingPage$lambda$158(final boolean z, final FontWorkspace fontWorkspace, final boolean z2, final MutableState mutableState, final GlyphProject glyphProject, final MutableFloatState mutableFloatState, final SaveFeedbackState saveFeedbackState, final MutableState mutableState2, final MutableIntState mutableIntState, final MutableState mutableState3, final MutableState mutableState4, final MutableState mutableState5, final NoteDemoStep noteDemoStep, final ManagedActivityResultLauncher managedActivityResultLauncher, final MutableState mutableState6, final WorkbenchState workbenchState, final MutableState mutableState7, ColumnScope ScrollPage, Composer composer, int i) {
        boolean z3;
        String str;
        String str2;
        String str3;
        boolean z4;
        Composer composer2;
        String str4;
        String str5;
        FontWorkspace fontWorkspace2;
        Composer composer3;
        Composer composer4;
        int i2;
        String str6;
        String str7;
        char c;
        ?? r13;
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        Composer composer5;
        int i3;
        String str13;
        String str14;
        String str15;
        int i4;
        boolean z5;
        String str16;
        String formulaFont;
        Intrinsics.checkNotNullParameter(ScrollPage, "$this$ScrollPage");
        ComposerKt.sourceInformation(composer, "C:FontManagerScreen.kt#z4vgs6");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1014271565, i, -1, "com.example.xie.workbench.fonts.GlyphRecordingPage.<anonymous> (FontManagerScreen.kt:134)");
            }
            if (z) {
                composer.startReplaceGroup(1069328177);
                ComposerKt.sourceInformation(composer, "135@8116L36,135@8085L1324");
                Modifier noteDemoTarget = NoteDemoControlsKt.noteDemoTarget(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "font_formula_setup", composer, 54);
                Arrangement.HorizontalOrVertical m1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C0747Dp.m8149constructorimpl(12.0f));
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
                ComposerKt.sourceInformationMarkerStart(composer, -833110001, "C136@8297L29,136@8219L107,138@8567L48,138@8416L199,139@8812L84,139@8628L268,140@8909L486:FontManagerScreen.kt#z4vgs6");
                String formulaType = fontWorkspace.getFormulaType();
                List list = CollectionsKt.toList(fontWorkspace.getFormulaSets().keySet());
                ComposerKt.sourceInformationMarkerStart(composer, 250221497, "CC(remember):FontManagerScreen.kt#9igjgp");
                boolean changedInstance = composer.changedInstance(fontWorkspace) | composer.changed(mutableIntState);
                Object rememberedValue = composer.rememberedValue();
                if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function1() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda46
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return FontManagerScreenKt.GlyphRecordingPage$lambda$158$lambda$95$lambda$77$lambda$76(FontWorkspace.this, mutableIntState, (String) obj);
                        }
                    };
                    composer.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComponentsKt.m8573ValuePickernXUVpJQ("公式类型", formulaType, list, null, z2, null, false, false, null, 0, null, false, (Function1) rememberedValue, composer, 6, 0, 4072);
                List listOf = CollectionsKt.listOf("跟随创作字体");
                List<BundledFont> fonts = BundledFontCatalog.INSTANCE.getFonts();
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(fonts, 10));
                Iterator<T> it = fonts.iterator();
                while (it.hasNext()) {
                    arrayList.add(((BundledFont) it.next()).getName());
                }
                List plus = CollectionsKt.plus((Collection) listOf, (Iterable) arrayList);
                if (glyphProject == null || (formulaFont = glyphProject.getFormulaFont()) == null) {
                    str15 = "跟随创作字体";
                } else {
                    String str17 = formulaFont;
                    if (StringsKt.isBlank(str17)) {
                        str17 = "跟随创作字体";
                    }
                    str15 = str17;
                }
                if (!z2 || glyphProject == null) {
                    i4 = 10;
                    z5 = false;
                } else {
                    i4 = 10;
                    z5 = true;
                }
                Set of = SetsKt.setOf("跟随创作字体");
                ComposerKt.sourceInformationMarkerStart(composer, 250230156, "CC(remember):FontManagerScreen.kt#9igjgp");
                boolean changedInstance2 = composer.changedInstance(fontWorkspace);
                Object rememberedValue2 = composer.rememberedValue();
                if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue2 = new Function1() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda58
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return FontManagerScreenKt.GlyphRecordingPage$lambda$158$lambda$95$lambda$81$lambda$80(FontWorkspace.this, (String) obj);
                        }
                    };
                    composer.updateRememberedValue(rememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                int i5 = i4;
                ComponentsKt.m8573ValuePickernXUVpJQ("公式字体", str15, plus, null, z5, null, false, false, of, 0, null, false, (Function1) rememberedValue2, composer, 113246214, 0, 3688);
                if (glyphProject == null || (str16 = glyphProject.getName()) == null) {
                    str16 = "请先新建";
                }
                List<GlyphProject> projects = fontWorkspace.getProjects();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : projects) {
                    if (((GlyphProject) obj).getFormula()) {
                        arrayList2.add(obj);
                    }
                }
                ArrayList arrayList3 = arrayList2;
                ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, i5));
                Iterator it2 = arrayList3.iterator();
                while (it2.hasNext()) {
                    arrayList4.add(((GlyphProject) it2.next()).getName());
                }
                ArrayList arrayList5 = arrayList4;
                boolean z6 = z2 && glyphProject != null;
                Set of2 = glyphProject == null ? SetsKt.setOf("请先新建") : SetsKt.emptySet();
                ComposerKt.sourceInformationMarkerStart(composer, 250238032, "CC(remember):FontManagerScreen.kt#9igjgp");
                boolean changedInstance3 = composer.changedInstance(fontWorkspace);
                Object rememberedValue3 = composer.rememberedValue();
                if (changedInstance3 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue3 = new Function1() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda62
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return FontManagerScreenKt.GlyphRecordingPage$lambda$158$lambda$95$lambda$87$lambda$86(FontWorkspace.this, (String) obj2);
                        }
                    };
                    composer.updateRememberedValue(rememberedValue3);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                str3 = "CC(remember):FontManagerScreen.kt#9igjgp";
                ComponentsKt.m8573ValuePickernXUVpJQ("字体名称", str16, arrayList5, null, z6, null, false, false, of2, 0, null, false, (Function1) rememberedValue3, composer, 12582918, 0, 3688);
                Arrangement.HorizontalOrVertical m1317spacedBy0680j_42 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C0747Dp.m8149constructorimpl(8.0f));
                str = "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo";
                ComposerKt.sourceInformationMarkerStart(composer, 844473419, str);
                Modifier.Companion companion = Modifier.INSTANCE;
                MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(m1317spacedBy0680j_42, Alignment.INSTANCE.getTop(), composer, 6);
                str4 = "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh";
                ComposerKt.sourceInformationMarkerStart(composer, -1159599143, str4);
                z4 = false;
                int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
                CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
                Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer, companion);
                Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                str5 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                ComposerKt.sourceInformationMarkerStart(composer, -553112988, str5);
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
                ComposerKt.sourceInformationMarkerStart(composer, -1226345702, "C141@9064L26,141@8980L110,142@9201L41,142@9107L135,143@9364L17,143@9259L122:FontManagerScreen.kt#z4vgs6");
                Modifier testTag = TestTagKt.testTag(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), "formula_create");
                ComposerKt.sourceInformationMarkerStart(composer, -178104558, str3);
                boolean changed = composer.changed(mutableState3) | composer.changed(mutableState);
                Object rememberedValue4 = composer.rememberedValue();
                if (changed || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue4 = new Function0() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda63
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FontManagerScreenKt.m281xe20f0dc3(MutableState.this, mutableState);
                        }
                    };
                    composer.updateRememberedValue(rememberedValue4);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                str2 = "C101@5233L9:Row.kt#2w3rfo";
                ComponentsKt.SecondaryButton("新建", testTag, false, z2, (Function0) rememberedValue4, composer, 6, 4);
                Modifier testTag2 = TestTagKt.testTag(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), "formula_rename");
                boolean z7 = z2 && glyphProject != null;
                ComposerKt.sourceInformationMarkerStart(composer, -178100159, str3);
                boolean changed2 = composer.changed(mutableState3) | composer.changedInstance(glyphProject) | composer.changed(mutableState);
                Object rememberedValue5 = composer.rememberedValue();
                if (changed2 || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue5 = new Function0() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda64
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FontManagerScreenKt.m282x429b1d31(GlyphProject.this, mutableState3, mutableState);
                        }
                    };
                    composer.updateRememberedValue(rememberedValue5);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                z3 = z2;
                ComponentsKt.SecondaryButton("重命名", testTag2, false, z7, (Function0) rememberedValue5, composer, 6, 4);
                Modifier testTag3 = TestTagKt.testTag(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), "formula_delete");
                boolean z8 = z3 && glyphProject != null;
                ComposerKt.sourceInformationMarkerStart(composer, -178094967, str3);
                boolean changed3 = composer.changed(mutableState);
                Object rememberedValue6 = composer.rememberedValue();
                if (changed3 || rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue6 = new Function0() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda65
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FontManagerScreenKt.m283x6c6482b5(MutableState.this);
                        }
                    };
                    composer.updateRememberedValue(rememberedValue6);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComponentsKt.SecondaryButton("删除", testTag3, true, z8, (Function0) rememberedValue6, composer, 390, 0);
                composer2 = composer;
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
                composer2.endReplaceGroup();
                fontWorkspace2 = fontWorkspace;
            } else {
                z3 = z2;
                str = "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo";
                str2 = "C101@5233L9:Row.kt#2w3rfo";
                str3 = "CC(remember):FontManagerScreen.kt#9igjgp";
                z4 = false;
                composer2 = composer;
                str4 = "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh";
                str5 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                composer2.startReplaceGroup(1070629588);
                ComposerKt.sourceInformation(composer2, "147@9461L17,147@9437L41");
                ComposerKt.sourceInformationMarkerStart(composer2, -242557058, str3);
                boolean changed4 = composer2.changed(mutableState);
                Object rememberedValue7 = composer2.rememberedValue();
                if (changed4 || rememberedValue7 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue7 = new Function0() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda67
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FontManagerScreenKt.GlyphRecordingPage$lambda$158$lambda$97$lambda$96(MutableState.this);
                        }
                    };
                    composer2.updateRememberedValue(rememberedValue7);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                fontWorkspace2 = fontWorkspace;
                FontIdentity(fontWorkspace2, z3, (Function0) rememberedValue7, composer2, 0);
                composer2.endReplaceGroup();
            }
            if (glyphProject != null) {
                composer2.startReplaceGroup(1070890236);
                ComposerKt.sourceInformation(composer2, "150@9570L1662,150@9522L1710,172@11520L417,172@11492L445,176@11950L501,181@12503L22,181@12464L110,183@12726L10,183@12673L74,194@13962L39,194@13899L768");
                String str18 = str3;
                String str19 = str;
                String str20 = str2;
                Composer composer6 = composer2;
                final FontWorkspace fontWorkspace3 = fontWorkspace2;
                final boolean z9 = z3;
                GlyphCanvas(fontWorkspace, z, z2, GlyphRecordingPage$lambda$65(mutableState4), GlyphRecordingPage$lambda$72(mutableFloatState), ComposableLambdaKt.rememberComposableLambda(1076538151, true, new Function2() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda68
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return FontManagerScreenKt.GlyphRecordingPage$lambda$158$lambda$113(FontWorkspace.this, z9, mutableState5, z, noteDemoStep, mutableState4, managedActivityResultLauncher, mutableState6, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composer6, 54), composer6, ProfileVerifier.CompilationStatus.f218xf2722a21);
                if (GlyphRecordingPage$lambda$65(mutableState4) != null) {
                    composer6.startReplaceGroup(1072461471);
                    ComposerKt.sourceInformation(composer6, "170@11296L10,170@11361L83,170@11283L182");
                    float GlyphRecordingPage$lambda$72 = GlyphRecordingPage$lambda$72(mutableFloatState);
                    ComposerKt.sourceInformationMarkerStart(composer6, -242498345, str18);
                    boolean changed5 = composer6.changed(mutableFloatState);
                    Object rememberedValue8 = composer6.rememberedValue();
                    if (changed5 || rememberedValue8 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue8 = new Function1() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda69
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return FontManagerScreenKt.GlyphRecordingPage$lambda$158$lambda$115$lambda$114(MutableFloatState.this, ((Float) obj2).floatValue());
                            }
                        };
                        composer6.updateRememberedValue(rememberedValue8);
                    }
                    Function1 function1 = (Function1) rememberedValue8;
                    ComposerKt.sourceInformationMarkerEnd(composer6);
                    Modifier testTag4 = TestTagKt.testTag(Modifier.INSTANCE, "glyph_background_opacity");
                    ComposerKt.sourceInformationMarkerStart(composer6, -242496192, str18);
                    Object rememberedValue9 = composer6.rememberedValue();
                    if (rememberedValue9 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue9 = new Function1() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda70
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return FontManagerScreenKt.GlyphRecordingPage$lambda$158$lambda$117$lambda$116((SemanticsPropertyReceiver) obj2);
                            }
                        };
                        composer6.updateRememberedValue(rememberedValue9);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer6);
                    str7 = str18;
                    i2 = 54;
                    str6 = str5;
                    r13 = 1;
                    SliderKt.Slider(GlyphRecordingPage$lambda$72, function1, SemanticsModifierKt.semantics$default(testTag4, z4, (Function1) rememberedValue9, 1, null), false, RangesKt.rangeTo(0.05f, 1.0f), 0, null, null, null, composer, 0, Videoio.CAP_PROP_XI_CC_MATRIX_21);
                    composer4 = composer;
                    composer4.endReplaceGroup();
                    c = 54517;
                } else {
                    composer4 = composer6;
                    i2 = 54;
                    str6 = str5;
                    str7 = str18;
                    c = 54517;
                    r13 = 1;
                    composer4.startReplaceGroup(1061278965);
                    composer4.endReplaceGroup();
                }
                SaveFeedbackKt.SaveActionArea(saveFeedbackState, null, ComposableLambdaKt.rememberComposableLambda(-4285044, r13, new Function2() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda47
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return FontManagerScreenKt.GlyphRecordingPage$lambda$158$lambda$123(z2, fontWorkspace, z, workbenchState, saveFeedbackState, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composer4, i2), composer4, KyberEngine.KyberPolyBytes, 2);
                Modifier testTag5 = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, r13, null), "record_edit_actions");
                Arrangement.HorizontalOrVertical m1317spacedBy0680j_43 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C0747Dp.m8149constructorimpl(8.0f));
                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart(composer4, 844473419, str19);
                MeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(m1317spacedBy0680j_43, centerVertically, composer4, i2);
                ComposerKt.sourceInformationMarkerStart(composer4, -1159599143, str4);
                int hashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer4, 0));
                CompositionLocalMap currentCompositionLocalMap3 = composer4.getCurrentCompositionLocalMap();
                Modifier materializeModifier3 = ComposedModifierKt.materializeModifier(composer4, testTag5);
                Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                char c2 = r13;
                String str21 = str4;
                String str22 = str6;
                ComposerKt.sourceInformationMarkerStart(composer4, -553112988, str22);
                if (!(composer4.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer4.startReusableNode();
                if (composer4.getInserting()) {
                    composer4.createNode(constructor3);
                } else {
                    composer4.useNode();
                }
                Composer m4636constructorimpl3 = Updater.m4636constructorimpl(composer4);
                Updater.m4644setimpl(m4636constructorimpl3, rowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4644setimpl(m4636constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4640initimpl(m4636constructorimpl3, Integer.valueOf(hashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4642reconcileimpl(m4636constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4644setimpl(m4636constructorimpl3, materializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer4, 1456264949, str20);
                RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer4, -596044336, "C177@12121L63,178@12212L17,178@12201L100,179@12329L35,179@12318L119:FontManagerScreen.kt#z4vgs6");
                GlyphToolButton(fontWorkspace, GlyphTool.Erase, z2, RowScope.weight$default(rowScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null), composer4, 48, 0);
                String str23 = str7;
                ComposerKt.sourceInformationMarkerStart(composer4, -296319288, str23);
                boolean changedInstance4 = composer4.changedInstance(fontWorkspace) | composer4.changed(z);
                Object rememberedValue10 = composer4.rememberedValue();
                if (changedInstance4 || rememberedValue10 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue10 = new Function0() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda48
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FontManagerScreenKt.GlyphRecordingPage$lambda$158$lambda$128$lambda$125$lambda$124(FontWorkspace.this, z);
                        }
                    };
                    composer4.updateRememberedValue(rememberedValue10);
                }
                ComposerKt.sourceInformationMarkerEnd(composer4);
                ButtonKt.TextButton((Function0) rememberedValue10, TestTagKt.testTag(RowScope.weight$default(rowScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null), "glyph_undo"), z2, null, null, null, null, null, null, ComposableSingletons$FontManagerScreenKt.INSTANCE.m8641getLambda$1347848326$app(), composer4, 805306368, 504);
                ComposerKt.sourceInformationMarkerStart(composer4, -296315526, str23);
                boolean changedInstance5 = composer4.changedInstance(fontWorkspace) | composer4.changed(z);
                Object rememberedValue11 = composer4.rememberedValue();
                if (changedInstance5 || rememberedValue11 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue11 = new Function0() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda49
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FontManagerScreenKt.GlyphRecordingPage$lambda$158$lambda$128$lambda$127$lambda$126(FontWorkspace.this, z);
                        }
                    };
                    composer4.updateRememberedValue(rememberedValue11);
                }
                ComposerKt.sourceInformationMarkerEnd(composer4);
                ButtonKt.TextButton((Function0) rememberedValue11, TestTagKt.testTag(RowScope.weight$default(rowScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null), "glyph_clear"), z2, null, null, null, null, null, null, ComposableSingletons$FontManagerScreenKt.INSTANCE.getLambda$839506979$app(), composer4, 805306368, 504);
                ComposerKt.sourceInformationMarkerEnd(composer4);
                ComposerKt.sourceInformationMarkerEnd(composer4);
                composer4.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer4);
                ComposerKt.sourceInformationMarkerEnd(composer4);
                ComposerKt.sourceInformationMarkerEnd(composer4);
                String[] strArr = new String[2];
                strArr[0] = "未录入";
                strArr[c2] = "已录入";
                List listOf2 = CollectionsKt.listOf((Object[]) strArr);
                String GlyphRecordingPage$lambda$52 = GlyphRecordingPage$lambda$52(mutableState2);
                ComposerKt.sourceInformationMarkerStart(composer4, -242459709, str23);
                boolean changed6 = composer4.changed(mutableState2) | composer4.changed(mutableIntState);
                Object rememberedValue12 = composer4.rememberedValue();
                if (changed6 || rememberedValue12 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue12 = new Function1() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda50
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return FontManagerScreenKt.GlyphRecordingPage$lambda$158$lambda$130$lambda$129(MutableState.this, mutableIntState, (String) obj2);
                        }
                    };
                    composer4.updateRememberedValue(rememberedValue12);
                }
                ComposerKt.sourceInformationMarkerEnd(composer4);
                ComponentsKt.ChoiceChips(listOf2, GlyphRecordingPage$lambda$52, (Function1) rememberedValue12, TestTagKt.testTag(Modifier.INSTANCE, "record_filter"), true, composer4, 27654, 0);
                String characters = fontWorkspace.characters(z);
                StringBuilder sb = new StringBuilder();
                int length = characters.length();
                for (int i6 = 0; i6 < length; i6++) {
                    char charAt = characters.charAt(i6);
                    if (glyphProject.getGlyphs().containsKey(Character.valueOf(charAt)) == Intrinsics.areEqual(GlyphRecordingPage$lambda$52(mutableState2), "已录入")) {
                        sb.append(charAt);
                    }
                }
                final String sb2 = sb.toString();
                LocalizedUiKt.m8673UiTextIbK3jfQ(GlyphRecordingPage$lambda$52(mutableState2) + " " + sb2.length() + " 字", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer4, MaterialTheme.$stable).getBodySmall(), false, composer, 0, 0, 196606);
                if (sb2.length() > 0) {
                    composer.startReplaceGroup(1073992716);
                    ComposerKt.sourceInformation(composer, "186@13073L285,186@12871L487,189@13375L458");
                    final int coerceIn = RangesKt.coerceIn(GlyphRecordingPage$lambda$56(mutableIntState), 0, (sb2.length() - 1) / 48);
                    GridCells.Adaptive adaptive = new GridCells.Adaptive(C0747Dp.m8149constructorimpl(48.0f), null);
                    Modifier testTag6 = TestTagKt.testTag(SizeKt.m1479height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), C0747Dp.m8149constructorimpl(208.0f)), "record_roots");
                    Arrangement.HorizontalOrVertical m1317spacedBy0680j_44 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C0747Dp.m8149constructorimpl(4.0f));
                    GridCells.Adaptive adaptive2 = adaptive;
                    Arrangement.HorizontalOrVertical m1317spacedBy0680j_45 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C0747Dp.m8149constructorimpl(4.0f));
                    Arrangement.HorizontalOrVertical horizontalOrVertical = m1317spacedBy0680j_44;
                    ComposerKt.sourceInformationMarkerStart(composer, -242441206, str23);
                    boolean changed7 = composer.changed(sb2) | composer.changed(coerceIn) | composer.changedInstance(fontWorkspace) | composer.changed(z) | composer.changed(z2);
                    Object rememberedValue13 = composer.rememberedValue();
                    if (changed7 || rememberedValue13 == Composer.INSTANCE.getEmpty()) {
                        str13 = str23;
                        Function1 function12 = new Function1() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda51
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return FontManagerScreenKt.GlyphRecordingPage$lambda$158$lambda$136$lambda$135(sb2, coerceIn, fontWorkspace, z, z2, (LazyGridScope) obj2);
                            }
                        };
                        str14 = sb2;
                        composer.updateRememberedValue(function12);
                        rememberedValue13 = function12;
                    } else {
                        str13 = str23;
                        str14 = sb2;
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    String str24 = str13;
                    LazyGridDslKt.LazyVerticalGrid(adaptive2, testTag6, null, null, false, m1317spacedBy0680j_45, horizontalOrVertical, null, false, null, (Function1) rememberedValue13, composer, 1769520, 0, 924);
                    Modifier testTag7 = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "record_group_navigation");
                    Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
                    Arrangement.HorizontalOrVertical spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
                    ComposerKt.sourceInformationMarkerStart(composer, 844473419, str19);
                    MeasurePolicy rowMeasurePolicy3 = RowKt.rowMeasurePolicy(spaceBetween, centerVertically2, composer, 54);
                    ComposerKt.sourceInformationMarkerStart(composer, -1159599143, str21);
                    int hashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
                    CompositionLocalMap currentCompositionLocalMap4 = composer.getCurrentCompositionLocalMap();
                    Modifier materializeModifier4 = ComposedModifierKt.materializeModifier(composer, testTag7);
                    Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composer, -553112988, str22);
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
                    Updater.m4644setimpl(m4636constructorimpl4, rowMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4644setimpl(m4636constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m4640initimpl(m4636constructorimpl4, Integer.valueOf(hashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m4642reconcileimpl(m4636constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m4644setimpl(m4636constructorimpl4, materializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer, 1456264949, str20);
                    RowScopeInstance rowScopeInstance3 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer, 522850999, "C190@13563L22,190@13552L67,190@13688L10,190@13620L89,191@13741L22,191@13730L85:FontManagerScreen.kt#z4vgs6");
                    ComposerKt.sourceInformationMarkerStart(composer, -1230059717, str24);
                    boolean changed8 = composer.changed(mutableIntState) | composer.changed(coerceIn);
                    Object rememberedValue14 = composer.rememberedValue();
                    if (changed8 || rememberedValue14 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue14 = new Function0() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda52
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return FontManagerScreenKt.GlyphRecordingPage$lambda$158$lambda$141$lambda$138$lambda$137(coerceIn, mutableIntState);
                            }
                        };
                        composer.updateRememberedValue(rememberedValue14);
                    }
                    Function0 function0 = (Function0) rememberedValue14;
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    str9 = str20;
                    str11 = str21;
                    str10 = str22;
                    str8 = str19;
                    ButtonKt.TextButton(function0, null, coerceIn > 0, null, null, null, null, null, null, ComposableSingletons$FontManagerScreenKt.INSTANCE.getLambda$534677608$app(), composer, 805306368, 506);
                    int i7 = coerceIn + 1;
                    LocalizedUiKt.m8673UiTextIbK3jfQ(i7 + " / " + ((str14.length() + 47) / 48), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodySmall(), false, composer, 0, 0, 196606);
                    composer5 = composer;
                    ComposerKt.sourceInformationMarkerStart(composer5, -1230054021, str24);
                    boolean changed9 = composer5.changed(mutableIntState) | composer5.changed(coerceIn);
                    Object rememberedValue15 = composer5.rememberedValue();
                    if (changed9 || rememberedValue15 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue15 = new Function0() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda53
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return FontManagerScreenKt.GlyphRecordingPage$lambda$158$lambda$141$lambda$140$lambda$139(coerceIn, mutableIntState);
                            }
                        };
                        composer5.updateRememberedValue(rememberedValue15);
                    }
                    Function0 function02 = (Function0) rememberedValue15;
                    ComposerKt.sourceInformationMarkerEnd(composer5);
                    ButtonKt.TextButton(function02, null, i7 * 48 < str14.length(), null, null, null, null, null, null, ComposableSingletons$FontManagerScreenKt.INSTANCE.m8640getLambda$1253558383$app(), composer5, 805306368, 506);
                    ComposerKt.sourceInformationMarkerEnd(composer5);
                    ComposerKt.sourceInformationMarkerEnd(composer5);
                    composer5.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer5);
                    ComposerKt.sourceInformationMarkerEnd(composer5);
                    ComposerKt.sourceInformationMarkerEnd(composer5);
                    composer5.endReplaceGroup();
                    str12 = str24;
                } else {
                    str8 = str19;
                    str9 = str20;
                    str10 = str22;
                    str11 = str21;
                    composer.startReplaceGroup(-242416529);
                    ComposerKt.sourceInformation(composer, "193@13852L34");
                    str12 = str23;
                    LocalizedUiKt.m8673UiTextIbK3jfQ("没有" + GlyphRecordingPage$lambda$52(mutableState2) + " 字根", null, CloudColors.INSTANCE.m8559getMuted0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composer, KyberEngine.KyberPolyBytes, 0, 262138);
                    composer5 = composer;
                    composer5.endReplaceGroup();
                }
                Modifier noteDemoTarget2 = NoteDemoControlsKt.noteDemoTarget(TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "record_character_picker"), "font_character_picker", composer5, 54);
                Alignment.Vertical centerVertically3 = Alignment.INSTANCE.getCenterVertically();
                Arrangement.HorizontalOrVertical m1317spacedBy0680j_46 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C0747Dp.m8149constructorimpl(8.0f));
                String str25 = str8;
                ComposerKt.sourceInformationMarkerStart(composer5, 844473419, str25);
                MeasurePolicy rowMeasurePolicy4 = RowKt.rowMeasurePolicy(m1317spacedBy0680j_46, centerVertically3, composer5, 54);
                String str26 = str11;
                ComposerKt.sourceInformationMarkerStart(composer5, -1159599143, str26);
                int hashCode5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer5, 0));
                CompositionLocalMap currentCompositionLocalMap5 = composer5.getCurrentCompositionLocalMap();
                Modifier materializeModifier5 = ComposedModifierKt.materializeModifier(composer5, noteDemoTarget2);
                Function0<ComposeUiNode> constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                String str27 = str10;
                ComposerKt.sourceInformationMarkerStart(composer5, -553112988, str27);
                if (!(composer5.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer5.startReusableNode();
                if (composer5.getInserting()) {
                    composer5.createNode(constructor5);
                } else {
                    composer5.useNode();
                }
                Composer m4636constructorimpl5 = Updater.m4636constructorimpl(composer5);
                Updater.m4644setimpl(m4636constructorimpl5, rowMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4644setimpl(m4636constructorimpl5, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4640initimpl(m4636constructorimpl5, Integer.valueOf(hashCode5), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4642reconcileimpl(m4636constructorimpl5, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4644setimpl(m4636constructorimpl5, materializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer5, 1456264949, str9);
                final RowScopeInstance rowScopeInstance4 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer5, -948663831, "C195@14143L22,195@14115L159,196@14416L98,196@14291L223,197@14628L25,197@14531L122:FontManagerScreen.kt#z4vgs6");
                String GlyphRecordingPage$lambda$48 = GlyphRecordingPage$lambda$48(mutableState7);
                Modifier testTag8 = TestTagKt.testTag(RowScope.weight$default(rowScopeInstance4, Modifier.INSTANCE, 1.0f, false, 2, null), "record_character_input");
                String str28 = str12;
                ComposerKt.sourceInformationMarkerStart(composer5, 1216324310, str28);
                boolean changed10 = composer5.changed(mutableState7);
                Object rememberedValue16 = composer5.rememberedValue();
                if (changed10 || rememberedValue16 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue16 = new Function1() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda54
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return FontManagerScreenKt.GlyphRecordingPage$lambda$158$lambda$150$lambda$143$lambda$142(MutableState.this, (String) obj2);
                        }
                    };
                    composer5.updateRememberedValue(rememberedValue16);
                }
                ComposerKt.sourceInformationMarkerEnd(composer5);
                String str29 = str9;
                OutlinedTextFieldKt.OutlinedTextField(GlyphRecordingPage$lambda$48, (Function1<? super String, Unit>) rememberedValue16, testTag8, z2, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$FontManagerScreenKt.INSTANCE.getLambda$646312998$app(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, composer, 1572864, 12582912, 0, 8257456);
                composer3 = composer;
                Modifier testTag9 = TestTagKt.testTag(SizeKt.m1500widthInVpY3zN4$default(Modifier.INSTANCE, 0.0f, C0747Dp.m8149constructorimpl(88.0f), 1, null), "record_select_character");
                boolean z10 = z2 && GlyphRecordingPage$lambda$48(mutableState7).length() > 0;
                ComposerKt.sourceInformationMarkerStart(composer3, 1216333122, str28);
                boolean changedInstance6 = composer3.changedInstance(fontWorkspace) | composer3.changed(z) | composer3.changed(mutableState7);
                Object rememberedValue17 = composer3.rememberedValue();
                if (changedInstance6 || rememberedValue17 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue17 = new Function0() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda56
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FontManagerScreenKt.GlyphRecordingPage$lambda$158$lambda$150$lambda$147$lambda$146(RowScope.this, fontWorkspace, z, mutableState7);
                        }
                    };
                    composer3.updateRememberedValue(rememberedValue17);
                }
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComponentsKt.SecondaryButton("选择", testTag9, false, z10, (Function0) rememberedValue17, composer3, 54, 4);
                Modifier testTag10 = TestTagKt.testTag(SizeKt.m1500widthInVpY3zN4$default(Modifier.INSTANCE, 0.0f, C0747Dp.m8149constructorimpl(112.0f), 1, null), "record_add_roots");
                ComposerKt.sourceInformationMarkerStart(composer3, 1216339833, str28);
                boolean changed11 = composer3.changed(mutableState3) | composer3.changed(mutableState);
                Object rememberedValue18 = composer3.rememberedValue();
                if (changed11 || rememberedValue18 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue18 = new Function0() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda57
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FontManagerScreenKt.GlyphRecordingPage$lambda$158$lambda$150$lambda$149$lambda$148(MutableState.this, mutableState);
                        }
                    };
                    composer3.updateRememberedValue(rememberedValue18);
                }
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComponentsKt.SecondaryButton("增加字根", testTag10, false, z2, (Function0) rememberedValue18, composer3, 54, 4);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                if (z) {
                    composer3.startReplaceGroup(-242389655);
                    ComposerKt.sourceInformation(composer3, "199@14731L20,199@14691L60");
                    ComposerKt.sourceInformationMarkerStart(composer3, -242388415, str28);
                    boolean changedInstance7 = composer3.changedInstance(fontWorkspace);
                    Object rememberedValue19 = composer3.rememberedValue();
                    if (changedInstance7 || rememberedValue19 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue19 = new Function0() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda59
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return FontManagerScreenKt.GlyphRecordingPage$lambda$158$lambda$152$lambda$151(FontWorkspace.this);
                            }
                        };
                        composer3.updateRememberedValue(rememberedValue19);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComponentsKt.SecondaryButton("恢复内置", null, false, z2, (Function0) rememberedValue19, composer3, 6, 6);
                    composer3.endReplaceGroup();
                    i3 = 1061278965;
                } else {
                    i3 = 1061278965;
                    composer3.startReplaceGroup(1061278965);
                    composer3.endReplaceGroup();
                }
                if (z) {
                    composer3.startReplaceGroup(i3);
                } else {
                    composer3.startReplaceGroup(-242386520);
                    ComposerKt.sourceInformation(composer3, "200@14776L475");
                    Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                    Arrangement.HorizontalOrVertical spaceBetween2 = Arrangement.INSTANCE.getSpaceBetween();
                    Alignment.Vertical centerVertically4 = Alignment.INSTANCE.getCenterVertically();
                    ComposerKt.sourceInformationMarkerStart(composer3, 844473419, str25);
                    MeasurePolicy rowMeasurePolicy5 = RowKt.rowMeasurePolicy(spaceBetween2, centerVertically4, composer3, 54);
                    ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, str26);
                    int hashCode6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                    CompositionLocalMap currentCompositionLocalMap6 = composer3.getCurrentCompositionLocalMap();
                    Modifier materializeModifier6 = ComposedModifierKt.materializeModifier(composer3, fillMaxWidth$default);
                    Function0<ComposeUiNode> constructor6 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composer3, -553112988, str27);
                    if (!(composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer3.startReusableNode();
                    if (composer3.getInserting()) {
                        composer3.createNode(constructor6);
                    } else {
                        composer3.useNode();
                    }
                    Composer m4636constructorimpl6 = Updater.m4636constructorimpl(composer3);
                    Updater.m4644setimpl(m4636constructorimpl6, rowMeasurePolicy5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4644setimpl(m4636constructorimpl6, currentCompositionLocalMap6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m4640initimpl(m4636constructorimpl6, Integer.valueOf(hashCode6), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m4642reconcileimpl(m4636constructorimpl6, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m4644setimpl(m4636constructorimpl6, materializeModifier6, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer3, 1456264949, str29);
                    RowScopeInstance rowScopeInstance5 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer3, 806834429, "C201@14925L37,201@14914L113,202@15055L84,202@15171L33,202@15044L193:FontManagerScreen.kt#z4vgs6");
                    ComposerKt.sourceInformationMarkerStart(composer3, 1134405640, str28);
                    boolean changed12 = composer3.changed(mutableState5) | composer3.changedInstance(fontWorkspace);
                    Object rememberedValue20 = composer3.rememberedValue();
                    if (changed12 || rememberedValue20 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue20 = new Function0() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda60
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return FontManagerScreenKt.GlyphRecordingPage$lambda$158$lambda$157$lambda$154$lambda$153(FontWorkspace.this, mutableState5);
                            }
                        };
                        composer3.updateRememberedValue(rememberedValue20);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ButtonKt.TextButton((Function0) rememberedValue20, rowScopeInstance5.weight(Modifier.INSTANCE, 1.0f, false), z2, null, null, null, null, null, null, ComposableSingletons$FontManagerScreenKt.INSTANCE.m8642getLambda$1460625114$app(), composer3, 805306368, 504);
                    ComposerKt.sourceInformationMarkerStart(composer3, 1134409847, str28);
                    boolean changedInstance8 = composer3.changedInstance(fontWorkspace) | composer3.changedInstance(workbenchState) | composer3.changed(saveFeedbackState);
                    Object rememberedValue21 = composer3.rememberedValue();
                    if (changedInstance8 || rememberedValue21 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue21 = new Function0() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda61
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return FontManagerScreenKt.GlyphRecordingPage$lambda$158$lambda$157$lambda$156$lambda$155(FontWorkspace.this, workbenchState, saveFeedbackState);
                            }
                        };
                        composer3.updateRememberedValue(rememberedValue21);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ButtonKt.TextButton((Function0) rememberedValue21, NoteDemoControlsKt.noteDemoTarget(rowScopeInstance5.weight(Modifier.INSTANCE, 1.0f, false), "font_save_local", composer3, 48), z2, null, null, null, null, null, null, ComposableSingletons$FontManagerScreenKt.INSTANCE.getLambda$1046106191$app(), composer3, 805306368, 504);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                }
                composer3.endReplaceGroup();
            } else {
                composer3 = composer2;
                composer3.startReplaceGroup(1061278965);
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
        Object obj;
        Intrinsics.checkNotNullParameter(name, "name");
        Iterator<T> it = fontWorkspace.getProjects().iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            GlyphProject glyphProject = (GlyphProject) obj;
            if (glyphProject.getFormula() && Intrinsics.areEqual(glyphProject.getName(), name)) {
                break;
            }
        }
        GlyphProject glyphProject2 = (GlyphProject) obj;
        if (glyphProject2 != null) {
            fontWorkspace.openProject(glyphProject2.getId());
        }
        return Unit.INSTANCE;
    }

    /* renamed from: GlyphRecordingPage$lambda$158$lambda$95$lambda$94$lambda$89$lambda$88 */
    static final Unit m281xe20f0dc3(MutableState mutableState, MutableState mutableState2) {
        mutableState.setValue("");
        mutableState2.setValue("create");
        return Unit.INSTANCE;
    }

    /* renamed from: GlyphRecordingPage$lambda$158$lambda$95$lambda$94$lambda$91$lambda$90 */
    static final Unit m282x429b1d31(GlyphProject glyphProject, MutableState mutableState, MutableState mutableState2) {
        String name = glyphProject != null ? glyphProject.getName() : null;
        if (name == null) {
            name = "";
        }
        mutableState.setValue(name);
        mutableState2.setValue("rename");
        return Unit.INSTANCE;
    }

    /* renamed from: GlyphRecordingPage$lambda$158$lambda$95$lambda$94$lambda$93$lambda$92 */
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
            Modifier noteDemoTarget = NoteDemoControlsKt.noteDemoTarget(TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "record_tools"), "font_record_tools", composer, 54);
            Arrangement.HorizontalOrVertical m1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C0747Dp.m8149constructorimpl(8.0f));
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(m1317spacedBy0680j_4, centerVertically, composer, 54);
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
            Updater.m4644setimpl(m4636constructorimpl, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(m4636constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(m4636constructorimpl, Integer.valueOf(hashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(m4636constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(m4636constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -2069242024, "C152@9833L21,152@9792L465,157@10278L922:FontManagerScreen.kt#z4vgs6");
            Modifier horizontalScroll$default = ScrollKt.horizontalScroll$default(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), ScrollKt.rememberScrollState(0, composer, 0, 1), false, null, false, 14, null);
            Arrangement.HorizontalOrVertical m1317spacedBy0680j_42 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C0747Dp.m8149constructorimpl(8.0f));
            Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(m1317spacedBy0680j_42, centerVertically2, composer, 54);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer, horizontalScroll$default);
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
            Updater.m4644setimpl(m4636constructorimpl2, rowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(m4636constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(m4636constructorimpl2, Integer.valueOf(hashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(m4636constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(m4636constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -958971183, "C153@9976L42,154@10054L44,154@10043L126,155@10194L41:FontManagerScreen.kt#z4vgs6");
            GlyphToolButton(fontWorkspace, GlyphTool.Hand, z, null, composer, 48, 8);
            ComposerKt.sourceInformationMarkerStart(composer, 384709723, "CC(remember):FontManagerScreen.kt#9igjgp");
            boolean changed = composer.changed(mutableState) | composer.changedInstance(fontWorkspace) | composer.changed(z2);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda71
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FontManagerScreenKt.m272x5a5e0c3(FontWorkspace.this, z2, mutableState);
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonKt.TextButton((Function0) rememberedValue, TestTagKt.testTag(Modifier.INSTANCE, "glyph_scan_capture"), z, null, null, null, null, null, null, ComposableSingletons$FontManagerScreenKt.INSTANCE.m8654getLambda$864465812$app(), composer, 805306416, 504);
            GlyphToolButton(fontWorkspace, GlyphTool.Pen, z, null, composer, 48, 8);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier3 = ComposedModifierKt.materializeModifier(composer, companion);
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
            Updater.m4644setimpl(m4636constructorimpl3, maybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(m4636constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(m4636constructorimpl3, Integer.valueOf(hashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(m4636constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(m4636constructorimpl3, materializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -1411437045, "C158@10318L100,158@10473L192,158@10307L358,162@10772L22,162@10795L383,162@10690L488:FontManagerScreen.kt#z4vgs6");
            ComposerKt.sourceInformationMarkerStart(composer, -738267307, "CC(remember):FontManagerScreen.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(noteDemoStep) | composer.changed(mutableState2) | composer.changedInstance(managedActivityResultLauncher) | composer.changed(mutableState3);
            Object rememberedValue2 = composer.rememberedValue();
            if (changedInstance || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda72
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FontManagerScreenKt.m273x3502c471(NoteDemoStep.this, managedActivityResultLauncher, mutableState2, mutableState3);
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonKt.TextButton((Function0) rememberedValue2, TestTagKt.testTag(Modifier.INSTANCE, "glyph_background"), z, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(801402894, true, new Function3() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda73
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return FontManagerScreenKt.m274x9c1af549(MutableState.this, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer, 54), composer, 805306416, 504);
            boolean z3 = GlyphRecordingPage$lambda$65(mutableState2) != null && GlyphRecordingPage$lambda$68(mutableState3) && z;
            ComposerKt.sourceInformationMarkerStart(composer, -738252857, "CC(remember):FontManagerScreen.kt#9igjgp");
            boolean changed2 = composer.changed(mutableState3);
            Object rememberedValue3 = composer.rememberedValue();
            if (changed2 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function0() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda74
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FontManagerScreenKt.m275x4c17b491(MutableState.this);
                    }
                };
                composer.updateRememberedValue(rememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            AndroidMenu_androidKt.m2337DropdownMenuIlH_yew(z3, (Function0) rememberedValue3, null, 0L, null, null, null, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-1600147850, true, new Function3() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda75
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return FontManagerScreenKt.m276x9c1af565(MutableState.this, managedActivityResultLauncher, mutableState2, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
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

    /* renamed from: GlyphRecordingPage$lambda$158$lambda$113$lambda$112$lambda$100$lambda$99$lambda$98 */
    static final Unit m272x5a5e0c3(FontWorkspace fontWorkspace, boolean z, MutableState mutableState) {
        GlyphRecordingPage$lambda$61(mutableState, true);
        FontWorkspace.startCapture$default(fontWorkspace, z, false, 2, null);
        return Unit.INSTANCE;
    }

    /* renamed from: GlyphRecordingPage$lambda$158$lambda$113$lambda$112$lambda$111$lambda$102$lambda$101 */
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

    /* renamed from: GlyphRecordingPage$lambda$158$lambda$113$lambda$112$lambda$111$lambda$103 */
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
                ComponentsKt.m8572Symbolcf5BqRc(Glyph.CHEVRON_DOWN, SizeKt.m1493size3ABfNKs(Modifier.INSTANCE, C0747Dp.m8149constructorimpl(16.0f)), 0L, null, composer, 54, 12);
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

    /* renamed from: GlyphRecordingPage$lambda$158$lambda$113$lambda$112$lambda$111$lambda$105$lambda$104 */
    static final Unit m275x4c17b491(MutableState mutableState) {
        GlyphRecordingPage$lambda$69(mutableState, false);
        return Unit.INSTANCE;
    }

    /* renamed from: GlyphRecordingPage$lambda$158$lambda$113$lambda$112$lambda$111$lambda$110 */
    static final Unit m276x9c1af565(final MutableState mutableState, final ManagedActivityResultLauncher managedActivityResultLauncher, final MutableState mutableState2, ColumnScope DropdownMenu, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(DropdownMenu, "$this$DropdownMenu");
        ComposerKt.sourceInformation(composer, "C163@10870L61,163@10825L161,164@11060L38,164@11015L137:FontManagerScreen.kt#z4vgs6");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1600147850, i, -1, "com.example.xie.workbench.fonts.GlyphRecordingPage.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (FontManagerScreen.kt:163)");
            }
            Function2<Composer, Integer, Unit> m8639getLambda$1090658138$app = ComposableSingletons$FontManagerScreenKt.INSTANCE.m8639getLambda$1090658138$app();
            ComposerKt.sourceInformationMarkerStart(composer, -143789421, "CC(remember):FontManagerScreen.kt#9igjgp");
            boolean changed = composer.changed(mutableState) | composer.changedInstance(managedActivityResultLauncher);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda91
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FontManagerScreenKt.m277x4baf4e44(ManagedActivityResultLauncher.this, mutableState);
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            AndroidMenu_androidKt.DropdownMenuItem(m8639getLambda$1090658138$app, (Function0) rememberedValue, TestTagKt.testTag(Modifier.INSTANCE, "glyph_replace_background"), null, null, false, null, null, null, composer, 390, 504);
            Function2<Composer, Integer, Unit> lambda$1852744015$app = ComposableSingletons$FontManagerScreenKt.INSTANCE.getLambda$1852744015$app();
            ComposerKt.sourceInformationMarkerStart(composer, -143783364, "CC(remember):FontManagerScreen.kt#9igjgp");
            boolean changed2 = composer.changed(mutableState) | composer.changed(mutableState2);
            Object rememberedValue2 = composer.rememberedValue();
            if (changed2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda92
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FontManagerScreenKt.m278x5b129904(MutableState.this, mutableState2);
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            AndroidMenu_androidKt.DropdownMenuItem(lambda$1852744015$app, (Function0) rememberedValue2, TestTagKt.testTag(Modifier.INSTANCE, "glyph_remove_background"), null, null, false, null, null, null, composer, 390, 504);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* renamed from: GlyphRecordingPage$lambda$158$lambda$113$lambda$112$lambda$111$lambda$110$lambda$107$lambda$106 */
    static final Unit m277x4baf4e44(ManagedActivityResultLauncher managedActivityResultLauncher, MutableState mutableState) {
        GlyphRecordingPage$lambda$69(mutableState, false);
        managedActivityResultLauncher.launch(new String[]{"image/*"});
        return Unit.INSTANCE;
    }

    /* renamed from: GlyphRecordingPage$lambda$158$lambda$113$lambda$112$lambda$111$lambda$110$lambda$109$lambda$108 */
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
            Modifier noteDemoTarget = NoteDemoControlsKt.noteDemoTarget(Modifier.INSTANCE, "font_record_save_actions", composer, 54);
            Arrangement.HorizontalOrVertical m1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C0747Dp.m8149constructorimpl(8.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(m1317spacedBy0680j_4, Alignment.INSTANCE.getTop(), composer, 6);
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
            Updater.m4644setimpl(m4636constructorimpl, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(m4636constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(m4636constructorimpl, Integer.valueOf(hashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(m4636constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(m4636constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 902387909, "C173@11730L72,173@11644L158,174@11901L21,174@11819L103:FontManagerScreen.kt#z4vgs6");
            Modifier testTag = TestTagKt.testTag(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), "save_recorded_font");
            ComposerKt.sourceInformationMarkerStart(composer, -1356361488, "CC(remember):FontManagerScreen.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(fontWorkspace) | composer.changed(z2) | composer.changedInstance(workbenchState) | composer.changed(saveFeedbackState);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda76
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FontManagerScreenKt.m279x3c826f05(FontWorkspace.this, z2, workbenchState, saveFeedbackState);
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.PrimaryButton("保存", testTag, z, null, (Function0) rememberedValue, composer, 6, 8);
            Modifier testTag2 = TestTagKt.testTag(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), "glyph_complete");
            ComposerKt.sourceInformationMarkerStart(composer, -1356356067, "CC(remember):FontManagerScreen.kt#9igjgp");
            boolean changedInstance2 = composer.changedInstance(fontWorkspace) | composer.changed(z2);
            Object rememberedValue2 = composer.rememberedValue();
            if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda78
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FontManagerScreenKt.m280xed784aa5(FontWorkspace.this, z2);
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.PrimaryButton("继续", testTag2, z, null, (Function0) rememberedValue2, composer, 6, 8);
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

    /* renamed from: GlyphRecordingPage$lambda$158$lambda$123$lambda$122$lambda$119$lambda$118 */
    static final Unit m279x3c826f05(FontWorkspace fontWorkspace, boolean z, WorkbenchState workbenchState, SaveFeedbackState saveFeedbackState) {
        FontWorkspace.save$default(fontWorkspace, z, false, workbenchState.settingsSaveResult$app(saveFeedbackState.begin()), 2, null);
        return Unit.INSTANCE;
    }

    /* renamed from: GlyphRecordingPage$lambda$158$lambda$123$lambda$122$lambda$121$lambda$120 */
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
                Object valueOf;
                valueOf = Character.valueOf(((Character) obj).charValue());
                return valueOf;
            }
        };
        final C1308xcdc289c c1308xcdc289c = new Function1() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$GlyphRecordingPage$lambda$158$lambda$136$lambda$135$$inlined$items$default$1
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
                return Function1.this.invoke(list.get(i2));
            }
        }, null, new Function1<Integer, Object>() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$GlyphRecordingPage$lambda$158$lambda$136$lambda$135$$inlined$items$default$4
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i2) {
                return Function1.this.invoke(list.get(i2));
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
                final char charValue = ((Character) list.get(i2)).charValue();
                composer.startReplaceGroup(1361549502);
                ComposerKt.sourceInformation(composer, "CN(c)*187@13172L30,187@13303L36,187@13157L182:FontManagerScreen.kt#z4vgs6");
                Modifier testTag = TestTagKt.testTag(SizeKt.m1481heightInVpY3zN4$default(Modifier.INSTANCE, C0747Dp.m8149constructorimpl(48.0f), 0.0f, 2, null), "root_" + charValue);
                PaddingValues m1440PaddingValues0680j_4 = PaddingKt.m1440PaddingValues0680j_4(C0747Dp.m8149constructorimpl(0.0f));
                ComposerKt.sourceInformationMarkerStart(composer, 1567941933, "CC(remember):FontManagerScreen.kt#9igjgp");
                boolean changedInstance = composer.changedInstance(fontWorkspace) | composer.changed(z) | composer.changed(charValue);
                Object rememberedValue = composer.rememberedValue();
                if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    final FontWorkspace fontWorkspace2 = fontWorkspace;
                    final boolean z3 = z;
                    rememberedValue = (Function0) new Function0<Unit>() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$GlyphRecordingPage$3$9$1$2$1$1
                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.INSTANCE;
                        }

                        /* renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            FontWorkspace.this.selectCharacter(z3, charValue);
                        }
                    };
                    composer.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                ButtonKt.OutlinedButton((Function0) rememberedValue, testTag, z2, null, null, null, null, m1440PaddingValues0680j_4, null, ComposableLambdaKt.rememberComposableLambda(-1875691075, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$GlyphRecordingPage$3$9$1$2$2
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
                        LocalizedUiKt.m8673UiTextIbK3jfQ(String.valueOf(charValue), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composer2, 0, 12582912, 131070);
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
        Object m8696constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            fontWorkspace.selectCharacter(z, StringsKt.single(GlyphRecordingPage$lambda$48(mutableState)));
            m8696constructorimpl = Result.m8696constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            m8696constructorimpl = Result.m8696constructorimpl(ResultKt.createFailure(th));
        }
        Throwable m8699exceptionOrNullimpl = Result.m8699exceptionOrNullimpl(m8696constructorimpl);
        if (m8699exceptionOrNullimpl != null) {
            String message = m8699exceptionOrNullimpl.getMessage();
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
            Modifier verticalScroll$default = ScrollKt.verticalScroll$default(Modifier.INSTANCE, ScrollKt.rememberScrollState(0, composer2, 0, 1), false, null, false, 14, null);
            Arrangement.HorizontalOrVertical m1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C0747Dp.m8149constructorimpl(8.0f));
            ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(m1317spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer2, 6);
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer2, verticalScroll$default);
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
            Updater.m4644setimpl(m4636constructorimpl, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(m4636constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(m4636constructorimpl, Integer.valueOf(hashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(m4636constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(m4636constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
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
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Arrangement.HorizontalOrVertical m1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C0747Dp.m8149constructorimpl(8.0f));
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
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
            ComposerKt.sourceInformationMarkerStart(composer, 214953035, "C213@15888L18,213@15877L204,214@16105L61,214@16094L230:FontManagerScreen.kt#z4vgs6");
            ComposerKt.sourceInformationMarkerStart(composer, -824350101, "CC(remember):FontManagerScreen.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(fontWorkspace);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda81
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FontManagerScreenKt.GlyphRecordingPage$lambda$166$lambda$165$lambda$162$lambda$161(FontWorkspace.this);
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            Function0 function0 = (Function0) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            Modifier testTag = TestTagKt.testTag(SizeKt.m1481heightInVpY3zN4$default(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), C0747Dp.m8149constructorimpl(48.0f), 0.0f, 2, null), "glyph_capture_retry");
            if (!fontWorkspace.getBusy() && fontWorkspace.getCapturing()) {
                z = true;
            }
            ButtonKt.TextButton(function0, testTag, z, null, null, null, null, PaddingKt.m1441PaddingValuesYgX7TsA(C0747Dp.m8149constructorimpl(4.0f), C0747Dp.m8149constructorimpl(8.0f)), null, ComposableSingletons$FontManagerScreenKt.INSTANCE.m8651getLambda$725061642$app(), composer, 817889280, 376);
            ComposerKt.sourceInformationMarkerStart(composer, -824343114, "CC(remember):FontManagerScreen.kt#9igjgp");
            boolean changedInstance2 = composer.changedInstance(fontWorkspace) | composer.changed(mutableState);
            Object rememberedValue2 = composer.rememberedValue();
            if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda82
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FontManagerScreenKt.GlyphRecordingPage$lambda$166$lambda$165$lambda$164$lambda$163(FontWorkspace.this, mutableState);
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonKt.TextButton((Function0) rememberedValue2, TestTagKt.testTag(SizeKt.m1481heightInVpY3zN4$default(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), C0747Dp.m8149constructorimpl(48.0f), 0.0f, 2, null), "glyph_capture_end"), !fontWorkspace.getBusy(), null, null, null, null, PaddingKt.m1441PaddingValuesYgX7TsA(C0747Dp.m8149constructorimpl(4.0f), C0747Dp.m8149constructorimpl(8.0f)), null, ComposableSingletons$FontManagerScreenKt.INSTANCE.m8637getLambda$1028346707$app(), composer, 817889280, 376);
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

    /* JADX WARN: Removed duplicated region for block: B:20:0x00b4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static final kotlin.Unit GlyphRecordingPage$lambda$184$lambda$183(java.lang.String r26, com.example.xie.workbench.fonts.GlyphProject r27, androidx.compose.runtime.Composer r28, int r29) {
        /*
            r0 = r26
            r1 = r28
            r2 = r29
            java.lang.String r3 = "C216@16409L100:FontManagerScreen.kt#z4vgs6"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r3)
            r3 = r2 & 3
            r4 = 2
            if (r3 == r4) goto L12
            r3 = 1
            goto L13
        L12:
            r3 = 0
        L13:
            r4 = r2 & 1
            boolean r3 = r1.shouldExecute(r3, r4)
            if (r3 == 0) goto Lb8
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L2a
            r3 = -1
            java.lang.String r4 = "com.example.xie.workbench.fonts.GlyphRecordingPage.<anonymous>.<anonymous> (FontManagerScreen.kt:216)"
            r5 = -210421702(0xfffffffff375383a, float:-1.9428301E31)
            androidx.compose.runtime.ComposerKt.traceEventStart(r5, r2, r3, r4)
        L2a:
            int r2 = r0.hashCode()
            r3 = -1335458389(0xffffffffb06685ab, float:-8.3863466E-10)
            if (r2 == r3) goto L58
            r3 = -934594754(0xffffffffc84b373e, float:-208092.97)
            if (r2 == r3) goto L4b
            r3 = 108698577(0x67a9bd1, float:4.713425E-35)
            if (r2 == r3) goto L3e
            goto L84
        L3e:
            java.lang.String r2 = "roots"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L47
            goto L84
        L47:
            java.lang.String r0 = "增加字根"
            goto L87
        L4b:
            java.lang.String r2 = "rename"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L54
            goto L84
        L54:
            java.lang.String r0 = "重命名方案"
            goto L87
        L58:
            java.lang.String r2 = "delete"
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L84
            if (r27 == 0) goto L67
            java.lang.String r0 = r27.getName()
            goto L68
        L67:
            r0 = 0
        L68:
            if (r0 != 0) goto L6c
            java.lang.String r0 = ""
        L6c:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "删除"
            r2.<init>(r3)
            java.lang.StringBuilder r0 = r2.append(r0)
            java.lang.String r2 = "？"
            java.lang.StringBuilder r0 = r0.append(r2)
            java.lang.String r0 = r0.toString()
            goto L87
        L84:
            java.lang.String r0 = "新建方案"
        L87:
            r24 = 0
            r25 = 262142(0x3fffe, float:3.67339E-40)
            r1 = 0
            r2 = 0
            r4 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r23 = 0
            r22 = r28
            com.example.xie.workbench.localization.LocalizedUiKt.m8673UiTextIbK3jfQ(r0, r1, r2, r4, r6, r7, r8, r9, r11, r12, r13, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto Lbb
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto Lbb
        Lb8:
            r28.skipToGroupEnd()
        Lbb:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.fonts.FontManagerScreenKt.GlyphRecordingPage$lambda$184$lambda$183(java.lang.String, com.example.xie.workbench.fonts.GlyphProject, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    static final Unit GlyphRecordingPage$lambda$184$lambda$173(final MutableState mutableState, final String str, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C217@16579L46,217@16632L44,217@16555L122:FontManagerScreen.kt#z4vgs6");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1255383909, i, -1, "com.example.xie.workbench.fonts.GlyphRecordingPage.<anonymous>.<anonymous> (FontManagerScreen.kt:217)");
            }
            String GlyphRecordingPage$lambda$44 = GlyphRecordingPage$lambda$44(mutableState);
            ComposerKt.sourceInformationMarkerStart(composer, -461872781, "CC(remember):FontManagerScreen.kt#9igjgp");
            boolean changed = composer.changed(mutableState) | composer.changed(str);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda14
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FontManagerScreenKt.GlyphRecordingPage$lambda$184$lambda$173$lambda$171$lambda$170(str, mutableState, (String) obj);
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            OutlinedTextFieldKt.OutlinedTextField(GlyphRecordingPage$lambda$44, (Function1<? super String, Unit>) rememberedValue, (Modifier) null, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(-81083905, true, new Function2() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda15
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
            boolean changed = composer.changed(str) | composer.changedInstance(fontWorkspace) | composer.changed(z) | composer.changed(mutableState) | composer.changed(mutableState2);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                Function0 function0 = new Function0() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda29
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FontManagerScreenKt.GlyphRecordingPage$lambda$184$lambda$179$lambda$177$lambda$176(str, fontWorkspace, z, mutableState, mutableState2);
                    }
                };
                composer.updateRememberedValue(function0);
                rememberedValue = function0;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonKt.TextButton((Function0) rememberedValue, null, false, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1376993183, true, new Function3() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda30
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

    static final Unit GlyphRecordingPage$lambda$184$lambda$179$lambda$177$lambda$176(String str, FontWorkspace fontWorkspace, boolean z, MutableState mutableState, MutableState mutableState2) {
        int hashCode = str.hashCode();
        if (hashCode == -1335458389) {
            if (str.equals("delete")) {
                fontWorkspace.deleteProject(z);
            }
            fontWorkspace.createFormula(GlyphRecordingPage$lambda$44(mutableState));
        } else if (hashCode != -934594754) {
            if (hashCode == 108698577 && str.equals("roots")) {
                fontWorkspace.addRoots(z, GlyphRecordingPage$lambda$44(mutableState));
            }
            fontWorkspace.createFormula(GlyphRecordingPage$lambda$44(mutableState));
        } else {
            if (str.equals("rename")) {
                fontWorkspace.renameFormula(GlyphRecordingPage$lambda$44(mutableState));
            }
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
            boolean changed = composer.changed(mutableState);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda79
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FontManagerScreenKt.GlyphRecordingPage$lambda$184$lambda$182$lambda$181$lambda$180(MutableState.this);
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonKt.TextButton((Function0) rememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$FontManagerScreenKt.INSTANCE.getLambda$987472287$app(), composer, 805306368, Videoio.CAP_PROP_XI_DEBOUNCE_POL);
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

    /* JADX WARN: Removed duplicated region for block: B:26:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:56:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0078  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final void GlyphToolButton(final com.example.xie.workbench.fonts.FontWorkspace r19, final com.example.xie.workbench.fonts.GlyphTool r20, final boolean r21, androidx.compose.p000ui.Modifier r22, androidx.compose.runtime.Composer r23, final int r24, final int r25) {
        /*
            Method dump skipped, instructions count: 354
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.fonts.FontManagerScreenKt.GlyphToolButton(com.example.xie.workbench.fonts.FontWorkspace, com.example.xie.workbench.fonts.GlyphTool, boolean, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int, int):void");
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
        int i3;
        String str;
        int i4;
        String str2;
        final FontWorkspace fontWorkspace2 = fontWorkspace;
        final Function0<Unit> function02 = function0;
        Composer startRestartGroup = composer.startRestartGroup(1464710933);
        ComposerKt.sourceInformation(startRestartGroup, "C(FontIdentity)N(w,editable,onDelete)232@17712L36,232@17681L785,238@18471L280:FontManagerScreen.kt#z4vgs6");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(fontWorkspace2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changed(z) ? 32 : 16;
        }
        if ((i & KyberEngine.KyberPolyBytes) == 0) {
            i2 |= startRestartGroup.changedInstance(function02) ? 256 : 128;
        }
        if (startRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1464710933, i2, -1, "com.example.xie.workbench.fonts.FontIdentity (FontManagerScreen.kt:229)");
            }
            GlyphProject project = fontWorkspace2.project(false);
            if (fontWorkspace2.getEntryProjects().isEmpty()) {
                i3 = i2;
                str = "CC(remember):FontManagerScreen.kt#9igjgp";
                i4 = 1;
                startRestartGroup.startReplaceGroup(-1681469075);
            } else {
                startRestartGroup.startReplaceGroup(-1162061309);
                ComposerKt.sourceInformation(startRestartGroup, "231@17599L77,231@17438L238");
                if (project == null || (str2 = project.getName()) == null) {
                    str2 = "选择字体";
                }
                List<GlyphProject> entryProjects = fontWorkspace2.getEntryProjects();
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(entryProjects, 10));
                Iterator<T> it = entryProjects.iterator();
                while (it.hasNext()) {
                    arrayList.add(((GlyphProject) it.next()).getName());
                }
                ArrayList arrayList2 = arrayList;
                Set of = project == null ? SetsKt.setOf("选择字体") : SetsKt.emptySet();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1162056318, "CC(remember):FontManagerScreen.kt#9igjgp");
                boolean changedInstance = startRestartGroup.changedInstance(fontWorkspace2);
                Object rememberedValue = startRestartGroup.rememberedValue();
                if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function1() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda83
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return FontManagerScreenKt.FontIdentity$lambda$196$lambda$195(FontWorkspace.this, (String) obj);
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                i3 = i2;
                str = "CC(remember):FontManagerScreen.kt#9igjgp";
                i4 = 1;
                ComponentsKt.m8573ValuePickernXUVpJQ("已建字体", str2, arrayList2, null, z, null, false, false, of, 0, null, false, (Function1) rememberedValue, startRestartGroup, ((i2 << 9) & 57344) | 12582918, 0, 3688);
            }
            startRestartGroup.endReplaceGroup();
            Modifier noteDemoTarget = NoteDemoControlsKt.noteDemoTarget(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, i4, null), "font_record_fields", startRestartGroup, 54);
            Arrangement.HorizontalOrVertical m1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C0747Dp.m8149constructorimpl(12.0f));
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(m1317spacedBy0680j_4, Alignment.INSTANCE.getStart(), startRestartGroup, 6);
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
            Updater.m4644setimpl(m4636constructorimpl, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(m4636constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(m4636constructorimpl, Integer.valueOf(hashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(m4636constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(m4636constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1334895505, "C233@17891L16,233@17811L96,234@17946L25,234@17916L162,235@18119L26,235@18087L165,236@18295L28,236@18261L199:FontManagerScreen.kt#z4vgs6");
            String entryType = fontWorkspace.getEntryType();
            List list = CollectionsKt.toList(fontWorkspace.getHandwritingSets().keySet());
            String str3 = str;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1480961435, str3);
            boolean changedInstance2 = startRestartGroup.changedInstance(fontWorkspace);
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function1() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda84
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FontManagerScreenKt.FontIdentity$lambda$205$lambda$198$lambda$197(FontWorkspace.this, (String) obj);
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComponentsKt.m8573ValuePickernXUVpJQ("字库选择", entryType, list, null, z, null, false, false, null, 0, null, false, (Function1) rememberedValue2, startRestartGroup, ((i3 << 9) & 57344) | 6, 0, 4072);
            String nameInput = fontWorkspace.getNameInput();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1480963204, str3);
            boolean changedInstance3 = startRestartGroup.changedInstance(fontWorkspace);
            Object rememberedValue3 = startRestartGroup.rememberedValue();
            if (changedInstance3 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function1() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda85
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FontManagerScreenKt.FontIdentity$lambda$205$lambda$200$lambda$199(FontWorkspace.this, (String) obj);
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            int i5 = i3 << 6;
            int i6 = (i5 & 7168) | 1573248;
            OutlinedTextFieldKt.OutlinedTextField(nameInput, (Function1<? super String, Unit>) rememberedValue3, TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "record_font_name"), z, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$FontManagerScreenKt.INSTANCE.m8653getLambda$817533531$app(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, startRestartGroup, i6, 12582912, 0, 8257456);
            String authorInput = fontWorkspace.getAuthorInput();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1480968741, str3);
            boolean changedInstance4 = startRestartGroup.changedInstance(fontWorkspace);
            Object rememberedValue4 = startRestartGroup.rememberedValue();
            if (changedInstance4 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = new Function1() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda86
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FontManagerScreenKt.FontIdentity$lambda$205$lambda$202$lambda$201(FontWorkspace.this, (String) obj);
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue4);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            OutlinedTextFieldKt.OutlinedTextField(authorInput, (Function1<? super String, Unit>) rememberedValue4, TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "record_font_author"), z, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$FontManagerScreenKt.INSTANCE.getLambda$2032991132$app(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, startRestartGroup, i6, 12582912, 0, 8257456);
            String passwordInput = fontWorkspace.getPasswordInput();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1480974375, str3);
            boolean changedInstance5 = startRestartGroup.changedInstance(fontWorkspace);
            Object rememberedValue5 = startRestartGroup.rememberedValue();
            if (changedInstance5 || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                rememberedValue5 = new Function1() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda87
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FontManagerScreenKt.FontIdentity$lambda$205$lambda$204$lambda$203(FontWorkspace.this, (String) obj);
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue5);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            OutlinedTextFieldKt.OutlinedTextField(passwordInput, (Function1<? super String, Unit>) rememberedValue5, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), z, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$FontManagerScreenKt.INSTANCE.m8650getLambda$69462371$app(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) new PasswordVisualTransformation((char) 0, 1, null), (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, startRestartGroup, i6, 12582912, 0, 8241072);
            startRestartGroup = startRestartGroup;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            startRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            Arrangement.HorizontalOrVertical m1317spacedBy0680j_42 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C0747Dp.m8149constructorimpl(8.0f));
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(m1317spacedBy0680j_42, Alignment.INSTANCE.getTop(), startRestartGroup, 6);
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
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2088941367, "C239@18620L18,239@18534L104,240@18647L98:FontManagerScreen.kt#z4vgs6");
            Modifier testTag = TestTagKt.testTag(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), "confirm_font_entry");
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1318085557, str3);
            fontWorkspace2 = fontWorkspace;
            boolean changedInstance6 = startRestartGroup.changedInstance(fontWorkspace2);
            Object rememberedValue6 = startRestartGroup.rememberedValue();
            if (changedInstance6 || rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                rememberedValue6 = new Function0() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda89
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FontManagerScreenKt.FontIdentity$lambda$208$lambda$207$lambda$206(FontWorkspace.this);
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue6);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComponentsKt.PrimaryButton("确认", testTag, z, null, (Function0) rememberedValue6, startRestartGroup, ((i3 << 3) & 896) | 6, 8);
            z2 = z;
            ComponentsKt.SecondaryButton("删除字体", RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), true, z2 && project != null, function0, startRestartGroup, (i5 & 57344) | 390, 0);
            function02 = function0;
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
            z2 = z;
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda90
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FontManagerScreenKt.FontIdentity$lambda$209(FontWorkspace.this, z2, function02, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit FontIdentity$lambda$196$lambda$195(FontWorkspace fontWorkspace, String name) {
        Object obj;
        Intrinsics.checkNotNullParameter(name, "name");
        Iterator<T> it = fontWorkspace.getEntryProjects().iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (Intrinsics.areEqual(((GlyphProject) obj).getName(), name)) {
                break;
            }
        }
        GlyphProject glyphProject = (GlyphProject) obj;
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
        int i3;
        final boolean z;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(w, "w");
        Composer startRestartGroup = composer.startRestartGroup(1870555670);
        ComposerKt.sourceInformation(startRestartGroup, "C(AiFontPage)N(state,w)247@18927L23,247@18911L39,248@18965L24,249@19012L7,252@19162L1324,252@19151L1335:FontManagerScreen.kt#z4vgs6");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(state) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changedInstance(w) ? 32 : 16;
        }
        if (!startRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1870555670, i2, -1, "com.example.xie.workbench.fonts.AiFontPage (FontManagerScreen.kt:245)");
            }
            if (!state.getCanManageFonts() || w.getBusy() || w.getCapturing()) {
                i3 = i2;
                z = false;
            } else {
                i3 = i2;
                z = true;
            }
            Object[] objArr = new Object[0];
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1987292627, "CC(remember):FontManagerScreen.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda103
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        MutableState mutableStateOf$default;
                        mutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                        return mutableStateOf$default;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final MutableState mutableState = (MutableState) RememberSaveableKt.rememberSaveable(objArr, (Function0) rememberedValue, startRestartGroup, 48);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)600@27430L68:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, startRestartGroup);
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            final CoroutineScope coroutineScope = (CoroutineScope) rememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ProvidableCompositionLocal<NoteDemoStep> localNoteDemo = NoteDemoControlsKt.getLocalNoteDemo();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localNoteDemo);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            NoteDemoStep noteDemoStep = (NoteDemoStep) consume;
            if ((noteDemoStep != null ? noteDemoStep.getScene() : null) == NoteDemoScene.FONT_MANAGER) {
                startRestartGroup.startReplaceGroup(-1495306580);
            } else {
                startRestartGroup.startReplaceGroup(-1476397324);
                ComposerKt.sourceInformation(startRestartGroup, "250@19116L24,250@19068L72");
                AuthenticationState authentication = state.getAuthentication();
                String username = authentication != null ? authentication.getUsername() : null;
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1987286578, "CC(remember):FontManagerScreen.kt#9igjgp");
                boolean changedInstance = startRestartGroup.changedInstance(w);
                FontManagerScreenKt$AiFontPage$1$1 rememberedValue3 = startRestartGroup.rememberedValue();
                if (changedInstance || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue3 = new FontManagerScreenKt$AiFontPage$1$1(w, null);
                    startRestartGroup.updateRememberedValue(rememberedValue3);
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                EffectsKt.LaunchedEffect(w, username, (Function2) rememberedValue3, startRestartGroup, (i3 >> 3) & 14);
            }
            startRestartGroup.endReplaceGroup();
            ComponentsKt.m8571ScrollPageuFdPcIQ(null, 0.0f, ComposableLambdaKt.rememberComposableLambda(1917412763, true, new Function3() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda104
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return FontManagerScreenKt.AiFontPage$lambda$230(FontWorkspace.this, z, mutableState, state, coroutineScope, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, startRestartGroup, 54), startRestartGroup, KyberEngine.KyberPolyBytes, 3);
            if (AiFontPage$lambda$212(mutableState)) {
                startRestartGroup.startReplaceGroup(-1987242011);
                ComposerKt.sourceInformation(startRestartGroup, "269@20532L16,269@20587L65,269@20667L42,269@20503L207");
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1987241274, "CC(remember):FontManagerScreen.kt#9igjgp");
                boolean changed = startRestartGroup.changed(mutableState);
                Object rememberedValue4 = startRestartGroup.rememberedValue();
                if (changed || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue4 = new Function0() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda105
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FontManagerScreenKt.AiFontPage$lambda$232$lambda$231(MutableState.this);
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue4);
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                AndroidAlertDialog_androidKt.m2334AlertDialogOix01E0((Function0) rememberedValue4, ComposableLambdaKt.rememberComposableLambda(1977816780, true, new Function2() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda106
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return FontManagerScreenKt.AiFontPage$lambda$235(FontWorkspace.this, mutableState, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, startRestartGroup, 54), null, ComposableLambdaKt.rememberComposableLambda(1821836238, true, new Function2() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda107
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return FontManagerScreenKt.AiFontPage$lambda$238(MutableState.this, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, startRestartGroup, 54), null, ComposableSingletons$FontManagerScreenKt.INSTANCE.getLambda$1665855696$app(), null, null, 0L, 0L, 0L, 0L, 0.0f, null, startRestartGroup, 199728, 0, 16340);
                startRestartGroup = startRestartGroup;
            } else {
                startRestartGroup.startReplaceGroup(-1495306580);
            }
            startRestartGroup.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda108
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FontManagerScreenKt.AiFontPage$lambda$239(WorkbenchState.this, w, i, (Composer) obj, ((Integer) obj2).intValue());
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

    /* JADX WARN: Code restructure failed: missing block: B:79:0x023c, code lost:
    
        if (r0 == null) goto L52;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static final kotlin.Unit AiFontPage$lambda$230(final com.example.xie.workbench.fonts.FontWorkspace r31, boolean r32, final androidx.compose.runtime.MutableState r33, com.example.xie.workbench.WorkbenchState r34, final kotlinx.coroutines.CoroutineScope r35, androidx.compose.foundation.layout.ColumnScope r36, androidx.compose.runtime.Composer r37, int r38) {
        /*
            Method dump skipped, instructions count: 1027
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.fonts.FontManagerScreenKt.AiFontPage$lambda$230(com.example.xie.workbench.fonts.FontWorkspace, boolean, androidx.compose.runtime.MutableState, com.example.xie.workbench.WorkbenchState, kotlinx.coroutines.CoroutineScope, androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, int):kotlin.Unit");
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
            boolean changedInstance = composer.changedInstance(fontWorkspace) | composer.changed(mutableState);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda112
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FontManagerScreenKt.AiFontPage$lambda$235$lambda$234$lambda$233(FontWorkspace.this, mutableState);
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonKt.TextButton((Function0) rememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$FontManagerScreenKt.INSTANCE.m8646getLambda$268138807$app(), composer, 805306368, Videoio.CAP_PROP_XI_DEBOUNCE_POL);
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
            boolean changed = composer.changed(mutableState);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda111
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FontManagerScreenKt.AiFontPage$lambda$238$lambda$237$lambda$236(MutableState.this);
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonKt.TextButton((Function0) rememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$FontManagerScreenKt.INSTANCE.m8647getLambda$424119349$app(), composer, 805306368, Videoio.CAP_PROP_XI_DEBOUNCE_POL);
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
        Function2<? super Composer, ? super Integer, Unit> function22;
        Composer composer2;
        final char c;
        ImageBitmap imageBitmap;
        Composer startRestartGroup = composer.startRestartGroup(-1075748520);
        ComposerKt.sourceInformation(startRestartGroup, "C(GlyphCanvas)N(w,formula,editable,background,alpha,tools)276@20963L7,277@21001L63,278@21083L295,283@21395L83,284@21503L64,285@21588L105,286@21716L105,287@21840L68,288@21935L30,289@22032L25,289@21987L71,290@22136L7,291@22213L3790,291@22169L3834:FontManagerScreen.kt#z4vgs6");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(fontWorkspace) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changed(z) ? 32 : 16;
        }
        if ((i & KyberEngine.KyberPolyBytes) == 0) {
            i2 |= startRestartGroup.changed(z2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= startRestartGroup.changedInstance(bitmap) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= startRestartGroup.changed(f) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            function22 = function2;
            i2 |= startRestartGroup.changedInstance(function22) ? 131072 : 65536;
        } else {
            function22 = function2;
        }
        if (startRestartGroup.shouldExecute((74899 & i2) != 74898, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1075748520, i2, -1, "com.example.xie.workbench.fonts.GlyphCanvas (FontManagerScreen.kt:273)");
            }
            char character = fontWorkspace.character(z);
            final List<PenStroke> strokes = fontWorkspace.strokes(z);
            ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localDensity);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final float density = ((Density) consume).getDensity();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1292799863, "CC(remember):FontManagerScreen.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                MutableState mutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(IntSize.m8312boximpl(IntSize.INSTANCE.m8325getZeroYbymL2g()), null, 2, null);
                startRestartGroup.updateRememberedValue(mutableStateOf$default);
                rememberedValue = mutableStateOf$default;
            }
            final MutableState mutableState = (MutableState) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            long GlyphCanvas$lambda$241 = GlyphCanvas$lambda$241(mutableState);
            boolean z3 = bitmap == null;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1292802719, "CC(remember):FontManagerScreen.kt#9igjgp");
            boolean changed = startRestartGroup.changed(GlyphCanvas$lambda$241) | startRestartGroup.changed(character) | startRestartGroup.changed(density) | startRestartGroup.changed(z3);
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (changed || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                if (bitmap != null || ((int) (GlyphCanvas$lambda$241(mutableState) >> 32)) <= 0 || ((int) (GlyphCanvas$lambda$241(mutableState) & BodyPartID.bodyIdMax)) <= 0) {
                    c = character;
                    imageBitmap = null;
                } else {
                    c = character;
                    imageBitmap = AndroidImageBitmap_androidKt.asImageBitmap(GlyphReference.INSTANCE.render(character, (int) (GlyphCanvas$lambda$241(mutableState) >> 32), (int) (GlyphCanvas$lambda$241(mutableState) & BodyPartID.bodyIdMax), 40.0f * density, ColorKt.m5420toArgb8_81llA(Color.m5365copywmQWz5c$default(CloudColors.INSTANCE.m8559getMuted0d7_KjU(), 0.20392157f, 0.0f, 0.0f, 0.0f, 14, null))));
                }
                startRestartGroup.updateRememberedValue(imageBitmap);
                rememberedValue2 = imageBitmap;
            } else {
                c = character;
            }
            final ImageBitmap imageBitmap2 = (ImageBitmap) rememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            GlyphProject project = fontWorkspace.project(z);
            String id = project != null ? project.getId() : null;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1292812491, "CC(remember):FontManagerScreen.kt#9igjgp");
            boolean changed2 = startRestartGroup.changed(id) | startRestartGroup.changed(c);
            Object rememberedValue3 = startRestartGroup.rememberedValue();
            if (changed2 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                startRestartGroup.updateRememberedValue(rememberedValue3);
            }
            final MutableState mutableState2 = (MutableState) rememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            GlyphProject project2 = fontWorkspace.project(z);
            String id2 = project2 != null ? project2.getId() : null;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1292815928, "CC(remember):FontManagerScreen.kt#9igjgp");
            boolean changed3 = startRestartGroup.changed(id2) | startRestartGroup.changed(c);
            Object rememberedValue4 = startRestartGroup.rememberedValue();
            if (changed3 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = SnapshotIntStateKt.mutableIntStateOf(0);
                startRestartGroup.updateRememberedValue(rememberedValue4);
            }
            final MutableIntState mutableIntState = (MutableIntState) rememberedValue4;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            GlyphProject project3 = fontWorkspace.project(z);
            String id3 = project3 != null ? project3.getId() : null;
            char character2 = fontWorkspace.character(z);
            GlyphTool tool = fontWorkspace.getTool();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1292818689, "CC(remember):FontManagerScreen.kt#9igjgp");
            boolean changed4 = startRestartGroup.changed(character2) | startRestartGroup.changed(id3) | startRestartGroup.changed(tool.ordinal());
            Object rememberedValue5 = startRestartGroup.rememberedValue();
            if (changed4 || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                MutableState mutableStateOf$default2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), null, 2, null);
                startRestartGroup.updateRememberedValue(mutableStateOf$default2);
                rememberedValue5 = mutableStateOf$default2;
            }
            final MutableState mutableState3 = (MutableState) rememberedValue5;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            GlyphProject project4 = fontWorkspace.project(z);
            String id4 = project4 != null ? project4.getId() : null;
            char character3 = fontWorkspace.character(z);
            GlyphTool tool2 = fontWorkspace.getTool();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1292822785, "CC(remember):FontManagerScreen.kt#9igjgp");
            boolean changed5 = startRestartGroup.changed(id4) | startRestartGroup.changed(character3) | startRestartGroup.changed(tool2.ordinal());
            Object rememberedValue6 = startRestartGroup.rememberedValue();
            if (changed5 || rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                MutableState mutableStateOf$default3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), null, 2, null);
                startRestartGroup.updateRememberedValue(mutableStateOf$default3);
                rememberedValue6 = mutableStateOf$default3;
            }
            final MutableState mutableState4 = (MutableState) rememberedValue6;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            List<PenPoint> GlyphCanvas$lambda$251 = GlyphCanvas$lambda$251(mutableState3);
            List<PenPoint> GlyphCanvas$lambda$254 = GlyphCanvas$lambda$254(mutableState4);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1292826716, "CC(remember):FontManagerScreen.kt#9igjgp");
            boolean changed6 = startRestartGroup.changed(GlyphCanvas$lambda$251) | startRestartGroup.changed(GlyphCanvas$lambda$254);
            Object rememberedValue7 = startRestartGroup.rememberedValue();
            if (changed6 || rememberedValue7 == Composer.INSTANCE.getEmpty()) {
                rememberedValue7 = PenCurve.INSTANCE.flatten(GlyphCanvas$lambda$251(mutableState3), GlyphCanvas$lambda$254(mutableState4));
                startRestartGroup.updateRememberedValue(rememberedValue7);
            }
            final List list = (List) rememberedValue7;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final State rememberUpdatedState = SnapshotStateKt.rememberUpdatedState(Boolean.valueOf(z2), startRestartGroup, (i2 >> 6) & 14);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1292832817, "CC(remember):FontManagerScreen.kt#9igjgp");
            boolean changedInstance = startRestartGroup.changedInstance(fontWorkspace) | ((i2 & 112) == 32);
            Object rememberedValue8 = startRestartGroup.rememberedValue();
            if (changedInstance || rememberedValue8 == Composer.INSTANCE.getEmpty()) {
                rememberedValue8 = new Function1() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FontManagerScreenKt.GlyphCanvas$lambda$259$lambda$258(FontWorkspace.this, z, (List) obj);
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue8);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final State rememberUpdatedState2 = SnapshotStateKt.rememberUpdatedState((Function1) rememberedValue8, startRestartGroup, 0);
            ProvidableCompositionLocal<Configuration> localConfiguration = AndroidCompositionLocals_androidKt.getLocalConfiguration();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume2 = startRestartGroup.consume(localConfiguration);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final float m8149constructorimpl = C0747Dp.m8149constructorimpl(Math.min(360, ((Configuration) consume2).screenHeightDp / 2));
            final Function2<? super Composer, ? super Integer, Unit> function23 = function22;
            composer2 = startRestartGroup;
            BoxWithConstraintsKt.BoxWithConstraints(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), null, false, ComposableLambdaKt.rememberComposableLambda(-1514293586, true, new Function3() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return FontManagerScreenKt.GlyphCanvas$lambda$276(m8149constructorimpl, function23, c, fontWorkspace, z, rememberUpdatedState, mutableState3, mutableState4, density, mutableState2, mutableIntState, rememberUpdatedState2, bitmap, f, imageBitmap2, strokes, list, mutableState, (BoxWithConstraintsScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer2, 54), composer2, 3078, 6);
            if (fontWorkspace.getTool() == GlyphTool.Pen) {
                composer2.startReplaceGroup(1427092468);
                ComposerKt.sourceInformation(composer2, "336@26072L10,336@26034L73,337@26116L322");
                LocalizedUiKt.m8673UiTextIbK3jfQ("点击加节点，拖动弯曲", null, CloudColors.INSTANCE.m8559getMuted0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodySmall(), false, composer2, 390, 0, 196602);
                composer2 = composer2;
                ComposerKt.sourceInformationMarkerStart(composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Modifier.Companion companion = Modifier.INSTANCE;
                MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composer2, 0);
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
                ComposerKt.sourceInformationMarkerStart(composer2, -18484145, "C337@26131L66,337@26120L173,338@26317L65,338@26306L131:FontManagerScreen.kt#z4vgs6");
                boolean z4 = z2 && GlyphCanvas$lambda$251(mutableState3).size() > 1;
                Modifier testTag = TestTagKt.testTag(Modifier.INSTANCE, "finish_pen_stroke");
                ComposerKt.sourceInformationMarkerStart(composer2, -1247522151, "CC(remember):FontManagerScreen.kt#9igjgp");
                boolean changed7 = composer2.changed(rememberUpdatedState2) | composer2.changedInstance(list) | composer2.changed(mutableState3) | composer2.changed(mutableState4);
                Object rememberedValue9 = composer2.rememberedValue();
                if (changed7 || rememberedValue9 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue9 = new Function0() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda9
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FontManagerScreenKt.GlyphCanvas$lambda$281$lambda$278$lambda$277(list, rememberUpdatedState2, mutableState3, mutableState4);
                        }
                    };
                    composer2.updateRememberedValue(rememberedValue9);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ButtonKt.TextButton((Function0) rememberedValue9, testTag, z4, null, null, null, null, null, null, ComposableSingletons$FontManagerScreenKt.INSTANCE.getLambda$1553714004$app(), composer2, 805306416, 504);
                ComposerKt.sourceInformationMarkerStart(composer2, -1247516200, "CC(remember):FontManagerScreen.kt#9igjgp");
                boolean changed8 = composer2.changed(mutableState3) | composer2.changed(mutableState4);
                Object rememberedValue10 = composer2.rememberedValue();
                if (changed8 || rememberedValue10 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue10 = new Function0() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda10
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FontManagerScreenKt.GlyphCanvas$lambda$281$lambda$280$lambda$279(MutableState.this, mutableState4);
                        }
                    };
                    composer2.updateRememberedValue(rememberedValue10);
                }
                Function0 function0 = (Function0) rememberedValue10;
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
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FontManagerScreenKt.GlyphCanvas$lambda$282(FontWorkspace.this, z, z2, bitmap, f, function2, i, (Composer) obj, ((Integer) obj2).intValue());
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
            float m8163unboximpl = ((C0747Dp) ComparisonsKt.minOf(C0747Dp.m8147boximpl(BoxWithConstraints.mo1343getMaxWidthD9Ej5fM()), C0747Dp.m8147boximpl(f))).m8163unboximpl();
            Modifier align = BoxWithConstraints.align(SizeKt.m1498width3ABfNKs(Modifier.INSTANCE, ((C0747Dp) ComparisonsKt.minOf(C0747Dp.m8147boximpl(BoxWithConstraints.mo1343getMaxWidthD9Ej5fM()), ComparisonsKt.maxOf(C0747Dp.m8147boximpl(f), C0747Dp.m8147boximpl(C0747Dp.m8149constructorimpl(320.0f))))).m8163unboximpl()), Alignment.INSTANCE.getCenter());
            Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
            Arrangement.HorizontalOrVertical m1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C0747Dp.m8149constructorimpl(8.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(m1317spacedBy0680j_4, centerHorizontally, composer, 54);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, align);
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
            ComposerKt.sourceInformationMarkerStart(composer, -1094071531, "C294@22461L7,295@22590L35,296@22648L15,297@22682L93,298@22849L1710,323@24561L1430,295@22473L3518:FontManagerScreen.kt#z4vgs6");
            function2.invoke(composer, 0);
            Modifier noteDemoTarget = NoteDemoControlsKt.noteDemoTarget(TestTagKt.testTag(BorderKt.m905borderxT4_qwU$default(BackgroundKt.m893backgroundbw27NRU$default(AspectRatioKt.aspectRatio$default(SizeKt.m1498width3ABfNKs(Modifier.INSTANCE, m8163unboximpl), 1.0f, false, 2, null), CloudColors.INSTANCE.m8567getSurface0d7_KjU(), null, 2, null), C0747Dp.m8149constructorimpl(1.0f), CloudColors.INSTANCE.m8558getLine0d7_KjU(), null, 4, null), "glyph_canvas"), "font_glyph_canvas", composer, 48);
            ComposerKt.sourceInformationMarkerStart(composer, 103257171, "CC(remember):FontManagerScreen.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda16
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FontManagerScreenKt.GlyphCanvas$lambda$276$lambda$275$lambda$262$lambda$261(MutableState.this, (IntSize) obj);
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            Modifier onSizeChanged = OnRemeasuredModifierKt.onSizeChanged(noteDemoTarget, (Function1) rememberedValue);
            ComposerKt.sourceInformationMarkerStart(composer, 103258337, "CC(remember):FontManagerScreen.kt#9igjgp");
            boolean changed = composer.changed(c);
            Object rememberedValue2 = composer.rememberedValue();
            if (changed || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function1() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda17
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FontManagerScreenKt.GlyphCanvas$lambda$276$lambda$275$lambda$264$lambda$263(c, (SemanticsPropertyReceiver) obj);
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            Modifier semantics$default = SemanticsModifierKt.semantics$default(onSizeChanged, false, (Function1) rememberedValue2, 1, null);
            GlyphProject project = fontWorkspace.project(z);
            Object[] objArr = {project != null ? project.getId() : null, Character.valueOf(fontWorkspace.character(z)), fontWorkspace.getTool()};
            ComposerKt.sourceInformationMarkerStart(composer, 103265298, "CC(remember):FontManagerScreen.kt#9igjgp");
            boolean changed2 = composer.changed(state) | composer.changedInstance(fontWorkspace) | composer.changed(z) | composer.changed(mutableState) | composer.changed(mutableState2) | composer.changed(f2) | composer.changed(mutableState3) | composer.changed(mutableIntState) | composer.changed(state2);
            PointerInputEventHandler rememberedValue3 = composer.rememberedValue();
            if (changed2 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new PointerInputEventHandler() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$GlyphCanvas$1$1$3$1

                    /* compiled from: FontManagerScreen.kt */
                    @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
                    @DebugMetadata(m454c = "com.example.xie.workbench.fonts.FontManagerScreenKt$GlyphCanvas$1$1$3$1$1", m455f = "FontManagerScreen.kt", m456i = {0, 1, 1, 1, 2, 2, 2, 2, 2, 2}, m457l = {300, Videoio.CAP_PROP_PVAPI_PIXELFORMAT, 315}, m458m = "invokeSuspend", m459n = {"$this$awaitEachGesture", "$this$awaitEachGesture", "down", "start", "$this$awaitEachGesture", "down", "start", "projectId", "stroke", "capturedCharacter"}, m460s = {"L$0", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$4", "C$0"})
                    /* renamed from: com.example.xie.workbench.fonts.FontManagerScreenKt$GlyphCanvas$1$1$3$1$1 */
                    static final class C13131 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object> {
                        final /* synthetic */ float $density;
                        final /* synthetic */ boolean $formula;
                        final /* synthetic */ State<Function1<List<PenPoint>, Unit>> $latestAdd$delegate;
                        final /* synthetic */ State<Boolean> $latestEditable$delegate;
                        final /* synthetic */ MutableState<NaturalInkStroke> $live$delegate;
                        final /* synthetic */ MutableIntState $liveRevision$delegate;
                        final /* synthetic */ MutableState<List<PenPoint>> $penHandles$delegate;
                        final /* synthetic */ MutableState<List<PenPoint>> $penNodes$delegate;

                        /* renamed from: $w */
                        final /* synthetic */ FontWorkspace f256$w;
                        char C$0;
                        private /* synthetic */ Object L$0;
                        Object L$1;
                        Object L$2;
                        Object L$3;
                        Object L$4;
                        int label;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        C13131(FontWorkspace fontWorkspace, boolean z, float f, State<Boolean> state, MutableState<List<PenPoint>> mutableState, MutableState<List<PenPoint>> mutableState2, MutableState<NaturalInkStroke> mutableState3, MutableIntState mutableIntState, State<? extends Function1<? super List<PenPoint>, Unit>> state2, Continuation<? super C13131> continuation) {
                            super(2, continuation);
                            this.f256$w = fontWorkspace;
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
                            C13131 c13131 = new C13131(this.f256$w, this.$formula, this.$density, this.$latestEditable$delegate, this.$penNodes$delegate, this.$penHandles$delegate, this.$live$delegate, this.$liveRevision$delegate, this.$latestAdd$delegate, continuation);
                            c13131.L$0 = obj;
                            return c13131;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(AwaitPointerEventScope awaitPointerEventScope, Continuation<? super Unit> continuation) {
                            return ((C13131) create(awaitPointerEventScope, continuation)).invokeSuspend(Unit.INSTANCE);
                        }

                        /* JADX WARN: Code restructure failed: missing block: B:103:0x00d6, code lost:
                        
                            if (r5 != r0) goto L33;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:131:0x0066, code lost:
                        
                            if (r3 == r0) goto L65;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:55:0x01e4, code lost:
                        
                            if (r9 != r0) goto L66;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:56:0x01e6, code lost:
                        
                            return r0;
                         */
                        /* JADX WARN: Finally extract failed */
                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:51:0x01e4 -> B:10:0x01e7). Please report as a decompilation issue!!! */
                        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:93:0x00d6 -> B:74:0x00da). Please report as a decompilation issue!!! */
                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final java.lang.Object invokeSuspend(java.lang.Object r23) {
                            /*
                                Method dump skipped, instructions count: 799
                                To view this dump add '--comments-level debug' option
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.fonts.FontManagerScreenKt$GlyphCanvas$1$1$3$1.C13131.invokeSuspend(java.lang.Object):java.lang.Object");
                        }

                        private static final PenPoint invokeSuspend$point(AwaitPointerEventScope awaitPointerEventScope, long j) {
                            return new PenPoint(RangesKt.coerceIn(Float.intBitsToFloat((int) (j >> 32)) / ((int) (awaitPointerEventScope.mo6575getSizeYbymL2g() >> 32)), 0.0f, 1.0f), RangesKt.coerceIn(Float.intBitsToFloat((int) (j & BodyPartID.bodyIdMax)) / ((int) (BodyPartID.bodyIdMax & awaitPointerEventScope.mo6575getSizeYbymL2g())), 0.0f, 1.0f));
                        }
                    }

                    @Override // androidx.compose.p000ui.input.pointer.PointerInputEventHandler
                    public final Object invoke(PointerInputScope pointerInputScope, Continuation<? super Unit> continuation) {
                        Object awaitEachGesture = ForEachGestureKt.awaitEachGesture(pointerInputScope, new C13131(FontWorkspace.this, z, f2, state, mutableState, mutableState2, mutableState3, mutableIntState, state2, null), continuation);
                        return awaitEachGesture == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? awaitEachGesture : Unit.INSTANCE;
                    }
                };
                composer.updateRememberedValue(rememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            Modifier pointerInput = SuspendingPointerInputFilterKt.pointerInput(semantics$default, objArr, (PointerInputEventHandler) rememberedValue3);
            ComposerKt.sourceInformationMarkerStart(composer, 103319802, "CC(remember):FontManagerScreen.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(bitmap) | composer.changed(f3) | composer.changedInstance(imageBitmap) | composer.changed(mutableIntState) | composer.changedInstance(list) | composer.changed(mutableState3) | composer.changedInstance(list2) | composer.changed(mutableState) | composer.changed(mutableState2);
            Object rememberedValue4 = composer.rememberedValue();
            if (changedInstance || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                Function1 function1 = new Function1() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda18
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FontManagerScreenKt.GlyphCanvas$lambda$276$lambda$275$lambda$274$lambda$273(bitmap, imageBitmap, list, list2, f3, mutableIntState, mutableState3, mutableState, mutableState2, (DrawScope) obj);
                    }
                };
                composer.updateRememberedValue(function1);
                rememberedValue4 = function1;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            CanvasKt.Canvas(pointerInput, (Function1) rememberedValue4, composer, 0);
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
                DrawScope.m5923drawImageAZ2fEMs$default(Canvas, AndroidImageBitmap_androidKt.asImageBitmap(bitmap2), 0L, 0L, 0L, IntSize.m8315constructorimpl((((int) Float.intBitsToFloat((int) (Canvas.mo5940getSizeNHjbRc() & BodyPartID.bodyIdMax))) & BodyPartID.bodyIdMax) | (((int) Float.intBitsToFloat((int) (Canvas.mo5940getSizeNHjbRc() >> 32))) << 32)), f, null, null, 0, 0, 974, null);
                Unit unit = Unit.INSTANCE;
                Unit unit2 = Unit.INSTANCE;
            }
        }
        if (imageBitmap != null) {
            DrawScope.m5923drawImageAZ2fEMs$default(Canvas, imageBitmap, 0L, 0L, 0L, IntSize.m8315constructorimpl((((int) Float.intBitsToFloat((int) (Canvas.mo5940getSizeNHjbRc() & BodyPartID.bodyIdMax))) & BodyPartID.bodyIdMax) | (((int) Float.intBitsToFloat((int) (Canvas.mo5940getSizeNHjbRc() >> 32))) << 32)), 0.0f, null, null, 0, FilterQuality.INSTANCE.m5465getHighfv9h1I(), Videoio.CAP_PROP_XI_CC_MATRIX_33, null);
            Unit unit3 = Unit.INSTANCE;
            Unit unit4 = Unit.INSTANCE;
        }
        long m5365copywmQWz5c$default = Color.m5365copywmQWz5c$default(CloudColors.INSTANCE.m8558getLine0d7_KjU(), 0.7f, 0.0f, 0.0f, 0.0f, 14, null);
        long m5113constructorimpl = Offset.m5113constructorimpl((Float.floatToRawIntBits(Float.intBitsToFloat((int) (Canvas.mo5940getSizeNHjbRc() >> 32)) / 2.0f) << 32) | (Float.floatToRawIntBits(0.0f) & BodyPartID.bodyIdMax));
        float intBitsToFloat = Float.intBitsToFloat((int) (Canvas.mo5940getSizeNHjbRc() >> 32)) / 2.0f;
        float f3 = 0.0f;
        DrawScope.m5926drawLineNGM6Ib0$default(Canvas, m5365copywmQWz5c$default, m5113constructorimpl, Offset.m5113constructorimpl((Float.floatToRawIntBits(Float.intBitsToFloat((int) (Canvas.mo5940getSizeNHjbRc() & BodyPartID.bodyIdMax))) & BodyPartID.bodyIdMax) | (Float.floatToRawIntBits(intBitsToFloat) << 32)), 0.0f, 0, null, 0.0f, null, 0, 504, null);
        DrawScope.m5926drawLineNGM6Ib0$default(Canvas, m5365copywmQWz5c$default, Offset.m5113constructorimpl((Float.floatToRawIntBits(0.0f) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (Canvas.mo5940getSizeNHjbRc() & BodyPartID.bodyIdMax)) / 2.0f) & BodyPartID.bodyIdMax)), Offset.m5113constructorimpl((Float.floatToRawIntBits(Float.intBitsToFloat((int) (Canvas.mo5940getSizeNHjbRc() >> 32))) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (Canvas.mo5940getSizeNHjbRc() & BodyPartID.bodyIdMax)) / 2.0f) & BodyPartID.bodyIdMax)), 0.0f, 0, null, 0.0f, null, 0, 504, null);
        DrawScope.m5926drawLineNGM6Ib0$default(Canvas, m5365copywmQWz5c$default, Offset.INSTANCE.m5137getZeroF1C5BW0(), Offset.m5113constructorimpl((Float.floatToRawIntBits(Float.intBitsToFloat((int) (Canvas.mo5940getSizeNHjbRc() >> 32))) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (Canvas.mo5940getSizeNHjbRc() & BodyPartID.bodyIdMax))) & BodyPartID.bodyIdMax)), 0.0f, 0, null, 0.0f, null, 0, 504, null);
        DrawScope drawScope = Canvas;
        DrawScope.m5926drawLineNGM6Ib0$default(drawScope, m5365copywmQWz5c$default, Offset.m5113constructorimpl((Float.floatToRawIntBits(Float.intBitsToFloat((int) (Canvas.mo5940getSizeNHjbRc() >> 32))) << 32) | (Float.floatToRawIntBits(0.0f) & BodyPartID.bodyIdMax)), Offset.m5113constructorimpl((Float.floatToRawIntBits(0.0f) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (Canvas.mo5940getSizeNHjbRc() & BodyPartID.bodyIdMax))) & BodyPartID.bodyIdMax)), 0.0f, 0, null, 0.0f, null, 0, 504, null);
        GlyphCanvas$lambda$248(mutableIntState);
        List list3 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
        Iterator it = list3.iterator();
        while (it.hasNext()) {
            arrayList.add(((PenStroke) it.next()).getPoints());
        }
        ArrayList arrayList2 = arrayList;
        List[] listArr = new List[2];
        NaturalInkStroke GlyphCanvas$lambda$245 = GlyphCanvas$lambda$245(mutableState);
        List<PenPoint> snapshot = GlyphCanvas$lambda$245 != null ? GlyphCanvas$lambda$245.snapshot() : null;
        if (snapshot == null) {
            snapshot = CollectionsKt.emptyList();
        }
        listArr[0] = snapshot;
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
            DrawScope.m5930drawPathLG529CI$default(drawScope, Path, CloudColors.INSTANCE.m8557getInk0d7_KjU(), 0.0f, new Stroke(Math.max(drawScope.mo1034toPx0680j_4(C0747Dp.m8149constructorimpl(2.4f)), Size.m5189getMinDimensionimpl(drawScope.mo5940getSizeNHjbRc()) * 0.006f), 0.0f, StrokeCap.INSTANCE.m5741getRoundKaPHkGw(), StrokeJoin.INSTANCE.m5752getRoundLxFBmk8(), null, 18, null), null, 0, 52, null);
        }
        int i3 = 0;
        for (Object obj2 : GlyphCanvas$lambda$251(mutableState2)) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            PenPoint penPoint2 = (PenPoint) obj2;
            long m8550getBlue0d7_KjU = CloudColors.INSTANCE.m8550getBlue0d7_KjU();
            float f4 = drawScope.mo1034toPx0680j_4(C0747Dp.m8149constructorimpl(4.0f));
            float x = penPoint2.getX() * Float.intBitsToFloat((int) (drawScope.mo5940getSizeNHjbRc() >> 32));
            DrawScope.m5921drawCircleVaOC9Bg$default(drawScope, m8550getBlue0d7_KjU, f4, Offset.m5113constructorimpl((Float.floatToRawIntBits(penPoint2.getY() * Float.intBitsToFloat((int) (drawScope.mo5940getSizeNHjbRc() & BodyPartID.bodyIdMax))) & BodyPartID.bodyIdMax) | (Float.floatToRawIntBits(x) << 32)), 0.0f, null, null, 0, 120, null);
            PenPoint penPoint3 = (PenPoint) CollectionsKt.getOrNull(GlyphCanvas$lambda$254(mutableState3), i3);
            if (penPoint3 == null) {
                f2 = f3;
                penPoint3 = new PenPoint(f2, f2);
            } else {
                f2 = f3;
            }
            long m5365copywmQWz5c$default2 = Color.m5365copywmQWz5c$default(CloudColors.INSTANCE.m8550getBlue0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, null);
            float x2 = (penPoint2.getX() - penPoint3.getX()) * Float.intBitsToFloat((int) (Canvas.mo5940getSizeNHjbRc() >> 32));
            long m5113constructorimpl2 = Offset.m5113constructorimpl((Float.floatToRawIntBits((penPoint2.getY() - penPoint3.getY()) * Float.intBitsToFloat((int) (Canvas.mo5940getSizeNHjbRc() & BodyPartID.bodyIdMax))) & BodyPartID.bodyIdMax) | (Float.floatToRawIntBits(x2) << 32));
            float x3 = (penPoint2.getX() + penPoint3.getX()) * Float.intBitsToFloat((int) (Canvas.mo5940getSizeNHjbRc() >> 32));
            drawScope = Canvas;
            DrawScope.m5926drawLineNGM6Ib0$default(drawScope, m5365copywmQWz5c$default2, m5113constructorimpl2, Offset.m5113constructorimpl((Float.floatToRawIntBits((penPoint2.getY() + penPoint3.getY()) * Float.intBitsToFloat((int) (Canvas.mo5940getSizeNHjbRc() & BodyPartID.bodyIdMax))) & BodyPartID.bodyIdMax) | (Float.floatToRawIntBits(x3) << 32)), 0.0f, 0, null, 0.0f, null, 0, 504, null);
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
        Composer startRestartGroup = composer.startRestartGroup(-597931804);
        ComposerKt.sourceInformation(startRestartGroup, "C(FontDownloadPage)N(w)343@26545L31,343@26529L47,344@26619L31,344@26603L47,345@26694L23,345@26678L39,346@26741L40,353@27117L7,356@27257L2201,356@27246L2212:FontManagerScreen.kt#z4vgs6");
        if ((i & 6) == 0) {
            i2 = i | (startRestartGroup.changedInstance(w) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-597931804, i2, -1, "com.example.xie.workbench.fonts.FontDownloadPage (FontManagerScreen.kt:342)");
            }
            Object[] objArr = new Object[0];
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 913157315, "CC(remember):FontManagerScreen.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda132
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        MutableState mutableStateOf$default;
                        mutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                        return mutableStateOf$default;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final MutableState mutableState2 = (MutableState) RememberSaveableKt.rememberSaveable(objArr, (Function0) rememberedValue, startRestartGroup, 48);
            Object[] objArr2 = new Object[0];
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 913159683, "CC(remember):FontManagerScreen.kt#9igjgp");
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda33
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        MutableState mutableStateOf$default;
                        mutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                        return mutableStateOf$default;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final MutableState mutableState3 = (MutableState) RememberSaveableKt.rememberSaveable(objArr2, (Function0) rememberedValue2, startRestartGroup, 48);
            Object[] objArr3 = new Object[0];
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 913162075, "CC(remember):FontManagerScreen.kt#9igjgp");
            Object rememberedValue3 = startRestartGroup.rememberedValue();
            if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function0() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda37
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        MutableState mutableStateOf$default;
                        mutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                        return mutableStateOf$default;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final MutableState mutableState4 = (MutableState) RememberSaveableKt.rememberSaveable(objArr3, (Function0) rememberedValue3, startRestartGroup, 48);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 913163596, "CC(remember):FontManagerScreen.kt#9igjgp");
            Object rememberedValue4 = startRestartGroup.rememberedValue();
            if (rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = new PasswordVisualTransformation((char) 0, 1, null);
                startRestartGroup.updateRememberedValue(rememberedValue4);
            }
            PasswordVisualTransformation passwordVisualTransformation2 = (PasswordVisualTransformation) rememberedValue4;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ProvidableCompositionLocal<NoteDemoStep> localNoteDemo = NoteDemoControlsKt.getLocalNoteDemo();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localNoteDemo);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            NoteDemoStep noteDemoStep = (NoteDemoStep) consume;
            if ((noteDemoStep != null ? noteDemoStep.getScene() : null) != NoteDemoScene.FONT_MANAGER) {
                startRestartGroup.startReplaceGroup(-1756279792);
                ComposerKt.sourceInformation(startRestartGroup, "354@27197L38,354@27173L62");
                Boolean valueOf = Boolean.valueOf(w.getBusy());
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 913178186, "CC(remember):FontManagerScreen.kt#9igjgp");
                boolean changedInstance = startRestartGroup.changedInstance(w);
                FontManagerScreenKt$FontDownloadPage$1$1 rememberedValue5 = startRestartGroup.rememberedValue();
                if (changedInstance || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue5 = new FontManagerScreenKt$FontDownloadPage$1$1(w, null);
                    startRestartGroup.updateRememberedValue(rememberedValue5);
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                EffectsKt.LaunchedEffect(w, valueOf, (Function2) rememberedValue5, startRestartGroup, i2 & 14);
            } else {
                startRestartGroup.startReplaceGroup(-1783228898);
            }
            startRestartGroup.endReplaceGroup();
            ComponentsKt.m8571ScrollPageuFdPcIQ(null, 0.0f, ComposableLambdaKt.rememberComposableLambda(-2058333249, true, new Function3() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda38
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return FontManagerScreenKt.FontDownloadPage$lambda$315(FontWorkspace.this, mutableState2, mutableState3, mutableState4, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, startRestartGroup, 54), startRestartGroup, KyberEngine.KyberPolyBytes, 3);
            JSONObject selectedDownload = w.getSelectedDownload();
            if (selectedDownload == null || !Intrinsics.areEqual(selectedDownload.optString("id"), FontDownloadPage$lambda$285(mutableState2))) {
                selectedDownload = null;
            }
            if (selectedDownload == null) {
                startRestartGroup.startReplaceGroup(-1753916849);
                startRestartGroup.endReplaceGroup();
                passwordVisualTransformation = passwordVisualTransformation2;
                r6 = 1;
                str = "CC(remember):FontManagerScreen.kt#9igjgp";
                mutableState = mutableState3;
                jSONObject = null;
                str2 = "id";
            } else {
                startRestartGroup.startReplaceGroup(-1753916848);
                ComposerKt.sourceInformation(startRestartGroup, "*382@29563L20,382@29585L621,382@29545L661");
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -648453168, "CC(remember):FontManagerScreen.kt#9igjgp");
                boolean changed = startRestartGroup.changed(mutableState2);
                Object rememberedValue6 = startRestartGroup.rememberedValue();
                if (changed || rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue6 = new Function0() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda39
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FontManagerScreenKt.FontDownloadPage$lambda$324$lambda$318$lambda$317(MutableState.this);
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue6);
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                mutableState = mutableState3;
                final JSONObject jSONObject2 = selectedDownload;
                jSONObject = null;
                passwordVisualTransformation = passwordVisualTransformation2;
                r6 = 1;
                str = "CC(remember):FontManagerScreen.kt#9igjgp";
                str2 = "id";
                EditorSheetsKt.SheetFrame("字体预览", (Function0) rememberedValue6, null, false, ComposableLambdaKt.rememberComposableLambda(184726829, true, new Function3() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda40
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return FontManagerScreenKt.FontDownloadPage$lambda$324$lambda$323(jSONObject2, w, mutableState2, mutableState, mutableState4, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, startRestartGroup, 54), startRestartGroup, 24582, 12);
                startRestartGroup = startRestartGroup;
                startRestartGroup.endReplaceGroup();
            }
            JSONObject selectedDownload2 = w.getSelectedDownload();
            if (selectedDownload2 == null || !Intrinsics.areEqual(selectedDownload2.optString(str2), FontDownloadPage$lambda$289(mutableState))) {
                selectedDownload2 = jSONObject;
            }
            if (selectedDownload2 == null) {
                startRestartGroup.startReplaceGroup(-1753159457);
            } else {
                startRestartGroup.startReplaceGroup(-1753159456);
                ComposerKt.sourceInformation(startRestartGroup, "*393@30329L43,397@30887L248,398@31163L69,395@30606L50,396@30675L184,393@30300L933");
                Modifier testTag = TestTagKt.testTag(PaddingKt.m1449paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(SizeKt.m1500widthInVpY3zN4$default(Modifier.INSTANCE, 0.0f, C0747Dp.m8149constructorimpl(560.0f), r6, jSONObject), 0.0f, r6, jSONObject), C0747Dp.m8149constructorimpl(24.0f), 0.0f, 2, jSONObject), "download_password_dialog");
                DialogProperties dialogProperties = new DialogProperties(false, false, false, 3, (DefaultConstructorMarker) null);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -938908738, str);
                boolean changed2 = startRestartGroup.changed(mutableState) | startRestartGroup.changedInstance(w);
                Object rememberedValue7 = startRestartGroup.rememberedValue();
                if (changed2 || rememberedValue7 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue7 = new Function0() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda41
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FontManagerScreenKt.FontDownloadPage$lambda$339$lambda$327$lambda$326(FontWorkspace.this, mutableState);
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue7);
                }
                Function0 function0 = (Function0) rememberedValue7;
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                final MutableState mutableState5 = mutableState;
                final JSONObject jSONObject3 = selectedDownload2;
                final PasswordVisualTransformation passwordVisualTransformation3 = passwordVisualTransformation;
                Function2 function2 = new Function2() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda42
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return FontManagerScreenKt.FontDownloadPage$lambda$339$lambda$331(MutableState.this, mutableState4, mutableState2, jSONObject3, w, (Composer) obj, ((Integer) obj2).intValue());
                    }
                };
                w = w;
                Composer composer2 = startRestartGroup;
                AndroidAlertDialog_androidKt.m2334AlertDialogOix01E0(function0, ComposableLambdaKt.rememberComposableLambda(584567547, r6, function2, startRestartGroup, 54), testTag, ComposableLambdaKt.rememberComposableLambda(-231479683, r6, new Function2() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda43
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return FontManagerScreenKt.FontDownloadPage$lambda$339$lambda$334(MutableState.this, w, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, startRestartGroup, 54), null, ComposableLambdaKt.rememberComposableLambda(-1047526913, r6, new Function2() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda45
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return FontManagerScreenKt.FontDownloadPage$lambda$339$lambda$335(jSONObject3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, startRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-1455550528, r6, new Function2() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return FontManagerScreenKt.FontDownloadPage$lambda$339$lambda$338(FontWorkspace.this, passwordVisualTransformation3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, startRestartGroup, 54), null, 0L, 0L, 0L, 0L, 0.0f, dialogProperties, composer2, 1772976, 3072, 8080);
                startRestartGroup = composer2;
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
            endRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda22
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FontManagerScreenKt.FontDownloadPage$lambda$340(FontWorkspace.this, i, (Composer) obj, ((Integer) obj2).intValue());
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

    private static final void FontDownloadPage$act(FontWorkspace fontWorkspace, MutableState<String> mutableState, MutableState<String> mutableState2, MutableState<Boolean> mutableState3, JSONObject jSONObject, boolean z) {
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

    static final Unit FontDownloadPage$lambda$315(final FontWorkspace fontWorkspace, final MutableState mutableState, final MutableState mutableState2, final MutableState mutableState3, ColumnScope ScrollPage, Composer composer, int i) {
        String str;
        String str2;
        String str3;
        float f;
        int i2;
        String str4;
        final JSONObject jSONObject;
        FontWorkspace fontWorkspace2;
        Intrinsics.checkNotNullParameter(ScrollPage, "$this$ScrollPage");
        ComposerKt.sourceInformation(composer, "C357@27298L46,357@27267L603,363@27950L79,363@28064L31,363@27879L231,*368@28324L1074,378@29411L31:FontManagerScreen.kt#z4vgs6");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2058333249, i, -1, "com.example.xie.workbench.fonts.FontDownloadPage.<anonymous> (FontManagerScreen.kt:357)");
            }
            Modifier noteDemoTarget = NoteDemoControlsKt.noteDemoTarget(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "font_download_search_actions", composer, 54);
            Arrangement.HorizontalOrVertical m1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C0747Dp.m8149constructorimpl(12.0f));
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
            ComposerKt.sourceInformationMarkerStart(composer, 1416606537, "C358@27441L20,358@27407L148,359@27564L296:FontManagerScreen.kt#z4vgs6");
            String downloadQuery = fontWorkspace.getDownloadQuery();
            ComposerKt.sourceInformationMarkerStart(composer, 1154076297, "CC(remember):FontManagerScreen.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(fontWorkspace);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda19
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FontManagerScreenKt.FontDownloadPage$lambda$315$lambda$304$lambda$298$lambda$297(FontWorkspace.this, (String) obj);
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            String str5 = "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh";
            String str6 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
            String str7 = "C89@4557L9:Column.kt#2w3rfo";
            String str8 = "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo";
            OutlinedTextFieldKt.OutlinedTextField(downloadQuery, (Function1<? super String, Unit>) rememberedValue, TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "download_font_search"), false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$FontManagerScreenKt.INSTANCE.m8644getLambda$1844259249$app(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, composer, 1573248, 12582912, 0, 8257464);
            Arrangement.HorizontalOrVertical m1317spacedBy0680j_42 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C0747Dp.m8149constructorimpl(8.0f));
            String str9 = "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo";
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(m1317spacedBy0680j_42, Alignment.INSTANCE.getTop(), composer, 6);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, str5);
            int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer, companion);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, str6);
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
            ComposerKt.sourceInformationMarkerStart(composer, -1781190769, "C360@27713L17,360@27631L99,360@27814L36,360@27731L119:FontManagerScreen.kt#z4vgs6");
            Modifier testTag = TestTagKt.testTag(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), "download_search");
            boolean z = !fontWorkspace.getBusy();
            ComposerKt.sourceInformationMarkerStart(composer, -1304381334, "CC(remember):FontManagerScreen.kt#9igjgp");
            boolean changedInstance2 = composer.changedInstance(fontWorkspace);
            Object rememberedValue2 = composer.rememberedValue();
            if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda20
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FontManagerScreenKt.m263x22f98a76(FontWorkspace.this);
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            int i3 = 0;
            String str10 = "C101@5233L9:Row.kt#2w3rfo";
            String str11 = "CC(remember):FontManagerScreen.kt#9igjgp";
            int i4 = 1;
            ComponentsKt.PrimaryButton("搜索", testTag, z, null, (Function0) rememberedValue2, composer, 6, 8);
            Modifier testTag2 = TestTagKt.testTag(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), "download_clear");
            boolean z2 = !fontWorkspace.getBusy();
            ComposerKt.sourceInformationMarkerStart(composer, -1304378083, str11);
            boolean changedInstance3 = composer.changedInstance(fontWorkspace);
            Object rememberedValue3 = composer.rememberedValue();
            if (changedInstance3 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function0() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda21
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FontManagerScreenKt.m264x325cd7d6(FontWorkspace.this);
                    }
                };
                composer.updateRememberedValue(rememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.SecondaryButton("清空", testTag2, false, z2, (Function0) rememberedValue3, composer, 6, 4);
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
            List listOf = CollectionsKt.listOf((Object[]) new String[]{"热门", "最新"});
            String str12 = Intrinsics.areEqual(fontWorkspace.getDownloadSort(), "latest") ? "最新" : "热门";
            ComposerKt.sourceInformationMarkerStart(composer, 1921693422, str11);
            boolean changedInstance4 = composer.changedInstance(fontWorkspace);
            Object rememberedValue4 = composer.rememberedValue();
            if (changedInstance4 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = new Function1() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda23
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FontManagerScreenKt.FontDownloadPage$lambda$315$lambda$306$lambda$305(FontWorkspace.this, (String) obj);
                    }
                };
                composer.updateRememberedValue(rememberedValue4);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComponentsKt.ChoiceChips(listOf, str12, (Function1) rememberedValue4, NoteDemoControlsKt.noteDemoTarget(TestTagKt.testTag(Modifier.INSTANCE, "download_sort"), "download_sort", composer, 54), true, composer, 24582, 0);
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
                Modifier testTag3 = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, i4, null), "download_item_" + string);
                if (Intrinsics.areEqual(string, "demo-ink")) {
                    composer2.startReplaceGroup(1142330152);
                    ComposerKt.sourceInformation(composer2, "368@28350L35");
                    testTag3 = NoteDemoControlsKt.noteDemoTarget(testTag3, "font_download_row", composer2, 48);
                } else {
                    composer2.startReplaceGroup(1142331400);
                }
                composer2.endReplaceGroup();
                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                Arrangement.HorizontalOrVertical m1317spacedBy0680j_43 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C0747Dp.m8149constructorimpl(8.0f));
                ComposerKt.sourceInformationMarkerStart(composer2, 844473419, str9);
                MeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(m1317spacedBy0680j_43, centerVertically, composer2, 54);
                ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, str5);
                int hashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, i3));
                CompositionLocalMap currentCompositionLocalMap3 = composer2.getCurrentCompositionLocalMap();
                Modifier materializeModifier3 = ComposedModifierKt.materializeModifier(composer2, testTag3);
                Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer2, -553112988, str6);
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
                Updater.m4644setimpl(m4636constructorimpl3, rowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4644setimpl(m4636constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4640initimpl(m4636constructorimpl3, Integer.valueOf(hashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4642reconcileimpl(m4636constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4644setimpl(m4636constructorimpl3, materializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, str10);
                RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer2, -1406078668, "C369@28506L387,373@28910L474:FontManagerScreen.kt#z4vgs6");
                Modifier weight$default = RowScope.weight$default(rowScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null);
                Arrangement.HorizontalOrVertical m1317spacedBy0680j_44 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C0747Dp.m8149constructorimpl(4.0f));
                ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, str8);
                MeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(m1317spacedBy0680j_44, Alignment.INSTANCE.getStart(), composer2, 6);
                ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, str5);
                int hashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                CompositionLocalMap currentCompositionLocalMap4 = composer2.getCurrentCompositionLocalMap();
                Modifier materializeModifier4 = ComposedModifierKt.materializeModifier(composer2, weight$default);
                Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer2, -553112988, str6);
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
                Updater.m4644setimpl(m4636constructorimpl4, columnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4644setimpl(m4636constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4640initimpl(m4636constructorimpl4, Integer.valueOf(hashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4642reconcileimpl(m4636constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4644setimpl(m4636constructorimpl4, materializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                String str13 = str7;
                ComposerKt.sourceInformationMarkerStart(composer2, 2093002350, str13);
                ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer2, -465063193, "C370@28654L10,370@28602L90,371@28840L10,371@28713L162:FontManagerScreen.kt#z4vgs6");
                String optString = jSONObject2.optString("fontName");
                Intrinsics.checkNotNullExpressionValue(optString, "optString(...)");
                String str14 = str11;
                String str15 = str9;
                str7 = str13;
                String str16 = str8;
                LocalizedUiKt.m8673UiTextIbK3jfQ(optString, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getTitleSmall(), false, composer, 0, 12582912, 65534);
                LocalizedUiKt.m8673UiTextIbK3jfQ(jSONObject2.optString("author") + " · " + jSONObject2.optInt("glyphCount") + " 字 · " + jSONObject2.optLong("downloadCount") + " 次下载", null, CloudColors.INSTANCE.m8559getMuted0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodySmall(), false, composer, KyberEngine.KyberPolyBytes, 0, 196602);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                Arrangement.HorizontalOrVertical m1317spacedBy0680j_45 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C0747Dp.m8149constructorimpl(8.0f));
                ComposerKt.sourceInformationMarkerStart(composer, 844473419, str15);
                Modifier.Companion companion2 = Modifier.INSTANCE;
                MeasurePolicy rowMeasurePolicy3 = RowKt.rowMeasurePolicy(m1317spacedBy0680j_45, Alignment.INSTANCE.getTop(), composer, 6);
                ComposerKt.sourceInformationMarkerStart(composer, -1159599143, str5);
                int hashCode5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
                CompositionLocalMap currentCompositionLocalMap5 = composer.getCurrentCompositionLocalMap();
                Modifier materializeModifier5 = ComposedModifierKt.materializeModifier(composer, companion2);
                Function0<ComposeUiNode> constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer, -553112988, str6);
                if (!(composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer.startReusableNode();
                if (composer.getInserting()) {
                    composer.createNode(constructor5);
                } else {
                    composer.useNode();
                }
                Composer m4636constructorimpl5 = Updater.m4636constructorimpl(composer);
                Updater.m4644setimpl(m4636constructorimpl5, rowMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4644setimpl(m4636constructorimpl5, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4640initimpl(m4636constructorimpl5, Integer.valueOf(hashCode5), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4642reconcileimpl(m4636constructorimpl5, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4644setimpl(m4636constructorimpl5, materializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer, 1456264949, str10);
                RowScopeInstance rowScopeInstance3 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer, 784947433, "C374@28996L16,374@28985L177,375@29201L17,375@29183L183:FontManagerScreen.kt#z4vgs6");
                ComposerKt.sourceInformationMarkerStart(composer, 1272246861, str14);
                boolean changed = composer.changed(mutableState) | composer.changedInstance(fontWorkspace) | composer.changed(mutableState2) | composer.changed(mutableState3) | composer.changedInstance(jSONObject2);
                Object rememberedValue5 = composer.rememberedValue();
                if (changed || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    str = str15;
                    str2 = str10;
                    str3 = str5;
                    i3 = 0;
                    f = 0.0f;
                    i2 = 1;
                    str4 = str6;
                    jSONObject = jSONObject2;
                    Object obj = new Function0() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda24
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FontManagerScreenKt.m265x4e886be3(jSONObject, fontWorkspace, mutableState, mutableState2, mutableState3);
                        }
                    };
                    fontWorkspace2 = fontWorkspace;
                    composer.updateRememberedValue(obj);
                    rememberedValue5 = obj;
                } else {
                    str = str15;
                    str2 = str10;
                    str3 = str5;
                    i3 = 0;
                    f = 0.0f;
                    i2 = 1;
                    str4 = str6;
                    jSONObject = jSONObject2;
                    fontWorkspace2 = fontWorkspace;
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                final JSONObject jSONObject3 = jSONObject;
                ButtonKt.TextButton((Function0) rememberedValue5, TestTagKt.testTag(SizeKt.m1481heightInVpY3zN4$default(Modifier.INSTANCE, C0747Dp.m8149constructorimpl(48.0f), f, 2, null), "download_preview_" + string), !fontWorkspace2.getBusy(), null, null, null, null, PaddingKt.m1441PaddingValuesYgX7TsA(C0747Dp.m8149constructorimpl(8.0f), C0747Dp.m8149constructorimpl(8.0f)), null, ComposableSingletons$FontManagerScreenKt.INSTANCE.m8643getLambda$1503352960$app(), composer, 817889280, 376);
                ComposerKt.sourceInformationMarkerStart(composer, 1272253422, str14);
                boolean changed2 = composer.changed(mutableState) | composer.changedInstance(fontWorkspace2) | composer.changed(mutableState2) | composer.changed(mutableState3) | composer.changedInstance(jSONObject3);
                Object rememberedValue6 = composer.rememberedValue();
                if (changed2 || rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    final FontWorkspace fontWorkspace3 = fontWorkspace2;
                    Object obj2 = new Function0() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda25
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FontManagerScreenKt.m266xff7e4783(jSONObject3, fontWorkspace3, mutableState, mutableState2, mutableState3);
                        }
                    };
                    composer.updateRememberedValue(obj2);
                    rememberedValue6 = obj2;
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                ButtonKt.FilledTonalButton((Function0) rememberedValue6, TestTagKt.testTag(SizeKt.m1481heightInVpY3zN4$default(Modifier.INSTANCE, C0747Dp.m8149constructorimpl(48.0f), 0.0f, 2, null), "download_font_" + string), !fontWorkspace.getBusy(), null, null, null, null, PaddingKt.m1441PaddingValuesYgX7TsA(C0747Dp.m8149constructorimpl(12.0f), C0747Dp.m8149constructorimpl(8.0f)), null, ComposableSingletons$FontManagerScreenKt.INSTANCE.getLambda$1142318795$app(), composer, 817889280, 376);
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
                str11 = str14;
                str10 = str2;
                str9 = str;
                str5 = str3;
                str6 = str4;
                str8 = str16;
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

    /* renamed from: FontDownloadPage$lambda$315$lambda$304$lambda$303$lambda$300$lambda$299 */
    static final Unit m263x22f98a76(FontWorkspace fontWorkspace) {
        fontWorkspace.loadCatalog();
        return Unit.INSTANCE;
    }

    /* renamed from: FontDownloadPage$lambda$315$lambda$304$lambda$303$lambda$302$lambda$301 */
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

    /* renamed from: FontDownloadPage$lambda$315$lambda$314$lambda$313$lambda$312$lambda$309$lambda$308 */
    static final Unit m265x4e886be3(JSONObject jSONObject, FontWorkspace fontWorkspace, MutableState mutableState, MutableState mutableState2, MutableState mutableState3) {
        FontDownloadPage$act(fontWorkspace, mutableState, mutableState2, mutableState3, jSONObject, true);
        return Unit.INSTANCE;
    }

    /* renamed from: FontDownloadPage$lambda$315$lambda$314$lambda$313$lambda$312$lambda$311$lambda$310 */
    static final Unit m266xff7e4783(JSONObject jSONObject, FontWorkspace fontWorkspace, MutableState mutableState, MutableState mutableState2, MutableState mutableState3) {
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
            Modifier testTag = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "download_preview_content_" + jSONObject.getString("id"));
            Arrangement.HorizontalOrVertical m1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C0747Dp.m8149constructorimpl(10.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(m1317spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer, 6);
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
            Updater.m4644setimpl(m4636constructorimpl, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(m4636constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(m4636constructorimpl, Integer.valueOf(hashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(m4636constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(m4636constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -277200254, "C384@29808L10,384@29756L91:FontManagerScreen.kt#z4vgs6");
            String optString = jSONObject.optString("fontName");
            Intrinsics.checkNotNullExpressionValue(optString, "optString(...)");
            LocalizedUiKt.m8673UiTextIbK3jfQ(optString, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getTitleMedium(), false, composer, 0, 12582912, 65534);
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
                    Modifier testTag2 = TestTagKt.testTag(Modifier.INSTANCE, "download_preview_retry");
                    ComposerKt.sourceInformationMarkerStart(composer, 822351751, "CC(remember):FontManagerScreen.kt#9igjgp");
                    boolean changed = composer.changed(mutableState) | composer.changedInstance(fontWorkspace) | composer.changed(mutableState2) | composer.changed(mutableState3) | composer.changedInstance(jSONObject);
                    Object rememberedValue = composer.rememberedValue();
                    if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                        Function0 function0 = new Function0() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda109
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return FontManagerScreenKt.m267x64eb4ab4(jSONObject, fontWorkspace, mutableState, mutableState2, mutableState3);
                            }
                        };
                        composer.updateRememberedValue(function0);
                        rememberedValue = function0;
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComponentsKt.SecondaryButton("重新加载", testTag2, false, false, (Function0) rememberedValue, composer, 54, 12);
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

    /* renamed from: FontDownloadPage$lambda$324$lambda$323$lambda$322$lambda$321$lambda$320 */
    static final Unit m267x64eb4ab4(JSONObject jSONObject, FontWorkspace fontWorkspace, MutableState mutableState, MutableState mutableState2, MutableState mutableState3) {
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
            String optString = jSONObject.optString("fontName");
            Intrinsics.checkNotNullExpressionValue(optString, "optString(...)");
            LocalizedUiKt.m8673UiTextIbK3jfQ(optString, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composer, 0, 12582912, 131070);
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
            boolean changedInstance = composer.changedInstance(fontWorkspace);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FontManagerScreenKt.FontDownloadPage$lambda$339$lambda$338$lambda$337$lambda$336(FontWorkspace.this, (String) obj);
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            OutlinedTextFieldKt.OutlinedTextField(downloadPassword, (Function1<? super String, Unit>) rememberedValue, TestTagKt.testTag(Modifier.INSTANCE, "download_password"), false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$FontManagerScreenKt.INSTANCE.m8645getLambda$2082373414$app(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) passwordVisualTransformation, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, composer, 1573248, 12607488, 0, 8241080);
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
            boolean changed = composer.changed(mutableState) | composer.changed(mutableState2) | composer.changed(mutableState3) | composer.changedInstance(jSONObject) | composer.changedInstance(fontWorkspace);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                Function0 function0 = new Function0() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda27
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FontManagerScreenKt.FontDownloadPage$lambda$339$lambda$331$lambda$329$lambda$328(jSONObject, fontWorkspace, mutableState, mutableState2, mutableState3);
                    }
                };
                composer.updateRememberedValue(function0);
                rememberedValue = function0;
            }
            Function0 function02 = (Function0) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonKt.TextButton(function02, TestTagKt.testTag(Modifier.INSTANCE, "download_password_confirm"), !fontWorkspace.getBusy() && fontWorkspace.getDownloadPassword().length() == 6, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(224548152, true, new Function3() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda28
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return FontManagerScreenKt.FontDownloadPage$lambda$339$lambda$331$lambda$330(MutableState.this, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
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

    static final Unit FontDownloadPage$lambda$339$lambda$331$lambda$329$lambda$328(JSONObject jSONObject, FontWorkspace fontWorkspace, MutableState mutableState, MutableState mutableState2, MutableState mutableState3) {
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
            boolean changed = composer.changed(mutableState) | composer.changedInstance(fontWorkspace);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda36
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FontManagerScreenKt.FontDownloadPage$lambda$339$lambda$334$lambda$333$lambda$332(FontWorkspace.this, mutableState);
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonKt.TextButton((Function0) rememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$FontManagerScreenKt.INSTANCE.m8649getLambda$591499078$app(), composer, 805306368, Videoio.CAP_PROP_XI_DEBOUNCE_POL);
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
        Composer startRestartGroup = composer.startRestartGroup(-252541012);
        ComposerKt.sourceInformation(startRestartGroup, "C(CapturePanel)N(w):FontManagerScreen.kt#z4vgs6");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(w) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-252541012, i2, -1, "com.example.xie.workbench.fonts.CapturePanel (FontManagerScreen.kt:403)");
            }
            String captureUrl = w.getCaptureUrl();
            if (captureUrl == null) {
                startRestartGroup.startReplaceGroup(1333494360);
            } else {
                startRestartGroup.startReplaceGroup(1333494361);
                ComposerKt.sourceInformation(startRestartGroup, "*405@31336L66,406@31480L10,406@31411L90");
                Modifier testTag = TestTagKt.testTag(Modifier.INSTANCE, "font_capture_qr");
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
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
                Updater.m4644setimpl(m4636constructorimpl, maybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4644setimpl(m4636constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4640initimpl(m4636constructorimpl, Integer.valueOf(hashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4642reconcileimpl(m4636constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4644setimpl(m4636constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 474736739, "C405@31377L24:FontManagerScreen.kt#z4vgs6");
                PhotoPanelsKt.QrPreview(captureUrl, "扫码录入二维码", null, startRestartGroup, 48, 4);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                startRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                LocalizedUiKt.m8673UiTextIbK3jfQ("已收到 " + w.getCaptureCount() + " / " + w.getCaptureTotal(), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(startRestartGroup, MaterialTheme.$stable).getBodySmall(), false, startRestartGroup, 0, 0, 196606);
                startRestartGroup = startRestartGroup;
            }
            startRestartGroup.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.fonts.FontManagerScreenKt$$ExternalSyntheticLambda113
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FontManagerScreenKt.CapturePanel$lambda$343(FontWorkspace.this, i, (Composer) obj, ((Integer) obj2).intValue());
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
