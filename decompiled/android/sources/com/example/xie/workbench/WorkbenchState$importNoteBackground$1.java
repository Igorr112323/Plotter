package com.example.xie.workbench;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import com.example.xie.workbench.auth.FeedbackClient;
import com.example.xie.workbench.writing.NoteBackgroundLoader;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* compiled from: WorkbenchState.kt */
@Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.WorkbenchState$importNoteBackground$1", m455f = "WorkbenchState.kt", m456i = {}, m457l = {FeedbackClient.MAX_CONTACT}, m458m = "invokeSuspend", m459n = {}, m460s = {})
/* loaded from: classes2.dex */
final class WorkbenchState$importNoteBackground$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ Uri $uri;
    Object L$0;
    int label;
    final /* synthetic */ WorkbenchState this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WorkbenchState$importNoteBackground$1(WorkbenchState workbenchState, Context context, Uri uri, Continuation<? super WorkbenchState$importNoteBackground$1> continuation) {
        super(2, continuation);
        this.this$0 = workbenchState;
        this.$context = context;
        this.$uri = uri;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WorkbenchState$importNoteBackground$1(this.this$0, this.$context, this.$uri, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((WorkbenchState$importNoteBackground$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* compiled from: WorkbenchState.kt */
    @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "Landroid/graphics/Bitmap;", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.WorkbenchState$importNoteBackground$1$1", m455f = "WorkbenchState.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
    /* renamed from: com.example.xie.workbench.WorkbenchState$importNoteBackground$1$1 */
    static final class C12261 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Bitmap>, Object> {
        final /* synthetic */ Context $context;
        final /* synthetic */ Uri $uri;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C12261(Context context, Uri uri, Continuation<? super C12261> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$uri = uri;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C12261(this.$context, this.$uri, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Bitmap> continuation) {
            return ((C12261) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            NoteBackgroundLoader noteBackgroundLoader = NoteBackgroundLoader.INSTANCE;
            Context applicationContext = this.$context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            return noteBackgroundLoader.load(applicationContext, this.$uri);
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        WorkbenchState workbenchState;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    WorkbenchState workbenchState2 = this.this$0;
                    this.L$0 = workbenchState2;
                    this.label = 1;
                    Object withContext = BuildersKt.withContext(Dispatchers.getIO(), new C12261(this.$context, this.$uri, null), this);
                    if (withContext == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    workbenchState = workbenchState2;
                    obj = withContext;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    workbenchState = (WorkbenchState) this.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                workbenchState.setNoteBackground((Bitmap) obj);
                this.this$0.setNoteBackgroundDarkness(0.0f);
            } catch (Exception e) {
                if (e instanceof CancellationException) {
                    throw e;
                }
                WorkbenchState workbenchState3 = this.this$0;
                String message = e.getMessage();
                if (message == null) {
                    message = "背景导入失败";
                }
                workbenchState3.setSnackbar(message);
            }
            return Unit.INSTANCE;
        } finally {
            this.this$0.setNoteBackgroundBusy(false);
        }
    }
}
