package com.example.xie.workbench.table;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
import androidx.activity.compose.ManagedActivityResultLauncher;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.OutlinedTextFieldKt;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.RadioButtonKt;
import androidx.compose.material3.TextFieldColors;
import androidx.compose.p000ui.Alignment;
import androidx.compose.p000ui.ComposedModifierKt;
import androidx.compose.p000ui.Modifier;
import androidx.compose.p000ui.geometry.Offset;
import androidx.compose.p000ui.geometry.Size;
import androidx.compose.p000ui.graphics.AndroidCanvas_androidKt;
import androidx.compose.p000ui.graphics.Color;
import androidx.compose.p000ui.graphics.Shape;
import androidx.compose.p000ui.graphics.drawscope.DrawScope;
import androidx.compose.p000ui.graphics.drawscope.Stroke;
import androidx.compose.p000ui.input.pointer.PointerInputEventHandler;
import androidx.compose.p000ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.p000ui.layout.MeasurePolicy;
import androidx.compose.p000ui.node.ComposeUiNode;
import androidx.compose.p000ui.platform.TestTagKt;
import androidx.compose.p000ui.semantics.SemanticsModifierKt;
import androidx.compose.p000ui.semantics.SemanticsPropertiesKt;
import androidx.compose.p000ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.p000ui.text.TextStyle;
import androidx.compose.p000ui.text.input.VisualTransformation;
import androidx.compose.p000ui.unit.C1364Dp;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.core.app.NotificationCompat;
import com.example.xie.p003ui.theme.CloudColors;
import com.example.xie.workbench.ComponentsKt;
import com.example.xie.workbench.EditorDraft;
import com.example.xie.workbench.NoteDemoControlsKt;
import com.example.xie.workbench.NoteDemoStep;
import com.example.xie.workbench.PreviewPaperLayout;
import com.example.xie.workbench.PreviewRulersKt;
import com.example.xie.workbench.WorkbenchState;
import com.example.xie.workbench.lesson.LessonElement;
import com.example.xie.workbench.lesson.LessonPage;
import com.example.xie.workbench.localization.LocalizedUiKt;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KFunction;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import org.bouncycastle.asn1.cmc.BodyPartID;
import org.bouncycastle.i18n.TextBundle;
import org.bouncycastle.pqc.crypto.crystals.kyber.KyberEngine;

/* JADX INFO: compiled from: TableOpenSheet.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000P\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\u001a\u001f\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bH\u0001¢\u0006\u0002\u0010\f\u001aE\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0014\u0010\u0016\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0012\u0004\u0012\u00020\u00040\u0017H\u0003¢\u0006\u0002\u0010\u0018\"0\u0010\u0000\u001a\u001e\u0012\u001a\u0012\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u00040\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0019²\u0006\f\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u008a\u008e\u0002²\u0006\f\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u008a\u008e\u0002²\u0006 \u0010\u001c\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u00040\u0002X\u008a\u0084\u0002²\u0006\n\u0010\u001d\u001a\u00020\u000bX\u008a\u008e\u0002²\u0006\n\u0010\u001e\u001a\u00020\u0013X\u008a\u008e\u0002²\u0006\f\u0010\u001f\u001a\u0004\u0018\u00010\u0003X\u008a\u008e\u0002²\u0006\f\u0010 \u001a\u0004\u0018\u00010\u0003X\u008a\u008e\u0002²\u0006\f\u0010!\u001a\u0004\u0018\u00010\u0003X\u008a\u008e\u0002²\u0006\n\u0010\"\u001a\u00020\u0003X\u008a\u008e\u0002²\u0006\n\u0010#\u001a\u00020\u0013X\u008a\u008e\u0002²\u0006\n\u0010$\u001a\u00020\u0013X\u008a\u008e\u0002²\u0006\n\u0010%\u001a\u00020\u0013X\u008a\u008e\u0002²\u0006\n\u0010&\u001a\u00020\u0013X\u008a\u008e\u0002²\u0006\n\u0010'\u001a\u00020\u0013X\u008a\u008e\u0002²\u0006\n\u0010(\u001a\u00020\u000bX\u008a\u008e\u0002²\u0006\f\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u008a\u008e\u0002²\u0006\n\u0010)\u001a\u00020\u0013X\u008a\u008e\u0002²\u0006\f\u0010*\u001a\u0004\u0018\u00010\u0003X\u008a\u008e\u0002²\u0006\f\u0010+\u001a\u0004\u0018\u00010,X\u008a\u008e\u0002"}, m444d2 = {"LocalTablePdfRecovery", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "Lkotlin/Function2;", "", "", "getLocalTablePdfRecovery", "()Landroidx/compose/runtime/ProvidableCompositionLocal;", "TableOpenSheet", "state", "Lcom/example/xie/workbench/WorkbenchState;", "initialAction", "", "(Lcom/example/xie/workbench/WorkbenchState;ILandroidx/compose/runtime/Composer;II)V", "PdfSelectionPreview", "bitmap", "Landroid/graphics/Bitmap;", "selection", "Landroid/graphics/RectF;", "enabled", "", "modifier", "Landroidx/compose/ui/Modifier;", "onChange", "Lkotlin/Function1;", "(Landroid/graphics/Bitmap;Landroid/graphics/RectF;ZLandroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "app", "source", "Lcom/example/xie/workbench/table/TablePdfSource;", "rememberRecovery", "page", "picking", "checkpoint", "selectedUri", "pendingUri", "range", "table", TextBundle.TEXT_ENTRY, "red", "original", "fit", "action", "busy", NotificationCompat.CATEGORY_STATUS, "job", "Lkotlinx/coroutines/Job;"}, m445k = 2, m446mv = {2, 2, 0}, m448xi = 48)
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
                return Unit.INSTANCE;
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

    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r24v0 androidx.compose.runtime.MutableState
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.dex.visitors.ModVisitor.anonymousCallArgMod(ModVisitor.java:535)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.ModVisitor.processAnonymousConstructor(ModVisitor.java:528)
        	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:111)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
        */
    public static final void TableOpenSheet(final com.example.xie.workbench.WorkbenchState r49, int r50, androidx.compose.runtime.Composer r51, final int r52, final int r53) {
        /*
            Method dump skipped, instruction units count: 2035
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
        Bitmap bitmapTableOpenSheet$lambda$13 = TableOpenSheet$lambda$13(mutableState);
        if (bitmapTableOpenSheet$lambda$13 != null) {
            bitmapTableOpenSheet$lambda$13.recycle();
        }
        mutableState.setValue(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void TableOpenSheet$syncRecovery(String str, MutableState<Boolean> mutableState, MutableState<String> mutableState2, MutableState<String> mutableState3, State<? extends Function2<? super String, ? super String, Unit>> state, MutableState<String> mutableState4) {
        boolean z = (!TableOpenSheet$lambda$22(mutableState) && TableOpenSheet$lambda$30(mutableState2) == null && TableOpenSheet$lambda$34(mutableState3) == null) ? false : true;
        Function2<String, String, Unit> function2TableOpenSheet$lambda$15 = TableOpenSheet$lambda$15(state);
        if (!z) {
            str = null;
        }
        String strTableOpenSheet$lambda$26 = TableOpenSheet$lambda$26(mutableState4);
        if (!z) {
            strTableOpenSheet$lambda$26 = null;
        }
        function2TableOpenSheet$lambda$15.invoke(str, strTableOpenSheet$lambda$26);
        if (z) {
            return;
        }
        mutableState4.setValue(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void TableOpenSheet$dismiss(WorkbenchState workbenchState, MutableState<Job> mutableState, State<? extends Function2<? super String, ? super String, Unit>> state) {
        Job jobTableOpenSheet$lambda$74 = TableOpenSheet$lambda$74(mutableState);
        if (jobTableOpenSheet$lambda$74 != null) {
            Job.DefaultImpls.cancel$default(jobTableOpenSheet$lambda$74, (CancellationException) null, 1, (Object) null);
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
        TablePdfSource tablePdfSourceTableOpenSheet$lambda$10 = TableOpenSheet$lambda$10(mutableState);
        if (tablePdfSourceTableOpenSheet$lambda$10 == null) {
            return;
        }
        Job jobTableOpenSheet$lambda$74 = TableOpenSheet$lambda$74(mutableState2);
        if (jobTableOpenSheet$lambda$74 != null) {
            Job.DefaultImpls.cancel$default(jobTableOpenSheet$lambda$74, (CancellationException) null, 1, (Object) null);
        }
        TableOpenSheet$lambda$69(mutableState3, true);
        mutableState4.setValue(null);
        mutableState2.setValue(BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new TableOpenSheetKt$TableOpenSheet$preview$1(i, tablePdfSourceTableOpenSheet$lambda$10, mutableState5, mutableIntState, workbenchState, mutableState4, mutableState3, null), 3, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void TableOpenSheet$openPdf(CoroutineScope coroutineScope, MutableState<Job> mutableState, MutableState<Boolean> mutableState2, MutableState<String> mutableState3, Context context, MutableIntState mutableIntState, MutableState<TablePdfSource> mutableState4, MutableState<Bitmap> mutableState5, MutableState<String> mutableState6, MutableState<String> mutableState7, MutableState<String> mutableState8, MutableState<RectF> mutableState9, String str, MutableState<Boolean> mutableState10, State<? extends Function2<? super String, ? super String, Unit>> state, MutableState<String> mutableState11, WorkbenchState workbenchState, String str2, boolean z) {
        Job jobTableOpenSheet$lambda$74 = TableOpenSheet$lambda$74(mutableState);
        if (jobTableOpenSheet$lambda$74 != null) {
            Job.DefaultImpls.cancel$default(jobTableOpenSheet$lambda$74, (CancellationException) null, 1, (Object) null);
        }
        TableOpenSheet$lambda$69(mutableState2, true);
        mutableState3.setValue(null);
        mutableState.setValue(BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new TableOpenSheetKt$TableOpenSheet$openPdf$1(str2, z, context, mutableIntState, mutableState4, mutableState5, mutableState6, mutableState7, mutableState8, mutableState9, str, mutableState10, state, mutableState11, workbenchState, mutableState3, mutableState2, null), 3, null));
    }

    static final Unit TableOpenSheet$lambda$83$lambda$82(MutableState mutableState, MutableState mutableState2, String str, MutableState mutableState3, State state, MutableState mutableState4, CoroutineScope coroutineScope, MutableState mutableState5, MutableState mutableState6, MutableState mutableState7, Context context, MutableIntState mutableIntState, MutableState mutableState8, MutableState mutableState9, MutableState mutableState10, MutableState mutableState11, WorkbenchState workbenchState, Uri uri) {
        String strTableOpenSheet$lambda$30;
        TableOpenSheet$lambda$23(mutableState, false);
        mutableState2.setValue(uri != null ? uri.toString() : null);
        TableOpenSheet$syncRecovery(str, mutableState, mutableState3, mutableState2, state, mutableState4);
        if (uri != null) {
            String string = uri.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            TableOpenSheet$openPdf(coroutineScope, mutableState5, mutableState6, mutableState7, context, mutableIntState, mutableState8, mutableState9, mutableState3, mutableState2, mutableState10, mutableState11, str, mutableState, state, mutableState4, workbenchState, string, true);
        } else if (TableOpenSheet$lambda$10(mutableState8) == null && (strTableOpenSheet$lambda$30 = TableOpenSheet$lambda$30(mutableState3)) != null) {
            TableOpenSheet$openPdf(coroutineScope, mutableState5, mutableState6, mutableState7, context, mutableIntState, mutableState8, mutableState9, mutableState3, mutableState2, mutableState10, mutableState11, str, mutableState, state, mutableState4, workbenchState, strTableOpenSheet$lambda$30, false);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void TableOpenSheet$choosePdf(NoteDemoStep noteDemoStep, CoroutineScope coroutineScope, MutableState<Boolean> mutableState, WorkbenchState workbenchState, ManagedActivityResultLauncher<String[], Uri> managedActivityResultLauncher, MutableState<String> mutableState2, MutableState<Boolean> mutableState3, String str, MutableState<String> mutableState4, MutableState<String> mutableState5, State<? extends Function2<? super String, ? super String, Unit>> state, MutableState<String> mutableState6, MutableState<Job> mutableState7) {
        if (noteDemoStep != null) {
            return;
        }
        TableOpenSheet$lambda$69(mutableState, true);
        mutableState7.setValue(BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new TableOpenSheetKt$TableOpenSheet$choosePdf$1(workbenchState, managedActivityResultLauncher, mutableState2, mutableState3, str, mutableState4, mutableState5, state, mutableState6, mutableState, null), 3, null));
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
            Modifier modifierTestTag = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "table_import");
            boolean z3 = (z || TableOpenSheet$lambda$22(mutableState7) || num == null || (!z2 && !TableOpenSheet$lambda$42(mutableState2) && !TableOpenSheet$lambda$46(mutableState3) && !TableOpenSheet$lambda$50(mutableState4))) ? false : true;
            ComposerKt.sourceInformationMarkerStart(composer, -1970867763, "CC(remember):TableOpenSheet.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(editorDraft) | composer.changed(z2) | composer.changed(mutableIntState) | composer.changed(mutableState) | composer.changed(mutableState2) | composer.changed(mutableState3) | composer.changed(mutableState4) | composer.changed(mutableState5) | composer.changedInstance(coroutineScope) | composer.changed(mutableState6) | composer.changedInstance(workbenchState) | composer.changed(state);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                Function0 function0 = new Function0() { // from class: com.example.xie.workbench.table.TableOpenSheetKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TableOpenSheetKt.TableOpenSheet$lambda$89$lambda$88$lambda$87(editorDraft, z2, coroutineScope, mutableState8, mutableIntState, mutableState, mutableState9, mutableState2, mutableState3, mutableState4, mutableState5, workbenchState, mutableState10, mutableState11, mutableState6, state, mutableState12);
                    }
                };
                composer2 = composer;
                composer2.updateRememberedValue(function0);
                objRememberedValue = function0;
            } else {
                composer2 = composer;
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComponentsKt.PrimaryButton(str, modifierTestTag, z3, null, (Function0) objRememberedValue, composer2, 48, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit TableOpenSheet$lambda$89$lambda$88$lambda$87(EditorDraft editorDraft, boolean z, CoroutineScope coroutineScope, MutableState mutableState, MutableIntState mutableIntState, MutableState mutableState2, MutableState mutableState3, MutableState mutableState4, MutableState mutableState5, MutableState mutableState6, MutableState mutableState7, WorkbenchState workbenchState, MutableState mutableState8, MutableState mutableState9, MutableState mutableState10, State state, MutableState mutableState11) {
        PdfImportOptions pdfImportOptions;
        TablePdfSource tablePdfSourceTableOpenSheet$lambda$10 = TableOpenSheet$lambda$10(mutableState);
        if (tablePdfSourceTableOpenSheet$lambda$10 == null) {
            return Unit.INSTANCE;
        }
        if (z) {
            boolean z2 = TableOpenSheet$lambda$62(mutableIntState) == 2;
            boolean z3 = TableOpenSheet$lambda$62(mutableIntState) == 3;
            boolean zTableOpenSheet$lambda$54 = TableOpenSheet$lambda$54(mutableState2);
            RectF rectFTableOpenSheet$lambda$65 = TableOpenSheet$lambda$65(mutableState3);
            pdfImportOptions = new PdfImportOptions(false, z2, z3, zTableOpenSheet$lambda$54, false, rectFTableOpenSheet$lambda$65 != null ? new RectF(rectFTableOpenSheet$lambda$65) : null, 16, null);
        } else {
            boolean zTableOpenSheet$lambda$42 = TableOpenSheet$lambda$42(mutableState4);
            boolean zTableOpenSheet$lambda$46 = TableOpenSheet$lambda$46(mutableState5);
            boolean zTableOpenSheet$lambda$50 = TableOpenSheet$lambda$50(mutableState6);
            boolean zTableOpenSheet$lambda$55 = TableOpenSheet$lambda$54(mutableState2);
            boolean zTableOpenSheet$lambda$58 = TableOpenSheet$lambda$58(mutableState7);
            RectF rectFTableOpenSheet$lambda$66 = TableOpenSheet$lambda$65(mutableState3);
            pdfImportOptions = new PdfImportOptions(zTableOpenSheet$lambda$42, zTableOpenSheet$lambda$46, zTableOpenSheet$lambda$50, zTableOpenSheet$lambda$55, zTableOpenSheet$lambda$58, rectFTableOpenSheet$lambda$66 != null ? new RectF(rectFTableOpenSheet$lambda$66) : null);
        }
        mutableState11.setValue(BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new TableOpenSheetKt$TableOpenSheet$5$1$1$1(workbenchState, mutableState8, mutableState9, tablePdfSourceTableOpenSheet$lambda$10, z, editorDraft, pdfImportOptions, mutableState10, coroutineScope, mutableIntState, state, null), 3, null));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:182:0x0942  */
    /* JADX WARN: Code duplicated, block: B:188:0x0957  */
    /* JADX WARN: Multi-variable type inference failed */
    static final Unit TableOpenSheet$lambda$124(boolean z, NoteDemoStep noteDemoStep, final CoroutineScope coroutineScope, MutableState mutableState, final WorkbenchState workbenchState, MutableState mutableState2, MutableState mutableState3, MutableState mutableState4, State state, String str, ManagedActivityResultLauncher managedActivityResultLauncher, Integer num, Bitmap bitmap, final MutableState mutableState5, boolean z2, final MutableState mutableState6, final MutableState mutableState7, final MutableState mutableState8, final MutableState mutableState9, final MutableState mutableState10, EditorDraft editorDraft, boolean z3, final MutableState mutableState11, final MutableState mutableState12, final MutableState mutableState13, final MutableState mutableState14, final MutableState mutableState15, final MutableIntState mutableIntState, final MutableState mutableState16, final MutableIntState mutableIntState2, ColumnScope SheetFrame, Composer composer, int i) {
        Composer composer2;
        WorkbenchState workbenchState2;
        String str2;
        String str3;
        String str4;
        int i2;
        boolean z4;
        boolean z5;
        boolean zChanged;
        Object objRememberedValue;
        boolean z6;
        String str5;
        int i3;
        Composer composer3;
        boolean z7;
        Composer composer4;
        Intrinsics.checkNotNullParameter(SheetFrame, "$this$SheetFrame");
        ComposerKt.sourceInformation(composer, "C185@9309L11,185@9196L125:TableOpenSheet.kt#yxfje4");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(780897364, i, -1, "com.example.xie.workbench.table.TableOpenSheet.<anonymous> (TableOpenSheet.kt:185)");
            }
            Modifier modifierTestTag = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "table_pick_pdf");
            boolean z8 = (z || TableOpenSheet$lambda$22(mutableState2)) ? false : true;
            ComposerKt.sourceInformationMarkerStart(composer, -1176906049, "CC(remember):TableOpenSheet.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(noteDemoStep) | composer.changedInstance(coroutineScope) | composer.changed(mutableState) | composer.changedInstance(workbenchState) | composer.changed(mutableState2) | composer.changed(mutableState3) | composer.changed(mutableState4) | composer.changed(state) | composer.changed(str) | composer.changedInstance(managedActivityResultLauncher);
            TableOpenSheetKt$TableOpenSheet$6$1$1 tableOpenSheetKt$TableOpenSheet$6$1$1RememberedValue = composer.rememberedValue();
            if (zChangedInstance || tableOpenSheetKt$TableOpenSheet$6$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                composer2 = composer;
                workbenchState2 = workbenchState;
                tableOpenSheetKt$TableOpenSheet$6$1$1RememberedValue = new TableOpenSheetKt$TableOpenSheet$6$1$1(noteDemoStep, coroutineScope, mutableState11, workbenchState, managedActivityResultLauncher, mutableState, mutableState2, str, mutableState3, mutableState4, state, mutableState12, mutableState13);
                composer2.updateRememberedValue(tableOpenSheetKt$TableOpenSheet$6$1$1RememberedValue);
            } else {
                composer2 = composer;
                workbenchState2 = workbenchState;
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            Composer composer5 = composer2;
            ComponentsKt.SecondaryButton("选择PDF", modifierTestTag, false, z8, (Function0) ((KFunction) tableOpenSheetKt$TableOpenSheet$6$1$1RememberedValue), composer5, 54, 4);
            String str6 = "C101@5233L9:Row.kt#2w3rfo";
            String str7 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
            if (num != null) {
                composer5.startReplaceGroup(-2124270533);
                ComposerKt.sourceInformation(composer5, "191@9640L23,191@9612L380,196@10029L20,196@10101L22,196@10005L230");
                Bitmap bitmapTableOpenSheet$lambda$13 = TableOpenSheet$lambda$13(mutableState14);
                if (bitmapTableOpenSheet$lambda$13 == null) {
                    bitmapTableOpenSheet$lambda$13 = bitmap;
                }
                if (bitmapTableOpenSheet$lambda$13 == null) {
                    composer5.startReplaceGroup(-2124260738);
                    composer5.endReplaceGroup();
                    str5 = "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh";
                    composer3 = composer5;
                    i3 = 54;
                } else {
                    composer5.startReplaceGroup(-2124260737);
                    ComposerKt.sourceInformation(composer5, "*189@9567L18,188@9423L162");
                    RectF rectFTableOpenSheet$lambda$65 = TableOpenSheet$lambda$65(mutableState15);
                    boolean z9 = !z && noteDemoStep == null;
                    Modifier.Companion companion = Modifier.INSTANCE;
                    Modifier modifierM1479height3ABfNKs = noteDemoStep == null ? companion : SizeKt.m1479height3ABfNKs(companion, C1364Dp.m8149constructorimpl(160.0f));
                    ComposerKt.sourceInformationMarkerStart(composer5, -329717375, r9);
                    Object objRememberedValue2 = composer5.rememberedValue();
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new Function1() { // from class: com.example.xie.workbench.table.TableOpenSheetKt$$ExternalSyntheticLambda11
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return TableOpenSheetKt.TableOpenSheet$lambda$124$lambda$93$lambda$92$lambda$91(mutableState15, (RectF) obj);
                            }
                        };
                        composer5.updateRememberedValue(objRememberedValue2);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer5);
                    str5 = "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh";
                    i3 = 54;
                    PdfSelectionPreview(bitmapTableOpenSheet$lambda$13, rectFTableOpenSheet$lambda$65, z9, modifierM1479height3ABfNKs, (Function1) objRememberedValue2, composer5, 24576);
                    composer3 = composer5;
                    Unit unit = Unit.INSTANCE;
                    composer3.endReplaceGroup();
                    Unit unit2 = Unit.INSTANCE;
                }
                Modifier modifierNoteDemoTarget = NoteDemoControlsKt.noteDemoTarget(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "PDF翻页", composer3, i3);
                Arrangement.HorizontalOrVertical spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
                ComposerKt.sourceInformationMarkerStart(composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(spaceBetween, Alignment.INSTANCE.getTop(), composer3, 6);
                ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, str5);
                int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, modifierNoteDemoTarget);
                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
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
                Composer composerM4636constructorimpl = Updater.m4636constructorimpl(composer3);
                Updater.m4644setimpl(composerM4636constructorimpl, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4644setimpl(composerM4636constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4640initimpl(composerM4636constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4642reconcileimpl(composerM4636constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4644setimpl(composerM4636constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer3, -447952936, "C192@9741L17,192@9730L73,193@9820L58,194@9906L17,194@9895L83:TableOpenSheet.kt#yxfje4");
                ComposerKt.sourceInformationMarkerStart(composer3, 1925212676, r9);
                boolean zChangedInstance2 = composer3.changedInstance(r2) | composer3.changed(mutableIntState) | composer3.changedInstance(workbenchState2);
                Object objRememberedValue3 = composer3.rememberedValue();
                if (zChangedInstance2 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    final WorkbenchState workbenchState3 = workbenchState2;
                    z7 = true;
                    composer4 = composer;
                    Function0 function0 = new Function0() { // from class: com.example.xie.workbench.table.TableOpenSheetKt$$ExternalSyntheticLambda32
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TableOpenSheetKt.TableOpenSheet$lambda$124$lambda$98$lambda$95$lambda$94(mutableIntState, coroutineScope, mutableState16, mutableState13, mutableState11, mutableState12, mutableState14, workbenchState3);
                        }
                    };
                    composer4.updateRememberedValue(function0);
                    objRememberedValue3 = function0;
                } else {
                    composer4 = composer3;
                    z7 = true;
                }
                Function0 function1 = (Function0) objRememberedValue3;
                ComposerKt.sourceInformationMarkerEnd(composer4);
                str3 = "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo";
                boolean z10 = z7;
                ButtonKt.TextButton(function1, null, (z || TableOpenSheet$lambda$18(mutableIntState) <= 0) ? false : z7, null, null, null, null, null, null, ComposableSingletons$TableOpenSheetKt.INSTANCE.getLambda$183163984$app(), composer, 805306368, 506);
                LocalizedUiKt.m8673UiTextIbK3jfQ((TableOpenSheet$lambda$18(mutableIntState) + 1) + " / " + num, PaddingKt.m1451paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, C1364Dp.m8149constructorimpl(12.0f), 0.0f, 0.0f, 13, null), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composer, 48, 0, 262140);
                ComposerKt.sourceInformationMarkerStart(composer, 1925217956, r9);
                boolean zChangedInstance3 = composer.changedInstance(coroutineScope) | composer.changed(mutableIntState) | composer.changedInstance(workbenchState);
                Object objRememberedValue4 = composer.rememberedValue();
                if (zChangedInstance3 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    Function0 function2 = new Function0() { // from class: com.example.xie.workbench.table.TableOpenSheetKt$$ExternalSyntheticLambda33
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TableOpenSheetKt.TableOpenSheet$lambda$124$lambda$98$lambda$97$lambda$96(mutableIntState, coroutineScope, mutableState16, mutableState13, mutableState11, mutableState12, mutableState14, workbenchState);
                        }
                    };
                    composer.updateRememberedValue(function2);
                    objRememberedValue4 = function2;
                }
                Function0 function3 = (Function0) objRememberedValue4;
                ComposerKt.sourceInformationMarkerEnd(composer);
                ButtonKt.TextButton(function3, null, (z || TableOpenSheet$lambda$18(mutableIntState) >= num.intValue() + (-1)) ? false : z10 ? 1 : 0, null, null, null, null, null, null, ComposableSingletons$TableOpenSheetKt.INSTANCE.getLambda$927307079$app(), composer, 805306368, 506);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                String strTableOpenSheet$lambda$38 = TableOpenSheet$lambda$38(mutableState5);
                ComposerKt.sourceInformationMarkerStart(composer, -1176883000, r9);
                boolean zChanged2 = composer.changed(mutableState5);
                Object objRememberedValue5 = composer.rememberedValue();
                if (zChanged2 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue5 = new Function1() { // from class: com.example.xie.workbench.table.TableOpenSheetKt$$ExternalSyntheticLambda34
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return TableOpenSheetKt.TableOpenSheet$lambda$124$lambda$100$lambda$99(mutableState5, (String) obj);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue5);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                str2 = str5;
                OutlinedTextFieldKt.OutlinedTextField(strTableOpenSheet$lambda$38, (Function1<? super String, Unit>) objRememberedValue5, NoteDemoControlsKt.noteDemoTarget(TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, z10 ? 1 : 0, null), "table_pdf_range"), "页码范围", composer, 54), !z, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$TableOpenSheetKt.INSTANCE.m8677getLambda$1756550583$app(), (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$TableOpenSheetKt.INSTANCE.m8676getLambda$1513013720$app(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, composer, 14155776, 12582912, 0, 8257328);
                composer5 = composer;
                if (TableOpenSheet$lambda$65(mutableState15) != null) {
                    composer5.startReplaceGroup(-2123393853);
                    ComposerKt.sourceInformation(composer5, "198@10367L22,198@10279L16,198@10268L139");
                    boolean z11 = !z;
                    Modifier modifierNoteDemoTarget2 = NoteDemoControlsKt.noteDemoTarget(TestTagKt.testTag(Modifier.INSTANCE, "table_clear_selection"), "取消框选", composer5, 54);
                    ComposerKt.sourceInformationMarkerStart(composer5, -1176875004, "CC(remember):TableOpenSheet.kt#9igjgp");
                    Object objRememberedValue6 = composer5.rememberedValue();
                    if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue6 = new Function0() { // from class: com.example.xie.workbench.table.TableOpenSheetKt$$ExternalSyntheticLambda35
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return TableOpenSheetKt.TableOpenSheet$lambda$124$lambda$102$lambda$101(mutableState15);
                            }
                        };
                        composer5.updateRememberedValue(objRememberedValue6);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer5);
                    ButtonKt.TextButton((Function0) objRememberedValue6, modifierNoteDemoTarget2, z11, null, null, null, null, null, null, ComposableSingletons$TableOpenSheetKt.INSTANCE.m8678getLambda$490274553$app(), composer5, 805306374, 504);
                    composer5.endReplaceGroup();
                    str4 = "CC(remember):TableOpenSheet.kt#9igjgp";
                } else {
                    composer5.startReplaceGroup(-1176870291);
                    ComposerKt.sourceInformation(composer5, "199@10461L10,199@10425L57");
                    str4 = "CC(remember):TableOpenSheet.kt#9igjgp";
                    LocalizedUiKt.m8673UiTextIbK3jfQ("拖动框选文字区域", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer5, MaterialTheme.$stable).getBodySmall(), false, composer, 6, 0, 196606);
                    composer5 = composer;
                    composer5.endReplaceGroup();
                }
                composer5.endReplaceGroup();
                i2 = -2133585010;
            } else {
                str2 = "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh";
                str7 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                str3 = "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo";
                str4 = r9;
                i2 = -2133585010;
                composer5.startReplaceGroup(-2133585010);
                composer5.endReplaceGroup();
            }
            if (z) {
                String str8 = str7;
                String str9 = str2;
                composer5.startReplaceGroup(-1176829442);
                ComposerKt.sourceInformation(composer5, "220@11803L25,218@11695L266");
                Modifier modifierNoteDemoTarget3 = NoteDemoControlsKt.noteDemoTarget(SizeKt.m1481heightInVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), z3 ? C1364Dp.m8149constructorimpl(24.0f) : C1364Dp.m8149constructorimpl(0.0f), 0.0f, 2, null), "PDF导入进度", composer5, 48);
                Alignment center = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart(composer5, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                ComposerKt.sourceInformationMarkerStart(composer5, -1159599143, str9);
                int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer5, 0));
                CompositionLocalMap currentCompositionLocalMap2 = composer5.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer5, modifierNoteDemoTarget3);
                Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer5, -553112988, str8);
                if (!(composer5.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer5.startReusableNode();
                if (composer5.getInserting()) {
                    composer5.createNode(constructor2);
                } else {
                    composer5.useNode();
                }
                Composer composerM4636constructorimpl2 = Updater.m4636constructorimpl(composer5);
                Updater.m4644setimpl(composerM4636constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4644setimpl(composerM4636constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4640initimpl(composerM4636constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4642reconcileimpl(composerM4636constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4644setimpl(composerM4636constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer5, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer5, 1685258302, "C223@11903L48:TableOpenSheet.kt#yxfje4");
                ProgressIndicatorKt.m3009LinearProgressIndicatorrIrjwxo(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0L, 0L, 0, 0.0f, composer5, 6, 30);
                ComposerKt.sourceInformationMarkerEnd(composer5);
                ComposerKt.sourceInformationMarkerEnd(composer5);
                composer5.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer5);
                ComposerKt.sourceInformationMarkerEnd(composer5);
                ComposerKt.sourceInformationMarkerEnd(composer5);
                composer5.endReplaceGroup();
            } else {
                composer5.startReplaceGroup(-2123114822);
                ComposerKt.sourceInformation(composer5, "202@10608L10,202@10531L88,203@10697L25,203@10632L91,204@10802L25,204@10736L92,208@11026L8,208@10962L73,209@11080L10,209@11048L54,*213@11376L21,213@11348L317");
                boolean z12 = TableOpenSheet$lambda$42(mutableState6) && !z2;
                boolean z13 = !z2;
                String str10 = str4;
                ComposerKt.sourceInformationMarkerStart(composer5, -1176864482, str10);
                boolean zChanged3 = composer5.changed(mutableState6);
                Object objRememberedValue7 = composer5.rememberedValue();
                if (zChanged3 || objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue7 = new Function1() { // from class: com.example.xie.workbench.table.TableOpenSheetKt$$ExternalSyntheticLambda36
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return TableOpenSheetKt.TableOpenSheet$lambda$124$lambda$104$lambda$103(mutableState6, ((Boolean) obj).booleanValue());
                        }
                    };
                    composer5.updateRememberedValue(objRememberedValue7);
                }
                ComposerKt.sourceInformationMarkerEnd(composer5);
                ComponentsKt.ToggleSetting("表格", null, z12, z13, false, false, (Function1) objRememberedValue7, composer5, 6, 50);
                boolean zTableOpenSheet$lambda$50 = TableOpenSheet$lambda$50(mutableState7);
                boolean z14 = !z2;
                ComposerKt.sourceInformationMarkerStart(composer5, -1176861619, str10);
                boolean zChanged4 = composer5.changed(mutableState7) | composer5.changed(mutableState8);
                Object objRememberedValue8 = composer5.rememberedValue();
                if (zChanged4 || objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue8 = new Function1() { // from class: com.example.xie.workbench.table.TableOpenSheetKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return TableOpenSheetKt.TableOpenSheet$lambda$124$lambda$106$lambda$105(mutableState7, mutableState8, ((Boolean) obj).booleanValue());
                        }
                    };
                    composer5.updateRememberedValue(objRememberedValue8);
                }
                ComposerKt.sourceInformationMarkerEnd(composer5);
                ComponentsKt.ToggleSetting("提取红色文字", null, zTableOpenSheet$lambda$50, z14, false, false, (Function1) objRememberedValue8, composer5, 6, 50);
                boolean zTableOpenSheet$lambda$46 = TableOpenSheet$lambda$46(mutableState8);
                boolean z15 = !z2;
                ComposerKt.sourceInformationMarkerStart(composer5, -1176858259, str10);
                boolean zChanged5 = composer5.changed(mutableState8) | composer5.changed(mutableState7);
                Object objRememberedValue9 = composer5.rememberedValue();
                if (zChanged5 || objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue9 = new Function1() { // from class: com.example.xie.workbench.table.TableOpenSheetKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return TableOpenSheetKt.TableOpenSheet$lambda$124$lambda$108$lambda$107(mutableState8, mutableState7, ((Boolean) obj).booleanValue());
                        }
                    };
                    composer5.updateRememberedValue(objRememberedValue9);
                }
                ComposerKt.sourceInformationMarkerEnd(composer5);
                ComponentsKt.ToggleSetting("提取全部文字", null, zTableOpenSheet$lambda$46, z15, false, false, (Function1) objRememberedValue9, composer5, 6, 50);
                if (TableOpenSheet$lambda$46(mutableState8) || TableOpenSheet$lambda$50(mutableState7)) {
                    composer5.startReplaceGroup(-2122812944);
                    ComposerKt.sourceInformation(composer5, "206@10921L13,206@10873L62");
                    boolean zTableOpenSheet$lambda$54 = TableOpenSheet$lambda$54(mutableState9);
                    ComposerKt.sourceInformationMarkerStart(composer5, -1176854463, str10);
                    boolean zChanged6 = composer5.changed(mutableState9);
                    Object objRememberedValue10 = composer5.rememberedValue();
                    if (zChanged6 || objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue10 = new Function1() { // from class: com.example.xie.workbench.table.TableOpenSheetKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return TableOpenSheetKt.TableOpenSheet$lambda$124$lambda$110$lambda$109(mutableState9, ((Boolean) obj).booleanValue());
                            }
                        };
                        composer5.updateRememberedValue(objRememberedValue10);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer5);
                    ComponentsKt.ToggleSetting("保留原换行", null, zTableOpenSheet$lambda$54, false, false, false, (Function1) objRememberedValue10, composer5, 6, 58);
                } else {
                    composer5.startReplaceGroup(i2);
                }
                composer5.endReplaceGroup();
                boolean zTableOpenSheet$lambda$58 = TableOpenSheet$lambda$58(mutableState10);
                boolean z16 = !z2;
                ComposerKt.sourceInformationMarkerStart(composer5, -1176851108, str10);
                boolean zChanged7 = composer5.changed(mutableState10);
                Object objRememberedValue11 = composer5.rememberedValue();
                if (zChanged7 || objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue11 = new Function1() { // from class: com.example.xie.workbench.table.TableOpenSheetKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return TableOpenSheetKt.TableOpenSheet$lambda$124$lambda$112$lambda$111(mutableState10, ((Boolean) obj).booleanValue());
                        }
                    };
                    composer5.updateRememberedValue(objRememberedValue11);
                }
                ComposerKt.sourceInformationMarkerEnd(composer5);
                ComponentsKt.ToggleSetting("内容自适应", null, zTableOpenSheet$lambda$58, z16, false, false, (Function1) objRememberedValue11, composer5, 6, 50);
                String str11 = str10;
                LocalizedUiKt.m8673UiTextIbK3jfQ("导入方式", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer5, MaterialTheme.$stable).getTitleSmall(), false, composer, 6, 0, 196606);
                composer5 = composer;
                List listDrop = CollectionsKt.drop(editorDraft.getLesson().getPages(), editorDraft.getPage());
                if (!(listDrop instanceof Collection) || !listDrop.isEmpty()) {
                    Iterator it = listDrop.iterator();
                    loop1: while (true) {
                        if (!it.hasNext()) {
                            z4 = false;
                            break;
                        }
                        List<LessonElement> elements = ((LessonPage) it.next()).getElements();
                        if (!(elements instanceof Collection) || !elements.isEmpty()) {
                            Iterator<T> it2 = elements.iterator();
                            while (it2.hasNext()) {
                                if (((LessonElement) it2.next()).getVector().isEmpty()) {
                                    z4 = true;
                                    break loop1;
                                }
                            }
                        }
                    }
                } else {
                    z4 = false;
                    break;
                }
                int i4 = 0;
                int i5 = 1;
                int i6 = 2;
                Iterator it3 = CollectionsKt.listOf((Object[]) new String[]{"新建", "追加页面", "只导入全部内容", "只导入红色内容"}).iterator();
                final int i7 = 0;
                while (it3.hasNext()) {
                    Object next = it3.next();
                    int i8 = i7 + 1;
                    if (i7 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    final String str12 = (String) next;
                    Modifier modifierNoteDemoTarget4 = NoteDemoControlsKt.noteDemoTarget(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, i5, null), str12, composer5, 6);
                    String str13 = str3;
                    ComposerKt.sourceInformationMarkerStart(composer5, 844473419, str13);
                    MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composer5, i4);
                    String str14 = str2;
                    ComposerKt.sourceInformationMarkerStart(composer5, -1159599143, str14);
                    int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer5, i4));
                    CompositionLocalMap currentCompositionLocalMap3 = composer5.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer5, modifierNoteDemoTarget4);
                    Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                    String str15 = str7;
                    ComposerKt.sourceInformationMarkerStart(composer5, -553112988, str15);
                    if (!(composer5.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer5.startReusableNode();
                    if (composer5.getInserting()) {
                        composer5.createNode(constructor3);
                    } else {
                        composer5.useNode();
                    }
                    Composer composerM4636constructorimpl3 = Updater.m4636constructorimpl(composer5);
                    Updater.m4644setimpl(composerM4636constructorimpl3, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4644setimpl(composerM4636constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m4640initimpl(composerM4636constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m4642reconcileimpl(composerM4636constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m4644setimpl(composerM4636constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                    String str16 = str6;
                    ComposerKt.sourceInformationMarkerStart(composer5, 1456264949, str16);
                    RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer5, -1628106319, "C214@11447L21,214@11421L130,215@11583L21,215@11632L15,215@11572L75:TableOpenSheet.kt#yxfje4");
                    int i9 = TableOpenSheet$lambda$62(mutableIntState2) == i7 ? i5 : 0;
                    int i10 = (i7 < i6 || z4) ? i5 : 0;
                    Modifier modifierTestTag2 = TestTagKt.testTag(Modifier.INSTANCE, "table_import_action_" + i7);
                    String str17 = str11;
                    ComposerKt.sourceInformationMarkerStart(composer5, 778765061, str17);
                    Iterator it4 = it3;
                    boolean zChanged8 = composer5.changed(mutableIntState2) | composer5.changed(mutableState8) | composer5.changed(mutableState7) | composer5.changed(i7);
                    Object objRememberedValue12 = composer5.rememberedValue();
                    if (zChanged8) {
                        z5 = z4;
                    } else {
                        z5 = z4;
                        if (objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer5);
                        RadioButtonKt.RadioButton(i9, (Function0) objRememberedValue12, modifierTestTag2, i10, null, null, composer5, 0, 48);
                        ComposerKt.sourceInformationMarkerStart(composer5, 778769413, str17);
                        zChanged = composer5.changed(mutableIntState2) | composer5.changed(mutableState8) | composer5.changed(mutableState7) | composer5.changed(i7);
                        objRememberedValue = composer5.rememberedValue();
                        if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = new Function0() { // from class: com.example.xie.workbench.table.TableOpenSheetKt$$ExternalSyntheticLambda30
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return TableOpenSheetKt.m310x769797f1(i7, mutableIntState2, mutableState8, mutableState7);
                                }
                            };
                            composer5.updateRememberedValue(objRememberedValue);
                        }
                        Function0 function4 = (Function0) objRememberedValue;
                        ComposerKt.sourceInformationMarkerEnd(composer5);
                        if (i7 >= 2 || z5) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        ButtonKt.TextButton(function4, null, z6, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-818269011, true, new Function3() { // from class: com.example.xie.workbench.table.TableOpenSheetKt$$ExternalSyntheticLambda31
                            @Override // kotlin.jvm.functions.Function3
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return TableOpenSheetKt.TableOpenSheet$lambda$124$lambda$121$lambda$120$lambda$119(str12, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                            }
                        }, composer5, 54), composer5, 805306368, 506);
                        ComposerKt.sourceInformationMarkerEnd(composer5);
                        ComposerKt.sourceInformationMarkerEnd(composer5);
                        composer5.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer5);
                        ComposerKt.sourceInformationMarkerEnd(composer5);
                        ComposerKt.sourceInformationMarkerEnd(composer5);
                        it3 = it4;
                        z4 = z5;
                        i7 = i8;
                        str6 = str16;
                        str7 = str15;
                        str3 = str13;
                        str11 = str17;
                        str2 = str14;
                        i6 = 2;
                        i5 = 1;
                        i4 = 0;
                    }
                    objRememberedValue12 = new Function0() { // from class: com.example.xie.workbench.table.TableOpenSheetKt$$ExternalSyntheticLambda22
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TableOpenSheetKt.m309x67344d31(i7, mutableIntState2, mutableState8, mutableState7);
                        }
                    };
                    composer5.updateRememberedValue(objRememberedValue12);
                    ComposerKt.sourceInformationMarkerEnd(composer5);
                    RadioButtonKt.RadioButton(i9, (Function0) objRememberedValue12, modifierTestTag2, i10, null, null, composer5, 0, 48);
                    ComposerKt.sourceInformationMarkerStart(composer5, 778769413, str17);
                    zChanged = composer5.changed(mutableIntState2) | composer5.changed(mutableState8) | composer5.changed(mutableState7) | composer5.changed(i7);
                    objRememberedValue = composer5.rememberedValue();
                    if (zChanged) {
                        objRememberedValue = new Function0() { // from class: com.example.xie.workbench.table.TableOpenSheetKt$$ExternalSyntheticLambda30
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return TableOpenSheetKt.m310x769797f1(i7, mutableIntState2, mutableState8, mutableState7);
                            }
                        };
                        composer5.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = new Function0() { // from class: com.example.xie.workbench.table.TableOpenSheetKt$$ExternalSyntheticLambda30
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return TableOpenSheetKt.m310x769797f1(i7, mutableIntState2, mutableState8, mutableState7);
                            }
                        };
                        composer5.updateRememberedValue(objRememberedValue);
                    }
                    Function0 function5 = (Function0) objRememberedValue;
                    ComposerKt.sourceInformationMarkerEnd(composer5);
                    if (i7 >= 2) {
                        z6 = true;
                    } else {
                        z6 = true;
                    }
                    ButtonKt.TextButton(function5, null, z6, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-818269011, true, new Function3() { // from class: com.example.xie.workbench.table.TableOpenSheetKt$$ExternalSyntheticLambda31
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return TableOpenSheetKt.TableOpenSheet$lambda$124$lambda$121$lambda$120$lambda$119(str12, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, composer5, 54), composer5, 805306368, 506);
                    ComposerKt.sourceInformationMarkerEnd(composer5);
                    ComposerKt.sourceInformationMarkerEnd(composer5);
                    composer5.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer5);
                    ComposerKt.sourceInformationMarkerEnd(composer5);
                    ComposerKt.sourceInformationMarkerEnd(composer5);
                    it3 = it4;
                    z4 = z5;
                    i7 = i8;
                    str6 = str16;
                    str7 = str15;
                    str3 = str13;
                    str11 = str17;
                    str2 = str14;
                    i6 = 2;
                    i5 = 1;
                    i4 = 0;
                }
                composer5.endReplaceGroup();
            }
            if (TableOpenSheet$lambda$68(mutableState11)) {
                composer5.startReplaceGroup(-1176820299);
                ComposerKt.sourceInformation(composer5, "");
                String strTableOpenSheet$lambda$71 = TableOpenSheet$lambda$71(mutableState12);
                if (strTableOpenSheet$lambda$71 == null) {
                    composer5.startReplaceGroup(-2121690900);
                    composer5.endReplaceGroup();
                } else {
                    composer5.startReplaceGroup(-2121690899);
                    ComposerKt.sourceInformation(composer5, "*225@12060L10,225@11992L89");
                    LocalizedUiKt.m8673UiTextIbK3jfQ(strTableOpenSheet$lambda$71, TestTagKt.testTag(Modifier.INSTANCE, "table_import_status"), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer5, MaterialTheme.$stable).getBodySmall(), false, composer5, 48, 0, 196604);
                    Unit unit3 = Unit.INSTANCE;
                    composer5.endReplaceGroup();
                    Unit unit4 = Unit.INSTANCE;
                }
            } else {
                composer5.startReplaceGroup(-2133585010);
            }
            composer5.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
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

    /* JADX INFO: renamed from: TableOpenSheet$lambda$124$lambda$121$lambda$120$lambda$116$lambda$115 */
    static final Unit m309x67344d31(int i, MutableIntState mutableIntState, MutableState mutableState, MutableState mutableState2) {
        TableOpenSheet$chooseAction(mutableIntState, mutableState, mutableState2, i);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: TableOpenSheet$lambda$124$lambda$121$lambda$120$lambda$118$lambda$117 */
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
        Composer composerStartRestartGroup = composer.startRestartGroup(-491470364);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(PdfSelectionPreview)N(bitmap,selection,enabled,modifier,onChange)231@12243L75,232@12341L22,233@12443L23,233@12477L36,234@12552L693,243@13247L655,233@12368L1534:TableOpenSheet.kt#yxfje4");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(bitmap) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(rectF) ? 32 : 16;
        }
        if ((i & KyberEngine.KyberPolyBytes) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changed(modifier) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function1) ? 16384 : 8192;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 9363) != 9362, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-491470364, i2, -1, "com.example.xie.workbench.table.PdfSelectionPreview (TableOpenSheet.kt:230)");
            }
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 143387631, "CC(remember):TableOpenSheet.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Paint(1);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final Paint paint = (Paint) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final String strUiText = LocalizedUiKt.uiText("PDF预览，拖动框选文字", composerStartRestartGroup, 6);
            Modifier modifierNoteDemoTarget = NoteDemoControlsKt.noteDemoTarget(TestTagKt.testTag(SizeKt.m1479height3ABfNKs(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, null), C1364Dp.m8149constructorimpl(220.0f)), "table_pdf_preview"), "PDF预览", composerStartRestartGroup, 48);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 143395080, "CC(remember):TableOpenSheet.kt#9igjgp");
            boolean zChanged = composerStartRestartGroup.changed(strUiText);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.example.xie.workbench.table.TableOpenSheetKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return TableOpenSheetKt.PdfSelectionPreview$lambda$128$lambda$127(strUiText, (SemanticsPropertyReceiver) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Modifier modifierSemantics$default = SemanticsModifierKt.semantics$default(modifierNoteDemoTarget, false, (Function1) objRememberedValue2, 1, null);
            Boolean boolValueOf = Boolean.valueOf(z);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 143398137, "CC(remember):TableOpenSheet.kt#9igjgp");
            boolean zChangedInstance = ((i2 & 896) == 256) | composerStartRestartGroup.changedInstance(bitmap) | ((i2 & 57344) == 16384);
            TableOpenSheetKt$PdfSelectionPreview$2$1 tableOpenSheetKt$PdfSelectionPreview$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || tableOpenSheetKt$PdfSelectionPreview$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                tableOpenSheetKt$PdfSelectionPreview$2$1RememberedValue = new TableOpenSheetKt$PdfSelectionPreview$2$1(z, bitmap, function1);
                composerStartRestartGroup.updateRememberedValue(tableOpenSheetKt$PdfSelectionPreview$2$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Modifier modifierPointerInput = SuspendingPointerInputFilterKt.pointerInput(modifierSemantics$default, bitmap, boolValueOf, (PointerInputEventHandler) tableOpenSheetKt$PdfSelectionPreview$2$1RememberedValue);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 143420339, "CC(remember):TableOpenSheet.kt#9igjgp");
            boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(bitmap) | composerStartRestartGroup.changedInstance(paint) | composerStartRestartGroup.changedInstance(rectF);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance2 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function1() { // from class: com.example.xie.workbench.table.TableOpenSheetKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return TableOpenSheetKt.PdfSelectionPreview$lambda$132$lambda$131(bitmap, paint, rectF, (DrawScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            CanvasKt.Canvas(modifierPointerInput, (Function1) objRememberedValue3, composerStartRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.xie.workbench.table.TableOpenSheetKt$$ExternalSyntheticLambda7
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
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        PreviewPaperLayout previewPaperLayout = PreviewRulersKt.previewPaperLayout(Float.intBitsToFloat((int) (Canvas.mo5940getSizeNHjbRc() >> 32)), Float.intBitsToFloat((int) (Canvas.mo5940getSizeNHjbRc() & BodyPartID.bodyIdMax)), bitmap.getWidth(), bitmap.getHeight(), Canvas.getDensity(), Canvas.getFontScale(), false, (128 & 128) != 0 ? false : false);
        AndroidCanvas_androidKt.getNativeCanvas(Canvas.getDrawContext().getCanvas()).drawBitmap(bitmap, (Rect) null, new RectF(previewPaperLayout.getLeft(), previewPaperLayout.getTop(), previewPaperLayout.getRight(), previewPaperLayout.getBottom()), paint);
        if (rectF != null) {
            long jM5113constructorimpl = Offset.m5113constructorimpl((((long) Float.floatToRawIntBits(previewPaperLayout.getLeft() + (rectF.left * (previewPaperLayout.getRight() - previewPaperLayout.getLeft())))) << 32) | (((long) Float.floatToRawIntBits(previewPaperLayout.getTop() + (rectF.top * (previewPaperLayout.getBottom() - previewPaperLayout.getTop())))) & BodyPartID.bodyIdMax));
            long jM5181constructorimpl = Size.m5181constructorimpl((((long) Float.floatToRawIntBits(rectF.width() * (previewPaperLayout.getRight() - previewPaperLayout.getLeft()))) << 32) | (((long) Float.floatToRawIntBits(rectF.height() * (previewPaperLayout.getBottom() - previewPaperLayout.getTop()))) & BodyPartID.bodyIdMax));
            DrawScope.m5934drawRectnJ9OG0$default(Canvas, Color.m5365copywmQWz5c$default(CloudColors.INSTANCE.m8550getBlue0d7_KjU(), 0.12f, 0.0f, 0.0f, 0.0f, 14, null), jM5113constructorimpl, jM5181constructorimpl, 0.0f, null, null, 0, 120, null);
            DrawScope.m5934drawRectnJ9OG0$default(Canvas, CloudColors.INSTANCE.m8552getBlueStrong0d7_KjU(), jM5113constructorimpl, jM5181constructorimpl, 0.0f, new Stroke(Canvas.mo1034toPx0680j_4(C1364Dp.m8149constructorimpl(2.0f)), 0.0f, 0, 0, null, 30, null), null, 0, 104, null);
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
                Job jobTableOpenSheet$lambda$74 = TableOpenSheetKt.TableOpenSheet$lambda$74(mutableState);
                final TablePdfSource tablePdfSourceTableOpenSheet$lambda$10 = TableOpenSheetKt.TableOpenSheet$lambda$10(mutableState2);
                Bitmap bitmapTableOpenSheet$lambda$13 = TableOpenSheetKt.TableOpenSheet$lambda$13(mutableState3);
                if (jobTableOpenSheet$lambda$74 != null) {
                    Job.DefaultImpls.cancel$default(jobTableOpenSheet$lambda$74, (CancellationException) null, 1, (Object) null);
                }
                if (jobTableOpenSheet$lambda$74 != null) {
                    jobTableOpenSheet$lambda$74.invokeOnCompletion(new Function1<Throwable, Unit>() { // from class: com.example.xie.workbench.table.TableOpenSheetKt$TableOpenSheet$2$1$1$1
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                            invoke2(th);
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(Throwable th) {
                            TablePdfSource tablePdfSource = tablePdfSourceTableOpenSheet$lambda$10;
                            if (tablePdfSource != null) {
                                tablePdfSource.close();
                            }
                        }
                    });
                } else if (tablePdfSourceTableOpenSheet$lambda$10 != null) {
                    tablePdfSourceTableOpenSheet$lambda$10.close();
                }
                if (bitmapTableOpenSheet$lambda$13 != null) {
                    bitmapTableOpenSheet$lambda$13.recycle();
                }
                if (Intrinsics.areEqual(workbenchState.getSheet(), str)) {
                    return;
                }
                TableOpenSheetKt.TableOpenSheet$lambda$15(state).invoke(null, null);
            }
        };
    }
}
