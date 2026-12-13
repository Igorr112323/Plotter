package com.example.xie.workbench.fonts;

import com.example.xie.workbench.auth.FontCloudClient;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.json.JSONObject;
import org.opencv.videoio.Videoio;

/* compiled from: FontWorkspace.kt */
@Metadata(m443d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m444d2 = {"<anonymous>", ""}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.fonts.FontWorkspace$loadCatalog$1", m455f = "FontWorkspace.kt", m456i = {0}, m457l = {Videoio.CAP_PROP_XI_CC_MATRIX_30}, m458m = "invokeSuspend", m459n = {"api"}, m460s = {"L$0"})
/* loaded from: classes2.dex */
final class FontWorkspace$loadCatalog$1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ FontWorkspace this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FontWorkspace$loadCatalog$1(FontWorkspace fontWorkspace, Continuation<? super FontWorkspace$loadCatalog$1> continuation) {
        super(1, continuation);
        this.this$0 = fontWorkspace;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new FontWorkspace$loadCatalog$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((FontWorkspace$loadCatalog$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* compiled from: FontWorkspace.kt */
    @Metadata(m443d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, m444d2 = {"<anonymous>", "", "Lorg/json/JSONObject;", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.fonts.FontWorkspace$loadCatalog$1$1", m455f = "FontWorkspace.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
    /* renamed from: com.example.xie.workbench.fonts.FontWorkspace$loadCatalog$1$1 */
    static final class C13181 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends JSONObject>>, Object> {
        final /* synthetic */ FontCloudClient $api;
        int label;
        final /* synthetic */ FontWorkspace this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C13181(FontCloudClient fontCloudClient, FontWorkspace fontWorkspace, Continuation<? super C13181> continuation) {
            super(2, continuation);
            this.$api = fontCloudClient;
            this.this$0 = fontWorkspace;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C13181(this.$api, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends JSONObject>> continuation) {
            return ((C13181) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return this.$api.search(this.this$0.getDownloadQuery(), this.this$0.getDownloadSort());
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Function0 function0;
        FontWorkspace fontWorkspace;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            function0 = this.this$0.cloud;
            FontCloudClient fontCloudClient = (FontCloudClient) function0.invoke();
            FontWorkspace fontWorkspace2 = this.this$0;
            this.L$0 = SpillingKt.nullOutSpilledVariable(fontCloudClient);
            this.L$1 = fontWorkspace2;
            this.label = 1;
            obj = BuildersKt.withContext(Dispatchers.getIO(), new C13181(fontCloudClient, this.this$0, null), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            fontWorkspace = fontWorkspace2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fontWorkspace = (FontWorkspace) this.L$1;
            ResultKt.throwOnFailure(obj);
        }
        fontWorkspace.setCatalog((List) obj);
        this.this$0.setStatus(null);
        this.this$0.setSelectedDownload(null);
        this.this$0.setDownloadedPreview(null);
        return Unit.INSTANCE;
    }
}
