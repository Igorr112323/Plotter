package com.example.xie.workbench.table;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.RectF;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import com.example.xie.workbench.WorkbenchState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* compiled from: TableOpenSheet.kt */
@Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.table.TableOpenSheetKt$TableOpenSheet$3$1", m455f = "TableOpenSheet.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
/* loaded from: classes2.dex */
final class TableOpenSheetKt$TableOpenSheet$3$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Bitmap> $bitmap$delegate;
    final /* synthetic */ MutableState<Boolean> $busy$delegate;
    final /* synthetic */ MutableState<String> $checkpoint$delegate;
    final /* synthetic */ Context $context;
    final /* synthetic */ MutableState<Job> $job$delegate;
    final /* synthetic */ MutableIntState $page$delegate;
    final /* synthetic */ MutableState<String> $pendingUri$delegate;
    final /* synthetic */ MutableState<Boolean> $picking$delegate;
    final /* synthetic */ MutableState<String> $range$delegate;
    final /* synthetic */ State<Function2<String, String, Unit>> $rememberRecovery$delegate;
    final /* synthetic */ CoroutineScope $scope;
    final /* synthetic */ MutableState<String> $selectedUri$delegate;
    final /* synthetic */ MutableState<RectF> $selection$delegate;
    final /* synthetic */ String $sheet;
    final /* synthetic */ MutableState<TablePdfSource> $source$delegate;
    final /* synthetic */ WorkbenchState $state;
    final /* synthetic */ MutableState<String> $status$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    TableOpenSheetKt$TableOpenSheet$3$1(MutableState<Boolean> mutableState, MutableState<Job> mutableState2, MutableState<String> mutableState3, CoroutineScope coroutineScope, MutableState<Boolean> mutableState4, MutableState<String> mutableState5, Context context, MutableIntState mutableIntState, MutableState<TablePdfSource> mutableState6, MutableState<Bitmap> mutableState7, MutableState<String> mutableState8, MutableState<String> mutableState9, MutableState<RectF> mutableState10, String str, State<? extends Function2<? super String, ? super String, Unit>> state, MutableState<String> mutableState11, WorkbenchState workbenchState, Continuation<? super TableOpenSheetKt$TableOpenSheet$3$1> continuation) {
        super(2, continuation);
        this.$picking$delegate = mutableState;
        this.$job$delegate = mutableState2;
        this.$pendingUri$delegate = mutableState3;
        this.$scope = coroutineScope;
        this.$busy$delegate = mutableState4;
        this.$status$delegate = mutableState5;
        this.$context = context;
        this.$page$delegate = mutableIntState;
        this.$source$delegate = mutableState6;
        this.$bitmap$delegate = mutableState7;
        this.$selectedUri$delegate = mutableState8;
        this.$range$delegate = mutableState9;
        this.$selection$delegate = mutableState10;
        this.$sheet = str;
        this.$rememberRecovery$delegate = state;
        this.$checkpoint$delegate = mutableState11;
        this.$state = workbenchState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TableOpenSheetKt$TableOpenSheet$3$1(this.$picking$delegate, this.$job$delegate, this.$pendingUri$delegate, this.$scope, this.$busy$delegate, this.$status$delegate, this.$context, this.$page$delegate, this.$source$delegate, this.$bitmap$delegate, this.$selectedUri$delegate, this.$range$delegate, this.$selection$delegate, this.$sheet, this.$rememberRecovery$delegate, this.$checkpoint$delegate, this.$state, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TableOpenSheetKt$TableOpenSheet$3$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean TableOpenSheet$lambda$22;
        Job TableOpenSheet$lambda$74;
        String TableOpenSheet$lambda$34;
        String TableOpenSheet$lambda$30;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            TableOpenSheet$lambda$22 = TableOpenSheetKt.TableOpenSheet$lambda$22(this.$picking$delegate);
            if (!TableOpenSheet$lambda$22) {
                TableOpenSheet$lambda$74 = TableOpenSheetKt.TableOpenSheet$lambda$74(this.$job$delegate);
                if (TableOpenSheet$lambda$74 == null) {
                    TableOpenSheet$lambda$34 = TableOpenSheetKt.TableOpenSheet$lambda$34(this.$pendingUri$delegate);
                    if (TableOpenSheet$lambda$34 != null) {
                        TableOpenSheetKt.TableOpenSheet$openPdf(this.$scope, this.$job$delegate, this.$busy$delegate, this.$status$delegate, this.$context, this.$page$delegate, this.$source$delegate, this.$bitmap$delegate, this.$selectedUri$delegate, this.$pendingUri$delegate, this.$range$delegate, this.$selection$delegate, this.$sheet, this.$picking$delegate, this.$rememberRecovery$delegate, this.$checkpoint$delegate, this.$state, TableOpenSheet$lambda$34, true);
                    } else {
                        TableOpenSheet$lambda$30 = TableOpenSheetKt.TableOpenSheet$lambda$30(this.$selectedUri$delegate);
                        if (TableOpenSheet$lambda$30 != null) {
                            TableOpenSheetKt.TableOpenSheet$openPdf(this.$scope, this.$job$delegate, this.$busy$delegate, this.$status$delegate, this.$context, this.$page$delegate, this.$source$delegate, this.$bitmap$delegate, this.$selectedUri$delegate, this.$pendingUri$delegate, this.$range$delegate, this.$selection$delegate, this.$sheet, this.$picking$delegate, this.$rememberRecovery$delegate, this.$checkpoint$delegate, this.$state, TableOpenSheet$lambda$30, false);
                        }
                    }
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
