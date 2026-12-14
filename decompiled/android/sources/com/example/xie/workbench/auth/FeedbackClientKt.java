package com.example.xie.workbench.auth;

import androidx.autofill.HintConstants;
import java.util.Map;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: FeedbackClient.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\u001a\u001c\u0010\u0000\u001a\u00020\u00012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003H\u0000¨\u0006\u0005"}, m444d2 = {"feedbackMultipart", "Lcom/example/xie/workbench/auth/FeedbackMultipart;", "fields", "", "", "app"}, m445k = 2, m446mv = {2, 2, 0}, m448xi = 48)
public final class FeedbackClientKt {
    public static final FeedbackMultipart feedbackMultipart(Map<String, String> fields) {
        Intrinsics.checkNotNullParameter(fields, "fields");
        if (!Intrinsics.areEqual(fields.keySet(), SetsKt.setOf((Object[]) new String[]{"description", HintConstants.AUTOFILL_HINT_EMAIL_ADDRESS, "appVersion", "deviceName"}))) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String str = "BtWriterFeedback" + StringsKt.replace$default(string, "-", "", false, 4, (Object) null);
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, String> entry : fields.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            sb.append("--" + str + "\r\nContent-Disposition: form-data; name=\"" + key + "\"\r\n");
            sb.append("Content-Type: text/plain; charset=utf-8\r\n\r\n");
            sb.append(value).append("\r\n");
        }
        sb.append("--" + str + "--\r\n");
        byte[] bytes = sb.toString().getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        if (bytes.length > 65536) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        return new FeedbackMultipart("multipart/form-data; boundary=" + str, bytes);
    }
}
