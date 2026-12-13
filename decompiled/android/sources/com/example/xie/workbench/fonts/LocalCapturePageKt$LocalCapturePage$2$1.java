package com.example.xie.workbench.fonts;

import android.webkit.ValueCallback;
import android.webkit.WebView;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import org.json.JSONObject;
import org.json.JSONTokener;

/* compiled from: LocalCapturePage.kt */
@Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.fonts.LocalCapturePageKt$LocalCapturePage$2$1", m455f = "LocalCapturePage.kt", m456i = {0}, m457l = {41}, m458m = "invokeSuspend", m459n = {"$this$LaunchedEffect"}, m460s = {"L$0"})
/* loaded from: classes2.dex */
final class LocalCapturePageKt$LocalCapturePage$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<WebView> $browser$delegate;
    final /* synthetic */ String $connecting;
    final /* synthetic */ MutableState<String> $error$delegate;
    final /* synthetic */ MutableIntState $progress$delegate;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LocalCapturePageKt$LocalCapturePage$2$1(MutableState<WebView> mutableState, String str, MutableIntState mutableIntState, MutableState<String> mutableState2, Continuation<? super LocalCapturePageKt$LocalCapturePage$2$1> continuation) {
        super(2, continuation);
        this.$browser$delegate = mutableState;
        this.$connecting = str;
        this.$progress$delegate = mutableIntState;
        this.$error$delegate = mutableState2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        LocalCapturePageKt$LocalCapturePage$2$1 localCapturePageKt$LocalCapturePage$2$1 = new LocalCapturePageKt$LocalCapturePage$2$1(this.$browser$delegate, this.$connecting, this.$progress$delegate, this.$error$delegate, continuation);
        localCapturePageKt$LocalCapturePage$2$1.L$0 = obj;
        return localCapturePageKt$LocalCapturePage$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((LocalCapturePageKt$LocalCapturePage$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        WebView LocalCapturePage$lambda$13;
        final CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.L$0 = coroutineScope;
            this.label = 1;
            if (DelayKt.delay(25000L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        LocalCapturePage$lambda$13 = LocalCapturePageKt.LocalCapturePage$lambda$13(this.$browser$delegate);
        if (LocalCapturePage$lambda$13 != null) {
            final String str = this.$connecting;
            final MutableIntState mutableIntState = this.$progress$delegate;
            final MutableState<String> mutableState = this.$error$delegate;
            LocalCapturePage$lambda$13.evaluateJavascript("JSON.stringify({ready:document.readyState,notice:document.getElementById('notice')?.textContent?.trim()})", new ValueCallback() { // from class: com.example.xie.workbench.fonts.LocalCapturePageKt$LocalCapturePage$2$1$$ExternalSyntheticLambda0
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(Object obj2) {
                    LocalCapturePageKt$LocalCapturePage$2$1.invokeSuspend$lambda$1(CoroutineScope.this, str, mutableIntState, mutableState, (String) obj2);
                }
            });
        }
        return Unit.INSTANCE;
    }

    static final void invokeSuspend$lambda$1(CoroutineScope coroutineScope, String str, MutableIntState mutableIntState, MutableState mutableState, String str2) {
        Object m8696constructorimpl;
        int LocalCapturePage$lambda$7;
        try {
            Result.Companion companion = Result.INSTANCE;
            m8696constructorimpl = Result.m8696constructorimpl(new JSONObject(new JSONTokener(str2).nextValue().toString()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            m8696constructorimpl = Result.m8696constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m8702isFailureimpl(m8696constructorimpl)) {
            m8696constructorimpl = null;
        }
        JSONObject jSONObject = (JSONObject) m8696constructorimpl;
        LocalCapturePage$lambda$7 = LocalCapturePageKt.LocalCapturePage$lambda$7(mutableIntState);
        if (LocalCapturePage$lambda$7 >= 100) {
            if (!CollectionsKt.contains(SetsKt.setOf((Object[]) new String[]{"连接中…", str}), jSONObject != null ? jSONObject.optString("notice") : null)) {
                return;
            }
        }
        mutableState.setValue("录入页加载超时，请重试");
    }
}
