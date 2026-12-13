package com.example.xie.workbench.auth;

import androidx.autofill.HintConstants;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.core.app.NotificationCompat;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import org.bouncycastle.i18n.TextBundle;

/* compiled from: MembershipState.kt */
@Metadata(m443d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b \b\u0001\u0018\u00002\u00020\u0001:\u0002\u0095\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u001e\b\u0002\u0010\u0007\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0012\u0004\u0018\u00010\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ\u000e\u0010i\u001a\u00020\u000f2\u0006\u0010j\u001a\u00020\u000fJ\u001a\u0010k\u001a\u00020\u000f2\u0006\u0010l\u001a\u00020\u000f2\n\b\u0002\u0010m\u001a\u0004\u0018\u00010aJ\u0016\u0010n\u001a\u00020\u000f2\u0006\u0010m\u001a\u00020a2\u0006\u0010o\u001a\u00020\u000fJ\u001a\u0010p\u001a\u0004\u0018\u00010\u000f2\u0006\u0010q\u001a\u00020\u000f2\b\b\u0002\u0010r\u001a\u00020\u000fJ\u000e\u0010{\u001a\u00020\n2\u0006\u0010|\u001a\u00020\u000fJ\u0010\u0010}\u001a\u00020\n2\b\u0010~\u001a\u0004\u0018\u00010\u000fJ\u001c\u0010\u007f\u001a\u00020\n2\t\b\u0002\u0010\u0080\u0001\u001a\u00020\u000f2\t\b\u0002\u0010\u0081\u0001\u001a\u00020\u000fJ\u0010\u0010\u0082\u0001\u001a\u00020\n2\u0007\u0010\u0083\u0001\u001a\u00020\u000fJ\u000e\u00108\u001a\u00020\n2\u0006\u0010|\u001a\u00020\u000fJ\u000f\u0010\u0084\u0001\u001a\u00020\n2\u0006\u0010|\u001a\u00020*J\t\u0010\u0085\u0001\u001a\u00020\nH\u0002J\t\u0010\u0086\u0001\u001a\u00020\nH\u0002J\u0007\u0010\u0087\u0001\u001a\u00020\nJ\u0007\u0010\u0088\u0001\u001a\u00020\nJ\u0019\u0010\u0089\u0001\u001a\u00020\u001f2\u0007\u0010\u008a\u0001\u001a\u00020\u0006H\u0082@¢\u0006\u0003\u0010\u008b\u0001J?\u0010\u008c\u0001\u001a\u00020\n2\u0007\u0010\u008d\u0001\u001a\u00020\u000f2\u0006\u00102\u001a\u00020\u000f2\u001d\u0010\u008e\u0001\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0012\u0004\u0018\u00010\u00010\bH\u0002¢\u0006\u0003\u0010\u008f\u0001J\u001a\u0010\u0090\u0001\u001a\u00020\n2\u0007\u0010\u008a\u0001\u001a\u00020\u00062\u0006\u0010\\\u001a\u00020vH\u0002J\u0019\u0010\u0091\u0001\u001a\u00020\n2\u0007\u0010\u0092\u0001\u001a\u00020DH\u0082@¢\u0006\u0003\u0010\u0093\u0001J\u0007\u0010\u0094\u0001\u001a\u00020\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\u0007\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0012\u0004\u0018\u00010\u00010\bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\rR/\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R+\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000f8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001a\u0010\u0016\u001a\u0004\b\u0018\u0010\u0012\"\u0004\b\u0019\u0010\u0014R+\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000f8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001e\u0010\u0016\u001a\u0004\b\u001c\u0010\u0012\"\u0004\b\u001d\u0010\u0014R/\u0010 \u001a\u0004\u0018\u00010\u001f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u001f8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b%\u0010\u0016\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R/\u0010&\u001a\u0004\u0018\u00010\u001f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u001f8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b)\u0010\u0016\u001a\u0004\b'\u0010\"\"\u0004\b(\u0010$R+\u0010+\u001a\u00020*2\u0006\u0010\u000e\u001a\u00020*8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b0\u0010\u0016\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u000e\u00101\u001a\u00020*X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u000203X\u0082\u0004¢\u0006\u0002\n\u0000R+\u00104\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000f8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b7\u0010\u0016\u001a\u0004\b5\u0010\u0012\"\u0004\b6\u0010\u0014R+\u00108\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000f8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b;\u0010\u0016\u001a\u0004\b9\u0010\u0012\"\u0004\b:\u0010\u0014R+\u0010<\u001a\u00020*2\u0006\u0010\u000e\u001a\u00020*8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b?\u0010\u0016\u001a\u0004\b=\u0010-\"\u0004\b>\u0010/R+\u0010@\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000f8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bC\u0010\u0016\u001a\u0004\bA\u0010\u0012\"\u0004\bB\u0010\u0014R/\u0010E\u001a\u0004\u0018\u00010D2\b\u0010\u000e\u001a\u0004\u0018\u00010D8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bJ\u0010\u0016\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR+\u0010K\u001a\u00020*2\u0006\u0010\u000e\u001a\u00020*8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bN\u0010\u0016\u001a\u0004\bL\u0010-\"\u0004\bM\u0010/R/\u0010P\u001a\u0004\u0018\u00010O2\b\u0010\u000e\u001a\u0004\u0018\u00010O8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bU\u0010\u0016\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TR\u0010\u0010V\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010W\u001a\u0004\u0018\u00010XX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010Y\u001a\u0004\u0018\u00010XX\u0082\u000e¢\u0006\u0002\n\u0000R\u0013\u0010Z\u001a\u0004\u0018\u00010\u001f8F¢\u0006\u0006\u001a\u0004\b[\u0010\"R\u0011\u0010\\\u001a\u0002038F¢\u0006\u0006\u001a\u0004\b]\u0010^R\u0019\u0010_\u001a\n\u0012\u0004\u0012\u00020a\u0018\u00010`8F¢\u0006\u0006\u001a\u0004\bb\u0010cR\u0013\u0010d\u001a\u0004\u0018\u00010a8F¢\u0006\u0006\u001a\u0004\be\u0010fR\u0011\u0010g\u001a\u00020*8F¢\u0006\u0006\u001a\u0004\bh\u0010-R\u0011\u0010s\u001a\u00020*8F¢\u0006\u0006\u001a\u0004\bt\u0010-R\u0013\u0010u\u001a\u0004\u0018\u00010v8F¢\u0006\u0006\u001a\u0004\bw\u0010xR\u0011\u0010y\u001a\u00020*8F¢\u0006\u0006\u001a\u0004\bz\u0010-¨\u0006\u0096\u0001"}, m444d2 = {"Lcom/example/xie/workbench/auth/MembershipState;", "", "scope", "Lkotlinx/coroutines/CoroutineScope;", "factory", "Lkotlin/Function0;", "Lcom/example/xie/workbench/auth/MembershipClient;", "paid", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "<init>", "(Lkotlinx/coroutines/CoroutineScope;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "Lkotlin/jvm/functions/Function1;", "<set-?>", "", HintConstants.AUTOFILL_HINT_USERNAME, "getUsername", "()Ljava/lang/String;", "setUsername", "(Ljava/lang/String;)V", "username$delegate", "Landroidx/compose/runtime/MutableState;", HintConstants.AUTOFILL_HINT_PHONE, "getPhone", "setPhone", "phone$delegate", "email", "getEmail", "setEmail", "email$delegate", "Lcom/example/xie/workbench/auth/MemberOffers;", "offers", "getOffers", "()Lcom/example/xie/workbench/auth/MemberOffers;", "setOffers", "(Lcom/example/xie/workbench/auth/MemberOffers;)V", "offers$delegate", "presentation", "getPresentation", "setPresentation", "presentation$delegate", "", "automatic", "getAutomatic", "()Z", "setAutomatic", "(Z)V", "automatic$delegate", "modeChosen", "fallback", "Lcom/example/xie/workbench/auth/MembershipCheckoutContent;", "selected", "getSelected", "setSelected", "selected$delegate", "provider", "getProvider", "setProvider", "provider$delegate", "busy", "getBusy", "setBusy", "busy$delegate", "message", "getMessage", "setMessage", "message$delegate", "Lcom/example/xie/workbench/auth/MemberPaymentStatus;", "result", "getResult", "()Lcom/example/xie/workbench/auth/MemberPaymentStatus;", "setResult", "(Lcom/example/xie/workbench/auth/MemberPaymentStatus;)V", "result$delegate", "refreshRequired", "getRefreshRequired", "setRefreshRequired", "refreshRequired$delegate", "Lcom/example/xie/workbench/auth/MembershipState$Pending;", "pending", "getPending", "()Lcom/example/xie/workbench/auth/MembershipState$Pending;", "setPending", "(Lcom/example/xie/workbench/auth/MembershipState$Pending;)V", "pending$delegate", "client", "work", "Lkotlinx/coroutines/Job;", "polling", "display", "getDisplay", "checkout", "getCheckout", "()Lcom/example/xie/workbench/auth/MembershipCheckoutContent;", "plans", "", "Lcom/example/xie/workbench/auth/MemberPlan;", "getPlans", "()Ljava/util/List;", "plan", "getPlan", "()Lcom/example/xie/workbench/auth/MemberPlan;", "svip", "getSvip", TextBundle.TEXT_ENTRY, "key", "format", "template", "option", "planText", "suffix", "accountUrl", "page", "registration", "renewal", "getRenewal", "order", "Lcom/example/xie/workbench/auth/MemberOrder;", "getOrder", "()Lcom/example/xie/workbench/auth/MemberOrder;", "canRefresh", "getCanRefresh", "messageForUi", "value", "initialize", "account", "contact", "newPhone", "newEmail", "select", "code", "mode", "selectDefaultMode", "resetSelectionMessage", "quote", "pay", "loadOffers", "api", "(Lcom/example/xie/workbench/auth/MembershipClient;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "runRequest", "loading", "request", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "watchOrder", "finishPayment", NotificationCompat.CATEGORY_STATUS, "(Lcom/example/xie/workbench/auth/MemberPaymentStatus;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "close", "Pending", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class MembershipState {
    public static final int $stable = 8;

    /* renamed from: automatic$delegate, reason: from kotlin metadata */
    private final MutableState automatic;

    /* renamed from: busy$delegate, reason: from kotlin metadata */
    private final MutableState busy;
    private MembershipClient client;

    /* renamed from: email$delegate, reason: from kotlin metadata */
    private final MutableState email;
    private final Function0<MembershipClient> factory;
    private final MembershipCheckoutContent fallback;

    /* renamed from: message$delegate, reason: from kotlin metadata */
    private final MutableState message;
    private boolean modeChosen;

    /* renamed from: offers$delegate, reason: from kotlin metadata */
    private final MutableState offers;
    private final Function1<Continuation<? super Unit>, Object> paid;

    /* renamed from: pending$delegate, reason: from kotlin metadata */
    private final MutableState pending;

    /* renamed from: phone$delegate, reason: from kotlin metadata */
    private final MutableState phone;
    private Job polling;

    /* renamed from: presentation$delegate, reason: from kotlin metadata */
    private final MutableState presentation;

    /* renamed from: provider$delegate, reason: from kotlin metadata */
    private final MutableState provider;

    /* renamed from: refreshRequired$delegate, reason: from kotlin metadata */
    private final MutableState refreshRequired;

    /* renamed from: result$delegate, reason: from kotlin metadata */
    private final MutableState result;
    private final CoroutineScope scope;

    /* renamed from: selected$delegate, reason: from kotlin metadata */
    private final MutableState selected;

    /* renamed from: username$delegate, reason: from kotlin metadata */
    private final MutableState username;
    private Job work;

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

    /* compiled from: MembershipState.kt */
    @Metadata(m443d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m444d2 = {"<anonymous>", ""}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.auth.MembershipState$1", m455f = "MembershipState.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
    /* renamed from: com.example.xie.workbench.auth.MembershipState$1 */
    static final class C12351 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        int label;

        C12351(Continuation<? super C12351> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C12351(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C12351) create(continuation)).invokeSuspend(Unit.INSTANCE);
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

    public /* synthetic */ MembershipState(CoroutineScope coroutineScope, Function0 function0, C12351 c12351, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(coroutineScope, function0, (i & 4) != 0 ? new C12351(null) : c12351);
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

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: MembershipState.kt */
    @Metadata(m443d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u001d"}, m444d2 = {"Lcom/example/xie/workbench/auth/MembershipState$Pending;", "", "order", "Lcom/example/xie/workbench/auth/MemberOrder;", "offers", "Lcom/example/xie/workbench/auth/MemberOffers;", "plan", "", "provider", "<init>", "(Lcom/example/xie/workbench/auth/MemberOrder;Lcom/example/xie/workbench/auth/MemberOffers;Ljava/lang/String;Ljava/lang/String;)V", "getOrder", "()Lcom/example/xie/workbench/auth/MemberOrder;", "getOffers", "()Lcom/example/xie/workbench/auth/MemberOffers;", "getPlan", "()Ljava/lang/String;", "getProvider", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    static final /* data */ class Pending {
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

        /* renamed from: component1, reason: from getter */
        public final MemberOrder getOrder() {
            return this.order;
        }

        /* renamed from: component2, reason: from getter */
        public final MemberOffers getOffers() {
            return this.offers;
        }

        /* renamed from: component3, reason: from getter */
        public final String getPlan() {
            return this.plan;
        }

        /* renamed from: component4, reason: from getter */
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
        Iterator<T> it = plans.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (Intrinsics.areEqual(((MemberPlan) next).getCode(), getSelected())) {
                obj = next;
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
        return (getSvip() && Intrinsics.areEqual(key, "RenewalTitle")) ? "升级或续费 SVIP" : (getSvip() && Intrinsics.areEqual(key, "RenewalHint")) ? "为当前账号开通或延长 SVIP。到期手动续费。" : getCheckout().text(getAutomatic(), key);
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
                runRequest(text("Loading"), "价格加载失败，请重试", new MembershipState$initialize$1(this, membershipClient, null));
            }
        } catch (Exception e) {
            String message = e.getMessage();
            if (message == null) {
                message = "会员中心暂时无法加载";
            }
            setMessage(message);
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
            runRequest(text("Loading"), "价格加载失败，请重试", new MembershipState$quote$1(this, membershipClient, null));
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
            runRequest(text("Creating"), "付款码加载失败，请重试", new MembershipState$pay$1(this, membershipClient, offers, getCanRefresh(), null));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object loadOffers(MembershipClient membershipClient, Continuation<? super MemberOffers> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new MembershipState$loadOffers$2(membershipClient, this, null), continuation);
    }

    private final void runRequest(String loading, String fallback, Function1<? super Continuation<? super Unit>, ? extends Object> request) {
        Job launch$default;
        setBusy(true);
        setMessage(loading);
        launch$default = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new MembershipState$runRequest$1(request, this, fallback, null), 3, null);
        this.work = launch$default;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void watchOrder(MembershipClient api, MemberOrder checkout) {
        Job launch$default;
        Job job = this.polling;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        launch$default = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new MembershipState$watchOrder$1(this, checkout, api, null), 3, null);
        this.polling = launch$default;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't wrap try/catch for region: R(11:0|1|(2:3|(7:5|6|7|(1:(2:10|11)(2:17|18))(3:19|20|(1:22))|12|13|14))|26|6|7|(0)(0)|12|13|14|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0067, code lost:
    
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0068, code lost:
    
        throw r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x005e, code lost:
    
        r4.setMessage("支付成功，会员状态暂未刷新");
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /* JADX WARN: Type inference failed for: r4v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object finishPayment(com.example.xie.workbench.auth.MemberPaymentStatus r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.example.xie.workbench.auth.MembershipState$finishPayment$1
            if (r0 == 0) goto L14
            r0 = r6
            com.example.xie.workbench.auth.MembershipState$finishPayment$1 r0 = (com.example.xie.workbench.auth.MembershipState$finishPayment$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r6 = r0.label
            int r6 = r6 - r2
            r0.label = r6
            goto L19
        L14:
            com.example.xie.workbench.auth.MembershipState$finishPayment$1 r0 = new com.example.xie.workbench.auth.MembershipState$finishPayment$1
            r0.<init>(r4, r6)
        L19:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r5 = r0.L$0
            com.example.xie.workbench.auth.MemberPaymentStatus r5 = (com.example.xie.workbench.auth.MemberPaymentStatus) r5
            kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Exception -> L5e java.util.concurrent.CancellationException -> L67
            goto L64
        L2e:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L36:
            kotlin.ResultKt.throwOnFailure(r6)
            r6 = 0
            r4.setPending(r6)
            r4.setResult(r5)
            r6 = 0
            r4.setAutomatic(r6)
            java.lang.String r6 = "PaidHint"
            java.lang.String r6 = r4.text(r6)
            r4.setMessage(r6)
            kotlin.jvm.functions.Function1<kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r6 = r4.paid     // Catch: java.lang.Exception -> L5e java.util.concurrent.CancellationException -> L67
            java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)     // Catch: java.lang.Exception -> L5e java.util.concurrent.CancellationException -> L67
            r0.L$0 = r5     // Catch: java.lang.Exception -> L5e java.util.concurrent.CancellationException -> L67
            r0.label = r3     // Catch: java.lang.Exception -> L5e java.util.concurrent.CancellationException -> L67
            java.lang.Object r4 = r6.invoke(r0)     // Catch: java.lang.Exception -> L5e java.util.concurrent.CancellationException -> L67
            if (r4 != r1) goto L64
            return r1
        L5e:
            java.lang.String r5 = "支付成功，会员状态暂未刷新"
            r4.setMessage(r5)
        L64:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        L67:
            r4 = move-exception
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.auth.MembershipState.finishPayment(com.example.xie.workbench.auth.MemberPaymentStatus, kotlin.coroutines.Continuation):java.lang.Object");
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
