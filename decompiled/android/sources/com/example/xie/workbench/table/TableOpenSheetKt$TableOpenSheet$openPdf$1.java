package com.example.xie.workbench.table;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.RectF;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import com.example.xie.workbench.WorkbenchState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.opencv.videoio.Videoio;

/* compiled from: TableOpenSheet.kt */
@Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.table.TableOpenSheetKt$TableOpenSheet$openPdf$1", m455f = "TableOpenSheet.kt", m456i = {0, 0}, m457l = {Videoio.CAP_PROP_OPENNI2_SYNC}, m458m = "invokeSuspend", m459n = {"opened", "preview"}, m460s = {"L$0", "L$1"})
/* loaded from: classes2.dex */
final class TableOpenSheetKt$TableOpenSheet$openPdf$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Bitmap> $bitmap$delegate;
    final /* synthetic */ MutableState<Boolean> $busy$delegate;
    final /* synthetic */ MutableState<String> $checkpoint$delegate;
    final /* synthetic */ Context $context;
    final /* synthetic */ boolean $fresh;
    final /* synthetic */ MutableIntState $page$delegate;
    final /* synthetic */ MutableState<String> $pendingUri$delegate;
    final /* synthetic */ MutableState<Boolean> $picking$delegate;
    final /* synthetic */ MutableState<String> $range$delegate;
    final /* synthetic */ State<Function2<String, String, Unit>> $rememberRecovery$delegate;
    final /* synthetic */ MutableState<String> $selectedUri$delegate;
    final /* synthetic */ MutableState<RectF> $selection$delegate;
    final /* synthetic */ String $sheet;
    final /* synthetic */ MutableState<TablePdfSource> $source$delegate;
    final /* synthetic */ WorkbenchState $state;
    final /* synthetic */ MutableState<String> $status$delegate;
    final /* synthetic */ String $value;
    Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    TableOpenSheetKt$TableOpenSheet$openPdf$1(String str, boolean z, Context context, MutableIntState mutableIntState, MutableState<TablePdfSource> mutableState, MutableState<Bitmap> mutableState2, MutableState<String> mutableState3, MutableState<String> mutableState4, MutableState<String> mutableState5, MutableState<RectF> mutableState6, String str2, MutableState<Boolean> mutableState7, State<? extends Function2<? super String, ? super String, Unit>> state, MutableState<String> mutableState8, WorkbenchState workbenchState, MutableState<String> mutableState9, MutableState<Boolean> mutableState10, Continuation<? super TableOpenSheetKt$TableOpenSheet$openPdf$1> continuation) {
        super(2, continuation);
        this.$value = str;
        this.$fresh = z;
        this.$context = context;
        this.$page$delegate = mutableIntState;
        this.$source$delegate = mutableState;
        this.$bitmap$delegate = mutableState2;
        this.$selectedUri$delegate = mutableState3;
        this.$pendingUri$delegate = mutableState4;
        this.$range$delegate = mutableState5;
        this.$selection$delegate = mutableState6;
        this.$sheet = str2;
        this.$picking$delegate = mutableState7;
        this.$rememberRecovery$delegate = state;
        this.$checkpoint$delegate = mutableState8;
        this.$state = workbenchState;
        this.$status$delegate = mutableState9;
        this.$busy$delegate = mutableState10;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TableOpenSheetKt$TableOpenSheet$openPdf$1(this.$value, this.$fresh, this.$context, this.$page$delegate, this.$source$delegate, this.$bitmap$delegate, this.$selectedUri$delegate, this.$pendingUri$delegate, this.$range$delegate, this.$selection$delegate, this.$sheet, this.$picking$delegate, this.$rememberRecovery$delegate, this.$checkpoint$delegate, this.$state, this.$status$delegate, this.$busy$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TableOpenSheetKt$TableOpenSheet$openPdf$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x00cd, code lost:
    
        if (r14 != null) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0118, code lost:
    
        com.example.xie.workbench.table.TableOpenSheetKt.TableOpenSheet$lambda$69(r13.$busy$delegate, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x011f, code lost:
    
        return kotlin.Unit.INSTANCE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0115, code lost:
    
        r14.recycle();
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0113, code lost:
    
        if (r14 != null) goto L50;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00e2 A[Catch: all -> 0x001b, TryCatch #4 {all -> 0x001b, blocks: (B:7:0x0017, B:8:0x0064, B:10:0x0072, B:11:0x0075, B:13:0x00a5, B:14:0x00b1, B:30:0x00d9, B:32:0x00e2, B:33:0x00e7, B:36:0x0103, B:53:0x0124), top: B:2:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x010c  */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v2 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            Method dump skipped, instructions count: 317
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.table.TableOpenSheetKt$TableOpenSheet$openPdf$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
