package com.example.xie.workbench.table;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
import androidx.activity.compose.ManagedActivityResultLauncher;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.p000ui.Modifier;
import androidx.compose.p000ui.geometry.Offset;
import androidx.compose.p000ui.geometry.Size;
import androidx.compose.p000ui.graphics.AndroidCanvas_androidKt;
import androidx.compose.p000ui.graphics.Color;
import androidx.compose.p000ui.graphics.drawscope.DrawScope;
import androidx.compose.p000ui.graphics.drawscope.Stroke;
import androidx.compose.p000ui.input.pointer.PointerInputEventHandler;
import androidx.compose.p000ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.p000ui.platform.TestTagKt;
import androidx.compose.p000ui.semantics.SemanticsModifierKt;
import androidx.compose.p000ui.semantics.SemanticsPropertiesKt;
import androidx.compose.p000ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.p000ui.unit.C0747Dp;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import androidx.core.app.NotificationCompat;
import com.example.xie.p003ui.theme.CloudColors;
import com.example.xie.workbench.ComponentsKt;
import com.example.xie.workbench.EditorDraft;
import com.example.xie.workbench.NoteDemoControlsKt;
import com.example.xie.workbench.NoteDemoStep;
import com.example.xie.workbench.PreviewPaperLayout;
import com.example.xie.workbench.PreviewRulersKt;
import com.example.xie.workbench.WorkbenchState;
import com.example.xie.workbench.localization.LocalizedUiKt;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import org.bouncycastle.asn1.cmc.BodyPartID;
import org.bouncycastle.i18n.TextBundle;
import org.bouncycastle.pqc.crypto.crystals.kyber.KyberEngine;

/* compiled from: TableOpenSheet.kt */
@Metadata(m443d1 = {"\u0000P\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\u001a\u001f\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bH\u0001¢\u0006\u0002\u0010\f\u001aE\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0014\u0010\u0016\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0012\u0004\u0012\u00020\u00040\u0017H\u0003¢\u0006\u0002\u0010\u0018\"0\u0010\u0000\u001a\u001e\u0012\u001a\u0012\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u00040\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0019²\u0006\f\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u008a\u008e\u0002²\u0006\f\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u008a\u008e\u0002²\u0006 \u0010\u001c\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u00040\u0002X\u008a\u0084\u0002²\u0006\n\u0010\u001d\u001a\u00020\u000bX\u008a\u008e\u0002²\u0006\n\u0010\u001e\u001a\u00020\u0013X\u008a\u008e\u0002²\u0006\f\u0010\u001f\u001a\u0004\u0018\u00010\u0003X\u008a\u008e\u0002²\u0006\f\u0010 \u001a\u0004\u0018\u00010\u0003X\u008a\u008e\u0002²\u0006\f\u0010!\u001a\u0004\u0018\u00010\u0003X\u008a\u008e\u0002²\u0006\n\u0010\"\u001a\u00020\u0003X\u008a\u008e\u0002²\u0006\n\u0010#\u001a\u00020\u0013X\u008a\u008e\u0002²\u0006\n\u0010$\u001a\u00020\u0013X\u008a\u008e\u0002²\u0006\n\u0010%\u001a\u00020\u0013X\u008a\u008e\u0002²\u0006\n\u0010&\u001a\u00020\u0013X\u008a\u008e\u0002²\u0006\n\u0010'\u001a\u00020\u0013X\u008a\u008e\u0002²\u0006\n\u0010(\u001a\u00020\u000bX\u008a\u008e\u0002²\u0006\f\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u008a\u008e\u0002²\u0006\n\u0010)\u001a\u00020\u0013X\u008a\u008e\u0002²\u0006\f\u0010*\u001a\u0004\u0018\u00010\u0003X\u008a\u008e\u0002²\u0006\f\u0010+\u001a\u0004\u0018\u00010,X\u008a\u008e\u0002"}, m444d2 = {"LocalTablePdfRecovery", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "Lkotlin/Function2;", "", "", "getLocalTablePdfRecovery", "()Landroidx/compose/runtime/ProvidableCompositionLocal;", "TableOpenSheet", "state", "Lcom/example/xie/workbench/WorkbenchState;", "initialAction", "", "(Lcom/example/xie/workbench/WorkbenchState;ILandroidx/compose/runtime/Composer;II)V", "PdfSelectionPreview", "bitmap", "Landroid/graphics/Bitmap;", "selection", "Landroid/graphics/RectF;", "enabled", "", "modifier", "Landroidx/compose/ui/Modifier;", "onChange", "Lkotlin/Function1;", "(Landroid/graphics/Bitmap;Landroid/graphics/RectF;ZLandroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "app", "source", "Lcom/example/xie/workbench/table/TablePdfSource;", "rememberRecovery", "page", "picking", "checkpoint", "selectedUri", "pendingUri", "range", "table", TextBundle.TEXT_ENTRY, "red", "original", "fit", "action", "busy", NotificationCompat.CATEGORY_STATUS, "job", "Lkotlinx/coroutines/Job;"}, m445k = 2, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class TableOpenSheetKt {
    private static final ProvidableCompositionLocal<Function2<String, String, Unit>> LocalTablePdfRecovery = CompositionLocalKt.staticCompositionLocalOf(new Function0() { // from class: com.example.xie.workbench.table.TableOpenSheetKt$$ExternalSyntheticLambda28
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TableOpenSheetKt.LocalTablePdfRecovery$lambda$1();
        }
    });

    static final Function2 LocalTablePdfRecovery$lambda$1() {
        return new Function2() { // from class: com.example.xie.workbench.table.TableOpenSheetKt$$ExternalSyntheticLambda29
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit unit;
                unit = Unit.INSTANCE;
                return unit;
            }
        };
    }

    static final Unit PdfSelectionPreview$lambda$133(Bitmap bitmap, RectF rectF, boolean z, Modifier modifier, Function1 function1, int i, Composer composer, int i2) {
        PdfSelectionPreview(bitmap, rectF, z, modifier, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit TableOpenSheet$lambda$125(WorkbenchState workbenchState, int i, int i2, int i3, Composer composer, int i4) {
        TableOpenSheet(workbenchState, i, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    public static final ProvidableCompositionLocal<Function2<String, String, Unit>> getLocalTablePdfRecovery() {
        return LocalTablePdfRecovery;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x07e6  */
    /* JADX WARN: Removed duplicated region for block: B:161:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x07dc  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void TableOpenSheet(final com.example.xie.workbench.WorkbenchState r49, int r50, androidx.compose.runtime.Composer r51, final int r52, final int r53) {
        /*
            Method dump skipped, instructions count: 2035
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.table.TableOpenSheetKt.TableOpenSheet(com.example.xie.workbench.WorkbenchState, int, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TablePdfSource TableOpenSheet$lambda$10(MutableState<TablePdfSource> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Bitmap TableOpenSheet$lambda$13(MutableState<Bitmap> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int TableOpenSheet$lambda$18(MutableIntState mutableIntState) {
        return mutableIntState.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean TableOpenSheet$lambda$22(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void TableOpenSheet$lambda$23(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final String TableOpenSheet$lambda$26(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String TableOpenSheet$lambda$30(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String TableOpenSheet$lambda$34(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String TableOpenSheet$lambda$38(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final boolean TableOpenSheet$lambda$42(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void TableOpenSheet$lambda$43(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean TableOpenSheet$lambda$46(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void TableOpenSheet$lambda$47(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean TableOpenSheet$lambda$50(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void TableOpenSheet$lambda$51(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean TableOpenSheet$lambda$54(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void TableOpenSheet$lambda$55(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean TableOpenSheet$lambda$58(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void TableOpenSheet$lambda$59(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int TableOpenSheet$lambda$62(MutableIntState mutableIntState) {
        return mutableIntState.getIntValue();
    }

    private static final RectF TableOpenSheet$lambda$65(MutableState<RectF> mutableState) {
        return mutableState.getValue();
    }

    private static final boolean TableOpenSheet$lambda$68(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void TableOpenSheet$lambda$69(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final String TableOpenSheet$lambda$71(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Job TableOpenSheet$lambda$74(MutableState<Job> mutableState) {
        return mutableState.getValue();
    }

    private static final void TableOpenSheet$chooseAction(MutableIntState mutableIntState, MutableState<Boolean> mutableState, MutableState<Boolean> mutableState2, int i) {
        mutableIntState.setIntValue(i);
        if (2 > i || i >= 4) {
            return;
        }
        TableOpenSheet$lambda$47(mutableState, i == 2);
        TableOpenSheet$lambda$51(mutableState2, i == 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void TableOpenSheet$clearPreview(MutableState<Bitmap> mutableState) {
        Bitmap TableOpenSheet$lambda$13 = TableOpenSheet$lambda$13(mutableState);
        if (TableOpenSheet$lambda$13 != null) {
            TableOpenSheet$lambda$13.recycle();
        }
        mutableState.setValue(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void TableOpenSheet$syncRecovery(String str, MutableState<Boolean> mutableState, MutableState<String> mutableState2, MutableState<String> mutableState3, State<? extends Function2<? super String, ? super String, Unit>> state, MutableState<String> mutableState4) {
        boolean z = (!TableOpenSheet$lambda$22(mutableState) && TableOpenSheet$lambda$30(mutableState2) == null && TableOpenSheet$lambda$34(mutableState3) == null) ? false : true;
        Function2<String, String, Unit> TableOpenSheet$lambda$15 = TableOpenSheet$lambda$15(state);
        if (!z) {
            str = null;
        }
        String TableOpenSheet$lambda$26 = TableOpenSheet$lambda$26(mutableState4);
        if (!z) {
            TableOpenSheet$lambda$26 = null;
        }
        TableOpenSheet$lambda$15.invoke(str, TableOpenSheet$lambda$26);
        if (z) {
            return;
        }
        mutableState4.setValue(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void TableOpenSheet$dismiss(WorkbenchState workbenchState, MutableState<Job> mutableState, State<? extends Function2<? super String, ? super String, Unit>> state) {
        Job TableOpenSheet$lambda$74 = TableOpenSheet$lambda$74(mutableState);
        if (TableOpenSheet$lambda$74 != null) {
            Job.DefaultImpls.cancel$default(TableOpenSheet$lambda$74, (CancellationException) null, 1, (Object) null);
        }
        TableOpenSheet$lambda$15(state).invoke(null, null);
        workbenchState.setSheet(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void TableOpenSheet$showError(WorkbenchState workbenchState, MutableState<String> mutableState, String str) {
        mutableState.setValue(null);
        workbenchState.showInfo("提示", str);
    }

    private static final void TableOpenSheet$preview(CoroutineScope coroutineScope, MutableState<TablePdfSource> mutableState, MutableState<Job> mutableState2, MutableState<Boolean> mutableState3, MutableState<String> mutableState4, MutableState<Bitmap> mutableState5, MutableIntState mutableIntState, WorkbenchState workbenchState, int i) {
        Job launch$default;
        TablePdfSource TableOpenSheet$lambda$10 = TableOpenSheet$lambda$10(mutableState);
        if (TableOpenSheet$lambda$10 == null) {
            return;
        }
        Job TableOpenSheet$lambda$74 = TableOpenSheet$lambda$74(mutableState2);
        if (TableOpenSheet$lambda$74 != null) {
            Job.DefaultImpls.cancel$default(TableOpenSheet$lambda$74, (CancellationException) null, 1, (Object) null);
        }
        TableOpenSheet$lambda$69(mutableState3, true);
        mutableState4.setValue(null);
        launch$default = BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new TableOpenSheetKt$TableOpenSheet$preview$1(i, TableOpenSheet$lambda$10, mutableState5, mutableIntState, workbenchState, mutableState4, mutableState3, null), 3, null);
        mutableState2.setValue(launch$default);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void TableOpenSheet$openPdf(CoroutineScope coroutineScope, MutableState<Job> mutableState, MutableState<Boolean> mutableState2, MutableState<String> mutableState3, Context context, MutableIntState mutableIntState, MutableState<TablePdfSource> mutableState4, MutableState<Bitmap> mutableState5, MutableState<String> mutableState6, MutableState<String> mutableState7, MutableState<String> mutableState8, MutableState<RectF> mutableState9, String str, MutableState<Boolean> mutableState10, State<? extends Function2<? super String, ? super String, Unit>> state, MutableState<String> mutableState11, WorkbenchState workbenchState, String str2, boolean z) {
        Job launch$default;
        Job TableOpenSheet$lambda$74 = TableOpenSheet$lambda$74(mutableState);
        if (TableOpenSheet$lambda$74 != null) {
            Job.DefaultImpls.cancel$default(TableOpenSheet$lambda$74, (CancellationException) null, 1, (Object) null);
        }
        TableOpenSheet$lambda$69(mutableState2, true);
        mutableState3.setValue(null);
        launch$default = BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new TableOpenSheetKt$TableOpenSheet$openPdf$1(str2, z, context, mutableIntState, mutableState4, mutableState5, mutableState6, mutableState7, mutableState8, mutableState9, str, mutableState10, state, mutableState11, workbenchState, mutableState3, mutableState2, null), 3, null);
        mutableState.setValue(launch$default);
    }

    static final Unit TableOpenSheet$lambda$83$lambda$82(MutableState mutableState, MutableState mutableState2, String str, MutableState mutableState3, State state, MutableState mutableState4, CoroutineScope coroutineScope, MutableState mutableState5, MutableState mutableState6, MutableState mutableState7, Context context, MutableIntState mutableIntState, MutableState mutableState8, MutableState mutableState9, MutableState mutableState10, MutableState mutableState11, WorkbenchState workbenchState, Uri uri) {
        String TableOpenSheet$lambda$30;
        TableOpenSheet$lambda$23(mutableState, false);
        mutableState2.setValue(uri != null ? uri.toString() : null);
        TableOpenSheet$syncRecovery(str, mutableState, mutableState3, mutableState2, state, mutableState4);
        if (uri != null) {
            String uri2 = uri.toString();
            Intrinsics.checkNotNullExpressionValue(uri2, "toString(...)");
            TableOpenSheet$openPdf(coroutineScope, mutableState5, mutableState6, mutableState7, context, mutableIntState, mutableState8, mutableState9, mutableState3, mutableState2, mutableState10, mutableState11, str, mutableState, state, mutableState4, workbenchState, uri2, true);
        } else if (TableOpenSheet$lambda$10(mutableState8) == null && (TableOpenSheet$lambda$30 = TableOpenSheet$lambda$30(mutableState3)) != null) {
            TableOpenSheet$openPdf(coroutineScope, mutableState5, mutableState6, mutableState7, context, mutableIntState, mutableState8, mutableState9, mutableState3, mutableState2, mutableState10, mutableState11, str, mutableState, state, mutableState4, workbenchState, TableOpenSheet$lambda$30, false);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void TableOpenSheet$choosePdf(NoteDemoStep noteDemoStep, CoroutineScope coroutineScope, MutableState<Boolean> mutableState, WorkbenchState workbenchState, ManagedActivityResultLauncher<String[], Uri> managedActivityResultLauncher, MutableState<String> mutableState2, MutableState<Boolean> mutableState3, String str, MutableState<String> mutableState4, MutableState<String> mutableState5, State<? extends Function2<? super String, ? super String, Unit>> state, MutableState<String> mutableState6, MutableState<Job> mutableState7) {
        Job launch$default;
        if (noteDemoStep != null) {
            return;
        }
        TableOpenSheet$lambda$69(mutableState, true);
        launch$default = BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new TableOpenSheetKt$TableOpenSheet$choosePdf$1(workbenchState, managedActivityResultLauncher, mutableState2, mutableState3, str, mutableState4, mutableState5, state, mutableState6, mutableState, null), 3, null);
        mutableState7.setValue(launch$default);
    }

    static final Unit TableOpenSheet$lambda$89(boolean z, Integer num, final boolean z2, final EditorDraft editorDraft, final MutableIntState mutableIntState, final MutableState mutableState, final MutableState mutableState2, final MutableState mutableState3, final MutableState mutableState4, final MutableState mutableState5, final CoroutineScope coroutineScope, final MutableState mutableState6, final WorkbenchState workbenchState, final State state, MutableState mutableState7, final MutableState mutableState8, final MutableState mutableState9, final MutableState mutableState10, final MutableState mutableState11, final MutableState mutableState12, Composer composer, int i) {
        Composer composer2;
        ComposerKt.sourceInformation(composer, "C162@7823L1355,162@7651L1527:TableOpenSheet.kt#yxfje4");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1905959358, i, -1, "com.example.xie.workbench.table.TableOpenSheet.<anonymous> (TableOpenSheet.kt:162)");
            }
            String str = z ? "处理中…" : "导入";
            Modifier testTag = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "table_import");
            boolean z3 = (z || TableOpenSheet$lambda$22(mutableState7) || num == null || (!z2 && !TableOpenSheet$lambda$42(mutableState2) && !TableOpenSheet$lambda$46(mutableState3) && !TableOpenSheet$lambda$50(mutableState4))) ? false : true;
            ComposerKt.sourceInformationMarkerStart(composer, -1970867763, "CC(remember):TableOpenSheet.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(editorDraft) | composer.changed(z2) | composer.changed(mutableIntState) | composer.changed(mutableState) | composer.changed(mutableState2) | composer.changed(mutableState3) | composer.changed(mutableState4) | composer.changed(mutableState5) | composer.changedInstance(coroutineScope) | composer.changed(mutableState6) | composer.changedInstance(workbenchState) | composer.changed(state);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                Function0 function0 = new Function0() { // from class: com.example.xie.workbench.table.TableOpenSheetKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TableOpenSheetKt.TableOpenSheet$lambda$89$lambda$88$lambda$87(EditorDraft.this, z2, coroutineScope, mutableState8, mutableIntState, mutableState, mutableState9, mutableState2, mutableState3, mutableState4, mutableState5, workbenchState, mutableState10, mutableState11, mutableState6, state, mutableState12);
                    }
                };
                composer2 = composer;
                composer2.updateRememberedValue(function0);
                rememberedValue = function0;
            } else {
                composer2 = composer;
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComponentsKt.PrimaryButton(str, testTag, z3, null, (Function0) rememberedValue, composer2, 48, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit TableOpenSheet$lambda$89$lambda$88$lambda$87(EditorDraft editorDraft, boolean z, CoroutineScope coroutineScope, MutableState mutableState, MutableIntState mutableIntState, MutableState mutableState2, MutableState mutableState3, MutableState mutableState4, MutableState mutableState5, MutableState mutableState6, MutableState mutableState7, WorkbenchState workbenchState, MutableState mutableState8, MutableState mutableState9, MutableState mutableState10, State state, MutableState mutableState11) {
        PdfImportOptions pdfImportOptions;
        Job launch$default;
        TablePdfSource TableOpenSheet$lambda$10 = TableOpenSheet$lambda$10(mutableState);
        if (TableOpenSheet$lambda$10 == null) {
            return Unit.INSTANCE;
        }
        if (z) {
            boolean z2 = TableOpenSheet$lambda$62(mutableIntState) == 2;
            boolean z3 = TableOpenSheet$lambda$62(mutableIntState) == 3;
            boolean TableOpenSheet$lambda$54 = TableOpenSheet$lambda$54(mutableState2);
            RectF TableOpenSheet$lambda$65 = TableOpenSheet$lambda$65(mutableState3);
            pdfImportOptions = new PdfImportOptions(false, z2, z3, TableOpenSheet$lambda$54, false, TableOpenSheet$lambda$65 != null ? new RectF(TableOpenSheet$lambda$65) : null, 16, null);
        } else {
            boolean TableOpenSheet$lambda$42 = TableOpenSheet$lambda$42(mutableState4);
            boolean TableOpenSheet$lambda$46 = TableOpenSheet$lambda$46(mutableState5);
            boolean TableOpenSheet$lambda$50 = TableOpenSheet$lambda$50(mutableState6);
            boolean TableOpenSheet$lambda$542 = TableOpenSheet$lambda$54(mutableState2);
            boolean TableOpenSheet$lambda$58 = TableOpenSheet$lambda$58(mutableState7);
            RectF TableOpenSheet$lambda$652 = TableOpenSheet$lambda$65(mutableState3);
            pdfImportOptions = new PdfImportOptions(TableOpenSheet$lambda$42, TableOpenSheet$lambda$46, TableOpenSheet$lambda$50, TableOpenSheet$lambda$542, TableOpenSheet$lambda$58, TableOpenSheet$lambda$652 != null ? new RectF(TableOpenSheet$lambda$652) : null);
        }
        launch$default = BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new TableOpenSheetKt$TableOpenSheet$5$1$1$1(workbenchState, mutableState8, mutableState9, TableOpenSheet$lambda$10, z, editorDraft, pdfImportOptions, mutableState10, coroutineScope, mutableIntState, state, null), 3, null);
        mutableState11.setValue(launch$default);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:116:0x08ef, code lost:
    
        if (r4 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) goto L177;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static final kotlin.Unit TableOpenSheet$lambda$124(boolean r56, com.example.xie.workbench.NoteDemoStep r57, final kotlinx.coroutines.CoroutineScope r58, androidx.compose.runtime.MutableState r59, final com.example.xie.workbench.WorkbenchState r60, androidx.compose.runtime.MutableState r61, androidx.compose.runtime.MutableState r62, androidx.compose.runtime.MutableState r63, androidx.compose.runtime.State r64, java.lang.String r65, androidx.activity.compose.ManagedActivityResultLauncher r66, java.lang.Integer r67, android.graphics.Bitmap r68, final androidx.compose.runtime.MutableState r69, boolean r70, final androidx.compose.runtime.MutableState r71, final androidx.compose.runtime.MutableState r72, final androidx.compose.runtime.MutableState r73, final androidx.compose.runtime.MutableState r74, final androidx.compose.runtime.MutableState r75, com.example.xie.workbench.EditorDraft r76, boolean r77, final androidx.compose.runtime.MutableState r78, final androidx.compose.runtime.MutableState r79, final androidx.compose.runtime.MutableState r80, final androidx.compose.runtime.MutableState r81, final androidx.compose.runtime.MutableState r82, final androidx.compose.runtime.MutableIntState r83, final androidx.compose.runtime.MutableState r84, final androidx.compose.runtime.MutableIntState r85, androidx.compose.foundation.layout.ColumnScope r86, androidx.compose.runtime.Composer r87, int r88) {
        /*
            Method dump skipped, instructions count: 2945
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.table.TableOpenSheetKt.TableOpenSheet$lambda$124(boolean, com.example.xie.workbench.NoteDemoStep, kotlinx.coroutines.CoroutineScope, androidx.compose.runtime.MutableState, com.example.xie.workbench.WorkbenchState, androidx.compose.runtime.MutableState, androidx.compose.runtime.MutableState, androidx.compose.runtime.MutableState, androidx.compose.runtime.State, java.lang.String, androidx.activity.compose.ManagedActivityResultLauncher, java.lang.Integer, android.graphics.Bitmap, androidx.compose.runtime.MutableState, boolean, androidx.compose.runtime.MutableState, androidx.compose.runtime.MutableState, androidx.compose.runtime.MutableState, androidx.compose.runtime.MutableState, androidx.compose.runtime.MutableState, com.example.xie.workbench.EditorDraft, boolean, androidx.compose.runtime.MutableState, androidx.compose.runtime.MutableState, androidx.compose.runtime.MutableState, androidx.compose.runtime.MutableState, androidx.compose.runtime.MutableState, androidx.compose.runtime.MutableIntState, androidx.compose.runtime.MutableState, androidx.compose.runtime.MutableIntState, androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    static final Unit TableOpenSheet$lambda$124$lambda$93$lambda$92$lambda$91(MutableState mutableState, RectF rectF) {
        mutableState.setValue(rectF);
        return Unit.INSTANCE;
    }

    static final Unit TableOpenSheet$lambda$124$lambda$98$lambda$95$lambda$94(MutableIntState mutableIntState, CoroutineScope coroutineScope, MutableState mutableState, MutableState mutableState2, MutableState mutableState3, MutableState mutableState4, MutableState mutableState5, WorkbenchState workbenchState) {
        TableOpenSheet$preview(coroutineScope, mutableState, mutableState2, mutableState3, mutableState4, mutableState5, mutableIntState, workbenchState, TableOpenSheet$lambda$18(mutableIntState) - 1);
        return Unit.INSTANCE;
    }

    static final Unit TableOpenSheet$lambda$124$lambda$98$lambda$97$lambda$96(MutableIntState mutableIntState, CoroutineScope coroutineScope, MutableState mutableState, MutableState mutableState2, MutableState mutableState3, MutableState mutableState4, MutableState mutableState5, WorkbenchState workbenchState) {
        TableOpenSheet$preview(coroutineScope, mutableState, mutableState2, mutableState3, mutableState4, mutableState5, mutableIntState, workbenchState, TableOpenSheet$lambda$18(mutableIntState) + 1);
        return Unit.INSTANCE;
    }

    static final Unit TableOpenSheet$lambda$124$lambda$100$lambda$99(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(StringsKt.take(it, 200));
        return Unit.INSTANCE;
    }

    static final Unit TableOpenSheet$lambda$124$lambda$102$lambda$101(MutableState mutableState) {
        mutableState.setValue(null);
        return Unit.INSTANCE;
    }

    static final Unit TableOpenSheet$lambda$124$lambda$104$lambda$103(MutableState mutableState, boolean z) {
        TableOpenSheet$lambda$43(mutableState, z);
        return Unit.INSTANCE;
    }

    static final Unit TableOpenSheet$lambda$124$lambda$106$lambda$105(MutableState mutableState, MutableState mutableState2, boolean z) {
        TableOpenSheet$lambda$51(mutableState, z);
        if (z) {
            TableOpenSheet$lambda$47(mutableState2, false);
        }
        return Unit.INSTANCE;
    }

    static final Unit TableOpenSheet$lambda$124$lambda$108$lambda$107(MutableState mutableState, MutableState mutableState2, boolean z) {
        TableOpenSheet$lambda$47(mutableState, z);
        if (z) {
            TableOpenSheet$lambda$51(mutableState2, false);
        }
        return Unit.INSTANCE;
    }

    static final Unit TableOpenSheet$lambda$124$lambda$110$lambda$109(MutableState mutableState, boolean z) {
        TableOpenSheet$lambda$55(mutableState, z);
        return Unit.INSTANCE;
    }

    static final Unit TableOpenSheet$lambda$124$lambda$112$lambda$111(MutableState mutableState, boolean z) {
        TableOpenSheet$lambda$59(mutableState, z);
        return Unit.INSTANCE;
    }

    /* renamed from: TableOpenSheet$lambda$124$lambda$121$lambda$120$lambda$116$lambda$115 */
    static final Unit m309x67344d31(int i, MutableIntState mutableIntState, MutableState mutableState, MutableState mutableState2) {
        TableOpenSheet$chooseAction(mutableIntState, mutableState, mutableState2, i);
        return Unit.INSTANCE;
    }

    /* renamed from: TableOpenSheet$lambda$124$lambda$121$lambda$120$lambda$118$lambda$117 */
    static final Unit m310x769797f1(int i, MutableIntState mutableIntState, MutableState mutableState, MutableState mutableState2) {
        TableOpenSheet$chooseAction(mutableIntState, mutableState, mutableState2, i);
        return Unit.INSTANCE;
    }

    static final Unit TableOpenSheet$lambda$124$lambda$121$lambda$120$lambda$119(String str, RowScope TextButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
        ComposerKt.sourceInformation(composer, "C215@11634L11:TableOpenSheet.kt#yxfje4");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-818269011, i, -1, "com.example.xie.workbench.table.TableOpenSheet.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TableOpenSheet.kt:215)");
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

    private static final void PdfSelectionPreview(final Bitmap bitmap, final RectF rectF, final boolean z, final Modifier modifier, final Function1<? super RectF, Unit> function1, Composer composer, final int i) {
        int i2;
        Composer startRestartGroup = composer.startRestartGroup(-491470364);
        ComposerKt.sourceInformation(startRestartGroup, "C(PdfSelectionPreview)N(bitmap,selection,enabled,modifier,onChange)231@12243L75,232@12341L22,233@12443L23,233@12477L36,234@12552L693,243@13247L655,233@12368L1534:TableOpenSheet.kt#yxfje4");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(bitmap) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changedInstance(rectF) ? 32 : 16;
        }
        if ((i & KyberEngine.KyberPolyBytes) == 0) {
            i2 |= startRestartGroup.changed(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= startRestartGroup.changed(modifier) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= startRestartGroup.changedInstance(function1) ? 16384 : 8192;
        }
        if (startRestartGroup.shouldExecute((i2 & 9363) != 9362, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-491470364, i2, -1, "com.example.xie.workbench.table.PdfSelectionPreview (TableOpenSheet.kt:230)");
            }
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 143387631, "CC(remember):TableOpenSheet.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Paint(1);
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            final Paint paint = (Paint) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final String uiText = LocalizedUiKt.uiText("PDF预览，拖动框选文字", startRestartGroup, 6);
            Modifier noteDemoTarget = NoteDemoControlsKt.noteDemoTarget(TestTagKt.testTag(SizeKt.m1479height3ABfNKs(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, null), C0747Dp.m8149constructorimpl(220.0f)), "table_pdf_preview"), "PDF预览", startRestartGroup, 48);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 143395080, "CC(remember):TableOpenSheet.kt#9igjgp");
            boolean changed = startRestartGroup.changed(uiText);
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (changed || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function1() { // from class: com.example.xie.workbench.table.TableOpenSheetKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return TableOpenSheetKt.PdfSelectionPreview$lambda$128$lambda$127(uiText, (SemanticsPropertyReceiver) obj);
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            Modifier semantics$default = SemanticsModifierKt.semantics$default(noteDemoTarget, false, (Function1) rememberedValue2, 1, null);
            Boolean valueOf = Boolean.valueOf(z);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 143398137, "CC(remember):TableOpenSheet.kt#9igjgp");
            boolean changedInstance = ((i2 & 896) == 256) | startRestartGroup.changedInstance(bitmap) | ((i2 & 57344) == 16384);
            TableOpenSheetKt$PdfSelectionPreview$2$1 rememberedValue3 = startRestartGroup.rememberedValue();
            if (changedInstance || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new TableOpenSheetKt$PdfSelectionPreview$2$1(z, bitmap, function1);
                startRestartGroup.updateRememberedValue(rememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            Modifier pointerInput = SuspendingPointerInputFilterKt.pointerInput(semantics$default, bitmap, valueOf, (PointerInputEventHandler) rememberedValue3);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 143420339, "CC(remember):TableOpenSheet.kt#9igjgp");
            boolean changedInstance2 = startRestartGroup.changedInstance(bitmap) | startRestartGroup.changedInstance(paint) | startRestartGroup.changedInstance(rectF);
            Object rememberedValue4 = startRestartGroup.rememberedValue();
            if (changedInstance2 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = new Function1() { // from class: com.example.xie.workbench.table.TableOpenSheetKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return TableOpenSheetKt.PdfSelectionPreview$lambda$132$lambda$131(bitmap, paint, rectF, (DrawScope) obj);
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue4);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            CanvasKt.Canvas(pointerInput, (Function1) rememberedValue4, startRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.table.TableOpenSheetKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TableOpenSheetKt.PdfSelectionPreview$lambda$133(bitmap, rectF, z, modifier, function1, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit PdfSelectionPreview$lambda$128$lambda$127(String str, SemanticsPropertyReceiver semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        SemanticsPropertiesKt.setContentDescription(semantics, str);
        return Unit.INSTANCE;
    }

    static final Unit PdfSelectionPreview$lambda$132$lambda$131(Bitmap bitmap, Paint paint, RectF rectF, DrawScope Canvas) {
        PreviewPaperLayout previewPaperLayout;
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        previewPaperLayout = PreviewRulersKt.previewPaperLayout(Float.intBitsToFloat((int) (Canvas.mo5940getSizeNHjbRc() >> 32)), Float.intBitsToFloat((int) (Canvas.mo5940getSizeNHjbRc() & BodyPartID.bodyIdMax)), bitmap.getWidth(), bitmap.getHeight(), Canvas.getDensity(), Canvas.getFontScale(), false, (r17 & 128) != 0 ? false : false);
        AndroidCanvas_androidKt.getNativeCanvas(Canvas.getDrawContext().getCanvas()).drawBitmap(bitmap, (Rect) null, new RectF(previewPaperLayout.getLeft(), previewPaperLayout.getTop(), previewPaperLayout.getRight(), previewPaperLayout.getBottom()), paint);
        if (rectF != null) {
            float left = previewPaperLayout.getLeft() + (rectF.left * (previewPaperLayout.getRight() - previewPaperLayout.getLeft()));
            float top = previewPaperLayout.getTop() + (rectF.top * (previewPaperLayout.getBottom() - previewPaperLayout.getTop()));
            long m5113constructorimpl = Offset.m5113constructorimpl((Float.floatToRawIntBits(left) << 32) | (Float.floatToRawIntBits(top) & BodyPartID.bodyIdMax));
            float width = rectF.width() * (previewPaperLayout.getRight() - previewPaperLayout.getLeft());
            float height = rectF.height() * (previewPaperLayout.getBottom() - previewPaperLayout.getTop());
            long m5181constructorimpl = Size.m5181constructorimpl((Float.floatToRawIntBits(width) << 32) | (Float.floatToRawIntBits(height) & BodyPartID.bodyIdMax));
            DrawScope.m5934drawRectnJ9OG0$default(Canvas, Color.m5365copywmQWz5c$default(CloudColors.INSTANCE.m8550getBlue0d7_KjU(), 0.12f, 0.0f, 0.0f, 0.0f, 14, null), m5113constructorimpl, m5181constructorimpl, 0.0f, null, null, 0, 120, null);
            DrawScope.m5934drawRectnJ9OG0$default(Canvas, CloudColors.INSTANCE.m8552getBlueStrong0d7_KjU(), m5113constructorimpl, m5181constructorimpl, 0.0f, new Stroke(Canvas.mo1034toPx0680j_4(C0747Dp.m8149constructorimpl(2.0f)), 0.0f, 0, 0, null, 30, null), null, 0, 104, null);
        }
        return Unit.INSTANCE;
    }

    static final DisposableEffectResult TableOpenSheet$lambda$8$lambda$7(final Bitmap bitmap, DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        return new DisposableEffectResult() { // from class: com.example.xie.workbench.table.TableOpenSheetKt$TableOpenSheet$lambda$8$lambda$7$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
                Bitmap bitmap2 = bitmap;
                if (bitmap2 != null) {
                    bitmap2.recycle();
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Function2<String, String, Unit> TableOpenSheet$lambda$15(State<? extends Function2<? super String, ? super String, Unit>> state) {
        return (Function2) state.getValue();
    }

    static final DisposableEffectResult TableOpenSheet$lambda$80$lambda$79(final WorkbenchState workbenchState, final String str, final MutableState mutableState, final MutableState mutableState2, final MutableState mutableState3, final State state, DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        return new DisposableEffectResult() { // from class: com.example.xie.workbench.table.TableOpenSheetKt$TableOpenSheet$lambda$80$lambda$79$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
                Job TableOpenSheet$lambda$74;
                final TablePdfSource TableOpenSheet$lambda$10;
                Bitmap TableOpenSheet$lambda$13;
                Function2 TableOpenSheet$lambda$15;
                TableOpenSheet$lambda$74 = TableOpenSheetKt.TableOpenSheet$lambda$74(mutableState);
                TableOpenSheet$lambda$10 = TableOpenSheetKt.TableOpenSheet$lambda$10(mutableState2);
                TableOpenSheet$lambda$13 = TableOpenSheetKt.TableOpenSheet$lambda$13(mutableState3);
                if (TableOpenSheet$lambda$74 != null) {
                    Job.DefaultImpls.cancel$default(TableOpenSheet$lambda$74, (CancellationException) null, 1, (Object) null);
                }
                if (TableOpenSheet$lambda$74 != null) {
                    TableOpenSheet$lambda$74.invokeOnCompletion(new Function1<Throwable, Unit>() { // from class: com.example.xie.workbench.table.TableOpenSheetKt$TableOpenSheet$2$1$1$1
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                            invoke2(th);
                            return Unit.INSTANCE;
                        }

                        /* renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(Throwable th) {
                            TablePdfSource tablePdfSource = TablePdfSource.this;
                            if (tablePdfSource != null) {
                                tablePdfSource.close();
                            }
                        }
                    });
                } else if (TableOpenSheet$lambda$10 != null) {
                    TableOpenSheet$lambda$10.close();
                }
                if (TableOpenSheet$lambda$13 != null) {
                    TableOpenSheet$lambda$13.recycle();
                }
                if (Intrinsics.areEqual(WorkbenchState.this.getSheet(), str)) {
                    return;
                }
                TableOpenSheet$lambda$15 = TableOpenSheetKt.TableOpenSheet$lambda$15(state);
                TableOpenSheet$lambda$15.invoke(null, null);
            }
        };
    }
}
