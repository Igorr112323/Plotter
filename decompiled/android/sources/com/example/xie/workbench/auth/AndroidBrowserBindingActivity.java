package com.example.xie.workbench.auth;

import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Toast;
import androidx.core.content.ContextCompat;
import com.example.xie.workbench.localization.UiRuntime;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: AndroidBrowserBindingActivity.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \b2\u00020\u0001:\u0001\bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0014¨\u0006\t"}, m444d2 = {"Lcom/example/xie/workbench/auth/AndroidBrowserBindingActivity;", "Landroid/app/Activity;", "<init>", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "Companion", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final class AndroidBrowserBindingActivity extends Activity {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Companion companion = INSTANCE;
        Intent intent = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        final String strBindingCode$app = companion.bindingCode$app(intent);
        if (strBindingCode$app == null) {
            finish();
        } else {
            new AlertDialog.Builder(this).setTitle(UiRuntime.INSTANCE.text("与网页版共用名额")).setMessage(UiRuntime.INSTANCE.text("确认后返回浏览器登录。")).setPositiveButton(UiRuntime.INSTANCE.text("确认并返回"), new DialogInterface.OnClickListener() { // from class: com.example.xie.workbench.auth.AndroidBrowserBindingActivity$$ExternalSyntheticLambda0
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    AndroidBrowserBindingActivity.onCreate$lambda$0(this.f$0, strBindingCode$app, dialogInterface, i);
                }
            }).setNegativeButton(R.string.cancel, new DialogInterface.OnClickListener() { // from class: com.example.xie.workbench.auth.AndroidBrowserBindingActivity$$ExternalSyntheticLambda1
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    this.f$0.finish();
                }
            }).setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.example.xie.workbench.auth.AndroidBrowserBindingActivity$$ExternalSyntheticLambda2
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    this.f$0.finish();
                }
            }).show();
        }
    }

    static final void onCreate$lambda$0(AndroidBrowserBindingActivity androidBrowserBindingActivity, String str, DialogInterface dialogInterface, int i) {
        AndroidBrowserBindingActivity androidBrowserBindingActivity2 = androidBrowserBindingActivity;
        Intent intentPutExtra = new Intent(androidBrowserBindingActivity2, (Class<?>) AndroidBrowserBindingService.class).putExtra(AndroidBrowserBindingService.EXTRA_BINDING_CODE, str);
        Intrinsics.checkNotNullExpressionValue(intentPutExtra, "putExtra(...)");
        try {
            ContextCompat.startForegroundService(androidBrowserBindingActivity, intentPutExtra);
        } catch (IllegalStateException unused) {
            Toast.makeText(androidBrowserBindingActivity2, UiRuntime.INSTANCE.text("验证暂不可用，请重试。"), 0).show();
        }
        androidBrowserBindingActivity.finish();
    }

    /* JADX INFO: compiled from: AndroidBrowserBindingActivity.kt */
    @Metadata(m443d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0000¢\u0006\u0002\b\b¨\u0006\t"}, m444d2 = {"Lcom/example/xie/workbench/auth/AndroidBrowserBindingActivity$Companion;", "", "<init>", "()V", "bindingCode", "", "intent", "Landroid/content/Intent;", "bindingCode$app", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final String bindingCode$app(Intent intent) {
            String encodedPath;
            String strRemovePrefix;
            Intrinsics.checkNotNullParameter(intent, "intent");
            Uri data = intent.getData();
            if (data != null && Intrinsics.areEqual(intent.getAction(), "android.intent.action.VIEW") && Intrinsics.areEqual(data.getScheme(), "jinggan-writing") && Intrinsics.areEqual(data.getEncodedAuthority(), "web-binding") && data.getEncodedQuery() == null && data.getEncodedFragment() == null && (encodedPath = data.getEncodedPath()) != null && (strRemovePrefix = StringsKt.removePrefix(encodedPath, (CharSequence) "/")) != null && AndroidBrowserIdentityHost.INSTANCE.getBindingCodePattern$app().matches(strRemovePrefix)) {
                return strRemovePrefix;
            }
            return null;
        }
    }
}
