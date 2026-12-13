package com.example.xie.workbench.auth;

import android.os.Build;
import androidx.autofill.HintConstants;
import com.example.xie.BuildConfig;
import java.io.IOException;
import java.util.Map;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* JADX INFO: compiled from: FeedbackClient.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\t\b\u0001\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB'\u0012\u001e\u0010\u0002\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\u0004\b\u0007\u0010\bJ*\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\u0005R&\u0010\u0002\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u00020\u00060\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, m444d2 = {"Lcom/example/xie/workbench/auth/FeedbackClient;", "", "postForm", "Lkotlin/Function1;", "", "", "Lorg/json/JSONObject;", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "submit", "description", "contact", "appVersion", "deviceName", "Companion", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final class FeedbackClient {
    public static final int $stable = 0;
    public static final int MAX_CONTACT = 160;
    public static final int MAX_DESCRIPTION = 7800;
    private final Function1<Map<String, String>, JSONObject> postForm;

    /* JADX WARN: Multi-variable type inference failed */
    public FeedbackClient(Function1<? super Map<String, String>, ? extends JSONObject> postForm) {
        Intrinsics.checkNotNullParameter(postForm, "postForm");
        this.postForm = postForm;
    }

    public static /* synthetic */ String submit$default(FeedbackClient feedbackClient, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 4) != 0) {
            str3 = BuildConfig.VERSION_NAME;
        }
        if ((i & 8) != 0) {
            str4 = "Android " + Build.VERSION.RELEASE + " · " + Build.MANUFACTURER + " " + Build.MODEL;
        }
        return feedbackClient.submit(str, str2, str3, str4);
    }

    public final String submit(String description, String contact, String appVersion, String deviceName) throws IOException {
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(contact, "contact");
        Intrinsics.checkNotNullParameter(appVersion, "appVersion");
        Intrinsics.checkNotNullParameter(deviceName, "deviceName");
        String string = StringsKt.trim((CharSequence) description).toString();
        String string2 = StringsKt.trim((CharSequence) contact).toString();
        if (string.length() <= 0) {
            throw new IllegalArgumentException("请填写反馈内容".toString());
        }
        if (string.length() > 7800 || string2.length() > 160) {
            throw new IllegalArgumentException("输入内容过长，请精简后提交".toString());
        }
        Pair[] pairArr = new Pair[4];
        if (string2.length() != 0) {
            string = string + "\n\n联系方式：" + string2;
        }
        pairArr[0] = TuplesKt.m451to("description", string);
        pairArr[1] = TuplesKt.m451to(HintConstants.AUTOFILL_HINT_EMAIL_ADDRESS, "");
        pairArr[2] = TuplesKt.m451to("appVersion", StringsKt.take(appVersion, 32));
        pairArr[3] = TuplesKt.m451to("deviceName", StringsKt.take(deviceName, 80));
        JSONObject jSONObjectInvoke = this.postForm.invoke(MapsKt.linkedMapOf(pairArr));
        String strOptString = jSONObjectInvoke.optString("feedbackId");
        if (StringsKt.isBlank(strOptString)) {
            strOptString = jSONObjectInvoke.optString("FeedbackId");
        }
        String str = strOptString;
        Regex regex = new Regex("[0-9a-fA-F]{8}(-[0-9a-fA-F]{4}){3}-[0-9a-fA-F]{12}");
        Intrinsics.checkNotNull(str);
        if (!regex.matches(str) || Intrinsics.areEqual(UUID.fromString(str), new UUID(0L, 0L))) {
            throw new IOException("反馈确认信息无效，请稍后重试");
        }
        return str;
    }
}
