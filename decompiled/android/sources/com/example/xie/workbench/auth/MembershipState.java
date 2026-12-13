package com.example.xie.workbench.auth;

import androidx.autofill.HintConstants;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.core.app.NotificationCompat;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import org.bouncycastle.i18n.TextBundle;
import org.opencv.imgproc.Imgproc;

/* JADX INFO: compiled from: MembershipState.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b \b\u0001\u0018\u00002\u00020\u0001:\u0002\u0095\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u001e\b\u0002\u0010\u0007\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0012\u0004\u0018\u00010\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ\u000e\u0010i\u001a\u00020\u000f2\u0006\u0010j\u001a\u00020\u000fJ\u001a\u0010k\u001a\u00020\u000f2\u0006\u0010l\u001a\u00020\u000f2\n\b\u0002\u0010m\u001a\u0004\u0018\u00010aJ\u0016\u0010n\u001a\u00020\u000f2\u0006\u0010m\u001a\u00020a2\u0006\u0010o\u001a\u00020\u000fJ\u001a\u0010p\u001a\u0004\u0018\u00010\u000f2\u0006\u0010q\u001a\u00020\u000f2\b\b\u0002\u0010r\u001a\u00020\u000fJ\u000e\u0010{\u001a\u00020\n2\u0006\u0010|\u001a\u00020\u000fJ\u0010\u0010}\u001a\u00020\n2\b\u0010~\u001a\u0004\u0018\u00010\u000fJ\u001c\u0010\u007f\u001a\u00020\n2\t\b\u0002\u0010\u0080\u0001\u001a\u00020\u000f2\t\b\u0002\u0010\u0081\u0001\u001a\u00020\u000fJ\u0010\u0010\u0082\u0001\u001a\u00020\n2\u0007\u0010\u0083\u0001\u001a\u00020\u000fJ\u000e\u00108\u001a\u00020\n2\u0006\u0010|\u001a\u00020\u000fJ\u000f\u0010\u0084\u0001\u001a\u00020\n2\u0006\u0010|\u001a\u00020*J\t\u0010\u0085\u0001\u001a\u00020\nH\u0002J\t\u0010\u0086\u0001\u001a\u00020\nH\u0002J\u0007\u0010\u0087\u0001\u001a\u00020\nJ\u0007\u0010\u0088\u0001\u001a\u00020\nJ\u0019\u0010\u0089\u0001\u001a\u00020\u001f2\u0007\u0010\u008a\u0001\u001a\u00020\u0006H\u0082@¢\u0006\u0003\u0010\u008b\u0001J?\u0010\u008c\u0001\u001a\u00020\n2\u0007\u0010\u008d\u0001\u001a\u00020\u000f2\u0006\u00102\u001a\u00020\u000f2\u001d\u0010\u008e\u0001\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0012\u0004\u0018\u00010\u00010\bH\u0002¢\u0006\u0003\u0010\u008f\u0001J\u001a\u0010\u0090\u0001\u001a\u00020\n2\u0007\u0010\u008a\u0001\u001a\u00020\u00062\u0006\u0010\\\u001a\u00020vH\u0002J\u0019\u0010\u0091\u0001\u001a\u00020\n2\u0007\u0010\u0092\u0001\u001a\u00020DH\u0082@¢\u0006\u0003\u0010\u0093\u0001J\u0007\u0010\u0094\u0001\u001a\u00020\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\u0007\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0012\u0004\u0018\u00010\u00010\bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\rR/\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R+\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000f8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001a\u0010\u0016\u001a\u0004\b\u0018\u0010\u0012\"\u0004\b\u0019\u0010\u0014R+\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000f8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001e\u0010\u0016\u001a\u0004\b\u001c\u0010\u0012\"\u0004\b\u001d\u0010\u0014R/\u0010 \u001a\u0004\u0018\u00010\u001f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u001f8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b%\u0010\u0016\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R/\u0010&\u001a\u0004\u0018\u00010\u001f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u001f8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b)\u0010\u0016\u001a\u0004\b'\u0010\"\"\u0004\b(\u0010$R+\u0010+\u001a\u00020*2\u0006\u0010\u000e\u001a\u00020*8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b0\u0010\u0016\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u000e\u00101\u001a\u00020*X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u000203X\u0082\u0004¢\u0006\u0002\n\u0000R+\u00104\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000f8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b7\u0010\u0016\u001a\u0004\b5\u0010\u0012\"\u0004\b6\u0010\u0014R+\u00108\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000f8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b;\u0010\u0016\u001a\u0004\b9\u0010\u0012\"\u0004\b:\u0010\u0014R+\u0010<\u001a\u00020*2\u0006\u0010\u000e\u001a\u00020*8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b?\u0010\u0016\u001a\u0004\b=\u0010-\"\u0004\b>\u0010/R+\u0010@\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000f8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bC\u0010\u0016\u001a\u0004\bA\u0010\u0012\"\u0004\bB\u0010\u0014R/\u0010E\u001a\u0004\u0018\u00010D2\b\u0010\u000e\u001a\u0004\u0018\u00010D8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bJ\u0010\u0016\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR+\u0010K\u001a\u00020*2\u0006\u0010\u000e\u001a\u00020*8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bN\u0010\u0016\u001a\u0004\bL\u0010-\"\u0004\bM\u0010/R/\u0010P\u001a\u0004\u0018\u00010O2\b\u0010\u000e\u001a\u0004\u0018\u00010O8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bU\u0010\u0016\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TR\u0010\u0010V\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010W\u001a\u0004\u0018\u00010XX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010Y\u001a\u0004\u0018\u00010XX\u0082\u000e¢\u0006\u0002\n\u0000R\u0013\u0010Z\u001a\u0004\u0018\u00010\u001f8F¢\u0006\u0006\u001a\u0004\b[\u0010\"R\u0011\u0010\\\u001a\u0002038F¢\u0006\u0006\u001a\u0004\b]\u0010^R\u0019\u0010_\u001a\n\u0012\u0004\u0012\u00020a\u0018\u00010`8F¢\u0006\u0006\u001a\u0004\bb\u0010cR\u0013\u0010d\u001a\u0004\u0018\u00010a8F¢\u0006\u0006\u001a\u0004\be\u0010fR\u0011\u0010g\u001a\u00020*8F¢\u0006\u0006\u001a\u0004\bh\u0010-R\u0011\u0010s\u001a\u00020*8F¢\u0006\u0006\u001a\u0004\bt\u0010-R\u0013\u0010u\u001a\u0004\u0018\u00010v8F¢\u0006\u0006\u001a\u0004\bw\u0010xR\u0011\u0010y\u001a\u00020*8F¢\u0006\u0006\u001a\u0004\bz\u0010-¨\u0006\u0096\u0001"}, m444d2 = {"Lcom/example/xie/workbench/auth/MembershipState;", "", "scope", "Lkotlinx/coroutines/CoroutineScope;", "factory", "Lkotlin/Function0;", "Lcom/example/xie/workbench/auth/MembershipClient;", "paid", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "<init>", "(Lkotlinx/coroutines/CoroutineScope;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "Lkotlin/jvm/functions/Function1;", "<set-?>", "", HintConstants.AUTOFILL_HINT_USERNAME, "getUsername", "()Ljava/lang/String;", "setUsername", "(Ljava/lang/String;)V", "username$delegate", "Landroidx/compose/runtime/MutableState;", HintConstants.AUTOFILL_HINT_PHONE, "getPhone", "setPhone", "phone$delegate", "email", "getEmail", "setEmail", "email$delegate", "Lcom/example/xie/workbench/auth/MemberOffers;", "offers", "getOffers", "()Lcom/example/xie/workbench/auth/MemberOffers;", "setOffers", "(Lcom/example/xie/workbench/auth/MemberOffers;)V", "offers$delegate", "presentation", "getPresentation", "setPresentation", "presentation$delegate", "", "automatic", "getAutomatic", "()Z", "setAutomatic", "(Z)V", "automatic$delegate", "modeChosen", "fallback", "Lcom/example/xie/workbench/auth/MembershipCheckoutContent;", "selected", "getSelected", "setSelected", "selected$delegate", "provider", "getProvider", "setProvider", "provider$delegate", "busy", "getBusy", "setBusy", "busy$delegate", "message", "getMessage", "setMessage", "message$delegate", "Lcom/example/xie/workbench/auth/MemberPaymentStatus;", "result", "getResult", "()Lcom/example/xie/workbench/auth/MemberPaymentStatus;", "setResult", "(Lcom/example/xie/workbench/auth/MemberPaymentStatus;)V", "result$delegate", "refreshRequired", "getRefreshRequired", "setRefreshRequired", "refreshRequired$delegate", "Lcom/example/xie/workbench/auth/MembershipState$Pending;", "pending", "getPending", "()Lcom/example/xie/workbench/auth/MembershipState$Pending;", "setPending", "(Lcom/example/xie/workbench/auth/MembershipState$Pending;)V", "pending$delegate", "client", "work", "Lkotlinx/coroutines/Job;", "polling", "display", "getDisplay", "checkout", "getCheckout", "()Lcom/example/xie/workbench/auth/MembershipCheckoutContent;", "plans", "", "Lcom/example/xie/workbench/auth/MemberPlan;", "getPlans", "()Ljava/util/List;", "plan", "getPlan", "()Lcom/example/xie/workbench/auth/MemberPlan;", "svip", "getSvip", TextBundle.TEXT_ENTRY, "key", "format", "template", "option", "planText", "suffix", "accountUrl", "page", "registration", "renewal", "getRenewal", "order", "Lcom/example/xie/workbench/auth/MemberOrder;", "getOrder", "()Lcom/example/xie/workbench/auth/MemberOrder;", "canRefresh", "getCanRefresh", "messageForUi", "value", "initialize", "account", "contact", "newPhone", "newEmail", "select", "code", "mode", "selectDefaultMode", "resetSelectionMessage", "quote", "pay", "loadOffers", "api", "(Lcom/example/xie/workbench/auth/MembershipClient;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "runRequest", "loading", "request", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "watchOrder", "finishPayment", NotificationCompat.CATEGORY_STATUS, "(Lcom/example/xie/workbench/auth/MemberPaymentStatus;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "close", "Pending", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final class MembershipState {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: automatic$delegate, reason: from kotlin metadata */
    private final MutableState automatic;

    /* JADX INFO: renamed from: busy$delegate, reason: from kotlin metadata */
    private final MutableState busy;
    private MembershipClient client;

    /* JADX INFO: renamed from: email$delegate, reason: from kotlin metadata */
    private final MutableState email;
    private final Function0<MembershipClient> factory;
    private final MembershipCheckoutContent fallback;

    /* JADX INFO: renamed from: message$delegate, reason: from kotlin metadata */
    private final MutableState message;
    private boolean modeChosen;

    /* JADX INFO: renamed from: offers$delegate, reason: from kotlin metadata */
    private final MutableState offers;
    private final Function1<Continuation<? super Unit>, Object> paid;

    /* JADX INFO: renamed from: pending$delegate, reason: from kotlin metadata */
    private final MutableState pending;

    /* JADX INFO: renamed from: phone$delegate, reason: from kotlin metadata */
    private final MutableState phone;
    private Job polling;

    /* JADX INFO: renamed from: presentation$delegate, reason: from kotlin metadata */
    private final MutableState presentation;

    /* JADX INFO: renamed from: provider$delegate, reason: from kotlin metadata */
    private final MutableState provider;

    /* JADX INFO: renamed from: refreshRequired$delegate, reason: from kotlin metadata */
    private final MutableState refreshRequired;

    /* JADX INFO: renamed from: result$delegate, reason: from kotlin metadata */
    private final MutableState result;
    private final CoroutineScope scope;

    /* JADX INFO: renamed from: selected$delegate, reason: from kotlin metadata */
    private final MutableState selected;

    /* JADX INFO: renamed from: username$delegate, reason: from kotlin metadata */
    private final MutableState username;
    private Job work;

    /* JADX INFO: renamed from: com.example.xie.workbench.auth.MembershipState$finishPayment$1 */
    /* JADX INFO: compiled from: MembershipState.kt */
    @Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.auth.MembershipState", m455f = "MembershipState.kt", m456i = {0}, m457l = {243}, m458m = "finishPayment", m459n = {NotificationCompat.CATEGORY_STATUS}, m460s = {"L$0"})
    static final class C19471 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C19471(Continuation<? super C19471> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MembershipState.this.finishPayment(null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MembershipState(CoroutineScope scope, Function0<MembershipClient> factory, Function1<? super Continuation<? super Unit>, ? extends Object> paid) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(factory, "factory");
        Intrinsics.checkNotNullParameter(paid, "paid");
        this.scope = scope;
        this.factory = factory;
        this.paid = paid;
        this.username = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
        this.phone = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
        this.email = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
        this.offers = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
        this.presentation = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
        this.automatic = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
        this.fallback = new MembershipCheckoutContent(false, false, null, null, 15, null);
        this.selected = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(CollectionsKt.first((List) MembershipClient.INSTANCE.getCODES()), null, 2, null);
        this.provider = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("Alipay", null, 2, null);
        this.busy = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
        this.message = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
        this.result = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
        this.refreshRequired = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
        this.pending = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
    }

    /* JADX INFO: renamed from: com.example.xie.workbench.auth.MembershipState$1 */
    /* JADX INFO: compiled from: MembershipState.kt */
    @Metadata(m443d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m444d2 = {"<anonymous>", ""}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.auth.MembershipState$1", m455f = "MembershipState.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
    static final class C19461 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        int label;

        C19461(Continuation<? super C19461> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C19461(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C19461) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
    }

    public /* synthetic */ MembershipState(CoroutineScope coroutineScope, Function0 function0, C19461 c19461, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(coroutineScope, function0, (i & 4) != 0 ? new C19461(null) : c19461);
    }

    private final void setUsername(String str) {
        this.username.setValue(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String getUsername() {
        return (String) this.username.getValue();
    }

    private final void setPhone(String str) {
        this.phone.setValue(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String getPhone() {
        return (String) this.phone.getValue();
    }

    private final void setEmail(String str) {
        this.email.setValue(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String getEmail() {
        return (String) this.email.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setOffers(MemberOffers memberOffers) {
        this.offers.setValue(memberOffers);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final MemberOffers getOffers() {
        return (MemberOffers) this.offers.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final MemberOffers getPresentation() {
        return (MemberOffers) this.presentation.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setPresentation(MemberOffers memberOffers) {
        this.presentation.setValue(memberOffers);
    }

    private final void setAutomatic(boolean z) {
        this.automatic.setValue(Boolean.valueOf(z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean getAutomatic() {
        return ((Boolean) this.automatic.getValue()).booleanValue();
    }

    private final void setSelected(String str) {
        this.selected.setValue(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String getSelected() {
        return (String) this.selected.getValue();
    }

    private final void setProvider(String str) {
        this.provider.setValue(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String getProvider() {
        return (String) this.provider.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setBusy(boolean z) {
        this.busy.setValue(Boolean.valueOf(z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean getBusy() {
        return ((Boolean) this.busy.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setMessage(String str) {
        this.message.setValue(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String getMessage() {
        return (String) this.message.getValue();
    }

    private final void setResult(MemberPaymentStatus memberPaymentStatus) {
        this.result.setValue(memberPaymentStatus);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final MemberPaymentStatus getResult() {
        return (MemberPaymentStatus) this.result.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean getRefreshRequired() {
        return ((Boolean) this.refreshRequired.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setRefreshRequired(boolean z) {
        this.refreshRequired.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: compiled from: MembershipState.kt */
    @Metadata(m443d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u001d"}, m444d2 = {"Lcom/example/xie/workbench/auth/MembershipState$Pending;", "", "order", "Lcom/example/xie/workbench/auth/MemberOrder;", "offers", "Lcom/example/xie/workbench/auth/MemberOffers;", "plan", "", "provider", "<init>", "(Lcom/example/xie/workbench/auth/MemberOrder;Lcom/example/xie/workbench/auth/MemberOffers;Ljava/lang/String;Ljava/lang/String;)V", "getOrder", "()Lcom/example/xie/workbench/auth/MemberOrder;", "getOffers", "()Lcom/example/xie/workbench/auth/MemberOffers;", "getPlan", "()Ljava/lang/String;", "getProvider", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    private static final /* data */ class Pending {
        private final MemberOffers offers;
        private final MemberOrder order;
        private final String plan;
        private final String provider;

        public static /* synthetic */ Pending copy$default(Pending pending, MemberOrder memberOrder, MemberOffers memberOffers, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                memberOrder = pending.order;
            }
            if ((i & 2) != 0) {
                memberOffers = pending.offers;
            }
            if ((i & 4) != 0) {
                str = pending.plan;
            }
            if ((i & 8) != 0) {
                str2 = pending.provider;
            }
            return pending.copy(memberOrder, memberOffers, str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MemberOrder getOrder() {
            return this.order;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final MemberOffers getOffers() {
            return this.offers;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getPlan() {
            return this.plan;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getProvider() {
            return this.provider;
        }

        public final Pending copy(MemberOrder order, MemberOffers offers, String plan, String provider) {
            Intrinsics.checkNotNullParameter(order, "order");
            Intrinsics.checkNotNullParameter(offers, "offers");
            Intrinsics.checkNotNullParameter(plan, "plan");
            Intrinsics.checkNotNullParameter(provider, "provider");
            return new Pending(order, offers, plan, provider);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Pending)) {
                return false;
            }
            Pending pending = (Pending) other;
            return Intrinsics.areEqual(this.order, pending.order) && Intrinsics.areEqual(this.offers, pending.offers) && Intrinsics.areEqual(this.plan, pending.plan) && Intrinsics.areEqual(this.provider, pending.provider);
        }

        public int hashCode() {
            return (((((this.order.hashCode() * 31) + this.offers.hashCode()) * 31) + this.plan.hashCode()) * 31) + this.provider.hashCode();
        }

        public String toString() {
            return "Pending(order=" + this.order + ", offers=" + this.offers + ", plan=" + this.plan + ", provider=" + this.provider + ")";
        }

        public Pending(MemberOrder order, MemberOffers offers, String plan, String provider) {
            Intrinsics.checkNotNullParameter(order, "order");
            Intrinsics.checkNotNullParameter(offers, "offers");
            Intrinsics.checkNotNullParameter(plan, "plan");
            Intrinsics.checkNotNullParameter(provider, "provider");
            this.order = order;
            this.offers = offers;
            this.plan = plan;
            this.provider = provider;
        }

        public final MemberOffers getOffers() {
            return this.offers;
        }

        public final MemberOrder getOrder() {
            return this.order;
        }

        public final String getPlan() {
            return this.plan;
        }

        public final String getProvider() {
            return this.provider;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final Pending getPending() {
        return (Pending) this.pending.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setPending(Pending pending) {
        this.pending.setValue(pending);
    }

    public final MemberOffers getDisplay() {
        MemberOffers offers = getOffers();
        return offers == null ? getPresentation() : offers;
    }

    public final MembershipCheckoutContent getCheckout() {
        MembershipCheckoutContent checkout;
        MemberOffers display = getDisplay();
        return (display == null || (checkout = display.getCheckout()) == null) ? this.fallback : checkout;
    }

    public final List<MemberPlan> getPlans() {
        boolean automatic = getAutomatic();
        MemberOffers display = getDisplay();
        if (automatic) {
            if (display != null) {
                return display.getAutomaticPlans();
            }
            return null;
        }
        if (display != null) {
            return display.getPlans();
        }
        return null;
    }

    public final MemberPlan getPlan() {
        List<MemberPlan> plans = getPlans();
        Object obj = null;
        if (plans == null) {
            return null;
        }
        for (Object obj2 : plans) {
            if (Intrinsics.areEqual(((MemberPlan) obj2).getCode(), getSelected())) {
                obj = obj2;
                break;
            }
        }
        return (MemberPlan) obj;
    }

    public final boolean getSvip() {
        MembershipClient membershipClient = this.client;
        return membershipClient != null && membershipClient.getSvip();
    }

    public final String text(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (getSvip() && Intrinsics.areEqual(key, "RenewalTitle")) {
            return "升级或续费 SVIP";
        }
        return (getSvip() && Intrinsics.areEqual(key, "RenewalHint")) ? "为当前账号开通或延长 SVIP。到期手动续费。" : getCheckout().text(getAutomatic(), key);
    }

    public static /* synthetic */ String format$default(MembershipState membershipState, String str, MemberPlan memberPlan, int i, Object obj) {
        if ((i & 2) != 0) {
            memberPlan = membershipState.getPlan();
        }
        return membershipState.format(str, memberPlan);
    }

    public final String format(String template, MemberPlan option) {
        Intrinsics.checkNotNullParameter(template, "template");
        return getCheckout().render(getAutomatic(), template, option);
    }

    public final String planText(MemberPlan option, String suffix) {
        Intrinsics.checkNotNullParameter(option, "option");
        Intrinsics.checkNotNullParameter(suffix, "suffix");
        return format(getCheckout().planText(getAutomatic(), option, suffix), option);
    }

    public static /* synthetic */ String accountUrl$default(MembershipState membershipState, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = "";
        }
        return membershipState.accountUrl(str, str2);
    }

    public final String accountUrl(String page, String registration) {
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(registration, "registration");
        MembershipClient membershipClient = this.client;
        if (membershipClient != null) {
            return membershipClient.accountUrl(page, registration);
        }
        return null;
    }

    public final boolean getRenewal() {
        MembershipClient membershipClient = this.client;
        return membershipClient != null && membershipClient.getRenewal();
    }

    public final MemberOrder getOrder() {
        Pending pending = getPending();
        if (pending != null) {
            if (getAutomatic() || !Intrinsics.areEqual(pending.getPlan(), getSelected()) || !Intrinsics.areEqual(pending.getProvider(), getProvider()) || !Intrinsics.areEqual(pending.getOffers(), getOffers())) {
                pending = null;
            }
            if (pending != null) {
                return pending.getOrder();
            }
        }
        return null;
    }

    public final boolean getCanRefresh() {
        return getOrder() != null || getRefreshRequired();
    }

    public final void messageForUi(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        setMessage(value);
    }

    public final void initialize(String account) {
        close();
        if (!Intrinsics.areEqual(getUsername(), account)) {
            setPhone("");
            setEmail("");
            setSelected((String) CollectionsKt.first((List) MembershipClient.INSTANCE.getCODES()));
            setProvider("Alipay");
        }
        setUsername(account);
        setOffers(null);
        setPresentation(null);
        setAutomatic(false);
        this.modeChosen = false;
        setResult(null);
        setMessage("");
        try {
            this.client = this.factory.invoke();
            if (getRenewal()) {
                setSelected((String) CollectionsKt.first((List) (getSvip() ? MembershipClient.INSTANCE.getSVIP_CODES() : MembershipClient.INSTANCE.getCODES())));
                quote();
            } else {
                MembershipClient membershipClient = this.client;
                if (membershipClient == null) {
                    throw new IllegalArgumentException("Required value was null.".toString());
                }
                runRequest(text("Loading"), "价格加载失败，请重试", new C19481(membershipClient, null));
            }
        } catch (Exception e) {
            String message = e.getMessage();
            if (message == null) {
                message = "会员中心暂时无法加载";
            }
            setMessage(message);
        }
    }

    /* JADX INFO: renamed from: com.example.xie.workbench.auth.MembershipState$initialize$1 */
    /* JADX INFO: compiled from: MembershipState.kt */
    @Metadata(m443d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m444d2 = {"<anonymous>", ""}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.auth.MembershipState$initialize$1", m455f = "MembershipState.kt", m456i = {}, m457l = {75}, m458m = "invokeSuspend", m459n = {}, m460s = {})
    static final class C19481 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ MembershipClient $api;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C19481(MembershipClient membershipClient, Continuation<? super C19481> continuation) {
            super(1, continuation);
            this.$api = membershipClient;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return MembershipState.this.new C19481(this.$api, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C19481) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.example.xie.workbench.auth.MembershipState$initialize$1$1, reason: invalid class name */
        /* JADX INFO: compiled from: MembershipState.kt */
        @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "Lcom/example/xie/workbench/auth/MemberOffers;", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
        @DebugMetadata(m454c = "com.example.xie.workbench.auth.MembershipState$initialize$1$1", m455f = "MembershipState.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super MemberOffers>, Object> {
            final /* synthetic */ MembershipClient $api;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(MembershipClient membershipClient, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$api = membershipClient;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.$api, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super MemberOffers> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return this.$api.presentation();
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            MembershipState membershipState;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MembershipState membershipState2 = MembershipState.this;
                this.L$0 = membershipState2;
                this.label = 1;
                Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass1(this.$api, null), this);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                membershipState = membershipState2;
                obj = objWithContext;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                membershipState = (MembershipState) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            membershipState.setPresentation((MemberOffers) obj);
            MembershipState.this.selectDefaultMode();
            MembershipState.this.setMessage("");
            return Unit.INSTANCE;
        }
    }

    public static /* synthetic */ void contact$default(MembershipState membershipState, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = membershipState.getPhone();
        }
        if ((i & 2) != 0) {
            str2 = membershipState.getEmail();
        }
        membershipState.contact(str, str2);
    }

    public final void contact(String newPhone, String newEmail) {
        Intrinsics.checkNotNullParameter(newPhone, "newPhone");
        Intrinsics.checkNotNullParameter(newEmail, "newEmail");
        if (getBusy()) {
            return;
        }
        setPhone(StringsKt.take(newPhone, 32));
        setEmail(StringsKt.take(newEmail, 254));
        setOffers(null);
        setResult(null);
        setPending(null);
        Job job = this.polling;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        resetSelectionMessage();
    }

    public final void select(String code) {
        Intrinsics.checkNotNullParameter(code, "code");
        if (getBusy() || Intrinsics.areEqual(code, getSelected())) {
            return;
        }
        MemberPaymentStatus result = getResult();
        if (result == null || !result.getPaid()) {
            setSelected(code);
            resetSelectionMessage();
        }
    }

    public final void provider(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (getBusy() || Intrinsics.areEqual(value, getProvider())) {
            return;
        }
        MemberPaymentStatus result = getResult();
        if (result == null || !result.getPaid()) {
            setProvider(value);
            resetSelectionMessage();
        }
    }

    public final void mode(boolean value) {
        if (getBusy()) {
            return;
        }
        MemberPaymentStatus result = getResult();
        if ((result == null || !result.getPaid()) && getAutomatic() != value) {
            if (getSvip() && value) {
                return;
            }
            setAutomatic(value);
            this.modeChosen = true;
            resetSelectionMessage();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void selectDefaultMode() {
        if (this.modeChosen) {
            return;
        }
        setAutomatic(!getSvip() && getCheckout().getAutomaticRenewalFirst());
        this.modeChosen = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void resetSelectionMessage() {
        setRefreshRequired(false);
        setMessage("");
    }

    public final void quote() {
        if (getBusy()) {
            return;
        }
        MembershipClient membershipClient = this.client;
        if (membershipClient == null) {
            initialize(getUsername());
        } else {
            runRequest(text("Loading"), "价格加载失败，请重试", new C19511(membershipClient, null));
        }
    }

    /* JADX INFO: renamed from: com.example.xie.workbench.auth.MembershipState$quote$1 */
    /* JADX INFO: compiled from: MembershipState.kt */
    @Metadata(m443d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m444d2 = {"<anonymous>", ""}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.auth.MembershipState$quote$1", m455f = "MembershipState.kt", m456i = {}, m457l = {Imgproc.COLOR_RGB2YUV_YV12}, m458m = "invokeSuspend", m459n = {}, m460s = {})
    static final class C19511 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ MembershipClient $api;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C19511(MembershipClient membershipClient, Continuation<? super C19511> continuation) {
            super(1, continuation);
            this.$api = membershipClient;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return MembershipState.this.new C19511(this.$api, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C19511) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            MembershipState membershipState;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MembershipState membershipState2 = MembershipState.this;
                this.L$0 = membershipState2;
                this.label = 1;
                Object objLoadOffers = membershipState2.loadOffers(this.$api, this);
                if (objLoadOffers == coroutine_suspended) {
                    return coroutine_suspended;
                }
                membershipState = membershipState2;
                obj = objLoadOffers;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                membershipState = (MembershipState) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            membershipState.setOffers((MemberOffers) obj);
            MembershipState membershipState3 = MembershipState.this;
            membershipState3.setPresentation(membershipState3.getOffers());
            MembershipState.this.selectDefaultMode();
            MembershipState.this.resetSelectionMessage();
            MembershipState membershipState4 = MembershipState.this;
            membershipState4.setMessage(membershipState4.getAutomatic() ? "" : MembershipState.this.text("Ready"));
            return Unit.INSTANCE;
        }
    }

    public final void pay() {
        if (getAutomatic() || getBusy()) {
            return;
        }
        MemberPaymentStatus result = getResult();
        if (result == null || !result.getPaid()) {
            MemberOffers offers = getOffers();
            if (offers == null) {
                quote();
                return;
            }
            MembershipClient membershipClient = this.client;
            if (membershipClient == null) {
                return;
            }
            runRequest(text("Creating"), "付款码加载失败，请重试", new C19501(membershipClient, offers, getCanRefresh(), null));
        }
    }

    /* JADX INFO: renamed from: com.example.xie.workbench.auth.MembershipState$pay$1 */
    /* JADX INFO: compiled from: MembershipState.kt */
    @Metadata(m443d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m444d2 = {"<anonymous>", ""}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.auth.MembershipState$pay$1", m455f = "MembershipState.kt", m456i = {1, 1, 2, 2, 2, 3, 3, 4, 4, 4}, m457l = {145, 158, FeedbackClient.MAX_CONTACT, 166, 172}, m458m = "invokeSuspend", m459n = {"latest", "previous", "latest", "previous", NotificationCompat.CATEGORY_STATUS, "latest", "previous", "latest", "previous", "error"}, m460s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$0", "L$1", "L$0", "L$1", "L$2"})
    static final class C19501 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ MembershipClient $api;
        final /* synthetic */ MemberOffers $confirmed;
        final /* synthetic */ boolean $refresh;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C19501(MembershipClient membershipClient, MemberOffers memberOffers, boolean z, Continuation<? super C19501> continuation) {
            super(1, continuation);
            this.$api = membershipClient;
            this.$confirmed = memberOffers;
            this.$refresh = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return MembershipState.this.new C19501(this.$api, this.$confirmed, this.$refresh, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C19501) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code duplicated, block: B:102:0x020d  */
        /* JADX WARN: Code duplicated, block: B:109:0x0251  */
        /* JADX WARN: Code duplicated, block: B:112:0x025a  */
        /* JADX WARN: Code duplicated, block: B:113:0x025f A[IGNORE_THROW_SPLIT] */
        /* JADX WARN: Code duplicated, block: B:44:0x0102  */
        /* JADX WARN: Code duplicated, block: B:49:0x010f  */
        /* JADX WARN: Code duplicated, block: B:54:0x0133  */
        /* JADX WARN: Code duplicated, block: B:67:0x017c  */
        /* JADX WARN: Code duplicated, block: B:71:0x0187  */
        /* JADX WARN: Code duplicated, block: B:85:0x01d1  */
        /* JADX WARN: Code duplicated, block: B:88:0x01db  */
        /* JADX WARN: Code duplicated, block: B:91:0x01e5  */
        /* JADX WARN: Code duplicated, block: B:94:0x01ee  */
        /* JADX WARN: Code duplicated, block: B:97:0x01f7  */
        /* JADX WARN: Code duplicated, block: B:99:0x0204  */
        /* JADX WARN: Code restructure failed: missing block: B:100:0x020a, code lost:
        
            if (r4.equals("PRICE_CONFIRMATION_REQUIRED") != false) goto L104;
         */
        /* JADX WARN: Code restructure failed: missing block: B:103:0x0213, code lost:
        
            if (r4.equals("MEMBERSHIP_PRICE_CHANGED") != false) goto L104;
         */
        /* JADX WARN: Code restructure failed: missing block: B:104:0x0215, code lost:
        
            r22.this$0.setRefreshRequired(false);
            r22.this$0.setOffers(null);
            r3 = r22.this$0;
            r22.L$0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8);
            r22.L$1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7);
            r22.L$2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0);
            r22.L$3 = r3;
            r22.label = 5;
            r0 = r3.loadOffers(r22.$api, r22);
         */
        /* JADX WARN: Code restructure failed: missing block: B:105:0x0241, code lost:
        
            if (r0 != r2) goto L107;
         */
        /* JADX WARN: Code restructure failed: missing block: B:50:0x012c, code lost:
        
            if (r22.this$0.finishPayment(r6, r22) == r2) goto L106;
         */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r23) throws com.example.xie.workbench.auth.AuthorizationFailure {
            /*
                Method dump skipped, instruction units count: 638
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.auth.MembershipState.C19501.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.example.xie.workbench.auth.MembershipState$loadOffers$2 */
    /* JADX INFO: compiled from: MembershipState.kt */
    @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "Lcom/example/xie/workbench/auth/MemberOffers;", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.auth.MembershipState$loadOffers$2", m455f = "MembershipState.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
    static final class C19492 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super MemberOffers>, Object> {
        final /* synthetic */ MembershipClient $api;
        int label;
        final /* synthetic */ MembershipState this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C19492(MembershipClient membershipClient, MembershipState membershipState, Continuation<? super C19492> continuation) {
            super(2, continuation);
            this.$api = membershipClient;
            this.this$0 = membershipState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C19492(this.$api, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super MemberOffers> continuation) {
            return ((C19492) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return this.$api.offers(StringsKt.trim((CharSequence) this.this$0.getPhone()).toString(), StringsKt.trim((CharSequence) this.this$0.getEmail()).toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object loadOffers(MembershipClient membershipClient, Continuation<? super MemberOffers> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C19492(membershipClient, this, null), continuation);
    }

    private final void runRequest(String loading, String fallback, Function1<? super Continuation<? super Unit>, ? extends Object> request) {
        setBusy(true);
        setMessage(loading);
        this.work = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C19521(request, this, fallback, null), 3, null);
    }

    /* JADX INFO: renamed from: com.example.xie.workbench.auth.MembershipState$runRequest$1 */
    /* JADX INFO: compiled from: MembershipState.kt */
    @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.auth.MembershipState$runRequest$1", m455f = "MembershipState.kt", m456i = {0}, m457l = {200}, m458m = "invokeSuspend", m459n = {"$this$launch"}, m460s = {"L$0"})
    static final class C19521 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $fallback;
        final /* synthetic */ Function1<Continuation<? super Unit>, Object> $request;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ MembershipState this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C19521(Function1<? super Continuation<? super Unit>, ? extends Object> function1, MembershipState membershipState, String str, Continuation<? super C19521> continuation) {
            super(2, continuation);
            this.$request = function1;
            this.this$0 = membershipState;
            this.$fallback = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C19521 c19521 = new C19521(this.$request, this.this$0, this.$fallback, continuation);
            c19521.L$0 = obj;
            return c19521;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C19521) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                try {
                    try {
                        if (i == 0) {
                            ResultKt.throwOnFailure(obj);
                            Function1<Continuation<? super Unit>, Object> function1 = this.$request;
                            this.L$0 = coroutineScope;
                            this.label = 1;
                            if (function1.invoke(this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } else {
                            if (i != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                        }
                        if (CoroutineScopeKt.isActive(coroutineScope)) {
                            this.this$0.setBusy(false);
                        }
                    } catch (CancellationException e) {
                        throw e;
                    }
                } catch (Exception e2) {
                    MemberPaymentStatus result = this.this$0.getResult();
                    if (result == null || !result.getPaid()) {
                        MembershipState membershipState = this.this$0;
                        String message = e2.getMessage();
                        if (message == null) {
                            message = this.$fallback;
                        }
                        membershipState.setMessage(message);
                    }
                    if (CoroutineScopeKt.isActive(coroutineScope)) {
                    }
                }
                return Unit.INSTANCE;
            } catch (Throwable th) {
                if (CoroutineScopeKt.isActive(coroutineScope)) {
                    this.this$0.setBusy(false);
                }
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: com.example.xie.workbench.auth.MembershipState$watchOrder$1 */
    /* JADX INFO: compiled from: MembershipState.kt */
    @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.auth.MembershipState$watchOrder$1", m455f = "MembershipState.kt", m456i = {0, 1, 2, 2}, m457l = {215, 217, 225}, m458m = "invokeSuspend", m459n = {"$this$launch", "$this$launch", "$this$launch", NotificationCompat.CATEGORY_STATUS}, m460s = {"L$0", "L$0", "L$0", "L$1"})
    static final class C19531 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ MembershipClient $api;
        final /* synthetic */ MemberOrder $checkout;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C19531(MemberOrder memberOrder, MembershipClient membershipClient, Continuation<? super C19531> continuation) {
            super(2, continuation);
            this.$checkout = memberOrder;
            this.$api = membershipClient;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C19531 c19531 = MembershipState.this.new C19531(this.$checkout, this.$api, continuation);
            c19531.L$0 = obj;
            return c19531;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C19531) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:16:0x0038  */
        /* JADX WARN: Code duplicated, block: B:19:0x0049 A[Catch: Exception -> 0x006b, CancellationException -> 0x00fd, TRY_ENTER, TryCatch #2 {CancellationException -> 0x00fd, Exception -> 0x006b, blocks: (B:10:0x0027, B:22:0x0068, B:19:0x0049), top: B:60:0x0027 }] */
        /* JADX WARN: Code duplicated, block: B:21:0x0067  */
        /* JADX WARN: Code duplicated, block: B:22:0x0068 A[Catch: Exception -> 0x006b, CancellationException -> 0x00fd, PHI: r10
          0x0068: PHI (r10v26 java.lang.Object) = (r10v10 java.lang.Object), (r10v0 java.lang.Object) binds: [B:20:0x0065, B:10:0x0027] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #2 {CancellationException -> 0x00fd, Exception -> 0x006b, blocks: (B:10:0x0027, B:22:0x0068, B:19:0x0049), top: B:60:0x0027 }] */
        /* JADX WARN: Code duplicated, block: B:31:0x008c  */
        /* JADX WARN: Code duplicated, block: B:44:0x00c0  */
        /* JADX WARN: Code duplicated, block: B:47:0x00c7  */
        /* JADX WARN: Code duplicated, block: B:51:0x00df  */
        /* JADX WARN: Code duplicated, block: B:58:0x00ff  */
        /* JADX WARN: Code restructure failed: missing block: B:39:0x00b8, code lost:
        
            if (r9.this$0.finishPayment(r10, r9) == r1) goto L40;
         */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0065 -> B:22:0x0068). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                Method dump skipped, instruction units count: 258
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.auth.MembershipState.C19531.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void watchOrder(MembershipClient api, MemberOrder checkout) {
        Job job = this.polling;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.polling = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C19531(checkout, api, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v8 */
    public final Object finishPayment(MemberPaymentStatus memberPaymentStatus, Continuation<? super Unit> continuation) {
        C19471 c19471;
        if (continuation instanceof C19471) {
            c19471 = (C19471) continuation;
            if ((c19471.label & Integer.MIN_VALUE) != 0) {
                c19471.label -= Integer.MIN_VALUE;
            } else {
                c19471 = new C19471(continuation);
            }
        } else {
            c19471 = new C19471(continuation);
        }
        Object obj = c19471.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c19471.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                setPending(null);
                setResult(memberPaymentStatus);
                setAutomatic(false);
                setMessage(text("PaidHint"));
                Function1<Continuation<? super Unit>, Object> function1 = this.paid;
                c19471.L$0 = SpillingKt.nullOutSpilledVariable(memberPaymentStatus);
                c19471.label = 1;
                Object objInvoke = function1.invoke(c19471);
                this = objInvoke;
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this = this;
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
            this.setMessage("支付成功，会员状态暂未刷新");
        }
        return Unit.INSTANCE;
    }

    public final void close() {
        Job job = this.work;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        Job job2 = this.polling;
        if (job2 != null) {
            Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
        }
        setPending(null);
        setRefreshRequired(false);
        setBusy(false);
        this.client = null;
    }
}
