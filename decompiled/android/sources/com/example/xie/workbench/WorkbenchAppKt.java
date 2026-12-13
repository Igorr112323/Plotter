package com.example.xie.workbench;

import android.view.View;
import androidx.activity.compose.BackHandlerKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.BorderStrokeKt;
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
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.AndroidAlertDialog_androidKt;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.IconButtonKt;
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
import androidx.compose.p000ui.unit.C1364Dp;
import androidx.compose.p000ui.unit.Density;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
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
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.runtime.saveable.SaveableStateHolder;
import androidx.compose.runtime.saveable.SaveableStateHolderKt;
import com.example.xie.p003ui.theme.CloudColors;
import com.example.xie.workbench.auth.AuthenticationState;
import com.example.xie.workbench.lesson.LessonCameraKt;
import com.example.xie.workbench.localization.LocalizedUiKt;
import com.example.xie.workbench.machine.MachineConnectionState;
import com.example.xie.workbench.machine.MotionController;
import com.example.xie.workbench.machine.MotionUiKt;
import com.example.xie.workbench.table.TableOpenSheetKt;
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
import kotlin.ranges.RangesKt;
import kotlin.reflect.KFunction;
import kotlinx.coroutines.CoroutineScope;
import org.bouncycastle.i18n.MessageBundle;
import org.bouncycastle.pqc.crypto.crystals.kyber.KyberEngine;
import org.opencv.videoio.Videoio;

/* JADX INFO: compiled from: WorkbenchApp.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u00002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\u001aK\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0007¢\u0006\u0002\u0010\u000b\u001aK\u0010\f\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\u0006\u0010\r\u001a\u00020\tH\u0003¢\u0006\u0002\u0010\u000e\u001a5\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u00112\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0003¢\u0006\u0002\u0010\u0015\u001a\u0015\u0010\u0016\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0001¢\u0006\u0002\u0010\u0017\u001a\u001f\u0010\u0018\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0019\u001a\u00020\u001aH\u0001¢\u0006\u0002\u0010\u001b¨\u0006\u001c²\u0006\f\u0010\u001d\u001a\u0004\u0018\u00010\u0011X\u008a\u008e\u0002²\u0006\f\u0010\u001e\u001a\u0004\u0018\u00010\u0011X\u008a\u008e\u0002²\u0006\n\u0010\u001f\u001a\u00020\tX\u008a\u008e\u0002²\u0006\n\u0010\r\u001a\u00020\tX\u008a\u008e\u0002²\u0006\n\u0010 \u001a\u00020\tX\u008a\u008e\u0002²\u0006\n\u0010!\u001a\u00020\tX\u008a\u008e\u0002²\u0006\n\u0010\"\u001a\u00020\tX\u008a\u008e\u0002"}, m444d2 = {"WorkbenchApp", "", "state", "Lcom/example/xie/workbench/WorkbenchState;", "loginState", "Lcom/example/xie/workbench/LoginState;", "onRunInBackground", "Lkotlin/Function0;", "backgroundStarting", "", "onImportFont", "(Lcom/example/xie/workbench/WorkbenchState;Lcom/example/xie/workbench/LoginState;Lkotlin/jvm/functions/Function0;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "WorkbenchContent", "restoringTable", "(Lcom/example/xie/workbench/WorkbenchState;Lcom/example/xie/workbench/LoginState;Lkotlin/jvm/functions/Function0;ZLkotlin/jvm/functions/Function0;ZLandroidx/compose/runtime/Composer;I)V", "WorkbenchNoticeDialog", MessageBundle.TITLE_ENTRY, "", "message", "tag", "onDismiss", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "WorkbenchTopBar", "(Lcom/example/xie/workbench/WorkbenchState;Landroidx/compose/runtime/Composer;I)V", "WorkbenchNavigation", "selectedRoute", "Lcom/example/xie/workbench/Route;", "(Lcom/example/xie/workbench/WorkbenchState;Lcom/example/xie/workbench/Route;Landroidx/compose/runtime/Composer;II)V", "app", "tableImportSheet", "tableImportSession", "tableImportTrial", "resumeLessonImport", "resumeLessonAppend", "importRestored"}, m445k = 2, m446mv = {2, 2, 0}, m448xi = 48)
public final class WorkbenchAppKt {

    /* JADX INFO: compiled from: WorkbenchApp.kt */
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

    static final Unit WorkbenchApp$lambda$42(WorkbenchState workbenchState, LoginState loginState, Function0 function0, boolean z, Function0 function1, int i, int i2, Composer composer, int i3) {
        WorkbenchApp(workbenchState, loginState, function0, z, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit WorkbenchContent$lambda$107(WorkbenchState workbenchState, LoginState loginState, Function0 function0, boolean z, Function0 function1, boolean z2, int i, Composer composer, int i2) {
        WorkbenchContent(workbenchState, loginState, function0, z, function1, z2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit WorkbenchContent$lambda$53(WorkbenchState workbenchState, LoginState loginState, Function0 function0, boolean z, Function0 function1, boolean z2, int i, Composer composer, int i2) {
        WorkbenchContent(workbenchState, loginState, function0, z, function1, z2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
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

    /* JADX WARN: Code duplicated, block: B:101:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:103:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:108:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:112:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:114:0x0204 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:115:0x0206  */
    /* JADX WARN: Code duplicated, block: B:118:0x0211  */
    /* JADX WARN: Code duplicated, block: B:122:0x0255  */
    /* JADX WARN: Code duplicated, block: B:126:0x0266  */
    /* JADX WARN: Code duplicated, block: B:129:0x0299  */
    /* JADX WARN: Code duplicated, block: B:132:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:135:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:137:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:138:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:140:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:141:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:145:0x0317  */
    /* JADX WARN: Code duplicated, block: B:149:0x0323  */
    /* JADX WARN: Code duplicated, block: B:152:0x0359  */
    /* JADX WARN: Code duplicated, block: B:154:0x0361  */
    /* JADX WARN: Code duplicated, block: B:157:0x0395  */
    /* JADX WARN: Code duplicated, block: B:159:0x039d  */
    /* JADX WARN: Code duplicated, block: B:162:0x03d5  */
    /* JADX WARN: Code duplicated, block: B:164:0x03dd  */
    /* JADX WARN: Code duplicated, block: B:167:0x0418  */
    /* JADX WARN: Code duplicated, block: B:168:0x041c  */
    /* JADX WARN: Code duplicated, block: B:171:0x0429  */
    /* JADX WARN: Code duplicated, block: B:173:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x0062  */
    /* JADX WARN: Code duplicated, block: B:35:0x0065  */
    /* JADX WARN: Code duplicated, block: B:37:0x0069  */
    /* JADX WARN: Code duplicated, block: B:39:0x0071  */
    /* JADX WARN: Code duplicated, block: B:40:0x0074  */
    /* JADX WARN: Code duplicated, block: B:45:0x007e  */
    /* JADX WARN: Code duplicated, block: B:46:0x0081  */
    /* JADX WARN: Code duplicated, block: B:48:0x0085  */
    /* JADX WARN: Code duplicated, block: B:50:0x008d  */
    /* JADX WARN: Code duplicated, block: B:51:0x0090  */
    /* JADX WARN: Code duplicated, block: B:56:0x009f  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:60:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:62:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:68:0x00cc A[PHI: r2 r3 r5 r10
      0x00cc: PHI (r2v28 int) = (r2v14 int), (r2v11 int), (r2v29 int) binds: [B:80:0x0106, B:66:0x00c8, B:67:0x00ca] A[DONT_GENERATE, DONT_INLINE]
      0x00cc: PHI (r3v46 com.example.xie.workbench.LoginState) = 
      (r3v5 com.example.xie.workbench.LoginState)
      (r3v2 com.example.xie.workbench.LoginState)
      (r3v2 com.example.xie.workbench.LoginState)
     binds: [B:80:0x0106, B:66:0x00c8, B:67:0x00ca] A[DONT_GENERATE, DONT_INLINE]
      0x00cc: PHI (r5v15 kotlin.jvm.functions.Function0<kotlin.Unit>) = 
      (r5v5 kotlin.jvm.functions.Function0<kotlin.Unit>)
      (r5v2 kotlin.jvm.functions.Function0<kotlin.Unit>)
      (r5v2 kotlin.jvm.functions.Function0<kotlin.Unit>)
     binds: [B:80:0x0106, B:66:0x00c8, B:67:0x00ca] A[DONT_GENERATE, DONT_INLINE]
      0x00cc: PHI (r10v16 boolean) = (r10v3 boolean), (r10v2 boolean), (r10v2 boolean) binds: [B:80:0x0106, B:66:0x00c8, B:67:0x00ca] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:70:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:72:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:74:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:77:0x0102  */
    /* JADX WARN: Code duplicated, block: B:79:0x0105  */
    /* JADX WARN: Code duplicated, block: B:81:0x0108  */
    /* JADX WARN: Code duplicated, block: B:83:0x011a  */
    /* JADX WARN: Code duplicated, block: B:87:0x0133  */
    /* JADX WARN: Code duplicated, block: B:90:0x014d  */
    /* JADX WARN: Code duplicated, block: B:93:0x0176  */
    /* JADX WARN: Code duplicated, block: B:96:0x019e  */
    /* JADX WARN: Code duplicated, block: B:99:0x01c1  */
    public static final void WorkbenchApp(final WorkbenchState state, LoginState loginState, Function0<Unit> function0, boolean z, Function0<Unit> function1, Composer composer, final int i, final int i2) {
        int i3;
        LoginState loginState2;
        Function0<Unit> function2;
        int i4;
        boolean z2;
        int i5;
        int i6;
        Function0<Unit> function3;
        int i7;
        boolean z3;
        final LoginState loginState3;
        final Function0<Unit> function4;
        final boolean z4;
        final Function0<Unit> function5;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Object objRememberedValue;
        Function0<Unit> function6;
        Function0<Unit> function7;
        Object objRememberedValue2;
        Object obj;
        Object objRememberedValue3;
        final MutableState mutableState;
        Object objRememberedValue4;
        final MutableState mutableState2;
        Object objRememberedValue5;
        MutableState mutableState3;
        boolean zChanged;
        Object objRememberedValue6;
        String strWorkbenchApp$lambda$6;
        String str;
        boolean zChanged2;
        Object objRememberedValue7;
        boolean z5;
        MutableState mutableState4;
        boolean zChanged3;
        WorkbenchAppKt$WorkbenchApp$3$1 workbenchAppKt$WorkbenchApp$3$1RememberedValue;
        final MutableState mutableState5;
        MutableState mutableState6;
        String str2;
        Object objRememberedValue8;
        final MutableState mutableState7;
        Object objRememberedValue9;
        final MutableState mutableState8;
        Object objRememberedValue10;
        String str3;
        boolean zChanged4;
        Object objRememberedValue11;
        MutableState mutableState9;
        boolean zChanged5;
        WorkbenchAppKt$WorkbenchApp$4$1 workbenchAppKt$WorkbenchApp$4$1RememberedValue;
        boolean zChanged6;
        Object objRememberedValue12;
        boolean zChanged7;
        Object objRememberedValue13;
        Intrinsics.checkNotNullParameter(state, "state");
        Composer composerStartRestartGroup = composer.startRestartGroup(-66589312);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(WorkbenchApp)N(state,loginState,onRunInBackground,backgroundStarting,onImportFont)32@1537L33,32@1520L50,33@1618L33,33@1601L50,34@1697L25,34@1680L42,35@1752L89,36@1868L92,37@2007L535,37@1965L577,49@2590L25,49@2573L42,50@2663L25,50@2646L42,51@2711L115,54@2853L41,55@2941L241,55@2899L283,62@3280L122,65@3435L282,70@3719L193,62@3187L725:WorkbenchApp.kt#o00eoc");
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(state) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            if ((i2 & 2) == 0) {
                loginState2 = loginState;
                int i8 = composerStartRestartGroup.changedInstance(loginState2) ? 32 : 16;
                i3 |= i8;
            } else {
                loginState2 = loginState;
            }
            i3 |= i8;
        } else {
            loginState2 = loginState;
        }
        int i9 = i2 & 4;
        if (i9 == 0) {
            if ((i & KyberEngine.KyberPolyBytes) == 0) {
                function2 = function0;
                i3 |= composerStartRestartGroup.changedInstance(function2) ? 256 : 128;
            }
            i4 = i2 & 8;
            if (i4 != 0) {
                if ((i & 3072) == 0) {
                    z2 = z;
                    if (composerStartRestartGroup.changed(z2)) {
                        i5 = 2048;
                    } else {
                        i5 = 1024;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 16;
                if (i6 != 0) {
                    if ((i & 24576) == 0) {
                        function3 = function1;
                        if (composerStartRestartGroup.changedInstance(function3)) {
                            i7 = 16384;
                        } else {
                            i7 = 8192;
                        }
                        i3 |= i7;
                    }
                    if ((i3 & 9363) != 9362) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (composerStartRestartGroup.shouldExecute(z3, i3 & 1)) {
                        composerStartRestartGroup.startDefaults();
                        ComposerKt.sourceInformation(composerStartRestartGroup, "30@1318L72,31@1486L2");
                        if ((i & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                            if ((i2 & 2) != 0) {
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432183144, "CC(remember):WorkbenchApp.kt#9igjgp");
                                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                                obj = objRememberedValue2;
                                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                    LoginState loginState4 = new LoginState();
                                    loginState4.initialize(new MemoryLoginPreferences());
                                    composerStartRestartGroup.updateRememberedValue(loginState4);
                                    obj = loginState4;
                                }
                                loginState2 = (LoginState) obj;
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                i3 &= -113;
                            }
                            if (i9 != 0) {
                                function2 = null;
                            }
                            if (i4 != 0) {
                                z2 = false;
                            }
                            if (i6 != 0) {
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432188450, "CC(remember):WorkbenchApp.kt#9igjgp");
                                objRememberedValue = composerStartRestartGroup.rememberedValue();
                                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = new Function0() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda36
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return Unit.INSTANCE;
                                        }
                                    };
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                }
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                function6 = (Function0) objRememberedValue;
                                function7 = function2;
                            }
                            boolean z6 = z2;
                            LoginState loginState5 = loginState2;
                            composerStartRestartGroup.endDefaults();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-66589312, i3, -1, "com.example.xie.workbench.WorkbenchApp (WorkbenchApp.kt:31)");
                            }
                            Object[] objArr = new Object[0];
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432190113, "CC(remember):WorkbenchApp.kt#9igjgp");
                            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue3 = new Function0() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda37
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            mutableState = (MutableState) RememberSaveableKt.rememberSaveable(objArr, (Function0) objRememberedValue3, composerStartRestartGroup, 48);
                            Object[] objArr2 = new Object[0];
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432192705, "CC(remember):WorkbenchApp.kt#9igjgp");
                            objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue4 = new Function0() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda38
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            mutableState2 = (MutableState) RememberSaveableKt.rememberSaveable(objArr2, (Function0) objRememberedValue4, composerStartRestartGroup, 48);
                            Object[] objArr3 = new Object[0];
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432195225, "CC(remember):WorkbenchApp.kt#9igjgp");
                            objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue5 = new Function0() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda39
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            mutableState3 = (MutableState) RememberSaveableKt.rememberSaveable(objArr3, (Function0) objRememberedValue5, composerStartRestartGroup, 48);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432197049, "CC(remember):WorkbenchApp.kt#9igjgp");
                            zChanged = composerStartRestartGroup.changed(state);
                            objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                            if (zChanged || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                                strWorkbenchApp$lambda$6 = WorkbenchApp$lambda$6(mutableState);
                                if (strWorkbenchApp$lambda$6 == null && (Intrinsics.areEqual(strWorkbenchApp$lambda$6, "tableOpen") || Intrinsics.areEqual(strWorkbenchApp$lambda$6, "tableAppend"))) {
                                    objRememberedValue6 = strWorkbenchApp$lambda$6;
                                } else {
                                    objRememberedValue6 = null;
                                }
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                            }
                            str = (String) objRememberedValue6;
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432200764, "CC(remember):WorkbenchApp.kt#9igjgp");
                            zChanged2 = composerStartRestartGroup.changed(state);
                            objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                            if (zChanged2 || objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                                if (str == null && state.getRoute() == Route.LOGIN) {
                                    z5 = true;
                                } else {
                                    z5 = false;
                                }
                                objRememberedValue7 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(z5), null, 2, null);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                            }
                            mutableState4 = (MutableState) objRememberedValue7;
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            Boolean boolValueOf = Boolean.valueOf(state.getStorageReady());
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432205655, "CC(remember):WorkbenchApp.kt#9igjgp");
                            zChanged3 = composerStartRestartGroup.changed(mutableState4) | composerStartRestartGroup.changedInstance(state) | composerStartRestartGroup.changed(str) | composerStartRestartGroup.changed(mutableState3) | composerStartRestartGroup.changed(mutableState2);
                            workbenchAppKt$WorkbenchApp$3$1RememberedValue = composerStartRestartGroup.rememberedValue();
                            if (!zChanged3 || workbenchAppKt$WorkbenchApp$3$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                                mutableState5 = mutableState3;
                                mutableState6 = mutableState4;
                                str2 = "CC(remember):WorkbenchApp.kt#9igjgp";
                                workbenchAppKt$WorkbenchApp$3$1RememberedValue = new WorkbenchAppKt$WorkbenchApp$3$1(state, str, mutableState6, mutableState5, mutableState2, null);
                                composerStartRestartGroup.updateRememberedValue(workbenchAppKt$WorkbenchApp$3$1RememberedValue);
                            } else {
                                mutableState5 = mutableState3;
                                mutableState6 = mutableState4;
                                str2 = "CC(remember):WorkbenchApp.kt#9igjgp";
                            }
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            int i10 = i3 & 14;
                            EffectsKt.LaunchedEffect(state, boolValueOf, (Function2) workbenchAppKt$WorkbenchApp$3$1RememberedValue, composerStartRestartGroup, i10);
                            Object[] objArr4 = new Object[0];
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432223801, str2);
                            objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue8 = new Function0() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda40
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            mutableState7 = (MutableState) RememberSaveableKt.rememberSaveable(objArr4, (Function0) objRememberedValue8, composerStartRestartGroup, 48);
                            Object[] objArr5 = new Object[0];
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432226137, str2);
                            objRememberedValue9 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue9 = new Function0() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda41
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            mutableState8 = (MutableState) RememberSaveableKt.rememberSaveable(objArr5, (Function0) objRememberedValue9, composerStartRestartGroup, 48);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432227763, str2);
                            objRememberedValue10 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                                if (!WorkbenchApp$lambda$24(mutableState7)) {
                                    objRememberedValue10 = null;
                                } else if (WorkbenchApp$lambda$28(mutableState8)) {
                                    objRememberedValue10 = "lessonAppend";
                                } else {
                                    objRememberedValue10 = "lessonAdd";
                                }
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                            }
                            str3 = (String) objRememberedValue10;
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432232233, str2);
                            zChanged4 = composerStartRestartGroup.changed(state);
                            final MutableState mutableState10 = mutableState6;
                            objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                            if (zChanged4 || objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue11 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                            }
                            mutableState9 = (MutableState) objRememberedValue11;
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            Boolean boolValueOf2 = Boolean.valueOf(state.getStorageReady());
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432235249, str2);
                            zChanged5 = composerStartRestartGroup.changed(mutableState9) | composerStartRestartGroup.changedInstance(state);
                            Function0<Unit> function8 = function7;
                            workbenchAppKt$WorkbenchApp$4$1RememberedValue = composerStartRestartGroup.rememberedValue();
                            if (zChanged5 || workbenchAppKt$WorkbenchApp$4$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                                workbenchAppKt$WorkbenchApp$4$1RememberedValue = new WorkbenchAppKt$WorkbenchApp$4$1(str3, state, mutableState9, null);
                                composerStartRestartGroup.updateRememberedValue(workbenchAppKt$WorkbenchApp$4$1RememberedValue);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            EffectsKt.LaunchedEffect(state, boolValueOf2, (Function2) workbenchAppKt$WorkbenchApp$4$1RememberedValue, composerStartRestartGroup, i10);
                            ProvidedValue[] providedValueArr = new ProvidedValue[2];
                            ProvidableCompositionLocal<Function1<Boolean, Unit>> localLessonImportRecovery = LessonCameraKt.getLocalLessonImportRecovery();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432245978, str2);
                            zChanged6 = composerStartRestartGroup.changed(mutableState7) | composerStartRestartGroup.changed(mutableState8) | composerStartRestartGroup.changedInstance(state);
                            objRememberedValue12 = composerStartRestartGroup.rememberedValue();
                            if (zChanged6 || objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue12 = new Function1() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda42
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj2) {
                                        return WorkbenchAppKt.WorkbenchApp$lambda$36$lambda$35(state, mutableState7, mutableState8, ((Boolean) obj2).booleanValue());
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue12);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            providedValueArr[0] = localLessonImportRecovery.provides((Function1) objRememberedValue12);
                            ProvidableCompositionLocal<Function2<String, String, Unit>> localTablePdfRecovery = TableOpenSheetKt.getLocalTablePdfRecovery();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432251098, str2);
                            zChanged7 = composerStartRestartGroup.changed(mutableState2) | composerStartRestartGroup.changedInstance(state) | composerStartRestartGroup.changed(r21) | composerStartRestartGroup.changed(mutableState5);
                            objRememberedValue13 = composerStartRestartGroup.rememberedValue();
                            if (zChanged7 || objRememberedValue13 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue13 = new Function2() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda43
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj2, Object obj3) {
                                        return WorkbenchAppKt.WorkbenchApp$lambda$39$lambda$38(state, mutableState2, mutableState, mutableState5, (String) obj2, (String) obj3);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue13);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            providedValueArr[1] = localTablePdfRecovery.provides((Function2) objRememberedValue13);
                            loginState3 = loginState5;
                            function4 = function8;
                            z4 = z6;
                            function5 = function6;
                            CompositionLocalKt.CompositionLocalProvider((ProvidedValue<?>[]) providedValueArr, ComposableLambdaKt.rememberComposableLambda(1123152064, true, new Function2() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda45
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj2, Object obj3) {
                                    return WorkbenchAppKt.WorkbenchApp$lambda$41(state, loginState3, function4, z4, function5, mutableState10, (Composer) obj2, ((Integer) obj3).intValue());
                                }
                            }, composerStartRestartGroup, 54), composerStartRestartGroup, ProvidedValue.$stable | 48);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        } else {
                            composerStartRestartGroup.skipToGroupEnd();
                            if ((i2 & 2) != 0) {
                                i3 &= -113;
                            }
                        }
                        function7 = function2;
                        function6 = function3;
                        boolean z7 = z2;
                        LoginState loginState6 = loginState2;
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-66589312, i3, -1, "com.example.xie.workbench.WorkbenchApp (WorkbenchApp.kt:31)");
                        }
                        Object[] objArr6 = new Object[0];
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432190113, "CC(remember):WorkbenchApp.kt#9igjgp");
                        objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue3 = new Function0() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda37
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        mutableState = (MutableState) RememberSaveableKt.rememberSaveable(objArr6, (Function0) objRememberedValue3, composerStartRestartGroup, 48);
                        Object[] objArr7 = new Object[0];
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432192705, "CC(remember):WorkbenchApp.kt#9igjgp");
                        objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue4 = new Function0() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda38
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        mutableState2 = (MutableState) RememberSaveableKt.rememberSaveable(objArr7, (Function0) objRememberedValue4, composerStartRestartGroup, 48);
                        Object[] objArr8 = new Object[0];
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432195225, "CC(remember):WorkbenchApp.kt#9igjgp");
                        objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue5 = new Function0() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda39
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        mutableState3 = (MutableState) RememberSaveableKt.rememberSaveable(objArr8, (Function0) objRememberedValue5, composerStartRestartGroup, 48);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432197049, "CC(remember):WorkbenchApp.kt#9igjgp");
                        zChanged = composerStartRestartGroup.changed(state);
                        objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                        if (zChanged) {
                            strWorkbenchApp$lambda$6 = WorkbenchApp$lambda$6(mutableState);
                            if (strWorkbenchApp$lambda$6 == null) {
                                objRememberedValue6 = null;
                            } else {
                                objRememberedValue6 = null;
                            }
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                        } else {
                            strWorkbenchApp$lambda$6 = WorkbenchApp$lambda$6(mutableState);
                            if (strWorkbenchApp$lambda$6 == null) {
                                objRememberedValue6 = null;
                            } else {
                                objRememberedValue6 = null;
                            }
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                        }
                        str = (String) objRememberedValue6;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432200764, "CC(remember):WorkbenchApp.kt#9igjgp");
                        zChanged2 = composerStartRestartGroup.changed(state);
                        objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                        if (zChanged2) {
                            if (str == null) {
                                z5 = false;
                            } else {
                                z5 = false;
                            }
                            objRememberedValue7 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(z5), null, 2, null);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                        } else {
                            if (str == null) {
                                z5 = false;
                            } else {
                                z5 = false;
                            }
                            objRememberedValue7 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(z5), null, 2, null);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                        }
                        mutableState4 = (MutableState) objRememberedValue7;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        Boolean boolValueOf3 = Boolean.valueOf(state.getStorageReady());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432205655, "CC(remember):WorkbenchApp.kt#9igjgp");
                        zChanged3 = composerStartRestartGroup.changed(mutableState4) | composerStartRestartGroup.changedInstance(state) | composerStartRestartGroup.changed(str) | composerStartRestartGroup.changed(mutableState3) | composerStartRestartGroup.changed(mutableState2);
                        workbenchAppKt$WorkbenchApp$3$1RememberedValue = composerStartRestartGroup.rememberedValue();
                        if (zChanged3) {
                            mutableState5 = mutableState3;
                            mutableState6 = mutableState4;
                            str2 = "CC(remember):WorkbenchApp.kt#9igjgp";
                            workbenchAppKt$WorkbenchApp$3$1RememberedValue = new WorkbenchAppKt$WorkbenchApp$3$1(state, str, mutableState6, mutableState5, mutableState2, null);
                            composerStartRestartGroup.updateRememberedValue(workbenchAppKt$WorkbenchApp$3$1RememberedValue);
                        } else {
                            mutableState5 = mutableState3;
                            mutableState6 = mutableState4;
                            str2 = "CC(remember):WorkbenchApp.kt#9igjgp";
                            workbenchAppKt$WorkbenchApp$3$1RememberedValue = new WorkbenchAppKt$WorkbenchApp$3$1(state, str, mutableState6, mutableState5, mutableState2, null);
                            composerStartRestartGroup.updateRememberedValue(workbenchAppKt$WorkbenchApp$3$1RememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        int i11 = i3 & 14;
                        EffectsKt.LaunchedEffect(state, boolValueOf3, (Function2) workbenchAppKt$WorkbenchApp$3$1RememberedValue, composerStartRestartGroup, i11);
                        Object[] objArr9 = new Object[0];
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432223801, str2);
                        objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue8 = new Function0() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda40
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        mutableState7 = (MutableState) RememberSaveableKt.rememberSaveable(objArr9, (Function0) objRememberedValue8, composerStartRestartGroup, 48);
                        Object[] objArr10 = new Object[0];
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432226137, str2);
                        objRememberedValue9 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue9 = new Function0() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda41
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        mutableState8 = (MutableState) RememberSaveableKt.rememberSaveable(objArr10, (Function0) objRememberedValue9, composerStartRestartGroup, 48);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432227763, str2);
                        objRememberedValue10 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                            if (!WorkbenchApp$lambda$24(mutableState7)) {
                                objRememberedValue10 = null;
                            } else if (WorkbenchApp$lambda$28(mutableState8)) {
                                objRememberedValue10 = "lessonAppend";
                            } else {
                                objRememberedValue10 = "lessonAdd";
                            }
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                        }
                        str3 = (String) objRememberedValue10;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432232233, str2);
                        zChanged4 = composerStartRestartGroup.changed(state);
                        final MutableState mutableState11 = mutableState6;
                        objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                        if (zChanged4) {
                            objRememberedValue11 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                        } else {
                            objRememberedValue11 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                        }
                        mutableState9 = (MutableState) objRememberedValue11;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        Boolean boolValueOf4 = Boolean.valueOf(state.getStorageReady());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432235249, str2);
                        zChanged5 = composerStartRestartGroup.changed(mutableState9) | composerStartRestartGroup.changedInstance(state);
                        Function0<Unit> function9 = function7;
                        workbenchAppKt$WorkbenchApp$4$1RememberedValue = composerStartRestartGroup.rememberedValue();
                        if (zChanged5) {
                            workbenchAppKt$WorkbenchApp$4$1RememberedValue = new WorkbenchAppKt$WorkbenchApp$4$1(str3, state, mutableState9, null);
                            composerStartRestartGroup.updateRememberedValue(workbenchAppKt$WorkbenchApp$4$1RememberedValue);
                        } else {
                            workbenchAppKt$WorkbenchApp$4$1RememberedValue = new WorkbenchAppKt$WorkbenchApp$4$1(str3, state, mutableState9, null);
                            composerStartRestartGroup.updateRememberedValue(workbenchAppKt$WorkbenchApp$4$1RememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        EffectsKt.LaunchedEffect(state, boolValueOf4, (Function2) workbenchAppKt$WorkbenchApp$4$1RememberedValue, composerStartRestartGroup, i11);
                        ProvidedValue[] providedValueArr2 = new ProvidedValue[2];
                        ProvidableCompositionLocal<Function1<Boolean, Unit>> localLessonImportRecovery2 = LessonCameraKt.getLocalLessonImportRecovery();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432245978, str2);
                        zChanged6 = composerStartRestartGroup.changed(mutableState7) | composerStartRestartGroup.changed(mutableState8) | composerStartRestartGroup.changedInstance(state);
                        objRememberedValue12 = composerStartRestartGroup.rememberedValue();
                        if (zChanged6) {
                            objRememberedValue12 = new Function1() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda42
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return WorkbenchAppKt.WorkbenchApp$lambda$36$lambda$35(state, mutableState7, mutableState8, ((Boolean) obj2).booleanValue());
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue12);
                        } else {
                            objRememberedValue12 = new Function1() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda42
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return WorkbenchAppKt.WorkbenchApp$lambda$36$lambda$35(state, mutableState7, mutableState8, ((Boolean) obj2).booleanValue());
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue12);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        providedValueArr2[0] = localLessonImportRecovery2.provides((Function1) objRememberedValue12);
                        ProvidableCompositionLocal<Function2<String, String, Unit>> localTablePdfRecovery2 = TableOpenSheetKt.getLocalTablePdfRecovery();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432251098, str2);
                        zChanged7 = composerStartRestartGroup.changed(mutableState2) | composerStartRestartGroup.changedInstance(state) | composerStartRestartGroup.changed(r21) | composerStartRestartGroup.changed(mutableState5);
                        objRememberedValue13 = composerStartRestartGroup.rememberedValue();
                        if (zChanged7) {
                            objRememberedValue13 = new Function2() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda43
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj2, Object obj3) {
                                    return WorkbenchAppKt.WorkbenchApp$lambda$39$lambda$38(state, mutableState2, mutableState, mutableState5, (String) obj2, (String) obj3);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue13);
                        } else {
                            objRememberedValue13 = new Function2() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda43
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj2, Object obj3) {
                                    return WorkbenchAppKt.WorkbenchApp$lambda$39$lambda$38(state, mutableState2, mutableState, mutableState5, (String) obj2, (String) obj3);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue13);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        providedValueArr2[1] = localTablePdfRecovery2.provides((Function2) objRememberedValue13);
                        loginState3 = loginState6;
                        function4 = function9;
                        z4 = z7;
                        function5 = function6;
                        CompositionLocalKt.CompositionLocalProvider((ProvidedValue<?>[]) providedValueArr2, ComposableLambdaKt.rememberComposableLambda(1123152064, true, new Function2() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda45
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj2, Object obj3) {
                                return WorkbenchAppKt.WorkbenchApp$lambda$41(state, loginState3, function4, z4, function5, mutableState11, (Composer) obj2, ((Integer) obj3).intValue());
                            }
                        }, composerStartRestartGroup, 54), composerStartRestartGroup, ProvidedValue.$stable | 48);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        loginState3 = loginState2;
                        function4 = function2;
                        z4 = z2;
                        function5 = function3;
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda46
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj2, Object obj3) {
                                return WorkbenchAppKt.WorkbenchApp$lambda$42(state, loginState3, function4, z4, function5, i, i2, (Composer) obj2, ((Integer) obj3).intValue());
                            }
                        });
                    }
                }
                i3 |= 24576;
                function3 = function1;
                if ((i3 & 9363) != 9362) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (composerStartRestartGroup.shouldExecute(z3, i3 & 1)) {
                    composerStartRestartGroup.startDefaults();
                    ComposerKt.sourceInformation(composerStartRestartGroup, "30@1318L72,31@1486L2");
                    if ((i & 1) != 0) {
                        if ((i2 & 2) != 0) {
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432183144, "CC(remember):WorkbenchApp.kt#9igjgp");
                            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                            obj = objRememberedValue2;
                            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                LoginState loginState7 = new LoginState();
                                loginState7.initialize(new MemoryLoginPreferences());
                                composerStartRestartGroup.updateRememberedValue(loginState7);
                                obj = loginState7;
                            }
                            loginState2 = (LoginState) obj;
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            i3 &= -113;
                        }
                        if (i9 != 0) {
                            function2 = null;
                        }
                        if (i4 != 0) {
                            z2 = false;
                        }
                        if (i6 != 0) {
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432188450, "CC(remember):WorkbenchApp.kt#9igjgp");
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = new Function0() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda36
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            function6 = (Function0) objRememberedValue;
                            function7 = function2;
                        } else {
                            function7 = function2;
                            function6 = function3;
                        }
                    } else {
                        if ((i2 & 2) != 0) {
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432183144, "CC(remember):WorkbenchApp.kt#9igjgp");
                            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                            obj = objRememberedValue2;
                            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                LoginState loginState8 = new LoginState();
                                loginState8.initialize(new MemoryLoginPreferences());
                                composerStartRestartGroup.updateRememberedValue(loginState8);
                                obj = loginState8;
                            }
                            loginState2 = (LoginState) obj;
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            i3 &= -113;
                        }
                        if (i9 != 0) {
                            function2 = null;
                        }
                        if (i4 != 0) {
                            z2 = false;
                        }
                        if (i6 != 0) {
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432188450, "CC(remember):WorkbenchApp.kt#9igjgp");
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = new Function0() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda36
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            function6 = (Function0) objRememberedValue;
                            function7 = function2;
                        } else {
                            function7 = function2;
                            function6 = function3;
                        }
                    }
                    boolean z8 = z2;
                    LoginState loginState9 = loginState2;
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-66589312, i3, -1, "com.example.xie.workbench.WorkbenchApp (WorkbenchApp.kt:31)");
                    }
                    Object[] objArr11 = new Object[0];
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432190113, "CC(remember):WorkbenchApp.kt#9igjgp");
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue3 = new Function0() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda37
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    mutableState = (MutableState) RememberSaveableKt.rememberSaveable(objArr11, (Function0) objRememberedValue3, composerStartRestartGroup, 48);
                    Object[] objArr12 = new Object[0];
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432192705, "CC(remember):WorkbenchApp.kt#9igjgp");
                    objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue4 = new Function0() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda38
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    mutableState2 = (MutableState) RememberSaveableKt.rememberSaveable(objArr12, (Function0) objRememberedValue4, composerStartRestartGroup, 48);
                    Object[] objArr13 = new Object[0];
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432195225, "CC(remember):WorkbenchApp.kt#9igjgp");
                    objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue5 = new Function0() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda39
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    mutableState3 = (MutableState) RememberSaveableKt.rememberSaveable(objArr13, (Function0) objRememberedValue5, composerStartRestartGroup, 48);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432197049, "CC(remember):WorkbenchApp.kt#9igjgp");
                    zChanged = composerStartRestartGroup.changed(state);
                    objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                    if (zChanged) {
                        strWorkbenchApp$lambda$6 = WorkbenchApp$lambda$6(mutableState);
                        if (strWorkbenchApp$lambda$6 == null) {
                            objRememberedValue6 = null;
                        } else {
                            objRememberedValue6 = null;
                        }
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                    } else {
                        strWorkbenchApp$lambda$6 = WorkbenchApp$lambda$6(mutableState);
                        if (strWorkbenchApp$lambda$6 == null) {
                            objRememberedValue6 = null;
                        } else {
                            objRememberedValue6 = null;
                        }
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                    }
                    str = (String) objRememberedValue6;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432200764, "CC(remember):WorkbenchApp.kt#9igjgp");
                    zChanged2 = composerStartRestartGroup.changed(state);
                    objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                    if (zChanged2) {
                        if (str == null) {
                            z5 = false;
                        } else {
                            z5 = false;
                        }
                        objRememberedValue7 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(z5), null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                    } else {
                        if (str == null) {
                            z5 = false;
                        } else {
                            z5 = false;
                        }
                        objRememberedValue7 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(z5), null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                    }
                    mutableState4 = (MutableState) objRememberedValue7;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    Boolean boolValueOf5 = Boolean.valueOf(state.getStorageReady());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432205655, "CC(remember):WorkbenchApp.kt#9igjgp");
                    zChanged3 = composerStartRestartGroup.changed(mutableState4) | composerStartRestartGroup.changedInstance(state) | composerStartRestartGroup.changed(str) | composerStartRestartGroup.changed(mutableState3) | composerStartRestartGroup.changed(mutableState2);
                    workbenchAppKt$WorkbenchApp$3$1RememberedValue = composerStartRestartGroup.rememberedValue();
                    if (zChanged3) {
                        mutableState5 = mutableState3;
                        mutableState6 = mutableState4;
                        str2 = "CC(remember):WorkbenchApp.kt#9igjgp";
                        workbenchAppKt$WorkbenchApp$3$1RememberedValue = new WorkbenchAppKt$WorkbenchApp$3$1(state, str, mutableState6, mutableState5, mutableState2, null);
                        composerStartRestartGroup.updateRememberedValue(workbenchAppKt$WorkbenchApp$3$1RememberedValue);
                    } else {
                        mutableState5 = mutableState3;
                        mutableState6 = mutableState4;
                        str2 = "CC(remember):WorkbenchApp.kt#9igjgp";
                        workbenchAppKt$WorkbenchApp$3$1RememberedValue = new WorkbenchAppKt$WorkbenchApp$3$1(state, str, mutableState6, mutableState5, mutableState2, null);
                        composerStartRestartGroup.updateRememberedValue(workbenchAppKt$WorkbenchApp$3$1RememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    int i12 = i3 & 14;
                    EffectsKt.LaunchedEffect(state, boolValueOf5, (Function2) workbenchAppKt$WorkbenchApp$3$1RememberedValue, composerStartRestartGroup, i12);
                    Object[] objArr14 = new Object[0];
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432223801, str2);
                    objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue8 = new Function0() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda40
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    mutableState7 = (MutableState) RememberSaveableKt.rememberSaveable(objArr14, (Function0) objRememberedValue8, composerStartRestartGroup, 48);
                    Object[] objArr15 = new Object[0];
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432226137, str2);
                    objRememberedValue9 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue9 = new Function0() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda41
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    mutableState8 = (MutableState) RememberSaveableKt.rememberSaveable(objArr15, (Function0) objRememberedValue9, composerStartRestartGroup, 48);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432227763, str2);
                    objRememberedValue10 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                        if (!WorkbenchApp$lambda$24(mutableState7)) {
                            objRememberedValue10 = null;
                        } else if (WorkbenchApp$lambda$28(mutableState8)) {
                            objRememberedValue10 = "lessonAppend";
                        } else {
                            objRememberedValue10 = "lessonAdd";
                        }
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                    }
                    str3 = (String) objRememberedValue10;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432232233, str2);
                    zChanged4 = composerStartRestartGroup.changed(state);
                    final MutableState mutableState12 = mutableState6;
                    objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                    if (zChanged4) {
                        objRememberedValue11 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                    } else {
                        objRememberedValue11 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                    }
                    mutableState9 = (MutableState) objRememberedValue11;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    Boolean boolValueOf6 = Boolean.valueOf(state.getStorageReady());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432235249, str2);
                    zChanged5 = composerStartRestartGroup.changed(mutableState9) | composerStartRestartGroup.changedInstance(state);
                    Function0<Unit> function10 = function7;
                    workbenchAppKt$WorkbenchApp$4$1RememberedValue = composerStartRestartGroup.rememberedValue();
                    if (zChanged5) {
                        workbenchAppKt$WorkbenchApp$4$1RememberedValue = new WorkbenchAppKt$WorkbenchApp$4$1(str3, state, mutableState9, null);
                        composerStartRestartGroup.updateRememberedValue(workbenchAppKt$WorkbenchApp$4$1RememberedValue);
                    } else {
                        workbenchAppKt$WorkbenchApp$4$1RememberedValue = new WorkbenchAppKt$WorkbenchApp$4$1(str3, state, mutableState9, null);
                        composerStartRestartGroup.updateRememberedValue(workbenchAppKt$WorkbenchApp$4$1RememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    EffectsKt.LaunchedEffect(state, boolValueOf6, (Function2) workbenchAppKt$WorkbenchApp$4$1RememberedValue, composerStartRestartGroup, i12);
                    ProvidedValue[] providedValueArr3 = new ProvidedValue[2];
                    ProvidableCompositionLocal<Function1<Boolean, Unit>> localLessonImportRecovery3 = LessonCameraKt.getLocalLessonImportRecovery();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432245978, str2);
                    zChanged6 = composerStartRestartGroup.changed(mutableState7) | composerStartRestartGroup.changed(mutableState8) | composerStartRestartGroup.changedInstance(state);
                    objRememberedValue12 = composerStartRestartGroup.rememberedValue();
                    if (zChanged6) {
                        objRememberedValue12 = new Function1() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda42
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return WorkbenchAppKt.WorkbenchApp$lambda$36$lambda$35(state, mutableState7, mutableState8, ((Boolean) obj2).booleanValue());
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue12);
                    } else {
                        objRememberedValue12 = new Function1() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda42
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return WorkbenchAppKt.WorkbenchApp$lambda$36$lambda$35(state, mutableState7, mutableState8, ((Boolean) obj2).booleanValue());
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue12);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    providedValueArr3[0] = localLessonImportRecovery3.provides((Function1) objRememberedValue12);
                    ProvidableCompositionLocal<Function2<String, String, Unit>> localTablePdfRecovery3 = TableOpenSheetKt.getLocalTablePdfRecovery();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432251098, str2);
                    zChanged7 = composerStartRestartGroup.changed(mutableState2) | composerStartRestartGroup.changedInstance(state) | composerStartRestartGroup.changed(r21) | composerStartRestartGroup.changed(mutableState5);
                    objRememberedValue13 = composerStartRestartGroup.rememberedValue();
                    if (zChanged7) {
                        objRememberedValue13 = new Function2() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda43
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj2, Object obj3) {
                                return WorkbenchAppKt.WorkbenchApp$lambda$39$lambda$38(state, mutableState2, mutableState, mutableState5, (String) obj2, (String) obj3);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue13);
                    } else {
                        objRememberedValue13 = new Function2() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda43
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj2, Object obj3) {
                                return WorkbenchAppKt.WorkbenchApp$lambda$39$lambda$38(state, mutableState2, mutableState, mutableState5, (String) obj2, (String) obj3);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue13);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    providedValueArr3[1] = localTablePdfRecovery3.provides((Function2) objRememberedValue13);
                    loginState3 = loginState9;
                    function4 = function10;
                    z4 = z8;
                    function5 = function6;
                    CompositionLocalKt.CompositionLocalProvider((ProvidedValue<?>[]) providedValueArr3, ComposableLambdaKt.rememberComposableLambda(1123152064, true, new Function2() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda45
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return WorkbenchAppKt.WorkbenchApp$lambda$41(state, loginState3, function4, z4, function5, mutableState12, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, ProvidedValue.$stable | 48);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    loginState3 = loginState2;
                    function4 = function2;
                    z4 = z2;
                    function5 = function3;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda46
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return WorkbenchAppKt.WorkbenchApp$lambda$42(state, loginState3, function4, z4, function5, i, i2, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    });
                }
            }
            i3 |= 3072;
            z2 = z;
            i6 = i2 & 16;
            if (i6 != 0) {
                if ((i & 24576) == 0) {
                    function3 = function1;
                    if (composerStartRestartGroup.changedInstance(function3)) {
                        i7 = 16384;
                    } else {
                        i7 = 8192;
                    }
                    i3 |= i7;
                }
                if ((i3 & 9363) != 9362) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (composerStartRestartGroup.shouldExecute(z3, i3 & 1)) {
                    composerStartRestartGroup.startDefaults();
                    ComposerKt.sourceInformation(composerStartRestartGroup, "30@1318L72,31@1486L2");
                    if ((i & 1) != 0) {
                        if ((i2 & 2) != 0) {
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432183144, "CC(remember):WorkbenchApp.kt#9igjgp");
                            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                            obj = objRememberedValue2;
                            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                LoginState loginState10 = new LoginState();
                                loginState10.initialize(new MemoryLoginPreferences());
                                composerStartRestartGroup.updateRememberedValue(loginState10);
                                obj = loginState10;
                            }
                            loginState2 = (LoginState) obj;
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            i3 &= -113;
                        }
                        if (i9 != 0) {
                            function2 = null;
                        }
                        if (i4 != 0) {
                            z2 = false;
                        }
                        if (i6 != 0) {
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432188450, "CC(remember):WorkbenchApp.kt#9igjgp");
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = new Function0() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda36
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            function6 = (Function0) objRememberedValue;
                            function7 = function2;
                        } else {
                            function7 = function2;
                            function6 = function3;
                        }
                    } else {
                        if ((i2 & 2) != 0) {
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432183144, "CC(remember):WorkbenchApp.kt#9igjgp");
                            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                            obj = objRememberedValue2;
                            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                LoginState loginState11 = new LoginState();
                                loginState11.initialize(new MemoryLoginPreferences());
                                composerStartRestartGroup.updateRememberedValue(loginState11);
                                obj = loginState11;
                            }
                            loginState2 = (LoginState) obj;
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            i3 &= -113;
                        }
                        if (i9 != 0) {
                            function2 = null;
                        }
                        if (i4 != 0) {
                            z2 = false;
                        }
                        if (i6 != 0) {
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432188450, "CC(remember):WorkbenchApp.kt#9igjgp");
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = new Function0() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda36
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            function6 = (Function0) objRememberedValue;
                            function7 = function2;
                        } else {
                            function7 = function2;
                            function6 = function3;
                        }
                    }
                    boolean z9 = z2;
                    LoginState loginState12 = loginState2;
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-66589312, i3, -1, "com.example.xie.workbench.WorkbenchApp (WorkbenchApp.kt:31)");
                    }
                    Object[] objArr16 = new Object[0];
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432190113, "CC(remember):WorkbenchApp.kt#9igjgp");
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue3 = new Function0() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda37
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    mutableState = (MutableState) RememberSaveableKt.rememberSaveable(objArr16, (Function0) objRememberedValue3, composerStartRestartGroup, 48);
                    Object[] objArr17 = new Object[0];
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432192705, "CC(remember):WorkbenchApp.kt#9igjgp");
                    objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue4 = new Function0() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda38
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    mutableState2 = (MutableState) RememberSaveableKt.rememberSaveable(objArr17, (Function0) objRememberedValue4, composerStartRestartGroup, 48);
                    Object[] objArr18 = new Object[0];
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432195225, "CC(remember):WorkbenchApp.kt#9igjgp");
                    objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue5 = new Function0() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda39
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    mutableState3 = (MutableState) RememberSaveableKt.rememberSaveable(objArr18, (Function0) objRememberedValue5, composerStartRestartGroup, 48);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432197049, "CC(remember):WorkbenchApp.kt#9igjgp");
                    zChanged = composerStartRestartGroup.changed(state);
                    objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                    if (zChanged) {
                        strWorkbenchApp$lambda$6 = WorkbenchApp$lambda$6(mutableState);
                        if (strWorkbenchApp$lambda$6 == null) {
                            objRememberedValue6 = null;
                        } else {
                            objRememberedValue6 = null;
                        }
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                    } else {
                        strWorkbenchApp$lambda$6 = WorkbenchApp$lambda$6(mutableState);
                        if (strWorkbenchApp$lambda$6 == null) {
                            objRememberedValue6 = null;
                        } else {
                            objRememberedValue6 = null;
                        }
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                    }
                    str = (String) objRememberedValue6;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432200764, "CC(remember):WorkbenchApp.kt#9igjgp");
                    zChanged2 = composerStartRestartGroup.changed(state);
                    objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                    if (zChanged2) {
                        if (str == null) {
                            z5 = false;
                        } else {
                            z5 = false;
                        }
                        objRememberedValue7 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(z5), null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                    } else {
                        if (str == null) {
                            z5 = false;
                        } else {
                            z5 = false;
                        }
                        objRememberedValue7 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(z5), null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                    }
                    mutableState4 = (MutableState) objRememberedValue7;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    Boolean boolValueOf7 = Boolean.valueOf(state.getStorageReady());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432205655, "CC(remember):WorkbenchApp.kt#9igjgp");
                    zChanged3 = composerStartRestartGroup.changed(mutableState4) | composerStartRestartGroup.changedInstance(state) | composerStartRestartGroup.changed(str) | composerStartRestartGroup.changed(mutableState3) | composerStartRestartGroup.changed(mutableState2);
                    workbenchAppKt$WorkbenchApp$3$1RememberedValue = composerStartRestartGroup.rememberedValue();
                    if (zChanged3) {
                        mutableState5 = mutableState3;
                        mutableState6 = mutableState4;
                        str2 = "CC(remember):WorkbenchApp.kt#9igjgp";
                        workbenchAppKt$WorkbenchApp$3$1RememberedValue = new WorkbenchAppKt$WorkbenchApp$3$1(state, str, mutableState6, mutableState5, mutableState2, null);
                        composerStartRestartGroup.updateRememberedValue(workbenchAppKt$WorkbenchApp$3$1RememberedValue);
                    } else {
                        mutableState5 = mutableState3;
                        mutableState6 = mutableState4;
                        str2 = "CC(remember):WorkbenchApp.kt#9igjgp";
                        workbenchAppKt$WorkbenchApp$3$1RememberedValue = new WorkbenchAppKt$WorkbenchApp$3$1(state, str, mutableState6, mutableState5, mutableState2, null);
                        composerStartRestartGroup.updateRememberedValue(workbenchAppKt$WorkbenchApp$3$1RememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    int i13 = i3 & 14;
                    EffectsKt.LaunchedEffect(state, boolValueOf7, (Function2) workbenchAppKt$WorkbenchApp$3$1RememberedValue, composerStartRestartGroup, i13);
                    Object[] objArr19 = new Object[0];
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432223801, str2);
                    objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue8 = new Function0() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda40
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    mutableState7 = (MutableState) RememberSaveableKt.rememberSaveable(objArr19, (Function0) objRememberedValue8, composerStartRestartGroup, 48);
                    Object[] objArr110 = new Object[0];
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432226137, str2);
                    objRememberedValue9 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue9 = new Function0() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda41
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    mutableState8 = (MutableState) RememberSaveableKt.rememberSaveable(objArr110, (Function0) objRememberedValue9, composerStartRestartGroup, 48);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432227763, str2);
                    objRememberedValue10 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                        if (!WorkbenchApp$lambda$24(mutableState7)) {
                            objRememberedValue10 = null;
                        } else if (WorkbenchApp$lambda$28(mutableState8)) {
                            objRememberedValue10 = "lessonAppend";
                        } else {
                            objRememberedValue10 = "lessonAdd";
                        }
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                    }
                    str3 = (String) objRememberedValue10;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432232233, str2);
                    zChanged4 = composerStartRestartGroup.changed(state);
                    final MutableState mutableState13 = mutableState6;
                    objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                    if (zChanged4) {
                        objRememberedValue11 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                    } else {
                        objRememberedValue11 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                    }
                    mutableState9 = (MutableState) objRememberedValue11;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    Boolean boolValueOf8 = Boolean.valueOf(state.getStorageReady());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432235249, str2);
                    zChanged5 = composerStartRestartGroup.changed(mutableState9) | composerStartRestartGroup.changedInstance(state);
                    Function0<Unit> function11 = function7;
                    workbenchAppKt$WorkbenchApp$4$1RememberedValue = composerStartRestartGroup.rememberedValue();
                    if (zChanged5) {
                        workbenchAppKt$WorkbenchApp$4$1RememberedValue = new WorkbenchAppKt$WorkbenchApp$4$1(str3, state, mutableState9, null);
                        composerStartRestartGroup.updateRememberedValue(workbenchAppKt$WorkbenchApp$4$1RememberedValue);
                    } else {
                        workbenchAppKt$WorkbenchApp$4$1RememberedValue = new WorkbenchAppKt$WorkbenchApp$4$1(str3, state, mutableState9, null);
                        composerStartRestartGroup.updateRememberedValue(workbenchAppKt$WorkbenchApp$4$1RememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    EffectsKt.LaunchedEffect(state, boolValueOf8, (Function2) workbenchAppKt$WorkbenchApp$4$1RememberedValue, composerStartRestartGroup, i13);
                    ProvidedValue[] providedValueArr4 = new ProvidedValue[2];
                    ProvidableCompositionLocal<Function1<Boolean, Unit>> localLessonImportRecovery4 = LessonCameraKt.getLocalLessonImportRecovery();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432245978, str2);
                    zChanged6 = composerStartRestartGroup.changed(mutableState7) | composerStartRestartGroup.changed(mutableState8) | composerStartRestartGroup.changedInstance(state);
                    objRememberedValue12 = composerStartRestartGroup.rememberedValue();
                    if (zChanged6) {
                        objRememberedValue12 = new Function1() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda42
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return WorkbenchAppKt.WorkbenchApp$lambda$36$lambda$35(state, mutableState7, mutableState8, ((Boolean) obj2).booleanValue());
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue12);
                    } else {
                        objRememberedValue12 = new Function1() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda42
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return WorkbenchAppKt.WorkbenchApp$lambda$36$lambda$35(state, mutableState7, mutableState8, ((Boolean) obj2).booleanValue());
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue12);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    providedValueArr4[0] = localLessonImportRecovery4.provides((Function1) objRememberedValue12);
                    ProvidableCompositionLocal<Function2<String, String, Unit>> localTablePdfRecovery4 = TableOpenSheetKt.getLocalTablePdfRecovery();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432251098, str2);
                    zChanged7 = composerStartRestartGroup.changed(mutableState2) | composerStartRestartGroup.changedInstance(state) | composerStartRestartGroup.changed(r21) | composerStartRestartGroup.changed(mutableState5);
                    objRememberedValue13 = composerStartRestartGroup.rememberedValue();
                    if (zChanged7) {
                        objRememberedValue13 = new Function2() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda43
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj2, Object obj3) {
                                return WorkbenchAppKt.WorkbenchApp$lambda$39$lambda$38(state, mutableState2, mutableState, mutableState5, (String) obj2, (String) obj3);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue13);
                    } else {
                        objRememberedValue13 = new Function2() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda43
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj2, Object obj3) {
                                return WorkbenchAppKt.WorkbenchApp$lambda$39$lambda$38(state, mutableState2, mutableState, mutableState5, (String) obj2, (String) obj3);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue13);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    providedValueArr4[1] = localTablePdfRecovery4.provides((Function2) objRememberedValue13);
                    loginState3 = loginState12;
                    function4 = function11;
                    z4 = z9;
                    function5 = function6;
                    CompositionLocalKt.CompositionLocalProvider((ProvidedValue<?>[]) providedValueArr4, ComposableLambdaKt.rememberComposableLambda(1123152064, true, new Function2() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda45
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return WorkbenchAppKt.WorkbenchApp$lambda$41(state, loginState3, function4, z4, function5, mutableState13, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, ProvidedValue.$stable | 48);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    loginState3 = loginState2;
                    function4 = function2;
                    z4 = z2;
                    function5 = function3;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda46
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return WorkbenchAppKt.WorkbenchApp$lambda$42(state, loginState3, function4, z4, function5, i, i2, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    });
                }
            }
            i3 |= 24576;
            function3 = function1;
            if ((i3 & 9363) != 9362) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (composerStartRestartGroup.shouldExecute(z3, i3 & 1)) {
                composerStartRestartGroup.startDefaults();
                ComposerKt.sourceInformation(composerStartRestartGroup, "30@1318L72,31@1486L2");
                if ((i & 1) != 0) {
                    if ((i2 & 2) != 0) {
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432183144, "CC(remember):WorkbenchApp.kt#9igjgp");
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        obj = objRememberedValue2;
                        if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            LoginState loginState13 = new LoginState();
                            loginState13.initialize(new MemoryLoginPreferences());
                            composerStartRestartGroup.updateRememberedValue(loginState13);
                            obj = loginState13;
                        }
                        loginState2 = (LoginState) obj;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        i3 &= -113;
                    }
                    if (i9 != 0) {
                        function2 = null;
                    }
                    if (i4 != 0) {
                        z2 = false;
                    }
                    if (i6 != 0) {
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432188450, "CC(remember):WorkbenchApp.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = new Function0() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda36
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        function6 = (Function0) objRememberedValue;
                        function7 = function2;
                    } else {
                        function7 = function2;
                        function6 = function3;
                    }
                } else {
                    if ((i2 & 2) != 0) {
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432183144, "CC(remember):WorkbenchApp.kt#9igjgp");
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        obj = objRememberedValue2;
                        if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            LoginState loginState14 = new LoginState();
                            loginState14.initialize(new MemoryLoginPreferences());
                            composerStartRestartGroup.updateRememberedValue(loginState14);
                            obj = loginState14;
                        }
                        loginState2 = (LoginState) obj;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        i3 &= -113;
                    }
                    if (i9 != 0) {
                        function2 = null;
                    }
                    if (i4 != 0) {
                        z2 = false;
                    }
                    if (i6 != 0) {
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432188450, "CC(remember):WorkbenchApp.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = new Function0() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda36
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        function6 = (Function0) objRememberedValue;
                        function7 = function2;
                    } else {
                        function7 = function2;
                        function6 = function3;
                    }
                }
                boolean z10 = z2;
                LoginState loginState15 = loginState2;
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-66589312, i3, -1, "com.example.xie.workbench.WorkbenchApp (WorkbenchApp.kt:31)");
                }
                Object[] objArr111 = new Object[0];
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432190113, "CC(remember):WorkbenchApp.kt#9igjgp");
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new Function0() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda37
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                mutableState = (MutableState) RememberSaveableKt.rememberSaveable(objArr111, (Function0) objRememberedValue3, composerStartRestartGroup, 48);
                Object[] objArr112 = new Object[0];
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432192705, "CC(remember):WorkbenchApp.kt#9igjgp");
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = new Function0() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda38
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                mutableState2 = (MutableState) RememberSaveableKt.rememberSaveable(objArr112, (Function0) objRememberedValue4, composerStartRestartGroup, 48);
                Object[] objArr113 = new Object[0];
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432195225, "CC(remember):WorkbenchApp.kt#9igjgp");
                objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue5 = new Function0() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda39
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                mutableState3 = (MutableState) RememberSaveableKt.rememberSaveable(objArr113, (Function0) objRememberedValue5, composerStartRestartGroup, 48);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432197049, "CC(remember):WorkbenchApp.kt#9igjgp");
                zChanged = composerStartRestartGroup.changed(state);
                objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                if (zChanged) {
                    strWorkbenchApp$lambda$6 = WorkbenchApp$lambda$6(mutableState);
                    if (strWorkbenchApp$lambda$6 == null) {
                        objRememberedValue6 = null;
                    } else {
                        objRememberedValue6 = null;
                    }
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                } else {
                    strWorkbenchApp$lambda$6 = WorkbenchApp$lambda$6(mutableState);
                    if (strWorkbenchApp$lambda$6 == null) {
                        objRememberedValue6 = null;
                    } else {
                        objRememberedValue6 = null;
                    }
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                }
                str = (String) objRememberedValue6;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432200764, "CC(remember):WorkbenchApp.kt#9igjgp");
                zChanged2 = composerStartRestartGroup.changed(state);
                objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                if (zChanged2) {
                    if (str == null) {
                        z5 = false;
                    } else {
                        z5 = false;
                    }
                    objRememberedValue7 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(z5), null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                } else {
                    if (str == null) {
                        z5 = false;
                    } else {
                        z5 = false;
                    }
                    objRememberedValue7 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(z5), null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                }
                mutableState4 = (MutableState) objRememberedValue7;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                Boolean boolValueOf9 = Boolean.valueOf(state.getStorageReady());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432205655, "CC(remember):WorkbenchApp.kt#9igjgp");
                zChanged3 = composerStartRestartGroup.changed(mutableState4) | composerStartRestartGroup.changedInstance(state) | composerStartRestartGroup.changed(str) | composerStartRestartGroup.changed(mutableState3) | composerStartRestartGroup.changed(mutableState2);
                workbenchAppKt$WorkbenchApp$3$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChanged3) {
                    mutableState5 = mutableState3;
                    mutableState6 = mutableState4;
                    str2 = "CC(remember):WorkbenchApp.kt#9igjgp";
                    workbenchAppKt$WorkbenchApp$3$1RememberedValue = new WorkbenchAppKt$WorkbenchApp$3$1(state, str, mutableState6, mutableState5, mutableState2, null);
                    composerStartRestartGroup.updateRememberedValue(workbenchAppKt$WorkbenchApp$3$1RememberedValue);
                } else {
                    mutableState5 = mutableState3;
                    mutableState6 = mutableState4;
                    str2 = "CC(remember):WorkbenchApp.kt#9igjgp";
                    workbenchAppKt$WorkbenchApp$3$1RememberedValue = new WorkbenchAppKt$WorkbenchApp$3$1(state, str, mutableState6, mutableState5, mutableState2, null);
                    composerStartRestartGroup.updateRememberedValue(workbenchAppKt$WorkbenchApp$3$1RememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                int i14 = i3 & 14;
                EffectsKt.LaunchedEffect(state, boolValueOf9, (Function2) workbenchAppKt$WorkbenchApp$3$1RememberedValue, composerStartRestartGroup, i14);
                Object[] objArr114 = new Object[0];
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432223801, str2);
                objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue8 = new Function0() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda40
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                mutableState7 = (MutableState) RememberSaveableKt.rememberSaveable(objArr114, (Function0) objRememberedValue8, composerStartRestartGroup, 48);
                Object[] objArr115 = new Object[0];
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432226137, str2);
                objRememberedValue9 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue9 = new Function0() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda41
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                mutableState8 = (MutableState) RememberSaveableKt.rememberSaveable(objArr115, (Function0) objRememberedValue9, composerStartRestartGroup, 48);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432227763, str2);
                objRememberedValue10 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                    if (!WorkbenchApp$lambda$24(mutableState7)) {
                        objRememberedValue10 = null;
                    } else if (WorkbenchApp$lambda$28(mutableState8)) {
                        objRememberedValue10 = "lessonAppend";
                    } else {
                        objRememberedValue10 = "lessonAdd";
                    }
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                }
                str3 = (String) objRememberedValue10;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432232233, str2);
                zChanged4 = composerStartRestartGroup.changed(state);
                final MutableState mutableState14 = mutableState6;
                objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                if (zChanged4) {
                    objRememberedValue11 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                } else {
                    objRememberedValue11 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                }
                mutableState9 = (MutableState) objRememberedValue11;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                Boolean boolValueOf10 = Boolean.valueOf(state.getStorageReady());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432235249, str2);
                zChanged5 = composerStartRestartGroup.changed(mutableState9) | composerStartRestartGroup.changedInstance(state);
                Function0<Unit> function12 = function7;
                workbenchAppKt$WorkbenchApp$4$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChanged5) {
                    workbenchAppKt$WorkbenchApp$4$1RememberedValue = new WorkbenchAppKt$WorkbenchApp$4$1(str3, state, mutableState9, null);
                    composerStartRestartGroup.updateRememberedValue(workbenchAppKt$WorkbenchApp$4$1RememberedValue);
                } else {
                    workbenchAppKt$WorkbenchApp$4$1RememberedValue = new WorkbenchAppKt$WorkbenchApp$4$1(str3, state, mutableState9, null);
                    composerStartRestartGroup.updateRememberedValue(workbenchAppKt$WorkbenchApp$4$1RememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                EffectsKt.LaunchedEffect(state, boolValueOf10, (Function2) workbenchAppKt$WorkbenchApp$4$1RememberedValue, composerStartRestartGroup, i14);
                ProvidedValue[] providedValueArr5 = new ProvidedValue[2];
                ProvidableCompositionLocal<Function1<Boolean, Unit>> localLessonImportRecovery5 = LessonCameraKt.getLocalLessonImportRecovery();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432245978, str2);
                zChanged6 = composerStartRestartGroup.changed(mutableState7) | composerStartRestartGroup.changed(mutableState8) | composerStartRestartGroup.changedInstance(state);
                objRememberedValue12 = composerStartRestartGroup.rememberedValue();
                if (zChanged6) {
                    objRememberedValue12 = new Function1() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda42
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return WorkbenchAppKt.WorkbenchApp$lambda$36$lambda$35(state, mutableState7, mutableState8, ((Boolean) obj2).booleanValue());
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue12);
                } else {
                    objRememberedValue12 = new Function1() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda42
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return WorkbenchAppKt.WorkbenchApp$lambda$36$lambda$35(state, mutableState7, mutableState8, ((Boolean) obj2).booleanValue());
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue12);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                providedValueArr5[0] = localLessonImportRecovery5.provides((Function1) objRememberedValue12);
                ProvidableCompositionLocal<Function2<String, String, Unit>> localTablePdfRecovery5 = TableOpenSheetKt.getLocalTablePdfRecovery();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432251098, str2);
                zChanged7 = composerStartRestartGroup.changed(mutableState2) | composerStartRestartGroup.changedInstance(state) | composerStartRestartGroup.changed(r21) | composerStartRestartGroup.changed(mutableState5);
                objRememberedValue13 = composerStartRestartGroup.rememberedValue();
                if (zChanged7) {
                    objRememberedValue13 = new Function2() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda43
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return WorkbenchAppKt.WorkbenchApp$lambda$39$lambda$38(state, mutableState2, mutableState, mutableState5, (String) obj2, (String) obj3);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue13);
                } else {
                    objRememberedValue13 = new Function2() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda43
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return WorkbenchAppKt.WorkbenchApp$lambda$39$lambda$38(state, mutableState2, mutableState, mutableState5, (String) obj2, (String) obj3);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue13);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                providedValueArr5[1] = localTablePdfRecovery5.provides((Function2) objRememberedValue13);
                loginState3 = loginState15;
                function4 = function12;
                z4 = z10;
                function5 = function6;
                CompositionLocalKt.CompositionLocalProvider((ProvidedValue<?>[]) providedValueArr5, ComposableLambdaKt.rememberComposableLambda(1123152064, true, new Function2() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda45
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return WorkbenchAppKt.WorkbenchApp$lambda$41(state, loginState3, function4, z4, function5, mutableState14, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, ProvidedValue.$stable | 48);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                loginState3 = loginState2;
                function4 = function2;
                z4 = z2;
                function5 = function3;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda46
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return WorkbenchAppKt.WorkbenchApp$lambda$42(state, loginState3, function4, z4, function5, i, i2, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                });
            }
        }
        i3 |= KyberEngine.KyberPolyBytes;
        function2 = function0;
        i4 = i2 & 8;
        if (i4 != 0) {
            if ((i & 3072) == 0) {
                z2 = z;
                if (composerStartRestartGroup.changed(z2)) {
                    i5 = 2048;
                } else {
                    i5 = 1024;
                }
                i3 |= i5;
            }
            i6 = i2 & 16;
            if (i6 != 0) {
                if ((i & 24576) == 0) {
                    function3 = function1;
                    if (composerStartRestartGroup.changedInstance(function3)) {
                        i7 = 16384;
                    } else {
                        i7 = 8192;
                    }
                    i3 |= i7;
                }
                if ((i3 & 9363) != 9362) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (composerStartRestartGroup.shouldExecute(z3, i3 & 1)) {
                    composerStartRestartGroup.startDefaults();
                    ComposerKt.sourceInformation(composerStartRestartGroup, "30@1318L72,31@1486L2");
                    if ((i & 1) != 0) {
                        if ((i2 & 2) != 0) {
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432183144, "CC(remember):WorkbenchApp.kt#9igjgp");
                            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                            obj = objRememberedValue2;
                            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                LoginState loginState16 = new LoginState();
                                loginState16.initialize(new MemoryLoginPreferences());
                                composerStartRestartGroup.updateRememberedValue(loginState16);
                                obj = loginState16;
                            }
                            loginState2 = (LoginState) obj;
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            i3 &= -113;
                        }
                        if (i9 != 0) {
                            function2 = null;
                        }
                        if (i4 != 0) {
                            z2 = false;
                        }
                        if (i6 != 0) {
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432188450, "CC(remember):WorkbenchApp.kt#9igjgp");
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = new Function0() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda36
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            function6 = (Function0) objRememberedValue;
                            function7 = function2;
                        } else {
                            function7 = function2;
                            function6 = function3;
                        }
                    } else {
                        if ((i2 & 2) != 0) {
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432183144, "CC(remember):WorkbenchApp.kt#9igjgp");
                            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                            obj = objRememberedValue2;
                            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                LoginState loginState17 = new LoginState();
                                loginState17.initialize(new MemoryLoginPreferences());
                                composerStartRestartGroup.updateRememberedValue(loginState17);
                                obj = loginState17;
                            }
                            loginState2 = (LoginState) obj;
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            i3 &= -113;
                        }
                        if (i9 != 0) {
                            function2 = null;
                        }
                        if (i4 != 0) {
                            z2 = false;
                        }
                        if (i6 != 0) {
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432188450, "CC(remember):WorkbenchApp.kt#9igjgp");
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = new Function0() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda36
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            function6 = (Function0) objRememberedValue;
                            function7 = function2;
                        } else {
                            function7 = function2;
                            function6 = function3;
                        }
                    }
                    boolean z11 = z2;
                    LoginState loginState18 = loginState2;
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-66589312, i3, -1, "com.example.xie.workbench.WorkbenchApp (WorkbenchApp.kt:31)");
                    }
                    Object[] objArr116 = new Object[0];
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432190113, "CC(remember):WorkbenchApp.kt#9igjgp");
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue3 = new Function0() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda37
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    mutableState = (MutableState) RememberSaveableKt.rememberSaveable(objArr116, (Function0) objRememberedValue3, composerStartRestartGroup, 48);
                    Object[] objArr117 = new Object[0];
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432192705, "CC(remember):WorkbenchApp.kt#9igjgp");
                    objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue4 = new Function0() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda38
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    mutableState2 = (MutableState) RememberSaveableKt.rememberSaveable(objArr117, (Function0) objRememberedValue4, composerStartRestartGroup, 48);
                    Object[] objArr118 = new Object[0];
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432195225, "CC(remember):WorkbenchApp.kt#9igjgp");
                    objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue5 = new Function0() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda39
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    mutableState3 = (MutableState) RememberSaveableKt.rememberSaveable(objArr118, (Function0) objRememberedValue5, composerStartRestartGroup, 48);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432197049, "CC(remember):WorkbenchApp.kt#9igjgp");
                    zChanged = composerStartRestartGroup.changed(state);
                    objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                    if (zChanged) {
                        strWorkbenchApp$lambda$6 = WorkbenchApp$lambda$6(mutableState);
                        if (strWorkbenchApp$lambda$6 == null) {
                            objRememberedValue6 = null;
                        } else {
                            objRememberedValue6 = null;
                        }
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                    } else {
                        strWorkbenchApp$lambda$6 = WorkbenchApp$lambda$6(mutableState);
                        if (strWorkbenchApp$lambda$6 == null) {
                            objRememberedValue6 = null;
                        } else {
                            objRememberedValue6 = null;
                        }
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                    }
                    str = (String) objRememberedValue6;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432200764, "CC(remember):WorkbenchApp.kt#9igjgp");
                    zChanged2 = composerStartRestartGroup.changed(state);
                    objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                    if (zChanged2) {
                        if (str == null) {
                            z5 = false;
                        } else {
                            z5 = false;
                        }
                        objRememberedValue7 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(z5), null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                    } else {
                        if (str == null) {
                            z5 = false;
                        } else {
                            z5 = false;
                        }
                        objRememberedValue7 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(z5), null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                    }
                    mutableState4 = (MutableState) objRememberedValue7;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    Boolean boolValueOf11 = Boolean.valueOf(state.getStorageReady());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432205655, "CC(remember):WorkbenchApp.kt#9igjgp");
                    zChanged3 = composerStartRestartGroup.changed(mutableState4) | composerStartRestartGroup.changedInstance(state) | composerStartRestartGroup.changed(str) | composerStartRestartGroup.changed(mutableState3) | composerStartRestartGroup.changed(mutableState2);
                    workbenchAppKt$WorkbenchApp$3$1RememberedValue = composerStartRestartGroup.rememberedValue();
                    if (zChanged3) {
                        mutableState5 = mutableState3;
                        mutableState6 = mutableState4;
                        str2 = "CC(remember):WorkbenchApp.kt#9igjgp";
                        workbenchAppKt$WorkbenchApp$3$1RememberedValue = new WorkbenchAppKt$WorkbenchApp$3$1(state, str, mutableState6, mutableState5, mutableState2, null);
                        composerStartRestartGroup.updateRememberedValue(workbenchAppKt$WorkbenchApp$3$1RememberedValue);
                    } else {
                        mutableState5 = mutableState3;
                        mutableState6 = mutableState4;
                        str2 = "CC(remember):WorkbenchApp.kt#9igjgp";
                        workbenchAppKt$WorkbenchApp$3$1RememberedValue = new WorkbenchAppKt$WorkbenchApp$3$1(state, str, mutableState6, mutableState5, mutableState2, null);
                        composerStartRestartGroup.updateRememberedValue(workbenchAppKt$WorkbenchApp$3$1RememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    int i15 = i3 & 14;
                    EffectsKt.LaunchedEffect(state, boolValueOf11, (Function2) workbenchAppKt$WorkbenchApp$3$1RememberedValue, composerStartRestartGroup, i15);
                    Object[] objArr119 = new Object[0];
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432223801, str2);
                    objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue8 = new Function0() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda40
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    mutableState7 = (MutableState) RememberSaveableKt.rememberSaveable(objArr119, (Function0) objRememberedValue8, composerStartRestartGroup, 48);
                    Object[] objArr1110 = new Object[0];
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432226137, str2);
                    objRememberedValue9 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue9 = new Function0() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda41
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    mutableState8 = (MutableState) RememberSaveableKt.rememberSaveable(objArr1110, (Function0) objRememberedValue9, composerStartRestartGroup, 48);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432227763, str2);
                    objRememberedValue10 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                        if (!WorkbenchApp$lambda$24(mutableState7)) {
                            objRememberedValue10 = null;
                        } else if (WorkbenchApp$lambda$28(mutableState8)) {
                            objRememberedValue10 = "lessonAppend";
                        } else {
                            objRememberedValue10 = "lessonAdd";
                        }
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                    }
                    str3 = (String) objRememberedValue10;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432232233, str2);
                    zChanged4 = composerStartRestartGroup.changed(state);
                    final MutableState mutableState15 = mutableState6;
                    objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                    if (zChanged4) {
                        objRememberedValue11 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                    } else {
                        objRememberedValue11 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                    }
                    mutableState9 = (MutableState) objRememberedValue11;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    Boolean boolValueOf12 = Boolean.valueOf(state.getStorageReady());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432235249, str2);
                    zChanged5 = composerStartRestartGroup.changed(mutableState9) | composerStartRestartGroup.changedInstance(state);
                    Function0<Unit> function13 = function7;
                    workbenchAppKt$WorkbenchApp$4$1RememberedValue = composerStartRestartGroup.rememberedValue();
                    if (zChanged5) {
                        workbenchAppKt$WorkbenchApp$4$1RememberedValue = new WorkbenchAppKt$WorkbenchApp$4$1(str3, state, mutableState9, null);
                        composerStartRestartGroup.updateRememberedValue(workbenchAppKt$WorkbenchApp$4$1RememberedValue);
                    } else {
                        workbenchAppKt$WorkbenchApp$4$1RememberedValue = new WorkbenchAppKt$WorkbenchApp$4$1(str3, state, mutableState9, null);
                        composerStartRestartGroup.updateRememberedValue(workbenchAppKt$WorkbenchApp$4$1RememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    EffectsKt.LaunchedEffect(state, boolValueOf12, (Function2) workbenchAppKt$WorkbenchApp$4$1RememberedValue, composerStartRestartGroup, i15);
                    ProvidedValue[] providedValueArr6 = new ProvidedValue[2];
                    ProvidableCompositionLocal<Function1<Boolean, Unit>> localLessonImportRecovery6 = LessonCameraKt.getLocalLessonImportRecovery();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432245978, str2);
                    zChanged6 = composerStartRestartGroup.changed(mutableState7) | composerStartRestartGroup.changed(mutableState8) | composerStartRestartGroup.changedInstance(state);
                    objRememberedValue12 = composerStartRestartGroup.rememberedValue();
                    if (zChanged6) {
                        objRememberedValue12 = new Function1() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda42
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return WorkbenchAppKt.WorkbenchApp$lambda$36$lambda$35(state, mutableState7, mutableState8, ((Boolean) obj2).booleanValue());
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue12);
                    } else {
                        objRememberedValue12 = new Function1() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda42
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return WorkbenchAppKt.WorkbenchApp$lambda$36$lambda$35(state, mutableState7, mutableState8, ((Boolean) obj2).booleanValue());
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue12);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    providedValueArr6[0] = localLessonImportRecovery6.provides((Function1) objRememberedValue12);
                    ProvidableCompositionLocal<Function2<String, String, Unit>> localTablePdfRecovery6 = TableOpenSheetKt.getLocalTablePdfRecovery();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432251098, str2);
                    zChanged7 = composerStartRestartGroup.changed(mutableState2) | composerStartRestartGroup.changedInstance(state) | composerStartRestartGroup.changed(r21) | composerStartRestartGroup.changed(mutableState5);
                    objRememberedValue13 = composerStartRestartGroup.rememberedValue();
                    if (zChanged7) {
                        objRememberedValue13 = new Function2() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda43
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj2, Object obj3) {
                                return WorkbenchAppKt.WorkbenchApp$lambda$39$lambda$38(state, mutableState2, mutableState, mutableState5, (String) obj2, (String) obj3);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue13);
                    } else {
                        objRememberedValue13 = new Function2() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda43
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj2, Object obj3) {
                                return WorkbenchAppKt.WorkbenchApp$lambda$39$lambda$38(state, mutableState2, mutableState, mutableState5, (String) obj2, (String) obj3);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue13);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    providedValueArr6[1] = localTablePdfRecovery6.provides((Function2) objRememberedValue13);
                    loginState3 = loginState18;
                    function4 = function13;
                    z4 = z11;
                    function5 = function6;
                    CompositionLocalKt.CompositionLocalProvider((ProvidedValue<?>[]) providedValueArr6, ComposableLambdaKt.rememberComposableLambda(1123152064, true, new Function2() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda45
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return WorkbenchAppKt.WorkbenchApp$lambda$41(state, loginState3, function4, z4, function5, mutableState15, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, ProvidedValue.$stable | 48);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    loginState3 = loginState2;
                    function4 = function2;
                    z4 = z2;
                    function5 = function3;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda46
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return WorkbenchAppKt.WorkbenchApp$lambda$42(state, loginState3, function4, z4, function5, i, i2, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    });
                }
            }
            i3 |= 24576;
            function3 = function1;
            if ((i3 & 9363) != 9362) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (composerStartRestartGroup.shouldExecute(z3, i3 & 1)) {
                composerStartRestartGroup.startDefaults();
                ComposerKt.sourceInformation(composerStartRestartGroup, "30@1318L72,31@1486L2");
                if ((i & 1) != 0) {
                    if ((i2 & 2) != 0) {
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432183144, "CC(remember):WorkbenchApp.kt#9igjgp");
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        obj = objRememberedValue2;
                        if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            LoginState loginState19 = new LoginState();
                            loginState19.initialize(new MemoryLoginPreferences());
                            composerStartRestartGroup.updateRememberedValue(loginState19);
                            obj = loginState19;
                        }
                        loginState2 = (LoginState) obj;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        i3 &= -113;
                    }
                    if (i9 != 0) {
                        function2 = null;
                    }
                    if (i4 != 0) {
                        z2 = false;
                    }
                    if (i6 != 0) {
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432188450, "CC(remember):WorkbenchApp.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = new Function0() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda36
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        function6 = (Function0) objRememberedValue;
                        function7 = function2;
                    } else {
                        function7 = function2;
                        function6 = function3;
                    }
                } else {
                    if ((i2 & 2) != 0) {
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432183144, "CC(remember):WorkbenchApp.kt#9igjgp");
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        obj = objRememberedValue2;
                        if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            LoginState loginState110 = new LoginState();
                            loginState110.initialize(new MemoryLoginPreferences());
                            composerStartRestartGroup.updateRememberedValue(loginState110);
                            obj = loginState110;
                        }
                        loginState2 = (LoginState) obj;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        i3 &= -113;
                    }
                    if (i9 != 0) {
                        function2 = null;
                    }
                    if (i4 != 0) {
                        z2 = false;
                    }
                    if (i6 != 0) {
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432188450, "CC(remember):WorkbenchApp.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = new Function0() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda36
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        function6 = (Function0) objRememberedValue;
                        function7 = function2;
                    } else {
                        function7 = function2;
                        function6 = function3;
                    }
                }
                boolean z12 = z2;
                LoginState loginState111 = loginState2;
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-66589312, i3, -1, "com.example.xie.workbench.WorkbenchApp (WorkbenchApp.kt:31)");
                }
                Object[] objArr1111 = new Object[0];
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432190113, "CC(remember):WorkbenchApp.kt#9igjgp");
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new Function0() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda37
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                mutableState = (MutableState) RememberSaveableKt.rememberSaveable(objArr1111, (Function0) objRememberedValue3, composerStartRestartGroup, 48);
                Object[] objArr1112 = new Object[0];
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432192705, "CC(remember):WorkbenchApp.kt#9igjgp");
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = new Function0() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda38
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                mutableState2 = (MutableState) RememberSaveableKt.rememberSaveable(objArr1112, (Function0) objRememberedValue4, composerStartRestartGroup, 48);
                Object[] objArr1113 = new Object[0];
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432195225, "CC(remember):WorkbenchApp.kt#9igjgp");
                objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue5 = new Function0() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda39
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                mutableState3 = (MutableState) RememberSaveableKt.rememberSaveable(objArr1113, (Function0) objRememberedValue5, composerStartRestartGroup, 48);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432197049, "CC(remember):WorkbenchApp.kt#9igjgp");
                zChanged = composerStartRestartGroup.changed(state);
                objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                if (zChanged) {
                    strWorkbenchApp$lambda$6 = WorkbenchApp$lambda$6(mutableState);
                    if (strWorkbenchApp$lambda$6 == null) {
                        objRememberedValue6 = null;
                    } else {
                        objRememberedValue6 = null;
                    }
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                } else {
                    strWorkbenchApp$lambda$6 = WorkbenchApp$lambda$6(mutableState);
                    if (strWorkbenchApp$lambda$6 == null) {
                        objRememberedValue6 = null;
                    } else {
                        objRememberedValue6 = null;
                    }
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                }
                str = (String) objRememberedValue6;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432200764, "CC(remember):WorkbenchApp.kt#9igjgp");
                zChanged2 = composerStartRestartGroup.changed(state);
                objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                if (zChanged2) {
                    if (str == null) {
                        z5 = false;
                    } else {
                        z5 = false;
                    }
                    objRememberedValue7 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(z5), null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                } else {
                    if (str == null) {
                        z5 = false;
                    } else {
                        z5 = false;
                    }
                    objRememberedValue7 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(z5), null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                }
                mutableState4 = (MutableState) objRememberedValue7;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                Boolean boolValueOf13 = Boolean.valueOf(state.getStorageReady());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432205655, "CC(remember):WorkbenchApp.kt#9igjgp");
                zChanged3 = composerStartRestartGroup.changed(mutableState4) | composerStartRestartGroup.changedInstance(state) | composerStartRestartGroup.changed(str) | composerStartRestartGroup.changed(mutableState3) | composerStartRestartGroup.changed(mutableState2);
                workbenchAppKt$WorkbenchApp$3$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChanged3) {
                    mutableState5 = mutableState3;
                    mutableState6 = mutableState4;
                    str2 = "CC(remember):WorkbenchApp.kt#9igjgp";
                    workbenchAppKt$WorkbenchApp$3$1RememberedValue = new WorkbenchAppKt$WorkbenchApp$3$1(state, str, mutableState6, mutableState5, mutableState2, null);
                    composerStartRestartGroup.updateRememberedValue(workbenchAppKt$WorkbenchApp$3$1RememberedValue);
                } else {
                    mutableState5 = mutableState3;
                    mutableState6 = mutableState4;
                    str2 = "CC(remember):WorkbenchApp.kt#9igjgp";
                    workbenchAppKt$WorkbenchApp$3$1RememberedValue = new WorkbenchAppKt$WorkbenchApp$3$1(state, str, mutableState6, mutableState5, mutableState2, null);
                    composerStartRestartGroup.updateRememberedValue(workbenchAppKt$WorkbenchApp$3$1RememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                int i16 = i3 & 14;
                EffectsKt.LaunchedEffect(state, boolValueOf13, (Function2) workbenchAppKt$WorkbenchApp$3$1RememberedValue, composerStartRestartGroup, i16);
                Object[] objArr1114 = new Object[0];
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432223801, str2);
                objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue8 = new Function0() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda40
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                mutableState7 = (MutableState) RememberSaveableKt.rememberSaveable(objArr1114, (Function0) objRememberedValue8, composerStartRestartGroup, 48);
                Object[] objArr1115 = new Object[0];
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432226137, str2);
                objRememberedValue9 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue9 = new Function0() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda41
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                mutableState8 = (MutableState) RememberSaveableKt.rememberSaveable(objArr1115, (Function0) objRememberedValue9, composerStartRestartGroup, 48);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432227763, str2);
                objRememberedValue10 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                    if (!WorkbenchApp$lambda$24(mutableState7)) {
                        objRememberedValue10 = null;
                    } else if (WorkbenchApp$lambda$28(mutableState8)) {
                        objRememberedValue10 = "lessonAppend";
                    } else {
                        objRememberedValue10 = "lessonAdd";
                    }
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                }
                str3 = (String) objRememberedValue10;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432232233, str2);
                zChanged4 = composerStartRestartGroup.changed(state);
                final MutableState mutableState16 = mutableState6;
                objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                if (zChanged4) {
                    objRememberedValue11 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                } else {
                    objRememberedValue11 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                }
                mutableState9 = (MutableState) objRememberedValue11;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                Boolean boolValueOf14 = Boolean.valueOf(state.getStorageReady());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432235249, str2);
                zChanged5 = composerStartRestartGroup.changed(mutableState9) | composerStartRestartGroup.changedInstance(state);
                Function0<Unit> function14 = function7;
                workbenchAppKt$WorkbenchApp$4$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChanged5) {
                    workbenchAppKt$WorkbenchApp$4$1RememberedValue = new WorkbenchAppKt$WorkbenchApp$4$1(str3, state, mutableState9, null);
                    composerStartRestartGroup.updateRememberedValue(workbenchAppKt$WorkbenchApp$4$1RememberedValue);
                } else {
                    workbenchAppKt$WorkbenchApp$4$1RememberedValue = new WorkbenchAppKt$WorkbenchApp$4$1(str3, state, mutableState9, null);
                    composerStartRestartGroup.updateRememberedValue(workbenchAppKt$WorkbenchApp$4$1RememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                EffectsKt.LaunchedEffect(state, boolValueOf14, (Function2) workbenchAppKt$WorkbenchApp$4$1RememberedValue, composerStartRestartGroup, i16);
                ProvidedValue[] providedValueArr7 = new ProvidedValue[2];
                ProvidableCompositionLocal<Function1<Boolean, Unit>> localLessonImportRecovery7 = LessonCameraKt.getLocalLessonImportRecovery();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432245978, str2);
                zChanged6 = composerStartRestartGroup.changed(mutableState7) | composerStartRestartGroup.changed(mutableState8) | composerStartRestartGroup.changedInstance(state);
                objRememberedValue12 = composerStartRestartGroup.rememberedValue();
                if (zChanged6) {
                    objRememberedValue12 = new Function1() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda42
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return WorkbenchAppKt.WorkbenchApp$lambda$36$lambda$35(state, mutableState7, mutableState8, ((Boolean) obj2).booleanValue());
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue12);
                } else {
                    objRememberedValue12 = new Function1() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda42
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return WorkbenchAppKt.WorkbenchApp$lambda$36$lambda$35(state, mutableState7, mutableState8, ((Boolean) obj2).booleanValue());
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue12);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                providedValueArr7[0] = localLessonImportRecovery7.provides((Function1) objRememberedValue12);
                ProvidableCompositionLocal<Function2<String, String, Unit>> localTablePdfRecovery7 = TableOpenSheetKt.getLocalTablePdfRecovery();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432251098, str2);
                zChanged7 = composerStartRestartGroup.changed(mutableState2) | composerStartRestartGroup.changedInstance(state) | composerStartRestartGroup.changed(r21) | composerStartRestartGroup.changed(mutableState5);
                objRememberedValue13 = composerStartRestartGroup.rememberedValue();
                if (zChanged7) {
                    objRememberedValue13 = new Function2() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda43
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return WorkbenchAppKt.WorkbenchApp$lambda$39$lambda$38(state, mutableState2, mutableState, mutableState5, (String) obj2, (String) obj3);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue13);
                } else {
                    objRememberedValue13 = new Function2() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda43
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return WorkbenchAppKt.WorkbenchApp$lambda$39$lambda$38(state, mutableState2, mutableState, mutableState5, (String) obj2, (String) obj3);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue13);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                providedValueArr7[1] = localTablePdfRecovery7.provides((Function2) objRememberedValue13);
                loginState3 = loginState111;
                function4 = function14;
                z4 = z12;
                function5 = function6;
                CompositionLocalKt.CompositionLocalProvider((ProvidedValue<?>[]) providedValueArr7, ComposableLambdaKt.rememberComposableLambda(1123152064, true, new Function2() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda45
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return WorkbenchAppKt.WorkbenchApp$lambda$41(state, loginState3, function4, z4, function5, mutableState16, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, ProvidedValue.$stable | 48);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                loginState3 = loginState2;
                function4 = function2;
                z4 = z2;
                function5 = function3;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda46
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return WorkbenchAppKt.WorkbenchApp$lambda$42(state, loginState3, function4, z4, function5, i, i2, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        z2 = z;
        i6 = i2 & 16;
        if (i6 != 0) {
            if ((i & 24576) == 0) {
                function3 = function1;
                if (composerStartRestartGroup.changedInstance(function3)) {
                    i7 = 16384;
                } else {
                    i7 = 8192;
                }
                i3 |= i7;
            }
            if ((i3 & 9363) != 9362) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (composerStartRestartGroup.shouldExecute(z3, i3 & 1)) {
                composerStartRestartGroup.startDefaults();
                ComposerKt.sourceInformation(composerStartRestartGroup, "30@1318L72,31@1486L2");
                if ((i & 1) != 0) {
                    if ((i2 & 2) != 0) {
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432183144, "CC(remember):WorkbenchApp.kt#9igjgp");
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        obj = objRememberedValue2;
                        if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            LoginState loginState112 = new LoginState();
                            loginState112.initialize(new MemoryLoginPreferences());
                            composerStartRestartGroup.updateRememberedValue(loginState112);
                            obj = loginState112;
                        }
                        loginState2 = (LoginState) obj;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        i3 &= -113;
                    }
                    if (i9 != 0) {
                        function2 = null;
                    }
                    if (i4 != 0) {
                        z2 = false;
                    }
                    if (i6 != 0) {
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432188450, "CC(remember):WorkbenchApp.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = new Function0() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda36
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        function6 = (Function0) objRememberedValue;
                        function7 = function2;
                    } else {
                        function7 = function2;
                        function6 = function3;
                    }
                } else {
                    if ((i2 & 2) != 0) {
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432183144, "CC(remember):WorkbenchApp.kt#9igjgp");
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        obj = objRememberedValue2;
                        if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            LoginState loginState113 = new LoginState();
                            loginState113.initialize(new MemoryLoginPreferences());
                            composerStartRestartGroup.updateRememberedValue(loginState113);
                            obj = loginState113;
                        }
                        loginState2 = (LoginState) obj;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        i3 &= -113;
                    }
                    if (i9 != 0) {
                        function2 = null;
                    }
                    if (i4 != 0) {
                        z2 = false;
                    }
                    if (i6 != 0) {
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432188450, "CC(remember):WorkbenchApp.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = new Function0() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda36
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        function6 = (Function0) objRememberedValue;
                        function7 = function2;
                    } else {
                        function7 = function2;
                        function6 = function3;
                    }
                }
                boolean z13 = z2;
                LoginState loginState114 = loginState2;
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-66589312, i3, -1, "com.example.xie.workbench.WorkbenchApp (WorkbenchApp.kt:31)");
                }
                Object[] objArr1116 = new Object[0];
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432190113, "CC(remember):WorkbenchApp.kt#9igjgp");
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new Function0() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda37
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                mutableState = (MutableState) RememberSaveableKt.rememberSaveable(objArr1116, (Function0) objRememberedValue3, composerStartRestartGroup, 48);
                Object[] objArr1117 = new Object[0];
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432192705, "CC(remember):WorkbenchApp.kt#9igjgp");
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = new Function0() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda38
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                mutableState2 = (MutableState) RememberSaveableKt.rememberSaveable(objArr1117, (Function0) objRememberedValue4, composerStartRestartGroup, 48);
                Object[] objArr1118 = new Object[0];
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432195225, "CC(remember):WorkbenchApp.kt#9igjgp");
                objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue5 = new Function0() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda39
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                mutableState3 = (MutableState) RememberSaveableKt.rememberSaveable(objArr1118, (Function0) objRememberedValue5, composerStartRestartGroup, 48);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432197049, "CC(remember):WorkbenchApp.kt#9igjgp");
                zChanged = composerStartRestartGroup.changed(state);
                objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                if (zChanged) {
                    strWorkbenchApp$lambda$6 = WorkbenchApp$lambda$6(mutableState);
                    if (strWorkbenchApp$lambda$6 == null) {
                        objRememberedValue6 = null;
                    } else {
                        objRememberedValue6 = null;
                    }
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                } else {
                    strWorkbenchApp$lambda$6 = WorkbenchApp$lambda$6(mutableState);
                    if (strWorkbenchApp$lambda$6 == null) {
                        objRememberedValue6 = null;
                    } else {
                        objRememberedValue6 = null;
                    }
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                }
                str = (String) objRememberedValue6;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432200764, "CC(remember):WorkbenchApp.kt#9igjgp");
                zChanged2 = composerStartRestartGroup.changed(state);
                objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                if (zChanged2) {
                    if (str == null) {
                        z5 = false;
                    } else {
                        z5 = false;
                    }
                    objRememberedValue7 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(z5), null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                } else {
                    if (str == null) {
                        z5 = false;
                    } else {
                        z5 = false;
                    }
                    objRememberedValue7 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(z5), null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                }
                mutableState4 = (MutableState) objRememberedValue7;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                Boolean boolValueOf15 = Boolean.valueOf(state.getStorageReady());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432205655, "CC(remember):WorkbenchApp.kt#9igjgp");
                zChanged3 = composerStartRestartGroup.changed(mutableState4) | composerStartRestartGroup.changedInstance(state) | composerStartRestartGroup.changed(str) | composerStartRestartGroup.changed(mutableState3) | composerStartRestartGroup.changed(mutableState2);
                workbenchAppKt$WorkbenchApp$3$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChanged3) {
                    mutableState5 = mutableState3;
                    mutableState6 = mutableState4;
                    str2 = "CC(remember):WorkbenchApp.kt#9igjgp";
                    workbenchAppKt$WorkbenchApp$3$1RememberedValue = new WorkbenchAppKt$WorkbenchApp$3$1(state, str, mutableState6, mutableState5, mutableState2, null);
                    composerStartRestartGroup.updateRememberedValue(workbenchAppKt$WorkbenchApp$3$1RememberedValue);
                } else {
                    mutableState5 = mutableState3;
                    mutableState6 = mutableState4;
                    str2 = "CC(remember):WorkbenchApp.kt#9igjgp";
                    workbenchAppKt$WorkbenchApp$3$1RememberedValue = new WorkbenchAppKt$WorkbenchApp$3$1(state, str, mutableState6, mutableState5, mutableState2, null);
                    composerStartRestartGroup.updateRememberedValue(workbenchAppKt$WorkbenchApp$3$1RememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                int i17 = i3 & 14;
                EffectsKt.LaunchedEffect(state, boolValueOf15, (Function2) workbenchAppKt$WorkbenchApp$3$1RememberedValue, composerStartRestartGroup, i17);
                Object[] objArr1119 = new Object[0];
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432223801, str2);
                objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue8 = new Function0() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda40
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                mutableState7 = (MutableState) RememberSaveableKt.rememberSaveable(objArr1119, (Function0) objRememberedValue8, composerStartRestartGroup, 48);
                Object[] objArr11110 = new Object[0];
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432226137, str2);
                objRememberedValue9 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue9 = new Function0() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda41
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                mutableState8 = (MutableState) RememberSaveableKt.rememberSaveable(objArr11110, (Function0) objRememberedValue9, composerStartRestartGroup, 48);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432227763, str2);
                objRememberedValue10 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                    if (!WorkbenchApp$lambda$24(mutableState7)) {
                        objRememberedValue10 = null;
                    } else if (WorkbenchApp$lambda$28(mutableState8)) {
                        objRememberedValue10 = "lessonAppend";
                    } else {
                        objRememberedValue10 = "lessonAdd";
                    }
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                }
                str3 = (String) objRememberedValue10;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432232233, str2);
                zChanged4 = composerStartRestartGroup.changed(state);
                final MutableState mutableState17 = mutableState6;
                objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                if (zChanged4) {
                    objRememberedValue11 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                } else {
                    objRememberedValue11 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                }
                mutableState9 = (MutableState) objRememberedValue11;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                Boolean boolValueOf16 = Boolean.valueOf(state.getStorageReady());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432235249, str2);
                zChanged5 = composerStartRestartGroup.changed(mutableState9) | composerStartRestartGroup.changedInstance(state);
                Function0<Unit> function15 = function7;
                workbenchAppKt$WorkbenchApp$4$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChanged5) {
                    workbenchAppKt$WorkbenchApp$4$1RememberedValue = new WorkbenchAppKt$WorkbenchApp$4$1(str3, state, mutableState9, null);
                    composerStartRestartGroup.updateRememberedValue(workbenchAppKt$WorkbenchApp$4$1RememberedValue);
                } else {
                    workbenchAppKt$WorkbenchApp$4$1RememberedValue = new WorkbenchAppKt$WorkbenchApp$4$1(str3, state, mutableState9, null);
                    composerStartRestartGroup.updateRememberedValue(workbenchAppKt$WorkbenchApp$4$1RememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                EffectsKt.LaunchedEffect(state, boolValueOf16, (Function2) workbenchAppKt$WorkbenchApp$4$1RememberedValue, composerStartRestartGroup, i17);
                ProvidedValue[] providedValueArr8 = new ProvidedValue[2];
                ProvidableCompositionLocal<Function1<Boolean, Unit>> localLessonImportRecovery8 = LessonCameraKt.getLocalLessonImportRecovery();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432245978, str2);
                zChanged6 = composerStartRestartGroup.changed(mutableState7) | composerStartRestartGroup.changed(mutableState8) | composerStartRestartGroup.changedInstance(state);
                objRememberedValue12 = composerStartRestartGroup.rememberedValue();
                if (zChanged6) {
                    objRememberedValue12 = new Function1() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda42
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return WorkbenchAppKt.WorkbenchApp$lambda$36$lambda$35(state, mutableState7, mutableState8, ((Boolean) obj2).booleanValue());
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue12);
                } else {
                    objRememberedValue12 = new Function1() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda42
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return WorkbenchAppKt.WorkbenchApp$lambda$36$lambda$35(state, mutableState7, mutableState8, ((Boolean) obj2).booleanValue());
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue12);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                providedValueArr8[0] = localLessonImportRecovery8.provides((Function1) objRememberedValue12);
                ProvidableCompositionLocal<Function2<String, String, Unit>> localTablePdfRecovery8 = TableOpenSheetKt.getLocalTablePdfRecovery();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432251098, str2);
                zChanged7 = composerStartRestartGroup.changed(mutableState2) | composerStartRestartGroup.changedInstance(state) | composerStartRestartGroup.changed(r21) | composerStartRestartGroup.changed(mutableState5);
                objRememberedValue13 = composerStartRestartGroup.rememberedValue();
                if (zChanged7) {
                    objRememberedValue13 = new Function2() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda43
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return WorkbenchAppKt.WorkbenchApp$lambda$39$lambda$38(state, mutableState2, mutableState, mutableState5, (String) obj2, (String) obj3);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue13);
                } else {
                    objRememberedValue13 = new Function2() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda43
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return WorkbenchAppKt.WorkbenchApp$lambda$39$lambda$38(state, mutableState2, mutableState, mutableState5, (String) obj2, (String) obj3);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue13);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                providedValueArr8[1] = localTablePdfRecovery8.provides((Function2) objRememberedValue13);
                loginState3 = loginState114;
                function4 = function15;
                z4 = z13;
                function5 = function6;
                CompositionLocalKt.CompositionLocalProvider((ProvidedValue<?>[]) providedValueArr8, ComposableLambdaKt.rememberComposableLambda(1123152064, true, new Function2() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda45
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return WorkbenchAppKt.WorkbenchApp$lambda$41(state, loginState3, function4, z4, function5, mutableState17, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, ProvidedValue.$stable | 48);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                loginState3 = loginState2;
                function4 = function2;
                z4 = z2;
                function5 = function3;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda46
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return WorkbenchAppKt.WorkbenchApp$lambda$42(state, loginState3, function4, z4, function5, i, i2, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                });
            }
        }
        i3 |= 24576;
        function3 = function1;
        if ((i3 & 9363) != 9362) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (composerStartRestartGroup.shouldExecute(z3, i3 & 1)) {
            composerStartRestartGroup.startDefaults();
            ComposerKt.sourceInformation(composerStartRestartGroup, "30@1318L72,31@1486L2");
            if ((i & 1) != 0) {
                if ((i2 & 2) != 0) {
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432183144, "CC(remember):WorkbenchApp.kt#9igjgp");
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    obj = objRememberedValue2;
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        LoginState loginState115 = new LoginState();
                        loginState115.initialize(new MemoryLoginPreferences());
                        composerStartRestartGroup.updateRememberedValue(loginState115);
                        obj = loginState115;
                    }
                    loginState2 = (LoginState) obj;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    i3 &= -113;
                }
                if (i9 != 0) {
                    function2 = null;
                }
                if (i4 != 0) {
                    z2 = false;
                }
                if (i6 != 0) {
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432188450, "CC(remember):WorkbenchApp.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function0() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda36
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    function6 = (Function0) objRememberedValue;
                    function7 = function2;
                } else {
                    function7 = function2;
                    function6 = function3;
                }
            } else {
                if ((i2 & 2) != 0) {
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432183144, "CC(remember):WorkbenchApp.kt#9igjgp");
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    obj = objRememberedValue2;
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        LoginState loginState116 = new LoginState();
                        loginState116.initialize(new MemoryLoginPreferences());
                        composerStartRestartGroup.updateRememberedValue(loginState116);
                        obj = loginState116;
                    }
                    loginState2 = (LoginState) obj;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    i3 &= -113;
                }
                if (i9 != 0) {
                    function2 = null;
                }
                if (i4 != 0) {
                    z2 = false;
                }
                if (i6 != 0) {
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432188450, "CC(remember):WorkbenchApp.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function0() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda36
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    function6 = (Function0) objRememberedValue;
                    function7 = function2;
                } else {
                    function7 = function2;
                    function6 = function3;
                }
            }
            boolean z14 = z2;
            LoginState loginState117 = loginState2;
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-66589312, i3, -1, "com.example.xie.workbench.WorkbenchApp (WorkbenchApp.kt:31)");
            }
            Object[] objArr11111 = new Object[0];
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432190113, "CC(remember):WorkbenchApp.kt#9igjgp");
            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function0() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda37
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            mutableState = (MutableState) RememberSaveableKt.rememberSaveable(objArr11111, (Function0) objRememberedValue3, composerStartRestartGroup, 48);
            Object[] objArr11112 = new Object[0];
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432192705, "CC(remember):WorkbenchApp.kt#9igjgp");
            objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = new Function0() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda38
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            mutableState2 = (MutableState) RememberSaveableKt.rememberSaveable(objArr11112, (Function0) objRememberedValue4, composerStartRestartGroup, 48);
            Object[] objArr11113 = new Object[0];
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432195225, "CC(remember):WorkbenchApp.kt#9igjgp");
            objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = new Function0() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda39
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            mutableState3 = (MutableState) RememberSaveableKt.rememberSaveable(objArr11113, (Function0) objRememberedValue5, composerStartRestartGroup, 48);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432197049, "CC(remember):WorkbenchApp.kt#9igjgp");
            zChanged = composerStartRestartGroup.changed(state);
            objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (zChanged) {
                strWorkbenchApp$lambda$6 = WorkbenchApp$lambda$6(mutableState);
                if (strWorkbenchApp$lambda$6 == null) {
                    objRememberedValue6 = null;
                } else {
                    objRememberedValue6 = null;
                }
                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
            } else {
                strWorkbenchApp$lambda$6 = WorkbenchApp$lambda$6(mutableState);
                if (strWorkbenchApp$lambda$6 == null) {
                    objRememberedValue6 = null;
                } else {
                    objRememberedValue6 = null;
                }
                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
            }
            str = (String) objRememberedValue6;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432200764, "CC(remember):WorkbenchApp.kt#9igjgp");
            zChanged2 = composerStartRestartGroup.changed(state);
            objRememberedValue7 = composerStartRestartGroup.rememberedValue();
            if (zChanged2) {
                if (str == null) {
                    z5 = false;
                } else {
                    z5 = false;
                }
                objRememberedValue7 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(z5), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
            } else {
                if (str == null) {
                    z5 = false;
                } else {
                    z5 = false;
                }
                objRememberedValue7 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(z5), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
            }
            mutableState4 = (MutableState) objRememberedValue7;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Boolean boolValueOf17 = Boolean.valueOf(state.getStorageReady());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432205655, "CC(remember):WorkbenchApp.kt#9igjgp");
            zChanged3 = composerStartRestartGroup.changed(mutableState4) | composerStartRestartGroup.changedInstance(state) | composerStartRestartGroup.changed(str) | composerStartRestartGroup.changed(mutableState3) | composerStartRestartGroup.changed(mutableState2);
            workbenchAppKt$WorkbenchApp$3$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged3) {
                mutableState5 = mutableState3;
                mutableState6 = mutableState4;
                str2 = "CC(remember):WorkbenchApp.kt#9igjgp";
                workbenchAppKt$WorkbenchApp$3$1RememberedValue = new WorkbenchAppKt$WorkbenchApp$3$1(state, str, mutableState6, mutableState5, mutableState2, null);
                composerStartRestartGroup.updateRememberedValue(workbenchAppKt$WorkbenchApp$3$1RememberedValue);
            } else {
                mutableState5 = mutableState3;
                mutableState6 = mutableState4;
                str2 = "CC(remember):WorkbenchApp.kt#9igjgp";
                workbenchAppKt$WorkbenchApp$3$1RememberedValue = new WorkbenchAppKt$WorkbenchApp$3$1(state, str, mutableState6, mutableState5, mutableState2, null);
                composerStartRestartGroup.updateRememberedValue(workbenchAppKt$WorkbenchApp$3$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            int i18 = i3 & 14;
            EffectsKt.LaunchedEffect(state, boolValueOf17, (Function2) workbenchAppKt$WorkbenchApp$3$1RememberedValue, composerStartRestartGroup, i18);
            Object[] objArr11114 = new Object[0];
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432223801, str2);
            objRememberedValue8 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue8 = new Function0() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda40
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            mutableState7 = (MutableState) RememberSaveableKt.rememberSaveable(objArr11114, (Function0) objRememberedValue8, composerStartRestartGroup, 48);
            Object[] objArr11115 = new Object[0];
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432226137, str2);
            objRememberedValue9 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue9 = new Function0() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda41
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            mutableState8 = (MutableState) RememberSaveableKt.rememberSaveable(objArr11115, (Function0) objRememberedValue9, composerStartRestartGroup, 48);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432227763, str2);
            objRememberedValue10 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                if (!WorkbenchApp$lambda$24(mutableState7)) {
                    objRememberedValue10 = null;
                } else if (WorkbenchApp$lambda$28(mutableState8)) {
                    objRememberedValue10 = "lessonAppend";
                } else {
                    objRememberedValue10 = "lessonAdd";
                }
                composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
            }
            str3 = (String) objRememberedValue10;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432232233, str2);
            zChanged4 = composerStartRestartGroup.changed(state);
            final MutableState mutableState18 = mutableState6;
            objRememberedValue11 = composerStartRestartGroup.rememberedValue();
            if (zChanged4) {
                objRememberedValue11 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
            } else {
                objRememberedValue11 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
            }
            mutableState9 = (MutableState) objRememberedValue11;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Boolean boolValueOf18 = Boolean.valueOf(state.getStorageReady());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432235249, str2);
            zChanged5 = composerStartRestartGroup.changed(mutableState9) | composerStartRestartGroup.changedInstance(state);
            Function0<Unit> function16 = function7;
            workbenchAppKt$WorkbenchApp$4$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged5) {
                workbenchAppKt$WorkbenchApp$4$1RememberedValue = new WorkbenchAppKt$WorkbenchApp$4$1(str3, state, mutableState9, null);
                composerStartRestartGroup.updateRememberedValue(workbenchAppKt$WorkbenchApp$4$1RememberedValue);
            } else {
                workbenchAppKt$WorkbenchApp$4$1RememberedValue = new WorkbenchAppKt$WorkbenchApp$4$1(str3, state, mutableState9, null);
                composerStartRestartGroup.updateRememberedValue(workbenchAppKt$WorkbenchApp$4$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            EffectsKt.LaunchedEffect(state, boolValueOf18, (Function2) workbenchAppKt$WorkbenchApp$4$1RememberedValue, composerStartRestartGroup, i18);
            ProvidedValue[] providedValueArr9 = new ProvidedValue[2];
            ProvidableCompositionLocal<Function1<Boolean, Unit>> localLessonImportRecovery9 = LessonCameraKt.getLocalLessonImportRecovery();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432245978, str2);
            zChanged6 = composerStartRestartGroup.changed(mutableState7) | composerStartRestartGroup.changed(mutableState8) | composerStartRestartGroup.changedInstance(state);
            objRememberedValue12 = composerStartRestartGroup.rememberedValue();
            if (zChanged6) {
                objRememberedValue12 = new Function1() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda42
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return WorkbenchAppKt.WorkbenchApp$lambda$36$lambda$35(state, mutableState7, mutableState8, ((Boolean) obj2).booleanValue());
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue12);
            } else {
                objRememberedValue12 = new Function1() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda42
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return WorkbenchAppKt.WorkbenchApp$lambda$36$lambda$35(state, mutableState7, mutableState8, ((Boolean) obj2).booleanValue());
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue12);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            providedValueArr9[0] = localLessonImportRecovery9.provides((Function1) objRememberedValue12);
            ProvidableCompositionLocal<Function2<String, String, Unit>> localTablePdfRecovery9 = TableOpenSheetKt.getLocalTablePdfRecovery();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 432251098, str2);
            zChanged7 = composerStartRestartGroup.changed(mutableState2) | composerStartRestartGroup.changedInstance(state) | composerStartRestartGroup.changed(r21) | composerStartRestartGroup.changed(mutableState5);
            objRememberedValue13 = composerStartRestartGroup.rememberedValue();
            if (zChanged7) {
                objRememberedValue13 = new Function2() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda43
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return WorkbenchAppKt.WorkbenchApp$lambda$39$lambda$38(state, mutableState2, mutableState, mutableState5, (String) obj2, (String) obj3);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue13);
            } else {
                objRememberedValue13 = new Function2() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda43
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return WorkbenchAppKt.WorkbenchApp$lambda$39$lambda$38(state, mutableState2, mutableState, mutableState5, (String) obj2, (String) obj3);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue13);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            providedValueArr9[1] = localTablePdfRecovery9.provides((Function2) objRememberedValue13);
            loginState3 = loginState117;
            function4 = function16;
            z4 = z14;
            function5 = function6;
            CompositionLocalKt.CompositionLocalProvider((ProvidedValue<?>[]) providedValueArr9, ComposableLambdaKt.rememberComposableLambda(1123152064, true, new Function2() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda45
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return WorkbenchAppKt.WorkbenchApp$lambda$41(state, loginState3, function4, z4, function5, mutableState18, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, ProvidedValue.$stable | 48);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            loginState3 = loginState2;
            function4 = function2;
            z4 = z2;
            function5 = function3;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda46
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return WorkbenchAppKt.WorkbenchApp$lambda$42(state, loginState3, function4, z4, function5, i, i2, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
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
        String strWorkbenchApp$lambda$10;
        AuthenticationState authentication;
        boolean z = false;
        if (!Intrinsics.areEqual(WorkbenchApp$lambda$10(mutableState), str2) && (strWorkbenchApp$lambda$10 = WorkbenchApp$lambda$10(mutableState)) != null && (authentication = workbenchState.getAuthentication()) != null) {
            AuthenticationState.discardPdfPickerSession$app$default(authentication, strWorkbenchApp$lambda$10, false, 2, null);
        }
        mutableState2.setValue(str);
        mutableState.setValue(str2);
        if (str != null && workbenchState.getTrialMode()) {
            z = true;
        }
        WorkbenchApp$lambda$15(mutableState3, z);
        return Unit.INSTANCE;
    }

    static final Unit WorkbenchApp$lambda$41(final WorkbenchState workbenchState, final LoginState loginState, final Function0 function0, final boolean z, final Function0 function1, final MutableState mutableState, Composer composer, int i) {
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
                    return WorkbenchAppKt.WorkbenchApp$lambda$41$lambda$40(workbenchState, loginState, function0, z, function1, mutableState, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), composer, 48);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit WorkbenchApp$lambda$41$lambda$40(WorkbenchState workbenchState, LoginState loginState, Function0 function0, boolean z, Function0 function1, MutableState mutableState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C71@3806L99:WorkbenchApp.kt#o00eoc");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1073532399, i, -1, "com.example.xie.workbench.WorkbenchApp.<anonymous>.<anonymous> (WorkbenchApp.kt:71)");
            }
            WorkbenchContent(workbenchState, loginState, function0, z, function1, WorkbenchApp$lambda$19(mutableState), composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    private static final void WorkbenchContent(final WorkbenchState workbenchState, final LoginState loginState, final Function0<Unit> function0, final boolean z, final Function0<Unit> function1, final boolean z2, Composer composer, final int i) {
        int i2;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Function2<? super Composer, ? super Integer, Unit> function2;
        String strUiText;
        String str;
        MotionController.ResultNotice resultNotice;
        WorkbenchAppKt$WorkbenchContent$1$1 workbenchAppKt$WorkbenchContent$1$1;
        Composer composer2;
        String str2;
        int i3;
        boolean z3;
        int i4;
        Composer composerStartRestartGroup = composer.startRestartGroup(664846004);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(WorkbenchContent)N(state,loginState,onRunInBackground,backgroundStarting,onImportFont,restoringTable)79@4245L7,81@4439L284,81@4370L353,87@4747L7,89@4901L88,89@4869L120,104@5808L29,105@5941L16,105@5842L115,106@5962L5978,190@12087L19:WorkbenchApp.kt#o00eoc");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(workbenchState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(loginState) ? 32 : 16;
        }
        if ((i & KyberEngine.KyberPolyBytes) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function1) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= composerStartRestartGroup.changed(z2) ? 131072 : 65536;
        }
        if (composerStartRestartGroup.shouldExecute((74899 & i2) != 74898, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(664846004, i2, -1, "com.example.xie.workbench.WorkbenchContent (WorkbenchApp.kt:76)");
            }
            MachineConnectionState machine = workbenchState.getMachine();
            MotionController motion = machine != null ? machine.getMotion() : null;
            MotionController.ResultNotice resultNotice2 = motion != null ? motion.getResultNotice() : null;
            ProvidableCompositionLocal<AccessibilityManager> localAccessibilityManager = CompositionLocalsKt.getLocalAccessibilityManager();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localAccessibilityManager);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            AccessibilityManager accessibilityManager = (AccessibilityManager) objConsume;
            MotionController.ResultNotice resultNotice3 = (resultNotice2 == null || !resultNotice2.getTemporary()) ? null : resultNotice2;
            if (resultNotice3 == null) {
                composerStartRestartGroup.startReplaceGroup(-1961478161);
                composerStartRestartGroup.endReplaceGroup();
                strUiText = null;
            } else {
                composerStartRestartGroup.startReplaceGroup(-1961478160);
                ComposerKt.sourceInformation(composerStartRestartGroup, "*80@4346L18");
                strUiText = LocalizedUiKt.uiText(resultNotice3.getMessage(), composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            }
            Object[] objArr = {motion, resultNotice2, strUiText, accessibilityManager};
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1033100240, "CC(remember):WorkbenchApp.kt#9igjgp");
            boolean zChanged = composerStartRestartGroup.changed(strUiText) | composerStartRestartGroup.changedInstance(accessibilityManager) | composerStartRestartGroup.changedInstance(motion) | composerStartRestartGroup.changed(resultNotice2);
            final MotionController motionController = motion;
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                MotionController.ResultNotice resultNotice4 = resultNotice2;
                str = strUiText;
                resultNotice = resultNotice4;
                workbenchAppKt$WorkbenchContent$1$1 = new WorkbenchAppKt$WorkbenchContent$1$1(str, accessibilityManager, motionController, resultNotice4, null);
                composerStartRestartGroup.updateRememberedValue(workbenchAppKt$WorkbenchContent$1$1);
            } else {
                resultNotice = resultNotice2;
                str = strUiText;
                workbenchAppKt$WorkbenchContent$1$1 = objRememberedValue;
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            EffectsKt.LaunchedEffect(objArr, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) workbenchAppKt$WorkbenchContent$1$1, composerStartRestartGroup, 0);
            ProvidableCompositionLocal<View> localView = AndroidCompositionLocals_androidKt.getLocalView();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = composerStartRestartGroup.consume(localView);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final View view = (View) objConsume2;
            final boolean z4 = (motionController != 0 && motionController.getBusy()) || (workbenchState.getRoute() == Route.RUN && workbenchState.getKeepAwake() && workbenchState.getActiveTask() != null);
            Boolean boolValueOf = Boolean.valueOf(z4);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1033085652, "CC(remember):WorkbenchApp.kt#9igjgp");
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(view) | composerStartRestartGroup.changed(z4);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda15
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return WorkbenchAppKt.WorkbenchContent$lambda$48$lambda$47(view, z4, (DisposableEffectScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            EffectsKt.DisposableEffect(view, boolValueOf, (Function1) objRememberedValue2, composerStartRestartGroup, 0);
            if (z2 || !(!workbenchState.getHasLocalStore() || workbenchState.getStorageReady() || workbenchState.getRoute() == Route.LOGIN)) {
                composerStartRestartGroup.startReplaceGroup(-1960677771);
                ComposerKt.sourceInformation(composerStartRestartGroup, "91@5100L666");
                Modifier modifierM1447padding3ABfNKs = PaddingKt.m1447padding3ABfNKs(WindowInsetsPadding_androidKt.safeDrawingPadding(BackgroundKt.m893backgroundbw27NRU$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), CloudColors.INSTANCE.m8549getBackground0d7_KjU(), null, 2, null)), C1364Dp.m8149constructorimpl(24.0f));
                Alignment center = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1447padding3ABfNKs);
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
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -903372948, "C92@5271L21,92@5240L516:WorkbenchApp.kt#o00eoc");
                Modifier modifierVerticalScroll$default = ScrollKt.verticalScroll$default(Modifier.INSTANCE, ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1), false, null, false, 14, null);
                Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(16.0f));
                Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_4, centerHorizontally, composerStartRestartGroup, 54);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierVerticalScroll$default);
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
                Updater.m4644setimpl(composerM4636constructorimpl2, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4644setimpl(composerM4636constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4640initimpl(composerM4636constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4642reconcileimpl(composerM4636constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4644setimpl(composerM4636constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2138662816, "C:WorkbenchApp.kt#o00eoc");
                if (workbenchState.getStorageError() == null) {
                    composerStartRestartGroup.startReplaceGroup(-2138637924);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "94@5470L27,95@5518L17");
                    ProgressIndicatorKt.m2996CircularProgressIndicator4lLiAd8(null, 0L, 0.0f, 0L, 0, 0.0f, composerStartRestartGroup, 0, 63);
                    LocalizedUiKt.m8673UiTextIbK3jfQ("正在读取本地内容…", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composerStartRestartGroup, 6, 0, 262142);
                    composer2 = composerStartRestartGroup;
                    composer2.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(-2138525394);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "97@5581L44,98@5698L26,98@5646L78");
                    String storageError = workbenchState.getStorageError();
                    Intrinsics.checkNotNull(storageError);
                    ComponentsKt.Notice(storageError, null, true, composerStartRestartGroup, KyberEngine.KyberPolyBytes, 2);
                    boolean z5 = !workbenchState.getStorageBusy();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2008643049, "CC(remember):WorkbenchApp.kt#9igjgp");
                    boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(workbenchState);
                    Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (zChangedInstance2 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue3 = new Function0() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda23
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return WorkbenchAppKt.WorkbenchContent$lambda$52$lambda$51$lambda$50$lambda$49(workbenchState);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComponentsKt.PrimaryButton("重试读取", null, z5, null, (Function0) objRememberedValue3, composerStartRestartGroup, 6, 10);
                    composer2 = composerStartRestartGroup;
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
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup == null) {
                    return;
                } else {
                    function2 = new Function2() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda24
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return WorkbenchAppKt.WorkbenchContent$lambda$53(workbenchState, loginState, function0, z, function1, z2, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    };
                }
            } else {
                composerStartRestartGroup.startReplaceGroup(-1965749650);
                composerStartRestartGroup.endReplaceGroup();
                final SaveableStateHolder saveableStateHolderRememberSaveableStateHolder = SaveableStateHolderKt.rememberSaveableStateHolder(composerStartRestartGroup, 0);
                boolean z6 = workbenchState.getBackStack().size() > 1 || !CollectionsKt.listOf((Object[]) new Route[]{Route.HOME, Route.LOGIN}).contains(workbenchState.getRoute());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1033052444, "CC(remember):WorkbenchApp.kt#9igjgp");
                boolean zChangedInstance3 = composerStartRestartGroup.changedInstance(workbenchState);
                int i5 = i2;
                Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance3 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = new Function0() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda25
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return WorkbenchAppKt.WorkbenchContent$lambda$55$lambda$54(workbenchState);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                BackHandlerKt.BackHandler(z6, (Function0) objRememberedValue4, composerStartRestartGroup, 0, 0);
                Modifier modifierM893backgroundbw27NRU$default = BackgroundKt.m893backgroundbw27NRU$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), CloudColors.INSTANCE.m8549getBackground0d7_KjU(), null, 2, null);
                Alignment topCenter = Alignment.INSTANCE.getTopCenter();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(topCenter, false);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM893backgroundbw27NRU$default);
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
                Updater.m4644setimpl(composerM4636constructorimpl3, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4644setimpl(composerM4636constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4640initimpl(composerM4636constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4642reconcileimpl(composerM4636constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4644setimpl(composerM4636constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2105710520, "C136@8204L11,110@6208L871,123@7105L1050,137@8227L3110,107@6065L5272:WorkbenchApp.kt#o00eoc");
                final String str3 = str;
                ScaffoldKt.m3034ScaffoldTvnljyQ(SizeKt.fillMaxSize$default(SizeKt.m1500widthInVpY3zN4$default(Modifier.INSTANCE, 0.0f, C1364Dp.m8149constructorimpl(680.0f), 1, null), 0.0f, 1, null), ComposableLambdaKt.rememberComposableLambda(-1887935190, true, new Function2() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda26
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return WorkbenchAppKt.WorkbenchContent$lambda$89$lambda$61(workbenchState, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(366357001, true, new Function2() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda27
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return WorkbenchAppKt.WorkbenchContent$lambda$89$lambda$70(workbenchState, motionController, function0, z, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), null, null, 0, CloudColors.INSTANCE.m8549getBackground0d7_KjU(), 0L, WindowInsets_androidKt.getSafeDrawing(WindowInsets.INSTANCE, composerStartRestartGroup, 6), ComposableLambdaKt.rememberComposableLambda(-912294401, true, new Function3() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda28
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return WorkbenchAppKt.WorkbenchContent$lambda$89$lambda$85(workbenchState, saveableStateHolderRememberSaveableStateHolder, function1, loginState, (PaddingValues) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, 806879670, 184);
                composerStartRestartGroup = composerStartRestartGroup;
                if (str3 != null) {
                    composerStartRestartGroup.startReplaceGroup(902069541);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "181@11533L36,182@11635L11,183@11702L11,184@11741L193,179@11367L567");
                    Modifier modifierTestTag = TestTagKt.testTag(SizeKt.m1500widthInVpY3zN4$default(PaddingKt.m1449paddingVpY3zN4$default(boxScopeInstance2.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenter()), C1364Dp.m8149constructorimpl(24.0f), 0.0f, 2, null), 0.0f, C1364Dp.m8149constructorimpl(320.0f), 1, null), "motion_stop_notice");
                    str2 = "CC(remember):WorkbenchApp.kt#9igjgp";
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 902074322, str2);
                    Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue5 = new Function1() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda29
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return WorkbenchAppKt.WorkbenchContent$lambda$89$lambda$87$lambda$86((SemanticsPropertyReceiver) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    i4 = 0;
                    z3 = true;
                    i3 = 54;
                    SurfaceKt.m3198SurfaceT9BRK9s(SemanticsModifierKt.semantics$default(modifierTestTag, false, (Function1) objRememberedValue5, 1, null), RoundedCornerShapeKt.m1755RoundedCornerShape0680j_4(C1364Dp.m8149constructorimpl(12.0f)), MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, MaterialTheme.$stable).getInverseSurface(), MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, MaterialTheme.$stable).getInverseOnSurface(), 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-1892670088, true, new Function2() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda30
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return WorkbenchAppKt.WorkbenchContent$lambda$89$lambda$88(str3, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, 12582912, 112);
                    composerStartRestartGroup = composerStartRestartGroup;
                } else {
                    str2 = "CC(remember):WorkbenchApp.kt#9igjgp";
                    i3 = 54;
                    z3 = true;
                    i4 = 0;
                    composerStartRestartGroup.startReplaceGroup(-2111909932);
                }
                composerStartRestartGroup.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (workbenchState.getRoute() == Route.LOGIN || workbenchState.getRoute() == Route.MEMBERSHIP) {
                    composerStartRestartGroup.startReplaceGroup(-1965749650);
                } else {
                    composerStartRestartGroup.startReplaceGroup(-1032858152);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "189@12012L36");
                    EditorSheetsKt.WorkbenchSheets(workbenchState, function1, composerStartRestartGroup, (i5 & 14) | ((i5 >> 9) & 112), i4);
                }
                composerStartRestartGroup.endReplaceGroup();
                int i6 = i5 & 14;
                MotionUiKt.MotionPanels(workbenchState, composerStartRestartGroup, i6);
                TemplateSaveTarget templateSaveTarget = workbenchState.getTemplateSaveTarget();
                if (templateSaveTarget == null) {
                    composerStartRestartGroup.startReplaceGroup(-1953706306);
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(-1953706305);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "");
                    composerStartRestartGroup.startMovableGroup(2055459020, templateSaveTarget);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "192@12175L33");
                    TemplateSaveDialogKt.TemplateSaveDialog(workbenchState, templateSaveTarget, composerStartRestartGroup, i6);
                    composerStartRestartGroup.endMovableGroup();
                    Unit unit = Unit.INSTANCE;
                    composerStartRestartGroup.endReplaceGroup();
                    Unit unit2 = Unit.INSTANCE;
                }
                CreationMode templateManagerMode = workbenchState.getTemplateManagerMode();
                if (templateManagerMode == null) {
                    composerStartRestartGroup.startReplaceGroup(-1953596721);
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(-1953596720);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "*195@12270L34");
                    TemplateManagerDialogKt.TemplateManagerDialog(workbenchState, templateManagerMode, composerStartRestartGroup, i6);
                    Unit unit3 = Unit.INSTANCE;
                    composerStartRestartGroup.endReplaceGroup();
                    Unit unit4 = Unit.INSTANCE;
                }
                CreationMode templateNewMode = workbenchState.getTemplateNewMode();
                if (templateNewMode == null) {
                    composerStartRestartGroup.startReplaceGroup(-1953507441);
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(-1953507440);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "*198@12360L34");
                    TemplateManagerDialogKt.TemplateNewNameDialog(workbenchState, templateNewMode, composerStartRestartGroup, i6);
                    Unit unit5 = Unit.INSTANCE;
                    composerStartRestartGroup.endReplaceGroup();
                    Unit unit6 = Unit.INSTANCE;
                }
                if (workbenchState.getConfirmStop()) {
                    composerStartRestartGroup.startReplaceGroup(-1953408271);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "201@12469L29,203@12614L68,204@12712L62,201@12438L365");
                    long jM8567getSurface0d7_KjU = CloudColors.INSTANCE.m8567getSurface0d7_KjU();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1032843535, str2);
                    boolean zChangedInstance4 = composerStartRestartGroup.changedInstance(workbenchState);
                    Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                    if (zChangedInstance4 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue6 = new Function0() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda31
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return WorkbenchAppKt.WorkbenchContent$lambda$94$lambda$93(workbenchState);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    Composer composer3 = composerStartRestartGroup;
                    AndroidAlertDialog_androidKt.m2334AlertDialogOix01E0((Function0) objRememberedValue6, ComposableLambdaKt.rememberComposableLambda(143954889, z3, new Function2() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda16
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return WorkbenchAppKt.WorkbenchContent$lambda$97(workbenchState, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, i3), null, ComposableLambdaKt.rememberComposableLambda(234015179, z3, new Function2() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda17
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return WorkbenchAppKt.WorkbenchContent$lambda$100(workbenchState, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, i3), ComposableSingletons$WorkbenchAppKt.INSTANCE.m8606getLambda$1868438324$app(), ComposableSingletons$WorkbenchAppKt.INSTANCE.getLambda$324075469$app(), null, null, jM8567getSurface0d7_KjU, 0L, 0L, 0L, 0.0f, null, composer3, 100887600, 0, 16068);
                    composerStartRestartGroup = composer3;
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(-1953016369);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "");
                    Information information = workbenchState.getInformation();
                    String snackbar = workbenchState.getSnackbar();
                    if (resultNotice != null && !resultNotice.getTemporary()) {
                        composerStartRestartGroup.startReplaceGroup(-1032822522);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "211@13199L38,211@13123L114");
                        String title = resultNotice.getTitle();
                        String message = resultNotice.getMessage();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1032820166, str2);
                        boolean zChangedInstance5 = composerStartRestartGroup.changedInstance(motionController);
                        Object objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                        if (zChangedInstance5 || objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue7 = new Function0() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda18
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return WorkbenchAppKt.WorkbenchContent$lambda$102$lambda$101(motionController);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        WorkbenchNoticeDialog(title, message, "motion_result_dialog", (Function0) objRememberedValue7, composerStartRestartGroup, KyberEngine.KyberPolyBytes, 0);
                        composerStartRestartGroup.endReplaceGroup();
                    } else if (information != null) {
                        composerStartRestartGroup.startReplaceGroup(-1032817984);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "212@13314L28,212@13266L76");
                        String title2 = information.getTitle();
                        String message2 = information.getMessage();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1032816496, str2);
                        boolean zChangedInstance6 = composerStartRestartGroup.changedInstance(workbenchState);
                        Object objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                        if (zChangedInstance6 || objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue8 = new Function0() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda19
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return WorkbenchAppKt.WorkbenchContent$lambda$104$lambda$103(workbenchState);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        WorkbenchNoticeDialog(title2, message2, null, (Function0) objRememberedValue8, composerStartRestartGroup, 0, 4);
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        if (snackbar != null) {
                            composerStartRestartGroup.startReplaceGroup(-1032814509);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "213@13413L25,213@13375L63");
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1032813331, str2);
                            boolean zChangedInstance7 = composerStartRestartGroup.changedInstance(workbenchState);
                            Object objRememberedValue9 = composerStartRestartGroup.rememberedValue();
                            if (zChangedInstance7 || objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue9 = new Function0() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda20
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return WorkbenchAppKt.WorkbenchContent$lambda$106$lambda$105(workbenchState);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            WorkbenchNoticeDialog("提示", snackbar, null, (Function0) objRememberedValue9, composerStartRestartGroup, 6, 4);
                        } else {
                            composerStartRestartGroup.startReplaceGroup(-1965749650);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                    }
                    composerStartRestartGroup.endReplaceGroup();
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            scopeUpdateScopeEndRestartGroup.updateScope(function2);
        }
        composerStartRestartGroup.skipToGroupEnd();
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            function2 = new Function2() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda21
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return WorkbenchAppKt.WorkbenchContent$lambda$107(workbenchState, loginState, function0, z, function1, z2, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            };
            scopeUpdateScopeEndRestartGroup.updateScope(function2);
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

    /* JADX INFO: renamed from: WorkbenchContent$lambda$89$lambda$61$lambda$60$lambda$59$lambda$57$lambda$56 */
    static final Unit m232xea6d714d(WorkbenchState workbenchState) {
        if (workbenchState.getStorageError() != null) {
            workbenchState.retryLocalSave();
        } else {
            workbenchState.acknowledgeStorageWarning();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: WorkbenchContent$lambda$89$lambda$61$lambda$60$lambda$59$lambda$58 */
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
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer2, 0);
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
            Updater.m4644setimpl(composerM4636constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(composerM4636constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(composerM4636constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(composerM4636constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(composerM4636constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer2, -1588191067, "C:WorkbenchApp.kt#o00eoc");
            if (workbenchState.getRoute() == Route.MACHINE || motionController == null || !motionController.getCanStop()) {
                i2 = -1595316945;
                composer2.startReplaceGroup(-1595316945);
            } else {
                composer2.startReplaceGroup(-51230223);
                ComposerKt.sourceInformation(composer2, "125@7212L798");
                Modifier modifierM1448paddingVpY3zN4 = PaddingKt.m1448paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), C1364Dp.m8149constructorimpl(18.0f), C1364Dp.m8149constructorimpl(6.0f));
                Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(10.0f));
                ComposerKt.sourceInformationMarkerStart(composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_4, Alignment.INSTANCE.getTop(), composer2, 6);
                ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer2, modifierM1448paddingVpY3zN4);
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
                Updater.m4644setimpl(composerM4636constructorimpl2, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4644setimpl(composerM4636constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4640initimpl(composerM4636constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4642reconcileimpl(composerM4636constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4644setimpl(composerM4636constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer2, -524246697, "C126@7506L74,126@7356L224,127@7687L28,127@7605L110:WorkbenchApp.kt#o00eoc");
                String pauseActionLabel = motionController.getPauseActionLabel();
                Modifier modifierTestTag = TestTagKt.testTag(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), "fixed_motion_pause");
                boolean z2 = motionController.getCanPause() || motionController.getCanResume();
                ComposerKt.sourceInformationMarkerStart(composer2, -155454274, "CC(remember):WorkbenchApp.kt#9igjgp");
                boolean zChangedInstance = composer2.changedInstance(motionController);
                Object objRememberedValue = composer2.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda32
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return WorkbenchAppKt.m234x4f6d2548(motionController);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                i2 = -1595316945;
                ComponentsKt.SecondaryButton(pauseActionLabel, modifierTestTag, false, z2, (Function0) objRememberedValue, composer2, 0, 4);
                Modifier modifierTestTag2 = TestTagKt.testTag(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), "fixed_motion_stop");
                ComposerKt.sourceInformationMarkerStart(composer2, -155448528, "CC(remember):WorkbenchApp.kt#9igjgp");
                boolean zChangedInstance2 = composer2.changedInstance(motionController);
                Object objRememberedValue2 = composer2.rememberedValue();
                if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function0() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda34
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return WorkbenchAppKt.m235x79368acc(motionController);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComponentsKt.SecondaryButton("停止", modifierTestTag2, true, false, (Function0) objRememberedValue2, composer2, 390, 8);
                if (function0 != null) {
                    composer2.startReplaceGroup(-155445775);
                    ComposerKt.sourceInformation(composer2, "129@7967L21,128@7767L221");
                    String str = z ? "准备中…" : "后台运行";
                    Modifier modifierTestTag3 = TestTagKt.testTag(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), "fixed_motion_background");
                    boolean z3 = motionController.getCanRunInBackground() && !z;
                    ComposerKt.sourceInformationMarkerStart(composer2, -155439575, "CC(remember):WorkbenchApp.kt#9igjgp");
                    boolean zChanged = composer2.changed(function0);
                    Object objRememberedValue3 = composer2.rememberedValue();
                    if (zChanged || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue3 = new Function0() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda35
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return WorkbenchAppKt.m236xa2fff050(function0);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue3);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComponentsKt.SecondaryButton(str, modifierTestTag3, false, z3, (Function0) objRememberedValue3, composer, 0, 4);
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

    /* JADX INFO: renamed from: WorkbenchContent$lambda$89$lambda$70$lambda$69$lambda$68$lambda$63$lambda$62 */
    static final Unit m234x4f6d2548(MotionController motionController) {
        if (motionController.getCanResume()) {
            motionController.resume();
        } else {
            motionController.pause();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: WorkbenchContent$lambda$89$lambda$70$lambda$69$lambda$68$lambda$65$lambda$64 */
    static final Unit m235x79368acc(MotionController motionController) {
        motionController.stopWriting();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: WorkbenchContent$lambda$89$lambda$70$lambda$69$lambda$68$lambda$67$lambda$66 */
    static final Unit m236xa2fff050(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    static final Unit WorkbenchContent$lambda$89$lambda$85(final WorkbenchState workbenchState, SaveableStateHolder saveableStateHolder, final Function0 function0, final LoginState loginState, PaddingValues insets, Composer composer, int i) {
        String strName;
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
            Modifier modifierTestTag = TestTagKt.testTag(WindowInsetsPadding_androidKt.imePadding(WindowInsetsPaddingKt.consumeWindowInsets(PaddingKt.padding(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), insets), insets)), "screen_" + workbenchState.getRoute().name());
            ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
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
            Updater.m4644setimpl(composerM4636constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(composerM4636constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(composerM4636constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(composerM4636constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(composerM4636constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 1438870229, "C140@8552L2610:WorkbenchApp.kt#o00eoc");
            if (workbenchState.getRoute() == Route.HOME) {
                strName = "creation_" + workbenchState.currentMode().name();
            } else {
                strName = workbenchState.getRoute().name();
            }
            ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(179990918, true, new Function2() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return WorkbenchAppKt.WorkbenchContent$lambda$89$lambda$85$lambda$84$lambda$83(workbenchState, function0, loginState, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54);
            if (workbenchState.getRoute().isOperationDemo()) {
                composer.startReplaceGroup(1430453821);
                ComposerKt.sourceInformation(composer, "");
                composer.startMovableGroup(1570523171, workbenchState.getRoute());
                ComposerKt.sourceInformation(composer, "175@11231L9");
                composableLambdaRememberComposableLambda.invoke(composer, 6);
                composer.endMovableGroup();
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(1570525164);
                ComposerKt.sourceInformation(composer, "176@11274L39");
                saveableStateHolder.SaveableStateProvider(strName, composableLambdaRememberComposableLambda, composer, 48);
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
                    boolean zChangedInstance = composer.changedInstance(workbenchState);
                    WorkbenchAppKt$WorkbenchContent$6$3$1$content$1$1$1 workbenchAppKt$WorkbenchContent$6$3$1$content$1$1$1RememberedValue = composer.rememberedValue();
                    if (zChangedInstance || workbenchAppKt$WorkbenchContent$6$3$1$content$1$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                        workbenchAppKt$WorkbenchContent$6$3$1$content$1$1$1RememberedValue = new WorkbenchAppKt$WorkbenchContent$6$3$1$content$1$1$1(workbenchState);
                        composer.updateRememberedValue(workbenchAppKt$WorkbenchContent$6$3$1$content$1$1$1RememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    NoteOperationDemoKt.NoteOperationDemo((Function0) ((KFunction) workbenchAppKt$WorkbenchContent$6$3$1$content$1$1$1RememberedValue), composer, 0);
                    composer.endReplaceGroup();
                    break;
                case 29:
                    composer.startReplaceGroup(1172631458);
                    ComposerKt.sourceInformation(composer, "162@10195L11,162@10147L60");
                    CreationMode creationMode = CreationMode.GRID;
                    ComposerKt.sourceInformationMarkerStart(composer, 1172632945, "CC(remember):WorkbenchApp.kt#9igjgp");
                    boolean zChangedInstance2 = composer.changedInstance(workbenchState);
                    WorkbenchAppKt$WorkbenchContent$6$3$1$content$1$2$1 workbenchAppKt$WorkbenchContent$6$3$1$content$1$2$1RememberedValue = composer.rememberedValue();
                    if (zChangedInstance2 || workbenchAppKt$WorkbenchContent$6$3$1$content$1$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                        workbenchAppKt$WorkbenchContent$6$3$1$content$1$2$1RememberedValue = new WorkbenchAppKt$WorkbenchContent$6$3$1$content$1$2$1(workbenchState);
                        composer.updateRememberedValue(workbenchAppKt$WorkbenchContent$6$3$1$content$1$2$1RememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    NoteOperationDemoKt.TextOperationDemo(creationMode, (Function0) ((KFunction) workbenchAppKt$WorkbenchContent$6$3$1$content$1$2$1RememberedValue), composer, 6);
                    composer.endReplaceGroup();
                    break;
                case 30:
                    composer.startReplaceGroup(1172634833);
                    ComposerKt.sourceInformation(composer, "163@10284L11,163@10253L43");
                    ComposerKt.sourceInformationMarkerStart(composer, 1172635793, "CC(remember):WorkbenchApp.kt#9igjgp");
                    boolean zChangedInstance3 = composer.changedInstance(workbenchState);
                    WorkbenchAppKt$WorkbenchContent$6$3$1$content$1$3$1 workbenchAppKt$WorkbenchContent$6$3$1$content$1$3$1RememberedValue = composer.rememberedValue();
                    if (zChangedInstance3 || workbenchAppKt$WorkbenchContent$6$3$1$content$1$3$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                        workbenchAppKt$WorkbenchContent$6$3$1$content$1$3$1RememberedValue = new WorkbenchAppKt$WorkbenchContent$6$3$1$content$1$3$1(workbenchState);
                        composer.updateRememberedValue(workbenchAppKt$WorkbenchContent$6$3$1$content$1$3$1RememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    NoteOperationDemoKt.LessonOperationDemo((Function0) ((KFunction) workbenchAppKt$WorkbenchContent$6$3$1$content$1$3$1RememberedValue), composer, 0);
                    composer.endReplaceGroup();
                    break;
                case 31:
                    composer.startReplaceGroup(1172637648);
                    ComposerKt.sourceInformation(composer, "164@10371L11,164@10341L42");
                    ComposerKt.sourceInformationMarkerStart(composer, 1172638577, "CC(remember):WorkbenchApp.kt#9igjgp");
                    boolean zChangedInstance4 = composer.changedInstance(workbenchState);
                    WorkbenchAppKt$WorkbenchContent$6$3$1$content$1$4$1 workbenchAppKt$WorkbenchContent$6$3$1$content$1$4$1RememberedValue = composer.rememberedValue();
                    if (zChangedInstance4 || workbenchAppKt$WorkbenchContent$6$3$1$content$1$4$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                        workbenchAppKt$WorkbenchContent$6$3$1$content$1$4$1RememberedValue = new WorkbenchAppKt$WorkbenchContent$6$3$1$content$1$4$1(workbenchState);
                        composer.updateRememberedValue(workbenchAppKt$WorkbenchContent$6$3$1$content$1$4$1RememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    NoteOperationDemoKt.TableOperationDemo((Function0) ((KFunction) workbenchAppKt$WorkbenchContent$6$3$1$content$1$4$1RememberedValue), composer, 0);
                    composer.endReplaceGroup();
                    break;
                case 32:
                    composer.startReplaceGroup(1172640498);
                    ComposerKt.sourceInformation(composer, "165@10462L11,165@10430L44");
                    ComposerKt.sourceInformationMarkerStart(composer, 1172641489, "CC(remember):WorkbenchApp.kt#9igjgp");
                    boolean zChangedInstance5 = composer.changedInstance(workbenchState);
                    WorkbenchAppKt$WorkbenchContent$6$3$1$content$1$5$1 workbenchAppKt$WorkbenchContent$6$3$1$content$1$5$1RememberedValue = composer.rememberedValue();
                    if (zChangedInstance5 || workbenchAppKt$WorkbenchContent$6$3$1$content$1$5$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                        workbenchAppKt$WorkbenchContent$6$3$1$content$1$5$1RememberedValue = new WorkbenchAppKt$WorkbenchContent$6$3$1$content$1$5$1(workbenchState);
                        composer.updateRememberedValue(workbenchAppKt$WorkbenchContent$6$3$1$content$1$5$1RememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    FondantOperationDemoKt.FondantOperationDemo((Function0) ((KFunction) workbenchAppKt$WorkbenchContent$6$3$1$content$1$5$1RememberedValue), composer, 0);
                    composer.endReplaceGroup();
                    break;
                case 33:
                    composer.startReplaceGroup(1172643443);
                    ComposerKt.sourceInformation(composer, "166@10555L11,166@10522L45");
                    ComposerKt.sourceInformationMarkerStart(composer, 1172644465, "CC(remember):WorkbenchApp.kt#9igjgp");
                    boolean zChangedInstance6 = composer.changedInstance(workbenchState);
                    WorkbenchAppKt$WorkbenchContent$6$3$1$content$1$6$1 workbenchAppKt$WorkbenchContent$6$3$1$content$1$6$1RememberedValue = composer.rememberedValue();
                    if (zChangedInstance6 || workbenchAppKt$WorkbenchContent$6$3$1$content$1$6$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                        workbenchAppKt$WorkbenchContent$6$3$1$content$1$6$1RememberedValue = new WorkbenchAppKt$WorkbenchContent$6$3$1$content$1$6$1(workbenchState);
                        composer.updateRememberedValue(workbenchAppKt$WorkbenchContent$6$3$1$content$1$6$1RememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    SoftwareOperationDemoKt.SoftwareOperationDemo((Function0) ((KFunction) workbenchAppKt$WorkbenchContent$6$3$1$content$1$6$1RememberedValue), composer, 0);
                    composer.endReplaceGroup();
                    break;
                case 34:
                    composer.startReplaceGroup(1172646320);
                    ComposerKt.sourceInformation(composer, "167@10642L11,167@10612L42");
                    ComposerKt.sourceInformationMarkerStart(composer, 1172647249, "CC(remember):WorkbenchApp.kt#9igjgp");
                    boolean zChangedInstance7 = composer.changedInstance(workbenchState);
                    WorkbenchAppKt$WorkbenchContent$6$3$1$content$1$7$1 workbenchAppKt$WorkbenchContent$6$3$1$content$1$7$1RememberedValue = composer.rememberedValue();
                    if (zChangedInstance7 || workbenchAppKt$WorkbenchContent$6$3$1$content$1$7$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                        workbenchAppKt$WorkbenchContent$6$3$1$content$1$7$1RememberedValue = new WorkbenchAppKt$WorkbenchContent$6$3$1$content$1$7$1(workbenchState);
                        composer.updateRememberedValue(workbenchAppKt$WorkbenchContent$6$3$1$content$1$7$1RememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    SpeedOperationDemoKt.SpeedOperationDemo((Function0) ((KFunction) workbenchAppKt$WorkbenchContent$6$3$1$content$1$7$1RememberedValue), composer, 0);
                    composer.endReplaceGroup();
                    break;
                case 35:
                    composer.startReplaceGroup(1172649236);
                    ComposerKt.sourceInformation(composer, "168@10737L11,168@10703L46");
                    ComposerKt.sourceInformationMarkerStart(composer, 1172650289, "CC(remember):WorkbenchApp.kt#9igjgp");
                    boolean zChangedInstance8 = composer.changedInstance(workbenchState);
                    WorkbenchAppKt$WorkbenchContent$6$3$1$content$1$8$1 workbenchAppKt$WorkbenchContent$6$3$1$content$1$8$1RememberedValue = composer.rememberedValue();
                    if (zChangedInstance8 || workbenchAppKt$WorkbenchContent$6$3$1$content$1$8$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                        workbenchAppKt$WorkbenchContent$6$3$1$content$1$8$1RememberedValue = new WorkbenchAppKt$WorkbenchContent$6$3$1$content$1$8$1(workbenchState);
                        composer.updateRememberedValue(workbenchAppKt$WorkbenchContent$6$3$1$content$1$8$1RememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    CharacterOperationDemoKt.CharacterOperationDemo((Function0) ((KFunction) workbenchAppKt$WorkbenchContent$6$3$1$content$1$8$1RememberedValue), composer, 0);
                    composer.endReplaceGroup();
                    break;
                case 36:
                    composer.startReplaceGroup(1172652111);
                    ComposerKt.sourceInformation(composer, "169@10822L11,169@10793L41");
                    ComposerKt.sourceInformationMarkerStart(composer, 1172653009, "CC(remember):WorkbenchApp.kt#9igjgp");
                    boolean zChangedInstance9 = composer.changedInstance(workbenchState);
                    WorkbenchAppKt$WorkbenchContent$6$3$1$content$1$9$1 workbenchAppKt$WorkbenchContent$6$3$1$content$1$9$1RememberedValue = composer.rememberedValue();
                    if (zChangedInstance9 || workbenchAppKt$WorkbenchContent$6$3$1$content$1$9$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                        workbenchAppKt$WorkbenchContent$6$3$1$content$1$9$1RememberedValue = new WorkbenchAppKt$WorkbenchContent$6$3$1$content$1$9$1(workbenchState);
                        composer.updateRememberedValue(workbenchAppKt$WorkbenchContent$6$3$1$content$1$9$1RememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ModeOperationDemoKt.ModeOperationDemo((Function0) ((KFunction) workbenchAppKt$WorkbenchContent$6$3$1$content$1$9$1RememberedValue), composer, 0);
                    composer.endReplaceGroup();
                    break;
                case 37:
                    composer.startReplaceGroup(1172655029);
                    ComposerKt.sourceInformation(composer, "170@10919L11,170@10884L47");
                    ComposerKt.sourceInformationMarkerStart(composer, 1172656113, "CC(remember):WorkbenchApp.kt#9igjgp");
                    boolean zChangedInstance10 = composer.changedInstance(workbenchState);
                    WorkbenchAppKt$WorkbenchContent$6$3$1$content$1$10$1 workbenchAppKt$WorkbenchContent$6$3$1$content$1$10$1RememberedValue = composer.rememberedValue();
                    if (zChangedInstance10 || workbenchAppKt$WorkbenchContent$6$3$1$content$1$10$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                        workbenchAppKt$WorkbenchContent$6$3$1$content$1$10$1RememberedValue = new WorkbenchAppKt$WorkbenchContent$6$3$1$content$1$10$1(workbenchState);
                        composer.updateRememberedValue(workbenchAppKt$WorkbenchContent$6$3$1$content$1$10$1RememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    CoordinateOperationDemoKt.CoordinateOperationDemo((Function0) ((KFunction) workbenchAppKt$WorkbenchContent$6$3$1$content$1$10$1RememberedValue), composer, 0);
                    composer.endReplaceGroup();
                    break;
                case 38:
                    composer.startReplaceGroup(1172658198);
                    ComposerKt.sourceInformation(composer, "171@11019L11,171@10983L48");
                    ComposerKt.sourceInformationMarkerStart(composer, 1172659313, "CC(remember):WorkbenchApp.kt#9igjgp");
                    boolean zChangedInstance11 = composer.changedInstance(workbenchState);
                    WorkbenchAppKt$WorkbenchContent$6$3$1$content$1$11$1 workbenchAppKt$WorkbenchContent$6$3$1$content$1$11$1RememberedValue = composer.rememberedValue();
                    if (zChangedInstance11 || workbenchAppKt$WorkbenchContent$6$3$1$content$1$11$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                        workbenchAppKt$WorkbenchContent$6$3$1$content$1$11$1RememberedValue = new WorkbenchAppKt$WorkbenchContent$6$3$1$content$1$11$1(workbenchState);
                        composer.updateRememberedValue(workbenchAppKt$WorkbenchContent$6$3$1$content$1$11$1RememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    FontManagerOperationDemoKt.FontManagerOperationDemo((Function0) ((KFunction) workbenchAppKt$WorkbenchContent$6$3$1$content$1$11$1RememberedValue), composer, 0);
                    composer.endReplaceGroup();
                    break;
                case 39:
                    composer.startReplaceGroup(1172661234);
                    ComposerKt.sourceInformation(composer, "172@11110L11,172@11078L44");
                    ComposerKt.sourceInformationMarkerStart(composer, 1172662225, "CC(remember):WorkbenchApp.kt#9igjgp");
                    boolean zChangedInstance12 = composer.changedInstance(workbenchState);
                    WorkbenchAppKt$WorkbenchContent$6$3$1$content$1$12$1 workbenchAppKt$WorkbenchContent$6$3$1$content$1$12$1RememberedValue = composer.rememberedValue();
                    if (zChangedInstance12 || workbenchAppKt$WorkbenchContent$6$3$1$content$1$12$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                        workbenchAppKt$WorkbenchContent$6$3$1$content$1$12$1RememberedValue = new WorkbenchAppKt$WorkbenchContent$6$3$1$content$1$12$1(workbenchState);
                        composer.updateRememberedValue(workbenchAppKt$WorkbenchContent$6$3$1$content$1$12$1RememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    MachineOperationDemoKt.MachineOperationDemo((Function0) ((KFunction) workbenchAppKt$WorkbenchContent$6$3$1$content$1$12$1RememberedValue), composer, 0);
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
            LocalizedUiKt.m8673UiTextIbK3jfQ(str, PaddingKt.m1448paddingVpY3zN4(Modifier.INSTANCE, C1364Dp.m8149constructorimpl(20.0f), C1364Dp.m8149constructorimpl(12.0f)), 0L, 0L, null, null, null, 0L, null, TextAlign.m8020boximpl(TextAlign.INSTANCE.m8027getCentere0LSkKk()), 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodyMedium(), false, composer, 48, 12582912, 65020);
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
            boolean zChangedInstance = composer.changedInstance(workbenchState);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return WorkbenchAppKt.WorkbenchContent$lambda$97$lambda$96$lambda$95(workbenchState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$WorkbenchAppKt.INSTANCE.getLambda$1866356294$app(), composer, 805306368, Videoio.CAP_PROP_XI_DEBOUNCE_POL);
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
            boolean zChangedInstance = composer.changedInstance(workbenchState);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda14
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return WorkbenchAppKt.WorkbenchContent$lambda$100$lambda$99$lambda$98(workbenchState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$WorkbenchAppKt.INSTANCE.getLambda$1956416584$app(), composer, 805306368, Videoio.CAP_PROP_XI_DEBOUNCE_POL);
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

    /* JADX WARN: Code duplicated, block: B:30:0x0056  */
    /* JADX WARN: Code duplicated, block: B:32:0x005c  */
    /* JADX WARN: Code duplicated, block: B:33:0x005f  */
    /* JADX WARN: Code duplicated, block: B:37:0x0069  */
    /* JADX WARN: Code duplicated, block: B:38:0x006b  */
    /* JADX WARN: Code duplicated, block: B:41:0x0074 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x0076  */
    /* JADX WARN: Code duplicated, block: B:43:0x0079  */
    /* JADX WARN: Code duplicated, block: B:46:0x0080  */
    /* JADX WARN: Code duplicated, block: B:49:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:51:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:54:0x0109  */
    /* JADX WARN: Code duplicated, block: B:56:? A[RETURN, SYNTHETIC] */
    private static final void WorkbenchNoticeDialog(final String str, final String str2, String str3, final Function0<Unit> function0, Composer composer, final int i, final int i2) {
        int i3;
        String str4;
        boolean z;
        Composer composer2;
        final String str5;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        String str6;
        int i4;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1889228906);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(WorkbenchNoticeDialog)N(title,message,tag,onDismiss)223@13839L77,221@13690L15,222@13722L91,220@13598L355:WorkbenchApp.kt#o00eoc");
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(str2) ? 32 : 16;
        }
        int i5 = i2 & 4;
        if (i5 == 0) {
            if ((i & KyberEngine.KyberPolyBytes) == 0) {
                str4 = str3;
                i3 |= composerStartRestartGroup.changed(str4) ? 256 : 128;
            }
            if ((i & 3072) == 0) {
                if (composerStartRestartGroup.changedInstance(function0)) {
                    i4 = 2048;
                } else {
                    i4 = 1024;
                }
                i3 |= i4;
            }
            if ((i3 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                str5 = str4;
            } else {
                if (i5 != 0) {
                    str6 = "feedback_dialog";
                } else {
                    str6 = str4;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1889228906, i3, -1, "com.example.xie.workbench.WorkbenchNoticeDialog (WorkbenchApp.kt:219)");
                }
                String str7 = str6;
                composer2 = composerStartRestartGroup;
                AndroidAlertDialog_androidKt.m2334AlertDialogOix01E0(function0, ComposableLambdaKt.rememberComposableLambda(1892869086, true, new Function2() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return WorkbenchAppKt.WorkbenchNoticeDialog$lambda$108(function0, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), TestTagKt.testTag(Modifier.INSTANCE, str6), null, null, ComposableLambdaKt.rememberComposableLambda(803123938, true, new Function2() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return WorkbenchAppKt.WorkbenchNoticeDialog$lambda$109(str, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(530687651, true, new Function2() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return WorkbenchAppKt.WorkbenchNoticeDialog$lambda$110(str2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), null, CloudColors.INSTANCE.m8567getSurface0d7_KjU(), 0L, 0L, 0L, 0.0f, null, composer2, ((i3 >> 9) & 14) | 102432816, 0, 16024);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                str5 = str7;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda12
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return WorkbenchAppKt.WorkbenchNoticeDialog$lambda$111(str, str2, str5, function0, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= KyberEngine.KyberPolyBytes;
        str4 = str3;
        if ((i & 3072) == 0) {
            if (composerStartRestartGroup.changedInstance(function0)) {
                i4 = 2048;
            } else {
                i4 = 1024;
            }
            i3 |= i4;
        }
        if ((i3 & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
            str5 = str4;
        } else {
            if (i5 != 0) {
                str6 = "feedback_dialog";
            } else {
                str6 = str4;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1889228906, i3, -1, "com.example.xie.workbench.WorkbenchNoticeDialog (WorkbenchApp.kt:219)");
            }
            String str8 = str6;
            composer2 = composerStartRestartGroup;
            AndroidAlertDialog_androidKt.m2334AlertDialogOix01E0(function0, ComposableLambdaKt.rememberComposableLambda(1892869086, true, new Function2() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return WorkbenchAppKt.WorkbenchNoticeDialog$lambda$108(function0, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), TestTagKt.testTag(Modifier.INSTANCE, str6), null, null, ComposableLambdaKt.rememberComposableLambda(803123938, true, new Function2() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return WorkbenchAppKt.WorkbenchNoticeDialog$lambda$109(str, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(530687651, true, new Function2() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return WorkbenchAppKt.WorkbenchNoticeDialog$lambda$110(str2, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), null, CloudColors.INSTANCE.m8567getSurface0d7_KjU(), 0L, 0L, 0L, 0.0f, null, composer2, ((i3 >> 9) & 14) | 102432816, 0, 16024);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            str5 = str8;
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return WorkbenchAppKt.WorkbenchNoticeDialog$lambda$111(str, str2, str5, function0, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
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

    /* JADX WARN: Code duplicated, block: B:51:0x030a  */
    public static final void WorkbenchTopBar(final WorkbenchState state, Composer composer, final int i) {
        int i2;
        int i3;
        Composer composer2;
        float f;
        String str;
        Intrinsics.checkNotNullParameter(state, "state");
        Composer composerStartRestartGroup = composer.startRestartGroup(374043373);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(WorkbenchTopBar)N(state)229@14027L1626:WorkbenchApp.kt#o00eoc");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(state) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(374043373, i2, -1, "com.example.xie.workbench.WorkbenchTopBar (WorkbenchApp.kt:228)");
            }
            Modifier modifierM1481heightInVpY3zN4$default = SizeKt.m1481heightInVpY3zN4$default(PaddingKt.m1448paddingVpY3zN4(WindowInsetsPadding_androidKt.statusBarsPadding(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null)), C1364Dp.m8149constructorimpl(10.0f), C1364Dp.m8149constructorimpl(4.0f)), C1364Dp.m8149constructorimpl(64.0f), 0.0f, 2, null);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1317spacedBy0680j_4 = Arrangement.INSTANCE.m1317spacedBy0680j_4(C1364Dp.m8149constructorimpl(4.0f));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM1317spacedBy0680j_4, centerVertically, composerStartRestartGroup, 54);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1481heightInVpY3zN4$default);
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
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 782962416, "C234@14456L176:WorkbenchApp.kt#o00eoc");
            if (state.getRoute().isRoot()) {
                i3 = 0;
                composer2 = composerStartRestartGroup;
                f = 0.0f;
                str = "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh";
                composer2.startReplaceGroup(768771545);
            } else {
                composerStartRestartGroup.startReplaceGroup(-1083122230);
                ComposerKt.sourceInformation(composerStartRestartGroup, "231@14297L16,231@14349L20,231@14286L161");
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1083122023, "CC(remember):WorkbenchApp.kt#9igjgp");
                boolean zChangedInstance = composerStartRestartGroup.changedInstance(state);
                Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda11
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return WorkbenchAppKt.WorkbenchTopBar$lambda$127$lambda$113$lambda$112(state);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composer2 = composerStartRestartGroup;
                i3 = 0;
                str = "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh";
                f = 0.0f;
                IconButtonKt.IconButton((Function0) objRememberedValue, NoteDemoControlsKt.noteDemoTarget(TestTagKt.testTag(Modifier.INSTANCE, "navigate_back"), "返回", composerStartRestartGroup, 54), false, null, null, null, ComposableSingletons$WorkbenchAppKt.INSTANCE.getLambda$1906774128$app(), composer2, 1572864, 60);
            }
            composer2.endReplaceGroup();
            Modifier modifierM1451paddingqDBjuR0$default = PaddingKt.m1451paddingqDBjuR0$default(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), state.getRoute().isRoot() ? C1364Dp.m8149constructorimpl(8.0f) : C1364Dp.m8149constructorimpl(f), 0.0f, 0.0f, 0.0f, 14, null);
            ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer2, i3);
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, str);
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, i3));
            CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer2, modifierM1451paddingqDBjuR0$default);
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
            Updater.m4644setimpl(composerM4636constructorimpl2, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(composerM4636constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(composerM4636constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(composerM4636constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(composerM4636constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer2, 358842060, "C235@14600L10,235@14554L68:WorkbenchApp.kt#o00eoc");
            Composer composer3 = composer2;
            int i4 = i3;
            LocalizedUiKt.m8673UiTextIbK3jfQ(state.getRoute().getTitle(), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getTitleLarge(), false, composer3, 0, 0, 196606);
            composerStartRestartGroup = composer3;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (state.getMachine() == null) {
                Route[] routeArr = new Route[2];
                routeArr[i4] = Route.MACHINE;
                routeArr[1] = Route.DEVICE_DETAIL;
                if (CollectionsKt.listOf((Object[]) routeArr).contains(state.getRoute())) {
                    composerStartRestartGroup.startReplaceGroup(768771545);
                } else {
                    composerStartRestartGroup.startReplaceGroup(-1083108300);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "237@14726L11");
                    ComponentsKt.m8568BadgeRIQooxk("演示", 0L, 0L, composerStartRestartGroup, 6, 6);
                }
            } else {
                composerStartRestartGroup.startReplaceGroup(768771545);
            }
            composerStartRestartGroup.endReplaceGroup();
            if (state.getRoute() == Route.SPEED) {
                composerStartRestartGroup.startReplaceGroup(-1083106008);
                ComposerKt.sourceInformation(composerStartRestartGroup, "239@14806L31,239@14795L95");
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1083105720, "CC(remember):WorkbenchApp.kt#9igjgp");
                boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(state);
                Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function0() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda22
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return WorkbenchAppKt.WorkbenchTopBar$lambda$127$lambda$116$lambda$115(state);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ButtonKt.TextButton((Function0) objRememberedValue2, TestTagKt.testTag(Modifier.INSTANCE, "speed_settings_help"), false, null, null, null, null, null, null, ComposableSingletons$WorkbenchAppKt.INSTANCE.getLambda$804443060$app(), composerStartRestartGroup, 805306416, Videoio.CAP_PROP_XI_DEBOUNCE_T0);
                composerStartRestartGroup.endReplaceGroup();
            } else if (state.getRoute() == Route.MODE) {
                composerStartRestartGroup.startReplaceGroup(-1083101626);
                ComposerKt.sourceInformation(composerStartRestartGroup, "240@14943L30,240@14932L93");
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1083101337, "CC(remember):WorkbenchApp.kt#9igjgp");
                boolean zChangedInstance3 = composerStartRestartGroup.changedInstance(state);
                Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new Function0() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda33
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return WorkbenchAppKt.WorkbenchTopBar$lambda$127$lambda$118$lambda$117(state);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ButtonKt.TextButton((Function0) objRememberedValue3, TestTagKt.testTag(Modifier.INSTANCE, "mode_settings_help"), false, null, null, null, null, null, null, ComposableSingletons$WorkbenchAppKt.INSTANCE.m8604getLambda$107167381$app(), composerStartRestartGroup, 805306416, Videoio.CAP_PROP_XI_DEBOUNCE_T0);
                composerStartRestartGroup.endReplaceGroup();
            } else if (state.getRoute() == Route.CHARACTER) {
                composerStartRestartGroup.startReplaceGroup(-1083097136);
                ComposerKt.sourceInformation(composerStartRestartGroup, "241@15083L35,241@15072L103");
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1083096852, "CC(remember):WorkbenchApp.kt#9igjgp");
                boolean zChangedInstance4 = composerStartRestartGroup.changedInstance(state);
                Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance4 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = new Function0() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda44
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return WorkbenchAppKt.WorkbenchTopBar$lambda$127$lambda$120$lambda$119(state);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ButtonKt.TextButton((Function0) objRememberedValue4, TestTagKt.testTag(Modifier.INSTANCE, "character_settings_help"), false, null, null, null, null, null, null, ComposableSingletons$WorkbenchAppKt.INSTANCE.m8607getLambda$2041373780$app(), composerStartRestartGroup, 805306416, Videoio.CAP_PROP_XI_DEBOUNCE_T0);
                composerStartRestartGroup.endReplaceGroup();
            } else if (state.getRoute() == Route.COORDINATES) {
                composerStartRestartGroup.startReplaceGroup(-1083092270);
                ComposerKt.sourceInformation(composerStartRestartGroup, "242@15235L36,242@15224L105");
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1083091987, "CC(remember):WorkbenchApp.kt#9igjgp");
                boolean zChangedInstance5 = composerStartRestartGroup.changedInstance(state);
                Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance5 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue5 = new Function0() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda47
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return WorkbenchAppKt.WorkbenchTopBar$lambda$127$lambda$122$lambda$121(state);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ButtonKt.TextButton((Function0) objRememberedValue5, TestTagKt.testTag(Modifier.INSTANCE, "coordinate_settings_help"), false, null, null, null, null, null, null, ComposableSingletons$WorkbenchAppKt.INSTANCE.getLambda$319387117$app(), composerStartRestartGroup, 805306416, Videoio.CAP_PROP_XI_DEBOUNCE_T0);
                composerStartRestartGroup.endReplaceGroup();
            } else if (state.getRoute() == Route.SOFTWARE) {
                composerStartRestartGroup.startReplaceGroup(-1083087442);
                ComposerKt.sourceInformation(composerStartRestartGroup, "243@15386L34,243@15375L101");
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1083087157, "CC(remember):WorkbenchApp.kt#9igjgp");
                boolean zChangedInstance6 = composerStartRestartGroup.changedInstance(state);
                Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance6 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue6 = new Function0() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda48
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return WorkbenchAppKt.WorkbenchTopBar$lambda$127$lambda$124$lambda$123(state);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ButtonKt.TextButton((Function0) objRememberedValue6, TestTagKt.testTag(Modifier.INSTANCE, "software_settings_help"), false, null, null, null, null, null, null, ComposableSingletons$WorkbenchAppKt.INSTANCE.m8605getLambda$1614819282$app(), composerStartRestartGroup, 805306416, Videoio.CAP_PROP_XI_DEBOUNCE_T0);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                if (state.getRoute() == Route.RUN || state.getRoute() == Route.COMPLETE) {
                    composerStartRestartGroup.startReplaceGroup(-1083081856);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "244@15561L30,244@15550L87");
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1083081561, "CC(remember):WorkbenchApp.kt#9igjgp");
                    boolean zChangedInstance7 = composerStartRestartGroup.changedInstance(state);
                    Object objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                    if (zChangedInstance7 || objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue7 = new Function0() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda49
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return WorkbenchAppKt.WorkbenchTopBar$lambda$127$lambda$126$lambda$125(state);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    IconButtonKt.IconButton((Function0) objRememberedValue7, null, false, null, null, null, ComposableSingletons$WorkbenchAppKt.INSTANCE.m8608getLambda$2062594898$app(), composerStartRestartGroup, 1572864, 62);
                } else {
                    composerStartRestartGroup.startReplaceGroup(768771545);
                }
                composerStartRestartGroup.endReplaceGroup();
            }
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda50
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return WorkbenchAppKt.WorkbenchTopBar$lambda$128(state, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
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

    /* JADX WARN: Code duplicated, block: B:20:0x0049  */
    /* JADX WARN: Code duplicated, block: B:42:0x0093  */
    /* JADX WARN: Code duplicated, block: B:45:0x0190  */
    public static final void WorkbenchNavigation(final WorkbenchState state, Route route, Composer composer, final int i, final int i2) {
        int i3;
        final Route route2;
        int i4;
        final Route route3;
        int i5;
        Intrinsics.checkNotNullParameter(state, "state");
        Composer composerStartRestartGroup = composer.startRestartGroup(1405546964);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(WorkbenchNavigation)N(state,selectedRoute)251@15814L7,255@16335L915,254@16064L1186:WorkbenchApp.kt#o00eoc");
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(state) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            if ((i2 & 2) != 0) {
                i5 = 16;
            } else {
                if (composerStartRestartGroup.changed(route == null ? -1 : route.ordinal())) {
                    i5 = 32;
                } else {
                    i5 = 16;
                }
            }
            i3 |= i5;
        }
        if (composerStartRestartGroup.shouldExecute((i3 & 19) != 18, i3 & 1)) {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) == 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                if ((i2 & 2) != 0) {
                    i4 = i3 & (-113);
                    route3 = state.getRoute();
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1405546964, i4, -1, "com.example.xie.workbench.WorkbenchNavigation (WorkbenchApp.kt:250)");
                }
                float fM8149constructorimpl = C1364Dp.m8149constructorimpl(64.0f);
                float fM8149constructorimpl2 = C1364Dp.m8149constructorimpl(18.0f);
                ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume = composerStartRestartGroup.consume(localDensity);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                final float fM8149constructorimpl3 = C1364Dp.m8149constructorimpl(fM8149constructorimpl + C1364Dp.m8149constructorimpl(fM8149constructorimpl2 * (RangesKt.coerceAtLeast(((Density) objConsume).getFontScale(), 1.0f) - 1.0f)));
                final List listListOf = CollectionsKt.listOf((Object[]) new Triple[]{new Triple(Route.HOME, "创作", Glyph.PEN), new Triple(Route.MACHINE, "机器", Glyph.DEVICE), new Triple(Route.DEVICES, "设置", Glyph.SETTINGS), new Triple(Route.ACCOUNT, "我的", Glyph.USER)});
                Modifier modifierM1451paddingqDBjuR0$default = PaddingKt.m1451paddingqDBjuR0$default(PaddingKt.m1449paddingVpY3zN4$default(WindowInsetsPadding_androidKt.navigationBarsPadding(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null)), C1364Dp.m8149constructorimpl(12.0f), 0.0f, 2, null), 0.0f, C1364Dp.m8149constructorimpl(4.0f), 0.0f, C1364Dp.m8149constructorimpl(6.0f), 5, null);
                long jM8567getSurface0d7_KjU = CloudColors.INSTANCE.m8567getSurface0d7_KjU();
                RoundedCornerShape roundedCornerShapeM1755RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m1755RoundedCornerShape0680j_4(C1364Dp.m8149constructorimpl(23.0f));
                float fM8149constructorimpl4 = C1364Dp.m8149constructorimpl(8.0f);
                BorderStroke borderStrokeM919BorderStrokecXLIe8U = BorderStrokeKt.m919BorderStrokecXLIe8U(C1364Dp.m8149constructorimpl(1.0f), CloudColors.INSTANCE.m8558getLine0d7_KjU());
                ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-555484711, true, new Function2() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return WorkbenchAppKt.WorkbenchNavigation$lambda$135(listListOf, route3, fM8149constructorimpl3, state, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54);
                route2 = route3;
                SurfaceKt.m3198SurfaceT9BRK9s(modifierM1451paddingqDBjuR0$default, roundedCornerShapeM1755RoundedCornerShape0680j_4, jM8567getSurface0d7_KjU, 0L, 0.0f, fM8149constructorimpl4, borderStrokeM919BorderStrokecXLIe8U, composableLambdaRememberComposableLambda, composerStartRestartGroup, 14352768, 24);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                if ((i2 & 2) != 0) {
                    i3 &= -113;
                }
            }
            i4 = i3;
            route3 = route;
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1405546964, i4, -1, "com.example.xie.workbench.WorkbenchNavigation (WorkbenchApp.kt:250)");
            }
            float fM8149constructorimpl5 = C1364Dp.m8149constructorimpl(64.0f);
            float fM8149constructorimpl6 = C1364Dp.m8149constructorimpl(18.0f);
            ProvidableCompositionLocal<Density> localDensity2 = CompositionLocalsKt.getLocalDensity();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = composerStartRestartGroup.consume(localDensity2);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final float fM8149constructorimpl7 = C1364Dp.m8149constructorimpl(fM8149constructorimpl5 + C1364Dp.m8149constructorimpl(fM8149constructorimpl6 * (RangesKt.coerceAtLeast(((Density) objConsume2).getFontScale(), 1.0f) - 1.0f)));
            final List listListOf2 = CollectionsKt.listOf((Object[]) new Triple[]{new Triple(Route.HOME, "创作", Glyph.PEN), new Triple(Route.MACHINE, "机器", Glyph.DEVICE), new Triple(Route.DEVICES, "设置", Glyph.SETTINGS), new Triple(Route.ACCOUNT, "我的", Glyph.USER)});
            Modifier modifierM1451paddingqDBjuR0$default2 = PaddingKt.m1451paddingqDBjuR0$default(PaddingKt.m1449paddingVpY3zN4$default(WindowInsetsPadding_androidKt.navigationBarsPadding(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null)), C1364Dp.m8149constructorimpl(12.0f), 0.0f, 2, null), 0.0f, C1364Dp.m8149constructorimpl(4.0f), 0.0f, C1364Dp.m8149constructorimpl(6.0f), 5, null);
            long jM8567getSurface0d7_KjU2 = CloudColors.INSTANCE.m8567getSurface0d7_KjU();
            RoundedCornerShape roundedCornerShapeM1755RoundedCornerShape0680j_5 = RoundedCornerShapeKt.m1755RoundedCornerShape0680j_4(C1364Dp.m8149constructorimpl(23.0f));
            float fM8149constructorimpl8 = C1364Dp.m8149constructorimpl(8.0f);
            BorderStroke borderStrokeM919BorderStrokecXLIe8U2 = BorderStrokeKt.m919BorderStrokecXLIe8U(C1364Dp.m8149constructorimpl(1.0f), CloudColors.INSTANCE.m8558getLine0d7_KjU());
            ComposableLambda composableLambdaRememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(-555484711, true, new Function2() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return WorkbenchAppKt.WorkbenchNavigation$lambda$135(listListOf2, route3, fM8149constructorimpl7, state, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54);
            route2 = route3;
            SurfaceKt.m3198SurfaceT9BRK9s(modifierM1451paddingqDBjuR0$default2, roundedCornerShapeM1755RoundedCornerShape0680j_5, jM8567getSurface0d7_KjU2, 0L, 0.0f, fM8149constructorimpl8, borderStrokeM919BorderStrokecXLIe8U2, composableLambdaRememberComposableLambda2, composerStartRestartGroup, 14352768, 24);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            route2 = route;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return WorkbenchAppKt.WorkbenchNavigation$lambda$136(state, route2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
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
            Modifier modifierM1448paddingVpY3zN4 = PaddingKt.m1448paddingVpY3zN4(Modifier.INSTANCE, C1364Dp.m8149constructorimpl(5.0f), C1364Dp.m8149constructorimpl(2.0f));
            ComposerKt.sourceInformationMarkerStart(composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composer2, 0);
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer2, modifierM1448paddingVpY3zN4);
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
                Modifier modifierNoteDemoTarget = NoteDemoControlsKt.noteDemoTarget(TestTagKt.testTag(SizeKt.m1481heightInVpY3zN4$default(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), f, 0.0f, i3, null), "tab_" + route3.name()), str, composer2, i2);
                int i5 = i2;
                int i6 = i3;
                NavigationBarItemColors navigationBarItemColorsM2901colors69fazGs = NavigationBarItemDefaults.INSTANCE.m2901colors69fazGs(CloudColors.INSTANCE.m8550getBlue0d7_KjU(), CloudColors.INSTANCE.m8552getBlueStrong0d7_KjU(), CloudColors.INSTANCE.m8551getBlueSoft0d7_KjU(), 0L, CloudColors.INSTANCE.m8559getMuted0d7_KjU(), 0L, 0L, composer, (NavigationBarItemDefaults.$stable << 21) | 25014, 104);
                ComposerKt.sourceInformationMarkerStart(composer, 311357235, "CC(remember):WorkbenchApp.kt#9igjgp");
                boolean zChangedInstance = composer.changedInstance(workbenchState) | composer.changed(route3.ordinal());
                Object objRememberedValue = composer.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda51
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return WorkbenchAppKt.m237x2ba59b90(workbenchState, route3);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                NavigationBarKt.NavigationBarItem(rowScopeInstance2, i4, (Function0) objRememberedValue, ComposableLambdaKt.rememberComposableLambda(-1215001451, true, new Function2() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return WorkbenchAppKt.WorkbenchNavigation$lambda$135$lambda$134$lambda$133$lambda$131(glyph, route3, route, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composer, 54), modifierNoteDemoTarget, false, ComposableLambdaKt.rememberComposableLambda(-114935848, true, new Function2() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return WorkbenchAppKt.WorkbenchNavigation$lambda$135$lambda$134$lambda$133$lambda$132(route3, str, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composer, 54), false, navigationBarItemColorsM2901colors69fazGs, null, composer, 1575942, 336);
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

    /* JADX INFO: renamed from: WorkbenchNavigation$lambda$135$lambda$134$lambda$133$lambda$130$lambda$129 */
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
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer2, 0);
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
            Updater.m4644setimpl(composerM4636constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4644setimpl(composerM4636constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4640initimpl(composerM4636constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4642reconcileimpl(composerM4636constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4644setimpl(composerM4636constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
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
                Modifier modifierM1449paddingVpY3zN4$default = PaddingKt.m1449paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null).then(workbenchState.getRoute() == Route.HOME ? WindowInsetsPadding_androidKt.statusBarsPadding(Modifier.INSTANCE) : Modifier.INSTANCE), C1364Dp.m8149constructorimpl(18.0f), 0.0f, 2, null);
                ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer2, 0);
                ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer2, modifierM1449paddingVpY3zN4$default);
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
                Updater.m4644setimpl(composerM4636constructorimpl2, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4644setimpl(composerM4636constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4640initimpl(composerM4636constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4642reconcileimpl(composerM4636constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4644setimpl(composerM4636constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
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
                boolean zChangedInstance = composer2.changedInstance(workbenchState);
                Object objRememberedValue = composer2.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return WorkbenchAppKt.m232xea6d714d(workbenchState);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ButtonKt.TextButton((Function0) objRememberedValue, null, !workbenchState.getStorageBusy(), null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(737905295, true, new Function3() { // from class: com.example.xie.workbench.WorkbenchAppKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return WorkbenchAppKt.m233x46007414(workbenchState, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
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
