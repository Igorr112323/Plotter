package com.example.xie.workbench;

import android.content.Context;
import android.content.res.AssetManager;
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
import androidx.compose.p000ui.platform.CompositionLocalsKt;
import androidx.compose.p000ui.platform.TestTagKt;
import androidx.compose.p000ui.res.PainterResources_androidKt;
import androidx.compose.p000ui.unit.C0747Dp;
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
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelStore;
import com.example.xie.C1129R;
import com.example.xie.p003ui.theme.CloudColors;
import com.example.xie.workbench.localization.LocalizedUiKt;
import com.example.xie.workbench.storage.FileWorkbenchStore;
import com.example.xie.workbench.writing.BundledFonts;
import com.example.xie.workbench.writing.NoteEditorKt;
import com.example.xie.workbench.writing.WritingEngine;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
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
import kotlin.ranges.IntRange;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import org.bouncycastle.asn1.cmc.BodyPartID;
import org.bouncycastle.i18n.MessageBundle;
import org.bouncycastle.pqc.crypto.crystals.kyber.KyberEngine;
import org.opencv.imgproc.Imgproc;
import org.opencv.videoio.Videoio;

/* compiled from: NoteOperationDemo.kt */
@Metadata(m443d1 = {"\u0000V\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0011\u001a\u001b\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005H\u0001¢\u0006\u0002\u0010\u0006\u001a\u001b\u0010\u0007\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005H\u0001¢\u0006\u0002\u0010\u0006\u001a\u001b\u0010\b\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005H\u0001¢\u0006\u0002\u0010\u0006\u001a#\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000b2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005H\u0001¢\u0006\u0002\u0010\f\u001a\u0089\u0001\u0010\r\u001a\u00020\u00032\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u00012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\u0014\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u00132\u0019\b\u0002\u0010\u0015\u001a\u0013\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00030\u0013¢\u0006\u0002\b\u00172\u001d\u0010\u0018\u001a\u0019\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00030\u0019¢\u0006\u0002\b\u0017H\u0001¢\u0006\u0002\u0010\u001a\u001a\u001c\u0010\u001b\u001a\u00020\u0003*\u00020\u00162\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u0010H\u0000\u001ay\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u00012\u0006\u0010\"\u001a\u00020\u00012\u0006\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u00012\u0006\u0010&\u001a\u00020$2\u0006\u0010'\u001a\u00020$2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005H\u0003¢\u0006\u0002\u0010+\u001a%\u0010,\u001a\u00020\u00032\u0006\u0010-\u001a\u00020\u00162\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u0010H\u0003¢\u0006\u0002\u0010.\u001a%\u0010/\u001a\u00020\u00032\u0006\u0010-\u001a\u00020\u00162\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u0010H\u0003¢\u0006\u0002\u0010.\u001a\u001d\u00100\u001a\u00020\u00032\u0006\u0010!\u001a\u00020\u00012\u0006\u00101\u001a\u00020$H\u0003¢\u0006\u0002\u00102\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000¨\u00063²\u0006\n\u00104\u001a\u00020\u001fX\u008a\u008e\u0002²\u0006\n\u0010#\u001a\u00020$X\u008a\u008e\u0002²\u0006\n\u00105\u001a\u00020\u001fX\u008a\u008e\u0002"}, m444d2 = {"SettingsDemoOverview", "", "NoteOperationDemo", "", "onFinish", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "LessonOperationDemo", "TableOperationDemo", "TextOperationDemo", "mode", "Lcom/example/xie/workbench/CreationMode;", "(Lcom/example/xie/workbench/CreationMode;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "OperationDemo", "steps", "", "Lcom/example/xie/workbench/NoteDemoStep;", "testTag", "compactCoachFraction", "Lkotlin/Function1;", "", "initializeExample", "Lcom/example/xie/workbench/WorkbenchState;", "Lkotlin/ExtensionFunctionType;", "prepare", "Lkotlin/Function2;", "(Ljava/util/List;Lcom/example/xie/workbench/CreationMode;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "prepareTextDemo", "step", "NoteDemoCoach", "index", "", "stepCount", MessageBundle.TITLE_ENTRY, "caption", "sound", "", "audioError", "preparing", "compactHeader", "onSound", "onPrevious", "onNext", "(IILjava/lang/String;Ljava/lang/String;ZLjava/lang/String;ZZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "NoteDemoPage", "state", "(Lcom/example/xie/workbench/WorkbenchState;Lcom/example/xie/workbench/CreationMode;Lcom/example/xie/workbench/NoteDemoStep;Landroidx/compose/runtime/Composer;I)V", "NoteDemoSceneContent", "GridDemoPaper", "markOrigin", "(Ljava/lang/String;ZLandroidx/compose/runtime/Composer;I)V", "app", "savedIndex", "preparedIndex"}, m445k = 2, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class NoteOperationDemoKt {
    public static final String SettingsDemoOverview = "settings_demo_overview";

    /* compiled from: NoteOperationDemo.kt */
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

    static final Unit NoteDemoCoach$lambda$70(int i, int i2, String str, String str2, boolean z, String str3, boolean z2, boolean z3, Function0 function0, Function0 function02, Function0 function03, int i3, int i4, Composer composer, int i5) {
        NoteDemoCoach(i, i2, str, str2, z, str3, z2, z3, function0, function02, function03, composer, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), RecomposeScopeImplKt.updateChangedFlags(i4));
        return Unit.INSTANCE;
    }

    static final Unit NoteDemoPage$lambda$77(WorkbenchState workbenchState, CreationMode creationMode, NoteDemoStep noteDemoStep, int i, Composer composer, int i2) {
        NoteDemoPage(workbenchState, creationMode, noteDemoStep, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit NoteDemoSceneContent$lambda$85(WorkbenchState workbenchState, CreationMode creationMode, NoteDemoStep noteDemoStep, int i, Composer composer, int i2) {
        NoteDemoSceneContent(workbenchState, creationMode, noteDemoStep, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit NoteDemoSceneContent$lambda$88(WorkbenchState workbenchState, CreationMode creationMode, NoteDemoStep noteDemoStep, int i, Composer composer, int i2) {
        NoteDemoSceneContent(workbenchState, creationMode, noteDemoStep, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit NoteOperationDemo$lambda$0(Function0 function0, int i, Composer composer, int i2) {
        NoteOperationDemo(function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit OperationDemo$lambda$60(List list, CreationMode creationMode, String str, Function0 function0, Function1 function1, Function1 function12, Function2 function2, int i, int i2, Composer composer, int i3) {
        OperationDemo(list, creationMode, str, function0, function1, function12, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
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
        Composer startRestartGroup = composer.startRestartGroup(-1193840776);
        ComposerKt.sourceInformation(startRestartGroup, "C(NoteOperationDemo)N(onFinish)59@2473L46:NoteOperationDemo.kt#o00eoc");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(onFinish) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1193840776, i2, -1, "com.example.xie.workbench.NoteOperationDemo (NoteOperationDemo.kt:59)");
            }
            TextOperationDemo(CreationMode.NOTE, onFinish, startRestartGroup, ((i2 << 3) & 112) | 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.NoteOperationDemoKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return NoteOperationDemoKt.NoteOperationDemo$lambda$0(Function0.this, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void LessonOperationDemo(Function0<Unit> onFinish, Composer composer, final int i) {
        int i2;
        final Function0<Unit> function0;
        Intrinsics.checkNotNullParameter(onFinish, "onFinish");
        Composer startRestartGroup = composer.startRestartGroup(1277258302);
        ComposerKt.sourceInformation(startRestartGroup, "C(LessonOperationDemo)N(onFinish)64@2709L8,65@2733L25,62@2590L171:NoteOperationDemo.kt#o00eoc");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(onFinish) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            function0 = onFinish;
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1277258302, i2, -1, "com.example.xie.workbench.LessonOperationDemo (NoteOperationDemo.kt:62)");
            }
            List<NoteDemoStep> lessonDemoSteps = LessonDemoStepsKt.getLessonDemoSteps();
            CreationMode creationMode = CreationMode.LESSON;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -915412410, "CC(remember):NoteOperationDemo.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.example.xie.workbench.NoteOperationDemoKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return NoteOperationDemoKt.LessonOperationDemo$lambda$2$lambda$1((NoteDemoStep) obj);
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            Function1 function1 = (Function1) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -915411625, "CC(remember):NoteOperationDemo.kt#9igjgp");
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function2() { // from class: com.example.xie.workbench.NoteOperationDemoKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return NoteOperationDemoKt.LessonOperationDemo$lambda$4$lambda$3((WorkbenchState) obj, (NoteDemoStep) obj2);
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            function0 = onFinish;
            OperationDemo(lessonDemoSteps, creationMode, "lesson_operation_demo", function0, function1, null, (Function2) rememberedValue2, startRestartGroup, ((i2 << 9) & 7168) | 1597872, 32);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.NoteOperationDemoKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return NoteOperationDemoKt.LessonOperationDemo$lambda$5(Function0.this, i, (Composer) obj, ((Integer) obj2).intValue());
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
        Composer startRestartGroup = composer.startRestartGroup(-1843719752);
        ComposerKt.sourceInformation(startRestartGroup, "C(TableOperationDemo)N(onFinish)71@2947L8,72@2971L24,69@2831L167:NoteOperationDemo.kt#o00eoc");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(onFinish) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            function0 = onFinish;
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1843719752, i2, -1, "com.example.xie.workbench.TableOperationDemo (NoteOperationDemo.kt:69)");
            }
            List<NoteDemoStep> tableDemoSteps = TableDemoStepsKt.getTableDemoSteps();
            CreationMode creationMode = CreationMode.TABLE;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2006817472, "CC(remember):NoteOperationDemo.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.example.xie.workbench.NoteOperationDemoKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return NoteOperationDemoKt.TableOperationDemo$lambda$7$lambda$6((NoteDemoStep) obj);
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            Function1 function1 = (Function1) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2006818256, "CC(remember):NoteOperationDemo.kt#9igjgp");
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function2() { // from class: com.example.xie.workbench.NoteOperationDemoKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return NoteOperationDemoKt.TableOperationDemo$lambda$9$lambda$8((WorkbenchState) obj, (NoteDemoStep) obj2);
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            function0 = onFinish;
            OperationDemo(tableDemoSteps, creationMode, "table_operation_demo", function0, function1, null, (Function2) rememberedValue2, startRestartGroup, ((i2 << 9) & 7168) | 1597872, 32);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.NoteOperationDemoKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return NoteOperationDemoKt.TableOperationDemo$lambda$10(Function0.this, i, (Composer) obj, ((Integer) obj2).intValue());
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
        Composer startRestartGroup = composer.startRestartGroup(1465021579);
        ComposerKt.sourceInformation(startRestartGroup, "C(TextOperationDemo)N(mode,onFinish)81@3328L321,89@3669L39,79@3191L524:NoteOperationDemo.kt#o00eoc");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(mode.ordinal()) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changedInstance(onFinish) ? 32 : 16;
        }
        if (!startRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            creationMode = mode;
            function0 = onFinish;
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1465021579, i2, -1, "com.example.xie.workbench.TextOperationDemo (NoteOperationDemo.kt:76)");
            }
            final boolean z = mode == CreationMode.GRID;
            List<NoteDemoStep> gridDemoSteps = z ? GridDemoStepsKt.getGridDemoSteps() : NoteDemoStepsKt.getNoteDemoSteps();
            String str = z ? "grid_operation_demo" : "note_operation_demo";
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -863524852, "CC(remember):NoteOperationDemo.kt#9igjgp");
            boolean changed = startRestartGroup.changed(z);
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.example.xie.workbench.NoteOperationDemoKt$$ExternalSyntheticLambda38
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return NoteOperationDemoKt.TextOperationDemo$lambda$12$lambda$11(z, (NoteDemoStep) obj);
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            Function1 function1 = (Function1) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -863514222, "CC(remember):NoteOperationDemo.kt#9igjgp");
            boolean z2 = (i2 & 14) == 4;
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (z2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function2() { // from class: com.example.xie.workbench.NoteOperationDemoKt$$ExternalSyntheticLambda39
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return NoteOperationDemoKt.TextOperationDemo$lambda$14$lambda$13(CreationMode.this, (WorkbenchState) obj, (NoteDemoStep) obj2);
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            function0 = onFinish;
            List<NoteDemoStep> list = gridDemoSteps;
            creationMode = mode;
            OperationDemo(list, creationMode, str, function0, function1, null, (Function2) rememberedValue2, startRestartGroup, ((i2 << 6) & 7168) | ((i2 << 3) & 112), 32);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.NoteOperationDemoKt$$ExternalSyntheticLambda40
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return NoteOperationDemoKt.TextOperationDemo$lambda$15(CreationMode.this, function0, i, (Composer) obj, ((Integer) obj2).intValue());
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

    /* JADX WARN: Code restructure failed: missing block: B:82:0x0270, code lost:
    
        if (r7 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) goto L100;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0459  */
    /* JADX WARN: Removed duplicated region for block: B:115:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:127:0x044e  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00d4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void OperationDemo(final java.util.List<com.example.xie.workbench.NoteDemoStep> r36, final com.example.xie.workbench.CreationMode r37, final java.lang.String r38, final kotlin.jvm.functions.Function0<kotlin.Unit> r39, final kotlin.jvm.functions.Function1<? super com.example.xie.workbench.NoteDemoStep, java.lang.Float> r40, kotlin.jvm.functions.Function1<? super com.example.xie.workbench.WorkbenchState, kotlin.Unit> r41, final kotlin.jvm.functions.Function2<? super com.example.xie.workbench.WorkbenchState, ? super com.example.xie.workbench.NoteDemoStep, kotlin.Unit> r42, androidx.compose.runtime.Composer r43, final int r44, final int r45) {
        /*
            Method dump skipped, instructions count: 1138
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.NoteOperationDemoKt.OperationDemo(java.util.List, com.example.xie.workbench.CreationMode, java.lang.String, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function2, androidx.compose.runtime.Composer, int, int):void");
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
                NoteOperationDemoKt.OperationDemo$lambda$33$lambda$32$lambda$30(NoteDemoNarration.this, lifecycleOwner, event);
            }
        };
        if (lifecycle != null) {
            lifecycle.addObserver(lifecycleEventObserver);
        }
        noteDemoNarration.setForeground(lifecycle == null || lifecycle.getState().isAtLeast(Lifecycle.State.RESUMED));
        return new DisposableEffectResult() { // from class: com.example.xie.workbench.NoteOperationDemoKt$OperationDemo$lambda$33$lambda$32$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
                Lifecycle lifecycle2 = Lifecycle.this;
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
            Object invoke = function1.invoke(noteDemoStep);
            if (C0747Dp.m8148compareTo0680j_4(BoxWithConstraints.mo1343getMaxWidthD9Ej5fM(), C0747Dp.m8149constructorimpl(360.0f)) < 0) {
                composer.startReplaceGroup(1317222400);
                ComposerKt.sourceInformation(composer, "150@6264L7");
                ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
                ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object consume = composer.consume(localDensity);
                ComposerKt.sourceInformationMarkerEnd(composer);
                z = ((Density) consume).getFontScale() > 1.3f;
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-2115777323);
                composer.endReplaceGroup();
                z = false;
            }
            if (!z) {
                invoke = null;
            }
            final Float f = (Float) invoke;
            composer.endReplaceGroup();
            float m8149constructorimpl = C0747Dp.m8149constructorimpl(BoxWithConstraints.mo1342getMaxHeightD9Ej5fM() * (f != null ? f.floatValue() : 0.45f));
            ComposableLambda rememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(424038269, true, new Function2() { // from class: com.example.xie.workbench.NoteOperationDemoKt$$ExternalSyntheticLambda17
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return NoteOperationDemoKt.OperationDemo$lambda$59$lambda$50(i, list, noteDemoStep, str, noteDemoNarration, f, mutableState, mutableIntState, function0, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54);
            ComposableLambda rememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(1111241839, true, new Function2() { // from class: com.example.xie.workbench.NoteOperationDemoKt$$ExternalSyntheticLambda18
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return NoteOperationDemoKt.OperationDemo$lambda$59$lambda$52(NoteDemoStep.this, i, workbenchState, creationMode, mutableIntState2, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54);
            if (C0747Dp.m8148compareTo0680j_4(BoxWithConstraints.mo1343getMaxWidthD9Ej5fM(), C0747Dp.m8149constructorimpl(560.0f)) >= 0 && C0747Dp.m8148compareTo0680j_4(BoxWithConstraints.mo1343getMaxWidthD9Ej5fM(), BoxWithConstraints.mo1342getMaxHeightD9Ej5fM()) > 0) {
                composer.startReplaceGroup(-397144296);
                ComposerKt.sourceInformation(composer, "167@7200L188");
                float m8163unboximpl = ((C0747Dp) ComparisonsKt.minOf(C0747Dp.m8147boximpl(C0747Dp.m8149constructorimpl(300.0f)), C0747Dp.m8147boximpl(C0747Dp.m8149constructorimpl(BoxWithConstraints.mo1343getMaxWidthD9Ej5fM() * 0.4f)))).m8163unboximpl();
                Modifier fillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composer, 0);
                ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
                CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
                Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, fillMaxSize$default);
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
                ComposerKt.sourceInformationMarkerStart(composer, 1839594153, "C168@7246L52,169@7315L59:NoteOperationDemo.kt#o00eoc");
                Modifier fillMaxHeight$default = SizeKt.fillMaxHeight$default(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, 1, null);
                ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
                CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
                Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer, fillMaxHeight$default);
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
                Updater.m4644setimpl(m4636constructorimpl2, maybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4644setimpl(m4636constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4640initimpl(m4636constructorimpl2, Integer.valueOf(hashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4642reconcileimpl(m4636constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4644setimpl(m4636constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer, 1924746940, "C168@7289L7:NoteOperationDemo.kt#o00eoc");
                rememberComposableLambda2.invoke(composer, 6);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                Modifier fillMaxHeight$default2 = SizeKt.fillMaxHeight$default(SizeKt.m1498width3ABfNKs(Modifier.INSTANCE, m8163unboximpl), 0.0f, 1, null);
                ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy maybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int hashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
                CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
                Modifier materializeModifier3 = ComposedModifierKt.materializeModifier(composer, fillMaxHeight$default2);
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
                Updater.m4644setimpl(m4636constructorimpl3, maybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4644setimpl(m4636constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4640initimpl(m4636constructorimpl3, Integer.valueOf(hashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4642reconcileimpl(m4636constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4644setimpl(m4636constructorimpl3, materializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer, -1817726235, "C169@7365L7:NoteOperationDemo.kt#o00eoc");
                rememberComposableLambda.invoke(composer, 6);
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
                Modifier fillMaxSize$default2 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
                ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int hashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
                CompositionLocalMap currentCompositionLocalMap4 = composer.getCurrentCompositionLocalMap();
                Modifier materializeModifier4 = ComposedModifierKt.materializeModifier(composer, fillMaxSize$default2);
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
                Composer m4636constructorimpl4 = Updater.m4636constructorimpl(composer);
                Updater.m4644setimpl(m4636constructorimpl4, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4644setimpl(m4636constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4640initimpl(m4636constructorimpl4, Integer.valueOf(hashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4642reconcileimpl(m4636constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4644setimpl(m4636constructorimpl4, materializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer, 1968871590, "C173@7467L51,174@7535L68:NoteOperationDemo.kt#o00eoc");
                Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(ColumnScope.weight$default(columnScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, 1, null);
                ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy maybeCachedBoxMeasurePolicy3 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int hashCode5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
                CompositionLocalMap currentCompositionLocalMap5 = composer.getCurrentCompositionLocalMap();
                Modifier materializeModifier5 = ComposedModifierKt.materializeModifier(composer, fillMaxWidth$default);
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
                Composer m4636constructorimpl5 = Updater.m4636constructorimpl(composer);
                Updater.m4644setimpl(m4636constructorimpl5, maybeCachedBoxMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4644setimpl(m4636constructorimpl5, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4640initimpl(m4636constructorimpl5, Integer.valueOf(hashCode5), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4642reconcileimpl(m4636constructorimpl5, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4644setimpl(m4636constructorimpl5, materializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer, -1847918911, "C173@7509L7:NoteOperationDemo.kt#o00eoc");
                rememberComposableLambda2.invoke(composer, 6);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                Modifier m1481heightInVpY3zN4$default = SizeKt.m1481heightInVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, m8149constructorimpl, 1, null);
                ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy maybeCachedBoxMeasurePolicy4 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int hashCode6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
                CompositionLocalMap currentCompositionLocalMap6 = composer.getCurrentCompositionLocalMap();
                Modifier materializeModifier6 = ComposedModifierKt.materializeModifier(composer, m1481heightInVpY3zN4$default);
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
                Composer m4636constructorimpl6 = Updater.m4636constructorimpl(composer);
                Updater.m4644setimpl(m4636constructorimpl6, maybeCachedBoxMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4644setimpl(m4636constructorimpl6, currentCompositionLocalMap6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4640initimpl(m4636constructorimpl6, Integer.valueOf(hashCode6), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4642reconcileimpl(m4636constructorimpl6, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4644setimpl(m4636constructorimpl6, materializeModifier6, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance4 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer, 255403626, "C174@7594L7:NoteOperationDemo.kt#o00eoc");
                rememberComposableLambda.invoke(composer, 6);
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
            boolean OperationDemo$lambda$24 = OperationDemo$lambda$24(mutableState);
            String error = noteDemoNarration.getError();
            boolean preparing = noteDemoNarration.getPreparing();
            boolean z = f != null;
            ComposerKt.sourceInformationMarkerStart(composer, -521111810, "CC(remember):NoteOperationDemo.kt#9igjgp");
            boolean changed = composer.changed(mutableState) | composer.changedInstance(noteDemoNarration);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.example.xie.workbench.NoteOperationDemoKt$$ExternalSyntheticLambda12
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return NoteOperationDemoKt.OperationDemo$lambda$59$lambda$50$lambda$45$lambda$44(NoteDemoNarration.this, mutableState);
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            Function0 function02 = (Function0) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -521106793, "CC(remember):NoteOperationDemo.kt#9igjgp");
            boolean changed2 = composer.changed(mutableIntState) | composer.changed(i);
            Object rememberedValue2 = composer.rememberedValue();
            if (changed2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.example.xie.workbench.NoteOperationDemoKt$$ExternalSyntheticLambda13
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return NoteOperationDemoKt.OperationDemo$lambda$59$lambda$50$lambda$47$lambda$46(i, mutableIntState);
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            Function0 function03 = (Function0) rememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -521105051, "CC(remember):NoteOperationDemo.kt#9igjgp");
            boolean changed3 = composer.changed(i) | composer.changedInstance(list) | composer.changed(function0) | composer.changed(mutableIntState);
            Object rememberedValue3 = composer.rememberedValue();
            if (changed3 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function0() { // from class: com.example.xie.workbench.NoteOperationDemoKt$$ExternalSyntheticLambda14
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return NoteOperationDemoKt.OperationDemo$lambda$59$lambda$50$lambda$49$lambda$48(i, list, function0, mutableIntState);
                    }
                };
                composer.updateRememberedValue(rememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            NoteDemoCoach(i, size, title, str, OperationDemo$lambda$24, error, preparing, z, function02, function03, (Function0) rememberedValue3, composer, 0, 0);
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
            int OperationDemo$lambda$27 = OperationDemo$lambda$27(mutableIntState);
            composer.startReplaceGroup(-1356429933);
            if (OperationDemo$lambda$27 == i) {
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
        final String concat;
        Intrinsics.checkNotNullParameter(workbenchState, "<this>");
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(step, "step");
        boolean z = mode == CreationMode.GRID;
        boolean areEqual = Intrinsics.areEqual(step.getId(), "note_indent");
        boolean areEqual2 = Intrinsics.areEqual(step.getId(), "note_advanced_pages_0_173");
        final PageParameters pageParameters = new PageParameters(z ? 140.0f : 150.0f, z ? 218.0f : 90.0f, z ? 15 : 6, z ? 14 : 5, 0, 0.0f, z ? 5.0f : 2.9f, 0.0f, Intrinsics.areEqual(step.getId(), "note_advanced_direction") ? 2.0f : 0.0f, null, null, areEqual ? 2 : 0, 0, false, Intrinsics.areEqual(step.getId(), "grid_digit_runs"), Intrinsics.areEqual(step.getId(), "note_border_0_105"), areEqual, areEqual2, 8.0f, areEqual2, 6, 5, 14000, null);
        String str = z ? "作文练习" : "学习笔记";
        if (z) {
            concat = str.concat("\n春天到了，小草探出头来。\n燕子飞过田野。\n我把看到的景色写下来。\n2026年，继续认真练字。");
        } else {
            concat = str.concat("\n每天进步一点点。\n认真记录，及时复习。\n把知识整理成自己的语言。\n坚持练习，让书写更从容。");
        }
        if (step.getScene() == NoteDemoScene.INPUT) {
            concat = SequencesKt.joinToString$default(SequencesKt.take(StringsKt.lineSequence(concat), 2), "\n", null, null, 0, null, null, 62, null);
        } else if (Intrinsics.areEqual(step.getId(), "grid_pages") && z) {
            ArrayList arrayList = new ArrayList(6);
            for (int i = 0; i < 6; i++) {
                arrayList.add(concat);
            }
            concat = CollectionsKt.joinToString$default(arrayList, "\n", null, null, 0, null, null, 62, null);
        } else if (Intrinsics.areEqual(step.getId(), "grid_pages")) {
            concat = concat + "\n" + concat;
        }
        workbenchState.updateDraft(mode, new Function1() { // from class: com.example.xie.workbench.NoteOperationDemoKt$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NoteOperationDemoKt.prepareTextDemo$lambda$62(CreationMode.this, concat, pageParameters, (EditorDraft) obj);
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

    private static final void NoteDemoCoach(final int i, final int i2, final String str, final String str2, final boolean z, final String str3, final boolean z2, final boolean z3, final Function0<Unit> function0, final Function0<Unit> function02, final Function0<Unit> function03, Composer composer, final int i3, final int i4) {
        int i5;
        int i6;
        String str4;
        String str5;
        boolean z4;
        String str6;
        boolean z5;
        Function0<Unit> function04;
        int i7;
        Composer composer2;
        Composer startRestartGroup = composer.startRestartGroup(-1918597034);
        ComposerKt.sourceInformation(startRestartGroup, "C(NoteDemoCoach)N(index,stepCount,title,caption,sound,audioError,preparing,compactHeader,onSound,onPrevious,onNext)214@9739L21,215@9787L22,215@9765L44,216@9908L2440,216@9814L2534:NoteOperationDemo.kt#o00eoc");
        if ((i3 & 6) == 0) {
            i5 = (startRestartGroup.changed(i) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i6 = i2;
            i5 |= startRestartGroup.changed(i6) ? 32 : 16;
        } else {
            i6 = i2;
        }
        if ((i3 & KyberEngine.KyberPolyBytes) == 0) {
            str4 = str;
            i5 |= startRestartGroup.changed(str4) ? 256 : 128;
        } else {
            str4 = str;
        }
        if ((i3 & 3072) == 0) {
            str5 = str2;
            i5 |= startRestartGroup.changed(str5) ? 2048 : 1024;
        } else {
            str5 = str2;
        }
        if ((i3 & 24576) == 0) {
            z4 = z;
            i5 |= startRestartGroup.changed(z4) ? 16384 : 8192;
        } else {
            z4 = z;
        }
        if ((196608 & i3) == 0) {
            str6 = str3;
            i5 |= startRestartGroup.changed(str6) ? 131072 : 65536;
        } else {
            str6 = str3;
        }
        if ((1572864 & i3) == 0) {
            z5 = z2;
            i5 |= startRestartGroup.changed(z5) ? 1048576 : 524288;
        } else {
            z5 = z2;
        }
        if ((12582912 & i3) == 0) {
            i5 |= startRestartGroup.changed(z3) ? 8388608 : 4194304;
        }
        if ((100663296 & i3) == 0) {
            i5 |= startRestartGroup.changedInstance(function0) ? AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL : FileWorkbenchStore.MAX_BYTES;
        }
        if ((805306368 & i3) == 0) {
            function04 = function02;
            i5 |= startRestartGroup.changedInstance(function04) ? 536870912 : 268435456;
        } else {
            function04 = function02;
        }
        if ((i4 & 6) == 0) {
            i7 = i4 | (startRestartGroup.changedInstance(function03) ? 4 : 2);
        } else {
            i7 = i4;
        }
        if (!startRestartGroup.shouldExecute(((i5 & 306783379) == 306783378 && (i7 & 3) == 2) ? false : true, i5 & 1)) {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1918597034, i5, i7, "com.example.xie.workbench.NoteDemoCoach (NoteOperationDemo.kt:213)");
            }
            final ScrollState rememberScrollState = ScrollKt.rememberScrollState(0, startRestartGroup, 0, 1);
            Integer valueOf = Integer.valueOf(i);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1230769588, "CC(remember):NoteOperationDemo.kt#9igjgp");
            boolean changed = startRestartGroup.changed(rememberScrollState);
            NoteOperationDemoKt$NoteDemoCoach$1$1 rememberedValue = startRestartGroup.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new NoteOperationDemoKt$NoteDemoCoach$1$1(rememberScrollState, null);
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            EffectsKt.LaunchedEffect(valueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue, startRestartGroup, i5 & 14);
            Modifier testTag = TestTagKt.testTag(ClipKt.clipToBounds(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null)), "note_demo_coach");
            long m8567getSurface0d7_KjU = CloudColors.INSTANCE.m8567getSurface0d7_KjU();
            final int i8 = i6;
            final String str7 = str4;
            final String str8 = str5;
            final boolean z6 = z4;
            final String str9 = str6;
            final boolean z7 = z5;
            final Function0<Unit> function05 = function04;
            ComposableLambda rememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(1616686705, true, new Function2() { // from class: com.example.xie.workbench.NoteOperationDemoKt$$ExternalSyntheticLambda28
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return NoteOperationDemoKt.NoteDemoCoach$lambda$69(ScrollState.this, z3, i, i8, str7, function0, z6, str9, str8, z7, function05, function03, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, startRestartGroup, 54);
            composer2 = startRestartGroup;
            SurfaceKt.m3198SurfaceT9BRK9s(testTag, null, m8567getSurface0d7_KjU, 0L, 0.0f, 0.0f, null, rememberComposableLambda, composer2, 12583302, Imgproc.COLOR_YUV2BGRA_YVYU);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.NoteOperationDemoKt$$ExternalSyntheticLambda29
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return NoteOperationDemoKt.NoteDemoCoach$lambda$70(i, i2, str, str2, z, str3, z2, z3, function0, function02, function03, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit NoteDemoCoach$lambda$69(ScrollState scrollState, boolean z, int i, int i2, String str, Function0 function0, final boolean z2, final String str2, String str3, boolean z3, Function0 function02, Function0 function03, Composer composer, int i3) {
        String str4;
        int i4;
        String str5;
        String str6;
        ComposerKt.sourceInformation(composer, "C217@9918L2424:NoteOperationDemo.kt#o00eoc");
        if (!composer.shouldExecute((i3 & 3) != 2, i3 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1616686705, i3, -1, "com.example.xie.workbench.NoteDemoCoach.<anonymous> (NoteOperationDemo.kt:217)");
            }
            Modifier m1448paddingVpY3zN4 = PaddingKt.m1448paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), C0747Dp.m8149constructorimpl(18.0f), C0747Dp.m8149constructorimpl(8.0f));
            Arrangement.HorizontalOrVertical m1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C0747Dp.m8149constructorimpl(4.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(m1317spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer, 6);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, m1448paddingVpY3zN4);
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
            ComposerKt.sourceInformationMarkerStart(composer, 5988979, "C219@10071L911,232@10995L934,246@11942L390:NoteOperationDemo.kt#o00eoc");
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer, 48);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer, fillMaxWidth$default);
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
            ComposerKt.sourceInformationMarkerStart(composer, -2097982038, "C222@10376L10,221@10255L165,227@10748L220,227@10691L277:NoteOperationDemo.kt#o00eoc");
            Modifier.Companion companion = Modifier.INSTANCE;
            int i5 = i + 1;
            LocalizedUiKt.m8673UiTextIbK3jfQ(i5 + " / " + i2, TestTagKt.testTag(z ? companion : RowScope.weight$default(rowScopeInstance, companion, 1.0f, false, 2, null), "note_demo_progress"), CloudColors.INSTANCE.m8552getBlueStrong0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getLabelLarge(), false, composer, KyberEngine.KyberPolyBytes, 0, 196600);
            Composer composer2 = composer;
            if (!z || StringsKt.isBlank(str)) {
                str4 = "note_demo_step_title";
                composer2.startReplaceGroup(-2108092565);
            } else {
                composer2.startReplaceGroup(-2097691321);
                ComposerKt.sourceInformation(composer2, "225@10633L10,224@10500L156");
                str4 = "note_demo_step_title";
                LocalizedUiKt.m8673UiTextIbK3jfQ(str, TestTagKt.testTag(PaddingKt.m1451paddingqDBjuR0$default(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), C0747Dp.m8149constructorimpl(8.0f), 0.0f, 0.0f, 0.0f, 14, null), "note_demo_step_title"), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getTitleMedium(), false, composer, 0, 0, 196604);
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
            Modifier verticalScroll$default = ScrollKt.verticalScroll$default(columnScopeInstance.weight(Modifier.INSTANCE, 1.0f, false), scrollState, false, null, false, 14, null);
            Arrangement.HorizontalOrVertical m1317spacedBy0680j_42 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C0747Dp.m8149constructorimpl(4.0f));
            ComposerKt.sourceInformationMarkerStart(composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(m1317spacedBy0680j_42, Alignment.INSTANCE.getStart(), composer3, 6);
            ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
            CompositionLocalMap currentCompositionLocalMap3 = composer3.getCurrentCompositionLocalMap();
            Modifier materializeModifier3 = ComposedModifierKt.materializeModifier(composer3, verticalScroll$default);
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
            Composer m4636constructorimpl3 = Updater.m4636constructorimpl(composer3);
            Updater.m4644setimpl(m4636constructorimpl3, columnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(m4636constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(m4636constructorimpl3, Integer.valueOf(hashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(m4636constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(m4636constructorimpl3, materializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer3, 946977019, "C:NoteOperationDemo.kt#o00eoc");
            if (z || StringsKt.isBlank(str)) {
                i4 = 935897277;
                str5 = "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh";
                str6 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                composer3.startReplaceGroup(935897277);
            } else {
                composer3.startReplaceGroup(946999090);
                ComposerKt.sourceInformation(composer3, "235@11284L10,235@11208L99");
                i4 = 935897277;
                str6 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                str5 = "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh";
                LocalizedUiKt.m8673UiTextIbK3jfQ(str, TestTagKt.testTag(Modifier.INSTANCE, str4), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer3, MaterialTheme.$stable).getTitleMedium(), false, composer, 48, 0, 196604);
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
            Modifier fillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Arrangement.HorizontalOrVertical m1317spacedBy0680j_43 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C0747Dp.m8149constructorimpl(10.0f));
            ComposerKt.sourceInformationMarkerStart(composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(m1317spacedBy0680j_43, Alignment.INSTANCE.getTop(), composer3, 6);
            ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, str5);
            int hashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
            CompositionLocalMap currentCompositionLocalMap4 = composer3.getCurrentCompositionLocalMap();
            Modifier materializeModifier4 = ComposedModifierKt.materializeModifier(composer3, fillMaxWidth$default2);
            Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer3, -553112988, str6);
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
            Updater.m4644setimpl(m4636constructorimpl4, rowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(m4636constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(m4636constructorimpl4, Integer.valueOf(hashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(m4636constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(m4636constructorimpl4, materializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer3, -1082103121, "C247@12042L116,248@12175L143:NoteOperationDemo.kt#o00eoc");
            ComponentsKt.SecondaryButton("上一步", TestTagKt.testTag(RowScope.weight$default(rowScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null), "note_demo_previous"), false, i > 0, function02, composer3, 6, 4);
            ComponentsKt.PrimaryButton(i5 == i2 ? "完成" : "下一步", TestTagKt.testTag(RowScope.weight$default(rowScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null), "note_demo_next"), false, null, function03, composer, 0, 12);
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
        Composer startRestartGroup = composer.startRestartGroup(10841611);
        ComposerKt.sourceInformation(startRestartGroup, "C(NoteDemoPage)N(state,mode,step)257@12513L5034,257@12458L5089:NoteOperationDemo.kt#o00eoc");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(workbenchState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changed(creationMode.ordinal()) ? 32 : 16;
        }
        if ((i & KyberEngine.KyberPolyBytes) == 0) {
            i2 |= startRestartGroup.changedInstance(noteDemoStep) ? 256 : 128;
        }
        if (!startRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(10841611, i2, -1, "com.example.xie.workbench.NoteDemoPage (NoteOperationDemo.kt:256)");
            }
            NoteDemoSpotlightKt.NoteDemoSpotlight(!noteDemoStep.getTargets().isEmpty(), ComposableLambdaKt.rememberComposableLambda(-300254417, true, new Function3() { // from class: com.example.xie.workbench.NoteOperationDemoKt$$ExternalSyntheticLambda30
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return NoteOperationDemoKt.NoteDemoPage$lambda$76(NoteDemoStep.this, workbenchState, creationMode, (BoxScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, startRestartGroup, 54), startRestartGroup, 48);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.NoteOperationDemoKt$$ExternalSyntheticLambda31
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return NoteOperationDemoKt.NoteDemoPage$lambda$77(WorkbenchState.this, creationMode, noteDemoStep, i, (Composer) obj, ((Integer) obj2).intValue());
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
            Modifier m893backgroundbw27NRU$default = BackgroundKt.m893backgroundbw27NRU$default(ClipKt.clipToBounds(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null)), CloudColors.INSTANCE.m8549getBackground0d7_KjU(), null, 2, null);
            Unit unit = Unit.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -781679397, "CC(remember):NoteOperationDemo.kt#9igjgp");
            NoteOperationDemoKt$NoteDemoPage$1$1$1 rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new PointerInputEventHandler() { // from class: com.example.xie.workbench.NoteOperationDemoKt$NoteDemoPage$1$1$1

                    /* compiled from: NoteOperationDemo.kt */
                    @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
                    @DebugMetadata(m454c = "com.example.xie.workbench.NoteOperationDemoKt$NoteDemoPage$1$1$1$1", m455f = "NoteOperationDemo.kt", m456i = {0}, m457l = {262}, m458m = "invokeSuspend", m459n = {"$this$awaitPointerEventScope"}, m460s = {"L$0"})
                    /* renamed from: com.example.xie.workbench.NoteOperationDemoKt$NoteDemoPage$1$1$1$1 */
                    static final class C12141 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object> {
                        private /* synthetic */ Object L$0;
                        int label;

                        C12141(Continuation<? super C12141> continuation) {
                            super(2, continuation);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                            C12141 c12141 = new C12141(continuation);
                            c12141.L$0 = obj;
                            return c12141;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(AwaitPointerEventScope awaitPointerEventScope, Continuation<? super Unit> continuation) {
                            return ((C12141) create(awaitPointerEventScope, continuation)).invokeSuspend(Unit.INSTANCE);
                        }

                        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
                            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                            */
                        /* JADX WARN: Removed duplicated region for block: B:18:0x002d A[RETURN] */
                        /* JADX WARN: Removed duplicated region for block: B:8:0x0040  */
                        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:9:0x002b -> B:5:0x002e). Please report as a decompilation issue!!! */
                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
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
                            throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.NoteOperationDemoKt$NoteDemoPage$1$1$1.C12141.invokeSuspend(java.lang.Object):java.lang.Object");
                        }
                    }

                    @Override // androidx.compose.p000ui.input.pointer.PointerInputEventHandler
                    public final Object invoke(PointerInputScope pointerInputScope, Continuation<? super Unit> continuation) {
                        Object awaitPointerEventScope = pointerInputScope.awaitPointerEventScope(new C12141(null), continuation);
                        return awaitPointerEventScope == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? awaitPointerEventScope : Unit.INSTANCE;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            Modifier pointerInput = SuspendingPointerInputFilterKt.pointerInput(m893backgroundbw27NRU$default, unit, (PointerInputEventHandler) rememberedValue);
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, pointerInput);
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
            ComposerKt.sourceInformationMarkerStart(composer, -695070127, "C264@13000L4239,264@12930L4309:NoteOperationDemo.kt#o00eoc");
            BoxWithConstraintsKt.BoxWithConstraints(ClipKt.clipToBounds(SizeKt.fillMaxWidth$default(ColumnScope.weight$default(columnScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, 1, null)), null, false, ComposableLambdaKt.rememberComposableLambda(1560624867, true, new Function3() { // from class: com.example.xie.workbench.NoteOperationDemoKt$$ExternalSyntheticLambda32
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return NoteOperationDemoKt.NoteDemoPage$lambda$76$lambda$75$lambda$74(NoteDemoStep.this, workbenchState, creationMode, (BoxWithConstraintsScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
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

    static final Unit NoteDemoPage$lambda$76$lambda$75$lambda$74(final NoteDemoStep noteDemoStep, final WorkbenchState workbenchState, final CreationMode creationMode, BoxWithConstraintsScope BoxWithConstraints, Composer composer, int i) {
        int i2;
        float m8149constructorimpl;
        float f;
        float f2;
        float mo1343getMaxWidthD9Ej5fM;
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
            Object consume = composer.consume(localDensity);
            ComposerKt.sourceInformationMarkerEnd(composer);
            Density density = (Density) consume;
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
                                                        m8149constructorimpl = C0747Dp.m8149constructorimpl(density.getFontScale() > 1.3f ? 810.0f : 760.0f);
                                                    } else {
                                                        m8149constructorimpl = C0747Dp.m8149constructorimpl(500.0f);
                                                    }
                                                } else if (!Intrinsics.areEqual(noteDemoStep.getId(), "note_advanced_pages_0_173")) {
                                                    if (creationMode != CreationMode.GRID || noteDemoStep.getScene() != NoteDemoScene.PARAMETERS) {
                                                        if (creationMode == CreationMode.GRID) {
                                                            f = 620.0f;
                                                            if (noteDemoStep.getScene() == NoteDemoScene.INPUT) {
                                                                m8149constructorimpl = C0747Dp.m8149constructorimpl(490.0f);
                                                            }
                                                        } else {
                                                            f = 620.0f;
                                                        }
                                                        if (creationMode != CreationMode.GRID || noteDemoStep.getScene() != NoteDemoScene.TEMPLATE || density.getFontScale() <= 1.3f) {
                                                            if (creationMode == CreationMode.GRID) {
                                                                if (noteDemoStep.getScene() != NoteDemoScene.LAYOUT) {
                                                                    List<String> targets = noteDemoStep.getTargets();
                                                                    if (!(targets instanceof Collection) || !targets.isEmpty()) {
                                                                        Iterator<T> it = targets.iterator();
                                                                        while (it.hasNext()) {
                                                                            f2 = f3;
                                                                            if (!CollectionsKt.listOf((Object[]) new String[]{"preview", "pages", "书写", "更新"}).contains((String) it.next())) {
                                                                                f3 = f2;
                                                                            }
                                                                        }
                                                                    }
                                                                } else {
                                                                    f2 = 600.0f;
                                                                }
                                                                m8149constructorimpl = C0747Dp.m8149constructorimpl(f2);
                                                                break;
                                                            }
                                                            if (creationMode.isPageEditor()) {
                                                                int i3 = WhenMappings.$EnumSwitchMapping$1[noteDemoStep.getScene().ordinal()];
                                                                if (i3 == 1) {
                                                                    m8149constructorimpl = density.getFontScale() > 1.3f ? C0747Dp.m8149constructorimpl(580.0f) : C0747Dp.m8149constructorimpl(490.0f);
                                                                } else if (i3 == 2) {
                                                                    m8149constructorimpl = C0747Dp.m8149constructorimpl(380.0f);
                                                                } else if (i3 != 3) {
                                                                    if (i3 != 4 && i3 != 5) {
                                                                        m8149constructorimpl = BoxWithConstraints.mo1342getMaxHeightD9Ej5fM();
                                                                    } else {
                                                                        m8149constructorimpl = density.getFontScale() > 1.3f ? C0747Dp.m8149constructorimpl(f) : C0747Dp.m8149constructorimpl(565.0f);
                                                                    }
                                                                } else if (!Intrinsics.areEqual(noteDemoStep.getSheet(), "tableOpen")) {
                                                                    m8149constructorimpl = density.getFontScale() > 1.3f ? C0747Dp.m8149constructorimpl(500.0f) : C0747Dp.m8149constructorimpl(420.0f);
                                                                } else if (density.getFontScale() <= 1.3f) {
                                                                    if (Intrinsics.areEqual(noteDemoStep.getId(), "table_pdf_selection")) {
                                                                        m8149constructorimpl = C0747Dp.m8149constructorimpl(530.0f);
                                                                    } else {
                                                                        m8149constructorimpl = C0747Dp.m8149constructorimpl(480.0f);
                                                                    }
                                                                } else {
                                                                    m8149constructorimpl = C0747Dp.m8149constructorimpl(590.0f);
                                                                }
                                                            } else if (creationMode == CreationMode.FONDANT) {
                                                                int i4 = WhenMappings.$EnumSwitchMapping$1[noteDemoStep.getScene().ordinal()];
                                                                if (i4 == 2) {
                                                                    m8149constructorimpl = C0747Dp.m8149constructorimpl(density.getFontScale() > 1.3f ? 485.0f : 415.0f);
                                                                } else if (i4 == 4 || i4 == 5) {
                                                                    m8149constructorimpl = C0747Dp.m8149constructorimpl(570.0f);
                                                                } else if (i4 == 6) {
                                                                    m8149constructorimpl = density.getFontScale() > 1.3f ? C0747Dp.m8149constructorimpl(640.0f) : C0747Dp.m8149constructorimpl(550.0f);
                                                                } else if (i4 != 7) {
                                                                    m8149constructorimpl = BoxWithConstraints.mo1342getMaxHeightD9Ej5fM();
                                                                } else {
                                                                    m8149constructorimpl = density.getFontScale() > 1.3f ? C0747Dp.m8149constructorimpl(500.0f) : C0747Dp.m8149constructorimpl(420.0f);
                                                                }
                                                            } else {
                                                                m8149constructorimpl = BoxWithConstraints.mo1342getMaxHeightD9Ej5fM();
                                                            }
                                                        } else {
                                                            m8149constructorimpl = C0747Dp.m8149constructorimpl(420.0f);
                                                        }
                                                    } else {
                                                        m8149constructorimpl = C0747Dp.m8149constructorimpl(density.getFontScale() > 1.3f ? 650.0f : 360.0f);
                                                    }
                                                } else {
                                                    m8149constructorimpl = density.getFontScale() > 1.3f ? C0747Dp.m8149constructorimpl(620.0f) : C0747Dp.m8149constructorimpl(470.0f);
                                                }
                                            } else {
                                                m8149constructorimpl = density.getFontScale() > 1.3f ? C0747Dp.m8149constructorimpl(640.0f) : C0747Dp.m8149constructorimpl(540.0f);
                                            }
                                        } else {
                                            m8149constructorimpl = C0747Dp.m8149constructorimpl(510.0f);
                                        }
                                    } else {
                                        m8149constructorimpl = density.getFontScale() > 1.3f ? C0747Dp.m8149constructorimpl(670.0f) : C0747Dp.m8149constructorimpl(560.0f);
                                    }
                                } else {
                                    m8149constructorimpl = density.getFontScale() > 1.3f ? C0747Dp.m8149constructorimpl(680.0f) : C0747Dp.m8149constructorimpl(640.0f);
                                }
                            } else {
                                m8149constructorimpl = C0747Dp.m8149constructorimpl(420.0f);
                            }
                        } else {
                            m8149constructorimpl = density.getFontScale() > 1.3f ? C0747Dp.m8149constructorimpl(610.0f) : C0747Dp.m8149constructorimpl(550.0f);
                        }
                    } else {
                        m8149constructorimpl = C0747Dp.m8149constructorimpl(420.0f);
                    }
                } else {
                    m8149constructorimpl = density.getFontScale() > 1.3f ? C0747Dp.m8149constructorimpl(560.0f) : C0747Dp.m8149constructorimpl(530.0f);
                }
            } else {
                m8149constructorimpl = density.getFontScale() > 1.3f ? C0747Dp.m8149constructorimpl(600.0f) : C0747Dp.m8149constructorimpl(500.0f);
            }
            if (!Intrinsics.areEqual(noteDemoStep.getId(), "note_direction") || density.getFontScale() <= 1.3f) {
                mo1343getMaxWidthD9Ej5fM = BoxWithConstraints.mo1343getMaxWidthD9Ej5fM();
            } else {
                mo1343getMaxWidthD9Ej5fM = C0747Dp.m8149constructorimpl(420.0f);
            }
            float f4 = 1.0f;
            float mo1342getMaxHeightD9Ej5fM = (C0747Dp.m8148compareTo0680j_4(BoxWithConstraints.mo1342getMaxHeightD9Ej5fM(), C0747Dp.m8149constructorimpl(0.0f)) <= 0 || C0747Dp.m8148compareTo0680j_4(BoxWithConstraints.mo1342getMaxHeightD9Ej5fM(), m8149constructorimpl) >= 0) ? 1.0f : BoxWithConstraints.mo1342getMaxHeightD9Ej5fM() / m8149constructorimpl;
            if (C0747Dp.m8148compareTo0680j_4(BoxWithConstraints.mo1343getMaxWidthD9Ej5fM(), C0747Dp.m8149constructorimpl(0.0f)) > 0 && C0747Dp.m8148compareTo0680j_4(BoxWithConstraints.mo1343getMaxWidthD9Ej5fM(), mo1343getMaxWidthD9Ej5fM) < 0) {
                f4 = BoxWithConstraints.mo1343getMaxWidthD9Ej5fM() / mo1343getMaxWidthD9Ej5fM;
            }
            CompositionLocalKt.CompositionLocalProvider(CompositionLocalsKt.getLocalDensity().provides(DensityKt.Density(density.getDensity() * Math.min(mo1342getMaxHeightD9Ej5fM, f4), density.getFontScale())), ComposableLambdaKt.rememberComposableLambda(-2143542749, true, new Function2() { // from class: com.example.xie.workbench.NoteOperationDemoKt$$ExternalSyntheticLambda15
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return NoteOperationDemoKt.NoteDemoPage$lambda$76$lambda$75$lambda$74$lambda$73(WorkbenchState.this, creationMode, noteDemoStep, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), composer, ProvidedValue.$stable | 48);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit NoteDemoPage$lambda$76$lambda$75$lambda$74$lambda$73(WorkbenchState workbenchState, CreationMode creationMode, NoteDemoStep noteDemoStep, Composer composer, int i) {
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

    /* JADX WARN: Removed duplicated region for block: B:37:0x063b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final void NoteDemoSceneContent(com.example.xie.workbench.WorkbenchState r21, com.example.xie.workbench.CreationMode r22, final com.example.xie.workbench.NoteDemoStep r23, androidx.compose.runtime.Composer r24, final int r25) {
        /*
            Method dump skipped, instructions count: 1672
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.NoteOperationDemoKt.NoteDemoSceneContent(com.example.xie.workbench.WorkbenchState, com.example.xie.workbench.CreationMode, com.example.xie.workbench.NoteDemoStep, androidx.compose.runtime.Composer, int):void");
    }

    static final Unit NoteDemoSceneContent$lambda$84(final WorkbenchState workbenchState, final CreationMode creationMode, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C356@18898L22,357@18981L159,356@18844L296:NoteOperationDemo.kt#o00eoc");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-170702136, i, -1, "com.example.xie.workbench.NoteDemoSceneContent.<anonymous> (NoteOperationDemo.kt:356)");
            }
            SurfaceKt.m3198SurfaceT9BRK9s(NoteDemoControlsKt.noteDemoTarget(SizeKt.m1481heightInVpY3zN4$default(SizeKt.m1498width3ABfNKs(Modifier.INSTANCE, C0747Dp.m8149constructorimpl(180.0f)), 0.0f, C0747Dp.m8149constructorimpl(320.0f), 1, null), "menu", composer, 54), null, CloudColors.INSTANCE.m8567getSurface0d7_KjU(), 0L, 0.0f, C0747Dp.m8149constructorimpl(4.0f), null, ComposableLambdaKt.rememberComposableLambda(-1772246771, true, new Function2() { // from class: com.example.xie.workbench.NoteOperationDemoKt$$ExternalSyntheticLambda16
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return NoteOperationDemoKt.NoteDemoSceneContent$lambda$84$lambda$83(WorkbenchState.this, creationMode, (Composer) obj, ((Integer) obj2).intValue());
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
            Modifier verticalScroll$default = ScrollKt.verticalScroll$default(Modifier.INSTANCE, ScrollKt.rememberScrollState(0, composer, 0, 1), false, null, false, 14, null);
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, verticalScroll$default);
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
            ComposerKt.sourceInformationMarkerStart(composer, 998334272, "C359@19106L2,359@19076L32:NoteOperationDemo.kt#o00eoc");
            ComposerKt.sourceInformationMarkerStart(composer, -244889403, "CC(remember):NoteOperationDemo.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.example.xie.workbench.NoteOperationDemoKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            NoteEditorKt.NoteColorOptions(columnScopeInstance, workbenchState, creationMode, (Function0) rememberedValue, composer, 3078, 0);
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
        Composer startRestartGroup = composer.startRestartGroup(-115496270);
        ComposerKt.sourceInformation(startRestartGroup, "C(GridDemoPaper)N(title,markOrigin)392@20731L43,394@20946L730,394@20851L825:NoteOperationDemo.kt#o00eoc");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changed(z) ? 32 : 16;
        }
        if (!startRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-115496270, i2, -1, "com.example.xie.workbench.GridDemoPaper (NoteOperationDemo.kt:391)");
            }
            final Painter painterResource = PainterResources_androidKt.painterResource(C1129R.drawable.grid_demo_paper, startRestartGroup, 0);
            final float intBitsToFloat = Float.intBitsToFloat((int) (painterResource.getIntrinsicSize() >> 32)) / Float.intBitsToFloat((int) (painterResource.getIntrinsicSize() & BodyPartID.bodyIdMax));
            BoxWithConstraintsKt.BoxWithConstraints(PaddingKt.m1447padding3ABfNKs(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), C0747Dp.m8149constructorimpl(12.0f)), Alignment.INSTANCE.getCenter(), false, ComposableLambdaKt.rememberComposableLambda(-2022416632, true, new Function3() { // from class: com.example.xie.workbench.NoteOperationDemoKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return NoteOperationDemoKt.GridDemoPaper$lambda$92(intBitsToFloat, painterResource, str, z, (BoxWithConstraintsScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, startRestartGroup, 54), startRestartGroup, 3126, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.NoteOperationDemoKt$$ExternalSyntheticLambda22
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
            Modifier aspectRatio$default = AspectRatioKt.aspectRatio$default(SizeKt.m1498width3ABfNKs(Modifier.INSTANCE, ((C0747Dp) ComparisonsKt.minOf(C0747Dp.m8147boximpl(BoxWithConstraints.mo1343getMaxWidthD9Ej5fM()), C0747Dp.m8147boximpl(C0747Dp.m8149constructorimpl(BoxWithConstraints.mo1342getMaxHeightD9Ej5fM() * f)))).m8163unboximpl()), f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, aspectRatio$default);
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
            Updater.m4644setimpl(m4636constructorimpl, maybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(m4636constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(m4636constructorimpl, Integer.valueOf(hashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(m4636constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(m4636constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -181273168, "C396@21047L43,397@21134L526,397@21103L557:NoteOperationDemo.kt#o00eoc");
            ImageKt.Image(painter, str, SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composer, Painter.$stable | KyberEngine.KyberPolyBytes, 120);
            Modifier fillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composer, 686891836, "CC(remember):NoteOperationDemo.kt#9igjgp");
            boolean changed = composer.changed(z);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.example.xie.workbench.NoteOperationDemoKt$$ExternalSyntheticLambda34
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return NoteOperationDemoKt.GridDemoPaper$lambda$92$lambda$91$lambda$90$lambda$89(z, (DrawScope) obj);
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            CanvasKt.Canvas(fillMaxSize$default, (Function1) rememberedValue, composer, 6);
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
        float intBitsToFloat = Float.intBitsToFloat((int) (Canvas.mo5940getSizeNHjbRc() >> 32)) * 0.059f;
        float intBitsToFloat2 = Float.intBitsToFloat((int) (Canvas.mo5940getSizeNHjbRc() & BodyPartID.bodyIdMax)) * 0.104f;
        long m5113constructorimpl = Offset.m5113constructorimpl((Float.floatToRawIntBits(intBitsToFloat2) & BodyPartID.bodyIdMax) | (Float.floatToRawIntBits(intBitsToFloat) << 32));
        if (z) {
            DrawScope.m5921drawCircleVaOC9Bg$default(Canvas, CloudColors.INSTANCE.m8565getRed0d7_KjU(), Canvas.mo1034toPx0680j_4(C0747Dp.m8149constructorimpl(8.0f)), m5113constructorimpl, 0.0f, new Stroke(Canvas.mo1034toPx0680j_4(C0747Dp.m8149constructorimpl(2.0f)), 0.0f, 0, 0, null, 30, null), null, 0, 104, null);
        } else {
            long m8565getRed0d7_KjU = CloudColors.INSTANCE.m8565getRed0d7_KjU();
            float intBitsToFloat3 = Float.intBitsToFloat((int) (Canvas.mo5940getSizeNHjbRc() >> 32)) * 0.728f;
            float intBitsToFloat4 = Float.intBitsToFloat((int) (Canvas.mo5940getSizeNHjbRc() & BodyPartID.bodyIdMax)) * 0.805f;
            DrawScope.m5934drawRectnJ9OG0$default(Canvas, m8565getRed0d7_KjU, m5113constructorimpl, Size.m5181constructorimpl((Float.floatToRawIntBits(intBitsToFloat3) << 32) | (BodyPartID.bodyIdMax & Float.floatToRawIntBits(intBitsToFloat4))), 0.0f, new Stroke(Canvas.mo1034toPx0680j_4(C0747Dp.m8149constructorimpl(2.0f)), 0.0f, 0, 0, null, 30, null), null, 0, 104, null);
        }
        return Unit.INSTANCE;
    }

    static final DisposableEffectResult OperationDemo$lambda$41$lambda$40(final ViewModelStore viewModelStore, DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        return new DisposableEffectResult() { // from class: com.example.xie.workbench.NoteOperationDemoKt$OperationDemo$lambda$41$lambda$40$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
                ViewModelStore.this.clear();
            }
        };
    }
}
