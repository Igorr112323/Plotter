package com.example.xie.workbench;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.lifecycle.ViewModel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.SendChannel;

/* JADX INFO: compiled from: LoginState.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001:\u0001EB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u00105\u001a\u0002062\u0006\u00107\u001a\u000208J\u000e\u00109\u001a\u0002062\u0006\u0010:\u001a\u00020\u0018J\u000e\u0010;\u001a\u0002062\u0006\u0010:\u001a\u00020\u0018J\u000e\u0010<\u001a\u0002062\u0006\u0010=\u001a\u00020\rJ\u000e\u0010>\u001a\u0002062\u0006\u0010=\u001a\u00020\rJ\u000e\u0010?\u001a\u0002062\u0006\u0010=\u001a\u00020\rJ\u0006\u0010@\u001a\u000206J\u0006\u0010A\u001a\u000206J\u0010\u0010B\u001a\u0002062\u0006\u0010C\u001a\u00020\rH\u0002J\b\u0010D\u001a\u000206H\u0014R+\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00058F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR+\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\r8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0013\u0010\f\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R+\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\r8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0017\u0010\f\u001a\u0004\b\u0015\u0010\u0010\"\u0004\b\u0016\u0010\u0012R/\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\u0010\u0004\u001a\u0004\u0018\u00010\u00188F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001e\u0010\f\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR/\u0010\u001f\u001a\u0004\u0018\u00010\u00182\b\u0010\u0004\u001a\u0004\u0018\u00010\u00188F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\"\u0010\f\u001a\u0004\b \u0010\u001b\"\u0004\b!\u0010\u001dR+\u0010#\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\r8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b&\u0010\f\u001a\u0004\b$\u0010\u0010\"\u0004\b%\u0010\u0012R\u0013\u0010'\u001a\u0004\u0018\u00010\u00188F¢\u0006\u0006\u001a\u0004\b(\u0010\u001bR\u0013\u0010)\u001a\u0004\u0018\u00010\u00188F¢\u0006\u0006\u001a\u0004\b*\u0010\u001bR\u000e\u0010+\u001a\u00020,X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010-\u001a\b\u0012\u0004\u0012\u00020/0.X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u000203X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006F"}, m444d2 = {"Lcom/example/xie/workbench/LoginState;", "Landroidx/lifecycle/ViewModel;", "<init>", "()V", "<set-?>", "Lcom/example/xie/workbench/RememberedLogin;", "form", "getForm", "()Lcom/example/xie/workbench/RememberedLogin;", "setForm", "(Lcom/example/xie/workbench/RememberedLogin;)V", "form$delegate", "Landroidx/compose/runtime/MutableState;", "", "ready", "getReady", "()Z", "setReady", "(Z)V", "ready$delegate", "saving", "getSaving", "setSaving", "saving$delegate", "", "storageMessage", "getStorageMessage", "()Ljava/lang/String;", "setStorageMessage", "(Ljava/lang/String;)V", "storageMessage$delegate", "authMessage", "getAuthMessage", "setAuthMessage", "authMessage$delegate", "submitted", "getSubmitted", "setSubmitted", "submitted$delegate", "usernameError", "getUsernameError", "passwordError", "getPasswordError", "scope", "Lkotlinx/coroutines/CoroutineScope;", "saves", "Lkotlinx/coroutines/channels/Channel;", "Lcom/example/xie/workbench/LoginState$SaveRequest;", "initialized", "cleared", "revision", "", "lastSaved", "initialize", "", "repository", "Lcom/example/xie/workbench/LoginPreferencesRepository;", "updateUsername", "value", "updatePassword", "rememberUsername", "checked", "rememberPassword", "autoLogin", "submit", "leaveLogin", "enqueueSave", "includeCurrentCredentials", "onCleared", "SaveRequest", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final class LoginState extends ViewModel {
    public static final int $stable = 8;
    private boolean cleared;
    private boolean initialized;
    private int revision;

    /* JADX INFO: renamed from: form$delegate, reason: from kotlin metadata */
    private final MutableState form = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(new RememberedLogin(null, null, false, false, false, 31, null), null, 2, null);

    /* JADX INFO: renamed from: ready$delegate, reason: from kotlin metadata */
    private final MutableState ready = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);

    /* JADX INFO: renamed from: saving$delegate, reason: from kotlin metadata */
    private final MutableState saving = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);

    /* JADX INFO: renamed from: storageMessage$delegate, reason: from kotlin metadata */
    private final MutableState storageMessage = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);

    /* JADX INFO: renamed from: authMessage$delegate, reason: from kotlin metadata */
    private final MutableState authMessage = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);

    /* JADX INFO: renamed from: submitted$delegate, reason: from kotlin metadata */
    private final MutableState submitted = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
    private final CoroutineScope scope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getMain().getImmediate()));
    private final Channel<SaveRequest> saves = ChannelKt.Channel$default(Integer.MAX_VALUE, null, null, 6, null);
    private RememberedLogin lastSaved = new RememberedLogin(null, null, false, false, false, 31, null);

    /* JADX INFO: Access modifiers changed from: private */
    public final void setForm(RememberedLogin rememberedLogin) {
        this.form.setValue(rememberedLogin);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final RememberedLogin getForm() {
        return (RememberedLogin) this.form.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setReady(boolean z) {
        this.ready.setValue(Boolean.valueOf(z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean getReady() {
        return ((Boolean) this.ready.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setSaving(boolean z) {
        this.saving.setValue(Boolean.valueOf(z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean getSaving() {
        return ((Boolean) this.saving.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setStorageMessage(String str) {
        this.storageMessage.setValue(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String getStorageMessage() {
        return (String) this.storageMessage.getValue();
    }

    private final void setAuthMessage(String str) {
        this.authMessage.setValue(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String getAuthMessage() {
        return (String) this.authMessage.getValue();
    }

    private final void setSubmitted(boolean z) {
        this.submitted.setValue(Boolean.valueOf(z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean getSubmitted() {
        return ((Boolean) this.submitted.getValue()).booleanValue();
    }

    public final String getUsernameError() {
        if (getSubmitted() && StringsKt.isBlank(getForm().getUsername())) {
            return "请输入用户名";
        }
        return null;
    }

    public final String getPasswordError() {
        if (getSubmitted() && getForm().getPassword().length() == 0) {
            return "请输入密码";
        }
        return null;
    }

    /* JADX INFO: compiled from: LoginState.kt */
    @Metadata(m443d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, m444d2 = {"Lcom/example/xie/workbench/LoginState$SaveRequest;", "", "revision", "", "value", "Lcom/example/xie/workbench/RememberedLogin;", "<init>", "(ILcom/example/xie/workbench/RememberedLogin;)V", "getRevision", "()I", "getValue", "()Lcom/example/xie/workbench/RememberedLogin;", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    private static final class SaveRequest {
        private final int revision;
        private final RememberedLogin value;

        public SaveRequest(int i, RememberedLogin value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this.revision = i;
            this.value = value;
        }

        public final int getRevision() {
            return this.revision;
        }

        public final RememberedLogin getValue() {
            return this.value;
        }
    }

    public final void initialize(LoginPreferencesRepository repository) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        if (this.initialized || this.cleared) {
            return;
        }
        this.initialized = true;
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C19001(repository, null), 3, null);
    }

    /* JADX INFO: renamed from: com.example.xie.workbench.LoginState$initialize$1 */
    /* JADX INFO: compiled from: LoginState.kt */
    @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.LoginState$initialize$1", m455f = "LoginState.kt", m456i = {2}, m457l = {47, 52, 54}, m458m = "invokeSuspend", m459n = {"request"}, m460s = {"L$1"})
    static final class C19001 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ LoginPreferencesRepository $repository;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C19001(LoginPreferencesRepository loginPreferencesRepository, Continuation<? super C19001> continuation) {
            super(2, continuation);
            this.$repository = loginPreferencesRepository;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LoginState.this.new C19001(this.$repository, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C19001) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:42:0x00b1  */
        /* JADX WARN: Code duplicated, block: B:43:0x00b2 A[Catch: all -> 0x0041, PHI: r2 r8
          0x00b2: PHI (r2v18 kotlinx.coroutines.channels.ChannelIterator) = (r2v23 kotlinx.coroutines.channels.ChannelIterator), (r2v36 kotlinx.coroutines.channels.ChannelIterator) binds: [B:41:0x00af, B:18:0x0037] A[DONT_GENERATE, DONT_INLINE]
          0x00b2: PHI (r8v4 java.lang.Object) = (r8v14 java.lang.Object), (r8v24 java.lang.Object) binds: [B:41:0x00af, B:18:0x0037] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x0041, blocks: (B:55:0x0106, B:57:0x0112, B:70:0x0147, B:40:0x00a2, B:43:0x00b2, B:45:0x00ba, B:75:0x0150, B:77:0x015c, B:78:0x0161, B:67:0x0139, B:69:0x0145, B:17:0x0034, B:19:0x003b, B:29:0x0066, B:31:0x0070, B:36:0x008b, B:38:0x0093, B:39:0x0098, B:81:0x0180, B:33:0x007b, B:35:0x0083, B:26:0x004a), top: B:85:0x000d, inners: #3, #7 }] */
        /* JADX WARN: Code duplicated, block: B:45:0x00ba A[Catch: all -> 0x0041, TRY_LEAVE, TryCatch #0 {all -> 0x0041, blocks: (B:55:0x0106, B:57:0x0112, B:70:0x0147, B:40:0x00a2, B:43:0x00b2, B:45:0x00ba, B:75:0x0150, B:77:0x015c, B:78:0x0161, B:67:0x0139, B:69:0x0145, B:17:0x0034, B:19:0x003b, B:29:0x0066, B:31:0x0070, B:36:0x008b, B:38:0x0093, B:39:0x0098, B:81:0x0180, B:33:0x007b, B:35:0x0083, B:26:0x004a), top: B:85:0x000d, inners: #3, #7 }] */
        /* JADX WARN: Code duplicated, block: B:49:0x00df  */
        /* JADX WARN: Code duplicated, block: B:52:0x00ec A[Catch: all -> 0x0022, CancellationException -> 0x0025, Exception -> 0x011d, TryCatch #1 {all -> 0x0022, blocks: (B:8:0x001d, B:50:0x00e4, B:52:0x00ec, B:54:0x0101, B:74:0x014f, B:62:0x011d, B:64:0x0125, B:66:0x0131), top: B:85:0x000d }] */
        /* JADX WARN: Code duplicated, block: B:54:0x0101 A[Catch: all -> 0x0022, CancellationException -> 0x0025, Exception -> 0x011d, TRY_LEAVE, TryCatch #1 {all -> 0x0022, blocks: (B:8:0x001d, B:50:0x00e4, B:52:0x00ec, B:54:0x0101, B:74:0x014f, B:62:0x011d, B:64:0x0125, B:66:0x0131), top: B:85:0x000d }] */
        /* JADX WARN: Code duplicated, block: B:57:0x0112 A[Catch: all -> 0x0041, TRY_LEAVE, TryCatch #0 {all -> 0x0041, blocks: (B:55:0x0106, B:57:0x0112, B:70:0x0147, B:40:0x00a2, B:43:0x00b2, B:45:0x00ba, B:75:0x0150, B:77:0x015c, B:78:0x0161, B:67:0x0139, B:69:0x0145, B:17:0x0034, B:19:0x003b, B:29:0x0066, B:31:0x0070, B:36:0x008b, B:38:0x0093, B:39:0x0098, B:81:0x0180, B:33:0x007b, B:35:0x0083, B:26:0x004a), top: B:85:0x000d, inners: #3, #7 }] */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v0, types: [int] */
        /* JADX WARN: Type inference failed for: r2v19 */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:49:0x00df -> B:50:0x00e4). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:68:0x0143 -> B:71:0x014a). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:69:0x0145 -> B:70:0x0147). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r18) {
            /*
                Method dump skipped, instruction units count: 413
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.LoginState.C19001.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /* JADX INFO: renamed from: com.example.xie.workbench.LoginState$initialize$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: LoginState.kt */
        @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
        @DebugMetadata(m454c = "com.example.xie.workbench.LoginState$initialize$1$2", m455f = "LoginState.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
        static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ LoginPreferencesRepository $repository;
            final /* synthetic */ SaveRequest $request;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass2(LoginPreferencesRepository loginPreferencesRepository, SaveRequest saveRequest, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.$repository = loginPreferencesRepository;
                this.$request = saveRequest;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass2(this.$repository, this.$request, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.$repository.save(this.$request.getValue());
                return Unit.INSTANCE;
            }
        }
    }

    public final void updateUsername(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        String strTake = StringsKt.take(value, 80);
        if (Intrinsics.areEqual(strTake, getForm().getUsername())) {
            return;
        }
        setForm(RememberedLogin.copy$default(getForm(), strTake, "", false, false, false, 28, null));
        setAuthMessage(null);
        if (getForm().getRememberUsername()) {
            enqueueSave(false);
        }
    }

    public final void updatePassword(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        setForm(RememberedLogin.copy$default(getForm(), null, StringsKt.take(value, 256), false, false, false, 29, null));
        setAuthMessage(null);
    }

    public final void rememberUsername(boolean checked) {
        int i;
        Object obj;
        String str;
        String str2;
        boolean z;
        RememberedLogin form = getForm();
        if (checked) {
            i = 27;
            obj = null;
            str = null;
            str2 = null;
            z = true;
        } else {
            i = 3;
            obj = null;
            str = null;
            str2 = null;
            z = false;
        }
        setForm(RememberedLogin.copy$default(form, str, str2, z, false, false, i, obj));
        enqueueSave(true);
    }

    public final void rememberPassword(boolean checked) {
        int i;
        Object obj;
        String str;
        String str2;
        boolean z;
        boolean z2;
        RememberedLogin form = getForm();
        if (checked) {
            i = 19;
            obj = null;
            str = null;
            str2 = null;
            z = true;
            z2 = true;
        } else {
            i = 7;
            obj = null;
            str = null;
            str2 = null;
            z = false;
            z2 = false;
        }
        setForm(RememberedLogin.copy$default(form, str, str2, z, z2, false, i, obj));
        enqueueSave(true);
    }

    public final void autoLogin(boolean checked) {
        int i;
        Object obj;
        String str;
        String str2;
        boolean z;
        boolean z2;
        boolean z3;
        RememberedLogin form = getForm();
        if (checked) {
            i = 3;
            obj = null;
            str = null;
            str2 = null;
            z = true;
            z2 = true;
            z3 = true;
        } else {
            i = 15;
            obj = null;
            str = null;
            str2 = null;
            z = false;
            z2 = false;
            z3 = false;
        }
        setForm(RememberedLogin.copy$default(form, str, str2, z, z2, z3, i, obj));
        enqueueSave(true);
    }

    public final void submit() {
        setSubmitted(true);
        if (getUsernameError() != null || getPasswordError() != null) {
            setAuthMessage(null);
        } else {
            enqueueSave(true);
            setAuthMessage("演示版不支持登录，请使用试写。");
        }
    }

    public final void leaveLogin() {
        setForm(RememberedLogin.copy$default(getForm(), null, (getForm().getRememberPassword() && Intrinsics.areEqual(getForm().getUsername(), this.lastSaved.getUsername())) ? this.lastSaved.getPassword() : "", false, false, false, 29, null));
        setSubmitted(false);
        setAuthMessage(null);
    }

    private final void enqueueSave(boolean includeCurrentCredentials) {
        if (!getReady() || this.cleared) {
            return;
        }
        this.revision++;
        setSaving(true);
        if (ChannelResult.m10209isFailureimpl(this.saves.mo10186trySendJP2dKIU(new SaveRequest(this.revision, (includeCurrentCredentials ? getForm() : RememberedLogin.copy$default(getForm(), null, "", false, false, false, 29, null)).sanitized())))) {
            setSaving(false);
            setStorageMessage("保存队列不可用，请重新打开登录页。");
        }
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        this.cleared = true;
        setForm(new RememberedLogin(null, null, false, false, false, 31, null));
        this.lastSaved = new RememberedLogin(null, null, false, false, false, 31, null);
        SendChannel.DefaultImpls.close$default(this.saves, null, 1, null);
        if (!this.initialized) {
            CoroutineScopeKt.cancel$default(this.scope, null, 1, null);
        }
        super.onCleared();
    }
}
