package com.example.xie.workbench;

import android.content.Context;
import android.net.Uri;
import com.example.xie.workbench.fondant.FondantFiles;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: WorkbenchState.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "Lcom/example/xie/workbench/fondant/FondantFiles$Imported;", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.WorkbenchState$importFondant$1$imported$1", m455f = "WorkbenchState.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
final class WorkbenchState$importFondant$1$imported$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super FondantFiles.Imported>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ FondantFiles $files;
    final /* synthetic */ boolean $font;
    final /* synthetic */ Uri $uri;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WorkbenchState$importFondant$1$imported$1(FondantFiles fondantFiles, Context context, Uri uri, boolean z, Continuation<? super WorkbenchState$importFondant$1$imported$1> continuation) {
        super(2, continuation);
        this.$files = fondantFiles;
        this.$context = context;
        this.$uri = uri;
        this.$font = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WorkbenchState$importFondant$1$imported$1(this.$files, this.$context, this.$uri, this.$font, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super FondantFiles.Imported> continuation) {
        return ((WorkbenchState$importFondant$1$imported$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return this.$files.m8628import(this.$context, this.$uri, this.$font);
    }
}
