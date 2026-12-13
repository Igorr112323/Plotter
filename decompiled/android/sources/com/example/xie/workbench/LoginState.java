package com.example.xie.workbench;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.lifecycle.ViewModel;
import kotlin.Metadata;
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

/* compiled from: LoginState.kt */
@Metadata(m443d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001:\u0001EB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u00105\u001a\u0002062\u0006\u00107\u001a\u000208J\u000e\u00109\u001a\u0002062\u0006\u0010:\u001a\u00020\u0018J\u000e\u0010;\u001a\u0002062\u0006\u0010:\u001a\u00020\u0018J\u000e\u0010<\u001a\u0002062\u0006\u0010=\u001a\u00020\rJ\u000e\u0010>\u001a\u0002062\u0006\u0010=\u001a\u00020\rJ\u000e\u0010?\u001a\u0002062\u0006\u0010=\u001a\u00020\rJ\u0006\u0010@\u001a\u000206J\u0006\u0010A\u001a\u000206J\u0010\u0010B\u001a\u0002062\u0006\u0010C\u001a\u00020\rH\u0002J\b\u0010D\u001a\u000206H\u0014R+\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00058F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR+\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\r8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0013\u0010\f\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R+\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\r8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0017\u0010\f\u001a\u0004\b\u0015\u0010\u0010\"\u0004\b\u0016\u0010\u0012R/\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\u0010\u0004\u001a\u0004\u0018\u00010\u00188F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001e\u0010\f\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR/\u0010\u001f\u001a\u0004\u0018\u00010\u00182\b\u0010\u0004\u001a\u0004\u0018\u00010\u00188F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\"\u0010\f\u001a\u0004\b \u0010\u001b\"\u0004\b!\u0010\u001dR+\u0010#\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\r8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b&\u0010\f\u001a\u0004\b$\u0010\u0010\"\u0004\b%\u0010\u0012R\u0013\u0010'\u001a\u0004\u0018\u00010\u00188F¢\u0006\u0006\u001a\u0004\b(\u0010\u001bR\u0013\u0010)\u001a\u0004\u0018\u00010\u00188F¢\u0006\u0006\u001a\u0004\b*\u0010\u001bR\u000e\u0010+\u001a\u00020,X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010-\u001a\b\u0012\u0004\u0012\u00020/0.X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u000203X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006F"}, m444d2 = {"Lcom/example/xie/workbench/LoginState;", "Landroidx/lifecycle/ViewModel;", "<init>", "()V", "<set-?>", "Lcom/example/xie/workbench/RememberedLogin;", "form", "getForm", "()Lcom/example/xie/workbench/RememberedLogin;", "setForm", "(Lcom/example/xie/workbench/RememberedLogin;)V", "form$delegate", "Landroidx/compose/runtime/MutableState;", "", "ready", "getReady", "()Z", "setReady", "(Z)V", "ready$delegate", "saving", "getSaving", "setSaving", "saving$delegate", "", "storageMessage", "getStorageMessage", "()Ljava/lang/String;", "setStorageMessage", "(Ljava/lang/String;)V", "storageMessage$delegate", "authMessage", "getAuthMessage", "setAuthMessage", "authMessage$delegate", "submitted", "getSubmitted", "setSubmitted", "submitted$delegate", "usernameError", "getUsernameError", "passwordError", "getPasswordError", "scope", "Lkotlinx/coroutines/CoroutineScope;", "saves", "Lkotlinx/coroutines/channels/Channel;", "Lcom/example/xie/workbench/LoginState$SaveRequest;", "initialized", "cleared", "revision", "", "lastSaved", "initialize", "", "repository", "Lcom/example/xie/workbench/LoginPreferencesRepository;", "updateUsername", "value", "updatePassword", "rememberUsername", "checked", "rememberPassword", "autoLogin", "submit", "leaveLogin", "enqueueSave", "includeCurrentCredentials", "onCleared", "SaveRequest", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class LoginState extends ViewModel {
    public static final int $stable = 8;
    private boolean cleared;
    private boolean initialized;
    private int revision;

    /* renamed from: form$delegate, reason: from kotlin metadata */
    private final MutableState form = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(new RememberedLogin(null, null, false, false, false, 31, null), null, 2, null);

    /* renamed from: ready$delegate, reason: from kotlin metadata */
    private final MutableState ready = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);

    /* renamed from: saving$delegate, reason: from kotlin metadata */
    private final MutableState saving = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);

    /* renamed from: storageMessage$delegate, reason: from kotlin metadata */
    private final MutableState storageMessage = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);

    /* renamed from: authMessage$delegate, reason: from kotlin metadata */
    private final MutableState authMessage = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);

    /* renamed from: submitted$delegate, reason: from kotlin metadata */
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

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: LoginState.kt */
    @Metadata(m443d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, m444d2 = {"Lcom/example/xie/workbench/LoginState$SaveRequest;", "", "revision", "", "value", "Lcom/example/xie/workbench/RememberedLogin;", "<init>", "(ILcom/example/xie/workbench/RememberedLogin;)V", "getRevision", "()I", "getValue", "()Lcom/example/xie/workbench/RememberedLogin;", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    static final class SaveRequest {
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
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new LoginState$initialize$1(this, repository, null), 3, null);
    }

    public final void updateUsername(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        String take = StringsKt.take(value, 80);
        if (Intrinsics.areEqual(take, getForm().getUsername())) {
            return;
        }
        setForm(RememberedLogin.copy$default(getForm(), take, "", false, false, false, 28, null));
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
