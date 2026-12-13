package com.example.xie.workbench.fondant;

import android.graphics.Typeface;
import androidx.compose.runtime.ProduceStateScope;
import com.example.xie.workbench.WorkbenchState;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: FondantFontPicker.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H\n"}, m444d2 = {"<anonymous>", "", "Landroidx/compose/runtime/ProduceStateScope;", "Landroid/graphics/Typeface;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.fondant.FondantFontPickerKt$FondantFontPicker$1$1$4$1$2$1$2$typeface$2$1", m455f = "FondantFontPicker.kt", m456i = {0}, m457l = {48}, m458m = "invokeSuspend", m459n = {"$this$produceState"}, m460s = {"L$0"})
final class FondantFontPickerKt$FondantFontPicker$1$1$4$1$2$1$2$typeface$2$1 extends SuspendLambda implements Function2<ProduceStateScope<Typeface>, Continuation<? super Unit>, Object> {
    final /* synthetic */ FondantFiles.FontEntry $entry;
    final /* synthetic */ WorkbenchState $state;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FondantFontPickerKt$FondantFontPicker$1$1$4$1$2$1$2$typeface$2$1(WorkbenchState workbenchState, FondantFiles.FontEntry fontEntry, Continuation<? super FondantFontPickerKt$FondantFontPicker$1$1$4$1$2$1$2$typeface$2$1> continuation) {
        super(2, continuation);
        this.$state = workbenchState;
        this.$entry = fontEntry;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        FondantFontPickerKt$FondantFontPicker$1$1$4$1$2$1$2$typeface$2$1 fondantFontPickerKt$FondantFontPicker$1$1$4$1$2$1$2$typeface$2$1 = new FondantFontPickerKt$FondantFontPicker$1$1$4$1$2$1$2$typeface$2$1(this.$state, this.$entry, continuation);
        fondantFontPickerKt$FondantFontPicker$1$1$4$1$2$1$2$typeface$2$1.L$0 = obj;
        return fondantFontPickerKt$FondantFontPicker$1$1$4$1$2$1$2$typeface$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ProduceStateScope<Typeface> produceStateScope, Continuation<? super Unit> continuation) {
        return ((FondantFontPickerKt$FondantFontPicker$1$1$4$1$2$1$2$typeface$2$1) create(produceStateScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: renamed from: com.example.xie.workbench.fondant.FondantFontPickerKt$FondantFontPicker$1$1$4$1$2$1$2$typeface$2$1$1 */
    /* JADX INFO: compiled from: FondantFontPicker.kt */
    @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "Landroid/graphics/Typeface;", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.fondant.FondantFontPickerKt$FondantFontPicker$1$1$4$1$2$1$2$typeface$2$1$1", m455f = "FondantFontPicker.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
    static final class C19561 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Typeface>, Object> {
        final /* synthetic */ FondantFiles.FontEntry $entry;
        final /* synthetic */ WorkbenchState $state;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C19561(WorkbenchState workbenchState, FondantFiles.FontEntry fontEntry, Continuation<? super C19561> continuation) {
            super(2, continuation);
            this.$state = workbenchState;
            this.$entry = fontEntry;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C19561 c19561 = new C19561(this.$state, this.$entry, continuation);
            c19561.L$0 = obj;
            return c19561;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Typeface> continuation) {
            return ((C19561) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM8696constructorimpl;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            WorkbenchState workbenchState = this.$state;
            FondantFiles.FontEntry fontEntry = this.$entry;
            try {
                Result.Companion companion = Result.INSTANCE;
                objM8696constructorimpl = Result.m8696constructorimpl(workbenchState.fondantTypeface(fontEntry.getReference()));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM8696constructorimpl = Result.m8696constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m8702isFailureimpl(objM8696constructorimpl)) {
                return null;
            }
            return objM8696constructorimpl;
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProduceStateScope produceStateScope = (ProduceStateScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.L$0 = SpillingKt.nullOutSpilledVariable(produceStateScope);
            this.L$1 = produceStateScope;
            this.label = 1;
            obj = BuildersKt.withContext(Dispatchers.getIO(), new C19561(this.$state, this.$entry, null), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            produceStateScope = (ProduceStateScope) this.L$1;
            ResultKt.throwOnFailure(obj);
        }
        produceStateScope.setValue(obj);
        return Unit.INSTANCE;
    }
}
