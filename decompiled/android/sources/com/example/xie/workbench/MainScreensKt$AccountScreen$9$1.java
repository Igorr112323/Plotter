package com.example.xie.workbench;

import android.content.Context;
import com.example.xie.workbench.auth.AuthenticationState;
import com.example.xie.workbench.auth.FeedbackClient;
import com.example.xie.workbench.auth.HttpsAuthorizationTransport;
import com.example.xie.workbench.auth.ServerProfile;
import java.io.IOException;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.json.JSONObject;

/* JADX INFO: compiled from: MainScreens.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\n"}, m444d2 = {"<anonymous>", "", "description", "", "contact"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.MainScreensKt$AccountScreen$9$1", m455f = "MainScreens.kt", m456i = {0, 0}, m457l = {161}, m458m = "invokeSuspend", m459n = {"description", "contact"}, m460s = {"L$0", "L$1"})
final class MainScreensKt$AccountScreen$9$1 extends SuspendLambda implements Function3<String, String, Continuation<? super Unit>, Object> {
    final /* synthetic */ AuthenticationState $auth;
    final /* synthetic */ Context $context;
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MainScreensKt$AccountScreen$9$1(AuthenticationState authenticationState, Context context, Continuation<? super MainScreensKt$AccountScreen$9$1> continuation) {
        super(3, continuation);
        this.$auth = authenticationState;
        this.$context = context;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(String str, String str2, Continuation<? super Unit> continuation) {
        MainScreensKt$AccountScreen$9$1 mainScreensKt$AccountScreen$9$1 = new MainScreensKt$AccountScreen$9$1(this.$auth, this.$context, continuation);
        mainScreensKt$AccountScreen$9$1.L$0 = str;
        mainScreensKt$AccountScreen$9$1.L$1 = str2;
        return mainScreensKt$AccountScreen$9$1.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: renamed from: com.example.xie.workbench.MainScreensKt$AccountScreen$9$1$1 */
    /* JADX INFO: compiled from: MainScreens.kt */
    @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.MainScreensKt$AccountScreen$9$1$1", m455f = "MainScreens.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
    static final class C19071 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ AuthenticationState $auth;
        final /* synthetic */ String $contact;
        final /* synthetic */ Context $context;
        final /* synthetic */ String $description;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C19071(AuthenticationState authenticationState, Context context, String str, String str2, Continuation<? super C19071> continuation) {
            super(2, continuation);
            this.$auth = authenticationState;
            this.$context = context;
            this.$description = str;
            this.$contact = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C19071(this.$auth, this.$context, this.$description, this.$contact, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C19071) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws IOException {
            ServerProfile serverProfileBundled;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            AuthenticationState authenticationState = this.$auth;
            if (authenticationState == null || (serverProfileBundled = authenticationState.getProfile()) == null) {
                ServerProfile.Companion companion = ServerProfile.INSTANCE;
                Context applicationContext = this.$context.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                serverProfileBundled = companion.bundled(applicationContext);
            }
            FeedbackClient.submit$default(new FeedbackClient(new AnonymousClass1(new HttpsAuthorizationTransport(serverProfileBundled, null, 2, null))), this.$description, this.$contact, null, null, 12, null);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.example.xie.workbench.MainScreensKt$AccountScreen$9$1$1$1, reason: invalid class name */
        /* JADX INFO: compiled from: MainScreens.kt */
        @Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
        static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<Map<String, ? extends String>, JSONObject> {
            AnonymousClass1(Object obj) {
                super(1, obj, HttpsAuthorizationTransport.class, "submitFeedback", "submitFeedback(Ljava/util/Map;)Lorg/json/JSONObject;", 0);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ JSONObject invoke(Map<String, ? extends String> map) {
                return invoke2((Map<String, String>) map);
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final JSONObject invoke2(Map<String, String> p0) {
                Intrinsics.checkNotNullParameter(p0, "p0");
                return ((HttpsAuthorizationTransport) this.receiver).submitFeedback(p0);
            }
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str = (String) this.L$0;
        String str2 = (String) this.L$1;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.L$0 = SpillingKt.nullOutSpilledVariable(str);
            this.L$1 = SpillingKt.nullOutSpilledVariable(str2);
            this.label = 1;
            if (BuildersKt.withContext(Dispatchers.getIO(), new C19071(this.$auth, this.$context, str, str2, null), this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
