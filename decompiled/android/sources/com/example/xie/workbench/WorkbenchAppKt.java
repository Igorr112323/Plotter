package com.example.xie.workbench;

import android.view.View;
import androidx.activity.compose.BackHandlerKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsetsPaddingKt;
import androidx.compose.foundation.layout.WindowInsetsPadding_androidKt;
import androidx.compose.foundation.layout.WindowInsets_androidKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.AndroidAlertDialog_androidKt;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.NavigationBarItemColors;
import androidx.compose.material3.NavigationBarItemDefaults;
import androidx.compose.material3.NavigationBarKt;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.ScaffoldKt;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.p000ui.Alignment;
import androidx.compose.p000ui.ComposedModifierKt;
import androidx.compose.p000ui.Modifier;
import androidx.compose.p000ui.layout.MeasurePolicy;
import androidx.compose.p000ui.node.ComposeUiNode;
import androidx.compose.p000ui.platform.AccessibilityManager;
import androidx.compose.p000ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p000ui.platform.CompositionLocalsKt;
import androidx.compose.p000ui.platform.TestTagKt;
import androidx.compose.p000ui.semantics.LiveRegionMode;
import androidx.compose.p000ui.semantics.SemanticsModifierKt;
import androidx.compose.p000ui.semantics.SemanticsPropertiesKt;
import androidx.compose.p000ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.p000ui.text.style.TextAlign;
import androidx.compose.p000ui.unit.C0747Dp;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.saveable.SaveableStateHolder;
import androidx.compose.runtime.saveable.SaveableStateHolderKt;
import com.example.xie.p003ui.theme.CloudColors;
import com.example.xie.workbench.auth.AuthenticationState;
import com.example.xie.workbench.localization.LocalizedUiKt;
import com.example.xie.workbench.machine.MachineConnectionState;
import com.example.xie.workbench.machine.MotionController;
import com.example.xie.workbench.machine.MotionUiKt;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KFunction;
import kotlinx.coroutines.CoroutineScope;
import org.bouncycastle.i18n.MessageBundle;
import org.bouncycastle.pqc.crypto.crystals.kyber.KyberEngine;
import org.opencv.videoio.Videoio;

/* compiled from: WorkbenchApp.kt */
@Metadata(m443d1 = {"\u00002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\u001aK\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0007¢\u0006\u0002\u0010\u000b\u001aK\u0010\f\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\u0006\u0010\r\u001a\u00020\tH\u0003¢\u0006\u0002\u0010\u000e\u001a5\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u00112\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0003¢\u0006\u0002\u0010\u0015\u001a\u0015\u0010\u0016\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0001¢\u0006\u0002\u0010\u0017\u001a\u001f\u0010\u0018\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0019\u001a\u00020\u001aH\u0001¢\u0006\u0002\u0010\u001b¨\u0006\u001c²\u0006\f\u0010\u001d\u001a\u0004\u0018\u00010\u0011X\u008a\u008e\u0002²\u0006\f\u0010\u001e\u001a\u0004\u0018\u00010\u0011X\u008a\u008e\u0002²\u0006\n\u0010\u001f\u001a\u00020\tX\u008a\u008e\u0002²\u0006\n\u0010\r\u001a\u00020\tX\u008a\u008e\u0002²\u0006\n\u0010 \u001a\u00020\tX\u008a\u008e\u0002²\u0006\n\u0010!\u001a\u00020\tX\u008a\u008e\u0002²\u0006\n\u0010\"\u001a\u00020\tX\u008a\u008e\u0002"}, m444d2 = {"WorkbenchApp", "", "state", "Lcom/example/xie/workbench/WorkbenchState;", "loginState", "Lcom/example/xie/workbench/LoginState;", "onRunInBackground", "Lkotlin/Function0;", "backgroundStarting", "", "onImportFont", "(Lcom/example/xie/workbench/WorkbenchState;Lcom/example/xie/workbench/LoginState;Lkotlin/jvm/functions/Function0;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "WorkbenchContent", "restoringTable", "(Lcom/example/xie/workbench/WorkbenchState;Lcom/example/xie/workbench/LoginState;Lkotlin/jvm/functions/Function0;ZLkotlin/jvm/functions/Function0;ZLandroidx/compose/runtime/Composer;I)V", "WorkbenchNoticeDialog", MessageBundle.TITLE_ENTRY, "", "message", "tag", "onDismiss", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "WorkbenchTopBar", "(Lcom/example/xie/workbench/WorkbenchState;Landroidx/compose/runtime/Composer;I)V", "WorkbenchNavigation", "selectedRoute", "Lcom/example/xie/workbench/Route;", "(Lcom/example/xie/workbench/WorkbenchState;Lcom/example/xie/workbench/Route;Landroidx/compose/runtime/Composer;II)V", "app", "tableImportSheet", "tableImportSession", "tableImportTrial", "resumeLessonImport", "resumeLessonAppend", "importRestored"}, m445k = 2, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class WorkbenchAppKt {

    /* compiled from: WorkbenchApp.kt */
    @Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Route.values().length];
            try {
                iArr[Route.HOME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Route.MACHINE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Route.TASKS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Route.DEVICES.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Route.ACCOUNT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[Route.NOTE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[Route.GRID.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[Route.LESSON.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[Route.TABLE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[Route.FONDANT.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[Route.RUN.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[Route.COMPLETE.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[Route.DEVICE_DETAIL.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[Route.SOFTWARE.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[Route.SPEED.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[Route.MODE.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[Route.COORDINATES.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[Route.CHARACTER.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr[Route.FONTS.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr[Route.LANGUAGE.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr[Route.BOARD.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr[Route.LOGIN.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr[Route.MEMBERSHIP.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr[Route.LOGS.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr[Route.SESSION_LOG.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr[Route.HELP.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr[Route.SUPPORT.ordinal()] = 27;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                iArr[Route.NOTE_DEMO.ordinal()] = 28;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                iArr[Route.GRID_DEMO.ordinal()] = 29;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                iArr[Route.LESSON_DEMO.ordinal()] = 30;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                iArr[Route.TABLE_DEMO.ordinal()] = 31;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                iArr[Route.FONDANT_DEMO.ordinal()] = 32;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                iArr[Route.SOFTWARE_DEMO.ordinal()] = 33;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                iArr[Route.SPEED_DEMO.ordinal()] = 34;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                iArr[Route.CHARACTER_DEMO.ordinal()] = 35;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                iArr[Route.MODE_DEMO.ordinal()] = 36;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                iArr[Route.COORDINATE_DEMO.ordinal()] = 37;
            } catch (NoSuchFieldError unused37) {
            }
            try {
                iArr[Route.FONT_MANAGER_DEMO.ordinal()] = 38;
            } catch (NoSuchFieldError unused38) {
            }
            try {
                iArr[Route.MACHINE_DEMO.ordinal()] = 39;
            } catch (NoSuchFieldError unused39) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    static final Unit WorkbenchApp$lambda$42(WorkbenchState workbenchState, LoginState loginState, Function0 function0, boolean z, Function0 function02, int i, int i2, Composer composer, int i3) {
        WorkbenchApp(workbenchState, loginState, function0, z, function02, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit WorkbenchContent$lambda$107(WorkbenchState workbenchState, LoginState loginState, Function0 function0, boolean z, Function0 function02, boolean z2, int i, Composer composer, int i2) {
        WorkbenchContent(workbenchState, loginState, function0, z, function02, z2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit WorkbenchContent$lambda$53(WorkbenchState workbenchState, LoginState loginState, Function0 function0, boolean z, Function0 function02, boolean z2, int i, Composer composer, int i2) {
        WorkbenchContent(workbenchState, loginState, function0, z, function02, z2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit WorkbenchNavigation$lambda$136(WorkbenchState workbenchState, Route route, int i, int i2, Composer composer, int i3) {
        WorkbenchNavigation(workbenchState, route, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit WorkbenchNoticeDialog$lambda$111(String str, String str2, String str3, Function0 function0, int i, int i2, Composer composer, int i3) {
        WorkbenchNoticeDialog(str, str2, str3, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit WorkbenchTopBar$lambda$128(WorkbenchState workbenchState, int i, Composer composer, int i2) {
        WorkbenchTopBar(workbenchState, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0418  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0429  */
    /* JADX WARN: Removed duplicated region for block: B:107:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:143:0x041c  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x02ea  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void WorkbenchApp(final com.example.xie.workbench.WorkbenchState r19, com.example.xie.workbench.LoginState r20, kotlin.jvm.functions.Function0<kotlin.Unit> r21, boolean r22, kotlin.jvm.functions.Function0<kotlin.Unit> r23, androidx.compose.runtime.Composer r24, final int r25, final int r26) {
        /*
            Method dump skipped, instructions count: 1080
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.WorkbenchAppKt.WorkbenchApp(com.example.xie.workbench.WorkbenchState, com.example.xie.workbench.LoginState, kotlin.jvm.functions.Function0, boolean, kotlin.jvm.functions.Function0, androidx.compose.runtime.Composer, int, int):void");
    }

    private static final String WorkbenchApp$lambda$6(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String WorkbenchApp$lambda$10(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean WorkbenchApp$lambda$14(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void WorkbenchApp$lambda$15(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean WorkbenchApp$lambda$19(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void WorkbenchApp$lambda$20(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean WorkbenchApp$lambda$24(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void WorkbenchApp$lambda$25(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean WorkbenchApp$lambda$28(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void WorkbenchApp$lambda$29(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean WorkbenchApp$lambda$32(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void WorkbenchApp$lambda$33(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    static final Unit WorkbenchApp$lambda$36$lambda$35(WorkbenchState workbenchState, MutableState mutableState, MutableState mutableState2, boolean z) {
        WorkbenchApp$lambda$25(mutableState, z);
        WorkbenchApp$lambda$29(mutableState2, z && Intrinsics.areEqual(workbenchState.getSheet(), "lessonAppend"));
        return Unit.INSTANCE;
    }

    static final Unit WorkbenchApp$lambda$39$lambda$38(WorkbenchState workbenchState, MutableState mutableState, MutableState mutableState2, MutableState mutableState3, String str, String str2) {
        String WorkbenchApp$lambda$10;
        AuthenticationState authentication;
        boolean z = false;
        if (!Intrinsics.areEqual(WorkbenchApp$lambda$10(mutableState), str2) && (WorkbenchApp$lambda$10 = WorkbenchApp$lambda$10(mutableState)) != null && (authentication = workbenchState.getAuthentication()) != null) {
            AuthenticationState.discardPdfPickerSession$app$default(authentication, WorkbenchApp$lambda$10, false, 2, null);
        }
        mutableState2.setValue(str);
        mutableState.setValue(str2);
        if (str != null && workbenchState.getTrialMode()) {
            z = true;
        }
        WorkbenchApp$lambda$15(mutableState3, z);
        return Unit.INSTANCE;
    }

    static final Unit WorkbenchApp$lambda$41(final WorkbenchState workbenchState, final LoginState loginState, final Function0 function0, final boolean z, final Function0 function02, final MutableState mutableState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C71@3805L101,71@3768L138:WorkbenchApp.kt#o00eoc");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1123152064, i, -1, "com.example.xie.workbench.WorkbenchApp.<anonymous> (WorkbenchApp.kt:71)");
            }
            LocalizedUiKt.LanguageEnvironment(workbenchState.getUiLanguage(), ComposableLambdaKt.rememberComposableLambda(-1073532399, true, new Function2() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return WorkbenchAppKt.WorkbenchApp$lambda$41$lambda$40(WorkbenchState.this, loginState, function0, z, function02, mutableState, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), composer, 48);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit WorkbenchApp$lambda$41$lambda$40(WorkbenchState workbenchState, LoginState loginState, Function0 function0, boolean z, Function0 function02, MutableState mutableState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C71@3806L99:WorkbenchApp.kt#o00eoc");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1073532399, i, -1, "com.example.xie.workbench.WorkbenchApp.<anonymous>.<anonymous> (WorkbenchApp.kt:71)");
            }
            WorkbenchContent(workbenchState, loginState, function0, z, function02, WorkbenchApp$lambda$19(mutableState), composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    private static final void WorkbenchContent(final WorkbenchState workbenchState, final LoginState loginState, final Function0<Unit> function0, final boolean z, final Function0<Unit> function02, final boolean z2, Composer composer, final int i) {
        int i2;
        ScopeUpdateScope scopeUpdateScope;
        Function2<? super Composer, ? super Integer, Unit> function2;
        String uiText;
        String str;
        final MotionController motionController;
        MotionController.ResultNotice resultNotice;
        WorkbenchAppKt$WorkbenchContent$1$1 workbenchAppKt$WorkbenchContent$1$1;
        Composer composer2;
        String str2;
        int i3;
        boolean z3;
        int i4;
        Composer startRestartGroup = composer.startRestartGroup(664846004);
        ComposerKt.sourceInformation(startRestartGroup, "C(WorkbenchContent)N(state,loginState,onRunInBackground,backgroundStarting,onImportFont,restoringTable)79@4245L7,81@4439L284,81@4370L353,87@4747L7,89@4901L88,89@4869L120,104@5808L29,105@5941L16,105@5842L115,106@5962L5978,190@12087L19:WorkbenchApp.kt#o00eoc");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(workbenchState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changedInstance(loginState) ? 32 : 16;
        }
        if ((i & KyberEngine.KyberPolyBytes) == 0) {
            i2 |= startRestartGroup.changedInstance(function0) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= startRestartGroup.changed(z) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= startRestartGroup.changedInstance(function02) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= startRestartGroup.changed(z2) ? 131072 : 65536;
        }
        if (startRestartGroup.shouldExecute((74899 & i2) != 74898, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(664846004, i2, -1, "com.example.xie.workbench.WorkbenchContent (WorkbenchApp.kt:76)");
            }
            MachineConnectionState machine = workbenchState.getMachine();
            MotionController motion = machine != null ? machine.getMotion() : null;
            MotionController.ResultNotice resultNotice2 = motion != null ? motion.getResultNotice() : null;
            ProvidableCompositionLocal<AccessibilityManager> localAccessibilityManager = CompositionLocalsKt.getLocalAccessibilityManager();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localAccessibilityManager);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            AccessibilityManager accessibilityManager = (AccessibilityManager) consume;
            MotionController.ResultNotice resultNotice3 = (resultNotice2 == null || !resultNotice2.getTemporary()) ? null : resultNotice2;
            if (resultNotice3 == null) {
                startRestartGroup.startReplaceGroup(-1961478161);
                startRestartGroup.endReplaceGroup();
                uiText = null;
            } else {
                startRestartGroup.startReplaceGroup(-1961478160);
                ComposerKt.sourceInformation(startRestartGroup, "*80@4346L18");
                uiText = LocalizedUiKt.uiText(resultNotice3.getMessage(), startRestartGroup, 0);
                startRestartGroup.endReplaceGroup();
            }
            Object[] objArr = {motion, resultNotice2, uiText, accessibilityManager};
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1033100240, "CC(remember):WorkbenchApp.kt#9igjgp");
            boolean changed = startRestartGroup.changed(uiText) | startRestartGroup.changedInstance(accessibilityManager) | startRestartGroup.changedInstance(motion) | startRestartGroup.changed(resultNotice2);
            MotionController motionController2 = motion;
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                MotionController.ResultNotice resultNotice4 = resultNotice2;
                str = uiText;
                motionController = motionController2;
                resultNotice = resultNotice4;
                workbenchAppKt$WorkbenchContent$1$1 = new WorkbenchAppKt$WorkbenchContent$1$1(str, accessibilityManager, motionController2, resultNotice4, null);
                startRestartGroup.updateRememberedValue(workbenchAppKt$WorkbenchContent$1$1);
            } else {
                resultNotice = resultNotice2;
                str = uiText;
                workbenchAppKt$WorkbenchContent$1$1 = rememberedValue;
                motionController = motionController2;
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            EffectsKt.LaunchedEffect(objArr, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) workbenchAppKt$WorkbenchContent$1$1, startRestartGroup, 0);
            ProvidableCompositionLocal<View> localView = AndroidCompositionLocals_androidKt.getLocalView();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume2 = startRestartGroup.consume(localView);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final View view = (View) consume2;
            final boolean z4 = (motionController != null && motionController.getBusy()) || (workbenchState.getRoute() == Route.RUN && workbenchState.getKeepAwake() && workbenchState.getActiveTask() != null);
            Boolean valueOf = Boolean.valueOf(z4);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1033085652, "CC(remember):WorkbenchApp.kt#9igjgp");
            boolean changedInstance = startRestartGroup.changedInstance(view) | startRestartGroup.changed(z4);
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (changedInstance || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function1() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda15
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return WorkbenchAppKt.WorkbenchContent$lambda$48$lambda$47(view, z4, (DisposableEffectScope) obj);
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            EffectsKt.DisposableEffect(view, valueOf, (Function1) rememberedValue2, startRestartGroup, 0);
            if (z2 || !(!workbenchState.getHasLocalStore() || workbenchState.getStorageReady() || workbenchState.getRoute() == Route.LOGIN)) {
                startRestartGroup.startReplaceGroup(-1960677771);
                ComposerKt.sourceInformation(startRestartGroup, "91@5100L666");
                Modifier m1447padding3ABfNKs = PaddingKt.m1447padding3ABfNKs(WindowInsetsPadding_androidKt.safeDrawingPadding(BackgroundKt.m893backgroundbw27NRU$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), CloudColors.INSTANCE.m8549getBackground0d7_KjU(), null, 2, null)), C0747Dp.m8149constructorimpl(24.0f));
                Alignment center = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
                Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, m1447padding3ABfNKs);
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
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -903372948, "C92@5271L21,92@5240L516:WorkbenchApp.kt#o00eoc");
                Modifier verticalScroll$default = ScrollKt.verticalScroll$default(Modifier.INSTANCE, ScrollKt.rememberScrollState(0, startRestartGroup, 0, 1), false, null, false, 14, null);
                Arrangement.HorizontalOrVertical m1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C0747Dp.m8149constructorimpl(16.0f));
                Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(m1317spacedBy0680j_4, centerHorizontally, startRestartGroup, 54);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap2 = startRestartGroup.getCurrentCompositionLocalMap();
                Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(startRestartGroup, verticalScroll$default);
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
                Updater.m4644setimpl(m4636constructorimpl2, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4644setimpl(m4636constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4640initimpl(m4636constructorimpl2, Integer.valueOf(hashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4642reconcileimpl(m4636constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4644setimpl(m4636constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -2138662816, "C:WorkbenchApp.kt#o00eoc");
                if (workbenchState.getStorageError() == null) {
                    startRestartGroup.startReplaceGroup(-2138637924);
                    ComposerKt.sourceInformation(startRestartGroup, "94@5470L27,95@5518L17");
                    ProgressIndicatorKt.m2996CircularProgressIndicator4lLiAd8(null, 0L, 0.0f, 0L, 0, 0.0f, startRestartGroup, 0, 63);
                    LocalizedUiKt.m8673UiTextIbK3jfQ("正在读取本地内容…", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, startRestartGroup, 6, 0, 262142);
                    composer2 = startRestartGroup;
                    composer2.endReplaceGroup();
                } else {
                    startRestartGroup.startReplaceGroup(-2138525394);
                    ComposerKt.sourceInformation(startRestartGroup, "97@5581L44,98@5698L26,98@5646L78");
                    String storageError = workbenchState.getStorageError();
                    Intrinsics.checkNotNull(storageError);
                    ComponentsKt.Notice(storageError, null, true, startRestartGroup, KyberEngine.KyberPolyBytes, 2);
                    boolean z5 = !workbenchState.getStorageBusy();
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -2008643049, "CC(remember):WorkbenchApp.kt#9igjgp");
                    boolean changedInstance2 = startRestartGroup.changedInstance(workbenchState);
                    Object rememberedValue3 = startRestartGroup.rememberedValue();
                    if (changedInstance2 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue3 = new Function0() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda23
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return WorkbenchAppKt.WorkbenchContent$lambda$52$lambda$51$lambda$50$lambda$49(WorkbenchState.this);
                            }
                        };
                        startRestartGroup.updateRememberedValue(rememberedValue3);
                    }
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComponentsKt.PrimaryButton("重试读取", null, z5, null, (Function0) rememberedValue3, startRestartGroup, 6, 10);
                    composer2 = startRestartGroup;
                    composer2.endReplaceGroup();
                }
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
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                scopeUpdateScope = composer2.endRestartGroup();
                if (scopeUpdateScope != null) {
                    function2 = new Function2() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda24
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return WorkbenchAppKt.WorkbenchContent$lambda$53(WorkbenchState.this, loginState, function0, z, function02, z2, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    };
                    scopeUpdateScope.updateScope(function2);
                }
                return;
            }
            startRestartGroup.startReplaceGroup(-1965749650);
            startRestartGroup.endReplaceGroup();
            final SaveableStateHolder rememberSaveableStateHolder = SaveableStateHolderKt.rememberSaveableStateHolder(startRestartGroup, 0);
            boolean z6 = workbenchState.getBackStack().size() > 1 || !CollectionsKt.listOf((Object[]) new Route[]{Route.HOME, Route.LOGIN}).contains(workbenchState.getRoute());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1033052444, "CC(remember):WorkbenchApp.kt#9igjgp");
            boolean changedInstance3 = startRestartGroup.changedInstance(workbenchState);
            int i5 = i2;
            Object rememberedValue4 = startRestartGroup.rememberedValue();
            if (changedInstance3 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = new Function0() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda25
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return WorkbenchAppKt.WorkbenchContent$lambda$55$lambda$54(WorkbenchState.this);
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue4);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            BackHandlerKt.BackHandler(z6, (Function0) rememberedValue4, startRestartGroup, 0, 0);
            Modifier m893backgroundbw27NRU$default = BackgroundKt.m893backgroundbw27NRU$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), CloudColors.INSTANCE.m8549getBackground0d7_KjU(), null, 2, null);
            Alignment topCenter = Alignment.INSTANCE.getTopCenter();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(topCenter, false);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap3 = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier3 = ComposedModifierKt.materializeModifier(startRestartGroup, m893backgroundbw27NRU$default);
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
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
            Updater.m4644setimpl(m4636constructorimpl3, maybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(m4636constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(m4636constructorimpl3, Integer.valueOf(hashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(m4636constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(m4636constructorimpl3, materializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -2105710520, "C136@8204L11,110@6208L871,123@7105L1050,137@8227L3110,107@6065L5272:WorkbenchApp.kt#o00eoc");
            final String str3 = str;
            ScaffoldKt.m3034ScaffoldTvnljyQ(SizeKt.fillMaxSize$default(SizeKt.m1500widthInVpY3zN4$default(Modifier.INSTANCE, 0.0f, C0747Dp.m8149constructorimpl(680.0f), 1, null), 0.0f, 1, null), ComposableLambdaKt.rememberComposableLambda(-1887935190, true, new Function2() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda26
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return WorkbenchAppKt.WorkbenchContent$lambda$89$lambda$61(WorkbenchState.this, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, startRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(366357001, true, new Function2() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda27
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return WorkbenchAppKt.WorkbenchContent$lambda$89$lambda$70(WorkbenchState.this, motionController, function0, z, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, startRestartGroup, 54), null, null, 0, CloudColors.INSTANCE.m8549getBackground0d7_KjU(), 0L, WindowInsets_androidKt.getSafeDrawing(WindowInsets.INSTANCE, startRestartGroup, 6), ComposableLambdaKt.rememberComposableLambda(-912294401, true, new Function3() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda28
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return WorkbenchAppKt.WorkbenchContent$lambda$89$lambda$85(WorkbenchState.this, rememberSaveableStateHolder, function02, loginState, (PaddingValues) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, startRestartGroup, 54), startRestartGroup, 806879670, 184);
            startRestartGroup = startRestartGroup;
            if (str3 != null) {
                startRestartGroup.startReplaceGroup(902069541);
                ComposerKt.sourceInformation(startRestartGroup, "181@11533L36,182@11635L11,183@11702L11,184@11741L193,179@11367L567");
                Modifier testTag = TestTagKt.testTag(SizeKt.m1500widthInVpY3zN4$default(PaddingKt.m1449paddingVpY3zN4$default(boxScopeInstance2.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenter()), C0747Dp.m8149constructorimpl(24.0f), 0.0f, 2, null), 0.0f, C0747Dp.m8149constructorimpl(320.0f), 1, null), "motion_stop_notice");
                str2 = "CC(remember):WorkbenchApp.kt#9igjgp";
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 902074322, str2);
                Object rememberedValue5 = startRestartGroup.rememberedValue();
                if (rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue5 = new Function1() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda29
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return WorkbenchAppKt.WorkbenchContent$lambda$89$lambda$87$lambda$86((SemanticsPropertyReceiver) obj);
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue5);
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                i4 = 0;
                z3 = true;
                i3 = 54;
                SurfaceKt.m3198SurfaceT9BRK9s(SemanticsModifierKt.semantics$default(testTag, false, (Function1) rememberedValue5, 1, null), RoundedCornerShapeKt.m1755RoundedCornerShape0680j_4(C0747Dp.m8149constructorimpl(12.0f)), MaterialTheme.INSTANCE.getColorScheme(startRestartGroup, MaterialTheme.$stable).getInverseSurface(), MaterialTheme.INSTANCE.getColorScheme(startRestartGroup, MaterialTheme.$stable).getInverseOnSurface(), 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-1892670088, true, new Function2() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda30
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return WorkbenchAppKt.WorkbenchContent$lambda$89$lambda$88(str3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, startRestartGroup, 54), startRestartGroup, 12582912, 112);
                startRestartGroup = startRestartGroup;
            } else {
                str2 = "CC(remember):WorkbenchApp.kt#9igjgp";
                i3 = 54;
                z3 = true;
                i4 = 0;
                startRestartGroup.startReplaceGroup(-2111909932);
            }
            startRestartGroup.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            startRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            if (workbenchState.getRoute() == Route.LOGIN || workbenchState.getRoute() == Route.MEMBERSHIP) {
                startRestartGroup.startReplaceGroup(-1965749650);
            } else {
                startRestartGroup.startReplaceGroup(-1032858152);
                ComposerKt.sourceInformation(startRestartGroup, "189@12012L36");
                EditorSheetsKt.WorkbenchSheets(workbenchState, function02, startRestartGroup, (i5 & 14) | ((i5 >> 9) & 112), i4);
            }
            startRestartGroup.endReplaceGroup();
            int i6 = i5 & 14;
            MotionUiKt.MotionPanels(workbenchState, startRestartGroup, i6);
            TemplateSaveTarget templateSaveTarget = workbenchState.getTemplateSaveTarget();
            if (templateSaveTarget == null) {
                startRestartGroup.startReplaceGroup(-1953706306);
                startRestartGroup.endReplaceGroup();
            } else {
                startRestartGroup.startReplaceGroup(-1953706305);
                ComposerKt.sourceInformation(startRestartGroup, "");
                startRestartGroup.startMovableGroup(2055459020, templateSaveTarget);
                ComposerKt.sourceInformation(startRestartGroup, "192@12175L33");
                TemplateSaveDialogKt.TemplateSaveDialog(workbenchState, templateSaveTarget, startRestartGroup, i6);
                startRestartGroup.endMovableGroup();
                Unit unit = Unit.INSTANCE;
                startRestartGroup.endReplaceGroup();
                Unit unit2 = Unit.INSTANCE;
            }
            CreationMode templateManagerMode = workbenchState.getTemplateManagerMode();
            if (templateManagerMode == null) {
                startRestartGroup.startReplaceGroup(-1953596721);
                startRestartGroup.endReplaceGroup();
            } else {
                startRestartGroup.startReplaceGroup(-1953596720);
                ComposerKt.sourceInformation(startRestartGroup, "*195@12270L34");
                TemplateManagerDialogKt.TemplateManagerDialog(workbenchState, templateManagerMode, startRestartGroup, i6);
                Unit unit3 = Unit.INSTANCE;
                startRestartGroup.endReplaceGroup();
                Unit unit4 = Unit.INSTANCE;
            }
            CreationMode templateNewMode = workbenchState.getTemplateNewMode();
            if (templateNewMode == null) {
                startRestartGroup.startReplaceGroup(-1953507441);
                startRestartGroup.endReplaceGroup();
            } else {
                startRestartGroup.startReplaceGroup(-1953507440);
                ComposerKt.sourceInformation(startRestartGroup, "*198@12360L34");
                TemplateManagerDialogKt.TemplateNewNameDialog(workbenchState, templateNewMode, startRestartGroup, i6);
                Unit unit5 = Unit.INSTANCE;
                startRestartGroup.endReplaceGroup();
                Unit unit6 = Unit.INSTANCE;
            }
            if (workbenchState.getConfirmStop()) {
                startRestartGroup.startReplaceGroup(-1953408271);
                ComposerKt.sourceInformation(startRestartGroup, "201@12469L29,203@12614L68,204@12712L62,201@12438L365");
                long m8567getSurface0d7_KjU = CloudColors.INSTANCE.m8567getSurface0d7_KjU();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1032843535, str2);
                boolean changedInstance4 = startRestartGroup.changedInstance(workbenchState);
                Object rememberedValue6 = startRestartGroup.rememberedValue();
                if (changedInstance4 || rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue6 = new Function0() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda31
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return WorkbenchAppKt.WorkbenchContent$lambda$94$lambda$93(WorkbenchState.this);
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue6);
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                Composer composer3 = startRestartGroup;
                AndroidAlertDialog_androidKt.m2334AlertDialogOix01E0((Function0) rememberedValue6, ComposableLambdaKt.rememberComposableLambda(143954889, z3, new Function2() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda16
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return WorkbenchAppKt.WorkbenchContent$lambda$97(WorkbenchState.this, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, startRestartGroup, i3), null, ComposableLambdaKt.rememberComposableLambda(234015179, z3, new Function2() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda17
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return WorkbenchAppKt.WorkbenchContent$lambda$100(WorkbenchState.this, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, startRestartGroup, i3), ComposableSingletons$WorkbenchAppKt.INSTANCE.m8606getLambda$1868438324$app(), ComposableSingletons$WorkbenchAppKt.INSTANCE.getLambda$324075469$app(), null, null, m8567getSurface0d7_KjU, 0L, 0L, 0L, 0.0f, null, composer3, 100887600, 0, 16068);
                startRestartGroup = composer3;
                startRestartGroup.endReplaceGroup();
            } else {
                startRestartGroup.startReplaceGroup(-1953016369);
                ComposerKt.sourceInformation(startRestartGroup, "");
                Information information = workbenchState.getInformation();
                String snackbar = workbenchState.getSnackbar();
                if (resultNotice != null && !resultNotice.getTemporary()) {
                    startRestartGroup.startReplaceGroup(-1032822522);
                    ComposerKt.sourceInformation(startRestartGroup, "211@13199L38,211@13123L114");
                    String title = resultNotice.getTitle();
                    String message = resultNotice.getMessage();
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1032820166, str2);
                    boolean changedInstance5 = startRestartGroup.changedInstance(motionController);
                    Object rememberedValue7 = startRestartGroup.rememberedValue();
                    if (changedInstance5 || rememberedValue7 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue7 = new Function0() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda18
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return WorkbenchAppKt.WorkbenchContent$lambda$102$lambda$101(MotionController.this);
                            }
                        };
                        startRestartGroup.updateRememberedValue(rememberedValue7);
                    }
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    WorkbenchNoticeDialog(title, message, "motion_result_dialog", (Function0) rememberedValue7, startRestartGroup, KyberEngine.KyberPolyBytes, 0);
                    startRestartGroup.endReplaceGroup();
                } else if (information != null) {
                    startRestartGroup.startReplaceGroup(-1032817984);
                    ComposerKt.sourceInformation(startRestartGroup, "212@13314L28,212@13266L76");
                    String title2 = information.getTitle();
                    String message2 = information.getMessage();
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1032816496, str2);
                    boolean changedInstance6 = startRestartGroup.changedInstance(workbenchState);
                    Object rememberedValue8 = startRestartGroup.rememberedValue();
                    if (changedInstance6 || rememberedValue8 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue8 = new Function0() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda19
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return WorkbenchAppKt.WorkbenchContent$lambda$104$lambda$103(WorkbenchState.this);
                            }
                        };
                        startRestartGroup.updateRememberedValue(rememberedValue8);
                    }
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    WorkbenchNoticeDialog(title2, message2, null, (Function0) rememberedValue8, startRestartGroup, 0, 4);
                    startRestartGroup.endReplaceGroup();
                } else {
                    if (snackbar != null) {
                        startRestartGroup.startReplaceGroup(-1032814509);
                        ComposerKt.sourceInformation(startRestartGroup, "213@13413L25,213@13375L63");
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1032813331, str2);
                        boolean changedInstance7 = startRestartGroup.changedInstance(workbenchState);
                        Object rememberedValue9 = startRestartGroup.rememberedValue();
                        if (changedInstance7 || rememberedValue9 == Composer.INSTANCE.getEmpty()) {
                            rememberedValue9 = new Function0() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda20
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return WorkbenchAppKt.WorkbenchContent$lambda$106$lambda$105(WorkbenchState.this);
                                }
                            };
                            startRestartGroup.updateRememberedValue(rememberedValue9);
                        }
                        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                        WorkbenchNoticeDialog("提示", snackbar, null, (Function0) rememberedValue9, startRestartGroup, 6, 4);
                    } else {
                        startRestartGroup.startReplaceGroup(-1965749650);
                    }
                    startRestartGroup.endReplaceGroup();
                }
                startRestartGroup.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        scopeUpdateScope = startRestartGroup.endRestartGroup();
        if (scopeUpdateScope != null) {
            function2 = new Function2() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda21
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return WorkbenchAppKt.WorkbenchContent$lambda$107(WorkbenchState.this, loginState, function0, z, function02, z2, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            };
            scopeUpdateScope.updateScope(function2);
        }
    }

    static final DisposableEffectResult WorkbenchContent$lambda$48$lambda$47(final View view, boolean z, DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        final boolean keepScreenOn = view.getKeepScreenOn();
        view.setKeepScreenOn(z);
        return new DisposableEffectResult() { // from class: com.example.xie.workbench.WorkbenchAppKt$WorkbenchContent$lambda$48$lambda$47$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
                view.setKeepScreenOn(keepScreenOn);
            }
        };
    }

    static final Unit WorkbenchContent$lambda$52$lambda$51$lambda$50$lambda$49(WorkbenchState workbenchState) {
        workbenchState.retryLocalSave();
        return Unit.INSTANCE;
    }

    static final Unit WorkbenchContent$lambda$55$lambda$54(WorkbenchState workbenchState) {
        workbenchState.back();
        return Unit.INSTANCE;
    }

    /* renamed from: WorkbenchContent$lambda$89$lambda$61$lambda$60$lambda$59$lambda$57$lambda$56 */
    static final Unit m232xea6d714d(WorkbenchState workbenchState) {
        if (workbenchState.getStorageError() != null) {
            workbenchState.retryLocalSave();
        } else {
            workbenchState.acknowledgeStorageWarning();
        }
        return Unit.INSTANCE;
    }

    /* renamed from: WorkbenchContent$lambda$89$lambda$61$lambda$60$lambda$59$lambda$58 */
    static final Unit m233x46007414(WorkbenchState workbenchState, RowScope TextButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
        ComposerKt.sourceInformation(composer, "C117@6914L55:WorkbenchApp.kt#o00eoc");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(737905295, i, -1, "com.example.xie.workbench.WorkbenchContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (WorkbenchApp.kt:117)");
            }
            LocalizedUiKt.m8673UiTextIbK3jfQ(workbenchState.getStorageError() != null ? "重试保存" : "知道了", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit WorkbenchContent$lambda$89$lambda$70(WorkbenchState workbenchState, final MotionController motionController, final Function0 function0, boolean z, Composer composer, int i) {
        int i2;
        Composer composer2 = composer;
        ComposerKt.sourceInformation(composer2, "C124@7123L1018:WorkbenchApp.kt#o00eoc");
        if (composer2.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(366357001, i, -1, "com.example.xie.workbench.WorkbenchContent.<anonymous>.<anonymous> (WorkbenchApp.kt:124)");
            }
            ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer2, 0);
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
            Updater.m4644setimpl(m4636constructorimpl, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(m4636constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(m4636constructorimpl, Integer.valueOf(hashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(m4636constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(m4636constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer2, -1588191067, "C:WorkbenchApp.kt#o00eoc");
            if (workbenchState.getRoute() == Route.MACHINE || motionController == null || !motionController.getCanStop()) {
                i2 = -1595316945;
                composer2.startReplaceGroup(-1595316945);
            } else {
                composer2.startReplaceGroup(-51230223);
                ComposerKt.sourceInformation(composer2, "125@7212L798");
                Modifier m1448paddingVpY3zN4 = PaddingKt.m1448paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), C0747Dp.m8149constructorimpl(18.0f), C0747Dp.m8149constructorimpl(6.0f));
                Arrangement.HorizontalOrVertical m1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C0747Dp.m8149constructorimpl(10.0f));
                ComposerKt.sourceInformationMarkerStart(composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(m1317spacedBy0680j_4, Alignment.INSTANCE.getTop(), composer2, 6);
                ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer2, m1448paddingVpY3zN4);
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
                Updater.m4644setimpl(m4636constructorimpl2, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4644setimpl(m4636constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4640initimpl(m4636constructorimpl2, Integer.valueOf(hashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4642reconcileimpl(m4636constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4644setimpl(m4636constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer2, -524246697, "C126@7506L74,126@7356L224,127@7687L28,127@7605L110:WorkbenchApp.kt#o00eoc");
                String pauseActionLabel = motionController.getPauseActionLabel();
                Modifier testTag = TestTagKt.testTag(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), "fixed_motion_pause");
                boolean z2 = motionController.getCanPause() || motionController.getCanResume();
                ComposerKt.sourceInformationMarkerStart(composer2, -155454274, "CC(remember):WorkbenchApp.kt#9igjgp");
                boolean changedInstance = composer2.changedInstance(motionController);
                Object rememberedValue = composer2.rememberedValue();
                if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function0() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda32
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return WorkbenchAppKt.m234x4f6d2548(MotionController.this);
                        }
                    };
                    composer2.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                i2 = -1595316945;
                ComponentsKt.SecondaryButton(pauseActionLabel, testTag, false, z2, (Function0) rememberedValue, composer2, 0, 4);
                Modifier testTag2 = TestTagKt.testTag(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), "fixed_motion_stop");
                ComposerKt.sourceInformationMarkerStart(composer2, -155448528, "CC(remember):WorkbenchApp.kt#9igjgp");
                boolean changedInstance2 = composer2.changedInstance(motionController);
                Object rememberedValue2 = composer2.rememberedValue();
                if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue2 = new Function0() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda34
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return WorkbenchAppKt.m235x79368acc(MotionController.this);
                        }
                    };
                    composer2.updateRememberedValue(rememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComponentsKt.SecondaryButton("停止", testTag2, true, false, (Function0) rememberedValue2, composer2, 390, 8);
                if (function0 != null) {
                    composer2.startReplaceGroup(-155445775);
                    ComposerKt.sourceInformation(composer2, "129@7967L21,128@7767L221");
                    String str = z ? "准备中…" : "后台运行";
                    Modifier testTag3 = TestTagKt.testTag(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), "fixed_motion_background");
                    boolean z3 = motionController.getCanRunInBackground() && !z;
                    ComposerKt.sourceInformationMarkerStart(composer2, -155439575, "CC(remember):WorkbenchApp.kt#9igjgp");
                    boolean changed = composer2.changed(function0);
                    Object rememberedValue3 = composer2.rememberedValue();
                    if (changed || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue3 = new Function0() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda35
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return WorkbenchAppKt.m236xa2fff050(Function0.this);
                            }
                        };
                        composer2.updateRememberedValue(rememberedValue3);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComponentsKt.SecondaryButton(str, testTag3, false, z3, (Function0) rememberedValue3, composer, 0, 4);
                    composer2 = composer;
                } else {
                    composer2.startReplaceGroup(-531564434);
                }
                composer2.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
            }
            composer2.endReplaceGroup();
            if (workbenchState.getRoute().isRoot()) {
                composer2.startReplaceGroup(-1587325207);
                ComposerKt.sourceInformation(composer2, "132@8075L26");
                WorkbenchNavigation(workbenchState, null, composer2, 0, 2);
            } else {
                composer2.startReplaceGroup(i2);
            }
            composer2.endReplaceGroup();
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

    /* renamed from: WorkbenchContent$lambda$89$lambda$70$lambda$69$lambda$68$lambda$63$lambda$62 */
    static final Unit m234x4f6d2548(MotionController motionController) {
        if (motionController.getCanResume()) {
            motionController.resume();
        } else {
            motionController.pause();
        }
        return Unit.INSTANCE;
    }

    /* renamed from: WorkbenchContent$lambda$89$lambda$70$lambda$69$lambda$68$lambda$65$lambda$64 */
    static final Unit m235x79368acc(MotionController motionController) {
        motionController.stopWriting();
        return Unit.INSTANCE;
    }

    /* renamed from: WorkbenchContent$lambda$89$lambda$70$lambda$69$lambda$68$lambda$67$lambda$66 */
    static final Unit m236xa2fff050(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    static final Unit WorkbenchContent$lambda$89$lambda$85(final WorkbenchState workbenchState, SaveableStateHolder saveableStateHolder, final Function0 function0, final LoginState loginState, PaddingValues insets, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(insets, "insets");
        ComposerKt.sourceInformation(composer, "CN(insets)138@8251L3076:WorkbenchApp.kt#o00eoc");
        if ((i & 6) == 0) {
            i |= composer.changed(insets) ? 4 : 2;
        }
        if (!composer.shouldExecute((i & 19) != 18, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-912294401, i, -1, "com.example.xie.workbench.WorkbenchContent.<anonymous>.<anonymous> (WorkbenchApp.kt:138)");
            }
            Modifier testTag = TestTagKt.testTag(WindowInsetsPadding_androidKt.imePadding(WindowInsetsPaddingKt.consumeWindowInsets(PaddingKt.padding(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), insets), insets)), "screen_" + workbenchState.getRoute().name());
            ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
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
            Updater.m4644setimpl(m4636constructorimpl, maybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(m4636constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(m4636constructorimpl, Integer.valueOf(hashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(m4636constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(m4636constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 1438870229, "C140@8552L2610:WorkbenchApp.kt#o00eoc");
            String name = workbenchState.getRoute() == Route.HOME ? "creation_" + workbenchState.currentMode().name() : workbenchState.getRoute().name();
            ComposableLambda rememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(179990918, true, new Function2() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return WorkbenchAppKt.WorkbenchContent$lambda$89$lambda$85$lambda$84$lambda$83(WorkbenchState.this, function0, loginState, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54);
            if (workbenchState.getRoute().isOperationDemo()) {
                composer.startReplaceGroup(1430453821);
                ComposerKt.sourceInformation(composer, "");
                composer.startMovableGroup(1570523171, workbenchState.getRoute());
                ComposerKt.sourceInformation(composer, "175@11231L9");
                rememberComposableLambda.invoke(composer, 6);
                composer.endMovableGroup();
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(1570525164);
                ComposerKt.sourceInformation(composer, "176@11274L39");
                saveableStateHolder.SaveableStateProvider(name, rememberComposableLambda, composer, 48);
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

    static final Unit WorkbenchContent$lambda$89$lambda$85$lambda$84$lambda$83(WorkbenchState workbenchState, Function0 function0, LoginState loginState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C:WorkbenchApp.kt#o00eoc");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(179990918, i, -1, "com.example.xie.workbench.WorkbenchContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (WorkbenchApp.kt:141)");
            }
            switch (WhenMappings.$EnumSwitchMapping$0[workbenchState.getRoute().ordinal()]) {
                case 1:
                    composer.startReplaceGroup(1172582990);
                    ComposerKt.sourceInformation(composer, "142@8633L40");
                    EditorScreensKt.EditorScreen(workbenchState, workbenchState.currentMode(), null, composer, 0, 4);
                    composer.endReplaceGroup();
                    break;
                case 2:
                    composer.startReplaceGroup(1172585594);
                    ComposerKt.sourceInformation(composer, "143@8715L20");
                    MachineScreenKt.MachineScreen(workbenchState, composer, 0);
                    composer.endReplaceGroup();
                    break;
                case 3:
                    composer.startReplaceGroup(1172587512);
                    ComposerKt.sourceInformation(composer, "144@8775L18");
                    MainScreensKt.TasksScreen(workbenchState, composer, 0);
                    composer.endReplaceGroup();
                    break;
                case 4:
                    composer.startReplaceGroup(1172589434);
                    ComposerKt.sourceInformation(composer, "145@8835L20");
                    MainScreensKt.DevicesScreen(workbenchState, composer, 0);
                    composer.endReplaceGroup();
                    break;
                case 5:
                    composer.startReplaceGroup(1172591418);
                    ComposerKt.sourceInformation(composer, "146@8897L20");
                    MainScreensKt.AccountScreen(workbenchState, composer, 0);
                    composer.endReplaceGroup();
                    break;
                case 6:
                case 7:
                case 8:
                case 9:
                case 10:
                    composer.startReplaceGroup(1172595054);
                    ComposerKt.sourceInformation(composer, "147@9010L40");
                    EditorScreensKt.EditorScreen(workbenchState, workbenchState.currentMode(), null, composer, 0, 4);
                    composer.endReplaceGroup();
                    break;
                case 11:
                    composer.startReplaceGroup(1172597526);
                    ComposerKt.sourceInformation(composer, "148@9088L16");
                    TaskScreensKt.RunScreen(workbenchState, composer, 0);
                    composer.endReplaceGroup();
                    break;
                case 12:
                    composer.startReplaceGroup(1172599419);
                    ComposerKt.sourceInformation(composer, "149@9147L21");
                    TaskScreensKt.CompleteScreen(workbenchState, composer, 0);
                    composer.endReplaceGroup();
                    break;
                case 13:
                    composer.startReplaceGroup(1172601631);
                    ComposerKt.sourceInformation(composer, "150@9216L25");
                    MainScreensKt.DeviceDetailScreen(workbenchState, composer, 0);
                    composer.endReplaceGroup();
                    break;
                case 14:
                case 15:
                case 16:
                case 17:
                case 18:
                    composer.startReplaceGroup(1172605761);
                    ComposerKt.sourceInformation(composer, "151@9345L27");
                    DeviceSettingsScreensKt.DeviceSettingsScreen(workbenchState, composer, 0);
                    composer.endReplaceGroup();
                    break;
                case 19:
                    composer.startReplaceGroup(1172607909);
                    ComposerKt.sourceInformation(composer, "152@9412L31");
                    DeviceSettingsScreensKt.FontsScreen(workbenchState, function0, composer, 0, 0);
                    composer.endReplaceGroup();
                    break;
                case 20:
                    composer.startReplaceGroup(1172610267);
                    ComposerKt.sourceInformation(composer, "153@9486L21");
                    LanguageScreenKt.LanguageScreen(workbenchState, composer, 0);
                    composer.endReplaceGroup();
                    break;
                case 21:
                    composer.startReplaceGroup(1172612224);
                    ComposerKt.sourceInformation(composer, "154@9547L26");
                    BoardSettingsScreenKt.BoardSettingsScreen(workbenchState, composer, 0);
                    composer.endReplaceGroup();
                    break;
                case 22:
                    composer.startReplaceGroup(1172614340);
                    ComposerKt.sourceInformation(composer, "155@9613L30");
                    LoginScreenKt.LoginScreen(workbenchState, loginState, composer, 0);
                    composer.endReplaceGroup();
                    break;
                case 23:
                    composer.startReplaceGroup(1172616733);
                    ComposerKt.sourceInformation(composer, "156@9688L23");
                    AccountScreensKt.MembershipScreen(workbenchState, composer, 0);
                    composer.endReplaceGroup();
                    break;
                case 24:
                    composer.startReplaceGroup(1172618711);
                    ComposerKt.sourceInformation(composer, "157@9750L17");
                    TaskScreensKt.LogsScreen(workbenchState, composer, 0);
                    composer.endReplaceGroup();
                    break;
                case 25:
                    composer.startReplaceGroup(1172620733);
                    ComposerKt.sourceInformation(composer, "158@9813L23");
                    SessionLogScreenKt.SessionLogScreen(workbenchState, composer, 0);
                    composer.endReplaceGroup();
                    break;
                case 26:
                    composer.startReplaceGroup(1172622720);
                    ComposerKt.sourceInformation(composer, "159@9875L26");
                    AccountScreensKt.OperationDemoScreen(workbenchState, composer, 0);
                    composer.endReplaceGroup();
                    break;
                case 27:
                    composer.startReplaceGroup(1172624945);
                    ComposerKt.sourceInformation(composer, "160@9943L75");
                    CustomerSupportChat customerSupport = workbenchState.getCustomerSupport();
                    AuthenticationState authentication = workbenchState.getAuthentication();
                    CustomerSupportScreenKt.CustomerSupportScreen(customerSupport, authentication != null ? authentication.getProfile() : null, composer, 0, 0);
                    composer.endReplaceGroup();
                    break;
                case 28:
                    composer.startReplaceGroup(1172628719);
                    ComposerKt.sourceInformation(composer, "161@10091L11,161@10062L41");
                    ComposerKt.sourceInformationMarkerStart(composer, 1172629617, "CC(remember):WorkbenchApp.kt#9igjgp");
                    boolean changedInstance = composer.changedInstance(workbenchState);
                    WorkbenchAppKt$WorkbenchContent$6$3$1$content$1$1$1 rememberedValue = composer.rememberedValue();
                    if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                        rememberedValue = new WorkbenchAppKt$WorkbenchContent$6$3$1$content$1$1$1(workbenchState);
                        composer.updateRememberedValue(rememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    NoteOperationDemoKt.NoteOperationDemo((Function0) ((KFunction) rememberedValue), composer, 0);
                    composer.endReplaceGroup();
                    break;
                case 29:
                    composer.startReplaceGroup(1172631458);
                    ComposerKt.sourceInformation(composer, "162@10195L11,162@10147L60");
                    CreationMode creationMode = CreationMode.GRID;
                    ComposerKt.sourceInformationMarkerStart(composer, 1172632945, "CC(remember):WorkbenchApp.kt#9igjgp");
                    boolean changedInstance2 = composer.changedInstance(workbenchState);
                    WorkbenchAppKt$WorkbenchContent$6$3$1$content$1$2$1 rememberedValue2 = composer.rememberedValue();
                    if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue2 = new WorkbenchAppKt$WorkbenchContent$6$3$1$content$1$2$1(workbenchState);
                        composer.updateRememberedValue(rememberedValue2);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    NoteOperationDemoKt.TextOperationDemo(creationMode, (Function0) ((KFunction) rememberedValue2), composer, 6);
                    composer.endReplaceGroup();
                    break;
                case 30:
                    composer.startReplaceGroup(1172634833);
                    ComposerKt.sourceInformation(composer, "163@10284L11,163@10253L43");
                    ComposerKt.sourceInformationMarkerStart(composer, 1172635793, "CC(remember):WorkbenchApp.kt#9igjgp");
                    boolean changedInstance3 = composer.changedInstance(workbenchState);
                    WorkbenchAppKt$WorkbenchContent$6$3$1$content$1$3$1 rememberedValue3 = composer.rememberedValue();
                    if (changedInstance3 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue3 = new WorkbenchAppKt$WorkbenchContent$6$3$1$content$1$3$1(workbenchState);
                        composer.updateRememberedValue(rememberedValue3);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    NoteOperationDemoKt.LessonOperationDemo((Function0) ((KFunction) rememberedValue3), composer, 0);
                    composer.endReplaceGroup();
                    break;
                case 31:
                    composer.startReplaceGroup(1172637648);
                    ComposerKt.sourceInformation(composer, "164@10371L11,164@10341L42");
                    ComposerKt.sourceInformationMarkerStart(composer, 1172638577, "CC(remember):WorkbenchApp.kt#9igjgp");
                    boolean changedInstance4 = composer.changedInstance(workbenchState);
                    WorkbenchAppKt$WorkbenchContent$6$3$1$content$1$4$1 rememberedValue4 = composer.rememberedValue();
                    if (changedInstance4 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue4 = new WorkbenchAppKt$WorkbenchContent$6$3$1$content$1$4$1(workbenchState);
                        composer.updateRememberedValue(rememberedValue4);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    NoteOperationDemoKt.TableOperationDemo((Function0) ((KFunction) rememberedValue4), composer, 0);
                    composer.endReplaceGroup();
                    break;
                case 32:
                    composer.startReplaceGroup(1172640498);
                    ComposerKt.sourceInformation(composer, "165@10462L11,165@10430L44");
                    ComposerKt.sourceInformationMarkerStart(composer, 1172641489, "CC(remember):WorkbenchApp.kt#9igjgp");
                    boolean changedInstance5 = composer.changedInstance(workbenchState);
                    WorkbenchAppKt$WorkbenchContent$6$3$1$content$1$5$1 rememberedValue5 = composer.rememberedValue();
                    if (changedInstance5 || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue5 = new WorkbenchAppKt$WorkbenchContent$6$3$1$content$1$5$1(workbenchState);
                        composer.updateRememberedValue(rememberedValue5);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    FondantOperationDemoKt.FondantOperationDemo((Function0) ((KFunction) rememberedValue5), composer, 0);
                    composer.endReplaceGroup();
                    break;
                case 33:
                    composer.startReplaceGroup(1172643443);
                    ComposerKt.sourceInformation(composer, "166@10555L11,166@10522L45");
                    ComposerKt.sourceInformationMarkerStart(composer, 1172644465, "CC(remember):WorkbenchApp.kt#9igjgp");
                    boolean changedInstance6 = composer.changedInstance(workbenchState);
                    WorkbenchAppKt$WorkbenchContent$6$3$1$content$1$6$1 rememberedValue6 = composer.rememberedValue();
                    if (changedInstance6 || rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue6 = new WorkbenchAppKt$WorkbenchContent$6$3$1$content$1$6$1(workbenchState);
                        composer.updateRememberedValue(rememberedValue6);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    SoftwareOperationDemoKt.SoftwareOperationDemo((Function0) ((KFunction) rememberedValue6), composer, 0);
                    composer.endReplaceGroup();
                    break;
                case 34:
                    composer.startReplaceGroup(1172646320);
                    ComposerKt.sourceInformation(composer, "167@10642L11,167@10612L42");
                    ComposerKt.sourceInformationMarkerStart(composer, 1172647249, "CC(remember):WorkbenchApp.kt#9igjgp");
                    boolean changedInstance7 = composer.changedInstance(workbenchState);
                    WorkbenchAppKt$WorkbenchContent$6$3$1$content$1$7$1 rememberedValue7 = composer.rememberedValue();
                    if (changedInstance7 || rememberedValue7 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue7 = new WorkbenchAppKt$WorkbenchContent$6$3$1$content$1$7$1(workbenchState);
                        composer.updateRememberedValue(rememberedValue7);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    SpeedOperationDemoKt.SpeedOperationDemo((Function0) ((KFunction) rememberedValue7), composer, 0);
                    composer.endReplaceGroup();
                    break;
                case 35:
                    composer.startReplaceGroup(1172649236);
                    ComposerKt.sourceInformation(composer, "168@10737L11,168@10703L46");
                    ComposerKt.sourceInformationMarkerStart(composer, 1172650289, "CC(remember):WorkbenchApp.kt#9igjgp");
                    boolean changedInstance8 = composer.changedInstance(workbenchState);
                    WorkbenchAppKt$WorkbenchContent$6$3$1$content$1$8$1 rememberedValue8 = composer.rememberedValue();
                    if (changedInstance8 || rememberedValue8 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue8 = new WorkbenchAppKt$WorkbenchContent$6$3$1$content$1$8$1(workbenchState);
                        composer.updateRememberedValue(rememberedValue8);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    CharacterOperationDemoKt.CharacterOperationDemo((Function0) ((KFunction) rememberedValue8), composer, 0);
                    composer.endReplaceGroup();
                    break;
                case 36:
                    composer.startReplaceGroup(1172652111);
                    ComposerKt.sourceInformation(composer, "169@10822L11,169@10793L41");
                    ComposerKt.sourceInformationMarkerStart(composer, 1172653009, "CC(remember):WorkbenchApp.kt#9igjgp");
                    boolean changedInstance9 = composer.changedInstance(workbenchState);
                    WorkbenchAppKt$WorkbenchContent$6$3$1$content$1$9$1 rememberedValue9 = composer.rememberedValue();
                    if (changedInstance9 || rememberedValue9 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue9 = new WorkbenchAppKt$WorkbenchContent$6$3$1$content$1$9$1(workbenchState);
                        composer.updateRememberedValue(rememberedValue9);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ModeOperationDemoKt.ModeOperationDemo((Function0) ((KFunction) rememberedValue9), composer, 0);
                    composer.endReplaceGroup();
                    break;
                case 37:
                    composer.startReplaceGroup(1172655029);
                    ComposerKt.sourceInformation(composer, "170@10919L11,170@10884L47");
                    ComposerKt.sourceInformationMarkerStart(composer, 1172656113, "CC(remember):WorkbenchApp.kt#9igjgp");
                    boolean changedInstance10 = composer.changedInstance(workbenchState);
                    WorkbenchAppKt$WorkbenchContent$6$3$1$content$1$10$1 rememberedValue10 = composer.rememberedValue();
                    if (changedInstance10 || rememberedValue10 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue10 = new WorkbenchAppKt$WorkbenchContent$6$3$1$content$1$10$1(workbenchState);
                        composer.updateRememberedValue(rememberedValue10);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    CoordinateOperationDemoKt.CoordinateOperationDemo((Function0) ((KFunction) rememberedValue10), composer, 0);
                    composer.endReplaceGroup();
                    break;
                case 38:
                    composer.startReplaceGroup(1172658198);
                    ComposerKt.sourceInformation(composer, "171@11019L11,171@10983L48");
                    ComposerKt.sourceInformationMarkerStart(composer, 1172659313, "CC(remember):WorkbenchApp.kt#9igjgp");
                    boolean changedInstance11 = composer.changedInstance(workbenchState);
                    WorkbenchAppKt$WorkbenchContent$6$3$1$content$1$11$1 rememberedValue11 = composer.rememberedValue();
                    if (changedInstance11 || rememberedValue11 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue11 = new WorkbenchAppKt$WorkbenchContent$6$3$1$content$1$11$1(workbenchState);
                        composer.updateRememberedValue(rememberedValue11);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    FontManagerOperationDemoKt.FontManagerOperationDemo((Function0) ((KFunction) rememberedValue11), composer, 0);
                    composer.endReplaceGroup();
                    break;
                case 39:
                    composer.startReplaceGroup(1172661234);
                    ComposerKt.sourceInformation(composer, "172@11110L11,172@11078L44");
                    ComposerKt.sourceInformationMarkerStart(composer, 1172662225, "CC(remember):WorkbenchApp.kt#9igjgp");
                    boolean changedInstance12 = composer.changedInstance(workbenchState);
                    WorkbenchAppKt$WorkbenchContent$6$3$1$content$1$12$1 rememberedValue12 = composer.rememberedValue();
                    if (changedInstance12 || rememberedValue12 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue12 = new WorkbenchAppKt$WorkbenchContent$6$3$1$content$1$12$1(workbenchState);
                        composer.updateRememberedValue(rememberedValue12);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    MachineOperationDemoKt.MachineOperationDemo((Function0) ((KFunction) rememberedValue12), composer, 0);
                    composer.endReplaceGroup();
                    break;
                default:
                    composer.startReplaceGroup(1172583632);
                    composer.endReplaceGroup();
                    throw new NoWhenBranchMatchedException();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit WorkbenchContent$lambda$89$lambda$87$lambda$86(SemanticsPropertyReceiver semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        SemanticsPropertiesKt.m7386setLiveRegionhR3wRGc(semantics, LiveRegionMode.INSTANCE.m7360getPolite0phEisY());
        return Unit.INSTANCE;
    }

    static final Unit WorkbenchContent$lambda$89$lambda$88(String str, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C186@11859L10,185@11755L169:WorkbenchApp.kt#o00eoc");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1892670088, i, -1, "com.example.xie.workbench.WorkbenchContent.<anonymous>.<anonymous> (WorkbenchApp.kt:185)");
            }
            LocalizedUiKt.m8673UiTextIbK3jfQ(str, PaddingKt.m1448paddingVpY3zN4(Modifier.INSTANCE, C0747Dp.m8149constructorimpl(20.0f), C0747Dp.m8149constructorimpl(12.0f)), 0L, 0L, null, null, null, 0L, null, TextAlign.m8020boximpl(TextAlign.INSTANCE.m8027getCentere0LSkKk()), 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodyMedium(), false, composer, 48, 12582912, 65020);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit WorkbenchContent$lambda$94$lambda$93(WorkbenchState workbenchState) {
        workbenchState.setConfirmStop(false);
        return Unit.INSTANCE;
    }

    static final Unit WorkbenchContent$lambda$97(final WorkbenchState workbenchState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C203@12627L20,203@12616L64:WorkbenchApp.kt#o00eoc");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(143954889, i, -1, "com.example.xie.workbench.WorkbenchContent.<anonymous> (WorkbenchApp.kt:203)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, 901695293, "CC(remember):WorkbenchApp.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(workbenchState);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return WorkbenchAppKt.WorkbenchContent$lambda$97$lambda$96$lambda$95(WorkbenchState.this);
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonKt.TextButton((Function0) rememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$WorkbenchAppKt.INSTANCE.getLambda$1866356294$app(), composer, 805306368, Videoio.CAP_PROP_XI_DEBOUNCE_POL);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit WorkbenchContent$lambda$97$lambda$96$lambda$95(WorkbenchState workbenchState) {
        workbenchState.stopDemo();
        return Unit.INSTANCE;
    }

    static final Unit WorkbenchContent$lambda$100(final WorkbenchState workbenchState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C204@12725L29,204@12714L58:WorkbenchApp.kt#o00eoc");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(234015179, i, -1, "com.example.xie.workbench.WorkbenchContent.<anonymous> (WorkbenchApp.kt:204)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, 1550288072, "CC(remember):WorkbenchApp.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(workbenchState);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda14
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return WorkbenchAppKt.WorkbenchContent$lambda$100$lambda$99$lambda$98(WorkbenchState.this);
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonKt.TextButton((Function0) rememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$WorkbenchAppKt.INSTANCE.getLambda$1956416584$app(), composer, 805306368, Videoio.CAP_PROP_XI_DEBOUNCE_POL);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit WorkbenchContent$lambda$100$lambda$99$lambda$98(WorkbenchState workbenchState) {
        workbenchState.setConfirmStop(false);
        return Unit.INSTANCE;
    }

    static final Unit WorkbenchContent$lambda$102$lambda$101(MotionController motionController) {
        motionController.dismissResultNotice();
        return Unit.INSTANCE;
    }

    static final Unit WorkbenchContent$lambda$104$lambda$103(WorkbenchState workbenchState) {
        workbenchState.setInformation(null);
        return Unit.INSTANCE;
    }

    static final Unit WorkbenchContent$lambda$106$lambda$105(WorkbenchState workbenchState) {
        workbenchState.setSnackbar(null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:44:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x006b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final void WorkbenchNoticeDialog(final java.lang.String r28, final java.lang.String r29, java.lang.String r30, final kotlin.jvm.functions.Function0<kotlin.Unit> r31, androidx.compose.runtime.Composer r32, final int r33, final int r34) {
        /*
            Method dump skipped, instructions count: 280
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.WorkbenchAppKt.WorkbenchNoticeDialog(java.lang.String, java.lang.String, java.lang.String, kotlin.jvm.functions.Function0, androidx.compose.runtime.Composer, int, int):void");
    }

    static final Unit WorkbenchNoticeDialog$lambda$109(String str, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C221@13692L11:WorkbenchApp.kt#o00eoc");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(803123938, i, -1, "com.example.xie.workbench.WorkbenchNoticeDialog.<anonymous> (WorkbenchApp.kt:221)");
            }
            LocalizedUiKt.m8673UiTextIbK3jfQ(str, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit WorkbenchNoticeDialog$lambda$110(String str, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C222@13762L21,222@13724L87:WorkbenchApp.kt#o00eoc");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(530687651, i, -1, "com.example.xie.workbench.WorkbenchNoticeDialog.<anonymous> (WorkbenchApp.kt:222)");
            }
            LocalizedUiKt.m8673UiTextIbK3jfQ(str, TestTagKt.testTag(ScrollKt.verticalScroll$default(Modifier.INSTANCE, ScrollKt.rememberScrollState(0, composer, 0, 1), false, null, false, 14, null), "notice_message"), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composer, 0, 0, 262140);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit WorkbenchNoticeDialog$lambda$108(Function0 function0, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C223@13841L73:WorkbenchApp.kt#o00eoc");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1892869086, i, -1, "com.example.xie.workbench.WorkbenchNoticeDialog.<anonymous> (WorkbenchApp.kt:223)");
            }
            ButtonKt.TextButton(function0, TestTagKt.testTag(Modifier.INSTANCE, "dismiss_notice"), false, null, null, null, null, null, null, ComposableSingletons$WorkbenchAppKt.INSTANCE.getLambda$1034140699$app(), composer, 805306416, Videoio.CAP_PROP_XI_DEBOUNCE_T0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x031b  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0559  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0371  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void WorkbenchTopBar(final com.example.xie.workbench.WorkbenchState r33, androidx.compose.runtime.Composer r34, final int r35) {
        /*
            Method dump skipped, instructions count: 1391
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.WorkbenchAppKt.WorkbenchTopBar(com.example.xie.workbench.WorkbenchState, androidx.compose.runtime.Composer, int):void");
    }

    static final Unit WorkbenchTopBar$lambda$127$lambda$113$lambda$112(WorkbenchState workbenchState) {
        workbenchState.back();
        return Unit.INSTANCE;
    }

    static final Unit WorkbenchTopBar$lambda$127$lambda$116$lambda$115(WorkbenchState workbenchState) {
        SpeedSettingsScreenKt.showSpeedSettingsHelp(workbenchState);
        return Unit.INSTANCE;
    }

    static final Unit WorkbenchTopBar$lambda$127$lambda$118$lambda$117(WorkbenchState workbenchState) {
        DeviceSettingsScreensKt.showModeSettingsHelp(workbenchState);
        return Unit.INSTANCE;
    }

    static final Unit WorkbenchTopBar$lambda$127$lambda$120$lambda$119(WorkbenchState workbenchState) {
        DeviceSettingsScreensKt.showCharacterSettingsHelp(workbenchState);
        return Unit.INSTANCE;
    }

    static final Unit WorkbenchTopBar$lambda$127$lambda$122$lambda$121(WorkbenchState workbenchState) {
        DeviceSettingsScreensKt.showCoordinateSettingsHelp(workbenchState);
        return Unit.INSTANCE;
    }

    static final Unit WorkbenchTopBar$lambda$127$lambda$124$lambda$123(WorkbenchState workbenchState) {
        DeviceSettingsScreensKt.showSoftwareSettingsHelp(workbenchState);
        return Unit.INSTANCE;
    }

    static final Unit WorkbenchTopBar$lambda$127$lambda$126$lambda$125(WorkbenchState workbenchState) {
        workbenchState.navigate(Route.LOGS);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0190  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void WorkbenchNavigation(final com.example.xie.workbench.WorkbenchState r23, com.example.xie.workbench.Route r24, androidx.compose.runtime.Composer r25, final int r26, final int r27) {
        /*
            Method dump skipped, instructions count: 424
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.WorkbenchAppKt.WorkbenchNavigation(com.example.xie.workbench.WorkbenchState, com.example.xie.workbench.Route, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    static final Unit WorkbenchNavigation$lambda$135(List list, final Route route, float f, final WorkbenchState workbenchState, Composer composer, int i) {
        Route route2 = route;
        Composer composer2 = composer;
        ComposerKt.sourceInformation(composer2, "C256@16345L899:WorkbenchApp.kt#o00eoc");
        int i2 = 0;
        int i3 = 2;
        if (composer2.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-555484711, i, -1, "com.example.xie.workbench.WorkbenchNavigation.<anonymous> (WorkbenchApp.kt:256)");
            }
            Modifier m1448paddingVpY3zN4 = PaddingKt.m1448paddingVpY3zN4(Modifier.INSTANCE, C0747Dp.m8149constructorimpl(5.0f), C0747Dp.m8149constructorimpl(2.0f));
            ComposerKt.sourceInformationMarkerStart(composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composer2, 0);
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer2, m1448paddingVpY3zN4);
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
            ComposerKt.sourceInformationMarkerStart(composer2, -217711659, "C:WorkbenchApp.kt#o00eoc");
            composer2.startReplaceGroup(-1253948543);
            ComposerKt.sourceInformation(composer2, "*261@16989L21,262@17067L152,258@16544L25,259@16598L117,260@16745L135,258@16481L739");
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Triple triple = (Triple) it.next();
                final Route route3 = (Route) triple.component1();
                final String str = (String) triple.component2();
                final Glyph glyph = (Glyph) triple.component3();
                int i4 = route2 == route3 ? 1 : i2;
                RowScopeInstance rowScopeInstance2 = rowScopeInstance;
                Modifier noteDemoTarget = NoteDemoControlsKt.noteDemoTarget(TestTagKt.testTag(SizeKt.m1481heightInVpY3zN4$default(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), f, 0.0f, i3, null), "tab_" + route3.name()), str, composer2, i2);
                int i5 = i2;
                int i6 = i3;
                NavigationBarItemColors m2901colors69fazGs = NavigationBarItemDefaults.INSTANCE.m2901colors69fazGs(CloudColors.INSTANCE.m8550getBlue0d7_KjU(), CloudColors.INSTANCE.m8552getBlueStrong0d7_KjU(), CloudColors.INSTANCE.m8551getBlueSoft0d7_KjU(), 0L, CloudColors.INSTANCE.m8559getMuted0d7_KjU(), 0L, 0L, composer, (NavigationBarItemDefaults.$stable << 21) | 25014, 104);
                ComposerKt.sourceInformationMarkerStart(composer, 311357235, "CC(remember):WorkbenchApp.kt#9igjgp");
                boolean changedInstance = composer.changedInstance(workbenchState) | composer.changed(route3.ordinal());
                Object rememberedValue = composer.rememberedValue();
                if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function0() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda51
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return WorkbenchAppKt.m237x2ba59b90(WorkbenchState.this, route3);
                        }
                    };
                    composer.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                NavigationBarKt.NavigationBarItem(rowScopeInstance2, i4, (Function0) rememberedValue, ComposableLambdaKt.rememberComposableLambda(-1215001451, true, new Function2() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return WorkbenchAppKt.WorkbenchNavigation$lambda$135$lambda$134$lambda$133$lambda$131(Glyph.this, route3, route, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composer, 54), noteDemoTarget, false, ComposableLambdaKt.rememberComposableLambda(-114935848, true, new Function2() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return WorkbenchAppKt.WorkbenchNavigation$lambda$135$lambda$134$lambda$133$lambda$132(Route.this, str, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composer, 54), false, m2901colors69fazGs, null, composer, 1575942, 336);
                composer2 = composer;
                rowScopeInstance = rowScopeInstance2;
                route2 = route;
                i2 = i5;
                i3 = i6;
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
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* renamed from: WorkbenchNavigation$lambda$135$lambda$134$lambda$133$lambda$130$lambda$129 */
    static final Unit m237x2ba59b90(WorkbenchState workbenchState, Route route) {
        workbenchState.navigate(route);
        return Unit.INSTANCE;
    }

    static final Unit WorkbenchNavigation$lambda$135$lambda$134$lambda$133$lambda$131(Glyph glyph, Route route, Route route2, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C259@16600L113:WorkbenchApp.kt#o00eoc");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1215001451, i, -1, "com.example.xie.workbench.WorkbenchNavigation.<anonymous>.<anonymous>.<anonymous>.<anonymous> (WorkbenchApp.kt:259)");
            }
            ComponentsKt.m8572Symbolcf5BqRc(glyph, TestTagKt.testTag(Modifier.INSTANCE, "tab_icon_" + route.name()), route2 == route ? CloudColors.INSTANCE.m8550getBlue0d7_KjU() : CloudColors.INSTANCE.m8559getMuted0d7_KjU(), null, composer, 0, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit WorkbenchNavigation$lambda$135$lambda$134$lambda$133$lambda$132(Route route, String str, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C260@16826L10,260@16747L131:WorkbenchApp.kt#o00eoc");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-114935848, i, -1, "com.example.xie.workbench.WorkbenchNavigation.<anonymous>.<anonymous>.<anonymous>.<anonymous> (WorkbenchApp.kt:260)");
            }
            LocalizedUiKt.m8673UiTextIbK3jfQ(str, TestTagKt.testTag(Modifier.INSTANCE, "tab_label_" + route.name()), 0L, 0L, null, null, null, 0L, null, TextAlign.m8020boximpl(TextAlign.INSTANCE.m8027getCentere0LSkKk()), 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getLabelSmall(), false, composer, 0, 0, 196092);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit WorkbenchContent$lambda$89$lambda$61(final WorkbenchState workbenchState, Composer composer, int i) {
        Composer composer2 = composer;
        ComposerKt.sourceInformation(composer2, "C111@6226L839:WorkbenchApp.kt#o00eoc");
        if (!composer2.shouldExecute((i & 3) != 2, i & 1)) {
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1887935190, i, -1, "com.example.xie.workbench.WorkbenchContent.<anonymous>.<anonymous> (WorkbenchApp.kt:111)");
            }
            ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer2, 0);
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
            Updater.m4644setimpl(m4636constructorimpl, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(m4636constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(m4636constructorimpl, Integer.valueOf(hashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(m4636constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(m4636constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer2, 1196748855, "C:WorkbenchApp.kt#o00eoc");
            if (CollectionsKt.listOf((Object[]) new Route[]{Route.HOME, Route.LOGIN}).contains(workbenchState.getRoute())) {
                composer2.startReplaceGroup(1190518350);
            } else {
                composer2.startReplaceGroup(-1762509590);
                ComposerKt.sourceInformation(composer2, "112@6308L22");
                WorkbenchTopBar(workbenchState, composer2, 0);
            }
            composer2.endReplaceGroup();
            if (workbenchState.getRoute() == Route.LOGIN || (workbenchState.getStorageError() == null && workbenchState.getStorageWarning() == null)) {
                composer2.startReplaceGroup(1190518350);
            } else {
                composer2.startReplaceGroup(1196933366);
                ComposerKt.sourceInformation(composer2, "114@6473L552");
                Modifier m1449paddingVpY3zN4$default = PaddingKt.m1449paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null).then(workbenchState.getRoute() == Route.HOME ? WindowInsetsPadding_androidKt.statusBarsPadding(Modifier.INSTANCE) : Modifier.INSTANCE), C0747Dp.m8149constructorimpl(18.0f), 0.0f, 2, null);
                ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer2, 0);
                ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer2, m1449paddingVpY3zN4$default);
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
                Updater.m4644setimpl(m4636constructorimpl2, columnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4644setimpl(m4636constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4640initimpl(m4636constructorimpl2, Integer.valueOf(hashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4642reconcileimpl(m4636constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4644setimpl(m4636constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer2, 507940787, "C115@6643L68,116@6751L97,116@6880L119,116@6740L259:WorkbenchApp.kt#o00eoc");
                String storageError = workbenchState.getStorageError();
                if (storageError == null) {
                    storageError = workbenchState.getStorageWarning();
                    Intrinsics.checkNotNull(storageError);
                }
                ComponentsKt.Notice(storageError, null, true, composer2, KyberEngine.KyberPolyBytes, 2);
                ComposerKt.sourceInformationMarkerStart(composer2, 1540409037, "CC(remember):WorkbenchApp.kt#9igjgp");
                boolean changedInstance = composer2.changedInstance(workbenchState);
                Object rememberedValue = composer2.rememberedValue();
                if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function0() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return WorkbenchAppKt.m232xea6d714d(WorkbenchState.this);
                        }
                    };
                    composer2.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ButtonKt.TextButton((Function0) rememberedValue, null, !workbenchState.getStorageBusy(), null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(737905295, true, new Function3() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return WorkbenchAppKt.m233x46007414(WorkbenchState.this, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composer2, 54), composer, 805306368, 506);
                composer2 = composer;
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
            }
            composer2.endReplaceGroup();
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
        return Unit.INSTANCE;
    }
}
