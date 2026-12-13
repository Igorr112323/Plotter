package com.example.xie.workbench;

import android.content.Context;
import android.content.res.AssetManager;
import android.view.View;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.AspectRatioKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.BoxWithConstraintsKt;
import androidx.compose.foundation.layout.BoxWithConstraintsScope;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.p000ui.Alignment;
import androidx.compose.p000ui.ComposedModifierKt;
import androidx.compose.p000ui.Modifier;
import androidx.compose.p000ui.draw.ClipKt;
import androidx.compose.p000ui.geometry.Offset;
import androidx.compose.p000ui.geometry.Size;
import androidx.compose.p000ui.graphics.ColorFilter;
import androidx.compose.p000ui.graphics.drawscope.DrawScope;
import androidx.compose.p000ui.graphics.drawscope.Stroke;
import androidx.compose.p000ui.graphics.painter.Painter;
import androidx.compose.p000ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.p000ui.input.pointer.PointerInputEventHandler;
import androidx.compose.p000ui.input.pointer.PointerInputScope;
import androidx.compose.p000ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.p000ui.layout.ContentScale;
import androidx.compose.p000ui.layout.MeasurePolicy;
import androidx.compose.p000ui.node.ComposeUiNode;
import androidx.compose.p000ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p000ui.platform.CompositionLocalsKt;
import androidx.compose.p000ui.platform.TestTagKt;
import androidx.compose.p000ui.res.PainterResources_androidKt;
import androidx.compose.p000ui.unit.C1364Dp;
import androidx.compose.p000ui.unit.Density;
import androidx.compose.p000ui.unit.DensityKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import androidx.profileinstaller.ProfileVerifier;
import com.example.xie.C1825R;
import com.example.xie.p003ui.theme.CloudColors;
import com.example.xie.workbench.localization.LocalizedUiKt;
import com.example.xie.workbench.localization.UiLanguage;
import com.example.xie.workbench.storage.FileWorkbenchStore;
import com.example.xie.workbench.writing.BundledFonts;
import com.example.xie.workbench.writing.NoteEditorKt;
import com.example.xie.workbench.writing.TextWritingSheetsKt;
import com.example.xie.workbench.writing.WritingEngine;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.ClosedRange;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import org.bouncycastle.asn1.cmc.BodyPartID;
import org.bouncycastle.i18n.MessageBundle;
import org.bouncycastle.pqc.crypto.crystals.kyber.KyberEngine;
import org.json.JSONException;
import org.opencv.imgproc.Imgproc;
import org.opencv.videoio.Videoio;

/* JADX INFO: compiled from: NoteOperationDemo.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000V\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0011\u001a\u001b\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005H\u0001¢\u0006\u0002\u0010\u0006\u001a\u001b\u0010\u0007\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005H\u0001¢\u0006\u0002\u0010\u0006\u001a\u001b\u0010\b\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005H\u0001¢\u0006\u0002\u0010\u0006\u001a#\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000b2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005H\u0001¢\u0006\u0002\u0010\f\u001a\u0089\u0001\u0010\r\u001a\u00020\u00032\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u00012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\u0014\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u00132\u0019\b\u0002\u0010\u0015\u001a\u0013\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00030\u0013¢\u0006\u0002\b\u00172\u001d\u0010\u0018\u001a\u0019\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00030\u0019¢\u0006\u0002\b\u0017H\u0001¢\u0006\u0002\u0010\u001a\u001a\u001c\u0010\u001b\u001a\u00020\u0003*\u00020\u00162\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u0010H\u0000\u001ay\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u00012\u0006\u0010\"\u001a\u00020\u00012\u0006\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u00012\u0006\u0010&\u001a\u00020$2\u0006\u0010'\u001a\u00020$2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005H\u0003¢\u0006\u0002\u0010+\u001a%\u0010,\u001a\u00020\u00032\u0006\u0010-\u001a\u00020\u00162\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u0010H\u0003¢\u0006\u0002\u0010.\u001a%\u0010/\u001a\u00020\u00032\u0006\u0010-\u001a\u00020\u00162\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u0010H\u0003¢\u0006\u0002\u0010.\u001a\u001d\u00100\u001a\u00020\u00032\u0006\u0010!\u001a\u00020\u00012\u0006\u00101\u001a\u00020$H\u0003¢\u0006\u0002\u00102\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000¨\u00063²\u0006\n\u00104\u001a\u00020\u001fX\u008a\u008e\u0002²\u0006\n\u0010#\u001a\u00020$X\u008a\u008e\u0002²\u0006\n\u00105\u001a\u00020\u001fX\u008a\u008e\u0002"}, m444d2 = {"SettingsDemoOverview", "", "NoteOperationDemo", "", "onFinish", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "LessonOperationDemo", "TableOperationDemo", "TextOperationDemo", "mode", "Lcom/example/xie/workbench/CreationMode;", "(Lcom/example/xie/workbench/CreationMode;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "OperationDemo", "steps", "", "Lcom/example/xie/workbench/NoteDemoStep;", "testTag", "compactCoachFraction", "Lkotlin/Function1;", "", "initializeExample", "Lcom/example/xie/workbench/WorkbenchState;", "Lkotlin/ExtensionFunctionType;", "prepare", "Lkotlin/Function2;", "(Ljava/util/List;Lcom/example/xie/workbench/CreationMode;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "prepareTextDemo", "step", "NoteDemoCoach", "index", "", "stepCount", MessageBundle.TITLE_ENTRY, "caption", "sound", "", "audioError", "preparing", "compactHeader", "onSound", "onPrevious", "onNext", "(IILjava/lang/String;Ljava/lang/String;ZLjava/lang/String;ZZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "NoteDemoPage", "state", "(Lcom/example/xie/workbench/WorkbenchState;Lcom/example/xie/workbench/CreationMode;Lcom/example/xie/workbench/NoteDemoStep;Landroidx/compose/runtime/Composer;I)V", "NoteDemoSceneContent", "GridDemoPaper", "markOrigin", "(Ljava/lang/String;ZLandroidx/compose/runtime/Composer;I)V", "app", "savedIndex", "preparedIndex"}, m445k = 2, m446mv = {2, 2, 0}, m448xi = 48)
public final class NoteOperationDemoKt {
    public static final String SettingsDemoOverview = "settings_demo_overview";

    /* JADX INFO: compiled from: NoteOperationDemo.kt */
    @Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[Lifecycle.Event.values().length];
            try {
                iArr[Lifecycle.Event.ON_RESUME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Lifecycle.Event.ON_PAUSE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[NoteDemoScene.values().length];
            try {
                iArr2[NoteDemoScene.INPUT.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[NoteDemoScene.CHECK.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[NoteDemoScene.LESSON_SHEET.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[NoteDemoScene.EDITOR.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[NoteDemoScene.TEMPLATE.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[NoteDemoScene.FONDANT_SHEET.ordinal()] = 6;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[NoteDemoScene.PARAMETERS.ordinal()] = 7;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[NoteDemoScene.MEASURE.ordinal()] = 8;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[NoteDemoScene.CABLE.ordinal()] = 9;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr2[NoteDemoScene.FONTS.ordinal()] = 10;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr2[NoteDemoScene.MACHINE.ordinal()] = 11;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr2[NoteDemoScene.MACHINE_PAGE.ordinal()] = 12;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr2[NoteDemoScene.CONNECTION.ordinal()] = 13;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr2[NoteDemoScene.CONNECTED.ordinal()] = 14;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr2[NoteDemoScene.LAYOUT.ordinal()] = 15;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr2[NoteDemoScene.COLOR.ordinal()] = 16;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr2[NoteDemoScene.ALIGN.ordinal()] = 17;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr2[NoteDemoScene.SETTINGS.ordinal()] = 18;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr2[NoteDemoScene.SOFTWARE_SETTINGS.ordinal()] = 19;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr2[NoteDemoScene.SPEED_SETTINGS.ordinal()] = 20;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr2[NoteDemoScene.STROKE_DYNAMICS.ordinal()] = 21;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr2[NoteDemoScene.CHARACTER_SETTINGS.ordinal()] = 22;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr2[NoteDemoScene.COORDINATE_SETTINGS.ordinal()] = 23;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr2[NoteDemoScene.MODE_SETTINGS.ordinal()] = 24;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr2[NoteDemoScene.CHARACTER_SHEET.ordinal()] = 25;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                iArr2[NoteDemoScene.FONT_MANAGER.ordinal()] = 26;
            } catch (NoSuchFieldError unused28) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    static final Unit GridDemoPaper$lambda$93(String str, boolean z, int i, Composer composer, int i2) {
        GridDemoPaper(str, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit LessonOperationDemo$lambda$5(Function0 function0, int i, Composer composer, int i2) {
        LessonOperationDemo(function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit NoteDemoCoach$lambda$70(int i, int i2, String str, String str2, boolean z, String str3, boolean z2, boolean z3, Function0 function0, Function0 function1, Function0 function2, int i3, int i4, Composer composer, int i5) {
        NoteDemoCoach(i, i2, str, str2, z, str3, z2, z3, function0, function1, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), RecomposeScopeImplKt.updateChangedFlags(i4));
        return Unit.INSTANCE;
    }

    static final Unit NoteDemoPage$lambda$77(WorkbenchState workbenchState, CreationMode creationMode, NoteDemoStep noteDemoStep, int i, Composer composer, int i2) {
        NoteDemoPage(workbenchState, creationMode, noteDemoStep, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit NoteDemoSceneContent$lambda$85(WorkbenchState workbenchState, CreationMode creationMode, NoteDemoStep noteDemoStep, int i, Composer composer, int i2) throws JSONException {
        NoteDemoSceneContent(workbenchState, creationMode, noteDemoStep, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit NoteDemoSceneContent$lambda$88(WorkbenchState workbenchState, CreationMode creationMode, NoteDemoStep noteDemoStep, int i, Composer composer, int i2) throws JSONException {
        NoteDemoSceneContent(workbenchState, creationMode, noteDemoStep, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit NoteOperationDemo$lambda$0(Function0 function0, int i, Composer composer, int i2) {
        NoteOperationDemo(function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit OperationDemo$lambda$60(List list, CreationMode creationMode, String str, Function0 function0, Function1 function1, Function1 function2, Function2 function3, int i, int i2, Composer composer, int i3) {
        OperationDemo(list, creationMode, str, function0, function1, function2, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit TableOperationDemo$lambda$10(Function0 function0, int i, Composer composer, int i2) {
        TableOperationDemo(function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit TextOperationDemo$lambda$15(CreationMode creationMode, Function0 function0, int i, Composer composer, int i2) {
        TextOperationDemo(creationMode, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void NoteOperationDemo(final Function0<Unit> onFinish, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(onFinish, "onFinish");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1193840776);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(NoteOperationDemo)N(onFinish)59@2473L46:NoteOperationDemo.kt#o00eoc");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(onFinish) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1193840776, i2, -1, "com.example.xie.workbench.NoteOperationDemo (NoteOperationDemo.kt:59)");
            }
            TextOperationDemo(CreationMode.NOTE, onFinish, composerStartRestartGroup, ((i2 << 3) & 112) | 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.NoteOperationDemoKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return NoteOperationDemoKt.NoteOperationDemo$lambda$0(onFinish, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void LessonOperationDemo(Function0<Unit> onFinish, Composer composer, final int i) {
        int i2;
        final Function0<Unit> function0;
        Intrinsics.checkNotNullParameter(onFinish, "onFinish");
        Composer composerStartRestartGroup = composer.startRestartGroup(1277258302);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(LessonOperationDemo)N(onFinish)64@2709L8,65@2733L25,62@2590L171:NoteOperationDemo.kt#o00eoc");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(onFinish) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            function0 = onFinish;
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1277258302, i2, -1, "com.example.xie.workbench.LessonOperationDemo (NoteOperationDemo.kt:62)");
            }
            List<NoteDemoStep> lessonDemoSteps = LessonDemoStepsKt.getLessonDemoSteps();
            CreationMode creationMode = CreationMode.LESSON;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -915412410, "CC(remember):NoteOperationDemo.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.example.xie.workbench.NoteOperationDemoKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return NoteOperationDemoKt.LessonOperationDemo$lambda$2$lambda$1((NoteDemoStep) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            Function1 function1 = (Function1) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -915411625, "CC(remember):NoteOperationDemo.kt#9igjgp");
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function2() { // from class: com.example.xie.workbench.NoteOperationDemoKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return NoteOperationDemoKt.LessonOperationDemo$lambda$4$lambda$3((WorkbenchState) obj, (NoteDemoStep) obj2);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            function0 = onFinish;
            OperationDemo(lessonDemoSteps, creationMode, "lesson_operation_demo", function0, function1, null, (Function2) objRememberedValue2, composerStartRestartGroup, ((i2 << 9) & 7168) | 1597872, 32);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.NoteOperationDemoKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return NoteOperationDemoKt.LessonOperationDemo$lambda$5(function0, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Float LessonOperationDemo$lambda$2$lambda$1(NoteDemoStep it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Float.valueOf(0.54f);
    }

    static final Unit LessonOperationDemo$lambda$4$lambda$3(WorkbenchState OperationDemo, NoteDemoStep it) {
        Intrinsics.checkNotNullParameter(OperationDemo, "$this$OperationDemo");
        Intrinsics.checkNotNullParameter(it, "it");
        LessonDemoStepsKt.prepareLessonDemo(OperationDemo, it);
        return Unit.INSTANCE;
    }

    public static final void TableOperationDemo(Function0<Unit> onFinish, Composer composer, final int i) {
        int i2;
        final Function0<Unit> function0;
        Intrinsics.checkNotNullParameter(onFinish, "onFinish");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1843719752);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(TableOperationDemo)N(onFinish)71@2947L8,72@2971L24,69@2831L167:NoteOperationDemo.kt#o00eoc");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(onFinish) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            function0 = onFinish;
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1843719752, i2, -1, "com.example.xie.workbench.TableOperationDemo (NoteOperationDemo.kt:69)");
            }
            List<NoteDemoStep> tableDemoSteps = TableDemoStepsKt.getTableDemoSteps();
            CreationMode creationMode = CreationMode.TABLE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2006817472, "CC(remember):NoteOperationDemo.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.example.xie.workbench.NoteOperationDemoKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return NoteOperationDemoKt.TableOperationDemo$lambda$7$lambda$6((NoteDemoStep) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            Function1 function1 = (Function1) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2006818256, "CC(remember):NoteOperationDemo.kt#9igjgp");
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function2() { // from class: com.example.xie.workbench.NoteOperationDemoKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return NoteOperationDemoKt.TableOperationDemo$lambda$9$lambda$8((WorkbenchState) obj, (NoteDemoStep) obj2);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            function0 = onFinish;
            OperationDemo(tableDemoSteps, creationMode, "table_operation_demo", function0, function1, null, (Function2) objRememberedValue2, composerStartRestartGroup, ((i2 << 9) & 7168) | 1597872, 32);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.NoteOperationDemoKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return NoteOperationDemoKt.TableOperationDemo$lambda$10(function0, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Float TableOperationDemo$lambda$7$lambda$6(NoteDemoStep it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Float.valueOf(0.54f);
    }

    static final Unit TableOperationDemo$lambda$9$lambda$8(WorkbenchState OperationDemo, NoteDemoStep it) {
        Intrinsics.checkNotNullParameter(OperationDemo, "$this$OperationDemo");
        Intrinsics.checkNotNullParameter(it, "it");
        TableDemoStepsKt.prepareTableDemo(OperationDemo, it);
        return Unit.INSTANCE;
    }

    public static final void TextOperationDemo(final CreationMode mode, Function0<Unit> onFinish, Composer composer, final int i) {
        int i2;
        final CreationMode creationMode;
        final Function0<Unit> function0;
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(onFinish, "onFinish");
        Composer composerStartRestartGroup = composer.startRestartGroup(1465021579);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(TextOperationDemo)N(mode,onFinish)81@3328L321,89@3669L39,79@3191L524:NoteOperationDemo.kt#o00eoc");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(mode.ordinal()) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onFinish) ? 32 : 16;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            creationMode = mode;
            function0 = onFinish;
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1465021579, i2, -1, "com.example.xie.workbench.TextOperationDemo (NoteOperationDemo.kt:76)");
            }
            final boolean z = mode == CreationMode.GRID;
            List<NoteDemoStep> gridDemoSteps = z ? GridDemoStepsKt.getGridDemoSteps() : NoteDemoStepsKt.getNoteDemoSteps();
            String str = z ? "grid_operation_demo" : "note_operation_demo";
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -863524852, "CC(remember):NoteOperationDemo.kt#9igjgp");
            boolean zChanged = composerStartRestartGroup.changed(z);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.example.xie.workbench.NoteOperationDemoKt$$ExternalSyntheticLambda38
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return NoteOperationDemoKt.TextOperationDemo$lambda$12$lambda$11(z, (NoteDemoStep) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            Function1 function1 = (Function1) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -863514222, "CC(remember):NoteOperationDemo.kt#9igjgp");
            boolean z2 = (i2 & 14) == 4;
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (z2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function2() { // from class: com.example.xie.workbench.NoteOperationDemoKt$$ExternalSyntheticLambda39
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return NoteOperationDemoKt.TextOperationDemo$lambda$14$lambda$13(mode, (WorkbenchState) obj, (NoteDemoStep) obj2);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            function0 = onFinish;
            List<NoteDemoStep> list = gridDemoSteps;
            creationMode = mode;
            OperationDemo(list, creationMode, str, function0, function1, null, (Function2) objRememberedValue2, composerStartRestartGroup, ((i2 << 6) & 7168) | ((i2 << 3) & 112), 32);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.NoteOperationDemoKt$$ExternalSyntheticLambda40
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return NoteOperationDemoKt.TextOperationDemo$lambda$15(creationMode, function0, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Float TextOperationDemo$lambda$12$lambda$11(boolean z, NoteDemoStep step) {
        Intrinsics.checkNotNullParameter(step, "step");
        if (z) {
            return Float.valueOf(0.56f);
        }
        if (CollectionsKt.listOf((Object[]) new NoteDemoScene[]{NoteDemoScene.INPUT, NoteDemoScene.FONTS, NoteDemoScene.PARAMETERS, NoteDemoScene.TEMPLATE}).contains(step.getScene())) {
            return Float.valueOf(Intrinsics.areEqual(step.getId(), "note_advanced_pages_0_173") ? 0.53f : 0.49f);
        }
        return null;
    }

    static final Unit TextOperationDemo$lambda$14$lambda$13(CreationMode creationMode, WorkbenchState OperationDemo, NoteDemoStep step) {
        Intrinsics.checkNotNullParameter(OperationDemo, "$this$OperationDemo");
        Intrinsics.checkNotNullParameter(step, "step");
        prepareTextDemo(OperationDemo, creationMode, step);
        return Unit.INSTANCE;
    }

    static final Unit OperationDemo$lambda$17$lambda$16(WorkbenchState workbenchState) {
        Intrinsics.checkNotNullParameter(workbenchState, "<this>");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:107:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:110:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:113:0x030b  */
    /* JADX WARN: Code duplicated, block: B:114:0x0378  */
    /* JADX WARN: Code duplicated, block: B:117:0x038f  */
    /* JADX WARN: Code duplicated, block: B:119:0x0397  */
    /* JADX WARN: Code duplicated, block: B:122:0x03b6  */
    /* JADX WARN: Code duplicated, block: B:123:0x03b8  */
    /* JADX WARN: Code duplicated, block: B:126:0x03ce  */
    /* JADX WARN: Code duplicated, block: B:130:0x03dc  */
    /* JADX WARN: Code duplicated, block: B:133:0x0448  */
    /* JADX WARN: Code duplicated, block: B:135:0x044e  */
    /* JADX WARN: Code duplicated, block: B:138:0x0459  */
    /* JADX WARN: Code duplicated, block: B:140:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:53:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:54:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:58:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:59:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:62:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:64:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:66:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:68:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:71:0x0100  */
    /* JADX WARN: Code duplicated, block: B:74:0x011b  */
    /* JADX WARN: Code duplicated, block: B:77:0x0159  */
    /* JADX WARN: Code duplicated, block: B:80:0x0180  */
    /* JADX WARN: Code duplicated, block: B:83:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:84:0x01be  */
    /* JADX WARN: Code duplicated, block: B:87:0x0218  */
    /* JADX WARN: Code duplicated, block: B:88:0x021d  */
    /* JADX WARN: Code duplicated, block: B:93:0x023c  */
    /* JADX WARN: Code duplicated, block: B:96:0x0268  */
    /* JADX WARN: Code duplicated, block: B:99:0x0273  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void OperationDemo(final List<NoteDemoStep> steps, final CreationMode mode, final String testTag, final Function0<Unit> onFinish, final Function1<? super NoteDemoStep, Float> compactCoachFraction, Function1<? super WorkbenchState, Unit> function1, final Function2<? super WorkbenchState, ? super NoteDemoStep, Unit> prepare, Composer composer, final int i, final int i2) {
        int i3;
        Function1<? super WorkbenchState, Unit> function2;
        boolean z;
        final Function1<? super WorkbenchState, Unit> function3;
        Composer composer2;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Function1<? super WorkbenchState, Unit> function4;
        Object objRememberedValue;
        MutableIntState mutableIntState;
        int iCoerceIn;
        Object objRememberedValue2;
        final MutableState mutableState;
        Object objRememberedValue3;
        final MutableIntState mutableIntState2;
        NoteDemoStep noteDemoStep;
        final String strUiText;
        String strUiText2;
        int i4;
        Locale locale;
        final Context applicationContext;
        LifecycleOwner lifecycleOwner;
        final Lifecycle lifecycle;
        boolean zChanged;
        Object objRememberedValue4;
        final NoteDemoNarration noteDemoNarration;
        boolean zChangedInstance;
        Object objRememberedValue5;
        MutableIntState mutableIntState3;
        boolean zChangedInstance2;
        NoteOperationDemoKt$OperationDemo$3$1 noteOperationDemoKt$OperationDemo$3$1RememberedValue;
        NoteDemoNarration noteDemoNarration2;
        Object objRememberedValue6;
        final ViewModelStore viewModelStore;
        Object objRememberedValue7;
        Object obj;
        WorkbenchState workbenchState;
        boolean zChangedInstance3;
        Object objRememberedValue8;
        boolean z2;
        boolean zChangedInstance4;
        NoteOperationDemoKt$OperationDemo$5$1 noteOperationDemoKt$OperationDemo$5$1RememberedValue;
        int i5;
        int i6;
        final WorkbenchState workbenchState2;
        Object objRememberedValue9;
        int i7;
        Intrinsics.checkNotNullParameter(steps, "steps");
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(testTag, "testTag");
        Intrinsics.checkNotNullParameter(onFinish, "onFinish");
        Intrinsics.checkNotNullParameter(compactCoachFraction, "compactCoachFraction");
        Intrinsics.checkNotNullParameter(prepare, "prepare");
        Composer composerStartRestartGroup = composer.startRestartGroup(394171141);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(OperationDemo)N(steps,mode,testTag,onFinish,compactCoachFraction,initializeExample,prepare)100@3964L2,103@4063L24,103@4046L41,105@4173L25,105@4156L42,106@4224L34,108@4305L20,110@4438L7,111@4484L7,112@4541L7,113@4609L66,114@4719L558,114@4680L597,129@5340L76,129@5282L134,132@5433L29,133@5481L452,143@5962L31,143@5938L55,144@6019L67,144@5998L88,148@6151L1482,148@6091L1542:NoteOperationDemo.kt#o00eoc");
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(steps) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(mode.ordinal()) ? 32 : 16;
        }
        if ((i & KyberEngine.KyberPolyBytes) == 0) {
            i3 |= composerStartRestartGroup.changed(testTag) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onFinish) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(compactCoachFraction) ? 16384 : 8192;
        }
        int i8 = i2 & 32;
        if (i8 == 0) {
            if ((196608 & i) == 0) {
                function2 = function1;
                i3 |= composerStartRestartGroup.changedInstance(function2) ? 131072 : 65536;
            }
            if ((1572864 & i) == 0) {
                if (composerStartRestartGroup.changedInstance(prepare)) {
                    i7 = 1048576;
                } else {
                    i7 = 524288;
                }
                i3 |= i7;
            }
            if ((599187 & i3) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
                Composer composer3 = composerStartRestartGroup;
                composer3.skipToGroupEnd();
                function3 = function2;
                composer2 = composer3;
            } else {
                if (i8 != 0) {
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 841352295, "CC(remember):NoteOperationDemo.kt#9igjgp");
                    objRememberedValue9 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue9 = new Function1() { // from class: com.example.xie.workbench.NoteOperationDemoKt$$ExternalSyntheticLambda19
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return NoteOperationDemoKt.OperationDemo$lambda$17$lambda$16((WorkbenchState) obj2);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
                    }
                    function4 = (Function1) objRememberedValue9;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                } else {
                    function4 = function2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(394171141, i3, -1, "com.example.xie.workbench.OperationDemo (NoteOperationDemo.kt:102)");
                }
                Object[] objArr = new Object[0];
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 841355485, "CC(remember):NoteOperationDemo.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.example.xie.workbench.NoteOperationDemoKt$$ExternalSyntheticLambda20
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SnapshotIntStateKt.mutableIntStateOf(0);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                mutableIntState = (MutableIntState) RememberSaveableKt.rememberSaveable(objArr, (Function0) objRememberedValue, composerStartRestartGroup, 48);
                iCoerceIn = RangesKt.coerceIn(OperationDemo$lambda$20(mutableIntState), (ClosedRange<Integer>) CollectionsKt.getIndices(steps));
                Object[] objArr2 = new Object[0];
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 841359006, "CC(remember):NoteOperationDemo.kt#9igjgp");
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function0() { // from class: com.example.xie.workbench.NoteOperationDemoKt$$ExternalSyntheticLambda21
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                mutableState = (MutableState) RememberSaveableKt.rememberSaveable(objArr2, (Function0) objRememberedValue2, composerStartRestartGroup, 48);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 841360647, "CC(remember):NoteOperationDemo.kt#9igjgp");
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = SnapshotIntStateKt.mutableIntStateOf(-1);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                mutableIntState2 = (MutableIntState) objRememberedValue3;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                noteDemoStep = steps.get(iCoerceIn);
                strUiText = LocalizedUiKt.uiText(noteDemoStep.getCaption(), composerStartRestartGroup, 0);
                if (StringsKt.isBlank(strUiText)) {
                    composerStartRestartGroup.startReplaceGroup(841365399);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "109@4373L18");
                    strUiText2 = LocalizedUiKt.uiText(noteDemoStep.getTitle(), composerStartRestartGroup, 0);
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(841366156);
                    composerStartRestartGroup.endReplaceGroup();
                    strUiText2 = strUiText;
                }
                ProvidableCompositionLocal<UiLanguage> localUiLanguage = LocalizedUiKt.getLocalUiLanguage();
                i4 = i3;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume = composerStartRestartGroup.consume(localUiLanguage);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                locale = ((UiLanguage) objConsume).getLocale();
                ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume2 = composerStartRestartGroup.consume(localContext);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                applicationContext = ((Context) objConsume2).getApplicationContext();
                ProvidableCompositionLocal<View> localView = AndroidCompositionLocals_androidKt.getLocalView();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume3 = composerStartRestartGroup.consume(localView);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                lifecycleOwner = ViewTreeLifecycleOwner.get((View) objConsume3);
                if (lifecycleOwner != null) {
                    lifecycle = lifecycleOwner.getLifecycle();
                } else {
                    lifecycle = null;
                }
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 841372999, "CC(remember):NoteOperationDemo.kt#9igjgp");
                zChanged = composerStartRestartGroup.changed(applicationContext) | composerStartRestartGroup.changed(lifecycle);
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (!zChanged || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    Intrinsics.checkNotNull(applicationContext);
                    objRememberedValue4 = new NoteDemoNarration(applicationContext, OperationDemo$lambda$24(mutableState));
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                noteDemoNarration = (NoteDemoNarration) objRememberedValue4;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 841377011, "CC(remember):NoteOperationDemo.kt#9igjgp");
                zChangedInstance = composerStartRestartGroup.changedInstance(noteDemoNarration) | composerStartRestartGroup.changedInstance(lifecycle);
                objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance) {
                    mutableIntState3 = mutableIntState;
                } else {
                    mutableIntState3 = mutableIntState;
                    if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    EffectsKt.DisposableEffect(noteDemoNarration, lifecycle, (Function1) objRememberedValue5, composerStartRestartGroup, 0);
                    Object[] objArr3 = {noteDemoNarration, noteDemoStep.getId(), strUiText2, locale};
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 841396401, "CC(remember):NoteOperationDemo.kt#9igjgp");
                    zChangedInstance2 = composerStartRestartGroup.changedInstance(noteDemoNarration) | composerStartRestartGroup.changed(strUiText2) | composerStartRestartGroup.changedInstance(locale) | composerStartRestartGroup.changedInstance(noteDemoStep);
                    noteOperationDemoKt$OperationDemo$3$1RememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChangedInstance2 || noteOperationDemoKt$OperationDemo$3$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                        noteDemoNarration2 = noteDemoNarration;
                        noteOperationDemoKt$OperationDemo$3$1RememberedValue = new NoteOperationDemoKt$OperationDemo$3$1(noteDemoNarration2, strUiText2, locale, noteDemoStep, null);
                        composerStartRestartGroup.updateRememberedValue(noteOperationDemoKt$OperationDemo$3$1RememberedValue);
                    } else {
                        noteDemoNarration2 = noteDemoNarration;
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    EffectsKt.LaunchedEffect(objArr3, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) noteOperationDemoKt$OperationDemo$3$1RememberedValue, composerStartRestartGroup, 0);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 841399330, "CC(remember):NoteOperationDemo.kt#9igjgp");
                    objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue6 = new ViewModelStore();
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                    }
                    viewModelStore = (ViewModelStore) objRememberedValue6;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 841401289, "CC(remember):NoteOperationDemo.kt#9igjgp");
                    objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                        WorkbenchState workbenchState3 = (WorkbenchState) new ViewModelProvider(viewModelStore, new ViewModelProvider.NewInstanceFactory(), null, 4, null).get(testTag, WorkbenchState.class);
                        workbenchState3.getValues().put("origin", "左上");
                        workbenchState3.getToggles().put("reverseX", false);
                        workbenchState3.getToggles().put("reverseY", false);
                        workbenchState3.getToggles().put("swapXY", false);
                        workbenchState3.initializeWritingEngine(new Function0() { // from class: com.example.xie.workbench.NoteOperationDemoKt$$ExternalSyntheticLambda24
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return NoteOperationDemoKt.OperationDemo$lambda$38$lambda$37$lambda$36(applicationContext);
                            }
                        });
                        function4.invoke(workbenchState3);
                        composerStartRestartGroup.updateRememberedValue(workbenchState3);
                        obj = workbenchState3;
                    } else {
                        obj = objRememberedValue7;
                    }
                    workbenchState = (WorkbenchState) obj;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 841416260, "CC(remember):NoteOperationDemo.kt#9igjgp");
                    zChangedInstance3 = composerStartRestartGroup.changedInstance(viewModelStore);
                    objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                    if (!zChangedInstance3 || objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue8 = new Function1() { // from class: com.example.xie.workbench.NoteOperationDemoKt$$ExternalSyntheticLambda25
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return NoteOperationDemoKt.OperationDemo$lambda$41$lambda$40(viewModelStore, (DisposableEffectScope) obj2);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    EffectsKt.DisposableEffect(viewModelStore, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) objRememberedValue8, composerStartRestartGroup, 0);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 841418120, "CC(remember):NoteOperationDemo.kt#9igjgp");
                    if ((i4 & 3670016) == 1048576) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    zChangedInstance4 = z2 | composerStartRestartGroup.changedInstance(workbenchState) | composerStartRestartGroup.changedInstance(noteDemoStep) | composerStartRestartGroup.changed(iCoerceIn);
                    noteOperationDemoKt$OperationDemo$5$1RememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChangedInstance4 || noteOperationDemoKt$OperationDemo$5$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                        i5 = iCoerceIn;
                        i6 = 1;
                        NoteOperationDemoKt$OperationDemo$5$1 noteOperationDemoKt$OperationDemo$5$1 = new NoteOperationDemoKt$OperationDemo$5$1(prepare, workbenchState, noteDemoStep, i5, mutableIntState2, null);
                        workbenchState2 = workbenchState;
                        noteDemoStep = noteDemoStep;
                        noteOperationDemoKt$OperationDemo$5$1RememberedValue = noteOperationDemoKt$OperationDemo$5$1;
                        composerStartRestartGroup.updateRememberedValue(noteOperationDemoKt$OperationDemo$5$1RememberedValue);
                    } else {
                        workbenchState2 = workbenchState;
                        i5 = iCoerceIn;
                        i6 = 1;
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    EffectsKt.LaunchedEffect(noteDemoStep, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) noteOperationDemoKt$OperationDemo$5$1RememberedValue, composerStartRestartGroup, 0);
                    Function1<? super WorkbenchState, Unit> function5 = function4;
                    final NoteDemoStep noteDemoStep2 = noteDemoStep;
                    final NoteDemoNarration noteDemoNarration3 = noteDemoNarration2;
                    final MutableIntState mutableIntState4 = mutableIntState3;
                    final int i9 = i5;
                    Composer composer4 = composerStartRestartGroup;
                    BoxWithConstraintsKt.BoxWithConstraints(TestTagKt.testTag(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, i6, null), testTag), null, false, ComposableLambdaKt.rememberComposableLambda(-1510193701, i6, new Function3() { // from class: com.example.xie.workbench.NoteOperationDemoKt$$ExternalSyntheticLambda26
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj2, Object obj3, Object obj4) {
                            return NoteOperationDemoKt.OperationDemo$lambda$59(compactCoachFraction, noteDemoStep2, i9, steps, strUiText, noteDemoNarration3, mutableState, mutableIntState4, onFinish, workbenchState2, mode, mutableIntState2, (BoxWithConstraintsScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                        }
                    }, composerStartRestartGroup, 54), composer4, 3072, 6);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function3 = function5;
                    composer2 = composer4;
                }
                objRememberedValue5 = new Function1() { // from class: com.example.xie.workbench.NoteOperationDemoKt$$ExternalSyntheticLambda23
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return NoteOperationDemoKt.OperationDemo$lambda$33$lambda$32(lifecycle, noteDemoNarration, (DisposableEffectScope) obj2);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                EffectsKt.DisposableEffect(noteDemoNarration, lifecycle, (Function1) objRememberedValue5, composerStartRestartGroup, 0);
                Object[] objArr4 = {noteDemoNarration, noteDemoStep.getId(), strUiText2, locale};
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 841396401, "CC(remember):NoteOperationDemo.kt#9igjgp");
                zChangedInstance2 = composerStartRestartGroup.changedInstance(noteDemoNarration) | composerStartRestartGroup.changed(strUiText2) | composerStartRestartGroup.changedInstance(locale) | composerStartRestartGroup.changedInstance(noteDemoStep);
                noteOperationDemoKt$OperationDemo$3$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance2) {
                    noteDemoNarration2 = noteDemoNarration;
                    noteOperationDemoKt$OperationDemo$3$1RememberedValue = new NoteOperationDemoKt$OperationDemo$3$1(noteDemoNarration2, strUiText2, locale, noteDemoStep, null);
                    composerStartRestartGroup.updateRememberedValue(noteOperationDemoKt$OperationDemo$3$1RememberedValue);
                } else {
                    noteDemoNarration2 = noteDemoNarration;
                    noteOperationDemoKt$OperationDemo$3$1RememberedValue = new NoteOperationDemoKt$OperationDemo$3$1(noteDemoNarration2, strUiText2, locale, noteDemoStep, null);
                    composerStartRestartGroup.updateRememberedValue(noteOperationDemoKt$OperationDemo$3$1RememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                EffectsKt.LaunchedEffect(objArr4, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) noteOperationDemoKt$OperationDemo$3$1RememberedValue, composerStartRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 841399330, "CC(remember):NoteOperationDemo.kt#9igjgp");
                objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue6 = new ViewModelStore();
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                }
                viewModelStore = (ViewModelStore) objRememberedValue6;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 841401289, "CC(remember):NoteOperationDemo.kt#9igjgp");
                objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                    WorkbenchState workbenchState4 = (WorkbenchState) new ViewModelProvider(viewModelStore, new ViewModelProvider.NewInstanceFactory(), null, 4, null).get(testTag, WorkbenchState.class);
                    workbenchState4.getValues().put("origin", "左上");
                    workbenchState4.getToggles().put("reverseX", false);
                    workbenchState4.getToggles().put("reverseY", false);
                    workbenchState4.getToggles().put("swapXY", false);
                    workbenchState4.initializeWritingEngine(new Function0() { // from class: com.example.xie.workbench.NoteOperationDemoKt$$ExternalSyntheticLambda24
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return NoteOperationDemoKt.OperationDemo$lambda$38$lambda$37$lambda$36(applicationContext);
                        }
                    });
                    function4.invoke(workbenchState4);
                    composerStartRestartGroup.updateRememberedValue(workbenchState4);
                    obj = workbenchState4;
                } else {
                    obj = objRememberedValue7;
                }
                workbenchState = (WorkbenchState) obj;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 841416260, "CC(remember):NoteOperationDemo.kt#9igjgp");
                zChangedInstance3 = composerStartRestartGroup.changedInstance(viewModelStore);
                objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                if (!zChangedInstance3) {
                    objRememberedValue8 = new Function1() { // from class: com.example.xie.workbench.NoteOperationDemoKt$$ExternalSyntheticLambda25
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return NoteOperationDemoKt.OperationDemo$lambda$41$lambda$40(viewModelStore, (DisposableEffectScope) obj2);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                } else {
                    objRememberedValue8 = new Function1() { // from class: com.example.xie.workbench.NoteOperationDemoKt$$ExternalSyntheticLambda25
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return NoteOperationDemoKt.OperationDemo$lambda$41$lambda$40(viewModelStore, (DisposableEffectScope) obj2);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                EffectsKt.DisposableEffect(viewModelStore, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) objRememberedValue8, composerStartRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 841418120, "CC(remember):NoteOperationDemo.kt#9igjgp");
                if ((i4 & 3670016) == 1048576) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                zChangedInstance4 = z2 | composerStartRestartGroup.changedInstance(workbenchState) | composerStartRestartGroup.changedInstance(noteDemoStep) | composerStartRestartGroup.changed(iCoerceIn);
                noteOperationDemoKt$OperationDemo$5$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance4) {
                    i5 = iCoerceIn;
                    i6 = 1;
                    NoteOperationDemoKt$OperationDemo$5$1 noteOperationDemoKt$OperationDemo$5$2 = new NoteOperationDemoKt$OperationDemo$5$1(prepare, workbenchState, noteDemoStep, i5, mutableIntState2, null);
                    workbenchState2 = workbenchState;
                    noteDemoStep = noteDemoStep;
                    noteOperationDemoKt$OperationDemo$5$1RememberedValue = noteOperationDemoKt$OperationDemo$5$2;
                    composerStartRestartGroup.updateRememberedValue(noteOperationDemoKt$OperationDemo$5$1RememberedValue);
                } else {
                    i5 = iCoerceIn;
                    i6 = 1;
                    NoteOperationDemoKt$OperationDemo$5$1 noteOperationDemoKt$OperationDemo$5$3 = new NoteOperationDemoKt$OperationDemo$5$1(prepare, workbenchState, noteDemoStep, i5, mutableIntState2, null);
                    workbenchState2 = workbenchState;
                    noteDemoStep = noteDemoStep;
                    noteOperationDemoKt$OperationDemo$5$1RememberedValue = noteOperationDemoKt$OperationDemo$5$3;
                    composerStartRestartGroup.updateRememberedValue(noteOperationDemoKt$OperationDemo$5$1RememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                EffectsKt.LaunchedEffect(noteDemoStep, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) noteOperationDemoKt$OperationDemo$5$1RememberedValue, composerStartRestartGroup, 0);
                Function1<? super WorkbenchState, Unit> function6 = function4;
                final NoteDemoStep noteDemoStep3 = noteDemoStep;
                final NoteDemoNarration noteDemoNarration4 = noteDemoNarration2;
                final MutableIntState mutableIntState5 = mutableIntState3;
                final int i10 = i5;
                Composer composer5 = composerStartRestartGroup;
                BoxWithConstraintsKt.BoxWithConstraints(TestTagKt.testTag(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, i6, null), testTag), null, false, ComposableLambdaKt.rememberComposableLambda(-1510193701, i6, new Function3() { // from class: com.example.xie.workbench.NoteOperationDemoKt$$ExternalSyntheticLambda26
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj2, Object obj3, Object obj4) {
                        return NoteOperationDemoKt.OperationDemo$lambda$59(compactCoachFraction, noteDemoStep3, i10, steps, strUiText, noteDemoNarration4, mutableState, mutableIntState5, onFinish, workbenchState2, mode, mutableIntState2, (BoxWithConstraintsScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                    }
                }, composerStartRestartGroup, 54), composer5, 3072, 6);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function3 = function6;
                composer2 = composer5;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.NoteOperationDemoKt$$ExternalSyntheticLambda27
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return NoteOperationDemoKt.OperationDemo$lambda$60(steps, mode, testTag, onFinish, compactCoachFraction, function3, prepare, i, i2, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                });
            }
        }
        i3 |= ProfileVerifier.CompilationStatus.f218xf2722a21;
        function2 = function1;
        if ((1572864 & i) == 0) {
            if (composerStartRestartGroup.changedInstance(prepare)) {
                i7 = 1048576;
            } else {
                i7 = 524288;
            }
            i3 |= i7;
        }
        if ((599187 & i3) != 599186) {
            z = true;
        } else {
            z = false;
        }
        if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
            Composer composer6 = composerStartRestartGroup;
            composer6.skipToGroupEnd();
            function3 = function2;
            composer2 = composer6;
        } else {
            if (i8 != 0) {
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 841352295, "CC(remember):NoteOperationDemo.kt#9igjgp");
                objRememberedValue9 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue9 = new Function1() { // from class: com.example.xie.workbench.NoteOperationDemoKt$$ExternalSyntheticLambda19
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return NoteOperationDemoKt.OperationDemo$lambda$17$lambda$16((WorkbenchState) obj2);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
                }
                function4 = (Function1) objRememberedValue9;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            } else {
                function4 = function2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(394171141, i3, -1, "com.example.xie.workbench.OperationDemo (NoteOperationDemo.kt:102)");
            }
            Object[] objArr5 = new Object[0];
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 841355485, "CC(remember):NoteOperationDemo.kt#9igjgp");
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.example.xie.workbench.NoteOperationDemoKt$$ExternalSyntheticLambda20
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SnapshotIntStateKt.mutableIntStateOf(0);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            mutableIntState = (MutableIntState) RememberSaveableKt.rememberSaveable(objArr5, (Function0) objRememberedValue, composerStartRestartGroup, 48);
            iCoerceIn = RangesKt.coerceIn(OperationDemo$lambda$20(mutableIntState), (ClosedRange<Integer>) CollectionsKt.getIndices(steps));
            Object[] objArr6 = new Object[0];
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 841359006, "CC(remember):NoteOperationDemo.kt#9igjgp");
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.example.xie.workbench.NoteOperationDemoKt$$ExternalSyntheticLambda21
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            mutableState = (MutableState) RememberSaveableKt.rememberSaveable(objArr6, (Function0) objRememberedValue2, composerStartRestartGroup, 48);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 841360647, "CC(remember):NoteOperationDemo.kt#9igjgp");
            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = SnapshotIntStateKt.mutableIntStateOf(-1);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            mutableIntState2 = (MutableIntState) objRememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            noteDemoStep = steps.get(iCoerceIn);
            strUiText = LocalizedUiKt.uiText(noteDemoStep.getCaption(), composerStartRestartGroup, 0);
            if (StringsKt.isBlank(strUiText)) {
                composerStartRestartGroup.startReplaceGroup(841365399);
                ComposerKt.sourceInformation(composerStartRestartGroup, "109@4373L18");
                strUiText2 = LocalizedUiKt.uiText(noteDemoStep.getTitle(), composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(841366156);
                composerStartRestartGroup.endReplaceGroup();
                strUiText2 = strUiText;
            }
            ProvidableCompositionLocal<UiLanguage> localUiLanguage2 = LocalizedUiKt.getLocalUiLanguage();
            i4 = i3;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume4 = composerStartRestartGroup.consume(localUiLanguage2);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            locale = ((UiLanguage) objConsume4).getLocale();
            ProvidableCompositionLocal<Context> localContext2 = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume5 = composerStartRestartGroup.consume(localContext2);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            applicationContext = ((Context) objConsume5).getApplicationContext();
            ProvidableCompositionLocal<View> localView2 = AndroidCompositionLocals_androidKt.getLocalView();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume6 = composerStartRestartGroup.consume(localView2);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            lifecycleOwner = ViewTreeLifecycleOwner.get((View) objConsume6);
            if (lifecycleOwner != null) {
                lifecycle = lifecycleOwner.getLifecycle();
            } else {
                lifecycle = null;
            }
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 841372999, "CC(remember):NoteOperationDemo.kt#9igjgp");
            zChanged = composerStartRestartGroup.changed(applicationContext) | composerStartRestartGroup.changed(lifecycle);
            objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (!zChanged) {
                Intrinsics.checkNotNull(applicationContext);
                objRememberedValue4 = new NoteDemoNarration(applicationContext, OperationDemo$lambda$24(mutableState));
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            } else {
                Intrinsics.checkNotNull(applicationContext);
                objRememberedValue4 = new NoteDemoNarration(applicationContext, OperationDemo$lambda$24(mutableState));
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            noteDemoNarration = (NoteDemoNarration) objRememberedValue4;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 841377011, "CC(remember):NoteOperationDemo.kt#9igjgp");
            zChangedInstance = composerStartRestartGroup.changedInstance(noteDemoNarration) | composerStartRestartGroup.changedInstance(lifecycle);
            objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance) {
                mutableIntState3 = mutableIntState;
                if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                EffectsKt.DisposableEffect(noteDemoNarration, lifecycle, (Function1) objRememberedValue5, composerStartRestartGroup, 0);
                Object[] objArr7 = {noteDemoNarration, noteDemoStep.getId(), strUiText2, locale};
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 841396401, "CC(remember):NoteOperationDemo.kt#9igjgp");
                zChangedInstance2 = composerStartRestartGroup.changedInstance(noteDemoNarration) | composerStartRestartGroup.changed(strUiText2) | composerStartRestartGroup.changedInstance(locale) | composerStartRestartGroup.changedInstance(noteDemoStep);
                noteOperationDemoKt$OperationDemo$3$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance2) {
                    noteDemoNarration2 = noteDemoNarration;
                    noteOperationDemoKt$OperationDemo$3$1RememberedValue = new NoteOperationDemoKt$OperationDemo$3$1(noteDemoNarration2, strUiText2, locale, noteDemoStep, null);
                    composerStartRestartGroup.updateRememberedValue(noteOperationDemoKt$OperationDemo$3$1RememberedValue);
                } else {
                    noteDemoNarration2 = noteDemoNarration;
                    noteOperationDemoKt$OperationDemo$3$1RememberedValue = new NoteOperationDemoKt$OperationDemo$3$1(noteDemoNarration2, strUiText2, locale, noteDemoStep, null);
                    composerStartRestartGroup.updateRememberedValue(noteOperationDemoKt$OperationDemo$3$1RememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                EffectsKt.LaunchedEffect(objArr7, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) noteOperationDemoKt$OperationDemo$3$1RememberedValue, composerStartRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 841399330, "CC(remember):NoteOperationDemo.kt#9igjgp");
                objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue6 = new ViewModelStore();
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                }
                viewModelStore = (ViewModelStore) objRememberedValue6;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 841401289, "CC(remember):NoteOperationDemo.kt#9igjgp");
                objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                    WorkbenchState workbenchState5 = (WorkbenchState) new ViewModelProvider(viewModelStore, new ViewModelProvider.NewInstanceFactory(), null, 4, null).get(testTag, WorkbenchState.class);
                    workbenchState5.getValues().put("origin", "左上");
                    workbenchState5.getToggles().put("reverseX", false);
                    workbenchState5.getToggles().put("reverseY", false);
                    workbenchState5.getToggles().put("swapXY", false);
                    workbenchState5.initializeWritingEngine(new Function0() { // from class: com.example.xie.workbench.NoteOperationDemoKt$$ExternalSyntheticLambda24
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return NoteOperationDemoKt.OperationDemo$lambda$38$lambda$37$lambda$36(applicationContext);
                        }
                    });
                    function4.invoke(workbenchState5);
                    composerStartRestartGroup.updateRememberedValue(workbenchState5);
                    obj = workbenchState5;
                } else {
                    obj = objRememberedValue7;
                }
                workbenchState = (WorkbenchState) obj;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 841416260, "CC(remember):NoteOperationDemo.kt#9igjgp");
                zChangedInstance3 = composerStartRestartGroup.changedInstance(viewModelStore);
                objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                if (!zChangedInstance3) {
                    objRememberedValue8 = new Function1() { // from class: com.example.xie.workbench.NoteOperationDemoKt$$ExternalSyntheticLambda25
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return NoteOperationDemoKt.OperationDemo$lambda$41$lambda$40(viewModelStore, (DisposableEffectScope) obj2);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                } else {
                    objRememberedValue8 = new Function1() { // from class: com.example.xie.workbench.NoteOperationDemoKt$$ExternalSyntheticLambda25
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return NoteOperationDemoKt.OperationDemo$lambda$41$lambda$40(viewModelStore, (DisposableEffectScope) obj2);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                EffectsKt.DisposableEffect(viewModelStore, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) objRememberedValue8, composerStartRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 841418120, "CC(remember):NoteOperationDemo.kt#9igjgp");
                if ((i4 & 3670016) == 1048576) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                zChangedInstance4 = z2 | composerStartRestartGroup.changedInstance(workbenchState) | composerStartRestartGroup.changedInstance(noteDemoStep) | composerStartRestartGroup.changed(iCoerceIn);
                noteOperationDemoKt$OperationDemo$5$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance4) {
                    i5 = iCoerceIn;
                    i6 = 1;
                    NoteOperationDemoKt$OperationDemo$5$1 noteOperationDemoKt$OperationDemo$5$4 = new NoteOperationDemoKt$OperationDemo$5$1(prepare, workbenchState, noteDemoStep, i5, mutableIntState2, null);
                    workbenchState2 = workbenchState;
                    noteDemoStep = noteDemoStep;
                    noteOperationDemoKt$OperationDemo$5$1RememberedValue = noteOperationDemoKt$OperationDemo$5$4;
                    composerStartRestartGroup.updateRememberedValue(noteOperationDemoKt$OperationDemo$5$1RememberedValue);
                } else {
                    i5 = iCoerceIn;
                    i6 = 1;
                    NoteOperationDemoKt$OperationDemo$5$1 noteOperationDemoKt$OperationDemo$5$5 = new NoteOperationDemoKt$OperationDemo$5$1(prepare, workbenchState, noteDemoStep, i5, mutableIntState2, null);
                    workbenchState2 = workbenchState;
                    noteDemoStep = noteDemoStep;
                    noteOperationDemoKt$OperationDemo$5$1RememberedValue = noteOperationDemoKt$OperationDemo$5$5;
                    composerStartRestartGroup.updateRememberedValue(noteOperationDemoKt$OperationDemo$5$1RememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                EffectsKt.LaunchedEffect(noteDemoStep, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) noteOperationDemoKt$OperationDemo$5$1RememberedValue, composerStartRestartGroup, 0);
                Function1<? super WorkbenchState, Unit> function7 = function4;
                final NoteDemoStep noteDemoStep4 = noteDemoStep;
                final NoteDemoNarration noteDemoNarration5 = noteDemoNarration2;
                final MutableIntState mutableIntState6 = mutableIntState3;
                final int i11 = i5;
                Composer composer7 = composerStartRestartGroup;
                BoxWithConstraintsKt.BoxWithConstraints(TestTagKt.testTag(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, i6, null), testTag), null, false, ComposableLambdaKt.rememberComposableLambda(-1510193701, i6, new Function3() { // from class: com.example.xie.workbench.NoteOperationDemoKt$$ExternalSyntheticLambda26
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj2, Object obj3, Object obj4) {
                        return NoteOperationDemoKt.OperationDemo$lambda$59(compactCoachFraction, noteDemoStep4, i11, steps, strUiText, noteDemoNarration5, mutableState, mutableIntState6, onFinish, workbenchState2, mode, mutableIntState2, (BoxWithConstraintsScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                    }
                }, composerStartRestartGroup, 54), composer7, 3072, 6);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function3 = function7;
                composer2 = composer7;
            } else {
                mutableIntState3 = mutableIntState;
            }
            objRememberedValue5 = new Function1() { // from class: com.example.xie.workbench.NoteOperationDemoKt$$ExternalSyntheticLambda23
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return NoteOperationDemoKt.OperationDemo$lambda$33$lambda$32(lifecycle, noteDemoNarration, (DisposableEffectScope) obj2);
                }
            };
            composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            EffectsKt.DisposableEffect(noteDemoNarration, lifecycle, (Function1) objRememberedValue5, composerStartRestartGroup, 0);
            Object[] objArr8 = {noteDemoNarration, noteDemoStep.getId(), strUiText2, locale};
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 841396401, "CC(remember):NoteOperationDemo.kt#9igjgp");
            zChangedInstance2 = composerStartRestartGroup.changedInstance(noteDemoNarration) | composerStartRestartGroup.changed(strUiText2) | composerStartRestartGroup.changedInstance(locale) | composerStartRestartGroup.changedInstance(noteDemoStep);
            noteOperationDemoKt$OperationDemo$3$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance2) {
                noteDemoNarration2 = noteDemoNarration;
                noteOperationDemoKt$OperationDemo$3$1RememberedValue = new NoteOperationDemoKt$OperationDemo$3$1(noteDemoNarration2, strUiText2, locale, noteDemoStep, null);
                composerStartRestartGroup.updateRememberedValue(noteOperationDemoKt$OperationDemo$3$1RememberedValue);
            } else {
                noteDemoNarration2 = noteDemoNarration;
                noteOperationDemoKt$OperationDemo$3$1RememberedValue = new NoteOperationDemoKt$OperationDemo$3$1(noteDemoNarration2, strUiText2, locale, noteDemoStep, null);
                composerStartRestartGroup.updateRememberedValue(noteOperationDemoKt$OperationDemo$3$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            EffectsKt.LaunchedEffect(objArr8, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) noteOperationDemoKt$OperationDemo$3$1RememberedValue, composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 841399330, "CC(remember):NoteOperationDemo.kt#9igjgp");
            objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue6 = new ViewModelStore();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
            }
            viewModelStore = (ViewModelStore) objRememberedValue6;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 841401289, "CC(remember):NoteOperationDemo.kt#9igjgp");
            objRememberedValue7 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                WorkbenchState workbenchState6 = (WorkbenchState) new ViewModelProvider(viewModelStore, new ViewModelProvider.NewInstanceFactory(), null, 4, null).get(testTag, WorkbenchState.class);
                workbenchState6.getValues().put("origin", "左上");
                workbenchState6.getToggles().put("reverseX", false);
                workbenchState6.getToggles().put("reverseY", false);
                workbenchState6.getToggles().put("swapXY", false);
                workbenchState6.initializeWritingEngine(new Function0() { // from class: com.example.xie.workbench.NoteOperationDemoKt$$ExternalSyntheticLambda24
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return NoteOperationDemoKt.OperationDemo$lambda$38$lambda$37$lambda$36(applicationContext);
                    }
                });
                function4.invoke(workbenchState6);
                composerStartRestartGroup.updateRememberedValue(workbenchState6);
                obj = workbenchState6;
            } else {
                obj = objRememberedValue7;
            }
            workbenchState = (WorkbenchState) obj;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 841416260, "CC(remember):NoteOperationDemo.kt#9igjgp");
            zChangedInstance3 = composerStartRestartGroup.changedInstance(viewModelStore);
            objRememberedValue8 = composerStartRestartGroup.rememberedValue();
            if (!zChangedInstance3) {
                objRememberedValue8 = new Function1() { // from class: com.example.xie.workbench.NoteOperationDemoKt$$ExternalSyntheticLambda25
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return NoteOperationDemoKt.OperationDemo$lambda$41$lambda$40(viewModelStore, (DisposableEffectScope) obj2);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
            } else {
                objRememberedValue8 = new Function1() { // from class: com.example.xie.workbench.NoteOperationDemoKt$$ExternalSyntheticLambda25
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return NoteOperationDemoKt.OperationDemo$lambda$41$lambda$40(viewModelStore, (DisposableEffectScope) obj2);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            EffectsKt.DisposableEffect(viewModelStore, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) objRememberedValue8, composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 841418120, "CC(remember):NoteOperationDemo.kt#9igjgp");
            if ((i4 & 3670016) == 1048576) {
                z2 = true;
            } else {
                z2 = false;
            }
            zChangedInstance4 = z2 | composerStartRestartGroup.changedInstance(workbenchState) | composerStartRestartGroup.changedInstance(noteDemoStep) | composerStartRestartGroup.changed(iCoerceIn);
            noteOperationDemoKt$OperationDemo$5$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance4) {
                i5 = iCoerceIn;
                i6 = 1;
                NoteOperationDemoKt$OperationDemo$5$1 noteOperationDemoKt$OperationDemo$5$6 = new NoteOperationDemoKt$OperationDemo$5$1(prepare, workbenchState, noteDemoStep, i5, mutableIntState2, null);
                workbenchState2 = workbenchState;
                noteDemoStep = noteDemoStep;
                noteOperationDemoKt$OperationDemo$5$1RememberedValue = noteOperationDemoKt$OperationDemo$5$6;
                composerStartRestartGroup.updateRememberedValue(noteOperationDemoKt$OperationDemo$5$1RememberedValue);
            } else {
                i5 = iCoerceIn;
                i6 = 1;
                NoteOperationDemoKt$OperationDemo$5$1 noteOperationDemoKt$OperationDemo$5$7 = new NoteOperationDemoKt$OperationDemo$5$1(prepare, workbenchState, noteDemoStep, i5, mutableIntState2, null);
                workbenchState2 = workbenchState;
                noteDemoStep = noteDemoStep;
                noteOperationDemoKt$OperationDemo$5$1RememberedValue = noteOperationDemoKt$OperationDemo$5$7;
                composerStartRestartGroup.updateRememberedValue(noteOperationDemoKt$OperationDemo$5$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            EffectsKt.LaunchedEffect(noteDemoStep, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) noteOperationDemoKt$OperationDemo$5$1RememberedValue, composerStartRestartGroup, 0);
            Function1<? super WorkbenchState, Unit> function8 = function4;
            final NoteDemoStep noteDemoStep5 = noteDemoStep;
            final NoteDemoNarration noteDemoNarration6 = noteDemoNarration2;
            final MutableIntState mutableIntState7 = mutableIntState3;
            final int i12 = i5;
            Composer composer8 = composerStartRestartGroup;
            BoxWithConstraintsKt.BoxWithConstraints(TestTagKt.testTag(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, i6, null), testTag), null, false, ComposableLambdaKt.rememberComposableLambda(-1510193701, i6, new Function3() { // from class: com.example.xie.workbench.NoteOperationDemoKt$$ExternalSyntheticLambda26
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                    return NoteOperationDemoKt.OperationDemo$lambda$59(compactCoachFraction, noteDemoStep5, i12, steps, strUiText, noteDemoNarration6, mutableState, mutableIntState7, onFinish, workbenchState2, mode, mutableIntState2, (BoxWithConstraintsScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                }
            }, composerStartRestartGroup, 54), composer8, 3072, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            function3 = function8;
            composer2 = composer8;
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.NoteOperationDemoKt$$ExternalSyntheticLambda27
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return NoteOperationDemoKt.OperationDemo$lambda$60(steps, mode, testTag, onFinish, compactCoachFraction, function3, prepare, i, i2, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    private static final int OperationDemo$lambda$20(MutableIntState mutableIntState) {
        return mutableIntState.getIntValue();
    }

    private static final boolean OperationDemo$lambda$24(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void OperationDemo$lambda$25(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final int OperationDemo$lambda$27(MutableIntState mutableIntState) {
        return mutableIntState.getIntValue();
    }

    static final DisposableEffectResult OperationDemo$lambda$33$lambda$32(final Lifecycle lifecycle, final NoteDemoNarration noteDemoNarration, DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        final LifecycleEventObserver lifecycleEventObserver = new LifecycleEventObserver() { // from class: com.example.xie.workbench.NoteOperationDemoKt$$ExternalSyntheticLambda33
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                NoteOperationDemoKt.OperationDemo$lambda$33$lambda$32$lambda$30(noteDemoNarration, lifecycleOwner, event);
            }
        };
        if (lifecycle != null) {
            lifecycle.addObserver(lifecycleEventObserver);
        }
        noteDemoNarration.setForeground(lifecycle == null || lifecycle.getState().isAtLeast(Lifecycle.State.RESUMED));
        return new DisposableEffectResult() { // from class: com.example.xie.workbench.NoteOperationDemoKt$OperationDemo$lambda$33$lambda$32$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
                Lifecycle lifecycle2 = lifecycle;
                if (lifecycle2 != null) {
                    lifecycle2.removeObserver(lifecycleEventObserver);
                }
                noteDemoNarration.close();
            }
        };
    }

    static final void OperationDemo$lambda$33$lambda$32$lambda$30(NoteDemoNarration noteDemoNarration, LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "<unused var>");
        Intrinsics.checkNotNullParameter(event, "event");
        int i = WhenMappings.$EnumSwitchMapping$0[event.ordinal()];
        if (i == 1) {
            noteDemoNarration.setForeground(true);
        } else {
            if (i != 2) {
                return;
            }
            noteDemoNarration.setForeground(false);
        }
    }

    static final WritingEngine OperationDemo$lambda$38$lambda$37$lambda$36(Context context) {
        AssetManager assets = context.getAssets();
        Intrinsics.checkNotNullExpressionValue(assets, "getAssets(...)");
        return BundledFonts.engine$default(new BundledFonts(assets), null, 1, null);
    }

    static final Unit OperationDemo$lambda$59(Function1 function1, final NoteDemoStep noteDemoStep, final int i, final List list, final String str, final NoteDemoNarration noteDemoNarration, final MutableState mutableState, final MutableIntState mutableIntState, final Function0 function0, final WorkbenchState workbenchState, final CreationMode creationMode, final MutableIntState mutableIntState2, BoxWithConstraintsScope BoxWithConstraints, Composer composer, int i2) {
        int i3;
        boolean z;
        Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
        ComposerKt.sourceInformation(composer, "C152@6397L442,160@6884L186:NoteOperationDemo.kt#o00eoc");
        if ((i2 & 6) == 0) {
            i3 = i2 | (composer.changed(BoxWithConstraints) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if (!composer.shouldExecute((i3 & 19) != 18, i3 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1510193701, i3, -1, "com.example.xie.workbench.OperationDemo.<anonymous> (NoteOperationDemo.kt:149)");
            }
            composer.startReplaceGroup(402801696);
            ComposerKt.sourceInformation(composer, "");
            Object objInvoke = function1.invoke(noteDemoStep);
            if (C1364Dp.m8148compareTo0680j_4(BoxWithConstraints.mo1343getMaxWidthD9Ej5fM(), C1364Dp.m8149constructorimpl(360.0f)) < 0) {
                composer.startReplaceGroup(1317222400);
                ComposerKt.sourceInformation(composer, "150@6264L7");
                ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
                ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume = composer.consume(localDensity);
                ComposerKt.sourceInformationMarkerEnd(composer);
                z = ((Density) objConsume).getFontScale() > 1.3f;
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-2115777323);
                composer.endReplaceGroup();
                z = false;
            }
            if (!z) {
                objInvoke = null;
            }
            final Float f = (Float) objInvoke;
            composer.endReplaceGroup();
            float fM8149constructorimpl = C1364Dp.m8149constructorimpl(BoxWithConstraints.mo1342getMaxHeightD9Ej5fM() * (f != null ? f.floatValue() : 0.45f));
            ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(424038269, true, new Function2() { // from class: com.example.xie.workbench.NoteOperationDemoKt$$ExternalSyntheticLambda17
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return NoteOperationDemoKt.OperationDemo$lambda$59$lambda$50(i, list, noteDemoStep, str, noteDemoNarration, f, mutableState, mutableIntState, function0, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54);
            ComposableLambda composableLambdaRememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(1111241839, true, new Function2() { // from class: com.example.xie.workbench.NoteOperationDemoKt$$ExternalSyntheticLambda18
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return NoteOperationDemoKt.OperationDemo$lambda$59$lambda$52(noteDemoStep, i, workbenchState, creationMode, mutableIntState2, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54);
            if (C1364Dp.m8148compareTo0680j_4(BoxWithConstraints.mo1343getMaxWidthD9Ej5fM(), C1364Dp.m8149constructorimpl(560.0f)) >= 0 && C1364Dp.m8148compareTo0680j_4(BoxWithConstraints.mo1343getMaxWidthD9Ej5fM(), BoxWithConstraints.mo1342getMaxHeightD9Ej5fM()) > 0) {
                composer.startReplaceGroup(-397144296);
                ComposerKt.sourceInformation(composer, "167@7200L188");
                float fM8163unboximpl = ((C1364Dp) ComparisonsKt.minOf(C1364Dp.m8147boximpl(C1364Dp.m8149constructorimpl(300.0f)), C1364Dp.m8147boximpl(C1364Dp.m8149constructorimpl(BoxWithConstraints.mo1343getMaxWidthD9Ej5fM() * 0.4f)))).m8163unboximpl();
                Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composer, 0);
                ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
                CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierFillMaxSize$default);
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
                ComposerKt.sourceInformationMarkerStart(composer, 1839594153, "C168@7246L52,169@7315L59:NoteOperationDemo.kt#o00eoc");
                Modifier modifierFillMaxHeight$default = SizeKt.fillMaxHeight$default(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, 1, null);
                ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
                CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, modifierFillMaxHeight$default);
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
                Updater.m4644setimpl(composerM4636constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4644setimpl(composerM4636constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4640initimpl(composerM4636constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4642reconcileimpl(composerM4636constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4644setimpl(composerM4636constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer, 1924746940, "C168@7289L7:NoteOperationDemo.kt#o00eoc");
                composableLambdaRememberComposableLambda2.invoke(composer, 6);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                Modifier modifierFillMaxHeight$default2 = SizeKt.fillMaxHeight$default(SizeKt.m1498width3ABfNKs(Modifier.INSTANCE, fM8163unboximpl), 0.0f, 1, null);
                ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
                CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer, modifierFillMaxHeight$default2);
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
                Updater.m4644setimpl(composerM4636constructorimpl3, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4644setimpl(composerM4636constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4640initimpl(composerM4636constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4642reconcileimpl(composerM4636constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4644setimpl(composerM4636constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer, -1817726235, "C169@7365L7:NoteOperationDemo.kt#o00eoc");
                composableLambdaRememberComposableLambda.invoke(composer, 6);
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
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-396871000);
                ComposerKt.sourceInformation(composer, "172@7418L199");
                Modifier modifierFillMaxSize$default2 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
                ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
                CompositionLocalMap currentCompositionLocalMap4 = composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composer, modifierFillMaxSize$default2);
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
                Composer composerM4636constructorimpl4 = Updater.m4636constructorimpl(composer);
                Updater.m4644setimpl(composerM4636constructorimpl4, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4644setimpl(composerM4636constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4640initimpl(composerM4636constructorimpl4, Integer.valueOf(iHashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4642reconcileimpl(composerM4636constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4644setimpl(composerM4636constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer, 1968871590, "C173@7467L51,174@7535L68:NoteOperationDemo.kt#o00eoc");
                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(ColumnScope.weight$default(columnScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, 1, null);
                ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy3 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
                CompositionLocalMap currentCompositionLocalMap5 = composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composer, modifierFillMaxWidth$default);
                Function0<ComposeUiNode> constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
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
                Updater.m4644setimpl(composerM4636constructorimpl5, measurePolicyMaybeCachedBoxMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4644setimpl(composerM4636constructorimpl5, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4640initimpl(composerM4636constructorimpl5, Integer.valueOf(iHashCode5), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4642reconcileimpl(composerM4636constructorimpl5, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4644setimpl(composerM4636constructorimpl5, modifierMaterializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer, -1847918911, "C173@7509L7:NoteOperationDemo.kt#o00eoc");
                composableLambdaRememberComposableLambda2.invoke(composer, 6);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                Modifier modifierM1481heightInVpY3zN4$default = SizeKt.m1481heightInVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, fM8149constructorimpl, 1, null);
                ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy4 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
                CompositionLocalMap currentCompositionLocalMap6 = composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier6 = ComposedModifierKt.materializeModifier(composer, modifierM1481heightInVpY3zN4$default);
                Function0<ComposeUiNode> constructor6 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer.startReusableNode();
                if (composer.getInserting()) {
                    composer.createNode(constructor6);
                } else {
                    composer.useNode();
                }
                Composer composerM4636constructorimpl6 = Updater.m4636constructorimpl(composer);
                Updater.m4644setimpl(composerM4636constructorimpl6, measurePolicyMaybeCachedBoxMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4644setimpl(composerM4636constructorimpl6, currentCompositionLocalMap6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4640initimpl(composerM4636constructorimpl6, Integer.valueOf(iHashCode6), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4642reconcileimpl(composerM4636constructorimpl6, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4644setimpl(composerM4636constructorimpl6, modifierMaterializeModifier6, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance4 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer, 255403626, "C174@7594L7:NoteOperationDemo.kt#o00eoc");
                composableLambdaRememberComposableLambda.invoke(composer, 6);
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
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit OperationDemo$lambda$59$lambda$50(final int i, final List list, NoteDemoStep noteDemoStep, String str, final NoteDemoNarration noteDemoNarration, Float f, final MutableState mutableState, final MutableIntState mutableIntState, final Function0 function0, Composer composer, int i2) {
        ComposerKt.sourceInformation(composer, "C153@6543L129,157@6703L26,158@6756L72,153@6411L418:NoteOperationDemo.kt#o00eoc");
        if (composer.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(424038269, i2, -1, "com.example.xie.workbench.OperationDemo.<anonymous>.<anonymous> (NoteOperationDemo.kt:153)");
            }
            int size = list.size();
            String title = noteDemoStep.getTitle();
            boolean zOperationDemo$lambda$24 = OperationDemo$lambda$24(mutableState);
            String error = noteDemoNarration.getError();
            boolean preparing = noteDemoNarration.getPreparing();
            boolean z = f != null;
            ComposerKt.sourceInformationMarkerStart(composer, -521111810, "CC(remember):NoteOperationDemo.kt#9igjgp");
            boolean zChanged = composer.changed(mutableState) | composer.changedInstance(noteDemoNarration);
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.example.xie.workbench.NoteOperationDemoKt$$ExternalSyntheticLambda12
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return NoteOperationDemoKt.OperationDemo$lambda$59$lambda$50$lambda$45$lambda$44(noteDemoNarration, mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            Function0 function1 = (Function0) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -521106793, "CC(remember):NoteOperationDemo.kt#9igjgp");
            boolean zChanged2 = composer.changed(mutableIntState) | composer.changed(i);
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.example.xie.workbench.NoteOperationDemoKt$$ExternalSyntheticLambda13
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return NoteOperationDemoKt.OperationDemo$lambda$59$lambda$50$lambda$47$lambda$46(i, mutableIntState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            Function0 function2 = (Function0) objRememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -521105051, "CC(remember):NoteOperationDemo.kt#9igjgp");
            boolean zChanged3 = composer.changed(i) | composer.changedInstance(list) | composer.changed(function0) | composer.changed(mutableIntState);
            Object objRememberedValue3 = composer.rememberedValue();
            if (zChanged3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function0() { // from class: com.example.xie.workbench.NoteOperationDemoKt$$ExternalSyntheticLambda14
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return NoteOperationDemoKt.OperationDemo$lambda$59$lambda$50$lambda$49$lambda$48(i, list, function0, mutableIntState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            NoteDemoCoach(i, size, title, str, zOperationDemo$lambda$24, error, preparing, z, function1, function2, (Function0) objRememberedValue3, composer, 0, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit OperationDemo$lambda$59$lambda$50$lambda$45$lambda$44(NoteDemoNarration noteDemoNarration, MutableState mutableState) {
        boolean z = true;
        if (noteDemoNarration.getError() == null && OperationDemo$lambda$24(mutableState)) {
            z = false;
        }
        OperationDemo$lambda$25(mutableState, z);
        noteDemoNarration.setEnabled(OperationDemo$lambda$24(mutableState));
        return Unit.INSTANCE;
    }

    static final Unit OperationDemo$lambda$59$lambda$50$lambda$47$lambda$46(int i, MutableIntState mutableIntState) {
        mutableIntState.setIntValue(i - 1);
        return Unit.INSTANCE;
    }

    static final Unit OperationDemo$lambda$59$lambda$50$lambda$49$lambda$48(int i, List list, Function0 function0, MutableIntState mutableIntState) {
        if (i == CollectionsKt.getLastIndex(list)) {
            function0.invoke();
        } else {
            mutableIntState.setIntValue(i + 1);
        }
        return Unit.INSTANCE;
    }

    static final Unit OperationDemo$lambda$59$lambda$52(final NoteDemoStep noteDemoStep, final int i, final WorkbenchState workbenchState, final CreationMode creationMode, final MutableIntState mutableIntState, Composer composer, int i2) {
        ComposerKt.sourceInformation(composer, "C161@6952L108,161@6898L162:NoteOperationDemo.kt#o00eoc");
        if (!composer.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1111241839, i2, -1, "com.example.xie.workbench.OperationDemo.<anonymous>.<anonymous> (NoteOperationDemo.kt:161)");
            }
            CompositionLocalKt.CompositionLocalProvider(NoteDemoControlsKt.getLocalNoteDemo().provides(noteDemoStep), ComposableLambdaKt.rememberComposableLambda(1979119919, true, new Function2() { // from class: com.example.xie.workbench.NoteOperationDemoKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return NoteOperationDemoKt.OperationDemo$lambda$59$lambda$52$lambda$51(i, workbenchState, creationMode, noteDemoStep, mutableIntState, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), composer, ProvidedValue.$stable | 48);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit OperationDemo$lambda$59$lambda$52$lambda$51(int i, WorkbenchState workbenchState, CreationMode creationMode, NoteDemoStep noteDemoStep, MutableIntState mutableIntState, Composer composer, int i2) {
        ComposerKt.sourceInformation(composer, "C:NoteOperationDemo.kt#o00eoc");
        if (!composer.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1979119919, i2, -1, "com.example.xie.workbench.OperationDemo.<anonymous>.<anonymous>.<anonymous> (NoteOperationDemo.kt:162)");
            }
            int iOperationDemo$lambda$27 = OperationDemo$lambda$27(mutableIntState);
            composer.startReplaceGroup(-1356429933);
            if (iOperationDemo$lambda$27 == i) {
                ComposerKt.sourceInformation(composer, "");
                composer.startMovableGroup(-736268449, Integer.valueOf(i));
                ComposerKt.sourceInformation(composer, "162@7011L33");
                NoteDemoPage(workbenchState, creationMode, noteDemoStep, composer, 0);
                composer.endMovableGroup();
            }
            composer.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final void prepareTextDemo(WorkbenchState workbenchState, final CreationMode mode, NoteDemoStep step) {
        final String strConcat;
        Intrinsics.checkNotNullParameter(workbenchState, "<this>");
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(step, "step");
        boolean z = mode == CreationMode.GRID;
        boolean zAreEqual = Intrinsics.areEqual(step.getId(), "note_indent");
        boolean zAreEqual2 = Intrinsics.areEqual(step.getId(), "note_advanced_pages_0_173");
        final PageParameters pageParameters = new PageParameters(z ? 140.0f : 150.0f, z ? 218.0f : 90.0f, z ? 15 : 6, z ? 14 : 5, 0, 0.0f, z ? 5.0f : 2.9f, 0.0f, Intrinsics.areEqual(step.getId(), "note_advanced_direction") ? 2.0f : 0.0f, null, null, zAreEqual ? 2 : 0, 0, false, Intrinsics.areEqual(step.getId(), "grid_digit_runs"), Intrinsics.areEqual(step.getId(), "note_border_0_105"), zAreEqual, zAreEqual2, 8.0f, zAreEqual2, 6, 5, 14000, null);
        String str = z ? "作文练习" : "学习笔记";
        if (z) {
            strConcat = str.concat("\n春天到了，小草探出头来。\n燕子飞过田野。\n我把看到的景色写下来。\n2026年，继续认真练字。");
        } else {
            strConcat = str.concat("\n每天进步一点点。\n认真记录，及时复习。\n把知识整理成自己的语言。\n坚持练习，让书写更从容。");
        }
        if (step.getScene() == NoteDemoScene.INPUT) {
            strConcat = SequencesKt.joinToString$default(SequencesKt.take(StringsKt.lineSequence(strConcat), 2), "\n", null, null, 0, null, null, 62, null);
        } else if (Intrinsics.areEqual(step.getId(), "grid_pages") && z) {
            ArrayList arrayList = new ArrayList(6);
            for (int i = 0; i < 6; i++) {
                arrayList.add(strConcat);
            }
            strConcat = CollectionsKt.joinToString$default(arrayList, "\n", null, null, 0, null, null, 62, null);
        } else if (Intrinsics.areEqual(step.getId(), "grid_pages")) {
            strConcat = strConcat + "\n" + strConcat;
        }
        workbenchState.updateDraft(mode, new Function1() { // from class: com.example.xie.workbench.NoteOperationDemoKt$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NoteOperationDemoKt.prepareTextDemo$lambda$62(mode, strConcat, pageParameters, (EditorDraft) obj);
            }
        });
        workbenchState.selectText(mode, (CollectionsKt.listOf((Object[]) new NoteDemoScene[]{NoteDemoScene.LAYOUT, NoteDemoScene.COLOR}).contains(step.getScene()) || Intrinsics.areEqual(step.getId(), "note_color_0_276")) ? CollectionsKt.listOf(step.getScene() == NoteDemoScene.LAYOUT ? new IntRange(5, 8) : new IntRange(0, 3)) : CollectionsKt.emptyList());
        if (step.getScene() == NoteDemoScene.TEMPLATE) {
            if (workbenchState.templateOptions(mode).isEmpty()) {
                workbenchState.saveCreationTemplate(mode, str);
            }
            workbenchState.openTemplateManager(mode);
        }
    }

    static final EditorDraft prepareTextDemo$lambda$62(CreationMode creationMode, String str, PageParameters pageParameters, EditorDraft it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new EditorDraft(creationMode, str, pageParameters, 0, null, CollectionsKt.listOf(new FontChoice("blood8-2（blood8）", 0, 0, 6, null)), false, null, null, null, null, null, null, null, 16344, null);
    }

    private static final void NoteDemoCoach(final int i, final int i2, final String str, final String str2, final boolean z, final String str3, final boolean z2, final boolean z3, final Function0<Unit> function0, final Function0<Unit> function1, final Function0<Unit> function2, Composer composer, final int i3, final int i4) {
        int i5;
        int i6;
        String str4;
        String str5;
        boolean z4;
        String str6;
        boolean z5;
        Function0<Unit> function3;
        int i7;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1918597034);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(NoteDemoCoach)N(index,stepCount,title,caption,sound,audioError,preparing,compactHeader,onSound,onPrevious,onNext)214@9739L21,215@9787L22,215@9765L44,216@9908L2440,216@9814L2534:NoteOperationDemo.kt#o00eoc");
        if ((i3 & 6) == 0) {
            i5 = (composerStartRestartGroup.changed(i) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i6 = i2;
            i5 |= composerStartRestartGroup.changed(i6) ? 32 : 16;
        } else {
            i6 = i2;
        }
        if ((i3 & KyberEngine.KyberPolyBytes) == 0) {
            str4 = str;
            i5 |= composerStartRestartGroup.changed(str4) ? 256 : 128;
        } else {
            str4 = str;
        }
        if ((i3 & 3072) == 0) {
            str5 = str2;
            i5 |= composerStartRestartGroup.changed(str5) ? 2048 : 1024;
        } else {
            str5 = str2;
        }
        if ((i3 & 24576) == 0) {
            z4 = z;
            i5 |= composerStartRestartGroup.changed(z4) ? 16384 : 8192;
        } else {
            z4 = z;
        }
        if ((196608 & i3) == 0) {
            str6 = str3;
            i5 |= composerStartRestartGroup.changed(str6) ? 131072 : 65536;
        } else {
            str6 = str3;
        }
        if ((1572864 & i3) == 0) {
            z5 = z2;
            i5 |= composerStartRestartGroup.changed(z5) ? 1048576 : 524288;
        } else {
            z5 = z2;
        }
        if ((12582912 & i3) == 0) {
            i5 |= composerStartRestartGroup.changed(z3) ? 8388608 : 4194304;
        }
        if ((100663296 & i3) == 0) {
            i5 |= composerStartRestartGroup.changedInstance(function0) ? AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL : FileWorkbenchStore.MAX_BYTES;
        }
        if ((805306368 & i3) == 0) {
            function3 = function1;
            i5 |= composerStartRestartGroup.changedInstance(function3) ? 536870912 : 268435456;
        } else {
            function3 = function1;
        }
        if ((i4 & 6) == 0) {
            i7 = i4 | (composerStartRestartGroup.changedInstance(function2) ? 4 : 2);
        } else {
            i7 = i4;
        }
        if (!composerStartRestartGroup.shouldExecute(((i5 & 306783379) == 306783378 && (i7 & 3) == 2) ? false : true, i5 & 1)) {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1918597034, i5, i7, "com.example.xie.workbench.NoteDemoCoach (NoteOperationDemo.kt:213)");
            }
            final ScrollState scrollStateRememberScrollState = ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1);
            Integer numValueOf = Integer.valueOf(i);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1230769588, "CC(remember):NoteOperationDemo.kt#9igjgp");
            boolean zChanged = composerStartRestartGroup.changed(scrollStateRememberScrollState);
            NoteOperationDemoKt$NoteDemoCoach$1$1 noteOperationDemoKt$NoteDemoCoach$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || noteOperationDemoKt$NoteDemoCoach$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                noteOperationDemoKt$NoteDemoCoach$1$1RememberedValue = new NoteOperationDemoKt$NoteDemoCoach$1$1(scrollStateRememberScrollState, null);
                composerStartRestartGroup.updateRememberedValue(noteOperationDemoKt$NoteDemoCoach$1$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            EffectsKt.LaunchedEffect(numValueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) noteOperationDemoKt$NoteDemoCoach$1$1RememberedValue, composerStartRestartGroup, i5 & 14);
            Modifier modifierTestTag = TestTagKt.testTag(ClipKt.clipToBounds(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null)), "note_demo_coach");
            long jM8567getSurface0d7_KjU = CloudColors.INSTANCE.m8567getSurface0d7_KjU();
            final int i8 = i6;
            final String str7 = str4;
            final String str8 = str5;
            final boolean z6 = z4;
            final String str9 = str6;
            final boolean z7 = z5;
            final Function0<Unit> function4 = function3;
            ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(1616686705, true, new Function2() { // from class: com.example.xie.workbench.NoteOperationDemoKt$$ExternalSyntheticLambda28
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return NoteOperationDemoKt.NoteDemoCoach$lambda$69(scrollStateRememberScrollState, z3, i, i8, str7, function0, z6, str9, str8, z7, function4, function2, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54);
            composer2 = composerStartRestartGroup;
            SurfaceKt.m3198SurfaceT9BRK9s(modifierTestTag, null, jM8567getSurface0d7_KjU, 0L, 0.0f, 0.0f, null, composableLambdaRememberComposableLambda, composer2, 12583302, Imgproc.COLOR_YUV2BGRA_YVYU);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.NoteOperationDemoKt$$ExternalSyntheticLambda29
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return NoteOperationDemoKt.NoteDemoCoach$lambda$70(i, i2, str, str2, z, str3, z2, z3, function0, function1, function2, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit NoteDemoCoach$lambda$69(ScrollState scrollState, boolean z, int i, int i2, String str, Function0 function0, final boolean z2, final String str2, String str3, boolean z3, Function0 function1, Function0 function2, Composer composer, int i3) {
        int i4;
        String str4;
        String str5;
        ComposerKt.sourceInformation(composer, "C217@9918L2424:NoteOperationDemo.kt#o00eoc");
        if (!composer.shouldExecute((i3 & 3) != 2, i3 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1616686705, i3, -1, "com.example.xie.workbench.NoteDemoCoach.<anonymous> (NoteOperationDemo.kt:217)");
            }
            Modifier modifierM1448paddingVpY3zN4 = PaddingKt.m1448paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), C1364Dp.m8149constructorimpl(18.0f), C1364Dp.m8149constructorimpl(8.0f));
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(4.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer, 6);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierM1448paddingVpY3zN4);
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
            ComposerKt.sourceInformationMarkerStart(composer, 5988979, "C219@10071L911,232@10995L934,246@11942L390:NoteOperationDemo.kt#o00eoc");
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer, 48);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, modifierFillMaxWidth$default);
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
            ComposerKt.sourceInformationMarkerStart(composer, -2097982038, "C222@10376L10,221@10255L165,227@10748L220,227@10691L277:NoteOperationDemo.kt#o00eoc");
            Modifier.Companion companion = Modifier.INSTANCE;
            int i5 = i + 1;
            LocalizedUiKt.m8673UiTextIbK3jfQ(i5 + " / " + i2, TestTagKt.testTag(z ? companion : RowScope.weight$default(rowScopeInstance, companion, 1.0f, false, 2, null), "note_demo_progress"), CloudColors.INSTANCE.m8552getBlueStrong0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getLabelLarge(), false, composer, KyberEngine.KyberPolyBytes, 0, 196600);
            Composer composer2 = composer;
            if (!z || StringsKt.isBlank(str)) {
                composer2.startReplaceGroup(-2108092565);
            } else {
                composer2.startReplaceGroup(-2097691321);
                ComposerKt.sourceInformation(composer2, "225@10633L10,224@10500L156");
                LocalizedUiKt.m8673UiTextIbK3jfQ(str, TestTagKt.testTag(PaddingKt.m1451paddingqDBjuR0$default(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), C1364Dp.m8149constructorimpl(8.0f), 0.0f, 0.0f, 0.0f, 14, null), "note_demo_step_title"), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getTitleMedium(), false, composer, 0, 0, 196604);
                composer2 = composer;
            }
            composer2.endReplaceGroup();
            IconButtonKt.IconButton(function0, TestTagKt.testTag(Modifier.INSTANCE, "note_demo_sound"), false, null, null, null, ComposableLambdaKt.rememberComposableLambda(809905401, true, new Function2() { // from class: com.example.xie.workbench.NoteOperationDemoKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return NoteOperationDemoKt.NoteDemoCoach$lambda$69$lambda$68$lambda$65$lambda$64(z2, str2, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer2, 54), composer, 1572912, 60);
            Composer composer3 = composer;
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            Modifier modifierVerticalScroll$default = ScrollKt.verticalScroll$default(columnScopeInstance.weight(Modifier.INSTANCE, 1.0f, false), scrollState, false, null, false, 14, null);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_5 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(4.0f));
            ComposerKt.sourceInformationMarkerStart(composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_5, Alignment.INSTANCE.getStart(), composer3, 6);
            ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
            CompositionLocalMap currentCompositionLocalMap3 = composer3.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer3, modifierVerticalScroll$default);
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer3.startReusableNode();
            if (composer3.getInserting()) {
                composer3.createNode(constructor3);
            } else {
                composer3.useNode();
            }
            Composer composerM4636constructorimpl3 = Updater.m4636constructorimpl(composer3);
            Updater.m4644setimpl(composerM4636constructorimpl3, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(composerM4636constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(composerM4636constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(composerM4636constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(composerM4636constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer3, 946977019, "C:NoteOperationDemo.kt#o00eoc");
            if (z || StringsKt.isBlank(str)) {
                i4 = 935897277;
                str4 = "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh";
                str5 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                composer3.startReplaceGroup(935897277);
            } else {
                composer3.startReplaceGroup(946999090);
                ComposerKt.sourceInformation(composer3, "235@11284L10,235@11208L99");
                i4 = 935897277;
                str5 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                str4 = "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh";
                LocalizedUiKt.m8673UiTextIbK3jfQ(str, TestTagKt.testTag(Modifier.INSTANCE, "note_demo_step_title"), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer3, MaterialTheme.$stable).getTitleMedium(), false, composer, 48, 0, 196604);
                composer3 = composer;
            }
            composer3.endReplaceGroup();
            if (StringsKt.isBlank(str3)) {
                composer3.startReplaceGroup(i4);
            } else {
                composer3.startReplaceGroup(947181370);
                ComposerKt.sourceInformation(composer3, "238@11465L10,238@11390L155");
                LocalizedUiKt.m8673UiTextIbK3jfQ(str3, TestTagKt.testTag(Modifier.INSTANCE, "note_demo_caption"), CloudColors.INSTANCE.m8557getInk0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer3, MaterialTheme.$stable).getBodyMedium(), false, composer, Videoio.CAP_PROP_XI_DECIMATION_VERTICAL, 12582912, 65528);
                composer3 = composer;
            }
            composer3.endReplaceGroup();
            if (z3) {
                composer3.startReplaceGroup(947404880);
                ComposerKt.sourceInformation(composer3, "242@11698L10,241@11595L141");
                LocalizedUiKt.m8673UiTextIbK3jfQ("正在准备语音…", TestTagKt.testTag(Modifier.INSTANCE, "note_demo_audio_loading"), CloudColors.INSTANCE.m8559getMuted0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer3, MaterialTheme.$stable).getBodySmall(), false, composer, 438, 0, 196600);
                composer3 = composer;
            } else {
                composer3.startReplaceGroup(i4);
            }
            composer3.endReplaceGroup();
            if (str2 != null) {
                composer3.startReplaceGroup(947585331);
                ComposerKt.sourceInformation(composer3, "244@11879L10,243@11777L138");
                LocalizedUiKt.m8673UiTextIbK3jfQ(str2, TestTagKt.testTag(Modifier.INSTANCE, "note_demo_audio_error"), CloudColors.INSTANCE.m8565getRed0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer3, MaterialTheme.$stable).getBodySmall(), false, composer, Videoio.CAP_PROP_XI_DECIMATION_VERTICAL, 0, 196600);
                composer3 = composer;
            } else {
                composer3.startReplaceGroup(i4);
            }
            composer3.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_6 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(10.0f));
            ComposerKt.sourceInformationMarkerStart(composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_6, Alignment.INSTANCE.getTop(), composer3, 6);
            ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, str4);
            int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
            CompositionLocalMap currentCompositionLocalMap4 = composer3.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composer3, modifierFillMaxWidth$default2);
            Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer3, -553112988, str5);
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
            Updater.m4644setimpl(composerM4636constructorimpl4, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(composerM4636constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(composerM4636constructorimpl4, Integer.valueOf(iHashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(composerM4636constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(composerM4636constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer3, -1082103121, "C247@12042L116,248@12175L143:NoteOperationDemo.kt#o00eoc");
            ComponentsKt.SecondaryButton("上一步", TestTagKt.testTag(RowScope.weight$default(rowScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null), "note_demo_previous"), false, i > 0, function1, composer3, 6, 4);
            ComponentsKt.PrimaryButton(i5 == i2 ? "完成" : "下一步", TestTagKt.testTag(RowScope.weight$default(rowScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null), "note_demo_next"), false, null, function2, composer, 0, 12);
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
        return Unit.INSTANCE;
    }

    static final Unit NoteDemoCoach$lambda$69$lambda$68$lambda$65$lambda$64(boolean z, String str, Composer composer, int i) {
        String str2;
        ComposerKt.sourceInformation(composer, "C228@10770L180:NoteOperationDemo.kt#o00eoc");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(809905401, i, -1, "com.example.xie.workbench.NoteDemoCoach.<anonymous>.<anonymous>.<anonymous>.<anonymous> (NoteOperationDemo.kt:228)");
            }
            Glyph glyph = (z && str == null) ? Glyph.VOLUME : Glyph.VOLUME_OFF;
            if (str != null) {
                str2 = "重试语音";
            } else {
                str2 = z ? "关闭语音" : "开启语音";
            }
            ComponentsKt.m8572Symbolcf5BqRc(glyph, null, 0L, str2, composer, 0, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    private static final void NoteDemoPage(final WorkbenchState workbenchState, final CreationMode creationMode, final NoteDemoStep noteDemoStep, Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(10841611);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(NoteDemoPage)N(state,mode,step)257@12513L5034,257@12458L5089:NoteOperationDemo.kt#o00eoc");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(workbenchState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(creationMode.ordinal()) ? 32 : 16;
        }
        if ((i & KyberEngine.KyberPolyBytes) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(noteDemoStep) ? 256 : 128;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(10841611, i2, -1, "com.example.xie.workbench.NoteDemoPage (NoteOperationDemo.kt:256)");
            }
            NoteDemoSpotlightKt.NoteDemoSpotlight(!noteDemoStep.getTargets().isEmpty(), ComposableLambdaKt.rememberComposableLambda(-300254417, true, new Function3() { // from class: com.example.xie.workbench.NoteOperationDemoKt$$ExternalSyntheticLambda30
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return NoteOperationDemoKt.NoteDemoPage$lambda$76(noteDemoStep, workbenchState, creationMode, (BoxScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 48);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.NoteOperationDemoKt$$ExternalSyntheticLambda31
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return NoteOperationDemoKt.NoteDemoPage$lambda$77(workbenchState, creationMode, noteDemoStep, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit NoteDemoPage$lambda$76(final NoteDemoStep noteDemoStep, final WorkbenchState workbenchState, final CreationMode creationMode, BoxScope NoteDemoSpotlight, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(NoteDemoSpotlight, "$this$NoteDemoSpotlight");
        ComposerKt.sourceInformation(composer, "C259@12710L204,259@12621L4920:NoteOperationDemo.kt#o00eoc");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-300254417, i, -1, "com.example.xie.workbench.NoteDemoPage.<anonymous> (NoteOperationDemo.kt:259)");
            }
            Modifier modifierM893backgroundbw27NRU$default = BackgroundKt.m893backgroundbw27NRU$default(ClipKt.clipToBounds(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null)), CloudColors.INSTANCE.m8549getBackground0d7_KjU(), null, 2, null);
            Unit unit = Unit.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -781679397, "CC(remember):NoteOperationDemo.kt#9igjgp");
            NoteOperationDemoKt$NoteDemoPage$1$1$1 noteOperationDemoKt$NoteDemoPage$1$1$1RememberedValue = composer.rememberedValue();
            if (noteOperationDemoKt$NoteDemoPage$1$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                noteOperationDemoKt$NoteDemoPage$1$1$1RememberedValue = new PointerInputEventHandler() { // from class: com.example.xie.workbench.NoteOperationDemoKt$NoteDemoPage$1$1$1

                    /* JADX INFO: renamed from: com.example.xie.workbench.NoteOperationDemoKt$NoteDemoPage$1$1$1$1 */
                    /* JADX INFO: compiled from: NoteOperationDemo.kt */
                    @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
                    @DebugMetadata(m454c = "com.example.xie.workbench.NoteOperationDemoKt$NoteDemoPage$1$1$1$1", m455f = "NoteOperationDemo.kt", m456i = {0}, m457l = {262}, m458m = "invokeSuspend", m459n = {"$this$awaitPointerEventScope"}, m460s = {"L$0"})
                    static final class C19121 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object> {
                        private /* synthetic */ Object L$0;
                        int label;

                        C19121(Continuation<? super C19121> continuation) {
                            super(2, continuation);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                            C19121 c19121 = new C19121(continuation);
                            c19121.L$0 = obj;
                            return c19121;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(AwaitPointerEventScope awaitPointerEventScope, Continuation<? super Unit> continuation) {
                            return ((C19121) create(awaitPointerEventScope, continuation)).invokeSuspend(Unit.INSTANCE);
                        }

                        /* JADX WARN: Code duplicated, block: B:11:0x002d A[RETURN] */
                        /* JADX WARN: Code duplicated, block: B:15:0x0040  */
                        /* JADX WARN: Code duplicated, block: B:18:0x004c A[SYNTHETIC] */
                        /* JADX WARN: Code duplicated, block: B:21:0x003a A[SYNTHETIC] */
                        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x002b -> B:12:0x002e). Please report as a decompilation issue!!! */
                        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:18:0x004c
                            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                            */
                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                            /*
                                r5 = this;
                                java.lang.Object r0 = r5.L$0
                                androidx.compose.ui.input.pointer.AwaitPointerEventScope r0 = (androidx.compose.p000ui.input.pointer.AwaitPointerEventScope) r0
                                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                                int r2 = r5.label
                                r3 = 1
                                if (r2 == 0) goto L1b
                                if (r2 != r3) goto L13
                                kotlin.ResultKt.throwOnFailure(r6)
                                goto L2e
                            L13:
                                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                                r5.<init>(r6)
                                throw r5
                            L1b:
                                kotlin.ResultKt.throwOnFailure(r6)
                            L1e:
                                androidx.compose.ui.input.pointer.PointerEventPass r6 = androidx.compose.p000ui.input.pointer.PointerEventPass.Initial
                                r2 = r5
                                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                                r5.L$0 = r0
                                r5.label = r3
                                java.lang.Object r6 = r0.awaitPointerEvent(r6, r2)
                                if (r6 != r1) goto L2e
                                return r1
                            L2e:
                                androidx.compose.ui.input.pointer.PointerEvent r6 = (androidx.compose.p000ui.input.pointer.PointerEvent) r6
                                java.util.List r6 = r6.getChanges()
                                java.lang.Iterable r6 = (java.lang.Iterable) r6
                                java.util.Iterator r6 = r6.iterator()
                            L3a:
                                boolean r2 = r6.hasNext()
                                if (r2 == 0) goto L1e
                                java.lang.Object r2 = r6.next()
                                androidx.compose.ui.input.pointer.PointerInputChange r2 = (androidx.compose.p000ui.input.pointer.PointerInputChange) r2
                                boolean r4 = androidx.compose.p000ui.input.pointer.PointerEventKt.changedToUpIgnoreConsumed(r2)
                                if (r4 == 0) goto L3a
                                r2.consume()
                                goto L3a
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.NoteOperationDemoKt$NoteDemoPage$1$1$1.C19121.invokeSuspend(java.lang.Object):java.lang.Object");
                        }
                    }

                    @Override // androidx.compose.p000ui.input.pointer.PointerInputEventHandler
                    public final Object invoke(PointerInputScope pointerInputScope, Continuation<? super Unit> continuation) {
                        Object objAwaitPointerEventScope = pointerInputScope.awaitPointerEventScope(new C19121(null), continuation);
                        return objAwaitPointerEventScope == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAwaitPointerEventScope : Unit.INSTANCE;
                    }
                };
                composer.updateRememberedValue(noteOperationDemoKt$NoteDemoPage$1$1$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            Modifier modifierPointerInput = SuspendingPointerInputFilterKt.pointerInput(modifierM893backgroundbw27NRU$default, unit, (PointerInputEventHandler) noteOperationDemoKt$NoteDemoPage$1$1$1RememberedValue);
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierPointerInput);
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
            ComposerKt.sourceInformationMarkerStart(composer, -695070127, "C264@13000L4239,264@12930L4309:NoteOperationDemo.kt#o00eoc");
            BoxWithConstraintsKt.BoxWithConstraints(ClipKt.clipToBounds(SizeKt.fillMaxWidth$default(ColumnScope.weight$default(columnScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, 1, null)), null, false, ComposableLambdaKt.rememberComposableLambda(1560624867, true, new Function3() { // from class: com.example.xie.workbench.NoteOperationDemoKt$$ExternalSyntheticLambda32
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return NoteOperationDemoKt.NoteDemoPage$lambda$76$lambda$75$lambda$74(noteDemoStep, workbenchState, creationMode, (BoxWithConstraintsScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer, 54), composer, 3072, 6);
            if (noteDemoStep.getTargets().contains("创作")) {
                composer.startReplaceGroup(-992117697);
                ComposerKt.sourceInformation(composer, "322@17299L38");
                WorkbenchAppKt.WorkbenchNavigation(workbenchState, Route.HOME, composer, 48, 0);
                composer.endReplaceGroup();
            } else if (noteDemoStep.getTargets().contains("机器")) {
                composer.startReplaceGroup(-992115166);
                ComposerKt.sourceInformation(composer, "323@17378L41");
                WorkbenchAppKt.WorkbenchNavigation(workbenchState, Route.MACHINE, composer, 48, 0);
                composer.endReplaceGroup();
            } else {
                if (noteDemoStep.getScene() == NoteDemoScene.SETTINGS) {
                    composer.startReplaceGroup(-992112030);
                    ComposerKt.sourceInformation(composer, "324@17476L41");
                    WorkbenchAppKt.WorkbenchNavigation(workbenchState, Route.DEVICES, composer, 48, 0);
                } else {
                    composer.startReplaceGroup(-708040311);
                }
                composer.endReplaceGroup();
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

    /* JADX WARN: Code duplicated, block: B:125:0x026d  */
    /* JADX WARN: Code duplicated, block: B:127:0x027b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:128:0x027d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:129:0x027f  */
    /* JADX WARN: Code duplicated, block: B:132:0x0289  */
    /* JADX WARN: Code duplicated, block: B:134:0x0291  */
    /* JADX WARN: Code duplicated, block: B:135:0x0297  */
    /* JADX WARN: Code duplicated, block: B:136:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:138:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:140:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:141:0x02be  */
    /* JADX WARN: Code duplicated, block: B:143:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:144:0x02d1  */
    /* JADX WARN: Code duplicated, block: B:145:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:147:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:148:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:149:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:150:0x02f5  */
    /* JADX WARN: Code duplicated, block: B:152:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:153:0x0305  */
    /* JADX WARN: Code duplicated, block: B:154:0x030b  */
    /* JADX WARN: Code duplicated, block: B:156:0x030f  */
    /* JADX WARN: Code duplicated, block: B:158:0x031d  */
    /* JADX WARN: Code duplicated, block: B:173:0x0350  */
    /* JADX WARN: Code duplicated, block: B:174:0x0358  */
    /* JADX WARN: Code duplicated, block: B:176:0x0360  */
    /* JADX WARN: Code duplicated, block: B:177:0x0364  */
    /* JADX WARN: Code duplicated, block: B:179:0x036c  */
    static final Unit NoteDemoPage$lambda$76$lambda$75$lambda$74(final NoteDemoStep noteDemoStep, final WorkbenchState workbenchState, final CreationMode creationMode, BoxWithConstraintsScope BoxWithConstraints, Composer composer, int i) {
        int i2;
        float fM8149constructorimpl;
        int i3;
        float f;
        int i4;
        float f2;
        float fMo1343getMaxWidthD9Ej5fM;
        Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
        ComposerKt.sourceInformation(composer, "C265@13045L7,317@17146L79,317@17046L179:NoteOperationDemo.kt#o00eoc");
        if ((i & 6) == 0) {
            i2 = i | (composer.changed(BoxWithConstraints) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (!composer.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1560624867, i2, -1, "com.example.xie.workbench.NoteDemoPage.<anonymous>.<anonymous>.<anonymous> (NoteOperationDemo.kt:265)");
            }
            ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composer.consume(localDensity);
            ComposerKt.sourceInformationMarkerEnd(composer);
            Density density = (Density) objConsume;
            float f3 = 600.0f;
            if (noteDemoStep.getScene() != NoteDemoScene.FONTS) {
                if (noteDemoStep.getScene() != NoteDemoScene.SOFTWARE_SETTINGS && noteDemoStep.getScene() != NoteDemoScene.COORDINATE_SETTINGS) {
                    if (noteDemoStep.getScene() != NoteDemoScene.SPEED_SETTINGS) {
                        if (noteDemoStep.getScene() != NoteDemoScene.MACHINE_PAGE) {
                            if (!CollectionsKt.listOf((Object[]) new NoteDemoScene[]{NoteDemoScene.CONNECTION, NoteDemoScene.CONNECTED}).contains(noteDemoStep.getScene()) || workbenchState.getRoute() != Route.DEVICE_DETAIL) {
                                if (noteDemoStep.getScene() != NoteDemoScene.MODE_SETTINGS) {
                                    if (noteDemoStep.getScene() != NoteDemoScene.FONT_MANAGER) {
                                        if (noteDemoStep.getScene() != NoteDemoScene.CHARACTER_SETTINGS && !Intrinsics.areEqual(noteDemoStep.getId(), "character_preview_update")) {
                                            if (noteDemoStep.getScene() != NoteDemoScene.CHARACTER_SHEET) {
                                                if (noteDemoStep.getScene() == NoteDemoScene.STROKE_DYNAMICS) {
                                                    if (noteDemoStep.getTargets().contains("笔触参数")) {
                                                        fM8149constructorimpl = C1364Dp.m8149constructorimpl(density.getFontScale() > 1.3f ? 810.0f : 760.0f);
                                                    } else {
                                                        fM8149constructorimpl = C1364Dp.m8149constructorimpl(500.0f);
                                                    }
                                                } else if (!Intrinsics.areEqual(noteDemoStep.getId(), "note_advanced_pages_0_173")) {
                                                    if (creationMode != CreationMode.GRID || noteDemoStep.getScene() != NoteDemoScene.PARAMETERS) {
                                                        if (creationMode != CreationMode.GRID || noteDemoStep.getScene() != NoteDemoScene.INPUT) {
                                                            if (creationMode != CreationMode.GRID || noteDemoStep.getScene() != NoteDemoScene.TEMPLATE || density.getFontScale() <= 1.3f) {
                                                                if (creationMode != CreationMode.GRID) {
                                                                    if (creationMode.isPageEditor()) {
                                                                        i4 = WhenMappings.$EnumSwitchMapping$1[noteDemoStep.getScene().ordinal()];
                                                                        if (i4 != 1) {
                                                                            if (i4 != 2) {
                                                                                fM8149constructorimpl = C1364Dp.m8149constructorimpl(380.0f);
                                                                            } else if (i4 != 3) {
                                                                                if (i4 == 4 && i4 != 5) {
                                                                                    fM8149constructorimpl = BoxWithConstraints.mo1342getMaxHeightD9Ej5fM();
                                                                                } else if (density.getFontScale() > 1.3f) {
                                                                                    fM8149constructorimpl = C1364Dp.m8149constructorimpl(620.0f);
                                                                                } else {
                                                                                    fM8149constructorimpl = C1364Dp.m8149constructorimpl(565.0f);
                                                                                }
                                                                            } else if (Intrinsics.areEqual(noteDemoStep.getSheet(), "tableOpen")) {
                                                                                if (density.getFontScale() > 1.3f) {
                                                                                    if (Intrinsics.areEqual(noteDemoStep.getId(), "table_pdf_selection")) {
                                                                                        fM8149constructorimpl = C1364Dp.m8149constructorimpl(530.0f);
                                                                                    } else {
                                                                                        fM8149constructorimpl = C1364Dp.m8149constructorimpl(480.0f);
                                                                                    }
                                                                                } else {
                                                                                    fM8149constructorimpl = C1364Dp.m8149constructorimpl(590.0f);
                                                                                }
                                                                            } else if (density.getFontScale() > 1.3f) {
                                                                                fM8149constructorimpl = C1364Dp.m8149constructorimpl(500.0f);
                                                                            } else {
                                                                                fM8149constructorimpl = C1364Dp.m8149constructorimpl(420.0f);
                                                                            }
                                                                        } else if (density.getFontScale() > 1.3f) {
                                                                            fM8149constructorimpl = C1364Dp.m8149constructorimpl(580.0f);
                                                                        } else {
                                                                            fM8149constructorimpl = C1364Dp.m8149constructorimpl(490.0f);
                                                                        }
                                                                    } else if (creationMode == CreationMode.FONDANT) {
                                                                        i3 = WhenMappings.$EnumSwitchMapping$1[noteDemoStep.getScene().ordinal()];
                                                                        if (i3 != 2) {
                                                                            if (density.getFontScale() > 1.3f) {
                                                                                f = 485.0f;
                                                                            } else {
                                                                                f = 415.0f;
                                                                            }
                                                                            fM8149constructorimpl = C1364Dp.m8149constructorimpl(f);
                                                                        } else if (i3 != 4 || i3 == 5) {
                                                                            fM8149constructorimpl = C1364Dp.m8149constructorimpl(570.0f);
                                                                        } else if (i3 == 6) {
                                                                            fM8149constructorimpl = density.getFontScale() > 1.3f ? C1364Dp.m8149constructorimpl(640.0f) : C1364Dp.m8149constructorimpl(550.0f);
                                                                        } else if (i3 != 7) {
                                                                            fM8149constructorimpl = BoxWithConstraints.mo1342getMaxHeightD9Ej5fM();
                                                                        } else {
                                                                            fM8149constructorimpl = density.getFontScale() > 1.3f ? C1364Dp.m8149constructorimpl(500.0f) : C1364Dp.m8149constructorimpl(420.0f);
                                                                        }
                                                                    } else {
                                                                        fM8149constructorimpl = BoxWithConstraints.mo1342getMaxHeightD9Ej5fM();
                                                                    }
                                                                } else {
                                                                    if (noteDemoStep.getScene() != NoteDemoScene.LAYOUT) {
                                                                        List<String> targets = noteDemoStep.getTargets();
                                                                        if (!(targets instanceof Collection) || !targets.isEmpty()) {
                                                                            Iterator<T> it = targets.iterator();
                                                                            while (true) {
                                                                                if (it.hasNext()) {
                                                                                    f2 = f3;
                                                                                    if (!CollectionsKt.listOf((Object[]) new String[]{"preview", "pages", "书写", "更新"}).contains((String) it.next())) {
                                                                                        f3 = f2;
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                        if (creationMode.isPageEditor()) {
                                                                            i4 = WhenMappings.$EnumSwitchMapping$1[noteDemoStep.getScene().ordinal()];
                                                                            if (i4 != 1) {
                                                                                if (i4 != 2) {
                                                                                    fM8149constructorimpl = C1364Dp.m8149constructorimpl(380.0f);
                                                                                } else if (i4 != 3) {
                                                                                    if (i4 == 4) {
                                                                                        if (density.getFontScale() > 1.3f) {
                                                                                            fM8149constructorimpl = C1364Dp.m8149constructorimpl(620.0f);
                                                                                        } else {
                                                                                            fM8149constructorimpl = C1364Dp.m8149constructorimpl(565.0f);
                                                                                        }
                                                                                    } else if (density.getFontScale() > 1.3f) {
                                                                                        fM8149constructorimpl = C1364Dp.m8149constructorimpl(620.0f);
                                                                                    } else {
                                                                                        fM8149constructorimpl = C1364Dp.m8149constructorimpl(565.0f);
                                                                                    }
                                                                                } else if (Intrinsics.areEqual(noteDemoStep.getSheet(), "tableOpen")) {
                                                                                    if (density.getFontScale() > 1.3f) {
                                                                                        if (Intrinsics.areEqual(noteDemoStep.getId(), "table_pdf_selection")) {
                                                                                            fM8149constructorimpl = C1364Dp.m8149constructorimpl(530.0f);
                                                                                        } else {
                                                                                            fM8149constructorimpl = C1364Dp.m8149constructorimpl(480.0f);
                                                                                        }
                                                                                    } else {
                                                                                        fM8149constructorimpl = C1364Dp.m8149constructorimpl(590.0f);
                                                                                    }
                                                                                } else if (density.getFontScale() > 1.3f) {
                                                                                    fM8149constructorimpl = C1364Dp.m8149constructorimpl(500.0f);
                                                                                } else {
                                                                                    fM8149constructorimpl = C1364Dp.m8149constructorimpl(420.0f);
                                                                                }
                                                                            } else if (density.getFontScale() > 1.3f) {
                                                                                fM8149constructorimpl = C1364Dp.m8149constructorimpl(580.0f);
                                                                            } else {
                                                                                fM8149constructorimpl = C1364Dp.m8149constructorimpl(490.0f);
                                                                            }
                                                                        } else if (creationMode == CreationMode.FONDANT) {
                                                                            i3 = WhenMappings.$EnumSwitchMapping$1[noteDemoStep.getScene().ordinal()];
                                                                            if (i3 != 2) {
                                                                                if (density.getFontScale() > 1.3f) {
                                                                                    f = 485.0f;
                                                                                } else {
                                                                                    f = 415.0f;
                                                                                }
                                                                                fM8149constructorimpl = C1364Dp.m8149constructorimpl(f);
                                                                            } else if (i3 != 4) {
                                                                                fM8149constructorimpl = C1364Dp.m8149constructorimpl(570.0f);
                                                                            } else {
                                                                                fM8149constructorimpl = C1364Dp.m8149constructorimpl(570.0f);
                                                                            }
                                                                        } else {
                                                                            fM8149constructorimpl = BoxWithConstraints.mo1342getMaxHeightD9Ej5fM();
                                                                        }
                                                                    } else {
                                                                        f2 = 600.0f;
                                                                    }
                                                                    fM8149constructorimpl = C1364Dp.m8149constructorimpl(f2);
                                                                }
                                                            } else {
                                                                fM8149constructorimpl = C1364Dp.m8149constructorimpl(420.0f);
                                                            }
                                                        } else {
                                                            fM8149constructorimpl = C1364Dp.m8149constructorimpl(490.0f);
                                                        }
                                                    } else {
                                                        fM8149constructorimpl = C1364Dp.m8149constructorimpl(density.getFontScale() > 1.3f ? 650.0f : 360.0f);
                                                    }
                                                } else {
                                                    fM8149constructorimpl = density.getFontScale() > 1.3f ? C1364Dp.m8149constructorimpl(620.0f) : C1364Dp.m8149constructorimpl(470.0f);
                                                }
                                            } else {
                                                fM8149constructorimpl = density.getFontScale() > 1.3f ? C1364Dp.m8149constructorimpl(640.0f) : C1364Dp.m8149constructorimpl(540.0f);
                                            }
                                        } else {
                                            fM8149constructorimpl = C1364Dp.m8149constructorimpl(510.0f);
                                        }
                                    } else {
                                        fM8149constructorimpl = density.getFontScale() > 1.3f ? C1364Dp.m8149constructorimpl(670.0f) : C1364Dp.m8149constructorimpl(560.0f);
                                    }
                                } else {
                                    fM8149constructorimpl = density.getFontScale() > 1.3f ? C1364Dp.m8149constructorimpl(680.0f) : C1364Dp.m8149constructorimpl(640.0f);
                                }
                            } else {
                                fM8149constructorimpl = C1364Dp.m8149constructorimpl(420.0f);
                            }
                        } else {
                            fM8149constructorimpl = density.getFontScale() > 1.3f ? C1364Dp.m8149constructorimpl(610.0f) : C1364Dp.m8149constructorimpl(550.0f);
                        }
                    } else {
                        fM8149constructorimpl = C1364Dp.m8149constructorimpl(420.0f);
                    }
                } else {
                    fM8149constructorimpl = density.getFontScale() > 1.3f ? C1364Dp.m8149constructorimpl(560.0f) : C1364Dp.m8149constructorimpl(530.0f);
                }
            } else {
                fM8149constructorimpl = density.getFontScale() > 1.3f ? C1364Dp.m8149constructorimpl(600.0f) : C1364Dp.m8149constructorimpl(500.0f);
            }
            if (!Intrinsics.areEqual(noteDemoStep.getId(), "note_direction") || density.getFontScale() <= 1.3f) {
                fMo1343getMaxWidthD9Ej5fM = BoxWithConstraints.mo1343getMaxWidthD9Ej5fM();
            } else {
                fMo1343getMaxWidthD9Ej5fM = C1364Dp.m8149constructorimpl(420.0f);
            }
            float fMo1343getMaxWidthD9Ej5fM2 = 1.0f;
            float fMo1342getMaxHeightD9Ej5fM = (C1364Dp.m8148compareTo0680j_4(BoxWithConstraints.mo1342getMaxHeightD9Ej5fM(), C1364Dp.m8149constructorimpl(0.0f)) <= 0 || C1364Dp.m8148compareTo0680j_4(BoxWithConstraints.mo1342getMaxHeightD9Ej5fM(), fM8149constructorimpl) >= 0) ? 1.0f : BoxWithConstraints.mo1342getMaxHeightD9Ej5fM() / fM8149constructorimpl;
            if (C1364Dp.m8148compareTo0680j_4(BoxWithConstraints.mo1343getMaxWidthD9Ej5fM(), C1364Dp.m8149constructorimpl(0.0f)) > 0 && C1364Dp.m8148compareTo0680j_4(BoxWithConstraints.mo1343getMaxWidthD9Ej5fM(), fMo1343getMaxWidthD9Ej5fM) < 0) {
                fMo1343getMaxWidthD9Ej5fM2 = BoxWithConstraints.mo1343getMaxWidthD9Ej5fM() / fMo1343getMaxWidthD9Ej5fM;
            }
            CompositionLocalKt.CompositionLocalProvider(CompositionLocalsKt.getLocalDensity().provides(DensityKt.Density(density.getDensity() * Math.min(fMo1342getMaxHeightD9Ej5fM, fMo1343getMaxWidthD9Ej5fM2), density.getFontScale())), ComposableLambdaKt.rememberComposableLambda(-2143542749, true, new Function2() { // from class: com.example.xie.workbench.NoteOperationDemoKt$$ExternalSyntheticLambda15
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return NoteOperationDemoKt.NoteDemoPage$lambda$76$lambda$75$lambda$74$lambda$73(workbenchState, creationMode, noteDemoStep, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), composer, ProvidedValue.$stable | 48);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit NoteDemoPage$lambda$76$lambda$75$lambda$74$lambda$73(WorkbenchState workbenchState, CreationMode creationMode, NoteDemoStep noteDemoStep, Composer composer, int i) throws JSONException {
        ComposerKt.sourceInformation(composer, "C318@17168L39:NoteOperationDemo.kt#o00eoc");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2143542749, i, -1, "com.example.xie.workbench.NoteDemoPage.<anonymous>.<anonymous>.<anonymous>.<anonymous> (NoteOperationDemo.kt:318)");
            }
            NoteDemoSceneContent(workbenchState, creationMode, noteDemoStep, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:122:0x063b  */
    private static final void NoteDemoSceneContent(WorkbenchState workbenchState, CreationMode creationMode, final NoteDemoStep noteDemoStep, Composer composer, final int i) throws JSONException {
        Function2<? super Composer, ? super Integer, Unit> function2;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        int i2;
        final WorkbenchState workbenchState2 = workbenchState;
        final CreationMode creationMode2 = creationMode;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1820530615);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(NoteDemoSceneContent)N(state,mode,step):NoteOperationDemo.kt#o00eoc");
        int i3 = (i & 6) == 0 ? (composerStartRestartGroup.changedInstance(workbenchState2) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(creationMode2.ordinal()) ? 32 : 16;
        }
        if ((i & KyberEngine.KyberPolyBytes) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(noteDemoStep) ? 256 : 128;
        }
        if (!composerStartRestartGroup.shouldExecute((i3 & 147) != 146, i3 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1820530615, i3, -1, "com.example.xie.workbench.NoteDemoSceneContent (NoteOperationDemo.kt:331)");
            }
            switch (WhenMappings.$EnumSwitchMapping$1[noteDemoStep.getScene().ordinal()]) {
                case 1:
                    composerStartRestartGroup.startReplaceGroup(-1478226236);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "333@17716L27");
                    EditorSheetsKt.TextInputSheet(workbenchState2, creationMode2, composerStartRestartGroup, i3 & 126);
                    composerStartRestartGroup.endReplaceGroup();
                    Unit unit = Unit.INSTANCE;
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    break;
                case 2:
                    composerStartRestartGroup.startReplaceGroup(1420054339);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "342@18155L25");
                    int i4 = i3 & 14;
                    int i5 = i3 & 126;
                    creationMode2 = creationMode;
                    EditorScreensKt.EditorScreen(workbenchState2, creationMode2, null, composerStartRestartGroup, i5, 4);
                    if (creationMode2 == CreationMode.FONDANT) {
                        composerStartRestartGroup.startReplaceGroup(-1478209845);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "343@18227L66");
                        FondantOperationDemoKt.FondantDemoMotionCheck(workbenchState2, Intrinsics.areEqual(noteDemoStep.getId(), "fondant_boundary_check"), composerStartRestartGroup, i4);
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        composerStartRestartGroup.startReplaceGroup(-1478207189);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "344@18311L34");
                        TextWritingSheetsKt.TextWritingCheckSheet(workbenchState2, creationMode2, composerStartRestartGroup, i5);
                        composerStartRestartGroup.endReplaceGroup();
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    Unit unit2 = Unit.INSTANCE;
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    break;
                case 3:
                case 6:
                case 25:
                    composerStartRestartGroup.startReplaceGroup(-1478136001);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "385@20536L22");
                    EditorSheetsKt.WorkbenchSheets(workbenchState2, null, composerStartRestartGroup, i3 & 14, 2);
                    composerStartRestartGroup.endReplaceGroup();
                    Unit unit3 = Unit.INSTANCE;
                    creationMode2 = creationMode;
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    break;
                case 4:
                    composerStartRestartGroup.startReplaceGroup(-1478158974);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "375@19818L25");
                    EditorScreensKt.EditorScreen(workbenchState2, creationMode2, null, composerStartRestartGroup, i3 & 126, 4);
                    composerStartRestartGroup.endReplaceGroup();
                    Unit unit4 = Unit.INSTANCE;
                    creationMode2 = creationMode;
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    break;
                case 5:
                    composerStartRestartGroup.startReplaceGroup(1420512953);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "351@18621L25,352@18659L34");
                    int i6 = i3 & 126;
                    EditorScreensKt.EditorScreen(workbenchState2, creationMode2, null, composerStartRestartGroup, i6, 4);
                    TemplateManagerDialogKt.TemplateManagerDialog(workbenchState2, creationMode2, composerStartRestartGroup, i6);
                    composerStartRestartGroup.endReplaceGroup();
                    Unit unit5 = Unit.INSTANCE;
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    break;
                case 7:
                    composerStartRestartGroup.startReplaceGroup(-1478224188);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "334@17780L27");
                    EditorSheetsKt.ParameterSheet(workbenchState2, creationMode2, composerStartRestartGroup, i3 & 126);
                    composerStartRestartGroup.endReplaceGroup();
                    Unit unit6 = Unit.INSTANCE;
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    break;
                case 8:
                case 9:
                case 17:
                    composerStartRestartGroup.startReplaceGroup(1421142315);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "373@19701L22,373@19695L80");
                    if (creationMode2 == CreationMode.GRID && noteDemoStep.getScene() != NoteDemoScene.CABLE) {
                        composerStartRestartGroup.startReplaceGroup(1421210329);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "365@19327L73");
                        GridDemoPaper(noteDemoStep.getTitle(), noteDemoStep.getScene() == NoteDemoScene.ALIGN, composerStartRestartGroup, 0);
                        composerStartRestartGroup.endReplaceGroup();
                        composerStartRestartGroup.endReplaceGroup();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup == null) {
                            return;
                        } else {
                            function2 = new Function2() { // from class: com.example.xie.workbench.NoteOperationDemoKt$$ExternalSyntheticLambda36
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return NoteOperationDemoKt.NoteDemoSceneContent$lambda$85(workbenchState2, creationMode2, noteDemoStep, i, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            };
                        }
                    } else {
                        composerStartRestartGroup.startReplaceGroup(1402050841);
                        composerStartRestartGroup.endReplaceGroup();
                        int i7 = WhenMappings.$EnumSwitchMapping$1[noteDemoStep.getScene().ordinal()];
                        if (i7 == 8) {
                            i2 = C1825R.drawable.note_demo_measure;
                        } else if (i7 == 9) {
                            i2 = C1825R.drawable.note_demo_cable;
                        } else {
                            i2 = C1825R.drawable.note_demo_align;
                        }
                        ImageKt.Image(PainterResources_androidKt.painterResource(i2, composerStartRestartGroup, 0), noteDemoStep.getTitle(), PaddingKt.m1447padding3ABfNKs(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), C1364Dp.m8149constructorimpl(12.0f)), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composerStartRestartGroup, Painter.$stable | KyberEngine.KyberPolyBytes, 120);
                        composerStartRestartGroup.endReplaceGroup();
                        Unit unit7 = Unit.INSTANCE;
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        break;
                    }
                    scopeUpdateScopeEndRestartGroup.updateScope(function2);
                case 10:
                    composerStartRestartGroup.startReplaceGroup(-1478222296);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "335@17839L31");
                    creationMode2 = creationMode;
                    FontSelectionSheetKt.FontSelectionSheet(workbenchState2, creationMode2, null, composerStartRestartGroup, i3 & 126, 4);
                    composerStartRestartGroup.endReplaceGroup();
                    Unit unit8 = Unit.INSTANCE;
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    break;
                case 11:
                    composerStartRestartGroup.startReplaceGroup(-1478220227);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "336@17904L20");
                    MachineScreenKt.MachineScreen(workbenchState2, composerStartRestartGroup, i3 & 14);
                    composerStartRestartGroup.endReplaceGroup();
                    Unit unit9 = Unit.INSTANCE;
                    creationMode2 = creationMode;
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    break;
                case 12:
                    composerStartRestartGroup.startReplaceGroup(-1478218213);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "337@17993L35,337@17963L146");
                    Modifier modifierNoteDemoTarget = NoteDemoControlsKt.noteDemoTarget(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), MachineOperationDemoKt.MachineDemoOverview, composerStartRestartGroup, 54);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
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
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 852670583, "C338@18044L22,339@18079L20:NoteOperationDemo.kt#o00eoc");
                    int i8 = i3 & 14;
                    WorkbenchAppKt.WorkbenchTopBar(workbenchState2, composerStartRestartGroup, i8);
                    MachineScreenKt.MachineScreen(workbenchState2, composerStartRestartGroup, i8);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endReplaceGroup();
                    Unit unit10 = Unit.INSTANCE;
                    creationMode2 = creationMode;
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    break;
                case 13:
                case 14:
                    composerStartRestartGroup.startReplaceGroup(-1478203676);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "346@18417L155");
                    Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxSize$default);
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
                    Updater.m4644setimpl(composerM4636constructorimpl2, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4644setimpl(composerM4636constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m4640initimpl(composerM4636constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m4642reconcileimpl(composerM4636constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m4644setimpl(composerM4636constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1270560680, "C348@18537L25:NoteOperationDemo.kt#o00eoc");
                    if (workbenchState2.getRoute() == Route.DEVICE_DETAIL) {
                        composerStartRestartGroup.startReplaceGroup(-1344486291);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "347@18502L22");
                        WorkbenchAppKt.WorkbenchTopBar(workbenchState2, composerStartRestartGroup, i3 & 14);
                    } else {
                        composerStartRestartGroup.startReplaceGroup(1252242283);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    NoteDemoControlsKt.NoteDemoConnection(workbenchState2, composerStartRestartGroup, i3 & 14);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endReplaceGroup();
                    Unit unit11 = Unit.INSTANCE;
                    creationMode2 = creationMode;
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    break;
                case 15:
                    composerStartRestartGroup.startReplaceGroup(-1478193598);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "354@18736L25");
                    workbenchState2 = workbenchState;
                    EditorScreensKt.EditorScreen(workbenchState2, creationMode, null, composerStartRestartGroup, i3 & 126, 4);
                    composerStartRestartGroup.endReplaceGroup();
                    Unit unit12 = Unit.INSTANCE;
                    creationMode2 = creationMode;
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    break;
                case 16:
                    composerStartRestartGroup.startReplaceGroup(-1478191441);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "355@18830L320,355@18793L358");
                    EditorScreensKt.EditorScreen(workbenchState2, creationMode2, ComposableLambdaKt.rememberComposableLambda(-170702136, true, new Function2() { // from class: com.example.xie.workbench.NoteOperationDemoKt$$ExternalSyntheticLambda35
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return NoteOperationDemoKt.NoteDemoSceneContent$lambda$84(workbenchState2, creationMode2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, (i3 & 112) | (i3 & 14) | KyberEngine.KyberPolyBytes, 0);
                    composerStartRestartGroup.endReplaceGroup();
                    Unit unit13 = Unit.INSTANCE;
                    workbenchState2 = workbenchState;
                    creationMode2 = creationMode;
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                    composerStartRestartGroup.startReplaceGroup(-1478150072);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "378@20086L351");
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    Modifier.Companion companion = Modifier.INSTANCE;
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
                    Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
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
                    Updater.m4644setimpl(composerM4636constructorimpl3, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4644setimpl(composerM4636constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m4640initimpl(composerM4636constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m4642reconcileimpl(composerM4636constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m4644setimpl(composerM4636constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1795799794, "C379@20134L36,379@20104L234:NoteOperationDemo.kt#o00eoc");
                    Modifier modifierNoteDemoTarget2 = NoteDemoControlsKt.noteDemoTarget(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), SettingsDemoOverview, composerStartRestartGroup, 54);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    MeasurePolicy measurePolicyColumnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierNoteDemoTarget2);
                    Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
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
                    Updater.m4644setimpl(composerM4636constructorimpl4, measurePolicyColumnMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4644setimpl(composerM4636constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m4640initimpl(composerM4636constructorimpl4, Integer.valueOf(iHashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m4642reconcileimpl(composerM4636constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m4644setimpl(composerM4636constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1992643623, "C380@20190L22:NoteOperationDemo.kt#o00eoc");
                    int i9 = i3 & 14;
                    WorkbenchAppKt.WorkbenchTopBar(workbenchState2, composerStartRestartGroup, i9);
                    if (noteDemoStep.getScene() == NoteDemoScene.SETTINGS) {
                        composerStartRestartGroup.startReplaceGroup(628460312);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "381@20271L20");
                        MainScreensKt.DevicesScreen(workbenchState2, composerStartRestartGroup, i9);
                    } else {
                        composerStartRestartGroup.startReplaceGroup(628461151);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "381@20297L27");
                        DeviceSettingsScreensKt.DeviceSettingsScreen(workbenchState2, composerStartRestartGroup, i9);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    if (noteDemoStep.getScene() == NoteDemoScene.STROKE_DYNAMICS) {
                        composerStartRestartGroup.startReplaceGroup(-496251127);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "383@20400L27");
                        SpeedSettingsScreenKt.StrokeDynamicsDialog(workbenchState2, composerStartRestartGroup, i9);
                    } else {
                        composerStartRestartGroup.startReplaceGroup(1775845620);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endReplaceGroup();
                    Unit unit14 = Unit.INSTANCE;
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    break;
                case 26:
                    composerStartRestartGroup.startReplaceGroup(-1478134039);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "386@20597L32");
                    FontManagerOperationDemoKt.FontManagerDemoPage(workbenchState2, noteDemoStep, composerStartRestartGroup, (i3 & 14) | ((i3 >> 3) & 112));
                    composerStartRestartGroup.endReplaceGroup();
                    Unit unit15 = Unit.INSTANCE;
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    break;
                default:
                    composerStartRestartGroup.startReplaceGroup(-1478224925);
                    composerStartRestartGroup.endReplaceGroup();
                    throw new NoWhenBranchMatchedException();
            }
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            function2 = new Function2() { // from class: com.example.xie.workbench.NoteOperationDemoKt$$ExternalSyntheticLambda37
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return NoteOperationDemoKt.NoteDemoSceneContent$lambda$88(workbenchState2, creationMode2, noteDemoStep, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            };
            scopeUpdateScopeEndRestartGroup.updateScope(function2);
        }
    }

    static final Unit NoteDemoSceneContent$lambda$84(final WorkbenchState workbenchState, final CreationMode creationMode, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C356@18898L22,357@18981L159,356@18844L296:NoteOperationDemo.kt#o00eoc");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-170702136, i, -1, "com.example.xie.workbench.NoteDemoSceneContent.<anonymous> (NoteOperationDemo.kt:356)");
            }
            SurfaceKt.m3198SurfaceT9BRK9s(NoteDemoControlsKt.noteDemoTarget(SizeKt.m1481heightInVpY3zN4$default(SizeKt.m1498width3ABfNKs(Modifier.INSTANCE, C1364Dp.m8149constructorimpl(180.0f)), 0.0f, C1364Dp.m8149constructorimpl(320.0f), 1, null), "menu", composer, 54), null, CloudColors.INSTANCE.m8567getSurface0d7_KjU(), 0L, 0.0f, C1364Dp.m8149constructorimpl(4.0f), null, ComposableLambdaKt.rememberComposableLambda(-1772246771, true, new Function2() { // from class: com.example.xie.workbench.NoteOperationDemoKt$$ExternalSyntheticLambda16
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return NoteOperationDemoKt.NoteDemoSceneContent$lambda$84$lambda$83(workbenchState, creationMode, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), composer, 12779904, 90);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit NoteDemoSceneContent$lambda$84$lambda$83(WorkbenchState workbenchState, CreationMode creationMode, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C358@19030L21,358@18999L127:NoteOperationDemo.kt#o00eoc");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1772246771, i, -1, "com.example.xie.workbench.NoteDemoSceneContent.<anonymous>.<anonymous> (NoteOperationDemo.kt:358)");
            }
            Modifier modifierVerticalScroll$default = ScrollKt.verticalScroll$default(Modifier.INSTANCE, ScrollKt.rememberScrollState(0, composer, 0, 1), false, null, false, 14, null);
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierVerticalScroll$default);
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
            ComposerKt.sourceInformationMarkerStart(composer, 998334272, "C359@19106L2,359@19076L32:NoteOperationDemo.kt#o00eoc");
            ComposerKt.sourceInformationMarkerStart(composer, -244889403, "CC(remember):NoteOperationDemo.kt#9igjgp");
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.example.xie.workbench.NoteOperationDemoKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            NoteEditorKt.NoteColorOptions(columnScopeInstance, workbenchState, creationMode, (Function0) objRememberedValue, composer, 3078, 0);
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

    private static final void GridDemoPaper(final String str, final boolean z, Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-115496270);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(GridDemoPaper)N(title,markOrigin)392@20731L43,394@20946L730,394@20851L825:NoteOperationDemo.kt#o00eoc");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? 32 : 16;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-115496270, i2, -1, "com.example.xie.workbench.GridDemoPaper (NoteOperationDemo.kt:391)");
            }
            final Painter painterPainterResource = PainterResources_androidKt.painterResource(C1825R.drawable.grid_demo_paper, composerStartRestartGroup, 0);
            final float fIntBitsToFloat = Float.intBitsToFloat((int) (painterPainterResource.getIntrinsicSize() >> 32)) / Float.intBitsToFloat((int) (painterPainterResource.getIntrinsicSize() & BodyPartID.bodyIdMax));
            BoxWithConstraintsKt.BoxWithConstraints(PaddingKt.m1447padding3ABfNKs(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), C1364Dp.m8149constructorimpl(12.0f)), Alignment.INSTANCE.getCenter(), false, ComposableLambdaKt.rememberComposableLambda(-2022416632, true, new Function3() { // from class: com.example.xie.workbench.NoteOperationDemoKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return NoteOperationDemoKt.GridDemoPaper$lambda$92(fIntBitsToFloat, painterPainterResource, str, z, (BoxWithConstraintsScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 3126, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.NoteOperationDemoKt$$ExternalSyntheticLambda22
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return NoteOperationDemoKt.GridDemoPaper$lambda$93(str, z, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit GridDemoPaper$lambda$92(float f, Painter painter, String str, final boolean z, BoxWithConstraintsScope BoxWithConstraints, Composer composer, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
        ComposerKt.sourceInformation(composer, "C395@20956L714:NoteOperationDemo.kt#o00eoc");
        if ((i & 6) == 0) {
            i2 = i | (composer.changed(BoxWithConstraints) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (!composer.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2022416632, i2, -1, "com.example.xie.workbench.GridDemoPaper.<anonymous> (NoteOperationDemo.kt:395)");
            }
            Modifier modifierAspectRatio$default = AspectRatioKt.aspectRatio$default(SizeKt.m1498width3ABfNKs(Modifier.INSTANCE, ((C1364Dp) ComparisonsKt.minOf(C1364Dp.m8147boximpl(BoxWithConstraints.mo1343getMaxWidthD9Ej5fM()), C1364Dp.m8147boximpl(C1364Dp.m8149constructorimpl(BoxWithConstraints.mo1342getMaxHeightD9Ej5fM() * f)))).m8163unboximpl()), f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierAspectRatio$default);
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
            Updater.m4644setimpl(composerM4636constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(composerM4636constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(composerM4636constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(composerM4636constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(composerM4636constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -181273168, "C396@21047L43,397@21134L526,397@21103L557:NoteOperationDemo.kt#o00eoc");
            ImageKt.Image(painter, str, SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composer, Painter.$stable | KyberEngine.KyberPolyBytes, 120);
            Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composer, 686891836, "CC(remember):NoteOperationDemo.kt#9igjgp");
            boolean zChanged = composer.changed(z);
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.example.xie.workbench.NoteOperationDemoKt$$ExternalSyntheticLambda34
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return NoteOperationDemoKt.GridDemoPaper$lambda$92$lambda$91$lambda$90$lambda$89(z, (DrawScope) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            CanvasKt.Canvas(modifierFillMaxSize$default, (Function1) objRememberedValue, composer, 6);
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

    static final Unit GridDemoPaper$lambda$92$lambda$91$lambda$90$lambda$89(boolean z, DrawScope Canvas) {
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        float fIntBitsToFloat = Float.intBitsToFloat((int) (Canvas.mo5940getSizeNHjbRc() >> 32)) * 0.059f;
        long jM5113constructorimpl = Offset.m5113constructorimpl((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (Canvas.mo5940getSizeNHjbRc() & BodyPartID.bodyIdMax)) * 0.104f)) & BodyPartID.bodyIdMax) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32));
        if (z) {
            DrawScope.m5921drawCircleVaOC9Bg$default(Canvas, CloudColors.INSTANCE.m8565getRed0d7_KjU(), Canvas.mo1034toPx0680j_4(C1364Dp.m8149constructorimpl(8.0f)), jM5113constructorimpl, 0.0f, new Stroke(Canvas.mo1034toPx0680j_4(C1364Dp.m8149constructorimpl(2.0f)), 0.0f, 0, 0, null, 30, null), null, 0, 104, null);
        } else {
            DrawScope.m5934drawRectnJ9OG0$default(Canvas, CloudColors.INSTANCE.m8565getRed0d7_KjU(), jM5113constructorimpl, Size.m5181constructorimpl((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (Canvas.mo5940getSizeNHjbRc() >> 32)) * 0.728f)) << 32) | (BodyPartID.bodyIdMax & ((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (Canvas.mo5940getSizeNHjbRc() & BodyPartID.bodyIdMax)) * 0.805f)))), 0.0f, new Stroke(Canvas.mo1034toPx0680j_4(C1364Dp.m8149constructorimpl(2.0f)), 0.0f, 0, 0, null, 30, null), null, 0, 104, null);
        }
        return Unit.INSTANCE;
    }

    static final DisposableEffectResult OperationDemo$lambda$41$lambda$40(final ViewModelStore viewModelStore, DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        return new DisposableEffectResult() { // from class: com.example.xie.workbench.NoteOperationDemoKt$OperationDemo$lambda$41$lambda$40$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
                viewModelStore.clear();
            }
        };
    }
}
