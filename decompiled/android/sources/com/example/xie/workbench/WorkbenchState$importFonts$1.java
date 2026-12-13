package com.example.xie.workbench;

import android.content.Context;
import android.net.Uri;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* compiled from: WorkbenchState.kt */
@Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.WorkbenchState$importFonts$1", m455f = "WorkbenchState.kt", m456i = {}, m457l = {1390}, m458m = "invokeSuspend", m459n = {}, m460s = {})
/* loaded from: classes2.dex */
final class WorkbenchState$importFonts$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ List<Uri> $uris;
    int label;
    final /* synthetic */ WorkbenchState this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    WorkbenchState$importFonts$1(WorkbenchState workbenchState, List<? extends Uri> list, Context context, Continuation<? super WorkbenchState$importFonts$1> continuation) {
        super(2, continuation);
        this.this$0 = workbenchState;
        this.$uris = list;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WorkbenchState$importFonts$1(this.this$0, this.$uris, this.$context, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((WorkbenchState$importFonts$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = BuildersKt.withContext(Dispatchers.getIO(), new WorkbenchState$importFonts$1$results$1(this.$uris, this.$context, null), this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            List list = (List) obj;
            this.this$0.refreshInstalledFonts();
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Object value = ((Result) it.next()).getValue();
                if (Result.m8702isFailureimpl(value)) {
                    value = null;
                }
                List list2 = (List) value;
                if (list2 != null) {
                    arrayList.add(list2);
                }
            }
            int size = CollectionsKt.flatten(arrayList).size();
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                Throwable m8699exceptionOrNullimpl = Result.m8699exceptionOrNullimpl(((Result) it2.next()).getValue());
                String message = m8699exceptionOrNullimpl != null ? m8699exceptionOrNullimpl.getMessage() : null;
                if (message != null) {
                    arrayList2.add(message);
                }
            }
            List distinct = CollectionsKt.distinct(arrayList2);
            this.this$0.setSnackbar((distinct.isEmpty() ? new StringBuilder().append("已导入 ").append(size).append(" 款字体") : new StringBuilder().append("已导入 ").append(size).append(" 款；").append(CollectionsKt.joinToString$default(distinct, "；", null, null, 0, null, null, 62, null))).toString());
            this.this$0.setFontImportBusy(false);
            return Unit.INSTANCE;
        } catch (Throwable th) {
            this.this$0.setFontImportBusy(false);
            throw th;
        }
    }
}
